@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.wifi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(61)

const val L2_REASON_CODE_DOT11_AC_BASE: UInt = 0x20000u

const val L2_REASON_CODE_DOT11_MSM_BASE: UInt = 0x30000u

const val L2_REASON_CODE_DOT11_SECURITY_BASE: UInt = 0x40000u

const val L2_REASON_CODE_ONEX_BASE: UInt = 0x50000u

const val L2_REASON_CODE_DOT3_AC_BASE: UInt = 0x60000u

const val L2_REASON_CODE_DOT3_MSM_BASE: UInt = 0x70000u

const val L2_REASON_CODE_PROFILE_BASE: UInt = 0x80000u

const val L2_REASON_CODE_IHV_BASE: UInt = 0x90000u

const val L2_REASON_CODE_WIMAX_BASE: UInt = 0xa0000u

const val L2_REASON_CODE_RESERVED_BASE: UInt = 0xb0000u

const val WLAN_REASON_CODE_SUCCESS: UInt = 0x0u

const val WLAN_REASON_CODE_UNKNOWN: UInt = 0x10001u

const val WLAN_REASON_CODE_RANGE_SIZE: UInt = 0x10000u

const val WLAN_REASON_CODE_BASE: UInt = 0x20000u

const val WLAN_REASON_CODE_AC_BASE: UInt = 0x20000u

const val WLAN_REASON_CODE_AC_CONNECT_BASE: UInt = 0x28000u

const val WLAN_REASON_CODE_AC_END: UInt = 0x2ffffu

const val WLAN_REASON_CODE_PROFILE_BASE: UInt = 0x80000u

const val WLAN_REASON_CODE_PROFILE_CONNECT_BASE: UInt = 0x88000u

const val WLAN_REASON_CODE_PROFILE_END: UInt = 0x8ffffu

const val WLAN_REASON_CODE_MSM_BASE: UInt = 0x30000u

const val WLAN_REASON_CODE_MSM_CONNECT_BASE: UInt = 0x38000u

const val WLAN_REASON_CODE_MSM_END: UInt = 0x3ffffu

const val WLAN_REASON_CODE_MSMSEC_BASE: UInt = 0x40000u

const val WLAN_REASON_CODE_MSMSEC_CONNECT_BASE: UInt = 0x48000u

const val WLAN_REASON_CODE_MSMSEC_END: UInt = 0x4ffffu

const val WLAN_REASON_CODE_RESERVED_BASE: UInt = 0xb0000u

const val WLAN_REASON_CODE_RESERVED_END: UInt = 0xbffffu

const val L2_PROFILE_MAX_NAME_LENGTH: UInt = 0x100u

const val L2_NOTIFICATION_SOURCE_NONE: UInt = 0x0u

const val L2_NOTIFICATION_SOURCE_DOT3_AUTO_CONFIG: UInt = 0x1u

const val L2_NOTIFICATION_SOURCE_SECURITY: UInt = 0x2u

const val L2_NOTIFICATION_SOURCE_ONEX: UInt = 0x4u

const val L2_NOTIFICATION_SOURCE_WLAN_ACM: UInt = 0x8u

const val L2_NOTIFICATION_SOURCE_WLAN_MSM: UInt = 0x10u

const val L2_NOTIFICATION_SOURCE_WLAN_SECURITY: UInt = 0x20u

const val L2_NOTIFICATION_SOURCE_WLAN_IHV: UInt = 0x40u

const val L2_NOTIFICATION_SOURCE_WLAN_HNWK: UInt = 0x80u

const val L2_NOTIFICATION_SOURCE_WCM: UInt = 0x100u

const val L2_NOTIFICATION_SOURCE_WCM_CSP: UInt = 0x200u

const val L2_NOTIFICATION_SOURCE_WFD: UInt = 0x400u

const val L2_NOTIFICATION_SOURCE_WLAN_DEVICE_SERVICE: UInt = 0x800u

const val L2_NOTIFICATION_SOURCE_ALL: UInt = 0xffffu

const val L2_NOTIFICATION_CODE_PUBLIC_BEGIN: UInt = 0x0u

const val L2_NOTIFICATION_CODE_GROUP_SIZE: UInt = 0x1000u

const val L2_REASON_CODE_GROUP_SIZE: UInt = 0x10000u

const val L2_REASON_CODE_GEN_BASE: UInt = 0x10000u

const val L2_REASON_CODE_SUCCESS: UInt = 0x0u

const val L2_REASON_CODE_UNKNOWN: UInt = 0x10001u

const val L2_REASON_CODE_PROFILE_MISSING: UInt = 0x1u

const val DOT11_BSSID_LIST_REVISION_1: UInt = 0x1u

const val DOT11_HESSID_LENGTH: UInt = 0x6u

const val RSNA_OUI_PREFIX: UInt = 0xac0f00u

const val WPA_OUI_PREFIX: UInt = 0xf25000u

const val DOT11_RATE_SET_MAX_LENGTH: UInt = 0x7eu

const val DOT11_WFD_SERVICE_NAME_MAX_LENGTH: UInt = 0xffu

const val DOT11_WFD_APS2_SERVICE_TYPE_MAX_LENGTH: UInt = 0x15u

const val DOT11_WFD_ASP2_INSTANCE_NAME_MAX_LENGTH: UInt = 0x3fu

const val DOT11_WFD_SERVICE_INFORMATION_MAX_LENGTH: UInt = 0xffffu

const val DOT11_MAX_REQUESTED_SERVICE_INFORMATION_LENGTH: UInt = 0xffu

const val DOT11_WFD_SESSION_INFO_MAX_LENGTH: UInt = 0x90u

const val NDIS_PACKET_TYPE_802_11_DIRECTED_DATA: UInt = 0x1u

const val NDIS_PACKET_TYPE_802_11_BROADCAST_DATA: UInt = 0x8u

const val NDIS_PACKET_TYPE_802_11_MULTICAST_DATA: UInt = 0x2u

const val NDIS_PACKET_TYPE_802_11_ALL_MULTICAST_DATA: UInt = 0x4u

const val NDIS_PACKET_TYPE_802_11_PROMISCUOUS_DATA: UInt = 0x20u

const val DOT11_MAX_PDU_SIZE: UInt = 0x92au

const val DOT11_MIN_PDU_SIZE: UInt = 0x100u

const val DOT11_MAX_NUM_DEFAULT_KEY: UInt = 0x4u

const val DOT11_MAX_NUM_DEFAULT_KEY_MFP: UInt = 0x6u

const val OID_DOT11_NDIS_START: UInt = 0xd010300u

const val OID_DOT11_OFFLOAD_CAPABILITY: UInt = 0xd010300u

const val DOT11_HW_WEP_SUPPORTED_TX: UInt = 0x1u

const val DOT11_HW_WEP_SUPPORTED_RX: UInt = 0x2u

const val DOT11_HW_FRAGMENTATION_SUPPORTED: UInt = 0x4u

const val DOT11_HW_DEFRAGMENTATION_SUPPORTED: UInt = 0x8u

const val DOT11_HW_MSDU_AUTH_SUPPORTED_TX: UInt = 0x10u

const val DOT11_HW_MSDU_AUTH_SUPPORTED_RX: UInt = 0x20u

const val DOT11_CONF_ALGO_WEP_RC4: UInt = 0x1u

const val DOT11_CONF_ALGO_TKIP: UInt = 0x2u

const val DOT11_AUTH_ALGO_MICHAEL: UInt = 0x1u

const val OID_DOT11_CURRENT_OFFLOAD_CAPABILITY: UInt = 0xd010301u

const val OID_DOT11_WEP_OFFLOAD: UInt = 0xd010302u

const val OID_DOT11_WEP_UPLOAD: UInt = 0xd010303u

const val OID_DOT11_DEFAULT_WEP_OFFLOAD: UInt = 0xd010304u

const val OID_DOT11_DEFAULT_WEP_UPLOAD: UInt = 0xd010305u

const val OID_DOT11_MPDU_MAX_LENGTH: UInt = 0xd010306u

const val OID_DOT11_OPERATION_MODE_CAPABILITY: UInt = 0xd010307u

const val DOT11_OPERATION_MODE_UNKNOWN: UInt = 0x0u

const val DOT11_OPERATION_MODE_STATION: UInt = 0x1u

const val DOT11_OPERATION_MODE_AP: UInt = 0x2u

const val DOT11_OPERATION_MODE_EXTENSIBLE_STATION: UInt = 0x4u

const val DOT11_OPERATION_MODE_EXTENSIBLE_AP: UInt = 0x8u

const val DOT11_OPERATION_MODE_WFD_DEVICE: UInt = 0x10u

const val DOT11_OPERATION_MODE_WFD_GROUP_OWNER: UInt = 0x20u

const val DOT11_OPERATION_MODE_WFD_CLIENT: UInt = 0x40u

const val DOT11_OPERATION_MODE_MANUFACTURING: UInt = 0x40000000u

const val DOT11_OPERATION_MODE_NETWORK_MONITOR: UInt = 0x80000000u

const val OID_DOT11_CURRENT_OPERATION_MODE: UInt = 0xd010308u

const val OID_DOT11_CURRENT_PACKET_FILTER: UInt = 0xd010309u

const val DOT11_PACKET_TYPE_DIRECTED_CTRL: UInt = 0x1u

const val DOT11_PACKET_TYPE_DIRECTED_MGMT: UInt = 0x2u

const val DOT11_PACKET_TYPE_DIRECTED_DATA: UInt = 0x4u

const val DOT11_PACKET_TYPE_MULTICAST_CTRL: UInt = 0x8u

const val DOT11_PACKET_TYPE_MULTICAST_MGMT: UInt = 0x10u

const val DOT11_PACKET_TYPE_MULTICAST_DATA: UInt = 0x20u

const val DOT11_PACKET_TYPE_BROADCAST_CTRL: UInt = 0x40u

const val DOT11_PACKET_TYPE_BROADCAST_MGMT: UInt = 0x80u

const val DOT11_PACKET_TYPE_BROADCAST_DATA: UInt = 0x100u

const val DOT11_PACKET_TYPE_PROMISCUOUS_CTRL: UInt = 0x200u

const val DOT11_PACKET_TYPE_PROMISCUOUS_MGMT: UInt = 0x400u

const val DOT11_PACKET_TYPE_PROMISCUOUS_DATA: UInt = 0x800u

const val DOT11_PACKET_TYPE_ALL_MULTICAST_CTRL: UInt = 0x1000u

const val DOT11_PACKET_TYPE_ALL_MULTICAST_MGMT: UInt = 0x2000u

const val DOT11_PACKET_TYPE_ALL_MULTICAST_DATA: UInt = 0x4000u

const val OID_DOT11_ATIM_WINDOW: UInt = 0xd01030au

const val OID_DOT11_SCAN_REQUEST: UInt = 0xd01030bu

const val OID_DOT11_CURRENT_PHY_TYPE: UInt = 0xd01030cu

const val DOT11_PHY_TYPE_LIST_REVISION_1: UInt = 0x1u

const val OID_DOT11_JOIN_REQUEST: UInt = 0xd01030du

const val DOT11_CAPABILITY_INFO_ESS: UInt = 0x1u

const val DOT11_CAPABILITY_INFO_IBSS: UInt = 0x2u

const val DOT11_CAPABILITY_INFO_CF_POLLABLE: UInt = 0x4u

const val DOT11_CAPABILITY_INFO_CF_POLL_REQ: UInt = 0x8u

const val DOT11_CAPABILITY_INFO_PRIVACY: UInt = 0x10u

const val DOT11_CAPABILITY_SHORT_PREAMBLE: UInt = 0x20u

const val DOT11_CAPABILITY_PBCC: UInt = 0x40u

const val DOT11_CAPABILITY_CHANNEL_AGILITY: UInt = 0x80u

const val DOT11_CAPABILITY_SHORT_SLOT_TIME: UInt = 0x400u

const val DOT11_CAPABILITY_DSSSOFDM: UInt = 0x2000u

const val OID_DOT11_START_REQUEST: UInt = 0xd01030eu

const val OID_DOT11_UPDATE_IE: UInt = 0xd01030fu

const val OID_DOT11_RESET_REQUEST: UInt = 0xd010310u

const val OID_DOT11_NIC_POWER_STATE: UInt = 0xd010311u

const val OID_DOT11_OPTIONAL_CAPABILITY: UInt = 0xd010312u

const val OID_DOT11_CURRENT_OPTIONAL_CAPABILITY: UInt = 0xd010313u

const val OID_DOT11_STATION_ID: UInt = 0xd010314u

const val OID_DOT11_MEDIUM_OCCUPANCY_LIMIT: UInt = 0xd010315u

const val OID_DOT11_CF_POLLABLE: UInt = 0xd010316u

const val OID_DOT11_CFP_PERIOD: UInt = 0xd010317u

const val OID_DOT11_CFP_MAX_DURATION: UInt = 0xd010318u

const val OID_DOT11_POWER_MGMT_MODE: UInt = 0xd010319u

const val DOT11_POWER_SAVE_LEVEL_MAX_PSP: UInt = 0x1u

const val DOT11_POWER_SAVE_LEVEL_FAST_PSP: UInt = 0x2u

const val OID_DOT11_OPERATIONAL_RATE_SET: UInt = 0xd01031au

const val OID_DOT11_BEACON_PERIOD: UInt = 0xd01031bu

const val OID_DOT11_DTIM_PERIOD: UInt = 0xd01031cu

const val OID_DOT11_WEP_ICV_ERROR_COUNT: UInt = 0xd01031du

const val OID_DOT11_MAC_ADDRESS: UInt = 0xd01031eu

const val OID_DOT11_RTS_THRESHOLD: UInt = 0xd01031fu

const val OID_DOT11_SHORT_RETRY_LIMIT: UInt = 0xd010320u

const val OID_DOT11_LONG_RETRY_LIMIT: UInt = 0xd010321u

const val OID_DOT11_FRAGMENTATION_THRESHOLD: UInt = 0xd010322u

const val OID_DOT11_MAX_TRANSMIT_MSDU_LIFETIME: UInt = 0xd010323u

const val OID_DOT11_MAX_RECEIVE_LIFETIME: UInt = 0xd010324u

const val OID_DOT11_COUNTERS_ENTRY: UInt = 0xd010325u

const val OID_DOT11_SUPPORTED_PHY_TYPES: UInt = 0xd010326u

const val OID_DOT11_CURRENT_REG_DOMAIN: UInt = 0xd010327u

const val DOT11_REG_DOMAIN_OTHER: UInt = 0x0u

const val DOT11_REG_DOMAIN_FCC: UInt = 0x10u

const val DOT11_REG_DOMAIN_DOC: UInt = 0x20u

const val DOT11_REG_DOMAIN_ETSI: UInt = 0x30u

const val DOT11_REG_DOMAIN_SPAIN: UInt = 0x31u

const val DOT11_REG_DOMAIN_FRANCE: UInt = 0x32u

const val DOT11_REG_DOMAIN_MKK: UInt = 0x40u

const val OID_DOT11_TEMP_TYPE: UInt = 0xd010328u

const val OID_DOT11_CURRENT_TX_ANTENNA: UInt = 0xd010329u

const val OID_DOT11_DIVERSITY_SUPPORT: UInt = 0xd01032au

const val OID_DOT11_CURRENT_RX_ANTENNA: UInt = 0xd01032bu

const val OID_DOT11_SUPPORTED_POWER_LEVELS: UInt = 0xd01032cu

const val OID_DOT11_CURRENT_TX_POWER_LEVEL: UInt = 0xd01032du

const val OID_DOT11_HOP_TIME: UInt = 0xd01032eu

const val OID_DOT11_CURRENT_CHANNEL_NUMBER: UInt = 0xd01032fu

const val OID_DOT11_MAX_DWELL_TIME: UInt = 0xd010330u

const val OID_DOT11_CURRENT_DWELL_TIME: UInt = 0xd010331u

const val OID_DOT11_CURRENT_SET: UInt = 0xd010332u

const val OID_DOT11_CURRENT_PATTERN: UInt = 0xd010333u

const val OID_DOT11_CURRENT_INDEX: UInt = 0xd010334u

const val OID_DOT11_CURRENT_CHANNEL: UInt = 0xd010335u

const val OID_DOT11_CCA_MODE_SUPPORTED: UInt = 0xd010336u

const val DOT11_CCA_MODE_ED_ONLY: UInt = 0x1u

const val DOT11_CCA_MODE_CS_ONLY: UInt = 0x2u

const val DOT11_CCA_MODE_ED_and_CS: UInt = 0x4u

const val DOT11_CCA_MODE_CS_WITH_TIMER: UInt = 0x8u

const val DOT11_CCA_MODE_HRCS_AND_ED: UInt = 0x10u

const val OID_DOT11_CURRENT_CCA_MODE: UInt = 0xd010337u

const val OID_DOT11_ED_THRESHOLD: UInt = 0xd010338u

const val OID_DOT11_CCA_WATCHDOG_TIMER_MAX: UInt = 0xd010339u

const val OID_DOT11_CCA_WATCHDOG_COUNT_MAX: UInt = 0xd01033au

const val OID_DOT11_CCA_WATCHDOG_TIMER_MIN: UInt = 0xd01033bu

const val OID_DOT11_CCA_WATCHDOG_COUNT_MIN: UInt = 0xd01033cu

const val OID_DOT11_REG_DOMAINS_SUPPORT_VALUE: UInt = 0xd01033du

const val OID_DOT11_SUPPORTED_TX_ANTENNA: UInt = 0xd01033eu

const val OID_DOT11_SUPPORTED_RX_ANTENNA: UInt = 0xd01033fu

const val OID_DOT11_DIVERSITY_SELECTION_RX: UInt = 0xd010340u

const val OID_DOT11_SUPPORTED_DATA_RATES_VALUE: UInt = 0xd010341u

const val MAX_NUM_SUPPORTED_RATES: UInt = 0x8u

const val MAX_NUM_SUPPORTED_RATES_V2: UInt = 0xffu

const val OID_DOT11_CURRENT_FREQUENCY: UInt = 0xd010342u

const val OID_DOT11_TI_THRESHOLD: UInt = 0xd010343u

const val OID_DOT11_FREQUENCY_BANDS_SUPPORTED: UInt = 0xd010344u

const val DOT11_FREQUENCY_BANDS_LOWER: UInt = 0x1u

const val DOT11_FREQUENCY_BANDS_MIDDLE: UInt = 0x2u

const val DOT11_FREQUENCY_BANDS_UPPER: UInt = 0x4u

const val OID_DOT11_SHORT_PREAMBLE_OPTION_IMPLEMENTED: UInt = 0xd010345u

const val OID_DOT11_PBCC_OPTION_IMPLEMENTED: UInt = 0xd010346u

const val OID_DOT11_CHANNEL_AGILITY_PRESENT: UInt = 0xd010347u

const val OID_DOT11_CHANNEL_AGILITY_ENABLED: UInt = 0xd010348u

const val OID_DOT11_HR_CCA_MODE_SUPPORTED: UInt = 0xd010349u

const val DOT11_HR_CCA_MODE_ED_ONLY: UInt = 0x1u

const val DOT11_HR_CCA_MODE_CS_ONLY: UInt = 0x2u

const val DOT11_HR_CCA_MODE_CS_AND_ED: UInt = 0x4u

const val DOT11_HR_CCA_MODE_CS_WITH_TIMER: UInt = 0x8u

const val DOT11_HR_CCA_MODE_HRCS_AND_ED: UInt = 0x10u

const val OID_DOT11_MULTI_DOMAIN_CAPABILITY_IMPLEMENTED: UInt = 0xd01034au

const val OID_DOT11_MULTI_DOMAIN_CAPABILITY_ENABLED: UInt = 0xd01034bu

const val OID_DOT11_COUNTRY_STRING: UInt = 0xd01034cu

const val OID_DOT11_MULTI_DOMAIN_CAPABILITY: UInt = 0xd01034du

const val OID_DOT11_EHCC_PRIME_RADIX: UInt = 0xd01034eu

const val OID_DOT11_EHCC_NUMBER_OF_CHANNELS_FAMILY_INDEX: UInt = 0xd01034fu

const val OID_DOT11_EHCC_CAPABILITY_IMPLEMENTED: UInt = 0xd010350u

const val OID_DOT11_EHCC_CAPABILITY_ENABLED: UInt = 0xd010351u

const val OID_DOT11_HOP_ALGORITHM_ADOPTED: UInt = 0xd010352u

const val OID_DOT11_RANDOM_TABLE_FLAG: UInt = 0xd010353u

const val OID_DOT11_NUMBER_OF_HOPPING_SETS: UInt = 0xd010354u

const val OID_DOT11_HOP_MODULUS: UInt = 0xd010355u

const val OID_DOT11_HOP_OFFSET: UInt = 0xd010356u

const val OID_DOT11_HOPPING_PATTERN: UInt = 0xd010357u

const val OID_DOT11_RANDOM_TABLE_FIELD_NUMBER: UInt = 0xd010358u

const val OID_DOT11_WPA_TSC: UInt = 0xd010359u

const val OID_DOT11_RSSI_RANGE: UInt = 0xd01035au

const val OID_DOT11_RF_USAGE: UInt = 0xd01035bu

const val OID_DOT11_NIC_SPECIFIC_EXTENSION: UInt = 0xd01035cu

const val OID_DOT11_AP_JOIN_REQUEST: UInt = 0xd01035du

const val OID_DOT11_ERP_PBCC_OPTION_IMPLEMENTED: UInt = 0xd01035eu

const val OID_DOT11_ERP_PBCC_OPTION_ENABLED: UInt = 0xd01035fu

const val OID_DOT11_DSSS_OFDM_OPTION_IMPLEMENTED: UInt = 0xd010360u

const val OID_DOT11_DSSS_OFDM_OPTION_ENABLED: UInt = 0xd010361u

const val OID_DOT11_SHORT_SLOT_TIME_OPTION_IMPLEMENTED: UInt = 0xd010362u

const val OID_DOT11_SHORT_SLOT_TIME_OPTION_ENABLED: UInt = 0xd010363u

const val OID_DOT11_MAX_MAC_ADDRESS_STATES: UInt = 0xd010364u

const val OID_DOT11_RECV_SENSITIVITY_LIST: UInt = 0xd010365u

const val OID_DOT11_WME_IMPLEMENTED: UInt = 0xd010366u

const val OID_DOT11_WME_ENABLED: UInt = 0xd010367u

const val OID_DOT11_WME_AC_PARAMETERS: UInt = 0xd010368u

const val OID_DOT11_WME_UPDATE_IE: UInt = 0xd010369u

const val OID_DOT11_QOS_TX_QUEUES_SUPPORTED: UInt = 0xd01036au

const val OID_DOT11_QOS_TX_DURATION: UInt = 0xd01036bu

const val OID_DOT11_QOS_TX_MEDIUM_TIME: UInt = 0xd01036cu

const val OID_DOT11_SUPPORTED_OFDM_FREQUENCY_LIST: UInt = 0xd01036du

const val OID_DOT11_SUPPORTED_DSSS_CHANNEL_LIST: UInt = 0xd01036eu

const val DOT11_BSS_ENTRY_BYTE_ARRAY_REVISION_1: UInt = 0x1u

const val DOT11_POWER_SAVING_NO_POWER_SAVING: UInt = 0x0u

const val DOT11_POWER_SAVING_FAST_PSP: UInt = 0x8u

const val DOT11_POWER_SAVING_MAX_PSP: UInt = 0x10u

const val DOT11_POWER_SAVING_MAXIMUM_LEVEL: UInt = 0x18u

const val DOT11_SSID_LIST_REVISION_1: UInt = 0x1u

const val DOT11_MAC_ADDRESS_LIST_REVISION_1: UInt = 0x1u

const val DOT11_PMKID_LIST_REVISION_1: UInt = 0x1u

const val DOT11_STATISTICS_REVISION_1: UInt = 0x1u

const val DOT11_EXEMPT_NO_EXEMPTION: UInt = 0x0u

const val DOT11_EXEMPT_ALWAYS: UInt = 0x1u

const val DOT11_EXEMPT_ON_KEY_MAPPING_KEY_UNAVAILABLE: UInt = 0x2u

const val DOT11_EXEMPT_UNICAST: UInt = 0x1u

const val DOT11_EXEMPT_MULTICAST: UInt = 0x2u

const val DOT11_EXEMPT_BOTH: UInt = 0x3u

const val DOT11_PRIVACY_EXEMPTION_LIST_REVISION_1: UInt = 0x1u

const val DOT11_AUTH_ALGORITHM_LIST_REVISION_1: UInt = 0x1u

const val DOT11_AUTH_CIPHER_PAIR_LIST_REVISION_1: UInt = 0x1u

const val DOT11_CIPHER_ALGORITHM_LIST_REVISION_1: UInt = 0x1u

const val DOT11_CIPHER_DEFAULT_KEY_VALUE_REVISION_1: UInt = 0x1u

const val DOT11_CIPHER_KEY_MAPPING_KEY_VALUE_BYTE_ARRAY_REVISION_1: UInt = 0x1u

const val DOT11_ASSOCIATION_INFO_LIST_REVISION_1: UInt = 0x1u

const val DOT11_PHY_ID_LIST_REVISION_1: UInt = 0x1u

const val DOT11_EXTSTA_CAPABILITY_REVISION_1: UInt = 0x1u

const val DOT11_DATA_RATE_MAPPING_TABLE_REVISION_1: UInt = 0x1u

const val DOT11_COUNTRY_OR_REGION_STRING_LIST_REVISION_1: UInt = 0x1u

const val DOT11_PORT_STATE_NOTIFICATION_REVISION_1: UInt = 0x1u

const val DOT11_IBSS_PARAMS_REVISION_1: UInt = 0x1u

const val DOT11_QOS_PARAMS_REVISION_1: UInt = 0x1u

const val DOT11_ASSOCIATION_PARAMS_REVISION_1: UInt = 0x1u

const val DOT11_MAX_NUM_OF_FRAGMENTS: UInt = 0x10u

const val DOT11_PRIORITY_CONTENTION: UInt = 0x0u

const val DOT11_PRIORITY_CONTENTION_FREE: UInt = 0x1u

const val DOT11_SERVICE_CLASS_REORDERABLE_MULTICAST: UInt = 0x0u

const val DOT11_SERVICE_CLASS_STRICTLY_ORDERED: UInt = 0x1u

const val DOT11_FLAGS_80211B_SHORT_PREAMBLE: UInt = 0x1u

const val DOT11_FLAGS_80211B_PBCC: UInt = 0x2u

const val DOT11_FLAGS_80211B_CHANNEL_AGILITY: UInt = 0x4u

const val DOT11_FLAGS_PS_ON: UInt = 0x8u

const val DOT11_FLAGS_80211G_DSSS_OFDM: UInt = 0x10u

const val DOT11_FLAGS_80211G_USE_PROTECTION: UInt = 0x20u

const val DOT11_FLAGS_80211G_NON_ERP_PRESENT: UInt = 0x40u

const val DOT11_FLAGS_80211G_BARKER_PREAMBLE_MODE: UInt = 0x80u

const val DOT11_WME_PACKET: UInt = 0x100u

const val DOT11_PHY_ATTRIBUTES_REVISION_1: UInt = 0x1u

const val DOT11_EXTSTA_ATTRIBUTES_SAFEMODE_OID_SUPPORTED: UInt = 0x1u

const val DOT11_EXTSTA_ATTRIBUTES_SAFEMODE_CERTIFIED: UInt = 0x2u

const val DOT11_EXTSTA_ATTRIBUTES_SAFEMODE_RESERVED: UInt = 0xcu

const val DOT11_EXTSTA_ATTRIBUTES_REVISION_1: UInt = 0x1u

const val DOT11_EXTSTA_ATTRIBUTES_REVISION_2: UInt = 0x2u

const val DOT11_EXTSTA_ATTRIBUTES_REVISION_3: UInt = 0x3u

const val DOT11_EXTSTA_ATTRIBUTES_REVISION_4: UInt = 0x4u

const val DOT11_SEND_CONTEXT_REVISION_1: UInt = 0x1u

const val DOT11_RECV_CONTEXT_REVISION_1: UInt = 0x1u

const val DOT11_STATUS_SUCCESS: UInt = 0x1u

const val DOT11_STATUS_RETRY_LIMIT_EXCEEDED: UInt = 0x2u

const val DOT11_STATUS_UNSUPPORTED_PRIORITY: UInt = 0x4u

const val DOT11_STATUS_UNSUPPORTED_SERVICE_CLASS: UInt = 0x8u

const val DOT11_STATUS_UNAVAILABLE_PRIORITY: UInt = 0x10u

const val DOT11_STATUS_UNAVAILABLE_SERVICE_CLASS: UInt = 0x20u

const val DOT11_STATUS_XMIT_MSDU_TIMER_EXPIRED: UInt = 0x40u

const val DOT11_STATUS_UNAVAILABLE_BSS: UInt = 0x80u

const val DOT11_STATUS_EXCESSIVE_DATA_LENGTH: UInt = 0x100u

const val DOT11_STATUS_ENCRYPTION_FAILED: UInt = 0x200u

const val DOT11_STATUS_WEP_KEY_UNAVAILABLE: UInt = 0x400u

const val DOT11_STATUS_ICV_VERIFIED: UInt = 0x800u

const val DOT11_STATUS_PACKET_REASSEMBLED: UInt = 0x1000u

const val DOT11_STATUS_PACKET_NOT_REASSEMBLED: UInt = 0x2000u

const val DOT11_STATUS_GENERATE_AUTH_FAILED: UInt = 0x4000u

const val DOT11_STATUS_AUTH_NOT_VERIFIED: UInt = 0x8000u

