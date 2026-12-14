@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.rpc

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(500)

class ARRAY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Dimension: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var BufferConformanceMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BufferVarianceMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MaxCountArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OffsetArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ActualCountArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

const val RPC_C_BINDING_INFINITE_TIMEOUT: UInt = 0xau

const val RPC_C_BINDING_MIN_TIMEOUT: UInt = 0x0u

const val RPC_C_BINDING_DEFAULT_TIMEOUT: UInt = 0x5u

const val RPC_C_BINDING_MAX_TIMEOUT: UInt = 0x9u

const val RPC_C_CANCEL_INFINITE_TIMEOUT: Int = -1

const val RPC_C_LISTEN_MAX_CALLS_DEFAULT: UInt = 0x4d2u

const val RPC_C_PROTSEQ_MAX_REQS_DEFAULT: UInt = 0xau

const val RPC_C_BIND_TO_ALL_NICS: UInt = 0x1u

const val RPC_C_USE_INTERNET_PORT: UInt = 0x1u

const val RPC_C_USE_INTRANET_PORT: UInt = 0x2u

const val RPC_C_DONT_FAIL: UInt = 0x4u

const val RPC_C_RPCHTTP_USE_LOAD_BALANCE: UInt = 0x8u

const val RPC_C_TRY_ENFORCE_MAX_CALLS: UInt = 0x10u

const val RPC_C_MQ_TEMPORARY: UInt = 0x0u

const val RPC_C_MQ_PERMANENT: UInt = 0x1u

const val RPC_C_MQ_CLEAR_ON_OPEN: UInt = 0x2u

const val RPC_C_MQ_USE_EXISTING_SECURITY: UInt = 0x4u

const val RPC_C_MQ_AUTHN_LEVEL_NONE: UInt = 0x0u

const val RPC_C_MQ_AUTHN_LEVEL_PKT_INTEGRITY: UInt = 0x8u

const val RPC_C_MQ_AUTHN_LEVEL_PKT_PRIVACY: UInt = 0x10u

const val RPC_C_MQ_EXPRESS: UInt = 0x0u

const val RPC_C_MQ_RECOVERABLE: UInt = 0x1u

const val RPC_C_MQ_JOURNAL_NONE: UInt = 0x0u

const val RPC_C_MQ_JOURNAL_DEADLETTER: UInt = 0x1u

const val RPC_C_MQ_JOURNAL_ALWAYS: UInt = 0x2u

const val RPC_C_OPT_MQ_DELIVERY: UInt = 0x1u

const val RPC_C_OPT_MQ_PRIORITY: UInt = 0x2u

const val RPC_C_OPT_MQ_JOURNAL: UInt = 0x3u

const val RPC_C_OPT_MQ_ACKNOWLEDGE: UInt = 0x4u

const val RPC_C_OPT_MQ_AUTHN_SERVICE: UInt = 0x5u

const val RPC_C_OPT_MQ_AUTHN_LEVEL: UInt = 0x6u

const val RPC_C_OPT_MQ_TIME_TO_REACH_QUEUE: UInt = 0x7u

const val RPC_C_OPT_MQ_TIME_TO_BE_RECEIVED: UInt = 0x8u

const val RPC_C_OPT_BINDING_NONCAUSAL: UInt = 0x9u

const val RPC_C_OPT_SECURITY_CALLBACK: UInt = 0xau

const val RPC_C_OPT_UNIQUE_BINDING: UInt = 0xbu

const val RPC_C_OPT_MAX_OPTIONS: UInt = 0xcu

const val RPC_C_OPT_CALL_TIMEOUT: UInt = 0xcu

const val RPC_C_OPT_DONT_LINGER: UInt = 0xdu

const val RPC_C_OPT_TRANS_SEND_BUFFER_SIZE: UInt = 0x5u

const val RPC_C_OPT_TRUST_PEER: UInt = 0xeu

const val RPC_C_OPT_ASYNC_BLOCK: UInt = 0xfu

const val RPC_C_OPT_OPTIMIZE_TIME: UInt = 0x10u

const val RPC_C_FULL_CERT_CHAIN: UInt = 0x1u

const val RPC_C_STATS_CALLS_IN: UInt = 0x0u

const val RPC_C_STATS_CALLS_OUT: UInt = 0x1u

const val RPC_C_STATS_PKTS_IN: UInt = 0x2u

const val RPC_C_STATS_PKTS_OUT: UInt = 0x3u

const val RPC_C_AUTHN_NONE: UInt = 0x0u

const val RPC_C_AUTHN_DCE_PRIVATE: UInt = 0x1u

const val RPC_C_AUTHN_DCE_PUBLIC: UInt = 0x2u

const val RPC_C_AUTHN_DEC_PUBLIC: UInt = 0x4u

const val RPC_C_AUTHN_GSS_NEGOTIATE: UInt = 0x9u

const val RPC_C_AUTHN_WINNT: UInt = 0xau

const val RPC_C_AUTHN_GSS_SCHANNEL: UInt = 0xeu

const val RPC_C_AUTHN_GSS_KERBEROS: UInt = 0x10u

const val RPC_C_AUTHN_DPA: UInt = 0x11u

const val RPC_C_AUTHN_MSN: UInt = 0x12u

const val RPC_C_AUTHN_DIGEST: UInt = 0x15u

const val RPC_C_AUTHN_KERNEL: UInt = 0x14u

const val RPC_C_AUTHN_NEGO_EXTENDER: UInt = 0x1eu

const val RPC_C_AUTHN_PKU2U: UInt = 0x1fu

const val RPC_C_AUTHN_LIVE_SSP: UInt = 0x20u

const val RPC_C_AUTHN_LIVEXP_SSP: UInt = 0x23u

const val RPC_C_AUTHN_CLOUD_AP: UInt = 0x24u

const val RPC_C_AUTHN_MSONLINE: UInt = 0x52u

const val RPC_C_AUTHN_MQ: UInt = 0x64u

const val RPC_C_AUTHN_DEFAULT: Int = -1

const val RPC_C_SECURITY_QOS_VERSION: Int = 1

const val RPC_C_SECURITY_QOS_VERSION_1: Int = 1

const val RPC_C_SECURITY_QOS_VERSION_2: Int = 2

const val RPC_C_HTTP_AUTHN_SCHEME_BASIC: UInt = 0x1u

const val RPC_C_HTTP_AUTHN_SCHEME_NTLM: UInt = 0x2u

const val RPC_C_HTTP_AUTHN_SCHEME_PASSPORT: UInt = 0x4u

const val RPC_C_HTTP_AUTHN_SCHEME_DIGEST: UInt = 0x8u

const val RPC_C_HTTP_AUTHN_SCHEME_NEGOTIATE: UInt = 0x10u

const val RPC_C_HTTP_AUTHN_SCHEME_CERT: UInt = 0x10000u

const val RPC_C_SECURITY_QOS_VERSION_3: Int = 3

const val RPC_C_SECURITY_QOS_VERSION_4: Int = 4

const val RPC_C_SECURITY_QOS_VERSION_5: Int = 5

const val RPC_PROTSEQ_TCP: UInt = 0x1u

const val RPC_PROTSEQ_NMP: UInt = 0x2u

const val RPC_PROTSEQ_LRPC: UInt = 0x3u

const val RPC_PROTSEQ_HTTP: UInt = 0x4u

const val RPC_BHT_OBJECT_UUID_VALID: UInt = 0x1u

const val RPC_BHO_EXCLUSIVE_AND_GUARANTEED: UInt = 0x4u

const val RPC_C_AUTHZ_NONE: UInt = 0x0u

const val RPC_C_AUTHZ_NAME: UInt = 0x1u

const val RPC_C_AUTHZ_DCE: UInt = 0x2u

const val RPC_C_AUTHZ_DEFAULT: UInt = 0xffffffffu

const val DCE_C_ERROR_STRING_LEN: UInt = 0x100u

const val RPC_C_EP_ALL_ELTS: UInt = 0x0u

const val RPC_C_EP_MATCH_BY_IF: UInt = 0x1u

const val RPC_C_EP_MATCH_BY_OBJ: UInt = 0x2u

const val RPC_C_EP_MATCH_BY_BOTH: UInt = 0x3u

const val RPC_C_VERS_ALL: UInt = 0x1u

const val RPC_C_VERS_COMPATIBLE: UInt = 0x2u

const val RPC_C_VERS_EXACT: UInt = 0x3u

const val RPC_C_VERS_MAJOR_ONLY: UInt = 0x4u

const val RPC_C_VERS_UPTO: UInt = 0x5u

const val RPC_C_MGMT_INQ_IF_IDS: UInt = 0x0u

const val RPC_C_MGMT_INQ_PRINC_NAME: UInt = 0x1u

const val RPC_C_MGMT_INQ_STATS: UInt = 0x2u

const val RPC_C_MGMT_IS_SERVER_LISTEN: UInt = 0x3u

const val RPC_C_MGMT_STOP_SERVER_LISTEN: UInt = 0x4u

const val RPC_C_PARM_MAX_PACKET_LENGTH: UInt = 0x1u

const val RPC_C_PARM_BUFFER_LENGTH: UInt = 0x2u

const val RPC_IF_AUTOLISTEN: UInt = 0x1u

const val RPC_IF_OLE: UInt = 0x2u

const val RPC_IF_ALLOW_UNKNOWN_AUTHORITY: UInt = 0x4u

const val RPC_IF_ALLOW_SECURE_ONLY: UInt = 0x8u

const val RPC_IF_ALLOW_CALLBACKS_WITH_NO_AUTH: UInt = 0x10u

const val RPC_IF_ALLOW_LOCAL_ONLY: UInt = 0x20u

const val RPC_IF_SEC_NO_CACHE: UInt = 0x40u

const val RPC_IF_SEC_CACHE_PER_PROC: UInt = 0x80u

const val RPC_IF_ASYNC_CALLBACK: UInt = 0x100u

const val RPC_FW_IF_FLAG_DCOM: UInt = 0x1u

const val RPC_C_NOTIFY_ON_SEND_COMPLETE: UInt = 0x1u

const val MaxNumberOfEEInfoParams: UInt = 0x4u

const val RPC_EEINFO_VERSION: UInt = 0x1u

const val EEInfoPreviousRecordsMissing: UInt = 0x1u

const val EEInfoNextRecordsMissing: UInt = 0x2u

const val EEInfoUseFileTime: UInt = 0x4u

const val EEInfoGCCOM: UInt = 0xbu

const val EEInfoGCFRS: UInt = 0xcu

const val RPC_CALL_ATTRIBUTES_VERSION: UInt = 0x2u

const val RPC_QUERY_SERVER_PRINCIPAL_NAME: UInt = 0x2u

const val RPC_QUERY_CLIENT_PRINCIPAL_NAME: UInt = 0x4u

const val RPC_QUERY_CALL_LOCAL_ADDRESS: UInt = 0x8u

const val RPC_QUERY_CLIENT_PID: UInt = 0x10u

const val RPC_QUERY_IS_CLIENT_LOCAL: UInt = 0x20u

const val RPC_QUERY_NO_AUTH_REQUIRED: UInt = 0x40u

const val RPC_QUERY_CLIENT_ID: UInt = 0x80u

const val RPC_CALL_STATUS_CANCELLED: UInt = 0x1u

const val RPC_CALL_STATUS_DISCONNECTED: UInt = 0x2u

const val RPC_CONTEXT_HANDLE_DEFAULT_FLAGS: UInt = 0x0u

const val RPC_CONTEXT_HANDLE_FLAGS: UInt = 0x30000000u

const val RPC_CONTEXT_HANDLE_SERIALIZE: UInt = 0x10000000u

const val RPC_CONTEXT_HANDLE_DONT_SERIALIZE: UInt = 0x20000000u

const val RPC_TYPE_STRICT_CONTEXT_HANDLE: UInt = 0x40000000u

const val RPC_TYPE_DISCONNECT_EVENT_CONTEXT_HANDLE: UInt = 0x80000000u

const val RPC_NCA_FLAGS_DEFAULT: UInt = 0x0u

const val RPC_NCA_FLAGS_IDEMPOTENT: UInt = 0x1u

const val RPC_NCA_FLAGS_BROADCAST: UInt = 0x2u

const val RPC_NCA_FLAGS_MAYBE: UInt = 0x4u

const val RPCFLG_HAS_GUARANTEE: UInt = 0x10u

const val RPCFLG_WINRT_REMOTE_ASYNC: UInt = 0x20u

const val RPC_BUFFER_COMPLETE: UInt = 0x1000u

const val RPC_BUFFER_PARTIAL: UInt = 0x2000u

const val RPC_BUFFER_EXTRA: UInt = 0x4000u

const val RPC_BUFFER_ASYNC: UInt = 0x8000u

const val RPC_BUFFER_NONOTIFY: UInt = 0x10000u

const val RPCFLG_MESSAGE: UInt = 0x1000000u

const val RPCFLG_AUTO_COMPLETE: UInt = 0x8000000u

const val RPCFLG_LOCAL_CALL: UInt = 0x10000000u

const val RPCFLG_INPUT_SYNCHRONOUS: UInt = 0x20000000u

const val RPCFLG_ASYNCHRONOUS: UInt = 0x40000000u

const val RPCFLG_NON_NDR: UInt = 0x80000000u

const val RPCFLG_HAS_MULTI_SYNTAXES: UInt = 0x2000000u

const val RPCFLG_HAS_CALLBACK: UInt = 0x4000000u

const val RPCFLG_ACCESSIBILITY_BIT1: UInt = 0x100000u

const val RPCFLG_ACCESSIBILITY_BIT2: UInt = 0x200000u

const val RPCFLG_ACCESS_LOCAL: UInt = 0x400000u

const val NDR_CUSTOM_OR_DEFAULT_ALLOCATOR: UInt = 0x10000000u

const val NDR_DEFAULT_ALLOCATOR: UInt = 0x20000000u

const val RPCFLG_NDR64_CONTAINS_ARM_LAYOUT: UInt = 0x4000000u

const val RPCFLG_SENDER_WAITING_FOR_REPLY: UInt = 0x800000u

const val RPC_FLAGS_VALID_BIT: UInt = 0x8000u

const val NT351_INTERFACE_SIZE: UInt = 0x40u

const val RPC_INTERFACE_HAS_PIPES: UInt = 0x1u

const val RPC_SYSTEM_HANDLE_FREE_UNRETRIEVED: UInt = 0x1u

const val RPC_SYSTEM_HANDLE_FREE_RETRIEVED: UInt = 0x2u

const val RPC_SYSTEM_HANDLE_FREE_ALL: UInt = 0x3u

const val RPC_SYSTEM_HANDLE_FREE_ERROR_ON_CLOSE: UInt = 0x4u

const val TRANSPORT_TYPE_CN: UInt = 0x1u

const val TRANSPORT_TYPE_DG: UInt = 0x2u

const val TRANSPORT_TYPE_LPC: UInt = 0x4u

const val TRANSPORT_TYPE_WMSG: UInt = 0x8u

const val RPC_P_ADDR_FORMAT_TCP_IPV4: UInt = 0x1u

const val RPC_P_ADDR_FORMAT_TCP_IPV6: UInt = 0x2u

const val RPC_C_OPT_SESSION_ID: UInt = 0x6u

const val RPC_C_OPT_COOKIE_AUTH: UInt = 0x7u

const val RPC_C_OPT_RESOURCE_TYPE_UUID: UInt = 0x8u

const val RPC_PROXY_CONNECTION_TYPE_IN_PROXY: UInt = 0x0u

const val RPC_PROXY_CONNECTION_TYPE_OUT_PROXY: UInt = 0x1u

const val RPC_C_OPT_PRIVATE_SUPPRESS_WAKE: UInt = 0x1u

const val RPC_C_OPT_PRIVATE_DO_NOT_DISTURB: UInt = 0x2u

const val RPC_C_OPT_PRIVATE_BREAK_ON_SUSPEND: UInt = 0x3u

const val RPC_C_PROFILE_DEFAULT_ELT: UInt = 0x0u

const val RPC_C_PROFILE_ALL_ELT: UInt = 0x1u

const val RPC_C_PROFILE_ALL_ELTS: UInt = 0x1u

const val RPC_C_PROFILE_MATCH_BY_IF: UInt = 0x2u

const val RPC_C_PROFILE_MATCH_BY_MBR: UInt = 0x3u

const val RPC_C_PROFILE_MATCH_BY_BOTH: UInt = 0x4u

const val RPC_C_NS_DEFAULT_EXP_AGE: Int = -1

const val TARGET_IS_NT1012_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT102_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT100_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT63_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT62_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT61_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT60_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT51_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT50_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT40_OR_LATER: UInt = 0x1u

const val TARGET_IS_NT351_OR_WIN95_OR_LATER: UInt = 0x1u

const val cbNDRContext: UInt = 0x14u

const val USER_CALL_IS_ASYNC: UInt = 0x100u

const val USER_CALL_NEW_CORRELATION_DESC: UInt = 0x200u

const val USER_MARSHALUNMARSHAL_DONT_CLEANUP_UNMARSHALLED_OBJECT: UInt = 0x8000u

const val MIDL_WINRT_TYPE_SERIALIZATION_INFO_CURRENT_VERSION: Int = 1

const val USER_MARSHAL_FC_BYTE: UInt = 0x1u

const val USER_MARSHAL_FC_CHAR: UInt = 0x2u

const val USER_MARSHAL_FC_SMALL: UInt = 0x3u

const val USER_MARSHAL_FC_USMALL: UInt = 0x4u

const val USER_MARSHAL_FC_WCHAR: UInt = 0x5u

const val USER_MARSHAL_FC_SHORT: UInt = 0x6u

const val USER_MARSHAL_FC_USHORT: UInt = 0x7u

const val USER_MARSHAL_FC_LONG: UInt = 0x8u

const val USER_MARSHAL_FC_ULONG: UInt = 0x9u

const val USER_MARSHAL_FC_FLOAT: UInt = 0xau

const val USER_MARSHAL_FC_HYPER: UInt = 0xbu

const val USER_MARSHAL_FC_DOUBLE: UInt = 0xcu

const val INVALID_FRAGMENT_ID: UInt = 0x0u

const val NDR64_FC_EXPLICIT_HANDLE: UInt = 0x0u

const val NDR64_FC_BIND_GENERIC: UInt = 0x1u

const val NDR64_FC_BIND_PRIMITIVE: UInt = 0x2u

const val NDR64_FC_AUTO_HANDLE: UInt = 0x3u

const val NDR64_FC_CALLBACK_HANDLE: UInt = 0x4u

const val NDR64_FC_NO_HANDLE: UInt = 0x5u

const val __RPCPROXY_H_VERSION__: UInt = 0x1ddu

const val MidlInterceptionInfoVersionOne: Int = 1

const val MidlWinrtTypeSerializationInfoVersionOne: Int = 1

fun IUnknown_QueryInterface_Proxy(This: CPointer<*>?, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = proc(procs, 0, "RPCRT4.dll", "IUnknown_QueryInterface_Proxy").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(This), address(riid), address(ppvObject))

fun IUnknown_QueryInterface_Proxy(This: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { IUnknown_QueryInterface_Proxy(This?.getPointer(this), riid?.getPointer(this), ppvObject?.getPointer(this)) }

fun IUnknown_AddRef_Proxy(This: CPointer<*>?): UInt = proc(procs, 1, "RPCRT4.dll", "IUnknown_AddRef_Proxy").toCPointer<CFunction<(Long) -> Int>>()!!(address(This)).toUInt()

fun IUnknown_AddRef_Proxy(This: CValuesRef<*>?): UInt = memScoped { IUnknown_AddRef_Proxy(This?.getPointer(this)) }

fun IUnknown_Release_Proxy(This: CPointer<*>?): UInt = proc(procs, 2, "RPCRT4.dll", "IUnknown_Release_Proxy").toCPointer<CFunction<(Long) -> Int>>()!!(address(This)).toUInt()

fun IUnknown_Release_Proxy(This: CValuesRef<*>?): UInt = memScoped { IUnknown_Release_Proxy(This?.getPointer(this)) }

fun RpcBindingCopy(SourceBinding: CPointer<*>?, DestinationBinding: CPointer<*>?): Int = proc(procs, 3, "RPCRT4.dll", "RpcBindingCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SourceBinding), address(DestinationBinding))

fun RpcBindingCopy(SourceBinding: CValuesRef<*>?, DestinationBinding: CValuesRef<*>?): Int = memScoped { RpcBindingCopy(SourceBinding?.getPointer(this), DestinationBinding?.getPointer(this)) }

fun RpcBindingFree(Binding: CPointer<*>?): Int = proc(procs, 4, "RPCRT4.dll", "RpcBindingFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(Binding))

fun RpcBindingFree(Binding: CValuesRef<*>?): Int = memScoped { RpcBindingFree(Binding?.getPointer(this)) }

fun RpcBindingSetOption(hBinding: CPointer<*>?, option: UInt, optionValue: ULong): Int = proc(procs, 5, "RPCRT4.dll", "RpcBindingSetOption").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hBinding), option.toInt(), optionValue.toLong())

fun RpcBindingSetOption(hBinding: CValuesRef<*>?, option: UInt, optionValue: ULong): Int = memScoped { RpcBindingSetOption(hBinding?.getPointer(this), option, optionValue) }

fun RpcBindingInqOption(hBinding: CPointer<*>?, option: UInt, pOptionValue: CPointer<*>?): Int = proc(procs, 6, "RPCRT4.dll", "RpcBindingInqOption").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hBinding), option.toInt(), address(pOptionValue))

fun RpcBindingInqOption(hBinding: CValuesRef<*>?, option: UInt, pOptionValue: CValuesRef<*>?): Int = memScoped { RpcBindingInqOption(hBinding?.getPointer(this), option, pOptionValue?.getPointer(this)) }

fun RpcBindingFromStringBindingA(StringBinding: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 7, "RPCRT4.dll", "RpcBindingFromStringBindingA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(StringBinding), address(Binding))

fun RpcBindingFromStringBindingA(StringBinding: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcBindingFromStringBindingA(StringBinding?.getPointer(this), Binding?.getPointer(this)) }

fun RpcBindingFromStringBindingW(StringBinding: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 8, "RPCRT4.dll", "RpcBindingFromStringBindingW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(StringBinding), address(Binding))

fun RpcBindingFromStringBindingW(StringBinding: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcBindingFromStringBindingW(StringBinding?.getPointer(this), Binding?.getPointer(this)) }

fun RpcSsGetContextBinding(ContextHandle: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 9, "RPCRT4.dll", "RpcSsGetContextBinding").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ContextHandle), address(Binding))

fun RpcSsGetContextBinding(ContextHandle: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcSsGetContextBinding(ContextHandle?.getPointer(this), Binding?.getPointer(this)) }

fun RpcBindingInqMaxCalls(Binding: CPointer<*>?, MaxCalls: CPointer<*>?): Int = proc(procs, 10, "RPCRT4.dll", "RpcBindingInqMaxCalls").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(MaxCalls))

fun RpcBindingInqMaxCalls(Binding: CValuesRef<*>?, MaxCalls: CValuesRef<*>?): Int = memScoped { RpcBindingInqMaxCalls(Binding?.getPointer(this), MaxCalls?.getPointer(this)) }

fun RpcBindingInqObject(Binding: CPointer<*>?, ObjectUuid: CPointer<*>?): Int = proc(procs, 11, "RPCRT4.dll", "RpcBindingInqObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(ObjectUuid))

fun RpcBindingInqObject(Binding: CValuesRef<*>?, ObjectUuid: CValuesRef<*>?): Int = memScoped { RpcBindingInqObject(Binding?.getPointer(this), ObjectUuid?.getPointer(this)) }

fun RpcBindingReset(Binding: CPointer<*>?): Int = proc(procs, 12, "RPCRT4.dll", "RpcBindingReset").toCPointer<CFunction<(Long) -> Int>>()!!(address(Binding))

fun RpcBindingReset(Binding: CValuesRef<*>?): Int = memScoped { RpcBindingReset(Binding?.getPointer(this)) }

fun RpcBindingSetObject(Binding: CPointer<*>?, ObjectUuid: CPointer<*>?): Int = proc(procs, 13, "RPCRT4.dll", "RpcBindingSetObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(ObjectUuid))

fun RpcBindingSetObject(Binding: CValuesRef<*>?, ObjectUuid: CValuesRef<*>?): Int = memScoped { RpcBindingSetObject(Binding?.getPointer(this), ObjectUuid?.getPointer(this)) }

fun RpcMgmtInqDefaultProtectLevel(AuthnSvc: UInt, AuthnLevel: CPointer<*>?): Int = proc(procs, 14, "RPCRT4.dll", "RpcMgmtInqDefaultProtectLevel").toCPointer<CFunction<(Int, Long) -> Int>>()!!(AuthnSvc.toInt(), address(AuthnLevel))

fun RpcMgmtInqDefaultProtectLevel(AuthnSvc: UInt, AuthnLevel: CValuesRef<*>?): Int = memScoped { RpcMgmtInqDefaultProtectLevel(AuthnSvc, AuthnLevel?.getPointer(this)) }

fun RpcBindingToStringBindingA(Binding: CPointer<*>?, StringBinding: CPointer<*>?): Int = proc(procs, 15, "RPCRT4.dll", "RpcBindingToStringBindingA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(StringBinding))

fun RpcBindingToStringBindingA(Binding: CValuesRef<*>?, StringBinding: CValuesRef<*>?): Int = memScoped { RpcBindingToStringBindingA(Binding?.getPointer(this), StringBinding?.getPointer(this)) }

fun RpcBindingToStringBindingW(Binding: CPointer<*>?, StringBinding: CPointer<*>?): Int = proc(procs, 16, "RPCRT4.dll", "RpcBindingToStringBindingW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(StringBinding))

fun RpcBindingToStringBindingW(Binding: CValuesRef<*>?, StringBinding: CValuesRef<*>?): Int = memScoped { RpcBindingToStringBindingW(Binding?.getPointer(this), StringBinding?.getPointer(this)) }

fun RpcBindingVectorFree(BindingVector: CPointer<*>?): Int = proc(procs, 17, "RPCRT4.dll", "RpcBindingVectorFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingVector))

fun RpcBindingVectorFree(BindingVector: CValuesRef<*>?): Int = memScoped { RpcBindingVectorFree(BindingVector?.getPointer(this)) }

fun RpcStringBindingComposeA(ObjUuid: CPointer<*>?, ProtSeq: CPointer<*>?, NetworkAddr: CPointer<*>?, Endpoint: CPointer<*>?, Options: CPointer<*>?, StringBinding: CPointer<*>?): Int = proc(procs, 18, "RPCRT4.dll", "RpcStringBindingComposeA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ObjUuid), address(ProtSeq), address(NetworkAddr), address(Endpoint), address(Options), address(StringBinding))

fun RpcStringBindingComposeA(ObjUuid: CValuesRef<*>?, ProtSeq: CValuesRef<*>?, NetworkAddr: CValuesRef<*>?, Endpoint: CValuesRef<*>?, Options: CValuesRef<*>?, StringBinding: CValuesRef<*>?): Int = memScoped { RpcStringBindingComposeA(ObjUuid?.getPointer(this), ProtSeq?.getPointer(this), NetworkAddr?.getPointer(this), Endpoint?.getPointer(this), Options?.getPointer(this), StringBinding?.getPointer(this)) }

fun RpcStringBindingComposeW(ObjUuid: CPointer<*>?, ProtSeq: CPointer<*>?, NetworkAddr: CPointer<*>?, Endpoint: CPointer<*>?, Options: CPointer<*>?, StringBinding: CPointer<*>?): Int = proc(procs, 19, "RPCRT4.dll", "RpcStringBindingComposeW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ObjUuid), address(ProtSeq), address(NetworkAddr), address(Endpoint), address(Options), address(StringBinding))

fun RpcStringBindingComposeW(ObjUuid: CValuesRef<*>?, ProtSeq: CValuesRef<*>?, NetworkAddr: CValuesRef<*>?, Endpoint: CValuesRef<*>?, Options: CValuesRef<*>?, StringBinding: CValuesRef<*>?): Int = memScoped { RpcStringBindingComposeW(ObjUuid?.getPointer(this), ProtSeq?.getPointer(this), NetworkAddr?.getPointer(this), Endpoint?.getPointer(this), Options?.getPointer(this), StringBinding?.getPointer(this)) }

fun RpcStringBindingParseA(StringBinding: CPointer<*>?, ObjUuid: CPointer<*>?, Protseq: CPointer<*>?, NetworkAddr: CPointer<*>?, Endpoint: CPointer<*>?, NetworkOptions: CPointer<*>?): Int = proc(procs, 20, "RPCRT4.dll", "RpcStringBindingParseA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(StringBinding), address(ObjUuid), address(Protseq), address(NetworkAddr), address(Endpoint), address(NetworkOptions))

fun RpcStringBindingParseA(StringBinding: CValuesRef<*>?, ObjUuid: CValuesRef<*>?, Protseq: CValuesRef<*>?, NetworkAddr: CValuesRef<*>?, Endpoint: CValuesRef<*>?, NetworkOptions: CValuesRef<*>?): Int = memScoped { RpcStringBindingParseA(StringBinding?.getPointer(this), ObjUuid?.getPointer(this), Protseq?.getPointer(this), NetworkAddr?.getPointer(this), Endpoint?.getPointer(this), NetworkOptions?.getPointer(this)) }

fun RpcStringBindingParseW(StringBinding: CPointer<*>?, ObjUuid: CPointer<*>?, Protseq: CPointer<*>?, NetworkAddr: CPointer<*>?, Endpoint: CPointer<*>?, NetworkOptions: CPointer<*>?): Int = proc(procs, 21, "RPCRT4.dll", "RpcStringBindingParseW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(StringBinding), address(ObjUuid), address(Protseq), address(NetworkAddr), address(Endpoint), address(NetworkOptions))

fun RpcStringBindingParseW(StringBinding: CValuesRef<*>?, ObjUuid: CValuesRef<*>?, Protseq: CValuesRef<*>?, NetworkAddr: CValuesRef<*>?, Endpoint: CValuesRef<*>?, NetworkOptions: CValuesRef<*>?): Int = memScoped { RpcStringBindingParseW(StringBinding?.getPointer(this), ObjUuid?.getPointer(this), Protseq?.getPointer(this), NetworkAddr?.getPointer(this), Endpoint?.getPointer(this), NetworkOptions?.getPointer(this)) }

fun RpcStringFreeA(String: CPointer<*>?): Int = proc(procs, 22, "RPCRT4.dll", "RpcStringFreeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(String))

fun RpcStringFreeA(String: CValuesRef<*>?): Int = memScoped { RpcStringFreeA(String?.getPointer(this)) }

fun RpcStringFreeW(String: CPointer<*>?): Int = proc(procs, 23, "RPCRT4.dll", "RpcStringFreeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(String))

fun RpcStringFreeW(String: CValuesRef<*>?): Int = memScoped { RpcStringFreeW(String?.getPointer(this)) }

fun RpcIfInqId(RpcIfHandle: CPointer<*>?, RpcIfId: CPointer<*>?): Int = proc(procs, 24, "RPCRT4.dll", "RpcIfInqId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RpcIfHandle), address(RpcIfId))

fun RpcIfInqId(RpcIfHandle: CValuesRef<*>?, RpcIfId: CValuesRef<*>?): Int = memScoped { RpcIfInqId(RpcIfHandle?.getPointer(this), RpcIfId?.getPointer(this)) }

fun RpcNetworkIsProtseqValidA(Protseq: CPointer<*>?): Int = proc(procs, 25, "RPCRT4.dll", "RpcNetworkIsProtseqValidA").toCPointer<CFunction<(Long) -> Int>>()!!(address(Protseq))

fun RpcNetworkIsProtseqValidA(Protseq: CValuesRef<*>?): Int = memScoped { RpcNetworkIsProtseqValidA(Protseq?.getPointer(this)) }

fun RpcNetworkIsProtseqValidW(Protseq: CPointer<*>?): Int = proc(procs, 26, "RPCRT4.dll", "RpcNetworkIsProtseqValidW").toCPointer<CFunction<(Long) -> Int>>()!!(address(Protseq))

fun RpcNetworkIsProtseqValidW(Protseq: CValuesRef<*>?): Int = memScoped { RpcNetworkIsProtseqValidW(Protseq?.getPointer(this)) }

fun RpcMgmtInqComTimeout(Binding: CPointer<*>?, Timeout: CPointer<*>?): Int = proc(procs, 27, "RPCRT4.dll", "RpcMgmtInqComTimeout").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(Timeout))

fun RpcMgmtInqComTimeout(Binding: CValuesRef<*>?, Timeout: CValuesRef<*>?): Int = memScoped { RpcMgmtInqComTimeout(Binding?.getPointer(this), Timeout?.getPointer(this)) }

fun RpcMgmtSetComTimeout(Binding: CPointer<*>?, Timeout: UInt): Int = proc(procs, 28, "RPCRT4.dll", "RpcMgmtSetComTimeout").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Binding), Timeout.toInt())

fun RpcMgmtSetComTimeout(Binding: CValuesRef<*>?, Timeout: UInt): Int = memScoped { RpcMgmtSetComTimeout(Binding?.getPointer(this), Timeout) }

fun RpcMgmtSetCancelTimeout(Timeout: Int): Int = proc(procs, 29, "RPCRT4.dll", "RpcMgmtSetCancelTimeout").toCPointer<CFunction<(Int) -> Int>>()!!(Timeout)

fun RpcNetworkInqProtseqsA(ProtseqVector: CPointer<*>?): Int = proc(procs, 30, "RPCRT4.dll", "RpcNetworkInqProtseqsA").toCPointer<CFunction<(Long) -> Int>>()!!(address(ProtseqVector))

fun RpcNetworkInqProtseqsA(ProtseqVector: CValuesRef<*>?): Int = memScoped { RpcNetworkInqProtseqsA(ProtseqVector?.getPointer(this)) }

fun RpcNetworkInqProtseqsW(ProtseqVector: CPointer<*>?): Int = proc(procs, 31, "RPCRT4.dll", "RpcNetworkInqProtseqsW").toCPointer<CFunction<(Long) -> Int>>()!!(address(ProtseqVector))

fun RpcNetworkInqProtseqsW(ProtseqVector: CValuesRef<*>?): Int = memScoped { RpcNetworkInqProtseqsW(ProtseqVector?.getPointer(this)) }

fun RpcObjectInqType(ObjUuid: CPointer<*>?, TypeUuid: CPointer<*>?): Int = proc(procs, 32, "RPCRT4.dll", "RpcObjectInqType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ObjUuid), address(TypeUuid))

fun RpcObjectInqType(ObjUuid: CValuesRef<*>?, TypeUuid: CValuesRef<*>?): Int = memScoped { RpcObjectInqType(ObjUuid?.getPointer(this), TypeUuid?.getPointer(this)) }

fun RpcObjectSetInqFn(InquiryFn: CPointer<*>?): Int = proc(procs, 33, "RPCRT4.dll", "RpcObjectSetInqFn").toCPointer<CFunction<(Long) -> Int>>()!!(address(InquiryFn))

fun RpcObjectSetInqFn(InquiryFn: CValuesRef<*>?): Int = memScoped { RpcObjectSetInqFn(InquiryFn?.getPointer(this)) }

fun RpcObjectSetType(ObjUuid: CPointer<*>?, TypeUuid: CPointer<*>?): Int = proc(procs, 34, "RPCRT4.dll", "RpcObjectSetType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ObjUuid), address(TypeUuid))

fun RpcObjectSetType(ObjUuid: CValuesRef<*>?, TypeUuid: CValuesRef<*>?): Int = memScoped { RpcObjectSetType(ObjUuid?.getPointer(this), TypeUuid?.getPointer(this)) }

fun RpcProtseqVectorFreeA(ProtseqVector: CPointer<*>?): Int = proc(procs, 35, "RPCRT4.dll", "RpcProtseqVectorFreeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(ProtseqVector))

fun RpcProtseqVectorFreeA(ProtseqVector: CValuesRef<*>?): Int = memScoped { RpcProtseqVectorFreeA(ProtseqVector?.getPointer(this)) }

fun RpcProtseqVectorFreeW(ProtseqVector: CPointer<*>?): Int = proc(procs, 36, "RPCRT4.dll", "RpcProtseqVectorFreeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(ProtseqVector))

fun RpcProtseqVectorFreeW(ProtseqVector: CValuesRef<*>?): Int = memScoped { RpcProtseqVectorFreeW(ProtseqVector?.getPointer(this)) }

fun RpcServerInqBindings(BindingVector: CPointer<*>?): Int = proc(procs, 37, "RPCRT4.dll", "RpcServerInqBindings").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingVector))

fun RpcServerInqBindings(BindingVector: CValuesRef<*>?): Int = memScoped { RpcServerInqBindings(BindingVector?.getPointer(this)) }

fun RpcServerInqBindingsEx(SecurityDescriptor: CPointer<*>?, BindingVector: CPointer<*>?): Int = proc(procs, 38, "RPCRT4.dll", "RpcServerInqBindingsEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SecurityDescriptor), address(BindingVector))

fun RpcServerInqBindingsEx(SecurityDescriptor: CValuesRef<*>?, BindingVector: CValuesRef<*>?): Int = memScoped { RpcServerInqBindingsEx(SecurityDescriptor?.getPointer(this), BindingVector?.getPointer(this)) }

fun RpcServerInqIf(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, MgrEpv: CPointer<*>?): Int = proc(procs, 39, "RPCRT4.dll", "RpcServerInqIf").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), address(MgrEpv))

fun RpcServerInqIf(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, MgrEpv: CValuesRef<*>?): Int = memScoped { RpcServerInqIf(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), MgrEpv?.getPointer(this)) }

fun RpcServerListen(MinimumCallThreads: UInt, MaxCalls: UInt, DontWait: UInt): Int = proc(procs, 40, "RPCRT4.dll", "RpcServerListen").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(MinimumCallThreads.toInt(), MaxCalls.toInt(), DontWait.toInt())

fun RpcServerRegisterIf(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, MgrEpv: CPointer<*>?): Int = proc(procs, 41, "RPCRT4.dll", "RpcServerRegisterIf").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), address(MgrEpv))

fun RpcServerRegisterIf(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, MgrEpv: CValuesRef<*>?): Int = memScoped { RpcServerRegisterIf(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), MgrEpv?.getPointer(this)) }

fun RpcServerRegisterIfEx(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, MgrEpv: CPointer<*>?, Flags: UInt, MaxCalls: UInt, IfCallback: CPointer<*>?): Int = proc(procs, 42, "RPCRT4.dll", "RpcServerRegisterIfEx").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), address(MgrEpv), Flags.toInt(), MaxCalls.toInt(), address(IfCallback))

fun RpcServerRegisterIfEx(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, MgrEpv: CValuesRef<*>?, Flags: UInt, MaxCalls: UInt, IfCallback: CValuesRef<*>?): Int = memScoped { RpcServerRegisterIfEx(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), MgrEpv?.getPointer(this), Flags, MaxCalls, IfCallback?.getPointer(this)) }

fun RpcServerRegisterIf2(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, MgrEpv: CPointer<*>?, Flags: UInt, MaxCalls: UInt, MaxRpcSize: UInt, IfCallbackFn: CPointer<*>?): Int = proc(procs, 43, "RPCRT4.dll", "RpcServerRegisterIf2").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), address(MgrEpv), Flags.toInt(), MaxCalls.toInt(), MaxRpcSize.toInt(), address(IfCallbackFn))

fun RpcServerRegisterIf2(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, MgrEpv: CValuesRef<*>?, Flags: UInt, MaxCalls: UInt, MaxRpcSize: UInt, IfCallbackFn: CValuesRef<*>?): Int = memScoped { RpcServerRegisterIf2(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), MgrEpv?.getPointer(this), Flags, MaxCalls, MaxRpcSize, IfCallbackFn?.getPointer(this)) }

