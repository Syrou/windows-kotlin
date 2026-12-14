@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.realtimecommunications

import kotlinx.cinterop.*
import windows.runtime.*

const val RTCCS_FORCE_PROFILE: UInt = 0x1u

const val RTCCS_FAIL_ON_REDIRECT: UInt = 0x2u

const val RTCMT_AUDIO_SEND: UInt = 0x1u

const val RTCMT_AUDIO_RECEIVE: UInt = 0x2u

const val RTCMT_VIDEO_SEND: UInt = 0x4u

const val RTCMT_VIDEO_RECEIVE: UInt = 0x8u

const val RTCMT_T120_SENDRECV: UInt = 0x10u

const val RTCSI_PC_TO_PC: UInt = 0x1u

const val RTCSI_PC_TO_PHONE: UInt = 0x2u

const val RTCSI_PHONE_TO_PHONE: UInt = 0x4u

const val RTCSI_IM: UInt = 0x8u

const val RTCSI_MULTIPARTY_IM: UInt = 0x10u

const val RTCSI_APPLICATION: UInt = 0x20u

const val RTCTR_UDP: UInt = 0x1u

const val RTCTR_TCP: UInt = 0x2u

const val RTCTR_TLS: UInt = 0x4u

const val RTCAU_BASIC: UInt = 0x1u

const val RTCAU_DIGEST: UInt = 0x2u

const val RTCAU_NTLM: UInt = 0x4u

const val RTCAU_KERBEROS: UInt = 0x8u

const val RTCAU_USE_LOGON_CRED: UInt = 0x10000u

const val RTCRF_REGISTER_INVITE_SESSIONS: UInt = 0x1u

const val RTCRF_REGISTER_MESSAGE_SESSIONS: UInt = 0x2u

const val RTCRF_REGISTER_PRESENCE: UInt = 0x4u

const val RTCRF_REGISTER_NOTIFY: UInt = 0x8u

const val RTCRF_REGISTER_ALL: UInt = 0xfu

const val RTCRMF_BUDDY_ROAMING: UInt = 0x1u

const val RTCRMF_WATCHER_ROAMING: UInt = 0x2u

const val RTCRMF_PRESENCE_ROAMING: UInt = 0x4u

const val RTCRMF_PROFILE_ROAMING: UInt = 0x8u

const val RTCRMF_ALL_ROAMING: UInt = 0xfu

const val RTCEF_CLIENT: UInt = 0x1u

const val RTCEF_REGISTRATION_STATE_CHANGE: UInt = 0x2u

const val RTCEF_SESSION_STATE_CHANGE: UInt = 0x4u

const val RTCEF_SESSION_OPERATION_COMPLETE: UInt = 0x8u

const val RTCEF_PARTICIPANT_STATE_CHANGE: UInt = 0x10u

const val RTCEF_MEDIA: UInt = 0x20u

const val RTCEF_INTENSITY: UInt = 0x40u

const val RTCEF_MESSAGING: UInt = 0x80u

const val RTCEF_BUDDY: UInt = 0x100u

const val RTCEF_WATCHER: UInt = 0x200u

const val RTCEF_PROFILE: UInt = 0x400u

const val RTCEF_USERSEARCH: UInt = 0x800u

const val RTCEF_INFO: UInt = 0x1000u

const val RTCEF_GROUP: UInt = 0x2000u

const val RTCEF_MEDIA_REQUEST: UInt = 0x4000u

const val RTCEF_ROAMING: UInt = 0x10000u

const val RTCEF_PRESENCE_PROPERTY: UInt = 0x20000u

const val RTCEF_BUDDY2: UInt = 0x40000u

const val RTCEF_WATCHER2: UInt = 0x80000u

const val RTCEF_SESSION_REFER_STATUS: UInt = 0x100000u

const val RTCEF_SESSION_REFERRED: UInt = 0x200000u

const val RTCEF_REINVITE: UInt = 0x400000u

const val RTCEF_PRESENCE_DATA: UInt = 0x800000u

const val RTCEF_PRESENCE_STATUS: UInt = 0x1000000u

const val RTCEF_ALL: UInt = 0x1ffffffu

const val RTCIF_DISABLE_MEDIA: UInt = 0x1u

const val RTCIF_DISABLE_UPNP: UInt = 0x2u

const val RTCIF_ENABLE_SERVER_CLASS: UInt = 0x4u

const val RTCIF_DISABLE_STRICT_DNS: UInt = 0x8u

const val FACILITY_RTC_INTERFACE: UInt = 0xeeu

const val FACILITY_SIP_STATUS_CODE: UInt = 0xefu

const val FACILITY_PINT_STATUS_CODE: UInt = 0xf0u

const val STATUS_SEVERITY_RTC_ERROR: UInt = 0x2u

const val RTC_E_SIP_CODECS_DO_NOT_MATCH: Int = -2131886080

const val RTC_E_SIP_STREAM_PRESENT: Int = -2131886079

const val RTC_E_SIP_STREAM_NOT_PRESENT: Int = -2131886078

const val RTC_E_SIP_NO_STREAM: Int = -2131886077

const val RTC_E_SIP_PARSE_FAILED: Int = -2131886076

const val RTC_E_SIP_HEADER_NOT_PRESENT: Int = -2131886075

const val RTC_E_SDP_NOT_PRESENT: Int = -2131886074

const val RTC_E_SDP_PARSE_FAILED: Int = -2131886073

const val RTC_E_SDP_UPDATE_FAILED: Int = -2131886072

const val RTC_E_SDP_MULTICAST: Int = -2131886071

const val RTC_E_SDP_CONNECTION_ADDR: Int = -2131886070

const val RTC_E_SDP_NO_MEDIA: Int = -2131886069

const val RTC_E_SIP_TIMEOUT: Int = -2131886068

const val RTC_E_SDP_FAILED_TO_BUILD: Int = -2131886067

const val RTC_E_SIP_INVITE_TRANSACTION_PENDING: Int = -2131886066

const val RTC_E_SIP_AUTH_HEADER_SENT: Int = -2131886065

const val RTC_E_SIP_AUTH_TYPE_NOT_SUPPORTED: Int = -2131886064

const val RTC_E_SIP_AUTH_FAILED: Int = -2131886063

const val RTC_E_INVALID_SIP_URL: Int = -2131886062

const val RTC_E_DESTINATION_ADDRESS_LOCAL: Int = -2131886061

const val RTC_E_INVALID_ADDRESS_LOCAL: Int = -2131886060

const val RTC_E_DESTINATION_ADDRESS_MULTICAST: Int = -2131886059

const val RTC_E_INVALID_PROXY_ADDRESS: Int = -2131886058

const val RTC_E_SIP_TRANSPORT_NOT_SUPPORTED: Int = -2131886057

const val RTC_E_SIP_NEED_MORE_DATA: Int = -2131886056

const val RTC_E_SIP_CALL_DISCONNECTED: Int = -2131886055

const val RTC_E_SIP_REQUEST_DESTINATION_ADDR_NOT_PRESENT: Int = -2131886054

const val RTC_E_SIP_UDP_SIZE_EXCEEDED: Int = -2131886053

const val RTC_E_SIP_SSL_TUNNEL_FAILED: Int = -2131886052

const val RTC_E_SIP_SSL_NEGOTIATION_TIMEOUT: Int = -2131886051

const val RTC_E_SIP_STACK_SHUTDOWN: Int = -2131886050

const val RTC_E_MEDIA_CONTROLLER_STATE: Int = -2131886049

const val RTC_E_MEDIA_NEED_TERMINAL: Int = -2131886048

const val RTC_E_MEDIA_AUDIO_DEVICE_NOT_AVAILABLE: Int = -2131886047

const val RTC_E_MEDIA_VIDEO_DEVICE_NOT_AVAILABLE: Int = -2131886046

const val RTC_E_START_STREAM: Int = -2131886045

const val RTC_E_MEDIA_AEC: Int = -2131886044

const val RTC_E_CLIENT_NOT_INITIALIZED: Int = -2131886043

const val RTC_E_CLIENT_ALREADY_INITIALIZED: Int = -2131886042

const val RTC_E_CLIENT_ALREADY_SHUT_DOWN: Int = -2131886041

const val RTC_E_PRESENCE_NOT_ENABLED: Int = -2131886040

const val RTC_E_INVALID_SESSION_TYPE: Int = -2131886039

const val RTC_E_INVALID_SESSION_STATE: Int = -2131886038

const val RTC_E_NO_PROFILE: Int = -2131886037

const val RTC_E_LOCAL_PHONE_NEEDED: Int = -2131886036

const val RTC_E_NO_DEVICE: Int = -2131886035

const val RTC_E_INVALID_PROFILE: Int = -2131886034

const val RTC_E_PROFILE_NO_PROVISION: Int = -2131886033

const val RTC_E_PROFILE_NO_KEY: Int = -2131886032

const val RTC_E_PROFILE_NO_NAME: Int = -2131886031

const val RTC_E_PROFILE_NO_USER: Int = -2131886030

const val RTC_E_PROFILE_NO_USER_URI: Int = -2131886029

const val RTC_E_PROFILE_NO_SERVER: Int = -2131886028

const val RTC_E_PROFILE_NO_SERVER_ADDRESS: Int = -2131886027

const val RTC_E_PROFILE_NO_SERVER_PROTOCOL: Int = -2131886026

const val RTC_E_PROFILE_INVALID_SERVER_PROTOCOL: Int = -2131886025

const val RTC_E_PROFILE_INVALID_SERVER_AUTHMETHOD: Int = -2131886024

const val RTC_E_PROFILE_INVALID_SERVER_ROLE: Int = -2131886023

const val RTC_E_PROFILE_MULTIPLE_REGISTRARS: Int = -2131886022

const val RTC_E_PROFILE_INVALID_SESSION: Int = -2131886021

const val RTC_E_PROFILE_INVALID_SESSION_PARTY: Int = -2131886020

const val RTC_E_PROFILE_INVALID_SESSION_TYPE: Int = -2131886019

const val RTC_E_OPERATION_WITH_TOO_MANY_PARTICIPANTS: Int = -2131886018

const val RTC_E_BASIC_AUTH_SET_TLS: Int = -2131886017

const val RTC_E_SIP_HIGH_SECURITY_SET_TLS: Int = -2131886016

const val RTC_S_ROAMING_NOT_SUPPORTED: Int = 15597633

const val RTC_E_PROFILE_SERVER_UNAUTHORIZED: Int = -2131886014

const val RTC_E_DUPLICATE_REALM: Int = -2131886013

const val RTC_E_POLICY_NOT_ALLOW: Int = -2131886012

const val RTC_E_PORT_MAPPING_UNAVAILABLE: Int = -2131886011

const val RTC_E_PORT_MAPPING_FAILED: Int = -2131886010

const val RTC_E_SECURITY_LEVEL_NOT_COMPATIBLE: Int = -2131886009

const val RTC_E_SECURITY_LEVEL_NOT_DEFINED: Int = -2131886008

const val RTC_E_SECURITY_LEVEL_NOT_SUPPORTED_BY_PARTICIPANT: Int = -2131886007

const val RTC_E_DUPLICATE_BUDDY: Int = -2131886006

const val RTC_E_DUPLICATE_WATCHER: Int = -2131886005

const val RTC_E_MALFORMED_XML: Int = -2131886004

const val RTC_E_ROAMING_OPERATION_INTERRUPTED: Int = -2131886003

const val RTC_E_ROAMING_FAILED: Int = -2131886002

const val RTC_E_INVALID_BUDDY_LIST: Int = -2131886001

const val RTC_E_INVALID_ACL_LIST: Int = -2131886000

const val RTC_E_NO_GROUP: Int = -2131885999

const val RTC_E_DUPLICATE_GROUP: Int = -2131885998

const val RTC_E_TOO_MANY_GROUPS: Int = -2131885997

const val RTC_E_NO_BUDDY: Int = -2131885996

const val RTC_E_NO_WATCHER: Int = -2131885995

const val RTC_E_NO_REALM: Int = -2131885994

const val RTC_E_NO_TRANSPORT: Int = -2131885993

const val RTC_E_NOT_EXIST: Int = -2131885992

const val RTC_E_INVALID_PREFERENCE_LIST: Int = -2131885991

const val RTC_E_MAX_PENDING_OPERATIONS: Int = -2131885990

const val RTC_E_TOO_MANY_RETRIES: Int = -2131885989

const val RTC_E_INVALID_PORTRANGE: Int = -2131885988

const val RTC_E_SIP_CALL_CONNECTION_NOT_ESTABLISHED: Int = -2131885987

const val RTC_E_SIP_ADDITIONAL_PARTY_IN_TWO_PARTY_SESSION: Int = -2131885986

const val RTC_E_SIP_PARTY_ALREADY_IN_SESSION: Int = -2131885985

const val RTC_E_SIP_OTHER_PARTY_JOIN_IN_PROGRESS: Int = -2131885984

const val RTC_E_INVALID_OBJECT_STATE: Int = -2131885983

const val RTC_E_PRESENCE_ENABLED: Int = -2131885982

const val RTC_E_ROAMING_ENABLED: Int = -2131885981

const val RTC_E_SIP_TLS_INCOMPATIBLE_ENCRYPTION: Int = -2131885980

const val RTC_E_SIP_INVALID_CERTIFICATE: Int = -2131885979

const val RTC_E_SIP_DNS_FAIL: Int = -2131885978

const val RTC_E_SIP_TCP_FAIL: Int = -2131885977

const val RTC_E_TOO_SMALL_EXPIRES_VALUE: Int = -2131885976

const val RTC_E_SIP_TLS_FAIL: Int = -2131885975

const val RTC_E_NOT_PRESENCE_PROFILE: Int = -2131885974

const val RTC_E_SIP_INVITEE_PARTY_TIMEOUT: Int = -2131885973

const val RTC_E_SIP_AUTH_TIME_SKEW: Int = -2131885972

const val RTC_E_INVALID_REGISTRATION_STATE: Int = -2131885971

const val RTC_E_MEDIA_DISABLED: Int = -2131885970

const val RTC_E_MEDIA_ENABLED: Int = -2131885969

const val RTC_E_REFER_NOT_ACCEPTED: Int = -2131885968

const val RTC_E_REFER_NOT_ALLOWED: Int = -2131885967

const val RTC_E_REFER_NOT_EXIST: Int = -2131885966

const val RTC_E_SIP_HOLD_OPERATION_PENDING: Int = -2131885965

const val RTC_E_SIP_UNHOLD_OPERATION_PENDING: Int = -2131885964

const val RTC_E_MEDIA_SESSION_NOT_EXIST: Int = -2131885963

const val RTC_E_MEDIA_SESSION_IN_HOLD: Int = -2131885962

const val RTC_E_ANOTHER_MEDIA_SESSION_ACTIVE: Int = -2131885961

const val RTC_E_MAX_REDIRECTS: Int = -2131885960

const val RTC_E_REDIRECT_PROCESSING_FAILED: Int = -2131885959

const val RTC_E_LISTENING_SOCKET_NOT_EXIST: Int = -2131885958

const val RTC_E_INVALID_LISTEN_SOCKET: Int = -2131885957

const val RTC_E_PORT_MANAGER_ALREADY_SET: Int = -2131885956

const val RTC_E_SECURITY_LEVEL_ALREADY_SET: Int = -2131885955

const val RTC_E_UDP_NOT_SUPPORTED: Int = -2131885954

const val RTC_E_SIP_REFER_OPERATION_PENDING: Int = -2131885953

const val RTC_E_PLATFORM_NOT_SUPPORTED: Int = -2131885952

const val RTC_E_SIP_PEER_PARTICIPANT_IN_MULTIPARTY_SESSION: Int = -2131885951

const val RTC_E_NOT_ALLOWED: Int = -2131885950

const val RTC_E_REGISTRATION_DEACTIVATED: Int = -2131885949

const val RTC_E_REGISTRATION_REJECTED: Int = -2131885948

const val RTC_E_REGISTRATION_UNREGISTERED: Int = -2131885947

const val RTC_E_STATUS_INFO_TRYING: Int = 15663204

const val RTC_E_STATUS_INFO_RINGING: Int = 15663284

const val RTC_E_STATUS_INFO_CALL_FORWARDING: Int = 15663285

const val RTC_E_STATUS_INFO_QUEUED: Int = 15663286

const val RTC_E_STATUS_SESSION_PROGRESS: Int = 15663287

const val RTC_E_STATUS_SUCCESS: Int = 15663304

const val RTC_E_STATUS_REDIRECT_MULTIPLE_CHOICES: Int = -2131820244

const val RTC_E_STATUS_REDIRECT_MOVED_PERMANENTLY: Int = -2131820243

const val RTC_E_STATUS_REDIRECT_MOVED_TEMPORARILY: Int = -2131820242

const val RTC_E_STATUS_REDIRECT_SEE_OTHER: Int = -2131820241

const val RTC_E_STATUS_REDIRECT_USE_PROXY: Int = -2131820239

const val RTC_E_STATUS_REDIRECT_ALTERNATIVE_SERVICE: Int = -2131820164

const val RTC_E_STATUS_CLIENT_BAD_REQUEST: Int = -2131820144

const val RTC_E_STATUS_CLIENT_UNAUTHORIZED: Int = -2131820143

const val RTC_E_STATUS_CLIENT_PAYMENT_REQUIRED: Int = -2131820142

const val RTC_E_STATUS_CLIENT_FORBIDDEN: Int = -2131820141

const val RTC_E_STATUS_CLIENT_NOT_FOUND: Int = -2131820140

const val RTC_E_STATUS_CLIENT_METHOD_NOT_ALLOWED: Int = -2131820139

const val RTC_E_STATUS_CLIENT_NOT_ACCEPTABLE: Int = -2131820138

const val RTC_E_STATUS_CLIENT_PROXY_AUTHENTICATION_REQUIRED: Int = -2131820137

const val RTC_E_STATUS_CLIENT_REQUEST_TIMEOUT: Int = -2131820136

const val RTC_E_STATUS_CLIENT_CONFLICT: Int = -2131820135

const val RTC_E_STATUS_CLIENT_GONE: Int = -2131820134

const val RTC_E_STATUS_CLIENT_LENGTH_REQUIRED: Int = -2131820133

const val RTC_E_STATUS_CLIENT_REQUEST_ENTITY_TOO_LARGE: Int = -2131820131

const val RTC_E_STATUS_CLIENT_REQUEST_URI_TOO_LARGE: Int = -2131820130

const val RTC_E_STATUS_CLIENT_UNSUPPORTED_MEDIA_TYPE: Int = -2131820129

const val RTC_E_STATUS_CLIENT_BAD_EXTENSION: Int = -2131820124

const val RTC_E_STATUS_CLIENT_TEMPORARILY_NOT_AVAILABLE: Int = -2131820064

const val RTC_E_STATUS_CLIENT_TRANSACTION_DOES_NOT_EXIST: Int = -2131820063

const val RTC_E_STATUS_CLIENT_LOOP_DETECTED: Int = -2131820062

const val RTC_E_STATUS_CLIENT_TOO_MANY_HOPS: Int = -2131820061

const val RTC_E_STATUS_CLIENT_ADDRESS_INCOMPLETE: Int = -2131820060

const val RTC_E_STATUS_CLIENT_AMBIGUOUS: Int = -2131820059

const val RTC_E_STATUS_CLIENT_BUSY_HERE: Int = -2131820058

const val RTC_E_STATUS_REQUEST_TERMINATED: Int = -2131820057

const val RTC_E_STATUS_NOT_ACCEPTABLE_HERE: Int = -2131820056

const val RTC_E_STATUS_SERVER_INTERNAL_ERROR: Int = -2131820044

const val RTC_E_STATUS_SERVER_NOT_IMPLEMENTED: Int = -2131820043

const val RTC_E_STATUS_SERVER_BAD_GATEWAY: Int = -2131820042

const val RTC_E_STATUS_SERVER_SERVICE_UNAVAILABLE: Int = -2131820041

const val RTC_E_STATUS_SERVER_SERVER_TIMEOUT: Int = -2131820040

const val RTC_E_STATUS_SERVER_VERSION_NOT_SUPPORTED: Int = -2131820039

const val RTC_E_STATUS_GLOBAL_BUSY_EVERYWHERE: Int = -2131819944

const val RTC_E_STATUS_GLOBAL_DECLINE: Int = -2131819941

const val RTC_E_STATUS_GLOBAL_DOES_NOT_EXIST_ANYWHERE: Int = -2131819940

const val RTC_E_STATUS_GLOBAL_NOT_ACCEPTABLE: Int = -2131819938

const val RTC_E_PINT_STATUS_REJECTED_BUSY: Int = -2131755003

const val RTC_E_PINT_STATUS_REJECTED_NO_ANSWER: Int = -2131755002

const val RTC_E_PINT_STATUS_REJECTED_ALL_BUSY: Int = -2131755001

const val RTC_E_PINT_STATUS_REJECTED_PL_FAILED: Int = -2131755000

const val RTC_E_PINT_STATUS_REJECTED_SW_FAILED: Int = -2131754999

const val RTC_E_PINT_STATUS_REJECTED_CANCELLED: Int = -2131754998

const val RTC_E_PINT_STATUS_REJECTED_BADNUMBER: Int = -2131754997

private fun abiINetworkTransportSettings_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiINetworkTransportSettings_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

open class INetworkTransportSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ApplySetting(SettingId: CPointer<*>?, LengthIn: UInt, ValueIn: CPointer<*>?, LengthOut: CPointer<*>?, ValueOut: CPointer<*>?): Int = checkHresult(abiINetworkTransportSettings_3(ptr, SettingId, LengthIn, ValueIn, LengthOut, ValueOut))
    fun ApplySetting(SettingId: CValuesRef<*>?, LengthIn: UInt, ValueIn: CValuesRef<*>?, LengthOut: CValuesRef<*>?, ValueOut: CValuesRef<*>?): Int = memScoped { ApplySetting(SettingId?.getPointer(this), LengthIn, ValueIn?.getPointer(this), LengthOut?.getPointer(this), ValueOut?.getPointer(this)) }
    fun QuerySetting(SettingId: CPointer<*>?, LengthIn: UInt, ValueIn: CPointer<*>?, LengthOut: CPointer<*>?, ValueOut: CPointer<*>?): Int = checkHresult(abiINetworkTransportSettings_4(ptr, SettingId, LengthIn, ValueIn, LengthOut, ValueOut))
    fun QuerySetting(SettingId: CValuesRef<*>?, LengthIn: UInt, ValueIn: CValuesRef<*>?, LengthOut: CValuesRef<*>?, ValueOut: CValuesRef<*>?): Int = memScoped { QuerySetting(SettingId?.getPointer(this), LengthIn, ValueIn?.getPointer(this), LengthOut?.getPointer(this), ValueOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7abb2cu, 0xf2c1u, 0x4a61u, 0xbd35deb7a08ab0f1uL)
    }
}

