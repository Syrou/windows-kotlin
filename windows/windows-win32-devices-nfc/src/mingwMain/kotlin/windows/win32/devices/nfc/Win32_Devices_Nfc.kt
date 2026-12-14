@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.nfc

import kotlinx.cinterop.*
import windows.runtime.*

val GUID_DEVINTERFACE_NFCDTA: CValue<GUID> get() = guidOf(0x7fd3f30bu, 0x5e49u, 0x4be1u, 0xb3aaaf06260d236auL)

const val IOCTL_NFCDTA_CONFIG_RF_DISCOVERY: UInt = 0x221400u

const val IOCTL_NFCDTA_REMOTE_DEV_GET_NEXT: UInt = 0x221404u

const val IOCTL_NFCDTA_REMOTE_DEV_CONNECT: UInt = 0x221408u

const val IOCTL_NFCDTA_REMOTE_DEV_DISCONNECT: UInt = 0x22140cu

const val IOCTL_NFCDTA_REMOTE_DEV_TRANSCEIVE: UInt = 0x221410u

const val IOCTL_NFCDTA_REMOTE_DEV_RECV: UInt = 0x221414u

const val IOCTL_NFCDTA_REMOTE_DEV_SEND: UInt = 0x221418u

const val IOCTL_NFCDTA_REMOTE_DEV_CHECK_PRESENCE: UInt = 0x22141cu

const val IOCTL_NFCDTA_CONFIG_P2P_PARAM: UInt = 0x221420u

const val IOCTL_NFCDTA_SET_RF_CONFIG: UInt = 0x221424u

const val IOCTL_NFCDTA_REMOTE_DEV_NDEF_WRITE: UInt = 0x221440u

const val IOCTL_NFCDTA_REMOTE_DEV_NDEF_READ: UInt = 0x221444u

const val IOCTL_NFCDTA_REMOTE_DEV_NDEF_CONVERT_READ_ONLY: UInt = 0x221448u

const val IOCTL_NFCDTA_REMOTE_DEV_NDEF_CHECK: UInt = 0x22144cu

const val IOCTL_NFCDTA_LLCP_CONFIG: UInt = 0x221480u

const val IOCTL_NFCDTA_LLCP_ACTIVATE: UInt = 0x221484u

const val IOCTL_NFCDTA_LLCP_DEACTIVATE: UInt = 0x221488u

const val IOCTL_NFCDTA_LLCP_DISCOVER_SERVICES: UInt = 0x22148cu

const val IOCTL_NFCDTA_LLCP_LINK_STATUS_CHECK: UInt = 0x221490u

const val IOCTL_NFCDTA_LLCP_GET_NEXT_LINK_STATUS: UInt = 0x221494u

const val IOCTL_NFCDTA_LLCP_SOCKET_CREATE: UInt = 0x221498u

const val IOCTL_NFCDTA_LLCP_SOCKET_CLOSE: UInt = 0x22149cu

const val IOCTL_NFCDTA_LLCP_SOCKET_BIND: UInt = 0x2214a0u

const val IOCTL_NFCDTA_LLCP_SOCKET_LISTEN: UInt = 0x2214a4u

const val IOCTL_NFCDTA_LLCP_SOCKET_ACCEPT: UInt = 0x2214a8u

const val IOCTL_NFCDTA_LLCP_SOCKET_CONNECT: UInt = 0x2214acu

const val IOCTL_NFCDTA_LLCP_SOCKET_DISCONNECT: UInt = 0x2214b0u

const val IOCTL_NFCDTA_LLCP_SOCKET_RECV: UInt = 0x2214b4u

const val IOCTL_NFCDTA_LLCP_SOCKET_RECV_FROM: UInt = 0x2214b8u

const val IOCTL_NFCDTA_LLCP_SOCKET_SEND: UInt = 0x2214bcu

const val IOCTL_NFCDTA_LLCP_SOCKET_SNED_TO: UInt = 0x2214c0u

