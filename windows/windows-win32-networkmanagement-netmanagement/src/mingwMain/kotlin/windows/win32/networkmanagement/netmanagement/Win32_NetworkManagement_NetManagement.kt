@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.netmanagement

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(176)

class ACCESS_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var acc0_resource_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class ACCESS_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var acc1_resource_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var acc1_attr: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var acc1_count: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class ACCESS_INFO_1002(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var acc1002_attr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class ACCESS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var acl_ugname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var acl_access: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ADMIN_OTHER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var alrtad_errcode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alrtad_numstrings: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class AE_ACCLIM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_al_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_al_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_al_resname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_al_limit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_ACLMOD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ae_am_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_am_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_am_resname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_am_action: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_am_datalen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class AE_CLOSEFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ae_cf_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_cf_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_cf_resname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_cf_fileid: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_cf_duration: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ae_cf_reason: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class AE_CONNREJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_cr_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_cr_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_cr_netname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_cr_reason: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_CONNSTART(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_ct_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_ct_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_ct_netname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_ct_connid: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_CONNSTOP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ae_cp_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_cp_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_cp_netname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_cp_connid: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_cp_reason: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class AE_GENERIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var ae_ge_msgfile: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_ge_msgnum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_ge_params: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_ge_param1: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_ge_param2: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ae_ge_param3: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ae_ge_param4: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ae_ge_param5: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ae_ge_param6: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ae_ge_param7: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ae_ge_param8: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ae_ge_param9: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class AE_LOCKOUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_lk_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_lk_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_lk_action: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_lk_bad_pw_count: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_NETLOGOFF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_nf_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_nf_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_nf_reserved1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_nf_reserved2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_NETLOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_no_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_no_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_no_privilege: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_no_authflags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_RESACCESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var ae_ra_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_ra_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_ra_resname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_ra_operation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_ra_returncode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ae_ra_restype: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ae_ra_fileid: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class AE_RESACCESSREJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ae_rr_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_rr_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_rr_resname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_rr_operation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class AE_SERVICESTAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var ae_ss_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_ss_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_ss_svcname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_ss_status: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_ss_code: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ae_ss_text: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ae_ss_returnval: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class AE_SESSLOGOFF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ae_sf_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_sf_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_sf_reason: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class AE_SESSLOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ae_so_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_so_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_so_privilege: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class AE_SESSPWERR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ae_sp_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_sp_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class AE_SRVSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ae_sv_status: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class AE_UASMOD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ae_um_compname: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_um_username: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_um_resname: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_um_rectype: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_um_action: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ae_um_datalen: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias AF_OP = UInt

const val AF_OP_PRINT: UInt = 0x1u

const val AF_OP_COMM: UInt = 0x2u

const val AF_OP_SERVER: UInt = 0x4u

const val AF_OP_ACCOUNTS: UInt = 0x8u

class AT_ENUM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var JobTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var DaysOfMonth: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DaysOfWeek: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var Command: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class AT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var JobTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var DaysOfMonth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DaysOfWeek: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var Command: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class AUDIT_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ae_len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ae_reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ae_time: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ae_type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ae_data_offset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ae_data_size: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

const val NERR_BASE: UInt = 0x834u

const val NERR_PasswordExpired: UInt = 0x8c2u

const val CNLEN: UInt = 0xfu

const val LM20_CNLEN: UInt = 0xfu

const val DNLEN: UInt = 0xfu

const val LM20_DNLEN: UInt = 0xfu

const val UNCLEN: UInt = 0x11u

const val LM20_UNCLEN: UInt = 0x11u

const val LM20_NNLEN: UInt = 0xcu

const val SNLEN: UInt = 0x50u

const val LM20_SNLEN: UInt = 0xfu

const val STXTLEN: UInt = 0x100u

const val LM20_STXTLEN: UInt = 0x3fu

const val PATHLEN: UInt = 0x100u

const val LM20_PATHLEN: UInt = 0x100u

const val DEVLEN: UInt = 0x50u

const val LM20_DEVLEN: UInt = 0x8u

const val EVLEN: UInt = 0x10u

const val UNLEN: UInt = 0x100u

const val LM20_UNLEN: UInt = 0x14u

const val GNLEN: UInt = 0x100u

const val LM20_GNLEN: UInt = 0x14u

const val PWLEN: UInt = 0x100u

const val LM20_PWLEN: UInt = 0xeu

const val SHPWLEN: UInt = 0x8u

const val CLTYPE_LEN: UInt = 0xcu

const val MAXCOMMENTSZ: UInt = 0x100u

const val LM20_MAXCOMMENTSZ: UInt = 0x30u

const val QNLEN: UInt = 0x50u

const val LM20_QNLEN: UInt = 0xcu

const val ALERTSZ: UInt = 0x80u

const val NETBIOS_NAME_LEN: UInt = 0x10u

const val MAX_PREFERRED_LENGTH: UInt = 0xffffffffu

const val LM_DNS_MAX_NAME_LENGTH: UInt = 0xffu

const val CRYPT_KEY_LEN: UInt = 0x7u

const val CRYPT_TXT_LEN: UInt = 0x8u

const val ENCRYPTED_PWLEN: UInt = 0x10u

const val SESSION_PWLEN: UInt = 0x18u

const val SESSION_CRYPT_KLEN: UInt = 0x15u

const val PARMNUM_ALL: UInt = 0x0u

const val PARM_ERROR_UNKNOWN: UInt = 0xffffffffu

const val PARM_ERROR_NONE: UInt = 0x0u

const val PARMNUM_BASE_INFOLEVEL: UInt = 0x3e8u

const val MESSAGE_FILENAME: String = "NETMSG"

const val OS2MSG_FILENAME: String = "BASE"

const val HELP_MSG_FILENAME: String = "NETH"

const val BACKUP_MSG_FILENAME: String = "BAK.MSG"

const val PLATFORM_ID_DOS: UInt = 0x12cu

const val PLATFORM_ID_OS2: UInt = 0x190u

const val PLATFORM_ID_NT: UInt = 0x1f4u

const val PLATFORM_ID_OSF: UInt = 0x258u

const val PLATFORM_ID_VMS: UInt = 0x2bcu

const val MIN_LANMAN_MESSAGE_ID: UInt = 0x834u

const val MAX_LANMAN_MESSAGE_ID: UInt = 0x170bu

const val NERR_Success: UInt = 0x0u

const val NERR_NetNotStarted: UInt = 0x836u

const val NERR_UnknownServer: UInt = 0x837u

const val NERR_ShareMem: UInt = 0x838u

const val NERR_NoNetworkResource: UInt = 0x839u

const val NERR_RemoteOnly: UInt = 0x83au

const val NERR_DevNotRedirected: UInt = 0x83bu

const val NERR_ServerNotStarted: UInt = 0x842u

const val NERR_ItemNotFound: UInt = 0x843u

const val NERR_UnknownDevDir: UInt = 0x844u

const val NERR_RedirectedPath: UInt = 0x845u

const val NERR_DuplicateShare: UInt = 0x846u

const val NERR_NoRoom: UInt = 0x847u

const val NERR_TooManyItems: UInt = 0x849u

const val NERR_InvalidMaxUsers: UInt = 0x84au

const val NERR_BufTooSmall: UInt = 0x84bu

const val NERR_RemoteErr: UInt = 0x84fu

const val NERR_LanmanIniError: UInt = 0x853u

const val NERR_NetworkError: UInt = 0x858u

const val NERR_WkstaInconsistentState: UInt = 0x859u

const val NERR_WkstaNotStarted: UInt = 0x85au

const val NERR_BrowserNotStarted: UInt = 0x85bu

const val NERR_InternalError: UInt = 0x85cu

const val NERR_BadTransactConfig: UInt = 0x85du

const val NERR_InvalidAPI: UInt = 0x85eu

const val NERR_BadEventName: UInt = 0x85fu

const val NERR_DupNameReboot: UInt = 0x860u

const val NERR_CfgCompNotFound: UInt = 0x862u

const val NERR_CfgParamNotFound: UInt = 0x863u

const val NERR_LineTooLong: UInt = 0x865u

const val NERR_QNotFound: UInt = 0x866u

const val NERR_JobNotFound: UInt = 0x867u

const val NERR_DestNotFound: UInt = 0x868u

const val NERR_DestExists: UInt = 0x869u

const val NERR_QExists: UInt = 0x86au

const val NERR_QNoRoom: UInt = 0x86bu

const val NERR_JobNoRoom: UInt = 0x86cu

const val NERR_DestNoRoom: UInt = 0x86du

const val NERR_DestIdle: UInt = 0x86eu

const val NERR_DestInvalidOp: UInt = 0x86fu

const val NERR_ProcNoRespond: UInt = 0x870u

const val NERR_SpoolerNotLoaded: UInt = 0x871u

const val NERR_DestInvalidState: UInt = 0x872u

const val NERR_QInvalidState: UInt = 0x873u

const val NERR_JobInvalidState: UInt = 0x874u

const val NERR_SpoolNoMemory: UInt = 0x875u

const val NERR_DriverNotFound: UInt = 0x876u

const val NERR_DataTypeInvalid: UInt = 0x877u

const val NERR_ProcNotFound: UInt = 0x878u

const val NERR_ServiceTableLocked: UInt = 0x884u

const val NERR_ServiceTableFull: UInt = 0x885u

const val NERR_ServiceInstalled: UInt = 0x886u

const val NERR_ServiceEntryLocked: UInt = 0x887u

const val NERR_ServiceNotInstalled: UInt = 0x888u

const val NERR_BadServiceName: UInt = 0x889u

const val NERR_ServiceCtlTimeout: UInt = 0x88au

const val NERR_ServiceCtlBusy: UInt = 0x88bu

const val NERR_BadServiceProgName: UInt = 0x88cu

const val NERR_ServiceNotCtrl: UInt = 0x88du

const val NERR_ServiceKillProc: UInt = 0x88eu

const val NERR_ServiceCtlNotValid: UInt = 0x88fu

const val NERR_NotInDispatchTbl: UInt = 0x890u

const val NERR_BadControlRecv: UInt = 0x891u

const val NERR_ServiceNotStarting: UInt = 0x892u

const val NERR_AlreadyLoggedOn: UInt = 0x898u

const val NERR_NotLoggedOn: UInt = 0x899u

const val NERR_BadUsername: UInt = 0x89au

const val NERR_BadPassword: UInt = 0x89bu

const val NERR_UnableToAddName_W: UInt = 0x89cu

const val NERR_UnableToAddName_F: UInt = 0x89du

const val NERR_UnableToDelName_W: UInt = 0x89eu

const val NERR_UnableToDelName_F: UInt = 0x89fu

const val NERR_LogonsPaused: UInt = 0x8a1u

const val NERR_LogonServerConflict: UInt = 0x8a2u

const val NERR_LogonNoUserPath: UInt = 0x8a3u

const val NERR_LogonScriptError: UInt = 0x8a4u

const val NERR_StandaloneLogon: UInt = 0x8a6u

const val NERR_LogonServerNotFound: UInt = 0x8a7u

const val NERR_LogonDomainExists: UInt = 0x8a8u

const val NERR_NonValidatedLogon: UInt = 0x8a9u

const val NERR_ACFNotFound: UInt = 0x8abu

const val NERR_GroupNotFound: UInt = 0x8acu

const val NERR_UserNotFound: UInt = 0x8adu

const val NERR_ResourceNotFound: UInt = 0x8aeu

const val NERR_GroupExists: UInt = 0x8afu

const val NERR_UserExists: UInt = 0x8b0u

const val NERR_ResourceExists: UInt = 0x8b1u

const val NERR_NotPrimary: UInt = 0x8b2u

const val NERR_ACFNotLoaded: UInt = 0x8b3u

const val NERR_ACFNoRoom: UInt = 0x8b4u

const val NERR_ACFFileIOFail: UInt = 0x8b5u

const val NERR_ACFTooManyLists: UInt = 0x8b6u

const val NERR_UserLogon: UInt = 0x8b7u

const val NERR_ACFNoParent: UInt = 0x8b8u

const val NERR_CanNotGrowSegment: UInt = 0x8b9u

const val NERR_SpeGroupOp: UInt = 0x8bau

const val NERR_NotInCache: UInt = 0x8bbu

const val NERR_UserInGroup: UInt = 0x8bcu

const val NERR_UserNotInGroup: UInt = 0x8bdu

const val NERR_AccountUndefined: UInt = 0x8beu

const val NERR_AccountExpired: UInt = 0x8bfu

const val NERR_InvalidWorkstation: UInt = 0x8c0u

const val NERR_InvalidLogonHours: UInt = 0x8c1u

const val NERR_PasswordCantChange: UInt = 0x8c3u

const val NERR_PasswordHistConflict: UInt = 0x8c4u

const val NERR_PasswordTooShort: UInt = 0x8c5u

const val NERR_PasswordTooRecent: UInt = 0x8c6u

const val NERR_InvalidDatabase: UInt = 0x8c7u

const val NERR_DatabaseUpToDate: UInt = 0x8c8u

const val NERR_SyncRequired: UInt = 0x8c9u

const val NERR_UseNotFound: UInt = 0x8cau

const val NERR_BadAsgType: UInt = 0x8cbu

const val NERR_DeviceIsShared: UInt = 0x8ccu

const val NERR_SameAsComputerName: UInt = 0x8cdu

const val NERR_NoComputerName: UInt = 0x8deu

const val NERR_MsgAlreadyStarted: UInt = 0x8dfu

const val NERR_MsgInitFailed: UInt = 0x8e0u

const val NERR_NameNotFound: UInt = 0x8e1u

const val NERR_AlreadyForwarded: UInt = 0x8e2u

const val NERR_AddForwarded: UInt = 0x8e3u

const val NERR_AlreadyExists: UInt = 0x8e4u

const val NERR_TooManyNames: UInt = 0x8e5u

const val NERR_DelComputerName: UInt = 0x8e6u

const val NERR_LocalForward: UInt = 0x8e7u

const val NERR_GrpMsgProcessor: UInt = 0x8e8u

const val NERR_PausedRemote: UInt = 0x8e9u

const val NERR_BadReceive: UInt = 0x8eau

const val NERR_NameInUse: UInt = 0x8ebu

const val NERR_MsgNotStarted: UInt = 0x8ecu

const val NERR_NotLocalName: UInt = 0x8edu

const val NERR_NoForwardName: UInt = 0x8eeu

const val NERR_RemoteFull: UInt = 0x8efu

const val NERR_NameNotForwarded: UInt = 0x8f0u

const val NERR_TruncatedBroadcast: UInt = 0x8f1u

const val NERR_InvalidDevice: UInt = 0x8f6u

const val NERR_WriteFault: UInt = 0x8f7u

const val NERR_DuplicateName: UInt = 0x8f9u

const val NERR_DeleteLater: UInt = 0x8fau

const val NERR_IncompleteDel: UInt = 0x8fbu

const val NERR_MultipleNets: UInt = 0x8fcu

const val NERR_NetNameNotFound: UInt = 0x906u

const val NERR_DeviceNotShared: UInt = 0x907u

const val NERR_ClientNameNotFound: UInt = 0x908u

const val NERR_FileIdNotFound: UInt = 0x90au

const val NERR_ExecFailure: UInt = 0x90bu

const val NERR_TmpFile: UInt = 0x90cu

const val NERR_TooMuchData: UInt = 0x90du

const val NERR_DeviceShareConflict: UInt = 0x90eu

const val NERR_BrowserTableIncomplete: UInt = 0x90fu

const val NERR_NotLocalDomain: UInt = 0x910u

const val NERR_IsDfsShare: UInt = 0x911u

const val NERR_DevInvalidOpCode: UInt = 0x91bu

const val NERR_DevNotFound: UInt = 0x91cu

const val NERR_DevNotOpen: UInt = 0x91du

const val NERR_BadQueueDevString: UInt = 0x91eu

const val NERR_BadQueuePriority: UInt = 0x91fu

const val NERR_NoCommDevs: UInt = 0x921u

const val NERR_QueueNotFound: UInt = 0x922u

const val NERR_BadDevString: UInt = 0x924u

const val NERR_BadDev: UInt = 0x925u

const val NERR_InUseBySpooler: UInt = 0x926u

const val NERR_CommDevInUse: UInt = 0x927u

const val NERR_InvalidComputer: UInt = 0x92fu

const val NERR_MaxLenExceeded: UInt = 0x932u

const val NERR_BadComponent: UInt = 0x934u

const val NERR_CantType: UInt = 0x935u

const val NERR_TooManyEntries: UInt = 0x93au

const val NERR_ProfileFileTooBig: UInt = 0x942u

const val NERR_ProfileOffset: UInt = 0x943u

const val NERR_ProfileCleanup: UInt = 0x944u

const val NERR_ProfileUnknownCmd: UInt = 0x945u

const val NERR_ProfileLoadErr: UInt = 0x946u

const val NERR_ProfileSaveErr: UInt = 0x947u

const val NERR_LogOverflow: UInt = 0x949u

const val NERR_LogFileChanged: UInt = 0x94au

const val NERR_LogFileCorrupt: UInt = 0x94bu

const val NERR_SourceIsDir: UInt = 0x94cu

const val NERR_BadSource: UInt = 0x94du

const val NERR_BadDest: UInt = 0x94eu

const val NERR_DifferentServers: UInt = 0x94fu

const val NERR_RunSrvPaused: UInt = 0x951u

const val NERR_ErrCommRunSrv: UInt = 0x955u

const val NERR_ErrorExecingGhost: UInt = 0x957u

const val NERR_ShareNotFound: UInt = 0x958u

const val NERR_InvalidLana: UInt = 0x960u

const val NERR_OpenFiles: UInt = 0x961u

const val NERR_ActiveConns: UInt = 0x962u

const val NERR_BadPasswordCore: UInt = 0x963u

const val NERR_DevInUse: UInt = 0x964u

const val NERR_LocalDrive: UInt = 0x965u

const val NERR_AlertExists: UInt = 0x97eu

const val NERR_TooManyAlerts: UInt = 0x97fu

const val NERR_NoSuchAlert: UInt = 0x980u

const val NERR_BadRecipient: UInt = 0x981u

const val NERR_AcctLimitExceeded: UInt = 0x982u

const val NERR_InvalidLogSeek: UInt = 0x988u

const val NERR_BadUasConfig: UInt = 0x992u

const val NERR_InvalidUASOp: UInt = 0x993u

const val NERR_LastAdmin: UInt = 0x994u

const val NERR_DCNotFound: UInt = 0x995u

const val NERR_LogonTrackingError: UInt = 0x996u

const val NERR_NetlogonNotStarted: UInt = 0x997u

const val NERR_CanNotGrowUASFile: UInt = 0x998u

const val NERR_TimeDiffAtDC: UInt = 0x999u

const val NERR_PasswordMismatch: UInt = 0x99au

const val NERR_NoSuchServer: UInt = 0x99cu

const val NERR_NoSuchSession: UInt = 0x99du

const val NERR_NoSuchConnection: UInt = 0x99eu

const val NERR_TooManyServers: UInt = 0x99fu

const val NERR_TooManySessions: UInt = 0x9a0u

const val NERR_TooManyConnections: UInt = 0x9a1u

const val NERR_TooManyFiles: UInt = 0x9a2u

const val NERR_NoAlternateServers: UInt = 0x9a3u

const val NERR_TryDownLevel: UInt = 0x9a6u

const val NERR_UPSDriverNotStarted: UInt = 0x9b0u

const val NERR_UPSInvalidConfig: UInt = 0x9b1u

const val NERR_UPSInvalidCommPort: UInt = 0x9b2u

const val NERR_UPSSignalAsserted: UInt = 0x9b3u

const val NERR_UPSShutdownFailed: UInt = 0x9b4u

const val NERR_BadDosRetCode: UInt = 0x9c4u

const val NERR_ProgNeedsExtraMem: UInt = 0x9c5u

const val NERR_BadDosFunction: UInt = 0x9c6u

const val NERR_RemoteBootFailed: UInt = 0x9c7u

const val NERR_BadFileCheckSum: UInt = 0x9c8u

const val NERR_NoRplBootSystem: UInt = 0x9c9u

const val NERR_RplLoadrNetBiosErr: UInt = 0x9cau

const val NERR_RplLoadrDiskErr: UInt = 0x9cbu

const val NERR_ImageParamErr: UInt = 0x9ccu

const val NERR_TooManyImageParams: UInt = 0x9cdu

const val NERR_NonDosFloppyUsed: UInt = 0x9ceu

const val NERR_RplBootRestart: UInt = 0x9cfu

const val NERR_RplSrvrCallFailed: UInt = 0x9d0u

const val NERR_CantConnectRplSrvr: UInt = 0x9d1u

const val NERR_CantOpenImageFile: UInt = 0x9d2u

const val NERR_CallingRplSrvr: UInt = 0x9d3u

const val NERR_StartingRplBoot: UInt = 0x9d4u

const val NERR_RplBootServiceTerm: UInt = 0x9d5u

const val NERR_RplBootStartFailed: UInt = 0x9d6u

const val NERR_RPL_CONNECTED: UInt = 0x9d7u

const val NERR_BrowserConfiguredToNotRun: UInt = 0x9f6u

const val NERR_RplNoAdaptersStarted: UInt = 0xa32u

const val NERR_RplBadRegistry: UInt = 0xa33u

const val NERR_RplBadDatabase: UInt = 0xa34u

const val NERR_RplRplfilesShare: UInt = 0xa35u

const val NERR_RplNotRplServer: UInt = 0xa36u

const val NERR_RplCannotEnum: UInt = 0xa37u

const val NERR_RplWkstaInfoCorrupted: UInt = 0xa38u

const val NERR_RplWkstaNotFound: UInt = 0xa39u

const val NERR_RplWkstaNameUnavailable: UInt = 0xa3au

const val NERR_RplProfileInfoCorrupted: UInt = 0xa3bu

const val NERR_RplProfileNotFound: UInt = 0xa3cu

const val NERR_RplProfileNameUnavailable: UInt = 0xa3du

const val NERR_RplProfileNotEmpty: UInt = 0xa3eu

const val NERR_RplConfigInfoCorrupted: UInt = 0xa3fu

const val NERR_RplConfigNotFound: UInt = 0xa40u

const val NERR_RplAdapterInfoCorrupted: UInt = 0xa41u

const val NERR_RplInternal: UInt = 0xa42u

const val NERR_RplVendorInfoCorrupted: UInt = 0xa43u

const val NERR_RplBootInfoCorrupted: UInt = 0xa44u

const val NERR_RplWkstaNeedsUserAcct: UInt = 0xa45u

const val NERR_RplNeedsRPLUSERAcct: UInt = 0xa46u

const val NERR_RplBootNotFound: UInt = 0xa47u

const val NERR_RplIncompatibleProfile: UInt = 0xa48u

const val NERR_RplAdapterNameUnavailable: UInt = 0xa49u

const val NERR_RplConfigNotEmpty: UInt = 0xa4au

const val NERR_RplBootInUse: UInt = 0xa4bu

const val NERR_RplBackupDatabase: UInt = 0xa4cu

const val NERR_RplAdapterNotFound: UInt = 0xa4du

const val NERR_RplVendorNotFound: UInt = 0xa4eu

const val NERR_RplVendorNameUnavailable: UInt = 0xa4fu

const val NERR_RplBootNameUnavailable: UInt = 0xa50u

const val NERR_RplConfigNameUnavailable: UInt = 0xa51u

const val NERR_DfsInternalCorruption: UInt = 0xa64u

const val NERR_DfsVolumeDataCorrupt: UInt = 0xa65u

const val NERR_DfsNoSuchVolume: UInt = 0xa66u

const val NERR_DfsVolumeAlreadyExists: UInt = 0xa67u

const val NERR_DfsAlreadyShared: UInt = 0xa68u

const val NERR_DfsNoSuchShare: UInt = 0xa69u

const val NERR_DfsNotALeafVolume: UInt = 0xa6au

const val NERR_DfsLeafVolume: UInt = 0xa6bu

const val NERR_DfsVolumeHasMultipleServers: UInt = 0xa6cu

const val NERR_DfsCantCreateJunctionPoint: UInt = 0xa6du

const val NERR_DfsServerNotDfsAware: UInt = 0xa6eu

const val NERR_DfsBadRenamePath: UInt = 0xa6fu

const val NERR_DfsVolumeIsOffline: UInt = 0xa70u

const val NERR_DfsNoSuchServer: UInt = 0xa71u

const val NERR_DfsCyclicalName: UInt = 0xa72u

const val NERR_DfsNotSupportedInServerDfs: UInt = 0xa73u

const val NERR_DfsDuplicateService: UInt = 0xa74u

const val NERR_DfsCantRemoveLastServerShare: UInt = 0xa75u

const val NERR_DfsVolumeIsInterDfs: UInt = 0xa76u

const val NERR_DfsInconsistent: UInt = 0xa77u

const val NERR_DfsServerUpgraded: UInt = 0xa78u

const val NERR_DfsDataIsIdentical: UInt = 0xa79u

const val NERR_DfsCantRemoveDfsRoot: UInt = 0xa7au

const val NERR_DfsChildOrParentInDfs: UInt = 0xa7bu

const val NERR_DfsInternalError: UInt = 0xa82u

const val NERR_SetupAlreadyJoined: UInt = 0xa83u

const val NERR_SetupNotJoined: UInt = 0xa84u

const val NERR_SetupDomainController: UInt = 0xa85u

const val NERR_DefaultJoinRequired: UInt = 0xa86u

const val NERR_InvalidWorkgroupName: UInt = 0xa87u

const val NERR_NameUsesIncompatibleCodePage: UInt = 0xa88u

const val NERR_ComputerAccountNotFound: UInt = 0xa89u

const val NERR_PersonalSku: UInt = 0xa8au

const val NERR_SetupCheckDNSConfig: UInt = 0xa8bu

const val NERR_AlreadyCloudDomainJoined: UInt = 0xa8cu

const val NERR_PasswordMustChange: UInt = 0xa8du

const val NERR_AccountLockedOut: UInt = 0xa8eu

const val NERR_PasswordTooLong: UInt = 0xa8fu

const val NERR_PasswordNotComplexEnough: UInt = 0xa90u

const val NERR_PasswordFilterError: UInt = 0xa91u

const val NERR_NoOfflineJoinInfo: UInt = 0xa95u

const val NERR_BadOfflineJoinInfo: UInt = 0xa96u

const val NERR_CantCreateJoinInfo: UInt = 0xa97u

const val NERR_BadDomainJoinInfo: UInt = 0xa98u

const val NERR_JoinPerformedMustRestart: UInt = 0xa99u

const val NERR_NoJoinPending: UInt = 0xa9au

const val NERR_ValuesNotSet: UInt = 0xa9bu

const val NERR_CantVerifyHostname: UInt = 0xa9cu

const val NERR_CantLoadOfflineHive: UInt = 0xa9du

const val NERR_ConnectionInsecure: UInt = 0xa9eu

const val NERR_ProvisioningBlobUnsupported: UInt = 0xa9fu

const val NERR_DS8DCRequired: UInt = 0xaa0u

const val NERR_LDAPCapableDCRequired: UInt = 0xaa1u

const val NERR_DS8DCNotFound: UInt = 0xaa2u

const val NERR_TargetVersionUnsupported: UInt = 0xaa3u

const val NERR_InvalidMachineNameForJoin: UInt = 0xaa4u

const val NERR_DS9DCNotFound: UInt = 0xaa5u

const val NERR_PlainTextSecretsRequired: UInt = 0xaa6u

const val NERR_CannotUnjoinAadDomain: UInt = 0xaa7u

const val NERR_CannotUpdateAadHostName: UInt = 0xaa8u

const val NERR_DuplicateHostName: UInt = 0xaa9u

const val NERR_HostNameTooLong: UInt = 0xaaau

const val NERR_TooManyHostNames: UInt = 0xaabu

const val NERR_AccountReuseBlockedByPolicy: UInt = 0xaacu

const val MAX_NERR: UInt = 0xbb7u

const val UF_TEMP_DUPLICATE_ACCOUNT: UInt = 0x100u

const val UF_NORMAL_ACCOUNT: UInt = 0x200u

const val UF_INTERDOMAIN_TRUST_ACCOUNT: UInt = 0x800u

const val UF_WORKSTATION_TRUST_ACCOUNT: UInt = 0x1000u

const val UF_SERVER_TRUST_ACCOUNT: UInt = 0x2000u

const val UF_MNS_LOGON_ACCOUNT: UInt = 0x20000u

const val UF_NO_AUTH_DATA_REQUIRED: UInt = 0x2000000u

const val UF_PARTIAL_SECRETS_ACCOUNT: UInt = 0x4000000u

const val UF_USE_AES_KEYS: UInt = 0x8000000u

const val LG_INCLUDE_INDIRECT: UInt = 0x1u

const val USER_NAME_PARMNUM: UInt = 0x1u

const val USER_PASSWORD_PARMNUM: UInt = 0x3u

const val USER_PASSWORD_AGE_PARMNUM: UInt = 0x4u

const val USER_PRIV_PARMNUM: UInt = 0x5u

const val USER_HOME_DIR_PARMNUM: UInt = 0x6u

const val USER_COMMENT_PARMNUM: UInt = 0x7u

const val USER_FLAGS_PARMNUM: UInt = 0x8u

const val USER_SCRIPT_PATH_PARMNUM: UInt = 0x9u

const val USER_AUTH_FLAGS_PARMNUM: UInt = 0xau

const val USER_FULL_NAME_PARMNUM: UInt = 0xbu

const val USER_USR_COMMENT_PARMNUM: UInt = 0xcu

const val USER_PARMS_PARMNUM: UInt = 0xdu

const val USER_WORKSTATIONS_PARMNUM: UInt = 0xeu

const val USER_LAST_LOGON_PARMNUM: UInt = 0xfu

const val USER_LAST_LOGOFF_PARMNUM: UInt = 0x10u

const val USER_ACCT_EXPIRES_PARMNUM: UInt = 0x11u

const val USER_MAX_STORAGE_PARMNUM: UInt = 0x12u

const val USER_UNITS_PER_WEEK_PARMNUM: UInt = 0x13u

const val USER_LOGON_HOURS_PARMNUM: UInt = 0x14u

const val USER_PAD_PW_COUNT_PARMNUM: UInt = 0x15u

const val USER_NUM_LOGONS_PARMNUM: UInt = 0x16u

const val USER_LOGON_SERVER_PARMNUM: UInt = 0x17u

const val USER_COUNTRY_CODE_PARMNUM: UInt = 0x18u

const val USER_CODE_PAGE_PARMNUM: UInt = 0x19u

const val USER_PRIMARY_GROUP_PARMNUM: UInt = 0x33u

const val USER_PROFILE: UInt = 0x34u

const val USER_PROFILE_PARMNUM: UInt = 0x34u

const val USER_HOME_DIR_DRIVE_PARMNUM: UInt = 0x35u

const val NULL_USERSETINFO_PASSWD: String = "              "

const val UNITS_PER_DAY: UInt = 0x18u

const val USER_PRIV_MASK: UInt = 0x3u

const val MAX_PASSWD_LEN: UInt = 0x100u

const val DEF_MIN_PWLEN: UInt = 0x6u

const val DEF_PWUNIQUENESS: UInt = 0x5u

const val DEF_MAX_PWHIST: UInt = 0x8u

const val DEF_MAX_BADPW: UInt = 0x0u

const val VALIDATED_LOGON: UInt = 0x0u

const val PASSWORD_EXPIRED: UInt = 0x2u

const val NON_VALIDATED_LOGON: UInt = 0x3u

const val VALID_LOGOFF: UInt = 0x1u

const val MODALS_MIN_PASSWD_LEN_PARMNUM: UInt = 0x1u

const val MODALS_MAX_PASSWD_AGE_PARMNUM: UInt = 0x2u

const val MODALS_MIN_PASSWD_AGE_PARMNUM: UInt = 0x3u

const val MODALS_FORCE_LOGOFF_PARMNUM: UInt = 0x4u

const val MODALS_PASSWD_HIST_LEN_PARMNUM: UInt = 0x5u

const val MODALS_ROLE_PARMNUM: UInt = 0x6u

const val MODALS_PRIMARY_PARMNUM: UInt = 0x7u

const val MODALS_DOMAIN_NAME_PARMNUM: UInt = 0x8u

const val MODALS_DOMAIN_ID_PARMNUM: UInt = 0x9u

const val MODALS_LOCKOUT_DURATION_PARMNUM: UInt = 0xau

const val MODALS_LOCKOUT_OBSERVATION_WINDOW_PARMNUM: UInt = 0xbu

const val MODALS_LOCKOUT_THRESHOLD_PARMNUM: UInt = 0xcu

const val GROUPIDMASK: UInt = 0x8000u

const val GROUP_SPECIALGRP_USERS: String = "USERS"

const val GROUP_SPECIALGRP_ADMINS: String = "ADMINS"

const val GROUP_SPECIALGRP_GUESTS: String = "GUESTS"

const val GROUP_SPECIALGRP_LOCAL: String = "LOCAL"

const val GROUP_ALL_PARMNUM: UInt = 0x0u

const val GROUP_NAME_PARMNUM: UInt = 0x1u

const val GROUP_COMMENT_PARMNUM: UInt = 0x2u

const val GROUP_ATTRIBUTES_PARMNUM: UInt = 0x3u

const val LOCALGROUP_NAME_PARMNUM: UInt = 0x1u

const val LOCALGROUP_COMMENT_PARMNUM: UInt = 0x2u

const val MAXPERMENTRIES: UInt = 0x40u

const val ACCESS_NONE: UInt = 0x0u

const val ACCESS_GROUP: UInt = 0x8000u

const val ACCESS_AUDIT: UInt = 0x1u

const val ACCESS_SUCCESS_OPEN: UInt = 0x10u

const val ACCESS_SUCCESS_WRITE: UInt = 0x20u

const val ACCESS_SUCCESS_DELETE: UInt = 0x40u

const val ACCESS_SUCCESS_ACL: UInt = 0x80u

const val ACCESS_SUCCESS_MASK: UInt = 0xf0u

const val ACCESS_FAIL_OPEN: UInt = 0x100u

const val ACCESS_FAIL_WRITE: UInt = 0x200u

const val ACCESS_FAIL_DELETE: UInt = 0x400u

const val ACCESS_FAIL_ACL: UInt = 0x800u

const val ACCESS_FAIL_MASK: UInt = 0xf00u

const val ACCESS_FAIL_SHIFT: UInt = 0x4u

const val ACCESS_RESOURCE_NAME_PARMNUM: UInt = 0x1u

const val ACCESS_ATTR_PARMNUM: UInt = 0x2u

const val ACCESS_COUNT_PARMNUM: UInt = 0x3u

const val ACCESS_ACCESS_LIST_PARMNUM: UInt = 0x4u

const val ACCESS_LETTERS: String = "RWCXDAP         "

const val NET_VALIDATE_PASSWORD_LAST_SET: UInt = 0x1u

const val NET_VALIDATE_BAD_PASSWORD_TIME: UInt = 0x2u

const val NET_VALIDATE_LOCKOUT_TIME: UInt = 0x4u

const val NET_VALIDATE_BAD_PASSWORD_COUNT: UInt = 0x8u

const val NET_VALIDATE_PASSWORD_HISTORY_LENGTH: UInt = 0x10u

const val NET_VALIDATE_PASSWORD_HISTORY: UInt = 0x20u

const val NETLOGON_CONTROL_QUERY: UInt = 0x1u

const val NETLOGON_CONTROL_REPLICATE: UInt = 0x2u

const val NETLOGON_CONTROL_SYNCHRONIZE: UInt = 0x3u

const val NETLOGON_CONTROL_PDC_REPLICATE: UInt = 0x4u

const val NETLOGON_CONTROL_REDISCOVER: UInt = 0x5u

const val NETLOGON_CONTROL_TC_QUERY: UInt = 0x6u

const val NETLOGON_CONTROL_TRANSPORT_NOTIFY: UInt = 0x7u

const val NETLOGON_CONTROL_FIND_USER: UInt = 0x8u

const val NETLOGON_CONTROL_CHANGE_PASSWORD: UInt = 0x9u

const val NETLOGON_CONTROL_TC_VERIFY: UInt = 0xau

const val NETLOGON_CONTROL_FORCE_DNS_REG: UInt = 0xbu

const val NETLOGON_CONTROL_QUERY_DNS_REG: UInt = 0xcu

const val NETLOGON_CONTROL_QUERY_ENC_TYPES: UInt = 0xdu

const val NETLOGON_CONTROL_UNLOAD_NETLOGON_DLL: UInt = 0xfffbu

const val NETLOGON_CONTROL_BACKUP_CHANGE_LOG: UInt = 0xfffcu

const val NETLOGON_CONTROL_TRUNCATE_LOG: UInt = 0xfffdu

const val NETLOGON_CONTROL_SET_DBFLAG: UInt = 0xfffeu

const val NETLOGON_CONTROL_BREAKPOINT: UInt = 0xffffu

const val NETLOGON_REPLICATION_NEEDED: UInt = 0x1u

const val NETLOGON_REPLICATION_IN_PROGRESS: UInt = 0x2u

const val NETLOGON_FULL_SYNC_REPLICATION: UInt = 0x4u

const val NETLOGON_REDO_NEEDED: UInt = 0x8u

const val NETLOGON_HAS_IP: UInt = 0x10u

const val NETLOGON_HAS_TIMESERV: UInt = 0x20u

const val NETLOGON_DNS_UPDATE_FAILURE: UInt = 0x40u

const val NETLOGON_VERIFY_STATUS_RETURNED: UInt = 0x80u

const val SERVICE_ACCOUNT_PASSWORD: String = "_SA_{262E99C9-6160-4871-ACEC-4E61736B6F21}"

const val SERVICE_ACCOUNT_SECRET_PREFIX: String = "_SC_{262E99C9-6160-4871-ACEC-4E61736B6F21}_"

const val DELEGATED_MANAGED_SERVICE_ACCOUNT_PASSWORD: String = "_SA_{F8262F4C-499B-4770-88B4-A75C91D0D8E9}"

val ServiceAccountPasswordGUID: CValue<GUID> get() = guidOf(0x262e99c9u, 0x6160u, 0x4871u, 0xacec4e61736b6f21uL)

const val SERVICE_ACCOUNT_FLAG_LINK_TO_HOST_ONLY: Int = 1

const val SERVICE_ACCOUNT_FLAG_ADD_AGAINST_RODC: Int = 2

const val SERVICE_ACCOUNT_FLAG_UNLINK_FROM_HOST_ONLY: Int = 1

const val SERVICE_ACCOUNT_FLAG_REMOVE_OFFLINE: Int = 2

const val ALERTER_MAILSLOT: String = "\\\\.\\MAILSLOT\\Alerter"

const val ALERT_PRINT_EVENT: String = "PRINTING"

const val ALERT_MESSAGE_EVENT: String = "MESSAGE"

const val ALERT_ERRORLOG_EVENT: String = "ERRORLOG"

const val ALERT_ADMIN_EVENT: String = "ADMIN"

const val ALERT_USER_EVENT: String = "USER"

const val PRJOB_QSTATUS: UInt = 0x3u

const val PRJOB_DEVSTATUS: UInt = 0x1fcu

const val PRJOB_COMPLETE: UInt = 0x4u

const val PRJOB_INTERV: UInt = 0x8u

const val PRJOB_ERROR: UInt = 0x10u

const val PRJOB_DESTOFFLINE: UInt = 0x20u

const val PRJOB_DESTPAUSED: UInt = 0x40u

const val PRJOB_NOTIFY: UInt = 0x80u

const val PRJOB_DESTNOPAPER: UInt = 0x100u

const val PRJOB_DELETED: UInt = 0x8000u

const val PRJOB_QS_QUEUED: UInt = 0x0u

const val PRJOB_QS_PAUSED: UInt = 0x1u

const val PRJOB_QS_SPOOLING: UInt = 0x2u

const val PRJOB_QS_PRINTING: UInt = 0x3u

const val JOB_RUN_PERIODICALLY: UInt = 0x1u

const val JOB_EXEC_ERROR: UInt = 0x2u

const val JOB_RUNS_TODAY: UInt = 0x4u

const val JOB_ADD_CURRENT_DATE: UInt = 0x8u

const val JOB_NONINTERACTIVE: UInt = 0x10u

const val LOGFLAGS_FORWARD: UInt = 0x0u

const val LOGFLAGS_BACKWARD: UInt = 0x1u

const val LOGFLAGS_SEEK: UInt = 0x2u

const val ACTION_LOCKOUT: UInt = 0x0u

const val ACTION_ADMINUNLOCK: UInt = 0x1u

const val AE_SRVSTATUS_: UInt = 0x0u

const val AE_SESSLOGON_: UInt = 0x1u

const val AE_SESSLOGOFF_: UInt = 0x2u

const val AE_SESSPWERR_: UInt = 0x3u

const val AE_CONNSTART_: UInt = 0x4u

const val AE_CONNSTOP_: UInt = 0x5u

const val AE_CONNREJ_: UInt = 0x6u

const val AE_RESACCESS_: UInt = 0x7u

const val AE_RESACCESSREJ_: UInt = 0x8u

const val AE_CLOSEFILE_: UInt = 0x9u

const val AE_SERVICESTAT_: UInt = 0xbu

const val AE_ACLMOD_: UInt = 0xcu

const val AE_UASMOD_: UInt = 0xdu

const val AE_NETLOGON_: UInt = 0xeu

const val AE_NETLOGOFF_: UInt = 0xfu

const val AE_NETLOGDENIED: UInt = 0x10u

const val AE_ACCLIMITEXCD: UInt = 0x11u

const val AE_RESACCESS2: UInt = 0x12u

const val AE_ACLMODFAIL: UInt = 0x13u

const val AE_LOCKOUT_: UInt = 0x14u

const val AE_GENERIC_TYPE: UInt = 0x15u

const val AE_SRVSTART: UInt = 0x0u

const val AE_SRVPAUSED: UInt = 0x1u

const val AE_SRVCONT: UInt = 0x2u

const val AE_SRVSTOP: UInt = 0x3u

const val AE_GUEST: UInt = 0x0u

const val AE_USER: UInt = 0x1u

const val AE_ADMIN: UInt = 0x2u

const val AE_NORMAL: UInt = 0x0u

const val AE_USERLIMIT: UInt = 0x0u

const val AE_GENERAL: UInt = 0x0u

const val AE_ERROR: UInt = 0x1u

const val AE_SESSDIS: UInt = 0x1u

const val AE_BADPW: UInt = 0x1u

const val AE_AUTODIS: UInt = 0x2u

const val AE_UNSHARE: UInt = 0x2u

const val AE_ADMINPRIVREQD: UInt = 0x2u

const val AE_ADMINDIS: UInt = 0x3u

const val AE_NOACCESSPERM: UInt = 0x3u

const val AE_ACCRESTRICT: UInt = 0x4u

const val AE_NORMAL_CLOSE: UInt = 0x0u

const val AE_SES_CLOSE: UInt = 0x1u

const val AE_ADMIN_CLOSE: UInt = 0x2u

const val AE_LIM_UNKNOWN: UInt = 0x0u

const val AE_LIM_LOGONHOURS: UInt = 0x1u

const val AE_LIM_EXPIRED: UInt = 0x2u

const val AE_LIM_INVAL_WKSTA: UInt = 0x3u

const val AE_LIM_DISABLED: UInt = 0x4u

const val AE_LIM_DELETED: UInt = 0x5u

const val AE_MOD: UInt = 0x0u

const val AE_DELETE: UInt = 0x1u

const val AE_ADD: UInt = 0x2u

const val AE_UAS_USER: UInt = 0x0u

const val AE_UAS_GROUP: UInt = 0x1u

const val AE_UAS_MODALS: UInt = 0x2u

const val SVAUD_SERVICE: UInt = 0x1u

const val SVAUD_GOODSESSLOGON: UInt = 0x6u

const val SVAUD_BADSESSLOGON: UInt = 0x18u

const val SVAUD_GOODNETLOGON: UInt = 0x60u

const val SVAUD_BADNETLOGON: UInt = 0x180u

const val SVAUD_GOODUSE: UInt = 0x600u

const val SVAUD_BADUSE: UInt = 0x1800u

const val SVAUD_USERLIST: UInt = 0x2000u

const val SVAUD_PERMISSIONS: UInt = 0x4000u

const val SVAUD_RESOURCE: UInt = 0x8000u

const val SVAUD_LOGONLIM: UInt = 0x10000u

const val AA_AUDIT_ALL: UInt = 0x1u

const val AA_A_OWNER: UInt = 0x4u

const val AA_CLOSE: UInt = 0x8u

const val AA_S_OPEN: UInt = 0x10u

const val AA_S_WRITE: UInt = 0x20u

const val AA_S_CREATE: UInt = 0x20u

const val AA_S_DELETE: UInt = 0x40u

const val AA_S_ACL: UInt = 0x80u

const val AA_F_OPEN: UInt = 0x100u

const val AA_F_WRITE: UInt = 0x200u

const val AA_F_CREATE: UInt = 0x200u

const val AA_F_DELETE: UInt = 0x400u

const val AA_F_ACL: UInt = 0x800u

const val AA_A_OPEN: UInt = 0x1000u

const val AA_A_WRITE: UInt = 0x2000u

const val AA_A_CREATE: UInt = 0x2000u

const val AA_A_DELETE: UInt = 0x4000u

const val AA_A_ACL: UInt = 0x8000u

const val ERRLOG_BASE: UInt = 0xc1cu

const val NELOG_Internal_Error: UInt = 0xc1cu

const val NELOG_Resource_Shortage: UInt = 0xc1du

const val NELOG_Unable_To_Lock_Segment: UInt = 0xc1eu

const val NELOG_Unable_To_Unlock_Segment: UInt = 0xc1fu

const val NELOG_Uninstall_Service: UInt = 0xc20u

const val NELOG_Init_Exec_Fail: UInt = 0xc21u

const val NELOG_Ncb_Error: UInt = 0xc22u

const val NELOG_Net_Not_Started: UInt = 0xc23u

const val NELOG_Ioctl_Error: UInt = 0xc24u

const val NELOG_System_Semaphore: UInt = 0xc25u

const val NELOG_Init_OpenCreate_Err: UInt = 0xc26u

const val NELOG_NetBios: UInt = 0xc27u

const val NELOG_SMB_Illegal: UInt = 0xc28u

const val NELOG_Service_Fail: UInt = 0xc29u

const val NELOG_Entries_Lost: UInt = 0xc2au

const val NELOG_Init_Seg_Overflow: UInt = 0xc30u

const val NELOG_Srv_No_Mem_Grow: UInt = 0xc31u

const val NELOG_Access_File_Bad: UInt = 0xc32u

const val NELOG_Srvnet_Not_Started: UInt = 0xc33u

const val NELOG_Init_Chardev_Err: UInt = 0xc34u

const val NELOG_Remote_API: UInt = 0xc35u

const val NELOG_Ncb_TooManyErr: UInt = 0xc36u

const val NELOG_Mailslot_err: UInt = 0xc37u

const val NELOG_ReleaseMem_Alert: UInt = 0xc38u

const val NELOG_AT_cannot_write: UInt = 0xc39u

const val NELOG_Cant_Make_Msg_File: UInt = 0xc3au

const val NELOG_Exec_Netservr_NoMem: UInt = 0xc3bu

const val NELOG_Server_Lock_Failure: UInt = 0xc3cu

const val NELOG_Msg_Shutdown: UInt = 0xc44u

const val NELOG_Msg_Sem_Shutdown: UInt = 0xc45u

const val NELOG_Msg_Log_Err: UInt = 0xc4eu

const val NELOG_VIO_POPUP_ERR: UInt = 0xc4fu

const val NELOG_Msg_Unexpected_SMB_Type: UInt = 0xc50u

const val NELOG_Wksta_Infoseg: UInt = 0xc58u

const val NELOG_Wksta_Compname: UInt = 0xc59u

const val NELOG_Wksta_BiosThreadFailure: UInt = 0xc5au

const val NELOG_Wksta_IniSeg: UInt = 0xc5bu

const val NELOG_Wksta_HostTab_Full: UInt = 0xc5cu

const val NELOG_Wksta_Bad_Mailslot_SMB: UInt = 0xc5du

const val NELOG_Wksta_UASInit: UInt = 0xc5eu

const val NELOG_Wksta_SSIRelogon: UInt = 0xc5fu

const val NELOG_Build_Name: UInt = 0xc62u

const val NELOG_Name_Expansion: UInt = 0xc63u

const val NELOG_Message_Send: UInt = 0xc64u

const val NELOG_Mail_Slt_Err: UInt = 0xc65u

const val NELOG_AT_cannot_read: UInt = 0xc66u

const val NELOG_AT_sched_err: UInt = 0xc67u

const val NELOG_AT_schedule_file_created: UInt = 0xc68u

const val NELOG_Srvnet_NB_Open: UInt = 0xc69u

const val NELOG_AT_Exec_Err: UInt = 0xc6au

const val NELOG_Lazy_Write_Err: UInt = 0xc6cu

const val NELOG_HotFix: UInt = 0xc6du

const val NELOG_HardErr_From_Server: UInt = 0xc6eu

const val NELOG_LocalSecFail1: UInt = 0xc6fu

const val NELOG_LocalSecFail2: UInt = 0xc70u

const val NELOG_LocalSecFail3: UInt = 0xc71u

const val NELOG_LocalSecGeneralFail: UInt = 0xc72u

const val NELOG_NetWkSta_Internal_Error: UInt = 0xc76u

const val NELOG_NetWkSta_No_Resource: UInt = 0xc77u

const val NELOG_NetWkSta_SMB_Err: UInt = 0xc78u

const val NELOG_NetWkSta_VC_Err: UInt = 0xc79u

const val NELOG_NetWkSta_Stuck_VC_Err: UInt = 0xc7au

const val NELOG_NetWkSta_NCB_Err: UInt = 0xc7bu

const val NELOG_NetWkSta_Write_Behind_Err: UInt = 0xc7cu

const val NELOG_NetWkSta_Reset_Err: UInt = 0xc7du

const val NELOG_NetWkSta_Too_Many: UInt = 0xc7eu

const val NELOG_Srv_Thread_Failure: UInt = 0xc84u

const val NELOG_Srv_Close_Failure: UInt = 0xc85u

const val NELOG_ReplUserCurDir: UInt = 0xc86u

const val NELOG_ReplCannotMasterDir: UInt = 0xc87u

const val NELOG_ReplUpdateError: UInt = 0xc88u

const val NELOG_ReplLostMaster: UInt = 0xc89u

const val NELOG_NetlogonAuthDCFail: UInt = 0xc8au

const val NELOG_ReplLogonFailed: UInt = 0xc8bu

const val NELOG_ReplNetErr: UInt = 0xc8cu

const val NELOG_ReplMaxFiles: UInt = 0xc8du

const val NELOG_ReplMaxTreeDepth: UInt = 0xc8eu

const val NELOG_ReplBadMsg: UInt = 0xc8fu

const val NELOG_ReplSysErr: UInt = 0xc90u

const val NELOG_ReplUserLoged: UInt = 0xc91u

const val NELOG_ReplBadImport: UInt = 0xc92u

const val NELOG_ReplBadExport: UInt = 0xc93u

const val NELOG_ReplSignalFileErr: UInt = 0xc94u

const val NELOG_DiskFT: UInt = 0xc95u

const val NELOG_ReplAccessDenied: UInt = 0xc96u

const val NELOG_NetlogonFailedPrimary: UInt = 0xc97u

const val NELOG_NetlogonPasswdSetFailed: UInt = 0xc98u

const val NELOG_NetlogonTrackingError: UInt = 0xc99u

const val NELOG_NetlogonSyncError: UInt = 0xc9au

const val NELOG_NetlogonRequireSignOrSealError: UInt = 0xc9bu

const val NELOG_UPS_PowerOut: UInt = 0xc9eu

const val NELOG_UPS_Shutdown: UInt = 0xc9fu

const val NELOG_UPS_CmdFileError: UInt = 0xca0u

const val NELOG_UPS_CannotOpenDriver: UInt = 0xca1u

const val NELOG_UPS_PowerBack: UInt = 0xca2u

const val NELOG_UPS_CmdFileConfig: UInt = 0xca3u

const val NELOG_UPS_CmdFileExec: UInt = 0xca4u

const val NELOG_Missing_Parameter: UInt = 0xcb2u

const val NELOG_Invalid_Config_Line: UInt = 0xcb3u

const val NELOG_Invalid_Config_File: UInt = 0xcb4u

const val NELOG_File_Changed: UInt = 0xcb5u

const val NELOG_Files_Dont_Fit: UInt = 0xcb6u

const val NELOG_Wrong_DLL_Version: UInt = 0xcb7u

const val NELOG_Error_in_DLL: UInt = 0xcb8u

const val NELOG_System_Error: UInt = 0xcb9u

const val NELOG_FT_ErrLog_Too_Large: UInt = 0xcbau

const val NELOG_FT_Update_In_Progress: UInt = 0xcbbu

const val NELOG_Joined_Domain: UInt = 0xcbcu

const val NELOG_Joined_Workgroup: UInt = 0xcbdu

const val NELOG_OEM_Code: UInt = 0xce3u

const val ERRLOG2_BASE: UInt = 0x1644u

const val NELOG_NetlogonSSIInitError: UInt = 0x1644u

const val NELOG_NetlogonFailedToUpdateTrustList: UInt = 0x1645u

const val NELOG_NetlogonFailedToAddRpcInterface: UInt = 0x1646u

const val NELOG_NetlogonFailedToReadMailslot: UInt = 0x1647u

const val NELOG_NetlogonFailedToRegisterSC: UInt = 0x1648u

const val NELOG_NetlogonChangeLogCorrupt: UInt = 0x1649u

const val NELOG_NetlogonFailedToCreateShare: UInt = 0x164au

const val NELOG_NetlogonDownLevelLogonFailed: UInt = 0x164bu

const val NELOG_NetlogonDownLevelLogoffFailed: UInt = 0x164cu

const val NELOG_NetlogonNTLogonFailed: UInt = 0x164du

const val NELOG_NetlogonNTLogoffFailed: UInt = 0x164eu

const val NELOG_NetlogonPartialSyncCallSuccess: UInt = 0x164fu

const val NELOG_NetlogonPartialSyncCallFailed: UInt = 0x1650u

const val NELOG_NetlogonFullSyncCallSuccess: UInt = 0x1651u

const val NELOG_NetlogonFullSyncCallFailed: UInt = 0x1652u

const val NELOG_NetlogonPartialSyncSuccess: UInt = 0x1653u

const val NELOG_NetlogonPartialSyncFailed: UInt = 0x1654u

const val NELOG_NetlogonFullSyncSuccess: UInt = 0x1655u

const val NELOG_NetlogonFullSyncFailed: UInt = 0x1656u

const val NELOG_NetlogonAuthNoDomainController: UInt = 0x1657u

const val NELOG_NetlogonAuthNoTrustLsaSecret: UInt = 0x1658u

const val NELOG_NetlogonAuthNoTrustSamAccount: UInt = 0x1659u

const val NELOG_NetlogonServerAuthFailed: UInt = 0x165au

const val NELOG_NetlogonServerAuthNoTrustSamAccount: UInt = 0x165bu

const val NELOG_FailedToRegisterSC: UInt = 0x165cu

const val NELOG_FailedToSetServiceStatus: UInt = 0x165du

const val NELOG_FailedToGetComputerName: UInt = 0x165eu

const val NELOG_DriverNotLoaded: UInt = 0x165fu

const val NELOG_NoTranportLoaded: UInt = 0x1660u

const val NELOG_NetlogonFailedDomainDelta: UInt = 0x1661u

const val NELOG_NetlogonFailedGlobalGroupDelta: UInt = 0x1662u

const val NELOG_NetlogonFailedLocalGroupDelta: UInt = 0x1663u

const val NELOG_NetlogonFailedUserDelta: UInt = 0x1664u

const val NELOG_NetlogonFailedPolicyDelta: UInt = 0x1665u

const val NELOG_NetlogonFailedTrustedDomainDelta: UInt = 0x1666u

const val NELOG_NetlogonFailedAccountDelta: UInt = 0x1667u

const val NELOG_NetlogonFailedSecretDelta: UInt = 0x1668u

const val NELOG_NetlogonSystemError: UInt = 0x1669u

const val NELOG_NetlogonDuplicateMachineAccounts: UInt = 0x166au

const val NELOG_NetlogonTooManyGlobalGroups: UInt = 0x166bu

const val NELOG_NetlogonBrowserDriver: UInt = 0x166cu

const val NELOG_NetlogonAddNameFailure: UInt = 0x166du

const val NELOG_RplMessages: UInt = 0x166eu

const val NELOG_RplXnsBoot: UInt = 0x166fu

const val NELOG_RplSystem: UInt = 0x1670u

const val NELOG_RplWkstaTimeout: UInt = 0x1671u

const val NELOG_RplWkstaFileOpen: UInt = 0x1672u

const val NELOG_RplWkstaFileRead: UInt = 0x1673u

const val NELOG_RplWkstaMemory: UInt = 0x1674u

const val NELOG_RplWkstaFileChecksum: UInt = 0x1675u

const val NELOG_RplWkstaFileLineCount: UInt = 0x1676u

const val NELOG_RplWkstaBbcFile: UInt = 0x1677u

const val NELOG_RplWkstaFileSize: UInt = 0x1678u

const val NELOG_RplWkstaInternal: UInt = 0x1679u

const val NELOG_RplWkstaWrongVersion: UInt = 0x167au

const val NELOG_RplWkstaNetwork: UInt = 0x167bu

const val NELOG_RplAdapterResource: UInt = 0x167cu

const val NELOG_RplFileCopy: UInt = 0x167du

const val NELOG_RplFileDelete: UInt = 0x167eu

const val NELOG_RplFilePerms: UInt = 0x167fu

const val NELOG_RplCheckConfigs: UInt = 0x1680u

const val NELOG_RplCreateProfiles: UInt = 0x1681u

const val NELOG_RplRegistry: UInt = 0x1682u

const val NELOG_RplReplaceRPLDISK: UInt = 0x1683u

const val NELOG_RplCheckSecurity: UInt = 0x1684u

const val NELOG_RplBackupDatabase: UInt = 0x1685u

const val NELOG_RplInitDatabase: UInt = 0x1686u

const val NELOG_RplRestoreDatabaseFailure: UInt = 0x1687u

const val NELOG_RplRestoreDatabaseSuccess: UInt = 0x1688u

const val NELOG_RplInitRestoredDatabase: UInt = 0x1689u

const val NELOG_NetlogonSessionTypeWrong: UInt = 0x168au

const val NELOG_RplUpgradeDBTo40: UInt = 0x168bu

const val NELOG_NetlogonLanmanBdcsNotAllowed: UInt = 0x168cu

const val NELOG_NetlogonNoDynamicDns: UInt = 0x168du

const val NELOG_NetlogonDynamicDnsRegisterFailure: UInt = 0x168eu

const val NELOG_NetlogonDynamicDnsDeregisterFailure: UInt = 0x168fu

const val NELOG_NetlogonFailedFileCreate: UInt = 0x1690u

const val NELOG_NetlogonGetSubnetToSite: UInt = 0x1691u

const val NELOG_NetlogonNoSiteForClient: UInt = 0x1692u

const val NELOG_NetlogonBadSiteName: UInt = 0x1693u

const val NELOG_NetlogonBadSubnetName: UInt = 0x1694u

const val NELOG_NetlogonDynamicDnsServerFailure: UInt = 0x1695u

const val NELOG_NetlogonDynamicDnsFailure: UInt = 0x1696u

const val NELOG_NetlogonRpcCallCancelled: UInt = 0x1697u

const val NELOG_NetlogonDcSiteCovered: UInt = 0x1698u

const val NELOG_NetlogonDcSiteNotCovered: UInt = 0x1699u

const val NELOG_NetlogonGcSiteCovered: UInt = 0x169au

const val NELOG_NetlogonGcSiteNotCovered: UInt = 0x169bu

const val NELOG_NetlogonFailedSpnUpdate: UInt = 0x169cu

const val NELOG_NetlogonFailedDnsHostNameUpdate: UInt = 0x169du

const val NELOG_NetlogonAuthNoUplevelDomainController: UInt = 0x169eu

const val NELOG_NetlogonAuthDomainDowngraded: UInt = 0x169fu

const val NELOG_NetlogonNdncSiteCovered: UInt = 0x16a0u

const val NELOG_NetlogonNdncSiteNotCovered: UInt = 0x16a1u

const val NELOG_NetlogonDcOldSiteCovered: UInt = 0x16a2u

const val NELOG_NetlogonDcSiteNotCoveredAuto: UInt = 0x16a3u

const val NELOG_NetlogonGcOldSiteCovered: UInt = 0x16a4u

const val NELOG_NetlogonGcSiteNotCoveredAuto: UInt = 0x16a5u

const val NELOG_NetlogonNdncOldSiteCovered: UInt = 0x16a6u

const val NELOG_NetlogonNdncSiteNotCoveredAuto: UInt = 0x16a7u

const val NELOG_NetlogonSpnMultipleSamAccountNames: UInt = 0x16a8u

const val NELOG_NetlogonSpnCrackNamesFailure: UInt = 0x16a9u

const val NELOG_NetlogonNoAddressToSiteMapping: UInt = 0x16aau

const val NELOG_NetlogonInvalidGenericParameterValue: UInt = 0x16abu

const val NELOG_NetlogonInvalidDwordParameterValue: UInt = 0x16acu

const val NELOG_NetlogonServerAuthFailedNoAccount: UInt = 0x16adu

const val NELOG_NetlogonNoDynamicDnsManual: UInt = 0x16aeu

const val NELOG_NetlogonNoSiteForClients: UInt = 0x16afu

const val NELOG_NetlogonDnsDeregAborted: UInt = 0x16b0u

const val NELOG_NetlogonRpcPortRequestFailure: UInt = 0x16b1u

const val NELOG_NetlogonPartialSiteMappingForClients: UInt = 0x16b2u

const val NELOG_NetlogonRemoteDynamicDnsRegisterFailure: UInt = 0x16b3u

const val NELOG_NetlogonRemoteDynamicDnsDeregisterFailure: UInt = 0x16b4u

const val NELOG_NetlogonRejectedRemoteDynamicDnsRegister: UInt = 0x16b5u

const val NELOG_NetlogonRejectedRemoteDynamicDnsDeregister: UInt = 0x16b6u

const val NELOG_NetlogonRemoteDynamicDnsUpdateRequestFailure: UInt = 0x16b7u

const val NELOG_NetlogonUserValidationReqInitialTimeOut: UInt = 0x16b8u

const val NELOG_NetlogonUserValidationReqRecurringTimeOut: UInt = 0x16b9u

const val NELOG_NetlogonUserValidationReqWaitInitialWarning: UInt = 0x16bau

const val NELOG_NetlogonUserValidationReqWaitRecurringWarning: UInt = 0x16bbu

const val NELOG_NetlogonFailedToAddAuthzRpcInterface: UInt = 0x16bcu

const val NELOG_NetLogonFailedToInitializeAuthzRm: UInt = 0x16bdu

const val NELOG_NetLogonFailedToInitializeRPCSD: UInt = 0x16beu

const val NELOG_NetlogonMachinePasswdSetSucceeded: UInt = 0x16bfu

const val NELOG_NetlogonMsaPasswdSetSucceeded: UInt = 0x16c0u

const val NELOG_NetlogonDnsHostNameLowerCasingFailed: UInt = 0x16c1u

const val NETLOG_NetlogonNonWindowsSupportsSecureRpc: UInt = 0x16c2u

const val NETLOG_NetlogonUnsecureRpcClient: UInt = 0x16c3u

const val NETLOG_NetlogonUnsecureRpcTrust: UInt = 0x16c4u

const val NETLOG_NetlogonUnsecuredRpcMachineTemporarilyAllowed: UInt = 0x16c5u

const val NETLOG_NetlogonUnsecureRpcMachineAllowedBySsdl: UInt = 0x16c6u

const val NETLOG_NetlogonUnsecureRpcTrustAllowedBySsdl: UInt = 0x16c7u

const val NETLOG_PassThruFilterError_Summary_AdminOverride: UInt = 0x16c8u

const val NETLOG_PassThruFilterError_Summary_Blocked: UInt = 0x16c9u

const val NETLOG_PassThruFilterError_Request_AdminOverride: UInt = 0x16cau

const val NETLOG_PassThruFilterError_Request_Blocked: UInt = 0x16cbu

const val NETLOG_NetlogonRpcBacklogLimitSet: UInt = 0x16ccu

const val NETLOG_NetlogonRpcBacklogLimitFailure: UInt = 0x16cdu

const val NETSETUP_ACCT_DELETE: UInt = 0x4u

const val NETSETUP_DNS_NAME_CHANGES_ONLY: UInt = 0x1000u

const val NETSETUP_INSTALL_INVOCATION: UInt = 0x40000u

const val NETSETUP_ALT_SAMACCOUNTNAME: UInt = 0x20000u

const val NET_IGNORE_UNSUPPORTED_FLAGS: UInt = 0x1u

const val NETSETUP_PROVISION_PERSISTENTSITE: UInt = 0x20u

const val NETSETUP_PROVISION_CHECK_PWD_ONLY: UInt = 0x80000000u

const val NETSETUP_PROVISIONING_PARAMS_WIN8_VERSION: UInt = 0x1u

const val NETSETUP_PROVISIONING_PARAMS_CURRENT_VERSION: UInt = 0x2u

const val MSGNAME_NOT_FORWARDED: UInt = 0x0u

const val MSGNAME_FORWARDED_TO: UInt = 0x4u

const val MSGNAME_FORWARDED_FROM: UInt = 0x10u

const val SUPPORTS_ANY: Int = -1

const val NO_PERMISSION_REQUIRED: UInt = 0x1u

const val ALLOCATE_RESPONSE: UInt = 0x2u

const val USE_SPECIFIC_TRANSPORT: UInt = 0x80000000u

const val SV_PLATFORM_ID_OS2: UInt = 0x190u

const val SV_PLATFORM_ID_NT: UInt = 0x1f4u

const val MAJOR_VERSION_MASK: UInt = 0xfu

const val SV_NODISC: Int = -1

const val SV_PLATFORM_ID_PARMNUM: UInt = 0x65u

const val SV_NAME_PARMNUM: UInt = 0x66u

const val SV_VERSION_MAJOR_PARMNUM: UInt = 0x67u

const val SV_VERSION_MINOR_PARMNUM: UInt = 0x68u

const val SV_TYPE_PARMNUM: UInt = 0x69u

const val SV_COMMENT_PARMNUM: UInt = 0x5u

const val SV_USERS_PARMNUM: UInt = 0x6bu

const val SV_DISC_PARMNUM: UInt = 0xau

const val SV_HIDDEN_PARMNUM: UInt = 0x10u

const val SV_ANNOUNCE_PARMNUM: UInt = 0x11u

const val SV_ANNDELTA_PARMNUM: UInt = 0x12u

const val SV_USERPATH_PARMNUM: UInt = 0x70u

const val SV_ULIST_MTIME_PARMNUM: UInt = 0x191u

const val SV_GLIST_MTIME_PARMNUM: UInt = 0x192u

const val SV_ALIST_MTIME_PARMNUM: UInt = 0x193u

const val SV_ALERTS_PARMNUM: UInt = 0xbu

const val SV_SECURITY_PARMNUM: UInt = 0x195u

const val SV_NUMADMIN_PARMNUM: UInt = 0x196u

const val SV_LANMASK_PARMNUM: UInt = 0x197u

const val SV_GUESTACC_PARMNUM: UInt = 0x198u

const val SV_CHDEVQ_PARMNUM: UInt = 0x19au

const val SV_CHDEVJOBS_PARMNUM: UInt = 0x19bu

const val SV_CONNECTIONS_PARMNUM: UInt = 0x19cu

const val SV_SHARES_PARMNUM: UInt = 0x19du

const val SV_OPENFILES_PARMNUM: UInt = 0x19eu

const val SV_SESSREQS_PARMNUM: UInt = 0x1a1u

const val SV_ACTIVELOCKS_PARMNUM: UInt = 0x1a3u

const val SV_NUMREQBUF_PARMNUM: UInt = 0x1a4u

const val SV_NUMBIGBUF_PARMNUM: UInt = 0x1a6u

const val SV_NUMFILETASKS_PARMNUM: UInt = 0x1a7u

const val SV_ALERTSCHED_PARMNUM: UInt = 0x25u

const val SV_ERRORALERT_PARMNUM: UInt = 0x26u

const val SV_LOGONALERT_PARMNUM: UInt = 0x27u

const val SV_ACCESSALERT_PARMNUM: UInt = 0x28u

const val SV_DISKALERT_PARMNUM: UInt = 0x29u

const val SV_NETIOALERT_PARMNUM: UInt = 0x2au

const val SV_MAXAUDITSZ_PARMNUM: UInt = 0x2bu

const val SV_SRVHEURISTICS_PARMNUM: UInt = 0x1afu

const val SV_SESSOPENS_PARMNUM: UInt = 0x1f5u

const val SV_SESSVCS_PARMNUM: UInt = 0x1f6u

const val SV_OPENSEARCH_PARMNUM: UInt = 0x1f7u

const val SV_SIZREQBUF_PARMNUM: UInt = 0x1f8u

const val SV_INITWORKITEMS_PARMNUM: UInt = 0x1f9u

const val SV_MAXWORKITEMS_PARMNUM: UInt = 0x1fau

const val SV_RAWWORKITEMS_PARMNUM: UInt = 0x1fbu

const val SV_IRPSTACKSIZE_PARMNUM: UInt = 0x1fcu

const val SV_MAXRAWBUFLEN_PARMNUM: UInt = 0x1fdu

const val SV_SESSUSERS_PARMNUM: UInt = 0x1feu

const val SV_SESSCONNS_PARMNUM: UInt = 0x1ffu

const val SV_MAXNONPAGEDMEMORYUSAGE_PARMNUM: UInt = 0x200u

const val SV_MAXPAGEDMEMORYUSAGE_PARMNUM: UInt = 0x201u

const val SV_ENABLESOFTCOMPAT_PARMNUM: UInt = 0x202u

const val SV_ENABLEFORCEDLOGOFF_PARMNUM: UInt = 0x203u

const val SV_TIMESOURCE_PARMNUM: UInt = 0x204u

const val SV_ACCEPTDOWNLEVELAPIS_PARMNUM: UInt = 0x205u

const val SV_LMANNOUNCE_PARMNUM: UInt = 0x206u

const val SV_DOMAIN_PARMNUM: UInt = 0x207u

const val SV_MAXCOPYREADLEN_PARMNUM: UInt = 0x208u

const val SV_MAXCOPYWRITELEN_PARMNUM: UInt = 0x209u

const val SV_MINKEEPSEARCH_PARMNUM: UInt = 0x20au

const val SV_MAXKEEPSEARCH_PARMNUM: UInt = 0x20bu

const val SV_MINKEEPCOMPLSEARCH_PARMNUM: UInt = 0x20cu

const val SV_MAXKEEPCOMPLSEARCH_PARMNUM: UInt = 0x20du

const val SV_THREADCOUNTADD_PARMNUM: UInt = 0x20eu

const val SV_NUMBLOCKTHREADS_PARMNUM: UInt = 0x20fu

const val SV_SCAVTIMEOUT_PARMNUM: UInt = 0x210u

const val SV_MINRCVQUEUE_PARMNUM: UInt = 0x211u

const val SV_MINFREEWORKITEMS_PARMNUM: UInt = 0x212u

const val SV_XACTMEMSIZE_PARMNUM: UInt = 0x213u

const val SV_THREADPRIORITY_PARMNUM: UInt = 0x214u

const val SV_MAXMPXCT_PARMNUM: UInt = 0x215u

const val SV_OPLOCKBREAKWAIT_PARMNUM: UInt = 0x216u

const val SV_OPLOCKBREAKRESPONSEWAIT_PARMNUM: UInt = 0x217u

const val SV_ENABLEOPLOCKS_PARMNUM: UInt = 0x218u

const val SV_ENABLEOPLOCKFORCECLOSE_PARMNUM: UInt = 0x219u

const val SV_ENABLEFCBOPENS_PARMNUM: UInt = 0x21au

const val SV_ENABLERAW_PARMNUM: UInt = 0x21bu

const val SV_ENABLESHAREDNETDRIVES_PARMNUM: UInt = 0x21cu

const val SV_MINFREECONNECTIONS_PARMNUM: UInt = 0x21du

const val SV_MAXFREECONNECTIONS_PARMNUM: UInt = 0x21eu

const val SV_INITSESSTABLE_PARMNUM: UInt = 0x21fu

const val SV_INITCONNTABLE_PARMNUM: UInt = 0x220u

const val SV_INITFILETABLE_PARMNUM: UInt = 0x221u

const val SV_INITSEARCHTABLE_PARMNUM: UInt = 0x222u

const val SV_ALERTSCHEDULE_PARMNUM: UInt = 0x223u

const val SV_ERRORTHRESHOLD_PARMNUM: UInt = 0x224u

const val SV_NETWORKERRORTHRESHOLD_PARMNUM: UInt = 0x225u

const val SV_DISKSPACETHRESHOLD_PARMNUM: UInt = 0x226u

const val SV_MAXLINKDELAY_PARMNUM: UInt = 0x228u

const val SV_MINLINKTHROUGHPUT_PARMNUM: UInt = 0x229u

const val SV_LINKINFOVALIDTIME_PARMNUM: UInt = 0x22au

const val SV_SCAVQOSINFOUPDATETIME_PARMNUM: UInt = 0x22bu

const val SV_MAXWORKITEMIDLETIME_PARMNUM: UInt = 0x22cu

const val SV_MAXRAWWORKITEMS_PARMNUM: UInt = 0x22du

const val SV_PRODUCTTYPE_PARMNUM: UInt = 0x230u

const val SV_SERVERSIZE_PARMNUM: UInt = 0x231u

const val SV_CONNECTIONLESSAUTODISC_PARMNUM: UInt = 0x232u

const val SV_SHARINGVIOLATIONRETRIES_PARMNUM: UInt = 0x233u

const val SV_SHARINGVIOLATIONDELAY_PARMNUM: UInt = 0x234u

const val SV_MAXGLOBALOPENSEARCH_PARMNUM: UInt = 0x235u

const val SV_REMOVEDUPLICATESEARCHES_PARMNUM: UInt = 0x236u

const val SV_LOCKVIOLATIONRETRIES_PARMNUM: UInt = 0x237u

const val SV_LOCKVIOLATIONOFFSET_PARMNUM: UInt = 0x238u

const val SV_LOCKVIOLATIONDELAY_PARMNUM: UInt = 0x239u

const val SV_MDLREADSWITCHOVER_PARMNUM: UInt = 0x23au

const val SV_CACHEDOPENLIMIT_PARMNUM: UInt = 0x23bu

const val SV_CRITICALTHREADS_PARMNUM: UInt = 0x23cu

const val SV_RESTRICTNULLSESSACCESS_PARMNUM: UInt = 0x23du

const val SV_ENABLEWFW311DIRECTIPX_PARMNUM: UInt = 0x23eu

const val SV_OTHERQUEUEAFFINITY_PARMNUM: UInt = 0x23fu

const val SV_QUEUESAMPLESECS_PARMNUM: UInt = 0x240u

const val SV_BALANCECOUNT_PARMNUM: UInt = 0x241u

const val SV_PREFERREDAFFINITY_PARMNUM: UInt = 0x242u

const val SV_MAXFREERFCBS_PARMNUM: UInt = 0x243u

const val SV_MAXFREEMFCBS_PARMNUM: UInt = 0x244u

const val SV_MAXFREELFCBS_PARMNUM: UInt = 0x245u

const val SV_MAXFREEPAGEDPOOLCHUNKS_PARMNUM: UInt = 0x246u

const val SV_MINPAGEDPOOLCHUNKSIZE_PARMNUM: UInt = 0x247u

const val SV_MAXPAGEDPOOLCHUNKSIZE_PARMNUM: UInt = 0x248u

const val SV_SENDSFROMPREFERREDPROCESSOR_PARMNUM: UInt = 0x249u

const val SV_MAXTHREADSPERQUEUE_PARMNUM: UInt = 0x24au

const val SV_CACHEDDIRECTORYLIMIT_PARMNUM: UInt = 0x24bu

const val SV_MAXCOPYLENGTH_PARMNUM: UInt = 0x24cu

const val SV_ENABLECOMPRESSION_PARMNUM: UInt = 0x24eu

const val SV_AUTOSHAREWKS_PARMNUM: UInt = 0x24fu

const val SV_AUTOSHARESERVER_PARMNUM: UInt = 0x250u

const val SV_ENABLESECURITYSIGNATURE_PARMNUM: UInt = 0x251u

const val SV_REQUIRESECURITYSIGNATURE_PARMNUM: UInt = 0x252u

const val SV_MINCLIENTBUFFERSIZE_PARMNUM: UInt = 0x253u

const val SV_CONNECTIONNOSESSIONSTIMEOUT_PARMNUM: UInt = 0x254u

const val SV_IDLETHREADTIMEOUT_PARMNUM: UInt = 0x255u

const val SV_ENABLEW9XSECURITYSIGNATURE_PARMNUM: UInt = 0x256u

const val SV_ENFORCEKERBEROSREAUTHENTICATION_PARMNUM: UInt = 0x257u

const val SV_DISABLEDOS_PARMNUM: UInt = 0x258u

const val SV_LOWDISKSPACEMINIMUM_PARMNUM: UInt = 0x259u

const val SV_DISABLESTRICTNAMECHECKING_PARMNUM: UInt = 0x25au

const val SV_ENABLEAUTHENTICATEUSERSHARING_PARMNUM: UInt = 0x25bu

const val SVI1_NUM_ELEMENTS: UInt = 0x5u

const val SVI2_NUM_ELEMENTS: UInt = 0x28u

const val SVI3_NUM_ELEMENTS: UInt = 0x2cu

const val SV_MAX_CMD_LEN: UInt = 0x100u

const val SW_AUTOPROF_LOAD_MASK: UInt = 0x1u

const val SW_AUTOPROF_SAVE_MASK: UInt = 0x2u

const val SV_MAX_SRV_HEUR_LEN: UInt = 0x20u

const val SV_USERS_PER_LICENSE: UInt = 0x5u

const val SVTI2_REMAP_PIPE_NAMES: UInt = 0x2u

const val SVTI2_SCOPED_NAME: UInt = 0x4u

const val SVTI2_CLUSTER_NAME: UInt = 0x8u

const val SVTI2_CLUSTER_DNN_NAME: UInt = 0x10u

const val SVTI2_UNICODE_TRANSPORT_ADDRESS: UInt = 0x20u

const val SVTI2_RESERVED1: UInt = 0x1000u

const val SVTI2_RESERVED2: UInt = 0x2000u

const val SVTI2_RESERVED3: UInt = 0x4000u

const val SRV_SUPPORT_HASH_GENERATION: UInt = 0x1u

const val SRV_HASH_GENERATION_ACTIVE: UInt = 0x2u

const val SERVICE_INSTALL_STATE: UInt = 0x3u

const val SERVICE_UNINSTALLED: UInt = 0x0u

const val SERVICE_INSTALL_PENDING: UInt = 0x1u

const val SERVICE_UNINSTALL_PENDING: UInt = 0x2u

const val SERVICE_INSTALLED: UInt = 0x3u

const val SERVICE_PAUSE_STATE: UInt = 0xcu

const val LM20_SERVICE_ACTIVE: UInt = 0x0u

const val LM20_SERVICE_CONTINUE_PENDING: UInt = 0x4u

const val LM20_SERVICE_PAUSE_PENDING: UInt = 0x8u

const val LM20_SERVICE_PAUSED: UInt = 0xcu

const val SERVICE_NOT_UNINSTALLABLE: UInt = 0x0u

const val SERVICE_UNINSTALLABLE: UInt = 0x10u

const val SERVICE_NOT_PAUSABLE: UInt = 0x0u

const val SERVICE_PAUSABLE: UInt = 0x20u

const val SERVICE_REDIR_PAUSED: UInt = 0x700u

const val SERVICE_REDIR_DISK_PAUSED: UInt = 0x100u

const val SERVICE_REDIR_PRINT_PAUSED: UInt = 0x200u

const val SERVICE_REDIR_COMM_PAUSED: UInt = 0x400u

const val SERVICE_DOS_ENCRYPTION: String = "ENCRYPT"

const val SERVICE_CTRL_INTERROGATE: UInt = 0x0u

const val SERVICE_CTRL_PAUSE: UInt = 0x1u

const val SERVICE_CTRL_CONTINUE: UInt = 0x2u

const val SERVICE_CTRL_UNINSTALL: UInt = 0x3u

const val SERVICE_CTRL_REDIR_DISK: UInt = 0x1u

const val SERVICE_CTRL_REDIR_PRINT: UInt = 0x2u

const val SERVICE_CTRL_REDIR_COMM: UInt = 0x4u

const val SERVICE_IP_NO_HINT: UInt = 0x0u

const val SERVICE_CCP_NO_HINT: UInt = 0x0u

const val SERVICE_IP_QUERY_HINT: UInt = 0x10000u

const val SERVICE_CCP_QUERY_HINT: UInt = 0x10000u

const val SERVICE_IP_CHKPT_NUM: UInt = 0xffu

const val SERVICE_CCP_CHKPT_NUM: UInt = 0xffu

const val SERVICE_IP_WAIT_TIME: UInt = 0xff00u

const val SERVICE_CCP_WAIT_TIME: UInt = 0xff00u

const val SERVICE_IP_WAITTIME_SHIFT: UInt = 0x8u

const val SERVICE_NTIP_WAITTIME_SHIFT: UInt = 0xcu

const val UPPER_HINT_MASK: UInt = 0xff00u

const val LOWER_HINT_MASK: UInt = 0xffu

const val UPPER_GET_HINT_MASK: UInt = 0xff00000u

const val LOWER_GET_HINT_MASK: UInt = 0xff00u

const val SERVICE_NT_MAXTIME: UInt = 0xffffu

const val SERVICE_RESRV_MASK: UInt = 0x1ffffu

const val SERVICE_MAXTIME: UInt = 0xffu

const val SERVICE_BASE: UInt = 0xbeau

const val SERVICE_UIC_NORMAL: UInt = 0x0u

const val SERVICE_UIC_BADPARMVAL: UInt = 0xbebu

const val SERVICE_UIC_MISSPARM: UInt = 0xbecu

const val SERVICE_UIC_UNKPARM: UInt = 0xbedu

const val SERVICE_UIC_RESOURCE: UInt = 0xbeeu

const val SERVICE_UIC_CONFIG: UInt = 0xbefu

const val SERVICE_UIC_SYSTEM: UInt = 0xbf0u

const val SERVICE_UIC_INTERNAL: UInt = 0xbf1u

const val SERVICE_UIC_AMBIGPARM: UInt = 0xbf2u

const val SERVICE_UIC_DUPPARM: UInt = 0xbf3u

const val SERVICE_UIC_KILL: UInt = 0xbf4u

const val SERVICE_UIC_EXEC: UInt = 0xbf5u

const val SERVICE_UIC_SUBSERV: UInt = 0xbf6u

const val SERVICE_UIC_CONFLPARM: UInt = 0xbf7u

const val SERVICE_UIC_FILE: UInt = 0xbf8u

const val SERVICE_UIC_M_NULL: UInt = 0x0u

const val SERVICE_UIC_M_MEMORY: UInt = 0xbfeu

const val SERVICE_UIC_M_DISK: UInt = 0xbffu

const val SERVICE_UIC_M_THREADS: UInt = 0xc00u

const val SERVICE_UIC_M_PROCESSES: UInt = 0xc01u

const val SERVICE_UIC_M_SECURITY: UInt = 0xc02u

const val SERVICE_UIC_M_LANROOT: UInt = 0xc03u

const val SERVICE_UIC_M_REDIR: UInt = 0xc04u

const val SERVICE_UIC_M_SERVER: UInt = 0xc05u

const val SERVICE_UIC_M_SEC_FILE_ERR: UInt = 0xc06u

const val SERVICE_UIC_M_FILES: UInt = 0xc07u

const val SERVICE_UIC_M_LOGS: UInt = 0xc08u

const val SERVICE_UIC_M_LANGROUP: UInt = 0xc09u

const val SERVICE_UIC_M_MSGNAME: UInt = 0xc0au

const val SERVICE_UIC_M_ANNOUNCE: UInt = 0xc0bu

const val SERVICE_UIC_M_UAS: UInt = 0xc0cu

const val SERVICE_UIC_M_SERVER_SEC_ERR: UInt = 0xc0du

const val SERVICE_UIC_M_WKSTA: UInt = 0xc0fu

const val SERVICE_UIC_M_ERRLOG: UInt = 0xc10u

const val SERVICE_UIC_M_FILE_UW: UInt = 0xc11u

const val SERVICE_UIC_M_ADDPAK: UInt = 0xc12u

const val SERVICE_UIC_M_LAZY: UInt = 0xc13u

const val SERVICE_UIC_M_UAS_MACHINE_ACCT: UInt = 0xc14u

const val SERVICE_UIC_M_UAS_SERVERS_NMEMB: UInt = 0xc15u

const val SERVICE_UIC_M_UAS_SERVERS_NOGRP: UInt = 0xc16u

const val SERVICE_UIC_M_UAS_INVALID_ROLE: UInt = 0xc17u

const val SERVICE_UIC_M_NETLOGON_NO_DC: UInt = 0xc18u

const val SERVICE_UIC_M_NETLOGON_DC_CFLCT: UInt = 0xc19u

const val SERVICE_UIC_M_NETLOGON_AUTH: UInt = 0xc1au

const val SERVICE_UIC_M_UAS_PROLOG: UInt = 0xc1bu

const val SERVICE2_BASE: UInt = 0x15e0u

const val SERVICE_UIC_M_NETLOGON_MPATH: UInt = 0x15e0u

const val SERVICE_UIC_M_LSA_MACHINE_ACCT: UInt = 0x15e1u

const val SERVICE_UIC_M_DATABASE_ERROR: UInt = 0x15e2u

const val USE_FLAG_GLOBAL_MAPPING: UInt = 0x10000u

const val USE_LOCAL_PARMNUM: UInt = 0x1u

const val USE_REMOTE_PARMNUM: UInt = 0x2u

const val USE_PASSWORD_PARMNUM: UInt = 0x3u

const val USE_ASGTYPE_PARMNUM: UInt = 0x4u

const val USE_USERNAME_PARMNUM: UInt = 0x5u

const val USE_DOMAINNAME_PARMNUM: UInt = 0x6u

const val USE_FLAGS_PARMNUM: UInt = 0x7u

const val USE_AUTHIDENTITY_PARMNUM: UInt = 0x8u

const val USE_SD_PARMNUM: UInt = 0x9u

const val USE_OPTIONS_PARMNUM: UInt = 0xau

const val USE_OK: UInt = 0x0u

const val USE_PAUSED: UInt = 0x1u

const val USE_SESSLOST: UInt = 0x2u

const val USE_DISCONN: UInt = 0x2u

const val USE_NETERR: UInt = 0x3u

const val USE_CONN: UInt = 0x4u

const val USE_RECONN: UInt = 0x5u

const val USE_CHARDEV: UInt = 0x2u

const val CREATE_NO_CONNECT: UInt = 0x1u

const val CREATE_BYPASS_CSC: UInt = 0x2u

const val CREATE_CRED_RESET: UInt = 0x4u

const val USE_DEFAULT_CREDENTIALS: UInt = 0x4u

const val CREATE_REQUIRE_CONNECTION_INTEGRITY: UInt = 0x8u

const val CREATE_REQUIRE_CONNECTION_PRIVACY: UInt = 0x10u

const val CREATE_PERSIST_MAPPING: UInt = 0x20u

const val CREATE_WRITE_THROUGH_SEMANTICS: UInt = 0x40u

const val CREATE_GLOBAL_MAPPING: UInt = 0x100u

const val WKSTA_PLATFORM_ID_PARMNUM: UInt = 0x64u

const val WKSTA_COMPUTERNAME_PARMNUM: UInt = 0x1u

const val WKSTA_LANGROUP_PARMNUM: UInt = 0x2u

const val WKSTA_VER_MAJOR_PARMNUM: UInt = 0x4u

const val WKSTA_VER_MINOR_PARMNUM: UInt = 0x5u

const val WKSTA_LOGGED_ON_USERS_PARMNUM: UInt = 0x6u

const val WKSTA_LANROOT_PARMNUM: UInt = 0x7u

const val WKSTA_LOGON_DOMAIN_PARMNUM: UInt = 0x8u

const val WKSTA_LOGON_SERVER_PARMNUM: UInt = 0x9u

const val WKSTA_CHARWAIT_PARMNUM: UInt = 0xau

const val WKSTA_CHARTIME_PARMNUM: UInt = 0xbu

const val WKSTA_CHARCOUNT_PARMNUM: UInt = 0xcu

const val WKSTA_KEEPCONN_PARMNUM: UInt = 0xdu

const val WKSTA_KEEPSEARCH_PARMNUM: UInt = 0xeu

const val WKSTA_MAXCMDS_PARMNUM: UInt = 0xfu

const val WKSTA_NUMWORKBUF_PARMNUM: UInt = 0x10u

const val WKSTA_MAXWRKCACHE_PARMNUM: UInt = 0x11u

const val WKSTA_SESSTIMEOUT_PARMNUM: UInt = 0x12u

const val WKSTA_SIZERROR_PARMNUM: UInt = 0x13u

const val WKSTA_NUMALERTS_PARMNUM: UInt = 0x14u

const val WKSTA_NUMSERVICES_PARMNUM: UInt = 0x15u

const val WKSTA_NUMCHARBUF_PARMNUM: UInt = 0x16u

const val WKSTA_SIZCHARBUF_PARMNUM: UInt = 0x17u

const val WKSTA_ERRLOGSZ_PARMNUM: UInt = 0x1bu

const val WKSTA_PRINTBUFTIME_PARMNUM: UInt = 0x1cu

const val WKSTA_SIZWORKBUF_PARMNUM: UInt = 0x1du

const val WKSTA_MAILSLOTS_PARMNUM: UInt = 0x1eu

const val WKSTA_NUMDGRAMBUF_PARMNUM: UInt = 0x1fu

const val WKSTA_WRKHEURISTICS_PARMNUM: UInt = 0x20u

const val WKSTA_MAXTHREADS_PARMNUM: UInt = 0x21u

const val WKSTA_LOCKQUOTA_PARMNUM: UInt = 0x29u

const val WKSTA_LOCKINCREMENT_PARMNUM: UInt = 0x2au

const val WKSTA_LOCKMAXIMUM_PARMNUM: UInt = 0x2bu

const val WKSTA_PIPEINCREMENT_PARMNUM: UInt = 0x2cu

const val WKSTA_PIPEMAXIMUM_PARMNUM: UInt = 0x2du

const val WKSTA_DORMANTFILELIMIT_PARMNUM: UInt = 0x2eu

const val WKSTA_CACHEFILETIMEOUT_PARMNUM: UInt = 0x2fu

const val WKSTA_USEOPPORTUNISTICLOCKING_PARMNUM: UInt = 0x30u

const val WKSTA_USEUNLOCKBEHIND_PARMNUM: UInt = 0x31u

const val WKSTA_USECLOSEBEHIND_PARMNUM: UInt = 0x32u

const val WKSTA_BUFFERNAMEDPIPES_PARMNUM: UInt = 0x33u

const val WKSTA_USELOCKANDREADANDUNLOCK_PARMNUM: UInt = 0x34u

const val WKSTA_UTILIZENTCACHING_PARMNUM: UInt = 0x35u

const val WKSTA_USERAWREAD_PARMNUM: UInt = 0x36u

const val WKSTA_USERAWWRITE_PARMNUM: UInt = 0x37u

const val WKSTA_USEWRITERAWWITHDATA_PARMNUM: UInt = 0x38u

const val WKSTA_USEENCRYPTION_PARMNUM: UInt = 0x39u

const val WKSTA_BUFFILESWITHDENYWRITE_PARMNUM: UInt = 0x3au

const val WKSTA_BUFFERREADONLYFILES_PARMNUM: UInt = 0x3bu

const val WKSTA_FORCECORECREATEMODE_PARMNUM: UInt = 0x3cu

const val WKSTA_USE512BYTESMAXTRANSFER_PARMNUM: UInt = 0x3du

const val WKSTA_READAHEADTHRUPUT_PARMNUM: UInt = 0x3eu

const val WKSTA_OTH_DOMAINS_PARMNUM: UInt = 0x65u

const val TRANSPORT_QUALITYOFSERVICE_PARMNUM: UInt = 0xc9u

const val TRANSPORT_NAME_PARMNUM: UInt = 0xcau

const val EVENT_SRV_SERVICE_FAILED: Int = -1073739824

const val EVENT_SRV_RESOURCE_SHORTAGE: Int = -1073739823

const val EVENT_SRV_CANT_CREATE_DEVICE: Int = -1073739822

const val EVENT_SRV_CANT_CREATE_PROCESS: Int = -1073739821

const val EVENT_SRV_CANT_CREATE_THREAD: Int = -1073739820

const val EVENT_SRV_UNEXPECTED_DISC: Int = -1073739819

const val EVENT_SRV_INVALID_REQUEST: Int = -1073739818

const val EVENT_SRV_CANT_OPEN_NPFS: Int = -1073739817

const val EVENT_SRV_CANT_GROW_TABLE: Int = -2147481639

const val EVENT_SRV_CANT_START_SCAVENGER: Int = -1073739814

const val EVENT_SRV_IRP_STACK_SIZE: Int = -1073739813

const val EVENT_SRV_NETWORK_ERROR: Int = -2147481636

const val EVENT_SRV_DISK_FULL: Int = -2147481635

const val EVENT_SRV_NO_VIRTUAL_MEMORY: Int = -1073739808

const val EVENT_SRV_NONPAGED_POOL_LIMIT: Int = -1073739807

const val EVENT_SRV_PAGED_POOL_LIMIT: Int = -1073739806

const val EVENT_SRV_NO_NONPAGED_POOL: Int = -1073739805

const val EVENT_SRV_NO_PAGED_POOL: Int = -1073739804

const val EVENT_SRV_NO_WORK_ITEM: Int = -2147481627

const val EVENT_SRV_NO_FREE_CONNECTIONS: Int = -2147481626

const val EVENT_SRV_NO_FREE_RAW_WORK_ITEM: Int = -2147481625

const val EVENT_SRV_NO_BLOCKING_IO: Int = -2147481624

const val EVENT_SRV_DOS_ATTACK_DETECTED: Int = -2147481623

const val EVENT_SRV_TOO_MANY_DOS: Int = -2147481622

const val EVENT_SRV_OUT_OF_WORK_ITEM_DOS: Int = -2147481621

const val EVENT_SRV_KEY_NOT_FOUND: Int = -1073739323

const val EVENT_SRV_KEY_NOT_CREATED: Int = -1073739322

const val EVENT_SRV_NO_TRANSPORTS_BOUND: Int = -1073739321

const val EVENT_SRV_CANT_BIND_TO_TRANSPORT: Int = -2147481144

const val EVENT_SRV_CANT_BIND_DUP_NAME: Int = -1073739319

const val EVENT_SRV_INVALID_REGISTRY_VALUE: Int = -2147481142

const val EVENT_SRV_INVALID_SD: Int = -2147481141

const val EVENT_SRV_CANT_LOAD_DRIVER: Int = -2147481140

const val EVENT_SRV_CANT_UNLOAD_DRIVER: Int = -2147481139

const val EVENT_SRV_CANT_MAP_ERROR: Int = -2147481138

const val EVENT_SRV_CANT_RECREATE_SHARE: Int = -2147481137

const val EVENT_SRV_CANT_CHANGE_DOMAIN_NAME: Int = -2147481136

const val EVENT_SRV_TXF_INIT_FAILED: Int = -2147481135

const val EVENT_RDR_RESOURCE_SHORTAGE: Int = -2147480647

const val EVENT_RDR_CANT_CREATE_DEVICE: Int = -2147480646

const val EVENT_RDR_CANT_CREATE_THREAD: Int = -2147480645

const val EVENT_RDR_CANT_SET_THREAD: Int = -2147480644

const val EVENT_RDR_INVALID_REPLY: Int = -2147480643

const val EVENT_RDR_INVALID_SMB: Int = -2147480642

const val EVENT_RDR_INVALID_LOCK_REPLY: Int = -2147480641

const val EVENT_RDR_FAILED_UNLOCK: Int = -2147480639

const val EVENT_RDR_CLOSE_BEHIND: Int = -2147480637

const val EVENT_RDR_UNEXPECTED_ERROR: Int = -2147480636

const val EVENT_RDR_TIMEOUT: Int = -2147480635

const val EVENT_RDR_INVALID_OPLOCK: Int = -2147480634

const val EVENT_RDR_CONNECTION_REFERENCE: Int = -2147480633

const val EVENT_RDR_SERVER_REFERENCE: Int = -2147480632

const val EVENT_RDR_SMB_REFERENCE: Int = -2147480631

const val EVENT_RDR_ENCRYPT: Int = -2147480630

const val EVENT_RDR_CONNECTION: Int = -2147480629

const val EVENT_RDR_MAXCMDS: Int = -2147480627

const val EVENT_RDR_OPLOCK_SMB: Int = -2147480626

const val EVENT_RDR_DISPOSITION: Int = -2147480625

const val EVENT_RDR_CONTEXTS: Int = -2147480624

const val EVENT_RDR_WRITE_BEHIND_FLUSH_FAILED: Int = -2147480623

const val EVENT_RDR_AT_THREAD_MAX: Int = -2147480622

const val EVENT_RDR_CANT_READ_REGISTRY: Int = -2147480621

const val EVENT_RDR_TIMEZONE_BIAS_TOO_LARGE: Int = -2147480620

const val EVENT_RDR_PRIMARY_TRANSPORT_CONNECT_FAILED: Int = -2147480619

const val EVENT_RDR_DELAYED_SET_ATTRIBUTES_FAILED: Int = -2147480618

const val EVENT_RDR_DELETEONCLOSE_FAILED: Int = -2147480617

const val EVENT_RDR_CANT_BIND_TRANSPORT: Int = -2147480616

const val EVENT_RDR_CANT_REGISTER_ADDRESS: Int = -2147480615

const val EVENT_RDR_CANT_GET_SECURITY_CONTEXT: Int = -2147480614

const val EVENT_RDR_CANT_BUILD_SMB_HEADER: Int = -2147480613

const val EVENT_RDR_SECURITY_SIGNATURE_MISMATCH: Int = -2147480612

const val EVENT_TCPIP6_STARTED: Int = 1073744924

const val EVENT_STREAMS_STRLOG: Int = -1073737824

const val EVENT_STREAMS_ALLOCB_FAILURE: Int = -2147479647

const val EVENT_STREAMS_ALLOCB_FAILURE_CNT: Int = -2147479646

const val EVENT_STREAMS_ESBALLOC_FAILURE: Int = -2147479645

const val EVENT_STREAMS_ESBALLOC_FAILURE_CNT: Int = -2147479644

const val EVENT_TCPIP_CREATE_DEVICE_FAILED: Int = -1073737724

const val EVENT_TCPIP_NO_RESOURCES_FOR_INIT: Int = -1073737723

const val EVENT_TCPIP_TOO_MANY_NETS: Int = -1073737639

const val EVENT_TCPIP_NO_MASK: Int = -1073737638

const val EVENT_TCPIP_INVALID_ADDRESS: Int = -1073737637

const val EVENT_TCPIP_INVALID_MASK: Int = -1073737636

const val EVENT_TCPIP_NO_ADAPTER_RESOURCES: Int = -1073737635

const val EVENT_TCPIP_DHCP_INIT_FAILED: Int = -2147479458

const val EVENT_TCPIP_ADAPTER_REG_FAILURE: Int = -1073737633

const val EVENT_TCPIP_INVALID_DEFAULT_GATEWAY: Int = -2147479456

const val EVENT_TCPIP_NO_ADDRESS_LIST: Int = -1073737631

const val EVENT_TCPIP_NO_MASK_LIST: Int = -1073737630

const val EVENT_TCPIP_NO_BINDINGS: Int = -1073737629

const val EVENT_TCPIP_IP_INIT_FAILED: Int = -1073737628

const val EVENT_TCPIP_TOO_MANY_GATEWAYS: Int = -2147479451

const val EVENT_TCPIP_ADDRESS_CONFLICT1: Int = -1073737626

const val EVENT_TCPIP_ADDRESS_CONFLICT2: Int = -1073737625

const val EVENT_TCPIP_NTE_CONTEXT_LIST_FAILURE: Int = -1073737624

const val EVENT_TCPIP_MEDIA_CONNECT: Int = 1073746025

const val EVENT_TCPIP_MEDIA_DISCONNECT: Int = 1073746026

const val EVENT_TCPIP_IPV4_UNINSTALLED: Int = 1073746027

const val EVENT_TCPIP_AUTOCONFIGURED_ADDRESS_LIMIT_REACHED: Int = -2147479444

const val EVENT_TCPIP_AUTOCONFIGURED_ROUTE_LIMIT_REACHED: Int = -2147479443

const val EVENT_TCPIP_OUT_OF_ORDER_FRAGMENTS_EXCEEDED: Int = -2147479442

const val EVENT_TCPIP_INTERFACE_BIND_FAILURE: Int = -1073737617

const val EVENT_TCPIP_TCP_INIT_FAILED: Int = -1073737599

const val EVENT_TCPIP_TCP_CONNECT_LIMIT_REACHED: Int = -2147479422

const val EVENT_TCPIP_TCP_TIME_WAIT_COLLISION: Int = -2147479421

const val EVENT_TCPIP_TCP_WSD_WS_RESTRICTED: Int = -2147479420

const val EVENT_TCPIP_TCP_MPP_ATTACKS_DETECTED: Int = -2147479419

const val EVENT_TCPIP_TCP_CONNECTIONS_PERF_IMPACTED: Int = -2147479418

const val EVENT_TCPIP_TCP_GLOBAL_EPHEMERAL_PORT_SPACE_EXHAUSTED: Int = -2147479417

const val EVENT_TCPIP_UDP_LIMIT_REACHED: Int = -2147479383

const val EVENT_TCPIP_UDP_GLOBAL_EPHEMERAL_PORT_SPACE_EXHAUSTED: Int = -2147479382

const val EVENT_TCPIP_PCF_MULTICAST_OID_ISSUE: Int = -2147479358

const val EVENT_TCPIP_PCF_MISSING_CAPABILITY: Int = -2147479357

const val EVENT_TCPIP_PCF_SET_FILTER_FAILURE: Int = -2147479356

const val EVENT_TCPIP_PCF_NO_ARP_FILTER: Int = -2147479355

const val EVENT_TCPIP_PCF_CLEAR_FILTER_FAILURE: Int = -1073737530

const val EVENT_NBT_CREATE_DRIVER: Int = -1073737524

const val EVENT_NBT_OPEN_REG_PARAMS: Int = -1073737523

const val EVENT_NBT_NO_BACKUP_WINS: Int = -2147479346

const val EVENT_NBT_NO_WINS: Int = -2147479345

const val EVENT_NBT_BAD_BACKUP_WINS_ADDR: Int = -2147479344

const val EVENT_NBT_BAD_PRIMARY_WINS_ADDR: Int = -2147479343

const val EVENT_NBT_NAME_SERVER_ADDRS: Int = -1073737518

const val EVENT_NBT_CREATE_ADDRESS: Int = -1073737517

const val EVENT_NBT_CREATE_CONNECTION: Int = -1073737516

const val EVENT_NBT_NON_OS_INIT: Int = -1073737515

const val EVENT_NBT_TIMERS: Int = -1073737514

const val EVENT_NBT_CREATE_DEVICE: Int = 1073746135

const val EVENT_NBT_NO_DEVICES: Int = -2147479336

const val EVENT_NBT_OPEN_REG_LINKAGE: Int = -1073737511

const val EVENT_NBT_READ_BIND: Int = -1073737510

const val EVENT_NBT_READ_EXPORT: Int = -1073737509

const val EVENT_NBT_OPEN_REG_NAMESERVER: Int = -2147479332

const val EVENT_SCOPE_LABEL_TOO_LONG: Int = -2147479331

const val EVENT_SCOPE_TOO_LONG: Int = -2147479330

const val EVENT_NBT_DUPLICATE_NAME: Int = -1073737505

const val EVENT_NBT_NAME_RELEASE: Int = -1073737504

const val EVENT_NBT_DUPLICATE_NAME_ERROR: Int = -1073737503

const val EVENT_NBT_NO_RESOURCES: Int = -1073737502

const val EVENT_NDIS_RESOURCE_CONFLICT: Int = -1073736824

const val EVENT_NDIS_OUT_OF_RESOURCE: Int = -1073736823

const val EVENT_NDIS_HARDWARE_FAILURE: Int = -1073736822

const val EVENT_NDIS_ADAPTER_NOT_FOUND: Int = -1073736821

const val EVENT_NDIS_INTERRUPT_CONNECT: Int = -1073736820

const val EVENT_NDIS_DRIVER_FAILURE: Int = -1073736819

const val EVENT_NDIS_BAD_VERSION: Int = -1073736818

const val EVENT_NDIS_TIMEOUT: Int = -2147478641

const val EVENT_NDIS_NETWORK_ADDRESS: Int = -1073736816

const val EVENT_NDIS_UNSUPPORTED_CONFIGURATION: Int = -1073736815

const val EVENT_NDIS_INVALID_VALUE_FROM_ADAPTER: Int = -1073736814

const val EVENT_NDIS_MISSING_CONFIGURATION_PARAMETER: Int = -1073736813

const val EVENT_NDIS_BAD_IO_BASE_ADDRESS: Int = -1073736812

const val EVENT_NDIS_RECEIVE_SPACE_SMALL: Int = 1073746837

const val EVENT_NDIS_ADAPTER_DISABLED: Int = -2147478634

const val EVENT_NDIS_IO_PORT_CONFLICT: Int = -2147478633

const val EVENT_NDIS_PORT_OR_DMA_CONFLICT: Int = -2147478632

const val EVENT_NDIS_MEMORY_CONFLICT: Int = -2147478631

const val EVENT_NDIS_INTERRUPT_CONFLICT: Int = -2147478630

const val EVENT_NDIS_DMA_CONFLICT: Int = -2147478629

const val EVENT_NDIS_INVALID_DOWNLOAD_FILE_ERROR: Int = -1073736804

const val EVENT_NDIS_MAXRECEIVES_ERROR: Int = -2147478627

const val EVENT_NDIS_MAXTRANSMITS_ERROR: Int = -2147478626

const val EVENT_NDIS_MAXFRAMESIZE_ERROR: Int = -2147478625

const val EVENT_NDIS_MAXINTERNALBUFS_ERROR: Int = -2147478624

const val EVENT_NDIS_MAXMULTICAST_ERROR: Int = -2147478623

const val EVENT_NDIS_PRODUCTID_ERROR: Int = -2147478622

const val EVENT_NDIS_LOBE_FAILUE_ERROR: Int = -2147478621

const val EVENT_NDIS_SIGNAL_LOSS_ERROR: Int = -2147478620

const val EVENT_NDIS_REMOVE_RECEIVED_ERROR: Int = -2147478619

const val EVENT_NDIS_TOKEN_RING_CORRECTION: Int = 1073746854

const val EVENT_NDIS_ADAPTER_CHECK_ERROR: Int = -1073736793

const val EVENT_NDIS_RESET_FAILURE_ERROR: Int = -2147478616

const val EVENT_NDIS_CABLE_DISCONNECTED_ERROR: Int = -2147478615

const val EVENT_NDIS_RESET_FAILURE_CORRECTION: Int = -2147478614

const val EVENT_EventlogStarted: Int = -2147477643

const val EVENT_EventlogStopped: Int = -2147477642

const val EVENT_EventlogAbnormalShutdown: Int = -2147477640

const val EVENT_EventLogProductInfo: Int = -2147477639

const val EVENT_ComputerNameChange: Int = -2147477637

const val EVENT_DNSDomainNameChange: Int = -2147477636

const val EVENT_EventlogUptime: Int = -2147477635

const val EVENT_UP_DRIVER_ON_MP: Int = -1073735724

const val EVENT_SERVICE_START_FAILED: Int = -1073734824

const val EVENT_SERVICE_START_FAILED_II: Int = -1073734823

const val EVENT_SERVICE_START_FAILED_GROUP: Int = -1073734822

const val EVENT_SERVICE_START_FAILED_NONE: Int = -1073734821

const val EVENT_CALL_TO_FUNCTION_FAILED: Int = -1073734819

const val EVENT_CALL_TO_FUNCTION_FAILED_II: Int = -1073734818

const val EVENT_REVERTED_TO_LASTKNOWNGOOD: Int = -1073734817

const val EVENT_BAD_ACCOUNT_NAME: Int = -1073734816

const val EVENT_CONNECTION_TIMEOUT: Int = -1073734815

const val EVENT_READFILE_TIMEOUT: Int = -1073734814

const val EVENT_TRANSACT_TIMEOUT: Int = -1073734813

const val EVENT_TRANSACT_INVALID: Int = -1073734812

const val EVENT_FIRST_LOGON_FAILED: Int = -1073734811

const val EVENT_SECOND_LOGON_FAILED: Int = -1073734810

const val EVENT_INVALID_DRIVER_DEPENDENCY: Int = -1073734809

const val EVENT_BAD_SERVICE_STATE: Int = -1073734808

const val EVENT_CIRCULAR_DEPENDENCY_DEMAND: Int = -1073734807

const val EVENT_CIRCULAR_DEPENDENCY_AUTO: Int = -1073734806

const val EVENT_DEPEND_ON_LATER_SERVICE: Int = -1073734805

const val EVENT_DEPEND_ON_LATER_GROUP: Int = -1073734804

const val EVENT_SEVERE_SERVICE_FAILED: Int = -1073734803

const val EVENT_SERVICE_START_HUNG: Int = -1073734802

const val EVENT_SERVICE_EXIT_FAILED: Int = -1073734801

const val EVENT_SERVICE_EXIT_FAILED_SPECIFIC: Int = -1073734800

const val EVENT_SERVICE_START_AT_BOOT_FAILED: Int = -1073734799

const val EVENT_BOOT_SYSTEM_DRIVERS_FAILED: Int = -1073734798

const val EVENT_RUNNING_LASTKNOWNGOOD: Int = -1073734797

const val EVENT_TAKE_OWNERSHIP: Int = -1073734796

const val TITLE_SC_MESSAGE_BOX: Int = -1073734795

const val EVENT_SERVICE_NOT_INTERACTIVE: Int = -1073734794

const val EVENT_SERVICE_CRASH: Int = -1073734793

const val EVENT_SERVICE_RECOVERY_FAILED: Int = -1073734792

const val EVENT_SERVICE_SCESRV_FAILED: Int = -1073734791

const val EVENT_SERVICE_CRASH_NO_ACTION: Int = -1073734790

const val EVENT_SERVICE_CONTROL_SUCCESS: Int = 1073748859

const val EVENT_SERVICE_STATUS_SUCCESS: Int = 1073748860

const val EVENT_SERVICE_CONFIG_BACKOUT_FAILED: Int = -1073734787

const val EVENT_FIRST_LOGON_FAILED_II: Int = -1073734786

const val EVENT_SERVICE_DIFFERENT_PID_CONNECTED: Int = -2147476609

const val EVENT_SERVICE_START_TYPE_CHANGED: Int = 1073748864

const val EVENT_SERVICE_LOGON_TYPE_NOT_GRANTED: Int = -1073734783

const val EVENT_SERVICE_STOP_SUCCESS_WITH_REASON: Int = 1073748866

const val EVENT_SERVICE_SHUTDOWN_FAILED: Int = -1073734781

const val EVENT_COMMAND_NOT_INTERACTIVE: Int = -1073733924

const val EVENT_COMMAND_START_FAILED: Int = -1073733923

const val EVENT_BOWSER_OTHER_MASTER_ON_NET: Int = -1073733821

const val EVENT_BOWSER_PROMOTED_WHILE_ALREADY_MASTER: Int = -2147475644

const val EVENT_BOWSER_NON_MASTER_MASTER_ANNOUNCE: Int = -2147475643

const val EVENT_BOWSER_ILLEGAL_DATAGRAM: Int = -2147475642

const val EVENT_BROWSER_STATUS_BITS_UPDATE_FAILED: Int = -1073733817

const val EVENT_BROWSER_ROLE_CHANGE_FAILED: Int = -1073733816

const val EVENT_BROWSER_MASTER_PROMOTION_FAILED: Int = -1073733815

const val EVENT_BOWSER_NAME_CONVERSION_FAILED: Int = -1073733814

const val EVENT_BROWSER_OTHERDOMAIN_ADD_FAILED: Int = -1073733813

const val EVENT_BOWSER_ELECTION_RECEIVED: Int = 8012

const val EVENT_BOWSER_ELECTION_SENT_GETBLIST_FAILED: Int = 1073749837

const val EVENT_BOWSER_ELECTION_SENT_FIND_MASTER_FAILED: Int = 1073749838

const val EVENT_BROWSER_ELECTION_SENT_LANMAN_NT_STARTED: Int = 1073749839

const val EVENT_BOWSER_ILLEGAL_DATAGRAM_THRESHOLD: Int = -1073733808

const val EVENT_BROWSER_DEPENDANT_SERVICE_FAILED: Int = -1073733807

const val EVENT_BROWSER_MASTER_PROMOTION_FAILED_STOPPING: Int = -1073733805

const val EVENT_BROWSER_MASTER_PROMOTION_FAILED_NO_MASTER: Int = -1073733804

const val EVENT_BROWSER_SERVER_LIST_FAILED: Int = -2147475627

const val EVENT_BROWSER_DOMAIN_LIST_FAILED: Int = -2147475626

const val EVENT_BROWSER_ILLEGAL_CONFIG: Int = -2147475625

const val EVENT_BOWSER_OLD_BACKUP_FOUND: Int = 1073749848

const val EVENT_BROWSER_SERVER_LIST_RETRIEVED: Int = 8025

const val EVENT_BROWSER_DOMAIN_LIST_RETRIEVED: Int = 8026

const val EVENT_BOWSER_PDC_LOST_ELECTION: Int = 1073749851

const val EVENT_BOWSER_NON_PDC_WON_ELECTION: Int = 1073749852

const val EVENT_BOWSER_CANT_READ_REGISTRY: Int = 1073749853

const val EVENT_BOWSER_MAILSLOT_DATAGRAM_THRESHOLD_EXCEEDED: Int = 1073749854

const val EVENT_BOWSER_GETBROWSERLIST_THRESHOLD_EXCEEDED: Int = 1073749855

const val EVENT_BROWSER_BACKUP_STOPPED: Int = -1073733792

const val EVENT_BROWSER_ELECTION_SENT_LANMAN_NT_STOPPED: Int = 1073749857

const val EVENT_BROWSER_GETBLIST_RECEIVED_NOT_MASTER: Int = -1073733790

const val EVENT_BROWSER_ELECTION_SENT_ROLE_CHANGED: Int = 1073749859

const val EVENT_BROWSER_NOT_STARTED_IPX_CONFIG_MISMATCH: Int = -1073733788

const val EVENT_BROWSER_REMOTE_MAILSLOTS_ENABLED: Int = -2147475611

const val EVENT_BROWSER_REMOTE_MAILSLOTS_DISABLED: Int = 1073749862

const val EVENT_BROWSER_REMOTE_MAILSLOTS_ENABLED_BY_POLICY: Int = -2147475609

const val EVENT_BROWSER_REMOTE_MAILSLOTS_DISABLED_BY_POLICY: Int = 1073749864

const val NWSAP_EVENT_KEY_NOT_FOUND: Int = -1073733324

const val NWSAP_EVENT_WSASTARTUP_FAILED: Int = -1073733323

const val NWSAP_EVENT_SOCKET_FAILED: Int = -1073733322

const val NWSAP_EVENT_SETOPTBCAST_FAILED: Int = -1073733321

const val NWSAP_EVENT_BIND_FAILED: Int = -1073733320

const val NWSAP_EVENT_GETSOCKNAME_FAILED: Int = -1073733319

const val NWSAP_EVENT_OPTEXTENDEDADDR_FAILED: Int = -1073733318

const val NWSAP_EVENT_OPTBCASTINADDR_FAILED: Int = -1073733317

const val NWSAP_EVENT_CARDMALLOC_FAILED: Int = -1073733316

const val NWSAP_EVENT_NOCARDS: Int = -1073733315

const val NWSAP_EVENT_THREADEVENT_FAIL: Int = -1073733314

const val NWSAP_EVENT_RECVSEM_FAIL: Int = -1073733313

const val NWSAP_EVENT_SENDEVENT_FAIL: Int = -1073733312

const val NWSAP_EVENT_STARTRECEIVE_ERROR: Int = -1073733311

const val NWSAP_EVENT_STARTWORKER_ERROR: Int = -1073733310

const val NWSAP_EVENT_TABLE_MALLOC_FAILED: Int = -1073733309

const val NWSAP_EVENT_HASHTABLE_MALLOC_FAILED: Int = -1073733308

const val NWSAP_EVENT_STARTLPCWORKER_ERROR: Int = -1073733307

const val NWSAP_EVENT_CREATELPCPORT_ERROR: Int = -1073733306

const val NWSAP_EVENT_CREATELPCEVENT_ERROR: Int = -1073733305

const val NWSAP_EVENT_LPCLISTENMEMORY_ERROR: Int = -1073733304

const val NWSAP_EVENT_LPCHANDLEMEMORY_ERROR: Int = -1073733303

const val NWSAP_EVENT_BADWANFILTER_VALUE: Int = -1073733302

const val NWSAP_EVENT_CARDLISTEVENT_FAIL: Int = -1073733301

const val NWSAP_EVENT_SDMDEVENT_FAIL: Int = -1073733300

const val NWSAP_EVENT_INVALID_FILTERNAME: Int = -2147475123

const val NWSAP_EVENT_WANSEM_FAIL: Int = -1073733298

const val NWSAP_EVENT_WANSOCKET_FAILED: Int = -1073733297

const val NWSAP_EVENT_WANBIND_FAILED: Int = -1073733296

const val NWSAP_EVENT_STARTWANWORKER_ERROR: Int = -1073733295

const val NWSAP_EVENT_STARTWANCHECK_ERROR: Int = -1073733294

const val NWSAP_EVENT_OPTMAXADAPTERNUM_ERROR: Int = -1073733293

const val NWSAP_EVENT_WANHANDLEMEMORY_ERROR: Int = -1073733292

const val NWSAP_EVENT_WANEVENT_ERROR: Int = -1073733291

const val EVENT_TRANSPORT_RESOURCE_POOL: Int = -2147474647

const val EVENT_TRANSPORT_RESOURCE_LIMIT: Int = -2147474646

const val EVENT_TRANSPORT_RESOURCE_SPECIFIC: Int = -2147474645

const val EVENT_TRANSPORT_REGISTER_FAILED: Int = -1073732820

const val EVENT_TRANSPORT_BINDING_FAILED: Int = -1073732819

const val EVENT_TRANSPORT_ADAPTER_NOT_FOUND: Int = -1073732818

const val EVENT_TRANSPORT_SET_OID_FAILED: Int = -1073732817

const val EVENT_TRANSPORT_QUERY_OID_FAILED: Int = -1073732816

const val EVENT_TRANSPORT_TRANSFER_DATA: Int = 1073750833

const val EVENT_TRANSPORT_TOO_MANY_LINKS: Int = 1073750834

const val EVENT_TRANSPORT_BAD_PROTOCOL: Int = 1073750835

const val EVENT_IPX_NEW_DEFAULT_TYPE: Int = 1073751325

const val EVENT_IPX_SAP_ANNOUNCE: Int = -2147474146

const val EVENT_IPX_ILLEGAL_CONFIG: Int = -2147474145

const val EVENT_IPX_INTERNAL_NET_INVALID: Int = -1073732320

const val EVENT_IPX_NO_FRAME_TYPES: Int = -1073732319

const val EVENT_IPX_CREATE_DEVICE: Int = -1073732318

const val EVENT_IPX_NO_ADAPTERS: Int = -1073732317

const val EVENT_RPCSS_CREATEPROCESS_FAILURE: Int = -1073731824

const val EVENT_RPCSS_RUNAS_CREATEPROCESS_FAILURE: Int = -1073731823

const val EVENT_RPCSS_LAUNCH_ACCESS_DENIED: Int = -1073731822

const val EVENT_RPCSS_DEFAULT_LAUNCH_ACCESS_DENIED: Int = -1073731821

const val EVENT_RPCSS_RUNAS_CANT_LOGIN: Int = -1073731820

const val EVENT_RPCSS_START_SERVICE_FAILURE: Int = -1073731819

const val EVENT_RPCSS_REMOTE_SIDE_ERROR: Int = -1073731818

const val EVENT_RPCSS_ACTIVATION_ERROR: Int = -1073731817

const val EVENT_RPCSS_REMOTE_SIDE_ERROR_WITH_FILE: Int = -1073731816

const val EVENT_RPCSS_REMOTE_SIDE_UNAVAILABLE: Int = -1073731815

const val EVENT_RPCSS_SERVER_START_TIMEOUT: Int = -1073731814

const val EVENT_RPCSS_SERVER_NOT_RESPONDING: Int = -1073731813

const val EVENT_DCOM_ASSERTION_FAILURE: Int = -1073731812

const val EVENT_DCOM_INVALID_ENDPOINT_DATA: Int = -1073731811

const val EVENT_DCOM_COMPLUS_DISABLED: Int = -1073731810

const val EVENT_RPCSS_STOP_SERVICE_FAILURE: Int = -1073731795

const val EVENT_RPCSS_CREATEDEBUGGERPROCESS_FAILURE: Int = -1073731794

const val EVENT_DNS_CACHE_START_FAILURE_NO_DLL: Int = -1073730824

const val EVENT_DNS_CACHE_START_FAILURE_NO_ENTRY: Int = -1073730823

const val EVENT_DNS_CACHE_START_FAILURE_NO_CONTROL: Int = -1073730822

const val EVENT_DNS_CACHE_START_FAILURE_NO_DONE_EVENT: Int = -1073730821

const val EVENT_DNS_CACHE_START_FAILURE_NO_RPC: Int = -1073730820

const val EVENT_DNS_CACHE_START_FAILURE_NO_SHUTDOWN_NOTIFY: Int = -1073730819

const val EVENT_DNS_CACHE_START_FAILURE_NO_UPDATE: Int = -1073730818

const val EVENT_DNS_CACHE_START_FAILURE_LOW_MEMORY: Int = -1073730817

const val EVENT_DNS_CACHE_NETWORK_PERF_WARNING: Int = -2147472598

const val EVENT_DNS_CACHE_UNABLE_TO_REACH_SERVER_WARNING: Int = -2147472597

const val EVENT_DNSAPI_REGISTRATION_FAILED_TIMEOUT: Int = -2147472498

const val EVENT_DNSAPI_REGISTRATION_FAILED_SERVERFAIL: Int = -2147472497

const val EVENT_DNSAPI_REGISTRATION_FAILED_NOTSUPP: Int = -2147472496

const val EVENT_DNSAPI_REGISTRATION_FAILED_REFUSED: Int = -2147472495

const val EVENT_DNSAPI_REGISTRATION_FAILED_SECURITY: Int = -2147472494

const val EVENT_DNSAPI_REGISTRATION_FAILED_OTHER: Int = -2147472493

const val EVENT_DNSAPI_PTR_REGISTRATION_FAILED_TIMEOUT: Int = -2147472492

const val EVENT_DNSAPI_PTR_REGISTRATION_FAILED_SERVERFAIL: Int = -2147472491

const val EVENT_DNSAPI_PTR_REGISTRATION_FAILED_NOTSUPP: Int = -2147472490

const val EVENT_DNSAPI_PTR_REGISTRATION_FAILED_REFUSED: Int = -2147472489

const val EVENT_DNSAPI_PTR_REGISTRATION_FAILED_SECURITY: Int = -2147472488

const val EVENT_DNSAPI_PTR_REGISTRATION_FAILED_OTHER: Int = -2147472487

const val EVENT_DNSAPI_REGISTRATION_FAILED_TIMEOUT_PRIMARY_DN: Int = -2147472486

const val EVENT_DNSAPI_REGISTRATION_FAILED_SERVERFAIL_PRIMARY_DN: Int = -2147472485

const val EVENT_DNSAPI_REGISTRATION_FAILED_NOTSUPP_PRIMARY_DN: Int = -2147472484

const val EVENT_DNSAPI_REGISTRATION_FAILED_REFUSED_PRIMARY_DN: Int = -2147472483

const val EVENT_DNSAPI_REGISTRATION_FAILED_SECURITY_PRIMARY_DN: Int = -2147472482

const val EVENT_DNSAPI_REGISTRATION_FAILED_OTHER_PRIMARY_DN: Int = -2147472481

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_TIMEOUT: Int = -2147472468

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_SERVERFAIL: Int = -2147472467

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_NOTSUPP: Int = -2147472466

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_REFUSED: Int = -2147472465

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_SECURITY: Int = -2147472464

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_OTHER: Int = -2147472463

const val EVENT_DNSAPI_PTR_DEREGISTRATION_FAILED_TIMEOUT: Int = -2147472462

const val EVENT_DNSAPI_PTR_DEREGISTRATION_FAILED_SERVERFAIL: Int = -2147472461

const val EVENT_DNSAPI_PTR_DEREGISTRATION_FAILED_NOTSUPP: Int = -2147472460

const val EVENT_DNSAPI_PTR_DEREGISTRATION_FAILED_REFUSED: Int = -2147472459

const val EVENT_DNSAPI_PTR_DEREGISTRATION_FAILED_SECURITY: Int = -2147472458

const val EVENT_DNSAPI_PTR_DEREGISTRATION_FAILED_OTHER: Int = -2147472457

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_TIMEOUT_PRIMARY_DN: Int = -2147472456

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_SERVERFAIL_PRIMARY_DN: Int = -2147472455

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_NOTSUPP_PRIMARY_DN: Int = -2147472454

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_REFUSED_PRIMARY_DN: Int = -2147472453

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_SECURITY_PRIMARY_DN: Int = -2147472452

const val EVENT_DNSAPI_DEREGISTRATION_FAILED_OTHER_PRIMARY_DN: Int = -2147472451

const val EVENT_DNSAPI_REGISTERED_ADAPTER: Int = 1073753024

const val EVENT_DNSAPI_REGISTERED_PTR: Int = 1073753025

const val EVENT_DNSAPI_REGISTERED_ADAPTER_PRIMARY_DN: Int = 1073753026

const val EVENT_TRK_INTERNAL_ERROR: Int = -1073729324

const val EVENT_TRK_SERVICE_START_SUCCESS: Int = 1073754325

const val EVENT_TRK_SERVICE_START_FAILURE: Int = -1073729322

const val EVENT_TRK_SERVICE_CORRUPT_LOG: Int = -1073729321

const val EVENT_TRK_SERVICE_VOL_QUOTA_EXCEEDED: Int = -2147471144

const val EVENT_TRK_SERVICE_VOLUME_CREATE: Int = 1073754329

const val EVENT_TRK_SERVICE_VOLUME_CLAIM: Int = 1073754330

const val EVENT_TRK_SERVICE_DUPLICATE_VOLIDS: Int = 1073754331

const val EVENT_TRK_SERVICE_MOVE_QUOTA_EXCEEDED: Int = -2147471140

const val EVENT_FRS_ERROR: Int = -1073728324

const val EVENT_FRS_STARTING: Int = 1073755325

const val EVENT_FRS_STOPPING: Int = 1073755326

const val EVENT_FRS_STOPPED: Int = 1073755327

const val EVENT_FRS_STOPPED_FORCE: Int = -1073728320

const val EVENT_FRS_STOPPED_ASSERT: Int = -1073728319

const val EVENT_FRS_ASSERT: Int = -1073728318

const val EVENT_FRS_VOLUME_NOT_SUPPORTED: Int = -1073728317

const val EVENT_FRS_LONG_JOIN: Int = -2147470140

const val EVENT_FRS_LONG_JOIN_DONE: Int = -2147470139

const val EVENT_FRS_CANNOT_COMMUNICATE: Int = -1073728314

const val EVENT_FRS_DATABASE_SPACE: Int = -1073728313

const val EVENT_FRS_DISK_WRITE_CACHE_ENABLED: Int = -2147470136

const val EVENT_FRS_JET_1414: Int = -1073728311

const val EVENT_FRS_SYSVOL_NOT_READY: Int = -2147470134

const val EVENT_FRS_SYSVOL_NOT_READY_PRIMARY: Int = -2147470133

const val EVENT_FRS_SYSVOL_READY: Int = 1073755340

const val EVENT_FRS_ACCESS_CHECKS_DISABLED: Int = -2147470131

const val EVENT_FRS_ACCESS_CHECKS_FAILED_USER: Int = -2147470130

const val EVENT_FRS_ACCESS_CHECKS_FAILED_UNKNOWN: Int = -1073728305

const val EVENT_FRS_MOVED_PREEXISTING: Int = -2147470128

const val EVENT_FRS_CANNOT_START_BACKUP_RESTORE_IN_PROGRESS: Int = -1073728303

const val EVENT_FRS_STAGING_AREA_FULL: Int = -2147470126

const val EVENT_FRS_HUGE_FILE: Int = -2147470125

const val EVENT_FRS_CANNOT_CREATE_UUID: Int = -1073728300

const val EVENT_FRS_NO_DNS_ATTRIBUTE: Int = -2147470123

const val EVENT_FRS_NO_SID: Int = -1073728298

const val NTFRSPRF_OPEN_RPC_BINDING_ERROR_SET: Int = -1073728297

const val NTFRSPRF_OPEN_RPC_BINDING_ERROR_CONN: Int = -1073728296

const val NTFRSPRF_OPEN_RPC_CALL_ERROR_SET: Int = -1073728295

const val NTFRSPRF_OPEN_RPC_CALL_ERROR_CONN: Int = -1073728294

const val NTFRSPRF_COLLECT_RPC_BINDING_ERROR_SET: Int = -1073728293

const val NTFRSPRF_COLLECT_RPC_BINDING_ERROR_CONN: Int = -1073728292

const val NTFRSPRF_COLLECT_RPC_CALL_ERROR_SET: Int = -1073728291

const val NTFRSPRF_COLLECT_RPC_CALL_ERROR_CONN: Int = -1073728290

const val NTFRSPRF_VIRTUALALLOC_ERROR_SET: Int = -1073728289

const val NTFRSPRF_VIRTUALALLOC_ERROR_CONN: Int = -1073728288

const val NTFRSPRF_REGISTRY_ERROR_SET: Int = -1073728287

const val NTFRSPRF_REGISTRY_ERROR_CONN: Int = -1073728286

const val EVENT_FRS_ROOT_NOT_VALID: Int = -1073728285

const val EVENT_FRS_STAGE_NOT_VALID: Int = -1073728284

const val EVENT_FRS_OVERLAPS_LOGGING: Int = -1073728283

const val EVENT_FRS_OVERLAPS_WORKING: Int = -1073728282

const val EVENT_FRS_OVERLAPS_STAGE: Int = -1073728281

const val EVENT_FRS_OVERLAPS_ROOT: Int = -1073728280

const val EVENT_FRS_OVERLAPS_OTHER_STAGE: Int = -1073728279

const val EVENT_FRS_PREPARE_ROOT_FAILED: Int = -1073728278

const val EVENT_FRS_BAD_REG_DATA: Int = -2147470101

const val EVENT_FRS_JOIN_FAIL_TIME_SKEW: Int = -1073728276

const val EVENT_FRS_RMTCO_TIME_SKEW: Int = -1073728275

const val EVENT_FRS_CANT_OPEN_STAGE: Int = -1073728274

const val EVENT_FRS_CANT_OPEN_PREINSTALL: Int = -1073728273

const val EVENT_FRS_REPLICA_SET_CREATE_FAIL: Int = -1073728272

const val EVENT_FRS_REPLICA_SET_CREATE_OK: Int = 1073755377

const val EVENT_FRS_REPLICA_SET_CXTIONS: Int = 1073755378

const val EVENT_FRS_IN_ERROR_STATE: Int = -1073728269

const val EVENT_FRS_REPLICA_NO_ROOT_CHANGE: Int = -1073728268

const val EVENT_FRS_DUPLICATE_IN_CXTION_SYSVOL: Int = -1073728267

const val EVENT_FRS_DUPLICATE_IN_CXTION: Int = -1073728266

const val EVENT_FRS_ROOT_HAS_MOVED: Int = -1073728265

const val EVENT_FRS_ERROR_REPLICA_SET_DELETED: Int = -2147470088

const val EVENT_FRS_REPLICA_IN_JRNL_WRAP_ERROR: Int = -1073728263

const val EVENT_FRS_DS_POLL_ERROR_SUMMARY: Int = -2147470086

const val EVENT_PS_GPC_REGISTER_FAILED: Int = -1073727824

const val EVENT_PS_NO_RESOURCES_FOR_INIT: Int = -1073727823

const val EVENT_PS_REGISTER_PROTOCOL_FAILED: Int = -1073727822

const val EVENT_PS_REGISTER_MINIPORT_FAILED: Int = -1073727821

const val EVENT_PS_BAD_BESTEFFORT_LIMIT: Int = -2147469548

const val EVENT_PS_QUERY_OID_GEN_MAXIMUM_FRAME_SIZE: Int = -1073727723

const val EVENT_PS_QUERY_OID_GEN_MAXIMUM_TOTAL_SIZE: Int = -1073727722

const val EVENT_PS_QUERY_OID_GEN_LINK_SPEED: Int = -1073727721

const val EVENT_PS_BINDING_FAILED: Int = -1073727720

const val EVENT_PS_MISSING_ADAPTER_REGISTRY_DATA: Int = -1073727719

const val EVENT_PS_REGISTER_ADDRESS_FAMILY_FAILED: Int = -1073727718

const val EVENT_PS_INIT_DEVICE_FAILED: Int = -1073727717

const val EVENT_PS_WMI_INSTANCE_NAME_FAILED: Int = -1073727716

const val EVENT_PS_WAN_LIMITED_BESTEFFORT: Int = -2147469539

const val EVENT_PS_RESOURCE_POOL: Int = -1073727714

const val EVENT_PS_ADMISSIONCONTROL_OVERFLOW: Int = -2147469537

const val EVENT_PS_NETWORK_ADDRESS_FAIL: Int = -1073727712

const val EXTRA_EXIT_POINT: Int = -1073727524

const val MISSING_EXIT_POINT: Int = -1073727523

const val MISSING_VOLUME: Int = -1073727522

const val EXTRA_VOLUME: Int = -1073727521

const val EXTRA_EXIT_POINT_DELETED: Int = -1073727520

const val EXTRA_EXIT_POINT_NOT_DELETED: Int = -1073727519

const val MISSING_EXIT_POINT_CREATED: Int = -1073727518

const val MISSING_EXIT_POINT_NOT_CREATED: Int = -1073727517

const val MISSING_VOLUME_CREATED: Int = -1073727516

const val MISSING_VOLUME_NOT_CREATED: Int = -1073727515

const val EXTRA_VOLUME_DELETED: Int = -1073727514

const val EXTRA_VOLUME_NOT_DELETED: Int = -1073727513

const val COULD_NOT_VERIFY_VOLUMES: Int = -1073727512

const val KNOWLEDGE_INCONSISTENCY_DETECTED: Int = -1073727511

const val PREFIX_MISMATCH: Int = -1073727510

const val PREFIX_MISMATCH_FIXED: Int = -1073727509

const val PREFIX_MISMATCH_NOT_FIXED: Int = -1073727508

const val MACHINE_UNJOINED: Int = -1073727507

const val DFS_REFERRAL_REQUEST: Int = 1073756142

const val NOT_A_DFS_PATH: Int = 1073756224

const val LM_REDIR_FAILURE: Int = 1073756225

const val DFS_CONNECTION_FAILURE: Int = 1073756226

const val DFS_REFERRAL_FAILURE: Int = 1073756227

const val DFS_REFERRAL_SUCCESS: Int = 1073756228

const val DFS_MAX_DNR_ATTEMPTS: Int = 1073756229

const val DFS_SPECIAL_REFERRAL_FAILURE: Int = 1073756230

const val DFS_OPEN_FAILURE: Int = 1073756231

const val NET_DFS_ENUM: Int = 1073756324

const val NET_DFS_ENUMEX: Int = 1073756325

const val DFS_ERROR_CREATE_REPARSEPOINT_FAILURE: Int = -1073727321

const val DFS_ERROR_UNSUPPORTED_FILESYSTEM: Int = -1073727320

const val DFS_ERROR_OVERLAPPING_DIRECTORIES: Int = -1073727319

const val DFS_INFO_ACTIVEDIRECTORY_ONLINE: Int = 1073756332

const val DFS_ERROR_TOO_MANY_ERRORS: Int = -1073727315

const val DFS_ERROR_WINSOCKINIT_FAILED: Int = -1073727314

const val DFS_ERROR_SECURITYINIT_FAILED: Int = -1073727313

const val DFS_ERROR_THREADINIT_FAILED: Int = -1073727312

const val DFS_ERROR_SITECACHEINIT_FAILED: Int = -1073727311

const val DFS_ERROR_ROOTSYNCINIT_FAILED: Int = -1073727310

const val DFS_ERROR_CREATEEVENT_FAILED: Int = -1073727309

const val DFS_ERROR_COMPUTERINFO_FAILED: Int = -1073727308

const val DFS_ERROR_CLUSTERINFO_FAILED: Int = -1073727307

const val DFS_ERROR_DCINFO_FAILED: Int = -1073727306

const val DFS_ERROR_PREFIXTABLE_FAILED: Int = -1073727305

const val DFS_ERROR_HANDLENAMESPACE_FAILED: Int = -1073727304

const val DFS_ERROR_REGISTERSTORE_FAILED: Int = -1073727303

const val DFS_ERROR_REFLECTIONENGINE_FAILED: Int = -1073727302

const val DFS_ERROR_ACTIVEDIRECTORY_OFFLINE: Int = -1073727301

const val DFS_ERROR_SITESUPPOR_FAILED: Int = -1073727300

const val DFS_ERROR_DSCONNECT_FAILED: Int = -2147469122

const val DFS_INFO_DS_RECONNECTED: Int = 1073756353

const val DFS_ERROR_NO_DFS_DATA: Int = -1073727294

const val DFS_INFO_FINISH_INIT: Int = 1073756355

const val DFS_INFO_RECONNECT_DATA: Int = 1073756356

const val DFS_INFO_FINISH_BUILDING_NAMESPACE: Int = 1073756357

const val DFS_ERROR_ON_ROOT: Int = -2147469114

const val DFS_ERROR_MUTLIPLE_ROOTS_NOT_SUPPORTED: Int = -1073727289

const val DFS_WARN_DOMAIN_REFERRAL_OVERFLOW: Int = -2147469112

const val DFS_INFO_DOMAIN_REFERRAL_MIN_OVERFLOW: Int = 1073756361

const val DFS_WARN_INCOMPLETE_MOVE: Int = -2147469110

const val DFS_ERROR_RESYNCHRONIZE_FAILED: Int = -1073727285

const val DFS_ERROR_REMOVE_LINK_FAILED: Int = -1073727284

const val DFS_WARN_METADATA_LINK_TYPE_INCORRECT: Int = -2147469107

const val DFS_WARN_METADATA_LINK_INFO_INVALID: Int = -2147469106

const val DFS_ERROR_TARGET_LIST_INCORRECT: Int = -1073727281

const val DFS_ERROR_LINKS_OVERLAP: Int = -1073727280

const val DFS_ERROR_LINK_OVERLAP: Int = -1073727279

const val DFS_ERROR_CREATE_REPARSEPOINT_SUCCESS: Int = 1073756370

const val DFS_ERROR_DUPLICATE_LINK: Int = -1073727277

const val DFS_ERROR_TRUSTED_DOMAIN_INFO_FAILED: Int = -1073727276

const val DFS_INFO_TRUSTED_DOMAIN_INFO_SUCCESS: Int = 1073756373

const val DFS_ERROR_CROSS_FOREST_TRUST_INFO_FAILED: Int = -1073727274

const val DFS_INFO_CROSS_FOREST_TRUST_INFO_SUCCESS: Int = 1073756375

const val DFS_INIT_SUCCESS: Int = 1073756376

const val DFS_ROOT_SHARE_ACQUIRE_FAILED: Int = -2147469095

const val DFS_ROOT_SHARE_ACQUIRE_SUCCESS: Int = 1073756378

const val EVENT_BRIDGE_PROTOCOL_REGISTER_FAILED: Int = -1073727224

const val EVENT_BRIDGE_MINIPROT_DEVNAME_MISSING: Int = -1073727223

const val EVENT_BRIDGE_MINIPORT_REGISTER_FAILED: Int = -1073727222

const val EVENT_BRIDGE_DEVICE_CREATION_FAILED: Int = -1073727221

const val EVENT_BRIDGE_NO_BRIDGE_MAC_ADDR: Int = -1073727220

const val EVENT_BRIDGE_MINIPORT_INIT_FAILED: Int = -1073727219

const val EVENT_BRIDGE_ETHERNET_NOT_OFFERED: Int = -1073727218

const val EVENT_BRIDGE_THREAD_CREATION_FAILED: Int = -1073727217

const val EVENT_BRIDGE_THREAD_REF_FAILED: Int = -1073727216

const val EVENT_BRIDGE_PACKET_POOL_CREATION_FAILED: Int = -1073727215

const val EVENT_BRIDGE_BUFFER_POOL_CREATION_FAILED: Int = -1073727214

const val EVENT_BRIDGE_INIT_MALLOC_FAILED: Int = -1073727213

const val EVENT_BRIDGE_ADAPTER_LINK_SPEED_QUERY_FAILED: Int = -1073727124

const val EVENT_BRIDGE_ADAPTER_MAC_ADDR_QUERY_FAILED: Int = -1073727123

const val EVENT_BRIDGE_ADAPTER_FILTER_FAILED: Int = -1073727122

const val EVENT_BRIDGE_ADAPTER_NAME_QUERY_FAILED: Int = -1073727121

const val EVENT_BRIDGE_ADAPTER_BIND_FAILED: Int = -1073727120

const val EVENT_DAV_REDIR_DELAYED_WRITE_FAILED: Int = -2147468848

const val EVENT_WEBCLIENT_CLOSE_PUT_FAILED: Int = -2147468747

const val EVENT_WEBCLIENT_CLOSE_DELETE_FAILED: Int = -2147468746

const val EVENT_WEBCLIENT_CLOSE_PROPPATCH_FAILED: Int = -2147468745

const val EVENT_WEBCLIENT_SETINFO_PROPPATCH_FAILED: Int = -2147468744

const val EVENT_WSK_OWNINGTHREAD_PARAMETER_IGNORED: Int = -1073725824

const val EVENT_WINSOCK_TDI_FILTER_DETECTED: Int = -2147467647

const val EVENT_WINSOCK_CLOSESOCKET_STUCK: Int = -2147467646

const val EVENT_WINSOCK_TDI_PROVIDER_DETECTED: Int = -2147467645

const val EVENT_WINSOCK_TDI_PROVIDER_BLOCKED: Int = -2147467644

const val EVENT_EQOS_INFO_MACHINE_POLICY_REFRESH_NO_CHANGE: Int = 1073758324

const val EVENT_EQOS_INFO_MACHINE_POLICY_REFRESH_WITH_CHANGE: Int = 1073758325

const val EVENT_EQOS_INFO_USER_POLICY_REFRESH_NO_CHANGE: Int = 1073758326

const val EVENT_EQOS_INFO_USER_POLICY_REFRESH_WITH_CHANGE: Int = 1073758327

const val EVENT_EQOS_INFO_TCP_AUTOTUNING_NOT_CONFIGURED: Int = 1073758328

const val EVENT_EQOS_INFO_TCP_AUTOTUNING_OFF: Int = 1073758329

const val EVENT_EQOS_INFO_TCP_AUTOTUNING_HIGHLY_RESTRICTED: Int = 1073758330

const val EVENT_EQOS_INFO_TCP_AUTOTUNING_RESTRICTED: Int = 1073758331

const val EVENT_EQOS_INFO_TCP_AUTOTUNING_NORMAL: Int = 1073758332

const val EVENT_EQOS_INFO_APP_MARKING_NOT_CONFIGURED: Int = 1073758333

const val EVENT_EQOS_INFO_APP_MARKING_IGNORED: Int = 1073758334

const val EVENT_EQOS_INFO_APP_MARKING_ALLOWED: Int = 1073758335

const val EVENT_EQOS_INFO_LOCAL_SETTING_DONT_USE_NLA: Int = 1073758336

const val EVENT_EQOS_URL_QOS_APPLICATION_CONFLICT: Int = 1073758337

const val EVENT_EQOS_WARNING_TEST_1: Int = -2147467048

const val EVENT_EQOS_WARNING_TEST_2: Int = -2147467047

const val EVENT_EQOS_WARNING_MACHINE_POLICY_VERSION: Int = -2147467046

const val EVENT_EQOS_WARNING_USER_POLICY_VERSION: Int = -2147467045

const val EVENT_EQOS_WARNING_MACHINE_POLICY_PROFILE_NOT_SPECIFIED: Int = -2147467044

const val EVENT_EQOS_WARNING_USER_POLICY_PROFILE_NOT_SPECIFIED: Int = -2147467043

const val EVENT_EQOS_WARNING_MACHINE_POLICY_QUOTA_EXCEEDED: Int = -2147467042

const val EVENT_EQOS_WARNING_USER_POLICY_QUOTA_EXCEEDED: Int = -2147467041

const val EVENT_EQOS_WARNING_MACHINE_POLICY_CONFLICT: Int = -2147467040

const val EVENT_EQOS_WARNING_USER_POLICY_CONFLICT: Int = -2147467039

const val EVENT_EQOS_WARNING_MACHINE_POLICY_NO_FULLPATH_APPNAME: Int = -2147467038

const val EVENT_EQOS_WARNING_USER_POLICY_NO_FULLPATH_APPNAME: Int = -2147467037

const val EVENT_EQOS_ERROR_MACHINE_POLICY_REFERESH: Int = -1073725124

const val EVENT_EQOS_ERROR_USER_POLICY_REFERESH: Int = -1073725123

const val EVENT_EQOS_ERROR_OPENING_MACHINE_POLICY_ROOT_KEY: Int = -1073725122

const val EVENT_EQOS_ERROR_OPENING_USER_POLICY_ROOT_KEY: Int = -1073725121

const val EVENT_EQOS_ERROR_MACHINE_POLICY_KEYNAME_TOO_LONG: Int = -1073725120

const val EVENT_EQOS_ERROR_USER_POLICY_KEYNAME_TOO_LONG: Int = -1073725119

const val EVENT_EQOS_ERROR_MACHINE_POLICY_KEYNAME_SIZE_ZERO: Int = -1073725118

const val EVENT_EQOS_ERROR_USER_POLICY_KEYNAME_SIZE_ZERO: Int = -1073725117

const val EVENT_EQOS_ERROR_OPENING_MACHINE_POLICY_SUBKEY: Int = -1073725116

const val EVENT_EQOS_ERROR_OPENING_USER_POLICY_SUBKEY: Int = -1073725115

const val EVENT_EQOS_ERROR_PROCESSING_MACHINE_POLICY_FIELD: Int = -1073725114

const val EVENT_EQOS_ERROR_PROCESSING_USER_POLICY_FIELD: Int = -1073725113

const val EVENT_EQOS_ERROR_SETTING_TCP_AUTOTUNING: Int = -1073725112

const val EVENT_EQOS_ERROR_SETTING_APP_MARKING: Int = -1073725111

const val EVENT_WINNAT_SESSION_LIMIT_REACHED: Int = -2147466648

const val HARDWARE_ADDRESS_LENGTH: UInt = 0x6u

const val NETMAN_VARTYPE_ULONG: UInt = 0x0u

const val NETMAN_VARTYPE_HARDWARE_ADDRESS: UInt = 0x1u

const val NETMAN_VARTYPE_STRING: UInt = 0x2u

const val REPL_ROLE_EXPORT: UInt = 0x1u

const val REPL_ROLE_IMPORT: UInt = 0x2u

const val REPL_ROLE_BOTH: UInt = 0x3u

const val REPL_INTERVAL_INFOLEVEL: UInt = 0x3e8u

const val REPL_PULSE_INFOLEVEL: UInt = 0x3e9u

const val REPL_GUARDTIME_INFOLEVEL: UInt = 0x3eau

const val REPL_RANDOM_INFOLEVEL: UInt = 0x3ebu

const val REPL_INTEGRITY_FILE: UInt = 0x1u

const val REPL_INTEGRITY_TREE: UInt = 0x2u

const val REPL_EXTENT_FILE: UInt = 0x1u

const val REPL_EXTENT_TREE: UInt = 0x2u

const val REPL_EXPORT_INTEGRITY_INFOLEVEL: UInt = 0x3e8u

const val REPL_EXPORT_EXTENT_INFOLEVEL: UInt = 0x3e9u

const val REPL_UNLOCK_NOFORCE: UInt = 0x0u

const val REPL_UNLOCK_FORCE: UInt = 0x1u

const val REPL_STATE_OK: UInt = 0x0u

const val REPL_STATE_NO_MASTER: UInt = 0x1u

const val REPL_STATE_NO_SYNC: UInt = 0x2u

const val REPL_STATE_NEVER_REPLICATED: UInt = 0x3u

const val SERVICE_WORKSTATION: String = "LanmanWorkstation"

const val SERVICE_LM20_WORKSTATION: String = "WORKSTATION"

const val WORKSTATION_DISPLAY_NAME: String = "Workstation"

const val SERVICE_SERVER: String = "LanmanServer"

const val SERVICE_LM20_SERVER: String = "SERVER"

const val SERVER_DISPLAY_NAME: String = "Server"

const val SERVICE_BROWSER: String = "BROWSER"

const val SERVICE_LM20_BROWSER: String = "BROWSER"

const val SERVICE_MESSENGER: String = "MESSENGER"

const val SERVICE_LM20_MESSENGER: String = "MESSENGER"

const val SERVICE_NETRUN: String = "NETRUN"

const val SERVICE_LM20_NETRUN: String = "NETRUN"

const val SERVICE_SPOOLER: String = "SPOOLER"

const val SERVICE_LM20_SPOOLER: String = "SPOOLER"

const val SERVICE_ALERTER: String = "ALERTER"

const val SERVICE_LM20_ALERTER: String = "ALERTER"

const val SERVICE_NETLOGON: String = "NETLOGON"

const val SERVICE_LM20_NETLOGON: String = "NETLOGON"

const val SERVICE_NETPOPUP: String = "NETPOPUP"

const val SERVICE_LM20_NETPOPUP: String = "NETPOPUP"

const val SERVICE_SQLSERVER: String = "SQLSERVER"

const val SERVICE_LM20_SQLSERVER: String = "SQLSERVER"

const val SERVICE_REPL: String = "REPLICATOR"

const val SERVICE_LM20_REPL: String = "REPLICATOR"

const val SERVICE_RIPL: String = "REMOTEBOOT"

const val SERVICE_LM20_RIPL: String = "REMOTEBOOT"

const val SERVICE_TIMESOURCE: String = "TIMESOURCE"

const val SERVICE_LM20_TIMESOURCE: String = "TIMESOURCE"

const val SERVICE_AFP: String = "AFP"

const val SERVICE_LM20_AFP: String = "AFP"

const val SERVICE_UPS: String = "UPS"

const val SERVICE_LM20_UPS: String = "UPS"

const val SERVICE_XACTSRV: String = "XACTSRV"

const val SERVICE_LM20_XACTSRV: String = "XACTSRV"

const val SERVICE_TCPIP: String = "TCPIP"

const val SERVICE_LM20_TCPIP: String = "TCPIP"

const val SERVICE_NBT: String = "NBT"

const val SERVICE_LM20_NBT: String = "NBT"

const val SERVICE_LMHOSTS: String = "LMHOSTS"

const val SERVICE_LM20_LMHOSTS: String = "LMHOSTS"

const val SERVICE_TELNET: String = "Telnet"

const val SERVICE_LM20_TELNET: String = "Telnet"

const val SERVICE_SCHEDULE: String = "Schedule"

const val SERVICE_LM20_SCHEDULE: String = "Schedule"

const val SERVICE_NTLMSSP: String = "NtLmSsp"

const val SERVICE_DHCP: String = "DHCP"

const val SERVICE_LM20_DHCP: String = "DHCP"

const val SERVICE_NWSAP: String = "NwSapAgent"

const val SERVICE_LM20_NWSAP: String = "NwSapAgent"

const val NWSAP_DISPLAY_NAME: String = "NW Sap Agent"

const val SERVICE_NWCS: String = "NWCWorkstation"

const val SERVICE_DNS_CACHE: String = "DnsCache"

const val SERVICE_W32TIME: String = "w32time"

const val SERVCE_LM20_W32TIME: String = "w32time"

const val SERVICE_KDC: String = "kdc"

const val SERVICE_LM20_KDC: String = "kdc"

const val SERVICE_LOCALKDC: String = "localkdc"

const val SERVICE_LM20_LOCALKDC: String = "localkdc"

const val SERVICE_RPCLOCATOR: String = "RPCLOCATOR"

const val SERVICE_LM20_RPCLOCATOR: String = "RPCLOCATOR"

const val SERVICE_TRKSVR: String = "TrkSvr"

const val SERVICE_LM20_TRKSVR: String = "TrkSvr"

const val SERVICE_TRKWKS: String = "TrkWks"

const val SERVICE_LM20_TRKWKS: String = "TrkWks"

const val SERVICE_NTFRS: String = "NtFrs"

const val SERVICE_LM20_NTFRS: String = "NtFrs"

const val SERVICE_ISMSERV: String = "IsmServ"

const val SERVICE_LM20_ISMSERV: String = "IsmServ"

const val SERVICE_NTDS: String = "NTDS"

const val SERVICE_LM20_NTDS: String = "NTDS"

const val SERVICE_ADWS: String = "ADWS"

const val SERVICE_DSROLE: String = "DsRoleSvc"

const val SERVICE_LM20_DSROLE: String = "DsRoleSvc"

const val NETCFG_E_ALREADY_INITIALIZED: Int = -2147180512

const val NETCFG_E_NOT_INITIALIZED: Int = -2147180511

const val NETCFG_E_IN_USE: Int = -2147180510

const val NETCFG_E_NO_WRITE_LOCK: Int = -2147180508

const val NETCFG_E_NEED_REBOOT: Int = -2147180507

const val NETCFG_E_ACTIVE_RAS_CONNECTIONS: Int = -2147180506

const val NETCFG_E_ADAPTER_NOT_FOUND: Int = -2147180505

const val NETCFG_E_COMPONENT_REMOVED_PENDING_REBOOT: Int = -2147180504

const val NETCFG_E_MAX_FILTER_LIMIT: Int = -2147180503

const val NETCFG_E_VMSWITCH_ACTIVE_OVER_ADAPTER: Int = -2147180502

const val NETCFG_E_DUPLICATE_INSTANCEID: Int = -2147180501

const val NETCFG_S_REBOOT: Int = 303136

const val NETCFG_S_DISABLE_QUERY: Int = 303138

const val NETCFG_S_STILL_REFERENCED: Int = 303139

const val NETCFG_S_CAUSED_SETUP_CHANGE: Int = 303140

const val NETCFG_S_COMMIT_NOW: Int = 303141

const val NETCFG_CLIENT_CID_MS_MSClient: String = "ms_msclient"

const val NETCFG_SERVICE_CID_MS_SERVER: String = "ms_server"

const val NETCFG_SERVICE_CID_MS_NETBIOS: String = "ms_netbios"

const val NETCFG_SERVICE_CID_MS_PSCHED: String = "ms_pschedpc"

const val NETCFG_SERVICE_CID_MS_WLBS: String = "ms_wlbs"

const val NETCFG_TRANS_CID_MS_APPLETALK: String = "ms_appletalk"

const val NETCFG_TRANS_CID_MS_NETBEUI: String = "ms_netbeui"

const val NETCFG_TRANS_CID_MS_NETMON: String = "ms_netmon"

const val NETCFG_TRANS_CID_MS_NWIPX: String = "ms_nwipx"

const val NETCFG_TRANS_CID_MS_NWSPX: String = "ms_nwspx"

const val NETCFG_TRANS_CID_MS_TCPIP: String = "ms_tcpip"

const val WZC_PROFILE_SUCCESS: UInt = 0x0u

const val WZC_PROFILE_XML_ERROR_NO_VERSION: UInt = 0x1u

const val WZC_PROFILE_XML_ERROR_BAD_VERSION: UInt = 0x2u

const val WZC_PROFILE_XML_ERROR_UNSUPPORTED_VERSION: UInt = 0x3u

const val WZC_PROFILE_XML_ERROR_SSID_NOT_FOUND: UInt = 0x4u

const val WZC_PROFILE_XML_ERROR_BAD_SSID: UInt = 0x5u

const val WZC_PROFILE_XML_ERROR_CONNECTION_TYPE: UInt = 0x6u

const val WZC_PROFILE_XML_ERROR_AUTHENTICATION: UInt = 0x7u

const val WZC_PROFILE_XML_ERROR_ENCRYPTION: UInt = 0x8u

const val WZC_PROFILE_XML_ERROR_KEY_PROVIDED_AUTOMATICALLY: UInt = 0x9u

const val WZC_PROFILE_XML_ERROR_1X_ENABLED: UInt = 0xau

const val WZC_PROFILE_XML_ERROR_EAP_METHOD: UInt = 0xbu

const val WZC_PROFILE_XML_ERROR_BAD_KEY_INDEX: UInt = 0xcu

const val WZC_PROFILE_XML_ERROR_KEY_INDEX_RANGE: UInt = 0xdu

const val WZC_PROFILE_XML_ERROR_BAD_NETWORK_KEY: UInt = 0xeu

const val WZC_PROFILE_CONFIG_ERROR_INVALID_AUTH_FOR_CONNECTION_TYPE: UInt = 0xfu

const val WZC_PROFILE_CONFIG_ERROR_INVALID_ENCRYPTION_FOR_AUTHMODE: UInt = 0x10u

const val WZC_PROFILE_CONFIG_ERROR_KEY_REQUIRED: UInt = 0x11u

const val WZC_PROFILE_CONFIG_ERROR_KEY_INDEX_REQUIRED: UInt = 0x12u

const val WZC_PROFILE_CONFIG_ERROR_KEY_INDEX_NOT_APPLICABLE: UInt = 0x13u

const val WZC_PROFILE_CONFIG_ERROR_1X_NOT_ALLOWED: UInt = 0x14u

const val WZC_PROFILE_CONFIG_ERROR_1X_NOT_ALLOWED_KEY_REQUIRED: UInt = 0x15u

const val WZC_PROFILE_CONFIG_ERROR_1X_NOT_ENABLED_KEY_PROVIDED: UInt = 0x16u

const val WZC_PROFILE_CONFIG_ERROR_EAP_METHOD_REQUIRED: UInt = 0x17u

const val WZC_PROFILE_CONFIG_ERROR_EAP_METHOD_NOT_APPLICABLE: UInt = 0x18u

const val WZC_PROFILE_CONFIG_ERROR_WPA_NOT_SUPPORTED: UInt = 0x19u

const val WZC_PROFILE_CONFIG_ERROR_WPA_ENCRYPTION_NOT_SUPPORTED: UInt = 0x1au

const val WZC_PROFILE_SET_ERROR_DUPLICATE_NETWORK: UInt = 0x1bu

const val WZC_PROFILE_SET_ERROR_MEMORY_ALLOCATION: UInt = 0x1cu

const val WZC_PROFILE_SET_ERROR_READING_1X_CONFIG: UInt = 0x1du

const val WZC_PROFILE_SET_ERROR_WRITING_1X_CONFIG: UInt = 0x1eu

const val WZC_PROFILE_SET_ERROR_WRITING_WZC_CFG: UInt = 0x1fu

const val WZC_PROFILE_API_ERROR_NOT_SUPPORTED: UInt = 0x20u

const val WZC_PROFILE_API_ERROR_FAILED_TO_LOAD_XML: UInt = 0x21u

const val WZC_PROFILE_API_ERROR_FAILED_TO_LOAD_SCHEMA: UInt = 0x22u

const val WZC_PROFILE_API_ERROR_XML_VALIDATION_FAILED: UInt = 0x23u

const val WZC_PROFILE_API_ERROR_INTERNAL: UInt = 0x24u

const val RF_ROUTING: UInt = 0x1u

const val RF_ROUTINGV6: UInt = 0x2u

const val RF_DEMAND_UPDATE_ROUTES: UInt = 0x4u

const val RF_ADD_ALL_INTERFACES: UInt = 0x10u

const val RF_MULTICAST: UInt = 0x20u

const val RF_POWER: UInt = 0x40u

const val MS_ROUTER_VERSION: UInt = 0x600u

const val ROUTING_DOMAIN_INFO_REVISION_1: UInt = 0x1u

const val INTERFACE_INFO_REVISION_1: UInt = 0x1u

const val IR_PROMISCUOUS: UInt = 0x0u

const val IR_PROMISCUOUS_MULTICAST: UInt = 0x1u

const val PROTO_IP_MSDP: UInt = 0x9u

const val PROTO_IP_IGMP: UInt = 0xau

const val PROTO_IP_BGMP: UInt = 0xbu

const val PROTO_IP_VRRP: UInt = 0x70u

const val PROTO_IP_BOOTP: UInt = 0x270fu

const val PROTO_IPV6_DHCP: UInt = 0x3e7u

const val PROTO_IP_DNS_PROXY: UInt = 0x2713u

const val PROTO_IP_DHCP_ALLOCATOR: UInt = 0x2714u

const val PROTO_IP_NAT: UInt = 0x2715u

const val PROTO_IP_DIFFSERV: UInt = 0x2718u

const val PROTO_IP_MGM: UInt = 0x2719u

const val PROTO_IP_ALG: UInt = 0x271au

const val PROTO_IP_H323: UInt = 0x271bu

const val PROTO_IP_FTP: UInt = 0x271cu

const val PROTO_IP_DTP: UInt = 0x271du

const val PROTO_TYPE_UCAST: UInt = 0x0u

const val PROTO_TYPE_MCAST: UInt = 0x1u

const val PROTO_TYPE_MS0: UInt = 0x2u

const val PROTO_TYPE_MS1: UInt = 0x3u

const val PROTO_VENDOR_MS0: UInt = 0x0u

const val PROTO_VENDOR_MS1: UInt = 0x137u

const val PROTO_VENDOR_MS2: UInt = 0x3fffu

const val IPX_PROTOCOL_BASE: UInt = 0x1ffffu

const val IPX_PROTOCOL_RIP: UInt = 0x20000u

const val RIS_INTERFACE_ADDRESS_CHANGE: UInt = 0x0u

const val RIS_INTERFACE_ENABLED: UInt = 0x1u

const val RIS_INTERFACE_DISABLED: UInt = 0x2u

const val RIS_INTERFACE_MEDIA_PRESENT: UInt = 0x3u

const val RIS_INTERFACE_MEDIA_ABSENT: UInt = 0x4u

const val MRINFO_TUNNEL_FLAG: UInt = 0x1u

const val MRINFO_PIM_FLAG: UInt = 0x4u

const val MRINFO_DOWN_FLAG: UInt = 0x10u

const val MRINFO_DISABLED_FLAG: UInt = 0x20u

const val MRINFO_QUERIER_FLAG: UInt = 0x40u

const val MRINFO_LEAF_FLAG: UInt = 0x80u

const val MFE_NO_ERROR: UInt = 0x0u

const val MFE_REACHED_CORE: UInt = 0x1u

const val MFE_OIF_PRUNED: UInt = 0x5u

const val MFE_PRUNED_UPSTREAM: UInt = 0x4u

const val MFE_OLD_ROUTER: UInt = 0xbu

const val MFE_NOT_FORWARDING: UInt = 0x2u

const val MFE_WRONG_IF: UInt = 0x3u

const val MFE_BOUNDARY_REACHED: UInt = 0x6u

const val MFE_NO_MULTICAST: UInt = 0x7u

const val MFE_IIF: UInt = 0x8u

const val MFE_NO_ROUTE: UInt = 0x9u

const val MFE_NOT_LAST_HOP: UInt = 0xau

const val MFE_PROHIBITED: UInt = 0xcu

const val MFE_NO_SPACE: UInt = 0xdu

const val REGISTER_PROTOCOL_ENTRY_POINT_STRING: String = "RegisterProtocol"

const val ALIGN_SIZE: UInt = 0x8u

const val ALIGN_SHIFT: UInt = 0x7u

const val RTR_INFO_BLOCK_VERSION: UInt = 0x1u

const val TRACE_USE_FILE: UInt = 0x1u

const val TRACE_USE_CONSOLE: UInt = 0x2u

const val TRACE_NO_SYNCH: UInt = 0x4u

const val TRACE_NO_STDINFO: UInt = 0x1u

const val TRACE_USE_MASK: UInt = 0x2u

const val TRACE_USE_MSEC: UInt = 0x4u

const val TRACE_USE_DATE: UInt = 0x8u

const val INVALID_TRACEID: UInt = 0xffffffffu

const val RTUTILS_MAX_PROTOCOL_NAME_LEN: UInt = 0x28u

const val RTUTILS_MAX_PROTOCOL_DLL_LEN: UInt = 0x30u

const val MAX_PROTOCOL_NAME_LEN: UInt = 0x28u

const val MAX_PROTOCOL_DLL_LEN: UInt = 0x30u

fun NetUserAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 0, "NETAPI32.dll", "NetUserAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetUserAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetUserAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetUserEnum(servername: CPointer<*>?, level: UInt, filter: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 1, "NETAPI32.dll", "NetUserEnum").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), filter.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetUserEnum(servername: CValuesRef<*>?, level: UInt, filter: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetUserEnum(servername?.getPointer(this), level, filter, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetUserGetInfo(servername: CPointer<*>?, username: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 2, "NETAPI32.dll", "NetUserGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(username), level.toInt(), address(bufptr)).toUInt()

fun NetUserGetInfo(servername: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetUserGetInfo(servername?.getPointer(this), username?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetUserSetInfo(servername: CPointer<*>?, username: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 3, "NETAPI32.dll", "NetUserSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(username), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetUserSetInfo(servername: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetUserSetInfo(servername?.getPointer(this), username?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetUserDel(servername: CPointer<*>?, username: CPointer<*>?): UInt = proc(procs, 4, "NETAPI32.dll", "NetUserDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(username)).toUInt()

fun NetUserDel(servername: CValuesRef<*>?, username: CValuesRef<*>?): UInt = memScoped { NetUserDel(servername?.getPointer(this), username?.getPointer(this)) }

fun NetUserGetGroups(servername: CPointer<*>?, username: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?): UInt = proc(procs, 5, "NETAPI32.dll", "NetUserGetGroups").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(username), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries)).toUInt()

fun NetUserGetGroups(servername: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?): UInt = memScoped { NetUserGetGroups(servername?.getPointer(this), username?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this)) }

fun NetUserSetGroups(servername: CPointer<*>?, username: CPointer<*>?, level: UInt, buf: CPointer<*>?, num_entries: UInt): UInt = proc(procs, 6, "NETAPI32.dll", "NetUserSetGroups").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(servername), address(username), level.toInt(), address(buf), num_entries.toInt()).toUInt()

fun NetUserSetGroups(servername: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, num_entries: UInt): UInt = memScoped { NetUserSetGroups(servername?.getPointer(this), username?.getPointer(this), level, buf?.getPointer(this), num_entries) }

fun NetUserGetLocalGroups(servername: CPointer<*>?, username: CPointer<*>?, level: UInt, flags: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?): UInt = proc(procs, 7, "NETAPI32.dll", "NetUserGetLocalGroups").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(username), level.toInt(), flags.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries)).toUInt()

fun NetUserGetLocalGroups(servername: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, flags: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?): UInt = memScoped { NetUserGetLocalGroups(servername?.getPointer(this), username?.getPointer(this), level, flags, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this)) }

fun NetUserModalsGet(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 8, "NETAPI32.dll", "NetUserModalsGet").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetUserModalsGet(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetUserModalsGet(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetUserModalsSet(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 9, "NETAPI32.dll", "NetUserModalsSet").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetUserModalsSet(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetUserModalsSet(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetUserChangePassword(domainname: CPointer<*>?, username: CPointer<*>?, oldpassword: CPointer<*>?, newpassword: CPointer<*>?): UInt = proc(procs, 10, "NETAPI32.dll", "NetUserChangePassword").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(domainname), address(username), address(oldpassword), address(newpassword)).toUInt()

fun NetUserChangePassword(domainname: CValuesRef<*>?, username: CValuesRef<*>?, oldpassword: CValuesRef<*>?, newpassword: CValuesRef<*>?): UInt = memScoped { NetUserChangePassword(domainname?.getPointer(this), username?.getPointer(this), oldpassword?.getPointer(this), newpassword?.getPointer(this)) }

fun NetGroupAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 11, "NETAPI32.dll", "NetGroupAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetGroupAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetGroupAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetGroupAddUser(servername: CPointer<*>?, GroupName: CPointer<*>?, username: CPointer<*>?): UInt = proc(procs, 12, "NETAPI32.dll", "NetGroupAddUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(servername), address(GroupName), address(username)).toUInt()

fun NetGroupAddUser(servername: CValuesRef<*>?, GroupName: CValuesRef<*>?, username: CValuesRef<*>?): UInt = memScoped { NetGroupAddUser(servername?.getPointer(this), GroupName?.getPointer(this), username?.getPointer(this)) }

fun NetGroupEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 13, "NETAPI32.dll", "NetGroupEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetGroupEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetGroupEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetGroupGetInfo(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 14, "NETAPI32.dll", "NetGroupGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(bufptr)).toUInt()

fun NetGroupGetInfo(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetGroupGetInfo(servername?.getPointer(this), groupname?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetGroupSetInfo(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 15, "NETAPI32.dll", "NetGroupSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetGroupSetInfo(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetGroupSetInfo(servername?.getPointer(this), groupname?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetGroupDel(servername: CPointer<*>?, groupname: CPointer<*>?): UInt = proc(procs, 16, "NETAPI32.dll", "NetGroupDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(groupname)).toUInt()

fun NetGroupDel(servername: CValuesRef<*>?, groupname: CValuesRef<*>?): UInt = memScoped { NetGroupDel(servername?.getPointer(this), groupname?.getPointer(this)) }

fun NetGroupDelUser(servername: CPointer<*>?, GroupName: CPointer<*>?, Username: CPointer<*>?): UInt = proc(procs, 17, "NETAPI32.dll", "NetGroupDelUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(servername), address(GroupName), address(Username)).toUInt()

fun NetGroupDelUser(servername: CValuesRef<*>?, GroupName: CValuesRef<*>?, Username: CValuesRef<*>?): UInt = memScoped { NetGroupDelUser(servername?.getPointer(this), GroupName?.getPointer(this), Username?.getPointer(this)) }

fun NetGroupGetUsers(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, ResumeHandle: CPointer<*>?): UInt = proc(procs, 18, "NETAPI32.dll", "NetGroupGetUsers").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(ResumeHandle)).toUInt()

fun NetGroupGetUsers(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?): UInt = memScoped { NetGroupGetUsers(servername?.getPointer(this), groupname?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), ResumeHandle?.getPointer(this)) }

fun NetGroupSetUsers(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, buf: CPointer<*>?, totalentries: UInt): UInt = proc(procs, 19, "NETAPI32.dll", "NetGroupSetUsers").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(buf), totalentries.toInt()).toUInt()

fun NetGroupSetUsers(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, totalentries: UInt): UInt = memScoped { NetGroupSetUsers(servername?.getPointer(this), groupname?.getPointer(this), level, buf?.getPointer(this), totalentries) }

fun NetLocalGroupAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 20, "NETAPI32.dll", "NetLocalGroupAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetLocalGroupAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetLocalGroupAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetLocalGroupAddMember(servername: CPointer<*>?, groupname: CPointer<*>?, membersid: CPointer<*>?): UInt = proc(procs, 21, "NETAPI32.dll", "NetLocalGroupAddMember").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(servername), address(groupname), address(membersid)).toUInt()

fun NetLocalGroupAddMember(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, membersid: CValuesRef<*>?): UInt = memScoped { NetLocalGroupAddMember(servername?.getPointer(this), groupname?.getPointer(this), membersid?.getPointer(this)) }

fun NetLocalGroupEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resumehandle: CPointer<*>?): UInt = proc(procs, 22, "NETAPI32.dll", "NetLocalGroupEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resumehandle)).toUInt()

fun NetLocalGroupEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resumehandle: CValuesRef<*>?): UInt = memScoped { NetLocalGroupEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resumehandle?.getPointer(this)) }

fun NetLocalGroupGetInfo(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 23, "NETAPI32.dll", "NetLocalGroupGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(bufptr)).toUInt()

fun NetLocalGroupGetInfo(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetLocalGroupGetInfo(servername?.getPointer(this), groupname?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetLocalGroupSetInfo(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 24, "NETAPI32.dll", "NetLocalGroupSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetLocalGroupSetInfo(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetLocalGroupSetInfo(servername?.getPointer(this), groupname?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetLocalGroupDel(servername: CPointer<*>?, groupname: CPointer<*>?): UInt = proc(procs, 25, "NETAPI32.dll", "NetLocalGroupDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(groupname)).toUInt()

fun NetLocalGroupDel(servername: CValuesRef<*>?, groupname: CValuesRef<*>?): UInt = memScoped { NetLocalGroupDel(servername?.getPointer(this), groupname?.getPointer(this)) }

fun NetLocalGroupDelMember(servername: CPointer<*>?, groupname: CPointer<*>?, membersid: CPointer<*>?): UInt = proc(procs, 26, "NETAPI32.dll", "NetLocalGroupDelMember").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(servername), address(groupname), address(membersid)).toUInt()

fun NetLocalGroupDelMember(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, membersid: CValuesRef<*>?): UInt = memScoped { NetLocalGroupDelMember(servername?.getPointer(this), groupname?.getPointer(this), membersid?.getPointer(this)) }

fun NetLocalGroupGetMembers(servername: CPointer<*>?, localgroupname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resumehandle: CPointer<*>?): UInt = proc(procs, 27, "NETAPI32.dll", "NetLocalGroupGetMembers").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), address(localgroupname), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resumehandle)).toUInt()

fun NetLocalGroupGetMembers(servername: CValuesRef<*>?, localgroupname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resumehandle: CValuesRef<*>?): UInt = memScoped { NetLocalGroupGetMembers(servername?.getPointer(this), localgroupname?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resumehandle?.getPointer(this)) }

fun NetLocalGroupSetMembers(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, buf: CPointer<*>?, totalentries: UInt): UInt = proc(procs, 28, "NETAPI32.dll", "NetLocalGroupSetMembers").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(buf), totalentries.toInt()).toUInt()

fun NetLocalGroupSetMembers(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, totalentries: UInt): UInt = memScoped { NetLocalGroupSetMembers(servername?.getPointer(this), groupname?.getPointer(this), level, buf?.getPointer(this), totalentries) }

fun NetLocalGroupAddMembers(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, buf: CPointer<*>?, totalentries: UInt): UInt = proc(procs, 29, "NETAPI32.dll", "NetLocalGroupAddMembers").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(buf), totalentries.toInt()).toUInt()

fun NetLocalGroupAddMembers(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, totalentries: UInt): UInt = memScoped { NetLocalGroupAddMembers(servername?.getPointer(this), groupname?.getPointer(this), level, buf?.getPointer(this), totalentries) }

fun NetLocalGroupDelMembers(servername: CPointer<*>?, groupname: CPointer<*>?, level: UInt, buf: CPointer<*>?, totalentries: UInt): UInt = proc(procs, 30, "NETAPI32.dll", "NetLocalGroupDelMembers").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(servername), address(groupname), level.toInt(), address(buf), totalentries.toInt()).toUInt()

fun NetLocalGroupDelMembers(servername: CValuesRef<*>?, groupname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, totalentries: UInt): UInt = memScoped { NetLocalGroupDelMembers(servername?.getPointer(this), groupname?.getPointer(this), level, buf?.getPointer(this), totalentries) }

fun NetQueryDisplayInformation(ServerName: CPointer<*>?, Level: UInt, Index: UInt, EntriesRequested: UInt, PreferredMaximumLength: UInt, ReturnedEntryCount: CPointer<*>?, SortedBuffer: CPointer<*>?): UInt = proc(procs, 31, "NETAPI32.dll", "NetQueryDisplayInformation").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(ServerName), Level.toInt(), Index.toInt(), EntriesRequested.toInt(), PreferredMaximumLength.toInt(), address(ReturnedEntryCount), address(SortedBuffer)).toUInt()

fun NetQueryDisplayInformation(ServerName: CValuesRef<*>?, Level: UInt, Index: UInt, EntriesRequested: UInt, PreferredMaximumLength: UInt, ReturnedEntryCount: CValuesRef<*>?, SortedBuffer: CValuesRef<*>?): UInt = memScoped { NetQueryDisplayInformation(ServerName?.getPointer(this), Level, Index, EntriesRequested, PreferredMaximumLength, ReturnedEntryCount?.getPointer(this), SortedBuffer?.getPointer(this)) }

fun NetGetDisplayInformationIndex(ServerName: CPointer<*>?, Level: UInt, Prefix: CPointer<*>?, Index: CPointer<*>?): UInt = proc(procs, 32, "NETAPI32.dll", "NetGetDisplayInformationIndex").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerName), Level.toInt(), address(Prefix), address(Index)).toUInt()

fun NetGetDisplayInformationIndex(ServerName: CValuesRef<*>?, Level: UInt, Prefix: CValuesRef<*>?, Index: CValuesRef<*>?): UInt = memScoped { NetGetDisplayInformationIndex(ServerName?.getPointer(this), Level, Prefix?.getPointer(this), Index?.getPointer(this)) }

fun NetAccessAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 33, "NETAPI32.dll", "NetAccessAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetAccessAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetAccessAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetAccessEnum(servername: CPointer<*>?, BasePath: CPointer<*>?, Recursive: UInt, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 34, "NETAPI32.dll", "NetAccessEnum").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), address(BasePath), Recursive.toInt(), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetAccessEnum(servername: CValuesRef<*>?, BasePath: CValuesRef<*>?, Recursive: UInt, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetAccessEnum(servername?.getPointer(this), BasePath?.getPointer(this), Recursive, level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetAccessGetInfo(servername: CPointer<*>?, resource: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 35, "NETAPI32.dll", "NetAccessGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(resource), level.toInt(), address(bufptr)).toUInt()

fun NetAccessGetInfo(servername: CValuesRef<*>?, resource: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetAccessGetInfo(servername?.getPointer(this), resource?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetAccessSetInfo(servername: CPointer<*>?, resource: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 36, "NETAPI32.dll", "NetAccessSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(resource), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetAccessSetInfo(servername: CValuesRef<*>?, resource: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetAccessSetInfo(servername?.getPointer(this), resource?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetAccessDel(servername: CPointer<*>?, resource: CPointer<*>?): UInt = proc(procs, 37, "NETAPI32.dll", "NetAccessDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(resource)).toUInt()

fun NetAccessDel(servername: CValuesRef<*>?, resource: CValuesRef<*>?): UInt = memScoped { NetAccessDel(servername?.getPointer(this), resource?.getPointer(this)) }

fun NetAccessGetUserPerms(servername: CPointer<*>?, UGname: CPointer<*>?, resource: CPointer<*>?, Perms: CPointer<*>?): UInt = proc(procs, 38, "NETAPI32.dll", "NetAccessGetUserPerms").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(servername), address(UGname), address(resource), address(Perms)).toUInt()

fun NetAccessGetUserPerms(servername: CValuesRef<*>?, UGname: CValuesRef<*>?, resource: CValuesRef<*>?, Perms: CValuesRef<*>?): UInt = memScoped { NetAccessGetUserPerms(servername?.getPointer(this), UGname?.getPointer(this), resource?.getPointer(this), Perms?.getPointer(this)) }

fun NetValidatePasswordPolicy(ServerName: CPointer<*>?, Qualifier: CPointer<*>?, ValidationType: Int, InputArg: CPointer<*>?, OutputArg: CPointer<*>?): UInt = proc(procs, 39, "NETAPI32.dll", "NetValidatePasswordPolicy").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(ServerName), address(Qualifier), ValidationType, address(InputArg), address(OutputArg)).toUInt()

fun NetValidatePasswordPolicy(ServerName: CValuesRef<*>?, Qualifier: CValuesRef<*>?, ValidationType: Int, InputArg: CValuesRef<*>?, OutputArg: CValuesRef<*>?): UInt = memScoped { NetValidatePasswordPolicy(ServerName?.getPointer(this), Qualifier?.getPointer(this), ValidationType, InputArg?.getPointer(this), OutputArg?.getPointer(this)) }

fun NetValidatePasswordPolicyFree(OutputArg: CPointer<*>?): UInt = proc(procs, 40, "NETAPI32.dll", "NetValidatePasswordPolicyFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(OutputArg)).toUInt()

fun NetValidatePasswordPolicyFree(OutputArg: CValuesRef<*>?): UInt = memScoped { NetValidatePasswordPolicyFree(OutputArg?.getPointer(this)) }

fun NetGetDCName(ServerName: CPointer<*>?, DomainName: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 41, "NETAPI32.dll", "NetGetDCName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerName), address(DomainName), address(Buffer)).toUInt()

fun NetGetDCName(ServerName: CValuesRef<*>?, DomainName: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { NetGetDCName(ServerName?.getPointer(this), DomainName?.getPointer(this), Buffer?.getPointer(this)) }

fun NetGetAnyDCName(ServerName: CPointer<*>?, DomainName: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 42, "NETAPI32.dll", "NetGetAnyDCName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerName), address(DomainName), address(Buffer)).toUInt()

fun NetGetAnyDCName(ServerName: CValuesRef<*>?, DomainName: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { NetGetAnyDCName(ServerName?.getPointer(this), DomainName?.getPointer(this), Buffer?.getPointer(this)) }

fun I_NetLogonControl2(ServerName: CPointer<*>?, FunctionCode: UInt, QueryLevel: UInt, Data: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 43, "NETAPI32.dll", "I_NetLogonControl2").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ServerName), FunctionCode.toInt(), QueryLevel.toInt(), address(Data), address(Buffer)).toUInt()

fun I_NetLogonControl2(ServerName: CValuesRef<*>?, FunctionCode: UInt, QueryLevel: UInt, Data: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { I_NetLogonControl2(ServerName?.getPointer(this), FunctionCode, QueryLevel, Data?.getPointer(this), Buffer?.getPointer(this)) }

fun NetAddServiceAccount(ServerName: CPointer<*>?, AccountName: CPointer<*>?, Password: CPointer<*>?, Flags: UInt): Int = proc(procs, 44, "NETAPI32.dll", "NetAddServiceAccount").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ServerName), address(AccountName), address(Password), Flags.toInt())

fun NetAddServiceAccount(ServerName: CValuesRef<*>?, AccountName: CValuesRef<*>?, Password: CValuesRef<*>?, Flags: UInt): Int = memScoped { NetAddServiceAccount(ServerName?.getPointer(this), AccountName?.getPointer(this), Password?.getPointer(this), Flags) }

fun NetRemoveServiceAccount(ServerName: CPointer<*>?, AccountName: CPointer<*>?, Flags: UInt): Int = proc(procs, 45, "NETAPI32.dll", "NetRemoveServiceAccount").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ServerName), address(AccountName), Flags.toInt())

fun NetRemoveServiceAccount(ServerName: CValuesRef<*>?, AccountName: CValuesRef<*>?, Flags: UInt): Int = memScoped { NetRemoveServiceAccount(ServerName?.getPointer(this), AccountName?.getPointer(this), Flags) }

fun NetEnumerateServiceAccounts(ServerName: CPointer<*>?, Flags: UInt, AccountsCount: CPointer<*>?, Accounts: CPointer<*>?): Int = proc(procs, 46, "NETAPI32.dll", "NetEnumerateServiceAccounts").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerName), Flags.toInt(), address(AccountsCount), address(Accounts))

fun NetEnumerateServiceAccounts(ServerName: CValuesRef<*>?, Flags: UInt, AccountsCount: CValuesRef<*>?, Accounts: CValuesRef<*>?): Int = memScoped { NetEnumerateServiceAccounts(ServerName?.getPointer(this), Flags, AccountsCount?.getPointer(this), Accounts?.getPointer(this)) }

fun NetIsServiceAccount(ServerName: CPointer<*>?, AccountName: CPointer<*>?, IsService: CPointer<*>?): Int = proc(procs, 47, "NETAPI32.dll", "NetIsServiceAccount").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerName), address(AccountName), address(IsService))

fun NetIsServiceAccount(ServerName: CValuesRef<*>?, AccountName: CValuesRef<*>?, IsService: CValuesRef<*>?): Int = memScoped { NetIsServiceAccount(ServerName?.getPointer(this), AccountName?.getPointer(this), IsService?.getPointer(this)) }

fun NetIsServiceAccount2(ServerName: CPointer<*>?, AccountName: CPointer<*>?, IsService: CPointer<*>?, AccountType: CPointer<*>?): Int = proc(procs, 48, "NETAPI32.dll", "NetIsServiceAccount2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ServerName), address(AccountName), address(IsService), address(AccountType))

fun NetIsServiceAccount2(ServerName: CValuesRef<*>?, AccountName: CValuesRef<*>?, IsService: CValuesRef<*>?, AccountType: CValuesRef<*>?): Int = memScoped { NetIsServiceAccount2(ServerName?.getPointer(this), AccountName?.getPointer(this), IsService?.getPointer(this), AccountType?.getPointer(this)) }

fun NetQueryServiceAccount(ServerName: CPointer<*>?, AccountName: CPointer<*>?, InfoLevel: UInt, Buffer: CPointer<*>?): Int = proc(procs, 49, "NETAPI32.dll", "NetQueryServiceAccount").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ServerName), address(AccountName), InfoLevel.toInt(), address(Buffer))

fun NetQueryServiceAccount(ServerName: CValuesRef<*>?, AccountName: CValuesRef<*>?, InfoLevel: UInt, Buffer: CValuesRef<*>?): Int = memScoped { NetQueryServiceAccount(ServerName?.getPointer(this), AccountName?.getPointer(this), InfoLevel, Buffer?.getPointer(this)) }

fun NetAlertRaise(AlertType: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 50, "NETAPI32.dll", "NetAlertRaise").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(AlertType), address(Buffer), BufferSize.toInt()).toUInt()

fun NetAlertRaise(AlertType: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { NetAlertRaise(AlertType?.getPointer(this), Buffer?.getPointer(this), BufferSize) }

fun NetAlertRaiseEx(AlertType: CPointer<*>?, VariableInfo: CPointer<*>?, VariableInfoSize: UInt, ServiceName: CPointer<*>?): UInt = proc(procs, 51, "NETAPI32.dll", "NetAlertRaiseEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(AlertType), address(VariableInfo), VariableInfoSize.toInt(), address(ServiceName)).toUInt()

fun NetAlertRaiseEx(AlertType: CValuesRef<*>?, VariableInfo: CValuesRef<*>?, VariableInfoSize: UInt, ServiceName: CValuesRef<*>?): UInt = memScoped { NetAlertRaiseEx(AlertType?.getPointer(this), VariableInfo?.getPointer(this), VariableInfoSize, ServiceName?.getPointer(this)) }

fun NetMessageNameAdd(servername: CPointer<*>?, msgname: CPointer<*>?): UInt = proc(procs, 52, "NETAPI32.dll", "NetMessageNameAdd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(msgname)).toUInt()

fun NetMessageNameAdd(servername: CValuesRef<*>?, msgname: CValuesRef<*>?): UInt = memScoped { NetMessageNameAdd(servername?.getPointer(this), msgname?.getPointer(this)) }

fun NetMessageNameEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 53, "NETAPI32.dll", "NetMessageNameEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetMessageNameEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetMessageNameEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetMessageNameGetInfo(servername: CPointer<*>?, msgname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 54, "NETAPI32.dll", "NetMessageNameGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(msgname), level.toInt(), address(bufptr)).toUInt()

fun NetMessageNameGetInfo(servername: CValuesRef<*>?, msgname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetMessageNameGetInfo(servername?.getPointer(this), msgname?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetMessageNameDel(servername: CPointer<*>?, msgname: CPointer<*>?): UInt = proc(procs, 55, "NETAPI32.dll", "NetMessageNameDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(msgname)).toUInt()

fun NetMessageNameDel(servername: CValuesRef<*>?, msgname: CValuesRef<*>?): UInt = memScoped { NetMessageNameDel(servername?.getPointer(this), msgname?.getPointer(this)) }

fun NetMessageBufferSend(servername: CPointer<*>?, msgname: CPointer<*>?, fromname: CPointer<*>?, buf: CPointer<*>?, buflen: UInt): UInt = proc(procs, 56, "NETAPI32.dll", "NetMessageBufferSend").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(servername), address(msgname), address(fromname), address(buf), buflen.toInt()).toUInt()

fun NetMessageBufferSend(servername: CValuesRef<*>?, msgname: CValuesRef<*>?, fromname: CValuesRef<*>?, buf: CValuesRef<*>?, buflen: UInt): UInt = memScoped { NetMessageBufferSend(servername?.getPointer(this), msgname?.getPointer(this), fromname?.getPointer(this), buf?.getPointer(this), buflen) }

fun NetRemoteTOD(UncServerName: CPointer<*>?, BufferPtr: CPointer<*>?): UInt = proc(procs, 57, "NETAPI32.dll", "NetRemoteTOD").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UncServerName), address(BufferPtr)).toUInt()

fun NetRemoteTOD(UncServerName: CValuesRef<*>?, BufferPtr: CValuesRef<*>?): UInt = memScoped { NetRemoteTOD(UncServerName?.getPointer(this), BufferPtr?.getPointer(this)) }

fun NetRemoteComputerSupports(UncServerName: CPointer<*>?, OptionsWanted: UInt, OptionsSupported: CPointer<*>?): UInt = proc(procs, 58, "NETAPI32.dll", "NetRemoteComputerSupports").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(UncServerName), OptionsWanted.toInt(), address(OptionsSupported)).toUInt()

fun NetRemoteComputerSupports(UncServerName: CValuesRef<*>?, OptionsWanted: UInt, OptionsSupported: CValuesRef<*>?): UInt = memScoped { NetRemoteComputerSupports(UncServerName?.getPointer(this), OptionsWanted, OptionsSupported?.getPointer(this)) }

fun NetReplGetInfo(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 59, "NETAPI32.dll", "NetReplGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetReplGetInfo(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetReplGetInfo(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetReplSetInfo(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 60, "NETAPI32.dll", "NetReplSetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetReplSetInfo(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetReplSetInfo(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetReplExportDirAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 61, "NETAPI32.dll", "NetReplExportDirAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetReplExportDirAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetReplExportDirAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetReplExportDirDel(servername: CPointer<*>?, dirname: CPointer<*>?): UInt = proc(procs, 62, "NETAPI32.dll", "NetReplExportDirDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(dirname)).toUInt()

fun NetReplExportDirDel(servername: CValuesRef<*>?, dirname: CValuesRef<*>?): UInt = memScoped { NetReplExportDirDel(servername?.getPointer(this), dirname?.getPointer(this)) }

fun NetReplExportDirEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resumehandle: CPointer<*>?): UInt = proc(procs, 63, "NETAPI32.dll", "NetReplExportDirEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resumehandle)).toUInt()

fun NetReplExportDirEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resumehandle: CValuesRef<*>?): UInt = memScoped { NetReplExportDirEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resumehandle?.getPointer(this)) }

fun NetReplExportDirGetInfo(servername: CPointer<*>?, dirname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 64, "NETAPI32.dll", "NetReplExportDirGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(dirname), level.toInt(), address(bufptr)).toUInt()

fun NetReplExportDirGetInfo(servername: CValuesRef<*>?, dirname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetReplExportDirGetInfo(servername?.getPointer(this), dirname?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetReplExportDirSetInfo(servername: CPointer<*>?, dirname: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 65, "NETAPI32.dll", "NetReplExportDirSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(dirname), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetReplExportDirSetInfo(servername: CValuesRef<*>?, dirname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetReplExportDirSetInfo(servername?.getPointer(this), dirname?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetReplExportDirLock(servername: CPointer<*>?, dirname: CPointer<*>?): UInt = proc(procs, 66, "NETAPI32.dll", "NetReplExportDirLock").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(dirname)).toUInt()

fun NetReplExportDirLock(servername: CValuesRef<*>?, dirname: CValuesRef<*>?): UInt = memScoped { NetReplExportDirLock(servername?.getPointer(this), dirname?.getPointer(this)) }

fun NetReplExportDirUnlock(servername: CPointer<*>?, dirname: CPointer<*>?, unlockforce: UInt): UInt = proc(procs, 67, "NETAPI32.dll", "NetReplExportDirUnlock").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(servername), address(dirname), unlockforce.toInt()).toUInt()

fun NetReplExportDirUnlock(servername: CValuesRef<*>?, dirname: CValuesRef<*>?, unlockforce: UInt): UInt = memScoped { NetReplExportDirUnlock(servername?.getPointer(this), dirname?.getPointer(this), unlockforce) }

fun NetReplImportDirAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 68, "NETAPI32.dll", "NetReplImportDirAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetReplImportDirAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetReplImportDirAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetReplImportDirDel(servername: CPointer<*>?, dirname: CPointer<*>?): UInt = proc(procs, 69, "NETAPI32.dll", "NetReplImportDirDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(dirname)).toUInt()

fun NetReplImportDirDel(servername: CValuesRef<*>?, dirname: CValuesRef<*>?): UInt = memScoped { NetReplImportDirDel(servername?.getPointer(this), dirname?.getPointer(this)) }

fun NetReplImportDirEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resumehandle: CPointer<*>?): UInt = proc(procs, 70, "NETAPI32.dll", "NetReplImportDirEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resumehandle)).toUInt()

fun NetReplImportDirEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resumehandle: CValuesRef<*>?): UInt = memScoped { NetReplImportDirEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resumehandle?.getPointer(this)) }

fun NetReplImportDirGetInfo(servername: CPointer<*>?, dirname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 71, "NETAPI32.dll", "NetReplImportDirGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(dirname), level.toInt(), address(bufptr)).toUInt()

fun NetReplImportDirGetInfo(servername: CValuesRef<*>?, dirname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetReplImportDirGetInfo(servername?.getPointer(this), dirname?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetReplImportDirLock(servername: CPointer<*>?, dirname: CPointer<*>?): UInt = proc(procs, 72, "NETAPI32.dll", "NetReplImportDirLock").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(servername), address(dirname)).toUInt()

fun NetReplImportDirLock(servername: CValuesRef<*>?, dirname: CValuesRef<*>?): UInt = memScoped { NetReplImportDirLock(servername?.getPointer(this), dirname?.getPointer(this)) }

fun NetReplImportDirUnlock(servername: CPointer<*>?, dirname: CPointer<*>?, unlockforce: UInt): UInt = proc(procs, 73, "NETAPI32.dll", "NetReplImportDirUnlock").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(servername), address(dirname), unlockforce.toInt()).toUInt()

fun NetReplImportDirUnlock(servername: CValuesRef<*>?, dirname: CValuesRef<*>?, unlockforce: UInt): UInt = memScoped { NetReplImportDirUnlock(servername?.getPointer(this), dirname?.getPointer(this), unlockforce) }

fun NetServerEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, servertype: UInt, domain: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 74, "NETAPI32.dll", "NetServerEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), servertype.toInt(), address(domain), address(resume_handle)).toUInt()

fun NetServerEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, servertype: UInt, domain: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetServerEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), servertype, domain?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetServerGetInfo(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 75, "NETAPI32.dll", "NetServerGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetServerGetInfo(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetServerGetInfo(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetServerSetInfo(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, ParmError: CPointer<*>?): UInt = proc(procs, 76, "NETAPI32.dll", "NetServerSetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(ParmError)).toUInt()

fun NetServerSetInfo(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, ParmError: CValuesRef<*>?): UInt = memScoped { NetServerSetInfo(servername?.getPointer(this), level, buf?.getPointer(this), ParmError?.getPointer(this)) }

fun NetServerDiskEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 77, "NETAPI32.dll", "NetServerDiskEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetServerDiskEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetServerDiskEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetServerComputerNameAdd(ServerName: CPointer<*>?, EmulatedDomainName: CPointer<*>?, EmulatedServerName: CPointer<*>?): UInt = proc(procs, 78, "NETAPI32.dll", "NetServerComputerNameAdd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerName), address(EmulatedDomainName), address(EmulatedServerName)).toUInt()

fun NetServerComputerNameAdd(ServerName: CValuesRef<*>?, EmulatedDomainName: CValuesRef<*>?, EmulatedServerName: CValuesRef<*>?): UInt = memScoped { NetServerComputerNameAdd(ServerName?.getPointer(this), EmulatedDomainName?.getPointer(this), EmulatedServerName?.getPointer(this)) }

fun NetServerComputerNameDel(ServerName: CPointer<*>?, EmulatedServerName: CPointer<*>?): UInt = proc(procs, 79, "NETAPI32.dll", "NetServerComputerNameDel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerName), address(EmulatedServerName)).toUInt()

fun NetServerComputerNameDel(ServerName: CValuesRef<*>?, EmulatedServerName: CValuesRef<*>?): UInt = memScoped { NetServerComputerNameDel(ServerName?.getPointer(this), EmulatedServerName?.getPointer(this)) }

fun NetServerTransportAdd(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 80, "NETAPI32.dll", "NetServerTransportAdd").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetServerTransportAdd(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetServerTransportAdd(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetServerTransportAddEx(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 81, "NETAPI32.dll", "NetServerTransportAddEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetServerTransportAddEx(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetServerTransportAddEx(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetServerTransportDel(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 82, "NETAPI32.dll", "NetServerTransportDel").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetServerTransportDel(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetServerTransportDel(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetServerTransportEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 83, "NETAPI32.dll", "NetServerTransportEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetServerTransportEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetServerTransportEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetServiceControl(servername: CPointer<*>?, service: CPointer<*>?, opcode: UInt, arg: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 84, "NETAPI32.dll", "NetServiceControl").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(servername), address(service), opcode.toInt(), arg.toInt(), address(bufptr)).toUInt()

fun NetServiceControl(servername: CValuesRef<*>?, service: CValuesRef<*>?, opcode: UInt, arg: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetServiceControl(servername?.getPointer(this), service?.getPointer(this), opcode, arg, bufptr?.getPointer(this)) }

fun NetServiceEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 85, "NETAPI32.dll", "NetServiceEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetServiceEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetServiceEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetServiceGetInfo(servername: CPointer<*>?, service: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 86, "NETAPI32.dll", "NetServiceGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(service), level.toInt(), address(bufptr)).toUInt()

fun NetServiceGetInfo(servername: CValuesRef<*>?, service: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetServiceGetInfo(servername?.getPointer(this), service?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetServiceInstall(servername: CPointer<*>?, service: CPointer<*>?, argc: UInt, argv: CPointer<*>?, bufptr: CPointer<*>?): UInt = proc(procs, 87, "NETAPI32.dll", "NetServiceInstall").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(service), argc.toInt(), address(argv), address(bufptr)).toUInt()

fun NetServiceInstall(servername: CValuesRef<*>?, service: CValuesRef<*>?, argc: UInt, argv: CValuesRef<*>?, bufptr: CValuesRef<*>?): UInt = memScoped { NetServiceInstall(servername?.getPointer(this), service?.getPointer(this), argc, argv?.getPointer(this), bufptr?.getPointer(this)) }

fun NetUseAdd(servername: CPointer<*>?, LevelFlags: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 88, "NETAPI32.dll", "NetUseAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), LevelFlags.toInt(), address(buf), address(parm_err)).toUInt()

fun NetUseAdd(servername: CValuesRef<*>?, LevelFlags: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetUseAdd(servername?.getPointer(this), LevelFlags, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetUseDel(UncServerName: CPointer<*>?, UseName: CPointer<*>?, ForceLevelFlags: UInt): UInt = proc(procs, 89, "NETAPI32.dll", "NetUseDel").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(UncServerName), address(UseName), ForceLevelFlags.toInt()).toUInt()

fun NetUseDel(UncServerName: CValuesRef<*>?, UseName: CValuesRef<*>?, ForceLevelFlags: UInt): UInt = memScoped { NetUseDel(UncServerName?.getPointer(this), UseName?.getPointer(this), ForceLevelFlags) }

fun NetUseEnum(UncServerName: CPointer<*>?, LevelFlags: UInt, BufPtr: CPointer<*>?, PreferedMaximumSize: UInt, EntriesRead: CPointer<*>?, TotalEntries: CPointer<*>?, ResumeHandle: CPointer<*>?): UInt = proc(procs, 90, "NETAPI32.dll", "NetUseEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(UncServerName), LevelFlags.toInt(), address(BufPtr), PreferedMaximumSize.toInt(), address(EntriesRead), address(TotalEntries), address(ResumeHandle)).toUInt()

fun NetUseEnum(UncServerName: CValuesRef<*>?, LevelFlags: UInt, BufPtr: CValuesRef<*>?, PreferedMaximumSize: UInt, EntriesRead: CValuesRef<*>?, TotalEntries: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?): UInt = memScoped { NetUseEnum(UncServerName?.getPointer(this), LevelFlags, BufPtr?.getPointer(this), PreferedMaximumSize, EntriesRead?.getPointer(this), TotalEntries?.getPointer(this), ResumeHandle?.getPointer(this)) }

fun NetUseGetInfo(UncServerName: CPointer<*>?, UseName: CPointer<*>?, LevelFlags: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 91, "NETAPI32.dll", "NetUseGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(UncServerName), address(UseName), LevelFlags.toInt(), address(bufptr)).toUInt()

fun NetUseGetInfo(UncServerName: CValuesRef<*>?, UseName: CValuesRef<*>?, LevelFlags: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetUseGetInfo(UncServerName?.getPointer(this), UseName?.getPointer(this), LevelFlags, bufptr?.getPointer(this)) }

fun NetWkstaGetInfo(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 92, "NETAPI32.dll", "NetWkstaGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr)).toUInt()

fun NetWkstaGetInfo(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetWkstaGetInfo(servername?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetWkstaSetInfo(servername: CPointer<*>?, level: UInt, buffer: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 93, "NETAPI32.dll", "NetWkstaSetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buffer), address(parm_err)).toUInt()

fun NetWkstaSetInfo(servername: CValuesRef<*>?, level: UInt, buffer: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetWkstaSetInfo(servername?.getPointer(this), level, buffer?.getPointer(this), parm_err?.getPointer(this)) }

fun NetWkstaUserGetInfo(reserved: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 94, "NETAPI32.dll", "NetWkstaUserGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(reserved), level.toInt(), address(bufptr)).toUInt()

fun NetWkstaUserGetInfo(reserved: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetWkstaUserGetInfo(reserved?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetWkstaUserSetInfo(reserved: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 95, "NETAPI32.dll", "NetWkstaUserSetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(reserved), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetWkstaUserSetInfo(reserved: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetWkstaUserSetInfo(reserved?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetWkstaUserEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resumehandle: CPointer<*>?): UInt = proc(procs, 96, "NETAPI32.dll", "NetWkstaUserEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resumehandle)).toUInt()

fun NetWkstaUserEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resumehandle: CValuesRef<*>?): UInt = memScoped { NetWkstaUserEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resumehandle?.getPointer(this)) }

fun NetWkstaTransportAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 97, "NETAPI32.dll", "NetWkstaTransportAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetWkstaTransportAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetWkstaTransportAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetWkstaTransportDel(servername: CPointer<*>?, transportname: CPointer<*>?, ucond: UInt): UInt = proc(procs, 98, "NETAPI32.dll", "NetWkstaTransportDel").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(servername), address(transportname), ucond.toInt()).toUInt()

fun NetWkstaTransportDel(servername: CValuesRef<*>?, transportname: CValuesRef<*>?, ucond: UInt): UInt = memScoped { NetWkstaTransportDel(servername?.getPointer(this), transportname?.getPointer(this), ucond) }

fun NetWkstaTransportEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 99, "NETAPI32.dll", "NetWkstaTransportEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetWkstaTransportEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetWkstaTransportEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetApiBufferAllocate(ByteCount: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 100, "NETAPI32.dll", "NetApiBufferAllocate").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ByteCount.toInt(), address(Buffer)).toUInt()

fun NetApiBufferAllocate(ByteCount: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { NetApiBufferAllocate(ByteCount, Buffer?.getPointer(this)) }

fun NetApiBufferFree(Buffer: CPointer<*>?): UInt = proc(procs, 101, "NETAPI32.dll", "NetApiBufferFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(Buffer)).toUInt()

fun NetApiBufferFree(Buffer: CValuesRef<*>?): UInt = memScoped { NetApiBufferFree(Buffer?.getPointer(this)) }

fun NetApiBufferReallocate(OldBuffer: CPointer<*>?, NewByteCount: UInt, NewBuffer: CPointer<*>?): UInt = proc(procs, 102, "NETAPI32.dll", "NetApiBufferReallocate").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(OldBuffer), NewByteCount.toInt(), address(NewBuffer)).toUInt()

fun NetApiBufferReallocate(OldBuffer: CValuesRef<*>?, NewByteCount: UInt, NewBuffer: CValuesRef<*>?): UInt = memScoped { NetApiBufferReallocate(OldBuffer?.getPointer(this), NewByteCount, NewBuffer?.getPointer(this)) }

fun NetApiBufferSize(Buffer: CPointer<*>?, ByteCount: CPointer<*>?): UInt = proc(procs, 103, "NETAPI32.dll", "NetApiBufferSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Buffer), address(ByteCount)).toUInt()

fun NetApiBufferSize(Buffer: CValuesRef<*>?, ByteCount: CValuesRef<*>?): UInt = memScoped { NetApiBufferSize(Buffer?.getPointer(this), ByteCount?.getPointer(this)) }

fun NetErrorLogClear(UncServerName: CPointer<*>?, BackupFile: CPointer<*>?, Reserved: CPointer<*>?): UInt = proc(procs, 104, "NETAPI32.dll", "NetErrorLogClear").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UncServerName), address(BackupFile), address(Reserved)).toUInt()

fun NetErrorLogClear(UncServerName: CValuesRef<*>?, BackupFile: CValuesRef<*>?, Reserved: CValuesRef<*>?): UInt = memScoped { NetErrorLogClear(UncServerName?.getPointer(this), BackupFile?.getPointer(this), Reserved?.getPointer(this)) }

fun NetErrorLogRead(UncServerName: CPointer<*>?, Reserved1: CPointer<*>?, ErrorLogHandle: CPointer<*>?, Offset: UInt, Reserved2: CPointer<*>?, Reserved3: UInt, OffsetFlag: UInt, BufPtr: CPointer<*>?, PrefMaxSize: UInt, BytesRead: CPointer<*>?, TotalAvailable: CPointer<*>?): UInt = proc(procs, 105, "NETAPI32.dll", "NetErrorLogRead").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(UncServerName), address(Reserved1), address(ErrorLogHandle), Offset.toInt(), address(Reserved2), Reserved3.toInt(), OffsetFlag.toInt(), address(BufPtr), PrefMaxSize.toInt(), address(BytesRead), address(TotalAvailable)).toUInt()

fun NetErrorLogRead(UncServerName: CValuesRef<*>?, Reserved1: CValuesRef<*>?, ErrorLogHandle: CValuesRef<*>?, Offset: UInt, Reserved2: CValuesRef<*>?, Reserved3: UInt, OffsetFlag: UInt, BufPtr: CValuesRef<*>?, PrefMaxSize: UInt, BytesRead: CValuesRef<*>?, TotalAvailable: CValuesRef<*>?): UInt = memScoped { NetErrorLogRead(UncServerName?.getPointer(this), Reserved1?.getPointer(this), ErrorLogHandle?.getPointer(this), Offset, Reserved2?.getPointer(this), Reserved3, OffsetFlag, BufPtr?.getPointer(this), PrefMaxSize, BytesRead?.getPointer(this), TotalAvailable?.getPointer(this)) }

fun NetErrorLogWrite(Reserved1: CPointer<*>?, Code: UInt, Component: CPointer<*>?, Buffer: CPointer<*>?, NumBytes: UInt, MsgBuf: CPointer<*>?, StrCount: UInt, Reserved2: CPointer<*>?): UInt = proc(procs, 106, "NETAPI32.dll", "NetErrorLogWrite").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(Reserved1), Code.toInt(), address(Component), address(Buffer), NumBytes.toInt(), address(MsgBuf), StrCount.toInt(), address(Reserved2)).toUInt()

fun NetErrorLogWrite(Reserved1: CValuesRef<*>?, Code: UInt, Component: CValuesRef<*>?, Buffer: CValuesRef<*>?, NumBytes: UInt, MsgBuf: CValuesRef<*>?, StrCount: UInt, Reserved2: CValuesRef<*>?): UInt = memScoped { NetErrorLogWrite(Reserved1?.getPointer(this), Code, Component?.getPointer(this), Buffer?.getPointer(this), NumBytes, MsgBuf?.getPointer(this), StrCount, Reserved2?.getPointer(this)) }

fun NetConfigGet(server: CPointer<*>?, component: CPointer<*>?, parameter: CPointer<*>?, bufptr: CPointer<*>?): UInt = proc(procs, 107, "NETAPI32.dll", "NetConfigGet").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(server), address(component), address(parameter), address(bufptr)).toUInt()

fun NetConfigGet(server: CValuesRef<*>?, component: CValuesRef<*>?, parameter: CValuesRef<*>?, bufptr: CValuesRef<*>?): UInt = memScoped { NetConfigGet(server?.getPointer(this), component?.getPointer(this), parameter?.getPointer(this), bufptr?.getPointer(this)) }

fun NetConfigGetAll(server: CPointer<*>?, component: CPointer<*>?, bufptr: CPointer<*>?): UInt = proc(procs, 108, "NETAPI32.dll", "NetConfigGetAll").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(server), address(component), address(bufptr)).toUInt()

fun NetConfigGetAll(server: CValuesRef<*>?, component: CValuesRef<*>?, bufptr: CValuesRef<*>?): UInt = memScoped { NetConfigGetAll(server?.getPointer(this), component?.getPointer(this), bufptr?.getPointer(this)) }

fun NetConfigSet(server: CPointer<*>?, reserved1: CPointer<*>?, component: CPointer<*>?, level: UInt, reserved2: UInt, buf: CPointer<*>?, reserved3: UInt): UInt = proc(procs, 109, "NETAPI32.dll", "NetConfigSet").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(server), address(reserved1), address(component), level.toInt(), reserved2.toInt(), address(buf), reserved3.toInt()).toUInt()

fun NetConfigSet(server: CValuesRef<*>?, reserved1: CValuesRef<*>?, component: CValuesRef<*>?, level: UInt, reserved2: UInt, buf: CValuesRef<*>?, reserved3: UInt): UInt = memScoped { NetConfigSet(server?.getPointer(this), reserved1?.getPointer(this), component?.getPointer(this), level, reserved2, buf?.getPointer(this), reserved3) }

fun NetAuditClear(server: CPointer<*>?, backupfile: CPointer<*>?, service: CPointer<*>?): UInt = proc(procs, 110, "NETAPI32.dll", "NetAuditClear").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(server), address(backupfile), address(service)).toUInt()

fun NetAuditClear(server: CValuesRef<*>?, backupfile: CValuesRef<*>?, service: CValuesRef<*>?): UInt = memScoped { NetAuditClear(server?.getPointer(this), backupfile?.getPointer(this), service?.getPointer(this)) }

fun NetAuditRead(server: CPointer<*>?, service: CPointer<*>?, auditloghandle: CPointer<*>?, offset: UInt, reserved1: CPointer<*>?, reserved2: UInt, offsetflag: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, bytesread: CPointer<*>?, totalavailable: CPointer<*>?): UInt = proc(procs, 111, "NETAPI32.dll", "NetAuditRead").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(server), address(service), address(auditloghandle), offset.toInt(), address(reserved1), reserved2.toInt(), offsetflag.toInt(), address(bufptr), prefmaxlen.toInt(), address(bytesread), address(totalavailable)).toUInt()

fun NetAuditRead(server: CValuesRef<*>?, service: CValuesRef<*>?, auditloghandle: CValuesRef<*>?, offset: UInt, reserved1: CValuesRef<*>?, reserved2: UInt, offsetflag: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, bytesread: CValuesRef<*>?, totalavailable: CValuesRef<*>?): UInt = memScoped { NetAuditRead(server?.getPointer(this), service?.getPointer(this), auditloghandle?.getPointer(this), offset, reserved1?.getPointer(this), reserved2, offsetflag, bufptr?.getPointer(this), prefmaxlen, bytesread?.getPointer(this), totalavailable?.getPointer(this)) }

fun NetAuditWrite(type: UInt, buf: CPointer<*>?, numbytes: UInt, service: CPointer<*>?, reserved: CPointer<*>?): UInt = proc(procs, 112, "NETAPI32.dll", "NetAuditWrite").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(type.toInt(), address(buf), numbytes.toInt(), address(service), address(reserved)).toUInt()

fun NetAuditWrite(type: UInt, buf: CValuesRef<*>?, numbytes: UInt, service: CValuesRef<*>?, reserved: CValuesRef<*>?): UInt = memScoped { NetAuditWrite(type, buf?.getPointer(this), numbytes, service?.getPointer(this), reserved?.getPointer(this)) }

fun NetJoinDomain(lpServer: CPointer<*>?, lpDomain: CPointer<*>?, lpMachineAccountOU: CPointer<*>?, lpAccount: CPointer<*>?, lpPassword: CPointer<*>?, fJoinOptions: UInt): UInt = proc(procs, 113, "NETAPI32.dll", "NetJoinDomain").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(lpServer), address(lpDomain), address(lpMachineAccountOU), address(lpAccount), address(lpPassword), fJoinOptions.toInt()).toUInt()

fun NetJoinDomain(lpServer: CValuesRef<*>?, lpDomain: CValuesRef<*>?, lpMachineAccountOU: CValuesRef<*>?, lpAccount: CValuesRef<*>?, lpPassword: CValuesRef<*>?, fJoinOptions: UInt): UInt = memScoped { NetJoinDomain(lpServer?.getPointer(this), lpDomain?.getPointer(this), lpMachineAccountOU?.getPointer(this), lpAccount?.getPointer(this), lpPassword?.getPointer(this), fJoinOptions) }

fun NetUnjoinDomain(lpServer: CPointer<*>?, lpAccount: CPointer<*>?, lpPassword: CPointer<*>?, fUnjoinOptions: UInt): UInt = proc(procs, 114, "NETAPI32.dll", "NetUnjoinDomain").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpServer), address(lpAccount), address(lpPassword), fUnjoinOptions.toInt()).toUInt()

fun NetUnjoinDomain(lpServer: CValuesRef<*>?, lpAccount: CValuesRef<*>?, lpPassword: CValuesRef<*>?, fUnjoinOptions: UInt): UInt = memScoped { NetUnjoinDomain(lpServer?.getPointer(this), lpAccount?.getPointer(this), lpPassword?.getPointer(this), fUnjoinOptions) }

fun NetRenameMachineInDomain(lpServer: CPointer<*>?, lpNewMachineName: CPointer<*>?, lpAccount: CPointer<*>?, lpPassword: CPointer<*>?, fRenameOptions: UInt): UInt = proc(procs, 115, "NETAPI32.dll", "NetRenameMachineInDomain").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpServer), address(lpNewMachineName), address(lpAccount), address(lpPassword), fRenameOptions.toInt()).toUInt()

fun NetRenameMachineInDomain(lpServer: CValuesRef<*>?, lpNewMachineName: CValuesRef<*>?, lpAccount: CValuesRef<*>?, lpPassword: CValuesRef<*>?, fRenameOptions: UInt): UInt = memScoped { NetRenameMachineInDomain(lpServer?.getPointer(this), lpNewMachineName?.getPointer(this), lpAccount?.getPointer(this), lpPassword?.getPointer(this), fRenameOptions) }

fun NetValidateName(lpServer: CPointer<*>?, lpName: CPointer<*>?, lpAccount: CPointer<*>?, lpPassword: CPointer<*>?, NameType: Int): UInt = proc(procs, 116, "NETAPI32.dll", "NetValidateName").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpServer), address(lpName), address(lpAccount), address(lpPassword), NameType).toUInt()

fun NetValidateName(lpServer: CValuesRef<*>?, lpName: CValuesRef<*>?, lpAccount: CValuesRef<*>?, lpPassword: CValuesRef<*>?, NameType: Int): UInt = memScoped { NetValidateName(lpServer?.getPointer(this), lpName?.getPointer(this), lpAccount?.getPointer(this), lpPassword?.getPointer(this), NameType) }

fun NetGetJoinableOUs(lpServer: CPointer<*>?, lpDomain: CPointer<*>?, lpAccount: CPointer<*>?, lpPassword: CPointer<*>?, OUCount: CPointer<*>?, OUs: CPointer<*>?): UInt = proc(procs, 117, "NETAPI32.dll", "NetGetJoinableOUs").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpServer), address(lpDomain), address(lpAccount), address(lpPassword), address(OUCount), address(OUs)).toUInt()

fun NetGetJoinableOUs(lpServer: CValuesRef<*>?, lpDomain: CValuesRef<*>?, lpAccount: CValuesRef<*>?, lpPassword: CValuesRef<*>?, OUCount: CValuesRef<*>?, OUs: CValuesRef<*>?): UInt = memScoped { NetGetJoinableOUs(lpServer?.getPointer(this), lpDomain?.getPointer(this), lpAccount?.getPointer(this), lpPassword?.getPointer(this), OUCount?.getPointer(this), OUs?.getPointer(this)) }

fun NetAddAlternateComputerName(Server: CPointer<*>?, AlternateName: CPointer<*>?, DomainAccount: CPointer<*>?, DomainAccountPassword: CPointer<*>?, Reserved: UInt): UInt = proc(procs, 118, "NETAPI32.dll", "NetAddAlternateComputerName").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(Server), address(AlternateName), address(DomainAccount), address(DomainAccountPassword), Reserved.toInt()).toUInt()

fun NetAddAlternateComputerName(Server: CValuesRef<*>?, AlternateName: CValuesRef<*>?, DomainAccount: CValuesRef<*>?, DomainAccountPassword: CValuesRef<*>?, Reserved: UInt): UInt = memScoped { NetAddAlternateComputerName(Server?.getPointer(this), AlternateName?.getPointer(this), DomainAccount?.getPointer(this), DomainAccountPassword?.getPointer(this), Reserved) }

fun NetRemoveAlternateComputerName(Server: CPointer<*>?, AlternateName: CPointer<*>?, DomainAccount: CPointer<*>?, DomainAccountPassword: CPointer<*>?, Reserved: UInt): UInt = proc(procs, 119, "NETAPI32.dll", "NetRemoveAlternateComputerName").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(Server), address(AlternateName), address(DomainAccount), address(DomainAccountPassword), Reserved.toInt()).toUInt()

fun NetRemoveAlternateComputerName(Server: CValuesRef<*>?, AlternateName: CValuesRef<*>?, DomainAccount: CValuesRef<*>?, DomainAccountPassword: CValuesRef<*>?, Reserved: UInt): UInt = memScoped { NetRemoveAlternateComputerName(Server?.getPointer(this), AlternateName?.getPointer(this), DomainAccount?.getPointer(this), DomainAccountPassword?.getPointer(this), Reserved) }

fun NetSetPrimaryComputerName(Server: CPointer<*>?, PrimaryName: CPointer<*>?, DomainAccount: CPointer<*>?, DomainAccountPassword: CPointer<*>?, Reserved: UInt): UInt = proc(procs, 120, "NETAPI32.dll", "NetSetPrimaryComputerName").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(Server), address(PrimaryName), address(DomainAccount), address(DomainAccountPassword), Reserved.toInt()).toUInt()

fun NetSetPrimaryComputerName(Server: CValuesRef<*>?, PrimaryName: CValuesRef<*>?, DomainAccount: CValuesRef<*>?, DomainAccountPassword: CValuesRef<*>?, Reserved: UInt): UInt = memScoped { NetSetPrimaryComputerName(Server?.getPointer(this), PrimaryName?.getPointer(this), DomainAccount?.getPointer(this), DomainAccountPassword?.getPointer(this), Reserved) }

fun NetEnumerateComputerNames(Server: CPointer<*>?, NameType: Int, Reserved: UInt, EntryCount: CPointer<*>?, ComputerNames: CPointer<*>?): UInt = proc(procs, 121, "NETAPI32.dll", "NetEnumerateComputerNames").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(Server), NameType, Reserved.toInt(), address(EntryCount), address(ComputerNames)).toUInt()

fun NetEnumerateComputerNames(Server: CValuesRef<*>?, NameType: Int, Reserved: UInt, EntryCount: CValuesRef<*>?, ComputerNames: CValuesRef<*>?): UInt = memScoped { NetEnumerateComputerNames(Server?.getPointer(this), NameType, Reserved, EntryCount?.getPointer(this), ComputerNames?.getPointer(this)) }

fun NetProvisionComputerAccount(lpDomain: CPointer<*>?, lpMachineName: CPointer<*>?, lpMachineAccountOU: CPointer<*>?, lpDcName: CPointer<*>?, dwOptions: UInt, pProvisionBinData: CPointer<*>?, pdwProvisionBinDataSize: CPointer<*>?, pProvisionTextData: CPointer<*>?): UInt = proc(procs, 122, "NETAPI32.dll", "NetProvisionComputerAccount").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(lpDomain), address(lpMachineName), address(lpMachineAccountOU), address(lpDcName), dwOptions.toInt(), address(pProvisionBinData), address(pdwProvisionBinDataSize), address(pProvisionTextData)).toUInt()

fun NetProvisionComputerAccount(lpDomain: CValuesRef<*>?, lpMachineName: CValuesRef<*>?, lpMachineAccountOU: CValuesRef<*>?, lpDcName: CValuesRef<*>?, dwOptions: UInt, pProvisionBinData: CValuesRef<*>?, pdwProvisionBinDataSize: CValuesRef<*>?, pProvisionTextData: CValuesRef<*>?): UInt = memScoped { NetProvisionComputerAccount(lpDomain?.getPointer(this), lpMachineName?.getPointer(this), lpMachineAccountOU?.getPointer(this), lpDcName?.getPointer(this), dwOptions, pProvisionBinData?.getPointer(this), pdwProvisionBinDataSize?.getPointer(this), pProvisionTextData?.getPointer(this)) }

fun NetRequestOfflineDomainJoin(pProvisionBinData: CPointer<*>?, cbProvisionBinDataSize: UInt, dwOptions: UInt, lpWindowsPath: CPointer<*>?): UInt = proc(procs, 123, "NETAPI32.dll", "NetRequestOfflineDomainJoin").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pProvisionBinData), cbProvisionBinDataSize.toInt(), dwOptions.toInt(), address(lpWindowsPath)).toUInt()

fun NetRequestOfflineDomainJoin(pProvisionBinData: CValuesRef<*>?, cbProvisionBinDataSize: UInt, dwOptions: UInt, lpWindowsPath: CValuesRef<*>?): UInt = memScoped { NetRequestOfflineDomainJoin(pProvisionBinData?.getPointer(this), cbProvisionBinDataSize, dwOptions, lpWindowsPath?.getPointer(this)) }

fun NetCreateProvisioningPackage(pProvisioningParams: CPointer<*>?, ppPackageBinData: CPointer<*>?, pdwPackageBinDataSize: CPointer<*>?, ppPackageTextData: CPointer<*>?): UInt = proc(procs, 124, "NETAPI32.dll", "NetCreateProvisioningPackage").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pProvisioningParams), address(ppPackageBinData), address(pdwPackageBinDataSize), address(ppPackageTextData)).toUInt()

fun NetCreateProvisioningPackage(pProvisioningParams: CValuesRef<*>?, ppPackageBinData: CValuesRef<*>?, pdwPackageBinDataSize: CValuesRef<*>?, ppPackageTextData: CValuesRef<*>?): UInt = memScoped { NetCreateProvisioningPackage(pProvisioningParams?.getPointer(this), ppPackageBinData?.getPointer(this), pdwPackageBinDataSize?.getPointer(this), ppPackageTextData?.getPointer(this)) }

fun NetRequestProvisioningPackageInstall(pPackageBinData: CPointer<*>?, dwPackageBinDataSize: UInt, dwProvisionOptions: UInt, lpWindowsPath: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 125, "NETAPI32.dll", "NetRequestProvisioningPackageInstall").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pPackageBinData), dwPackageBinDataSize.toInt(), dwProvisionOptions.toInt(), address(lpWindowsPath), address(pvReserved)).toUInt()

fun NetRequestProvisioningPackageInstall(pPackageBinData: CValuesRef<*>?, dwPackageBinDataSize: UInt, dwProvisionOptions: UInt, lpWindowsPath: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { NetRequestProvisioningPackageInstall(pPackageBinData?.getPointer(this), dwPackageBinDataSize, dwProvisionOptions, lpWindowsPath?.getPointer(this), pvReserved?.getPointer(this)) }

fun NetGetAadJoinInformation(pcszTenantId: CPointer<*>?, ppJoinInfo: CPointer<*>?): Int = proc(procs, 126, "NETAPI32.dll", "NetGetAadJoinInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcszTenantId), address(ppJoinInfo))

fun NetGetAadJoinInformation(pcszTenantId: CValuesRef<*>?, ppJoinInfo: CValuesRef<*>?): Int = memScoped { NetGetAadJoinInformation(pcszTenantId?.getPointer(this), ppJoinInfo?.getPointer(this)) }

fun NetFreeAadJoinInformation(pJoinInfo: CPointer<*>?): Unit = proc(procs, 127, "NETAPI32.dll", "NetFreeAadJoinInformation").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pJoinInfo))

fun NetFreeAadJoinInformation(pJoinInfo: CValuesRef<*>?): Unit = memScoped { NetFreeAadJoinInformation(pJoinInfo?.getPointer(this)) }

fun NetGetJoinInformation(lpServer: CPointer<*>?, lpNameBuffer: CPointer<*>?, BufferType: CPointer<*>?): UInt = proc(procs, 128, "NETAPI32.dll", "NetGetJoinInformation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpServer), address(lpNameBuffer), address(BufferType)).toUInt()

fun NetGetJoinInformation(lpServer: CValuesRef<*>?, lpNameBuffer: CValuesRef<*>?, BufferType: CValuesRef<*>?): UInt = memScoped { NetGetJoinInformation(lpServer?.getPointer(this), lpNameBuffer?.getPointer(this), BufferType?.getPointer(this)) }

fun GetNetScheduleAccountInformation(pwszServerName: CPointer<*>?, ccAccount: UInt, wszAccount: CPointer<*>?): Int = proc(procs, 129, "mstask.dll", "GetNetScheduleAccountInformation").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pwszServerName), ccAccount.toInt(), address(wszAccount))

fun GetNetScheduleAccountInformation(pwszServerName: CValuesRef<*>?, ccAccount: UInt, wszAccount: CValuesRef<*>?): Int = memScoped { GetNetScheduleAccountInformation(pwszServerName?.getPointer(this), ccAccount, wszAccount?.getPointer(this)) }

fun SetNetScheduleAccountInformation(pwszServerName: CPointer<*>?, pwszAccount: CPointer<*>?, pwszPassword: CPointer<*>?): Int = proc(procs, 130, "mstask.dll", "SetNetScheduleAccountInformation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwszServerName), address(pwszAccount), address(pwszPassword))

fun SetNetScheduleAccountInformation(pwszServerName: CValuesRef<*>?, pwszAccount: CValuesRef<*>?, pwszPassword: CValuesRef<*>?): Int = memScoped { SetNetScheduleAccountInformation(pwszServerName?.getPointer(this), pwszAccount?.getPointer(this), pwszPassword?.getPointer(this)) }

fun NetScheduleJobAdd(Servername: CPointer<*>?, Buffer: CPointer<*>?, JobId: CPointer<*>?): UInt = proc(procs, 131, "NETAPI32.dll", "NetScheduleJobAdd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Servername), address(Buffer), address(JobId)).toUInt()

fun NetScheduleJobAdd(Servername: CValuesRef<*>?, Buffer: CValuesRef<*>?, JobId: CValuesRef<*>?): UInt = memScoped { NetScheduleJobAdd(Servername?.getPointer(this), Buffer?.getPointer(this), JobId?.getPointer(this)) }

fun NetScheduleJobDel(Servername: CPointer<*>?, MinJobId: UInt, MaxJobId: UInt): UInt = proc(procs, 132, "NETAPI32.dll", "NetScheduleJobDel").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(Servername), MinJobId.toInt(), MaxJobId.toInt()).toUInt()

fun NetScheduleJobDel(Servername: CValuesRef<*>?, MinJobId: UInt, MaxJobId: UInt): UInt = memScoped { NetScheduleJobDel(Servername?.getPointer(this), MinJobId, MaxJobId) }

fun NetScheduleJobEnum(Servername: CPointer<*>?, PointerToBuffer: CPointer<*>?, PrefferedMaximumLength: UInt, EntriesRead: CPointer<*>?, TotalEntries: CPointer<*>?, ResumeHandle: CPointer<*>?): UInt = proc(procs, 133, "NETAPI32.dll", "NetScheduleJobEnum").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(Servername), address(PointerToBuffer), PrefferedMaximumLength.toInt(), address(EntriesRead), address(TotalEntries), address(ResumeHandle)).toUInt()

fun NetScheduleJobEnum(Servername: CValuesRef<*>?, PointerToBuffer: CValuesRef<*>?, PrefferedMaximumLength: UInt, EntriesRead: CValuesRef<*>?, TotalEntries: CValuesRef<*>?, ResumeHandle: CValuesRef<*>?): UInt = memScoped { NetScheduleJobEnum(Servername?.getPointer(this), PointerToBuffer?.getPointer(this), PrefferedMaximumLength, EntriesRead?.getPointer(this), TotalEntries?.getPointer(this), ResumeHandle?.getPointer(this)) }

fun NetScheduleJobGetInfo(Servername: CPointer<*>?, JobId: UInt, PointerToBuffer: CPointer<*>?): UInt = proc(procs, 134, "NETAPI32.dll", "NetScheduleJobGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Servername), JobId.toInt(), address(PointerToBuffer)).toUInt()

fun NetScheduleJobGetInfo(Servername: CValuesRef<*>?, JobId: UInt, PointerToBuffer: CValuesRef<*>?): UInt = memScoped { NetScheduleJobGetInfo(Servername?.getPointer(this), JobId, PointerToBuffer?.getPointer(this)) }

fun TraceRegisterExA(lpszCallerName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 135, "rtutils.dll", "TraceRegisterExA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpszCallerName), dwFlags.toInt()).toUInt()

fun TraceRegisterExA(lpszCallerName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { TraceRegisterExA(lpszCallerName?.getPointer(this), dwFlags) }

fun TraceDeregisterA(dwTraceID: UInt): UInt = proc(procs, 136, "rtutils.dll", "TraceDeregisterA").toCPointer<CFunction<(Int) -> Int>>()!!(dwTraceID.toInt()).toUInt()

fun TraceDeregisterExA(dwTraceID: UInt, dwFlags: UInt): UInt = proc(procs, 137, "rtutils.dll", "TraceDeregisterExA").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt()).toUInt()

fun TraceGetConsoleA(dwTraceID: UInt, lphConsole: CPointer<*>?): UInt = proc(procs, 138, "rtutils.dll", "TraceGetConsoleA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwTraceID.toInt(), address(lphConsole)).toUInt()

fun TraceGetConsoleA(dwTraceID: UInt, lphConsole: CValuesRef<*>?): UInt = memScoped { TraceGetConsoleA(dwTraceID, lphConsole?.getPointer(this)) }

fun TracePrintfA(dwTraceID: UInt, lpszFormat: CPointer<*>?): UInt = proc(procs, 139, "rtutils.dll", "TracePrintfA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwTraceID.toInt(), address(lpszFormat)).toUInt()

fun TracePrintfA(dwTraceID: UInt, lpszFormat: CValuesRef<*>?): UInt = memScoped { TracePrintfA(dwTraceID, lpszFormat?.getPointer(this)) }

fun TracePrintfExA(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CPointer<*>?): UInt = proc(procs, 140, "rtutils.dll", "TracePrintfExA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpszFormat)).toUInt()

fun TracePrintfExA(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CValuesRef<*>?): UInt = memScoped { TracePrintfExA(dwTraceID, dwFlags, lpszFormat?.getPointer(this)) }

fun TraceVprintfExA(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CPointer<*>?, arglist: CPointer<*>?): UInt = proc(procs, 141, "rtutils.dll", "TraceVprintfExA").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpszFormat), address(arglist)).toUInt()

fun TraceVprintfExA(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CValuesRef<*>?, arglist: CValuesRef<*>?): UInt = memScoped { TraceVprintfExA(dwTraceID, dwFlags, lpszFormat?.getPointer(this), arglist?.getPointer(this)) }

fun TracePutsExA(dwTraceID: UInt, dwFlags: UInt, lpszString: CPointer<*>?): UInt = proc(procs, 142, "rtutils.dll", "TracePutsExA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpszString)).toUInt()

fun TracePutsExA(dwTraceID: UInt, dwFlags: UInt, lpszString: CValuesRef<*>?): UInt = memScoped { TracePutsExA(dwTraceID, dwFlags, lpszString?.getPointer(this)) }

fun TraceDumpExA(dwTraceID: UInt, dwFlags: UInt, lpbBytes: CPointer<*>?, dwByteCount: UInt, dwGroupSize: UInt, bAddressPrefix: Int, lpszPrefix: CPointer<*>?): UInt = proc(procs, 143, "rtutils.dll", "TraceDumpExA").toCPointer<CFunction<(Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpbBytes), dwByteCount.toInt(), dwGroupSize.toInt(), bAddressPrefix, address(lpszPrefix)).toUInt()

fun TraceDumpExA(dwTraceID: UInt, dwFlags: UInt, lpbBytes: CValuesRef<*>?, dwByteCount: UInt, dwGroupSize: UInt, bAddressPrefix: Int, lpszPrefix: CValuesRef<*>?): UInt = memScoped { TraceDumpExA(dwTraceID, dwFlags, lpbBytes?.getPointer(this), dwByteCount, dwGroupSize, bAddressPrefix, lpszPrefix?.getPointer(this)) }

fun TraceRegisterExW(lpszCallerName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 144, "rtutils.dll", "TraceRegisterExW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpszCallerName), dwFlags.toInt()).toUInt()

fun TraceRegisterExW(lpszCallerName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { TraceRegisterExW(lpszCallerName?.getPointer(this), dwFlags) }

fun TraceDeregisterW(dwTraceID: UInt): UInt = proc(procs, 145, "rtutils.dll", "TraceDeregisterW").toCPointer<CFunction<(Int) -> Int>>()!!(dwTraceID.toInt()).toUInt()

fun TraceDeregisterExW(dwTraceID: UInt, dwFlags: UInt): UInt = proc(procs, 146, "rtutils.dll", "TraceDeregisterExW").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt()).toUInt()

fun TraceGetConsoleW(dwTraceID: UInt, lphConsole: CPointer<*>?): UInt = proc(procs, 147, "rtutils.dll", "TraceGetConsoleW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwTraceID.toInt(), address(lphConsole)).toUInt()

fun TraceGetConsoleW(dwTraceID: UInt, lphConsole: CValuesRef<*>?): UInt = memScoped { TraceGetConsoleW(dwTraceID, lphConsole?.getPointer(this)) }

fun TracePrintfW(dwTraceID: UInt, lpszFormat: CPointer<*>?): UInt = proc(procs, 148, "rtutils.dll", "TracePrintfW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwTraceID.toInt(), address(lpszFormat)).toUInt()

fun TracePrintfW(dwTraceID: UInt, lpszFormat: CValuesRef<*>?): UInt = memScoped { TracePrintfW(dwTraceID, lpszFormat?.getPointer(this)) }

fun TracePrintfExW(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CPointer<*>?): UInt = proc(procs, 149, "rtutils.dll", "TracePrintfExW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpszFormat)).toUInt()

fun TracePrintfExW(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CValuesRef<*>?): UInt = memScoped { TracePrintfExW(dwTraceID, dwFlags, lpszFormat?.getPointer(this)) }

fun TraceVprintfExW(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CPointer<*>?, arglist: CPointer<*>?): UInt = proc(procs, 150, "rtutils.dll", "TraceVprintfExW").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpszFormat), address(arglist)).toUInt()

fun TraceVprintfExW(dwTraceID: UInt, dwFlags: UInt, lpszFormat: CValuesRef<*>?, arglist: CValuesRef<*>?): UInt = memScoped { TraceVprintfExW(dwTraceID, dwFlags, lpszFormat?.getPointer(this), arglist?.getPointer(this)) }

fun TracePutsExW(dwTraceID: UInt, dwFlags: UInt, lpszString: CPointer<*>?): UInt = proc(procs, 151, "rtutils.dll", "TracePutsExW").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpszString)).toUInt()

fun TracePutsExW(dwTraceID: UInt, dwFlags: UInt, lpszString: CValuesRef<*>?): UInt = memScoped { TracePutsExW(dwTraceID, dwFlags, lpszString?.getPointer(this)) }

fun TraceDumpExW(dwTraceID: UInt, dwFlags: UInt, lpbBytes: CPointer<*>?, dwByteCount: UInt, dwGroupSize: UInt, bAddressPrefix: Int, lpszPrefix: CPointer<*>?): UInt = proc(procs, 152, "rtutils.dll", "TraceDumpExW").toCPointer<CFunction<(Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(dwTraceID.toInt(), dwFlags.toInt(), address(lpbBytes), dwByteCount.toInt(), dwGroupSize.toInt(), bAddressPrefix, address(lpszPrefix)).toUInt()

fun TraceDumpExW(dwTraceID: UInt, dwFlags: UInt, lpbBytes: CValuesRef<*>?, dwByteCount: UInt, dwGroupSize: UInt, bAddressPrefix: Int, lpszPrefix: CValuesRef<*>?): UInt = memScoped { TraceDumpExW(dwTraceID, dwFlags, lpbBytes?.getPointer(this), dwByteCount, dwGroupSize, bAddressPrefix, lpszPrefix?.getPointer(this)) }

fun LogErrorA(dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CPointer<*>?, dwErrorCode: UInt): Unit = proc(procs, 153, "rtutils.dll", "LogErrorA").toCPointer<CFunction<(Int, Int, Long, Int) -> Unit>>()!!(dwMessageId.toInt(), cNumberOfSubStrings.toInt(), address(plpwsSubStrings), dwErrorCode.toInt())

fun LogErrorA(dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CValuesRef<*>?, dwErrorCode: UInt): Unit = memScoped { LogErrorA(dwMessageId, cNumberOfSubStrings, plpwsSubStrings?.getPointer(this), dwErrorCode) }

fun LogEventA(wEventType: UInt, dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CPointer<*>?): Unit = proc(procs, 154, "rtutils.dll", "LogEventA").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(wEventType.toInt(), dwMessageId.toInt(), cNumberOfSubStrings.toInt(), address(plpwsSubStrings))

fun LogEventA(wEventType: UInt, dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CValuesRef<*>?): Unit = memScoped { LogEventA(wEventType, dwMessageId, cNumberOfSubStrings, plpwsSubStrings?.getPointer(this)) }

fun LogErrorW(dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CPointer<*>?, dwErrorCode: UInt): Unit = proc(procs, 155, "rtutils.dll", "LogErrorW").toCPointer<CFunction<(Int, Int, Long, Int) -> Unit>>()!!(dwMessageId.toInt(), cNumberOfSubStrings.toInt(), address(plpwsSubStrings), dwErrorCode.toInt())

fun LogErrorW(dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CValuesRef<*>?, dwErrorCode: UInt): Unit = memScoped { LogErrorW(dwMessageId, cNumberOfSubStrings, plpwsSubStrings?.getPointer(this), dwErrorCode) }

fun LogEventW(wEventType: UInt, dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CPointer<*>?): Unit = proc(procs, 156, "rtutils.dll", "LogEventW").toCPointer<CFunction<(Int, Int, Int, Long) -> Unit>>()!!(wEventType.toInt(), dwMessageId.toInt(), cNumberOfSubStrings.toInt(), address(plpwsSubStrings))

fun LogEventW(wEventType: UInt, dwMessageId: UInt, cNumberOfSubStrings: UInt, plpwsSubStrings: CValuesRef<*>?): Unit = memScoped { LogEventW(wEventType, dwMessageId, cNumberOfSubStrings, plpwsSubStrings?.getPointer(this)) }

fun RouterLogRegisterA(lpszSource: CPointer<*>?): COpaquePointer? = proc(procs, 157, "rtutils.dll", "RouterLogRegisterA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpszSource)).toCPointer<COpaque>()

fun RouterLogRegisterA(lpszSource: CValuesRef<*>?): COpaquePointer? = memScoped { RouterLogRegisterA(lpszSource?.getPointer(this)) }

fun RouterLogDeregisterA(hLogHandle: CPointer<*>?): Unit = proc(procs, 158, "rtutils.dll", "RouterLogDeregisterA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hLogHandle))

fun RouterLogDeregisterA(hLogHandle: CValuesRef<*>?): Unit = memScoped { RouterLogDeregisterA(hLogHandle?.getPointer(this)) }

fun RouterLogEventA(hLogHandle: CPointer<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CPointer<*>?, dwErrorCode: UInt): Unit = proc(procs, 159, "rtutils.dll", "RouterLogEventA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwMessageId.toInt(), dwSubStringCount.toInt(), address(plpszSubStringArray), dwErrorCode.toInt())

fun RouterLogEventA(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CValuesRef<*>?, dwErrorCode: UInt): Unit = memScoped { RouterLogEventA(hLogHandle?.getPointer(this), dwEventType, dwMessageId, dwSubStringCount, plpszSubStringArray?.getPointer(this), dwErrorCode) }

fun RouterLogEventDataA(hLogHandle: CPointer<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CPointer<*>?, dwDataBytes: UInt, lpDataBytes: CPointer<*>?): Unit = proc(procs, 160, "rtutils.dll", "RouterLogEventDataA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwMessageId.toInt(), dwSubStringCount.toInt(), address(plpszSubStringArray), dwDataBytes.toInt(), address(lpDataBytes))

fun RouterLogEventDataA(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CValuesRef<*>?, dwDataBytes: UInt, lpDataBytes: CValuesRef<*>?): Unit = memScoped { RouterLogEventDataA(hLogHandle?.getPointer(this), dwEventType, dwMessageId, dwSubStringCount, plpszSubStringArray?.getPointer(this), dwDataBytes, lpDataBytes?.getPointer(this)) }

fun RouterLogEventStringA(hLogHandle: CPointer<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CPointer<*>?, dwErrorCode: UInt, dwErrorIndex: UInt): Unit = proc(procs, 161, "rtutils.dll", "RouterLogEventStringA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwMessageId.toInt(), dwSubStringCount.toInt(), address(plpszSubStringArray), dwErrorCode.toInt(), dwErrorIndex.toInt())

fun RouterLogEventStringA(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CValuesRef<*>?, dwErrorCode: UInt, dwErrorIndex: UInt): Unit = memScoped { RouterLogEventStringA(hLogHandle?.getPointer(this), dwEventType, dwMessageId, dwSubStringCount, plpszSubStringArray?.getPointer(this), dwErrorCode, dwErrorIndex) }

fun RouterLogEventExA(hLogHandle: CPointer<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CPointer<*>?): Unit = proc(procs, 162, "rtutils.dll", "RouterLogEventExA").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwErrorCode.toInt(), dwMessageId.toInt(), address(ptszFormat))

fun RouterLogEventExA(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CValuesRef<*>?): Unit = memScoped { RouterLogEventExA(hLogHandle?.getPointer(this), dwEventType, dwErrorCode, dwMessageId, ptszFormat?.getPointer(this)) }

fun RouterLogEventValistExA(hLogHandle: CPointer<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CPointer<*>?, arglist: CPointer<*>?): Unit = proc(procs, 163, "rtutils.dll", "RouterLogEventValistExA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwErrorCode.toInt(), dwMessageId.toInt(), address(ptszFormat), address(arglist))

fun RouterLogEventValistExA(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CValuesRef<*>?, arglist: CValuesRef<*>?): Unit = memScoped { RouterLogEventValistExA(hLogHandle?.getPointer(this), dwEventType, dwErrorCode, dwMessageId, ptszFormat?.getPointer(this), arglist?.getPointer(this)) }

fun RouterGetErrorStringA(dwErrorCode: UInt, lplpszErrorString: CPointer<*>?): UInt = proc(procs, 164, "rtutils.dll", "RouterGetErrorStringA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwErrorCode.toInt(), address(lplpszErrorString)).toUInt()

fun RouterGetErrorStringA(dwErrorCode: UInt, lplpszErrorString: CValuesRef<*>?): UInt = memScoped { RouterGetErrorStringA(dwErrorCode, lplpszErrorString?.getPointer(this)) }

fun RouterLogRegisterW(lpszSource: CPointer<*>?): COpaquePointer? = proc(procs, 165, "rtutils.dll", "RouterLogRegisterW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpszSource)).toCPointer<COpaque>()

fun RouterLogRegisterW(lpszSource: CValuesRef<*>?): COpaquePointer? = memScoped { RouterLogRegisterW(lpszSource?.getPointer(this)) }

fun RouterLogDeregisterW(hLogHandle: CPointer<*>?): Unit = proc(procs, 166, "rtutils.dll", "RouterLogDeregisterW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hLogHandle))

fun RouterLogDeregisterW(hLogHandle: CValuesRef<*>?): Unit = memScoped { RouterLogDeregisterW(hLogHandle?.getPointer(this)) }

fun RouterLogEventW(hLogHandle: CPointer<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CPointer<*>?, dwErrorCode: UInt): Unit = proc(procs, 167, "rtutils.dll", "RouterLogEventW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwMessageId.toInt(), dwSubStringCount.toInt(), address(plpszSubStringArray), dwErrorCode.toInt())

fun RouterLogEventW(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CValuesRef<*>?, dwErrorCode: UInt): Unit = memScoped { RouterLogEventW(hLogHandle?.getPointer(this), dwEventType, dwMessageId, dwSubStringCount, plpszSubStringArray?.getPointer(this), dwErrorCode) }

fun RouterLogEventDataW(hLogHandle: CPointer<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CPointer<*>?, dwDataBytes: UInt, lpDataBytes: CPointer<*>?): Unit = proc(procs, 168, "rtutils.dll", "RouterLogEventDataW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwMessageId.toInt(), dwSubStringCount.toInt(), address(plpszSubStringArray), dwDataBytes.toInt(), address(lpDataBytes))

fun RouterLogEventDataW(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CValuesRef<*>?, dwDataBytes: UInt, lpDataBytes: CValuesRef<*>?): Unit = memScoped { RouterLogEventDataW(hLogHandle?.getPointer(this), dwEventType, dwMessageId, dwSubStringCount, plpszSubStringArray?.getPointer(this), dwDataBytes, lpDataBytes?.getPointer(this)) }

fun RouterLogEventStringW(hLogHandle: CPointer<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CPointer<*>?, dwErrorCode: UInt, dwErrorIndex: UInt): Unit = proc(procs, 169, "rtutils.dll", "RouterLogEventStringW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwMessageId.toInt(), dwSubStringCount.toInt(), address(plpszSubStringArray), dwErrorCode.toInt(), dwErrorIndex.toInt())

fun RouterLogEventStringW(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwMessageId: UInt, dwSubStringCount: UInt, plpszSubStringArray: CValuesRef<*>?, dwErrorCode: UInt, dwErrorIndex: UInt): Unit = memScoped { RouterLogEventStringW(hLogHandle?.getPointer(this), dwEventType, dwMessageId, dwSubStringCount, plpszSubStringArray?.getPointer(this), dwErrorCode, dwErrorIndex) }

fun RouterLogEventExW(hLogHandle: CPointer<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CPointer<*>?): Unit = proc(procs, 170, "rtutils.dll", "RouterLogEventExW").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwErrorCode.toInt(), dwMessageId.toInt(), address(ptszFormat))

fun RouterLogEventExW(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CValuesRef<*>?): Unit = memScoped { RouterLogEventExW(hLogHandle?.getPointer(this), dwEventType, dwErrorCode, dwMessageId, ptszFormat?.getPointer(this)) }

fun RouterLogEventValistExW(hLogHandle: CPointer<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CPointer<*>?, arglist: CPointer<*>?): Unit = proc(procs, 171, "rtutils.dll", "RouterLogEventValistExW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Unit>>()!!(address(hLogHandle), dwEventType.toInt(), dwErrorCode.toInt(), dwMessageId.toInt(), address(ptszFormat), address(arglist))

fun RouterLogEventValistExW(hLogHandle: CValuesRef<*>?, dwEventType: UInt, dwErrorCode: UInt, dwMessageId: UInt, ptszFormat: CValuesRef<*>?, arglist: CValuesRef<*>?): Unit = memScoped { RouterLogEventValistExW(hLogHandle?.getPointer(this), dwEventType, dwErrorCode, dwMessageId, ptszFormat?.getPointer(this), arglist?.getPointer(this)) }

fun RouterGetErrorStringW(dwErrorCode: UInt, lplpwszErrorString: CPointer<*>?): UInt = proc(procs, 172, "rtutils.dll", "RouterGetErrorStringW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwErrorCode.toInt(), address(lplpwszErrorString)).toUInt()

fun RouterGetErrorStringW(dwErrorCode: UInt, lplpwszErrorString: CValuesRef<*>?): UInt = memScoped { RouterGetErrorStringW(dwErrorCode, lplpwszErrorString?.getPointer(this)) }

fun RouterAssert(pszFailedAssertion: CPointer<*>?, pszFileName: CPointer<*>?, dwLineNumber: UInt, pszMessage: CPointer<*>?): Unit = proc(procs, 173, "rtutils.dll", "RouterAssert").toCPointer<CFunction<(Long, Long, Int, Long) -> Unit>>()!!(address(pszFailedAssertion), address(pszFileName), dwLineNumber.toInt(), address(pszMessage))

fun RouterAssert(pszFailedAssertion: CValuesRef<*>?, pszFileName: CValuesRef<*>?, dwLineNumber: UInt, pszMessage: CValuesRef<*>?): Unit = memScoped { RouterAssert(pszFailedAssertion?.getPointer(this), pszFileName?.getPointer(this), dwLineNumber, pszMessage?.getPointer(this)) }

fun MprSetupProtocolEnum(dwTransportId: UInt, lplpBuffer: CPointer<*>?, lpdwEntriesRead: CPointer<*>?): UInt = proc(procs, 174, "rtutils.dll", "MprSetupProtocolEnum").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwTransportId.toInt(), address(lplpBuffer), address(lpdwEntriesRead)).toUInt()

fun MprSetupProtocolEnum(dwTransportId: UInt, lplpBuffer: CValuesRef<*>?, lpdwEntriesRead: CValuesRef<*>?): UInt = memScoped { MprSetupProtocolEnum(dwTransportId, lplpBuffer?.getPointer(this), lpdwEntriesRead?.getPointer(this)) }

fun MprSetupProtocolFree(lpBuffer: CPointer<*>?): UInt = proc(procs, 175, "rtutils.dll", "MprSetupProtocolFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpBuffer)).toUInt()

fun MprSetupProtocolFree(lpBuffer: CValuesRef<*>?): UInt = memScoped { MprSetupProtocolFree(lpBuffer?.getPointer(this)) }

typealias BIND_FLAGS1 = Int

const val NCN_ADD: Int = 1

const val NCN_REMOVE: Int = 2

const val NCN_UPDATE: Int = 4

const val NCN_ENABLE: Int = 16

const val NCN_DISABLE: Int = 32

const val NCN_BINDING_PATH: Int = 256

const val NCN_PROPERTYCHANGE: Int = 512

const val NCN_NET: Int = 65536

const val NCN_NETTRANS: Int = 131072

const val NCN_NETCLIENT: Int = 262144

const val NCN_NETSERVICE: Int = 524288

class BLOCK_NTLM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var BlockNTLM: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias COMPONENT_CHARACTERISTICS = Int

const val NCF_VIRTUAL: Int = 1

const val NCF_SOFTWARE_ENUMERATED: Int = 2

const val NCF_PHYSICAL: Int = 4

const val NCF_HIDDEN: Int = 8

const val NCF_NO_SERVICE: Int = 16

const val NCF_NOT_USER_REMOVABLE: Int = 32

const val NCF_MULTIPORT_INSTANCED_ADAPTER: Int = 64

const val NCF_HAS_UI: Int = 128

const val NCF_SINGLE_INSTANCE: Int = 256

const val NCF_FILTER: Int = 1024

const val NCF_DONTEXPOSELOWER: Int = 4096

const val NCF_HIDE_BINDING: Int = 8192

const val NCF_NDIS_PROTOCOL: Int = 16384

const val NCF_FIXED_BINDING: Int = 131072

const val NCF_LW_FILTER: Int = 262144

class CONFIG_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cfgi0_key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cfgi0_data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DEFAULT_PAGES = Int

const val DPP_ADVANCED: Int = 1

class DSREG_JOIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var joinType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pJoinCertificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszDeviceId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszIdpDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszTenantId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszJoinUserEmail: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pszTenantDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pszMdmEnrollmentUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pszMdmTermsOfUseUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszMdmComplianceUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszUserSettingSyncUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pUserInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

typealias DSREG_JOIN_TYPE = Int

const val DSREG_UNKNOWN_JOIN: Int = 0

const val DSREG_DEVICE_JOIN: Int = 1

const val DSREG_WORKPLACE_JOIN: Int = 2

class DSREG_USER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszUserEmail: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszUserKeyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszUserKeyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias ENUM_BINDING_PATHS_FLAGS = Int

const val EBP_ABOVE: Int = 1

const val EBP_BELOW: Int = 2

class ERRLOG_OTHER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var alrter_errcode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alrter_offset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ERROR_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var el_len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var el_reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var el_time: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var el_error: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var el_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var el_text: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var el_data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var el_data_size: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var el_nstrings: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class FLAT_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var MaximumLength: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Length: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    val Buffer: CPointer<ByteVar> get() = arrayMemberAt(4L)
}

typealias FORCE_LEVEL_FLAGS = UInt

const val USE_NOFORCE: UInt = 0x0u

const val USE_FORCE: UInt = 0x1u

const val USE_LOTS_OF_FORCE: UInt = 0x2u

class GROUP_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var grpi0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class GROUP_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var grpi1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var grpi1_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class GROUP_INFO_1002(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var grpi1002_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class GROUP_INFO_1005(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var grpi1005_attributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class GROUP_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var grpi2_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var grpi2_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grpi2_group_id: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var grpi2_attributes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class GROUP_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var grpi3_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var grpi3_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grpi3_group_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var grpi3_attributes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class GROUP_USERS_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var grui0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class GROUP_USERS_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var grui1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var grui1_attributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class HARDWARE_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    val Address: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class HLOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var time: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var last_flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var offset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rec_offset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

private fun abiIEnumNetCfgBindingInterface_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetCfgBindingInterface_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetCfgBindingInterface_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetCfgBindingInterface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetCfgBindingInterface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetCfgBindingInterface_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetCfgBindingInterface_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetCfgBindingInterface_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetCfgBindingInterface_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae90u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface IEnumNetCfgBindingInterfaceImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae90u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae90u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgBindingInterfaceImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetCfgBindingInterfaceImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgBindingInterfaceImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgBindingInterfaceImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetCfgBindingPath_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetCfgBindingPath_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetCfgBindingPath_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetCfgBindingPath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetCfgBindingPath(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetCfgBindingPath_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetCfgBindingPath_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetCfgBindingPath_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetCfgBindingPath_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae91u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface IEnumNetCfgBindingPathImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae91u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae91u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgBindingPathImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetCfgBindingPathImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgBindingPathImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgBindingPathImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumNetCfgComponent_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumNetCfgComponent_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumNetCfgComponent_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumNetCfgComponent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumNetCfgComponent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumNetCfgComponent_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumNetCfgComponent_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumNetCfgComponent_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumNetCfgComponent_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae92u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface IEnumNetCfgComponentImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae92u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae92u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgComponentImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumNetCfgComponentImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgComponentImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumNetCfgComponentImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiINetCfg_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfg_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfg_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfg_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfg_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetCfg_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetCfg_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class INetCfg(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pvReserved: CPointer<*>?): Int = checkHresult(abiINetCfg_3(ptr, pvReserved))
    fun Initialize(pvReserved: CValuesRef<*>?): Int = memScoped { Initialize(pvReserved?.getPointer(this)) }
    fun Uninitialize(): Int = checkHresult(abiINetCfg_4(ptr))
    fun Apply(): Int = checkHresult(abiINetCfg_5(ptr))
    fun Cancel(): Int = checkHresult(abiINetCfg_6(ptr))
    fun EnumComponents(pguidClass: CPointer<*>?, ppenumComponent: CPointer<*>?): Int = checkHresult(abiINetCfg_7(ptr, pguidClass, ppenumComponent))
    fun EnumComponents(pguidClass: CValuesRef<*>?, ppenumComponent: CValuesRef<*>?): Int = memScoped { EnumComponents(pguidClass?.getPointer(this), ppenumComponent?.getPointer(this)) }
    fun FindComponent(pszwInfId: CPointer<*>?, pComponent: CPointer<*>?): Int = checkHresult(abiINetCfg_8(ptr, pszwInfId, pComponent))
    fun FindComponent(pszwInfId: CValuesRef<*>?, pComponent: CValuesRef<*>?): Int = memScoped { FindComponent(pszwInfId?.getPointer(this), pComponent?.getPointer(this)) }
    fun QueryNetCfgClass(pguidClass: CPointer<*>?, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiINetCfg_9(ptr, pguidClass, riid, ppvObject))
    fun QueryNetCfgClass(pguidClass: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { QueryNetCfgClass(pguidClass?.getPointer(this), riid?.getPointer(this), ppvObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae93u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgImpl {
    fun Initialize(pvReserved: COpaquePointer?): Int
    fun Uninitialize(): Int
    fun Apply(): Int
    fun Cancel(): Int
    fun EnumComponents(pguidClass: COpaquePointer?, ppenumComponent: COpaquePointer?): Int
    fun FindComponent(pszwInfId: COpaquePointer?, pComponent: COpaquePointer?): Int
    fun QueryNetCfgClass(pguidClass: COpaquePointer?, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae93u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae93u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).Uninitialize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).Apply() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).EnumComponents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).FindComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgImpl).QueryNetCfgClass(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetCfgBindingInterface_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingInterface_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingInterface_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetCfgBindingInterface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(ppszwInterfaceName: CPointer<*>?): Int = checkHresult(abiINetCfgBindingInterface_3(ptr, ppszwInterfaceName))
    fun GetName(ppszwInterfaceName: CValuesRef<*>?): Int = memScoped { GetName(ppszwInterfaceName?.getPointer(this)) }
    fun GetUpperComponent(ppnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgBindingInterface_4(ptr, ppnccItem))
    fun GetUpperComponent(ppnccItem: CValuesRef<*>?): Int = memScoped { GetUpperComponent(ppnccItem?.getPointer(this)) }
    fun GetLowerComponent(ppnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgBindingInterface_5(ptr, ppnccItem))
    fun GetLowerComponent(ppnccItem: CValuesRef<*>?): Int = memScoped { GetLowerComponent(ppnccItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae94u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgBindingInterfaceImpl {
    fun GetName(ppszwInterfaceName: COpaquePointer?): Int
    fun GetUpperComponent(ppnccItem: COpaquePointer?): Int
    fun GetLowerComponent(ppnccItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae94u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae94u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingInterfaceImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingInterfaceImpl).GetUpperComponent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingInterfaceImpl).GetLowerComponent(a0) } },
            ))
        }
    }
}

private fun abiINetCfgBindingPath_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingPath_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingPath_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfgBindingPath_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINetCfgBindingPath_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingPath_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingPath_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgBindingPath_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetCfgBindingPath(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsSamePathAs(pPath: CPointer<*>?): Int = checkHresult(abiINetCfgBindingPath_3(ptr, pPath))
    fun IsSamePathAs(pPath: CValuesRef<*>?): Int = memScoped { IsSamePathAs(pPath?.getPointer(this)) }
    fun IsSubPathOf(pPath: CPointer<*>?): Int = checkHresult(abiINetCfgBindingPath_4(ptr, pPath))
    fun IsSubPathOf(pPath: CValuesRef<*>?): Int = memScoped { IsSubPathOf(pPath?.getPointer(this)) }
    fun IsEnabled(): Int = checkHresult(abiINetCfgBindingPath_5(ptr))
    fun Enable(fEnable: Int): Int = checkHresult(abiINetCfgBindingPath_6(ptr, fEnable))
    fun GetPathToken(ppszwPathToken: CPointer<*>?): Int = checkHresult(abiINetCfgBindingPath_7(ptr, ppszwPathToken))
    fun GetPathToken(ppszwPathToken: CValuesRef<*>?): Int = memScoped { GetPathToken(ppszwPathToken?.getPointer(this)) }
    fun GetOwner(ppComponent: CPointer<*>?): Int = checkHresult(abiINetCfgBindingPath_8(ptr, ppComponent))
    fun GetOwner(ppComponent: CValuesRef<*>?): Int = memScoped { GetOwner(ppComponent?.getPointer(this)) }
    fun GetDepth(pcInterfaces: CPointer<*>?): Int = checkHresult(abiINetCfgBindingPath_9(ptr, pcInterfaces))
    fun GetDepth(pcInterfaces: CValuesRef<*>?): Int = memScoped { GetDepth(pcInterfaces?.getPointer(this)) }
    fun EnumBindingInterfaces(ppenumInterface: CPointer<*>?): Int = checkHresult(abiINetCfgBindingPath_10(ptr, ppenumInterface))
    fun EnumBindingInterfaces(ppenumInterface: CValuesRef<*>?): Int = memScoped { EnumBindingInterfaces(ppenumInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae96u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgBindingPathImpl {
    fun IsSamePathAs(pPath: COpaquePointer?): Int
    fun IsSubPathOf(pPath: COpaquePointer?): Int
    fun IsEnabled(): Int
    fun Enable(fEnable: Int): Int
    fun GetPathToken(ppszwPathToken: COpaquePointer?): Int
    fun GetOwner(ppComponent: COpaquePointer?): Int
    fun GetDepth(pcInterfaces: COpaquePointer?): Int
    fun EnumBindingInterfaces(ppenumInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae96u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae96u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).IsSamePathAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).IsSubPathOf(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).IsEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as INetCfgBindingPathImpl).Enable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).GetPathToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).GetDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgBindingPathImpl).EnumBindingInterfaces(a0) } },
            ))
        }
    }
}

private fun abiINetCfgClass_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetCfgClass_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetCfgClass(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindComponent(pszwInfId: CPointer<*>?, ppnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgClass_3(ptr, pszwInfId, ppnccItem))
    fun FindComponent(pszwInfId: CValuesRef<*>?, ppnccItem: CValuesRef<*>?): Int = memScoped { FindComponent(pszwInfId?.getPointer(this), ppnccItem?.getPointer(this)) }
    fun EnumComponents(ppenumComponent: CPointer<*>?): Int = checkHresult(abiINetCfgClass_4(ptr, ppenumComponent))
    fun EnumComponents(ppenumComponent: CValuesRef<*>?): Int = memScoped { EnumComponents(ppenumComponent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae97u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgClassImpl {
    fun FindComponent(pszwInfId: COpaquePointer?, ppnccItem: COpaquePointer?): Int
    fun EnumComponents(ppenumComponent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae97u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae97u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetCfgClassImpl).FindComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgClassImpl).EnumComponents(a0) } },
            ))
        }
    }
}

private fun abiINetCfgClassSetup_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetCfgClassSetup_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiINetCfgClassSetup_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class INetCfgClassSetup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SelectAndInstall(hwndParent: CPointer<*>?, pOboToken: CPointer<*>?, ppnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgClassSetup_3(ptr, hwndParent, pOboToken, ppnccItem))
    fun SelectAndInstall(hwndParent: CValuesRef<*>?, pOboToken: CValuesRef<*>?, ppnccItem: CValuesRef<*>?): Int = memScoped { SelectAndInstall(hwndParent?.getPointer(this), pOboToken?.getPointer(this), ppnccItem?.getPointer(this)) }
    fun Install(pszwInfId: CPointer<*>?, pOboToken: CPointer<*>?, dwSetupFlags: UInt, dwUpgradeFromBuildNo: UInt, pszwAnswerFile: CPointer<*>?, pszwAnswerSections: CPointer<*>?, ppnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgClassSetup_4(ptr, pszwInfId, pOboToken, dwSetupFlags, dwUpgradeFromBuildNo, pszwAnswerFile, pszwAnswerSections, ppnccItem))
    fun Install(pszwInfId: CValuesRef<*>?, pOboToken: CValuesRef<*>?, dwSetupFlags: UInt, dwUpgradeFromBuildNo: UInt, pszwAnswerFile: CValuesRef<*>?, pszwAnswerSections: CValuesRef<*>?, ppnccItem: CValuesRef<*>?): Int = memScoped { Install(pszwInfId?.getPointer(this), pOboToken?.getPointer(this), dwSetupFlags, dwUpgradeFromBuildNo, pszwAnswerFile?.getPointer(this), pszwAnswerSections?.getPointer(this), ppnccItem?.getPointer(this)) }
    fun DeInstall(pComponent: CPointer<*>?, pOboToken: CPointer<*>?, pmszwRefs: CPointer<*>?): Int = checkHresult(abiINetCfgClassSetup_5(ptr, pComponent, pOboToken, pmszwRefs))
    fun DeInstall(pComponent: CValuesRef<*>?, pOboToken: CValuesRef<*>?, pmszwRefs: CValuesRef<*>?): Int = memScoped { DeInstall(pComponent?.getPointer(this), pOboToken?.getPointer(this), pmszwRefs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9du, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgClassSetupImpl {
    fun SelectAndInstall(hwndParent: COpaquePointer?, pOboToken: COpaquePointer?, ppnccItem: COpaquePointer?): Int
    fun Install(pszwInfId: COpaquePointer?, pOboToken: COpaquePointer?, dwSetupFlags: UInt, dwUpgradeFromBuildNo: UInt, pszwAnswerFile: COpaquePointer?, pszwAnswerSections: COpaquePointer?, ppnccItem: COpaquePointer?): Int
    fun DeInstall(pComponent: COpaquePointer?, pOboToken: COpaquePointer?, pmszwRefs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9du, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae9du, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgClassSetupImpl).SelectAndInstall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as INetCfgClassSetupImpl).Install(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgClassSetupImpl).DeInstall(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetCfgClassSetup2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class INetCfgClassSetup2(ptr: COpaquePointer) : INetCfgClassSetup(ptr) {
    fun UpdateNonEnumeratedComponent(pIComp: CPointer<*>?, dwSetupFlags: UInt, dwUpgradeFromBuildNo: UInt): Int = checkHresult(abiINetCfgClassSetup2_6(ptr, pIComp, dwSetupFlags, dwUpgradeFromBuildNo))
    fun UpdateNonEnumeratedComponent(pIComp: CValuesRef<*>?, dwSetupFlags: UInt, dwUpgradeFromBuildNo: UInt): Int = memScoped { UpdateNonEnumeratedComponent(pIComp?.getPointer(this), dwSetupFlags, dwUpgradeFromBuildNo) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8aea0u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgClassSetup2Impl : INetCfgClassSetupImpl {
    fun UpdateNonEnumeratedComponent(pIComp: COpaquePointer?, dwSetupFlags: UInt, dwUpgradeFromBuildNo: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8aea0u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8aea0u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL), guidOf(0xc0e8ae9du, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgClassSetup2Impl).SelectAndInstall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as INetCfgClassSetup2Impl).Install(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgClassSetup2Impl).DeInstall(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as INetCfgClassSetup2Impl).UpdateNonEnumeratedComponent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetCfgComponent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponent_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class INetCfgComponent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDisplayName(ppszwDisplayName: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_3(ptr, ppszwDisplayName))
    fun GetDisplayName(ppszwDisplayName: CValuesRef<*>?): Int = memScoped { GetDisplayName(ppszwDisplayName?.getPointer(this)) }
    fun SetDisplayName(pszwDisplayName: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_4(ptr, pszwDisplayName))
    fun SetDisplayName(pszwDisplayName: CValuesRef<*>?): Int = memScoped { SetDisplayName(pszwDisplayName?.getPointer(this)) }
    fun GetHelpText(pszwHelpText: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_5(ptr, pszwHelpText))
    fun GetHelpText(pszwHelpText: CValuesRef<*>?): Int = memScoped { GetHelpText(pszwHelpText?.getPointer(this)) }
    fun GetId(ppszwId: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_6(ptr, ppszwId))
    fun GetId(ppszwId: CValuesRef<*>?): Int = memScoped { GetId(ppszwId?.getPointer(this)) }
    fun GetCharacteristics(pdwCharacteristics: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_7(ptr, pdwCharacteristics))
    fun GetCharacteristics(pdwCharacteristics: CValuesRef<*>?): Int = memScoped { GetCharacteristics(pdwCharacteristics?.getPointer(this)) }
    fun GetInstanceGuid(pGuid: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_8(ptr, pGuid))
    fun GetInstanceGuid(pGuid: CValuesRef<*>?): Int = memScoped { GetInstanceGuid(pGuid?.getPointer(this)) }
    fun GetPnpDevNodeId(ppszwDevNodeId: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_9(ptr, ppszwDevNodeId))
    fun GetPnpDevNodeId(ppszwDevNodeId: CValuesRef<*>?): Int = memScoped { GetPnpDevNodeId(ppszwDevNodeId?.getPointer(this)) }
    fun GetClassGuid(pGuid: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_10(ptr, pGuid))
    fun GetClassGuid(pGuid: CValuesRef<*>?): Int = memScoped { GetClassGuid(pGuid?.getPointer(this)) }
    fun GetBindName(ppszwBindName: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_11(ptr, ppszwBindName))
    fun GetBindName(ppszwBindName: CValuesRef<*>?): Int = memScoped { GetBindName(ppszwBindName?.getPointer(this)) }
    fun GetDeviceStatus(pulStatus: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_12(ptr, pulStatus))
    fun GetDeviceStatus(pulStatus: CValuesRef<*>?): Int = memScoped { GetDeviceStatus(pulStatus?.getPointer(this)) }
    fun OpenParamKey(phkey: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_13(ptr, phkey))
    fun OpenParamKey(phkey: CValuesRef<*>?): Int = memScoped { OpenParamKey(phkey?.getPointer(this)) }
    fun RaisePropertyUi(hwndParent: CPointer<*>?, dwFlags: UInt, punkContext: CPointer<*>?): Int = checkHresult(abiINetCfgComponent_14(ptr, hwndParent, dwFlags, punkContext))
    fun RaisePropertyUi(hwndParent: CValuesRef<*>?, dwFlags: UInt, punkContext: CValuesRef<*>?): Int = memScoped { RaisePropertyUi(hwndParent?.getPointer(this), dwFlags, punkContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae99u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgComponentImpl {
    fun GetDisplayName(ppszwDisplayName: COpaquePointer?): Int
    fun SetDisplayName(pszwDisplayName: COpaquePointer?): Int
    fun GetHelpText(pszwHelpText: COpaquePointer?): Int
    fun GetId(ppszwId: COpaquePointer?): Int
    fun GetCharacteristics(pdwCharacteristics: COpaquePointer?): Int
    fun GetInstanceGuid(pGuid: COpaquePointer?): Int
    fun GetPnpDevNodeId(ppszwDevNodeId: COpaquePointer?): Int
    fun GetClassGuid(pGuid: COpaquePointer?): Int
    fun GetBindName(ppszwBindName: COpaquePointer?): Int
    fun GetDeviceStatus(pulStatus: COpaquePointer?): Int
    fun OpenParamKey(phkey: COpaquePointer?): Int
    fun RaisePropertyUi(hwndParent: COpaquePointer?, dwFlags: UInt, punkContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae99u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae99u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetCharacteristics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetInstanceGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetPnpDevNodeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetClassGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetBindName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).GetDeviceStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).OpenParamKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetCfgComponentImpl).RaisePropertyUi(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetCfgComponentBindings_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentBindings_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentBindings_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetCfgComponentBindings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentBindings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentBindings_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetCfgComponentBindings_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetCfgComponentBindings_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class INetCfgComponentBindings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BindTo(pnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_3(ptr, pnccItem))
    fun BindTo(pnccItem: CValuesRef<*>?): Int = memScoped { BindTo(pnccItem?.getPointer(this)) }
    fun UnbindFrom(pnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_4(ptr, pnccItem))
    fun UnbindFrom(pnccItem: CValuesRef<*>?): Int = memScoped { UnbindFrom(pnccItem?.getPointer(this)) }
    fun SupportsBindingInterface(dwFlags: UInt, pszwInterfaceName: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_5(ptr, dwFlags, pszwInterfaceName))
    fun SupportsBindingInterface(dwFlags: UInt, pszwInterfaceName: CValuesRef<*>?): Int = memScoped { SupportsBindingInterface(dwFlags, pszwInterfaceName?.getPointer(this)) }
    fun IsBoundTo(pnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_6(ptr, pnccItem))
    fun IsBoundTo(pnccItem: CValuesRef<*>?): Int = memScoped { IsBoundTo(pnccItem?.getPointer(this)) }
    fun IsBindableTo(pnccItem: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_7(ptr, pnccItem))
    fun IsBindableTo(pnccItem: CValuesRef<*>?): Int = memScoped { IsBindableTo(pnccItem?.getPointer(this)) }
    fun EnumBindingPaths(dwFlags: UInt, ppIEnum: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_8(ptr, dwFlags, ppIEnum))
    fun EnumBindingPaths(dwFlags: UInt, ppIEnum: CValuesRef<*>?): Int = memScoped { EnumBindingPaths(dwFlags, ppIEnum?.getPointer(this)) }
    fun MoveBefore(pncbItemSrc: CPointer<*>?, pncbItemDest: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_9(ptr, pncbItemSrc, pncbItemDest))
    fun MoveBefore(pncbItemSrc: CValuesRef<*>?, pncbItemDest: CValuesRef<*>?): Int = memScoped { MoveBefore(pncbItemSrc?.getPointer(this), pncbItemDest?.getPointer(this)) }
    fun MoveAfter(pncbItemSrc: CPointer<*>?, pncbItemDest: CPointer<*>?): Int = checkHresult(abiINetCfgComponentBindings_10(ptr, pncbItemSrc, pncbItemDest))
    fun MoveAfter(pncbItemSrc: CValuesRef<*>?, pncbItemDest: CValuesRef<*>?): Int = memScoped { MoveAfter(pncbItemSrc?.getPointer(this), pncbItemDest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9eu, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgComponentBindingsImpl {
    fun BindTo(pnccItem: COpaquePointer?): Int
    fun UnbindFrom(pnccItem: COpaquePointer?): Int
    fun SupportsBindingInterface(dwFlags: UInt, pszwInterfaceName: COpaquePointer?): Int
    fun IsBoundTo(pnccItem: COpaquePointer?): Int
    fun IsBindableTo(pnccItem: COpaquePointer?): Int
    fun EnumBindingPaths(dwFlags: UInt, ppIEnum: COpaquePointer?): Int
    fun MoveBefore(pncbItemSrc: COpaquePointer?, pncbItemDest: COpaquePointer?): Int
    fun MoveAfter(pncbItemSrc: COpaquePointer?, pncbItemDest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9eu, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae9eu, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).BindTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).UnbindFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).SupportsBindingInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).IsBoundTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).IsBindableTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).EnumBindingPaths(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).MoveBefore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentBindingsImpl).MoveAfter(a0, a1) } },
            ))
        }
    }
}

private fun abiINetCfgComponentControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiINetCfgComponentControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfgComponentControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentControl_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetCfgComponentControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pIComp: CPointer<*>?, pINetCfg: CPointer<*>?, fInstalling: Int): Int = checkHresult(abiINetCfgComponentControl_3(ptr, pIComp, pINetCfg, fInstalling))
    fun Initialize(pIComp: CValuesRef<*>?, pINetCfg: CValuesRef<*>?, fInstalling: Int): Int = memScoped { Initialize(pIComp?.getPointer(this), pINetCfg?.getPointer(this), fInstalling) }
    fun ApplyRegistryChanges(): Int = checkHresult(abiINetCfgComponentControl_4(ptr))
    fun ApplyPnpChanges(pICallback: CPointer<*>?): Int = checkHresult(abiINetCfgComponentControl_5(ptr, pICallback))
    fun ApplyPnpChanges(pICallback: CValuesRef<*>?): Int = memScoped { ApplyPnpChanges(pICallback?.getPointer(this)) }
    fun CancelChanges(): Int = checkHresult(abiINetCfgComponentControl_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238dfu, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)
    }
}

interface INetCfgComponentControlImpl {
    fun Initialize(pIComp: COpaquePointer?, pINetCfg: COpaquePointer?, fInstalling: Int): Int
    fun ApplyRegistryChanges(): Int
    fun ApplyPnpChanges(pICallback: COpaquePointer?): Int
    fun CancelChanges(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238dfu, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932238dfu, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as INetCfgComponentControlImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgComponentControlImpl).ApplyRegistryChanges() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentControlImpl).ApplyPnpChanges(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgComponentControlImpl).CancelChanges() } },
            ))
        }
    }
}

private fun abiINetCfgComponentNotifyBinding_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetCfgComponentNotifyBinding_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class INetCfgComponentNotifyBinding(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryBindingPath(dwChangeFlag: UInt, pIPath: CPointer<*>?): Int = checkHresult(abiINetCfgComponentNotifyBinding_3(ptr, dwChangeFlag, pIPath))
    fun QueryBindingPath(dwChangeFlag: UInt, pIPath: CValuesRef<*>?): Int = memScoped { QueryBindingPath(dwChangeFlag, pIPath?.getPointer(this)) }
    fun NotifyBindingPath(dwChangeFlag: UInt, pIPath: CPointer<*>?): Int = checkHresult(abiINetCfgComponentNotifyBinding_4(ptr, dwChangeFlag, pIPath))
    fun NotifyBindingPath(dwChangeFlag: UInt, pIPath: CValuesRef<*>?): Int = memScoped { NotifyBindingPath(dwChangeFlag, pIPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e1u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)
    }
}

interface INetCfgComponentNotifyBindingImpl {
    fun QueryBindingPath(dwChangeFlag: UInt, pIPath: COpaquePointer?): Int
    fun NotifyBindingPath(dwChangeFlag: UInt, pIPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e1u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932238e1u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentNotifyBindingImpl).QueryBindingPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentNotifyBindingImpl).NotifyBindingPath(a0, a1) } },
            ))
        }
    }
}

private fun abiINetCfgComponentNotifyGlobal_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentNotifyGlobal_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetCfgComponentNotifyGlobal_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiINetCfgComponentNotifyGlobal_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class INetCfgComponentNotifyGlobal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedNotifications(dwNotifications: CPointer<*>?): Int = checkHresult(abiINetCfgComponentNotifyGlobal_3(ptr, dwNotifications))
    fun GetSupportedNotifications(dwNotifications: CValuesRef<*>?): Int = memScoped { GetSupportedNotifications(dwNotifications?.getPointer(this)) }
    fun SysQueryBindingPath(dwChangeFlag: UInt, pIPath: CPointer<*>?): Int = checkHresult(abiINetCfgComponentNotifyGlobal_4(ptr, dwChangeFlag, pIPath))
    fun SysQueryBindingPath(dwChangeFlag: UInt, pIPath: CValuesRef<*>?): Int = memScoped { SysQueryBindingPath(dwChangeFlag, pIPath?.getPointer(this)) }
    fun SysNotifyBindingPath(dwChangeFlag: UInt, pIPath: CPointer<*>?): Int = checkHresult(abiINetCfgComponentNotifyGlobal_5(ptr, dwChangeFlag, pIPath))
    fun SysNotifyBindingPath(dwChangeFlag: UInt, pIPath: CValuesRef<*>?): Int = memScoped { SysNotifyBindingPath(dwChangeFlag, pIPath?.getPointer(this)) }
    fun SysNotifyComponent(dwChangeFlag: UInt, pIComp: CPointer<*>?): Int = checkHresult(abiINetCfgComponentNotifyGlobal_6(ptr, dwChangeFlag, pIComp))
    fun SysNotifyComponent(dwChangeFlag: UInt, pIComp: CValuesRef<*>?): Int = memScoped { SysNotifyComponent(dwChangeFlag, pIComp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e2u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)
    }
}

interface INetCfgComponentNotifyGlobalImpl {
    fun GetSupportedNotifications(dwNotifications: COpaquePointer?): Int
    fun SysQueryBindingPath(dwChangeFlag: UInt, pIPath: COpaquePointer?): Int
    fun SysNotifyBindingPath(dwChangeFlag: UInt, pIPath: COpaquePointer?): Int
    fun SysNotifyComponent(dwChangeFlag: UInt, pIComp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e2u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932238e2u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentNotifyGlobalImpl).GetSupportedNotifications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentNotifyGlobalImpl).SysQueryBindingPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentNotifyGlobalImpl).SysNotifyBindingPath(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentNotifyGlobalImpl).SysNotifyComponent(a0, a1) } },
            ))
        }
    }
}

private fun abiINetCfgComponentPropertyUi_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentPropertyUi_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentPropertyUi_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiINetCfgComponentPropertyUi_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINetCfgComponentPropertyUi_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfgComponentPropertyUi_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetCfgComponentPropertyUi(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryPropertyUi(pUnkReserved: CPointer<*>?): Int = checkHresult(abiINetCfgComponentPropertyUi_3(ptr, pUnkReserved))
    fun QueryPropertyUi(pUnkReserved: CValuesRef<*>?): Int = memScoped { QueryPropertyUi(pUnkReserved?.getPointer(this)) }
    fun SetContext(pUnkReserved: CPointer<*>?): Int = checkHresult(abiINetCfgComponentPropertyUi_4(ptr, pUnkReserved))
    fun SetContext(pUnkReserved: CValuesRef<*>?): Int = memScoped { SetContext(pUnkReserved?.getPointer(this)) }
    fun MergePropPages(pdwDefPages: CPointer<*>?, pahpspPrivate: CPointer<*>?, pcPages: CPointer<*>?, hwndParent: CPointer<*>?, pszStartPage: CPointer<*>?): Int = checkHresult(abiINetCfgComponentPropertyUi_5(ptr, pdwDefPages, pahpspPrivate, pcPages, hwndParent, pszStartPage))
    fun MergePropPages(pdwDefPages: CValuesRef<*>?, pahpspPrivate: CValuesRef<*>?, pcPages: CValuesRef<*>?, hwndParent: CValuesRef<*>?, pszStartPage: CValuesRef<*>?): Int = memScoped { MergePropPages(pdwDefPages?.getPointer(this), pahpspPrivate?.getPointer(this), pcPages?.getPointer(this), hwndParent?.getPointer(this), pszStartPage?.getPointer(this)) }
    fun ValidateProperties(hwndSheet: CPointer<*>?): Int = checkHresult(abiINetCfgComponentPropertyUi_6(ptr, hwndSheet))
    fun ValidateProperties(hwndSheet: CValuesRef<*>?): Int = memScoped { ValidateProperties(hwndSheet?.getPointer(this)) }
    fun ApplyProperties(): Int = checkHresult(abiINetCfgComponentPropertyUi_7(ptr))
    fun CancelProperties(): Int = checkHresult(abiINetCfgComponentPropertyUi_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e0u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)
    }
}

interface INetCfgComponentPropertyUiImpl {
    fun QueryPropertyUi(pUnkReserved: COpaquePointer?): Int
    fun SetContext(pUnkReserved: COpaquePointer?): Int
    fun MergePropPages(pdwDefPages: COpaquePointer?, pahpspPrivate: COpaquePointer?, pcPages: COpaquePointer?, hwndParent: COpaquePointer?, pszStartPage: COpaquePointer?): Int
    fun ValidateProperties(hwndSheet: COpaquePointer?): Int
    fun ApplyProperties(): Int
    fun CancelProperties(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e0u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932238e0u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentPropertyUiImpl).QueryPropertyUi(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentPropertyUiImpl).SetContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as INetCfgComponentPropertyUiImpl).MergePropPages(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgComponentPropertyUiImpl).ValidateProperties(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgComponentPropertyUiImpl).ApplyProperties() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgComponentPropertyUiImpl).CancelProperties() } },
            ))
        }
    }
}

private fun abiINetCfgComponentSetup_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINetCfgComponentSetup_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiINetCfgComponentSetup_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiINetCfgComponentSetup_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INetCfgComponentSetup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Install(dwSetupFlags: UInt): Int = checkHresult(abiINetCfgComponentSetup_3(ptr, dwSetupFlags))
    fun Upgrade(dwSetupFlags: UInt, dwUpgradeFomBuildNo: UInt): Int = checkHresult(abiINetCfgComponentSetup_4(ptr, dwSetupFlags, dwUpgradeFomBuildNo))
    fun ReadAnswerFile(pszwAnswerFile: CPointer<*>?, pszwAnswerSections: CPointer<*>?): Int = checkHresult(abiINetCfgComponentSetup_5(ptr, pszwAnswerFile, pszwAnswerSections))
    fun ReadAnswerFile(pszwAnswerFile: CValuesRef<*>?, pszwAnswerSections: CValuesRef<*>?): Int = memScoped { ReadAnswerFile(pszwAnswerFile?.getPointer(this), pszwAnswerSections?.getPointer(this)) }
    fun Removing(): Int = checkHresult(abiINetCfgComponentSetup_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e3u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)
    }
}

interface INetCfgComponentSetupImpl {
    fun Install(dwSetupFlags: UInt): Int
    fun Upgrade(dwSetupFlags: UInt, dwUpgradeFomBuildNo: UInt): Int
    fun ReadAnswerFile(pszwAnswerFile: COpaquePointer?, pszwAnswerSections: COpaquePointer?): Int
    fun Removing(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e3u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932238e3u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as INetCfgComponentSetupImpl).Install(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as INetCfgComponentSetupImpl).Upgrade(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as INetCfgComponentSetupImpl).ReadAnswerFile(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgComponentSetupImpl).Removing() } },
            ))
        }
    }
}

private fun abiINetCfgComponentSysPrep_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetCfgComponentSysPrep_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class INetCfgComponentSysPrep(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SaveAdapterParameters(pncsp: CPointer<*>?, pszwAnswerSections: CPointer<*>?, pAdapterInstanceGuid: CPointer<*>?): Int = checkHresult(abiINetCfgComponentSysPrep_3(ptr, pncsp, pszwAnswerSections, pAdapterInstanceGuid))
    fun SaveAdapterParameters(pncsp: CValuesRef<*>?, pszwAnswerSections: CValuesRef<*>?, pAdapterInstanceGuid: CValuesRef<*>?): Int = memScoped { SaveAdapterParameters(pncsp?.getPointer(this), pszwAnswerSections?.getPointer(this), pAdapterInstanceGuid?.getPointer(this)) }
    fun RestoreAdapterParameters(pszwAnswerFile: CPointer<*>?, pszwAnswerSection: CPointer<*>?, pAdapterInstanceGuid: CPointer<*>?): Int = checkHresult(abiINetCfgComponentSysPrep_4(ptr, pszwAnswerFile, pszwAnswerSection, pAdapterInstanceGuid))
    fun RestoreAdapterParameters(pszwAnswerFile: CValuesRef<*>?, pszwAnswerSection: CValuesRef<*>?, pAdapterInstanceGuid: CValuesRef<*>?): Int = memScoped { RestoreAdapterParameters(pszwAnswerFile?.getPointer(this), pszwAnswerSection?.getPointer(this), pAdapterInstanceGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9au, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgComponentSysPrepImpl {
    fun SaveAdapterParameters(pncsp: COpaquePointer?, pszwAnswerSections: COpaquePointer?, pAdapterInstanceGuid: COpaquePointer?): Int
    fun RestoreAdapterParameters(pszwAnswerFile: COpaquePointer?, pszwAnswerSection: COpaquePointer?, pAdapterInstanceGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9au, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae9au, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgComponentSysPrepImpl).SaveAdapterParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgComponentSysPrepImpl).RestoreAdapterParameters(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetCfgComponentUpperEdge_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetCfgComponentUpperEdge_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiINetCfgComponentUpperEdge_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class INetCfgComponentUpperEdge(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInterfaceIdsForAdapter(pAdapter: CPointer<*>?, pdwNumInterfaces: CPointer<*>?, ppguidInterfaceIds: CPointer<*>?): Int = checkHresult(abiINetCfgComponentUpperEdge_3(ptr, pAdapter, pdwNumInterfaces, ppguidInterfaceIds))
    fun GetInterfaceIdsForAdapter(pAdapter: CValuesRef<*>?, pdwNumInterfaces: CValuesRef<*>?, ppguidInterfaceIds: CValuesRef<*>?): Int = memScoped { GetInterfaceIdsForAdapter(pAdapter?.getPointer(this), pdwNumInterfaces?.getPointer(this), ppguidInterfaceIds?.getPointer(this)) }
    fun AddInterfacesToAdapter(pAdapter: CPointer<*>?, dwNumInterfaces: UInt): Int = checkHresult(abiINetCfgComponentUpperEdge_4(ptr, pAdapter, dwNumInterfaces))
    fun AddInterfacesToAdapter(pAdapter: CValuesRef<*>?, dwNumInterfaces: UInt): Int = memScoped { AddInterfacesToAdapter(pAdapter?.getPointer(this), dwNumInterfaces) }
    fun RemoveInterfacesFromAdapter(pAdapter: CPointer<*>?, dwNumInterfaces: UInt, pguidInterfaceIds: CPointer<*>?): Int = checkHresult(abiINetCfgComponentUpperEdge_5(ptr, pAdapter, dwNumInterfaces, pguidInterfaceIds))
    fun RemoveInterfacesFromAdapter(pAdapter: CValuesRef<*>?, dwNumInterfaces: UInt, pguidInterfaceIds: CValuesRef<*>?): Int = memScoped { RemoveInterfacesFromAdapter(pAdapter?.getPointer(this), dwNumInterfaces, pguidInterfaceIds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e4u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)
    }
}

interface INetCfgComponentUpperEdgeImpl {
    fun GetInterfaceIdsForAdapter(pAdapter: COpaquePointer?, pdwNumInterfaces: COpaquePointer?, ppguidInterfaceIds: COpaquePointer?): Int
    fun AddInterfacesToAdapter(pAdapter: COpaquePointer?, dwNumInterfaces: UInt): Int
    fun RemoveInterfacesFromAdapter(pAdapter: COpaquePointer?, dwNumInterfaces: UInt, pguidInterfaceIds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932238e4u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932238e4u, 0xbea1u, 0x11d0u, 0x929800c04fc99dcfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgComponentUpperEdgeImpl).GetInterfaceIdsForAdapter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as INetCfgComponentUpperEdgeImpl).AddInterfacesToAdapter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as INetCfgComponentUpperEdgeImpl).RemoveInterfacesFromAdapter(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetCfgLock_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiINetCfgLock_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINetCfgLock_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetCfgLock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcquireWriteLock(cmsTimeout: UInt, pszwClientDescription: CPointer<*>?, ppszwClientDescription: CPointer<*>?): Int = checkHresult(abiINetCfgLock_3(ptr, cmsTimeout, pszwClientDescription, ppszwClientDescription))
    fun AcquireWriteLock(cmsTimeout: UInt, pszwClientDescription: CValuesRef<*>?, ppszwClientDescription: CValuesRef<*>?): Int = memScoped { AcquireWriteLock(cmsTimeout, pszwClientDescription?.getPointer(this), ppszwClientDescription?.getPointer(this)) }
    fun ReleaseWriteLock(): Int = checkHresult(abiINetCfgLock_4(ptr))
    fun IsWriteLocked(ppszwClientDescription: CPointer<*>?): Int = checkHresult(abiINetCfgLock_5(ptr, ppszwClientDescription))
    fun IsWriteLocked(ppszwClientDescription: CValuesRef<*>?): Int = memScoped { IsWriteLocked(ppszwClientDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9fu, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgLockImpl {
    fun AcquireWriteLock(cmsTimeout: UInt, pszwClientDescription: COpaquePointer?, ppszwClientDescription: COpaquePointer?): Int
    fun ReleaseWriteLock(): Int
    fun IsWriteLocked(ppszwClientDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae9fu, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae9fu, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgLockImpl).AcquireWriteLock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INetCfgLockImpl).ReleaseWriteLock() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetCfgLockImpl).IsWriteLocked(a0) } },
            ))
        }
    }
}

private fun abiINetCfgPnpReconfigCallback_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), a4.toInt())

open class INetCfgPnpReconfigCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendPnpReconfig(Layer: Int, pszwUpper: CPointer<*>?, pszwLower: CPointer<*>?, pvData: CPointer<*>?, dwSizeOfData: UInt): Int = checkHresult(abiINetCfgPnpReconfigCallback_3(ptr, Layer, pszwUpper, pszwLower, pvData, dwSizeOfData))
    fun SendPnpReconfig(Layer: Int, pszwUpper: CValuesRef<*>?, pszwLower: CValuesRef<*>?, pvData: CValuesRef<*>?, dwSizeOfData: UInt): Int = memScoped { SendPnpReconfig(Layer, pszwUpper?.getPointer(this), pszwLower?.getPointer(this), pvData?.getPointer(this), dwSizeOfData) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d84bd35u, 0xe227u, 0x11d2u, 0xb70000a0c98a6a85uL)
    }
}

interface INetCfgPnpReconfigCallbackImpl {
    fun SendPnpReconfig(Layer: Int, pszwUpper: COpaquePointer?, pszwLower: COpaquePointer?, pvData: COpaquePointer?, dwSizeOfData: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d84bd35u, 0xe227u, 0x11d2u, 0xb70000a0c98a6a85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d84bd35u, 0xe227u, 0x11d2u, 0xb70000a0c98a6a85uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as INetCfgPnpReconfigCallbackImpl).SendPnpReconfig(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiINetCfgSysPrep_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiINetCfgSysPrep_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiINetCfgSysPrep_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiINetCfgSysPrep_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class INetCfgSysPrep(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HrSetupSetFirstDword(pwszSection: CPointer<*>?, pwszKey: CPointer<*>?, dwValue: UInt): Int = checkHresult(abiINetCfgSysPrep_3(ptr, pwszSection, pwszKey, dwValue))
    fun HrSetupSetFirstDword(pwszSection: CValuesRef<*>?, pwszKey: CValuesRef<*>?, dwValue: UInt): Int = memScoped { HrSetupSetFirstDword(pwszSection?.getPointer(this), pwszKey?.getPointer(this), dwValue) }
    fun HrSetupSetFirstString(pwszSection: CPointer<*>?, pwszKey: CPointer<*>?, pwszValue: CPointer<*>?): Int = checkHresult(abiINetCfgSysPrep_4(ptr, pwszSection, pwszKey, pwszValue))
    fun HrSetupSetFirstString(pwszSection: CValuesRef<*>?, pwszKey: CValuesRef<*>?, pwszValue: CValuesRef<*>?): Int = memScoped { HrSetupSetFirstString(pwszSection?.getPointer(this), pwszKey?.getPointer(this), pwszValue?.getPointer(this)) }
    fun HrSetupSetFirstStringAsBool(pwszSection: CPointer<*>?, pwszKey: CPointer<*>?, fValue: Int): Int = checkHresult(abiINetCfgSysPrep_5(ptr, pwszSection, pwszKey, fValue))
    fun HrSetupSetFirstStringAsBool(pwszSection: CValuesRef<*>?, pwszKey: CValuesRef<*>?, fValue: Int): Int = memScoped { HrSetupSetFirstStringAsBool(pwszSection?.getPointer(this), pwszKey?.getPointer(this), fValue) }
    fun HrSetupSetFirstMultiSzField(pwszSection: CPointer<*>?, pwszKey: CPointer<*>?, pmszValue: CPointer<*>?): Int = checkHresult(abiINetCfgSysPrep_6(ptr, pwszSection, pwszKey, pmszValue))
    fun HrSetupSetFirstMultiSzField(pwszSection: CValuesRef<*>?, pwszKey: CValuesRef<*>?, pmszValue: CValuesRef<*>?): Int = memScoped { HrSetupSetFirstMultiSzField(pwszSection?.getPointer(this), pwszKey?.getPointer(this), pmszValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae98u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)
    }
}

interface INetCfgSysPrepImpl {
    fun HrSetupSetFirstDword(pwszSection: COpaquePointer?, pwszKey: COpaquePointer?, dwValue: UInt): Int
    fun HrSetupSetFirstString(pwszSection: COpaquePointer?, pwszKey: COpaquePointer?, pwszValue: COpaquePointer?): Int
    fun HrSetupSetFirstStringAsBool(pwszSection: COpaquePointer?, pwszKey: COpaquePointer?, fValue: Int): Int
    fun HrSetupSetFirstMultiSzField(pwszSection: COpaquePointer?, pwszKey: COpaquePointer?, pmszValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0e8ae98u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0e8ae98u, 0x306eu, 0x11d1u, 0xaacf00805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as INetCfgSysPrepImpl).HrSetupSetFirstDword(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgSysPrepImpl).HrSetupSetFirstString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as INetCfgSysPrepImpl).HrSetupSetFirstStringAsBool(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INetCfgSysPrepImpl).HrSetupSetFirstMultiSzField(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiINetLanConnectionUiInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetLanConnectionUiInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceGuid(pguid: CPointer<*>?): Int = checkHresult(abiINetLanConnectionUiInfo_3(ptr, pguid))
    fun GetDeviceGuid(pguid: CValuesRef<*>?): Int = memScoped { GetDeviceGuid(pguid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a6u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)
    }
}

interface INetLanConnectionUiInfoImpl {
    fun GetDeviceGuid(pguid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08956a6u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08956a6u, 0x1cd3u, 0x11d1u, 0xb1c500805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetLanConnectionUiInfoImpl).GetDeviceGuid(a0) } },
            ))
        }
    }
}

private fun abiINetRasConnectionIpUiInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class INetRasConnectionIpUiInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUiInfo(pInfo: CPointer<*>?): Int = checkHresult(abiINetRasConnectionIpUiInfo_3(ptr, pInfo))
    fun GetUiInfo(pInfo: CValuesRef<*>?): Int = memScoped { GetUiInfo(pInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaedcf58u, 0x31feu, 0x11d1u, 0xaad200805fc1270euL)
    }
}

interface INetRasConnectionIpUiInfoImpl {
    fun GetUiInfo(pInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaedcf58u, 0x31feu, 0x11d1u, 0xaad200805fc1270euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfaedcf58u, 0x31feu, 0x11d1u, 0xaad200805fc1270euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as INetRasConnectionIpUiInfoImpl).GetUiInfo(a0) } },
            ))
        }
    }
}

private fun abiIProvisioningDomain_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvisioningDomain_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IProvisioningDomain(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(pszwPathToFolder: CPointer<*>?): Int = checkHresult(abiIProvisioningDomain_3(ptr, pszwPathToFolder))
    fun Add(pszwPathToFolder: CValuesRef<*>?): Int = memScoped { Add(pszwPathToFolder?.getPointer(this)) }
    fun Query(pszwDomain: CPointer<*>?, pszwLanguage: CPointer<*>?, pszwXPathQuery: CPointer<*>?, Nodes: CPointer<*>?): Int = checkHresult(abiIProvisioningDomain_4(ptr, pszwDomain, pszwLanguage, pszwXPathQuery, Nodes))
    fun Query(pszwDomain: CValuesRef<*>?, pszwLanguage: CValuesRef<*>?, pszwXPathQuery: CValuesRef<*>?, Nodes: CValuesRef<*>?): Int = memScoped { Query(pszwDomain?.getPointer(this), pszwLanguage?.getPointer(this), pszwXPathQuery?.getPointer(this), Nodes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc96fbd50u, 0x24ddu, 0x11d8u, 0x89fb00904b2ea9c6uL)
    }
}

interface IProvisioningDomainImpl {
    fun Add(pszwPathToFolder: COpaquePointer?): Int
    fun Query(pszwDomain: COpaquePointer?, pszwLanguage: COpaquePointer?, pszwXPathQuery: COpaquePointer?, Nodes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc96fbd50u, 0x24ddu, 0x11d8u, 0x89fb00904b2ea9c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc96fbd50u, 0x24ddu, 0x11d8u, 0x89fb00904b2ea9c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvisioningDomainImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IProvisioningDomainImpl).Query(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIProvisioningProfileWireless_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IProvisioningProfileWireless(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateProfile(bstrXMLWirelessConfigProfile: CPointer<*>?, bstrXMLConnectionConfigProfile: CPointer<*>?, pAdapterInstanceGuid: CPointer<*>?, pulStatus: CPointer<*>?): Int = checkHresult(abiIProvisioningProfileWireless_3(ptr, bstrXMLWirelessConfigProfile, bstrXMLConnectionConfigProfile, pAdapterInstanceGuid, pulStatus))
    fun CreateProfile(bstrXMLWirelessConfigProfile: CValuesRef<*>?, bstrXMLConnectionConfigProfile: CValuesRef<*>?, pAdapterInstanceGuid: CValuesRef<*>?, pulStatus: CValuesRef<*>?): Int = memScoped { CreateProfile(bstrXMLWirelessConfigProfile?.getPointer(this), bstrXMLConnectionConfigProfile?.getPointer(this), pAdapterInstanceGuid?.getPointer(this), pulStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc96fbd51u, 0x24ddu, 0x11d8u, 0x89fb00904b2ea9c6uL)
    }
}

interface IProvisioningProfileWirelessImpl {
    fun CreateProfile(bstrXMLWirelessConfigProfile: COpaquePointer?, bstrXMLConnectionConfigProfile: COpaquePointer?, pAdapterInstanceGuid: COpaquePointer?, pulStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc96fbd51u, 0x24ddu, 0x11d8u, 0x89fb00904b2ea9c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc96fbd51u, 0x24ddu, 0x11d8u, 0x89fb00904b2ea9c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IProvisioningProfileWirelessImpl).CreateProfile(a0, a1, a2, a3) } },
            ))
        }
    }
}

class LOCALGROUP_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lgrpi0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class LOCALGROUP_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lgrpi1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lgrpi1_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LOCALGROUP_INFO_1002(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lgrpi1002_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class LOCALGROUP_MEMBERS_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lgrmi0_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class LOCALGROUP_MEMBERS_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lgrmi1_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lgrmi1_sidusage: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lgrmi1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class LOCALGROUP_MEMBERS_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lgrmi2_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lgrmi2_sidusage: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lgrmi2_domainandname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class LOCALGROUP_MEMBERS_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lgrmi3_domainandname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class LOCALGROUP_USERS_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lgrui0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class MPR_PROTOCOL_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 4)

    var dwProtocolId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszProtocol: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszDLLName: CPointer<UShortVar> get() = arrayMemberAt(86L)
}

class MSA_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class MSA_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var AccountType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias MSA_INFO_ACCOUNT_TYPE = Int

const val MsaAccountFalse: Int = 0

const val StandAloneManagedServiceAccount: Int = 1

const val GroupManagedServiceAccount: Int = 2

const val DelegatedManagedServiceAccount: Int = 3

typealias MSA_INFO_LEVEL = Int

const val MsaInfoLevel0: Int = 0

const val MsaInfoLevel1: Int = 1

const val MsaInfoLevelMax: Int = 2

typealias MSA_INFO_STATE = Int

const val MsaInfoNotExist: Int = 1

const val MsaInfoNotService: Int = 2

const val MsaInfoCannotInstall: Int = 3

const val MsaInfoCanInstall: Int = 4

const val MsaInfoInstalled: Int = 5

class MSG_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var msgi0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class MSG_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var msgi1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var msgi1_forward_flag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var msgi1_forward: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias NCPNP_RECONFIG_LAYER = Int

const val NCRL_NDIS: Int = 1

const val NCRL_TDI: Int = 2

typealias NCRP_FLAGS = Int

const val NCRP_QUERY_PROPERTY_UI: Int = 1

const val NCRP_SHOW_PROPERTY_UI: Int = 2

class NETLOGON_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var netlog1_flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var netlog1_pdc_connection_status: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NETLOGON_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var netlog2_flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var netlog2_pdc_connection_status: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var netlog2_trusted_dc_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var netlog2_tc_connection_status: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NETLOGON_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var netlog3_flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var netlog3_logon_attempts: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var netlog3_reserved1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var netlog3_reserved2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var netlog3_reserved3: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var netlog3_reserved4: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var netlog3_reserved5: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class NETLOGON_INFO_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var netlog4_trusted_dc_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var netlog4_trusted_domain_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias NETSETUP_JOIN_STATUS = Int

const val NetSetupUnknownStatus: Int = 0

const val NetSetupUnjoined: Int = 1

const val NetSetupWorkgroupName: Int = 2

const val NetSetupDomainName: Int = 3

typealias NETSETUP_NAME_TYPE = Int

const val NetSetupUnknown: Int = 0

const val NetSetupMachine: Int = 1

const val NetSetupWorkgroup: Int = 2

const val NetSetupDomain: Int = 3

const val NetSetupNonExistentDomain: Int = 4

const val NetSetupDnsMachine: Int = 5

typealias NETSETUP_PROVISION = UInt

const val NETSETUP_PROVISION_DOWNLEVEL_PRIV_SUPPORT: UInt = 0x1u

const val NETSETUP_PROVISION_REUSE_ACCOUNT: UInt = 0x2u

const val NETSETUP_PROVISION_USE_DEFAULT_PASSWORD: UInt = 0x4u

const val NETSETUP_PROVISION_SKIP_ACCOUNT_SEARCH: UInt = 0x8u

const val NETSETUP_PROVISION_ROOT_CA_CERTS: UInt = 0x10u

class NETSETUP_PROVISIONING_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpMachineAccountOU: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpDcName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwProvisionOptions: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var aCertTemplateNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cCertTemplateNames: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var aMachinePolicyNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cMachinePolicyNames: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var aMachinePolicyPaths: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cMachinePolicyPaths: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var lpNetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpPrimaryDNSDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

typealias NETWORK_INSTALL_TIME = Int

const val NSF_PRIMARYINSTALL: Int = 1

const val NSF_POSTSYSINSTALL: Int = 2

class NETWORK_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    val Name: FLAT_STRING get() = memberAt(0L)
}

typealias NETWORK_UPGRADE_TYPE = Int

const val NSF_WIN16_UPGRADE: Int = 16

const val NSF_WIN95_UPGRADE: Int = 32

const val NSF_WINNT_WKS_UPGRADE: Int = 64

const val NSF_WINNT_SVR_UPGRADE: Int = 128

const val NSF_WINNT_SBS_UPGRADE: Int = 256

const val NSF_COMPONENT_UPDATE: Int = 512

typealias NET_COMPUTER_NAME_TYPE = Int

const val NetPrimaryComputerName: Int = 0

const val NetAlternateComputerNames: Int = 1

const val NetAllComputerNames: Int = 2

const val NetComputerNameTypeMax: Int = 3

class NET_DISPLAY_GROUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var grpi3_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var grpi3_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grpi3_group_id: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var grpi3_attributes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grpi3_next_index: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class NET_DISPLAY_MACHINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var usri2_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri2_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri2_flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var usri2_user_id: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var usri2_next_index: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class NET_DISPLAY_USER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var usri1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri1_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri1_flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var usri1_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var usri1_user_id: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var usri1_next_index: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias NET_JOIN_DOMAIN_JOIN_OPTIONS = UInt

const val NETSETUP_JOIN_DOMAIN: UInt = 0x1u

const val NETSETUP_ACCT_CREATE: UInt = 0x2u

const val NETSETUP_WIN9X_UPGRADE: UInt = 0x10u

const val NETSETUP_DOMAIN_JOIN_IF_JOINED: UInt = 0x20u

const val NETSETUP_JOIN_UNSECURE: UInt = 0x40u

const val NETSETUP_MACHINE_PWD_PASSED: UInt = 0x80u

const val NETSETUP_DEFER_SPN_SET: UInt = 0x100u

const val NETSETUP_JOIN_DC_ACCOUNT: UInt = 0x200u

const val NETSETUP_JOIN_WITH_NEW_NAME: UInt = 0x400u

const val NETSETUP_JOIN_READONLY: UInt = 0x800u

const val NETSETUP_AMBIGUOUS_DC: UInt = 0x1000u

const val NETSETUP_NO_NETLOGON_CACHE: UInt = 0x2000u

const val NETSETUP_DONT_CONTROL_SERVICES: UInt = 0x4000u

const val NETSETUP_SET_MACHINE_NAME: UInt = 0x8000u

const val NETSETUP_FORCE_SPN_SET: UInt = 0x10000u

const val NETSETUP_NO_ACCT_REUSE: UInt = 0x20000u

const val NETSETUP_IGNORE_UNSUPPORTED_FLAGS: UInt = 0x10000000u

typealias NET_REMOTE_COMPUTER_SUPPORTS_OPTIONS = UInt

const val SUPPORTS_REMOTE_ADMIN_PROTOCOL: UInt = 0x2u

const val SUPPORTS_RPC: UInt = 0x4u

const val SUPPORTS_SAM_PROTOCOL: UInt = 0x8u

const val SUPPORTS_UNICODE: UInt = 0x10u

const val SUPPORTS_LOCAL: UInt = 0x20u

typealias NET_REQUEST_PROVISION_OPTIONS = UInt

const val NETSETUP_PROVISION_ONLINE_CALLER: UInt = 0x40000000u

typealias NET_SERVER_TYPE = UInt

const val SV_TYPE_WORKSTATION: UInt = 0x1u

const val SV_TYPE_SERVER: UInt = 0x2u

const val SV_TYPE_SQLSERVER: UInt = 0x4u

const val SV_TYPE_DOMAIN_CTRL: UInt = 0x8u

const val SV_TYPE_DOMAIN_BAKCTRL: UInt = 0x10u

const val SV_TYPE_TIME_SOURCE: UInt = 0x20u

const val SV_TYPE_AFP: UInt = 0x40u

const val SV_TYPE_NOVELL: UInt = 0x80u

const val SV_TYPE_DOMAIN_MEMBER: UInt = 0x100u

const val SV_TYPE_PRINTQ_SERVER: UInt = 0x200u

const val SV_TYPE_DIALIN_SERVER: UInt = 0x400u

const val SV_TYPE_XENIX_SERVER: UInt = 0x800u

const val SV_TYPE_SERVER_UNIX: UInt = 0x800u

const val SV_TYPE_NT: UInt = 0x1000u

const val SV_TYPE_WFW: UInt = 0x2000u

const val SV_TYPE_SERVER_MFPN: UInt = 0x4000u

const val SV_TYPE_SERVER_NT: UInt = 0x8000u

const val SV_TYPE_POTENTIAL_BROWSER: UInt = 0x10000u

const val SV_TYPE_BACKUP_BROWSER: UInt = 0x20000u

const val SV_TYPE_MASTER_BROWSER: UInt = 0x40000u

const val SV_TYPE_DOMAIN_MASTER: UInt = 0x80000u

const val SV_TYPE_SERVER_OSF: UInt = 0x100000u

const val SV_TYPE_SERVER_VMS: UInt = 0x200000u

const val SV_TYPE_WINDOWS: UInt = 0x400000u

const val SV_TYPE_DFS: UInt = 0x800000u

const val SV_TYPE_CLUSTER_NT: UInt = 0x1000000u

const val SV_TYPE_TERMINALSERVER: UInt = 0x2000000u

const val SV_TYPE_CLUSTER_VS_NT: UInt = 0x4000000u

const val SV_TYPE_DCE: UInt = 0x10000000u

const val SV_TYPE_ALTERNATE_XPORT: UInt = 0x20000000u

const val SV_TYPE_LOCAL_LIST_ONLY: UInt = 0x40000000u

const val SV_TYPE_DOMAIN_ENUM: UInt = 0x80000000u

const val SV_TYPE_ALL: UInt = 0xffffffffu

typealias NET_USER_ENUM_FILTER_FLAGS = UInt

const val FILTER_TEMP_DUPLICATE_ACCOUNT: UInt = 0x1u

const val FILTER_NORMAL_ACCOUNT: UInt = 0x2u

const val FILTER_INTERDOMAIN_TRUST_ACCOUNT: UInt = 0x8u

const val FILTER_WORKSTATION_TRUST_ACCOUNT: UInt = 0x10u

const val FILTER_SERVER_TRUST_ACCOUNT: UInt = 0x20u

class NET_VALIDATE_AUTHENTICATION_INPUT_ARG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val InputPersistedFields: NET_VALIDATE_PERSISTED_FIELDS get() = memberAt(0L)
    var PasswordMatched: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
}

class NET_VALIDATE_OUTPUT_ARG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val ChangedPersistedFields: NET_VALIDATE_PERSISTED_FIELDS get() = memberAt(0L)
    var ValidationStatus: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class NET_VALIDATE_PASSWORD_CHANGE_INPUT_ARG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val InputPersistedFields: NET_VALIDATE_PERSISTED_FIELDS get() = memberAt(0L)
    var ClearPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UserAccountName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val HashedPassword: NET_VALIDATE_PASSWORD_HASH get() = memberAt(64L)
    var PasswordMatch: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
}

class NET_VALIDATE_PASSWORD_HASH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Hash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NET_VALIDATE_PASSWORD_RESET_INPUT_ARG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val InputPersistedFields: NET_VALIDATE_PERSISTED_FIELDS get() = memberAt(0L)
    var ClearPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UserAccountName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val HashedPassword: NET_VALIDATE_PASSWORD_HASH get() = memberAt(64L)
    var PasswordMustChangeAtNextLogon: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    var ClearLockout: UByte
        get() = memberAt<UByteVar>(81L).value
        set(value) {
            memberAt<UByteVar>(81L).value = value
        }
}

typealias NET_VALIDATE_PASSWORD_TYPE = Int

const val NetValidateAuthentication: Int = 1

const val NetValidatePasswordChange: Int = 2

const val NetValidatePasswordReset: Int = 3

class NET_VALIDATE_PERSISTED_FIELDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var PresentFields: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PasswordLastSet: platform.windows.FILETIME get() = memberAt(4L)
    val BadPasswordTime: platform.windows.FILETIME get() = memberAt(12L)
    val LockoutTime: platform.windows.FILETIME get() = memberAt(20L)
    var BadPasswordCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PasswordHistoryLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PasswordHistory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

val NetProvisioning: CValue<GUID> get() = guidOf(0x2aa2b5feu, 0xb846u, 0x4d07u, 0x810cb21ee45320e3uL)

class OBO_TOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pncc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszwManufacturer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszwProduct: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszwDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var fRegistered: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

typealias OBO_TOKEN_TYPE = Int

const val OBO_USER: Int = 1

const val OBO_COMPONENT: Int = 2

const val OBO_SOFTWARE: Int = 3

class PRINT_OTHER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var alrtpr_jobid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alrtpr_status: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var alrtpr_submitted: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var alrtpr_size: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RASCON_IPUI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1100, 4)

    val guidConnection: GUID get() = memberAt(0L)
    var fIPv6Cfg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val pszwIpAddr: CPointer<UShortVar> get() = arrayMemberAt(24L)
    val pszwDnsAddr: CPointer<UShortVar> get() = arrayMemberAt(56L)
    val pszwDns2Addr: CPointer<UShortVar> get() = arrayMemberAt(88L)
    val pszwWinsAddr: CPointer<UShortVar> get() = arrayMemberAt(120L)
    val pszwWins2Addr: CPointer<UShortVar> get() = arrayMemberAt(152L)
    val pszwDnsSuffix: CPointer<UShortVar> get() = arrayMemberAt(184L)
    val pszwIpv6Addr: CPointer<UShortVar> get() = arrayMemberAt(696L)
    var dwIpv6PrefixLength: UInt
        get() = memberAt<UIntVar>(828L).value
        set(value) {
            memberAt<UIntVar>(828L).value = value
        }
    val pszwIpv6DnsAddr: CPointer<UShortVar> get() = arrayMemberAt(832L)
    val pszwIpv6Dns2Addr: CPointer<UShortVar> get() = arrayMemberAt(962L)
    var dwIPv4InfMetric: UInt
        get() = memberAt<UIntVar>(1092L).value
        set(value) {
            memberAt<UIntVar>(1092L).value = value
        }
    var dwIPv6InfMetric: UInt
        get() = memberAt<UIntVar>(1096L).value
        set(value) {
            memberAt<UIntVar>(1096L).value = value
        }
}

typealias RASCON_UIINFO_FLAGS = Int

const val RCUIF_VPN: Int = 1

const val RCUIF_DEMAND_DIAL: Int = 2

const val RCUIF_NOT_ADMIN: Int = 4

const val RCUIF_USE_IPv4_STATICADDRESS: Int = 8

const val RCUIF_USE_IPv4_NAME_SERVERS: Int = 16

const val RCUIF_USE_IPv4_REMOTE_GATEWAY: Int = 32

const val RCUIF_USE_IPv4_EXPLICIT_METRIC: Int = 64

const val RCUIF_USE_HEADER_COMPRESSION: Int = 128

const val RCUIF_USE_DISABLE_REGISTER_DNS: Int = 256

const val RCUIF_USE_PRIVATE_DNS_SUFFIX: Int = 512

const val RCUIF_ENABLE_NBT: Int = 1024

const val RCUIF_USE_IPv6_STATICADDRESS: Int = 2048

const val RCUIF_USE_IPv6_NAME_SERVERS: Int = 4096

const val RCUIF_USE_IPv6_REMOTE_GATEWAY: Int = 8192

const val RCUIF_USE_IPv6_EXPLICIT_METRIC: Int = 16384

const val RCUIF_DISABLE_CLASS_BASED_ROUTE: Int = 32768

class REPL_EDIR_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var rped0_dirname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class REPL_EDIR_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var rped1_dirname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rped1_integrity: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rped1_extent: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class REPL_EDIR_INFO_1000(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var rped1000_integrity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class REPL_EDIR_INFO_1001(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var rped1001_extent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class REPL_EDIR_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var rped2_dirname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rped2_integrity: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rped2_extent: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var rped2_lockcount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rped2_locktime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class REPL_IDIR_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var rpid0_dirname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class REPL_IDIR_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var rpid1_dirname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var rpid1_state: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rpid1_mastername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var rpid1_last_update_time: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var rpid1_lockcount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rpid1_locktime: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class REPL_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var rp0_role: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rp0_exportpath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var rp0_exportlist: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var rp0_importpath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var rp0_importlist: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var rp0_logonusername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var rp0_interval: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var rp0_pulse: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var rp0_guardtime: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var rp0_random: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class REPL_INFO_1000(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var rp1000_interval: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class REPL_INFO_1001(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var rp1001_pulse: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class REPL_INFO_1002(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var rp1002_guardtime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class REPL_INFO_1003(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var rp1003_random: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class RTR_INFO_BLOCK_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TocEntriesCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val TocEntry: CPointer<RTR_TOC_ENTRY> get() = arrayMemberAt(12L)
}

class RTR_TOC_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var InfoType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InfoSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SERVER_INFO_100(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var sv100_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv100_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SERVER_INFO_1005(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sv1005_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SERVER_INFO_101(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var sv101_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv101_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sv101_version_major: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv101_version_minor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv101_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv101_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SERVER_INFO_1010(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1010_disc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1016(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1016_hidden: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1017(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1017_announce: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1018(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1018_anndelta: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_102(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var sv102_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv102_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sv102_version_major: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv102_version_minor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv102_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv102_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var sv102_users: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sv102_disc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var sv102_hidden: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var sv102_announce: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var sv102_anndelta: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var sv102_licenses: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var sv102_userpath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SERVER_INFO_103(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var sv103_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv103_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sv103_version_major: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv103_version_minor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv103_type: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv103_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var sv103_users: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sv103_disc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var sv103_hidden: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var sv103_announce: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var sv103_anndelta: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var sv103_licenses: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var sv103_userpath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var sv103_capabilities: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class SERVER_INFO_1107(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1107_users: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1501(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1501_sessopens: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1502(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1502_sessvcs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1503(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1503_opensearch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1506(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1506_maxworkitems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1509(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1509_maxrawbuflen: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1510(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1510_sessusers: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1511(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1511_sessconns: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1512(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1512_maxnonpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1513(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1513_maxpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1514(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1514_enablesoftcompat: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1515(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1515_enableforcedlogoff: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1516(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1516_timesource: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1518(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1518_lmannounce: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1520(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1520_maxcopyreadlen: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1521(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1521_maxcopywritelen: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1522(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1522_minkeepsearch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1523(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1523_maxkeepsearch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1524(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1524_minkeepcomplsearch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1525(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1525_maxkeepcomplsearch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1528(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1528_scavtimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1529(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1529_minrcvqueue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1530(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1530_minfreeworkitems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1533(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1533_maxmpxct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1534(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1534_oplockbreakwait: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1535(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1535_oplockbreakresponsewait: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1536(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1536_enableoplocks: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1537(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1537_enableoplockforceclose: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1538(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1538_enablefcbopens: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1539(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1539_enableraw: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1540(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1540_enablesharednetdrives: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1541(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1541_minfreeconnections: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1542(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1542_maxfreeconnections: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1543(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1543_initsesstable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1544(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1544_initconntable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1545(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1545_initfiletable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1546(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1546_initsearchtable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1547(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1547_alertschedule: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1548(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1548_errorthreshold: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1549(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1549_networkerrorthreshold: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1550(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1550_diskspacethreshold: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1552(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1552_maxlinkdelay: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1553(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1553_minlinkthroughput: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1554(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1554_linkinfovalidtime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1555(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1555_scavqosinfoupdatetime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1556(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1556_maxworkitemidletime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1557(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1557_maxrawworkitems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1560(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1560_producttype: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1561(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1561_serversize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1562(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1562_connectionlessautodisc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1563(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1563_sharingviolationretries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1564(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1564_sharingviolationdelay: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1565(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1565_maxglobalopensearch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1566(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1566_removeduplicatesearches: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1567(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1567_lockviolationretries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1568(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1568_lockviolationoffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1569(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1569_lockviolationdelay: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1570(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1570_mdlreadswitchover: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1571(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1571_cachedopenlimit: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1572(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1572_criticalthreads: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1573(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1573_restrictnullsessaccess: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1574(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1574_enablewfw311directipx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1575(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1575_otherqueueaffinity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1576(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1576_queuesamplesecs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1577(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1577_balancecount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1578(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1578_preferredaffinity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1579(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1579_maxfreerfcbs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1580(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1580_maxfreemfcbs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1581(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1581_maxfreemlcbs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1582(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1582_maxfreepagedpoolchunks: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1583(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1583_minpagedpoolchunksize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1584(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1584_maxpagedpoolchunksize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1585(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1585_sendsfrompreferredprocessor: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_1586(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1586_maxthreadsperqueue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1587(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1587_cacheddirectorylimit: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1588(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1588_maxcopylength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1590(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1590_enablecompression: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1591(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1591_autosharewks: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1592(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1592_autosharewks: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1593(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1593_enablesecuritysignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1594(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1594_requiresecuritysignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1595(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1595_minclientbuffersize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1596(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1596_ConnectionNoSessionsTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1597(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1597_IdleThreadTimeOut: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1598(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1598_enableW9xsecuritysignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1599(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var sv1598_enforcekerberosreauthentication: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class SERVER_INFO_1600(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var sv1598_disabledos: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class SERVER_INFO_1601(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv1598_lowdiskspaceminimum: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SERVER_INFO_1602(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var sv_1598_disablestrictnamechecking: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class SERVER_INFO_402(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var sv402_ulist_mtime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv402_glist_mtime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sv402_alist_mtime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sv402_alerts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var sv402_security: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv402_numadmin: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sv402_lanmask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sv402_guestacct: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var sv402_chdevs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sv402_chdevq: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var sv402_chdevjobs: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var sv402_connections: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var sv402_shares: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var sv402_openfiles: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var sv402_sessopens: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var sv402_sessvcs: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var sv402_sessreqs: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var sv402_opensearch: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var sv402_activelocks: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var sv402_numreqbuf: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var sv402_sizreqbuf: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var sv402_numbigbuf: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var sv402_numfiletasks: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var sv402_alertsched: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var sv402_erroralert: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var sv402_logonalert: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var sv402_accessalert: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var sv402_diskalert: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var sv402_netioalert: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var sv402_maxauditsz: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var sv402_srvheuristics: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
}

class SERVER_INFO_403(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var sv403_ulist_mtime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv403_glist_mtime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sv403_alist_mtime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sv403_alerts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var sv403_security: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv403_numadmin: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sv403_lanmask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sv403_guestacct: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var sv403_chdevs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sv403_chdevq: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var sv403_chdevjobs: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var sv403_connections: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var sv403_shares: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var sv403_openfiles: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var sv403_sessopens: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var sv403_sessvcs: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var sv403_sessreqs: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var sv403_opensearch: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var sv403_activelocks: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var sv403_numreqbuf: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var sv403_sizreqbuf: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var sv403_numbigbuf: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var sv403_numfiletasks: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var sv403_alertsched: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var sv403_erroralert: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var sv403_logonalert: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var sv403_accessalert: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var sv403_diskalert: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var sv403_netioalert: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var sv403_maxauditsz: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var sv403_srvheuristics: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var sv403_auditedevents: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var sv403_autoprofile: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var sv403_autopath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
}

class SERVER_INFO_502(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var sv502_sessopens: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv502_sessvcs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sv502_opensearch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sv502_sizreqbuf: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var sv502_initworkitems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv502_maxworkitems: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv502_rawworkitems: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv502_irpstacksize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sv502_maxrawbuflen: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sv502_sessusers: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var sv502_sessconns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sv502_maxpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var sv502_maxnonpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sv502_enablesoftcompat: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var sv502_enableforcedlogoff: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var sv502_timesource: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var sv502_acceptdownlevelapis: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var sv502_lmannounce: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

class SERVER_INFO_503(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var sv503_sessopens: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv503_sessvcs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sv503_opensearch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sv503_sizreqbuf: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var sv503_initworkitems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv503_maxworkitems: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv503_rawworkitems: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv503_irpstacksize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sv503_maxrawbuflen: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sv503_sessusers: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var sv503_sessconns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sv503_maxpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var sv503_maxnonpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sv503_enablesoftcompat: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var sv503_enableforcedlogoff: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var sv503_timesource: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var sv503_acceptdownlevelapis: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var sv503_lmannounce: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var sv503_domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var sv503_maxcopyreadlen: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var sv503_maxcopywritelen: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var sv503_minkeepsearch: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var sv503_maxkeepsearch: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var sv503_minkeepcomplsearch: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var sv503_maxkeepcomplsearch: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var sv503_threadcountadd: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var sv503_numblockthreads: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var sv503_scavtimeout: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var sv503_minrcvqueue: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var sv503_minfreeworkitems: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var sv503_xactmemsize: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var sv503_threadpriority: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var sv503_maxmpxct: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var sv503_oplockbreakwait: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var sv503_oplockbreakresponsewait: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var sv503_enableoplocks: Int
        get() = memberAt<IntVar>(144L).value
        set(value) {
            memberAt<IntVar>(144L).value = value
        }
    var sv503_enableoplockforceclose: Int
        get() = memberAt<IntVar>(148L).value
        set(value) {
            memberAt<IntVar>(148L).value = value
        }
    var sv503_enablefcbopens: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var sv503_enableraw: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
    var sv503_enablesharednetdrives: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var sv503_minfreeconnections: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var sv503_maxfreeconnections: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
}

class SERVER_INFO_598(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 4)

    var sv598_maxrawworkitems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv598_maxthreadsperqueue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sv598_producttype: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sv598_serversize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var sv598_connectionlessautodisc: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv598_sharingviolationretries: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv598_sharingviolationdelay: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv598_maxglobalopensearch: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sv598_removeduplicatesearches: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sv598_lockviolationoffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var sv598_lockviolationdelay: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sv598_mdlreadswitchover: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var sv598_cachedopenlimit: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sv598_otherqueueaffinity: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var sv598_restrictnullsessaccess: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var sv598_enablewfw311directipx: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var sv598_queuesamplesecs: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var sv598_balancecount: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var sv598_preferredaffinity: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var sv598_maxfreerfcbs: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var sv598_maxfreemfcbs: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var sv598_maxfreelfcbs: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var sv598_maxfreepagedpoolchunks: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var sv598_minpagedpoolchunksize: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var sv598_maxpagedpoolchunksize: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var sv598_sendsfrompreferredprocessor: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var sv598_cacheddirectorylimit: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var sv598_maxcopylength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var sv598_enablecompression: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var sv598_autosharewks: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var sv598_autoshareserver: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var sv598_enablesecuritysignature: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var sv598_requiresecuritysignature: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var sv598_minclientbuffersize: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    val sv598_serverguid: GUID get() = memberAt(136L)
    var sv598_ConnectionNoSessionsTimeout: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var sv598_IdleThreadTimeOut: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var sv598_enableW9xsecuritysignature: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var sv598_enforcekerberosreauthentication: Int
        get() = memberAt<IntVar>(164L).value
        set(value) {
            memberAt<IntVar>(164L).value = value
        }
    var sv598_disabledos: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
    var sv598_lowdiskspaceminimum: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var sv598_disablestrictnamechecking: Int
        get() = memberAt<IntVar>(176L).value
        set(value) {
            memberAt<IntVar>(176L).value = value
        }
    var sv598_enableauthenticateusersharing: Int
        get() = memberAt<IntVar>(180L).value
        set(value) {
            memberAt<IntVar>(180L).value = value
        }
}

class SERVER_INFO_599(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 8)

    var sv599_sessopens: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sv599_sessvcs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sv599_opensearch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sv599_sizreqbuf: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var sv599_initworkitems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sv599_maxworkitems: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sv599_rawworkitems: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sv599_irpstacksize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sv599_maxrawbuflen: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sv599_sessusers: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var sv599_sessconns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sv599_maxpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var sv599_maxnonpagedmemoryusage: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sv599_enablesoftcompat: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var sv599_enableforcedlogoff: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var sv599_timesource: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var sv599_acceptdownlevelapis: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var sv599_lmannounce: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var sv599_domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var sv599_maxcopyreadlen: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var sv599_maxcopywritelen: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var sv599_minkeepsearch: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var sv599_maxkeepsearch: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var sv599_minkeepcomplsearch: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var sv599_maxkeepcomplsearch: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var sv599_threadcountadd: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var sv599_numblockthreads: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var sv599_scavtimeout: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var sv599_minrcvqueue: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var sv599_minfreeworkitems: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var sv599_xactmemsize: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var sv599_threadpriority: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var sv599_maxmpxct: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var sv599_oplockbreakwait: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var sv599_oplockbreakresponsewait: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var sv599_enableoplocks: Int
        get() = memberAt<IntVar>(144L).value
        set(value) {
            memberAt<IntVar>(144L).value = value
        }
    var sv599_enableoplockforceclose: Int
        get() = memberAt<IntVar>(148L).value
        set(value) {
            memberAt<IntVar>(148L).value = value
        }
    var sv599_enablefcbopens: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var sv599_enableraw: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
    var sv599_enablesharednetdrives: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var sv599_minfreeconnections: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var sv599_maxfreeconnections: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var sv599_initsesstable: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var sv599_initconntable: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var sv599_initfiletable: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var sv599_initsearchtable: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var sv599_alertschedule: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var sv599_errorthreshold: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var sv599_networkerrorthreshold: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var sv599_diskspacethreshold: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var sv599_reserved: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var sv599_maxlinkdelay: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
    var sv599_minlinkthroughput: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var sv599_linkinfovalidtime: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var sv599_scavqosinfoupdatetime: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var sv599_maxworkitemidletime: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
}

typealias SERVER_INFO_HIDDEN = Int

const val SV_VISIBLE: Int = 0

const val SV_HIDDEN: Int = 1

typealias SERVER_INFO_SECURITY = UInt

const val SV_SHARESECURITY: UInt = 0x0u

const val SV_USERSECURITY: UInt = 0x1u

class SERVER_TRANSPORT_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var svti0_numberofvcs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var svti0_transportname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var svti0_transportaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var svti0_transportaddresslength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var svti0_networkaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SERVER_TRANSPORT_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var svti1_numberofvcs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var svti1_transportname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var svti1_transportaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var svti1_transportaddresslength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var svti1_networkaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var svti1_domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class SERVER_TRANSPORT_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var svti2_numberofvcs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var svti2_transportname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var svti2_transportaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var svti2_transportaddresslength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var svti2_networkaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var svti2_domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var svti2_flags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class SERVER_TRANSPORT_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 8)

    var svti3_numberofvcs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var svti3_transportname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var svti3_transportaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var svti3_transportaddresslength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var svti3_networkaddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var svti3_domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var svti3_flags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var svti3_passwordlength: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val svti3_password: CPointer<UByteVar> get() = arrayMemberAt(56L)
}

class SERVICE_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var svci0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SERVICE_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var svci1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var svci1_status: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var svci1_code: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var svci1_pid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SERVICE_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var svci2_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var svci2_status: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var svci2_code: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var svci2_pid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var svci2_text: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var svci2_specific_error: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var svci2_display_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class SMB_COMPRESSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Switch: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SMB_TREE_CONNECT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var EABufferOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EABufferLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreateOptions: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TreeConnectAttributes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SMB_USE_OPTION_COMPRESSION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UShort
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

class STD_ALERT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 4)

    var alrt_timestamp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val alrt_eventname: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val alrt_servicename: CPointer<UShortVar> get() = arrayMemberAt(38L)
}

typealias SUPPORTS_BINDING_INTERFACE_FLAGS = Int

const val NCF_LOWER: Int = 1

const val NCF_UPPER: Int = 2

class TIME_OF_DAY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var tod_elapsedt: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tod_msecs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var tod_hours: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var tod_mins: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var tod_secs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var tod_hunds: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var tod_timezone: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var tod_tinterval: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var tod_day: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var tod_month: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var tod_year: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var tod_weekday: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class TRANSPORT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SkipCertificateCheck: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TcpPort: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var QuicPort: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var RdmaPort: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias TRANSPORT_INFO_FLAG = Int

const val NoneFlag: Int = 0

const val TcpPortSetFlag: Int = 1

const val QuicPortSetFlag: Int = 2

const val RdmaPortSetFlag: Int = 4

typealias TRANSPORT_TYPE = Int

const val UseTransportType_None: Int = 0

const val UseTransportType_Wsk: Int = 1

const val UseTransportType_Quic: Int = 2

typealias USER_ACCOUNT_FLAGS = UInt

const val UF_SCRIPT: UInt = 0x1u

const val UF_ACCOUNTDISABLE: UInt = 0x2u

const val UF_HOMEDIR_REQUIRED: UInt = 0x8u

const val UF_PASSWD_NOTREQD: UInt = 0x20u

const val UF_PASSWD_CANT_CHANGE: UInt = 0x40u

const val UF_LOCKOUT: UInt = 0x10u

const val UF_DONT_EXPIRE_PASSWD: UInt = 0x10000u

const val UF_ENCRYPTED_TEXT_PASSWORD_ALLOWED: UInt = 0x80u

const val UF_NOT_DELEGATED: UInt = 0x100000u

const val UF_SMARTCARD_REQUIRED: UInt = 0x40000u

const val UF_USE_DES_KEY_ONLY: UInt = 0x200000u

const val UF_DONT_REQUIRE_PREAUTH: UInt = 0x400000u

const val UF_TRUSTED_FOR_DELEGATION: UInt = 0x80000u

const val UF_PASSWORD_EXPIRED: UInt = 0x800000u

const val UF_TRUSTED_TO_AUTHENTICATE_FOR_DELEGATION: UInt = 0x1000000u

class USER_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri0_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var usri1_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri1_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri1_password_age: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var usri1_priv: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var usri1_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var usri1_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var usri1_flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var usri1_script_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class USER_INFO_10(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var usri10_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri10_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri10_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var usri10_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class USER_INFO_1003(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1003_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1005(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1005_priv: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1006(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1006_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1007(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1007_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1008(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1008_flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1009(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1009_script_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1010(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1010_auth_flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1011(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1011_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1012(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1012_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1013(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1013_parms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1014(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1014_workstations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1017(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1017_acct_expires: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1018(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1018_max_storage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1020(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usri1020_units_per_week: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usri1020_logon_hours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class USER_INFO_1023(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1023_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1024(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1024_country_code: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1025(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1025_code_page: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1051(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usri1051_primary_group_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_INFO_1052(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1052_profile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_1053(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usri1053_home_dir_drive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_INFO_11(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var usri11_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri11_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri11_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var usri11_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var usri11_priv: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var usri11_auth_flags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var usri11_password_age: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var usri11_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var usri11_parms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var usri11_last_logon: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var usri11_last_logoff: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var usri11_bad_pw_count: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var usri11_num_logons: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var usri11_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var usri11_country_code: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var usri11_workstations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var usri11_max_storage: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var usri11_units_per_week: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var usri11_logon_hours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var usri11_code_page: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

class USER_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var usri2_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri2_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri2_password_age: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var usri2_priv: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var usri2_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var usri2_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var usri2_flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var usri2_script_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var usri2_auth_flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var usri2_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var usri2_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var usri2_parms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var usri2_workstations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var usri2_last_logon: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var usri2_last_logoff: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var usri2_acct_expires: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var usri2_max_storage: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var usri2_units_per_week: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var usri2_logon_hours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var usri2_bad_pw_count: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var usri2_num_logons: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var usri2_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var usri2_country_code: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var usri2_code_page: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
}

class USER_INFO_20(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var usri20_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri20_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri20_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var usri20_flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var usri20_user_id: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class USER_INFO_21(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val usri21_password: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class USER_INFO_22(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var usri22_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val usri22_password: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var usri22_password_age: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var usri22_priv: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var usri22_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var usri22_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var usri22_flags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var usri22_script_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var usri22_auth_flags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var usri22_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var usri22_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var usri22_parms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var usri22_workstations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var usri22_last_logon: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var usri22_last_logoff: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var usri22_acct_expires: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var usri22_max_storage: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var usri22_units_per_week: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var usri22_logon_hours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var usri22_bad_pw_count: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var usri22_num_logons: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var usri22_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var usri22_country_code: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var usri22_code_page: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
}

class USER_INFO_23(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var usri23_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri23_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri23_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var usri23_flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var usri23_user_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class USER_INFO_24(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var usri24_internet_identity: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var usri24_flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var usri24_internet_provider_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri24_internet_principal_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var usri24_user_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class USER_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var usri3_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri3_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri3_password_age: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var usri3_priv: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var usri3_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var usri3_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var usri3_flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var usri3_script_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var usri3_auth_flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var usri3_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var usri3_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var usri3_parms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var usri3_workstations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var usri3_last_logon: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var usri3_last_logoff: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var usri3_acct_expires: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var usri3_max_storage: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var usri3_units_per_week: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var usri3_logon_hours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var usri3_bad_pw_count: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var usri3_num_logons: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var usri3_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var usri3_country_code: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var usri3_code_page: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var usri3_user_id: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var usri3_primary_group_id: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var usri3_profile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var usri3_home_dir_drive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var usri3_password_expired: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
}

class USER_INFO_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var usri4_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usri4_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var usri4_password_age: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var usri4_priv: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var usri4_home_dir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var usri4_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var usri4_flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var usri4_script_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var usri4_auth_flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var usri4_full_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var usri4_usr_comment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var usri4_parms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var usri4_workstations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var usri4_last_logon: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var usri4_last_logoff: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var usri4_acct_expires: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var usri4_max_storage: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var usri4_units_per_week: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var usri4_logon_hours: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var usri4_bad_pw_count: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var usri4_num_logons: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var usri4_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var usri4_country_code: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var usri4_code_page: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var usri4_user_sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var usri4_primary_group_id: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var usri4_profile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var usri4_home_dir_drive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var usri4_password_expired: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
}

class USER_MODALS_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var usrmod0_min_passwd_len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usrmod0_max_passwd_age: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var usrmod0_min_passwd_age: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var usrmod0_force_logoff: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var usrmod0_password_hist_len: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class USER_MODALS_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usrmod1_role: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usrmod1_primary: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class USER_MODALS_INFO_1001(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usrmod1001_min_passwd_len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_MODALS_INFO_1002(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usrmod1002_max_passwd_age: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_MODALS_INFO_1003(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usrmod1003_min_passwd_age: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_MODALS_INFO_1004(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usrmod1004_force_logoff: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_MODALS_INFO_1005(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usrmod1005_password_hist_len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_MODALS_INFO_1006(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var usrmod1006_role: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USER_MODALS_INFO_1007(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var usrmod1007_primary: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USER_MODALS_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usrmod2_domain_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var usrmod2_domain_id: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class USER_MODALS_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var usrmod3_lockout_duration: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usrmod3_lockout_observation_window: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var usrmod3_lockout_threshold: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias USER_MODALS_ROLES = UInt

const val UAS_ROLE_STANDALONE: UInt = 0x0u

const val UAS_ROLE_MEMBER: UInt = 0x1u

const val UAS_ROLE_BACKUP: UInt = 0x2u

const val UAS_ROLE_PRIMARY: UInt = 0x3u

class USER_OTHER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var alrtus_errcode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var alrtus_numstrings: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias USER_PRIV = UInt

const val USER_PRIV_GUEST: UInt = 0x0u

const val USER_PRIV_USER: UInt = 0x1u

const val USER_PRIV_ADMIN: UInt = 0x2u

class USE_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ui0_local: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ui0_remote: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class USE_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ui1_local: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ui1_remote: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ui1_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ui1_status: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ui1_asg_type: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ui1_refcount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ui1_usecount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class USE_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ui2_local: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ui2_remote: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ui2_password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ui2_status: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ui2_asg_type: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ui2_refcount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ui2_usecount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ui2_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ui2_domainname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class USE_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val ui3_ui2: USE_INFO_2 get() = memberAt(0L)
    var ui3_flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class USE_INFO_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val ui4_ui3: USE_INFO_3 get() = memberAt(0L)
    var ui4_auth_identity_length: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ui4_auth_identity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class USE_INFO_5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val ui4_ui3: USE_INFO_3 get() = memberAt(0L)
    var ui4_auth_identity_length: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ui4_auth_identity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ui5_security_descriptor_length: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ui5_security_descriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ui5_use_options_length: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ui5_use_options: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias USE_INFO_ASG_TYPE = UInt

const val USE_WILDCARD: UInt = 0xffffffffu

const val USE_DISKDEV: UInt = 0x0u

const val USE_SPOOLDEV: UInt = 0x1u

const val USE_IPC: UInt = 0x3u

class USE_OPTION_BLOCK_NTLM_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UShort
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

class USE_OPTION_DEFERRED_CONNECTION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UShort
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

class USE_OPTION_GENERIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UShort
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

class USE_OPTION_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class USE_OPTION_TRANSPORT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UShort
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

class WKSTA_INFO_100(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var wki100_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wki100_computername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wki100_langroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wki100_ver_major: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wki100_ver_minor: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WKSTA_INFO_101(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wki101_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wki101_computername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wki101_langroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wki101_ver_major: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wki101_ver_minor: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wki101_lanroot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WKSTA_INFO_1010(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1010_char_wait: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1011(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1011_collection_time: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1012(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1012_maximum_collection_count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1013(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1013_keep_conn: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1018(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1018_sess_timeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_102(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var wki102_platform_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wki102_computername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wki102_langroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wki102_ver_major: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wki102_ver_minor: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wki102_lanroot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var wki102_logged_on_users: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class WKSTA_INFO_1023(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1023_siz_char_buf: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1027(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1027_errlog_sz: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1028(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1028_print_buf_time: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1032(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1032_wrk_heuristics: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1033(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1033_max_threads: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1041(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1041_lock_quota: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1042(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1042_lock_increment: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1043(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1043_lock_maximum: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1044(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1044_pipe_increment: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1045(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1045_pipe_maximum: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1046(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1046_dormant_file_limit: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1047(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1047_cache_file_timeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_1048(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1048_use_opportunistic_locking: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1049(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1049_use_unlock_behind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1050(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1050_use_close_behind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1051(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1051_buf_named_pipes: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1052(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1052_use_lock_read_unlock: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1053(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1053_utilize_nt_caching: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1054(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1054_use_raw_read: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1055(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1055_use_raw_write: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1056(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1056_use_write_raw_data: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1057(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1057_use_encryption: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1058(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1058_buf_files_deny_write: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1059(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1059_buf_read_only_files: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1060(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1060_force_core_create_mode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1061(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1061_use_512_byte_max_transfer: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WKSTA_INFO_1062(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var wki1062_read_ahead_throughput: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WKSTA_INFO_302(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var wki302_char_wait: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wki302_collection_time: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wki302_maximum_collection_count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wki302_keep_conn: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wki302_keep_search: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wki302_max_cmds: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wki302_num_work_buf: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wki302_siz_work_buf: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wki302_max_wrk_cache: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wki302_sess_timeout: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wki302_siz_error: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wki302_num_alerts: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var wki302_num_services: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var wki302_errlog_sz: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wki302_print_buf_time: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wki302_num_char_buf: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wki302_siz_char_buf: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var wki302_wrk_heuristics: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var wki302_mailslots: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var wki302_num_dgram_buf: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
}

class WKSTA_INFO_402(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var wki402_char_wait: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wki402_collection_time: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wki402_maximum_collection_count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wki402_keep_conn: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wki402_keep_search: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wki402_max_cmds: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wki402_num_work_buf: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wki402_siz_work_buf: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wki402_max_wrk_cache: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wki402_sess_timeout: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wki402_siz_error: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wki402_num_alerts: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var wki402_num_services: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var wki402_errlog_sz: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wki402_print_buf_time: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wki402_num_char_buf: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wki402_siz_char_buf: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var wki402_wrk_heuristics: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var wki402_mailslots: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var wki402_num_dgram_buf: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var wki402_max_threads: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class WKSTA_INFO_502(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    var wki502_char_wait: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wki502_collection_time: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wki502_maximum_collection_count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wki502_keep_conn: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wki502_max_cmds: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wki502_sess_timeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var wki502_siz_char_buf: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wki502_max_threads: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wki502_lock_quota: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wki502_lock_increment: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wki502_lock_maximum: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wki502_pipe_increment: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var wki502_pipe_maximum: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var wki502_cache_file_timeout: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wki502_dormant_file_limit: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var wki502_read_ahead_throughput: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wki502_num_mailslot_buffers: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var wki502_num_srv_announce_buffers: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var wki502_max_illegal_datagram_events: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var wki502_illegal_datagram_event_reset_frequency: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var wki502_log_election_packets: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var wki502_use_opportunistic_locking: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var wki502_use_unlock_behind: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var wki502_use_close_behind: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var wki502_buf_named_pipes: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var wki502_use_lock_read_unlock: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var wki502_utilize_nt_caching: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var wki502_use_raw_read: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var wki502_use_raw_write: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var wki502_use_write_raw_data: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var wki502_use_encryption: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var wki502_buf_files_deny_write: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var wki502_buf_read_only_files: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var wki502_force_core_create_mode: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var wki502_use_512_byte_max_transfer: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
}

class WKSTA_TRANSPORT_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var wkti0_quality_of_service: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wkti0_number_of_vcs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wkti0_transport_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wkti0_transport_address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wkti0_wan_ish: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class WKSTA_USER_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var wkui0_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class WKSTA_USER_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var wkui1_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wkui1_logon_domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wkui1_oth_domains: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wkui1_logon_server: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WKSTA_USER_INFO_1101(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var wkui1101_oth_domains: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

