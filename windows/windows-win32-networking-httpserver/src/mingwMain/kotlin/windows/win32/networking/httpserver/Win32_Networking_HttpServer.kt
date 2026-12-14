@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.httpserver

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(44)

const val HTTP_DEMAND_CBT: UInt = 0x4u

const val HTTP_MAX_SERVER_QUEUE_LENGTH: UInt = 0x7fffffffu

const val HTTP_MIN_SERVER_QUEUE_LENGTH: UInt = 0x1u

const val HTTP_AUTH_ENABLE_BASIC: UInt = 0x1u

const val HTTP_AUTH_ENABLE_DIGEST: UInt = 0x2u

const val HTTP_AUTH_ENABLE_NTLM: UInt = 0x4u

const val HTTP_AUTH_ENABLE_NEGOTIATE: UInt = 0x8u

const val HTTP_AUTH_ENABLE_KERBEROS: UInt = 0x10u

const val HTTP_AUTH_EX_FLAG_ENABLE_KERBEROS_CREDENTIAL_CACHING: UInt = 0x1u

const val HTTP_AUTH_EX_FLAG_CAPTURE_CREDENTIAL: UInt = 0x2u

const val HTTP_CHANNEL_BIND_PROXY: UInt = 0x1u

const val HTTP_CHANNEL_BIND_PROXY_COHOSTING: UInt = 0x20u

const val HTTP_CHANNEL_BIND_NO_SERVICE_NAME_CHECK: UInt = 0x2u

const val HTTP_CHANNEL_BIND_DOTLESS_SERVICE: UInt = 0x4u

const val HTTP_CHANNEL_BIND_SECURE_CHANNEL_TOKEN: UInt = 0x8u

const val HTTP_CHANNEL_BIND_CLIENT_SERVICE: UInt = 0x10u

const val HTTP_LOG_FIELD_DATE: UInt = 0x1u

const val HTTP_LOG_FIELD_TIME: UInt = 0x2u

const val HTTP_LOG_FIELD_CLIENT_IP: UInt = 0x4u

const val HTTP_LOG_FIELD_USER_NAME: UInt = 0x8u

const val HTTP_LOG_FIELD_SITE_NAME: UInt = 0x10u

const val HTTP_LOG_FIELD_COMPUTER_NAME: UInt = 0x20u

const val HTTP_LOG_FIELD_SERVER_IP: UInt = 0x40u

const val HTTP_LOG_FIELD_METHOD: UInt = 0x80u

const val HTTP_LOG_FIELD_URI_STEM: UInt = 0x100u

const val HTTP_LOG_FIELD_URI_QUERY: UInt = 0x200u

const val HTTP_LOG_FIELD_STATUS: UInt = 0x400u

const val HTTP_LOG_FIELD_WIN32_STATUS: UInt = 0x800u

const val HTTP_LOG_FIELD_BYTES_SENT: UInt = 0x1000u

const val HTTP_LOG_FIELD_BYTES_RECV: UInt = 0x2000u

const val HTTP_LOG_FIELD_TIME_TAKEN: UInt = 0x4000u

const val HTTP_LOG_FIELD_SERVER_PORT: UInt = 0x8000u

const val HTTP_LOG_FIELD_USER_AGENT: UInt = 0x10000u

const val HTTP_LOG_FIELD_COOKIE: UInt = 0x20000u

const val HTTP_LOG_FIELD_REFERER: UInt = 0x40000u

const val HTTP_LOG_FIELD_VERSION: UInt = 0x80000u

const val HTTP_LOG_FIELD_HOST: UInt = 0x100000u

const val HTTP_LOG_FIELD_SUB_STATUS: UInt = 0x200000u

const val HTTP_LOG_FIELD_STREAM_ID: UInt = 0x8000000u

const val HTTP_LOG_FIELD_STREAM_ID_EX: UInt = 0x10000000u

const val HTTP_LOG_FIELD_TRANSPORT_TYPE: UInt = 0x20000000u

const val HTTP_LOG_FIELD_CLIENT_PORT: UInt = 0x400000u

const val HTTP_LOG_FIELD_URI: UInt = 0x800000u

const val HTTP_LOG_FIELD_SITE_ID: UInt = 0x1000000u

const val HTTP_LOG_FIELD_REASON: UInt = 0x2000000u

const val HTTP_LOG_FIELD_QUEUE_NAME: UInt = 0x4000000u

const val HTTP_LOG_FIELD_CORRELATION_ID: UInt = 0x40000000u

const val HTTP_LOG_FIELD_FAULT_CODE: UInt = 0x80000000u

const val HTTP_LOG_FIELD_EXT_FAULT_CODE_EXT: ULong = 0x1uL

const val HTTP_LOGGING_FLAG_LOCAL_TIME_ROLLOVER: UInt = 0x1u

const val HTTP_LOGGING_FLAG_USE_UTF8_CONVERSION: UInt = 0x2u

const val HTTP_LOGGING_FLAG_LOG_ERRORS_ONLY: UInt = 0x4u

const val HTTP_LOGGING_FLAG_LOG_SUCCESS_ONLY: UInt = 0x8u

const val HTTP_CREATE_REQUEST_QUEUE_FLAG_OPEN_EXISTING: UInt = 0x1u

const val HTTP_CREATE_REQUEST_QUEUE_FLAG_CONTROLLER: UInt = 0x2u

const val HTTP_CREATE_REQUEST_QUEUE_FLAG_DELEGATION: UInt = 0x8u

const val HTTP_RECEIVE_REQUEST_ENTITY_BODY_FLAG_FILL_BUFFER: UInt = 0x1u

const val HTTP_SEND_RESPONSE_FLAG_DISCONNECT: UInt = 0x1u

const val HTTP_SEND_RESPONSE_FLAG_MORE_DATA: UInt = 0x2u

const val HTTP_SEND_RESPONSE_FLAG_BUFFER_DATA: UInt = 0x4u

const val HTTP_SEND_RESPONSE_FLAG_ENABLE_NAGLING: UInt = 0x8u

const val HTTP_SEND_RESPONSE_FLAG_PROCESS_RANGES: UInt = 0x20u

const val HTTP_SEND_RESPONSE_FLAG_OPAQUE: UInt = 0x40u

const val HTTP_SEND_RESPONSE_FLAG_GOAWAY: UInt = 0x100u

const val HTTP_SEND_RESPONSE_FLAG_AUTOMATIC_CHUNKING: UInt = 0x200u

const val HTTP_FLUSH_RESPONSE_FLAG_RECURSIVE: UInt = 0x1u

const val HTTP_URL_FLAG_REMOVE_ALL: UInt = 0x1u

const val HTTP_RECEIVE_SECURE_CHANNEL_TOKEN: UInt = 0x1u

const val HTTP_RECEIVE_FULL_CHAIN: UInt = 0x2u

const val HTTP_REQUEST_SIZING_INFO_FLAG_TCP_FAST_OPEN: UInt = 0x1u

const val HTTP_REQUEST_SIZING_INFO_FLAG_TLS_SESSION_RESUMPTION: UInt = 0x2u

const val HTTP_REQUEST_SIZING_INFO_FLAG_TLS_FALSE_START: UInt = 0x4u

const val HTTP_REQUEST_SIZING_INFO_FLAG_FIRST_REQUEST: UInt = 0x8u

const val HTTP_REQUEST_AUTH_FLAG_TOKEN_FOR_CACHED_CRED: UInt = 0x1u

const val HTTP_REQUEST_FLAG_MORE_ENTITY_BODY_EXISTS: UInt = 0x1u

const val HTTP_REQUEST_FLAG_IP_ROUTED: UInt = 0x2u

const val HTTP_REQUEST_FLAG_HTTP2: UInt = 0x4u

const val HTTP_REQUEST_FLAG_HTTP3: UInt = 0x8u

const val HTTP_REQUEST_FLAG_FAST_FORWARDING_ALLOWED: UInt = 0x10u

const val HTTP_REQUEST_FLAG_FAST_FORWARDING_RESPONSE_ALLOWED: UInt = 0x10u

const val HTTP_RESPONSE_FLAG_MULTIPLE_ENCODINGS_AVAILABLE: UInt = 0x1u

const val HTTP_RESPONSE_FLAG_MORE_ENTITY_BODY_EXISTS: UInt = 0x2u

const val HTTP_RESPONSE_INFO_FLAGS_PRESERVE_ORDER: UInt = 0x1u

const val HTTP_CERT_CHECK_MODE_NO_REVOCATION: UInt = 0x1u

const val HTTP_CERT_CHECK_MODE_CACHED_REVOCATION: UInt = 0x2u

const val HTTP_CERT_CHECK_MODE_USE_REVOCATION_FRESHNESS: UInt = 0x4u

const val HTTP_CERT_CHECK_MODE_CACHED_URLS: UInt = 0x8u

const val HTTP_CERT_CHECK_MODE_NO_AIA: UInt = 0x10u

const val HTTP_CERT_CHECK_MODE_NO_USAGE_CHECK: UInt = 0x10000u

const val HTTP_SSL_CERT_SHA_HASH_LENGTH: UInt = 0x14u

const val HTTP_SSL_CERT_STORE_NAME_LENGTH: UInt = 0x80u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_USE_DS_MAPPER: UInt = 0x1u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_NEGOTIATE_CLIENT_CERT: UInt = 0x2u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_NO_RAW_FILTER: UInt = 0x4u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_REJECT: UInt = 0x8u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_HTTP2: UInt = 0x10u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_QUIC: UInt = 0x20u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_TLS13: UInt = 0x40u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_OCSP_STAPLING: UInt = 0x80u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_ENABLE_TOKEN_BINDING: UInt = 0x100u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_LOG_EXTENDED_EVENTS: UInt = 0x200u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_LEGACY_TLS: UInt = 0x400u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_ENABLE_SESSION_TICKET: UInt = 0x800u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_TLS12: UInt = 0x1000u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_ENABLE_CLIENT_CORRELATION: UInt = 0x2000u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_DISABLE_SESSION_ID: UInt = 0x4000u

