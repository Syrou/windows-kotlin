@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.iphelper

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(207)

class ARP_SEND_REPLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DestAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SrcAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

const val ANY_SIZE: UInt = 0x1u

const val MAXLEN_PHYSADDR: UInt = 0x8u

const val MAXLEN_IFDESCR: UInt = 0x100u

const val MAX_INTERFACE_NAME_LEN: UInt = 0x100u

const val MIN_IF_TYPE: UInt = 0x1u

const val IF_TYPE_OTHER: UInt = 0x1u

const val IF_TYPE_REGULAR_1822: UInt = 0x2u

const val IF_TYPE_HDH_1822: UInt = 0x3u

const val IF_TYPE_DDN_X25: UInt = 0x4u

const val IF_TYPE_RFC877_X25: UInt = 0x5u

const val IF_TYPE_ETHERNET_CSMACD: UInt = 0x6u

const val IF_TYPE_IS088023_CSMACD: UInt = 0x7u

const val IF_TYPE_ISO88024_TOKENBUS: UInt = 0x8u

const val IF_TYPE_ISO88025_TOKENRING: UInt = 0x9u

const val IF_TYPE_ISO88026_MAN: UInt = 0xau

const val IF_TYPE_STARLAN: UInt = 0xbu

const val IF_TYPE_PROTEON_10MBIT: UInt = 0xcu

const val IF_TYPE_PROTEON_80MBIT: UInt = 0xdu

const val IF_TYPE_HYPERCHANNEL: UInt = 0xeu

const val IF_TYPE_FDDI: UInt = 0xfu

const val IF_TYPE_LAP_B: UInt = 0x10u

const val IF_TYPE_SDLC: UInt = 0x11u

const val IF_TYPE_DS1: UInt = 0x12u

const val IF_TYPE_E1: UInt = 0x13u

const val IF_TYPE_BASIC_ISDN: UInt = 0x14u

const val IF_TYPE_PRIMARY_ISDN: UInt = 0x15u

const val IF_TYPE_PROP_POINT2POINT_SERIAL: UInt = 0x16u

const val IF_TYPE_PPP: UInt = 0x17u

const val IF_TYPE_SOFTWARE_LOOPBACK: UInt = 0x18u

const val IF_TYPE_EON: UInt = 0x19u

const val IF_TYPE_ETHERNET_3MBIT: UInt = 0x1au

const val IF_TYPE_NSIP: UInt = 0x1bu

const val IF_TYPE_SLIP: UInt = 0x1cu

const val IF_TYPE_ULTRA: UInt = 0x1du

const val IF_TYPE_DS3: UInt = 0x1eu

const val IF_TYPE_SIP: UInt = 0x1fu

const val IF_TYPE_FRAMERELAY: UInt = 0x20u

const val IF_TYPE_RS232: UInt = 0x21u

const val IF_TYPE_PARA: UInt = 0x22u

const val IF_TYPE_ARCNET: UInt = 0x23u

const val IF_TYPE_ARCNET_PLUS: UInt = 0x24u

const val IF_TYPE_ATM: UInt = 0x25u

const val IF_TYPE_MIO_X25: UInt = 0x26u

const val IF_TYPE_SONET: UInt = 0x27u

const val IF_TYPE_X25_PLE: UInt = 0x28u

const val IF_TYPE_ISO88022_LLC: UInt = 0x29u

const val IF_TYPE_LOCALTALK: UInt = 0x2au

const val IF_TYPE_SMDS_DXI: UInt = 0x2bu

const val IF_TYPE_FRAMERELAY_SERVICE: UInt = 0x2cu

const val IF_TYPE_V35: UInt = 0x2du

const val IF_TYPE_HSSI: UInt = 0x2eu

const val IF_TYPE_HIPPI: UInt = 0x2fu

const val IF_TYPE_MODEM: UInt = 0x30u

const val IF_TYPE_AAL5: UInt = 0x31u

const val IF_TYPE_SONET_PATH: UInt = 0x32u

const val IF_TYPE_SONET_VT: UInt = 0x33u

const val IF_TYPE_SMDS_ICIP: UInt = 0x34u

const val IF_TYPE_PROP_VIRTUAL: UInt = 0x35u

const val IF_TYPE_PROP_MULTIPLEXOR: UInt = 0x36u

const val IF_TYPE_IEEE80212: UInt = 0x37u

const val IF_TYPE_FIBRECHANNEL: UInt = 0x38u

const val IF_TYPE_HIPPIINTERFACE: UInt = 0x39u

const val IF_TYPE_FRAMERELAY_INTERCONNECT: UInt = 0x3au

const val IF_TYPE_AFLANE_8023: UInt = 0x3bu

const val IF_TYPE_AFLANE_8025: UInt = 0x3cu

const val IF_TYPE_CCTEMUL: UInt = 0x3du

const val IF_TYPE_FASTETHER: UInt = 0x3eu

const val IF_TYPE_ISDN: UInt = 0x3fu

const val IF_TYPE_V11: UInt = 0x40u

const val IF_TYPE_V36: UInt = 0x41u

const val IF_TYPE_G703_64K: UInt = 0x42u

const val IF_TYPE_G703_2MB: UInt = 0x43u

const val IF_TYPE_QLLC: UInt = 0x44u

const val IF_TYPE_FASTETHER_FX: UInt = 0x45u

const val IF_TYPE_CHANNEL: UInt = 0x46u

const val IF_TYPE_IEEE80211: UInt = 0x47u

const val IF_TYPE_IBM370PARCHAN: UInt = 0x48u

const val IF_TYPE_ESCON: UInt = 0x49u

const val IF_TYPE_DLSW: UInt = 0x4au

const val IF_TYPE_ISDN_S: UInt = 0x4bu

const val IF_TYPE_ISDN_U: UInt = 0x4cu

const val IF_TYPE_LAP_D: UInt = 0x4du

const val IF_TYPE_IPSWITCH: UInt = 0x4eu

const val IF_TYPE_RSRB: UInt = 0x4fu

const val IF_TYPE_ATM_LOGICAL: UInt = 0x50u

const val IF_TYPE_DS0: UInt = 0x51u

const val IF_TYPE_DS0_BUNDLE: UInt = 0x52u

const val IF_TYPE_BSC: UInt = 0x53u

const val IF_TYPE_ASYNC: UInt = 0x54u

const val IF_TYPE_CNR: UInt = 0x55u

const val IF_TYPE_ISO88025R_DTR: UInt = 0x56u

const val IF_TYPE_EPLRS: UInt = 0x57u

const val IF_TYPE_ARAP: UInt = 0x58u

const val IF_TYPE_PROP_CNLS: UInt = 0x59u

const val IF_TYPE_HOSTPAD: UInt = 0x5au

const val IF_TYPE_TERMPAD: UInt = 0x5bu

const val IF_TYPE_FRAMERELAY_MPI: UInt = 0x5cu

const val IF_TYPE_X213: UInt = 0x5du

const val IF_TYPE_ADSL: UInt = 0x5eu

const val IF_TYPE_RADSL: UInt = 0x5fu

const val IF_TYPE_SDSL: UInt = 0x60u

const val IF_TYPE_VDSL: UInt = 0x61u

const val IF_TYPE_ISO88025_CRFPRINT: UInt = 0x62u

const val IF_TYPE_MYRINET: UInt = 0x63u

const val IF_TYPE_VOICE_EM: UInt = 0x64u

const val IF_TYPE_VOICE_FXO: UInt = 0x65u

const val IF_TYPE_VOICE_FXS: UInt = 0x66u

const val IF_TYPE_VOICE_ENCAP: UInt = 0x67u

const val IF_TYPE_VOICE_OVERIP: UInt = 0x68u

const val IF_TYPE_ATM_DXI: UInt = 0x69u

const val IF_TYPE_ATM_FUNI: UInt = 0x6au

const val IF_TYPE_ATM_IMA: UInt = 0x6bu

const val IF_TYPE_PPPMULTILINKBUNDLE: UInt = 0x6cu

const val IF_TYPE_IPOVER_CDLC: UInt = 0x6du

const val IF_TYPE_IPOVER_CLAW: UInt = 0x6eu

const val IF_TYPE_STACKTOSTACK: UInt = 0x6fu

const val IF_TYPE_VIRTUALIPADDRESS: UInt = 0x70u

const val IF_TYPE_MPC: UInt = 0x71u

const val IF_TYPE_IPOVER_ATM: UInt = 0x72u

const val IF_TYPE_ISO88025_FIBER: UInt = 0x73u

const val IF_TYPE_TDLC: UInt = 0x74u

const val IF_TYPE_GIGABITETHERNET: UInt = 0x75u

const val IF_TYPE_HDLC: UInt = 0x76u

const val IF_TYPE_LAP_F: UInt = 0x77u

const val IF_TYPE_V37: UInt = 0x78u

const val IF_TYPE_X25_MLP: UInt = 0x79u

const val IF_TYPE_X25_HUNTGROUP: UInt = 0x7au

const val IF_TYPE_TRANSPHDLC: UInt = 0x7bu

const val IF_TYPE_INTERLEAVE: UInt = 0x7cu

const val IF_TYPE_FAST: UInt = 0x7du

const val IF_TYPE_IP: UInt = 0x7eu

const val IF_TYPE_DOCSCABLE_MACLAYER: UInt = 0x7fu

const val IF_TYPE_DOCSCABLE_DOWNSTREAM: UInt = 0x80u

const val IF_TYPE_DOCSCABLE_UPSTREAM: UInt = 0x81u

const val IF_TYPE_A12MPPSWITCH: UInt = 0x82u

const val IF_TYPE_TUNNEL: UInt = 0x83u

const val IF_TYPE_COFFEE: UInt = 0x84u

const val IF_TYPE_CES: UInt = 0x85u

const val IF_TYPE_ATM_SUBINTERFACE: UInt = 0x86u

const val IF_TYPE_L2_VLAN: UInt = 0x87u

const val IF_TYPE_L3_IPVLAN: UInt = 0x88u

const val IF_TYPE_L3_IPXVLAN: UInt = 0x89u

const val IF_TYPE_DIGITALPOWERLINE: UInt = 0x8au

const val IF_TYPE_MEDIAMAILOVERIP: UInt = 0x8bu

const val IF_TYPE_DTM: UInt = 0x8cu

const val IF_TYPE_DCN: UInt = 0x8du

const val IF_TYPE_IPFORWARD: UInt = 0x8eu

const val IF_TYPE_MSDSL: UInt = 0x8fu

const val IF_TYPE_IEEE1394: UInt = 0x90u

const val IF_TYPE_IF_GSN: UInt = 0x91u

const val IF_TYPE_DVBRCC_MACLAYER: UInt = 0x92u

const val IF_TYPE_DVBRCC_DOWNSTREAM: UInt = 0x93u

const val IF_TYPE_DVBRCC_UPSTREAM: UInt = 0x94u

const val IF_TYPE_ATM_VIRTUAL: UInt = 0x95u

const val IF_TYPE_MPLS_TUNNEL: UInt = 0x96u

const val IF_TYPE_SRP: UInt = 0x97u

const val IF_TYPE_VOICEOVERATM: UInt = 0x98u

const val IF_TYPE_VOICEOVERFRAMERELAY: UInt = 0x99u

const val IF_TYPE_IDSL: UInt = 0x9au

const val IF_TYPE_COMPOSITELINK: UInt = 0x9bu

const val IF_TYPE_SS7_SIGLINK: UInt = 0x9cu

const val IF_TYPE_PROP_WIRELESS_P2P: UInt = 0x9du

const val IF_TYPE_FR_FORWARD: UInt = 0x9eu

const val IF_TYPE_RFC1483: UInt = 0x9fu

const val IF_TYPE_USB: UInt = 0xa0u

const val IF_TYPE_IEEE8023AD_LAG: UInt = 0xa1u

const val IF_TYPE_BGP_POLICY_ACCOUNTING: UInt = 0xa2u

const val IF_TYPE_FRF16_MFR_BUNDLE: UInt = 0xa3u

const val IF_TYPE_H323_GATEKEEPER: UInt = 0xa4u

const val IF_TYPE_H323_PROXY: UInt = 0xa5u

const val IF_TYPE_MPLS: UInt = 0xa6u

const val IF_TYPE_MF_SIGLINK: UInt = 0xa7u

const val IF_TYPE_HDSL2: UInt = 0xa8u

const val IF_TYPE_SHDSL: UInt = 0xa9u

const val IF_TYPE_DS1_FDL: UInt = 0xaau

const val IF_TYPE_POS: UInt = 0xabu

const val IF_TYPE_DVB_ASI_IN: UInt = 0xacu

const val IF_TYPE_DVB_ASI_OUT: UInt = 0xadu

const val IF_TYPE_PLC: UInt = 0xaeu

const val IF_TYPE_NFAS: UInt = 0xafu

const val IF_TYPE_TR008: UInt = 0xb0u

const val IF_TYPE_GR303_RDT: UInt = 0xb1u

const val IF_TYPE_GR303_IDT: UInt = 0xb2u

const val IF_TYPE_ISUP: UInt = 0xb3u

const val IF_TYPE_PROP_DOCS_WIRELESS_MACLAYER: UInt = 0xb4u

const val IF_TYPE_PROP_DOCS_WIRELESS_DOWNSTREAM: UInt = 0xb5u

const val IF_TYPE_PROP_DOCS_WIRELESS_UPSTREAM: UInt = 0xb6u

const val IF_TYPE_HIPERLAN2: UInt = 0xb7u

const val IF_TYPE_PROP_BWA_P2MP: UInt = 0xb8u

const val IF_TYPE_SONET_OVERHEAD_CHANNEL: UInt = 0xb9u

const val IF_TYPE_DIGITAL_WRAPPER_OVERHEAD_CHANNEL: UInt = 0xbau

const val IF_TYPE_AAL2: UInt = 0xbbu

const val IF_TYPE_RADIO_MAC: UInt = 0xbcu

const val IF_TYPE_ATM_RADIO: UInt = 0xbdu

const val IF_TYPE_IMT: UInt = 0xbeu

const val IF_TYPE_MVL: UInt = 0xbfu

const val IF_TYPE_REACH_DSL: UInt = 0xc0u

const val IF_TYPE_FR_DLCI_ENDPT: UInt = 0xc1u

const val IF_TYPE_ATM_VCI_ENDPT: UInt = 0xc2u

const val IF_TYPE_OPTICAL_CHANNEL: UInt = 0xc3u

const val IF_TYPE_OPTICAL_TRANSPORT: UInt = 0xc4u

const val IF_TYPE_IEEE80216_WMAN: UInt = 0xedu

const val IF_TYPE_WWANPP: UInt = 0xf3u

const val IF_TYPE_WWANPP2: UInt = 0xf4u

const val IF_TYPE_IEEE802154: UInt = 0x103u

const val IF_TYPE_XBOX_WIRELESS: UInt = 0x119u

const val MAX_IF_TYPE: UInt = 0x119u

const val IF_CHECK_NONE: UInt = 0x0u

const val IF_CHECK_MCAST: UInt = 0x1u

const val IF_CHECK_SEND: UInt = 0x2u

const val IF_CONNECTION_DEDICATED: UInt = 0x1u

const val IF_CONNECTION_PASSIVE: UInt = 0x2u

const val IF_CONNECTION_DEMAND: UInt = 0x3u

const val IF_ADMIN_STATUS_UP: UInt = 0x1u

const val IF_ADMIN_STATUS_DOWN: UInt = 0x2u

const val IF_ADMIN_STATUS_TESTING: UInt = 0x3u

const val MIB_IF_TYPE_OTHER: UInt = 0x1u

const val MIB_IF_TYPE_ETHERNET: UInt = 0x6u

const val MIB_IF_TYPE_TOKENRING: UInt = 0x9u

const val MIB_IF_TYPE_FDDI: UInt = 0xfu

const val MIB_IF_TYPE_PPP: UInt = 0x17u

const val MIB_IF_TYPE_LOOPBACK: UInt = 0x18u

const val MIB_IF_TYPE_SLIP: UInt = 0x1cu

const val MIB_IF_ADMIN_STATUS_UP: UInt = 0x1u

const val MIB_IF_ADMIN_STATUS_DOWN: UInt = 0x2u

const val MIB_IF_ADMIN_STATUS_TESTING: UInt = 0x3u

const val MIB_IPADDR_PRIMARY: UInt = 0x1u

const val MIB_IPADDR_DYNAMIC: UInt = 0x4u

const val MIB_IPADDR_DISCONNECTED: UInt = 0x8u

const val MIB_IPADDR_DELETED: UInt = 0x40u

const val MIB_IPADDR_TRANSIENT: UInt = 0x80u

const val MIB_IPADDR_DNS_ELIGIBLE: UInt = 0x100u

const val MIB_IPROUTE_METRIC_UNUSED: UInt = 0xffffffffu

const val MIB_USE_CURRENT_TTL: UInt = 0xffffffffu

const val MIB_USE_CURRENT_FORWARDING: UInt = 0xffffffffu

const val ICMP6_INFOMSG_MASK: UInt = 0x80u

const val IPRTRMGR_PID: UInt = 0x2710u

const val IF_NUMBER: UInt = 0x0u

const val IF_TABLE: UInt = 0x1u

const val IF_ROW: UInt = 0x2u

const val IP_STATS: UInt = 0x3u

const val IP_ADDRTABLE: UInt = 0x4u

const val IP_ADDRROW: UInt = 0x5u

const val IP_FORWARDNUMBER: UInt = 0x6u

const val IP_FORWARDTABLE: UInt = 0x7u

const val IP_FORWARDROW: UInt = 0x8u

const val IP_NETTABLE: UInt = 0x9u

const val IP_NETROW: UInt = 0xau

const val ICMP_STATS: UInt = 0xbu

const val TCP_STATS: UInt = 0xcu

const val TCP_TABLE: UInt = 0xdu

const val TCP_ROW: UInt = 0xeu

const val UDP_STATS: UInt = 0xfu

const val UDP_TABLE: UInt = 0x10u

const val UDP_ROW: UInt = 0x11u

const val MCAST_MFE: UInt = 0x12u

const val MCAST_MFE_STATS: UInt = 0x13u

const val BEST_IF: UInt = 0x14u

const val BEST_ROUTE: UInt = 0x15u

const val PROXY_ARP: UInt = 0x16u

const val MCAST_IF_ENTRY: UInt = 0x17u

const val MCAST_GLOBAL: UInt = 0x18u

const val IF_STATUS: UInt = 0x19u

const val MCAST_BOUNDARY: UInt = 0x1au

const val MCAST_SCOPE: UInt = 0x1bu

const val DEST_MATCHING: UInt = 0x1cu

const val DEST_LONGER: UInt = 0x1du

const val DEST_SHORTER: UInt = 0x1eu

const val ROUTE_MATCHING: UInt = 0x1fu

const val ROUTE_LONGER: UInt = 0x20u

const val ROUTE_SHORTER: UInt = 0x21u

const val ROUTE_STATE: UInt = 0x22u

const val MCAST_MFE_STATS_EX: UInt = 0x23u

const val IP6_STATS: UInt = 0x24u

const val UDP6_STATS: UInt = 0x25u

const val TCP6_STATS: UInt = 0x26u

const val NUMBER_OF_EXPORTED_VARIABLES: UInt = 0x27u

const val MAX_SCOPE_NAME_LEN: UInt = 0xffu

const val MAX_MIB_OFFSET: UInt = 0x8u

const val MIB_INVALID_TEREDO_PORT_NUMBER: UInt = 0x0u

const val DNS_SETTINGS_VERSION1: UInt = 0x1u

const val DNS_SETTINGS_VERSION2: UInt = 0x2u

const val DNS_INTERFACE_SETTINGS_VERSION1: UInt = 0x1u

const val DNS_INTERFACE_SETTINGS_VERSION2: UInt = 0x2u

const val DNS_INTERFACE_SETTINGS_VERSION3: UInt = 0x3u

const val DNS_INTERFACE_SETTINGS_VERSION4: UInt = 0x4u

const val DNS_SETTING_IPV6: UInt = 0x1u

const val DNS_SETTING_NAMESERVER: UInt = 0x2u

const val DNS_SETTING_SEARCHLIST: UInt = 0x4u

const val DNS_SETTING_REGISTRATION_ENABLED: UInt = 0x8u

const val DNS_SETTING_REGISTER_ADAPTER_NAME: UInt = 0x10u

const val DNS_SETTING_DOMAIN: UInt = 0x20u

const val DNS_SETTING_HOSTNAME: UInt = 0x40u

const val DNS_SETTINGS_ENABLE_LLMNR: UInt = 0x80u

const val DNS_SETTINGS_QUERY_ADAPTER_NAME: UInt = 0x100u

const val DNS_SETTING_PROFILE_NAMESERVER: UInt = 0x200u

const val DNS_SETTING_DISABLE_UNCONSTRAINED_QUERIES: UInt = 0x400u

const val DNS_SETTING_SUPPLEMENTAL_SEARCH_LIST: UInt = 0x800u

const val DNS_SETTING_DOH: UInt = 0x1000u

const val DNS_SETTING_DOH_PROFILE: UInt = 0x2000u

const val DNS_SETTING_ENCRYPTED_DNS_ADAPTER_FLAGS: UInt = 0x4000u

const val DNS_SETTING_DDR: UInt = 0x8000u

const val DNS_SETTING_DOT: UInt = 0x10000u

const val DNS_SETTING_DOT_PROFILE: UInt = 0x20000u

const val DNS_ENABLE_DOH: UInt = 0x1u

const val DNS_DOH_POLICY_NOT_CONFIGURED: UInt = 0x4u

const val DNS_DOH_POLICY_DISABLE: UInt = 0x8u

const val DNS_DOH_POLICY_AUTO: UInt = 0x10u

const val DNS_DOH_POLICY_REQUIRED: UInt = 0x20u

const val DNS_ENCRYPTION_POLICY_NOT_CONFIGURED: UInt = 0x4u

const val DNS_ENCRYPTION_POLICY_DISABLE: UInt = 0x8u

const val DNS_ENCRYPTION_POLICY_AUTO: UInt = 0x10u

const val DNS_ENCRYPTION_POLICY_REQUIRED: UInt = 0x20u

const val DNS_ENABLE_DDR: UInt = 0x40u

const val DNS_ENABLE_DOT: UInt = 0x80u

const val DNS_DOT_POLICY_BLOCK: UInt = 0x100u

const val DNS_DOH_POLICY_BLOCK: UInt = 0x200u

const val DNS_ENABLE_DNR: UInt = 0x400u

const val DNS_SERVER_PROPERTY_VERSION1: UInt = 0x1u

const val DNS_DOH_SERVER_SETTINGS_ENABLE_AUTO: UInt = 0x1u

const val DNS_DOH_SERVER_SETTINGS_ENABLE: UInt = 0x2u

const val DNS_DOH_SERVER_SETTINGS_FALLBACK_TO_UDP: UInt = 0x4u

const val DNS_DOH_AUTO_UPGRADE_SERVER: UInt = 0x8u

const val DNS_DOH_SERVER_SETTINGS_ENABLE_DDR: UInt = 0x10u

const val DNS_DOH_SERVER_SETTINGS_MAKE_DDR_NON_BLOCKING: UInt = 0x20u

const val DNS_DOT_SERVER_SETTINGS_ENABLE: UInt = 0x1u

const val DNS_DOT_SERVER_SETTINGS_FALLBACK_TO_UDP: UInt = 0x2u

const val DNS_DOT_AUTO_UPGRADE_SERVER: UInt = 0x4u

const val DNS_DOT_SERVER_SETTINGS_ENABLE_AUTO: UInt = 0x8u

const val DNS_DOT_SERVER_SETTINGS_ENABLE_DDR: UInt = 0x10u

const val DNS_DOT_SERVER_SETTINGS_MAKE_DDR_NON_BLOCKING: UInt = 0x20u

const val DNS_DDR_ADAPTER_ENABLE_DOH: UInt = 0x1u

const val DNS_DDR_ADAPTER_ENABLE: UInt = 0x1u

