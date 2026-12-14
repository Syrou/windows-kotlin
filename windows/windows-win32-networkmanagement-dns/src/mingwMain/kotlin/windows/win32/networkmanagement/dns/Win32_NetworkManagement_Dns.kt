@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.dns

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(65)

const val SIZEOF_IP4_ADDRESS: UInt = 0x4u

const val IP4_ADDRESS_STRING_LENGTH: UInt = 0x10u

const val IP4_ADDRESS_STRING_BUFFER_LENGTH: UInt = 0x10u

const val DNS_ADDR_MAX_SOCKADDR_LENGTH: UInt = 0x20u

const val DNS_TYPE_ZERO: UInt = 0x0u

const val DNS_TYPE_A: UInt = 0x1u

const val DNS_TYPE_NS: UInt = 0x2u

const val DNS_TYPE_MD: UInt = 0x3u

const val DNS_TYPE_MF: UInt = 0x4u

const val DNS_TYPE_CNAME: UInt = 0x5u

const val DNS_TYPE_SOA: UInt = 0x6u

const val DNS_TYPE_MB: UInt = 0x7u

const val DNS_TYPE_MG: UInt = 0x8u

const val DNS_TYPE_MR: UInt = 0x9u

const val DNS_TYPE_NULL: UInt = 0xau

const val DNS_TYPE_WKS: UInt = 0xbu

const val DNS_TYPE_PTR: UInt = 0xcu

const val DNS_TYPE_HINFO: UInt = 0xdu

const val DNS_TYPE_MINFO: UInt = 0xeu

const val DNS_TYPE_MX: UInt = 0xfu

const val DNS_TYPE_TEXT: UInt = 0x10u

const val DNS_TYPE_RP: UInt = 0x11u

const val DNS_TYPE_AFSDB: UInt = 0x12u

const val DNS_TYPE_X25: UInt = 0x13u

const val DNS_TYPE_ISDN: UInt = 0x14u

const val DNS_TYPE_RT: UInt = 0x15u

const val DNS_TYPE_NSAP: UInt = 0x16u

const val DNS_TYPE_NSAPPTR: UInt = 0x17u

const val DNS_TYPE_SIG: UInt = 0x18u

const val DNS_TYPE_KEY: UInt = 0x19u

const val DNS_TYPE_PX: UInt = 0x1au

const val DNS_TYPE_GPOS: UInt = 0x1bu

const val DNS_TYPE_AAAA: UInt = 0x1cu

const val DNS_TYPE_LOC: UInt = 0x1du

const val DNS_TYPE_NXT: UInt = 0x1eu

const val DNS_TYPE_EID: UInt = 0x1fu

const val DNS_TYPE_NIMLOC: UInt = 0x20u

const val DNS_TYPE_SRV: UInt = 0x21u

const val DNS_TYPE_ATMA: UInt = 0x22u

const val DNS_TYPE_NAPTR: UInt = 0x23u

const val DNS_TYPE_KX: UInt = 0x24u

const val DNS_TYPE_CERT: UInt = 0x25u

const val DNS_TYPE_A6: UInt = 0x26u

const val DNS_TYPE_DNAME: UInt = 0x27u

const val DNS_TYPE_SINK: UInt = 0x28u

const val DNS_TYPE_OPT: UInt = 0x29u

const val DNS_TYPE_DS: UInt = 0x2bu

const val DNS_TYPE_RRSIG: UInt = 0x2eu

const val DNS_TYPE_NSEC: UInt = 0x2fu

const val DNS_TYPE_DNSKEY: UInt = 0x30u

const val DNS_TYPE_DHCID: UInt = 0x31u

const val DNS_TYPE_NSEC3: UInt = 0x32u

const val DNS_TYPE_NSEC3PARAM: UInt = 0x33u

const val DNS_TYPE_TLSA: UInt = 0x34u

const val DNS_TYPE_SVCB: UInt = 0x40u

const val DNS_TYPE_HTTPS: UInt = 0x41u

const val DNS_TYPE_UINFO: UInt = 0x64u

const val DNS_TYPE_UID: UInt = 0x65u

const val DNS_TYPE_GID: UInt = 0x66u

const val DNS_TYPE_UNSPEC: UInt = 0x67u

const val DNS_TYPE_ADDRS: UInt = 0xf8u

const val DNS_TYPE_TKEY: UInt = 0xf9u

const val DNS_TYPE_TSIG: UInt = 0xfau

const val DNS_TYPE_IXFR: UInt = 0xfbu

const val DNS_TYPE_AXFR: UInt = 0xfcu

const val DNS_TYPE_MAILB: UInt = 0xfdu

const val DNS_TYPE_MAILA: UInt = 0xfeu

const val DNS_TYPE_ALL: UInt = 0xffu

const val DNS_TYPE_ANY: UInt = 0xffu

const val DNS_TYPE_WINS: UInt = 0xff01u

const val DNS_TYPE_WINSR: UInt = 0xff02u

const val DNS_TYPE_NBSTAT: UInt = 0xff02u

const val DNS_RTYPE_A: UInt = 0x100u

const val DNS_RTYPE_NS: UInt = 0x200u

const val DNS_RTYPE_MD: UInt = 0x300u

const val DNS_RTYPE_MF: UInt = 0x400u

const val DNS_RTYPE_CNAME: UInt = 0x500u

const val DNS_RTYPE_SOA: UInt = 0x600u

const val DNS_RTYPE_MB: UInt = 0x700u

const val DNS_RTYPE_MG: UInt = 0x800u

const val DNS_RTYPE_MR: UInt = 0x900u

const val DNS_RTYPE_NULL: UInt = 0xa00u

const val DNS_RTYPE_WKS: UInt = 0xb00u

const val DNS_RTYPE_PTR: UInt = 0xc00u

const val DNS_RTYPE_HINFO: UInt = 0xd00u

const val DNS_RTYPE_MINFO: UInt = 0xe00u

const val DNS_RTYPE_MX: UInt = 0xf00u

const val DNS_RTYPE_TEXT: UInt = 0x1000u

const val DNS_RTYPE_RP: UInt = 0x1100u

const val DNS_RTYPE_AFSDB: UInt = 0x1200u

const val DNS_RTYPE_X25: UInt = 0x1300u

const val DNS_RTYPE_ISDN: UInt = 0x1400u

const val DNS_RTYPE_RT: UInt = 0x1500u

const val DNS_RTYPE_NSAP: UInt = 0x1600u

const val DNS_RTYPE_NSAPPTR: UInt = 0x1700u

const val DNS_RTYPE_SIG: UInt = 0x1800u

const val DNS_RTYPE_KEY: UInt = 0x1900u

const val DNS_RTYPE_PX: UInt = 0x1a00u

const val DNS_RTYPE_GPOS: UInt = 0x1b00u

const val DNS_RTYPE_AAAA: UInt = 0x1c00u

const val DNS_RTYPE_LOC: UInt = 0x1d00u

const val DNS_RTYPE_NXT: UInt = 0x1e00u

const val DNS_RTYPE_EID: UInt = 0x1f00u

const val DNS_RTYPE_NIMLOC: UInt = 0x2000u

const val DNS_RTYPE_SRV: UInt = 0x2100u

const val DNS_RTYPE_ATMA: UInt = 0x2200u

const val DNS_RTYPE_NAPTR: UInt = 0x2300u

const val DNS_RTYPE_KX: UInt = 0x2400u

const val DNS_RTYPE_CERT: UInt = 0x2500u

const val DNS_RTYPE_A6: UInt = 0x2600u

const val DNS_RTYPE_DNAME: UInt = 0x2700u

const val DNS_RTYPE_SINK: UInt = 0x2800u

const val DNS_RTYPE_OPT: UInt = 0x2900u

const val DNS_RTYPE_DS: UInt = 0x2b00u

const val DNS_RTYPE_RRSIG: UInt = 0x2e00u

const val DNS_RTYPE_NSEC: UInt = 0x2f00u

const val DNS_RTYPE_DNSKEY: UInt = 0x3000u

const val DNS_RTYPE_DHCID: UInt = 0x3100u

const val DNS_RTYPE_NSEC3: UInt = 0x3200u

const val DNS_RTYPE_NSEC3PARAM: UInt = 0x3300u

const val DNS_RTYPE_TLSA: UInt = 0x3400u

const val DNS_RTYPE_UINFO: UInt = 0x6400u

const val DNS_RTYPE_UID: UInt = 0x6500u

const val DNS_RTYPE_GID: UInt = 0x6600u

const val DNS_RTYPE_UNSPEC: UInt = 0x6700u

const val DNS_RTYPE_TKEY: UInt = 0xf900u

const val DNS_RTYPE_TSIG: UInt = 0xfa00u

const val DNS_RTYPE_IXFR: UInt = 0xfb00u

const val DNS_RTYPE_AXFR: UInt = 0xfc00u

const val DNS_RTYPE_MAILB: UInt = 0xfd00u

const val DNS_RTYPE_MAILA: UInt = 0xfe00u

const val DNS_RTYPE_ALL: UInt = 0xff00u

const val DNS_RTYPE_ANY: UInt = 0xff00u

const val DNS_RTYPE_WINS: UInt = 0x1ffu

const val DNS_RTYPE_WINSR: UInt = 0x2ffu

const val DNS_ATMA_FORMAT_E164: UInt = 0x1u

const val DNS_ATMA_FORMAT_AESA: UInt = 0x2u

const val DNS_ATMA_MAX_ADDR_LENGTH: UInt = 0x14u

const val DNS_ATMA_AESA_ADDR_LENGTH: UInt = 0x14u

const val DNS_ATMA_MAX_RECORD_LENGTH: UInt = 0x15u

const val DNSSEC_ALGORITHM_RSAMD5: UInt = 0x1u

const val DNSSEC_ALGORITHM_RSASHA1: UInt = 0x5u

const val DNSSEC_ALGORITHM_RSASHA1_NSEC3: UInt = 0x7u

const val DNSSEC_ALGORITHM_RSASHA256: UInt = 0x8u

const val DNSSEC_ALGORITHM_RSASHA512: UInt = 0xau

const val DNSSEC_ALGORITHM_ECDSAP256_SHA256: UInt = 0xdu

const val DNSSEC_ALGORITHM_ECDSAP384_SHA384: UInt = 0xeu

const val DNSSEC_ALGORITHM_NULL: UInt = 0xfdu

const val DNSSEC_ALGORITHM_PRIVATE: UInt = 0xfeu

const val DNSSEC_DIGEST_ALGORITHM_SHA1: UInt = 0x1u

const val DNSSEC_DIGEST_ALGORITHM_SHA256: UInt = 0x2u

const val DNSSEC_DIGEST_ALGORITHM_SHA384: UInt = 0x4u

const val DNSSEC_PROTOCOL_NONE: UInt = 0x0u

const val DNSSEC_PROTOCOL_TLS: UInt = 0x1u

const val DNSSEC_PROTOCOL_EMAIL: UInt = 0x2u

const val DNSSEC_PROTOCOL_DNSSEC: UInt = 0x3u

const val DNSSEC_PROTOCOL_IPSEC: UInt = 0x4u

const val DNSSEC_KEY_FLAG_NOAUTH: UInt = 0x1u

const val DNSSEC_KEY_FLAG_NOCONF: UInt = 0x2u

const val DNSSEC_KEY_FLAG_FLAG2: UInt = 0x4u

const val DNSSEC_KEY_FLAG_EXTEND: UInt = 0x8u

const val DNSSEC_KEY_FLAG_FLAG4: UInt = 0x10u

const val DNSSEC_KEY_FLAG_FLAG5: UInt = 0x20u

const val DNSSEC_KEY_FLAG_USER: UInt = 0x0u

const val DNSSEC_KEY_FLAG_ZONE: UInt = 0x40u