fun RpcServerRegisterIf3(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, MgrEpv: CPointer<*>?, Flags: UInt, MaxCalls: UInt, MaxRpcSize: UInt, IfCallback: CPointer<*>?, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 44, "RPCRT4.dll", "RpcServerRegisterIf3").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), address(MgrEpv), Flags.toInt(), MaxCalls.toInt(), MaxRpcSize.toInt(), address(IfCallback), address(SecurityDescriptor))

fun RpcServerRegisterIf3(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, MgrEpv: CValuesRef<*>?, Flags: UInt, MaxCalls: UInt, MaxRpcSize: UInt, IfCallback: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerRegisterIf3(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), MgrEpv?.getPointer(this), Flags, MaxCalls, MaxRpcSize, IfCallback?.getPointer(this), SecurityDescriptor?.getPointer(this)) }

fun RpcServerUnregisterIf(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, WaitForCallsToComplete: UInt): Int = proc(procs, 45, "RPCRT4.dll", "RpcServerUnregisterIf").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), WaitForCallsToComplete.toInt())

fun RpcServerUnregisterIf(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, WaitForCallsToComplete: UInt): Int = memScoped { RpcServerUnregisterIf(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), WaitForCallsToComplete) }

fun RpcServerUnregisterIfEx(IfSpec: CPointer<*>?, MgrTypeUuid: CPointer<*>?, RundownContextHandles: Int): Int = proc(procs, 46, "RPCRT4.dll", "RpcServerUnregisterIfEx").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(IfSpec), address(MgrTypeUuid), RundownContextHandles)

fun RpcServerUnregisterIfEx(IfSpec: CValuesRef<*>?, MgrTypeUuid: CValuesRef<*>?, RundownContextHandles: Int): Int = memScoped { RpcServerUnregisterIfEx(IfSpec?.getPointer(this), MgrTypeUuid?.getPointer(this), RundownContextHandles) }

fun RpcServerUseAllProtseqs(MaxCalls: UInt, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 47, "RPCRT4.dll", "RpcServerUseAllProtseqs").toCPointer<CFunction<(Int, Long) -> Int>>()!!(MaxCalls.toInt(), address(SecurityDescriptor))

