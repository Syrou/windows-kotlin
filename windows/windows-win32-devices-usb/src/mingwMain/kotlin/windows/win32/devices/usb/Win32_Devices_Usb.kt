@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.usb

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(34)

class ALTERNATE_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var InterfaceNumber: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AlternateInterfaceNumber: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

const val DEVICE_SPEED: UInt = 0x1u

const val LowSpeed: UInt = 0x1u

const val FullSpeed: UInt = 0x2u

const val HighSpeed: UInt = 0x3u

const val IOCTL_GENERICUSBFN_TRANSFER_IN: UInt = 0x22c00du

const val IOCTL_GENERICUSBFN_TRANSFER_IN_APPEND_ZERO_PKT: UInt = 0x22c011u

const val IOCTL_GENERICUSBFN_TRANSFER_OUT: UInt = 0x22c016u

const val IOCTL_GENERICUSBFN_CONTROL_STATUS_HANDSHAKE_IN: UInt = 0x22c018u

const val IOCTL_GENERICUSBFN_CONTROL_STATUS_HANDSHAKE_OUT: UInt = 0x22c01cu

const val IOCTL_GENERICUSBFN_GET_CLASS_INFO: UInt = 0x22c022u

const val IOCTL_GENERICUSBFN_GET_PIPE_STATE: UInt = 0x22c026u

const val IOCTL_GENERICUSBFN_SET_PIPE_STATE: UInt = 0x22c029u

const val IOCTL_GENERICUSBFN_ACTIVATE_USB_BUS: UInt = 0x22c02cu

const val IOCTL_GENERICUSBFN_DEACTIVATE_USB_BUS: UInt = 0x22c030u

const val IOCTL_GENERICUSBFN_BUS_EVENT_NOTIFICATION: UInt = 0x22c036u

const val IOCTL_GENERICUSBFN_GET_CLASS_INFO_EX: UInt = 0x22c03au

const val IOCTL_GENERICUSBFN_GET_INTERFACE_DESCRIPTOR_SET: UInt = 0x22c03eu

const val IOCTL_GENERICUSBFN_REGISTER_USB_STRING: UInt = 0x22c041u

const val USBUSER_VERSION: UInt = 0x4u

const val USBUSER_GET_CONTROLLER_INFO_0: UInt = 0x1u

const val USBUSER_GET_CONTROLLER_DRIVER_KEY: UInt = 0x2u

const val USBUSER_PASS_THRU: UInt = 0x3u

const val USBUSER_GET_POWER_STATE_MAP: UInt = 0x4u

const val USBUSER_GET_BANDWIDTH_INFORMATION: UInt = 0x5u

const val USBUSER_GET_BUS_STATISTICS_0: UInt = 0x6u

const val USBUSER_GET_ROOTHUB_SYMBOLIC_NAME: UInt = 0x7u

const val USBUSER_GET_USB_DRIVER_VERSION: UInt = 0x8u

const val USBUSER_GET_USB2_HW_VERSION: UInt = 0x9u

const val USBUSER_USB_REFRESH_HCT_REG: UInt = 0xau

const val USBUSER_OP_SEND_ONE_PACKET: UInt = 0x10000001u

const val USBUSER_OP_RAW_RESET_PORT: UInt = 0x20000001u

const val USBUSER_OP_OPEN_RAW_DEVICE: UInt = 0x20000002u

const val USBUSER_OP_CLOSE_RAW_DEVICE: UInt = 0x20000003u

const val USBUSER_OP_SEND_RAW_COMMAND: UInt = 0x20000004u

const val USBUSER_SET_ROOTPORT_FEATURE: UInt = 0x20000005u

const val USBUSER_CLEAR_ROOTPORT_FEATURE: UInt = 0x20000006u

const val USBUSER_GET_ROOTPORT_STATUS: UInt = 0x20000007u

const val USBUSER_INVALID_REQUEST: UInt = 0xfffffff0u

const val USBUSER_OP_MASK_DEVONLY_API: UInt = 0x10000000u

const val USBUSER_OP_MASK_HCTEST_API: UInt = 0x20000000u

const val USB_PACKETFLAG_LOW_SPEED: UInt = 0x1u

const val USB_PACKETFLAG_FULL_SPEED: UInt = 0x2u

const val USB_PACKETFLAG_HIGH_SPEED: UInt = 0x4u

const val USB_PACKETFLAG_ASYNC_IN: UInt = 0x8u

const val USB_PACKETFLAG_ASYNC_OUT: UInt = 0x10u

const val USB_PACKETFLAG_ISO_IN: UInt = 0x20u

const val USB_PACKETFLAG_ISO_OUT: UInt = 0x40u

const val USB_PACKETFLAG_SETUP: UInt = 0x80u

const val USB_PACKETFLAG_TOGGLE0: UInt = 0x100u

const val USB_PACKETFLAG_TOGGLE1: UInt = 0x200u

const val USB_HC_FEATURE_FLAG_PORT_POWER_SWITCHING: UInt = 0x1u

const val USB_HC_FEATURE_FLAG_SEL_SUSPEND: UInt = 0x2u

const val USB_HC_FEATURE_LEGACY_BIOS: UInt = 0x4u

const val USB_HC_FEATURE_TIME_SYNC_API: UInt = 0x8u

const val USB_SUBMIT_URB: UInt = 0x0u

const val USB_RESET_PORT: UInt = 0x1u

const val USB_GET_ROOTHUB_PDO: UInt = 0x3u

const val USB_GET_PORT_STATUS: UInt = 0x4u

const val USB_ENABLE_PORT: UInt = 0x5u

const val USB_GET_HUB_COUNT: UInt = 0x6u

const val USB_CYCLE_PORT: UInt = 0x7u

const val USB_GET_HUB_NAME: UInt = 0x8u

const val USB_IDLE_NOTIFICATION: UInt = 0x9u

const val USB_RECORD_FAILURE: UInt = 0xau

const val USB_GET_BUS_INFO: UInt = 0x108u

const val USB_GET_CONTROLLER_NAME: UInt = 0x109u

const val USB_GET_BUSGUID_INFO: UInt = 0x10au

const val USB_GET_PARENT_HUB_INFO: UInt = 0x10bu

const val USB_GET_DEVICE_HANDLE: UInt = 0x10cu

const val USB_GET_DEVICE_HANDLE_EX: UInt = 0x10du

const val USB_GET_TT_DEVICE_HANDLE: UInt = 0x10eu

const val USB_GET_TOPOLOGY_ADDRESS: UInt = 0x10fu

const val USB_IDLE_NOTIFICATION_EX: UInt = 0x110u

const val USB_REQ_GLOBAL_SUSPEND: UInt = 0x111u

const val USB_REQ_GLOBAL_RESUME: UInt = 0x112u

const val USB_GET_HUB_CONFIG_INFO: UInt = 0x113u

const val USB_FAIL_GET_STATUS: UInt = 0x118u

const val USB_REGISTER_COMPOSITE_DEVICE: UInt = 0x0u

const val USB_UNREGISTER_COMPOSITE_DEVICE: UInt = 0x1u

const val USB_REQUEST_REMOTE_WAKE_NOTIFICATION: UInt = 0x2u

const val HCD_GET_STATS_1: UInt = 0xffu

const val HCD_DIAGNOSTIC_MODE_ON: UInt = 0x100u

const val HCD_DIAGNOSTIC_MODE_OFF: UInt = 0x101u

const val HCD_GET_ROOT_HUB_NAME: UInt = 0x102u

const val HCD_GET_DRIVERKEY_NAME: UInt = 0x109u

const val HCD_GET_STATS_2: UInt = 0x10au

const val HCD_DISABLE_PORT: UInt = 0x10cu

const val HCD_ENABLE_PORT: UInt = 0x10du

const val HCD_USER_REQUEST: UInt = 0x10eu

const val HCD_TRACE_READ_REQUEST: UInt = 0x113u

const val USB_GET_NODE_INFORMATION: UInt = 0x102u

const val USB_GET_NODE_CONNECTION_INFORMATION: UInt = 0x103u

const val USB_GET_DESCRIPTOR_FROM_NODE_CONNECTION: UInt = 0x104u

const val USB_GET_NODE_CONNECTION_NAME: UInt = 0x105u

const val USB_DIAG_IGNORE_HUBS_ON: UInt = 0x106u

const val USB_DIAG_IGNORE_HUBS_OFF: UInt = 0x107u

const val USB_GET_NODE_CONNECTION_DRIVERKEY_NAME: UInt = 0x108u

const val USB_GET_HUB_CAPABILITIES: UInt = 0x10fu

const val USB_GET_NODE_CONNECTION_ATTRIBUTES: UInt = 0x110u

const val USB_HUB_CYCLE_PORT: UInt = 0x111u

const val USB_GET_NODE_CONNECTION_INFORMATION_EX: UInt = 0x112u

const val USB_RESET_HUB: UInt = 0x113u

const val USB_GET_HUB_CAPABILITIES_EX: UInt = 0x114u

const val USB_GET_HUB_INFORMATION_EX: UInt = 0x115u

const val USB_GET_PORT_CONNECTOR_PROPERTIES: UInt = 0x116u

const val USB_GET_NODE_CONNECTION_INFORMATION_EX_V2: UInt = 0x117u

const val USB_GET_TRANSPORT_CHARACTERISTICS: UInt = 0x119u

const val USB_REGISTER_FOR_TRANSPORT_CHARACTERISTICS_CHANGE: UInt = 0x11au

const val USB_NOTIFY_ON_TRANSPORT_CHARACTERISTICS_CHANGE: UInt = 0x11bu

const val USB_UNREGISTER_FOR_TRANSPORT_CHARACTERISTICS_CHANGE: UInt = 0x11cu

const val USB_START_TRACKING_FOR_TIME_SYNC: UInt = 0x11du

const val USB_GET_FRAME_NUMBER_AND_QPC_FOR_TIME_SYNC: UInt = 0x11eu

const val USB_STOP_TRACKING_FOR_TIME_SYNC: UInt = 0x11fu

const val USB_GET_DEVICE_CHARACTERISTICS: UInt = 0x120u

const val USB_GET_NODE_CONNECTION_SUPERSPEEDPLUS_INFORMATION: UInt = 0x121u

const val USB_RESERVED_USER_BASE: UInt = 0x400u

val GUID_DEVINTERFACE_USB_HUB: CValue<GUID> get() = guidOf(0xf18a0e88u, 0xc30cu, 0x11d0u, 0x881500a0c906bed8uL)

val GUID_DEVINTERFACE_USB_BILLBOARD: CValue<GUID> get() = guidOf(0x5e9adaefu, 0xf879u, 0x473fu, 0xb8074e5ea77d1b1cuL)

val GUID_DEVINTERFACE_USB_DEVICE: CValue<GUID> get() = guidOf(0xa5dcbf10u, 0x6530u, 0x11d2u, 0x901f00c04fb951eduL)

val GUID_DEVINTERFACE_USB_HOST_CONTROLLER: CValue<GUID> get() = guidOf(0x3abf6f2du, 0x71c4u, 0x462au, 0x8a921e6861e6af27uL)

val GUID_USB_WMI_STD_DATA: CValue<GUID> get() = guidOf(0x4e623b20u, 0xcb14u, 0x11d1u, 0xb33100a0c959bbd2uL)

val GUID_USB_WMI_STD_NOTIFICATION: CValue<GUID> get() = guidOf(0x4e623b20u, 0xcb14u, 0x11d1u, 0xb33100a0c959bbd2uL)

val GUID_USB_WMI_DEVICE_PERF_INFO: CValue<GUID> get() = guidOf(0x66c1aa3cu, 0x499fu, 0x49a0u, 0xa9a561e2359f6407uL)

val GUID_USB_WMI_NODE_INFO: CValue<GUID> get() = guidOf(0x9c179357u, 0xdc7au, 0x4f41u, 0xb66b323b9ddcb5b1uL)

val GUID_USB_WMI_TRACING: CValue<GUID> get() = guidOf(0x3a61881bu, 0xb4e6u, 0x4bf9u, 0xae0f3cd8f394e52fuL)

val GUID_USB_TRANSFER_TRACING: CValue<GUID> get() = guidOf(0x681eb8aau, 0x403du, 0x452cu, 0x9f8af0616fac9540uL)

val GUID_USB_PERFORMANCE_TRACING: CValue<GUID> get() = guidOf(0xd5de77a6u, 0x6ae9u, 0x425cu, 0xb1e2f5615fd348a9uL)

val GUID_USB_WMI_SURPRISE_REMOVAL_NOTIFICATION: CValue<GUID> get() = guidOf(0x9bbbf831u, 0xa2f2u, 0x43b4u, 0x96d186944b5914b3uL)

const val FILE_DEVICE_USB: UInt = 0x22u

const val BMREQUEST_HOST_TO_DEVICE: UInt = 0x0u

const val BMREQUEST_DEVICE_TO_HOST: UInt = 0x1u

const val BMREQUEST_STANDARD: UInt = 0x0u

const val BMREQUEST_CLASS: UInt = 0x1u

const val BMREQUEST_VENDOR: UInt = 0x2u

const val BMREQUEST_TO_DEVICE: UInt = 0x0u

const val BMREQUEST_TO_INTERFACE: UInt = 0x1u

const val BMREQUEST_TO_ENDPOINT: UInt = 0x2u

const val BMREQUEST_TO_OTHER: UInt = 0x3u

const val USB_REQUEST_GET_STATUS: UInt = 0x0u

const val USB_REQUEST_CLEAR_FEATURE: UInt = 0x1u

const val USB_REQUEST_SET_FEATURE: UInt = 0x3u

const val USB_REQUEST_SET_ADDRESS: UInt = 0x5u

const val USB_REQUEST_GET_DESCRIPTOR: UInt = 0x6u

const val USB_REQUEST_SET_DESCRIPTOR: UInt = 0x7u

const val USB_REQUEST_GET_CONFIGURATION: UInt = 0x8u

const val USB_REQUEST_SET_CONFIGURATION: UInt = 0x9u

const val USB_REQUEST_GET_INTERFACE: UInt = 0xau

const val USB_REQUEST_SET_INTERFACE: UInt = 0xbu

const val USB_REQUEST_SYNC_FRAME: UInt = 0xcu

const val USB_REQUEST_GET_FIRMWARE_STATUS: UInt = 0x1au

const val USB_REQUEST_SET_FIRMWARE_STATUS: UInt = 0x1bu

const val USB_GET_FIRMWARE_ALLOWED_OR_DISALLOWED_STATE: UInt = 0x0u

const val USB_GET_FIRMWARE_HASH: UInt = 0x1u

const val USB_DEVICE_FIRMWARE_HASH_LENGTH: UInt = 0x20u

const val USB_DISALLOW_FIRMWARE_UPDATE: UInt = 0x0u

const val USB_ALLOW_FIRMWARE_UPDATE: UInt = 0x1u

const val USB_REQUEST_SET_SEL: UInt = 0x30u

const val USB_REQUEST_ISOCH_DELAY: UInt = 0x31u

const val USB_DEVICE_DESCRIPTOR_TYPE: UInt = 0x1u

const val USB_CONFIGURATION_DESCRIPTOR_TYPE: UInt = 0x2u

const val USB_STRING_DESCRIPTOR_TYPE: UInt = 0x3u

const val USB_INTERFACE_DESCRIPTOR_TYPE: UInt = 0x4u

const val USB_ENDPOINT_DESCRIPTOR_TYPE: UInt = 0x5u

const val USB_DEVICE_QUALIFIER_DESCRIPTOR_TYPE: UInt = 0x6u

const val USB_OTHER_SPEED_CONFIGURATION_DESCRIPTOR_TYPE: UInt = 0x7u

const val USB_INTERFACE_POWER_DESCRIPTOR_TYPE: UInt = 0x8u

const val EUSB2_ISOCH_ENDPOINT_COMPANION_DESCRIPTOR_TYPE: UInt = 0x12u

const val USB_OTG_DESCRIPTOR_TYPE: UInt = 0x9u

const val USB_DEBUG_DESCRIPTOR_TYPE: UInt = 0xau

const val USB_INTERFACE_ASSOCIATION_DESCRIPTOR_TYPE: UInt = 0xbu

const val USB_BOS_DESCRIPTOR_TYPE: UInt = 0xfu

const val USB_DEVICE_CAPABILITY_DESCRIPTOR_TYPE: UInt = 0x10u

const val USB_SUPERSPEED_ENDPOINT_COMPANION_DESCRIPTOR_TYPE: UInt = 0x30u

const val USB_SUPERSPEEDPLUS_ISOCH_ENDPOINT_COMPANION_DESCRIPTOR_TYPE: UInt = 0x31u

const val USB_RESERVED_DESCRIPTOR_TYPE: UInt = 0x6u