const val DNSSEC_KEY_FLAG_HOST: UInt = 0x80u

const val DNSSEC_KEY_FLAG_NTPE3: UInt = 0xc0u

const val DNSSEC_KEY_FLAG_FLAG8: UInt = 0x100u

const val DNSSEC_KEY_FLAG_FLAG9: UInt = 0x200u

const val DNSSEC_KEY_FLAG_FLAG10: UInt = 0x400u

const val DNSSEC_KEY_FLAG_FLAG11: UInt = 0x800u

const val DNSSEC_KEY_FLAG_SIG0: UInt = 0x0u

const val DNSSEC_KEY_FLAG_SIG1: UInt = 0x1000u

const val DNSSEC_KEY_FLAG_SIG2: UInt = 0x2000u

const val DNSSEC_KEY_FLAG_SIG3: UInt = 0x3000u

const val DNSSEC_KEY_FLAG_SIG4: UInt = 0x4000u

const val DNSSEC_KEY_FLAG_SIG5: UInt = 0x5000u

const val DNSSEC_KEY_FLAG_SIG6: UInt = 0x6000u

const val DNSSEC_KEY_FLAG_SIG7: UInt = 0x7000u

const val DNSSEC_KEY_FLAG_SIG8: UInt = 0x8000u

const val DNSSEC_KEY_FLAG_SIG9: UInt = 0x9000u

const val DNSSEC_KEY_FLAG_SIG10: UInt = 0xa000u

const val DNSSEC_KEY_FLAG_SIG11: UInt = 0xb000u

const val DNSSEC_KEY_FLAG_SIG12: UInt = 0xc000u

const val DNSSEC_KEY_FLAG_SIG13: UInt = 0xd000u

const val DNSSEC_KEY_FLAG_SIG14: UInt = 0xe000u

const val DNSSEC_KEY_FLAG_SIG15: UInt = 0xf000u

const val DNS_TKEY_MODE_SERVER_ASSIGN: UInt = 0x1u

const val DNS_TKEY_MODE_DIFFIE_HELLMAN: UInt = 0x2u

const val DNS_TKEY_MODE_GSS: UInt = 0x3u

const val DNS_TKEY_MODE_RESOLVER_ASSIGN: UInt = 0x4u

const val DDR_MAX_IP_HINTS: UInt = 0x4u

const val DNSREC_SECTION: UInt = 0x3u

const val DNSREC_QUESTION: UInt = 0x0u

const val DNSREC_ANSWER: UInt = 0x1u

const val DNSREC_AUTHORITY: UInt = 0x2u

const val DNSREC_ADDITIONAL: UInt = 0x3u

const val DNSREC_ZONE: UInt = 0x0u

const val DNSREC_PREREQ: UInt = 0x1u

const val DNSREC_UPDATE: UInt = 0x2u

const val DNSREC_DELETE: UInt = 0x4u

const val DNSREC_NOEXIST: UInt = 0x4u

const val DNS_RFC_MAX_UDP_PACKET_LENGTH: UInt = 0x200u

const val DNS_MAX_NAME_LENGTH: UInt = 0xffu

const val DNS_MAX_LABEL_LENGTH: UInt = 0x3fu

const val DNS_MAX_NAME_BUFFER_LENGTH: UInt = 0x100u

const val DNS_MAX_LABEL_BUFFER_LENGTH: UInt = 0x40u

const val DNS_CUSTOM_SERVER_TYPE_UDP: UInt = 0x1u

const val DNS_CUSTOM_SERVER_TYPE_DOH: UInt = 0x2u

const val DNS_CUSTOM_SERVER_TYPE_DOT: UInt = 0x3u

const val DNS_CUSTOM_SERVER_UDP_FALLBACK: UInt = 0x1u

const val DNS_CUSTOM_SERVER_UPGRADE_FROM_WELL_KNOWN_SERVERS: UInt = 0x2u

const val IP6_ADDRESS_STRING_LENGTH: UInt = 0x41u

const val IP6_ADDRESS_STRING_BUFFER_LENGTH: UInt = 0x41u

const val DNS_ADDRESS_STRING_LENGTH: UInt = 0x41u

const val DNS_PORT_HOST_ORDER: UInt = 0x35u

const val DNS_PORT_NET_ORDER: UInt = 0x3500u

const val INTERNET_DEFAULT_DNS_PORT: UInt = 0x35u

const val INTERNET_DEFAULT_DOT_PORT: UInt = 0x355u

const val DNS_MAX_IP4_REVERSE_NAME_LENGTH: UInt = 0x1fu

const val DNS_MAX_IP6_REVERSE_NAME_LENGTH: UInt = 0x4bu

const val DNS_MAX_REVERSE_NAME_LENGTH: UInt = 0x4bu

const val DNS_MAX_IP4_REVERSE_NAME_BUFFER_LENGTH: UInt = 0x1fu

const val DNS_MAX_IP6_REVERSE_NAME_BUFFER_LENGTH: UInt = 0x4bu

const val DNS_MAX_REVERSE_NAME_BUFFER_LENGTH: UInt = 0x4bu

const val DNS_MAX_TEXT_STRING_LENGTH: UInt = 0xffu

const val DNS_COMPRESSED_QUESTION_NAME: UInt = 0xc00cu

const val DNS_OPCODE_QUERY: UInt = 0x0u

const val DNS_OPCODE_IQUERY: UInt = 0x1u

const val DNS_OPCODE_SERVER_STATUS: UInt = 0x2u

const val DNS_OPCODE_UNKNOWN: UInt = 0x3u

const val DNS_OPCODE_NOTIFY: UInt = 0x4u

const val DNS_OPCODE_UPDATE: UInt = 0x5u

const val DNS_RCODE_NOERROR: UInt = 0x0u

const val DNS_RCODE_FORMERR: UInt = 0x1u

const val DNS_RCODE_SERVFAIL: UInt = 0x2u

const val DNS_RCODE_NXDOMAIN: UInt = 0x3u

const val DNS_RCODE_NOTIMPL: UInt = 0x4u

const val DNS_RCODE_REFUSED: UInt = 0x5u

const val DNS_RCODE_YXDOMAIN: UInt = 0x6u

const val DNS_RCODE_YXRRSET: UInt = 0x7u

const val DNS_RCODE_NXRRSET: UInt = 0x8u

const val DNS_RCODE_NOTAUTH: UInt = 0x9u

const val DNS_RCODE_NOTZONE: UInt = 0xau

const val DNS_RCODE_MAX: UInt = 0xfu

const val DNS_RCODE_BADVERS: UInt = 0x10u

const val DNS_RCODE_BADSIG: UInt = 0x10u

const val DNS_RCODE_BADKEY: UInt = 0x11u

const val DNS_RCODE_BADTIME: UInt = 0x12u

const val DNS_RCODE_NO_ERROR: UInt = 0x0u

const val DNS_RCODE_FORMAT_ERROR: UInt = 0x1u

const val DNS_RCODE_SERVER_FAILURE: UInt = 0x2u

const val DNS_RCODE_NAME_ERROR: UInt = 0x3u

const val DNS_RCODE_NOT_IMPLEMENTED: UInt = 0x4u

const val DNS_CLASS_INTERNET: UInt = 0x1u

const val DNS_CLASS_CSNET: UInt = 0x2u

const val DNS_CLASS_CHAOS: UInt = 0x3u

const val DNS_CLASS_HESIOD: UInt = 0x4u

const val DNS_CLASS_NONE: UInt = 0xfeu

const val DNS_CLASS_ALL: UInt = 0xffu

const val DNS_CLASS_ANY: UInt = 0xffu

const val DNS_CLASS_UNICAST_RESPONSE: UInt = 0x8000u

const val DNS_RCLASS_INTERNET: UInt = 0x100u

const val DNS_RCLASS_CSNET: UInt = 0x200u

const val DNS_RCLASS_CHAOS: UInt = 0x300u

const val DNS_RCLASS_HESIOD: UInt = 0x400u

const val DNS_RCLASS_NONE: UInt = 0xfe00u

const val DNS_RCLASS_ALL: UInt = 0xff00u

const val DNS_RCLASS_ANY: UInt = 0xff00u

const val DNS_RCLASS_UNICAST_RESPONSE: UInt = 0x80u

const val DNS_RCLASS_MDNS_CACHE_FLUSH: UInt = 0x80u

const val DNS_WINS_FLAG_SCOPE: UInt = 0x80000000u

const val DNS_WINS_FLAG_LOCAL: UInt = 0x10000u

const val DNS_CONFIG_FLAG_ALLOC: UInt = 0x1u

const val DNS_APP_SETTINGS_VERSION1: UInt = 0x1u

const val DNS_APP_SETTINGS_EXCLUSIVE_SERVERS: UInt = 0x1u

const val DNS_PROTOCOL_UNSPECIFIED: UInt = 0x0u

const val DNS_PROTOCOL_UDP: UInt = 0x1u

const val DNS_PROTOCOL_TCP: UInt = 0x2u

const val DNS_PROTOCOL_DOH: UInt = 0x3u

const val DNS_PROTOCOL_DOT: UInt = 0x4u

const val DNS_PROTOCOL_NO_WIRE: UInt = 0x5u

const val DNS_UPDATE_SECURITY_USE_DEFAULT: UInt = 0x0u

const val DNS_UPDATE_SECURITY_OFF: UInt = 0x10u

const val DNS_UPDATE_SECURITY_ON: UInt = 0x20u

const val DNS_UPDATE_SECURITY_ONLY: UInt = 0x100u

const val DNS_UPDATE_CACHE_SECURITY_CONTEXT: UInt = 0x200u

const val DNS_UPDATE_TEST_USE_LOCAL_SYS_ACCT: UInt = 0x400u

const val DNS_UPDATE_FORCE_SECURITY_NEGO: UInt = 0x800u

const val DNS_UPDATE_TRY_ALL_MASTER_SERVERS: UInt = 0x1000u

const val DNS_UPDATE_SKIP_NO_UPDATE_ADAPTERS: UInt = 0x2000u

const val DNS_UPDATE_REMOTE_SERVER: UInt = 0x4000u

const val DNS_UPDATE_RESERVED: UInt = 0xffff0000u

const val DNS_VALSVR_ERROR_INVALID_ADDR: UInt = 0x1u

const val DNS_VALSVR_ERROR_INVALID_NAME: UInt = 0x2u

const val DNS_VALSVR_ERROR_UNREACHABLE: UInt = 0x3u

const val DNS_VALSVR_ERROR_NO_RESPONSE: UInt = 0x4u

const val DNS_VALSVR_ERROR_NO_AUTH: UInt = 0x5u

const val DNS_VALSVR_ERROR_REFUSED: UInt = 0x6u

const val DNS_VALSVR_ERROR_NO_TCP: UInt = 0x10u

const val DNS_VALSVR_ERROR_UNKNOWN: UInt = 0xffu

const val DNS_CONNECTION_NAME_MAX_LENGTH: UInt = 0x40u

const val DNS_CONNECTION_PROXY_INFO_CURRENT_VERSION: UInt = 0x1u

const val DNS_CONNECTION_PROXY_INFO_SERVER_MAX_LENGTH: UInt = 0x100u

const val DNS_CONNECTION_PROXY_INFO_FRIENDLY_NAME_MAX_LENGTH: UInt = 0x40u

const val DNS_CONNECTION_PROXY_INFO_USERNAME_MAX_LENGTH: UInt = 0x80u

const val DNS_CONNECTION_PROXY_INFO_PASSWORD_MAX_LENGTH: UInt = 0x80u

const val DNS_CONNECTION_PROXY_INFO_EXCEPTION_MAX_LENGTH: UInt = 0x400u

const val DNS_CONNECTION_PROXY_INFO_EXTRA_INFO_MAX_LENGTH: UInt = 0x400u

const val DNS_CONNECTION_PROXY_INFO_FLAG_DISABLED: UInt = 0x1u