const val HTTP_SERVICE_CONFIG_SSL_FLAG_ENABLE_CACHE_CLIENT_HELLO: UInt = 0x8000u

const val HTTP_REQUEST_PROPERTY_SNI_HOST_MAX_LENGTH: UInt = 0xffu

const val HTTP_REQUEST_PROPERTY_SNI_FLAG_SNI_USED: UInt = 0x1u

const val HTTP_REQUEST_PROPERTY_SNI_FLAG_NO_SNI: UInt = 0x2u

const val HTTP_VERSION_: String = "HTTP/1.0"

fun HttpInitialize(Version: CValue<HTTPAPI_VERSION>, Flags: UInt, pReserved: CPointer<*>?): UInt = memScoped { proc(procs, 0, "HTTPAPI.dll", "HttpInitialize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(Version.getPointer(this), sizeOf<HTTPAPI_VERSION>()), Flags.toInt(), address(pReserved)).toUInt() }

fun HttpInitialize(Version: CValue<HTTPAPI_VERSION>, Flags: UInt, pReserved: CValuesRef<*>?): UInt = memScoped { HttpInitialize(Version, Flags, pReserved?.getPointer(this)) }

fun HttpTerminate(Flags: UInt, pReserved: CPointer<*>?): UInt = proc(procs, 1, "HTTPAPI.dll", "HttpTerminate").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Flags.toInt(), address(pReserved)).toUInt()

fun HttpTerminate(Flags: UInt, pReserved: CValuesRef<*>?): UInt = memScoped { HttpTerminate(Flags, pReserved?.getPointer(this)) }

fun HttpCreateHttpHandle(RequestQueueHandle: CPointer<*>?, Reserved: UInt): UInt = proc(procs, 2, "HTTPAPI.dll", "HttpCreateHttpHandle").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(RequestQueueHandle), Reserved.toInt()).toUInt()

fun HttpCreateHttpHandle(RequestQueueHandle: CValuesRef<*>?, Reserved: UInt): UInt = memScoped { HttpCreateHttpHandle(RequestQueueHandle?.getPointer(this), Reserved) }

fun HttpCreateRequestQueue(Version: CValue<HTTPAPI_VERSION>, Name: CPointer<*>?, SecurityAttributes: CPointer<*>?, Flags: UInt, RequestQueueHandle: CPointer<*>?): UInt = memScoped { proc(procs, 3, "HTTPAPI.dll", "HttpCreateRequestQueue").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(byValue(Version.getPointer(this), sizeOf<HTTPAPI_VERSION>()), address(Name), address(SecurityAttributes), Flags.toInt(), address(RequestQueueHandle)).toUInt() }

fun HttpCreateRequestQueue(Version: CValue<HTTPAPI_VERSION>, Name: CValuesRef<*>?, SecurityAttributes: CValuesRef<*>?, Flags: UInt, RequestQueueHandle: CValuesRef<*>?): UInt = memScoped { HttpCreateRequestQueue(Version, Name?.getPointer(this), SecurityAttributes?.getPointer(this), Flags, RequestQueueHandle?.getPointer(this)) }

fun HttpCloseRequestQueue(RequestQueueHandle: CValue<HTTP_REQUEST_QUEUE_HANDLE>): UInt = memScoped { proc(procs, 4, "HTTPAPI.dll", "HttpCloseRequestQueue").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(RequestQueueHandle.getPointer(this), sizeOf<HTTP_REQUEST_QUEUE_HANDLE>())).toUInt() }

fun HttpSetRequestQueueProperty(RequestQueueHandle: CPointer<*>?, Property: Int, PropertyInformation: CPointer<*>?, PropertyInformationLength: UInt, Reserved1: UInt, Reserved2: CPointer<*>?): UInt = proc(procs, 5, "HTTPAPI.dll", "HttpSetRequestQueueProperty").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(RequestQueueHandle), Property, address(PropertyInformation), PropertyInformationLength.toInt(), Reserved1.toInt(), address(Reserved2)).toUInt()

fun HttpSetRequestQueueProperty(RequestQueueHandle: CValuesRef<*>?, Property: Int, PropertyInformation: CValuesRef<*>?, PropertyInformationLength: UInt, Reserved1: UInt, Reserved2: CValuesRef<*>?): UInt = memScoped { HttpSetRequestQueueProperty(RequestQueueHandle?.getPointer(this), Property, PropertyInformation?.getPointer(this), PropertyInformationLength, Reserved1, Reserved2?.getPointer(this)) }

fun HttpQueryRequestQueueProperty(RequestQueueHandle: CPointer<*>?, Property: Int, PropertyInformation: CPointer<*>?, PropertyInformationLength: UInt, Reserved1: UInt, ReturnLength: CPointer<*>?, Reserved2: CPointer<*>?): UInt = proc(procs, 6, "HTTPAPI.dll", "HttpQueryRequestQueueProperty").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), Property, address(PropertyInformation), PropertyInformationLength.toInt(), Reserved1.toInt(), address(ReturnLength), address(Reserved2)).toUInt()

fun HttpQueryRequestQueueProperty(RequestQueueHandle: CValuesRef<*>?, Property: Int, PropertyInformation: CValuesRef<*>?, PropertyInformationLength: UInt, Reserved1: UInt, ReturnLength: CValuesRef<*>?, Reserved2: CValuesRef<*>?): UInt = memScoped { HttpQueryRequestQueueProperty(RequestQueueHandle?.getPointer(this), Property, PropertyInformation?.getPointer(this), PropertyInformationLength, Reserved1, ReturnLength?.getPointer(this), Reserved2?.getPointer(this)) }

fun HttpSetRequestProperty(RequestQueueHandle: CPointer<*>?, Id: ULong, PropertyId: Int, Input: CPointer<*>?, InputPropertySize: UInt, Overlapped: CPointer<*>?): UInt = proc(procs, 7, "HTTPAPI.dll", "HttpSetRequestProperty").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(RequestQueueHandle), Id.toLong(), PropertyId, address(Input), InputPropertySize.toInt(), address(Overlapped)).toUInt()

fun HttpSetRequestProperty(RequestQueueHandle: CValuesRef<*>?, Id: ULong, PropertyId: Int, Input: CValuesRef<*>?, InputPropertySize: UInt, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpSetRequestProperty(RequestQueueHandle?.getPointer(this), Id, PropertyId, Input?.getPointer(this), InputPropertySize, Overlapped?.getPointer(this)) }

fun HttpQueryRequestProperty(RequestQueueHandle: CPointer<*>?, Id: ULong, PropertyId: Int, Qualifier: CPointer<*>?, QualifierSize: UInt, Output: CPointer<*>?, OutputBufferSize: UInt, BytesReturned: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 8, "HTTPAPI.dll", "HttpQueryRequestProperty").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), Id.toLong(), PropertyId, address(Qualifier), QualifierSize.toInt(), address(Output), OutputBufferSize.toInt(), address(BytesReturned), address(Overlapped)).toUInt()

fun HttpQueryRequestProperty(RequestQueueHandle: CValuesRef<*>?, Id: ULong, PropertyId: Int, Qualifier: CValuesRef<*>?, QualifierSize: UInt, Output: CValuesRef<*>?, OutputBufferSize: UInt, BytesReturned: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpQueryRequestProperty(RequestQueueHandle?.getPointer(this), Id, PropertyId, Qualifier?.getPointer(this), QualifierSize, Output?.getPointer(this), OutputBufferSize, BytesReturned?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpShutdownRequestQueue(RequestQueueHandle: CPointer<*>?): UInt = proc(procs, 9, "HTTPAPI.dll", "HttpShutdownRequestQueue").toCPointer<CFunction<(Long) -> Int>>()!!(address(RequestQueueHandle)).toUInt()

fun HttpShutdownRequestQueue(RequestQueueHandle: CValuesRef<*>?): UInt = memScoped { HttpShutdownRequestQueue(RequestQueueHandle?.getPointer(this)) }

fun HttpReceiveClientCertificate(RequestQueueHandle: CPointer<*>?, ConnectionId: ULong, Flags: UInt, SslClientCertInfo: CPointer<*>?, SslClientCertInfoSize: UInt, BytesReceived: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 10, "HTTPAPI.dll", "HttpReceiveClientCertificate").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), ConnectionId.toLong(), Flags.toInt(), address(SslClientCertInfo), SslClientCertInfoSize.toInt(), address(BytesReceived), address(Overlapped)).toUInt()