interface INetworkTransportSettingsImpl {
    fun ApplySetting(SettingId: COpaquePointer?, LengthIn: UInt, ValueIn: COpaquePointer?, LengthOut: COpaquePointer?, ValueOut: COpaquePointer?): Int
    fun QuerySetting(SettingId: COpaquePointer?, LengthIn: UInt, ValueIn: COpaquePointer?, LengthOut: COpaquePointer?, ValueOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7abb2cu, 0xf2c1u, 0x4a61u, 0xbd35deb7a08ab0f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e7abb2cu, 0xf2c1u, 0x4a61u, 0xbd35deb7a08ab0f1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as INetworkTransportSettingsImpl).ApplySetting(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as INetworkTransportSettingsImpl).QuerySetting(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiINotificationTransportSync_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiINotificationTransportSync_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class INotificationTransportSync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CompleteDelivery(): Int = checkHresult(abiINotificationTransportSync_3(ptr))
    fun Flush(): Int = checkHresult(abiINotificationTransportSync_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eb1402u, 0xab8u, 0x49c0u, 0x9e14a1ae4ba93058uL)
    }
}

interface INotificationTransportSyncImpl {
    fun CompleteDelivery(): Int
    fun Flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79eb1402u, 0xab8u, 0x49c0u, 0x9e14a1ae4ba93058uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79eb1402u, 0xab8u, 0x49c0u, 0x9e14a1ae4ba93058uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INotificationTransportSyncImpl).CompleteDelivery() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as INotificationTransportSyncImpl).Flush() } },
            ))
        }
    }
}

private fun abiIRTCBuddy_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddy_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCBuddy(ptr: COpaquePointer) : IRTCPresenceContact(ptr) {
    fun get_Status(penStatus: CPointer<*>?): Int = checkHresult(abiIRTCBuddy_11(ptr, penStatus))
    fun get_Status(penStatus: CValuesRef<*>?): Int = memScoped { get_Status(penStatus?.getPointer(this)) }
    fun get_Notes(pbstrNotes: CPointer<*>?): Int = checkHresult(abiIRTCBuddy_12(ptr, pbstrNotes))
    fun get_Notes(pbstrNotes: CValuesRef<*>?): Int = memScoped { get_Notes(pbstrNotes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcb136c8u, 0x7b90u, 0x4e0cu, 0xbefe56edf0ba6f1cuL)
    }
}

interface IRTCBuddyImpl : IRTCPresenceContactImpl {
    fun get_Status(penStatus: COpaquePointer?): Int
    fun get_Notes(pbstrNotes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcb136c8u, 0x7b90u, 0x4e0cu, 0xbefe56edf0ba6f1cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfcb136c8u, 0x7b90u, 0x4e0cu, 0xbefe56edf0ba6f1cuL), guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).get_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).put_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).get_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCBuddyImpl).put_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyImpl).get_Notes(a0) } },
            ))
        }
    }
}

private fun abiIRTCBuddy2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddy2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCBuddy2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddy2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddy2_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCBuddy2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddy2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddy2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCBuddy2(ptr: COpaquePointer) : IRTCBuddy(ptr) {
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_13(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiIRTCBuddy2_14(ptr))
    fun EnumerateGroups(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_15(ptr, ppEnum))
    fun EnumerateGroups(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateGroups(ppEnum?.getPointer(this)) }
    fun get_Groups(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_16(ptr, ppCollection))
    fun get_Groups(ppCollection: CValuesRef<*>?): Int = memScoped { get_Groups(ppCollection?.getPointer(this)) }
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_17(ptr, enProperty, pbstrProperty))
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: CValuesRef<*>?): Int = memScoped { get_PresenceProperty(enProperty, pbstrProperty?.getPointer(this)) }
    fun EnumeratePresenceDevices(ppEnumDevices: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_18(ptr, ppEnumDevices))
    fun EnumeratePresenceDevices(ppEnumDevices: CValuesRef<*>?): Int = memScoped { EnumeratePresenceDevices(ppEnumDevices?.getPointer(this)) }
    fun get_PresenceDevices(ppDevicesCollection: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_19(ptr, ppDevicesCollection))
    fun get_PresenceDevices(ppDevicesCollection: CValuesRef<*>?): Int = memScoped { get_PresenceDevices(ppDevicesCollection?.getPointer(this)) }
    fun get_SubscriptionType(penSubscriptionType: CPointer<*>?): Int = checkHresult(abiIRTCBuddy2_20(ptr, penSubscriptionType))
    fun get_SubscriptionType(penSubscriptionType: CValuesRef<*>?): Int = memScoped { get_SubscriptionType(penSubscriptionType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x102f9588u, 0x23e7u, 0x40e3u, 0x954dcd7a1d5c0361uL)
    }
}

interface IRTCBuddy2Impl : IRTCBuddyImpl {
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun Refresh(): Int
    fun EnumerateGroups(ppEnum: COpaquePointer?): Int
    fun get_Groups(ppCollection: COpaquePointer?): Int
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: COpaquePointer?): Int
    fun EnumeratePresenceDevices(ppEnumDevices: COpaquePointer?): Int
    fun get_PresenceDevices(ppDevicesCollection: COpaquePointer?): Int
    fun get_SubscriptionType(penSubscriptionType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x102f9588u, 0x23e7u, 0x40e3u, 0x954dcd7a1d5c0361uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x102f9588u, 0x23e7u, 0x40e3u, 0x954dcd7a1d5c0361uL), guidOf(0xfcb136c8u, 0x7b90u, 0x4e0cu, 0xbefe56edf0ba6f1cuL), guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).put_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCBuddy2Impl).put_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Notes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).Refresh() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).EnumerateGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_Groups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_PresenceProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).EnumeratePresenceDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_PresenceDevices(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddy2Impl).get_SubscriptionType(a0) } },
            ))
        }
    }
}

private fun abiIRTCBuddyEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCBuddyEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Buddy(ppBuddy: CPointer<*>?): Int = checkHresult(abiIRTCBuddyEvent_7(ptr, ppBuddy))
    fun get_Buddy(ppBuddy: CValuesRef<*>?): Int = memScoped { get_Buddy(ppBuddy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf36d755du, 0x17e6u, 0x404eu, 0x954f0fc07574c78duL)
    }
}

interface IRTCBuddyEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Buddy(ppBuddy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf36d755du, 0x17e6u, 0x404eu, 0x954f0fc07574c78duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf36d755du, 0x17e6u, 0x404eu, 0x954f0fc07574c78duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEventImpl).get_Buddy(a0) } },
            ))
        }
    }
}

private fun abiIRTCBuddyEvent2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyEvent2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyEvent2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCBuddyEvent2(ptr: COpaquePointer) : IRTCBuddyEvent(ptr) {
    fun get_EventType(pEventType: CPointer<*>?): Int = checkHresult(abiIRTCBuddyEvent2_8(ptr, pEventType))
    fun get_EventType(pEventType: CValuesRef<*>?): Int = memScoped { get_EventType(pEventType?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCBuddyEvent2_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCBuddyEvent2_10(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x484a7f1eu, 0x73f0u, 0x4990u, 0xbfc260bc3978a720uL)
    }
}

interface IRTCBuddyEvent2Impl : IRTCBuddyEventImpl {
    fun get_EventType(pEventType: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x484a7f1eu, 0x73f0u, 0x4990u, 0xbfc260bc3978a720uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x484a7f1eu, 0x73f0u, 0x4990u, 0xbfc260bc3978a720uL), guidOf(0xf36d755du, 0x17e6u, 0x404eu, 0x954f0fc07574c78duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).get_Buddy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyEvent2Impl).get_StatusText(a0) } },
            ))
        }
    }
}

private fun abiIRTCBuddyGroup_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCBuddyGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Name(pbstrGroupName: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_3(ptr, pbstrGroupName))
    fun get_Name(pbstrGroupName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrGroupName?.getPointer(this)) }
    fun put_Name(bstrGroupName: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_4(ptr, bstrGroupName))
    fun put_Name(bstrGroupName: CValuesRef<*>?): Int = memScoped { put_Name(bstrGroupName?.getPointer(this)) }
    fun AddBuddy(pBuddy: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_5(ptr, pBuddy))
    fun AddBuddy(pBuddy: CValuesRef<*>?): Int = memScoped { AddBuddy(pBuddy?.getPointer(this)) }
    fun RemoveBuddy(pBuddy: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_6(ptr, pBuddy))
    fun RemoveBuddy(pBuddy: CValuesRef<*>?): Int = memScoped { RemoveBuddy(pBuddy?.getPointer(this)) }
    fun EnumerateBuddies(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_7(ptr, ppEnum))
    fun EnumerateBuddies(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateBuddies(ppEnum?.getPointer(this)) }
    fun get_Buddies(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_8(ptr, ppCollection))
    fun get_Buddies(ppCollection: CValuesRef<*>?): Int = memScoped { get_Buddies(ppCollection?.getPointer(this)) }
    fun get_Data(pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_9(ptr, pbstrData))
    fun get_Data(pbstrData: CValuesRef<*>?): Int = memScoped { get_Data(pbstrData?.getPointer(this)) }
    fun put_Data(bstrData: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_10(ptr, bstrData))
    fun put_Data(bstrData: CValuesRef<*>?): Int = memScoped { put_Data(bstrData?.getPointer(this)) }
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroup_11(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60361e68u, 0x9164u, 0x4389u, 0xa4c6d0b3925bda5euL)
    }
}

interface IRTCBuddyGroupImpl {
    fun get_Name(pbstrGroupName: COpaquePointer?): Int
    fun put_Name(bstrGroupName: COpaquePointer?): Int
    fun AddBuddy(pBuddy: COpaquePointer?): Int
    fun RemoveBuddy(pBuddy: COpaquePointer?): Int
    fun EnumerateBuddies(ppEnum: COpaquePointer?): Int
    fun get_Buddies(ppCollection: COpaquePointer?): Int
    fun get_Data(pbstrData: COpaquePointer?): Int
    fun put_Data(bstrData: COpaquePointer?): Int
    fun get_Profile(ppProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60361e68u, 0x9164u, 0x4389u, 0xa4c6d0b3925bda5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60361e68u, 0x9164u, 0x4389u, 0xa4c6d0b3925bda5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).AddBuddy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).RemoveBuddy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).EnumerateBuddies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).get_Buddies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupImpl).get_Profile(a0) } },
            ))
        }
    }
}

private fun abiIRTCBuddyGroupEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroupEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroupEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCBuddyGroupEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCBuddyGroupEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_EventType(pEventType: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroupEvent_7(ptr, pEventType))
    fun get_EventType(pEventType: CValuesRef<*>?): Int = memScoped { get_EventType(pEventType?.getPointer(this)) }
    fun get_Group(ppGroup: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroupEvent_8(ptr, ppGroup))
    fun get_Group(ppGroup: CValuesRef<*>?): Int = memScoped { get_Group(ppGroup?.getPointer(this)) }
    fun get_Buddy(ppBuddy: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroupEvent_9(ptr, ppBuddy))
    fun get_Buddy(ppBuddy: CValuesRef<*>?): Int = memScoped { get_Buddy(ppBuddy?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCBuddyGroupEvent_10(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a79e1d1u, 0xb736u, 0x4414u, 0x96f8bbc7f08863e4uL)
    }
}

interface IRTCBuddyGroupEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_EventType(pEventType: COpaquePointer?): Int
    fun get_Group(ppGroup: COpaquePointer?): Int
    fun get_Buddy(ppBuddy: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a79e1d1u, 0xb736u, 0x4414u, 0x96f8bbc7f08863e4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a79e1d1u, 0xb736u, 0x4414u, 0x96f8bbc7f08863e4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).get_Group(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).get_Buddy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCBuddyGroupEventImpl).get_StatusCode(a0) } },
            ))
        }
    }
}

private fun abiIRTCClient_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCClient_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCClient_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCClient_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_8(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIRTCClient_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4))

private fun abiIRTCClient_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_14(self: COpaquePointer?, a0: Short, a1: Short, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIRTCClient_15(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCClient_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_17(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIRTCClient_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_22(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCClient_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCClient_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCClient_36(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient_41(self: COpaquePointer?, a0: Int, a1: Short): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIRTCClient_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_43(self: COpaquePointer?, a0: Long): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCClient(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(): Int = checkHresult(abiIRTCClient_3(ptr))
    fun Shutdown(): Int = checkHresult(abiIRTCClient_4(ptr))
    fun PrepareForShutdown(): Int = checkHresult(abiIRTCClient_5(ptr))
    fun put_EventFilter(lFilter: Int): Int = checkHresult(abiIRTCClient_6(ptr, lFilter))
    fun get_EventFilter(plFilter: CPointer<*>?): Int = checkHresult(abiIRTCClient_7(ptr, plFilter))
    fun get_EventFilter(plFilter: CValuesRef<*>?): Int = memScoped { get_EventFilter(plFilter?.getPointer(this)) }
    fun SetPreferredMediaTypes(lMediaTypes: Int, fPersistent: Short): Int = checkHresult(abiIRTCClient_8(ptr, lMediaTypes, fPersistent))
    fun get_PreferredMediaTypes(plMediaTypes: CPointer<*>?): Int = checkHresult(abiIRTCClient_9(ptr, plMediaTypes))
    fun get_PreferredMediaTypes(plMediaTypes: CValuesRef<*>?): Int = memScoped { get_PreferredMediaTypes(plMediaTypes?.getPointer(this)) }
    fun get_MediaCapabilities(plMediaTypes: CPointer<*>?): Int = checkHresult(abiIRTCClient_10(ptr, plMediaTypes))
    fun get_MediaCapabilities(plMediaTypes: CValuesRef<*>?): Int = memScoped { get_MediaCapabilities(plMediaTypes?.getPointer(this)) }
    fun CreateSession(enType: Int, bstrLocalPhoneURI: CPointer<*>?, pProfile: CPointer<*>?, lFlags: Int, ppSession: CPointer<*>?): Int = checkHresult(abiIRTCClient_11(ptr, enType, bstrLocalPhoneURI, pProfile, lFlags, ppSession))
    fun CreateSession(enType: Int, bstrLocalPhoneURI: CValuesRef<*>?, pProfile: CValuesRef<*>?, lFlags: Int, ppSession: CValuesRef<*>?): Int = memScoped { CreateSession(enType, bstrLocalPhoneURI?.getPointer(this), pProfile?.getPointer(this), lFlags, ppSession?.getPointer(this)) }
    fun put_ListenForIncomingSessions(enListen: Int): Int = checkHresult(abiIRTCClient_12(ptr, enListen))
    fun get_ListenForIncomingSessions(penListen: CPointer<*>?): Int = checkHresult(abiIRTCClient_13(ptr, penListen))
    fun get_ListenForIncomingSessions(penListen: CValuesRef<*>?): Int = memScoped { get_ListenForIncomingSessions(penListen?.getPointer(this)) }
    fun get_NetworkAddresses(fTCP: Short, fExternal: Short, pvAddresses: CPointer<*>?): Int = checkHresult(abiIRTCClient_14(ptr, fTCP, fExternal, pvAddresses))
    fun get_NetworkAddresses(fTCP: Short, fExternal: Short, pvAddresses: CValuesRef<*>?): Int = memScoped { get_NetworkAddresses(fTCP, fExternal, pvAddresses?.getPointer(this)) }
    fun put_Volume(enDevice: Int, lVolume: Int): Int = checkHresult(abiIRTCClient_15(ptr, enDevice, lVolume))
    fun get_Volume(enDevice: Int, plVolume: CPointer<*>?): Int = checkHresult(abiIRTCClient_16(ptr, enDevice, plVolume))
    fun get_Volume(enDevice: Int, plVolume: CValuesRef<*>?): Int = memScoped { get_Volume(enDevice, plVolume?.getPointer(this)) }
    fun put_AudioMuted(enDevice: Int, fMuted: Short): Int = checkHresult(abiIRTCClient_17(ptr, enDevice, fMuted))
    fun get_AudioMuted(enDevice: Int, pfMuted: CPointer<*>?): Int = checkHresult(abiIRTCClient_18(ptr, enDevice, pfMuted))
    fun get_AudioMuted(enDevice: Int, pfMuted: CValuesRef<*>?): Int = memScoped { get_AudioMuted(enDevice, pfMuted?.getPointer(this)) }
    fun get_IVideoWindow(enDevice: Int, ppIVideoWindow: CPointer<*>?): Int = checkHresult(abiIRTCClient_19(ptr, enDevice, ppIVideoWindow))
    fun get_IVideoWindow(enDevice: Int, ppIVideoWindow: CValuesRef<*>?): Int = memScoped { get_IVideoWindow(enDevice, ppIVideoWindow?.getPointer(this)) }
    fun put_PreferredAudioDevice(enDevice: Int, bstrDeviceName: CPointer<*>?): Int = checkHresult(abiIRTCClient_20(ptr, enDevice, bstrDeviceName))
    fun put_PreferredAudioDevice(enDevice: Int, bstrDeviceName: CValuesRef<*>?): Int = memScoped { put_PreferredAudioDevice(enDevice, bstrDeviceName?.getPointer(this)) }
    fun get_PreferredAudioDevice(enDevice: Int, pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiIRTCClient_21(ptr, enDevice, pbstrDeviceName))
    fun get_PreferredAudioDevice(enDevice: Int, pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_PreferredAudioDevice(enDevice, pbstrDeviceName?.getPointer(this)) }
    fun put_PreferredVolume(enDevice: Int, lVolume: Int): Int = checkHresult(abiIRTCClient_22(ptr, enDevice, lVolume))
    fun get_PreferredVolume(enDevice: Int, plVolume: CPointer<*>?): Int = checkHresult(abiIRTCClient_23(ptr, enDevice, plVolume))
    fun get_PreferredVolume(enDevice: Int, plVolume: CValuesRef<*>?): Int = memScoped { get_PreferredVolume(enDevice, plVolume?.getPointer(this)) }
    fun put_PreferredAEC(bEnable: Short): Int = checkHresult(abiIRTCClient_24(ptr, bEnable))
    fun get_PreferredAEC(pbEnabled: CPointer<*>?): Int = checkHresult(abiIRTCClient_25(ptr, pbEnabled))
    fun get_PreferredAEC(pbEnabled: CValuesRef<*>?): Int = memScoped { get_PreferredAEC(pbEnabled?.getPointer(this)) }
    fun put_PreferredVideoDevice(bstrDeviceName: CPointer<*>?): Int = checkHresult(abiIRTCClient_26(ptr, bstrDeviceName))
    fun put_PreferredVideoDevice(bstrDeviceName: CValuesRef<*>?): Int = memScoped { put_PreferredVideoDevice(bstrDeviceName?.getPointer(this)) }
    fun get_PreferredVideoDevice(pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiIRTCClient_27(ptr, pbstrDeviceName))
    fun get_PreferredVideoDevice(pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_PreferredVideoDevice(pbstrDeviceName?.getPointer(this)) }
    fun get_ActiveMedia(plMediaType: CPointer<*>?): Int = checkHresult(abiIRTCClient_28(ptr, plMediaType))
    fun get_ActiveMedia(plMediaType: CValuesRef<*>?): Int = memScoped { get_ActiveMedia(plMediaType?.getPointer(this)) }
    fun put_MaxBitrate(lMaxBitrate: Int): Int = checkHresult(abiIRTCClient_29(ptr, lMaxBitrate))
    fun get_MaxBitrate(plMaxBitrate: CPointer<*>?): Int = checkHresult(abiIRTCClient_30(ptr, plMaxBitrate))
    fun get_MaxBitrate(plMaxBitrate: CValuesRef<*>?): Int = memScoped { get_MaxBitrate(plMaxBitrate?.getPointer(this)) }
    fun put_TemporalSpatialTradeOff(lValue: Int): Int = checkHresult(abiIRTCClient_31(ptr, lValue))
    fun get_TemporalSpatialTradeOff(plValue: CPointer<*>?): Int = checkHresult(abiIRTCClient_32(ptr, plValue))
    fun get_TemporalSpatialTradeOff(plValue: CValuesRef<*>?): Int = memScoped { get_TemporalSpatialTradeOff(plValue?.getPointer(this)) }
    fun get_NetworkQuality(plNetworkQuality: CPointer<*>?): Int = checkHresult(abiIRTCClient_33(ptr, plNetworkQuality))
    fun get_NetworkQuality(plNetworkQuality: CValuesRef<*>?): Int = memScoped { get_NetworkQuality(plNetworkQuality?.getPointer(this)) }
    fun StartT120Applet(enApplet: Int): Int = checkHresult(abiIRTCClient_34(ptr, enApplet))
    fun StopT120Applets(): Int = checkHresult(abiIRTCClient_35(ptr))
    fun get_IsT120AppletRunning(enApplet: Int, pfRunning: CPointer<*>?): Int = checkHresult(abiIRTCClient_36(ptr, enApplet, pfRunning))
    fun get_IsT120AppletRunning(enApplet: Int, pfRunning: CValuesRef<*>?): Int = memScoped { get_IsT120AppletRunning(enApplet, pfRunning?.getPointer(this)) }
    fun get_LocalUserURI(pbstrUserURI: CPointer<*>?): Int = checkHresult(abiIRTCClient_37(ptr, pbstrUserURI))
    fun get_LocalUserURI(pbstrUserURI: CValuesRef<*>?): Int = memScoped { get_LocalUserURI(pbstrUserURI?.getPointer(this)) }
    fun put_LocalUserURI(bstrUserURI: CPointer<*>?): Int = checkHresult(abiIRTCClient_38(ptr, bstrUserURI))
    fun put_LocalUserURI(bstrUserURI: CValuesRef<*>?): Int = memScoped { put_LocalUserURI(bstrUserURI?.getPointer(this)) }
    fun get_LocalUserName(pbstrUserName: CPointer<*>?): Int = checkHresult(abiIRTCClient_39(ptr, pbstrUserName))
    fun get_LocalUserName(pbstrUserName: CValuesRef<*>?): Int = memScoped { get_LocalUserName(pbstrUserName?.getPointer(this)) }
    fun put_LocalUserName(bstrUserName: CPointer<*>?): Int = checkHresult(abiIRTCClient_40(ptr, bstrUserName))
    fun put_LocalUserName(bstrUserName: CValuesRef<*>?): Int = memScoped { put_LocalUserName(bstrUserName?.getPointer(this)) }
    fun PlayRing(enType: Int, bPlay: Short): Int = checkHresult(abiIRTCClient_41(ptr, enType, bPlay))
    fun SendDTMF(enDTMF: Int): Int = checkHresult(abiIRTCClient_42(ptr, enDTMF))
    fun InvokeTuningWizard(hwndParent: Long): Int = checkHresult(abiIRTCClient_43(ptr, hwndParent))
    fun get_IsTuned(pfTuned: CPointer<*>?): Int = checkHresult(abiIRTCClient_44(ptr, pfTuned))
    fun get_IsTuned(pfTuned: CValuesRef<*>?): Int = memScoped { get_IsTuned(pfTuned?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7829e45u, 0x9a34u, 0x408eu, 0xa011bddf13487cd1uL)
    }
}

interface IRTCClientImpl {
    fun Initialize(): Int
    fun Shutdown(): Int
    fun PrepareForShutdown(): Int
    fun put_EventFilter(lFilter: Int): Int
    fun get_EventFilter(plFilter: COpaquePointer?): Int
    fun SetPreferredMediaTypes(lMediaTypes: Int, fPersistent: Short): Int
    fun get_PreferredMediaTypes(plMediaTypes: COpaquePointer?): Int
    fun get_MediaCapabilities(plMediaTypes: COpaquePointer?): Int
    fun CreateSession(enType: Int, bstrLocalPhoneURI: COpaquePointer?, pProfile: COpaquePointer?, lFlags: Int, ppSession: COpaquePointer?): Int
    fun put_ListenForIncomingSessions(enListen: Int): Int
    fun get_ListenForIncomingSessions(penListen: COpaquePointer?): Int
    fun get_NetworkAddresses(fTCP: Short, fExternal: Short, pvAddresses: COpaquePointer?): Int
    fun put_Volume(enDevice: Int, lVolume: Int): Int
    fun get_Volume(enDevice: Int, plVolume: COpaquePointer?): Int
    fun put_AudioMuted(enDevice: Int, fMuted: Short): Int
    fun get_AudioMuted(enDevice: Int, pfMuted: COpaquePointer?): Int
    fun get_IVideoWindow(enDevice: Int, ppIVideoWindow: COpaquePointer?): Int
    fun put_PreferredAudioDevice(enDevice: Int, bstrDeviceName: COpaquePointer?): Int
    fun get_PreferredAudioDevice(enDevice: Int, pbstrDeviceName: COpaquePointer?): Int
    fun put_PreferredVolume(enDevice: Int, lVolume: Int): Int
    fun get_PreferredVolume(enDevice: Int, plVolume: COpaquePointer?): Int
    fun put_PreferredAEC(bEnable: Short): Int
    fun get_PreferredAEC(pbEnabled: COpaquePointer?): Int
    fun put_PreferredVideoDevice(bstrDeviceName: COpaquePointer?): Int
    fun get_PreferredVideoDevice(pbstrDeviceName: COpaquePointer?): Int
    fun get_ActiveMedia(plMediaType: COpaquePointer?): Int
    fun put_MaxBitrate(lMaxBitrate: Int): Int
    fun get_MaxBitrate(plMaxBitrate: COpaquePointer?): Int
    fun put_TemporalSpatialTradeOff(lValue: Int): Int
    fun get_TemporalSpatialTradeOff(plValue: COpaquePointer?): Int
    fun get_NetworkQuality(plNetworkQuality: COpaquePointer?): Int
    fun StartT120Applet(enApplet: Int): Int
    fun StopT120Applets(): Int
    fun get_IsT120AppletRunning(enApplet: Int, pfRunning: COpaquePointer?): Int
    fun get_LocalUserURI(pbstrUserURI: COpaquePointer?): Int
    fun put_LocalUserURI(bstrUserURI: COpaquePointer?): Int
    fun get_LocalUserName(pbstrUserName: COpaquePointer?): Int
    fun put_LocalUserName(bstrUserName: COpaquePointer?): Int
    fun PlayRing(enType: Int, bPlay: Short): Int
    fun SendDTMF(enDTMF: Int): Int
    fun InvokeTuningWizard(hwndParent: Long): Int
    fun get_IsTuned(pfTuned: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7829e45u, 0x9a34u, 0x408eu, 0xa011bddf13487cd1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7829e45u, 0x9a34u, 0x408eu, 0xa011bddf13487cd1uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).Initialize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).Shutdown() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).PrepareForShutdown() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientImpl).put_EventFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_EventFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IRTCClientImpl).SetPreferredMediaTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_PreferredMediaTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_MediaCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).CreateSession(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientImpl).put_ListenForIncomingSessions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_ListenForIncomingSessions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_NetworkAddresses(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClientImpl).put_Volume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_Volume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IRTCClientImpl).put_AudioMuted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_AudioMuted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_IVideoWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).put_PreferredAudioDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_PreferredAudioDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClientImpl).put_PreferredVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_PreferredVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCClientImpl).put_PreferredAEC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_PreferredAEC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).put_PreferredVideoDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_PreferredVideoDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_ActiveMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientImpl).put_MaxBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_MaxBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientImpl).put_TemporalSpatialTradeOff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_TemporalSpatialTradeOff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_NetworkQuality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientImpl).StartT120Applet(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).StopT120Applets() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_IsT120AppletRunning(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_LocalUserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).put_LocalUserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_LocalUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).put_LocalUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IRTCClientImpl).PlayRing(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientImpl).SendDTMF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IRTCClientImpl).InvokeTuningWizard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientImpl).get_IsTuned(a0) } },
            ))
        }
    }
}