const val DNS_CONNECTION_PROXY_INFO_FLAG_BYPASSLOCAL: UInt = 0x2u

const val DNS_CONNECTION_POLICY_ENTRY_ONDEMAND: UInt = 0x1u

fun DnsQueryConfig(Config: Int, Flag: UInt, pwsAdapterName: CPointer<*>?, pReserved: CPointer<*>?, pBuffer: CPointer<*>?, pBufLen: CPointer<*>?): Int = proc(procs, 0, "DNSAPI.dll", "DnsQueryConfig").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long) -> Int>>()!!(Config, Flag.toInt(), address(pwsAdapterName), address(pReserved), address(pBuffer), address(pBufLen))

fun DnsQueryConfig(Config: Int, Flag: UInt, pwsAdapterName: CValuesRef<*>?, pReserved: CValuesRef<*>?, pBuffer: CValuesRef<*>?, pBufLen: CValuesRef<*>?): Int = memScoped { DnsQueryConfig(Config, Flag, pwsAdapterName?.getPointer(this), pReserved?.getPointer(this), pBuffer?.getPointer(this), pBufLen?.getPointer(this)) }

fun DnsRecordCopyEx(pRecord: CPointer<*>?, CharSetIn: Int, CharSetOut: Int): COpaquePointer? = proc(procs, 1, "DNSAPI.dll", "DnsRecordCopyEx").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(pRecord), CharSetIn, CharSetOut).toCPointer<COpaque>()

fun DnsRecordCopyEx(pRecord: CValuesRef<*>?, CharSetIn: Int, CharSetOut: Int): COpaquePointer? = memScoped { DnsRecordCopyEx(pRecord?.getPointer(this), CharSetIn, CharSetOut) }

fun DnsRecordSetCopyEx(pRecordSet: CPointer<*>?, CharSetIn: Int, CharSetOut: Int): COpaquePointer? = proc(procs, 2, "DNSAPI.dll", "DnsRecordSetCopyEx").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(pRecordSet), CharSetIn, CharSetOut).toCPointer<COpaque>()

fun DnsRecordSetCopyEx(pRecordSet: CValuesRef<*>?, CharSetIn: Int, CharSetOut: Int): COpaquePointer? = memScoped { DnsRecordSetCopyEx(pRecordSet?.getPointer(this), CharSetIn, CharSetOut) }

fun DnsRecordCompare(pRecord1: CPointer<*>?, pRecord2: CPointer<*>?): Int = proc(procs, 3, "DNSAPI.dll", "DnsRecordCompare").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRecord1), address(pRecord2))

fun DnsRecordCompare(pRecord1: CValuesRef<*>?, pRecord2: CValuesRef<*>?): Int = memScoped { DnsRecordCompare(pRecord1?.getPointer(this), pRecord2?.getPointer(this)) }

fun DnsRecordSetCompare(pRR1: CPointer<*>?, pRR2: CPointer<*>?, ppDiff1: CPointer<*>?, ppDiff2: CPointer<*>?): Int = proc(procs, 4, "DNSAPI.dll", "DnsRecordSetCompare").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pRR1), address(pRR2), address(ppDiff1), address(ppDiff2))

fun DnsRecordSetCompare(pRR1: CValuesRef<*>?, pRR2: CValuesRef<*>?, ppDiff1: CValuesRef<*>?, ppDiff2: CValuesRef<*>?): Int = memScoped { DnsRecordSetCompare(pRR1?.getPointer(this), pRR2?.getPointer(this), ppDiff1?.getPointer(this), ppDiff2?.getPointer(this)) }

fun DnsRecordSetDetach(pRecordList: CPointer<*>?): COpaquePointer? = proc(procs, 5, "DNSAPI.dll", "DnsRecordSetDetach").toCPointer<CFunction<(Long) -> Long>>()!!(address(pRecordList)).toCPointer<COpaque>()

fun DnsRecordSetDetach(pRecordList: CValuesRef<*>?): COpaquePointer? = memScoped { DnsRecordSetDetach(pRecordList?.getPointer(this)) }

fun DnsFree(pData: CPointer<*>?, FreeType: Int): Unit = proc(procs, 6, "DNSAPI.dll", "DnsFree").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pData), FreeType)

fun DnsFree(pData: CValuesRef<*>?, FreeType: Int): Unit = memScoped { DnsFree(pData?.getPointer(this), FreeType) }

fun DnsIsFlatRecord(pRecord: CPointer<*>?, ullFlags: ULong, pfFlat: CPointer<*>?): Int = proc(procs, 7, "DNSAPI.dll", "DnsIsFlatRecord").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pRecord), ullFlags.toLong(), address(pfFlat))

fun DnsIsFlatRecord(pRecord: CValuesRef<*>?, ullFlags: ULong, pfFlat: CValuesRef<*>?): Int = memScoped { DnsIsFlatRecord(pRecord?.getPointer(this), ullFlags, pfFlat?.getPointer(this)) }

fun DnsQuery_A(pszName: CPointer<*>?, wType: UShort, Options: UInt, pExtra: CPointer<*>?, ppQueryResults: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 8, "DNSAPI.dll", "DnsQuery_A").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pszName), wType.toInt(), Options.toInt(), address(pExtra), address(ppQueryResults), address(pReserved)).toUInt()

fun DnsQuery_A(pszName: CValuesRef<*>?, wType: UShort, Options: UInt, pExtra: CValuesRef<*>?, ppQueryResults: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { DnsQuery_A(pszName?.getPointer(this), wType, Options, pExtra?.getPointer(this), ppQueryResults?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsQuery_UTF8(pszName: CPointer<*>?, wType: UShort, Options: UInt, pExtra: CPointer<*>?, ppQueryResults: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 9, "DNSAPI.dll", "DnsQuery_UTF8").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pszName), wType.toInt(), Options.toInt(), address(pExtra), address(ppQueryResults), address(pReserved)).toUInt()

fun DnsQuery_UTF8(pszName: CValuesRef<*>?, wType: UShort, Options: UInt, pExtra: CValuesRef<*>?, ppQueryResults: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { DnsQuery_UTF8(pszName?.getPointer(this), wType, Options, pExtra?.getPointer(this), ppQueryResults?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsQuery_W(pszName: CPointer<*>?, wType: UShort, Options: UInt, pExtra: CPointer<*>?, ppQueryResults: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 10, "DNSAPI.dll", "DnsQuery_W").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pszName), wType.toInt(), Options.toInt(), address(pExtra), address(ppQueryResults), address(pReserved)).toUInt()

fun DnsQuery_W(pszName: CValuesRef<*>?, wType: UShort, Options: UInt, pExtra: CValuesRef<*>?, ppQueryResults: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { DnsQuery_W(pszName?.getPointer(this), wType, Options, pExtra?.getPointer(this), ppQueryResults?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsFreeCustomServers(pcServers: CPointer<*>?, ppServers: CPointer<*>?): Unit = proc(procs, 11, "DNSAPI.dll", "DnsFreeCustomServers").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pcServers), address(ppServers))

fun DnsFreeCustomServers(pcServers: CValuesRef<*>?, ppServers: CValuesRef<*>?): Unit = memScoped { DnsFreeCustomServers(pcServers?.getPointer(this), ppServers?.getPointer(this)) }

fun DnsGetApplicationSettings(pcServers: CPointer<*>?, ppDefaultServers: CPointer<*>?, pSettings: CPointer<*>?): UInt = proc(procs, 12, "DNSAPI.dll", "DnsGetApplicationSettings").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcServers), address(ppDefaultServers), address(pSettings)).toUInt()

fun DnsGetApplicationSettings(pcServers: CValuesRef<*>?, ppDefaultServers: CValuesRef<*>?, pSettings: CValuesRef<*>?): UInt = memScoped { DnsGetApplicationSettings(pcServers?.getPointer(this), ppDefaultServers?.getPointer(this), pSettings?.getPointer(this)) }

fun DnsSetApplicationSettings(cServers: UInt, pServers: CPointer<*>?, pSettings: CPointer<*>?): UInt = proc(procs, 13, "DNSAPI.dll", "DnsSetApplicationSettings").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cServers.toInt(), address(pServers), address(pSettings)).toUInt()

fun DnsSetApplicationSettings(cServers: UInt, pServers: CValuesRef<*>?, pSettings: CValuesRef<*>?): UInt = memScoped { DnsSetApplicationSettings(cServers, pServers?.getPointer(this), pSettings?.getPointer(this)) }

fun DnsQueryEx(pQueryRequest: CPointer<*>?, pQueryResults: CPointer<*>?, pCancelHandle: CPointer<*>?): Int = proc(procs, 14, "DNSAPI.dll", "DnsQueryEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pQueryRequest), address(pQueryResults), address(pCancelHandle))

fun DnsQueryEx(pQueryRequest: CValuesRef<*>?, pQueryResults: CValuesRef<*>?, pCancelHandle: CValuesRef<*>?): Int = memScoped { DnsQueryEx(pQueryRequest?.getPointer(this), pQueryResults?.getPointer(this), pCancelHandle?.getPointer(this)) }

fun DnsCancelQuery(pCancelHandle: CPointer<*>?): Int = proc(procs, 15, "DNSAPI.dll", "DnsCancelQuery").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCancelHandle))

fun DnsCancelQuery(pCancelHandle: CValuesRef<*>?): Int = memScoped { DnsCancelQuery(pCancelHandle?.getPointer(this)) }

fun DnsQueryRawResultFree(queryResults: CPointer<*>?): Unit = proc(procs, 16, "DNSAPI.dll", "DnsQueryRawResultFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(queryResults))

fun DnsQueryRawResultFree(queryResults: CValuesRef<*>?): Unit = memScoped { DnsQueryRawResultFree(queryResults?.getPointer(this)) }

fun DnsQueryRaw(queryRequest: CPointer<*>?, cancelHandle: CPointer<*>?): Int = proc(procs, 17, "DNSAPI.dll", "DnsQueryRaw").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(queryRequest), address(cancelHandle))

fun DnsQueryRaw(queryRequest: CValuesRef<*>?, cancelHandle: CValuesRef<*>?): Int = memScoped { DnsQueryRaw(queryRequest?.getPointer(this), cancelHandle?.getPointer(this)) }

fun DnsCancelQueryRaw(cancelHandle: CPointer<*>?): Int = proc(procs, 18, "DNSAPI.dll", "DnsCancelQueryRaw").toCPointer<CFunction<(Long) -> Int>>()!!(address(cancelHandle))

fun DnsCancelQueryRaw(cancelHandle: CValuesRef<*>?): Int = memScoped { DnsCancelQueryRaw(cancelHandle?.getPointer(this)) }

fun DnsAcquireContextHandle_W(CredentialFlags: UInt, Credentials: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 19, "DNSAPI.dll", "DnsAcquireContextHandle_W").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(CredentialFlags.toInt(), address(Credentials), address(pContext))