const val IOCTL_NFCDTA_LLCP_SOCKET_GET_NEXT_ERROR: UInt = 0x2214c4u

const val IOCTL_NFCDTA_SNEP_INIT_SERVER: UInt = 0x221500u

const val IOCTL_NFCDTA_SNEP_DEINIT_SERVER: UInt = 0x221504u

const val IOCTL_NFCDTA_SNEP_SERVER_GET_NEXT_CONNECTION: UInt = 0x221508u

const val IOCTL_NFCDTA_SNEP_SERVER_ACCEPT: UInt = 0x22150cu

const val IOCTL_NFCDTA_SNEP_SERVER_GET_NEXT_REQUEST: UInt = 0x221510u

const val IOCTL_NFCDTA_SNEP_SERVER_SEND_RESPONSE: UInt = 0x221514u

const val IOCTL_NFCDTA_SNEP_INIT_CLIENT: UInt = 0x221540u

const val IOCTL_NFCDTA_SNEP_DEINIT_CLIENT: UInt = 0x221544u

const val IOCTL_NFCDTA_SNEP_CLIENT_PUT: UInt = 0x221548u

const val IOCTL_NFCDTA_SNEP_CLIENT_GET: UInt = 0x22154cu

const val IOCTL_NFCDTA_SE_ENUMERATE: UInt = 0x221580u

const val IOCTL_NFCDTA_SE_SET_EMULATION_MODE: UInt = 0x221584u

const val IOCTL_NFCDTA_SE_SET_ROUTING_TABLE: UInt = 0x221588u

const val IOCTL_NFCDTA_SE_GET_NEXT_EVENT: UInt = 0x22158cu

const val MAX_ATR_LENGTH: UInt = 0x30u

const val MAX_UID_SIZE: UInt = 0x10u

const val MAX_LLCP_SERVICE_NAME_SIZE: UInt = 0x100u

const val MAX_SNEP_SERVER_NAME_SIZE: UInt = 0x100u

val GUID_NFC_RADIO_MEDIA_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0x4d51e930u, 0x750du, 0x4a36u, 0xa9f791dc540fcd30uL)

val GUID_NFCSE_RADIO_MEDIA_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0xef8ba08fu, 0x148du, 0x4116u, 0x83efa2679dfc3fa5uL)

const val NFCRMDDI_IOCTL_BASE: UInt = 0x50u

const val IOCTL_NFCRM_SET_RADIO_STATE: UInt = 0x510184u

const val IOCTL_NFCRM_QUERY_RADIO_STATE: UInt = 0x510188u

const val IOCTL_NFCSERM_SET_RADIO_STATE: UInt = 0x51018cu

const val IOCTL_NFCSERM_QUERY_RADIO_STATE: UInt = 0x510190u

val GUID_DEVINTERFACE_NFCSE: CValue<GUID> get() = guidOf(0x8dc7c854u, 0xf5e5u, 0x4bedu, 0x815d0c85ad047725uL)

const val IOCTL_NFCSE_ENUM_ENDPOINTS: UInt = 0x220800u

const val IOCTL_NFCSE_SUBSCRIBE_FOR_EVENT: UInt = 0x220804u

const val IOCTL_NFCSE_GET_NEXT_EVENT: UInt = 0x220808u

const val IOCTL_NFCSE_SET_CARD_EMULATION_MODE: UInt = 0x22080cu

const val IOCTL_NFCSE_GET_NFCC_CAPABILITIES: UInt = 0x220810u

const val IOCTL_NFCSE_GET_ROUTING_TABLE: UInt = 0x220814u

const val IOCTL_NFCSE_SET_ROUTING_TABLE: UInt = 0x220818u

const val IOCTL_NFCSE_HCE_REMOTE_RECV: UInt = 0x220940u

const val IOCTL_NFCSE_HCE_REMOTE_SEND: UInt = 0x220944u

const val IOCTL_NFCSE_SET_POWER_MODE: UInt = 0x220948u