const val DOT11_STATUS_AUTH_VERIFIED: UInt = 0x10000u

const val DOT11_STATUS_AUTH_FAILED: UInt = 0x20000u

const val DOT11_STATUS_PS_LIFETIME_EXPIRED: UInt = 0x40000u

const val DOT11_STATUS_RESET_CONFIRM: UInt = 0x4u

const val DOT11_STATUS_SCAN_CONFIRM: UInt = 0x1u

const val DOT11_STATUS_JOIN_CONFIRM: UInt = 0x2u

const val DOT11_STATUS_START_CONFIRM: UInt = 0x3u

const val DOT11_STATUS_AP_JOIN_CONFIRM: UInt = 0x5u

const val DOT11_STATUS_MPDU_MAX_LENGTH_CHANGED: UInt = 0x6u

const val DOT11_MPDU_MAX_LENGTH_INDICATION_REVISION_1: UInt = 0x1u

const val DOT11_ASSOCIATION_START_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_ENCAP_RFC_1042: UInt = 0x1u

const val DOT11_ENCAP_802_1H: UInt = 0x2u

const val DOT11_ASSOC_STATUS_SUCCESS: UInt = 0x0u

const val DOT11_ASSOCIATION_COMPLETION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_ASSOCIATION_COMPLETION_PARAMETERS_REVISION_2: UInt = 0x2u

const val DOT11_CONNECTION_START_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_CONNECTION_STATUS_SUCCESS: UInt = 0x0u

const val DOT11_CONNECTION_COMPLETION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_ROAMING_START_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_ROAMING_COMPLETION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_DISASSOCIATION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_TKIPMIC_FAILURE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_PMKID_CANDIDATE_LIST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_PHY_STATE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_LINK_QUALITY_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_EXTSTA_SEND_CONTEXT_REVISION_1: UInt = 0x1u

const val DOT11_EXTSTA_RECV_CONTEXT_REVISION_1: UInt = 0x1u

const val OID_DOT11_PRIVATE_OIDS_START: UInt = 0xd010700u

const val OID_DOT11_CURRENT_ADDRESS: UInt = 0xd010702u

const val OID_DOT11_PERMANENT_ADDRESS: UInt = 0xd010703u

const val OID_DOT11_MULTICAST_LIST: UInt = 0xd010704u

const val OID_DOT11_MAXIMUM_LIST_SIZE: UInt = 0xd010705u

const val DOT11_EXTAP_ATTRIBUTES_REVISION_1: UInt = 0x1u

const val DOT11_INCOMING_ASSOC_STARTED_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_INCOMING_ASSOC_REQUEST_RECEIVED_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_ASSOC_ERROR_SOURCE_OS: UInt = 0x0u

const val DOT11_ASSOC_ERROR_SOURCE_REMOTE: UInt = 0x1u

const val DOT11_ASSOC_ERROR_SOURCE_OTHER: UInt = 0xffu

const val DOT11_INCOMING_ASSOC_COMPLETION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_STOP_AP_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_STOP_AP_REASON_FREQUENCY_NOT_AVAILABLE: UInt = 0x1u

const val DOT11_STOP_AP_REASON_CHANNEL_NOT_AVAILABLE: UInt = 0x2u

const val DOT11_STOP_AP_REASON_AP_ACTIVE: UInt = 0x3u

const val DOT11_STOP_AP_REASON_IHV_START: UInt = 0xff000000u

const val DOT11_STOP_AP_REASON_IHV_END: UInt = 0xffffffffu

const val DOT11_PHY_FREQUENCY_ADOPTED_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_CAN_SUSTAIN_AP_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_CAN_SUSTAIN_AP_REASON_IHV_START: UInt = 0xff000000u

const val DOT11_CAN_SUSTAIN_AP_REASON_IHV_END: UInt = 0xffffffffu

const val DOT11_AVAILABLE_CHANNEL_LIST_REVISION_1: UInt = 0x1u

const val DOT11_AVAILABLE_FREQUENCY_LIST_REVISION_1: UInt = 0x1u

const val DOT11_DISASSOCIATE_PEER_REQUEST_REVISION_1: UInt = 0x1u

const val DOT11_INCOMING_ASSOC_DECISION_REVISION_1: UInt = 0x1u

const val DOT11_INCOMING_ASSOC_DECISION_REVISION_2: UInt = 0x2u

const val DOT11_ADDITIONAL_IE_REVISION_1: UInt = 0x1u

const val DOT11_EXTAP_SEND_CONTEXT_REVISION_1: UInt = 0x1u

const val DOT11_EXTAP_RECV_CONTEXT_REVISION_1: UInt = 0x1u

const val DOT11_PEER_INFO_LIST_REVISION_1: UInt = 0x1u

const val DOT11_VWIFI_COMBINATION_REVISION_1: UInt = 0x1u

const val DOT11_VWIFI_COMBINATION_REVISION_2: UInt = 0x2u

const val DOT11_VWIFI_COMBINATION_REVISION_3: UInt = 0x3u

const val DOT11_VWIFI_ATTRIBUTES_REVISION_1: UInt = 0x1u

const val DOT11_MAC_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_WFD_ATTRIBUTES_REVISION_1: UInt = 0x1u

const val DOT11_WFD_STATUS_SUCCESS: UInt = 0x0u

const val DOT11_WFD_STATUS_FAILED_INFORMATION_IS_UNAVAILABLE: UInt = 0x1u

const val DOT11_WFD_STATUS_FAILED_INCOMPATIBLE_PARAMETERS: UInt = 0x2u

const val DOT11_WFD_STATUS_FAILED_LIMIT_REACHED: UInt = 0x3u

const val DOT11_WFD_STATUS_FAILED_INVALID_PARAMETERS: UInt = 0x4u

const val DOT11_WFD_STATUS_FAILED_UNABLE_TO_ACCOMODATE_REQUEST: UInt = 0x5u

const val DOT11_WFD_STATUS_FAILED_PREVIOUS_PROTOCOL_ERROR: UInt = 0x6u

const val DOT11_WFD_STATUS_FAILED_NO_COMMON_CHANNELS: UInt = 0x7u

const val DOT11_WFD_STATUS_FAILED_UNKNOWN_WFD_GROUP: UInt = 0x8u

const val DOT11_WFD_STATUS_FAILED_MATCHING_MAX_INTENT: UInt = 0x9u

const val DOT11_WFD_STATUS_FAILED_INCOMPATIBLE_PROVISIONING_METHOD: UInt = 0xau

const val DOT11_WFD_STATUS_FAILED_REJECTED_BY_USER: UInt = 0xbu

const val DOT11_WFD_STATUS_SUCCESS_ACCEPTED_BY_USER: UInt = 0xcu

const val DOT11_WFD_MINOR_REASON_SUCCESS: UInt = 0x0u

const val DOT11_WFD_MINOR_REASON_DISASSOCIATED_FROM_WLAN_CROSS_CONNECTION_POLICY: UInt = 0x1u

const val DOT11_WFD_MINOR_REASON_DISASSOCIATED_NOT_MANAGED_INFRASTRUCTURE_CAPABLE: UInt = 0x2u

const val DOT11_WFD_MINOR_REASON_DISASSOCIATED_WFD_COEXISTENCE_POLICY: UInt = 0x3u

const val DOT11_WFD_MINOR_REASON_DISASSOCIATED_INFRASTRUCTURE_MANAGED_POLICY: UInt = 0x4u

const val DOT11_WPS_VERSION_1_0: UInt = 0x1u

const val DOT11_WPS_VERSION_2_0: UInt = 0x2u

const val DOT11_WFD_DEVICE_CAPABILITY_SERVICE_DISCOVERY: UInt = 0x1u

const val DOT11_WFD_DEVICE_CAPABILITY_P2P_CLIENT_DISCOVERABILITY: UInt = 0x2u

const val DOT11_WFD_DEVICE_CAPABILITY_CONCURRENT_OPERATION: UInt = 0x4u

const val DOT11_WFD_DEVICE_CAPABILITY_P2P_INFRASTRUCTURE_MANAGED: UInt = 0x8u

const val DOT11_WFD_DEVICE_CAPABILITY_P2P_DEVICE_LIMIT: UInt = 0x10u

const val DOT11_WFD_DEVICE_CAPABILITY_P2P_INVITATION_PROCEDURE: UInt = 0x20u

const val DOT11_WFD_DEVICE_CAPABILITY_RESERVED_6: UInt = 0x40u

const val DOT11_WFD_DEVICE_CAPABILITY_RESERVED_7: UInt = 0x80u

const val DOT11_WFD_GROUP_CAPABILITY_NONE: UInt = 0x0u

const val DOT11_WFD_GROUP_CAPABILITY_GROUP_OWNER: UInt = 0x1u

const val DOT11_WFD_GROUP_CAPABILITY_PERSISTENT_GROUP: UInt = 0x2u

const val DOT11_WFD_GROUP_CAPABILITY_GROUP_LIMIT_REACHED: UInt = 0x4u

const val DOT11_WFD_GROUP_CAPABILITY_INTRABSS_DISTRIBUTION_SUPPORTED: UInt = 0x8u

const val DOT11_WFD_GROUP_CAPABILITY_CROSS_CONNECTION_SUPPORTED: UInt = 0x10u

const val DOT11_WFD_GROUP_CAPABILITY_PERSISTENT_RECONNECT_SUPPORTED: UInt = 0x20u

const val DOT11_WFD_GROUP_CAPABILITY_IN_GROUP_FORMATION: UInt = 0x40u

const val DOT11_WFD_GROUP_CAPABILITY_RESERVED_7: UInt = 0x80u

const val DOT11_WFD_GROUP_CAPABILITY_EAPOL_KEY_IP_ADDRESS_ALLOCATION_SUPPORTED: UInt = 0x80u

const val DOT11_WPS_DEVICE_NAME_MAX_LENGTH: UInt = 0x20u

const val DOT11_WPS_MAX_PASSKEY_LENGTH: UInt = 0x8u

const val DOT11_WPS_MAX_MODEL_NAME_LENGTH: UInt = 0x20u

const val DOT11_WPS_MAX_MODEL_NUMBER_LENGTH: UInt = 0x20u

const val WFDSVC_CONNECTION_CAPABILITY_NEW: UInt = 0x1u

const val WFDSVC_CONNECTION_CAPABILITY_CLIENT: UInt = 0x2u

const val WFDSVC_CONNECTION_CAPABILITY_GO: UInt = 0x4u

const val DOT11_WFD_DISCOVER_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_WFD_DISCOVER_COMPLETE_MAX_LIST_SIZE: UInt = 0x80u

const val DOT11_GO_NEGOTIATION_REQUEST_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_GO_NEGOTIATION_REQUEST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_GO_NEGOTIATION_RESPONSE_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_GO_NEGOTIATION_RESPONSE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_GO_NEGOTIATION_CONFIRMATION_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_GO_NEGOTIATION_CONFIRMATION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_INVITATION_REQUEST_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_INVITATION_REQUEST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_INVITATION_RESPONSE_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_INVITATION_RESPONSE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_PROVISION_DISCOVERY_REQUEST_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_PROVISION_DISCOVERY_REQUEST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_PROVISION_DISCOVERY_RESPONSE_SEND_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_RECEIVED_PROVISION_DISCOVERY_RESPONSE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_ANQP_QUERY_COMPLETE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_WFD_DEVICE_CAPABILITY_CONFIG_REVISION_1: UInt = 0x1u

const val DOT11_WFD_GROUP_OWNER_CAPABILITY_CONFIG_REVISION_1: UInt = 0x1u

const val DOT11_WFD_GROUP_OWNER_CAPABILITY_CONFIG_REVISION_2: UInt = 0x2u

const val DOT11_WFD_DEVICE_INFO_REVISION_1: UInt = 0x1u

const val DOT11_WFD_SECONDARY_DEVICE_TYPE_LIST_REVISION_1: UInt = 0x1u

const val DISCOVERY_FILTER_BITMASK_DEVICE: UInt = 0x1u

const val DISCOVERY_FILTER_BITMASK_GO: UInt = 0x2u

const val DISCOVERY_FILTER_BITMASK_ANY: UInt = 0xfu

const val DOT11_WFD_DISCOVER_REQUEST_REVISION_1: UInt = 0x1u

const val DOT11_DEVICE_ENTRY_BYTE_ARRAY_REVISION_1: UInt = 0x1u

const val DOT11_WFD_DEVICE_NOT_DISCOVERABLE: UInt = 0x0u

const val DOT11_WFD_DEVICE_AUTO_AVAILABILITY: UInt = 0x10u

const val DOT11_WFD_DEVICE_HIGH_AVAILABILITY: UInt = 0x18u

const val DOT11_WFD_ADDITIONAL_IE_REVISION_1: UInt = 0x1u

const val DOT11_SEND_GO_NEGOTIATION_REQUEST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_SEND_GO_NEGOTIATION_RESPONSE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_SEND_GO_NEGOTIATION_CONFIRMATION_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_SEND_INVITATION_REQUEST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_SEND_INVITATION_RESPONSE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_SEND_PROVISION_DISCOVERY_REQUEST_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_SEND_PROVISION_DISCOVERY_RESPONSE_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_WFD_DEVICE_LISTEN_CHANNEL_REVISION_1: UInt = 0x1u

const val DOT11_WFD_GROUP_START_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_WFD_GROUP_JOIN_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_POWER_MGMT_AUTO_MODE_ENABLED_REVISION_1: UInt = 0x1u

const val DOT11_POWER_MGMT_MODE_STATUS_INFO_REVISION_1: UInt = 0x1u

const val DOT11_MAX_CHANNEL_HINTS: UInt = 0x4u

const val DOT11_INVALID_CHANNEL_NUMBER: UInt = 0x0u

const val DOT11_NLO_FLAG_STOP_NLO_INDICATION: UInt = 0x1u

const val DOT11_NLO_FLAG_SCAN_ON_AOAC_PLATFORM: UInt = 0x2u

const val DOT11_NLO_FLAG_SCAN_AT_SYSTEM_RESUME: UInt = 0x4u

const val DOT11_OFFLOAD_NETWORK_LIST_REVISION_1: UInt = 0x1u

const val DOT11_OFFLOAD_NETWORK_STATUS_PARAMETERS_REVISION_1: UInt = 0x1u

const val DOT11_MANUFACTURING_TEST_REVISION_1: UInt = 0x1u

const val DOT11_MANUFACTURING_CALLBACK_REVISION_1: UInt = 0x1u

const val DOT11_SSID_MAX_LENGTH: UInt = 0x20u

const val DOT11_OI_MAX_LENGTH: UInt = 0x5u

const val DOT11_OI_MIN_LENGTH: UInt = 0x3u

val DEVPKEY_PciRootBus_SecondaryInterface: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_PciRootBus_CurrentSpeedAndMode: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_PciRootBus_SupportedSpeedsAndModes: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_PciRootBus_DeviceIDMessagingCapable: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_PciRootBus_SecondaryBusWidth: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_PciRootBus_ExtendedConfigAvailable: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_PciRootBus_ExtendedPCIConfigOpRegionSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_PciRootBus_ASPMSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_PciRootBus_ClockPowerManagementSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_PciRootBus_PCISegmentGroupsSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_PciRootBus_MSISupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_PciRootBus_PCIExpressNativeHotPlugControl: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_PciRootBus_SHPCNativeHotPlugControl: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0xdu
}

val DEVPKEY_PciRootBus_PCIExpressNativePMEControl: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_PciRootBus_PCIExpressAERControl: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_PciRootBus_PCIExpressCapabilityControl: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x10u
}

val DEVPKEY_PciRootBus_NativePciExpressControl: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_PciRootBus_SystemMsiSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_PciRootBus_Segment: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd817fc28u, 0x793eu, 0x4b9eu, 0x9970469d8be63073uL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_PciDevice_DeviceType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_PciDevice_CurrentSpeedAndMode: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_PciDevice_BaseClass: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_PciDevice_SubClass: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_PciDevice_ProgIf: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_PciDevice_CurrentPayloadSize: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_PciDevice_MaxPayloadSize: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_PciDevice_MaxReadRequestSize: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_PciDevice_CurrentLinkSpeed: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_PciDevice_CurrentLinkWidth: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_PciDevice_MaxLinkSpeed: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_PciDevice_MaxLinkWidth: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_PciDevice_ExpressSpecVersion: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0xdu
}

val DEVPKEY_PciDevice_InterruptSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_PciDevice_InterruptMessageMaximum: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_PciDevice_BarTypes: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x10u
}

val DEVPKEY_PciDevice_AERCapabilityPresent: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_PciDevice_FirmwareErrorHandling: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_PciDevice_Uncorrectable_Error_Mask: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_PciDevice_Uncorrectable_Error_Severity: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x14u
}

val DEVPKEY_PciDevice_Correctable_Error_Mask: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x15u
}

val DEVPKEY_PciDevice_ECRC_Errors: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x16u
}

val DEVPKEY_PciDevice_Error_Reporting: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x17u
}

val DEVPKEY_PciDevice_RootError_Reporting: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x18u
}

val DEVPKEY_PciDevice_S0WakeupSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x19u
}

val DEVPKEY_PciDevice_SriovSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1au
}

val DEVPKEY_PciDevice_Label_Id: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1bu
}

val DEVPKEY_PciDevice_Label_String: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1cu
}

val DEVPKEY_PciDevice_AcsSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1du
}

val DEVPKEY_PciDevice_AriSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1eu
}

val DEVPKEY_PciDevice_AcsCompatibleUpHierarchy: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x1fu
}

val DEVPKEY_PciDevice_AcsCapabilityRegister: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x20u
}

val DEVPKEY_PciDevice_AtsSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x21u
}

val DEVPKEY_PciDevice_RequiresReservedMemoryRegion: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x22u
}

val DEVPKEY_PciDevice_AtomicsSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x23u
}

val DEVPKEY_PciDevice_SupportedLinkSubState: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x24u
}

val DEVPKEY_PciDevice_OnPostPath: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x25u
}

val DEVPKEY_PciDevice_D3ColdSupport: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x26u
}

val DEVPKEY_PciDevice_VirtualChannelControlRegisters: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x27u
}

val DEVPKEY_PciDevice_SerialNumber: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x28u
}

val DEVPKEY_PciDevice_UsbDvsecPortType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x29u
}

val DEVPKEY_PciDevice_UsbDvsecPortSpecificAttributes: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2au
}

val DEVPKEY_PciDevice_UsbComponentRelation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2bu
}

val DEVPKEY_PciDevice_UsbHostRouterName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2cu
}

val DEVPKEY_PciDevice_ParentSerialNumber: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2du
}

val DEVPKEY_PciDevice_SupportsDmwrOnEntireDeviceTree: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2eu
}

val DEVPKEY_PciDevice_IsTunneledDevice: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x2fu
}

val DEVPKEY_PciDevice_TeeIOSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x3ab22e31u, 0x8264u, 0x4b4eu, 0x9af5a8d2d8e33e62uL).place(fmtid.ptr)
    pid = 0x30u
}

const val WLAN_API_VERSION_1_0: UInt = 0x1u

const val WLAN_API_VERSION_2_0: UInt = 0x2u

const val WLAN_API_VERSION: UInt = 0x2u

const val WLAN_MAX_NAME_LENGTH: UInt = 0x100u

const val WLAN_PROFILE_GROUP_POLICY: UInt = 0x1u

const val WLAN_PROFILE_USER: UInt = 0x2u

const val WLAN_PROFILE_GET_PLAINTEXT_KEY: UInt = 0x4u

const val WLAN_PROFILE_CONNECTION_MODE_SET_BY_CLIENT: UInt = 0x10000u

const val WLAN_PROFILE_CONNECTION_MODE_AUTO: UInt = 0x20000u

const val DOT11_PSD_IE_MAX_DATA_SIZE: UInt = 0xf0u

const val DOT11_PSD_IE_MAX_ENTRY_NUMBER: UInt = 0x5u

const val WLAN_REASON_CODE_NETWORK_NOT_COMPATIBLE: UInt = 0x20001u

const val WLAN_REASON_CODE_PROFILE_NOT_COMPATIBLE: UInt = 0x20002u

const val WLAN_REASON_CODE_NO_AUTO_CONNECTION: UInt = 0x28001u

const val WLAN_REASON_CODE_NOT_VISIBLE: UInt = 0x28002u

const val WLAN_REASON_CODE_GP_DENIED: UInt = 0x28003u

const val WLAN_REASON_CODE_USER_DENIED: UInt = 0x28004u

const val WLAN_REASON_CODE_BSS_TYPE_NOT_ALLOWED: UInt = 0x28005u

const val WLAN_REASON_CODE_IN_FAILED_LIST: UInt = 0x28006u

const val WLAN_REASON_CODE_IN_BLOCKED_LIST: UInt = 0x28007u

const val WLAN_REASON_CODE_SSID_LIST_TOO_LONG: UInt = 0x28008u

const val WLAN_REASON_CODE_CONNECT_CALL_FAIL: UInt = 0x28009u

const val WLAN_REASON_CODE_SCAN_CALL_FAIL: UInt = 0x2800au

const val WLAN_REASON_CODE_NETWORK_NOT_AVAILABLE: UInt = 0x2800bu

const val WLAN_REASON_CODE_PROFILE_CHANGED_OR_DELETED: UInt = 0x2800cu

const val WLAN_REASON_CODE_KEY_MISMATCH: UInt = 0x2800du

const val WLAN_REASON_CODE_USER_NOT_RESPOND: UInt = 0x2800eu

const val WLAN_REASON_CODE_AP_PROFILE_NOT_ALLOWED_FOR_CLIENT: UInt = 0x2800fu

const val WLAN_REASON_CODE_AP_PROFILE_NOT_ALLOWED: UInt = 0x28010u

const val WLAN_REASON_CODE_HOTSPOT2_PROFILE_DENIED: UInt = 0x28011u

const val WLAN_REASON_CODE_INVALID_PROFILE_SCHEMA: UInt = 0x80001u

const val WLAN_REASON_CODE_PROFILE_MISSING: UInt = 0x80002u

const val WLAN_REASON_CODE_INVALID_PROFILE_NAME: UInt = 0x80003u

const val WLAN_REASON_CODE_INVALID_PROFILE_TYPE: UInt = 0x80004u

const val WLAN_REASON_CODE_INVALID_PHY_TYPE: UInt = 0x80005u

const val WLAN_REASON_CODE_MSM_SECURITY_MISSING: UInt = 0x80006u

const val WLAN_REASON_CODE_IHV_SECURITY_NOT_SUPPORTED: UInt = 0x80007u

const val WLAN_REASON_CODE_IHV_OUI_MISMATCH: UInt = 0x80008u

const val WLAN_REASON_CODE_IHV_OUI_MISSING: UInt = 0x80009u

const val WLAN_REASON_CODE_IHV_SETTINGS_MISSING: UInt = 0x8000au

const val WLAN_REASON_CODE_CONFLICT_SECURITY: UInt = 0x8000bu

const val WLAN_REASON_CODE_SECURITY_MISSING: UInt = 0x8000cu

const val WLAN_REASON_CODE_INVALID_BSS_TYPE: UInt = 0x8000du

const val WLAN_REASON_CODE_INVALID_ADHOC_CONNECTION_MODE: UInt = 0x8000eu

const val WLAN_REASON_CODE_NON_BROADCAST_SET_FOR_ADHOC: UInt = 0x8000fu

const val WLAN_REASON_CODE_AUTO_SWITCH_SET_FOR_ADHOC: UInt = 0x80010u

const val WLAN_REASON_CODE_AUTO_SWITCH_SET_FOR_MANUAL_CONNECTION: UInt = 0x80011u

const val WLAN_REASON_CODE_IHV_SECURITY_ONEX_MISSING: UInt = 0x80012u

const val WLAN_REASON_CODE_PROFILE_SSID_INVALID: UInt = 0x80013u

const val WLAN_REASON_CODE_TOO_MANY_SSID: UInt = 0x80014u

const val WLAN_REASON_CODE_IHV_CONNECTIVITY_NOT_SUPPORTED: UInt = 0x80015u

const val WLAN_REASON_CODE_BAD_MAX_NUMBER_OF_CLIENTS_FOR_AP: UInt = 0x80016u

const val WLAN_REASON_CODE_INVALID_CHANNEL: UInt = 0x80017u

const val WLAN_REASON_CODE_OPERATION_MODE_NOT_SUPPORTED: UInt = 0x80018u

const val WLAN_REASON_CODE_AUTO_AP_PROFILE_NOT_ALLOWED: UInt = 0x80019u

const val WLAN_REASON_CODE_AUTO_CONNECTION_NOT_ALLOWED: UInt = 0x8001au

const val WLAN_REASON_CODE_HOTSPOT2_PROFILE_NOT_ALLOWED: UInt = 0x8001bu

const val WLAN_REASON_CODE_UNSUPPORTED_SECURITY_SET_BY_OS: UInt = 0x30001u

const val WLAN_REASON_CODE_UNSUPPORTED_SECURITY_SET: UInt = 0x30002u

const val WLAN_REASON_CODE_BSS_TYPE_UNMATCH: UInt = 0x30003u

const val WLAN_REASON_CODE_PHY_TYPE_UNMATCH: UInt = 0x30004u

const val WLAN_REASON_CODE_DATARATE_UNMATCH: UInt = 0x30005u

const val WLAN_REASON_CODE_USER_CANCELLED: UInt = 0x38001u

const val WLAN_REASON_CODE_ASSOCIATION_FAILURE: UInt = 0x38002u

const val WLAN_REASON_CODE_ASSOCIATION_TIMEOUT: UInt = 0x38003u

const val WLAN_REASON_CODE_PRE_SECURITY_FAILURE: UInt = 0x38004u

const val WLAN_REASON_CODE_START_SECURITY_FAILURE: UInt = 0x38005u

const val WLAN_REASON_CODE_SECURITY_FAILURE: UInt = 0x38006u

const val WLAN_REASON_CODE_SECURITY_TIMEOUT: UInt = 0x38007u

const val WLAN_REASON_CODE_ROAMING_FAILURE: UInt = 0x38008u

const val WLAN_REASON_CODE_ROAMING_SECURITY_FAILURE: UInt = 0x38009u

const val WLAN_REASON_CODE_ADHOC_SECURITY_FAILURE: UInt = 0x3800au

const val WLAN_REASON_CODE_DRIVER_DISCONNECTED: UInt = 0x3800bu

const val WLAN_REASON_CODE_DRIVER_OPERATION_FAILURE: UInt = 0x3800cu

const val WLAN_REASON_CODE_IHV_NOT_AVAILABLE: UInt = 0x3800du

const val WLAN_REASON_CODE_IHV_NOT_RESPONDING: UInt = 0x3800eu

const val WLAN_REASON_CODE_DISCONNECT_TIMEOUT: UInt = 0x3800fu

const val WLAN_REASON_CODE_INTERNAL_FAILURE: UInt = 0x38010u

const val WLAN_REASON_CODE_UI_REQUEST_TIMEOUT: UInt = 0x38011u

const val WLAN_REASON_CODE_TOO_MANY_SECURITY_ATTEMPTS: UInt = 0x38012u

const val WLAN_REASON_CODE_AP_STARTING_FAILURE: UInt = 0x38013u

const val WLAN_REASON_CODE_NO_VISIBLE_AP: UInt = 0x38014u

const val WLAN_REASON_CODE_MSMSEC_MIN: UInt = 0x40000u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_KEY_INDEX: UInt = 0x40001u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_PSK_PRESENT: UInt = 0x40002u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_KEY_LENGTH: UInt = 0x40003u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_PSK_LENGTH: UInt = 0x40004u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_NO_AUTH_CIPHER_SPECIFIED: UInt = 0x40005u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_TOO_MANY_AUTH_CIPHER_SPECIFIED: UInt = 0x40006u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_DUPLICATE_AUTH_CIPHER: UInt = 0x40007u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_RAWDATA_INVALID: UInt = 0x40008u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_AUTH_CIPHER: UInt = 0x40009u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_ONEX_DISABLED: UInt = 0x4000au

const val WLAN_REASON_CODE_MSMSEC_PROFILE_ONEX_ENABLED: UInt = 0x4000bu

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_PMKCACHE_MODE: UInt = 0x4000cu

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_PMKCACHE_SIZE: UInt = 0x4000du

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_PMKCACHE_TTL: UInt = 0x4000eu

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_PREAUTH_MODE: UInt = 0x4000fu

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_PREAUTH_THROTTLE: UInt = 0x40010u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_PREAUTH_ONLY_ENABLED: UInt = 0x40011u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_NETWORK: UInt = 0x40012u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_NIC: UInt = 0x40013u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_PROFILE: UInt = 0x40014u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_DISCOVERY: UInt = 0x40015u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_PASSPHRASE_CHAR: UInt = 0x40016u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_KEYMATERIAL_CHAR: UInt = 0x40017u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_WRONG_KEYTYPE: UInt = 0x40018u

const val WLAN_REASON_CODE_MSMSEC_MIXED_CELL: UInt = 0x40019u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_AUTH_TIMERS_INVALID: UInt = 0x4001au

const val WLAN_REASON_CODE_MSMSEC_PROFILE_INVALID_GKEY_INTV: UInt = 0x4001bu

const val WLAN_REASON_CODE_MSMSEC_TRANSITION_NETWORK: UInt = 0x4001cu

const val WLAN_REASON_CODE_MSMSEC_PROFILE_KEY_UNMAPPED_CHAR: UInt = 0x4001du

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_PROFILE_AUTH: UInt = 0x4001eu

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_PROFILE_CIPHER: UInt = 0x4001fu