fun DnsAcquireContextHandle_W(CredentialFlags: UInt, Credentials: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { DnsAcquireContextHandle_W(CredentialFlags, Credentials?.getPointer(this), pContext?.getPointer(this)) }

fun DnsAcquireContextHandle_A(CredentialFlags: UInt, Credentials: CPointer<*>?, pContext: CPointer<*>?): Int = proc(procs, 20, "DNSAPI.dll", "DnsAcquireContextHandle_A").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(CredentialFlags.toInt(), address(Credentials), address(pContext))

fun DnsAcquireContextHandle_A(CredentialFlags: UInt, Credentials: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { DnsAcquireContextHandle_A(CredentialFlags, Credentials?.getPointer(this), pContext?.getPointer(this)) }

fun DnsReleaseContextHandle(hContext: CPointer<*>?): Unit = proc(procs, 21, "DNSAPI.dll", "DnsReleaseContextHandle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hContext))

fun DnsReleaseContextHandle(hContext: CValuesRef<*>?): Unit = memScoped { DnsReleaseContextHandle(hContext?.getPointer(this)) }

fun DnsModifyRecordsInSet_W(pAddRecords: CPointer<*>?, pDeleteRecords: CPointer<*>?, Options: UInt, hCredentials: CPointer<*>?, pExtraList: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 22, "DNSAPI.dll", "DnsModifyRecordsInSet_W").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pAddRecords), address(pDeleteRecords), Options.toInt(), address(hCredentials), address(pExtraList), address(pReserved))

fun DnsModifyRecordsInSet_W(pAddRecords: CValuesRef<*>?, pDeleteRecords: CValuesRef<*>?, Options: UInt, hCredentials: CValuesRef<*>?, pExtraList: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { DnsModifyRecordsInSet_W(pAddRecords?.getPointer(this), pDeleteRecords?.getPointer(this), Options, hCredentials?.getPointer(this), pExtraList?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsModifyRecordsInSet_A(pAddRecords: CPointer<*>?, pDeleteRecords: CPointer<*>?, Options: UInt, hCredentials: CPointer<*>?, pExtraList: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 23, "DNSAPI.dll", "DnsModifyRecordsInSet_A").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pAddRecords), address(pDeleteRecords), Options.toInt(), address(hCredentials), address(pExtraList), address(pReserved))

fun DnsModifyRecordsInSet_A(pAddRecords: CValuesRef<*>?, pDeleteRecords: CValuesRef<*>?, Options: UInt, hCredentials: CValuesRef<*>?, pExtraList: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { DnsModifyRecordsInSet_A(pAddRecords?.getPointer(this), pDeleteRecords?.getPointer(this), Options, hCredentials?.getPointer(this), pExtraList?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsModifyRecordsInSet_UTF8(pAddRecords: CPointer<*>?, pDeleteRecords: CPointer<*>?, Options: UInt, hCredentials: CPointer<*>?, pExtraList: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 24, "DNSAPI.dll", "DnsModifyRecordsInSet_UTF8").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pAddRecords), address(pDeleteRecords), Options.toInt(), address(hCredentials), address(pExtraList), address(pReserved))

fun DnsModifyRecordsInSet_UTF8(pAddRecords: CValuesRef<*>?, pDeleteRecords: CValuesRef<*>?, Options: UInt, hCredentials: CValuesRef<*>?, pExtraList: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { DnsModifyRecordsInSet_UTF8(pAddRecords?.getPointer(this), pDeleteRecords?.getPointer(this), Options, hCredentials?.getPointer(this), pExtraList?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsReplaceRecordSetW(pReplaceSet: CPointer<*>?, Options: UInt, hContext: CPointer<*>?, pExtraInfo: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 25, "DNSAPI.dll", "DnsReplaceRecordSetW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pReplaceSet), Options.toInt(), address(hContext), address(pExtraInfo), address(pReserved))

fun DnsReplaceRecordSetW(pReplaceSet: CValuesRef<*>?, Options: UInt, hContext: CValuesRef<*>?, pExtraInfo: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { DnsReplaceRecordSetW(pReplaceSet?.getPointer(this), Options, hContext?.getPointer(this), pExtraInfo?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsReplaceRecordSetA(pReplaceSet: CPointer<*>?, Options: UInt, hContext: CPointer<*>?, pExtraInfo: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 26, "DNSAPI.dll", "DnsReplaceRecordSetA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pReplaceSet), Options.toInt(), address(hContext), address(pExtraInfo), address(pReserved))

fun DnsReplaceRecordSetA(pReplaceSet: CValuesRef<*>?, Options: UInt, hContext: CValuesRef<*>?, pExtraInfo: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { DnsReplaceRecordSetA(pReplaceSet?.getPointer(this), Options, hContext?.getPointer(this), pExtraInfo?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsReplaceRecordSetUTF8(pReplaceSet: CPointer<*>?, Options: UInt, hContext: CPointer<*>?, pExtraInfo: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 27, "DNSAPI.dll", "DnsReplaceRecordSetUTF8").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pReplaceSet), Options.toInt(), address(hContext), address(pExtraInfo), address(pReserved))

fun DnsReplaceRecordSetUTF8(pReplaceSet: CValuesRef<*>?, Options: UInt, hContext: CValuesRef<*>?, pExtraInfo: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { DnsReplaceRecordSetUTF8(pReplaceSet?.getPointer(this), Options, hContext?.getPointer(this), pExtraInfo?.getPointer(this), pReserved?.getPointer(this)) }

fun DnsValidateName_W(pszName: CPointer<*>?, Format: Int): Int = proc(procs, 28, "DNSAPI.dll", "DnsValidateName_W").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszName), Format)

fun DnsValidateName_W(pszName: CValuesRef<*>?, Format: Int): Int = memScoped { DnsValidateName_W(pszName?.getPointer(this), Format) }

fun DnsValidateName_A(pszName: CPointer<*>?, Format: Int): Int = proc(procs, 29, "DNSAPI.dll", "DnsValidateName_A").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszName), Format)

fun DnsValidateName_A(pszName: CValuesRef<*>?, Format: Int): Int = memScoped { DnsValidateName_A(pszName?.getPointer(this), Format) }

fun DnsValidateName_UTF8(pszName: CPointer<*>?, Format: Int): Int = proc(procs, 30, "DNSAPI.dll", "DnsValidateName_UTF8").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszName), Format)

fun DnsValidateName_UTF8(pszName: CValuesRef<*>?, Format: Int): Int = memScoped { DnsValidateName_UTF8(pszName?.getPointer(this), Format) }

fun DnsNameCompare_A(pName1: CPointer<*>?, pName2: CPointer<*>?): Int = proc(procs, 31, "DNSAPI.dll", "DnsNameCompare_A").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pName1), address(pName2))

fun DnsNameCompare_A(pName1: CValuesRef<*>?, pName2: CValuesRef<*>?): Int = memScoped { DnsNameCompare_A(pName1?.getPointer(this), pName2?.getPointer(this)) }

fun DnsNameCompare_W(pName1: CPointer<*>?, pName2: CPointer<*>?): Int = proc(procs, 32, "DNSAPI.dll", "DnsNameCompare_W").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pName1), address(pName2))

fun DnsNameCompare_W(pName1: CValuesRef<*>?, pName2: CValuesRef<*>?): Int = memScoped { DnsNameCompare_W(pName1?.getPointer(this), pName2?.getPointer(this)) }

fun DnsWriteQuestionToBuffer_W(pDnsBuffer: CPointer<*>?, pdwBufferSize: CPointer<*>?, pszName: CPointer<*>?, wType: UShort, Xid: UShort, fRecursionDesired: Int): Int = proc(procs, 33, "DNSAPI.dll", "DnsWriteQuestionToBuffer_W").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(pDnsBuffer), address(pdwBufferSize), address(pszName), wType.toInt(), Xid.toInt(), fRecursionDesired)

fun DnsWriteQuestionToBuffer_W(pDnsBuffer: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pszName: CValuesRef<*>?, wType: UShort, Xid: UShort, fRecursionDesired: Int): Int = memScoped { DnsWriteQuestionToBuffer_W(pDnsBuffer?.getPointer(this), pdwBufferSize?.getPointer(this), pszName?.getPointer(this), wType, Xid, fRecursionDesired) }

fun DnsWriteQuestionToBuffer_UTF8(pDnsBuffer: CPointer<*>?, pdwBufferSize: CPointer<*>?, pszName: CPointer<*>?, wType: UShort, Xid: UShort, fRecursionDesired: Int): Int = proc(procs, 34, "DNSAPI.dll", "DnsWriteQuestionToBuffer_UTF8").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(pDnsBuffer), address(pdwBufferSize), address(pszName), wType.toInt(), Xid.toInt(), fRecursionDesired)

fun DnsWriteQuestionToBuffer_UTF8(pDnsBuffer: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pszName: CValuesRef<*>?, wType: UShort, Xid: UShort, fRecursionDesired: Int): Int = memScoped { DnsWriteQuestionToBuffer_UTF8(pDnsBuffer?.getPointer(this), pdwBufferSize?.getPointer(this), pszName?.getPointer(this), wType, Xid, fRecursionDesired) }

fun DnsExtractRecordsFromMessage_W(pDnsBuffer: CPointer<*>?, wMessageLength: UShort, ppRecord: CPointer<*>?): Int = proc(procs, 35, "DNSAPI.dll", "DnsExtractRecordsFromMessage_W").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pDnsBuffer), wMessageLength.toInt(), address(ppRecord))

fun DnsExtractRecordsFromMessage_W(pDnsBuffer: CValuesRef<*>?, wMessageLength: UShort, ppRecord: CValuesRef<*>?): Int = memScoped { DnsExtractRecordsFromMessage_W(pDnsBuffer?.getPointer(this), wMessageLength, ppRecord?.getPointer(this)) }

fun DnsExtractRecordsFromMessage_UTF8(pDnsBuffer: CPointer<*>?, wMessageLength: UShort, ppRecord: CPointer<*>?): Int = proc(procs, 36, "DNSAPI.dll", "DnsExtractRecordsFromMessage_UTF8").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pDnsBuffer), wMessageLength.toInt(), address(ppRecord))

fun DnsExtractRecordsFromMessage_UTF8(pDnsBuffer: CValuesRef<*>?, wMessageLength: UShort, ppRecord: CValuesRef<*>?): Int = memScoped { DnsExtractRecordsFromMessage_UTF8(pDnsBuffer?.getPointer(this), wMessageLength, ppRecord?.getPointer(this)) }

fun DnsGetProxyInformation(hostName: CPointer<*>?, proxyInformation: CPointer<*>?, defaultProxyInformation: CPointer<*>?, completionRoutine: CPointer<*>?, completionContext: CPointer<*>?): UInt = proc(procs, 37, "DNSAPI.dll", "DnsGetProxyInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hostName), address(proxyInformation), address(defaultProxyInformation), address(completionRoutine), address(completionContext)).toUInt()

fun DnsGetProxyInformation(hostName: CValuesRef<*>?, proxyInformation: CValuesRef<*>?, defaultProxyInformation: CValuesRef<*>?, completionRoutine: CValuesRef<*>?, completionContext: CValuesRef<*>?): UInt = memScoped { DnsGetProxyInformation(hostName?.getPointer(this), proxyInformation?.getPointer(this), defaultProxyInformation?.getPointer(this), completionRoutine?.getPointer(this), completionContext?.getPointer(this)) }

fun DnsFreeProxyName(proxyName: CPointer<*>?): Unit = proc(procs, 38, "DNSAPI.dll", "DnsFreeProxyName").toCPointer<CFunction<(Long) -> Unit>>()!!(address(proxyName))

fun DnsFreeProxyName(proxyName: CValuesRef<*>?): Unit = memScoped { DnsFreeProxyName(proxyName?.getPointer(this)) }

fun DnsConnectionGetProxyInfoForHostUrl(pwszHostUrl: CPointer<*>?, pSelectionContext: CPointer<*>?, dwSelectionContextLength: UInt, dwExplicitInterfaceIndex: UInt, pProxyInfoEx: CPointer<*>?): UInt = proc(procs, 39, "DNSAPI.dll", "DnsConnectionGetProxyInfoForHostUrl").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pwszHostUrl), address(pSelectionContext), dwSelectionContextLength.toInt(), dwExplicitInterfaceIndex.toInt(), address(pProxyInfoEx)).toUInt()

fun DnsConnectionGetProxyInfoForHostUrl(pwszHostUrl: CValuesRef<*>?, pSelectionContext: CValuesRef<*>?, dwSelectionContextLength: UInt, dwExplicitInterfaceIndex: UInt, pProxyInfoEx: CValuesRef<*>?): UInt = memScoped { DnsConnectionGetProxyInfoForHostUrl(pwszHostUrl?.getPointer(this), pSelectionContext?.getPointer(this), dwSelectionContextLength, dwExplicitInterfaceIndex, pProxyInfoEx?.getPointer(this)) }

