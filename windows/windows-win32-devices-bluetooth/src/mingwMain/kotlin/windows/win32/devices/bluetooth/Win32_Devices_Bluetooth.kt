@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.bluetooth

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(47)

typealias AUTHENTICATION_REQUIREMENTS = Int

const val MITMProtectionNotRequired: Int = 0

const val MITMProtectionRequired: Int = 1

const val MITMProtectionNotRequiredBonding: Int = 2

const val MITMProtectionRequiredBonding: Int = 3

const val MITMProtectionNotRequiredGeneralBonding: Int = 4

const val MITMProtectionRequiredGeneralBonding: Int = 5

const val MITMProtectionNotDefined: Int = 255

const val BTH_MAJORVERSION: UInt = 0x2u

const val BTH_MINORVERSION: UInt = 0x1u

val GUID_BTHPORT_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0x850302au, 0xb344u, 0x4fdau, 0x9be990576b8d46f0uL)

val GUID_BTH_RFCOMM_SERVICE_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0xb142fc3eu, 0xfa4eu, 0x460bu, 0x8abc072b628b3c70uL)

val GUID_BLUETOOTH_RADIO_IN_RANGE: CValue<GUID> get() = guidOf(0xea3b5b82u, 0x26eeu, 0x450eu, 0xb0d8d26fe30a3869uL)

val GUID_BLUETOOTH_RADIO_OUT_OF_RANGE: CValue<GUID> get() = guidOf(0xe28867c9u, 0xc2aau, 0x4cedu, 0xb9694570866037c4uL)

val GUID_BLUETOOTH_L2CAP_EVENT: CValue<GUID> get() = guidOf(0x7eae4030u, 0xb709u, 0x4aa8u, 0xac55e953829c9daauL)

val GUID_BLUETOOTH_HCI_EVENT: CValue<GUID> get() = guidOf(0xfc240062u, 0x1541u, 0x49beu, 0xb46384c4dcd7bf7fuL)

val GUID_BLUETOOTH_AUTHENTICATION_REQUEST: CValue<GUID> get() = guidOf(0x5dc9136du, 0x996cu, 0x46dbu, 0x84f532c0a3f47352uL)

val GUID_BLUETOOTH_KEYPRESS_EVENT: CValue<GUID> get() = guidOf(0xd668dfcdu, 0xf4eu, 0x4efcu, 0xbfe0392eeec5109cuL)

val GUID_BLUETOOTH_HCI_VENDOR_EVENT: CValue<GUID> get() = guidOf(0x547247e6u, 0x45bbu, 0x4c33u, 0xaf8cc00efe15a71duL)

val Bluetooth_Base_UUID: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x1000u, 0x800000805f9b34fbuL)

const val SDP_PROTOCOL_UUID16: UInt = 0x1u

const val UDP_PROTOCOL_UUID16: UInt = 0x2u

const val RFCOMM_PROTOCOL_UUID16: UInt = 0x3u

const val TCP_PROTOCOL_UUID16: UInt = 0x4u

const val TCSBIN_PROTOCOL_UUID16: UInt = 0x5u

const val TCSAT_PROTOCOL_UUID16: UInt = 0x6u

const val ATT_PROTOCOL_UUID16: UInt = 0x7u

const val OBEX_PROTOCOL_UUID16: UInt = 0x8u

const val IP_PROTOCOL_UUID16: UInt = 0x9u

const val FTP_PROTOCOL_UUID16: UInt = 0xau

const val HTTP_PROTOCOL_UUID16: UInt = 0xcu

const val WSP_PROTOCOL_UUID16: UInt = 0xeu

const val BNEP_PROTOCOL_UUID16: UInt = 0xfu

const val UPNP_PROTOCOL_UUID16: UInt = 0x10u

const val HID_PROTOCOL_UUID16: UInt = 0x11u

const val HCCC_PROTOCOL_UUID16: UInt = 0x12u

const val HCDC_PROTOCOL_UUID16: UInt = 0x14u

const val HCN_PROTOCOL_UUID16: UInt = 0x16u

const val AVCTP_PROTOCOL_UUID16: UInt = 0x17u

const val AVDTP_PROTOCOL_UUID16: UInt = 0x19u

const val CMPT_PROTOCOL_UUID16: UInt = 0x1bu

const val UDI_C_PLANE_PROTOCOL_UUID16: UInt = 0x1du

const val L2CAP_PROTOCOL_UUID16: UInt = 0x100u

const val ServiceDiscoveryServerServiceClassID_UUID16: UInt = 0x1000u

const val BrowseGroupDescriptorServiceClassID_UUID16: UInt = 0x1001u

const val PublicBrowseGroupServiceClassID_UUID16: UInt = 0x1002u

const val SerialPortServiceClassID_UUID16: UInt = 0x1101u

const val LANAccessUsingPPPServiceClassID_UUID16: UInt = 0x1102u

const val DialupNetworkingServiceClassID_UUID16: UInt = 0x1103u

const val IrMCSyncServiceClassID_UUID16: UInt = 0x1104u

const val OBEXObjectPushServiceClassID_UUID16: UInt = 0x1105u

const val OBEXFileTransferServiceClassID_UUID16: UInt = 0x1106u

const val IrMcSyncCommandServiceClassID_UUID16: UInt = 0x1107u

const val HeadsetServiceClassID_UUID16: UInt = 0x1108u

const val CordlessTelephonyServiceClassID_UUID16: UInt = 0x1109u

const val AudioSourceServiceClassID_UUID16: UInt = 0x110au

const val AudioSinkServiceClassID_UUID16: UInt = 0x110bu

const val AVRemoteControlTargetServiceClassID_UUID16: UInt = 0x110cu

const val AVRemoteControlServiceClassID_UUID16: UInt = 0x110eu

const val AVRemoteControlControllerServiceClass_UUID16: UInt = 0x110fu

const val IntercomServiceClassID_UUID16: UInt = 0x1110u

const val FaxServiceClassID_UUID16: UInt = 0x1111u

const val HeadsetAudioGatewayServiceClassID_UUID16: UInt = 0x1112u

const val WAPServiceClassID_UUID16: UInt = 0x1113u

const val WAPClientServiceClassID_UUID16: UInt = 0x1114u

const val PANUServiceClassID_UUID16: UInt = 0x1115u

const val NAPServiceClassID_UUID16: UInt = 0x1116u

const val GNServiceClassID_UUID16: UInt = 0x1117u

const val DirectPrintingServiceClassID_UUID16: UInt = 0x1118u

const val ReferencePrintingServiceClassID_UUID16: UInt = 0x1119u

const val ImagingResponderServiceClassID_UUID16: UInt = 0x111bu

const val ImagingAutomaticArchiveServiceClassID_UUID16: UInt = 0x111cu

const val ImagingReferenceObjectsServiceClassID_UUID16: UInt = 0x111du

const val HandsfreeServiceClassID_UUID16: UInt = 0x111eu

const val HandsfreeAudioGatewayServiceClassID_UUID16: UInt = 0x111fu

const val DirectPrintingReferenceObjectsServiceClassID_UUID16: UInt = 0x1120u

const val ReflectsUIServiceClassID_UUID16: UInt = 0x1121u

const val PrintingStatusServiceClassID_UUID16: UInt = 0x1123u

const val HumanInterfaceDeviceServiceClassID_UUID16: UInt = 0x1124u

const val HCRPrintServiceClassID_UUID16: UInt = 0x1126u

const val HCRScanServiceClassID_UUID16: UInt = 0x1127u

const val CommonISDNAccessServiceClassID_UUID16: UInt = 0x1128u

const val VideoConferencingGWServiceClassID_UUID16: UInt = 0x1129u

const val UDIMTServiceClassID_UUID16: UInt = 0x112au

const val UDITAServiceClassID_UUID16: UInt = 0x112bu

const val AudioVideoServiceClassID_UUID16: UInt = 0x112cu

const val SimAccessServiceClassID_UUID16: UInt = 0x112du

const val PhonebookAccessPceServiceClassID_UUID16: UInt = 0x112eu

const val PhonebookAccessPseServiceClassID_UUID16: UInt = 0x112fu

const val HeadsetHSServiceClassID_UUID16: UInt = 0x1131u

const val MessageAccessServerServiceClassID_UUID16: UInt = 0x1132u

const val MessageNotificationServerServiceClassID_UUID16: UInt = 0x1133u

const val GNSSServerServiceClassID_UUID16: UInt = 0x1136u

const val ThreeDimensionalDisplayServiceClassID_UUID16: UInt = 0x1137u

const val ThreeDimensionalGlassesServiceClassID_UUID16: UInt = 0x1138u

const val MPSServiceClassID_UUID16: UInt = 0x113bu

const val CTNAccessServiceClassID_UUID16: UInt = 0x113cu

const val CTNNotificationServiceClassID_UUID16: UInt = 0x113du

const val PnPInformationServiceClassID_UUID16: UInt = 0x1200u

const val GenericNetworkingServiceClassID_UUID16: UInt = 0x1201u

const val GenericFileTransferServiceClassID_UUID16: UInt = 0x1202u

const val GenericAudioServiceClassID_UUID16: UInt = 0x1203u

const val GenericTelephonyServiceClassID_UUID16: UInt = 0x1204u

const val UPnpServiceClassID_UUID16: UInt = 0x1205u

const val UPnpIpServiceClassID_UUID16: UInt = 0x1206u

const val ESdpUpnpIpPanServiceClassID_UUID16: UInt = 0x1300u

const val ESdpUpnpIpLapServiceClassID_UUID16: UInt = 0x1301u

const val ESdpUpnpL2capServiceClassID_UUID16: UInt = 0x1302u

const val VideoSourceServiceClassID_UUID16: UInt = 0x1303u

const val VideoSinkServiceClassID_UUID16: UInt = 0x1304u

const val HealthDeviceProfileSourceServiceClassID_UUID16: UInt = 0x1401u

const val HealthDeviceProfileSinkServiceClassID_UUID16: UInt = 0x1402u

const val AdvancedAudioDistributionProfileID_UUID16: UInt = 0x110du

const val ImagingServiceProfileID_UUID16: UInt = 0x111au

const val BasicPrintingProfileID_UUID16: UInt = 0x1122u

const val HardcopyCableReplacementProfileID_UUID16: UInt = 0x1125u

const val PhonebookAccessProfileID_UUID16: UInt = 0x1130u

const val MessageAccessProfileID_UUID16: UInt = 0x1134u

const val GNSSProfileID_UUID16: UInt = 0x1135u

const val ThreeDimensionalSynchronizationProfileID_UUID16: UInt = 0x1139u

const val MPSProfileID_UUID16: UInt = 0x113au

const val CTNProfileID_UUID16: UInt = 0x113eu

const val VideoDistributionProfileID_UUID16: UInt = 0x1305u

const val HealthDeviceProfileID_UUID16: UInt = 0x1400u

const val VideoConferencingServiceClassID_UUID16: UInt = 0x110fu

const val CommonISDNAccessServiceClass_UUID16: UInt = 0x1128u

const val VideoConferencingGWServiceClass_UUID16: UInt = 0x1129u

const val UDIMTServiceClass_UUID16: UInt = 0x112au

const val UDITAServiceClass_UUID16: UInt = 0x112bu

const val AudioVideoServiceClass_UUID16: UInt = 0x112cu

const val CordlessServiceClassID_UUID16: UInt = 0x1109u

const val AudioSinkSourceServiceClassID_UUID16: UInt = 0x110bu

const val AdvancedAudioDistributionServiceClassID_UUID16: UInt = 0x110du

const val ImagingServiceClassID_UUID16: UInt = 0x111au

const val BasicPrintingServiceClassID_UUID16: UInt = 0x1122u

const val HardcopyCableReplacementServiceClassID_UUID16: UInt = 0x1125u

const val BTH_MAX_NAME_SIZE: UInt = 0xf8u

const val BTH_MAX_PIN_SIZE: UInt = 0x10u

const val BTH_LINK_KEY_LENGTH: UInt = 0x10u

const val BTH_MFG_ERICSSON: UInt = 0x0u

const val BTH_MFG_NOKIA: UInt = 0x1u

const val BTH_MFG_INTEL: UInt = 0x2u

const val BTH_MFG_IBM: UInt = 0x3u

const val BTH_MFG_TOSHIBA: UInt = 0x4u

const val BTH_MFG_3COM: UInt = 0x5u

const val BTH_MFG_MICROSOFT: UInt = 0x6u

const val BTH_MFG_LUCENT: UInt = 0x7u

const val BTH_MFG_MOTOROLA: UInt = 0x8u

const val BTH_MFG_INFINEON: UInt = 0x9u

const val BTH_MFG_CSR: UInt = 0xau

const val BTH_MFG_SILICONWAVE: UInt = 0xbu

const val BTH_MFG_DIGIANSWER: UInt = 0xcu

const val BTH_MFG_TI: UInt = 0xdu

const val BTH_MFG_PARTHUS: UInt = 0xeu

const val BTH_MFG_BROADCOM: UInt = 0xfu

const val BTH_MFG_MITEL: UInt = 0x10u

const val BTH_MFG_WIDCOMM: UInt = 0x11u

const val BTH_MFG_ZEEVO: UInt = 0x12u

const val BTH_MFG_ATMEL: UInt = 0x13u

const val BTH_MFG_MITSIBUSHI: UInt = 0x14u

const val BTH_MFG_RTX_TELECOM: UInt = 0x15u

const val BTH_MFG_KC_TECHNOLOGY: UInt = 0x16u

const val BTH_MFG_NEWLOGIC: UInt = 0x17u

const val BTH_MFG_TRANSILICA: UInt = 0x18u

const val BTH_MFG_ROHDE_SCHWARZ: UInt = 0x19u

const val BTH_MFG_TTPCOM: UInt = 0x1au

const val BTH_MFG_SIGNIA: UInt = 0x1bu

const val BTH_MFG_CONEXANT: UInt = 0x1cu

const val BTH_MFG_QUALCOMM: UInt = 0x1du

const val BTH_MFG_INVENTEL: UInt = 0x1eu

const val BTH_MFG_AVM_BERLIN: UInt = 0x1fu

const val BTH_MFG_BANDSPEED: UInt = 0x20u

const val BTH_MFG_MANSELLA: UInt = 0x21u

const val BTH_MFG_NEC: UInt = 0x22u

const val BTH_MFG_WAVEPLUS_TECHNOLOGY_CO: UInt = 0x23u

const val BTH_MFG_ALCATEL: UInt = 0x24u

const val BTH_MFG_PHILIPS_SEMICONDUCTOR: UInt = 0x25u

const val BTH_MFG_C_TECHNOLOGIES: UInt = 0x26u

const val BTH_MFG_OPEN_INTERFACE: UInt = 0x27u

const val BTH_MFG_RF_MICRO_DEVICES: UInt = 0x28u

const val BTH_MFG_HITACHI: UInt = 0x29u

const val BTH_MFG_SYMBOL_TECHNOLOGIES: UInt = 0x2au

const val BTH_MFG_TENOVIS: UInt = 0x2bu