fun HttpReceiveClientCertificate(RequestQueueHandle: CValuesRef<*>?, ConnectionId: ULong, Flags: UInt, SslClientCertInfo: CValuesRef<*>?, SslClientCertInfoSize: UInt, BytesReceived: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpReceiveClientCertificate(RequestQueueHandle?.getPointer(this), ConnectionId, Flags, SslClientCertInfo?.getPointer(this), SslClientCertInfoSize, BytesReceived?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpCreateServerSession(Version: CValue<HTTPAPI_VERSION>, ServerSessionId: CPointer<*>?, Reserved: UInt): UInt = memScoped { proc(procs, 11, "HTTPAPI.dll", "HttpCreateServerSession").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(byValue(Version.getPointer(this), sizeOf<HTTPAPI_VERSION>()), address(ServerSessionId), Reserved.toInt()).toUInt() }

fun HttpCreateServerSession(Version: CValue<HTTPAPI_VERSION>, ServerSessionId: CValuesRef<*>?, Reserved: UInt): UInt = memScoped { HttpCreateServerSession(Version, ServerSessionId?.getPointer(this), Reserved) }

fun HttpCloseServerSession(ServerSessionId: ULong): UInt = proc(procs, 12, "HTTPAPI.dll", "HttpCloseServerSession").toCPointer<CFunction<(Long) -> Int>>()!!(ServerSessionId.toLong()).toUInt()

fun HttpQueryServerSessionProperty(ServerSessionId: ULong, Property: Int, PropertyInformation: CPointer<*>?, PropertyInformationLength: UInt, ReturnLength: CPointer<*>?): UInt = proc(procs, 13, "HTTPAPI.dll", "HttpQueryServerSessionProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(ServerSessionId.toLong(), Property, address(PropertyInformation), PropertyInformationLength.toInt(), address(ReturnLength)).toUInt()

fun HttpQueryServerSessionProperty(ServerSessionId: ULong, Property: Int, PropertyInformation: CValuesRef<*>?, PropertyInformationLength: UInt, ReturnLength: CValuesRef<*>?): UInt = memScoped { HttpQueryServerSessionProperty(ServerSessionId, Property, PropertyInformation?.getPointer(this), PropertyInformationLength, ReturnLength?.getPointer(this)) }

fun HttpSetServerSessionProperty(ServerSessionId: ULong, Property: Int, PropertyInformation: CPointer<*>?, PropertyInformationLength: UInt): UInt = proc(procs, 14, "HTTPAPI.dll", "HttpSetServerSessionProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(ServerSessionId.toLong(), Property, address(PropertyInformation), PropertyInformationLength.toInt()).toUInt()

fun HttpSetServerSessionProperty(ServerSessionId: ULong, Property: Int, PropertyInformation: CValuesRef<*>?, PropertyInformationLength: UInt): UInt = memScoped { HttpSetServerSessionProperty(ServerSessionId, Property, PropertyInformation?.getPointer(this), PropertyInformationLength) }

fun HttpAddUrl(RequestQueueHandle: CPointer<*>?, FullyQualifiedUrl: CPointer<*>?, Reserved: CPointer<*>?): UInt = proc(procs, 15, "HTTPAPI.dll", "HttpAddUrl").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RequestQueueHandle), address(FullyQualifiedUrl), address(Reserved)).toUInt()

fun HttpAddUrl(RequestQueueHandle: CValuesRef<*>?, FullyQualifiedUrl: CValuesRef<*>?, Reserved: CValuesRef<*>?): UInt = memScoped { HttpAddUrl(RequestQueueHandle?.getPointer(this), FullyQualifiedUrl?.getPointer(this), Reserved?.getPointer(this)) }

fun HttpRemoveUrl(RequestQueueHandle: CPointer<*>?, FullyQualifiedUrl: CPointer<*>?): UInt = proc(procs, 16, "HTTPAPI.dll", "HttpRemoveUrl").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RequestQueueHandle), address(FullyQualifiedUrl)).toUInt()

fun HttpRemoveUrl(RequestQueueHandle: CValuesRef<*>?, FullyQualifiedUrl: CValuesRef<*>?): UInt = memScoped { HttpRemoveUrl(RequestQueueHandle?.getPointer(this), FullyQualifiedUrl?.getPointer(this)) }

fun HttpCreateUrlGroup(ServerSessionId: ULong, pUrlGroupId: CPointer<*>?, Reserved: UInt): UInt = proc(procs, 17, "HTTPAPI.dll", "HttpCreateUrlGroup").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(ServerSessionId.toLong(), address(pUrlGroupId), Reserved.toInt()).toUInt()

fun HttpCreateUrlGroup(ServerSessionId: ULong, pUrlGroupId: CValuesRef<*>?, Reserved: UInt): UInt = memScoped { HttpCreateUrlGroup(ServerSessionId, pUrlGroupId?.getPointer(this), Reserved) }

fun HttpCloseUrlGroup(UrlGroupId: ULong): UInt = proc(procs, 18, "HTTPAPI.dll", "HttpCloseUrlGroup").toCPointer<CFunction<(Long) -> Int>>()!!(UrlGroupId.toLong()).toUInt()

fun HttpAddUrlToUrlGroup(UrlGroupId: ULong, pFullyQualifiedUrl: CPointer<*>?, UrlContext: ULong, Reserved: UInt): UInt = proc(procs, 19, "HTTPAPI.dll", "HttpAddUrlToUrlGroup").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(UrlGroupId.toLong(), address(pFullyQualifiedUrl), UrlContext.toLong(), Reserved.toInt()).toUInt()

fun HttpAddUrlToUrlGroup(UrlGroupId: ULong, pFullyQualifiedUrl: CValuesRef<*>?, UrlContext: ULong, Reserved: UInt): UInt = memScoped { HttpAddUrlToUrlGroup(UrlGroupId, pFullyQualifiedUrl?.getPointer(this), UrlContext, Reserved) }

fun HttpRemoveUrlFromUrlGroup(UrlGroupId: ULong, pFullyQualifiedUrl: CPointer<*>?, Flags: UInt): UInt = proc(procs, 20, "HTTPAPI.dll", "HttpRemoveUrlFromUrlGroup").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(UrlGroupId.toLong(), address(pFullyQualifiedUrl), Flags.toInt()).toUInt()

fun HttpRemoveUrlFromUrlGroup(UrlGroupId: ULong, pFullyQualifiedUrl: CValuesRef<*>?, Flags: UInt): UInt = memScoped { HttpRemoveUrlFromUrlGroup(UrlGroupId, pFullyQualifiedUrl?.getPointer(this), Flags) }

fun HttpSetUrlGroupProperty(UrlGroupId: ULong, Property: Int, PropertyInformation: CPointer<*>?, PropertyInformationLength: UInt): UInt = proc(procs, 21, "HTTPAPI.dll", "HttpSetUrlGroupProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(UrlGroupId.toLong(), Property, address(PropertyInformation), PropertyInformationLength.toInt()).toUInt()

fun HttpSetUrlGroupProperty(UrlGroupId: ULong, Property: Int, PropertyInformation: CValuesRef<*>?, PropertyInformationLength: UInt): UInt = memScoped { HttpSetUrlGroupProperty(UrlGroupId, Property, PropertyInformation?.getPointer(this), PropertyInformationLength) }

fun HttpQueryUrlGroupProperty(UrlGroupId: ULong, Property: Int, PropertyInformation: CPointer<*>?, PropertyInformationLength: UInt, ReturnLength: CPointer<*>?): UInt = proc(procs, 22, "HTTPAPI.dll", "HttpQueryUrlGroupProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(UrlGroupId.toLong(), Property, address(PropertyInformation), PropertyInformationLength.toInt(), address(ReturnLength)).toUInt()

fun HttpQueryUrlGroupProperty(UrlGroupId: ULong, Property: Int, PropertyInformation: CValuesRef<*>?, PropertyInformationLength: UInt, ReturnLength: CValuesRef<*>?): UInt = memScoped { HttpQueryUrlGroupProperty(UrlGroupId, Property, PropertyInformation?.getPointer(this), PropertyInformationLength, ReturnLength?.getPointer(this)) }

fun HttpPrepareUrl(Reserved: CPointer<*>?, Flags: UInt, Url: CPointer<*>?, PreparedUrl: CPointer<*>?): UInt = proc(procs, 23, "HTTPAPI.dll", "HttpPrepareUrl").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Reserved), Flags.toInt(), address(Url), address(PreparedUrl)).toUInt()

fun HttpPrepareUrl(Reserved: CValuesRef<*>?, Flags: UInt, Url: CValuesRef<*>?, PreparedUrl: CValuesRef<*>?): UInt = memScoped { HttpPrepareUrl(Reserved?.getPointer(this), Flags, Url?.getPointer(this), PreparedUrl?.getPointer(this)) }

fun HttpReceiveHttpRequest(RequestQueueHandle: CPointer<*>?, RequestId: ULong, Flags: UInt, RequestBuffer: CPointer<*>?, RequestBufferLength: UInt, BytesReturned: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 24, "HTTPAPI.dll", "HttpReceiveHttpRequest").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), RequestId.toLong(), Flags.toInt(), address(RequestBuffer), RequestBufferLength.toInt(), address(BytesReturned), address(Overlapped)).toUInt()

fun HttpReceiveHttpRequest(RequestQueueHandle: CValuesRef<*>?, RequestId: ULong, Flags: UInt, RequestBuffer: CValuesRef<*>?, RequestBufferLength: UInt, BytesReturned: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpReceiveHttpRequest(RequestQueueHandle?.getPointer(this), RequestId, Flags, RequestBuffer?.getPointer(this), RequestBufferLength, BytesReturned?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpReceiveRequestEntityBody(RequestQueueHandle: CPointer<*>?, RequestId: ULong, Flags: UInt, EntityBuffer: CPointer<*>?, EntityBufferLength: UInt, BytesReturned: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 25, "HTTPAPI.dll", "HttpReceiveRequestEntityBody").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), RequestId.toLong(), Flags.toInt(), address(EntityBuffer), EntityBufferLength.toInt(), address(BytesReturned), address(Overlapped)).toUInt()

fun HttpReceiveRequestEntityBody(RequestQueueHandle: CValuesRef<*>?, RequestId: ULong, Flags: UInt, EntityBuffer: CValuesRef<*>?, EntityBufferLength: UInt, BytesReturned: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpReceiveRequestEntityBody(RequestQueueHandle?.getPointer(this), RequestId, Flags, EntityBuffer?.getPointer(this), EntityBufferLength, BytesReturned?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpSendHttpResponse(RequestQueueHandle: CPointer<*>?, RequestId: ULong, Flags: UInt, HttpResponse: CPointer<*>?, CachePolicy: CPointer<*>?, BytesSent: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt, Overlapped: CPointer<*>?, LogData: CPointer<*>?): UInt = proc(procs, 26, "HTTPAPI.dll", "HttpSendHttpResponse").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), RequestId.toLong(), Flags.toInt(), address(HttpResponse), address(CachePolicy), address(BytesSent), address(Reserved1), Reserved2.toInt(), address(Overlapped), address(LogData)).toUInt()

fun HttpSendHttpResponse(RequestQueueHandle: CValuesRef<*>?, RequestId: ULong, Flags: UInt, HttpResponse: CValuesRef<*>?, CachePolicy: CValuesRef<*>?, BytesSent: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt, Overlapped: CValuesRef<*>?, LogData: CValuesRef<*>?): UInt = memScoped { HttpSendHttpResponse(RequestQueueHandle?.getPointer(this), RequestId, Flags, HttpResponse?.getPointer(this), CachePolicy?.getPointer(this), BytesSent?.getPointer(this), Reserved1?.getPointer(this), Reserved2, Overlapped?.getPointer(this), LogData?.getPointer(this)) }