fun DnsConnectionGetProxyInfoForHostUrlEx(pwszHostUrl: CPointer<*>?, pSelectionContext: CPointer<*>?, dwSelectionContextLength: UInt, dwExplicitInterfaceIndex: UInt, pwszConnectionName: CPointer<*>?, pProxyInfoEx: CPointer<*>?): UInt = proc(procs, 40, "DNSAPI.dll", "DnsConnectionGetProxyInfoForHostUrlEx").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pwszHostUrl), address(pSelectionContext), dwSelectionContextLength.toInt(), dwExplicitInterfaceIndex.toInt(), address(pwszConnectionName), address(pProxyInfoEx)).toUInt()

fun DnsConnectionGetProxyInfoForHostUrlEx(pwszHostUrl: CValuesRef<*>?, pSelectionContext: CValuesRef<*>?, dwSelectionContextLength: UInt, dwExplicitInterfaceIndex: UInt, pwszConnectionName: CValuesRef<*>?, pProxyInfoEx: CValuesRef<*>?): UInt = memScoped { DnsConnectionGetProxyInfoForHostUrlEx(pwszHostUrl?.getPointer(this), pSelectionContext?.getPointer(this), dwSelectionContextLength, dwExplicitInterfaceIndex, pwszConnectionName?.getPointer(this), pProxyInfoEx?.getPointer(this)) }

fun DnsConnectionFreeProxyInfoEx(pProxyInfoEx: CPointer<*>?): Unit = proc(procs, 41, "DNSAPI.dll", "DnsConnectionFreeProxyInfoEx").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pProxyInfoEx))

fun DnsConnectionFreeProxyInfoEx(pProxyInfoEx: CValuesRef<*>?): Unit = memScoped { DnsConnectionFreeProxyInfoEx(pProxyInfoEx?.getPointer(this)) }

fun DnsConnectionGetProxyInfo(pwszConnectionName: CPointer<*>?, Type: Int, pProxyInfo: CPointer<*>?): UInt = proc(procs, 42, "DNSAPI.dll", "DnsConnectionGetProxyInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pwszConnectionName), Type, address(pProxyInfo)).toUInt()

fun DnsConnectionGetProxyInfo(pwszConnectionName: CValuesRef<*>?, Type: Int, pProxyInfo: CValuesRef<*>?): UInt = memScoped { DnsConnectionGetProxyInfo(pwszConnectionName?.getPointer(this), Type, pProxyInfo?.getPointer(this)) }

fun DnsConnectionFreeProxyInfo(pProxyInfo: CPointer<*>?): Unit = proc(procs, 43, "DNSAPI.dll", "DnsConnectionFreeProxyInfo").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pProxyInfo))

fun DnsConnectionFreeProxyInfo(pProxyInfo: CValuesRef<*>?): Unit = memScoped { DnsConnectionFreeProxyInfo(pProxyInfo?.getPointer(this)) }

fun DnsConnectionSetProxyInfo(pwszConnectionName: CPointer<*>?, Type: Int, pProxyInfo: CPointer<*>?): UInt = proc(procs, 44, "DNSAPI.dll", "DnsConnectionSetProxyInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pwszConnectionName), Type, address(pProxyInfo)).toUInt()

fun DnsConnectionSetProxyInfo(pwszConnectionName: CValuesRef<*>?, Type: Int, pProxyInfo: CValuesRef<*>?): UInt = memScoped { DnsConnectionSetProxyInfo(pwszConnectionName?.getPointer(this), Type, pProxyInfo?.getPointer(this)) }

fun DnsConnectionDeleteProxyInfo(pwszConnectionName: CPointer<*>?, Type: Int): UInt = proc(procs, 45, "DNSAPI.dll", "DnsConnectionDeleteProxyInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pwszConnectionName), Type).toUInt()

fun DnsConnectionDeleteProxyInfo(pwszConnectionName: CValuesRef<*>?, Type: Int): UInt = memScoped { DnsConnectionDeleteProxyInfo(pwszConnectionName?.getPointer(this), Type) }

fun DnsConnectionGetProxyList(pwszConnectionName: CPointer<*>?, pProxyList: CPointer<*>?): UInt = proc(procs, 46, "DNSAPI.dll", "DnsConnectionGetProxyList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwszConnectionName), address(pProxyList)).toUInt()

fun DnsConnectionGetProxyList(pwszConnectionName: CValuesRef<*>?, pProxyList: CValuesRef<*>?): UInt = memScoped { DnsConnectionGetProxyList(pwszConnectionName?.getPointer(this), pProxyList?.getPointer(this)) }

fun DnsConnectionFreeProxyList(pProxyList: CPointer<*>?): Unit = proc(procs, 47, "DNSAPI.dll", "DnsConnectionFreeProxyList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pProxyList))

fun DnsConnectionFreeProxyList(pProxyList: CValuesRef<*>?): Unit = memScoped { DnsConnectionFreeProxyList(pProxyList?.getPointer(this)) }

fun DnsConnectionGetNameList(pNameList: CPointer<*>?): UInt = proc(procs, 48, "DNSAPI.dll", "DnsConnectionGetNameList").toCPointer<CFunction<(Long) -> Int>>()!!(address(pNameList)).toUInt()

fun DnsConnectionGetNameList(pNameList: CValuesRef<*>?): UInt = memScoped { DnsConnectionGetNameList(pNameList?.getPointer(this)) }

fun DnsConnectionFreeNameList(pNameList: CPointer<*>?): Unit = proc(procs, 49, "DNSAPI.dll", "DnsConnectionFreeNameList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pNameList))

fun DnsConnectionFreeNameList(pNameList: CValuesRef<*>?): Unit = memScoped { DnsConnectionFreeNameList(pNameList?.getPointer(this)) }

fun DnsConnectionUpdateIfIndexTable(pConnectionIfIndexEntries: CPointer<*>?): UInt = proc(procs, 50, "DNSAPI.dll", "DnsConnectionUpdateIfIndexTable").toCPointer<CFunction<(Long) -> Int>>()!!(address(pConnectionIfIndexEntries)).toUInt()

fun DnsConnectionUpdateIfIndexTable(pConnectionIfIndexEntries: CValuesRef<*>?): UInt = memScoped { DnsConnectionUpdateIfIndexTable(pConnectionIfIndexEntries?.getPointer(this)) }

fun DnsConnectionSetPolicyEntries(PolicyEntryTag: Int, pPolicyEntryList: CPointer<*>?): UInt = proc(procs, 51, "DNSAPI.dll", "DnsConnectionSetPolicyEntries").toCPointer<CFunction<(Int, Long) -> Int>>()!!(PolicyEntryTag, address(pPolicyEntryList)).toUInt()

fun DnsConnectionSetPolicyEntries(PolicyEntryTag: Int, pPolicyEntryList: CValuesRef<*>?): UInt = memScoped { DnsConnectionSetPolicyEntries(PolicyEntryTag, pPolicyEntryList?.getPointer(this)) }

fun DnsConnectionDeletePolicyEntries(PolicyEntryTag: Int): UInt = proc(procs, 52, "DNSAPI.dll", "DnsConnectionDeletePolicyEntries").toCPointer<CFunction<(Int) -> Int>>()!!(PolicyEntryTag).toUInt()

fun DnsServiceConstructInstance(pServiceName: CPointer<*>?, pHostName: CPointer<*>?, pIp4: CPointer<*>?, pIp6: CPointer<*>?, wPort: UShort, wPriority: UShort, wWeight: UShort, dwPropertiesCount: UInt, keys: CPointer<*>?, values: CPointer<*>?): COpaquePointer? = proc(procs, 53, "DNSAPI.dll", "DnsServiceConstructInstance").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Int, Long, Long) -> Long>>()!!(address(pServiceName), address(pHostName), address(pIp4), address(pIp6), wPort.toInt(), wPriority.toInt(), wWeight.toInt(), dwPropertiesCount.toInt(), address(keys), address(values)).toCPointer<COpaque>()

fun DnsServiceConstructInstance(pServiceName: CValuesRef<*>?, pHostName: CValuesRef<*>?, pIp4: CValuesRef<*>?, pIp6: CValuesRef<*>?, wPort: UShort, wPriority: UShort, wWeight: UShort, dwPropertiesCount: UInt, keys: CValuesRef<*>?, values: CValuesRef<*>?): COpaquePointer? = memScoped { DnsServiceConstructInstance(pServiceName?.getPointer(this), pHostName?.getPointer(this), pIp4?.getPointer(this), pIp6?.getPointer(this), wPort, wPriority, wWeight, dwPropertiesCount, keys?.getPointer(this), values?.getPointer(this)) }

fun DnsServiceCopyInstance(pOrig: CPointer<*>?): COpaquePointer? = proc(procs, 54, "DNSAPI.dll", "DnsServiceCopyInstance").toCPointer<CFunction<(Long) -> Long>>()!!(address(pOrig)).toCPointer<COpaque>()

fun DnsServiceCopyInstance(pOrig: CValuesRef<*>?): COpaquePointer? = memScoped { DnsServiceCopyInstance(pOrig?.getPointer(this)) }

fun DnsServiceFreeInstance(pInstance: CPointer<*>?): Unit = proc(procs, 55, "DNSAPI.dll", "DnsServiceFreeInstance").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pInstance))

fun DnsServiceFreeInstance(pInstance: CValuesRef<*>?): Unit = memScoped { DnsServiceFreeInstance(pInstance?.getPointer(this)) }

fun DnsServiceBrowse(pRequest: CPointer<*>?, pCancel: CPointer<*>?): Int = proc(procs, 56, "DNSAPI.dll", "DnsServiceBrowse").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRequest), address(pCancel))

fun DnsServiceBrowse(pRequest: CValuesRef<*>?, pCancel: CValuesRef<*>?): Int = memScoped { DnsServiceBrowse(pRequest?.getPointer(this), pCancel?.getPointer(this)) }

fun DnsServiceBrowseCancel(pCancelHandle: CPointer<*>?): Int = proc(procs, 57, "DNSAPI.dll", "DnsServiceBrowseCancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCancelHandle))

fun DnsServiceBrowseCancel(pCancelHandle: CValuesRef<*>?): Int = memScoped { DnsServiceBrowseCancel(pCancelHandle?.getPointer(this)) }

fun DnsServiceResolve(pRequest: CPointer<*>?, pCancel: CPointer<*>?): Int = proc(procs, 58, "DNSAPI.dll", "DnsServiceResolve").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRequest), address(pCancel))

fun DnsServiceResolve(pRequest: CValuesRef<*>?, pCancel: CValuesRef<*>?): Int = memScoped { DnsServiceResolve(pRequest?.getPointer(this), pCancel?.getPointer(this)) }

fun DnsServiceResolveCancel(pCancelHandle: CPointer<*>?): Int = proc(procs, 59, "DNSAPI.dll", "DnsServiceResolveCancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCancelHandle))

fun DnsServiceResolveCancel(pCancelHandle: CValuesRef<*>?): Int = memScoped { DnsServiceResolveCancel(pCancelHandle?.getPointer(this)) }

fun DnsServiceRegister(pRequest: CPointer<*>?, pCancel: CPointer<*>?): UInt = proc(procs, 60, "DNSAPI.dll", "DnsServiceRegister").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRequest), address(pCancel)).toUInt()

fun DnsServiceRegister(pRequest: CValuesRef<*>?, pCancel: CValuesRef<*>?): UInt = memScoped { DnsServiceRegister(pRequest?.getPointer(this), pCancel?.getPointer(this)) }