const val BTH_MFG_MACRONIX_INTERNATIONAL: UInt = 0x2cu

const val BTH_MFG_MARVELL: UInt = 0x48u

const val BTH_MFG_APPLE: UInt = 0x4cu

const val BTH_MFG_NORDIC_SEMICONDUCTORS_ASA: UInt = 0x59u

const val BTH_MFG_ARUBA_NETWORKS: UInt = 0x11bu

const val BTH_MFG_INTERNAL_USE: UInt = 0xffffu

const val SAP_BIT_OFFSET: UInt = 0x0u

const val COD_FORMAT_BIT_OFFSET: UInt = 0x0u

const val COD_MINOR_BIT_OFFSET: UInt = 0x2u

const val COD_FORMAT_MASK: UInt = 0x3u

const val COD_MINOR_MASK: UInt = 0xfcu

const val COD_MAJOR_MASK: UInt = 0x1f00u

const val COD_SERVICE_MASK: UInt = 0xffe000u

const val COD_VERSION: UInt = 0x0u

const val COD_SERVICE_LIMITED: UInt = 0x1u

const val COD_SERVICE_LE_AUDIO: UInt = 0x2u

const val COD_SERVICE_POSITIONING: UInt = 0x8u

const val COD_SERVICE_NETWORKING: UInt = 0x10u

const val COD_SERVICE_RENDERING: UInt = 0x20u

const val COD_SERVICE_CAPTURING: UInt = 0x40u

const val COD_SERVICE_OBJECT_XFER: UInt = 0x80u

const val COD_SERVICE_AUDIO: UInt = 0x100u

const val COD_SERVICE_TELEPHONY: UInt = 0x200u

const val COD_SERVICE_INFORMATION: UInt = 0x400u

const val COD_SERVICE_MAX_COUNT: UInt = 0xau

const val COD_MAJOR_MISCELLANEOUS: UInt = 0x0u

const val COD_MAJOR_COMPUTER: UInt = 0x1u

const val COD_MAJOR_PHONE: UInt = 0x2u

const val COD_MAJOR_LAN_ACCESS: UInt = 0x3u

const val COD_MAJOR_AUDIO: UInt = 0x4u

const val COD_MAJOR_PERIPHERAL: UInt = 0x5u

const val COD_MAJOR_IMAGING: UInt = 0x6u

const val COD_MAJOR_WEARABLE: UInt = 0x7u

const val COD_MAJOR_TOY: UInt = 0x8u

const val COD_MAJOR_HEALTH: UInt = 0x9u

const val COD_MAJOR_UNCLASSIFIED: UInt = 0x1fu

const val COD_COMPUTER_MINOR_UNCLASSIFIED: UInt = 0x0u

const val COD_COMPUTER_MINOR_DESKTOP: UInt = 0x1u

const val COD_COMPUTER_MINOR_SERVER: UInt = 0x2u

const val COD_COMPUTER_MINOR_LAPTOP: UInt = 0x3u

const val COD_COMPUTER_MINOR_HANDHELD: UInt = 0x4u

const val COD_COMPUTER_MINOR_PALM: UInt = 0x5u

const val COD_COMPUTER_MINOR_WEARABLE: UInt = 0x6u

const val COD_PHONE_MINOR_UNCLASSIFIED: UInt = 0x0u

const val COD_PHONE_MINOR_CELLULAR: UInt = 0x1u

const val COD_PHONE_MINOR_CORDLESS: UInt = 0x2u

const val COD_PHONE_MINOR_SMART: UInt = 0x3u

const val COD_PHONE_MINOR_WIRED_MODEM: UInt = 0x4u

const val COD_AUDIO_MINOR_UNCLASSIFIED: UInt = 0x0u

const val COD_AUDIO_MINOR_HEADSET: UInt = 0x1u

const val COD_AUDIO_MINOR_HANDS_FREE: UInt = 0x2u

const val COD_AUDIO_MINOR_HEADSET_HANDS_FREE: UInt = 0x3u

const val COD_AUDIO_MINOR_MICROPHONE: UInt = 0x4u

const val COD_AUDIO_MINOR_LOUDSPEAKER: UInt = 0x5u

const val COD_AUDIO_MINOR_HEADPHONES: UInt = 0x6u

const val COD_AUDIO_MINOR_PORTABLE_AUDIO: UInt = 0x7u

const val COD_AUDIO_MINOR_CAR_AUDIO: UInt = 0x8u

const val COD_AUDIO_MINOR_SET_TOP_BOX: UInt = 0x9u

const val COD_AUDIO_MINOR_HIFI_AUDIO: UInt = 0xau

const val COD_AUDIO_MINOR_VCR: UInt = 0xbu

const val COD_AUDIO_MINOR_VIDEO_CAMERA: UInt = 0xcu

const val COD_AUDIO_MINOR_CAMCORDER: UInt = 0xdu

const val COD_AUDIO_MINOR_VIDEO_MONITOR: UInt = 0xeu

const val COD_AUDIO_MINOR_VIDEO_DISPLAY_LOUDSPEAKER: UInt = 0xfu

const val COD_AUDIO_MINOR_VIDEO_DISPLAY_CONFERENCING: UInt = 0x10u

const val COD_AUDIO_MINOR_GAMING_TOY: UInt = 0x12u

const val COD_PERIPHERAL_MINOR_KEYBOARD_MASK: UInt = 0x10u

const val COD_PERIPHERAL_MINOR_POINTER_MASK: UInt = 0x20u

const val COD_PERIPHERAL_MINOR_NO_CATEGORY: UInt = 0x0u

const val COD_PERIPHERAL_MINOR_JOYSTICK: UInt = 0x1u

const val COD_PERIPHERAL_MINOR_GAMEPAD: UInt = 0x2u

const val COD_PERIPHERAL_MINOR_REMOTE_CONTROL: UInt = 0x3u

const val COD_PERIPHERAL_MINOR_SENSING: UInt = 0x4u

const val COD_IMAGING_MINOR_DISPLAY_MASK: UInt = 0x4u

const val COD_IMAGING_MINOR_CAMERA_MASK: UInt = 0x8u

const val COD_IMAGING_MINOR_SCANNER_MASK: UInt = 0x10u

const val COD_IMAGING_MINOR_PRINTER_MASK: UInt = 0x20u

const val COD_WEARABLE_MINOR_WRIST_WATCH: UInt = 0x1u

const val COD_WEARABLE_MINOR_PAGER: UInt = 0x2u

const val COD_WEARABLE_MINOR_JACKET: UInt = 0x3u

const val COD_WEARABLE_MINOR_HELMET: UInt = 0x4u

const val COD_WEARABLE_MINOR_GLASSES: UInt = 0x5u

const val COD_TOY_MINOR_ROBOT: UInt = 0x1u

const val COD_TOY_MINOR_VEHICLE: UInt = 0x2u

const val COD_TOY_MINOR_DOLL_ACTION_FIGURE: UInt = 0x3u

const val COD_TOY_MINOR_CONTROLLER: UInt = 0x4u

const val COD_TOY_MINOR_GAME: UInt = 0x5u

const val COD_HEALTH_MINOR_BLOOD_PRESSURE_MONITOR: UInt = 0x1u

const val COD_HEALTH_MINOR_THERMOMETER: UInt = 0x2u

const val COD_HEALTH_MINOR_WEIGHING_SCALE: UInt = 0x3u

const val COD_HEALTH_MINOR_GLUCOSE_METER: UInt = 0x4u

const val COD_HEALTH_MINOR_PULSE_OXIMETER: UInt = 0x5u

const val COD_HEALTH_MINOR_HEART_PULSE_MONITOR: UInt = 0x6u

const val COD_HEALTH_MINOR_HEALTH_DATA_DISPLAY: UInt = 0x7u

const val COD_HEALTH_MINOR_STEP_COUNTER: UInt = 0x8u

const val COD_LAN_ACCESS_BIT_OFFSET: UInt = 0x5u

const val COD_LAN_MINOR_MASK: UInt = 0x1cu

const val COD_LAN_ACCESS_MASK: UInt = 0xe0u

const val COD_LAN_MINOR_UNCLASSIFIED: UInt = 0x0u

const val COD_LAN_ACCESS_0_USED: UInt = 0x0u

const val COD_LAN_ACCESS_17_USED: UInt = 0x1u

const val COD_LAN_ACCESS_33_USED: UInt = 0x2u

const val COD_LAN_ACCESS_50_USED: UInt = 0x3u

const val COD_LAN_ACCESS_67_USED: UInt = 0x4u

const val COD_LAN_ACCESS_83_USED: UInt = 0x5u

const val COD_LAN_ACCESS_99_USED: UInt = 0x6u

const val COD_LAN_ACCESS_FULL: UInt = 0x7u

const val BTH_EIR_FLAGS_ID: UInt = 0x1u

const val BTH_EIR_16_UUIDS_PARTIAL_ID: UInt = 0x2u

const val BTH_EIR_16_UUIDS_COMPLETE_ID: UInt = 0x3u

const val BTH_EIR_32_UUIDS_PARTIAL_ID: UInt = 0x4u

const val BTH_EIR_32_UUIDS_COMPLETE_ID: UInt = 0x5u

const val BTH_EIR_128_UUIDS_PARTIAL_ID: UInt = 0x6u

const val BTH_EIR_128_UUIDS_COMPLETE_ID: UInt = 0x7u

const val BTH_EIR_LOCAL_NAME_PARTIAL_ID: UInt = 0x8u

const val BTH_EIR_LOCAL_NAME_COMPLETE_ID: UInt = 0x9u

const val BTH_EIR_TX_POWER_LEVEL_ID: UInt = 0xau

const val BTH_EIR_OOB_OPT_DATA_LEN_ID: UInt = 0xbu

const val BTH_EIR_OOB_BD_ADDR_ID: UInt = 0xcu

const val BTH_EIR_OOB_COD_ID: UInt = 0xdu

const val BTH_EIR_OOB_SP_HASH_ID: UInt = 0xeu

const val BTH_EIR_OOB_SP_RANDOMIZER_ID: UInt = 0xfu

const val BTH_EIR_MANUFACTURER_ID: UInt = 0xffu

const val BTH_EIR_SIZE: UInt = 0xf0u

const val LAP_GIAC_VALUE: UInt = 0x9e8b33u

const val LAP_LIAC_VALUE: UInt = 0x9e8b00u

const val BTH_ADDR_IAC_FIRST: UInt = 0x9e8b00u

const val BTH_ADDR_IAC_LAST: UInt = 0x9e8b3fu

const val BTH_ADDR_LIAC: UInt = 0x9e8b00u

const val BTH_ADDR_GIAC: UInt = 0x9e8b33u

const val BTH_ERROR_SUCCESS: UInt = 0x0u

const val BTH_ERROR_UNKNOWN_HCI_COMMAND: UInt = 0x1u

const val BTH_ERROR_NO_CONNECTION: UInt = 0x2u

const val BTH_ERROR_HARDWARE_FAILURE: UInt = 0x3u

const val BTH_ERROR_PAGE_TIMEOUT: UInt = 0x4u

const val BTH_ERROR_AUTHENTICATION_FAILURE: UInt = 0x5u

const val BTH_ERROR_KEY_MISSING: UInt = 0x6u

const val BTH_ERROR_MEMORY_FULL: UInt = 0x7u

const val BTH_ERROR_CONNECTION_TIMEOUT: UInt = 0x8u

const val BTH_ERROR_MAX_NUMBER_OF_CONNECTIONS: UInt = 0x9u

const val BTH_ERROR_MAX_NUMBER_OF_SCO_CONNECTIONS: UInt = 0xau

const val BTH_ERROR_ACL_CONNECTION_ALREADY_EXISTS: UInt = 0xbu

const val BTH_ERROR_COMMAND_DISALLOWED: UInt = 0xcu

const val BTH_ERROR_HOST_REJECTED_LIMITED_RESOURCES: UInt = 0xdu

const val BTH_ERROR_HOST_REJECTED_SECURITY_REASONS: UInt = 0xeu

const val BTH_ERROR_HOST_REJECTED_PERSONAL_DEVICE: UInt = 0xfu

const val BTH_ERROR_HOST_TIMEOUT: UInt = 0x10u

const val BTH_ERROR_UNSUPPORTED_FEATURE_OR_PARAMETER: UInt = 0x11u

const val BTH_ERROR_INVALID_HCI_PARAMETER: UInt = 0x12u

const val BTH_ERROR_REMOTE_USER_ENDED_CONNECTION: UInt = 0x13u

const val BTH_ERROR_REMOTE_LOW_RESOURCES: UInt = 0x14u

const val BTH_ERROR_REMOTE_POWERING_OFF: UInt = 0x15u

const val BTH_ERROR_LOCAL_HOST_TERMINATED_CONNECTION: UInt = 0x16u

const val BTH_ERROR_REPEATED_ATTEMPTS: UInt = 0x17u

const val BTH_ERROR_PAIRING_NOT_ALLOWED: UInt = 0x18u

const val BTH_ERROR_UKNOWN_LMP_PDU: UInt = 0x19u

const val BTH_ERROR_UNSUPPORTED_REMOTE_FEATURE: UInt = 0x1au

const val BTH_ERROR_SCO_OFFSET_REJECTED: UInt = 0x1bu

const val BTH_ERROR_SCO_INTERVAL_REJECTED: UInt = 0x1cu

const val BTH_ERROR_SCO_AIRMODE_REJECTED: UInt = 0x1du

const val BTH_ERROR_INVALID_LMP_PARAMETERS: UInt = 0x1eu

const val BTH_ERROR_UNSPECIFIED_ERROR: UInt = 0x1fu

const val BTH_ERROR_UNSUPPORTED_LMP_PARM_VALUE: UInt = 0x20u

const val BTH_ERROR_ROLE_CHANGE_NOT_ALLOWED: UInt = 0x21u

const val BTH_ERROR_LMP_RESPONSE_TIMEOUT: UInt = 0x22u

const val BTH_ERROR_LMP_TRANSACTION_COLLISION: UInt = 0x23u

const val BTH_ERROR_LMP_PDU_NOT_ALLOWED: UInt = 0x24u

const val BTH_ERROR_ENCRYPTION_MODE_NOT_ACCEPTABLE: UInt = 0x25u

const val BTH_ERROR_UNIT_KEY_NOT_USED: UInt = 0x26u

const val BTH_ERROR_QOS_IS_NOT_SUPPORTED: UInt = 0x27u

const val BTH_ERROR_INSTANT_PASSED: UInt = 0x28u

const val BTH_ERROR_PAIRING_WITH_UNIT_KEY_NOT_SUPPORTED: UInt = 0x29u

const val BTH_ERROR_DIFFERENT_TRANSACTION_COLLISION: UInt = 0x2au

const val BTH_ERROR_QOS_UNACCEPTABLE_PARAMETER: UInt = 0x2cu

const val BTH_ERROR_QOS_REJECTED: UInt = 0x2du

const val BTH_ERROR_CHANNEL_CLASSIFICATION_NOT_SUPPORTED: UInt = 0x2eu