const val DNS_DDR_ADAPTER_ENABLE_UDP_FALLBACK: UInt = 0x2u

const val DNS_DDR_ADAPTER_MAKE_DDR_NON_BLOCKING: UInt = 0x4u

const val TCPIP_OWNING_MODULE_SIZE: UInt = 0x10u

const val FILTER_ICMP_TYPE_ANY: UByte = 255u

const val FILTER_ICMP_CODE_ANY: UByte = 255u

const val FD_FLAGS_NOSYN: UInt = 0x1u

const val FD_FLAGS_ALLFLAGS: UInt = 0x1u

const val LB_SRC_ADDR_USE_SRCADDR_FLAG: UInt = 0x1u

const val LB_SRC_ADDR_USE_DSTADDR_FLAG: UInt = 0x2u

const val LB_DST_ADDR_USE_SRCADDR_FLAG: UInt = 0x4u

const val LB_DST_ADDR_USE_DSTADDR_FLAG: UInt = 0x8u

const val LB_SRC_MASK_LATE_FLAG: UInt = 0x10u

const val LB_DST_MASK_LATE_FLAG: UInt = 0x20u

const val ERROR_BASE: UInt = 0x59d8u

const val PFERROR_NO_PF_INTERFACE: UInt = 0x59d8u

const val PFERROR_NO_FILTERS_GIVEN: UInt = 0x59d9u

const val PFERROR_BUFFER_TOO_SMALL: UInt = 0x59dau

const val ERROR_IPV6_NOT_IMPLEMENTED: UInt = 0x59dbu

const val IP_EXPORT_INCLUDED: UInt = 0x1u

const val MAX_ADAPTER_NAME: UInt = 0x80u

const val IP_STATUS_BASE: UInt = 0x2af8u

const val IP_SUCCESS: UInt = 0x0u

const val IP_BUF_TOO_SMALL: UInt = 0x2af9u

const val IP_DEST_NET_UNREACHABLE: UInt = 0x2afau

const val IP_DEST_HOST_UNREACHABLE: UInt = 0x2afbu

const val IP_DEST_PROT_UNREACHABLE: UInt = 0x2afcu

const val IP_DEST_PORT_UNREACHABLE: UInt = 0x2afdu

const val IP_NO_RESOURCES: UInt = 0x2afeu

const val IP_BAD_OPTION: UInt = 0x2affu

const val IP_HW_ERROR: UInt = 0x2b00u

const val IP_PACKET_TOO_BIG: UInt = 0x2b01u

const val IP_REQ_TIMED_OUT: UInt = 0x2b02u

const val IP_BAD_REQ: UInt = 0x2b03u

const val IP_BAD_ROUTE: UInt = 0x2b04u

const val IP_TTL_EXPIRED_TRANSIT: UInt = 0x2b05u

const val IP_TTL_EXPIRED_REASSEM: UInt = 0x2b06u

const val IP_PARAM_PROBLEM: UInt = 0x2b07u

const val IP_SOURCE_QUENCH: UInt = 0x2b08u

const val IP_OPTION_TOO_BIG: UInt = 0x2b09u

const val IP_BAD_DESTINATION: UInt = 0x2b0au

const val IP_DEST_NO_ROUTE: UInt = 0x2afau

const val IP_DEST_ADDR_UNREACHABLE: UInt = 0x2afbu

const val IP_DEST_PROHIBITED: UInt = 0x2afcu

const val IP_HOP_LIMIT_EXCEEDED: UInt = 0x2b05u

const val IP_REASSEMBLY_TIME_EXCEEDED: UInt = 0x2b06u

const val IP_PARAMETER_PROBLEM: UInt = 0x2b07u

const val IP_DEST_UNREACHABLE: UInt = 0x2b20u

const val IP_TIME_EXCEEDED: UInt = 0x2b21u

const val IP_BAD_HEADER: UInt = 0x2b22u

const val IP_UNRECOGNIZED_NEXT_HEADER: UInt = 0x2b23u

const val IP_ICMP_ERROR: UInt = 0x2b24u

const val IP_DEST_SCOPE_MISMATCH: UInt = 0x2b25u

const val IP_ADDR_DELETED: UInt = 0x2b0bu

const val IP_SPEC_MTU_CHANGE: UInt = 0x2b0cu

const val IP_MTU_CHANGE: UInt = 0x2b0du

const val IP_UNLOAD: UInt = 0x2b0eu

const val IP_ADDR_ADDED: UInt = 0x2b0fu

const val IP_MEDIA_CONNECT: UInt = 0x2b10u

const val IP_MEDIA_DISCONNECT: UInt = 0x2b11u

const val IP_BIND_ADAPTER: UInt = 0x2b12u

const val IP_UNBIND_ADAPTER: UInt = 0x2b13u

const val IP_DEVICE_DOES_NOT_EXIST: UInt = 0x2b14u

const val IP_DUPLICATE_ADDRESS: UInt = 0x2b15u

const val IP_INTERFACE_METRIC_CHANGE: UInt = 0x2b16u

const val IP_RECONFIG_SECFLTR: UInt = 0x2b17u

const val IP_NEGOTIATING_IPSEC: UInt = 0x2b18u

const val IP_INTERFACE_WOL_CAPABILITY_CHANGE: UInt = 0x2b19u

const val IP_DUPLICATE_IPADD: UInt = 0x2b1au

const val IP_GENERAL_FAILURE: UInt = 0x2b2au

const val MAX_IP_STATUS: UInt = 0x2b2au

const val IP_PENDING: UInt = 0x2bf7u

const val IP_FLAG_REVERSE: UInt = 0x1u

const val IP_FLAG_DF: UInt = 0x2u

const val MAX_OPT_SIZE: UInt = 0x28u

const val IOCTL_IP_RTCHANGE_NOTIFY_REQUEST: UInt = 0x65u

const val IOCTL_IP_ADDCHANGE_NOTIFY_REQUEST: UInt = 0x66u

const val IOCTL_ARP_SEND_REQUEST: UInt = 0x67u

const val IOCTL_IP_INTERFACE_INFO: UInt = 0x68u

const val IOCTL_IP_GET_BEST_INTERFACE: UInt = 0x69u

const val IOCTL_IP_UNIDIRECTIONAL_ADAPTER_ADDRESS: UInt = 0x6au

const val INTERFACE_TIMESTAMP_CAPABILITIES_VERSION_1: UInt = 0x1u

const val INTERFACE_HARDWARE_CROSSTIMESTAMP_VERSION_1: UInt = 0x1u

const val NET_STRING_IPV4_ADDRESS: UInt = 0x1u

const val NET_STRING_IPV4_SERVICE: UInt = 0x2u

const val NET_STRING_IPV4_NETWORK: UInt = 0x4u

const val NET_STRING_IPV6_ADDRESS: UInt = 0x8u

const val NET_STRING_IPV6_ADDRESS_NO_SCOPE: UInt = 0x10u

const val NET_STRING_IPV6_SERVICE: UInt = 0x20u

const val NET_STRING_IPV6_SERVICE_NO_SCOPE: UInt = 0x40u

const val NET_STRING_IPV6_NETWORK: UInt = 0x80u

const val NET_STRING_NAMED_ADDRESS: UInt = 0x100u

const val NET_STRING_NAMED_SERVICE: UInt = 0x200u

const val MAX_ADAPTER_DESCRIPTION_LENGTH: UInt = 0x80u

const val MAX_ADAPTER_NAME_LENGTH: UInt = 0x100u

const val MAX_ADAPTER_ADDRESS_LENGTH: UInt = 0x8u

const val DEFAULT_MINIMUM_ENTITIES: UInt = 0x20u

const val MAX_HOSTNAME_LEN: UInt = 0x80u

const val MAX_DOMAIN_NAME_LEN: UInt = 0x80u

const val MAX_SCOPE_ID_LEN: UInt = 0x100u

const val MAX_DHCPV6_DUID_LENGTH: UInt = 0x82u

const val MAX_DNS_SUFFIX_STRING_LENGTH: UInt = 0x100u

const val BROADCAST_NODETYPE: UInt = 0x1u

const val PEER_TO_PEER_NODETYPE: UInt = 0x2u

const val MIXED_NODETYPE: UInt = 0x4u

const val HYBRID_NODETYPE: UInt = 0x8u

const val IP_ADAPTER_ADDRESS_DNS_ELIGIBLE: UInt = 0x1u

const val IP_ADAPTER_ADDRESS_TRANSIENT: UInt = 0x2u

const val IP_ADAPTER_DDNS_ENABLED: UInt = 0x1u

const val IP_ADAPTER_REGISTER_ADAPTER_SUFFIX: UInt = 0x2u

const val IP_ADAPTER_DHCP_ENABLED: UInt = 0x4u

const val IP_ADAPTER_RECEIVE_ONLY: UInt = 0x8u

const val IP_ADAPTER_NO_MULTICAST: UInt = 0x10u

const val IP_ADAPTER_IPV6_OTHER_STATEFUL_CONFIG: UInt = 0x20u

const val IP_ADAPTER_NETBIOS_OVER_TCPIP_ENABLED: UInt = 0x40u

const val IP_ADAPTER_IPV4_ENABLED: UInt = 0x80u

const val IP_ADAPTER_IPV6_ENABLED: UInt = 0x100u

const val IP_ADAPTER_IPV6_MANAGE_ADDRESS_CONFIG: UInt = 0x200u

const val GAA_FLAG_SKIP_DNS_INFO: UInt = 0x800u

const val IP_ROUTER_MANAGER_VERSION: UInt = 0x1u

const val IP_GENERAL_INFO_BASE: UInt = 0xffff0000u

const val IP_IN_FILTER_INFO: UInt = 0xffff0001u

const val IP_OUT_FILTER_INFO: UInt = 0xffff0002u

const val IP_GLOBAL_INFO: UInt = 0xffff0003u

const val IP_INTERFACE_STATUS_INFO: UInt = 0xffff0004u

const val IP_ROUTE_INFO: UInt = 0xffff0005u

const val IP_PROT_PRIORITY_INFO: UInt = 0xffff0006u

const val IP_ROUTER_DISC_INFO: UInt = 0xffff0007u

const val IP_DEMAND_DIAL_FILTER_INFO: UInt = 0xffff0009u

const val IP_MCAST_HEARBEAT_INFO: UInt = 0xffff000au

const val IP_MCAST_BOUNDARY_INFO: UInt = 0xffff000bu

const val IP_IPINIP_CFG_INFO: UInt = 0xffff000cu

const val IP_IFFILTER_INFO: UInt = 0xffff000du

const val IP_MCAST_LIMIT_INFO: UInt = 0xffff000eu

const val IPV6_GLOBAL_INFO: UInt = 0xffff000fu

const val IPV6_ROUTE_INFO: UInt = 0xffff0010u

const val IP_IN_FILTER_INFO_V6: UInt = 0xffff0011u

const val IP_OUT_FILTER_INFO_V6: UInt = 0xffff0012u

const val IP_DEMAND_DIAL_FILTER_INFO_V6: UInt = 0xffff0013u

const val IP_IFFILTER_INFO_V6: UInt = 0xffff0014u

const val IP_FILTER_ENABLE_INFO: UInt = 0xffff0015u

const val IP_FILTER_ENABLE_INFO_V6: UInt = 0xffff0016u

const val IP_PROT_PRIORITY_INFO_EX: UInt = 0xffff0017u

fun IcmpCreateFile(): COpaquePointer? = proc(procs, 0, "IPHLPAPI.dll", "IcmpCreateFile").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun Icmp6CreateFile(): COpaquePointer? = proc(procs, 1, "IPHLPAPI.dll", "Icmp6CreateFile").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun IcmpCloseHandle(IcmpHandle: CPointer<*>?): Int = proc(procs, 2, "IPHLPAPI.dll", "IcmpCloseHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(IcmpHandle))

fun IcmpCloseHandle(IcmpHandle: CValuesRef<*>?): Int = memScoped { IcmpCloseHandle(IcmpHandle?.getPointer(this)) }

fun IcmpSendEcho(IcmpHandle: CPointer<*>?, DestinationAddress: UInt, RequestData: CPointer<*>?, RequestSize: UShort, RequestOptions: CPointer<*>?, ReplyBuffer: CPointer<*>?, ReplySize: UInt, Timeout: UInt): UInt = proc(procs, 3, "IPHLPAPI.dll", "IcmpSendEcho").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(IcmpHandle), DestinationAddress.toInt(), address(RequestData), RequestSize.toInt(), address(RequestOptions), address(ReplyBuffer), ReplySize.toInt(), Timeout.toInt()).toUInt()

fun IcmpSendEcho(IcmpHandle: CValuesRef<*>?, DestinationAddress: UInt, RequestData: CValuesRef<*>?, RequestSize: UShort, RequestOptions: CValuesRef<*>?, ReplyBuffer: CValuesRef<*>?, ReplySize: UInt, Timeout: UInt): UInt = memScoped { IcmpSendEcho(IcmpHandle?.getPointer(this), DestinationAddress, RequestData?.getPointer(this), RequestSize, RequestOptions?.getPointer(this), ReplyBuffer?.getPointer(this), ReplySize, Timeout) }

fun IcmpSendEcho2(IcmpHandle: CPointer<*>?, Event: CPointer<*>?, ApcRoutine: CPointer<*>?, ApcContext: CPointer<*>?, DestinationAddress: UInt, RequestData: CPointer<*>?, RequestSize: UShort, RequestOptions: CPointer<*>?, ReplyBuffer: CPointer<*>?, ReplySize: UInt, Timeout: UInt): UInt = proc(procs, 4, "IPHLPAPI.dll", "IcmpSendEcho2").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(IcmpHandle), address(Event), address(ApcRoutine), address(ApcContext), DestinationAddress.toInt(), address(RequestData), RequestSize.toInt(), address(RequestOptions), address(ReplyBuffer), ReplySize.toInt(), Timeout.toInt()).toUInt()

fun IcmpSendEcho2(IcmpHandle: CValuesRef<*>?, Event: CValuesRef<*>?, ApcRoutine: CValuesRef<*>?, ApcContext: CValuesRef<*>?, DestinationAddress: UInt, RequestData: CValuesRef<*>?, RequestSize: UShort, RequestOptions: CValuesRef<*>?, ReplyBuffer: CValuesRef<*>?, ReplySize: UInt, Timeout: UInt): UInt = memScoped { IcmpSendEcho2(IcmpHandle?.getPointer(this), Event?.getPointer(this), ApcRoutine?.getPointer(this), ApcContext?.getPointer(this), DestinationAddress, RequestData?.getPointer(this), RequestSize, RequestOptions?.getPointer(this), ReplyBuffer?.getPointer(this), ReplySize, Timeout) }

fun IcmpSendEcho2Ex(IcmpHandle: CPointer<*>?, Event: CPointer<*>?, ApcRoutine: CPointer<*>?, ApcContext: CPointer<*>?, SourceAddress: UInt, DestinationAddress: UInt, RequestData: CPointer<*>?, RequestSize: UShort, RequestOptions: CPointer<*>?, ReplyBuffer: CPointer<*>?, ReplySize: UInt, Timeout: UInt): UInt = proc(procs, 5, "IPHLPAPI.dll", "IcmpSendEcho2Ex").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(IcmpHandle), address(Event), address(ApcRoutine), address(ApcContext), SourceAddress.toInt(), DestinationAddress.toInt(), address(RequestData), RequestSize.toInt(), address(RequestOptions), address(ReplyBuffer), ReplySize.toInt(), Timeout.toInt()).toUInt()

fun IcmpSendEcho2Ex(IcmpHandle: CValuesRef<*>?, Event: CValuesRef<*>?, ApcRoutine: CValuesRef<*>?, ApcContext: CValuesRef<*>?, SourceAddress: UInt, DestinationAddress: UInt, RequestData: CValuesRef<*>?, RequestSize: UShort, RequestOptions: CValuesRef<*>?, ReplyBuffer: CValuesRef<*>?, ReplySize: UInt, Timeout: UInt): UInt = memScoped { IcmpSendEcho2Ex(IcmpHandle?.getPointer(this), Event?.getPointer(this), ApcRoutine?.getPointer(this), ApcContext?.getPointer(this), SourceAddress, DestinationAddress, RequestData?.getPointer(this), RequestSize, RequestOptions?.getPointer(this), ReplyBuffer?.getPointer(this), ReplySize, Timeout) }

fun Icmp6SendEcho2(IcmpHandle: CPointer<*>?, Event: CPointer<*>?, ApcRoutine: CPointer<*>?, ApcContext: CPointer<*>?, SourceAddress: CPointer<*>?, DestinationAddress: CPointer<*>?, RequestData: CPointer<*>?, RequestSize: UShort, RequestOptions: CPointer<*>?, ReplyBuffer: CPointer<*>?, ReplySize: UInt, Timeout: UInt): UInt = proc(procs, 6, "IPHLPAPI.dll", "Icmp6SendEcho2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(IcmpHandle), address(Event), address(ApcRoutine), address(ApcContext), address(SourceAddress), address(DestinationAddress), address(RequestData), RequestSize.toInt(), address(RequestOptions), address(ReplyBuffer), ReplySize.toInt(), Timeout.toInt()).toUInt()

fun Icmp6SendEcho2(IcmpHandle: CValuesRef<*>?, Event: CValuesRef<*>?, ApcRoutine: CValuesRef<*>?, ApcContext: CValuesRef<*>?, SourceAddress: CValuesRef<*>?, DestinationAddress: CValuesRef<*>?, RequestData: CValuesRef<*>?, RequestSize: UShort, RequestOptions: CValuesRef<*>?, ReplyBuffer: CValuesRef<*>?, ReplySize: UInt, Timeout: UInt): UInt = memScoped { Icmp6SendEcho2(IcmpHandle?.getPointer(this), Event?.getPointer(this), ApcRoutine?.getPointer(this), ApcContext?.getPointer(this), SourceAddress?.getPointer(this), DestinationAddress?.getPointer(this), RequestData?.getPointer(this), RequestSize, RequestOptions?.getPointer(this), ReplyBuffer?.getPointer(this), ReplySize, Timeout) }

fun IcmpParseReplies(ReplyBuffer: CPointer<*>?, ReplySize: UInt): UInt = proc(procs, 7, "IPHLPAPI.dll", "IcmpParseReplies").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ReplyBuffer), ReplySize.toInt()).toUInt()

fun IcmpParseReplies(ReplyBuffer: CValuesRef<*>?, ReplySize: UInt): UInt = memScoped { IcmpParseReplies(ReplyBuffer?.getPointer(this), ReplySize) }

fun Icmp6ParseReplies(ReplyBuffer: CPointer<*>?, ReplySize: UInt): UInt = proc(procs, 8, "IPHLPAPI.dll", "Icmp6ParseReplies").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ReplyBuffer), ReplySize.toInt()).toUInt()

fun Icmp6ParseReplies(ReplyBuffer: CValuesRef<*>?, ReplySize: UInt): UInt = memScoped { Icmp6ParseReplies(ReplyBuffer?.getPointer(this), ReplySize) }

fun GetNumberOfInterfaces(pdwNumIf: CPointer<*>?): UInt = proc(procs, 9, "IPHLPAPI.dll", "GetNumberOfInterfaces").toCPointer<CFunction<(Long) -> Int>>()!!(address(pdwNumIf)).toUInt()

fun GetNumberOfInterfaces(pdwNumIf: CValuesRef<*>?): UInt = memScoped { GetNumberOfInterfaces(pdwNumIf?.getPointer(this)) }