const val USB_CONFIG_POWER_DESCRIPTOR_TYPE: UInt = 0x7u

const val USB_FEATURE_ENDPOINT_STALL: UInt = 0x0u

const val USB_FEATURE_REMOTE_WAKEUP: UInt = 0x1u

const val USB_FEATURE_TEST_MODE: UInt = 0x2u

const val USB_FEATURE_FUNCTION_SUSPEND: UInt = 0x0u

const val USB_FEATURE_U1_ENABLE: UInt = 0x30u

const val USB_FEATURE_U2_ENABLE: UInt = 0x31u

const val USB_FEATURE_LTM_ENABLE: UInt = 0x32u

const val USB_FEATURE_LDM_ENABLE: UInt = 0x35u

const val USB_FEATURE_BATTERY_WAKE_MASK: UInt = 0x28u

const val USB_FEATURE_OS_IS_PD_AWARE: UInt = 0x29u

const val USB_FEATURE_POLICY_MODE: UInt = 0x2au

const val USB_FEATURE_CHARGING_POLICY: UInt = 0x36u

const val USB_CHARGING_POLICY_DEFAULT: UInt = 0x0u

const val USB_CHARGING_POLICY_ICCHPF: UInt = 0x1u

const val USB_CHARGING_POLICY_ICCLPF: UInt = 0x2u

const val USB_CHARGING_POLICY_NO_POWER: UInt = 0x3u

const val USB_STATUS_PORT_STATUS: UInt = 0x0u

const val USB_STATUS_PD_STATUS: UInt = 0x1u

const val USB_STATUS_EXT_PORT_STATUS: UInt = 0x2u

const val USB_GETSTATUS_SELF_POWERED: UInt = 0x1u

const val USB_GETSTATUS_REMOTE_WAKEUP_ENABLED: UInt = 0x2u

const val USB_GETSTATUS_U1_ENABLE: UInt = 0x4u

const val USB_GETSTATUS_U2_ENABLE: UInt = 0x8u

const val USB_GETSTATUS_LTM_ENABLE: UInt = 0x10u

const val USB_DEVICE_CLASS_RESERVED: UInt = 0x0u

const val USB_DEVICE_CLASS_AUDIO: UInt = 0x1u

const val USB_DEVICE_CLASS_COMMUNICATIONS: UInt = 0x2u

const val USB_DEVICE_CLASS_HUMAN_INTERFACE: UInt = 0x3u

const val USB_DEVICE_CLASS_MONITOR: UInt = 0x4u

const val USB_DEVICE_CLASS_PHYSICAL_INTERFACE: UInt = 0x5u

const val USB_DEVICE_CLASS_POWER: UInt = 0x6u

const val USB_DEVICE_CLASS_IMAGE: UInt = 0x6u

const val USB_DEVICE_CLASS_PRINTER: UInt = 0x7u

const val USB_DEVICE_CLASS_STORAGE: UInt = 0x8u

const val USB_DEVICE_CLASS_HUB: UInt = 0x9u

const val USB_DEVICE_CLASS_CDC_DATA: UInt = 0xau

const val USB_DEVICE_CLASS_SMART_CARD: UInt = 0xbu

const val USB_DEVICE_CLASS_CONTENT_SECURITY: UInt = 0xdu

const val USB_DEVICE_CLASS_VIDEO: UInt = 0xeu

const val USB_DEVICE_CLASS_PERSONAL_HEALTHCARE: UInt = 0xfu

const val USB_DEVICE_CLASS_AUDIO_VIDEO: UInt = 0x10u

const val USB_DEVICE_CLASS_BILLBOARD: UInt = 0x11u

const val USB_DEVICE_CLASS_DIAGNOSTIC_DEVICE: UInt = 0xdcu

const val USB_DEVICE_CLASS_WIRELESS_CONTROLLER: UInt = 0xe0u

const val USB_DEVICE_CLASS_MISCELLANEOUS: UInt = 0xefu

const val USB_DEVICE_CLASS_APPLICATION_SPECIFIC: UInt = 0xfeu

const val USB_DEVICE_CLASS_VENDOR_SPECIFIC: UInt = 0xffu

const val USB_DEVICE_CAPABILITY_WIRELESS_USB: UInt = 0x1u

const val USB_DEVICE_CAPABILITY_USB20_EXTENSION: UInt = 0x2u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_USB: UInt = 0x3u

const val USB_DEVICE_CAPABILITY_CONTAINER_ID: UInt = 0x4u

const val USB_DEVICE_CAPABILITY_PLATFORM: UInt = 0x5u

const val USB_DEVICE_CAPABILITY_POWER_DELIVERY: UInt = 0x6u

const val USB_DEVICE_CAPABILITY_BATTERY_INFO: UInt = 0x7u

const val USB_DEVICE_CAPABILITY_PD_CONSUMER_PORT: UInt = 0x8u

const val USB_DEVICE_CAPABILITY_PD_PROVIDER_PORT: UInt = 0x9u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_USB: UInt = 0xau

const val USB_DEVICE_CAPABILITY_PRECISION_TIME_MEASUREMENT: UInt = 0xbu

const val USB_DEVICE_CAPABILITY_BILLBOARD: UInt = 0xdu

const val USB_DEVICE_CAPABILITY_FIRMWARE_STATUS: UInt = 0x11u

const val USB_DEVICE_CAPABILITY_USB20_EXTENSION_BMATTRIBUTES_RESERVED_MASK: UInt = 0xffff00e1u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_BMATTRIBUTES_RESERVED_MASK: UInt = 0xfdu

const val USB_DEVICE_CAPABILITY_SUPERSPEED_BMATTRIBUTES_LTM_CAPABLE: UInt = 0x2u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_SPEEDS_SUPPORTED_RESERVED_MASK: UInt = 0xfff0u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_SPEEDS_SUPPORTED_LOW: UInt = 0x1u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_SPEEDS_SUPPORTED_FULL: UInt = 0x2u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_SPEEDS_SUPPORTED_HIGH: UInt = 0x4u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_SPEEDS_SUPPORTED_SUPER: UInt = 0x8u

const val USB_DEVICE_CAPABILITY_SUPERSPEED_U1_DEVICE_EXIT_MAX_VALUE: UInt = 0xau

const val USB_DEVICE_CAPABILITY_SUPERSPEED_U2_DEVICE_EXIT_MAX_VALUE: UInt = 0x7ffu

const val USB_DEVICE_CAPABILITY_MAX_U1_LATENCY: UInt = 0xau

const val USB_DEVICE_CAPABILITY_MAX_U2_LATENCY: UInt = 0x7ffu

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_LSE_BPS: UInt = 0x0u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_LSE_KBPS: UInt = 0x1u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_LSE_MBPS: UInt = 0x2u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_LSE_GBPS: UInt = 0x3u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_MODE_SYMMETRIC: UInt = 0x0u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_MODE_ASYMMETRIC: UInt = 0x1u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_DIR_RX: UInt = 0x0u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_DIR_TX: UInt = 0x1u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_PROTOCOL_SS: UInt = 0x0u

const val USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED_PROTOCOL_SSP: UInt = 0x1u

val GUID_USB_MSOS20_PLATFORM_CAPABILITY_ID: CValue<GUID> get() = guidOf(0xd8dd60dfu, 0x4589u, 0x4cc7u, 0x9cd2659d9e648a9fuL)

const val USB_CONFIG_POWERED_MASK: UInt = 0xc0u

const val USB_CONFIG_BUS_POWERED: UInt = 0x80u

const val USB_CONFIG_SELF_POWERED: UInt = 0x40u

const val USB_CONFIG_REMOTE_WAKEUP: UInt = 0x20u

const val USB_CONFIG_RESERVED: UInt = 0x1fu

const val USB_ENDPOINT_DIRECTION_MASK: UInt = 0x80u

const val USB_ENDPOINT_ADDRESS_MASK: UInt = 0xfu

const val USB_ENDPOINT_TYPE_MASK: UInt = 0x3u

const val USB_ENDPOINT_TYPE_CONTROL: UInt = 0x0u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS: UInt = 0x1u

const val USB_ENDPOINT_TYPE_BULK: UInt = 0x2u

const val USB_ENDPOINT_TYPE_INTERRUPT: UInt = 0x3u

const val USB_ENDPOINT_TYPE_BULK_RESERVED_MASK: UInt = 0xfcu

const val USB_ENDPOINT_TYPE_CONTROL_RESERVED_MASK: UInt = 0xfcu

const val USB_20_ENDPOINT_TYPE_INTERRUPT_RESERVED_MASK: UInt = 0xfcu

const val USB_30_ENDPOINT_TYPE_INTERRUPT_RESERVED_MASK: UInt = 0xccu

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_RESERVED_MASK: UInt = 0xc0u

const val USB_30_ENDPOINT_TYPE_INTERRUPT_USAGE_MASK: UInt = 0x30u

const val USB_30_ENDPOINT_TYPE_INTERRUPT_USAGE_PERIODIC: UInt = 0x0u

const val USB_30_ENDPOINT_TYPE_INTERRUPT_USAGE_NOTIFICATION: UInt = 0x10u

const val USB_30_ENDPOINT_TYPE_INTERRUPT_USAGE_RESERVED10: UInt = 0x20u

const val USB_30_ENDPOINT_TYPE_INTERRUPT_USAGE_RESERVED11: UInt = 0x30u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_SYNCHRONIZATION_MASK: UInt = 0xcu

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_SYNCHRONIZATION_NO_SYNCHRONIZATION: UInt = 0x0u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_SYNCHRONIZATION_ASYNCHRONOUS: UInt = 0x4u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_SYNCHRONIZATION_ADAPTIVE: UInt = 0x8u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_SYNCHRONIZATION_SYNCHRONOUS: UInt = 0xcu

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_USAGE_MASK: UInt = 0x30u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_USAGE_DATA_ENDOINT: UInt = 0x0u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_USAGE_FEEDBACK_ENDPOINT: UInt = 0x10u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_USAGE_IMPLICIT_FEEDBACK_DATA_ENDPOINT: UInt = 0x20u

const val USB_ENDPOINT_TYPE_ISOCHRONOUS_USAGE_RESERVED: UInt = 0x30u

const val USB_ENDPOINT_SUPERSPEED_BULK_MAX_PACKET_SIZE: UInt = 0x400u

const val USB_ENDPOINT_SUPERSPEED_CONTROL_MAX_PACKET_SIZE: UInt = 0x200u

const val USB_ENDPOINT_SUPERSPEED_ISO_MAX_PACKET_SIZE: UInt = 0x400u

const val USB_ENDPOINT_SUPERSPEED_INTERRUPT_MAX_PACKET_SIZE: UInt = 0x400u

const val MAXIMUM_USB_STRING_LENGTH: UInt = 0xffu

const val USB_SUPERSPEED_ISOCHRONOUS_MAX_MULTIPLIER: UInt = 0x2u

const val USB_SUPERSPEEDPLUS_ISOCHRONOUS_MIN_BYTESPERINTERVAL: UInt = 0xc001u

const val USB_SUPERSPEEDPLUS_ISOCHRONOUS_MAX_BYTESPERINTERVAL: UInt = 0xffffffu

const val USB_HIGHSPEED_EUSB2_ISOCHRONOUS_MIN_BYTESPERINTERVAL: UInt = 0xc01u

const val USB_HIGHSPEED_EUSB2_ISOCHRONOUS_MAX_BYTESPERINTERVAL: UInt = 0x1800u

const val USB_20_HUB_DESCRIPTOR_TYPE: UInt = 0x29u

const val USB_30_HUB_DESCRIPTOR_TYPE: UInt = 0x2au

const val USB_REQUEST_GET_STATE: UInt = 0x2u

const val USB_REQUEST_CLEAR_TT_BUFFER: UInt = 0x8u

const val USB_REQUEST_RESET_TT: UInt = 0x9u

const val USB_REQUEST_GET_TT_STATE: UInt = 0xau

const val USB_REQUEST_STOP_TT: UInt = 0xbu

const val USB_REQUEST_SET_HUB_DEPTH: UInt = 0xcu

const val USB_REQUEST_GET_PORT_ERR_COUNT: UInt = 0xdu

const val USB_PORT_STATUS_CONNECT: UInt = 0x1u

const val USB_PORT_STATUS_ENABLE: UInt = 0x2u

const val USB_PORT_STATUS_SUSPEND: UInt = 0x4u

const val USB_PORT_STATUS_OVER_CURRENT: UInt = 0x8u

const val USB_PORT_STATUS_RESET: UInt = 0x10u

const val USB_PORT_STATUS_POWER: UInt = 0x100u

const val USB_PORT_STATUS_LOW_SPEED: UInt = 0x200u

const val USB_PORT_STATUS_HIGH_SPEED: UInt = 0x400u

const val PORT_LINK_STATE_U0: UInt = 0x0u

const val PORT_LINK_STATE_U1: UInt = 0x1u

const val PORT_LINK_STATE_U2: UInt = 0x2u

const val PORT_LINK_STATE_U3: UInt = 0x3u

const val PORT_LINK_STATE_DISABLED: UInt = 0x4u

const val PORT_LINK_STATE_RX_DETECT: UInt = 0x5u

const val PORT_LINK_STATE_INACTIVE: UInt = 0x6u

const val PORT_LINK_STATE_POLLING: UInt = 0x7u

const val PORT_LINK_STATE_RECOVERY: UInt = 0x8u

const val PORT_LINK_STATE_HOT_RESET: UInt = 0x9u

const val PORT_LINK_STATE_COMPLIANCE_MODE: UInt = 0xau

const val PORT_LINK_STATE_LOOPBACK: UInt = 0xbu

const val PORT_LINK_STATE_TEST_MODE: UInt = 0xbu

const val USB_FEATURE_INTERFACE_POWER_D0: UInt = 0x2u

const val USB_FEATURE_INTERFACE_POWER_D1: UInt = 0x3u

const val USB_FEATURE_INTERFACE_POWER_D2: UInt = 0x4u

const val USB_FEATURE_INTERFACE_POWER_D3: UInt = 0x5u

const val USB_SUPPORT_D0_COMMAND: UInt = 0x1u

const val USB_SUPPORT_D1_COMMAND: UInt = 0x2u

const val USB_SUPPORT_D2_COMMAND: UInt = 0x4u

const val USB_SUPPORT_D3_COMMAND: UInt = 0x8u

const val USB_SUPPORT_D1_WAKEUP: UInt = 0x10u

const val USB_SUPPORT_D2_WAKEUP: UInt = 0x20u

const val USBDI_VERSION: UInt = 0x600u

const val USB_PORTATTR_NO_CONNECTOR: UInt = 0x1u

const val USB_PORTATTR_SHARED_USB2: UInt = 0x2u

const val USB_PORTATTR_MINI_CONNECTOR: UInt = 0x4u

const val USB_PORTATTR_OEM_CONNECTOR: UInt = 0x8u

const val USB_PORTATTR_OWNED_BY_CC: UInt = 0x1000000u

const val USB_PORTATTR_NO_OVERCURRENT_UI: UInt = 0x2000000u

const val USB_DEFAULT_DEVICE_ADDRESS: UInt = 0x0u

const val USB_DEFAULT_ENDPOINT_ADDRESS: UInt = 0x0u

const val USB_DEFAULT_MAX_PACKET: UInt = 0x40u

const val URB_FUNCTION_SELECT_CONFIGURATION: UInt = 0x0u

const val URB_FUNCTION_SELECT_INTERFACE: UInt = 0x1u

const val URB_FUNCTION_ABORT_PIPE: UInt = 0x2u

const val URB_FUNCTION_TAKE_FRAME_LENGTH_CONTROL: UInt = 0x3u

const val URB_FUNCTION_RELEASE_FRAME_LENGTH_CONTROL: UInt = 0x4u

const val URB_FUNCTION_GET_FRAME_LENGTH: UInt = 0x5u

const val URB_FUNCTION_SET_FRAME_LENGTH: UInt = 0x6u

const val URB_FUNCTION_GET_CURRENT_FRAME_NUMBER: UInt = 0x7u

const val URB_FUNCTION_CONTROL_TRANSFER: UInt = 0x8u

const val URB_FUNCTION_BULK_OR_INTERRUPT_TRANSFER: UInt = 0x9u

const val URB_FUNCTION_ISOCH_TRANSFER: UInt = 0xau

const val URB_FUNCTION_GET_DESCRIPTOR_FROM_DEVICE: UInt = 0xbu

const val URB_FUNCTION_SET_DESCRIPTOR_TO_DEVICE: UInt = 0xcu

const val URB_FUNCTION_SET_FEATURE_TO_DEVICE: UInt = 0xdu

const val URB_FUNCTION_SET_FEATURE_TO_INTERFACE: UInt = 0xeu

