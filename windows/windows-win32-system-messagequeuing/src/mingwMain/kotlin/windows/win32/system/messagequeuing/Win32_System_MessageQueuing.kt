@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.messagequeuing

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(34)

const val PRLT: UInt = 0x0u

const val PRLE: UInt = 0x1u

const val PRGT: UInt = 0x2u

const val PRGE: UInt = 0x3u

const val PREQ: UInt = 0x4u

const val PRNE: UInt = 0x5u

const val QUERY_SORTASCEND: UInt = 0x0u

const val QUERY_SORTDESCEND: UInt = 0x1u

const val MQ_MOVE_ACCESS: UInt = 0x4u

const val MQ_ACTION_RECEIVE: UInt = 0x0u

const val MQ_ACTION_PEEK_CURRENT: UInt = 0x80000000u

const val MQ_ACTION_PEEK_NEXT: UInt = 0x80000001u

const val MQ_LOOKUP_PEEK_CURRENT: UInt = 0x40000010u

const val MQ_LOOKUP_PEEK_NEXT: UInt = 0x40000011u

const val MQ_LOOKUP_PEEK_PREV: UInt = 0x40000012u

const val MQ_LOOKUP_PEEK_FIRST: UInt = 0x40000014u

const val MQ_LOOKUP_PEEK_LAST: UInt = 0x40000018u

const val MQ_LOOKUP_RECEIVE_CURRENT: UInt = 0x40000020u

const val MQ_LOOKUP_RECEIVE_NEXT: UInt = 0x40000021u

const val MQ_LOOKUP_RECEIVE_PREV: UInt = 0x40000022u

const val MQ_LOOKUP_RECEIVE_FIRST: UInt = 0x40000024u

const val MQ_LOOKUP_RECEIVE_LAST: UInt = 0x40000028u

const val MQ_LOOKUP_RECEIVE_ALLOW_PEEK: UInt = 0x40000120u

const val PROPID_M_BASE: UInt = 0x0u

const val PROPID_M_CLASS: UInt = 0x1u

const val PROPID_M_MSGID: UInt = 0x2u

const val PROPID_M_CORRELATIONID: UInt = 0x3u

const val PROPID_M_PRIORITY: UInt = 0x4u

const val PROPID_M_DELIVERY: UInt = 0x5u

const val PROPID_M_ACKNOWLEDGE: UInt = 0x6u

const val PROPID_M_JOURNAL: UInt = 0x7u

const val PROPID_M_APPSPECIFIC: UInt = 0x8u

const val PROPID_M_BODY: UInt = 0x9u

const val PROPID_M_BODY_SIZE: UInt = 0xau

const val PROPID_M_LABEL: UInt = 0xbu

const val PROPID_M_LABEL_LEN: UInt = 0xcu

const val PROPID_M_TIME_TO_REACH_QUEUE: UInt = 0xdu

const val PROPID_M_TIME_TO_BE_RECEIVED: UInt = 0xeu

const val PROPID_M_RESP_QUEUE: UInt = 0xfu

const val PROPID_M_RESP_QUEUE_LEN: UInt = 0x10u

const val PROPID_M_ADMIN_QUEUE: UInt = 0x11u

const val PROPID_M_ADMIN_QUEUE_LEN: UInt = 0x12u

const val PROPID_M_VERSION: UInt = 0x13u

const val PROPID_M_SENDERID: UInt = 0x14u

const val PROPID_M_SENDERID_LEN: UInt = 0x15u

const val PROPID_M_SENDERID_TYPE: UInt = 0x16u

const val PROPID_M_PRIV_LEVEL: UInt = 0x17u

const val PROPID_M_AUTH_LEVEL: UInt = 0x18u

const val PROPID_M_AUTHENTICATED: UInt = 0x19u

const val PROPID_M_HASH_ALG: UInt = 0x1au

const val PROPID_M_ENCRYPTION_ALG: UInt = 0x1bu

const val PROPID_M_SENDER_CERT: UInt = 0x1cu

const val PROPID_M_SENDER_CERT_LEN: UInt = 0x1du

const val PROPID_M_SRC_MACHINE_ID: UInt = 0x1eu

const val PROPID_M_SENTTIME: UInt = 0x1fu

const val PROPID_M_ARRIVEDTIME: UInt = 0x20u

const val PROPID_M_DEST_QUEUE: UInt = 0x21u

const val PROPID_M_DEST_QUEUE_LEN: UInt = 0x22u

const val PROPID_M_EXTENSION: UInt = 0x23u

const val PROPID_M_EXTENSION_LEN: UInt = 0x24u

const val PROPID_M_SECURITY_CONTEXT: UInt = 0x25u

const val PROPID_M_CONNECTOR_TYPE: UInt = 0x26u

const val PROPID_M_XACT_STATUS_QUEUE: UInt = 0x27u

const val PROPID_M_XACT_STATUS_QUEUE_LEN: UInt = 0x28u

const val PROPID_M_TRACE: UInt = 0x29u

const val PROPID_M_BODY_TYPE: UInt = 0x2au

const val PROPID_M_DEST_SYMM_KEY: UInt = 0x2bu

const val PROPID_M_DEST_SYMM_KEY_LEN: UInt = 0x2cu

const val PROPID_M_SIGNATURE: UInt = 0x2du

const val PROPID_M_SIGNATURE_LEN: UInt = 0x2eu

const val PROPID_M_PROV_TYPE: UInt = 0x2fu

const val PROPID_M_PROV_NAME: UInt = 0x30u

const val PROPID_M_PROV_NAME_LEN: UInt = 0x31u

const val PROPID_M_FIRST_IN_XACT: UInt = 0x32u

const val PROPID_M_LAST_IN_XACT: UInt = 0x33u

const val PROPID_M_XACTID: UInt = 0x34u

const val PROPID_M_AUTHENTICATED_EX: UInt = 0x35u

const val PROPID_M_RESP_FORMAT_NAME: UInt = 0x36u

const val PROPID_M_RESP_FORMAT_NAME_LEN: UInt = 0x37u

const val PROPID_M_DEST_FORMAT_NAME: UInt = 0x3au

const val PROPID_M_DEST_FORMAT_NAME_LEN: UInt = 0x3bu

const val PROPID_M_LOOKUPID: UInt = 0x3cu

const val PROPID_M_SOAP_ENVELOPE: UInt = 0x3du

const val PROPID_M_SOAP_ENVELOPE_LEN: UInt = 0x3eu

const val PROPID_M_COMPOUND_MESSAGE: UInt = 0x3fu

const val PROPID_M_COMPOUND_MESSAGE_SIZE: UInt = 0x40u

const val PROPID_M_SOAP_HEADER: UInt = 0x41u

const val PROPID_M_SOAP_BODY: UInt = 0x42u

const val PROPID_M_DEADLETTER_QUEUE: UInt = 0x43u

const val PROPID_M_DEADLETTER_QUEUE_LEN: UInt = 0x44u

const val PROPID_M_ABORT_COUNT: UInt = 0x45u

const val PROPID_M_MOVE_COUNT: UInt = 0x46u

const val PROPID_M_LAST_MOVE_TIME: UInt = 0x4bu

const val PROPID_M_MSGID_SIZE: UInt = 0x14u

const val PROPID_M_CORRELATIONID_SIZE: UInt = 0x14u

const val PROPID_M_XACTID_SIZE: UInt = 0x14u

const val MQMSG_PRIV_LEVEL_BODY_AES: UInt = 0x5u

const val MQMSG_AUTHENTICATED_QM_MESSAGE: UInt = 0xbu

const val MQMSG_NOT_FIRST_IN_XACT: UInt = 0x0u

const val MQMSG_FIRST_IN_XACT: UInt = 0x1u

const val MQMSG_NOT_LAST_IN_XACT: UInt = 0x0u

const val MQMSG_LAST_IN_XACT: UInt = 0x1u

const val PROPID_Q_BASE: UInt = 0x64u

const val PROPID_Q_INSTANCE: UInt = 0x65u

const val PROPID_Q_TYPE: UInt = 0x66u

const val PROPID_Q_PATHNAME: UInt = 0x67u

const val PROPID_Q_JOURNAL: UInt = 0x68u

const val PROPID_Q_QUOTA: UInt = 0x69u

const val PROPID_Q_BASEPRIORITY: UInt = 0x6au

const val PROPID_Q_JOURNAL_QUOTA: UInt = 0x6bu

const val PROPID_Q_LABEL: UInt = 0x6cu

const val PROPID_Q_CREATE_TIME: UInt = 0x6du

const val PROPID_Q_MODIFY_TIME: UInt = 0x6eu

const val PROPID_Q_AUTHENTICATE: UInt = 0x6fu

const val PROPID_Q_PRIV_LEVEL: UInt = 0x70u

const val PROPID_Q_TRANSACTION: UInt = 0x71u

const val PROPID_Q_PATHNAME_DNS: UInt = 0x7cu

const val PROPID_Q_MULTICAST_ADDRESS: UInt = 0x7du

const val PROPID_Q_ADS_PATH: UInt = 0x7eu

val MQ_QTYPE_REPORT: CValue<GUID> get() = guidOf(0x55ee8f32u, 0xcce9u, 0x11cfu, 0xb1080020afd61ce9uL)

val MQ_QTYPE_TEST: CValue<GUID> get() = guidOf(0x55ee8f33u, 0xcce9u, 0x11cfu, 0xb1080020afd61ce9uL)

const val PROPID_QM_BASE: UInt = 0xc8u

const val PROPID_QM_SITE_ID: UInt = 0xc9u

const val PROPID_QM_MACHINE_ID: UInt = 0xcau

const val PROPID_QM_PATHNAME: UInt = 0xcbu

const val PROPID_QM_CONNECTION: UInt = 0xccu

const val PROPID_QM_ENCRYPTION_PK: UInt = 0xcdu

const val PROPID_QM_ENCRYPTION_PK_BASE: UInt = 0xe7u

const val PROPID_QM_ENCRYPTION_PK_ENHANCED: UInt = 0xe8u

const val PROPID_QM_PATHNAME_DNS: UInt = 0xe9u

const val PROPID_QM_ENCRYPTION_PK_AES: UInt = 0xf4u

const val PROPID_PC_BASE: UInt = 0x16a8u

const val PROPID_PC_VERSION: UInt = 0x16a9u

const val PROPID_PC_DS_ENABLED: UInt = 0x16aau

const val PROPID_MGMT_MSMQ_BASE: UInt = 0x0u

const val PROPID_MGMT_MSMQ_ACTIVEQUEUES: UInt = 0x1u

const val PROPID_MGMT_MSMQ_PRIVATEQ: UInt = 0x2u

const val PROPID_MGMT_MSMQ_DSSERVER: UInt = 0x3u

const val PROPID_MGMT_MSMQ_CONNECTED: UInt = 0x4u

const val PROPID_MGMT_MSMQ_TYPE: UInt = 0x5u

const val PROPID_MGMT_MSMQ_BYTES_IN_ALL_QUEUES: UInt = 0x6u

const val MSMQ_CONNECTED: String = "CONNECTED"

const val MSMQ_DISCONNECTED: String = "DISCONNECTED"

const val PROPID_MGMT_QUEUE_BASE: UInt = 0x0u

const val PROPID_MGMT_QUEUE_PATHNAME: UInt = 0x1u

const val PROPID_MGMT_QUEUE_FORMATNAME: UInt = 0x2u

const val PROPID_MGMT_QUEUE_TYPE: UInt = 0x3u

const val PROPID_MGMT_QUEUE_LOCATION: UInt = 0x4u

const val PROPID_MGMT_QUEUE_XACT: UInt = 0x5u

const val PROPID_MGMT_QUEUE_FOREIGN: UInt = 0x6u

const val PROPID_MGMT_QUEUE_MESSAGE_COUNT: UInt = 0x7u

const val PROPID_MGMT_QUEUE_BYTES_IN_QUEUE: UInt = 0x8u

const val PROPID_MGMT_QUEUE_JOURNAL_MESSAGE_COUNT: UInt = 0x9u

const val PROPID_MGMT_QUEUE_BYTES_IN_JOURNAL: UInt = 0xau

const val PROPID_MGMT_QUEUE_STATE: UInt = 0xbu

const val PROPID_MGMT_QUEUE_NEXTHOPS: UInt = 0xcu

const val PROPID_MGMT_QUEUE_EOD_LAST_ACK: UInt = 0xdu

const val PROPID_MGMT_QUEUE_EOD_LAST_ACK_TIME: UInt = 0xeu

const val PROPID_MGMT_QUEUE_EOD_LAST_ACK_COUNT: UInt = 0xfu

const val PROPID_MGMT_QUEUE_EOD_FIRST_NON_ACK: UInt = 0x10u

const val PROPID_MGMT_QUEUE_EOD_LAST_NON_ACK: UInt = 0x11u

const val PROPID_MGMT_QUEUE_EOD_NEXT_SEQ: UInt = 0x12u

const val PROPID_MGMT_QUEUE_EOD_NO_READ_COUNT: UInt = 0x13u

const val PROPID_MGMT_QUEUE_EOD_NO_ACK_COUNT: UInt = 0x14u

const val PROPID_MGMT_QUEUE_EOD_RESEND_TIME: UInt = 0x15u

const val PROPID_MGMT_QUEUE_EOD_RESEND_INTERVAL: UInt = 0x16u

const val PROPID_MGMT_QUEUE_EOD_RESEND_COUNT: UInt = 0x17u

const val PROPID_MGMT_QUEUE_EOD_SOURCE_INFO: UInt = 0x18u

const val PROPID_MGMT_QUEUE_CONNECTION_HISTORY: UInt = 0x19u

const val PROPID_MGMT_QUEUE_SUBQUEUE_COUNT: UInt = 0x1au

const val PROPID_MGMT_QUEUE_SUBQUEUE_NAMES: UInt = 0x1bu

const val PROPID_MGMT_QUEUE_USED_QUOTA: UInt = 0x8u

const val PROPID_MGMT_QUEUE_JOURNAL_USED_QUOTA: UInt = 0xau

const val MGMT_QUEUE_TYPE_PUBLIC: String = "PUBLIC"

const val MGMT_QUEUE_TYPE_PRIVATE: String = "PRIVATE"

const val MGMT_QUEUE_TYPE_MACHINE: String = "MACHINE"

const val MGMT_QUEUE_TYPE_CONNECTOR: String = "CONNECTOR"

const val MGMT_QUEUE_TYPE_MULTICAST: String = "MULTICAST"

const val MGMT_QUEUE_STATE_LOCAL: String = "LOCAL CONNECTION"

const val MGMT_QUEUE_STATE_NONACTIVE: String = "INACTIVE"

const val MGMT_QUEUE_STATE_WAITING: String = "WAITING"

const val MGMT_QUEUE_STATE_NEED_VALIDATE: String = "NEED VALIDATION"

const val MGMT_QUEUE_STATE_ONHOLD: String = "ONHOLD"

const val MGMT_QUEUE_STATE_CONNECTED: String = "CONNECTED"

const val MGMT_QUEUE_STATE_DISCONNECTING: String = "DISCONNECTING"

const val MGMT_QUEUE_STATE_DISCONNECTED: String = "DISCONNECTED"

const val MGMT_QUEUE_STATE_LOCKED: String = "LOCKED"

const val MGMT_QUEUE_LOCAL_LOCATION: String = "LOCAL"

const val MGMT_QUEUE_REMOTE_LOCATION: String = "REMOTE"

const val MGMT_QUEUE_UNKNOWN_TYPE: String = "UNKNOWN"

const val MGMT_QUEUE_CORRECT_TYPE: String = "YES"

const val MGMT_QUEUE_INCORRECT_TYPE: String = "NO"

const val MGMT_QUEUE_TRANSACTIONAL_TYPE: String = "YES"

const val MGMT_QUEUE_NOT_TRANSACTIONAL_TYPE: String = "NO"

const val MGMT_QUEUE_FOREIGN_TYPE: String = "YES"

const val MGMT_QUEUE_NOT_FOREIGN_TYPE: String = "NO"

const val MO_MACHINE_TOKEN: String = "MACHINE"

const val MO_QUEUE_TOKEN: String = "QUEUE"

const val MACHINE_ACTION_CONNECT: String = "CONNECT"

const val MACHINE_ACTION_DISCONNECT: String = "DISCONNECT"

const val MACHINE_ACTION_TIDY: String = "TIDY"

const val QUEUE_ACTION_PAUSE: String = "PAUSE"

const val QUEUE_ACTION_RESUME: String = "RESUME"

const val QUEUE_ACTION_EOD_RESEND: String = "EOD_RESEND"

const val LONG_LIVED: UInt = 0xfffffffeu

const val MQ_OK: Int = 0

const val MQ_ERROR_RESOLVE_ADDRESS: Int = -1072824167

const val MQ_ERROR_TOO_MANY_PROPERTIES: Int = -1072824166

const val MQ_ERROR_MESSAGE_NOT_AUTHENTICATED: Int = -1072824165

const val MQ_ERROR_MESSAGE_LOCKED_UNDER_TRANSACTION: Int = -1072824164

fun MQCreateQueue(pSecurityDescriptor: CPointer<*>?, pQueueProps: CPointer<*>?, lpwcsFormatName: CPointer<*>?, lpdwFormatNameLength: CPointer<*>?): Int = proc(procs, 0, "mqrt.dll", "MQCreateQueue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(pQueueProps), address(lpwcsFormatName), address(lpdwFormatNameLength))

fun MQCreateQueue(pSecurityDescriptor: CValuesRef<*>?, pQueueProps: CValuesRef<*>?, lpwcsFormatName: CValuesRef<*>?, lpdwFormatNameLength: CValuesRef<*>?): Int = memScoped { MQCreateQueue(pSecurityDescriptor?.getPointer(this), pQueueProps?.getPointer(this), lpwcsFormatName?.getPointer(this), lpdwFormatNameLength?.getPointer(this)) }

fun MQDeleteQueue(lpwcsFormatName: CPointer<*>?): Int = proc(procs, 1, "mqrt.dll", "MQDeleteQueue").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpwcsFormatName))

fun MQDeleteQueue(lpwcsFormatName: CValuesRef<*>?): Int = memScoped { MQDeleteQueue(lpwcsFormatName?.getPointer(this)) }

fun MQLocateBegin(lpwcsContext: CPointer<*>?, pRestriction: CPointer<*>?, pColumns: CPointer<*>?, pSort: CPointer<*>?, phEnum: CPointer<*>?): Int = proc(procs, 2, "mqrt.dll", "MQLocateBegin").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpwcsContext), address(pRestriction), address(pColumns), address(pSort), address(phEnum))

fun MQLocateBegin(lpwcsContext: CValuesRef<*>?, pRestriction: CValuesRef<*>?, pColumns: CValuesRef<*>?, pSort: CValuesRef<*>?, phEnum: CValuesRef<*>?): Int = memScoped { MQLocateBegin(lpwcsContext?.getPointer(this), pRestriction?.getPointer(this), pColumns?.getPointer(this), pSort?.getPointer(this), phEnum?.getPointer(this)) }

fun MQLocateNext(hEnum: CPointer<*>?, pcProps: CPointer<*>?, aPropVar: CPointer<*>?): Int = proc(procs, 3, "mqrt.dll", "MQLocateNext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hEnum), address(pcProps), address(aPropVar))

fun MQLocateNext(hEnum: CValuesRef<*>?, pcProps: CValuesRef<*>?, aPropVar: CValuesRef<*>?): Int = memScoped { MQLocateNext(hEnum?.getPointer(this), pcProps?.getPointer(this), aPropVar?.getPointer(this)) }

fun MQLocateEnd(hEnum: CPointer<*>?): Int = proc(procs, 4, "mqrt.dll", "MQLocateEnd").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEnum))

fun MQLocateEnd(hEnum: CValuesRef<*>?): Int = memScoped { MQLocateEnd(hEnum?.getPointer(this)) }

fun MQOpenQueue(lpwcsFormatName: CPointer<*>?, dwAccess: UInt, dwShareMode: UInt, phQueue: CPointer<*>?): Int = proc(procs, 5, "mqrt.dll", "MQOpenQueue").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lpwcsFormatName), dwAccess.toInt(), dwShareMode.toInt(), address(phQueue))

fun MQOpenQueue(lpwcsFormatName: CValuesRef<*>?, dwAccess: UInt, dwShareMode: UInt, phQueue: CValuesRef<*>?): Int = memScoped { MQOpenQueue(lpwcsFormatName?.getPointer(this), dwAccess, dwShareMode, phQueue?.getPointer(this)) }

