@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.qos

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(31)

class ADDRESS_LIST_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MediaType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AddressList: windows.win32.networkmanagement.ndis.NETWORK_ADDRESS_LIST get() = memberAt(4L)
}

class AD_GENERAL_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var IntServAwareHopCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PathBandwidthEstimate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MinimumLatency: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PathMTU: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class AD_GUARANTEED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var CTotal: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DTotal: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CSum: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DSum: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

const val QOS_MAX_OBJECT_STRING_LENGTH: UInt = 0x100u

const val QOS_TRAFFIC_GENERAL_ID_BASE: UInt = 0xfa0u

const val SERVICETYPE_NOTRAFFIC: UInt = 0x0u

const val SERVICETYPE_BESTEFFORT: UInt = 0x1u

const val SERVICETYPE_CONTROLLEDLOAD: UInt = 0x2u

const val SERVICETYPE_GUARANTEED: UInt = 0x3u

const val SERVICETYPE_NETWORK_UNAVAILABLE: UInt = 0x4u

const val SERVICETYPE_GENERAL_INFORMATION: UInt = 0x5u

const val SERVICETYPE_NOCHANGE: UInt = 0x6u

const val SERVICETYPE_NONCONFORMING: UInt = 0x9u

const val SERVICETYPE_NETWORK_CONTROL: UInt = 0xau

const val SERVICETYPE_QUALITATIVE: UInt = 0xdu

const val SERVICE_BESTEFFORT: UInt = 0x80010000u

const val SERVICE_CONTROLLEDLOAD: UInt = 0x80020000u

const val SERVICE_GUARANTEED: UInt = 0x80040000u

const val SERVICE_QUALITATIVE: UInt = 0x80200000u

const val SERVICE_NO_TRAFFIC_CONTROL: UInt = 0x81000000u

const val SERVICE_NO_QOS_SIGNALING: UInt = 0x40000000u

const val QOS_NOT_SPECIFIED: UInt = 0xffffffffu

const val POSITIVE_INFINITY_RATE: UInt = 0xfffffffeu

const val QOS_GENERAL_ID_BASE: UInt = 0x7d0u

const val TC_NONCONF_BORROW: UInt = 0x0u

const val TC_NONCONF_SHAPE: UInt = 0x1u

const val TC_NONCONF_DISCARD: UInt = 0x2u

const val TC_NONCONF_BORROW_PLUS: UInt = 0x3u

const val CURRENT_TCI_VERSION: UInt = 0x2u

const val TC_NOTIFY_IFC_UP: UInt = 0x1u

const val TC_NOTIFY_IFC_CLOSE: UInt = 0x2u

const val TC_NOTIFY_IFC_CHANGE: UInt = 0x3u

const val TC_NOTIFY_PARAM_CHANGED: UInt = 0x4u

const val TC_NOTIFY_FLOW_CLOSE: UInt = 0x5u

const val MAX_STRING_LENGTH: UInt = 0x100u

const val QOS_OUTGOING_DEFAULT_MINIMUM_BANDWIDTH: UInt = 0xffffffffu

const val QOS_QUERYFLOW_FRESH: UInt = 0x1u

const val QOS_NON_ADAPTIVE_FLOW: UInt = 0x2u

const val RSVP_OBJECT_ID_BASE: UInt = 0x3e8u

const val RSVP_DEFAULT_STYLE: UInt = 0x0u

const val RSVP_WILDCARD_STYLE: UInt = 0x1u

const val RSVP_FIXED_FILTER_STYLE: UInt = 0x2u

const val RSVP_SHARED_EXPLICIT_STYLE: UInt = 0x3u

const val AD_FLAG_BREAK_BIT: UInt = 0x1u

const val mIOC_IN: UInt = 0x80000000u

const val mIOC_OUT: UInt = 0x40000000u

const val mIOC_VENDOR: UInt = 0x4000000u

const val mCOMPANY: UInt = 0x18000000u

const val ioctl_code: UInt = 0x1u

const val QOSSPBASE: UInt = 0xc350u

const val ALLOWED_TO_SEND_DATA: UInt = 0xc351u

const val ABLE_TO_RECV_RSVP: UInt = 0xc352u

const val LINE_RATE: UInt = 0xc353u

const val LOCAL_TRAFFIC_CONTROL: UInt = 0xc354u

const val LOCAL_QOSABILITY: UInt = 0xc355u

const val END_TO_END_QOSABILITY: UInt = 0xc356u

const val INFO_NOT_AVAILABLE: UInt = 0xffffffffu

const val ANY_DEST_ADDR: UInt = 0xffffffffu

const val MODERATELY_DELAY_SENSITIVE: UInt = 0xfffffffdu

const val HIGHLY_DELAY_SENSITIVE: UInt = 0xfffffffeu

const val QOSSP_ERR_BASE: UInt = 0xdac0u

const val GQOS_NO_ERRORCODE: UInt = 0x0u

const val GQOS_NO_ERRORVALUE: UInt = 0x0u

const val GQOS_ERRORCODE_UNKNOWN: UInt = 0xffffffffu

const val GQOS_ERRORVALUE_UNKNOWN: UInt = 0xffffffffu

const val GQOS_NET_ADMISSION: UInt = 0xdb24u

const val GQOS_NET_POLICY: UInt = 0xdb88u

const val GQOS_RSVP: UInt = 0xdbecu

const val GQOS_API: UInt = 0xdc50u

const val GQOS_KERNEL_TC_SYS: UInt = 0xdcb4u

const val GQOS_RSVP_SYS: UInt = 0xdd18u

const val GQOS_KERNEL_TC: UInt = 0xdd7cu

const val PE_TYPE_APPID: UInt = 0x3u

const val PE_ATTRIB_TYPE_POLICY_LOCATOR: UInt = 0x1u

const val POLICY_LOCATOR_SUB_TYPE_ASCII_DN: UInt = 0x1u

const val POLICY_LOCATOR_SUB_TYPE_UNICODE_DN: UInt = 0x2u

const val POLICY_LOCATOR_SUB_TYPE_ASCII_DN_ENC: UInt = 0x3u

const val POLICY_LOCATOR_SUB_TYPE_UNICODE_DN_ENC: UInt = 0x4u

const val PE_ATTRIB_TYPE_CREDENTIAL: UInt = 0x2u

const val CREDENTIAL_SUB_TYPE_ASCII_ID: UInt = 0x1u

const val CREDENTIAL_SUB_TYPE_UNICODE_ID: UInt = 0x2u

const val CREDENTIAL_SUB_TYPE_KERBEROS_TKT: UInt = 0x3u

const val CREDENTIAL_SUB_TYPE_X509_V3_CERT: UInt = 0x4u

const val CREDENTIAL_SUB_TYPE_PGP_CERT: UInt = 0x5u

const val TCBASE: UInt = 0x1d4cu

const val ERROR_INCOMPATIBLE_TCI_VERSION: UInt = 0x1d4du

const val ERROR_INVALID_SERVICE_TYPE: UInt = 0x1d4eu

const val ERROR_INVALID_TOKEN_RATE: UInt = 0x1d4fu

const val ERROR_INVALID_PEAK_RATE: UInt = 0x1d50u

const val ERROR_INVALID_SD_MODE: UInt = 0x1d51u

const val ERROR_INVALID_QOS_PRIORITY: UInt = 0x1d52u

const val ERROR_INVALID_TRAFFIC_CLASS: UInt = 0x1d53u

const val ERROR_INVALID_ADDRESS_TYPE: UInt = 0x1d54u

const val ERROR_DUPLICATE_FILTER: UInt = 0x1d55u

const val ERROR_FILTER_CONFLICT: UInt = 0x1d56u

const val ERROR_ADDRESS_TYPE_NOT_SUPPORTED: UInt = 0x1d57u

const val ERROR_TC_SUPPORTED_OBJECTS_EXIST: UInt = 0x1d58u

const val ERROR_INCOMPATABLE_QOS: UInt = 0x1d59u

const val ERROR_TC_NOT_SUPPORTED: UInt = 0x1d5au

const val ERROR_TC_OBJECT_LENGTH_INVALID: UInt = 0x1d5bu

const val ERROR_INVALID_FLOW_MODE: UInt = 0x1d5cu

const val ERROR_INVALID_DIFFSERV_FLOW: UInt = 0x1d5du

const val ERROR_DS_MAPPING_EXISTS: UInt = 0x1d5eu

const val ERROR_INVALID_SHAPE_RATE: UInt = 0x1d5fu

const val ERROR_INVALID_DS_CLASS: UInt = 0x1d60u

const val ERROR_TOO_MANY_CLIENTS: UInt = 0x1d61u

val GUID_QOS_REMAINING_BANDWIDTH: CValue<GUID> get() = guidOf(0xc4c51720u, 0x40ecu, 0x11d1u, 0x2c9100aa00574915uL)

val GUID_QOS_BESTEFFORT_BANDWIDTH: CValue<GUID> get() = guidOf(0xed885290u, 0x40ecu, 0x11d1u, 0x2c9100aa00574915uL)

val GUID_QOS_LATENCY: CValue<GUID> get() = guidOf(0xfc408ef0u, 0x40ecu, 0x11d1u, 0x2c9100aa00574915uL)

val GUID_QOS_FLOW_COUNT: CValue<GUID> get() = guidOf(0x1147f880u, 0x40edu, 0x11d1u, 0x2c9100aa00574915uL)

val GUID_QOS_NON_BESTEFFORT_LIMIT: CValue<GUID> get() = guidOf(0x185c44e0u, 0x40edu, 0x11d1u, 0x2c9100aa00574915uL)

val GUID_QOS_MAX_OUTSTANDING_SENDS: CValue<GUID> get() = guidOf(0x161ffa86u, 0x6120u, 0x11d1u, 0x2c9100aa00574915uL)