private fun abiIRTCClient2_45(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCClient2_46(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient2_47(self: COpaquePointer?, a0: Long, a1: Short, a2: Short): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

private fun abiIRTCClient2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient2_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient2_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient2_51(self: COpaquePointer?, a0: Int): Int = method(self, 51).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClient2_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIRTCClient2_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClient2_54(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCClient2_55(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClient2_56(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCClient2_57(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRTCClient2(ptr: COpaquePointer) : IRTCClient(ptr) {
    fun put_AnswerMode(enType: Int, enMode: Int): Int = checkHresult(abiIRTCClient2_45(ptr, enType, enMode))
    fun get_AnswerMode(enType: Int, penMode: CPointer<*>?): Int = checkHresult(abiIRTCClient2_46(ptr, enType, penMode))
    fun get_AnswerMode(enType: Int, penMode: CValuesRef<*>?): Int = memScoped { get_AnswerMode(enType, penMode?.getPointer(this)) }
    fun InvokeTuningWizardEx(hwndParent: Long, fAllowAudio: Short, fAllowVideo: Short): Int = checkHresult(abiIRTCClient2_47(ptr, hwndParent, fAllowAudio, fAllowVideo))
    fun get_Version(plVersion: CPointer<*>?): Int = checkHresult(abiIRTCClient2_48(ptr, plVersion))
    fun get_Version(plVersion: CValuesRef<*>?): Int = memScoped { get_Version(plVersion?.getPointer(this)) }
    fun put_ClientName(bstrClientName: CPointer<*>?): Int = checkHresult(abiIRTCClient2_49(ptr, bstrClientName))
    fun put_ClientName(bstrClientName: CValuesRef<*>?): Int = memScoped { put_ClientName(bstrClientName?.getPointer(this)) }
    fun put_ClientCurVer(bstrClientCurVer: CPointer<*>?): Int = checkHresult(abiIRTCClient2_50(ptr, bstrClientCurVer))
    fun put_ClientCurVer(bstrClientCurVer: CValuesRef<*>?): Int = memScoped { put_ClientCurVer(bstrClientCurVer?.getPointer(this)) }
    fun InitializeEx(lFlags: Int): Int = checkHresult(abiIRTCClient2_51(ptr, lFlags))
    fun CreateSessionWithDescription(bstrContentType: CPointer<*>?, bstrSessionDescription: CPointer<*>?, pProfile: CPointer<*>?, lFlags: Int, ppSession2: CPointer<*>?): Int = checkHresult(abiIRTCClient2_52(ptr, bstrContentType, bstrSessionDescription, pProfile, lFlags, ppSession2))
    fun CreateSessionWithDescription(bstrContentType: CValuesRef<*>?, bstrSessionDescription: CValuesRef<*>?, pProfile: CValuesRef<*>?, lFlags: Int, ppSession2: CValuesRef<*>?): Int = memScoped { CreateSessionWithDescription(bstrContentType?.getPointer(this), bstrSessionDescription?.getPointer(this), pProfile?.getPointer(this), lFlags, ppSession2?.getPointer(this)) }
    fun SetSessionDescriptionManager(pSessionDescriptionManager: CPointer<*>?): Int = checkHresult(abiIRTCClient2_53(ptr, pSessionDescriptionManager))
    fun SetSessionDescriptionManager(pSessionDescriptionManager: CValuesRef<*>?): Int = memScoped { SetSessionDescriptionManager(pSessionDescriptionManager?.getPointer(this)) }
    fun put_PreferredSecurityLevel(enSecurityType: Int, enSecurityLevel: Int): Int = checkHresult(abiIRTCClient2_54(ptr, enSecurityType, enSecurityLevel))
    fun get_PreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CPointer<*>?): Int = checkHresult(abiIRTCClient2_55(ptr, enSecurityType, penSecurityLevel))
    fun get_PreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CValuesRef<*>?): Int = memScoped { get_PreferredSecurityLevel(enSecurityType, penSecurityLevel?.getPointer(this)) }
    fun put_AllowedPorts(lTransport: Int, enListenMode: Int): Int = checkHresult(abiIRTCClient2_56(ptr, lTransport, enListenMode))
    fun get_AllowedPorts(lTransport: Int, penListenMode: CPointer<*>?): Int = checkHresult(abiIRTCClient2_57(ptr, lTransport, penListenMode))
    fun get_AllowedPorts(lTransport: Int, penListenMode: CValuesRef<*>?): Int = memScoped { get_AllowedPorts(lTransport, penListenMode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc91d71du, 0x1064u, 0x42dau, 0xbfa5572beb8eea84uL)
    }
}

interface IRTCClient2Impl : IRTCClientImpl {
    fun put_AnswerMode(enType: Int, enMode: Int): Int
    fun get_AnswerMode(enType: Int, penMode: COpaquePointer?): Int
    fun InvokeTuningWizardEx(hwndParent: Long, fAllowAudio: Short, fAllowVideo: Short): Int
    fun get_Version(plVersion: COpaquePointer?): Int
    fun put_ClientName(bstrClientName: COpaquePointer?): Int
    fun put_ClientCurVer(bstrClientCurVer: COpaquePointer?): Int
    fun InitializeEx(lFlags: Int): Int
    fun CreateSessionWithDescription(bstrContentType: COpaquePointer?, bstrSessionDescription: COpaquePointer?, pProfile: COpaquePointer?, lFlags: Int, ppSession2: COpaquePointer?): Int
    fun SetSessionDescriptionManager(pSessionDescriptionManager: COpaquePointer?): Int
    fun put_PreferredSecurityLevel(enSecurityType: Int, enSecurityLevel: Int): Int
    fun get_PreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: COpaquePointer?): Int
    fun put_AllowedPorts(lTransport: Int, enListenMode: Int): Int
    fun get_AllowedPorts(lTransport: Int, penListenMode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc91d71du, 0x1064u, 0x42dau, 0xbfa5572beb8eea84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc91d71du, 0x1064u, 0x42dau, 0xbfa5572beb8eea84uL), guidOf(0x7829e45u, 0x9a34u, 0x408eu, 0xa011bddf13487cd1uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).Initialize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).Shutdown() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).PrepareForShutdown() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).put_EventFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_EventFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IRTCClient2Impl).SetPreferredMediaTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_PreferredMediaTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_MediaCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).CreateSession(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).put_ListenForIncomingSessions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_ListenForIncomingSessions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_NetworkAddresses(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClient2Impl).put_Volume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_Volume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IRTCClient2Impl).put_AudioMuted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_AudioMuted(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_IVideoWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).put_PreferredAudioDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_PreferredAudioDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClient2Impl).put_PreferredVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_PreferredVolume(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCClient2Impl).put_PreferredAEC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_PreferredAEC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).put_PreferredVideoDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_PreferredVideoDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_ActiveMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).put_MaxBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_MaxBitrate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).put_TemporalSpatialTradeOff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_TemporalSpatialTradeOff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_NetworkQuality(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).StartT120Applet(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).StopT120Applets() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_IsT120AppletRunning(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_LocalUserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).put_LocalUserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_LocalUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).put_LocalUserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short -> implemented(self) { (it as IRTCClient2Impl).PlayRing(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).SendDTMF(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IRTCClient2Impl).InvokeTuningWizard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_IsTuned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClient2Impl).put_AnswerMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_AnswerMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Short, a2: Short -> implemented(self) { (it as IRTCClient2Impl).InvokeTuningWizardEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).put_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).put_ClientCurVer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClient2Impl).InitializeEx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).CreateSessionWithDescription(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).SetSessionDescriptionManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClient2Impl).put_PreferredSecurityLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_PreferredSecurityLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCClient2Impl).put_AllowedPorts(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClient2Impl).get_AllowedPorts(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCClientEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCClientEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_EventType(penEventType: CPointer<*>?): Int = checkHresult(abiIRTCClientEvent_7(ptr, penEventType))
    fun get_EventType(penEventType: CValuesRef<*>?): Int = memScoped { get_EventType(penEventType?.getPointer(this)) }
    fun get_Client(ppClient: CPointer<*>?): Int = checkHresult(abiIRTCClientEvent_8(ptr, ppClient))
    fun get_Client(ppClient: CValuesRef<*>?): Int = memScoped { get_Client(ppClient?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b493b7au, 0x3cbau, 0x4170u, 0x9c8b76a9dacdd644uL)
    }
}

interface IRTCClientEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_EventType(penEventType: COpaquePointer?): Int
    fun get_Client(ppClient: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b493b7au, 0x3cbau, 0x4170u, 0x9c8b76a9dacdd644uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b493b7au, 0x3cbau, 0x4170u, 0x9c8b76a9dacdd644uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCClientEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCClientEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCClientEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientEventImpl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientEventImpl).get_Client(a0) } },
            ))
        }
    }
}

private fun abiIRTCClientPortManagement_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIRTCClientPortManagement_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIRTCClientPortManagement_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IRTCClientPortManagement(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartListenAddressAndPort(bstrInternalLocalAddress: CPointer<*>?, lInternalLocalPort: Int): Int = checkHresult(abiIRTCClientPortManagement_3(ptr, bstrInternalLocalAddress, lInternalLocalPort))
    fun StartListenAddressAndPort(bstrInternalLocalAddress: CValuesRef<*>?, lInternalLocalPort: Int): Int = memScoped { StartListenAddressAndPort(bstrInternalLocalAddress?.getPointer(this), lInternalLocalPort) }
    fun StopListenAddressAndPort(bstrInternalLocalAddress: CPointer<*>?, lInternalLocalPort: Int): Int = checkHresult(abiIRTCClientPortManagement_4(ptr, bstrInternalLocalAddress, lInternalLocalPort))
    fun StopListenAddressAndPort(bstrInternalLocalAddress: CValuesRef<*>?, lInternalLocalPort: Int): Int = memScoped { StopListenAddressAndPort(bstrInternalLocalAddress?.getPointer(this), lInternalLocalPort) }
    fun GetPortRange(enPortType: Int, plMinValue: CPointer<*>?, plMaxValue: CPointer<*>?): Int = checkHresult(abiIRTCClientPortManagement_5(ptr, enPortType, plMinValue, plMaxValue))
    fun GetPortRange(enPortType: Int, plMinValue: CValuesRef<*>?, plMaxValue: CValuesRef<*>?): Int = memScoped { GetPortRange(enPortType, plMinValue?.getPointer(this), plMaxValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5df3f03u, 0x4bdeu, 0x4417u, 0xaefe71177bdaea66uL)
    }
}

interface IRTCClientPortManagementImpl {
    fun StartListenAddressAndPort(bstrInternalLocalAddress: COpaquePointer?, lInternalLocalPort: Int): Int
    fun StopListenAddressAndPort(bstrInternalLocalAddress: COpaquePointer?, lInternalLocalPort: Int): Int
    fun GetPortRange(enPortType: Int, plMinValue: COpaquePointer?, plMaxValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5df3f03u, 0x4bdeu, 0x4417u, 0xaefe71177bdaea66uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5df3f03u, 0x4bdeu, 0x4417u, 0xaefe71177bdaea66uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IRTCClientPortManagementImpl).StartListenAddressAndPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IRTCClientPortManagementImpl).StopListenAddressAndPort(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCClientPortManagementImpl).GetPortRange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRTCClientPresence_3(self: COpaquePointer?, a0: Short, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIRTCClientPresence_4(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIRTCClientPresence_5(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Short): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1.toInt()) }

private fun abiIRTCClientPresence_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientPresence_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5, address(a6))

private fun abiIRTCClientPresence_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientPresence_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: Short, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5))

private fun abiIRTCClientPresence_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClientPresence_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCClientPresence_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRTCClientPresence(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnablePresence(fUseStorage: Short, varStorage: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIRTCClientPresence_3(ptr, fUseStorage, varStorage))
    fun Export(varStorage: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIRTCClientPresence_4(ptr, varStorage))
    fun Import(varStorage: CValue<windows.win32.system.variant.VARIANT>, fReplaceAll: Short): Int = checkHresult(abiIRTCClientPresence_5(ptr, varStorage, fReplaceAll))
    fun EnumerateBuddies(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_6(ptr, ppEnum))
    fun EnumerateBuddies(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateBuddies(ppEnum?.getPointer(this)) }
    fun get_Buddies(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_7(ptr, ppCollection))
    fun get_Buddies(ppCollection: CValuesRef<*>?): Int = memScoped { get_Buddies(ppCollection?.getPointer(this)) }
    fun get_Buddy(bstrPresentityURI: CPointer<*>?, ppBuddy: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_8(ptr, bstrPresentityURI, ppBuddy))
    fun get_Buddy(bstrPresentityURI: CValuesRef<*>?, ppBuddy: CValuesRef<*>?): Int = memScoped { get_Buddy(bstrPresentityURI?.getPointer(this), ppBuddy?.getPointer(this)) }
    fun AddBuddy(bstrPresentityURI: CPointer<*>?, bstrUserName: CPointer<*>?, bstrData: CPointer<*>?, fPersistent: Short, pProfile: CPointer<*>?, lFlags: Int, ppBuddy: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_9(ptr, bstrPresentityURI, bstrUserName, bstrData, fPersistent, pProfile, lFlags, ppBuddy))
    fun AddBuddy(bstrPresentityURI: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrData: CValuesRef<*>?, fPersistent: Short, pProfile: CValuesRef<*>?, lFlags: Int, ppBuddy: CValuesRef<*>?): Int = memScoped { AddBuddy(bstrPresentityURI?.getPointer(this), bstrUserName?.getPointer(this), bstrData?.getPointer(this), fPersistent, pProfile?.getPointer(this), lFlags, ppBuddy?.getPointer(this)) }
    fun RemoveBuddy(pBuddy: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_10(ptr, pBuddy))
    fun RemoveBuddy(pBuddy: CValuesRef<*>?): Int = memScoped { RemoveBuddy(pBuddy?.getPointer(this)) }
    fun EnumerateWatchers(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_11(ptr, ppEnum))
    fun EnumerateWatchers(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateWatchers(ppEnum?.getPointer(this)) }
    fun get_Watchers(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_12(ptr, ppCollection))
    fun get_Watchers(ppCollection: CValuesRef<*>?): Int = memScoped { get_Watchers(ppCollection?.getPointer(this)) }
    fun get_Watcher(bstrPresentityURI: CPointer<*>?, ppWatcher: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_13(ptr, bstrPresentityURI, ppWatcher))
    fun get_Watcher(bstrPresentityURI: CValuesRef<*>?, ppWatcher: CValuesRef<*>?): Int = memScoped { get_Watcher(bstrPresentityURI?.getPointer(this), ppWatcher?.getPointer(this)) }
    fun AddWatcher(bstrPresentityURI: CPointer<*>?, bstrUserName: CPointer<*>?, bstrData: CPointer<*>?, fBlocked: Short, fPersistent: Short, ppWatcher: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_14(ptr, bstrPresentityURI, bstrUserName, bstrData, fBlocked, fPersistent, ppWatcher))
    fun AddWatcher(bstrPresentityURI: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrData: CValuesRef<*>?, fBlocked: Short, fPersistent: Short, ppWatcher: CValuesRef<*>?): Int = memScoped { AddWatcher(bstrPresentityURI?.getPointer(this), bstrUserName?.getPointer(this), bstrData?.getPointer(this), fBlocked, fPersistent, ppWatcher?.getPointer(this)) }
    fun RemoveWatcher(pWatcher: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_15(ptr, pWatcher))
    fun RemoveWatcher(pWatcher: CValuesRef<*>?): Int = memScoped { RemoveWatcher(pWatcher?.getPointer(this)) }
    fun SetLocalPresenceInfo(enStatus: Int, bstrNotes: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_16(ptr, enStatus, bstrNotes))
    fun SetLocalPresenceInfo(enStatus: Int, bstrNotes: CValuesRef<*>?): Int = memScoped { SetLocalPresenceInfo(enStatus, bstrNotes?.getPointer(this)) }
    fun get_OfferWatcherMode(penMode: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_17(ptr, penMode))
    fun get_OfferWatcherMode(penMode: CValuesRef<*>?): Int = memScoped { get_OfferWatcherMode(penMode?.getPointer(this)) }
    fun put_OfferWatcherMode(enMode: Int): Int = checkHresult(abiIRTCClientPresence_18(ptr, enMode))
    fun get_PrivacyMode(penMode: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence_19(ptr, penMode))
    fun get_PrivacyMode(penMode: CValuesRef<*>?): Int = memScoped { get_PrivacyMode(penMode?.getPointer(this)) }
    fun put_PrivacyMode(enMode: Int): Int = checkHresult(abiIRTCClientPresence_20(ptr, enMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c3cbccu, 0x744u, 0x42d1u, 0x968a51aa1bb274c6uL)
    }
}

interface IRTCClientPresenceImpl {
    fun EnumerateBuddies(ppEnum: COpaquePointer?): Int
    fun get_Buddies(ppCollection: COpaquePointer?): Int
    fun get_Buddy(bstrPresentityURI: COpaquePointer?, ppBuddy: COpaquePointer?): Int
    fun AddBuddy(bstrPresentityURI: COpaquePointer?, bstrUserName: COpaquePointer?, bstrData: COpaquePointer?, fPersistent: Short, pProfile: COpaquePointer?, lFlags: Int, ppBuddy: COpaquePointer?): Int
    fun RemoveBuddy(pBuddy: COpaquePointer?): Int
    fun EnumerateWatchers(ppEnum: COpaquePointer?): Int
    fun get_Watchers(ppCollection: COpaquePointer?): Int
    fun get_Watcher(bstrPresentityURI: COpaquePointer?, ppWatcher: COpaquePointer?): Int
    fun AddWatcher(bstrPresentityURI: COpaquePointer?, bstrUserName: COpaquePointer?, bstrData: COpaquePointer?, fBlocked: Short, fPersistent: Short, ppWatcher: COpaquePointer?): Int
    fun RemoveWatcher(pWatcher: COpaquePointer?): Int
    fun SetLocalPresenceInfo(enStatus: Int, bstrNotes: COpaquePointer?): Int
    fun get_OfferWatcherMode(penMode: COpaquePointer?): Int
    fun put_OfferWatcherMode(enMode: Int): Int
    fun get_PrivacyMode(penMode: COpaquePointer?): Int
    fun put_PrivacyMode(enMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c3cbccu, 0x744u, 0x42d1u, 0x968a51aa1bb274c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11c3cbccu, 0x744u, 0x42d1u, 0x968a51aa1bb274c6uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).EnumerateBuddies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).get_Buddies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).get_Buddy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: COpaquePointer?, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).AddBuddy(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).RemoveBuddy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).EnumerateWatchers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).get_Watchers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).get_Watcher(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).AddWatcher(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).RemoveWatcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).SetLocalPresenceInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).get_OfferWatcherMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientPresenceImpl).put_OfferWatcherMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresenceImpl).get_PrivacyMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientPresenceImpl).put_PrivacyMode(a0) } },
            ))
        }
    }
}

private fun abiIRTCClientPresence2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: Int): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a2) }

private fun abiIRTCClientPresence2_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCClientPresence2_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIRTCClientPresence2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientPresence2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientPresence2_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Short, a5: Int, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4.toInt(), a5, address(a6), a7, address(a8))

private fun abiIRTCClientPresence2_29(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIRTCClientPresence2_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClientPresence2_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCClientPresence2_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientPresence2_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientPresence2_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientPresence2_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Short, a4: Int, a5: CPointer<*>?, a6: Int, a7: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4, address(a5), a6, address(a7))