fun MQSendMessage(hDestinationQueue: Long, pMessageProps: CPointer<*>?, pTransaction: CPointer<*>?): Int = proc(procs, 6, "mqrt.dll", "MQSendMessage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hDestinationQueue, address(pMessageProps), address(pTransaction))

fun MQSendMessage(hDestinationQueue: Long, pMessageProps: CValuesRef<*>?, pTransaction: CValuesRef<*>?): Int = memScoped { MQSendMessage(hDestinationQueue, pMessageProps?.getPointer(this), pTransaction?.getPointer(this)) }

fun MQReceiveMessage(hSource: Long, dwTimeout: UInt, dwAction: UInt, pMessageProps: CPointer<*>?, lpOverlapped: CPointer<*>?, fnReceiveCallback: CPointer<*>?, hCursor: CPointer<*>?, pTransaction: CPointer<*>?): Int = proc(procs, 7, "mqrt.dll", "MQReceiveMessage").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(hSource, dwTimeout.toInt(), dwAction.toInt(), address(pMessageProps), address(lpOverlapped), address(fnReceiveCallback), address(hCursor), address(pTransaction))

fun MQReceiveMessage(hSource: Long, dwTimeout: UInt, dwAction: UInt, pMessageProps: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, fnReceiveCallback: CValuesRef<*>?, hCursor: CValuesRef<*>?, pTransaction: CValuesRef<*>?): Int = memScoped { MQReceiveMessage(hSource, dwTimeout, dwAction, pMessageProps?.getPointer(this), lpOverlapped?.getPointer(this), fnReceiveCallback?.getPointer(this), hCursor?.getPointer(this), pTransaction?.getPointer(this)) }

fun MQReceiveMessageByLookupId(hSource: Long, ullLookupId: ULong, dwLookupAction: UInt, pMessageProps: CPointer<*>?, lpOverlapped: CPointer<*>?, fnReceiveCallback: CPointer<*>?, pTransaction: CPointer<*>?): Int = proc(procs, 8, "mqrt.dll", "MQReceiveMessageByLookupId").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(hSource, ullLookupId.toLong(), dwLookupAction.toInt(), address(pMessageProps), address(lpOverlapped), address(fnReceiveCallback), address(pTransaction))

fun MQReceiveMessageByLookupId(hSource: Long, ullLookupId: ULong, dwLookupAction: UInt, pMessageProps: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, fnReceiveCallback: CValuesRef<*>?, pTransaction: CValuesRef<*>?): Int = memScoped { MQReceiveMessageByLookupId(hSource, ullLookupId, dwLookupAction, pMessageProps?.getPointer(this), lpOverlapped?.getPointer(this), fnReceiveCallback?.getPointer(this), pTransaction?.getPointer(this)) }

fun MQCreateCursor(hQueue: Long, phCursor: CPointer<*>?): Int = proc(procs, 9, "mqrt.dll", "MQCreateCursor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hQueue, address(phCursor))

fun MQCreateCursor(hQueue: Long, phCursor: CValuesRef<*>?): Int = memScoped { MQCreateCursor(hQueue, phCursor?.getPointer(this)) }

fun MQCloseCursor(hCursor: CPointer<*>?): Int = proc(procs, 10, "mqrt.dll", "MQCloseCursor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCursor))

fun MQCloseCursor(hCursor: CValuesRef<*>?): Int = memScoped { MQCloseCursor(hCursor?.getPointer(this)) }

fun MQCloseQueue(hQueue: Long): Int = proc(procs, 11, "mqrt.dll", "MQCloseQueue").toCPointer<CFunction<(Long) -> Int>>()!!(hQueue)

fun MQSetQueueProperties(lpwcsFormatName: CPointer<*>?, pQueueProps: CPointer<*>?): Int = proc(procs, 12, "mqrt.dll", "MQSetQueueProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwcsFormatName), address(pQueueProps))

fun MQSetQueueProperties(lpwcsFormatName: CValuesRef<*>?, pQueueProps: CValuesRef<*>?): Int = memScoped { MQSetQueueProperties(lpwcsFormatName?.getPointer(this), pQueueProps?.getPointer(this)) }

fun MQGetQueueProperties(lpwcsFormatName: CPointer<*>?, pQueueProps: CPointer<*>?): Int = proc(procs, 13, "mqrt.dll", "MQGetQueueProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwcsFormatName), address(pQueueProps))

fun MQGetQueueProperties(lpwcsFormatName: CValuesRef<*>?, pQueueProps: CValuesRef<*>?): Int = memScoped { MQGetQueueProperties(lpwcsFormatName?.getPointer(this), pQueueProps?.getPointer(this)) }

fun MQGetQueueSecurity(lpwcsFormatName: CPointer<*>?, RequestedInformation: UInt, pSecurityDescriptor: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 14, "mqrt.dll", "MQGetQueueSecurity").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(lpwcsFormatName), RequestedInformation.toInt(), address(pSecurityDescriptor), nLength.toInt(), address(lpnLengthNeeded))

fun MQGetQueueSecurity(lpwcsFormatName: CValuesRef<*>?, RequestedInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { MQGetQueueSecurity(lpwcsFormatName?.getPointer(this), RequestedInformation, pSecurityDescriptor?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun MQSetQueueSecurity(lpwcsFormatName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 15, "mqrt.dll", "MQSetQueueSecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpwcsFormatName), SecurityInformation.toInt(), address(pSecurityDescriptor))

fun MQSetQueueSecurity(lpwcsFormatName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { MQSetQueueSecurity(lpwcsFormatName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun MQPathNameToFormatName(lpwcsPathName: CPointer<*>?, lpwcsFormatName: CPointer<*>?, lpdwFormatNameLength: CPointer<*>?): Int = proc(procs, 16, "mqrt.dll", "MQPathNameToFormatName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpwcsPathName), address(lpwcsFormatName), address(lpdwFormatNameLength))

fun MQPathNameToFormatName(lpwcsPathName: CValuesRef<*>?, lpwcsFormatName: CValuesRef<*>?, lpdwFormatNameLength: CValuesRef<*>?): Int = memScoped { MQPathNameToFormatName(lpwcsPathName?.getPointer(this), lpwcsFormatName?.getPointer(this), lpdwFormatNameLength?.getPointer(this)) }

fun MQHandleToFormatName(hQueue: Long, lpwcsFormatName: CPointer<*>?, lpdwFormatNameLength: CPointer<*>?): Int = proc(procs, 17, "mqrt.dll", "MQHandleToFormatName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hQueue, address(lpwcsFormatName), address(lpdwFormatNameLength))

fun MQHandleToFormatName(hQueue: Long, lpwcsFormatName: CValuesRef<*>?, lpdwFormatNameLength: CValuesRef<*>?): Int = memScoped { MQHandleToFormatName(hQueue, lpwcsFormatName?.getPointer(this), lpdwFormatNameLength?.getPointer(this)) }

fun MQInstanceToFormatName(pGuid: CPointer<*>?, lpwcsFormatName: CPointer<*>?, lpdwFormatNameLength: CPointer<*>?): Int = proc(procs, 18, "mqrt.dll", "MQInstanceToFormatName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pGuid), address(lpwcsFormatName), address(lpdwFormatNameLength))

fun MQInstanceToFormatName(pGuid: CValuesRef<*>?, lpwcsFormatName: CValuesRef<*>?, lpdwFormatNameLength: CValuesRef<*>?): Int = memScoped { MQInstanceToFormatName(pGuid?.getPointer(this), lpwcsFormatName?.getPointer(this), lpdwFormatNameLength?.getPointer(this)) }

fun MQADsPathToFormatName(lpwcsADsPath: CPointer<*>?, lpwcsFormatName: CPointer<*>?, lpdwFormatNameLength: CPointer<*>?): Int = proc(procs, 19, "mqrt.dll", "MQADsPathToFormatName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpwcsADsPath), address(lpwcsFormatName), address(lpdwFormatNameLength))

fun MQADsPathToFormatName(lpwcsADsPath: CValuesRef<*>?, lpwcsFormatName: CValuesRef<*>?, lpdwFormatNameLength: CValuesRef<*>?): Int = memScoped { MQADsPathToFormatName(lpwcsADsPath?.getPointer(this), lpwcsFormatName?.getPointer(this), lpdwFormatNameLength?.getPointer(this)) }

fun MQFreeMemory(pvMemory: CPointer<*>?): Unit = proc(procs, 20, "mqrt.dll", "MQFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pvMemory))

fun MQFreeMemory(pvMemory: CValuesRef<*>?): Unit = memScoped { MQFreeMemory(pvMemory?.getPointer(this)) }

fun MQGetMachineProperties(lpwcsMachineName: CPointer<*>?, pguidMachineId: CPointer<*>?, pQMProps: CPointer<*>?): Int = proc(procs, 21, "mqrt.dll", "MQGetMachineProperties").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpwcsMachineName), address(pguidMachineId), address(pQMProps))

fun MQGetMachineProperties(lpwcsMachineName: CValuesRef<*>?, pguidMachineId: CValuesRef<*>?, pQMProps: CValuesRef<*>?): Int = memScoped { MQGetMachineProperties(lpwcsMachineName?.getPointer(this), pguidMachineId?.getPointer(this), pQMProps?.getPointer(this)) }

fun MQGetSecurityContext(lpCertBuffer: CPointer<*>?, dwCertBufferLength: UInt, phSecurityContext: CPointer<*>?): Int = proc(procs, 22, "mqrt.dll", "MQGetSecurityContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpCertBuffer), dwCertBufferLength.toInt(), address(phSecurityContext))

fun MQGetSecurityContext(lpCertBuffer: CValuesRef<*>?, dwCertBufferLength: UInt, phSecurityContext: CValuesRef<*>?): Int = memScoped { MQGetSecurityContext(lpCertBuffer?.getPointer(this), dwCertBufferLength, phSecurityContext?.getPointer(this)) }

fun MQGetSecurityContextEx(lpCertBuffer: CPointer<*>?, dwCertBufferLength: UInt, phSecurityContext: CPointer<*>?): Int = proc(procs, 23, "mqrt.dll", "MQGetSecurityContextEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpCertBuffer), dwCertBufferLength.toInt(), address(phSecurityContext))

fun MQGetSecurityContextEx(lpCertBuffer: CValuesRef<*>?, dwCertBufferLength: UInt, phSecurityContext: CValuesRef<*>?): Int = memScoped { MQGetSecurityContextEx(lpCertBuffer?.getPointer(this), dwCertBufferLength, phSecurityContext?.getPointer(this)) }

fun MQFreeSecurityContext(hSecurityContext: CPointer<*>?): Unit = proc(procs, 24, "mqrt.dll", "MQFreeSecurityContext").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hSecurityContext))

fun MQFreeSecurityContext(hSecurityContext: CValuesRef<*>?): Unit = memScoped { MQFreeSecurityContext(hSecurityContext?.getPointer(this)) }

fun MQRegisterCertificate(dwFlags: UInt, lpCertBuffer: CPointer<*>?, dwCertBufferLength: UInt): Int = proc(procs, 25, "mqrt.dll", "MQRegisterCertificate").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(lpCertBuffer), dwCertBufferLength.toInt())

fun MQRegisterCertificate(dwFlags: UInt, lpCertBuffer: CValuesRef<*>?, dwCertBufferLength: UInt): Int = memScoped { MQRegisterCertificate(dwFlags, lpCertBuffer?.getPointer(this), dwCertBufferLength) }

fun MQBeginTransaction(ppTransaction: CPointer<*>?): Int = proc(procs, 26, "mqrt.dll", "MQBeginTransaction").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppTransaction))

fun MQBeginTransaction(ppTransaction: CValuesRef<*>?): Int = memScoped { MQBeginTransaction(ppTransaction?.getPointer(this)) }

fun MQGetOverlappedResult(lpOverlapped: CPointer<*>?): Int = proc(procs, 27, "mqrt.dll", "MQGetOverlappedResult").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpOverlapped))

fun MQGetOverlappedResult(lpOverlapped: CValuesRef<*>?): Int = memScoped { MQGetOverlappedResult(lpOverlapped?.getPointer(this)) }

fun MQGetPrivateComputerInformation(lpwcsComputerName: CPointer<*>?, pPrivateProps: CPointer<*>?): Int = proc(procs, 28, "mqrt.dll", "MQGetPrivateComputerInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwcsComputerName), address(pPrivateProps))

fun MQGetPrivateComputerInformation(lpwcsComputerName: CValuesRef<*>?, pPrivateProps: CValuesRef<*>?): Int = memScoped { MQGetPrivateComputerInformation(lpwcsComputerName?.getPointer(this), pPrivateProps?.getPointer(this)) }

fun MQPurgeQueue(hQueue: Long): Int = proc(procs, 29, "mqrt.dll", "MQPurgeQueue").toCPointer<CFunction<(Long) -> Int>>()!!(hQueue)

fun MQMgmtGetInfo(pComputerName: CPointer<*>?, pObjectName: CPointer<*>?, pMgmtProps: CPointer<*>?): Int = proc(procs, 30, "mqrt.dll", "MQMgmtGetInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pComputerName), address(pObjectName), address(pMgmtProps))

fun MQMgmtGetInfo(pComputerName: CValuesRef<*>?, pObjectName: CValuesRef<*>?, pMgmtProps: CValuesRef<*>?): Int = memScoped { MQMgmtGetInfo(pComputerName?.getPointer(this), pObjectName?.getPointer(this), pMgmtProps?.getPointer(this)) }

fun MQMgmtAction(pComputerName: CPointer<*>?, pObjectName: CPointer<*>?, pAction: CPointer<*>?): Int = proc(procs, 31, "mqrt.dll", "MQMgmtAction").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pComputerName), address(pObjectName), address(pAction))

fun MQMgmtAction(pComputerName: CValuesRef<*>?, pObjectName: CValuesRef<*>?, pAction: CValuesRef<*>?): Int = memScoped { MQMgmtAction(pComputerName?.getPointer(this), pObjectName?.getPointer(this), pAction?.getPointer(this)) }

fun MQMarkMessageRejected(hQueue: CPointer<*>?, ullLookupId: ULong): Int = proc(procs, 32, "mqrt.dll", "MQMarkMessageRejected").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hQueue), ullLookupId.toLong())

fun MQMarkMessageRejected(hQueue: CValuesRef<*>?, ullLookupId: ULong): Int = memScoped { MQMarkMessageRejected(hQueue?.getPointer(this), ullLookupId) }

fun MQMoveMessage(hSourceQueue: Long, hDestinationQueue: Long, ullLookupId: ULong, pTransaction: CPointer<*>?): Int = proc(procs, 33, "mqrt.dll", "MQMoveMessage").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hSourceQueue, hDestinationQueue, ullLookupId.toLong(), address(pTransaction))

fun MQMoveMessage(hSourceQueue: Long, hDestinationQueue: Long, ullLookupId: ULong, pTransaction: CValuesRef<*>?): Int = memScoped { MQMoveMessage(hSourceQueue, hDestinationQueue, ullLookupId, pTransaction?.getPointer(this)) }

typealias FOREIGN_STATUS = Int

const val MQ_STATUS_FOREIGN: Int = 0

const val MQ_STATUS_NOT_FOREIGN: Int = 1

const val MQ_STATUS_UNKNOWN: Int = 2

private fun abiIMSMQApplication_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMSMQApplication(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun MachineIdOfMachineName(MachineName: CPointer<*>?, pbstrGuid: CPointer<*>?): Int = checkHresult(abiIMSMQApplication_7(ptr, MachineName, pbstrGuid))
    fun MachineIdOfMachineName(MachineName: CValuesRef<*>?, pbstrGuid: CValuesRef<*>?): Int = memScoped { MachineIdOfMachineName(MachineName?.getPointer(this), pbstrGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e085u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun MachineIdOfMachineName(MachineName: COpaquePointer?, pbstrGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e085u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e085u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplicationImpl).MachineIdOfMachineName(a0, a1) } },
            ))
        }
    }
}

private fun abiIMSMQApplication2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQApplication2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQApplication2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQApplication2(ptr: COpaquePointer) : IMSMQApplication(ptr) {
    fun RegisterCertificate(Flags: CPointer<*>?, ExternalCertificate: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_8(ptr, Flags, ExternalCertificate))
    fun RegisterCertificate(Flags: CValuesRef<*>?, ExternalCertificate: CValuesRef<*>?): Int = memScoped { RegisterCertificate(Flags?.getPointer(this), ExternalCertificate?.getPointer(this)) }
    fun MachineNameOfMachineId(bstrGuid: CPointer<*>?, pbstrMachineName: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_9(ptr, bstrGuid, pbstrMachineName))
    fun MachineNameOfMachineId(bstrGuid: CValuesRef<*>?, pbstrMachineName: CValuesRef<*>?): Int = memScoped { MachineNameOfMachineId(bstrGuid?.getPointer(this), pbstrMachineName?.getPointer(this)) }
    fun get_MSMQVersionMajor(psMSMQVersionMajor: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_10(ptr, psMSMQVersionMajor))
    fun get_MSMQVersionMajor(psMSMQVersionMajor: CValuesRef<*>?): Int = memScoped { get_MSMQVersionMajor(psMSMQVersionMajor?.getPointer(this)) }
    fun get_MSMQVersionMinor(psMSMQVersionMinor: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_11(ptr, psMSMQVersionMinor))
    fun get_MSMQVersionMinor(psMSMQVersionMinor: CValuesRef<*>?): Int = memScoped { get_MSMQVersionMinor(psMSMQVersionMinor?.getPointer(this)) }
    fun get_MSMQVersionBuild(psMSMQVersionBuild: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_12(ptr, psMSMQVersionBuild))
    fun get_MSMQVersionBuild(psMSMQVersionBuild: CValuesRef<*>?): Int = memScoped { get_MSMQVersionBuild(psMSMQVersionBuild?.getPointer(this)) }
    fun get_IsDsEnabled(pfIsDsEnabled: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_13(ptr, pfIsDsEnabled))
    fun get_IsDsEnabled(pfIsDsEnabled: CValuesRef<*>?): Int = memScoped { get_IsDsEnabled(pfIsDsEnabled?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQApplication2_14(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12a30900u, 0x7300u, 0x11d2u, 0xb0e600e02c074f6buL)
    }
}

interface IMSMQApplication2Impl : IMSMQApplicationImpl {
    fun RegisterCertificate(Flags: COpaquePointer?, ExternalCertificate: COpaquePointer?): Int
    fun MachineNameOfMachineId(bstrGuid: COpaquePointer?, pbstrMachineName: COpaquePointer?): Int
    fun get_MSMQVersionMajor(psMSMQVersionMajor: COpaquePointer?): Int
    fun get_MSMQVersionMinor(psMSMQVersionMinor: COpaquePointer?): Int
    fun get_MSMQVersionBuild(psMSMQVersionBuild: COpaquePointer?): Int
    fun get_IsDsEnabled(pfIsDsEnabled: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12a30900u, 0x7300u, 0x11d2u, 0xb0e600e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12a30900u, 0x7300u, 0x11d2u, 0xb0e600e02c074f6buL), guidOf(0xd7d6e085u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).MachineIdOfMachineName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).RegisterCertificate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).MachineNameOfMachineId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).get_MSMQVersionMajor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).get_MSMQVersionMinor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).get_MSMQVersionBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).get_IsDsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQApplication3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQApplication3_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQApplication3_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQApplication3_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSMQApplication3(ptr: COpaquePointer) : IMSMQApplication2(ptr) {
    fun get_ActiveQueues(pvActiveQueues: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_15(ptr, pvActiveQueues))
    fun get_ActiveQueues(pvActiveQueues: CValuesRef<*>?): Int = memScoped { get_ActiveQueues(pvActiveQueues?.getPointer(this)) }
    fun get_PrivateQueues(pvPrivateQueues: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_16(ptr, pvPrivateQueues))
    fun get_PrivateQueues(pvPrivateQueues: CValuesRef<*>?): Int = memScoped { get_PrivateQueues(pvPrivateQueues?.getPointer(this)) }
    fun get_DirectoryServiceServer(pbstrDirectoryServiceServer: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_17(ptr, pbstrDirectoryServiceServer))
    fun get_DirectoryServiceServer(pbstrDirectoryServiceServer: CValuesRef<*>?): Int = memScoped { get_DirectoryServiceServer(pbstrDirectoryServiceServer?.getPointer(this)) }
    fun get_IsConnected(pfIsConnected: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_18(ptr, pfIsConnected))
    fun get_IsConnected(pfIsConnected: CValuesRef<*>?): Int = memScoped { get_IsConnected(pfIsConnected?.getPointer(this)) }
    fun get_BytesInAllQueues(pvBytesInAllQueues: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_19(ptr, pvBytesInAllQueues))
    fun get_BytesInAllQueues(pvBytesInAllQueues: CValuesRef<*>?): Int = memScoped { get_BytesInAllQueues(pvBytesInAllQueues?.getPointer(this)) }
    fun put_Machine(bstrMachine: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_20(ptr, bstrMachine))
    fun put_Machine(bstrMachine: CValuesRef<*>?): Int = memScoped { put_Machine(bstrMachine?.getPointer(this)) }
    fun get_Machine(pbstrMachine: CPointer<*>?): Int = checkHresult(abiIMSMQApplication3_21(ptr, pbstrMachine))
    fun get_Machine(pbstrMachine: CValuesRef<*>?): Int = memScoped { get_Machine(pbstrMachine?.getPointer(this)) }
    fun Connect(): Int = checkHresult(abiIMSMQApplication3_22(ptr))
    fun Disconnect(): Int = checkHresult(abiIMSMQApplication3_23(ptr))
    fun Tidy(): Int = checkHresult(abiIMSMQApplication3_24(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1fu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQApplication3Impl : IMSMQApplication2Impl {
    fun get_ActiveQueues(pvActiveQueues: COpaquePointer?): Int
    fun get_PrivateQueues(pvPrivateQueues: COpaquePointer?): Int
    fun get_DirectoryServiceServer(pbstrDirectoryServiceServer: COpaquePointer?): Int
    fun get_IsConnected(pfIsConnected: COpaquePointer?): Int
    fun get_BytesInAllQueues(pvBytesInAllQueues: COpaquePointer?): Int
    fun put_Machine(bstrMachine: COpaquePointer?): Int
    fun get_Machine(pbstrMachine: COpaquePointer?): Int
    fun Connect(): Int
    fun Disconnect(): Int
    fun Tidy(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1fu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b1fu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x12a30900u, 0x7300u, 0x11d2u, 0xb0e600e02c074f6buL), guidOf(0xd7d6e085u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).MachineIdOfMachineName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).RegisterCertificate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).MachineNameOfMachineId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_MSMQVersionMajor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_MSMQVersionMinor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_MSMQVersionBuild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_IsDsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_ActiveQueues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_PrivateQueues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_DirectoryServiceServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_IsConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_BytesInAllQueues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).put_Machine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).get_Machine(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).Connect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).Disconnect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQApplication3Impl).Tidy() } },
            ))
        }
    }
}

private fun abiIMSMQCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Item(Index: CPointer<*>?, pvarRet: CPointer<*>?): Int = checkHresult(abiIMSMQCollection_7(ptr, Index, pvarRet))
    fun Item(Index: CValuesRef<*>?, pvarRet: CValuesRef<*>?): Int = memScoped { Item(Index?.getPointer(this), pvarRet?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIMSMQCollection_8(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun _NewEnum(ppunk: CPointer<*>?): Int = checkHresult(abiIMSMQCollection_9(ptr, ppunk))
    fun _NewEnum(ppunk: CValuesRef<*>?): Int = memScoped { _NewEnum(ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x188ac2fu, 0xecb3u, 0x4173u, 0x9779635ca2039c72uL)
    }
}

interface IMSMQCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun Item(Index: COpaquePointer?, pvarRet: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int
    fun _NewEnum(ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x188ac2fu, 0xecb3u, 0x4173u, 0x9779635ca2039c72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x188ac2fu, 0xecb3u, 0x4173u, 0x9779635ca2039c72uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCollectionImpl)._NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIMSMQCoordinatedTransactionDispenser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQCoordinatedTransactionDispenser(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun BeginTransaction(ptransaction: CPointer<*>?): Int = checkHresult(abiIMSMQCoordinatedTransactionDispenser_7(ptr, ptransaction))
    fun BeginTransaction(ptransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(ptransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e081u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQCoordinatedTransactionDispenserImpl : windows.win32.system.com.IDispatchImpl {
    fun BeginTransaction(ptransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e081u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e081u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenserImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenserImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenserImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenserImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenserImpl).BeginTransaction(a0) } },
            ))
        }
    }
}

private fun abiIMSMQCoordinatedTransactionDispenser2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQCoordinatedTransactionDispenser2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQCoordinatedTransactionDispenser2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun BeginTransaction(ptransaction: CPointer<*>?): Int = checkHresult(abiIMSMQCoordinatedTransactionDispenser2_7(ptr, ptransaction))
    fun BeginTransaction(ptransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(ptransaction?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQCoordinatedTransactionDispenser2_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b10u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQCoordinatedTransactionDispenser2Impl : windows.win32.system.com.IDispatchImpl {
    fun BeginTransaction(ptransaction: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b10u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b10u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser2Impl).BeginTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQCoordinatedTransactionDispenser3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQCoordinatedTransactionDispenser3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQCoordinatedTransactionDispenser3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun BeginTransaction(ptransaction: CPointer<*>?): Int = checkHresult(abiIMSMQCoordinatedTransactionDispenser3_7(ptr, ptransaction))
    fun BeginTransaction(ptransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(ptransaction?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQCoordinatedTransactionDispenser3_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b14u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQCoordinatedTransactionDispenser3Impl : windows.win32.system.com.IDispatchImpl {
    fun BeginTransaction(ptransaction: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b14u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b14u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser3Impl).BeginTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQCoordinatedTransactionDispenser3Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQDestination_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQDestination_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQDestination_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQDestination_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQDestination(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Open(): Int = checkHresult(abiIMSMQDestination_7(ptr))
    fun Close(): Int = checkHresult(abiIMSMQDestination_8(ptr))
    fun get_IsOpen(pfIsOpen: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_9(ptr, pfIsOpen))
    fun get_IsOpen(pfIsOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen(pfIsOpen?.getPointer(this)) }
    fun get_IADs(ppIADs: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_10(ptr, ppIADs))
    fun get_IADs(ppIADs: CValuesRef<*>?): Int = memScoped { get_IADs(ppIADs?.getPointer(this)) }
    fun putref_IADs(pIADs: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_11(ptr, pIADs))
    fun putref_IADs(pIADs: CValuesRef<*>?): Int = memScoped { putref_IADs(pIADs?.getPointer(this)) }
    fun get_ADsPath(pbstrADsPath: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_12(ptr, pbstrADsPath))
    fun get_ADsPath(pbstrADsPath: CValuesRef<*>?): Int = memScoped { get_ADsPath(pbstrADsPath?.getPointer(this)) }
    fun put_ADsPath(bstrADsPath: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_13(ptr, bstrADsPath))
    fun put_ADsPath(bstrADsPath: CValuesRef<*>?): Int = memScoped { put_ADsPath(bstrADsPath?.getPointer(this)) }
    fun get_PathName(pbstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_14(ptr, pbstrPathName))
    fun get_PathName(pbstrPathName: CValuesRef<*>?): Int = memScoped { get_PathName(pbstrPathName?.getPointer(this)) }
    fun put_PathName(bstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_15(ptr, bstrPathName))
    fun put_PathName(bstrPathName: CValuesRef<*>?): Int = memScoped { put_PathName(bstrPathName?.getPointer(this)) }
    fun get_FormatName(pbstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_16(ptr, pbstrFormatName))
    fun get_FormatName(pbstrFormatName: CValuesRef<*>?): Int = memScoped { get_FormatName(pbstrFormatName?.getPointer(this)) }
    fun put_FormatName(bstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_17(ptr, bstrFormatName))
    fun put_FormatName(bstrFormatName: CValuesRef<*>?): Int = memScoped { put_FormatName(bstrFormatName?.getPointer(this)) }
    fun get_Destinations(ppDestinations: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_18(ptr, ppDestinations))
    fun get_Destinations(ppDestinations: CValuesRef<*>?): Int = memScoped { get_Destinations(ppDestinations?.getPointer(this)) }
    fun putref_Destinations(pDestinations: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_19(ptr, pDestinations))
    fun putref_Destinations(pDestinations: CValuesRef<*>?): Int = memScoped { putref_Destinations(pDestinations?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQDestination_20(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b16u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQDestinationImpl : windows.win32.system.com.IDispatchImpl {
    fun Open(): Int
    fun Close(): Int
    fun get_IsOpen(pfIsOpen: COpaquePointer?): Int
    fun get_IADs(ppIADs: COpaquePointer?): Int
    fun putref_IADs(pIADs: COpaquePointer?): Int
    fun get_ADsPath(pbstrADsPath: COpaquePointer?): Int
    fun put_ADsPath(bstrADsPath: COpaquePointer?): Int
    fun get_PathName(pbstrPathName: COpaquePointer?): Int
    fun put_PathName(bstrPathName: COpaquePointer?): Int
    fun get_FormatName(pbstrFormatName: COpaquePointer?): Int
    fun put_FormatName(bstrFormatName: COpaquePointer?): Int
    fun get_Destinations(ppDestinations: COpaquePointer?): Int
    fun putref_Destinations(pDestinations: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b16u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b16u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).Open() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_IsOpen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_IADs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).putref_IADs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).put_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).put_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).put_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_Destinations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).putref_Destinations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQDestinationImpl).get_Properties(a0) } },
            ))
        }
    }
}

open class IMSMQEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e077u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQEventImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e077u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e077u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIMSMQEvent2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQEvent2(ptr: COpaquePointer) : IMSMQEvent(ptr) {
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQEvent2_7(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b12u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQEvent2Impl : IMSMQEventImpl {
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b12u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b12u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0xd7d6e077u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQEvent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQEvent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQEvent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQEvent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQEvent2Impl).get_Properties(a0) } },
            ))
        }
    }
}

open class IMSMQEvent3(ptr: COpaquePointer) : IMSMQEvent2(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1cu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQEvent3Impl : IMSMQEvent2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1cu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b1cu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0xeba96b12u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0xd7d6e077u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQEvent3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQEvent3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQEvent3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQEvent3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQEvent3Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQManagement_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMSMQManagement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQManagement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQManagement(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Init(Machine: CPointer<*>?, Pathname: CPointer<*>?, FormatName: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_7(ptr, Machine, Pathname, FormatName))
    fun Init(Machine: CValuesRef<*>?, Pathname: CValuesRef<*>?, FormatName: CValuesRef<*>?): Int = memScoped { Init(Machine?.getPointer(this), Pathname?.getPointer(this), FormatName?.getPointer(this)) }
    fun get_FormatName(pbstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_8(ptr, pbstrFormatName))
    fun get_FormatName(pbstrFormatName: CValuesRef<*>?): Int = memScoped { get_FormatName(pbstrFormatName?.getPointer(this)) }
    fun get_Machine(pbstrMachine: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_9(ptr, pbstrMachine))
    fun get_Machine(pbstrMachine: CValuesRef<*>?): Int = memScoped { get_Machine(pbstrMachine?.getPointer(this)) }
    fun get_MessageCount(plMessageCount: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_10(ptr, plMessageCount))
    fun get_MessageCount(plMessageCount: CValuesRef<*>?): Int = memScoped { get_MessageCount(plMessageCount?.getPointer(this)) }
    fun get_ForeignStatus(plForeignStatus: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_11(ptr, plForeignStatus))
    fun get_ForeignStatus(plForeignStatus: CValuesRef<*>?): Int = memScoped { get_ForeignStatus(plForeignStatus?.getPointer(this)) }
    fun get_QueueType(plQueueType: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_12(ptr, plQueueType))
    fun get_QueueType(plQueueType: CValuesRef<*>?): Int = memScoped { get_QueueType(plQueueType?.getPointer(this)) }
    fun get_IsLocal(pfIsLocal: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_13(ptr, pfIsLocal))
    fun get_IsLocal(pfIsLocal: CValuesRef<*>?): Int = memScoped { get_IsLocal(pfIsLocal?.getPointer(this)) }
    fun get_TransactionalStatus(plTransactionalStatus: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_14(ptr, plTransactionalStatus))
    fun get_TransactionalStatus(plTransactionalStatus: CValuesRef<*>?): Int = memScoped { get_TransactionalStatus(plTransactionalStatus?.getPointer(this)) }
    fun get_BytesInQueue(pvBytesInQueue: CPointer<*>?): Int = checkHresult(abiIMSMQManagement_15(ptr, pvBytesInQueue))
    fun get_BytesInQueue(pvBytesInQueue: CValuesRef<*>?): Int = memScoped { get_BytesInQueue(pvBytesInQueue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe5f0241u, 0xe489u, 0x4957u, 0x8cc4a452fcf3e23euL)
    }
}

interface IMSMQManagementImpl : windows.win32.system.com.IDispatchImpl {
    fun Init(Machine: COpaquePointer?, Pathname: COpaquePointer?, FormatName: COpaquePointer?): Int
    fun get_FormatName(pbstrFormatName: COpaquePointer?): Int
    fun get_Machine(pbstrMachine: COpaquePointer?): Int
    fun get_MessageCount(plMessageCount: COpaquePointer?): Int
    fun get_ForeignStatus(plForeignStatus: COpaquePointer?): Int
    fun get_QueueType(plQueueType: COpaquePointer?): Int
    fun get_IsLocal(pfIsLocal: COpaquePointer?): Int
    fun get_TransactionalStatus(plTransactionalStatus: COpaquePointer?): Int
    fun get_BytesInQueue(pvBytesInQueue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe5f0241u, 0xe489u, 0x4957u, 0x8cc4a452fcf3e23euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe5f0241u, 0xe489u, 0x4957u, 0x8cc4a452fcf3e23euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_Machine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_MessageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_ForeignStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_QueueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_IsLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_TransactionalStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQManagementImpl).get_BytesInQueue(a0) } },
            ))
        }
    }
}

