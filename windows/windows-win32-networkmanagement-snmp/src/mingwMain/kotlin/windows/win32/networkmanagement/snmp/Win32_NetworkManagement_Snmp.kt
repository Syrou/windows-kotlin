@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.snmp

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(84)

const val ASN_UNIVERSAL: UInt = 0x0u

const val ASN_APPLICATION: UInt = 0x40u

const val ASN_CONTEXT: UInt = 0x80u

const val ASN_PRIVATE: UInt = 0xc0u

const val ASN_PRIMITIVE: UInt = 0x0u

const val ASN_CONSTRUCTOR: UInt = 0x20u

const val SNMP_ACCESS_NONE: UInt = 0x0u

const val SNMP_ACCESS_NOTIFY: UInt = 0x1u

const val SNMP_ACCESS_READ_ONLY: UInt = 0x2u

const val SNMP_ACCESS_READ_WRITE: UInt = 0x3u

const val SNMP_ACCESS_READ_CREATE: UInt = 0x4u

const val SNMPAPI_NOERROR: UInt = 0x1u

const val SNMPAPI_ERROR: UInt = 0x0u

const val SNMP_OUTPUT_TO_EVENTLOG: UInt = 0x4u

const val DEFAULT_SNMP_PORT_UDP: UInt = 0xa1u

const val DEFAULT_SNMP_PORT_IPX: UInt = 0x900fu

const val DEFAULT_SNMPTRAP_PORT_UDP: UInt = 0xa2u

const val DEFAULT_SNMPTRAP_PORT_IPX: UInt = 0x9010u

const val SNMP_MAX_OID_LEN: UInt = 0x80u

const val SNMP_MEM_ALLOC_ERROR: UInt = 0x1u

const val SNMP_BERAPI_INVALID_LENGTH: UInt = 0xau

const val SNMP_BERAPI_INVALID_TAG: UInt = 0xbu

const val SNMP_BERAPI_OVERFLOW: UInt = 0xcu

const val SNMP_BERAPI_SHORT_BUFFER: UInt = 0xdu

const val SNMP_BERAPI_INVALID_OBJELEM: UInt = 0xeu

const val SNMP_PDUAPI_UNRECOGNIZED_PDU: UInt = 0x14u

const val SNMP_PDUAPI_INVALID_ES: UInt = 0x15u

const val SNMP_PDUAPI_INVALID_GT: UInt = 0x16u

const val SNMP_AUTHAPI_INVALID_VERSION: UInt = 0x1eu

const val SNMP_AUTHAPI_INVALID_MSG_TYPE: UInt = 0x1fu

const val SNMP_AUTHAPI_TRIV_AUTH_FAILED: UInt = 0x20u

const val ASN_CONTEXTSPECIFIC: UInt = 0x80u

const val ASN_PRIMATIVE: UInt = 0x0u

const val SNMP_MGMTAPI_TIMEOUT: UInt = 0x28u

const val SNMP_MGMTAPI_SELECT_FDERRORS: UInt = 0x29u

const val SNMP_MGMTAPI_TRAP_ERRORS: UInt = 0x2au

const val SNMP_MGMTAPI_TRAP_DUPINIT: UInt = 0x2bu

const val SNMP_MGMTAPI_NOTRAPS: UInt = 0x2cu

const val SNMP_MGMTAPI_AGAIN: UInt = 0x2du

const val SNMP_MGMTAPI_INVALID_CTL: UInt = 0x2eu

const val SNMP_MGMTAPI_INVALID_SESSION: UInt = 0x2fu

const val SNMP_MGMTAPI_INVALID_BUFFER: UInt = 0x30u

const val MGMCTL_SETAGENTPORT: UInt = 0x1u

const val MAXOBJIDSIZE: UInt = 0x80u

const val MAXOBJIDSTRSIZE: UInt = 0x580u

const val SNMPLISTEN_USEENTITY_ADDR: UInt = 0x0u

const val SNMPLISTEN_ALL_ADDR: UInt = 0x1u

const val SNMP_TRAP_COLDSTART: UInt = 0x0u

const val SNMP_TRAP_WARMSTART: UInt = 0x1u

const val SNMP_TRAP_LINKDOWN: UInt = 0x2u

const val SNMP_TRAP_LINKUP: UInt = 0x3u

const val SNMP_TRAP_AUTHFAIL: UInt = 0x4u

const val SNMP_TRAP_EGPNEIGHBORLOSS: UInt = 0x5u

const val SNMP_TRAP_ENTERPRISESPECIFIC: UInt = 0x6u

const val SNMPAPI_NO_SUPPORT: UInt = 0x0u

const val SNMPAPI_V1_SUPPORT: UInt = 0x1u

const val SNMPAPI_V2_SUPPORT: UInt = 0x2u

const val SNMPAPI_M2M_SUPPORT: UInt = 0x3u

const val SNMPAPI_FAILURE: UInt = 0x0u

const val SNMPAPI_SUCCESS: UInt = 0x1u

const val SNMPAPI_ALLOC_ERROR: UInt = 0x2u

const val SNMPAPI_CONTEXT_INVALID: UInt = 0x3u

const val SNMPAPI_CONTEXT_UNKNOWN: UInt = 0x4u

const val SNMPAPI_ENTITY_INVALID: UInt = 0x5u

const val SNMPAPI_ENTITY_UNKNOWN: UInt = 0x6u

const val SNMPAPI_INDEX_INVALID: UInt = 0x7u

const val SNMPAPI_NOOP: UInt = 0x8u

const val SNMPAPI_OID_INVALID: UInt = 0x9u

const val SNMPAPI_OPERATION_INVALID: UInt = 0xau

const val SNMPAPI_OUTPUT_TRUNCATED: UInt = 0xbu

const val SNMPAPI_PDU_INVALID: UInt = 0xcu

const val SNMPAPI_SESSION_INVALID: UInt = 0xdu

const val SNMPAPI_SYNTAX_INVALID: UInt = 0xeu

const val SNMPAPI_VBL_INVALID: UInt = 0xfu

const val SNMPAPI_MODE_INVALID: UInt = 0x10u

const val SNMPAPI_SIZE_INVALID: UInt = 0x11u

const val SNMPAPI_NOT_INITIALIZED: UInt = 0x12u

const val SNMPAPI_MESSAGE_INVALID: UInt = 0x13u

const val SNMPAPI_HWND_INVALID: UInt = 0x14u

const val SNMPAPI_OTHER_ERROR: UInt = 0x63u

const val SNMPAPI_TL_NOT_INITIALIZED: UInt = 0x64u

const val SNMPAPI_TL_NOT_SUPPORTED: UInt = 0x65u

