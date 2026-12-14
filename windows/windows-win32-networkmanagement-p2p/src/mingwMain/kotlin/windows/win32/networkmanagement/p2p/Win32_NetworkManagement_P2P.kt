@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.p2p

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(200)

const val NS_PNRPNAME: UInt = 0x26u

const val NS_PNRPCLOUD: UInt = 0x27u

const val PNRPINFO_HINT: UInt = 0x1u

val NS_PROVIDER_PNRPNAME: CValue<GUID> get() = guidOf(0x3fe89cdu, 0x766du, 0x4976u, 0xb9c1bb9bc42c7b4duL)

val NS_PROVIDER_PNRPCLOUD: CValue<GUID> get() = guidOf(0x3fe89ceu, 0x766du, 0x4976u, 0xb9c1bb9bc42c7b4duL)

val SVCID_PNRPCLOUD: CValue<GUID> get() = guidOf(0xc2239ce6u, 0xc0u, 0x4fbfu, 0xbad618139385a49auL)

val SVCID_PNRPNAME_V1: CValue<GUID> get() = guidOf(0xc2239ce5u, 0xc0u, 0x4fbfu, 0xbad618139385a49auL)

val SVCID_PNRPNAME_V2: CValue<GUID> get() = guidOf(0xc2239ce7u, 0xc0u, 0x4fbfu, 0xbad618139385a49auL)

const val PNRP_MAX_ENDPOINT_ADDRESSES: UInt = 0xau

const val WSZ_SCOPE_GLOBAL: String = "GLOBAL"

const val WSZ_SCOPE_SITELOCAL: String = "SITELOCAL"

const val WSZ_SCOPE_LINKLOCAL: String = "LINKLOCAL"

const val PNRP_MAX_EXTENDED_PAYLOAD_BYTES: UInt = 0x1000u

const val PEER_PNRP_ALL_LINK_CLOUDS: String = "PEER_PNRP_ALL_LINKS"

const val WSA_PNRP_ERROR_BASE: UInt = 0x2cecu

const val WSA_PNRP_CLOUD_NOT_FOUND: UInt = 0x2cedu

const val WSA_PNRP_CLOUD_DISABLED: UInt = 0x2ceeu

const val WSA_PNRP_INVALID_IDENTITY: UInt = 0x2cefu

const val WSA_PNRP_TOO_MUCH_LOAD: UInt = 0x2cf0u

const val WSA_PNRP_CLOUD_IS_SEARCH_ONLY: UInt = 0x2cf1u

const val WSA_PNRP_CLIENT_INVALID_COMPARTMENT_ID: UInt = 0x2cf2u

const val WSA_PNRP_DUPLICATE_PEER_NAME: UInt = 0x2cf4u

const val WSA_PNRP_CLOUD_IS_DEAD: UInt = 0x2cf5u

const val PEER_E_CLOUD_NOT_FOUND: Int = -2147013395

const val PEER_E_CLOUD_DISABLED: Int = -2147013394

const val PEER_E_INVALID_IDENTITY: Int = -2147013393

const val PEER_E_TOO_MUCH_LOAD: Int = -2147013392

const val PEER_E_CLOUD_IS_SEARCH_ONLY: Int = -2147013391

const val PEER_E_CLIENT_INVALID_COMPARTMENT_ID: Int = -2147013390

const val PEER_E_DUPLICATE_PEER_NAME: Int = -2147013388

const val PEER_E_CLOUD_IS_DEAD: Int = -2147013387

const val PEER_E_NOT_FOUND: Int = -2147023728

const val PEER_E_DISK_FULL: Int = -2147024784

const val PEER_E_ALREADY_EXISTS: Int = -2147024713

val PEER_GROUP_ROLE_ADMIN: CValue<GUID> get() = guidOf(0x4387127u, 0xaa56u, 0x450au, 0x8ce54f565c6790f4uL)

val PEER_GROUP_ROLE_MEMBER: CValue<GUID> get() = guidOf(0xf12dc4c7u, 0x857u, 0x4ca0u, 0x93fcb1bb19a3d8c2uL)

val PEER_GROUP_ROLE_INVITING_MEMBER: CValue<GUID> get() = guidOf(0x4370fd89u, 0xdc18u, 0x4cfbu, 0x8dbf9853a8a9f905uL)

val PEER_COLLAB_OBJECTID_USER_PICTURE: CValue<GUID> get() = guidOf(0xdd15f41fu, 0xfc4eu, 0x4922u, 0xb0354c06a754d01duL)

const val FACILITY_DRT: UInt = 0x62u

const val DRT_E_TIMEOUT: Int = -2141057023

const val DRT_E_INVALID_KEY_SIZE: Int = -2141057022

const val DRT_E_INVALID_CERT_CHAIN: Int = -2141057020

const val DRT_E_INVALID_MESSAGE: Int = -2141057019

const val DRT_E_NO_MORE: Int = -2141057018

const val DRT_E_INVALID_MAX_ADDRESSES: Int = -2141057017

const val DRT_E_SEARCH_IN_PROGRESS: Int = -2141057016

const val DRT_E_INVALID_KEY: Int = -2141057015

const val DRT_S_RETRY: Int = 6426640

const val DRT_E_INVALID_MAX_ENDPOINTS: Int = -2141057007

const val DRT_E_INVALID_SEARCH_RANGE: Int = -2141057006

const val DRT_E_INVALID_PORT: Int = -2141052928

const val DRT_E_INVALID_TRANSPORT_PROVIDER: Int = -2141052927

const val DRT_E_INVALID_SECURITY_PROVIDER: Int = -2141052926

const val DRT_E_STILL_IN_USE: Int = -2141052925

const val DRT_E_INVALID_BOOTSTRAP_PROVIDER: Int = -2141052924

const val DRT_E_INVALID_ADDRESS: Int = -2141052923

const val DRT_E_INVALID_SCOPE: Int = -2141052922

const val DRT_E_TRANSPORT_SHUTTING_DOWN: Int = -2141052921

const val DRT_E_NO_ADDRESSES_AVAILABLE: Int = -2141052920

const val DRT_E_DUPLICATE_KEY: Int = -2141052919

const val DRT_E_TRANSPORTPROVIDER_IN_USE: Int = -2141052918

const val DRT_E_TRANSPORTPROVIDER_NOT_ATTACHED: Int = -2141052917

const val DRT_E_SECURITYPROVIDER_IN_USE: Int = -2141052916

const val DRT_E_SECURITYPROVIDER_NOT_ATTACHED: Int = -2141052915

const val DRT_E_BOOTSTRAPPROVIDER_IN_USE: Int = -2141052914

const val DRT_E_BOOTSTRAPPROVIDER_NOT_ATTACHED: Int = -2141052913

const val DRT_E_TRANSPORT_ALREADY_BOUND: Int = -2141052671

const val DRT_E_TRANSPORT_NOT_BOUND: Int = -2141052670

const val DRT_E_TRANSPORT_UNEXPECTED: Int = -2141052669

const val DRT_E_TRANSPORT_INVALID_ARGUMENT: Int = -2141052668

const val DRT_E_TRANSPORT_NO_DEST_ADDRESSES: Int = -2141052667

const val DRT_E_TRANSPORT_EXECUTING_CALLBACK: Int = -2141052666

const val DRT_E_TRANSPORT_ALREADY_EXISTS_FOR_SCOPE: Int = -2141052665

const val DRT_E_INVALID_SETTINGS: Int = -2141052664

const val DRT_E_INVALID_SEARCH_INFO: Int = -2141052663

const val DRT_E_FAULTED: Int = -2141052662

const val DRT_E_TRANSPORT_STILL_BOUND: Int = -2141052661

const val DRT_E_INSUFFICIENT_BUFFER: Int = -2141052660

const val DRT_E_INVALID_INSTANCE_PREFIX: Int = -2141052659

const val DRT_E_INVALID_SECURITY_MODE: Int = -2141052658

const val DRT_E_CAPABILITY_MISMATCH: Int = -2141052657

const val DRT_PAYLOAD_REVOKED: UInt = 0x1u

const val DRT_MIN_ROUTING_ADDRESSES: UInt = 0x1u

const val DRT_MAX_ROUTING_ADDRESSES: UInt = 0x14u

const val DRT_MAX_PAYLOAD_SIZE: UInt = 0x1400u

const val DRT_MAX_INSTANCE_PREFIX_LEN: UInt = 0x80u

const val DRT_LINK_LOCAL_ISATAP_SCOPEID: UInt = 0xffffffffu

const val PEERDIST_PUBLICATION_OPTIONS_VERSION_1: Int = 1

const val PEERDIST_PUBLICATION_OPTIONS_VERSION: Int = 2

const val PEERDIST_PUBLICATION_OPTIONS_VERSION_2: Int = 2

const val PEERDIST_READ_TIMEOUT_LOCAL_CACHE_ONLY: UInt = 0x0u

const val PEERDIST_READ_TIMEOUT_DEFAULT: UInt = 0xfffffffeu

fun PeerGraphStartup(wVersionRequested: UShort, pVersionData: CPointer<*>?): Int = proc(procs, 0, "P2PGRAPH.dll", "PeerGraphStartup").toCPointer<CFunction<(Int, Long) -> Int>>()!!(wVersionRequested.toInt(), address(pVersionData))

fun PeerGraphStartup(wVersionRequested: UShort, pVersionData: CValuesRef<*>?): Int = memScoped { PeerGraphStartup(wVersionRequested, pVersionData?.getPointer(this)) }

fun PeerGraphShutdown(): Int = proc(procs, 1, "P2PGRAPH.dll", "PeerGraphShutdown").toCPointer<CFunction<() -> Int>>()!!()

fun PeerGraphFreeData(pvData: CPointer<*>?): Unit = proc(procs, 2, "P2PGRAPH.dll", "PeerGraphFreeData").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pvData))

fun PeerGraphFreeData(pvData: CValuesRef<*>?): Unit = memScoped { PeerGraphFreeData(pvData?.getPointer(this)) }

fun PeerGraphGetItemCount(hPeerEnum: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 3, "P2PGRAPH.dll", "PeerGraphGetItemCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hPeerEnum), address(pCount))

fun PeerGraphGetItemCount(hPeerEnum: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { PeerGraphGetItemCount(hPeerEnum?.getPointer(this), pCount?.getPointer(this)) }

fun PeerGraphGetNextItem(hPeerEnum: CPointer<*>?, pCount: CPointer<*>?, pppvItems: CPointer<*>?): Int = proc(procs, 4, "P2PGRAPH.dll", "PeerGraphGetNextItem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hPeerEnum), address(pCount), address(pppvItems))

fun PeerGraphGetNextItem(hPeerEnum: CValuesRef<*>?, pCount: CValuesRef<*>?, pppvItems: CValuesRef<*>?): Int = memScoped { PeerGraphGetNextItem(hPeerEnum?.getPointer(this), pCount?.getPointer(this), pppvItems?.getPointer(this)) }

fun PeerGraphEndEnumeration(hPeerEnum: CPointer<*>?): Int = proc(procs, 5, "P2PGRAPH.dll", "PeerGraphEndEnumeration").toCPointer<CFunction<(Long) -> Int>>()!!(address(hPeerEnum))

fun PeerGraphEndEnumeration(hPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGraphEndEnumeration(hPeerEnum?.getPointer(this)) }

fun PeerGraphCreate(pGraphProperties: CPointer<*>?, pwzDatabaseName: CPointer<*>?, pSecurityInterface: CPointer<*>?, phGraph: CPointer<*>?): Int = proc(procs, 6, "P2PGRAPH.dll", "PeerGraphCreate").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pGraphProperties), address(pwzDatabaseName), address(pSecurityInterface), address(phGraph))

fun PeerGraphCreate(pGraphProperties: CValuesRef<*>?, pwzDatabaseName: CValuesRef<*>?, pSecurityInterface: CValuesRef<*>?, phGraph: CValuesRef<*>?): Int = memScoped { PeerGraphCreate(pGraphProperties?.getPointer(this), pwzDatabaseName?.getPointer(this), pSecurityInterface?.getPointer(this), phGraph?.getPointer(this)) }

fun PeerGraphOpen(pwzGraphId: CPointer<*>?, pwzPeerId: CPointer<*>?, pwzDatabaseName: CPointer<*>?, pSecurityInterface: CPointer<*>?, cRecordTypeSyncPrecedence: UInt, pRecordTypeSyncPrecedence: CPointer<*>?, phGraph: CPointer<*>?): Int = proc(procs, 7, "P2PGRAPH.dll", "PeerGraphOpen").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pwzGraphId), address(pwzPeerId), address(pwzDatabaseName), address(pSecurityInterface), cRecordTypeSyncPrecedence.toInt(), address(pRecordTypeSyncPrecedence), address(phGraph))

fun PeerGraphOpen(pwzGraphId: CValuesRef<*>?, pwzPeerId: CValuesRef<*>?, pwzDatabaseName: CValuesRef<*>?, pSecurityInterface: CValuesRef<*>?, cRecordTypeSyncPrecedence: UInt, pRecordTypeSyncPrecedence: CValuesRef<*>?, phGraph: CValuesRef<*>?): Int = memScoped { PeerGraphOpen(pwzGraphId?.getPointer(this), pwzPeerId?.getPointer(this), pwzDatabaseName?.getPointer(this), pSecurityInterface?.getPointer(this), cRecordTypeSyncPrecedence, pRecordTypeSyncPrecedence?.getPointer(this), phGraph?.getPointer(this)) }

fun PeerGraphListen(hGraph: CPointer<*>?, dwScope: UInt, dwScopeId: UInt, wPort: UShort): Int = proc(procs, 8, "P2PGRAPH.dll", "PeerGraphListen").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hGraph), dwScope.toInt(), dwScopeId.toInt(), wPort.toInt())

fun PeerGraphListen(hGraph: CValuesRef<*>?, dwScope: UInt, dwScopeId: UInt, wPort: UShort): Int = memScoped { PeerGraphListen(hGraph?.getPointer(this), dwScope, dwScopeId, wPort) }

fun PeerGraphConnect(hGraph: CPointer<*>?, pwzPeerId: CPointer<*>?, pAddress: CPointer<*>?, pullConnectionId: CPointer<*>?): Int = proc(procs, 9, "P2PGRAPH.dll", "PeerGraphConnect").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hGraph), address(pwzPeerId), address(pAddress), address(pullConnectionId))

fun PeerGraphConnect(hGraph: CValuesRef<*>?, pwzPeerId: CValuesRef<*>?, pAddress: CValuesRef<*>?, pullConnectionId: CValuesRef<*>?): Int = memScoped { PeerGraphConnect(hGraph?.getPointer(this), pwzPeerId?.getPointer(this), pAddress?.getPointer(this), pullConnectionId?.getPointer(this)) }

fun PeerGraphClose(hGraph: CPointer<*>?): Int = proc(procs, 10, "P2PGRAPH.dll", "PeerGraphClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hGraph))

fun PeerGraphClose(hGraph: CValuesRef<*>?): Int = memScoped { PeerGraphClose(hGraph?.getPointer(this)) }

fun PeerGraphDelete(pwzGraphId: CPointer<*>?, pwzPeerId: CPointer<*>?, pwzDatabaseName: CPointer<*>?): Int = proc(procs, 11, "P2PGRAPH.dll", "PeerGraphDelete").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwzGraphId), address(pwzPeerId), address(pwzDatabaseName))

fun PeerGraphDelete(pwzGraphId: CValuesRef<*>?, pwzPeerId: CValuesRef<*>?, pwzDatabaseName: CValuesRef<*>?): Int = memScoped { PeerGraphDelete(pwzGraphId?.getPointer(this), pwzPeerId?.getPointer(this), pwzDatabaseName?.getPointer(this)) }

fun PeerGraphGetStatus(hGraph: CPointer<*>?, pdwStatus: CPointer<*>?): Int = proc(procs, 12, "P2PGRAPH.dll", "PeerGraphGetStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(pdwStatus))

fun PeerGraphGetStatus(hGraph: CValuesRef<*>?, pdwStatus: CValuesRef<*>?): Int = memScoped { PeerGraphGetStatus(hGraph?.getPointer(this), pdwStatus?.getPointer(this)) }

fun PeerGraphGetProperties(hGraph: CPointer<*>?, ppGraphProperties: CPointer<*>?): Int = proc(procs, 13, "P2PGRAPH.dll", "PeerGraphGetProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(ppGraphProperties))

fun PeerGraphGetProperties(hGraph: CValuesRef<*>?, ppGraphProperties: CValuesRef<*>?): Int = memScoped { PeerGraphGetProperties(hGraph?.getPointer(this), ppGraphProperties?.getPointer(this)) }

fun PeerGraphSetProperties(hGraph: CPointer<*>?, pGraphProperties: CPointer<*>?): Int = proc(procs, 14, "P2PGRAPH.dll", "PeerGraphSetProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(pGraphProperties))

fun PeerGraphSetProperties(hGraph: CValuesRef<*>?, pGraphProperties: CValuesRef<*>?): Int = memScoped { PeerGraphSetProperties(hGraph?.getPointer(this), pGraphProperties?.getPointer(this)) }

fun PeerGraphRegisterEvent(hGraph: CPointer<*>?, hEvent: CPointer<*>?, cEventRegistrations: UInt, pEventRegistrations: CPointer<*>?, phPeerEvent: CPointer<*>?): Int = proc(procs, 15, "P2PGRAPH.dll", "PeerGraphRegisterEvent").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hGraph), address(hEvent), cEventRegistrations.toInt(), address(pEventRegistrations), address(phPeerEvent))

fun PeerGraphRegisterEvent(hGraph: CValuesRef<*>?, hEvent: CValuesRef<*>?, cEventRegistrations: UInt, pEventRegistrations: CValuesRef<*>?, phPeerEvent: CValuesRef<*>?): Int = memScoped { PeerGraphRegisterEvent(hGraph?.getPointer(this), hEvent?.getPointer(this), cEventRegistrations, pEventRegistrations?.getPointer(this), phPeerEvent?.getPointer(this)) }

fun PeerGraphUnregisterEvent(hPeerEvent: CPointer<*>?): Int = proc(procs, 16, "P2PGRAPH.dll", "PeerGraphUnregisterEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hPeerEvent))

fun PeerGraphUnregisterEvent(hPeerEvent: CValuesRef<*>?): Int = memScoped { PeerGraphUnregisterEvent(hPeerEvent?.getPointer(this)) }

fun PeerGraphGetEventData(hPeerEvent: CPointer<*>?, ppEventData: CPointer<*>?): Int = proc(procs, 17, "P2PGRAPH.dll", "PeerGraphGetEventData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hPeerEvent), address(ppEventData))

fun PeerGraphGetEventData(hPeerEvent: CValuesRef<*>?, ppEventData: CValuesRef<*>?): Int = memScoped { PeerGraphGetEventData(hPeerEvent?.getPointer(this), ppEventData?.getPointer(this)) }

fun PeerGraphGetRecord(hGraph: CPointer<*>?, pRecordId: CPointer<*>?, ppRecord: CPointer<*>?): Int = proc(procs, 18, "P2PGRAPH.dll", "PeerGraphGetRecord").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), address(pRecordId), address(ppRecord))

fun PeerGraphGetRecord(hGraph: CValuesRef<*>?, pRecordId: CValuesRef<*>?, ppRecord: CValuesRef<*>?): Int = memScoped { PeerGraphGetRecord(hGraph?.getPointer(this), pRecordId?.getPointer(this), ppRecord?.getPointer(this)) }

fun PeerGraphAddRecord(hGraph: CPointer<*>?, pRecord: CPointer<*>?, pRecordId: CPointer<*>?): Int = proc(procs, 19, "P2PGRAPH.dll", "PeerGraphAddRecord").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), address(pRecord), address(pRecordId))