fun GetIfEntry(pIfRow: CPointer<*>?): UInt = proc(procs, 10, "IPHLPAPI.dll", "GetIfEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pIfRow)).toUInt()

fun GetIfEntry(pIfRow: CValuesRef<*>?): UInt = memScoped { GetIfEntry(pIfRow?.getPointer(this)) }

fun GetIfTable(pIfTable: CPointer<*>?, pdwSize: CPointer<*>?, bOrder: Int): UInt = proc(procs, 11, "IPHLPAPI.dll", "GetIfTable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pIfTable), address(pdwSize), bOrder).toUInt()

fun GetIfTable(pIfTable: CValuesRef<*>?, pdwSize: CValuesRef<*>?, bOrder: Int): UInt = memScoped { GetIfTable(pIfTable?.getPointer(this), pdwSize?.getPointer(this), bOrder) }

fun GetIpAddrTable(pIpAddrTable: CPointer<*>?, pdwSize: CPointer<*>?, bOrder: Int): UInt = proc(procs, 12, "IPHLPAPI.dll", "GetIpAddrTable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pIpAddrTable), address(pdwSize), bOrder).toUInt()

fun GetIpAddrTable(pIpAddrTable: CValuesRef<*>?, pdwSize: CValuesRef<*>?, bOrder: Int): UInt = memScoped { GetIpAddrTable(pIpAddrTable?.getPointer(this), pdwSize?.getPointer(this), bOrder) }

fun GetIpNetTable(IpNetTable: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 13, "IPHLPAPI.dll", "GetIpNetTable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(IpNetTable), address(SizePointer), Order).toUInt()

fun GetIpNetTable(IpNetTable: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetIpNetTable(IpNetTable?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetIpForwardTable(pIpForwardTable: CPointer<*>?, pdwSize: CPointer<*>?, bOrder: Int): UInt = proc(procs, 14, "IPHLPAPI.dll", "GetIpForwardTable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pIpForwardTable), address(pdwSize), bOrder).toUInt()

fun GetIpForwardTable(pIpForwardTable: CValuesRef<*>?, pdwSize: CValuesRef<*>?, bOrder: Int): UInt = memScoped { GetIpForwardTable(pIpForwardTable?.getPointer(this), pdwSize?.getPointer(this), bOrder) }

fun GetTcpTable(TcpTable: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 15, "IPHLPAPI.dll", "GetTcpTable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TcpTable), address(SizePointer), Order).toUInt()

fun GetTcpTable(TcpTable: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetTcpTable(TcpTable?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetExtendedTcpTable(pTcpTable: CPointer<*>?, pdwSize: CPointer<*>?, bOrder: Int, ulAf: UInt, TableClass: Int, Reserved: UInt): UInt = proc(procs, 16, "IPHLPAPI.dll", "GetExtendedTcpTable").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(pTcpTable), address(pdwSize), bOrder, ulAf.toInt(), TableClass, Reserved.toInt()).toUInt()

fun GetExtendedTcpTable(pTcpTable: CValuesRef<*>?, pdwSize: CValuesRef<*>?, bOrder: Int, ulAf: UInt, TableClass: Int, Reserved: UInt): UInt = memScoped { GetExtendedTcpTable(pTcpTable?.getPointer(this), pdwSize?.getPointer(this), bOrder, ulAf, TableClass, Reserved) }

fun GetOwnerModuleFromTcpEntry(pTcpEntry: CPointer<*>?, Class: Int, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): UInt = proc(procs, 17, "IPHLPAPI.dll", "GetOwnerModuleFromTcpEntry").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pTcpEntry), Class, address(pBuffer), address(pdwSize)).toUInt()

fun GetOwnerModuleFromTcpEntry(pTcpEntry: CValuesRef<*>?, Class: Int, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): UInt = memScoped { GetOwnerModuleFromTcpEntry(pTcpEntry?.getPointer(this), Class, pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun GetUdpTable(UdpTable: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 18, "IPHLPAPI.dll", "GetUdpTable").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(UdpTable), address(SizePointer), Order).toUInt()

fun GetUdpTable(UdpTable: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetUdpTable(UdpTable?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetExtendedUdpTable(pUdpTable: CPointer<*>?, pdwSize: CPointer<*>?, bOrder: Int, ulAf: UInt, TableClass: Int, Reserved: UInt): UInt = proc(procs, 19, "IPHLPAPI.dll", "GetExtendedUdpTable").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(pUdpTable), address(pdwSize), bOrder, ulAf.toInt(), TableClass, Reserved.toInt()).toUInt()

fun GetExtendedUdpTable(pUdpTable: CValuesRef<*>?, pdwSize: CValuesRef<*>?, bOrder: Int, ulAf: UInt, TableClass: Int, Reserved: UInt): UInt = memScoped { GetExtendedUdpTable(pUdpTable?.getPointer(this), pdwSize?.getPointer(this), bOrder, ulAf, TableClass, Reserved) }

fun GetOwnerModuleFromUdpEntry(pUdpEntry: CPointer<*>?, Class: Int, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): UInt = proc(procs, 20, "IPHLPAPI.dll", "GetOwnerModuleFromUdpEntry").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pUdpEntry), Class, address(pBuffer), address(pdwSize)).toUInt()

fun GetOwnerModuleFromUdpEntry(pUdpEntry: CValuesRef<*>?, Class: Int, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): UInt = memScoped { GetOwnerModuleFromUdpEntry(pUdpEntry?.getPointer(this), Class, pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun GetTcpTable2(TcpTable: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 21, "IPHLPAPI.dll", "GetTcpTable2").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TcpTable), address(SizePointer), Order).toUInt()

fun GetTcpTable2(TcpTable: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetTcpTable2(TcpTable?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetTcp6Table(TcpTable: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 22, "IPHLPAPI.dll", "GetTcp6Table").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TcpTable), address(SizePointer), Order).toUInt()

fun GetTcp6Table(TcpTable: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetTcp6Table(TcpTable?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetTcp6Table2(TcpTable: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 23, "IPHLPAPI.dll", "GetTcp6Table2").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(TcpTable), address(SizePointer), Order).toUInt()

fun GetTcp6Table2(TcpTable: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetTcp6Table2(TcpTable?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetPerTcpConnectionEStats(Row: CPointer<*>?, EstatsType: Int, Rw: CPointer<*>?, RwVersion: UInt, RwSize: UInt, Ros: CPointer<*>?, RosVersion: UInt, RosSize: UInt, Rod: CPointer<*>?, RodVersion: UInt, RodSize: UInt): UInt = proc(procs, 24, "IPHLPAPI.dll", "GetPerTcpConnectionEStats").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(Row), EstatsType, address(Rw), RwVersion.toInt(), RwSize.toInt(), address(Ros), RosVersion.toInt(), RosSize.toInt(), address(Rod), RodVersion.toInt(), RodSize.toInt()).toUInt()

fun GetPerTcpConnectionEStats(Row: CValuesRef<*>?, EstatsType: Int, Rw: CValuesRef<*>?, RwVersion: UInt, RwSize: UInt, Ros: CValuesRef<*>?, RosVersion: UInt, RosSize: UInt, Rod: CValuesRef<*>?, RodVersion: UInt, RodSize: UInt): UInt = memScoped { GetPerTcpConnectionEStats(Row?.getPointer(this), EstatsType, Rw?.getPointer(this), RwVersion, RwSize, Ros?.getPointer(this), RosVersion, RosSize, Rod?.getPointer(this), RodVersion, RodSize) }

fun SetPerTcpConnectionEStats(Row: CPointer<*>?, EstatsType: Int, Rw: CPointer<*>?, RwVersion: UInt, RwSize: UInt, Offset: UInt): UInt = proc(procs, 25, "IPHLPAPI.dll", "SetPerTcpConnectionEStats").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(Row), EstatsType, address(Rw), RwVersion.toInt(), RwSize.toInt(), Offset.toInt()).toUInt()

fun SetPerTcpConnectionEStats(Row: CValuesRef<*>?, EstatsType: Int, Rw: CValuesRef<*>?, RwVersion: UInt, RwSize: UInt, Offset: UInt): UInt = memScoped { SetPerTcpConnectionEStats(Row?.getPointer(this), EstatsType, Rw?.getPointer(this), RwVersion, RwSize, Offset) }

fun GetPerTcp6ConnectionEStats(Row: CPointer<*>?, EstatsType: Int, Rw: CPointer<*>?, RwVersion: UInt, RwSize: UInt, Ros: CPointer<*>?, RosVersion: UInt, RosSize: UInt, Rod: CPointer<*>?, RodVersion: UInt, RodSize: UInt): UInt = proc(procs, 26, "IPHLPAPI.dll", "GetPerTcp6ConnectionEStats").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(Row), EstatsType, address(Rw), RwVersion.toInt(), RwSize.toInt(), address(Ros), RosVersion.toInt(), RosSize.toInt(), address(Rod), RodVersion.toInt(), RodSize.toInt()).toUInt()

fun GetPerTcp6ConnectionEStats(Row: CValuesRef<*>?, EstatsType: Int, Rw: CValuesRef<*>?, RwVersion: UInt, RwSize: UInt, Ros: CValuesRef<*>?, RosVersion: UInt, RosSize: UInt, Rod: CValuesRef<*>?, RodVersion: UInt, RodSize: UInt): UInt = memScoped { GetPerTcp6ConnectionEStats(Row?.getPointer(this), EstatsType, Rw?.getPointer(this), RwVersion, RwSize, Ros?.getPointer(this), RosVersion, RosSize, Rod?.getPointer(this), RodVersion, RodSize) }

fun SetPerTcp6ConnectionEStats(Row: CPointer<*>?, EstatsType: Int, Rw: CPointer<*>?, RwVersion: UInt, RwSize: UInt, Offset: UInt): UInt = proc(procs, 27, "IPHLPAPI.dll", "SetPerTcp6ConnectionEStats").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(Row), EstatsType, address(Rw), RwVersion.toInt(), RwSize.toInt(), Offset.toInt()).toUInt()

fun SetPerTcp6ConnectionEStats(Row: CValuesRef<*>?, EstatsType: Int, Rw: CValuesRef<*>?, RwVersion: UInt, RwSize: UInt, Offset: UInt): UInt = memScoped { SetPerTcp6ConnectionEStats(Row?.getPointer(this), EstatsType, Rw?.getPointer(this), RwVersion, RwSize, Offset) }

fun GetOwnerModuleFromTcp6Entry(pTcpEntry: CPointer<*>?, Class: Int, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): UInt = proc(procs, 28, "IPHLPAPI.dll", "GetOwnerModuleFromTcp6Entry").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pTcpEntry), Class, address(pBuffer), address(pdwSize)).toUInt()

fun GetOwnerModuleFromTcp6Entry(pTcpEntry: CValuesRef<*>?, Class: Int, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): UInt = memScoped { GetOwnerModuleFromTcp6Entry(pTcpEntry?.getPointer(this), Class, pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun GetUdp6Table(Udp6Table: CPointer<*>?, SizePointer: CPointer<*>?, Order: Int): UInt = proc(procs, 29, "IPHLPAPI.dll", "GetUdp6Table").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Udp6Table), address(SizePointer), Order).toUInt()

fun GetUdp6Table(Udp6Table: CValuesRef<*>?, SizePointer: CValuesRef<*>?, Order: Int): UInt = memScoped { GetUdp6Table(Udp6Table?.getPointer(this), SizePointer?.getPointer(this), Order) }

fun GetOwnerModuleFromUdp6Entry(pUdpEntry: CPointer<*>?, Class: Int, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): UInt = proc(procs, 30, "IPHLPAPI.dll", "GetOwnerModuleFromUdp6Entry").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pUdpEntry), Class, address(pBuffer), address(pdwSize)).toUInt()

fun GetOwnerModuleFromUdp6Entry(pUdpEntry: CValuesRef<*>?, Class: Int, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): UInt = memScoped { GetOwnerModuleFromUdp6Entry(pUdpEntry?.getPointer(this), Class, pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun GetOwnerModuleFromPidAndInfo(ulPid: UInt, pInfo: CPointer<*>?, Class: Int, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): UInt = proc(procs, 31, "IPHLPAPI.dll", "GetOwnerModuleFromPidAndInfo").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(ulPid.toInt(), address(pInfo), Class, address(pBuffer), address(pdwSize)).toUInt()

fun GetOwnerModuleFromPidAndInfo(ulPid: UInt, pInfo: CValuesRef<*>?, Class: Int, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): UInt = memScoped { GetOwnerModuleFromPidAndInfo(ulPid, pInfo?.getPointer(this), Class, pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun GetIpStatistics(Statistics: CPointer<*>?): UInt = proc(procs, 32, "IPHLPAPI.dll", "GetIpStatistics").toCPointer<CFunction<(Long) -> Int>>()!!(address(Statistics)).toUInt()

fun GetIpStatistics(Statistics: CValuesRef<*>?): UInt = memScoped { GetIpStatistics(Statistics?.getPointer(this)) }

fun GetIcmpStatistics(Statistics: CPointer<*>?): UInt = proc(procs, 33, "IPHLPAPI.dll", "GetIcmpStatistics").toCPointer<CFunction<(Long) -> Int>>()!!(address(Statistics)).toUInt()

fun GetIcmpStatistics(Statistics: CValuesRef<*>?): UInt = memScoped { GetIcmpStatistics(Statistics?.getPointer(this)) }

fun GetTcpStatistics(Statistics: CPointer<*>?): UInt = proc(procs, 34, "IPHLPAPI.dll", "GetTcpStatistics").toCPointer<CFunction<(Long) -> Int>>()!!(address(Statistics)).toUInt()

fun GetTcpStatistics(Statistics: CValuesRef<*>?): UInt = memScoped { GetTcpStatistics(Statistics?.getPointer(this)) }

fun GetUdpStatistics(Stats: CPointer<*>?): UInt = proc(procs, 35, "IPHLPAPI.dll", "GetUdpStatistics").toCPointer<CFunction<(Long) -> Int>>()!!(address(Stats)).toUInt()

fun GetUdpStatistics(Stats: CValuesRef<*>?): UInt = memScoped { GetUdpStatistics(Stats?.getPointer(this)) }

fun SetIpStatisticsEx(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 36, "IPHLPAPI.dll", "SetIpStatisticsEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun SetIpStatisticsEx(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { SetIpStatisticsEx(Statistics?.getPointer(this), Family) }

fun GetIpStatisticsEx(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 37, "IPHLPAPI.dll", "GetIpStatisticsEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun GetIpStatisticsEx(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { GetIpStatisticsEx(Statistics?.getPointer(this), Family) }

fun GetIcmpStatisticsEx(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 38, "IPHLPAPI.dll", "GetIcmpStatisticsEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun GetIcmpStatisticsEx(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { GetIcmpStatisticsEx(Statistics?.getPointer(this), Family) }

fun GetTcpStatisticsEx(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 39, "IPHLPAPI.dll", "GetTcpStatisticsEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun GetTcpStatisticsEx(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { GetTcpStatisticsEx(Statistics?.getPointer(this), Family) }

fun GetUdpStatisticsEx(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 40, "IPHLPAPI.dll", "GetUdpStatisticsEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun GetUdpStatisticsEx(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { GetUdpStatisticsEx(Statistics?.getPointer(this), Family) }

fun GetTcpStatisticsEx2(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 41, "IPHLPAPI.dll", "GetTcpStatisticsEx2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun GetTcpStatisticsEx2(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { GetTcpStatisticsEx2(Statistics?.getPointer(this), Family) }

fun GetUdpStatisticsEx2(Statistics: CPointer<*>?, Family: UInt): UInt = proc(procs, 42, "IPHLPAPI.dll", "GetUdpStatisticsEx2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Statistics), Family.toInt()).toUInt()

fun GetUdpStatisticsEx2(Statistics: CValuesRef<*>?, Family: UInt): UInt = memScoped { GetUdpStatisticsEx2(Statistics?.getPointer(this), Family) }

fun SetIfEntry(pIfRow: CPointer<*>?): UInt = proc(procs, 43, "IPHLPAPI.dll", "SetIfEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pIfRow)).toUInt()

fun SetIfEntry(pIfRow: CValuesRef<*>?): UInt = memScoped { SetIfEntry(pIfRow?.getPointer(this)) }

fun CreateIpForwardEntry(pRoute: CPointer<*>?): UInt = proc(procs, 44, "IPHLPAPI.dll", "CreateIpForwardEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRoute)).toUInt()

fun CreateIpForwardEntry(pRoute: CValuesRef<*>?): UInt = memScoped { CreateIpForwardEntry(pRoute?.getPointer(this)) }

fun SetIpForwardEntry(pRoute: CPointer<*>?): UInt = proc(procs, 45, "IPHLPAPI.dll", "SetIpForwardEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRoute)).toUInt()

fun SetIpForwardEntry(pRoute: CValuesRef<*>?): UInt = memScoped { SetIpForwardEntry(pRoute?.getPointer(this)) }

fun DeleteIpForwardEntry(pRoute: CPointer<*>?): UInt = proc(procs, 46, "IPHLPAPI.dll", "DeleteIpForwardEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRoute)).toUInt()

fun DeleteIpForwardEntry(pRoute: CValuesRef<*>?): UInt = memScoped { DeleteIpForwardEntry(pRoute?.getPointer(this)) }

fun SetIpStatistics(pIpStats: CPointer<*>?): UInt = proc(procs, 47, "IPHLPAPI.dll", "SetIpStatistics").toCPointer<CFunction<(Long) -> Int>>()!!(address(pIpStats)).toUInt()

fun SetIpStatistics(pIpStats: CValuesRef<*>?): UInt = memScoped { SetIpStatistics(pIpStats?.getPointer(this)) }

fun SetIpTTL(nTTL: UInt): UInt = proc(procs, 48, "IPHLPAPI.dll", "SetIpTTL").toCPointer<CFunction<(Int) -> Int>>()!!(nTTL.toInt()).toUInt()

fun CreateIpNetEntry(pArpEntry: CPointer<*>?): UInt = proc(procs, 49, "IPHLPAPI.dll", "CreateIpNetEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pArpEntry)).toUInt()

fun CreateIpNetEntry(pArpEntry: CValuesRef<*>?): UInt = memScoped { CreateIpNetEntry(pArpEntry?.getPointer(this)) }

fun SetIpNetEntry(pArpEntry: CPointer<*>?): UInt = proc(procs, 50, "IPHLPAPI.dll", "SetIpNetEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pArpEntry)).toUInt()

fun SetIpNetEntry(pArpEntry: CValuesRef<*>?): UInt = memScoped { SetIpNetEntry(pArpEntry?.getPointer(this)) }

fun DeleteIpNetEntry(pArpEntry: CPointer<*>?): UInt = proc(procs, 51, "IPHLPAPI.dll", "DeleteIpNetEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pArpEntry)).toUInt()

fun DeleteIpNetEntry(pArpEntry: CValuesRef<*>?): UInt = memScoped { DeleteIpNetEntry(pArpEntry?.getPointer(this)) }

fun FlushIpNetTable(dwIfIndex: UInt): UInt = proc(procs, 52, "IPHLPAPI.dll", "FlushIpNetTable").toCPointer<CFunction<(Int) -> Int>>()!!(dwIfIndex.toInt()).toUInt()

fun CreateProxyArpEntry(dwAddress: UInt, dwMask: UInt, dwIfIndex: UInt): UInt = proc(procs, 53, "IPHLPAPI.dll", "CreateProxyArpEntry").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(dwAddress.toInt(), dwMask.toInt(), dwIfIndex.toInt()).toUInt()

fun DeleteProxyArpEntry(dwAddress: UInt, dwMask: UInt, dwIfIndex: UInt): UInt = proc(procs, 54, "IPHLPAPI.dll", "DeleteProxyArpEntry").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(dwAddress.toInt(), dwMask.toInt(), dwIfIndex.toInt()).toUInt()

fun SetTcpEntry(pTcpRow: CPointer<*>?): UInt = proc(procs, 55, "IPHLPAPI.dll", "SetTcpEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTcpRow)).toUInt()

fun SetTcpEntry(pTcpRow: CValuesRef<*>?): UInt = memScoped { SetTcpEntry(pTcpRow?.getPointer(this)) }

fun GetInterfaceInfo(pIfTable: CPointer<*>?, dwOutBufLen: CPointer<*>?): UInt = proc(procs, 56, "IPHLPAPI.dll", "GetInterfaceInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pIfTable), address(dwOutBufLen)).toUInt()

fun GetInterfaceInfo(pIfTable: CValuesRef<*>?, dwOutBufLen: CValuesRef<*>?): UInt = memScoped { GetInterfaceInfo(pIfTable?.getPointer(this), dwOutBufLen?.getPointer(this)) }

fun GetUniDirectionalAdapterInfo(pIPIfInfo: CPointer<*>?, dwOutBufLen: CPointer<*>?): UInt = proc(procs, 57, "IPHLPAPI.dll", "GetUniDirectionalAdapterInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pIPIfInfo), address(dwOutBufLen)).toUInt()

fun GetUniDirectionalAdapterInfo(pIPIfInfo: CValuesRef<*>?, dwOutBufLen: CValuesRef<*>?): UInt = memScoped { GetUniDirectionalAdapterInfo(pIPIfInfo?.getPointer(this), dwOutBufLen?.getPointer(this)) }

fun NhpAllocateAndGetInterfaceInfoFromStack(ppTable: CPointer<*>?, pdwCount: CPointer<*>?, bOrder: Int, hHeap: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 58, "IPHLPAPI.dll", "NhpAllocateAndGetInterfaceInfoFromStack").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(ppTable), address(pdwCount), bOrder, address(hHeap), dwFlags.toInt()).toUInt()

fun NhpAllocateAndGetInterfaceInfoFromStack(ppTable: CValuesRef<*>?, pdwCount: CValuesRef<*>?, bOrder: Int, hHeap: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { NhpAllocateAndGetInterfaceInfoFromStack(ppTable?.getPointer(this), pdwCount?.getPointer(this), bOrder, hHeap?.getPointer(this), dwFlags) }

fun GetBestInterface(dwDestAddr: UInt, pdwBestIfIndex: CPointer<*>?): UInt = proc(procs, 59, "IPHLPAPI.dll", "GetBestInterface").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwDestAddr.toInt(), address(pdwBestIfIndex)).toUInt()

fun GetBestInterface(dwDestAddr: UInt, pdwBestIfIndex: CValuesRef<*>?): UInt = memScoped { GetBestInterface(dwDestAddr, pdwBestIfIndex?.getPointer(this)) }

fun GetBestRoute(dwDestAddr: UInt, dwSourceAddr: UInt, pBestRoute: CPointer<*>?): UInt = proc(procs, 60, "IPHLPAPI.dll", "GetBestRoute").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwDestAddr.toInt(), dwSourceAddr.toInt(), address(pBestRoute)).toUInt()

fun GetBestRoute(dwDestAddr: UInt, dwSourceAddr: UInt, pBestRoute: CValuesRef<*>?): UInt = memScoped { GetBestRoute(dwDestAddr, dwSourceAddr, pBestRoute?.getPointer(this)) }

fun NotifyAddrChange(Handle: CPointer<*>?, overlapped: CPointer<*>?): UInt = proc(procs, 61, "IPHLPAPI.dll", "NotifyAddrChange").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Handle), address(overlapped)).toUInt()

fun NotifyAddrChange(Handle: CValuesRef<*>?, overlapped: CValuesRef<*>?): UInt = memScoped { NotifyAddrChange(Handle?.getPointer(this), overlapped?.getPointer(this)) }

fun NotifyRouteChange(Handle: CPointer<*>?, overlapped: CPointer<*>?): UInt = proc(procs, 62, "IPHLPAPI.dll", "NotifyRouteChange").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Handle), address(overlapped)).toUInt()

fun NotifyRouteChange(Handle: CValuesRef<*>?, overlapped: CValuesRef<*>?): UInt = memScoped { NotifyRouteChange(Handle?.getPointer(this), overlapped?.getPointer(this)) }

fun CancelIPChangeNotify(notifyOverlapped: CPointer<*>?): Int = proc(procs, 63, "IPHLPAPI.dll", "CancelIPChangeNotify").toCPointer<CFunction<(Long) -> Int>>()!!(address(notifyOverlapped))

fun CancelIPChangeNotify(notifyOverlapped: CValuesRef<*>?): Int = memScoped { CancelIPChangeNotify(notifyOverlapped?.getPointer(this)) }

fun GetAdapterIndex(AdapterName: CPointer<*>?, IfIndex: CPointer<*>?): UInt = proc(procs, 64, "IPHLPAPI.dll", "GetAdapterIndex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(AdapterName), address(IfIndex)).toUInt()

fun GetAdapterIndex(AdapterName: CValuesRef<*>?, IfIndex: CValuesRef<*>?): UInt = memScoped { GetAdapterIndex(AdapterName?.getPointer(this), IfIndex?.getPointer(this)) }

fun AddIPAddress(Address: UInt, IpMask: UInt, IfIndex: UInt, NTEContext: CPointer<*>?, NTEInstance: CPointer<*>?): UInt = proc(procs, 65, "IPHLPAPI.dll", "AddIPAddress").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(Address.toInt(), IpMask.toInt(), IfIndex.toInt(), address(NTEContext), address(NTEInstance)).toUInt()

fun AddIPAddress(Address: UInt, IpMask: UInt, IfIndex: UInt, NTEContext: CValuesRef<*>?, NTEInstance: CValuesRef<*>?): UInt = memScoped { AddIPAddress(Address, IpMask, IfIndex, NTEContext?.getPointer(this), NTEInstance?.getPointer(this)) }

fun DeleteIPAddress(NTEContext: UInt): UInt = proc(procs, 66, "IPHLPAPI.dll", "DeleteIPAddress").toCPointer<CFunction<(Int) -> Int>>()!!(NTEContext.toInt()).toUInt()

fun GetNetworkParams(pFixedInfo: CPointer<*>?, pOutBufLen: CPointer<*>?): UInt = proc(procs, 67, "IPHLPAPI.dll", "GetNetworkParams").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pFixedInfo), address(pOutBufLen)).toUInt()

fun GetNetworkParams(pFixedInfo: CValuesRef<*>?, pOutBufLen: CValuesRef<*>?): UInt = memScoped { GetNetworkParams(pFixedInfo?.getPointer(this), pOutBufLen?.getPointer(this)) }

fun GetAdaptersInfo(AdapterInfo: CPointer<*>?, SizePointer: CPointer<*>?): UInt = proc(procs, 68, "IPHLPAPI.dll", "GetAdaptersInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(AdapterInfo), address(SizePointer)).toUInt()

fun GetAdaptersInfo(AdapterInfo: CValuesRef<*>?, SizePointer: CValuesRef<*>?): UInt = memScoped { GetAdaptersInfo(AdapterInfo?.getPointer(this), SizePointer?.getPointer(this)) }

fun GetAdapterOrderMap(): COpaquePointer? = proc(procs, 69, "IPHLPAPI.dll", "GetAdapterOrderMap").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetAdaptersAddresses(Family: UInt, Flags: UInt, Reserved: CPointer<*>?, AdapterAddresses: CPointer<*>?, SizePointer: CPointer<*>?): UInt = proc(procs, 70, "IPHLPAPI.dll", "GetAdaptersAddresses").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(Family.toInt(), Flags.toInt(), address(Reserved), address(AdapterAddresses), address(SizePointer)).toUInt()

fun GetAdaptersAddresses(Family: UInt, Flags: UInt, Reserved: CValuesRef<*>?, AdapterAddresses: CValuesRef<*>?, SizePointer: CValuesRef<*>?): UInt = memScoped { GetAdaptersAddresses(Family, Flags, Reserved?.getPointer(this), AdapterAddresses?.getPointer(this), SizePointer?.getPointer(this)) }

fun GetPerAdapterInfo(IfIndex: UInt, pPerAdapterInfo: CPointer<*>?, pOutBufLen: CPointer<*>?): UInt = proc(procs, 71, "IPHLPAPI.dll", "GetPerAdapterInfo").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(IfIndex.toInt(), address(pPerAdapterInfo), address(pOutBufLen)).toUInt()

fun GetPerAdapterInfo(IfIndex: UInt, pPerAdapterInfo: CValuesRef<*>?, pOutBufLen: CValuesRef<*>?): UInt = memScoped { GetPerAdapterInfo(IfIndex, pPerAdapterInfo?.getPointer(this), pOutBufLen?.getPointer(this)) }

fun GetInterfaceActiveTimestampCapabilities(InterfaceLuid: CPointer<*>?, TimestampCapabilites: CPointer<*>?): UInt = proc(procs, 72, "IPHLPAPI.dll", "GetInterfaceActiveTimestampCapabilities").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(TimestampCapabilites)).toUInt()

fun GetInterfaceActiveTimestampCapabilities(InterfaceLuid: CValuesRef<*>?, TimestampCapabilites: CValuesRef<*>?): UInt = memScoped { GetInterfaceActiveTimestampCapabilities(InterfaceLuid?.getPointer(this), TimestampCapabilites?.getPointer(this)) }

fun GetInterfaceSupportedTimestampCapabilities(InterfaceLuid: CPointer<*>?, TimestampCapabilites: CPointer<*>?): UInt = proc(procs, 73, "IPHLPAPI.dll", "GetInterfaceSupportedTimestampCapabilities").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(TimestampCapabilites)).toUInt()

fun GetInterfaceSupportedTimestampCapabilities(InterfaceLuid: CValuesRef<*>?, TimestampCapabilites: CValuesRef<*>?): UInt = memScoped { GetInterfaceSupportedTimestampCapabilities(InterfaceLuid?.getPointer(this), TimestampCapabilites?.getPointer(this)) }

fun CaptureInterfaceHardwareCrossTimestamp(InterfaceLuid: CPointer<*>?, CrossTimestamp: CPointer<*>?): UInt = proc(procs, 74, "IPHLPAPI.dll", "CaptureInterfaceHardwareCrossTimestamp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(CrossTimestamp)).toUInt()

fun CaptureInterfaceHardwareCrossTimestamp(InterfaceLuid: CValuesRef<*>?, CrossTimestamp: CValuesRef<*>?): UInt = memScoped { CaptureInterfaceHardwareCrossTimestamp(InterfaceLuid?.getPointer(this), CrossTimestamp?.getPointer(this)) }

fun RegisterInterfaceTimestampConfigChange(Callback: CPointer<*>?, CallerContext: CPointer<*>?, NotificationHandle: CPointer<*>?): UInt = proc(procs, 75, "IPHLPAPI.dll", "RegisterInterfaceTimestampConfigChange").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Callback), address(CallerContext), address(NotificationHandle)).toUInt()

fun RegisterInterfaceTimestampConfigChange(Callback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, NotificationHandle: CValuesRef<*>?): UInt = memScoped { RegisterInterfaceTimestampConfigChange(Callback?.getPointer(this), CallerContext?.getPointer(this), NotificationHandle?.getPointer(this)) }

fun UnregisterInterfaceTimestampConfigChange(NotificationHandle: CPointer<*>?): Unit = proc(procs, 76, "IPHLPAPI.dll", "UnregisterInterfaceTimestampConfigChange").toCPointer<CFunction<(Long) -> Unit>>()!!(address(NotificationHandle))

fun UnregisterInterfaceTimestampConfigChange(NotificationHandle: CValuesRef<*>?): Unit = memScoped { UnregisterInterfaceTimestampConfigChange(NotificationHandle?.getPointer(this)) }

fun GetInterfaceCurrentTimestampCapabilities(InterfaceLuid: CPointer<*>?, TimestampCapabilites: CPointer<*>?): UInt = proc(procs, 77, "IPHLPAPI.DLL", "GetInterfaceCurrentTimestampCapabilities").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(TimestampCapabilites)).toUInt()

fun GetInterfaceCurrentTimestampCapabilities(InterfaceLuid: CValuesRef<*>?, TimestampCapabilites: CValuesRef<*>?): UInt = memScoped { GetInterfaceCurrentTimestampCapabilities(InterfaceLuid?.getPointer(this), TimestampCapabilites?.getPointer(this)) }

fun GetInterfaceHardwareTimestampCapabilities(InterfaceLuid: CPointer<*>?, TimestampCapabilites: CPointer<*>?): UInt = proc(procs, 78, "IPHLPAPI.DLL", "GetInterfaceHardwareTimestampCapabilities").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(TimestampCapabilites)).toUInt()

fun GetInterfaceHardwareTimestampCapabilities(InterfaceLuid: CValuesRef<*>?, TimestampCapabilites: CValuesRef<*>?): UInt = memScoped { GetInterfaceHardwareTimestampCapabilities(InterfaceLuid?.getPointer(this), TimestampCapabilites?.getPointer(this)) }

fun NotifyIfTimestampConfigChange(CallerContext: CPointer<*>?, Callback: CPointer<*>?, NotificationHandle: CPointer<*>?): UInt = proc(procs, 79, "IPHLPAPI.DLL", "NotifyIfTimestampConfigChange").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(CallerContext), address(Callback), address(NotificationHandle)).toUInt()

fun NotifyIfTimestampConfigChange(CallerContext: CValuesRef<*>?, Callback: CValuesRef<*>?, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyIfTimestampConfigChange(CallerContext?.getPointer(this), Callback?.getPointer(this), NotificationHandle?.getPointer(this)) }

fun CancelIfTimestampConfigChange(NotificationHandle: CPointer<*>?): Unit = proc(procs, 80, "IPHLPAPI.DLL", "CancelIfTimestampConfigChange").toCPointer<CFunction<(Long) -> Unit>>()!!(address(NotificationHandle))

fun CancelIfTimestampConfigChange(NotificationHandle: CValuesRef<*>?): Unit = memScoped { CancelIfTimestampConfigChange(NotificationHandle?.getPointer(this)) }

fun IpReleaseAddress(AdapterInfo: CPointer<*>?): UInt = proc(procs, 81, "IPHLPAPI.dll", "IpReleaseAddress").toCPointer<CFunction<(Long) -> Int>>()!!(address(AdapterInfo)).toUInt()

fun IpReleaseAddress(AdapterInfo: CValuesRef<*>?): UInt = memScoped { IpReleaseAddress(AdapterInfo?.getPointer(this)) }

fun IpRenewAddress(AdapterInfo: CPointer<*>?): UInt = proc(procs, 82, "IPHLPAPI.dll", "IpRenewAddress").toCPointer<CFunction<(Long) -> Int>>()!!(address(AdapterInfo)).toUInt()

fun IpRenewAddress(AdapterInfo: CValuesRef<*>?): UInt = memScoped { IpRenewAddress(AdapterInfo?.getPointer(this)) }

fun SendARP(DestIP: UInt, SrcIP: UInt, pMacAddr: CPointer<*>?, PhyAddrLen: CPointer<*>?): UInt = proc(procs, 83, "IPHLPAPI.dll", "SendARP").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(DestIP.toInt(), SrcIP.toInt(), address(pMacAddr), address(PhyAddrLen)).toUInt()

fun SendARP(DestIP: UInt, SrcIP: UInt, pMacAddr: CValuesRef<*>?, PhyAddrLen: CValuesRef<*>?): UInt = memScoped { SendARP(DestIP, SrcIP, pMacAddr?.getPointer(this), PhyAddrLen?.getPointer(this)) }

fun GetRTTAndHopCount(DestIpAddress: UInt, HopCount: CPointer<*>?, MaxHops: UInt, RTT: CPointer<*>?): Int = proc(procs, 84, "IPHLPAPI.dll", "GetRTTAndHopCount").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(DestIpAddress.toInt(), address(HopCount), MaxHops.toInt(), address(RTT))

fun GetRTTAndHopCount(DestIpAddress: UInt, HopCount: CValuesRef<*>?, MaxHops: UInt, RTT: CValuesRef<*>?): Int = memScoped { GetRTTAndHopCount(DestIpAddress, HopCount?.getPointer(this), MaxHops, RTT?.getPointer(this)) }

fun GetFriendlyIfIndex(IfIndex: UInt): UInt = proc(procs, 85, "IPHLPAPI.dll", "GetFriendlyIfIndex").toCPointer<CFunction<(Int) -> Int>>()!!(IfIndex.toInt()).toUInt()

fun EnableRouter(pHandle: CPointer<*>?, pOverlapped: CPointer<*>?): UInt = proc(procs, 86, "IPHLPAPI.dll", "EnableRouter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pHandle), address(pOverlapped)).toUInt()

fun EnableRouter(pHandle: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): UInt = memScoped { EnableRouter(pHandle?.getPointer(this), pOverlapped?.getPointer(this)) }

fun UnenableRouter(pOverlapped: CPointer<*>?, lpdwEnableCount: CPointer<*>?): UInt = proc(procs, 87, "IPHLPAPI.dll", "UnenableRouter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOverlapped), address(lpdwEnableCount)).toUInt()

fun UnenableRouter(pOverlapped: CValuesRef<*>?, lpdwEnableCount: CValuesRef<*>?): UInt = memScoped { UnenableRouter(pOverlapped?.getPointer(this), lpdwEnableCount?.getPointer(this)) }

fun DisableMediaSense(pHandle: CPointer<*>?, pOverLapped: CPointer<*>?): UInt = proc(procs, 88, "IPHLPAPI.dll", "DisableMediaSense").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pHandle), address(pOverLapped)).toUInt()

fun DisableMediaSense(pHandle: CValuesRef<*>?, pOverLapped: CValuesRef<*>?): UInt = memScoped { DisableMediaSense(pHandle?.getPointer(this), pOverLapped?.getPointer(this)) }

fun RestoreMediaSense(pOverlapped: CPointer<*>?, lpdwEnableCount: CPointer<*>?): UInt = proc(procs, 89, "IPHLPAPI.dll", "RestoreMediaSense").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOverlapped), address(lpdwEnableCount)).toUInt()

fun RestoreMediaSense(pOverlapped: CValuesRef<*>?, lpdwEnableCount: CValuesRef<*>?): UInt = memScoped { RestoreMediaSense(pOverlapped?.getPointer(this), lpdwEnableCount?.getPointer(this)) }

fun GetIpErrorString(ErrorCode: UInt, Buffer: CPointer<*>?, Size: CPointer<*>?): UInt = proc(procs, 90, "IPHLPAPI.dll", "GetIpErrorString").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(ErrorCode.toInt(), address(Buffer), address(Size)).toUInt()

fun GetIpErrorString(ErrorCode: UInt, Buffer: CValuesRef<*>?, Size: CValuesRef<*>?): UInt = memScoped { GetIpErrorString(ErrorCode, Buffer?.getPointer(this), Size?.getPointer(this)) }

fun ResolveNeighbor(NetworkAddress: CPointer<*>?, PhysicalAddress: CPointer<*>?, PhysicalAddressLength: CPointer<*>?): UInt = proc(procs, 91, "IPHLPAPI.dll", "ResolveNeighbor").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(NetworkAddress), address(PhysicalAddress), address(PhysicalAddressLength)).toUInt()

fun ResolveNeighbor(NetworkAddress: CValuesRef<*>?, PhysicalAddress: CValuesRef<*>?, PhysicalAddressLength: CValuesRef<*>?): UInt = memScoped { ResolveNeighbor(NetworkAddress?.getPointer(this), PhysicalAddress?.getPointer(this), PhysicalAddressLength?.getPointer(this)) }

fun CreatePersistentTcpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CPointer<*>?): UInt = proc(procs, 92, "IPHLPAPI.dll", "CreatePersistentTcpPortReservation").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(StartPort.toInt(), NumberOfPorts.toInt(), address(Token)).toUInt()

fun CreatePersistentTcpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CValuesRef<*>?): UInt = memScoped { CreatePersistentTcpPortReservation(StartPort, NumberOfPorts, Token?.getPointer(this)) }

fun CreatePersistentUdpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CPointer<*>?): UInt = proc(procs, 93, "IPHLPAPI.dll", "CreatePersistentUdpPortReservation").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(StartPort.toInt(), NumberOfPorts.toInt(), address(Token)).toUInt()

fun CreatePersistentUdpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CValuesRef<*>?): UInt = memScoped { CreatePersistentUdpPortReservation(StartPort, NumberOfPorts, Token?.getPointer(this)) }

fun DeletePersistentTcpPortReservation(StartPort: UShort, NumberOfPorts: UShort): UInt = proc(procs, 94, "IPHLPAPI.dll", "DeletePersistentTcpPortReservation").toCPointer<CFunction<(Int, Int) -> Int>>()!!(StartPort.toInt(), NumberOfPorts.toInt()).toUInt()

fun DeletePersistentUdpPortReservation(StartPort: UShort, NumberOfPorts: UShort): UInt = proc(procs, 95, "IPHLPAPI.dll", "DeletePersistentUdpPortReservation").toCPointer<CFunction<(Int, Int) -> Int>>()!!(StartPort.toInt(), NumberOfPorts.toInt()).toUInt()

fun LookupPersistentTcpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CPointer<*>?): UInt = proc(procs, 96, "IPHLPAPI.dll", "LookupPersistentTcpPortReservation").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(StartPort.toInt(), NumberOfPorts.toInt(), address(Token)).toUInt()

fun LookupPersistentTcpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CValuesRef<*>?): UInt = memScoped { LookupPersistentTcpPortReservation(StartPort, NumberOfPorts, Token?.getPointer(this)) }

fun LookupPersistentUdpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CPointer<*>?): UInt = proc(procs, 97, "IPHLPAPI.dll", "LookupPersistentUdpPortReservation").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(StartPort.toInt(), NumberOfPorts.toInt(), address(Token)).toUInt()

fun LookupPersistentUdpPortReservation(StartPort: UShort, NumberOfPorts: UShort, Token: CValuesRef<*>?): UInt = memScoped { LookupPersistentUdpPortReservation(StartPort, NumberOfPorts, Token?.getPointer(this)) }

fun ParseNetworkString(NetworkString: CPointer<*>?, Types: UInt, AddressInfo: CPointer<*>?, PortNumber: CPointer<*>?, PrefixLength: CPointer<*>?): UInt = proc(procs, 98, "IPHLPAPI.dll", "ParseNetworkString").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(NetworkString), Types.toInt(), address(AddressInfo), address(PortNumber), address(PrefixLength)).toUInt()