const val URB_FUNCTION_SET_FEATURE_TO_ENDPOINT: UInt = 0xfu

const val URB_FUNCTION_CLEAR_FEATURE_TO_DEVICE: UInt = 0x10u

const val URB_FUNCTION_CLEAR_FEATURE_TO_INTERFACE: UInt = 0x11u

const val URB_FUNCTION_CLEAR_FEATURE_TO_ENDPOINT: UInt = 0x12u

const val URB_FUNCTION_GET_STATUS_FROM_DEVICE: UInt = 0x13u

const val URB_FUNCTION_GET_STATUS_FROM_INTERFACE: UInt = 0x14u

const val URB_FUNCTION_GET_STATUS_FROM_ENDPOINT: UInt = 0x15u

const val URB_FUNCTION_RESERVED_0X0016: UInt = 0x16u

const val URB_FUNCTION_VENDOR_DEVICE: UInt = 0x17u

const val URB_FUNCTION_VENDOR_INTERFACE: UInt = 0x18u

const val URB_FUNCTION_VENDOR_ENDPOINT: UInt = 0x19u

const val URB_FUNCTION_CLASS_DEVICE: UInt = 0x1au

const val URB_FUNCTION_CLASS_INTERFACE: UInt = 0x1bu

const val URB_FUNCTION_CLASS_ENDPOINT: UInt = 0x1cu

const val URB_FUNCTION_RESERVE_0X001D: UInt = 0x1du

const val URB_FUNCTION_SYNC_RESET_PIPE_AND_CLEAR_STALL: UInt = 0x1eu

const val URB_FUNCTION_CLASS_OTHER: UInt = 0x1fu

const val URB_FUNCTION_VENDOR_OTHER: UInt = 0x20u

const val URB_FUNCTION_GET_STATUS_FROM_OTHER: UInt = 0x21u

const val URB_FUNCTION_CLEAR_FEATURE_TO_OTHER: UInt = 0x22u

const val URB_FUNCTION_SET_FEATURE_TO_OTHER: UInt = 0x23u

const val URB_FUNCTION_GET_DESCRIPTOR_FROM_ENDPOINT: UInt = 0x24u

const val URB_FUNCTION_SET_DESCRIPTOR_TO_ENDPOINT: UInt = 0x25u

const val URB_FUNCTION_GET_CONFIGURATION: UInt = 0x26u

const val URB_FUNCTION_GET_INTERFACE: UInt = 0x27u

const val URB_FUNCTION_GET_DESCRIPTOR_FROM_INTERFACE: UInt = 0x28u

const val URB_FUNCTION_SET_DESCRIPTOR_TO_INTERFACE: UInt = 0x29u

const val URB_FUNCTION_RESERVE_0X002B: UInt = 0x2bu

const val URB_FUNCTION_RESERVE_0X002C: UInt = 0x2cu

const val URB_FUNCTION_RESERVE_0X002D: UInt = 0x2du

const val URB_FUNCTION_RESERVE_0X002E: UInt = 0x2eu

const val URB_FUNCTION_RESERVE_0X002F: UInt = 0x2fu

const val URB_FUNCTION_GET_MS_FEATURE_DESCRIPTOR: UInt = 0x2au

const val URB_FUNCTION_SYNC_RESET_PIPE: UInt = 0x30u

const val URB_FUNCTION_SYNC_CLEAR_STALL: UInt = 0x31u

const val URB_FUNCTION_CONTROL_TRANSFER_EX: UInt = 0x32u

const val URB_FUNCTION_RESERVE_0X0033: UInt = 0x33u

const val URB_FUNCTION_RESERVE_0X0034: UInt = 0x34u

const val URB_FUNCTION_OPEN_STATIC_STREAMS: UInt = 0x35u

const val URB_FUNCTION_CLOSE_STATIC_STREAMS: UInt = 0x36u

const val URB_FUNCTION_BULK_OR_INTERRUPT_TRANSFER_USING_CHAINED_MDL: UInt = 0x37u

const val URB_FUNCTION_ISOCH_TRANSFER_USING_CHAINED_MDL: UInt = 0x38u

const val URB_FUNCTION_GET_ISOCH_PIPE_TRANSFER_PATH_DELAYS: UInt = 0x3du

const val URB_FUNCTION_RESET_PIPE: UInt = 0x1eu

const val USBD_SHORT_TRANSFER_OK: UInt = 0x2u

const val USBD_START_ISO_TRANSFER_ASAP: UInt = 0x4u

const val USBD_DEFAULT_PIPE_TRANSFER: UInt = 0x8u

const val USBD_TRANSFER_DIRECTION_OUT: UInt = 0x0u

const val USBD_TRANSFER_DIRECTION_IN: UInt = 0x1u

const val USBD_TRANSFER_DIRECTION: UInt = 0x1u

const val USBD_ISO_START_FRAME_RANGE: UInt = 0x400u

const val USBD_DEFAULT_MAXIMUM_TRANSFER_SIZE: UInt = 0xffffffffu

const val USBD_PF_CHANGE_MAX_PACKET: UInt = 0x1u

const val USBD_PF_SHORT_PACKET_OPT: UInt = 0x2u

const val USBD_PF_ENABLE_RT_THREAD_ACCESS: UInt = 0x4u

const val USBD_PF_MAP_ADD_TRANSFERS: UInt = 0x8u

const val USBD_PF_VIDEO_PRIORITY: UInt = 0x10u

const val USBD_PF_VOICE_PRIORITY: UInt = 0x20u

const val USBD_PF_INTERACTIVE_PRIORITY: UInt = 0x30u

const val USBD_PF_PRIORITY_MASK: UInt = 0xf0u

const val USBD_PF_HANDLES_SSP_HIGH_BANDWIDTH_ISOCH: UInt = 0x100u

const val USBD_PF_SSP_HIGH_BANDWIDTH_ISOCH: UInt = 0x10000u

const val OS_STRING_DESCRIPTOR_INDEX: UInt = 0xeeu

const val MS_GENRE_DESCRIPTOR_INDEX: UInt = 0x1u

const val MS_POWER_DESCRIPTOR_INDEX: UInt = 0x2u

const val MS_OS_STRING_SIGNATURE: String = "MSFT100"

const val MS_OS_FLAGS_CONTAINERID: UInt = 0x2u

const val URB_OPEN_STATIC_STREAMS_VERSION_100: UInt = 0x100u

const val USB4_MAX_DEPTH: UInt = 0x6u

const val USB4_CONFIGURATION_REGISTERS_DW_LENGTH: UInt = 0x3cu

val USB4_HRD_DEBUG_INTERFACE: CValue<GUID> get() = guidOf(0x981fca05u, 0x60d3u, 0x4bb3u, 0x898e497c580c4fb3uL)

const val USB4_HRD_DEBUG_INTERFACE_REFERENCE_STRING: String = "\\DEBUGINTERFACE"

const val USB4_HRD_DEBUG_FUNCTION_READ_CONFIGURATION_SPACE: UInt = 0x46bu

const val IOCTL_USB4_HRD_DEBUG_READ_CONFIGURATION_SPACE: UInt = 0x6011acu

const val KREGUSBFNENUMPATH: String = "\\Registry\\Machine\\SYSTEM\\CurrentControlSet\\Control\\USBFN\\"

const val UREGUSBFNENUMPATH: String = "HKEY_LOCAL_MACHINE\\SYSTEM\\CurrentControlSet\\Control\\USBFN\\"

const val KREGMANUSBFNENUMPATH: String = "\\Registry\\Machine\\SYSTEM\\CurrentControlSet\\Control\\ManufacturingMode\\Current\\USBFN\\"

const val UREGMANUSBFNENUMPATH: String = "HKEY_LOCAL_MACHINE\\SYSTEM\\CurrentControlSet\\Control\\ManufacturingMode\\Current\\USBFN\\"

const val MAX_NUM_USBFN_ENDPOINTS: UInt = 0xfu

const val MAX_CONFIGURATION_NAME_LENGTH: UInt = 0x28u

const val MAX_USB_STRING_LENGTH: UInt = 0xffu

const val MAX_SUPPORTED_CONFIGURATIONS: UInt = 0xcu

const val USBFN_INTERRUPT_ENDPOINT_SIZE_NOT_UPDATEABLE_MASK: UInt = 0x80u

const val USB_TEST_MODE_TEST_J: UInt = 0x1u

const val USB_TEST_MODE_TEST_K: UInt = 0x2u

const val USB_TEST_MODE_TEST_SE0_NAK: UInt = 0x3u

const val USB_TEST_MODE_TEST_PACKET: UInt = 0x4u

const val USB_TEST_MODE_TEST_FORCE_ENABLE: UInt = 0x5u

const val MAX_INTERFACE_NAME_LENGTH: UInt = 0x28u

const val MAX_ALTERNATE_NAME_LENGTH: UInt = 0x28u

const val MAX_ASSOCIATION_NAME_LENGTH: UInt = 0x28u

const val IOCTL_INTERNAL_USB_SUBMIT_URB: UInt = 0x220003u

const val IOCTL_INTERNAL_USB_RESET_PORT: UInt = 0x220007u

const val IOCTL_INTERNAL_USB_GET_ROOTHUB_PDO: UInt = 0x22000fu

const val USBD_PORT_ENABLED: UInt = 0x1u

const val USBD_PORT_CONNECTED: UInt = 0x2u

const val IOCTL_INTERNAL_USB_GET_PORT_STATUS: UInt = 0x220013u

const val IOCTL_INTERNAL_USB_ENABLE_PORT: UInt = 0x220017u

const val IOCTL_INTERNAL_USB_GET_HUB_COUNT: UInt = 0x22001bu

const val IOCTL_INTERNAL_USB_CYCLE_PORT: UInt = 0x22001fu

const val IOCTL_INTERNAL_USB_GET_HUB_NAME: UInt = 0x220020u

const val IOCTL_INTERNAL_USB_GET_BUS_INFO: UInt = 0x220420u

const val IOCTL_INTERNAL_USB_GET_CONTROLLER_NAME: UInt = 0x220424u

const val IOCTL_INTERNAL_USB_GET_BUSGUID_INFO: UInt = 0x220428u

const val IOCTL_INTERNAL_USB_GET_PARENT_HUB_INFO: UInt = 0x22042cu

const val IOCTL_INTERNAL_USB_SUBMIT_IDLE_NOTIFICATION: UInt = 0x220027u

const val IOCTL_INTERNAL_USB_GET_DEVICE_HANDLE: UInt = 0x220433u

const val IOCTL_INTERNAL_USB_NOTIFY_IDLE_READY: UInt = 0x220443u

const val IOCTL_INTERNAL_USB_REQ_GLOBAL_SUSPEND: UInt = 0x220447u

const val IOCTL_INTERNAL_USB_REQ_GLOBAL_RESUME: UInt = 0x22044bu

const val IOCTL_INTERNAL_USB_RECORD_FAILURE: UInt = 0x22002bu

const val IOCTL_INTERNAL_USB_GET_DEVICE_HANDLE_EX: UInt = 0x220437u

const val IOCTL_INTERNAL_USB_GET_TT_DEVICE_HANDLE: UInt = 0x22043bu

const val IOCTL_INTERNAL_USB_GET_TOPOLOGY_ADDRESS: UInt = 0x22043fu

const val IOCTL_INTERNAL_USB_GET_DEVICE_CONFIG_INFO: UInt = 0x22044fu

const val IOCTL_INTERNAL_USB_REGISTER_COMPOSITE_DEVICE: UInt = 0x490003u

const val IOCTL_INTERNAL_USB_UNREGISTER_COMPOSITE_DEVICE: UInt = 0x490007u

const val IOCTL_INTERNAL_USB_REQUEST_REMOTE_WAKE_NOTIFICATION: UInt = 0x49000bu

const val IOCTL_INTERNAL_USB_FAIL_GET_STATUS_FROM_DEVICE: UInt = 0x220463u

const val IOCTL_USB_HCD_GET_STATS_1: UInt = 0x2203fcu

const val IOCTL_USB_HCD_GET_STATS_2: UInt = 0x220428u

const val IOCTL_USB_HCD_DISABLE_PORT: UInt = 0x220430u

const val IOCTL_USB_HCD_ENABLE_PORT: UInt = 0x220434u

const val IOCTL_USB_DIAGNOSTIC_MODE_ON: UInt = 0x220400u

const val IOCTL_USB_DIAGNOSTIC_MODE_OFF: UInt = 0x220404u

const val IOCTL_USB_GET_ROOT_HUB_NAME: UInt = 0x220408u

const val IOCTL_GET_HCD_DRIVERKEY_NAME: UInt = 0x220424u

const val IOCTL_USB_GET_NODE_INFORMATION: UInt = 0x220408u

const val IOCTL_USB_GET_NODE_CONNECTION_INFORMATION: UInt = 0x22040cu

const val IOCTL_USB_GET_DESCRIPTOR_FROM_NODE_CONNECTION: UInt = 0x220410u

const val IOCTL_USB_GET_NODE_CONNECTION_NAME: UInt = 0x220414u

const val IOCTL_USB_DIAG_IGNORE_HUBS_ON: UInt = 0x220418u

const val IOCTL_USB_DIAG_IGNORE_HUBS_OFF: UInt = 0x22041cu

const val IOCTL_USB_GET_NODE_CONNECTION_DRIVERKEY_NAME: UInt = 0x220420u

const val IOCTL_USB_GET_HUB_CAPABILITIES: UInt = 0x22043cu

const val IOCTL_USB_HUB_CYCLE_PORT: UInt = 0x220444u

const val IOCTL_USB_GET_NODE_CONNECTION_ATTRIBUTES: UInt = 0x220440u

const val IOCTL_USB_GET_NODE_CONNECTION_INFORMATION_EX: UInt = 0x220448u

const val IOCTL_USB_RESET_HUB: UInt = 0x22044cu

const val IOCTL_USB_GET_HUB_CAPABILITIES_EX: UInt = 0x220450u

const val IOCTL_USB_GET_HUB_INFORMATION_EX: UInt = 0x220454u

const val IOCTL_USB_GET_PORT_CONNECTOR_PROPERTIES: UInt = 0x220458u

const val IOCTL_USB_GET_NODE_CONNECTION_INFORMATION_EX_V2: UInt = 0x22045cu

const val IOCTL_USB_GET_TRANSPORT_CHARACTERISTICS: UInt = 0x220464u

const val IOCTL_USB_REGISTER_FOR_TRANSPORT_CHARACTERISTICS_CHANGE: UInt = 0x220468u

const val IOCTL_USB_NOTIFY_ON_TRANSPORT_CHARACTERISTICS_CHANGE: UInt = 0x22046cu

const val IOCTL_USB_UNREGISTER_FOR_TRANSPORT_CHARACTERISTICS_CHANGE: UInt = 0x220470u

const val IOCTL_USB_START_TRACKING_FOR_TIME_SYNC: UInt = 0x220474u

const val IOCTL_USB_GET_FRAME_NUMBER_AND_QPC_FOR_TIME_SYNC: UInt = 0x220478u

const val IOCTL_USB_STOP_TRACKING_FOR_TIME_SYNC: UInt = 0x22047cu

const val IOCTL_USB_GET_DEVICE_CHARACTERISTICS: UInt = 0x220480u

const val IOCTL_USB_GET_NODE_CONNECTION_SUPERSPEEDPLUS_INFORMATION: UInt = 0x220484u

const val WMI_USB_DRIVER_INFORMATION: UInt = 0x0u

const val WMI_USB_DRIVER_NOTIFICATION: UInt = 0x1u

const val WMI_USB_POWER_DEVICE_ENABLE: UInt = 0x2u

const val WMI_USB_HUB_NODE_INFORMATION: UInt = 0x4u

const val WMI_USB_PERFORMANCE_INFORMATION: UInt = 0x1u

const val WMI_USB_DEVICE_NODE_INFORMATION: UInt = 0x2u

const val USB_TRANSPORT_CHARACTERISTICS_VERSION_1: UInt = 0x1u

const val USB_TRANSPORT_CHARACTERISTICS_LATENCY_AVAILABLE: UInt = 0x1u

const val USB_TRANSPORT_CHARACTERISTICS_BANDWIDTH_AVAILABLE: UInt = 0x2u

const val USB_REGISTER_FOR_TRANSPORT_LATENCY_CHANGE: UInt = 0x1u

const val USB_REGISTER_FOR_TRANSPORT_BANDWIDTH_CHANGE: UInt = 0x2u

const val USB_DEVICE_CHARACTERISTICS_VERSION_1: UInt = 0x1u

const val USB_DEVICE_CHARACTERISTICS_MAXIMUM_PATH_DELAYS_AVAILABLE: UInt = 0x1u