val GUID_QOS_STATISTICS_BUFFER: CValue<GUID> get() = guidOf(0xbb2c0980u, 0xe900u, 0x11d1u, 0xb07e0080c71382bfuL)

val GUID_QOS_FLOW_MODE: CValue<GUID> get() = guidOf(0x5c82290au, 0x515au, 0x11d2u, 0x8e5800c04fc9bfcbuL)

val GUID_QOS_ISSLOW_FLOW: CValue<GUID> get() = guidOf(0xabf273a4u, 0xee07u, 0x11d2u, 0xbe1b00a0c99ee63buL)

val GUID_QOS_TIMER_RESOLUTION: CValue<GUID> get() = guidOf(0xba10cc88u, 0xf13eu, 0x11d2u, 0xbe1b00a0c99ee63buL)

val GUID_QOS_FLOW_IP_CONFORMING: CValue<GUID> get() = guidOf(0x7f99a8bu, 0xfcd2u, 0x11d2u, 0xbe1e00a0c99ee63buL)

val GUID_QOS_FLOW_IP_NONCONFORMING: CValue<GUID> get() = guidOf(0x87a5987u, 0xfcd2u, 0x11d2u, 0xbe1e00a0c99ee63buL)

val GUID_QOS_FLOW_8021P_CONFORMING: CValue<GUID> get() = guidOf(0x8c1e013u, 0xfcd2u, 0x11d2u, 0xbe1e00a0c99ee63buL)

val GUID_QOS_FLOW_8021P_NONCONFORMING: CValue<GUID> get() = guidOf(0x9023f91u, 0xfcd2u, 0x11d2u, 0xbe1e00a0c99ee63buL)

val GUID_QOS_ENABLE_AVG_STATS: CValue<GUID> get() = guidOf(0xbafb6d11u, 0x27c4u, 0x4801u, 0xa46fef8080c188c8uL)

val GUID_QOS_ENABLE_WINDOW_ADJUSTMENT: CValue<GUID> get() = guidOf(0xaa966725u, 0xd3e9u, 0x4c55u, 0xb3352a00279a1e64uL)

const val FSCTL_TCP_BASE: UInt = 0x12u

const val DD_TCP_DEVICE_NAME: String = "\\Device\\Tcp"

const val IF_MIB_STATS_ID: UInt = 0x1u

const val IP_MIB_STATS_ID: UInt = 0x1u

const val IP_MIB_ADDRTABLE_ENTRY_ID: UInt = 0x102u

const val IP_INTFC_INFO_ID: UInt = 0x103u

const val MAX_PHYSADDR_SIZE: UInt = 0x8u

const val SIPAEV_PREBOOT_CERT: UInt = 0x0u

const val SIPAEV_POST_CODE: UInt = 0x1u

const val SIPAEV_UNUSED: UInt = 0x2u

const val SIPAEV_NO_ACTION: UInt = 0x3u

const val SIPAEV_SEPARATOR: UInt = 0x4u

const val SIPAEV_ACTION: UInt = 0x5u

const val SIPAEV_EVENT_TAG: UInt = 0x6u

const val SIPAEV_S_CRTM_CONTENTS: UInt = 0x7u

const val SIPAEV_S_CRTM_VERSION: UInt = 0x8u

const val SIPAEV_CPU_MICROCODE: UInt = 0x9u

const val SIPAEV_PLATFORM_CONFIG_FLAGS: UInt = 0xau

const val SIPAEV_TABLE_OF_DEVICES: UInt = 0xbu

const val SIPAEV_COMPACT_HASH: UInt = 0xcu

const val SIPAEV_IPL: UInt = 0xdu

const val SIPAEV_IPL_PARTITION_DATA: UInt = 0xeu

const val SIPAEV_NONHOST_CODE: UInt = 0xfu

const val SIPAEV_NONHOST_CONFIG: UInt = 0x10u

const val SIPAEV_NONHOST_INFO: UInt = 0x11u

const val SIPAEV_OMIT_BOOT_DEVICE_EVENTS: UInt = 0x12u

const val SIPAEV_EFI_EVENT_BASE: UInt = 0x80000000u

const val SIPAEV_EFI_VARIABLE_DRIVER_CONFIG: UInt = 0x80000001u

const val SIPAEV_EFI_VARIABLE_BOOT: UInt = 0x80000002u

const val SIPAEV_EFI_BOOT_SERVICES_APPLICATION: UInt = 0x80000003u

const val SIPAEV_EFI_BOOT_SERVICES_DRIVER: UInt = 0x80000004u

const val SIPAEV_EFI_RUNTIME_SERVICES_DRIVER: UInt = 0x80000005u

const val SIPAEV_EFI_GPT_EVENT: UInt = 0x80000006u

const val SIPAEV_EFI_ACTION: UInt = 0x80000007u

const val SIPAEV_EFI_PLATFORM_FIRMWARE_BLOB: UInt = 0x80000008u

const val SIPAEV_EFI_HANDOFF_TABLES: UInt = 0x80000009u

const val SIPAEV_EFI_PLATFORM_FIRMWARE_BLOB2: UInt = 0x8000000au

const val SIPAEV_EFI_HANDOFF_TABLES2: UInt = 0x8000000bu

const val SIPAEV_EFI_VARIABLE_BOOT2: UInt = 0x8000000cu

const val SIPAEV_EFI_HCRTM_EVENT: UInt = 0x80000010u

const val SIPAEV_EFI_VARIABLE_AUTHORITY: UInt = 0x800000e0u

const val SIPAEV_EFI_SPDM_FIRMWARE_BLOB: UInt = 0x800000e1u

const val SIPAEV_EFI_SPDM_FIRMWARE_CONFIG: UInt = 0x800000e2u

const val SIPAEV_TXT_EVENT_BASE: UInt = 0x400u

const val SIPAEV_TXT_PCR_MAPPING: UInt = 0x401u

const val SIPAEV_TXT_HASH_START: UInt = 0x402u

const val SIPAEV_TXT_COMBINED_HASH: UInt = 0x403u

const val SIPAEV_TXT_MLE_HASH: UInt = 0x404u

const val SIPAEV_TXT_BIOSAC_REG_DATA: UInt = 0x40au

const val SIPAEV_TXT_CPU_SCRTM_STAT: UInt = 0x40bu

const val SIPAEV_TXT_LCP_CONTROL_HASH: UInt = 0x40cu

const val SIPAEV_TXT_ELEMENTS_HASH: UInt = 0x40du

const val SIPAEV_TXT_STM_HASH: UInt = 0x40eu

const val SIPAEV_TXT_OSSINITDATA_CAP_HASH: UInt = 0x40fu

const val SIPAEV_TXT_SINIT_PUBKEY_HASH: UInt = 0x410u

const val SIPAEV_TXT_LCP_HASH: UInt = 0x411u

const val SIPAEV_TXT_LCP_DETAILS_HASH: UInt = 0x412u

const val SIPAEV_TXT_LCP_AUTHORITIES_HASH: UInt = 0x413u

const val SIPAEV_TXT_NV_INFO_HASH: UInt = 0x414u

const val SIPAEV_TXT_COLD_BOOT_BIOS_HASH: UInt = 0x415u

const val SIPAEV_TXT_KM_HASH: UInt = 0x416u

const val SIPAEV_TXT_BPM_HASH: UInt = 0x417u

const val SIPAEV_TXT_KM_INFO_HASH: UInt = 0x418u

const val SIPAEV_TXT_BPM_INFO_HASH: UInt = 0x419u

const val SIPAEV_TXT_BOOT_POL_HASH: UInt = 0x41au

const val SIPAEV_TXT_RANDOM_VALUE: UInt = 0x4feu

const val SIPAEV_TXT_CAP_VALUE: UInt = 0x4ffu

const val SIPAEV_AMD_SL_EVENT_BASE: UInt = 0x8000u

const val SIPAEV_AMD_SL_LOAD: UInt = 0x8001u

const val SIPAEV_AMD_SL_PSP_FW_SPLT: UInt = 0x8002u

const val SIPAEV_AMD_SL_TSME_RB_FUSE: UInt = 0x8003u

const val SIPAEV_AMD_SL_PUB_KEY: UInt = 0x8004u

const val SIPAEV_AMD_SL_SVN: UInt = 0x8005u

const val SIPAEV_AMD_SL_LOAD_1: UInt = 0x8006u

const val SIPAEV_AMD_SL_SEPARATOR: UInt = 0x8007u

const val SIPAEV_AMD_NO_ACTION: UInt = 0x3u

const val SIPAEV_AMD_BASE_2: UInt = 0x8200u

const val SIPAEV_AMD_SPL_TABLE_ROM: UInt = 0x8201u

const val SIPAEV_AMD_PSP_BL_STAGE_1: UInt = 0x8202u

const val SIPAEV_AMD_PSP_KEYDB: UInt = 0x8203u

const val SIPAEV_AMD_SPL_TABLE_FW: UInt = 0x8204u

const val SIPAEV_AMD_PSP_BL_STAGE_2: UInt = 0x8205u

const val SIPAEV_AMD_PSP_L0_SEC_POL: UInt = 0x8206u

const val SIPAEV_AMD_PMFW0: UInt = 0x8207u

const val SIPAEV_AMD_MP2_CONFIG: UInt = 0x8208u

const val SIPAEV_AMD_MP2_FW: UInt = 0x8209u

const val SIPAEV_AMD_ABL_1: UInt = 0x820au

const val SIPAEV_AMD_ABL_2: UInt = 0x820bu

const val SIPAEV_AMD_ABL_3: UInt = 0x820cu

const val SIPAEV_AMD_ABL_4: UInt = 0x820du

const val SIPAEV_AMD_ABL_5: UInt = 0x820eu

const val SIPAEV_AMD_ABL_6: UInt = 0x820fu

const val SIPAEV_AMD_ABL_7: UInt = 0x8210u

const val SIPAEV_AMD_ABL_8: UInt = 0x8211u

const val SIPAEV_AMD_ABL_9: UInt = 0x8212u