fun PeerGraphAddRecord(hGraph: CValuesRef<*>?, pRecord: CValuesRef<*>?, pRecordId: CValuesRef<*>?): Int = memScoped { PeerGraphAddRecord(hGraph?.getPointer(this), pRecord?.getPointer(this), pRecordId?.getPointer(this)) }

fun PeerGraphUpdateRecord(hGraph: CPointer<*>?, pRecord: CPointer<*>?): Int = proc(procs, 20, "P2PGRAPH.dll", "PeerGraphUpdateRecord").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(pRecord))

fun PeerGraphUpdateRecord(hGraph: CValuesRef<*>?, pRecord: CValuesRef<*>?): Int = memScoped { PeerGraphUpdateRecord(hGraph?.getPointer(this), pRecord?.getPointer(this)) }

fun PeerGraphDeleteRecord(hGraph: CPointer<*>?, pRecordId: CPointer<*>?, fLocal: Int): Int = proc(procs, 21, "P2PGRAPH.dll", "PeerGraphDeleteRecord").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hGraph), address(pRecordId), fLocal)

fun PeerGraphDeleteRecord(hGraph: CValuesRef<*>?, pRecordId: CValuesRef<*>?, fLocal: Int): Int = memScoped { PeerGraphDeleteRecord(hGraph?.getPointer(this), pRecordId?.getPointer(this), fLocal) }

fun PeerGraphEnumRecords(hGraph: CPointer<*>?, pRecordType: CPointer<*>?, pwzPeerId: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 22, "P2PGRAPH.dll", "PeerGraphEnumRecords").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hGraph), address(pRecordType), address(pwzPeerId), address(phPeerEnum))

fun PeerGraphEnumRecords(hGraph: CValuesRef<*>?, pRecordType: CValuesRef<*>?, pwzPeerId: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGraphEnumRecords(hGraph?.getPointer(this), pRecordType?.getPointer(this), pwzPeerId?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerGraphSearchRecords(hGraph: CPointer<*>?, pwzCriteria: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 23, "P2PGRAPH.dll", "PeerGraphSearchRecords").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), address(pwzCriteria), address(phPeerEnum))

fun PeerGraphSearchRecords(hGraph: CValuesRef<*>?, pwzCriteria: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGraphSearchRecords(hGraph?.getPointer(this), pwzCriteria?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerGraphExportDatabase(hGraph: CPointer<*>?, pwzFilePath: CPointer<*>?): Int = proc(procs, 24, "P2PGRAPH.dll", "PeerGraphExportDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(pwzFilePath))

fun PeerGraphExportDatabase(hGraph: CValuesRef<*>?, pwzFilePath: CValuesRef<*>?): Int = memScoped { PeerGraphExportDatabase(hGraph?.getPointer(this), pwzFilePath?.getPointer(this)) }

fun PeerGraphImportDatabase(hGraph: CPointer<*>?, pwzFilePath: CPointer<*>?): Int = proc(procs, 25, "P2PGRAPH.dll", "PeerGraphImportDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(pwzFilePath))

fun PeerGraphImportDatabase(hGraph: CValuesRef<*>?, pwzFilePath: CValuesRef<*>?): Int = memScoped { PeerGraphImportDatabase(hGraph?.getPointer(this), pwzFilePath?.getPointer(this)) }

fun PeerGraphValidateDeferredRecords(hGraph: CPointer<*>?, cRecordIds: UInt, pRecordIds: CPointer<*>?): Int = proc(procs, 26, "P2PGRAPH.dll", "PeerGraphValidateDeferredRecords").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGraph), cRecordIds.toInt(), address(pRecordIds))

fun PeerGraphValidateDeferredRecords(hGraph: CValuesRef<*>?, cRecordIds: UInt, pRecordIds: CValuesRef<*>?): Int = memScoped { PeerGraphValidateDeferredRecords(hGraph?.getPointer(this), cRecordIds, pRecordIds?.getPointer(this)) }

fun PeerGraphOpenDirectConnection(hGraph: CPointer<*>?, pwzPeerId: CPointer<*>?, pAddress: CPointer<*>?, pullConnectionId: CPointer<*>?): Int = proc(procs, 27, "P2PGRAPH.dll", "PeerGraphOpenDirectConnection").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hGraph), address(pwzPeerId), address(pAddress), address(pullConnectionId))

fun PeerGraphOpenDirectConnection(hGraph: CValuesRef<*>?, pwzPeerId: CValuesRef<*>?, pAddress: CValuesRef<*>?, pullConnectionId: CValuesRef<*>?): Int = memScoped { PeerGraphOpenDirectConnection(hGraph?.getPointer(this), pwzPeerId?.getPointer(this), pAddress?.getPointer(this), pullConnectionId?.getPointer(this)) }

fun PeerGraphSendData(hGraph: CPointer<*>?, ullConnectionId: ULong, pType: CPointer<*>?, cbData: UInt, pvData: CPointer<*>?): Int = proc(procs, 28, "P2PGRAPH.dll", "PeerGraphSendData").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hGraph), ullConnectionId.toLong(), address(pType), cbData.toInt(), address(pvData))

fun PeerGraphSendData(hGraph: CValuesRef<*>?, ullConnectionId: ULong, pType: CValuesRef<*>?, cbData: UInt, pvData: CValuesRef<*>?): Int = memScoped { PeerGraphSendData(hGraph?.getPointer(this), ullConnectionId, pType?.getPointer(this), cbData, pvData?.getPointer(this)) }

fun PeerGraphCloseDirectConnection(hGraph: CPointer<*>?, ullConnectionId: ULong): Int = proc(procs, 29, "P2PGRAPH.dll", "PeerGraphCloseDirectConnection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), ullConnectionId.toLong())

fun PeerGraphCloseDirectConnection(hGraph: CValuesRef<*>?, ullConnectionId: ULong): Int = memScoped { PeerGraphCloseDirectConnection(hGraph?.getPointer(this), ullConnectionId) }

fun PeerGraphEnumConnections(hGraph: CPointer<*>?, dwFlags: UInt, phPeerEnum: CPointer<*>?): Int = proc(procs, 30, "P2PGRAPH.dll", "PeerGraphEnumConnections").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGraph), dwFlags.toInt(), address(phPeerEnum))

fun PeerGraphEnumConnections(hGraph: CValuesRef<*>?, dwFlags: UInt, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGraphEnumConnections(hGraph?.getPointer(this), dwFlags, phPeerEnum?.getPointer(this)) }

fun PeerGraphEnumNodes(hGraph: CPointer<*>?, pwzPeerId: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 31, "P2PGRAPH.dll", "PeerGraphEnumNodes").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), address(pwzPeerId), address(phPeerEnum))

fun PeerGraphEnumNodes(hGraph: CValuesRef<*>?, pwzPeerId: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGraphEnumNodes(hGraph?.getPointer(this), pwzPeerId?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerGraphSetPresence(hGraph: CPointer<*>?, fPresent: Int): Int = proc(procs, 32, "P2PGRAPH.dll", "PeerGraphSetPresence").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hGraph), fPresent)

fun PeerGraphSetPresence(hGraph: CValuesRef<*>?, fPresent: Int): Int = memScoped { PeerGraphSetPresence(hGraph?.getPointer(this), fPresent) }

fun PeerGraphGetNodeInfo(hGraph: CPointer<*>?, ullNodeId: ULong, ppNodeInfo: CPointer<*>?): Int = proc(procs, 33, "P2PGRAPH.dll", "PeerGraphGetNodeInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), ullNodeId.toLong(), address(ppNodeInfo))

fun PeerGraphGetNodeInfo(hGraph: CValuesRef<*>?, ullNodeId: ULong, ppNodeInfo: CValuesRef<*>?): Int = memScoped { PeerGraphGetNodeInfo(hGraph?.getPointer(this), ullNodeId, ppNodeInfo?.getPointer(this)) }

fun PeerGraphSetNodeAttributes(hGraph: CPointer<*>?, pwzAttributes: CPointer<*>?): Int = proc(procs, 34, "P2PGRAPH.dll", "PeerGraphSetNodeAttributes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGraph), address(pwzAttributes))

fun PeerGraphSetNodeAttributes(hGraph: CValuesRef<*>?, pwzAttributes: CValuesRef<*>?): Int = memScoped { PeerGraphSetNodeAttributes(hGraph?.getPointer(this), pwzAttributes?.getPointer(this)) }

fun PeerGraphPeerTimeToUniversalTime(hGraph: CPointer<*>?, pftPeerTime: CPointer<*>?, pftUniversalTime: CPointer<*>?): Int = proc(procs, 35, "P2PGRAPH.dll", "PeerGraphPeerTimeToUniversalTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), address(pftPeerTime), address(pftUniversalTime))

fun PeerGraphPeerTimeToUniversalTime(hGraph: CValuesRef<*>?, pftPeerTime: CValuesRef<*>?, pftUniversalTime: CValuesRef<*>?): Int = memScoped { PeerGraphPeerTimeToUniversalTime(hGraph?.getPointer(this), pftPeerTime?.getPointer(this), pftUniversalTime?.getPointer(this)) }

fun PeerGraphUniversalTimeToPeerTime(hGraph: CPointer<*>?, pftUniversalTime: CPointer<*>?, pftPeerTime: CPointer<*>?): Int = proc(procs, 36, "P2PGRAPH.dll", "PeerGraphUniversalTimeToPeerTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGraph), address(pftUniversalTime), address(pftPeerTime))

fun PeerGraphUniversalTimeToPeerTime(hGraph: CValuesRef<*>?, pftUniversalTime: CValuesRef<*>?, pftPeerTime: CValuesRef<*>?): Int = memScoped { PeerGraphUniversalTimeToPeerTime(hGraph?.getPointer(this), pftUniversalTime?.getPointer(this), pftPeerTime?.getPointer(this)) }

fun PeerFreeData(pvData: CPointer<*>?): Unit = proc(procs, 37, "P2P.dll", "PeerFreeData").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pvData))

fun PeerFreeData(pvData: CValuesRef<*>?): Unit = memScoped { PeerFreeData(pvData?.getPointer(this)) }

fun PeerGetItemCount(hPeerEnum: CPointer<*>?, pCount: CPointer<*>?): Int = proc(procs, 38, "P2P.dll", "PeerGetItemCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hPeerEnum), address(pCount))

fun PeerGetItemCount(hPeerEnum: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { PeerGetItemCount(hPeerEnum?.getPointer(this), pCount?.getPointer(this)) }

fun PeerGetNextItem(hPeerEnum: CPointer<*>?, pCount: CPointer<*>?, pppvItems: CPointer<*>?): Int = proc(procs, 39, "P2P.dll", "PeerGetNextItem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hPeerEnum), address(pCount), address(pppvItems))

fun PeerGetNextItem(hPeerEnum: CValuesRef<*>?, pCount: CValuesRef<*>?, pppvItems: CValuesRef<*>?): Int = memScoped { PeerGetNextItem(hPeerEnum?.getPointer(this), pCount?.getPointer(this), pppvItems?.getPointer(this)) }

fun PeerEndEnumeration(hPeerEnum: CPointer<*>?): Int = proc(procs, 40, "P2P.dll", "PeerEndEnumeration").toCPointer<CFunction<(Long) -> Int>>()!!(address(hPeerEnum))

fun PeerEndEnumeration(hPeerEnum: CValuesRef<*>?): Int = memScoped { PeerEndEnumeration(hPeerEnum?.getPointer(this)) }

fun PeerGroupStartup(wVersionRequested: UShort, pVersionData: CPointer<*>?): Int = proc(procs, 41, "P2P.dll", "PeerGroupStartup").toCPointer<CFunction<(Int, Long) -> Int>>()!!(wVersionRequested.toInt(), address(pVersionData))

fun PeerGroupStartup(wVersionRequested: UShort, pVersionData: CValuesRef<*>?): Int = memScoped { PeerGroupStartup(wVersionRequested, pVersionData?.getPointer(this)) }

fun PeerGroupShutdown(): Int = proc(procs, 42, "P2P.dll", "PeerGroupShutdown").toCPointer<CFunction<() -> Int>>()!!()

fun PeerGroupCreate(pProperties: CPointer<*>?, phGroup: CPointer<*>?): Int = proc(procs, 43, "P2P.dll", "PeerGroupCreate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pProperties), address(phGroup))

fun PeerGroupCreate(pProperties: CValuesRef<*>?, phGroup: CValuesRef<*>?): Int = memScoped { PeerGroupCreate(pProperties?.getPointer(this), phGroup?.getPointer(this)) }

fun PeerGroupOpen(pwzIdentity: CPointer<*>?, pwzGroupPeerName: CPointer<*>?, pwzCloud: CPointer<*>?, phGroup: CPointer<*>?): Int = proc(procs, 44, "P2P.dll", "PeerGroupOpen").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzGroupPeerName), address(pwzCloud), address(phGroup))

fun PeerGroupOpen(pwzIdentity: CValuesRef<*>?, pwzGroupPeerName: CValuesRef<*>?, pwzCloud: CValuesRef<*>?, phGroup: CValuesRef<*>?): Int = memScoped { PeerGroupOpen(pwzIdentity?.getPointer(this), pwzGroupPeerName?.getPointer(this), pwzCloud?.getPointer(this), phGroup?.getPointer(this)) }

fun PeerGroupJoin(pwzIdentity: CPointer<*>?, pwzInvitation: CPointer<*>?, pwzCloud: CPointer<*>?, phGroup: CPointer<*>?): Int = proc(procs, 45, "P2P.dll", "PeerGroupJoin").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzInvitation), address(pwzCloud), address(phGroup))

fun PeerGroupJoin(pwzIdentity: CValuesRef<*>?, pwzInvitation: CValuesRef<*>?, pwzCloud: CValuesRef<*>?, phGroup: CValuesRef<*>?): Int = memScoped { PeerGroupJoin(pwzIdentity?.getPointer(this), pwzInvitation?.getPointer(this), pwzCloud?.getPointer(this), phGroup?.getPointer(this)) }

fun PeerGroupPasswordJoin(pwzIdentity: CPointer<*>?, pwzInvitation: CPointer<*>?, pwzPassword: CPointer<*>?, pwzCloud: CPointer<*>?, phGroup: CPointer<*>?): Int = proc(procs, 46, "P2P.dll", "PeerGroupPasswordJoin").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzInvitation), address(pwzPassword), address(pwzCloud), address(phGroup))

fun PeerGroupPasswordJoin(pwzIdentity: CValuesRef<*>?, pwzInvitation: CValuesRef<*>?, pwzPassword: CValuesRef<*>?, pwzCloud: CValuesRef<*>?, phGroup: CValuesRef<*>?): Int = memScoped { PeerGroupPasswordJoin(pwzIdentity?.getPointer(this), pwzInvitation?.getPointer(this), pwzPassword?.getPointer(this), pwzCloud?.getPointer(this), phGroup?.getPointer(this)) }

fun PeerGroupConnect(hGroup: CPointer<*>?): Int = proc(procs, 47, "P2P.dll", "PeerGroupConnect").toCPointer<CFunction<(Long) -> Int>>()!!(address(hGroup))

fun PeerGroupConnect(hGroup: CValuesRef<*>?): Int = memScoped { PeerGroupConnect(hGroup?.getPointer(this)) }

fun PeerGroupConnectByAddress(hGroup: CPointer<*>?, cAddresses: UInt, pAddresses: CPointer<*>?): Int = proc(procs, 48, "P2P.dll", "PeerGroupConnectByAddress").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGroup), cAddresses.toInt(), address(pAddresses))

fun PeerGroupConnectByAddress(hGroup: CValuesRef<*>?, cAddresses: UInt, pAddresses: CValuesRef<*>?): Int = memScoped { PeerGroupConnectByAddress(hGroup?.getPointer(this), cAddresses, pAddresses?.getPointer(this)) }