const val EVT_TRANSACTION_TAG_AID: UInt = 0x81u

const val EVT_TRANSACTION_TAG_PARAMETERS: UInt = 0x82u

const val EVT_TRANSACTION_PARAMETER_MAX_LEN: UInt = 0xffu

const val ISO_7816_MINIMUM_AID_LENGTH: UInt = 0x5u

const val ISO_7816_MAXIMUM_AID_LENGTH: UInt = 0x10u

class NFCRM_RADIO_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var MediaRadioOn: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NFCRM_SET_RADIO_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var SystemStateUpdate: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var MediaRadioOn: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class NFC_DATA_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var cbBuffer: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val pbBuffer: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

typealias NFC_DEVICE_TYPE = Int

const val NfcType1Tag: Int = 0

const val NfcType2Tag: Int = 1

const val NfcType3Tag: Int = 2

const val NfcType4Tag: Int = 3

const val NfcIP1Target: Int = 4

const val NfcIP1Initiator: Int = 5

const val NfcReader: Int = 6

class NFC_LLCP_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var uMIU: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var uWKS: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bLTO: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bOptions: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var fAutoActivate: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
}

typealias NFC_LLCP_LINK_STATUS = Int

const val LinkActivated: Int = 0

const val LinkDeactivated: Int = 1

class NFC_LLCP_SERVICE_DISCOVER_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ServiceNameEntries: CPointer<NFC_LLCP_SERVICE_NAME_ENTRY> get() = arrayMemberAt(12L)
}

class NFC_LLCP_SERVICE_DISCOVER_SAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SAPEntries: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class NFC_LLCP_SERVICE_NAME_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbServiceName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pbServiceName: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class NFC_LLCP_SOCKET_ACCEPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSocket: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val sSocketOption: NFC_LLCP_SOCKET_OPTION get() = memberAt(8L)
}

class NFC_LLCP_SOCKET_CL_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSocket: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var bSAP: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val sPayload: NFC_DATA_BUFFER get() = memberAt(10L)
}

class NFC_LLCP_SOCKET_CONNECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var bSAP: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val sServiceName: NFC_LLCP_SERVICE_NAME_ENTRY get() = memberAt(0L)
    }

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var hSocket: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var eConnectType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

typealias NFC_LLCP_SOCKET_CONNECT_TYPE = Int

const val NfcConnectBySap: Int = 0

const val NfcConnectByUri: Int = 1

typealias NFC_LLCP_SOCKET_ERROR = Int

const val NfcLlcpErrorDisconnected: Int = 0

const val NfcLlcpErrorFrameRejected: Int = 1

const val NfcLlcpErrorBusyCondition: Int = 2

const val NfcLlcpErrorNotBusyCondition: Int = 3

class NFC_LLCP_SOCKET_ERROR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSocket: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eSocketError: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class NFC_LLCP_SOCKET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var eSocketType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val sSocketOption: NFC_LLCP_SOCKET_OPTION get() = memberAt(4L)
}

class NFC_LLCP_SOCKET_OPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var uMIUX: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var bRW: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class NFC_LLCP_SOCKET_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSocket: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var bSAP: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val sPayload: NFC_DATA_BUFFER get() = memberAt(10L)
}

class NFC_LLCP_SOCKET_SERVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hSocket: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var bSAP: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val sServiceName: NFC_LLCP_SERVICE_NAME_ENTRY get() = memberAt(12L)
}

typealias NFC_LLCP_SOCKET_TYPE = Int

const val ConnectionOriented: Int = 0

const val Connectionless: Int = 1

class NFC_NDEF_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fIsNdefFormatted: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var fIsReadOnly: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var dwActualMessageLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMaxMessageLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias NFC_P2P_MODE = Int

const val NfcDepDefault: Int = 0

const val NfcDepPoll: Int = 1

const val NfcDepListen: Int = 2

class NFC_P2P_PARAM_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var eP2pMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbGeneralBytes: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val pbGeneralBytes: CPointer<UByteVar> get() = arrayMemberAt(5L)
}