fun HttpSendResponseEntityBody(RequestQueueHandle: CPointer<*>?, RequestId: ULong, Flags: UInt, EntityChunkCount: UShort, EntityChunks: CPointer<*>?, BytesSent: CPointer<*>?, Reserved1: CPointer<*>?, Reserved2: UInt, Overlapped: CPointer<*>?, LogData: CPointer<*>?): UInt = proc(procs, 27, "HTTPAPI.dll", "HttpSendResponseEntityBody").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), RequestId.toLong(), Flags.toInt(), EntityChunkCount.toInt(), address(EntityChunks), address(BytesSent), address(Reserved1), Reserved2.toInt(), address(Overlapped), address(LogData)).toUInt()

fun HttpSendResponseEntityBody(RequestQueueHandle: CValuesRef<*>?, RequestId: ULong, Flags: UInt, EntityChunkCount: UShort, EntityChunks: CValuesRef<*>?, BytesSent: CValuesRef<*>?, Reserved1: CValuesRef<*>?, Reserved2: UInt, Overlapped: CValuesRef<*>?, LogData: CValuesRef<*>?): UInt = memScoped { HttpSendResponseEntityBody(RequestQueueHandle?.getPointer(this), RequestId, Flags, EntityChunkCount, EntityChunks?.getPointer(this), BytesSent?.getPointer(this), Reserved1?.getPointer(this), Reserved2, Overlapped?.getPointer(this), LogData?.getPointer(this)) }

fun HttpDeclarePush(RequestQueueHandle: CPointer<*>?, RequestId: ULong, Verb: Int, Path: CPointer<*>?, Query: CPointer<*>?, Headers: CPointer<*>?): UInt = proc(procs, 28, "HTTPAPI.dll", "HttpDeclarePush").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(RequestQueueHandle), RequestId.toLong(), Verb, address(Path), address(Query), address(Headers)).toUInt()

fun HttpDeclarePush(RequestQueueHandle: CValuesRef<*>?, RequestId: ULong, Verb: Int, Path: CValuesRef<*>?, Query: CValuesRef<*>?, Headers: CValuesRef<*>?): UInt = memScoped { HttpDeclarePush(RequestQueueHandle?.getPointer(this), RequestId, Verb, Path?.getPointer(this), Query?.getPointer(this), Headers?.getPointer(this)) }

fun HttpWaitForDisconnect(RequestQueueHandle: CPointer<*>?, ConnectionId: ULong, Overlapped: CPointer<*>?): UInt = proc(procs, 29, "HTTPAPI.dll", "HttpWaitForDisconnect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RequestQueueHandle), ConnectionId.toLong(), address(Overlapped)).toUInt()

fun HttpWaitForDisconnect(RequestQueueHandle: CValuesRef<*>?, ConnectionId: ULong, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpWaitForDisconnect(RequestQueueHandle?.getPointer(this), ConnectionId, Overlapped?.getPointer(this)) }

fun HttpWaitForDisconnectEx(RequestQueueHandle: CPointer<*>?, ConnectionId: ULong, Reserved: UInt, Overlapped: CPointer<*>?): UInt = proc(procs, 30, "HTTPAPI.dll", "HttpWaitForDisconnectEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(RequestQueueHandle), ConnectionId.toLong(), Reserved.toInt(), address(Overlapped)).toUInt()

fun HttpWaitForDisconnectEx(RequestQueueHandle: CValuesRef<*>?, ConnectionId: ULong, Reserved: UInt, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpWaitForDisconnectEx(RequestQueueHandle?.getPointer(this), ConnectionId, Reserved, Overlapped?.getPointer(this)) }

fun HttpCancelHttpRequest(RequestQueueHandle: CPointer<*>?, RequestId: ULong, Overlapped: CPointer<*>?): UInt = proc(procs, 31, "HTTPAPI.dll", "HttpCancelHttpRequest").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RequestQueueHandle), RequestId.toLong(), address(Overlapped)).toUInt()

fun HttpCancelHttpRequest(RequestQueueHandle: CValuesRef<*>?, RequestId: ULong, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpCancelHttpRequest(RequestQueueHandle?.getPointer(this), RequestId, Overlapped?.getPointer(this)) }

fun HttpWaitForDemandStart(RequestQueueHandle: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 32, "HTTPAPI.dll", "HttpWaitForDemandStart").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RequestQueueHandle), address(Overlapped)).toUInt()

fun HttpWaitForDemandStart(RequestQueueHandle: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpWaitForDemandStart(RequestQueueHandle?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpIsFeatureSupported(FeatureId: Int): Int = proc(procs, 33, "HTTPAPI.dll", "HttpIsFeatureSupported").toCPointer<CFunction<(Int) -> Int>>()!!(FeatureId)

fun HttpDelegateRequestEx(RequestQueueHandle: CPointer<*>?, DelegateQueueHandle: CPointer<*>?, RequestId: ULong, DelegateUrlGroupId: ULong, PropertyInfoSetSize: UInt, PropertyInfoSet: CPointer<*>?): UInt = proc(procs, 34, "HTTPAPI.dll", "HttpDelegateRequestEx").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(RequestQueueHandle), address(DelegateQueueHandle), RequestId.toLong(), DelegateUrlGroupId.toLong(), PropertyInfoSetSize.toInt(), address(PropertyInfoSet)).toUInt()

fun HttpDelegateRequestEx(RequestQueueHandle: CValuesRef<*>?, DelegateQueueHandle: CValuesRef<*>?, RequestId: ULong, DelegateUrlGroupId: ULong, PropertyInfoSetSize: UInt, PropertyInfoSet: CValuesRef<*>?): UInt = memScoped { HttpDelegateRequestEx(RequestQueueHandle?.getPointer(this), DelegateQueueHandle?.getPointer(this), RequestId, DelegateUrlGroupId, PropertyInfoSetSize, PropertyInfoSet?.getPointer(this)) }

fun HttpFindUrlGroupId(FullyQualifiedUrl: CPointer<*>?, RequestQueueHandle: CPointer<*>?, UrlGroupId: CPointer<*>?): UInt = proc(procs, 35, "HTTPAPI.dll", "HttpFindUrlGroupId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(FullyQualifiedUrl), address(RequestQueueHandle), address(UrlGroupId)).toUInt()

fun HttpFindUrlGroupId(FullyQualifiedUrl: CValuesRef<*>?, RequestQueueHandle: CValuesRef<*>?, UrlGroupId: CValuesRef<*>?): UInt = memScoped { HttpFindUrlGroupId(FullyQualifiedUrl?.getPointer(this), RequestQueueHandle?.getPointer(this), UrlGroupId?.getPointer(this)) }

fun HttpFlushResponseCache(RequestQueueHandle: CPointer<*>?, UrlPrefix: CPointer<*>?, Flags: UInt, Overlapped: CPointer<*>?): UInt = proc(procs, 36, "HTTPAPI.dll", "HttpFlushResponseCache").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(RequestQueueHandle), address(UrlPrefix), Flags.toInt(), address(Overlapped)).toUInt()

fun HttpFlushResponseCache(RequestQueueHandle: CValuesRef<*>?, UrlPrefix: CValuesRef<*>?, Flags: UInt, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpFlushResponseCache(RequestQueueHandle?.getPointer(this), UrlPrefix?.getPointer(this), Flags, Overlapped?.getPointer(this)) }

fun HttpAddFragmentToCache(RequestQueueHandle: CPointer<*>?, UrlPrefix: CPointer<*>?, DataChunk: CPointer<*>?, CachePolicy: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 37, "HTTPAPI.dll", "HttpAddFragmentToCache").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(RequestQueueHandle), address(UrlPrefix), address(DataChunk), address(CachePolicy), address(Overlapped)).toUInt()

fun HttpAddFragmentToCache(RequestQueueHandle: CValuesRef<*>?, UrlPrefix: CValuesRef<*>?, DataChunk: CValuesRef<*>?, CachePolicy: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpAddFragmentToCache(RequestQueueHandle?.getPointer(this), UrlPrefix?.getPointer(this), DataChunk?.getPointer(this), CachePolicy?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpReadFragmentFromCache(RequestQueueHandle: CPointer<*>?, UrlPrefix: CPointer<*>?, ByteRange: CPointer<*>?, Buffer: CPointer<*>?, BufferLength: UInt, BytesRead: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 38, "HTTPAPI.dll", "HttpReadFragmentFromCache").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RequestQueueHandle), address(UrlPrefix), address(ByteRange), address(Buffer), BufferLength.toInt(), address(BytesRead), address(Overlapped)).toUInt()

fun HttpReadFragmentFromCache(RequestQueueHandle: CValuesRef<*>?, UrlPrefix: CValuesRef<*>?, ByteRange: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferLength: UInt, BytesRead: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpReadFragmentFromCache(RequestQueueHandle?.getPointer(this), UrlPrefix?.getPointer(this), ByteRange?.getPointer(this), Buffer?.getPointer(this), BufferLength, BytesRead?.getPointer(this), Overlapped?.getPointer(this)) }

fun HttpSetServiceConfiguration(ServiceHandle: CPointer<*>?, ConfigId: Int, pConfigInformation: CPointer<*>?, ConfigInformationLength: UInt, pOverlapped: CPointer<*>?): UInt = proc(procs, 39, "HTTPAPI.dll", "HttpSetServiceConfiguration").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ServiceHandle), ConfigId, address(pConfigInformation), ConfigInformationLength.toInt(), address(pOverlapped)).toUInt()

fun HttpSetServiceConfiguration(ServiceHandle: CValuesRef<*>?, ConfigId: Int, pConfigInformation: CValuesRef<*>?, ConfigInformationLength: UInt, pOverlapped: CValuesRef<*>?): UInt = memScoped { HttpSetServiceConfiguration(ServiceHandle?.getPointer(this), ConfigId, pConfigInformation?.getPointer(this), ConfigInformationLength, pOverlapped?.getPointer(this)) }