const val MAX_NUM_PIPES: UInt = 0x8u

const val BULKIN_FLAG: UInt = 0x80u

const val FILE_DEVICE_USB_SCAN: UInt = 0x8000u

const val IOCTL_INDEX: UInt = 0x800u

const val IOCTL_GET_VERSION: UInt = 0x80002000u

const val IOCTL_CANCEL_IO: UInt = 0x80002004u

const val IOCTL_WAIT_ON_DEVICE_EVENT: UInt = 0x80002008u

const val IOCTL_READ_REGISTERS: UInt = 0x8000200cu

const val IOCTL_WRITE_REGISTERS: UInt = 0x80002010u

const val IOCTL_GET_CHANNEL_ALIGN_RQST: UInt = 0x80002014u

const val IOCTL_GET_DEVICE_DESCRIPTOR: UInt = 0x80002018u

const val IOCTL_RESET_PIPE: UInt = 0x8000201cu

const val IOCTL_GET_USB_DESCRIPTOR: UInt = 0x80002020u

const val IOCTL_SEND_USB_REQUEST: UInt = 0x80002024u

const val IOCTL_GET_PIPE_CONFIGURATION: UInt = 0x80002028u

const val IOCTL_SET_TIMEOUT: UInt = 0x8000202cu

const val IOCTL_ABORT_PIPE: UInt = 0x80002004u

val WinUSB_TestGuid: CValue<GUID> get() = guidOf(0xda812bffu, 0x12c3u, 0x46a2u, 0x8e2bdbd3b7834c43uL)

fun WinUsb_Initialize(DeviceHandle: CPointer<*>?, InterfaceHandle: CPointer<*>?): Int = proc(procs, 0, "WINUSB.dll", "WinUsb_Initialize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(DeviceHandle), address(InterfaceHandle))

fun WinUsb_Initialize(DeviceHandle: CValuesRef<*>?, InterfaceHandle: CValuesRef<*>?): Int = memScoped { WinUsb_Initialize(DeviceHandle?.getPointer(this), InterfaceHandle?.getPointer(this)) }

fun WinUsb_Free(InterfaceHandle: CPointer<*>?): Int = proc(procs, 1, "WINUSB.dll", "WinUsb_Free").toCPointer<CFunction<(Long) -> Int>>()!!(address(InterfaceHandle))

fun WinUsb_Free(InterfaceHandle: CValuesRef<*>?): Int = memScoped { WinUsb_Free(InterfaceHandle?.getPointer(this)) }

fun WinUsb_GetAssociatedInterface(InterfaceHandle: CPointer<*>?, AssociatedInterfaceIndex: UByte, AssociatedInterfaceHandle: CPointer<*>?): Int = proc(procs, 2, "WINUSB.dll", "WinUsb_GetAssociatedInterface").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InterfaceHandle), AssociatedInterfaceIndex.toInt(), address(AssociatedInterfaceHandle))

fun WinUsb_GetAssociatedInterface(InterfaceHandle: CValuesRef<*>?, AssociatedInterfaceIndex: UByte, AssociatedInterfaceHandle: CValuesRef<*>?): Int = memScoped { WinUsb_GetAssociatedInterface(InterfaceHandle?.getPointer(this), AssociatedInterfaceIndex, AssociatedInterfaceHandle?.getPointer(this)) }

fun WinUsb_GetDescriptor(InterfaceHandle: CPointer<*>?, DescriptorType: UByte, Index: UByte, LanguageID: UShort, Buffer: CPointer<*>?, BufferLength: UInt, LengthTransferred: CPointer<*>?): Int = proc(procs, 3, "WINUSB.dll", "WinUsb_GetDescriptor").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(InterfaceHandle), DescriptorType.toInt(), Index.toInt(), LanguageID.toInt(), address(Buffer), BufferLength.toInt(), address(LengthTransferred))

fun WinUsb_GetDescriptor(InterfaceHandle: CValuesRef<*>?, DescriptorType: UByte, Index: UByte, LanguageID: UShort, Buffer: CValuesRef<*>?, BufferLength: UInt, LengthTransferred: CValuesRef<*>?): Int = memScoped { WinUsb_GetDescriptor(InterfaceHandle?.getPointer(this), DescriptorType, Index, LanguageID, Buffer?.getPointer(this), BufferLength, LengthTransferred?.getPointer(this)) }

fun WinUsb_QueryInterfaceSettings(InterfaceHandle: CPointer<*>?, AlternateInterfaceNumber: UByte, UsbAltInterfaceDescriptor: CPointer<*>?): Int = proc(procs, 4, "WINUSB.dll", "WinUsb_QueryInterfaceSettings").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(InterfaceHandle), AlternateInterfaceNumber.toInt(), address(UsbAltInterfaceDescriptor))

fun WinUsb_QueryInterfaceSettings(InterfaceHandle: CValuesRef<*>?, AlternateInterfaceNumber: UByte, UsbAltInterfaceDescriptor: CValuesRef<*>?): Int = memScoped { WinUsb_QueryInterfaceSettings(InterfaceHandle?.getPointer(this), AlternateInterfaceNumber, UsbAltInterfaceDescriptor?.getPointer(this)) }

fun WinUsb_QueryDeviceInformation(InterfaceHandle: CPointer<*>?, InformationType: UInt, BufferLength: CPointer<*>?, Buffer: CPointer<*>?): Int = proc(procs, 5, "WINUSB.dll", "WinUsb_QueryDeviceInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InterfaceHandle), InformationType.toInt(), address(BufferLength), address(Buffer))

fun WinUsb_QueryDeviceInformation(InterfaceHandle: CValuesRef<*>?, InformationType: UInt, BufferLength: CValuesRef<*>?, Buffer: CValuesRef<*>?): Int = memScoped { WinUsb_QueryDeviceInformation(InterfaceHandle?.getPointer(this), InformationType, BufferLength?.getPointer(this), Buffer?.getPointer(this)) }

fun WinUsb_SetCurrentAlternateSetting(InterfaceHandle: CPointer<*>?, SettingNumber: UByte): Int = proc(procs, 6, "WINUSB.dll", "WinUsb_SetCurrentAlternateSetting").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(InterfaceHandle), SettingNumber.toInt())

fun WinUsb_SetCurrentAlternateSetting(InterfaceHandle: CValuesRef<*>?, SettingNumber: UByte): Int = memScoped { WinUsb_SetCurrentAlternateSetting(InterfaceHandle?.getPointer(this), SettingNumber) }

fun WinUsb_GetCurrentAlternateSetting(InterfaceHandle: CPointer<*>?, SettingNumber: CPointer<*>?): Int = proc(procs, 7, "WINUSB.dll", "WinUsb_GetCurrentAlternateSetting").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceHandle), address(SettingNumber))

fun WinUsb_GetCurrentAlternateSetting(InterfaceHandle: CValuesRef<*>?, SettingNumber: CValuesRef<*>?): Int = memScoped { WinUsb_GetCurrentAlternateSetting(InterfaceHandle?.getPointer(this), SettingNumber?.getPointer(this)) }

fun WinUsb_QueryPipe(InterfaceHandle: CPointer<*>?, AlternateInterfaceNumber: UByte, PipeIndex: UByte, PipeInformation: CPointer<*>?): Int = proc(procs, 8, "WINUSB.dll", "WinUsb_QueryPipe").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(InterfaceHandle), AlternateInterfaceNumber.toInt(), PipeIndex.toInt(), address(PipeInformation))

fun WinUsb_QueryPipe(InterfaceHandle: CValuesRef<*>?, AlternateInterfaceNumber: UByte, PipeIndex: UByte, PipeInformation: CValuesRef<*>?): Int = memScoped { WinUsb_QueryPipe(InterfaceHandle?.getPointer(this), AlternateInterfaceNumber, PipeIndex, PipeInformation?.getPointer(this)) }

fun WinUsb_QueryPipeEx(InterfaceHandle: CPointer<*>?, AlternateSettingNumber: UByte, PipeIndex: UByte, PipeInformationEx: CPointer<*>?): Int = proc(procs, 9, "WINUSB.dll", "WinUsb_QueryPipeEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(InterfaceHandle), AlternateSettingNumber.toInt(), PipeIndex.toInt(), address(PipeInformationEx))

fun WinUsb_QueryPipeEx(InterfaceHandle: CValuesRef<*>?, AlternateSettingNumber: UByte, PipeIndex: UByte, PipeInformationEx: CValuesRef<*>?): Int = memScoped { WinUsb_QueryPipeEx(InterfaceHandle?.getPointer(this), AlternateSettingNumber, PipeIndex, PipeInformationEx?.getPointer(this)) }

fun WinUsb_SetPipePolicy(InterfaceHandle: CPointer<*>?, PipeID: UByte, PolicyType: UInt, ValueLength: UInt, Value: CPointer<*>?): Int = proc(procs, 10, "WINUSB.dll", "WinUsb_SetPipePolicy").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt(), PolicyType.toInt(), ValueLength.toInt(), address(Value))

fun WinUsb_SetPipePolicy(InterfaceHandle: CValuesRef<*>?, PipeID: UByte, PolicyType: UInt, ValueLength: UInt, Value: CValuesRef<*>?): Int = memScoped { WinUsb_SetPipePolicy(InterfaceHandle?.getPointer(this), PipeID, PolicyType, ValueLength, Value?.getPointer(this)) }

fun WinUsb_GetPipePolicy(InterfaceHandle: CPointer<*>?, PipeID: UByte, PolicyType: UInt, ValueLength: CPointer<*>?, Value: CPointer<*>?): Int = proc(procs, 11, "WINUSB.dll", "WinUsb_GetPipePolicy").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt(), PolicyType.toInt(), address(ValueLength), address(Value))

fun WinUsb_GetPipePolicy(InterfaceHandle: CValuesRef<*>?, PipeID: UByte, PolicyType: UInt, ValueLength: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { WinUsb_GetPipePolicy(InterfaceHandle?.getPointer(this), PipeID, PolicyType, ValueLength?.getPointer(this), Value?.getPointer(this)) }

fun WinUsb_ReadPipe(InterfaceHandle: CPointer<*>?, PipeID: UByte, Buffer: CPointer<*>?, BufferLength: UInt, LengthTransferred: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 12, "WINUSB.dll", "WinUsb_ReadPipe").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt(), address(Buffer), BufferLength.toInt(), address(LengthTransferred), address(Overlapped))

fun WinUsb_ReadPipe(InterfaceHandle: CValuesRef<*>?, PipeID: UByte, Buffer: CValuesRef<*>?, BufferLength: UInt, LengthTransferred: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_ReadPipe(InterfaceHandle?.getPointer(this), PipeID, Buffer?.getPointer(this), BufferLength, LengthTransferred?.getPointer(this), Overlapped?.getPointer(this)) }

fun WinUsb_WritePipe(InterfaceHandle: CPointer<*>?, PipeID: UByte, Buffer: CPointer<*>?, BufferLength: UInt, LengthTransferred: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 13, "WINUSB.dll", "WinUsb_WritePipe").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt(), address(Buffer), BufferLength.toInt(), address(LengthTransferred), address(Overlapped))

fun WinUsb_WritePipe(InterfaceHandle: CValuesRef<*>?, PipeID: UByte, Buffer: CValuesRef<*>?, BufferLength: UInt, LengthTransferred: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_WritePipe(InterfaceHandle?.getPointer(this), PipeID, Buffer?.getPointer(this), BufferLength, LengthTransferred?.getPointer(this), Overlapped?.getPointer(this)) }

fun WinUsb_ControlTransfer(InterfaceHandle: CPointer<*>?, SetupPacket: CValue<WINUSB_SETUP_PACKET>, Buffer: CPointer<*>?, BufferLength: UInt, LengthTransferred: CPointer<*>?, Overlapped: CPointer<*>?): Int = memScoped { proc(procs, 14, "WINUSB.dll", "WinUsb_ControlTransfer").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(InterfaceHandle), byValue(SetupPacket.getPointer(this), sizeOf<WINUSB_SETUP_PACKET>()), address(Buffer), BufferLength.toInt(), address(LengthTransferred), address(Overlapped)) }

fun WinUsb_ControlTransfer(InterfaceHandle: CValuesRef<*>?, SetupPacket: CValue<WINUSB_SETUP_PACKET>, Buffer: CValuesRef<*>?, BufferLength: UInt, LengthTransferred: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_ControlTransfer(InterfaceHandle?.getPointer(this), SetupPacket, Buffer?.getPointer(this), BufferLength, LengthTransferred?.getPointer(this), Overlapped?.getPointer(this)) }

fun WinUsb_ResetPipe(InterfaceHandle: CPointer<*>?, PipeID: UByte): Int = proc(procs, 15, "WINUSB.dll", "WinUsb_ResetPipe").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt())

fun WinUsb_ResetPipe(InterfaceHandle: CValuesRef<*>?, PipeID: UByte): Int = memScoped { WinUsb_ResetPipe(InterfaceHandle?.getPointer(this), PipeID) }

fun WinUsb_AbortPipe(InterfaceHandle: CPointer<*>?, PipeID: UByte): Int = proc(procs, 16, "WINUSB.dll", "WinUsb_AbortPipe").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt())

fun WinUsb_AbortPipe(InterfaceHandle: CValuesRef<*>?, PipeID: UByte): Int = memScoped { WinUsb_AbortPipe(InterfaceHandle?.getPointer(this), PipeID) }

fun WinUsb_FlushPipe(InterfaceHandle: CPointer<*>?, PipeID: UByte): Int = proc(procs, 17, "WINUSB.dll", "WinUsb_FlushPipe").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt())

fun WinUsb_FlushPipe(InterfaceHandle: CValuesRef<*>?, PipeID: UByte): Int = memScoped { WinUsb_FlushPipe(InterfaceHandle?.getPointer(this), PipeID) }

fun WinUsb_SetPowerPolicy(InterfaceHandle: CPointer<*>?, PolicyType: UInt, ValueLength: UInt, Value: CPointer<*>?): Int = proc(procs, 18, "WINUSB.dll", "WinUsb_SetPowerPolicy").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(InterfaceHandle), PolicyType.toInt(), ValueLength.toInt(), address(Value))

fun WinUsb_SetPowerPolicy(InterfaceHandle: CValuesRef<*>?, PolicyType: UInt, ValueLength: UInt, Value: CValuesRef<*>?): Int = memScoped { WinUsb_SetPowerPolicy(InterfaceHandle?.getPointer(this), PolicyType, ValueLength, Value?.getPointer(this)) }

fun WinUsb_GetPowerPolicy(InterfaceHandle: CPointer<*>?, PolicyType: UInt, ValueLength: CPointer<*>?, Value: CPointer<*>?): Int = proc(procs, 19, "WINUSB.dll", "WinUsb_GetPowerPolicy").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(InterfaceHandle), PolicyType.toInt(), address(ValueLength), address(Value))

fun WinUsb_GetPowerPolicy(InterfaceHandle: CValuesRef<*>?, PolicyType: UInt, ValueLength: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { WinUsb_GetPowerPolicy(InterfaceHandle?.getPointer(this), PolicyType, ValueLength?.getPointer(this), Value?.getPointer(this)) }

fun WinUsb_GetOverlappedResult(InterfaceHandle: CPointer<*>?, lpOverlapped: CPointer<*>?, lpNumberOfBytesTransferred: CPointer<*>?, bWait: Int): Int = proc(procs, 20, "WINUSB.dll", "WinUsb_GetOverlappedResult").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(InterfaceHandle), address(lpOverlapped), address(lpNumberOfBytesTransferred), bWait)

fun WinUsb_GetOverlappedResult(InterfaceHandle: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpNumberOfBytesTransferred: CValuesRef<*>?, bWait: Int): Int = memScoped { WinUsb_GetOverlappedResult(InterfaceHandle?.getPointer(this), lpOverlapped?.getPointer(this), lpNumberOfBytesTransferred?.getPointer(this), bWait) }

fun WinUsb_ParseConfigurationDescriptor(ConfigurationDescriptor: CPointer<*>?, StartPosition: CPointer<*>?, InterfaceNumber: Int, AlternateSetting: Int, InterfaceClass: Int, InterfaceSubClass: Int, InterfaceProtocol: Int): COpaquePointer? = proc(procs, 21, "WINUSB.dll", "WinUsb_ParseConfigurationDescriptor").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Long>>()!!(address(ConfigurationDescriptor), address(StartPosition), InterfaceNumber, AlternateSetting, InterfaceClass, InterfaceSubClass, InterfaceProtocol).toCPointer<COpaque>()