private fun abiIMSMQMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_50(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage_53(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQMessage_55(self: COpaquePointer?): Int = method(self, 55).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSMQMessage(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Class(plClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_7(ptr, plClass))
    fun get_Class(plClass: CValuesRef<*>?): Int = memScoped { get_Class(plClass?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_8(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQMessage_9(ptr, lPrivLevel))
    fun get_AuthLevel(plAuthLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_10(ptr, plAuthLevel))
    fun get_AuthLevel(plAuthLevel: CValuesRef<*>?): Int = memScoped { get_AuthLevel(plAuthLevel?.getPointer(this)) }
    fun put_AuthLevel(lAuthLevel: Int): Int = checkHresult(abiIMSMQMessage_11(ptr, lAuthLevel))
    fun get_IsAuthenticated(pisAuthenticated: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_12(ptr, pisAuthenticated))
    fun get_IsAuthenticated(pisAuthenticated: CValuesRef<*>?): Int = memScoped { get_IsAuthenticated(pisAuthenticated?.getPointer(this)) }
    fun get_Delivery(plDelivery: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_13(ptr, plDelivery))
    fun get_Delivery(plDelivery: CValuesRef<*>?): Int = memScoped { get_Delivery(plDelivery?.getPointer(this)) }
    fun put_Delivery(lDelivery: Int): Int = checkHresult(abiIMSMQMessage_14(ptr, lDelivery))
    fun get_Trace(plTrace: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_15(ptr, plTrace))
    fun get_Trace(plTrace: CValuesRef<*>?): Int = memScoped { get_Trace(plTrace?.getPointer(this)) }
    fun put_Trace(lTrace: Int): Int = checkHresult(abiIMSMQMessage_16(ptr, lTrace))
    fun get_Priority(plPriority: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_17(ptr, plPriority))
    fun get_Priority(plPriority: CValuesRef<*>?): Int = memScoped { get_Priority(plPriority?.getPointer(this)) }
    fun put_Priority(lPriority: Int): Int = checkHresult(abiIMSMQMessage_18(ptr, lPriority))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQMessage_20(ptr, lJournal))
    fun get_ResponseQueueInfo(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_21(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_22(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo(pqinfoResponse?.getPointer(this)) }
    fun get_AppSpecific(plAppSpecific: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_23(ptr, plAppSpecific))
    fun get_AppSpecific(plAppSpecific: CValuesRef<*>?): Int = memScoped { get_AppSpecific(plAppSpecific?.getPointer(this)) }
    fun put_AppSpecific(lAppSpecific: Int): Int = checkHresult(abiIMSMQMessage_24(ptr, lAppSpecific))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_25(ptr, pbstrGuidSrcMachine))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CValuesRef<*>?): Int = memScoped { get_SourceMachineGuid(pbstrGuidSrcMachine?.getPointer(this)) }
    fun get_BodyLength(pcbBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_26(ptr, pcbBody))
    fun get_BodyLength(pcbBody: CValuesRef<*>?): Int = memScoped { get_BodyLength(pcbBody?.getPointer(this)) }
    fun get_Body(pvarBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_27(ptr, pvarBody))
    fun get_Body(pvarBody: CValuesRef<*>?): Int = memScoped { get_Body(pvarBody?.getPointer(this)) }
    fun put_Body(varBody: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage_28(ptr, varBody))
    fun get_AdminQueueInfo(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_29(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_30(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo(pqinfoAdmin?.getPointer(this)) }
    fun get_Id(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_31(ptr, pvarMsgId))
    fun get_Id(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_Id(pvarMsgId?.getPointer(this)) }
    fun get_CorrelationId(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_32(ptr, pvarMsgId))
    fun get_CorrelationId(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_CorrelationId(pvarMsgId?.getPointer(this)) }
    fun put_CorrelationId(varMsgId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage_33(ptr, varMsgId))
    fun get_Ack(plAck: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_34(ptr, plAck))
    fun get_Ack(plAck: CValuesRef<*>?): Int = memScoped { get_Ack(plAck?.getPointer(this)) }
    fun put_Ack(lAck: Int): Int = checkHresult(abiIMSMQMessage_35(ptr, lAck))
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_36(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_37(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_38(ptr, plMaxTimeToReachQueue))
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReachQueue(plMaxTimeToReachQueue?.getPointer(this)) }
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int = checkHresult(abiIMSMQMessage_39(ptr, lMaxTimeToReachQueue))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_40(ptr, plMaxTimeToReceive))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReceive(plMaxTimeToReceive?.getPointer(this)) }
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int = checkHresult(abiIMSMQMessage_41(ptr, lMaxTimeToReceive))
    fun get_HashAlgorithm(plHashAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_42(ptr, plHashAlg))
    fun get_HashAlgorithm(plHashAlg: CValuesRef<*>?): Int = memScoped { get_HashAlgorithm(plHashAlg?.getPointer(this)) }
    fun put_HashAlgorithm(lHashAlg: Int): Int = checkHresult(abiIMSMQMessage_43(ptr, lHashAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_44(ptr, plEncryptAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CValuesRef<*>?): Int = memScoped { get_EncryptAlgorithm(plEncryptAlg?.getPointer(this)) }
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int = checkHresult(abiIMSMQMessage_45(ptr, lEncryptAlg))
    fun get_SentTime(pvarSentTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_46(ptr, pvarSentTime))
    fun get_SentTime(pvarSentTime: CValuesRef<*>?): Int = memScoped { get_SentTime(pvarSentTime?.getPointer(this)) }
    fun get_ArrivedTime(plArrivedTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_47(ptr, plArrivedTime))
    fun get_ArrivedTime(plArrivedTime: CValuesRef<*>?): Int = memScoped { get_ArrivedTime(plArrivedTime?.getPointer(this)) }
    fun get_DestinationQueueInfo(ppqinfoDest: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_48(ptr, ppqinfoDest))
    fun get_DestinationQueueInfo(ppqinfoDest: CValuesRef<*>?): Int = memScoped { get_DestinationQueueInfo(ppqinfoDest?.getPointer(this)) }
    fun get_SenderCertificate(pvarSenderCert: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_49(ptr, pvarSenderCert))
    fun get_SenderCertificate(pvarSenderCert: CValuesRef<*>?): Int = memScoped { get_SenderCertificate(pvarSenderCert?.getPointer(this)) }
    fun put_SenderCertificate(varSenderCert: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage_50(ptr, varSenderCert))
    fun get_SenderId(pvarSenderId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_51(ptr, pvarSenderId))
    fun get_SenderId(pvarSenderId: CValuesRef<*>?): Int = memScoped { get_SenderId(pvarSenderId?.getPointer(this)) }
    fun get_SenderIdType(plSenderIdType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_52(ptr, plSenderIdType))
    fun get_SenderIdType(plSenderIdType: CValuesRef<*>?): Int = memScoped { get_SenderIdType(plSenderIdType?.getPointer(this)) }
    fun put_SenderIdType(lSenderIdType: Int): Int = checkHresult(abiIMSMQMessage_53(ptr, lSenderIdType))
    fun Send(DestinationQueue: CPointer<*>?, Transaction: CPointer<*>?): Int = checkHresult(abiIMSMQMessage_54(ptr, DestinationQueue, Transaction))
    fun Send(DestinationQueue: CValuesRef<*>?, Transaction: CValuesRef<*>?): Int = memScoped { Send(DestinationQueue?.getPointer(this), Transaction?.getPointer(this)) }
    fun AttachCurrentSecurityContext(): Int = checkHresult(abiIMSMQMessage_55(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e074u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQMessageImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Class(plClass: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_AuthLevel(plAuthLevel: COpaquePointer?): Int
    fun put_AuthLevel(lAuthLevel: Int): Int
    fun get_IsAuthenticated(pisAuthenticated: COpaquePointer?): Int
    fun get_Delivery(plDelivery: COpaquePointer?): Int
    fun put_Delivery(lDelivery: Int): Int
    fun get_Trace(plTrace: COpaquePointer?): Int
    fun put_Trace(lTrace: Int): Int
    fun get_Priority(plPriority: COpaquePointer?): Int
    fun put_Priority(lPriority: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_ResponseQueueInfo(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo(pqinfoResponse: COpaquePointer?): Int
    fun get_AppSpecific(plAppSpecific: COpaquePointer?): Int
    fun put_AppSpecific(lAppSpecific: Int): Int
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: COpaquePointer?): Int
    fun get_BodyLength(pcbBody: COpaquePointer?): Int
    fun get_Body(pvarBody: COpaquePointer?): Int
    fun get_AdminQueueInfo(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo(pqinfoAdmin: COpaquePointer?): Int
    fun get_Id(pvarMsgId: COpaquePointer?): Int
    fun get_CorrelationId(pvarMsgId: COpaquePointer?): Int
    fun get_Ack(plAck: COpaquePointer?): Int
    fun put_Ack(lAck: Int): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: COpaquePointer?): Int
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int
    fun get_MaxTimeToReceive(plMaxTimeToReceive: COpaquePointer?): Int
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int
    fun get_HashAlgorithm(plHashAlg: COpaquePointer?): Int
    fun put_HashAlgorithm(lHashAlg: Int): Int
    fun get_EncryptAlgorithm(plEncryptAlg: COpaquePointer?): Int
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int
    fun get_SentTime(pvarSentTime: COpaquePointer?): Int
    fun get_ArrivedTime(plArrivedTime: COpaquePointer?): Int
    fun get_DestinationQueueInfo(ppqinfoDest: COpaquePointer?): Int
    fun get_SenderCertificate(pvarSenderCert: COpaquePointer?): Int
    fun get_SenderId(pvarSenderId: COpaquePointer?): Int
    fun get_SenderIdType(plSenderIdType: COpaquePointer?): Int
    fun put_SenderIdType(lSenderIdType: Int): Int
    fun Send(DestinationQueue: COpaquePointer?, Transaction: COpaquePointer?): Int
    fun AttachCurrentSecurityContext(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e074u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e074u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_IsAuthenticated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).putref_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_SourceMachineGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_BodyLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Body(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).putref_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_CorrelationId(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_SentTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_ArrivedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_DestinationQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_SenderCertificate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_SenderId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).get_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessageImpl).put_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQMessageImpl).AttachCurrentSecurityContext() } },
            ))
        }
    }
}

private fun abiIMSMQMessage2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_50(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_53(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQMessage2_55(self: COpaquePointer?): Int = method(self, 55).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQMessage2_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_58(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_63(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_65(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_67(self: COpaquePointer?, a0: Int): Int = method(self, 67).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_70(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage2_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_72(self: COpaquePointer?, a0: Int): Int = method(self, 72).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage2_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage2_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQMessage2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Class(plClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_7(ptr, plClass))
    fun get_Class(plClass: CValuesRef<*>?): Int = memScoped { get_Class(plClass?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_8(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQMessage2_9(ptr, lPrivLevel))
    fun get_AuthLevel(plAuthLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_10(ptr, plAuthLevel))
    fun get_AuthLevel(plAuthLevel: CValuesRef<*>?): Int = memScoped { get_AuthLevel(plAuthLevel?.getPointer(this)) }
    fun put_AuthLevel(lAuthLevel: Int): Int = checkHresult(abiIMSMQMessage2_11(ptr, lAuthLevel))
    fun get_IsAuthenticated(pisAuthenticated: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_12(ptr, pisAuthenticated))
    fun get_IsAuthenticated(pisAuthenticated: CValuesRef<*>?): Int = memScoped { get_IsAuthenticated(pisAuthenticated?.getPointer(this)) }
    fun get_Delivery(plDelivery: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_13(ptr, plDelivery))
    fun get_Delivery(plDelivery: CValuesRef<*>?): Int = memScoped { get_Delivery(plDelivery?.getPointer(this)) }
    fun put_Delivery(lDelivery: Int): Int = checkHresult(abiIMSMQMessage2_14(ptr, lDelivery))
    fun get_Trace(plTrace: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_15(ptr, plTrace))
    fun get_Trace(plTrace: CValuesRef<*>?): Int = memScoped { get_Trace(plTrace?.getPointer(this)) }
    fun put_Trace(lTrace: Int): Int = checkHresult(abiIMSMQMessage2_16(ptr, lTrace))
    fun get_Priority(plPriority: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_17(ptr, plPriority))
    fun get_Priority(plPriority: CValuesRef<*>?): Int = memScoped { get_Priority(plPriority?.getPointer(this)) }
    fun put_Priority(lPriority: Int): Int = checkHresult(abiIMSMQMessage2_18(ptr, lPriority))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQMessage2_20(ptr, lJournal))
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_21(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo_v1(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_22(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo_v1(pqinfoResponse?.getPointer(this)) }
    fun get_AppSpecific(plAppSpecific: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_23(ptr, plAppSpecific))
    fun get_AppSpecific(plAppSpecific: CValuesRef<*>?): Int = memScoped { get_AppSpecific(plAppSpecific?.getPointer(this)) }
    fun put_AppSpecific(lAppSpecific: Int): Int = checkHresult(abiIMSMQMessage2_24(ptr, lAppSpecific))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_25(ptr, pbstrGuidSrcMachine))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CValuesRef<*>?): Int = memScoped { get_SourceMachineGuid(pbstrGuidSrcMachine?.getPointer(this)) }
    fun get_BodyLength(pcbBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_26(ptr, pcbBody))
    fun get_BodyLength(pcbBody: CValuesRef<*>?): Int = memScoped { get_BodyLength(pcbBody?.getPointer(this)) }
    fun get_Body(pvarBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_27(ptr, pvarBody))
    fun get_Body(pvarBody: CValuesRef<*>?): Int = memScoped { get_Body(pvarBody?.getPointer(this)) }
    fun put_Body(varBody: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_28(ptr, varBody))
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_29(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo_v1(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_30(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo_v1(pqinfoAdmin?.getPointer(this)) }
    fun get_Id(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_31(ptr, pvarMsgId))
    fun get_Id(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_Id(pvarMsgId?.getPointer(this)) }
    fun get_CorrelationId(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_32(ptr, pvarMsgId))
    fun get_CorrelationId(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_CorrelationId(pvarMsgId?.getPointer(this)) }
    fun put_CorrelationId(varMsgId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_33(ptr, varMsgId))
    fun get_Ack(plAck: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_34(ptr, plAck))
    fun get_Ack(plAck: CValuesRef<*>?): Int = memScoped { get_Ack(plAck?.getPointer(this)) }
    fun put_Ack(lAck: Int): Int = checkHresult(abiIMSMQMessage2_35(ptr, lAck))
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_36(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_37(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_38(ptr, plMaxTimeToReachQueue))
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReachQueue(plMaxTimeToReachQueue?.getPointer(this)) }
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int = checkHresult(abiIMSMQMessage2_39(ptr, lMaxTimeToReachQueue))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_40(ptr, plMaxTimeToReceive))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReceive(plMaxTimeToReceive?.getPointer(this)) }
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int = checkHresult(abiIMSMQMessage2_41(ptr, lMaxTimeToReceive))
    fun get_HashAlgorithm(plHashAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_42(ptr, plHashAlg))
    fun get_HashAlgorithm(plHashAlg: CValuesRef<*>?): Int = memScoped { get_HashAlgorithm(plHashAlg?.getPointer(this)) }
    fun put_HashAlgorithm(lHashAlg: Int): Int = checkHresult(abiIMSMQMessage2_43(ptr, lHashAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_44(ptr, plEncryptAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CValuesRef<*>?): Int = memScoped { get_EncryptAlgorithm(plEncryptAlg?.getPointer(this)) }
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int = checkHresult(abiIMSMQMessage2_45(ptr, lEncryptAlg))
    fun get_SentTime(pvarSentTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_46(ptr, pvarSentTime))
    fun get_SentTime(pvarSentTime: CValuesRef<*>?): Int = memScoped { get_SentTime(pvarSentTime?.getPointer(this)) }
    fun get_ArrivedTime(plArrivedTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_47(ptr, plArrivedTime))
    fun get_ArrivedTime(plArrivedTime: CValuesRef<*>?): Int = memScoped { get_ArrivedTime(plArrivedTime?.getPointer(this)) }
    fun get_DestinationQueueInfo(ppqinfoDest: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_48(ptr, ppqinfoDest))
    fun get_DestinationQueueInfo(ppqinfoDest: CValuesRef<*>?): Int = memScoped { get_DestinationQueueInfo(ppqinfoDest?.getPointer(this)) }
    fun get_SenderCertificate(pvarSenderCert: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_49(ptr, pvarSenderCert))
    fun get_SenderCertificate(pvarSenderCert: CValuesRef<*>?): Int = memScoped { get_SenderCertificate(pvarSenderCert?.getPointer(this)) }
    fun put_SenderCertificate(varSenderCert: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_50(ptr, varSenderCert))
    fun get_SenderId(pvarSenderId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_51(ptr, pvarSenderId))
    fun get_SenderId(pvarSenderId: CValuesRef<*>?): Int = memScoped { get_SenderId(pvarSenderId?.getPointer(this)) }
    fun get_SenderIdType(plSenderIdType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_52(ptr, plSenderIdType))
    fun get_SenderIdType(plSenderIdType: CValuesRef<*>?): Int = memScoped { get_SenderIdType(plSenderIdType?.getPointer(this)) }
    fun put_SenderIdType(lSenderIdType: Int): Int = checkHresult(abiIMSMQMessage2_53(ptr, lSenderIdType))
    fun Send(DestinationQueue: CPointer<*>?, Transaction: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_54(ptr, DestinationQueue, Transaction))
    fun Send(DestinationQueue: CValuesRef<*>?, Transaction: CValuesRef<*>?): Int = memScoped { Send(DestinationQueue?.getPointer(this), Transaction?.getPointer(this)) }
    fun AttachCurrentSecurityContext(): Int = checkHresult(abiIMSMQMessage2_55(ptr))
    fun get_SenderVersion(plSenderVersion: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_56(ptr, plSenderVersion))
    fun get_SenderVersion(plSenderVersion: CValuesRef<*>?): Int = memScoped { get_SenderVersion(plSenderVersion?.getPointer(this)) }
    fun get_Extension(pvarExtension: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_57(ptr, pvarExtension))
    fun get_Extension(pvarExtension: CValuesRef<*>?): Int = memScoped { get_Extension(pvarExtension?.getPointer(this)) }
    fun put_Extension(varExtension: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_58(ptr, varExtension))
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_59(ptr, pbstrGuidConnectorType))
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: CValuesRef<*>?): Int = memScoped { get_ConnectorTypeGuid(pbstrGuidConnectorType?.getPointer(this)) }
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_60(ptr, bstrGuidConnectorType))
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: CValuesRef<*>?): Int = memScoped { put_ConnectorTypeGuid(bstrGuidConnectorType?.getPointer(this)) }
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_61(ptr, ppqinfoXactStatus))
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: CValuesRef<*>?): Int = memScoped { get_TransactionStatusQueueInfo(ppqinfoXactStatus?.getPointer(this)) }
    fun get_DestinationSymmetricKey(pvarDestSymmKey: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_62(ptr, pvarDestSymmKey))
    fun get_DestinationSymmetricKey(pvarDestSymmKey: CValuesRef<*>?): Int = memScoped { get_DestinationSymmetricKey(pvarDestSymmKey?.getPointer(this)) }
    fun put_DestinationSymmetricKey(varDestSymmKey: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_63(ptr, varDestSymmKey))
    fun get_Signature(pvarSignature: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_64(ptr, pvarSignature))
    fun get_Signature(pvarSignature: CValuesRef<*>?): Int = memScoped { get_Signature(pvarSignature?.getPointer(this)) }
    fun put_Signature(varSignature: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_65(ptr, varSignature))
    fun get_AuthenticationProviderType(plAuthProvType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_66(ptr, plAuthProvType))
    fun get_AuthenticationProviderType(plAuthProvType: CValuesRef<*>?): Int = memScoped { get_AuthenticationProviderType(plAuthProvType?.getPointer(this)) }
    fun put_AuthenticationProviderType(lAuthProvType: Int): Int = checkHresult(abiIMSMQMessage2_67(ptr, lAuthProvType))
    fun get_AuthenticationProviderName(pbstrAuthProvName: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_68(ptr, pbstrAuthProvName))
    fun get_AuthenticationProviderName(pbstrAuthProvName: CValuesRef<*>?): Int = memScoped { get_AuthenticationProviderName(pbstrAuthProvName?.getPointer(this)) }
    fun put_AuthenticationProviderName(bstrAuthProvName: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_69(ptr, bstrAuthProvName))
    fun put_AuthenticationProviderName(bstrAuthProvName: CValuesRef<*>?): Int = memScoped { put_AuthenticationProviderName(bstrAuthProvName?.getPointer(this)) }
    fun put_SenderId(varSenderId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage2_70(ptr, varSenderId))
    fun get_MsgClass(plMsgClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_71(ptr, plMsgClass))
    fun get_MsgClass(plMsgClass: CValuesRef<*>?): Int = memScoped { get_MsgClass(plMsgClass?.getPointer(this)) }
    fun put_MsgClass(lMsgClass: Int): Int = checkHresult(abiIMSMQMessage2_72(ptr, lMsgClass))
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_73(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_TransactionId(pvarXactId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_74(ptr, pvarXactId))
    fun get_TransactionId(pvarXactId: CValuesRef<*>?): Int = memScoped { get_TransactionId(pvarXactId?.getPointer(this)) }
    fun get_IsFirstInTransaction(pisFirstInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_75(ptr, pisFirstInXact))
    fun get_IsFirstInTransaction(pisFirstInXact: CValuesRef<*>?): Int = memScoped { get_IsFirstInTransaction(pisFirstInXact?.getPointer(this)) }
    fun get_IsLastInTransaction(pisLastInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_76(ptr, pisLastInXact))
    fun get_IsLastInTransaction(pisLastInXact: CValuesRef<*>?): Int = memScoped { get_IsLastInTransaction(pisLastInXact?.getPointer(this)) }
    fun get_ResponseQueueInfo(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_77(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_78(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo(pqinfoResponse?.getPointer(this)) }
    fun get_AdminQueueInfo(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_79(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_80(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo(pqinfoAdmin?.getPointer(this)) }
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage2_81(ptr, psReceivedAuthenticationLevel))
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: CValuesRef<*>?): Int = memScoped { get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9933be0u, 0xa567u, 0x11d2u, 0xb0f300e02c074f6buL)
    }
}

interface IMSMQMessage2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Class(plClass: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_AuthLevel(plAuthLevel: COpaquePointer?): Int
    fun put_AuthLevel(lAuthLevel: Int): Int
    fun get_IsAuthenticated(pisAuthenticated: COpaquePointer?): Int
    fun get_Delivery(plDelivery: COpaquePointer?): Int
    fun put_Delivery(lDelivery: Int): Int
    fun get_Trace(plTrace: COpaquePointer?): Int
    fun put_Trace(lTrace: Int): Int
    fun get_Priority(plPriority: COpaquePointer?): Int
    fun put_Priority(lPriority: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: COpaquePointer?): Int
    fun get_AppSpecific(plAppSpecific: COpaquePointer?): Int
    fun put_AppSpecific(lAppSpecific: Int): Int
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: COpaquePointer?): Int
    fun get_BodyLength(pcbBody: COpaquePointer?): Int
    fun get_Body(pvarBody: COpaquePointer?): Int
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: COpaquePointer?): Int
    fun get_Id(pvarMsgId: COpaquePointer?): Int
    fun get_CorrelationId(pvarMsgId: COpaquePointer?): Int
    fun get_Ack(plAck: COpaquePointer?): Int
    fun put_Ack(lAck: Int): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: COpaquePointer?): Int
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int
    fun get_MaxTimeToReceive(plMaxTimeToReceive: COpaquePointer?): Int
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int
    fun get_HashAlgorithm(plHashAlg: COpaquePointer?): Int
    fun put_HashAlgorithm(lHashAlg: Int): Int
    fun get_EncryptAlgorithm(plEncryptAlg: COpaquePointer?): Int
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int
    fun get_SentTime(pvarSentTime: COpaquePointer?): Int
    fun get_ArrivedTime(plArrivedTime: COpaquePointer?): Int
    fun get_DestinationQueueInfo(ppqinfoDest: COpaquePointer?): Int
    fun get_SenderCertificate(pvarSenderCert: COpaquePointer?): Int
    fun get_SenderId(pvarSenderId: COpaquePointer?): Int
    fun get_SenderIdType(plSenderIdType: COpaquePointer?): Int
    fun put_SenderIdType(lSenderIdType: Int): Int
    fun Send(DestinationQueue: COpaquePointer?, Transaction: COpaquePointer?): Int
    fun AttachCurrentSecurityContext(): Int
    fun get_SenderVersion(plSenderVersion: COpaquePointer?): Int
    fun get_Extension(pvarExtension: COpaquePointer?): Int
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: COpaquePointer?): Int
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: COpaquePointer?): Int
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: COpaquePointer?): Int
    fun get_DestinationSymmetricKey(pvarDestSymmKey: COpaquePointer?): Int
    fun get_Signature(pvarSignature: COpaquePointer?): Int
    fun get_AuthenticationProviderType(plAuthProvType: COpaquePointer?): Int
    fun put_AuthenticationProviderType(lAuthProvType: Int): Int
    fun get_AuthenticationProviderName(pbstrAuthProvName: COpaquePointer?): Int
    fun put_AuthenticationProviderName(bstrAuthProvName: COpaquePointer?): Int
    fun get_MsgClass(plMsgClass: COpaquePointer?): Int
    fun put_MsgClass(lMsgClass: Int): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_TransactionId(pvarXactId: COpaquePointer?): Int
    fun get_IsFirstInTransaction(pisFirstInXact: COpaquePointer?): Int
    fun get_IsLastInTransaction(pisLastInXact: COpaquePointer?): Int
    fun get_ResponseQueueInfo(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo(pqinfoResponse: COpaquePointer?): Int
    fun get_AdminQueueInfo(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo(pqinfoAdmin: COpaquePointer?): Int
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9933be0u, 0xa567u, 0x11d2u, 0xb0f300e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd9933be0u, 0xa567u, 0x11d2u, 0xb0f300e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_IsAuthenticated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_ResponseQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).putref_ResponseQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_SourceMachineGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_BodyLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Body(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_AdminQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).putref_AdminQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_CorrelationId(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_SentTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_ArrivedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_DestinationQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_SenderCertificate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_SenderId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).AttachCurrentSecurityContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_SenderVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Extension(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_ConnectorTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).put_ConnectorTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_TransactionStatusQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_DestinationSymmetricKey(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Signature(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_AuthenticationProviderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_AuthenticationProviderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_AuthenticationProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).put_AuthenticationProviderName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_MsgClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage2Impl).put_MsgClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_TransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_IsFirstInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_IsLastInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).putref_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).putref_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage2Impl).get_ReceivedAuthenticationLevel(a0) } },
            ))
        }
    }
}