fun HttpUpdateServiceConfiguration(Handle: CPointer<*>?, ConfigId: Int, ConfigInfo: CPointer<*>?, ConfigInfoLength: UInt, Overlapped: CPointer<*>?): UInt = proc(procs, 40, "HTTPAPI.dll", "HttpUpdateServiceConfiguration").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Handle), ConfigId, address(ConfigInfo), ConfigInfoLength.toInt(), address(Overlapped)).toUInt()

fun HttpUpdateServiceConfiguration(Handle: CValuesRef<*>?, ConfigId: Int, ConfigInfo: CValuesRef<*>?, ConfigInfoLength: UInt, Overlapped: CValuesRef<*>?): UInt = memScoped { HttpUpdateServiceConfiguration(Handle?.getPointer(this), ConfigId, ConfigInfo?.getPointer(this), ConfigInfoLength, Overlapped?.getPointer(this)) }

fun HttpDeleteServiceConfiguration(ServiceHandle: CPointer<*>?, ConfigId: Int, pConfigInformation: CPointer<*>?, ConfigInformationLength: UInt, pOverlapped: CPointer<*>?): UInt = proc(procs, 41, "HTTPAPI.dll", "HttpDeleteServiceConfiguration").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ServiceHandle), ConfigId, address(pConfigInformation), ConfigInformationLength.toInt(), address(pOverlapped)).toUInt()

fun HttpDeleteServiceConfiguration(ServiceHandle: CValuesRef<*>?, ConfigId: Int, pConfigInformation: CValuesRef<*>?, ConfigInformationLength: UInt, pOverlapped: CValuesRef<*>?): UInt = memScoped { HttpDeleteServiceConfiguration(ServiceHandle?.getPointer(this), ConfigId, pConfigInformation?.getPointer(this), ConfigInformationLength, pOverlapped?.getPointer(this)) }

fun HttpQueryServiceConfiguration(ServiceHandle: CPointer<*>?, ConfigId: Int, pInput: CPointer<*>?, InputLength: UInt, pOutput: CPointer<*>?, OutputLength: UInt, pReturnLength: CPointer<*>?, pOverlapped: CPointer<*>?): UInt = proc(procs, 42, "HTTPAPI.dll", "HttpQueryServiceConfiguration").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ServiceHandle), ConfigId, address(pInput), InputLength.toInt(), address(pOutput), OutputLength.toInt(), address(pReturnLength), address(pOverlapped)).toUInt()

fun HttpQueryServiceConfiguration(ServiceHandle: CValuesRef<*>?, ConfigId: Int, pInput: CValuesRef<*>?, InputLength: UInt, pOutput: CValuesRef<*>?, OutputLength: UInt, pReturnLength: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): UInt = memScoped { HttpQueryServiceConfiguration(ServiceHandle?.getPointer(this), ConfigId, pInput?.getPointer(this), InputLength, pOutput?.getPointer(this), OutputLength, pReturnLength?.getPointer(this), pOverlapped?.getPointer(this)) }

fun HttpGetExtension(Version: CValue<HTTPAPI_VERSION>, Extension: UInt, Buffer: CPointer<*>?, BufferSize: UInt): UInt = memScoped { proc(procs, 43, "HTTPAPI.dll", "HttpGetExtension").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(byValue(Version.getPointer(this), sizeOf<HTTPAPI_VERSION>()), Extension.toInt(), address(Buffer), BufferSize.toInt()).toUInt() }

fun HttpGetExtension(Version: CValue<HTTPAPI_VERSION>, Extension: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { HttpGetExtension(Version, Extension, Buffer?.getPointer(this), BufferSize) }

class HTTP2_SETTINGS_LIMITS_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Http2MaxSettingsPerFrame: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Http2MaxSettingsPerMinute: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HTTP2_WINDOW_SIZE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Http2ReceiveWindowSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class HTTPAPI_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var HttpApiMajorVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HttpApiMinorVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias HTTP_503_RESPONSE_VERBOSITY = Int

const val Http503ResponseVerbosityBasic: Int = 0

const val Http503ResponseVerbosityLimited: Int = 1

const val Http503ResponseVerbosityFull: Int = 2

typealias HTTP_AUTHENTICATION_HARDENING_LEVELS = Int

const val HttpAuthenticationHardeningLegacy: Int = 0

const val HttpAuthenticationHardeningMedium: Int = 1

const val HttpAuthenticationHardeningStrict: Int = 2

typealias HTTP_AUTH_STATUS = Int

const val HttpAuthStatusSuccess: Int = 0

const val HttpAuthStatusNotAuthenticated: Int = 1

const val HttpAuthStatusFailure: Int = 2

class HTTP_BANDWIDTH_LIMIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var MaxBandwidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HTTP_BINDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var RequestQueueHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_BYTE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var StartingOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class HTTP_CACHE_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Policy: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SecondsToLive: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias HTTP_CACHE_POLICY_TYPE = Int

const val HttpCachePolicyNocache: Int = 0

const val HttpCachePolicyUserInvalidates: Int = 1

const val HttpCachePolicyTimeToLive: Int = 2

const val HttpCachePolicyMaximum: Int = 3

class HTTP_CERT_CONFIG_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 2)

    val CertHash: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val CertStoreName: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class HTTP_CERT_CONFIG_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CertConfigCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CertConfigs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_CHANNEL_BIND_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Hardening: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServiceNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumberOfServiceNames: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class HTTP_CONNECTION_LIMIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var MaxConnections: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HTTP_COOKED_URL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var FullUrlLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HostLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var AbsPathLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var QueryStringLength: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var pFullUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pHost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pAbsPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pQueryString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias HTTP_CREATE_REQUEST_QUEUE_PROPERTY_ID = Int

const val CreateRequestQueueExternalIdProperty: Int = 1

const val CreateRequestQueueMax: Int = 2

class HTTP_CREATE_REQUEST_QUEUE_PROPERTY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PropertyId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PropertyInfoLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PropertyInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_DATA_CHUNK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _FromMemory_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var pBuffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var BufferLength: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        class _FromFileHandle_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val ByteRange: HTTP_BYTE_RANGE get() = memberAt(0L)
            var FileHandle: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        class _FromFragmentCache_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var FragmentNameLength: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var pFragmentName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _FromFragmentCacheEx_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val ByteRange: HTTP_BYTE_RANGE get() = memberAt(0L)
            var pFragmentName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        class _Trailers_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var TrailerCount: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var pTrailers: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _FromWinHttpFastForwarding_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 1)

            val WhFastForwardingData: HTTP_WINHTTP_FAST_FORWARDING_DATA get() = memberAt(0L)
        }

        val FromMemory: _FromMemory_e__Struct get() = memberAt(0L)
        val FromFileHandle: _FromFileHandle_e__Struct get() = memberAt(0L)
        val FromFragmentCache: _FromFragmentCache_e__Struct get() = memberAt(0L)
        val FromFragmentCacheEx: _FromFragmentCacheEx_e__Struct get() = memberAt(0L)
        val Trailers: _Trailers_e__Struct get() = memberAt(0L)
        val FromWinHttpFastForwarding: _FromWinHttpFastForwarding_e__Struct get() = memberAt(0L)
    }

    var DataChunkType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias HTTP_DATA_CHUNK_TYPE = Int

const val HttpDataChunkFromMemory: Int = 0

const val HttpDataChunkFromFileHandle: Int = 1

const val HttpDataChunkFromFragmentCache: Int = 2

const val HttpDataChunkFromFragmentCacheEx: Int = 3

const val HttpDataChunkTrailers: Int = 4

const val HttpDataChunkFromWinHttpFastForwarding: Int = 5

const val HttpDataChunkMaximum: Int = 6

typealias HTTP_DELEGATE_REQUEST_PROPERTY_ID = Int

const val DelegateRequestReservedProperty: Int = 0

const val DelegateRequestDelegateUrlProperty: Int = 1

class HTTP_DELEGATE_REQUEST_PROPERTY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PropertyId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PropertyInfoLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PropertyInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias HTTP_ENABLED_STATE = Int

const val HttpEnabledStateActive: Int = 0

const val HttpEnabledStateInactive: Int = 1

class HTTP_ERROR_HEADERS_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var StatusCode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HeaderCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Headers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_FAST_FORWARD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var EnableFastForwarding: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

typealias HTTP_FEATURE_ID = Int

const val HttpFeatureUnknown: Int = 0

const val HttpFeatureResponseTrailers: Int = 1

const val HttpFeatureApiTimings: Int = 2

const val HttpFeatureDelegateEx: Int = 3

const val HttpFeatureHttp3: Int = 4

const val HttpFeatureTlsSessionTickets: Int = 5

const val HttpFeatureDisableTlsSessionId: Int = 6

const val HttpFeatureTlsDualCerts: Int = 7

const val HttpFeatureAutomaticChunkedEncoding: Int = 8

const val HttpFeatureDedicatedReqQueueDelegationType: Int = 9

const val HttpFeatureFastForwardResponse: Int = 10

const val HttpFeatureCacheTlsClientHello: Int = 11

const val HttpFeatureIdleConnectionTimeoutRequestProperty: Int = 12

const val HttpFeatureDisableAiaFlag: Int = 13

const val HttpFeatureDscp: Int = 14

const val HttpFeatureQueryCipherInfo: Int = 15

const val HttpFeatureQueryInitialPacketTtl: Int = 16

const val HttpFeatureTlsHandshakePerformanceCounters: Int = 17

const val HttpFeatureLast: Int = 18

const val HttpFeaturemax: Int = -1

class HTTP_FLOWRATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var MaxBandwidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxPeakBandwidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BurstSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias HTTP_HEADER_ID = Int

const val HttpHeaderCacheControl: Int = 0

const val HttpHeaderConnection: Int = 1

const val HttpHeaderDate: Int = 2

const val HttpHeaderKeepAlive: Int = 3

const val HttpHeaderPragma: Int = 4

const val HttpHeaderTrailer: Int = 5

const val HttpHeaderTransferEncoding: Int = 6

const val HttpHeaderUpgrade: Int = 7

const val HttpHeaderVia: Int = 8

const val HttpHeaderWarning: Int = 9

const val HttpHeaderAllow: Int = 10

const val HttpHeaderContentLength: Int = 11