const val SIPAEV_AMD_ABL_10: UInt = 0x8213u

const val SIPAEV_AMD_ABL_11: UInt = 0x8214u

const val SIPAEV_AMD_ABL_12: UInt = 0x8215u

const val SIPAEV_AMD_ABL_13: UInt = 0x8216u

const val SIPAEV_AMD_ABL_14: UInt = 0x8217u

const val SIPAEV_AMD_ABL_15: UInt = 0x8218u

const val SIPAEV_AMD_ABL_16: UInt = 0x8219u

const val SIPAEV_AMD_ABL_17: UInt = 0x821au

const val SIPAEV_AMD_ABL_18: UInt = 0x821bu

const val SIPAEV_AMD_ABL_19: UInt = 0x821cu

const val SIPAEV_AMD_ABL_20: UInt = 0x821du

const val SIPAEV_AMD_ABL_21: UInt = 0x821eu

const val SIPAEV_AMD_ABL_22: UInt = 0x821fu

const val SIPAEV_AMD_ABL_23: UInt = 0x8220u

const val SIPAEV_AMD_ABL_24: UInt = 0x8221u

const val SIPAEV_AMD_ABL_25: UInt = 0x8222u

const val SIPAEV_AMD_ABL_26: UInt = 0x8223u

const val SIPAEV_AMD_ABL_27: UInt = 0x8224u

const val SIPAEV_AMD_ABL_28: UInt = 0x8225u

const val SIPAEV_AMD_ABL_29: UInt = 0x8226u

const val SIPAEV_AMD_ABL_30: UInt = 0x8227u

const val SIPAEV_AMD_ABL_31: UInt = 0x8228u

const val SIPAEV_AMD_ABL_32: UInt = 0x8229u

const val SIPAEV_AMD_ABL_33: UInt = 0x822au

const val SIPAEV_AMD_ABL_34: UInt = 0x822bu

const val SIPAEV_AMD_ABL_35: UInt = 0x822cu

const val SIPAEV_AMD_ABL_36: UInt = 0x822du

const val SIPAEV_AMD_ABL_37: UInt = 0x822eu

const val SIPAEV_AMD_ABL_38: UInt = 0x822fu

const val SIPAEV_AMD_ABL_39: UInt = 0x8230u

const val SIPAEV_AMD_ABL_40: UInt = 0x8231u

const val SIPAEV_AMD_ABL_41: UInt = 0x8232u

const val SIPAEV_AMD_ABL_42: UInt = 0x8233u

const val SIPAEV_AMD_ABL_43: UInt = 0x8234u

const val SIPAEV_AMD_ABL_44: UInt = 0x8235u

const val SIPAEV_AMD_ABL_45: UInt = 0x8236u

const val SIPAEV_AMD_ABL_46: UInt = 0x8237u

const val SIPAEV_AMD_ABL_47: UInt = 0x8238u

const val SIPAEV_AMD_ABL_48: UInt = 0x8239u

const val SIPAEV_AMD_MID_SMU: UInt = 0x823au

const val SIPAEV_AMD_PM_FW1: UInt = 0x823bu

const val SIPAEV_AMD_VBL_1: UInt = 0x823cu

const val SIPAEV_AMD_VBL_2: UInt = 0x823du

const val SIPAEV_AMD_VBL_3: UInt = 0x823eu

const val SIPAEV_AMD_VBL_4: UInt = 0x823fu

const val SIPAEV_AMD_VBL_5: UInt = 0x8240u

const val SIPAEV_AMD_VBL_6: UInt = 0x8241u

const val SIPAEV_AMD_VBL_7: UInt = 0x8242u

const val SIPAEV_AMD_VBL_8: UInt = 0x8243u

const val SIPAEV_AMD_VBL_9: UInt = 0x8244u

const val SIPAEV_AMD_VBL_10: UInt = 0x8245u

const val SIPAEV_AMD_PSP_L1_SEC_POL: UInt = 0x8246u

const val SIPAEV_AMD_IP_DISCOVERY: UInt = 0x8247u

const val SIPAEV_AMD_SYS_DRV: UInt = 0x8248u

const val SIPAEV_AMD_TOS: UInt = 0x8249u

const val SIPAEV_AMD_PSP_TOS_KEYDB: UInt = 0x824au

const val SIPAEV_AMD_ABL_TOC: UInt = 0x824bu

const val SIPAEV_AMD_PMU1_DATA: UInt = 0x824cu

const val SIPAEV_AMD_PMU2_DATA: UInt = 0x824du

const val SIPAEV_AMD_PMU1: UInt = 0x824eu

const val SIPAEV_AMD_PMU2: UInt = 0x824fu

const val SIPAEV_AMD_MPIO_FW: UInt = 0x8250u

const val SIPAEV_AMD_MP5: UInt = 0x8251u

const val SIPAEV_AMD_MPCCX: UInt = 0x8252u

const val SIPAEV_AMD_GMI3: UInt = 0x8253u

const val SIPAEV_AMD_TPMLITE: UInt = 0x8254u

const val SIPAEV_AMD_PSP_SPIROM_CONFIG: UInt = 0x8255u

const val SIPAEV_AMD_PSP_DF_RIB_TOC: UInt = 0x8256u

const val SIPAEV_AMD_PSP_DF_RIB0: UInt = 0x8257u

const val SIPAEV_AMD_PSP_DF_RIB1: UInt = 0x8258u

const val SIPAEV_AMD_PSP_DF_RIB2: UInt = 0x8259u

const val SIPAEV_AMD_PSP_DF_RIB3: UInt = 0x825au

const val SIPAEV_AMD_PSP_DF_RIB4: UInt = 0x825bu

const val SIPAEV_AMD_PSP_DF_RIB5: UInt = 0x825cu

const val SIPAEV_AMD_PSP_DF_RIB6: UInt = 0x825du

const val SIPAEV_AMD_PSP_DF_RIB7: UInt = 0x825eu

const val SIPAEV_AMD_PSP_DF_RIB8: UInt = 0x825fu

const val SIPAEV_AMD_PSP_DF_RIB9: UInt = 0x8260u

const val SIPAEV_AMD_PSP_DF_RIB10: UInt = 0x8261u

const val SIPAEV_AMD_PSP_DF_RIB11: UInt = 0x8262u

const val SIPAEV_AMD_PSP_DF_RIB12: UInt = 0x8263u

const val SIPAEV_AMD_PSP_DF_RIB13: UInt = 0x8264u

const val SIPAEV_AMD_PSP_DF_RIB14: UInt = 0x8265u

const val SIPAEV_AMD_PSP_DF_RIB15: UInt = 0x8266u

const val SIPAEV_AMD_SECURE_DEBUG_UNLOCK: UInt = 0x8267u

const val SIPAEV_AMD_PROMONTORY_21: UInt = 0x8268u

const val SIPAEV_AMD_MPIO_E32_PHY_FW: UInt = 0x8269u

const val SIPAEV_AMD_MPIO_C20_PHY_FW: UInt = 0x826au

const val SIPAEV_AMD_PMU3_DATA: UInt = 0x826bu

const val SIPAEV_AMD_PMU4_DATA: UInt = 0x826cu

const val SIPAEV_AMD_PMU5_DATA: UInt = 0x826du

const val SIPAEV_AMD_PMU6_DATA: UInt = 0x826eu

const val SIPAEV_AMD_PMU7_DATA: UInt = 0x826fu

const val SIPAEV_AMD_PMU8_DATA: UInt = 0x8270u

const val SIPAEV_AMD_PMU9_DATA: UInt = 0x8271u

const val SIPAEV_AMD_PMU10_DATA: UInt = 0x8272u

const val SIPAEV_AMD_PMU11_DATA: UInt = 0x8273u

const val SIPAEV_AMD_PMU12_DATA: UInt = 0x8274u

const val SIPAEV_AMD_PMU13_DATA: UInt = 0x8275u

const val SIPAEV_AMD_PMU14_DATA: UInt = 0x8276u

const val SIPAEV_AMD_PMU15_DATA: UInt = 0x8277u

const val SIPAEV_AMD_PMU3: UInt = 0x8278u

const val SIPAEV_AMD_PMU4: UInt = 0x8279u

const val SIPAEV_AMD_PMU5: UInt = 0x827au

const val SIPAEV_AMD_PMU6: UInt = 0x827bu

const val SIPAEV_AMD_PMU7: UInt = 0x827cu

const val SIPAEV_AMD_PMU8: UInt = 0x827du

const val SIPAEV_AMD_PMU9: UInt = 0x827eu

const val SIPAEV_AMD_PMU10: UInt = 0x827fu

const val SIPAEV_AMD_PMU11: UInt = 0x8280u

const val SIPAEV_AMD_PMU12: UInt = 0x8281u

const val SIPAEV_AMD_PMU13: UInt = 0x8282u

const val SIPAEV_AMD_PMU14: UInt = 0x8283u

const val SIPAEV_AMD_PMU15: UInt = 0x8284u

const val SIPAEV_AMD_MINIZSC_MSMU: UInt = 0x8285u

const val SIPAEV_AMD_DMCU_ERAM: UInt = 0x8286u

const val SIPAEV_AMD_DMCU_ISR: UInt = 0x8287u

const val SIPAEV_AMD_DMUB_ERAM: UInt = 0x8288u

const val SIPAEV_AMD_DMUB_ISR: UInt = 0x8289u

const val SIPAEV_AMD_UZSC_MSMU: UInt = 0x828au

const val SIPAEV_AMD_MINIZSC_MSMU_1: UInt = 0x828bu

const val SIPAEV_AMD_S3_IMAGE: UInt = 0x828cu

const val SIPAEV_AMD_PSP_BL_END: UInt = 0x82ffu

const val SIPAEV_AMD_FTPM_DRV: UInt = 0x8300u

const val SIPAEV_AMD_DRTM_DRV: UInt = 0x8301u