open class IRTCClientPresence2(ptr: COpaquePointer) : IRTCClientPresence(ptr) {
    fun EnablePresenceEx(pProfile: CPointer<*>?, varStorage: CValue<windows.win32.system.variant.VARIANT>, lFlags: Int): Int = checkHresult(abiIRTCClientPresence2_21(ptr, pProfile, varStorage, lFlags))
    fun EnablePresenceEx(pProfile: CValuesRef<*>?, varStorage: CValue<windows.win32.system.variant.VARIANT>, lFlags: Int): Int = memScoped { EnablePresenceEx(pProfile?.getPointer(this), varStorage, lFlags) }
    fun DisablePresence(): Int = checkHresult(abiIRTCClientPresence2_22(ptr))
    fun AddGroup(bstrGroupName: CPointer<*>?, bstrData: CPointer<*>?, pProfile: CPointer<*>?, lFlags: Int, ppGroup: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_23(ptr, bstrGroupName, bstrData, pProfile, lFlags, ppGroup))
    fun AddGroup(bstrGroupName: CValuesRef<*>?, bstrData: CValuesRef<*>?, pProfile: CValuesRef<*>?, lFlags: Int, ppGroup: CValuesRef<*>?): Int = memScoped { AddGroup(bstrGroupName?.getPointer(this), bstrData?.getPointer(this), pProfile?.getPointer(this), lFlags, ppGroup?.getPointer(this)) }
    fun RemoveGroup(pGroup: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_24(ptr, pGroup))
    fun RemoveGroup(pGroup: CValuesRef<*>?): Int = memScoped { RemoveGroup(pGroup?.getPointer(this)) }
    fun EnumerateGroups(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_25(ptr, ppEnum))
    fun EnumerateGroups(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateGroups(ppEnum?.getPointer(this)) }
    fun get_Groups(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_26(ptr, ppCollection))
    fun get_Groups(ppCollection: CValuesRef<*>?): Int = memScoped { get_Groups(ppCollection?.getPointer(this)) }
    fun get_Group(bstrGroupName: CPointer<*>?, ppGroup: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_27(ptr, bstrGroupName, ppGroup))
    fun get_Group(bstrGroupName: CValuesRef<*>?, ppGroup: CValuesRef<*>?): Int = memScoped { get_Group(bstrGroupName?.getPointer(this), ppGroup?.getPointer(this)) }
    fun AddWatcherEx(bstrPresentityURI: CPointer<*>?, bstrUserName: CPointer<*>?, bstrData: CPointer<*>?, enState: Int, fPersistent: Short, enScope: Int, pProfile: CPointer<*>?, lFlags: Int, ppWatcher: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_28(ptr, bstrPresentityURI, bstrUserName, bstrData, enState, fPersistent, enScope, pProfile, lFlags, ppWatcher))
    fun AddWatcherEx(bstrPresentityURI: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrData: CValuesRef<*>?, enState: Int, fPersistent: Short, enScope: Int, pProfile: CValuesRef<*>?, lFlags: Int, ppWatcher: CValuesRef<*>?): Int = memScoped { AddWatcherEx(bstrPresentityURI?.getPointer(this), bstrUserName?.getPointer(this), bstrData?.getPointer(this), enState, fPersistent, enScope, pProfile?.getPointer(this), lFlags, ppWatcher?.getPointer(this)) }
    fun get_WatcherEx(enMode: Int, bstrPresentityURI: CPointer<*>?, ppWatcher: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_29(ptr, enMode, bstrPresentityURI, ppWatcher))
    fun get_WatcherEx(enMode: Int, bstrPresentityURI: CValuesRef<*>?, ppWatcher: CValuesRef<*>?): Int = memScoped { get_WatcherEx(enMode, bstrPresentityURI?.getPointer(this), ppWatcher?.getPointer(this)) }
    fun put_PresenceProperty(enProperty: Int, bstrProperty: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_30(ptr, enProperty, bstrProperty))
    fun put_PresenceProperty(enProperty: Int, bstrProperty: CValuesRef<*>?): Int = memScoped { put_PresenceProperty(enProperty, bstrProperty?.getPointer(this)) }
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_31(ptr, enProperty, pbstrProperty))
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: CValuesRef<*>?): Int = memScoped { get_PresenceProperty(enProperty, pbstrProperty?.getPointer(this)) }
    fun SetPresenceData(bstrNamespace: CPointer<*>?, bstrData: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_32(ptr, bstrNamespace, bstrData))
    fun SetPresenceData(bstrNamespace: CValuesRef<*>?, bstrData: CValuesRef<*>?): Int = memScoped { SetPresenceData(bstrNamespace?.getPointer(this), bstrData?.getPointer(this)) }
    fun GetPresenceData(pbstrNamespace: CPointer<*>?, pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_33(ptr, pbstrNamespace, pbstrData))
    fun GetPresenceData(pbstrNamespace: CValuesRef<*>?, pbstrData: CValuesRef<*>?): Int = memScoped { GetPresenceData(pbstrNamespace?.getPointer(this), pbstrData?.getPointer(this)) }
    fun GetLocalPresenceInfo(penStatus: CPointer<*>?, pbstrNotes: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_34(ptr, penStatus, pbstrNotes))
    fun GetLocalPresenceInfo(penStatus: CValuesRef<*>?, pbstrNotes: CValuesRef<*>?): Int = memScoped { GetLocalPresenceInfo(penStatus?.getPointer(this), pbstrNotes?.getPointer(this)) }
    fun AddBuddyEx(bstrPresentityURI: CPointer<*>?, bstrUserName: CPointer<*>?, bstrData: CPointer<*>?, fPersistent: Short, enSubscriptionType: Int, pProfile: CPointer<*>?, lFlags: Int, ppBuddy: CPointer<*>?): Int = checkHresult(abiIRTCClientPresence2_35(ptr, bstrPresentityURI, bstrUserName, bstrData, fPersistent, enSubscriptionType, pProfile, lFlags, ppBuddy))
    fun AddBuddyEx(bstrPresentityURI: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrData: CValuesRef<*>?, fPersistent: Short, enSubscriptionType: Int, pProfile: CValuesRef<*>?, lFlags: Int, ppBuddy: CValuesRef<*>?): Int = memScoped { AddBuddyEx(bstrPresentityURI?.getPointer(this), bstrUserName?.getPointer(this), bstrData?.getPointer(this), fPersistent, enSubscriptionType, pProfile?.getPointer(this), lFlags, ppBuddy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad1809e8u, 0x62f7u, 0x4783u, 0x909a29c9d2cb1d34uL)
    }
}

interface IRTCClientPresence2Impl : IRTCClientPresenceImpl {
    fun DisablePresence(): Int
    fun AddGroup(bstrGroupName: COpaquePointer?, bstrData: COpaquePointer?, pProfile: COpaquePointer?, lFlags: Int, ppGroup: COpaquePointer?): Int
    fun RemoveGroup(pGroup: COpaquePointer?): Int
    fun EnumerateGroups(ppEnum: COpaquePointer?): Int
    fun get_Groups(ppCollection: COpaquePointer?): Int
    fun get_Group(bstrGroupName: COpaquePointer?, ppGroup: COpaquePointer?): Int
    fun AddWatcherEx(bstrPresentityURI: COpaquePointer?, bstrUserName: COpaquePointer?, bstrData: COpaquePointer?, enState: Int, fPersistent: Short, enScope: Int, pProfile: COpaquePointer?, lFlags: Int, ppWatcher: COpaquePointer?): Int
    fun get_WatcherEx(enMode: Int, bstrPresentityURI: COpaquePointer?, ppWatcher: COpaquePointer?): Int
    fun put_PresenceProperty(enProperty: Int, bstrProperty: COpaquePointer?): Int
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: COpaquePointer?): Int
    fun SetPresenceData(bstrNamespace: COpaquePointer?, bstrData: COpaquePointer?): Int
    fun GetPresenceData(pbstrNamespace: COpaquePointer?, pbstrData: COpaquePointer?): Int
    fun GetLocalPresenceInfo(penStatus: COpaquePointer?, pbstrNotes: COpaquePointer?): Int
    fun AddBuddyEx(bstrPresentityURI: COpaquePointer?, bstrUserName: COpaquePointer?, bstrData: COpaquePointer?, fPersistent: Short, enSubscriptionType: Int, pProfile: COpaquePointer?, lFlags: Int, ppBuddy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad1809e8u, 0x62f7u, 0x4783u, 0x909a29c9d2cb1d34uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad1809e8u, 0x62f7u, 0x4783u, 0x909a29c9d2cb1d34uL), guidOf(0x11c3cbccu, 0x744u, 0x42d1u, 0x968a51aa1bb274c6uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).EnumerateBuddies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_Buddies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_Buddy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: COpaquePointer?, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).AddBuddy(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).RemoveBuddy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).EnumerateWatchers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_Watchers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_Watcher(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Short, a5: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).AddWatcher(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).RemoveWatcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).SetLocalPresenceInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_OfferWatcherMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientPresence2Impl).put_OfferWatcherMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_PrivacyMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCClientPresence2Impl).put_PrivacyMode(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).DisablePresence() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).AddGroup(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).RemoveGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).EnumerateGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_Groups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_Group(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Short, a5: Int, a6: COpaquePointer?, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).AddWatcherEx(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_WatcherEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).put_PresenceProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).get_PresenceProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).SetPresenceData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).GetPresenceData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).GetLocalPresenceInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Short, a4: Int, a5: COpaquePointer?, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IRTCClientPresence2Impl).AddBuddyEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIRTCClientProvisioning_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCClientProvisioning_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIRTCClientProvisioning_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientProvisioning_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientProvisioning_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCClientProvisioning_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, a5)

private fun abiIRTCClientProvisioning_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCClientProvisioning(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateProfile(bstrProfileXML: CPointer<*>?, ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCClientProvisioning_3(ptr, bstrProfileXML, ppProfile))
    fun CreateProfile(bstrProfileXML: CValuesRef<*>?, ppProfile: CValuesRef<*>?): Int = memScoped { CreateProfile(bstrProfileXML?.getPointer(this), ppProfile?.getPointer(this)) }
    fun EnableProfile(pProfile: CPointer<*>?, lRegisterFlags: Int): Int = checkHresult(abiIRTCClientProvisioning_4(ptr, pProfile, lRegisterFlags))
    fun EnableProfile(pProfile: CValuesRef<*>?, lRegisterFlags: Int): Int = memScoped { EnableProfile(pProfile?.getPointer(this), lRegisterFlags) }
    fun DisableProfile(pProfile: CPointer<*>?): Int = checkHresult(abiIRTCClientProvisioning_5(ptr, pProfile))
    fun DisableProfile(pProfile: CValuesRef<*>?): Int = memScoped { DisableProfile(pProfile?.getPointer(this)) }
    fun EnumerateProfiles(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCClientProvisioning_6(ptr, ppEnum))
    fun EnumerateProfiles(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateProfiles(ppEnum?.getPointer(this)) }
    fun get_Profiles(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCClientProvisioning_7(ptr, ppCollection))
    fun get_Profiles(ppCollection: CValuesRef<*>?): Int = memScoped { get_Profiles(ppCollection?.getPointer(this)) }
    fun GetProfile(bstrUserAccount: CPointer<*>?, bstrUserPassword: CPointer<*>?, bstrUserURI: CPointer<*>?, bstrServer: CPointer<*>?, lTransport: Int, lCookie: Long): Int = checkHresult(abiIRTCClientProvisioning_8(ptr, bstrUserAccount, bstrUserPassword, bstrUserURI, bstrServer, lTransport, lCookie))
    fun GetProfile(bstrUserAccount: CValuesRef<*>?, bstrUserPassword: CValuesRef<*>?, bstrUserURI: CValuesRef<*>?, bstrServer: CValuesRef<*>?, lTransport: Int, lCookie: Long): Int = memScoped { GetProfile(bstrUserAccount?.getPointer(this), bstrUserPassword?.getPointer(this), bstrUserURI?.getPointer(this), bstrServer?.getPointer(this), lTransport, lCookie) }
    fun get_SessionCapabilities(plSupportedSessions: CPointer<*>?): Int = checkHresult(abiIRTCClientProvisioning_9(ptr, plSupportedSessions))
    fun get_SessionCapabilities(plSupportedSessions: CValuesRef<*>?): Int = memScoped { get_SessionCapabilities(plSupportedSessions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9f5cf06u, 0x65b9u, 0x4a80u, 0xa0e673cae3ef3822uL)
    }
}

interface IRTCClientProvisioningImpl {
    fun CreateProfile(bstrProfileXML: COpaquePointer?, ppProfile: COpaquePointer?): Int
    fun EnableProfile(pProfile: COpaquePointer?, lRegisterFlags: Int): Int
    fun DisableProfile(pProfile: COpaquePointer?): Int
    fun EnumerateProfiles(ppEnum: COpaquePointer?): Int
    fun get_Profiles(ppCollection: COpaquePointer?): Int
    fun GetProfile(bstrUserAccount: COpaquePointer?, bstrUserPassword: COpaquePointer?, bstrUserURI: COpaquePointer?, bstrServer: COpaquePointer?, lTransport: Int, lCookie: Long): Int
    fun get_SessionCapabilities(plSupportedSessions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9f5cf06u, 0x65b9u, 0x4a80u, 0xa0e673cae3ef3822uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9f5cf06u, 0x65b9u, 0x4a80u, 0xa0e673cae3ef3822uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioningImpl).CreateProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IRTCClientProvisioningImpl).EnableProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioningImpl).DisableProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioningImpl).EnumerateProfiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioningImpl).get_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Long -> implemented(self) { (it as IRTCClientProvisioningImpl).GetProfile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioningImpl).get_SessionCapabilities(a0) } },
            ))
        }
    }
}

private fun abiIRTCClientProvisioning2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IRTCClientProvisioning2(ptr: COpaquePointer) : IRTCClientProvisioning(ptr) {
    fun EnableProfileEx(pProfile: CPointer<*>?, lRegisterFlags: Int, lRoamingFlags: Int): Int = checkHresult(abiIRTCClientProvisioning2_10(ptr, pProfile, lRegisterFlags, lRoamingFlags))
    fun EnableProfileEx(pProfile: CValuesRef<*>?, lRegisterFlags: Int, lRoamingFlags: Int): Int = memScoped { EnableProfileEx(pProfile?.getPointer(this), lRegisterFlags, lRoamingFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa70909b5u, 0xf40eu, 0x4587u, 0xbb75e6bc0845023euL)
    }
}

interface IRTCClientProvisioning2Impl : IRTCClientProvisioningImpl {
    fun EnableProfileEx(pProfile: COpaquePointer?, lRegisterFlags: Int, lRoamingFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa70909b5u, 0xf40eu, 0x4587u, 0xbb75e6bc0845023euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa70909b5u, 0xf40eu, 0x4587u, 0xbb75e6bc0845023euL), guidOf(0xb9f5cf06u, 0x65b9u, 0x4a80u, 0xa0e673cae3ef3822uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioning2Impl).CreateProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IRTCClientProvisioning2Impl).EnableProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioning2Impl).DisableProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioning2Impl).EnumerateProfiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioning2Impl).get_Profiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int, a5: Long -> implemented(self) { (it as IRTCClientProvisioning2Impl).GetProfile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCClientProvisioning2Impl).get_SessionCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IRTCClientProvisioning2Impl).EnableProfileEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRTCCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(lCount: CPointer<*>?): Int = checkHresult(abiIRTCCollection_7(ptr, lCount))
    fun get_Count(lCount: CValuesRef<*>?): Int = memScoped { get_Count(lCount?.getPointer(this)) }
    fun get_Item(Index: Int, pVariant: CPointer<*>?): Int = checkHresult(abiIRTCCollection_8(ptr, Index, pVariant))
    fun get_Item(Index: Int, pVariant: CValuesRef<*>?): Int = memScoped { get_Item(Index, pVariant?.getPointer(this)) }
    fun get__NewEnum(ppNewEnum: CPointer<*>?): Int = checkHresult(abiIRTCCollection_9(ptr, ppNewEnum))
    fun get__NewEnum(ppNewEnum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppNewEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec7c8096u, 0xb918u, 0x4044u, 0x94f1e4fba0361d5cuL)
    }
}

interface IRTCCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(lCount: COpaquePointer?): Int
    fun get_Item(Index: Int, pVariant: COpaquePointer?): Int
    fun get__NewEnum(ppNewEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec7c8096u, 0xb918u, 0x4044u, 0x94f1e4fba0361d5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec7c8096u, 0xb918u, 0x4044u, 0x94f1e4fba0361d5cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

open class IRTCDispatchEventNotification(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x176ddfbeu, 0xfec0u, 0x4d55u, 0xbc8784cff1ef7f91uL)
    }
}

interface IRTCDispatchEventNotificationImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x176ddfbeu, 0xfec0u, 0x4d55u, 0xbc8784cff1ef7f91uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x176ddfbeu, 0xfec0u, 0x4d55u, 0xbc8784cff1ef7f91uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCDispatchEventNotificationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCDispatchEventNotificationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCDispatchEventNotificationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCDispatchEventNotificationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIRTCEnumBuddies_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumBuddies_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumBuddies_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumBuddies_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumBuddies(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumBuddies_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumBuddies_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumBuddies_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumBuddies_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7296917u, 0x5569u, 0x4b3bu, 0xb3af98d1144b2b87uL)
    }
}

interface IRTCEnumBuddiesImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7296917u, 0x5569u, 0x4b3bu, 0xb3af98d1144b2b87uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7296917u, 0x5569u, 0x4b3bu, 0xb3af98d1144b2b87uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumBuddiesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumBuddiesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumBuddiesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumBuddiesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEnumGroups_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumGroups_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumGroups_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumGroups_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumGroups(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumGroups_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumGroups_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumGroups_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumGroups_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x742378d6u, 0xa141u, 0x4415u, 0x8f2735d99076cf5duL)
    }
}

interface IRTCEnumGroupsImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x742378d6u, 0xa141u, 0x4415u, 0x8f2735d99076cf5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x742378d6u, 0xa141u, 0x4415u, 0x8f2735d99076cf5duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumGroupsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumGroupsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumGroupsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumGroupsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEnumParticipants_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumParticipants_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumParticipants_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumParticipants_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumParticipants(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumParticipants_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumParticipants_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumParticipants_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumParticipants_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd56f29u, 0x4a4fu, 0x41b2u, 0xba5cf5bccc060bf6uL)
    }
}

interface IRTCEnumParticipantsImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd56f29u, 0x4a4fu, 0x41b2u, 0xba5cf5bccc060bf6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfcd56f29u, 0x4a4fu, 0x41b2u, 0xba5cf5bccc060bf6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumParticipantsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumParticipantsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumParticipantsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumParticipantsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEnumPresenceDevices_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumPresenceDevices_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumPresenceDevices_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumPresenceDevices_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumPresenceDevices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumPresenceDevices_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumPresenceDevices_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumPresenceDevices_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumPresenceDevices_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x708c2ab7u, 0x8bf8u, 0x42f8u, 0x8c7d635197ad5539uL)
    }
}

interface IRTCEnumPresenceDevicesImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x708c2ab7u, 0x8bf8u, 0x42f8u, 0x8c7d635197ad5539uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x708c2ab7u, 0x8bf8u, 0x42f8u, 0x8c7d635197ad5539uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumPresenceDevicesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumPresenceDevicesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumPresenceDevicesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumPresenceDevicesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEnumProfiles_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumProfiles_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumProfiles_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumProfiles_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumProfiles(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumProfiles_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumProfiles_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumProfiles_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumProfiles_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29b7c41cu, 0xed82u, 0x4bcau, 0x84ad39d5101b58e3uL)
    }
}

interface IRTCEnumProfilesImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29b7c41cu, 0xed82u, 0x4bcau, 0x84ad39d5101b58e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29b7c41cu, 0xed82u, 0x4bcau, 0x84ad39d5101b58e3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumProfilesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumProfilesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumProfilesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumProfilesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEnumUserSearchResults_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumUserSearchResults_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumUserSearchResults_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumUserSearchResults_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumUserSearchResults(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumUserSearchResults_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumUserSearchResults_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumUserSearchResults_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumUserSearchResults_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83d4d877u, 0xaa5du, 0x4a5bu, 0x8d0e002a8067e0e8uL)
    }
}

interface IRTCEnumUserSearchResultsImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83d4d877u, 0xaa5du, 0x4a5bu, 0x8d0e002a8067e0e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x83d4d877u, 0xaa5du, 0x4a5bu, 0x8d0e002a8067e0e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumUserSearchResultsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumUserSearchResultsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumUserSearchResultsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumUserSearchResultsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEnumWatchers_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRTCEnumWatchers_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCEnumWatchers_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRTCEnumWatchers_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCEnumWatchers(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppElements: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIRTCEnumWatchers_3(ptr, celt, ppElements, pceltFetched))
    fun Next(celt: UInt, ppElements: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppElements?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIRTCEnumWatchers_4(ptr))
    fun Skip(celt: UInt): Int = checkHresult(abiIRTCEnumWatchers_5(ptr, celt))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCEnumWatchers_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa87d55d7u, 0xdb74u, 0x4ed1u, 0x9ca477a0e41b413euL)
    }
}

interface IRTCEnumWatchersImpl {
    fun Next(celt: UInt, ppElements: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(celt: UInt): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa87d55d7u, 0xdb74u, 0x4ed1u, 0x9ca477a0e41b413euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa87d55d7u, 0xdb74u, 0x4ed1u, 0x9ca477a0e41b413euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCEnumWatchersImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCEnumWatchersImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRTCEnumWatchersImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCEnumWatchersImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIRTCEventNotification_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRTCEventNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Event(RTCEvent: Int, pEvent: CPointer<*>?): Int = checkHresult(abiIRTCEventNotification_3(ptr, RTCEvent, pEvent))
    fun Event(RTCEvent: Int, pEvent: CValuesRef<*>?): Int = memScoped { Event(RTCEvent, pEvent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13fa24c7u, 0x5748u, 0x4b21u, 0x91f57397609ce747uL)
    }
}

interface IRTCEventNotificationImpl {
    fun Event(RTCEvent: Int, pEvent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13fa24c7u, 0x5748u, 0x4b21u, 0x91f57397609ce747uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13fa24c7u, 0x5748u, 0x4b21u, 0x91f57397609ce747uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCEventNotificationImpl).Event(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCInfoEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCInfoEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCInfoEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCInfoEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCInfoEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCInfoEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_Participant(ppParticipant: CPointer<*>?): Int = checkHresult(abiIRTCInfoEvent_8(ptr, ppParticipant))
    fun get_Participant(ppParticipant: CValuesRef<*>?): Int = memScoped { get_Participant(ppParticipant?.getPointer(this)) }
    fun get_Info(pbstrInfo: CPointer<*>?): Int = checkHresult(abiIRTCInfoEvent_9(ptr, pbstrInfo))
    fun get_Info(pbstrInfo: CValuesRef<*>?): Int = memScoped { get_Info(pbstrInfo?.getPointer(this)) }
    fun get_InfoHeader(pbstrInfoHeader: CPointer<*>?): Int = checkHresult(abiIRTCInfoEvent_10(ptr, pbstrInfoHeader))
    fun get_InfoHeader(pbstrInfoHeader: CValuesRef<*>?): Int = memScoped { get_InfoHeader(pbstrInfoHeader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e1d68aeu, 0x1912u, 0x4f49u, 0xb2c3594fadfd425fuL)
    }
}

interface IRTCInfoEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_Participant(ppParticipant: COpaquePointer?): Int
    fun get_Info(pbstrInfo: COpaquePointer?): Int
    fun get_InfoHeader(pbstrInfoHeader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e1d68aeu, 0x1912u, 0x4f49u, 0xb2c3594fadfd425fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e1d68aeu, 0x1912u, 0x4f49u, 0xb2c3594fadfd425fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).get_Participant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).get_Info(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCInfoEventImpl).get_InfoHeader(a0) } },
            ))
        }
    }
}