const val WLAN_REASON_CODE_MSMSEC_PROFILE_SAFE_MODE: UInt = 0x40020u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_PROFILE_SAFE_MODE_NIC: UInt = 0x40021u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_PROFILE_SAFE_MODE_NW: UInt = 0x40022u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_UNSUPPORTED_AUTH: UInt = 0x40023u

const val WLAN_REASON_CODE_MSMSEC_PROFILE_UNSUPPORTED_CIPHER: UInt = 0x40024u

const val WLAN_REASON_CODE_MSMSEC_CAPABILITY_MFP_NW_NIC: UInt = 0x40025u

const val WLAN_REASON_CODE_MSMSEC_UI_REQUEST_FAILURE: UInt = 0x48001u

const val WLAN_REASON_CODE_MSMSEC_AUTH_START_TIMEOUT: UInt = 0x48002u

const val WLAN_REASON_CODE_MSMSEC_AUTH_SUCCESS_TIMEOUT: UInt = 0x48003u

const val WLAN_REASON_CODE_MSMSEC_KEY_START_TIMEOUT: UInt = 0x48004u

const val WLAN_REASON_CODE_MSMSEC_KEY_SUCCESS_TIMEOUT: UInt = 0x48005u

const val WLAN_REASON_CODE_MSMSEC_M3_MISSING_KEY_DATA: UInt = 0x48006u

const val WLAN_REASON_CODE_MSMSEC_M3_MISSING_IE: UInt = 0x48007u

const val WLAN_REASON_CODE_MSMSEC_M3_MISSING_GRP_KEY: UInt = 0x48008u

const val WLAN_REASON_CODE_MSMSEC_PR_IE_MATCHING: UInt = 0x48009u

const val WLAN_REASON_CODE_MSMSEC_SEC_IE_MATCHING: UInt = 0x4800au

const val WLAN_REASON_CODE_MSMSEC_NO_PAIRWISE_KEY: UInt = 0x4800bu

const val WLAN_REASON_CODE_MSMSEC_G1_MISSING_KEY_DATA: UInt = 0x4800cu

const val WLAN_REASON_CODE_MSMSEC_G1_MISSING_GRP_KEY: UInt = 0x4800du

const val WLAN_REASON_CODE_MSMSEC_PEER_INDICATED_INSECURE: UInt = 0x4800eu

const val WLAN_REASON_CODE_MSMSEC_NO_AUTHENTICATOR: UInt = 0x4800fu

const val WLAN_REASON_CODE_MSMSEC_NIC_FAILURE: UInt = 0x48010u

const val WLAN_REASON_CODE_MSMSEC_CANCELLED: UInt = 0x48011u

const val WLAN_REASON_CODE_MSMSEC_KEY_FORMAT: UInt = 0x48012u

const val WLAN_REASON_CODE_MSMSEC_DOWNGRADE_DETECTED: UInt = 0x48013u

const val WLAN_REASON_CODE_MSMSEC_PSK_MISMATCH_SUSPECTED: UInt = 0x48014u

const val WLAN_REASON_CODE_MSMSEC_FORCED_FAILURE: UInt = 0x48015u

const val WLAN_REASON_CODE_MSMSEC_M3_TOO_MANY_RSNIE: UInt = 0x48016u

const val WLAN_REASON_CODE_MSMSEC_M2_MISSING_KEY_DATA: UInt = 0x48017u

const val WLAN_REASON_CODE_MSMSEC_M2_MISSING_IE: UInt = 0x48018u

const val WLAN_REASON_CODE_MSMSEC_AUTH_WCN_COMPLETED: UInt = 0x48019u

const val WLAN_REASON_CODE_MSMSEC_M3_MISSING_MGMT_GRP_KEY: UInt = 0x4801au

const val WLAN_REASON_CODE_MSMSEC_G1_MISSING_MGMT_GRP_KEY: UInt = 0x4801bu

const val WLAN_REASON_CODE_MSMSEC_MAX: UInt = 0x4ffffu

const val WLAN_AVAILABLE_NETWORK_CONNECTED: UInt = 0x1u

const val WLAN_AVAILABLE_NETWORK_HAS_PROFILE: UInt = 0x2u

const val WLAN_AVAILABLE_NETWORK_CONSOLE_USER_PROFILE: UInt = 0x4u

const val WLAN_AVAILABLE_NETWORK_INTERWORKING_SUPPORTED: UInt = 0x8u

const val WLAN_AVAILABLE_NETWORK_HOTSPOT2_ENABLED: UInt = 0x10u

const val WLAN_AVAILABLE_NETWORK_ANQP_SUPPORTED: UInt = 0x20u

const val WLAN_AVAILABLE_NETWORK_HOTSPOT2_DOMAIN: UInt = 0x40u

const val WLAN_AVAILABLE_NETWORK_HOTSPOT2_ROAMING: UInt = 0x80u

const val WLAN_AVAILABLE_NETWORK_AUTO_CONNECT_FAILED: UInt = 0x100u

const val WLAN_AVAILABLE_NETWORK_INCLUDE_ALL_ADHOC_PROFILES: UInt = 0x1u

const val WLAN_AVAILABLE_NETWORK_INCLUDE_ALL_MANUAL_HIDDEN_PROFILES: UInt = 0x2u

const val WLAN_MAX_PHY_TYPE_NUMBER: UInt = 0x8u

const val WLAN_MAX_PHY_INDEX: UInt = 0x40u

const val WLAN_CONNECTION_HIDDEN_NETWORK: UInt = 0x1u

const val WLAN_CONNECTION_ADHOC_JOIN_ONLY: UInt = 0x2u

const val WLAN_CONNECTION_IGNORE_PRIVACY_BIT: UInt = 0x4u

const val WLAN_CONNECTION_EAPOL_PASSTHROUGH: UInt = 0x8u

const val WLAN_CONNECTION_PERSIST_DISCOVERY_PROFILE: UInt = 0x10u

const val WLAN_CONNECTION_PERSIST_DISCOVERY_PROFILE_CONNECTION_MODE_AUTO: UInt = 0x20u

const val WLAN_CONNECTION_PERSIST_DISCOVERY_PROFILE_OVERWRITE_EXISTING: UInt = 0x40u

const val WFD_API_VERSION_1_0: UInt = 0x1u

const val WFD_API_VERSION: UInt = 0x1u

const val WLAN_UI_API_VERSION: UInt = 0x1u

const val WLAN_UI_API_INITIAL_VERSION: UInt = 0x1u

val GUID_DEVINTERFACE_WIFIDIRECT_DEVICE: CValue<GUID> get() = guidOf(0x439b20afu, 0x8955u, 0x405bu, 0x99f0a62af0c68d43uL)

val GUID_AEPSERVICE_WIFIDIRECT_DEVICE: CValue<GUID> get() = guidOf(0xcc29827cu, 0x9cafu, 0x4928u, 0x99a918f7c2381389uL)

val GUID_DEVINTERFACE_ASP_INFRA_DEVICE: CValue<GUID> get() = guidOf(0xff823995u, 0x7a72u, 0x4c80u, 0x8757c67ee13d1a49uL)

val DEVPKEY_WiFiDirect_DeviceAddress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_WiFiDirect_InterfaceAddress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_WiFiDirect_InterfaceGuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_WiFiDirect_GroupId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_WiFiDirect_IsConnected: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_WiFiDirect_IsVisible: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_WiFiDirect_IsLegacyDevice: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_WiFiDirect_MiracastVersion: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_WiFiDirect_IsMiracastLCPSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_WiFiDirect_Services: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_WiFiDirect_SupportedChannelList: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_WiFiDirect_InformationElements: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_WiFiDirect_DeviceAddressCopy: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0xdu
}

val DEVPKEY_WiFiDirect_IsRecentlyAssociated: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_WiFiDirect_Service_Aeps: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_WiFiDirect_NoMiracastAutoProject: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x10u
}

val DEVPKEY_InfraCast_Supported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_InfraCast_StreamSecuritySupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_InfraCast_AccessPointBssid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_InfraCast_SinkHostName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x14u
}

val DEVPKEY_InfraCast_ChallengeAep: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x15u
}

val DEVPKEY_WiFiDirect_IsDMGCapable: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x16u
}

val DEVPKEY_InfraCast_DevnodeAep: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x17u
}

val DEVPKEY_WiFiDirect_FoundWsbService: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x18u
}

val DEVPKEY_InfraCast_HostName_ResolutionMode: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x19u
}

val DEVPKEY_InfraCast_SinkIpAddress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1au
}

val DEVPKEY_WiFiDirect_TransientAssociation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1bu
}

val DEVPKEY_WiFiDirect_LinkQuality: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1cu
}

val DEVPKEY_InfraCast_PinSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1du
}

val DEVPKEY_InfraCast_RtspTcpConnectionParametersSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1eu
}

val DEVPKEY_WiFiDirect_Miracast_SessionMgmtControlPort: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x1fu
}

val DEVPKEY_WiFiDirect_RtspTcpConnectionParametersSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr)
    pid = 0x20u
}

val DEVPKEY_WiFiDirectServices_ServiceAddress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_WiFiDirectServices_ServiceName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_WiFiDirectServices_ServiceInformation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_WiFiDirectServices_AdvertisementId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_WiFiDirectServices_ServiceConfigMethods: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_WiFiDirectServices_RequestServiceInformation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_WiFi_InterfaceGuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xef1167ebu, 0xcbfcu, 0x4341u, 0xa568a7c91a68982cuL).place(fmtid.ptr)
    pid = 0x2u
}

const val DOT11EXT_PSK_MAX_LENGTH: UInt = 0x40u

const val WDIAG_IHV_WLAN_ID_FLAG_SECURITY_ENABLED: UInt = 0x1u

const val IHV_VERSION_FUNCTION_NAME: String = "Dot11ExtIhvGetVersionInfo"

const val IHV_INIT_FUNCTION_NAME: String = "Dot11ExtIhvInitService"

const val IHV_INIT_VS_FUNCTION_NAME: String = "Dot11ExtIhvInitVirtualStation"

const val MS_MAX_PROFILE_NAME_LENGTH: UInt = 0x100u

const val MS_PROFILE_GROUP_POLICY: UInt = 0x1u

const val MS_PROFILE_USER: UInt = 0x2u

fun WlanOpenHandle(dwClientVersion: UInt, pReserved: CPointer<*>?, pdwNegotiatedVersion: CPointer<*>?, phClientHandle: CPointer<*>?): UInt = proc(procs, 0, "wlanapi.dll", "WlanOpenHandle").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwClientVersion.toInt(), address(pReserved), address(pdwNegotiatedVersion), address(phClientHandle)).toUInt()

fun WlanOpenHandle(dwClientVersion: UInt, pReserved: CValuesRef<*>?, pdwNegotiatedVersion: CValuesRef<*>?, phClientHandle: CValuesRef<*>?): UInt = memScoped { WlanOpenHandle(dwClientVersion, pReserved?.getPointer(this), pdwNegotiatedVersion?.getPointer(this), phClientHandle?.getPointer(this)) }

fun WlanCloseHandle(hClientHandle: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 1, "wlanapi.dll", "WlanCloseHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hClientHandle), address(pReserved)).toUInt()

fun WlanCloseHandle(hClientHandle: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanCloseHandle(hClientHandle?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanEnumInterfaces(hClientHandle: CPointer<*>?, pReserved: CPointer<*>?, ppInterfaceList: CPointer<*>?): UInt = proc(procs, 2, "wlanapi.dll", "WlanEnumInterfaces").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pReserved), address(ppInterfaceList)).toUInt()

fun WlanEnumInterfaces(hClientHandle: CValuesRef<*>?, pReserved: CValuesRef<*>?, ppInterfaceList: CValuesRef<*>?): UInt = memScoped { WlanEnumInterfaces(hClientHandle?.getPointer(this), pReserved?.getPointer(this), ppInterfaceList?.getPointer(this)) }

fun WlanSetAutoConfigParameter(hClientHandle: CPointer<*>?, OpCode: Int, dwDataSize: UInt, pData: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 3, "wlanapi.dll", "WlanSetAutoConfigParameter").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hClientHandle), OpCode, dwDataSize.toInt(), address(pData), address(pReserved)).toUInt()

fun WlanSetAutoConfigParameter(hClientHandle: CValuesRef<*>?, OpCode: Int, dwDataSize: UInt, pData: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetAutoConfigParameter(hClientHandle?.getPointer(this), OpCode, dwDataSize, pData?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanQueryAutoConfigParameter(hClientHandle: CPointer<*>?, OpCode: Int, pReserved: CPointer<*>?, pdwDataSize: CPointer<*>?, ppData: CPointer<*>?, pWlanOpcodeValueType: CPointer<*>?): UInt = proc(procs, 4, "wlanapi.dll", "WlanQueryAutoConfigParameter").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), OpCode, address(pReserved), address(pdwDataSize), address(ppData), address(pWlanOpcodeValueType)).toUInt()

fun WlanQueryAutoConfigParameter(hClientHandle: CValuesRef<*>?, OpCode: Int, pReserved: CValuesRef<*>?, pdwDataSize: CValuesRef<*>?, ppData: CValuesRef<*>?, pWlanOpcodeValueType: CValuesRef<*>?): UInt = memScoped { WlanQueryAutoConfigParameter(hClientHandle?.getPointer(this), OpCode, pReserved?.getPointer(this), pdwDataSize?.getPointer(this), ppData?.getPointer(this), pWlanOpcodeValueType?.getPointer(this)) }

fun WlanGetInterfaceCapability(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pReserved: CPointer<*>?, ppCapability: CPointer<*>?): UInt = proc(procs, 5, "wlanapi.dll", "WlanGetInterfaceCapability").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pReserved), address(ppCapability)).toUInt()

fun WlanGetInterfaceCapability(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pReserved: CValuesRef<*>?, ppCapability: CValuesRef<*>?): UInt = memScoped { WlanGetInterfaceCapability(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pReserved?.getPointer(this), ppCapability?.getPointer(this)) }

fun WlanSetInterface(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, OpCode: Int, dwDataSize: UInt, pData: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 6, "wlanapi.dll", "WlanSetInterface").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), OpCode, dwDataSize.toInt(), address(pData), address(pReserved)).toUInt()

fun WlanSetInterface(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, OpCode: Int, dwDataSize: UInt, pData: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetInterface(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), OpCode, dwDataSize, pData?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanQueryInterface(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, OpCode: Int, pReserved: CPointer<*>?, pdwDataSize: CPointer<*>?, ppData: CPointer<*>?, pWlanOpcodeValueType: CPointer<*>?): UInt = proc(procs, 7, "wlanapi.dll", "WlanQueryInterface").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), OpCode, address(pReserved), address(pdwDataSize), address(ppData), address(pWlanOpcodeValueType)).toUInt()

fun WlanQueryInterface(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, OpCode: Int, pReserved: CValuesRef<*>?, pdwDataSize: CValuesRef<*>?, ppData: CValuesRef<*>?, pWlanOpcodeValueType: CValuesRef<*>?): UInt = memScoped { WlanQueryInterface(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), OpCode, pReserved?.getPointer(this), pdwDataSize?.getPointer(this), ppData?.getPointer(this), pWlanOpcodeValueType?.getPointer(this)) }

fun WlanIhvControl(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, Type: Int, dwInBufferSize: UInt, pInBuffer: CPointer<*>?, dwOutBufferSize: UInt, pOutBuffer: CPointer<*>?, pdwBytesReturned: CPointer<*>?): UInt = proc(procs, 8, "wlanapi.dll", "WlanIhvControl").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), Type, dwInBufferSize.toInt(), address(pInBuffer), dwOutBufferSize.toInt(), address(pOutBuffer), address(pdwBytesReturned)).toUInt()

fun WlanIhvControl(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, Type: Int, dwInBufferSize: UInt, pInBuffer: CValuesRef<*>?, dwOutBufferSize: UInt, pOutBuffer: CValuesRef<*>?, pdwBytesReturned: CValuesRef<*>?): UInt = memScoped { WlanIhvControl(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), Type, dwInBufferSize, pInBuffer?.getPointer(this), dwOutBufferSize, pOutBuffer?.getPointer(this), pdwBytesReturned?.getPointer(this)) }

fun WlanScan(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pDot11Ssid: CPointer<*>?, pIeData: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 9, "wlanapi.dll", "WlanScan").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pDot11Ssid), address(pIeData), address(pReserved)).toUInt()

fun WlanScan(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pDot11Ssid: CValuesRef<*>?, pIeData: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanScan(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pDot11Ssid?.getPointer(this), pIeData?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanGetAvailableNetworkList(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, dwFlags: UInt, pReserved: CPointer<*>?, ppAvailableNetworkList: CPointer<*>?): UInt = proc(procs, 10, "wlanapi.dll", "WlanGetAvailableNetworkList").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), dwFlags.toInt(), address(pReserved), address(ppAvailableNetworkList)).toUInt()

fun WlanGetAvailableNetworkList(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, dwFlags: UInt, pReserved: CValuesRef<*>?, ppAvailableNetworkList: CValuesRef<*>?): UInt = memScoped { WlanGetAvailableNetworkList(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), dwFlags, pReserved?.getPointer(this), ppAvailableNetworkList?.getPointer(this)) }

fun WlanGetAvailableNetworkList2(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, dwFlags: UInt, pReserved: CPointer<*>?, ppAvailableNetworkList: CPointer<*>?): UInt = proc(procs, 11, "wlanapi.dll", "WlanGetAvailableNetworkList2").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), dwFlags.toInt(), address(pReserved), address(ppAvailableNetworkList)).toUInt()

fun WlanGetAvailableNetworkList2(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, dwFlags: UInt, pReserved: CValuesRef<*>?, ppAvailableNetworkList: CValuesRef<*>?): UInt = memScoped { WlanGetAvailableNetworkList2(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), dwFlags, pReserved?.getPointer(this), ppAvailableNetworkList?.getPointer(this)) }

fun WlanGetNetworkBssList(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pDot11Ssid: CPointer<*>?, dot11BssType: Int, bSecurityEnabled: Int, pReserved: CPointer<*>?, ppWlanBssList: CPointer<*>?): UInt = proc(procs, 12, "wlanapi.dll", "WlanGetNetworkBssList").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pDot11Ssid), dot11BssType, bSecurityEnabled, address(pReserved), address(ppWlanBssList)).toUInt()

fun WlanGetNetworkBssList(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pDot11Ssid: CValuesRef<*>?, dot11BssType: Int, bSecurityEnabled: Int, pReserved: CValuesRef<*>?, ppWlanBssList: CValuesRef<*>?): UInt = memScoped { WlanGetNetworkBssList(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pDot11Ssid?.getPointer(this), dot11BssType, bSecurityEnabled, pReserved?.getPointer(this), ppWlanBssList?.getPointer(this)) }

fun WlanConnect(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pConnectionParameters: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 13, "wlanapi.dll", "WlanConnect").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pConnectionParameters), address(pReserved)).toUInt()

fun WlanConnect(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pConnectionParameters: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanConnect(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pConnectionParameters?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanConnect2(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pConnectionParameters: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 14, "wlanapi.dll", "WlanConnect2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pConnectionParameters), address(pReserved)).toUInt()

fun WlanConnect2(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pConnectionParameters: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanConnect2(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pConnectionParameters?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanDisconnect(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 15, "wlanapi.dll", "WlanDisconnect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pReserved)).toUInt()

fun WlanDisconnect(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanDisconnect(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanRegisterNotification(hClientHandle: CPointer<*>?, dwNotifSource: UInt, bIgnoreDuplicate: Int, funcCallback: CPointer<*>?, pCallbackContext: CPointer<*>?, pReserved: CPointer<*>?, pdwPrevNotifSource: CPointer<*>?): UInt = proc(procs, 16, "wlanapi.dll", "WlanRegisterNotification").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), dwNotifSource.toInt(), bIgnoreDuplicate, address(funcCallback), address(pCallbackContext), address(pReserved), address(pdwPrevNotifSource)).toUInt()

fun WlanRegisterNotification(hClientHandle: CValuesRef<*>?, dwNotifSource: UInt, bIgnoreDuplicate: Int, funcCallback: CValuesRef<*>?, pCallbackContext: CValuesRef<*>?, pReserved: CValuesRef<*>?, pdwPrevNotifSource: CValuesRef<*>?): UInt = memScoped { WlanRegisterNotification(hClientHandle?.getPointer(this), dwNotifSource, bIgnoreDuplicate, funcCallback?.getPointer(this), pCallbackContext?.getPointer(this), pReserved?.getPointer(this), pdwPrevNotifSource?.getPointer(this)) }

fun WlanGetProfile(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, pReserved: CPointer<*>?, pstrProfileXml: CPointer<*>?, pdwFlags: CPointer<*>?, pdwGrantedAccess: CPointer<*>?): UInt = proc(procs, 17, "wlanapi.dll", "WlanGetProfile").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), address(pReserved), address(pstrProfileXml), address(pdwFlags), address(pdwGrantedAccess)).toUInt()

fun WlanGetProfile(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, pReserved: CValuesRef<*>?, pstrProfileXml: CValuesRef<*>?, pdwFlags: CValuesRef<*>?, pdwGrantedAccess: CValuesRef<*>?): UInt = memScoped { WlanGetProfile(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), pReserved?.getPointer(this), pstrProfileXml?.getPointer(this), pdwFlags?.getPointer(this), pdwGrantedAccess?.getPointer(this)) }

fun WlanSetProfileEapUserData(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, eapType: CValue<windows.win32.security.extensibleauthenticationprotocol.EAP_METHOD_TYPE>, dwFlags: UInt, dwEapUserDataSize: UInt, pbEapUserData: CPointer<*>?, pReserved: CPointer<*>?): UInt = memScoped { proc(procs, 18, "wlanapi.dll", "WlanSetProfileEapUserData").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), byValue(eapType.getPointer(this), sizeOf<windows.win32.security.extensibleauthenticationprotocol.EAP_METHOD_TYPE>()), dwFlags.toInt(), dwEapUserDataSize.toInt(), address(pbEapUserData), address(pReserved)).toUInt() }

fun WlanSetProfileEapUserData(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, eapType: CValue<windows.win32.security.extensibleauthenticationprotocol.EAP_METHOD_TYPE>, dwFlags: UInt, dwEapUserDataSize: UInt, pbEapUserData: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetProfileEapUserData(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), eapType, dwFlags, dwEapUserDataSize, pbEapUserData?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanSetProfileEapXmlUserData(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, dwFlags: UInt, strEapXmlUserData: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 19, "wlanapi.dll", "WlanSetProfileEapXmlUserData").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), dwFlags.toInt(), address(strEapXmlUserData), address(pReserved)).toUInt()

fun WlanSetProfileEapXmlUserData(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, dwFlags: UInt, strEapXmlUserData: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetProfileEapXmlUserData(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), dwFlags, strEapXmlUserData?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanSetProfile(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, dwFlags: UInt, strProfileXml: CPointer<*>?, strAllUserProfileSecurity: CPointer<*>?, bOverwrite: Int, pReserved: CPointer<*>?, pdwReasonCode: CPointer<*>?): UInt = proc(procs, 20, "wlanapi.dll", "WlanSetProfile").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), dwFlags.toInt(), address(strProfileXml), address(strAllUserProfileSecurity), bOverwrite, address(pReserved), address(pdwReasonCode)).toUInt()

fun WlanSetProfile(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, dwFlags: UInt, strProfileXml: CValuesRef<*>?, strAllUserProfileSecurity: CValuesRef<*>?, bOverwrite: Int, pReserved: CValuesRef<*>?, pdwReasonCode: CValuesRef<*>?): UInt = memScoped { WlanSetProfile(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), dwFlags, strProfileXml?.getPointer(this), strAllUserProfileSecurity?.getPointer(this), bOverwrite, pReserved?.getPointer(this), pdwReasonCode?.getPointer(this)) }

fun WlanDeleteProfile(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 21, "wlanapi.dll", "WlanDeleteProfile").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), address(pReserved)).toUInt()

fun WlanDeleteProfile(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanDeleteProfile(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanRenameProfile(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strOldProfileName: CPointer<*>?, strNewProfileName: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 22, "wlanapi.dll", "WlanRenameProfile").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strOldProfileName), address(strNewProfileName), address(pReserved)).toUInt()

fun WlanRenameProfile(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strOldProfileName: CValuesRef<*>?, strNewProfileName: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanRenameProfile(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strOldProfileName?.getPointer(this), strNewProfileName?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanGetProfileList(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pReserved: CPointer<*>?, ppProfileList: CPointer<*>?): UInt = proc(procs, 23, "wlanapi.dll", "WlanGetProfileList").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pReserved), address(ppProfileList)).toUInt()

fun WlanGetProfileList(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pReserved: CValuesRef<*>?, ppProfileList: CValuesRef<*>?): UInt = memScoped { WlanGetProfileList(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pReserved?.getPointer(this), ppProfileList?.getPointer(this)) }

fun WlanSetProfileList(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, dwItems: UInt, strProfileNames: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 24, "wlanapi.dll", "WlanSetProfileList").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), dwItems.toInt(), address(strProfileNames), address(pReserved)).toUInt()

fun WlanSetProfileList(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, dwItems: UInt, strProfileNames: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetProfileList(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), dwItems, strProfileNames?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanSetProfilePosition(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, dwPosition: UInt, pReserved: CPointer<*>?): UInt = proc(procs, 25, "wlanapi.dll", "WlanSetProfilePosition").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), dwPosition.toInt(), address(pReserved)).toUInt()

fun WlanSetProfilePosition(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, dwPosition: UInt, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetProfilePosition(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), dwPosition, pReserved?.getPointer(this)) }

fun WlanSetProfileCustomUserData(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, dwDataSize: UInt, pData: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 26, "wlanapi.dll", "WlanSetProfileCustomUserData").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), dwDataSize.toInt(), address(pData), address(pReserved)).toUInt()

fun WlanSetProfileCustomUserData(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, dwDataSize: UInt, pData: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetProfileCustomUserData(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), dwDataSize, pData?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanGetProfileCustomUserData(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, pReserved: CPointer<*>?, pdwDataSize: CPointer<*>?, ppData: CPointer<*>?): UInt = proc(procs, 27, "wlanapi.dll", "WlanGetProfileCustomUserData").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), address(pReserved), address(pdwDataSize), address(ppData)).toUInt()

fun WlanGetProfileCustomUserData(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, pReserved: CValuesRef<*>?, pdwDataSize: CValuesRef<*>?, ppData: CValuesRef<*>?): UInt = memScoped { WlanGetProfileCustomUserData(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), pReserved?.getPointer(this), pdwDataSize?.getPointer(this), ppData?.getPointer(this)) }

fun WlanSetFilterList(hClientHandle: CPointer<*>?, wlanFilterListType: Int, pNetworkList: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 28, "wlanapi.dll", "WlanSetFilterList").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), wlanFilterListType, address(pNetworkList), address(pReserved)).toUInt()

fun WlanSetFilterList(hClientHandle: CValuesRef<*>?, wlanFilterListType: Int, pNetworkList: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetFilterList(hClientHandle?.getPointer(this), wlanFilterListType, pNetworkList?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanGetFilterList(hClientHandle: CPointer<*>?, wlanFilterListType: Int, pReserved: CPointer<*>?, ppNetworkList: CPointer<*>?): UInt = proc(procs, 29, "wlanapi.dll", "WlanGetFilterList").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), wlanFilterListType, address(pReserved), address(ppNetworkList)).toUInt()

fun WlanGetFilterList(hClientHandle: CValuesRef<*>?, wlanFilterListType: Int, pReserved: CValuesRef<*>?, ppNetworkList: CValuesRef<*>?): UInt = memScoped { WlanGetFilterList(hClientHandle?.getPointer(this), wlanFilterListType, pReserved?.getPointer(this), ppNetworkList?.getPointer(this)) }

fun WlanSetPsdIEDataList(hClientHandle: CPointer<*>?, strFormat: CPointer<*>?, pPsdIEDataList: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 30, "wlanapi.dll", "WlanSetPsdIEDataList").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(strFormat), address(pPsdIEDataList), address(pReserved)).toUInt()

fun WlanSetPsdIEDataList(hClientHandle: CValuesRef<*>?, strFormat: CValuesRef<*>?, pPsdIEDataList: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSetPsdIEDataList(hClientHandle?.getPointer(this), strFormat?.getPointer(this), pPsdIEDataList?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanSaveTemporaryProfile(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, strProfileName: CPointer<*>?, strAllUserProfileSecurity: CPointer<*>?, dwFlags: UInt, bOverWrite: Int, pReserved: CPointer<*>?): UInt = proc(procs, 31, "wlanapi.dll", "WlanSaveTemporaryProfile").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(strProfileName), address(strAllUserProfileSecurity), dwFlags.toInt(), bOverWrite, address(pReserved)).toUInt()

fun WlanSaveTemporaryProfile(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, strProfileName: CValuesRef<*>?, strAllUserProfileSecurity: CValuesRef<*>?, dwFlags: UInt, bOverWrite: Int, pReserved: CValuesRef<*>?): UInt = memScoped { WlanSaveTemporaryProfile(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), strProfileName?.getPointer(this), strAllUserProfileSecurity?.getPointer(this), dwFlags, bOverWrite, pReserved?.getPointer(this)) }

fun WlanDeviceServiceCommand(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, pDeviceServiceGuid: CPointer<*>?, dwOpCode: UInt, dwInBufferSize: UInt, pInBuffer: CPointer<*>?, dwOutBufferSize: UInt, pOutBuffer: CPointer<*>?, pdwBytesReturned: CPointer<*>?): UInt = proc(procs, 32, "wlanapi.dll", "WlanDeviceServiceCommand").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(pDeviceServiceGuid), dwOpCode.toInt(), dwInBufferSize.toInt(), address(pInBuffer), dwOutBufferSize.toInt(), address(pOutBuffer), address(pdwBytesReturned)).toUInt()