fun WinUsb_ParseConfigurationDescriptor(ConfigurationDescriptor: CValuesRef<*>?, StartPosition: CValuesRef<*>?, InterfaceNumber: Int, AlternateSetting: Int, InterfaceClass: Int, InterfaceSubClass: Int, InterfaceProtocol: Int): COpaquePointer? = memScoped { WinUsb_ParseConfigurationDescriptor(ConfigurationDescriptor?.getPointer(this), StartPosition?.getPointer(this), InterfaceNumber, AlternateSetting, InterfaceClass, InterfaceSubClass, InterfaceProtocol) }

fun WinUsb_ParseDescriptors(DescriptorBuffer: CPointer<*>?, TotalLength: UInt, StartPosition: CPointer<*>?, DescriptorType: Int): COpaquePointer? = proc(procs, 22, "WINUSB.dll", "WinUsb_ParseDescriptors").toCPointer<CFunction<(Long, Int, Long, Int) -> Long>>()!!(address(DescriptorBuffer), TotalLength.toInt(), address(StartPosition), DescriptorType).toCPointer<COpaque>()

fun WinUsb_ParseDescriptors(DescriptorBuffer: CValuesRef<*>?, TotalLength: UInt, StartPosition: CValuesRef<*>?, DescriptorType: Int): COpaquePointer? = memScoped { WinUsb_ParseDescriptors(DescriptorBuffer?.getPointer(this), TotalLength, StartPosition?.getPointer(this), DescriptorType) }

fun WinUsb_GetCurrentFrameNumber(InterfaceHandle: CPointer<*>?, CurrentFrameNumber: CPointer<*>?, TimeStamp: CPointer<*>?): Int = proc(procs, 23, "WINUSB.dll", "WinUsb_GetCurrentFrameNumber").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(InterfaceHandle), address(CurrentFrameNumber), address(TimeStamp))

fun WinUsb_GetCurrentFrameNumber(InterfaceHandle: CValuesRef<*>?, CurrentFrameNumber: CValuesRef<*>?, TimeStamp: CValuesRef<*>?): Int = memScoped { WinUsb_GetCurrentFrameNumber(InterfaceHandle?.getPointer(this), CurrentFrameNumber?.getPointer(this), TimeStamp?.getPointer(this)) }

fun WinUsb_GetAdjustedFrameNumber(CurrentFrameNumber: CPointer<*>?, TimeStamp: Long): Int = proc(procs, 24, "WINUSB.dll", "WinUsb_GetAdjustedFrameNumber").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(CurrentFrameNumber), TimeStamp)

fun WinUsb_GetAdjustedFrameNumber(CurrentFrameNumber: CValuesRef<*>?, TimeStamp: Long): Int = memScoped { WinUsb_GetAdjustedFrameNumber(CurrentFrameNumber?.getPointer(this), TimeStamp) }

fun WinUsb_RegisterIsochBuffer(InterfaceHandle: CPointer<*>?, PipeID: UByte, Buffer: CPointer<*>?, BufferLength: UInt, IsochBufferHandle: CPointer<*>?): Int = proc(procs, 25, "WINUSB.dll", "WinUsb_RegisterIsochBuffer").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(InterfaceHandle), PipeID.toInt(), address(Buffer), BufferLength.toInt(), address(IsochBufferHandle))

fun WinUsb_RegisterIsochBuffer(InterfaceHandle: CValuesRef<*>?, PipeID: UByte, Buffer: CValuesRef<*>?, BufferLength: UInt, IsochBufferHandle: CValuesRef<*>?): Int = memScoped { WinUsb_RegisterIsochBuffer(InterfaceHandle?.getPointer(this), PipeID, Buffer?.getPointer(this), BufferLength, IsochBufferHandle?.getPointer(this)) }

fun WinUsb_UnregisterIsochBuffer(IsochBufferHandle: CPointer<*>?): Int = proc(procs, 26, "WINUSB.dll", "WinUsb_UnregisterIsochBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(IsochBufferHandle))

fun WinUsb_UnregisterIsochBuffer(IsochBufferHandle: CValuesRef<*>?): Int = memScoped { WinUsb_UnregisterIsochBuffer(IsochBufferHandle?.getPointer(this)) }

fun WinUsb_WriteIsochPipe(BufferHandle: CPointer<*>?, Offset: UInt, Length: UInt, FrameNumber: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 27, "WINUSB.dll", "WinUsb_WriteIsochPipe").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(BufferHandle), Offset.toInt(), Length.toInt(), address(FrameNumber), address(Overlapped))

fun WinUsb_WriteIsochPipe(BufferHandle: CValuesRef<*>?, Offset: UInt, Length: UInt, FrameNumber: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_WriteIsochPipe(BufferHandle?.getPointer(this), Offset, Length, FrameNumber?.getPointer(this), Overlapped?.getPointer(this)) }

fun WinUsb_ReadIsochPipe(BufferHandle: CPointer<*>?, Offset: UInt, Length: UInt, FrameNumber: CPointer<*>?, NumberOfPackets: UInt, IsoPacketDescriptors: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 28, "WINUSB.dll", "WinUsb_ReadIsochPipe").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(BufferHandle), Offset.toInt(), Length.toInt(), address(FrameNumber), NumberOfPackets.toInt(), address(IsoPacketDescriptors), address(Overlapped))

fun WinUsb_ReadIsochPipe(BufferHandle: CValuesRef<*>?, Offset: UInt, Length: UInt, FrameNumber: CValuesRef<*>?, NumberOfPackets: UInt, IsoPacketDescriptors: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_ReadIsochPipe(BufferHandle?.getPointer(this), Offset, Length, FrameNumber?.getPointer(this), NumberOfPackets, IsoPacketDescriptors?.getPointer(this), Overlapped?.getPointer(this)) }

fun WinUsb_WriteIsochPipeAsap(BufferHandle: CPointer<*>?, Offset: UInt, Length: UInt, ContinueStream: Int, Overlapped: CPointer<*>?): Int = proc(procs, 29, "WINUSB.dll", "WinUsb_WriteIsochPipeAsap").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(BufferHandle), Offset.toInt(), Length.toInt(), ContinueStream, address(Overlapped))

fun WinUsb_WriteIsochPipeAsap(BufferHandle: CValuesRef<*>?, Offset: UInt, Length: UInt, ContinueStream: Int, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_WriteIsochPipeAsap(BufferHandle?.getPointer(this), Offset, Length, ContinueStream, Overlapped?.getPointer(this)) }

fun WinUsb_ReadIsochPipeAsap(BufferHandle: CPointer<*>?, Offset: UInt, Length: UInt, ContinueStream: Int, NumberOfPackets: UInt, IsoPacketDescriptors: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 30, "WINUSB.dll", "WinUsb_ReadIsochPipeAsap").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(BufferHandle), Offset.toInt(), Length.toInt(), ContinueStream, NumberOfPackets.toInt(), address(IsoPacketDescriptors), address(Overlapped))

fun WinUsb_ReadIsochPipeAsap(BufferHandle: CValuesRef<*>?, Offset: UInt, Length: UInt, ContinueStream: Int, NumberOfPackets: UInt, IsoPacketDescriptors: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { WinUsb_ReadIsochPipeAsap(BufferHandle?.getPointer(this), Offset, Length, ContinueStream, NumberOfPackets, IsoPacketDescriptors?.getPointer(this), Overlapped?.getPointer(this)) }

fun WinUsb_StartTrackingForTimeSync(InterfaceHandle: CPointer<*>?, StartTrackingInfo: CPointer<*>?): Int = proc(procs, 31, "WINUSB.dll", "WinUsb_StartTrackingForTimeSync").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceHandle), address(StartTrackingInfo))

fun WinUsb_StartTrackingForTimeSync(InterfaceHandle: CValuesRef<*>?, StartTrackingInfo: CValuesRef<*>?): Int = memScoped { WinUsb_StartTrackingForTimeSync(InterfaceHandle?.getPointer(this), StartTrackingInfo?.getPointer(this)) }

fun WinUsb_GetCurrentFrameNumberAndQpc(InterfaceHandle: CPointer<*>?, FrameQpcInfo: CPointer<*>?): Int = proc(procs, 32, "WINUSB.dll", "WinUsb_GetCurrentFrameNumberAndQpc").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceHandle), address(FrameQpcInfo))

fun WinUsb_GetCurrentFrameNumberAndQpc(InterfaceHandle: CValuesRef<*>?, FrameQpcInfo: CValuesRef<*>?): Int = memScoped { WinUsb_GetCurrentFrameNumberAndQpc(InterfaceHandle?.getPointer(this), FrameQpcInfo?.getPointer(this)) }

fun WinUsb_StopTrackingForTimeSync(InterfaceHandle: CPointer<*>?, StopTrackingInfo: CPointer<*>?): Int = proc(procs, 33, "WINUSB.dll", "WinUsb_StopTrackingForTimeSync").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(InterfaceHandle), address(StopTrackingInfo))

fun WinUsb_StopTrackingForTimeSync(InterfaceHandle: CValuesRef<*>?, StopTrackingInfo: CValuesRef<*>?): Int = memScoped { WinUsb_StopTrackingForTimeSync(InterfaceHandle?.getPointer(this), StopTrackingInfo?.getPointer(this)) }

class BM_REQUEST_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _BM(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val s: _BM get() = memberAt(0L)
    var B: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class CHANNEL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var EventChannelSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uReadDataAlignment: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uWriteDataAlignment: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DEVICE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var usVendorId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usProductId: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var usBcdDevice: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var usLanguageId: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class DRV_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var major: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var minor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var internal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EUSB2_ISOCH_ENDPOINT_COMPANION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wMaxPacketSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwBytesPerInterval: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class HCD_ISO_STAT_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    var LateUrbs: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var DoubleBufferedPackets: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TransfersCF_5ms: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var TransfersCF_2ms: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var TransfersCF_1ms: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MaxInterruptLatency: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var BadStartFrame: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var StaleUrbs: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var IsoPacketNotAccesed: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var IsoPacketHWError: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var SmallestUrbPacketCount: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var LargestUrbPacketCount: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var IsoCRC_Error: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var IsoOVERRUN_Error: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var IsoINTERNAL_Error: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var IsoUNKNOWN_Error: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var IsoBytesTransferred: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var LateMissedCount: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var HWIsoMissedCount: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    val Reserved7: CPointer<UIntVar> get() = arrayMemberAt(40L)
}

class HCD_STAT_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var BytesTransferred: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IsoMissedCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var DataOverrunErrorCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var CrcErrorCount: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var ScheduleOverrunCount: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var TimeoutErrorCount: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var InternalHcErrorCount: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var BufferOverrunErrorCount: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var SWErrorCount: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var StallPidCount: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var PortDisableCount: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
}

class HCD_STAT_INFORMATION_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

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
    var ResetCounters: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeRead: Long
        get() = memberAt<LongVar>(12L).value
        set(value) {
            memberAt<LongVar>(12L).value = value
        }
    val Counters: HCD_STAT_COUNTERS get() = memberAt(20L)
}

class HCD_STAT_INFORMATION_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 1)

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
    var ResetCounters: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TimeRead: Long
        get() = memberAt<LongVar>(12L).value
        set(value) {
            memberAt<LongVar>(12L).value = value
        }
    var LockedMemoryUsed: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Counters: HCD_STAT_COUNTERS get() = memberAt(24L)
    val IsoCounters: HCD_ISO_STAT_COUNTERS get() = memberAt(48L)
}

class HUB_DEVICE_CONFIG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(204, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val HubFlags: USB_HUB_CAP_FLAGS get() = memberAt(8L)
    val HardwareIds: USB_ID_STRING get() = memberAt(12L)
    val CompatibleIds: USB_ID_STRING get() = memberAt(28L)
    val DeviceDescription: USB_ID_STRING get() = memberAt(44L)
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(60L)
    val UxdSettings: USB_HUB_DEVICE_UXD_SETTINGS get() = memberAt(136L)
}

class IO_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbyData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IO_BLOCK_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbyData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var bRequest: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var bmRequestType: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var fTransferDirectionIn: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
}

class OS_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var bPad: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var bFlags: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val MicrosoftString: CPointer<UShortVar> get() = arrayMemberAt(2L)
    var bVendorCode: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(17L)
}

class PACKET_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var DeviceAddress: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var EndpointAddress: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var MaximumPacketSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HubDeviceAddress: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var PortTTNumber: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var ErrorCount: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    val Pad: CPointer<UByteVar> get() = arrayMemberAt(21L)
    var UsbdStatusCode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

typealias PIPE_TYPE = Int

const val EVENT_PIPE: Int = 0

const val READ_DATA_PIPE: Int = 1

const val WRITE_DATA_PIPE: Int = 2

const val ALL_PIPE: Int = 3

typealias RAW_PIPE_TYPE = Int

const val USBSCAN_PIPE_CONTROL: Int = 0

const val USBSCAN_PIPE_ISOCHRONOUS: Int = 1

const val USBSCAN_PIPE_BULK: Int = 2

const val USBSCAN_PIPE_INTERRUPT: Int = 3

class RAW_RESET_PORT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var PortNumber: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PortStatus: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class RAW_ROOTPORT_FEATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var PortNumber: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PortFeature: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var PortStatus: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class RAW_ROOTPORT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var PortNumber: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var PortStatus: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class URB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(152, 8)

        val UrbHeader: _URB_HEADER get() = memberAt(0L)
        val UrbSelectInterface: _URB_SELECT_INTERFACE get() = memberAt(0L)
        val UrbSelectConfiguration: _URB_SELECT_CONFIGURATION get() = memberAt(0L)
        val UrbPipeRequest: _URB_PIPE_REQUEST get() = memberAt(0L)
        val UrbFrameLengthControl: _URB_FRAME_LENGTH_CONTROL get() = memberAt(0L)
        val UrbGetFrameLength: _URB_GET_FRAME_LENGTH get() = memberAt(0L)
        val UrbSetFrameLength: _URB_SET_FRAME_LENGTH get() = memberAt(0L)
        val UrbGetCurrentFrameNumber: _URB_GET_CURRENT_FRAME_NUMBER get() = memberAt(0L)
        val UrbControlTransfer: _URB_CONTROL_TRANSFER get() = memberAt(0L)
        val UrbControlTransferEx: _URB_CONTROL_TRANSFER_EX get() = memberAt(0L)
        val UrbBulkOrInterruptTransfer: _URB_BULK_OR_INTERRUPT_TRANSFER get() = memberAt(0L)
        val UrbIsochronousTransfer: _URB_ISOCH_TRANSFER get() = memberAt(0L)
        val UrbControlDescriptorRequest: _URB_CONTROL_DESCRIPTOR_REQUEST get() = memberAt(0L)
        val UrbControlGetStatusRequest: _URB_CONTROL_GET_STATUS_REQUEST get() = memberAt(0L)
        val UrbControlFeatureRequest: _URB_CONTROL_FEATURE_REQUEST get() = memberAt(0L)
        val UrbControlVendorClassRequest: _URB_CONTROL_VENDOR_OR_CLASS_REQUEST get() = memberAt(0L)
        val UrbControlGetInterfaceRequest: _URB_CONTROL_GET_INTERFACE_REQUEST get() = memberAt(0L)
        val UrbControlGetConfigurationRequest: _URB_CONTROL_GET_CONFIGURATION_REQUEST get() = memberAt(0L)
        val UrbOSFeatureDescriptorRequest: _URB_OS_FEATURE_DESCRIPTOR_REQUEST get() = memberAt(0L)
        val UrbOpenStaticStreams: _URB_OPEN_STATIC_STREAMS get() = memberAt(0L)
        val UrbGetIsochPipeTransferPathDelays: _URB_GET_ISOCH_PIPE_TRANSFER_PATH_DELAYS get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias USB4_CONFIG_SPACE_TYPE = Int

const val USB4PathConfigurationSpace: Int = 0

const val USB4AdapterConfigurationSpace: Int = 1

const val USB4RouterConfigurationSpace: Int = 2

const val USB4CounterConfigurationSpace: Int = 3

class USB4_HRD_DEBUG_READ_CONFIGURATION_SPACE_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(21, 1)

    val Route: USB4_HRD_DEBUG_ROUTE_STRING get() = memberAt(0L)
    var AdapterNumber: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var ConfigurationSpaceType: Int
        get() = memberAt<IntVar>(9L).value
        set(value) {
            memberAt<IntVar>(9L).value = value
        }
    var DwOffset: UInt
        get() = memberAt<UIntVar>(13L).value
        set(value) {
            memberAt<UIntVar>(13L).value = value
        }
    var DwLength: UInt
        get() = memberAt<UIntVar>(17L).value
        set(value) {
            memberAt<UIntVar>(17L).value = value
        }
}

class USB4_HRD_DEBUG_READ_CONFIGURATION_SPACE_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(244, 1)

    var Usb4Status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Data: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class USB4_HRD_DEBUG_ROUTE_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Depth: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Route: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