const val SNMPAPI_TL_NOT_AVAILABLE: UInt = 0x66u

const val SNMPAPI_TL_RESOURCE_ERROR: UInt = 0x67u

const val SNMPAPI_TL_UNDELIVERABLE: UInt = 0x68u

const val SNMPAPI_TL_SRC_INVALID: UInt = 0x69u

const val SNMPAPI_TL_INVALID_PARAM: UInt = 0x6au

const val SNMPAPI_TL_IN_USE: UInt = 0x6bu

const val SNMPAPI_TL_TIMEOUT: UInt = 0x6cu

const val SNMPAPI_TL_PDU_TOO_BIG: UInt = 0x6du

const val SNMPAPI_TL_OTHER: UInt = 0xc7u

const val MAXVENDORINFO: UInt = 0x20u

fun SnmpUtilOidCpy(pOidDst: CPointer<*>?, pOidSrc: CPointer<*>?): Int = proc(procs, 0, "snmpapi.dll", "SnmpUtilOidCpy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOidDst), address(pOidSrc))

fun SnmpUtilOidCpy(pOidDst: CValuesRef<*>?, pOidSrc: CValuesRef<*>?): Int = memScoped { SnmpUtilOidCpy(pOidDst?.getPointer(this), pOidSrc?.getPointer(this)) }

fun SnmpUtilOidAppend(pOidDst: CPointer<*>?, pOidSrc: CPointer<*>?): Int = proc(procs, 1, "snmpapi.dll", "SnmpUtilOidAppend").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOidDst), address(pOidSrc))

fun SnmpUtilOidAppend(pOidDst: CValuesRef<*>?, pOidSrc: CValuesRef<*>?): Int = memScoped { SnmpUtilOidAppend(pOidDst?.getPointer(this), pOidSrc?.getPointer(this)) }

fun SnmpUtilOidNCmp(pOid1: CPointer<*>?, pOid2: CPointer<*>?, nSubIds: UInt): Int = proc(procs, 2, "snmpapi.dll", "SnmpUtilOidNCmp").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pOid1), address(pOid2), nSubIds.toInt())

fun SnmpUtilOidNCmp(pOid1: CValuesRef<*>?, pOid2: CValuesRef<*>?, nSubIds: UInt): Int = memScoped { SnmpUtilOidNCmp(pOid1?.getPointer(this), pOid2?.getPointer(this), nSubIds) }