const val SIPAEV_AMD_AGESA_DRV: UInt = 0x8302u

const val SIPAEV_AMD_PSP_SOC_DRIVER: UInt = 0x8303u

const val SIPAEV_AMD_PSP_HAD_DRIVER: UInt = 0x8304u

const val SIPAEV_AMD_PSP_BOOT_DRIVER: UInt = 0x8305u

const val SIPAEV_AMD_PSP_INTERFACE_DRIVER: UInt = 0x8306u

const val SIPAEV_AMD_PSP_SFDR_DRIVER: UInt = 0x8307u

const val SIPAEV_AMD_DRV_SEV: UInt = 0x8308u

const val SIPAEV_AMD_DRV_RAS: UInt = 0x8309u

const val SIPAEV_AMD_DRV_ASD: UInt = 0x830au

const val SIPAEV_AMD_DRV_MFD: UInt = 0x830bu

const val SIPAEV_AMD_DRV_FHP: UInt = 0x830cu

const val SIPAEV_AMD_DRV_SPDM: UInt = 0x830du

const val SIPAEV_AMD_DRV_PLAT: UInt = 0x830eu

const val SIPAEV_AMD_DRV_IPKEYMGR: UInt = 0x830fu

const val SIPAEV_AMD_PSP_END: UInt = 0x83ffu

const val SIPAEV_ARM_BASE: UInt = 0x9000u

const val SIPAEV_ARM_PCR_SCHEMA: UInt = 0x9001u

const val SIPAEV_ARM_DCE: UInt = 0x9002u

const val SIPAEV_ARM_DCE_PUBKEY: UInt = 0x9003u

const val SIPAEV_ARM_DLME: UInt = 0x9004u

const val SIPAEV_ARM_DLME_ENTRY_POINT: UInt = 0x9005u

const val SIPAEV_ARM_DEBUG_CONFIG: UInt = 0x9006u

const val SIPAEV_ARM_NONSECURE_CONFIG: UInt = 0x9007u

const val SIPAEV_ARM_DCE_SECONDARY: UInt = 0x9008u

const val SIPAEV_ARM_TZFW: UInt = 0x9009u

const val SIPAEV_ARM_SEPARATOR: UInt = 0x900au

const val SIPAEV_ARM_DLME_PUBKEY: UInt = 0x900bu

const val SIPAEV_ARM_DLME_SVN: UInt = 0x900cu

const val SIPAEV_ARM_NO_ACTION: UInt = 0x900du

const val SIPAEV_ARM_SECURE_INT_DISABLE: UInt = 0x900eu

const val SIPAEVENTTYPE_NONMEASURED: UInt = 0x80000000u

const val SIPAEVENTTYPE_AGGREGATION: UInt = 0x40000000u

const val SIPAEVENTTYPE_CONTAINER: UInt = 0x10000u

const val SIPAEVENTTYPE_INFORMATION: UInt = 0x20000u

const val SIPAEVENTTYPE_ERROR: UInt = 0x30000u

const val SIPAEVENTTYPE_PREOSPARAMETER: UInt = 0x40000u

const val SIPAEVENTTYPE_OSPARAMETER: UInt = 0x50000u

const val SIPAEVENTTYPE_AUTHORITY: UInt = 0x60000u

const val SIPAEVENTTYPE_LOADEDMODULE: UInt = 0x70000u

const val SIPAEVENTTYPE_TRUSTPOINT: UInt = 0x80000u

const val SIPAEVENTTYPE_ELAM: UInt = 0x90000u

const val SIPAEVENTTYPE_VBS: UInt = 0xa0000u

const val SIPAEVENTTYPE_KSR: UInt = 0xb0000u

const val SIPAEVENTTYPE_DRTM: UInt = 0xc0000u

const val SIPAERROR_FIRMWAREFAILURE: UInt = 0x30001u

const val SIPAERROR_INTERNALFAILURE: UInt = 0x30003u

const val SIPAERROR_HYPERVISORFAILURE: UInt = 0x30005u

const val SIPAEVENT_INFORMATION: UInt = 0x20001u

const val SIPAEVENT_BOOTCOUNTER: UInt = 0x20002u

const val SIPAEVENT_TRANSFER_CONTROL: UInt = 0x20003u

const val SIPAEVENT_APPLICATION_RETURN: UInt = 0x20004u

const val SIPAEVENT_BITLOCKER_UNLOCK: UInt = 0x20005u

const val SIPAEVENT_EVENTCOUNTER: UInt = 0x20006u

const val SIPAEVENT_COUNTERID: UInt = 0x20007u

const val SIPAEVENT_MORBIT_NOT_CANCELABLE: UInt = 0x20008u

const val SIPAEVENT_APPLICATION_SVN: UInt = 0x20009u

const val SIPAEVENT_SVN_CHAIN_STATUS: UInt = 0x2000au

const val SIPAEVENT_IDK_GENERATION_STATUS: UInt = 0x2000cu

const val SIPAEVENT_MORBIT_API_STATUS: UInt = 0x2000bu

const val SIPAEVENT_BOOTDEBUGGING: UInt = 0x40001u

const val SIPAEVENT_BOOT_REVOCATION_LIST: UInt = 0x40002u

const val SIPAEVENT_OSKERNELDEBUG: UInt = 0x50001u

const val SIPAEVENT_CODEINTEGRITY: UInt = 0x50002u

const val SIPAEVENT_TESTSIGNING: UInt = 0x50003u

const val SIPAEVENT_DATAEXECUTIONPREVENTION: UInt = 0x50004u

const val SIPAEVENT_SAFEMODE: UInt = 0x50005u

const val SIPAEVENT_WINPE: UInt = 0x50006u

const val SIPAEVENT_PHYSICALADDRESSEXTENSION: UInt = 0x50007u

const val SIPAEVENT_OSDEVICE: UInt = 0x50008u

const val SIPAEVENT_SYSTEMROOT: UInt = 0x50009u

const val SIPAEVENT_HYPERVISOR_LAUNCH_TYPE: UInt = 0x5000au

const val SIPAEVENT_HYPERVISOR_PATH: UInt = 0x5000bu

const val SIPAEVENT_HYPERVISOR_IOMMU_POLICY: UInt = 0x5000cu

const val SIPAEVENT_HYPERVISOR_DEBUG: UInt = 0x5000du

const val SIPAEVENT_DRIVER_LOAD_POLICY: UInt = 0x5000eu

const val SIPAEVENT_SI_POLICY: UInt = 0x5000fu

const val SIPAEVENT_HYPERVISOR_MMIO_NX_POLICY: UInt = 0x50010u

const val SIPAEVENT_HYPERVISOR_MSR_FILTER_POLICY: UInt = 0x50011u

const val SIPAEVENT_VSM_LAUNCH_TYPE: UInt = 0x50012u

const val SIPAEVENT_OS_REVOCATION_LIST: UInt = 0x50013u

const val SIPAEVENT_SMT_STATUS: UInt = 0x50014u

const val SIPAEVENT_VSM_IDK_INFO: UInt = 0x50020u

const val SIPAEVENT_FLIGHTSIGNING: UInt = 0x50021u

const val SIPAEVENT_PAGEFILE_ENCRYPTION_ENABLED: UInt = 0x50022u

const val SIPAEVENT_VSM_IDKS_INFO: UInt = 0x50023u

const val SIPAEVENT_HIBERNATION_DISABLED: UInt = 0x50024u

const val SIPAEVENT_DUMPS_DISABLED: UInt = 0x50025u

const val SIPAEVENT_DUMP_ENCRYPTION_ENABLED: UInt = 0x50026u

const val SIPAEVENT_DUMP_ENCRYPTION_KEY_DIGEST: UInt = 0x50027u

const val SIPAEVENT_LSAISO_CONFIG: UInt = 0x50028u

const val SIPAEVENT_SBCP_INFO: UInt = 0x50029u

const val SIPAEVENT_HYPERVISOR_BOOT_DMA_PROTECTION: UInt = 0x50030u

const val SIPAEVENT_SI_POLICY_SIGNER: UInt = 0x50031u

const val SIPAEVENT_SI_POLICY_UPDATE_SIGNER: UInt = 0x50032u

const val SIPAEVENT_REFS_VOLUME_CHECKPOINT_RECORD_CHECKSUM: UInt = 0x50033u

const val SIPAEVENT_REFS_ROLLBACK_PROTECTION_FROZEN_VOLUME_CHECKSUM: UInt = 0x50034u

const val SIPAEVENT_REFS_ROLLBACK_PROTECTION_USER_PAYLOAD_HASH: UInt = 0x50035u

const val SIPAEVENT_REFS_ROLLBACK_PROTECTION_VERIFICATION_SUCCEEDED: UInt = 0x50036u

const val SIPAEVENT_REFS_ROLLBACK_PROTECTION_VOLUME_FIRST_EVER_MOUNT: UInt = 0x50037u

const val SIPAEVENT_SI_POLICY_SUPPLEMENTAL_SIGNER: UInt = 0x50038u

const val SIPAEVENT_SI_POLICY_SUPPLEMENTAL_POLICY: UInt = 0x50039u

const val SIPAEVENT_VSM_SEALED_SI_POLICY: UInt = 0x5003au

const val SIPAEVENT_VSM_DRTM_KEYROLL_DETECTED: UInt = 0x5003bu

const val SIPAEVENT_VSM_SRTM_UNSEAL_POLICY: UInt = 0x5003cu

const val SIPAEVENT_VSM_SRTM_ANTI_ROLLBACK_COUNTER: UInt = 0x5003du

const val SIPAEVENT_REFS_ATTESTATION_SUMMARY: UInt = 0x5003eu

const val SIPAEVENT_VTL1_DUMP_CONFIG: UInt = 0x50040u

const val SIPAEVENT_REFS_ATTESTATION_CERTIFICATE_HEADER_VERSION: UInt = 0x1u