typealias USB4_STATUS = Int

const val ErrConn: Int = 0

const val ErrLink: Int = 1

const val ErrAddr: Int = 2

const val ErrAdp: Int = 4

const val HpAck: Int = 7

const val ErrEnum: Int = 8

const val ErrNua: Int = 9

const val ErrLen: Int = 11

const val ErrHec: Int = 12

const val ErrFc: Int = 13

const val ErrPlug: Int = 14

const val ErrLock: Int = 15

const val DpBw: Int = 32

const val RopCmplt: Int = 33

const val PopCmplt: Int = 34

const val PcieWake: Int = 35

const val DpConChange: Int = 36

const val DpTxDiscovery: Int = 37

const val LinkRecovery: Int = 38

const val AsymLink: Int = 39

const val PollingSkipped: Int = 252

const val PollingTimeout: Int = 253

const val StatusSuccess: Int = 254

const val StatusUnknown: Int = 255

class USBD_DEVICE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var OffsetNext: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UsbdDeviceHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val DeviceDescriptor: USB_DEVICE_DESCRIPTOR get() = memberAt(16L)
}

class USBD_ENDPOINT_OFFLOAD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(130, 1)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndpointAddress: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ResourceId: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
    var Mode: Int
        get() = memberAt<IntVar>(10L).value
        set(value) {
            memberAt<IntVar>(10L).value = value
        }
    var _bitfield1: UInt
        get() = memberAt<UIntVar>(14L).value
        set(value) {
            memberAt<UIntVar>(14L).value = value
        }
    var _bitfield2: UInt
        get() = memberAt<UIntVar>(18L).value
        set(value) {
            memberAt<UIntVar>(18L).value = value
        }
    var TransferSegmentLA: Long
        get() = memberAt<LongVar>(22L).value
        set(value) {
            memberAt<LongVar>(22L).value = value
        }
    var TransferSegmentVA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(30L).value
        set(value) {
            memberAt<COpaquePointerVar>(30L).value = value
        }
    var TransferRingSize: ULong
        get() = memberAt<ULongVar>(38L).value
        set(value) {
            memberAt<ULongVar>(38L).value = value
        }
    var TransferRingInitialCycleBit: UInt
        get() = memberAt<UIntVar>(46L).value
        set(value) {
            memberAt<UIntVar>(46L).value = value
        }
    var MessageNumber: UInt
        get() = memberAt<UIntVar>(50L).value
        set(value) {
            memberAt<UIntVar>(50L).value = value
        }
    var EventRingSegmentLA: Long
        get() = memberAt<LongVar>(54L).value
        set(value) {
            memberAt<LongVar>(54L).value = value
        }
    var EventRingSegmentVA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(62L).value
        set(value) {
            memberAt<COpaquePointerVar>(62L).value = value
        }
    var EventRingSize: ULong
        get() = memberAt<ULongVar>(70L).value
        set(value) {
            memberAt<ULongVar>(70L).value = value
        }
    var EventRingInitialCycleBit: UInt
        get() = memberAt<UIntVar>(78L).value
        set(value) {
            memberAt<UIntVar>(78L).value = value
        }
    var ClientTransferRingSegmentPAIn: Long
        get() = memberAt<LongVar>(82L).value
        set(value) {
            memberAt<LongVar>(82L).value = value
        }
    var ClientTransferRingSizeIn: ULong
        get() = memberAt<ULongVar>(90L).value
        set(value) {
            memberAt<ULongVar>(90L).value = value
        }
    var ClientDataBufferPAIn: Long
        get() = memberAt<LongVar>(98L).value
        set(value) {
            memberAt<LongVar>(98L).value = value
        }
    var ClientDataBufferSizeIn: ULong
        get() = memberAt<ULongVar>(106L).value
        set(value) {
            memberAt<ULongVar>(106L).value = value
        }
    var ClientDataBufferLAOut: Long
        get() = memberAt<LongVar>(114L).value
        set(value) {
            memberAt<LongVar>(114L).value = value
        }
    var ClientDataBufferVAOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(122L).value
        set(value) {
            memberAt<COpaquePointerVar>(122L).value = value
        }
}

class USBD_ENDPOINT_OFFLOAD_INFORMATION_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(82, 1)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EndpointAddress: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ResourceId: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
    var Mode: Int
        get() = memberAt<IntVar>(10L).value
        set(value) {
            memberAt<IntVar>(10L).value = value
        }
    var _bitfield1: UInt
        get() = memberAt<UIntVar>(14L).value
        set(value) {
            memberAt<UIntVar>(14L).value = value
        }
    var _bitfield2: UInt
        get() = memberAt<UIntVar>(18L).value
        set(value) {
            memberAt<UIntVar>(18L).value = value
        }
    var TransferSegmentLA: Long
        get() = memberAt<LongVar>(22L).value
        set(value) {
            memberAt<LongVar>(22L).value = value
        }
    var TransferSegmentVA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(30L).value
        set(value) {
            memberAt<COpaquePointerVar>(30L).value = value
        }
    var TransferRingSize: ULong
        get() = memberAt<ULongVar>(38L).value
        set(value) {
            memberAt<ULongVar>(38L).value = value
        }
    var TransferRingInitialCycleBit: UInt
        get() = memberAt<UIntVar>(46L).value
        set(value) {
            memberAt<UIntVar>(46L).value = value
        }
    var MessageNumber: UInt
        get() = memberAt<UIntVar>(50L).value
        set(value) {
            memberAt<UIntVar>(50L).value = value
        }
    var EventRingSegmentLA: Long
        get() = memberAt<LongVar>(54L).value
        set(value) {
            memberAt<LongVar>(54L).value = value
        }
    var EventRingSegmentVA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(62L).value
        set(value) {
            memberAt<COpaquePointerVar>(62L).value = value
        }
    var EventRingSize: ULong
        get() = memberAt<ULongVar>(70L).value
        set(value) {
            memberAt<ULongVar>(70L).value = value
        }
    var EventRingInitialCycleBit: UInt
        get() = memberAt<UIntVar>(78L).value
        set(value) {
            memberAt<UIntVar>(78L).value = value
        }
}

typealias USBD_ENDPOINT_OFFLOAD_MODE = Int

const val UsbdEndpointOffloadModeNotSupported: Int = 0

const val UsbdEndpointOffloadSoftwareAssisted: Int = 1

const val UsbdEndpointOffloadHardwareAssisted: Int = 2

class USBD_INTERFACE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var InterfaceNumber: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var AlternateSetting: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Class: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var SubClass: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Protocol: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var InterfaceHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumberOfPipes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Pipes: CPointer<USBD_PIPE_INFORMATION> get() = arrayMemberAt(24L)
}

class USBD_ISO_PACKET_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Offset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class USBD_PIPE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MaximumPacketSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var EndpointAddress: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Interval: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var PipeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MaximumTransferSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PipeFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias USBD_PIPE_TYPE = Int

const val UsbdPipeTypeControl: Int = 0

const val UsbdPipeTypeIsochronous: Int = 1

const val UsbdPipeTypeBulk: Int = 2

const val UsbdPipeTypeInterrupt: Int = 3

class USBD_STREAM_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StreamID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaximumTransferSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PipeFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class USBD_VERSION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var USBDI_Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Supported_USB_Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class USBFN_BUS_CONFIGURATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(82, 2)

    val ConfigurationName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var IsCurrent: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    var IsActive: UByte
        get() = memberAt<UByteVar>(81L).value
        set(value) {
            memberAt<UByteVar>(81L).value = value
        }
}

typealias USBFN_BUS_SPEED = Int

const val UsbfnBusSpeedLow: Int = 0

const val UsbfnBusSpeedFull: Int = 1

const val UsbfnBusSpeedHigh: Int = 2

const val UsbfnBusSpeedSuper: Int = 3

const val UsbfnBusSpeedMaximum: Int = 4

class USBFN_CLASS_INFORMATION_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(748, 4)

    val FullSpeedClassInterface: USBFN_CLASS_INTERFACE get() = memberAt(0L)
    val HighSpeedClassInterface: USBFN_CLASS_INTERFACE get() = memberAt(196L)
    val InterfaceName: CPointer<UShortVar> get() = arrayMemberAt(392L)
    val InterfaceGuid: CPointer<UShortVar> get() = arrayMemberAt(472L)
    var HasInterfaceGuid: UByte
        get() = memberAt<UByteVar>(550L).value
        set(value) {
            memberAt<UByteVar>(550L).value = value
        }
    val SuperSpeedClassInterface: USBFN_CLASS_INTERFACE get() = memberAt(552L)
}

class USBFN_CLASS_INFORMATION_PACKET_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(748, 4)

    val FullSpeedClassInterfaceEx: USBFN_CLASS_INTERFACE_EX get() = memberAt(0L)
    val HighSpeedClassInterfaceEx: USBFN_CLASS_INTERFACE_EX get() = memberAt(196L)
    val SuperSpeedClassInterfaceEx: USBFN_CLASS_INTERFACE_EX get() = memberAt(392L)
    val InterfaceName: CPointer<UShortVar> get() = arrayMemberAt(588L)
    val InterfaceGuid: CPointer<UShortVar> get() = arrayMemberAt(668L)
    var HasInterfaceGuid: UByte
        get() = memberAt<UByteVar>(746L).value
        set(value) {
            memberAt<UByteVar>(746L).value = value
        }
}

class USBFN_CLASS_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(196, 4)

    var InterfaceNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var PipeCount: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val PipeArr: CPointer<USBFN_PIPE_INFORMATION> get() = arrayMemberAt(4L)
}

class USBFN_CLASS_INTERFACE_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(196, 4)

    var BaseInterfaceNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var InterfaceCount: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var PipeCount: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val PipeArr: CPointer<USBFN_PIPE_INFORMATION> get() = arrayMemberAt(4L)
}

typealias USBFN_DEVICE_STATE = Int

const val UsbfnDeviceStateMinimum: Int = 0

const val UsbfnDeviceStateAttached: Int = 1

const val UsbfnDeviceStateDefault: Int = 2

const val UsbfnDeviceStateDetached: Int = 3

const val UsbfnDeviceStateAddressed: Int = 4

const val UsbfnDeviceStateConfigured: Int = 5

const val UsbfnDeviceStateSuspended: Int = 6

const val UsbfnDeviceStateStateMaximum: Int = 7

typealias USBFN_DIRECTION = Int

const val UsbfnDirectionMinimum: Int = 0

const val UsbfnDirectionIn: Int = 1

const val UsbfnDirectionOut: Int = 2

const val UsbfnDirectionTx: Int = 1

const val UsbfnDirectionRx: Int = 2

const val UsbfnDirectionMaximum: Int = 3

typealias USBFN_EVENT = Int

const val UsbfnEventMinimum: Int = 0

const val UsbfnEventAttach: Int = 1

const val UsbfnEventReset: Int = 2

const val UsbfnEventDetach: Int = 3

const val UsbfnEventSuspend: Int = 4

const val UsbfnEventResume: Int = 5

const val UsbfnEventSetupPacket: Int = 6

const val UsbfnEventConfigured: Int = 7

const val UsbfnEventUnConfigured: Int = 8

const val UsbfnEventPortType: Int = 9

const val UsbfnEventBusTearDown: Int = 10

const val UsbfnEventSetInterface: Int = 11

const val UsbfnEventMaximum: Int = 12

class USBFN_INTERFACE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var InterfaceNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Speed: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Size: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val InterfaceDescriptorSet: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

class USBFN_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var BusSpeed: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val SetupPacket: USB_DEFAULT_PIPE_SETUP_PACKET get() = memberAt(0L)
        var ConfigurationValue: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var PortType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val AlternateInterface: ALTERNATE_INTERFACE get() = memberAt(0L)
    }

    var Event: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(4L)
}

class USBFN_PIPE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val EpDesc: USB_ENDPOINT_DESCRIPTOR get() = memberAt(0L)
    var PipeId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias USBFN_PORT_TYPE = Int

const val UsbfnUnknownPort: Int = 0

const val UsbfnStandardDownstreamPort: Int = 1

const val UsbfnChargingDownstreamPort: Int = 2

const val UsbfnDedicatedChargingPort: Int = 3

const val UsbfnInvalidDedicatedChargingPort: Int = 4

const val UsbfnProprietaryDedicatedChargingPort: Int = 5

const val UsbfnPortTypeMaximum: Int = 6

class USBFN_USB_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 2)

    var StringIndex: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val UsbString: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class USBSCAN_GET_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var DescriptorType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Index: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var LanguageId: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class USBSCAN_PIPE_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var NumberOfPipes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PipeInfo: CPointer<USBSCAN_PIPE_INFORMATION> get() = arrayMemberAt(4L)
}

class USBSCAN_PIPE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MaximumPacketSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var EndpointAddress: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Interval: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var PipeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class USBSCAN_TIMEOUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var TimeoutRead: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TimeoutWrite: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TimeoutEvent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class USBUSER_BANDWIDTH_INFO_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val BandwidthInformation: USB_BANDWIDTH_INFO get() = memberAt(16L)
}

class USBUSER_BUS_STATISTICS_0_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val BusStatistics0: USB_BUS_STATISTICS_0 get() = memberAt(16L)
}

class USBUSER_CLOSE_RAW_DEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: USB_CLOSE_RAW_DEVICE_PARAMETERS get() = memberAt(16L)
}

class USBUSER_CONTROLLER_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Info0: USB_CONTROLLER_INFO_0 get() = memberAt(16L)
}

class USBUSER_CONTROLLER_UNICODE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val UnicodeName: USB_UNICODE_NAME get() = memberAt(16L)
}

class USBUSER_GET_DRIVER_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: USB_DRIVER_VERSION_PARAMETERS get() = memberAt(16L)
}

class USBUSER_GET_USB2HW_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: USB_USB2HW_VERSION_PARAMETERS get() = memberAt(16L)
}

class USBUSER_OPEN_RAW_DEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: USB_OPEN_RAW_DEVICE_PARAMETERS get() = memberAt(16L)
}

class USBUSER_PASS_THRU_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val PassThru: USB_PASS_THRU_PARAMETERS get() = memberAt(16L)
}

class USBUSER_POWER_INFO_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(50, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val PowerInformation: USB_POWER_INFO get() = memberAt(16L)
}

class USBUSER_RAW_RESET_ROOT_PORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: RAW_RESET_PORT_PARAMETERS get() = memberAt(16L)
}

class USBUSER_REFRESH_HCT_REG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class USBUSER_REQUEST_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var UsbUserRequest: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UsbUserStatusCode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var RequestBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ActualBufferLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class USBUSER_ROOTPORT_FEATURE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: RAW_ROOTPORT_FEATURE get() = memberAt(16L)
}

class USBUSER_ROOTPORT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: RAW_ROOTPORT_PARAMETERS get() = memberAt(16L)
}

class USBUSER_SEND_ONE_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val PacketParameters: PACKET_PARAMETERS get() = memberAt(16L)
}

class USBUSER_SEND_RAW_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    val Header: USBUSER_REQUEST_HEADER get() = memberAt(0L)
    val Parameters: USB_SEND_RAW_COMMAND_PARAMETERS get() = memberAt(16L)
}

class USB_20_PORT_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_20_PORT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_30_HUB_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bNumberOfPorts: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var wHubCharacteristics: UShort
        get() = memberAt<UShortVar>(3L).value
        set(value) {
            memberAt<UShortVar>(3L).value = value
        }
    var bPowerOnToPowerGood: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bHubControlCurrent: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bHubHdrDecLat: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var wHubDelay: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var DeviceRemovable: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class USB_30_PORT_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_30_PORT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_ACQUIRE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var NotificationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TotalSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Buffer: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class USB_BANDWIDTH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    var DeviceCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TotalBusBandwidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Total32secBandwidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AllocedBulkAndControl: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AllocedIso: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AllocedInterrupt_1ms: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var AllocedInterrupt_2ms: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AllocedInterrupt_4ms: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var AllocedInterrupt_8ms: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var AllocedInterrupt_16ms: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var AllocedInterrupt_32ms: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class USB_BOS_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wTotalLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bNumDeviceCaps: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class USB_BUS_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var NotificationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TotalBandwidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConsumedBandwidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ControllerNameLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class USB_BUS_STATISTICS_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 1)

    var DeviceCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CurrentSystemTime: Long
        get() = memberAt<LongVar>(4L).value
        set(value) {
            memberAt<LongVar>(4L).value = value
        }
    var CurrentUsbFrame: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BulkBytes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var IsoBytes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var InterruptBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ControlDataBytes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PciInterruptCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var HardResetCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var WorkerSignalCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var CommonBufferBytes: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var WorkerIdleTimeMs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var RootHubEnabled: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var RootHubDevicePowerState: UByte
        get() = memberAt<UByteVar>(53L).value
        set(value) {
            memberAt<UByteVar>(53L).value = value
        }
    var Unused: UByte
        get() = memberAt<UByteVar>(54L).value
        set(value) {
            memberAt<UByteVar>(54L).value = value
        }
    var NameIndex: UByte
        get() = memberAt<UByteVar>(55L).value
        set(value) {
            memberAt<UByteVar>(55L).value = value
        }
}