private fun abiIMSMQMessage3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_50(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_53(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQMessage3_55(self: COpaquePointer?): Int = method(self, 55).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQMessage3_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_58(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_63(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_65(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_67(self: COpaquePointer?, a0: Int): Int = method(self, 67).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_70(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage3_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_72(self: COpaquePointer?, a0: Int): Int = method(self, 72).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage3_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_89(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_91(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_93(self: COpaquePointer?): Int = method(self, 93).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQMessage3_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage3_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQMessage3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Class(plClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_7(ptr, plClass))
    fun get_Class(plClass: CValuesRef<*>?): Int = memScoped { get_Class(plClass?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_8(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQMessage3_9(ptr, lPrivLevel))
    fun get_AuthLevel(plAuthLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_10(ptr, plAuthLevel))
    fun get_AuthLevel(plAuthLevel: CValuesRef<*>?): Int = memScoped { get_AuthLevel(plAuthLevel?.getPointer(this)) }
    fun put_AuthLevel(lAuthLevel: Int): Int = checkHresult(abiIMSMQMessage3_11(ptr, lAuthLevel))
    fun get_IsAuthenticated(pisAuthenticated: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_12(ptr, pisAuthenticated))
    fun get_IsAuthenticated(pisAuthenticated: CValuesRef<*>?): Int = memScoped { get_IsAuthenticated(pisAuthenticated?.getPointer(this)) }
    fun get_Delivery(plDelivery: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_13(ptr, plDelivery))
    fun get_Delivery(plDelivery: CValuesRef<*>?): Int = memScoped { get_Delivery(plDelivery?.getPointer(this)) }
    fun put_Delivery(lDelivery: Int): Int = checkHresult(abiIMSMQMessage3_14(ptr, lDelivery))
    fun get_Trace(plTrace: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_15(ptr, plTrace))
    fun get_Trace(plTrace: CValuesRef<*>?): Int = memScoped { get_Trace(plTrace?.getPointer(this)) }
    fun put_Trace(lTrace: Int): Int = checkHresult(abiIMSMQMessage3_16(ptr, lTrace))
    fun get_Priority(plPriority: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_17(ptr, plPriority))
    fun get_Priority(plPriority: CValuesRef<*>?): Int = memScoped { get_Priority(plPriority?.getPointer(this)) }
    fun put_Priority(lPriority: Int): Int = checkHresult(abiIMSMQMessage3_18(ptr, lPriority))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQMessage3_20(ptr, lJournal))
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_21(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo_v1(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_22(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo_v1(pqinfoResponse?.getPointer(this)) }
    fun get_AppSpecific(plAppSpecific: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_23(ptr, plAppSpecific))
    fun get_AppSpecific(plAppSpecific: CValuesRef<*>?): Int = memScoped { get_AppSpecific(plAppSpecific?.getPointer(this)) }
    fun put_AppSpecific(lAppSpecific: Int): Int = checkHresult(abiIMSMQMessage3_24(ptr, lAppSpecific))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_25(ptr, pbstrGuidSrcMachine))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CValuesRef<*>?): Int = memScoped { get_SourceMachineGuid(pbstrGuidSrcMachine?.getPointer(this)) }
    fun get_BodyLength(pcbBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_26(ptr, pcbBody))
    fun get_BodyLength(pcbBody: CValuesRef<*>?): Int = memScoped { get_BodyLength(pcbBody?.getPointer(this)) }
    fun get_Body(pvarBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_27(ptr, pvarBody))
    fun get_Body(pvarBody: CValuesRef<*>?): Int = memScoped { get_Body(pvarBody?.getPointer(this)) }
    fun put_Body(varBody: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_28(ptr, varBody))
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_29(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo_v1(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_30(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo_v1(pqinfoAdmin?.getPointer(this)) }
    fun get_Id(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_31(ptr, pvarMsgId))
    fun get_Id(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_Id(pvarMsgId?.getPointer(this)) }
    fun get_CorrelationId(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_32(ptr, pvarMsgId))
    fun get_CorrelationId(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_CorrelationId(pvarMsgId?.getPointer(this)) }
    fun put_CorrelationId(varMsgId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_33(ptr, varMsgId))
    fun get_Ack(plAck: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_34(ptr, plAck))
    fun get_Ack(plAck: CValuesRef<*>?): Int = memScoped { get_Ack(plAck?.getPointer(this)) }
    fun put_Ack(lAck: Int): Int = checkHresult(abiIMSMQMessage3_35(ptr, lAck))
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_36(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_37(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_38(ptr, plMaxTimeToReachQueue))
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReachQueue(plMaxTimeToReachQueue?.getPointer(this)) }
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int = checkHresult(abiIMSMQMessage3_39(ptr, lMaxTimeToReachQueue))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_40(ptr, plMaxTimeToReceive))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReceive(plMaxTimeToReceive?.getPointer(this)) }
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int = checkHresult(abiIMSMQMessage3_41(ptr, lMaxTimeToReceive))
    fun get_HashAlgorithm(plHashAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_42(ptr, plHashAlg))
    fun get_HashAlgorithm(plHashAlg: CValuesRef<*>?): Int = memScoped { get_HashAlgorithm(plHashAlg?.getPointer(this)) }
    fun put_HashAlgorithm(lHashAlg: Int): Int = checkHresult(abiIMSMQMessage3_43(ptr, lHashAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_44(ptr, plEncryptAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CValuesRef<*>?): Int = memScoped { get_EncryptAlgorithm(plEncryptAlg?.getPointer(this)) }
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int = checkHresult(abiIMSMQMessage3_45(ptr, lEncryptAlg))
    fun get_SentTime(pvarSentTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_46(ptr, pvarSentTime))
    fun get_SentTime(pvarSentTime: CValuesRef<*>?): Int = memScoped { get_SentTime(pvarSentTime?.getPointer(this)) }
    fun get_ArrivedTime(plArrivedTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_47(ptr, plArrivedTime))
    fun get_ArrivedTime(plArrivedTime: CValuesRef<*>?): Int = memScoped { get_ArrivedTime(plArrivedTime?.getPointer(this)) }
    fun get_DestinationQueueInfo(ppqinfoDest: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_48(ptr, ppqinfoDest))
    fun get_DestinationQueueInfo(ppqinfoDest: CValuesRef<*>?): Int = memScoped { get_DestinationQueueInfo(ppqinfoDest?.getPointer(this)) }
    fun get_SenderCertificate(pvarSenderCert: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_49(ptr, pvarSenderCert))
    fun get_SenderCertificate(pvarSenderCert: CValuesRef<*>?): Int = memScoped { get_SenderCertificate(pvarSenderCert?.getPointer(this)) }
    fun put_SenderCertificate(varSenderCert: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_50(ptr, varSenderCert))
    fun get_SenderId(pvarSenderId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_51(ptr, pvarSenderId))
    fun get_SenderId(pvarSenderId: CValuesRef<*>?): Int = memScoped { get_SenderId(pvarSenderId?.getPointer(this)) }
    fun get_SenderIdType(plSenderIdType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_52(ptr, plSenderIdType))
    fun get_SenderIdType(plSenderIdType: CValuesRef<*>?): Int = memScoped { get_SenderIdType(plSenderIdType?.getPointer(this)) }
    fun put_SenderIdType(lSenderIdType: Int): Int = checkHresult(abiIMSMQMessage3_53(ptr, lSenderIdType))
    fun Send(DestinationQueue: CPointer<*>?, Transaction: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_54(ptr, DestinationQueue, Transaction))
    fun Send(DestinationQueue: CValuesRef<*>?, Transaction: CValuesRef<*>?): Int = memScoped { Send(DestinationQueue?.getPointer(this), Transaction?.getPointer(this)) }
    fun AttachCurrentSecurityContext(): Int = checkHresult(abiIMSMQMessage3_55(ptr))
    fun get_SenderVersion(plSenderVersion: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_56(ptr, plSenderVersion))
    fun get_SenderVersion(plSenderVersion: CValuesRef<*>?): Int = memScoped { get_SenderVersion(plSenderVersion?.getPointer(this)) }
    fun get_Extension(pvarExtension: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_57(ptr, pvarExtension))
    fun get_Extension(pvarExtension: CValuesRef<*>?): Int = memScoped { get_Extension(pvarExtension?.getPointer(this)) }
    fun put_Extension(varExtension: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_58(ptr, varExtension))
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_59(ptr, pbstrGuidConnectorType))
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: CValuesRef<*>?): Int = memScoped { get_ConnectorTypeGuid(pbstrGuidConnectorType?.getPointer(this)) }
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_60(ptr, bstrGuidConnectorType))
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: CValuesRef<*>?): Int = memScoped { put_ConnectorTypeGuid(bstrGuidConnectorType?.getPointer(this)) }
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_61(ptr, ppqinfoXactStatus))
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: CValuesRef<*>?): Int = memScoped { get_TransactionStatusQueueInfo(ppqinfoXactStatus?.getPointer(this)) }
    fun get_DestinationSymmetricKey(pvarDestSymmKey: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_62(ptr, pvarDestSymmKey))
    fun get_DestinationSymmetricKey(pvarDestSymmKey: CValuesRef<*>?): Int = memScoped { get_DestinationSymmetricKey(pvarDestSymmKey?.getPointer(this)) }
    fun put_DestinationSymmetricKey(varDestSymmKey: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_63(ptr, varDestSymmKey))
    fun get_Signature(pvarSignature: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_64(ptr, pvarSignature))
    fun get_Signature(pvarSignature: CValuesRef<*>?): Int = memScoped { get_Signature(pvarSignature?.getPointer(this)) }
    fun put_Signature(varSignature: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_65(ptr, varSignature))
    fun get_AuthenticationProviderType(plAuthProvType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_66(ptr, plAuthProvType))
    fun get_AuthenticationProviderType(plAuthProvType: CValuesRef<*>?): Int = memScoped { get_AuthenticationProviderType(plAuthProvType?.getPointer(this)) }
    fun put_AuthenticationProviderType(lAuthProvType: Int): Int = checkHresult(abiIMSMQMessage3_67(ptr, lAuthProvType))
    fun get_AuthenticationProviderName(pbstrAuthProvName: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_68(ptr, pbstrAuthProvName))
    fun get_AuthenticationProviderName(pbstrAuthProvName: CValuesRef<*>?): Int = memScoped { get_AuthenticationProviderName(pbstrAuthProvName?.getPointer(this)) }
    fun put_AuthenticationProviderName(bstrAuthProvName: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_69(ptr, bstrAuthProvName))
    fun put_AuthenticationProviderName(bstrAuthProvName: CValuesRef<*>?): Int = memScoped { put_AuthenticationProviderName(bstrAuthProvName?.getPointer(this)) }
    fun put_SenderId(varSenderId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage3_70(ptr, varSenderId))
    fun get_MsgClass(plMsgClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_71(ptr, plMsgClass))
    fun get_MsgClass(plMsgClass: CValuesRef<*>?): Int = memScoped { get_MsgClass(plMsgClass?.getPointer(this)) }
    fun put_MsgClass(lMsgClass: Int): Int = checkHresult(abiIMSMQMessage3_72(ptr, lMsgClass))
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_73(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_TransactionId(pvarXactId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_74(ptr, pvarXactId))
    fun get_TransactionId(pvarXactId: CValuesRef<*>?): Int = memScoped { get_TransactionId(pvarXactId?.getPointer(this)) }
    fun get_IsFirstInTransaction(pisFirstInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_75(ptr, pisFirstInXact))
    fun get_IsFirstInTransaction(pisFirstInXact: CValuesRef<*>?): Int = memScoped { get_IsFirstInTransaction(pisFirstInXact?.getPointer(this)) }
    fun get_IsLastInTransaction(pisLastInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_76(ptr, pisLastInXact))
    fun get_IsLastInTransaction(pisLastInXact: CValuesRef<*>?): Int = memScoped { get_IsLastInTransaction(pisLastInXact?.getPointer(this)) }
    fun get_ResponseQueueInfo_v2(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_77(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo_v2(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo_v2(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo_v2(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_78(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo_v2(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo_v2(pqinfoResponse?.getPointer(this)) }
    fun get_AdminQueueInfo_v2(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_79(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo_v2(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo_v2(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo_v2(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_80(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo_v2(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo_v2(pqinfoAdmin?.getPointer(this)) }
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_81(ptr, psReceivedAuthenticationLevel))
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: CValuesRef<*>?): Int = memScoped { get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel?.getPointer(this)) }
    fun get_ResponseQueueInfo(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_82(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_83(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo(pqinfoResponse?.getPointer(this)) }
    fun get_AdminQueueInfo(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_84(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_85(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo(pqinfoAdmin?.getPointer(this)) }
    fun get_ResponseDestination(ppdestResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_86(ptr, ppdestResponse))
    fun get_ResponseDestination(ppdestResponse: CValuesRef<*>?): Int = memScoped { get_ResponseDestination(ppdestResponse?.getPointer(this)) }
    fun putref_ResponseDestination(pdestResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_87(ptr, pdestResponse))
    fun putref_ResponseDestination(pdestResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseDestination(pdestResponse?.getPointer(this)) }
    fun get_Destination(ppdestDestination: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_88(ptr, ppdestDestination))
    fun get_Destination(ppdestDestination: CValuesRef<*>?): Int = memScoped { get_Destination(ppdestDestination?.getPointer(this)) }
    fun get_LookupId(pvarLookupId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_89(ptr, pvarLookupId))
    fun get_LookupId(pvarLookupId: CValuesRef<*>?): Int = memScoped { get_LookupId(pvarLookupId?.getPointer(this)) }
    fun get_IsAuthenticated2(pisAuthenticated: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_90(ptr, pisAuthenticated))
    fun get_IsAuthenticated2(pisAuthenticated: CValuesRef<*>?): Int = memScoped { get_IsAuthenticated2(pisAuthenticated?.getPointer(this)) }
    fun get_IsFirstInTransaction2(pisFirstInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_91(ptr, pisFirstInXact))
    fun get_IsFirstInTransaction2(pisFirstInXact: CValuesRef<*>?): Int = memScoped { get_IsFirstInTransaction2(pisFirstInXact?.getPointer(this)) }
    fun get_IsLastInTransaction2(pisLastInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_92(ptr, pisLastInXact))
    fun get_IsLastInTransaction2(pisLastInXact: CValuesRef<*>?): Int = memScoped { get_IsLastInTransaction2(pisLastInXact?.getPointer(this)) }
    fun AttachCurrentSecurityContext2(): Int = checkHresult(abiIMSMQMessage3_93(ptr))
    fun get_SoapEnvelope(pbstrSoapEnvelope: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_94(ptr, pbstrSoapEnvelope))
    fun get_SoapEnvelope(pbstrSoapEnvelope: CValuesRef<*>?): Int = memScoped { get_SoapEnvelope(pbstrSoapEnvelope?.getPointer(this)) }
    fun get_CompoundMessage(pvarCompoundMessage: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_95(ptr, pvarCompoundMessage))
    fun get_CompoundMessage(pvarCompoundMessage: CValuesRef<*>?): Int = memScoped { get_CompoundMessage(pvarCompoundMessage?.getPointer(this)) }
    fun put_SoapHeader(bstrSoapHeader: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_96(ptr, bstrSoapHeader))
    fun put_SoapHeader(bstrSoapHeader: CValuesRef<*>?): Int = memScoped { put_SoapHeader(bstrSoapHeader?.getPointer(this)) }
    fun put_SoapBody(bstrSoapBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage3_97(ptr, bstrSoapBody))
    fun put_SoapBody(bstrSoapBody: CValuesRef<*>?): Int = memScoped { put_SoapBody(bstrSoapBody?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1au, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQMessage3Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Class(plClass: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_AuthLevel(plAuthLevel: COpaquePointer?): Int
    fun put_AuthLevel(lAuthLevel: Int): Int
    fun get_IsAuthenticated(pisAuthenticated: COpaquePointer?): Int
    fun get_Delivery(plDelivery: COpaquePointer?): Int
    fun put_Delivery(lDelivery: Int): Int
    fun get_Trace(plTrace: COpaquePointer?): Int
    fun put_Trace(lTrace: Int): Int
    fun get_Priority(plPriority: COpaquePointer?): Int
    fun put_Priority(lPriority: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: COpaquePointer?): Int
    fun get_AppSpecific(plAppSpecific: COpaquePointer?): Int
    fun put_AppSpecific(lAppSpecific: Int): Int
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: COpaquePointer?): Int
    fun get_BodyLength(pcbBody: COpaquePointer?): Int
    fun get_Body(pvarBody: COpaquePointer?): Int
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: COpaquePointer?): Int
    fun get_Id(pvarMsgId: COpaquePointer?): Int
    fun get_CorrelationId(pvarMsgId: COpaquePointer?): Int
    fun get_Ack(plAck: COpaquePointer?): Int
    fun put_Ack(lAck: Int): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: COpaquePointer?): Int
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int
    fun get_MaxTimeToReceive(plMaxTimeToReceive: COpaquePointer?): Int
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int
    fun get_HashAlgorithm(plHashAlg: COpaquePointer?): Int
    fun put_HashAlgorithm(lHashAlg: Int): Int
    fun get_EncryptAlgorithm(plEncryptAlg: COpaquePointer?): Int
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int
    fun get_SentTime(pvarSentTime: COpaquePointer?): Int
    fun get_ArrivedTime(plArrivedTime: COpaquePointer?): Int
    fun get_DestinationQueueInfo(ppqinfoDest: COpaquePointer?): Int
    fun get_SenderCertificate(pvarSenderCert: COpaquePointer?): Int
    fun get_SenderId(pvarSenderId: COpaquePointer?): Int
    fun get_SenderIdType(plSenderIdType: COpaquePointer?): Int
    fun put_SenderIdType(lSenderIdType: Int): Int
    fun Send(DestinationQueue: COpaquePointer?, Transaction: COpaquePointer?): Int
    fun AttachCurrentSecurityContext(): Int
    fun get_SenderVersion(plSenderVersion: COpaquePointer?): Int
    fun get_Extension(pvarExtension: COpaquePointer?): Int
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: COpaquePointer?): Int
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: COpaquePointer?): Int
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: COpaquePointer?): Int
    fun get_DestinationSymmetricKey(pvarDestSymmKey: COpaquePointer?): Int
    fun get_Signature(pvarSignature: COpaquePointer?): Int
    fun get_AuthenticationProviderType(plAuthProvType: COpaquePointer?): Int
    fun put_AuthenticationProviderType(lAuthProvType: Int): Int
    fun get_AuthenticationProviderName(pbstrAuthProvName: COpaquePointer?): Int
    fun put_AuthenticationProviderName(bstrAuthProvName: COpaquePointer?): Int
    fun get_MsgClass(plMsgClass: COpaquePointer?): Int
    fun put_MsgClass(lMsgClass: Int): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_TransactionId(pvarXactId: COpaquePointer?): Int
    fun get_IsFirstInTransaction(pisFirstInXact: COpaquePointer?): Int
    fun get_IsLastInTransaction(pisLastInXact: COpaquePointer?): Int
    fun get_ResponseQueueInfo_v2(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo_v2(pqinfoResponse: COpaquePointer?): Int
    fun get_AdminQueueInfo_v2(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo_v2(pqinfoAdmin: COpaquePointer?): Int
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: COpaquePointer?): Int
    fun get_ResponseQueueInfo(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo(pqinfoResponse: COpaquePointer?): Int
    fun get_AdminQueueInfo(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo(pqinfoAdmin: COpaquePointer?): Int
    fun get_ResponseDestination(ppdestResponse: COpaquePointer?): Int
    fun putref_ResponseDestination(pdestResponse: COpaquePointer?): Int
    fun get_Destination(ppdestDestination: COpaquePointer?): Int
    fun get_LookupId(pvarLookupId: COpaquePointer?): Int
    fun get_IsAuthenticated2(pisAuthenticated: COpaquePointer?): Int
    fun get_IsFirstInTransaction2(pisFirstInXact: COpaquePointer?): Int
    fun get_IsLastInTransaction2(pisLastInXact: COpaquePointer?): Int
    fun AttachCurrentSecurityContext2(): Int
    fun get_SoapEnvelope(pbstrSoapEnvelope: COpaquePointer?): Int
    fun get_CompoundMessage(pvarCompoundMessage: COpaquePointer?): Int
    fun put_SoapHeader(bstrSoapHeader: COpaquePointer?): Int
    fun put_SoapBody(bstrSoapBody: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1au, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b1au, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_IsAuthenticated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ResponseQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_ResponseQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SourceMachineGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_BodyLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Body(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AdminQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_AdminQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_CorrelationId(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SentTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ArrivedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_DestinationQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SenderCertificate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SenderId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).AttachCurrentSecurityContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SenderVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Extension(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ConnectorTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).put_ConnectorTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_TransactionStatusQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_DestinationSymmetricKey(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Signature(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AuthenticationProviderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_AuthenticationProviderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AuthenticationProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).put_AuthenticationProviderName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_MsgClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage3Impl).put_MsgClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_TransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_IsFirstInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_IsLastInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ResponseQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_ResponseQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AdminQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_AdminQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ReceivedAuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_ResponseDestination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).putref_ResponseDestination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_Destination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_LookupId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_IsAuthenticated2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_IsFirstInTransaction2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_IsLastInTransaction2(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).AttachCurrentSecurityContext2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_SoapEnvelope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).get_CompoundMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).put_SoapHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage3Impl).put_SoapBody(a0) } },
            ))
        }
    }
}

private fun abiIMSMQMessage4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_50(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_53(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQMessage4_55(self: COpaquePointer?): Int = method(self, 55).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQMessage4_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_58(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_63(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_65(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_67(self: COpaquePointer?, a0: Int): Int = method(self, 67).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_70(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQMessage4_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_72(self: COpaquePointer?, a0: Int): Int = method(self, 72).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQMessage4_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_89(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_91(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_93(self: COpaquePointer?): Int = method(self, 93).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQMessage4_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQMessage4_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQMessage4(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Class(plClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_7(ptr, plClass))
    fun get_Class(plClass: CValuesRef<*>?): Int = memScoped { get_Class(plClass?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_8(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQMessage4_9(ptr, lPrivLevel))
    fun get_AuthLevel(plAuthLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_10(ptr, plAuthLevel))
    fun get_AuthLevel(plAuthLevel: CValuesRef<*>?): Int = memScoped { get_AuthLevel(plAuthLevel?.getPointer(this)) }
    fun put_AuthLevel(lAuthLevel: Int): Int = checkHresult(abiIMSMQMessage4_11(ptr, lAuthLevel))
    fun get_IsAuthenticated(pisAuthenticated: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_12(ptr, pisAuthenticated))
    fun get_IsAuthenticated(pisAuthenticated: CValuesRef<*>?): Int = memScoped { get_IsAuthenticated(pisAuthenticated?.getPointer(this)) }
    fun get_Delivery(plDelivery: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_13(ptr, plDelivery))
    fun get_Delivery(plDelivery: CValuesRef<*>?): Int = memScoped { get_Delivery(plDelivery?.getPointer(this)) }
    fun put_Delivery(lDelivery: Int): Int = checkHresult(abiIMSMQMessage4_14(ptr, lDelivery))
    fun get_Trace(plTrace: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_15(ptr, plTrace))
    fun get_Trace(plTrace: CValuesRef<*>?): Int = memScoped { get_Trace(plTrace?.getPointer(this)) }
    fun put_Trace(lTrace: Int): Int = checkHresult(abiIMSMQMessage4_16(ptr, lTrace))
    fun get_Priority(plPriority: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_17(ptr, plPriority))
    fun get_Priority(plPriority: CValuesRef<*>?): Int = memScoped { get_Priority(plPriority?.getPointer(this)) }
    fun put_Priority(lPriority: Int): Int = checkHresult(abiIMSMQMessage4_18(ptr, lPriority))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQMessage4_20(ptr, lJournal))
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_21(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo_v1(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_22(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo_v1(pqinfoResponse?.getPointer(this)) }
    fun get_AppSpecific(plAppSpecific: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_23(ptr, plAppSpecific))
    fun get_AppSpecific(plAppSpecific: CValuesRef<*>?): Int = memScoped { get_AppSpecific(plAppSpecific?.getPointer(this)) }
    fun put_AppSpecific(lAppSpecific: Int): Int = checkHresult(abiIMSMQMessage4_24(ptr, lAppSpecific))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_25(ptr, pbstrGuidSrcMachine))
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: CValuesRef<*>?): Int = memScoped { get_SourceMachineGuid(pbstrGuidSrcMachine?.getPointer(this)) }
    fun get_BodyLength(pcbBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_26(ptr, pcbBody))
    fun get_BodyLength(pcbBody: CValuesRef<*>?): Int = memScoped { get_BodyLength(pcbBody?.getPointer(this)) }
    fun get_Body(pvarBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_27(ptr, pvarBody))
    fun get_Body(pvarBody: CValuesRef<*>?): Int = memScoped { get_Body(pvarBody?.getPointer(this)) }
    fun put_Body(varBody: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_28(ptr, varBody))
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_29(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo_v1(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_30(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo_v1(pqinfoAdmin?.getPointer(this)) }
    fun get_Id(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_31(ptr, pvarMsgId))
    fun get_Id(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_Id(pvarMsgId?.getPointer(this)) }
    fun get_CorrelationId(pvarMsgId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_32(ptr, pvarMsgId))
    fun get_CorrelationId(pvarMsgId: CValuesRef<*>?): Int = memScoped { get_CorrelationId(pvarMsgId?.getPointer(this)) }
    fun put_CorrelationId(varMsgId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_33(ptr, varMsgId))
    fun get_Ack(plAck: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_34(ptr, plAck))
    fun get_Ack(plAck: CValuesRef<*>?): Int = memScoped { get_Ack(plAck?.getPointer(this)) }
    fun put_Ack(lAck: Int): Int = checkHresult(abiIMSMQMessage4_35(ptr, lAck))
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_36(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_37(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_38(ptr, plMaxTimeToReachQueue))
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReachQueue(plMaxTimeToReachQueue?.getPointer(this)) }
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int = checkHresult(abiIMSMQMessage4_39(ptr, lMaxTimeToReachQueue))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_40(ptr, plMaxTimeToReceive))
    fun get_MaxTimeToReceive(plMaxTimeToReceive: CValuesRef<*>?): Int = memScoped { get_MaxTimeToReceive(plMaxTimeToReceive?.getPointer(this)) }
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int = checkHresult(abiIMSMQMessage4_41(ptr, lMaxTimeToReceive))
    fun get_HashAlgorithm(plHashAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_42(ptr, plHashAlg))
    fun get_HashAlgorithm(plHashAlg: CValuesRef<*>?): Int = memScoped { get_HashAlgorithm(plHashAlg?.getPointer(this)) }
    fun put_HashAlgorithm(lHashAlg: Int): Int = checkHresult(abiIMSMQMessage4_43(ptr, lHashAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_44(ptr, plEncryptAlg))
    fun get_EncryptAlgorithm(plEncryptAlg: CValuesRef<*>?): Int = memScoped { get_EncryptAlgorithm(plEncryptAlg?.getPointer(this)) }
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int = checkHresult(abiIMSMQMessage4_45(ptr, lEncryptAlg))
    fun get_SentTime(pvarSentTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_46(ptr, pvarSentTime))
    fun get_SentTime(pvarSentTime: CValuesRef<*>?): Int = memScoped { get_SentTime(pvarSentTime?.getPointer(this)) }
    fun get_ArrivedTime(plArrivedTime: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_47(ptr, plArrivedTime))
    fun get_ArrivedTime(plArrivedTime: CValuesRef<*>?): Int = memScoped { get_ArrivedTime(plArrivedTime?.getPointer(this)) }
    fun get_DestinationQueueInfo(ppqinfoDest: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_48(ptr, ppqinfoDest))
    fun get_DestinationQueueInfo(ppqinfoDest: CValuesRef<*>?): Int = memScoped { get_DestinationQueueInfo(ppqinfoDest?.getPointer(this)) }
    fun get_SenderCertificate(pvarSenderCert: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_49(ptr, pvarSenderCert))
    fun get_SenderCertificate(pvarSenderCert: CValuesRef<*>?): Int = memScoped { get_SenderCertificate(pvarSenderCert?.getPointer(this)) }
    fun put_SenderCertificate(varSenderCert: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_50(ptr, varSenderCert))
    fun get_SenderId(pvarSenderId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_51(ptr, pvarSenderId))
    fun get_SenderId(pvarSenderId: CValuesRef<*>?): Int = memScoped { get_SenderId(pvarSenderId?.getPointer(this)) }
    fun get_SenderIdType(plSenderIdType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_52(ptr, plSenderIdType))
    fun get_SenderIdType(plSenderIdType: CValuesRef<*>?): Int = memScoped { get_SenderIdType(plSenderIdType?.getPointer(this)) }
    fun put_SenderIdType(lSenderIdType: Int): Int = checkHresult(abiIMSMQMessage4_53(ptr, lSenderIdType))
    fun Send(DestinationQueue: CPointer<*>?, Transaction: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_54(ptr, DestinationQueue, Transaction))
    fun Send(DestinationQueue: CValuesRef<*>?, Transaction: CValuesRef<*>?): Int = memScoped { Send(DestinationQueue?.getPointer(this), Transaction?.getPointer(this)) }
    fun AttachCurrentSecurityContext(): Int = checkHresult(abiIMSMQMessage4_55(ptr))
    fun get_SenderVersion(plSenderVersion: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_56(ptr, plSenderVersion))
    fun get_SenderVersion(plSenderVersion: CValuesRef<*>?): Int = memScoped { get_SenderVersion(plSenderVersion?.getPointer(this)) }
    fun get_Extension(pvarExtension: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_57(ptr, pvarExtension))
    fun get_Extension(pvarExtension: CValuesRef<*>?): Int = memScoped { get_Extension(pvarExtension?.getPointer(this)) }
    fun put_Extension(varExtension: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_58(ptr, varExtension))
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_59(ptr, pbstrGuidConnectorType))
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: CValuesRef<*>?): Int = memScoped { get_ConnectorTypeGuid(pbstrGuidConnectorType?.getPointer(this)) }
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_60(ptr, bstrGuidConnectorType))
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: CValuesRef<*>?): Int = memScoped { put_ConnectorTypeGuid(bstrGuidConnectorType?.getPointer(this)) }
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_61(ptr, ppqinfoXactStatus))
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: CValuesRef<*>?): Int = memScoped { get_TransactionStatusQueueInfo(ppqinfoXactStatus?.getPointer(this)) }
    fun get_DestinationSymmetricKey(pvarDestSymmKey: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_62(ptr, pvarDestSymmKey))
    fun get_DestinationSymmetricKey(pvarDestSymmKey: CValuesRef<*>?): Int = memScoped { get_DestinationSymmetricKey(pvarDestSymmKey?.getPointer(this)) }
    fun put_DestinationSymmetricKey(varDestSymmKey: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_63(ptr, varDestSymmKey))
    fun get_Signature(pvarSignature: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_64(ptr, pvarSignature))
    fun get_Signature(pvarSignature: CValuesRef<*>?): Int = memScoped { get_Signature(pvarSignature?.getPointer(this)) }
    fun put_Signature(varSignature: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_65(ptr, varSignature))
    fun get_AuthenticationProviderType(plAuthProvType: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_66(ptr, plAuthProvType))
    fun get_AuthenticationProviderType(plAuthProvType: CValuesRef<*>?): Int = memScoped { get_AuthenticationProviderType(plAuthProvType?.getPointer(this)) }
    fun put_AuthenticationProviderType(lAuthProvType: Int): Int = checkHresult(abiIMSMQMessage4_67(ptr, lAuthProvType))
    fun get_AuthenticationProviderName(pbstrAuthProvName: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_68(ptr, pbstrAuthProvName))
    fun get_AuthenticationProviderName(pbstrAuthProvName: CValuesRef<*>?): Int = memScoped { get_AuthenticationProviderName(pbstrAuthProvName?.getPointer(this)) }
    fun put_AuthenticationProviderName(bstrAuthProvName: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_69(ptr, bstrAuthProvName))
    fun put_AuthenticationProviderName(bstrAuthProvName: CValuesRef<*>?): Int = memScoped { put_AuthenticationProviderName(bstrAuthProvName?.getPointer(this)) }
    fun put_SenderId(varSenderId: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQMessage4_70(ptr, varSenderId))
    fun get_MsgClass(plMsgClass: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_71(ptr, plMsgClass))
    fun get_MsgClass(plMsgClass: CValuesRef<*>?): Int = memScoped { get_MsgClass(plMsgClass?.getPointer(this)) }
    fun put_MsgClass(lMsgClass: Int): Int = checkHresult(abiIMSMQMessage4_72(ptr, lMsgClass))
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_73(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_TransactionId(pvarXactId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_74(ptr, pvarXactId))
    fun get_TransactionId(pvarXactId: CValuesRef<*>?): Int = memScoped { get_TransactionId(pvarXactId?.getPointer(this)) }
    fun get_IsFirstInTransaction(pisFirstInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_75(ptr, pisFirstInXact))
    fun get_IsFirstInTransaction(pisFirstInXact: CValuesRef<*>?): Int = memScoped { get_IsFirstInTransaction(pisFirstInXact?.getPointer(this)) }
    fun get_IsLastInTransaction(pisLastInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_76(ptr, pisLastInXact))
    fun get_IsLastInTransaction(pisLastInXact: CValuesRef<*>?): Int = memScoped { get_IsLastInTransaction(pisLastInXact?.getPointer(this)) }
    fun get_ResponseQueueInfo_v2(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_77(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo_v2(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo_v2(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo_v2(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_78(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo_v2(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo_v2(pqinfoResponse?.getPointer(this)) }
    fun get_AdminQueueInfo_v2(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_79(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo_v2(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo_v2(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo_v2(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_80(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo_v2(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo_v2(pqinfoAdmin?.getPointer(this)) }
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_81(ptr, psReceivedAuthenticationLevel))
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: CValuesRef<*>?): Int = memScoped { get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel?.getPointer(this)) }
    fun get_ResponseQueueInfo(ppqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_82(ptr, ppqinfoResponse))
    fun get_ResponseQueueInfo(ppqinfoResponse: CValuesRef<*>?): Int = memScoped { get_ResponseQueueInfo(ppqinfoResponse?.getPointer(this)) }
    fun putref_ResponseQueueInfo(pqinfoResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_83(ptr, pqinfoResponse))
    fun putref_ResponseQueueInfo(pqinfoResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseQueueInfo(pqinfoResponse?.getPointer(this)) }
    fun get_AdminQueueInfo(ppqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_84(ptr, ppqinfoAdmin))
    fun get_AdminQueueInfo(ppqinfoAdmin: CValuesRef<*>?): Int = memScoped { get_AdminQueueInfo(ppqinfoAdmin?.getPointer(this)) }
    fun putref_AdminQueueInfo(pqinfoAdmin: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_85(ptr, pqinfoAdmin))
    fun putref_AdminQueueInfo(pqinfoAdmin: CValuesRef<*>?): Int = memScoped { putref_AdminQueueInfo(pqinfoAdmin?.getPointer(this)) }
    fun get_ResponseDestination(ppdestResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_86(ptr, ppdestResponse))
    fun get_ResponseDestination(ppdestResponse: CValuesRef<*>?): Int = memScoped { get_ResponseDestination(ppdestResponse?.getPointer(this)) }
    fun putref_ResponseDestination(pdestResponse: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_87(ptr, pdestResponse))
    fun putref_ResponseDestination(pdestResponse: CValuesRef<*>?): Int = memScoped { putref_ResponseDestination(pdestResponse?.getPointer(this)) }
    fun get_Destination(ppdestDestination: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_88(ptr, ppdestDestination))
    fun get_Destination(ppdestDestination: CValuesRef<*>?): Int = memScoped { get_Destination(ppdestDestination?.getPointer(this)) }
    fun get_LookupId(pvarLookupId: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_89(ptr, pvarLookupId))
    fun get_LookupId(pvarLookupId: CValuesRef<*>?): Int = memScoped { get_LookupId(pvarLookupId?.getPointer(this)) }
    fun get_IsAuthenticated2(pisAuthenticated: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_90(ptr, pisAuthenticated))
    fun get_IsAuthenticated2(pisAuthenticated: CValuesRef<*>?): Int = memScoped { get_IsAuthenticated2(pisAuthenticated?.getPointer(this)) }
    fun get_IsFirstInTransaction2(pisFirstInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_91(ptr, pisFirstInXact))
    fun get_IsFirstInTransaction2(pisFirstInXact: CValuesRef<*>?): Int = memScoped { get_IsFirstInTransaction2(pisFirstInXact?.getPointer(this)) }
    fun get_IsLastInTransaction2(pisLastInXact: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_92(ptr, pisLastInXact))
    fun get_IsLastInTransaction2(pisLastInXact: CValuesRef<*>?): Int = memScoped { get_IsLastInTransaction2(pisLastInXact?.getPointer(this)) }
    fun AttachCurrentSecurityContext2(): Int = checkHresult(abiIMSMQMessage4_93(ptr))
    fun get_SoapEnvelope(pbstrSoapEnvelope: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_94(ptr, pbstrSoapEnvelope))
    fun get_SoapEnvelope(pbstrSoapEnvelope: CValuesRef<*>?): Int = memScoped { get_SoapEnvelope(pbstrSoapEnvelope?.getPointer(this)) }
    fun get_CompoundMessage(pvarCompoundMessage: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_95(ptr, pvarCompoundMessage))
    fun get_CompoundMessage(pvarCompoundMessage: CValuesRef<*>?): Int = memScoped { get_CompoundMessage(pvarCompoundMessage?.getPointer(this)) }
    fun put_SoapHeader(bstrSoapHeader: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_96(ptr, bstrSoapHeader))
    fun put_SoapHeader(bstrSoapHeader: CValuesRef<*>?): Int = memScoped { put_SoapHeader(bstrSoapHeader?.getPointer(this)) }
    fun put_SoapBody(bstrSoapBody: CPointer<*>?): Int = checkHresult(abiIMSMQMessage4_97(ptr, bstrSoapBody))
    fun put_SoapBody(bstrSoapBody: CValuesRef<*>?): Int = memScoped { put_SoapBody(bstrSoapBody?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b23u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQMessage4Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Class(plClass: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_AuthLevel(plAuthLevel: COpaquePointer?): Int
    fun put_AuthLevel(lAuthLevel: Int): Int
    fun get_IsAuthenticated(pisAuthenticated: COpaquePointer?): Int
    fun get_Delivery(plDelivery: COpaquePointer?): Int
    fun put_Delivery(lDelivery: Int): Int
    fun get_Trace(plTrace: COpaquePointer?): Int
    fun put_Trace(lTrace: Int): Int
    fun get_Priority(plPriority: COpaquePointer?): Int
    fun put_Priority(lPriority: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_ResponseQueueInfo_v1(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo_v1(pqinfoResponse: COpaquePointer?): Int
    fun get_AppSpecific(plAppSpecific: COpaquePointer?): Int
    fun put_AppSpecific(lAppSpecific: Int): Int
    fun get_SourceMachineGuid(pbstrGuidSrcMachine: COpaquePointer?): Int
    fun get_BodyLength(pcbBody: COpaquePointer?): Int
    fun get_Body(pvarBody: COpaquePointer?): Int
    fun get_AdminQueueInfo_v1(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo_v1(pqinfoAdmin: COpaquePointer?): Int
    fun get_Id(pvarMsgId: COpaquePointer?): Int
    fun get_CorrelationId(pvarMsgId: COpaquePointer?): Int
    fun get_Ack(plAck: COpaquePointer?): Int
    fun put_Ack(lAck: Int): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_MaxTimeToReachQueue(plMaxTimeToReachQueue: COpaquePointer?): Int
    fun put_MaxTimeToReachQueue(lMaxTimeToReachQueue: Int): Int
    fun get_MaxTimeToReceive(plMaxTimeToReceive: COpaquePointer?): Int
    fun put_MaxTimeToReceive(lMaxTimeToReceive: Int): Int
    fun get_HashAlgorithm(plHashAlg: COpaquePointer?): Int
    fun put_HashAlgorithm(lHashAlg: Int): Int
    fun get_EncryptAlgorithm(plEncryptAlg: COpaquePointer?): Int
    fun put_EncryptAlgorithm(lEncryptAlg: Int): Int
    fun get_SentTime(pvarSentTime: COpaquePointer?): Int
    fun get_ArrivedTime(plArrivedTime: COpaquePointer?): Int
    fun get_DestinationQueueInfo(ppqinfoDest: COpaquePointer?): Int
    fun get_SenderCertificate(pvarSenderCert: COpaquePointer?): Int
    fun get_SenderId(pvarSenderId: COpaquePointer?): Int
    fun get_SenderIdType(plSenderIdType: COpaquePointer?): Int
    fun put_SenderIdType(lSenderIdType: Int): Int
    fun Send(DestinationQueue: COpaquePointer?, Transaction: COpaquePointer?): Int
    fun AttachCurrentSecurityContext(): Int
    fun get_SenderVersion(plSenderVersion: COpaquePointer?): Int
    fun get_Extension(pvarExtension: COpaquePointer?): Int
    fun get_ConnectorTypeGuid(pbstrGuidConnectorType: COpaquePointer?): Int
    fun put_ConnectorTypeGuid(bstrGuidConnectorType: COpaquePointer?): Int
    fun get_TransactionStatusQueueInfo(ppqinfoXactStatus: COpaquePointer?): Int
    fun get_DestinationSymmetricKey(pvarDestSymmKey: COpaquePointer?): Int
    fun get_Signature(pvarSignature: COpaquePointer?): Int
    fun get_AuthenticationProviderType(plAuthProvType: COpaquePointer?): Int
    fun put_AuthenticationProviderType(lAuthProvType: Int): Int
    fun get_AuthenticationProviderName(pbstrAuthProvName: COpaquePointer?): Int
    fun put_AuthenticationProviderName(bstrAuthProvName: COpaquePointer?): Int
    fun get_MsgClass(plMsgClass: COpaquePointer?): Int
    fun put_MsgClass(lMsgClass: Int): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_TransactionId(pvarXactId: COpaquePointer?): Int
    fun get_IsFirstInTransaction(pisFirstInXact: COpaquePointer?): Int
    fun get_IsLastInTransaction(pisLastInXact: COpaquePointer?): Int
    fun get_ResponseQueueInfo_v2(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo_v2(pqinfoResponse: COpaquePointer?): Int
    fun get_AdminQueueInfo_v2(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo_v2(pqinfoAdmin: COpaquePointer?): Int
    fun get_ReceivedAuthenticationLevel(psReceivedAuthenticationLevel: COpaquePointer?): Int
    fun get_ResponseQueueInfo(ppqinfoResponse: COpaquePointer?): Int
    fun putref_ResponseQueueInfo(pqinfoResponse: COpaquePointer?): Int
    fun get_AdminQueueInfo(ppqinfoAdmin: COpaquePointer?): Int
    fun putref_AdminQueueInfo(pqinfoAdmin: COpaquePointer?): Int
    fun get_ResponseDestination(ppdestResponse: COpaquePointer?): Int
    fun putref_ResponseDestination(pdestResponse: COpaquePointer?): Int
    fun get_Destination(ppdestDestination: COpaquePointer?): Int
    fun get_LookupId(pvarLookupId: COpaquePointer?): Int
    fun get_IsAuthenticated2(pisAuthenticated: COpaquePointer?): Int
    fun get_IsFirstInTransaction2(pisFirstInXact: COpaquePointer?): Int
    fun get_IsLastInTransaction2(pisLastInXact: COpaquePointer?): Int
    fun AttachCurrentSecurityContext2(): Int
    fun get_SoapEnvelope(pbstrSoapEnvelope: COpaquePointer?): Int
    fun get_CompoundMessage(pvarCompoundMessage: COpaquePointer?): Int
    fun put_SoapHeader(bstrSoapHeader: COpaquePointer?): Int
    fun put_SoapBody(bstrSoapBody: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b23u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b23u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_AuthLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_IsAuthenticated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_Delivery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_Trace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ResponseQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_ResponseQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_AppSpecific(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SourceMachineGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_BodyLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Body(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AdminQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_AdminQueueInfo_v1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_CorrelationId(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_Ack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_MaxTimeToReachQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_MaxTimeToReceive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_HashAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_EncryptAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SentTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ArrivedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_DestinationQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SenderCertificate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SenderId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_SenderIdType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).AttachCurrentSecurityContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SenderVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Extension(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ConnectorTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).put_ConnectorTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_TransactionStatusQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_DestinationSymmetricKey(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Signature(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AuthenticationProviderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_AuthenticationProviderType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AuthenticationProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).put_AuthenticationProviderName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_MsgClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQMessage4Impl).put_MsgClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_TransactionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_IsFirstInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_IsLastInTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ResponseQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_ResponseQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AdminQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_AdminQueueInfo_v2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ReceivedAuthenticationLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_ResponseQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_AdminQueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_ResponseDestination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).putref_ResponseDestination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_Destination(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_LookupId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_IsAuthenticated2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_IsFirstInTransaction2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_IsLastInTransaction2(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).AttachCurrentSecurityContext2() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_SoapEnvelope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).get_CompoundMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).put_SoapHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQMessage4Impl).put_SoapBody(a0) } },
            ))
        }
    }
}

private fun abiIMSMQOutgoingQueueManagement_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQOutgoingQueueManagement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQOutgoingQueueManagement_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQOutgoingQueueManagement_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQOutgoingQueueManagement_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQOutgoingQueueManagement_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSMQOutgoingQueueManagement(ptr: COpaquePointer) : IMSMQManagement(ptr) {
    fun get_State(plState: CPointer<*>?): Int = checkHresult(abiIMSMQOutgoingQueueManagement_16(ptr, plState))
    fun get_State(plState: CValuesRef<*>?): Int = memScoped { get_State(plState?.getPointer(this)) }
    fun get_NextHops(pvNextHops: CPointer<*>?): Int = checkHresult(abiIMSMQOutgoingQueueManagement_17(ptr, pvNextHops))
    fun get_NextHops(pvNextHops: CValuesRef<*>?): Int = memScoped { get_NextHops(pvNextHops?.getPointer(this)) }
    fun EodGetSendInfo(ppCollection: CPointer<*>?): Int = checkHresult(abiIMSMQOutgoingQueueManagement_18(ptr, ppCollection))
    fun EodGetSendInfo(ppCollection: CValuesRef<*>?): Int = memScoped { EodGetSendInfo(ppCollection?.getPointer(this)) }
    fun Resume(): Int = checkHresult(abiIMSMQOutgoingQueueManagement_19(ptr))
    fun Pause(): Int = checkHresult(abiIMSMQOutgoingQueueManagement_20(ptr))
    fun EodResend(): Int = checkHresult(abiIMSMQOutgoingQueueManagement_21(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c478fbu, 0xf9b0u, 0x4695u, 0x8a7f439ac94326d3uL)
    }
}

interface IMSMQOutgoingQueueManagementImpl : IMSMQManagementImpl {
    fun get_State(plState: COpaquePointer?): Int
    fun get_NextHops(pvNextHops: COpaquePointer?): Int
    fun EodGetSendInfo(ppCollection: COpaquePointer?): Int
    fun Resume(): Int
    fun Pause(): Int
    fun EodResend(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c478fbu, 0xf9b0u, 0x4695u, 0x8a7f439ac94326d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64c478fbu, 0xf9b0u, 0x4695u, 0x8a7f439ac94326d3uL), guidOf(0xbe5f0241u, 0xe489u, 0x4957u, 0x8cc4a452fcf3e23euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_Machine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_MessageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_ForeignStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_QueueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_IsLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_TransactionalStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_BytesInQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).get_NextHops(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).EodGetSendInfo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQOutgoingQueueManagementImpl).EodResend() } },
            ))
        }
    }
}

private fun abiIMSMQPrivateDestination_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQPrivateDestination_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IMSMQPrivateDestination(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Handle(pvarHandle: CPointer<*>?): Int = checkHresult(abiIMSMQPrivateDestination_7(ptr, pvarHandle))
    fun get_Handle(pvarHandle: CValuesRef<*>?): Int = memScoped { get_Handle(pvarHandle?.getPointer(this)) }
    fun put_Handle(varHandle: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQPrivateDestination_8(ptr, varHandle))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b17u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQPrivateDestinationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Handle(pvarHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b17u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b17u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateDestinationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateDestinationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateDestinationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateDestinationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateDestinationImpl).get_Handle(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMSMQPrivateEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQPrivateEvent_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIMSMQPrivateEvent_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IMSMQPrivateEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Hwnd(phwnd: CPointer<*>?): Int = checkHresult(abiIMSMQPrivateEvent_7(ptr, phwnd))
    fun get_Hwnd(phwnd: CValuesRef<*>?): Int = memScoped { get_Hwnd(phwnd?.getPointer(this)) }
    fun FireArrivedEvent(pq: CPointer<*>?, msgcursor: Int): Int = checkHresult(abiIMSMQPrivateEvent_8(ptr, pq, msgcursor))
    fun FireArrivedEvent(pq: CValuesRef<*>?, msgcursor: Int): Int = memScoped { FireArrivedEvent(pq?.getPointer(this), msgcursor) }
    fun FireArrivedErrorEvent(pq: CPointer<*>?, hrStatus: Int, msgcursor: Int): Int = checkHresult(abiIMSMQPrivateEvent_9(ptr, pq, hrStatus, msgcursor))
    fun FireArrivedErrorEvent(pq: CValuesRef<*>?, hrStatus: Int, msgcursor: Int): Int = memScoped { FireArrivedErrorEvent(pq?.getPointer(this), hrStatus, msgcursor) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7ab3341u, 0xc9d3u, 0x11d1u, 0xbb470080c7c5a2c0uL)
    }
}

interface IMSMQPrivateEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Hwnd(phwnd: COpaquePointer?): Int
    fun FireArrivedEvent(pq: COpaquePointer?, msgcursor: Int): Int
    fun FireArrivedErrorEvent(pq: COpaquePointer?, hrStatus: Int, msgcursor: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7ab3341u, 0xc9d3u, 0x11d1u, 0xbb470080c7c5a2c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7ab3341u, 0xc9d3u, 0x11d1u, 0xbb470080c7c5a2c0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQPrivateEventImpl).get_Hwnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IMSMQPrivateEventImpl).FireArrivedEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IMSMQPrivateEventImpl).FireArrivedErrorEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMSMQQuery_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

open class IMSMQQuery(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun LookupQueue(QueueGuid: CPointer<*>?, ServiceTypeGuid: CPointer<*>?, Label: CPointer<*>?, CreateTime: CPointer<*>?, ModifyTime: CPointer<*>?, RelServiceType: CPointer<*>?, RelLabel: CPointer<*>?, RelCreateTime: CPointer<*>?, RelModifyTime: CPointer<*>?, ppqinfos: CPointer<*>?): Int = checkHresult(abiIMSMQQuery_7(ptr, QueueGuid, ServiceTypeGuid, Label, CreateTime, ModifyTime, RelServiceType, RelLabel, RelCreateTime, RelModifyTime, ppqinfos))
    fun LookupQueue(QueueGuid: CValuesRef<*>?, ServiceTypeGuid: CValuesRef<*>?, Label: CValuesRef<*>?, CreateTime: CValuesRef<*>?, ModifyTime: CValuesRef<*>?, RelServiceType: CValuesRef<*>?, RelLabel: CValuesRef<*>?, RelCreateTime: CValuesRef<*>?, RelModifyTime: CValuesRef<*>?, ppqinfos: CValuesRef<*>?): Int = memScoped { LookupQueue(QueueGuid?.getPointer(this), ServiceTypeGuid?.getPointer(this), Label?.getPointer(this), CreateTime?.getPointer(this), ModifyTime?.getPointer(this), RelServiceType?.getPointer(this), RelLabel?.getPointer(this), RelCreateTime?.getPointer(this), RelModifyTime?.getPointer(this), ppqinfos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e072u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQQueryImpl : windows.win32.system.com.IDispatchImpl {
    fun LookupQueue(QueueGuid: COpaquePointer?, ServiceTypeGuid: COpaquePointer?, Label: COpaquePointer?, CreateTime: COpaquePointer?, ModifyTime: COpaquePointer?, RelServiceType: COpaquePointer?, RelLabel: COpaquePointer?, RelCreateTime: COpaquePointer?, RelModifyTime: COpaquePointer?, ppqinfos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e072u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e072u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSMQQueryImpl).LookupQueue(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
            ))
        }
    }
}

private fun abiIMSMQQuery2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIMSMQQuery2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQuery2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun LookupQueue(QueueGuid: CPointer<*>?, ServiceTypeGuid: CPointer<*>?, Label: CPointer<*>?, CreateTime: CPointer<*>?, ModifyTime: CPointer<*>?, RelServiceType: CPointer<*>?, RelLabel: CPointer<*>?, RelCreateTime: CPointer<*>?, RelModifyTime: CPointer<*>?, ppqinfos: CPointer<*>?): Int = checkHresult(abiIMSMQQuery2_7(ptr, QueueGuid, ServiceTypeGuid, Label, CreateTime, ModifyTime, RelServiceType, RelLabel, RelCreateTime, RelModifyTime, ppqinfos))
    fun LookupQueue(QueueGuid: CValuesRef<*>?, ServiceTypeGuid: CValuesRef<*>?, Label: CValuesRef<*>?, CreateTime: CValuesRef<*>?, ModifyTime: CValuesRef<*>?, RelServiceType: CValuesRef<*>?, RelLabel: CValuesRef<*>?, RelCreateTime: CValuesRef<*>?, RelModifyTime: CValuesRef<*>?, ppqinfos: CValuesRef<*>?): Int = memScoped { LookupQueue(QueueGuid?.getPointer(this), ServiceTypeGuid?.getPointer(this), Label?.getPointer(this), CreateTime?.getPointer(this), ModifyTime?.getPointer(this), RelServiceType?.getPointer(this), RelLabel?.getPointer(this), RelCreateTime?.getPointer(this), RelModifyTime?.getPointer(this), ppqinfos?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQuery2_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b0eu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQuery2Impl : windows.win32.system.com.IDispatchImpl {
    fun LookupQueue(QueueGuid: COpaquePointer?, ServiceTypeGuid: COpaquePointer?, Label: COpaquePointer?, CreateTime: COpaquePointer?, ModifyTime: COpaquePointer?, RelServiceType: COpaquePointer?, RelLabel: COpaquePointer?, RelCreateTime: COpaquePointer?, RelModifyTime: COpaquePointer?, ppqinfos: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b0eu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b0eu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQuery2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQuery2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQuery2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQuery2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSMQQuery2Impl).LookupQueue(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQuery2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQuery3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIMSMQQuery3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQuery3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11))

open class IMSMQQuery3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun LookupQueue_v2(QueueGuid: CPointer<*>?, ServiceTypeGuid: CPointer<*>?, Label: CPointer<*>?, CreateTime: CPointer<*>?, ModifyTime: CPointer<*>?, RelServiceType: CPointer<*>?, RelLabel: CPointer<*>?, RelCreateTime: CPointer<*>?, RelModifyTime: CPointer<*>?, ppqinfos: CPointer<*>?): Int = checkHresult(abiIMSMQQuery3_7(ptr, QueueGuid, ServiceTypeGuid, Label, CreateTime, ModifyTime, RelServiceType, RelLabel, RelCreateTime, RelModifyTime, ppqinfos))
    fun LookupQueue_v2(QueueGuid: CValuesRef<*>?, ServiceTypeGuid: CValuesRef<*>?, Label: CValuesRef<*>?, CreateTime: CValuesRef<*>?, ModifyTime: CValuesRef<*>?, RelServiceType: CValuesRef<*>?, RelLabel: CValuesRef<*>?, RelCreateTime: CValuesRef<*>?, RelModifyTime: CValuesRef<*>?, ppqinfos: CValuesRef<*>?): Int = memScoped { LookupQueue_v2(QueueGuid?.getPointer(this), ServiceTypeGuid?.getPointer(this), Label?.getPointer(this), CreateTime?.getPointer(this), ModifyTime?.getPointer(this), RelServiceType?.getPointer(this), RelLabel?.getPointer(this), RelCreateTime?.getPointer(this), RelModifyTime?.getPointer(this), ppqinfos?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQuery3_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun LookupQueue(QueueGuid: CPointer<*>?, ServiceTypeGuid: CPointer<*>?, Label: CPointer<*>?, CreateTime: CPointer<*>?, ModifyTime: CPointer<*>?, RelServiceType: CPointer<*>?, RelLabel: CPointer<*>?, RelCreateTime: CPointer<*>?, RelModifyTime: CPointer<*>?, MulticastAddress: CPointer<*>?, RelMulticastAddress: CPointer<*>?, ppqinfos: CPointer<*>?): Int = checkHresult(abiIMSMQQuery3_9(ptr, QueueGuid, ServiceTypeGuid, Label, CreateTime, ModifyTime, RelServiceType, RelLabel, RelCreateTime, RelModifyTime, MulticastAddress, RelMulticastAddress, ppqinfos))
    fun LookupQueue(QueueGuid: CValuesRef<*>?, ServiceTypeGuid: CValuesRef<*>?, Label: CValuesRef<*>?, CreateTime: CValuesRef<*>?, ModifyTime: CValuesRef<*>?, RelServiceType: CValuesRef<*>?, RelLabel: CValuesRef<*>?, RelCreateTime: CValuesRef<*>?, RelModifyTime: CValuesRef<*>?, MulticastAddress: CValuesRef<*>?, RelMulticastAddress: CValuesRef<*>?, ppqinfos: CValuesRef<*>?): Int = memScoped { LookupQueue(QueueGuid?.getPointer(this), ServiceTypeGuid?.getPointer(this), Label?.getPointer(this), CreateTime?.getPointer(this), ModifyTime?.getPointer(this), RelServiceType?.getPointer(this), RelLabel?.getPointer(this), RelCreateTime?.getPointer(this), RelModifyTime?.getPointer(this), MulticastAddress?.getPointer(this), RelMulticastAddress?.getPointer(this), ppqinfos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b19u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQuery3Impl : windows.win32.system.com.IDispatchImpl {
    fun LookupQueue_v2(QueueGuid: COpaquePointer?, ServiceTypeGuid: COpaquePointer?, Label: COpaquePointer?, CreateTime: COpaquePointer?, ModifyTime: COpaquePointer?, RelServiceType: COpaquePointer?, RelLabel: COpaquePointer?, RelCreateTime: COpaquePointer?, RelModifyTime: COpaquePointer?, ppqinfos: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun LookupQueue(QueueGuid: COpaquePointer?, ServiceTypeGuid: COpaquePointer?, Label: COpaquePointer?, CreateTime: COpaquePointer?, ModifyTime: COpaquePointer?, RelServiceType: COpaquePointer?, RelLabel: COpaquePointer?, RelCreateTime: COpaquePointer?, RelModifyTime: COpaquePointer?, MulticastAddress: COpaquePointer?, RelMulticastAddress: COpaquePointer?, ppqinfos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b19u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b19u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).LookupQueue_v2(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as IMSMQQuery3Impl).LookupQueue(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
            ))
        }
    }
}

private fun abiIMSMQQuery4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIMSMQQuery4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQuery4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11))

open class IMSMQQuery4(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun LookupQueue_v2(QueueGuid: CPointer<*>?, ServiceTypeGuid: CPointer<*>?, Label: CPointer<*>?, CreateTime: CPointer<*>?, ModifyTime: CPointer<*>?, RelServiceType: CPointer<*>?, RelLabel: CPointer<*>?, RelCreateTime: CPointer<*>?, RelModifyTime: CPointer<*>?, ppqinfos: CPointer<*>?): Int = checkHresult(abiIMSMQQuery4_7(ptr, QueueGuid, ServiceTypeGuid, Label, CreateTime, ModifyTime, RelServiceType, RelLabel, RelCreateTime, RelModifyTime, ppqinfos))
    fun LookupQueue_v2(QueueGuid: CValuesRef<*>?, ServiceTypeGuid: CValuesRef<*>?, Label: CValuesRef<*>?, CreateTime: CValuesRef<*>?, ModifyTime: CValuesRef<*>?, RelServiceType: CValuesRef<*>?, RelLabel: CValuesRef<*>?, RelCreateTime: CValuesRef<*>?, RelModifyTime: CValuesRef<*>?, ppqinfos: CValuesRef<*>?): Int = memScoped { LookupQueue_v2(QueueGuid?.getPointer(this), ServiceTypeGuid?.getPointer(this), Label?.getPointer(this), CreateTime?.getPointer(this), ModifyTime?.getPointer(this), RelServiceType?.getPointer(this), RelLabel?.getPointer(this), RelCreateTime?.getPointer(this), RelModifyTime?.getPointer(this), ppqinfos?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQuery4_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun LookupQueue(QueueGuid: CPointer<*>?, ServiceTypeGuid: CPointer<*>?, Label: CPointer<*>?, CreateTime: CPointer<*>?, ModifyTime: CPointer<*>?, RelServiceType: CPointer<*>?, RelLabel: CPointer<*>?, RelCreateTime: CPointer<*>?, RelModifyTime: CPointer<*>?, MulticastAddress: CPointer<*>?, RelMulticastAddress: CPointer<*>?, ppqinfos: CPointer<*>?): Int = checkHresult(abiIMSMQQuery4_9(ptr, QueueGuid, ServiceTypeGuid, Label, CreateTime, ModifyTime, RelServiceType, RelLabel, RelCreateTime, RelModifyTime, MulticastAddress, RelMulticastAddress, ppqinfos))
    fun LookupQueue(QueueGuid: CValuesRef<*>?, ServiceTypeGuid: CValuesRef<*>?, Label: CValuesRef<*>?, CreateTime: CValuesRef<*>?, ModifyTime: CValuesRef<*>?, RelServiceType: CValuesRef<*>?, RelLabel: CValuesRef<*>?, RelCreateTime: CValuesRef<*>?, RelModifyTime: CValuesRef<*>?, MulticastAddress: CValuesRef<*>?, RelMulticastAddress: CValuesRef<*>?, ppqinfos: CValuesRef<*>?): Int = memScoped { LookupQueue(QueueGuid?.getPointer(this), ServiceTypeGuid?.getPointer(this), Label?.getPointer(this), CreateTime?.getPointer(this), ModifyTime?.getPointer(this), RelServiceType?.getPointer(this), RelLabel?.getPointer(this), RelCreateTime?.getPointer(this), RelModifyTime?.getPointer(this), MulticastAddress?.getPointer(this), RelMulticastAddress?.getPointer(this), ppqinfos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b24u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQuery4Impl : windows.win32.system.com.IDispatchImpl {
    fun LookupQueue_v2(QueueGuid: COpaquePointer?, ServiceTypeGuid: COpaquePointer?, Label: COpaquePointer?, CreateTime: COpaquePointer?, ModifyTime: COpaquePointer?, RelServiceType: COpaquePointer?, RelLabel: COpaquePointer?, RelCreateTime: COpaquePointer?, RelModifyTime: COpaquePointer?, ppqinfos: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun LookupQueue(QueueGuid: COpaquePointer?, ServiceTypeGuid: COpaquePointer?, Label: COpaquePointer?, CreateTime: COpaquePointer?, ModifyTime: COpaquePointer?, RelServiceType: COpaquePointer?, RelLabel: COpaquePointer?, RelCreateTime: COpaquePointer?, RelModifyTime: COpaquePointer?, MulticastAddress: COpaquePointer?, RelMulticastAddress: COpaquePointer?, ppqinfos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b24u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b24u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).LookupQueue_v2(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as IMSMQQuery4Impl).LookupQueue(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
            ))
        }
    }
}

private fun abiIMSMQQueue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMSMQQueue_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IMSMQQueue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Access(plAccess: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_7(ptr, plAccess))
    fun get_Access(plAccess: CValuesRef<*>?): Int = memScoped { get_Access(plAccess?.getPointer(this)) }
    fun get_ShareMode(plShareMode: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_8(ptr, plShareMode))
    fun get_ShareMode(plShareMode: CValuesRef<*>?): Int = memScoped { get_ShareMode(plShareMode?.getPointer(this)) }
    fun get_QueueInfo(ppqinfo: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_9(ptr, ppqinfo))
    fun get_QueueInfo(ppqinfo: CValuesRef<*>?): Int = memScoped { get_QueueInfo(ppqinfo?.getPointer(this)) }
    fun get_Handle(plHandle: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_10(ptr, plHandle))
    fun get_Handle(plHandle: CValuesRef<*>?): Int = memScoped { get_Handle(plHandle?.getPointer(this)) }
    fun get_IsOpen(pisOpen: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_11(ptr, pisOpen))
    fun get_IsOpen(pisOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen(pisOpen?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIMSMQQueue_12(ptr))
    fun Receive(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_13(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Receive(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_14(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Peek(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun EnableNotification(Event: CPointer<*>?, Cursor: CPointer<*>?, ReceiveTimeout: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_15(ptr, Event, Cursor, ReceiveTimeout))
    fun EnableNotification(Event: CValuesRef<*>?, Cursor: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?): Int = memScoped { EnableNotification(Event?.getPointer(this), Cursor?.getPointer(this), ReceiveTimeout?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIMSMQQueue_16(ptr))
    fun ReceiveCurrent(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_17(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun ReceiveCurrent(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_18(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekNext(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue_19(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekCurrent(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e076u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQQueueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Access(plAccess: COpaquePointer?): Int
    fun get_ShareMode(plShareMode: COpaquePointer?): Int
    fun get_QueueInfo(ppqinfo: COpaquePointer?): Int
    fun get_Handle(plHandle: COpaquePointer?): Int
    fun get_IsOpen(pisOpen: COpaquePointer?): Int
    fun Close(): Int
    fun Receive(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun EnableNotification(Event: COpaquePointer?, Cursor: COpaquePointer?, ReceiveTimeout: COpaquePointer?): Int
    fun Reset(): Int
    fun ReceiveCurrent(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e076u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e076u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).get_Access(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).get_ShareMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).get_QueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).get_IsOpen(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).Receive(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).Peek(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).EnableNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).ReceiveCurrent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).PeekNext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueueImpl).PeekCurrent(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMSMQQueue2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue2_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMSMQQueue2_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMSMQQueue2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMSMQQueue2_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue2_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueue2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Access(plAccess: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_7(ptr, plAccess))
    fun get_Access(plAccess: CValuesRef<*>?): Int = memScoped { get_Access(plAccess?.getPointer(this)) }
    fun get_ShareMode(plShareMode: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_8(ptr, plShareMode))
    fun get_ShareMode(plShareMode: CValuesRef<*>?): Int = memScoped { get_ShareMode(plShareMode?.getPointer(this)) }
    fun get_QueueInfo(ppqinfo: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_9(ptr, ppqinfo))
    fun get_QueueInfo(ppqinfo: CValuesRef<*>?): Int = memScoped { get_QueueInfo(ppqinfo?.getPointer(this)) }
    fun get_Handle(plHandle: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_10(ptr, plHandle))
    fun get_Handle(plHandle: CValuesRef<*>?): Int = memScoped { get_Handle(plHandle?.getPointer(this)) }
    fun get_IsOpen(pisOpen: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_11(ptr, pisOpen))
    fun get_IsOpen(pisOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen(pisOpen?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIMSMQQueue2_12(ptr))
    fun Receive_v1(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_13(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Receive_v1(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive_v1(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_14(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Peek_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun EnableNotification(Event: CPointer<*>?, Cursor: CPointer<*>?, ReceiveTimeout: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_15(ptr, Event, Cursor, ReceiveTimeout))
    fun EnableNotification(Event: CValuesRef<*>?, Cursor: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?): Int = memScoped { EnableNotification(Event?.getPointer(this), Cursor?.getPointer(this), ReceiveTimeout?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIMSMQQueue2_16(ptr))
    fun ReceiveCurrent_v1(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_17(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun ReceiveCurrent_v1(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent_v1(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_18(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekNext_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_19(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekCurrent_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Receive(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_20(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun Receive(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_21(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun Peek(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveCurrent(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_22(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun ReceiveCurrent(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_23(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun PeekNext(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_24(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun PeekCurrent(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueue2_25(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef0574e0u, 0x6d8u, 0x11d3u, 0xb10000e02c074f6buL)
    }
}

interface IMSMQQueue2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Access(plAccess: COpaquePointer?): Int
    fun get_ShareMode(plShareMode: COpaquePointer?): Int
    fun get_QueueInfo(ppqinfo: COpaquePointer?): Int
    fun get_Handle(plHandle: COpaquePointer?): Int
    fun get_IsOpen(pisOpen: COpaquePointer?): Int
    fun Close(): Int
    fun Receive_v1(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun EnableNotification(Event: COpaquePointer?, Cursor: COpaquePointer?, ReceiveTimeout: COpaquePointer?): Int
    fun Reset(): Int
    fun ReceiveCurrent_v1(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Receive(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun ReceiveCurrent(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef0574e0u, 0x6d8u, 0x11d3u, 0xb10000e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef0574e0u, 0x6d8u, 0x11d3u, 0xb10000e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).get_Access(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).get_ShareMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).get_QueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).get_IsOpen(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Receive_v1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Peek_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).EnableNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).ReceiveCurrent_v1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).PeekNext_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).PeekCurrent_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Receive(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).Peek(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).ReceiveCurrent(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).PeekNext(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).PeekCurrent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueue3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue3_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMSMQQueue3_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue3_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue3_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue3_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMSMQQueue3_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMSMQQueue3_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue3_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

private fun abiIMSMQQueue3_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

private fun abiIMSMQQueue3_29(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

private fun abiIMSMQQueue3_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue3_32(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4)) }

private fun abiIMSMQQueue3_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4)) }

private fun abiIMSMQQueue3_34(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4)) }

private fun abiIMSMQQueue3_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue3_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue3_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue3_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueue3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Access(plAccess: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_7(ptr, plAccess))
    fun get_Access(plAccess: CValuesRef<*>?): Int = memScoped { get_Access(plAccess?.getPointer(this)) }
    fun get_ShareMode(plShareMode: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_8(ptr, plShareMode))
    fun get_ShareMode(plShareMode: CValuesRef<*>?): Int = memScoped { get_ShareMode(plShareMode?.getPointer(this)) }
    fun get_QueueInfo(ppqinfo: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_9(ptr, ppqinfo))
    fun get_QueueInfo(ppqinfo: CValuesRef<*>?): Int = memScoped { get_QueueInfo(ppqinfo?.getPointer(this)) }
    fun get_Handle(plHandle: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_10(ptr, plHandle))
    fun get_Handle(plHandle: CValuesRef<*>?): Int = memScoped { get_Handle(plHandle?.getPointer(this)) }
    fun get_IsOpen(pisOpen: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_11(ptr, pisOpen))
    fun get_IsOpen(pisOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen(pisOpen?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIMSMQQueue3_12(ptr))
    fun Receive_v1(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_13(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Receive_v1(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive_v1(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_14(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Peek_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun EnableNotification(Event: CPointer<*>?, Cursor: CPointer<*>?, ReceiveTimeout: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_15(ptr, Event, Cursor, ReceiveTimeout))
    fun EnableNotification(Event: CValuesRef<*>?, Cursor: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?): Int = memScoped { EnableNotification(Event?.getPointer(this), Cursor?.getPointer(this), ReceiveTimeout?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIMSMQQueue3_16(ptr))
    fun ReceiveCurrent_v1(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_17(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun ReceiveCurrent_v1(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent_v1(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_18(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekNext_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_19(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekCurrent_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Receive(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_20(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun Receive(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_21(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun Peek(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveCurrent(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_22(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun ReceiveCurrent(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_23(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun PeekNext(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_24(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun PeekCurrent(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_25(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_Handle2(pvarHandle: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_26(ptr, pvarHandle))
    fun get_Handle2(pvarHandle: CValuesRef<*>?): Int = memScoped { get_Handle2(pvarHandle?.getPointer(this)) }
    fun ReceiveByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_27(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveByLookupId(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_28(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveNextByLookupId(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceivePreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_29(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceivePreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceivePreviousByLookupId(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveFirstByLookupId(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_30(ptr, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveFirstByLookupId(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveFirstByLookupId(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveLastByLookupId(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_31(ptr, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveLastByLookupId(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveLastByLookupId(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_32(ptr, LookupId, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekByLookupId(LookupId, WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_33(ptr, LookupId, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNextByLookupId(LookupId, WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekPreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_34(ptr, LookupId, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekPreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekPreviousByLookupId(LookupId, WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekFirstByLookupId(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_35(ptr, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekFirstByLookupId(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekFirstByLookupId(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekLastByLookupId(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_36(ptr, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekLastByLookupId(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekLastByLookupId(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Purge(): Int = checkHresult(abiIMSMQQueue3_37(ptr))
    fun get_IsOpen2(pisOpen: CPointer<*>?): Int = checkHresult(abiIMSMQQueue3_38(ptr, pisOpen))
    fun get_IsOpen2(pisOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen2(pisOpen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1bu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueue3Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Access(plAccess: COpaquePointer?): Int
    fun get_ShareMode(plShareMode: COpaquePointer?): Int
    fun get_QueueInfo(ppqinfo: COpaquePointer?): Int
    fun get_Handle(plHandle: COpaquePointer?): Int
    fun get_IsOpen(pisOpen: COpaquePointer?): Int
    fun Close(): Int
    fun Receive_v1(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun EnableNotification(Event: COpaquePointer?, Cursor: COpaquePointer?, ReceiveTimeout: COpaquePointer?): Int
    fun Reset(): Int
    fun ReceiveCurrent_v1(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Receive(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun ReceiveCurrent(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_Handle2(pvarHandle: COpaquePointer?): Int
    fun ReceiveFirstByLookupId(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun ReceiveLastByLookupId(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekFirstByLookupId(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekLastByLookupId(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Purge(): Int
    fun get_IsOpen2(pisOpen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1bu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b1bu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_Access(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_ShareMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_QueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_IsOpen(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Receive_v1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Peek_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).EnableNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).ReceiveCurrent_v1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).PeekNext_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).PeekCurrent_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Receive(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Peek(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).ReceiveCurrent(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).PeekNext(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).PeekCurrent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_Handle2(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).ReceiveFirstByLookupId(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).ReceiveLastByLookupId(a0, a1, a2, a3, a4) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).PeekFirstByLookupId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).PeekLastByLookupId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).Purge() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue3Impl).get_IsOpen2(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueue4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue4_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue4_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMSMQQueue4_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue4_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue4_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue4_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMSMQQueue4_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMSMQQueue4_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

private fun abiIMSMQQueue4_28(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

private fun abiIMSMQQueue4_29(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

private fun abiIMSMQQueue4_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMSMQQueue4_32(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4)) }

private fun abiIMSMQQueue4_33(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4)) }

private fun abiIMSMQQueue4_34(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4)) }

private fun abiIMSMQQueue4_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue4_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIMSMQQueue4_37(self: COpaquePointer?): Int = method(self, 37).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueue4_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueue4_39(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3), address(a4), address(a5)) }

open class IMSMQQueue4(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Access(plAccess: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_7(ptr, plAccess))
    fun get_Access(plAccess: CValuesRef<*>?): Int = memScoped { get_Access(plAccess?.getPointer(this)) }
    fun get_ShareMode(plShareMode: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_8(ptr, plShareMode))
    fun get_ShareMode(plShareMode: CValuesRef<*>?): Int = memScoped { get_ShareMode(plShareMode?.getPointer(this)) }
    fun get_QueueInfo(ppqinfo: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_9(ptr, ppqinfo))
    fun get_QueueInfo(ppqinfo: CValuesRef<*>?): Int = memScoped { get_QueueInfo(ppqinfo?.getPointer(this)) }
    fun get_Handle(plHandle: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_10(ptr, plHandle))
    fun get_Handle(plHandle: CValuesRef<*>?): Int = memScoped { get_Handle(plHandle?.getPointer(this)) }
    fun get_IsOpen(pisOpen: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_11(ptr, pisOpen))
    fun get_IsOpen(pisOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen(pisOpen?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIMSMQQueue4_12(ptr))
    fun Receive_v1(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_13(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Receive_v1(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive_v1(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_14(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun Peek_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun EnableNotification(Event: CPointer<*>?, Cursor: CPointer<*>?, ReceiveTimeout: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_15(ptr, Event, Cursor, ReceiveTimeout))
    fun EnableNotification(Event: CValuesRef<*>?, Cursor: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?): Int = memScoped { EnableNotification(Event?.getPointer(this), Cursor?.getPointer(this), ReceiveTimeout?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIMSMQQueue4_16(ptr))
    fun ReceiveCurrent_v1(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_17(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun ReceiveCurrent_v1(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent_v1(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_18(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekNext_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent_v1(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_19(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, ppmsg))
    fun PeekCurrent_v1(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent_v1(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Receive(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_20(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun Receive(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Receive(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Peek(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_21(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun Peek(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { Peek(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveCurrent(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_22(ptr, Transaction, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun ReceiveCurrent(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveCurrent(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNext(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_23(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun PeekNext(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNext(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekCurrent(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, ReceiveTimeout: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_24(ptr, WantDestinationQueue, WantBody, ReceiveTimeout, WantConnectorType, ppmsg))
    fun PeekCurrent(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, ReceiveTimeout: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekCurrent(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), ReceiveTimeout?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_25(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_Handle2(pvarHandle: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_26(ptr, pvarHandle))
    fun get_Handle2(pvarHandle: CValuesRef<*>?): Int = memScoped { get_Handle2(pvarHandle?.getPointer(this)) }
    fun ReceiveByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_27(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveByLookupId(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_28(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveNextByLookupId(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceivePreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_29(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceivePreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceivePreviousByLookupId(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveFirstByLookupId(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_30(ptr, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveFirstByLookupId(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveFirstByLookupId(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun ReceiveLastByLookupId(Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_31(ptr, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveLastByLookupId(Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveLastByLookupId(Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_32(ptr, LookupId, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekByLookupId(LookupId, WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_33(ptr, LookupId, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekNextByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekNextByLookupId(LookupId, WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekPreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_34(ptr, LookupId, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekPreviousByLookupId(LookupId: CValue<windows.win32.system.variant.VARIANT>, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekPreviousByLookupId(LookupId, WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekFirstByLookupId(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_35(ptr, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekFirstByLookupId(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekFirstByLookupId(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun PeekLastByLookupId(WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_36(ptr, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun PeekLastByLookupId(WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { PeekLastByLookupId(WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }
    fun Purge(): Int = checkHresult(abiIMSMQQueue4_37(ptr))
    fun get_IsOpen2(pisOpen: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_38(ptr, pisOpen))
    fun get_IsOpen2(pisOpen: CValuesRef<*>?): Int = memScoped { get_IsOpen2(pisOpen?.getPointer(this)) }
    fun ReceiveByLookupIdAllowPeek(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CPointer<*>?, WantDestinationQueue: CPointer<*>?, WantBody: CPointer<*>?, WantConnectorType: CPointer<*>?, ppmsg: CPointer<*>?): Int = checkHresult(abiIMSMQQueue4_39(ptr, LookupId, Transaction, WantDestinationQueue, WantBody, WantConnectorType, ppmsg))
    fun ReceiveByLookupIdAllowPeek(LookupId: CValue<windows.win32.system.variant.VARIANT>, Transaction: CValuesRef<*>?, WantDestinationQueue: CValuesRef<*>?, WantBody: CValuesRef<*>?, WantConnectorType: CValuesRef<*>?, ppmsg: CValuesRef<*>?): Int = memScoped { ReceiveByLookupIdAllowPeek(LookupId, Transaction?.getPointer(this), WantDestinationQueue?.getPointer(this), WantBody?.getPointer(this), WantConnectorType?.getPointer(this), ppmsg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b20u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueue4Impl : windows.win32.system.com.IDispatchImpl {
    fun get_Access(plAccess: COpaquePointer?): Int
    fun get_ShareMode(plShareMode: COpaquePointer?): Int
    fun get_QueueInfo(ppqinfo: COpaquePointer?): Int
    fun get_Handle(plHandle: COpaquePointer?): Int
    fun get_IsOpen(pisOpen: COpaquePointer?): Int
    fun Close(): Int
    fun Receive_v1(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun EnableNotification(Event: COpaquePointer?, Cursor: COpaquePointer?, ReceiveTimeout: COpaquePointer?): Int
    fun Reset(): Int
    fun ReceiveCurrent_v1(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent_v1(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Receive(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Peek(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun ReceiveCurrent(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekNext(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekCurrent(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, ReceiveTimeout: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_Handle2(pvarHandle: COpaquePointer?): Int
    fun ReceiveFirstByLookupId(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun ReceiveLastByLookupId(Transaction: COpaquePointer?, WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekFirstByLookupId(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun PeekLastByLookupId(WantDestinationQueue: COpaquePointer?, WantBody: COpaquePointer?, WantConnectorType: COpaquePointer?, ppmsg: COpaquePointer?): Int
    fun Purge(): Int
    fun get_IsOpen2(pisOpen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b20u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b20u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_Access(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_ShareMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_QueueInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_IsOpen(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Receive_v1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Peek_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).EnableNotification(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).ReceiveCurrent_v1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).PeekNext_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).PeekCurrent_v1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Receive(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Peek(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).ReceiveCurrent(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).PeekNext(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).PeekCurrent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_Handle2(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).ReceiveFirstByLookupId(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).ReceiveLastByLookupId(a0, a1, a2, a3, a4) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).PeekFirstByLookupId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).PeekLastByLookupId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).Purge() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueue4Impl).get_IsOpen2(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMSMQQueueInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQQueueInfo_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo_34(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMSMQQueueInfo_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMSMQQueueInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_QueueGuid(pbstrGuidQueue: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_7(ptr, pbstrGuidQueue))
    fun get_QueueGuid(pbstrGuidQueue: CValuesRef<*>?): Int = memScoped { get_QueueGuid(pbstrGuidQueue?.getPointer(this)) }
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_8(ptr, pbstrGuidServiceType))
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CValuesRef<*>?): Int = memScoped { get_ServiceTypeGuid(pbstrGuidServiceType?.getPointer(this)) }
    fun put_ServiceTypeGuid(bstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_9(ptr, bstrGuidServiceType))
    fun put_ServiceTypeGuid(bstrGuidServiceType: CValuesRef<*>?): Int = memScoped { put_ServiceTypeGuid(bstrGuidServiceType?.getPointer(this)) }
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_10(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_11(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_PathName(pbstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_12(ptr, pbstrPathName))
    fun get_PathName(pbstrPathName: CValuesRef<*>?): Int = memScoped { get_PathName(pbstrPathName?.getPointer(this)) }
    fun put_PathName(bstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_13(ptr, bstrPathName))
    fun put_PathName(bstrPathName: CValuesRef<*>?): Int = memScoped { put_PathName(bstrPathName?.getPointer(this)) }
    fun get_FormatName(pbstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_14(ptr, pbstrFormatName))
    fun get_FormatName(pbstrFormatName: CValuesRef<*>?): Int = memScoped { get_FormatName(pbstrFormatName?.getPointer(this)) }
    fun put_FormatName(bstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_15(ptr, bstrFormatName))
    fun put_FormatName(bstrFormatName: CValuesRef<*>?): Int = memScoped { put_FormatName(bstrFormatName?.getPointer(this)) }
    fun get_IsTransactional(pisTransactional: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_16(ptr, pisTransactional))
    fun get_IsTransactional(pisTransactional: CValuesRef<*>?): Int = memScoped { get_IsTransactional(pisTransactional?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_17(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQQueueInfo_18(ptr, lPrivLevel))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQQueueInfo_20(ptr, lJournal))
    fun get_Quota(plQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_21(ptr, plQuota))
    fun get_Quota(plQuota: CValuesRef<*>?): Int = memScoped { get_Quota(plQuota?.getPointer(this)) }
    fun put_Quota(lQuota: Int): Int = checkHresult(abiIMSMQQueueInfo_22(ptr, lQuota))
    fun get_BasePriority(plBasePriority: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_23(ptr, plBasePriority))
    fun get_BasePriority(plBasePriority: CValuesRef<*>?): Int = memScoped { get_BasePriority(plBasePriority?.getPointer(this)) }
    fun put_BasePriority(lBasePriority: Int): Int = checkHresult(abiIMSMQQueueInfo_24(ptr, lBasePriority))
    fun get_CreateTime(pvarCreateTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_25(ptr, pvarCreateTime))
    fun get_CreateTime(pvarCreateTime: CValuesRef<*>?): Int = memScoped { get_CreateTime(pvarCreateTime?.getPointer(this)) }
    fun get_ModifyTime(pvarModifyTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_26(ptr, pvarModifyTime))
    fun get_ModifyTime(pvarModifyTime: CValuesRef<*>?): Int = memScoped { get_ModifyTime(pvarModifyTime?.getPointer(this)) }
    fun get_Authenticate(plAuthenticate: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_27(ptr, plAuthenticate))
    fun get_Authenticate(plAuthenticate: CValuesRef<*>?): Int = memScoped { get_Authenticate(plAuthenticate?.getPointer(this)) }
    fun put_Authenticate(lAuthenticate: Int): Int = checkHresult(abiIMSMQQueueInfo_28(ptr, lAuthenticate))
    fun get_JournalQuota(plJournalQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_29(ptr, plJournalQuota))
    fun get_JournalQuota(plJournalQuota: CValuesRef<*>?): Int = memScoped { get_JournalQuota(plJournalQuota?.getPointer(this)) }
    fun put_JournalQuota(lJournalQuota: Int): Int = checkHresult(abiIMSMQQueueInfo_30(ptr, lJournalQuota))
    fun get_IsWorldReadable(pisWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_31(ptr, pisWorldReadable))
    fun get_IsWorldReadable(pisWorldReadable: CValuesRef<*>?): Int = memScoped { get_IsWorldReadable(pisWorldReadable?.getPointer(this)) }
    fun Create(IsTransactional: CPointer<*>?, IsWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_32(ptr, IsTransactional, IsWorldReadable))
    fun Create(IsTransactional: CValuesRef<*>?, IsWorldReadable: CValuesRef<*>?): Int = memScoped { Create(IsTransactional?.getPointer(this), IsWorldReadable?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIMSMQQueueInfo_33(ptr))
    fun Open(Access: Int, ShareMode: Int, ppq: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo_34(ptr, Access, ShareMode, ppq))
    fun Open(Access: Int, ShareMode: Int, ppq: CValuesRef<*>?): Int = memScoped { Open(Access, ShareMode, ppq?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIMSMQQueueInfo_35(ptr))
    fun Update(): Int = checkHresult(abiIMSMQQueueInfo_36(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e07bu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQQueueInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_QueueGuid(pbstrGuidQueue: COpaquePointer?): Int
    fun get_ServiceTypeGuid(pbstrGuidServiceType: COpaquePointer?): Int
    fun put_ServiceTypeGuid(bstrGuidServiceType: COpaquePointer?): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_PathName(pbstrPathName: COpaquePointer?): Int
    fun put_PathName(bstrPathName: COpaquePointer?): Int
    fun get_FormatName(pbstrFormatName: COpaquePointer?): Int
    fun put_FormatName(bstrFormatName: COpaquePointer?): Int
    fun get_IsTransactional(pisTransactional: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_Quota(plQuota: COpaquePointer?): Int
    fun put_Quota(lQuota: Int): Int
    fun get_BasePriority(plBasePriority: COpaquePointer?): Int
    fun put_BasePriority(lBasePriority: Int): Int
    fun get_CreateTime(pvarCreateTime: COpaquePointer?): Int
    fun get_ModifyTime(pvarModifyTime: COpaquePointer?): Int
    fun get_Authenticate(plAuthenticate: COpaquePointer?): Int
    fun put_Authenticate(lAuthenticate: Int): Int
    fun get_JournalQuota(plJournalQuota: COpaquePointer?): Int
    fun put_JournalQuota(lJournalQuota: Int): Int
    fun get_IsWorldReadable(pisWorldReadable: COpaquePointer?): Int
    fun Create(IsTransactional: COpaquePointer?, IsWorldReadable: COpaquePointer?): Int
    fun Delete(): Int
    fun Open(Access: Int, ShareMode: Int, ppq: COpaquePointer?): Int
    fun Refresh(): Int
    fun Update(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e07bu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e07bu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_QueueGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).put_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).put_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).put_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_IsTransactional(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfoImpl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfoImpl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfoImpl).put_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfoImpl).put_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_CreateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_ModifyTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfoImpl).put_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfoImpl).put_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).get_IsWorldReadable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfoImpl).Update() } },
            ))
        }
    }
}

private fun abiIMSMQQueueInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo2_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQQueueInfo2_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo2_34(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMSMQQueueInfo2_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo2_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo2_40(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IMSMQQueueInfo2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_QueueGuid(pbstrGuidQueue: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_7(ptr, pbstrGuidQueue))
    fun get_QueueGuid(pbstrGuidQueue: CValuesRef<*>?): Int = memScoped { get_QueueGuid(pbstrGuidQueue?.getPointer(this)) }
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_8(ptr, pbstrGuidServiceType))
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CValuesRef<*>?): Int = memScoped { get_ServiceTypeGuid(pbstrGuidServiceType?.getPointer(this)) }
    fun put_ServiceTypeGuid(bstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_9(ptr, bstrGuidServiceType))
    fun put_ServiceTypeGuid(bstrGuidServiceType: CValuesRef<*>?): Int = memScoped { put_ServiceTypeGuid(bstrGuidServiceType?.getPointer(this)) }
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_10(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_11(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_PathName(pbstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_12(ptr, pbstrPathName))
    fun get_PathName(pbstrPathName: CValuesRef<*>?): Int = memScoped { get_PathName(pbstrPathName?.getPointer(this)) }
    fun put_PathName(bstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_13(ptr, bstrPathName))
    fun put_PathName(bstrPathName: CValuesRef<*>?): Int = memScoped { put_PathName(bstrPathName?.getPointer(this)) }
    fun get_FormatName(pbstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_14(ptr, pbstrFormatName))
    fun get_FormatName(pbstrFormatName: CValuesRef<*>?): Int = memScoped { get_FormatName(pbstrFormatName?.getPointer(this)) }
    fun put_FormatName(bstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_15(ptr, bstrFormatName))
    fun put_FormatName(bstrFormatName: CValuesRef<*>?): Int = memScoped { put_FormatName(bstrFormatName?.getPointer(this)) }
    fun get_IsTransactional(pisTransactional: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_16(ptr, pisTransactional))
    fun get_IsTransactional(pisTransactional: CValuesRef<*>?): Int = memScoped { get_IsTransactional(pisTransactional?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_17(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQQueueInfo2_18(ptr, lPrivLevel))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQQueueInfo2_20(ptr, lJournal))
    fun get_Quota(plQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_21(ptr, plQuota))
    fun get_Quota(plQuota: CValuesRef<*>?): Int = memScoped { get_Quota(plQuota?.getPointer(this)) }
    fun put_Quota(lQuota: Int): Int = checkHresult(abiIMSMQQueueInfo2_22(ptr, lQuota))
    fun get_BasePriority(plBasePriority: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_23(ptr, plBasePriority))
    fun get_BasePriority(plBasePriority: CValuesRef<*>?): Int = memScoped { get_BasePriority(plBasePriority?.getPointer(this)) }
    fun put_BasePriority(lBasePriority: Int): Int = checkHresult(abiIMSMQQueueInfo2_24(ptr, lBasePriority))
    fun get_CreateTime(pvarCreateTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_25(ptr, pvarCreateTime))
    fun get_CreateTime(pvarCreateTime: CValuesRef<*>?): Int = memScoped { get_CreateTime(pvarCreateTime?.getPointer(this)) }
    fun get_ModifyTime(pvarModifyTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_26(ptr, pvarModifyTime))
    fun get_ModifyTime(pvarModifyTime: CValuesRef<*>?): Int = memScoped { get_ModifyTime(pvarModifyTime?.getPointer(this)) }
    fun get_Authenticate(plAuthenticate: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_27(ptr, plAuthenticate))
    fun get_Authenticate(plAuthenticate: CValuesRef<*>?): Int = memScoped { get_Authenticate(plAuthenticate?.getPointer(this)) }
    fun put_Authenticate(lAuthenticate: Int): Int = checkHresult(abiIMSMQQueueInfo2_28(ptr, lAuthenticate))
    fun get_JournalQuota(plJournalQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_29(ptr, plJournalQuota))
    fun get_JournalQuota(plJournalQuota: CValuesRef<*>?): Int = memScoped { get_JournalQuota(plJournalQuota?.getPointer(this)) }
    fun put_JournalQuota(lJournalQuota: Int): Int = checkHresult(abiIMSMQQueueInfo2_30(ptr, lJournalQuota))
    fun get_IsWorldReadable(pisWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_31(ptr, pisWorldReadable))
    fun get_IsWorldReadable(pisWorldReadable: CValuesRef<*>?): Int = memScoped { get_IsWorldReadable(pisWorldReadable?.getPointer(this)) }
    fun Create(IsTransactional: CPointer<*>?, IsWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_32(ptr, IsTransactional, IsWorldReadable))
    fun Create(IsTransactional: CValuesRef<*>?, IsWorldReadable: CValuesRef<*>?): Int = memScoped { Create(IsTransactional?.getPointer(this), IsWorldReadable?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIMSMQQueueInfo2_33(ptr))
    fun Open(Access: Int, ShareMode: Int, ppq: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_34(ptr, Access, ShareMode, ppq))
    fun Open(Access: Int, ShareMode: Int, ppq: CValuesRef<*>?): Int = memScoped { Open(Access, ShareMode, ppq?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIMSMQQueueInfo2_35(ptr))
    fun Update(): Int = checkHresult(abiIMSMQQueueInfo2_36(ptr))
    fun get_PathNameDNS(pbstrPathNameDNS: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_37(ptr, pbstrPathNameDNS))
    fun get_PathNameDNS(pbstrPathNameDNS: CValuesRef<*>?): Int = memScoped { get_PathNameDNS(pbstrPathNameDNS?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_38(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_Security(pvarSecurity: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo2_39(ptr, pvarSecurity))
    fun get_Security(pvarSecurity: CValuesRef<*>?): Int = memScoped { get_Security(pvarSecurity?.getPointer(this)) }
    fun put_Security(varSecurity: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQQueueInfo2_40(ptr, varSecurity))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd174a80u, 0x89cfu, 0x11d2u, 0xb0f200e02c074f6buL)
    }
}

interface IMSMQQueueInfo2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_QueueGuid(pbstrGuidQueue: COpaquePointer?): Int
    fun get_ServiceTypeGuid(pbstrGuidServiceType: COpaquePointer?): Int
    fun put_ServiceTypeGuid(bstrGuidServiceType: COpaquePointer?): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_PathName(pbstrPathName: COpaquePointer?): Int
    fun put_PathName(bstrPathName: COpaquePointer?): Int
    fun get_FormatName(pbstrFormatName: COpaquePointer?): Int
    fun put_FormatName(bstrFormatName: COpaquePointer?): Int
    fun get_IsTransactional(pisTransactional: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_Quota(plQuota: COpaquePointer?): Int
    fun put_Quota(lQuota: Int): Int
    fun get_BasePriority(plBasePriority: COpaquePointer?): Int
    fun put_BasePriority(lBasePriority: Int): Int
    fun get_CreateTime(pvarCreateTime: COpaquePointer?): Int
    fun get_ModifyTime(pvarModifyTime: COpaquePointer?): Int
    fun get_Authenticate(plAuthenticate: COpaquePointer?): Int
    fun put_Authenticate(lAuthenticate: Int): Int
    fun get_JournalQuota(plJournalQuota: COpaquePointer?): Int
    fun put_JournalQuota(lJournalQuota: Int): Int
    fun get_IsWorldReadable(pisWorldReadable: COpaquePointer?): Int
    fun Create(IsTransactional: COpaquePointer?, IsWorldReadable: COpaquePointer?): Int
    fun Delete(): Int
    fun Open(Access: Int, ShareMode: Int, ppq: COpaquePointer?): Int
    fun Refresh(): Int
    fun Update(): Int
    fun get_PathNameDNS(pbstrPathNameDNS: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_Security(pvarSecurity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd174a80u, 0x89cfu, 0x11d2u, 0xb0f200e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd174a80u, 0x89cfu, 0x11d2u, 0xb0f200e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_QueueGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_IsTransactional(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_CreateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_ModifyTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo2Impl).put_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_IsWorldReadable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).Update() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_PathNameDNS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo2Impl).get_Security(a0) } },
                null,
            ))
        }
    }
}

private fun abiIMSMQQueueInfo3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo3_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo3_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo3_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo3_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo3_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQQueueInfo3_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo3_34(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMSMQQueueInfo3_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo3_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo3_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_40(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQQueueInfo3_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo3_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueInfo3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_QueueGuid(pbstrGuidQueue: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_7(ptr, pbstrGuidQueue))
    fun get_QueueGuid(pbstrGuidQueue: CValuesRef<*>?): Int = memScoped { get_QueueGuid(pbstrGuidQueue?.getPointer(this)) }
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_8(ptr, pbstrGuidServiceType))
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CValuesRef<*>?): Int = memScoped { get_ServiceTypeGuid(pbstrGuidServiceType?.getPointer(this)) }
    fun put_ServiceTypeGuid(bstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_9(ptr, bstrGuidServiceType))
    fun put_ServiceTypeGuid(bstrGuidServiceType: CValuesRef<*>?): Int = memScoped { put_ServiceTypeGuid(bstrGuidServiceType?.getPointer(this)) }
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_10(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_11(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_PathName(pbstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_12(ptr, pbstrPathName))
    fun get_PathName(pbstrPathName: CValuesRef<*>?): Int = memScoped { get_PathName(pbstrPathName?.getPointer(this)) }
    fun put_PathName(bstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_13(ptr, bstrPathName))
    fun put_PathName(bstrPathName: CValuesRef<*>?): Int = memScoped { put_PathName(bstrPathName?.getPointer(this)) }
    fun get_FormatName(pbstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_14(ptr, pbstrFormatName))
    fun get_FormatName(pbstrFormatName: CValuesRef<*>?): Int = memScoped { get_FormatName(pbstrFormatName?.getPointer(this)) }
    fun put_FormatName(bstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_15(ptr, bstrFormatName))
    fun put_FormatName(bstrFormatName: CValuesRef<*>?): Int = memScoped { put_FormatName(bstrFormatName?.getPointer(this)) }
    fun get_IsTransactional(pisTransactional: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_16(ptr, pisTransactional))
    fun get_IsTransactional(pisTransactional: CValuesRef<*>?): Int = memScoped { get_IsTransactional(pisTransactional?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_17(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQQueueInfo3_18(ptr, lPrivLevel))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQQueueInfo3_20(ptr, lJournal))
    fun get_Quota(plQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_21(ptr, plQuota))
    fun get_Quota(plQuota: CValuesRef<*>?): Int = memScoped { get_Quota(plQuota?.getPointer(this)) }
    fun put_Quota(lQuota: Int): Int = checkHresult(abiIMSMQQueueInfo3_22(ptr, lQuota))
    fun get_BasePriority(plBasePriority: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_23(ptr, plBasePriority))
    fun get_BasePriority(plBasePriority: CValuesRef<*>?): Int = memScoped { get_BasePriority(plBasePriority?.getPointer(this)) }
    fun put_BasePriority(lBasePriority: Int): Int = checkHresult(abiIMSMQQueueInfo3_24(ptr, lBasePriority))
    fun get_CreateTime(pvarCreateTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_25(ptr, pvarCreateTime))
    fun get_CreateTime(pvarCreateTime: CValuesRef<*>?): Int = memScoped { get_CreateTime(pvarCreateTime?.getPointer(this)) }
    fun get_ModifyTime(pvarModifyTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_26(ptr, pvarModifyTime))
    fun get_ModifyTime(pvarModifyTime: CValuesRef<*>?): Int = memScoped { get_ModifyTime(pvarModifyTime?.getPointer(this)) }
    fun get_Authenticate(plAuthenticate: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_27(ptr, plAuthenticate))
    fun get_Authenticate(plAuthenticate: CValuesRef<*>?): Int = memScoped { get_Authenticate(plAuthenticate?.getPointer(this)) }
    fun put_Authenticate(lAuthenticate: Int): Int = checkHresult(abiIMSMQQueueInfo3_28(ptr, lAuthenticate))
    fun get_JournalQuota(plJournalQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_29(ptr, plJournalQuota))
    fun get_JournalQuota(plJournalQuota: CValuesRef<*>?): Int = memScoped { get_JournalQuota(plJournalQuota?.getPointer(this)) }
    fun put_JournalQuota(lJournalQuota: Int): Int = checkHresult(abiIMSMQQueueInfo3_30(ptr, lJournalQuota))
    fun get_IsWorldReadable(pisWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_31(ptr, pisWorldReadable))
    fun get_IsWorldReadable(pisWorldReadable: CValuesRef<*>?): Int = memScoped { get_IsWorldReadable(pisWorldReadable?.getPointer(this)) }
    fun Create(IsTransactional: CPointer<*>?, IsWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_32(ptr, IsTransactional, IsWorldReadable))
    fun Create(IsTransactional: CValuesRef<*>?, IsWorldReadable: CValuesRef<*>?): Int = memScoped { Create(IsTransactional?.getPointer(this), IsWorldReadable?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIMSMQQueueInfo3_33(ptr))
    fun Open(Access: Int, ShareMode: Int, ppq: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_34(ptr, Access, ShareMode, ppq))
    fun Open(Access: Int, ShareMode: Int, ppq: CValuesRef<*>?): Int = memScoped { Open(Access, ShareMode, ppq?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIMSMQQueueInfo3_35(ptr))
    fun Update(): Int = checkHresult(abiIMSMQQueueInfo3_36(ptr))
    fun get_PathNameDNS(pbstrPathNameDNS: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_37(ptr, pbstrPathNameDNS))
    fun get_PathNameDNS(pbstrPathNameDNS: CValuesRef<*>?): Int = memScoped { get_PathNameDNS(pbstrPathNameDNS?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_38(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_Security(pvarSecurity: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_39(ptr, pvarSecurity))
    fun get_Security(pvarSecurity: CValuesRef<*>?): Int = memScoped { get_Security(pvarSecurity?.getPointer(this)) }
    fun put_Security(varSecurity: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQQueueInfo3_40(ptr, varSecurity))
    fun get_IsTransactional2(pisTransactional: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_41(ptr, pisTransactional))
    fun get_IsTransactional2(pisTransactional: CValuesRef<*>?): Int = memScoped { get_IsTransactional2(pisTransactional?.getPointer(this)) }
    fun get_IsWorldReadable2(pisWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_42(ptr, pisWorldReadable))
    fun get_IsWorldReadable2(pisWorldReadable: CValuesRef<*>?): Int = memScoped { get_IsWorldReadable2(pisWorldReadable?.getPointer(this)) }
    fun get_MulticastAddress(pbstrMulticastAddress: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_43(ptr, pbstrMulticastAddress))
    fun get_MulticastAddress(pbstrMulticastAddress: CValuesRef<*>?): Int = memScoped { get_MulticastAddress(pbstrMulticastAddress?.getPointer(this)) }
    fun put_MulticastAddress(bstrMulticastAddress: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_44(ptr, bstrMulticastAddress))
    fun put_MulticastAddress(bstrMulticastAddress: CValuesRef<*>?): Int = memScoped { put_MulticastAddress(bstrMulticastAddress?.getPointer(this)) }
    fun get_ADsPath(pbstrADsPath: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo3_45(ptr, pbstrADsPath))
    fun get_ADsPath(pbstrADsPath: CValuesRef<*>?): Int = memScoped { get_ADsPath(pbstrADsPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1du, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueueInfo3Impl : windows.win32.system.com.IDispatchImpl {
    fun get_QueueGuid(pbstrGuidQueue: COpaquePointer?): Int
    fun get_ServiceTypeGuid(pbstrGuidServiceType: COpaquePointer?): Int
    fun put_ServiceTypeGuid(bstrGuidServiceType: COpaquePointer?): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_PathName(pbstrPathName: COpaquePointer?): Int
    fun put_PathName(bstrPathName: COpaquePointer?): Int
    fun get_FormatName(pbstrFormatName: COpaquePointer?): Int
    fun put_FormatName(bstrFormatName: COpaquePointer?): Int
    fun get_IsTransactional(pisTransactional: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_Quota(plQuota: COpaquePointer?): Int
    fun put_Quota(lQuota: Int): Int
    fun get_BasePriority(plBasePriority: COpaquePointer?): Int
    fun put_BasePriority(lBasePriority: Int): Int
    fun get_CreateTime(pvarCreateTime: COpaquePointer?): Int
    fun get_ModifyTime(pvarModifyTime: COpaquePointer?): Int
    fun get_Authenticate(plAuthenticate: COpaquePointer?): Int
    fun put_Authenticate(lAuthenticate: Int): Int
    fun get_JournalQuota(plJournalQuota: COpaquePointer?): Int
    fun put_JournalQuota(lJournalQuota: Int): Int
    fun get_IsWorldReadable(pisWorldReadable: COpaquePointer?): Int
    fun Create(IsTransactional: COpaquePointer?, IsWorldReadable: COpaquePointer?): Int
    fun Delete(): Int
    fun Open(Access: Int, ShareMode: Int, ppq: COpaquePointer?): Int
    fun Refresh(): Int
    fun Update(): Int
    fun get_PathNameDNS(pbstrPathNameDNS: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_Security(pvarSecurity: COpaquePointer?): Int
    fun get_IsTransactional2(pisTransactional: COpaquePointer?): Int
    fun get_IsWorldReadable2(pisWorldReadable: COpaquePointer?): Int
    fun get_MulticastAddress(pbstrMulticastAddress: COpaquePointer?): Int
    fun put_MulticastAddress(bstrMulticastAddress: COpaquePointer?): Int
    fun get_ADsPath(pbstrADsPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1du, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b1du, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_QueueGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_IsTransactional(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_CreateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_ModifyTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_IsWorldReadable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).Update() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_PathNameDNS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_Security(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_IsTransactional2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_IsWorldReadable2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_MulticastAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).put_MulticastAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo3Impl).get_ADsPath(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueueInfo4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo4_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo4_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo4_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo4_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo4_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMSMQQueueInfo4_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMSMQQueueInfo4_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo4_34(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIMSMQQueueInfo4_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo4_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfo4_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_40(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQQueueInfo4_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfo4_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueInfo4(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_QueueGuid(pbstrGuidQueue: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_7(ptr, pbstrGuidQueue))
    fun get_QueueGuid(pbstrGuidQueue: CValuesRef<*>?): Int = memScoped { get_QueueGuid(pbstrGuidQueue?.getPointer(this)) }
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_8(ptr, pbstrGuidServiceType))
    fun get_ServiceTypeGuid(pbstrGuidServiceType: CValuesRef<*>?): Int = memScoped { get_ServiceTypeGuid(pbstrGuidServiceType?.getPointer(this)) }
    fun put_ServiceTypeGuid(bstrGuidServiceType: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_9(ptr, bstrGuidServiceType))
    fun put_ServiceTypeGuid(bstrGuidServiceType: CValuesRef<*>?): Int = memScoped { put_ServiceTypeGuid(bstrGuidServiceType?.getPointer(this)) }
    fun get_Label(pbstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_10(ptr, pbstrLabel))
    fun get_Label(pbstrLabel: CValuesRef<*>?): Int = memScoped { get_Label(pbstrLabel?.getPointer(this)) }
    fun put_Label(bstrLabel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_11(ptr, bstrLabel))
    fun put_Label(bstrLabel: CValuesRef<*>?): Int = memScoped { put_Label(bstrLabel?.getPointer(this)) }
    fun get_PathName(pbstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_12(ptr, pbstrPathName))
    fun get_PathName(pbstrPathName: CValuesRef<*>?): Int = memScoped { get_PathName(pbstrPathName?.getPointer(this)) }
    fun put_PathName(bstrPathName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_13(ptr, bstrPathName))
    fun put_PathName(bstrPathName: CValuesRef<*>?): Int = memScoped { put_PathName(bstrPathName?.getPointer(this)) }
    fun get_FormatName(pbstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_14(ptr, pbstrFormatName))
    fun get_FormatName(pbstrFormatName: CValuesRef<*>?): Int = memScoped { get_FormatName(pbstrFormatName?.getPointer(this)) }
    fun put_FormatName(bstrFormatName: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_15(ptr, bstrFormatName))
    fun put_FormatName(bstrFormatName: CValuesRef<*>?): Int = memScoped { put_FormatName(bstrFormatName?.getPointer(this)) }
    fun get_IsTransactional(pisTransactional: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_16(ptr, pisTransactional))
    fun get_IsTransactional(pisTransactional: CValuesRef<*>?): Int = memScoped { get_IsTransactional(pisTransactional?.getPointer(this)) }
    fun get_PrivLevel(plPrivLevel: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_17(ptr, plPrivLevel))
    fun get_PrivLevel(plPrivLevel: CValuesRef<*>?): Int = memScoped { get_PrivLevel(plPrivLevel?.getPointer(this)) }
    fun put_PrivLevel(lPrivLevel: Int): Int = checkHresult(abiIMSMQQueueInfo4_18(ptr, lPrivLevel))
    fun get_Journal(plJournal: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_19(ptr, plJournal))
    fun get_Journal(plJournal: CValuesRef<*>?): Int = memScoped { get_Journal(plJournal?.getPointer(this)) }
    fun put_Journal(lJournal: Int): Int = checkHresult(abiIMSMQQueueInfo4_20(ptr, lJournal))
    fun get_Quota(plQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_21(ptr, plQuota))
    fun get_Quota(plQuota: CValuesRef<*>?): Int = memScoped { get_Quota(plQuota?.getPointer(this)) }
    fun put_Quota(lQuota: Int): Int = checkHresult(abiIMSMQQueueInfo4_22(ptr, lQuota))
    fun get_BasePriority(plBasePriority: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_23(ptr, plBasePriority))
    fun get_BasePriority(plBasePriority: CValuesRef<*>?): Int = memScoped { get_BasePriority(plBasePriority?.getPointer(this)) }
    fun put_BasePriority(lBasePriority: Int): Int = checkHresult(abiIMSMQQueueInfo4_24(ptr, lBasePriority))
    fun get_CreateTime(pvarCreateTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_25(ptr, pvarCreateTime))
    fun get_CreateTime(pvarCreateTime: CValuesRef<*>?): Int = memScoped { get_CreateTime(pvarCreateTime?.getPointer(this)) }
    fun get_ModifyTime(pvarModifyTime: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_26(ptr, pvarModifyTime))
    fun get_ModifyTime(pvarModifyTime: CValuesRef<*>?): Int = memScoped { get_ModifyTime(pvarModifyTime?.getPointer(this)) }
    fun get_Authenticate(plAuthenticate: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_27(ptr, plAuthenticate))
    fun get_Authenticate(plAuthenticate: CValuesRef<*>?): Int = memScoped { get_Authenticate(plAuthenticate?.getPointer(this)) }
    fun put_Authenticate(lAuthenticate: Int): Int = checkHresult(abiIMSMQQueueInfo4_28(ptr, lAuthenticate))
    fun get_JournalQuota(plJournalQuota: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_29(ptr, plJournalQuota))
    fun get_JournalQuota(plJournalQuota: CValuesRef<*>?): Int = memScoped { get_JournalQuota(plJournalQuota?.getPointer(this)) }
    fun put_JournalQuota(lJournalQuota: Int): Int = checkHresult(abiIMSMQQueueInfo4_30(ptr, lJournalQuota))
    fun get_IsWorldReadable(pisWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_31(ptr, pisWorldReadable))
    fun get_IsWorldReadable(pisWorldReadable: CValuesRef<*>?): Int = memScoped { get_IsWorldReadable(pisWorldReadable?.getPointer(this)) }
    fun Create(IsTransactional: CPointer<*>?, IsWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_32(ptr, IsTransactional, IsWorldReadable))
    fun Create(IsTransactional: CValuesRef<*>?, IsWorldReadable: CValuesRef<*>?): Int = memScoped { Create(IsTransactional?.getPointer(this), IsWorldReadable?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIMSMQQueueInfo4_33(ptr))
    fun Open(Access: Int, ShareMode: Int, ppq: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_34(ptr, Access, ShareMode, ppq))
    fun Open(Access: Int, ShareMode: Int, ppq: CValuesRef<*>?): Int = memScoped { Open(Access, ShareMode, ppq?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIMSMQQueueInfo4_35(ptr))
    fun Update(): Int = checkHresult(abiIMSMQQueueInfo4_36(ptr))
    fun get_PathNameDNS(pbstrPathNameDNS: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_37(ptr, pbstrPathNameDNS))
    fun get_PathNameDNS(pbstrPathNameDNS: CValuesRef<*>?): Int = memScoped { get_PathNameDNS(pbstrPathNameDNS?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_38(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }
    fun get_Security(pvarSecurity: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_39(ptr, pvarSecurity))
    fun get_Security(pvarSecurity: CValuesRef<*>?): Int = memScoped { get_Security(pvarSecurity?.getPointer(this)) }
    fun put_Security(varSecurity: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQQueueInfo4_40(ptr, varSecurity))
    fun get_IsTransactional2(pisTransactional: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_41(ptr, pisTransactional))
    fun get_IsTransactional2(pisTransactional: CValuesRef<*>?): Int = memScoped { get_IsTransactional2(pisTransactional?.getPointer(this)) }
    fun get_IsWorldReadable2(pisWorldReadable: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_42(ptr, pisWorldReadable))
    fun get_IsWorldReadable2(pisWorldReadable: CValuesRef<*>?): Int = memScoped { get_IsWorldReadable2(pisWorldReadable?.getPointer(this)) }
    fun get_MulticastAddress(pbstrMulticastAddress: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_43(ptr, pbstrMulticastAddress))
    fun get_MulticastAddress(pbstrMulticastAddress: CValuesRef<*>?): Int = memScoped { get_MulticastAddress(pbstrMulticastAddress?.getPointer(this)) }
    fun put_MulticastAddress(bstrMulticastAddress: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_44(ptr, bstrMulticastAddress))
    fun put_MulticastAddress(bstrMulticastAddress: CValuesRef<*>?): Int = memScoped { put_MulticastAddress(bstrMulticastAddress?.getPointer(this)) }
    fun get_ADsPath(pbstrADsPath: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfo4_45(ptr, pbstrADsPath))
    fun get_ADsPath(pbstrADsPath: CValuesRef<*>?): Int = memScoped { get_ADsPath(pbstrADsPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b21u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueueInfo4Impl : windows.win32.system.com.IDispatchImpl {
    fun get_QueueGuid(pbstrGuidQueue: COpaquePointer?): Int
    fun get_ServiceTypeGuid(pbstrGuidServiceType: COpaquePointer?): Int
    fun put_ServiceTypeGuid(bstrGuidServiceType: COpaquePointer?): Int
    fun get_Label(pbstrLabel: COpaquePointer?): Int
    fun put_Label(bstrLabel: COpaquePointer?): Int
    fun get_PathName(pbstrPathName: COpaquePointer?): Int
    fun put_PathName(bstrPathName: COpaquePointer?): Int
    fun get_FormatName(pbstrFormatName: COpaquePointer?): Int
    fun put_FormatName(bstrFormatName: COpaquePointer?): Int
    fun get_IsTransactional(pisTransactional: COpaquePointer?): Int
    fun get_PrivLevel(plPrivLevel: COpaquePointer?): Int
    fun put_PrivLevel(lPrivLevel: Int): Int
    fun get_Journal(plJournal: COpaquePointer?): Int
    fun put_Journal(lJournal: Int): Int
    fun get_Quota(plQuota: COpaquePointer?): Int
    fun put_Quota(lQuota: Int): Int
    fun get_BasePriority(plBasePriority: COpaquePointer?): Int
    fun put_BasePriority(lBasePriority: Int): Int
    fun get_CreateTime(pvarCreateTime: COpaquePointer?): Int
    fun get_ModifyTime(pvarModifyTime: COpaquePointer?): Int
    fun get_Authenticate(plAuthenticate: COpaquePointer?): Int
    fun put_Authenticate(lAuthenticate: Int): Int
    fun get_JournalQuota(plJournalQuota: COpaquePointer?): Int
    fun put_JournalQuota(lJournalQuota: Int): Int
    fun get_IsWorldReadable(pisWorldReadable: COpaquePointer?): Int
    fun Create(IsTransactional: COpaquePointer?, IsWorldReadable: COpaquePointer?): Int
    fun Delete(): Int
    fun Open(Access: Int, ShareMode: Int, ppq: COpaquePointer?): Int
    fun Refresh(): Int
    fun Update(): Int
    fun get_PathNameDNS(pbstrPathNameDNS: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int
    fun get_Security(pvarSecurity: COpaquePointer?): Int
    fun get_IsTransactional2(pisTransactional: COpaquePointer?): Int
    fun get_IsWorldReadable2(pisWorldReadable: COpaquePointer?): Int
    fun get_MulticastAddress(pbstrMulticastAddress: COpaquePointer?): Int
    fun put_MulticastAddress(bstrMulticastAddress: COpaquePointer?): Int
    fun get_ADsPath(pbstrADsPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b21u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b21u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_QueueGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_ServiceTypeGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_Label(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_PathName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_IsTransactional(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_PrivLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_Journal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_Quota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_BasePriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_CreateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_ModifyTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_Authenticate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_JournalQuota(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_IsWorldReadable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).Update() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_PathNameDNS(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_Security(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_IsTransactional2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_IsWorldReadable2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_MulticastAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).put_MulticastAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfo4Impl).get_ADsPath(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueueInfos_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfos_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueInfos(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Reset(): Int = checkHresult(abiIMSMQQueueInfos_7(ptr))
    fun Next(ppqinfoNext: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos_8(ptr, ppqinfoNext))
    fun Next(ppqinfoNext: CValuesRef<*>?): Int = memScoped { Next(ppqinfoNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e07du, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQQueueInfosImpl : windows.win32.system.com.IDispatchImpl {
    fun Reset(): Int
    fun Next(ppqinfoNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e07du, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e07du, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfosImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfosImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfosImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfosImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfosImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfosImpl).Next(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueueInfos2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfos2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfos2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueInfos2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Reset(): Int = checkHresult(abiIMSMQQueueInfos2_7(ptr))
    fun Next(ppqinfoNext: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos2_8(ptr, ppqinfoNext))
    fun Next(ppqinfoNext: CValuesRef<*>?): Int = memScoped { Next(ppqinfoNext?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos2_9(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b0fu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueueInfos2Impl : windows.win32.system.com.IDispatchImpl {
    fun Reset(): Int
    fun Next(ppqinfoNext: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b0fu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b0fu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).Next(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueueInfos3_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfos3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfos3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueInfos3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Reset(): Int = checkHresult(abiIMSMQQueueInfos3_7(ptr))
    fun Next(ppqinfoNext: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos3_8(ptr, ppqinfoNext))
    fun Next(ppqinfoNext: CValuesRef<*>?): Int = memScoped { Next(ppqinfoNext?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos3_9(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1eu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueueInfos3Impl : windows.win32.system.com.IDispatchImpl {
    fun Reset(): Int
    fun Next(ppqinfoNext: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b1eu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b1eu, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).Next(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos3Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueueInfos4_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMSMQQueueInfos4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueInfos4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueInfos4(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Reset(): Int = checkHresult(abiIMSMQQueueInfos4_7(ptr))
    fun Next(ppqinfoNext: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos4_8(ptr, ppqinfoNext))
    fun Next(ppqinfoNext: CValuesRef<*>?): Int = memScoped { Next(ppqinfoNext?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQQueueInfos4_9(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b22u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQQueueInfos4Impl : windows.win32.system.com.IDispatchImpl {
    fun Reset(): Int
    fun Next(ppqinfoNext: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b22u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b22u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).Next(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueInfos4Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQQueueManagement_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueManagement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQQueueManagement_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQQueueManagement(ptr: COpaquePointer) : IMSMQManagement(ptr) {
    fun get_JournalMessageCount(plJournalMessageCount: CPointer<*>?): Int = checkHresult(abiIMSMQQueueManagement_16(ptr, plJournalMessageCount))
    fun get_JournalMessageCount(plJournalMessageCount: CValuesRef<*>?): Int = memScoped { get_JournalMessageCount(plJournalMessageCount?.getPointer(this)) }
    fun get_BytesInJournal(pvBytesInJournal: CPointer<*>?): Int = checkHresult(abiIMSMQQueueManagement_17(ptr, pvBytesInJournal))
    fun get_BytesInJournal(pvBytesInJournal: CValuesRef<*>?): Int = memScoped { get_BytesInJournal(pvBytesInJournal?.getPointer(this)) }
    fun EodGetReceiveInfo(pvCollection: CPointer<*>?): Int = checkHresult(abiIMSMQQueueManagement_18(ptr, pvCollection))
    fun EodGetReceiveInfo(pvCollection: CValuesRef<*>?): Int = memScoped { EodGetReceiveInfo(pvCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fbe7759u, 0x5760u, 0x444du, 0xb8a55e7ab9a84cceuL)
    }
}

interface IMSMQQueueManagementImpl : IMSMQManagementImpl {
    fun get_JournalMessageCount(plJournalMessageCount: COpaquePointer?): Int
    fun get_BytesInJournal(pvBytesInJournal: COpaquePointer?): Int
    fun EodGetReceiveInfo(pvCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fbe7759u, 0x5760u, 0x444du, 0xb8a55e7ab9a84cceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fbe7759u, 0x5760u, 0x444du, 0xb8a55e7ab9a84cceuL), guidOf(0xbe5f0241u, 0xe489u, 0x4957u, 0x8cc4a452fcf3e23euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).Init(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_FormatName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_Machine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_MessageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_ForeignStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_QueueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_IsLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_TransactionalStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_BytesInQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_JournalMessageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).get_BytesInJournal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQQueueManagementImpl).EodGetReceiveInfo(a0) } },
            ))
        }
    }
}

private fun abiIMSMQTransaction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQTransaction_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMSMQTransaction_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMSMQTransaction(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Transaction(plTransaction: CPointer<*>?): Int = checkHresult(abiIMSMQTransaction_7(ptr, plTransaction))
    fun get_Transaction(plTransaction: CValuesRef<*>?): Int = memScoped { get_Transaction(plTransaction?.getPointer(this)) }
    fun Commit(fRetaining: CPointer<*>?, grfTC: CPointer<*>?, grfRM: CPointer<*>?): Int = checkHresult(abiIMSMQTransaction_8(ptr, fRetaining, grfTC, grfRM))
    fun Commit(fRetaining: CValuesRef<*>?, grfTC: CValuesRef<*>?, grfRM: CValuesRef<*>?): Int = memScoped { Commit(fRetaining?.getPointer(this), grfTC?.getPointer(this), grfRM?.getPointer(this)) }
    fun Abort(fRetaining: CPointer<*>?, fAsync: CPointer<*>?): Int = checkHresult(abiIMSMQTransaction_9(ptr, fRetaining, fAsync))
    fun Abort(fRetaining: CValuesRef<*>?, fAsync: CValuesRef<*>?): Int = memScoped { Abort(fRetaining?.getPointer(this), fAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e07fu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQTransactionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Transaction(plTransaction: COpaquePointer?): Int
    fun Commit(fRetaining: COpaquePointer?, grfTC: COpaquePointer?, grfRM: COpaquePointer?): Int
    fun Abort(fRetaining: COpaquePointer?, fAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e07fu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e07fu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).get_Transaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).Commit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionImpl).Abort(a0, a1) } },
            ))
        }
    }
}

private fun abiIMSMQTransaction2_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMSMQTransaction2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQTransaction2(ptr: COpaquePointer) : IMSMQTransaction(ptr) {
    fun InitNew(varTransaction: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMSMQTransaction2_10(ptr, varTransaction))
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQTransaction2_11(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ce0c5b0u, 0x6e67u, 0x11d2u, 0xb0e600e02c074f6buL)
    }
}

interface IMSMQTransaction2Impl : IMSMQTransactionImpl {
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ce0c5b0u, 0x6e67u, 0x11d2u, 0xb0e600e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ce0c5b0u, 0x6e67u, 0x11d2u, 0xb0e600e02c074f6buL), guidOf(0xd7d6e07fu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).get_Transaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).Commit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).Abort(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQTransaction3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQTransaction3(ptr: COpaquePointer) : IMSMQTransaction2(ptr) {
    fun get_ITransaction(pvarITransaction: CPointer<*>?): Int = checkHresult(abiIMSMQTransaction3_12(ptr, pvarITransaction))
    fun get_ITransaction(pvarITransaction: CValuesRef<*>?): Int = memScoped { get_ITransaction(pvarITransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b13u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQTransaction3Impl : IMSMQTransaction2Impl {
    fun get_ITransaction(pvarITransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b13u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b13u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x2ce0c5b0u, 0x6e67u, 0x11d2u, 0xb0e600e02c074f6buL), guidOf(0xd7d6e07fu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).get_Transaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).Commit(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).Abort(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransaction3Impl).get_ITransaction(a0) } },
            ))
        }
    }
}

private fun abiIMSMQTransactionDispenser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQTransactionDispenser(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun BeginTransaction(ptransaction: CPointer<*>?): Int = checkHresult(abiIMSMQTransactionDispenser_7(ptr, ptransaction))
    fun BeginTransaction(ptransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(ptransaction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e083u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface IMSMQTransactionDispenserImpl : windows.win32.system.com.IDispatchImpl {
    fun BeginTransaction(ptransaction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e083u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e083u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenserImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenserImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenserImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenserImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenserImpl).BeginTransaction(a0) } },
            ))
        }
    }
}

private fun abiIMSMQTransactionDispenser2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQTransactionDispenser2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQTransactionDispenser2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun BeginTransaction(ptransaction: CPointer<*>?): Int = checkHresult(abiIMSMQTransactionDispenser2_7(ptr, ptransaction))
    fun BeginTransaction(ptransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(ptransaction?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQTransactionDispenser2_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b11u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQTransactionDispenser2Impl : windows.win32.system.com.IDispatchImpl {
    fun BeginTransaction(ptransaction: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b11u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b11u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser2Impl).BeginTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser2Impl).get_Properties(a0) } },
            ))
        }
    }
}

private fun abiIMSMQTransactionDispenser3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMSMQTransactionDispenser3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMSMQTransactionDispenser3(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun BeginTransaction(ptransaction: CPointer<*>?): Int = checkHresult(abiIMSMQTransactionDispenser3_7(ptr, ptransaction))
    fun BeginTransaction(ptransaction: CValuesRef<*>?): Int = memScoped { BeginTransaction(ptransaction?.getPointer(this)) }
    fun get_Properties(ppcolProperties: CPointer<*>?): Int = checkHresult(abiIMSMQTransactionDispenser3_8(ptr, ppcolProperties))
    fun get_Properties(ppcolProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppcolProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b15u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)
    }
}

interface IMSMQTransactionDispenser3Impl : windows.win32.system.com.IDispatchImpl {
    fun BeginTransaction(ptransaction: COpaquePointer?): Int
    fun get_Properties(ppcolProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeba96b15u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeba96b15u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser3Impl).BeginTransaction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMSMQTransactionDispenser3Impl).get_Properties(a0) } },
            ))
        }
    }
}

typealias MQACCESS = Int

const val MQ_RECEIVE_ACCESS: Int = 1

const val MQ_SEND_ACCESS: Int = 2

const val MQ_PEEK_ACCESS: Int = 32

const val MQ_ADMIN_ACCESS: Int = 128

typealias MQAUTHENTICATE = Int

const val MQ_AUTHENTICATE_NONE: Int = 0

const val MQ_AUTHENTICATE: Int = 1

typealias MQCALG = Int

const val MQMSG_CALG_MD2: Int = 32769

const val MQMSG_CALG_MD4: Int = 32770

const val MQMSG_CALG_MD5: Int = 32771

const val MQMSG_CALG_SHA: Int = 32772

const val MQMSG_CALG_SHA1: Int = 32772

const val MQMSG_CALG_MAC: Int = 32773

const val MQMSG_CALG_RSA_SIGN: Int = 9216

const val MQMSG_CALG_DSS_SIGN: Int = 8704

const val MQMSG_CALG_RSA_KEYX: Int = 41984

const val MQMSG_CALG_DES: Int = 26113

const val MQMSG_CALG_RC2: Int = 26114

const val MQMSG_CALG_RC4: Int = 26625

const val MQMSG_CALG_SEAL: Int = 26626

typealias MQCERT_REGISTER = Int

const val MQCERT_REGISTER_ALWAYS: Int = 1

const val MQCERT_REGISTER_IF_NOT_EXIST: Int = 2

class MQCOLUMNSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aCol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias MQConnectionState = Int

const val MQCONN_NOFAILURE: Int = 0

const val MQCONN_ESTABLISH_PACKET_RECEIVED: Int = 1

const val MQCONN_READY: Int = 2

const val MQCONN_UNKNOWN_FAILURE: Int = -2147483648

const val MQCONN_PING_FAILURE: Int = -2147483647

const val MQCONN_CREATE_SOCKET_FAILURE: Int = -2147483646

const val MQCONN_BIND_SOCKET_FAILURE: Int = -2147483645

const val MQCONN_CONNECT_SOCKET_FAILURE: Int = -2147483644

const val MQCONN_TCP_NOT_ENABLED: Int = -2147483643

const val MQCONN_SEND_FAILURE: Int = -2147483642

const val MQCONN_NOT_READY: Int = -2147483641

const val MQCONN_NAME_RESOLUTION_FAILURE: Int = -2147483640

const val MQCONN_INVALID_SERVER_CERT: Int = -2147483639

const val MQCONN_LIMIT_REACHED: Int = -2147483638

const val MQCONN_REFUSED_BY_OTHER_SIDE: Int = -2147483637

const val MQCONN_ROUTING_FAILURE: Int = -2147483636

const val MQCONN_OUT_OF_MEMORY: Int = -2147483635

typealias MQDEFAULT = Int

const val DEFAULT_M_PRIORITY: Int = 3

const val DEFAULT_M_DELIVERY: Int = 0

const val DEFAULT_M_ACKNOWLEDGE: Int = 0

const val DEFAULT_M_JOURNAL: Int = 0

const val DEFAULT_M_APPSPECIFIC: Int = 0

const val DEFAULT_M_PRIV_LEVEL: Int = 0

const val DEFAULT_M_AUTH_LEVEL: Int = 0

const val DEFAULT_M_SENDERID_TYPE: Int = 1

const val DEFAULT_Q_JOURNAL: Int = 0

const val DEFAULT_Q_BASEPRIORITY: Int = 0

const val DEFAULT_Q_QUOTA: Int = -1

const val DEFAULT_Q_JOURNAL_QUOTA: Int = -1

const val DEFAULT_Q_TRANSACTION: Int = 0

const val DEFAULT_Q_AUTHENTICATE: Int = 0

const val DEFAULT_Q_PRIV_LEVEL: Int = 1

const val DEFAULT_M_LOOKUPID: Int = 0

typealias MQERROR = Int

const val MQ_ERROR: Int = -1072824319

const val MQ_ERROR_PROPERTY: Int = -1072824318

const val MQ_ERROR_QUEUE_NOT_FOUND: Int = -1072824317

const val MQ_ERROR_QUEUE_NOT_ACTIVE: Int = -1072824316

const val MQ_ERROR_QUEUE_EXISTS: Int = -1072824315

const val MQ_ERROR_INVALID_PARAMETER: Int = -1072824314

const val MQ_ERROR_INVALID_HANDLE: Int = -1072824313

const val MQ_ERROR_OPERATION_CANCELLED: Int = -1072824312

const val MQ_ERROR_SHARING_VIOLATION: Int = -1072824311

const val MQ_ERROR_SERVICE_NOT_AVAILABLE: Int = -1072824309

const val MQ_ERROR_MACHINE_NOT_FOUND: Int = -1072824307

const val MQ_ERROR_ILLEGAL_SORT: Int = -1072824304

const val MQ_ERROR_ILLEGAL_USER: Int = -1072824303

const val MQ_ERROR_NO_DS: Int = -1072824301

const val MQ_ERROR_ILLEGAL_QUEUE_PATHNAME: Int = -1072824300

const val MQ_ERROR_ILLEGAL_PROPERTY_VALUE: Int = -1072824296

const val MQ_ERROR_ILLEGAL_PROPERTY_VT: Int = -1072824295

const val MQ_ERROR_BUFFER_OVERFLOW: Int = -1072824294

const val MQ_ERROR_IO_TIMEOUT: Int = -1072824293

const val MQ_ERROR_ILLEGAL_CURSOR_ACTION: Int = -1072824292

const val MQ_ERROR_MESSAGE_ALREADY_RECEIVED: Int = -1072824291

const val MQ_ERROR_ILLEGAL_FORMATNAME: Int = -1072824290

const val MQ_ERROR_FORMATNAME_BUFFER_TOO_SMALL: Int = -1072824289

const val MQ_ERROR_UNSUPPORTED_FORMATNAME_OPERATION: Int = -1072824288

const val MQ_ERROR_ILLEGAL_SECURITY_DESCRIPTOR: Int = -1072824287

const val MQ_ERROR_SENDERID_BUFFER_TOO_SMALL: Int = -1072824286

const val MQ_ERROR_SECURITY_DESCRIPTOR_TOO_SMALL: Int = -1072824285

const val MQ_ERROR_CANNOT_IMPERSONATE_CLIENT: Int = -1072824284

const val MQ_ERROR_ACCESS_DENIED: Int = -1072824283

const val MQ_ERROR_PRIVILEGE_NOT_HELD: Int = -1072824282

const val MQ_ERROR_INSUFFICIENT_RESOURCES: Int = -1072824281

const val MQ_ERROR_USER_BUFFER_TOO_SMALL: Int = -1072824280

const val MQ_ERROR_MESSAGE_STORAGE_FAILED: Int = -1072824278

const val MQ_ERROR_SENDER_CERT_BUFFER_TOO_SMALL: Int = -1072824277

const val MQ_ERROR_INVALID_CERTIFICATE: Int = -1072824276

const val MQ_ERROR_CORRUPTED_INTERNAL_CERTIFICATE: Int = -1072824275

const val MQ_ERROR_INTERNAL_USER_CERT_EXIST: Int = -1072824274

const val MQ_ERROR_NO_INTERNAL_USER_CERT: Int = -1072824273

const val MQ_ERROR_CORRUPTED_SECURITY_DATA: Int = -1072824272

const val MQ_ERROR_CORRUPTED_PERSONAL_CERT_STORE: Int = -1072824271

const val MQ_ERROR_COMPUTER_DOES_NOT_SUPPORT_ENCRYPTION: Int = -1072824269

const val MQ_ERROR_BAD_SECURITY_CONTEXT: Int = -1072824267

const val MQ_ERROR_COULD_NOT_GET_USER_SID: Int = -1072824266

const val MQ_ERROR_COULD_NOT_GET_ACCOUNT_INFO: Int = -1072824265

const val MQ_ERROR_ILLEGAL_MQCOLUMNS: Int = -1072824264

const val MQ_ERROR_ILLEGAL_PROPID: Int = -1072824263

const val MQ_ERROR_ILLEGAL_RELATION: Int = -1072824262

const val MQ_ERROR_ILLEGAL_PROPERTY_SIZE: Int = -1072824261

const val MQ_ERROR_ILLEGAL_RESTRICTION_PROPID: Int = -1072824260

const val MQ_ERROR_ILLEGAL_MQQUEUEPROPS: Int = -1072824259

const val MQ_ERROR_PROPERTY_NOTALLOWED: Int = -1072824258

const val MQ_ERROR_INSUFFICIENT_PROPERTIES: Int = -1072824257

const val MQ_ERROR_MACHINE_EXISTS: Int = -1072824256

const val MQ_ERROR_ILLEGAL_MQQMPROPS: Int = -1072824255

const val MQ_ERROR_DS_IS_FULL: Int = -1072824254

const val MQ_ERROR_DS_ERROR: Int = -1072824253

const val MQ_ERROR_INVALID_OWNER: Int = -1072824252

const val MQ_ERROR_UNSUPPORTED_ACCESS_MODE: Int = -1072824251

const val MQ_ERROR_RESULT_BUFFER_TOO_SMALL: Int = -1072824250

const val MQ_ERROR_DELETE_CN_IN_USE: Int = -1072824248

const val MQ_ERROR_NO_RESPONSE_FROM_OBJECT_SERVER: Int = -1072824247

const val MQ_ERROR_OBJECT_SERVER_NOT_AVAILABLE: Int = -1072824246

const val MQ_ERROR_QUEUE_NOT_AVAILABLE: Int = -1072824245

const val MQ_ERROR_DTC_CONNECT: Int = -1072824244

const val MQ_ERROR_TRANSACTION_IMPORT: Int = -1072824242

const val MQ_ERROR_TRANSACTION_USAGE: Int = -1072824240

const val MQ_ERROR_TRANSACTION_SEQUENCE: Int = -1072824239

const val MQ_ERROR_MISSING_CONNECTOR_TYPE: Int = -1072824235

const val MQ_ERROR_STALE_HANDLE: Int = -1072824234

const val MQ_ERROR_TRANSACTION_ENLIST: Int = -1072824232

const val MQ_ERROR_QUEUE_DELETED: Int = -1072824230

const val MQ_ERROR_ILLEGAL_CONTEXT: Int = -1072824229

const val MQ_ERROR_ILLEGAL_SORT_PROPID: Int = -1072824228

const val MQ_ERROR_LABEL_TOO_LONG: Int = -1072824227

const val MQ_ERROR_LABEL_BUFFER_TOO_SMALL: Int = -1072824226

const val MQ_ERROR_MQIS_SERVER_EMPTY: Int = -1072824225

const val MQ_ERROR_MQIS_READONLY_MODE: Int = -1072824224

const val MQ_ERROR_SYMM_KEY_BUFFER_TOO_SMALL: Int = -1072824223

const val MQ_ERROR_SIGNATURE_BUFFER_TOO_SMALL: Int = -1072824222

const val MQ_ERROR_PROV_NAME_BUFFER_TOO_SMALL: Int = -1072824221

const val MQ_ERROR_ILLEGAL_OPERATION: Int = -1072824220

const val MQ_ERROR_WRITE_NOT_ALLOWED: Int = -1072824219

const val MQ_ERROR_WKS_CANT_SERVE_CLIENT: Int = -1072824218

const val MQ_ERROR_DEPEND_WKS_LICENSE_OVERFLOW: Int = -1072824217

const val MQ_CORRUPTED_QUEUE_WAS_DELETED: Int = -1072824216

const val MQ_ERROR_REMOTE_MACHINE_NOT_AVAILABLE: Int = -1072824215

const val MQ_ERROR_UNSUPPORTED_OPERATION: Int = -1072824214

const val MQ_ERROR_ENCRYPTION_PROVIDER_NOT_SUPPORTED: Int = -1072824213

const val MQ_ERROR_CANNOT_SET_CRYPTO_SEC_DESCR: Int = -1072824212

const val MQ_ERROR_CERTIFICATE_NOT_PROVIDED: Int = -1072824211

const val MQ_ERROR_Q_DNS_PROPERTY_NOT_SUPPORTED: Int = -1072824210

const val MQ_ERROR_CANT_CREATE_CERT_STORE: Int = -1072824209

const val MQ_ERROR_CANNOT_CREATE_CERT_STORE: Int = -1072824209

const val MQ_ERROR_CANT_OPEN_CERT_STORE: Int = -1072824208

const val MQ_ERROR_CANNOT_OPEN_CERT_STORE: Int = -1072824208

const val MQ_ERROR_ILLEGAL_ENTERPRISE_OPERATION: Int = -1072824207

const val MQ_ERROR_CANNOT_GRANT_ADD_GUID: Int = -1072824206

const val MQ_ERROR_CANNOT_LOAD_MSMQOCM: Int = -1072824205

const val MQ_ERROR_NO_ENTRY_POINT_MSMQOCM: Int = -1072824204

const val MQ_ERROR_NO_MSMQ_SERVERS_ON_DC: Int = -1072824203

const val MQ_ERROR_CANNOT_JOIN_DOMAIN: Int = -1072824202

const val MQ_ERROR_CANNOT_CREATE_ON_GC: Int = -1072824201

const val MQ_ERROR_GUID_NOT_MATCHING: Int = -1072824200

const val MQ_ERROR_PUBLIC_KEY_NOT_FOUND: Int = -1072824199

const val MQ_ERROR_PUBLIC_KEY_DOES_NOT_EXIST: Int = -1072824198

const val MQ_ERROR_ILLEGAL_MQPRIVATEPROPS: Int = -1072824197

const val MQ_ERROR_NO_GC_IN_DOMAIN: Int = -1072824196

const val MQ_ERROR_NO_MSMQ_SERVERS_ON_GC: Int = -1072824195

const val MQ_ERROR_CANNOT_GET_DN: Int = -1072824194

const val MQ_ERROR_CANNOT_HASH_DATA_EX: Int = -1072824193

const val MQ_ERROR_CANNOT_SIGN_DATA_EX: Int = -1072824192

const val MQ_ERROR_CANNOT_CREATE_HASH_EX: Int = -1072824191

const val MQ_ERROR_FAIL_VERIFY_SIGNATURE_EX: Int = -1072824190

const val MQ_ERROR_CANNOT_DELETE_PSC_OBJECTS: Int = -1072824189

const val MQ_ERROR_NO_MQUSER_OU: Int = -1072824188

const val MQ_ERROR_CANNOT_LOAD_MQAD: Int = -1072824187

const val MQ_ERROR_CANNOT_LOAD_MQDSSRV: Int = -1072824186

const val MQ_ERROR_PROPERTIES_CONFLICT: Int = -1072824185

const val MQ_ERROR_MESSAGE_NOT_FOUND: Int = -1072824184

const val MQ_ERROR_CANT_RESOLVE_SITES: Int = -1072824183

const val MQ_ERROR_NOT_SUPPORTED_BY_DEPENDENT_CLIENTS: Int = -1072824182

const val MQ_ERROR_OPERATION_NOT_SUPPORTED_BY_REMOTE_COMPUTER: Int = -1072824181

const val MQ_ERROR_NOT_A_CORRECT_OBJECT_CLASS: Int = -1072824180

const val MQ_ERROR_MULTI_SORT_KEYS: Int = -1072824179

const val MQ_ERROR_GC_NEEDED: Int = -1072824178

const val MQ_ERROR_DS_BIND_ROOT_FOREST: Int = -1072824177

const val MQ_ERROR_DS_LOCAL_USER: Int = -1072824176

const val MQ_ERROR_Q_ADS_PROPERTY_NOT_SUPPORTED: Int = -1072824175

const val MQ_ERROR_BAD_XML_FORMAT: Int = -1072824174

const val MQ_ERROR_UNSUPPORTED_CLASS: Int = -1072824173

const val MQ_ERROR_UNINITIALIZED_OBJECT: Int = -1072824172

const val MQ_ERROR_CANNOT_CREATE_PSC_OBJECTS: Int = -1072824171

const val MQ_ERROR_CANNOT_UPDATE_PSC_OBJECTS: Int = -1072824170

typealias MQJOURNAL = Int

const val MQ_JOURNAL_NONE: Int = 0

const val MQ_JOURNAL: Int = 1

typealias MQMAX = Int

const val MQ_MAX_Q_NAME_LEN: Int = 124

const val MQ_MAX_Q_LABEL_LEN: Int = 124

class MQMGMTPROPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cProp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aPropID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var aPropVar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var aStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias MQMSGACKNOWLEDGEMENT = Int

const val MQMSG_ACKNOWLEDGMENT_NONE: Int = 0

const val MQMSG_ACKNOWLEDGMENT_POS_ARRIVAL: Int = 1

const val MQMSG_ACKNOWLEDGMENT_POS_RECEIVE: Int = 2

const val MQMSG_ACKNOWLEDGMENT_NEG_ARRIVAL: Int = 4

const val MQMSG_ACKNOWLEDGMENT_NEG_RECEIVE: Int = 8

const val MQMSG_ACKNOWLEDGMENT_NACK_REACH_QUEUE: Int = 4

const val MQMSG_ACKNOWLEDGMENT_FULL_REACH_QUEUE: Int = 5

const val MQMSG_ACKNOWLEDGMENT_NACK_RECEIVE: Int = 12

const val MQMSG_ACKNOWLEDGMENT_FULL_RECEIVE: Int = 14

typealias MQMSGAUTHENTICATION = Int

const val MQMSG_AUTHENTICATION_NOT_REQUESTED: Int = 0

const val MQMSG_AUTHENTICATION_REQUESTED: Int = 1

const val MQMSG_AUTHENTICATED_SIG10: Int = 1

const val MQMSG_AUTHENTICATION_REQUESTED_EX: Int = 3

const val MQMSG_AUTHENTICATED_SIG20: Int = 3

const val MQMSG_AUTHENTICATED_SIG30: Int = 5

const val MQMSG_AUTHENTICATED_SIGXML: Int = 9

typealias MQMSGAUTHLEVEL = Int

const val MQMSG_AUTH_LEVEL_NONE: Int = 0

const val MQMSG_AUTH_LEVEL_ALWAYS: Int = 1

const val MQMSG_AUTH_LEVEL_MSMQ10: Int = 2

const val MQMSG_AUTH_LEVEL_SIG10: Int = 2

const val MQMSG_AUTH_LEVEL_MSMQ20: Int = 4

const val MQMSG_AUTH_LEVEL_SIG20: Int = 4

const val MQMSG_AUTH_LEVEL_SIG30: Int = 8

typealias MQMSGCLASS = Int

const val MQMSG_CLASS_NORMAL: Int = 0

const val MQMSG_CLASS_REPORT: Int = 1

const val MQMSG_CLASS_ACK_REACH_QUEUE: Int = 2

const val MQMSG_CLASS_ACK_RECEIVE: Int = 16384

const val MQMSG_CLASS_NACK_BAD_DST_Q: Int = 32768

const val MQMSG_CLASS_NACK_PURGED: Int = 32769

const val MQMSG_CLASS_NACK_REACH_QUEUE_TIMEOUT: Int = 32770

const val MQMSG_CLASS_NACK_Q_EXCEED_QUOTA: Int = 32771

const val MQMSG_CLASS_NACK_ACCESS_DENIED: Int = 32772

const val MQMSG_CLASS_NACK_HOP_COUNT_EXCEEDED: Int = 32773

const val MQMSG_CLASS_NACK_BAD_SIGNATURE: Int = 32774

const val MQMSG_CLASS_NACK_BAD_ENCRYPTION: Int = 32775

const val MQMSG_CLASS_NACK_COULD_NOT_ENCRYPT: Int = 32776

const val MQMSG_CLASS_NACK_NOT_TRANSACTIONAL_Q: Int = 32777

const val MQMSG_CLASS_NACK_NOT_TRANSACTIONAL_MSG: Int = 32778

const val MQMSG_CLASS_NACK_UNSUPPORTED_CRYPTO_PROVIDER: Int = 32779

const val MQMSG_CLASS_NACK_SOURCE_COMPUTER_GUID_CHANGED: Int = 32780

const val MQMSG_CLASS_NACK_Q_DELETED: Int = 49152

const val MQMSG_CLASS_NACK_Q_PURGED: Int = 49153

const val MQMSG_CLASS_NACK_RECEIVE_TIMEOUT: Int = 49154

const val MQMSG_CLASS_NACK_RECEIVE_TIMEOUT_AT_SENDER: Int = 49155

typealias MQMSGCURSOR = Int

const val MQMSG_FIRST: Int = 0

const val MQMSG_CURRENT: Int = 1

const val MQMSG_NEXT: Int = 2

typealias MQMSGDELIVERY = Int

const val MQMSG_DELIVERY_EXPRESS: Int = 0

const val MQMSG_DELIVERY_RECOVERABLE: Int = 1

typealias MQMSGIDSIZE = Int

const val MQMSG_MSGID_SIZE: Int = 20

const val MQMSG_CORRELATIONID_SIZE: Int = 20

const val MQMSG_XACTID_SIZE: Int = 20

typealias MQMSGJOURNAL = Int

const val MQMSG_JOURNAL_NONE: Int = 0

const val MQMSG_DEADLETTER: Int = 1

const val MQMSG_JOURNAL: Int = 2

typealias MQMSGMAX = Int

const val MQ_MAX_MSG_LABEL_LEN: Int = 249

typealias MQMSGPRIVLEVEL = Int

const val MQMSG_PRIV_LEVEL_NONE: Int = 0

const val MQMSG_PRIV_LEVEL_BODY_BASE: Int = 1

const val MQMSG_PRIV_LEVEL_BODY_ENHANCED: Int = 3

class MQMSGPROPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cProp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aPropID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var aPropVar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var aStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias MQMSGSENDERIDTYPE = Int

const val MQMSG_SENDERID_TYPE_NONE: Int = 0

const val MQMSG_SENDERID_TYPE_SID: Int = 1

typealias MQMSGTRACE = Int

const val MQMSG_TRACE_NONE: Int = 0

const val MQMSG_SEND_ROUTE_TO_REPORT_QUEUE: Int = 1

typealias MQPRIORITY = Int

const val MQ_MIN_PRIORITY: Int = 0

const val MQ_MAX_PRIORITY: Int = 7

class MQPRIVATEPROPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cProp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aPropID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var aPropVar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var aStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias MQPRIVLEVEL = Int

const val MQ_PRIV_LEVEL_NONE: Int = 0

const val MQ_PRIV_LEVEL_OPTIONAL: Int = 1

const val MQ_PRIV_LEVEL_BODY: Int = 2

class MQPROPERTYRESTRICTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var rel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var prop: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val prval: windows.win32.system.com.structuredstorage.PROPVARIANT get() = memberAt(8L)
}

class MQQMPROPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cProp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aPropID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var aPropVar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var aStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias MQQUEUEACCESSMASK = UInt

const val MQSEC_DELETE_QUEUE: UInt = 0x10000u

const val MQSEC_GET_QUEUE_PERMISSIONS: UInt = 0x20000u

const val MQSEC_CHANGE_QUEUE_PERMISSIONS: UInt = 0x40000u

const val MQSEC_TAKE_QUEUE_OWNERSHIP: UInt = 0x80000u

const val MQSEC_RECEIVE_MESSAGE: UInt = 0x3u

const val MQSEC_RECEIVE_JOURNAL_MESSAGE: UInt = 0xau

const val MQSEC_QUEUE_GENERIC_READ: UInt = 0x2002bu

const val MQSEC_QUEUE_GENERIC_WRITE: UInt = 0x20024u

const val MQSEC_QUEUE_GENERIC_ALL: UInt = 0xf003fu

const val MQSEC_DELETE_MESSAGE: UInt = 0x1u

const val MQSEC_PEEK_MESSAGE: UInt = 0x2u

const val MQSEC_WRITE_MESSAGE: UInt = 0x4u

const val MQSEC_DELETE_JOURNAL_MESSAGE: UInt = 0x8u

const val MQSEC_SET_QUEUE_PROPERTIES: UInt = 0x10u

const val MQSEC_GET_QUEUE_PROPERTIES: UInt = 0x20u

const val MQSEC_QUEUE_GENERIC_EXECUTE: UInt = 0x0u

class MQQUEUEPROPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cProp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aPropID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var aPropVar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var aStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class MQRESTRICTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cRes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var paPropRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias MQSHARE = Int

const val MQ_DENY_NONE: Int = 0

const val MQ_DENY_RECEIVE_SHARE: Int = 1

class MQSORTKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var propColumn: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOrder: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class MQSORTSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cCol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aCol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias MQTRANSACTION = Int

const val MQ_NO_TRANSACTION: Int = 0

const val MQ_MTS_TRANSACTION: Int = 1

const val MQ_XA_TRANSACTION: Int = 2

const val MQ_SINGLE_MESSAGE: Int = 3

typealias MQTRANSACTIONAL = Int

const val MQ_TRANSACTIONAL_NONE: Int = 0

const val MQ_TRANSACTIONAL: Int = 1

typealias MQWARNING = Int

const val MQ_INFORMATION_PROPERTY: Int = 1074659329

const val MQ_INFORMATION_ILLEGAL_PROPERTY: Int = 1074659330

const val MQ_INFORMATION_PROPERTY_IGNORED: Int = 1074659331

const val MQ_INFORMATION_UNSUPPORTED_PROPERTY: Int = 1074659332

const val MQ_INFORMATION_DUPLICATE_PROPERTY: Int = 1074659333

const val MQ_INFORMATION_OPERATION_PENDING: Int = 1074659334

const val MQ_INFORMATION_FORMATNAME_BUFFER_TOO_SMALL: Int = 1074659337

const val MQ_INFORMATION_INTERNAL_USER_CERT_EXIST: Int = 1074659338

const val MQ_INFORMATION_OWNER_IGNORED: Int = 1074659339

val MSMQApplication: CValue<GUID> get() = guidOf(0xd7d6e086u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQCollection: CValue<GUID> get() = guidOf(0xf72b9031u, 0x2f0cu, 0x43e8u, 0x924ee6052cdc493fuL)

val MSMQCoordinatedTransactionDispenser: CValue<GUID> get() = guidOf(0xd7d6e082u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQDestination: CValue<GUID> get() = guidOf(0xeba96b18u, 0x2168u, 0x11d3u, 0x898c00e02c074f6buL)

val MSMQEvent: CValue<GUID> get() = guidOf(0xd7d6e07au, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQManagement: CValue<GUID> get() = guidOf(0x39ce96feu, 0xf4c5u, 0x4484u, 0xa1434c2d5d324229uL)

val MSMQMessage: CValue<GUID> get() = guidOf(0xd7d6e075u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQOutgoingQueueManagement: CValue<GUID> get() = guidOf(0x188401cu, 0x247au, 0x4fedu, 0x99c6bf14119d7055uL)

val MSMQQuery: CValue<GUID> get() = guidOf(0xd7d6e073u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQQueue: CValue<GUID> get() = guidOf(0xd7d6e079u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQQueueInfo: CValue<GUID> get() = guidOf(0xd7d6e07cu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQQueueInfos: CValue<GUID> get() = guidOf(0xd7d6e07eu, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQQueueManagement: CValue<GUID> get() = guidOf(0x33b6d07eu, 0xf27du, 0x42fau, 0xb2d7bf82e11e9374uL)

val MSMQTransaction: CValue<GUID> get() = guidOf(0xd7d6e080u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

val MSMQTransactionDispenser: CValue<GUID> get() = guidOf(0xd7d6e084u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

typealias QUEUE_STATE = Int

const val MQ_QUEUE_STATE_LOCAL_CONNECTION: Int = 0

const val MQ_QUEUE_STATE_DISCONNECTED: Int = 1

const val MQ_QUEUE_STATE_WAITING: Int = 2

const val MQ_QUEUE_STATE_NEEDVALIDATE: Int = 3

const val MQ_QUEUE_STATE_ONHOLD: Int = 4

const val MQ_QUEUE_STATE_NONACTIVE: Int = 5

const val MQ_QUEUE_STATE_CONNECTED: Int = 6

const val MQ_QUEUE_STATE_DISCONNECTING: Int = 7

const val MQ_QUEUE_STATE_LOCKED: Int = 8

typealias QUEUE_TYPE = Int

const val MQ_TYPE_PUBLIC: Int = 0

const val MQ_TYPE_PRIVATE: Int = 1

const val MQ_TYPE_MACHINE: Int = 2

const val MQ_TYPE_CONNECTOR: Int = 3

const val MQ_TYPE_MULTICAST: Int = 4

typealias RELOPS = Int

const val REL_NOP: Int = 0

const val REL_EQ: Int = 1

const val REL_NEQ: Int = 2

const val REL_LT: Int = 3

const val REL_GT: Int = 4

const val REL_LE: Int = 5

const val REL_GE: Int = 6

class SEQUENCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SeqID: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var SeqNo: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PrevNo: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias XACT_STATUS = Int

const val MQ_XACT_STATUS_XACT: Int = 0

const val MQ_XACT_STATUS_NOT_XACT: Int = 1

const val MQ_XACT_STATUS_UNKNOWN: Int = 2

open class _DMSMQEventEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e078u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)
    }
}

interface _DMSMQEventEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d6e078u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7d6e078u, 0xdccdu, 0x11d0u, 0xaa4b0060970debaeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _DMSMQEventEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _DMSMQEventEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _DMSMQEventEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _DMSMQEventEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