fun WlanDeviceServiceCommand(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, pDeviceServiceGuid: CValuesRef<*>?, dwOpCode: UInt, dwInBufferSize: UInt, pInBuffer: CValuesRef<*>?, dwOutBufferSize: UInt, pOutBuffer: CValuesRef<*>?, pdwBytesReturned: CValuesRef<*>?): UInt = memScoped { WlanDeviceServiceCommand(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), pDeviceServiceGuid?.getPointer(this), dwOpCode, dwInBufferSize, pInBuffer?.getPointer(this), dwOutBufferSize, pOutBuffer?.getPointer(this), pdwBytesReturned?.getPointer(this)) }

fun WlanGetSupportedDeviceServices(hClientHandle: CPointer<*>?, pInterfaceGuid: CPointer<*>?, ppDevSvcGuidList: CPointer<*>?): UInt = proc(procs, 33, "wlanapi.dll", "WlanGetSupportedDeviceServices").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pInterfaceGuid), address(ppDevSvcGuidList)).toUInt()

fun WlanGetSupportedDeviceServices(hClientHandle: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, ppDevSvcGuidList: CValuesRef<*>?): UInt = memScoped { WlanGetSupportedDeviceServices(hClientHandle?.getPointer(this), pInterfaceGuid?.getPointer(this), ppDevSvcGuidList?.getPointer(this)) }

fun WlanRegisterDeviceServiceNotification(hClientHandle: CPointer<*>?, pDevSvcGuidList: CPointer<*>?): UInt = proc(procs, 34, "wlanapi.dll", "WlanRegisterDeviceServiceNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hClientHandle), address(pDevSvcGuidList)).toUInt()

fun WlanRegisterDeviceServiceNotification(hClientHandle: CValuesRef<*>?, pDevSvcGuidList: CValuesRef<*>?): UInt = memScoped { WlanRegisterDeviceServiceNotification(hClientHandle?.getPointer(this), pDevSvcGuidList?.getPointer(this)) }

fun WlanExtractPsdIEDataList(hClientHandle: CPointer<*>?, dwIeDataSize: UInt, pRawIeData: CPointer<*>?, strFormat: CPointer<*>?, pReserved: CPointer<*>?, ppPsdIEDataList: CPointer<*>?): UInt = proc(procs, 35, "wlanapi.dll", "WlanExtractPsdIEDataList").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), dwIeDataSize.toInt(), address(pRawIeData), address(strFormat), address(pReserved), address(ppPsdIEDataList)).toUInt()

fun WlanExtractPsdIEDataList(hClientHandle: CValuesRef<*>?, dwIeDataSize: UInt, pRawIeData: CValuesRef<*>?, strFormat: CValuesRef<*>?, pReserved: CValuesRef<*>?, ppPsdIEDataList: CValuesRef<*>?): UInt = memScoped { WlanExtractPsdIEDataList(hClientHandle?.getPointer(this), dwIeDataSize, pRawIeData?.getPointer(this), strFormat?.getPointer(this), pReserved?.getPointer(this), ppPsdIEDataList?.getPointer(this)) }

fun WlanReasonCodeToString(dwReasonCode: UInt, dwBufferSize: UInt, pStringBuffer: CPointer<*>?, pReserved: CPointer<*>?): UInt = proc(procs, 36, "wlanapi.dll", "WlanReasonCodeToString").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwReasonCode.toInt(), dwBufferSize.toInt(), address(pStringBuffer), address(pReserved)).toUInt()

fun WlanReasonCodeToString(dwReasonCode: UInt, dwBufferSize: UInt, pStringBuffer: CValuesRef<*>?, pReserved: CValuesRef<*>?): UInt = memScoped { WlanReasonCodeToString(dwReasonCode, dwBufferSize, pStringBuffer?.getPointer(this), pReserved?.getPointer(this)) }

fun WlanAllocateMemory(dwMemorySize: UInt): COpaquePointer? = proc(procs, 37, "wlanapi.dll", "WlanAllocateMemory").toCPointer<CFunction<(Int) -> Long>>()!!(dwMemorySize.toInt()).toCPointer<COpaque>()

fun WlanFreeMemory(pMemory: CPointer<*>?): Unit = proc(procs, 38, "wlanapi.dll", "WlanFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMemory))

fun WlanFreeMemory(pMemory: CValuesRef<*>?): Unit = memScoped { WlanFreeMemory(pMemory?.getPointer(this)) }

fun WlanSetSecuritySettings(hClientHandle: CPointer<*>?, SecurableObject: Int, strModifiedSDDL: CPointer<*>?): UInt = proc(procs, 39, "wlanapi.dll", "WlanSetSecuritySettings").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hClientHandle), SecurableObject, address(strModifiedSDDL)).toUInt()

fun WlanSetSecuritySettings(hClientHandle: CValuesRef<*>?, SecurableObject: Int, strModifiedSDDL: CValuesRef<*>?): UInt = memScoped { WlanSetSecuritySettings(hClientHandle?.getPointer(this), SecurableObject, strModifiedSDDL?.getPointer(this)) }

fun WlanGetSecuritySettings(hClientHandle: CPointer<*>?, SecurableObject: Int, pValueType: CPointer<*>?, pstrCurrentSDDL: CPointer<*>?, pdwGrantedAccess: CPointer<*>?): UInt = proc(procs, 40, "wlanapi.dll", "WlanGetSecuritySettings").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hClientHandle), SecurableObject, address(pValueType), address(pstrCurrentSDDL), address(pdwGrantedAccess)).toUInt()

fun WlanGetSecuritySettings(hClientHandle: CValuesRef<*>?, SecurableObject: Int, pValueType: CValuesRef<*>?, pstrCurrentSDDL: CValuesRef<*>?, pdwGrantedAccess: CValuesRef<*>?): UInt = memScoped { WlanGetSecuritySettings(hClientHandle?.getPointer(this), SecurableObject, pValueType?.getPointer(this), pstrCurrentSDDL?.getPointer(this), pdwGrantedAccess?.getPointer(this)) }

fun WlanUIEditProfile(dwClientVersion: UInt, wstrProfileName: CPointer<*>?, pInterfaceGuid: CPointer<*>?, hWnd: CPointer<*>?, wlStartPage: Int, pReserved: CPointer<*>?, pWlanReasonCode: CPointer<*>?): UInt = proc(procs, 41, "wlanui.dll", "WlanUIEditProfile").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(dwClientVersion.toInt(), address(wstrProfileName), address(pInterfaceGuid), address(hWnd), wlStartPage, address(pReserved), address(pWlanReasonCode)).toUInt()

fun WlanUIEditProfile(dwClientVersion: UInt, wstrProfileName: CValuesRef<*>?, pInterfaceGuid: CValuesRef<*>?, hWnd: CValuesRef<*>?, wlStartPage: Int, pReserved: CValuesRef<*>?, pWlanReasonCode: CValuesRef<*>?): UInt = memScoped { WlanUIEditProfile(dwClientVersion, wstrProfileName?.getPointer(this), pInterfaceGuid?.getPointer(this), hWnd?.getPointer(this), wlStartPage, pReserved?.getPointer(this), pWlanReasonCode?.getPointer(this)) }

fun WlanHostedNetworkStartUsing(hClientHandle: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 42, "wlanapi.dll", "WlanHostedNetworkStartUsing").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkStartUsing(hClientHandle: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkStartUsing(hClientHandle?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkStopUsing(hClientHandle: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 43, "wlanapi.dll", "WlanHostedNetworkStopUsing").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkStopUsing(hClientHandle: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkStopUsing(hClientHandle?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkForceStart(hClientHandle: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 44, "wlanapi.dll", "WlanHostedNetworkForceStart").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkForceStart(hClientHandle: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkForceStart(hClientHandle?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkForceStop(hClientHandle: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 45, "wlanapi.dll", "WlanHostedNetworkForceStop").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkForceStop(hClientHandle: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkForceStop(hClientHandle?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkQueryProperty(hClientHandle: CPointer<*>?, OpCode: Int, pdwDataSize: CPointer<*>?, ppvData: CPointer<*>?, pWlanOpcodeValueType: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 46, "wlanapi.dll", "WlanHostedNetworkQueryProperty").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), OpCode, address(pdwDataSize), address(ppvData), address(pWlanOpcodeValueType), address(pvReserved)).toUInt()

fun WlanHostedNetworkQueryProperty(hClientHandle: CValuesRef<*>?, OpCode: Int, pdwDataSize: CValuesRef<*>?, ppvData: CValuesRef<*>?, pWlanOpcodeValueType: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkQueryProperty(hClientHandle?.getPointer(this), OpCode, pdwDataSize?.getPointer(this), ppvData?.getPointer(this), pWlanOpcodeValueType?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkSetProperty(hClientHandle: CPointer<*>?, OpCode: Int, dwDataSize: UInt, pvData: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 47, "wlanapi.dll", "WlanHostedNetworkSetProperty").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hClientHandle), OpCode, dwDataSize.toInt(), address(pvData), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkSetProperty(hClientHandle: CValuesRef<*>?, OpCode: Int, dwDataSize: UInt, pvData: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkSetProperty(hClientHandle?.getPointer(this), OpCode, dwDataSize, pvData?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkInitSettings(hClientHandle: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 48, "wlanapi.dll", "WlanHostedNetworkInitSettings").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkInitSettings(hClientHandle: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkInitSettings(hClientHandle?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkRefreshSecuritySettings(hClientHandle: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 49, "wlanapi.dll", "WlanHostedNetworkRefreshSecuritySettings").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkRefreshSecuritySettings(hClientHandle: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkRefreshSecuritySettings(hClientHandle?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkQueryStatus(hClientHandle: CPointer<*>?, ppWlanHostedNetworkStatus: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 50, "wlanapi.dll", "WlanHostedNetworkQueryStatus").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(ppWlanHostedNetworkStatus), address(pvReserved)).toUInt()

fun WlanHostedNetworkQueryStatus(hClientHandle: CValuesRef<*>?, ppWlanHostedNetworkStatus: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkQueryStatus(hClientHandle?.getPointer(this), ppWlanHostedNetworkStatus?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkSetSecondaryKey(hClientHandle: CPointer<*>?, dwKeyLength: UInt, pucKeyData: CPointer<*>?, bIsPassPhrase: Int, bPersistent: Int, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 51, "wlanapi.dll", "WlanHostedNetworkSetSecondaryKey").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(hClientHandle), dwKeyLength.toInt(), address(pucKeyData), bIsPassPhrase, bPersistent, address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkSetSecondaryKey(hClientHandle: CValuesRef<*>?, dwKeyLength: UInt, pucKeyData: CValuesRef<*>?, bIsPassPhrase: Int, bPersistent: Int, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkSetSecondaryKey(hClientHandle?.getPointer(this), dwKeyLength, pucKeyData?.getPointer(this), bIsPassPhrase, bPersistent, pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanHostedNetworkQuerySecondaryKey(hClientHandle: CPointer<*>?, pdwKeyLength: CPointer<*>?, ppucKeyData: CPointer<*>?, pbIsPassPhrase: CPointer<*>?, pbPersistent: CPointer<*>?, pFailReason: CPointer<*>?, pvReserved: CPointer<*>?): UInt = proc(procs, 52, "wlanapi.dll", "WlanHostedNetworkQuerySecondaryKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pdwKeyLength), address(ppucKeyData), address(pbIsPassPhrase), address(pbPersistent), address(pFailReason), address(pvReserved)).toUInt()

fun WlanHostedNetworkQuerySecondaryKey(hClientHandle: CValuesRef<*>?, pdwKeyLength: CValuesRef<*>?, ppucKeyData: CValuesRef<*>?, pbIsPassPhrase: CValuesRef<*>?, pbPersistent: CValuesRef<*>?, pFailReason: CValuesRef<*>?, pvReserved: CValuesRef<*>?): UInt = memScoped { WlanHostedNetworkQuerySecondaryKey(hClientHandle?.getPointer(this), pdwKeyLength?.getPointer(this), ppucKeyData?.getPointer(this), pbIsPassPhrase?.getPointer(this), pbPersistent?.getPointer(this), pFailReason?.getPointer(this), pvReserved?.getPointer(this)) }

fun WlanRegisterVirtualStationNotification(hClientHandle: CPointer<*>?, bRegister: Int, pReserved: CPointer<*>?): UInt = proc(procs, 53, "wlanapi.dll", "WlanRegisterVirtualStationNotification").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hClientHandle), bRegister, address(pReserved)).toUInt()

fun WlanRegisterVirtualStationNotification(hClientHandle: CValuesRef<*>?, bRegister: Int, pReserved: CValuesRef<*>?): UInt = memScoped { WlanRegisterVirtualStationNotification(hClientHandle?.getPointer(this), bRegister, pReserved?.getPointer(this)) }

fun WFDOpenHandle(dwClientVersion: UInt, pdwNegotiatedVersion: CPointer<*>?, phClientHandle: CPointer<*>?): UInt = proc(procs, 54, "wlanapi.dll", "WFDOpenHandle").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwClientVersion.toInt(), address(pdwNegotiatedVersion), address(phClientHandle)).toUInt()

fun WFDOpenHandle(dwClientVersion: UInt, pdwNegotiatedVersion: CValuesRef<*>?, phClientHandle: CValuesRef<*>?): UInt = memScoped { WFDOpenHandle(dwClientVersion, pdwNegotiatedVersion?.getPointer(this), phClientHandle?.getPointer(this)) }

fun WFDCloseHandle(hClientHandle: CPointer<*>?): UInt = proc(procs, 55, "wlanapi.dll", "WFDCloseHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hClientHandle)).toUInt()

fun WFDCloseHandle(hClientHandle: CValuesRef<*>?): UInt = memScoped { WFDCloseHandle(hClientHandle?.getPointer(this)) }

fun WFDStartOpenSession(hClientHandle: CPointer<*>?, pDeviceAddress: CPointer<*>?, pvContext: CPointer<*>?, pfnCallback: CPointer<*>?, phSessionHandle: CPointer<*>?): UInt = proc(procs, 56, "wlanapi.dll", "WFDStartOpenSession").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pDeviceAddress), address(pvContext), address(pfnCallback), address(phSessionHandle)).toUInt()

fun WFDStartOpenSession(hClientHandle: CValuesRef<*>?, pDeviceAddress: CValuesRef<*>?, pvContext: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, phSessionHandle: CValuesRef<*>?): UInt = memScoped { WFDStartOpenSession(hClientHandle?.getPointer(this), pDeviceAddress?.getPointer(this), pvContext?.getPointer(this), pfnCallback?.getPointer(this), phSessionHandle?.getPointer(this)) }

fun WFDCancelOpenSession(hSessionHandle: CPointer<*>?): UInt = proc(procs, 57, "wlanapi.dll", "WFDCancelOpenSession").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSessionHandle)).toUInt()

fun WFDCancelOpenSession(hSessionHandle: CValuesRef<*>?): UInt = memScoped { WFDCancelOpenSession(hSessionHandle?.getPointer(this)) }

fun WFDOpenLegacySession(hClientHandle: CPointer<*>?, pLegacyMacAddress: CPointer<*>?, phSessionHandle: CPointer<*>?, pGuidSessionInterface: CPointer<*>?): UInt = proc(procs, 58, "wlanapi.dll", "WFDOpenLegacySession").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hClientHandle), address(pLegacyMacAddress), address(phSessionHandle), address(pGuidSessionInterface)).toUInt()

fun WFDOpenLegacySession(hClientHandle: CValuesRef<*>?, pLegacyMacAddress: CValuesRef<*>?, phSessionHandle: CValuesRef<*>?, pGuidSessionInterface: CValuesRef<*>?): UInt = memScoped { WFDOpenLegacySession(hClientHandle?.getPointer(this), pLegacyMacAddress?.getPointer(this), phSessionHandle?.getPointer(this), pGuidSessionInterface?.getPointer(this)) }

fun WFDCloseSession(hSessionHandle: CPointer<*>?): UInt = proc(procs, 59, "wlanapi.dll", "WFDCloseSession").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSessionHandle)).toUInt()

fun WFDCloseSession(hSessionHandle: CValuesRef<*>?): UInt = memScoped { WFDCloseSession(hSessionHandle?.getPointer(this)) }

fun WFDUpdateDeviceVisibility(pDeviceAddress: CPointer<*>?): UInt = proc(procs, 60, "wlanapi.dll", "WFDUpdateDeviceVisibility").toCPointer<CFunction<(Long) -> Int>>()!!(address(pDeviceAddress)).toUInt()

fun WFDUpdateDeviceVisibility(pDeviceAddress: CValuesRef<*>?): UInt = memScoped { WFDUpdateDeviceVisibility(pDeviceAddress?.getPointer(this)) }

typealias CH_DESCRIPTION_TYPE = Int

const val ch_description_type_logical: Int = 1

const val ch_description_type_center_frequency: Int = 2

const val ch_description_type_phy_specific: Int = 3

typealias DEVPROP_PCIDEVICE_ACSCOMPATIBLEUPHIERARCHY = UInt

const val DevProp_PciDevice_AcsCompatibleUpHierarchy_NotSupported: UInt = 0x0u

const val DevProp_PciDevice_AcsCompatibleUpHierarchy_SingleFunctionSupported: UInt = 0x1u

const val DevProp_PciDevice_AcsCompatibleUpHierarchy_NoP2PSupported: UInt = 0x2u

const val DevProp_PciDevice_AcsCompatibleUpHierarchy_Supported: UInt = 0x3u

const val DevProp_PciDevice_AcsCompatibleUpHierarchy_Enhanced: UInt = 0x4u

typealias DEVPROP_PCIDEVICE_ACSSUPPORT = UInt

const val DevProp_PciDevice_AcsSupport_Present: UInt = 0x0u

const val DevProp_PciDevice_AcsSupport_NotNeeded: UInt = 0x1u

const val DevProp_PciDevice_AcsSupport_Missing: UInt = 0x2u

typealias DEVPROP_PCIDEVICE_CURRENTSPEEDANDMODE = UInt

const val DevProp_PciDevice_CurrentSpeedAndMode_Pci_Conventional_33MHz: UInt = 0x0u

const val DevProp_PciDevice_CurrentSpeedAndMode_Pci_Conventional_66MHz: UInt = 0x1u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode_Conventional_Pci: UInt = 0x0u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode1_66Mhz: UInt = 0x1u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode1_100Mhz: UInt = 0x2u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode1_133MHZ: UInt = 0x3u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode1_ECC_66Mhz: UInt = 0x5u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode1_ECC_100Mhz: UInt = 0x6u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode1_ECC_133Mhz: UInt = 0x7u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode2_266_66MHz: UInt = 0x9u

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode2_266_100MHz: UInt = 0xau

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode2_266_133MHz: UInt = 0xbu

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode2_533_66MHz: UInt = 0xdu

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode2_533_100MHz: UInt = 0xeu

const val DevProp_PciDevice_CurrentSpeedAndMode_PciX_Mode2_533_133MHz: UInt = 0xfu

typealias DEVPROP_PCIDEVICE_DEVICEBRIDGETYPE = UInt

const val DevProp_PciDevice_DeviceType_PciConventional: UInt = 0x0u

const val DevProp_PciDevice_DeviceType_PciX: UInt = 0x1u

const val DevProp_PciDevice_DeviceType_PciExpressEndpoint: UInt = 0x2u

const val DevProp_PciDevice_DeviceType_PciExpressLegacyEndpoint: UInt = 0x3u

const val DevProp_PciDevice_DeviceType_PciExpressRootComplexIntegratedEndpoint: UInt = 0x4u

const val DevProp_PciDevice_DeviceType_PciExpressTreatedAsPci: UInt = 0x5u

const val DevProp_PciDevice_BridgeType_PciConventional: UInt = 0x6u

const val DevProp_PciDevice_BridgeType_PciX: UInt = 0x7u

const val DevProp_PciDevice_BridgeType_PciExpressRootPort: UInt = 0x8u

const val DevProp_PciDevice_BridgeType_PciExpressUpstreamSwitchPort: UInt = 0x9u

const val DevProp_PciDevice_BridgeType_PciExpressDownstreamSwitchPort: UInt = 0xau

const val DevProp_PciDevice_BridgeType_PciExpressToPciXBridge: UInt = 0xbu

const val DevProp_PciDevice_BridgeType_PciXToExpressBridge: UInt = 0xcu

const val DevProp_PciDevice_BridgeType_PciExpressTreatedAsPci: UInt = 0xdu

const val DevProp_PciDevice_BridgeType_PciExpressEventCollector: UInt = 0xeu

typealias DEVPROP_PCIDEVICE_INTERRUPTTYPE = UInt

const val DevProp_PciDevice_InterruptType_LineBased: UInt = 0x1u

const val DevProp_PciDevice_InterruptType_Msi: UInt = 0x2u

const val DevProp_PciDevice_InterruptType_MsiX: UInt = 0x4u

typealias DEVPROP_PCIDEVICE_SRIOVSUPPORT = UInt

const val DevProp_PciDevice_SriovSupport_Ok: UInt = 0x0u

const val DevProp_PciDevice_SriovSupport_MissingAcs: UInt = 0x1u

const val DevProp_PciDevice_SriovSupport_MissingPfDriver: UInt = 0x2u

const val DevProp_PciDevice_SriovSupport_NoBusResource: UInt = 0x3u

const val DevProp_PciDevice_SriovSupport_DidntGetVfBarSpace: UInt = 0x4u

const val DevProp_PciDevice_SriovSupport_NoSriovCap: UInt = 0x5u

typealias DEVPROP_PCIEXPRESSDEVICE_LINKSPEED = UInt

const val DevProp_PciExpressDevice_LinkSpeed_TwoAndHalf_Gbps: UInt = 0x1u

const val DevProp_PciExpressDevice_LinkSpeed_Five_Gbps: UInt = 0x2u

typealias DEVPROP_PCIEXPRESSDEVICE_LINKWIDTH = UInt

const val DevProp_PciExpressDevice_LinkWidth_By_1: UInt = 0x1u

const val DevProp_PciExpressDevice_LinkWidth_By_2: UInt = 0x2u

const val DevProp_PciExpressDevice_LinkWidth_By_4: UInt = 0x4u

const val DevProp_PciExpressDevice_LinkWidth_By_8: UInt = 0x8u

const val DevProp_PciExpressDevice_LinkWidth_By_12: UInt = 0xcu

const val DevProp_PciExpressDevice_LinkWidth_By_16: UInt = 0x10u

const val DevProp_PciExpressDevice_LinkWidth_By_32: UInt = 0x20u

typealias DEVPROP_PCIEXPRESSDEVICE_PAYLOADORREQUESTSIZE = UInt

const val DevProp_PciExpressDevice_PayloadOrRequestSize_128Bytes: UInt = 0x0u

const val DevProp_PciExpressDevice_PayloadOrRequestSize_256Bytes: UInt = 0x1u

const val DevProp_PciExpressDevice_PayloadOrRequestSize_512Bytes: UInt = 0x2u

const val DevProp_PciExpressDevice_PayloadOrRequestSize_1024Bytes: UInt = 0x3u

const val DevProp_PciExpressDevice_PayloadOrRequestSize_2048Bytes: UInt = 0x4u

const val DevProp_PciExpressDevice_PayloadOrRequestSize_4096Bytes: UInt = 0x5u

typealias DEVPROP_PCIEXPRESSDEVICE_SPEC_VERSION = UInt

const val DevProp_PciExpressDevice_Spec_Version_10: UInt = 0x1u

const val DevProp_PciExpressDevice_Spec_Version_11: UInt = 0x2u

typealias DEVPROP_PCIROOTBUS_BUSWIDTH = UInt

const val DevProp_PciRootBus_BusWidth_32Bits: UInt = 0x0u

const val DevProp_PciRootBus_BusWidth_64Bits: UInt = 0x1u

typealias DEVPROP_PCIROOTBUS_CURRENTSPEEDANDMODE = UInt

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_Conventional_33Mhz: UInt = 0x0u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_Conventional_66Mhz: UInt = 0x1u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_Mode1_66Mhz: UInt = 0x2u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_Mode1_100Mhz: UInt = 0x3u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_Mode1_133Mhz: UInt = 0x4u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_Mode1_ECC_66Mhz: UInt = 0x5u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_Mode1_ECC_100Mhz: UInt = 0x6u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_Mode1_ECC_133Mhz: UInt = 0x7u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_266_Mode2_66Mhz: UInt = 0x8u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_266_Mode2_100Mhz: UInt = 0x9u

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_266_Mode2_133Mhz: UInt = 0xau

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_533_Mode2_66Mhz: UInt = 0xbu

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_533_Mode2_100Mhz: UInt = 0xcu

const val DevProp_PciRootBus_CurrentSpeedAndMode_Pci_X_533_Mode2_133Mhz: UInt = 0xdu

typealias DEVPROP_PCIROOTBUS_SECONDARYINTERFACE = UInt

const val DevProp_PciRootBus_SecondaryInterface_PciConventional: UInt = 0x0u

const val DevProp_PciRootBus_SecondaryInterface_PciXMode1: UInt = 0x1u

const val DevProp_PciRootBus_SecondaryInterface_PciXMode2: UInt = 0x2u

const val DevProp_PciRootBus_SecondaryInterface_PciExpress: UInt = 0x3u

typealias DEVPROP_PCIROOTBUS_SUPPORTEDSPEEDSANDMODES = UInt

const val DevProp_PciRootBus_SupportedSpeedsAndModes_Pci_Conventional_33Mhz: UInt = 0x1u

const val DevProp_PciRootBus_SupportedSpeedsAndModes_Pci_Conventional_66Mhz: UInt = 0x2u

const val DevProp_PciRootBus_SupportedSpeedsAndModes_Pci_X_66Mhz: UInt = 0x4u

const val DevProp_PciRootBus_SupportedSpeedsAndModes_Pci_X_133Mhz: UInt = 0x8u

const val DevProp_PciRootBus_SupportedSpeedsAndModes_Pci_X_266Mhz: UInt = 0x10u

const val DevProp_PciRootBus_SupportedSpeedsAndModes_Pci_X_533Mhz: UInt = 0x20u

class DOT11EXT_APIS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var Dot11ExtAllocateBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Dot11ExtFreeBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Dot11ExtSetProfileCustomUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Dot11ExtGetProfileCustomUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Dot11ExtSetCurrentProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Dot11ExtSendUIRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Dot11ExtPreAssociateCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Dot11ExtPostAssociateCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Dot11ExtSendNotification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Dot11ExtSendPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Dot11ExtSetEtherTypeHandling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Dot11ExtSetAuthAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Dot11ExtSetUnicastCipherAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Dot11ExtSetMulticastCipherAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var Dot11ExtSetDefaultKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var Dot11ExtSetKeyMappingKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var Dot11ExtSetDefaultKeyId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var Dot11ExtNicSpecificExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var Dot11ExtSetExcludeUnencrypted: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var Dot11ExtStartOneX: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var Dot11ExtStopOneX: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var Dot11ExtProcessSecurityPacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

typealias DOT11EXT_IHV_CONNECTION_PHASE = Int

const val connection_phase_any: Int = 0

const val connection_phase_initial_connection: Int = 1

const val connection_phase_post_l3_connection: Int = 2

class DOT11EXT_IHV_CONNECTIVITY_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pszXmlFragmentIhvConnectivity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DOT11EXT_IHV_DISCOVERY_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val IhvConnectivityProfile: DOT11EXT_IHV_CONNECTIVITY_PROFILE get() = memberAt(0L)
    val IhvSecurityProfile: DOT11EXT_IHV_SECURITY_PROFILE get() = memberAt(8L)
}

class DOT11EXT_IHV_DISCOVERY_PROFILE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pIhvDiscoveryProfiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DOT11EXT_IHV_HANDLERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var Dot11ExtIhvDeinitService: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Dot11ExtIhvInitAdapter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Dot11ExtIhvDeinitAdapter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Dot11ExtIhvPerformPreAssociate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Dot11ExtIhvAdapterReset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Dot11ExtIhvPerformPostAssociate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Dot11ExtIhvStopPostAssociate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Dot11ExtIhvValidateProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Dot11ExtIhvPerformCapabilityMatch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Dot11ExtIhvCreateDiscoveryProfiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Dot11ExtIhvProcessSessionChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Dot11ExtIhvReceiveIndication: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Dot11ExtIhvReceivePacket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Dot11ExtIhvSendPacketCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var Dot11ExtIhvIsUIRequestPending: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var Dot11ExtIhvProcessUIResponse: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var Dot11ExtIhvQueryUIRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var Dot11ExtIhvOnexIndicateResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var Dot11ExtIhvControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
}

typealias DOT11EXT_IHV_INDICATION_TYPE = Int

const val IndicationTypeNicSpecificNotification: Int = 0

const val IndicationTypePmkidCandidateList: Int = 1

const val IndicationTypeTkipMicFailure: Int = 2

const val IndicationTypePhyStateChange: Int = 3

const val IndicationTypeLinkQuality: Int = 4

class DOT11EXT_IHV_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    val dot11ExtIhvProfileParams: DOT11EXT_IHV_PROFILE_PARAMS get() = memberAt(0L)
    val wstrProfileName: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var dwProfileTypeFlags: UInt
        get() = memberAt<UIntVar>(536L).value
        set(value) {
            memberAt<UIntVar>(536L).value = value
        }
    val interfaceGuid: GUID get() = memberAt(540L)
}

class DOT11EXT_IHV_PROFILE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pSsidList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BssType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pMSSecuritySettings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DOT11EXT_IHV_SECURITY_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszXmlFragmentIhvSecurity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bUseMSOnex: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class DOT11EXT_IHV_SSID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var ulCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SSIDs: CPointer<DOT11_SSID> get() = arrayMemberAt(4L)
}

class DOT11EXT_IHV_UI_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwSessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidUIRequest: GUID get() = memberAt(4L)
    val UIPageClsid: GUID get() = memberAt(20L)
    var dwByteCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var pvUIRequest: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DOT11EXT_VIRTUAL_STATION_APIS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Dot11ExtRequestVirtualStation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Dot11ExtReleaseVirtualStation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Dot11ExtQueryVirtualStationProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Dot11ExtSetVirtualStationAPProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DOT11EXT_VIRTUAL_STATION_AP_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(116, 4)

    val dot11SSID: DOT11_SSID get() = memberAt(0L)
    var dot11AuthAlgo: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dot11CipherAlgo: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var bIsPassPhrase: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var dwKeyLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ucKeyData: CPointer<UByteVar> get() = arrayMemberAt(52L)
}

class DOT11_ACCESSNETWORKOPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var AccessNetworkType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Internet: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ASRA: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ESR: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var UESA: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

typealias DOT11_AC_PARAM = Int

const val dot11_AC_param_BE: Int = 0

const val dot11_AC_param_BK: Int = 1

const val dot11_AC_param_VI: Int = 2

const val dot11_AC_param_VO: Int = 3

const val dot11_AC_param_max: Int = 4

class DOT11_ADAPTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val gAdapterId: GUID get() = memberAt(0L)
    var pszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Dot11CurrentOpMode: DOT11_CURRENT_OPERATION_MODE get() = memberAt(24L)
}

class DOT11_ADDITIONAL_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uBeaconIEsOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uBeaconIEsLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uResponseIEsOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uResponseIEsLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias DOT11_ADHOC_AUTH_ALGORITHM = Int

const val DOT11_ADHOC_AUTH_ALGO_INVALID: Int = -1

const val DOT11_ADHOC_AUTH_ALGO_80211_OPEN: Int = 1

const val DOT11_ADHOC_AUTH_ALGO_RSNA_PSK: Int = 7

typealias DOT11_ADHOC_CIPHER_ALGORITHM = Int

const val DOT11_ADHOC_CIPHER_ALGO_INVALID: Int = -1

const val DOT11_ADHOC_CIPHER_ALGO_NONE: Int = 0

const val DOT11_ADHOC_CIPHER_ALGO_CCMP: Int = 4

const val DOT11_ADHOC_CIPHER_ALGO_WEP: Int = 257

typealias DOT11_ADHOC_CONNECT_FAIL_REASON = Int

const val DOT11_ADHOC_CONNECT_FAIL_DOMAIN_MISMATCH: Int = 0

const val DOT11_ADHOC_CONNECT_FAIL_PASSPHRASE_MISMATCH: Int = 1

const val DOT11_ADHOC_CONNECT_FAIL_OTHER: Int = 2

typealias DOT11_ADHOC_NETWORK_CONNECTION_STATUS = Int

const val DOT11_ADHOC_NETWORK_CONNECTION_STATUS_INVALID: Int = 0

const val DOT11_ADHOC_NETWORK_CONNECTION_STATUS_DISCONNECTED: Int = 11

const val DOT11_ADHOC_NETWORK_CONNECTION_STATUS_CONNECTING: Int = 12

const val DOT11_ADHOC_NETWORK_CONNECTION_STATUS_CONNECTED: Int = 13

const val DOT11_ADHOC_NETWORK_CONNECTION_STATUS_FORMED: Int = 14

class DOT11_AKM_CIPHER_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var akm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cipher: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DOT11_ANQP_QUERY_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var Status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uResponseLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias DOT11_ANQP_QUERY_RESULT = Int

const val dot11_ANQP_query_result_success: Int = 0

const val dot11_ANQP_query_result_failure: Int = 1

const val dot11_ANQP_query_result_timed_out: Int = 2

const val dot11_ANQP_query_result_resources: Int = 3

const val dot11_ANQP_query_result_advertisement_protocol_not_supported_on_remote: Int = 4

const val dot11_ANQP_query_result_gas_protocol_failure: Int = 5

const val dot11_ANQP_query_result_advertisement_server_not_responding: Int = 6

const val dot11_ANQP_query_result_access_issues: Int = 7

class DOT11_AP_JOIN_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var uJoinFailureTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val OperationalRateSet: DOT11_RATE_SET get() = memberAt(4L)
    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val dot11BSSDescription: DOT11_BSS_DESCRIPTION get() = memberAt(144L)
}