typealias NFC_RELEASE_TYPE = Int

const val IdleMode: Int = 0

const val SleepMode: Int = 1

const val Discovery: Int = 2

class NFC_REMOTE_DEVICE_DISCONNET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eReleaseType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class NFC_REMOTE_DEV_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var eRFTech: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var eProtocol: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var cbUid: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    val pbUid: CPointer<UByteVar> get() = arrayMemberAt(15L)
}

class NFC_REMOTE_DEV_RECV_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val sRecvBuffer: NFC_DATA_BUFFER get() = memberAt(8L)
}

class NFC_REMOTE_DEV_SEND_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var usTimeOut: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val sSendBuffer: NFC_DATA_BUFFER get() = memberAt(10L)
}

class NFC_RF_DISCOVERY_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var usTotalDuration: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ulPollConfig: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fDisableCardEmulation: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var ucNfcIPMode: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var fNfcIPTgtModeDisable: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ucNfcIPTgtMode: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var ucNfcCEMode: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var ucBailoutConfig: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    val ucSystemCode: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var ucRequestCode: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var ucTimeSlotNumber: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var eRfDiscoveryMode: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

typealias NFC_RF_DISCOVERY_MODE = Int

const val RfDiscoveryConfig: Int = 0

const val RfDiscoveryStart: Int = 1

const val RFDiscoveryResume: Int = 2

class NFC_SE_AID_ROUTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var hSecureElement: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var bPowerState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var cbAid: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val pbAid: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

typealias NFC_SE_EMULATION_MODE = Int

const val EmulationDisabled: Int = 0

const val EmulationEnabled: Int = 1

class NFC_SE_EMULATION_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSecureElement: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eMode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class NFC_SE_EVENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hSecureElement: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eEventType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cbEventData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val pbEventData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class NFC_SE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSecureElement: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eSecureElementType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class NFC_SE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var NumberOfEndpoints: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EndpointList: CPointer<NFC_SE_INFO> get() = arrayMemberAt(8L)
}

class NFC_SE_PROTO_ROUTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSecureElement: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var bPowerState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var eRfProtocolType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class NFC_SE_ROUTING_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TableEntries: CPointer<NFC_SE_ROUTING_TABLE_ENTRY> get() = arrayMemberAt(8L)
}

class NFC_SE_ROUTING_TABLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val TechRoutingInfo: NFC_SE_TECH_ROUTING_INFO get() = memberAt(0L)
        val ProtoRoutingInfo: NFC_SE_PROTO_ROUTING_INFO get() = memberAt(0L)
        val AidRoutingInfo: NFC_SE_AID_ROUTING_INFO get() = memberAt(0L)
    }

    var eRoutingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class NFC_SE_TECH_ROUTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSecureElement: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var bPowerState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var eRfTechType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class NFC_SNEP_CLIENT_GET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSnepClient: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val sGetPayload: NFC_DATA_BUFFER get() = memberAt(8L)
}

class NFC_SNEP_CLIENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hRemoteDev: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var eServerType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val sSocketOption: NFC_LLCP_SOCKET_OPTION get() = memberAt(12L)
    val sService: NFC_LLCP_SERVICE_NAME_ENTRY get() = memberAt(16L)
}

class NFC_SNEP_CLIENT_PUT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hSnepClient: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val sPutPayload: NFC_DATA_BUFFER get() = memberAt(8L)
}

typealias NFC_SNEP_REQUEST_TYPE = Int

const val SnepRequestGet: Int = 0

const val SnepRequestPut: Int = 1

class NFC_SNEP_SERVER_ACCEPT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hSnepServer: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var hConnection: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val sSocketOption: NFC_LLCP_SOCKET_OPTION get() = memberAt(16L)
}

class NFC_SNEP_SERVER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var eServerType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val sSocketOption: NFC_LLCP_SOCKET_OPTION get() = memberAt(4L)
    var usInboxSize: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var bSAP: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    val sService: NFC_LLCP_SERVICE_NAME_ENTRY get() = memberAt(12L)
}