fun RpcServerUseAllProtseqs(MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseAllProtseqs(MaxCalls, SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseAllProtseqsEx(MaxCalls: UInt, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 48, "RPCRT4.dll", "RpcServerUseAllProtseqsEx").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(MaxCalls.toInt(), address(SecurityDescriptor), address(Policy))

fun RpcServerUseAllProtseqsEx(MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseAllProtseqsEx(MaxCalls, SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseAllProtseqsIf(MaxCalls: UInt, IfSpec: CPointer<*>?, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 49, "RPCRT4.dll", "RpcServerUseAllProtseqsIf").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(MaxCalls.toInt(), address(IfSpec), address(SecurityDescriptor))

fun RpcServerUseAllProtseqsIf(MaxCalls: UInt, IfSpec: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseAllProtseqsIf(MaxCalls, IfSpec?.getPointer(this), SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseAllProtseqsIfEx(MaxCalls: UInt, IfSpec: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 50, "RPCRT4.dll", "RpcServerUseAllProtseqsIfEx").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(MaxCalls.toInt(), address(IfSpec), address(SecurityDescriptor), address(Policy))

fun RpcServerUseAllProtseqsIfEx(MaxCalls: UInt, IfSpec: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseAllProtseqsIfEx(MaxCalls, IfSpec?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseProtseqA(Protseq: CPointer<*>?, MaxCalls: UInt, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 51, "RPCRT4.dll", "RpcServerUseProtseqA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(SecurityDescriptor))

fun RpcServerUseProtseqA(Protseq: CValuesRef<*>?, MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqA(Protseq?.getPointer(this), MaxCalls, SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseProtseqExA(Protseq: CPointer<*>?, MaxCalls: UInt, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 52, "RPCRT4.dll", "RpcServerUseProtseqExA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(SecurityDescriptor), address(Policy))

fun RpcServerUseProtseqExA(Protseq: CValuesRef<*>?, MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqExA(Protseq?.getPointer(this), MaxCalls, SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseProtseqW(Protseq: CPointer<*>?, MaxCalls: UInt, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 53, "RPCRT4.dll", "RpcServerUseProtseqW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(SecurityDescriptor))

fun RpcServerUseProtseqW(Protseq: CValuesRef<*>?, MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqW(Protseq?.getPointer(this), MaxCalls, SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseProtseqExW(Protseq: CPointer<*>?, MaxCalls: UInt, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 54, "RPCRT4.dll", "RpcServerUseProtseqExW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(SecurityDescriptor), address(Policy))

fun RpcServerUseProtseqExW(Protseq: CValuesRef<*>?, MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqExW(Protseq?.getPointer(this), MaxCalls, SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseProtseqEpA(Protseq: CPointer<*>?, MaxCalls: UInt, Endpoint: CPointer<*>?, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 55, "RPCRT4.dll", "RpcServerUseProtseqEpA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(Endpoint), address(SecurityDescriptor))

fun RpcServerUseProtseqEpA(Protseq: CValuesRef<*>?, MaxCalls: UInt, Endpoint: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqEpA(Protseq?.getPointer(this), MaxCalls, Endpoint?.getPointer(this), SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseProtseqEpExA(Protseq: CPointer<*>?, MaxCalls: UInt, Endpoint: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 56, "RPCRT4.dll", "RpcServerUseProtseqEpExA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(Endpoint), address(SecurityDescriptor), address(Policy))

fun RpcServerUseProtseqEpExA(Protseq: CValuesRef<*>?, MaxCalls: UInt, Endpoint: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqEpExA(Protseq?.getPointer(this), MaxCalls, Endpoint?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseProtseqEpW(Protseq: CPointer<*>?, MaxCalls: UInt, Endpoint: CPointer<*>?, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 57, "RPCRT4.dll", "RpcServerUseProtseqEpW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(Endpoint), address(SecurityDescriptor))

fun RpcServerUseProtseqEpW(Protseq: CValuesRef<*>?, MaxCalls: UInt, Endpoint: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqEpW(Protseq?.getPointer(this), MaxCalls, Endpoint?.getPointer(this), SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseProtseqEpExW(Protseq: CPointer<*>?, MaxCalls: UInt, Endpoint: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 58, "RPCRT4.dll", "RpcServerUseProtseqEpExW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(Endpoint), address(SecurityDescriptor), address(Policy))

fun RpcServerUseProtseqEpExW(Protseq: CValuesRef<*>?, MaxCalls: UInt, Endpoint: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqEpExW(Protseq?.getPointer(this), MaxCalls, Endpoint?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseProtseqIfA(Protseq: CPointer<*>?, MaxCalls: UInt, IfSpec: CPointer<*>?, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 59, "RPCRT4.dll", "RpcServerUseProtseqIfA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(IfSpec), address(SecurityDescriptor))

fun RpcServerUseProtseqIfA(Protseq: CValuesRef<*>?, MaxCalls: UInt, IfSpec: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqIfA(Protseq?.getPointer(this), MaxCalls, IfSpec?.getPointer(this), SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseProtseqIfExA(Protseq: CPointer<*>?, MaxCalls: UInt, IfSpec: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 60, "RPCRT4.dll", "RpcServerUseProtseqIfExA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(IfSpec), address(SecurityDescriptor), address(Policy))

fun RpcServerUseProtseqIfExA(Protseq: CValuesRef<*>?, MaxCalls: UInt, IfSpec: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqIfExA(Protseq?.getPointer(this), MaxCalls, IfSpec?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerUseProtseqIfW(Protseq: CPointer<*>?, MaxCalls: UInt, IfSpec: CPointer<*>?, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 61, "RPCRT4.dll", "RpcServerUseProtseqIfW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(IfSpec), address(SecurityDescriptor))

fun RpcServerUseProtseqIfW(Protseq: CValuesRef<*>?, MaxCalls: UInt, IfSpec: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqIfW(Protseq?.getPointer(this), MaxCalls, IfSpec?.getPointer(this), SecurityDescriptor?.getPointer(this)) }

fun RpcServerUseProtseqIfExW(Protseq: CPointer<*>?, MaxCalls: UInt, IfSpec: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 62, "RPCRT4.dll", "RpcServerUseProtseqIfExW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Protseq), MaxCalls.toInt(), address(IfSpec), address(SecurityDescriptor), address(Policy))

fun RpcServerUseProtseqIfExW(Protseq: CValuesRef<*>?, MaxCalls: UInt, IfSpec: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { RpcServerUseProtseqIfExW(Protseq?.getPointer(this), MaxCalls, IfSpec?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun RpcServerYield(): Unit = proc(procs, 63, "RPCRT4.dll", "RpcServerYield").toCPointer<CFunction<() -> Unit>>()!!()

fun RpcMgmtStatsVectorFree(StatsVector: CPointer<*>?): Int = proc(procs, 64, "RPCRT4.dll", "RpcMgmtStatsVectorFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(StatsVector))

fun RpcMgmtStatsVectorFree(StatsVector: CValuesRef<*>?): Int = memScoped { RpcMgmtStatsVectorFree(StatsVector?.getPointer(this)) }

fun RpcMgmtInqStats(Binding: CPointer<*>?, Statistics: CPointer<*>?): Int = proc(procs, 65, "RPCRT4.dll", "RpcMgmtInqStats").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(Statistics))

fun RpcMgmtInqStats(Binding: CValuesRef<*>?, Statistics: CValuesRef<*>?): Int = memScoped { RpcMgmtInqStats(Binding?.getPointer(this), Statistics?.getPointer(this)) }

fun RpcMgmtIsServerListening(Binding: CPointer<*>?): Int = proc(procs, 66, "RPCRT4.dll", "RpcMgmtIsServerListening").toCPointer<CFunction<(Long) -> Int>>()!!(address(Binding))

fun RpcMgmtIsServerListening(Binding: CValuesRef<*>?): Int = memScoped { RpcMgmtIsServerListening(Binding?.getPointer(this)) }

fun RpcMgmtStopServerListening(Binding: CPointer<*>?): Int = proc(procs, 67, "RPCRT4.dll", "RpcMgmtStopServerListening").toCPointer<CFunction<(Long) -> Int>>()!!(address(Binding))

fun RpcMgmtStopServerListening(Binding: CValuesRef<*>?): Int = memScoped { RpcMgmtStopServerListening(Binding?.getPointer(this)) }

fun RpcMgmtWaitServerListen(): Int = proc(procs, 68, "RPCRT4.dll", "RpcMgmtWaitServerListen").toCPointer<CFunction<() -> Int>>()!!()

fun RpcMgmtSetServerStackSize(ThreadStackSize: UInt): Int = proc(procs, 69, "RPCRT4.dll", "RpcMgmtSetServerStackSize").toCPointer<CFunction<(Int) -> Int>>()!!(ThreadStackSize.toInt())

fun RpcSsDontSerializeContext(): Unit = proc(procs, 70, "RPCRT4.dll", "RpcSsDontSerializeContext").toCPointer<CFunction<() -> Unit>>()!!()

fun RpcMgmtEnableIdleCleanup(): Int = proc(procs, 71, "RPCRT4.dll", "RpcMgmtEnableIdleCleanup").toCPointer<CFunction<() -> Int>>()!!()

fun RpcMgmtInqIfIds(Binding: CPointer<*>?, IfIdVector: CPointer<*>?): Int = proc(procs, 72, "RPCRT4.dll", "RpcMgmtInqIfIds").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(IfIdVector))

fun RpcMgmtInqIfIds(Binding: CValuesRef<*>?, IfIdVector: CValuesRef<*>?): Int = memScoped { RpcMgmtInqIfIds(Binding?.getPointer(this), IfIdVector?.getPointer(this)) }

fun RpcIfIdVectorFree(IfIdVector: CPointer<*>?): Int = proc(procs, 73, "RPCNS4.dll", "RpcIfIdVectorFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(IfIdVector))

fun RpcIfIdVectorFree(IfIdVector: CValuesRef<*>?): Int = memScoped { RpcIfIdVectorFree(IfIdVector?.getPointer(this)) }

fun RpcMgmtInqServerPrincNameA(Binding: CPointer<*>?, AuthnSvc: UInt, ServerPrincName: CPointer<*>?): Int = proc(procs, 74, "RPCRT4.dll", "RpcMgmtInqServerPrincNameA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), AuthnSvc.toInt(), address(ServerPrincName))

fun RpcMgmtInqServerPrincNameA(Binding: CValuesRef<*>?, AuthnSvc: UInt, ServerPrincName: CValuesRef<*>?): Int = memScoped { RpcMgmtInqServerPrincNameA(Binding?.getPointer(this), AuthnSvc, ServerPrincName?.getPointer(this)) }

fun RpcMgmtInqServerPrincNameW(Binding: CPointer<*>?, AuthnSvc: UInt, ServerPrincName: CPointer<*>?): Int = proc(procs, 75, "RPCRT4.dll", "RpcMgmtInqServerPrincNameW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), AuthnSvc.toInt(), address(ServerPrincName))

fun RpcMgmtInqServerPrincNameW(Binding: CValuesRef<*>?, AuthnSvc: UInt, ServerPrincName: CValuesRef<*>?): Int = memScoped { RpcMgmtInqServerPrincNameW(Binding?.getPointer(this), AuthnSvc, ServerPrincName?.getPointer(this)) }

fun RpcServerInqDefaultPrincNameA(AuthnSvc: UInt, PrincName: CPointer<*>?): Int = proc(procs, 76, "RPCRT4.dll", "RpcServerInqDefaultPrincNameA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(AuthnSvc.toInt(), address(PrincName))

fun RpcServerInqDefaultPrincNameA(AuthnSvc: UInt, PrincName: CValuesRef<*>?): Int = memScoped { RpcServerInqDefaultPrincNameA(AuthnSvc, PrincName?.getPointer(this)) }

fun RpcServerInqDefaultPrincNameW(AuthnSvc: UInt, PrincName: CPointer<*>?): Int = proc(procs, 77, "RPCRT4.dll", "RpcServerInqDefaultPrincNameW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(AuthnSvc.toInt(), address(PrincName))

fun RpcServerInqDefaultPrincNameW(AuthnSvc: UInt, PrincName: CValuesRef<*>?): Int = memScoped { RpcServerInqDefaultPrincNameW(AuthnSvc, PrincName?.getPointer(this)) }

fun RpcEpResolveBinding(Binding: CPointer<*>?, IfSpec: CPointer<*>?): Int = proc(procs, 78, "RPCRT4.dll", "RpcEpResolveBinding").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(IfSpec))

fun RpcEpResolveBinding(Binding: CValuesRef<*>?, IfSpec: CValuesRef<*>?): Int = memScoped { RpcEpResolveBinding(Binding?.getPointer(this), IfSpec?.getPointer(this)) }

fun RpcNsBindingInqEntryNameA(Binding: CPointer<*>?, EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 79, "RPCRT4.dll", "RpcNsBindingInqEntryNameA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), EntryNameSyntax.toInt(), address(EntryName))

fun RpcNsBindingInqEntryNameA(Binding: CValuesRef<*>?, EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { RpcNsBindingInqEntryNameA(Binding?.getPointer(this), EntryNameSyntax, EntryName?.getPointer(this)) }

fun RpcNsBindingInqEntryNameW(Binding: CPointer<*>?, EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 80, "RPCRT4.dll", "RpcNsBindingInqEntryNameW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), EntryNameSyntax.toInt(), address(EntryName))

fun RpcNsBindingInqEntryNameW(Binding: CValuesRef<*>?, EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { RpcNsBindingInqEntryNameW(Binding?.getPointer(this), EntryNameSyntax, EntryName?.getPointer(this)) }

fun RpcBindingCreateA(Template: CPointer<*>?, Security: CPointer<*>?, Options: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 81, "RPCRT4.dll", "RpcBindingCreateA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Template), address(Security), address(Options), address(Binding))

fun RpcBindingCreateA(Template: CValuesRef<*>?, Security: CValuesRef<*>?, Options: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcBindingCreateA(Template?.getPointer(this), Security?.getPointer(this), Options?.getPointer(this), Binding?.getPointer(this)) }

fun RpcBindingCreateW(Template: CPointer<*>?, Security: CPointer<*>?, Options: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 82, "RPCRT4.dll", "RpcBindingCreateW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Template), address(Security), address(Options), address(Binding))

fun RpcBindingCreateW(Template: CValuesRef<*>?, Security: CValuesRef<*>?, Options: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcBindingCreateW(Template?.getPointer(this), Security?.getPointer(this), Options?.getPointer(this), Binding?.getPointer(this)) }

fun RpcServerInqBindingHandle(Binding: CPointer<*>?): Int = proc(procs, 83, "RPCRT4.dll", "RpcServerInqBindingHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(Binding))

fun RpcServerInqBindingHandle(Binding: CValuesRef<*>?): Int = memScoped { RpcServerInqBindingHandle(Binding?.getPointer(this)) }

fun RpcImpersonateClient(BindingHandle: CPointer<*>?): Int = proc(procs, 84, "RPCRT4.dll", "RpcImpersonateClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingHandle))

fun RpcImpersonateClient(BindingHandle: CValuesRef<*>?): Int = memScoped { RpcImpersonateClient(BindingHandle?.getPointer(this)) }

fun RpcImpersonateClient2(BindingHandle: CPointer<*>?): Int = proc(procs, 85, "RPCRT4.dll", "RpcImpersonateClient2").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingHandle))

fun RpcImpersonateClient2(BindingHandle: CValuesRef<*>?): Int = memScoped { RpcImpersonateClient2(BindingHandle?.getPointer(this)) }

fun RpcRevertToSelfEx(BindingHandle: CPointer<*>?): Int = proc(procs, 86, "RPCRT4.dll", "RpcRevertToSelfEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingHandle))

fun RpcRevertToSelfEx(BindingHandle: CValuesRef<*>?): Int = memScoped { RpcRevertToSelfEx(BindingHandle?.getPointer(this)) }

fun RpcRevertToSelf(): Int = proc(procs, 87, "RPCRT4.dll", "RpcRevertToSelf").toCPointer<CFunction<() -> Int>>()!!()

fun RpcImpersonateClientContainer(BindingHandle: CPointer<*>?): Int = proc(procs, 88, "RPCRT4.dll", "RpcImpersonateClientContainer").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingHandle))

fun RpcImpersonateClientContainer(BindingHandle: CValuesRef<*>?): Int = memScoped { RpcImpersonateClientContainer(BindingHandle?.getPointer(this)) }

fun RpcRevertContainerImpersonation(): Int = proc(procs, 89, "RPCRT4.dll", "RpcRevertContainerImpersonation").toCPointer<CFunction<() -> Int>>()!!()

fun RpcBindingInqAuthClientA(ClientBinding: CPointer<*>?, Privs: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthzSvc: CPointer<*>?): Int = proc(procs, 90, "RPCRT4.dll", "RpcBindingInqAuthClientA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ClientBinding), address(Privs), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthzSvc))

fun RpcBindingInqAuthClientA(ClientBinding: CValuesRef<*>?, Privs: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?): Int = memScoped { RpcBindingInqAuthClientA(ClientBinding?.getPointer(this), Privs?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthzSvc?.getPointer(this)) }

fun RpcBindingInqAuthClientW(ClientBinding: CPointer<*>?, Privs: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthzSvc: CPointer<*>?): Int = proc(procs, 91, "RPCRT4.dll", "RpcBindingInqAuthClientW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ClientBinding), address(Privs), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthzSvc))

fun RpcBindingInqAuthClientW(ClientBinding: CValuesRef<*>?, Privs: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?): Int = memScoped { RpcBindingInqAuthClientW(ClientBinding?.getPointer(this), Privs?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthzSvc?.getPointer(this)) }

fun RpcBindingInqAuthClientExA(ClientBinding: CPointer<*>?, Privs: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthzSvc: CPointer<*>?, Flags: UInt): Int = proc(procs, 92, "RPCRT4.dll", "RpcBindingInqAuthClientExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(ClientBinding), address(Privs), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthzSvc), Flags.toInt())

fun RpcBindingInqAuthClientExA(ClientBinding: CValuesRef<*>?, Privs: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?, Flags: UInt): Int = memScoped { RpcBindingInqAuthClientExA(ClientBinding?.getPointer(this), Privs?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthzSvc?.getPointer(this), Flags) }

fun RpcBindingInqAuthClientExW(ClientBinding: CPointer<*>?, Privs: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthzSvc: CPointer<*>?, Flags: UInt): Int = proc(procs, 93, "RPCRT4.dll", "RpcBindingInqAuthClientExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(ClientBinding), address(Privs), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthzSvc), Flags.toInt())

fun RpcBindingInqAuthClientExW(ClientBinding: CValuesRef<*>?, Privs: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?, Flags: UInt): Int = memScoped { RpcBindingInqAuthClientExW(ClientBinding?.getPointer(this), Privs?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthzSvc?.getPointer(this), Flags) }

fun RpcBindingInqAuthInfoA(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthIdentity: CPointer<*>?, AuthzSvc: CPointer<*>?): Int = proc(procs, 94, "RPCRT4.dll", "RpcBindingInqAuthInfoA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(Binding), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthIdentity), address(AuthzSvc))

fun RpcBindingInqAuthInfoA(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?): Int = memScoped { RpcBindingInqAuthInfoA(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthIdentity?.getPointer(this), AuthzSvc?.getPointer(this)) }

fun RpcBindingInqAuthInfoW(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthIdentity: CPointer<*>?, AuthzSvc: CPointer<*>?): Int = proc(procs, 95, "RPCRT4.dll", "RpcBindingInqAuthInfoW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(Binding), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthIdentity), address(AuthzSvc))

fun RpcBindingInqAuthInfoW(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?): Int = memScoped { RpcBindingInqAuthInfoW(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthIdentity?.getPointer(this), AuthzSvc?.getPointer(this)) }

fun RpcBindingSetAuthInfoA(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CPointer<*>?, AuthzSvc: UInt): Int = proc(procs, 96, "RPCRT4.dll", "RpcBindingSetAuthInfoA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(Binding), address(ServerPrincName), AuthnLevel.toInt(), AuthnSvc.toInt(), address(AuthIdentity), AuthzSvc.toInt())

fun RpcBindingSetAuthInfoA(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CValuesRef<*>?, AuthzSvc: UInt): Int = memScoped { RpcBindingSetAuthInfoA(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel, AuthnSvc, AuthIdentity?.getPointer(this), AuthzSvc) }

fun RpcBindingSetAuthInfoExA(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CPointer<*>?, AuthzSvc: UInt, SecurityQos: CPointer<*>?): Int = proc(procs, 97, "RPCRT4.dll", "RpcBindingSetAuthInfoExA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(Binding), address(ServerPrincName), AuthnLevel.toInt(), AuthnSvc.toInt(), address(AuthIdentity), AuthzSvc.toInt(), address(SecurityQos))

fun RpcBindingSetAuthInfoExA(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CValuesRef<*>?, AuthzSvc: UInt, SecurityQos: CValuesRef<*>?): Int = memScoped { RpcBindingSetAuthInfoExA(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel, AuthnSvc, AuthIdentity?.getPointer(this), AuthzSvc, SecurityQos?.getPointer(this)) }

fun RpcBindingSetAuthInfoW(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CPointer<*>?, AuthzSvc: UInt): Int = proc(procs, 98, "RPCRT4.dll", "RpcBindingSetAuthInfoW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(Binding), address(ServerPrincName), AuthnLevel.toInt(), AuthnSvc.toInt(), address(AuthIdentity), AuthzSvc.toInt())

fun RpcBindingSetAuthInfoW(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CValuesRef<*>?, AuthzSvc: UInt): Int = memScoped { RpcBindingSetAuthInfoW(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel, AuthnSvc, AuthIdentity?.getPointer(this), AuthzSvc) }

fun RpcBindingSetAuthInfoExW(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CPointer<*>?, AuthzSvc: UInt, SecurityQOS: CPointer<*>?): Int = proc(procs, 99, "RPCRT4.dll", "RpcBindingSetAuthInfoExW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(Binding), address(ServerPrincName), AuthnLevel.toInt(), AuthnSvc.toInt(), address(AuthIdentity), AuthzSvc.toInt(), address(SecurityQOS))

fun RpcBindingSetAuthInfoExW(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: UInt, AuthnSvc: UInt, AuthIdentity: CValuesRef<*>?, AuthzSvc: UInt, SecurityQOS: CValuesRef<*>?): Int = memScoped { RpcBindingSetAuthInfoExW(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel, AuthnSvc, AuthIdentity?.getPointer(this), AuthzSvc, SecurityQOS?.getPointer(this)) }

fun RpcBindingInqAuthInfoExA(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthIdentity: CPointer<*>?, AuthzSvc: CPointer<*>?, RpcQosVersion: UInt, SecurityQOS: CPointer<*>?): Int = proc(procs, 100, "RPCRT4.dll", "RpcBindingInqAuthInfoExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(Binding), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthIdentity), address(AuthzSvc), RpcQosVersion.toInt(), address(SecurityQOS))

fun RpcBindingInqAuthInfoExA(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?, RpcQosVersion: UInt, SecurityQOS: CValuesRef<*>?): Int = memScoped { RpcBindingInqAuthInfoExA(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthIdentity?.getPointer(this), AuthzSvc?.getPointer(this), RpcQosVersion, SecurityQOS?.getPointer(this)) }

fun RpcBindingInqAuthInfoExW(Binding: CPointer<*>?, ServerPrincName: CPointer<*>?, AuthnLevel: CPointer<*>?, AuthnSvc: CPointer<*>?, AuthIdentity: CPointer<*>?, AuthzSvc: CPointer<*>?, RpcQosVersion: UInt, SecurityQOS: CPointer<*>?): Int = proc(procs, 101, "RPCRT4.dll", "RpcBindingInqAuthInfoExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(Binding), address(ServerPrincName), address(AuthnLevel), address(AuthnSvc), address(AuthIdentity), address(AuthzSvc), RpcQosVersion.toInt(), address(SecurityQOS))

fun RpcBindingInqAuthInfoExW(Binding: CValuesRef<*>?, ServerPrincName: CValuesRef<*>?, AuthnLevel: CValuesRef<*>?, AuthnSvc: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, AuthzSvc: CValuesRef<*>?, RpcQosVersion: UInt, SecurityQOS: CValuesRef<*>?): Int = memScoped { RpcBindingInqAuthInfoExW(Binding?.getPointer(this), ServerPrincName?.getPointer(this), AuthnLevel?.getPointer(this), AuthnSvc?.getPointer(this), AuthIdentity?.getPointer(this), AuthzSvc?.getPointer(this), RpcQosVersion, SecurityQOS?.getPointer(this)) }

fun RpcServerCompleteSecurityCallback(BindingHandle: CPointer<*>?, Status: Int): Int = proc(procs, 102, "RPCRT4.dll", "RpcServerCompleteSecurityCallback").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(BindingHandle), Status)

fun RpcServerCompleteSecurityCallback(BindingHandle: CValuesRef<*>?, Status: Int): Int = memScoped { RpcServerCompleteSecurityCallback(BindingHandle?.getPointer(this), Status) }

fun RpcServerRegisterAuthInfoA(ServerPrincName: CPointer<*>?, AuthnSvc: UInt, GetKeyFn: CPointer<*>?, Arg: CPointer<*>?): Int = proc(procs, 103, "RPCRT4.dll", "RpcServerRegisterAuthInfoA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerPrincName), AuthnSvc.toInt(), address(GetKeyFn), address(Arg))

fun RpcServerRegisterAuthInfoA(ServerPrincName: CValuesRef<*>?, AuthnSvc: UInt, GetKeyFn: CValuesRef<*>?, Arg: CValuesRef<*>?): Int = memScoped { RpcServerRegisterAuthInfoA(ServerPrincName?.getPointer(this), AuthnSvc, GetKeyFn?.getPointer(this), Arg?.getPointer(this)) }

fun RpcServerRegisterAuthInfoW(ServerPrincName: CPointer<*>?, AuthnSvc: UInt, GetKeyFn: CPointer<*>?, Arg: CPointer<*>?): Int = proc(procs, 104, "RPCRT4.dll", "RpcServerRegisterAuthInfoW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerPrincName), AuthnSvc.toInt(), address(GetKeyFn), address(Arg))

fun RpcServerRegisterAuthInfoW(ServerPrincName: CValuesRef<*>?, AuthnSvc: UInt, GetKeyFn: CValuesRef<*>?, Arg: CValuesRef<*>?): Int = memScoped { RpcServerRegisterAuthInfoW(ServerPrincName?.getPointer(this), AuthnSvc, GetKeyFn?.getPointer(this), Arg?.getPointer(this)) }

fun RpcBindingServerFromClient(ClientBinding: CPointer<*>?, ServerBinding: CPointer<*>?): Int = proc(procs, 105, "RPCRT4.dll", "RpcBindingServerFromClient").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ClientBinding), address(ServerBinding))

fun RpcBindingServerFromClient(ClientBinding: CValuesRef<*>?, ServerBinding: CValuesRef<*>?): Int = memScoped { RpcBindingServerFromClient(ClientBinding?.getPointer(this), ServerBinding?.getPointer(this)) }

fun RpcRaiseException(exception: Int): Unit = proc(procs, 106, "RPCRT4.dll", "RpcRaiseException").toCPointer<CFunction<(Int) -> Unit>>()!!(exception)

fun RpcTestCancel(): Int = proc(procs, 107, "RPCRT4.dll", "RpcTestCancel").toCPointer<CFunction<() -> Int>>()!!()

fun RpcServerTestCancel(BindingHandle: CPointer<*>?): Int = proc(procs, 108, "RPCRT4.dll", "RpcServerTestCancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(BindingHandle))

fun RpcServerTestCancel(BindingHandle: CValuesRef<*>?): Int = memScoped { RpcServerTestCancel(BindingHandle?.getPointer(this)) }

fun RpcCancelThread(Thread: CPointer<*>?): Int = proc(procs, 109, "RPCRT4.dll", "RpcCancelThread").toCPointer<CFunction<(Long) -> Int>>()!!(address(Thread))

fun RpcCancelThread(Thread: CValuesRef<*>?): Int = memScoped { RpcCancelThread(Thread?.getPointer(this)) }

fun RpcCancelThreadEx(Thread: CPointer<*>?, Timeout: Int): Int = proc(procs, 110, "RPCRT4.dll", "RpcCancelThreadEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Thread), Timeout)

fun RpcCancelThreadEx(Thread: CValuesRef<*>?, Timeout: Int): Int = memScoped { RpcCancelThreadEx(Thread?.getPointer(this), Timeout) }

fun UuidCreate(Uuid: CPointer<*>?): Int = proc(procs, 111, "RPCRT4.dll", "UuidCreate").toCPointer<CFunction<(Long) -> Int>>()!!(address(Uuid))

fun UuidCreate(Uuid: CValuesRef<*>?): Int = memScoped { UuidCreate(Uuid?.getPointer(this)) }

fun UuidCreateSequential(Uuid: CPointer<*>?): Int = proc(procs, 112, "RPCRT4.dll", "UuidCreateSequential").toCPointer<CFunction<(Long) -> Int>>()!!(address(Uuid))

fun UuidCreateSequential(Uuid: CValuesRef<*>?): Int = memScoped { UuidCreateSequential(Uuid?.getPointer(this)) }

fun UuidToStringA(Uuid: CPointer<*>?, StringUuid: CPointer<*>?): Int = proc(procs, 113, "RPCRT4.dll", "UuidToStringA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Uuid), address(StringUuid))

fun UuidToStringA(Uuid: CValuesRef<*>?, StringUuid: CValuesRef<*>?): Int = memScoped { UuidToStringA(Uuid?.getPointer(this), StringUuid?.getPointer(this)) }

fun UuidFromStringA(StringUuid: CPointer<*>?, Uuid: CPointer<*>?): Int = proc(procs, 114, "RPCRT4.dll", "UuidFromStringA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(StringUuid), address(Uuid))

fun UuidFromStringA(StringUuid: CValuesRef<*>?, Uuid: CValuesRef<*>?): Int = memScoped { UuidFromStringA(StringUuid?.getPointer(this), Uuid?.getPointer(this)) }

fun UuidToStringW(Uuid: CPointer<*>?, StringUuid: CPointer<*>?): Int = proc(procs, 115, "RPCRT4.dll", "UuidToStringW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Uuid), address(StringUuid))

fun UuidToStringW(Uuid: CValuesRef<*>?, StringUuid: CValuesRef<*>?): Int = memScoped { UuidToStringW(Uuid?.getPointer(this), StringUuid?.getPointer(this)) }

fun UuidFromStringW(StringUuid: CPointer<*>?, Uuid: CPointer<*>?): Int = proc(procs, 116, "RPCRT4.dll", "UuidFromStringW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(StringUuid), address(Uuid))

fun UuidFromStringW(StringUuid: CValuesRef<*>?, Uuid: CValuesRef<*>?): Int = memScoped { UuidFromStringW(StringUuid?.getPointer(this), Uuid?.getPointer(this)) }

fun UuidCompare(Uuid1: CPointer<*>?, Uuid2: CPointer<*>?, Status: CPointer<*>?): Int = proc(procs, 117, "RPCRT4.dll", "UuidCompare").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Uuid1), address(Uuid2), address(Status))

fun UuidCompare(Uuid1: CValuesRef<*>?, Uuid2: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { UuidCompare(Uuid1?.getPointer(this), Uuid2?.getPointer(this), Status?.getPointer(this)) }

fun UuidCreateNil(NilUuid: CPointer<*>?): Int = proc(procs, 118, "RPCRT4.dll", "UuidCreateNil").toCPointer<CFunction<(Long) -> Int>>()!!(address(NilUuid))

fun UuidCreateNil(NilUuid: CValuesRef<*>?): Int = memScoped { UuidCreateNil(NilUuid?.getPointer(this)) }

fun UuidEqual(Uuid1: CPointer<*>?, Uuid2: CPointer<*>?, Status: CPointer<*>?): Int = proc(procs, 119, "RPCRT4.dll", "UuidEqual").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Uuid1), address(Uuid2), address(Status))

fun UuidEqual(Uuid1: CValuesRef<*>?, Uuid2: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { UuidEqual(Uuid1?.getPointer(this), Uuid2?.getPointer(this), Status?.getPointer(this)) }

fun UuidHash(Uuid: CPointer<*>?, Status: CPointer<*>?): UShort = proc(procs, 120, "RPCRT4.dll", "UuidHash").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Uuid), address(Status)).toUShort()

fun UuidHash(Uuid: CValuesRef<*>?, Status: CValuesRef<*>?): UShort = memScoped { UuidHash(Uuid?.getPointer(this), Status?.getPointer(this)) }

fun UuidIsNil(Uuid: CPointer<*>?, Status: CPointer<*>?): Int = proc(procs, 121, "RPCRT4.dll", "UuidIsNil").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Uuid), address(Status))

fun UuidIsNil(Uuid: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { UuidIsNil(Uuid?.getPointer(this), Status?.getPointer(this)) }

fun RpcEpRegisterNoReplaceA(IfSpec: CPointer<*>?, BindingVector: CPointer<*>?, UuidVector: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 122, "RPCRT4.dll", "RpcEpRegisterNoReplaceA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(IfSpec), address(BindingVector), address(UuidVector), address(Annotation))

fun RpcEpRegisterNoReplaceA(IfSpec: CValuesRef<*>?, BindingVector: CValuesRef<*>?, UuidVector: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcEpRegisterNoReplaceA(IfSpec?.getPointer(this), BindingVector?.getPointer(this), UuidVector?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcEpRegisterNoReplaceW(IfSpec: CPointer<*>?, BindingVector: CPointer<*>?, UuidVector: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 123, "RPCRT4.dll", "RpcEpRegisterNoReplaceW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(IfSpec), address(BindingVector), address(UuidVector), address(Annotation))

fun RpcEpRegisterNoReplaceW(IfSpec: CValuesRef<*>?, BindingVector: CValuesRef<*>?, UuidVector: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcEpRegisterNoReplaceW(IfSpec?.getPointer(this), BindingVector?.getPointer(this), UuidVector?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcEpRegisterA(IfSpec: CPointer<*>?, BindingVector: CPointer<*>?, UuidVector: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 124, "RPCRT4.dll", "RpcEpRegisterA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(IfSpec), address(BindingVector), address(UuidVector), address(Annotation))

fun RpcEpRegisterA(IfSpec: CValuesRef<*>?, BindingVector: CValuesRef<*>?, UuidVector: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcEpRegisterA(IfSpec?.getPointer(this), BindingVector?.getPointer(this), UuidVector?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcEpRegisterW(IfSpec: CPointer<*>?, BindingVector: CPointer<*>?, UuidVector: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 125, "RPCRT4.dll", "RpcEpRegisterW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(IfSpec), address(BindingVector), address(UuidVector), address(Annotation))

fun RpcEpRegisterW(IfSpec: CValuesRef<*>?, BindingVector: CValuesRef<*>?, UuidVector: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcEpRegisterW(IfSpec?.getPointer(this), BindingVector?.getPointer(this), UuidVector?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcEpUnregister(IfSpec: CPointer<*>?, BindingVector: CPointer<*>?, UuidVector: CPointer<*>?): Int = proc(procs, 126, "RPCRT4.dll", "RpcEpUnregister").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(IfSpec), address(BindingVector), address(UuidVector))

fun RpcEpUnregister(IfSpec: CValuesRef<*>?, BindingVector: CValuesRef<*>?, UuidVector: CValuesRef<*>?): Int = memScoped { RpcEpUnregister(IfSpec?.getPointer(this), BindingVector?.getPointer(this), UuidVector?.getPointer(this)) }

fun DceErrorInqTextA(RpcStatus: Int, ErrorText: CPointer<*>?): Int = proc(procs, 127, "RPCRT4.dll", "DceErrorInqTextA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(RpcStatus, address(ErrorText))

fun DceErrorInqTextA(RpcStatus: Int, ErrorText: CValuesRef<*>?): Int = memScoped { DceErrorInqTextA(RpcStatus, ErrorText?.getPointer(this)) }

fun DceErrorInqTextW(RpcStatus: Int, ErrorText: CPointer<*>?): Int = proc(procs, 128, "RPCRT4.dll", "DceErrorInqTextW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(RpcStatus, address(ErrorText))

fun DceErrorInqTextW(RpcStatus: Int, ErrorText: CValuesRef<*>?): Int = memScoped { DceErrorInqTextW(RpcStatus, ErrorText?.getPointer(this)) }

fun RpcMgmtEpEltInqBegin(EpBinding: CPointer<*>?, InquiryType: UInt, IfId: CPointer<*>?, VersOption: UInt, ObjectUuid: CPointer<*>?, InquiryContext: CPointer<*>?): Int = proc(procs, 129, "RPCRT4.dll", "RpcMgmtEpEltInqBegin").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(EpBinding), InquiryType.toInt(), address(IfId), VersOption.toInt(), address(ObjectUuid), address(InquiryContext))

fun RpcMgmtEpEltInqBegin(EpBinding: CValuesRef<*>?, InquiryType: UInt, IfId: CValuesRef<*>?, VersOption: UInt, ObjectUuid: CValuesRef<*>?, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcMgmtEpEltInqBegin(EpBinding?.getPointer(this), InquiryType, IfId?.getPointer(this), VersOption, ObjectUuid?.getPointer(this), InquiryContext?.getPointer(this)) }

fun RpcMgmtEpEltInqDone(InquiryContext: CPointer<*>?): Int = proc(procs, 130, "RPCRT4.dll", "RpcMgmtEpEltInqDone").toCPointer<CFunction<(Long) -> Int>>()!!(address(InquiryContext))

fun RpcMgmtEpEltInqDone(InquiryContext: CValuesRef<*>?): Int = memScoped { RpcMgmtEpEltInqDone(InquiryContext?.getPointer(this)) }

fun RpcMgmtEpEltInqNextA(InquiryContext: CPointer<*>?, IfId: CPointer<*>?, Binding: CPointer<*>?, ObjectUuid: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 131, "RPCRT4.dll", "RpcMgmtEpEltInqNextA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(InquiryContext), address(IfId), address(Binding), address(ObjectUuid), address(Annotation))

fun RpcMgmtEpEltInqNextA(InquiryContext: CValuesRef<*>?, IfId: CValuesRef<*>?, Binding: CValuesRef<*>?, ObjectUuid: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcMgmtEpEltInqNextA(InquiryContext?.getPointer(this), IfId?.getPointer(this), Binding?.getPointer(this), ObjectUuid?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcMgmtEpEltInqNextW(InquiryContext: CPointer<*>?, IfId: CPointer<*>?, Binding: CPointer<*>?, ObjectUuid: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 132, "RPCRT4.dll", "RpcMgmtEpEltInqNextW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(InquiryContext), address(IfId), address(Binding), address(ObjectUuid), address(Annotation))

fun RpcMgmtEpEltInqNextW(InquiryContext: CValuesRef<*>?, IfId: CValuesRef<*>?, Binding: CValuesRef<*>?, ObjectUuid: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcMgmtEpEltInqNextW(InquiryContext?.getPointer(this), IfId?.getPointer(this), Binding?.getPointer(this), ObjectUuid?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcMgmtEpUnregister(EpBinding: CPointer<*>?, IfId: CPointer<*>?, Binding: CPointer<*>?, ObjectUuid: CPointer<*>?): Int = proc(procs, 133, "RPCRT4.dll", "RpcMgmtEpUnregister").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(EpBinding), address(IfId), address(Binding), address(ObjectUuid))

fun RpcMgmtEpUnregister(EpBinding: CValuesRef<*>?, IfId: CValuesRef<*>?, Binding: CValuesRef<*>?, ObjectUuid: CValuesRef<*>?): Int = memScoped { RpcMgmtEpUnregister(EpBinding?.getPointer(this), IfId?.getPointer(this), Binding?.getPointer(this), ObjectUuid?.getPointer(this)) }

fun RpcMgmtSetAuthorizationFn(AuthorizationFn: CPointer<*>?): Int = proc(procs, 134, "RPCRT4.dll", "RpcMgmtSetAuthorizationFn").toCPointer<CFunction<(Long) -> Int>>()!!(address(AuthorizationFn))

fun RpcMgmtSetAuthorizationFn(AuthorizationFn: CValuesRef<*>?): Int = memScoped { RpcMgmtSetAuthorizationFn(AuthorizationFn?.getPointer(this)) }

fun RpcExceptionFilter(ExceptionCode: UInt): Int = proc(procs, 135, "RPCRT4.dll", "RpcExceptionFilter").toCPointer<CFunction<(Int) -> Int>>()!!(ExceptionCode.toInt())

fun RpcServerInterfaceGroupCreateW(Interfaces: CPointer<*>?, NumIfs: UInt, Endpoints: CPointer<*>?, NumEndpoints: UInt, IdlePeriod: UInt, IdleCallbackFn: CPointer<*>?, IdleCallbackContext: CPointer<*>?, IfGroup: CPointer<*>?): Int = proc(procs, 136, "RPCRT4.dll", "RpcServerInterfaceGroupCreateW").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(Interfaces), NumIfs.toInt(), address(Endpoints), NumEndpoints.toInt(), IdlePeriod.toInt(), address(IdleCallbackFn), address(IdleCallbackContext), address(IfGroup))

fun RpcServerInterfaceGroupCreateW(Interfaces: CValuesRef<*>?, NumIfs: UInt, Endpoints: CValuesRef<*>?, NumEndpoints: UInt, IdlePeriod: UInt, IdleCallbackFn: CValuesRef<*>?, IdleCallbackContext: CValuesRef<*>?, IfGroup: CValuesRef<*>?): Int = memScoped { RpcServerInterfaceGroupCreateW(Interfaces?.getPointer(this), NumIfs, Endpoints?.getPointer(this), NumEndpoints, IdlePeriod, IdleCallbackFn?.getPointer(this), IdleCallbackContext?.getPointer(this), IfGroup?.getPointer(this)) }

fun RpcServerInterfaceGroupCreateA(Interfaces: CPointer<*>?, NumIfs: UInt, Endpoints: CPointer<*>?, NumEndpoints: UInt, IdlePeriod: UInt, IdleCallbackFn: CPointer<*>?, IdleCallbackContext: CPointer<*>?, IfGroup: CPointer<*>?): Int = proc(procs, 137, "RPCRT4.dll", "RpcServerInterfaceGroupCreateA").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(Interfaces), NumIfs.toInt(), address(Endpoints), NumEndpoints.toInt(), IdlePeriod.toInt(), address(IdleCallbackFn), address(IdleCallbackContext), address(IfGroup))

fun RpcServerInterfaceGroupCreateA(Interfaces: CValuesRef<*>?, NumIfs: UInt, Endpoints: CValuesRef<*>?, NumEndpoints: UInt, IdlePeriod: UInt, IdleCallbackFn: CValuesRef<*>?, IdleCallbackContext: CValuesRef<*>?, IfGroup: CValuesRef<*>?): Int = memScoped { RpcServerInterfaceGroupCreateA(Interfaces?.getPointer(this), NumIfs, Endpoints?.getPointer(this), NumEndpoints, IdlePeriod, IdleCallbackFn?.getPointer(this), IdleCallbackContext?.getPointer(this), IfGroup?.getPointer(this)) }

fun RpcServerInterfaceGroupClose(IfGroup: CPointer<*>?): Int = proc(procs, 138, "RPCRT4.dll", "RpcServerInterfaceGroupClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(IfGroup))

fun RpcServerInterfaceGroupClose(IfGroup: CValuesRef<*>?): Int = memScoped { RpcServerInterfaceGroupClose(IfGroup?.getPointer(this)) }

fun RpcServerInterfaceGroupActivate(IfGroup: CPointer<*>?): Int = proc(procs, 139, "RPCRT4.dll", "RpcServerInterfaceGroupActivate").toCPointer<CFunction<(Long) -> Int>>()!!(address(IfGroup))

fun RpcServerInterfaceGroupActivate(IfGroup: CValuesRef<*>?): Int = memScoped { RpcServerInterfaceGroupActivate(IfGroup?.getPointer(this)) }

fun RpcServerInterfaceGroupDeactivate(IfGroup: CPointer<*>?, ForceDeactivation: UInt): Int = proc(procs, 140, "RPCRT4.dll", "RpcServerInterfaceGroupDeactivate").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(IfGroup), ForceDeactivation.toInt())

fun RpcServerInterfaceGroupDeactivate(IfGroup: CValuesRef<*>?, ForceDeactivation: UInt): Int = memScoped { RpcServerInterfaceGroupDeactivate(IfGroup?.getPointer(this), ForceDeactivation) }

fun RpcServerInterfaceGroupInqBindings(IfGroup: CPointer<*>?, BindingVector: CPointer<*>?): Int = proc(procs, 141, "RPCRT4.dll", "RpcServerInterfaceGroupInqBindings").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(IfGroup), address(BindingVector))

fun RpcServerInterfaceGroupInqBindings(IfGroup: CValuesRef<*>?, BindingVector: CValuesRef<*>?): Int = memScoped { RpcServerInterfaceGroupInqBindings(IfGroup?.getPointer(this), BindingVector?.getPointer(this)) }

fun I_RpcNegotiateTransferSyntax(Message: CPointer<*>?): Int = proc(procs, 142, "RPCRT4.dll", "I_RpcNegotiateTransferSyntax").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcNegotiateTransferSyntax(Message: CValuesRef<*>?): Int = memScoped { I_RpcNegotiateTransferSyntax(Message?.getPointer(this)) }

fun I_RpcGetBuffer(Message: CPointer<*>?): Int = proc(procs, 143, "RPCRT4.dll", "I_RpcGetBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcGetBuffer(Message: CValuesRef<*>?): Int = memScoped { I_RpcGetBuffer(Message?.getPointer(this)) }

fun I_RpcGetBufferWithObject(Message: CPointer<*>?, ObjectUuid: CPointer<*>?): Int = proc(procs, 144, "RPCRT4.dll", "I_RpcGetBufferWithObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Message), address(ObjectUuid))

fun I_RpcGetBufferWithObject(Message: CValuesRef<*>?, ObjectUuid: CValuesRef<*>?): Int = memScoped { I_RpcGetBufferWithObject(Message?.getPointer(this), ObjectUuid?.getPointer(this)) }

fun I_RpcSendReceive(Message: CPointer<*>?): Int = proc(procs, 145, "RPCRT4.dll", "I_RpcSendReceive").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcSendReceive(Message: CValuesRef<*>?): Int = memScoped { I_RpcSendReceive(Message?.getPointer(this)) }

fun I_RpcFreeBuffer(Message: CPointer<*>?): Int = proc(procs, 146, "RPCRT4.dll", "I_RpcFreeBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcFreeBuffer(Message: CValuesRef<*>?): Int = memScoped { I_RpcFreeBuffer(Message?.getPointer(this)) }

fun I_RpcSend(Message: CPointer<*>?): Int = proc(procs, 147, "RPCRT4.dll", "I_RpcSend").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcSend(Message: CValuesRef<*>?): Int = memScoped { I_RpcSend(Message?.getPointer(this)) }

fun I_RpcReceive(Message: CPointer<*>?, Size: UInt): Int = proc(procs, 148, "RPCRT4.dll", "I_RpcReceive").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Message), Size.toInt())

fun I_RpcReceive(Message: CValuesRef<*>?, Size: UInt): Int = memScoped { I_RpcReceive(Message?.getPointer(this), Size) }

fun I_RpcFreePipeBuffer(Message: CPointer<*>?): Int = proc(procs, 149, "RPCRT4.dll", "I_RpcFreePipeBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcFreePipeBuffer(Message: CValuesRef<*>?): Int = memScoped { I_RpcFreePipeBuffer(Message?.getPointer(this)) }

fun I_RpcReallocPipeBuffer(Message: CPointer<*>?, NewSize: UInt): Int = proc(procs, 150, "RPCRT4.dll", "I_RpcReallocPipeBuffer").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Message), NewSize.toInt())

fun I_RpcReallocPipeBuffer(Message: CValuesRef<*>?, NewSize: UInt): Int = memScoped { I_RpcReallocPipeBuffer(Message?.getPointer(this), NewSize) }

fun I_RpcRequestMutex(Mutex: CPointer<*>?): Unit = proc(procs, 151, "RPCRT4.dll", "I_RpcRequestMutex").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Mutex))

fun I_RpcRequestMutex(Mutex: CValuesRef<*>?): Unit = memScoped { I_RpcRequestMutex(Mutex?.getPointer(this)) }

fun I_RpcClearMutex(Mutex: CPointer<*>?): Unit = proc(procs, 152, "RPCRT4.dll", "I_RpcClearMutex").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Mutex))

fun I_RpcClearMutex(Mutex: CValuesRef<*>?): Unit = memScoped { I_RpcClearMutex(Mutex?.getPointer(this)) }

fun I_RpcDeleteMutex(Mutex: CPointer<*>?): Unit = proc(procs, 153, "RPCRT4.dll", "I_RpcDeleteMutex").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Mutex))

fun I_RpcDeleteMutex(Mutex: CValuesRef<*>?): Unit = memScoped { I_RpcDeleteMutex(Mutex?.getPointer(this)) }

fun I_RpcAllocate(Size: UInt): COpaquePointer? = proc(procs, 154, "RPCRT4.dll", "I_RpcAllocate").toCPointer<CFunction<(Int) -> Long>>()!!(Size.toInt()).toCPointer<COpaque>()

fun I_RpcFree(Object: CPointer<*>?): Unit = proc(procs, 155, "RPCRT4.dll", "I_RpcFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Object))

fun I_RpcFree(Object: CValuesRef<*>?): Unit = memScoped { I_RpcFree(Object?.getPointer(this)) }

fun I_RpcPauseExecution(Milliseconds: UInt): Unit = proc(procs, 156, "RPCRT4.dll", "I_RpcPauseExecution").toCPointer<CFunction<(Int) -> Unit>>()!!(Milliseconds.toInt())

fun I_RpcGetExtendedError(): Int = proc(procs, 157, "RPCRT4.dll", "I_RpcGetExtendedError").toCPointer<CFunction<() -> Int>>()!!()

fun I_RpcSystemHandleTypeSpecificWork(Handle: CPointer<*>?, ActualType: UByte, IdlType: UByte, MarshalDirection: Int): Int = proc(procs, 158, "RPCRT4.dll", "I_RpcSystemHandleTypeSpecificWork").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(Handle), ActualType.toInt(), IdlType.toInt(), MarshalDirection)

fun I_RpcSystemHandleTypeSpecificWork(Handle: CValuesRef<*>?, ActualType: UByte, IdlType: UByte, MarshalDirection: Int): Int = memScoped { I_RpcSystemHandleTypeSpecificWork(Handle?.getPointer(this), ActualType, IdlType, MarshalDirection) }

fun I_RpcGetCurrentCallHandle(): COpaquePointer? = proc(procs, 159, "RPCRT4.dll", "I_RpcGetCurrentCallHandle").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun I_RpcNsInterfaceExported(EntryNameSyntax: UInt, EntryName: CPointer<*>?, RpcInterfaceInformation: CPointer<*>?): Int = proc(procs, 160, "RPCRT4.dll", "I_RpcNsInterfaceExported").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(RpcInterfaceInformation))

fun I_RpcNsInterfaceExported(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, RpcInterfaceInformation: CValuesRef<*>?): Int = memScoped { I_RpcNsInterfaceExported(EntryNameSyntax, EntryName?.getPointer(this), RpcInterfaceInformation?.getPointer(this)) }

fun I_RpcNsInterfaceUnexported(EntryNameSyntax: UInt, EntryName: CPointer<*>?, RpcInterfaceInformation: CPointer<*>?): Int = proc(procs, 161, "RPCRT4.dll", "I_RpcNsInterfaceUnexported").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(RpcInterfaceInformation))

fun I_RpcNsInterfaceUnexported(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, RpcInterfaceInformation: CValuesRef<*>?): Int = memScoped { I_RpcNsInterfaceUnexported(EntryNameSyntax, EntryName?.getPointer(this), RpcInterfaceInformation?.getPointer(this)) }

fun I_RpcBindingToStaticStringBindingW(Binding: CPointer<*>?, StringBinding: CPointer<*>?): Int = proc(procs, 162, "RPCRT4.dll", "I_RpcBindingToStaticStringBindingW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(StringBinding))

fun I_RpcBindingToStaticStringBindingW(Binding: CValuesRef<*>?, StringBinding: CValuesRef<*>?): Int = memScoped { I_RpcBindingToStaticStringBindingW(Binding?.getPointer(this), StringBinding?.getPointer(this)) }

fun I_RpcBindingInqSecurityContext(Binding: CPointer<*>?, SecurityContextHandle: CPointer<*>?): Int = proc(procs, 163, "RPCRT4.dll", "I_RpcBindingInqSecurityContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(SecurityContextHandle))

fun I_RpcBindingInqSecurityContext(Binding: CValuesRef<*>?, SecurityContextHandle: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqSecurityContext(Binding?.getPointer(this), SecurityContextHandle?.getPointer(this)) }

fun I_RpcBindingInqSecurityContextKeyInfo(Binding: CPointer<*>?, KeyInfo: CPointer<*>?): Int = proc(procs, 164, "RPCRT4.dll", "I_RpcBindingInqSecurityContextKeyInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(KeyInfo))

fun I_RpcBindingInqSecurityContextKeyInfo(Binding: CValuesRef<*>?, KeyInfo: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqSecurityContextKeyInfo(Binding?.getPointer(this), KeyInfo?.getPointer(this)) }

fun I_RpcBindingInqWireIdForSnego(Binding: CPointer<*>?, WireId: CPointer<*>?): Int = proc(procs, 165, "RPCRT4.dll", "I_RpcBindingInqWireIdForSnego").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(WireId))

fun I_RpcBindingInqWireIdForSnego(Binding: CValuesRef<*>?, WireId: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqWireIdForSnego(Binding?.getPointer(this), WireId?.getPointer(this)) }

fun I_RpcBindingInqMarshalledTargetInfo(Binding: CPointer<*>?, MarshalledTargetInfoSize: CPointer<*>?, MarshalledTargetInfo: CPointer<*>?): Int = proc(procs, 166, "RPCRT4.dll", "I_RpcBindingInqMarshalledTargetInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Binding), address(MarshalledTargetInfoSize), address(MarshalledTargetInfo))

fun I_RpcBindingInqMarshalledTargetInfo(Binding: CValuesRef<*>?, MarshalledTargetInfoSize: CValuesRef<*>?, MarshalledTargetInfo: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqMarshalledTargetInfo(Binding?.getPointer(this), MarshalledTargetInfoSize?.getPointer(this), MarshalledTargetInfo?.getPointer(this)) }

fun I_RpcBindingInqLocalClientPID(Binding: CPointer<*>?, Pid: CPointer<*>?): Int = proc(procs, 167, "RPCRT4.dll", "I_RpcBindingInqLocalClientPID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(Pid))

fun I_RpcBindingInqLocalClientPID(Binding: CValuesRef<*>?, Pid: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqLocalClientPID(Binding?.getPointer(this), Pid?.getPointer(this)) }

fun I_RpcBindingHandleToAsyncHandle(Binding: CPointer<*>?, AsyncHandle: CPointer<*>?): Int = proc(procs, 168, "RPCRT4.dll", "I_RpcBindingHandleToAsyncHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(AsyncHandle))

fun I_RpcBindingHandleToAsyncHandle(Binding: CValuesRef<*>?, AsyncHandle: CValuesRef<*>?): Int = memScoped { I_RpcBindingHandleToAsyncHandle(Binding?.getPointer(this), AsyncHandle?.getPointer(this)) }

fun I_RpcNsBindingSetEntryNameW(Binding: CPointer<*>?, EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 169, "RPCRT4.dll", "I_RpcNsBindingSetEntryNameW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), EntryNameSyntax.toInt(), address(EntryName))

fun I_RpcNsBindingSetEntryNameW(Binding: CValuesRef<*>?, EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { I_RpcNsBindingSetEntryNameW(Binding?.getPointer(this), EntryNameSyntax, EntryName?.getPointer(this)) }

fun I_RpcNsBindingSetEntryNameA(Binding: CPointer<*>?, EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 170, "RPCRT4.dll", "I_RpcNsBindingSetEntryNameA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), EntryNameSyntax.toInt(), address(EntryName))

fun I_RpcNsBindingSetEntryNameA(Binding: CValuesRef<*>?, EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { I_RpcNsBindingSetEntryNameA(Binding?.getPointer(this), EntryNameSyntax, EntryName?.getPointer(this)) }

fun I_RpcServerUseProtseqEp2A(NetworkAddress: CPointer<*>?, Protseq: CPointer<*>?, MaxCalls: UInt, Endpoint: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 171, "RPCRT4.dll", "I_RpcServerUseProtseqEp2A").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(NetworkAddress), address(Protseq), MaxCalls.toInt(), address(Endpoint), address(SecurityDescriptor), address(Policy))

fun I_RpcServerUseProtseqEp2A(NetworkAddress: CValuesRef<*>?, Protseq: CValuesRef<*>?, MaxCalls: UInt, Endpoint: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { I_RpcServerUseProtseqEp2A(NetworkAddress?.getPointer(this), Protseq?.getPointer(this), MaxCalls, Endpoint?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun I_RpcServerUseProtseqEp2W(NetworkAddress: CPointer<*>?, Protseq: CPointer<*>?, MaxCalls: UInt, Endpoint: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 172, "RPCRT4.dll", "I_RpcServerUseProtseqEp2W").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(NetworkAddress), address(Protseq), MaxCalls.toInt(), address(Endpoint), address(SecurityDescriptor), address(Policy))

fun I_RpcServerUseProtseqEp2W(NetworkAddress: CValuesRef<*>?, Protseq: CValuesRef<*>?, MaxCalls: UInt, Endpoint: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { I_RpcServerUseProtseqEp2W(NetworkAddress?.getPointer(this), Protseq?.getPointer(this), MaxCalls, Endpoint?.getPointer(this), SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun I_RpcServerUseProtseq2W(NetworkAddress: CPointer<*>?, Protseq: CPointer<*>?, MaxCalls: UInt, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 173, "RPCRT4.dll", "I_RpcServerUseProtseq2W").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(NetworkAddress), address(Protseq), MaxCalls.toInt(), address(SecurityDescriptor), address(Policy))

fun I_RpcServerUseProtseq2W(NetworkAddress: CValuesRef<*>?, Protseq: CValuesRef<*>?, MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { I_RpcServerUseProtseq2W(NetworkAddress?.getPointer(this), Protseq?.getPointer(this), MaxCalls, SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun I_RpcServerUseProtseq2A(NetworkAddress: CPointer<*>?, Protseq: CPointer<*>?, MaxCalls: UInt, SecurityDescriptor: CPointer<*>?, Policy: CPointer<*>?): Int = proc(procs, 174, "RPCRT4.dll", "I_RpcServerUseProtseq2A").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(NetworkAddress), address(Protseq), MaxCalls.toInt(), address(SecurityDescriptor), address(Policy))

fun I_RpcServerUseProtseq2A(NetworkAddress: CValuesRef<*>?, Protseq: CValuesRef<*>?, MaxCalls: UInt, SecurityDescriptor: CValuesRef<*>?, Policy: CValuesRef<*>?): Int = memScoped { I_RpcServerUseProtseq2A(NetworkAddress?.getPointer(this), Protseq?.getPointer(this), MaxCalls, SecurityDescriptor?.getPointer(this), Policy?.getPointer(this)) }

fun I_RpcServerStartService(Protseq: CPointer<*>?, Endpoint: CPointer<*>?, IfSpec: CPointer<*>?): Int = proc(procs, 175, "RPCRT4.dll", "I_RpcServerStartService").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Protseq), address(Endpoint), address(IfSpec))

fun I_RpcServerStartService(Protseq: CValuesRef<*>?, Endpoint: CValuesRef<*>?, IfSpec: CValuesRef<*>?): Int = memScoped { I_RpcServerStartService(Protseq?.getPointer(this), Endpoint?.getPointer(this), IfSpec?.getPointer(this)) }

fun I_RpcBindingInqDynamicEndpointW(Binding: CPointer<*>?, DynamicEndpoint: CPointer<*>?): Int = proc(procs, 176, "RPCRT4.dll", "I_RpcBindingInqDynamicEndpointW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(DynamicEndpoint))

fun I_RpcBindingInqDynamicEndpointW(Binding: CValuesRef<*>?, DynamicEndpoint: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqDynamicEndpointW(Binding?.getPointer(this), DynamicEndpoint?.getPointer(this)) }

fun I_RpcBindingInqDynamicEndpointA(Binding: CPointer<*>?, DynamicEndpoint: CPointer<*>?): Int = proc(procs, 177, "RPCRT4.dll", "I_RpcBindingInqDynamicEndpointA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(DynamicEndpoint))

fun I_RpcBindingInqDynamicEndpointA(Binding: CValuesRef<*>?, DynamicEndpoint: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqDynamicEndpointA(Binding?.getPointer(this), DynamicEndpoint?.getPointer(this)) }

fun I_RpcServerCheckClientRestriction(Context: CPointer<*>?): Int = proc(procs, 178, "RPCRT4.dll", "I_RpcServerCheckClientRestriction").toCPointer<CFunction<(Long) -> Int>>()!!(address(Context))

fun I_RpcServerCheckClientRestriction(Context: CValuesRef<*>?): Int = memScoped { I_RpcServerCheckClientRestriction(Context?.getPointer(this)) }

fun I_RpcBindingInqTransportType(Binding: CPointer<*>?, Type: CPointer<*>?): Int = proc(procs, 179, "RPCRT4.dll", "I_RpcBindingInqTransportType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(Type))

fun I_RpcBindingInqTransportType(Binding: CValuesRef<*>?, Type: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqTransportType(Binding?.getPointer(this), Type?.getPointer(this)) }

fun I_RpcIfInqTransferSyntaxes(RpcIfHandle: CPointer<*>?, TransferSyntaxes: CPointer<*>?, TransferSyntaxSize: UInt, TransferSyntaxCount: CPointer<*>?): Int = proc(procs, 180, "RPCRT4.dll", "I_RpcIfInqTransferSyntaxes").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(RpcIfHandle), address(TransferSyntaxes), TransferSyntaxSize.toInt(), address(TransferSyntaxCount))

fun I_RpcIfInqTransferSyntaxes(RpcIfHandle: CValuesRef<*>?, TransferSyntaxes: CValuesRef<*>?, TransferSyntaxSize: UInt, TransferSyntaxCount: CValuesRef<*>?): Int = memScoped { I_RpcIfInqTransferSyntaxes(RpcIfHandle?.getPointer(this), TransferSyntaxes?.getPointer(this), TransferSyntaxSize, TransferSyntaxCount?.getPointer(this)) }

fun I_UuidCreate(Uuid: CPointer<*>?): Int = proc(procs, 181, "RPCRT4.dll", "I_UuidCreate").toCPointer<CFunction<(Long) -> Int>>()!!(address(Uuid))

fun I_UuidCreate(Uuid: CValuesRef<*>?): Int = memScoped { I_UuidCreate(Uuid?.getPointer(this)) }

fun I_RpcBindingCopy(SourceBinding: CPointer<*>?, DestinationBinding: CPointer<*>?): Int = proc(procs, 182, "RPCRT4.dll", "I_RpcBindingCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SourceBinding), address(DestinationBinding))

fun I_RpcBindingCopy(SourceBinding: CValuesRef<*>?, DestinationBinding: CValuesRef<*>?): Int = memScoped { I_RpcBindingCopy(SourceBinding?.getPointer(this), DestinationBinding?.getPointer(this)) }

fun I_RpcBindingIsClientLocal(BindingHandle: CPointer<*>?, ClientLocalFlag: CPointer<*>?): Int = proc(procs, 183, "RPCRT4.dll", "I_RpcBindingIsClientLocal").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BindingHandle), address(ClientLocalFlag))

fun I_RpcBindingIsClientLocal(BindingHandle: CValuesRef<*>?, ClientLocalFlag: CValuesRef<*>?): Int = memScoped { I_RpcBindingIsClientLocal(BindingHandle?.getPointer(this), ClientLocalFlag?.getPointer(this)) }

fun I_RpcBindingCreateNP(ServerName: CPointer<*>?, ServiceName: CPointer<*>?, NetworkOptions: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 184, "RPCRT4.dll", "I_RpcBindingCreateNP").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ServerName), address(ServiceName), address(NetworkOptions), address(Binding))

fun I_RpcBindingCreateNP(ServerName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, NetworkOptions: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { I_RpcBindingCreateNP(ServerName?.getPointer(this), ServiceName?.getPointer(this), NetworkOptions?.getPointer(this), Binding?.getPointer(this)) }

fun I_RpcSsDontSerializeContext(): Unit = proc(procs, 185, "RPCRT4.dll", "I_RpcSsDontSerializeContext").toCPointer<CFunction<() -> Unit>>()!!()

fun I_RpcServerRegisterForwardFunction(pForwardFunction: CPointer<*>?): Int = proc(procs, 186, "RPCRT4.dll", "I_RpcServerRegisterForwardFunction").toCPointer<CFunction<(Long) -> Int>>()!!(address(pForwardFunction))

fun I_RpcServerRegisterForwardFunction(pForwardFunction: CValuesRef<*>?): Int = memScoped { I_RpcServerRegisterForwardFunction(pForwardFunction?.getPointer(this)) }

fun I_RpcServerInqAddressChangeFn(): COpaquePointer? = proc(procs, 187, "RPCRT4.dll", "I_RpcServerInqAddressChangeFn").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun I_RpcServerSetAddressChangeFn(pAddressChangeFn: CPointer<*>?): Int = proc(procs, 188, "RPCRT4.dll", "I_RpcServerSetAddressChangeFn").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAddressChangeFn))

fun I_RpcServerSetAddressChangeFn(pAddressChangeFn: CValuesRef<*>?): Int = memScoped { I_RpcServerSetAddressChangeFn(pAddressChangeFn?.getPointer(this)) }

fun I_RpcServerInqLocalConnAddress(Binding: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?, AddressFormat: CPointer<*>?): Int = proc(procs, 189, "RPCRT4.dll", "I_RpcServerInqLocalConnAddress").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Binding), address(Buffer), address(BufferSize), address(AddressFormat))

fun I_RpcServerInqLocalConnAddress(Binding: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?, AddressFormat: CValuesRef<*>?): Int = memScoped { I_RpcServerInqLocalConnAddress(Binding?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this), AddressFormat?.getPointer(this)) }

fun I_RpcServerInqRemoteConnAddress(Binding: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?, AddressFormat: CPointer<*>?): Int = proc(procs, 190, "RPCRT4.dll", "I_RpcServerInqRemoteConnAddress").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Binding), address(Buffer), address(BufferSize), address(AddressFormat))

fun I_RpcServerInqRemoteConnAddress(Binding: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?, AddressFormat: CValuesRef<*>?): Int = memScoped { I_RpcServerInqRemoteConnAddress(Binding?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this), AddressFormat?.getPointer(this)) }

fun I_RpcSessionStrictContextHandle(): Unit = proc(procs, 191, "RPCRT4.dll", "I_RpcSessionStrictContextHandle").toCPointer<CFunction<() -> Unit>>()!!()

fun I_RpcTurnOnEEInfoPropagation(): Int = proc(procs, 192, "RPCRT4.dll", "I_RpcTurnOnEEInfoPropagation").toCPointer<CFunction<() -> Int>>()!!()

fun I_RpcServerInqTransportType(Type: CPointer<*>?): Int = proc(procs, 193, "RPCRT4.dll", "I_RpcServerInqTransportType").toCPointer<CFunction<(Long) -> Int>>()!!(address(Type))

fun I_RpcServerInqTransportType(Type: CValuesRef<*>?): Int = memScoped { I_RpcServerInqTransportType(Type?.getPointer(this)) }

fun I_RpcMapWin32Status(Status: Int): Int = proc(procs, 194, "RPCRT4.dll", "I_RpcMapWin32Status").toCPointer<CFunction<(Int) -> Int>>()!!(Status)

fun I_RpcRecordCalloutFailure(RpcStatus: Int, CallOutState: CPointer<*>?, DllName: CPointer<*>?): Unit = proc(procs, 195, "RPCRT4.dll", "I_RpcRecordCalloutFailure").toCPointer<CFunction<(Int, Long, Long) -> Unit>>()!!(RpcStatus, address(CallOutState), address(DllName))

fun I_RpcRecordCalloutFailure(RpcStatus: Int, CallOutState: CValuesRef<*>?, DllName: CValuesRef<*>?): Unit = memScoped { I_RpcRecordCalloutFailure(RpcStatus, CallOutState?.getPointer(this), DllName?.getPointer(this)) }

fun I_RpcMgmtEnableDedicatedThreadPool(): Int = proc(procs, 196, "RPCRT4.dll", "I_RpcMgmtEnableDedicatedThreadPool").toCPointer<CFunction<() -> Int>>()!!()

fun I_RpcGetDefaultSD(ppSecurityDescriptor: CPointer<*>?): Int = proc(procs, 197, "RPCRT4.dll", "I_RpcGetDefaultSD").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppSecurityDescriptor))

fun I_RpcGetDefaultSD(ppSecurityDescriptor: CValuesRef<*>?): Int = memScoped { I_RpcGetDefaultSD(ppSecurityDescriptor?.getPointer(this)) }

fun I_RpcOpenClientProcess(Binding: CPointer<*>?, DesiredAccess: UInt, ClientProcess: CPointer<*>?): Int = proc(procs, 198, "RPCRT4.dll", "I_RpcOpenClientProcess").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), DesiredAccess.toInt(), address(ClientProcess))

fun I_RpcOpenClientProcess(Binding: CValuesRef<*>?, DesiredAccess: UInt, ClientProcess: CValuesRef<*>?): Int = memScoped { I_RpcOpenClientProcess(Binding?.getPointer(this), DesiredAccess, ClientProcess?.getPointer(this)) }

fun I_RpcBindingIsServerLocal(Binding: CPointer<*>?, ServerLocalFlag: CPointer<*>?): Int = proc(procs, 199, "RPCRT4.dll", "I_RpcBindingIsServerLocal").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(ServerLocalFlag))

fun I_RpcBindingIsServerLocal(Binding: CValuesRef<*>?, ServerLocalFlag: CValuesRef<*>?): Int = memScoped { I_RpcBindingIsServerLocal(Binding?.getPointer(this), ServerLocalFlag?.getPointer(this)) }

fun I_RpcBindingSetPrivateOption(hBinding: CPointer<*>?, option: UInt, optionValue: ULong): Int = proc(procs, 200, "RPCRT4.dll", "I_RpcBindingSetPrivateOption").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hBinding), option.toInt(), optionValue.toLong())

fun I_RpcBindingSetPrivateOption(hBinding: CValuesRef<*>?, option: UInt, optionValue: ULong): Int = memScoped { I_RpcBindingSetPrivateOption(hBinding?.getPointer(this), option, optionValue) }

fun I_RpcServerSubscribeForDisconnectNotification(Binding: CPointer<*>?, hEvent: CPointer<*>?): Int = proc(procs, 201, "RPCRT4.dll", "I_RpcServerSubscribeForDisconnectNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(hEvent))

fun I_RpcServerSubscribeForDisconnectNotification(Binding: CValuesRef<*>?, hEvent: CValuesRef<*>?): Int = memScoped { I_RpcServerSubscribeForDisconnectNotification(Binding?.getPointer(this), hEvent?.getPointer(this)) }

fun I_RpcServerGetAssociationID(Binding: CPointer<*>?, AssociationID: CPointer<*>?): Int = proc(procs, 202, "RPCRT4.dll", "I_RpcServerGetAssociationID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), address(AssociationID))

fun I_RpcServerGetAssociationID(Binding: CValuesRef<*>?, AssociationID: CValuesRef<*>?): Int = memScoped { I_RpcServerGetAssociationID(Binding?.getPointer(this), AssociationID?.getPointer(this)) }

fun I_RpcServerDisableExceptionFilter(): Int = proc(procs, 203, "RPCRT4.dll", "I_RpcServerDisableExceptionFilter").toCPointer<CFunction<() -> Int>>()!!()

fun I_RpcServerSubscribeForDisconnectNotification2(Binding: CPointer<*>?, hEvent: CPointer<*>?, SubscriptionId: CPointer<*>?): Int = proc(procs, 204, "RPCRT4.dll", "I_RpcServerSubscribeForDisconnectNotification2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Binding), address(hEvent), address(SubscriptionId))

fun I_RpcServerSubscribeForDisconnectNotification2(Binding: CValuesRef<*>?, hEvent: CValuesRef<*>?, SubscriptionId: CValuesRef<*>?): Int = memScoped { I_RpcServerSubscribeForDisconnectNotification2(Binding?.getPointer(this), hEvent?.getPointer(this), SubscriptionId?.getPointer(this)) }

fun I_RpcServerUnsubscribeForDisconnectNotification(Binding: CPointer<*>?, SubscriptionId: CValue<GUID>): Int = memScoped { proc(procs, 205, "RPCRT4.dll", "I_RpcServerUnsubscribeForDisconnectNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Binding), byValue(SubscriptionId.getPointer(this), sizeOf<GUID>())) }

fun I_RpcServerUnsubscribeForDisconnectNotification(Binding: CValuesRef<*>?, SubscriptionId: CValue<GUID>): Int = memScoped { I_RpcServerUnsubscribeForDisconnectNotification(Binding?.getPointer(this), SubscriptionId) }

fun RpcNsBindingExportA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, BindingVec: CPointer<*>?, ObjectUuidVec: CPointer<*>?): Int = proc(procs, 206, "RPCNS4.dll", "RpcNsBindingExportA").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(BindingVec), address(ObjectUuidVec))

fun RpcNsBindingExportA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, BindingVec: CValuesRef<*>?, ObjectUuidVec: CValuesRef<*>?): Int = memScoped { RpcNsBindingExportA(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), BindingVec?.getPointer(this), ObjectUuidVec?.getPointer(this)) }

fun RpcNsBindingUnexportA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjectUuidVec: CPointer<*>?): Int = proc(procs, 207, "RPCNS4.dll", "RpcNsBindingUnexportA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjectUuidVec))

fun RpcNsBindingUnexportA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjectUuidVec: CValuesRef<*>?): Int = memScoped { RpcNsBindingUnexportA(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjectUuidVec?.getPointer(this)) }

fun RpcNsBindingExportW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, BindingVec: CPointer<*>?, ObjectUuidVec: CPointer<*>?): Int = proc(procs, 208, "RPCNS4.dll", "RpcNsBindingExportW").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(BindingVec), address(ObjectUuidVec))

fun RpcNsBindingExportW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, BindingVec: CValuesRef<*>?, ObjectUuidVec: CValuesRef<*>?): Int = memScoped { RpcNsBindingExportW(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), BindingVec?.getPointer(this), ObjectUuidVec?.getPointer(this)) }

fun RpcNsBindingUnexportW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjectUuidVec: CPointer<*>?): Int = proc(procs, 209, "RPCNS4.dll", "RpcNsBindingUnexportW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjectUuidVec))

fun RpcNsBindingUnexportW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjectUuidVec: CValuesRef<*>?): Int = memScoped { RpcNsBindingUnexportW(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjectUuidVec?.getPointer(this)) }

fun RpcNsBindingExportPnPA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjectVector: CPointer<*>?): Int = proc(procs, 210, "RPCNS4.dll", "RpcNsBindingExportPnPA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjectVector))

fun RpcNsBindingExportPnPA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjectVector: CValuesRef<*>?): Int = memScoped { RpcNsBindingExportPnPA(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjectVector?.getPointer(this)) }

fun RpcNsBindingUnexportPnPA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjectVector: CPointer<*>?): Int = proc(procs, 211, "RPCNS4.dll", "RpcNsBindingUnexportPnPA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjectVector))

fun RpcNsBindingUnexportPnPA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjectVector: CValuesRef<*>?): Int = memScoped { RpcNsBindingUnexportPnPA(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjectVector?.getPointer(this)) }

fun RpcNsBindingExportPnPW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjectVector: CPointer<*>?): Int = proc(procs, 212, "RPCNS4.dll", "RpcNsBindingExportPnPW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjectVector))

fun RpcNsBindingExportPnPW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjectVector: CValuesRef<*>?): Int = memScoped { RpcNsBindingExportPnPW(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjectVector?.getPointer(this)) }

fun RpcNsBindingUnexportPnPW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjectVector: CPointer<*>?): Int = proc(procs, 213, "RPCNS4.dll", "RpcNsBindingUnexportPnPW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjectVector))

fun RpcNsBindingUnexportPnPW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjectVector: CValuesRef<*>?): Int = memScoped { RpcNsBindingUnexportPnPW(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjectVector?.getPointer(this)) }

fun RpcNsBindingLookupBeginA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjUuid: CPointer<*>?, BindingMaxCount: UInt, LookupContext: CPointer<*>?): Int = proc(procs, 214, "RPCNS4.dll", "RpcNsBindingLookupBeginA").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjUuid), BindingMaxCount.toInt(), address(LookupContext))

fun RpcNsBindingLookupBeginA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjUuid: CValuesRef<*>?, BindingMaxCount: UInt, LookupContext: CValuesRef<*>?): Int = memScoped { RpcNsBindingLookupBeginA(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjUuid?.getPointer(this), BindingMaxCount, LookupContext?.getPointer(this)) }

fun RpcNsBindingLookupBeginW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjUuid: CPointer<*>?, BindingMaxCount: UInt, LookupContext: CPointer<*>?): Int = proc(procs, 215, "RPCNS4.dll", "RpcNsBindingLookupBeginW").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjUuid), BindingMaxCount.toInt(), address(LookupContext))

fun RpcNsBindingLookupBeginW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjUuid: CValuesRef<*>?, BindingMaxCount: UInt, LookupContext: CValuesRef<*>?): Int = memScoped { RpcNsBindingLookupBeginW(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjUuid?.getPointer(this), BindingMaxCount, LookupContext?.getPointer(this)) }

fun RpcNsBindingLookupNext(LookupContext: CPointer<*>?, BindingVec: CPointer<*>?): Int = proc(procs, 216, "RPCNS4.dll", "RpcNsBindingLookupNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LookupContext), address(BindingVec))

fun RpcNsBindingLookupNext(LookupContext: CValuesRef<*>?, BindingVec: CValuesRef<*>?): Int = memScoped { RpcNsBindingLookupNext(LookupContext?.getPointer(this), BindingVec?.getPointer(this)) }

fun RpcNsBindingLookupDone(LookupContext: CPointer<*>?): Int = proc(procs, 217, "RPCNS4.dll", "RpcNsBindingLookupDone").toCPointer<CFunction<(Long) -> Int>>()!!(address(LookupContext))

fun RpcNsBindingLookupDone(LookupContext: CValuesRef<*>?): Int = memScoped { RpcNsBindingLookupDone(LookupContext?.getPointer(this)) }

fun RpcNsGroupDeleteA(GroupNameSyntax: UInt, GroupName: CPointer<*>?): Int = proc(procs, 218, "RPCNS4.dll", "RpcNsGroupDeleteA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName))

fun RpcNsGroupDeleteA(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?): Int = memScoped { RpcNsGroupDeleteA(GroupNameSyntax, GroupName?.getPointer(this)) }

fun RpcNsGroupMbrAddA(GroupNameSyntax: UInt, GroupName: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?): Int = proc(procs, 219, "RPCNS4.dll", "RpcNsGroupMbrAddA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName), MemberNameSyntax.toInt(), address(MemberName))

fun RpcNsGroupMbrAddA(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrAddA(GroupNameSyntax, GroupName?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this)) }

fun RpcNsGroupMbrRemoveA(GroupNameSyntax: UInt, GroupName: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?): Int = proc(procs, 220, "RPCNS4.dll", "RpcNsGroupMbrRemoveA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName), MemberNameSyntax.toInt(), address(MemberName))

fun RpcNsGroupMbrRemoveA(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrRemoveA(GroupNameSyntax, GroupName?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this)) }

fun RpcNsGroupMbrInqBeginA(GroupNameSyntax: UInt, GroupName: CPointer<*>?, MemberNameSyntax: UInt, InquiryContext: CPointer<*>?): Int = proc(procs, 221, "RPCNS4.dll", "RpcNsGroupMbrInqBeginA").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName), MemberNameSyntax.toInt(), address(InquiryContext))

fun RpcNsGroupMbrInqBeginA(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?, MemberNameSyntax: UInt, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrInqBeginA(GroupNameSyntax, GroupName?.getPointer(this), MemberNameSyntax, InquiryContext?.getPointer(this)) }

fun RpcNsGroupMbrInqNextA(InquiryContext: CPointer<*>?, MemberName: CPointer<*>?): Int = proc(procs, 222, "RPCNS4.dll", "RpcNsGroupMbrInqNextA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InquiryContext), address(MemberName))

fun RpcNsGroupMbrInqNextA(InquiryContext: CValuesRef<*>?, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrInqNextA(InquiryContext?.getPointer(this), MemberName?.getPointer(this)) }

fun RpcNsGroupDeleteW(GroupNameSyntax: UInt, GroupName: CPointer<*>?): Int = proc(procs, 223, "RPCNS4.dll", "RpcNsGroupDeleteW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName))

fun RpcNsGroupDeleteW(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?): Int = memScoped { RpcNsGroupDeleteW(GroupNameSyntax, GroupName?.getPointer(this)) }

fun RpcNsGroupMbrAddW(GroupNameSyntax: UInt, GroupName: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?): Int = proc(procs, 224, "RPCNS4.dll", "RpcNsGroupMbrAddW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName), MemberNameSyntax.toInt(), address(MemberName))

fun RpcNsGroupMbrAddW(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrAddW(GroupNameSyntax, GroupName?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this)) }

fun RpcNsGroupMbrRemoveW(GroupNameSyntax: UInt, GroupName: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?): Int = proc(procs, 225, "RPCNS4.dll", "RpcNsGroupMbrRemoveW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName), MemberNameSyntax.toInt(), address(MemberName))

fun RpcNsGroupMbrRemoveW(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrRemoveW(GroupNameSyntax, GroupName?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this)) }

fun RpcNsGroupMbrInqBeginW(GroupNameSyntax: UInt, GroupName: CPointer<*>?, MemberNameSyntax: UInt, InquiryContext: CPointer<*>?): Int = proc(procs, 226, "RPCNS4.dll", "RpcNsGroupMbrInqBeginW").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(GroupNameSyntax.toInt(), address(GroupName), MemberNameSyntax.toInt(), address(InquiryContext))

fun RpcNsGroupMbrInqBeginW(GroupNameSyntax: UInt, GroupName: CValuesRef<*>?, MemberNameSyntax: UInt, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrInqBeginW(GroupNameSyntax, GroupName?.getPointer(this), MemberNameSyntax, InquiryContext?.getPointer(this)) }

fun RpcNsGroupMbrInqNextW(InquiryContext: CPointer<*>?, MemberName: CPointer<*>?): Int = proc(procs, 227, "RPCNS4.dll", "RpcNsGroupMbrInqNextW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InquiryContext), address(MemberName))

fun RpcNsGroupMbrInqNextW(InquiryContext: CValuesRef<*>?, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrInqNextW(InquiryContext?.getPointer(this), MemberName?.getPointer(this)) }

fun RpcNsGroupMbrInqDone(InquiryContext: CPointer<*>?): Int = proc(procs, 228, "RPCNS4.dll", "RpcNsGroupMbrInqDone").toCPointer<CFunction<(Long) -> Int>>()!!(address(InquiryContext))

fun RpcNsGroupMbrInqDone(InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsGroupMbrInqDone(InquiryContext?.getPointer(this)) }

fun RpcNsProfileDeleteA(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?): Int = proc(procs, 229, "RPCNS4.dll", "RpcNsProfileDeleteA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName))

fun RpcNsProfileDeleteA(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?): Int = memScoped { RpcNsProfileDeleteA(ProfileNameSyntax, ProfileName?.getPointer(this)) }

fun RpcNsProfileEltAddA(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?, IfId: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?, Priority: UInt, Annotation: CPointer<*>?): Int = proc(procs, 230, "RPCNS4.dll", "RpcNsProfileEltAddA").toCPointer<CFunction<(Int, Long, Long, Int, Long, Int, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName), address(IfId), MemberNameSyntax.toInt(), address(MemberName), Priority.toInt(), address(Annotation))

fun RpcNsProfileEltAddA(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?, IfId: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?, Priority: UInt, Annotation: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltAddA(ProfileNameSyntax, ProfileName?.getPointer(this), IfId?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this), Priority, Annotation?.getPointer(this)) }

fun RpcNsProfileEltRemoveA(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?, IfId: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?): Int = proc(procs, 231, "RPCNS4.dll", "RpcNsProfileEltRemoveA").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName), address(IfId), MemberNameSyntax.toInt(), address(MemberName))

fun RpcNsProfileEltRemoveA(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?, IfId: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltRemoveA(ProfileNameSyntax, ProfileName?.getPointer(this), IfId?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this)) }

fun RpcNsProfileEltInqBeginA(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?, InquiryType: UInt, IfId: CPointer<*>?, VersOption: UInt, MemberNameSyntax: UInt, MemberName: CPointer<*>?, InquiryContext: CPointer<*>?): Int = proc(procs, 232, "RPCNS4.dll", "RpcNsProfileEltInqBeginA").toCPointer<CFunction<(Int, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName), InquiryType.toInt(), address(IfId), VersOption.toInt(), MemberNameSyntax.toInt(), address(MemberName), address(InquiryContext))

fun RpcNsProfileEltInqBeginA(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?, InquiryType: UInt, IfId: CValuesRef<*>?, VersOption: UInt, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltInqBeginA(ProfileNameSyntax, ProfileName?.getPointer(this), InquiryType, IfId?.getPointer(this), VersOption, MemberNameSyntax, MemberName?.getPointer(this), InquiryContext?.getPointer(this)) }

fun RpcNsProfileEltInqNextA(InquiryContext: CPointer<*>?, IfId: CPointer<*>?, MemberName: CPointer<*>?, Priority: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 233, "RPCNS4.dll", "RpcNsProfileEltInqNextA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(InquiryContext), address(IfId), address(MemberName), address(Priority), address(Annotation))

fun RpcNsProfileEltInqNextA(InquiryContext: CValuesRef<*>?, IfId: CValuesRef<*>?, MemberName: CValuesRef<*>?, Priority: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltInqNextA(InquiryContext?.getPointer(this), IfId?.getPointer(this), MemberName?.getPointer(this), Priority?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcNsProfileDeleteW(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?): Int = proc(procs, 234, "RPCNS4.dll", "RpcNsProfileDeleteW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName))

fun RpcNsProfileDeleteW(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?): Int = memScoped { RpcNsProfileDeleteW(ProfileNameSyntax, ProfileName?.getPointer(this)) }

fun RpcNsProfileEltAddW(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?, IfId: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?, Priority: UInt, Annotation: CPointer<*>?): Int = proc(procs, 235, "RPCNS4.dll", "RpcNsProfileEltAddW").toCPointer<CFunction<(Int, Long, Long, Int, Long, Int, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName), address(IfId), MemberNameSyntax.toInt(), address(MemberName), Priority.toInt(), address(Annotation))

fun RpcNsProfileEltAddW(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?, IfId: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?, Priority: UInt, Annotation: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltAddW(ProfileNameSyntax, ProfileName?.getPointer(this), IfId?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this), Priority, Annotation?.getPointer(this)) }

fun RpcNsProfileEltRemoveW(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?, IfId: CPointer<*>?, MemberNameSyntax: UInt, MemberName: CPointer<*>?): Int = proc(procs, 236, "RPCNS4.dll", "RpcNsProfileEltRemoveW").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName), address(IfId), MemberNameSyntax.toInt(), address(MemberName))

fun RpcNsProfileEltRemoveW(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?, IfId: CValuesRef<*>?, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltRemoveW(ProfileNameSyntax, ProfileName?.getPointer(this), IfId?.getPointer(this), MemberNameSyntax, MemberName?.getPointer(this)) }

fun RpcNsProfileEltInqBeginW(ProfileNameSyntax: UInt, ProfileName: CPointer<*>?, InquiryType: UInt, IfId: CPointer<*>?, VersOption: UInt, MemberNameSyntax: UInt, MemberName: CPointer<*>?, InquiryContext: CPointer<*>?): Int = proc(procs, 237, "RPCNS4.dll", "RpcNsProfileEltInqBeginW").toCPointer<CFunction<(Int, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(ProfileNameSyntax.toInt(), address(ProfileName), InquiryType.toInt(), address(IfId), VersOption.toInt(), MemberNameSyntax.toInt(), address(MemberName), address(InquiryContext))

fun RpcNsProfileEltInqBeginW(ProfileNameSyntax: UInt, ProfileName: CValuesRef<*>?, InquiryType: UInt, IfId: CValuesRef<*>?, VersOption: UInt, MemberNameSyntax: UInt, MemberName: CValuesRef<*>?, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltInqBeginW(ProfileNameSyntax, ProfileName?.getPointer(this), InquiryType, IfId?.getPointer(this), VersOption, MemberNameSyntax, MemberName?.getPointer(this), InquiryContext?.getPointer(this)) }

fun RpcNsProfileEltInqNextW(InquiryContext: CPointer<*>?, IfId: CPointer<*>?, MemberName: CPointer<*>?, Priority: CPointer<*>?, Annotation: CPointer<*>?): Int = proc(procs, 238, "RPCNS4.dll", "RpcNsProfileEltInqNextW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(InquiryContext), address(IfId), address(MemberName), address(Priority), address(Annotation))

fun RpcNsProfileEltInqNextW(InquiryContext: CValuesRef<*>?, IfId: CValuesRef<*>?, MemberName: CValuesRef<*>?, Priority: CValuesRef<*>?, Annotation: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltInqNextW(InquiryContext?.getPointer(this), IfId?.getPointer(this), MemberName?.getPointer(this), Priority?.getPointer(this), Annotation?.getPointer(this)) }

fun RpcNsProfileEltInqDone(InquiryContext: CPointer<*>?): Int = proc(procs, 239, "RPCNS4.dll", "RpcNsProfileEltInqDone").toCPointer<CFunction<(Long) -> Int>>()!!(address(InquiryContext))

fun RpcNsProfileEltInqDone(InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsProfileEltInqDone(InquiryContext?.getPointer(this)) }

fun RpcNsEntryObjectInqBeginA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, InquiryContext: CPointer<*>?): Int = proc(procs, 240, "RPCNS4.dll", "RpcNsEntryObjectInqBeginA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(InquiryContext))

fun RpcNsEntryObjectInqBeginA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsEntryObjectInqBeginA(EntryNameSyntax, EntryName?.getPointer(this), InquiryContext?.getPointer(this)) }

fun RpcNsEntryObjectInqBeginW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, InquiryContext: CPointer<*>?): Int = proc(procs, 241, "RPCNS4.dll", "RpcNsEntryObjectInqBeginW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(InquiryContext))

fun RpcNsEntryObjectInqBeginW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsEntryObjectInqBeginW(EntryNameSyntax, EntryName?.getPointer(this), InquiryContext?.getPointer(this)) }

fun RpcNsEntryObjectInqNext(InquiryContext: CPointer<*>?, ObjUuid: CPointer<*>?): Int = proc(procs, 242, "RPCNS4.dll", "RpcNsEntryObjectInqNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InquiryContext), address(ObjUuid))

fun RpcNsEntryObjectInqNext(InquiryContext: CValuesRef<*>?, ObjUuid: CValuesRef<*>?): Int = memScoped { RpcNsEntryObjectInqNext(InquiryContext?.getPointer(this), ObjUuid?.getPointer(this)) }

fun RpcNsEntryObjectInqDone(InquiryContext: CPointer<*>?): Int = proc(procs, 243, "RPCNS4.dll", "RpcNsEntryObjectInqDone").toCPointer<CFunction<(Long) -> Int>>()!!(address(InquiryContext))

fun RpcNsEntryObjectInqDone(InquiryContext: CValuesRef<*>?): Int = memScoped { RpcNsEntryObjectInqDone(InquiryContext?.getPointer(this)) }

fun RpcNsEntryExpandNameA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, ExpandedName: CPointer<*>?): Int = proc(procs, 244, "RPCNS4.dll", "RpcNsEntryExpandNameA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(ExpandedName))

fun RpcNsEntryExpandNameA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, ExpandedName: CValuesRef<*>?): Int = memScoped { RpcNsEntryExpandNameA(EntryNameSyntax, EntryName?.getPointer(this), ExpandedName?.getPointer(this)) }

fun RpcNsMgmtBindingUnexportA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfId: CPointer<*>?, VersOption: UInt, ObjectUuidVec: CPointer<*>?): Int = proc(procs, 245, "RPCNS4.dll", "RpcNsMgmtBindingUnexportA").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfId), VersOption.toInt(), address(ObjectUuidVec))

fun RpcNsMgmtBindingUnexportA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfId: CValuesRef<*>?, VersOption: UInt, ObjectUuidVec: CValuesRef<*>?): Int = memScoped { RpcNsMgmtBindingUnexportA(EntryNameSyntax, EntryName?.getPointer(this), IfId?.getPointer(this), VersOption, ObjectUuidVec?.getPointer(this)) }

fun RpcNsMgmtEntryCreateA(EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 246, "RPCNS4.dll", "RpcNsMgmtEntryCreateA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName))

fun RpcNsMgmtEntryCreateA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { RpcNsMgmtEntryCreateA(EntryNameSyntax, EntryName?.getPointer(this)) }

fun RpcNsMgmtEntryDeleteA(EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 247, "RPCNS4.dll", "RpcNsMgmtEntryDeleteA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName))

fun RpcNsMgmtEntryDeleteA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { RpcNsMgmtEntryDeleteA(EntryNameSyntax, EntryName?.getPointer(this)) }

fun RpcNsMgmtEntryInqIfIdsA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfIdVec: CPointer<*>?): Int = proc(procs, 248, "RPCNS4.dll", "RpcNsMgmtEntryInqIfIdsA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfIdVec))

fun RpcNsMgmtEntryInqIfIdsA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfIdVec: CValuesRef<*>?): Int = memScoped { RpcNsMgmtEntryInqIfIdsA(EntryNameSyntax, EntryName?.getPointer(this), IfIdVec?.getPointer(this)) }

fun RpcNsMgmtHandleSetExpAge(NsHandle: CPointer<*>?, ExpirationAge: UInt): Int = proc(procs, 249, "RPCNS4.dll", "RpcNsMgmtHandleSetExpAge").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(NsHandle), ExpirationAge.toInt())

fun RpcNsMgmtHandleSetExpAge(NsHandle: CValuesRef<*>?, ExpirationAge: UInt): Int = memScoped { RpcNsMgmtHandleSetExpAge(NsHandle?.getPointer(this), ExpirationAge) }

fun RpcNsMgmtInqExpAge(ExpirationAge: CPointer<*>?): Int = proc(procs, 250, "RPCNS4.dll", "RpcNsMgmtInqExpAge").toCPointer<CFunction<(Long) -> Int>>()!!(address(ExpirationAge))

fun RpcNsMgmtInqExpAge(ExpirationAge: CValuesRef<*>?): Int = memScoped { RpcNsMgmtInqExpAge(ExpirationAge?.getPointer(this)) }

fun RpcNsMgmtSetExpAge(ExpirationAge: UInt): Int = proc(procs, 251, "RPCNS4.dll", "RpcNsMgmtSetExpAge").toCPointer<CFunction<(Int) -> Int>>()!!(ExpirationAge.toInt())

fun RpcNsEntryExpandNameW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, ExpandedName: CPointer<*>?): Int = proc(procs, 252, "RPCNS4.dll", "RpcNsEntryExpandNameW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(ExpandedName))

fun RpcNsEntryExpandNameW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, ExpandedName: CValuesRef<*>?): Int = memScoped { RpcNsEntryExpandNameW(EntryNameSyntax, EntryName?.getPointer(this), ExpandedName?.getPointer(this)) }

fun RpcNsMgmtBindingUnexportW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfId: CPointer<*>?, VersOption: UInt, ObjectUuidVec: CPointer<*>?): Int = proc(procs, 253, "RPCNS4.dll", "RpcNsMgmtBindingUnexportW").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfId), VersOption.toInt(), address(ObjectUuidVec))

fun RpcNsMgmtBindingUnexportW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfId: CValuesRef<*>?, VersOption: UInt, ObjectUuidVec: CValuesRef<*>?): Int = memScoped { RpcNsMgmtBindingUnexportW(EntryNameSyntax, EntryName?.getPointer(this), IfId?.getPointer(this), VersOption, ObjectUuidVec?.getPointer(this)) }

fun RpcNsMgmtEntryCreateW(EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 254, "RPCNS4.dll", "RpcNsMgmtEntryCreateW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName))

fun RpcNsMgmtEntryCreateW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { RpcNsMgmtEntryCreateW(EntryNameSyntax, EntryName?.getPointer(this)) }

fun RpcNsMgmtEntryDeleteW(EntryNameSyntax: UInt, EntryName: CPointer<*>?): Int = proc(procs, 255, "RPCNS4.dll", "RpcNsMgmtEntryDeleteW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName))

fun RpcNsMgmtEntryDeleteW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?): Int = memScoped { RpcNsMgmtEntryDeleteW(EntryNameSyntax, EntryName?.getPointer(this)) }

fun RpcNsMgmtEntryInqIfIdsW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfIdVec: CPointer<*>?): Int = proc(procs, 256, "RPCNS4.dll", "RpcNsMgmtEntryInqIfIdsW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfIdVec))

fun RpcNsMgmtEntryInqIfIdsW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfIdVec: CValuesRef<*>?): Int = memScoped { RpcNsMgmtEntryInqIfIdsW(EntryNameSyntax, EntryName?.getPointer(this), IfIdVec?.getPointer(this)) }

fun RpcNsBindingImportBeginA(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjUuid: CPointer<*>?, ImportContext: CPointer<*>?): Int = proc(procs, 257, "RPCNS4.dll", "RpcNsBindingImportBeginA").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjUuid), address(ImportContext))

fun RpcNsBindingImportBeginA(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjUuid: CValuesRef<*>?, ImportContext: CValuesRef<*>?): Int = memScoped { RpcNsBindingImportBeginA(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjUuid?.getPointer(this), ImportContext?.getPointer(this)) }

fun RpcNsBindingImportBeginW(EntryNameSyntax: UInt, EntryName: CPointer<*>?, IfSpec: CPointer<*>?, ObjUuid: CPointer<*>?, ImportContext: CPointer<*>?): Int = proc(procs, 258, "RPCNS4.dll", "RpcNsBindingImportBeginW").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(EntryNameSyntax.toInt(), address(EntryName), address(IfSpec), address(ObjUuid), address(ImportContext))

fun RpcNsBindingImportBeginW(EntryNameSyntax: UInt, EntryName: CValuesRef<*>?, IfSpec: CValuesRef<*>?, ObjUuid: CValuesRef<*>?, ImportContext: CValuesRef<*>?): Int = memScoped { RpcNsBindingImportBeginW(EntryNameSyntax, EntryName?.getPointer(this), IfSpec?.getPointer(this), ObjUuid?.getPointer(this), ImportContext?.getPointer(this)) }

fun RpcNsBindingImportNext(ImportContext: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 259, "RPCNS4.dll", "RpcNsBindingImportNext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ImportContext), address(Binding))

fun RpcNsBindingImportNext(ImportContext: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcNsBindingImportNext(ImportContext?.getPointer(this), Binding?.getPointer(this)) }

fun RpcNsBindingImportDone(ImportContext: CPointer<*>?): Int = proc(procs, 260, "RPCNS4.dll", "RpcNsBindingImportDone").toCPointer<CFunction<(Long) -> Int>>()!!(address(ImportContext))

fun RpcNsBindingImportDone(ImportContext: CValuesRef<*>?): Int = memScoped { RpcNsBindingImportDone(ImportContext?.getPointer(this)) }

fun RpcNsBindingSelect(BindingVec: CPointer<*>?, Binding: CPointer<*>?): Int = proc(procs, 261, "RPCNS4.dll", "RpcNsBindingSelect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BindingVec), address(Binding))

fun RpcNsBindingSelect(BindingVec: CValuesRef<*>?, Binding: CValuesRef<*>?): Int = memScoped { RpcNsBindingSelect(BindingVec?.getPointer(this), Binding?.getPointer(this)) }

fun RpcAsyncRegisterInfo(pAsync: CPointer<*>?): Int = proc(procs, 262, "RPCRT4.dll", "RpcAsyncRegisterInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAsync))

fun RpcAsyncRegisterInfo(pAsync: CValuesRef<*>?): Int = memScoped { RpcAsyncRegisterInfo(pAsync?.getPointer(this)) }

fun RpcAsyncInitializeHandle(pAsync: CPointer<*>?, Size: UInt): Int = proc(procs, 263, "RPCRT4.dll", "RpcAsyncInitializeHandle").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pAsync), Size.toInt())

fun RpcAsyncInitializeHandle(pAsync: CValuesRef<*>?, Size: UInt): Int = memScoped { RpcAsyncInitializeHandle(pAsync?.getPointer(this), Size) }

fun RpcAsyncGetCallStatus(pAsync: CPointer<*>?): Int = proc(procs, 264, "RPCRT4.dll", "RpcAsyncGetCallStatus").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAsync))

fun RpcAsyncGetCallStatus(pAsync: CValuesRef<*>?): Int = memScoped { RpcAsyncGetCallStatus(pAsync?.getPointer(this)) }

fun RpcAsyncCompleteCall(pAsync: CPointer<*>?, Reply: CPointer<*>?): Int = proc(procs, 265, "RPCRT4.dll", "RpcAsyncCompleteCall").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAsync), address(Reply))

fun RpcAsyncCompleteCall(pAsync: CValuesRef<*>?, Reply: CValuesRef<*>?): Int = memScoped { RpcAsyncCompleteCall(pAsync?.getPointer(this), Reply?.getPointer(this)) }

fun RpcAsyncAbortCall(pAsync: CPointer<*>?, ExceptionCode: UInt): Int = proc(procs, 266, "RPCRT4.dll", "RpcAsyncAbortCall").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pAsync), ExceptionCode.toInt())

fun RpcAsyncAbortCall(pAsync: CValuesRef<*>?, ExceptionCode: UInt): Int = memScoped { RpcAsyncAbortCall(pAsync?.getPointer(this), ExceptionCode) }

fun RpcAsyncCancelCall(pAsync: CPointer<*>?, fAbort: Int): Int = proc(procs, 267, "RPCRT4.dll", "RpcAsyncCancelCall").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pAsync), fAbort)

fun RpcAsyncCancelCall(pAsync: CValuesRef<*>?, fAbort: Int): Int = memScoped { RpcAsyncCancelCall(pAsync?.getPointer(this), fAbort) }

fun RpcErrorStartEnumeration(EnumHandle: CPointer<*>?): Int = proc(procs, 268, "RPCRT4.dll", "RpcErrorStartEnumeration").toCPointer<CFunction<(Long) -> Int>>()!!(address(EnumHandle))

fun RpcErrorStartEnumeration(EnumHandle: CValuesRef<*>?): Int = memScoped { RpcErrorStartEnumeration(EnumHandle?.getPointer(this)) }

fun RpcErrorGetNextRecord(EnumHandle: CPointer<*>?, CopyStrings: Int, ErrorInfo: CPointer<*>?): Int = proc(procs, 269, "RPCRT4.dll", "RpcErrorGetNextRecord").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(EnumHandle), CopyStrings, address(ErrorInfo))

fun RpcErrorGetNextRecord(EnumHandle: CValuesRef<*>?, CopyStrings: Int, ErrorInfo: CValuesRef<*>?): Int = memScoped { RpcErrorGetNextRecord(EnumHandle?.getPointer(this), CopyStrings, ErrorInfo?.getPointer(this)) }

fun RpcErrorEndEnumeration(EnumHandle: CPointer<*>?): Int = proc(procs, 270, "RPCRT4.dll", "RpcErrorEndEnumeration").toCPointer<CFunction<(Long) -> Int>>()!!(address(EnumHandle))

fun RpcErrorEndEnumeration(EnumHandle: CValuesRef<*>?): Int = memScoped { RpcErrorEndEnumeration(EnumHandle?.getPointer(this)) }

fun RpcErrorResetEnumeration(EnumHandle: CPointer<*>?): Int = proc(procs, 271, "RPCRT4.dll", "RpcErrorResetEnumeration").toCPointer<CFunction<(Long) -> Int>>()!!(address(EnumHandle))

fun RpcErrorResetEnumeration(EnumHandle: CValuesRef<*>?): Int = memScoped { RpcErrorResetEnumeration(EnumHandle?.getPointer(this)) }

fun RpcErrorGetNumberOfRecords(EnumHandle: CPointer<*>?, Records: CPointer<*>?): Int = proc(procs, 272, "RPCRT4.dll", "RpcErrorGetNumberOfRecords").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnumHandle), address(Records))

fun RpcErrorGetNumberOfRecords(EnumHandle: CValuesRef<*>?, Records: CValuesRef<*>?): Int = memScoped { RpcErrorGetNumberOfRecords(EnumHandle?.getPointer(this), Records?.getPointer(this)) }

fun RpcErrorSaveErrorInfo(EnumHandle: CPointer<*>?, ErrorBlob: CPointer<*>?, BlobSize: CPointer<*>?): Int = proc(procs, 273, "RPCRT4.dll", "RpcErrorSaveErrorInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(EnumHandle), address(ErrorBlob), address(BlobSize))

fun RpcErrorSaveErrorInfo(EnumHandle: CValuesRef<*>?, ErrorBlob: CValuesRef<*>?, BlobSize: CValuesRef<*>?): Int = memScoped { RpcErrorSaveErrorInfo(EnumHandle?.getPointer(this), ErrorBlob?.getPointer(this), BlobSize?.getPointer(this)) }

fun RpcErrorLoadErrorInfo(ErrorBlob: CPointer<*>?, BlobSize: ULong, EnumHandle: CPointer<*>?): Int = proc(procs, 274, "RPCRT4.dll", "RpcErrorLoadErrorInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ErrorBlob), BlobSize.toLong(), address(EnumHandle))

fun RpcErrorLoadErrorInfo(ErrorBlob: CValuesRef<*>?, BlobSize: ULong, EnumHandle: CValuesRef<*>?): Int = memScoped { RpcErrorLoadErrorInfo(ErrorBlob?.getPointer(this), BlobSize, EnumHandle?.getPointer(this)) }

fun RpcErrorAddRecord(ErrorInfo: CPointer<*>?): Int = proc(procs, 275, "RPCRT4.dll", "RpcErrorAddRecord").toCPointer<CFunction<(Long) -> Int>>()!!(address(ErrorInfo))

fun RpcErrorAddRecord(ErrorInfo: CValuesRef<*>?): Int = memScoped { RpcErrorAddRecord(ErrorInfo?.getPointer(this)) }

fun RpcErrorClearInformation(): Unit = proc(procs, 276, "RPCRT4.dll", "RpcErrorClearInformation").toCPointer<CFunction<() -> Unit>>()!!()

fun RpcGetAuthorizationContextForClient(ClientBinding: CPointer<*>?, ImpersonateOnReturn: Int, Reserved1: CPointer<*>?, pExpirationTime: CPointer<*>?, Reserved2: CValue<platform.windows.LUID>, Reserved3: UInt, Reserved4: CPointer<*>?, pAuthzClientContext: CPointer<*>?): Int = memScoped { proc(procs, 277, "RPCRT4.dll", "RpcGetAuthorizationContextForClient").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ClientBinding), ImpersonateOnReturn, address(Reserved1), address(pExpirationTime), byValue(Reserved2.getPointer(this), sizeOf<platform.windows.LUID>()), Reserved3.toInt(), address(Reserved4), address(pAuthzClientContext)) }

fun RpcGetAuthorizationContextForClient(ClientBinding: CValuesRef<*>?, ImpersonateOnReturn: Int, Reserved1: CValuesRef<*>?, pExpirationTime: CValuesRef<*>?, Reserved2: CValue<platform.windows.LUID>, Reserved3: UInt, Reserved4: CValuesRef<*>?, pAuthzClientContext: CValuesRef<*>?): Int = memScoped { RpcGetAuthorizationContextForClient(ClientBinding?.getPointer(this), ImpersonateOnReturn, Reserved1?.getPointer(this), pExpirationTime?.getPointer(this), Reserved2, Reserved3, Reserved4?.getPointer(this), pAuthzClientContext?.getPointer(this)) }

fun RpcFreeAuthorizationContext(pAuthzClientContext: CPointer<*>?): Int = proc(procs, 278, "RPCRT4.dll", "RpcFreeAuthorizationContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAuthzClientContext))

fun RpcFreeAuthorizationContext(pAuthzClientContext: CValuesRef<*>?): Int = memScoped { RpcFreeAuthorizationContext(pAuthzClientContext?.getPointer(this)) }

fun RpcSsContextLockExclusive(ServerBindingHandle: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 279, "RPCRT4.dll", "RpcSsContextLockExclusive").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerBindingHandle), address(UserContext))

fun RpcSsContextLockExclusive(ServerBindingHandle: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { RpcSsContextLockExclusive(ServerBindingHandle?.getPointer(this), UserContext?.getPointer(this)) }

fun RpcSsContextLockShared(ServerBindingHandle: CPointer<*>?, UserContext: CPointer<*>?): Int = proc(procs, 280, "RPCRT4.dll", "RpcSsContextLockShared").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ServerBindingHandle), address(UserContext))

fun RpcSsContextLockShared(ServerBindingHandle: CValuesRef<*>?, UserContext: CValuesRef<*>?): Int = memScoped { RpcSsContextLockShared(ServerBindingHandle?.getPointer(this), UserContext?.getPointer(this)) }

fun RpcServerInqCallAttributesW(ClientBinding: CPointer<*>?, RpcCallAttributes: CPointer<*>?): Int = proc(procs, 281, "RPCRT4.dll", "RpcServerInqCallAttributesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ClientBinding), address(RpcCallAttributes))

fun RpcServerInqCallAttributesW(ClientBinding: CValuesRef<*>?, RpcCallAttributes: CValuesRef<*>?): Int = memScoped { RpcServerInqCallAttributesW(ClientBinding?.getPointer(this), RpcCallAttributes?.getPointer(this)) }

fun RpcServerInqCallAttributesA(ClientBinding: CPointer<*>?, RpcCallAttributes: CPointer<*>?): Int = proc(procs, 282, "RPCRT4.dll", "RpcServerInqCallAttributesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ClientBinding), address(RpcCallAttributes))

fun RpcServerInqCallAttributesA(ClientBinding: CValuesRef<*>?, RpcCallAttributes: CValuesRef<*>?): Int = memScoped { RpcServerInqCallAttributesA(ClientBinding?.getPointer(this), RpcCallAttributes?.getPointer(this)) }

fun RpcServerSubscribeForNotification(Binding: CPointer<*>?, Notification: Int, NotificationType: Int, NotificationInfo: CPointer<*>?): Int = proc(procs, 283, "RPCRT4.dll", "RpcServerSubscribeForNotification").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(Binding), Notification, NotificationType, address(NotificationInfo))

fun RpcServerSubscribeForNotification(Binding: CValuesRef<*>?, Notification: Int, NotificationType: Int, NotificationInfo: CValuesRef<*>?): Int = memScoped { RpcServerSubscribeForNotification(Binding?.getPointer(this), Notification, NotificationType, NotificationInfo?.getPointer(this)) }

fun RpcServerUnsubscribeForNotification(Binding: CPointer<*>?, Notification: Int, NotificationsQueued: CPointer<*>?): Int = proc(procs, 284, "RPCRT4.dll", "RpcServerUnsubscribeForNotification").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Binding), Notification, address(NotificationsQueued))

fun RpcServerUnsubscribeForNotification(Binding: CValuesRef<*>?, Notification: Int, NotificationsQueued: CValuesRef<*>?): Int = memScoped { RpcServerUnsubscribeForNotification(Binding?.getPointer(this), Notification, NotificationsQueued?.getPointer(this)) }

fun RpcBindingBind(pAsync: CPointer<*>?, Binding: CPointer<*>?, IfSpec: CPointer<*>?): Int = proc(procs, 285, "RPCRT4.dll", "RpcBindingBind").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pAsync), address(Binding), address(IfSpec))

fun RpcBindingBind(pAsync: CValuesRef<*>?, Binding: CValuesRef<*>?, IfSpec: CValuesRef<*>?): Int = memScoped { RpcBindingBind(pAsync?.getPointer(this), Binding?.getPointer(this), IfSpec?.getPointer(this)) }

fun RpcBindingUnbind(Binding: CPointer<*>?): Int = proc(procs, 286, "RPCRT4.dll", "RpcBindingUnbind").toCPointer<CFunction<(Long) -> Int>>()!!(address(Binding))

fun RpcBindingUnbind(Binding: CValuesRef<*>?): Int = memScoped { RpcBindingUnbind(Binding?.getPointer(this)) }

fun I_RpcAsyncSetHandle(Message: CPointer<*>?, pAsync: CPointer<*>?): Int = proc(procs, 287, "RPCRT4.dll", "I_RpcAsyncSetHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Message), address(pAsync))

fun I_RpcAsyncSetHandle(Message: CValuesRef<*>?, pAsync: CValuesRef<*>?): Int = memScoped { I_RpcAsyncSetHandle(Message?.getPointer(this), pAsync?.getPointer(this)) }

fun I_RpcAsyncAbortCall(pAsync: CPointer<*>?, ExceptionCode: UInt): Int = proc(procs, 288, "RPCRT4.dll", "I_RpcAsyncAbortCall").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pAsync), ExceptionCode.toInt())

fun I_RpcAsyncAbortCall(pAsync: CValuesRef<*>?, ExceptionCode: UInt): Int = memScoped { I_RpcAsyncAbortCall(pAsync?.getPointer(this), ExceptionCode) }

fun I_RpcExceptionFilter(ExceptionCode: UInt): Int = proc(procs, 289, "RPCRT4.dll", "I_RpcExceptionFilter").toCPointer<CFunction<(Int) -> Int>>()!!(ExceptionCode.toInt())

fun I_RpcBindingInqClientTokenAttributes(Binding: CPointer<*>?, TokenId: CPointer<*>?, AuthenticationId: CPointer<*>?, ModifiedId: CPointer<*>?): Int = proc(procs, 290, "RPCRT4.dll", "I_RpcBindingInqClientTokenAttributes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Binding), address(TokenId), address(AuthenticationId), address(ModifiedId))

fun I_RpcBindingInqClientTokenAttributes(Binding: CValuesRef<*>?, TokenId: CValuesRef<*>?, AuthenticationId: CValuesRef<*>?, ModifiedId: CValuesRef<*>?): Int = memScoped { I_RpcBindingInqClientTokenAttributes(Binding?.getPointer(this), TokenId?.getPointer(this), AuthenticationId?.getPointer(this), ModifiedId?.getPointer(this)) }

fun I_RpcNsGetBuffer(Message: CPointer<*>?): Int = proc(procs, 291, "RPCNS4.dll", "I_RpcNsGetBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcNsGetBuffer(Message: CValuesRef<*>?): Int = memScoped { I_RpcNsGetBuffer(Message?.getPointer(this)) }

fun I_RpcNsSendReceive(Message: CPointer<*>?, Handle: CPointer<*>?): Int = proc(procs, 292, "RPCNS4.dll", "I_RpcNsSendReceive").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Message), address(Handle))

fun I_RpcNsSendReceive(Message: CValuesRef<*>?, Handle: CValuesRef<*>?): Int = memScoped { I_RpcNsSendReceive(Message?.getPointer(this), Handle?.getPointer(this)) }

fun I_RpcNsRaiseException(Message: CPointer<*>?, Status: Int): Unit = proc(procs, 293, "RPCNS4.dll", "I_RpcNsRaiseException").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(Message), Status)

fun I_RpcNsRaiseException(Message: CValuesRef<*>?, Status: Int): Unit = memScoped { I_RpcNsRaiseException(Message?.getPointer(this), Status) }

fun I_RpcReBindBuffer(Message: CPointer<*>?): Int = proc(procs, 294, "RPCNS4.dll", "I_RpcReBindBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Message))

fun I_RpcReBindBuffer(Message: CValuesRef<*>?): Int = memScoped { I_RpcReBindBuffer(Message?.getPointer(this)) }

fun NDRCContextBinding(CContext: Long): COpaquePointer? = proc(procs, 295, "RPCRT4.dll", "NDRCContextBinding").toCPointer<CFunction<(Long) -> Long>>()!!(CContext).toCPointer<COpaque>()

fun NDRCContextMarshall(CContext: Long, pBuff: CPointer<*>?): Unit = proc(procs, 296, "RPCRT4.dll", "NDRCContextMarshall").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(CContext, address(pBuff))

fun NDRCContextMarshall(CContext: Long, pBuff: CValuesRef<*>?): Unit = memScoped { NDRCContextMarshall(CContext, pBuff?.getPointer(this)) }

fun NDRCContextUnmarshall(pCContext: CPointer<*>?, hBinding: CPointer<*>?, pBuff: CPointer<*>?, DataRepresentation: UInt): Unit = proc(procs, 297, "RPCRT4.dll", "NDRCContextUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(pCContext), address(hBinding), address(pBuff), DataRepresentation.toInt())

fun NDRCContextUnmarshall(pCContext: CValuesRef<*>?, hBinding: CValuesRef<*>?, pBuff: CValuesRef<*>?, DataRepresentation: UInt): Unit = memScoped { NDRCContextUnmarshall(pCContext?.getPointer(this), hBinding?.getPointer(this), pBuff?.getPointer(this), DataRepresentation) }

fun NDRSContextMarshall(CContext: CPointer<*>?, pBuff: CPointer<*>?, userRunDownIn: CPointer<*>?): Unit = proc(procs, 298, "RPCRT4.dll", "NDRSContextMarshall").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(CContext), address(pBuff), address(userRunDownIn))

fun NDRSContextMarshall(CContext: CValuesRef<*>?, pBuff: CValuesRef<*>?, userRunDownIn: CValuesRef<*>?): Unit = memScoped { NDRSContextMarshall(CContext?.getPointer(this), pBuff?.getPointer(this), userRunDownIn?.getPointer(this)) }

fun NDRSContextUnmarshall(pBuff: CPointer<*>?, DataRepresentation: UInt): COpaquePointer? = proc(procs, 299, "RPCRT4.dll", "NDRSContextUnmarshall").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pBuff), DataRepresentation.toInt()).toCPointer<COpaque>()

fun NDRSContextUnmarshall(pBuff: CValuesRef<*>?, DataRepresentation: UInt): COpaquePointer? = memScoped { NDRSContextUnmarshall(pBuff?.getPointer(this), DataRepresentation) }

fun NDRSContextMarshallEx(BindingHandle: CPointer<*>?, CContext: CPointer<*>?, pBuff: CPointer<*>?, userRunDownIn: CPointer<*>?): Unit = proc(procs, 300, "RPCRT4.dll", "NDRSContextMarshallEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(BindingHandle), address(CContext), address(pBuff), address(userRunDownIn))

fun NDRSContextMarshallEx(BindingHandle: CValuesRef<*>?, CContext: CValuesRef<*>?, pBuff: CValuesRef<*>?, userRunDownIn: CValuesRef<*>?): Unit = memScoped { NDRSContextMarshallEx(BindingHandle?.getPointer(this), CContext?.getPointer(this), pBuff?.getPointer(this), userRunDownIn?.getPointer(this)) }

fun NDRSContextMarshall2(BindingHandle: CPointer<*>?, CContext: CPointer<*>?, pBuff: CPointer<*>?, userRunDownIn: CPointer<*>?, CtxGuard: CPointer<*>?, Flags: UInt): Unit = proc(procs, 301, "RPCRT4.dll", "NDRSContextMarshall2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Unit>>()!!(address(BindingHandle), address(CContext), address(pBuff), address(userRunDownIn), address(CtxGuard), Flags.toInt())

fun NDRSContextMarshall2(BindingHandle: CValuesRef<*>?, CContext: CValuesRef<*>?, pBuff: CValuesRef<*>?, userRunDownIn: CValuesRef<*>?, CtxGuard: CValuesRef<*>?, Flags: UInt): Unit = memScoped { NDRSContextMarshall2(BindingHandle?.getPointer(this), CContext?.getPointer(this), pBuff?.getPointer(this), userRunDownIn?.getPointer(this), CtxGuard?.getPointer(this), Flags) }

fun NDRSContextUnmarshallEx(BindingHandle: CPointer<*>?, pBuff: CPointer<*>?, DataRepresentation: UInt): COpaquePointer? = proc(procs, 302, "RPCRT4.dll", "NDRSContextUnmarshallEx").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(BindingHandle), address(pBuff), DataRepresentation.toInt()).toCPointer<COpaque>()

fun NDRSContextUnmarshallEx(BindingHandle: CValuesRef<*>?, pBuff: CValuesRef<*>?, DataRepresentation: UInt): COpaquePointer? = memScoped { NDRSContextUnmarshallEx(BindingHandle?.getPointer(this), pBuff?.getPointer(this), DataRepresentation) }

fun NDRSContextUnmarshall2(BindingHandle: CPointer<*>?, pBuff: CPointer<*>?, DataRepresentation: UInt, CtxGuard: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 303, "RPCRT4.dll", "NDRSContextUnmarshall2").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Long>>()!!(address(BindingHandle), address(pBuff), DataRepresentation.toInt(), address(CtxGuard), Flags.toInt()).toCPointer<COpaque>()

fun NDRSContextUnmarshall2(BindingHandle: CValuesRef<*>?, pBuff: CValuesRef<*>?, DataRepresentation: UInt, CtxGuard: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { NDRSContextUnmarshall2(BindingHandle?.getPointer(this), pBuff?.getPointer(this), DataRepresentation, CtxGuard?.getPointer(this), Flags) }

fun RpcSsDestroyClientContext(ContextHandle: CPointer<*>?): Unit = proc(procs, 304, "RPCRT4.dll", "RpcSsDestroyClientContext").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ContextHandle))

fun RpcSsDestroyClientContext(ContextHandle: CValuesRef<*>?): Unit = memScoped { RpcSsDestroyClientContext(ContextHandle?.getPointer(this)) }

fun NdrSimpleTypeMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, FormatChar: UByte): Unit = proc(procs, 305, "RPCRT4.dll", "NdrSimpleTypeMarshall").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(pStubMsg), address(pMemory), FormatChar.toInt())

fun NdrSimpleTypeMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, FormatChar: UByte): Unit = memScoped { NdrSimpleTypeMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), FormatChar) }

fun NdrPointerMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 306, "RPCRT4.dll", "NdrPointerMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrPointerMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrPointerMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrSimpleStructMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 307, "RPCRT4.dll", "NdrSimpleStructMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrSimpleStructMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrSimpleStructMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStructMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 308, "RPCRT4.dll", "NdrConformantStructMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrConformantStructMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrConformantStructMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingStructMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 309, "RPCRT4.dll", "NdrConformantVaryingStructMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrConformantVaryingStructMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrConformantVaryingStructMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexStructMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 310, "RPCRT4.dll", "NdrComplexStructMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrComplexStructMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrComplexStructMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrFixedArrayMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 311, "RPCRT4.dll", "NdrFixedArrayMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrFixedArrayMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrFixedArrayMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantArrayMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 312, "RPCRT4.dll", "NdrConformantArrayMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrConformantArrayMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrConformantArrayMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingArrayMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 313, "RPCRT4.dll", "NdrConformantVaryingArrayMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrConformantVaryingArrayMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrConformantVaryingArrayMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrVaryingArrayMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 314, "RPCRT4.dll", "NdrVaryingArrayMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrVaryingArrayMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrVaryingArrayMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexArrayMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 315, "RPCRT4.dll", "NdrComplexArrayMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrComplexArrayMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrComplexArrayMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonConformantStringMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 316, "RPCRT4.dll", "NdrNonConformantStringMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrNonConformantStringMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrNonConformantStringMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStringMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 317, "RPCRT4.dll", "NdrConformantStringMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrConformantStringMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrConformantStringMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrEncapsulatedUnionMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 318, "RPCRT4.dll", "NdrEncapsulatedUnionMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrEncapsulatedUnionMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrEncapsulatedUnionMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonEncapsulatedUnionMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 319, "RPCRT4.dll", "NdrNonEncapsulatedUnionMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrNonEncapsulatedUnionMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrNonEncapsulatedUnionMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrByteCountPointerMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 320, "RPCRT4.dll", "NdrByteCountPointerMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrByteCountPointerMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrByteCountPointerMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrXmitOrRepAsMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 321, "RPCRT4.dll", "NdrXmitOrRepAsMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrXmitOrRepAsMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrXmitOrRepAsMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrUserMarshalMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 322, "RPCRT4.dll", "NdrUserMarshalMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrUserMarshalMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrUserMarshalMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrInterfacePointerMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 323, "RPCRT4.dll", "NdrInterfacePointerMarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pMemory), address(pFormat)).toCPointer<COpaque>()

fun NdrInterfacePointerMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrInterfacePointerMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrClientContextMarshall(pStubMsg: CPointer<*>?, ContextHandle: Long, fCheck: Int): Unit = proc(procs, 324, "RPCRT4.dll", "NdrClientContextMarshall").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(pStubMsg), ContextHandle, fCheck)

fun NdrClientContextMarshall(pStubMsg: CValuesRef<*>?, ContextHandle: Long, fCheck: Int): Unit = memScoped { NdrClientContextMarshall(pStubMsg?.getPointer(this), ContextHandle, fCheck) }

fun NdrServerContextMarshall(pStubMsg: CPointer<*>?, ContextHandle: CPointer<*>?, RundownRoutine: CPointer<*>?): Unit = proc(procs, 325, "RPCRT4.dll", "NdrServerContextMarshall").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(ContextHandle), address(RundownRoutine))

fun NdrServerContextMarshall(pStubMsg: CValuesRef<*>?, ContextHandle: CValuesRef<*>?, RundownRoutine: CValuesRef<*>?): Unit = memScoped { NdrServerContextMarshall(pStubMsg?.getPointer(this), ContextHandle?.getPointer(this), RundownRoutine?.getPointer(this)) }

fun NdrServerContextNewMarshall(pStubMsg: CPointer<*>?, ContextHandle: CPointer<*>?, RundownRoutine: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 326, "RPCRT4.dll", "NdrServerContextNewMarshall").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(ContextHandle), address(RundownRoutine), address(pFormat))

fun NdrServerContextNewMarshall(pStubMsg: CValuesRef<*>?, ContextHandle: CValuesRef<*>?, RundownRoutine: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrServerContextNewMarshall(pStubMsg?.getPointer(this), ContextHandle?.getPointer(this), RundownRoutine?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrSimpleTypeUnmarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, FormatChar: UByte): Unit = proc(procs, 327, "RPCRT4.dll", "NdrSimpleTypeUnmarshall").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(pStubMsg), address(pMemory), FormatChar.toInt())

fun NdrSimpleTypeUnmarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, FormatChar: UByte): Unit = memScoped { NdrSimpleTypeUnmarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this), FormatChar) }

fun NdrRangeUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 328, "RPCRT4.dll", "NdrRangeUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrRangeUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrRangeUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrCorrelationInitialize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, CacheSize: UInt, flags: UInt): Unit = proc(procs, 329, "RPCRT4.dll", "NdrCorrelationInitialize").toCPointer<CFunction<(Long, Long, Int, Int) -> Unit>>()!!(address(pStubMsg), address(pMemory), CacheSize.toInt(), flags.toInt())

fun NdrCorrelationInitialize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, CacheSize: UInt, flags: UInt): Unit = memScoped { NdrCorrelationInitialize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), CacheSize, flags) }

fun NdrCorrelationPass(pStubMsg: CPointer<*>?): Unit = proc(procs, 330, "RPCRT4.dll", "NdrCorrelationPass").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pStubMsg))