fun ParseNetworkString(NetworkString: CValuesRef<*>?, Types: UInt, AddressInfo: CValuesRef<*>?, PortNumber: CValuesRef<*>?, PrefixLength: CValuesRef<*>?): UInt = memScoped { ParseNetworkString(NetworkString?.getPointer(this), Types, AddressInfo?.getPointer(this), PortNumber?.getPointer(this), PrefixLength?.getPointer(this)) }

fun GetIfEntry2(Row: CPointer<*>?): UInt = proc(procs, 99, "IPHLPAPI.dll", "GetIfEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetIfEntry2(Row: CValuesRef<*>?): UInt = memScoped { GetIfEntry2(Row?.getPointer(this)) }

fun GetIfEntry2Ex(Level: Int, Row: CPointer<*>?): UInt = proc(procs, 100, "IPHLPAPI.dll", "GetIfEntry2Ex").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Level, address(Row)).toUInt()

fun GetIfEntry2Ex(Level: Int, Row: CValuesRef<*>?): UInt = memScoped { GetIfEntry2Ex(Level, Row?.getPointer(this)) }

fun GetIfTable2(Table: CPointer<*>?): UInt = proc(procs, 101, "IPHLPAPI.dll", "GetIfTable2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Table)).toUInt()

fun GetIfTable2(Table: CValuesRef<*>?): UInt = memScoped { GetIfTable2(Table?.getPointer(this)) }

fun GetIfTable2Ex(Level: Int, Table: CPointer<*>?): UInt = proc(procs, 102, "IPHLPAPI.dll", "GetIfTable2Ex").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Level, address(Table)).toUInt()

fun GetIfTable2Ex(Level: Int, Table: CValuesRef<*>?): UInt = memScoped { GetIfTable2Ex(Level, Table?.getPointer(this)) }

fun GetIfStackTable(Table: CPointer<*>?): UInt = proc(procs, 103, "IPHLPAPI.dll", "GetIfStackTable").toCPointer<CFunction<(Long) -> Int>>()!!(address(Table)).toUInt()

fun GetIfStackTable(Table: CValuesRef<*>?): UInt = memScoped { GetIfStackTable(Table?.getPointer(this)) }

fun GetInvertedIfStackTable(Table: CPointer<*>?): UInt = proc(procs, 104, "IPHLPAPI.dll", "GetInvertedIfStackTable").toCPointer<CFunction<(Long) -> Int>>()!!(address(Table)).toUInt()

fun GetInvertedIfStackTable(Table: CValuesRef<*>?): UInt = memScoped { GetInvertedIfStackTable(Table?.getPointer(this)) }

fun GetIpInterfaceEntry(Row: CPointer<*>?): UInt = proc(procs, 105, "IPHLPAPI.dll", "GetIpInterfaceEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetIpInterfaceEntry(Row: CValuesRef<*>?): UInt = memScoped { GetIpInterfaceEntry(Row?.getPointer(this)) }

fun GetIpInterfaceTable(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 106, "IPHLPAPI.dll", "GetIpInterfaceTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetIpInterfaceTable(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetIpInterfaceTable(Family, Table?.getPointer(this)) }

fun InitializeIpInterfaceEntry(Row: CPointer<*>?): Unit = proc(procs, 107, "IPHLPAPI.dll", "InitializeIpInterfaceEntry").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Row))

fun InitializeIpInterfaceEntry(Row: CValuesRef<*>?): Unit = memScoped { InitializeIpInterfaceEntry(Row?.getPointer(this)) }

fun NotifyIpInterfaceChange(Family: UShort, Callback: CPointer<*>?, CallerContext: CPointer<*>?, InitialNotification: UByte, NotificationHandle: CPointer<*>?): UInt = proc(procs, 108, "IPHLPAPI.dll", "NotifyIpInterfaceChange").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(Family.toInt(), address(Callback), address(CallerContext), InitialNotification.toInt(), address(NotificationHandle)).toUInt()

fun NotifyIpInterfaceChange(Family: UShort, Callback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, InitialNotification: UByte, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyIpInterfaceChange(Family, Callback?.getPointer(this), CallerContext?.getPointer(this), InitialNotification, NotificationHandle?.getPointer(this)) }

fun SetIpInterfaceEntry(Row: CPointer<*>?): UInt = proc(procs, 109, "IPHLPAPI.dll", "SetIpInterfaceEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun SetIpInterfaceEntry(Row: CValuesRef<*>?): UInt = memScoped { SetIpInterfaceEntry(Row?.getPointer(this)) }

fun GetIpNetworkConnectionBandwidthEstimates(InterfaceIndex: UInt, AddressFamily: UShort, BandwidthEstimates: CPointer<*>?): UInt = proc(procs, 110, "IPHLPAPI.dll", "GetIpNetworkConnectionBandwidthEstimates").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(InterfaceIndex.toInt(), AddressFamily.toInt(), address(BandwidthEstimates)).toUInt()

fun GetIpNetworkConnectionBandwidthEstimates(InterfaceIndex: UInt, AddressFamily: UShort, BandwidthEstimates: CValuesRef<*>?): UInt = memScoped { GetIpNetworkConnectionBandwidthEstimates(InterfaceIndex, AddressFamily, BandwidthEstimates?.getPointer(this)) }

fun CreateUnicastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 111, "IPHLPAPI.dll", "CreateUnicastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun CreateUnicastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { CreateUnicastIpAddressEntry(Row?.getPointer(this)) }

fun DeleteUnicastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 112, "IPHLPAPI.dll", "DeleteUnicastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun DeleteUnicastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { DeleteUnicastIpAddressEntry(Row?.getPointer(this)) }

fun GetUnicastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 113, "IPHLPAPI.dll", "GetUnicastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetUnicastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { GetUnicastIpAddressEntry(Row?.getPointer(this)) }

fun GetUnicastIpAddressTable(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 114, "IPHLPAPI.dll", "GetUnicastIpAddressTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetUnicastIpAddressTable(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetUnicastIpAddressTable(Family, Table?.getPointer(this)) }

fun InitializeUnicastIpAddressEntry(Row: CPointer<*>?): Unit = proc(procs, 115, "IPHLPAPI.dll", "InitializeUnicastIpAddressEntry").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Row))

fun InitializeUnicastIpAddressEntry(Row: CValuesRef<*>?): Unit = memScoped { InitializeUnicastIpAddressEntry(Row?.getPointer(this)) }

fun NotifyUnicastIpAddressChange(Family: UShort, Callback: CPointer<*>?, CallerContext: CPointer<*>?, InitialNotification: UByte, NotificationHandle: CPointer<*>?): UInt = proc(procs, 116, "IPHLPAPI.dll", "NotifyUnicastIpAddressChange").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(Family.toInt(), address(Callback), address(CallerContext), InitialNotification.toInt(), address(NotificationHandle)).toUInt()

fun NotifyUnicastIpAddressChange(Family: UShort, Callback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, InitialNotification: UByte, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyUnicastIpAddressChange(Family, Callback?.getPointer(this), CallerContext?.getPointer(this), InitialNotification, NotificationHandle?.getPointer(this)) }

fun NotifyStableUnicastIpAddressTable(Family: UShort, Table: CPointer<*>?, CallerCallback: CPointer<*>?, CallerContext: CPointer<*>?, NotificationHandle: CPointer<*>?): UInt = proc(procs, 117, "IPHLPAPI.dll", "NotifyStableUnicastIpAddressTable").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(Family.toInt(), address(Table), address(CallerCallback), address(CallerContext), address(NotificationHandle)).toUInt()

fun NotifyStableUnicastIpAddressTable(Family: UShort, Table: CValuesRef<*>?, CallerCallback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyStableUnicastIpAddressTable(Family, Table?.getPointer(this), CallerCallback?.getPointer(this), CallerContext?.getPointer(this), NotificationHandle?.getPointer(this)) }

fun SetUnicastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 118, "IPHLPAPI.dll", "SetUnicastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun SetUnicastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { SetUnicastIpAddressEntry(Row?.getPointer(this)) }

fun CreateAnycastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 119, "IPHLPAPI.dll", "CreateAnycastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun CreateAnycastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { CreateAnycastIpAddressEntry(Row?.getPointer(this)) }

fun DeleteAnycastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 120, "IPHLPAPI.dll", "DeleteAnycastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun DeleteAnycastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { DeleteAnycastIpAddressEntry(Row?.getPointer(this)) }

fun GetAnycastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 121, "IPHLPAPI.dll", "GetAnycastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetAnycastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { GetAnycastIpAddressEntry(Row?.getPointer(this)) }