const val SIPAEVENT_REFS_ATTESTATION_SUMMARY_HEADER_VERSION: UInt = 0x1u

const val SIPAEVENT_NOAUTHORITY: UInt = 0x60001u

const val SIPAEVENT_AUTHORITYPUBKEY: UInt = 0x60002u

const val SIPAEVENT_FILEPATH: UInt = 0x70001u

const val SIPAEVENT_IMAGESIZE: UInt = 0x70002u

const val SIPAEVENT_HASHALGORITHMID: UInt = 0x70003u

const val SIPAEVENT_AUTHENTICODEHASH: UInt = 0x70004u

const val SIPAEVENT_AUTHORITYISSUER: UInt = 0x70005u

const val SIPAEVENT_AUTHORITYSERIAL: UInt = 0x70006u

const val SIPAEVENT_IMAGEBASE: UInt = 0x70007u

const val SIPAEVENT_AUTHORITYPUBLISHER: UInt = 0x70008u

const val SIPAEVENT_AUTHORITYSHA1THUMBPRINT: UInt = 0x70009u

const val SIPAEVENT_IMAGEVALIDATED: UInt = 0x7000au

const val SIPAEVENT_MODULE_SVN: UInt = 0x7000bu

const val SIPAEVENT_MODULE_PLUTON: UInt = 0x7000cu

const val SIPAEVENT_MODULE_ORIGINAL_FILENAME: UInt = 0x7000du

const val SIPAEVENT_MODULE_VERSION: UInt = 0x7000eu

const val SIPAEVENT_PUBLISHER_OEMNAME: UInt = 0x7000fu

const val SIPAEVENT_ELAM_KEYNAME: UInt = 0x90001u

const val SIPAEVENT_ELAM_CONFIGURATION: UInt = 0x90002u

const val SIPAEVENT_ELAM_POLICY: UInt = 0x90003u

const val SIPAEVENT_ELAM_MEASURED: UInt = 0x90004u

const val SIPAEVENT_VBS_VSM_REQUIRED: UInt = 0xa0001u

const val SIPAEVENT_VBS_SECUREBOOT_REQUIRED: UInt = 0xa0002u

const val SIPAEVENT_VBS_IOMMU_REQUIRED: UInt = 0xa0003u

const val SIPAEVENT_VBS_MMIO_NX_REQUIRED: UInt = 0xa0004u

const val SIPAEVENT_VBS_MSR_FILTERING_REQUIRED: UInt = 0xa0005u

const val SIPAEVENT_VBS_MANDATORY_ENFORCEMENT: UInt = 0xa0006u

const val SIPAEVENT_VBS_HVCI_POLICY: UInt = 0xa0007u

const val SIPAEVENT_VBS_MICROSOFT_BOOT_CHAIN_REQUIRED: UInt = 0xa0008u

const val SIPAEVENT_VBS_DUMP_USES_AMEROOT: UInt = 0xa0009u

const val SIPAEVENT_VBS_VSM_NOSECRETS_ENFORCED: UInt = 0xa000au

const val SIPAEVENT_KSR_SIGNATURE: UInt = 0xb0001u

const val SIPAEVENT_DRTM_STATE_AUTH: UInt = 0xc0001u

const val SIPAEVENT_DRTM_SMM_LEVEL: UInt = 0xc0002u

const val SIPAEVENT_DRTM_AMD_SMM_HASH: UInt = 0xc0003u

const val SIPAEVENT_DRTM_AMD_SMM_SIGNER_KEY: UInt = 0xc0004u

const val FVEB_UNLOCK_FLAG_NONE: UInt = 0x0u

const val FVEB_UNLOCK_FLAG_CACHED: UInt = 0x1u

const val FVEB_UNLOCK_FLAG_MEDIA: UInt = 0x2u

const val FVEB_UNLOCK_FLAG_TPM: UInt = 0x4u

const val FVEB_UNLOCK_FLAG_PIN: UInt = 0x10u

const val FVEB_UNLOCK_FLAG_EXTERNAL: UInt = 0x20u

const val FVEB_UNLOCK_FLAG_RECOVERY: UInt = 0x40u

const val FVEB_UNLOCK_FLAG_PASSPHRASE: UInt = 0x80u

const val FVEB_UNLOCK_FLAG_NBP: UInt = 0x100u

const val FVEB_UNLOCK_FLAG_AUK_OSFVEINFO: UInt = 0x200u

const val OSDEVICE_TYPE_UNKNOWN: UInt = 0x0u

const val OSDEVICE_TYPE_BLOCKIO_HARDDISK: UInt = 0x10001u

const val OSDEVICE_TYPE_BLOCKIO_REMOVABLEDISK: UInt = 0x10002u

const val OSDEVICE_TYPE_BLOCKIO_CDROM: UInt = 0x10003u

const val OSDEVICE_TYPE_BLOCKIO_PARTITION: UInt = 0x10004u

const val OSDEVICE_TYPE_BLOCKIO_FILE: UInt = 0x10005u

const val OSDEVICE_TYPE_BLOCKIO_RAMDISK: UInt = 0x10006u

const val OSDEVICE_TYPE_BLOCKIO_VIRTUALHARDDISK: UInt = 0x10007u

const val OSDEVICE_TYPE_SERIAL: UInt = 0x20000u

const val OSDEVICE_TYPE_UDP: UInt = 0x30000u

const val OSDEVICE_TYPE_VMBUS: UInt = 0x40000u

const val OSDEVICE_TYPE_COMPOSITE: UInt = 0x50000u

const val OSDEVICE_TYPE_CIMFS: UInt = 0x60000u

const val SIPAHDRSIGNATURE: UInt = 0x4c434257u

const val SIPALOGVERSION: UInt = 0x1u

const val SIPAKSRHDRSIGNATURE: UInt = 0x4d52534bu

const val WBCL_DIGEST_ALG_ID_SHA_1: UInt = 0x4u

const val WBCL_DIGEST_ALG_ID_SHA_2_256: UInt = 0xbu

const val WBCL_DIGEST_ALG_ID_SHA_2_384: UInt = 0xcu

const val WBCL_DIGEST_ALG_ID_SHA_2_512: UInt = 0xdu

const val WBCL_DIGEST_ALG_ID_SM3_256: UInt = 0x12u

const val WBCL_DIGEST_ALG_ID_SHA3_256: UInt = 0x27u

const val WBCL_DIGEST_ALG_ID_SHA3_384: UInt = 0x28u

const val WBCL_DIGEST_ALG_ID_SHA3_512: UInt = 0x29u

const val WBCL_DIGEST_ALG_BITMAP_SHA_1: UInt = 0x1u

const val WBCL_DIGEST_ALG_BITMAP_SHA_2_256: UInt = 0x2u

const val WBCL_DIGEST_ALG_BITMAP_SHA_2_384: UInt = 0x4u

const val WBCL_DIGEST_ALG_BITMAP_SHA_2_512: UInt = 0x8u

const val WBCL_DIGEST_ALG_BITMAP_SM3_256: UInt = 0x10u

const val WBCL_DIGEST_ALG_BITMAP_SHA3_256: UInt = 0x20u

const val WBCL_DIGEST_ALG_BITMAP_SHA3_384: UInt = 0x40u

const val WBCL_DIGEST_ALG_BITMAP_SHA3_512: UInt = 0x80u

const val MAX_PLUTON_UPGRADE_FILENAME_LENGTH: UInt = 0x40u

const val WBCL_MAX_PLUTON_UPGRADE_HASH_LEN: UInt = 0x40u

const val WBCL_HASH_LEN_SHA1: UInt = 0x14u

fun QOSCreateHandle(Version: CPointer<*>?, QOSHandle: CPointer<*>?): Int = proc(procs, 0, "qwave.dll", "QOSCreateHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Version), address(QOSHandle))

fun QOSCreateHandle(Version: CValuesRef<*>?, QOSHandle: CValuesRef<*>?): Int = memScoped { QOSCreateHandle(Version?.getPointer(this), QOSHandle?.getPointer(this)) }

fun QOSCloseHandle(QOSHandle: CPointer<*>?): Int = proc(procs, 1, "qwave.dll", "QOSCloseHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(QOSHandle))

fun QOSCloseHandle(QOSHandle: CValuesRef<*>?): Int = memScoped { QOSCloseHandle(QOSHandle?.getPointer(this)) }

fun QOSStartTrackingClient(QOSHandle: CPointer<*>?, DestAddr: CPointer<*>?, Flags: UInt): Int = proc(procs, 2, "qwave.dll", "QOSStartTrackingClient").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(QOSHandle), address(DestAddr), Flags.toInt())

fun QOSStartTrackingClient(QOSHandle: CValuesRef<*>?, DestAddr: CValuesRef<*>?, Flags: UInt): Int = memScoped { QOSStartTrackingClient(QOSHandle?.getPointer(this), DestAddr?.getPointer(this), Flags) }

fun QOSStopTrackingClient(QOSHandle: CPointer<*>?, DestAddr: CPointer<*>?, Flags: UInt): Int = proc(procs, 3, "qwave.dll", "QOSStopTrackingClient").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(QOSHandle), address(DestAddr), Flags.toInt())

fun QOSStopTrackingClient(QOSHandle: CValuesRef<*>?, DestAddr: CValuesRef<*>?, Flags: UInt): Int = memScoped { QOSStopTrackingClient(QOSHandle?.getPointer(this), DestAddr?.getPointer(this), Flags) }

fun QOSEnumerateFlows(QOSHandle: CPointer<*>?, Size: CPointer<*>?, Buffer: CPointer<*>?): Int = proc(procs, 4, "qwave.dll", "QOSEnumerateFlows").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(QOSHandle), address(Size), address(Buffer))

fun QOSEnumerateFlows(QOSHandle: CValuesRef<*>?, Size: CValuesRef<*>?, Buffer: CValuesRef<*>?): Int = memScoped { QOSEnumerateFlows(QOSHandle?.getPointer(this), Size?.getPointer(this), Buffer?.getPointer(this)) }