typealias USB_CHANGE_REGISTRATION_HANDLE = COpaquePointer?

class USB_CLOSE_RAW_DEVICE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var xxx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USB_COMMON_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class USB_COMPOSITE_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(33, 1)

    val DeviceDescriptor: USB_DEVICE_DESCRIPTOR get() = memberAt(0L)
    val CurrentConfigDescriptor: USB_CONFIGURATION_DESCRIPTOR get() = memberAt(18L)
    var CurrentConfigurationValue: UByte
        get() = memberAt<UByteVar>(27L).value
        set(value) {
            memberAt<UByteVar>(27L).value = value
        }
    var NumberOfFunctions: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    val FunctionInfo: CPointer<USB_COMPOSITE_FUNCTION_INFO> get() = arrayMemberAt(29L)
}

class USB_COMPOSITE_FUNCTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var FunctionNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var BaseInterfaceNumber: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var NumberOfInterfaces: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var FunctionIsIdle: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class USB_CONFIGURATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wTotalLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bNumInterfaces: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bConfigurationValue: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var iConfiguration: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bmAttributes: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var MaxPower: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class USB_CONFIGURATION_POWER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val SelfPowerConsumedD0: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var bPowerSummaryId: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bBusPowerSavingD1: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bSelfPowerSavingD1: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bBusPowerSavingD2: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bSelfPowerSavingD2: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var bBusPowerSavingD3: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var bSelfPowerSavingD3: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var TransitionTimeFromD1: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var TransitionTimeFromD2: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var TransitionTimeFromD3: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class USB_CONNECTION_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var NotificationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ConnectionNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RequestedBandwidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EnumerationFailReason: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PowerRequested: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var HubNameLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias USB_CONNECTION_STATUS = Int

const val NoDeviceConnected: Int = 0

const val DeviceConnected: Int = 1

const val DeviceFailedEnumeration: Int = 2

const val DeviceGeneralFailure: Int = 3

const val DeviceCausedOvercurrent: Int = 4

const val DeviceNotEnoughPower: Int = 5

const val DeviceNotEnoughBandwidth: Int = 6

const val DeviceHubNestedTooDeeply: Int = 7

const val DeviceInLegacyHub: Int = 8

const val DeviceEnumerating: Int = 9

const val DeviceReset: Int = 10

class USB_CONTROLLER_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var PciVendorId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PciDeviceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PciRevision: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfRootPorts: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HcFeatureFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias USB_CONTROLLER_FLAVOR = Int

const val USB_HcGeneric: Int = 0

const val OHCI_Generic: Int = 100

const val OHCI_Hydra: Int = 101

const val OHCI_NEC: Int = 102

const val UHCI_Generic: Int = 200

const val UHCI_Piix4: Int = 201

const val UHCI_Piix3: Int = 202

const val UHCI_Ich2: Int = 203

const val UHCI_Reserved204: Int = 204

const val UHCI_Ich1: Int = 205

const val UHCI_Ich3m: Int = 206

const val UHCI_Ich4: Int = 207

const val UHCI_Ich5: Int = 208

const val UHCI_Ich6: Int = 209

const val UHCI_Intel: Int = 249

const val UHCI_VIA: Int = 250

const val UHCI_VIA_x01: Int = 251

const val UHCI_VIA_x02: Int = 252

const val UHCI_VIA_x03: Int = 253

const val UHCI_VIA_x04: Int = 254

const val UHCI_VIA_x0E_FIFO: Int = 264

const val EHCI_Generic: Int = 1000

const val EHCI_NEC: Int = 2000

const val EHCI_Lucent: Int = 3000

const val EHCI_NVIDIA_Tegra2: Int = 4000

const val EHCI_NVIDIA_Tegra3: Int = 4001

const val EHCI_Intel_Medfield: Int = 5001

class USB_CONTROLLER_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var PciVendorId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PciDeviceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PciRevision: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfRootPorts: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ControllerFlavor: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var HcFeatureFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class USB_CYCLE_PORT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StatusReturned: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class USB_DEFAULT_PIPE_SETUP_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    class _wValue(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var LowByte: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var HiByte: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var W: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _wIndex(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var LowByte: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var HiByte: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var W: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val bmRequestType: BM_REQUEST_TYPE get() = memberAt(0L)
    var bRequest: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val wValue: _wValue get() = memberAt(2L)
    val wIndex: _wIndex get() = memberAt(4L)
    var wLength: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class USB_DESCRIPTOR_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(13, 1)

    class _SetupPacket_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var bmRequest: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var bRequest: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var wValue: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
        var wIndex: UShort
            get() = memberAt<UShortVar>(4L).value
            set(value) {
                memberAt<UShortVar>(4L).value = value
            }
        var wLength: UShort
            get() = memberAt<UShortVar>(6L).value
            set(value) {
                memberAt<UShortVar>(6L).value = value
            }
    }

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SetupPacket: _SetupPacket_e__Struct get() = memberAt(4L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class USB_DEVICE_CAPABILITY_BILLBOARD_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    class _VconnPower_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var wSVID: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var bAlternateMode: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var iAlternateModeSetting: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var iAddtionalInfoURL: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bNumberOfAlternateModes: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bPreferredAlternateMode: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val VconnPower: _VconnPower_e__Union get() = memberAt(6L)
    val bmConfigured: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var bReserved: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val AlternateMode: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(44L)
}

class USB_DEVICE_CAPABILITY_CONTAINER_ID_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val ContainerID: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class USB_DEVICE_CAPABILITY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class USB_DEVICE_CAPABILITY_FIRMWARE_STATUS_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    class _bmAttributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bcdDescriptorVersion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val bmAttributes: _bmAttributes_e__Union get() = memberAt(4L)
}

class USB_DEVICE_CAPABILITY_PD_CONSUMER_PORT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    class _bmCapabilities_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val bmCapabilities: _bmCapabilities_e__Union get() = memberAt(4L)
    var wMinVoltage: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var wMaxVoltage: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var dwMaxOperatingPower: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMaxPeakPower: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwMaxPeakPowerTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class USB_DEVICE_CAPABILITY_PLATFORM_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(21, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val PlatformCapabilityUuid: GUID get() = memberAt(4L)
    val CapabililityData: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class USB_DEVICE_CAPABILITY_POWER_DELIVERY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    class _bmAttributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val bmAttributes: _bmAttributes_e__Union get() = memberAt(4L)
    var bmProviderPorts: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var bmConsumerPorts: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var bcdBCVersion: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var bcdPDVersion: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var bcdUSBTypeCVersion: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var AsUlong32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_USB_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    class _bmAttributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _wFunctionalitySupport_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val bmAttributes: _bmAttributes_e__Union get() = memberAt(4L)
    val wFunctionalitySupport: _wFunctionalitySupport_e__Union get() = memberAt(8L)
    var wReserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val bmSublinkSpeedAttr: CPointer<USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED> get() = arrayMemberAt(12L)
}

class USB_DEVICE_CAPABILITY_SUPERSPEED_USB_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bmAttributes: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var wSpeedsSupported: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var bFunctionalitySupport: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bU1DevExitLat: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var wU2DevExitLat: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class USB_DEVICE_CAPABILITY_USB20_EXTENSION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    class _bmAttributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bDevCapabilityType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val bmAttributes: _bmAttributes_e__Union get() = memberAt(3L)
}

class USB_DEVICE_CHARACTERISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(4L)
    var UsbDeviceCharacteristicsFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaximumSendPathDelayInMilliSeconds: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaximumCompletionPathDelayInMilliSeconds: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class USB_DEVICE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bcdUSB: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bDeviceClass: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bDeviceSubClass: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bDeviceProtocol: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bMaxPacketSize0: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var idVendor: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var idProduct: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var bcdDevice: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var iManufacturer: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var iProduct: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var iSerialNumber: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var bNumConfigurations: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class USB_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1078, 1)

    val DeviceState: USB_DEVICE_STATE get() = memberAt(0L)
    var PortNumber: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val DeviceDescriptor: USB_DEVICE_DESCRIPTOR get() = memberAt(6L)
    var CurrentConfigurationValue: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var Speed: Int
        get() = memberAt<IntVar>(25L).value
        set(value) {
            memberAt<IntVar>(25L).value = value
        }
    var DeviceAddress: UShort
        get() = memberAt<UShortVar>(29L).value
        set(value) {
            memberAt<UShortVar>(29L).value = value
        }
    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(31L).value
        set(value) {
            memberAt<UIntVar>(31L).value = value
        }
    var ConnectionStatus: Int
        get() = memberAt<IntVar>(35L).value
        set(value) {
            memberAt<IntVar>(35L).value = value
        }
    val PnpHardwareId: CPointer<UShortVar> get() = arrayMemberAt(39L)
    val PnpCompatibleId: CPointer<UShortVar> get() = arrayMemberAt(295L)
    val SerialNumberId: CPointer<UShortVar> get() = arrayMemberAt(551L)
    val PnpDeviceDescription: CPointer<UShortVar> get() = arrayMemberAt(807L)
    var NumberOfOpenPipes: UInt
        get() = memberAt<UIntVar>(1063L).value
        set(value) {
            memberAt<UIntVar>(1063L).value = value
        }
    val PipeList: CPointer<USB_PIPE_INFO> get() = arrayMemberAt(1067L)
}

class USB_DEVICE_NODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1202, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1078, 1)

        val UsbDeviceInfo: USB_DEVICE_INFO get() = memberAt(0L)
        val HubDeviceInfo: USB_HUB_DEVICE_INFO get() = memberAt(0L)
        val CompositeDeviceInfo: USB_COMPOSITE_DEVICE_INFO get() = memberAt(0L)
        val ControllerDeviceInfo: USB_CONTROLLER_DEVICE_INFO get() = memberAt(0L)
        val DeviceInformation: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Sig: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LengthInBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DeviceDescription: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var NodeType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    val BusAddress: USB_TOPOLOGY_ADDRESS get() = memberAt(92L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(124L)
}

class USB_DEVICE_PERFORMANCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(228, 1)

    var BulkBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ControlDataBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IsoBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var InterruptBytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var BulkUrbCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ControlUrbCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var IsoUrbCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var InterruptUrbCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val AllocedInterrupt: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var AllocedIso: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Total32secBandwidth: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var TotalTtBandwidth: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val DeviceDescription: CPointer<UShortVar> get() = arrayMemberAt(68L)
    var DeviceSpeed: Int
        get() = memberAt<IntVar>(188L).value
        set(value) {
            memberAt<IntVar>(188L).value = value
        }
    var TotalIsoLatency: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var DroppedIsoPackets: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var TransferErrors: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var PciInterruptCount: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var HcIdleState: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
    var HcAsyncIdleState: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var HcAsyncCacheFlushCount: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var HcPeriodicIdleState: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    var HcPeriodicCacheFlushCount: UInt
        get() = memberAt<UIntVar>(224L).value
        set(value) {
            memberAt<UIntVar>(224L).value = value
        }
}

class USB_DEVICE_QUALIFIER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bcdUSB: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var bDeviceClass: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bDeviceSubClass: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bDeviceProtocol: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bMaxPacketSize0: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bNumConfigurations: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bReserved: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

typealias USB_DEVICE_SPEED = Int

const val UsbLowSpeed: Int = 0

const val UsbFullSpeed: Int = 1

const val UsbHighSpeed: Int = 2

const val UsbSuperSpeed: Int = 3

class USB_DEVICE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USB_DEVICE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias USB_DEVICE_TYPE = Int

const val Usb11Device: Int = 0

const val Usb20Device: Int = 1

class USB_DRIVER_VERSION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var DriverTrackingCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var USBDI_Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var USBUSER_Version: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CheckedPortDriver: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var CheckedMiniportDriver: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var USB_Version: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class USB_ENDPOINT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bEndpointAddress: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bmAttributes: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var wMaxPacketSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var bInterval: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
}

class USB_ENDPOINT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_FRAME_NUMBER_AND_QPC_FOR_TIME_SYNC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 1)

    var TimeTrackingHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputFrameNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var InputMicroFrameNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var QueryPerformanceCounterAtInputFrameOrMicroFrame: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var QueryPerformanceCounterFrequency: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var PredictedAccuracyInMicroSeconds: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CurrentGenerationID: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var CurrentQueryPerformanceCounter: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var CurrentHardwareFrameNumber: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var CurrentHardwareMicroFrameNumber: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var CurrentUSBFrameNumber: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class USB_FUNCTION_SUSPEND_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var AsUchar: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_HCD_DRIVERKEY_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var ActualLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DriverKeyName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class USB_HIGH_SPEED_MAXPACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var us: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class USB_HUB_30_PORT_REMOTE_WAKE_MASK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var AsUchar8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_HUB_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USB_HUB_CAPABILITIES_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val CapabilityFlags: USB_HUB_CAP_FLAGS get() = memberAt(0L)
}

class USB_HUB_CAP_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ul: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_HUB_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_HUB_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(71, 1)

    var bDescriptorLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bNumberOfPorts: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var wHubCharacteristics: UShort
        get() = memberAt<UShortVar>(3L).value
        set(value) {
            memberAt<UShortVar>(3L).value = value
        }
    var bPowerOnToPowerGood: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bHubControlCurrent: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    val bRemoveAndPowerMask: CPointer<UByteVar> get() = arrayMemberAt(7L)
}

class USB_HUB_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(103, 1)

    val HubDescriptor: USB_HUB_DESCRIPTOR get() = memberAt(0L)
    var HubNumber: UInt
        get() = memberAt<UIntVar>(71L).value
        set(value) {
            memberAt<UIntVar>(71L).value = value
        }
    var DeviceAddress: UShort
        get() = memberAt<UShortVar>(75L).value
        set(value) {
            memberAt<UShortVar>(75L).value = value
        }
    var HubIsSelfPowered: UByte
        get() = memberAt<UByteVar>(77L).value
        set(value) {
            memberAt<UByteVar>(77L).value = value
        }
    var HubIsRootHub: UByte
        get() = memberAt<UByteVar>(78L).value
        set(value) {
            memberAt<UByteVar>(78L).value = value
        }
    val HubCapabilities: USB_HUB_CAPABILITIES get() = memberAt(79L)
    var NumberOfHubPorts: UInt
        get() = memberAt<UIntVar>(83L).value
        set(value) {
            memberAt<UIntVar>(83L).value = value
        }
    val PortInfo: CPointer<USB_HUB_PORT_INFORMATION> get() = arrayMemberAt(87L)
}

class USB_HUB_DEVICE_UXD_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PnpGuid: GUID get() = memberAt(4L)
    val OwnerGuid: GUID get() = memberAt(20L)
    var DeleteOnShutdown: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DeleteOnReload: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var DeleteOnDisconnect: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(48L)
}

class USB_HUB_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 1)

    val HubDescriptor: USB_HUB_DESCRIPTOR get() = memberAt(0L)
    var HubIsBusPowered: UByte
        get() = memberAt<UByteVar>(71L).value
        set(value) {
            memberAt<UByteVar>(71L).value = value
        }
}

class USB_HUB_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(77, 1)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(71, 1)

        val UsbHubDescriptor: USB_HUB_DESCRIPTOR get() = memberAt(0L)
        val Usb30HubDescriptor: USB_30_HUB_DESCRIPTOR get() = memberAt(0L)
    }

    var HubType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var HighestPortNumber: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val u: _u_e__Union get() = memberAt(6L)
}

class USB_HUB_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var ActualLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val HubName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

typealias USB_HUB_NODE = Int

const val UsbHub: Int = 0

const val UsbMIParent: Int = 1

class USB_HUB_PORT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val DeviceState: USB_DEVICE_STATE get() = memberAt(0L)
    var PortNumber: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var DeviceAddress: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ConnectionStatus: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class USB_HUB_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_HUB_STATUS_AND_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        val HubStatus: USB_HUB_STATUS get() = memberAt(0L)
        val HubChange: USB_HUB_CHANGE get() = memberAt(2L)
    }

    var AsUlong32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias USB_HUB_TYPE = Int

const val UsbRootHub: Int = 1

const val Usb20Hub: Int = 2

const val Usb30Hub: Int = 3

class USB_IDLE_CALLBACK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var IdleCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IdleContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class USB_ID_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var LanguageId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Pad: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var LengthInBytes: UInt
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