fun GetAnycastIpAddressTable(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 122, "IPHLPAPI.dll", "GetAnycastIpAddressTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetAnycastIpAddressTable(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetAnycastIpAddressTable(Family, Table?.getPointer(this)) }

fun GetMulticastIpAddressEntry(Row: CPointer<*>?): UInt = proc(procs, 123, "IPHLPAPI.dll", "GetMulticastIpAddressEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetMulticastIpAddressEntry(Row: CValuesRef<*>?): UInt = memScoped { GetMulticastIpAddressEntry(Row?.getPointer(this)) }

fun GetMulticastIpAddressTable(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 124, "IPHLPAPI.dll", "GetMulticastIpAddressTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetMulticastIpAddressTable(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetMulticastIpAddressTable(Family, Table?.getPointer(this)) }

fun CreateIpForwardEntry2(Row: CPointer<*>?): UInt = proc(procs, 125, "IPHLPAPI.dll", "CreateIpForwardEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun CreateIpForwardEntry2(Row: CValuesRef<*>?): UInt = memScoped { CreateIpForwardEntry2(Row?.getPointer(this)) }

fun DeleteIpForwardEntry2(Row: CPointer<*>?): UInt = proc(procs, 126, "IPHLPAPI.dll", "DeleteIpForwardEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun DeleteIpForwardEntry2(Row: CValuesRef<*>?): UInt = memScoped { DeleteIpForwardEntry2(Row?.getPointer(this)) }

fun GetBestRoute2(InterfaceLuid: CPointer<*>?, InterfaceIndex: UInt, SourceAddress: CPointer<*>?, DestinationAddress: CPointer<*>?, AddressSortOptions: UInt, BestRoute: CPointer<*>?, BestSourceAddress: CPointer<*>?): UInt = proc(procs, 127, "IPHLPAPI.dll", "GetBestRoute2").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(InterfaceLuid), InterfaceIndex.toInt(), address(SourceAddress), address(DestinationAddress), AddressSortOptions.toInt(), address(BestRoute), address(BestSourceAddress)).toUInt()

fun GetBestRoute2(InterfaceLuid: CValuesRef<*>?, InterfaceIndex: UInt, SourceAddress: CValuesRef<*>?, DestinationAddress: CValuesRef<*>?, AddressSortOptions: UInt, BestRoute: CValuesRef<*>?, BestSourceAddress: CValuesRef<*>?): UInt = memScoped { GetBestRoute2(InterfaceLuid?.getPointer(this), InterfaceIndex, SourceAddress?.getPointer(this), DestinationAddress?.getPointer(this), AddressSortOptions, BestRoute?.getPointer(this), BestSourceAddress?.getPointer(this)) }

fun GetIpForwardEntry2(Row: CPointer<*>?): UInt = proc(procs, 128, "IPHLPAPI.dll", "GetIpForwardEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetIpForwardEntry2(Row: CValuesRef<*>?): UInt = memScoped { GetIpForwardEntry2(Row?.getPointer(this)) }

fun GetIpForwardTable2(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 129, "IPHLPAPI.dll", "GetIpForwardTable2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetIpForwardTable2(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetIpForwardTable2(Family, Table?.getPointer(this)) }

fun InitializeIpForwardEntry(Row: CPointer<*>?): Unit = proc(procs, 130, "IPHLPAPI.dll", "InitializeIpForwardEntry").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Row))

fun InitializeIpForwardEntry(Row: CValuesRef<*>?): Unit = memScoped { InitializeIpForwardEntry(Row?.getPointer(this)) }

fun NotifyRouteChange2(AddressFamily: UShort, Callback: CPointer<*>?, CallerContext: CPointer<*>?, InitialNotification: UByte, NotificationHandle: CPointer<*>?): UInt = proc(procs, 131, "IPHLPAPI.dll", "NotifyRouteChange2").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(AddressFamily.toInt(), address(Callback), address(CallerContext), InitialNotification.toInt(), address(NotificationHandle)).toUInt()

fun NotifyRouteChange2(AddressFamily: UShort, Callback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, InitialNotification: UByte, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyRouteChange2(AddressFamily, Callback?.getPointer(this), CallerContext?.getPointer(this), InitialNotification, NotificationHandle?.getPointer(this)) }

fun SetIpForwardEntry2(Route: CPointer<*>?): UInt = proc(procs, 132, "IPHLPAPI.dll", "SetIpForwardEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Route)).toUInt()

fun SetIpForwardEntry2(Route: CValuesRef<*>?): UInt = memScoped { SetIpForwardEntry2(Route?.getPointer(this)) }

fun FlushIpPathTable(Family: UShort): UInt = proc(procs, 133, "IPHLPAPI.dll", "FlushIpPathTable").toCPointer<CFunction<(Int) -> Int>>()!!(Family.toInt()).toUInt()

fun GetIpPathEntry(Row: CPointer<*>?): UInt = proc(procs, 134, "IPHLPAPI.dll", "GetIpPathEntry").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetIpPathEntry(Row: CValuesRef<*>?): UInt = memScoped { GetIpPathEntry(Row?.getPointer(this)) }

fun GetIpPathTable(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 135, "IPHLPAPI.dll", "GetIpPathTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetIpPathTable(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetIpPathTable(Family, Table?.getPointer(this)) }

fun CreateIpNetEntry2(Row: CPointer<*>?): UInt = proc(procs, 136, "IPHLPAPI.dll", "CreateIpNetEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun CreateIpNetEntry2(Row: CValuesRef<*>?): UInt = memScoped { CreateIpNetEntry2(Row?.getPointer(this)) }

fun DeleteIpNetEntry2(Row: CPointer<*>?): UInt = proc(procs, 137, "IPHLPAPI.dll", "DeleteIpNetEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun DeleteIpNetEntry2(Row: CValuesRef<*>?): UInt = memScoped { DeleteIpNetEntry2(Row?.getPointer(this)) }

fun FlushIpNetTable2(Family: UShort, InterfaceIndex: UInt): UInt = proc(procs, 138, "IPHLPAPI.dll", "FlushIpNetTable2").toCPointer<CFunction<(Int, Int) -> Int>>()!!(Family.toInt(), InterfaceIndex.toInt()).toUInt()

fun GetIpNetEntry2(Row: CPointer<*>?): UInt = proc(procs, 139, "IPHLPAPI.dll", "GetIpNetEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetIpNetEntry2(Row: CValuesRef<*>?): UInt = memScoped { GetIpNetEntry2(Row?.getPointer(this)) }

fun GetIpNetTable2(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 140, "IPHLPAPI.dll", "GetIpNetTable2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetIpNetTable2(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetIpNetTable2(Family, Table?.getPointer(this)) }

fun ResolveIpNetEntry2(Row: CPointer<*>?, SourceAddress: CPointer<*>?): UInt = proc(procs, 141, "IPHLPAPI.dll", "ResolveIpNetEntry2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Row), address(SourceAddress)).toUInt()

fun ResolveIpNetEntry2(Row: CValuesRef<*>?, SourceAddress: CValuesRef<*>?): UInt = memScoped { ResolveIpNetEntry2(Row?.getPointer(this), SourceAddress?.getPointer(this)) }

fun SetIpNetEntry2(Row: CPointer<*>?): UInt = proc(procs, 142, "IPHLPAPI.dll", "SetIpNetEntry2").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun SetIpNetEntry2(Row: CValuesRef<*>?): UInt = memScoped { SetIpNetEntry2(Row?.getPointer(this)) }

fun NotifyTeredoPortChange(Callback: CPointer<*>?, CallerContext: CPointer<*>?, InitialNotification: UByte, NotificationHandle: CPointer<*>?): UInt = proc(procs, 143, "IPHLPAPI.dll", "NotifyTeredoPortChange").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Callback), address(CallerContext), InitialNotification.toInt(), address(NotificationHandle)).toUInt()

fun NotifyTeredoPortChange(Callback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, InitialNotification: UByte, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyTeredoPortChange(Callback?.getPointer(this), CallerContext?.getPointer(this), InitialNotification, NotificationHandle?.getPointer(this)) }

fun GetTeredoPort(Port: CPointer<*>?): UInt = proc(procs, 144, "IPHLPAPI.dll", "GetTeredoPort").toCPointer<CFunction<(Long) -> Int>>()!!(address(Port)).toUInt()

fun GetTeredoPort(Port: CValuesRef<*>?): UInt = memScoped { GetTeredoPort(Port?.getPointer(this)) }

fun CancelMibChangeNotify2(NotificationHandle: CPointer<*>?): UInt = proc(procs, 145, "IPHLPAPI.dll", "CancelMibChangeNotify2").toCPointer<CFunction<(Long) -> Int>>()!!(address(NotificationHandle)).toUInt()

fun CancelMibChangeNotify2(NotificationHandle: CValuesRef<*>?): UInt = memScoped { CancelMibChangeNotify2(NotificationHandle?.getPointer(this)) }

fun FreeMibTable(Memory: CPointer<*>?): Unit = proc(procs, 146, "IPHLPAPI.dll", "FreeMibTable").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Memory))

fun FreeMibTable(Memory: CValuesRef<*>?): Unit = memScoped { FreeMibTable(Memory?.getPointer(this)) }

fun CreateSortedAddressPairs(SourceAddressList: CPointer<*>?, SourceAddressCount: UInt, DestinationAddressList: CPointer<*>?, DestinationAddressCount: UInt, AddressSortOptions: UInt, SortedAddressPairList: CPointer<*>?, SortedAddressPairCount: CPointer<*>?): UInt = proc(procs, 147, "IPHLPAPI.dll", "CreateSortedAddressPairs").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(SourceAddressList), SourceAddressCount.toInt(), address(DestinationAddressList), DestinationAddressCount.toInt(), AddressSortOptions.toInt(), address(SortedAddressPairList), address(SortedAddressPairCount)).toUInt()

fun CreateSortedAddressPairs(SourceAddressList: CValuesRef<*>?, SourceAddressCount: UInt, DestinationAddressList: CValuesRef<*>?, DestinationAddressCount: UInt, AddressSortOptions: UInt, SortedAddressPairList: CValuesRef<*>?, SortedAddressPairCount: CValuesRef<*>?): UInt = memScoped { CreateSortedAddressPairs(SourceAddressList?.getPointer(this), SourceAddressCount, DestinationAddressList?.getPointer(this), DestinationAddressCount, AddressSortOptions, SortedAddressPairList?.getPointer(this), SortedAddressPairCount?.getPointer(this)) }

fun GetBestInterfaceEx(DestinationAddress: CPointer<*>?, BestIfIndex: CPointer<*>?): UInt = proc(procs, 148, "IPHLPAPI.dll", "GetBestInterfaceEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(DestinationAddress), address(BestIfIndex)).toUInt()

fun GetBestInterfaceEx(DestinationAddress: CValuesRef<*>?, BestIfIndex: CValuesRef<*>?): UInt = memScoped { GetBestInterfaceEx(DestinationAddress?.getPointer(this), BestIfIndex?.getPointer(this)) }

fun ConvertCompartmentGuidToId(CompartmentGuid: CPointer<*>?, CompartmentId: CPointer<*>?): UInt = proc(procs, 149, "IPHLPAPI.dll", "ConvertCompartmentGuidToId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(CompartmentGuid), address(CompartmentId)).toUInt()

fun ConvertCompartmentGuidToId(CompartmentGuid: CValuesRef<*>?, CompartmentId: CValuesRef<*>?): UInt = memScoped { ConvertCompartmentGuidToId(CompartmentGuid?.getPointer(this), CompartmentId?.getPointer(this)) }

fun ConvertCompartmentIdToGuid(CompartmentId: UInt, CompartmentGuid: CPointer<*>?): UInt = proc(procs, 150, "IPHLPAPI.dll", "ConvertCompartmentIdToGuid").toCPointer<CFunction<(Int, Long) -> Int>>()!!(CompartmentId.toInt(), address(CompartmentGuid)).toUInt()

fun ConvertCompartmentIdToGuid(CompartmentId: UInt, CompartmentGuid: CValuesRef<*>?): UInt = memScoped { ConvertCompartmentIdToGuid(CompartmentId, CompartmentGuid?.getPointer(this)) }

fun ConvertInterfaceNameToLuidA(InterfaceName: CPointer<*>?, InterfaceLuid: CPointer<*>?): UInt = proc(procs, 151, "IPHLPAPI.dll", "ConvertInterfaceNameToLuidA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceName), address(InterfaceLuid)).toUInt()

fun ConvertInterfaceNameToLuidA(InterfaceName: CValuesRef<*>?, InterfaceLuid: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceNameToLuidA(InterfaceName?.getPointer(this), InterfaceLuid?.getPointer(this)) }

fun ConvertInterfaceNameToLuidW(InterfaceName: CPointer<*>?, InterfaceLuid: CPointer<*>?): UInt = proc(procs, 152, "IPHLPAPI.dll", "ConvertInterfaceNameToLuidW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceName), address(InterfaceLuid)).toUInt()

fun ConvertInterfaceNameToLuidW(InterfaceName: CValuesRef<*>?, InterfaceLuid: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceNameToLuidW(InterfaceName?.getPointer(this), InterfaceLuid?.getPointer(this)) }

fun ConvertInterfaceLuidToNameA(InterfaceLuid: CPointer<*>?, InterfaceName: CPointer<*>?, Length: ULong): UInt = proc(procs, 153, "IPHLPAPI.dll", "ConvertInterfaceLuidToNameA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InterfaceLuid), address(InterfaceName), Length.toLong()).toUInt()

fun ConvertInterfaceLuidToNameA(InterfaceLuid: CValuesRef<*>?, InterfaceName: CValuesRef<*>?, Length: ULong): UInt = memScoped { ConvertInterfaceLuidToNameA(InterfaceLuid?.getPointer(this), InterfaceName?.getPointer(this), Length) }

fun ConvertInterfaceLuidToNameW(InterfaceLuid: CPointer<*>?, InterfaceName: CPointer<*>?, Length: ULong): UInt = proc(procs, 154, "IPHLPAPI.dll", "ConvertInterfaceLuidToNameW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InterfaceLuid), address(InterfaceName), Length.toLong()).toUInt()

fun ConvertInterfaceLuidToNameW(InterfaceLuid: CValuesRef<*>?, InterfaceName: CValuesRef<*>?, Length: ULong): UInt = memScoped { ConvertInterfaceLuidToNameW(InterfaceLuid?.getPointer(this), InterfaceName?.getPointer(this), Length) }

fun ConvertInterfaceLuidToIndex(InterfaceLuid: CPointer<*>?, InterfaceIndex: CPointer<*>?): UInt = proc(procs, 155, "IPHLPAPI.dll", "ConvertInterfaceLuidToIndex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(InterfaceIndex)).toUInt()

fun ConvertInterfaceLuidToIndex(InterfaceLuid: CValuesRef<*>?, InterfaceIndex: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceLuidToIndex(InterfaceLuid?.getPointer(this), InterfaceIndex?.getPointer(this)) }

fun ConvertInterfaceIndexToLuid(InterfaceIndex: UInt, InterfaceLuid: CPointer<*>?): UInt = proc(procs, 156, "IPHLPAPI.dll", "ConvertInterfaceIndexToLuid").toCPointer<CFunction<(Int, Long) -> Int>>()!!(InterfaceIndex.toInt(), address(InterfaceLuid)).toUInt()

fun ConvertInterfaceIndexToLuid(InterfaceIndex: UInt, InterfaceLuid: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceIndexToLuid(InterfaceIndex, InterfaceLuid?.getPointer(this)) }

fun ConvertInterfaceLuidToAlias(InterfaceLuid: CPointer<*>?, InterfaceAlias: CPointer<*>?, Length: ULong): UInt = proc(procs, 157, "IPHLPAPI.dll", "ConvertInterfaceLuidToAlias").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InterfaceLuid), address(InterfaceAlias), Length.toLong()).toUInt()

fun ConvertInterfaceLuidToAlias(InterfaceLuid: CValuesRef<*>?, InterfaceAlias: CValuesRef<*>?, Length: ULong): UInt = memScoped { ConvertInterfaceLuidToAlias(InterfaceLuid?.getPointer(this), InterfaceAlias?.getPointer(this), Length) }

fun ConvertInterfaceAliasToLuid(InterfaceAlias: CPointer<*>?, InterfaceLuid: CPointer<*>?): UInt = proc(procs, 158, "IPHLPAPI.dll", "ConvertInterfaceAliasToLuid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceAlias), address(InterfaceLuid)).toUInt()

fun ConvertInterfaceAliasToLuid(InterfaceAlias: CValuesRef<*>?, InterfaceLuid: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceAliasToLuid(InterfaceAlias?.getPointer(this), InterfaceLuid?.getPointer(this)) }

fun ConvertInterfaceLuidToGuid(InterfaceLuid: CPointer<*>?, InterfaceGuid: CPointer<*>?): UInt = proc(procs, 159, "IPHLPAPI.dll", "ConvertInterfaceLuidToGuid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceLuid), address(InterfaceGuid)).toUInt()

fun ConvertInterfaceLuidToGuid(InterfaceLuid: CValuesRef<*>?, InterfaceGuid: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceLuidToGuid(InterfaceLuid?.getPointer(this), InterfaceGuid?.getPointer(this)) }

fun ConvertInterfaceGuidToLuid(InterfaceGuid: CPointer<*>?, InterfaceLuid: CPointer<*>?): UInt = proc(procs, 160, "IPHLPAPI.dll", "ConvertInterfaceGuidToLuid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceGuid), address(InterfaceLuid)).toUInt()

fun ConvertInterfaceGuidToLuid(InterfaceGuid: CValuesRef<*>?, InterfaceLuid: CValuesRef<*>?): UInt = memScoped { ConvertInterfaceGuidToLuid(InterfaceGuid?.getPointer(this), InterfaceLuid?.getPointer(this)) }

fun if_nametoindex(InterfaceName: CPointer<*>?): UInt = proc(procs, 161, "IPHLPAPI.dll", "if_nametoindex").toCPointer<CFunction<(Long) -> Int>>()!!(address(InterfaceName)).toUInt()

fun if_nametoindex(InterfaceName: CValuesRef<*>?): UInt = memScoped { if_nametoindex(InterfaceName?.getPointer(this)) }

fun if_indextoname(InterfaceIndex: UInt, InterfaceName: CPointer<*>?): COpaquePointer? = proc(procs, 162, "IPHLPAPI.dll", "if_indextoname").toCPointer<CFunction<(Int, Long) -> Long>>()!!(InterfaceIndex.toInt(), address(InterfaceName)).toCPointer<COpaque>()

fun if_indextoname(InterfaceIndex: UInt, InterfaceName: CValuesRef<*>?): COpaquePointer? = memScoped { if_indextoname(InterfaceIndex, InterfaceName?.getPointer(this)) }

fun GetCurrentThreadCompartmentId(): UInt = proc(procs, 163, "IPHLPAPI.dll", "GetCurrentThreadCompartmentId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetCurrentThreadCompartmentId(CompartmentId: UInt): UInt = proc(procs, 164, "IPHLPAPI.dll", "SetCurrentThreadCompartmentId").toCPointer<CFunction<(Int) -> Int>>()!!(CompartmentId.toInt()).toUInt()

fun GetCurrentThreadCompartmentScope(CompartmentScope: CPointer<*>?, CompartmentId: CPointer<*>?): Unit = proc(procs, 165, "IPHLPAPI.dll", "GetCurrentThreadCompartmentScope").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(CompartmentScope), address(CompartmentId))

fun GetCurrentThreadCompartmentScope(CompartmentScope: CValuesRef<*>?, CompartmentId: CValuesRef<*>?): Unit = memScoped { GetCurrentThreadCompartmentScope(CompartmentScope?.getPointer(this), CompartmentId?.getPointer(this)) }

fun SetCurrentThreadCompartmentScope(CompartmentScope: UInt): UInt = proc(procs, 166, "IPHLPAPI.dll", "SetCurrentThreadCompartmentScope").toCPointer<CFunction<(Int) -> Int>>()!!(CompartmentScope.toInt()).toUInt()

fun GetJobCompartmentId(JobHandle: CPointer<*>?): UInt = proc(procs, 167, "IPHLPAPI.dll", "GetJobCompartmentId").toCPointer<CFunction<(Long) -> Int>>()!!(address(JobHandle)).toUInt()

fun GetJobCompartmentId(JobHandle: CValuesRef<*>?): UInt = memScoped { GetJobCompartmentId(JobHandle?.getPointer(this)) }

fun SetJobCompartmentId(JobHandle: CPointer<*>?, CompartmentId: UInt): UInt = proc(procs, 168, "IPHLPAPI.dll", "SetJobCompartmentId").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(JobHandle), CompartmentId.toInt()).toUInt()

fun SetJobCompartmentId(JobHandle: CValuesRef<*>?, CompartmentId: UInt): UInt = memScoped { SetJobCompartmentId(JobHandle?.getPointer(this), CompartmentId) }

fun GetSessionCompartmentId(SessionId: UInt): UInt = proc(procs, 169, "IPHLPAPI.dll", "GetSessionCompartmentId").toCPointer<CFunction<(Int) -> Int>>()!!(SessionId.toInt()).toUInt()

fun SetSessionCompartmentId(SessionId: UInt, CompartmentId: UInt): UInt = proc(procs, 170, "IPHLPAPI.dll", "SetSessionCompartmentId").toCPointer<CFunction<(Int, Int) -> Int>>()!!(SessionId.toInt(), CompartmentId.toInt()).toUInt()

fun GetDefaultCompartmentId(): UInt = proc(procs, 171, "IPHLPAPI.dll", "GetDefaultCompartmentId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetNetworkInformation(NetworkGuid: CPointer<*>?, CompartmentId: CPointer<*>?, SiteId: CPointer<*>?, NetworkName: CPointer<*>?, Length: UInt): UInt = proc(procs, 172, "IPHLPAPI.dll", "GetNetworkInformation").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(NetworkGuid), address(CompartmentId), address(SiteId), address(NetworkName), Length.toInt()).toUInt()

fun GetNetworkInformation(NetworkGuid: CValuesRef<*>?, CompartmentId: CValuesRef<*>?, SiteId: CValuesRef<*>?, NetworkName: CValuesRef<*>?, Length: UInt): UInt = memScoped { GetNetworkInformation(NetworkGuid?.getPointer(this), CompartmentId?.getPointer(this), SiteId?.getPointer(this), NetworkName?.getPointer(this), Length) }

fun SetNetworkInformation(NetworkGuid: CPointer<*>?, CompartmentId: UInt, NetworkName: CPointer<*>?): UInt = proc(procs, 173, "IPHLPAPI.dll", "SetNetworkInformation").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(NetworkGuid), CompartmentId.toInt(), address(NetworkName)).toUInt()

fun SetNetworkInformation(NetworkGuid: CValuesRef<*>?, CompartmentId: UInt, NetworkName: CValuesRef<*>?): UInt = memScoped { SetNetworkInformation(NetworkGuid?.getPointer(this), CompartmentId, NetworkName?.getPointer(this)) }

fun ConvertLengthToIpv4Mask(MaskLength: UInt, Mask: CPointer<*>?): UInt = proc(procs, 174, "IPHLPAPI.dll", "ConvertLengthToIpv4Mask").toCPointer<CFunction<(Int, Long) -> Int>>()!!(MaskLength.toInt(), address(Mask)).toUInt()

fun ConvertLengthToIpv4Mask(MaskLength: UInt, Mask: CValuesRef<*>?): UInt = memScoped { ConvertLengthToIpv4Mask(MaskLength, Mask?.getPointer(this)) }

fun ConvertIpv4MaskToLength(Mask: UInt, MaskLength: CPointer<*>?): UInt = proc(procs, 175, "IPHLPAPI.dll", "ConvertIpv4MaskToLength").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Mask.toInt(), address(MaskLength)).toUInt()

fun ConvertIpv4MaskToLength(Mask: UInt, MaskLength: CValuesRef<*>?): UInt = memScoped { ConvertIpv4MaskToLength(Mask, MaskLength?.getPointer(this)) }

fun GetDnsSettings(Settings: CPointer<*>?): UInt = proc(procs, 176, "IPHLPAPI.dll", "GetDnsSettings").toCPointer<CFunction<(Long) -> Int>>()!!(address(Settings)).toUInt()

fun GetDnsSettings(Settings: CValuesRef<*>?): UInt = memScoped { GetDnsSettings(Settings?.getPointer(this)) }

fun FreeDnsSettings(Settings: CPointer<*>?): Unit = proc(procs, 177, "IPHLPAPI.dll", "FreeDnsSettings").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Settings))

fun FreeDnsSettings(Settings: CValuesRef<*>?): Unit = memScoped { FreeDnsSettings(Settings?.getPointer(this)) }

fun SetDnsSettings(Settings: CPointer<*>?): UInt = proc(procs, 178, "IPHLPAPI.dll", "SetDnsSettings").toCPointer<CFunction<(Long) -> Int>>()!!(address(Settings)).toUInt()

fun SetDnsSettings(Settings: CValuesRef<*>?): UInt = memScoped { SetDnsSettings(Settings?.getPointer(this)) }

fun GetInterfaceDnsSettings(Interface: CValue<GUID>, Settings: CPointer<*>?): UInt = memScoped { proc(procs, 179, "IPHLPAPI.dll", "GetInterfaceDnsSettings").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(Interface.getPointer(this), sizeOf<GUID>()), address(Settings)).toUInt() }

fun GetInterfaceDnsSettings(Interface: CValue<GUID>, Settings: CValuesRef<*>?): UInt = memScoped { GetInterfaceDnsSettings(Interface, Settings?.getPointer(this)) }

fun FreeInterfaceDnsSettings(Settings: CPointer<*>?): Unit = proc(procs, 180, "IPHLPAPI.dll", "FreeInterfaceDnsSettings").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Settings))

fun FreeInterfaceDnsSettings(Settings: CValuesRef<*>?): Unit = memScoped { FreeInterfaceDnsSettings(Settings?.getPointer(this)) }

fun SetInterfaceDnsSettings(Interface: CValue<GUID>, Settings: CPointer<*>?): UInt = memScoped { proc(procs, 181, "IPHLPAPI.dll", "SetInterfaceDnsSettings").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(Interface.getPointer(this), sizeOf<GUID>()), address(Settings)).toUInt() }

fun SetInterfaceDnsSettings(Interface: CValue<GUID>, Settings: CValuesRef<*>?): UInt = memScoped { SetInterfaceDnsSettings(Interface, Settings?.getPointer(this)) }

fun GetNetworkConnectivityHint(ConnectivityHint: CPointer<*>?): UInt = proc(procs, 182, "IPHLPAPI.dll", "GetNetworkConnectivityHint").toCPointer<CFunction<(Long) -> Int>>()!!(address(ConnectivityHint)).toUInt()

fun GetNetworkConnectivityHint(ConnectivityHint: CValuesRef<*>?): UInt = memScoped { GetNetworkConnectivityHint(ConnectivityHint?.getPointer(this)) }

fun GetNetworkConnectivityHintForInterface(InterfaceIndex: UInt, ConnectivityHint: CPointer<*>?): UInt = proc(procs, 183, "IPHLPAPI.dll", "GetNetworkConnectivityHintForInterface").toCPointer<CFunction<(Int, Long) -> Int>>()!!(InterfaceIndex.toInt(), address(ConnectivityHint)).toUInt()

fun GetNetworkConnectivityHintForInterface(InterfaceIndex: UInt, ConnectivityHint: CValuesRef<*>?): UInt = memScoped { GetNetworkConnectivityHintForInterface(InterfaceIndex, ConnectivityHint?.getPointer(this)) }

fun NotifyNetworkConnectivityHintChange(Callback: CPointer<*>?, CallerContext: CPointer<*>?, InitialNotification: UByte, NotificationHandle: CPointer<*>?): UInt = proc(procs, 184, "IPHLPAPI.dll", "NotifyNetworkConnectivityHintChange").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Callback), address(CallerContext), InitialNotification.toInt(), address(NotificationHandle)).toUInt()

fun NotifyNetworkConnectivityHintChange(Callback: CValuesRef<*>?, CallerContext: CValuesRef<*>?, InitialNotification: UByte, NotificationHandle: CValuesRef<*>?): UInt = memScoped { NotifyNetworkConnectivityHintChange(Callback?.getPointer(this), CallerContext?.getPointer(this), InitialNotification, NotificationHandle?.getPointer(this)) }

fun CreateFlVirtualInterface(Row: CPointer<*>?): UInt = proc(procs, 185, "IPHLPAPI.DLL", "CreateFlVirtualInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun CreateFlVirtualInterface(Row: CValuesRef<*>?): UInt = memScoped { CreateFlVirtualInterface(Row?.getPointer(this)) }

fun DeleteFlVirtualInterface(Row: CPointer<*>?): UInt = proc(procs, 186, "IPHLPAPI.DLL", "DeleteFlVirtualInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun DeleteFlVirtualInterface(Row: CValuesRef<*>?): UInt = memScoped { DeleteFlVirtualInterface(Row?.getPointer(this)) }

fun InitializeFlVirtualInterfaceEntry(Row: CPointer<*>?): Unit = proc(procs, 187, "IPHLPAPI.DLL", "InitializeFlVirtualInterfaceEntry").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Row))

fun InitializeFlVirtualInterfaceEntry(Row: CValuesRef<*>?): Unit = memScoped { InitializeFlVirtualInterfaceEntry(Row?.getPointer(this)) }

fun SetFlVirtualInterface(Row: CPointer<*>?): UInt = proc(procs, 188, "IPHLPAPI.DLL", "SetFlVirtualInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun SetFlVirtualInterface(Row: CValuesRef<*>?): UInt = memScoped { SetFlVirtualInterface(Row?.getPointer(this)) }

fun GetFlVirtualInterface(Row: CPointer<*>?): UInt = proc(procs, 189, "IPHLPAPI.DLL", "GetFlVirtualInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(Row)).toUInt()

fun GetFlVirtualInterface(Row: CValuesRef<*>?): UInt = memScoped { GetFlVirtualInterface(Row?.getPointer(this)) }

fun GetFlVirtualInterfaceTable(Family: UShort, Table: CPointer<*>?): UInt = proc(procs, 190, "IPHLPAPI.DLL", "GetFlVirtualInterfaceTable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Family.toInt(), address(Table)).toUInt()

fun GetFlVirtualInterfaceTable(Family: UShort, Table: CValuesRef<*>?): UInt = memScoped { GetFlVirtualInterfaceTable(Family, Table?.getPointer(this)) }

fun PfCreateInterface(dwName: UInt, inAction: Int, outAction: Int, bUseLog: Int, bMustBeUnique: Int, ppInterface: CPointer<*>?): UInt = proc(procs, 191, "IPHLPAPI.dll", "PfCreateInterface").toCPointer<CFunction<(Int, Int, Int, Int, Int, Long) -> Int>>()!!(dwName.toInt(), inAction, outAction, bUseLog, bMustBeUnique, address(ppInterface)).toUInt()

fun PfCreateInterface(dwName: UInt, inAction: Int, outAction: Int, bUseLog: Int, bMustBeUnique: Int, ppInterface: CValuesRef<*>?): UInt = memScoped { PfCreateInterface(dwName, inAction, outAction, bUseLog, bMustBeUnique, ppInterface?.getPointer(this)) }

fun PfDeleteInterface(pInterface: CPointer<*>?): UInt = proc(procs, 192, "IPHLPAPI.dll", "PfDeleteInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInterface)).toUInt()

fun PfDeleteInterface(pInterface: CValuesRef<*>?): UInt = memScoped { PfDeleteInterface(pInterface?.getPointer(this)) }

fun PfAddFiltersToInterface(ih: CPointer<*>?, cInFilters: UInt, pfiltIn: CPointer<*>?, cOutFilters: UInt, pfiltOut: CPointer<*>?, pfHandle: CPointer<*>?): UInt = proc(procs, 193, "IPHLPAPI.dll", "PfAddFiltersToInterface").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ih), cInFilters.toInt(), address(pfiltIn), cOutFilters.toInt(), address(pfiltOut), address(pfHandle)).toUInt()

fun PfAddFiltersToInterface(ih: CValuesRef<*>?, cInFilters: UInt, pfiltIn: CValuesRef<*>?, cOutFilters: UInt, pfiltOut: CValuesRef<*>?, pfHandle: CValuesRef<*>?): UInt = memScoped { PfAddFiltersToInterface(ih?.getPointer(this), cInFilters, pfiltIn?.getPointer(this), cOutFilters, pfiltOut?.getPointer(this), pfHandle?.getPointer(this)) }

fun PfRemoveFiltersFromInterface(ih: CPointer<*>?, cInFilters: UInt, pfiltIn: CPointer<*>?, cOutFilters: UInt, pfiltOut: CPointer<*>?): UInt = proc(procs, 194, "IPHLPAPI.dll", "PfRemoveFiltersFromInterface").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ih), cInFilters.toInt(), address(pfiltIn), cOutFilters.toInt(), address(pfiltOut)).toUInt()

fun PfRemoveFiltersFromInterface(ih: CValuesRef<*>?, cInFilters: UInt, pfiltIn: CValuesRef<*>?, cOutFilters: UInt, pfiltOut: CValuesRef<*>?): UInt = memScoped { PfRemoveFiltersFromInterface(ih?.getPointer(this), cInFilters, pfiltIn?.getPointer(this), cOutFilters, pfiltOut?.getPointer(this)) }

fun PfRemoveFilterHandles(pInterface: CPointer<*>?, cFilters: UInt, pvHandles: CPointer<*>?): UInt = proc(procs, 195, "IPHLPAPI.dll", "PfRemoveFilterHandles").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pInterface), cFilters.toInt(), address(pvHandles)).toUInt()

fun PfRemoveFilterHandles(pInterface: CValuesRef<*>?, cFilters: UInt, pvHandles: CValuesRef<*>?): UInt = memScoped { PfRemoveFilterHandles(pInterface?.getPointer(this), cFilters, pvHandles?.getPointer(this)) }

fun PfUnBindInterface(pInterface: CPointer<*>?): UInt = proc(procs, 196, "IPHLPAPI.dll", "PfUnBindInterface").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInterface)).toUInt()