fun PeerGroupClose(hGroup: CPointer<*>?): Int = proc(procs, 49, "P2P.dll", "PeerGroupClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hGroup))

fun PeerGroupClose(hGroup: CValuesRef<*>?): Int = memScoped { PeerGroupClose(hGroup?.getPointer(this)) }

fun PeerGroupDelete(pwzIdentity: CPointer<*>?, pwzGroupPeerName: CPointer<*>?): Int = proc(procs, 50, "P2P.dll", "PeerGroupDelete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzGroupPeerName))

fun PeerGroupDelete(pwzIdentity: CValuesRef<*>?, pwzGroupPeerName: CValuesRef<*>?): Int = memScoped { PeerGroupDelete(pwzIdentity?.getPointer(this), pwzGroupPeerName?.getPointer(this)) }

fun PeerGroupCreateInvitation(hGroup: CPointer<*>?, pwzIdentityInfo: CPointer<*>?, pftExpiration: CPointer<*>?, cRoles: UInt, pRoles: CPointer<*>?, ppwzInvitation: CPointer<*>?): Int = proc(procs, 51, "P2P.dll", "PeerGroupCreateInvitation").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hGroup), address(pwzIdentityInfo), address(pftExpiration), cRoles.toInt(), address(pRoles), address(ppwzInvitation))

fun PeerGroupCreateInvitation(hGroup: CValuesRef<*>?, pwzIdentityInfo: CValuesRef<*>?, pftExpiration: CValuesRef<*>?, cRoles: UInt, pRoles: CValuesRef<*>?, ppwzInvitation: CValuesRef<*>?): Int = memScoped { PeerGroupCreateInvitation(hGroup?.getPointer(this), pwzIdentityInfo?.getPointer(this), pftExpiration?.getPointer(this), cRoles, pRoles?.getPointer(this), ppwzInvitation?.getPointer(this)) }

fun PeerGroupCreatePasswordInvitation(hGroup: CPointer<*>?, ppwzInvitation: CPointer<*>?): Int = proc(procs, 52, "P2P.dll", "PeerGroupCreatePasswordInvitation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(ppwzInvitation))

fun PeerGroupCreatePasswordInvitation(hGroup: CValuesRef<*>?, ppwzInvitation: CValuesRef<*>?): Int = memScoped { PeerGroupCreatePasswordInvitation(hGroup?.getPointer(this), ppwzInvitation?.getPointer(this)) }

fun PeerGroupParseInvitation(pwzInvitation: CPointer<*>?, ppInvitationInfo: CPointer<*>?): Int = proc(procs, 53, "P2P.dll", "PeerGroupParseInvitation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzInvitation), address(ppInvitationInfo))

fun PeerGroupParseInvitation(pwzInvitation: CValuesRef<*>?, ppInvitationInfo: CValuesRef<*>?): Int = memScoped { PeerGroupParseInvitation(pwzInvitation?.getPointer(this), ppInvitationInfo?.getPointer(this)) }

fun PeerGroupGetStatus(hGroup: CPointer<*>?, pdwStatus: CPointer<*>?): Int = proc(procs, 54, "P2P.dll", "PeerGroupGetStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(pdwStatus))

fun PeerGroupGetStatus(hGroup: CValuesRef<*>?, pdwStatus: CValuesRef<*>?): Int = memScoped { PeerGroupGetStatus(hGroup?.getPointer(this), pdwStatus?.getPointer(this)) }

fun PeerGroupGetProperties(hGroup: CPointer<*>?, ppProperties: CPointer<*>?): Int = proc(procs, 55, "P2P.dll", "PeerGroupGetProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(ppProperties))

fun PeerGroupGetProperties(hGroup: CValuesRef<*>?, ppProperties: CValuesRef<*>?): Int = memScoped { PeerGroupGetProperties(hGroup?.getPointer(this), ppProperties?.getPointer(this)) }

fun PeerGroupSetProperties(hGroup: CPointer<*>?, pProperties: CPointer<*>?): Int = proc(procs, 56, "P2P.dll", "PeerGroupSetProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(pProperties))

fun PeerGroupSetProperties(hGroup: CValuesRef<*>?, pProperties: CValuesRef<*>?): Int = memScoped { PeerGroupSetProperties(hGroup?.getPointer(this), pProperties?.getPointer(this)) }

fun PeerGroupEnumMembers(hGroup: CPointer<*>?, dwFlags: UInt, pwzIdentity: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 57, "P2P.dll", "PeerGroupEnumMembers").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hGroup), dwFlags.toInt(), address(pwzIdentity), address(phPeerEnum))

fun PeerGroupEnumMembers(hGroup: CValuesRef<*>?, dwFlags: UInt, pwzIdentity: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGroupEnumMembers(hGroup?.getPointer(this), dwFlags, pwzIdentity?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerGroupOpenDirectConnection(hGroup: CPointer<*>?, pwzIdentity: CPointer<*>?, pAddress: CPointer<*>?, pullConnectionId: CPointer<*>?): Int = proc(procs, 58, "P2P.dll", "PeerGroupOpenDirectConnection").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hGroup), address(pwzIdentity), address(pAddress), address(pullConnectionId))

fun PeerGroupOpenDirectConnection(hGroup: CValuesRef<*>?, pwzIdentity: CValuesRef<*>?, pAddress: CValuesRef<*>?, pullConnectionId: CValuesRef<*>?): Int = memScoped { PeerGroupOpenDirectConnection(hGroup?.getPointer(this), pwzIdentity?.getPointer(this), pAddress?.getPointer(this), pullConnectionId?.getPointer(this)) }

fun PeerGroupCloseDirectConnection(hGroup: CPointer<*>?, ullConnectionId: ULong): Int = proc(procs, 59, "P2P.dll", "PeerGroupCloseDirectConnection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), ullConnectionId.toLong())

fun PeerGroupCloseDirectConnection(hGroup: CValuesRef<*>?, ullConnectionId: ULong): Int = memScoped { PeerGroupCloseDirectConnection(hGroup?.getPointer(this), ullConnectionId) }

fun PeerGroupEnumConnections(hGroup: CPointer<*>?, dwFlags: UInt, phPeerEnum: CPointer<*>?): Int = proc(procs, 60, "P2P.dll", "PeerGroupEnumConnections").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hGroup), dwFlags.toInt(), address(phPeerEnum))

fun PeerGroupEnumConnections(hGroup: CValuesRef<*>?, dwFlags: UInt, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGroupEnumConnections(hGroup?.getPointer(this), dwFlags, phPeerEnum?.getPointer(this)) }

fun PeerGroupSendData(hGroup: CPointer<*>?, ullConnectionId: ULong, pType: CPointer<*>?, cbData: UInt, pvData: CPointer<*>?): Int = proc(procs, 61, "P2P.dll", "PeerGroupSendData").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hGroup), ullConnectionId.toLong(), address(pType), cbData.toInt(), address(pvData))

fun PeerGroupSendData(hGroup: CValuesRef<*>?, ullConnectionId: ULong, pType: CValuesRef<*>?, cbData: UInt, pvData: CValuesRef<*>?): Int = memScoped { PeerGroupSendData(hGroup?.getPointer(this), ullConnectionId, pType?.getPointer(this), cbData, pvData?.getPointer(this)) }

fun PeerGroupRegisterEvent(hGroup: CPointer<*>?, hEvent: CPointer<*>?, cEventRegistration: UInt, pEventRegistrations: CPointer<*>?, phPeerEvent: CPointer<*>?): Int = proc(procs, 62, "P2P.dll", "PeerGroupRegisterEvent").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hGroup), address(hEvent), cEventRegistration.toInt(), address(pEventRegistrations), address(phPeerEvent))

fun PeerGroupRegisterEvent(hGroup: CValuesRef<*>?, hEvent: CValuesRef<*>?, cEventRegistration: UInt, pEventRegistrations: CValuesRef<*>?, phPeerEvent: CValuesRef<*>?): Int = memScoped { PeerGroupRegisterEvent(hGroup?.getPointer(this), hEvent?.getPointer(this), cEventRegistration, pEventRegistrations?.getPointer(this), phPeerEvent?.getPointer(this)) }

fun PeerGroupUnregisterEvent(hPeerEvent: CPointer<*>?): Int = proc(procs, 63, "P2P.dll", "PeerGroupUnregisterEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hPeerEvent))

fun PeerGroupUnregisterEvent(hPeerEvent: CValuesRef<*>?): Int = memScoped { PeerGroupUnregisterEvent(hPeerEvent?.getPointer(this)) }

fun PeerGroupGetEventData(hPeerEvent: CPointer<*>?, ppEventData: CPointer<*>?): Int = proc(procs, 64, "P2P.dll", "PeerGroupGetEventData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hPeerEvent), address(ppEventData))

fun PeerGroupGetEventData(hPeerEvent: CValuesRef<*>?, ppEventData: CValuesRef<*>?): Int = memScoped { PeerGroupGetEventData(hPeerEvent?.getPointer(this), ppEventData?.getPointer(this)) }

fun PeerGroupGetRecord(hGroup: CPointer<*>?, pRecordId: CPointer<*>?, ppRecord: CPointer<*>?): Int = proc(procs, 65, "P2P.dll", "PeerGroupGetRecord").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pRecordId), address(ppRecord))

fun PeerGroupGetRecord(hGroup: CValuesRef<*>?, pRecordId: CValuesRef<*>?, ppRecord: CValuesRef<*>?): Int = memScoped { PeerGroupGetRecord(hGroup?.getPointer(this), pRecordId?.getPointer(this), ppRecord?.getPointer(this)) }

fun PeerGroupAddRecord(hGroup: CPointer<*>?, pRecord: CPointer<*>?, pRecordId: CPointer<*>?): Int = proc(procs, 66, "P2P.dll", "PeerGroupAddRecord").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pRecord), address(pRecordId))

fun PeerGroupAddRecord(hGroup: CValuesRef<*>?, pRecord: CValuesRef<*>?, pRecordId: CValuesRef<*>?): Int = memScoped { PeerGroupAddRecord(hGroup?.getPointer(this), pRecord?.getPointer(this), pRecordId?.getPointer(this)) }

fun PeerGroupUpdateRecord(hGroup: CPointer<*>?, pRecord: CPointer<*>?): Int = proc(procs, 67, "P2P.dll", "PeerGroupUpdateRecord").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(pRecord))

fun PeerGroupUpdateRecord(hGroup: CValuesRef<*>?, pRecord: CValuesRef<*>?): Int = memScoped { PeerGroupUpdateRecord(hGroup?.getPointer(this), pRecord?.getPointer(this)) }

fun PeerGroupDeleteRecord(hGroup: CPointer<*>?, pRecordId: CPointer<*>?): Int = proc(procs, 68, "P2P.dll", "PeerGroupDeleteRecord").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(pRecordId))

fun PeerGroupDeleteRecord(hGroup: CValuesRef<*>?, pRecordId: CValuesRef<*>?): Int = memScoped { PeerGroupDeleteRecord(hGroup?.getPointer(this), pRecordId?.getPointer(this)) }

fun PeerGroupEnumRecords(hGroup: CPointer<*>?, pRecordType: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 69, "P2P.dll", "PeerGroupEnumRecords").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pRecordType), address(phPeerEnum))

fun PeerGroupEnumRecords(hGroup: CValuesRef<*>?, pRecordType: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGroupEnumRecords(hGroup?.getPointer(this), pRecordType?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerGroupSearchRecords(hGroup: CPointer<*>?, pwzCriteria: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 70, "P2P.dll", "PeerGroupSearchRecords").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pwzCriteria), address(phPeerEnum))

fun PeerGroupSearchRecords(hGroup: CValuesRef<*>?, pwzCriteria: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerGroupSearchRecords(hGroup?.getPointer(this), pwzCriteria?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerGroupExportDatabase(hGroup: CPointer<*>?, pwzFilePath: CPointer<*>?): Int = proc(procs, 71, "P2P.dll", "PeerGroupExportDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(pwzFilePath))

fun PeerGroupExportDatabase(hGroup: CValuesRef<*>?, pwzFilePath: CValuesRef<*>?): Int = memScoped { PeerGroupExportDatabase(hGroup?.getPointer(this), pwzFilePath?.getPointer(this)) }

fun PeerGroupImportDatabase(hGroup: CPointer<*>?, pwzFilePath: CPointer<*>?): Int = proc(procs, 72, "P2P.dll", "PeerGroupImportDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(pwzFilePath))

fun PeerGroupImportDatabase(hGroup: CValuesRef<*>?, pwzFilePath: CValuesRef<*>?): Int = memScoped { PeerGroupImportDatabase(hGroup?.getPointer(this), pwzFilePath?.getPointer(this)) }

fun PeerGroupIssueCredentials(hGroup: CPointer<*>?, pwzSubjectIdentity: CPointer<*>?, pCredentialInfo: CPointer<*>?, dwFlags: UInt, ppwzInvitation: CPointer<*>?): Int = proc(procs, 73, "P2P.dll", "PeerGroupIssueCredentials").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hGroup), address(pwzSubjectIdentity), address(pCredentialInfo), dwFlags.toInt(), address(ppwzInvitation))

fun PeerGroupIssueCredentials(hGroup: CValuesRef<*>?, pwzSubjectIdentity: CValuesRef<*>?, pCredentialInfo: CValuesRef<*>?, dwFlags: UInt, ppwzInvitation: CValuesRef<*>?): Int = memScoped { PeerGroupIssueCredentials(hGroup?.getPointer(this), pwzSubjectIdentity?.getPointer(this), pCredentialInfo?.getPointer(this), dwFlags, ppwzInvitation?.getPointer(this)) }

fun PeerGroupExportConfig(hGroup: CPointer<*>?, pwzPassword: CPointer<*>?, ppwzXML: CPointer<*>?): Int = proc(procs, 74, "P2P.dll", "PeerGroupExportConfig").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pwzPassword), address(ppwzXML))

fun PeerGroupExportConfig(hGroup: CValuesRef<*>?, pwzPassword: CValuesRef<*>?, ppwzXML: CValuesRef<*>?): Int = memScoped { PeerGroupExportConfig(hGroup?.getPointer(this), pwzPassword?.getPointer(this), ppwzXML?.getPointer(this)) }

fun PeerGroupImportConfig(pwzXML: CPointer<*>?, pwzPassword: CPointer<*>?, fOverwrite: Int, ppwzIdentity: CPointer<*>?, ppwzGroup: CPointer<*>?): Int = proc(procs, 75, "P2P.dll", "PeerGroupImportConfig").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pwzXML), address(pwzPassword), fOverwrite, address(ppwzIdentity), address(ppwzGroup))

fun PeerGroupImportConfig(pwzXML: CValuesRef<*>?, pwzPassword: CValuesRef<*>?, fOverwrite: Int, ppwzIdentity: CValuesRef<*>?, ppwzGroup: CValuesRef<*>?): Int = memScoped { PeerGroupImportConfig(pwzXML?.getPointer(this), pwzPassword?.getPointer(this), fOverwrite, ppwzIdentity?.getPointer(this), ppwzGroup?.getPointer(this)) }

fun PeerGroupPeerTimeToUniversalTime(hGroup: CPointer<*>?, pftPeerTime: CPointer<*>?, pftUniversalTime: CPointer<*>?): Int = proc(procs, 76, "P2P.dll", "PeerGroupPeerTimeToUniversalTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pftPeerTime), address(pftUniversalTime))

fun PeerGroupPeerTimeToUniversalTime(hGroup: CValuesRef<*>?, pftPeerTime: CValuesRef<*>?, pftUniversalTime: CValuesRef<*>?): Int = memScoped { PeerGroupPeerTimeToUniversalTime(hGroup?.getPointer(this), pftPeerTime?.getPointer(this), pftUniversalTime?.getPointer(this)) }

fun PeerGroupUniversalTimeToPeerTime(hGroup: CPointer<*>?, pftUniversalTime: CPointer<*>?, pftPeerTime: CPointer<*>?): Int = proc(procs, 77, "P2P.dll", "PeerGroupUniversalTimeToPeerTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hGroup), address(pftUniversalTime), address(pftPeerTime))

fun PeerGroupUniversalTimeToPeerTime(hGroup: CValuesRef<*>?, pftUniversalTime: CValuesRef<*>?, pftPeerTime: CValuesRef<*>?): Int = memScoped { PeerGroupUniversalTimeToPeerTime(hGroup?.getPointer(this), pftUniversalTime?.getPointer(this), pftPeerTime?.getPointer(this)) }

fun PeerGroupResumePasswordAuthentication(hGroup: CPointer<*>?, hPeerEventHandle: CPointer<*>?): Int = proc(procs, 78, "P2P.dll", "PeerGroupResumePasswordAuthentication").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hGroup), address(hPeerEventHandle))

fun PeerGroupResumePasswordAuthentication(hGroup: CValuesRef<*>?, hPeerEventHandle: CValuesRef<*>?): Int = memScoped { PeerGroupResumePasswordAuthentication(hGroup?.getPointer(this), hPeerEventHandle?.getPointer(this)) }

fun PeerIdentityCreate(pwzClassifier: CPointer<*>?, pwzFriendlyName: CPointer<*>?, hCryptProv: ULong, ppwzIdentity: CPointer<*>?): Int = proc(procs, 79, "P2P.dll", "PeerIdentityCreate").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pwzClassifier), address(pwzFriendlyName), hCryptProv.toLong(), address(ppwzIdentity))

fun PeerIdentityCreate(pwzClassifier: CValuesRef<*>?, pwzFriendlyName: CValuesRef<*>?, hCryptProv: ULong, ppwzIdentity: CValuesRef<*>?): Int = memScoped { PeerIdentityCreate(pwzClassifier?.getPointer(this), pwzFriendlyName?.getPointer(this), hCryptProv, ppwzIdentity?.getPointer(this)) }