const val BTH_ERROR_INSUFFICIENT_SECURITY: UInt = 0x2fu

const val BTH_ERROR_PARAMETER_OUT_OF_MANDATORY_RANGE: UInt = 0x30u

const val BTH_ERROR_ROLE_SWITCH_PENDING: UInt = 0x32u

const val BTH_ERROR_RESERVED_SLOT_VIOLATION: UInt = 0x34u

const val BTH_ERROR_ROLE_SWITCH_FAILED: UInt = 0x35u

const val BTH_ERROR_EXTENDED_INQUIRY_RESPONSE_TOO_LARGE: UInt = 0x36u

const val BTH_ERROR_SECURE_SIMPLE_PAIRING_NOT_SUPPORTED_BY_HOST: UInt = 0x37u

const val BTH_ERROR_HOST_BUSY_PAIRING: UInt = 0x38u

const val BTH_ERROR_CONNECTION_REJECTED_DUE_TO_NO_SUITABLE_CHANNEL_FOUND: UInt = 0x39u

const val BTH_ERROR_CONTROLLER_BUSY: UInt = 0x3au

const val BTH_ERROR_UNACCEPTABLE_CONNECTION_INTERVAL: UInt = 0x3bu

const val BTH_ERROR_DIRECTED_ADVERTISING_TIMEOUT: UInt = 0x3cu

const val BTH_ERROR_CONNECTION_TERMINATED_DUE_TO_MIC_FAILURE: UInt = 0x3du

const val BTH_ERROR_CONNECTION_FAILED_TO_BE_ESTABLISHED: UInt = 0x3eu

const val BTH_ERROR_MAC_CONNECTION_FAILED: UInt = 0x3fu

const val BTH_ERROR_COARSE_CLOCK_ADJUSTMENT_REJECTED: UInt = 0x40u

const val BTH_ERROR_TYPE_0_SUBMAP_NOT_DEFINED: UInt = 0x41u

const val BTH_ERROR_UNKNOWN_ADVERTISING_IDENTIFIER: UInt = 0x42u

const val BTH_ERROR_LIMIT_REACHED: UInt = 0x43u

const val BTH_ERROR_OPERATION_CANCELLED_BY_HOST: UInt = 0x44u

const val BTH_ERROR_PACKET_TOO_LONG: UInt = 0x45u

const val BTH_ERROR_UNSPECIFIED: UInt = 0xffu

const val L2CAP_MIN_MTU: UInt = 0x30u

const val L2CAP_MAX_MTU: UInt = 0xffffu

const val L2CAP_DEFAULT_MTU: UInt = 0x2a0u

const val MAX_L2CAP_PING_DATA_LENGTH: UInt = 0x2cu

const val MAX_L2CAP_INFO_DATA_LENGTH: UInt = 0x2cu

const val BDIF_ADDRESS: UInt = 0x1u

const val BDIF_COD: UInt = 0x2u

const val BDIF_NAME: UInt = 0x4u

const val BDIF_PAIRED: UInt = 0x8u

const val BDIF_PERSONAL: UInt = 0x10u

const val BDIF_CONNECTED: UInt = 0x20u

const val BDIF_SHORT_NAME: UInt = 0x40u

const val BDIF_VISIBLE: UInt = 0x80u

const val BDIF_SSP_SUPPORTED: UInt = 0x100u

const val BDIF_SSP_PAIRED: UInt = 0x200u

const val BDIF_SSP_MITM_PROTECTED: UInt = 0x400u

const val BDIF_RSSI: UInt = 0x1000u

const val BDIF_EIR: UInt = 0x2000u

const val BDIF_BR: UInt = 0x4000u

const val BDIF_LE: UInt = 0x8000u

const val BDIF_LE_PAIRED: UInt = 0x10000u

const val BDIF_LE_PERSONAL: UInt = 0x20000u

const val BDIF_LE_MITM_PROTECTED: UInt = 0x40000u

const val BDIF_LE_PRIVACY_ENABLED: UInt = 0x80000u

const val BDIF_LE_RANDOM_ADDRESS_TYPE: UInt = 0x100000u

const val BDIF_LE_DISCOVERABLE: UInt = 0x200000u

const val BDIF_LE_NAME: UInt = 0x400000u

const val BDIF_LE_VISIBLE: UInt = 0x800000u

const val BDIF_LE_CONNECTED: UInt = 0x1000000u

const val BDIF_LE_CONNECTABLE: UInt = 0x2000000u

const val BDIF_BR_SECURE_CONNECTION_PAIRED: UInt = 0x8000000u

const val BDIF_LE_SECURE_CONNECTION_PAIRED: UInt = 0x10000000u

const val BDIF_DEBUGKEY: UInt = 0x20000000u

const val BDIF_LE_DEBUGKEY: UInt = 0x40000000u

const val BDIF_TX_POWER: UInt = 0x80000000u

const val HCI_CONNECTION_TYPE_ACL: UInt = 0x1u

const val HCI_CONNECTION_TYPE_SCO: UInt = 0x2u

const val HCI_CONNECTION_TYPE_LE: UInt = 0x3u

const val HCI_CONNNECTION_TYPE_ACL: UInt = 0x1u

const val HCI_CONNNECTION_TYPE_SCO: UInt = 0x2u

const val BTH_MAX_SERVICE_NAME_SIZE: UInt = 0x100u

const val MAX_UUIDS_IN_QUERY: UInt = 0xcu

const val BTH_VID_DEFAULT_VALUE: UInt = 0xffffu

const val SDP_ERROR_INVALID_SDP_VERSION: UInt = 0x1u

const val SDP_ERROR_INVALID_RECORD_HANDLE: UInt = 0x2u

const val SDP_ERROR_INVALID_REQUEST_SYNTAX: UInt = 0x3u

const val SDP_ERROR_INVALID_PDU_SIZE: UInt = 0x4u

const val SDP_ERROR_INVALID_CONTINUATION_STATE: UInt = 0x5u

const val SDP_ERROR_INSUFFICIENT_RESOURCES: UInt = 0x6u

const val SDP_ATTRIB_RECORD_HANDLE: UInt = 0x0u

const val SDP_ATTRIB_CLASS_ID_LIST: UInt = 0x1u

const val SDP_ATTRIB_RECORD_STATE: UInt = 0x2u

const val SDP_ATTRIB_SERVICE_ID: UInt = 0x3u

const val SDP_ATTRIB_PROTOCOL_DESCRIPTOR_LIST: UInt = 0x4u

const val SDP_ATTRIB_BROWSE_GROUP_LIST: UInt = 0x5u

const val SDP_ATTRIB_LANG_BASE_ATTRIB_ID_LIST: UInt = 0x6u

const val SDP_ATTRIB_INFO_TIME_TO_LIVE: UInt = 0x7u

const val SDP_ATTRIB_AVAILABILITY: UInt = 0x8u

const val SDP_ATTRIB_PROFILE_DESCRIPTOR_LIST: UInt = 0x9u

const val SDP_ATTRIB_DOCUMENTATION_URL: UInt = 0xau

const val SDP_ATTRIB_CLIENT_EXECUTABLE_URL: UInt = 0xbu

const val SDP_ATTRIB_ICON_URL: UInt = 0xcu

const val SDP_ATTRIB_ADDITIONAL_PROTOCOL_DESCRIPTOR_LIST: UInt = 0xdu

const val SDP_ATTRIB_PROFILE_SPECIFIC: UInt = 0x200u

const val LANG_BASE_LANGUAGE_INDEX: UInt = 0x0u

const val LANG_BASE_ENCODING_INDEX: UInt = 0x1u

const val LANG_BASE_OFFSET_INDEX: UInt = 0x2u

const val LANG_DEFAULT_ID: UInt = 0x100u

const val LANGUAGE_EN_US: UInt = 0x656eu

const val ENCODING_UTF_8: UInt = 0x6au

const val STRING_NAME_OFFSET: UInt = 0x0u

const val STRING_DESCRIPTION_OFFSET: UInt = 0x1u

const val STRING_PROVIDER_NAME_OFFSET: UInt = 0x2u

const val SDP_ATTRIB_SDP_VERSION_NUMBER_LIST: UInt = 0x200u

const val SDP_ATTRIB_SDP_DATABASE_STATE: UInt = 0x201u

const val SDP_ATTRIB_BROWSE_GROUP_ID: UInt = 0x200u

const val SDP_ATTRIB_CORDLESS_EXTERNAL_NETWORK: UInt = 0x301u

const val SDP_ATTRIB_FAX_CLASS_1_SUPPORT: UInt = 0x302u

const val SDP_ATTRIB_FAX_CLASS_2_0_SUPPORT: UInt = 0x303u

const val SDP_ATTRIB_FAX_CLASS_2_SUPPORT: UInt = 0x304u

const val SDP_ATTRIB_FAX_AUDIO_FEEDBACK_SUPPORT: UInt = 0x305u

const val SDP_ATTRIB_HEADSET_REMOTE_AUDIO_VOLUME_CONTROL: UInt = 0x302u

const val SDP_ATTRIB_LAN_LPSUBNET: UInt = 0x200u

const val SDP_ATTRIB_OBJECT_PUSH_SUPPORTED_FORMATS_LIST: UInt = 0x303u

const val SDP_ATTRIB_SYNCH_SUPPORTED_DATA_STORES_LIST: UInt = 0x301u

const val SDP_ATTRIB_SERVICE_VERSION: UInt = 0x300u

const val SDP_ATTRIB_PAN_NETWORK_ADDRESS: UInt = 0x306u

const val SDP_ATTRIB_PAN_WAP_GATEWAY: UInt = 0x307u

const val SDP_ATTRIB_PAN_HOME_PAGE_URL: UInt = 0x308u

const val SDP_ATTRIB_PAN_WAP_STACK_TYPE: UInt = 0x309u

const val SDP_ATTRIB_PAN_SECURITY_DESCRIPTION: UInt = 0x30au

const val SDP_ATTRIB_PAN_NET_ACCESS_TYPE: UInt = 0x30bu

const val SDP_ATTRIB_PAN_MAX_NET_ACCESS_RATE: UInt = 0x30cu

const val SDP_ATTRIB_IMAGING_SUPPORTED_CAPABILITIES: UInt = 0x310u

const val SDP_ATTRIB_IMAGING_SUPPORTED_FEATURES: UInt = 0x311u

const val SDP_ATTRIB_IMAGING_SUPPORTED_FUNCTIONS: UInt = 0x312u

const val SDP_ATTRIB_IMAGING_TOTAL_DATA_CAPACITY: UInt = 0x313u

const val SDP_ATTRIB_DI_SPECIFICATION_ID: UInt = 0x200u

const val SDP_ATTRIB_DI_VENDOR_ID: UInt = 0x201u

const val SDP_ATTRIB_DI_PRODUCT_ID: UInt = 0x202u

const val SDP_ATTRIB_DI_VERSION: UInt = 0x203u

const val SDP_ATTRIB_DI_PRIMARY_RECORD: UInt = 0x204u

const val SDP_ATTRIB_DI_VENDOR_ID_SOURCE: UInt = 0x205u

const val SDP_ATTRIB_HID_DEVICE_RELEASE_NUMBER: UInt = 0x200u

const val SDP_ATTRIB_HID_PARSER_VERSION: UInt = 0x201u

const val SDP_ATTRIB_HID_DEVICE_SUBCLASS: UInt = 0x202u

const val SDP_ATTRIB_HID_COUNTRY_CODE: UInt = 0x203u

const val SDP_ATTRIB_HID_VIRTUAL_CABLE: UInt = 0x204u

const val SDP_ATTRIB_HID_RECONNECT_INITIATE: UInt = 0x205u

const val SDP_ATTRIB_HID_DESCRIPTOR_LIST: UInt = 0x206u

const val SDP_ATTRIB_HID_LANG_ID_BASE_LIST: UInt = 0x207u

const val SDP_ATTRIB_HID_SDP_DISABLE: UInt = 0x208u

const val SDP_ATTRIB_HID_BATTERY_POWER: UInt = 0x209u

const val SDP_ATTRIB_HID_REMOTE_WAKE: UInt = 0x20au

const val SDP_ATTRIB_HID_PROFILE_VERSION: UInt = 0x20bu

const val SDP_ATTRIB_HID_SUPERVISION_TIMEOUT: UInt = 0x20cu

const val SDP_ATTRIB_HID_NORMALLY_CONNECTABLE: UInt = 0x20du

const val SDP_ATTRIB_HID_BOOT_DEVICE: UInt = 0x20eu

const val SDP_ATTRIB_HID_SSR_HOST_MAX_LATENCY: UInt = 0x20fu

const val SDP_ATTRIB_HID_SSR_HOST_MIN_TIMEOUT: UInt = 0x210u

const val SDP_ATTRIB_A2DP_SUPPORTED_FEATURES: UInt = 0x311u

const val SDP_ATTRIB_AVRCP_SUPPORTED_FEATURES: UInt = 0x311u

const val SDP_ATTRIB_HFP_SUPPORTED_FEATURES: UInt = 0x311u

const val AVRCP_SUPPORTED_FEATURES_CATEGORY_1: UInt = 0x1u

const val AVRCP_SUPPORTED_FEATURES_CATEGORY_2: UInt = 0x2u

const val AVRCP_SUPPORTED_FEATURES_CATEGORY_3: UInt = 0x4u

const val AVRCP_SUPPORTED_FEATURES_CATEGORY_4: UInt = 0x8u

const val AVRCP_SUPPORTED_FEATURES_CT_BROWSING: UInt = 0x40u

const val AVRCP_SUPPORTED_FEATURES_CT_COVER_ART_IMAGE_PROPERTIES: UInt = 0x80u

const val AVRCP_SUPPORTED_FEATURES_CT_COVER_ART_IMAGE: UInt = 0x100u

const val AVRCP_SUPPORTED_FEATURES_CT_COVER_ART_LINKED_THUMBNAIL: UInt = 0x200u

const val AVRCP_SUPPORTED_FEATURES_TG_PLAYER_APPLICATION_SETTINGS: UInt = 0x10u

const val AVRCP_SUPPORTED_FEATURES_TG_GROUP_NAVIGATION: UInt = 0x20u

const val AVRCP_SUPPORTED_FEATURES_TG_BROWSING: UInt = 0x40u

const val AVRCP_SUPPORTED_FEATURES_TG_MULTIPLE_PLAYER_APPLICATIONS: UInt = 0x80u

const val AVRCP_SUPPORTED_FEATURES_TG_COVER_ART: UInt = 0x100u

const val A2DP_SINK_SUPPORTED_FEATURES_HEADPHONE: UInt = 0x1u

const val A2DP_SINK_SUPPORTED_FEATURES_SPEAKER: UInt = 0x2u

const val A2DP_SINK_SUPPORTED_FEATURES_RECORDER: UInt = 0x4u

const val A2DP_SINK_SUPPORTED_FEATURES_AMPLIFIER: UInt = 0x8u

const val A2DP_SOURCE_SUPPORTED_FEATURES_PLAYER: UInt = 0x1u