class DOT11_ASSOCIATION_COMPLETION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val MacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var uStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bReAssocReq: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var bReAssocResp: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var uAssocReqOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uAssocReqSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uAssocRespOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uAssocRespSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uBeaconOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uBeaconSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var uIHVDataOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var uIHVDataSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var AuthAlgo: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var UnicastCipher: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var MulticastCipher: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var uActivePhyListOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var uActivePhyListSize: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var bFourAddressSupported: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var bPortAuthorized: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var ucActiveQoSProtocol: UByte
        get() = memberAt<UByteVar>(74L).value
        set(value) {
            memberAt<UByteVar>(74L).value = value
        }
    var DSInfo: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var uEncapTableOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var uEncapTableSize: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var MulticastMgmtCipher: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var uAssocComebackTime: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class DOT11_ASSOCIATION_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(328, 8)

    val PeerMacAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(6L)
    var usCapabilityInformation: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var usListenInterval: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    val ucPeerSupportedRates: CPointer<UByteVar> get() = arrayMemberAt(16L)
    var usAssociationID: UShort
        get() = memberAt<UShortVar>(272L).value
        set(value) {
            memberAt<UShortVar>(272L).value = value
        }
    var dot11AssociationState: Int
        get() = memberAt<IntVar>(276L).value
        set(value) {
            memberAt<IntVar>(276L).value = value
        }
    var dot11PowerMode: Int
        get() = memberAt<IntVar>(280L).value
        set(value) {
            memberAt<IntVar>(280L).value = value
        }
    var liAssociationUpTime: Long
        get() = memberAt<LongVar>(288L).value
        set(value) {
            memberAt<LongVar>(288L).value = value
        }
    var ullNumOfTxPacketSuccesses: ULong
        get() = memberAt<ULongVar>(296L).value
        set(value) {
            memberAt<ULongVar>(296L).value = value
        }
    var ullNumOfTxPacketFailures: ULong
        get() = memberAt<ULongVar>(304L).value
        set(value) {
            memberAt<ULongVar>(304L).value = value
        }
    var ullNumOfRxPacketSuccesses: ULong
        get() = memberAt<ULongVar>(312L).value
        set(value) {
            memberAt<ULongVar>(312L).value = value
        }
    var ullNumOfRxPacketFailures: ULong
        get() = memberAt<ULongVar>(320L).value
        set(value) {
            memberAt<ULongVar>(320L).value = value
        }
}

class DOT11_ASSOCIATION_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(344, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dot11AssocInfo: CPointer<DOT11_ASSOCIATION_INFO_EX> get() = arrayMemberAt(16L)
}

class DOT11_ASSOCIATION_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var uAssocRequestIEsOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uAssocRequestIEsLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DOT11_ASSOCIATION_START_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val MacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val SSID: DOT11_SSID get() = memberAt(12L)
    var uIHVDataOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var uIHVDataSize: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

typealias DOT11_ASSOCIATION_STATE = Int

const val dot11_assoc_state_zero: Int = 0

const val dot11_assoc_state_unauth_unassoc: Int = 1

const val dot11_assoc_state_auth_unassoc: Int = 2

const val dot11_assoc_state_auth_assoc: Int = 3

typealias DOT11_AUTH_ALGORITHM = Int

const val DOT11_AUTH_ALGO_80211_OPEN: Int = 1

const val DOT11_AUTH_ALGO_80211_SHARED_KEY: Int = 2

const val DOT11_AUTH_ALGO_WPA: Int = 3

const val DOT11_AUTH_ALGO_WPA_PSK: Int = 4

const val DOT11_AUTH_ALGO_WPA_NONE: Int = 5

const val DOT11_AUTH_ALGO_RSNA: Int = 6

const val DOT11_AUTH_ALGO_RSNA_PSK: Int = 7

const val DOT11_AUTH_ALGO_WPA3: Int = 8

const val DOT11_AUTH_ALGO_WPA3_ENT_192: Int = 8

const val DOT11_AUTH_ALGO_WPA3_SAE: Int = 9

const val DOT11_AUTH_ALGO_OWE: Int = 10

const val DOT11_AUTH_ALGO_WPA3_ENT: Int = 11

const val DOT11_AUTH_ALGO_IHV_START: Int = -2147483648

const val DOT11_AUTH_ALGO_IHV_END: Int = -1

class DOT11_AUTH_ALGORITHM_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val AlgorithmIds: CPointer<IntVar> get() = arrayMemberAt(12L)
}

class DOT11_AUTH_CIPHER_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var AuthAlgoId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CipherAlgoId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DOT11_AUTH_CIPHER_PAIR_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val AuthCipherPairs: CPointer<DOT11_AUTH_CIPHER_PAIR> get() = arrayMemberAt(12L)
}

class DOT11_AVAILABLE_CHANNEL_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val uChannelNumber: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

class DOT11_AVAILABLE_FREQUENCY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val uFrequencyValue: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

typealias DOT11_BAND = Int

const val dot11_band_2p4g: Int = 1

const val dot11_band_4p9g: Int = 2

const val dot11_band_5g: Int = 3

class DOT11_BSSID_CANDIDATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var uFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DOT11_BSSID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val BSSIDs: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_BSS_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val dot11BSSID: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var dot11BSSType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var usBeaconPeriod: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var ullTimestamp: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var usCapabilityInformation: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class DOT11_BSS_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var uPhyId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PhySpecificInfo: DOT11_BSS_ENTRY_PHY_SPECIFIC_INFO get() = memberAt(4L)
    val dot11BSSID: CPointer<UByteVar> get() = arrayMemberAt(16L)
    var dot11BSSType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var lRSSI: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var uLinkQuality: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var bInRegDomain: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
    var usBeaconPeriod: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var ullTimestamp: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ullHostTimestamp: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var usCapabilityInformation: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(64L)
}

class DOT11_BSS_ENTRY_PHY_SPECIFIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _FHSS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        var uHopPattern: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var uHopSet: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var uDwellTime: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
    }

    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FHSS: _FHSS_e__Struct get() = memberAt(0L)
}

class DOT11_BSS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var uNumOfBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pucBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DOT11_BSS_TYPE = Int

const val dot11_BSS_type_infrastructure: Int = 1

const val dot11_BSS_type_independent: Int = 2

const val dot11_BSS_type_any: Int = 3

class DOT11_BYTE_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_CAN_SUSTAIN_AP_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ulReason: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_CHANNEL_HINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Dot11PhyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uChannelNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DOT11_CIPHER_ALGORITHM = Int

const val DOT11_CIPHER_ALGO_NONE: Int = 0

const val DOT11_CIPHER_ALGO_WEP40: Int = 1

const val DOT11_CIPHER_ALGO_TKIP: Int = 2

const val DOT11_CIPHER_ALGO_CCMP: Int = 4

const val DOT11_CIPHER_ALGO_WEP104: Int = 5

const val DOT11_CIPHER_ALGO_BIP: Int = 6

const val DOT11_CIPHER_ALGO_GCMP: Int = 8

const val DOT11_CIPHER_ALGO_GCMP_256: Int = 9

const val DOT11_CIPHER_ALGO_CCMP_256: Int = 10

const val DOT11_CIPHER_ALGO_BIP_GMAC_128: Int = 11

const val DOT11_CIPHER_ALGO_BIP_GMAC_256: Int = 12

const val DOT11_CIPHER_ALGO_BIP_CMAC_256: Int = 13

const val DOT11_CIPHER_ALGO_WPA_USE_GROUP: Int = 256

const val DOT11_CIPHER_ALGO_RSN_USE_GROUP: Int = 256

const val DOT11_CIPHER_ALGO_WEP: Int = 257

const val DOT11_CIPHER_ALGO_IHV_START: Int = -2147483648

const val DOT11_CIPHER_ALGO_IHV_END: Int = -1

class DOT11_CIPHER_ALGORITHM_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val AlgorithmIds: CPointer<IntVar> get() = arrayMemberAt(12L)
}

class DOT11_CIPHER_DEFAULT_KEY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uKeyIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AlgorithmId: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val MacAddr: CPointer<UByteVar> get() = arrayMemberAt(12L)
    var bDelete: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var bStatic: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var usKeyLength: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    val ucKey: CPointer<UByteVar> get() = arrayMemberAt(22L)
}

class DOT11_CIPHER_KEY_MAPPING_KEY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var AlgorithmId: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Direction: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var bDelete: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var bStatic: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var usKeyLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    val ucKey: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class DOT11_CONNECTION_COMPLETION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_CONNECTION_START_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var BSSType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val AdhocBSSID: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val AdhocSSID: DOT11_SSID get() = memberAt(16L)
}

class DOT11_COUNTERS_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var uTransmittedFragmentCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uMulticastTransmittedFrameCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uFailedCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uRetryCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uMultipleRetryCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uFrameDuplicateCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uRTSSuccessCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uRTSFailureCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uACKFailureCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uReceivedFragmentCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uMulticastReceivedFrameCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var uFCSErrorCount: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var uTransmittedFrameCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DOT11_COUNTRY_OR_REGION_STRING_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val CountryOrRegionStrings: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_CURRENT_OFFLOAD_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_CURRENT_OPERATION_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uCurrentOpMode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_CURRENT_OPTIONAL_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bDot11CFPollable: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bDot11PCF: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bDot11PCFMPDUTransferToPC: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bStrictlyOrderedServiceClass: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

class DOT11_DATA_RATE_MAPPING_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var ucDataRateIndex: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ucDataRateFlag: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var usDataRateValue: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class DOT11_DATA_RATE_MAPPING_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uDataRateMappingLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DataRateMappingEntries: CPointer<DOT11_DATA_RATE_MAPPING_ENTRY> get() = arrayMemberAt(8L)
}

class DOT11_DEFAULT_WEP_OFFLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hOffloadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hOffload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dot11OffloadType: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwAlgorithm: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dot11KeyDirection: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    val ucMacAddress: CPointer<UByteVar> get() = arrayMemberAt(44L)
    var uNumOfRWsOnMe: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val dot11IV48Counters: CPointer<DOT11_IV48_COUNTER> get() = arrayMemberAt(56L)
    val usDot11RWBitMaps: CPointer<UShortVar> get() = arrayMemberAt(184L)
    var usKeyLength: UShort
        get() = memberAt<UShortVar>(216L).value
        set(value) {
            memberAt<UShortVar>(216L).value = value
        }
    val ucKey: CPointer<UByteVar> get() = arrayMemberAt(218L)
}

class DOT11_DEFAULT_WEP_UPLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dot11OffloadType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hOffload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uNumOfRWsUsed: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val dot11IV48Counters: CPointer<DOT11_IV48_COUNTER> get() = arrayMemberAt(20L)
    val usDot11RWBitMaps: CPointer<UShortVar> get() = arrayMemberAt(148L)
}

typealias DOT11_DIRECTION = Int

const val DOT11_DIR_INBOUND: Int = 1

const val DOT11_DIR_OUTBOUND: Int = 2

const val DOT11_DIR_BOTH: Int = 3

class DOT11_DISASSOCIATE_PEER_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var usReason: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class DOT11_DISASSOCIATION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val MacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var uReason: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uIHVDataOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uIHVDataSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_DIVERSITY_SELECTION_RX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uAntennaListIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bDiversitySelectionRX: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class DOT11_DIVERSITY_SELECTION_RX_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11DiversitySelectionRx: CPointer<DOT11_DIVERSITY_SELECTION_RX> get() = arrayMemberAt(8L)
}

typealias DOT11_DIVERSITY_SUPPORT = Int

const val dot11_diversity_support_unknown: Int = 0

const val dot11_diversity_support_fixedlist: Int = 1

const val dot11_diversity_support_notsupported: Int = 2

const val dot11_diversity_support_dynamic: Int = 3

typealias DOT11_DS_INFO = Int

const val DOT11_DS_CHANGED: Int = 0

const val DOT11_DS_UNCHANGED: Int = 1

const val DOT11_DS_UNKNOWN: Int = 2

class DOT11_EAP_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwFailureReasonCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pAttribArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DOT11_ENCAP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var usEtherType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usEncapType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class DOT11_ERP_PHY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val HRDSSSAttributes: DOT11_HRDSSS_PHY_ATTRIBUTES get() = memberAt(0L)
    var bERPPBCCOptionImplemented: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bDSSSOFDMOptionImplemented: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var bShortSlotTimeOptionImplemented: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
}

class DOT11_EXTAP_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uScanSSIDListSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uDesiredSSIDListSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uPrivacyExemptionListSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uAssociationTableSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uDefaultKeyTableSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uWEPKeyValueMaxLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var bStrictlyOrderedServiceClassImplemented: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var uNumSupportedCountryOrRegionStrings: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pSupportedCountryOrRegionStrings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var uInfraNumSupportedUcastAlgoPairs: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pInfraSupportedUcastAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var uInfraNumSupportedMcastAlgoPairs: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pInfraSupportedMcastAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DOT11_EXTSTA_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uScanSSIDListSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uDesiredBSSIDListSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uDesiredSSIDListSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uExcludedMacAddressListSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uPrivacyExemptionListSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uKeyMappingTableSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uDefaultKeyTableSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uWEPKeyValueMaxLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uPMKIDCacheSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uMaxNumPerSTADefaultKeyTables: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var bStrictlyOrderedServiceClassImplemented: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var ucSupportedQoSProtocolFlags: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var bSafeModeImplemented: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
    var uNumSupportedCountryOrRegionStrings: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pSupportedCountryOrRegionStrings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var uInfraNumSupportedUcastAlgoPairs: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pInfraSupportedUcastAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var uInfraNumSupportedMcastAlgoPairs: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pInfraSupportedMcastAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var uAdhocNumSupportedUcastAlgoPairs: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var pAdhocSupportedUcastAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var uAdhocNumSupportedMcastAlgoPairs: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var pAdhocSupportedMcastAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var bAutoPowerSaveMode: UByte
        get() = memberAt<UByteVar>(128L).value
        set(value) {
            memberAt<UByteVar>(128L).value = value
        }
    var uMaxNetworkOffloadListSize: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var bMFPCapable: UByte
        get() = memberAt<UByteVar>(136L).value
        set(value) {
            memberAt<UByteVar>(136L).value = value
        }
    var uInfraNumSupportedMcastMgmtAlgoPairs: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var pInfraSupportedMcastMgmtAlgoPairs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var bNeighborReportSupported: UByte
        get() = memberAt<UByteVar>(152L).value
        set(value) {
            memberAt<UByteVar>(152L).value = value
        }
    var bAPChannelReportSupported: UByte
        get() = memberAt<UByteVar>(153L).value
        set(value) {
            memberAt<UByteVar>(153L).value = value
        }
    var bActionFramesSupported: UByte
        get() = memberAt<UByteVar>(154L).value
        set(value) {
            memberAt<UByteVar>(154L).value = value
        }
    var bANQPQueryOffloadSupported: UByte
        get() = memberAt<UByteVar>(155L).value
        set(value) {
            memberAt<UByteVar>(155L).value = value
        }
    var bHESSIDConnectionSupported: UByte
        get() = memberAt<UByteVar>(156L).value
        set(value) {
            memberAt<UByteVar>(156L).value = value
        }
}

class DOT11_EXTSTA_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uScanSSIDListSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uDesiredBSSIDListSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uDesiredSSIDListSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uExcludedMacAddressListSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uPrivacyExemptionListSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uKeyMappingTableSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uDefaultKeyTableSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uWEPKeyValueMaxLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uPMKIDCacheSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uMaxNumPerSTADefaultKeyTables: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class DOT11_EXTSTA_RECV_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uReceiveFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uPhyId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var usNumberOfMPDUsReceived: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var lRSSI: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ucDataRate: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var uSizeMediaSpecificInfo: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pvMediaSpecificInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ullTimestamp: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class DOT11_EXTSTA_SEND_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var usExemptionActionType: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var uPhyId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uDelayedSleepValue: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pvMediaSpecificInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uSendFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOT11_FRAGMENT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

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
}

class DOT11_GO_NEGOTIATION_CONFIRMATION_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_GO_NEGOTIATION_REQUEST_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_GO_NEGOTIATION_RESPONSE_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_HOPPING_PATTERN_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uHoppingPatternIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uRandomTableFieldNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_HOPPING_PATTERN_ENTRY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11HoppingPatternEntry: CPointer<DOT11_HOPPING_PATTERN_ENTRY> get() = arrayMemberAt(8L)
}

typealias DOT11_HOP_ALGO_ADOPTED = Int

const val dot11_hop_algo_current: Int = 0

const val dot11_hop_algo_hop_index: Int = 1

const val dot11_hop_algo_hcc: Int = 2

class DOT11_HRDSSS_PHY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var bShortPreambleOptionImplemented: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bPBCCOptionImplemented: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bChannelAgilityPresent: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var uHRCCAModeSupported: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_IBSS_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var bJoinOnly: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DOT11_IHV_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVerMin: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVerMax: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_INCOMING_ASSOC_COMPLETION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var uStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ucErrorSource: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var bReAssocReq: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var bReAssocResp: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var uAssocReqOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uAssocReqSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uAssocRespOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uAssocRespSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var AuthAlgo: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var UnicastCipher: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var MulticastCipher: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var uActivePhyListOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var uActivePhyListSize: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var uBeaconOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var uBeaconSize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class DOT11_INCOMING_ASSOC_DECISION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var bAccept: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var usReasonCode: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var uAssocResponseIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uAssocResponseIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_INCOMING_ASSOC_DECISION_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var bAccept: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var usReasonCode: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var uAssocResponseIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uAssocResponseIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var WFDStatus: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
}

class DOT11_INCOMING_ASSOC_REQUEST_RECEIVED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var bReAssocReq: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var uAssocReqOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uAssocReqSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DOT11_INCOMING_ASSOC_STARTED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DOT11_INVITATION_REQUEST_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val ReceiverAddress: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DOT11_INVITATION_RESPONSE_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val ReceiverDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_IV48_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uIV32Counter: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usIV16Counter: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class DOT11_JOIN_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var uJoinFailureTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val OperationalRateSet: DOT11_RATE_SET get() = memberAt(4L)
    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val dot11BSSDescription: DOT11_BSS_DESCRIPTION get() = memberAt(144L)
}

class DOT11_KEY_ALGO_BIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ucIPN: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ulBIPKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucBIPKey: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_KEY_ALGO_BIP_GMAC_256(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ucIPN: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ulBIPGmac256KeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucBIPGmac256Key: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_KEY_ALGO_CCMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ucIV48Counter: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ulCCMPKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucCCMPKey: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_KEY_ALGO_GCMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ucIV48Counter: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ulGCMPKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucGCMPKey: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_KEY_ALGO_GCMP_256(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val ucIV48Counter: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ulGCMP256KeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucGCMP256Key: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_KEY_ALGO_TKIP_MIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ucIV48Counter: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ulTKIPKeyLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulMICKeyLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ucTKIPMICKeys: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

typealias DOT11_KEY_DIRECTION = Int

const val dot11_key_direction_both: Int = 1

const val dot11_key_direction_inbound: Int = 2

const val dot11_key_direction_outbound: Int = 3

class DOT11_LINK_QUALITY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    val PeerMacAddr: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ucLinkQuality: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
}

class DOT11_LINK_QUALITY_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uLinkQualityListSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uLinkQualityListOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DOT11_MAC_ADDRESS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val MacAddrs: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_MAC_FRAME_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var ullTransmittedFrameCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullTransmittedFailureFrameCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullReceivedFailureFrameCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullWEPExcludedCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ullTKIPLocalMICFailures: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ullTKIPReplays: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullTKIPICVErrorCount: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ullCCMPReplays: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ullCCMPDecryptErrors: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ullWEPUndecryptableCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ullWEPICVErrorCount: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var ullDecryptSuccessCount: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var ullDecryptFailureCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
}

class DOT11_MAC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uNdisPortNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val MacAddr: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DOT11_MAC_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uOpmodeMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_MANUFACTURING_CALLBACK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var dot11ManufacturingCallbackType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var uStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias DOT11_MANUFACTURING_CALLBACK_TYPE = Int

const val dot11_manufacturing_callback_unknown: Int = 0

const val dot11_manufacturing_callback_self_test_complete: Int = 1

const val dot11_manufacturing_callback_sleep_complete: Int = 2

const val dot11_manufacturing_callback_IHV_start: Int = -2147483648

const val dot11_manufacturing_callback_IHV_end: Int = -1

class DOT11_MANUFACTURING_FUNCTIONAL_TEST_QUERY_ADC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Dot11Band: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uChannel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ADCPowerLevel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class DOT11_MANUFACTURING_FUNCTIONAL_TEST_RX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var bEnabled: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Dot11Band: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var uChannel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PowerLevel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class DOT11_MANUFACTURING_FUNCTIONAL_TEST_TX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var bEnable: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bOpenLoop: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Dot11Band: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var uChannel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uSetPowerLevel: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ADCPowerLevel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DOT11_MANUFACTURING_SELF_TEST_QUERY_RESULTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SelfTestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uTestID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bResult: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var uPinFailedBitMask: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uBytesWrittenOut: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ucBufferOut: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class DOT11_MANUFACTURING_SELF_TEST_SET_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SelfTestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uTestID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uPinBitMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ucBufferIn: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

typealias DOT11_MANUFACTURING_SELF_TEST_TYPE = Int

const val DOT11_MANUFACTURING_SELF_TEST_TYPE_INTERFACE: Int = 1

const val DOT11_MANUFACTURING_SELF_TEST_TYPE_RF_INTERFACE: Int = 2

const val DOT11_MANUFACTURING_SELF_TEST_TYPE_BT_COEXISTENCE: Int = 3

class DOT11_MANUFACTURING_TEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dot11ManufacturingTestType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DOT11_MANUFACTURING_TEST_QUERY_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var uKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uBytesRead: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ucBufferOut: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class DOT11_MANUFACTURING_TEST_SET_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uKey: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ucBufferIn: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_MANUFACTURING_TEST_SLEEP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var uSleepTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DOT11_MANUFACTURING_TEST_TYPE = Int

const val dot11_manufacturing_test_unknown: Int = 0

const val dot11_manufacturing_test_self_start: Int = 1

const val dot11_manufacturing_test_self_query_result: Int = 2

const val dot11_manufacturing_test_rx: Int = 3

const val dot11_manufacturing_test_tx: Int = 4

const val dot11_manufacturing_test_query_adc: Int = 5

const val dot11_manufacturing_test_set_data: Int = 6

const val dot11_manufacturing_test_query_data: Int = 7

const val dot11_manufacturing_test_sleep: Int = 8

const val dot11_manufacturing_test_awake: Int = 9

const val dot11_manufacturing_test_IHV_start: Int = -2147483648

const val dot11_manufacturing_test_IHV_end: Int = -1

class DOT11_MD_CAPABILITY_ENTRY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11MDCapabilityEntry: CPointer<DOT11_MULTI_DOMAIN_CAPABILITY_ENTRY> get() = arrayMemberAt(8L)
}

class DOT11_MPDU_MAX_LENGTH_INDICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uPhyId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uMPDUMaxLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias DOT11_MSONEX_RESULT = Int

const val DOT11_MSONEX_SUCCESS: Int = 0

const val DOT11_MSONEX_FAILURE: Int = 1

const val DOT11_MSONEX_IN_PROGRESS: Int = 2

class DOT11_MSONEX_RESULT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Dot11OnexAuthStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Dot11OneXReasonCode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pbMPPESendKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwMPPESendKeyLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbMPPERecvKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwMPPERecvKeyLen: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pDot11EapResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DOT11_MSSECURITY_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dot11AuthAlgorithm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dot11CipherAlgorithm: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fOneXEnabled: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val eapMethodType: windows.win32.security.extensibleauthenticationprotocol.EAP_METHOD_TYPE get() = memberAt(12L)
    var dwEapConnectionDataLen: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pEapConnectionData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DOT11_MULTI_DOMAIN_CAPABILITY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uMultiDomainCapabilityIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uFirstChannelNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uNumberOfChannels: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lMaximumTransmitPowerLevel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class DOT11_NETWORK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val dot11Ssid: DOT11_SSID get() = memberAt(0L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

class DOT11_NETWORK_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Network: CPointer<DOT11_NETWORK> get() = arrayMemberAt(8L)
}

class DOT11_NIC_SPECIFIC_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var uBufferLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalBufferLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DOT11_OFDM_PHY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var uFrequencyBandsSupported: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DOT11_OFFLOAD_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uSupportedWEPAlgorithms: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uNumOfReplayWindows: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uMaxWEPKeyMappingLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uSupportedAuthAlgorithms: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uMaxAuthKeyMappingLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOT11_OFFLOAD_NETWORK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val Ssid: DOT11_SSID get() = memberAt(0L)
    var UnicastCipher: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var AuthAlgo: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    val Dot11ChannelHints: CPointer<DOT11_CHANNEL_HINT> get() = arrayMemberAt(44L)
}