fun PfUnBindInterface(pInterface: CValuesRef<*>?): UInt = memScoped { PfUnBindInterface(pInterface?.getPointer(this)) }

fun PfBindInterfaceToIndex(pInterface: CPointer<*>?, dwIndex: UInt, pfatLinkType: Int, LinkIPAddress: CPointer<*>?): UInt = proc(procs, 197, "IPHLPAPI.dll", "PfBindInterfaceToIndex").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pInterface), dwIndex.toInt(), pfatLinkType, address(LinkIPAddress)).toUInt()

fun PfBindInterfaceToIndex(pInterface: CValuesRef<*>?, dwIndex: UInt, pfatLinkType: Int, LinkIPAddress: CValuesRef<*>?): UInt = memScoped { PfBindInterfaceToIndex(pInterface?.getPointer(this), dwIndex, pfatLinkType, LinkIPAddress?.getPointer(this)) }

fun PfBindInterfaceToIPAddress(pInterface: CPointer<*>?, pfatType: Int, IPAddress: CPointer<*>?): UInt = proc(procs, 198, "IPHLPAPI.dll", "PfBindInterfaceToIPAddress").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pInterface), pfatType, address(IPAddress)).toUInt()

fun PfBindInterfaceToIPAddress(pInterface: CValuesRef<*>?, pfatType: Int, IPAddress: CValuesRef<*>?): UInt = memScoped { PfBindInterfaceToIPAddress(pInterface?.getPointer(this), pfatType, IPAddress?.getPointer(this)) }

fun PfRebindFilters(pInterface: CPointer<*>?, pLateBindInfo: CPointer<*>?): UInt = proc(procs, 199, "IPHLPAPI.dll", "PfRebindFilters").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pInterface), address(pLateBindInfo)).toUInt()

fun PfRebindFilters(pInterface: CValuesRef<*>?, pLateBindInfo: CValuesRef<*>?): UInt = memScoped { PfRebindFilters(pInterface?.getPointer(this), pLateBindInfo?.getPointer(this)) }

fun PfAddGlobalFilterToInterface(pInterface: CPointer<*>?, gfFilter: Int): UInt = proc(procs, 200, "IPHLPAPI.dll", "PfAddGlobalFilterToInterface").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pInterface), gfFilter).toUInt()

fun PfAddGlobalFilterToInterface(pInterface: CValuesRef<*>?, gfFilter: Int): UInt = memScoped { PfAddGlobalFilterToInterface(pInterface?.getPointer(this), gfFilter) }

fun PfRemoveGlobalFilterFromInterface(pInterface: CPointer<*>?, gfFilter: Int): UInt = proc(procs, 201, "IPHLPAPI.dll", "PfRemoveGlobalFilterFromInterface").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pInterface), gfFilter).toUInt()

fun PfRemoveGlobalFilterFromInterface(pInterface: CValuesRef<*>?, gfFilter: Int): UInt = memScoped { PfRemoveGlobalFilterFromInterface(pInterface?.getPointer(this), gfFilter) }

fun PfMakeLog(hEvent: CPointer<*>?): UInt = proc(procs, 202, "IPHLPAPI.dll", "PfMakeLog").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent)).toUInt()

fun PfMakeLog(hEvent: CValuesRef<*>?): UInt = memScoped { PfMakeLog(hEvent?.getPointer(this)) }

fun PfSetLogBuffer(pbBuffer: CPointer<*>?, dwSize: UInt, dwThreshold: UInt, dwEntries: UInt, pdwLoggedEntries: CPointer<*>?, pdwLostEntries: CPointer<*>?, pdwSizeUsed: CPointer<*>?): UInt = proc(procs, 203, "IPHLPAPI.dll", "PfSetLogBuffer").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pbBuffer), dwSize.toInt(), dwThreshold.toInt(), dwEntries.toInt(), address(pdwLoggedEntries), address(pdwLostEntries), address(pdwSizeUsed)).toUInt()

fun PfSetLogBuffer(pbBuffer: CValuesRef<*>?, dwSize: UInt, dwThreshold: UInt, dwEntries: UInt, pdwLoggedEntries: CValuesRef<*>?, pdwLostEntries: CValuesRef<*>?, pdwSizeUsed: CValuesRef<*>?): UInt = memScoped { PfSetLogBuffer(pbBuffer?.getPointer(this), dwSize, dwThreshold, dwEntries, pdwLoggedEntries?.getPointer(this), pdwLostEntries?.getPointer(this), pdwSizeUsed?.getPointer(this)) }

fun PfDeleteLog(): UInt = proc(procs, 204, "IPHLPAPI.dll", "PfDeleteLog").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun PfGetInterfaceStatistics(pInterface: CPointer<*>?, ppfStats: CPointer<*>?, pdwBufferSize: CPointer<*>?, fResetCounters: Int): UInt = proc(procs, 205, "IPHLPAPI.dll", "PfGetInterfaceStatistics").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pInterface), address(ppfStats), address(pdwBufferSize), fResetCounters).toUInt()

fun PfGetInterfaceStatistics(pInterface: CValuesRef<*>?, ppfStats: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, fResetCounters: Int): UInt = memScoped { PfGetInterfaceStatistics(pInterface?.getPointer(this), ppfStats?.getPointer(this), pdwBufferSize?.getPointer(this), fResetCounters) }

fun PfTestPacket(pInInterface: CPointer<*>?, pOutInterface: CPointer<*>?, cBytes: UInt, pbPacket: CPointer<*>?, ppAction: CPointer<*>?): UInt = proc(procs, 206, "IPHLPAPI.dll", "PfTestPacket").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pInInterface), address(pOutInterface), cBytes.toInt(), address(pbPacket), address(ppAction)).toUInt()

fun PfTestPacket(pInInterface: CValuesRef<*>?, pOutInterface: CValuesRef<*>?, cBytes: UInt, pbPacket: CValuesRef<*>?, ppAction: CValuesRef<*>?): UInt = memScoped { PfTestPacket(pInInterface?.getPointer(this), pOutInterface?.getPointer(this), cBytes, pbPacket?.getPointer(this), ppAction?.getPointer(this)) }

class DNS_DOH_SERVER_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Template: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class DNS_DOT_SERVER_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Hostname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Port: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class DNS_INTERFACE_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NameServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RegistrationEnabled: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RegisterAdapterName: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var EnableLLMNR: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var QueryAdapterName: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ProfileNameServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DNS_INTERFACE_SETTINGS3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NameServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RegistrationEnabled: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RegisterAdapterName: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var EnableLLMNR: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var QueryAdapterName: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ProfileNameServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var DisableUnconstrainedQueries: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SupplementalSearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cServerProperties: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ServerProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cProfileServerProperties: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ProfileServerProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class DNS_INTERFACE_SETTINGS4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NameServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RegistrationEnabled: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RegisterAdapterName: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var EnableLLMNR: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var QueryAdapterName: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ProfileNameServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var DisableUnconstrainedQueries: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SupplementalSearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cServerProperties: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ServerProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cProfileServerProperties: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ProfileServerProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var EncryptedDnsAdapterFlags: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class DNS_INTERFACE_SETTINGS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val SettingsV1: DNS_INTERFACE_SETTINGS get() = memberAt(0L)
    var DisableUnconstrainedQueries: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SupplementalSearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DNS_SERVER_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Property: DNS_SERVER_PROPERTY_TYPES get() = memberAt(16L)
}

typealias DNS_SERVER_PROPERTY_TYPE = Int

const val DnsServerInvalidProperty: Int = 0

const val DnsServerDohProperty: Int = 1

const val DnsServerDotProperty: Int = 2

class DNS_SERVER_PROPERTY_TYPES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var DohSettings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DotSettings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DNS_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Hostname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DNS_SETTINGS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Hostname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SearchList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SettingFlags: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class FIXED_INFO_W2KSP1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(600, 8)

    val HostName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val DomainName: CPointer<ByteVar> get() = arrayMemberAt(132L)
    var CurrentDnsServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    val DnsServerList: IP_ADDR_STRING get() = memberAt(272L)
    var NodeType: UInt
        get() = memberAt<UIntVar>(320L).value
        set(value) {
            memberAt<UIntVar>(320L).value = value
        }
    val ScopeId: CPointer<ByteVar> get() = arrayMemberAt(324L)
    var EnableRouting: UInt
        get() = memberAt<UIntVar>(584L).value
        set(value) {
            memberAt<UIntVar>(584L).value = value
        }
    var EnableProxy: UInt
        get() = memberAt<UIntVar>(588L).value
        set(value) {
            memberAt<UIntVar>(588L).value = value
        }
    var EnableDns: UInt
        get() = memberAt<UIntVar>(592L).value
        set(value) {
            memberAt<UIntVar>(592L).value = value
        }
}

typealias GET_ADAPTERS_ADDRESSES_FLAGS = UInt

const val GAA_FLAG_SKIP_UNICAST: UInt = 0x1u

const val GAA_FLAG_SKIP_ANYCAST: UInt = 0x2u

const val GAA_FLAG_SKIP_MULTICAST: UInt = 0x4u

const val GAA_FLAG_SKIP_DNS_SERVER: UInt = 0x8u

const val GAA_FLAG_INCLUDE_PREFIX: UInt = 0x10u

const val GAA_FLAG_SKIP_FRIENDLY_NAME: UInt = 0x20u

const val GAA_FLAG_INCLUDE_WINS_INFO: UInt = 0x40u

const val GAA_FLAG_INCLUDE_GATEWAYS: UInt = 0x80u

const val GAA_FLAG_INCLUDE_ALL_INTERFACES: UInt = 0x100u

const val GAA_FLAG_INCLUDE_ALL_COMPARTMENTS: UInt = 0x200u

const val GAA_FLAG_INCLUDE_TUNNEL_BINDINGORDER: UInt = 0x400u

typealias GLOBAL_FILTER = Int

const val GF_FRAGMENTS: Int = 2

const val GF_STRONGHOST: Int = 8

const val GF_FRAGCACHE: Int = 9

typealias HIFTIMESTAMPCHANGE = COpaquePointer?

typealias ICMP4_TYPE = Int

const val ICMP4_ECHO_REPLY: Int = 0

const val ICMP4_DST_UNREACH: Int = 3

const val ICMP4_SOURCE_QUENCH: Int = 4

const val ICMP4_REDIRECT: Int = 5

const val ICMP4_ECHO_REQUEST: Int = 8

const val ICMP4_ROUTER_ADVERT: Int = 9

const val ICMP4_ROUTER_SOLICIT: Int = 10

const val ICMP4_TIME_EXCEEDED: Int = 11

const val ICMP4_PARAM_PROB: Int = 12

const val ICMP4_TIMESTAMP_REQUEST: Int = 13

const val ICMP4_TIMESTAMP_REPLY: Int = 14

const val ICMP4_MASK_REQUEST: Int = 17

const val ICMP4_MASK_REPLY: Int = 18

typealias ICMP6_TYPE = Int

const val ICMP6_DST_UNREACH: Int = 1

const val ICMP6_PACKET_TOO_BIG: Int = 2

const val ICMP6_TIME_EXCEEDED: Int = 3

const val ICMP6_PARAM_PROB: Int = 4

const val ICMP6_ECHO_REQUEST: Int = 128

const val ICMP6_ECHO_REPLY: Int = 129

const val ICMP6_MEMBERSHIP_QUERY: Int = 130

const val ICMP6_MEMBERSHIP_REPORT: Int = 131

const val ICMP6_MEMBERSHIP_REDUCTION: Int = 132

const val ND_ROUTER_SOLICIT: Int = 133

const val ND_ROUTER_ADVERT: Int = 134

const val ND_NEIGHBOR_SOLICIT: Int = 135

const val ND_NEIGHBOR_ADVERT: Int = 136

const val ND_REDIRECT: Int = 137

const val ICMP6_V2_MEMBERSHIP_REPORT: Int = 143

class ICMPV6_ECHO_REPLY_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val Address: IPV6_ADDRESS_EX get() = memberAt(0L)
    var Status: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var RoundTripTime: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class ICMP_ECHO_REPLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Address: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RoundTripTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DataSize: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Options: IP_OPTION_INFORMATION get() = memberAt(24L)
}

class ICMP_ECHO_REPLY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Address: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RoundTripTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DataSize: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Options: IP_OPTION_INFORMATION32 get() = memberAt(24L)
}

typealias IF_ACCESS_TYPE = Int

const val IF_ACCESS_LOOPBACK: Int = 1

const val IF_ACCESS_BROADCAST: Int = 2

const val IF_ACCESS_POINT_TO_POINT: Int = 3

const val IF_ACCESS_POINTTOPOINT: Int = 3

const val IF_ACCESS_POINT_TO_MULTI_POINT: Int = 4

const val IF_ACCESS_POINTTOMULTIPOINT: Int = 4

class INTERFACE_HARDWARE_CROSSTIMESTAMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SystemTimestamp1: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var HardwareClockTimestamp: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SystemTimestamp2: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class INTERFACE_HARDWARE_TIMESTAMP_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(11, 1)

    var PtpV2OverUdpIPv4EventMessageReceive: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var PtpV2OverUdpIPv4AllMessageReceive: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var PtpV2OverUdpIPv4EventMessageTransmit: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PtpV2OverUdpIPv4AllMessageTransmit: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var PtpV2OverUdpIPv6EventMessageReceive: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var PtpV2OverUdpIPv6AllMessageReceive: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var PtpV2OverUdpIPv6EventMessageTransmit: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var PtpV2OverUdpIPv6AllMessageTransmit: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var AllReceive: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var AllTransmit: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var TaggedTransmit: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
}

class INTERFACE_SOFTWARE_TIMESTAMP_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var AllReceive: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AllTransmit: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var TaggedTransmit: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class INTERFACE_TIMESTAMP_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var HardwareClockFrequencyHz: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SupportsCrossTimestamp: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val HardwareCapabilities: INTERFACE_HARDWARE_TIMESTAMP_CAPABILITIES get() = memberAt(9L)
    val SoftwareCapabilities: INTERFACE_SOFTWARE_TIMESTAMP_CAPABILITIES get() = memberAt(20L)
}

typealias INTERNAL_IF_OPER_STATUS = Int

const val IF_OPER_STATUS_NON_OPERATIONAL: Int = 0

const val IF_OPER_STATUS_UNREACHABLE: Int = 1

const val IF_OPER_STATUS_DISCONNECTED: Int = 2

const val IF_OPER_STATUS_CONNECTING: Int = 3

const val IF_OPER_STATUS_CONNECTED: Int = 4

const val IF_OPER_STATUS_OPERATIONAL: Int = 5

class IPV6_ADDRESS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(26, 1)

    var sin6_port: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var sin6_flowinfo: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    val sin6_addr: CPointer<UShortVar> get() = arrayMemberAt(6L)
    var sin6_scope_id: UInt
        get() = memberAt<UIntVar>(22L).value
        set(value) {
            memberAt<UIntVar>(22L).value = value
        }
}