fun NdrCorrelationPass(pStubMsg: CValuesRef<*>?): Unit = memScoped { NdrCorrelationPass(pStubMsg?.getPointer(this)) }

fun NdrCorrelationFree(pStubMsg: CPointer<*>?): Unit = proc(procs, 331, "RPCRT4.dll", "NdrCorrelationFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pStubMsg))

fun NdrCorrelationFree(pStubMsg: CValuesRef<*>?): Unit = memScoped { NdrCorrelationFree(pStubMsg?.getPointer(this)) }

fun NdrPointerUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 332, "RPCRT4.dll", "NdrPointerUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrPointerUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrPointerUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrSimpleStructUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 333, "RPCRT4.dll", "NdrSimpleStructUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrSimpleStructUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrSimpleStructUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrConformantStructUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 334, "RPCRT4.dll", "NdrConformantStructUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrConformantStructUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrConformantStructUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrConformantVaryingStructUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 335, "RPCRT4.dll", "NdrConformantVaryingStructUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrConformantVaryingStructUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrConformantVaryingStructUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrComplexStructUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 336, "RPCRT4.dll", "NdrComplexStructUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrComplexStructUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrComplexStructUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrFixedArrayUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 337, "RPCRT4.dll", "NdrFixedArrayUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrFixedArrayUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrFixedArrayUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrConformantArrayUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 338, "RPCRT4.dll", "NdrConformantArrayUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrConformantArrayUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrConformantArrayUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrConformantVaryingArrayUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 339, "RPCRT4.dll", "NdrConformantVaryingArrayUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrConformantVaryingArrayUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrConformantVaryingArrayUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrVaryingArrayUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 340, "RPCRT4.dll", "NdrVaryingArrayUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrVaryingArrayUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrVaryingArrayUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrComplexArrayUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 341, "RPCRT4.dll", "NdrComplexArrayUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrComplexArrayUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrComplexArrayUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrNonConformantStringUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 342, "RPCRT4.dll", "NdrNonConformantStringUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrNonConformantStringUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrNonConformantStringUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrConformantStringUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 343, "RPCRT4.dll", "NdrConformantStringUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrConformantStringUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrConformantStringUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrEncapsulatedUnionUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 344, "RPCRT4.dll", "NdrEncapsulatedUnionUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrEncapsulatedUnionUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrEncapsulatedUnionUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrNonEncapsulatedUnionUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 345, "RPCRT4.dll", "NdrNonEncapsulatedUnionUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrNonEncapsulatedUnionUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrNonEncapsulatedUnionUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrByteCountPointerUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 346, "RPCRT4.dll", "NdrByteCountPointerUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrByteCountPointerUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrByteCountPointerUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrXmitOrRepAsUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 347, "RPCRT4.dll", "NdrXmitOrRepAsUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrXmitOrRepAsUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrXmitOrRepAsUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrUserMarshalUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 348, "RPCRT4.dll", "NdrUserMarshalUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrUserMarshalUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrUserMarshalUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrInterfacePointerUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?, fMustAlloc: UByte): COpaquePointer? = proc(procs, 349, "RPCRT4.dll", "NdrInterfacePointerUnmarshall").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pStubMsg), address(ppMemory), address(pFormat), fMustAlloc.toInt()).toCPointer<COpaque>()

fun NdrInterfacePointerUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?, fMustAlloc: UByte): COpaquePointer? = memScoped { NdrInterfacePointerUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this), fMustAlloc) }