const val A2DP_SOURCE_SUPPORTED_FEATURES_MICROPHONE: UInt = 0x2u

const val A2DP_SOURCE_SUPPORTED_FEATURES_TUNER: UInt = 0x4u

const val A2DP_SOURCE_SUPPORTED_FEATURES_MIXER: UInt = 0x8u

const val HFP_AG_SDP_SUPPORTED_FEATURE_THREE_WAY_CALLING: UInt = 0x1u

const val HFP_AG_SDP_SUPPORTED_FEATURE_ECHO_CANCELLATION: UInt = 0x2u

const val HFP_AG_SDP_SUPPORTED_FEATURE_VOICE_RECOGNITION: UInt = 0x4u

const val HFP_AG_SDP_SUPPORTED_FEATURE_INBAND_RING_TONE: UInt = 0x8u

const val HFP_AG_SDP_SUPPORTED_FEATURE_VOICE_TAG: UInt = 0x10u

const val HFP_AG_SDP_SUPPORTED_FEATURE_WIDE_BAND_SPEECH: UInt = 0x20u

const val HFP_AG_SDP_SUPPORTED_FEATURE_ENHANCED_VOICE_RECOGNITION: UInt = 0x40u

const val HFP_AG_SDP_SUPPORTED_FEATURE_VOICE_RECOGNITION_TEXT: UInt = 0x80u

const val HFP_AG_SDP_SUPPORTED_FEATURE_SUPER_WIDE_BAND_SPEECH: UInt = 0x100u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_THREE_WAY_CALLING: UInt = 0x1u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_ECHO_CANCELLATION: UInt = 0x2u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_VOICE_RECOGNITION: UInt = 0x4u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_INBAND_RING_TONE: UInt = 0x8u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_VOICE_TAG: UInt = 0x10u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_REJECT_CALL: UInt = 0x20u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_ENHANCED_CALL_STATUS: UInt = 0x40u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_ENHANCED_CALL_CONTROL: UInt = 0x80u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_EXTENDED_ERROR_CODES: UInt = 0x100u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_CODEC_NEGOTIATION: UInt = 0x200u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_HF_INDICATORS: UInt = 0x400u

const val HFP_AG_BRSF_SUPPORTED_FEATURE_ESCO_S4_SETTINGS: UInt = 0x800u

const val HFP_NETWORK_NO_ABILITY_TO_REJECT: UInt = 0x0u

const val HFP_NETWORK_ABILITY_TO_REJECT: UInt = 0x1u

const val HFP_HF_SDP_SUPPORTED_FEATURE_ECHO_CANCELLATION: UInt = 0x1u

const val HFP_HF_SDP_SUPPORTED_FEATURE_THREE_WAY_CALLING: UInt = 0x2u

const val HFP_HF_SDP_SUPPORTED_FEATURE_CLI_PRESENTATION: UInt = 0x4u

const val HFP_HF_SDP_SUPPORTED_FEATURE_VOICE_RECOGNITION: UInt = 0x8u

const val HFP_HF_SDP_SUPPORTED_FEATURE_REMOTE_VOLUME_CONTROL: UInt = 0x10u

const val HFP_HF_SDP_SUPPORTED_FEATURE_WIDE_BAND_SPEECH: UInt = 0x20u

const val HFP_HF_SDP_SUPPORTED_FEATURE_ENHANCED_VOICE_RECOGNITION: UInt = 0x40u

const val HFP_HF_SDP_SUPPORTED_FEATURE_SUPER_WIDE_BAND_SPEECH: UInt = 0x80u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_ECHO_CANCELLATION: UInt = 0x1u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_THREE_WAY_CALLING: UInt = 0x2u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_CLI_PRESENTATION: UInt = 0x4u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_VOICE_RECOGNITION: UInt = 0x8u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_REMOTE_VOLUME_CONTROL: UInt = 0x10u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_ENHANCED_CALL_STATUS: UInt = 0x20u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_ENHANCED_CALL_CONTROL: UInt = 0x40u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_CODEC_NEGOTIATION: UInt = 0x80u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_HF_INDICATORS: UInt = 0x100u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_ESCO_S4_SETTINGS: UInt = 0x200u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_ENHANCED_VOICE_RECOGNITION: UInt = 0x400u

const val HFP_HF_BRSF_SUPPORTED_FEATURE_VOICE_RECOGNITION_TEXT: UInt = 0x800u

const val CORDLESS_EXTERNAL_NETWORK_PSTN: UInt = 0x1u

const val CORDLESS_EXTERNAL_NETWORK_ISDN: UInt = 0x2u

const val CORDLESS_EXTERNAL_NETWORK_GSM: UInt = 0x3u

const val CORDLESS_EXTERNAL_NETWORK_CDMA: UInt = 0x4u

const val CORDLESS_EXTERNAL_NETWORK_ANALOG_CELLULAR: UInt = 0x5u

const val CORDLESS_EXTERNAL_NETWORK_PACKET_SWITCHED: UInt = 0x6u

const val CORDLESS_EXTERNAL_NETWORK_OTHER: UInt = 0x7u

const val OBJECT_PUSH_FORMAT_VCARD_2_1: UInt = 0x1u

const val OBJECT_PUSH_FORMAT_VCARD_3_0: UInt = 0x2u

const val OBJECT_PUSH_FORMAT_VCAL_1_0: UInt = 0x3u

const val OBJECT_PUSH_FORMAT_ICAL_2_0: UInt = 0x4u

const val OBJECT_PUSH_FORMAT_VNOTE: UInt = 0x5u

const val OBJECT_PUSH_FORMAT_VMESSAGE: UInt = 0x6u

const val OBJECT_PUSH_FORMAT_ANY: UInt = 0xffu

const val SYNCH_DATA_STORE_PHONEBOOK: UInt = 0x1u

const val SYNCH_DATA_STORE_CALENDAR: UInt = 0x3u

const val SYNCH_DATA_STORE_NOTES: UInt = 0x5u

const val SYNCH_DATA_STORE_MESSAGES: UInt = 0x6u

const val DI_VENDOR_ID_SOURCE_BLUETOOTH_SIG: UInt = 0x1u

const val DI_VENDOR_ID_SOURCE_USB_IF: UInt = 0x2u

const val PSM_SDP: UInt = 0x1u

const val PSM_RFCOMM: UInt = 0x3u

const val PSM_TCS_BIN: UInt = 0x5u

const val PSM_TCS_BIN_CORDLESS: UInt = 0x7u

const val PSM_BNEP: UInt = 0xfu

const val PSM_HID_CONTROL: UInt = 0x11u

const val PSM_HID_INTERRUPT: UInt = 0x13u

const val PSM_UPNP: UInt = 0x15u

const val PSM_AVCTP: UInt = 0x17u

const val PSM_AVDTP: UInt = 0x19u

const val PSM_AVCTP_BROWSE: UInt = 0x1bu

const val PSM_UDI_C_PLANE: UInt = 0x1du

const val PSM_ATT: UInt = 0x1fu

const val PSM_3DSP: UInt = 0x21u

const val PSM_LE_IPSP: UInt = 0x23u

const val STR_ADDR_FMTA: String = "(%02x:%02x:%02x:%02x:%02x:%02x)"

const val STR_ADDR_FMTW: String = "(%02x:%02x:%02x:%02x:%02x:%02x)"

const val STR_ADDR_SHORT_FMTA: String = "%04x%08x"

const val STR_ADDR_SHORT_FMTW: String = "%04x%08x"

const val STR_USBHCI_CLASS_HARDWAREIDA: String = "USB\\Class_E0&SubClass_01&Prot_01"

const val STR_USBHCI_CLASS_HARDWAREIDW: String = "USB\\Class_E0&SubClass_01&Prot_01"

const val STR_ADDR_FMT: String = "(%02x:%02x:%02x:%02x:%02x:%02x)"

const val STR_ADDR_SHORT_FMT: String = "%04x%08x"

const val STR_USBHCI_CLASS_HARDWAREID: String = "USB\\Class_E0&SubClass_01&Prot_01"

const val BTH_IOCTL_BASE: UInt = 0x0u

const val SDP_CONNECT_CACHE: UInt = 0x1u

const val SDP_CONNECT_ALLOW_PIN: UInt = 0x2u

const val SDP_REQUEST_TO_DEFAULT: UInt = 0x0u

const val SDP_REQUEST_TO_MIN: UInt = 0xau

const val SDP_REQUEST_TO_MAX: UInt = 0x2du

const val SERVICE_OPTION_DO_NOT_PUBLISH: UInt = 0x2u

const val SERVICE_OPTION_NO_PUBLIC_BROWSE: UInt = 0x4u

const val SERVICE_OPTION_DO_NOT_PUBLISH_EIR: UInt = 0x8u

const val SERVICE_SECURITY_USE_DEFAULTS: UInt = 0x0u

const val SERVICE_SECURITY_NONE: UInt = 0x1u

const val SERVICE_SECURITY_AUTHORIZE: UInt = 0x2u

const val SERVICE_SECURITY_AUTHENTICATE: UInt = 0x4u

const val SERVICE_SECURITY_ENCRYPT_REQUIRED: UInt = 0x10u

const val SERVICE_SECURITY_ENCRYPT_OPTIONAL: UInt = 0x20u

const val SERVICE_SECURITY_DISABLED: UInt = 0x10000000u

const val SERVICE_SECURITY_NO_ASK: UInt = 0x20000000u

const val SDP_SEARCH_NO_PARSE_CHECK: UInt = 0x1u

const val SDP_SEARCH_NO_FORMAT_CHECK: UInt = 0x2u

const val BTH_HOST_FEATURE_ENHANCED_RETRANSMISSION_MODE: ULong = 0x1uL

const val BTH_HOST_FEATURE_STREAMING_MODE: ULong = 0x2uL

const val BTH_HOST_FEATURE_LOW_ENERGY: ULong = 0x4uL

const val BTH_HOST_FEATURE_SCO_HCI: ULong = 0x8uL

const val BTH_HOST_FEATURE_SCO_HCIBYPASS: ULong = 0x10uL

const val BLUETOOTH_MAX_NAME_SIZE: UInt = 0xf8u

const val BLUETOOTH_MAX_PASSKEY_SIZE: UInt = 0x10u

const val BLUETOOTH_MAX_PASSKEY_BUFFER_SIZE: UInt = 0x11u

const val BLUETOOTH_MAX_SERVICE_NAME_SIZE: UInt = 0x100u

const val BLUETOOTH_DEVICE_NAME_SIZE: UInt = 0x100u

const val BLUETOOTH_SERVICE_DISABLE: UInt = 0x0u

const val BLUETOOTH_SERVICE_ENABLE: UInt = 0x1u

val GUID_BLUETOOTHLE_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0x781aee18u, 0x7733u, 0x4ce4u, 0xadd091f41c67b592uL)

val GUID_BLUETOOTH_GATT_SERVICE_DEVICE_INTERFACE: CValue<GUID> get() = guidOf(0x6e3bb679u, 0x4372u, 0x40c8u, 0x9eaa4509df260cd8uL)

val BTH_LE_ATT_BLUETOOTH_BASE_GUID: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x1000u, 0x800000805f9b34fbuL)

const val BTH_LE_SERVICE_GAP: UInt = 0x1800u

const val BTH_LE_SERVICE_GATT: UInt = 0x1801u

const val BTH_LE_GATT_ATTRIBUTE_TYPE_PRIMARY_SERVICE: UInt = 0x2800u

const val BTH_LE_GATT_ATTRIBUTE_TYPE_SECONDARY_SERVICE: UInt = 0x2801u

const val BTH_LE_GATT_ATTRIBUTE_TYPE_INCLUDE: UInt = 0x2802u

const val BTH_LE_GATT_ATTRIBUTE_TYPE_CHARACTERISTIC: UInt = 0x2803u

const val BTH_LE_GATT_CHARACTERISTIC_DESCRIPTOR_EXTENDED_PROPERTIES: UInt = 0x2900u

const val BTH_LE_GATT_CHARACTERISTIC_DESCRIPTOR_USER_DESCRIPTION: UInt = 0x2901u

const val BTH_LE_GATT_CHARACTERISTIC_DESCRIPTOR_CLIENT_CONFIGURATION: UInt = 0x2902u

const val BTH_LE_GATT_CHARACTERISTIC_DESCRIPTOR_SERVER_CONFIGURATION: UInt = 0x2903u

const val BTH_LE_GATT_CHARACTERISTIC_DESCRIPTOR_FORMAT: UInt = 0x2904u

const val BTH_LE_GATT_CHARACTERISTIC_DESCRIPTOR_AGGREGATE_FORMAT: UInt = 0x2905u

const val BTH_LE_GATT_CHARACTERISTIC_TYPE_DEVICE_NAME: UInt = 0x2a00u

const val BTH_LE_GATT_CHARACTERISTIC_TYPE_APPEARANCE: UInt = 0x2a01u

const val BTH_LE_GATT_CHARACTERISTIC_TYPE_PERIPHERAL_PRIVACY_FLAG: UInt = 0x2a02u

const val BTH_LE_GATT_CHARACTERISTIC_TYPE_RECONNECTION_ADDRESS: UInt = 0x2a03u

const val BTH_LE_GATT_CHARACTERISTIC_TYPE_PERIPHERAL_PREFERED_CONNECTION_PARAMETER: UInt = 0x2a04u

const val BTH_LE_GATT_CHARACTERISTIC_TYPE_SERVICE_CHANGED: UInt = 0x2a05u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_OFFSET: UInt = 0x6u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_MASK: UInt = 0x3ffu

const val BTH_LE_GAP_APPEARANCE_SUB_CATEGORY_MASK: UInt = 0x3fu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_UNCATEGORIZED: UInt = 0x0u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_PHONE: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_COMPUTER: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_WATCH: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_CLOCK: UInt = 0x4u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_DISPLAY: UInt = 0x5u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_REMOTE_CONTROL: UInt = 0x6u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_EYE_GLASSES: UInt = 0x7u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_TAG: UInt = 0x8u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_KEYRING: UInt = 0x9u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_MEDIA_PLAYER: UInt = 0xau

const val BTH_LE_GAP_APPEARANCE_CATEGORY_BARCODE_SCANNER: UInt = 0xbu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_THERMOMETER: UInt = 0xcu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_HEART_RATE: UInt = 0xdu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_BLOOD_PRESSURE: UInt = 0xeu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_HID: UInt = 0xfu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_GLUCOSE_METER: UInt = 0x10u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_RUNNING_WALKING_SENSOR: UInt = 0x11u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_CYCLING: UInt = 0x12u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_CONTROL_DEVICE: UInt = 0x13u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_NETWORK_DEVICE: UInt = 0x14u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_SENSOR: UInt = 0x15u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_LIGHT_FIXTURES: UInt = 0x16u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_FAN: UInt = 0x17u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_HVAC: UInt = 0x18u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_AIR_CONDITIONING: UInt = 0x19u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_HUMIDIFIER: UInt = 0x1au