class DOT11_OFFLOAD_NETWORK_LIST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FastScanPeriod: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FastScanIterations: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SlowScanPeriod: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val offloadNetworkList: CPointer<DOT11_OFFLOAD_NETWORK> get() = arrayMemberAt(24L)
}

class DOT11_OFFLOAD_NETWORK_STATUS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var Status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias DOT11_OFFLOAD_TYPE = Int

const val dot11_offload_type_wep: Int = 1

const val dot11_offload_type_auth: Int = 2

class DOT11_OI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var OILength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val OI: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class DOT11_OPERATION_MODE_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uNumOfTXBuffers: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uNumOfRXBuffers: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uOpModeCapability: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_OPTIONAL_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bDot11PCF: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bDot11PCFMPDUTransferToPC: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bStrictlyOrderedServiceClass: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
}

class DOT11_PEER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(352, 8)

    val MacAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var usCapabilityInformation: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var AuthAlgo: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var UnicastCipherAlgo: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var MulticastCipherAlgo: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var bWpsEnabled: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var usListenInterval: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    val ucSupportedRates: CPointer<UByteVar> get() = arrayMemberAt(24L)
    var usAssociationID: UShort
        get() = memberAt<UShortVar>(280L).value
        set(value) {
            memberAt<UShortVar>(280L).value = value
        }
    var AssociationState: Int
        get() = memberAt<IntVar>(284L).value
        set(value) {
            memberAt<IntVar>(284L).value = value
        }
    var PowerMode: Int
        get() = memberAt<IntVar>(288L).value
        set(value) {
            memberAt<IntVar>(288L).value = value
        }
    var liAssociationUpTime: Long
        get() = memberAt<LongVar>(296L).value
        set(value) {
            memberAt<LongVar>(296L).value = value
        }
    val Statistics: DOT11_PEER_STATISTICS get() = memberAt(304L)
}

class DOT11_PEER_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(368, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PeerInfo: CPointer<DOT11_PEER_INFO> get() = arrayMemberAt(16L)
}

class DOT11_PEER_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ullDecryptSuccessCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullDecryptFailureCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullTxPacketSuccessCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullTxPacketFailureCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullRxPacketSuccessCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ullRxPacketFailureCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class DOT11_PER_MSDU_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var uTransmittedFragmentCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uRetryCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uRTSSuccessCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uRTSFailureCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uACKFailureCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DOT11_PHY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1092, 4)

    class _PhySpecificAttributes_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        val HRDSSSAttributes: DOT11_HRDSSS_PHY_ATTRIBUTES get() = memberAt(0L)
        val OFDMAttributes: DOT11_OFDM_PHY_ATTRIBUTES get() = memberAt(0L)
        val ERPAttributes: DOT11_ERP_PHY_ATTRIBUTES get() = memberAt(0L)
    }

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var PhyType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bHardwarePhyState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bSoftwarePhyState: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var bCFPollable: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var uMPDUMaxLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TempType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var DiversitySupport: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val PhySpecificAttributes: _PhySpecificAttributes_e__Union get() = memberAt(24L)
    var uNumberSupportedPowerLevels: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val TxPowerLevels: CPointer<UIntVar> get() = arrayMemberAt(40L)
    var uNumDataRateMappingEntries: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val DataRateMappingEntries: CPointer<DOT11_DATA_RATE_MAPPING_ENTRY> get() = arrayMemberAt(76L)
    val SupportedDataRatesValue: DOT11_SUPPORTED_DATA_RATES_VALUE_V2 get() = memberAt(580L)
}

class DOT11_PHY_FRAME_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var ullTransmittedFrameCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullMulticastTransmittedFrameCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullFailedCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullRetryCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullMultipleRetryCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ullMaxTXLifetimeExceededCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ullTransmittedFragmentCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullRTSSuccessCount: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ullRTSFailureCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ullACKFailureCount: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ullReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ullMulticastReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var ullPromiscuousReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var ullMaxRXLifetimeExceededCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var ullFrameDuplicateCount: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var ullReceivedFragmentCount: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var ullPromiscuousReceivedFragmentCount: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var ullFCSErrorCount: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
}

class DOT11_PHY_FREQUENCY_ADOPTED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ulChannel: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ulFrequency: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ulPhyId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class DOT11_PHY_ID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dot11PhyId: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

class DOT11_PHY_STATE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uPhyId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bHardwarePhyState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bSoftwarePhyState: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

typealias DOT11_PHY_TYPE = Int

const val dot11_phy_type_unknown: Int = 0

const val dot11_phy_type_any: Int = 0

const val dot11_phy_type_fhss: Int = 1

const val dot11_phy_type_dsss: Int = 2

const val dot11_phy_type_irbaseband: Int = 3

const val dot11_phy_type_ofdm: Int = 4

const val dot11_phy_type_hrdsss: Int = 5

const val dot11_phy_type_erp: Int = 6

const val dot11_phy_type_ht: Int = 7

const val dot11_phy_type_vht: Int = 8

const val dot11_phy_type_dmg: Int = 9

const val dot11_phy_type_he: Int = 10

const val dot11_phy_type_eht: Int = 11

const val dot11_phy_type_IHV_start: Int = -2147483648

const val dot11_phy_type_IHV_end: Int = -1

class DOT11_PHY_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dot11PhyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bUseParameters: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var uProbeDelay: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uMinChannelTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uMaxChannelTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ChDescriptionType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var uChannelListSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ucChannelListBuffer: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class DOT11_PHY_TYPE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dot11PhyType: CPointer<IntVar> get() = arrayMemberAt(12L)
}

class DOT11_PMKID_CANDIDATE_LIST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uCandidateListSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uCandidateListOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DOT11_PMKID_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val PMKID: CPointer<UByteVar> get() = arrayMemberAt(6L)
    var uFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOT11_PMKID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PMKIDs: CPointer<DOT11_PMKID_ENTRY> get() = arrayMemberAt(12L)
}

class DOT11_PORT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val PeerMacAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var uSessionId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bPortControlled: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var bPortAuthorized: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DOT11_PORT_STATE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerMac: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var bOpen: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
}

class DOT11_POWER_MGMT_AUTO_MODE_ENABLED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var bEnabled: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class DOT11_POWER_MGMT_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dot11PowerMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uPowerSaveLevel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var usListenInterval: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var usAID: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var bReceiveDTIMs: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
}

class DOT11_POWER_MGMT_MODE_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var PowerSaveMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var uPowerSaveLevel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reason: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias DOT11_POWER_MODE = Int

const val dot11_power_mode_unknown: Int = 0

const val dot11_power_mode_active: Int = 1

const val dot11_power_mode_powersave: Int = 2

typealias DOT11_POWER_MODE_REASON = Int

const val dot11_power_mode_reason_no_change: Int = 0

const val dot11_power_mode_reason_noncompliant_AP: Int = 1

const val dot11_power_mode_reason_legacy_WFD_device: Int = 2

const val dot11_power_mode_reason_compliant_AP: Int = 3

const val dot11_power_mode_reason_compliant_WFD_device: Int = 4

const val dot11_power_mode_reason_others: Int = 5

class DOT11_PRIVACY_EXEMPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var usEtherType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usExemptionActionType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var usExemptionPacketType: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class DOT11_PRIVACY_EXEMPTION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PrivacyExemptionEntries: CPointer<DOT11_PRIVACY_EXEMPTION> get() = arrayMemberAt(12L)
}

class DOT11_PROVISION_DISCOVERY_REQUEST_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val ReceiverAddress: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DOT11_PROVISION_DISCOVERY_RESPONSE_SEND_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val ReceiverDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_QOS_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ucEnabledQoSProtocolFlags: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class DOT11_QOS_TX_DURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var uNominalMSDUSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uMinPHYRate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uDuration: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DOT11_QOS_TX_MEDIUM_TIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val dot11PeerAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ucQoSPriority: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var uMediumTimeAdmited: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias DOT11_RADIO_STATE = Int

const val dot11_radio_state_unknown: Int = 0

const val dot11_radio_state_on: Int = 1

const val dot11_radio_state_off: Int = 2

class DOT11_RATE_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 4)

    var uRateSetLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ucRateSet: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DOT11_RECEIVED_GO_NEGOTIATION_CONFIRMATION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DOT11_RECEIVED_GO_NEGOTIATION_REQUEST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var RequestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DOT11_RECEIVED_GO_NEGOTIATION_RESPONSE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ResponseContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DOT11_RECEIVED_INVITATION_REQUEST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val TransmitterDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var RequestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DOT11_RECEIVED_INVITATION_RESPONSE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val TransmitterDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOT11_RECEIVED_PROVISION_DISCOVERY_REQUEST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val TransmitterDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var RequestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DOT11_RECEIVED_PROVISION_DISCOVERY_RESPONSE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val TransmitterDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val BSSID: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOT11_RECV_EXTENSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dot11PhyType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lRSSI: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var lRSSIMin: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lRSSIMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var uRSSI: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ucPriority: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    var ucDataRate: UByte
        get() = memberAt<UByteVar>(41L).value
        set(value) {
            memberAt<UByteVar>(41L).value = value
        }
    val ucPeerMacAddress: CPointer<UByteVar> get() = arrayMemberAt(42L)
    var dwExtendedStatus: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var hWEPOffloadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hAuthOffloadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var usWEPAppliedMask: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var usWPAMSDUPriority: UShort
        get() = memberAt<UShortVar>(74L).value
        set(value) {
            memberAt<UShortVar>(74L).value = value
        }
    val dot11LowestIV48Counter: DOT11_IV48_COUNTER get() = memberAt(76L)
    var usDot11LeftRWBitMap: UShort
        get() = memberAt<UShortVar>(84L).value
        set(value) {
            memberAt<UShortVar>(84L).value = value
        }
    val dot11HighestIV48Counter: DOT11_IV48_COUNTER get() = memberAt(88L)
    var usDot11RightRWBitMap: UShort
        get() = memberAt<UShortVar>(96L).value
        set(value) {
            memberAt<UShortVar>(96L).value = value
        }
    var usNumberOfMPDUsReceived: UShort
        get() = memberAt<UShortVar>(98L).value
        set(value) {
            memberAt<UShortVar>(98L).value = value
        }
    var usNumberOfFragments: UShort
        get() = memberAt<UShortVar>(100L).value
        set(value) {
            memberAt<UShortVar>(100L).value = value
        }
    val pNdisPackets: CPointer<COpaquePointerVar> get() = arrayMemberAt(104L)
}

class DOT11_RECV_EXTENSION_INFO_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dot11PhyType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lRSSI: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var uRSSI: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ucPriority: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var ucDataRate: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
    val ucPeerMacAddress: CPointer<UByteVar> get() = arrayMemberAt(34L)
    var dwExtendedStatus: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var hWEPOffloadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hAuthOffloadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var usWEPAppliedMask: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var usWPAMSDUPriority: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    val dot11LowestIV48Counter: DOT11_IV48_COUNTER get() = memberAt(68L)
    var usDot11LeftRWBitMap: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    val dot11HighestIV48Counter: DOT11_IV48_COUNTER get() = memberAt(80L)
    var usDot11RightRWBitMap: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    var usNumberOfMPDUsReceived: UShort
        get() = memberAt<UShortVar>(90L).value
        set(value) {
            memberAt<UShortVar>(90L).value = value
        }
    var usNumberOfFragments: UShort
        get() = memberAt<UShortVar>(92L).value
        set(value) {
            memberAt<UShortVar>(92L).value = value
        }
    val pNdisPackets: CPointer<COpaquePointerVar> get() = arrayMemberAt(96L)
}

class DOT11_RECV_SENSITIVITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ucDataRate: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var lRSSIMin: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lRSSIMax: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class DOT11_RECV_SENSITIVITY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dot11PhyType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var uPhyId: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val dot11RecvSensitivity: CPointer<DOT11_RECV_SENSITIVITY> get() = arrayMemberAt(12L)
}

class DOT11_REG_DOMAINS_SUPPORT_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11RegDomainValue: CPointer<DOT11_REG_DOMAIN_VALUE> get() = arrayMemberAt(8L)
}

class DOT11_REG_DOMAIN_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uRegDomainsSupportIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uRegDomainsSupportValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_RESET_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dot11ResetType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val dot11MacAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var bSetDefaultMIB: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
}

typealias DOT11_RESET_TYPE = Int

const val dot11_reset_type_phy: Int = 1

const val dot11_reset_type_mac: Int = 2

const val dot11_reset_type_phy_and_mac: Int = 3

class DOT11_ROAMING_COMPLETION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_ROAMING_START_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val AdhocBSSID: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val AdhocSSID: DOT11_SSID get() = memberAt(12L)
    var uRoamingReason: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DOT11_RSSI_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dot11PhyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uRSSIMin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uRSSIMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DOT11_SCAN_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var dot11BSSType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val dot11BSSID: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val dot11SSID: DOT11_SSID get() = memberAt(12L)
    var dot11ScanType: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var bRestrictedScan: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var bUseRequestIE: UByte
        get() = memberAt<UByteVar>(53L).value
        set(value) {
            memberAt<UByteVar>(53L).value = value
        }
    var uRequestIDsOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var uNumOfRequestIDs: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var uPhyTypesOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var uNumOfPhyTypes: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(80L)
}

class DOT11_SCAN_REQUEST_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dot11BSSType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val dot11BSSID: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var dot11ScanType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var bRestrictedScan: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var udot11SSIDsOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uNumOfdot11SSIDs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var bUseRequestIE: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var uRequestIDsOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uNumOfRequestIDs: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uPhyTypeInfosOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var uNumOfPhyTypeInfos: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(56L)
}

typealias DOT11_SCAN_TYPE = Int

const val dot11_scan_type_active: Int = 1

const val dot11_scan_type_passive: Int = 2

const val dot11_scan_type_auto: Int = 3

const val dot11_scan_type_forced: Int = -2147483648

class DOT11_SECURITY_PACKET_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    val PeerMac: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var usEtherType: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DOT11_SEND_GO_NEGOTIATION_CONFIRMATION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ResponseContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Status: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var GroupCapability: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    val GroupID: DOT11_WFD_GROUP_ID get() = memberAt(32L)
    var bUseGroupID: UByte
        get() = memberAt<UByteVar>(76L).value
        set(value) {
            memberAt<UByteVar>(76L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
}

class DOT11_SEND_GO_NEGOTIATION_REQUEST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val GroupOwnerIntent: DOT11_WFD_GO_INTENT get() = memberAt(16L)
    val MinimumConfigTimeout: DOT11_WFD_CONFIGURATION_TIMEOUT get() = memberAt(17L)
    val IntendedInterfaceAddress: CPointer<UByteVar> get() = arrayMemberAt(19L)
    var GroupCapability: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DOT11_SEND_GO_NEGOTIATION_RESPONSE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var RequestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Status: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    val GroupOwnerIntent: DOT11_WFD_GO_INTENT get() = memberAt(29L)
    val MinimumConfigTimeout: DOT11_WFD_CONFIGURATION_TIMEOUT get() = memberAt(30L)
    val IntendedInterfaceAddress: CPointer<UByteVar> get() = arrayMemberAt(32L)
    var GroupCapability: UByte
        get() = memberAt<UByteVar>(38L).value
        set(value) {
            memberAt<UByteVar>(38L).value = value
        }
    val GroupID: DOT11_WFD_GROUP_ID get() = memberAt(40L)
    var bUseGroupID: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class DOT11_SEND_INVITATION_REQUEST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(5L)
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val MinimumConfigTimeout: DOT11_WFD_CONFIGURATION_TIMEOUT get() = memberAt(16L)
    val InvitationFlags: DOT11_WFD_INVITATION_FLAGS get() = memberAt(18L)
    val GroupBSSID: CPointer<UByteVar> get() = arrayMemberAt(19L)
    var bUseGroupBSSID: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    val OperatingChannel: DOT11_WFD_CHANNEL get() = memberAt(26L)
    var bUseSpecifiedOperatingChannel: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
    val GroupID: DOT11_WFD_GROUP_ID get() = memberAt(32L)
    var bLocalGO: UByte
        get() = memberAt<UByteVar>(76L).value
        set(value) {
            memberAt<UByteVar>(76L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
}

class DOT11_SEND_INVITATION_RESPONSE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val ReceiverDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var RequestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Status: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    val MinimumConfigTimeout: DOT11_WFD_CONFIGURATION_TIMEOUT get() = memberAt(29L)
    val GroupBSSID: CPointer<UByteVar> get() = arrayMemberAt(31L)
    var bUseGroupBSSID: UByte
        get() = memberAt<UByteVar>(37L).value
        set(value) {
            memberAt<UByteVar>(37L).value = value
        }
    val OperatingChannel: DOT11_WFD_CHANNEL get() = memberAt(38L)
    var bUseSpecifiedOperatingChannel: UByte
        get() = memberAt<UByteVar>(43L).value
        set(value) {
            memberAt<UByteVar>(43L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DOT11_SEND_PROVISION_DISCOVERY_REQUEST_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val PeerDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(5L)
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var GroupCapability: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val GroupID: DOT11_WFD_GROUP_ID get() = memberAt(20L)
    var bUseGroupID: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class DOT11_SEND_PROVISION_DISCOVERY_RESPONSE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val ReceiverDeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var DialogToken: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var RequestContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uSendTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DOT11_SSID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var uSSIDLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ucSSID: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DOT11_SSID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val SSIDs: CPointer<DOT11_SSID> get() = arrayMemberAt(12L)
}

class DOT11_START_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var uStartFailureTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val OperationalRateSet: DOT11_RATE_SET get() = memberAt(4L)
    var uChCenterFrequency: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val dot11BSSDescription: DOT11_BSS_DESCRIPTION get() = memberAt(144L)
}

class DOT11_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(400, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ullFourWayHandshakeFailures: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullTKIPCounterMeasuresInvoked: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullReserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val MacUcastCounters: DOT11_MAC_FRAME_STATISTICS get() = memberAt(32L)
    val MacMcastCounters: DOT11_MAC_FRAME_STATISTICS get() = memberAt(144L)
    val PhyCounters: CPointer<DOT11_PHY_FRAME_STATISTICS> get() = arrayMemberAt(256L)
}

class DOT11_STATUS_INDICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uStatusType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ndisStatus: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DOT11_STOP_AP_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ulReason: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DOT11_SUPPORTED_ANTENNA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var uAntennaListIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bSupportedAntenna: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class DOT11_SUPPORTED_ANTENNA_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11SupportedAntenna: CPointer<DOT11_SUPPORTED_ANTENNA> get() = arrayMemberAt(8L)
}

class DOT11_SUPPORTED_DATA_RATES_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val ucSupportedTxDataRatesValue: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val ucSupportedRxDataRatesValue: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DOT11_SUPPORTED_DATA_RATES_VALUE_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(510, 1)

    val ucSupportedTxDataRatesValue: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val ucSupportedRxDataRatesValue: CPointer<UByteVar> get() = arrayMemberAt(255L)
}

class DOT11_SUPPORTED_DSSS_CHANNEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var uChannel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DOT11_SUPPORTED_DSSS_CHANNEL_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11SupportedDSSSChannel: CPointer<DOT11_SUPPORTED_DSSS_CHANNEL> get() = arrayMemberAt(8L)
}

class DOT11_SUPPORTED_OFDM_FREQUENCY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var uCenterFrequency: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DOT11_SUPPORTED_OFDM_FREQUENCY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11SupportedOFDMFrequency: CPointer<DOT11_SUPPORTED_OFDM_FREQUENCY> get() = arrayMemberAt(8L)
}

class DOT11_SUPPORTED_PHY_TYPES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11PHYType: CPointer<IntVar> get() = arrayMemberAt(8L)
}

class DOT11_SUPPORTED_POWER_LEVELS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var uNumOfSupportedPowerLevels: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val uTxPowerLevelValues: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

typealias DOT11_TEMP_TYPE = Int

const val dot11_temp_type_unknown: Int = 0

const val dot11_temp_type_1: Int = 1

const val dot11_temp_type_2: Int = 2

class DOT11_TKIPMIC_FAILURE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var bDefaultKeyFailure: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var uKeyIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PeerMac: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DOT11_UPDATE_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dot11UpdateIEOp: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var uBufferLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias DOT11_UPDATE_IE_OP = Int

const val dot11_update_ie_op_create_replace: Int = 1

const val dot11_update_ie_op_delete: Int = 2

class DOT11_VENUEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var VenueGroup: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var VenueType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class DOT11_VWIFI_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Combinations: CPointer<DOT11_VWIFI_COMBINATION> get() = arrayMemberAt(8L)
}

class DOT11_VWIFI_COMBINATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumInfrastructure: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uNumAdhoc: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uNumSoftAP: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DOT11_VWIFI_COMBINATION_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumInfrastructure: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uNumAdhoc: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uNumSoftAP: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uNumVirtualStation: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DOT11_VWIFI_COMBINATION_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumInfrastructure: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uNumAdhoc: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uNumSoftAP: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uNumVirtualStation: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uNumWFDGroup: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_WEP_OFFLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hOffloadContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hOffload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dot11OffloadType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwAlgorithm: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var bRowIsOutbound: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var bUseDefault: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val ucMacAddress: CPointer<UByteVar> get() = arrayMemberAt(40L)
    var uNumOfRWsOnPeer: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var uNumOfRWsOnMe: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val dot11IV48Counters: CPointer<DOT11_IV48_COUNTER> get() = arrayMemberAt(56L)
    val usDot11RWBitMaps: CPointer<UShortVar> get() = arrayMemberAt(184L)
    var usKeyLength: UShort
        get() = memberAt<UShortVar>(216L).value
        set(value) {
            memberAt<UShortVar>(216L).value = value
        }
    val ucKey: CPointer<UByteVar> get() = arrayMemberAt(218L)
}

class DOT11_WEP_UPLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dot11OffloadType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hOffload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uNumOfRWsUsed: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val dot11IV48Counters: CPointer<DOT11_IV48_COUNTER> get() = arrayMemberAt(20L)
    val usDot11RWBitMaps: CPointer<UShortVar> get() = arrayMemberAt(148L)
}

class DOT11_WFD_ADDITIONAL_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uBeaconIEsOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uBeaconIEsLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uProbeResponseIEsOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uProbeResponseIEsLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uDefaultRequestIEsOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uDefaultRequestIEsLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOT11_WFD_ADVERTISED_SERVICE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    var AdvertisementID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ConfigMethods: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ServiceNameLength: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    val ServiceName: CPointer<UByteVar> get() = arrayMemberAt(7L)
}

class DOT11_WFD_ADVERTISED_SERVICE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    var ServiceCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val AdvertisedService: CPointer<DOT11_WFD_ADVERTISED_SERVICE_DESCRIPTOR> get() = arrayMemberAt(4L)
}

class DOT11_WFD_ADVERTISEMENT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var AdvertisementID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ServiceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DOT11_WFD_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumConcurrentGORole: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uNumConcurrentClientRole: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var WPSVersionsSupported: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bServiceDiscoverySupported: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var bClientDiscoverabilitySupported: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var bInfrastructureManagementSupported: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var uMaxSecondaryDeviceTypeListSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val DeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(24L)
    var uInterfaceAddressListCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pInterfaceAddressList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var uNumSupportedCountryOrRegionStrings: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pSupportedCountryOrRegionStrings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var uDiscoveryFilterListSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var uGORoleClientTableSize: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class DOT11_WFD_CHANNEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    val CountryRegionString: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var OperatingClass: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ChannelNumber: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class DOT11_WFD_CONFIGURATION_TIMEOUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var GOTimeout: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ClientTimeout: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class DOT11_WFD_DEVICE_CAPABILITY_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var bServiceDiscoveryEnabled: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bClientDiscoverabilityEnabled: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bConcurrentOperationSupported: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bInfrastructureManagementEnabled: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bDeviceLimitReached: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bInvitationProcedureEnabled: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var WPSVersionsEnabled: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DOT11_WFD_DEVICE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var uPhyId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PhySpecificInfo: DOT11_BSS_ENTRY_PHY_SPECIFIC_INFO get() = memberAt(4L)
    val dot11BSSID: CPointer<UByteVar> get() = arrayMemberAt(16L)
    var dot11BSSType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val TransmitterAddress: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var lRSSI: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var uLinkQuality: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var usBeaconPeriod: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var ullTimestamp: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullBeaconHostTimestamp: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ullProbeResponseHostTimestamp: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var usCapabilityInformation: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var uBeaconIEsOffset: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var uBeaconIEsLength: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var uProbeResponseIEsOffset: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var uProbeResponseIEsLength: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class DOT11_WFD_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val DeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var ConfigMethods: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val PrimaryDeviceType: DOT11_WFD_DEVICE_TYPE get() = memberAt(12L)
    val DeviceName: DOT11_WPS_DEVICE_NAME get() = memberAt(20L)
}

class DOT11_WFD_DEVICE_LISTEN_CHANNEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var ChannelNumber: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class DOT11_WFD_DEVICE_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var CategoryID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var SubCategoryID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val OUI: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DOT11_WFD_DISCOVER_COMPLETE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var Status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uListOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uListLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DOT11_WFD_DISCOVER_DEVICE_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val DeviceID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var ucBitmask: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    val GroupSSID: DOT11_SSID get() = memberAt(8L)
}

class DOT11_WFD_DISCOVER_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var DiscoverType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ScanType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var uDiscoverTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uDeviceFilterListOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uNumDeviceFilters: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uIEsOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uIEsLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var bForceScanLegacyNetworks: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
}

typealias DOT11_WFD_DISCOVER_TYPE = Int

const val dot11_wfd_discover_type_scan_only: Int = 1

const val dot11_wfd_discover_type_find_only: Int = 2

const val dot11_wfd_discover_type_auto: Int = 3

const val dot11_wfd_discover_type_scan_social_channels: Int = 4

const val dot11_wfd_discover_type_forced: Int = -2147483648

class DOT11_WFD_GO_INTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class DOT11_WFD_GROUP_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val DeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val SSID: DOT11_SSID get() = memberAt(8L)
}

class DOT11_WFD_GROUP_JOIN_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val GOOperatingChannel: DOT11_WFD_CHANNEL get() = memberAt(4L)
    var GOConfigTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bInGroupFormation: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var bWaitForWPSReady: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class DOT11_WFD_GROUP_OWNER_CAPABILITY_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var bPersistentGroupEnabled: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bIntraBSSDistributionSupported: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bCrossConnectionSupported: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bPersistentReconnectSupported: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bGroupFormationEnabled: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var uMaximumGroupLimit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DOT11_WFD_GROUP_OWNER_CAPABILITY_CONFIG_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var bPersistentGroupEnabled: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bIntraBSSDistributionSupported: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bCrossConnectionSupported: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bPersistentReconnectSupported: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bGroupFormationEnabled: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var uMaximumGroupLimit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bEapolKeyIpAddressAllocationSupported: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class DOT11_WFD_GROUP_START_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    val AdvertisedOperatingChannel: DOT11_WFD_CHANNEL get() = memberAt(4L)
}

class DOT11_WFD_INVITATION_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

typealias DOT11_WFD_SCAN_TYPE = Int

const val dot11_wfd_scan_type_active: Int = 1

const val dot11_wfd_scan_type_passive: Int = 2

const val dot11_wfd_scan_type_auto: Int = 3

class DOT11_WFD_SECONDARY_DEVICE_TYPE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: windows.win32.networkmanagement.ndis.NDIS_OBJECT_HEADER get() = memberAt(0L)
    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val SecondaryDeviceTypes: CPointer<DOT11_WFD_DEVICE_TYPE> get() = arrayMemberAt(12L)
}

class DOT11_WFD_SERVICE_HASH_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var ServiceHashCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val ServiceHash: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class DOT11_WFD_SESSION_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var SessionID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SessionAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DOT11_WFD_SESSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(146, 2)

    var uSessionInfoLength: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val ucSessionInfo: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class DOT11_WME_AC_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var ucAccessCategoryIndex: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ucAIFSN: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ucECWmin: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ucECWmax: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var usTXOPLimit: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class DOT11_WME_AC_PARAMETERS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var uNumOfEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTotalNumOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dot11WMEACParameters: CPointer<DOT11_WME_AC_PARAMETERS> get() = arrayMemberAt(8L)
}

class DOT11_WME_UPDATE_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var uParamElemMinBeaconIntervals: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uWMEInfoElemOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var uWMEInfoElemLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var uWMEParamElemOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var uWMEParamElemLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ucBuffer: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class DOT11_WPA_TSC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dot11OffloadType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hOffload: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val dot11IV48Counter: DOT11_IV48_COUNTER get() = memberAt(16L)
}

typealias DOT11_WPS_CONFIG_METHOD = Int

const val DOT11_WPS_CONFIG_METHOD_NULL: Int = 0

const val DOT11_WPS_CONFIG_METHOD_DISPLAY: Int = 8

const val DOT11_WPS_CONFIG_METHOD_NFC_TAG: Int = 32

const val DOT11_WPS_CONFIG_METHOD_NFC_INTERFACE: Int = 64

const val DOT11_WPS_CONFIG_METHOD_PUSHBUTTON: Int = 128

const val DOT11_WPS_CONFIG_METHOD_KEYPAD: Int = 256

const val DOT11_WPS_CONFIG_METHOD_WFDS_DEFAULT: Int = 4096

class DOT11_WPS_DEVICE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var uDeviceNameLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ucDeviceName: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias DOT11_WPS_DEVICE_PASSWORD_ID = Int

const val DOT11_WPS_PASSWORD_ID_DEFAULT: Int = 0

const val DOT11_WPS_PASSWORD_ID_USER_SPECIFIED: Int = 1

const val DOT11_WPS_PASSWORD_ID_MACHINE_SPECIFIED: Int = 2

const val DOT11_WPS_PASSWORD_ID_REKEY: Int = 3