fun NdrClientContextUnmarshall(pStubMsg: CPointer<*>?, pContextHandle: CPointer<*>?, BindHandle: CPointer<*>?): Unit = proc(procs, 350, "RPCRT4.dll", "NdrClientContextUnmarshall").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pContextHandle), address(BindHandle))

fun NdrClientContextUnmarshall(pStubMsg: CValuesRef<*>?, pContextHandle: CValuesRef<*>?, BindHandle: CValuesRef<*>?): Unit = memScoped { NdrClientContextUnmarshall(pStubMsg?.getPointer(this), pContextHandle?.getPointer(this), BindHandle?.getPointer(this)) }

fun NdrServerContextUnmarshall(pStubMsg: CPointer<*>?): COpaquePointer? = proc(procs, 351, "RPCRT4.dll", "NdrServerContextUnmarshall").toCPointer<CFunction<(Long) -> Long>>()!!(address(pStubMsg)).toCPointer<COpaque>()

fun NdrServerContextUnmarshall(pStubMsg: CValuesRef<*>?): COpaquePointer? = memScoped { NdrServerContextUnmarshall(pStubMsg?.getPointer(this)) }

fun NdrContextHandleInitialize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 352, "RPCRT4.dll", "NdrContextHandleInitialize").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pStubMsg), address(pFormat)).toCPointer<COpaque>()