fun DnsServiceDeRegister(pRequest: CPointer<*>?, pCancel: CPointer<*>?): UInt = proc(procs, 61, "DNSAPI.dll", "DnsServiceDeRegister").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRequest), address(pCancel)).toUInt()

fun DnsServiceDeRegister(pRequest: CValuesRef<*>?, pCancel: CValuesRef<*>?): UInt = memScoped { DnsServiceDeRegister(pRequest?.getPointer(this), pCancel?.getPointer(this)) }

fun DnsServiceRegisterCancel(pCancelHandle: CPointer<*>?): UInt = proc(procs, 62, "DNSAPI.dll", "DnsServiceRegisterCancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCancelHandle)).toUInt()

fun DnsServiceRegisterCancel(pCancelHandle: CValuesRef<*>?): UInt = memScoped { DnsServiceRegisterCancel(pCancelHandle?.getPointer(this)) }

fun DnsStartMulticastQuery(pQueryRequest: CPointer<*>?, pHandle: CPointer<*>?): Int = proc(procs, 63, "DNSAPI.dll", "DnsStartMulticastQuery").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pQueryRequest), address(pHandle))

fun DnsStartMulticastQuery(pQueryRequest: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { DnsStartMulticastQuery(pQueryRequest?.getPointer(this), pHandle?.getPointer(this)) }

fun DnsStopMulticastQuery(pHandle: CPointer<*>?): Int = proc(procs, 64, "DNSAPI.dll", "DnsStopMulticastQuery").toCPointer<CFunction<(Long) -> Int>>()!!(address(pHandle))

fun DnsStopMulticastQuery(pHandle: CValuesRef<*>?): Int = memScoped { DnsStopMulticastQuery(pHandle?.getPointer(this)) }

class DNS_AAAA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Ip6Address: IP6_ADDRESS get() = memberAt(0L)
}

class DNS_ADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 1)

        val DnsAddrUserDword: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    val MaxSa: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val Data: _Data_e__Union get() = memberAt(32L)
}

class DNS_ADDR_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 1)

    var MaxCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AddrCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Tag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Family: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var WordReserved: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MatchFlag: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val AddrArray: CPointer<DNS_ADDR> get() = arrayMemberAt(32L)
}

class DNS_APPLICATION_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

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
}

class DNS_ATMA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(21, 1)

    var AddressType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class DNS_A_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var IpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias DNS_CHARSET = Int

const val DnsCharSetUnknown: Int = 0

const val DnsCharSetUnicode: Int = 1

const val DnsCharSetUtf8: Int = 2

const val DnsCharSetAnsi: Int = 3

typealias DNS_CONFIG_TYPE = Int

const val DnsConfigPrimaryDomainName_W: Int = 0

const val DnsConfigPrimaryDomainName_A: Int = 1

const val DnsConfigPrimaryDomainName_UTF8: Int = 2

const val DnsConfigAdapterDomainName_W: Int = 3

const val DnsConfigAdapterDomainName_A: Int = 4

const val DnsConfigAdapterDomainName_UTF8: Int = 5

const val DnsConfigDnsServerList: Int = 6

const val DnsConfigSearchList: Int = 7

const val DnsConfigAdapterInfo: Int = 8

const val DnsConfigPrimaryHostNameRegistrationEnabled: Int = 9

const val DnsConfigAdapterHostNameRegistrationEnabled: Int = 10

const val DnsConfigAddressRegistrationMaxCount: Int = 11

const val DnsConfigHostName_W: Int = 12

const val DnsConfigHostName_A: Int = 13

const val DnsConfigHostName_UTF8: Int = 14

const val DnsConfigFullHostName_W: Int = 15

const val DnsConfigFullHostName_A: Int = 16

const val DnsConfigFullHostName_UTF8: Int = 17

const val DnsConfigNameServer: Int = 18

class DNS_CONNECTION_IFINDEX_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszConnectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DNS_CONNECTION_IFINDEX_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pConnectionIfIndexEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DNS_CONNECTION_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(130, 2)

    val wszName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

class DNS_CONNECTION_NAME_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cNames: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DNS_CONNECTION_POLICY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pwszHost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszAppId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbAppSid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbAppSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var nConnections: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ppwszConnections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwPolicyEntryFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DNS_CONNECTION_POLICY_ENTRY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pPolicyEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias DNS_CONNECTION_POLICY_TAG = Int

const val TAG_DNS_CONNECTION_POLICY_TAG_DEFAULT: Int = 0

const val TAG_DNS_CONNECTION_POLICY_TAG_CONNECTION_MANAGER: Int = 1

const val TAG_DNS_CONNECTION_POLICY_TAG_WWWPT: Int = 2

class DNS_CONNECTION_PROXY_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Info: DNS_CONNECTION_PROXY_INFO get() = memberAt(8L)
}

class DNS_CONNECTION_PROXY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        class _DNS_CONNECTION_PROXY_INFO_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var pwszServer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var pwszUsername: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var pwszPassword: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var pwszException: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
            var pwszExtraInfo: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(32L).value
                set(value) {
                    memberAt<COpaquePointerVar>(32L).value = value
                }
            var Port: UShort
                get() = memberAt<UShortVar>(40L).value
                set(value) {
                    memberAt<UShortVar>(40L).value = value
                }
        }

        class _DNS_CONNECTION_PROXY_INFO_SCRIPT(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var pwszScript: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var pwszUsername: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var pwszPassword: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        val Config: _DNS_CONNECTION_PROXY_INFO_CONFIG get() = memberAt(0L)
        val Script: _DNS_CONNECTION_PROXY_INFO_SCRIPT get() = memberAt(0L)
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Switch: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

class DNS_CONNECTION_PROXY_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val ProxyInfo: DNS_CONNECTION_PROXY_INFO get() = memberAt(0L)
    var dwInterfaceIndex: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pwszConnectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var fDirectConfiguration: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias DNS_CONNECTION_PROXY_INFO_SWITCH = Int

const val DNS_CONNECTION_PROXY_INFO_SWITCH_CONFIG: Int = 0

const val DNS_CONNECTION_PROXY_INFO_SWITCH_SCRIPT: Int = 1

const val DNS_CONNECTION_PROXY_INFO_SWITCH_WPAD: Int = 2

class DNS_CONNECTION_PROXY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cProxies: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pProxies: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DNS_CONNECTION_PROXY_TYPE = Int

const val DNS_CONNECTION_PROXY_TYPE_NULL: Int = 0

const val DNS_CONNECTION_PROXY_TYPE_HTTP: Int = 1

const val DNS_CONNECTION_PROXY_TYPE_WAP: Int = 2

const val DNS_CONNECTION_PROXY_TYPE_SOCKS4: Int = 4

const val DNS_CONNECTION_PROXY_TYPE_SOCKS5: Int = 5

class DNS_CUSTOM_SERVER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pwszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwszHostname: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 1)

        val MaxSa: CPointer<ByteVar> get() = arrayMemberAt(0L)
    }

    var dwServerType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ullFlags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
}

class DNS_DHCID_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DHCID: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DNS_DS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var wKeyTag: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var chAlgorithm: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var chDigestType: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var wDigestLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wPad: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val Digest: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias DNS_FREE_TYPE = Int

const val DnsFreeFlat: Int = 0

const val DnsFreeRecordList: Int = 1

const val DnsFreeParsedMessageFields: Int = 2

class DNS_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var Xid: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var _bitfield1: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var _bitfield2: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var QuestionCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var AnswerCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var NameServerCount: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var AdditionalCount: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class DNS_HEADER_EXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var chRcode: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var chVersion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class DNS_KEY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var wFlags: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var chProtocol: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var chAlgorithm: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var wKeyLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wPad: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val Key: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DNS_LOC_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var wVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wHorPrec: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wVerPrec: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var dwLatitude: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwLongitude: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwAltitude: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DNS_MESSAGE_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(13, 1)

    val MessageHead: DNS_HEADER get() = memberAt(0L)
    val MessageBody: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class DNS_MINFO_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameMailbox: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pNameErrorsMailbox: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DNS_MINFO_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameMailbox: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pNameErrorsMailbox: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DNS_MX_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameExchange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wPreference: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Pad: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class DNS_MX_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameExchange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wPreference: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Pad: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

typealias DNS_NAME_FORMAT = Int

const val DnsNameDomain: Int = 0

const val DnsNameDomainLabel: Int = 1

const val DnsNameHostnameFull: Int = 2

const val DnsNameHostnameLabel: Int = 3

const val DnsNameWildcard: Int = 4

const val DnsNameSrvRecord: Int = 5

const val DnsNameValidateTld: Int = 6

class DNS_NAPTR_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wOrder: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPreference: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pFlags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pService: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pRegularExpression: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pReplacement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DNS_NAPTR_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wOrder: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPreference: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pFlags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pService: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pRegularExpression: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pReplacement: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DNS_NSEC3PARAM_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var chAlgorithm: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bFlags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wIterations: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bSaltLength: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val bPad: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val pbSalt: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DNS_NSEC3_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var chAlgorithm: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bFlags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wIterations: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bSaltLength: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bHashLength: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var wTypeBitMapsLength: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val chData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DNS_NSEC_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNextDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wTypeBitMapsLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wPad: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val TypeBitMaps: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DNS_NSEC_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNextDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wTypeBitMapsLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wPad: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val TypeBitMaps: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DNS_NULL_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DNS_NXT_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wNumTypes: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val wTypes: CPointer<UShortVar> get() = arrayMemberAt(10L)
}

class DNS_NXT_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wNumTypes: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val wTypes: CPointer<UShortVar> get() = arrayMemberAt(10L)
}

class DNS_OPT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var wDataLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wPad: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DNS_PROXY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var proxyInformationType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var proxyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DNS_PROXY_INFORMATION_TYPE = Int

const val DNS_PROXY_INFORMATION_DIRECT: Int = 0

const val DNS_PROXY_INFORMATION_DEFAULT_SETTINGS: Int = 1

const val DNS_PROXY_INFORMATION_PROXY_NAME: Int = 2

const val DNS_PROXY_INFORMATION_DOES_NOT_EXIST: Int = 3

class DNS_PTR_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pNameHost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DNS_PTR_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pNameHost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DNS_QUERY_CANCEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val Reserved: CPointer<ByteVar> get() = arrayMemberAt(0L)
}

typealias DNS_QUERY_OPTIONS = UInt

const val DNS_QUERY_PARSE_ALL_RECORDS: UInt = 0x0u

const val DNS_QUERY_STANDARD: UInt = 0x0u

const val DNS_QUERY_ACCEPT_TRUNCATED_RESPONSE: UInt = 0x1u

const val DNS_QUERY_USE_TCP_ONLY: UInt = 0x2u

const val DNS_QUERY_NO_RECURSION: UInt = 0x4u

const val DNS_QUERY_BYPASS_CACHE: UInt = 0x8u

const val DNS_QUERY_NO_WIRE_QUERY: UInt = 0x10u

const val DNS_QUERY_NO_LOCAL_NAME: UInt = 0x20u

const val DNS_QUERY_NO_HOSTS_FILE: UInt = 0x40u

const val DNS_QUERY_NO_NETBT: UInt = 0x80u

const val DNS_QUERY_WIRE_ONLY: UInt = 0x100u

const val DNS_QUERY_RETURN_MESSAGE: UInt = 0x200u

const val DNS_QUERY_MULTICAST_ONLY: UInt = 0x400u

const val DNS_QUERY_NO_MULTICAST: UInt = 0x800u

const val DNS_QUERY_TREAT_AS_FQDN: UInt = 0x1000u

const val DNS_QUERY_ADDRCONFIG: UInt = 0x2000u

const val DNS_QUERY_DUAL_ADDR: UInt = 0x4000u

const val DNS_QUERY_DONT_RESET_TTL_VALUES: UInt = 0x100000u