const val DOT11_WPS_PASSWORD_ID_PUSHBUTTON: Int = 4

const val DOT11_WPS_PASSWORD_ID_REGISTRAR_SPECIFIED: Int = 5

const val DOT11_WPS_PASSWORD_ID_NFC_CONNECTION_HANDOVER: Int = 7

const val DOT11_WPS_PASSWORD_ID_WFD_SERVICES: Int = 8

const val DOT11_WPS_PASSWORD_ID_OOB_RANGE_MIN: Int = 16

const val DOT11_WPS_PASSWORD_ID_OOB_RANGE_MAX: Int = 65535

val Dot11AdHocManager: CValue<GUID> get() = guidOf(0xdd06a84fu, 0x83bdu, 0x4d01u, 0x8ab92389fea0869euL)

private fun abiIDot11AdHocInterface_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocInterface_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDot11AdHocInterface_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDot11AdHocInterface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceSignature(pSignature: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_3(ptr, pSignature))
    fun GetDeviceSignature(pSignature: CValuesRef<*>?): Int = memScoped { GetDeviceSignature(pSignature?.getPointer(this)) }
    fun GetFriendlyName(ppszName: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_4(ptr, ppszName))
    fun GetFriendlyName(ppszName: CValuesRef<*>?): Int = memScoped { GetFriendlyName(ppszName?.getPointer(this)) }
    fun IsDot11d(pf11d: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_5(ptr, pf11d))
    fun IsDot11d(pf11d: CValuesRef<*>?): Int = memScoped { IsDot11d(pf11d?.getPointer(this)) }
    fun IsAdHocCapable(pfAdHocCapable: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_6(ptr, pfAdHocCapable))
    fun IsAdHocCapable(pfAdHocCapable: CValuesRef<*>?): Int = memScoped { IsAdHocCapable(pfAdHocCapable?.getPointer(this)) }
    fun IsRadioOn(pfIsRadioOn: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_7(ptr, pfIsRadioOn))
    fun IsRadioOn(pfIsRadioOn: CValuesRef<*>?): Int = memScoped { IsRadioOn(pfIsRadioOn?.getPointer(this)) }
    fun GetActiveNetwork(ppNetwork: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_8(ptr, ppNetwork))
    fun GetActiveNetwork(ppNetwork: CValuesRef<*>?): Int = memScoped { GetActiveNetwork(ppNetwork?.getPointer(this)) }
    fun GetIEnumSecuritySettings(ppEnum: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_9(ptr, ppEnum))
    fun GetIEnumSecuritySettings(ppEnum: CValuesRef<*>?): Int = memScoped { GetIEnumSecuritySettings(ppEnum?.getPointer(this)) }
    fun GetIEnumDot11AdHocNetworks(pFilterGuid: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_10(ptr, pFilterGuid, ppEnum))
    fun GetIEnumDot11AdHocNetworks(pFilterGuid: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { GetIEnumDot11AdHocNetworks(pFilterGuid?.getPointer(this), ppEnum?.getPointer(this)) }
    fun GetStatus(pState: CPointer<*>?): Int = checkHresult(abiIDot11AdHocInterface_11(ptr, pState))
    fun GetStatus(pState: CValuesRef<*>?): Int = memScoped { GetStatus(pState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2bu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocInterfaceImpl {
    fun GetDeviceSignature(pSignature: COpaquePointer?): Int
    fun GetFriendlyName(ppszName: COpaquePointer?): Int
    fun IsDot11d(pf11d: COpaquePointer?): Int
    fun IsAdHocCapable(pfAdHocCapable: COpaquePointer?): Int
    fun IsRadioOn(pfIsRadioOn: COpaquePointer?): Int
    fun GetActiveNetwork(ppNetwork: COpaquePointer?): Int
    fun GetIEnumSecuritySettings(ppEnum: COpaquePointer?): Int
    fun GetIEnumDot11AdHocNetworks(pFilterGuid: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun GetStatus(pState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2bu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc2bu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).GetDeviceSignature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).GetFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).IsDot11d(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).IsAdHocCapable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).IsRadioOn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).GetActiveNetwork(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).GetIEnumSecuritySettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).GetIEnumDot11AdHocNetworks(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocInterfaceImpl).GetStatus(a0) } },
            ))
        }
    }
}

private fun abiIDot11AdHocInterfaceNotificationSink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDot11AdHocInterfaceNotificationSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnectionStatusChange(eStatus: Int): Int = checkHresult(abiIDot11AdHocInterfaceNotificationSink_3(ptr, eStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2fu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocInterfaceNotificationSinkImpl {
    fun OnConnectionStatusChange(eStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2fu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc2fu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDot11AdHocInterfaceNotificationSinkImpl).OnConnectionStatusChange(a0) } },
            ))
        }
    }
}

private fun abiIDot11AdHocManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5), address(a6))

private fun abiIDot11AdHocManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: UByte): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIDot11AdHocManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDot11AdHocManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDot11AdHocManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateNetwork(Name: CPointer<*>?, Password: CPointer<*>?, GeographicalId: Int, pInterface: CPointer<*>?, pSecurity: CPointer<*>?, pContextGuid: CPointer<*>?, pIAdHoc: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManager_3(ptr, Name, Password, GeographicalId, pInterface, pSecurity, pContextGuid, pIAdHoc))
    fun CreateNetwork(Name: CValuesRef<*>?, Password: CValuesRef<*>?, GeographicalId: Int, pInterface: CValuesRef<*>?, pSecurity: CValuesRef<*>?, pContextGuid: CValuesRef<*>?, pIAdHoc: CValuesRef<*>?): Int = memScoped { CreateNetwork(Name?.getPointer(this), Password?.getPointer(this), GeographicalId, pInterface?.getPointer(this), pSecurity?.getPointer(this), pContextGuid?.getPointer(this), pIAdHoc?.getPointer(this)) }
    fun CommitCreatedNetwork(pIAdHoc: CPointer<*>?, fSaveProfile: UByte, fMakeSavedProfileUserSpecific: UByte): Int = checkHresult(abiIDot11AdHocManager_4(ptr, pIAdHoc, fSaveProfile, fMakeSavedProfileUserSpecific))
    fun CommitCreatedNetwork(pIAdHoc: CValuesRef<*>?, fSaveProfile: UByte, fMakeSavedProfileUserSpecific: UByte): Int = memScoped { CommitCreatedNetwork(pIAdHoc?.getPointer(this), fSaveProfile, fMakeSavedProfileUserSpecific) }
    fun GetIEnumDot11AdHocNetworks(pContextGuid: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManager_5(ptr, pContextGuid, ppEnum))
    fun GetIEnumDot11AdHocNetworks(pContextGuid: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { GetIEnumDot11AdHocNetworks(pContextGuid?.getPointer(this), ppEnum?.getPointer(this)) }
    fun GetIEnumDot11AdHocInterfaces(ppEnum: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManager_6(ptr, ppEnum))
    fun GetIEnumDot11AdHocInterfaces(ppEnum: CValuesRef<*>?): Int = memScoped { GetIEnumDot11AdHocInterfaces(ppEnum?.getPointer(this)) }
    fun GetNetwork(NetworkSignature: CPointer<*>?, pNetwork: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManager_7(ptr, NetworkSignature, pNetwork))
    fun GetNetwork(NetworkSignature: CValuesRef<*>?, pNetwork: CValuesRef<*>?): Int = memScoped { GetNetwork(NetworkSignature?.getPointer(this), pNetwork?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc26u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocManagerImpl {
    fun CreateNetwork(Name: COpaquePointer?, Password: COpaquePointer?, GeographicalId: Int, pInterface: COpaquePointer?, pSecurity: COpaquePointer?, pContextGuid: COpaquePointer?, pIAdHoc: COpaquePointer?): Int
    fun CommitCreatedNetwork(pIAdHoc: COpaquePointer?, fSaveProfile: UByte, fMakeSavedProfileUserSpecific: UByte): Int
    fun GetIEnumDot11AdHocNetworks(pContextGuid: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun GetIEnumDot11AdHocInterfaces(ppEnum: COpaquePointer?): Int
    fun GetNetwork(NetworkSignature: COpaquePointer?, pNetwork: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc26u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc26u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerImpl).CreateNetwork(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: UByte -> implemented(self) { (it as IDot11AdHocManagerImpl).CommitCreatedNetwork(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerImpl).GetIEnumDot11AdHocNetworks(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerImpl).GetIEnumDot11AdHocInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerImpl).GetNetwork(a0, a1) } },
            ))
        }
    }
}

private fun abiIDot11AdHocManagerNotificationSink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocManagerNotificationSink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocManagerNotificationSink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocManagerNotificationSink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDot11AdHocManagerNotificationSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNetworkAdd(pIAdHocNetwork: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManagerNotificationSink_3(ptr, pIAdHocNetwork))
    fun OnNetworkAdd(pIAdHocNetwork: CValuesRef<*>?): Int = memScoped { OnNetworkAdd(pIAdHocNetwork?.getPointer(this)) }
    fun OnNetworkRemove(Signature: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManagerNotificationSink_4(ptr, Signature))
    fun OnNetworkRemove(Signature: CValuesRef<*>?): Int = memScoped { OnNetworkRemove(Signature?.getPointer(this)) }
    fun OnInterfaceAdd(pIAdHocInterface: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManagerNotificationSink_5(ptr, pIAdHocInterface))
    fun OnInterfaceAdd(pIAdHocInterface: CValuesRef<*>?): Int = memScoped { OnInterfaceAdd(pIAdHocInterface?.getPointer(this)) }
    fun OnInterfaceRemove(Signature: CPointer<*>?): Int = checkHresult(abiIDot11AdHocManagerNotificationSink_6(ptr, Signature))
    fun OnInterfaceRemove(Signature: CValuesRef<*>?): Int = memScoped { OnInterfaceRemove(Signature?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc27u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocManagerNotificationSinkImpl {
    fun OnNetworkAdd(pIAdHocNetwork: COpaquePointer?): Int
    fun OnNetworkRemove(Signature: COpaquePointer?): Int
    fun OnInterfaceAdd(pIAdHocInterface: COpaquePointer?): Int
    fun OnInterfaceRemove(Signature: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc27u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc27u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerNotificationSinkImpl).OnNetworkAdd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerNotificationSinkImpl).OnNetworkRemove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerNotificationSinkImpl).OnInterfaceAdd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocManagerNotificationSinkImpl).OnInterfaceRemove(a0) } },
            ))
        }
    }
}

private fun abiIDot11AdHocNetwork_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDot11AdHocNetwork_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDot11AdHocNetwork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocNetwork_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UByte, a3: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3.toInt())

private fun abiIDot11AdHocNetwork_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDot11AdHocNetwork(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(eStatus: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_3(ptr, eStatus))
    fun GetStatus(eStatus: CValuesRef<*>?): Int = memScoped { GetStatus(eStatus?.getPointer(this)) }
    fun GetSSID(ppszwSSID: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_4(ptr, ppszwSSID))
    fun GetSSID(ppszwSSID: CValuesRef<*>?): Int = memScoped { GetSSID(ppszwSSID?.getPointer(this)) }
    fun HasProfile(pf11d: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_5(ptr, pf11d))
    fun HasProfile(pf11d: CValuesRef<*>?): Int = memScoped { HasProfile(pf11d?.getPointer(this)) }
    fun GetProfileName(ppszwProfileName: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_6(ptr, ppszwProfileName))
    fun GetProfileName(ppszwProfileName: CValuesRef<*>?): Int = memScoped { GetProfileName(ppszwProfileName?.getPointer(this)) }
    fun DeleteProfile(): Int = checkHresult(abiIDot11AdHocNetwork_7(ptr))
    fun GetSignalQuality(puStrengthValue: CPointer<*>?, puStrengthMax: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_8(ptr, puStrengthValue, puStrengthMax))
    fun GetSignalQuality(puStrengthValue: CValuesRef<*>?, puStrengthMax: CValuesRef<*>?): Int = memScoped { GetSignalQuality(puStrengthValue?.getPointer(this), puStrengthMax?.getPointer(this)) }
    fun GetSecuritySetting(pAdHocSecuritySetting: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_9(ptr, pAdHocSecuritySetting))
    fun GetSecuritySetting(pAdHocSecuritySetting: CValuesRef<*>?): Int = memScoped { GetSecuritySetting(pAdHocSecuritySetting?.getPointer(this)) }
    fun GetContextGuid(pContextGuid: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_10(ptr, pContextGuid))
    fun GetContextGuid(pContextGuid: CValuesRef<*>?): Int = memScoped { GetContextGuid(pContextGuid?.getPointer(this)) }
    fun GetSignature(pSignature: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_11(ptr, pSignature))
    fun GetSignature(pSignature: CValuesRef<*>?): Int = memScoped { GetSignature(pSignature?.getPointer(this)) }
    fun GetInterface(pAdHocInterface: CPointer<*>?): Int = checkHresult(abiIDot11AdHocNetwork_12(ptr, pAdHocInterface))
    fun GetInterface(pAdHocInterface: CValuesRef<*>?): Int = memScoped { GetInterface(pAdHocInterface?.getPointer(this)) }
    fun Connect(Passphrase: CPointer<*>?, GeographicalId: Int, fSaveProfile: UByte, fMakeSavedProfileUserSpecific: UByte): Int = checkHresult(abiIDot11AdHocNetwork_13(ptr, Passphrase, GeographicalId, fSaveProfile, fMakeSavedProfileUserSpecific))
    fun Connect(Passphrase: CValuesRef<*>?, GeographicalId: Int, fSaveProfile: UByte, fMakeSavedProfileUserSpecific: UByte): Int = memScoped { Connect(Passphrase?.getPointer(this), GeographicalId, fSaveProfile, fMakeSavedProfileUserSpecific) }
    fun Disconnect(): Int = checkHresult(abiIDot11AdHocNetwork_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc29u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocNetworkImpl {
    fun GetStatus(eStatus: COpaquePointer?): Int
    fun GetSSID(ppszwSSID: COpaquePointer?): Int
    fun HasProfile(pf11d: COpaquePointer?): Int
    fun GetProfileName(ppszwProfileName: COpaquePointer?): Int
    fun DeleteProfile(): Int
    fun GetSignalQuality(puStrengthValue: COpaquePointer?, puStrengthMax: COpaquePointer?): Int
    fun GetSecuritySetting(pAdHocSecuritySetting: COpaquePointer?): Int
    fun GetContextGuid(pContextGuid: COpaquePointer?): Int
    fun GetSignature(pSignature: COpaquePointer?): Int
    fun GetInterface(pAdHocInterface: COpaquePointer?): Int
    fun Connect(Passphrase: COpaquePointer?, GeographicalId: Int, fSaveProfile: UByte, fMakeSavedProfileUserSpecific: UByte): Int
    fun Disconnect(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc29u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc29u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetSSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).HasProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetProfileName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).DeleteProfile() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetSignalQuality(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetSecuritySetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetContextGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetSignature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).GetInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UByte, a3: UByte -> implemented(self) { (it as IDot11AdHocNetworkImpl).Connect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDot11AdHocNetworkImpl).Disconnect() } },
            ))
        }
    }
}

private fun abiIDot11AdHocNetworkNotificationSink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDot11AdHocNetworkNotificationSink_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDot11AdHocNetworkNotificationSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStatusChange(eStatus: Int): Int = checkHresult(abiIDot11AdHocNetworkNotificationSink_3(ptr, eStatus))
    fun OnConnectFail(eFailReason: Int): Int = checkHresult(abiIDot11AdHocNetworkNotificationSink_4(ptr, eFailReason))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2au, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocNetworkNotificationSinkImpl {
    fun OnStatusChange(eStatus: Int): Int
    fun OnConnectFail(eFailReason: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2au, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc2au, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDot11AdHocNetworkNotificationSinkImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDot11AdHocNetworkNotificationSinkImpl).OnConnectFail(a0) } },
            ))
        }
    }
}

private fun abiIDot11AdHocSecuritySettings_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDot11AdHocSecuritySettings_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDot11AdHocSecuritySettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDot11AuthAlgorithm(pAuth: CPointer<*>?): Int = checkHresult(abiIDot11AdHocSecuritySettings_3(ptr, pAuth))
    fun GetDot11AuthAlgorithm(pAuth: CValuesRef<*>?): Int = memScoped { GetDot11AuthAlgorithm(pAuth?.getPointer(this)) }
    fun GetDot11CipherAlgorithm(pCipher: CPointer<*>?): Int = checkHresult(abiIDot11AdHocSecuritySettings_4(ptr, pCipher))
    fun GetDot11CipherAlgorithm(pCipher: CValuesRef<*>?): Int = memScoped { GetDot11CipherAlgorithm(pCipher?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2eu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IDot11AdHocSecuritySettingsImpl {
    fun GetDot11AuthAlgorithm(pAuth: COpaquePointer?): Int
    fun GetDot11CipherAlgorithm(pCipher: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2eu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc2eu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocSecuritySettingsImpl).GetDot11AuthAlgorithm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDot11AdHocSecuritySettingsImpl).GetDot11CipherAlgorithm(a0) } },
            ))
        }
    }
}

private fun abiIEnumDot11AdHocInterfaces_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDot11AdHocInterfaces_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDot11AdHocInterfaces_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDot11AdHocInterfaces_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDot11AdHocInterfaces(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cElt: UInt, rgElt: CPointer<*>?, pcEltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDot11AdHocInterfaces_3(ptr, cElt, rgElt, pcEltFetched))
    fun Next(cElt: UInt, rgElt: CValuesRef<*>?, pcEltFetched: CValuesRef<*>?): Int = memScoped { Next(cElt, rgElt?.getPointer(this), pcEltFetched?.getPointer(this)) }
    fun Skip(cElt: UInt): Int = checkHresult(abiIEnumDot11AdHocInterfaces_4(ptr, cElt))
    fun Reset(): Int = checkHresult(abiIEnumDot11AdHocInterfaces_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDot11AdHocInterfaces_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2cu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IEnumDot11AdHocInterfacesImpl {
    fun Next(cElt: UInt, rgElt: COpaquePointer?, pcEltFetched: COpaquePointer?): Int
    fun Skip(cElt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2cu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc2cu, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocInterfacesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDot11AdHocInterfacesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocInterfacesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocInterfacesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDot11AdHocNetworks_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDot11AdHocNetworks_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDot11AdHocNetworks_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDot11AdHocNetworks_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDot11AdHocNetworks(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cElt: UInt, rgElt: CPointer<*>?, pcEltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDot11AdHocNetworks_3(ptr, cElt, rgElt, pcEltFetched))
    fun Next(cElt: UInt, rgElt: CValuesRef<*>?, pcEltFetched: CValuesRef<*>?): Int = memScoped { Next(cElt, rgElt?.getPointer(this), pcEltFetched?.getPointer(this)) }
    fun Skip(cElt: UInt): Int = checkHresult(abiIEnumDot11AdHocNetworks_4(ptr, cElt))
    fun Reset(): Int = checkHresult(abiIEnumDot11AdHocNetworks_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDot11AdHocNetworks_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc28u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IEnumDot11AdHocNetworksImpl {
    fun Next(cElt: UInt, rgElt: COpaquePointer?, pcEltFetched: COpaquePointer?): Int
    fun Skip(cElt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc28u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc28u, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocNetworksImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDot11AdHocNetworksImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocNetworksImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocNetworksImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumDot11AdHocSecuritySettings_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDot11AdHocSecuritySettings_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDot11AdHocSecuritySettings_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDot11AdHocSecuritySettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDot11AdHocSecuritySettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cElt: UInt, rgElt: CPointer<*>?, pcEltFetched: CPointer<*>?): Int = checkHresult(abiIEnumDot11AdHocSecuritySettings_3(ptr, cElt, rgElt, pcEltFetched))
    fun Next(cElt: UInt, rgElt: CValuesRef<*>?, pcEltFetched: CValuesRef<*>?): Int = memScoped { Next(cElt, rgElt?.getPointer(this), pcEltFetched?.getPointer(this)) }
    fun Skip(cElt: UInt): Int = checkHresult(abiIEnumDot11AdHocSecuritySettings_4(ptr, cElt))
    fun Reset(): Int = checkHresult(abiIEnumDot11AdHocSecuritySettings_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDot11AdHocSecuritySettings_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2du, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)
    }
}

interface IEnumDot11AdHocSecuritySettingsImpl {
    fun Next(cElt: UInt, rgElt: COpaquePointer?, pcEltFetched: COpaquePointer?): Int
    fun Skip(cElt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f10cc2du, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f10cc2du, 0xcf0du, 0x42a0u, 0xacbee2de7007384duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocSecuritySettingsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDot11AdHocSecuritySettingsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocSecuritySettingsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDot11AdHocSecuritySettingsImpl).Clone(a0) } },
            ))
        }
    }
}

class L2_NOTIFICATION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var NotificationSource: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NotificationCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val InterfaceGuid: GUID get() = memberAt(8L)
    var dwDataSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias ONEX_AUTH_IDENTITY = Int

const val OneXAuthIdentityNone: Int = 0

const val OneXAuthIdentityMachine: Int = 1

const val OneXAuthIdentityUser: Int = 2

const val OneXAuthIdentityExplicitUser: Int = 3

const val OneXAuthIdentityGuest: Int = 4

const val OneXAuthIdentityInvalid: Int = 5

class ONEX_AUTH_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var fUpdatePending: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val oneXConnProfile: ONEX_VARIABLE_BLOB get() = memberAt(4L)
    var authIdentity: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwQuarantineState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwSessionId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hUserToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val OneXUserProfile: ONEX_VARIABLE_BLOB get() = memberAt(40L)
    val Identity: ONEX_VARIABLE_BLOB get() = memberAt(48L)
    val UserName: ONEX_VARIABLE_BLOB get() = memberAt(56L)
    val Domain: ONEX_VARIABLE_BLOB get() = memberAt(64L)
}

typealias ONEX_AUTH_RESTART_REASON = Int

const val OneXRestartReasonPeerInitiated: Int = 0

const val OneXRestartReasonMsmInitiated: Int = 1

const val OneXRestartReasonOneXHeldStateTimeout: Int = 2

const val OneXRestartReasonOneXAuthTimeout: Int = 3

const val OneXRestartReasonOneXConfigurationChanged: Int = 4

const val OneXRestartReasonOneXUserChanged: Int = 5

const val OneXRestartReasonQuarantineStateChanged: Int = 6

const val OneXRestartReasonAltCredsTrial: Int = 7

const val OneXRestartReasonInvalid: Int = 8

typealias ONEX_AUTH_STATUS = Int

const val OneXAuthNotStarted: Int = 0

const val OneXAuthInProgress: Int = 1

const val OneXAuthNoAuthenticatorFound: Int = 2

const val OneXAuthSuccess: Int = 3

const val OneXAuthFailure: Int = 4

const val OneXAuthInvalid: Int = 5

class ONEX_EAP_ERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    var dwWinError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val type: windows.win32.security.extensibleauthenticationprotocol.EAP_METHOD_TYPE get() = memberAt(4L)
    var dwReasonCode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val rootCauseGuid: GUID get() = memberAt(24L)
    val repairGuid: GUID get() = memberAt(40L)
    val helpLinkGuid: GUID get() = memberAt(56L)
    var _bitfield: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val RootCauseString: ONEX_VARIABLE_BLOB get() = memberAt(76L)
    val RepairString: ONEX_VARIABLE_BLOB get() = memberAt(84L)
}

typealias ONEX_EAP_METHOD_BACKEND_SUPPORT = Int

const val OneXEapMethodBackendSupportUnknown: Int = 0

const val OneXEapMethodBackendSupported: Int = 1

const val OneXEapMethodBackendUnsupported: Int = 2

typealias ONEX_NOTIFICATION_TYPE = Int

const val OneXPublicNotificationBase: Int = 0

const val OneXNotificationTypeResultUpdate: Int = 1

const val OneXNotificationTypeAuthRestarted: Int = 2

const val OneXNotificationTypeEventInvalid: Int = 3

const val OneXNumNotifications: Int = 3

typealias ONEX_REASON_CODE = Int

const val ONEX_REASON_CODE_SUCCESS: Int = 0

const val ONEX_REASON_START: Int = 327680

const val ONEX_UNABLE_TO_IDENTIFY_USER: Int = 327681

const val ONEX_IDENTITY_NOT_FOUND: Int = 327682

const val ONEX_UI_DISABLED: Int = 327683

const val ONEX_UI_FAILURE: Int = 327684

const val ONEX_EAP_FAILURE_RECEIVED: Int = 327685

const val ONEX_AUTHENTICATOR_NO_LONGER_PRESENT: Int = 327686

const val ONEX_NO_RESPONSE_TO_IDENTITY: Int = 327687

const val ONEX_PROFILE_VERSION_NOT_SUPPORTED: Int = 327688

const val ONEX_PROFILE_INVALID_LENGTH: Int = 327689

const val ONEX_PROFILE_DISALLOWED_EAP_TYPE: Int = 327690

const val ONEX_PROFILE_INVALID_EAP_TYPE_OR_FLAG: Int = 327691

const val ONEX_PROFILE_INVALID_ONEX_FLAGS: Int = 327692

const val ONEX_PROFILE_INVALID_TIMER_VALUE: Int = 327693

const val ONEX_PROFILE_INVALID_SUPPLICANT_MODE: Int = 327694

const val ONEX_PROFILE_INVALID_AUTH_MODE: Int = 327695

const val ONEX_PROFILE_INVALID_EAP_CONNECTION_PROPERTIES: Int = 327696

const val ONEX_UI_CANCELLED: Int = 327697

const val ONEX_PROFILE_INVALID_EXPLICIT_CREDENTIALS: Int = 327698

const val ONEX_PROFILE_EXPIRED_EXPLICIT_CREDENTIALS: Int = 327699

const val ONEX_UI_NOT_PERMITTED: Int = 327700

class ONEX_RESULT_UPDATE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val oneXStatus: ONEX_STATUS get() = memberAt(0L)
    var BackendSupport: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fBackendEngaged: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val authParams: ONEX_VARIABLE_BLOB get() = memberAt(24L)
    val eapError: ONEX_VARIABLE_BLOB get() = memberAt(32L)
}

class ONEX_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var authStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwReason: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ONEX_USER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var authIdentity: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UserName: ONEX_VARIABLE_BLOB get() = memberAt(8L)
    val DomainName: ONEX_VARIABLE_BLOB get() = memberAt(16L)
}

class ONEX_VARIABLE_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RSNA_AKM_CIPHER_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var akm: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cipher: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias RSNA_AKM_SUITE = Int

const val rsna_akm_none: Int = 11276032

const val rsna_akm_1x: Int = 28053248

const val rsna_akm_psk: Int = 44830464

const val rsna_akm_ft_1x_sha256: Int = 61607680

const val rsna_akm_ft_psk_sha256: Int = 78384896

const val rsna_akm_1x_sha256: Int = 95162112

const val rsna_akm_psk_sha256: Int = 111939328

const val rsna_akm_tdls_sha256: Int = 128716544

const val rsna_akm_sae_pmk256: Int = 145493760

const val rsna_akm_ft_sae_pmk256: Int = 162270976

const val rsna_akm_peerkey_sha256: Int = 179048192

const val rsna_akm_1x_suite_b_sha256: Int = 195825408

const val rsna_akm_1x_suite_b_sha384: Int = 212602624

const val rsna_akm_ft_1x_sha384_cmp_256: Int = 229379840

const val rsna_akm_fils_1x_sha256: Int = 246157056

const val rsna_akm_fils_1x_sha384: Int = 262934272

const val rsna_akm_ft_fils_1x_sha256: Int = 279711488

const val rsna_akm_ft_fils_sha384: Int = 296488704

const val rsna_akm_owe: Int = 313265920

const val rsna_akm_ft_psk_sha384: Int = 330043136

const val rsna_akm_psk_sha384: Int = 346820352

const val rsna_akm_ft_1x_sha384: Int = 380374784

const val rsna_akm_1x_sha384: Int = 397152000

const val rsna_akm_sae_pmk384: Int = 413929216

const val rsna_akm_ft_sae_pmk384: Int = 430706432

const val rsna_akm_max: Int = 430706432

typealias RSNA_CIPHER_SUITE = Int

const val rsna_cipher_group: Int = 11276032

const val rsna_cipher_wep40: Int = 28053248

const val rsna_cipher_tkip: Int = 44830464

const val rsna_cipher_reserved: Int = 61607680

const val rsna_cipher_ccmp_128: Int = 78384896

const val rsna_cipher_wep104: Int = 95162112

const val rsna_cipher_bip_cmac_128: Int = 111939328

const val rsna_cipher_no_group_traffic: Int = 128716544

const val rsna_cipher_gcmp_128: Int = 145493760

const val rsna_cipher_gcmp_256: Int = 162270976

const val rsna_cipher_ccmp_256: Int = 179048192

const val rsna_cipher_bip_gmac_128: Int = 195825408

const val rsna_cipher_bip_gmac_256: Int = 212602624

const val rsna_cipher_bip_cmac_256: Int = 229379840

const val rsna_cipher_max: Int = 229379840

class WDIAG_IHV_WLAN_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 4)

    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Ssid: DOT11_SSID get() = memberAt(512L)
    var BssType: Int
        get() = memberAt<IntVar>(548L).value
        set(value) {
            memberAt<IntVar>(548L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    var dwReasonCode: UInt
        get() = memberAt<UIntVar>(556L).value
        set(value) {
            memberAt<UIntVar>(556L).value = value
        }
}

class WFDSVC_CONNECTION_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var bNew: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bClient: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bGO: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class WFD_GROUP_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val DeviceAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val GroupSSID: DOT11_SSID get() = memberAt(8L)
}