private fun abiIRTCIntensityEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCIntensityEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCIntensityEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCIntensityEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCIntensityEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Level(plLevel: CPointer<*>?): Int = checkHresult(abiIRTCIntensityEvent_7(ptr, plLevel))
    fun get_Level(plLevel: CValuesRef<*>?): Int = memScoped { get_Level(plLevel?.getPointer(this)) }
    fun get_Min(plMin: CPointer<*>?): Int = checkHresult(abiIRTCIntensityEvent_8(ptr, plMin))
    fun get_Min(plMin: CValuesRef<*>?): Int = memScoped { get_Min(plMin?.getPointer(this)) }
    fun get_Max(plMax: CPointer<*>?): Int = checkHresult(abiIRTCIntensityEvent_9(ptr, plMax))
    fun get_Max(plMax: CValuesRef<*>?): Int = memScoped { get_Max(plMax?.getPointer(this)) }
    fun get_Direction(penDirection: CPointer<*>?): Int = checkHresult(abiIRTCIntensityEvent_10(ptr, penDirection))
    fun get_Direction(penDirection: CValuesRef<*>?): Int = memScoped { get_Direction(penDirection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c23bf51u, 0x390cu, 0x4992u, 0xa41d41eec05b2a4buL)
    }
}

interface IRTCIntensityEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Level(plLevel: COpaquePointer?): Int
    fun get_Min(plMin: COpaquePointer?): Int
    fun get_Max(plMax: COpaquePointer?): Int
    fun get_Direction(penDirection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c23bf51u, 0x390cu, 0x4992u, 0xa41d41eec05b2a4buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c23bf51u, 0x390cu, 0x4992u, 0xa41d41eec05b2a4buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).get_Level(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).get_Min(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).get_Max(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCIntensityEventImpl).get_Direction(a0) } },
            ))
        }
    }
}

private fun abiIRTCMediaEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMediaEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMediaEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCMediaEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_MediaType(pMediaType: CPointer<*>?): Int = checkHresult(abiIRTCMediaEvent_7(ptr, pMediaType))
    fun get_MediaType(pMediaType: CValuesRef<*>?): Int = memScoped { get_MediaType(pMediaType?.getPointer(this)) }
    fun get_EventType(penEventType: CPointer<*>?): Int = checkHresult(abiIRTCMediaEvent_8(ptr, penEventType))
    fun get_EventType(penEventType: CValuesRef<*>?): Int = memScoped { get_EventType(penEventType?.getPointer(this)) }
    fun get_EventReason(penEventReason: CPointer<*>?): Int = checkHresult(abiIRTCMediaEvent_9(ptr, penEventReason))
    fun get_EventReason(penEventReason: CValuesRef<*>?): Int = memScoped { get_EventReason(penEventReason?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99944fbu, 0xbcdau, 0x453eu, 0x8c41e13da2adf7f3uL)
    }
}

interface IRTCMediaEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_MediaType(pMediaType: COpaquePointer?): Int
    fun get_EventType(penEventType: COpaquePointer?): Int
    fun get_EventReason(penEventReason: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99944fbu, 0xbcdau, 0x453eu, 0x8c41e13da2adf7f3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99944fbu, 0xbcdau, 0x453eu, 0x8c41e13da2adf7f3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).get_MediaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaEventImpl).get_EventReason(a0) } },
            ))
        }
    }
}

private fun abiIRTCMediaRequestEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMediaRequestEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMediaRequestEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMediaRequestEvent_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCMediaRequestEvent_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCMediaRequestEvent_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCMediaRequestEvent_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCMediaRequestEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCMediaRequestEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_ProposedMedia(plMediaTypes: CPointer<*>?): Int = checkHresult(abiIRTCMediaRequestEvent_8(ptr, plMediaTypes))
    fun get_ProposedMedia(plMediaTypes: CValuesRef<*>?): Int = memScoped { get_ProposedMedia(plMediaTypes?.getPointer(this)) }
    fun get_CurrentMedia(plMediaTypes: CPointer<*>?): Int = checkHresult(abiIRTCMediaRequestEvent_9(ptr, plMediaTypes))
    fun get_CurrentMedia(plMediaTypes: CValuesRef<*>?): Int = memScoped { get_CurrentMedia(plMediaTypes?.getPointer(this)) }
    fun Accept(lMediaTypes: Int): Int = checkHresult(abiIRTCMediaRequestEvent_10(ptr, lMediaTypes))
    fun get_RemotePreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CPointer<*>?): Int = checkHresult(abiIRTCMediaRequestEvent_11(ptr, enSecurityType, penSecurityLevel))
    fun get_RemotePreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CValuesRef<*>?): Int = memScoped { get_RemotePreferredSecurityLevel(enSecurityType, penSecurityLevel?.getPointer(this)) }
    fun Reject(): Int = checkHresult(abiIRTCMediaRequestEvent_12(ptr))
    fun get_State(pState: CPointer<*>?): Int = checkHresult(abiIRTCMediaRequestEvent_13(ptr, pState))
    fun get_State(pState: CValuesRef<*>?): Int = memScoped { get_State(pState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52572d15u, 0x148cu, 0x4d97u, 0xa36c2da55c289d63uL)
    }
}

interface IRTCMediaRequestEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_ProposedMedia(plMediaTypes: COpaquePointer?): Int
    fun get_CurrentMedia(plMediaTypes: COpaquePointer?): Int
    fun Accept(lMediaTypes: Int): Int
    fun get_RemotePreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: COpaquePointer?): Int
    fun Reject(): Int
    fun get_State(pState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52572d15u, 0x148cu, 0x4d97u, 0xa36c2da55c289d63uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52572d15u, 0x148cu, 0x4d97u, 0xa36c2da55c289d63uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).get_ProposedMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).get_CurrentMedia(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCMediaRequestEventImpl).Accept(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).get_RemotePreferredSecurityLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).Reject() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMediaRequestEventImpl).get_State(a0) } },
            ))
        }
    }
}

private fun abiIRTCMessagingEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMessagingEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMessagingEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMessagingEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMessagingEvent_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCMessagingEvent_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCMessagingEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCMessagingEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_Participant(ppParticipant: CPointer<*>?): Int = checkHresult(abiIRTCMessagingEvent_8(ptr, ppParticipant))
    fun get_Participant(ppParticipant: CValuesRef<*>?): Int = memScoped { get_Participant(ppParticipant?.getPointer(this)) }
    fun get_EventType(penEventType: CPointer<*>?): Int = checkHresult(abiIRTCMessagingEvent_9(ptr, penEventType))
    fun get_EventType(penEventType: CValuesRef<*>?): Int = memScoped { get_EventType(penEventType?.getPointer(this)) }
    fun get_Message(pbstrMessage: CPointer<*>?): Int = checkHresult(abiIRTCMessagingEvent_10(ptr, pbstrMessage))
    fun get_Message(pbstrMessage: CValuesRef<*>?): Int = memScoped { get_Message(pbstrMessage?.getPointer(this)) }
    fun get_MessageHeader(pbstrMessageHeader: CPointer<*>?): Int = checkHresult(abiIRTCMessagingEvent_11(ptr, pbstrMessageHeader))
    fun get_MessageHeader(pbstrMessageHeader: CValuesRef<*>?): Int = memScoped { get_MessageHeader(pbstrMessageHeader?.getPointer(this)) }
    fun get_UserStatus(penUserStatus: CPointer<*>?): Int = checkHresult(abiIRTCMessagingEvent_12(ptr, penUserStatus))
    fun get_UserStatus(penUserStatus: CValuesRef<*>?): Int = memScoped { get_UserStatus(penUserStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3609541u, 0x1b29u, 0x4de5u, 0xa4ad5aebaf319512uL)
    }
}

interface IRTCMessagingEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_Participant(ppParticipant: COpaquePointer?): Int
    fun get_EventType(penEventType: COpaquePointer?): Int
    fun get_Message(pbstrMessage: COpaquePointer?): Int
    fun get_MessageHeader(pbstrMessageHeader: COpaquePointer?): Int
    fun get_UserStatus(penUserStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3609541u, 0x1b29u, 0x4de5u, 0xa4ad5aebaf319512uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3609541u, 0x1b29u, 0x4de5u, 0xa4ad5aebaf319512uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).get_Participant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).get_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).get_MessageHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCMessagingEventImpl).get_UserStatus(a0) } },
            ))
        }
    }
}

private fun abiIRTCParticipant_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCParticipant_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCParticipant_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCParticipant_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCParticipant_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCParticipant(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_UserURI(pbstrUserURI: CPointer<*>?): Int = checkHresult(abiIRTCParticipant_3(ptr, pbstrUserURI))
    fun get_UserURI(pbstrUserURI: CValuesRef<*>?): Int = memScoped { get_UserURI(pbstrUserURI?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIRTCParticipant_4(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Removable(pfRemovable: CPointer<*>?): Int = checkHresult(abiIRTCParticipant_5(ptr, pfRemovable))
    fun get_Removable(pfRemovable: CValuesRef<*>?): Int = memScoped { get_Removable(pfRemovable?.getPointer(this)) }
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCParticipant_6(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCParticipant_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae86add5u, 0x26b1u, 0x4414u, 0xaf1db94cd938d739uL)
    }
}

interface IRTCParticipantImpl {
    fun get_UserURI(pbstrUserURI: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Removable(pfRemovable: COpaquePointer?): Int
    fun get_State(penState: COpaquePointer?): Int
    fun get_Session(ppSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae86add5u, 0x26b1u, 0x4414u, 0xaf1db94cd938d739uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae86add5u, 0x26b1u, 0x4414u, 0xaf1db94cd938d739uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantImpl).get_UserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantImpl).get_Removable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantImpl).get_Session(a0) } },
            ))
        }
    }
}

private fun abiIRTCParticipantStateChangeEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCParticipantStateChangeEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCParticipantStateChangeEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCParticipantStateChangeEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Participant(ppParticipant: CPointer<*>?): Int = checkHresult(abiIRTCParticipantStateChangeEvent_7(ptr, ppParticipant))
    fun get_Participant(ppParticipant: CValuesRef<*>?): Int = memScoped { get_Participant(ppParticipant?.getPointer(this)) }
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCParticipantStateChangeEvent_8(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCParticipantStateChangeEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bcb597u, 0xf0fau, 0x48f9u, 0xb420468cea7fde04uL)
    }
}

interface IRTCParticipantStateChangeEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Participant(ppParticipant: COpaquePointer?): Int
    fun get_State(penState: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bcb597u, 0xf0fau, 0x48f9u, 0xb420468cea7fde04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9bcb597u, 0xf0fau, 0x48f9u, 0xb420468cea7fde04uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).get_Participant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCParticipantStateChangeEventImpl).get_StatusCode(a0) } },
            ))
        }
    }
}

private fun abiIRTCPortManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5))

private fun abiIRTCPortManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), a4)

private fun abiIRTCPortManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

open class IRTCPortManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMapping(bstrRemoteAddress: CPointer<*>?, enPortType: Int, pbstrInternalLocalAddress: CPointer<*>?, plInternalLocalPort: CPointer<*>?, pbstrExternalLocalAddress: CPointer<*>?, plExternalLocalPort: CPointer<*>?): Int = checkHresult(abiIRTCPortManager_3(ptr, bstrRemoteAddress, enPortType, pbstrInternalLocalAddress, plInternalLocalPort, pbstrExternalLocalAddress, plExternalLocalPort))
    fun GetMapping(bstrRemoteAddress: CValuesRef<*>?, enPortType: Int, pbstrInternalLocalAddress: CValuesRef<*>?, plInternalLocalPort: CValuesRef<*>?, pbstrExternalLocalAddress: CValuesRef<*>?, plExternalLocalPort: CValuesRef<*>?): Int = memScoped { GetMapping(bstrRemoteAddress?.getPointer(this), enPortType, pbstrInternalLocalAddress?.getPointer(this), plInternalLocalPort?.getPointer(this), pbstrExternalLocalAddress?.getPointer(this), plExternalLocalPort?.getPointer(this)) }
    fun UpdateRemoteAddress(bstrRemoteAddress: CPointer<*>?, bstrInternalLocalAddress: CPointer<*>?, lInternalLocalPort: Int, bstrExternalLocalAddress: CPointer<*>?, lExternalLocalPort: Int): Int = checkHresult(abiIRTCPortManager_4(ptr, bstrRemoteAddress, bstrInternalLocalAddress, lInternalLocalPort, bstrExternalLocalAddress, lExternalLocalPort))
    fun UpdateRemoteAddress(bstrRemoteAddress: CValuesRef<*>?, bstrInternalLocalAddress: CValuesRef<*>?, lInternalLocalPort: Int, bstrExternalLocalAddress: CValuesRef<*>?, lExternalLocalPort: Int): Int = memScoped { UpdateRemoteAddress(bstrRemoteAddress?.getPointer(this), bstrInternalLocalAddress?.getPointer(this), lInternalLocalPort, bstrExternalLocalAddress?.getPointer(this), lExternalLocalPort) }
    fun ReleaseMapping(bstrInternalLocalAddress: CPointer<*>?, lInternalLocalPort: Int, bstrExternalLocalAddress: CPointer<*>?, lExternalLocalAddress: Int): Int = checkHresult(abiIRTCPortManager_5(ptr, bstrInternalLocalAddress, lInternalLocalPort, bstrExternalLocalAddress, lExternalLocalAddress))
    fun ReleaseMapping(bstrInternalLocalAddress: CValuesRef<*>?, lInternalLocalPort: Int, bstrExternalLocalAddress: CValuesRef<*>?, lExternalLocalAddress: Int): Int = memScoped { ReleaseMapping(bstrInternalLocalAddress?.getPointer(this), lInternalLocalPort, bstrExternalLocalAddress?.getPointer(this), lExternalLocalAddress) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda77c14bu, 0x6208u, 0x43cau, 0x8ddf5b60a0a69facuL)
    }
}

interface IRTCPortManagerImpl {
    fun GetMapping(bstrRemoteAddress: COpaquePointer?, enPortType: Int, pbstrInternalLocalAddress: COpaquePointer?, plInternalLocalPort: COpaquePointer?, pbstrExternalLocalAddress: COpaquePointer?, plExternalLocalPort: COpaquePointer?): Int
    fun UpdateRemoteAddress(bstrRemoteAddress: COpaquePointer?, bstrInternalLocalAddress: COpaquePointer?, lInternalLocalPort: Int, bstrExternalLocalAddress: COpaquePointer?, lExternalLocalPort: Int): Int
    fun ReleaseMapping(bstrInternalLocalAddress: COpaquePointer?, lInternalLocalPort: Int, bstrExternalLocalAddress: COpaquePointer?, lExternalLocalAddress: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda77c14bu, 0x6208u, 0x43cau, 0x8ddf5b60a0a69facuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda77c14bu, 0x6208u, 0x43cau, 0x8ddf5b60a0a69facuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IRTCPortManagerImpl).GetMapping(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IRTCPortManagerImpl).UpdateRemoteAddress(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IRTCPortManagerImpl).ReleaseMapping(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRTCPresenceContact_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceContact_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IRTCPresenceContact(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_PresentityURI(pbstrPresentityURI: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_3(ptr, pbstrPresentityURI))
    fun get_PresentityURI(pbstrPresentityURI: CValuesRef<*>?): Int = memScoped { get_PresentityURI(pbstrPresentityURI?.getPointer(this)) }
    fun put_PresentityURI(bstrPresentityURI: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_4(ptr, bstrPresentityURI))
    fun put_PresentityURI(bstrPresentityURI: CValuesRef<*>?): Int = memScoped { put_PresentityURI(bstrPresentityURI?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_5(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_6(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Data(pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_7(ptr, pbstrData))
    fun get_Data(pbstrData: CValuesRef<*>?): Int = memScoped { get_Data(pbstrData?.getPointer(this)) }
    fun put_Data(bstrData: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_8(ptr, bstrData))
    fun put_Data(bstrData: CValuesRef<*>?): Int = memScoped { put_Data(bstrData?.getPointer(this)) }
    fun get_Persistent(pfPersistent: CPointer<*>?): Int = checkHresult(abiIRTCPresenceContact_9(ptr, pfPersistent))
    fun get_Persistent(pfPersistent: CValuesRef<*>?): Int = memScoped { get_Persistent(pfPersistent?.getPointer(this)) }
    fun put_Persistent(fPersistent: Short): Int = checkHresult(abiIRTCPresenceContact_10(ptr, fPersistent))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)
    }
}

interface IRTCPresenceContactImpl {
    fun get_PresentityURI(pbstrPresentityURI: COpaquePointer?): Int
    fun put_PresentityURI(bstrPresentityURI: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Data(pbstrData: COpaquePointer?): Int
    fun put_Data(bstrData: COpaquePointer?): Int
    fun get_Persistent(pfPersistent: COpaquePointer?): Int
    fun put_Persistent(fPersistent: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).get_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).put_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceContactImpl).get_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCPresenceContactImpl).put_Persistent(a0) } },
            ))
        }
    }
}

private fun abiIRTCPresenceDataEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceDataEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceDataEvent_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRTCPresenceDataEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDataEvent_7(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDataEvent_8(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }
    fun GetPresenceData(pbstrNamespace: CPointer<*>?, pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDataEvent_9(ptr, pbstrNamespace, pbstrData))
    fun GetPresenceData(pbstrNamespace: CValuesRef<*>?, pbstrData: CValuesRef<*>?): Int = memScoped { GetPresenceData(pbstrNamespace?.getPointer(this), pbstrData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38f0e78cu, 0x8b87u, 0x4c04u, 0xa82daedd83c909bbuL)
    }
}

interface IRTCPresenceDataEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int
    fun GetPresenceData(pbstrNamespace: COpaquePointer?, pbstrData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38f0e78cu, 0x8b87u, 0x4c04u, 0xa82daedd83c909bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38f0e78cu, 0x8b87u, 0x4c04u, 0xa82daedd83c909bbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).get_StatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDataEventImpl).GetPresenceData(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCPresenceDevice_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceDevice_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceDevice_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCPresenceDevice_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRTCPresenceDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Status(penStatus: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDevice_3(ptr, penStatus))
    fun get_Status(penStatus: CValuesRef<*>?): Int = memScoped { get_Status(penStatus?.getPointer(this)) }
    fun get_Notes(pbstrNotes: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDevice_4(ptr, pbstrNotes))
    fun get_Notes(pbstrNotes: CValuesRef<*>?): Int = memScoped { get_Notes(pbstrNotes?.getPointer(this)) }
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDevice_5(ptr, enProperty, pbstrProperty))
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: CValuesRef<*>?): Int = memScoped { get_PresenceProperty(enProperty, pbstrProperty?.getPointer(this)) }
    fun GetPresenceData(pbstrNamespace: CPointer<*>?, pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCPresenceDevice_6(ptr, pbstrNamespace, pbstrData))
    fun GetPresenceData(pbstrNamespace: CValuesRef<*>?, pbstrData: CValuesRef<*>?): Int = memScoped { GetPresenceData(pbstrNamespace?.getPointer(this), pbstrData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc6a90ddu, 0xad9au, 0x48dau, 0x9b0c2515e38521aduL)
    }
}

interface IRTCPresenceDeviceImpl {
    fun get_Status(penStatus: COpaquePointer?): Int
    fun get_Notes(pbstrNotes: COpaquePointer?): Int
    fun get_PresenceProperty(enProperty: Int, pbstrProperty: COpaquePointer?): Int
    fun GetPresenceData(pbstrNamespace: COpaquePointer?, pbstrData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc6a90ddu, 0xad9au, 0x48dau, 0x9b0c2515e38521aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc6a90ddu, 0xad9au, 0x48dau, 0x9b0c2515e38521aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDeviceImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDeviceImpl).get_Notes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDeviceImpl).get_PresenceProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCPresenceDeviceImpl).GetPresenceData(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCPresencePropertyEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresencePropertyEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresencePropertyEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresencePropertyEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCPresencePropertyEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCPresencePropertyEvent_7(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCPresencePropertyEvent_8(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }
    fun get_PresenceProperty(penPresProp: CPointer<*>?): Int = checkHresult(abiIRTCPresencePropertyEvent_9(ptr, penPresProp))
    fun get_PresenceProperty(penPresProp: CValuesRef<*>?): Int = memScoped { get_PresenceProperty(penPresProp?.getPointer(this)) }
    fun get_Value(pbstrValue: CPointer<*>?): Int = checkHresult(abiIRTCPresencePropertyEvent_10(ptr, pbstrValue))
    fun get_Value(pbstrValue: CValuesRef<*>?): Int = memScoped { get_Value(pbstrValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf777f570u, 0xa820u, 0x49d5u, 0x86bde099493f1518uL)
    }
}

interface IRTCPresencePropertyEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int
    fun get_PresenceProperty(penPresProp: COpaquePointer?): Int
    fun get_Value(pbstrValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf777f570u, 0xa820u, 0x49d5u, 0x86bde099493f1518uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf777f570u, 0xa820u, 0x49d5u, 0x86bde099493f1518uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).get_StatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).get_PresenceProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresencePropertyEventImpl).get_Value(a0) } },
            ))
        }
    }
}

private fun abiIRTCPresenceStatusEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceStatusEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCPresenceStatusEvent_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRTCPresenceStatusEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCPresenceStatusEvent_7(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCPresenceStatusEvent_8(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }
    fun GetLocalPresenceInfo(penStatus: CPointer<*>?, pbstrNotes: CPointer<*>?): Int = checkHresult(abiIRTCPresenceStatusEvent_9(ptr, penStatus, pbstrNotes))
    fun GetLocalPresenceInfo(penStatus: CValuesRef<*>?, pbstrNotes: CValuesRef<*>?): Int = memScoped { GetLocalPresenceInfo(penStatus?.getPointer(this), pbstrNotes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78673f32u, 0x4a0fu, 0x462cu, 0x89aaee7706707678uL)
    }
}