const val DNS_QUERY_DISABLE_IDN_ENCODING: UInt = 0x200000u

const val DNS_QUERY_APPEND_MULTILABEL: UInt = 0x800000u

const val DNS_QUERY_DNSSEC_OK: UInt = 0x1000000u

const val DNS_QUERY_DNSSEC_CHECKING_DISABLED: UInt = 0x2000000u

const val DNS_QUERY_DNSSEC_REQUIRED: UInt = 0x4000000u

const val DNS_QUERY_RESERVED: UInt = 0xf0000000u

const val DNS_QUERY_CACHE_ONLY: UInt = 0x10u

const val DNS_QUERY_REQUEST_VERSION1: UInt = 0x1u

const val DNS_QUERY_REQUEST_VERSION2: UInt = 0x2u

const val DNS_QUERY_RESULTS_VERSION1: UInt = 0x1u

const val DNS_QUERY_REQUEST_VERSION3: UInt = 0x3u

const val DNS_QUERY_RAW_RESULTS_VERSION1: UInt = 0x1u

const val DNS_QUERY_RAW_REQUEST_VERSION1: UInt = 0x1u

const val DNS_QUERY_RAW_OPTION_BEST_EFFORT_PARSE: UInt = 0x1u

class DNS_QUERY_RAW_CANCEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val reserved: CPointer<ByteVar> get() = arrayMemberAt(0L)
}

class DNS_QUERY_RAW_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 1)

        val maxSa: CPointer<ByteVar> get() = arrayMemberAt(0L)
    }

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var resultsVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dnsQueryRawSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dnsQueryRaw: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dnsQueryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dnsQueryType: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var queryOptions: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var interfaceIndex: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var queryCompletionCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var queryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var queryRawOptions: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var customServersSize: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var customServers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var protocol: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(100L)
}

class DNS_QUERY_RAW_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 1)

        val maxSa: CPointer<ByteVar> get() = arrayMemberAt(0L)
    }

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var queryStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var queryOptions: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var queryRawOptions: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var responseFlags: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var queryRawResponseSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var queryRawResponse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var queryRecords: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var protocol: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(60L)
}

class DNS_QUERY_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var QueryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var QueryType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var QueryOptions: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pDnsServerList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pQueryCompletionCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pQueryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DNS_QUERY_REQUEST3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var QueryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var QueryType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var QueryOptions: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pDnsServerList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pQueryCompletionCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pQueryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var IsNetworkQueryRequired: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var RequiredNetworkIndex: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cCustomServers: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pCustomServers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class DNS_QUERY_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var QueryStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var QueryOptions: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pQueryRecords: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DNS_RECORDA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var DW: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val S: DNS_RECORD_FLAGS get() = memberAt(0L)
    }

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(56, 8)

        val A: DNS_A_DATA get() = memberAt(0L)
        val SOA: DNS_SOA_DATAA get() = memberAt(0L)
        val Soa: DNS_SOA_DATAA get() = memberAt(0L)
        val PTR: DNS_PTR_DATAA get() = memberAt(0L)
        val Ptr: DNS_PTR_DATAA get() = memberAt(0L)
        val NS: DNS_PTR_DATAA get() = memberAt(0L)
        val Ns: DNS_PTR_DATAA get() = memberAt(0L)
        val CNAME: DNS_PTR_DATAA get() = memberAt(0L)
        val Cname: DNS_PTR_DATAA get() = memberAt(0L)
        val DNAME: DNS_PTR_DATAA get() = memberAt(0L)
        val Dname: DNS_PTR_DATAA get() = memberAt(0L)
        val MB: DNS_PTR_DATAA get() = memberAt(0L)
        val Mb: DNS_PTR_DATAA get() = memberAt(0L)
        val MD: DNS_PTR_DATAA get() = memberAt(0L)
        val Md: DNS_PTR_DATAA get() = memberAt(0L)
        val MF: DNS_PTR_DATAA get() = memberAt(0L)
        val Mf: DNS_PTR_DATAA get() = memberAt(0L)
        val MG: DNS_PTR_DATAA get() = memberAt(0L)
        val Mg: DNS_PTR_DATAA get() = memberAt(0L)
        val MR: DNS_PTR_DATAA get() = memberAt(0L)
        val Mr: DNS_PTR_DATAA get() = memberAt(0L)
        val MINFO: DNS_MINFO_DATAA get() = memberAt(0L)
        val Minfo: DNS_MINFO_DATAA get() = memberAt(0L)
        val RP: DNS_MINFO_DATAA get() = memberAt(0L)
        val Rp: DNS_MINFO_DATAA get() = memberAt(0L)
        val MX: DNS_MX_DATAA get() = memberAt(0L)
        val Mx: DNS_MX_DATAA get() = memberAt(0L)
        val AFSDB: DNS_MX_DATAA get() = memberAt(0L)
        val Afsdb: DNS_MX_DATAA get() = memberAt(0L)
        val RT: DNS_MX_DATAA get() = memberAt(0L)
        val Rt: DNS_MX_DATAA get() = memberAt(0L)
        val HINFO: DNS_TXT_DATAA get() = memberAt(0L)
        val Hinfo: DNS_TXT_DATAA get() = memberAt(0L)
        val ISDN: DNS_TXT_DATAA get() = memberAt(0L)
        val Isdn: DNS_TXT_DATAA get() = memberAt(0L)
        val TXT: DNS_TXT_DATAA get() = memberAt(0L)
        val Txt: DNS_TXT_DATAA get() = memberAt(0L)
        val X25: DNS_TXT_DATAA get() = memberAt(0L)
        val Null: DNS_NULL_DATA get() = memberAt(0L)
        val WKS: DNS_WKS_DATA get() = memberAt(0L)
        val Wks: DNS_WKS_DATA get() = memberAt(0L)
        val AAAA: DNS_AAAA_DATA get() = memberAt(0L)
        val KEY: DNS_KEY_DATA get() = memberAt(0L)
        val Key: DNS_KEY_DATA get() = memberAt(0L)
        val SIG: DNS_SIG_DATAA get() = memberAt(0L)
        val Sig: DNS_SIG_DATAA get() = memberAt(0L)
        val ATMA: DNS_ATMA_DATA get() = memberAt(0L)
        val Atma: DNS_ATMA_DATA get() = memberAt(0L)
        val NXT: DNS_NXT_DATAA get() = memberAt(0L)
        val Nxt: DNS_NXT_DATAA get() = memberAt(0L)
        val SRV: DNS_SRV_DATAA get() = memberAt(0L)
        val Srv: DNS_SRV_DATAA get() = memberAt(0L)
        val NAPTR: DNS_NAPTR_DATAA get() = memberAt(0L)
        val Naptr: DNS_NAPTR_DATAA get() = memberAt(0L)
        val OPT: DNS_OPT_DATA get() = memberAt(0L)
        val Opt: DNS_OPT_DATA get() = memberAt(0L)
        val DS: DNS_DS_DATA get() = memberAt(0L)
        val Ds: DNS_DS_DATA get() = memberAt(0L)
        val RRSIG: DNS_SIG_DATAA get() = memberAt(0L)
        val Rrsig: DNS_SIG_DATAA get() = memberAt(0L)
        val NSEC: DNS_NSEC_DATAA get() = memberAt(0L)
        val Nsec: DNS_NSEC_DATAA get() = memberAt(0L)
        val DNSKEY: DNS_KEY_DATA get() = memberAt(0L)
        val Dnskey: DNS_KEY_DATA get() = memberAt(0L)
        val TKEY: DNS_TKEY_DATAA get() = memberAt(0L)
        val Tkey: DNS_TKEY_DATAA get() = memberAt(0L)
        val TSIG: DNS_TSIG_DATAA get() = memberAt(0L)
        val Tsig: DNS_TSIG_DATAA get() = memberAt(0L)
        val WINS: DNS_WINS_DATA get() = memberAt(0L)
        val Wins: DNS_WINS_DATA get() = memberAt(0L)
        val WINSR: DNS_WINSR_DATAA get() = memberAt(0L)
        val WinsR: DNS_WINSR_DATAA get() = memberAt(0L)
        val NBSTAT: DNS_WINSR_DATAA get() = memberAt(0L)
        val Nbstat: DNS_WINSR_DATAA get() = memberAt(0L)
        val DHCID: DNS_DHCID_DATA get() = memberAt(0L)
        val NSEC3: DNS_NSEC3_DATA get() = memberAt(0L)
        val Nsec3: DNS_NSEC3_DATA get() = memberAt(0L)
        val NSEC3PARAM: DNS_NSEC3PARAM_DATA get() = memberAt(0L)
        val Nsec3Param: DNS_NSEC3PARAM_DATA get() = memberAt(0L)
        val TLSA: DNS_TLSA_DATA get() = memberAt(0L)
        val Tlsa: DNS_TLSA_DATA get() = memberAt(0L)
        val SVCB: DNS_SVCB_DATA get() = memberAt(0L)
        val Svcb: DNS_SVCB_DATA get() = memberAt(0L)
        val UNKNOWN: DNS_UNKNOWN_DATA get() = memberAt(0L)
        val Unknown: DNS_UNKNOWN_DATA get() = memberAt(0L)
        var pDataPtr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wDataLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(20L)
    var dwTtl: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Data: _Data_e__Union get() = memberAt(32L)
}