class NFC_SNEP_SERVER_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hSnepServer: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var hConnection: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var eRequestType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val sRequestPayload: NFC_DATA_BUFFER get() = memberAt(20L)
}

class NFC_SNEP_SERVER_RESPONSE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hSnepServer: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var hConnection: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var dwResponseStatus: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val sResponsePayload: NFC_DATA_BUFFER get() = memberAt(20L)
}

typealias NFC_SNEP_SERVER_TYPE = Int

const val DefaultSnepServer: Int = 0

const val ExtendedSnepServer: Int = 1

class SECURE_ELEMENT_AID_ROUTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var cbAid: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val pbAid: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

typealias SECURE_ELEMENT_CARD_EMULATION_MODE = Int

const val EmulationOff: Int = 0

const val EmulationOnPowerIndependent: Int = 1

const val EmulationOnPowerDependent: Int = 2

const val EmulationStealthListen: Int = 3

class SECURE_ELEMENT_ENDPOINT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var eSecureElementType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class SECURE_ELEMENT_ENDPOINT_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var NumberOfEndpoints: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EndpointList: CPointer<SECURE_ELEMENT_ENDPOINT_INFO> get() = arrayMemberAt(4L)
}

class SECURE_ELEMENT_EVENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var eEventType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cbEventData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val pbEventData: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class SECURE_ELEMENT_EVENT_SUBSCRIPTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var eEventType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias SECURE_ELEMENT_EVENT_TYPE = Int

const val ExternalReaderArrival: Int = 0

const val ExternalReaderDeparture: Int = 1

const val ApplicationSelected: Int = 2

const val Transaction: Int = 3

const val HceActivated: Int = 4

const val HceDeactivated: Int = 5

const val ExternalFieldEnter: Int = 6

const val ExternalFieldExit: Int = 7

class SECURE_ELEMENT_HCE_ACTIVATION_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var bConnectionId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var eRfTechType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var eRfProtocolType: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class SECURE_ELEMENT_HCE_DATA_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var bConnectionId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cbPayload: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val pbPayload: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class SECURE_ELEMENT_NFCC_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var cbMaxRoutingTableSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var IsAidRoutingSupported: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var IsProtocolRoutingSupported: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var IsTechRoutingSupported: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

typealias SECURE_ELEMENT_POWER_MODE = Int

const val SEPowerMode_ForceOn: Int = 0

const val SEPowerMode_AllowOff: Int = 1

class SECURE_ELEMENT_PROTO_ROUTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var eRfProtocolType: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class SECURE_ELEMENT_ROUTING_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var NumberOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TableEntries: CPointer<SECURE_ELEMENT_ROUTING_TABLE_ENTRY> get() = arrayMemberAt(4L)
}

class SECURE_ELEMENT_ROUTING_TABLE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(36, 4)

        val TechRoutingInfo: SECURE_ELEMENT_TECH_ROUTING_INFO get() = memberAt(0L)
        val ProtoRoutingInfo: SECURE_ELEMENT_PROTO_ROUTING_INFO get() = memberAt(0L)
        val AidRoutingInfo: SECURE_ELEMENT_AID_ROUTING_INFO get() = memberAt(0L)
    }

    var eRoutingType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias SECURE_ELEMENT_ROUTING_TYPE = Int

const val RoutingTypeTech: Int = 0

const val RoutingTypeProtocol: Int = 1

const val RoutingTypeAid: Int = 2

class SECURE_ELEMENT_SET_CARD_EMULATION_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var eMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class SECURE_ELEMENT_SET_POWER_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var powerMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class SECURE_ELEMENT_TECH_ROUTING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidSecureElementId: GUID get() = memberAt(0L)
    var eRfTechType: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias SECURE_ELEMENT_TYPE = Int

const val Integrated: Int = 0

const val External: Int = 1

const val DeviceHost: Int = 2