fun SnmpUtilOidCmp(pOid1: CPointer<*>?, pOid2: CPointer<*>?): Int = proc(procs, 3, "snmpapi.dll", "SnmpUtilOidCmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOid1), address(pOid2))

fun SnmpUtilOidCmp(pOid1: CValuesRef<*>?, pOid2: CValuesRef<*>?): Int = memScoped { SnmpUtilOidCmp(pOid1?.getPointer(this), pOid2?.getPointer(this)) }

fun SnmpUtilOidFree(pOid: CPointer<*>?): Unit = proc(procs, 4, "snmpapi.dll", "SnmpUtilOidFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pOid))

fun SnmpUtilOidFree(pOid: CValuesRef<*>?): Unit = memScoped { SnmpUtilOidFree(pOid?.getPointer(this)) }

fun SnmpUtilOctetsCmp(pOctets1: CPointer<*>?, pOctets2: CPointer<*>?): Int = proc(procs, 5, "snmpapi.dll", "SnmpUtilOctetsCmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOctets1), address(pOctets2))

fun SnmpUtilOctetsCmp(pOctets1: CValuesRef<*>?, pOctets2: CValuesRef<*>?): Int = memScoped { SnmpUtilOctetsCmp(pOctets1?.getPointer(this), pOctets2?.getPointer(this)) }

fun SnmpUtilOctetsNCmp(pOctets1: CPointer<*>?, pOctets2: CPointer<*>?, nChars: UInt): Int = proc(procs, 6, "snmpapi.dll", "SnmpUtilOctetsNCmp").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pOctets1), address(pOctets2), nChars.toInt())

fun SnmpUtilOctetsNCmp(pOctets1: CValuesRef<*>?, pOctets2: CValuesRef<*>?, nChars: UInt): Int = memScoped { SnmpUtilOctetsNCmp(pOctets1?.getPointer(this), pOctets2?.getPointer(this), nChars) }

fun SnmpUtilOctetsCpy(pOctetsDst: CPointer<*>?, pOctetsSrc: CPointer<*>?): Int = proc(procs, 7, "snmpapi.dll", "SnmpUtilOctetsCpy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pOctetsDst), address(pOctetsSrc))

fun SnmpUtilOctetsCpy(pOctetsDst: CValuesRef<*>?, pOctetsSrc: CValuesRef<*>?): Int = memScoped { SnmpUtilOctetsCpy(pOctetsDst?.getPointer(this), pOctetsSrc?.getPointer(this)) }

fun SnmpUtilOctetsFree(pOctets: CPointer<*>?): Unit = proc(procs, 8, "snmpapi.dll", "SnmpUtilOctetsFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pOctets))

fun SnmpUtilOctetsFree(pOctets: CValuesRef<*>?): Unit = memScoped { SnmpUtilOctetsFree(pOctets?.getPointer(this)) }

fun SnmpUtilAsnAnyCpy(pAnyDst: CPointer<*>?, pAnySrc: CPointer<*>?): Int = proc(procs, 9, "snmpapi.dll", "SnmpUtilAsnAnyCpy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAnyDst), address(pAnySrc))

fun SnmpUtilAsnAnyCpy(pAnyDst: CValuesRef<*>?, pAnySrc: CValuesRef<*>?): Int = memScoped { SnmpUtilAsnAnyCpy(pAnyDst?.getPointer(this), pAnySrc?.getPointer(this)) }

fun SnmpUtilAsnAnyFree(pAny: CPointer<*>?): Unit = proc(procs, 10, "snmpapi.dll", "SnmpUtilAsnAnyFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAny))

fun SnmpUtilAsnAnyFree(pAny: CValuesRef<*>?): Unit = memScoped { SnmpUtilAsnAnyFree(pAny?.getPointer(this)) }

fun SnmpUtilVarBindCpy(pVbDst: CPointer<*>?, pVbSrc: CPointer<*>?): Int = proc(procs, 11, "snmpapi.dll", "SnmpUtilVarBindCpy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pVbDst), address(pVbSrc))

fun SnmpUtilVarBindCpy(pVbDst: CValuesRef<*>?, pVbSrc: CValuesRef<*>?): Int = memScoped { SnmpUtilVarBindCpy(pVbDst?.getPointer(this), pVbSrc?.getPointer(this)) }

fun SnmpUtilVarBindFree(pVb: CPointer<*>?): Unit = proc(procs, 12, "snmpapi.dll", "SnmpUtilVarBindFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pVb))

fun SnmpUtilVarBindFree(pVb: CValuesRef<*>?): Unit = memScoped { SnmpUtilVarBindFree(pVb?.getPointer(this)) }

fun SnmpUtilVarBindListCpy(pVblDst: CPointer<*>?, pVblSrc: CPointer<*>?): Int = proc(procs, 13, "snmpapi.dll", "SnmpUtilVarBindListCpy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pVblDst), address(pVblSrc))

fun SnmpUtilVarBindListCpy(pVblDst: CValuesRef<*>?, pVblSrc: CValuesRef<*>?): Int = memScoped { SnmpUtilVarBindListCpy(pVblDst?.getPointer(this), pVblSrc?.getPointer(this)) }

fun SnmpUtilVarBindListFree(pVbl: CPointer<*>?): Unit = proc(procs, 14, "snmpapi.dll", "SnmpUtilVarBindListFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pVbl))

fun SnmpUtilVarBindListFree(pVbl: CValuesRef<*>?): Unit = memScoped { SnmpUtilVarBindListFree(pVbl?.getPointer(this)) }

fun SnmpUtilMemFree(pMem: CPointer<*>?): Unit = proc(procs, 15, "snmpapi.dll", "SnmpUtilMemFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMem))

fun SnmpUtilMemFree(pMem: CValuesRef<*>?): Unit = memScoped { SnmpUtilMemFree(pMem?.getPointer(this)) }

fun SnmpUtilMemAlloc(nBytes: UInt): COpaquePointer? = proc(procs, 16, "snmpapi.dll", "SnmpUtilMemAlloc").toCPointer<CFunction<(Int) -> Long>>()!!(nBytes.toInt()).toCPointer<COpaque>()

fun SnmpUtilMemReAlloc(pMem: CPointer<*>?, nBytes: UInt): COpaquePointer? = proc(procs, 17, "snmpapi.dll", "SnmpUtilMemReAlloc").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pMem), nBytes.toInt()).toCPointer<COpaque>()

fun SnmpUtilMemReAlloc(pMem: CValuesRef<*>?, nBytes: UInt): COpaquePointer? = memScoped { SnmpUtilMemReAlloc(pMem?.getPointer(this), nBytes) }

fun SnmpUtilOidToA(Oid: CPointer<*>?): COpaquePointer? = proc(procs, 18, "snmpapi.dll", "SnmpUtilOidToA").toCPointer<CFunction<(Long) -> Long>>()!!(address(Oid)).toCPointer<COpaque>()

fun SnmpUtilOidToA(Oid: CValuesRef<*>?): COpaquePointer? = memScoped { SnmpUtilOidToA(Oid?.getPointer(this)) }

fun SnmpUtilIdsToA(Ids: CPointer<*>?, IdLength: UInt): COpaquePointer? = proc(procs, 19, "snmpapi.dll", "SnmpUtilIdsToA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(Ids), IdLength.toInt()).toCPointer<COpaque>()

fun SnmpUtilIdsToA(Ids: CValuesRef<*>?, IdLength: UInt): COpaquePointer? = memScoped { SnmpUtilIdsToA(Ids?.getPointer(this), IdLength) }

fun SnmpUtilPrintOid(Oid: CPointer<*>?): Unit = proc(procs, 20, "snmpapi.dll", "SnmpUtilPrintOid").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Oid))

fun SnmpUtilPrintOid(Oid: CValuesRef<*>?): Unit = memScoped { SnmpUtilPrintOid(Oid?.getPointer(this)) }

fun SnmpUtilPrintAsnAny(pAny: CPointer<*>?): Unit = proc(procs, 21, "snmpapi.dll", "SnmpUtilPrintAsnAny").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAny))

fun SnmpUtilPrintAsnAny(pAny: CValuesRef<*>?): Unit = memScoped { SnmpUtilPrintAsnAny(pAny?.getPointer(this)) }

fun SnmpSvcGetUptime(): UInt = proc(procs, 22, "snmpapi.dll", "SnmpSvcGetUptime").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SnmpSvcSetLogLevel(nLogLevel: Int): Unit = proc(procs, 23, "snmpapi.dll", "SnmpSvcSetLogLevel").toCPointer<CFunction<(Int) -> Unit>>()!!(nLogLevel)

fun SnmpSvcSetLogType(nLogType: Int): Unit = proc(procs, 24, "snmpapi.dll", "SnmpSvcSetLogType").toCPointer<CFunction<(Int) -> Unit>>()!!(nLogType)

fun SnmpUtilDbgPrint(nLogLevel: Int, szFormat: CPointer<*>?): Unit = proc(procs, 25, "snmpapi.dll", "SnmpUtilDbgPrint").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(nLogLevel, address(szFormat))

fun SnmpUtilDbgPrint(nLogLevel: Int, szFormat: CValuesRef<*>?): Unit = memScoped { SnmpUtilDbgPrint(nLogLevel, szFormat?.getPointer(this)) }

fun SnmpMgrOpen(lpAgentAddress: CPointer<*>?, lpAgentCommunity: CPointer<*>?, nTimeOut: Int, nRetries: Int): COpaquePointer? = proc(procs, 26, "mgmtapi.dll", "SnmpMgrOpen").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpAgentAddress), address(lpAgentCommunity), nTimeOut, nRetries).toCPointer<COpaque>()

fun SnmpMgrOpen(lpAgentAddress: CValuesRef<*>?, lpAgentCommunity: CValuesRef<*>?, nTimeOut: Int, nRetries: Int): COpaquePointer? = memScoped { SnmpMgrOpen(lpAgentAddress?.getPointer(this), lpAgentCommunity?.getPointer(this), nTimeOut, nRetries) }

fun SnmpMgrCtl(session: CPointer<*>?, dwCtlCode: UInt, lpvInBuffer: CPointer<*>?, cbInBuffer: UInt, lpvOUTBuffer: CPointer<*>?, cbOUTBuffer: UInt, lpcbBytesReturned: CPointer<*>?): Int = proc(procs, 27, "mgmtapi.dll", "SnmpMgrCtl").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(session), dwCtlCode.toInt(), address(lpvInBuffer), cbInBuffer.toInt(), address(lpvOUTBuffer), cbOUTBuffer.toInt(), address(lpcbBytesReturned))

fun SnmpMgrCtl(session: CValuesRef<*>?, dwCtlCode: UInt, lpvInBuffer: CValuesRef<*>?, cbInBuffer: UInt, lpvOUTBuffer: CValuesRef<*>?, cbOUTBuffer: UInt, lpcbBytesReturned: CValuesRef<*>?): Int = memScoped { SnmpMgrCtl(session?.getPointer(this), dwCtlCode, lpvInBuffer?.getPointer(this), cbInBuffer, lpvOUTBuffer?.getPointer(this), cbOUTBuffer, lpcbBytesReturned?.getPointer(this)) }

fun SnmpMgrClose(session: CPointer<*>?): Int = proc(procs, 28, "mgmtapi.dll", "SnmpMgrClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(session))

fun SnmpMgrClose(session: CValuesRef<*>?): Int = memScoped { SnmpMgrClose(session?.getPointer(this)) }

fun SnmpMgrRequest(session: CPointer<*>?, requestType: UByte, variableBindings: CPointer<*>?, errorStatus: CPointer<*>?, errorIndex: CPointer<*>?): Int = proc(procs, 29, "mgmtapi.dll", "SnmpMgrRequest").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(session), requestType.toInt(), address(variableBindings), address(errorStatus), address(errorIndex))

fun SnmpMgrRequest(session: CValuesRef<*>?, requestType: UByte, variableBindings: CValuesRef<*>?, errorStatus: CValuesRef<*>?, errorIndex: CValuesRef<*>?): Int = memScoped { SnmpMgrRequest(session?.getPointer(this), requestType, variableBindings?.getPointer(this), errorStatus?.getPointer(this), errorIndex?.getPointer(this)) }

fun SnmpMgrStrToOid(string: CPointer<*>?, oid: CPointer<*>?): Int = proc(procs, 30, "mgmtapi.dll", "SnmpMgrStrToOid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(string), address(oid))

fun SnmpMgrStrToOid(string: CValuesRef<*>?, oid: CValuesRef<*>?): Int = memScoped { SnmpMgrStrToOid(string?.getPointer(this), oid?.getPointer(this)) }

fun SnmpMgrOidToStr(oid: CPointer<*>?, string: CPointer<*>?): Int = proc(procs, 31, "mgmtapi.dll", "SnmpMgrOidToStr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(oid), address(string))

fun SnmpMgrOidToStr(oid: CValuesRef<*>?, string: CValuesRef<*>?): Int = memScoped { SnmpMgrOidToStr(oid?.getPointer(this), string?.getPointer(this)) }

fun SnmpMgrTrapListen(phTrapAvailable: CPointer<*>?): Int = proc(procs, 32, "mgmtapi.dll", "SnmpMgrTrapListen").toCPointer<CFunction<(Long) -> Int>>()!!(address(phTrapAvailable))

fun SnmpMgrTrapListen(phTrapAvailable: CValuesRef<*>?): Int = memScoped { SnmpMgrTrapListen(phTrapAvailable?.getPointer(this)) }

fun SnmpMgrGetTrap(enterprise: CPointer<*>?, IPAddress: CPointer<*>?, genericTrap: CPointer<*>?, specificTrap: CPointer<*>?, timeStamp: CPointer<*>?, variableBindings: CPointer<*>?): Int = proc(procs, 33, "mgmtapi.dll", "SnmpMgrGetTrap").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(enterprise), address(IPAddress), address(genericTrap), address(specificTrap), address(timeStamp), address(variableBindings))

fun SnmpMgrGetTrap(enterprise: CValuesRef<*>?, IPAddress: CValuesRef<*>?, genericTrap: CValuesRef<*>?, specificTrap: CValuesRef<*>?, timeStamp: CValuesRef<*>?, variableBindings: CValuesRef<*>?): Int = memScoped { SnmpMgrGetTrap(enterprise?.getPointer(this), IPAddress?.getPointer(this), genericTrap?.getPointer(this), specificTrap?.getPointer(this), timeStamp?.getPointer(this), variableBindings?.getPointer(this)) }

fun SnmpMgrGetTrapEx(enterprise: CPointer<*>?, agentAddress: CPointer<*>?, sourceAddress: CPointer<*>?, genericTrap: CPointer<*>?, specificTrap: CPointer<*>?, community: CPointer<*>?, timeStamp: CPointer<*>?, variableBindings: CPointer<*>?): Int = proc(procs, 34, "mgmtapi.dll", "SnmpMgrGetTrapEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(enterprise), address(agentAddress), address(sourceAddress), address(genericTrap), address(specificTrap), address(community), address(timeStamp), address(variableBindings))

fun SnmpMgrGetTrapEx(enterprise: CValuesRef<*>?, agentAddress: CValuesRef<*>?, sourceAddress: CValuesRef<*>?, genericTrap: CValuesRef<*>?, specificTrap: CValuesRef<*>?, community: CValuesRef<*>?, timeStamp: CValuesRef<*>?, variableBindings: CValuesRef<*>?): Int = memScoped { SnmpMgrGetTrapEx(enterprise?.getPointer(this), agentAddress?.getPointer(this), sourceAddress?.getPointer(this), genericTrap?.getPointer(this), specificTrap?.getPointer(this), community?.getPointer(this), timeStamp?.getPointer(this), variableBindings?.getPointer(this)) }

fun SnmpGetTranslateMode(nTranslateMode: CPointer<*>?): UInt = proc(procs, 35, "wsnmp32.dll", "SnmpGetTranslateMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(nTranslateMode)).toUInt()

fun SnmpGetTranslateMode(nTranslateMode: CValuesRef<*>?): UInt = memScoped { SnmpGetTranslateMode(nTranslateMode?.getPointer(this)) }

fun SnmpSetTranslateMode(nTranslateMode: UInt): UInt = proc(procs, 36, "wsnmp32.dll", "SnmpSetTranslateMode").toCPointer<CFunction<(Int) -> Int>>()!!(nTranslateMode.toInt()).toUInt()

fun SnmpGetRetransmitMode(nRetransmitMode: CPointer<*>?): UInt = proc(procs, 37, "wsnmp32.dll", "SnmpGetRetransmitMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(nRetransmitMode)).toUInt()

fun SnmpGetRetransmitMode(nRetransmitMode: CValuesRef<*>?): UInt = memScoped { SnmpGetRetransmitMode(nRetransmitMode?.getPointer(this)) }

fun SnmpSetRetransmitMode(nRetransmitMode: UInt): UInt = proc(procs, 38, "wsnmp32.dll", "SnmpSetRetransmitMode").toCPointer<CFunction<(Int) -> Int>>()!!(nRetransmitMode.toInt()).toUInt()

fun SnmpGetTimeout(hEntity: Long, nPolicyTimeout: CPointer<*>?, nActualTimeout: CPointer<*>?): UInt = proc(procs, 39, "wsnmp32.dll", "SnmpGetTimeout").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hEntity, address(nPolicyTimeout), address(nActualTimeout)).toUInt()

fun SnmpGetTimeout(hEntity: Long, nPolicyTimeout: CValuesRef<*>?, nActualTimeout: CValuesRef<*>?): UInt = memScoped { SnmpGetTimeout(hEntity, nPolicyTimeout?.getPointer(this), nActualTimeout?.getPointer(this)) }

fun SnmpSetTimeout(hEntity: Long, nPolicyTimeout: UInt): UInt = proc(procs, 40, "wsnmp32.dll", "SnmpSetTimeout").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hEntity, nPolicyTimeout.toInt()).toUInt()

fun SnmpGetRetry(hEntity: Long, nPolicyRetry: CPointer<*>?, nActualRetry: CPointer<*>?): UInt = proc(procs, 41, "wsnmp32.dll", "SnmpGetRetry").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hEntity, address(nPolicyRetry), address(nActualRetry)).toUInt()

fun SnmpGetRetry(hEntity: Long, nPolicyRetry: CValuesRef<*>?, nActualRetry: CValuesRef<*>?): UInt = memScoped { SnmpGetRetry(hEntity, nPolicyRetry?.getPointer(this), nActualRetry?.getPointer(this)) }

fun SnmpSetRetry(hEntity: Long, nPolicyRetry: UInt): UInt = proc(procs, 42, "wsnmp32.dll", "SnmpSetRetry").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hEntity, nPolicyRetry.toInt()).toUInt()

fun SnmpGetVendorInfo(vendorInfo: CPointer<*>?): UInt = proc(procs, 43, "wsnmp32.dll", "SnmpGetVendorInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(vendorInfo)).toUInt()

fun SnmpGetVendorInfo(vendorInfo: CValuesRef<*>?): UInt = memScoped { SnmpGetVendorInfo(vendorInfo?.getPointer(this)) }

fun SnmpStartup(nMajorVersion: CPointer<*>?, nMinorVersion: CPointer<*>?, nLevel: CPointer<*>?, nTranslateMode: CPointer<*>?, nRetransmitMode: CPointer<*>?): UInt = proc(procs, 44, "wsnmp32.dll", "SnmpStartup").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(nMajorVersion), address(nMinorVersion), address(nLevel), address(nTranslateMode), address(nRetransmitMode)).toUInt()

fun SnmpStartup(nMajorVersion: CValuesRef<*>?, nMinorVersion: CValuesRef<*>?, nLevel: CValuesRef<*>?, nTranslateMode: CValuesRef<*>?, nRetransmitMode: CValuesRef<*>?): UInt = memScoped { SnmpStartup(nMajorVersion?.getPointer(this), nMinorVersion?.getPointer(this), nLevel?.getPointer(this), nTranslateMode?.getPointer(this), nRetransmitMode?.getPointer(this)) }

fun SnmpCleanup(): UInt = proc(procs, 45, "wsnmp32.dll", "SnmpCleanup").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SnmpOpen(hWnd: CPointer<*>?, wMsg: UInt): Long = proc(procs, 46, "wsnmp32.dll", "SnmpOpen").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt())

fun SnmpOpen(hWnd: CValuesRef<*>?, wMsg: UInt): Long = memScoped { SnmpOpen(hWnd?.getPointer(this), wMsg) }

fun SnmpClose(session: Long): UInt = proc(procs, 47, "wsnmp32.dll", "SnmpClose").toCPointer<CFunction<(Long) -> Int>>()!!(session).toUInt()

fun SnmpSendMsg(session: Long, srcEntity: Long, dstEntity: Long, context: Long, PDU: Long): UInt = proc(procs, 48, "wsnmp32.dll", "SnmpSendMsg").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(session, srcEntity, dstEntity, context, PDU).toUInt()

fun SnmpRecvMsg(session: Long, srcEntity: CPointer<*>?, dstEntity: CPointer<*>?, context: CPointer<*>?, PDU: CPointer<*>?): UInt = proc(procs, 49, "wsnmp32.dll", "SnmpRecvMsg").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(session, address(srcEntity), address(dstEntity), address(context), address(PDU)).toUInt()

fun SnmpRecvMsg(session: Long, srcEntity: CValuesRef<*>?, dstEntity: CValuesRef<*>?, context: CValuesRef<*>?, PDU: CValuesRef<*>?): UInt = memScoped { SnmpRecvMsg(session, srcEntity?.getPointer(this), dstEntity?.getPointer(this), context?.getPointer(this), PDU?.getPointer(this)) }

fun SnmpRegister(session: Long, srcEntity: Long, dstEntity: Long, context: Long, notification: CPointer<*>?, state: UInt): UInt = proc(procs, 50, "wsnmp32.dll", "SnmpRegister").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(session, srcEntity, dstEntity, context, address(notification), state.toInt()).toUInt()

fun SnmpRegister(session: Long, srcEntity: Long, dstEntity: Long, context: Long, notification: CValuesRef<*>?, state: UInt): UInt = memScoped { SnmpRegister(session, srcEntity, dstEntity, context, notification?.getPointer(this), state) }

fun SnmpCreateSession(hWnd: CPointer<*>?, wMsg: UInt, fCallBack: CPointer<*>?, lpClientData: CPointer<*>?): Long = proc(procs, 51, "wsnmp32.dll", "SnmpCreateSession").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(hWnd), wMsg.toInt(), address(fCallBack), address(lpClientData))