const val HttpHeaderContentType: Int = 12

const val HttpHeaderContentEncoding: Int = 13

const val HttpHeaderContentLanguage: Int = 14

const val HttpHeaderContentLocation: Int = 15

const val HttpHeaderContentMd5: Int = 16

const val HttpHeaderContentRange: Int = 17

const val HttpHeaderExpires: Int = 18

const val HttpHeaderLastModified: Int = 19

const val HttpHeaderAccept: Int = 20

const val HttpHeaderAcceptCharset: Int = 21

const val HttpHeaderAcceptEncoding: Int = 22

const val HttpHeaderAcceptLanguage: Int = 23

const val HttpHeaderAuthorization: Int = 24

const val HttpHeaderCookie: Int = 25

const val HttpHeaderExpect: Int = 26

const val HttpHeaderFrom: Int = 27

const val HttpHeaderHost: Int = 28

const val HttpHeaderIfMatch: Int = 29

const val HttpHeaderIfModifiedSince: Int = 30

const val HttpHeaderIfNoneMatch: Int = 31

const val HttpHeaderIfRange: Int = 32

const val HttpHeaderIfUnmodifiedSince: Int = 33

const val HttpHeaderMaxForwards: Int = 34

const val HttpHeaderProxyAuthorization: Int = 35

const val HttpHeaderReferer: Int = 36

const val HttpHeaderRange: Int = 37

const val HttpHeaderTe: Int = 38

const val HttpHeaderTranslate: Int = 39

const val HttpHeaderUserAgent: Int = 40

const val HttpHeaderRequestMaximum: Int = 41

const val HttpHeaderAcceptRanges: Int = 20

const val HttpHeaderAge: Int = 21

const val HttpHeaderEtag: Int = 22

const val HttpHeaderLocation: Int = 23

const val HttpHeaderProxyAuthenticate: Int = 24

const val HttpHeaderRetryAfter: Int = 25

const val HttpHeaderServer: Int = 26

const val HttpHeaderSetCookie: Int = 27

const val HttpHeaderVary: Int = 28

const val HttpHeaderWwwAuthenticate: Int = 29

const val HttpHeaderResponseMaximum: Int = 30

const val HttpHeaderMaximum: Int = 41

typealias HTTP_INITIALIZE = UInt

const val HTTP_INITIALIZE_CONFIG: UInt = 0x2u

const val HTTP_INITIALIZE_SERVER: UInt = 0x1u

class HTTP_KNOWN_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RawValueLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pRawValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_LISTEN_ENDPOINT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var EnableSharing: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class HTTP_LOGGING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var LoggingFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SoftwareName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SoftwareNameLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var DirectoryNameLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var DirectoryName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Fields: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var pExtFields: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NumOfExtFields: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var MaxRecordSize: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var RolloverType: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var RolloverSize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias HTTP_LOGGING_ROLLOVER_TYPE = Int

const val HttpLoggingRolloverSize: Int = 0

const val HttpLoggingRolloverDaily: Int = 1

const val HttpLoggingRolloverWeekly: Int = 2

const val HttpLoggingRolloverMonthly: Int = 3

const val HttpLoggingRolloverHourly: Int = 4

typealias HTTP_LOGGING_TYPE = Int

const val HttpLoggingTypeW3C: Int = 0

const val HttpLoggingTypeIIS: Int = 1

const val HttpLoggingTypeNCSA: Int = 2

const val HttpLoggingTypeRaw: Int = 3

class HTTP_LOG_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias HTTP_LOG_DATA_TYPE = Int

const val HttpLogDataTypeFields: Int = 0

class HTTP_LOG_FIELDS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    val Base: HTTP_LOG_DATA get() = memberAt(0L)
    var UserNameLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var UriStemLength: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ClientIpLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var ServerNameLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var ServiceNameLength: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var ServerIpLength: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var MethodLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var UriQueryLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var HostLength: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var UserAgentLength: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var CookieLength: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var ReferrerLength: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var UriStem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClientIp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ServerIp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Method: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var UriQuery: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Host: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var UserAgent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var Cookie: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var Referrer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var ServerPort: UShort
        get() = memberAt<UShortVar>(128L).value
        set(value) {
            memberAt<UShortVar>(128L).value = value
        }
    var ProtocolStatus: UShort
        get() = memberAt<UShortVar>(130L).value
        set(value) {
            memberAt<UShortVar>(130L).value = value
        }
    var Win32Status: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var MethodNum: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var SubStatus: UShort
        get() = memberAt<UShortVar>(140L).value
        set(value) {
            memberAt<UShortVar>(140L).value = value
        }
}

class HTTP_MULTIPLE_KNOWN_HEADERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var HeaderId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var KnownHeaderCount: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var KnownHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class HTTP_PERFORMANCE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias HTTP_PERFORMANCE_PARAM_TYPE = Int

const val PerformanceParamSendBufferingFlags: Int = 0

const val PerformanceParamAggressiveICW: Int = 1

const val PerformanceParamMaxSendBufferSize: Int = 2

const val PerformanceParamMaxConcurrentClientStreams: Int = 3

const val PerformanceParamMaxReceiveBufferSize: Int = 4

const val PerformanceParamDecryptOnSspiThread: Int = 5

const val PerformanceParamMax: Int = 6

class HTTP_PROPERTY_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class HTTP_PROTECTION_LEVEL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var Level: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias HTTP_PROTECTION_LEVEL_TYPE = Int

const val HttpProtectionLevelUnrestricted: Int = 0

const val HttpProtectionLevelEdgeRestricted: Int = 1

const val HttpProtectionLevelRestricted: Int = 2

class HTTP_QOS_SETTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var QosType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var QosSetting: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias HTTP_QOS_SETTING_TYPE = Int

const val HttpQosSettingTypeBandwidth: Int = 0

const val HttpQosSettingTypeConnectionLimit: Int = 1

const val HttpQosSettingTypeFlowRate: Int = 2

class HTTP_QUERY_REQUEST_QUALIFIER_QUIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Freshness: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class HTTP_QUERY_REQUEST_QUALIFIER_TCP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Freshness: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class HTTP_QUIC_API_TIMINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(384, 8)

    val ConnectionTimings: HTTP_QUIC_CONNECTION_API_TIMINGS get() = memberAt(0L)
    val StreamTimings: HTTP_QUIC_STREAM_API_TIMINGS get() = memberAt(240L)
}

class HTTP_QUIC_CONNECTION_API_TIMINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var OpenTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var CloseTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var StartTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ShutdownTime: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SecConfigCreateTime: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var SecConfigDeleteTime: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var GetParamCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var GetParamSum: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var SetParamCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var SetParamSum: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var SetCallbackHandlerCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var SetCallbackHandlerSum: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    val ControlStreamTimings: HTTP_QUIC_STREAM_API_TIMINGS get() = memberAt(96L)
}

class HTTP_QUIC_STREAM_API_TIMINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var OpenCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var OpenSum: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CloseCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CloseSum: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var StartCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var StartSum: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ShutdownCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ShutdownSum: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var SendCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var SendSum: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ReceiveSetEnabledCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ReceiveSetEnabledSum: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var GetParamCount: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var GetParamSum: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var SetParamCount: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var SetParamSum: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var SetCallbackHandlerCount: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var SetCallbackHandlerSum: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
}

class HTTP_QUIC_STREAM_REQUEST_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var StreamWaitStart: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var StreamWaitEnd: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var RequestHeadersCompressionStart: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var RequestHeadersCompressionEnd: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ResponseHeadersDecompressionStart: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ResponseHeadersDecompressionEnd: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var RequestHeadersCompressedSize: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ResponseHeadersCompressedSize: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

typealias HTTP_RECEIVE_HTTP_REQUEST_FLAGS = UInt

const val HTTP_RECEIVE_REQUEST_FLAG_COPY_BODY: UInt = 0x1u

const val HTTP_RECEIVE_REQUEST_FLAG_FLUSH_BODY: UInt = 0x2u

class HTTP_REQUEST_AUTH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var AuthStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SecStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AuthType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var AccessToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ContextAttributes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PackedContextLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PackedContextType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PackedContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var MutualAuthDataLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pMutualAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var PackageNameLength: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var pPackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias HTTP_REQUEST_AUTH_TYPE = Int

const val HttpRequestAuthTypeNone: Int = 0

const val HttpRequestAuthTypeBasic: Int = 1

const val HttpRequestAuthTypeDigest: Int = 2

const val HttpRequestAuthTypeNTLM: Int = 3

const val HttpRequestAuthTypeNegotiate: Int = 4

const val HttpRequestAuthTypeKerberos: Int = 5

class HTTP_REQUEST_CHANNEL_BIND_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ChannelToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ChannelTokenSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class HTTP_REQUEST_DSCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var DscpTag: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class HTTP_REQUEST_HEADERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(688, 8)

    var UnknownHeaderCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pUnknownHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var TrailerCount: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var pTrailers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val KnownHeaders: CPointer<HTTP_KNOWN_HEADER> get() = arrayMemberAt(32L)
}

class HTTP_REQUEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InfoType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var InfoLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_REQUEST_INFO_PROPERTY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var RequestInfoFlags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias HTTP_REQUEST_INFO_TYPE = Int

const val HttpRequestInfoTypeAuth: Int = 0

const val HttpRequestInfoTypeChannelBind: Int = 1

const val HttpRequestInfoTypeSslProtocol: Int = 2

const val HttpRequestInfoTypeSslTokenBindingDraft: Int = 3

const val HttpRequestInfoTypeSslTokenBinding: Int = 4

const val HttpRequestInfoTypeRequestTiming: Int = 5

const val HttpRequestInfoTypeTcpInfoV0: Int = 6

const val HttpRequestInfoTypeRequestSizing: Int = 7

const val HttpRequestInfoTypeQuicStats: Int = 8

const val HttpRequestInfoTypeTcpInfoV1: Int = 9

const val HttpRequestInfoTypeQuicStatsV2: Int = 10

const val HttpRequestInfoTypeTcpInfoV2: Int = 11

const val HttpRequestInfoTypeTransportIdleConnectionTimeout: Int = 12