fun PeerIdentityGetFriendlyName(pwzIdentity: CPointer<*>?, ppwzFriendlyName: CPointer<*>?): Int = proc(procs, 80, "P2P.dll", "PeerIdentityGetFriendlyName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzIdentity), address(ppwzFriendlyName))

fun PeerIdentityGetFriendlyName(pwzIdentity: CValuesRef<*>?, ppwzFriendlyName: CValuesRef<*>?): Int = memScoped { PeerIdentityGetFriendlyName(pwzIdentity?.getPointer(this), ppwzFriendlyName?.getPointer(this)) }

fun PeerIdentitySetFriendlyName(pwzIdentity: CPointer<*>?, pwzFriendlyName: CPointer<*>?): Int = proc(procs, 81, "P2P.dll", "PeerIdentitySetFriendlyName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzFriendlyName))

fun PeerIdentitySetFriendlyName(pwzIdentity: CValuesRef<*>?, pwzFriendlyName: CValuesRef<*>?): Int = memScoped { PeerIdentitySetFriendlyName(pwzIdentity?.getPointer(this), pwzFriendlyName?.getPointer(this)) }

fun PeerIdentityGetCryptKey(pwzIdentity: CPointer<*>?, phCryptProv: CPointer<*>?): Int = proc(procs, 82, "P2P.dll", "PeerIdentityGetCryptKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzIdentity), address(phCryptProv))

fun PeerIdentityGetCryptKey(pwzIdentity: CValuesRef<*>?, phCryptProv: CValuesRef<*>?): Int = memScoped { PeerIdentityGetCryptKey(pwzIdentity?.getPointer(this), phCryptProv?.getPointer(this)) }

fun PeerIdentityDelete(pwzIdentity: CPointer<*>?): Int = proc(procs, 83, "P2P.dll", "PeerIdentityDelete").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwzIdentity))

fun PeerIdentityDelete(pwzIdentity: CValuesRef<*>?): Int = memScoped { PeerIdentityDelete(pwzIdentity?.getPointer(this)) }

fun PeerEnumIdentities(phPeerEnum: CPointer<*>?): Int = proc(procs, 84, "P2P.dll", "PeerEnumIdentities").toCPointer<CFunction<(Long) -> Int>>()!!(address(phPeerEnum))

fun PeerEnumIdentities(phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerEnumIdentities(phPeerEnum?.getPointer(this)) }

fun PeerEnumGroups(pwzIdentity: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 85, "P2P.dll", "PeerEnumGroups").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzIdentity), address(phPeerEnum))

fun PeerEnumGroups(pwzIdentity: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerEnumGroups(pwzIdentity?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerCreatePeerName(pwzIdentity: CPointer<*>?, pwzClassifier: CPointer<*>?, ppwzPeerName: CPointer<*>?): Int = proc(procs, 86, "P2P.dll", "PeerCreatePeerName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzClassifier), address(ppwzPeerName))

fun PeerCreatePeerName(pwzIdentity: CValuesRef<*>?, pwzClassifier: CValuesRef<*>?, ppwzPeerName: CValuesRef<*>?): Int = memScoped { PeerCreatePeerName(pwzIdentity?.getPointer(this), pwzClassifier?.getPointer(this), ppwzPeerName?.getPointer(this)) }

fun PeerIdentityGetXML(pwzIdentity: CPointer<*>?, ppwzIdentityXML: CPointer<*>?): Int = proc(procs, 87, "P2P.dll", "PeerIdentityGetXML").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzIdentity), address(ppwzIdentityXML))

fun PeerIdentityGetXML(pwzIdentity: CValuesRef<*>?, ppwzIdentityXML: CValuesRef<*>?): Int = memScoped { PeerIdentityGetXML(pwzIdentity?.getPointer(this), ppwzIdentityXML?.getPointer(this)) }

fun PeerIdentityExport(pwzIdentity: CPointer<*>?, pwzPassword: CPointer<*>?, ppwzExportXML: CPointer<*>?): Int = proc(procs, 88, "P2P.dll", "PeerIdentityExport").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwzIdentity), address(pwzPassword), address(ppwzExportXML))

fun PeerIdentityExport(pwzIdentity: CValuesRef<*>?, pwzPassword: CValuesRef<*>?, ppwzExportXML: CValuesRef<*>?): Int = memScoped { PeerIdentityExport(pwzIdentity?.getPointer(this), pwzPassword?.getPointer(this), ppwzExportXML?.getPointer(this)) }

fun PeerIdentityImport(pwzImportXML: CPointer<*>?, pwzPassword: CPointer<*>?, ppwzIdentity: CPointer<*>?): Int = proc(procs, 89, "P2P.dll", "PeerIdentityImport").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwzImportXML), address(pwzPassword), address(ppwzIdentity))

fun PeerIdentityImport(pwzImportXML: CValuesRef<*>?, pwzPassword: CValuesRef<*>?, ppwzIdentity: CValuesRef<*>?): Int = memScoped { PeerIdentityImport(pwzImportXML?.getPointer(this), pwzPassword?.getPointer(this), ppwzIdentity?.getPointer(this)) }

fun PeerIdentityGetDefault(ppwzPeerName: CPointer<*>?): Int = proc(procs, 90, "P2P.dll", "PeerIdentityGetDefault").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppwzPeerName))

fun PeerIdentityGetDefault(ppwzPeerName: CValuesRef<*>?): Int = memScoped { PeerIdentityGetDefault(ppwzPeerName?.getPointer(this)) }

fun PeerCollabStartup(wVersionRequested: UShort): Int = proc(procs, 91, "P2P.dll", "PeerCollabStartup").toCPointer<CFunction<(Int) -> Int>>()!!(wVersionRequested.toInt())

fun PeerCollabShutdown(): Int = proc(procs, 92, "P2P.dll", "PeerCollabShutdown").toCPointer<CFunction<() -> Int>>()!!()

fun PeerCollabSignin(hwndParent: CPointer<*>?, dwSigninOptions: UInt): Int = proc(procs, 93, "P2P.dll", "PeerCollabSignin").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwndParent), dwSigninOptions.toInt())

fun PeerCollabSignin(hwndParent: CValuesRef<*>?, dwSigninOptions: UInt): Int = memScoped { PeerCollabSignin(hwndParent?.getPointer(this), dwSigninOptions) }

fun PeerCollabSignout(dwSigninOptions: UInt): Int = proc(procs, 94, "P2P.dll", "PeerCollabSignout").toCPointer<CFunction<(Int) -> Int>>()!!(dwSigninOptions.toInt())

fun PeerCollabGetSigninOptions(pdwSigninOptions: CPointer<*>?): Int = proc(procs, 95, "P2P.dll", "PeerCollabGetSigninOptions").toCPointer<CFunction<(Long) -> Int>>()!!(address(pdwSigninOptions))

fun PeerCollabGetSigninOptions(pdwSigninOptions: CValuesRef<*>?): Int = memScoped { PeerCollabGetSigninOptions(pdwSigninOptions?.getPointer(this)) }

fun PeerCollabAsyncInviteContact(pcContact: CPointer<*>?, pcEndpoint: CPointer<*>?, pcInvitation: CPointer<*>?, hEvent: CPointer<*>?, phInvitation: CPointer<*>?): Int = proc(procs, 96, "P2P.dll", "PeerCollabAsyncInviteContact").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pcContact), address(pcEndpoint), address(pcInvitation), address(hEvent), address(phInvitation))

fun PeerCollabAsyncInviteContact(pcContact: CValuesRef<*>?, pcEndpoint: CValuesRef<*>?, pcInvitation: CValuesRef<*>?, hEvent: CValuesRef<*>?, phInvitation: CValuesRef<*>?): Int = memScoped { PeerCollabAsyncInviteContact(pcContact?.getPointer(this), pcEndpoint?.getPointer(this), pcInvitation?.getPointer(this), hEvent?.getPointer(this), phInvitation?.getPointer(this)) }

fun PeerCollabGetInvitationResponse(hInvitation: CPointer<*>?, ppInvitationResponse: CPointer<*>?): Int = proc(procs, 97, "P2P.dll", "PeerCollabGetInvitationResponse").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hInvitation), address(ppInvitationResponse))

fun PeerCollabGetInvitationResponse(hInvitation: CValuesRef<*>?, ppInvitationResponse: CValuesRef<*>?): Int = memScoped { PeerCollabGetInvitationResponse(hInvitation?.getPointer(this), ppInvitationResponse?.getPointer(this)) }

fun PeerCollabCancelInvitation(hInvitation: CPointer<*>?): Int = proc(procs, 98, "P2P.dll", "PeerCollabCancelInvitation").toCPointer<CFunction<(Long) -> Int>>()!!(address(hInvitation))

fun PeerCollabCancelInvitation(hInvitation: CValuesRef<*>?): Int = memScoped { PeerCollabCancelInvitation(hInvitation?.getPointer(this)) }

fun PeerCollabCloseHandle(hInvitation: CPointer<*>?): Int = proc(procs, 99, "P2P.dll", "PeerCollabCloseHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hInvitation))

fun PeerCollabCloseHandle(hInvitation: CValuesRef<*>?): Int = memScoped { PeerCollabCloseHandle(hInvitation?.getPointer(this)) }

fun PeerCollabInviteContact(pcContact: CPointer<*>?, pcEndpoint: CPointer<*>?, pcInvitation: CPointer<*>?, ppResponse: CPointer<*>?): Int = proc(procs, 100, "P2P.dll", "PeerCollabInviteContact").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pcContact), address(pcEndpoint), address(pcInvitation), address(ppResponse))

fun PeerCollabInviteContact(pcContact: CValuesRef<*>?, pcEndpoint: CValuesRef<*>?, pcInvitation: CValuesRef<*>?, ppResponse: CValuesRef<*>?): Int = memScoped { PeerCollabInviteContact(pcContact?.getPointer(this), pcEndpoint?.getPointer(this), pcInvitation?.getPointer(this), ppResponse?.getPointer(this)) }

fun PeerCollabAsyncInviteEndpoint(pcEndpoint: CPointer<*>?, pcInvitation: CPointer<*>?, hEvent: CPointer<*>?, phInvitation: CPointer<*>?): Int = proc(procs, 101, "P2P.dll", "PeerCollabAsyncInviteEndpoint").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pcEndpoint), address(pcInvitation), address(hEvent), address(phInvitation))

fun PeerCollabAsyncInviteEndpoint(pcEndpoint: CValuesRef<*>?, pcInvitation: CValuesRef<*>?, hEvent: CValuesRef<*>?, phInvitation: CValuesRef<*>?): Int = memScoped { PeerCollabAsyncInviteEndpoint(pcEndpoint?.getPointer(this), pcInvitation?.getPointer(this), hEvent?.getPointer(this), phInvitation?.getPointer(this)) }

fun PeerCollabInviteEndpoint(pcEndpoint: CPointer<*>?, pcInvitation: CPointer<*>?, ppResponse: CPointer<*>?): Int = proc(procs, 102, "P2P.dll", "PeerCollabInviteEndpoint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcEndpoint), address(pcInvitation), address(ppResponse))

fun PeerCollabInviteEndpoint(pcEndpoint: CValuesRef<*>?, pcInvitation: CValuesRef<*>?, ppResponse: CValuesRef<*>?): Int = memScoped { PeerCollabInviteEndpoint(pcEndpoint?.getPointer(this), pcInvitation?.getPointer(this), ppResponse?.getPointer(this)) }

fun PeerCollabGetAppLaunchInfo(ppLaunchInfo: CPointer<*>?): Int = proc(procs, 103, "P2P.dll", "PeerCollabGetAppLaunchInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppLaunchInfo))

fun PeerCollabGetAppLaunchInfo(ppLaunchInfo: CValuesRef<*>?): Int = memScoped { PeerCollabGetAppLaunchInfo(ppLaunchInfo?.getPointer(this)) }

fun PeerCollabRegisterApplication(pcApplication: CPointer<*>?, registrationType: Int): Int = proc(procs, 104, "P2P.dll", "PeerCollabRegisterApplication").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pcApplication), registrationType)

fun PeerCollabRegisterApplication(pcApplication: CValuesRef<*>?, registrationType: Int): Int = memScoped { PeerCollabRegisterApplication(pcApplication?.getPointer(this), registrationType) }

fun PeerCollabUnregisterApplication(pApplicationId: CPointer<*>?, registrationType: Int): Int = proc(procs, 105, "P2P.dll", "PeerCollabUnregisterApplication").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pApplicationId), registrationType)

fun PeerCollabUnregisterApplication(pApplicationId: CValuesRef<*>?, registrationType: Int): Int = memScoped { PeerCollabUnregisterApplication(pApplicationId?.getPointer(this), registrationType) }