class USB_INTERFACE_ASSOCIATION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bFirstInterface: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bInterfaceCount: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bFunctionClass: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bFunctionSubClass: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bFunctionProtocol: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var iFunction: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

class USB_INTERFACE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bInterfaceNumber: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bAlternateSetting: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bNumEndpoints: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bInterfaceClass: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bInterfaceSubClass: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bInterfaceProtocol: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var iInterface: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class USB_INTERFACE_POWER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(15, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bmCapabilitiesFlags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bBusPowerSavingD1: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bSelfPowerSavingD1: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bBusPowerSavingD2: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bSelfPowerSavingD2: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bBusPowerSavingD3: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bSelfPowerSavingD3: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var TransitionTimeFromD1: UShort
        get() = memberAt<UShortVar>(9L).value
        set(value) {
            memberAt<UShortVar>(9L).value = value
        }
    var TransitionTimeFromD2: UShort
        get() = memberAt<UShortVar>(11L).value
        set(value) {
            memberAt<UShortVar>(11L).value = value
        }
    var TransitionTimeFromD3: UShort
        get() = memberAt<UShortVar>(13L).value
        set(value) {
            memberAt<UShortVar>(13L).value = value
        }
}

class USB_INTERFACE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_MI_PARENT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var NumberOfInterfaces: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class USB_NODE_CONNECTION_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ConnectionStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var PortAttributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class USB_NODE_CONNECTION_DRIVERKEY_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ActualLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DriverKeyName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class USB_NODE_CONNECTION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(46, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DeviceDescriptor: USB_DEVICE_DESCRIPTOR get() = memberAt(4L)
    var CurrentConfigurationValue: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var LowSpeed: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var DeviceIsHub: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var DeviceAddress: UShort
        get() = memberAt<UShortVar>(25L).value
        set(value) {
            memberAt<UShortVar>(25L).value = value
        }
    var NumberOfOpenPipes: UInt
        get() = memberAt<UIntVar>(27L).value
        set(value) {
            memberAt<UIntVar>(27L).value = value
        }
    var ConnectionStatus: Int
        get() = memberAt<IntVar>(31L).value
        set(value) {
            memberAt<IntVar>(31L).value = value
        }
    val PipeList: CPointer<USB_PIPE_INFO> get() = arrayMemberAt(35L)
}

class USB_NODE_CONNECTION_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(46, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DeviceDescriptor: USB_DEVICE_DESCRIPTOR get() = memberAt(4L)
    var CurrentConfigurationValue: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var Speed: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var DeviceIsHub: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var DeviceAddress: UShort
        get() = memberAt<UShortVar>(25L).value
        set(value) {
            memberAt<UShortVar>(25L).value = value
        }
    var NumberOfOpenPipes: UInt
        get() = memberAt<UIntVar>(27L).value
        set(value) {
            memberAt<UIntVar>(27L).value = value
        }
    var ConnectionStatus: Int
        get() = memberAt<IntVar>(31L).value
        set(value) {
            memberAt<IntVar>(31L).value = value
        }
    val PipeList: CPointer<USB_PIPE_INFO> get() = arrayMemberAt(35L)
}

class USB_NODE_CONNECTION_INFORMATION_EX_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val SupportedUsbProtocols: USB_PROTOCOLS get() = memberAt(8L)
    val Flags: USB_NODE_CONNECTION_INFORMATION_EX_V2_FLAGS get() = memberAt(12L)
}

class USB_NODE_CONNECTION_INFORMATION_EX_V2_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ul: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_NODE_CONNECTION_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ActualLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val NodeName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class USB_NODE_CONNECTION_SUPERSPEEDPLUS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val RxSuperSpeedPlus: USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED get() = memberAt(8L)
    var RxLaneCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val TxSuperSpeedPlus: USB_DEVICE_CAPABILITY_SUPERSPEEDPLUS_SPEED get() = memberAt(16L)
    var TxLaneCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class USB_NODE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 1)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(72, 1)

        val HubInformation: USB_HUB_INFORMATION get() = memberAt(0L)
        val MiParentInformation: USB_MI_PARENT_INFORMATION get() = memberAt(0L)
    }

    var NodeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(4L)
}

class USB_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var NotificationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias USB_NOTIFICATION_TYPE = Int

const val EnumerationFailure: Int = 0

const val InsufficentBandwidth: Int = 1

const val InsufficentPower: Int = 2

const val OverCurrent: Int = 3

const val ResetOvercurrent: Int = 4

const val AcquireBusInfo: Int = 5

const val AcquireHubName: Int = 6

const val AcquireControllerName: Int = 7

const val HubOvercurrent: Int = 8

const val HubPowerChange: Int = 9

const val HubNestedTooDeeply: Int = 10

const val ModernDeviceInLegacyHub: Int = 11

class USB_OPEN_RAW_DEVICE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var PortStatus: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaxPacketEp0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class USB_PASS_THRU_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val FunctionGUID: GUID get() = memberAt(0L)
    var ParameterLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Parameters: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class USB_PIPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(11, 1)

    val EndpointDescriptor: USB_ENDPOINT_DESCRIPTOR get() = memberAt(0L)
    var ScheduleOffset: UInt
        get() = memberAt<UIntVar>(7L).value
        set(value) {
            memberAt<UIntVar>(7L).value = value
        }
}

class USB_PORT_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Usb20PortChange: USB_20_PORT_CHANGE get() = memberAt(0L)
    val Usb30PortChange: USB_30_PORT_CHANGE get() = memberAt(0L)
}

class USB_PORT_CONNECTOR_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    var ConnectionIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ActualLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UsbPortProperties: USB_PORT_PROPERTIES get() = memberAt(8L)
    var CompanionIndex: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var CompanionPortNumber: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    val CompanionHubSymbolicLinkName: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

class USB_PORT_EXT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var AsUlong32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_PORT_EXT_STATUS_AND_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        val PortStatusChange: USB_PORT_STATUS_AND_CHANGE get() = memberAt(0L)
        val PortExtStatus: USB_PORT_EXT_STATUS get() = memberAt(4L)
    }

    var AsUlong64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_PORT_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ul: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_PORT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var AsUshort16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Usb20PortStatus: USB_20_PORT_STATUS get() = memberAt(0L)
    val Usb30PortStatus: USB_30_PORT_STATUS get() = memberAt(0L)
}

class USB_PORT_STATUS_AND_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        val PortStatus: USB_PORT_STATUS get() = memberAt(0L)
        val PortChange: USB_PORT_CHANGE get() = memberAt(2L)
    }

    var AsUlong32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_POWER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(34, 1)

    var SystemState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var HcDevicePowerState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var HcDeviceWake: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var HcSystemWake: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var RhDevicePowerState: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var RhDeviceWake: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var RhSystemWake: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var LastSystemSleepState: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var CanWakeup: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var IsPowered: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
}

class USB_PROTOCOLS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ul: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class USB_ROOT_HUB_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var ActualLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val RootHubName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class USB_SEND_RAW_COMMAND_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var Usb_bmRequest: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Usb_bRequest: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Usb_wVlaue: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Usb_wIndex: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Usb_wLength: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var DeviceAddress: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var MaximumPacketSize: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var UsbdStatusCode: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class USB_START_TRACKING_FOR_TIME_SYNC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var TimeTrackingHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IsStartupDelayTolerable: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class USB_STOP_TRACKING_FOR_TIME_SYNC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var TimeTrackingHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USB_STRING_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val bString: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class USB_SUPERSPEEDPLUS_ISOCH_ENDPOINT_COMPANION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var dwBytesPerInterval: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class USB_SUPERSPEED_ENDPOINT_COMPANION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    class _bmAttributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Bulk_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _Isochronous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Bulk: _Bulk_e__Struct get() = memberAt(0L)
        val Isochronous: _Isochronous_e__Struct get() = memberAt(0L)
    }

    var bLength: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bDescriptorType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bMaxBurst: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val bmAttributes: _bmAttributes_e__Union get() = memberAt(3L)
    var wBytesPerInterval: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class USB_TOPOLOGY_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var PciBusNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PciDeviceNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PciFunctionNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var RootHubPortNumber: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val HubPortNumber: CPointer<UShortVar> get() = arrayMemberAt(18L)
    var Reserved2: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
}

class USB_TRANSPORT_CHARACTERISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TransportCharacteristicsFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CurrentRoundtripLatencyInMilliSeconds: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MaxPotentialBandwidth: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class USB_TRANSPORT_CHARACTERISTICS_CHANGE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val UsbTransportCharacteristics: USB_TRANSPORT_CHARACTERISTICS get() = memberAt(8L)
}

class USB_TRANSPORT_CHARACTERISTICS_CHANGE_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 1)

    var ChangeNotificationInputFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    val UsbTransportCharacteristics: USB_TRANSPORT_CHARACTERISTICS get() = memberAt(12L)
}

class USB_TRANSPORT_CHARACTERISTICS_CHANGE_UNREGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class USB_UNICODE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val String: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class USB_USB2HW_VERSION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var Usb2HwRevision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

typealias USB_USER_ERROR_CODE = Int

const val UsbUserSuccess: Int = 0

const val UsbUserNotSupported: Int = 1

const val UsbUserInvalidRequestCode: Int = 2

const val UsbUserFeatureDisabled: Int = 3

const val UsbUserInvalidHeaderParameter: Int = 4

const val UsbUserInvalidParameter: Int = 5

const val UsbUserMiniportError: Int = 6

const val UsbUserBufferTooSmall: Int = 7

const val UsbUserErrorNotMapped: Int = 8

const val UsbUserDeviceNotStarted: Int = 9

const val UsbUserNoDeviceConnected: Int = 10

typealias USB_WMI_DEVICE_NODE_TYPE = Int

const val UsbDevice: Int = 0

const val HubDevice: Int = 1

const val CompositeDevice: Int = 2

const val UsbController: Int = 3

typealias WDMUSB_POWER_STATE = Int

const val WdmUsbPowerNotMapped: Int = 0

const val WdmUsbPowerSystemUnspecified: Int = 100

const val WdmUsbPowerSystemWorking: Int = 101

const val WdmUsbPowerSystemSleeping1: Int = 102

const val WdmUsbPowerSystemSleeping2: Int = 103

const val WdmUsbPowerSystemSleeping3: Int = 104

const val WdmUsbPowerSystemHibernate: Int = 105

const val WdmUsbPowerSystemShutdown: Int = 106

const val WdmUsbPowerDeviceUnspecified: Int = 200

const val WdmUsbPowerDeviceD0: Int = 201

const val WdmUsbPowerDeviceD1: Int = 202

const val WdmUsbPowerDeviceD2: Int = 203

const val WdmUsbPowerDeviceD3: Int = 204

typealias WINUSB_INTERFACE_HANDLE = COpaquePointer?

class WINUSB_PIPE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var PipeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PipeId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var MaximumPacketSize: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Interval: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class WINUSB_PIPE_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PipeType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PipeId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var MaximumPacketSize: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Interval: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var MaximumBytesPerInterval: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias WINUSB_PIPE_POLICY = UInt

const val SHORT_PACKET_TERMINATE: UInt = 0x1u

const val AUTO_CLEAR_STALL: UInt = 0x2u

const val PIPE_TRANSFER_TIMEOUT: UInt = 0x3u

const val IGNORE_SHORT_PACKETS: UInt = 0x4u

const val ALLOW_PARTIAL_READS: UInt = 0x5u

const val AUTO_FLUSH: UInt = 0x6u

const val RAW_IO: UInt = 0x7u

const val MAXIMUM_TRANSFER_SIZE: UInt = 0x8u

const val RESET_PIPE_ON_RESUME: UInt = 0x9u

typealias WINUSB_POWER_POLICY = UInt

const val AUTO_SUSPEND: UInt = 0x81u

const val SUSPEND_DELAY: UInt = 0x83u

class WINUSB_SETUP_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var RequestType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Request: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Value: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Index: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Length: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class _URB_BULK_OR_INTERRUPT_TRANSFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TransferFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
}

class _URB_CONTROL_DESCRIPTOR_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    var Reserved1: UShort
        get() = memberAt<UShortVar>(128L).value
        set(value) {
            memberAt<UShortVar>(128L).value = value
        }
    var Index: UByte
        get() = memberAt<UByteVar>(130L).value
        set(value) {
            memberAt<UByteVar>(130L).value = value
        }
    var DescriptorType: UByte
        get() = memberAt<UByteVar>(131L).value
        set(value) {
            memberAt<UByteVar>(131L).value = value
        }
    var LanguageId: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(134L).value
        set(value) {
            memberAt<UShortVar>(134L).value = value
        }
}

class _URB_CONTROL_FEATURE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Reserved3: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Reserved4: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Reserved5: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    var Reserved0: UShort
        get() = memberAt<UShortVar>(128L).value
        set(value) {
            memberAt<UShortVar>(128L).value = value
        }
    var FeatureSelector: UShort
        get() = memberAt<UShortVar>(130L).value
        set(value) {
            memberAt<UShortVar>(130L).value = value
        }
    var Index: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(134L).value
        set(value) {
            memberAt<UShortVar>(134L).value = value
        }
}

class _URB_CONTROL_GET_CONFIGURATION_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(128L)
}

class _URB_CONTROL_GET_INTERFACE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(128L)
    var Interface: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(134L).value
        set(value) {
            memberAt<UShortVar>(134L).value = value
        }
}

class _URB_CONTROL_GET_STATUS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(128L)
    var Index: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(134L).value
        set(value) {
            memberAt<UShortVar>(134L).value = value
        }
}

class _URB_CONTROL_TRANSFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TransferFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    val SetupPacket: CPointer<UByteVar> get() = arrayMemberAt(128L)
}

class _URB_CONTROL_TRANSFER_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TransferFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    val SetupPacket: CPointer<UByteVar> get() = arrayMemberAt(128L)
}

class _URB_CONTROL_VENDOR_OR_CLASS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TransferFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    var RequestTypeReservedBits: UByte
        get() = memberAt<UByteVar>(128L).value
        set(value) {
            memberAt<UByteVar>(128L).value = value
        }
    var Request: UByte
        get() = memberAt<UByteVar>(129L).value
        set(value) {
            memberAt<UByteVar>(129L).value = value
        }
    var Value: UShort
        get() = memberAt<UShortVar>(130L).value
        set(value) {
            memberAt<UShortVar>(130L).value = value
        }
    var Index: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(134L).value
        set(value) {
            memberAt<UShortVar>(134L).value = value
        }
}

class _URB_FRAME_LENGTH_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
}

class _URB_GET_CURRENT_FRAME_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var FrameNumber: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class _URB_GET_FRAME_LENGTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var FrameLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var FrameNumber: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class _URB_GET_ISOCH_PIPE_TRANSFER_PATH_DELAYS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var MaximumSendPathDelayInMilliSeconds: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MaximumCompletionPathDelayInMilliSeconds: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class _URB_HCD_AREA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val Reserved8: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
}

class _URB_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Function: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var UsbdDeviceHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UsbdFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class _URB_ISOCH_TRANSFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TransferFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    var StartFrame: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var NumberOfPackets: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var ErrorCount: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val IsoPacket: CPointer<USBD_ISO_PACKET_DESCRIPTOR> get() = arrayMemberAt(140L)
}

class _URB_OPEN_STATIC_STREAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NumberOfStreams: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var StreamInfoVersion: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var StreamInfoSize: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var Streams: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class _URB_OS_FEATURE_DESCRIPTOR_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TransferBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var TransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var TransferBufferMDL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var UrbLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val hca: _URB_HCD_AREA get() = memberAt(64L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(128L).value
        set(value) {
            memberAt<UByteVar>(128L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(129L).value
        set(value) {
            memberAt<UByteVar>(129L).value = value
        }
    var InterfaceNumber: UByte
        get() = memberAt<UByteVar>(130L).value
        set(value) {
            memberAt<UByteVar>(130L).value = value
        }
    var MS_PageIndex: UByte
        get() = memberAt<UByteVar>(131L).value
        set(value) {
            memberAt<UByteVar>(131L).value = value
        }
    var MS_FeatureDescriptorIndex: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var Reserved3: UShort
        get() = memberAt<UShortVar>(134L).value
        set(value) {
            memberAt<UShortVar>(134L).value = value
        }
}

class _URB_PIPE_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var PipeHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class _URB_SELECT_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var ConfigurationDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ConfigurationHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Interface: USBD_INTERFACE_INFORMATION get() = memberAt(40L)
}

class _URB_SELECT_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var ConfigurationHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Interface: USBD_INTERFACE_INFORMATION get() = memberAt(32L)
}

class _URB_SET_FRAME_LENGTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Hdr: _URB_HEADER get() = memberAt(0L)
    var FrameLengthDelta: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