const val BTH_LE_GAP_APPEARANCE_CATEGORY_HEATING: UInt = 0x1bu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_ACCESS_CONTROL: UInt = 0x1cu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_MOTORIZED_DEVICE: UInt = 0x1du

const val BTH_LE_GAP_APPEARANCE_CATEGORY_POWER_DEVICE: UInt = 0x1eu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_LIGHT_SOURCE: UInt = 0x1fu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_WINDOW_COVERING: UInt = 0x20u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_AUDIO_SINK: UInt = 0x21u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_AUDIO_SOURCE: UInt = 0x22u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_MOTORIZED_VEHICLE: UInt = 0x23u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_DOMESTIC_APPLIANCE: UInt = 0x24u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_WEARABLE_AUDIO_DEVICE: UInt = 0x25u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_AIRCRAFT: UInt = 0x26u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_AV_EQUIPMENT: UInt = 0x27u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_DISPLAY_EQUIPMENT: UInt = 0x28u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_HEARING_AID: UInt = 0x29u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_GAMING: UInt = 0x2au

const val BTH_LE_GAP_APPEARANCE_CATEGORY_SIGNAGE: UInt = 0x2bu

const val BTH_LE_GAP_APPEARANCE_CATEGORY_PLUSE_OXIMETER: UInt = 0x31u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_WEIGHT_SCALE: UInt = 0x32u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_PERSONAL_MOBILITY_DEVICE: UInt = 0x33u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_CONTINUOUS_GLUCOSE_MONITOR: UInt = 0x34u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_INSULIN_PUMP: UInt = 0x35u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_MEDICATION_DELIVERY: UInt = 0x36u

const val BTH_LE_GAP_APPEARANCE_CATEGORY_OUTDOOR_SPORTS_ACTIVITY: UInt = 0x51u

const val BTH_LE_GAP_APPEARANCE_SUBCATEGORY_GENERIC: UInt = 0x0u

const val BTH_LE_GAP_APPEARANCE_WATCH_SUBCATEGORY_SPORTS_WATCH: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_THERMOMETER_SUBCATEGORY_EAR: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_HEART_RATE_SUBCATEGORY_HEART_RATE_BELT: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_BLOOD_PRESSURE_SUBCATEGORY_ARM: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_BLOOD_PRESSURE_SUBCATEGORY_WRIST: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_KEYBOARD: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_MOUSE: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_JOYSTICK: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_GAMEPAD: UInt = 0x4u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_DIGITIZER_TABLET: UInt = 0x5u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_CARD_READER: UInt = 0x6u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_DIGITAL_PEN: UInt = 0x7u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_BARCODE_SCANNER: UInt = 0x8u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_TOUCHPAD: UInt = 0x9u

const val BTH_LE_GAP_APPEARANCE_HID_SUBCATEGORY_PRESENTATION_REMOTE: UInt = 0xau

const val BTH_LE_GAP_APPEARANCE_RUNNING_WALKING_SENSOR_SUBCATEGORY_IN_SHOE: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_RUNNING_WALKING_SENSOR_SUBCATEGORY_ON_SHOE: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_RUNNING_WALKING_SENSOR_SUBCATEGORY_ON_HIP: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_CYCLING_SUBCATEGORY_CYCLING_COMPUTER: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_CYCLING_SUBCATEGORY_SPEED_SENSOR: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_CYCLING_SUBCATEGORY_CADENCE_SENSOR: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_CYCLING_SUBCATEGORY_POWER_SENSOR: UInt = 0x4u

const val BTH_LE_GAP_APPEARANCE_CYCLING_SUBCATEGORY_SPEED_AND_CADENCE_SENSOR: UInt = 0x5u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SINK_SUBCATEGORY_STANDALONE_SPEAKER: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SINK_SUBCATEGORY_SOUNDBAR: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SINK_SUBCATEGORY_BOOKSHELF_SPEAKER: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SINK_SUBCATEGORY_STANDMOUNTED_SPEAKER: UInt = 0x4u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SINK_SUBCATEGORY_SPEAKERPHONE: UInt = 0x5u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_MICROPHONE: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_ALARM: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_BELL: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_HORN: UInt = 0x4u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_BROADCASTING_DEVICE: UInt = 0x5u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_SERVICE_DESK: UInt = 0x6u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_KIOSK: UInt = 0x7u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_BROADCASTING_ROOM: UInt = 0x8u

const val BTH_LE_GAP_APPEARANCE_AUDIO_SOURCE_SUBCATEGORY_AUDITORIUM: UInt = 0x9u

const val BTH_LE_GAP_APPEARANCE_WEARABLE_AUDIO_DEVICE_SUBCATEGORY_EARBUD: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_WEARABLE_AUDIO_DEVICE_SUBCATEGORY_HEADSET: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_WEARABLE_AUDIO_DEVICE_SUBCATEGORY_HEADPHONES: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_WEARABLE_AUDIO_DEVICE_SUBCATEGORY_NECKBAND: UInt = 0x4u

const val BTH_LE_GAP_APPEARANCE_HEARING_AID_SUBCATEGORY_IN_EAR_HEARING_AID: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_HEARING_AID_SUBCATEGORY_BEHIND_EAR_HEARING_AID: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_HEARING_AID_SUBCATEGORY_COCHLEAR_IMPLANT: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_PULSE_OXIMETER_SUBCATEGORY_FINGERTIP: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_PULSE_OXIMETER_SUBCATEGORY_WRIST_WORN: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_OUTDOOR_SPORTS_ACTIVITY_SUBCATEGORY_LOCATION_DISPLAY_DEVICE: UInt = 0x1u

const val BTH_LE_GAP_APPEARANCE_OUTDOOR_SPORTS_ACTIVITY_SUBCATEGORY_LOCATION_NAVIGATION_DISPLAY_DEVICE: UInt = 0x2u

const val BTH_LE_GAP_APPEARANCE_OUTDOOR_SPORTS_ACTIVITY_SUBCATEGORY_LOCATION_POD: UInt = 0x3u

const val BTH_LE_GAP_APPEARANCE_OUTDOOR_SPORTS_ACTIVITY_SUBCATEGORY_LOCATION_NAVIGATION_POD: UInt = 0x4u

const val BTH_LE_GATT_DEFAULT_MAX_INCLUDED_SERVICES_DEPTH: UInt = 0x3u

const val BTH_LE_ATT_TRANSACTION_TIMEOUT: UInt = 0x1eu

const val BTH_LE_ATT_MAX_VALUE_SIZE: UInt = 0x200u

const val BTH_LE_ATT_CID: UInt = 0x4u

const val BTHLEENUM_ATT_MTU_MIN: UInt = 0x17u

const val BTHLEENUM_ATT_MTU_MAX: UInt = 0xffffu

const val BTHLEENUM_ATT_MTU_DEFAULT: UInt = 0x17u

const val BTHLEENUM_ATT_MTU_INITIAL_NEGOTIATION: UInt = 0x20du

const val BTH_LE_ERROR_INVALID_HANDLE: UInt = 0x1u

const val BTH_LE_ERROR_READ_NOT_PERMITTED: UInt = 0x2u

const val BTH_LE_ERROR_WRITE_NOT_PERMITTED: UInt = 0x3u

const val BTH_LE_ERROR_INVALID_PDU: UInt = 0x4u

const val BTH_LE_ERROR_INSUFFICIENT_AUTHENTICATION: UInt = 0x5u

const val BTH_LE_ERROR_REQUEST_NOT_SUPPORTED: UInt = 0x6u

const val BTH_LE_ERROR_INVALID_OFFSET: UInt = 0x7u

const val BTH_LE_ERROR_INSUFFICIENT_AUTHORIZATION: UInt = 0x8u

const val BTH_LE_ERROR_PREPARE_QUEUE_FULL: UInt = 0x9u

const val BTH_LE_ERROR_ATTRIBUTE_NOT_FOUND: UInt = 0xau

const val BTH_LE_ERROR_ATTRIBUTE_NOT_LONG: UInt = 0xbu

const val BTH_LE_ERROR_INSUFFICIENT_ENCRYPTION_KEY_SIZE: UInt = 0xcu

const val BTH_LE_ERROR_INVALID_ATTRIBUTE_VALUE_LENGTH: UInt = 0xdu

const val BTH_LE_ERROR_UNLIKELY: UInt = 0xeu

const val BTH_LE_ERROR_INSUFFICIENT_ENCRYPTION: UInt = 0xfu

const val BTH_LE_ERROR_UNSUPPORTED_GROUP_TYPE: UInt = 0x10u

const val BTH_LE_ERROR_INSUFFICIENT_RESOURCES: UInt = 0x11u

const val BTH_LE_ERROR_UNKNOWN: UInt = 0x1000u

const val BLUETOOTH_GATT_FLAG_NONE: UInt = 0x0u

const val BLUETOOTH_GATT_FLAG_CONNECTION_ENCRYPTED: UInt = 0x1u

const val BLUETOOTH_GATT_FLAG_CONNECTION_AUTHENTICATED: UInt = 0x2u

const val BLUETOOTH_GATT_FLAG_FORCE_READ_FROM_DEVICE: UInt = 0x4u

const val BLUETOOTH_GATT_FLAG_FORCE_READ_FROM_CACHE: UInt = 0x8u

const val BLUETOOTH_GATT_FLAG_SIGNED_WRITE: UInt = 0x10u

const val BLUETOOTH_GATT_FLAG_WRITE_WITHOUT_RESPONSE: UInt = 0x20u

const val BLUETOOTH_GATT_FLAG_RETURN_ALL: UInt = 0x40u

const val BT_PORT_MIN: UInt = 0x1u

const val BT_PORT_MAX: UInt = 0xffffu

const val BT_PORT_DYN_FIRST: UInt = 0x1001u

const val AF_BTH: UShort = 32u

const val PF_BTH: UShort = 32u

const val NS_BTH: UInt = 0x10u

val SVCID_BTH_PROVIDER: CValue<GUID> get() = guidOf(0x6aa63e0u, 0x7d60u, 0x41ffu, 0xafb23ee6d2d9392duL)

const val BTH_ADDR_STRING_SIZE: UInt = 0xcu

const val BTHPROTO_RFCOMM: UInt = 0x3u

const val BTHPROTO_L2CAP: UInt = 0x100u

const val SOL_RFCOMM: UInt = 0x3u

const val SOL_L2CAP: UInt = 0x100u

const val SOL_SDP: UInt = 0x101u

const val SO_BTH_AUTHENTICATE: UInt = 0x80000001u

const val SO_BTH_ENCRYPT: UInt = 0x2u

const val SO_BTH_MTU: UInt = 0x80000007u

const val SO_BTH_MTU_MAX: UInt = 0x80000008u

const val SO_BTH_MTU_MIN: UInt = 0x8000000au

const val RFCOMM_MAX_MTU: UInt = 0x3f3u

const val RFCOMM_MIN_MTU: UInt = 0x17u

const val BTH_SDP_VERSION: UInt = 0x1u

const val SDP_DEFAULT_INQUIRY_SECONDS: UInt = 0x6u

const val SDP_MAX_INQUIRY_SECONDS: UInt = 0x3cu

const val SDP_DEFAULT_INQUIRY_MAX_RESPONSES: UInt = 0xffu

const val SDP_SERVICE_SEARCH_REQUEST: UInt = 0x1u

const val SDP_SERVICE_ATTRIBUTE_REQUEST: UInt = 0x2u

const val SDP_SERVICE_SEARCH_ATTRIBUTE_REQUEST: UInt = 0x3u

const val BTHNS_RESULT_DEVICE_CONNECTED: UInt = 0x10000u

const val BTHNS_RESULT_DEVICE_REMEMBERED: UInt = 0x20000u

const val BTHNS_RESULT_DEVICE_AUTHENTICATED: UInt = 0x40000u

const val RLS_ERROR: UInt = 0x1u

const val RLS_OVERRUN: UInt = 0x2u

const val RLS_PARITY: UInt = 0x4u

const val RLS_FRAMING: UInt = 0x8u

const val RPN_BAUD_2400: UInt = 0x0u

const val RPN_BAUD_4800: UInt = 0x1u

const val RPN_BAUD_7200: UInt = 0x2u

const val RPN_BAUD_9600: UInt = 0x3u

const val RPN_BAUD_19200: UInt = 0x4u

const val RPN_BAUD_38400: UInt = 0x5u

const val RPN_BAUD_57600: UInt = 0x6u

const val RPN_BAUD_115200: UInt = 0x7u

const val RPN_BAUD_230400: UInt = 0x8u

const val RPN_DATA_5: UInt = 0x0u

const val RPN_DATA_6: UInt = 0x1u

const val RPN_DATA_7: UInt = 0x2u

const val RPN_DATA_8: UInt = 0x3u

const val RPN_STOP_1: UInt = 0x0u

const val RPN_STOP_1_5: UInt = 0x4u

const val RPN_PARITY_NONE: UInt = 0x0u

const val RPN_PARITY_ODD: UInt = 0x8u

const val RPN_PARITY_EVEN: UInt = 0x18u

const val RPN_PARITY_MARK: UInt = 0x28u

const val RPN_PARITY_SPACE: UInt = 0x38u

const val RPN_FLOW_X_IN: UInt = 0x1u

const val RPN_FLOW_X_OUT: UInt = 0x2u

const val RPN_FLOW_RTR_IN: UInt = 0x4u

const val RPN_FLOW_RTR_OUT: UInt = 0x8u

const val RPN_FLOW_RTC_IN: UInt = 0x10u

const val RPN_FLOW_RTC_OUT: UInt = 0x20u

const val RPN_PARAM_BAUD: UInt = 0x1u

const val RPN_PARAM_DATA: UInt = 0x2u

const val RPN_PARAM_STOP: UInt = 0x4u

const val RPN_PARAM_PARITY: UInt = 0x8u

const val RPN_PARAM_P_TYPE: UInt = 0x10u

const val RPN_PARAM_XON: UInt = 0x20u

const val RPN_PARAM_XOFF: UInt = 0x40u

const val RPN_PARAM_X_IN: UInt = 0x1u

const val RPN_PARAM_X_OUT: UInt = 0x2u

const val RPN_PARAM_RTR_IN: UInt = 0x4u

const val RPN_PARAM_RTR_OUT: UInt = 0x8u

const val RPN_PARAM_RTC_IN: UInt = 0x10u

const val RPN_PARAM_RTC_OUT: UInt = 0x20u

const val RFCOMM_CMD_NONE: UInt = 0x0u

const val RFCOMM_CMD_MSC: UInt = 0x1u

const val RFCOMM_CMD_RLS: UInt = 0x2u

const val RFCOMM_CMD_RPN: UInt = 0x3u

const val RFCOMM_CMD_RPN_REQUEST: UInt = 0x4u

const val RFCOMM_CMD_RPN_RESPONSE: UInt = 0x5u

fun BluetoothFindFirstRadio(pbtfrp: CPointer<*>?, phRadio: CPointer<*>?): COpaquePointer? = proc(procs, 0, "BluetoothApis.dll", "BluetoothFindFirstRadio").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pbtfrp), address(phRadio)).toCPointer<COpaque>()