class IP_ADAPTER_ADDRESSES_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(448, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var IfIndex: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AdapterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FirstUnicastAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FirstAnycastAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FirstMulticastAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FirstDnsServerAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var DnsSuffix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val PhysicalAddress: CPointer<UByteVar> get() = arrayMemberAt(80L)
    var PhysicalAddressLength: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(92L)
    var Mtu: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var IfType: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var OperStatus: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var Ipv6IfIndex: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    val ZoneIndices: CPointer<UIntVar> get() = arrayMemberAt(112L)
    var FirstPrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var TransmitLinkSpeed: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
    var ReceiveLinkSpeed: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
    var FirstWinsServerAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var FirstGatewayAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var Ipv4Metric: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var Ipv6Metric: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    val Luid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(224L)
    val Dhcpv4Server: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(232L)
    var CompartmentId: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    val NetworkGuid: GUID get() = memberAt(252L)
    var ConnectionType: Int
        get() = memberAt<IntVar>(268L).value
        set(value) {
            memberAt<IntVar>(268L).value = value
        }
    var TunnelType: Int
        get() = memberAt<IntVar>(272L).value
        set(value) {
            memberAt<IntVar>(272L).value = value
        }
    val Dhcpv6Server: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(280L)
    val Dhcpv6ClientDuid: CPointer<UByteVar> get() = arrayMemberAt(296L)
    var Dhcpv6ClientDuidLength: UInt
        get() = memberAt<UIntVar>(428L).value
        set(value) {
            memberAt<UIntVar>(428L).value = value
        }
    var Dhcpv6Iaid: UInt
        get() = memberAt<UIntVar>(432L).value
        set(value) {
            memberAt<UIntVar>(432L).value = value
        }
    var FirstDnsSuffix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(440L).value
        set(value) {
            memberAt<COpaquePointerVar>(440L).value = value
        }
}

class IP_ADAPTER_ADDRESSES_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var IfIndex: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AdapterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FirstUnicastAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FirstAnycastAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FirstMulticastAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FirstDnsServerAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var DnsSuffix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var FriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val PhysicalAddress: CPointer<UByteVar> get() = arrayMemberAt(80L)
    var PhysicalAddressLength: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var Mtu: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var IfType: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var OperStatus: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var Ipv6IfIndex: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    val ZoneIndices: CPointer<UIntVar> get() = arrayMemberAt(112L)
    var FirstPrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
}

class IP_ADAPTER_ANYCAST_ADDRESS_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Flags: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
}

class IP_ADAPTER_DNS_SERVER_ADDRESS_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Reserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
}

class IP_ADAPTER_DNS_SUFFIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val String: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class IP_ADAPTER_GATEWAY_ADDRESS_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Reserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
}

class IP_ADAPTER_INDEX_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 4)

    var Index: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Name: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class IP_ADAPTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(704, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ComboIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val AdapterName: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val Description: CPointer<ByteVar> get() = arrayMemberAt(272L)
    var AddressLength: UInt
        get() = memberAt<UIntVar>(404L).value
        set(value) {
            memberAt<UIntVar>(404L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(408L)
    var Index: UInt
        get() = memberAt<UIntVar>(416L).value
        set(value) {
            memberAt<UIntVar>(416L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(420L).value
        set(value) {
            memberAt<UIntVar>(420L).value = value
        }
    var DhcpEnabled: UInt
        get() = memberAt<UIntVar>(424L).value
        set(value) {
            memberAt<UIntVar>(424L).value = value
        }
    var CurrentIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(432L).value
        set(value) {
            memberAt<COpaquePointerVar>(432L).value = value
        }
    val IpAddressList: IP_ADDR_STRING get() = memberAt(440L)
    val GatewayList: IP_ADDR_STRING get() = memberAt(488L)
    val DhcpServer: IP_ADDR_STRING get() = memberAt(536L)
    var HaveWins: Int
        get() = memberAt<IntVar>(584L).value
        set(value) {
            memberAt<IntVar>(584L).value = value
        }
    val PrimaryWinsServer: IP_ADDR_STRING get() = memberAt(592L)
    val SecondaryWinsServer: IP_ADDR_STRING get() = memberAt(640L)
    var LeaseObtained: Long
        get() = memberAt<LongVar>(688L).value
        set(value) {
            memberAt<LongVar>(688L).value = value
        }
    var LeaseExpires: Long
        get() = memberAt<LongVar>(696L).value
        set(value) {
            memberAt<LongVar>(696L).value = value
        }
}

class IP_ADAPTER_MULTICAST_ADDRESS_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Flags: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
}

class IP_ADAPTER_ORDER_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NumAdapters: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AdapterOrder: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class IP_ADAPTER_PREFIX_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Flags: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
    var PrefixLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class IP_ADAPTER_UNICAST_ADDRESS_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Flags: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
    var PrefixOrigin: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var SuffixOrigin: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var DadState: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var ValidLifetime: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PreferredLifetime: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var LeaseLifetime: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var OnLinkPrefixLength: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
}

class IP_ADAPTER_UNICAST_ADDRESS_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Flags: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
    var PrefixOrigin: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var SuffixOrigin: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var DadState: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var ValidLifetime: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PreferredLifetime: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var LeaseLifetime: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class IP_ADAPTER_WINS_SERVER_ADDRESS_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Length: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Reserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Alignment: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Address: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(16L)
}

class IP_ADDRESS_PREFIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val Prefix: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(0L)
    var PrefixLength: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
}

class IP_ADDRESS_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val String: CPointer<ByteVar> get() = arrayMemberAt(0L)
}

class IP_ADDR_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val IpAddress: IP_ADDRESS_STRING get() = memberAt(8L)
    val IpMask: IP_ADDRESS_STRING get() = memberAt(24L)
    var Context: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class IP_INTERFACE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    var NumAdapters: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Adapter: CPointer<IP_ADAPTER_INDEX_MAP> get() = arrayMemberAt(4L)
}

class IP_INTERFACE_NAME_INFO_W2KSP1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var Index: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MediaType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConnectionType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var AccessType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val DeviceGuid: GUID get() = memberAt(12L)
    val InterfaceGuid: GUID get() = memberAt(28L)
}

class IP_MCAST_COUNTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InMcastOctets: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var OutMcastOctets: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var InMcastPkts: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var OutMcastPkts: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class IP_OPTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Ttl: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Tos: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var OptionsSize: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var OptionsData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class IP_OPTION_INFORMATION32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Ttl: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Tos: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var OptionsSize: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var OptionsData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class IP_PER_ADAPTER_INFO_W2KSP1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var AutoconfigEnabled: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AutoconfigActive: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CurrentDnsServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val DnsServerList: IP_ADDR_STRING get() = memberAt(16L)
}

class IP_UNIDIRECTIONAL_ADAPTER_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NumAdapters: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Address: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class MIBICMPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    val icmpInStats: MIBICMPSTATS get() = memberAt(0L)
    val icmpOutStats: MIBICMPSTATS get() = memberAt(52L)
}

class MIBICMPSTATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwMsgs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwErrors: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDestUnreachs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTimeExcds: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwParmProbs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSrcQuenchs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRedirects: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwEchos: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwEchoReps: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwTimestamps: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwTimestampReps: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwAddrMasks: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwAddrMaskReps: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class MIBICMPSTATS_EX_XPSP1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1032, 4)

    var dwMsgs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwErrors: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgdwTypeCount: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class MIB_ANYCASTIPADDRESS_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Address: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(0L)
    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(32L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val ScopeId: windows.win32.networking.winsock.SCOPE_ID get() = memberAt(44L)
}

class MIB_ANYCASTIPADDRESS_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_ANYCASTIPADDRESS_ROW> get() = arrayMemberAt(8L)
}

class MIB_BEST_IF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwDestAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIB_BOUNDARYROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwGroupAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwGroupMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIB_FL_VIRTUAL_INTERFACE_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var Family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val IfLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(8L)
    var VirtualIfId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val CompartmentGuid: GUID get() = memberAt(20L)
    var IsolationMode: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var Origin: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    val VirtualIfLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(48L)
    var VirtualIfIndex: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var AllowLocalNd: UByte
        get() = memberAt<UByteVar>(60L).value
        set(value) {
            memberAt<UByteVar>(60L).value = value
        }
    var AttachedFlsnpiClients: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var FlsnpiClientConfigErrors: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var FlsnpiClientInjectErrors: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var FlsnpiClientCloneErrors: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var InFlsnpiIndicatedPackets: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var InFlsnpiClientReturnedPackets: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var InFlsnpiClientSilentlyDroppedPackets: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var InFlsnpiClientDroppedPackets: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var InFlsnpiClientInjectedPackets: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var InFlsnpiClientClonedPackets: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var OutFlsnpiIndicatedPackets: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var OutFlsnpiClientReturnedPackets: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var OutFlsnpiClientDroppedPackets: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    var OutFlsnpiClientSilentlyDroppedPackets: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var OutFlsnpiClientInjectedPackets: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
    var OutFlsnpiClientClonedPackets: ULong
        get() = memberAt<ULongVar>(176L).value
        set(value) {
            memberAt<ULongVar>(176L).value = value
        }
    var OutFlsnpiClientClonedPacketsForNbSplit: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
}

class MIB_FL_VIRTUAL_INTERFACE_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_FL_VIRTUAL_INTERFACE_ROW> get() = arrayMemberAt(8L)
}

class MIB_ICMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    val stats: MIBICMPINFO get() = memberAt(0L)
}

class MIB_ICMP_EX_XPSP1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2064, 4)

    val icmpInStats: MIBICMPSTATS_EX_XPSP1 get() = memberAt(0L)
    val icmpOutStats: MIBICMPSTATS_EX_XPSP1 get() = memberAt(1032L)
}

class MIB_IFNUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class MIB_IFROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(860, 4)

    val wszName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwIndex: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    var dwMtu: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
    var dwSpeed: UInt
        get() = memberAt<UIntVar>(524L).value
        set(value) {
            memberAt<UIntVar>(524L).value = value
        }
    var dwPhysAddrLen: UInt
        get() = memberAt<UIntVar>(528L).value
        set(value) {
            memberAt<UIntVar>(528L).value = value
        }
    val bPhysAddr: CPointer<UByteVar> get() = arrayMemberAt(532L)
    var dwAdminStatus: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwOperStatus: Int
        get() = memberAt<IntVar>(544L).value
        set(value) {
            memberAt<IntVar>(544L).value = value
        }
    var dwLastChange: UInt
        get() = memberAt<UIntVar>(548L).value
        set(value) {
            memberAt<UIntVar>(548L).value = value
        }
    var dwInOctets: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    var dwInUcastPkts: UInt
        get() = memberAt<UIntVar>(556L).value
        set(value) {
            memberAt<UIntVar>(556L).value = value
        }
    var dwInNUcastPkts: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
    var dwInDiscards: UInt
        get() = memberAt<UIntVar>(564L).value
        set(value) {
            memberAt<UIntVar>(564L).value = value
        }
    var dwInErrors: UInt
        get() = memberAt<UIntVar>(568L).value
        set(value) {
            memberAt<UIntVar>(568L).value = value
        }
    var dwInUnknownProtos: UInt
        get() = memberAt<UIntVar>(572L).value
        set(value) {
            memberAt<UIntVar>(572L).value = value
        }
    var dwOutOctets: UInt
        get() = memberAt<UIntVar>(576L).value
        set(value) {
            memberAt<UIntVar>(576L).value = value
        }
    var dwOutUcastPkts: UInt
        get() = memberAt<UIntVar>(580L).value
        set(value) {
            memberAt<UIntVar>(580L).value = value
        }
    var dwOutNUcastPkts: UInt
        get() = memberAt<UIntVar>(584L).value
        set(value) {
            memberAt<UIntVar>(584L).value = value
        }
    var dwOutDiscards: UInt
        get() = memberAt<UIntVar>(588L).value
        set(value) {
            memberAt<UIntVar>(588L).value = value
        }
    var dwOutErrors: UInt
        get() = memberAt<UIntVar>(592L).value
        set(value) {
            memberAt<UIntVar>(592L).value = value
        }
    var dwOutQLen: UInt
        get() = memberAt<UIntVar>(596L).value
        set(value) {
            memberAt<UIntVar>(596L).value = value
        }
    var dwDescrLen: UInt
        get() = memberAt<UIntVar>(600L).value
        set(value) {
            memberAt<UIntVar>(600L).value = value
        }
    val bDescr: CPointer<UByteVar> get() = arrayMemberAt(604L)
}

class MIB_IFSTACK_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var HigherLayerInterfaceIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LowerLayerInterfaceIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIB_IFSTACK_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_IFSTACK_ROW> get() = arrayMemberAt(4L)
}

class MIB_IFSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAdminStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOperationalStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bMHbeatActive: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var bMHbeatAlive: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class MIB_IFTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(864, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IFROW> get() = arrayMemberAt(4L)
}

typealias MIB_IF_ENTRY_LEVEL = Int

const val MibIfEntryNormal: Int = 0

const val MibIfEntryNormalWithoutStatistics: Int = 2

class MIB_IF_ROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1352, 8)

    class _InterfaceAndOperStatusFlags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(0L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val InterfaceGuid: GUID get() = memberAt(12L)
    val Alias: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(542L)
    var PhysicalAddressLength: UInt
        get() = memberAt<UIntVar>(1056L).value
        set(value) {
            memberAt<UIntVar>(1056L).value = value
        }
    val PhysicalAddress: CPointer<UByteVar> get() = arrayMemberAt(1060L)
    val PermanentPhysicalAddress: CPointer<UByteVar> get() = arrayMemberAt(1092L)
    var Mtu: UInt
        get() = memberAt<UIntVar>(1124L).value
        set(value) {
            memberAt<UIntVar>(1124L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(1128L).value
        set(value) {
            memberAt<UIntVar>(1128L).value = value
        }
    var TunnelType: Int
        get() = memberAt<IntVar>(1132L).value
        set(value) {
            memberAt<IntVar>(1132L).value = value
        }
    var MediaType: Int
        get() = memberAt<IntVar>(1136L).value
        set(value) {
            memberAt<IntVar>(1136L).value = value
        }
    var PhysicalMediumType: Int
        get() = memberAt<IntVar>(1140L).value
        set(value) {
            memberAt<IntVar>(1140L).value = value
        }
    var AccessType: Int
        get() = memberAt<IntVar>(1144L).value
        set(value) {
            memberAt<IntVar>(1144L).value = value
        }
    var DirectionType: Int
        get() = memberAt<IntVar>(1148L).value
        set(value) {
            memberAt<IntVar>(1148L).value = value
        }
    val InterfaceAndOperStatusFlags: _InterfaceAndOperStatusFlags_e__Struct get() = memberAt(1152L)
    var OperStatus: Int
        get() = memberAt<IntVar>(1156L).value
        set(value) {
            memberAt<IntVar>(1156L).value = value
        }
    var AdminStatus: Int
        get() = memberAt<IntVar>(1160L).value
        set(value) {
            memberAt<IntVar>(1160L).value = value
        }
    var MediaConnectState: Int
        get() = memberAt<IntVar>(1164L).value
        set(value) {
            memberAt<IntVar>(1164L).value = value
        }
    val NetworkGuid: GUID get() = memberAt(1168L)
    var ConnectionType: Int
        get() = memberAt<IntVar>(1184L).value
        set(value) {
            memberAt<IntVar>(1184L).value = value
        }
    var TransmitLinkSpeed: ULong
        get() = memberAt<ULongVar>(1192L).value
        set(value) {
            memberAt<ULongVar>(1192L).value = value
        }
    var ReceiveLinkSpeed: ULong
        get() = memberAt<ULongVar>(1200L).value
        set(value) {
            memberAt<ULongVar>(1200L).value = value
        }
    var InOctets: ULong
        get() = memberAt<ULongVar>(1208L).value
        set(value) {
            memberAt<ULongVar>(1208L).value = value
        }
    var InUcastPkts: ULong
        get() = memberAt<ULongVar>(1216L).value
        set(value) {
            memberAt<ULongVar>(1216L).value = value
        }
    var InNUcastPkts: ULong
        get() = memberAt<ULongVar>(1224L).value
        set(value) {
            memberAt<ULongVar>(1224L).value = value
        }
    var InDiscards: ULong
        get() = memberAt<ULongVar>(1232L).value
        set(value) {
            memberAt<ULongVar>(1232L).value = value
        }
    var InErrors: ULong
        get() = memberAt<ULongVar>(1240L).value
        set(value) {
            memberAt<ULongVar>(1240L).value = value
        }
    var InUnknownProtos: ULong
        get() = memberAt<ULongVar>(1248L).value
        set(value) {
            memberAt<ULongVar>(1248L).value = value
        }
    var InUcastOctets: ULong
        get() = memberAt<ULongVar>(1256L).value
        set(value) {
            memberAt<ULongVar>(1256L).value = value
        }
    var InMulticastOctets: ULong
        get() = memberAt<ULongVar>(1264L).value
        set(value) {
            memberAt<ULongVar>(1264L).value = value
        }
    var InBroadcastOctets: ULong
        get() = memberAt<ULongVar>(1272L).value
        set(value) {
            memberAt<ULongVar>(1272L).value = value
        }
    var OutOctets: ULong
        get() = memberAt<ULongVar>(1280L).value
        set(value) {
            memberAt<ULongVar>(1280L).value = value
        }
    var OutUcastPkts: ULong
        get() = memberAt<ULongVar>(1288L).value
        set(value) {
            memberAt<ULongVar>(1288L).value = value
        }
    var OutNUcastPkts: ULong
        get() = memberAt<ULongVar>(1296L).value
        set(value) {
            memberAt<ULongVar>(1296L).value = value
        }
    var OutDiscards: ULong
        get() = memberAt<ULongVar>(1304L).value
        set(value) {
            memberAt<ULongVar>(1304L).value = value
        }
    var OutErrors: ULong
        get() = memberAt<ULongVar>(1312L).value
        set(value) {
            memberAt<ULongVar>(1312L).value = value
        }
    var OutUcastOctets: ULong
        get() = memberAt<ULongVar>(1320L).value
        set(value) {
            memberAt<ULongVar>(1320L).value = value
        }
    var OutMulticastOctets: ULong
        get() = memberAt<ULongVar>(1328L).value
        set(value) {
            memberAt<ULongVar>(1328L).value = value
        }
    var OutBroadcastOctets: ULong
        get() = memberAt<ULongVar>(1336L).value
        set(value) {
            memberAt<ULongVar>(1336L).value = value
        }
    var OutQLen: ULong
        get() = memberAt<ULongVar>(1344L).value
        set(value) {
            memberAt<ULongVar>(1344L).value = value
        }
}

class MIB_IF_TABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1360, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_IF_ROW2> get() = arrayMemberAt(8L)
}

typealias MIB_IF_TABLE_LEVEL = Int

const val MibIfTableNormal: Int = 0

const val MibIfTableRaw: Int = 1

const val MibIfTableNormalWithoutStatistics: Int = 2

class MIB_INVERTEDIFSTACK_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var LowerLayerInterfaceIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HigherLayerInterfaceIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIB_INVERTEDIFSTACK_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_INVERTEDIFSTACK_ROW> get() = arrayMemberAt(4L)
}

class MIB_IPADDRROW_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBCastAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwReasmSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var unused1: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var unused2: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
}

class MIB_IPADDRROW_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwBCastAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwReasmSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var unused1: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
}

class MIB_IPADDRTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPADDRROW_XP> get() = arrayMemberAt(4L)
}

class MIB_IPDESTROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    val ForwardRow: MIB_IPFORWARDROW get() = memberAt(0L)
    var dwForwardPreference: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwForwardViewSet: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class MIB_IPDESTTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPDESTROW> get() = arrayMemberAt(4L)
}

class MIB_IPFORWARDNUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class MIB_IPFORWARDROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwForwardType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ForwardType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwForwardProto: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ForwardProto: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var dwForwardDest: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwForwardMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwForwardPolicy: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwForwardNextHop: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwForwardIfIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(20L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var dwForwardAge: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwForwardNextHopAS: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwForwardMetric1: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwForwardMetric2: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwForwardMetric3: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwForwardMetric4: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwForwardMetric5: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class MIB_IPFORWARDTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPFORWARDROW> get() = arrayMemberAt(4L)
}

class MIB_IPFORWARD_ROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(0L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val DestinationPrefix: IP_ADDRESS_PREFIX get() = memberAt(12L)
    val NextHop: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(44L)
    var SitePrefixLength: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var ValidLifetime: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var PreferredLifetime: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var Metric: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var Protocol: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var Loopback: UByte
        get() = memberAt<UByteVar>(92L).value
        set(value) {
            memberAt<UByteVar>(92L).value = value
        }
    var AutoconfigureAddress: UByte
        get() = memberAt<UByteVar>(93L).value
        set(value) {
            memberAt<UByteVar>(93L).value = value
        }
    var Publish: UByte
        get() = memberAt<UByteVar>(94L).value
        set(value) {
            memberAt<UByteVar>(94L).value = value
        }
    var Immortal: UByte
        get() = memberAt<UByteVar>(95L).value
        set(value) {
            memberAt<UByteVar>(95L).value = value
        }
    var Age: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var Origin: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
}

class MIB_IPFORWARD_TABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_IPFORWARD_ROW2> get() = arrayMemberAt(8L)
}

typealias MIB_IPFORWARD_TYPE = Int

const val MIB_IPROUTE_TYPE_OTHER: Int = 1

const val MIB_IPROUTE_TYPE_INVALID: Int = 2

const val MIB_IPROUTE_TYPE_DIRECT: Int = 3

const val MIB_IPROUTE_TYPE_INDIRECT: Int = 4

class MIB_IPINTERFACE_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var Family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(8L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaxReassemblySize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var InterfaceIdentifier: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var MinRouterAdvertisementInterval: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MaxRouterAdvertisementInterval: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var AdvertisingEnabled: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    var ForwardingEnabled: UByte
        get() = memberAt<UByteVar>(41L).value
        set(value) {
            memberAt<UByteVar>(41L).value = value
        }
    var WeakHostSend: UByte
        get() = memberAt<UByteVar>(42L).value
        set(value) {
            memberAt<UByteVar>(42L).value = value
        }
    var WeakHostReceive: UByte
        get() = memberAt<UByteVar>(43L).value
        set(value) {
            memberAt<UByteVar>(43L).value = value
        }
    var UseAutomaticMetric: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var UseNeighborUnreachabilityDetection: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var ManagedAddressConfigurationSupported: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
    var OtherStatefulConfigurationSupported: UByte
        get() = memberAt<UByteVar>(47L).value
        set(value) {
            memberAt<UByteVar>(47L).value = value
        }
    var AdvertiseDefaultRoute: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var RouterDiscoveryBehavior: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var DadTransmits: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BaseReachableTime: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var RetransmitTime: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var PathMtuDiscoveryTimeout: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var LinkLocalAddressBehavior: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var LinkLocalAddressTimeout: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    val ZoneIndices: CPointer<UIntVar> get() = arrayMemberAt(80L)
    var SitePrefixLength: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var Metric: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var NlMtu: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var Connected: UByte
        get() = memberAt<UByteVar>(156L).value
        set(value) {
            memberAt<UByteVar>(156L).value = value
        }
    var SupportsWakeUpPatterns: UByte
        get() = memberAt<UByteVar>(157L).value
        set(value) {
            memberAt<UByteVar>(157L).value = value
        }
    var SupportsNeighborDiscovery: UByte
        get() = memberAt<UByteVar>(158L).value
        set(value) {
            memberAt<UByteVar>(158L).value = value
        }
    var SupportsRouterDiscovery: UByte
        get() = memberAt<UByteVar>(159L).value
        set(value) {
            memberAt<UByteVar>(159L).value = value
        }
    var ReachableTime: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    val TransmitOffload: windows.win32.networking.winsock.NL_INTERFACE_OFFLOAD_ROD get() = memberAt(164L)
    val ReceiveOffload: windows.win32.networking.winsock.NL_INTERFACE_OFFLOAD_ROD get() = memberAt(165L)
    var DisableDefaultRoutes: UByte
        get() = memberAt<UByteVar>(166L).value
        set(value) {
            memberAt<UByteVar>(166L).value = value
        }
}

class MIB_IPINTERFACE_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_IPINTERFACE_ROW> get() = arrayMemberAt(8L)
}

class MIB_IPMCAST_BOUNDARY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwGroupAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwGroupMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MIB_IPMCAST_BOUNDARY_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPMCAST_BOUNDARY> get() = arrayMemberAt(4L)
}

class MIB_IPMCAST_GLOBAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwEnable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class MIB_IPMCAST_IF_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwTtl: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRateLimit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulInMcastOctets: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulOutMcastOctets: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MIB_IPMCAST_IF_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPMCAST_IF_ENTRY> get() = arrayMemberAt(4L)
}