interface IRTCPresenceStatusEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int
    fun GetLocalPresenceInfo(penStatus: COpaquePointer?, pbstrNotes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78673f32u, 0x4a0fu, 0x462cu, 0x89aaee7706707678uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x78673f32u, 0x4a0fu, 0x462cu, 0x89aaee7706707678uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).get_StatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCPresenceStatusEventImpl).GetLocalPresenceInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCProfile_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRTCProfile_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCProfile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Key(pbstrKey: CPointer<*>?): Int = checkHresult(abiIRTCProfile_3(ptr, pbstrKey))
    fun get_Key(pbstrKey: CValuesRef<*>?): Int = memScoped { get_Key(pbstrKey?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIRTCProfile_4(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_XML(pbstrXML: CPointer<*>?): Int = checkHresult(abiIRTCProfile_5(ptr, pbstrXML))
    fun get_XML(pbstrXML: CValuesRef<*>?): Int = memScoped { get_XML(pbstrXML?.getPointer(this)) }
    fun get_ProviderName(pbstrName: CPointer<*>?): Int = checkHresult(abiIRTCProfile_6(ptr, pbstrName))
    fun get_ProviderName(pbstrName: CValuesRef<*>?): Int = memScoped { get_ProviderName(pbstrName?.getPointer(this)) }
    fun get_ProviderURI(enURI: Int, pbstrURI: CPointer<*>?): Int = checkHresult(abiIRTCProfile_7(ptr, enURI, pbstrURI))
    fun get_ProviderURI(enURI: Int, pbstrURI: CValuesRef<*>?): Int = memScoped { get_ProviderURI(enURI, pbstrURI?.getPointer(this)) }
    fun get_ProviderData(pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCProfile_8(ptr, pbstrData))
    fun get_ProviderData(pbstrData: CValuesRef<*>?): Int = memScoped { get_ProviderData(pbstrData?.getPointer(this)) }
    fun get_ClientName(pbstrName: CPointer<*>?): Int = checkHresult(abiIRTCProfile_9(ptr, pbstrName))
    fun get_ClientName(pbstrName: CValuesRef<*>?): Int = memScoped { get_ClientName(pbstrName?.getPointer(this)) }
    fun get_ClientBanner(pfBanner: CPointer<*>?): Int = checkHresult(abiIRTCProfile_10(ptr, pfBanner))
    fun get_ClientBanner(pfBanner: CValuesRef<*>?): Int = memScoped { get_ClientBanner(pfBanner?.getPointer(this)) }
    fun get_ClientMinVer(pbstrMinVer: CPointer<*>?): Int = checkHresult(abiIRTCProfile_11(ptr, pbstrMinVer))
    fun get_ClientMinVer(pbstrMinVer: CValuesRef<*>?): Int = memScoped { get_ClientMinVer(pbstrMinVer?.getPointer(this)) }
    fun get_ClientCurVer(pbstrCurVer: CPointer<*>?): Int = checkHresult(abiIRTCProfile_12(ptr, pbstrCurVer))
    fun get_ClientCurVer(pbstrCurVer: CValuesRef<*>?): Int = memScoped { get_ClientCurVer(pbstrCurVer?.getPointer(this)) }
    fun get_ClientUpdateURI(pbstrUpdateURI: CPointer<*>?): Int = checkHresult(abiIRTCProfile_13(ptr, pbstrUpdateURI))
    fun get_ClientUpdateURI(pbstrUpdateURI: CValuesRef<*>?): Int = memScoped { get_ClientUpdateURI(pbstrUpdateURI?.getPointer(this)) }
    fun get_ClientData(pbstrData: CPointer<*>?): Int = checkHresult(abiIRTCProfile_14(ptr, pbstrData))
    fun get_ClientData(pbstrData: CValuesRef<*>?): Int = memScoped { get_ClientData(pbstrData?.getPointer(this)) }
    fun get_UserURI(pbstrUserURI: CPointer<*>?): Int = checkHresult(abiIRTCProfile_15(ptr, pbstrUserURI))
    fun get_UserURI(pbstrUserURI: CValuesRef<*>?): Int = memScoped { get_UserURI(pbstrUserURI?.getPointer(this)) }
    fun get_UserName(pbstrUserName: CPointer<*>?): Int = checkHresult(abiIRTCProfile_16(ptr, pbstrUserName))
    fun get_UserName(pbstrUserName: CValuesRef<*>?): Int = memScoped { get_UserName(pbstrUserName?.getPointer(this)) }
    fun get_UserAccount(pbstrUserAccount: CPointer<*>?): Int = checkHresult(abiIRTCProfile_17(ptr, pbstrUserAccount))
    fun get_UserAccount(pbstrUserAccount: CValuesRef<*>?): Int = memScoped { get_UserAccount(pbstrUserAccount?.getPointer(this)) }
    fun SetCredentials(bstrUserURI: CPointer<*>?, bstrUserAccount: CPointer<*>?, bstrPassword: CPointer<*>?): Int = checkHresult(abiIRTCProfile_18(ptr, bstrUserURI, bstrUserAccount, bstrPassword))
    fun SetCredentials(bstrUserURI: CValuesRef<*>?, bstrUserAccount: CValuesRef<*>?, bstrPassword: CValuesRef<*>?): Int = memScoped { SetCredentials(bstrUserURI?.getPointer(this), bstrUserAccount?.getPointer(this), bstrPassword?.getPointer(this)) }
    fun get_SessionCapabilities(plSupportedSessions: CPointer<*>?): Int = checkHresult(abiIRTCProfile_19(ptr, plSupportedSessions))
    fun get_SessionCapabilities(plSupportedSessions: CValuesRef<*>?): Int = memScoped { get_SessionCapabilities(plSupportedSessions?.getPointer(this)) }
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCProfile_20(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd07eca9eu, 0x4062u, 0x4dd4u, 0x9e7d722a49ba7303uL)
    }
}

interface IRTCProfileImpl {
    fun get_Key(pbstrKey: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_XML(pbstrXML: COpaquePointer?): Int
    fun get_ProviderName(pbstrName: COpaquePointer?): Int
    fun get_ProviderURI(enURI: Int, pbstrURI: COpaquePointer?): Int
    fun get_ProviderData(pbstrData: COpaquePointer?): Int
    fun get_ClientName(pbstrName: COpaquePointer?): Int
    fun get_ClientBanner(pfBanner: COpaquePointer?): Int
    fun get_ClientMinVer(pbstrMinVer: COpaquePointer?): Int
    fun get_ClientCurVer(pbstrCurVer: COpaquePointer?): Int
    fun get_ClientUpdateURI(pbstrUpdateURI: COpaquePointer?): Int
    fun get_ClientData(pbstrData: COpaquePointer?): Int
    fun get_UserURI(pbstrUserURI: COpaquePointer?): Int
    fun get_UserName(pbstrUserName: COpaquePointer?): Int
    fun get_UserAccount(pbstrUserAccount: COpaquePointer?): Int
    fun SetCredentials(bstrUserURI: COpaquePointer?, bstrUserAccount: COpaquePointer?, bstrPassword: COpaquePointer?): Int
    fun get_SessionCapabilities(plSupportedSessions: COpaquePointer?): Int
    fun get_State(penState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd07eca9eu, 0x4062u, 0x4dd4u, 0x9e7d722a49ba7303uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd07eca9eu, 0x4062u, 0x4dd4u, 0x9e7d722a49ba7303uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_Key(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_XML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ProviderURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ProviderData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ClientBanner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ClientMinVer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ClientCurVer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ClientUpdateURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_ClientData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_UserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).SetCredentials(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_SessionCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileImpl).get_State(a0) } },
            ))
        }
    }
}

private fun abiIRTCProfile2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfile2_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRTCProfile2(ptr: COpaquePointer) : IRTCProfile(ptr) {
    fun get_Realm(pbstrRealm: CPointer<*>?): Int = checkHresult(abiIRTCProfile2_21(ptr, pbstrRealm))
    fun get_Realm(pbstrRealm: CValuesRef<*>?): Int = memScoped { get_Realm(pbstrRealm?.getPointer(this)) }
    fun put_Realm(bstrRealm: CPointer<*>?): Int = checkHresult(abiIRTCProfile2_22(ptr, bstrRealm))
    fun put_Realm(bstrRealm: CValuesRef<*>?): Int = memScoped { put_Realm(bstrRealm?.getPointer(this)) }
    fun get_AllowedAuth(plAllowedAuth: CPointer<*>?): Int = checkHresult(abiIRTCProfile2_23(ptr, plAllowedAuth))
    fun get_AllowedAuth(plAllowedAuth: CValuesRef<*>?): Int = memScoped { get_AllowedAuth(plAllowedAuth?.getPointer(this)) }
    fun put_AllowedAuth(lAllowedAuth: Int): Int = checkHresult(abiIRTCProfile2_24(ptr, lAllowedAuth))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b81f84eu, 0xbdc7u, 0x4184u, 0x91543cb2dd7917fbuL)
    }
}

interface IRTCProfile2Impl : IRTCProfileImpl {
    fun get_Realm(pbstrRealm: COpaquePointer?): Int
    fun put_Realm(bstrRealm: COpaquePointer?): Int
    fun get_AllowedAuth(plAllowedAuth: COpaquePointer?): Int
    fun put_AllowedAuth(lAllowedAuth: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b81f84eu, 0xbdc7u, 0x4184u, 0x91543cb2dd7917fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b81f84eu, 0xbdc7u, 0x4184u, 0x91543cb2dd7917fbuL), guidOf(0xd07eca9eu, 0x4062u, 0x4dd4u, 0x9e7d722a49ba7303uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_Key(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_XML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ProviderName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ProviderURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ProviderData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ClientName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ClientBanner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ClientMinVer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ClientCurVer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ClientUpdateURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_ClientData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_UserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).SetCredentials(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_SessionCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_Realm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).put_Realm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfile2Impl).get_AllowedAuth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCProfile2Impl).put_AllowedAuth(a0) } },
            ))
        }
    }
}

private fun abiIRTCProfileEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfileEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCProfileEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCProfileEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCProfileEvent_7(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun get_Cookie(plCookie: CPointer<*>?): Int = checkHresult(abiIRTCProfileEvent_8(ptr, plCookie))
    fun get_Cookie(plCookie: CValuesRef<*>?): Int = memScoped { get_Cookie(plCookie?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCProfileEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6d5ab3bu, 0x770eu, 0x43e8u, 0x800a79b062395fcauL)
    }
}

interface IRTCProfileEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun get_Cookie(plCookie: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6d5ab3bu, 0x770eu, 0x43e8u, 0x800a79b062395fcauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6d5ab3bu, 0x770eu, 0x43e8u, 0x800a79b062395fcauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).get_Cookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEventImpl).get_StatusCode(a0) } },
            ))
        }
    }
}

private fun abiIRTCProfileEvent2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCProfileEvent2(ptr: COpaquePointer) : IRTCProfileEvent(ptr) {
    fun get_EventType(pEventType: CPointer<*>?): Int = checkHresult(abiIRTCProfileEvent2_10(ptr, pEventType))
    fun get_EventType(pEventType: CValuesRef<*>?): Int = memScoped { get_EventType(pEventType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62e56edcu, 0x3fau, 0x4121u, 0x94fb23493fd0ae64uL)
    }
}

interface IRTCProfileEvent2Impl : IRTCProfileEventImpl {
    fun get_EventType(pEventType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62e56edcu, 0x3fau, 0x4121u, 0x94fb23493fd0ae64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62e56edcu, 0x3fau, 0x4121u, 0x94fb23493fd0ae64uL), guidOf(0xd6d5ab3bu, 0x770eu, 0x43e8u, 0x800a79b062395fcauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).get_Cookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCProfileEvent2Impl).get_EventType(a0) } },
            ))
        }
    }
}

private fun abiIRTCReInviteEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCReInviteEvent_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCReInviteEvent_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCReInviteEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCReInviteEvent_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRTCReInviteEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession2: CPointer<*>?): Int = checkHresult(abiIRTCReInviteEvent_7(ptr, ppSession2))
    fun get_Session(ppSession2: CValuesRef<*>?): Int = memScoped { get_Session(ppSession2?.getPointer(this)) }
    fun Accept(bstrContentType: CPointer<*>?, bstrSessionDescription: CPointer<*>?): Int = checkHresult(abiIRTCReInviteEvent_8(ptr, bstrContentType, bstrSessionDescription))
    fun Accept(bstrContentType: CValuesRef<*>?, bstrSessionDescription: CValuesRef<*>?): Int = memScoped { Accept(bstrContentType?.getPointer(this), bstrSessionDescription?.getPointer(this)) }
    fun Reject(): Int = checkHresult(abiIRTCReInviteEvent_9(ptr))
    fun get_State(pState: CPointer<*>?): Int = checkHresult(abiIRTCReInviteEvent_10(ptr, pState))
    fun get_State(pState: CValuesRef<*>?): Int = memScoped { get_State(pState?.getPointer(this)) }
    fun GetRemoteSessionDescription(pbstrContentType: CPointer<*>?, pbstrSessionDescription: CPointer<*>?): Int = checkHresult(abiIRTCReInviteEvent_11(ptr, pbstrContentType, pbstrSessionDescription))
    fun GetRemoteSessionDescription(pbstrContentType: CValuesRef<*>?, pbstrSessionDescription: CValuesRef<*>?): Int = memScoped { GetRemoteSessionDescription(pbstrContentType?.getPointer(this), pbstrSessionDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11558d84u, 0x204cu, 0x43e7u, 0x99b02034e9417f7duL)
    }
}

interface IRTCReInviteEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession2: COpaquePointer?): Int
    fun Accept(bstrContentType: COpaquePointer?, bstrSessionDescription: COpaquePointer?): Int
    fun Reject(): Int
    fun get_State(pState: COpaquePointer?): Int
    fun GetRemoteSessionDescription(pbstrContentType: COpaquePointer?, pbstrSessionDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11558d84u, 0x204cu, 0x43e7u, 0x99b02034e9417f7duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11558d84u, 0x204cu, 0x43e7u, 0x99b02034e9417f7duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).Accept(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).Reject() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCReInviteEventImpl).GetRemoteSessionDescription(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCRegistrationStateChangeEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCRegistrationStateChangeEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCRegistrationStateChangeEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCRegistrationStateChangeEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCRegistrationStateChangeEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCRegistrationStateChangeEvent_7(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCRegistrationStateChangeEvent_8(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCRegistrationStateChangeEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCRegistrationStateChangeEvent_10(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62d0991bu, 0x50abu, 0x4f02u, 0xb948ca94f26f8f95uL)
    }
}

interface IRTCRegistrationStateChangeEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun get_State(penState: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62d0991bu, 0x50abu, 0x4f02u, 0xb948ca94f26f8f95uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62d0991bu, 0x50abu, 0x4f02u, 0xb948ca94f26f8f95uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRegistrationStateChangeEventImpl).get_StatusText(a0) } },
            ))
        }
    }
}

private fun abiIRTCRoamingEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCRoamingEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCRoamingEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCRoamingEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCRoamingEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_EventType(pEventType: CPointer<*>?): Int = checkHresult(abiIRTCRoamingEvent_7(ptr, pEventType))
    fun get_EventType(pEventType: CValuesRef<*>?): Int = memScoped { get_EventType(pEventType?.getPointer(this)) }
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCRoamingEvent_8(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCRoamingEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCRoamingEvent_10(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79960a6bu, 0xcb1u, 0x4dc8u, 0xa8057318e99902e8uL)
    }
}

interface IRTCRoamingEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_EventType(pEventType: COpaquePointer?): Int
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79960a6bu, 0xcb1u, 0x4dc8u, 0xa8057318e99902e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79960a6bu, 0xcb1u, 0x4dc8u, 0xa8057318e99902e8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCRoamingEventImpl).get_StatusText(a0) } },
            ))
        }
    }
}

private fun abiIRTCSession_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCSession_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRTCSession_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3)

private fun abiIRTCSession_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRTCSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSession_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCSession_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIRTCSession_19(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCSession_20(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCSession_21(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCSession_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRTCSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Client(ppClient: CPointer<*>?): Int = checkHresult(abiIRTCSession_3(ptr, ppClient))
    fun get_Client(ppClient: CValuesRef<*>?): Int = memScoped { get_Client(ppClient?.getPointer(this)) }
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCSession_4(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }
    fun get_Type(penType: CPointer<*>?): Int = checkHresult(abiIRTCSession_5(ptr, penType))
    fun get_Type(penType: CValuesRef<*>?): Int = memScoped { get_Type(penType?.getPointer(this)) }
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCSession_6(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun get_Participants(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCSession_7(ptr, ppCollection))
    fun get_Participants(ppCollection: CValuesRef<*>?): Int = memScoped { get_Participants(ppCollection?.getPointer(this)) }
    fun Answer(): Int = checkHresult(abiIRTCSession_8(ptr))
    fun Terminate(enReason: Int): Int = checkHresult(abiIRTCSession_9(ptr, enReason))
    fun Redirect(enType: Int, bstrLocalPhoneURI: CPointer<*>?, pProfile: CPointer<*>?, lFlags: Int): Int = checkHresult(abiIRTCSession_10(ptr, enType, bstrLocalPhoneURI, pProfile, lFlags))
    fun Redirect(enType: Int, bstrLocalPhoneURI: CValuesRef<*>?, pProfile: CValuesRef<*>?, lFlags: Int): Int = memScoped { Redirect(enType, bstrLocalPhoneURI?.getPointer(this), pProfile?.getPointer(this), lFlags) }
    fun AddParticipant(bstrAddress: CPointer<*>?, bstrName: CPointer<*>?, ppParticipant: CPointer<*>?): Int = checkHresult(abiIRTCSession_11(ptr, bstrAddress, bstrName, ppParticipant))
    fun AddParticipant(bstrAddress: CValuesRef<*>?, bstrName: CValuesRef<*>?, ppParticipant: CValuesRef<*>?): Int = memScoped { AddParticipant(bstrAddress?.getPointer(this), bstrName?.getPointer(this), ppParticipant?.getPointer(this)) }
    fun RemoveParticipant(pParticipant: CPointer<*>?): Int = checkHresult(abiIRTCSession_12(ptr, pParticipant))
    fun RemoveParticipant(pParticipant: CValuesRef<*>?): Int = memScoped { RemoveParticipant(pParticipant?.getPointer(this)) }
    fun EnumerateParticipants(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCSession_13(ptr, ppEnum))
    fun EnumerateParticipants(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateParticipants(ppEnum?.getPointer(this)) }
    fun get_CanAddParticipants(pfCanAdd: CPointer<*>?): Int = checkHresult(abiIRTCSession_14(ptr, pfCanAdd))
    fun get_CanAddParticipants(pfCanAdd: CValuesRef<*>?): Int = memScoped { get_CanAddParticipants(pfCanAdd?.getPointer(this)) }
    fun get_RedirectedUserURI(pbstrUserURI: CPointer<*>?): Int = checkHresult(abiIRTCSession_15(ptr, pbstrUserURI))
    fun get_RedirectedUserURI(pbstrUserURI: CValuesRef<*>?): Int = memScoped { get_RedirectedUserURI(pbstrUserURI?.getPointer(this)) }
    fun get_RedirectedUserName(pbstrUserName: CPointer<*>?): Int = checkHresult(abiIRTCSession_16(ptr, pbstrUserName))
    fun get_RedirectedUserName(pbstrUserName: CValuesRef<*>?): Int = memScoped { get_RedirectedUserName(pbstrUserName?.getPointer(this)) }
    fun NextRedirectedUser(): Int = checkHresult(abiIRTCSession_17(ptr))
    fun SendMessage(bstrMessageHeader: CPointer<*>?, bstrMessage: CPointer<*>?, lCookie: Long): Int = checkHresult(abiIRTCSession_18(ptr, bstrMessageHeader, bstrMessage, lCookie))
    fun SendMessage(bstrMessageHeader: CValuesRef<*>?, bstrMessage: CValuesRef<*>?, lCookie: Long): Int = memScoped { SendMessage(bstrMessageHeader?.getPointer(this), bstrMessage?.getPointer(this), lCookie) }
    fun SendMessageStatus(enUserStatus: Int, lCookie: Long): Int = checkHresult(abiIRTCSession_19(ptr, enUserStatus, lCookie))
    fun AddStream(lMediaType: Int, lCookie: Long): Int = checkHresult(abiIRTCSession_20(ptr, lMediaType, lCookie))
    fun RemoveStream(lMediaType: Int, lCookie: Long): Int = checkHresult(abiIRTCSession_21(ptr, lMediaType, lCookie))
    fun put_EncryptionKey(lMediaType: Int, EncryptionKey: CPointer<*>?): Int = checkHresult(abiIRTCSession_22(ptr, lMediaType, EncryptionKey))
    fun put_EncryptionKey(lMediaType: Int, EncryptionKey: CValuesRef<*>?): Int = memScoped { put_EncryptionKey(lMediaType, EncryptionKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x387c8086u, 0x99beu, 0x42fbu, 0x99737c0fc0ca9fa8uL)
    }
}

interface IRTCSessionImpl {
    fun get_Client(ppClient: COpaquePointer?): Int
    fun get_State(penState: COpaquePointer?): Int
    fun get_Type(penType: COpaquePointer?): Int
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun get_Participants(ppCollection: COpaquePointer?): Int
    fun Answer(): Int
    fun Terminate(enReason: Int): Int
    fun Redirect(enType: Int, bstrLocalPhoneURI: COpaquePointer?, pProfile: COpaquePointer?, lFlags: Int): Int
    fun AddParticipant(bstrAddress: COpaquePointer?, bstrName: COpaquePointer?, ppParticipant: COpaquePointer?): Int
    fun RemoveParticipant(pParticipant: COpaquePointer?): Int
    fun EnumerateParticipants(ppEnum: COpaquePointer?): Int
    fun get_CanAddParticipants(pfCanAdd: COpaquePointer?): Int
    fun get_RedirectedUserURI(pbstrUserURI: COpaquePointer?): Int
    fun get_RedirectedUserName(pbstrUserName: COpaquePointer?): Int
    fun NextRedirectedUser(): Int
    fun SendMessage(bstrMessageHeader: COpaquePointer?, bstrMessage: COpaquePointer?, lCookie: Long): Int
    fun SendMessageStatus(enUserStatus: Int, lCookie: Long): Int
    fun AddStream(lMediaType: Int, lCookie: Long): Int
    fun RemoveStream(lMediaType: Int, lCookie: Long): Int
    fun put_EncryptionKey(lMediaType: Int, EncryptionKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x387c8086u, 0x99beu, 0x42fbu, 0x99737c0fc0ca9fa8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x387c8086u, 0x99beu, 0x42fbu, 0x99737c0fc0ca9fa8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_Client(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_Participants(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).Answer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCSessionImpl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IRTCSessionImpl).Redirect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).AddParticipant(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).RemoveParticipant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).EnumerateParticipants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_CanAddParticipants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_RedirectedUserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).get_RedirectedUserName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).NextRedirectedUser() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IRTCSessionImpl).SendMessage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long -> implemented(self) { (it as IRTCSessionImpl).SendMessageStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long -> implemented(self) { (it as IRTCSessionImpl).AddStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long -> implemented(self) { (it as IRTCSessionImpl).RemoveStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCSessionImpl).put_EncryptionKey(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCSession2_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIRTCSession2_24(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCSession2_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCSession2_26(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCSession2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCSession2_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IRTCSession2(ptr: COpaquePointer) : IRTCSession(ptr) {
    fun SendInfo(bstrInfoHeader: CPointer<*>?, bstrInfo: CPointer<*>?, lCookie: Long): Int = checkHresult(abiIRTCSession2_23(ptr, bstrInfoHeader, bstrInfo, lCookie))
    fun SendInfo(bstrInfoHeader: CValuesRef<*>?, bstrInfo: CValuesRef<*>?, lCookie: Long): Int = memScoped { SendInfo(bstrInfoHeader?.getPointer(this), bstrInfo?.getPointer(this), lCookie) }
    fun put_PreferredSecurityLevel(enSecurityType: Int, enSecurityLevel: Int): Int = checkHresult(abiIRTCSession2_24(ptr, enSecurityType, enSecurityLevel))
    fun get_PreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CPointer<*>?): Int = checkHresult(abiIRTCSession2_25(ptr, enSecurityType, penSecurityLevel))
    fun get_PreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CValuesRef<*>?): Int = memScoped { get_PreferredSecurityLevel(enSecurityType, penSecurityLevel?.getPointer(this)) }
    fun IsSecurityEnabled(enSecurityType: Int, pfSecurityEnabled: CPointer<*>?): Int = checkHresult(abiIRTCSession2_26(ptr, enSecurityType, pfSecurityEnabled))
    fun IsSecurityEnabled(enSecurityType: Int, pfSecurityEnabled: CValuesRef<*>?): Int = memScoped { IsSecurityEnabled(enSecurityType, pfSecurityEnabled?.getPointer(this)) }
    fun AnswerWithSessionDescription(bstrContentType: CPointer<*>?, bstrSessionDescription: CPointer<*>?): Int = checkHresult(abiIRTCSession2_27(ptr, bstrContentType, bstrSessionDescription))
    fun AnswerWithSessionDescription(bstrContentType: CValuesRef<*>?, bstrSessionDescription: CValuesRef<*>?): Int = memScoped { AnswerWithSessionDescription(bstrContentType?.getPointer(this), bstrSessionDescription?.getPointer(this)) }
    fun ReInviteWithSessionDescription(bstrContentType: CPointer<*>?, bstrSessionDescription: CPointer<*>?, lCookie: Long): Int = checkHresult(abiIRTCSession2_28(ptr, bstrContentType, bstrSessionDescription, lCookie))
    fun ReInviteWithSessionDescription(bstrContentType: CValuesRef<*>?, bstrSessionDescription: CValuesRef<*>?, lCookie: Long): Int = memScoped { ReInviteWithSessionDescription(bstrContentType?.getPointer(this), bstrSessionDescription?.getPointer(this), lCookie) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d7cdfcu, 0xb007u, 0x484cu, 0x99d286a8a820991duL)
    }
}

interface IRTCSession2Impl : IRTCSessionImpl {
    fun SendInfo(bstrInfoHeader: COpaquePointer?, bstrInfo: COpaquePointer?, lCookie: Long): Int
    fun put_PreferredSecurityLevel(enSecurityType: Int, enSecurityLevel: Int): Int
    fun get_PreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: COpaquePointer?): Int
    fun IsSecurityEnabled(enSecurityType: Int, pfSecurityEnabled: COpaquePointer?): Int
    fun AnswerWithSessionDescription(bstrContentType: COpaquePointer?, bstrSessionDescription: COpaquePointer?): Int
    fun ReInviteWithSessionDescription(bstrContentType: COpaquePointer?, bstrSessionDescription: COpaquePointer?, lCookie: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17d7cdfcu, 0xb007u, 0x484cu, 0x99d286a8a820991duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17d7cdfcu, 0xb007u, 0x484cu, 0x99d286a8a820991duL), guidOf(0x387c8086u, 0x99beu, 0x42fbu, 0x99737c0fc0ca9fa8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_Client(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_Participants(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).Answer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCSession2Impl).Terminate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IRTCSession2Impl).Redirect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).AddParticipant(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).RemoveParticipant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).EnumerateParticipants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_CanAddParticipants(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_RedirectedUserURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_RedirectedUserName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).NextRedirectedUser() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IRTCSession2Impl).SendMessage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long -> implemented(self) { (it as IRTCSession2Impl).SendMessageStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long -> implemented(self) { (it as IRTCSession2Impl).AddStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long -> implemented(self) { (it as IRTCSession2Impl).RemoveStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).put_EncryptionKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IRTCSession2Impl).SendInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCSession2Impl).put_PreferredSecurityLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).get_PreferredSecurityLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).IsSecurityEnabled(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCSession2Impl).AnswerWithSessionDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IRTCSession2Impl).ReInviteWithSessionDescription(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRTCSessionCallControl_3(self: COpaquePointer?, a0: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRTCSessionCallControl_4(self: COpaquePointer?, a0: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRTCSessionCallControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionCallControl_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCSessionCallControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionCallControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionCallControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionCallControl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionCallControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCSessionCallControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Hold(lCookie: Long): Int = checkHresult(abiIRTCSessionCallControl_3(ptr, lCookie))
    fun UnHold(lCookie: Long): Int = checkHresult(abiIRTCSessionCallControl_4(ptr, lCookie))
    fun Forward(bstrForwardToURI: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_5(ptr, bstrForwardToURI))
    fun Forward(bstrForwardToURI: CValuesRef<*>?): Int = memScoped { Forward(bstrForwardToURI?.getPointer(this)) }
    fun Refer(bstrReferToURI: CPointer<*>?, bstrReferCookie: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_6(ptr, bstrReferToURI, bstrReferCookie))
    fun Refer(bstrReferToURI: CValuesRef<*>?, bstrReferCookie: CValuesRef<*>?): Int = memScoped { Refer(bstrReferToURI?.getPointer(this), bstrReferCookie?.getPointer(this)) }
    fun put_ReferredByURI(bstrReferredByURI: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_7(ptr, bstrReferredByURI))
    fun put_ReferredByURI(bstrReferredByURI: CValuesRef<*>?): Int = memScoped { put_ReferredByURI(bstrReferredByURI?.getPointer(this)) }
    fun get_ReferredByURI(pbstrReferredByURI: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_8(ptr, pbstrReferredByURI))
    fun get_ReferredByURI(pbstrReferredByURI: CValuesRef<*>?): Int = memScoped { get_ReferredByURI(pbstrReferredByURI?.getPointer(this)) }
    fun put_ReferCookie(bstrReferCookie: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_9(ptr, bstrReferCookie))
    fun put_ReferCookie(bstrReferCookie: CValuesRef<*>?): Int = memScoped { put_ReferCookie(bstrReferCookie?.getPointer(this)) }
    fun get_ReferCookie(pbstrReferCookie: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_10(ptr, pbstrReferCookie))
    fun get_ReferCookie(pbstrReferCookie: CValuesRef<*>?): Int = memScoped { get_ReferCookie(pbstrReferCookie?.getPointer(this)) }
    fun get_IsReferred(pfIsReferred: CPointer<*>?): Int = checkHresult(abiIRTCSessionCallControl_11(ptr, pfIsReferred))
    fun get_IsReferred(pfIsReferred: CValuesRef<*>?): Int = memScoped { get_IsReferred(pfIsReferred?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9a50d94u, 0x190bu, 0x4f82u, 0x95303b8ebf60758auL)
    }
}

interface IRTCSessionCallControlImpl {
    fun Hold(lCookie: Long): Int
    fun UnHold(lCookie: Long): Int
    fun Forward(bstrForwardToURI: COpaquePointer?): Int
    fun Refer(bstrReferToURI: COpaquePointer?, bstrReferCookie: COpaquePointer?): Int
    fun put_ReferredByURI(bstrReferredByURI: COpaquePointer?): Int
    fun get_ReferredByURI(pbstrReferredByURI: COpaquePointer?): Int
    fun put_ReferCookie(bstrReferCookie: COpaquePointer?): Int
    fun get_ReferCookie(pbstrReferCookie: COpaquePointer?): Int
    fun get_IsReferred(pfIsReferred: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9a50d94u, 0x190bu, 0x4f82u, 0x95303b8ebf60758auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe9a50d94u, 0x190bu, 0x4f82u, 0x95303b8ebf60758auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IRTCSessionCallControlImpl).Hold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IRTCSessionCallControlImpl).UnHold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).Forward(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).Refer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).put_ReferredByURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).get_ReferredByURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).put_ReferCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).get_ReferCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionCallControlImpl).get_IsReferred(a0) } },
            ))
        }
    }
}

private fun abiIRTCSessionDescriptionManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IRTCSessionDescriptionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EvaluateSessionDescription(bstrContentType: CPointer<*>?, bstrSessionDescription: CPointer<*>?, pfApplicationSession: CPointer<*>?): Int = checkHresult(abiIRTCSessionDescriptionManager_3(ptr, bstrContentType, bstrSessionDescription, pfApplicationSession))
    fun EvaluateSessionDescription(bstrContentType: CValuesRef<*>?, bstrSessionDescription: CValuesRef<*>?, pfApplicationSession: CValuesRef<*>?): Int = memScoped { EvaluateSessionDescription(bstrContentType?.getPointer(this), bstrSessionDescription?.getPointer(this), pfApplicationSession?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba7f518eu, 0xd336u, 0x4070u, 0x93a6865395c843f9uL)
    }
}

interface IRTCSessionDescriptionManagerImpl {
    fun EvaluateSessionDescription(bstrContentType: COpaquePointer?, bstrSessionDescription: COpaquePointer?, pfApplicationSession: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba7f518eu, 0xd336u, 0x4070u, 0x93a6865395c843f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xba7f518eu, 0xd336u, 0x4070u, 0x93a6865395c843f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionDescriptionManagerImpl).EvaluateSessionDescription(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRTCSessionOperationCompleteEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionOperationCompleteEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionOperationCompleteEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionOperationCompleteEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCSessionOperationCompleteEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCSessionOperationCompleteEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_Cookie(plCookie: CPointer<*>?): Int = checkHresult(abiIRTCSessionOperationCompleteEvent_8(ptr, plCookie))
    fun get_Cookie(plCookie: CValuesRef<*>?): Int = memScoped { get_Cookie(plCookie?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCSessionOperationCompleteEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCSessionOperationCompleteEvent_10(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6bff4c0u, 0xf7c8u, 0x4d3cu, 0x9a413550f78a95b0uL)
    }
}

interface IRTCSessionOperationCompleteEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_Cookie(plCookie: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6bff4c0u, 0xf7c8u, 0x4d3cu, 0x9a413550f78a95b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6bff4c0u, 0xf7c8u, 0x4d3cu, 0x9a413550f78a95b0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).get_Cookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEventImpl).get_StatusText(a0) } },
            ))
        }
    }
}

private fun abiIRTCSessionOperationCompleteEvent2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionOperationCompleteEvent2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRTCSessionOperationCompleteEvent2(ptr: COpaquePointer) : IRTCSessionOperationCompleteEvent(ptr) {
    fun get_Participant(ppParticipant: CPointer<*>?): Int = checkHresult(abiIRTCSessionOperationCompleteEvent2_11(ptr, ppParticipant))
    fun get_Participant(ppParticipant: CValuesRef<*>?): Int = memScoped { get_Participant(ppParticipant?.getPointer(this)) }
    fun GetRemoteSessionDescription(pbstrContentType: CPointer<*>?, pbstrSessionDescription: CPointer<*>?): Int = checkHresult(abiIRTCSessionOperationCompleteEvent2_12(ptr, pbstrContentType, pbstrSessionDescription))
    fun GetRemoteSessionDescription(pbstrContentType: CValuesRef<*>?, pbstrSessionDescription: CValuesRef<*>?): Int = memScoped { GetRemoteSessionDescription(pbstrContentType?.getPointer(this), pbstrSessionDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6fc2a9bu, 0xd5bcu, 0x4241u, 0xb4361b8460c13832uL)
    }
}

interface IRTCSessionOperationCompleteEvent2Impl : IRTCSessionOperationCompleteEventImpl {
    fun get_Participant(ppParticipant: COpaquePointer?): Int
    fun GetRemoteSessionDescription(pbstrContentType: COpaquePointer?, pbstrSessionDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6fc2a9bu, 0xd5bcu, 0x4241u, 0xb4361b8460c13832uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6fc2a9bu, 0xd5bcu, 0x4241u, 0xb4361b8460c13832uL), guidOf(0xa6bff4c0u, 0xf7c8u, 0x4d3cu, 0x9a413550f78a95b0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).get_Cookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).get_StatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).get_Participant(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCSessionOperationCompleteEvent2Impl).GetRemoteSessionDescription(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCSessionPortManagement_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCSessionPortManagement(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPortManager(pPortManager: CPointer<*>?): Int = checkHresult(abiIRTCSessionPortManagement_3(ptr, pPortManager))
    fun SetPortManager(pPortManager: CValuesRef<*>?): Int = memScoped { SetPortManager(pPortManager?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa072f1d6u, 0x286u, 0x4e1fu, 0x85f217a2948456ecuL)
    }
}

interface IRTCSessionPortManagementImpl {
    fun SetPortManager(pPortManager: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa072f1d6u, 0x286u, 0x4e1fu, 0x85f217a2948456ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa072f1d6u, 0x286u, 0x4e1fu, 0x85f217a2948456ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionPortManagementImpl).SetPortManager(a0) } },
            ))
        }
    }
}

private fun abiIRTCSessionReferStatusEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferStatusEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferStatusEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferStatusEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCSessionReferStatusEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferStatusEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_ReferStatus(penReferStatus: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferStatusEvent_8(ptr, penReferStatus))
    fun get_ReferStatus(penReferStatus: CValuesRef<*>?): Int = memScoped { get_ReferStatus(penReferStatus?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferStatusEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferStatusEvent_10(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d8fc2cdu, 0x5d76u, 0x44abu, 0xbb682a80353b34a2uL)
    }
}

interface IRTCSessionReferStatusEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_ReferStatus(penReferStatus: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d8fc2cdu, 0x5d76u, 0x44abu, 0xbb682a80353b34a2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d8fc2cdu, 0x5d76u, 0x44abu, 0xbb682a80353b34a2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).get_ReferStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferStatusEventImpl).get_StatusText(a0) } },
            ))
        }
    }
}

private fun abiIRTCSessionReferredEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferredEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferredEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferredEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionReferredEvent_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCSessionReferredEvent_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRTCSessionReferredEvent_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRTCSessionReferredEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferredEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_ReferredByURI(pbstrReferredByURI: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferredEvent_8(ptr, pbstrReferredByURI))
    fun get_ReferredByURI(pbstrReferredByURI: CValuesRef<*>?): Int = memScoped { get_ReferredByURI(pbstrReferredByURI?.getPointer(this)) }
    fun get_ReferToURI(pbstrReferoURI: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferredEvent_9(ptr, pbstrReferoURI))
    fun get_ReferToURI(pbstrReferoURI: CValuesRef<*>?): Int = memScoped { get_ReferToURI(pbstrReferoURI?.getPointer(this)) }
    fun get_ReferCookie(pbstrReferCookie: CPointer<*>?): Int = checkHresult(abiIRTCSessionReferredEvent_10(ptr, pbstrReferCookie))
    fun get_ReferCookie(pbstrReferCookie: CValuesRef<*>?): Int = memScoped { get_ReferCookie(pbstrReferCookie?.getPointer(this)) }
    fun Accept(): Int = checkHresult(abiIRTCSessionReferredEvent_11(ptr))
    fun Reject(): Int = checkHresult(abiIRTCSessionReferredEvent_12(ptr))
    fun SetReferredSessionState(enState: Int): Int = checkHresult(abiIRTCSessionReferredEvent_13(ptr, enState))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x176a6828u, 0x4fccu, 0x4f28u, 0xa86204597a6cf1c4uL)
    }
}

interface IRTCSessionReferredEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_ReferredByURI(pbstrReferredByURI: COpaquePointer?): Int
    fun get_ReferToURI(pbstrReferoURI: COpaquePointer?): Int
    fun get_ReferCookie(pbstrReferCookie: COpaquePointer?): Int
    fun Accept(): Int
    fun Reject(): Int
    fun SetReferredSessionState(enState: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x176a6828u, 0x4fccu, 0x4f28u, 0xa86204597a6cf1c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x176a6828u, 0x4fccu, 0x4f28u, 0xa86204597a6cf1c4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).get_ReferredByURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).get_ReferToURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).get_ReferCookie(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).Accept() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRTCSessionReferredEventImpl).Reject() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCSessionReferredEventImpl).SetReferredSessionState(a0) } },
            ))
        }
    }
}

private fun abiIRTCSessionStateChangeEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionStateChangeEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionStateChangeEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionStateChangeEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCSessionStateChangeEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Session(ppSession: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent_7(ptr, ppSession))
    fun get_Session(ppSession: CValuesRef<*>?): Int = memScoped { get_Session(ppSession?.getPointer(this)) }
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent_8(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_StatusText(pbstrStatusText: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent_10(ptr, pbstrStatusText))
    fun get_StatusText(pbstrStatusText: CValuesRef<*>?): Int = memScoped { get_StatusText(pbstrStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5bad703u, 0x5952u, 0x48b3u, 0x93217f4500521506uL)
    }
}

interface IRTCSessionStateChangeEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Session(ppSession: COpaquePointer?): Int
    fun get_State(penState: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_StatusText(pbstrStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5bad703u, 0x5952u, 0x48b3u, 0x93217f4500521506uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5bad703u, 0x5952u, 0x48b3u, 0x93217f4500521506uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEventImpl).get_StatusText(a0) } },
            ))
        }
    }
}

private fun abiIRTCSessionStateChangeEvent2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionStateChangeEvent2_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCSessionStateChangeEvent2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCSessionStateChangeEvent2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRTCSessionStateChangeEvent2(ptr: COpaquePointer) : IRTCSessionStateChangeEvent(ptr) {
    fun get_MediaTypes(pMediaTypes: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent2_11(ptr, pMediaTypes))
    fun get_MediaTypes(pMediaTypes: CValuesRef<*>?): Int = memScoped { get_MediaTypes(pMediaTypes?.getPointer(this)) }
    fun get_RemotePreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent2_12(ptr, enSecurityType, penSecurityLevel))
    fun get_RemotePreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: CValuesRef<*>?): Int = memScoped { get_RemotePreferredSecurityLevel(enSecurityType, penSecurityLevel?.getPointer(this)) }
    fun get_IsForked(pfIsForked: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent2_13(ptr, pfIsForked))
    fun get_IsForked(pfIsForked: CValuesRef<*>?): Int = memScoped { get_IsForked(pfIsForked?.getPointer(this)) }
    fun GetRemoteSessionDescription(pbstrContentType: CPointer<*>?, pbstrSessionDescription: CPointer<*>?): Int = checkHresult(abiIRTCSessionStateChangeEvent2_14(ptr, pbstrContentType, pbstrSessionDescription))
    fun GetRemoteSessionDescription(pbstrContentType: CValuesRef<*>?, pbstrSessionDescription: CValuesRef<*>?): Int = memScoped { GetRemoteSessionDescription(pbstrContentType?.getPointer(this), pbstrSessionDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f933171u, 0x6f95u, 0x4880u, 0x80d92ec8d495d261uL)
    }
}

interface IRTCSessionStateChangeEvent2Impl : IRTCSessionStateChangeEventImpl {
    fun get_MediaTypes(pMediaTypes: COpaquePointer?): Int
    fun get_RemotePreferredSecurityLevel(enSecurityType: Int, penSecurityLevel: COpaquePointer?): Int
    fun get_IsForked(pfIsForked: COpaquePointer?): Int
    fun GetRemoteSessionDescription(pbstrContentType: COpaquePointer?, pbstrSessionDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f933171u, 0x6f95u, 0x4880u, 0x80d92ec8d495d261uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f933171u, 0x6f95u, 0x4880u, 0x80d92ec8d495d261uL), guidOf(0xb5bad703u, 0x5952u, 0x48b3u, 0x93217f4500521506uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_Session(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_StatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_MediaTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_RemotePreferredSecurityLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).get_IsForked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCSessionStateChangeEvent2Impl).GetRemoteSessionDescription(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCUserSearch_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearch_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IRTCUserSearch(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateQuery(ppQuery: CPointer<*>?): Int = checkHresult(abiIRTCUserSearch_3(ptr, ppQuery))
    fun CreateQuery(ppQuery: CValuesRef<*>?): Int = memScoped { CreateQuery(ppQuery?.getPointer(this)) }
    fun ExecuteSearch(pQuery: CPointer<*>?, pProfile: CPointer<*>?, lCookie: Long): Int = checkHresult(abiIRTCUserSearch_4(ptr, pQuery, pProfile, lCookie))
    fun ExecuteSearch(pQuery: CValuesRef<*>?, pProfile: CValuesRef<*>?, lCookie: Long): Int = memScoped { ExecuteSearch(pQuery?.getPointer(this), pProfile?.getPointer(this), lCookie) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb619882bu, 0x860cu, 0x4db4u, 0xbe1b693b6505bbe5uL)
    }
}

interface IRTCUserSearchImpl {
    fun CreateQuery(ppQuery: COpaquePointer?): Int
    fun ExecuteSearch(pQuery: COpaquePointer?, pProfile: COpaquePointer?, lCookie: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb619882bu, 0x860cu, 0x4db4u, 0xbe1b693b6505bbe5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb619882bu, 0x860cu, 0x4db4u, 0xbe1b693b6505bbe5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchImpl).CreateQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IRTCUserSearchImpl).ExecuteSearch(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRTCUserSearchQuery_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCUserSearchQuery_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRTCUserSearchQuery_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchQuery_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRTCUserSearchQuery_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRTCUserSearchQuery_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchQuery_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCUserSearchQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun put_SearchTerm(bstrName: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchQuery_3(ptr, bstrName, bstrValue))
    fun put_SearchTerm(bstrName: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { put_SearchTerm(bstrName?.getPointer(this), bstrValue?.getPointer(this)) }
    fun get_SearchTerm(bstrName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchQuery_4(ptr, bstrName, pbstrValue))
    fun get_SearchTerm(bstrName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { get_SearchTerm(bstrName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun get_SearchTerms(pbstrNames: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchQuery_5(ptr, pbstrNames))
    fun get_SearchTerms(pbstrNames: CValuesRef<*>?): Int = memScoped { get_SearchTerms(pbstrNames?.getPointer(this)) }
    fun put_SearchPreference(enPreference: Int, lValue: Int): Int = checkHresult(abiIRTCUserSearchQuery_6(ptr, enPreference, lValue))
    fun get_SearchPreference(enPreference: Int, plValue: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchQuery_7(ptr, enPreference, plValue))
    fun get_SearchPreference(enPreference: Int, plValue: CValuesRef<*>?): Int = memScoped { get_SearchPreference(enPreference, plValue?.getPointer(this)) }
    fun put_SearchDomain(bstrDomain: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchQuery_8(ptr, bstrDomain))
    fun put_SearchDomain(bstrDomain: CValuesRef<*>?): Int = memScoped { put_SearchDomain(bstrDomain?.getPointer(this)) }
    fun get_SearchDomain(pbstrDomain: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchQuery_9(ptr, pbstrDomain))
    fun get_SearchDomain(pbstrDomain: CValuesRef<*>?): Int = memScoped { get_SearchDomain(pbstrDomain?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x288300f5u, 0xd23au, 0x4365u, 0x9a739985c98c2881uL)
    }
}

interface IRTCUserSearchQueryImpl {
    fun put_SearchTerm(bstrName: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun get_SearchTerm(bstrName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun get_SearchTerms(pbstrNames: COpaquePointer?): Int
    fun put_SearchPreference(enPreference: Int, lValue: Int): Int
    fun get_SearchPreference(enPreference: Int, plValue: COpaquePointer?): Int
    fun put_SearchDomain(bstrDomain: COpaquePointer?): Int
    fun get_SearchDomain(pbstrDomain: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x288300f5u, 0xd23au, 0x4365u, 0x9a739985c98c2881uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x288300f5u, 0xd23au, 0x4365u, 0x9a739985c98c2881uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchQueryImpl).put_SearchTerm(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchQueryImpl).get_SearchTerm(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchQueryImpl).get_SearchTerms(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRTCUserSearchQueryImpl).put_SearchPreference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchQueryImpl).get_SearchPreference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchQueryImpl).put_SearchDomain(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchQueryImpl).get_SearchDomain(a0) } },
            ))
        }
    }
}