fun BluetoothFindFirstRadio(pbtfrp: CValuesRef<*>?, phRadio: CValuesRef<*>?): COpaquePointer? = memScoped { BluetoothFindFirstRadio(pbtfrp?.getPointer(this), phRadio?.getPointer(this)) }

fun BluetoothFindNextRadio(hFind: CPointer<*>?, phRadio: CPointer<*>?): Int = proc(procs, 1, "BluetoothApis.dll", "BluetoothFindNextRadio").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFind), address(phRadio))

fun BluetoothFindNextRadio(hFind: CValuesRef<*>?, phRadio: CValuesRef<*>?): Int = memScoped { BluetoothFindNextRadio(hFind?.getPointer(this), phRadio?.getPointer(this)) }

fun BluetoothFindRadioClose(hFind: CPointer<*>?): Int = proc(procs, 2, "BluetoothApis.dll", "BluetoothFindRadioClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFind))

fun BluetoothFindRadioClose(hFind: CValuesRef<*>?): Int = memScoped { BluetoothFindRadioClose(hFind?.getPointer(this)) }

fun BluetoothGetRadioInfo(hRadio: CPointer<*>?, pRadioInfo: CPointer<*>?): UInt = proc(procs, 3, "BluetoothApis.dll", "BluetoothGetRadioInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRadio), address(pRadioInfo)).toUInt()

fun BluetoothGetRadioInfo(hRadio: CValuesRef<*>?, pRadioInfo: CValuesRef<*>?): UInt = memScoped { BluetoothGetRadioInfo(hRadio?.getPointer(this), pRadioInfo?.getPointer(this)) }

fun BluetoothFindFirstDevice(pbtsp: CPointer<*>?, pbtdi: CPointer<*>?): COpaquePointer? = proc(procs, 4, "BluetoothApis.dll", "BluetoothFindFirstDevice").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pbtsp), address(pbtdi)).toCPointer<COpaque>()

fun BluetoothFindFirstDevice(pbtsp: CValuesRef<*>?, pbtdi: CValuesRef<*>?): COpaquePointer? = memScoped { BluetoothFindFirstDevice(pbtsp?.getPointer(this), pbtdi?.getPointer(this)) }

fun BluetoothFindNextDevice(hFind: CPointer<*>?, pbtdi: CPointer<*>?): Int = proc(procs, 5, "BluetoothApis.dll", "BluetoothFindNextDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFind), address(pbtdi))

fun BluetoothFindNextDevice(hFind: CValuesRef<*>?, pbtdi: CValuesRef<*>?): Int = memScoped { BluetoothFindNextDevice(hFind?.getPointer(this), pbtdi?.getPointer(this)) }

fun BluetoothFindDeviceClose(hFind: CPointer<*>?): Int = proc(procs, 6, "BluetoothApis.dll", "BluetoothFindDeviceClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFind))

fun BluetoothFindDeviceClose(hFind: CValuesRef<*>?): Int = memScoped { BluetoothFindDeviceClose(hFind?.getPointer(this)) }

fun BluetoothGetDeviceInfo(hRadio: CPointer<*>?, pbtdi: CPointer<*>?): UInt = proc(procs, 7, "BluetoothApis.dll", "BluetoothGetDeviceInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRadio), address(pbtdi)).toUInt()

fun BluetoothGetDeviceInfo(hRadio: CValuesRef<*>?, pbtdi: CValuesRef<*>?): UInt = memScoped { BluetoothGetDeviceInfo(hRadio?.getPointer(this), pbtdi?.getPointer(this)) }

fun BluetoothUpdateDeviceRecord(pbtdi: CPointer<*>?): UInt = proc(procs, 8, "BluetoothApis.dll", "BluetoothUpdateDeviceRecord").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbtdi)).toUInt()

fun BluetoothUpdateDeviceRecord(pbtdi: CValuesRef<*>?): UInt = memScoped { BluetoothUpdateDeviceRecord(pbtdi?.getPointer(this)) }

fun BluetoothRemoveDevice(pAddress: CPointer<*>?): UInt = proc(procs, 9, "BluetoothApis.dll", "BluetoothRemoveDevice").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAddress)).toUInt()

fun BluetoothRemoveDevice(pAddress: CValuesRef<*>?): UInt = memScoped { BluetoothRemoveDevice(pAddress?.getPointer(this)) }

fun BluetoothSelectDevices(pbtsdp: CPointer<*>?): Int = proc(procs, 10, "bthprops.cpl", "BluetoothSelectDevices").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbtsdp))

fun BluetoothSelectDevices(pbtsdp: CValuesRef<*>?): Int = memScoped { BluetoothSelectDevices(pbtsdp?.getPointer(this)) }

fun BluetoothSelectDevicesFree(pbtsdp: CPointer<*>?): Int = proc(procs, 11, "bthprops.cpl", "BluetoothSelectDevicesFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbtsdp))

fun BluetoothSelectDevicesFree(pbtsdp: CValuesRef<*>?): Int = memScoped { BluetoothSelectDevicesFree(pbtsdp?.getPointer(this)) }

fun BluetoothDisplayDeviceProperties(hwndParent: CPointer<*>?, pbtdi: CPointer<*>?): Int = proc(procs, 12, "bthprops.cpl", "BluetoothDisplayDeviceProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwndParent), address(pbtdi))

fun BluetoothDisplayDeviceProperties(hwndParent: CValuesRef<*>?, pbtdi: CValuesRef<*>?): Int = memScoped { BluetoothDisplayDeviceProperties(hwndParent?.getPointer(this), pbtdi?.getPointer(this)) }

fun BluetoothAuthenticateDevice(hwndParent: CPointer<*>?, hRadio: CPointer<*>?, pbtbi: CPointer<*>?, pszPasskey: CPointer<*>?, ulPasskeyLength: UInt): UInt = proc(procs, 13, "bthprops.cpl", "BluetoothAuthenticateDevice").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hwndParent), address(hRadio), address(pbtbi), address(pszPasskey), ulPasskeyLength.toInt()).toUInt()

fun BluetoothAuthenticateDevice(hwndParent: CValuesRef<*>?, hRadio: CValuesRef<*>?, pbtbi: CValuesRef<*>?, pszPasskey: CValuesRef<*>?, ulPasskeyLength: UInt): UInt = memScoped { BluetoothAuthenticateDevice(hwndParent?.getPointer(this), hRadio?.getPointer(this), pbtbi?.getPointer(this), pszPasskey?.getPointer(this), ulPasskeyLength) }

fun BluetoothAuthenticateDeviceEx(hwndParentIn: CPointer<*>?, hRadioIn: CPointer<*>?, pbtdiInout: CPointer<*>?, pbtOobData: CPointer<*>?, authenticationRequirement: Int): UInt = proc(procs, 14, "bthprops.cpl", "BluetoothAuthenticateDeviceEx").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hwndParentIn), address(hRadioIn), address(pbtdiInout), address(pbtOobData), authenticationRequirement).toUInt()

fun BluetoothAuthenticateDeviceEx(hwndParentIn: CValuesRef<*>?, hRadioIn: CValuesRef<*>?, pbtdiInout: CValuesRef<*>?, pbtOobData: CValuesRef<*>?, authenticationRequirement: Int): UInt = memScoped { BluetoothAuthenticateDeviceEx(hwndParentIn?.getPointer(this), hRadioIn?.getPointer(this), pbtdiInout?.getPointer(this), pbtOobData?.getPointer(this), authenticationRequirement) }

fun BluetoothAuthenticateMultipleDevices(hwndParent: CPointer<*>?, hRadio: CPointer<*>?, cDevices: UInt, rgbtdi: CPointer<*>?): UInt = proc(procs, 15, "bthprops.cpl", "BluetoothAuthenticateMultipleDevices").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwndParent), address(hRadio), cDevices.toInt(), address(rgbtdi)).toUInt()

fun BluetoothAuthenticateMultipleDevices(hwndParent: CValuesRef<*>?, hRadio: CValuesRef<*>?, cDevices: UInt, rgbtdi: CValuesRef<*>?): UInt = memScoped { BluetoothAuthenticateMultipleDevices(hwndParent?.getPointer(this), hRadio?.getPointer(this), cDevices, rgbtdi?.getPointer(this)) }

fun BluetoothSetServiceState(hRadio: CPointer<*>?, pbtdi: CPointer<*>?, pGuidService: CPointer<*>?, dwServiceFlags: UInt): UInt = proc(procs, 16, "BluetoothApis.dll", "BluetoothSetServiceState").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hRadio), address(pbtdi), address(pGuidService), dwServiceFlags.toInt()).toUInt()

fun BluetoothSetServiceState(hRadio: CValuesRef<*>?, pbtdi: CValuesRef<*>?, pGuidService: CValuesRef<*>?, dwServiceFlags: UInt): UInt = memScoped { BluetoothSetServiceState(hRadio?.getPointer(this), pbtdi?.getPointer(this), pGuidService?.getPointer(this), dwServiceFlags) }

fun BluetoothEnumerateInstalledServices(hRadio: CPointer<*>?, pbtdi: CPointer<*>?, pcServiceInout: CPointer<*>?, pGuidServices: CPointer<*>?): UInt = proc(procs, 17, "BluetoothApis.dll", "BluetoothEnumerateInstalledServices").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hRadio), address(pbtdi), address(pcServiceInout), address(pGuidServices)).toUInt()

fun BluetoothEnumerateInstalledServices(hRadio: CValuesRef<*>?, pbtdi: CValuesRef<*>?, pcServiceInout: CValuesRef<*>?, pGuidServices: CValuesRef<*>?): UInt = memScoped { BluetoothEnumerateInstalledServices(hRadio?.getPointer(this), pbtdi?.getPointer(this), pcServiceInout?.getPointer(this), pGuidServices?.getPointer(this)) }

fun BluetoothEnableDiscovery(hRadio: CPointer<*>?, fEnabled: Int): Int = proc(procs, 18, "BluetoothApis.dll", "BluetoothEnableDiscovery").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hRadio), fEnabled)

fun BluetoothEnableDiscovery(hRadio: CValuesRef<*>?, fEnabled: Int): Int = memScoped { BluetoothEnableDiscovery(hRadio?.getPointer(this), fEnabled) }

fun BluetoothIsDiscoverable(hRadio: CPointer<*>?): Int = proc(procs, 19, "BluetoothApis.dll", "BluetoothIsDiscoverable").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRadio))

fun BluetoothIsDiscoverable(hRadio: CValuesRef<*>?): Int = memScoped { BluetoothIsDiscoverable(hRadio?.getPointer(this)) }

fun BluetoothEnableIncomingConnections(hRadio: CPointer<*>?, fEnabled: Int): Int = proc(procs, 20, "BluetoothApis.dll", "BluetoothEnableIncomingConnections").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hRadio), fEnabled)

fun BluetoothEnableIncomingConnections(hRadio: CValuesRef<*>?, fEnabled: Int): Int = memScoped { BluetoothEnableIncomingConnections(hRadio?.getPointer(this), fEnabled) }

fun BluetoothIsConnectable(hRadio: CPointer<*>?): Int = proc(procs, 21, "BluetoothApis.dll", "BluetoothIsConnectable").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRadio))

fun BluetoothIsConnectable(hRadio: CValuesRef<*>?): Int = memScoped { BluetoothIsConnectable(hRadio?.getPointer(this)) }

fun BluetoothRegisterForAuthentication(pbtdi: CPointer<*>?, phRegHandle: CPointer<*>?, pfnCallback: CPointer<*>?, pvParam: CPointer<*>?): UInt = proc(procs, 22, "BluetoothApis.dll", "BluetoothRegisterForAuthentication").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pbtdi), address(phRegHandle), address(pfnCallback), address(pvParam)).toUInt()

fun BluetoothRegisterForAuthentication(pbtdi: CValuesRef<*>?, phRegHandle: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, pvParam: CValuesRef<*>?): UInt = memScoped { BluetoothRegisterForAuthentication(pbtdi?.getPointer(this), phRegHandle?.getPointer(this), pfnCallback?.getPointer(this), pvParam?.getPointer(this)) }

fun BluetoothRegisterForAuthenticationEx(pbtdiIn: CPointer<*>?, phRegHandleOut: CPointer<*>?, pfnCallbackIn: CPointer<*>?, pvParam: CPointer<*>?): UInt = proc(procs, 23, "BluetoothApis.dll", "BluetoothRegisterForAuthenticationEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pbtdiIn), address(phRegHandleOut), address(pfnCallbackIn), address(pvParam)).toUInt()

fun BluetoothRegisterForAuthenticationEx(pbtdiIn: CValuesRef<*>?, phRegHandleOut: CValuesRef<*>?, pfnCallbackIn: CValuesRef<*>?, pvParam: CValuesRef<*>?): UInt = memScoped { BluetoothRegisterForAuthenticationEx(pbtdiIn?.getPointer(this), phRegHandleOut?.getPointer(this), pfnCallbackIn?.getPointer(this), pvParam?.getPointer(this)) }

fun BluetoothUnregisterAuthentication(hRegHandle: Long): Int = proc(procs, 24, "BluetoothApis.dll", "BluetoothUnregisterAuthentication").toCPointer<CFunction<(Long) -> Int>>()!!(hRegHandle)

fun BluetoothSendAuthenticationResponse(hRadio: CPointer<*>?, pbtdi: CPointer<*>?, pszPasskey: CPointer<*>?): UInt = proc(procs, 25, "BluetoothApis.dll", "BluetoothSendAuthenticationResponse").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hRadio), address(pbtdi), address(pszPasskey)).toUInt()

fun BluetoothSendAuthenticationResponse(hRadio: CValuesRef<*>?, pbtdi: CValuesRef<*>?, pszPasskey: CValuesRef<*>?): UInt = memScoped { BluetoothSendAuthenticationResponse(hRadio?.getPointer(this), pbtdi?.getPointer(this), pszPasskey?.getPointer(this)) }

fun BluetoothSendAuthenticationResponseEx(hRadioIn: CPointer<*>?, pauthResponse: CPointer<*>?): UInt = proc(procs, 26, "BluetoothApis.dll", "BluetoothSendAuthenticationResponseEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRadioIn), address(pauthResponse)).toUInt()

fun BluetoothSendAuthenticationResponseEx(hRadioIn: CValuesRef<*>?, pauthResponse: CValuesRef<*>?): UInt = memScoped { BluetoothSendAuthenticationResponseEx(hRadioIn?.getPointer(this), pauthResponse?.getPointer(this)) }

fun BluetoothSdpGetElementData(pSdpStream: CPointer<*>?, cbSdpStreamLength: UInt, pData: CPointer<*>?): UInt = proc(procs, 27, "BluetoothApis.dll", "BluetoothSdpGetElementData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pSdpStream), cbSdpStreamLength.toInt(), address(pData)).toUInt()

fun BluetoothSdpGetElementData(pSdpStream: CValuesRef<*>?, cbSdpStreamLength: UInt, pData: CValuesRef<*>?): UInt = memScoped { BluetoothSdpGetElementData(pSdpStream?.getPointer(this), cbSdpStreamLength, pData?.getPointer(this)) }

fun BluetoothSdpGetContainerElementData(pContainerStream: CPointer<*>?, cbContainerLength: UInt, pElement: CPointer<*>?, pData: CPointer<*>?): UInt = proc(procs, 28, "BluetoothApis.dll", "BluetoothSdpGetContainerElementData").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pContainerStream), cbContainerLength.toInt(), address(pElement), address(pData)).toUInt()