fun PeerCollabGetApplicationRegistrationInfo(pApplicationId: CPointer<*>?, registrationType: Int, ppApplication: CPointer<*>?): Int = proc(procs, 106, "P2P.dll", "PeerCollabGetApplicationRegistrationInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pApplicationId), registrationType, address(ppApplication))

fun PeerCollabGetApplicationRegistrationInfo(pApplicationId: CValuesRef<*>?, registrationType: Int, ppApplication: CValuesRef<*>?): Int = memScoped { PeerCollabGetApplicationRegistrationInfo(pApplicationId?.getPointer(this), registrationType, ppApplication?.getPointer(this)) }

fun PeerCollabEnumApplicationRegistrationInfo(registrationType: Int, phPeerEnum: CPointer<*>?): Int = proc(procs, 107, "P2P.dll", "PeerCollabEnumApplicationRegistrationInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(registrationType, address(phPeerEnum))

fun PeerCollabEnumApplicationRegistrationInfo(registrationType: Int, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerCollabEnumApplicationRegistrationInfo(registrationType, phPeerEnum?.getPointer(this)) }

fun PeerCollabGetPresenceInfo(pcEndpoint: CPointer<*>?, ppPresenceInfo: CPointer<*>?): Int = proc(procs, 108, "P2P.dll", "PeerCollabGetPresenceInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcEndpoint), address(ppPresenceInfo))

fun PeerCollabGetPresenceInfo(pcEndpoint: CValuesRef<*>?, ppPresenceInfo: CValuesRef<*>?): Int = memScoped { PeerCollabGetPresenceInfo(pcEndpoint?.getPointer(this), ppPresenceInfo?.getPointer(this)) }

fun PeerCollabEnumApplications(pcEndpoint: CPointer<*>?, pApplicationId: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 109, "P2P.dll", "PeerCollabEnumApplications").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcEndpoint), address(pApplicationId), address(phPeerEnum))

fun PeerCollabEnumApplications(pcEndpoint: CValuesRef<*>?, pApplicationId: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerCollabEnumApplications(pcEndpoint?.getPointer(this), pApplicationId?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerCollabEnumObjects(pcEndpoint: CPointer<*>?, pObjectId: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 110, "P2P.dll", "PeerCollabEnumObjects").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcEndpoint), address(pObjectId), address(phPeerEnum))

fun PeerCollabEnumObjects(pcEndpoint: CValuesRef<*>?, pObjectId: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerCollabEnumObjects(pcEndpoint?.getPointer(this), pObjectId?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerCollabEnumEndpoints(pcContact: CPointer<*>?, phPeerEnum: CPointer<*>?): Int = proc(procs, 111, "P2P.dll", "PeerCollabEnumEndpoints").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcContact), address(phPeerEnum))

fun PeerCollabEnumEndpoints(pcContact: CValuesRef<*>?, phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerCollabEnumEndpoints(pcContact?.getPointer(this), phPeerEnum?.getPointer(this)) }

fun PeerCollabRefreshEndpointData(pcEndpoint: CPointer<*>?): Int = proc(procs, 112, "P2P.dll", "PeerCollabRefreshEndpointData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcEndpoint))

fun PeerCollabRefreshEndpointData(pcEndpoint: CValuesRef<*>?): Int = memScoped { PeerCollabRefreshEndpointData(pcEndpoint?.getPointer(this)) }

fun PeerCollabDeleteEndpointData(pcEndpoint: CPointer<*>?): Int = proc(procs, 113, "P2P.dll", "PeerCollabDeleteEndpointData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcEndpoint))

fun PeerCollabDeleteEndpointData(pcEndpoint: CValuesRef<*>?): Int = memScoped { PeerCollabDeleteEndpointData(pcEndpoint?.getPointer(this)) }

fun PeerCollabQueryContactData(pcEndpoint: CPointer<*>?, ppwzContactData: CPointer<*>?): Int = proc(procs, 114, "P2P.dll", "PeerCollabQueryContactData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcEndpoint), address(ppwzContactData))

fun PeerCollabQueryContactData(pcEndpoint: CValuesRef<*>?, ppwzContactData: CValuesRef<*>?): Int = memScoped { PeerCollabQueryContactData(pcEndpoint?.getPointer(this), ppwzContactData?.getPointer(this)) }

fun PeerCollabSubscribeEndpointData(pcEndpoint: CPointer<*>?): Int = proc(procs, 115, "P2P.dll", "PeerCollabSubscribeEndpointData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcEndpoint))

fun PeerCollabSubscribeEndpointData(pcEndpoint: CValuesRef<*>?): Int = memScoped { PeerCollabSubscribeEndpointData(pcEndpoint?.getPointer(this)) }

fun PeerCollabUnsubscribeEndpointData(pcEndpoint: CPointer<*>?): Int = proc(procs, 116, "P2P.dll", "PeerCollabUnsubscribeEndpointData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcEndpoint))

fun PeerCollabUnsubscribeEndpointData(pcEndpoint: CValuesRef<*>?): Int = memScoped { PeerCollabUnsubscribeEndpointData(pcEndpoint?.getPointer(this)) }

fun PeerCollabSetPresenceInfo(pcPresenceInfo: CPointer<*>?): Int = proc(procs, 117, "P2P.dll", "PeerCollabSetPresenceInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcPresenceInfo))

fun PeerCollabSetPresenceInfo(pcPresenceInfo: CValuesRef<*>?): Int = memScoped { PeerCollabSetPresenceInfo(pcPresenceInfo?.getPointer(this)) }

fun PeerCollabGetEndpointName(ppwzEndpointName: CPointer<*>?): Int = proc(procs, 118, "P2P.dll", "PeerCollabGetEndpointName").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppwzEndpointName))

fun PeerCollabGetEndpointName(ppwzEndpointName: CValuesRef<*>?): Int = memScoped { PeerCollabGetEndpointName(ppwzEndpointName?.getPointer(this)) }

fun PeerCollabSetEndpointName(pwzEndpointName: CPointer<*>?): Int = proc(procs, 119, "P2P.dll", "PeerCollabSetEndpointName").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwzEndpointName))

fun PeerCollabSetEndpointName(pwzEndpointName: CValuesRef<*>?): Int = memScoped { PeerCollabSetEndpointName(pwzEndpointName?.getPointer(this)) }

fun PeerCollabSetObject(pcObject: CPointer<*>?): Int = proc(procs, 120, "P2P.dll", "PeerCollabSetObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcObject))

fun PeerCollabSetObject(pcObject: CValuesRef<*>?): Int = memScoped { PeerCollabSetObject(pcObject?.getPointer(this)) }

fun PeerCollabDeleteObject(pObjectId: CPointer<*>?): Int = proc(procs, 121, "P2P.dll", "PeerCollabDeleteObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(pObjectId))

fun PeerCollabDeleteObject(pObjectId: CValuesRef<*>?): Int = memScoped { PeerCollabDeleteObject(pObjectId?.getPointer(this)) }

fun PeerCollabRegisterEvent(hEvent: CPointer<*>?, cEventRegistration: UInt, pEventRegistrations: CPointer<*>?, phPeerEvent: CPointer<*>?): Int = proc(procs, 122, "P2P.dll", "PeerCollabRegisterEvent").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hEvent), cEventRegistration.toInt(), address(pEventRegistrations), address(phPeerEvent))

fun PeerCollabRegisterEvent(hEvent: CValuesRef<*>?, cEventRegistration: UInt, pEventRegistrations: CValuesRef<*>?, phPeerEvent: CValuesRef<*>?): Int = memScoped { PeerCollabRegisterEvent(hEvent?.getPointer(this), cEventRegistration, pEventRegistrations?.getPointer(this), phPeerEvent?.getPointer(this)) }

fun PeerCollabGetEventData(hPeerEvent: CPointer<*>?, ppEventData: CPointer<*>?): Int = proc(procs, 123, "P2P.dll", "PeerCollabGetEventData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hPeerEvent), address(ppEventData))

fun PeerCollabGetEventData(hPeerEvent: CValuesRef<*>?, ppEventData: CValuesRef<*>?): Int = memScoped { PeerCollabGetEventData(hPeerEvent?.getPointer(this), ppEventData?.getPointer(this)) }

fun PeerCollabUnregisterEvent(hPeerEvent: CPointer<*>?): Int = proc(procs, 124, "P2P.dll", "PeerCollabUnregisterEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hPeerEvent))

fun PeerCollabUnregisterEvent(hPeerEvent: CValuesRef<*>?): Int = memScoped { PeerCollabUnregisterEvent(hPeerEvent?.getPointer(this)) }

fun PeerCollabEnumPeopleNearMe(phPeerEnum: CPointer<*>?): Int = proc(procs, 125, "P2P.dll", "PeerCollabEnumPeopleNearMe").toCPointer<CFunction<(Long) -> Int>>()!!(address(phPeerEnum))

fun PeerCollabEnumPeopleNearMe(phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerCollabEnumPeopleNearMe(phPeerEnum?.getPointer(this)) }

fun PeerCollabAddContact(pwzContactData: CPointer<*>?, ppContact: CPointer<*>?): Int = proc(procs, 126, "P2P.dll", "PeerCollabAddContact").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzContactData), address(ppContact))

fun PeerCollabAddContact(pwzContactData: CValuesRef<*>?, ppContact: CValuesRef<*>?): Int = memScoped { PeerCollabAddContact(pwzContactData?.getPointer(this), ppContact?.getPointer(this)) }

fun PeerCollabDeleteContact(pwzPeerName: CPointer<*>?): Int = proc(procs, 127, "P2P.dll", "PeerCollabDeleteContact").toCPointer<CFunction<(Long) -> Int>>()!!(address(pwzPeerName))

fun PeerCollabDeleteContact(pwzPeerName: CValuesRef<*>?): Int = memScoped { PeerCollabDeleteContact(pwzPeerName?.getPointer(this)) }

fun PeerCollabGetContact(pwzPeerName: CPointer<*>?, ppContact: CPointer<*>?): Int = proc(procs, 128, "P2P.dll", "PeerCollabGetContact").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzPeerName), address(ppContact))

fun PeerCollabGetContact(pwzPeerName: CValuesRef<*>?, ppContact: CValuesRef<*>?): Int = memScoped { PeerCollabGetContact(pwzPeerName?.getPointer(this), ppContact?.getPointer(this)) }

fun PeerCollabUpdateContact(pContact: CPointer<*>?): Int = proc(procs, 129, "P2P.dll", "PeerCollabUpdateContact").toCPointer<CFunction<(Long) -> Int>>()!!(address(pContact))

fun PeerCollabUpdateContact(pContact: CValuesRef<*>?): Int = memScoped { PeerCollabUpdateContact(pContact?.getPointer(this)) }

fun PeerCollabEnumContacts(phPeerEnum: CPointer<*>?): Int = proc(procs, 130, "P2P.dll", "PeerCollabEnumContacts").toCPointer<CFunction<(Long) -> Int>>()!!(address(phPeerEnum))

fun PeerCollabEnumContacts(phPeerEnum: CValuesRef<*>?): Int = memScoped { PeerCollabEnumContacts(phPeerEnum?.getPointer(this)) }

fun PeerCollabExportContact(pwzPeerName: CPointer<*>?, ppwzContactData: CPointer<*>?): Int = proc(procs, 131, "P2P.dll", "PeerCollabExportContact").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzPeerName), address(ppwzContactData))

fun PeerCollabExportContact(pwzPeerName: CValuesRef<*>?, ppwzContactData: CValuesRef<*>?): Int = memScoped { PeerCollabExportContact(pwzPeerName?.getPointer(this), ppwzContactData?.getPointer(this)) }

fun PeerCollabParseContact(pwzContactData: CPointer<*>?, ppContact: CPointer<*>?): Int = proc(procs, 132, "P2P.dll", "PeerCollabParseContact").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzContactData), address(ppContact))

fun PeerCollabParseContact(pwzContactData: CValuesRef<*>?, ppContact: CValuesRef<*>?): Int = memScoped { PeerCollabParseContact(pwzContactData?.getPointer(this), ppContact?.getPointer(this)) }

fun PeerNameToPeerHostName(pwzPeerName: CPointer<*>?, ppwzHostName: CPointer<*>?): Int = proc(procs, 133, "P2P.dll", "PeerNameToPeerHostName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzPeerName), address(ppwzHostName))

fun PeerNameToPeerHostName(pwzPeerName: CValuesRef<*>?, ppwzHostName: CValuesRef<*>?): Int = memScoped { PeerNameToPeerHostName(pwzPeerName?.getPointer(this), ppwzHostName?.getPointer(this)) }

fun PeerHostNameToPeerName(pwzHostName: CPointer<*>?, ppwzPeerName: CPointer<*>?): Int = proc(procs, 134, "P2P.dll", "PeerHostNameToPeerName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzHostName), address(ppwzPeerName))

fun PeerHostNameToPeerName(pwzHostName: CValuesRef<*>?, ppwzPeerName: CValuesRef<*>?): Int = memScoped { PeerHostNameToPeerName(pwzHostName?.getPointer(this), ppwzPeerName?.getPointer(this)) }

fun PeerPnrpStartup(wVersionRequested: UShort): Int = proc(procs, 135, "P2P.dll", "PeerPnrpStartup").toCPointer<CFunction<(Int) -> Int>>()!!(wVersionRequested.toInt())

fun PeerPnrpShutdown(): Int = proc(procs, 136, "P2P.dll", "PeerPnrpShutdown").toCPointer<CFunction<() -> Int>>()!!()

fun PeerPnrpRegister(pcwzPeerName: CPointer<*>?, pRegistrationInfo: CPointer<*>?, phRegistration: CPointer<*>?): Int = proc(procs, 137, "P2P.dll", "PeerPnrpRegister").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pcwzPeerName), address(pRegistrationInfo), address(phRegistration))

fun PeerPnrpRegister(pcwzPeerName: CValuesRef<*>?, pRegistrationInfo: CValuesRef<*>?, phRegistration: CValuesRef<*>?): Int = memScoped { PeerPnrpRegister(pcwzPeerName?.getPointer(this), pRegistrationInfo?.getPointer(this), phRegistration?.getPointer(this)) }

fun PeerPnrpUpdateRegistration(hRegistration: CPointer<*>?, pRegistrationInfo: CPointer<*>?): Int = proc(procs, 138, "P2P.dll", "PeerPnrpUpdateRegistration").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRegistration), address(pRegistrationInfo))

fun PeerPnrpUpdateRegistration(hRegistration: CValuesRef<*>?, pRegistrationInfo: CValuesRef<*>?): Int = memScoped { PeerPnrpUpdateRegistration(hRegistration?.getPointer(this), pRegistrationInfo?.getPointer(this)) }

fun PeerPnrpUnregister(hRegistration: CPointer<*>?): Int = proc(procs, 139, "P2P.dll", "PeerPnrpUnregister").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRegistration))

fun PeerPnrpUnregister(hRegistration: CValuesRef<*>?): Int = memScoped { PeerPnrpUnregister(hRegistration?.getPointer(this)) }

fun PeerPnrpResolve(pcwzPeerName: CPointer<*>?, pcwzCloudName: CPointer<*>?, pcEndpoints: CPointer<*>?, ppEndpoints: CPointer<*>?): Int = proc(procs, 140, "P2P.dll", "PeerPnrpResolve").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pcwzPeerName), address(pcwzCloudName), address(pcEndpoints), address(ppEndpoints))

fun PeerPnrpResolve(pcwzPeerName: CValuesRef<*>?, pcwzCloudName: CValuesRef<*>?, pcEndpoints: CValuesRef<*>?, ppEndpoints: CValuesRef<*>?): Int = memScoped { PeerPnrpResolve(pcwzPeerName?.getPointer(this), pcwzCloudName?.getPointer(this), pcEndpoints?.getPointer(this), ppEndpoints?.getPointer(this)) }

fun PeerPnrpStartResolve(pcwzPeerName: CPointer<*>?, pcwzCloudName: CPointer<*>?, cMaxEndpoints: UInt, hEvent: CPointer<*>?, phResolve: CPointer<*>?): Int = proc(procs, 141, "P2P.dll", "PeerPnrpStartResolve").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pcwzPeerName), address(pcwzCloudName), cMaxEndpoints.toInt(), address(hEvent), address(phResolve))

fun PeerPnrpStartResolve(pcwzPeerName: CValuesRef<*>?, pcwzCloudName: CValuesRef<*>?, cMaxEndpoints: UInt, hEvent: CValuesRef<*>?, phResolve: CValuesRef<*>?): Int = memScoped { PeerPnrpStartResolve(pcwzPeerName?.getPointer(this), pcwzCloudName?.getPointer(this), cMaxEndpoints, hEvent?.getPointer(this), phResolve?.getPointer(this)) }

fun PeerPnrpGetCloudInfo(pcNumClouds: CPointer<*>?, ppCloudInfo: CPointer<*>?): Int = proc(procs, 142, "P2P.dll", "PeerPnrpGetCloudInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcNumClouds), address(ppCloudInfo))

fun PeerPnrpGetCloudInfo(pcNumClouds: CValuesRef<*>?, ppCloudInfo: CValuesRef<*>?): Int = memScoped { PeerPnrpGetCloudInfo(pcNumClouds?.getPointer(this), ppCloudInfo?.getPointer(this)) }

fun PeerPnrpGetEndpoint(hResolve: CPointer<*>?, ppEndpoint: CPointer<*>?): Int = proc(procs, 143, "P2P.dll", "PeerPnrpGetEndpoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hResolve), address(ppEndpoint))

fun PeerPnrpGetEndpoint(hResolve: CValuesRef<*>?, ppEndpoint: CValuesRef<*>?): Int = memScoped { PeerPnrpGetEndpoint(hResolve?.getPointer(this), ppEndpoint?.getPointer(this)) }

fun PeerPnrpEndResolve(hResolve: CPointer<*>?): Int = proc(procs, 144, "P2P.dll", "PeerPnrpEndResolve").toCPointer<CFunction<(Long) -> Int>>()!!(address(hResolve))

fun PeerPnrpEndResolve(hResolve: CValuesRef<*>?): Int = memScoped { PeerPnrpEndResolve(hResolve?.getPointer(this)) }

fun DrtCreatePnrpBootstrapResolver(fPublish: Int, pwzPeerName: CPointer<*>?, pwzCloudName: CPointer<*>?, pwzPublishingIdentity: CPointer<*>?, ppResolver: CPointer<*>?): Int = proc(procs, 145, "drtprov.dll", "DrtCreatePnrpBootstrapResolver").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(fPublish, address(pwzPeerName), address(pwzCloudName), address(pwzPublishingIdentity), address(ppResolver))

fun DrtCreatePnrpBootstrapResolver(fPublish: Int, pwzPeerName: CValuesRef<*>?, pwzCloudName: CValuesRef<*>?, pwzPublishingIdentity: CValuesRef<*>?, ppResolver: CValuesRef<*>?): Int = memScoped { DrtCreatePnrpBootstrapResolver(fPublish, pwzPeerName?.getPointer(this), pwzCloudName?.getPointer(this), pwzPublishingIdentity?.getPointer(this), ppResolver?.getPointer(this)) }

fun DrtDeletePnrpBootstrapResolver(pResolver: CPointer<*>?): Unit = proc(procs, 146, "drtprov.dll", "DrtDeletePnrpBootstrapResolver").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pResolver))

fun DrtDeletePnrpBootstrapResolver(pResolver: CValuesRef<*>?): Unit = memScoped { DrtDeletePnrpBootstrapResolver(pResolver?.getPointer(this)) }

fun DrtCreateDnsBootstrapResolver(port: UShort, pwszAddress: CPointer<*>?, ppModule: CPointer<*>?): Int = proc(procs, 147, "drtprov.dll", "DrtCreateDnsBootstrapResolver").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(port.toInt(), address(pwszAddress), address(ppModule))

fun DrtCreateDnsBootstrapResolver(port: UShort, pwszAddress: CValuesRef<*>?, ppModule: CValuesRef<*>?): Int = memScoped { DrtCreateDnsBootstrapResolver(port, pwszAddress?.getPointer(this), ppModule?.getPointer(this)) }

fun DrtDeleteDnsBootstrapResolver(pResolver: CPointer<*>?): Unit = proc(procs, 148, "drtprov.dll", "DrtDeleteDnsBootstrapResolver").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pResolver))

fun DrtDeleteDnsBootstrapResolver(pResolver: CValuesRef<*>?): Unit = memScoped { DrtDeleteDnsBootstrapResolver(pResolver?.getPointer(this)) }

fun DrtCreateIpv6UdpTransport(scope: Int, dwScopeId: UInt, dwLocalityThreshold: UInt, pwPort: CPointer<*>?, phTransport: CPointer<*>?): Int = proc(procs, 149, "drttransport.dll", "DrtCreateIpv6UdpTransport").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(scope, dwScopeId.toInt(), dwLocalityThreshold.toInt(), address(pwPort), address(phTransport))

fun DrtCreateIpv6UdpTransport(scope: Int, dwScopeId: UInt, dwLocalityThreshold: UInt, pwPort: CValuesRef<*>?, phTransport: CValuesRef<*>?): Int = memScoped { DrtCreateIpv6UdpTransport(scope, dwScopeId, dwLocalityThreshold, pwPort?.getPointer(this), phTransport?.getPointer(this)) }

fun DrtDeleteIpv6UdpTransport(hTransport: CPointer<*>?): Int = proc(procs, 150, "drttransport.dll", "DrtDeleteIpv6UdpTransport").toCPointer<CFunction<(Long) -> Int>>()!!(address(hTransport))

fun DrtDeleteIpv6UdpTransport(hTransport: CValuesRef<*>?): Int = memScoped { DrtDeleteIpv6UdpTransport(hTransport?.getPointer(this)) }

fun DrtCreateDerivedKeySecurityProvider(pRootCert: CPointer<*>?, pLocalCert: CPointer<*>?, ppSecurityProvider: CPointer<*>?): Int = proc(procs, 151, "drtprov.dll", "DrtCreateDerivedKeySecurityProvider").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pRootCert), address(pLocalCert), address(ppSecurityProvider))

fun DrtCreateDerivedKeySecurityProvider(pRootCert: CValuesRef<*>?, pLocalCert: CValuesRef<*>?, ppSecurityProvider: CValuesRef<*>?): Int = memScoped { DrtCreateDerivedKeySecurityProvider(pRootCert?.getPointer(this), pLocalCert?.getPointer(this), ppSecurityProvider?.getPointer(this)) }