const val HttpRequestInfoTypeDscpTag: Int = 13

const val HttpRequestInfoTypeInitialPacketTtl: Int = 14

class HTTP_REQUEST_INITIAL_PACKET_TTL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var InitialPacketTtl: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

typealias HTTP_REQUEST_PROPERTY = Int

const val HttpRequestPropertyIsb: Int = 0

const val HttpRequestPropertyTcpInfoV0: Int = 1

const val HttpRequestPropertyQuicStats: Int = 2

const val HttpRequestPropertyTcpInfoV1: Int = 3

const val HttpRequestPropertySni: Int = 4

const val HttpRequestPropertyStreamError: Int = 5

const val HttpRequestPropertyWskApiTimings: Int = 6

const val HttpRequestPropertyQuicApiTimings: Int = 7

const val HttpRequestPropertyQuicStatsV2: Int = 8

const val HttpRequestPropertyQuicStreamStats: Int = 9

const val HttpRequestPropertyTcpInfoV2: Int = 10

const val HttpRequestPropertyTlsClientHello: Int = 11

const val HttpRequestPropertyTransportIdleConnectionTimeout: Int = 12

const val HttpRequestPropertyDscpTag: Int = 13

const val HttpRequestPropertyTlsCipherInfo: Int = 14

class HTTP_REQUEST_PROPERTY_SNI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(516, 4)

    val Hostname: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
}

class HTTP_REQUEST_PROPERTY_STREAM_ERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ErrorCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class HTTP_REQUEST_QUEUE_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class HTTP_REQUEST_SIZING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Flags: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var RequestIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RequestSizingCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val RequestSizing: CPointer<ULongVar> get() = arrayMemberAt(16L)
}

typealias HTTP_REQUEST_SIZING_TYPE = Int

const val HttpRequestSizingTypeTlsHandshakeLeg1ClientData: Int = 0

const val HttpRequestSizingTypeTlsHandshakeLeg1ServerData: Int = 1

const val HttpRequestSizingTypeTlsHandshakeLeg2ClientData: Int = 2

const val HttpRequestSizingTypeTlsHandshakeLeg2ServerData: Int = 3

const val HttpRequestSizingTypeHeaders: Int = 4

const val HttpRequestSizingTypeMax: Int = 5

class HTTP_REQUEST_TIMING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(248, 8)

    var RequestTimingCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val RequestTiming: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

typealias HTTP_REQUEST_TIMING_TYPE = Int

const val HttpRequestTimingTypeConnectionStart: Int = 0

const val HttpRequestTimingTypeDataStart: Int = 1

const val HttpRequestTimingTypeTlsCertificateLoadStart: Int = 2

const val HttpRequestTimingTypeTlsCertificateLoadEnd: Int = 3

const val HttpRequestTimingTypeTlsHandshakeLeg1Start: Int = 4

const val HttpRequestTimingTypeTlsHandshakeLeg1End: Int = 5

const val HttpRequestTimingTypeTlsHandshakeLeg2Start: Int = 6

const val HttpRequestTimingTypeTlsHandshakeLeg2End: Int = 7

const val HttpRequestTimingTypeTlsAttributesQueryStart: Int = 8

const val HttpRequestTimingTypeTlsAttributesQueryEnd: Int = 9

const val HttpRequestTimingTypeTlsClientCertQueryStart: Int = 10

const val HttpRequestTimingTypeTlsClientCertQueryEnd: Int = 11

const val HttpRequestTimingTypeHttp2StreamStart: Int = 12

const val HttpRequestTimingTypeHttp2HeaderDecodeStart: Int = 13

const val HttpRequestTimingTypeHttp2HeaderDecodeEnd: Int = 14

const val HttpRequestTimingTypeRequestHeaderParseStart: Int = 15

const val HttpRequestTimingTypeRequestHeaderParseEnd: Int = 16

const val HttpRequestTimingTypeRequestRoutingStart: Int = 17

const val HttpRequestTimingTypeRequestRoutingEnd: Int = 18

const val HttpRequestTimingTypeRequestQueuedForInspection: Int = 19

const val HttpRequestTimingTypeRequestDeliveredForInspection: Int = 20

const val HttpRequestTimingTypeRequestReturnedAfterInspection: Int = 21

const val HttpRequestTimingTypeRequestQueuedForDelegation: Int = 22

const val HttpRequestTimingTypeRequestDeliveredForDelegation: Int = 23

const val HttpRequestTimingTypeRequestReturnedAfterDelegation: Int = 24

const val HttpRequestTimingTypeRequestQueuedForIO: Int = 25

const val HttpRequestTimingTypeRequestDeliveredForIO: Int = 26

const val HttpRequestTimingTypeHttp3StreamStart: Int = 27

const val HttpRequestTimingTypeHttp3HeaderDecodeStart: Int = 28

const val HttpRequestTimingTypeHttp3HeaderDecodeEnd: Int = 29

const val HttpRequestTimingTypeMax: Int = 30

class HTTP_REQUEST_TOKEN_BINDING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var TokenBinding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var TokenBindingSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EKM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var EKMSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var KeyType: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
}

class HTTP_REQUEST_TRANSPORT_IDLE_CONNECTION_TIMEOUT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var TransportIdleConnectionTimeout: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class HTTP_REQUEST_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(848, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ConnectionId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var RequestId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var UrlContext: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Version: HTTP_VERSION get() = memberAt(32L)
    var Verb: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var UnknownVerbLength: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var RawUrlLength: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var pUnknownVerb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pRawUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val CookedUrl: HTTP_COOKED_URL get() = memberAt(64L)
    val Address: HTTP_TRANSPORT_ADDRESS get() = memberAt(104L)
    val Headers: HTTP_REQUEST_HEADERS get() = memberAt(120L)
    var BytesReceived: ULong
        get() = memberAt<ULongVar>(808L).value
        set(value) {
            memberAt<ULongVar>(808L).value = value
        }
    var EntityChunkCount: UShort
        get() = memberAt<UShortVar>(816L).value
        set(value) {
            memberAt<UShortVar>(816L).value = value
        }
    var pEntityChunks: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(824L).value
        set(value) {
            memberAt<COpaquePointerVar>(824L).value = value
        }
    var RawConnectionId: ULong
        get() = memberAt<ULongVar>(832L).value
        set(value) {
            memberAt<ULongVar>(832L).value = value
        }
    var pSslInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(840L).value
        set(value) {
            memberAt<COpaquePointerVar>(840L).value = value
        }
}

class HTTP_REQUEST_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(864, 8)

    val Base: HTTP_REQUEST_V1 get() = memberAt(0L)
    var RequestInfoCount: UShort
        get() = memberAt<UShortVar>(848L).value
        set(value) {
            memberAt<UShortVar>(848L).value = value
        }
    var pRequestInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(856L).value
        set(value) {
            memberAt<COpaquePointerVar>(856L).value = value
        }
}

class HTTP_RESPONSE_HEADERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 8)

    var UnknownHeaderCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pUnknownHeaders: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var TrailerCount: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var pTrailers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val KnownHeaders: CPointer<HTTP_KNOWN_HEADER> get() = arrayMemberAt(32L)
}

class HTTP_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias HTTP_RESPONSE_INFO_TYPE = Int

const val HttpResponseInfoTypeMultipleKnownHeaders: Int = 0

const val HttpResponseInfoTypeAuthenticationProperty: Int = 1

const val HttpResponseInfoTypeQoSProperty: Int = 2

const val HttpResponseInfoTypeChannelBind: Int = 3

class HTTP_RESPONSE_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Version: HTTP_VERSION get() = memberAt(4L)
    var StatusCode: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var ReasonLength: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var pReason: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Headers: HTTP_RESPONSE_HEADERS get() = memberAt(24L)
    var EntityChunkCount: UShort
        get() = memberAt<UShortVar>(536L).value
        set(value) {
            memberAt<UShortVar>(536L).value = value
        }
    var pEntityChunks: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(544L).value
        set(value) {
            memberAt<COpaquePointerVar>(544L).value = value
        }
}

class HTTP_RESPONSE_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(568, 8)

    val Base: HTTP_RESPONSE_V1 get() = memberAt(0L)
    var ResponseInfoCount: UShort
        get() = memberAt<UShortVar>(552L).value
        set(value) {
            memberAt<UShortVar>(552L).value = value
        }
    var pResponseInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(560L).value
        set(value) {
            memberAt<COpaquePointerVar>(560L).value = value
        }
}

typealias HTTP_SCHEME = Int

const val HttpSchemeHttp: Int = 0

const val HttpSchemeHttps: Int = 1

const val HttpSchemeMaximum: Int = 2

class HTTP_SERVER_AUTHENTICATION_BASIC_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RealmLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Realm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_SERVER_AUTHENTICATION_DIGEST_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DomainNameLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var DomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RealmLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Realm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class HTTP_SERVER_AUTHENTICATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var AuthSchemes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ReceiveMutualAuth: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var ReceiveContextHandle: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var DisableNTLMCredentialCaching: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ExFlags: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    val DigestParams: HTTP_SERVER_AUTHENTICATION_DIGEST_PARAMS get() = memberAt(16L)
    val BasicParams: HTTP_SERVER_AUTHENTICATION_BASIC_PARAMS get() = memberAt(48L)
}

typealias HTTP_SERVER_PROPERTY = Int

const val HttpServerAuthenticationProperty: Int = 0

const val HttpServerLoggingProperty: Int = 1

const val HttpServerQosProperty: Int = 2

const val HttpServerTimeoutsProperty: Int = 3

const val HttpServerQueueLengthProperty: Int = 4

const val HttpServerStateProperty: Int = 5

const val HttpServer503VerbosityProperty: Int = 6

const val HttpServerBindingProperty: Int = 7

const val HttpServerExtendedAuthenticationProperty: Int = 8

const val HttpServerListenEndpointProperty: Int = 9

const val HttpServerChannelBindProperty: Int = 10

const val HttpServerProtectionLevelProperty: Int = 11

const val HttpServerDelegationProperty: Int = 16