typealias WFD_ROLE_TYPE = Int

const val WFD_ROLE_TYPE_NONE: Int = 0

const val WFD_ROLE_TYPE_DEVICE: Int = 1

const val WFD_ROLE_TYPE_GROUP_OWNER: Int = 2

const val WFD_ROLE_TYPE_CLIENT: Int = 4

const val WFD_ROLE_TYPE_MAX: Int = 5

typealias WLAN_ADHOC_NETWORK_STATE = Int

const val wlan_adhoc_network_state_formed: Int = 0

const val wlan_adhoc_network_state_connected: Int = 1

class WLAN_ASSOCIATION_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    val dot11Ssid: DOT11_SSID get() = memberAt(0L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val dot11Bssid: CPointer<UByteVar> get() = arrayMemberAt(40L)
    var dot11PhyType: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var uDot11PhyIndex: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var wlanSignalQuality: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulRxRate: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ulTxRate: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class WLAN_AUTH_CIPHER_PAIR_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pAuthCipherPairList: CPointer<DOT11_AUTH_CIPHER_PAIR> get() = arrayMemberAt(4L)
}

typealias WLAN_AUTOCONF_OPCODE = Int

const val wlan_autoconf_opcode_start: Int = 0

const val wlan_autoconf_opcode_show_denied_networks: Int = 1

const val wlan_autoconf_opcode_power_setting: Int = 2

const val wlan_autoconf_opcode_only_use_gp_profiles_for_allowed_networks: Int = 3

const val wlan_autoconf_opcode_allow_explicit_creds: Int = 4

const val wlan_autoconf_opcode_block_period: Int = 5

const val wlan_autoconf_opcode_allow_virtual_station_extensibility: Int = 6

const val wlan_autoconf_opcode_end: Int = 7

class WLAN_AVAILABLE_NETWORK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(628, 4)

    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val dot11Ssid: DOT11_SSID get() = memberAt(512L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(548L).value
        set(value) {
            memberAt<IntVar>(548L).value = value
        }
    var uNumberOfBssids: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    var bNetworkConnectable: Int
        get() = memberAt<IntVar>(556L).value
        set(value) {
            memberAt<IntVar>(556L).value = value
        }
    var wlanNotConnectableReason: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
    var uNumberOfPhyTypes: UInt
        get() = memberAt<UIntVar>(564L).value
        set(value) {
            memberAt<UIntVar>(564L).value = value
        }
    val dot11PhyTypes: CPointer<IntVar> get() = arrayMemberAt(568L)
    var bMorePhyTypes: Int
        get() = memberAt<IntVar>(600L).value
        set(value) {
            memberAt<IntVar>(600L).value = value
        }
    var wlanSignalQuality: UInt
        get() = memberAt<UIntVar>(604L).value
        set(value) {
            memberAt<UIntVar>(604L).value = value
        }
    var bSecurityEnabled: Int
        get() = memberAt<IntVar>(608L).value
        set(value) {
            memberAt<IntVar>(608L).value = value
        }
    var dot11DefaultAuthAlgorithm: Int
        get() = memberAt<IntVar>(612L).value
        set(value) {
            memberAt<IntVar>(612L).value = value
        }
    var dot11DefaultCipherAlgorithm: Int
        get() = memberAt<IntVar>(616L).value
        set(value) {
            memberAt<IntVar>(616L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(620L).value
        set(value) {
            memberAt<UIntVar>(620L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(624L).value
        set(value) {
            memberAt<UIntVar>(624L).value = value
        }
}

class WLAN_AVAILABLE_NETWORK_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(636, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Network: CPointer<WLAN_AVAILABLE_NETWORK> get() = arrayMemberAt(8L)
}

class WLAN_AVAILABLE_NETWORK_LIST_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(652, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Network: CPointer<WLAN_AVAILABLE_NETWORK_V2> get() = arrayMemberAt(8L)
}

class WLAN_AVAILABLE_NETWORK_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(644, 4)

    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val dot11Ssid: DOT11_SSID get() = memberAt(512L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(548L).value
        set(value) {
            memberAt<IntVar>(548L).value = value
        }
    var uNumberOfBssids: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
    var bNetworkConnectable: Int
        get() = memberAt<IntVar>(556L).value
        set(value) {
            memberAt<IntVar>(556L).value = value
        }
    var wlanNotConnectableReason: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
    var uNumberOfPhyTypes: UInt
        get() = memberAt<UIntVar>(564L).value
        set(value) {
            memberAt<UIntVar>(564L).value = value
        }
    val dot11PhyTypes: CPointer<IntVar> get() = arrayMemberAt(568L)
    var bMorePhyTypes: Int
        get() = memberAt<IntVar>(600L).value
        set(value) {
            memberAt<IntVar>(600L).value = value
        }
    var wlanSignalQuality: UInt
        get() = memberAt<UIntVar>(604L).value
        set(value) {
            memberAt<UIntVar>(604L).value = value
        }
    var bSecurityEnabled: Int
        get() = memberAt<IntVar>(608L).value
        set(value) {
            memberAt<IntVar>(608L).value = value
        }
    var dot11DefaultAuthAlgorithm: Int
        get() = memberAt<IntVar>(612L).value
        set(value) {
            memberAt<IntVar>(612L).value = value
        }
    var dot11DefaultCipherAlgorithm: Int
        get() = memberAt<IntVar>(616L).value
        set(value) {
            memberAt<IntVar>(616L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(620L).value
        set(value) {
            memberAt<UIntVar>(620L).value = value
        }
    val AccessNetworkOptions: DOT11_ACCESSNETWORKOPTIONS get() = memberAt(624L)
    val dot11HESSID: CPointer<UByteVar> get() = arrayMemberAt(629L)
    val VenueInfo: DOT11_VENUEINFO get() = memberAt(635L)
    var dwReserved: UInt
        get() = memberAt<UIntVar>(640L).value
        set(value) {
            memberAt<UIntVar>(640L).value = value
        }
}

class WLAN_BSS_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(360, 8)

    val dot11Ssid: DOT11_SSID get() = memberAt(0L)
    var uPhyId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val dot11Bssid: CPointer<UByteVar> get() = arrayMemberAt(40L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var dot11BssPhyType: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var lRssi: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var uLinkQuality: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var bInRegDomain: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var usBeaconPeriod: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var ullTimestamp: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ullHostTimestamp: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var usCapabilityInformation: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    var ulChCenterFrequency: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    val wlanRateSet: WLAN_RATE_SET get() = memberAt(96L)
    var ulIeOffset: UInt
        get() = memberAt<UIntVar>(352L).value
        set(value) {
            memberAt<UIntVar>(352L).value = value
        }
    var ulIeSize: UInt
        get() = memberAt<UIntVar>(356L).value
        set(value) {
            memberAt<UIntVar>(356L).value = value
        }
}

class WLAN_BSS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(368, 8)

    var dwTotalSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val wlanBssEntries: CPointer<WLAN_BSS_ENTRY> get() = arrayMemberAt(8L)
}

class WLAN_CONNECTION_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(604, 4)

    var isState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var wlanConnectionMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val wlanAssociationAttributes: WLAN_ASSOCIATION_ATTRIBUTES get() = memberAt(520L)
    val wlanSecurityAttributes: WLAN_SECURITY_ATTRIBUTES get() = memberAt(588L)
}

typealias WLAN_CONNECTION_MODE = Int

const val wlan_connection_mode_profile: Int = 0

const val wlan_connection_mode_temporary_profile: Int = 1

const val wlan_connection_mode_discovery_secure: Int = 2

const val wlan_connection_mode_discovery_unsecure: Int = 3

const val wlan_connection_mode_auto: Int = 4

const val wlan_connection_mode_invalid: Int = 5

class WLAN_CONNECTION_NOTIFICATION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(572, 4)

    var wlanConnectionMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val dot11Ssid: DOT11_SSID get() = memberAt(516L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(552L).value
        set(value) {
            memberAt<IntVar>(552L).value = value
        }
    var bSecurityEnabled: Int
        get() = memberAt<IntVar>(556L).value
        set(value) {
            memberAt<IntVar>(556L).value = value
        }
    var wlanReasonCode: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(564L).value
        set(value) {
            memberAt<UIntVar>(564L).value = value
        }
    val strProfileXml: CPointer<UShortVar> get() = arrayMemberAt(568L)
}

typealias WLAN_CONNECTION_NOTIFICATION_FLAGS = UInt

const val WLAN_CONNECTION_NOTIFICATION_ADHOC_NETWORK_FORMED: UInt = 0x1u

const val WLAN_CONNECTION_NOTIFICATION_CONSOLE_USER_PROFILE: UInt = 0x4u

class WLAN_CONNECTION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var wlanConnectionMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var strProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDot11Ssid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDesiredBssidList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dot11BssType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class WLAN_CONNECTION_PARAMETERS_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var wlanConnectionMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var strProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDot11Ssid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDot11Hessid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDesiredBssidList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dot11BssType: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var pDot11AccessNetworkOptions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WLAN_CONNECTION_QOS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val peerCapabilities: WLAN_QOS_CAPABILITIES get() = memberAt(0L)
    var bMSCSConfigured: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var bDSCPToUPMappingConfigured: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ulNumConfiguredSCSStreams: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulNumConfiguredDSCPPolicies: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WLAN_COUNTRY_OR_REGION_STRING_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pCountryOrRegionStringList: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class WLAN_DEVICE_SERVICE_GUID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DeviceService: CPointer<GUID> get() = arrayMemberAt(8L)
}

class WLAN_DEVICE_SERVICE_NOTIFICATION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val DeviceService: GUID get() = memberAt(0L)
    var dwOpCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwDataSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val DataBlob: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

typealias WLAN_FILTER_LIST_TYPE = Int

const val wlan_filter_list_type_gp_permit: Int = 0

const val wlan_filter_list_type_gp_deny: Int = 1

const val wlan_filter_list_type_user_permit: Int = 2

const val wlan_filter_list_type_user_deny: Int = 3

class WLAN_HOSTED_NETWORK_CONNECTION_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val hostedNetworkSSID: DOT11_SSID get() = memberAt(0L)
    var dwMaxNumberOfPeers: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class WLAN_HOSTED_NETWORK_DATA_PEER_STATE_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val OldState: WLAN_HOSTED_NETWORK_PEER_STATE get() = memberAt(0L)
    val NewState: WLAN_HOSTED_NETWORK_PEER_STATE get() = memberAt(12L)
    var PeerStateChangeReason: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias WLAN_HOSTED_NETWORK_NOTIFICATION_CODE = Int

const val wlan_hosted_network_state_change: Int = 4096

const val wlan_hosted_network_peer_state_change: Int = 4097

const val wlan_hosted_network_radio_state_change: Int = 4098

typealias WLAN_HOSTED_NETWORK_OPCODE = Int

const val wlan_hosted_network_opcode_connection_settings: Int = 0

const val wlan_hosted_network_opcode_security_settings: Int = 1

const val wlan_hosted_network_opcode_station_profile: Int = 2

const val wlan_hosted_network_opcode_enable: Int = 3

typealias WLAN_HOSTED_NETWORK_PEER_AUTH_STATE = Int

const val wlan_hosted_network_peer_state_invalid: Int = 0

const val wlan_hosted_network_peer_state_authenticated: Int = 1

class WLAN_HOSTED_NETWORK_PEER_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val PeerMacAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var PeerAuthState: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class WLAN_HOSTED_NETWORK_RADIO_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dot11SoftwareRadioState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dot11HardwareRadioState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WLAN_HOSTED_NETWORK_REASON = Int

const val wlan_hosted_network_reason_success: Int = 0

const val wlan_hosted_network_reason_unspecified: Int = 1

const val wlan_hosted_network_reason_bad_parameters: Int = 2

const val wlan_hosted_network_reason_service_shutting_down: Int = 3

const val wlan_hosted_network_reason_insufficient_resources: Int = 4

const val wlan_hosted_network_reason_elevation_required: Int = 5

const val wlan_hosted_network_reason_read_only: Int = 6

const val wlan_hosted_network_reason_persistence_failed: Int = 7

const val wlan_hosted_network_reason_crypt_error: Int = 8

const val wlan_hosted_network_reason_impersonation: Int = 9

const val wlan_hosted_network_reason_stop_before_start: Int = 10

const val wlan_hosted_network_reason_interface_available: Int = 11

const val wlan_hosted_network_reason_interface_unavailable: Int = 12

const val wlan_hosted_network_reason_miniport_stopped: Int = 13

const val wlan_hosted_network_reason_miniport_started: Int = 14

const val wlan_hosted_network_reason_incompatible_connection_started: Int = 15

const val wlan_hosted_network_reason_incompatible_connection_stopped: Int = 16

const val wlan_hosted_network_reason_user_action: Int = 17

const val wlan_hosted_network_reason_client_abort: Int = 18

const val wlan_hosted_network_reason_ap_start_failed: Int = 19

const val wlan_hosted_network_reason_peer_arrived: Int = 20

const val wlan_hosted_network_reason_peer_departed: Int = 21

const val wlan_hosted_network_reason_peer_timeout: Int = 22

const val wlan_hosted_network_reason_gp_denied: Int = 23

const val wlan_hosted_network_reason_service_unavailable: Int = 24

const val wlan_hosted_network_reason_device_change: Int = 25

const val wlan_hosted_network_reason_properties_change: Int = 26

const val wlan_hosted_network_reason_virtual_station_blocking_use: Int = 27

const val wlan_hosted_network_reason_service_available_on_virtual_station: Int = 28

class WLAN_HOSTED_NETWORK_SECURITY_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dot11AuthAlgo: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dot11CipherAlgo: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WLAN_HOSTED_NETWORK_STATE = Int

const val wlan_hosted_network_unavailable: Int = 0

const val wlan_hosted_network_idle: Int = 1

const val wlan_hosted_network_active: Int = 2

class WLAN_HOSTED_NETWORK_STATE_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var OldState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NewState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var StateChangeReason: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class WLAN_HOSTED_NETWORK_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var HostedNetworkState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val IPDeviceID: GUID get() = memberAt(4L)
    val wlanHostedNetworkBSSID: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var dot11PhyType: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var ulChannelFrequency: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwNumberOfPeers: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val PeerList: CPointer<WLAN_HOSTED_NETWORK_PEER_STATE> get() = arrayMemberAt(40L)
}

typealias WLAN_IHV_CONTROL_TYPE = Int

const val wlan_ihv_control_type_service: Int = 0

const val wlan_ihv_control_type_driver: Int = 1

class WLAN_INTERFACE_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 4)

    var interfaceType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bDot11DSupported: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwMaxDesiredSsidListSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwMaxDesiredBssidListSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwNumberOfSupportedPhys: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val dot11PhyTypes: CPointer<IntVar> get() = arrayMemberAt(20L)
}

class WLAN_INTERFACE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    val InterfaceGuid: GUID get() = memberAt(0L)
    val strInterfaceDescription: CPointer<UShortVar> get() = arrayMemberAt(16L)
    var isState: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
}

class WLAN_INTERFACE_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(540, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val InterfaceInfo: CPointer<WLAN_INTERFACE_INFO> get() = arrayMemberAt(8L)
}

typealias WLAN_INTERFACE_STATE = Int

const val wlan_interface_state_not_ready: Int = 0

const val wlan_interface_state_connected: Int = 1

const val wlan_interface_state_ad_hoc_network_formed: Int = 2

const val wlan_interface_state_disconnecting: Int = 3

const val wlan_interface_state_disconnected: Int = 4

const val wlan_interface_state_associating: Int = 5

const val wlan_interface_state_discovering: Int = 6

const val wlan_interface_state_authenticating: Int = 7

typealias WLAN_INTERFACE_TYPE = Int

const val wlan_interface_type_emulated_802_11: Int = 0

const val wlan_interface_type_native_802_11: Int = 1

const val wlan_interface_type_invalid: Int = 2

typealias WLAN_INTF_OPCODE = Int

const val wlan_intf_opcode_autoconf_start: Int = 0

const val wlan_intf_opcode_autoconf_enabled: Int = 1

const val wlan_intf_opcode_background_scan_enabled: Int = 2

const val wlan_intf_opcode_media_streaming_mode: Int = 3

const val wlan_intf_opcode_radio_state: Int = 4

const val wlan_intf_opcode_bss_type: Int = 5

const val wlan_intf_opcode_interface_state: Int = 6

const val wlan_intf_opcode_current_connection: Int = 7

const val wlan_intf_opcode_channel_number: Int = 8

const val wlan_intf_opcode_supported_infrastructure_auth_cipher_pairs: Int = 9

const val wlan_intf_opcode_supported_adhoc_auth_cipher_pairs: Int = 10

const val wlan_intf_opcode_supported_country_or_region_string_list: Int = 11

const val wlan_intf_opcode_current_operation_mode: Int = 12

const val wlan_intf_opcode_supported_safe_mode: Int = 13

const val wlan_intf_opcode_certified_safe_mode: Int = 14

const val wlan_intf_opcode_hosted_network_capable: Int = 15

const val wlan_intf_opcode_management_frame_protection_capable: Int = 16

const val wlan_intf_opcode_secondary_sta_interfaces: Int = 17

const val wlan_intf_opcode_secondary_sta_synchronized_connections: Int = 18

const val wlan_intf_opcode_realtime_connection_quality: Int = 19

const val wlan_intf_opcode_qos_info: Int = 20

const val wlan_intf_opcode_autoconf_end: Int = 268435455

const val wlan_intf_opcode_msm_start: Int = 268435712

const val wlan_intf_opcode_statistics: Int = 268435713

const val wlan_intf_opcode_rssi: Int = 268435714

const val wlan_intf_opcode_msm_end: Int = 536870911

const val wlan_intf_opcode_security_start: Int = 536936448

const val wlan_intf_opcode_security_end: Int = 805306367

const val wlan_intf_opcode_ihv_start: Int = 805306368

const val wlan_intf_opcode_ihv_end: Int = 1073741823

class WLAN_MAC_FRAME_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ullTransmittedFrameCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullWEPExcludedCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullTKIPLocalMICFailures: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullTKIPReplays: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ullTKIPICVErrorCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ullCCMPReplays: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullCCMPDecryptErrors: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ullWEPUndecryptableCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ullWEPICVErrorCount: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ullDecryptSuccessCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ullDecryptFailureCount: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

class WLAN_MSM_NOTIFICATION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(580, 4)

    var wlanConnectionMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val dot11Ssid: DOT11_SSID get() = memberAt(516L)
    var dot11BssType: Int
        get() = memberAt<IntVar>(552L).value
        set(value) {
            memberAt<IntVar>(552L).value = value
        }
    val dot11MacAddr: CPointer<UByteVar> get() = arrayMemberAt(556L)
    var bSecurityEnabled: Int
        get() = memberAt<IntVar>(564L).value
        set(value) {
            memberAt<IntVar>(564L).value = value
        }
    var bFirstPeer: Int
        get() = memberAt<IntVar>(568L).value
        set(value) {
            memberAt<IntVar>(568L).value = value
        }
    var bLastPeer: Int
        get() = memberAt<IntVar>(572L).value
        set(value) {
            memberAt<IntVar>(572L).value = value
        }
    var wlanReasonCode: UInt
        get() = memberAt<UIntVar>(576L).value
        set(value) {
            memberAt<UIntVar>(576L).value = value
        }
}

typealias WLAN_NOTIFICATION_ACM = Int

const val wlan_notification_acm_start: Int = 0

const val wlan_notification_acm_autoconf_enabled: Int = 1

const val wlan_notification_acm_autoconf_disabled: Int = 2

const val wlan_notification_acm_background_scan_enabled: Int = 3

const val wlan_notification_acm_background_scan_disabled: Int = 4

const val wlan_notification_acm_bss_type_change: Int = 5

const val wlan_notification_acm_power_setting_change: Int = 6

const val wlan_notification_acm_scan_complete: Int = 7

const val wlan_notification_acm_scan_fail: Int = 8

const val wlan_notification_acm_connection_start: Int = 9

const val wlan_notification_acm_connection_complete: Int = 10

const val wlan_notification_acm_connection_attempt_fail: Int = 11

const val wlan_notification_acm_filter_list_change: Int = 12

const val wlan_notification_acm_interface_arrival: Int = 13

const val wlan_notification_acm_interface_removal: Int = 14

const val wlan_notification_acm_profile_change: Int = 15

const val wlan_notification_acm_profile_name_change: Int = 16

const val wlan_notification_acm_profiles_exhausted: Int = 17

const val wlan_notification_acm_network_not_available: Int = 18

const val wlan_notification_acm_network_available: Int = 19

const val wlan_notification_acm_disconnecting: Int = 20

const val wlan_notification_acm_disconnected: Int = 21

const val wlan_notification_acm_adhoc_network_state_change: Int = 22

const val wlan_notification_acm_profile_unblocked: Int = 23

const val wlan_notification_acm_screen_power_change: Int = 24

const val wlan_notification_acm_profile_blocked: Int = 25

const val wlan_notification_acm_scan_list_refresh: Int = 26

const val wlan_notification_acm_operational_state_change: Int = 27

const val wlan_notification_acm_end: Int = 28

typealias WLAN_NOTIFICATION_MSM = Int

const val wlan_notification_msm_start: Int = 0

const val wlan_notification_msm_associating: Int = 1

const val wlan_notification_msm_associated: Int = 2

const val wlan_notification_msm_authenticating: Int = 3

const val wlan_notification_msm_connected: Int = 4

const val wlan_notification_msm_roaming_start: Int = 5

const val wlan_notification_msm_roaming_end: Int = 6

const val wlan_notification_msm_radio_state_change: Int = 7

const val wlan_notification_msm_signal_quality_change: Int = 8

const val wlan_notification_msm_disassociating: Int = 9

const val wlan_notification_msm_disconnected: Int = 10

const val wlan_notification_msm_peer_join: Int = 11

const val wlan_notification_msm_peer_leave: Int = 12

const val wlan_notification_msm_adapter_removal: Int = 13

const val wlan_notification_msm_adapter_operation_mode_change: Int = 14

const val wlan_notification_msm_link_degraded: Int = 15

const val wlan_notification_msm_link_improved: Int = 16

const val wlan_notification_msm_end: Int = 17

typealias WLAN_NOTIFICATION_SECURITY = Int

const val wlan_notification_security_start: Int = 0

const val wlan_notification_security_end: Int = 1

typealias WLAN_NOTIFICATION_SOURCES = UInt

const val WLAN_NOTIFICATION_SOURCE_NONE: UInt = 0x0u

const val WLAN_NOTIFICATION_SOURCE_ALL: UInt = 0xffffu

const val WLAN_NOTIFICATION_SOURCE_ACM: UInt = 0x8u

const val WLAN_NOTIFICATION_SOURCE_MSM: UInt = 0x10u

const val WLAN_NOTIFICATION_SOURCE_SECURITY: UInt = 0x20u

const val WLAN_NOTIFICATION_SOURCE_IHV: UInt = 0x40u

const val WLAN_NOTIFICATION_SOURCE_HNWK: UInt = 0x80u

const val WLAN_NOTIFICATION_SOURCE_ONEX: UInt = 0x4u

const val WLAN_NOTIFICATION_SOURCE_DEVICE_SERVICE: UInt = 0x800u

typealias WLAN_OPCODE_VALUE_TYPE = Int

const val wlan_opcode_value_type_query_only: Int = 0

const val wlan_opcode_value_type_set_by_group_policy: Int = 1

const val wlan_opcode_value_type_set_by_user: Int = 2

const val wlan_opcode_value_type_invalid: Int = 3

typealias WLAN_OPERATIONAL_STATE = Int

const val wlan_operational_state_unknown: Int = 0

const val wlan_operational_state_off: Int = 1

const val wlan_operational_state_on: Int = 2

const val wlan_operational_state_going_off: Int = 3

const val wlan_operational_state_going_on: Int = 4

class WLAN_PHY_FRAME_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var ullTransmittedFrameCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullMulticastTransmittedFrameCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullFailedCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullRetryCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullMultipleRetryCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ullMaxTXLifetimeExceededCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ullTransmittedFragmentCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullRTSSuccessCount: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ullRTSFailureCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var ullACKFailureCount: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var ullReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ullMulticastReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var ullPromiscuousReceivedFrameCount: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var ullMaxRXLifetimeExceededCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var ullFrameDuplicateCount: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var ullReceivedFragmentCount: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var ullPromiscuousReceivedFragmentCount: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var ullFCSErrorCount: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
}

class WLAN_PHY_RADIO_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwPhyIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dot11SoftwareRadioState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dot11HardwareRadioState: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias WLAN_POWER_SETTING = Int

const val wlan_power_setting_no_saving: Int = 0

const val wlan_power_setting_low_saving: Int = 1

const val wlan_power_setting_medium_saving: Int = 2

const val wlan_power_setting_maximum_saving: Int = 3

const val wlan_power_setting_invalid: Int = 4

class WLAN_PROFILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(516, 4)

    val strProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
}

class WLAN_PROFILE_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ProfileInfo: CPointer<WLAN_PROFILE_INFO> get() = arrayMemberAt(8L)
}

class WLAN_QOS_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var bMSCSSupported: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bDSCPToUPMappingSupported: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bSCSSupported: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bDSCPPolicySupported: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class WLAN_QOS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val interfaceCapabilities: WLAN_QOS_CAPABILITIES get() = memberAt(0L)
    var bConnected: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val connectionQoSInfo: WLAN_CONNECTION_QOS_INFO get() = memberAt(20L)
}

class WLAN_RADIO_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(772, 4)

    var dwNumberOfPhys: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PhyRadioState: CPointer<WLAN_PHY_RADIO_STATE> get() = arrayMemberAt(4L)
}

class WLAN_RATE_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 4)

    var uRateSetLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val usRateSet: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class WLAN_RAW_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwDataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DataBlob: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class WLAN_RAW_DATA_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var dwDataOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwDataSize: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    var dwTotalSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNumberOfItems: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DataList: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(8L)
}

class WLAN_REALTIME_CONNECTION_QUALITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 4)

    var dot11PhyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ulLinkQuality: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulRxRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulTxRate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var bIsMLOConnection: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ulNumLinks: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val linksInfo: CPointer<WLAN_REALTIME_CONNECTION_QUALITY_LINK_INFO> get() = arrayMemberAt(24L)
}

class WLAN_REALTIME_CONNECTION_QUALITY_LINK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 4)

    var ucLinkID: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ulChannelCenterFrequencyMhz: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulBandwidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lRssi: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val wlanRateSet: WLAN_RATE_SET get() = memberAt(16L)
}

typealias WLAN_SECURABLE_OBJECT = Int

const val wlan_secure_permit_list: Int = 0

const val wlan_secure_deny_list: Int = 1

const val wlan_secure_ac_enabled: Int = 2

const val wlan_secure_bc_scan_enabled: Int = 3

const val wlan_secure_bss_type: Int = 4

const val wlan_secure_show_denied: Int = 5

const val wlan_secure_interface_properties: Int = 6

const val wlan_secure_ihv_control: Int = 7

const val wlan_secure_all_user_profiles_order: Int = 8

const val wlan_secure_add_new_all_user_profiles: Int = 9

const val wlan_secure_add_new_per_user_profiles: Int = 10

const val wlan_secure_media_streaming_mode_enabled: Int = 11

const val wlan_secure_current_operation_mode: Int = 12

const val wlan_secure_get_plaintext_key: Int = 13

const val wlan_secure_hosted_network_elevated_access: Int = 14

const val wlan_secure_virtual_station_extensibility: Int = 15

const val wlan_secure_wfd_elevated_access: Int = 16

const val WLAN_SECURABLE_OBJECT_COUNT: Int = 17

class WLAN_SECURITY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var bSecurityEnabled: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bOneXEnabled: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dot11AuthAlgorithm: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dot11CipherAlgorithm: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias WLAN_SET_EAPHOST_FLAGS = UInt

const val WLAN_SET_EAPHOST_DATA_ALL_USERS: UInt = 0x1u

class WLAN_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(368, 8)

    var ullFourWayHandshakeFailures: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullTKIPCounterMeasuresInvoked: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullReserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val MacUcastCounters: WLAN_MAC_FRAME_STATISTICS get() = memberAt(24L)
    val MacMcastCounters: WLAN_MAC_FRAME_STATISTICS get() = memberAt(120L)
    var dwNumberOfPhys: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    val PhyCounters: CPointer<WLAN_PHY_FRAME_STATISTICS> get() = arrayMemberAt(224L)
}

typealias WL_DISPLAY_PAGES = Int

const val WLConnectionPage: Int = 0

const val WLSecurityPage: Int = 1

const val WLAdvPage: Int = 2

typealias WPA_AKM_SUITE = Int

const val wpa_akm_none: Int = 15880192

const val wpa_akm_1x: Int = 32657408

const val wpa_akm_psk: Int = 49434624

const val wpa_akm_max: Int = 49434624

typealias WPA_CIPHER_SUITE = Int

const val wpa_cipher_none: Int = 15880192

const val wpa_cipher_wep40: Int = 32657408

const val wpa_cipher_tkip: Int = 49434624

const val wpa_cipher_ccmp_128: Int = 82989056

const val wpa_cipher_wep104: Int = 99766272

const val wpa_cipher_bip_cmac_128: Int = 116543488

const val wpa_cipher_max: Int = 116543488