fun DrtCreateDerivedKey(pLocalCert: CPointer<*>?, pKey: CPointer<*>?): Int = proc(procs, 152, "drtprov.dll", "DrtCreateDerivedKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pLocalCert), address(pKey))

fun DrtCreateDerivedKey(pLocalCert: CValuesRef<*>?, pKey: CValuesRef<*>?): Int = memScoped { DrtCreateDerivedKey(pLocalCert?.getPointer(this), pKey?.getPointer(this)) }

fun DrtDeleteDerivedKeySecurityProvider(pSecurityProvider: CPointer<*>?): Unit = proc(procs, 153, "drtprov.dll", "DrtDeleteDerivedKeySecurityProvider").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pSecurityProvider))

fun DrtDeleteDerivedKeySecurityProvider(pSecurityProvider: CValuesRef<*>?): Unit = memScoped { DrtDeleteDerivedKeySecurityProvider(pSecurityProvider?.getPointer(this)) }

fun DrtCreateNullSecurityProvider(ppSecurityProvider: CPointer<*>?): Int = proc(procs, 154, "drtprov.dll", "DrtCreateNullSecurityProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppSecurityProvider))

fun DrtCreateNullSecurityProvider(ppSecurityProvider: CValuesRef<*>?): Int = memScoped { DrtCreateNullSecurityProvider(ppSecurityProvider?.getPointer(this)) }

fun DrtDeleteNullSecurityProvider(pSecurityProvider: CPointer<*>?): Unit = proc(procs, 155, "drtprov.dll", "DrtDeleteNullSecurityProvider").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pSecurityProvider))

fun DrtDeleteNullSecurityProvider(pSecurityProvider: CValuesRef<*>?): Unit = memScoped { DrtDeleteNullSecurityProvider(pSecurityProvider?.getPointer(this)) }

fun DrtOpen(pSettings: CPointer<*>?, hEvent: CPointer<*>?, pvContext: CPointer<*>?, phDrt: CPointer<*>?): Int = proc(procs, 156, "drt.dll", "DrtOpen").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSettings), address(hEvent), address(pvContext), address(phDrt))

fun DrtOpen(pSettings: CValuesRef<*>?, hEvent: CValuesRef<*>?, pvContext: CValuesRef<*>?, phDrt: CValuesRef<*>?): Int = memScoped { DrtOpen(pSettings?.getPointer(this), hEvent?.getPointer(this), pvContext?.getPointer(this), phDrt?.getPointer(this)) }

fun DrtClose(hDrt: CPointer<*>?): Unit = proc(procs, 157, "drt.dll", "DrtClose").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hDrt))

fun DrtClose(hDrt: CValuesRef<*>?): Unit = memScoped { DrtClose(hDrt?.getPointer(this)) }

fun DrtGetEventDataSize(hDrt: CPointer<*>?, pulEventDataLen: CPointer<*>?): Int = proc(procs, 158, "drt.dll", "DrtGetEventDataSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDrt), address(pulEventDataLen))

fun DrtGetEventDataSize(hDrt: CValuesRef<*>?, pulEventDataLen: CValuesRef<*>?): Int = memScoped { DrtGetEventDataSize(hDrt?.getPointer(this), pulEventDataLen?.getPointer(this)) }

fun DrtGetEventData(hDrt: CPointer<*>?, ulEventDataLen: UInt, pEventData: CPointer<*>?): Int = proc(procs, 159, "drt.dll", "DrtGetEventData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hDrt), ulEventDataLen.toInt(), address(pEventData))

fun DrtGetEventData(hDrt: CValuesRef<*>?, ulEventDataLen: UInt, pEventData: CValuesRef<*>?): Int = memScoped { DrtGetEventData(hDrt?.getPointer(this), ulEventDataLen, pEventData?.getPointer(this)) }

fun DrtRegisterKey(hDrt: CPointer<*>?, pRegistration: CPointer<*>?, pvKeyContext: CPointer<*>?, phKeyRegistration: CPointer<*>?): Int = proc(procs, 160, "drt.dll", "DrtRegisterKey").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDrt), address(pRegistration), address(pvKeyContext), address(phKeyRegistration))

fun DrtRegisterKey(hDrt: CValuesRef<*>?, pRegistration: CValuesRef<*>?, pvKeyContext: CValuesRef<*>?, phKeyRegistration: CValuesRef<*>?): Int = memScoped { DrtRegisterKey(hDrt?.getPointer(this), pRegistration?.getPointer(this), pvKeyContext?.getPointer(this), phKeyRegistration?.getPointer(this)) }

fun DrtUpdateKey(hKeyRegistration: CPointer<*>?, pAppData: CPointer<*>?): Int = proc(procs, 161, "drt.dll", "DrtUpdateKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKeyRegistration), address(pAppData))

fun DrtUpdateKey(hKeyRegistration: CValuesRef<*>?, pAppData: CValuesRef<*>?): Int = memScoped { DrtUpdateKey(hKeyRegistration?.getPointer(this), pAppData?.getPointer(this)) }

fun DrtUnregisterKey(hKeyRegistration: CPointer<*>?): Unit = proc(procs, 162, "drt.dll", "DrtUnregisterKey").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hKeyRegistration))

fun DrtUnregisterKey(hKeyRegistration: CValuesRef<*>?): Unit = memScoped { DrtUnregisterKey(hKeyRegistration?.getPointer(this)) }

fun DrtStartSearch(hDrt: CPointer<*>?, pKey: CPointer<*>?, pInfo: CPointer<*>?, timeout: UInt, hEvent: CPointer<*>?, pvContext: CPointer<*>?, hSearchContext: CPointer<*>?): Int = proc(procs, 163, "drt.dll", "DrtStartSearch").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hDrt), address(pKey), address(pInfo), timeout.toInt(), address(hEvent), address(pvContext), address(hSearchContext))

fun DrtStartSearch(hDrt: CValuesRef<*>?, pKey: CValuesRef<*>?, pInfo: CValuesRef<*>?, timeout: UInt, hEvent: CValuesRef<*>?, pvContext: CValuesRef<*>?, hSearchContext: CValuesRef<*>?): Int = memScoped { DrtStartSearch(hDrt?.getPointer(this), pKey?.getPointer(this), pInfo?.getPointer(this), timeout, hEvent?.getPointer(this), pvContext?.getPointer(this), hSearchContext?.getPointer(this)) }

fun DrtContinueSearch(hSearchContext: CPointer<*>?): Int = proc(procs, 164, "drt.dll", "DrtContinueSearch").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSearchContext))

fun DrtContinueSearch(hSearchContext: CValuesRef<*>?): Int = memScoped { DrtContinueSearch(hSearchContext?.getPointer(this)) }

fun DrtGetSearchResultSize(hSearchContext: CPointer<*>?, pulSearchResultSize: CPointer<*>?): Int = proc(procs, 165, "drt.dll", "DrtGetSearchResultSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSearchContext), address(pulSearchResultSize))

fun DrtGetSearchResultSize(hSearchContext: CValuesRef<*>?, pulSearchResultSize: CValuesRef<*>?): Int = memScoped { DrtGetSearchResultSize(hSearchContext?.getPointer(this), pulSearchResultSize?.getPointer(this)) }

fun DrtGetSearchResult(hSearchContext: CPointer<*>?, ulSearchResultSize: UInt, pSearchResult: CPointer<*>?): Int = proc(procs, 166, "drt.dll", "DrtGetSearchResult").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSearchContext), ulSearchResultSize.toInt(), address(pSearchResult))

fun DrtGetSearchResult(hSearchContext: CValuesRef<*>?, ulSearchResultSize: UInt, pSearchResult: CValuesRef<*>?): Int = memScoped { DrtGetSearchResult(hSearchContext?.getPointer(this), ulSearchResultSize, pSearchResult?.getPointer(this)) }

fun DrtGetSearchPathSize(hSearchContext: CPointer<*>?, pulSearchPathSize: CPointer<*>?): Int = proc(procs, 167, "drt.dll", "DrtGetSearchPathSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSearchContext), address(pulSearchPathSize))

fun DrtGetSearchPathSize(hSearchContext: CValuesRef<*>?, pulSearchPathSize: CValuesRef<*>?): Int = memScoped { DrtGetSearchPathSize(hSearchContext?.getPointer(this), pulSearchPathSize?.getPointer(this)) }

fun DrtGetSearchPath(hSearchContext: CPointer<*>?, ulSearchPathSize: UInt, pSearchPath: CPointer<*>?): Int = proc(procs, 168, "drt.dll", "DrtGetSearchPath").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSearchContext), ulSearchPathSize.toInt(), address(pSearchPath))

fun DrtGetSearchPath(hSearchContext: CValuesRef<*>?, ulSearchPathSize: UInt, pSearchPath: CValuesRef<*>?): Int = memScoped { DrtGetSearchPath(hSearchContext?.getPointer(this), ulSearchPathSize, pSearchPath?.getPointer(this)) }

fun DrtEndSearch(hSearchContext: CPointer<*>?): Int = proc(procs, 169, "drt.dll", "DrtEndSearch").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSearchContext))

fun DrtEndSearch(hSearchContext: CValuesRef<*>?): Int = memScoped { DrtEndSearch(hSearchContext?.getPointer(this)) }

fun DrtGetInstanceName(hDrt: CPointer<*>?, ulcbInstanceNameSize: UInt, pwzDrtInstanceName: CPointer<*>?): Int = proc(procs, 170, "drt.dll", "DrtGetInstanceName").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hDrt), ulcbInstanceNameSize.toInt(), address(pwzDrtInstanceName))

fun DrtGetInstanceName(hDrt: CValuesRef<*>?, ulcbInstanceNameSize: UInt, pwzDrtInstanceName: CValuesRef<*>?): Int = memScoped { DrtGetInstanceName(hDrt?.getPointer(this), ulcbInstanceNameSize, pwzDrtInstanceName?.getPointer(this)) }

fun DrtGetInstanceNameSize(hDrt: CPointer<*>?, pulcbInstanceNameSize: CPointer<*>?): Int = proc(procs, 171, "drt.dll", "DrtGetInstanceNameSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDrt), address(pulcbInstanceNameSize))

fun DrtGetInstanceNameSize(hDrt: CValuesRef<*>?, pulcbInstanceNameSize: CValuesRef<*>?): Int = memScoped { DrtGetInstanceNameSize(hDrt?.getPointer(this), pulcbInstanceNameSize?.getPointer(this)) }

fun PeerDistStartup(dwVersionRequested: UInt, phPeerDist: CPointer<*>?, pdwSupportedVersion: CPointer<*>?): UInt = proc(procs, 172, "PeerDist.dll", "PeerDistStartup").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwVersionRequested.toInt(), address(phPeerDist), address(pdwSupportedVersion)).toUInt()

fun PeerDistStartup(dwVersionRequested: UInt, phPeerDist: CValuesRef<*>?, pdwSupportedVersion: CValuesRef<*>?): UInt = memScoped { PeerDistStartup(dwVersionRequested, phPeerDist?.getPointer(this), pdwSupportedVersion?.getPointer(this)) }

fun PeerDistShutdown(hPeerDist: Long): UInt = proc(procs, 173, "PeerDist.dll", "PeerDistShutdown").toCPointer<CFunction<(Long) -> Int>>()!!(hPeerDist).toUInt()

fun PeerDistGetStatus(hPeerDist: Long, pPeerDistStatus: CPointer<*>?): UInt = proc(procs, 174, "PeerDist.dll", "PeerDistGetStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hPeerDist, address(pPeerDistStatus)).toUInt()

fun PeerDistGetStatus(hPeerDist: Long, pPeerDistStatus: CValuesRef<*>?): UInt = memScoped { PeerDistGetStatus(hPeerDist, pPeerDistStatus?.getPointer(this)) }

fun PeerDistRegisterForStatusChangeNotification(hPeerDist: Long, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, lpOverlapped: CPointer<*>?, pPeerDistStatus: CPointer<*>?): UInt = proc(procs, 175, "PeerDist.dll", "PeerDistRegisterForStatusChangeNotification").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, address(hCompletionPort), ulCompletionKey.toLong(), address(lpOverlapped), address(pPeerDistStatus)).toUInt()

fun PeerDistRegisterForStatusChangeNotification(hPeerDist: Long, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, lpOverlapped: CValuesRef<*>?, pPeerDistStatus: CValuesRef<*>?): UInt = memScoped { PeerDistRegisterForStatusChangeNotification(hPeerDist, hCompletionPort?.getPointer(this), ulCompletionKey, lpOverlapped?.getPointer(this), pPeerDistStatus?.getPointer(this)) }

fun PeerDistUnregisterForStatusChangeNotification(hPeerDist: Long): UInt = proc(procs, 176, "PeerDist.dll", "PeerDistUnregisterForStatusChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(hPeerDist).toUInt()

fun PeerDistServerPublishStream(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CPointer<*>?, cbContentLength: ULong, pPublishOptions: CPointer<*>?, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, phStream: CPointer<*>?): UInt = proc(procs, 177, "PeerDist.dll", "PeerDistServerPublishStream").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, cbContentIdentifier.toInt(), address(pContentIdentifier), cbContentLength.toLong(), address(pPublishOptions), address(hCompletionPort), ulCompletionKey.toLong(), address(phStream)).toUInt()

fun PeerDistServerPublishStream(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CValuesRef<*>?, cbContentLength: ULong, pPublishOptions: CValuesRef<*>?, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, phStream: CValuesRef<*>?): UInt = memScoped { PeerDistServerPublishStream(hPeerDist, cbContentIdentifier, pContentIdentifier?.getPointer(this), cbContentLength, pPublishOptions?.getPointer(this), hCompletionPort?.getPointer(this), ulCompletionKey, phStream?.getPointer(this)) }

fun PeerDistServerPublishAddToStream(hPeerDist: Long, hStream: Long, cbNumberOfBytes: UInt, pBuffer: CPointer<*>?, lpOverlapped: CPointer<*>?): UInt = proc(procs, 178, "PeerDist.dll", "PeerDistServerPublishAddToStream").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hPeerDist, hStream, cbNumberOfBytes.toInt(), address(pBuffer), address(lpOverlapped)).toUInt()