fun NdrContextHandleInitialize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrContextHandleInitialize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrServerContextNewUnmarshall(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): COpaquePointer? = proc(procs, 353, "RPCRT4.dll", "NdrServerContextNewUnmarshall").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pStubMsg), address(pFormat)).toCPointer<COpaque>()

fun NdrServerContextNewUnmarshall(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): COpaquePointer? = memScoped { NdrServerContextNewUnmarshall(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrPointerBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 354, "RPCRT4.dll", "NdrPointerBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrPointerBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrPointerBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrSimpleStructBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 355, "RPCRT4.dll", "NdrSimpleStructBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrSimpleStructBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrSimpleStructBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStructBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 356, "RPCRT4.dll", "NdrConformantStructBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantStructBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantStructBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingStructBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 357, "RPCRT4.dll", "NdrConformantVaryingStructBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantVaryingStructBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantVaryingStructBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexStructBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 358, "RPCRT4.dll", "NdrComplexStructBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrComplexStructBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrComplexStructBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrFixedArrayBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 359, "RPCRT4.dll", "NdrFixedArrayBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrFixedArrayBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrFixedArrayBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantArrayBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 360, "RPCRT4.dll", "NdrConformantArrayBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantArrayBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantArrayBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingArrayBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 361, "RPCRT4.dll", "NdrConformantVaryingArrayBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantVaryingArrayBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantVaryingArrayBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrVaryingArrayBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 362, "RPCRT4.dll", "NdrVaryingArrayBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrVaryingArrayBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrVaryingArrayBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexArrayBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 363, "RPCRT4.dll", "NdrComplexArrayBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrComplexArrayBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrComplexArrayBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStringBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 364, "RPCRT4.dll", "NdrConformantStringBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantStringBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantStringBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonConformantStringBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 365, "RPCRT4.dll", "NdrNonConformantStringBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrNonConformantStringBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrNonConformantStringBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrEncapsulatedUnionBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 366, "RPCRT4.dll", "NdrEncapsulatedUnionBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrEncapsulatedUnionBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrEncapsulatedUnionBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonEncapsulatedUnionBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 367, "RPCRT4.dll", "NdrNonEncapsulatedUnionBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrNonEncapsulatedUnionBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrNonEncapsulatedUnionBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrByteCountPointerBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 368, "RPCRT4.dll", "NdrByteCountPointerBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrByteCountPointerBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrByteCountPointerBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrXmitOrRepAsBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 369, "RPCRT4.dll", "NdrXmitOrRepAsBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrXmitOrRepAsBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrXmitOrRepAsBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrUserMarshalBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 370, "RPCRT4.dll", "NdrUserMarshalBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrUserMarshalBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrUserMarshalBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrInterfacePointerBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 371, "RPCRT4.dll", "NdrInterfacePointerBufferSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrInterfacePointerBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrInterfacePointerBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrContextHandleSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 372, "RPCRT4.dll", "NdrContextHandleSize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrContextHandleSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrContextHandleSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrPointerMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 373, "RPCRT4.dll", "NdrPointerMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrPointerMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrPointerMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrSimpleStructMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 374, "RPCRT4.dll", "NdrSimpleStructMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrSimpleStructMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrSimpleStructMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStructMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 375, "RPCRT4.dll", "NdrConformantStructMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrConformantStructMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrConformantStructMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingStructMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 376, "RPCRT4.dll", "NdrConformantVaryingStructMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrConformantVaryingStructMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrConformantVaryingStructMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexStructMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 377, "RPCRT4.dll", "NdrComplexStructMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrComplexStructMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrComplexStructMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrFixedArrayMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 378, "RPCRT4.dll", "NdrFixedArrayMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrFixedArrayMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrFixedArrayMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantArrayMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 379, "RPCRT4.dll", "NdrConformantArrayMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrConformantArrayMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrConformantArrayMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingArrayMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 380, "RPCRT4.dll", "NdrConformantVaryingArrayMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrConformantVaryingArrayMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrConformantVaryingArrayMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrVaryingArrayMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 381, "RPCRT4.dll", "NdrVaryingArrayMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrVaryingArrayMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrVaryingArrayMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexArrayMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 382, "RPCRT4.dll", "NdrComplexArrayMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrComplexArrayMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrComplexArrayMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStringMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 383, "RPCRT4.dll", "NdrConformantStringMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrConformantStringMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrConformantStringMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonConformantStringMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 384, "RPCRT4.dll", "NdrNonConformantStringMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrNonConformantStringMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrNonConformantStringMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrEncapsulatedUnionMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 385, "RPCRT4.dll", "NdrEncapsulatedUnionMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrEncapsulatedUnionMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrEncapsulatedUnionMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonEncapsulatedUnionMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 386, "RPCRT4.dll", "NdrNonEncapsulatedUnionMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrNonEncapsulatedUnionMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrNonEncapsulatedUnionMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrXmitOrRepAsMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 387, "RPCRT4.dll", "NdrXmitOrRepAsMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrXmitOrRepAsMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrXmitOrRepAsMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrUserMarshalMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 388, "RPCRT4.dll", "NdrUserMarshalMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrUserMarshalMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrUserMarshalMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrInterfacePointerMemorySize(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): UInt = proc(procs, 389, "RPCRT4.dll", "NdrInterfacePointerMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pFormat)).toUInt()

fun NdrInterfacePointerMemorySize(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): UInt = memScoped { NdrInterfacePointerMemorySize(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrPointerFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 390, "RPCRT4.dll", "NdrPointerFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrPointerFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrPointerFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrSimpleStructFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 391, "RPCRT4.dll", "NdrSimpleStructFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrSimpleStructFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrSimpleStructFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantStructFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 392, "RPCRT4.dll", "NdrConformantStructFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantStructFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantStructFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingStructFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 393, "RPCRT4.dll", "NdrConformantVaryingStructFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantVaryingStructFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantVaryingStructFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexStructFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 394, "RPCRT4.dll", "NdrComplexStructFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrComplexStructFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrComplexStructFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrFixedArrayFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 395, "RPCRT4.dll", "NdrFixedArrayFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrFixedArrayFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrFixedArrayFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantArrayFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 396, "RPCRT4.dll", "NdrConformantArrayFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantArrayFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantArrayFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConformantVaryingArrayFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 397, "RPCRT4.dll", "NdrConformantVaryingArrayFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrConformantVaryingArrayFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConformantVaryingArrayFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrVaryingArrayFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 398, "RPCRT4.dll", "NdrVaryingArrayFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrVaryingArrayFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrVaryingArrayFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrComplexArrayFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 399, "RPCRT4.dll", "NdrComplexArrayFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrComplexArrayFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrComplexArrayFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrEncapsulatedUnionFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 400, "RPCRT4.dll", "NdrEncapsulatedUnionFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrEncapsulatedUnionFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrEncapsulatedUnionFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrNonEncapsulatedUnionFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 401, "RPCRT4.dll", "NdrNonEncapsulatedUnionFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrNonEncapsulatedUnionFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrNonEncapsulatedUnionFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrByteCountPointerFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 402, "RPCRT4.dll", "NdrByteCountPointerFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrByteCountPointerFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrByteCountPointerFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrXmitOrRepAsFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 403, "RPCRT4.dll", "NdrXmitOrRepAsFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrXmitOrRepAsFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrXmitOrRepAsFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrUserMarshalFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 404, "RPCRT4.dll", "NdrUserMarshalFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrUserMarshalFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrUserMarshalFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrInterfacePointerFree(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 405, "RPCRT4.dll", "NdrInterfacePointerFree").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory), address(pFormat))

fun NdrInterfacePointerFree(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrInterfacePointerFree(pStubMsg?.getPointer(this), pMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrConvert2(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?, NumberParams: Int): Unit = proc(procs, 406, "RPCRT4.dll", "NdrConvert2").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(pStubMsg), address(pFormat), NumberParams)

fun NdrConvert2(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?, NumberParams: Int): Unit = memScoped { NdrConvert2(pStubMsg?.getPointer(this), pFormat?.getPointer(this), NumberParams) }

fun NdrConvert(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 407, "RPCRT4.dll", "NdrConvert").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pStubMsg), address(pFormat))

fun NdrConvert(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrConvert(pStubMsg?.getPointer(this), pFormat?.getPointer(this)) }

fun NdrUserMarshalSimpleTypeConvert(pFlags: CPointer<*>?, pBuffer: CPointer<*>?, FormatChar: UByte): COpaquePointer? = proc(procs, 408, "RPCRT4.dll", "NdrUserMarshalSimpleTypeConvert").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(pFlags), address(pBuffer), FormatChar.toInt()).toCPointer<COpaque>()

fun NdrUserMarshalSimpleTypeConvert(pFlags: CValuesRef<*>?, pBuffer: CValuesRef<*>?, FormatChar: UByte): COpaquePointer? = memScoped { NdrUserMarshalSimpleTypeConvert(pFlags?.getPointer(this), pBuffer?.getPointer(this), FormatChar) }

fun NdrClientInitializeNew(pRpcMsg: CPointer<*>?, pStubMsg: CPointer<*>?, pStubDescriptor: CPointer<*>?, ProcNum: UInt): Unit = proc(procs, 409, "RPCRT4.dll", "NdrClientInitializeNew").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(pRpcMsg), address(pStubMsg), address(pStubDescriptor), ProcNum.toInt())

fun NdrClientInitializeNew(pRpcMsg: CValuesRef<*>?, pStubMsg: CValuesRef<*>?, pStubDescriptor: CValuesRef<*>?, ProcNum: UInt): Unit = memScoped { NdrClientInitializeNew(pRpcMsg?.getPointer(this), pStubMsg?.getPointer(this), pStubDescriptor?.getPointer(this), ProcNum) }

fun NdrServerInitializeNew(pRpcMsg: CPointer<*>?, pStubMsg: CPointer<*>?, pStubDescriptor: CPointer<*>?): COpaquePointer? = proc(procs, 410, "RPCRT4.dll", "NdrServerInitializeNew").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pRpcMsg), address(pStubMsg), address(pStubDescriptor)).toCPointer<COpaque>()

fun NdrServerInitializeNew(pRpcMsg: CValuesRef<*>?, pStubMsg: CValuesRef<*>?, pStubDescriptor: CValuesRef<*>?): COpaquePointer? = memScoped { NdrServerInitializeNew(pRpcMsg?.getPointer(this), pStubMsg?.getPointer(this), pStubDescriptor?.getPointer(this)) }

fun NdrServerInitializePartial(pRpcMsg: CPointer<*>?, pStubMsg: CPointer<*>?, pStubDescriptor: CPointer<*>?, RequestedBufferSize: UInt): Unit = proc(procs, 411, "RPCRT4.dll", "NdrServerInitializePartial").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(pRpcMsg), address(pStubMsg), address(pStubDescriptor), RequestedBufferSize.toInt())

fun NdrServerInitializePartial(pRpcMsg: CValuesRef<*>?, pStubMsg: CValuesRef<*>?, pStubDescriptor: CValuesRef<*>?, RequestedBufferSize: UInt): Unit = memScoped { NdrServerInitializePartial(pRpcMsg?.getPointer(this), pStubMsg?.getPointer(this), pStubDescriptor?.getPointer(this), RequestedBufferSize) }

fun NdrClientInitialize(pRpcMsg: CPointer<*>?, pStubMsg: CPointer<*>?, pStubDescriptor: CPointer<*>?, ProcNum: UInt): Unit = proc(procs, 412, "RPCRT4.dll", "NdrClientInitialize").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(pRpcMsg), address(pStubMsg), address(pStubDescriptor), ProcNum.toInt())

fun NdrClientInitialize(pRpcMsg: CValuesRef<*>?, pStubMsg: CValuesRef<*>?, pStubDescriptor: CValuesRef<*>?, ProcNum: UInt): Unit = memScoped { NdrClientInitialize(pRpcMsg?.getPointer(this), pStubMsg?.getPointer(this), pStubDescriptor?.getPointer(this), ProcNum) }

fun NdrServerInitialize(pRpcMsg: CPointer<*>?, pStubMsg: CPointer<*>?, pStubDescriptor: CPointer<*>?): COpaquePointer? = proc(procs, 413, "RPCRT4.dll", "NdrServerInitialize").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pRpcMsg), address(pStubMsg), address(pStubDescriptor)).toCPointer<COpaque>()

fun NdrServerInitialize(pRpcMsg: CValuesRef<*>?, pStubMsg: CValuesRef<*>?, pStubDescriptor: CValuesRef<*>?): COpaquePointer? = memScoped { NdrServerInitialize(pRpcMsg?.getPointer(this), pStubMsg?.getPointer(this), pStubDescriptor?.getPointer(this)) }

fun NdrServerInitializeUnmarshall(pStubMsg: CPointer<*>?, pStubDescriptor: CPointer<*>?, pRpcMsg: CPointer<*>?): COpaquePointer? = proc(procs, 414, "RPCRT4.dll", "NdrServerInitializeUnmarshall").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pStubDescriptor), address(pRpcMsg)).toCPointer<COpaque>()

fun NdrServerInitializeUnmarshall(pStubMsg: CValuesRef<*>?, pStubDescriptor: CValuesRef<*>?, pRpcMsg: CValuesRef<*>?): COpaquePointer? = memScoped { NdrServerInitializeUnmarshall(pStubMsg?.getPointer(this), pStubDescriptor?.getPointer(this), pRpcMsg?.getPointer(this)) }

fun NdrServerInitializeMarshall(pRpcMsg: CPointer<*>?, pStubMsg: CPointer<*>?): Unit = proc(procs, 415, "RPCRT4.dll", "NdrServerInitializeMarshall").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pRpcMsg), address(pStubMsg))

fun NdrServerInitializeMarshall(pRpcMsg: CValuesRef<*>?, pStubMsg: CValuesRef<*>?): Unit = memScoped { NdrServerInitializeMarshall(pRpcMsg?.getPointer(this), pStubMsg?.getPointer(this)) }

fun NdrGetBuffer(pStubMsg: CPointer<*>?, BufferLength: UInt, Handle: CPointer<*>?): COpaquePointer? = proc(procs, 416, "RPCRT4.dll", "NdrGetBuffer").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(pStubMsg), BufferLength.toInt(), address(Handle)).toCPointer<COpaque>()

fun NdrGetBuffer(pStubMsg: CValuesRef<*>?, BufferLength: UInt, Handle: CValuesRef<*>?): COpaquePointer? = memScoped { NdrGetBuffer(pStubMsg?.getPointer(this), BufferLength, Handle?.getPointer(this)) }

fun NdrNsGetBuffer(pStubMsg: CPointer<*>?, BufferLength: UInt, Handle: CPointer<*>?): COpaquePointer? = proc(procs, 417, "RPCRT4.dll", "NdrNsGetBuffer").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(pStubMsg), BufferLength.toInt(), address(Handle)).toCPointer<COpaque>()

fun NdrNsGetBuffer(pStubMsg: CValuesRef<*>?, BufferLength: UInt, Handle: CValuesRef<*>?): COpaquePointer? = memScoped { NdrNsGetBuffer(pStubMsg?.getPointer(this), BufferLength, Handle?.getPointer(this)) }

fun NdrSendReceive(pStubMsg: CPointer<*>?, pBufferEnd: CPointer<*>?): COpaquePointer? = proc(procs, 418, "RPCRT4.dll", "NdrSendReceive").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pStubMsg), address(pBufferEnd)).toCPointer<COpaque>()

fun NdrSendReceive(pStubMsg: CValuesRef<*>?, pBufferEnd: CValuesRef<*>?): COpaquePointer? = memScoped { NdrSendReceive(pStubMsg?.getPointer(this), pBufferEnd?.getPointer(this)) }

fun NdrNsSendReceive(pStubMsg: CPointer<*>?, pBufferEnd: CPointer<*>?, pAutoHandle: CPointer<*>?): COpaquePointer? = proc(procs, 419, "RPCRT4.dll", "NdrNsSendReceive").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pStubMsg), address(pBufferEnd), address(pAutoHandle)).toCPointer<COpaque>()

fun NdrNsSendReceive(pStubMsg: CValuesRef<*>?, pBufferEnd: CValuesRef<*>?, pAutoHandle: CValuesRef<*>?): COpaquePointer? = memScoped { NdrNsSendReceive(pStubMsg?.getPointer(this), pBufferEnd?.getPointer(this), pAutoHandle?.getPointer(this)) }

fun NdrFreeBuffer(pStubMsg: CPointer<*>?): Unit = proc(procs, 420, "RPCRT4.dll", "NdrFreeBuffer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pStubMsg))

fun NdrFreeBuffer(pStubMsg: CValuesRef<*>?): Unit = memScoped { NdrFreeBuffer(pStubMsg?.getPointer(this)) }

fun NdrGetDcomProtocolVersion(pStubMsg: CPointer<*>?, pVersion: CPointer<*>?): Int = proc(procs, 421, "RPCRT4.dll", "NdrGetDcomProtocolVersion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStubMsg), address(pVersion))

fun NdrGetDcomProtocolVersion(pStubMsg: CValuesRef<*>?, pVersion: CValuesRef<*>?): Int = memScoped { NdrGetDcomProtocolVersion(pStubMsg?.getPointer(this), pVersion?.getPointer(this)) }

fun NdrAsyncServerCall(pRpcMsg: CPointer<*>?): Unit = proc(procs, 422, "RPCRT4.dll", "NdrAsyncServerCall").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRpcMsg))

fun NdrAsyncServerCall(pRpcMsg: CValuesRef<*>?): Unit = memScoped { NdrAsyncServerCall(pRpcMsg?.getPointer(this)) }

fun NdrDcomAsyncStubCall(pThis: CPointer<*>?, pChannel: CPointer<*>?, pRpcMsg: CPointer<*>?, pdwStubPhase: CPointer<*>?): Int = proc(procs, 423, "RPCRT4.dll", "NdrDcomAsyncStubCall").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pThis), address(pChannel), address(pRpcMsg), address(pdwStubPhase))

fun NdrDcomAsyncStubCall(pThis: CValuesRef<*>?, pChannel: CValuesRef<*>?, pRpcMsg: CValuesRef<*>?, pdwStubPhase: CValuesRef<*>?): Int = memScoped { NdrDcomAsyncStubCall(pThis?.getPointer(this), pChannel?.getPointer(this), pRpcMsg?.getPointer(this), pdwStubPhase?.getPointer(this)) }

fun NdrStubCall2(pThis: CPointer<*>?, pChannel: CPointer<*>?, pRpcMsg: CPointer<*>?, pdwStubPhase: CPointer<*>?): Int = proc(procs, 424, "RPCRT4.dll", "NdrStubCall2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pThis), address(pChannel), address(pRpcMsg), address(pdwStubPhase))

fun NdrStubCall2(pThis: CValuesRef<*>?, pChannel: CValuesRef<*>?, pRpcMsg: CValuesRef<*>?, pdwStubPhase: CValuesRef<*>?): Int = memScoped { NdrStubCall2(pThis?.getPointer(this), pChannel?.getPointer(this), pRpcMsg?.getPointer(this), pdwStubPhase?.getPointer(this)) }

fun NdrServerCall2(pRpcMsg: CPointer<*>?): Unit = proc(procs, 425, "RPCRT4.dll", "NdrServerCall2").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRpcMsg))

fun NdrServerCall2(pRpcMsg: CValuesRef<*>?): Unit = memScoped { NdrServerCall2(pRpcMsg?.getPointer(this)) }

fun NdrMapCommAndFaultStatus(pStubMsg: CPointer<*>?, pCommStatus: CPointer<*>?, pFaultStatus: CPointer<*>?, Status: Int): Int = proc(procs, 426, "RPCRT4.dll", "NdrMapCommAndFaultStatus").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pStubMsg), address(pCommStatus), address(pFaultStatus), Status)

fun NdrMapCommAndFaultStatus(pStubMsg: CValuesRef<*>?, pCommStatus: CValuesRef<*>?, pFaultStatus: CValuesRef<*>?, Status: Int): Int = memScoped { NdrMapCommAndFaultStatus(pStubMsg?.getPointer(this), pCommStatus?.getPointer(this), pFaultStatus?.getPointer(this), Status) }

fun RpcSsAllocate(Size: ULong): COpaquePointer? = proc(procs, 427, "RPCRT4.dll", "RpcSsAllocate").toCPointer<CFunction<(Long) -> Long>>()!!(Size.toLong()).toCPointer<COpaque>()

fun RpcSsDisableAllocate(): Unit = proc(procs, 428, "RPCRT4.dll", "RpcSsDisableAllocate").toCPointer<CFunction<() -> Unit>>()!!()

fun RpcSsEnableAllocate(): Unit = proc(procs, 429, "RPCRT4.dll", "RpcSsEnableAllocate").toCPointer<CFunction<() -> Unit>>()!!()

fun RpcSsFree(NodeToFree: CPointer<*>?): Unit = proc(procs, 430, "RPCRT4.dll", "RpcSsFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(NodeToFree))

fun RpcSsFree(NodeToFree: CValuesRef<*>?): Unit = memScoped { RpcSsFree(NodeToFree?.getPointer(this)) }

fun RpcSsGetThreadHandle(): COpaquePointer? = proc(procs, 431, "RPCRT4.dll", "RpcSsGetThreadHandle").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun RpcSsSetClientAllocFree(ClientAlloc: CPointer<*>?, ClientFree: CPointer<*>?): Unit = proc(procs, 432, "RPCRT4.dll", "RpcSsSetClientAllocFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(ClientAlloc), address(ClientFree))

fun RpcSsSetClientAllocFree(ClientAlloc: CValuesRef<*>?, ClientFree: CValuesRef<*>?): Unit = memScoped { RpcSsSetClientAllocFree(ClientAlloc?.getPointer(this), ClientFree?.getPointer(this)) }

fun RpcSsSetThreadHandle(Id: CPointer<*>?): Unit = proc(procs, 433, "RPCRT4.dll", "RpcSsSetThreadHandle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Id))

fun RpcSsSetThreadHandle(Id: CValuesRef<*>?): Unit = memScoped { RpcSsSetThreadHandle(Id?.getPointer(this)) }

fun RpcSsSwapClientAllocFree(ClientAlloc: CPointer<*>?, ClientFree: CPointer<*>?, OldClientAlloc: CPointer<*>?, OldClientFree: CPointer<*>?): Unit = proc(procs, 434, "RPCRT4.dll", "RpcSsSwapClientAllocFree").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(ClientAlloc), address(ClientFree), address(OldClientAlloc), address(OldClientFree))

fun RpcSsSwapClientAllocFree(ClientAlloc: CValuesRef<*>?, ClientFree: CValuesRef<*>?, OldClientAlloc: CValuesRef<*>?, OldClientFree: CValuesRef<*>?): Unit = memScoped { RpcSsSwapClientAllocFree(ClientAlloc?.getPointer(this), ClientFree?.getPointer(this), OldClientAlloc?.getPointer(this), OldClientFree?.getPointer(this)) }

fun RpcSmAllocate(Size: ULong, pStatus: CPointer<*>?): COpaquePointer? = proc(procs, 435, "RPCRT4.dll", "RpcSmAllocate").toCPointer<CFunction<(Long, Long) -> Long>>()!!(Size.toLong(), address(pStatus)).toCPointer<COpaque>()

fun RpcSmAllocate(Size: ULong, pStatus: CValuesRef<*>?): COpaquePointer? = memScoped { RpcSmAllocate(Size, pStatus?.getPointer(this)) }

fun RpcSmClientFree(pNodeToFree: CPointer<*>?): Int = proc(procs, 436, "RPCRT4.dll", "RpcSmClientFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pNodeToFree))

fun RpcSmClientFree(pNodeToFree: CValuesRef<*>?): Int = memScoped { RpcSmClientFree(pNodeToFree?.getPointer(this)) }

fun RpcSmDestroyClientContext(ContextHandle: CPointer<*>?): Int = proc(procs, 437, "RPCRT4.dll", "RpcSmDestroyClientContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(ContextHandle))

fun RpcSmDestroyClientContext(ContextHandle: CValuesRef<*>?): Int = memScoped { RpcSmDestroyClientContext(ContextHandle?.getPointer(this)) }

fun RpcSmDisableAllocate(): Int = proc(procs, 438, "RPCRT4.dll", "RpcSmDisableAllocate").toCPointer<CFunction<() -> Int>>()!!()

fun RpcSmEnableAllocate(): Int = proc(procs, 439, "RPCRT4.dll", "RpcSmEnableAllocate").toCPointer<CFunction<() -> Int>>()!!()

fun RpcSmFree(NodeToFree: CPointer<*>?): Int = proc(procs, 440, "RPCRT4.dll", "RpcSmFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(NodeToFree))

fun RpcSmFree(NodeToFree: CValuesRef<*>?): Int = memScoped { RpcSmFree(NodeToFree?.getPointer(this)) }

fun RpcSmGetThreadHandle(pStatus: CPointer<*>?): COpaquePointer? = proc(procs, 441, "RPCRT4.dll", "RpcSmGetThreadHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(pStatus)).toCPointer<COpaque>()

fun RpcSmGetThreadHandle(pStatus: CValuesRef<*>?): COpaquePointer? = memScoped { RpcSmGetThreadHandle(pStatus?.getPointer(this)) }

fun RpcSmSetClientAllocFree(ClientAlloc: CPointer<*>?, ClientFree: CPointer<*>?): Int = proc(procs, 442, "RPCRT4.dll", "RpcSmSetClientAllocFree").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ClientAlloc), address(ClientFree))

fun RpcSmSetClientAllocFree(ClientAlloc: CValuesRef<*>?, ClientFree: CValuesRef<*>?): Int = memScoped { RpcSmSetClientAllocFree(ClientAlloc?.getPointer(this), ClientFree?.getPointer(this)) }

fun RpcSmSetThreadHandle(Id: CPointer<*>?): Int = proc(procs, 443, "RPCRT4.dll", "RpcSmSetThreadHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(Id))

fun RpcSmSetThreadHandle(Id: CValuesRef<*>?): Int = memScoped { RpcSmSetThreadHandle(Id?.getPointer(this)) }

fun RpcSmSwapClientAllocFree(ClientAlloc: CPointer<*>?, ClientFree: CPointer<*>?, OldClientAlloc: CPointer<*>?, OldClientFree: CPointer<*>?): Int = proc(procs, 444, "RPCRT4.dll", "RpcSmSwapClientAllocFree").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ClientAlloc), address(ClientFree), address(OldClientAlloc), address(OldClientFree))

fun RpcSmSwapClientAllocFree(ClientAlloc: CValuesRef<*>?, ClientFree: CValuesRef<*>?, OldClientAlloc: CValuesRef<*>?, OldClientFree: CValuesRef<*>?): Int = memScoped { RpcSmSwapClientAllocFree(ClientAlloc?.getPointer(this), ClientFree?.getPointer(this), OldClientAlloc?.getPointer(this), OldClientFree?.getPointer(this)) }

fun NdrRpcSsEnableAllocate(pMessage: CPointer<*>?): Unit = proc(procs, 445, "RPCRT4.dll", "NdrRpcSsEnableAllocate").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMessage))

fun NdrRpcSsEnableAllocate(pMessage: CValuesRef<*>?): Unit = memScoped { NdrRpcSsEnableAllocate(pMessage?.getPointer(this)) }

fun NdrRpcSsDisableAllocate(pMessage: CPointer<*>?): Unit = proc(procs, 446, "RPCRT4.dll", "NdrRpcSsDisableAllocate").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMessage))