const val HttpServerFastForwardingProperty: Int = 18

const val HttpServerRequestInfoProperty: Int = 19

class HTTP_SERVICE_BINDING_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Base: HTTP_SERVICE_BINDING_BASE get() = memberAt(0L)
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
}

class HTTP_SERVICE_BINDING_BASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias HTTP_SERVICE_BINDING_TYPE = Int

const val HttpServiceBindingTypeNone: Int = 0

const val HttpServiceBindingTypeW: Int = 1

const val HttpServiceBindingTypeA: Int = 2

class HTTP_SERVICE_BINDING_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Base: HTTP_SERVICE_BINDING_BASE get() = memberAt(0L)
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
}

typealias HTTP_SERVICE_CONFIG_CACHE_KEY = Int

const val MaxCacheResponseSize: Int = 0

const val CacheRangeChunkSize: Int = 1

class HTTP_SERVICE_CONFIG_CACHE_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var KeyDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ParamDesc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias HTTP_SERVICE_CONFIG_ID = Int

const val HttpServiceConfigIPListenList: Int = 0

const val HttpServiceConfigSSLCertInfo: Int = 1

const val HttpServiceConfigUrlAclInfo: Int = 2

const val HttpServiceConfigTimeout: Int = 3

const val HttpServiceConfigCache: Int = 4

const val HttpServiceConfigSslSniCertInfo: Int = 5

const val HttpServiceConfigSslCcsCertInfo: Int = 6

const val HttpServiceConfigSetting: Int = 7

const val HttpServiceConfigSslCertInfoEx: Int = 8

const val HttpServiceConfigSslSniCertInfoEx: Int = 9

const val HttpServiceConfigSslCcsCertInfoEx: Int = 10

const val HttpServiceConfigSslScopedCcsCertInfo: Int = 11

const val HttpServiceConfigSslScopedCcsCertInfoEx: Int = 12

const val HttpServiceConfigMax: Int = 13

class HTTP_SERVICE_CONFIG_IP_LISTEN_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AddrLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var pAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_SERVICE_CONFIG_IP_LISTEN_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var AddrCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val AddrList: CPointer<windows.win32.networking.winsock.SOCKADDR_STORAGE> get() = arrayMemberAt(8L)
}

typealias HTTP_SERVICE_CONFIG_QUERY_TYPE = Int

const val HttpServiceConfigQueryExact: Int = 0

const val HttpServiceConfigQueryNext: Int = 1

const val HttpServiceConfigQueryMax: Int = 2

typealias HTTP_SERVICE_CONFIG_SETTING_KEY = Int

const val HttpNone: Int = 0

const val HttpTlsThrottle: Int = 1

class HTTP_SERVICE_CONFIG_SETTING_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var KeyDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ParamDesc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_CCS_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val LocalAddress: windows.win32.networking.winsock.SOCKADDR_STORAGE get() = memberAt(0L)
}

class HTTP_SERVICE_CONFIG_SSL_CCS_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_CCS_KEY get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_CCS_QUERY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_CCS_KEY get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var ParamType: Int
        get() = memberAt<IntVar>(140L).value
        set(value) {
            memberAt<IntVar>(140L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_CCS_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_CCS_KEY get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_SSL_PARAM get() = memberAt(128L)
}

class HTTP_SERVICE_CONFIG_SSL_CCS_SET_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_CCS_KEY get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_SSL_PARAM_EX get() = memberAt(128L)
}

class HTTP_SERVICE_CONFIG_SSL_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pIpPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_KEY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val IpPort: windows.win32.networking.winsock.SOCKADDR_STORAGE get() = memberAt(0L)
}

class HTTP_SERVICE_CONFIG_SSL_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var SslHashLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pSslHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val AppId: GUID get() = memberAt(16L)
    var pSslCertStoreName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DefaultCertCheckMode: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DefaultRevocationFreshnessTime: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var DefaultRevocationUrlRetrievalTimeout: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pDefaultSslCtlIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pDefaultSslCtlStoreName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DefaultFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_PARAM_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val Http2WindowSizeParam: HTTP2_WINDOW_SIZE_PARAM get() = memberAt(0L)
        val Http2SettingsLimitsParam: HTTP2_SETTINGS_LIMITS_PARAM get() = memberAt(0L)
        val HttpPerformanceParam: HTTP_PERFORMANCE_PARAM get() = memberAt(0L)
        val HttpTlsRestrictionsParam: HTTP_TLS_RESTRICTIONS_PARAM get() = memberAt(0L)
        val HttpErrorHeadersParam: HTTP_ERROR_HEADERS_PARAM get() = memberAt(0L)
        val HttpTlsSessionTicketKeysParam: HTTP_TLS_SESSION_TICKET_KEYS_PARAM get() = memberAt(0L)
        val HttpCertConfigParam: HTTP_CERT_CONFIG_PARAM get() = memberAt(0L)
    }

    var ParamType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class HTTP_SERVICE_CONFIG_SSL_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_KEY get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_QUERY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_KEY_EX get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var ParamType: Int
        get() = memberAt<IntVar>(140L).value
        set(value) {
            memberAt<IntVar>(140L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_KEY get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_SSL_PARAM get() = memberAt(8L)
}

class HTTP_SERVICE_CONFIG_SSL_SET_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_KEY_EX get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_SSL_PARAM_EX get() = memberAt(128L)
}

class HTTP_SERVICE_CONFIG_SSL_SNI_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val IpPort: windows.win32.networking.winsock.SOCKADDR_STORAGE get() = memberAt(0L)
    var Host: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_SNI_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_SNI_KEY get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_SNI_QUERY_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_SNI_KEY get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var ParamType: Int
        get() = memberAt<IntVar>(148L).value
        set(value) {
            memberAt<IntVar>(148L).value = value
        }
}

class HTTP_SERVICE_CONFIG_SSL_SNI_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_SNI_KEY get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_SSL_PARAM get() = memberAt(136L)
}

class HTTP_SERVICE_CONFIG_SSL_SNI_SET_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_SSL_SNI_KEY get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_SSL_PARAM_EX get() = memberAt(136L)
}

typealias HTTP_SERVICE_CONFIG_TIMEOUT_KEY = Int

const val IdleConnectionTimeout: Int = 0

const val HeaderWaitTimeout: Int = 1

class HTTP_SERVICE_CONFIG_TIMEOUT_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var KeyDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ParamDesc: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class HTTP_SERVICE_CONFIG_URLACL_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pUrlPrefix: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class HTTP_SERVICE_CONFIG_URLACL_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pStringSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class HTTP_SERVICE_CONFIG_URLACL_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var QueryDesc: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val KeyDesc: HTTP_SERVICE_CONFIG_URLACL_KEY get() = memberAt(8L)
    var dwToken: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class HTTP_SERVICE_CONFIG_URLACL_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val KeyDesc: HTTP_SERVICE_CONFIG_URLACL_KEY get() = memberAt(0L)
    val ParamDesc: HTTP_SERVICE_CONFIG_URLACL_PARAM get() = memberAt(8L)
}

class HTTP_SSL_CLIENT_CERT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CertFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CertEncodedSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pCertEncoded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Token: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CertDeniedByMapper: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
}

class HTTP_SSL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ServerCertKeySize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ConnectionKeySize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ServerCertIssuerSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServerCertSubjectSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pServerCertIssuer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pServerCertSubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pClientCertInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SslClientCertNegotiated: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class HTTP_SSL_PROTOCOL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Protocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CipherType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CipherStrength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HashType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HashStrength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var KeyExchangeType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var KeyExchangeStrength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias HTTP_SSL_SERVICE_CONFIG_EX_PARAM_TYPE = Int

const val ExParamTypeHttp2Window: Int = 0

const val ExParamTypeHttp2SettingsLimits: Int = 1

const val ExParamTypeHttpPerformance: Int = 2

const val ExParamTypeTlsRestrictions: Int = 3

const val ExParamTypeErrorHeaders: Int = 4

const val ExParamTypeTlsSessionTicketKeys: Int = 5

const val ExParamTypeCertConfig: Int = 6

const val ExParamTypeMax: Int = 7

class HTTP_STATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var State: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class HTTP_TIMEOUT_LIMIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Flags: HTTP_PROPERTY_FLAGS get() = memberAt(0L)
    var EntityBody: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var DrainEntityBody: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var RequestQueue: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var IdleConnection: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var HeaderWait: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var MinSendRate: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class HTTP_TLS_RESTRICTIONS_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RestrictionCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TlsRestrictions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_TLS_SESSION_TICKET_KEYS_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SessionTicketKeyCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SessionTicketKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_TRANSPORT_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pRemoteAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pLocalAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HTTP_UNKNOWN_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var NameLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RawValueLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pRawValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias HTTP_VERB = Int

const val HttpVerbUnparsed: Int = 0

const val HttpVerbUnknown: Int = 1

const val HttpVerbInvalid: Int = 2

const val HttpVerbOPTIONS: Int = 3

const val HttpVerbGET: Int = 4

const val HttpVerbHEAD: Int = 5

const val HttpVerbPOST: Int = 6

const val HttpVerbPUT: Int = 7

const val HttpVerbDELETE: Int = 8

const val HttpVerbTRACE: Int = 9

const val HttpVerbCONNECT: Int = 10

const val HttpVerbTRACK: Int = 11

const val HttpVerbMOVE: Int = 12

const val HttpVerbCOPY: Int = 13

const val HttpVerbPROPFIND: Int = 14

const val HttpVerbPROPPATCH: Int = 15

const val HttpVerbMKCOL: Int = 16

const val HttpVerbLOCK: Int = 17

const val HttpVerbUNLOCK: Int = 18

const val HttpVerbSEARCH: Int = 19

const val HttpVerbMaximum: Int = 20

class HTTP_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class HTTP_WINHTTP_FAST_FORWARDING_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class HTTP_WSK_API_TIMINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ConnectCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ConnectSum: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var DisconnectCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var DisconnectSum: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SendCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var SendSum: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ReceiveCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ReceiveSum: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ReleaseCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ReleaseSum: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ControlSocketCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ControlSocketSum: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