fun PeerDistServerPublishAddToStream(hPeerDist: Long, hStream: Long, cbNumberOfBytes: UInt, pBuffer: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistServerPublishAddToStream(hPeerDist, hStream, cbNumberOfBytes, pBuffer?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun PeerDistServerPublishCompleteStream(hPeerDist: Long, hStream: Long, lpOverlapped: CPointer<*>?): UInt = proc(procs, 179, "PeerDist.dll", "PeerDistServerPublishCompleteStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hPeerDist, hStream, address(lpOverlapped)).toUInt()

fun PeerDistServerPublishCompleteStream(hPeerDist: Long, hStream: Long, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistServerPublishCompleteStream(hPeerDist, hStream, lpOverlapped?.getPointer(this)) }

fun PeerDistServerCloseStreamHandle(hPeerDist: Long, hStream: Long): UInt = proc(procs, 180, "PeerDist.dll", "PeerDistServerCloseStreamHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hPeerDist, hStream).toUInt()

fun PeerDistServerUnpublish(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CPointer<*>?): UInt = proc(procs, 181, "PeerDist.dll", "PeerDistServerUnpublish").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hPeerDist, cbContentIdentifier.toInt(), address(pContentIdentifier)).toUInt()

fun PeerDistServerUnpublish(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CValuesRef<*>?): UInt = memScoped { PeerDistServerUnpublish(hPeerDist, cbContentIdentifier, pContentIdentifier?.getPointer(this)) }

fun PeerDistServerOpenContentInformation(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CPointer<*>?, ullContentOffset: ULong, cbContentLength: ULong, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, phContentInfo: CPointer<*>?): UInt = proc(procs, 182, "PeerDist.dll", "PeerDistServerOpenContentInformation").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, cbContentIdentifier.toInt(), address(pContentIdentifier), ullContentOffset.toLong(), cbContentLength.toLong(), address(hCompletionPort), ulCompletionKey.toLong(), address(phContentInfo)).toUInt()

fun PeerDistServerOpenContentInformation(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CValuesRef<*>?, ullContentOffset: ULong, cbContentLength: ULong, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, phContentInfo: CValuesRef<*>?): UInt = memScoped { PeerDistServerOpenContentInformation(hPeerDist, cbContentIdentifier, pContentIdentifier?.getPointer(this), ullContentOffset, cbContentLength, hCompletionPort?.getPointer(this), ulCompletionKey, phContentInfo?.getPointer(this)) }

fun PeerDistServerRetrieveContentInformation(hPeerDist: Long, hContentInfo: Long, cbMaxNumberOfBytes: UInt, pBuffer: CPointer<*>?, lpOverlapped: CPointer<*>?): UInt = proc(procs, 183, "PeerDist.dll", "PeerDistServerRetrieveContentInformation").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hPeerDist, hContentInfo, cbMaxNumberOfBytes.toInt(), address(pBuffer), address(lpOverlapped)).toUInt()

fun PeerDistServerRetrieveContentInformation(hPeerDist: Long, hContentInfo: Long, cbMaxNumberOfBytes: UInt, pBuffer: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistServerRetrieveContentInformation(hPeerDist, hContentInfo, cbMaxNumberOfBytes, pBuffer?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun PeerDistServerCloseContentInformation(hPeerDist: Long, hContentInfo: Long): UInt = proc(procs, 184, "PeerDist.dll", "PeerDistServerCloseContentInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hPeerDist, hContentInfo).toUInt()

fun PeerDistServerCancelAsyncOperation(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CPointer<*>?, pOverlapped: CPointer<*>?): UInt = proc(procs, 185, "PeerDist.dll", "PeerDistServerCancelAsyncOperation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hPeerDist, cbContentIdentifier.toInt(), address(pContentIdentifier), address(pOverlapped)).toUInt()

fun PeerDistServerCancelAsyncOperation(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistServerCancelAsyncOperation(hPeerDist, cbContentIdentifier, pContentIdentifier?.getPointer(this), pOverlapped?.getPointer(this)) }

fun PeerDistClientOpenContent(hPeerDist: Long, pContentTag: CPointer<*>?, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, phContentHandle: CPointer<*>?): UInt = proc(procs, 186, "PeerDist.dll", "PeerDistClientOpenContent").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, address(pContentTag), address(hCompletionPort), ulCompletionKey.toLong(), address(phContentHandle)).toUInt()

fun PeerDistClientOpenContent(hPeerDist: Long, pContentTag: CValuesRef<*>?, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, phContentHandle: CValuesRef<*>?): UInt = memScoped { PeerDistClientOpenContent(hPeerDist, pContentTag?.getPointer(this), hCompletionPort?.getPointer(this), ulCompletionKey, phContentHandle?.getPointer(this)) }

fun PeerDistClientCloseContent(hPeerDist: Long, hContentHandle: Long): UInt = proc(procs, 187, "PeerDist.dll", "PeerDistClientCloseContent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hPeerDist, hContentHandle).toUInt()

fun PeerDistClientAddContentInformation(hPeerDist: Long, hContentHandle: Long, cbNumberOfBytes: UInt, pBuffer: CPointer<*>?, lpOverlapped: CPointer<*>?): UInt = proc(procs, 188, "PeerDist.dll", "PeerDistClientAddContentInformation").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hPeerDist, hContentHandle, cbNumberOfBytes.toInt(), address(pBuffer), address(lpOverlapped)).toUInt()

fun PeerDistClientAddContentInformation(hPeerDist: Long, hContentHandle: Long, cbNumberOfBytes: UInt, pBuffer: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientAddContentInformation(hPeerDist, hContentHandle, cbNumberOfBytes, pBuffer?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun PeerDistClientCompleteContentInformation(hPeerDist: Long, hContentHandle: Long, lpOverlapped: CPointer<*>?): UInt = proc(procs, 189, "PeerDist.dll", "PeerDistClientCompleteContentInformation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hPeerDist, hContentHandle, address(lpOverlapped)).toUInt()

fun PeerDistClientCompleteContentInformation(hPeerDist: Long, hContentHandle: Long, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientCompleteContentInformation(hPeerDist, hContentHandle, lpOverlapped?.getPointer(this)) }

fun PeerDistClientAddData(hPeerDist: Long, hContentHandle: Long, cbNumberOfBytes: UInt, pBuffer: CPointer<*>?, lpOverlapped: CPointer<*>?): UInt = proc(procs, 190, "PeerDist.dll", "PeerDistClientAddData").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hPeerDist, hContentHandle, cbNumberOfBytes.toInt(), address(pBuffer), address(lpOverlapped)).toUInt()

fun PeerDistClientAddData(hPeerDist: Long, hContentHandle: Long, cbNumberOfBytes: UInt, pBuffer: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientAddData(hPeerDist, hContentHandle, cbNumberOfBytes, pBuffer?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun PeerDistClientBlockRead(hPeerDist: Long, hContentHandle: Long, cbMaxNumberOfBytes: UInt, pBuffer: CPointer<*>?, dwTimeoutInMilliseconds: UInt, lpOverlapped: CPointer<*>?): UInt = proc(procs, 191, "PeerDist.dll", "PeerDistClientBlockRead").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(hPeerDist, hContentHandle, cbMaxNumberOfBytes.toInt(), address(pBuffer), dwTimeoutInMilliseconds.toInt(), address(lpOverlapped)).toUInt()

fun PeerDistClientBlockRead(hPeerDist: Long, hContentHandle: Long, cbMaxNumberOfBytes: UInt, pBuffer: CValuesRef<*>?, dwTimeoutInMilliseconds: UInt, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientBlockRead(hPeerDist, hContentHandle, cbMaxNumberOfBytes, pBuffer?.getPointer(this), dwTimeoutInMilliseconds, lpOverlapped?.getPointer(this)) }

fun PeerDistClientStreamRead(hPeerDist: Long, hContentHandle: Long, cbMaxNumberOfBytes: UInt, pBuffer: CPointer<*>?, dwTimeoutInMilliseconds: UInt, lpOverlapped: CPointer<*>?): UInt = proc(procs, 192, "PeerDist.dll", "PeerDistClientStreamRead").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(hPeerDist, hContentHandle, cbMaxNumberOfBytes.toInt(), address(pBuffer), dwTimeoutInMilliseconds.toInt(), address(lpOverlapped)).toUInt()

fun PeerDistClientStreamRead(hPeerDist: Long, hContentHandle: Long, cbMaxNumberOfBytes: UInt, pBuffer: CValuesRef<*>?, dwTimeoutInMilliseconds: UInt, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientStreamRead(hPeerDist, hContentHandle, cbMaxNumberOfBytes, pBuffer?.getPointer(this), dwTimeoutInMilliseconds, lpOverlapped?.getPointer(this)) }

fun PeerDistClientFlushContent(hPeerDist: Long, pContentTag: CPointer<*>?, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, lpOverlapped: CPointer<*>?): UInt = proc(procs, 193, "PeerDist.dll", "PeerDistClientFlushContent").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, address(pContentTag), address(hCompletionPort), ulCompletionKey.toLong(), address(lpOverlapped)).toUInt()

fun PeerDistClientFlushContent(hPeerDist: Long, pContentTag: CValuesRef<*>?, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, lpOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientFlushContent(hPeerDist, pContentTag?.getPointer(this), hCompletionPort?.getPointer(this), ulCompletionKey, lpOverlapped?.getPointer(this)) }

fun PeerDistClientCancelAsyncOperation(hPeerDist: Long, hContentHandle: Long, pOverlapped: CPointer<*>?): UInt = proc(procs, 194, "PeerDist.dll", "PeerDistClientCancelAsyncOperation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hPeerDist, hContentHandle, address(pOverlapped)).toUInt()

fun PeerDistClientCancelAsyncOperation(hPeerDist: Long, hContentHandle: Long, pOverlapped: CValuesRef<*>?): UInt = memScoped { PeerDistClientCancelAsyncOperation(hPeerDist, hContentHandle, pOverlapped?.getPointer(this)) }

fun PeerDistGetStatusEx(hPeerDist: Long, pPeerDistStatus: CPointer<*>?): UInt = proc(procs, 195, "PeerDist.dll", "PeerDistGetStatusEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hPeerDist, address(pPeerDistStatus)).toUInt()

fun PeerDistGetStatusEx(hPeerDist: Long, pPeerDistStatus: CValuesRef<*>?): UInt = memScoped { PeerDistGetStatusEx(hPeerDist, pPeerDistStatus?.getPointer(this)) }

fun PeerDistRegisterForStatusChangeNotificationEx(hPeerDist: Long, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, lpOverlapped: CPointer<*>?, pPeerDistStatus: CPointer<*>?): UInt = proc(procs, 196, "PeerDist.dll", "PeerDistRegisterForStatusChangeNotificationEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, address(hCompletionPort), ulCompletionKey.toLong(), address(lpOverlapped), address(pPeerDistStatus)).toUInt()

fun PeerDistRegisterForStatusChangeNotificationEx(hPeerDist: Long, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, lpOverlapped: CValuesRef<*>?, pPeerDistStatus: CValuesRef<*>?): UInt = memScoped { PeerDistRegisterForStatusChangeNotificationEx(hPeerDist, hCompletionPort?.getPointer(this), ulCompletionKey, lpOverlapped?.getPointer(this), pPeerDistStatus?.getPointer(this)) }

fun PeerDistGetOverlappedResult(lpOverlapped: CPointer<*>?, lpNumberOfBytesTransferred: CPointer<*>?, bWait: Int): Int = proc(procs, 197, "PeerDist.dll", "PeerDistGetOverlappedResult").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpOverlapped), address(lpNumberOfBytesTransferred), bWait)

fun PeerDistGetOverlappedResult(lpOverlapped: CValuesRef<*>?, lpNumberOfBytesTransferred: CValuesRef<*>?, bWait: Int): Int = memScoped { PeerDistGetOverlappedResult(lpOverlapped?.getPointer(this), lpNumberOfBytesTransferred?.getPointer(this), bWait) }

fun PeerDistServerOpenContentInformationEx(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CPointer<*>?, ullContentOffset: ULong, cbContentLength: ULong, pRetrievalOptions: CPointer<*>?, hCompletionPort: CPointer<*>?, ulCompletionKey: ULong, phContentInfo: CPointer<*>?): UInt = proc(procs, 198, "PeerDist.dll", "PeerDistServerOpenContentInformationEx").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hPeerDist, cbContentIdentifier.toInt(), address(pContentIdentifier), ullContentOffset.toLong(), cbContentLength.toLong(), address(pRetrievalOptions), address(hCompletionPort), ulCompletionKey.toLong(), address(phContentInfo)).toUInt()

fun PeerDistServerOpenContentInformationEx(hPeerDist: Long, cbContentIdentifier: UInt, pContentIdentifier: CValuesRef<*>?, ullContentOffset: ULong, cbContentLength: ULong, pRetrievalOptions: CValuesRef<*>?, hCompletionPort: CValuesRef<*>?, ulCompletionKey: ULong, phContentInfo: CValuesRef<*>?): UInt = memScoped { PeerDistServerOpenContentInformationEx(hPeerDist, cbContentIdentifier, pContentIdentifier?.getPointer(this), ullContentOffset, cbContentLength, pRetrievalOptions?.getPointer(this), hCompletionPort?.getPointer(this), ulCompletionKey, phContentInfo?.getPointer(this)) }

fun PeerDistClientGetInformationByHandle(hPeerDist: Long, hContentHandle: Long, PeerDistClientInfoClass: Int, dwBufferSize: UInt, lpInformation: CPointer<*>?): UInt = proc(procs, 199, "PeerDist.dll", "PeerDistClientGetInformationByHandle").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hPeerDist, hContentHandle, PeerDistClientInfoClass, dwBufferSize.toInt(), address(lpInformation)).toUInt()

fun PeerDistClientGetInformationByHandle(hPeerDist: Long, hContentHandle: Long, PeerDistClientInfoClass: Int, dwBufferSize: UInt, lpInformation: CValuesRef<*>?): UInt = memScoped { PeerDistClientGetInformationByHandle(hPeerDist, hContentHandle, PeerDistClientInfoClass, dwBufferSize, lpInformation?.getPointer(this)) }

class DRT_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    val socketAddress: windows.win32.networking.winsock.SOCKADDR_STORAGE get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var nearness: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var latency: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
}

typealias DRT_ADDRESS_FLAGS = Int

const val DRT_ADDRESS_FLAG_ACCEPTED: Int = 1

const val DRT_ADDRESS_FLAG_REJECTED: Int = 2

const val DRT_ADDRESS_FLAG_UNREACHABLE: Int = 4

const val DRT_ADDRESS_FLAG_LOOP: Int = 8

const val DRT_ADDRESS_FLAG_TOO_BUSY: Int = 16

const val DRT_ADDRESS_FLAG_BAD_VALIDATE_ID: Int = 32

const val DRT_ADDRESS_FLAG_SUSPECT_UNREGISTERED_ID: Int = 64

const val DRT_ADDRESS_FLAG_INQUIRE: Int = 128

class DRT_ADDRESS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var AddressCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AddressList: CPointer<DRT_ADDRESS> get() = arrayMemberAt(8L)
}

class DRT_BOOTSTRAP_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Attach: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Detach: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var InitResolve: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var IssueResolve: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EndResolve: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var Register: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var Unregister: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class DRT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DRT_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        class _leafsetKeyChange_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 8)

            var change: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val localKey: DRT_DATA get() = memberAt(8L)
            val remoteKey: DRT_DATA get() = memberAt(24L)
        }

        class _registrationStateChange_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var state: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val localKey: DRT_DATA get() = memberAt(8L)
        }

        class _statusChange_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            class _bootstrapAddresses_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(16, 8)

                var cntAddress: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var pAddresses: COpaquePointer?
                    get() = memberAt<COpaquePointerVar>(8L).value
                    set(value) {
                        memberAt<COpaquePointerVar>(8L).value = value
                    }
            }

            var status: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val bootstrapAddresses: _bootstrapAddresses_e__Struct get() = memberAt(8L)
        }

        val leafsetKeyChange: _leafsetKeyChange_e__Struct get() = memberAt(0L)
        val registrationStateChange: _registrationStateChange_e__Struct get() = memberAt(0L)
        val statusChange: _statusChange_e__Struct get() = memberAt(0L)
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias DRT_EVENT_TYPE = Int

const val DRT_EVENT_STATUS_CHANGED: Int = 0

const val DRT_EVENT_LEAFSET_KEY_CHANGED: Int = 1

const val DRT_EVENT_REGISTRATION_STATE_CHANGED: Int = 2

typealias DRT_LEAFSET_KEY_CHANGE_TYPE = Int

const val DRT_LEAFSET_KEY_ADDED: Int = 0

const val DRT_LEAFSET_KEY_DELETED: Int = 1

typealias DRT_MATCH_TYPE = Int

const val DRT_MATCH_EXACT: Int = 0

const val DRT_MATCH_NEAR: Int = 1

const val DRT_MATCH_INTERMEDIATE: Int = 2

class DRT_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val key: DRT_DATA get() = memberAt(0L)
    val appData: DRT_DATA get() = memberAt(16L)
}

typealias DRT_REGISTRATION_STATE = Int

const val DRT_REGISTRATION_STATE_UNRESOLVEABLE: Int = 1

typealias DRT_SCOPE = Int

const val DRT_GLOBAL_SCOPE: Int = 1

const val DRT_SITE_LOCAL_SCOPE: Int = 2

const val DRT_LINK_LOCAL_SCOPE: Int = 3

class DRT_SEARCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fIterative: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fAllowCurrentInstanceMatch: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fAnyMatchInRange: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cMaxEndpoints: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pMaximumKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pMinimumKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DRT_SEARCH_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val registration: DRT_REGISTRATION get() = memberAt(16L)
}

typealias DRT_SECURITY_MODE = Int

const val DRT_SECURE_RESOLVE: Int = 0

const val DRT_SECURE_MEMBERSHIP: Int = 1

const val DRT_SECURE_CONFIDENTIALPAYLOAD: Int = 2

class DRT_SECURITY_PROVIDER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Attach: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Detach: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var RegisterKey: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var UnregisterKey: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var ValidateAndUnpackPayload: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var SecureAndPackPayload: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FreeData: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var EncryptData: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var DecryptData: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var GetSerializedCredential: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var ValidateRemoteCredential: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var SignData: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var VerifyData: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
}

class DRT_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bProtocolMajorVersion: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bProtocolMinorVersion: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var ulMaxRoutingAddresses: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwzDrtInstancePrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hTransport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pSecurityProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pBootstrapProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var eSecurityMode: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

typealias DRT_STATUS = Int

const val DRT_ACTIVE: Int = 0

const val DRT_ALONE: Int = 1

const val DRT_NO_NETWORK: Int = 10

const val DRT_FAULTED: Int = 20

class PEERDIST_CLIENT_BASIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var fFlashCrowd: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias PEERDIST_CLIENT_INFO_BY_HANDLE_CLASS = Int

const val PeerDistClientBasicInfo: Int = 0

const val MaximumPeerDistClientInfoByHandlesClass: Int = 1

class PEERDIST_CONTENT_TAG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Data: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class PEERDIST_PUBLICATION_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PEERDIST_RETRIEVAL_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwContentInfoMinVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwContentInfoMaxVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias PEERDIST_RETRIEVAL_OPTIONS_CONTENTINFO_VERSION_VALUE = UInt

const val PEERDIST_RETRIEVAL_OPTIONS_CONTENTINFO_VERSION_1: UInt = 0x1u

const val PEERDIST_RETRIEVAL_OPTIONS_CONTENTINFO_VERSION_2: UInt = 0x2u

const val PEERDIST_RETRIEVAL_OPTIONS_CONTENTINFO_VERSION: UInt = 0x2u

typealias PEERDIST_STATUS = Int

const val PEERDIST_STATUS_DISABLED: Int = 0

const val PEERDIST_STATUS_UNAVAILABLE: Int = 1

const val PEERDIST_STATUS_AVAILABLE: Int = 2

class PEERDIST_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwMinVer: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxVer: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class PEER_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val sin6: windows.win32.networking.winsock.SOCKADDR_IN6 get() = memberAt(4L)
}

class PEER_APPLICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val id: GUID get() = memberAt(0L)
    val data: PEER_DATA get() = memberAt(16L)
    var pwzDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PEER_APPLICATION_REGISTRATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val application: PEER_APPLICATION get() = memberAt(0L)
    var pwzApplicationToLaunch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwzApplicationArguments: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwPublicationScope: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias PEER_APPLICATION_REGISTRATION_TYPE = Int

const val PEER_APPLICATION_CURRENT_USER: Int = 0

const val PEER_APPLICATION_ALL_USERS: Int = 1

class PEER_APP_LAUNCH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pInvitation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias PEER_CHANGE_TYPE = Int

const val PEER_CHANGE_ADDED: Int = 0

const val PEER_CHANGE_DELETED: Int = 1

const val PEER_CHANGE_UPDATED: Int = 2

class PEER_COLLAB_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val watchListChangedData: PEER_EVENT_WATCHLIST_CHANGED_DATA get() = memberAt(0L)
        val presenceChangedData: PEER_EVENT_PRESENCE_CHANGED_DATA get() = memberAt(0L)
        val applicationChangedData: PEER_EVENT_APPLICATION_CHANGED_DATA get() = memberAt(0L)
        val objectChangedData: PEER_EVENT_OBJECT_CHANGED_DATA get() = memberAt(0L)
        val endpointChangedData: PEER_EVENT_ENDPOINT_CHANGED_DATA get() = memberAt(0L)
        val peopleNearMeChangedData: PEER_EVENT_PEOPLE_NEAR_ME_CHANGED_DATA get() = memberAt(0L)
        val requestStatusChangedData: PEER_EVENT_REQUEST_STATUS_CHANGED_DATA get() = memberAt(0L)
    }

    var eventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class PEER_COLLAB_EVENT_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var eventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PEER_COLLAB_EVENT_TYPE = Int