fun QOSAddSocketToFlow(QOSHandle: CPointer<*>?, Socket: ULong, DestAddr: CPointer<*>?, TrafficType: Int, Flags: UInt, FlowId: CPointer<*>?): Int = proc(procs, 5, "qwave.dll", "QOSAddSocketToFlow").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(QOSHandle), Socket.toLong(), address(DestAddr), TrafficType, Flags.toInt(), address(FlowId))

fun QOSAddSocketToFlow(QOSHandle: CValuesRef<*>?, Socket: ULong, DestAddr: CValuesRef<*>?, TrafficType: Int, Flags: UInt, FlowId: CValuesRef<*>?): Int = memScoped { QOSAddSocketToFlow(QOSHandle?.getPointer(this), Socket, DestAddr?.getPointer(this), TrafficType, Flags, FlowId?.getPointer(this)) }

fun QOSRemoveSocketFromFlow(QOSHandle: CPointer<*>?, Socket: ULong, FlowId: UInt, Flags: UInt): Int = proc(procs, 6, "qwave.dll", "QOSRemoveSocketFromFlow").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(QOSHandle), Socket.toLong(), FlowId.toInt(), Flags.toInt())

fun QOSRemoveSocketFromFlow(QOSHandle: CValuesRef<*>?, Socket: ULong, FlowId: UInt, Flags: UInt): Int = memScoped { QOSRemoveSocketFromFlow(QOSHandle?.getPointer(this), Socket, FlowId, Flags) }

fun QOSSetFlow(QOSHandle: CPointer<*>?, FlowId: UInt, Operation: Int, Size: UInt, Buffer: CPointer<*>?, Flags: UInt, Overlapped: CPointer<*>?): Int = proc(procs, 7, "qwave.dll", "QOSSetFlow").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(QOSHandle), FlowId.toInt(), Operation, Size.toInt(), address(Buffer), Flags.toInt(), address(Overlapped))

fun QOSSetFlow(QOSHandle: CValuesRef<*>?, FlowId: UInt, Operation: Int, Size: UInt, Buffer: CValuesRef<*>?, Flags: UInt, Overlapped: CValuesRef<*>?): Int = memScoped { QOSSetFlow(QOSHandle?.getPointer(this), FlowId, Operation, Size, Buffer?.getPointer(this), Flags, Overlapped?.getPointer(this)) }

fun QOSQueryFlow(QOSHandle: CPointer<*>?, FlowId: UInt, Operation: Int, Size: CPointer<*>?, Buffer: CPointer<*>?, Flags: UInt, Overlapped: CPointer<*>?): Int = proc(procs, 8, "qwave.dll", "QOSQueryFlow").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(QOSHandle), FlowId.toInt(), Operation, address(Size), address(Buffer), Flags.toInt(), address(Overlapped))

fun QOSQueryFlow(QOSHandle: CValuesRef<*>?, FlowId: UInt, Operation: Int, Size: CValuesRef<*>?, Buffer: CValuesRef<*>?, Flags: UInt, Overlapped: CValuesRef<*>?): Int = memScoped { QOSQueryFlow(QOSHandle?.getPointer(this), FlowId, Operation, Size?.getPointer(this), Buffer?.getPointer(this), Flags, Overlapped?.getPointer(this)) }

fun QOSNotifyFlow(QOSHandle: CPointer<*>?, FlowId: UInt, Operation: Int, Size: CPointer<*>?, Buffer: CPointer<*>?, Flags: UInt, Overlapped: CPointer<*>?): Int = proc(procs, 9, "qwave.dll", "QOSNotifyFlow").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(QOSHandle), FlowId.toInt(), Operation, address(Size), address(Buffer), Flags.toInt(), address(Overlapped))

fun QOSNotifyFlow(QOSHandle: CValuesRef<*>?, FlowId: UInt, Operation: Int, Size: CValuesRef<*>?, Buffer: CValuesRef<*>?, Flags: UInt, Overlapped: CValuesRef<*>?): Int = memScoped { QOSNotifyFlow(QOSHandle?.getPointer(this), FlowId, Operation, Size?.getPointer(this), Buffer?.getPointer(this), Flags, Overlapped?.getPointer(this)) }

fun QOSCancel(QOSHandle: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 10, "qwave.dll", "QOSCancel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(QOSHandle), address(Overlapped))

fun QOSCancel(QOSHandle: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { QOSCancel(QOSHandle?.getPointer(this), Overlapped?.getPointer(this)) }

fun TcRegisterClient(TciVersion: UInt, ClRegCtx: CPointer<*>?, ClientHandlerList: CPointer<*>?, pClientHandle: CPointer<*>?): UInt = proc(procs, 11, "TRAFFIC.dll", "TcRegisterClient").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(TciVersion.toInt(), address(ClRegCtx), address(ClientHandlerList), address(pClientHandle)).toUInt()

fun TcRegisterClient(TciVersion: UInt, ClRegCtx: CValuesRef<*>?, ClientHandlerList: CValuesRef<*>?, pClientHandle: CValuesRef<*>?): UInt = memScoped { TcRegisterClient(TciVersion, ClRegCtx?.getPointer(this), ClientHandlerList?.getPointer(this), pClientHandle?.getPointer(this)) }

fun TcEnumerateInterfaces(ClientHandle: CPointer<*>?, pBufferSize: CPointer<*>?, InterfaceBuffer: CPointer<*>?): UInt = proc(procs, 12, "TRAFFIC.dll", "TcEnumerateInterfaces").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ClientHandle), address(pBufferSize), address(InterfaceBuffer)).toUInt()

fun TcEnumerateInterfaces(ClientHandle: CValuesRef<*>?, pBufferSize: CValuesRef<*>?, InterfaceBuffer: CValuesRef<*>?): UInt = memScoped { TcEnumerateInterfaces(ClientHandle?.getPointer(this), pBufferSize?.getPointer(this), InterfaceBuffer?.getPointer(this)) }