class DNS_RECORDW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var DW: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val S: DNS_RECORD_FLAGS get() = memberAt(0L)
    }

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(56, 8)

        val A: DNS_A_DATA get() = memberAt(0L)
        val SOA: DNS_SOA_DATAW get() = memberAt(0L)
        val Soa: DNS_SOA_DATAW get() = memberAt(0L)
        val PTR: DNS_PTR_DATAW get() = memberAt(0L)
        val Ptr: DNS_PTR_DATAW get() = memberAt(0L)
        val NS: DNS_PTR_DATAW get() = memberAt(0L)
        val Ns: DNS_PTR_DATAW get() = memberAt(0L)
        val CNAME: DNS_PTR_DATAW get() = memberAt(0L)
        val Cname: DNS_PTR_DATAW get() = memberAt(0L)
        val DNAME: DNS_PTR_DATAW get() = memberAt(0L)
        val Dname: DNS_PTR_DATAW get() = memberAt(0L)
        val MB: DNS_PTR_DATAW get() = memberAt(0L)
        val Mb: DNS_PTR_DATAW get() = memberAt(0L)
        val MD: DNS_PTR_DATAW get() = memberAt(0L)
        val Md: DNS_PTR_DATAW get() = memberAt(0L)
        val MF: DNS_PTR_DATAW get() = memberAt(0L)
        val Mf: DNS_PTR_DATAW get() = memberAt(0L)
        val MG: DNS_PTR_DATAW get() = memberAt(0L)
        val Mg: DNS_PTR_DATAW get() = memberAt(0L)
        val MR: DNS_PTR_DATAW get() = memberAt(0L)
        val Mr: DNS_PTR_DATAW get() = memberAt(0L)
        val MINFO: DNS_MINFO_DATAW get() = memberAt(0L)
        val Minfo: DNS_MINFO_DATAW get() = memberAt(0L)
        val RP: DNS_MINFO_DATAW get() = memberAt(0L)
        val Rp: DNS_MINFO_DATAW get() = memberAt(0L)
        val MX: DNS_MX_DATAW get() = memberAt(0L)
        val Mx: DNS_MX_DATAW get() = memberAt(0L)
        val AFSDB: DNS_MX_DATAW get() = memberAt(0L)
        val Afsdb: DNS_MX_DATAW get() = memberAt(0L)
        val RT: DNS_MX_DATAW get() = memberAt(0L)
        val Rt: DNS_MX_DATAW get() = memberAt(0L)
        val HINFO: DNS_TXT_DATAW get() = memberAt(0L)
        val Hinfo: DNS_TXT_DATAW get() = memberAt(0L)
        val ISDN: DNS_TXT_DATAW get() = memberAt(0L)
        val Isdn: DNS_TXT_DATAW get() = memberAt(0L)
        val TXT: DNS_TXT_DATAW get() = memberAt(0L)
        val Txt: DNS_TXT_DATAW get() = memberAt(0L)
        val X25: DNS_TXT_DATAW get() = memberAt(0L)
        val Null: DNS_NULL_DATA get() = memberAt(0L)
        val WKS: DNS_WKS_DATA get() = memberAt(0L)
        val Wks: DNS_WKS_DATA get() = memberAt(0L)
        val AAAA: DNS_AAAA_DATA get() = memberAt(0L)
        val KEY: DNS_KEY_DATA get() = memberAt(0L)
        val Key: DNS_KEY_DATA get() = memberAt(0L)
        val SIG: DNS_SIG_DATAW get() = memberAt(0L)
        val Sig: DNS_SIG_DATAW get() = memberAt(0L)
        val ATMA: DNS_ATMA_DATA get() = memberAt(0L)
        val Atma: DNS_ATMA_DATA get() = memberAt(0L)
        val NXT: DNS_NXT_DATAW get() = memberAt(0L)
        val Nxt: DNS_NXT_DATAW get() = memberAt(0L)
        val SRV: DNS_SRV_DATAW get() = memberAt(0L)
        val Srv: DNS_SRV_DATAW get() = memberAt(0L)
        val NAPTR: DNS_NAPTR_DATAW get() = memberAt(0L)
        val Naptr: DNS_NAPTR_DATAW get() = memberAt(0L)
        val OPT: DNS_OPT_DATA get() = memberAt(0L)
        val Opt: DNS_OPT_DATA get() = memberAt(0L)
        val DS: DNS_DS_DATA get() = memberAt(0L)
        val Ds: DNS_DS_DATA get() = memberAt(0L)
        val RRSIG: DNS_SIG_DATAW get() = memberAt(0L)
        val Rrsig: DNS_SIG_DATAW get() = memberAt(0L)
        val NSEC: DNS_NSEC_DATAW get() = memberAt(0L)
        val Nsec: DNS_NSEC_DATAW get() = memberAt(0L)
        val DNSKEY: DNS_KEY_DATA get() = memberAt(0L)
        val Dnskey: DNS_KEY_DATA get() = memberAt(0L)
        val TKEY: DNS_TKEY_DATAW get() = memberAt(0L)
        val Tkey: DNS_TKEY_DATAW get() = memberAt(0L)
        val TSIG: DNS_TSIG_DATAW get() = memberAt(0L)
        val Tsig: DNS_TSIG_DATAW get() = memberAt(0L)
        val WINS: DNS_WINS_DATA get() = memberAt(0L)
        val Wins: DNS_WINS_DATA get() = memberAt(0L)
        val WINSR: DNS_WINSR_DATAW get() = memberAt(0L)
        val WinsR: DNS_WINSR_DATAW get() = memberAt(0L)
        val NBSTAT: DNS_WINSR_DATAW get() = memberAt(0L)
        val Nbstat: DNS_WINSR_DATAW get() = memberAt(0L)
        val DHCID: DNS_DHCID_DATA get() = memberAt(0L)
        val NSEC3: DNS_NSEC3_DATA get() = memberAt(0L)
        val Nsec3: DNS_NSEC3_DATA get() = memberAt(0L)
        val NSEC3PARAM: DNS_NSEC3PARAM_DATA get() = memberAt(0L)
        val Nsec3Param: DNS_NSEC3PARAM_DATA get() = memberAt(0L)
        val TLSA: DNS_TLSA_DATA get() = memberAt(0L)
        val Tlsa: DNS_TLSA_DATA get() = memberAt(0L)
        val SVCB: DNS_SVCB_DATA get() = memberAt(0L)
        val Svcb: DNS_SVCB_DATA get() = memberAt(0L)
        val UNKNOWN: DNS_UNKNOWN_DATA get() = memberAt(0L)
        val Unknown: DNS_UNKNOWN_DATA get() = memberAt(0L)
        var pDataPtr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wDataLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(20L)
    var dwTtl: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Data: _Data_e__Union get() = memberAt(32L)
}

class DNS_RECORD_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DNS_RECORD_OPTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var DW: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val S: DNS_RECORD_FLAGS get() = memberAt(0L)
    }

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(6, 2)

        val OPT: DNS_OPT_DATA get() = memberAt(0L)
        val Opt: DNS_OPT_DATA get() = memberAt(0L)
    }

    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wDataLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(20L)
    val ExtHeader: DNS_HEADER_EXT get() = memberAt(24L)
    var wPayloadSize: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    val Data: _Data_e__Union get() = memberAt(32L)
}

class DNS_RRSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pFirstRR: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pLastRR: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DNS_SECTION = Int

const val DnsSectionQuestion: Int = 0

const val DnsSectionAnswer: Int = 1

const val DnsSectionAuthority: Int = 2

const val DnsSectionAddtional: Int = 3

class DNS_SERVICE_BROWSE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pBrowseCallback: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pBrowseCallbackV2: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var QueryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var pQueryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DNS_SERVICE_CANCEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DNS_SERVICE_INSTANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var pszInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ip4Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ip6Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wPort: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var wPriority: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var wWeight: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var dwPropertyCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var keys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var values: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwInterfaceIndex: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class DNS_SERVICE_REGISTER_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pServiceInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pRegisterCompletionCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pQueryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var unicastEnabled: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class DNS_SERVICE_RESOLVE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var QueryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pResolveCompletionCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pQueryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DNS_SIG_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wTypeCovered: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var chAlgorithm: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var chLabelCount: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var dwOriginalTtl: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwExpiration: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTimeSigned: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wKeyTag: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wSignatureLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var pNameSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Signature: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class DNS_SIG_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wTypeCovered: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var chAlgorithm: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var chLabelCount: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var dwOriginalTtl: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwExpiration: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTimeSigned: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var wKeyTag: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wSignatureLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var pNameSigner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Signature: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class DNS_SOA_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pNamePrimaryServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pNameAdministrator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSerialNo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwRefresh: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRetry: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwExpire: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwDefaultTtl: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DNS_SOA_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pNamePrimaryServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pNameAdministrator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSerialNo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwRefresh: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRetry: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwExpire: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwDefaultTtl: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DNS_SRV_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wPriority: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wWeight: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wPort: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Pad: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class DNS_SRV_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pNameTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wPriority: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wWeight: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wPort: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Pad: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class DNS_SVCB_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var wSvcPriority: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pszTargetName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cSvcParams: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var pSvcParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DNS_SVCB_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pIpv4Hints: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pIpv6Hints: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pMandatory: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pAlpn: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var wPort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var pUnknown: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszDohPath: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pReserved: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var wSvcParamKey: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class DNS_SVCB_PARAM_ALPN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cIds: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val rgIds: CPointer<DNS_SVCB_PARAM_ALPN_ID> get() = arrayMemberAt(8L)
}

class DNS_SVCB_PARAM_ALPN_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cBytes: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var pbId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DNS_SVCB_PARAM_IPV4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cIps: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val rgIps: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class DNS_SVCB_PARAM_IPV6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cIps: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val rgIps: CPointer<IP6_ADDRESS> get() = arrayMemberAt(8L)
}

class DNS_SVCB_PARAM_MANDATORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var cMandatoryKeys: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val rgwMandatoryKeys: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

typealias DNS_SVCB_PARAM_TYPE = Int

const val DnsSvcbParamMandatory: Int = 0

const val DnsSvcbParamAlpn: Int = 1

const val DnsSvcbParamNoDefaultAlpn: Int = 2

const val DnsSvcbParamPort: Int = 3

const val DnsSvcbParamIpv4Hint: Int = 4

const val DnsSvcbParamEch: Int = 5

const val DnsSvcbParamIpv6Hint: Int = 6

const val DnsSvcbParamDohPath: Int = 7

const val DnsSvcbParamDohPathOpenDns: Int = 65432

class DNS_SVCB_PARAM_UNKNOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var cBytes: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val pbSvcParamValue: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class DNS_TKEY_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pNameAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAlgorithmPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pOtherData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwCreateTime: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwExpireTime: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wMode: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wError: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wKeyLength: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wOtherLength: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var cAlgNameLength: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var bPacketPointers: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class DNS_TKEY_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pNameAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAlgorithmPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pOtherData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwCreateTime: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwExpireTime: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var wMode: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wError: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wKeyLength: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wOtherLength: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var cAlgNameLength: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var bPacketPointers: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class DNS_TLSA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var bCertUsage: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bSelector: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bMatchingType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bCertificateAssociationDataLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val bPad: CPointer<UByteVar> get() = arrayMemberAt(6L)
    val bCertificateAssociationData: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class DNS_TSIG_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pNameAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAlgorithmPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pOtherData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var i64CreateTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var wFudgeTime: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wOriginalXid: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wError: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wSigLength: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var wOtherLength: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var cAlgNameLength: UByte
        get() = memberAt<UByteVar>(50L).value
        set(value) {
            memberAt<UByteVar>(50L).value = value
        }
    var bPacketPointers: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class DNS_TSIG_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pNameAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAlgorithmPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pOtherData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var i64CreateTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var wFudgeTime: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var wOriginalXid: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var wError: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var wSigLength: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var wOtherLength: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var cAlgNameLength: UByte
        get() = memberAt<UByteVar>(50L).value
        set(value) {
            memberAt<UByteVar>(50L).value = value
        }
    var bPacketPointers: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class DNS_TXT_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwStringCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pStringArray: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class DNS_TXT_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwStringCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pStringArray: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class DNS_UNKNOWN_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwByteCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val bData: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DNS_WINSR_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwMappingFlag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLookupTimeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCacheTimeout: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pNameResultDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DNS_WINSR_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwMappingFlag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLookupTimeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCacheTimeout: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pNameResultDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DNS_WINS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwMappingFlag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLookupTimeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCacheTimeout: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cWinsServerCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val WinsServers: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class DNS_WIRE_QUESTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var QuestionType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var QuestionClass: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class DNS_WIRE_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var RecordType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RecordClass: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TimeToLive: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DataLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class DNS_WKS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var IpAddress: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var chProtocol: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val BitMask: CPointer<UByteVar> get() = arrayMemberAt(5L)
}

class IP4_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var AddrCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AddrArray: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class IP6_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val IP6Qword: CPointer<ULongVar> get() = arrayMemberAt(0L)
    val IP6Dword: CPointer<UIntVar> get() = arrayMemberAt(0L)
    val IP6Word: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val IP6Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class MDNS_QUERY_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 8)

    val nameBuf: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var wType: UShort
        get() = memberAt<UShortVar>(512L).value
        set(value) {
            memberAt<UShortVar>(512L).value = value
        }
    var pSubscription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
    var pWnfCallbackParams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(528L).value
        set(value) {
            memberAt<COpaquePointerVar>(528L).value = value
        }
    val stateNameData: CPointer<UIntVar> get() = arrayMemberAt(536L)
}

class MDNS_QUERY_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulRefCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Query: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var QueryType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var QueryOptions: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pQueryCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pQueryContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fAnswerReceived: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var ulResendCount: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class _DnsRecordOptA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var DW: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val S: DNS_RECORD_FLAGS get() = memberAt(0L)
    }

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(6, 2)

        val OPT: DNS_OPT_DATA get() = memberAt(0L)
        val Opt: DNS_OPT_DATA get() = memberAt(0L)
    }

    var pNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wDataLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    val Flags: _Flags_e__Union get() = memberAt(20L)
    val ExtHeader: DNS_HEADER_EXT get() = memberAt(24L)
    var wPayloadSize: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    val Data: _Data_e__Union get() = memberAt(32L)
}