const val PEER_EVENT_WATCHLIST_CHANGED: Int = 1

const val PEER_EVENT_ENDPOINT_CHANGED: Int = 2

const val PEER_EVENT_ENDPOINT_PRESENCE_CHANGED: Int = 3

const val PEER_EVENT_ENDPOINT_APPLICATION_CHANGED: Int = 4

const val PEER_EVENT_ENDPOINT_OBJECT_CHANGED: Int = 5

const val PEER_EVENT_MY_ENDPOINT_CHANGED: Int = 6

const val PEER_EVENT_MY_PRESENCE_CHANGED: Int = 7

const val PEER_EVENT_MY_APPLICATION_CHANGED: Int = 8

const val PEER_EVENT_MY_OBJECT_CHANGED: Int = 9

const val PEER_EVENT_PEOPLE_NEAR_ME_CHANGED: Int = 10

const val PEER_EVENT_REQUEST_STATUS_CHANGED: Int = 11

typealias PEER_CONNECTION_FLAGS = Int

const val PEER_CONNECTION_NEIGHBOR: Int = 1

const val PEER_CONNECTION_DIRECT: Int = 2

class PEER_CONNECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ullConnectionId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullNodeId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var pwzPeerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val address: PEER_ADDRESS get() = memberAt(32L)
}

typealias PEER_CONNECTION_STATUS = Int

const val PEER_CONNECTED: Int = 1

const val PEER_DISCONNECTED: Int = 2

const val PEER_CONNECTION_FAILED: Int = 3

class PEER_CONTACT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pwzPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwzNickName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwzDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzEmailAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fWatch: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var WatcherPermissions: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val credentials: PEER_DATA get() = memberAt(40L)
}

class PEER_CREDENTIAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwzFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzIssuerPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwzIssuerFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ftValidityStart: platform.windows.FILETIME get() = memberAt(40L)
    val ftValidityEnd: platform.windows.FILETIME get() = memberAt(48L)
    var cRoles: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pRoles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PEER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PEER_ENDPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val address: PEER_ADDRESS get() = memberAt(0L)
    var pwzEndpointName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PEER_EVENT_APPLICATION_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pApplication: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PEER_EVENT_CONNECTION_CHANGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ullConnectionId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullNodeId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullNextConnectionId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var hrConnectionFailedReason: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class PEER_EVENT_ENDPOINT_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PEER_EVENT_INCOMING_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ullConnectionId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val type: GUID get() = memberAt(16L)
    val data: PEER_DATA get() = memberAt(32L)
}

class PEER_EVENT_MEMBER_CHANGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pwzIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PEER_EVENT_NODE_CHANGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ullNodeId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pwzPeerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PEER_EVENT_OBJECT_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PEER_EVENT_PEOPLE_NEAR_ME_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var changeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pPeopleNearMe: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PEER_EVENT_PRESENCE_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pPresenceInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PEER_EVENT_RECORD_CHANGE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val recordId: GUID get() = memberAt(8L)
    val recordType: GUID get() = memberAt(24L)
}

class PEER_EVENT_REQUEST_STATUS_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hrChange: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class PEER_EVENT_SYNCHRONIZED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val recordType: GUID get() = memberAt(4L)
}

class PEER_EVENT_WATCHLIST_CHANGED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pContact: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var changeType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class PEER_GRAPH_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        var dwStatus: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val incomingData: PEER_EVENT_INCOMING_DATA get() = memberAt(0L)
        val recordChangeData: PEER_EVENT_RECORD_CHANGE_DATA get() = memberAt(0L)
        val connectionChangeData: PEER_EVENT_CONNECTION_CHANGE_DATA get() = memberAt(0L)
        val nodeChangeData: PEER_EVENT_NODE_CHANGE_DATA get() = memberAt(0L)
        val synchronizedData: PEER_EVENT_SYNCHRONIZED_DATA get() = memberAt(0L)
    }

    var eventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class PEER_GRAPH_EVENT_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var eventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PEER_GRAPH_EVENT_TYPE = Int

const val PEER_GRAPH_EVENT_STATUS_CHANGED: Int = 1

const val PEER_GRAPH_EVENT_PROPERTY_CHANGED: Int = 2

const val PEER_GRAPH_EVENT_RECORD_CHANGED: Int = 3

const val PEER_GRAPH_EVENT_DIRECT_CONNECTION: Int = 4

const val PEER_GRAPH_EVENT_NEIGHBOR_CONNECTION: Int = 5

const val PEER_GRAPH_EVENT_INCOMING_DATA: Int = 6

const val PEER_GRAPH_EVENT_CONNECTION_REQUIRED: Int = 7

const val PEER_GRAPH_EVENT_NODE_CHANGED: Int = 8

const val PEER_GRAPH_EVENT_SYNCHRONIZED: Int = 9

class PEER_GRAPH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwScope: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxRecordSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pwzGraphId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzCreatorId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwzFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwzComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ulPresenceLifetime: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cPresenceMax: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

typealias PEER_GRAPH_PROPERTY_FLAGS = Int

const val PEER_GRAPH_PROPERTY_HEARTBEATS: Int = 1

const val PEER_GRAPH_PROPERTY_DEFER_EXPIRATION: Int = 2

typealias PEER_GRAPH_SCOPE = Int

const val PEER_GRAPH_SCOPE_ANY: Int = 0

const val PEER_GRAPH_SCOPE_GLOBAL: Int = 1

const val PEER_GRAPH_SCOPE_SITELOCAL: Int = 2

const val PEER_GRAPH_SCOPE_LINKLOCAL: Int = 3

const val PEER_GRAPH_SCOPE_LOOPBACK: Int = 4

typealias PEER_GRAPH_STATUS_FLAGS = Int

const val PEER_GRAPH_STATUS_LISTENING: Int = 1

const val PEER_GRAPH_STATUS_HAS_CONNECTIONS: Int = 2

const val PEER_GRAPH_STATUS_SYNCHRONIZED: Int = 4

typealias PEER_GROUP_AUTHENTICATION_SCHEME = Int

const val PEER_GROUP_GMC_AUTHENTICATION: Int = 1

const val PEER_GROUP_PASSWORD_AUTHENTICATION: Int = 2

class PEER_GROUP_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        var dwStatus: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val incomingData: PEER_EVENT_INCOMING_DATA get() = memberAt(0L)
        val recordChangeData: PEER_EVENT_RECORD_CHANGE_DATA get() = memberAt(0L)
        val connectionChangeData: PEER_EVENT_CONNECTION_CHANGE_DATA get() = memberAt(0L)
        val memberChangeData: PEER_EVENT_MEMBER_CHANGE_DATA get() = memberAt(0L)
        var hrConnectionFailedReason: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var eventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class PEER_GROUP_EVENT_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var eventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PEER_GROUP_EVENT_TYPE = Int

const val PEER_GROUP_EVENT_STATUS_CHANGED: Int = 1

const val PEER_GROUP_EVENT_PROPERTY_CHANGED: Int = 2

const val PEER_GROUP_EVENT_RECORD_CHANGED: Int = 3

const val PEER_GROUP_EVENT_DIRECT_CONNECTION: Int = 4

const val PEER_GROUP_EVENT_NEIGHBOR_CONNECTION: Int = 5

const val PEER_GROUP_EVENT_INCOMING_DATA: Int = 6

const val PEER_GROUP_EVENT_MEMBER_CHANGED: Int = 8

const val PEER_GROUP_EVENT_CONNECTION_FAILED: Int = 10

const val PEER_GROUP_EVENT_AUTHENTICATION_FAILED: Int = 11

typealias PEER_GROUP_ISSUE_CREDENTIAL_FLAGS = Int

const val PEER_GROUP_STORE_CREDENTIALS: Int = 1

class PEER_GROUP_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwzCloud: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwzClassifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzGroupPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwzCreatorPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwzFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwzComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ulMemberDataLifetime: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulPresenceLifetime: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwAuthenticationSchemes: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pwzGroupPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val groupPasswordRole: GUID get() = memberAt(80L)
}

typealias PEER_GROUP_PROPERTY_FLAGS = Int

const val PEER_MEMBER_DATA_OPTIONAL: Int = 1

const val PEER_DISABLE_PRESENCE: Int = 2

const val PEER_DEFER_EXPIRATION: Int = 4

typealias PEER_GROUP_STATUS = Int

const val PEER_GROUP_STATUS_LISTENING: Int = 1

const val PEER_GROUP_STATUS_HAS_CONNECTIONS: Int = 2

class PEER_INVITATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val applicationId: GUID get() = memberAt(0L)
    val applicationData: PEER_DATA get() = memberAt(16L)
    var pwzMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PEER_INVITATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwzCloudName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwScope: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCloudFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pwzGroupPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwzIssuerPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwzSubjectPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pwzGroupFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwzIssuerFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwzSubjectFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val ftValidityStart: platform.windows.FILETIME get() = memberAt(72L)
    val ftValidityEnd: platform.windows.FILETIME get() = memberAt(80L)
    var cRoles: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var pRoles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var cClassifiers: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var ppwzClassifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pSubjectPublicKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var authScheme: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
}

class PEER_INVITATION_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var action: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pwzMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hrExtendedInfo: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias PEER_INVITATION_RESPONSE_TYPE = Int

const val PEER_INVITATION_RESPONSE_DECLINED: Int = 0

const val PEER_INVITATION_RESPONSE_ACCEPTED: Int = 1

const val PEER_INVITATION_RESPONSE_EXPIRED: Int = 2

const val PEER_INVITATION_RESPONSE_ERROR: Int = 3

class PEER_MEMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pwzIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwzAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ullNodeId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var cAddresses: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pAddresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pCredentialInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias PEER_MEMBER_CHANGE_TYPE = Int

const val PEER_MEMBER_CONNECTED: Int = 1

const val PEER_MEMBER_DISCONNECTED: Int = 2

const val PEER_MEMBER_UPDATED: Int = 3

const val PEER_MEMBER_JOINED: Int = 4

const val PEER_MEMBER_LEFT: Int = 5

typealias PEER_MEMBER_FLAGS = Int

const val PEER_MEMBER_PRESENT: Int = 1

class PEER_NAME_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwzPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwzFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias PEER_NODE_CHANGE_TYPE = Int

const val PEER_NODE_CHANGE_CONNECTED: Int = 1

const val PEER_NODE_CHANGE_DISCONNECTED: Int = 2

const val PEER_NODE_CHANGE_UPDATED: Int = 3

class PEER_NODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ullNodeId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pwzPeerId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cAddresses: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pAddresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwzAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PEER_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val id: GUID get() = memberAt(0L)
    val data: PEER_DATA get() = memberAt(16L)
    var dwPublicationScope: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class PEER_PEOPLE_NEAR_ME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pwzNickName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val endpoint: PEER_ENDPOINT get() = memberAt(8L)
    val id: GUID get() = memberAt(48L)
}

class PEER_PNRP_CLOUD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwzCloudName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwScope: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwScopeId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class PEER_PNRP_ENDPOINT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pwzPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cAddresses: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ppAddresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val payload: PEER_DATA get() = memberAt(32L)
}

class PEER_PNRP_REGISTRATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pwzCloudName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwzPublishingIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cAddresses: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ppAddresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wPort: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var pwzComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val payload: PEER_DATA get() = memberAt(48L)
}

class PEER_PRESENCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pwzDescriptiveText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias PEER_PRESENCE_STATUS = Int

const val PEER_PRESENCE_OFFLINE: Int = 0

const val PEER_PRESENCE_OUT_TO_LUNCH: Int = 1

const val PEER_PRESENCE_AWAY: Int = 2

const val PEER_PRESENCE_BE_RIGHT_BACK: Int = 3

const val PEER_PRESENCE_IDLE: Int = 4

const val PEER_PRESENCE_BUSY: Int = 5

const val PEER_PRESENCE_ON_THE_PHONE: Int = 6

const val PEER_PRESENCE_ONLINE: Int = 7

typealias PEER_PUBLICATION_SCOPE = Int

const val PEER_PUBLICATION_SCOPE_NONE: Int = 0

const val PEER_PUBLICATION_SCOPE_NEAR_ME: Int = 1

const val PEER_PUBLICATION_SCOPE_INTERNET: Int = 2

const val PEER_PUBLICATION_SCOPE_ALL: Int = 3

class PEER_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val type: GUID get() = memberAt(4L)
    val id: GUID get() = memberAt(20L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pwzCreatorId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwzModifiedById: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwzAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val ftCreation: platform.windows.FILETIME get() = memberAt(72L)
    val ftExpiration: platform.windows.FILETIME get() = memberAt(80L)
    val ftLastModified: platform.windows.FILETIME get() = memberAt(88L)
    val securityData: PEER_DATA get() = memberAt(96L)
    val data: PEER_DATA get() = memberAt(112L)
}

typealias PEER_RECORD_CHANGE_TYPE = Int

const val PEER_RECORD_ADDED: Int = 1

const val PEER_RECORD_UPDATED: Int = 2

const val PEER_RECORD_DELETED: Int = 3

const val PEER_RECORD_EXPIRED: Int = 4

typealias PEER_RECORD_FLAGS = Int

const val PEER_RECORD_FLAG_AUTOREFRESH: Int = 1

const val PEER_RECORD_FLAG_DELETED: Int = 2

class PEER_SECURITY_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwzSspFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwzPackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbSecurityInfo: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pbSecurityInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnValidateRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pfnSecureRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnFreeSecurityData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnAuthFailed: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias PEER_SIGNIN_FLAGS = Int

const val PEER_SIGNIN_NONE: Int = 0

const val PEER_SIGNIN_NEAR_ME: Int = 1

const val PEER_SIGNIN_INTERNET: Int = 2

const val PEER_SIGNIN_ALL: Int = 3

class PEER_VERSION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wHighestVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias PEER_WATCH_PERMISSION = Int

const val PEER_WATCH_BLOCKED: Int = 0

const val PEER_WATCH_ALLOWED: Int = 1

class PNRPCLOUDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Cloud: PNRP_CLOUD_ID get() = memberAt(4L)
    var enCloudState: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var enCloudFlags: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class PNRPINFO_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpwszIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nMaxResolve: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwLifetime: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var enResolveCriteria: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val saHint: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(40L)
    var enNameState: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class PNRPINFO_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val blobPayload: windows.win32.system.com.BLOB get() = memberAt(0L)
        var pwszPayload: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpwszIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nMaxResolve: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwLifetime: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var enResolveCriteria: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val saHint: windows.win32.networking.winsock.SOCKET_ADDRESS get() = memberAt(40L)
    var enNameState: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var enExtendedPayloadType: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(64L)
}

typealias PNRP_CLOUD_FLAGS = Int

const val PNRP_CLOUD_NO_FLAGS: Int = 0

const val PNRP_CLOUD_NAME_LOCAL: Int = 1

const val PNRP_CLOUD_RESOLVE_ONLY: Int = 2

const val PNRP_CLOUD_FULL_PARTICIPANT: Int = 4

class PNRP_CLOUD_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var AddressFamily: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Scope: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ScopeId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias PNRP_CLOUD_STATE = Int

const val PNRP_CLOUD_STATE_VIRTUAL: Int = 0

const val PNRP_CLOUD_STATE_SYNCHRONISING: Int = 1

const val PNRP_CLOUD_STATE_ACTIVE: Int = 2

const val PNRP_CLOUD_STATE_DEAD: Int = 3

const val PNRP_CLOUD_STATE_DISABLED: Int = 4

const val PNRP_CLOUD_STATE_NO_NET: Int = 5

const val PNRP_CLOUD_STATE_ALONE: Int = 6

typealias PNRP_EXTENDED_PAYLOAD_TYPE = Int

const val PNRP_EXTENDED_PAYLOAD_TYPE_NONE: Int = 0

const val PNRP_EXTENDED_PAYLOAD_TYPE_BINARY: Int = 1

const val PNRP_EXTENDED_PAYLOAD_TYPE_STRING: Int = 2

typealias PNRP_REGISTERED_ID_STATE = Int

const val PNRP_REGISTERED_ID_STATE_OK: Int = 1

const val PNRP_REGISTERED_ID_STATE_PROBLEM: Int = 2

typealias PNRP_RESOLVE_CRITERIA = Int

const val PNRP_RESOLVE_CRITERIA_DEFAULT: Int = 0

const val PNRP_RESOLVE_CRITERIA_REMOTE_PEER_NAME: Int = 1

const val PNRP_RESOLVE_CRITERIA_NEAREST_REMOTE_PEER_NAME: Int = 2

const val PNRP_RESOLVE_CRITERIA_NON_CURRENT_PROCESS_PEER_NAME: Int = 3

const val PNRP_RESOLVE_CRITERIA_NEAREST_NON_CURRENT_PROCESS_PEER_NAME: Int = 4

const val PNRP_RESOLVE_CRITERIA_ANY_PEER_NAME: Int = 5

const val PNRP_RESOLVE_CRITERIA_NEAREST_PEER_NAME: Int = 6

typealias PNRP_SCOPE = Int

const val PNRP_SCOPE_ANY: Int = 0

const val PNRP_GLOBAL_SCOPE: Int = 1

const val PNRP_SITE_LOCAL_SCOPE: Int = 2

const val PNRP_LINK_LOCAL_SCOPE: Int = 3