fun TcOpenInterfaceA(pInterfaceName: CPointer<*>?, ClientHandle: CPointer<*>?, ClIfcCtx: CPointer<*>?, pIfcHandle: CPointer<*>?): UInt = proc(procs, 13, "TRAFFIC.dll", "TcOpenInterfaceA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pInterfaceName), address(ClientHandle), address(ClIfcCtx), address(pIfcHandle)).toUInt()

fun TcOpenInterfaceA(pInterfaceName: CValuesRef<*>?, ClientHandle: CValuesRef<*>?, ClIfcCtx: CValuesRef<*>?, pIfcHandle: CValuesRef<*>?): UInt = memScoped { TcOpenInterfaceA(pInterfaceName?.getPointer(this), ClientHandle?.getPointer(this), ClIfcCtx?.getPointer(this), pIfcHandle?.getPointer(this)) }

fun TcOpenInterfaceW(pInterfaceName: CPointer<*>?, ClientHandle: CPointer<*>?, ClIfcCtx: CPointer<*>?, pIfcHandle: CPointer<*>?): UInt = proc(procs, 14, "TRAFFIC.dll", "TcOpenInterfaceW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pInterfaceName), address(ClientHandle), address(ClIfcCtx), address(pIfcHandle)).toUInt()

fun TcOpenInterfaceW(pInterfaceName: CValuesRef<*>?, ClientHandle: CValuesRef<*>?, ClIfcCtx: CValuesRef<*>?, pIfcHandle: CValuesRef<*>?): UInt = memScoped { TcOpenInterfaceW(pInterfaceName?.getPointer(this), ClientHandle?.getPointer(this), ClIfcCtx?.getPointer(this), pIfcHandle?.getPointer(this)) }

fun TcCloseInterface(IfcHandle: CPointer<*>?): UInt = proc(procs, 15, "TRAFFIC.dll", "TcCloseInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(IfcHandle)).toUInt()

fun TcCloseInterface(IfcHandle: CValuesRef<*>?): UInt = memScoped { TcCloseInterface(IfcHandle?.getPointer(this)) }

fun TcQueryInterface(IfcHandle: CPointer<*>?, pGuidParam: CPointer<*>?, NotifyChange: UByte, pBufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 16, "TRAFFIC.dll", "TcQueryInterface").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(IfcHandle), address(pGuidParam), NotifyChange.toInt(), address(pBufferSize), address(Buffer)).toUInt()

fun TcQueryInterface(IfcHandle: CValuesRef<*>?, pGuidParam: CValuesRef<*>?, NotifyChange: UByte, pBufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { TcQueryInterface(IfcHandle?.getPointer(this), pGuidParam?.getPointer(this), NotifyChange, pBufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun TcSetInterface(IfcHandle: CPointer<*>?, pGuidParam: CPointer<*>?, BufferSize: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 17, "TRAFFIC.dll", "TcSetInterface").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(IfcHandle), address(pGuidParam), BufferSize.toInt(), address(Buffer)).toUInt()

fun TcSetInterface(IfcHandle: CValuesRef<*>?, pGuidParam: CValuesRef<*>?, BufferSize: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { TcSetInterface(IfcHandle?.getPointer(this), pGuidParam?.getPointer(this), BufferSize, Buffer?.getPointer(this)) }

fun TcQueryFlowA(pFlowName: CPointer<*>?, pGuidParam: CPointer<*>?, pBufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 18, "TRAFFIC.dll", "TcQueryFlowA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pFlowName), address(pGuidParam), address(pBufferSize), address(Buffer)).toUInt()

fun TcQueryFlowA(pFlowName: CValuesRef<*>?, pGuidParam: CValuesRef<*>?, pBufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { TcQueryFlowA(pFlowName?.getPointer(this), pGuidParam?.getPointer(this), pBufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun TcQueryFlowW(pFlowName: CPointer<*>?, pGuidParam: CPointer<*>?, pBufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 19, "TRAFFIC.dll", "TcQueryFlowW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pFlowName), address(pGuidParam), address(pBufferSize), address(Buffer)).toUInt()

fun TcQueryFlowW(pFlowName: CValuesRef<*>?, pGuidParam: CValuesRef<*>?, pBufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { TcQueryFlowW(pFlowName?.getPointer(this), pGuidParam?.getPointer(this), pBufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun TcSetFlowA(pFlowName: CPointer<*>?, pGuidParam: CPointer<*>?, BufferSize: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 20, "TRAFFIC.dll", "TcSetFlowA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pFlowName), address(pGuidParam), BufferSize.toInt(), address(Buffer)).toUInt()

fun TcSetFlowA(pFlowName: CValuesRef<*>?, pGuidParam: CValuesRef<*>?, BufferSize: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { TcSetFlowA(pFlowName?.getPointer(this), pGuidParam?.getPointer(this), BufferSize, Buffer?.getPointer(this)) }

fun TcSetFlowW(pFlowName: CPointer<*>?, pGuidParam: CPointer<*>?, BufferSize: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 21, "TRAFFIC.dll", "TcSetFlowW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pFlowName), address(pGuidParam), BufferSize.toInt(), address(Buffer)).toUInt()

fun TcSetFlowW(pFlowName: CValuesRef<*>?, pGuidParam: CValuesRef<*>?, BufferSize: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { TcSetFlowW(pFlowName?.getPointer(this), pGuidParam?.getPointer(this), BufferSize, Buffer?.getPointer(this)) }

fun TcAddFlow(IfcHandle: CPointer<*>?, ClFlowCtx: CPointer<*>?, Flags: UInt, pGenericFlow: CPointer<*>?, pFlowHandle: CPointer<*>?): UInt = proc(procs, 22, "TRAFFIC.dll", "TcAddFlow").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(IfcHandle), address(ClFlowCtx), Flags.toInt(), address(pGenericFlow), address(pFlowHandle)).toUInt()

fun TcAddFlow(IfcHandle: CValuesRef<*>?, ClFlowCtx: CValuesRef<*>?, Flags: UInt, pGenericFlow: CValuesRef<*>?, pFlowHandle: CValuesRef<*>?): UInt = memScoped { TcAddFlow(IfcHandle?.getPointer(this), ClFlowCtx?.getPointer(this), Flags, pGenericFlow?.getPointer(this), pFlowHandle?.getPointer(this)) }

fun TcGetFlowNameA(FlowHandle: CPointer<*>?, StrSize: UInt, pFlowName: CPointer<*>?): UInt = proc(procs, 23, "TRAFFIC.dll", "TcGetFlowNameA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FlowHandle), StrSize.toInt(), address(pFlowName)).toUInt()

fun TcGetFlowNameA(FlowHandle: CValuesRef<*>?, StrSize: UInt, pFlowName: CValuesRef<*>?): UInt = memScoped { TcGetFlowNameA(FlowHandle?.getPointer(this), StrSize, pFlowName?.getPointer(this)) }

fun TcGetFlowNameW(FlowHandle: CPointer<*>?, StrSize: UInt, pFlowName: CPointer<*>?): UInt = proc(procs, 24, "TRAFFIC.dll", "TcGetFlowNameW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FlowHandle), StrSize.toInt(), address(pFlowName)).toUInt()

fun TcGetFlowNameW(FlowHandle: CValuesRef<*>?, StrSize: UInt, pFlowName: CValuesRef<*>?): UInt = memScoped { TcGetFlowNameW(FlowHandle?.getPointer(this), StrSize, pFlowName?.getPointer(this)) }

fun TcModifyFlow(FlowHandle: CPointer<*>?, pGenericFlow: CPointer<*>?): UInt = proc(procs, 25, "TRAFFIC.dll", "TcModifyFlow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FlowHandle), address(pGenericFlow)).toUInt()

fun TcModifyFlow(FlowHandle: CValuesRef<*>?, pGenericFlow: CValuesRef<*>?): UInt = memScoped { TcModifyFlow(FlowHandle?.getPointer(this), pGenericFlow?.getPointer(this)) }

fun TcAddFilter(FlowHandle: CPointer<*>?, pGenericFilter: CPointer<*>?, pFilterHandle: CPointer<*>?): UInt = proc(procs, 26, "TRAFFIC.dll", "TcAddFilter").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FlowHandle), address(pGenericFilter), address(pFilterHandle)).toUInt()

fun TcAddFilter(FlowHandle: CValuesRef<*>?, pGenericFilter: CValuesRef<*>?, pFilterHandle: CValuesRef<*>?): UInt = memScoped { TcAddFilter(FlowHandle?.getPointer(this), pGenericFilter?.getPointer(this), pFilterHandle?.getPointer(this)) }

fun TcDeregisterClient(ClientHandle: CPointer<*>?): UInt = proc(procs, 27, "TRAFFIC.dll", "TcDeregisterClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(ClientHandle)).toUInt()

fun TcDeregisterClient(ClientHandle: CValuesRef<*>?): UInt = memScoped { TcDeregisterClient(ClientHandle?.getPointer(this)) }

fun TcDeleteFlow(FlowHandle: CPointer<*>?): UInt = proc(procs, 28, "TRAFFIC.dll", "TcDeleteFlow").toCPointer<CFunction<(Long) -> Int>>()!!(address(FlowHandle)).toUInt()

fun TcDeleteFlow(FlowHandle: CValuesRef<*>?): UInt = memScoped { TcDeleteFlow(FlowHandle?.getPointer(this)) }

fun TcDeleteFilter(FilterHandle: CPointer<*>?): UInt = proc(procs, 29, "TRAFFIC.dll", "TcDeleteFilter").toCPointer<CFunction<(Long) -> Int>>()!!(address(FilterHandle)).toUInt()

fun TcDeleteFilter(FilterHandle: CValuesRef<*>?): UInt = memScoped { TcDeleteFilter(FilterHandle?.getPointer(this)) }

fun TcEnumerateFlows(IfcHandle: CPointer<*>?, pEnumHandle: CPointer<*>?, pFlowCount: CPointer<*>?, pBufSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 30, "TRAFFIC.dll", "TcEnumerateFlows").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(IfcHandle), address(pEnumHandle), address(pFlowCount), address(pBufSize), address(Buffer)).toUInt()

fun TcEnumerateFlows(IfcHandle: CValuesRef<*>?, pEnumHandle: CValuesRef<*>?, pFlowCount: CValuesRef<*>?, pBufSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { TcEnumerateFlows(IfcHandle?.getPointer(this), pEnumHandle?.getPointer(this), pFlowCount?.getPointer(this), pBufSize?.getPointer(this), Buffer?.getPointer(this)) }

class CONTROL_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val Guaranteed: AD_GUARANTEED get() = memberAt(0L)
        val ParamBuffer: CPointer<PARAM_BUFFER> get() = arrayMemberAt(0L)
    }

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Service: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Overrides: AD_GENERAL_PARAMS get() = memberAt(8L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(28L)
}

class ENUMERATION_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(568, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OwnerProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FlowNameLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val FlowName: CPointer<UShortVar> get() = arrayMemberAt(10L)
    var pFlow: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(528L).value
        set(value) {
            memberAt<COpaquePointerVar>(528L).value = value
        }
    var NumberOfFilters: UInt
        get() = memberAt<UIntVar>(536L).value
        set(value) {
            memberAt<UIntVar>(536L).value = value
        }
    val GenericFilter: CPointer<TC_GEN_FILTER> get() = arrayMemberAt(544L)
}

class FLOWDESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val FlowSpec: windows.win32.networking.winsock.FLOWSPEC get() = memberAt(0L)
    var NumFilters: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var FilterList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias FilterType = Int

const val FILTERSPECV4: Int = 1

const val FILTERSPECV6: Int = 2

const val FILTERSPECV6_FLOW: Int = 3

const val FILTERSPECV4_GPI: Int = 4

const val FILTERSPECV6_GPI: Int = 5

const val FILTERSPEC_END: Int = 6

class IDPE_ATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var PeAttribLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PeAttribType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PeAttribSubType: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val PeAttribValue: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class IN_ADDR_IPV4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Addr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AddrBytes: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class IN_ADDR_IPV6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Addr: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class IPX_PATTERN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Src_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        var NetworkAddress: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val NodeAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
        var Socket: UShort
            get() = memberAt<UShortVar>(10L).value
            set(value) {
                memberAt<UShortVar>(10L).value = value
            }
    }

    val Src: _Src_e__Struct get() = memberAt(0L)
    val Dest: _Src_e__Struct get() = memberAt(12L)
}

class IP_PATTERN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _S_un_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _S_un_ports_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var s_srcport: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var s_dstport: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        class _S_un_icmp_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var s_type: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var s_code: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var filler: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        val S_un_ports: _S_un_ports_e__Struct get() = memberAt(0L)
        val S_un_icmp: _S_un_icmp_e__Struct get() = memberAt(0L)
        var S_Spi: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Reserved1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SrcAddr: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DstAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val S_un: _S_un_e__Union get() = memberAt(16L)
    var ProtocolId: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(21L)
}

class PARAM_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ParameterId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class PLUTON_UPGRADE_IMAGEDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(196, 1)

    var hashAlgID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var digestSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val digest: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val fileName: CPointer<UShortVar> get() = arrayMemberAt(68L)
}

class QOS_DESTADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var SocketAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SocketAddressLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class QOS_DIFFSERV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var DSFieldCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val DiffservRule: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class QOS_DIFFSERV_RULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var InboundDSField: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ConformingOutboundDSField: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var NonConformingOutboundDSField: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ConformingUserPriority: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var NonConformingUserPriority: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class QOS_DS_CLASS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var DSField: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class QOS_FLOWRATE_OUTGOING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Bandwidth: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ShapingBehavior: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Reason: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias QOS_FLOWRATE_REASON = Int

const val QOSFlowRateNotApplicable: Int = 0

const val QOSFlowRateContentChange: Int = 1

const val QOSFlowRateCongestion: Int = 2

const val QOSFlowRateHigherContentEncoding: Int = 3

const val QOSFlowRateUserCaused: Int = 4

class QOS_FLOW_FUNDAMENTALS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var BottleneckBandwidthSet: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var BottleneckBandwidth: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var AvailableBandwidthSet: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var AvailableBandwidth: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var RTTSet: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var RTT: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class QOS_FRIENDLY_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    val FriendlyName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

typealias QOS_NOTIFY_FLOW = Int

const val QOSNotifyCongested: Int = 0

const val QOSNotifyUncongested: Int = 1

const val QOSNotifyAvailable: Int = 2

class QOS_OBJECT_HDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ObjectType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ObjectLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class QOS_PACKET_PRIORITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ConformantDSCPValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NonConformantDSCPValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConformantL2Value: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NonConformantL2Value: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias QOS_QUERY_FLOW = Int

const val QOSQueryFlowFundamentals: Int = 0

const val QOSQueryPacketPriority: Int = 1

const val QOSQueryOutgoingRate: Int = 2

class QOS_SD_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var ShapeDiscardMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias QOS_SET_FLOW = Int

const val QOSSetTrafficType: Int = 0

const val QOSSetOutgoingRate: Int = 1

const val QOSSetOutgoingDSCPValue: Int = 2

typealias QOS_SHAPING = Int

const val QOSShapeOnly: Int = 0

const val QOSShapeAndMark: Int = 1

const val QOSUseNonConformantMarkings: Int = 2

class QOS_SHAPING_RATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var ShapingRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class QOS_TCP_TRAFFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
}

class QOS_TRAFFIC_CLASS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var TrafficClass: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias QOS_TRAFFIC_TYPE = Int

const val QOSTrafficTypeBestEffort: Int = 0

const val QOSTrafficTypeBackground: Int = 1

const val QOSTrafficTypeExcellentEffort: Int = 2

const val QOSTrafficTypeAudioVideo: Int = 3

const val QOSTrafficTypeVoice: Int = 4

const val QOSTrafficTypeControl: Int = 5

class QOS_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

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
}

typealias RHANDLE = COpaquePointer?

class RSVP_ADSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    val GeneralParams: AD_GENERAL_PARAMS get() = memberAt(8L)
    var NumberOfServices: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Services: CPointer<CONTROL_SERVICE> get() = arrayMemberAt(32L)
}

class RSVP_FILTERSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 4)

        val FilterSpecV4: RSVP_FILTERSPEC_V4 get() = memberAt(0L)
        val FilterSpecV6: RSVP_FILTERSPEC_V6 get() = memberAt(0L)
        val FilterSpecV6Flow: RSVP_FILTERSPEC_V6_FLOW get() = memberAt(0L)
        val FilterSpecV4Gpi: RSVP_FILTERSPEC_V4_GPI get() = memberAt(0L)
        val FilterSpecV6Gpi: RSVP_FILTERSPEC_V6_GPI get() = memberAt(0L)
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class RSVP_FILTERSPEC_V4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Address: IN_ADDR_IPV4 get() = memberAt(0L)
    var Unused: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Port: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class RSVP_FILTERSPEC_V4_GPI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Address: IN_ADDR_IPV4 get() = memberAt(0L)
    var GeneralPortId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RSVP_FILTERSPEC_V6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    val Address: IN_ADDR_IPV6 get() = memberAt(0L)
    var UnUsed: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Port: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class RSVP_FILTERSPEC_V6_FLOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Address: IN_ADDR_IPV6 get() = memberAt(0L)
    var UnUsed: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val FlowLabel: CPointer<UByteVar> get() = arrayMemberAt(17L)
}

class RSVP_FILTERSPEC_V6_GPI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Address: IN_ADDR_IPV6 get() = memberAt(0L)
    var GeneralPortId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class RSVP_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Len: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Info: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RSVP_POLICY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var NumPolicyElement: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PolicyElement: CPointer<RSVP_POLICY> get() = arrayMemberAt(12L)
}

class RSVP_RESERVE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var Style: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ConfirmRequest: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PolicyElementList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NumFlowDesc: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var FlowDescList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RSVP_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ObjectHdr: QOS_OBJECT_HDR get() = memberAt(0L)
    var StatusCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ExtendedStatus1: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ExtendedStatus2: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SIPAEVENT_KSR_SIGNATURE_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var SignAlgID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SignatureLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Signature: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias SIPAEVENT_REFS_ATTESTATION_ATTESTED_TYPE = Int

const val SIPAEVENT_REFS_ATTESTATION_ATTESTED_TYPE_NONE: Int = 0

const val SIPAEVENT_REFS_ATTESTATION_ATTESTED_TYPE_CERTIFICATE: Int = 1

const val SIPAEVENT_REFS_ATTESTATION_ATTESTED_TYPE_TPM: Int = 2

const val SIPAEVENT_REFS_ATTESTATION_ATTESTED_TYPE_KEY_RING: Int = 4

class SIPAEVENT_REFS_ATTESTATION_CERTIFICATE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var LeafCertificateFingerprintSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val LeafCertificateFingerprint: CPointer<UByteVar> get() = arrayMemberAt(12L)
    var RootCertificateFingerprintSize: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    val RootCertificateFingerprint: CPointer<UByteVar> get() = arrayMemberAt(80L)
    var AttestedHashSize: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    val AttestedHash: CPointer<UByteVar> get() = arrayMemberAt(148L)
    var UserPayloadOffset: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var UserPayloadSize: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var LeafCertificateIssuerBlobOffset: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var LeafCertificateIssuerBlobSize: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
    var LeafCertificateSubjectBlobOffset: UInt
        get() = memberAt<UIntVar>(228L).value
        set(value) {
            memberAt<UIntVar>(228L).value = value
        }
    var LeafCertificateSubjectBlobSize: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(240L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(256L)
}

class SIPAEVENT_REFS_ATTESTATION_SUMMARY_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(448, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AttestedType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var AttestedHashSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val AttestedHash: CPointer<UByteVar> get() = arrayMemberAt(16L)
    var ProofOfOriginHashSize: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val ProofOfOriginHash: CPointer<UByteVar> get() = arrayMemberAt(84L)
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(152L)
    val CertificateHeader: SIPAEVENT_REFS_ATTESTATION_CERTIFICATE_HEADER get() = memberAt(184L)
}

class SIPAEVENT_REFS_ROLLBACK_PROTECTION_USER_PAYLOAD_HASH_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var ChecksumType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val ChecksumBuffer: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class SIPAEVENT_REVOCATION_LIST_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(15, 1)

    var CreationTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var DigestLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HashAlgID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Digest: CPointer<UByteVar> get() = arrayMemberAt(14L)
}

class SIPAEVENT_SBCP_INFO_PAYLOAD_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(21, 1)

    var PayloadVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VarDataOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HashAlgID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var DigestLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Options: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SignersCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val VarData: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class SIPAEVENT_SI_POLICY_CERTIFICATE_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(11, 1)

    var PublisherCommonNameLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var IssuerCommonNameLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var HashAlgID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DigestLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val VarLengthData: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

class SIPAEVENT_SI_POLICY_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    var PolicyVersion: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PolicyNameLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var HashAlgID: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var DigestLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val VarLengthData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class SIPAEVENT_SI_POLICY_SIGNER_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    var RootID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CertificatesLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CertificatesCount: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var PolicyNameLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var EKUsLength: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var EKUsCount: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    val VarLengthData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class SIPAEVENT_SI_POLICY_SUPPLEMENTAL_POLICY_INFO_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var PayloadVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VarDataOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PolicyNameLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var BasePolicyIDLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class SIPAEVENT_VSM_IDK_INFO_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(13, 1)

        val RsaKeyInfo: SIPAEVENT_VSM_IDK_RSA_INFO get() = memberAt(0L)
    }

    var KeyAlgID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class SIPAEVENT_VSM_IDK_RSA_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(13, 1)

    var KeyBitLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PublicExpLengthBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ModulusSizeBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PublicKeyData: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class TCG_PCClientPCREventStruct(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(33, 1)

    var pcrIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var eventType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val digest: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var eventDataSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val event: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class TCG_PCClientTaggedEventStruct(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var EventID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EventDataSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val EventData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class TCI_CLIENT_FUNC_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ClNotifyHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ClAddFlowCompleteHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ClModifyFlowCompleteHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClDeleteFlowCompleteHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class TC_GEN_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var AddressType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PatternSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Pattern: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Mask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class TC_GEN_FLOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val SendingFlowspec: windows.win32.networking.winsock.FLOWSPEC get() = memberAt(0L)
    val ReceivingFlowspec: windows.win32.networking.winsock.FLOWSPEC get() = memberAt(32L)
    var TcObjectsLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val TcObjects: CPointer<QOS_OBJECT_HDR> get() = arrayMemberAt(68L)
}

class TC_IFC_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pInterfaceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pInterfaceID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val AddressListDesc: ADDRESS_LIST_DESCRIPTOR get() = memberAt(24L)
}

class TC_SUPPORTED_INFO_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 8)

    var InstanceIDLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val InstanceID: CPointer<UShortVar> get() = arrayMemberAt(2L)
    var InterfaceLuid: ULong
        get() = memberAt<ULongVar>(520L).value
        set(value) {
            memberAt<ULongVar>(520L).value = value
        }
    val AddrListDesc: ADDRESS_LIST_DESCRIPTOR get() = memberAt(528L)
}

class WBCL_Iterator(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(46, 1)

    var firstElementPtr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var logSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var currentElementPtr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var currentElementSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var digestSize: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var logFormat: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var numberOfDigests: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var digestSizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var supportedAlgorithms: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var hashAlgorithm: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
}

class WBCL_LogHdr(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var entries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