class MIB_IPMCAST_MFE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var dwGroup: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSource: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSrcMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwUpStrmNgbr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwInIfIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwInIfProtocol: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRouteProtocol: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwRouteNetwork: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRouteMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulUpTime: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulExpiryTime: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulTimeOut: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ulNumOutIf: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val rgmioOutInfo: CPointer<MIB_IPMCAST_OIF_XP> get() = arrayMemberAt(60L)
}

class MIB_IPMCAST_MFE_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    var dwGroup: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSource: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSrcMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwUpStrmNgbr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwInIfIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwInIfProtocol: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRouteProtocol: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwRouteNetwork: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRouteMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulUpTime: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulExpiryTime: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulNumOutIf: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ulInPkts: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulInOctets: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulPktsDifferentIf: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulQueueOverflow: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val rgmiosOutStats: CPointer<MIB_IPMCAST_OIF_STATS_LH> get() = arrayMemberAt(64L)
}

class MIB_IPMCAST_MFE_STATS_EX_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 4)

    var dwGroup: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSource: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSrcMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwUpStrmNgbr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwInIfIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwInIfProtocol: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRouteProtocol: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwRouteNetwork: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRouteMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulUpTime: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulExpiryTime: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulNumOutIf: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ulInPkts: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulInOctets: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulPktsDifferentIf: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulQueueOverflow: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ulUninitMfe: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ulNegativeMfe: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ulInDiscards: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var ulInHdrErrors: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var ulTotalOutPackets: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val rgmiosOutStats: CPointer<MIB_IPMCAST_OIF_STATS_LH> get() = arrayMemberAt(84L)
}

class MIB_IPMCAST_OIF_STATS_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwOutIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNextHopAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDialContext: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulTtlTooLow: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulFragNeeded: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulOutPackets: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulOutDiscards: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MIB_IPMCAST_OIF_STATS_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwOutIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNextHopAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pvDialContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulTtlTooLow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulFragNeeded: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulOutPackets: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulOutDiscards: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class MIB_IPMCAST_OIF_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwOutIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNextHopAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MIB_IPMCAST_OIF_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwOutIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNextHopAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MIB_IPMCAST_SCOPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var dwGroupAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwGroupMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val snNameBuffer: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwStatus: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
}

class MIB_IPNETROW_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwType: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Type: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var dwIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPhysAddrLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val bPhysAddr: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var dwAddr: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class MIB_IPNETROW_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPhysAddrLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val bPhysAddr: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var dwAddr: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MIB_IPNETTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPNETROW_LH> get() = arrayMemberAt(4L)
}

class MIB_IPNET_ROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
        var Flags: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _ReachabilityTime_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var LastReachable: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var LastUnreachable: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Address: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(0L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(32L)
    val PhysicalAddress: CPointer<UByteVar> get() = arrayMemberAt(40L)
    var PhysicalAddressLength: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(80L)
    val ReachabilityTime: _ReachabilityTime_e__Union get() = memberAt(84L)
}

class MIB_IPNET_TABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_IPNET_ROW2> get() = arrayMemberAt(8L)
}

typealias MIB_IPNET_TYPE = Int

const val MIB_IPNET_TYPE_OTHER: Int = 1

const val MIB_IPNET_TYPE_INVALID: Int = 2

const val MIB_IPNET_TYPE_DYNAMIC: Int = 3

const val MIB_IPNET_TYPE_STATIC: Int = 4

class MIB_IPPATH_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var LastReachable: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var LastUnreachable: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Source: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(0L)
    val Destination: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(28L)
    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(56L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val CurrentNextHop: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(68L)
    var PathMtu: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var RttMean: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var RttDeviation: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(108L)
    var IsReachable: UByte
        get() = memberAt<UByteVar>(112L).value
        set(value) {
            memberAt<UByteVar>(112L).value = value
        }
    var LinkTransmitSpeed: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var LinkReceiveSpeed: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
}

class MIB_IPPATH_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_IPPATH_ROW> get() = arrayMemberAt(8L)
}

typealias MIB_IPSTATS_FORWARDING = Int

const val MIB_IP_FORWARDING: Int = 1

const val MIB_IP_NOT_FORWARDING: Int = 2

class MIB_IPSTATS_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwForwarding: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Forwarding: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var dwDefaultTTL: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInReceives: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwInHdrErrors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwInAddrErrors: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwForwDatagrams: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwInUnknownProtos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwInDiscards: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwInDelivers: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwOutRequests: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwRoutingDiscards: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwOutDiscards: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwOutNoRoutes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwReasmTimeout: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwReasmReqds: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwReasmOks: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwReasmFails: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwFragOks: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwFragFails: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwFragCreates: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwNumIf: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwNumAddr: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwNumRoutes: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class MIB_IPSTATS_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    var dwForwarding: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDefaultTTL: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInReceives: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwInHdrErrors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwInAddrErrors: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwForwDatagrams: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwInUnknownProtos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwInDiscards: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwInDelivers: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwOutRequests: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwRoutingDiscards: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwOutDiscards: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwOutNoRoutes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwReasmTimeout: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwReasmReqds: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwReasmOks: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwReasmFails: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwFragOks: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwFragFails: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwFragCreates: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwNumIf: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwNumAddr: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwNumRoutes: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class MIB_IP_NETWORK_CONNECTION_BANDWIDTH_ESTIMATES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val InboundBandwidthInformation: windows.win32.networking.winsock.NL_BANDWIDTH_INFORMATION get() = memberAt(0L)
    val OutboundBandwidthInformation: windows.win32.networking.winsock.NL_BANDWIDTH_INFORMATION get() = memberAt(24L)
}

class MIB_MCAST_LIMIT_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwTtl: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRateLimit: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIB_MFE_STATS_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPMCAST_MFE_STATS> get() = arrayMemberAt(4L)
}

class MIB_MFE_STATS_TABLE_EX_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class MIB_MFE_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_IPMCAST_MFE> get() = arrayMemberAt(4L)
}

class MIB_MULTICASTIPADDRESS_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Address: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(0L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(32L)
    val ScopeId: windows.win32.networking.winsock.SCOPE_ID get() = memberAt(40L)
}

class MIB_MULTICASTIPADDRESS_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_MULTICASTIPADDRESS_ROW> get() = arrayMemberAt(8L)
}

typealias MIB_NOTIFICATION_TYPE = Int

const val MibParameterNotification: Int = 0

const val MibAddInstance: Int = 1

const val MibDeleteInstance: Int = 2

const val MibInitialNotification: Int = 3

class MIB_OPAQUE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ullAlign: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val rgbyData: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var dwId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class MIB_OPAQUE_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVarId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rgdwVarIndex: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class MIB_PROXYARP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MIB_ROUTESTATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var bRoutesSetToStack: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class MIB_TCP6ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LocalAddr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(4L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val RemoteAddr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(28L)
    var dwRemoteScopeId: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class MIB_TCP6ROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    val LocalAddr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val RemoteAddr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(24L)
    var dwRemoteScopeId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwOffloadState: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class MIB_TCP6ROW_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    val ucLocalAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val ucRemoteAddr: CPointer<UByteVar> get() = arrayMemberAt(24L)
    var dwRemoteScopeId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var liCreateTimestamp: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    val OwningModuleInfo: CPointer<ULongVar> get() = arrayMemberAt(64L)
}

class MIB_TCP6ROW_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    val ucLocalAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val ucRemoteAddr: CPointer<UByteVar> get() = arrayMemberAt(24L)
    var dwRemoteScopeId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class MIB_TCP6TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCP6ROW> get() = arrayMemberAt(4L)
}

class MIB_TCP6TABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCP6ROW2> get() = arrayMemberAt(4L)
}

class MIB_TCP6TABLE_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCP6ROW_OWNER_MODULE> get() = arrayMemberAt(8L)
}

class MIB_TCP6TABLE_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCP6ROW_OWNER_PID> get() = arrayMemberAt(4L)
}

class MIB_TCPROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwOffloadState: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class MIB_TCPROW_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwState: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var State: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MIB_TCPROW_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var dwState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var liCreateTimestamp: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val OwningModuleInfo: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

class MIB_TCPROW_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MIB_TCPROW_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteAddr: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MIB_TCPSTATS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var RtoAlgorithm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwRtoMin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwRtoMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxConn: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwActiveOpens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPassiveOpens: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwAttemptFails: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwEstabResets: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwCurrEstab: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dw64InSegs: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var dw64OutSegs: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var dwRetransSegs: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwInErrs: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwOutRsts: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwNumConns: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class MIB_TCPSTATS_LH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwRtoAlgorithm: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var RtoAlgorithm: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var dwRtoMin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwRtoMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxConn: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwActiveOpens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPassiveOpens: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwAttemptFails: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwEstabResets: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwCurrEstab: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwInSegs: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwOutSegs: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwRetransSegs: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwInErrs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwOutRsts: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwNumConns: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class MIB_TCPSTATS_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwRtoAlgorithm: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRtoMin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwRtoMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxConn: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwActiveOpens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPassiveOpens: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwAttemptFails: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwEstabResets: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwCurrEstab: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwInSegs: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwOutSegs: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwRetransSegs: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwInErrs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwOutRsts: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwNumConns: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class MIB_TCPTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCPROW_LH> get() = arrayMemberAt(4L)
}

class MIB_TCPTABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCPROW2> get() = arrayMemberAt(4L)
}

class MIB_TCPTABLE_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCPROW_OWNER_MODULE> get() = arrayMemberAt(8L)
}

class MIB_TCPTABLE_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_TCPROW_OWNER_PID> get() = arrayMemberAt(4L)
}

typealias MIB_TCP_STATE = Int

const val MIB_TCP_STATE_CLOSED: Int = 1

const val MIB_TCP_STATE_LISTEN: Int = 2

const val MIB_TCP_STATE_SYN_SENT: Int = 3

const val MIB_TCP_STATE_SYN_RCVD: Int = 4

const val MIB_TCP_STATE_ESTAB: Int = 5

const val MIB_TCP_STATE_FIN_WAIT1: Int = 6

const val MIB_TCP_STATE_FIN_WAIT2: Int = 7

const val MIB_TCP_STATE_CLOSE_WAIT: Int = 8

const val MIB_TCP_STATE_CLOSING: Int = 9

const val MIB_TCP_STATE_LAST_ACK: Int = 10

const val MIB_TCP_STATE_TIME_WAIT: Int = 11

const val MIB_TCP_STATE_DELETE_TCB: Int = 12

const val MIB_TCP_STATE_RESERVED: Int = 100

class MIB_UDP6ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val dwLocalAddr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MIB_UDP6ROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var dwFlags: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val ucLocalAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var liCreateTimestamp: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(40L)
    val OwningModuleInfo: CPointer<ULongVar> get() = arrayMemberAt(48L)
    val ucRemoteAddr: CPointer<UByteVar> get() = arrayMemberAt(176L)
    var dwRemoteScopeId: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
}

class MIB_UDP6ROW_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var dwFlags: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val ucLocalAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var liCreateTimestamp: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(40L)
    val OwningModuleInfo: CPointer<ULongVar> get() = arrayMemberAt(48L)
}

class MIB_UDP6ROW_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val ucLocalAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dwLocalScopeId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MIB_UDP6TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDP6ROW> get() = arrayMemberAt(4L)
}

class MIB_UDP6TABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDP6ROW2> get() = arrayMemberAt(8L)
}

class MIB_UDP6TABLE_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDP6ROW_OWNER_MODULE> get() = arrayMemberAt(8L)
}

class MIB_UDP6TABLE_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDP6ROW_OWNER_PID> get() = arrayMemberAt(4L)
}

class MIB_UDPROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MIB_UDPROW2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var dwFlags: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var liCreateTimestamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    val OwningModuleInfo: CPointer<ULongVar> get() = arrayMemberAt(32L)
    var dwRemoteAddr: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var dwRemotePort: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
}

class MIB_UDPROW_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var dwFlags: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var liCreateTimestamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    val OwningModuleInfo: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

class MIB_UDPROW_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwLocalAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLocalPort: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOwningPid: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MIB_UDPSTATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwInDatagrams: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNoPorts: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInErrors: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwOutDatagrams: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwNumAddrs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class MIB_UDPSTATS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dw64InDatagrams: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwNoPorts: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwInErrors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dw64OutDatagrams: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwNumAddrs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MIB_UDPTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDPROW> get() = arrayMemberAt(4L)
}

class MIB_UDPTABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDPROW2> get() = arrayMemberAt(8L)
}

class MIB_UDPTABLE_OWNER_MODULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDPROW_OWNER_MODULE> get() = arrayMemberAt(8L)
}

class MIB_UDPTABLE_OWNER_PID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val table: CPointer<MIB_UDPROW_OWNER_PID> get() = arrayMemberAt(4L)
}

class MIB_UNICASTIPADDRESS_ROW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val Address: windows.win32.networking.winsock.SOCKADDR_INET get() = memberAt(0L)
    val InterfaceLuid: windows.win32.networkmanagement.ndis.NET_LUID_LH get() = memberAt(32L)
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PrefixOrigin: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var SuffixOrigin: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var ValidLifetime: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PreferredLifetime: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var OnLinkPrefixLength: UByte
        get() = memberAt<UByteVar>(60L).value
        set(value) {
            memberAt<UByteVar>(60L).value = value
        }
    var SkipAsSource: UByte
        get() = memberAt<UByteVar>(61L).value
        set(value) {
            memberAt<UByteVar>(61L).value = value
        }
    var DadState: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    val ScopeId: windows.win32.networking.winsock.SCOPE_ID get() = memberAt(68L)
    var CreationTimeStamp: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
}

class MIB_UNICASTIPADDRESS_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Table: CPointer<MIB_UNICASTIPADDRESS_ROW> get() = arrayMemberAt(8L)
}

typealias NET_ADDRESS_FORMAT = Int

const val NET_ADDRESS_FORMAT_UNSPECIFIED: Int = 0

const val NET_ADDRESS_DNS_NAME: Int = 1

const val NET_ADDRESS_IPV4: Int = 2

const val NET_ADDRESS_IPV6: Int = 3

class NET_ADDRESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(524, 4)

        class _NamedAddress_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(524, 2)

            val Address: CPointer<UShortVar> get() = arrayMemberAt(0L)
            val Port: CPointer<UShortVar> get() = arrayMemberAt(512L)
        }

        val NamedAddress: _NamedAddress_e__Struct get() = memberAt(0L)
        val Ipv4Address: windows.win32.networking.winsock.SOCKADDR_IN get() = memberAt(0L)
        val Ipv6Address: windows.win32.networking.winsock.SOCKADDR_IN6 get() = memberAt(0L)
        val IpAddress: windows.win32.networking.winsock.SOCKADDR get() = memberAt(0L)
    }

    var Format: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias NET_FL_ISOLATION_MODE = Int

const val NetFlIsolationModeNone: Int = 0

const val NetFlIsolationModeVlan: Int = 1

const val NetFlIsolationModeVsid: Int = 2

typealias NET_FL_VIRTUAL_INTERFACE_ORIGIN = Int

const val NetFlVirtualInterfaceOriginOid: Int = 0

const val NetFlVirtualInterfaceOriginApi: Int = 1

const val NetFlVirtualInterfaceOriginDefault: Int = 2

typealias PFADDRESSTYPE = Int

const val PF_IPV4: Int = 0

const val PF_IPV6: Int = 1

typealias PFFORWARD_ACTION = Int

const val PF_ACTION_FORWARD: Int = 0

const val PF_ACTION_DROP: Int = 1

typealias PFFRAMETYPE = Int

const val PFFT_FILTER: Int = 1

const val PFFT_FRAG: Int = 2

const val PFFT_SPOOF: Int = 3

class PFLOGFRAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Timestamp: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var pfeTypeOfFrame: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwTotalSizeUsed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFilterRule: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var wSizeOfAdditionalData: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var wSizeOfIpHeader: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var dwInterfaceName: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwIPIndex: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val bPacketData: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class PF_FILTER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwFilterFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRule: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pfatType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var SrcAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SrcMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DstAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DstMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fLateBound: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wSrcPort: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var wDstPort: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var wSrcPortHighRange: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var wDstPortHighRange: UShort
        get() = memberAt<UShortVar>(62L).value
        set(value) {
            memberAt<UShortVar>(62L).value = value
        }
}

class PF_FILTER_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwNumPacketsFiltered: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val info: PF_FILTER_DESCRIPTOR get() = memberAt(8L)
}

class PF_INTERFACE_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var pvDriverContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwInDrops: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwOutDrops: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var eaInAction: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var eaOutAction: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwNumInFilters: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwNumOutFilters: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwFrag: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwSpoof: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var liSYN: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var liTotalLogged: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var dwLostLogEntries: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val FilterInfo: CPointer<PF_FILTER_STATS> get() = arrayMemberAt(80L)
}

class PF_LATEBIND_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SrcAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DstAddr: COpaquePointer?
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

class TCPIP_OWNER_MODULE_BASIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pModuleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pModulePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias TCPIP_OWNER_MODULE_INFO_CLASS = Int

const val TCPIP_OWNER_MODULE_INFO_BASIC: Int = 0

typealias TCP_BOOLEAN_OPTIONAL = Int

const val TcpBoolOptDisabled: Int = 0

const val TcpBoolOptEnabled: Int = 1

const val TcpBoolOptUnchanged: Int = -1

typealias TCP_CONNECTION_OFFLOAD_STATE = Int

const val TcpConnectionOffloadStateInHost: Int = 0

const val TcpConnectionOffloadStateOffloading: Int = 1

const val TcpConnectionOffloadStateOffloaded: Int = 2

const val TcpConnectionOffloadStateUploading: Int = 3

const val TcpConnectionOffloadStateMax: Int = 4

class TCP_ESTATS_BANDWIDTH_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var OutboundBandwidth: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var InboundBandwidth: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var OutboundInstability: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var InboundInstability: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var OutboundBandwidthPeaked: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var InboundBandwidthPeaked: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
}

class TCP_ESTATS_BANDWIDTH_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var EnableCollectionOutbound: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EnableCollectionInbound: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class TCP_ESTATS_DATA_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var DataBytesOut: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var DataSegsOut: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var DataBytesIn: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var DataSegsIn: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SegsOut: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var SegsIn: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var SoftErrors: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var SoftErrorReason: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var SndUna: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SndNxt: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var SndMax: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ThruBytesAcked: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var RcvNxt: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ThruBytesReceived: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

class TCP_ESTATS_DATA_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_FINE_RTT_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var RttVar: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxRtt: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MinRtt: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SumRtt: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class TCP_ESTATS_FINE_RTT_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_OBS_REC_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var CurRwinRcvd: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxRwinRcvd: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MinRwinRcvd: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var WinScaleRcvd: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
}

class TCP_ESTATS_OBS_REC_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_PATH_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 4)

    var FastRetran: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Timeouts: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SubsequentTimeouts: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CurTimeoutCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AbruptTimeouts: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PktsRetrans: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BytesRetrans: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DupAcksIn: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SacksRcvd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SackBlocksRcvd: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var CongSignals: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PreCongSumCwnd: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PreCongSumRtt: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PostCongSumRtt: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PostCongCountRtt: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var EcnSignals: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var EceRcvd: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SendStall: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var QuenchRcvd: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var RetranThresh: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var SndDupAckEpisodes: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SumBytesReordered: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var NonRecovDa: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var NonRecovDaEpisodes: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var AckAfterFr: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var DsackDups: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var SampleRtt: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var SmoothedRtt: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var RttVar: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var MaxRtt: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var MinRtt: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var SumRtt: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var CountRtt: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var CurRto: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var MaxRto: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var MinRto: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var CurMss: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var MaxMss: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var MinMss: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var SpuriousRtoDetections: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
}

class TCP_ESTATS_PATH_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_REC_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var CurRwinSent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxRwinSent: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MinRwinSent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var LimRwin: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DupAckEpisodes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DupAcksOut: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CeRcvd: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var EcnSent: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var EcnNoncesRcvd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CurReasmQueue: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MaxReasmQueue: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var CurAppRQueue: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var MaxAppRQueue: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var WinScaleSent: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
}

class TCP_ESTATS_REC_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_SEND_BUFF_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CurRetxQueue: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MaxRetxQueue: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CurAppWQueue: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MaxAppWQueue: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class TCP_ESTATS_SEND_BUFF_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_SND_CONG_ROD_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SndLimTransRwin: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SndLimTimeRwin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SndLimBytesRwin: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SndLimTransCwnd: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SndLimTimeCwnd: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SndLimBytesCwnd: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SndLimTransSnd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SndLimTimeSnd: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var SndLimBytesSnd: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var SlowStart: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var CongAvoid: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var OtherReductions: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var CurCwnd: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var MaxSsCwnd: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var MaxCaCwnd: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var CurSsthresh: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var MaxSsthresh: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var MinSsthresh: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class TCP_ESTATS_SND_CONG_ROS_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var LimCwnd: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class TCP_ESTATS_SND_CONG_RW_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var EnableCollection: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_ESTATS_SYN_OPTS_ROS_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ActiveOpen: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var MssRcvd: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MssSent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias TCP_ESTATS_TYPE = Int

const val TcpConnectionEstatsSynOpts: Int = 0

const val TcpConnectionEstatsData: Int = 1

const val TcpConnectionEstatsSndCong: Int = 2

const val TcpConnectionEstatsPath: Int = 3

const val TcpConnectionEstatsSendBuff: Int = 4

const val TcpConnectionEstatsRec: Int = 5

const val TcpConnectionEstatsObsRec: Int = 6

const val TcpConnectionEstatsBandwidth: Int = 7

const val TcpConnectionEstatsFineRtt: Int = 8

const val TcpConnectionEstatsMaximum: Int = 9

class TCP_RESERVE_PORT_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var UpperRange: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var LowerRange: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias TCP_RTO_ALGORITHM = Int

const val TcpRtoAlgorithmOther: Int = 1

const val TcpRtoAlgorithmConstant: Int = 2

const val TcpRtoAlgorithmRsre: Int = 3

const val TcpRtoAlgorithmVanj: Int = 4

const val MIB_TCP_RTO_OTHER: Int = 1

const val MIB_TCP_RTO_CONSTANT: Int = 2

const val MIB_TCP_RTO_RSRE: Int = 3

const val MIB_TCP_RTO_VANJ: Int = 4

typealias TCP_SOFT_ERROR = Int

const val TcpErrorNone: Int = 0

const val TcpErrorBelowDataWindow: Int = 1

const val TcpErrorAboveDataWindow: Int = 2

const val TcpErrorBelowAckWindow: Int = 3

const val TcpErrorAboveAckWindow: Int = 4

const val TcpErrorBelowTsWindow: Int = 5

const val TcpErrorAboveTsWindow: Int = 6

const val TcpErrorDataChecksumError: Int = 7

const val TcpErrorDataLengthError: Int = 8

const val TcpErrorMaxSoftError: Int = 9

typealias TCP_TABLE_CLASS = Int

const val TCP_TABLE_BASIC_LISTENER: Int = 0

const val TCP_TABLE_BASIC_CONNECTIONS: Int = 1

const val TCP_TABLE_BASIC_ALL: Int = 2

const val TCP_TABLE_OWNER_PID_LISTENER: Int = 3

const val TCP_TABLE_OWNER_PID_CONNECTIONS: Int = 4

const val TCP_TABLE_OWNER_PID_ALL: Int = 5

const val TCP_TABLE_OWNER_MODULE_LISTENER: Int = 6

const val TCP_TABLE_OWNER_MODULE_CONNECTIONS: Int = 7

const val TCP_TABLE_OWNER_MODULE_ALL: Int = 8

typealias UDP_TABLE_CLASS = Int

const val UDP_TABLE_BASIC: Int = 0

const val UDP_TABLE_OWNER_PID: Int = 1

const val UDP_TABLE_OWNER_MODULE: Int = 2