private fun abiIRTCUserSearchResult_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRTCUserSearchResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Value(enColumn: Int, pbstrValue: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResult_3(ptr, enColumn, pbstrValue))
    fun get_Value(enColumn: Int, pbstrValue: CValuesRef<*>?): Int = memScoped { get_Value(enColumn, pbstrValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x851278b2u, 0x9592u, 0x480fu, 0x8db52de86b26b54duL)
    }
}

interface IRTCUserSearchResultImpl {
    fun get_Value(enColumn: Int, pbstrValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x851278b2u, 0x9592u, 0x480fu, 0x8db52de86b26b54duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x851278b2u, 0x9592u, 0x480fu, 0x8db52de86b26b54duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultImpl).get_Value(a0, a1) } },
            ))
        }
    }
}

private fun abiIRTCUserSearchResultsEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchResultsEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchResultsEvent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchResultsEvent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchResultsEvent_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchResultsEvent_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCUserSearchResultsEvent_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCUserSearchResultsEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun EnumerateResults(ppEnum: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_7(ptr, ppEnum))
    fun EnumerateResults(ppEnum: CValuesRef<*>?): Int = memScoped { EnumerateResults(ppEnum?.getPointer(this)) }
    fun get_Results(ppCollection: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_8(ptr, ppCollection))
    fun get_Results(ppCollection: CValuesRef<*>?): Int = memScoped { get_Results(ppCollection?.getPointer(this)) }
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_9(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun get_Query(ppQuery: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_10(ptr, ppQuery))
    fun get_Query(ppQuery: CValuesRef<*>?): Int = memScoped { get_Query(ppQuery?.getPointer(this)) }
    fun get_Cookie(plCookie: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_11(ptr, plCookie))
    fun get_Cookie(plCookie: CValuesRef<*>?): Int = memScoped { get_Cookie(plCookie?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_12(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }
    fun get_MoreAvailable(pfMoreAvailable: CPointer<*>?): Int = checkHresult(abiIRTCUserSearchResultsEvent_13(ptr, pfMoreAvailable))
    fun get_MoreAvailable(pfMoreAvailable: CValuesRef<*>?): Int = memScoped { get_MoreAvailable(pfMoreAvailable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8c8c3cdu, 0x7facu, 0x4088u, 0x81c5c24cbc0938e3uL)
    }
}

interface IRTCUserSearchResultsEventImpl : windows.win32.system.com.IDispatchImpl {
    fun EnumerateResults(ppEnum: COpaquePointer?): Int
    fun get_Results(ppCollection: COpaquePointer?): Int
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun get_Query(ppQuery: COpaquePointer?): Int
    fun get_Cookie(plCookie: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int
    fun get_MoreAvailable(pfMoreAvailable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8c8c3cdu, 0x7facu, 0x4088u, 0x81c5c24cbc0938e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8c8c3cdu, 0x7facu, 0x4088u, 0x81c5c24cbc0938e3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).EnumerateResults(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).get_Results(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).get_Query(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).get_Cookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).get_StatusCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCUserSearchResultsEventImpl).get_MoreAvailable(a0) } },
            ))
        }
    }
}

private fun abiIRTCWatcher_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCWatcher_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IRTCWatcher(ptr: COpaquePointer) : IRTCPresenceContact(ptr) {
    fun get_State(penState: CPointer<*>?): Int = checkHresult(abiIRTCWatcher_11(ptr, penState))
    fun get_State(penState: CValuesRef<*>?): Int = memScoped { get_State(penState?.getPointer(this)) }
    fun put_State(enState: Int): Int = checkHresult(abiIRTCWatcher_12(ptr, enState))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7cedad8u, 0x346bu, 0x4d1bu, 0xac02a2088df9be4fuL)
    }
}

interface IRTCWatcherImpl : IRTCPresenceContactImpl {
    fun get_State(penState: COpaquePointer?): Int
    fun put_State(enState: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7cedad8u, 0x346bu, 0x4d1bu, 0xac02a2088df9be4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7cedad8u, 0x346bu, 0x4d1bu, 0xac02a2088df9be4fuL), guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).get_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).put_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).get_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCWatcherImpl).put_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCWatcherImpl).put_State(a0) } },
            ))
        }
    }
}

private fun abiIRTCWatcher2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCWatcher2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCWatcher2(ptr: COpaquePointer) : IRTCWatcher(ptr) {
    fun get_Profile(ppProfile: CPointer<*>?): Int = checkHresult(abiIRTCWatcher2_13(ptr, ppProfile))
    fun get_Profile(ppProfile: CValuesRef<*>?): Int = memScoped { get_Profile(ppProfile?.getPointer(this)) }
    fun get_Scope(penScope: CPointer<*>?): Int = checkHresult(abiIRTCWatcher2_14(ptr, penScope))
    fun get_Scope(penScope: CValuesRef<*>?): Int = memScoped { get_Scope(penScope?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4d9967fu, 0xd011u, 0x4b1du, 0x91e3aba78f96393duL)
    }
}

interface IRTCWatcher2Impl : IRTCWatcherImpl {
    fun get_Profile(ppProfile: COpaquePointer?): Int
    fun get_Scope(penScope: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4d9967fu, 0xd011u, 0x4b1du, 0x91e3aba78f96393duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4d9967fu, 0xd011u, 0x4b1du, 0x91e3aba78f96393duL), guidOf(0xc7cedad8u, 0x346bu, 0x4d1bu, 0xac02a2088df9be4fuL), guidOf(0x8b22f92cu, 0xcd90u, 0x42dbu, 0xa733212205c3e3dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).put_PresentityURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).put_Data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRTCWatcher2Impl).put_Persistent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRTCWatcher2Impl).put_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcher2Impl).get_Scope(a0) } },
            ))
        }
    }
}

private fun abiIRTCWatcherEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCWatcherEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Watcher(ppWatcher: CPointer<*>?): Int = checkHresult(abiIRTCWatcherEvent_7(ptr, ppWatcher))
    fun get_Watcher(ppWatcher: CValuesRef<*>?): Int = memScoped { get_Watcher(ppWatcher?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf30d7261u, 0x587au, 0x424fu, 0x822c312788f43548uL)
    }
}

interface IRTCWatcherEventImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Watcher(ppWatcher: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf30d7261u, 0x587au, 0x424fu, 0x822c312788f43548uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf30d7261u, 0x587au, 0x424fu, 0x822c312788f43548uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEventImpl).get_Watcher(a0) } },
            ))
        }
    }
}

private fun abiIRTCWatcherEvent2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRTCWatcherEvent2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRTCWatcherEvent2(ptr: COpaquePointer) : IRTCWatcherEvent(ptr) {
    fun get_EventType(pEventType: CPointer<*>?): Int = checkHresult(abiIRTCWatcherEvent2_8(ptr, pEventType))
    fun get_EventType(pEventType: CValuesRef<*>?): Int = memScoped { get_EventType(pEventType?.getPointer(this)) }
    fun get_StatusCode(plStatusCode: CPointer<*>?): Int = checkHresult(abiIRTCWatcherEvent2_9(ptr, plStatusCode))
    fun get_StatusCode(plStatusCode: CValuesRef<*>?): Int = memScoped { get_StatusCode(plStatusCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe52891e8u, 0x188cu, 0x49afu, 0xb00598ed13f83f9cuL)
    }
}

interface IRTCWatcherEvent2Impl : IRTCWatcherEventImpl {
    fun get_EventType(pEventType: COpaquePointer?): Int
    fun get_StatusCode(plStatusCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe52891e8u, 0x188cu, 0x49afu, 0xb00598ed13f83f9cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe52891e8u, 0x188cu, 0x49afu, 0xb00598ed13f83f9cuL), guidOf(0xf30d7261u, 0x587au, 0x424fu, 0x822c312788f43548uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).get_Watcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRTCWatcherEvent2Impl).get_StatusCode(a0) } },
            ))
        }
    }
}

private fun abiITransportSettingsInternal_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransportSettingsInternal_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransportSettingsInternal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ApplySetting(Setting: CPointer<*>?): Int = checkHresult(abiITransportSettingsInternal_3(ptr, Setting))
    fun ApplySetting(Setting: CValuesRef<*>?): Int = memScoped { ApplySetting(Setting?.getPointer(this)) }
    fun QuerySetting(Setting: CPointer<*>?): Int = checkHresult(abiITransportSettingsInternal_4(ptr, Setting))
    fun QuerySetting(Setting: CValuesRef<*>?): Int = memScoped { QuerySetting(Setting?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5123e076u, 0x29e3u, 0x4bfdu, 0x84fe0192d411e3e8uL)
    }
}

interface ITransportSettingsInternalImpl {
    fun ApplySetting(Setting: COpaquePointer?): Int
    fun QuerySetting(Setting: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5123e076u, 0x29e3u, 0x4bfdu, 0x84fe0192d411e3e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5123e076u, 0x29e3u, 0x4bfdu, 0x84fe0192d411e3e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransportSettingsInternalImpl).ApplySetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransportSettingsInternalImpl).QuerySetting(a0) } },
            ))
        }
    }
}

val RTCClient: CValue<GUID> get() = guidOf(0x7a42ea29u, 0xa2b7u, 0x40c4u, 0xb091f6f024aa89beuL)

typealias RTC_ACE_SCOPE = Int

const val RTCAS_SCOPE_USER: Int = 0

const val RTCAS_SCOPE_DOMAIN: Int = 1

const val RTCAS_SCOPE_ALL: Int = 2

typealias RTC_ANSWER_MODE = Int

const val RTCAM_OFFER_SESSION_EVENT: Int = 0

const val RTCAM_AUTOMATICALLY_ACCEPT: Int = 1

const val RTCAM_AUTOMATICALLY_REJECT: Int = 2

const val RTCAM_NOT_SUPPORTED: Int = 3

typealias RTC_AUDIO_DEVICE = Int

const val RTCAD_SPEAKER: Int = 0

const val RTCAD_MICROPHONE: Int = 1

typealias RTC_BUDDY_EVENT_TYPE = Int

const val RTCBET_BUDDY_ADD: Int = 0

const val RTCBET_BUDDY_REMOVE: Int = 1

const val RTCBET_BUDDY_UPDATE: Int = 2

const val RTCBET_BUDDY_STATE_CHANGE: Int = 3

const val RTCBET_BUDDY_ROAMED: Int = 4

const val RTCBET_BUDDY_SUBSCRIBED: Int = 5

typealias RTC_BUDDY_SUBSCRIPTION_TYPE = Int

const val RTCBT_SUBSCRIBED: Int = 0

const val RTCBT_ALWAYS_OFFLINE: Int = 1

const val RTCBT_ALWAYS_ONLINE: Int = 2

const val RTCBT_POLL: Int = 3

typealias RTC_CLIENT_EVENT_TYPE = Int

const val RTCCET_VOLUME_CHANGE: Int = 0

const val RTCCET_DEVICE_CHANGE: Int = 1

const val RTCCET_NETWORK_QUALITY_CHANGE: Int = 2

const val RTCCET_ASYNC_CLEANUP_DONE: Int = 3

typealias RTC_DTMF = Int

const val RTC_DTMF_0: Int = 0

const val RTC_DTMF_1: Int = 1

const val RTC_DTMF_2: Int = 2

const val RTC_DTMF_3: Int = 3

const val RTC_DTMF_4: Int = 4

const val RTC_DTMF_5: Int = 5

const val RTC_DTMF_6: Int = 6

const val RTC_DTMF_7: Int = 7

const val RTC_DTMF_8: Int = 8

const val RTC_DTMF_9: Int = 9

const val RTC_DTMF_STAR: Int = 10

const val RTC_DTMF_POUND: Int = 11

const val RTC_DTMF_A: Int = 12

const val RTC_DTMF_B: Int = 13

const val RTC_DTMF_C: Int = 14

const val RTC_DTMF_D: Int = 15

const val RTC_DTMF_FLASH: Int = 16

typealias RTC_EVENT = Int

const val RTCE_CLIENT: Int = 0

const val RTCE_REGISTRATION_STATE_CHANGE: Int = 1

const val RTCE_SESSION_STATE_CHANGE: Int = 2

const val RTCE_SESSION_OPERATION_COMPLETE: Int = 3

const val RTCE_PARTICIPANT_STATE_CHANGE: Int = 4

const val RTCE_MEDIA: Int = 5

const val RTCE_INTENSITY: Int = 6

const val RTCE_MESSAGING: Int = 7

const val RTCE_BUDDY: Int = 8

const val RTCE_WATCHER: Int = 9

const val RTCE_PROFILE: Int = 10

const val RTCE_USERSEARCH: Int = 11

const val RTCE_INFO: Int = 12

const val RTCE_GROUP: Int = 13

const val RTCE_MEDIA_REQUEST: Int = 14

const val RTCE_ROAMING: Int = 15

const val RTCE_PRESENCE_PROPERTY: Int = 16

const val RTCE_PRESENCE_DATA: Int = 17

const val RTCE_PRESENCE_STATUS: Int = 18

const val RTCE_SESSION_REFER_STATUS: Int = 19

const val RTCE_SESSION_REFERRED: Int = 20

const val RTCE_REINVITE: Int = 21

typealias RTC_GROUP_EVENT_TYPE = Int

const val RTCGET_GROUP_ADD: Int = 0

const val RTCGET_GROUP_REMOVE: Int = 1

const val RTCGET_GROUP_UPDATE: Int = 2

const val RTCGET_GROUP_BUDDY_ADD: Int = 3

const val RTCGET_GROUP_BUDDY_REMOVE: Int = 4

const val RTCGET_GROUP_ROAMED: Int = 5

typealias RTC_LISTEN_MODE = Int

const val RTCLM_NONE: Int = 0

const val RTCLM_DYNAMIC: Int = 1

const val RTCLM_BOTH: Int = 2

typealias RTC_MEDIA_EVENT_REASON = Int

const val RTCMER_NORMAL: Int = 0

const val RTCMER_HOLD: Int = 1

const val RTCMER_TIMEOUT: Int = 2

const val RTCMER_BAD_DEVICE: Int = 3

const val RTCMER_NO_PORT: Int = 4

const val RTCMER_PORT_MAPPING_FAILED: Int = 5

const val RTCMER_REMOTE_REQUEST: Int = 6

typealias RTC_MEDIA_EVENT_TYPE = Int

const val RTCMET_STOPPED: Int = 0

const val RTCMET_STARTED: Int = 1

const val RTCMET_FAILED: Int = 2

typealias RTC_MESSAGING_EVENT_TYPE = Int

const val RTCMSET_MESSAGE: Int = 0

const val RTCMSET_STATUS: Int = 1

typealias RTC_MESSAGING_USER_STATUS = Int

const val RTCMUS_IDLE: Int = 0

const val RTCMUS_TYPING: Int = 1

typealias RTC_OFFER_WATCHER_MODE = Int

const val RTCOWM_OFFER_WATCHER_EVENT: Int = 0

const val RTCOWM_AUTOMATICALLY_ADD_WATCHER: Int = 1

typealias RTC_PARTICIPANT_STATE = Int

const val RTCPS_IDLE: Int = 0

const val RTCPS_PENDING: Int = 1

const val RTCPS_INCOMING: Int = 2

const val RTCPS_ANSWERING: Int = 3

const val RTCPS_INPROGRESS: Int = 4

const val RTCPS_ALERTING: Int = 5

const val RTCPS_CONNECTED: Int = 6

const val RTCPS_DISCONNECTING: Int = 7

const val RTCPS_DISCONNECTED: Int = 8

typealias RTC_PORT_TYPE = Int

const val RTCPT_AUDIO_RTP: Int = 0

const val RTCPT_AUDIO_RTCP: Int = 1

const val RTCPT_VIDEO_RTP: Int = 2

const val RTCPT_VIDEO_RTCP: Int = 3

const val RTCPT_SIP: Int = 4

typealias RTC_PRESENCE_PROPERTY = Int

const val RTCPP_PHONENUMBER: Int = 0

const val RTCPP_DISPLAYNAME: Int = 1

const val RTCPP_EMAIL: Int = 2

const val RTCPP_DEVICE_NAME: Int = 3

const val RTCPP_MULTIPLE: Int = 4

typealias RTC_PRESENCE_STATUS = Int

const val RTCXS_PRESENCE_OFFLINE: Int = 0

const val RTCXS_PRESENCE_ONLINE: Int = 1

const val RTCXS_PRESENCE_AWAY: Int = 2

const val RTCXS_PRESENCE_IDLE: Int = 3

const val RTCXS_PRESENCE_BUSY: Int = 4

const val RTCXS_PRESENCE_BE_RIGHT_BACK: Int = 5

const val RTCXS_PRESENCE_ON_THE_PHONE: Int = 6

const val RTCXS_PRESENCE_OUT_TO_LUNCH: Int = 7

typealias RTC_PRIVACY_MODE = Int

const val RTCPM_BLOCK_LIST_EXCLUDED: Int = 0

const val RTCPM_ALLOW_LIST_ONLY: Int = 1

typealias RTC_PROFILE_EVENT_TYPE = Int

const val RTCPFET_PROFILE_GET: Int = 0

const val RTCPFET_PROFILE_UPDATE: Int = 1

typealias RTC_PROVIDER_URI = Int

const val RTCPU_URIHOMEPAGE: Int = 0

const val RTCPU_URIHELPDESK: Int = 1

const val RTCPU_URIPERSONALACCOUNT: Int = 2

const val RTCPU_URIDISPLAYDURINGCALL: Int = 3

const val RTCPU_URIDISPLAYDURINGIDLE: Int = 4

typealias RTC_REGISTRATION_STATE = Int

const val RTCRS_NOT_REGISTERED: Int = 0

const val RTCRS_REGISTERING: Int = 1

const val RTCRS_REGISTERED: Int = 2

const val RTCRS_REJECTED: Int = 3

const val RTCRS_UNREGISTERING: Int = 4

const val RTCRS_ERROR: Int = 5

const val RTCRS_LOGGED_OFF: Int = 6

const val RTCRS_LOCAL_PA_LOGGED_OFF: Int = 7

const val RTCRS_REMOTE_PA_LOGGED_OFF: Int = 8

typealias RTC_REINVITE_STATE = Int

const val RTCRIN_INCOMING: Int = 0

const val RTCRIN_SUCCEEDED: Int = 1

const val RTCRIN_FAIL: Int = 2

typealias RTC_RING_TYPE = Int

const val RTCRT_PHONE: Int = 0

const val RTCRT_MESSAGE: Int = 1

const val RTCRT_RINGBACK: Int = 2

typealias RTC_ROAMING_EVENT_TYPE = Int

const val RTCRET_BUDDY_ROAMING: Int = 0

const val RTCRET_WATCHER_ROAMING: Int = 1

const val RTCRET_PRESENCE_ROAMING: Int = 2

const val RTCRET_PROFILE_ROAMING: Int = 3

const val RTCRET_WPENDING_ROAMING: Int = 4

typealias RTC_SECURITY_LEVEL = Int

const val RTCSECL_UNSUPPORTED: Int = 1

const val RTCSECL_SUPPORTED: Int = 2

const val RTCSECL_REQUIRED: Int = 3

typealias RTC_SECURITY_TYPE = Int

const val RTCSECT_AUDIO_VIDEO_MEDIA_ENCRYPTION: Int = 0

const val RTCSECT_T120_MEDIA_ENCRYPTION: Int = 1

typealias RTC_SESSION_REFER_STATUS = Int

const val RTCSRS_REFERRING: Int = 0

const val RTCSRS_ACCEPTED: Int = 1

const val RTCSRS_ERROR: Int = 2

const val RTCSRS_REJECTED: Int = 3

const val RTCSRS_DROPPED: Int = 4

const val RTCSRS_DONE: Int = 5

typealias RTC_SESSION_STATE = Int

const val RTCSS_IDLE: Int = 0

const val RTCSS_INCOMING: Int = 1

const val RTCSS_ANSWERING: Int = 2

const val RTCSS_INPROGRESS: Int = 3

const val RTCSS_CONNECTED: Int = 4

const val RTCSS_DISCONNECTED: Int = 5

const val RTCSS_HOLD: Int = 6

const val RTCSS_REFER: Int = 7

typealias RTC_SESSION_TYPE = Int

const val RTCST_PC_TO_PC: Int = 0

const val RTCST_PC_TO_PHONE: Int = 1

const val RTCST_PHONE_TO_PHONE: Int = 2

const val RTCST_IM: Int = 3

const val RTCST_MULTIPARTY_IM: Int = 4

const val RTCST_APPLICATION: Int = 5

typealias RTC_T120_APPLET = Int

const val RTCTA_WHITEBOARD: Int = 0

const val RTCTA_APPSHARING: Int = 1

typealias RTC_TERMINATE_REASON = Int

const val RTCTR_NORMAL: Int = 0

const val RTCTR_DND: Int = 1

const val RTCTR_BUSY: Int = 2

const val RTCTR_REJECT: Int = 3

const val RTCTR_TIMEOUT: Int = 4

const val RTCTR_SHUTDOWN: Int = 5

const val RTCTR_INSUFFICIENT_SECURITY_LEVEL: Int = 6

const val RTCTR_NOT_SUPPORTED: Int = 7

typealias RTC_USER_SEARCH_COLUMN = Int

const val RTCUSC_URI: Int = 0

const val RTCUSC_DISPLAYNAME: Int = 1

const val RTCUSC_TITLE: Int = 2

const val RTCUSC_OFFICE: Int = 3

const val RTCUSC_PHONE: Int = 4

const val RTCUSC_COMPANY: Int = 5

const val RTCUSC_CITY: Int = 6

const val RTCUSC_STATE: Int = 7

const val RTCUSC_COUNTRY: Int = 8

const val RTCUSC_EMAIL: Int = 9

typealias RTC_USER_SEARCH_PREFERENCE = Int

const val RTCUSP_MAX_MATCHES: Int = 0

const val RTCUSP_TIME_LIMIT: Int = 1

typealias RTC_VIDEO_DEVICE = Int

const val RTCVD_RECEIVE: Int = 0

const val RTCVD_PREVIEW: Int = 1

typealias RTC_WATCHER_EVENT_TYPE = Int

const val RTCWET_WATCHER_ADD: Int = 0

const val RTCWET_WATCHER_REMOVE: Int = 1

const val RTCWET_WATCHER_UPDATE: Int = 2

const val RTCWET_WATCHER_OFFERING: Int = 3

const val RTCWET_WATCHER_ROAMED: Int = 4

typealias RTC_WATCHER_MATCH_MODE = Int

const val RTCWMM_EXACT_MATCH: Int = 0

const val RTCWMM_BEST_ACE_MATCH: Int = 1

typealias RTC_WATCHER_STATE = Int

const val RTCWS_UNKNOWN: Int = 0

const val RTCWS_OFFERING: Int = 1

const val RTCWS_ALLOWED: Int = 2

const val RTCWS_BLOCKED: Int = 3

const val RTCWS_DENIED: Int = 4

const val RTCWS_PROMPT: Int = 5

class TRANSPORT_SETTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val SettingId: windows.win32.networking.winsock.TRANSPORT_SETTING_ID get() = memberAt(0L)
    var Length: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