fun NdrRpcSsDisableAllocate(pMessage: CValuesRef<*>?): Unit = memScoped { NdrRpcSsDisableAllocate(pMessage?.getPointer(this)) }

fun NdrRpcSmSetClientToOsf(pMessage: CPointer<*>?): Unit = proc(procs, 447, "RPCRT4.dll", "NdrRpcSmSetClientToOsf").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMessage))

fun NdrRpcSmSetClientToOsf(pMessage: CValuesRef<*>?): Unit = memScoped { NdrRpcSmSetClientToOsf(pMessage?.getPointer(this)) }

fun NdrRpcSmClientAllocate(Size: ULong): COpaquePointer? = proc(procs, 448, "RPCRT4.dll", "NdrRpcSmClientAllocate").toCPointer<CFunction<(Long) -> Long>>()!!(Size.toLong()).toCPointer<COpaque>()

fun NdrRpcSmClientFree(NodeToFree: CPointer<*>?): Unit = proc(procs, 449, "RPCRT4.dll", "NdrRpcSmClientFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(NodeToFree))

fun NdrRpcSmClientFree(NodeToFree: CValuesRef<*>?): Unit = memScoped { NdrRpcSmClientFree(NodeToFree?.getPointer(this)) }

fun NdrRpcSsDefaultAllocate(Size: ULong): COpaquePointer? = proc(procs, 450, "RPCRT4.dll", "NdrRpcSsDefaultAllocate").toCPointer<CFunction<(Long) -> Long>>()!!(Size.toLong()).toCPointer<COpaque>()

fun NdrRpcSsDefaultFree(NodeToFree: CPointer<*>?): Unit = proc(procs, 451, "RPCRT4.dll", "NdrRpcSsDefaultFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(NodeToFree))

fun NdrRpcSsDefaultFree(NodeToFree: CValuesRef<*>?): Unit = memScoped { NdrRpcSsDefaultFree(NodeToFree?.getPointer(this)) }

fun NdrFullPointerXlatInit(NumberOfPointers: UInt, XlatSide: Int): COpaquePointer? = proc(procs, 452, "RPCRT4.dll", "NdrFullPointerXlatInit").toCPointer<CFunction<(Int, Int) -> Long>>()!!(NumberOfPointers.toInt(), XlatSide).toCPointer<COpaque>()

fun NdrFullPointerXlatFree(pXlatTables: CPointer<*>?): Unit = proc(procs, 453, "RPCRT4.dll", "NdrFullPointerXlatFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pXlatTables))

fun NdrFullPointerXlatFree(pXlatTables: CValuesRef<*>?): Unit = memScoped { NdrFullPointerXlatFree(pXlatTables?.getPointer(this)) }

fun NdrAllocate(pStubMsg: CPointer<*>?, Len: ULong): COpaquePointer? = proc(procs, 454, "RPCRT4.dll", "NdrAllocate").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pStubMsg), Len.toLong()).toCPointer<COpaque>()

fun NdrAllocate(pStubMsg: CValuesRef<*>?, Len: ULong): COpaquePointer? = memScoped { NdrAllocate(pStubMsg?.getPointer(this), Len) }

fun NdrClearOutParameters(pStubMsg: CPointer<*>?, pFormat: CPointer<*>?, ArgAddr: CPointer<*>?): Unit = proc(procs, 455, "RPCRT4.dll", "NdrClearOutParameters").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(pFormat), address(ArgAddr))

fun NdrClearOutParameters(pStubMsg: CValuesRef<*>?, pFormat: CValuesRef<*>?, ArgAddr: CValuesRef<*>?): Unit = memScoped { NdrClearOutParameters(pStubMsg?.getPointer(this), pFormat?.getPointer(this), ArgAddr?.getPointer(this)) }

fun NdrOleAllocate(Size: ULong): COpaquePointer? = proc(procs, 456, "RPCRT4.dll", "NdrOleAllocate").toCPointer<CFunction<(Long) -> Long>>()!!(Size.toLong()).toCPointer<COpaque>()

fun NdrOleFree(NodeToFree: CPointer<*>?): Unit = proc(procs, 457, "RPCRT4.dll", "NdrOleFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(NodeToFree))

fun NdrOleFree(NodeToFree: CValuesRef<*>?): Unit = memScoped { NdrOleFree(NodeToFree?.getPointer(this)) }

fun NdrGetUserMarshalInfo(pFlags: CPointer<*>?, InformationLevel: UInt, pMarshalInfo: CPointer<*>?): Int = proc(procs, 458, "RPCRT4.dll", "NdrGetUserMarshalInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pFlags), InformationLevel.toInt(), address(pMarshalInfo))

fun NdrGetUserMarshalInfo(pFlags: CValuesRef<*>?, InformationLevel: UInt, pMarshalInfo: CValuesRef<*>?): Int = memScoped { NdrGetUserMarshalInfo(pFlags?.getPointer(this), InformationLevel, pMarshalInfo?.getPointer(this)) }

fun NdrCreateServerInterfaceFromStub(pStub: CPointer<*>?, pServerIf: CPointer<*>?): Int = proc(procs, 459, "RPCRT4.dll", "NdrCreateServerInterfaceFromStub").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStub), address(pServerIf))

fun NdrCreateServerInterfaceFromStub(pStub: CValuesRef<*>?, pServerIf: CValuesRef<*>?): Int = memScoped { NdrCreateServerInterfaceFromStub(pStub?.getPointer(this), pServerIf?.getPointer(this)) }

fun Ndr64AsyncServerCall64(pRpcMsg: CPointer<*>?): Unit = proc(procs, 460, "RPCRT4.dll", "Ndr64AsyncServerCall64").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRpcMsg))

fun Ndr64AsyncServerCall64(pRpcMsg: CValuesRef<*>?): Unit = memScoped { Ndr64AsyncServerCall64(pRpcMsg?.getPointer(this)) }

fun Ndr64AsyncServerCallAll(pRpcMsg: CPointer<*>?): Unit = proc(procs, 461, "RPCRT4.dll", "Ndr64AsyncServerCallAll").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRpcMsg))

fun Ndr64AsyncServerCallAll(pRpcMsg: CValuesRef<*>?): Unit = memScoped { Ndr64AsyncServerCallAll(pRpcMsg?.getPointer(this)) }

fun Ndr64DcomAsyncStubCall(pThis: CPointer<*>?, pChannel: CPointer<*>?, pRpcMsg: CPointer<*>?, pdwStubPhase: CPointer<*>?): Int = proc(procs, 462, "RPCRT4.dll", "Ndr64DcomAsyncStubCall").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pThis), address(pChannel), address(pRpcMsg), address(pdwStubPhase))

fun Ndr64DcomAsyncStubCall(pThis: CValuesRef<*>?, pChannel: CValuesRef<*>?, pRpcMsg: CValuesRef<*>?, pdwStubPhase: CValuesRef<*>?): Int = memScoped { Ndr64DcomAsyncStubCall(pThis?.getPointer(this), pChannel?.getPointer(this), pRpcMsg?.getPointer(this), pdwStubPhase?.getPointer(this)) }

fun NdrStubCall3(pThis: CPointer<*>?, pChannel: CPointer<*>?, pRpcMsg: CPointer<*>?, pdwStubPhase: CPointer<*>?): Int = proc(procs, 463, "RPCRT4.dll", "NdrStubCall3").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pThis), address(pChannel), address(pRpcMsg), address(pdwStubPhase))

fun NdrStubCall3(pThis: CValuesRef<*>?, pChannel: CValuesRef<*>?, pRpcMsg: CValuesRef<*>?, pdwStubPhase: CValuesRef<*>?): Int = memScoped { NdrStubCall3(pThis?.getPointer(this), pChannel?.getPointer(this), pRpcMsg?.getPointer(this), pdwStubPhase?.getPointer(this)) }

fun NdrServerCallAll(pRpcMsg: CPointer<*>?): Unit = proc(procs, 464, "RPCRT4.dll", "NdrServerCallAll").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRpcMsg))

fun NdrServerCallAll(pRpcMsg: CValuesRef<*>?): Unit = memScoped { NdrServerCallAll(pRpcMsg?.getPointer(this)) }

fun NdrServerCallNdr64(pRpcMsg: CPointer<*>?): Unit = proc(procs, 465, "RPCRT4.dll", "NdrServerCallNdr64").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRpcMsg))

fun NdrServerCallNdr64(pRpcMsg: CValuesRef<*>?): Unit = memScoped { NdrServerCallNdr64(pRpcMsg?.getPointer(this)) }

fun NdrPartialIgnoreClientMarshall(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?): Unit = proc(procs, 466, "RPCRT4.dll", "NdrPartialIgnoreClientMarshall").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory))

fun NdrPartialIgnoreClientMarshall(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?): Unit = memScoped { NdrPartialIgnoreClientMarshall(pStubMsg?.getPointer(this), pMemory?.getPointer(this)) }

fun NdrPartialIgnoreServerUnmarshall(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?): Unit = proc(procs, 467, "RPCRT4.dll", "NdrPartialIgnoreServerUnmarshall").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pStubMsg), address(ppMemory))

fun NdrPartialIgnoreServerUnmarshall(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?): Unit = memScoped { NdrPartialIgnoreServerUnmarshall(pStubMsg?.getPointer(this), ppMemory?.getPointer(this)) }

fun NdrPartialIgnoreClientBufferSize(pStubMsg: CPointer<*>?, pMemory: CPointer<*>?): Unit = proc(procs, 468, "RPCRT4.dll", "NdrPartialIgnoreClientBufferSize").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pStubMsg), address(pMemory))

fun NdrPartialIgnoreClientBufferSize(pStubMsg: CValuesRef<*>?, pMemory: CValuesRef<*>?): Unit = memScoped { NdrPartialIgnoreClientBufferSize(pStubMsg?.getPointer(this), pMemory?.getPointer(this)) }

fun NdrPartialIgnoreServerInitialize(pStubMsg: CPointer<*>?, ppMemory: CPointer<*>?, pFormat: CPointer<*>?): Unit = proc(procs, 469, "RPCRT4.dll", "NdrPartialIgnoreServerInitialize").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pStubMsg), address(ppMemory), address(pFormat))

fun NdrPartialIgnoreServerInitialize(pStubMsg: CValuesRef<*>?, ppMemory: CValuesRef<*>?, pFormat: CValuesRef<*>?): Unit = memScoped { NdrPartialIgnoreServerInitialize(pStubMsg?.getPointer(this), ppMemory?.getPointer(this), pFormat?.getPointer(this)) }

fun RpcUserFree(AsyncHandle: CPointer<*>?, pBuffer: CPointer<*>?): Unit = proc(procs, 470, "RPCRT4.dll", "RpcUserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(AsyncHandle), address(pBuffer))

fun RpcUserFree(AsyncHandle: CValuesRef<*>?, pBuffer: CValuesRef<*>?): Unit = memScoped { RpcUserFree(AsyncHandle?.getPointer(this), pBuffer?.getPointer(this)) }

fun MesEncodeIncrementalHandleCreate(UserState: CPointer<*>?, AllocFn: CPointer<*>?, WriteFn: CPointer<*>?, pHandle: CPointer<*>?): Int = proc(procs, 471, "RPCRT4.dll", "MesEncodeIncrementalHandleCreate").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(UserState), address(AllocFn), address(WriteFn), address(pHandle))

fun MesEncodeIncrementalHandleCreate(UserState: CValuesRef<*>?, AllocFn: CValuesRef<*>?, WriteFn: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { MesEncodeIncrementalHandleCreate(UserState?.getPointer(this), AllocFn?.getPointer(this), WriteFn?.getPointer(this), pHandle?.getPointer(this)) }

fun MesDecodeIncrementalHandleCreate(UserState: CPointer<*>?, ReadFn: CPointer<*>?, pHandle: CPointer<*>?): Int = proc(procs, 472, "RPCRT4.dll", "MesDecodeIncrementalHandleCreate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UserState), address(ReadFn), address(pHandle))

fun MesDecodeIncrementalHandleCreate(UserState: CValuesRef<*>?, ReadFn: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { MesDecodeIncrementalHandleCreate(UserState?.getPointer(this), ReadFn?.getPointer(this), pHandle?.getPointer(this)) }

fun MesIncrementalHandleReset(Handle: CPointer<*>?, UserState: CPointer<*>?, AllocFn: CPointer<*>?, WriteFn: CPointer<*>?, ReadFn: CPointer<*>?, Operation: Int): Int = proc(procs, 473, "RPCRT4.dll", "MesIncrementalHandleReset").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(Handle), address(UserState), address(AllocFn), address(WriteFn), address(ReadFn), Operation)

fun MesIncrementalHandleReset(Handle: CValuesRef<*>?, UserState: CValuesRef<*>?, AllocFn: CValuesRef<*>?, WriteFn: CValuesRef<*>?, ReadFn: CValuesRef<*>?, Operation: Int): Int = memScoped { MesIncrementalHandleReset(Handle?.getPointer(this), UserState?.getPointer(this), AllocFn?.getPointer(this), WriteFn?.getPointer(this), ReadFn?.getPointer(this), Operation) }

fun MesEncodeFixedBufferHandleCreate(pBuffer: CPointer<*>?, BufferSize: UInt, pEncodedSize: CPointer<*>?, pHandle: CPointer<*>?): Int = proc(procs, 474, "RPCRT4.dll", "MesEncodeFixedBufferHandleCreate").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pBuffer), BufferSize.toInt(), address(pEncodedSize), address(pHandle))

fun MesEncodeFixedBufferHandleCreate(pBuffer: CValuesRef<*>?, BufferSize: UInt, pEncodedSize: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { MesEncodeFixedBufferHandleCreate(pBuffer?.getPointer(this), BufferSize, pEncodedSize?.getPointer(this), pHandle?.getPointer(this)) }

fun MesEncodeDynBufferHandleCreate(pBuffer: CPointer<*>?, pEncodedSize: CPointer<*>?, pHandle: CPointer<*>?): Int = proc(procs, 475, "RPCRT4.dll", "MesEncodeDynBufferHandleCreate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pBuffer), address(pEncodedSize), address(pHandle))

fun MesEncodeDynBufferHandleCreate(pBuffer: CValuesRef<*>?, pEncodedSize: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { MesEncodeDynBufferHandleCreate(pBuffer?.getPointer(this), pEncodedSize?.getPointer(this), pHandle?.getPointer(this)) }

fun MesDecodeBufferHandleCreate(Buffer: CPointer<*>?, BufferSize: UInt, pHandle: CPointer<*>?): Int = proc(procs, 476, "RPCRT4.dll", "MesDecodeBufferHandleCreate").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Buffer), BufferSize.toInt(), address(pHandle))

fun MesDecodeBufferHandleCreate(Buffer: CValuesRef<*>?, BufferSize: UInt, pHandle: CValuesRef<*>?): Int = memScoped { MesDecodeBufferHandleCreate(Buffer?.getPointer(this), BufferSize, pHandle?.getPointer(this)) }

fun MesBufferHandleReset(Handle: CPointer<*>?, HandleStyle: UInt, Operation: Int, pBuffer: CPointer<*>?, BufferSize: UInt, pEncodedSize: CPointer<*>?): Int = proc(procs, 477, "RPCRT4.dll", "MesBufferHandleReset").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(Handle), HandleStyle.toInt(), Operation, address(pBuffer), BufferSize.toInt(), address(pEncodedSize))

fun MesBufferHandleReset(Handle: CValuesRef<*>?, HandleStyle: UInt, Operation: Int, pBuffer: CValuesRef<*>?, BufferSize: UInt, pEncodedSize: CValuesRef<*>?): Int = memScoped { MesBufferHandleReset(Handle?.getPointer(this), HandleStyle, Operation, pBuffer?.getPointer(this), BufferSize, pEncodedSize?.getPointer(this)) }

fun MesHandleFree(Handle: CPointer<*>?): Int = proc(procs, 478, "RPCRT4.dll", "MesHandleFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle))

fun MesHandleFree(Handle: CValuesRef<*>?): Int = memScoped { MesHandleFree(Handle?.getPointer(this)) }

fun MesInqProcEncodingId(Handle: CPointer<*>?, pInterfaceId: CPointer<*>?, pProcNum: CPointer<*>?): Int = proc(procs, 479, "RPCRT4.dll", "MesInqProcEncodingId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Handle), address(pInterfaceId), address(pProcNum))

fun MesInqProcEncodingId(Handle: CValuesRef<*>?, pInterfaceId: CValuesRef<*>?, pProcNum: CValuesRef<*>?): Int = memScoped { MesInqProcEncodingId(Handle?.getPointer(this), pInterfaceId?.getPointer(this), pProcNum?.getPointer(this)) }

fun NdrMesSimpleTypeAlignSize(param0: CPointer<*>?): ULong = proc(procs, 480, "RPCRT4.dll", "NdrMesSimpleTypeAlignSize").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toULong()

fun NdrMesSimpleTypeAlignSize(param0: CValuesRef<*>?): ULong = memScoped { NdrMesSimpleTypeAlignSize(param0?.getPointer(this)) }

fun NdrMesSimpleTypeDecode(Handle: CPointer<*>?, pObject: CPointer<*>?, Size: Short): Unit = proc(procs, 481, "RPCRT4.dll", "NdrMesSimpleTypeDecode").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(Handle), address(pObject), Size.toInt())

fun NdrMesSimpleTypeDecode(Handle: CValuesRef<*>?, pObject: CValuesRef<*>?, Size: Short): Unit = memScoped { NdrMesSimpleTypeDecode(Handle?.getPointer(this), pObject?.getPointer(this), Size) }

fun NdrMesSimpleTypeEncode(Handle: CPointer<*>?, pStubDesc: CPointer<*>?, pObject: CPointer<*>?, Size: Short): Unit = proc(procs, 482, "RPCRT4.dll", "NdrMesSimpleTypeEncode").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(Handle), address(pStubDesc), address(pObject), Size.toInt())

fun NdrMesSimpleTypeEncode(Handle: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pObject: CValuesRef<*>?, Size: Short): Unit = memScoped { NdrMesSimpleTypeEncode(Handle?.getPointer(this), pStubDesc?.getPointer(this), pObject?.getPointer(this), Size) }

fun NdrMesTypeAlignSize(Handle: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): ULong = proc(procs, 483, "RPCRT4.dll", "NdrMesTypeAlignSize").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(Handle), address(pStubDesc), address(pFormatString), address(pObject)).toULong()

fun NdrMesTypeAlignSize(Handle: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): ULong = memScoped { NdrMesTypeAlignSize(Handle?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesTypeEncode(Handle: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): Unit = proc(procs, 484, "RPCRT4.dll", "NdrMesTypeEncode").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(Handle), address(pStubDesc), address(pFormatString), address(pObject))

fun NdrMesTypeEncode(Handle: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeEncode(Handle?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesTypeDecode(Handle: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): Unit = proc(procs, 485, "RPCRT4.dll", "NdrMesTypeDecode").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(Handle), address(pStubDesc), address(pFormatString), address(pObject))

fun NdrMesTypeDecode(Handle: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeDecode(Handle?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesTypeAlignSize2(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): ULong = proc(procs, 486, "RPCRT4.dll", "NdrMesTypeAlignSize2").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(address(Handle), address(pPicklingInfo), address(pStubDesc), address(pFormatString), address(pObject)).toULong()

fun NdrMesTypeAlignSize2(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): ULong = memScoped { NdrMesTypeAlignSize2(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesTypeEncode2(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): Unit = proc(procs, 487, "RPCRT4.dll", "NdrMesTypeEncode2").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(Handle), address(pPicklingInfo), address(pStubDesc), address(pFormatString), address(pObject))

fun NdrMesTypeEncode2(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeEncode2(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesTypeDecode2(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): Unit = proc(procs, 488, "RPCRT4.dll", "NdrMesTypeDecode2").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(Handle), address(pPicklingInfo), address(pStubDesc), address(pFormatString), address(pObject))

fun NdrMesTypeDecode2(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeDecode2(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesTypeFree2(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?, pObject: CPointer<*>?): Unit = proc(procs, 489, "RPCRT4.dll", "NdrMesTypeFree2").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(Handle), address(pPicklingInfo), address(pStubDesc), address(pFormatString), address(pObject))

fun NdrMesTypeFree2(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeFree2(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this), pObject?.getPointer(this)) }

fun NdrMesProcEncodeDecode(Handle: CPointer<*>?, pStubDesc: CPointer<*>?, pFormatString: CPointer<*>?): Unit = proc(procs, 490, "RPCRT4.dll", "NdrMesProcEncodeDecode").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(Handle), address(pStubDesc), address(pFormatString))

fun NdrMesProcEncodeDecode(Handle: CValuesRef<*>?, pStubDesc: CValuesRef<*>?, pFormatString: CValuesRef<*>?): Unit = memScoped { NdrMesProcEncodeDecode(Handle?.getPointer(this), pStubDesc?.getPointer(this), pFormatString?.getPointer(this)) }

fun NdrMesTypeAlignSize3(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pProxyInfo: CPointer<*>?, ArrTypeOffset: CPointer<*>?, nTypeIndex: UInt, pObject: CPointer<*>?): ULong = proc(procs, 491, "RPCRT4.dll", "NdrMesTypeAlignSize3").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Long>>()!!(address(Handle), address(pPicklingInfo), address(pProxyInfo), address(ArrTypeOffset), nTypeIndex.toInt(), address(pObject)).toULong()

fun NdrMesTypeAlignSize3(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?, ArrTypeOffset: CValuesRef<*>?, nTypeIndex: UInt, pObject: CValuesRef<*>?): ULong = memScoped { NdrMesTypeAlignSize3(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pProxyInfo?.getPointer(this), ArrTypeOffset?.getPointer(this), nTypeIndex, pObject?.getPointer(this)) }

fun NdrMesTypeEncode3(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pProxyInfo: CPointer<*>?, ArrTypeOffset: CPointer<*>?, nTypeIndex: UInt, pObject: CPointer<*>?): Unit = proc(procs, 492, "RPCRT4.dll", "NdrMesTypeEncode3").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(Handle), address(pPicklingInfo), address(pProxyInfo), address(ArrTypeOffset), nTypeIndex.toInt(), address(pObject))

fun NdrMesTypeEncode3(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?, ArrTypeOffset: CValuesRef<*>?, nTypeIndex: UInt, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeEncode3(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pProxyInfo?.getPointer(this), ArrTypeOffset?.getPointer(this), nTypeIndex, pObject?.getPointer(this)) }

fun NdrMesTypeDecode3(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pProxyInfo: CPointer<*>?, ArrTypeOffset: CPointer<*>?, nTypeIndex: UInt, pObject: CPointer<*>?): Unit = proc(procs, 493, "RPCRT4.dll", "NdrMesTypeDecode3").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(Handle), address(pPicklingInfo), address(pProxyInfo), address(ArrTypeOffset), nTypeIndex.toInt(), address(pObject))

fun NdrMesTypeDecode3(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?, ArrTypeOffset: CValuesRef<*>?, nTypeIndex: UInt, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeDecode3(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pProxyInfo?.getPointer(this), ArrTypeOffset?.getPointer(this), nTypeIndex, pObject?.getPointer(this)) }

fun NdrMesTypeFree3(Handle: CPointer<*>?, pPicklingInfo: CPointer<*>?, pProxyInfo: CPointer<*>?, ArrTypeOffset: CPointer<*>?, nTypeIndex: UInt, pObject: CPointer<*>?): Unit = proc(procs, 494, "RPCRT4.dll", "NdrMesTypeFree3").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(Handle), address(pPicklingInfo), address(pProxyInfo), address(ArrTypeOffset), nTypeIndex.toInt(), address(pObject))

fun NdrMesTypeFree3(Handle: CValuesRef<*>?, pPicklingInfo: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?, ArrTypeOffset: CValuesRef<*>?, nTypeIndex: UInt, pObject: CValuesRef<*>?): Unit = memScoped { NdrMesTypeFree3(Handle?.getPointer(this), pPicklingInfo?.getPointer(this), pProxyInfo?.getPointer(this), ArrTypeOffset?.getPointer(this), nTypeIndex, pObject?.getPointer(this)) }

fun NdrMesSimpleTypeDecodeAll(Handle: CPointer<*>?, pProxyInfo: CPointer<*>?, pObject: CPointer<*>?, Size: Short): Unit = proc(procs, 495, "RPCRT4.dll", "NdrMesSimpleTypeDecodeAll").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(Handle), address(pProxyInfo), address(pObject), Size.toInt())

fun NdrMesSimpleTypeDecodeAll(Handle: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?, pObject: CValuesRef<*>?, Size: Short): Unit = memScoped { NdrMesSimpleTypeDecodeAll(Handle?.getPointer(this), pProxyInfo?.getPointer(this), pObject?.getPointer(this), Size) }

fun NdrMesSimpleTypeEncodeAll(Handle: CPointer<*>?, pProxyInfo: CPointer<*>?, pObject: CPointer<*>?, Size: Short): Unit = proc(procs, 496, "RPCRT4.dll", "NdrMesSimpleTypeEncodeAll").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(Handle), address(pProxyInfo), address(pObject), Size.toInt())

fun NdrMesSimpleTypeEncodeAll(Handle: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?, pObject: CValuesRef<*>?, Size: Short): Unit = memScoped { NdrMesSimpleTypeEncodeAll(Handle?.getPointer(this), pProxyInfo?.getPointer(this), pObject?.getPointer(this), Size) }

fun NdrMesSimpleTypeAlignSizeAll(Handle: CPointer<*>?, pProxyInfo: CPointer<*>?): ULong = proc(procs, 497, "RPCRT4.dll", "NdrMesSimpleTypeAlignSizeAll").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Handle), address(pProxyInfo)).toULong()

fun NdrMesSimpleTypeAlignSizeAll(Handle: CValuesRef<*>?, pProxyInfo: CValuesRef<*>?): ULong = memScoped { NdrMesSimpleTypeAlignSizeAll(Handle?.getPointer(this), pProxyInfo?.getPointer(this)) }

fun RpcCertGeneratePrincipalNameW(Context: CPointer<*>?, Flags: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 498, "RPCRT4.dll", "RpcCertGeneratePrincipalNameW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Context), Flags.toInt(), address(pBuffer))

fun RpcCertGeneratePrincipalNameW(Context: CValuesRef<*>?, Flags: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { RpcCertGeneratePrincipalNameW(Context?.getPointer(this), Flags, pBuffer?.getPointer(this)) }

fun RpcCertGeneratePrincipalNameA(Context: CPointer<*>?, Flags: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 499, "RPCRT4.dll", "RpcCertGeneratePrincipalNameA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Context), Flags.toInt(), address(pBuffer))

fun RpcCertGeneratePrincipalNameA(Context: CValuesRef<*>?, Flags: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { RpcCertGeneratePrincipalNameA(Context?.getPointer(this), Flags, pBuffer?.getPointer(this)) }

class BinaryParam(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Size: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
}

class CLIENT_CALL_RETURN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Pointer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Simple: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class COMM_FAULT_OFFSETS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var CommOffset: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var FaultOffset: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

typealias EXPR_TOKEN = Int

const val FC_EXPR_START: Int = 0

const val FC_EXPR_ILLEGAL: Int = 0

const val FC_EXPR_CONST32: Int = 1

const val FC_EXPR_CONST64: Int = 2

const val FC_EXPR_VAR: Int = 3

const val FC_EXPR_OPER: Int = 4

const val FC_EXPR_NOOP: Int = 5

const val FC_EXPR_END: Int = 6

typealias ExtendedErrorParamTypes = Int

const val eeptAnsiString: Int = 1

const val eeptUnicodeString: Int = 2

const val eeptLongVal: Int = 3

const val eeptShortVal: Int = 4

const val eeptPointerVal: Int = 5

const val eeptNone: Int = 6

const val eeptBinary: Int = 7

class FULL_PTR_XLAT_TABLES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var RefIdToPointer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var PointerToRefId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NextRefId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var XlatSide: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class GENERIC_BINDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pfnBind: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnUnbind: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class GENERIC_BINDING_ROUTINE_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pfnBind: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnUnbind: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias GROUP_NAME_SYNTAX = UInt

const val RPC_C_NS_SYNTAX_DEFAULT: UInt = 0x0u

const val RPC_C_NS_SYNTAX_DCE: UInt = 0x3u

typealias IDL_CS_CONVERT = Int

const val IDL_CS_NO_CONVERT: Int = 0

const val IDL_CS_IN_PLACE_CONVERT: Int = 1

const val IDL_CS_NEW_BUFFER_CONVERT: Int = 2

class I_RpcProxyCallbackInterface(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var IsValidMachineFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var GetClientAddressFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetConnectionTimeoutFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var PerformCalloutFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FreeCalloutStateFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var GetClientSessionAndResourceUUIDFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ProxyFilterIfFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RpcProxyUpdatePerfCounterFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var RpcProxyUpdatePerfCounterBackendServerFn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias LRPC_SYSTEM_HANDLE_MARSHAL_DIRECTION = Int

const val MarshalDirectionMarshal: Int = 0

const val MarshalDirectionUnmarshal: Int = 1

class MALLOC_FREE_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pfnAllocate: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var pfnFree: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias MIDL_ES_CODE = Int

const val MES_ENCODE: Int = 0

const val MES_DECODE: Int = 1

const val MES_ENCODE_NDR64: Int = 2

typealias MIDL_ES_HANDLE_STYLE = Int

const val MES_INCREMENTAL_HANDLE: Int = 0

const val MES_FIXED_BUFFER_HANDLE: Int = 1

const val MES_DYNAMIC_BUFFER_HANDLE: Int = 2

class MIDL_FORMAT_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Pad: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    val Format: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class MIDL_INTERCEPTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProcFormatOffsetTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ProcCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var TypeString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class MIDL_INTERFACE_METHOD_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MethodCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MethodProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MIDL_METHOD_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MIDL_METHOD_PROPERTY_MAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Properties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MIDL_SERVER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pStubDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DispatchTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProcString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FmtStringOffset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ThunkTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pTransferSyntax: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var pSyntaxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class MIDL_STUBLESS_PROXY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pStubDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ProcFormatString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FormatStringOffset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pTransferSyntax: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var nCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var pSyntaxInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MIDL_STUB_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    class _IMPLICIT_HANDLE_INFO_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pAutoHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pPrimitiveHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pGenericBindingInfo: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var RpcInterfaceInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnAllocate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val IMPLICIT_HANDLE_INFO: _IMPLICIT_HANDLE_INFO_e__Union get() = memberAt(24L)
    var apfnNdrRundownRoutines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var aGenericBindingRoutinePairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var apfnExprEval: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var aXmitQuintuple: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pFormatTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var fCheckBounds: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pMallocFreeStruct: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var MIDLVersion: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var CommFaultOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var aUserMarshalQuadruple: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var NotifyRoutineTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var mFlags: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var CsRoutineTables: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var ProxyServerInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pExprInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
}

class MIDL_STUB_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(400, 8)

    var RpcMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BufferStart: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BufferEnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BufferMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var BufferLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var Memory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var IsClient: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
    var Pad: UByte
        get() = memberAt<UByteVar>(57L).value
        set(value) {
            memberAt<UByteVar>(57L).value = value
        }
    var uFlags2: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var ReuseBuffer: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var pAllocAllNodesContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pPointerQueueState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var IgnoreEmbeddedPointers: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var PointerBufferMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var CorrDespIncrement: UByte
        get() = memberAt<UByteVar>(96L).value
        set(value) {
            memberAt<UByteVar>(96L).value = value
        }
    var uFlags: UByte
        get() = memberAt<UByteVar>(97L).value
        set(value) {
            memberAt<UByteVar>(97L).value = value
        }
    var UniquePtrCount: UShort
        get() = memberAt<UShortVar>(98L).value
        set(value) {
            memberAt<UShortVar>(98L).value = value
        }
    var MaxCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var ActualCount: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var pfnAllocate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var StackTop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pPresentedType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pTransmitType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var SavedHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var StubDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var FullPtrXlatTables: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var FullPtrRefId: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var PointerLength: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwDestContext: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var pvDestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var SavedContextHandles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var ParamNumber: Int
        get() = memberAt<IntVar>(216L).value
        set(value) {
            memberAt<IntVar>(216L).value = value
        }
    var pRpcChannelBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var pArrayInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var SizePtrCountArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var SizePtrOffsetArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var SizePtrLengthArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var pArgQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var dwStubPhase: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var LowStackMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var pAsyncMsg: Long
        get() = memberAt<LongVar>(288L).value
        set(value) {
            memberAt<LongVar>(288L).value = value
        }
    var pCorrInfo: Long
        get() = memberAt<LongVar>(296L).value
        set(value) {
            memberAt<LongVar>(296L).value = value
        }
    var pCorrMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var pMemoryList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var pCSInfo: Long
        get() = memberAt<LongVar>(320L).value
        set(value) {
            memberAt<LongVar>(320L).value = value
        }
    var ConformanceMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var VarianceMark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(336L).value
        set(value) {
            memberAt<COpaquePointerVar>(336L).value = value
        }
    var Unused: Long
        get() = memberAt<LongVar>(344L).value
        set(value) {
            memberAt<LongVar>(344L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(352L).value
        set(value) {
            memberAt<COpaquePointerVar>(352L).value = value
        }
    var ContextHandleHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(360L).value
        set(value) {
            memberAt<COpaquePointerVar>(360L).value = value
        }
    var pUserMarshalList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(368L).value
        set(value) {
            memberAt<COpaquePointerVar>(368L).value = value
        }
    var pFullPtrFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(376L).value
        set(value) {
            memberAt<COpaquePointerVar>(376L).value = value
        }
    var Reserved51_4: Long
        get() = memberAt<LongVar>(384L).value
        set(value) {
            memberAt<LongVar>(384L).value = value
        }
    var Reserved51_5: Long
        get() = memberAt<LongVar>(392L).value
        set(value) {
            memberAt<LongVar>(392L).value = value
        }
}

class MIDL_SYNTAX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val TransferSyntax: RPC_SYNTAX_IDENTIFIER get() = memberAt(0L)
    var DispatchTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ProcString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FmtStringOffset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TypeString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var aUserMarshalQuadruple: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMethodProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pReserved2: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
}

class MIDL_TYPE_PICKLING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

class MIDL_WINRT_TYPE_SERIALIZATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TypeFormatString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FormatStringSize: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var TypeOffset: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var StubDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class NDR64_ARRAY_ELEMENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ElementMemSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_ARRAY_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_BINDINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    val Primitive: NDR64_BIND_PRIMITIVE get() = memberAt(0L)
    val Generic: NDR64_BIND_GENERIC get() = memberAt(0L)
    val Context: NDR64_BIND_CONTEXT get() = memberAt(0L)
}

class NDR64_BIND_AND_NOTIFY_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    val Binding: NDR64_BIND_CONTEXT get() = memberAt(0L)
    var NotifyIndex: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class NDR64_BIND_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var HandleType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var StackOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RoutineIndex: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Ordinal: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class NDR64_BIND_GENERIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var HandleType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var StackOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RoutineIndex: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Size: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class NDR64_BIND_PRIMITIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var HandleType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var StackOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class NDR64_BOGUS_ARRAY_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_ARRAY_FLAGS get() = memberAt(2L)
    var NumberDims: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var NumberElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Element: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_BOGUS_STRUCTURE_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_STRUCTURE_FLAGS get() = memberAt(2L)
    var Reserve: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OriginalMemberLayout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OriginalPointerLayout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var PointerLayout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class NDR64_BUFFER_ALIGN_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_CONFORMANT_STRING_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    val Header: NDR64_STRING_HEADER_FORMAT get() = memberAt(0L)
}

class NDR64_CONF_ARRAY_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_ARRAY_FLAGS get() = memberAt(2L)
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ElementSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConfDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_CONF_BOGUS_STRUCTURE_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_STRUCTURE_FLAGS get() = memberAt(2L)
    var Dimensions: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OriginalMemberLayout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OriginalPointerLayout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var PointerLayout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ConfArrayDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class NDR64_CONF_STRUCTURE_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_STRUCTURE_FLAGS get() = memberAt(2L)
    var Reserve: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ArrayDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_CONF_VAR_ARRAY_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_ARRAY_FLAGS get() = memberAt(2L)
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ElementSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConfDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var VarDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class NDR64_CONF_VAR_BOGUS_ARRAY_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val FixedArrayFormat: NDR64_BOGUS_ARRAY_HEADER_FORMAT get() = memberAt(0L)
    var ConfDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var VarDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OffsetDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class NDR64_CONSTANT_IID_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Guid: GUID get() = memberAt(4L)
}

class NDR64_CONTEXT_HANDLE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_CONTEXT_HANDLE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ContextFlags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var RundownRoutineIndex: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Ordinal: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class NDR64_EMBEDDED_COMPLEX_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserve1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserve2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_ENCAPSULATED_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var SwitchType: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var MemoryOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NDR64_EXPR_CONST32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ExprType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ConstValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_EXPR_CONST64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ExprType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ConstValue: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class NDR64_EXPR_NOOP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var ExprType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Size: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class NDR64_EXPR_OPERATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var ExprType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Operator: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CastType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class NDR64_EXPR_VAR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ExprType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var VarType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_FIXED_REPEAT_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val RepeatFormat: NDR64_REPEAT_FORMAT get() = memberAt(0L)
    var Iterations: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NDR64_FIX_ARRAY_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_ARRAY_FLAGS get() = memberAt(2L)
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TotalSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_IID_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_IID_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var IIDDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_MEMPAD_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserve1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var MemPad: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_NON_CONFORMANT_STRING_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: NDR64_STRING_HEADER_FORMAT get() = memberAt(0L)
    var TotalSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_NON_ENCAPSULATED_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var SwitchType: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Switch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NDR64_NO_REPEAT_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_PARAM_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class NDR64_PARAM_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Attributes: NDR64_PARAM_FLAGS get() = memberAt(8L)
    var Reserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var StackOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NDR64_PIPE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_PIPE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NDR64_POINTER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Pointee: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_POINTER_INSTANCE_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Offset: UInt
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

class NDR64_POINTER_REPEAT_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_PROC_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NDR64_PROC_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StackSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConstantClientBufferSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ConstantServerBufferSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var RpcFlags: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var FloatDoubleMask: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var NumberOfParams: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var ExtensionSize: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
}