fun BluetoothSdpGetContainerElementData(pContainerStream: CValuesRef<*>?, cbContainerLength: UInt, pElement: CValuesRef<*>?, pData: CValuesRef<*>?): UInt = memScoped { BluetoothSdpGetContainerElementData(pContainerStream?.getPointer(this), cbContainerLength, pElement?.getPointer(this), pData?.getPointer(this)) }

fun BluetoothSdpGetAttributeValue(pRecordStream: CPointer<*>?, cbRecordLength: UInt, usAttributeId: UShort, pAttributeData: CPointer<*>?): UInt = proc(procs, 29, "BluetoothApis.dll", "BluetoothSdpGetAttributeValue").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pRecordStream), cbRecordLength.toInt(), usAttributeId.toInt(), address(pAttributeData)).toUInt()

fun BluetoothSdpGetAttributeValue(pRecordStream: CValuesRef<*>?, cbRecordLength: UInt, usAttributeId: UShort, pAttributeData: CValuesRef<*>?): UInt = memScoped { BluetoothSdpGetAttributeValue(pRecordStream?.getPointer(this), cbRecordLength, usAttributeId, pAttributeData?.getPointer(this)) }

fun BluetoothSdpGetString(pRecordStream: CPointer<*>?, cbRecordLength: UInt, pStringData: CPointer<*>?, usStringOffset: UShort, pszString: CPointer<*>?, pcchStringLength: CPointer<*>?): UInt = proc(procs, 30, "BluetoothApis.dll", "BluetoothSdpGetString").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pRecordStream), cbRecordLength.toInt(), address(pStringData), usStringOffset.toInt(), address(pszString), address(pcchStringLength)).toUInt()

fun BluetoothSdpGetString(pRecordStream: CValuesRef<*>?, cbRecordLength: UInt, pStringData: CValuesRef<*>?, usStringOffset: UShort, pszString: CValuesRef<*>?, pcchStringLength: CValuesRef<*>?): UInt = memScoped { BluetoothSdpGetString(pRecordStream?.getPointer(this), cbRecordLength, pStringData?.getPointer(this), usStringOffset, pszString?.getPointer(this), pcchStringLength?.getPointer(this)) }

fun BluetoothSdpEnumAttributes(pSDPStream: CPointer<*>?, cbStreamSize: UInt, pfnCallback: CPointer<*>?, pvParam: CPointer<*>?): Int = proc(procs, 31, "BluetoothApis.dll", "BluetoothSdpEnumAttributes").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pSDPStream), cbStreamSize.toInt(), address(pfnCallback), address(pvParam))

fun BluetoothSdpEnumAttributes(pSDPStream: CValuesRef<*>?, cbStreamSize: UInt, pfnCallback: CValuesRef<*>?, pvParam: CValuesRef<*>?): Int = memScoped { BluetoothSdpEnumAttributes(pSDPStream?.getPointer(this), cbStreamSize, pfnCallback?.getPointer(this), pvParam?.getPointer(this)) }

fun BluetoothSetLocalServiceInfo(hRadioIn: CPointer<*>?, pClassGuid: CPointer<*>?, ulInstance: UInt, pServiceInfoIn: CPointer<*>?): UInt = proc(procs, 32, "BluetoothApis.dll", "BluetoothSetLocalServiceInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hRadioIn), address(pClassGuid), ulInstance.toInt(), address(pServiceInfoIn)).toUInt()

fun BluetoothSetLocalServiceInfo(hRadioIn: CValuesRef<*>?, pClassGuid: CValuesRef<*>?, ulInstance: UInt, pServiceInfoIn: CValuesRef<*>?): UInt = memScoped { BluetoothSetLocalServiceInfo(hRadioIn?.getPointer(this), pClassGuid?.getPointer(this), ulInstance, pServiceInfoIn?.getPointer(this)) }

fun BluetoothIsVersionAvailable(MajorVersion: UByte, MinorVersion: UByte): Int = proc(procs, 33, "BluetoothApis.dll", "BluetoothIsVersionAvailable").toCPointer<CFunction<(Int, Int) -> Int>>()!!(MajorVersion.toInt(), MinorVersion.toInt())

fun BluetoothGATTGetServices(hDevice: CPointer<*>?, ServicesBufferCount: UShort, ServicesBuffer: CPointer<*>?, ServicesBufferActual: CPointer<*>?, Flags: UInt): Int = proc(procs, 34, "BluetoothApis.dll", "BluetoothGATTGetServices").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(hDevice), ServicesBufferCount.toInt(), address(ServicesBuffer), address(ServicesBufferActual), Flags.toInt())

fun BluetoothGATTGetServices(hDevice: CValuesRef<*>?, ServicesBufferCount: UShort, ServicesBuffer: CValuesRef<*>?, ServicesBufferActual: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTGetServices(hDevice?.getPointer(this), ServicesBufferCount, ServicesBuffer?.getPointer(this), ServicesBufferActual?.getPointer(this), Flags) }

fun BluetoothGATTGetIncludedServices(hDevice: CPointer<*>?, ParentService: CPointer<*>?, IncludedServicesBufferCount: UShort, IncludedServicesBuffer: CPointer<*>?, IncludedServicesBufferActual: CPointer<*>?, Flags: UInt): Int = proc(procs, 35, "BluetoothApis.dll", "BluetoothGATTGetIncludedServices").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hDevice), address(ParentService), IncludedServicesBufferCount.toInt(), address(IncludedServicesBuffer), address(IncludedServicesBufferActual), Flags.toInt())

fun BluetoothGATTGetIncludedServices(hDevice: CValuesRef<*>?, ParentService: CValuesRef<*>?, IncludedServicesBufferCount: UShort, IncludedServicesBuffer: CValuesRef<*>?, IncludedServicesBufferActual: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTGetIncludedServices(hDevice?.getPointer(this), ParentService?.getPointer(this), IncludedServicesBufferCount, IncludedServicesBuffer?.getPointer(this), IncludedServicesBufferActual?.getPointer(this), Flags) }

fun BluetoothGATTGetCharacteristics(hDevice: CPointer<*>?, Service: CPointer<*>?, CharacteristicsBufferCount: UShort, CharacteristicsBuffer: CPointer<*>?, CharacteristicsBufferActual: CPointer<*>?, Flags: UInt): Int = proc(procs, 36, "BluetoothApis.dll", "BluetoothGATTGetCharacteristics").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hDevice), address(Service), CharacteristicsBufferCount.toInt(), address(CharacteristicsBuffer), address(CharacteristicsBufferActual), Flags.toInt())

fun BluetoothGATTGetCharacteristics(hDevice: CValuesRef<*>?, Service: CValuesRef<*>?, CharacteristicsBufferCount: UShort, CharacteristicsBuffer: CValuesRef<*>?, CharacteristicsBufferActual: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTGetCharacteristics(hDevice?.getPointer(this), Service?.getPointer(this), CharacteristicsBufferCount, CharacteristicsBuffer?.getPointer(this), CharacteristicsBufferActual?.getPointer(this), Flags) }

fun BluetoothGATTGetDescriptors(hDevice: CPointer<*>?, Characteristic: CPointer<*>?, DescriptorsBufferCount: UShort, DescriptorsBuffer: CPointer<*>?, DescriptorsBufferActual: CPointer<*>?, Flags: UInt): Int = proc(procs, 37, "BluetoothApis.dll", "BluetoothGATTGetDescriptors").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hDevice), address(Characteristic), DescriptorsBufferCount.toInt(), address(DescriptorsBuffer), address(DescriptorsBufferActual), Flags.toInt())

fun BluetoothGATTGetDescriptors(hDevice: CValuesRef<*>?, Characteristic: CValuesRef<*>?, DescriptorsBufferCount: UShort, DescriptorsBuffer: CValuesRef<*>?, DescriptorsBufferActual: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTGetDescriptors(hDevice?.getPointer(this), Characteristic?.getPointer(this), DescriptorsBufferCount, DescriptorsBuffer?.getPointer(this), DescriptorsBufferActual?.getPointer(this), Flags) }

fun BluetoothGATTGetCharacteristicValue(hDevice: CPointer<*>?, Characteristic: CPointer<*>?, CharacteristicValueDataSize: UInt, CharacteristicValue: CPointer<*>?, CharacteristicValueSizeRequired: CPointer<*>?, Flags: UInt): Int = proc(procs, 38, "BluetoothApis.dll", "BluetoothGATTGetCharacteristicValue").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hDevice), address(Characteristic), CharacteristicValueDataSize.toInt(), address(CharacteristicValue), address(CharacteristicValueSizeRequired), Flags.toInt())

fun BluetoothGATTGetCharacteristicValue(hDevice: CValuesRef<*>?, Characteristic: CValuesRef<*>?, CharacteristicValueDataSize: UInt, CharacteristicValue: CValuesRef<*>?, CharacteristicValueSizeRequired: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTGetCharacteristicValue(hDevice?.getPointer(this), Characteristic?.getPointer(this), CharacteristicValueDataSize, CharacteristicValue?.getPointer(this), CharacteristicValueSizeRequired?.getPointer(this), Flags) }

fun BluetoothGATTGetDescriptorValue(hDevice: CPointer<*>?, Descriptor: CPointer<*>?, DescriptorValueDataSize: UInt, DescriptorValue: CPointer<*>?, DescriptorValueSizeRequired: CPointer<*>?, Flags: UInt): Int = proc(procs, 39, "BluetoothApis.dll", "BluetoothGATTGetDescriptorValue").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hDevice), address(Descriptor), DescriptorValueDataSize.toInt(), address(DescriptorValue), address(DescriptorValueSizeRequired), Flags.toInt())

fun BluetoothGATTGetDescriptorValue(hDevice: CValuesRef<*>?, Descriptor: CValuesRef<*>?, DescriptorValueDataSize: UInt, DescriptorValue: CValuesRef<*>?, DescriptorValueSizeRequired: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTGetDescriptorValue(hDevice?.getPointer(this), Descriptor?.getPointer(this), DescriptorValueDataSize, DescriptorValue?.getPointer(this), DescriptorValueSizeRequired?.getPointer(this), Flags) }

fun BluetoothGATTBeginReliableWrite(hDevice: CPointer<*>?, ReliableWriteContext: CPointer<*>?, Flags: UInt): Int = proc(procs, 40, "BluetoothApis.dll", "BluetoothGATTBeginReliableWrite").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hDevice), address(ReliableWriteContext), Flags.toInt())

fun BluetoothGATTBeginReliableWrite(hDevice: CValuesRef<*>?, ReliableWriteContext: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTBeginReliableWrite(hDevice?.getPointer(this), ReliableWriteContext?.getPointer(this), Flags) }

fun BluetoothGATTSetCharacteristicValue(hDevice: CPointer<*>?, Characteristic: CPointer<*>?, CharacteristicValue: CPointer<*>?, ReliableWriteContext: ULong, Flags: UInt): Int = proc(procs, 41, "BluetoothApis.dll", "BluetoothGATTSetCharacteristicValue").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDevice), address(Characteristic), address(CharacteristicValue), ReliableWriteContext.toLong(), Flags.toInt())

fun BluetoothGATTSetCharacteristicValue(hDevice: CValuesRef<*>?, Characteristic: CValuesRef<*>?, CharacteristicValue: CValuesRef<*>?, ReliableWriteContext: ULong, Flags: UInt): Int = memScoped { BluetoothGATTSetCharacteristicValue(hDevice?.getPointer(this), Characteristic?.getPointer(this), CharacteristicValue?.getPointer(this), ReliableWriteContext, Flags) }

fun BluetoothGATTEndReliableWrite(hDevice: CPointer<*>?, ReliableWriteContext: ULong, Flags: UInt): Int = proc(procs, 42, "BluetoothApis.dll", "BluetoothGATTEndReliableWrite").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hDevice), ReliableWriteContext.toLong(), Flags.toInt())

fun BluetoothGATTEndReliableWrite(hDevice: CValuesRef<*>?, ReliableWriteContext: ULong, Flags: UInt): Int = memScoped { BluetoothGATTEndReliableWrite(hDevice?.getPointer(this), ReliableWriteContext, Flags) }

fun BluetoothGATTAbortReliableWrite(hDevice: CPointer<*>?, ReliableWriteContext: ULong, Flags: UInt): Int = proc(procs, 43, "BluetoothApis.dll", "BluetoothGATTAbortReliableWrite").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hDevice), ReliableWriteContext.toLong(), Flags.toInt())

fun BluetoothGATTAbortReliableWrite(hDevice: CValuesRef<*>?, ReliableWriteContext: ULong, Flags: UInt): Int = memScoped { BluetoothGATTAbortReliableWrite(hDevice?.getPointer(this), ReliableWriteContext, Flags) }

fun BluetoothGATTSetDescriptorValue(hDevice: CPointer<*>?, Descriptor: CPointer<*>?, DescriptorValue: CPointer<*>?, Flags: UInt): Int = proc(procs, 44, "BluetoothApis.dll", "BluetoothGATTSetDescriptorValue").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDevice), address(Descriptor), address(DescriptorValue), Flags.toInt())

fun BluetoothGATTSetDescriptorValue(hDevice: CValuesRef<*>?, Descriptor: CValuesRef<*>?, DescriptorValue: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTSetDescriptorValue(hDevice?.getPointer(this), Descriptor?.getPointer(this), DescriptorValue?.getPointer(this), Flags) }

fun BluetoothGATTRegisterEvent(hService: CPointer<*>?, EventType: Int, EventParameterIn: CPointer<*>?, Callback: CPointer<*>?, CallbackContext: CPointer<*>?, pEventHandle: CPointer<*>?, Flags: UInt): Int = proc(procs, 45, "BluetoothApis.dll", "BluetoothGATTRegisterEvent").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(hService), EventType, address(EventParameterIn), address(Callback), address(CallbackContext), address(pEventHandle), Flags.toInt())

fun BluetoothGATTRegisterEvent(hService: CValuesRef<*>?, EventType: Int, EventParameterIn: CValuesRef<*>?, Callback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?, pEventHandle: CValuesRef<*>?, Flags: UInt): Int = memScoped { BluetoothGATTRegisterEvent(hService?.getPointer(this), EventType, EventParameterIn?.getPointer(this), Callback?.getPointer(this), CallbackContext?.getPointer(this), pEventHandle?.getPointer(this), Flags) }

fun BluetoothGATTUnregisterEvent(EventHandle: Long, Flags: UInt): Int = proc(procs, 46, "BluetoothApis.dll", "BluetoothGATTUnregisterEvent").toCPointer<CFunction<(Long, Int) -> Int>>()!!(EventHandle, Flags.toInt())