fun SnmpCreateSession(hWnd: CValuesRef<*>?, wMsg: UInt, fCallBack: CValuesRef<*>?, lpClientData: CValuesRef<*>?): Long = memScoped { SnmpCreateSession(hWnd?.getPointer(this), wMsg, fCallBack?.getPointer(this), lpClientData?.getPointer(this)) }

fun SnmpListen(hEntity: Long, lStatus: UInt): UInt = proc(procs, 52, "wsnmp32.dll", "SnmpListen").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hEntity, lStatus.toInt()).toUInt()

fun SnmpListenEx(hEntity: Long, lStatus: UInt, nUseEntityAddr: UInt): UInt = proc(procs, 53, "wsnmp32.dll", "SnmpListenEx").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(hEntity, lStatus.toInt(), nUseEntityAddr.toInt()).toUInt()

fun SnmpCancelMsg(session: Long, reqId: Int): UInt = proc(procs, 54, "wsnmp32.dll", "SnmpCancelMsg").toCPointer<CFunction<(Long, Int) -> Int>>()!!(session, reqId).toUInt()

fun SnmpStartupEx(nMajorVersion: CPointer<*>?, nMinorVersion: CPointer<*>?, nLevel: CPointer<*>?, nTranslateMode: CPointer<*>?, nRetransmitMode: CPointer<*>?): UInt = proc(procs, 55, "wsnmp32.dll", "SnmpStartupEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(nMajorVersion), address(nMinorVersion), address(nLevel), address(nTranslateMode), address(nRetransmitMode)).toUInt()

fun SnmpStartupEx(nMajorVersion: CValuesRef<*>?, nMinorVersion: CValuesRef<*>?, nLevel: CValuesRef<*>?, nTranslateMode: CValuesRef<*>?, nRetransmitMode: CValuesRef<*>?): UInt = memScoped { SnmpStartupEx(nMajorVersion?.getPointer(this), nMinorVersion?.getPointer(this), nLevel?.getPointer(this), nTranslateMode?.getPointer(this), nRetransmitMode?.getPointer(this)) }

fun SnmpCleanupEx(): UInt = proc(procs, 56, "wsnmp32.dll", "SnmpCleanupEx").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SnmpStrToEntity(session: Long, string: CPointer<*>?): Long = proc(procs, 57, "wsnmp32.dll", "SnmpStrToEntity").toCPointer<CFunction<(Long, Long) -> Long>>()!!(session, address(string))

fun SnmpStrToEntity(session: Long, string: CValuesRef<*>?): Long = memScoped { SnmpStrToEntity(session, string?.getPointer(this)) }

fun SnmpEntityToStr(entity: Long, size: UInt, string: CPointer<*>?): UInt = proc(procs, 58, "wsnmp32.dll", "SnmpEntityToStr").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(entity, size.toInt(), address(string)).toUInt()

fun SnmpEntityToStr(entity: Long, size: UInt, string: CValuesRef<*>?): UInt = memScoped { SnmpEntityToStr(entity, size, string?.getPointer(this)) }

fun SnmpFreeEntity(entity: Long): UInt = proc(procs, 59, "wsnmp32.dll", "SnmpFreeEntity").toCPointer<CFunction<(Long) -> Int>>()!!(entity).toUInt()

fun SnmpStrToContext(session: Long, string: CPointer<*>?): Long = proc(procs, 60, "wsnmp32.dll", "SnmpStrToContext").toCPointer<CFunction<(Long, Long) -> Long>>()!!(session, address(string))

fun SnmpStrToContext(session: Long, string: CValuesRef<*>?): Long = memScoped { SnmpStrToContext(session, string?.getPointer(this)) }

fun SnmpContextToStr(context: Long, string: CPointer<*>?): UInt = proc(procs, 61, "wsnmp32.dll", "SnmpContextToStr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(context, address(string)).toUInt()

fun SnmpContextToStr(context: Long, string: CValuesRef<*>?): UInt = memScoped { SnmpContextToStr(context, string?.getPointer(this)) }

fun SnmpFreeContext(context: Long): UInt = proc(procs, 62, "wsnmp32.dll", "SnmpFreeContext").toCPointer<CFunction<(Long) -> Int>>()!!(context).toUInt()

fun SnmpSetPort(hEntity: Long, nPort: UInt): UInt = proc(procs, 63, "wsnmp32.dll", "SnmpSetPort").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hEntity, nPort.toInt()).toUInt()

fun SnmpCreatePdu(session: Long, PDU_type: UInt, request_id: Int, error_status: Int, error_index: Int, varbindlist: Long): Long = proc(procs, 64, "wsnmp32.dll", "SnmpCreatePdu").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Long>>()!!(session, PDU_type.toInt(), request_id, error_status, error_index, varbindlist)

fun SnmpGetPduData(PDU: Long, PDU_type: CPointer<*>?, request_id: CPointer<*>?, error_status: CPointer<*>?, error_index: CPointer<*>?, varbindlist: CPointer<*>?): UInt = proc(procs, 65, "wsnmp32.dll", "SnmpGetPduData").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(PDU, address(PDU_type), address(request_id), address(error_status), address(error_index), address(varbindlist)).toUInt()

fun SnmpGetPduData(PDU: Long, PDU_type: CValuesRef<*>?, request_id: CValuesRef<*>?, error_status: CValuesRef<*>?, error_index: CValuesRef<*>?, varbindlist: CValuesRef<*>?): UInt = memScoped { SnmpGetPduData(PDU, PDU_type?.getPointer(this), request_id?.getPointer(this), error_status?.getPointer(this), error_index?.getPointer(this), varbindlist?.getPointer(this)) }

fun SnmpSetPduData(PDU: Long, PDU_type: CPointer<*>?, request_id: CPointer<*>?, non_repeaters: CPointer<*>?, max_repetitions: CPointer<*>?, varbindlist: CPointer<*>?): UInt = proc(procs, 66, "wsnmp32.dll", "SnmpSetPduData").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(PDU, address(PDU_type), address(request_id), address(non_repeaters), address(max_repetitions), address(varbindlist)).toUInt()

fun SnmpSetPduData(PDU: Long, PDU_type: CValuesRef<*>?, request_id: CValuesRef<*>?, non_repeaters: CValuesRef<*>?, max_repetitions: CValuesRef<*>?, varbindlist: CValuesRef<*>?): UInt = memScoped { SnmpSetPduData(PDU, PDU_type?.getPointer(this), request_id?.getPointer(this), non_repeaters?.getPointer(this), max_repetitions?.getPointer(this), varbindlist?.getPointer(this)) }

fun SnmpDuplicatePdu(session: Long, PDU: Long): Long = proc(procs, 67, "wsnmp32.dll", "SnmpDuplicatePdu").toCPointer<CFunction<(Long, Long) -> Long>>()!!(session, PDU)

fun SnmpFreePdu(PDU: Long): UInt = proc(procs, 68, "wsnmp32.dll", "SnmpFreePdu").toCPointer<CFunction<(Long) -> Int>>()!!(PDU).toUInt()

fun SnmpCreateVbl(session: Long, name: CPointer<*>?, value0: CPointer<*>?): Long = proc(procs, 69, "wsnmp32.dll", "SnmpCreateVbl").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(session, address(name), address(value0))

fun SnmpCreateVbl(session: Long, name: CValuesRef<*>?, value0: CValuesRef<*>?): Long = memScoped { SnmpCreateVbl(session, name?.getPointer(this), value0?.getPointer(this)) }

fun SnmpDuplicateVbl(session: Long, vbl: Long): Long = proc(procs, 70, "wsnmp32.dll", "SnmpDuplicateVbl").toCPointer<CFunction<(Long, Long) -> Long>>()!!(session, vbl)

fun SnmpFreeVbl(vbl: Long): UInt = proc(procs, 71, "wsnmp32.dll", "SnmpFreeVbl").toCPointer<CFunction<(Long) -> Int>>()!!(vbl).toUInt()

fun SnmpCountVbl(vbl: Long): UInt = proc(procs, 72, "wsnmp32.dll", "SnmpCountVbl").toCPointer<CFunction<(Long) -> Int>>()!!(vbl).toUInt()

fun SnmpGetVb(vbl: Long, index: UInt, name: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 73, "wsnmp32.dll", "SnmpGetVb").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(vbl, index.toInt(), address(name), address(value0)).toUInt()

fun SnmpGetVb(vbl: Long, index: UInt, name: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { SnmpGetVb(vbl, index, name?.getPointer(this), value0?.getPointer(this)) }

fun SnmpSetVb(vbl: Long, index: UInt, name: CPointer<*>?, value0: CPointer<*>?): UInt = proc(procs, 74, "wsnmp32.dll", "SnmpSetVb").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(vbl, index.toInt(), address(name), address(value0)).toUInt()

fun SnmpSetVb(vbl: Long, index: UInt, name: CValuesRef<*>?, value0: CValuesRef<*>?): UInt = memScoped { SnmpSetVb(vbl, index, name?.getPointer(this), value0?.getPointer(this)) }

fun SnmpDeleteVb(vbl: Long, index: UInt): UInt = proc(procs, 75, "wsnmp32.dll", "SnmpDeleteVb").toCPointer<CFunction<(Long, Int) -> Int>>()!!(vbl, index.toInt()).toUInt()

fun SnmpGetLastError(session: Long): UInt = proc(procs, 76, "wsnmp32.dll", "SnmpGetLastError").toCPointer<CFunction<(Long) -> Int>>()!!(session).toUInt()

fun SnmpStrToOid(string: CPointer<*>?, dstOID: CPointer<*>?): UInt = proc(procs, 77, "wsnmp32.dll", "SnmpStrToOid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(string), address(dstOID)).toUInt()

fun SnmpStrToOid(string: CValuesRef<*>?, dstOID: CValuesRef<*>?): UInt = memScoped { SnmpStrToOid(string?.getPointer(this), dstOID?.getPointer(this)) }

fun SnmpOidToStr(srcOID: CPointer<*>?, size: UInt, string: CPointer<*>?): UInt = proc(procs, 78, "wsnmp32.dll", "SnmpOidToStr").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(srcOID), size.toInt(), address(string)).toUInt()

fun SnmpOidToStr(srcOID: CValuesRef<*>?, size: UInt, string: CValuesRef<*>?): UInt = memScoped { SnmpOidToStr(srcOID?.getPointer(this), size, string?.getPointer(this)) }

fun SnmpOidCopy(srcOID: CPointer<*>?, dstOID: CPointer<*>?): UInt = proc(procs, 79, "wsnmp32.dll", "SnmpOidCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(srcOID), address(dstOID)).toUInt()

fun SnmpOidCopy(srcOID: CValuesRef<*>?, dstOID: CValuesRef<*>?): UInt = memScoped { SnmpOidCopy(srcOID?.getPointer(this), dstOID?.getPointer(this)) }

fun SnmpOidCompare(xOID: CPointer<*>?, yOID: CPointer<*>?, maxlen: UInt, result: CPointer<*>?): UInt = proc(procs, 80, "wsnmp32.dll", "SnmpOidCompare").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(xOID), address(yOID), maxlen.toInt(), address(result)).toUInt()

fun SnmpOidCompare(xOID: CValuesRef<*>?, yOID: CValuesRef<*>?, maxlen: UInt, result: CValuesRef<*>?): UInt = memScoped { SnmpOidCompare(xOID?.getPointer(this), yOID?.getPointer(this), maxlen, result?.getPointer(this)) }

fun SnmpEncodeMsg(session: Long, srcEntity: Long, dstEntity: Long, context: Long, pdu: Long, msgBufDesc: CPointer<*>?): UInt = proc(procs, 81, "wsnmp32.dll", "SnmpEncodeMsg").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(session, srcEntity, dstEntity, context, pdu, address(msgBufDesc)).toUInt()

fun SnmpEncodeMsg(session: Long, srcEntity: Long, dstEntity: Long, context: Long, pdu: Long, msgBufDesc: CValuesRef<*>?): UInt = memScoped { SnmpEncodeMsg(session, srcEntity, dstEntity, context, pdu, msgBufDesc?.getPointer(this)) }

fun SnmpDecodeMsg(session: Long, srcEntity: CPointer<*>?, dstEntity: CPointer<*>?, context: CPointer<*>?, pdu: CPointer<*>?, msgBufDesc: CPointer<*>?): UInt = proc(procs, 82, "wsnmp32.dll", "SnmpDecodeMsg").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(session, address(srcEntity), address(dstEntity), address(context), address(pdu), address(msgBufDesc)).toUInt()

fun SnmpDecodeMsg(session: Long, srcEntity: CValuesRef<*>?, dstEntity: CValuesRef<*>?, context: CValuesRef<*>?, pdu: CValuesRef<*>?, msgBufDesc: CValuesRef<*>?): UInt = memScoped { SnmpDecodeMsg(session, srcEntity?.getPointer(this), dstEntity?.getPointer(this), context?.getPointer(this), pdu?.getPointer(this), msgBufDesc?.getPointer(this)) }

fun SnmpFreeDescriptor(syntax: UInt, descriptor: CPointer<*>?): UInt = proc(procs, 83, "wsnmp32.dll", "SnmpFreeDescriptor").toCPointer<CFunction<(Int, Long) -> Int>>()!!(syntax.toInt(), address(descriptor)).toUInt()

fun SnmpFreeDescriptor(syntax: UInt, descriptor: CValuesRef<*>?): UInt = memScoped { SnmpFreeDescriptor(syntax, descriptor?.getPointer(this)) }

class AsnAny(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _asnValue_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var number: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var unsigned32: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var counter64: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val string: AsnOctetString get() = memberAt(0L)
        val bits: AsnOctetString get() = memberAt(0L)
        val `object`: AsnObjectIdentifier get() = memberAt(0L)
        val sequence: AsnOctetString get() = memberAt(0L)
        val address: AsnOctetString get() = memberAt(0L)
        var counter: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var gauge: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ticks: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val arbitrary: AsnOctetString get() = memberAt(0L)
    }

    var asnType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val asnValue: _asnValue_e__Union get() = memberAt(4L)
}

class AsnObjectIdentifier(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var idLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ids: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class AsnOctetString(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var stream: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dynamic: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias SNMP_API_TRANSLATE_MODE = UInt

const val SNMPAPI_TRANSLATED: UInt = 0x0u

const val SNMPAPI_UNTRANSLATED_V1: UInt = 0x1u

const val SNMPAPI_UNTRANSLATED_V2: UInt = 0x2u

typealias SNMP_ERROR = UInt

const val SNMP_ERROR_NOERROR: UInt = 0x0u

const val SNMP_ERROR_TOOBIG: UInt = 0x1u

const val SNMP_ERROR_NOSUCHNAME: UInt = 0x2u

const val SNMP_ERROR_BADVALUE: UInt = 0x3u

const val SNMP_ERROR_READONLY: UInt = 0x4u

const val SNMP_ERROR_GENERR: UInt = 0x5u

const val SNMP_ERROR_NOACCESS: UInt = 0x6u

const val SNMP_ERROR_WRONGTYPE: UInt = 0x7u

const val SNMP_ERROR_WRONGLENGTH: UInt = 0x8u

const val SNMP_ERROR_WRONGENCODING: UInt = 0x9u

const val SNMP_ERROR_WRONGVALUE: UInt = 0xau

const val SNMP_ERROR_NOCREATION: UInt = 0xbu

const val SNMP_ERROR_INCONSISTENTVALUE: UInt = 0xcu

const val SNMP_ERROR_RESOURCEUNAVAILABLE: UInt = 0xdu

const val SNMP_ERROR_COMMITFAILED: UInt = 0xeu

const val SNMP_ERROR_UNDOFAILED: UInt = 0xfu

const val SNMP_ERROR_AUTHORIZATIONERROR: UInt = 0x10u

const val SNMP_ERROR_NOTWRITABLE: UInt = 0x11u

const val SNMP_ERROR_INCONSISTENTNAME: UInt = 0x12u

typealias SNMP_ERROR_STATUS = UInt

const val SNMP_ERRORSTATUS_NOERROR: UInt = 0x0u

const val SNMP_ERRORSTATUS_TOOBIG: UInt = 0x1u

const val SNMP_ERRORSTATUS_NOSUCHNAME: UInt = 0x2u

const val SNMP_ERRORSTATUS_BADVALUE: UInt = 0x3u

const val SNMP_ERRORSTATUS_READONLY: UInt = 0x4u

const val SNMP_ERRORSTATUS_GENERR: UInt = 0x5u

const val SNMP_ERRORSTATUS_NOACCESS: UInt = 0x6u

const val SNMP_ERRORSTATUS_WRONGTYPE: UInt = 0x7u

const val SNMP_ERRORSTATUS_WRONGLENGTH: UInt = 0x8u

const val SNMP_ERRORSTATUS_WRONGENCODING: UInt = 0x9u

const val SNMP_ERRORSTATUS_WRONGVALUE: UInt = 0xau

const val SNMP_ERRORSTATUS_NOCREATION: UInt = 0xbu

const val SNMP_ERRORSTATUS_INCONSISTENTVALUE: UInt = 0xcu

const val SNMP_ERRORSTATUS_RESOURCEUNAVAILABLE: UInt = 0xdu

const val SNMP_ERRORSTATUS_COMMITFAILED: UInt = 0xeu

const val SNMP_ERRORSTATUS_UNDOFAILED: UInt = 0xfu

const val SNMP_ERRORSTATUS_AUTHORIZATIONERROR: UInt = 0x10u

const val SNMP_ERRORSTATUS_NOTWRITABLE: UInt = 0x11u

const val SNMP_ERRORSTATUS_INCONSISTENTNAME: UInt = 0x12u

typealias SNMP_EXTENSION_REQUEST_TYPE = UInt

const val SNMP_EXTENSION_GET: UInt = 0xa0u

const val SNMP_EXTENSION_GET_NEXT: UInt = 0xa1u

const val SNMP_EXTENSION_SET_TEST: UInt = 0xe0u

const val SNMP_EXTENSION_SET_COMMIT: UInt = 0xa3u

const val SNMP_EXTENSION_SET_UNDO: UInt = 0xe1u

const val SNMP_EXTENSION_SET_CLEANUP: UInt = 0xe2u

typealias SNMP_GENERICTRAP = UInt

const val SNMP_GENERICTRAP_COLDSTART: UInt = 0x0u

const val SNMP_GENERICTRAP_WARMSTART: UInt = 0x1u

const val SNMP_GENERICTRAP_LINKDOWN: UInt = 0x2u

const val SNMP_GENERICTRAP_LINKUP: UInt = 0x3u

const val SNMP_GENERICTRAP_AUTHFAILURE: UInt = 0x4u

const val SNMP_GENERICTRAP_EGPNEIGHLOSS: UInt = 0x5u

const val SNMP_GENERICTRAP_ENTERSPECIFIC: UInt = 0x6u

typealias SNMP_LOG = Int

const val SNMP_LOG_SILENT: Int = 0

const val SNMP_LOG_FATAL: Int = 1

const val SNMP_LOG_ERROR: Int = 2

const val SNMP_LOG_WARNING: Int = 3

const val SNMP_LOG_TRACE: Int = 4

const val SNMP_LOG_VERBOSE: Int = 5

typealias SNMP_OUTPUT_LOG_TYPE = UInt

const val SNMP_OUTPUT_TO_CONSOLE: UInt = 0x1u

const val SNMP_OUTPUT_TO_LOGFILE: UInt = 0x2u

const val SNMP_OUTPUT_TO_DEBUGGER: UInt = 0x8u

typealias SNMP_PDU_TYPE = UInt

const val SNMP_PDU_GET: UInt = 0xa0u

const val SNMP_PDU_GETNEXT: UInt = 0xa1u

const val SNMP_PDU_RESPONSE: UInt = 0xa2u

const val SNMP_PDU_SET: UInt = 0xa3u

const val SNMP_PDU_GETBULK: UInt = 0xa5u

const val SNMP_PDU_TRAP: UInt = 0xa7u

typealias SNMP_STATUS = UInt

const val SNMPAPI_ON: UInt = 0x1u

const val SNMPAPI_OFF: UInt = 0x0u

class SnmpVarBind(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val name: AsnObjectIdentifier get() = memberAt(0L)
    val value: AsnAny get() = memberAt(12L)
}

class SnmpVarBindList(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var list: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var len: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class smiCNTR64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var hipart: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lopart: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class smiOCTETS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class smiOID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class smiVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _value_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var sNumber: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var uNumber: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val hNumber: smiCNTR64 get() = memberAt(0L)
        val string: smiOCTETS get() = memberAt(0L)
        val oid: smiOID get() = memberAt(0L)
        var empty: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var syntax: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val value: _value_e__Union get() = memberAt(8L)
}

class smiVENDORINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(196, 4)

    val vendorName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val vendorContact: CPointer<ByteVar> get() = arrayMemberAt(64L)
    val vendorVersionId: CPointer<ByteVar> get() = arrayMemberAt(128L)
    val vendorVersionDate: CPointer<ByteVar> get() = arrayMemberAt(160L)
    var vendorEnterprise: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
}