class NDR64_RANGED_STRING_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Header: NDR64_STRING_HEADER_FORMAT get() = memberAt(0L)
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Min: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Max: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class NDR64_RANGE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RangeType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var MinValue: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var MaxValue: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class NDR64_RANGE_PIPE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MinValue: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MaxValue: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class NDR64_REPEAT_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Flags: NDR64_POINTER_REPEAT_FLAGS get() = memberAt(1L)
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Increment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OffsetToArray: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfPointers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NDR64_RPC_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class NDR64_SIMPLE_MEMBER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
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

class NDR64_SIMPLE_REGION_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var RegionSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_SIZED_CONFORMANT_STRING_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Header: NDR64_STRING_HEADER_FORMAT get() = memberAt(0L)
    var SizeDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR64_STRING_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_STRING_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Flags: NDR64_STRING_FLAGS get() = memberAt(1L)
    var ElementSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class NDR64_STRUCTURE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_STRUCTURE_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_STRUCTURE_FLAGS get() = memberAt(2L)
    var Reserve: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var MemorySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_SYSTEM_HANDLE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var HandleType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var DesiredAccess: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_TRANSMIT_AS_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_TRANSMIT_AS_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var RoutineIndex: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TransmittedTypeWireAlignment: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MemoryAlignment: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var PresentedTypeMemorySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TransmittedTypeBufferSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TransmittedType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class NDR64_TYPE_STRICT_CONTEXT_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RealFormatCode: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CtxtFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CtxtID: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class NDR64_UNION_ARM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var CaseValue: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Type: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NDR64_UNION_ARM_SELECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Reserved1: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Arms: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NDR64_USER_MARSHAL_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NDR64_USER_MARSHAL_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var RoutineIndex: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TransmittedTypeWireAlignment: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MemoryAlignment: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var UserTypeMemorySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TransmittedTypeBufferSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TransmittedType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class NDR64_VAR_ARRAY_HEADER_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Alignment: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Flags: NDR64_ARRAY_FLAGS get() = memberAt(2L)
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var TotalSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ElementSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var VarDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias NDR_ALLOC_ALL_NODES_CONTEXT = Long

class NDR_CS_ROUTINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pSizeConvertRoutines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pTagGettingRoutines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NDR_CS_SIZE_CONVERT_ROUTINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pfnNetSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnToNetCs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnLocalSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnFromNetCs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class NDR_EXPR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pOffset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pFormatExpr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias NDR_POINTER_QUEUE_STATE = Long

class NDR_SCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val pad: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
    var userContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class NDR_USER_MARSHAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 8)

        val Level1: NDR_USER_MARSHAL_INFO_LEVEL1 get() = memberAt(0L)
    }

    var InformationLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class NDR_USER_MARSHAL_INFO_LEVEL1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pfnAllocate: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var pfnFree: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var pRpcChannelBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(40L)
}

typealias PNDR_ASYNC_MESSAGE = Long

typealias PNDR_CORRELATION_INFO = Long

typealias PROXY_PHASE = Int

const val PROXY_CALCSIZE: Int = 0

const val PROXY_GETBUFFER: Int = 1

const val PROXY_MARSHAL: Int = 2

const val PROXY_SENDRECEIVE: Int = 3

const val PROXY_UNMARSHAL: Int = 4

class RDR_CALLOUT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var LastError: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var LastEEInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var LastCalledStage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RemoteUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var AuthType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ResourceTypePresent: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
    var SessionIdPresent: UByte
        get() = memberAt<UByteVar>(57L).value
        set(value) {
            memberAt<UByteVar>(57L).value = value
        }
    var InterfacePresent: UByte
        get() = memberAt<UByteVar>(58L).value
        set(value) {
            memberAt<UByteVar>(58L).value = value
        }
    val ResourceType: GUID get() = memberAt(60L)
    val SessionId: GUID get() = memberAt(76L)
    val Interface: RPC_SYNTAX_IDENTIFIER get() = memberAt(92L)
    var CertContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

typealias RPC_ADDRESS_CHANGE_TYPE = Int

const val PROTOCOL_NOT_LOADED: Int = 1

const val PROTOCOL_LOADED: Int = 2

const val PROTOCOL_ADDRESS_CHANGE: Int = 3

typealias RPC_ASYNC_EVENT = Int

const val RpcCallComplete: Int = 0

const val RpcSendComplete: Int = 1

const val RpcReceiveComplete: Int = 2

const val RpcClientDisconnect: Int = 3

const val RpcClientCancel: Int = 4

class RPC_ASYNC_NOTIFICATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _APC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var NotificationRoutine: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var hThread: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(8L).value
            set(value) {
                memberAt<COpaquePointerVar>(8L).value = value
            }
    }

    class _IOC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        var hIOPort: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var dwNumberOfBytesTransferred: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var dwCompletionKey: ULong
            get() = memberAt<ULongVar>(16L).value
            set(value) {
                memberAt<ULongVar>(16L).value = value
            }
        var lpOverlapped: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(24L).value
            set(value) {
                memberAt<COpaquePointerVar>(24L).value = value
            }
    }

    class _IntPtr_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var hWnd: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Msg: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
    }

    val APC: _APC_e__Struct get() = memberAt(0L)
    val IOC: _IOC_e__Struct get() = memberAt(0L)
    val IntPtr: _IntPtr_e__Struct get() = memberAt(0L)
    var hEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NotificationRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class RPC_ASYNC_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Signature: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Lock: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var StubInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var UserInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RuntimeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Event: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var NotificationType: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    val u: RPC_ASYNC_NOTIFICATION_INFO get() = memberAt(48L)
    val Reserved: CPointer<LongVar> get() = arrayMemberAt(80L)
}

typealias RPC_BINDING_HANDLE_OPTIONS_FLAGS = UInt

const val RPC_BHO_NONCAUSAL: UInt = 0x1u

const val RPC_BHO_DONTLINGER: UInt = 0x2u

class RPC_BINDING_HANDLE_OPTIONS_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ComTimeout: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CallTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RPC_BINDING_HANDLE_SECURITY_V1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerPrincName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AuthnLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSvc: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var AuthIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SecurityQos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RPC_BINDING_HANDLE_SECURITY_V1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ServerPrincName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AuthnLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSvc: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var AuthIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SecurityQos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RPC_BINDING_HANDLE_TEMPLATE_V1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _u1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Reserved: COpaquePointer?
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
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProtocolSequence: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NetworkAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var StringEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val u1: _u1_e__Union get() = memberAt(32L)
    val ObjectUuid: GUID get() = memberAt(40L)
}

class RPC_BINDING_HANDLE_TEMPLATE_V1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _u1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Reserved: COpaquePointer?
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
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProtocolSequence: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NetworkAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var StringEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val u1: _u1_e__Union get() = memberAt(32L)
    val ObjectUuid: GUID get() = memberAt(40L)
}

class RPC_BINDING_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val BindingH: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class RPC_CALL_ATTRIBUTES_V1_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ServerPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClientPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClientPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AuthenticationLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AuthenticationService: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NullSession: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class RPC_CALL_ATTRIBUTES_V1_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ServerPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClientPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClientPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AuthenticationLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AuthenticationService: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NullSession: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class RPC_CALL_ATTRIBUTES_V2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ServerPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClientPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClientPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AuthenticationLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AuthenticationService: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NullSession: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var KernelModeCaller: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var ProtocolSequence: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var IsClientLocal: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ClientPID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CallStatus: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var CallType: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var CallLocalAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var OpNum: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    val InterfaceUuid: GUID get() = memberAt(92L)
}

class RPC_CALL_ATTRIBUTES_V2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ServerPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClientPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClientPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AuthenticationLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AuthenticationService: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NullSession: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var KernelModeCaller: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var ProtocolSequence: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var IsClientLocal: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var ClientPID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CallStatus: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var CallType: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var CallLocalAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var OpNum: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    val InterfaceUuid: GUID get() = memberAt(92L)
}

class RPC_CALL_ATTRIBUTES_V3_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ServerPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClientPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClientPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AuthenticationLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AuthenticationService: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NullSession: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var KernelModeCaller: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var ProtocolSequence: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var IsClientLocal: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ClientPID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CallStatus: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var CallType: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var CallLocalAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var OpNum: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    val InterfaceUuid: GUID get() = memberAt(92L)
    var ClientIdentifierBufferLength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ClientIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class RPC_CALL_ATTRIBUTES_V3_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ServerPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ClientPrincipalNameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ClientPrincipalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var AuthenticationLevel: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AuthenticationService: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NullSession: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var KernelModeCaller: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var ProtocolSequence: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var IsClientLocal: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var ClientPID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var CallStatus: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var CallType: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var CallLocalAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var OpNum: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    val InterfaceUuid: GUID get() = memberAt(92L)
    var ClientIdentifierBufferLength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ClientIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class RPC_CALL_LOCAL_ADDRESS_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AddressFormat: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class RPC_CLIENT_INFORMATION1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ComputerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Privilege: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var AuthFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class RPC_CLIENT_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val InterfaceId: RPC_SYNTAX_IDENTIFIER get() = memberAt(4L)
    val TransferSyntax: RPC_SYNTAX_IDENTIFIER get() = memberAt(24L)
    var DispatchTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RpcProtseqEndpointCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var RpcProtseqEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var InterpreterInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

typealias RPC_C_AUTHN_INFO_TYPE = UInt

const val RPC_C_AUTHN_INFO_NONE: UInt = 0x0u

const val RPC_C_AUTHN_INFO_TYPE_HTTP: UInt = 0x1u

typealias RPC_C_HTTP_AUTHN_TARGET = UInt

const val RPC_C_HTTP_AUTHN_TARGET_SERVER: UInt = 0x1u

const val RPC_C_HTTP_AUTHN_TARGET_PROXY: UInt = 0x2u

typealias RPC_C_HTTP_FLAGS = UInt

const val RPC_C_HTTP_FLAG_USE_SSL: UInt = 0x1u

const val RPC_C_HTTP_FLAG_USE_FIRST_AUTH_SCHEME: UInt = 0x2u

const val RPC_C_HTTP_FLAG_IGNORE_CERT_CN_INVALID: UInt = 0x8u

const val RPC_C_HTTP_FLAG_ENABLE_CERT_REVOCATION_CHECK: UInt = 0x10u

class RPC_C_OPT_COOKIE_AUTH_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias RPC_C_QOS_CAPABILITIES = UInt

const val RPC_C_QOS_CAPABILITIES_DEFAULT: UInt = 0x0u

const val RPC_C_QOS_CAPABILITIES_MUTUAL_AUTH: UInt = 0x1u

const val RPC_C_QOS_CAPABILITIES_MAKE_FULLSIC: UInt = 0x2u

const val RPC_C_QOS_CAPABILITIES_ANY_AUTHORITY: UInt = 0x4u

const val RPC_C_QOS_CAPABILITIES_IGNORE_DELEGATE_FAILURE: UInt = 0x8u

const val RPC_C_QOS_CAPABILITIES_LOCAL_MA_HINT: UInt = 0x10u

const val RPC_C_QOS_CAPABILITIES_SCHANNEL_FULL_AUTH_IDENTITY: UInt = 0x20u

typealias RPC_C_QOS_IDENTITY = UInt

const val RPC_C_QOS_IDENTITY_STATIC: UInt = 0x0u

const val RPC_C_QOS_IDENTITY_DYNAMIC: UInt = 0x1u

class RPC_DISPATCH_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var DispatchTableCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DispatchTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Reserved: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class RPC_EE_INFO_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var AnsiString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var UnicodeString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var LVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var SVal: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var PVal: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val BVal: BinaryParam get() = memberAt(0L)
    }

    var ParameterType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
}

class RPC_ENDPOINT_TEMPLATEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProtSeq: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Backlog: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class RPC_ENDPOINT_TEMPLATEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProtSeq: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Backlog: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class RPC_ERROR_ENUM_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Signature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CurrentPos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Head: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class RPC_EXTENDED_ERROR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val SystemTime: platform.windows.SYSTEMTIME get() = memberAt(0L)
        val FileTime: platform.windows.FILETIME get() = memberAt(0L)
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ComputerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProcessID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(20L)
    var GeneratingComponent: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DetectionLocation: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var NumberOfParameters: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val Parameters: CPointer<RPC_EE_INFO_PARAM> get() = arrayMemberAt(56L)
}

typealias RPC_HTTP_REDIRECTOR_STAGE = Int

const val RPCHTTP_RS_REDIRECT: Int = 1

const val RPCHTTP_RS_ACCESS_1: Int = 2

const val RPCHTTP_RS_SESSION: Int = 3

const val RPCHTTP_RS_ACCESS_2: Int = 4

const val RPCHTTP_RS_INTERFACE: Int = 5

class RPC_HTTP_TRANSPORT_CREDENTIALS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var TransportCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthenticationTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfAuthnSchemes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerCertificateSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RPC_HTTP_TRANSPORT_CREDENTIALS_V2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var TransportCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthenticationTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfAuthnSchemes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerCertificateSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ProxyCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NumberOfProxyAuthnSchemes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProxyAuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class RPC_HTTP_TRANSPORT_CREDENTIALS_V2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var TransportCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthenticationTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfAuthnSchemes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerCertificateSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ProxyCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NumberOfProxyAuthnSchemes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProxyAuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class RPC_HTTP_TRANSPORT_CREDENTIALS_V3_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var TransportCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthenticationTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfAuthnSchemes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerCertificateSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ProxyCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NumberOfProxyAuthnSchemes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProxyAuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class RPC_HTTP_TRANSPORT_CREDENTIALS_V3_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var TransportCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthenticationTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfAuthnSchemes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerCertificateSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ProxyCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NumberOfProxyAuthnSchemes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ProxyAuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class RPC_HTTP_TRANSPORT_CREDENTIALS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var TransportCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthenticationTarget: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var NumberOfAuthnSchemes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AuthnSchemes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerCertificateSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RPC_IF_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Uuid: GUID get() = memberAt(0L)
    var VersMajor: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var VersMinor: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class RPC_IF_ID_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val IfId: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class RPC_IMPORT_CONTEXT_P(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var LookupContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ProposedHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Bindings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class RPC_INTERFACE_TEMPLATEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IfSpec: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MgrTypeUuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MgrEpv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MaxCalls: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MaxRpcSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var IfCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UuidVector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Annotation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class RPC_INTERFACE_TEMPLATEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IfSpec: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MgrTypeUuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MgrEpv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MaxCalls: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var MaxRpcSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var IfCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UuidVector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Annotation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class RPC_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DataRepresentation: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ProcNum: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var TransferSyntax: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RpcInterfaceInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ReservedForRuntime: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ManagerEpv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ImportContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var RpcFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias RPC_NOTIFICATIONS = Int

const val RpcNotificationCallNone: Int = 0

const val RpcNotificationClientDisconnect: Int = 1

const val RpcNotificationCallCancel: Int = 2

typealias RPC_NOTIFICATION_TYPES = Int

const val RpcNotificationTypeNone: Int = 0

const val RpcNotificationTypeEvent: Int = 1

const val RpcNotificationTypeApc: Int = 2

const val RpcNotificationTypeIoc: Int = 3

const val RpcNotificationTypeHwnd: Int = 4

const val RpcNotificationTypeCallback: Int = 5

class RPC_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndpointFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NICFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class RPC_PROTSEQ_ENDPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RpcProtocolSequence: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class RPC_PROTSEQ_VECTORA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Protseq: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class RPC_PROTSEQ_VECTORW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Protseq: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class RPC_SECURITY_QOS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RPC_SECURITY_QOS_V2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
}

class RPC_SECURITY_QOS_V2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
}

class RPC_SECURITY_QOS_V3_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RPC_SECURITY_QOS_V3_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RPC_SECURITY_QOS_V4_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var EffectiveOnly: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class RPC_SECURITY_QOS_V4_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var EffectiveOnly: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class RPC_SECURITY_QOS_V5_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var EffectiveOnly: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ServerSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class RPC_SECURITY_QOS_V5_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var HttpCredentials: COpaquePointer?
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
    var Capabilities: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IdentityTracking: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ImpersonationType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AdditionalSecurityInfoType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val u: _u_e__Union get() = memberAt(24L)
    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var EffectiveOnly: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ServerSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class RPC_SEC_CONTEXT_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var EncryptAlgorithm: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var KeySize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SignatureAlgorithm: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class RPC_SERVER_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val InterfaceId: RPC_SYNTAX_IDENTIFIER get() = memberAt(4L)
    val TransferSyntax: RPC_SYNTAX_IDENTIFIER get() = memberAt(24L)
    var DispatchTable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RpcProtseqEndpointCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var RpcProtseqEndpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DefaultManagerEpv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var InterpreterInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class RPC_STATS_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Stats: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

typealias RPC_STATUS = Int

const val RPC_S_OK: Int = 0

const val RPC_S_ACCESS_DENIED: Int = 5

const val RPC_S_INVALID_ARG: Int = 87

const val RPC_S_OUT_OF_MEMORY: Int = 14

const val RPC_S_OUT_OF_THREADS: Int = 164

const val RPC_S_INVALID_LEVEL: Int = 87

const val RPC_S_BUFFER_TOO_SMALL: Int = 122

const val RPC_S_INVALID_SECURITY_DESC: Int = 1338

const val RPC_S_SERVER_OUT_OF_MEMORY: Int = 1130

const val RPC_S_ASYNC_CALL_PENDING: Int = 997

const val RPC_S_UNKNOWN_PRINCIPAL: Int = 1332

const val RPC_S_TIMEOUT: Int = 1460

const val RPC_S_RUNTIME_UNINITIALIZED: Int = 1

const val RPC_S_NOT_ENOUGH_QUOTA: Int = 1816

const val RPC_S_INVALID_STRING_BINDING: Int = 1700

const val RPC_S_WRONG_KIND_OF_BINDING: Int = 1701

const val RPC_S_INVALID_BINDING: Int = 1702

const val RPC_S_PROTSEQ_NOT_SUPPORTED: Int = 1703

const val RPC_S_INVALID_RPC_PROTSEQ: Int = 1704

const val RPC_S_INVALID_STRING_UUID: Int = 1705

const val RPC_S_INVALID_ENDPOINT_FORMAT: Int = 1706

const val RPC_S_INVALID_NET_ADDR: Int = 1707

const val RPC_S_NO_ENDPOINT_FOUND: Int = 1708

const val RPC_S_INVALID_TIMEOUT: Int = 1709

const val RPC_S_OBJECT_NOT_FOUND: Int = 1710

const val RPC_S_ALREADY_REGISTERED: Int = 1711

const val RPC_S_TYPE_ALREADY_REGISTERED: Int = 1712

const val RPC_S_ALREADY_LISTENING: Int = 1713

const val RPC_S_NO_PROTSEQS_REGISTERED: Int = 1714

const val RPC_S_NOT_LISTENING: Int = 1715

const val RPC_S_UNKNOWN_MGR_TYPE: Int = 1716

const val RPC_S_UNKNOWN_IF: Int = 1717

const val RPC_S_NO_BINDINGS: Int = 1718

const val RPC_S_NO_PROTSEQS: Int = 1719

const val RPC_S_CANT_CREATE_ENDPOINT: Int = 1720

const val RPC_S_OUT_OF_RESOURCES: Int = 1721

const val RPC_S_SERVER_UNAVAILABLE: Int = 1722

const val RPC_S_SERVER_TOO_BUSY: Int = 1723

const val RPC_S_INVALID_NETWORK_OPTIONS: Int = 1724

const val RPC_S_NO_CALL_ACTIVE: Int = 1725

const val RPC_S_CALL_FAILED: Int = 1726

const val RPC_S_CALL_FAILED_DNE: Int = 1727

const val RPC_S_PROTOCOL_ERROR: Int = 1728

const val RPC_S_PROXY_ACCESS_DENIED: Int = 1729

const val RPC_S_UNSUPPORTED_TRANS_SYN: Int = 1730

const val RPC_S_UNSUPPORTED_TYPE: Int = 1732

const val RPC_S_INVALID_TAG: Int = 1733

const val RPC_S_INVALID_BOUND: Int = 1734

const val RPC_S_NO_ENTRY_NAME: Int = 1735

const val RPC_S_INVALID_NAME_SYNTAX: Int = 1736

const val RPC_S_UNSUPPORTED_NAME_SYNTAX: Int = 1737

const val RPC_S_UUID_NO_ADDRESS: Int = 1739

const val RPC_S_DUPLICATE_ENDPOINT: Int = 1740

const val RPC_S_UNKNOWN_AUTHN_TYPE: Int = 1741

const val RPC_S_MAX_CALLS_TOO_SMALL: Int = 1742

const val RPC_S_STRING_TOO_LONG: Int = 1743

const val RPC_S_PROTSEQ_NOT_FOUND: Int = 1744

const val RPC_S_PROCNUM_OUT_OF_RANGE: Int = 1745

const val RPC_S_BINDING_HAS_NO_AUTH: Int = 1746

const val RPC_S_UNKNOWN_AUTHN_SERVICE: Int = 1747

const val RPC_S_UNKNOWN_AUTHN_LEVEL: Int = 1748

const val RPC_S_INVALID_AUTH_IDENTITY: Int = 1749

const val RPC_S_UNKNOWN_AUTHZ_SERVICE: Int = 1750

const val EPT_S_INVALID_ENTRY: Int = 1751

const val EPT_S_CANT_PERFORM_OP: Int = 1752

const val EPT_S_NOT_REGISTERED: Int = 1753

const val RPC_S_NOTHING_TO_EXPORT: Int = 1754

const val RPC_S_INCOMPLETE_NAME: Int = 1755

const val RPC_S_INVALID_VERS_OPTION: Int = 1756

const val RPC_S_NO_MORE_MEMBERS: Int = 1757

const val RPC_S_NOT_ALL_OBJS_UNEXPORTED: Int = 1758

const val RPC_S_INTERFACE_NOT_FOUND: Int = 1759

const val RPC_S_ENTRY_ALREADY_EXISTS: Int = 1760

const val RPC_S_ENTRY_NOT_FOUND: Int = 1761

const val RPC_S_NAME_SERVICE_UNAVAILABLE: Int = 1762

const val RPC_S_INVALID_NAF_ID: Int = 1763

const val RPC_S_CANNOT_SUPPORT: Int = 1764

const val RPC_S_NO_CONTEXT_AVAILABLE: Int = 1765

const val RPC_S_INTERNAL_ERROR: Int = 1766

const val RPC_S_ZERO_DIVIDE: Int = 1767

const val RPC_S_ADDRESS_ERROR: Int = 1768

const val RPC_S_FP_DIV_ZERO: Int = 1769

const val RPC_S_FP_UNDERFLOW: Int = 1770

const val RPC_S_FP_OVERFLOW: Int = 1771

const val RPC_S_CALL_IN_PROGRESS: Int = 1791

const val RPC_S_NO_MORE_BINDINGS: Int = 1806

const val RPC_S_NO_INTERFACES: Int = 1817

const val RPC_S_CALL_CANCELLED: Int = 1818

const val RPC_S_BINDING_INCOMPLETE: Int = 1819

const val RPC_S_COMM_FAILURE: Int = 1820

const val RPC_S_UNSUPPORTED_AUTHN_LEVEL: Int = 1821

const val RPC_S_NO_PRINC_NAME: Int = 1822

const val RPC_S_NOT_RPC_ERROR: Int = 1823

const val RPC_S_UUID_LOCAL_ONLY: Int = 1824

const val RPC_S_SEC_PKG_ERROR: Int = 1825

const val RPC_S_NOT_CANCELLED: Int = 1826

const val RPC_S_COOKIE_AUTH_FAILED: Int = 1833

const val RPC_S_DO_NOT_DISTURB: Int = 1834

const val RPC_S_SYSTEM_HANDLE_COUNT_EXCEEDED: Int = 1835

const val RPC_S_SYSTEM_HANDLE_TYPE_MISMATCH: Int = 1836

const val RPC_S_GROUP_MEMBER_NOT_FOUND: Int = 1898

const val EPT_S_CANT_CREATE: Int = 1899

const val RPC_S_INVALID_OBJECT: Int = 1900

const val RPC_S_SEND_INCOMPLETE: Int = 1913

const val RPC_S_INVALID_ASYNC_HANDLE: Int = 1914

const val RPC_S_INVALID_ASYNC_CALL: Int = 1915

const val RPC_S_ENTRY_TYPE_MISMATCH: Int = 1922

const val RPC_S_NOT_ALL_OBJS_EXPORTED: Int = 1923

const val RPC_S_INTERFACE_NOT_EXPORTED: Int = 1924

const val RPC_S_PROFILE_NOT_ADDED: Int = 1925

const val RPC_S_PRF_ELT_NOT_ADDED: Int = 1926

const val RPC_S_PRF_ELT_NOT_REMOVED: Int = 1927

const val RPC_S_GRP_ELT_NOT_ADDED: Int = 1928

const val RPC_S_GRP_ELT_NOT_REMOVED: Int = 1929

class RPC_SYNTAX_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val SyntaxGUID: GUID get() = memberAt(0L)
    val SyntaxVersion: RPC_VERSION get() = memberAt(16L)
}

class RPC_TRANSFER_SYNTAX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Uuid: GUID get() = memberAt(0L)
    var VersMajor: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var VersMinor: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

class RPC_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

typealias RpcCallClientLocality = Int

const val rcclInvalid: Int = 0

const val rcclLocal: Int = 1

const val rcclRemote: Int = 2

const val rcclClientUnknownLocality: Int = 3

typealias RpcCallType = Int

const val rctInvalid: Int = 0

const val rctNormal: Int = 1

const val rctTraining: Int = 2

const val rctGuaranteed: Int = 3

typealias RpcLocalAddressFormat = Int

const val rlafInvalid: Int = 0

const val rlafIPv4: Int = 1

const val rlafIPv6: Int = 2

typealias RpcPerfCounters = Int

const val RpcCurrentUniqueUser: Int = 1

const val RpcBackEndConnectionAttempts: Int = 2

const val RpcBackEndConnectionFailed: Int = 3

const val RpcRequestsPerSecond: Int = 4

const val RpcIncomingConnections: Int = 5

const val RpcIncomingBandwidth: Int = 6

const val RpcOutgoingBandwidth: Int = 7

const val RpcAttemptedLbsDecisions: Int = 8

const val RpcFailedLbsDecisions: Int = 9

const val RpcAttemptedLbsMessages: Int = 10

const val RpcFailedLbsMessages: Int = 11

const val RpcLastCounter: Int = 12

class SCONTEXT_QUEUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumberOfObjects: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ArrayOfObjects: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SEC_WINNT_AUTH_IDENTITY = UInt

const val SEC_WINNT_AUTH_IDENTITY_ANSI: UInt = 0x1u

const val SEC_WINNT_AUTH_IDENTITY_UNICODE: UInt = 0x2u

class SEC_WINNT_AUTH_IDENTITY_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class SEC_WINNT_AUTH_IDENTITY_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var User: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var UserLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Domain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DomainLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var PasswordLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias STUB_PHASE = Int

const val STUB_UNMARSHAL: Int = 0

const val STUB_CALL_SERVER: Int = 1

const val STUB_MARSHAL: Int = 2

const val STUB_CALL_SERVER_NO_HRESULT: Int = 3

class USER_MARSHAL_CB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pStubMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pReserve: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Signature: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CBType: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var pFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pTypeFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias USER_MARSHAL_CB_TYPE = Int

const val USER_MARSHAL_CB_BUFFER_SIZE: Int = 0

const val USER_MARSHAL_CB_MARSHALL: Int = 1

const val USER_MARSHAL_CB_UNMARSHALL: Int = 2

const val USER_MARSHAL_CB_FREE: Int = 3

class USER_MARSHAL_ROUTINE_QUADRUPLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pfnBufferSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnMarshall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnUnmarshall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnFree: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class UUID_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Uuid: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

typealias XLAT_SIDE = Int

const val XLAT_SERVER: Int = 1

const val XLAT_CLIENT: Int = 2

class XMIT_ROUTINE_QUINTUPLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pfnTranslateToXmit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnTranslateFromXmit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnFreeXmit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnFreeInst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias _NDR_PROC_CONTEXT = Long

typealias system_handle_t = Int

const val SYSTEM_HANDLE_FILE: Int = 0

const val SYSTEM_HANDLE_SEMAPHORE: Int = 1

const val SYSTEM_HANDLE_EVENT: Int = 2

const val SYSTEM_HANDLE_MUTEX: Int = 3

const val SYSTEM_HANDLE_PROCESS: Int = 4

const val SYSTEM_HANDLE_TOKEN: Int = 5

const val SYSTEM_HANDLE_SECTION: Int = 6

const val SYSTEM_HANDLE_REG_KEY: Int = 7

const val SYSTEM_HANDLE_THREAD: Int = 8

const val SYSTEM_HANDLE_COMPOSITION_OBJECT: Int = 9

const val SYSTEM_HANDLE_SOCKET: Int = 10

const val SYSTEM_HANDLE_JOB: Int = 11

const val SYSTEM_HANDLE_PIPE: Int = 12

const val SYSTEM_HANDLE_MAX: Int = 12

const val SYSTEM_HANDLE_INVALID: Int = 255