class BLUETOOTH_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ullLong: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val rgBytes: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class BLUETOOTH_AUTHENTICATE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 4)

        val pinInfo: BLUETOOTH_PIN_INFO get() = memberAt(0L)
        val oobInfo: BLUETOOTH_OOB_DATA_INFO get() = memberAt(0L)
        val numericCompInfo: BLUETOOTH_NUMERIC_COMPARISON_INFO get() = memberAt(0L)
        val passkeyInfo: BLUETOOTH_PASSKEY_INFO get() = memberAt(0L)
    }

    val bthAddressRemote: BLUETOOTH_ADDRESS get() = memberAt(0L)
    var authMethod: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    var negativeResponse: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
}

class BLUETOOTH_AUTHENTICATION_CALLBACK_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(576, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var Numeric_Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Passkey: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val deviceInfo: BLUETOOTH_DEVICE_INFO get() = memberAt(0L)
    var authenticationMethod: Int
        get() = memberAt<IntVar>(560L).value
        set(value) {
            memberAt<IntVar>(560L).value = value
        }
    var ioCapability: Int
        get() = memberAt<IntVar>(564L).value
        set(value) {
            memberAt<IntVar>(564L).value = value
        }
    var authenticationRequirements: Int
        get() = memberAt<IntVar>(568L).value
        set(value) {
            memberAt<IntVar>(568L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(572L)
}

typealias BLUETOOTH_AUTHENTICATION_METHOD = Int

const val BLUETOOTH_AUTHENTICATION_METHOD_LEGACY: Int = 1

const val BLUETOOTH_AUTHENTICATION_METHOD_OOB: Int = 2

const val BLUETOOTH_AUTHENTICATION_METHOD_NUMERIC_COMPARISON: Int = 3

const val BLUETOOTH_AUTHENTICATION_METHOD_PASSKEY_NOTIFICATION: Int = 4

const val BLUETOOTH_AUTHENTICATION_METHOD_PASSKEY: Int = 5

typealias BLUETOOTH_AUTHENTICATION_REQUIREMENTS = Int

const val BLUETOOTH_MITM_ProtectionNotRequired: Int = 0

const val BLUETOOTH_MITM_ProtectionRequired: Int = 1

const val BLUETOOTH_MITM_ProtectionNotRequiredBonding: Int = 2

const val BLUETOOTH_MITM_ProtectionRequiredBonding: Int = 3

const val BLUETOOTH_MITM_ProtectionNotRequiredGeneralBonding: Int = 4

const val BLUETOOTH_MITM_ProtectionRequiredGeneralBonding: Int = 5

const val BLUETOOTH_MITM_ProtectionNotDefined: Int = 255

class BLUETOOTH_COD_PAIRS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulCODMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pcszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BLUETOOTH_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Address: BLUETOOTH_ADDRESS get() = memberAt(8L)
    var ulClassofDevice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fConnected: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fRemembered: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fAuthenticated: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val stLastSeen: platform.windows.SYSTEMTIME get() = memberAt(32L)
    val stLastUsed: platform.windows.SYSTEMTIME get() = memberAt(48L)
    val szName: CPointer<UShortVar> get() = arrayMemberAt(64L)
}

class BLUETOOTH_DEVICE_SEARCH_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fReturnAuthenticated: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fReturnRemembered: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fReturnUnknown: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fReturnConnected: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fIssueInquiry: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cTimeoutMultiplier: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var hRadio: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class BLUETOOTH_FIND_RADIO_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class BLUETOOTH_GATT_VALUE_CHANGED_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ChangedAttributeHandle: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var CharacteristicValueDataSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CharacteristicValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class BLUETOOTH_GATT_VALUE_CHANGED_EVENT_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var NumCharacteristics: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Characteristics: CPointer<BTH_LE_GATT_CHARACTERISTIC> get() = arrayMemberAt(4L)
}

typealias BLUETOOTH_IO_CAPABILITY = Int

const val BLUETOOTH_IO_CAPABILITY_DISPLAYONLY: Int = 0

const val BLUETOOTH_IO_CAPABILITY_DISPLAYYESNO: Int = 1

const val BLUETOOTH_IO_CAPABILITY_KEYBOARDONLY: Int = 2

const val BLUETOOTH_IO_CAPABILITY_NOINPUTNOOUTPUT: Int = 3

const val BLUETOOTH_IO_CAPABILITY_UNDEFINED: Int = 255

class BLUETOOTH_LOCAL_SERVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1040, 8)

    var Enabled: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val btAddr: BLUETOOTH_ADDRESS get() = memberAt(8L)
    val szName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val szDeviceString: CPointer<UShortVar> get() = arrayMemberAt(528L)
}

class BLUETOOTH_NUMERIC_COMPARISON_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var NumericValue: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class BLUETOOTH_OOB_DATA_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val C: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val R: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class BLUETOOTH_PASSKEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var passkey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class BLUETOOTH_PIN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    val pin: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var pinLength: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class BLUETOOTH_RADIO_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val address: BLUETOOTH_ADDRESS get() = memberAt(8L)
    val szName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    var ulClassofDevice: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
    var lmpSubversion: UShort
        get() = memberAt<UShortVar>(516L).value
        set(value) {
            memberAt<UShortVar>(516L).value = value
        }
    var manufacturer: UShort
        get() = memberAt<UShortVar>(518L).value
        set(value) {
            memberAt<UShortVar>(518L).value = value
        }
}

class BLUETOOTH_SELECT_DEVICE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cNumOfClasses: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var prgClassOfDevices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fForceAuthentication: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var fShowAuthenticated: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var fShowRemembered: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var fShowUnknown: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var fAddNewDeviceWizard: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var fSkipServicesPage: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var pfnDeviceCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pvParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cNumDevices: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pDevices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class BTH_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var address: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var classOfDevice: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val name: CPointer<ByteVar> get() = arrayMemberAt(20L)
}

class BTH_HCI_EVENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bthAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var connectionType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var connected: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class BTH_INFO_REQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var btAddr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var infoType: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class BTH_INFO_RSP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(47, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(44, 1)

        var connectionlessMTU: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val data: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var result: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var dataLen: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(3L)
}

class BTH_L2CAP_EVENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bthAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var psm: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var connected: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var initiated: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
}

class BTH_LE_GATT_CHARACTERISTIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var ServiceHandle: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val CharacteristicUuid: BTH_LE_UUID get() = memberAt(4L)
    var AttributeHandle: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var CharacteristicValueHandle: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var IsBroadcastable: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var IsReadable: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    var IsWritable: UByte
        get() = memberAt<UByteVar>(30L).value
        set(value) {
            memberAt<UByteVar>(30L).value = value
        }
    var IsWritableWithoutResponse: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
    var IsSignedWritable: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var IsNotifiable: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
    var IsIndicatable: UByte
        get() = memberAt<UByteVar>(34L).value
        set(value) {
            memberAt<UByteVar>(34L).value = value
        }
    var HasExtendedProperties: UByte
        get() = memberAt<UByteVar>(35L).value
        set(value) {
            memberAt<UByteVar>(35L).value = value
        }
}

class BTH_LE_GATT_CHARACTERISTIC_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class BTH_LE_GATT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var ServiceHandle: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var CharacteristicHandle: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var DescriptorType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val DescriptorUuid: BTH_LE_UUID get() = memberAt(8L)
    var AttributeHandle: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
}

typealias BTH_LE_GATT_DESCRIPTOR_TYPE = Int

const val CharacteristicExtendedProperties: Int = 0

const val CharacteristicUserDescription: Int = 1

const val ClientCharacteristicConfiguration: Int = 2

const val ServerCharacteristicConfiguration: Int = 3

const val CharacteristicFormat: Int = 4

const val CharacteristicAggregateFormat: Int = 5

const val CustomDescriptor: Int = 6

class BTH_LE_GATT_DESCRIPTOR_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 4)

        class _CharacteristicExtendedProperties_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var IsReliableWriteEnabled: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var IsAuxiliariesWritable: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        class _ClientCharacteristicConfiguration_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var IsSubscribeToNotification: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var IsSubscribeToIndication: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        class _ServerCharacteristicConfiguration_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var IsBroadcast: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _CharacteristicFormat_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 4)

            var Format: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Exponent: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            val Unit: BTH_LE_UUID get() = memberAt(4L)
            var NameSpace: UByte
                get() = memberAt<UByteVar>(24L).value
                set(value) {
                    memberAt<UByteVar>(24L).value = value
                }
            val Description: BTH_LE_UUID get() = memberAt(28L)
        }

        val CharacteristicExtendedProperties: _CharacteristicExtendedProperties_e__Struct get() = memberAt(0L)
        val ClientCharacteristicConfiguration: _ClientCharacteristicConfiguration_e__Struct get() = memberAt(0L)
        val ServerCharacteristicConfiguration: _ServerCharacteristicConfiguration_e__Struct get() = memberAt(0L)
        val CharacteristicFormat: _CharacteristicFormat_e__Struct get() = memberAt(0L)
    }

    var DescriptorType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val DescriptorUuid: BTH_LE_UUID get() = memberAt(4L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    var DataSize: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(76L)
}

typealias BTH_LE_GATT_EVENT_TYPE = Int

const val CharacteristicValueChangedEvent: Int = 0

class BTH_LE_GATT_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val ServiceUuid: BTH_LE_UUID get() = memberAt(0L)
    var AttributeHandle: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
}

class BTH_LE_UUID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Value_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var ShortUuid: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val LongUuid: GUID get() = memberAt(0L)
    }

    var IsShortUuid: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Value: _Value_e__Union get() = memberAt(4L)
}

class BTH_PING_REQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(53, 1)

    var btAddr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dataLen: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class BTH_PING_RSP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(45, 1)

    var dataLen: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val data: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class BTH_QUERY_DEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var LAP: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var length: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class BTH_QUERY_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 1)

    var type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var serviceHandle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val uuids: CPointer<SdpQueryUuid> get() = arrayMemberAt(8L)
    var numRange: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    val pRange: CPointer<SdpAttributeRange> get() = arrayMemberAt(252L)
}

class BTH_RADIO_IN_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    val deviceInfo: BTH_DEVICE_INFO get() = memberAt(0L)
    var previousDeviceFlags: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
}

class BTH_SET_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(45, 1)

    var pSdpVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pRecordHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fCodService: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(20L)
    var ulRecordLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val pRecord: CPointer<UByteVar> get() = arrayMemberAt(44L)
}

typealias HANDLE_SDP_TYPE = ULong

typealias HBLUETOOTH_DEVICE_FIND = COpaquePointer?

typealias HBLUETOOTH_RADIO_FIND = COpaquePointer?

typealias IO_CAPABILITY = Int

const val IoCaps_DisplayOnly: Int = 0

const val IoCaps_DisplayYesNo: Int = 1

const val IoCaps_KeyboardOnly: Int = 2

const val IoCaps_NoInputNoOutput: Int = 3

const val IoCaps_Undefined: Int = 255

typealias NodeContainerType = Int

const val NodeContainerTypeSequence: Int = 0

const val NodeContainerTypeAlternative: Int = 1

class RFCOMM_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(11, 1)

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(7, 1)

        val MSC: RFCOMM_MSC_DATA get() = memberAt(0L)
        val RLS: RFCOMM_RLS_DATA get() = memberAt(0L)
        val RPN: RFCOMM_RPN_DATA get() = memberAt(0L)
    }

    var CmdType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: _Data_e__Union get() = memberAt(4L)
}

class RFCOMM_MSC_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Signals: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Break: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class RFCOMM_RLS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var LineStatus: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class RFCOMM_RPN_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    var Baud: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Data: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var FlowControl: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var XonChar: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var XoffChar: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var ParameterMask1: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var ParameterMask2: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
}

class SDP_ELEMENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _string_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var value: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var length: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        class _url_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var value: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var length: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        class _sequence_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var value: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var length: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        class _alternative_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var value: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var length: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
        }

        val int128: SDP_LARGE_INTEGER_16 get() = memberAt(0L)
        var int64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var int32: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var int16: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var int8: Byte
            get() = memberAt<ByteVar>(0L).value
            set(value) {
                memberAt<ByteVar>(0L).value = value
            }
        val uint128: SDP_ULARGE_INTEGER_16 get() = memberAt(0L)
        var uint64: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var uint32: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var uint16: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var uint8: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var booleanVal: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val uuid128: GUID get() = memberAt(0L)
        var uuid32: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var uuid16: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val string: _string_e__Struct get() = memberAt(0L)
        val url: _url_e__Struct get() = memberAt(0L)
        val sequence: _sequence_e__Struct get() = memberAt(0L)
        val alternative: _alternative_e__Struct get() = memberAt(0L)
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var specificType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val data: _data_e__Union get() = memberAt(8L)
}

class SDP_LARGE_INTEGER_16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var LowPart: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var HighPart: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias SDP_SPECIFICTYPE = Int

const val SDP_ST_NONE: Int = 0

const val SDP_ST_UINT8: Int = 16

const val SDP_ST_UINT16: Int = 272

const val SDP_ST_UINT32: Int = 528

const val SDP_ST_UINT64: Int = 784

const val SDP_ST_UINT128: Int = 1040

const val SDP_ST_INT8: Int = 32

const val SDP_ST_INT16: Int = 288

const val SDP_ST_INT32: Int = 544

const val SDP_ST_INT64: Int = 800

const val SDP_ST_INT128: Int = 1056

const val SDP_ST_UUID16: Int = 304

const val SDP_ST_UUID32: Int = 544

const val SDP_ST_UUID128: Int = 1072

class SDP_STRING_TYPE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var encoding: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var mibeNum: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var attributeId: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

typealias SDP_TYPE = Int

const val SDP_TYPE_NIL: Int = 0

const val SDP_TYPE_UINT: Int = 1

const val SDP_TYPE_INT: Int = 2

const val SDP_TYPE_UUID: Int = 3

const val SDP_TYPE_STRING: Int = 4

const val SDP_TYPE_BOOLEAN: Int = 5

const val SDP_TYPE_SEQUENCE: Int = 6

const val SDP_TYPE_ALTERNATIVE: Int = 7

const val SDP_TYPE_URL: Int = 8

const val SDP_TYPE_CONTAINER: Int = 32

class SDP_ULARGE_INTEGER_16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var LowPart: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var HighPart: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class SOCKADDR_BTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(30, 1)

    var addressFamily: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var btAddr: ULong
        get() = memberAt<ULongVar>(2L).value
        set(value) {
            memberAt<ULongVar>(2L).value = value
        }
    val serviceClassId: GUID get() = memberAt(10L)
    var port: UInt
        get() = memberAt<UIntVar>(26L).value
        set(value) {
            memberAt<UIntVar>(26L).value = value
        }
}

class SdpAttributeRange(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var minAttribute: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var maxAttribute: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class SdpQueryUuid(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val u: SdpQueryUuidUnion get() = memberAt(0L)
    var uuidType: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class SdpQueryUuidUnion(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val uuid128: GUID get() = memberAt(0L)
    var uuid32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uuid16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

