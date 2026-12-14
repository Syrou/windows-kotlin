@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.rras

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(277)

class AUTH_VALIDATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(576, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var hRasConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val wszLogonDomain: CPointer<UShortVar> get() = arrayMemberAt(530L)
    var AuthInfoSize: UInt
        get() = memberAt<UIntVar>(564L).value
        set(value) {
            memberAt<UIntVar>(564L).value = value
        }
    val AuthInfo: CPointer<UByteVar> get() = arrayMemberAt(568L)
}

const val RASNAP_ProbationTime: UInt = 0x1u

const val RASTUNNELENDPOINT_UNKNOWN: UInt = 0x0u

const val RASTUNNELENDPOINT_IPv4: UInt = 0x1u

const val RASTUNNELENDPOINT_IPv6: UInt = 0x2u

const val RAS_MaxDeviceType: UInt = 0x10u

const val RAS_MaxPhoneNumber: UInt = 0x80u

const val RAS_MaxIpAddress: UInt = 0xfu

const val RAS_MaxIpxAddress: UInt = 0x15u

const val RAS_MaxEntryName: UInt = 0x100u

const val RAS_MaxDeviceName: UInt = 0x80u

const val RAS_MaxCallbackNumber: UInt = 0x80u

const val RAS_MaxAreaCode: UInt = 0xau

const val RAS_MaxPadType: UInt = 0x20u

const val RAS_MaxX25Address: UInt = 0xc8u

const val RAS_MaxFacilities: UInt = 0xc8u

const val RAS_MaxUserData: UInt = 0xc8u

const val RAS_MaxReplyMessage: UInt = 0x400u

const val RAS_MaxDnsSuffix: UInt = 0x100u

const val RASCF_AllUsers: UInt = 0x1u

const val RASCF_GlobalCreds: UInt = 0x2u

const val RASCF_OwnerKnown: UInt = 0x4u

const val RASCF_OwnerMatch: UInt = 0x8u

const val RAS_MaxIDSize: UInt = 0x100u

const val RASCS_PAUSED: UInt = 0x1000u

const val RASCS_DONE: UInt = 0x2000u

const val RASCSS_DONE: UInt = 0x2000u

const val RDEOPT_UsePrefixSuffix: UInt = 0x1u

const val RDEOPT_PausedStates: UInt = 0x2u

const val RDEOPT_IgnoreModemSpeaker: UInt = 0x4u

const val RDEOPT_SetModemSpeaker: UInt = 0x8u

const val RDEOPT_IgnoreSoftwareCompression: UInt = 0x10u

const val RDEOPT_SetSoftwareCompression: UInt = 0x20u

const val RDEOPT_DisableConnectedUI: UInt = 0x40u

const val RDEOPT_DisableReconnectUI: UInt = 0x80u

const val RDEOPT_DisableReconnect: UInt = 0x100u

const val RDEOPT_NoUser: UInt = 0x200u

const val RDEOPT_PauseOnScript: UInt = 0x400u

const val RDEOPT_Router: UInt = 0x800u

const val RDEOPT_CustomDial: UInt = 0x1000u

const val RDEOPT_UseCustomScripting: UInt = 0x2000u

const val RDEOPT_InvokeAutoTriggerCredentialUI: UInt = 0x4000u

const val RDEOPT_EapInfoCryptInCapable: UInt = 0x8000u

const val REN_User: UInt = 0x0u

const val REN_AllUsers: UInt = 0x1u

const val RASIPO_VJ: UInt = 0x1u

const val RASLCPO_PFC: UInt = 0x1u

const val RASLCPO_ACFC: UInt = 0x2u

const val RASLCPO_SSHF: UInt = 0x4u

const val RASLCPO_DES_56: UInt = 0x8u

const val RASLCPO_3_DES: UInt = 0x10u

const val RASLCPO_AES_128: UInt = 0x20u

const val RASLCPO_AES_256: UInt = 0x40u

const val RASLCPO_AES_192: UInt = 0x80u

const val RASLCPO_GCM_AES_128: UInt = 0x100u

const val RASLCPO_GCM_AES_192: UInt = 0x200u

const val RASLCPO_GCM_AES_256: UInt = 0x400u

const val RASCCPCA_MPPC: UInt = 0x6u

const val RASCCPCA_STAC: UInt = 0x5u

const val RASCCPO_Compression: UInt = 0x1u

const val RASCCPO_HistoryLess: UInt = 0x2u

const val RASCCPO_Encryption56bit: UInt = 0x10u

const val RASCCPO_Encryption40bit: UInt = 0x20u

const val RASCCPO_Encryption128bit: UInt = 0x40u

const val RASIKEv2_AUTH_MACHINECERTIFICATES: UInt = 0x1u

const val RASIKEv2_AUTH_EAP: UInt = 0x2u

const val RASIKEv2_AUTH_PSK: UInt = 0x3u

const val RASDIALEVENT: String = "RasDialEvent"

const val WM_RASDIALEVENT: UInt = 0xcccdu

const val ET_None: UInt = 0x0u

const val ET_Require: UInt = 0x1u

const val ET_RequireMax: UInt = 0x2u

const val ET_Optional: UInt = 0x3u

const val VS_Default: UInt = 0x0u

const val VS_PptpOnly: UInt = 0x1u

const val VS_PptpFirst: UInt = 0x2u

const val VS_L2tpOnly: UInt = 0x3u

const val VS_L2tpFirst: UInt = 0x4u

const val VS_SstpOnly: UInt = 0x5u

const val VS_SstpFirst: UInt = 0x6u

const val VS_Ikev2Only: UInt = 0x7u

const val VS_Ikev2First: UInt = 0x8u

const val VS_GREOnly: UInt = 0x9u

const val VS_PptpSstp: UInt = 0xcu

const val VS_L2tpSstp: UInt = 0xdu

const val VS_Ikev2Sstp: UInt = 0xeu

const val VS_ProtocolList: UInt = 0xfu

const val RASEO_UseCountryAndAreaCodes: UInt = 0x1u

const val RASEO_SpecificIpAddr: UInt = 0x2u

const val RASEO_SpecificNameServers: UInt = 0x4u

const val RASEO_IpHeaderCompression: UInt = 0x8u

const val RASEO_RemoteDefaultGateway: UInt = 0x10u

const val RASEO_DisableLcpExtensions: UInt = 0x20u

const val RASEO_TerminalBeforeDial: UInt = 0x40u

const val RASEO_TerminalAfterDial: UInt = 0x80u

const val RASEO_ModemLights: UInt = 0x100u

const val RASEO_SwCompression: UInt = 0x200u

const val RASEO_RequireEncryptedPw: UInt = 0x400u

const val RASEO_RequireMsEncryptedPw: UInt = 0x800u

const val RASEO_RequireDataEncryption: UInt = 0x1000u

const val RASEO_NetworkLogon: UInt = 0x2000u

const val RASEO_UseLogonCredentials: UInt = 0x4000u

const val RASEO_PromoteAlternates: UInt = 0x8000u

const val RASEO_SecureLocalFiles: UInt = 0x10000u

const val RASEO_RequireEAP: UInt = 0x20000u

const val RASEO_RequirePAP: UInt = 0x40000u

const val RASEO_RequireSPAP: UInt = 0x80000u

const val RASEO_Custom: UInt = 0x100000u

const val RASEO_PreviewPhoneNumber: UInt = 0x200000u

const val RASEO_SharedPhoneNumbers: UInt = 0x800000u

const val RASEO_PreviewUserPw: UInt = 0x1000000u

const val RASEO_PreviewDomain: UInt = 0x2000000u

const val RASEO_ShowDialingProgress: UInt = 0x4000000u

const val RASEO_RequireCHAP: UInt = 0x8000000u

const val RASEO_RequireMsCHAP: UInt = 0x10000000u

const val RASEO_RequireMsCHAP2: UInt = 0x20000000u

const val RASEO_RequireW95MSCHAP: UInt = 0x40000000u

const val RASEO_CustomScript: UInt = 0x80000000u

const val RASEO2_SecureFileAndPrint: UInt = 0x1u

const val RASEO2_SecureClientForMSNet: UInt = 0x2u

const val RASEO2_DontNegotiateMultilink: UInt = 0x4u

const val RASEO2_DontUseRasCredentials: UInt = 0x8u

const val RASEO2_UsePreSharedKey: UInt = 0x10u

const val RASEO2_Internet: UInt = 0x20u

const val RASEO2_DisableNbtOverIP: UInt = 0x40u

const val RASEO2_UseGlobalDeviceSettings: UInt = 0x80u

const val RASEO2_ReconnectIfDropped: UInt = 0x100u

const val RASEO2_SharePhoneNumbers: UInt = 0x200u

const val RASEO2_SecureRoutingCompartment: UInt = 0x400u

const val RASEO2_UseTypicalSettings: UInt = 0x800u

const val RASEO2_IPv6SpecificNameServers: UInt = 0x1000u

const val RASEO2_IPv6RemoteDefaultGateway: UInt = 0x2000u

const val RASEO2_RegisterIpWithDNS: UInt = 0x4000u

const val RASEO2_UseDNSSuffixForRegistration: UInt = 0x8000u

const val RASEO2_IPv4ExplicitMetric: UInt = 0x10000u

const val RASEO2_IPv6ExplicitMetric: UInt = 0x20000u

const val RASEO2_DisableIKENameEkuCheck: UInt = 0x40000u

const val RASEO2_DisableClassBasedStaticRoute: UInt = 0x80000u

const val RASEO2_SpecificIPv6Addr: UInt = 0x100000u

const val RASEO2_DisableMobility: UInt = 0x200000u

const val RASEO2_RequireMachineCertificates: UInt = 0x400000u

const val RASEO2_UsePreSharedKeyForIkev2Initiator: UInt = 0x800000u

const val RASEO2_UsePreSharedKeyForIkev2Responder: UInt = 0x1000000u

const val RASEO2_CacheCredentials: UInt = 0x2000000u

const val RASEO2_AutoTriggerCapable: UInt = 0x4000000u

const val RASEO2_IsThirdPartyProfile: UInt = 0x8000000u

const val RASEO2_AuthTypeIsOtp: UInt = 0x10000000u

const val RASEO2_IsAlwaysOn: UInt = 0x20000000u

const val RASEO2_IsPrivateNetwork: UInt = 0x40000000u

const val RASEO2_PlumbIKEv2TSAsRoutes: UInt = 0x80000000u

const val RASNP_NetBEUI: UInt = 0x1u

const val RASNP_Ipx: UInt = 0x2u

const val RASNP_Ip: UInt = 0x4u

const val RASNP_Ipv6: UInt = 0x8u

const val RASFP_Ppp: UInt = 0x1u

const val RASFP_Slip: UInt = 0x2u

const val RASFP_Ras: UInt = 0x4u

const val RASDT_Modem: String = "modem"

const val RASDT_Isdn: String = "isdn"

const val RASDT_X25: String = "x25"

const val RASDT_Vpn: String = "vpn"

const val RASDT_Pad: String = "pad"

const val RASDT_Generic: String = "GENERIC"

const val RASDT_Serial: String = "SERIAL"

const val RASDT_FrameRelay: String = "FRAMERELAY"

const val RASDT_Atm: String = "ATM"

const val RASDT_Sonet: String = "SONET"

const val RASDT_SW56: String = "SW56"

const val RASDT_Irda: String = "IRDA"

const val RASDT_Parallel: String = "PARALLEL"

const val RASDT_PPPoE: String = "PPPoE"

const val RASET_Phone: UInt = 0x1u

const val RASET_Vpn: UInt = 0x2u

const val RASET_Direct: UInt = 0x3u

const val RASET_Internet: UInt = 0x4u

const val RASET_Broadband: UInt = 0x5u

const val RASCN_Connection: UInt = 0x1u

const val RASCN_Disconnection: UInt = 0x2u

const val RASCN_BandwidthAdded: UInt = 0x4u

const val RASCN_BandwidthRemoved: UInt = 0x8u

const val RASCN_Dormant: UInt = 0x10u

const val RASCN_ReConnection: UInt = 0x20u

const val RASCN_EPDGPacketArrival: UInt = 0x40u

const val RASIDS_Disabled: UInt = 0xffffffffu

const val RASIDS_UseGlobalValue: UInt = 0x0u

const val RASADFLG_PositionDlg: UInt = 0x1u

const val RASCM_UserName: UInt = 0x1u

const val RASCM_Password: UInt = 0x2u

const val RASCM_Domain: UInt = 0x4u

const val RASCM_DefaultCreds: UInt = 0x8u

const val RASCM_PreSharedKey: UInt = 0x10u

const val RASCM_ServerPreSharedKey: UInt = 0x20u

const val RASCM_DDMPreSharedKey: UInt = 0x40u

const val RASADP_DisableConnectionQuery: UInt = 0x0u

const val RASADP_LoginSessionDisable: UInt = 0x1u

const val RASADP_SavedAddressesLimit: UInt = 0x2u

const val RASADP_FailedConnectionTimeout: UInt = 0x3u

const val RASADP_ConnectionQueryTimeout: UInt = 0x4u

const val RASEAPF_NonInteractive: UInt = 0x2u

const val RASEAPF_Logon: UInt = 0x4u

const val RASEAPF_Preview: UInt = 0x8u

const val RCD_SingleUser: UInt = 0x0u

const val RCD_AllUsers: UInt = 0x1u

const val RCD_Eap: UInt = 0x2u

const val RCD_Logon: UInt = 0x4u

const val RASPBDEVENT_AddEntry: UInt = 0x1u

const val RASPBDEVENT_EditEntry: UInt = 0x2u

const val RASPBDEVENT_RemoveEntry: UInt = 0x3u

const val RASPBDEVENT_DialEntry: UInt = 0x4u

const val RASPBDEVENT_EditGlobals: UInt = 0x5u

const val RASPBDEVENT_NoUser: UInt = 0x6u

const val RASPBDEVENT_NoUserEdit: UInt = 0x7u

const val RASNOUSER_SmartCard: UInt = 0x1u

const val RASPBDFLAG_PositionDlg: UInt = 0x1u

const val RASPBDFLAG_ForceCloseOnDial: UInt = 0x2u

const val RASPBDFLAG_NoUser: UInt = 0x10u

const val RASPBDFLAG_UpdateDefaults: UInt = 0x80000000u

const val RASEDFLAG_PositionDlg: UInt = 0x1u

const val RASEDFLAG_NewEntry: UInt = 0x2u

const val RASEDFLAG_CloneEntry: UInt = 0x4u

const val RASEDFLAG_NoRename: UInt = 0x8u

const val RASEDFLAG_ShellOwned: UInt = 0x40000000u

const val RASEDFLAG_NewPhoneEntry: UInt = 0x10u

const val RASEDFLAG_NewTunnelEntry: UInt = 0x20u

const val RASEDFLAG_NewDirectEntry: UInt = 0x40u

const val RASEDFLAG_NewBroadbandEntry: UInt = 0x80u

const val RASEDFLAG_InternetEntry: UInt = 0x100u

const val RASEDFLAG_NAT: UInt = 0x200u

const val RASEDFLAG_IncomingConnection: UInt = 0x400u

const val RASDDFLAG_PositionDlg: UInt = 0x1u

const val RASDDFLAG_NoPrompt: UInt = 0x2u

const val RASDDFLAG_AoacRedial: UInt = 0x4u

const val RASDDFLAG_LinkFailure: UInt = 0x80000000u

const val RRAS_SERVICE_NAME: String = "RemoteAccess"

const val PID_IPX: UInt = 0x2bu

const val PID_IP: UInt = 0x21u

const val PID_IPV6: UInt = 0x57u

const val PID_NBF: UInt = 0x3fu

const val PID_ATALK: UInt = 0x29u

const val MPR_INTERFACE_OUT_OF_RESOURCES: UInt = 0x1u

const val MPR_INTERFACE_ADMIN_DISABLED: UInt = 0x2u

const val MPR_INTERFACE_CONNECTION_FAILURE: UInt = 0x4u

const val MPR_INTERFACE_SERVICE_PAUSED: UInt = 0x8u

const val MPR_INTERFACE_DIALOUT_HOURS_RESTRICTION: UInt = 0x10u

const val MPR_INTERFACE_NO_MEDIA_SENSE: UInt = 0x20u

const val MPR_INTERFACE_NO_DEVICE: UInt = 0x40u

const val MPR_MaxDeviceType: UInt = 0x10u

const val MPR_MaxPhoneNumber: UInt = 0x80u

const val MPR_MaxIpAddress: UInt = 0xfu

const val MPR_MaxIpxAddress: UInt = 0x15u

const val MPR_MaxEntryName: UInt = 0x100u

const val MPR_MaxDeviceName: UInt = 0x80u

const val MPR_MaxCallbackNumber: UInt = 0x80u

const val MPR_MaxAreaCode: UInt = 0xau

const val MPR_MaxPadType: UInt = 0x20u

const val MPR_MaxX25Address: UInt = 0xc8u

const val MPR_MaxFacilities: UInt = 0xc8u

const val MPR_MaxUserData: UInt = 0xc8u

const val MPRIO_SpecificIpAddr: UInt = 0x2u

const val MPRIO_SpecificNameServers: UInt = 0x4u

const val MPRIO_IpHeaderCompression: UInt = 0x8u

const val MPRIO_RemoteDefaultGateway: UInt = 0x10u

const val MPRIO_DisableLcpExtensions: UInt = 0x20u

const val MPRIO_SwCompression: UInt = 0x200u

const val MPRIO_RequireEncryptedPw: UInt = 0x400u

const val MPRIO_RequireMsEncryptedPw: UInt = 0x800u

const val MPRIO_RequireDataEncryption: UInt = 0x1000u

const val MPRIO_NetworkLogon: UInt = 0x2000u

const val MPRIO_PromoteAlternates: UInt = 0x8000u

const val MPRIO_SecureLocalFiles: UInt = 0x10000u

const val MPRIO_RequireEAP: UInt = 0x20000u

const val MPRIO_RequirePAP: UInt = 0x40000u

const val MPRIO_RequireSPAP: UInt = 0x80000u

const val MPRIO_SharedPhoneNumbers: UInt = 0x800000u

const val MPRIO_RequireCHAP: UInt = 0x8000000u

const val MPRIO_RequireMsCHAP: UInt = 0x10000000u

const val MPRIO_RequireMsCHAP2: UInt = 0x20000000u

const val MPRIO_IpSecPreSharedKey: UInt = 0x80000000u

const val MPRIO_RequireMachineCertificates: UInt = 0x1000000u

const val MPRIO_UsePreSharedKeyForIkev2Initiator: UInt = 0x2000000u

const val MPRIO_UsePreSharedKeyForIkev2Responder: UInt = 0x4000000u

const val MPRNP_Ipx: UInt = 0x2u

const val MPRNP_Ip: UInt = 0x4u

const val MPRNP_Ipv6: UInt = 0x8u

const val MPRDT_Modem: String = "modem"

const val MPRDT_Isdn: String = "isdn"

const val MPRDT_X25: String = "x25"

const val MPRDT_Vpn: String = "vpn"

const val MPRDT_Pad: String = "pad"

const val MPRDT_Generic: String = "GENERIC"

const val MPRDT_Serial: String = "SERIAL"

const val MPRDT_FrameRelay: String = "FRAMERELAY"

const val MPRDT_Atm: String = "ATM"

const val MPRDT_Sonet: String = "SONET"

const val MPRDT_SW56: String = "SW56"

const val MPRDT_Irda: String = "IRDA"

const val MPRDT_Parallel: String = "PARALLEL"

const val MPRET_Phone: UInt = 0x1u

const val MPRET_Vpn: UInt = 0x2u

const val MPRET_Direct: UInt = 0x3u

const val MPRIDS_Disabled: UInt = 0xffffffffu

const val MPRIDS_UseGlobalValue: UInt = 0x0u

const val MPR_VS_Ikev2Only: UInt = 0x7u

const val MPR_VS_Ikev2First: UInt = 0x8u

const val MPR_ENABLE_RAS_ON_DEVICE: UInt = 0x1u

const val MPR_ENABLE_ROUTING_ON_DEVICE: UInt = 0x2u

const val IPADDRESSLEN: UInt = 0xfu

const val IPXADDRESSLEN: UInt = 0x16u

const val ATADDRESSLEN: UInt = 0x20u

const val MAXIPADRESSLEN: UInt = 0x40u

const val PPP_IPCP_VJ: UInt = 0x1u

const val PPP_CCP_COMPRESSION: UInt = 0x1u

const val PPP_CCP_ENCRYPTION40BITOLD: UInt = 0x10u

const val PPP_CCP_ENCRYPTION40BIT: UInt = 0x20u

const val PPP_CCP_ENCRYPTION128BIT: UInt = 0x40u

const val PPP_CCP_ENCRYPTION56BIT: UInt = 0x80u

const val PPP_CCP_HISTORYLESS: UInt = 0x1000000u

const val PPP_LCP_MULTILINK_FRAMING: UInt = 0x1u

const val PPP_LCP_PFC: UInt = 0x2u

const val PPP_LCP_ACFC: UInt = 0x4u

const val PPP_LCP_SSHF: UInt = 0x8u

const val PPP_LCP_DES_56: UInt = 0x10u

const val PPP_LCP_3_DES: UInt = 0x20u

const val PPP_LCP_AES_128: UInt = 0x40u

const val PPP_LCP_AES_256: UInt = 0x80u

const val PPP_LCP_AES_192: UInt = 0x100u

const val PPP_LCP_GCM_AES_128: UInt = 0x200u

const val PPP_LCP_GCM_AES_192: UInt = 0x400u

const val PPP_LCP_GCM_AES_256: UInt = 0x800u

const val RAS_FLAGS_RAS_CONNECTION: UInt = 0x4u

const val RASPRIV_NoCallback: UInt = 0x1u

const val RASPRIV_AdminSetCallback: UInt = 0x2u

const val RASPRIV_CallerSetCallback: UInt = 0x4u

const val RASPRIV_DialinPrivilege: UInt = 0x8u

const val RASPRIV2_DialinPolicy: UInt = 0x1u

const val MPRAPI_IKEV2_AUTH_USING_CERT: UInt = 0x1u

const val MPRAPI_IKEV2_AUTH_USING_EAP: UInt = 0x2u

const val MPRAPI_PPP_PROJECTION_INFO_TYPE: UInt = 0x1u

const val MPRAPI_IKEV2_PROJECTION_INFO_TYPE: UInt = 0x2u

const val MPRAPI_RAS_CONNECTION_OBJECT_REVISION_1: UInt = 0x1u

const val MPRAPI_MPR_IF_CUSTOM_CONFIG_OBJECT_REVISION_1: UInt = 0x1u

const val MPRAPI_IF_CUSTOM_CONFIG_FOR_IKEV2: UInt = 0x1u

const val MPRAPI_MPR_IF_CUSTOM_CONFIG_OBJECT_REVISION_3: UInt = 0x3u

const val MPRAPI_MPR_IF_CUSTOM_CONFIG_OBJECT_REVISION_2: UInt = 0x2u

const val MPRAPI_IKEV2_SET_TUNNEL_CONFIG_PARAMS: UInt = 0x1u

const val MPRAPI_L2TP_SET_TUNNEL_CONFIG_PARAMS: UInt = 0x1u

const val MAX_SSTP_HASH_SIZE: UInt = 0x20u

const val MPRAPI_MPR_SERVER_OBJECT_REVISION_1: UInt = 0x1u

const val MPRAPI_MPR_SERVER_OBJECT_REVISION_2: UInt = 0x2u

const val MPRAPI_MPR_SERVER_OBJECT_REVISION_3: UInt = 0x3u

const val MPRAPI_MPR_SERVER_OBJECT_REVISION_4: UInt = 0x4u

const val MPRAPI_MPR_SERVER_OBJECT_REVISION_5: UInt = 0x5u

const val MPRAPI_MPR_SERVER_SET_CONFIG_OBJECT_REVISION_1: UInt = 0x1u

const val MPRAPI_MPR_SERVER_SET_CONFIG_OBJECT_REVISION_2: UInt = 0x2u

const val MPRAPI_MPR_SERVER_SET_CONFIG_OBJECT_REVISION_3: UInt = 0x3u

const val MPRAPI_MPR_SERVER_SET_CONFIG_OBJECT_REVISION_4: UInt = 0x4u

const val MPRAPI_MPR_SERVER_SET_CONFIG_OBJECT_REVISION_5: UInt = 0x5u

const val MPRAPI_SET_CONFIG_PROTOCOL_FOR_PPTP: UInt = 0x1u

const val MPRAPI_SET_CONFIG_PROTOCOL_FOR_L2TP: UInt = 0x2u

const val MPRAPI_SET_CONFIG_PROTOCOL_FOR_SSTP: UInt = 0x4u

const val MPRAPI_SET_CONFIG_PROTOCOL_FOR_IKEV2: UInt = 0x8u

const val MPRAPI_SET_CONFIG_PROTOCOL_FOR_GRE: UInt = 0x10u

const val ALLOW_NO_AUTH: UInt = 0x1u

const val DO_NOT_ALLOW_NO_AUTH: UInt = 0x0u

const val MPRAPI_RAS_UPDATE_CONNECTION_OBJECT_REVISION_1: UInt = 0x1u

const val MPRAPI_ADMIN_DLL_VERSION_1: UInt = 0x1u

const val MPRAPI_ADMIN_DLL_VERSION_2: UInt = 0x2u

const val MGM_JOIN_STATE_FLAG: UInt = 0x1u

const val MGM_FORWARD_STATE_FLAG: UInt = 0x2u

const val MGM_MFE_STATS_0: UInt = 0x1u

const val MGM_MFE_STATS_1: UInt = 0x2u

const val RTM_MAX_ADDRESS_SIZE: UInt = 0x10u

const val RTM_MAX_VIEWS: UInt = 0x20u

const val RTM_VIEW_ID_UCAST: UInt = 0x0u

const val RTM_VIEW_ID_MCAST: UInt = 0x1u

const val RTM_VIEW_MASK_SIZE: UInt = 0x20u

const val RTM_VIEW_MASK_NONE: UInt = 0x0u

const val RTM_VIEW_MASK_ANY: UInt = 0x0u

const val RTM_VIEW_MASK_UCAST: UInt = 0x1u

const val RTM_VIEW_MASK_MCAST: UInt = 0x2u

const val RTM_VIEW_MASK_ALL: UInt = 0xffffffffu

const val IPV6_ADDRESS_LEN_IN_BYTES: UInt = 0x10u

const val RTM_DEST_FLAG_NATURAL_NET: UInt = 0x1u

const val RTM_DEST_FLAG_FWD_ENGIN_ADD: UInt = 0x2u

const val RTM_DEST_FLAG_DONT_FORWARD: UInt = 0x4u

const val RTM_ROUTE_STATE_CREATED: UInt = 0x0u

const val RTM_ROUTE_STATE_DELETING: UInt = 0x1u

const val RTM_ROUTE_STATE_DELETED: UInt = 0x2u

const val RTM_ROUTE_FLAGS_MARTIAN: UInt = 0x1u

const val RTM_ROUTE_FLAGS_BLACKHOLE: UInt = 0x2u

const val RTM_ROUTE_FLAGS_DISCARD: UInt = 0x4u

const val RTM_ROUTE_FLAGS_INACTIVE: UInt = 0x8u

const val RTM_ROUTE_FLAGS_LOCAL: UInt = 0x10u

const val RTM_ROUTE_FLAGS_REMOTE: UInt = 0x20u

const val RTM_ROUTE_FLAGS_MYSELF: UInt = 0x40u

const val RTM_ROUTE_FLAGS_LOOPBACK: UInt = 0x80u

const val RTM_ROUTE_FLAGS_MCAST: UInt = 0x100u

const val RTM_ROUTE_FLAGS_LOCAL_MCAST: UInt = 0x200u

const val RTM_ROUTE_FLAGS_LIMITED_BC: UInt = 0x400u

const val RTM_ROUTE_FLAGS_ZEROS_NETBC: UInt = 0x1000u

const val RTM_ROUTE_FLAGS_ZEROS_SUBNETBC: UInt = 0x2000u

const val RTM_ROUTE_FLAGS_ONES_NETBC: UInt = 0x4000u

const val RTM_ROUTE_FLAGS_ONES_SUBNETBC: UInt = 0x8000u

const val RTM_NEXTHOP_STATE_CREATED: UInt = 0x0u

const val RTM_NEXTHOP_STATE_DELETED: UInt = 0x1u

const val RTM_NEXTHOP_FLAGS_REMOTE: UInt = 0x1u

const val RTM_NEXTHOP_FLAGS_DOWN: UInt = 0x2u

const val METHOD_TYPE_ALL_METHODS: UInt = 0xffffffffu

const val METHOD_RIP2_NEIGHBOUR_ADDR: UInt = 0x1u

const val METHOD_RIP2_OUTBOUND_INTF: UInt = 0x2u

const val METHOD_RIP2_ROUTE_TAG: UInt = 0x4u

const val METHOD_RIP2_ROUTE_TIMESTAMP: UInt = 0x8u

const val METHOD_BGP4_AS_PATH: UInt = 0x1u

const val METHOD_BGP4_PEER_ID: UInt = 0x2u

const val METHOD_BGP4_PA_ORIGIN: UInt = 0x4u

const val METHOD_BGP4_NEXTHOP_ATTR: UInt = 0x8u

const val RTM_RESUME_METHODS: UInt = 0x0u

const val RTM_BLOCK_METHODS: UInt = 0x1u

const val RTM_ROUTE_CHANGE_FIRST: UInt = 0x1u

const val RTM_ROUTE_CHANGE_NEW: UInt = 0x2u

const val RTM_ROUTE_CHANGE_BEST: UInt = 0x10000u

const val RTM_NEXTHOP_CHANGE_NEW: UInt = 0x1u

const val RTM_MATCH_NONE: UInt = 0x0u

const val RTM_MATCH_OWNER: UInt = 0x1u

const val RTM_MATCH_NEIGHBOUR: UInt = 0x2u

const val RTM_MATCH_PREF: UInt = 0x4u

const val RTM_MATCH_NEXTHOP: UInt = 0x8u

const val RTM_MATCH_INTERFACE: UInt = 0x10u

const val RTM_MATCH_FULL: UInt = 0xffffu

const val RTM_ENUM_START: UInt = 0x0u

const val RTM_ENUM_NEXT: UInt = 0x1u

const val RTM_ENUM_RANGE: UInt = 0x2u

const val RTM_ENUM_ALL_DESTS: UInt = 0x0u

const val RTM_ENUM_OWN_DESTS: UInt = 0x1000000u

const val RTM_ENUM_ALL_ROUTES: UInt = 0x0u

const val RTM_ENUM_OWN_ROUTES: UInt = 0x10000u

const val RTM_NUM_CHANGE_TYPES: UInt = 0x3u

const val RTM_CHANGE_TYPE_ALL: UInt = 0x1u

const val RTM_CHANGE_TYPE_BEST: UInt = 0x2u

const val RTM_CHANGE_TYPE_FORWARDING: UInt = 0x4u

const val RTM_NOTIFY_ONLY_MARKED_DESTS: UInt = 0x10000u

const val RASBASE: UInt = 0x258u

const val PENDING: UInt = 0x258u

const val ERROR_INVALID_PORT_HANDLE: UInt = 0x259u

const val ERROR_PORT_ALREADY_OPEN: UInt = 0x25au

const val ERROR_BUFFER_TOO_SMALL: UInt = 0x25bu

const val ERROR_WRONG_INFO_SPECIFIED: UInt = 0x25cu

const val ERROR_CANNOT_SET_PORT_INFO: UInt = 0x25du

const val ERROR_PORT_NOT_CONNECTED: UInt = 0x25eu

const val ERROR_EVENT_INVALID: UInt = 0x25fu

const val ERROR_DEVICE_DOES_NOT_EXIST: UInt = 0x260u

const val ERROR_DEVICETYPE_DOES_NOT_EXIST: UInt = 0x261u

const val ERROR_BUFFER_INVALID: UInt = 0x262u

const val ERROR_ROUTE_NOT_AVAILABLE: UInt = 0x263u

const val ERROR_ROUTE_NOT_ALLOCATED: UInt = 0x264u

const val ERROR_INVALID_COMPRESSION_SPECIFIED: UInt = 0x265u

const val ERROR_OUT_OF_BUFFERS: UInt = 0x266u

const val ERROR_PORT_NOT_FOUND: UInt = 0x267u

const val ERROR_ASYNC_REQUEST_PENDING: UInt = 0x268u

const val ERROR_ALREADY_DISCONNECTING: UInt = 0x269u

const val ERROR_PORT_NOT_OPEN: UInt = 0x26au

const val ERROR_PORT_DISCONNECTED: UInt = 0x26bu

const val ERROR_NO_ENDPOINTS: UInt = 0x26cu

const val ERROR_CANNOT_OPEN_PHONEBOOK: UInt = 0x26du

const val ERROR_CANNOT_LOAD_PHONEBOOK: UInt = 0x26eu

const val ERROR_CANNOT_FIND_PHONEBOOK_ENTRY: UInt = 0x26fu

const val ERROR_CANNOT_WRITE_PHONEBOOK: UInt = 0x270u

const val ERROR_CORRUPT_PHONEBOOK: UInt = 0x271u

const val ERROR_CANNOT_LOAD_STRING: UInt = 0x272u

const val ERROR_KEY_NOT_FOUND: UInt = 0x273u

const val ERROR_DISCONNECTION: UInt = 0x274u

const val ERROR_REMOTE_DISCONNECTION: UInt = 0x275u

const val ERROR_HARDWARE_FAILURE: UInt = 0x276u

const val ERROR_USER_DISCONNECTION: UInt = 0x277u

const val ERROR_INVALID_SIZE: UInt = 0x278u

const val ERROR_PORT_NOT_AVAILABLE: UInt = 0x279u

const val ERROR_CANNOT_PROJECT_CLIENT: UInt = 0x27au

const val ERROR_UNKNOWN: UInt = 0x27bu

const val ERROR_WRONG_DEVICE_ATTACHED: UInt = 0x27cu

const val ERROR_BAD_STRING: UInt = 0x27du

const val ERROR_REQUEST_TIMEOUT: UInt = 0x27eu

const val ERROR_CANNOT_GET_LANA: UInt = 0x27fu

const val ERROR_NETBIOS_ERROR: UInt = 0x280u

const val ERROR_SERVER_OUT_OF_RESOURCES: UInt = 0x281u

const val ERROR_NAME_EXISTS_ON_NET: UInt = 0x282u

const val ERROR_SERVER_GENERAL_NET_FAILURE: UInt = 0x283u

const val WARNING_MSG_ALIAS_NOT_ADDED: UInt = 0x284u

const val ERROR_AUTH_INTERNAL: UInt = 0x285u

const val ERROR_RESTRICTED_LOGON_HOURS: UInt = 0x286u

const val ERROR_ACCT_DISABLED: UInt = 0x287u

const val ERROR_PASSWD_EXPIRED: UInt = 0x288u

const val ERROR_NO_DIALIN_PERMISSION: UInt = 0x289u

const val ERROR_SERVER_NOT_RESPONDING: UInt = 0x28au

const val ERROR_FROM_DEVICE: UInt = 0x28bu

const val ERROR_UNRECOGNIZED_RESPONSE: UInt = 0x28cu

const val ERROR_MACRO_NOT_FOUND: UInt = 0x28du

const val ERROR_MACRO_NOT_DEFINED: UInt = 0x28eu

const val ERROR_MESSAGE_MACRO_NOT_FOUND: UInt = 0x28fu

const val ERROR_DEFAULTOFF_MACRO_NOT_FOUND: UInt = 0x290u

const val ERROR_FILE_COULD_NOT_BE_OPENED: UInt = 0x291u

const val ERROR_DEVICENAME_TOO_LONG: UInt = 0x292u

const val ERROR_DEVICENAME_NOT_FOUND: UInt = 0x293u

const val ERROR_NO_RESPONSES: UInt = 0x294u

const val ERROR_NO_COMMAND_FOUND: UInt = 0x295u

const val ERROR_WRONG_KEY_SPECIFIED: UInt = 0x296u

const val ERROR_UNKNOWN_DEVICE_TYPE: UInt = 0x297u

const val ERROR_ALLOCATING_MEMORY: UInt = 0x298u

const val ERROR_PORT_NOT_CONFIGURED: UInt = 0x299u

const val ERROR_DEVICE_NOT_READY: UInt = 0x29au

const val ERROR_READING_INI_FILE: UInt = 0x29bu

const val ERROR_NO_CONNECTION: UInt = 0x29cu

const val ERROR_BAD_USAGE_IN_INI_FILE: UInt = 0x29du

const val ERROR_READING_SECTIONNAME: UInt = 0x29eu

const val ERROR_READING_DEVICETYPE: UInt = 0x29fu

const val ERROR_READING_DEVICENAME: UInt = 0x2a0u

const val ERROR_READING_USAGE: UInt = 0x2a1u

const val ERROR_READING_MAXCONNECTBPS: UInt = 0x2a2u

const val ERROR_READING_MAXCARRIERBPS: UInt = 0x2a3u

const val ERROR_LINE_BUSY: UInt = 0x2a4u

const val ERROR_VOICE_ANSWER: UInt = 0x2a5u

const val ERROR_NO_ANSWER: UInt = 0x2a6u

const val ERROR_NO_CARRIER: UInt = 0x2a7u

const val ERROR_NO_DIALTONE: UInt = 0x2a8u

const val ERROR_IN_COMMAND: UInt = 0x2a9u

const val ERROR_WRITING_SECTIONNAME: UInt = 0x2aau

const val ERROR_WRITING_DEVICETYPE: UInt = 0x2abu

const val ERROR_WRITING_DEVICENAME: UInt = 0x2acu

const val ERROR_WRITING_MAXCONNECTBPS: UInt = 0x2adu

const val ERROR_WRITING_MAXCARRIERBPS: UInt = 0x2aeu

const val ERROR_WRITING_USAGE: UInt = 0x2afu

const val ERROR_WRITING_DEFAULTOFF: UInt = 0x2b0u

const val ERROR_READING_DEFAULTOFF: UInt = 0x2b1u

const val ERROR_EMPTY_INI_FILE: UInt = 0x2b2u

const val ERROR_AUTHENTICATION_FAILURE: UInt = 0x2b3u

const val ERROR_PORT_OR_DEVICE: UInt = 0x2b4u

const val ERROR_NOT_BINARY_MACRO: UInt = 0x2b5u

const val ERROR_DCB_NOT_FOUND: UInt = 0x2b6u

const val ERROR_STATE_MACHINES_NOT_STARTED: UInt = 0x2b7u

const val ERROR_STATE_MACHINES_ALREADY_STARTED: UInt = 0x2b8u

const val ERROR_PARTIAL_RESPONSE_LOOPING: UInt = 0x2b9u

const val ERROR_UNKNOWN_RESPONSE_KEY: UInt = 0x2bau

const val ERROR_RECV_BUF_FULL: UInt = 0x2bbu

const val ERROR_CMD_TOO_LONG: UInt = 0x2bcu

const val ERROR_UNSUPPORTED_BPS: UInt = 0x2bdu

const val ERROR_UNEXPECTED_RESPONSE: UInt = 0x2beu

const val ERROR_INTERACTIVE_MODE: UInt = 0x2bfu

const val ERROR_BAD_CALLBACK_NUMBER: UInt = 0x2c0u

const val ERROR_INVALID_AUTH_STATE: UInt = 0x2c1u

const val ERROR_WRITING_INITBPS: UInt = 0x2c2u

const val ERROR_X25_DIAGNOSTIC: UInt = 0x2c3u

const val ERROR_ACCT_EXPIRED: UInt = 0x2c4u

const val ERROR_CHANGING_PASSWORD: UInt = 0x2c5u

const val ERROR_OVERRUN: UInt = 0x2c6u

const val ERROR_RASMAN_CANNOT_INITIALIZE: UInt = 0x2c7u

const val ERROR_BIPLEX_PORT_NOT_AVAILABLE: UInt = 0x2c8u

const val ERROR_NO_ACTIVE_ISDN_LINES: UInt = 0x2c9u

const val ERROR_NO_ISDN_CHANNELS_AVAILABLE: UInt = 0x2cau

const val ERROR_TOO_MANY_LINE_ERRORS: UInt = 0x2cbu

const val ERROR_IP_CONFIGURATION: UInt = 0x2ccu

const val ERROR_NO_IP_ADDRESSES: UInt = 0x2cdu

const val ERROR_PPP_TIMEOUT: UInt = 0x2ceu

const val ERROR_PPP_REMOTE_TERMINATED: UInt = 0x2cfu

const val ERROR_PPP_NO_PROTOCOLS_CONFIGURED: UInt = 0x2d0u

const val ERROR_PPP_NO_RESPONSE: UInt = 0x2d1u

const val ERROR_PPP_INVALID_PACKET: UInt = 0x2d2u

const val ERROR_PHONE_NUMBER_TOO_LONG: UInt = 0x2d3u

const val ERROR_IPXCP_NO_DIALOUT_CONFIGURED: UInt = 0x2d4u

const val ERROR_IPXCP_NO_DIALIN_CONFIGURED: UInt = 0x2d5u

const val ERROR_IPXCP_DIALOUT_ALREADY_ACTIVE: UInt = 0x2d6u

const val ERROR_ACCESSING_TCPCFGDLL: UInt = 0x2d7u

const val ERROR_NO_IP_RAS_ADAPTER: UInt = 0x2d8u

const val ERROR_SLIP_REQUIRES_IP: UInt = 0x2d9u

const val ERROR_PROJECTION_NOT_COMPLETE: UInt = 0x2dau

const val ERROR_PROTOCOL_NOT_CONFIGURED: UInt = 0x2dbu

const val ERROR_PPP_NOT_CONVERGING: UInt = 0x2dcu

const val ERROR_PPP_CP_REJECTED: UInt = 0x2ddu

const val ERROR_PPP_LCP_TERMINATED: UInt = 0x2deu

const val ERROR_PPP_REQUIRED_ADDRESS_REJECTED: UInt = 0x2dfu

const val ERROR_PPP_NCP_TERMINATED: UInt = 0x2e0u

const val ERROR_PPP_LOOPBACK_DETECTED: UInt = 0x2e1u

const val ERROR_PPP_NO_ADDRESS_ASSIGNED: UInt = 0x2e2u

const val ERROR_CANNOT_USE_LOGON_CREDENTIALS: UInt = 0x2e3u

const val ERROR_TAPI_CONFIGURATION: UInt = 0x2e4u

const val ERROR_NO_LOCAL_ENCRYPTION: UInt = 0x2e5u

const val ERROR_NO_REMOTE_ENCRYPTION: UInt = 0x2e6u

const val ERROR_REMOTE_REQUIRES_ENCRYPTION: UInt = 0x2e7u

const val ERROR_IPXCP_NET_NUMBER_CONFLICT: UInt = 0x2e8u

const val ERROR_INVALID_SMM: UInt = 0x2e9u

const val ERROR_SMM_UNINITIALIZED: UInt = 0x2eau

const val ERROR_NO_MAC_FOR_PORT: UInt = 0x2ebu

const val ERROR_SMM_TIMEOUT: UInt = 0x2ecu

const val ERROR_BAD_PHONE_NUMBER: UInt = 0x2edu

const val ERROR_WRONG_MODULE: UInt = 0x2eeu

const val ERROR_INVALID_CALLBACK_NUMBER: UInt = 0x2efu

const val ERROR_SCRIPT_SYNTAX: UInt = 0x2f0u

const val ERROR_HANGUP_FAILED: UInt = 0x2f1u

const val ERROR_BUNDLE_NOT_FOUND: UInt = 0x2f2u

const val ERROR_CANNOT_DO_CUSTOMDIAL: UInt = 0x2f3u

const val ERROR_DIAL_ALREADY_IN_PROGRESS: UInt = 0x2f4u

const val ERROR_RASAUTO_CANNOT_INITIALIZE: UInt = 0x2f5u

const val ERROR_CONNECTION_ALREADY_SHARED: UInt = 0x2f6u

const val ERROR_SHARING_CHANGE_FAILED: UInt = 0x2f7u

const val ERROR_SHARING_ROUTER_INSTALL: UInt = 0x2f8u

const val ERROR_SHARE_CONNECTION_FAILED: UInt = 0x2f9u

const val ERROR_SHARING_PRIVATE_INSTALL: UInt = 0x2fau

const val ERROR_CANNOT_SHARE_CONNECTION: UInt = 0x2fbu

const val ERROR_NO_SMART_CARD_READER: UInt = 0x2fcu

const val ERROR_SHARING_ADDRESS_EXISTS: UInt = 0x2fdu

const val ERROR_NO_CERTIFICATE: UInt = 0x2feu

const val ERROR_SHARING_MULTIPLE_ADDRESSES: UInt = 0x2ffu

const val ERROR_FAILED_TO_ENCRYPT: UInt = 0x300u

const val ERROR_BAD_ADDRESS_SPECIFIED: UInt = 0x301u

const val ERROR_CONNECTION_REJECT: UInt = 0x302u

const val ERROR_CONGESTION: UInt = 0x303u

const val ERROR_INCOMPATIBLE: UInt = 0x304u

const val ERROR_NUMBERCHANGED: UInt = 0x305u

const val ERROR_TEMPFAILURE: UInt = 0x306u

const val ERROR_BLOCKED: UInt = 0x307u

const val ERROR_DONOTDISTURB: UInt = 0x308u

const val ERROR_OUTOFORDER: UInt = 0x309u

const val ERROR_UNABLE_TO_AUTHENTICATE_SERVER: UInt = 0x30au

const val ERROR_SMART_CARD_REQUIRED: UInt = 0x30bu

const val ERROR_INVALID_FUNCTION_FOR_ENTRY: UInt = 0x30cu

const val ERROR_CERT_FOR_ENCRYPTION_NOT_FOUND: UInt = 0x30du

const val ERROR_SHARING_RRAS_CONFLICT: UInt = 0x30eu

const val ERROR_SHARING_NO_PRIVATE_LAN: UInt = 0x30fu

const val ERROR_NO_DIFF_USER_AT_LOGON: UInt = 0x310u

const val ERROR_NO_REG_CERT_AT_LOGON: UInt = 0x311u

const val ERROR_OAKLEY_NO_CERT: UInt = 0x312u

const val ERROR_OAKLEY_AUTH_FAIL: UInt = 0x313u

const val ERROR_OAKLEY_ATTRIB_FAIL: UInt = 0x314u

const val ERROR_OAKLEY_GENERAL_PROCESSING: UInt = 0x315u

const val ERROR_OAKLEY_NO_PEER_CERT: UInt = 0x316u

const val ERROR_OAKLEY_NO_POLICY: UInt = 0x317u

const val ERROR_OAKLEY_TIMED_OUT: UInt = 0x318u

const val ERROR_OAKLEY_ERROR: UInt = 0x319u

const val ERROR_UNKNOWN_FRAMED_PROTOCOL: UInt = 0x31au

const val ERROR_WRONG_TUNNEL_TYPE: UInt = 0x31bu

const val ERROR_UNKNOWN_SERVICE_TYPE: UInt = 0x31cu

const val ERROR_CONNECTING_DEVICE_NOT_FOUND: UInt = 0x31du

const val ERROR_NO_EAPTLS_CERTIFICATE: UInt = 0x31eu

const val ERROR_SHARING_HOST_ADDRESS_CONFLICT: UInt = 0x31fu

const val ERROR_AUTOMATIC_VPN_FAILED: UInt = 0x320u

const val ERROR_VALIDATING_SERVER_CERT: UInt = 0x321u

const val ERROR_READING_SCARD: UInt = 0x322u

const val ERROR_INVALID_PEAP_COOKIE_CONFIG: UInt = 0x323u

const val ERROR_INVALID_PEAP_COOKIE_USER: UInt = 0x324u

const val ERROR_INVALID_MSCHAPV2_CONFIG: UInt = 0x325u

const val ERROR_VPN_GRE_BLOCKED: UInt = 0x326u

const val ERROR_VPN_DISCONNECT: UInt = 0x327u

const val ERROR_VPN_REFUSED: UInt = 0x328u

const val ERROR_VPN_TIMEOUT: UInt = 0x329u

const val ERROR_VPN_BAD_CERT: UInt = 0x32au

const val ERROR_VPN_BAD_PSK: UInt = 0x32bu

const val ERROR_SERVER_POLICY: UInt = 0x32cu

const val ERROR_BROADBAND_ACTIVE: UInt = 0x32du

const val ERROR_BROADBAND_NO_NIC: UInt = 0x32eu

const val ERROR_BROADBAND_TIMEOUT: UInt = 0x32fu

const val ERROR_FEATURE_DEPRECATED: UInt = 0x330u

const val ERROR_CANNOT_DELETE: UInt = 0x331u

const val ERROR_RASQEC_RESOURCE_CREATION_FAILED: UInt = 0x332u

const val ERROR_RASQEC_NAPAGENT_NOT_ENABLED: UInt = 0x333u

const val ERROR_RASQEC_NAPAGENT_NOT_CONNECTED: UInt = 0x334u

const val ERROR_RASQEC_CONN_DOESNOTEXIST: UInt = 0x335u

const val ERROR_RASQEC_TIMEOUT: UInt = 0x336u

const val ERROR_PEAP_CRYPTOBINDING_INVALID: UInt = 0x337u

const val ERROR_PEAP_CRYPTOBINDING_NOTRECEIVED: UInt = 0x338u

const val ERROR_INVALID_VPNSTRATEGY: UInt = 0x339u

const val ERROR_EAPTLS_CACHE_CREDENTIALS_INVALID: UInt = 0x33au

const val ERROR_IPSEC_SERVICE_STOPPED: UInt = 0x33bu

const val ERROR_IDLE_TIMEOUT: UInt = 0x33cu

const val ERROR_LINK_FAILURE: UInt = 0x33du

const val ERROR_USER_LOGOFF: UInt = 0x33eu

const val ERROR_FAST_USER_SWITCH: UInt = 0x33fu

const val ERROR_HIBERNATION: UInt = 0x340u

const val ERROR_SYSTEM_SUSPENDED: UInt = 0x341u

const val ERROR_RASMAN_SERVICE_STOPPED: UInt = 0x342u

const val ERROR_INVALID_SERVER_CERT: UInt = 0x343u

const val ERROR_NOT_NAP_CAPABLE: UInt = 0x344u

const val ERROR_INVALID_TUNNELID: UInt = 0x345u

const val ERROR_UPDATECONNECTION_REQUEST_IN_PROCESS: UInt = 0x346u

const val ERROR_PROTOCOL_ENGINE_DISABLED: UInt = 0x347u

const val ERROR_INTERNAL_ADDRESS_FAILURE: UInt = 0x348u

const val ERROR_FAILED_CP_REQUIRED: UInt = 0x349u

const val ERROR_TS_UNACCEPTABLE: UInt = 0x34au

const val ERROR_MOBIKE_DISABLED: UInt = 0x34bu

const val ERROR_CANNOT_INITIATE_MOBIKE_UPDATE: UInt = 0x34cu

const val ERROR_PEAP_SERVER_REJECTED_CLIENT_TLV: UInt = 0x34du

const val ERROR_INVALID_PREFERENCES: UInt = 0x34eu

const val ERROR_EAPTLS_SCARD_CACHE_CREDENTIALS_INVALID: UInt = 0x34fu

const val ERROR_SSTP_COOKIE_SET_FAILURE: UInt = 0x350u

const val ERROR_INVALID_PEAP_COOKIE_ATTRIBUTES: UInt = 0x351u

const val ERROR_EAP_METHOD_NOT_INSTALLED: UInt = 0x352u

const val ERROR_EAP_METHOD_DOES_NOT_SUPPORT_SSO: UInt = 0x353u

const val ERROR_EAP_METHOD_OPERATION_NOT_SUPPORTED: UInt = 0x354u

const val ERROR_EAP_USER_CERT_INVALID: UInt = 0x355u

const val ERROR_EAP_USER_CERT_EXPIRED: UInt = 0x356u

const val ERROR_EAP_USER_CERT_REVOKED: UInt = 0x357u

const val ERROR_EAP_USER_CERT_OTHER_ERROR: UInt = 0x358u

const val ERROR_EAP_SERVER_CERT_INVALID: UInt = 0x359u

const val ERROR_EAP_SERVER_CERT_EXPIRED: UInt = 0x35au

const val ERROR_EAP_SERVER_CERT_REVOKED: UInt = 0x35bu

const val ERROR_EAP_SERVER_CERT_OTHER_ERROR: UInt = 0x35cu

const val ERROR_EAP_USER_ROOT_CERT_NOT_FOUND: UInt = 0x35du

const val ERROR_EAP_USER_ROOT_CERT_INVALID: UInt = 0x35eu

const val ERROR_EAP_USER_ROOT_CERT_EXPIRED: UInt = 0x35fu

const val ERROR_EAP_SERVER_ROOT_CERT_NOT_FOUND: UInt = 0x360u

const val ERROR_EAP_SERVER_ROOT_CERT_INVALID: UInt = 0x361u

const val ERROR_EAP_SERVER_ROOT_CERT_NAME_REQUIRED: UInt = 0x362u

const val ERROR_PEAP_IDENTITY_MISMATCH: UInt = 0x363u

const val ERROR_DNSNAME_NOT_RESOLVABLE: UInt = 0x364u

const val ERROR_EAPTLS_PASSWD_INVALID: UInt = 0x365u

const val ERROR_IKEV2_PSK_INTERFACE_ALREADY_EXISTS: UInt = 0x366u

const val ERROR_INVALID_DESTINATION_IP: UInt = 0x367u

const val ERROR_INVALID_INTERFACE_CONFIG: UInt = 0x368u

const val ERROR_VPN_PLUGIN_GENERIC: UInt = 0x369u

const val ERROR_SSO_CERT_MISSING: UInt = 0x36au

const val ERROR_DEVICE_COMPLIANCE: UInt = 0x36bu

const val ERROR_PLUGIN_NOT_INSTALLED: UInt = 0x36cu

const val ERROR_ACTION_REQUIRED: UInt = 0x36du

const val ERROR_WINHTTP_AUTO_PROXY_SERVICE: UInt = 0x36eu

const val RASBASEEND: UInt = 0x36eu

fun RasDialA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?, param5: CPointer<*>?): UInt = proc(procs, 0, "RASAPI32.dll", "RasDialA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4), address(param5)).toUInt()

fun RasDialA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?, param5: CValuesRef<*>?): UInt = memScoped { RasDialA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this), param5?.getPointer(this)) }

fun RasDialW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?, param5: CPointer<*>?): UInt = proc(procs, 1, "RASAPI32.dll", "RasDialW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4), address(param5)).toUInt()

fun RasDialW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?, param5: CValuesRef<*>?): UInt = memScoped { RasDialW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this), param5?.getPointer(this)) }

fun RasEnumConnectionsA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 2, "RASAPI32.dll", "RasEnumConnectionsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasEnumConnectionsA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasEnumConnectionsA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasEnumConnectionsW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 3, "RASAPI32.dll", "RasEnumConnectionsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasEnumConnectionsW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasEnumConnectionsW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasEnumEntriesA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: CPointer<*>?, param4: CPointer<*>?): UInt = proc(procs, 4, "RASAPI32.dll", "RasEnumEntriesA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), address(param3), address(param4)).toUInt()

fun RasEnumEntriesA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: CValuesRef<*>?, param4: CValuesRef<*>?): UInt = memScoped { RasEnumEntriesA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3?.getPointer(this), param4?.getPointer(this)) }

fun RasEnumEntriesW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: CPointer<*>?, param4: CPointer<*>?): UInt = proc(procs, 5, "RASAPI32.dll", "RasEnumEntriesW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), address(param3), address(param4)).toUInt()

fun RasEnumEntriesW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: CValuesRef<*>?, param4: CValuesRef<*>?): UInt = memScoped { RasEnumEntriesW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3?.getPointer(this), param4?.getPointer(this)) }

fun RasGetConnectStatusA(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 6, "RASAPI32.dll", "RasGetConnectStatusA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasGetConnectStatusA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasGetConnectStatusA(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasGetConnectStatusW(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 7, "RASAPI32.dll", "RasGetConnectStatusW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasGetConnectStatusW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasGetConnectStatusW(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasGetErrorStringA(ResourceId: UInt, lpszString: CPointer<*>?, InBufSize: UInt): UInt = proc(procs, 8, "RASAPI32.dll", "RasGetErrorStringA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(ResourceId.toInt(), address(lpszString), InBufSize.toInt()).toUInt()

fun RasGetErrorStringA(ResourceId: UInt, lpszString: CValuesRef<*>?, InBufSize: UInt): UInt = memScoped { RasGetErrorStringA(ResourceId, lpszString?.getPointer(this), InBufSize) }

fun RasGetErrorStringW(ResourceId: UInt, lpszString: CPointer<*>?, InBufSize: UInt): UInt = proc(procs, 9, "RASAPI32.dll", "RasGetErrorStringW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(ResourceId.toInt(), address(lpszString), InBufSize.toInt()).toUInt()

fun RasGetErrorStringW(ResourceId: UInt, lpszString: CValuesRef<*>?, InBufSize: UInt): UInt = memScoped { RasGetErrorStringW(ResourceId, lpszString?.getPointer(this), InBufSize) }

fun RasHangUpA(param0: CPointer<*>?): UInt = proc(procs, 10, "RASAPI32.dll", "RasHangUpA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun RasHangUpA(param0: CValuesRef<*>?): UInt = memScoped { RasHangUpA(param0?.getPointer(this)) }

fun RasHangUpW(param0: CPointer<*>?): UInt = proc(procs, 11, "RASAPI32.dll", "RasHangUpW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun RasHangUpW(param0: CValuesRef<*>?): UInt = memScoped { RasHangUpW(param0?.getPointer(this)) }

fun RasGetProjectionInfoA(param0: CPointer<*>?, param1: Int, param2: CPointer<*>?, param3: CPointer<*>?): UInt = proc(procs, 12, "RASAPI32.dll", "RasGetProjectionInfoA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(param0), param1, address(param2), address(param3)).toUInt()

fun RasGetProjectionInfoA(param0: CValuesRef<*>?, param1: Int, param2: CValuesRef<*>?, param3: CValuesRef<*>?): UInt = memScoped { RasGetProjectionInfoA(param0?.getPointer(this), param1, param2?.getPointer(this), param3?.getPointer(this)) }

fun RasGetProjectionInfoW(param0: CPointer<*>?, param1: Int, param2: CPointer<*>?, param3: CPointer<*>?): UInt = proc(procs, 13, "RASAPI32.dll", "RasGetProjectionInfoW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(param0), param1, address(param2), address(param3)).toUInt()

fun RasGetProjectionInfoW(param0: CValuesRef<*>?, param1: Int, param2: CValuesRef<*>?, param3: CValuesRef<*>?): UInt = memScoped { RasGetProjectionInfoW(param0?.getPointer(this), param1, param2?.getPointer(this), param3?.getPointer(this)) }

fun RasCreatePhonebookEntryA(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 14, "RASAPI32.dll", "RasCreatePhonebookEntryA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasCreatePhonebookEntryA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasCreatePhonebookEntryA(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasCreatePhonebookEntryW(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 15, "RASAPI32.dll", "RasCreatePhonebookEntryW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasCreatePhonebookEntryW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasCreatePhonebookEntryW(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasEditPhonebookEntryA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 16, "RASAPI32.dll", "RasEditPhonebookEntryA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasEditPhonebookEntryA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasEditPhonebookEntryA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasEditPhonebookEntryW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 17, "RASAPI32.dll", "RasEditPhonebookEntryW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasEditPhonebookEntryW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasEditPhonebookEntryW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasSetEntryDialParamsA(param0: CPointer<*>?, param1: CPointer<*>?, param2: Int): UInt = proc(procs, 18, "RASAPI32.dll", "RasSetEntryDialParamsA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(param1), param2).toUInt()

fun RasSetEntryDialParamsA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: Int): UInt = memScoped { RasSetEntryDialParamsA(param0?.getPointer(this), param1?.getPointer(this), param2) }

fun RasSetEntryDialParamsW(param0: CPointer<*>?, param1: CPointer<*>?, param2: Int): UInt = proc(procs, 19, "RASAPI32.dll", "RasSetEntryDialParamsW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(param1), param2).toUInt()

fun RasSetEntryDialParamsW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: Int): UInt = memScoped { RasSetEntryDialParamsW(param0?.getPointer(this), param1?.getPointer(this), param2) }

fun RasGetEntryDialParamsA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 20, "RASAPI32.dll", "RasGetEntryDialParamsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasGetEntryDialParamsA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasGetEntryDialParamsA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasGetEntryDialParamsW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 21, "RASAPI32.dll", "RasGetEntryDialParamsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasGetEntryDialParamsW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasGetEntryDialParamsW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasEnumDevicesA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 22, "RASAPI32.dll", "RasEnumDevicesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasEnumDevicesA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasEnumDevicesA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasEnumDevicesW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 23, "RASAPI32.dll", "RasEnumDevicesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasEnumDevicesW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasEnumDevicesW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasGetCountryInfoA(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 24, "RASAPI32.dll", "RasGetCountryInfoA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasGetCountryInfoA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasGetCountryInfoA(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasGetCountryInfoW(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 25, "RASAPI32.dll", "RasGetCountryInfoW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasGetCountryInfoW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasGetCountryInfoW(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasGetEntryPropertiesA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: CPointer<*>?, param4: CPointer<*>?, param5: CPointer<*>?): UInt = proc(procs, 26, "RASAPI32.dll", "RasGetEntryPropertiesA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), address(param3), address(param4), address(param5)).toUInt()

fun RasGetEntryPropertiesA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: CValuesRef<*>?, param4: CValuesRef<*>?, param5: CValuesRef<*>?): UInt = memScoped { RasGetEntryPropertiesA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3?.getPointer(this), param4?.getPointer(this), param5?.getPointer(this)) }

fun RasGetEntryPropertiesW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: CPointer<*>?, param4: CPointer<*>?, param5: CPointer<*>?): UInt = proc(procs, 27, "RASAPI32.dll", "RasGetEntryPropertiesW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), address(param3), address(param4), address(param5)).toUInt()

fun RasGetEntryPropertiesW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: CValuesRef<*>?, param4: CValuesRef<*>?, param5: CValuesRef<*>?): UInt = memScoped { RasGetEntryPropertiesW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3?.getPointer(this), param4?.getPointer(this), param5?.getPointer(this)) }

fun RasSetEntryPropertiesA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?, param5: UInt): UInt = proc(procs, 28, "RASAPI32.dll", "RasSetEntryPropertiesA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4), param5.toInt()).toUInt()

fun RasSetEntryPropertiesA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?, param5: UInt): UInt = memScoped { RasSetEntryPropertiesA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this), param5) }

fun RasSetEntryPropertiesW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: UInt, param4: CPointer<*>?, param5: UInt): UInt = proc(procs, 29, "RASAPI32.dll", "RasSetEntryPropertiesW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(param0), address(param1), address(param2), param3.toInt(), address(param4), param5.toInt()).toUInt()

fun RasSetEntryPropertiesW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: UInt, param4: CValuesRef<*>?, param5: UInt): UInt = memScoped { RasSetEntryPropertiesW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3, param4?.getPointer(this), param5) }

fun RasRenameEntryA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 30, "RASAPI32.dll", "RasRenameEntryA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasRenameEntryA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasRenameEntryA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasRenameEntryW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 31, "RASAPI32.dll", "RasRenameEntryW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasRenameEntryW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasRenameEntryW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasDeleteEntryA(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 32, "RASAPI32.dll", "RasDeleteEntryA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasDeleteEntryA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasDeleteEntryA(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasDeleteEntryW(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 33, "RASAPI32.dll", "RasDeleteEntryW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasDeleteEntryW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasDeleteEntryW(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasValidateEntryNameA(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 34, "RASAPI32.dll", "RasValidateEntryNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasValidateEntryNameA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasValidateEntryNameA(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasValidateEntryNameW(param0: CPointer<*>?, param1: CPointer<*>?): UInt = proc(procs, 35, "RASAPI32.dll", "RasValidateEntryNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1)).toUInt()

fun RasValidateEntryNameW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): UInt = memScoped { RasValidateEntryNameW(param0?.getPointer(this), param1?.getPointer(this)) }

fun RasConnectionNotificationA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt): UInt = proc(procs, 36, "RASAPI32.dll", "RasConnectionNotificationA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(param1), param2.toInt()).toUInt()

fun RasConnectionNotificationA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt): UInt = memScoped { RasConnectionNotificationA(param0?.getPointer(this), param1?.getPointer(this), param2) }

fun RasConnectionNotificationW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt): UInt = proc(procs, 37, "RASAPI32.dll", "RasConnectionNotificationW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(param1), param2.toInt()).toUInt()

fun RasConnectionNotificationW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt): UInt = memScoped { RasConnectionNotificationW(param0?.getPointer(this), param1?.getPointer(this), param2) }

fun RasGetSubEntryHandleA(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 38, "RASAPI32.dll", "RasGetSubEntryHandleA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun RasGetSubEntryHandleA(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { RasGetSubEntryHandleA(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun RasGetSubEntryHandleW(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 39, "RASAPI32.dll", "RasGetSubEntryHandleW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun RasGetSubEntryHandleW(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { RasGetSubEntryHandleW(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun RasGetCredentialsA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 40, "RASAPI32.dll", "RasGetCredentialsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasGetCredentialsA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasGetCredentialsA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasGetCredentialsW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 41, "RASAPI32.dll", "RasGetCredentialsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2)).toUInt()

fun RasGetCredentialsW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasGetCredentialsW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun RasSetCredentialsA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: Int): UInt = proc(procs, 42, "RASAPI32.dll", "RasSetCredentialsA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(param0), address(param1), address(param2), param3).toUInt()

fun RasSetCredentialsA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: Int): UInt = memScoped { RasSetCredentialsA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3) }

fun RasSetCredentialsW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: Int): UInt = proc(procs, 43, "RASAPI32.dll", "RasSetCredentialsW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(param0), address(param1), address(param2), param3).toUInt()

fun RasSetCredentialsW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: Int): UInt = memScoped { RasSetCredentialsW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3) }

fun RasGetSubEntryPropertiesA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?, param4: CPointer<*>?, param5: CPointer<*>?, param6: CPointer<*>?): UInt = proc(procs, 44, "RASAPI32.dll", "RasGetSubEntryPropertiesA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3), address(param4), address(param5), address(param6)).toUInt()

fun RasGetSubEntryPropertiesA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?, param4: CValuesRef<*>?, param5: CValuesRef<*>?, param6: CValuesRef<*>?): UInt = memScoped { RasGetSubEntryPropertiesA(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this), param4?.getPointer(this), param5?.getPointer(this), param6?.getPointer(this)) }

fun RasGetSubEntryPropertiesW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?, param4: CPointer<*>?, param5: CPointer<*>?, param6: CPointer<*>?): UInt = proc(procs, 45, "RASAPI32.dll", "RasGetSubEntryPropertiesW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3), address(param4), address(param5), address(param6)).toUInt()

fun RasGetSubEntryPropertiesW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?, param4: CValuesRef<*>?, param5: CValuesRef<*>?, param6: CValuesRef<*>?): UInt = memScoped { RasGetSubEntryPropertiesW(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this), param4?.getPointer(this), param5?.getPointer(this), param6?.getPointer(this)) }

fun RasSetSubEntryPropertiesA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?, param4: UInt, param5: CPointer<*>?, param6: UInt): UInt = proc(procs, 46, "RASAPI32.dll", "RasSetSubEntryPropertiesA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3), param4.toInt(), address(param5), param6.toInt()).toUInt()

fun RasSetSubEntryPropertiesA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?, param4: UInt, param5: CValuesRef<*>?, param6: UInt): UInt = memScoped { RasSetSubEntryPropertiesA(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this), param4, param5?.getPointer(this), param6) }

fun RasSetSubEntryPropertiesW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?, param4: UInt, param5: CPointer<*>?, param6: UInt): UInt = proc(procs, 47, "RASAPI32.dll", "RasSetSubEntryPropertiesW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3), param4.toInt(), address(param5), param6.toInt()).toUInt()

fun RasSetSubEntryPropertiesW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?, param4: UInt, param5: CValuesRef<*>?, param6: UInt): UInt = memScoped { RasSetSubEntryPropertiesW(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this), param4, param5?.getPointer(this), param6) }

fun RasGetAutodialAddressA(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: CPointer<*>?, param4: CPointer<*>?): UInt = proc(procs, 48, "RASAPI32.dll", "RasGetAutodialAddressA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), address(param3), address(param4)).toUInt()

fun RasGetAutodialAddressA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: CValuesRef<*>?, param4: CValuesRef<*>?): UInt = memScoped { RasGetAutodialAddressA(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3?.getPointer(this), param4?.getPointer(this)) }

fun RasGetAutodialAddressW(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?, param3: CPointer<*>?, param4: CPointer<*>?): UInt = proc(procs, 49, "RASAPI32.dll", "RasGetAutodialAddressW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(param0), address(param1), address(param2), address(param3), address(param4)).toUInt()

fun RasGetAutodialAddressW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?, param3: CValuesRef<*>?, param4: CValuesRef<*>?): UInt = memScoped { RasGetAutodialAddressW(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this), param3?.getPointer(this), param4?.getPointer(this)) }

fun RasSetAutodialAddressA(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?, param3: UInt, param4: UInt): UInt = proc(procs, 50, "RASAPI32.dll", "RasSetAutodialAddressA").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(param0), param1.toInt(), address(param2), param3.toInt(), param4.toInt()).toUInt()

fun RasSetAutodialAddressA(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?, param3: UInt, param4: UInt): UInt = memScoped { RasSetAutodialAddressA(param0?.getPointer(this), param1, param2?.getPointer(this), param3, param4) }

fun RasSetAutodialAddressW(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?, param3: UInt, param4: UInt): UInt = proc(procs, 51, "RASAPI32.dll", "RasSetAutodialAddressW").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(param0), param1.toInt(), address(param2), param3.toInt(), param4.toInt()).toUInt()

fun RasSetAutodialAddressW(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?, param3: UInt, param4: UInt): UInt = memScoped { RasSetAutodialAddressW(param0?.getPointer(this), param1, param2?.getPointer(this), param3, param4) }

fun RasEnumAutodialAddressesA(lppRasAutodialAddresses: CPointer<*>?, lpdwcbRasAutodialAddresses: CPointer<*>?, lpdwcRasAutodialAddresses: CPointer<*>?): UInt = proc(procs, 52, "RASAPI32.dll", "RasEnumAutodialAddressesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lppRasAutodialAddresses), address(lpdwcbRasAutodialAddresses), address(lpdwcRasAutodialAddresses)).toUInt()

fun RasEnumAutodialAddressesA(lppRasAutodialAddresses: CValuesRef<*>?, lpdwcbRasAutodialAddresses: CValuesRef<*>?, lpdwcRasAutodialAddresses: CValuesRef<*>?): UInt = memScoped { RasEnumAutodialAddressesA(lppRasAutodialAddresses?.getPointer(this), lpdwcbRasAutodialAddresses?.getPointer(this), lpdwcRasAutodialAddresses?.getPointer(this)) }

fun RasEnumAutodialAddressesW(lppRasAutodialAddresses: CPointer<*>?, lpdwcbRasAutodialAddresses: CPointer<*>?, lpdwcRasAutodialAddresses: CPointer<*>?): UInt = proc(procs, 53, "RASAPI32.dll", "RasEnumAutodialAddressesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lppRasAutodialAddresses), address(lpdwcbRasAutodialAddresses), address(lpdwcRasAutodialAddresses)).toUInt()

fun RasEnumAutodialAddressesW(lppRasAutodialAddresses: CValuesRef<*>?, lpdwcbRasAutodialAddresses: CValuesRef<*>?, lpdwcRasAutodialAddresses: CValuesRef<*>?): UInt = memScoped { RasEnumAutodialAddressesW(lppRasAutodialAddresses?.getPointer(this), lpdwcbRasAutodialAddresses?.getPointer(this), lpdwcRasAutodialAddresses?.getPointer(this)) }

fun RasGetAutodialEnableA(param0: UInt, param1: CPointer<*>?): UInt = proc(procs, 54, "RASAPI32.dll", "RasGetAutodialEnableA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(param0.toInt(), address(param1)).toUInt()

fun RasGetAutodialEnableA(param0: UInt, param1: CValuesRef<*>?): UInt = memScoped { RasGetAutodialEnableA(param0, param1?.getPointer(this)) }

fun RasGetAutodialEnableW(param0: UInt, param1: CPointer<*>?): UInt = proc(procs, 55, "RASAPI32.dll", "RasGetAutodialEnableW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(param0.toInt(), address(param1)).toUInt()

fun RasGetAutodialEnableW(param0: UInt, param1: CValuesRef<*>?): UInt = memScoped { RasGetAutodialEnableW(param0, param1?.getPointer(this)) }

fun RasSetAutodialEnableA(param0: UInt, param1: Int): UInt = proc(procs, 56, "RASAPI32.dll", "RasSetAutodialEnableA").toCPointer<CFunction<(Int, Int) -> Int>>()!!(param0.toInt(), param1).toUInt()

fun RasSetAutodialEnableW(param0: UInt, param1: Int): UInt = proc(procs, 57, "RASAPI32.dll", "RasSetAutodialEnableW").toCPointer<CFunction<(Int, Int) -> Int>>()!!(param0.toInt(), param1).toUInt()

fun RasGetAutodialParamA(param0: UInt, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 58, "RASAPI32.dll", "RasGetAutodialParamA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(param0.toInt(), address(param1), address(param2)).toUInt()

fun RasGetAutodialParamA(param0: UInt, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasGetAutodialParamA(param0, param1?.getPointer(this), param2?.getPointer(this)) }

fun RasGetAutodialParamW(param0: UInt, param1: CPointer<*>?, param2: CPointer<*>?): UInt = proc(procs, 59, "RASAPI32.dll", "RasGetAutodialParamW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(param0.toInt(), address(param1), address(param2)).toUInt()

fun RasGetAutodialParamW(param0: UInt, param1: CValuesRef<*>?, param2: CValuesRef<*>?): UInt = memScoped { RasGetAutodialParamW(param0, param1?.getPointer(this), param2?.getPointer(this)) }

fun RasSetAutodialParamA(param0: UInt, param1: CPointer<*>?, param2: UInt): UInt = proc(procs, 60, "RASAPI32.dll", "RasSetAutodialParamA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(param0.toInt(), address(param1), param2.toInt()).toUInt()

fun RasSetAutodialParamA(param0: UInt, param1: CValuesRef<*>?, param2: UInt): UInt = memScoped { RasSetAutodialParamA(param0, param1?.getPointer(this), param2) }

fun RasSetAutodialParamW(param0: UInt, param1: CPointer<*>?, param2: UInt): UInt = proc(procs, 61, "RASAPI32.dll", "RasSetAutodialParamW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(param0.toInt(), address(param1), param2.toInt()).toUInt()

fun RasSetAutodialParamW(param0: UInt, param1: CValuesRef<*>?, param2: UInt): UInt = memScoped { RasSetAutodialParamW(param0, param1?.getPointer(this), param2) }

fun RasGetPCscf(lpszPCscf: CPointer<*>?): UInt = proc(procs, 62, "RASAPI32.dll", "RasGetPCscf").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszPCscf)).toUInt()

fun RasGetPCscf(lpszPCscf: CValuesRef<*>?): UInt = memScoped { RasGetPCscf(lpszPCscf?.getPointer(this)) }

fun RasInvokeEapUI(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?, param3: CPointer<*>?): UInt = proc(procs, 63, "RASAPI32.dll", "RasInvokeEapUI").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2), address(param3)).toUInt()

fun RasInvokeEapUI(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?, param3: CValuesRef<*>?): UInt = memScoped { RasInvokeEapUI(param0?.getPointer(this), param1, param2?.getPointer(this), param3?.getPointer(this)) }

fun RasGetLinkStatistics(hRasConn: CPointer<*>?, dwSubEntry: UInt, lpStatistics: CPointer<*>?): UInt = proc(procs, 64, "RASAPI32.dll", "RasGetLinkStatistics").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hRasConn), dwSubEntry.toInt(), address(lpStatistics)).toUInt()

fun RasGetLinkStatistics(hRasConn: CValuesRef<*>?, dwSubEntry: UInt, lpStatistics: CValuesRef<*>?): UInt = memScoped { RasGetLinkStatistics(hRasConn?.getPointer(this), dwSubEntry, lpStatistics?.getPointer(this)) }

fun RasGetConnectionStatistics(hRasConn: CPointer<*>?, lpStatistics: CPointer<*>?): UInt = proc(procs, 65, "RASAPI32.dll", "RasGetConnectionStatistics").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRasConn), address(lpStatistics)).toUInt()

fun RasGetConnectionStatistics(hRasConn: CValuesRef<*>?, lpStatistics: CValuesRef<*>?): UInt = memScoped { RasGetConnectionStatistics(hRasConn?.getPointer(this), lpStatistics?.getPointer(this)) }

fun RasClearLinkStatistics(hRasConn: CPointer<*>?, dwSubEntry: UInt): UInt = proc(procs, 66, "RASAPI32.dll", "RasClearLinkStatistics").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hRasConn), dwSubEntry.toInt()).toUInt()

fun RasClearLinkStatistics(hRasConn: CValuesRef<*>?, dwSubEntry: UInt): UInt = memScoped { RasClearLinkStatistics(hRasConn?.getPointer(this), dwSubEntry) }

fun RasClearConnectionStatistics(hRasConn: CPointer<*>?): UInt = proc(procs, 67, "RASAPI32.dll", "RasClearConnectionStatistics").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRasConn)).toUInt()

fun RasClearConnectionStatistics(hRasConn: CValuesRef<*>?): UInt = memScoped { RasClearConnectionStatistics(hRasConn?.getPointer(this)) }

fun RasGetEapUserDataA(hToken: CPointer<*>?, pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbEapData: CPointer<*>?, pdwSizeofEapData: CPointer<*>?): UInt = proc(procs, 68, "RASAPI32.dll", "RasGetEapUserDataA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hToken), address(pszPhonebook), address(pszEntry), address(pbEapData), address(pdwSizeofEapData)).toUInt()

fun RasGetEapUserDataA(hToken: CValuesRef<*>?, pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbEapData: CValuesRef<*>?, pdwSizeofEapData: CValuesRef<*>?): UInt = memScoped { RasGetEapUserDataA(hToken?.getPointer(this), pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbEapData?.getPointer(this), pdwSizeofEapData?.getPointer(this)) }

fun RasGetEapUserDataW(hToken: CPointer<*>?, pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbEapData: CPointer<*>?, pdwSizeofEapData: CPointer<*>?): UInt = proc(procs, 69, "RASAPI32.dll", "RasGetEapUserDataW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hToken), address(pszPhonebook), address(pszEntry), address(pbEapData), address(pdwSizeofEapData)).toUInt()

fun RasGetEapUserDataW(hToken: CValuesRef<*>?, pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbEapData: CValuesRef<*>?, pdwSizeofEapData: CValuesRef<*>?): UInt = memScoped { RasGetEapUserDataW(hToken?.getPointer(this), pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbEapData?.getPointer(this), pdwSizeofEapData?.getPointer(this)) }

fun RasSetEapUserDataA(hToken: CPointer<*>?, pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbEapData: CPointer<*>?, dwSizeofEapData: UInt): UInt = proc(procs, 70, "RASAPI32.dll", "RasSetEapUserDataA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hToken), address(pszPhonebook), address(pszEntry), address(pbEapData), dwSizeofEapData.toInt()).toUInt()

fun RasSetEapUserDataA(hToken: CValuesRef<*>?, pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbEapData: CValuesRef<*>?, dwSizeofEapData: UInt): UInt = memScoped { RasSetEapUserDataA(hToken?.getPointer(this), pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbEapData?.getPointer(this), dwSizeofEapData) }

fun RasSetEapUserDataW(hToken: CPointer<*>?, pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbEapData: CPointer<*>?, dwSizeofEapData: UInt): UInt = proc(procs, 71, "RASAPI32.dll", "RasSetEapUserDataW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hToken), address(pszPhonebook), address(pszEntry), address(pbEapData), dwSizeofEapData.toInt()).toUInt()

fun RasSetEapUserDataW(hToken: CValuesRef<*>?, pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbEapData: CValuesRef<*>?, dwSizeofEapData: UInt): UInt = memScoped { RasSetEapUserDataW(hToken?.getPointer(this), pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbEapData?.getPointer(this), dwSizeofEapData) }

fun RasGetCustomAuthDataA(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbCustomAuthData: CPointer<*>?, pdwSizeofCustomAuthData: CPointer<*>?): UInt = proc(procs, 72, "RASAPI32.dll", "RasGetCustomAuthDataA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszPhonebook), address(pszEntry), address(pbCustomAuthData), address(pdwSizeofCustomAuthData)).toUInt()

fun RasGetCustomAuthDataA(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbCustomAuthData: CValuesRef<*>?, pdwSizeofCustomAuthData: CValuesRef<*>?): UInt = memScoped { RasGetCustomAuthDataA(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbCustomAuthData?.getPointer(this), pdwSizeofCustomAuthData?.getPointer(this)) }

fun RasGetCustomAuthDataW(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbCustomAuthData: CPointer<*>?, pdwSizeofCustomAuthData: CPointer<*>?): UInt = proc(procs, 73, "RASAPI32.dll", "RasGetCustomAuthDataW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszPhonebook), address(pszEntry), address(pbCustomAuthData), address(pdwSizeofCustomAuthData)).toUInt()

fun RasGetCustomAuthDataW(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbCustomAuthData: CValuesRef<*>?, pdwSizeofCustomAuthData: CValuesRef<*>?): UInt = memScoped { RasGetCustomAuthDataW(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbCustomAuthData?.getPointer(this), pdwSizeofCustomAuthData?.getPointer(this)) }

fun RasSetCustomAuthDataA(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbCustomAuthData: CPointer<*>?, dwSizeofCustomAuthData: UInt): UInt = proc(procs, 74, "RASAPI32.dll", "RasSetCustomAuthDataA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszPhonebook), address(pszEntry), address(pbCustomAuthData), dwSizeofCustomAuthData.toInt()).toUInt()

fun RasSetCustomAuthDataA(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbCustomAuthData: CValuesRef<*>?, dwSizeofCustomAuthData: UInt): UInt = memScoped { RasSetCustomAuthDataA(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbCustomAuthData?.getPointer(this), dwSizeofCustomAuthData) }

fun RasSetCustomAuthDataW(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, pbCustomAuthData: CPointer<*>?, dwSizeofCustomAuthData: UInt): UInt = proc(procs, 75, "RASAPI32.dll", "RasSetCustomAuthDataW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszPhonebook), address(pszEntry), address(pbCustomAuthData), dwSizeofCustomAuthData.toInt()).toUInt()

fun RasSetCustomAuthDataW(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, pbCustomAuthData: CValuesRef<*>?, dwSizeofCustomAuthData: UInt): UInt = memScoped { RasSetCustomAuthDataW(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), pbCustomAuthData?.getPointer(this), dwSizeofCustomAuthData) }

fun RasGetEapUserIdentityW(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, dwFlags: UInt, hwnd: CPointer<*>?, ppRasEapUserIdentity: CPointer<*>?): UInt = proc(procs, 76, "RASAPI32.dll", "RasGetEapUserIdentityW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pszPhonebook), address(pszEntry), dwFlags.toInt(), address(hwnd), address(ppRasEapUserIdentity)).toUInt()

fun RasGetEapUserIdentityW(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, dwFlags: UInt, hwnd: CValuesRef<*>?, ppRasEapUserIdentity: CValuesRef<*>?): UInt = memScoped { RasGetEapUserIdentityW(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), dwFlags, hwnd?.getPointer(this), ppRasEapUserIdentity?.getPointer(this)) }

fun RasGetEapUserIdentityA(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, dwFlags: UInt, hwnd: CPointer<*>?, ppRasEapUserIdentity: CPointer<*>?): UInt = proc(procs, 77, "RASAPI32.dll", "RasGetEapUserIdentityA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pszPhonebook), address(pszEntry), dwFlags.toInt(), address(hwnd), address(ppRasEapUserIdentity)).toUInt()

fun RasGetEapUserIdentityA(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, dwFlags: UInt, hwnd: CValuesRef<*>?, ppRasEapUserIdentity: CValuesRef<*>?): UInt = memScoped { RasGetEapUserIdentityA(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), dwFlags, hwnd?.getPointer(this), ppRasEapUserIdentity?.getPointer(this)) }

fun RasFreeEapUserIdentityW(pRasEapUserIdentity: CPointer<*>?): Unit = proc(procs, 78, "RASAPI32.dll", "RasFreeEapUserIdentityW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRasEapUserIdentity))

fun RasFreeEapUserIdentityW(pRasEapUserIdentity: CValuesRef<*>?): Unit = memScoped { RasFreeEapUserIdentityW(pRasEapUserIdentity?.getPointer(this)) }

fun RasFreeEapUserIdentityA(pRasEapUserIdentity: CPointer<*>?): Unit = proc(procs, 79, "RASAPI32.dll", "RasFreeEapUserIdentityA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pRasEapUserIdentity))

fun RasFreeEapUserIdentityA(pRasEapUserIdentity: CValuesRef<*>?): Unit = memScoped { RasFreeEapUserIdentityA(pRasEapUserIdentity?.getPointer(this)) }

fun RasDeleteSubEntryA(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, dwSubentryId: UInt): UInt = proc(procs, 80, "RASAPI32.dll", "RasDeleteSubEntryA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszPhonebook), address(pszEntry), dwSubentryId.toInt()).toUInt()

fun RasDeleteSubEntryA(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, dwSubentryId: UInt): UInt = memScoped { RasDeleteSubEntryA(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), dwSubentryId) }

fun RasDeleteSubEntryW(pszPhonebook: CPointer<*>?, pszEntry: CPointer<*>?, dwSubEntryId: UInt): UInt = proc(procs, 81, "RASAPI32.dll", "RasDeleteSubEntryW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszPhonebook), address(pszEntry), dwSubEntryId.toInt()).toUInt()

fun RasDeleteSubEntryW(pszPhonebook: CValuesRef<*>?, pszEntry: CValuesRef<*>?, dwSubEntryId: UInt): UInt = memScoped { RasDeleteSubEntryW(pszPhonebook?.getPointer(this), pszEntry?.getPointer(this), dwSubEntryId) }

fun RasUpdateConnection(hrasconn: CPointer<*>?, lprasupdateconn: CPointer<*>?): UInt = proc(procs, 82, "RASAPI32.dll", "RasUpdateConnection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrasconn), address(lprasupdateconn)).toUInt()

fun RasUpdateConnection(hrasconn: CValuesRef<*>?, lprasupdateconn: CValuesRef<*>?): UInt = memScoped { RasUpdateConnection(hrasconn?.getPointer(this), lprasupdateconn?.getPointer(this)) }

fun RasGetProjectionInfoEx(hrasconn: CPointer<*>?, pRasProjection: CPointer<*>?, lpdwSize: CPointer<*>?): UInt = proc(procs, 83, "RASAPI32.dll", "RasGetProjectionInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hrasconn), address(pRasProjection), address(lpdwSize)).toUInt()

fun RasGetProjectionInfoEx(hrasconn: CValuesRef<*>?, pRasProjection: CValuesRef<*>?, lpdwSize: CValuesRef<*>?): UInt = memScoped { RasGetProjectionInfoEx(hrasconn?.getPointer(this), pRasProjection?.getPointer(this), lpdwSize?.getPointer(this)) }

fun RasPhonebookDlgA(lpszPhonebook: CPointer<*>?, lpszEntry: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 84, "RASDLG.dll", "RasPhonebookDlgA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszPhonebook), address(lpszEntry), address(lpInfo))

fun RasPhonebookDlgA(lpszPhonebook: CValuesRef<*>?, lpszEntry: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { RasPhonebookDlgA(lpszPhonebook?.getPointer(this), lpszEntry?.getPointer(this), lpInfo?.getPointer(this)) }

fun RasPhonebookDlgW(lpszPhonebook: CPointer<*>?, lpszEntry: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 85, "RASDLG.dll", "RasPhonebookDlgW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszPhonebook), address(lpszEntry), address(lpInfo))

fun RasPhonebookDlgW(lpszPhonebook: CValuesRef<*>?, lpszEntry: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { RasPhonebookDlgW(lpszPhonebook?.getPointer(this), lpszEntry?.getPointer(this), lpInfo?.getPointer(this)) }

fun RasEntryDlgA(lpszPhonebook: CPointer<*>?, lpszEntry: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 86, "RASDLG.dll", "RasEntryDlgA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszPhonebook), address(lpszEntry), address(lpInfo))

fun RasEntryDlgA(lpszPhonebook: CValuesRef<*>?, lpszEntry: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { RasEntryDlgA(lpszPhonebook?.getPointer(this), lpszEntry?.getPointer(this), lpInfo?.getPointer(this)) }

fun RasEntryDlgW(lpszPhonebook: CPointer<*>?, lpszEntry: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 87, "RASDLG.dll", "RasEntryDlgW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszPhonebook), address(lpszEntry), address(lpInfo))

fun RasEntryDlgW(lpszPhonebook: CValuesRef<*>?, lpszEntry: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { RasEntryDlgW(lpszPhonebook?.getPointer(this), lpszEntry?.getPointer(this), lpInfo?.getPointer(this)) }

fun RasDialDlgA(lpszPhonebook: CPointer<*>?, lpszEntry: CPointer<*>?, lpszPhoneNumber: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 88, "RASDLG.dll", "RasDialDlgA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpszPhonebook), address(lpszEntry), address(lpszPhoneNumber), address(lpInfo))

fun RasDialDlgA(lpszPhonebook: CValuesRef<*>?, lpszEntry: CValuesRef<*>?, lpszPhoneNumber: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { RasDialDlgA(lpszPhonebook?.getPointer(this), lpszEntry?.getPointer(this), lpszPhoneNumber?.getPointer(this), lpInfo?.getPointer(this)) }

fun RasDialDlgW(lpszPhonebook: CPointer<*>?, lpszEntry: CPointer<*>?, lpszPhoneNumber: CPointer<*>?, lpInfo: CPointer<*>?): Int = proc(procs, 89, "RASDLG.dll", "RasDialDlgW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpszPhonebook), address(lpszEntry), address(lpszPhoneNumber), address(lpInfo))

fun RasDialDlgW(lpszPhonebook: CValuesRef<*>?, lpszEntry: CValuesRef<*>?, lpszPhoneNumber: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Int = memScoped { RasDialDlgW(lpszPhonebook?.getPointer(this), lpszEntry?.getPointer(this), lpszPhoneNumber?.getPointer(this), lpInfo?.getPointer(this)) }

fun MprAdminConnectionEnumEx(hRasServer: Long, pObjectHeader: CPointer<*>?, dwPreferedMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, ppRasConn: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 90, "MPRAPI.dll", "MprAdminConnectionEnumEx").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(hRasServer, address(pObjectHeader), dwPreferedMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(ppRasConn), address(lpdwResumeHandle)).toUInt()

fun MprAdminConnectionEnumEx(hRasServer: Long, pObjectHeader: CValuesRef<*>?, dwPreferedMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, ppRasConn: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprAdminConnectionEnumEx(hRasServer, pObjectHeader?.getPointer(this), dwPreferedMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), ppRasConn?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprAdminConnectionGetInfoEx(hRasServer: Long, hRasConnection: CPointer<*>?, pRasConnection: CPointer<*>?): UInt = proc(procs, 91, "MPRAPI.dll", "MprAdminConnectionGetInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hRasServer, address(hRasConnection), address(pRasConnection)).toUInt()

fun MprAdminConnectionGetInfoEx(hRasServer: Long, hRasConnection: CValuesRef<*>?, pRasConnection: CValuesRef<*>?): UInt = memScoped { MprAdminConnectionGetInfoEx(hRasServer, hRasConnection?.getPointer(this), pRasConnection?.getPointer(this)) }

fun MprAdminServerGetInfoEx(hMprServer: Long, pServerInfo: CPointer<*>?): UInt = proc(procs, 92, "MPRAPI.dll", "MprAdminServerGetInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(pServerInfo)).toUInt()

fun MprAdminServerGetInfoEx(hMprServer: Long, pServerInfo: CValuesRef<*>?): UInt = memScoped { MprAdminServerGetInfoEx(hMprServer, pServerInfo?.getPointer(this)) }

fun MprAdminServerSetInfoEx(hMprServer: Long, pServerInfo: CPointer<*>?): UInt = proc(procs, 93, "MPRAPI.dll", "MprAdminServerSetInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(pServerInfo)).toUInt()

fun MprAdminServerSetInfoEx(hMprServer: Long, pServerInfo: CValuesRef<*>?): UInt = memScoped { MprAdminServerSetInfoEx(hMprServer, pServerInfo?.getPointer(this)) }

fun MprConfigServerGetInfoEx(hMprConfig: CPointer<*>?, pServerInfo: CPointer<*>?): UInt = proc(procs, 94, "MPRAPI.dll", "MprConfigServerGetInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMprConfig), address(pServerInfo)).toUInt()

fun MprConfigServerGetInfoEx(hMprConfig: CValuesRef<*>?, pServerInfo: CValuesRef<*>?): UInt = memScoped { MprConfigServerGetInfoEx(hMprConfig?.getPointer(this), pServerInfo?.getPointer(this)) }

fun MprConfigServerSetInfoEx(hMprConfig: CPointer<*>?, pSetServerConfig: CPointer<*>?): UInt = proc(procs, 95, "MPRAPI.dll", "MprConfigServerSetInfoEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMprConfig), address(pSetServerConfig)).toUInt()

fun MprConfigServerSetInfoEx(hMprConfig: CValuesRef<*>?, pSetServerConfig: CValuesRef<*>?): UInt = memScoped { MprConfigServerSetInfoEx(hMprConfig?.getPointer(this), pSetServerConfig?.getPointer(this)) }

fun MprAdminUpdateConnection(hRasServer: Long, hRasConnection: CPointer<*>?, pRasUpdateConnection: CPointer<*>?): UInt = proc(procs, 96, "MPRAPI.dll", "MprAdminUpdateConnection").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hRasServer, address(hRasConnection), address(pRasUpdateConnection)).toUInt()

fun MprAdminUpdateConnection(hRasServer: Long, hRasConnection: CValuesRef<*>?, pRasUpdateConnection: CValuesRef<*>?): UInt = memScoped { MprAdminUpdateConnection(hRasServer, hRasConnection?.getPointer(this), pRasUpdateConnection?.getPointer(this)) }

fun MprAdminIsServiceInitialized(lpwsServerName: CPointer<*>?, fIsServiceInitialized: CPointer<*>?): UInt = proc(procs, 97, "MPRAPI.dll", "MprAdminIsServiceInitialized").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwsServerName), address(fIsServiceInitialized)).toUInt()

fun MprAdminIsServiceInitialized(lpwsServerName: CValuesRef<*>?, fIsServiceInitialized: CValuesRef<*>?): UInt = memScoped { MprAdminIsServiceInitialized(lpwsServerName?.getPointer(this), fIsServiceInitialized?.getPointer(this)) }

fun MprAdminInterfaceSetCustomInfoEx(hMprServer: Long, hInterface: CPointer<*>?, pCustomInfo: CPointer<*>?): UInt = proc(procs, 98, "MPRAPI.dll", "MprAdminInterfaceSetCustomInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hMprServer, address(hInterface), address(pCustomInfo)).toUInt()

fun MprAdminInterfaceSetCustomInfoEx(hMprServer: Long, hInterface: CValuesRef<*>?, pCustomInfo: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceSetCustomInfoEx(hMprServer, hInterface?.getPointer(this), pCustomInfo?.getPointer(this)) }

fun MprAdminInterfaceGetCustomInfoEx(hMprServer: Long, hInterface: CPointer<*>?, pCustomInfo: CPointer<*>?): UInt = proc(procs, 99, "MPRAPI.dll", "MprAdminInterfaceGetCustomInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hMprServer, address(hInterface), address(pCustomInfo)).toUInt()

fun MprAdminInterfaceGetCustomInfoEx(hMprServer: Long, hInterface: CValuesRef<*>?, pCustomInfo: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceGetCustomInfoEx(hMprServer, hInterface?.getPointer(this), pCustomInfo?.getPointer(this)) }

fun MprConfigInterfaceGetCustomInfoEx(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, pCustomInfo: CPointer<*>?): UInt = proc(procs, 100, "MPRAPI.dll", "MprConfigInterfaceGetCustomInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), address(pCustomInfo)).toUInt()

fun MprConfigInterfaceGetCustomInfoEx(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, pCustomInfo: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceGetCustomInfoEx(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), pCustomInfo?.getPointer(this)) }

fun MprConfigInterfaceSetCustomInfoEx(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, pCustomInfo: CPointer<*>?): UInt = proc(procs, 101, "MPRAPI.dll", "MprConfigInterfaceSetCustomInfoEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), address(pCustomInfo)).toUInt()

fun MprConfigInterfaceSetCustomInfoEx(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, pCustomInfo: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceSetCustomInfoEx(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), pCustomInfo?.getPointer(this)) }

fun MprAdminConnectionEnum(hRasServer: Long, dwLevel: UInt, lplpbBuffer: CPointer<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 102, "MPRAPI.dll", "MprAdminConnectionEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(hRasServer, dwLevel.toInt(), address(lplpbBuffer), dwPrefMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(lpdwResumeHandle)).toUInt()

fun MprAdminConnectionEnum(hRasServer: Long, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprAdminConnectionEnum(hRasServer, dwLevel, lplpbBuffer?.getPointer(this), dwPrefMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprAdminPortEnum(hRasServer: Long, dwLevel: UInt, hRasConnection: CPointer<*>?, lplpbBuffer: CPointer<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 103, "MPRAPI.dll", "MprAdminPortEnum").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(hRasServer, dwLevel.toInt(), address(hRasConnection), address(lplpbBuffer), dwPrefMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(lpdwResumeHandle)).toUInt()

fun MprAdminPortEnum(hRasServer: Long, dwLevel: UInt, hRasConnection: CValuesRef<*>?, lplpbBuffer: CValuesRef<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprAdminPortEnum(hRasServer, dwLevel, hRasConnection?.getPointer(this), lplpbBuffer?.getPointer(this), dwPrefMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprAdminConnectionGetInfo(hRasServer: Long, dwLevel: UInt, hRasConnection: CPointer<*>?, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 104, "MPRAPI.dll", "MprAdminConnectionGetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hRasServer, dwLevel.toInt(), address(hRasConnection), address(lplpbBuffer)).toUInt()

fun MprAdminConnectionGetInfo(hRasServer: Long, dwLevel: UInt, hRasConnection: CValuesRef<*>?, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminConnectionGetInfo(hRasServer, dwLevel, hRasConnection?.getPointer(this), lplpbBuffer?.getPointer(this)) }

fun MprAdminPortGetInfo(hRasServer: Long, dwLevel: UInt, hPort: CPointer<*>?, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 105, "MPRAPI.dll", "MprAdminPortGetInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hRasServer, dwLevel.toInt(), address(hPort), address(lplpbBuffer)).toUInt()

fun MprAdminPortGetInfo(hRasServer: Long, dwLevel: UInt, hPort: CValuesRef<*>?, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminPortGetInfo(hRasServer, dwLevel, hPort?.getPointer(this), lplpbBuffer?.getPointer(this)) }

fun MprAdminConnectionClearStats(hRasServer: Long, hRasConnection: CPointer<*>?): UInt = proc(procs, 106, "MPRAPI.dll", "MprAdminConnectionClearStats").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hRasServer, address(hRasConnection)).toUInt()

fun MprAdminConnectionClearStats(hRasServer: Long, hRasConnection: CValuesRef<*>?): UInt = memScoped { MprAdminConnectionClearStats(hRasServer, hRasConnection?.getPointer(this)) }

fun MprAdminPortClearStats(hRasServer: Long, hPort: CPointer<*>?): UInt = proc(procs, 107, "MPRAPI.dll", "MprAdminPortClearStats").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hRasServer, address(hPort)).toUInt()

fun MprAdminPortClearStats(hRasServer: Long, hPort: CValuesRef<*>?): UInt = memScoped { MprAdminPortClearStats(hRasServer, hPort?.getPointer(this)) }

fun MprAdminPortReset(hRasServer: Long, hPort: CPointer<*>?): UInt = proc(procs, 108, "MPRAPI.dll", "MprAdminPortReset").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hRasServer, address(hPort)).toUInt()

fun MprAdminPortReset(hRasServer: Long, hPort: CValuesRef<*>?): UInt = memScoped { MprAdminPortReset(hRasServer, hPort?.getPointer(this)) }

fun MprAdminPortDisconnect(hRasServer: Long, hPort: CPointer<*>?): UInt = proc(procs, 109, "MPRAPI.dll", "MprAdminPortDisconnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hRasServer, address(hPort)).toUInt()

fun MprAdminPortDisconnect(hRasServer: Long, hPort: CValuesRef<*>?): UInt = memScoped { MprAdminPortDisconnect(hRasServer, hPort?.getPointer(this)) }

fun MprAdminConnectionRemoveQuarantine(hRasServer: CPointer<*>?, hRasConnection: CPointer<*>?, fIsIpAddress: Int): UInt = proc(procs, 110, "MPRAPI.dll", "MprAdminConnectionRemoveQuarantine").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hRasServer), address(hRasConnection), fIsIpAddress).toUInt()

fun MprAdminConnectionRemoveQuarantine(hRasServer: CValuesRef<*>?, hRasConnection: CValuesRef<*>?, fIsIpAddress: Int): UInt = memScoped { MprAdminConnectionRemoveQuarantine(hRasServer?.getPointer(this), hRasConnection?.getPointer(this), fIsIpAddress) }

fun MprAdminUserGetInfo(lpszServer: CPointer<*>?, lpszUser: CPointer<*>?, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 111, "MPRAPI.dll", "MprAdminUserGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpszServer), address(lpszUser), dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminUserGetInfo(lpszServer: CValuesRef<*>?, lpszUser: CValuesRef<*>?, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminUserGetInfo(lpszServer?.getPointer(this), lpszUser?.getPointer(this), dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminUserSetInfo(lpszServer: CPointer<*>?, lpszUser: CPointer<*>?, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 112, "MPRAPI.dll", "MprAdminUserSetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpszServer), address(lpszUser), dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminUserSetInfo(lpszServer: CValuesRef<*>?, lpszUser: CValuesRef<*>?, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminUserSetInfo(lpszServer?.getPointer(this), lpszUser?.getPointer(this), dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminSendUserMessage(hMprServer: Long, hConnection: CPointer<*>?, lpwszMessage: CPointer<*>?): UInt = proc(procs, 113, "MPRAPI.dll", "MprAdminSendUserMessage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hMprServer, address(hConnection), address(lpwszMessage)).toUInt()

fun MprAdminSendUserMessage(hMprServer: Long, hConnection: CValuesRef<*>?, lpwszMessage: CValuesRef<*>?): UInt = memScoped { MprAdminSendUserMessage(hMprServer, hConnection?.getPointer(this), lpwszMessage?.getPointer(this)) }

fun MprAdminGetPDCServer(lpszDomain: CPointer<*>?, lpszServer: CPointer<*>?, lpszPDCServer: CPointer<*>?): UInt = proc(procs, 114, "MPRAPI.dll", "MprAdminGetPDCServer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszDomain), address(lpszServer), address(lpszPDCServer)).toUInt()

fun MprAdminGetPDCServer(lpszDomain: CValuesRef<*>?, lpszServer: CValuesRef<*>?, lpszPDCServer: CValuesRef<*>?): UInt = memScoped { MprAdminGetPDCServer(lpszDomain?.getPointer(this), lpszServer?.getPointer(this), lpszPDCServer?.getPointer(this)) }

fun MprAdminIsServiceRunning(lpwsServerName: CPointer<*>?): Int = proc(procs, 115, "MPRAPI.dll", "MprAdminIsServiceRunning").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpwsServerName))

fun MprAdminIsServiceRunning(lpwsServerName: CValuesRef<*>?): Int = memScoped { MprAdminIsServiceRunning(lpwsServerName?.getPointer(this)) }

fun MprAdminServerConnect(lpwsServerName: CPointer<*>?, phMprServer: CPointer<*>?): UInt = proc(procs, 116, "MPRAPI.dll", "MprAdminServerConnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwsServerName), address(phMprServer)).toUInt()

fun MprAdminServerConnect(lpwsServerName: CValuesRef<*>?, phMprServer: CValuesRef<*>?): UInt = memScoped { MprAdminServerConnect(lpwsServerName?.getPointer(this), phMprServer?.getPointer(this)) }

fun MprAdminServerDisconnect(hMprServer: Long): Unit = proc(procs, 117, "MPRAPI.dll", "MprAdminServerDisconnect").toCPointer<CFunction<(Long) -> Unit>>()!!(hMprServer)

fun MprAdminServerGetCredentials(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 118, "MPRAPI.dll", "MprAdminServerGetCredentials").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lplpbBuffer)).toUInt()

fun MprAdminServerGetCredentials(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminServerGetCredentials(hMprServer, dwLevel, lplpbBuffer?.getPointer(this)) }

fun MprAdminServerSetCredentials(hMprServer: Long, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 119, "MPRAPI.dll", "MprAdminServerSetCredentials").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminServerSetCredentials(hMprServer: Long, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminServerSetCredentials(hMprServer, dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminBufferFree(pBuffer: CPointer<*>?): UInt = proc(procs, 120, "MPRAPI.dll", "MprAdminBufferFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBuffer)).toUInt()

fun MprAdminBufferFree(pBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminBufferFree(pBuffer?.getPointer(this)) }

fun MprAdminGetErrorString(dwError: UInt, lplpwsErrorString: CPointer<*>?): UInt = proc(procs, 121, "MPRAPI.dll", "MprAdminGetErrorString").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwError.toInt(), address(lplpwsErrorString)).toUInt()

fun MprAdminGetErrorString(dwError: UInt, lplpwsErrorString: CValuesRef<*>?): UInt = memScoped { MprAdminGetErrorString(dwError, lplpwsErrorString?.getPointer(this)) }

fun MprAdminServerGetInfo(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 122, "MPRAPI.dll", "MprAdminServerGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lplpbBuffer)).toUInt()

fun MprAdminServerGetInfo(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminServerGetInfo(hMprServer, dwLevel, lplpbBuffer?.getPointer(this)) }

fun MprAdminServerSetInfo(hMprServer: Long, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 123, "MPRAPI.dll", "MprAdminServerSetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminServerSetInfo(hMprServer: Long, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminServerSetInfo(hMprServer, dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminEstablishDomainRasServer(pszDomain: CPointer<*>?, pszMachine: CPointer<*>?, bEnable: Int): UInt = proc(procs, 124, "MPRAPI.dll", "MprAdminEstablishDomainRasServer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszDomain), address(pszMachine), bEnable).toUInt()

fun MprAdminEstablishDomainRasServer(pszDomain: CValuesRef<*>?, pszMachine: CValuesRef<*>?, bEnable: Int): UInt = memScoped { MprAdminEstablishDomainRasServer(pszDomain?.getPointer(this), pszMachine?.getPointer(this), bEnable) }

fun MprAdminIsDomainRasServer(pszDomain: CPointer<*>?, pszMachine: CPointer<*>?, pbIsRasServer: CPointer<*>?): UInt = proc(procs, 125, "MPRAPI.dll", "MprAdminIsDomainRasServer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszDomain), address(pszMachine), address(pbIsRasServer)).toUInt()

fun MprAdminIsDomainRasServer(pszDomain: CValuesRef<*>?, pszMachine: CValuesRef<*>?, pbIsRasServer: CValuesRef<*>?): UInt = memScoped { MprAdminIsDomainRasServer(pszDomain?.getPointer(this), pszMachine?.getPointer(this), pbIsRasServer?.getPointer(this)) }

fun MprAdminTransportCreate(hMprServer: Long, dwTransportId: UInt, lpwsTransportName: CPointer<*>?, pGlobalInfo: CPointer<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CPointer<*>?, dwClientInterfaceInfoSize: UInt, lpwsDLLPath: CPointer<*>?): UInt = proc(procs, 126, "MPRAPI.dll", "MprAdminTransportCreate").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Int, Long) -> Int>>()!!(hMprServer, dwTransportId.toInt(), address(lpwsTransportName), address(pGlobalInfo), dwGlobalInfoSize.toInt(), address(pClientInterfaceInfo), dwClientInterfaceInfoSize.toInt(), address(lpwsDLLPath)).toUInt()

fun MprAdminTransportCreate(hMprServer: Long, dwTransportId: UInt, lpwsTransportName: CValuesRef<*>?, pGlobalInfo: CValuesRef<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CValuesRef<*>?, dwClientInterfaceInfoSize: UInt, lpwsDLLPath: CValuesRef<*>?): UInt = memScoped { MprAdminTransportCreate(hMprServer, dwTransportId, lpwsTransportName?.getPointer(this), pGlobalInfo?.getPointer(this), dwGlobalInfoSize, pClientInterfaceInfo?.getPointer(this), dwClientInterfaceInfoSize, lpwsDLLPath?.getPointer(this)) }

fun MprAdminTransportSetInfo(hMprServer: Long, dwTransportId: UInt, pGlobalInfo: CPointer<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CPointer<*>?, dwClientInterfaceInfoSize: UInt): UInt = proc(procs, 127, "MPRAPI.dll", "MprAdminTransportSetInfo").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(hMprServer, dwTransportId.toInt(), address(pGlobalInfo), dwGlobalInfoSize.toInt(), address(pClientInterfaceInfo), dwClientInterfaceInfoSize.toInt()).toUInt()

fun MprAdminTransportSetInfo(hMprServer: Long, dwTransportId: UInt, pGlobalInfo: CValuesRef<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CValuesRef<*>?, dwClientInterfaceInfoSize: UInt): UInt = memScoped { MprAdminTransportSetInfo(hMprServer, dwTransportId, pGlobalInfo?.getPointer(this), dwGlobalInfoSize, pClientInterfaceInfo?.getPointer(this), dwClientInterfaceInfoSize) }

fun MprAdminTransportGetInfo(hMprServer: Long, dwTransportId: UInt, ppGlobalInfo: CPointer<*>?, lpdwGlobalInfoSize: CPointer<*>?, ppClientInterfaceInfo: CPointer<*>?, lpdwClientInterfaceInfoSize: CPointer<*>?): UInt = proc(procs, 128, "MPRAPI.dll", "MprAdminTransportGetInfo").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(hMprServer, dwTransportId.toInt(), address(ppGlobalInfo), address(lpdwGlobalInfoSize), address(ppClientInterfaceInfo), address(lpdwClientInterfaceInfoSize)).toUInt()

fun MprAdminTransportGetInfo(hMprServer: Long, dwTransportId: UInt, ppGlobalInfo: CValuesRef<*>?, lpdwGlobalInfoSize: CValuesRef<*>?, ppClientInterfaceInfo: CValuesRef<*>?, lpdwClientInterfaceInfoSize: CValuesRef<*>?): UInt = memScoped { MprAdminTransportGetInfo(hMprServer, dwTransportId, ppGlobalInfo?.getPointer(this), lpdwGlobalInfoSize?.getPointer(this), ppClientInterfaceInfo?.getPointer(this), lpdwClientInterfaceInfoSize?.getPointer(this)) }

fun MprAdminDeviceEnum(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CPointer<*>?, lpdwTotalEntries: CPointer<*>?): UInt = proc(procs, 129, "MPRAPI.dll", "MprAdminDeviceEnum").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lplpbBuffer), address(lpdwTotalEntries)).toUInt()

fun MprAdminDeviceEnum(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?): UInt = memScoped { MprAdminDeviceEnum(hMprServer, dwLevel, lplpbBuffer?.getPointer(this), lpdwTotalEntries?.getPointer(this)) }

fun MprAdminInterfaceGetHandle(hMprServer: Long, lpwsInterfaceName: CPointer<*>?, phInterface: CPointer<*>?, fIncludeClientInterfaces: Int): UInt = proc(procs, 130, "MPRAPI.dll", "MprAdminInterfaceGetHandle").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hMprServer, address(lpwsInterfaceName), address(phInterface), fIncludeClientInterfaces).toUInt()

fun MprAdminInterfaceGetHandle(hMprServer: Long, lpwsInterfaceName: CValuesRef<*>?, phInterface: CValuesRef<*>?, fIncludeClientInterfaces: Int): UInt = memScoped { MprAdminInterfaceGetHandle(hMprServer, lpwsInterfaceName?.getPointer(this), phInterface?.getPointer(this), fIncludeClientInterfaces) }

fun MprAdminInterfaceCreate(hMprServer: Long, dwLevel: UInt, lpbBuffer: CPointer<*>?, phInterface: CPointer<*>?): UInt = proc(procs, 131, "MPRAPI.dll", "MprAdminInterfaceCreate").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lpbBuffer), address(phInterface)).toUInt()

fun MprAdminInterfaceCreate(hMprServer: Long, dwLevel: UInt, lpbBuffer: CValuesRef<*>?, phInterface: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceCreate(hMprServer, dwLevel, lpbBuffer?.getPointer(this), phInterface?.getPointer(this)) }

fun MprAdminInterfaceGetInfo(hMprServer: Long, hInterface: CPointer<*>?, dwLevel: UInt, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 132, "MPRAPI.dll", "MprAdminInterfaceGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwLevel.toInt(), address(lplpbBuffer)).toUInt()

fun MprAdminInterfaceGetInfo(hMprServer: Long, hInterface: CValuesRef<*>?, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceGetInfo(hMprServer, hInterface?.getPointer(this), dwLevel, lplpbBuffer?.getPointer(this)) }

fun MprAdminInterfaceSetInfo(hMprServer: Long, hInterface: CPointer<*>?, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 133, "MPRAPI.dll", "MprAdminInterfaceSetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminInterfaceSetInfo(hMprServer: Long, hInterface: CValuesRef<*>?, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceSetInfo(hMprServer, hInterface?.getPointer(this), dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminInterfaceDelete(hMprServer: Long, hInterface: CPointer<*>?): UInt = proc(procs, 134, "MPRAPI.dll", "MprAdminInterfaceDelete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(hInterface)).toUInt()

fun MprAdminInterfaceDelete(hMprServer: Long, hInterface: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceDelete(hMprServer, hInterface?.getPointer(this)) }

fun MprAdminInterfaceDeviceGetInfo(hMprServer: Long, hInterface: CPointer<*>?, dwIndex: UInt, dwLevel: UInt, lplpBuffer: CPointer<*>?): UInt = proc(procs, 135, "MPRAPI.dll", "MprAdminInterfaceDeviceGetInfo").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwIndex.toInt(), dwLevel.toInt(), address(lplpBuffer)).toUInt()

fun MprAdminInterfaceDeviceGetInfo(hMprServer: Long, hInterface: CValuesRef<*>?, dwIndex: UInt, dwLevel: UInt, lplpBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceDeviceGetInfo(hMprServer, hInterface?.getPointer(this), dwIndex, dwLevel, lplpBuffer?.getPointer(this)) }

fun MprAdminInterfaceDeviceSetInfo(hMprServer: Long, hInterface: CPointer<*>?, dwIndex: UInt, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 136, "MPRAPI.dll", "MprAdminInterfaceDeviceSetInfo").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwIndex.toInt(), dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminInterfaceDeviceSetInfo(hMprServer: Long, hInterface: CValuesRef<*>?, dwIndex: UInt, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceDeviceSetInfo(hMprServer, hInterface?.getPointer(this), dwIndex, dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminInterfaceTransportRemove(hMprServer: Long, hInterface: CPointer<*>?, dwTransportId: UInt): UInt = proc(procs, 137, "MPRAPI.dll", "MprAdminInterfaceTransportRemove").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hMprServer, address(hInterface), dwTransportId.toInt()).toUInt()

fun MprAdminInterfaceTransportRemove(hMprServer: Long, hInterface: CValuesRef<*>?, dwTransportId: UInt): UInt = memScoped { MprAdminInterfaceTransportRemove(hMprServer, hInterface?.getPointer(this), dwTransportId) }

fun MprAdminInterfaceTransportAdd(hMprServer: Long, hInterface: CPointer<*>?, dwTransportId: UInt, pInterfaceInfo: CPointer<*>?, dwInterfaceInfoSize: UInt): UInt = proc(procs, 138, "MPRAPI.dll", "MprAdminInterfaceTransportAdd").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(hMprServer, address(hInterface), dwTransportId.toInt(), address(pInterfaceInfo), dwInterfaceInfoSize.toInt()).toUInt()

fun MprAdminInterfaceTransportAdd(hMprServer: Long, hInterface: CValuesRef<*>?, dwTransportId: UInt, pInterfaceInfo: CValuesRef<*>?, dwInterfaceInfoSize: UInt): UInt = memScoped { MprAdminInterfaceTransportAdd(hMprServer, hInterface?.getPointer(this), dwTransportId, pInterfaceInfo?.getPointer(this), dwInterfaceInfoSize) }

fun MprAdminInterfaceTransportGetInfo(hMprServer: Long, hInterface: CPointer<*>?, dwTransportId: UInt, ppInterfaceInfo: CPointer<*>?, lpdwInterfaceInfoSize: CPointer<*>?): UInt = proc(procs, 139, "MPRAPI.dll", "MprAdminInterfaceTransportGetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hMprServer, address(hInterface), dwTransportId.toInt(), address(ppInterfaceInfo), address(lpdwInterfaceInfoSize)).toUInt()

fun MprAdminInterfaceTransportGetInfo(hMprServer: Long, hInterface: CValuesRef<*>?, dwTransportId: UInt, ppInterfaceInfo: CValuesRef<*>?, lpdwInterfaceInfoSize: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceTransportGetInfo(hMprServer, hInterface?.getPointer(this), dwTransportId, ppInterfaceInfo?.getPointer(this), lpdwInterfaceInfoSize?.getPointer(this)) }

fun MprAdminInterfaceTransportSetInfo(hMprServer: Long, hInterface: CPointer<*>?, dwTransportId: UInt, pInterfaceInfo: CPointer<*>?, dwInterfaceInfoSize: UInt): UInt = proc(procs, 140, "MPRAPI.dll", "MprAdminInterfaceTransportSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(hMprServer, address(hInterface), dwTransportId.toInt(), address(pInterfaceInfo), dwInterfaceInfoSize.toInt()).toUInt()

fun MprAdminInterfaceTransportSetInfo(hMprServer: Long, hInterface: CValuesRef<*>?, dwTransportId: UInt, pInterfaceInfo: CValuesRef<*>?, dwInterfaceInfoSize: UInt): UInt = memScoped { MprAdminInterfaceTransportSetInfo(hMprServer, hInterface?.getPointer(this), dwTransportId, pInterfaceInfo?.getPointer(this), dwInterfaceInfoSize) }

fun MprAdminInterfaceEnum(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CPointer<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 141, "MPRAPI.dll", "MprAdminInterfaceEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lplpbBuffer), dwPrefMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(lpdwResumeHandle)).toUInt()

fun MprAdminInterfaceEnum(hMprServer: Long, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceEnum(hMprServer, dwLevel, lplpbBuffer?.getPointer(this), dwPrefMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprAdminInterfaceSetCredentials(lpwsServer: CPointer<*>?, lpwsInterfaceName: CPointer<*>?, lpwsUserName: CPointer<*>?, lpwsDomainName: CPointer<*>?, lpwsPassword: CPointer<*>?): UInt = proc(procs, 142, "MPRAPI.dll", "MprAdminInterfaceSetCredentials").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpwsServer), address(lpwsInterfaceName), address(lpwsUserName), address(lpwsDomainName), address(lpwsPassword)).toUInt()

fun MprAdminInterfaceSetCredentials(lpwsServer: CValuesRef<*>?, lpwsInterfaceName: CValuesRef<*>?, lpwsUserName: CValuesRef<*>?, lpwsDomainName: CValuesRef<*>?, lpwsPassword: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceSetCredentials(lpwsServer?.getPointer(this), lpwsInterfaceName?.getPointer(this), lpwsUserName?.getPointer(this), lpwsDomainName?.getPointer(this), lpwsPassword?.getPointer(this)) }

fun MprAdminInterfaceGetCredentials(lpwsServer: CPointer<*>?, lpwsInterfaceName: CPointer<*>?, lpwsUserName: CPointer<*>?, lpwsPassword: CPointer<*>?, lpwsDomainName: CPointer<*>?): UInt = proc(procs, 143, "MPRAPI.dll", "MprAdminInterfaceGetCredentials").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpwsServer), address(lpwsInterfaceName), address(lpwsUserName), address(lpwsPassword), address(lpwsDomainName)).toUInt()

fun MprAdminInterfaceGetCredentials(lpwsServer: CValuesRef<*>?, lpwsInterfaceName: CValuesRef<*>?, lpwsUserName: CValuesRef<*>?, lpwsPassword: CValuesRef<*>?, lpwsDomainName: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceGetCredentials(lpwsServer?.getPointer(this), lpwsInterfaceName?.getPointer(this), lpwsUserName?.getPointer(this), lpwsPassword?.getPointer(this), lpwsDomainName?.getPointer(this)) }

fun MprAdminInterfaceSetCredentialsEx(hMprServer: Long, hInterface: CPointer<*>?, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 144, "MPRAPI.dll", "MprAdminInterfaceSetCredentialsEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprAdminInterfaceSetCredentialsEx(hMprServer: Long, hInterface: CValuesRef<*>?, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceSetCredentialsEx(hMprServer, hInterface?.getPointer(this), dwLevel, lpbBuffer?.getPointer(this)) }

fun MprAdminInterfaceGetCredentialsEx(hMprServer: Long, hInterface: CPointer<*>?, dwLevel: UInt, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 145, "MPRAPI.dll", "MprAdminInterfaceGetCredentialsEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwLevel.toInt(), address(lplpbBuffer)).toUInt()

fun MprAdminInterfaceGetCredentialsEx(hMprServer: Long, hInterface: CValuesRef<*>?, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceGetCredentialsEx(hMprServer, hInterface?.getPointer(this), dwLevel, lplpbBuffer?.getPointer(this)) }

fun MprAdminInterfaceConnect(hMprServer: Long, hInterface: CPointer<*>?, hEvent: CPointer<*>?, fSynchronous: Int): UInt = proc(procs, 146, "MPRAPI.dll", "MprAdminInterfaceConnect").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hMprServer, address(hInterface), address(hEvent), fSynchronous).toUInt()

fun MprAdminInterfaceConnect(hMprServer: Long, hInterface: CValuesRef<*>?, hEvent: CValuesRef<*>?, fSynchronous: Int): UInt = memScoped { MprAdminInterfaceConnect(hMprServer, hInterface?.getPointer(this), hEvent?.getPointer(this), fSynchronous) }

fun MprAdminInterfaceDisconnect(hMprServer: Long, hInterface: CPointer<*>?): UInt = proc(procs, 147, "MPRAPI.dll", "MprAdminInterfaceDisconnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(hInterface)).toUInt()

fun MprAdminInterfaceDisconnect(hMprServer: Long, hInterface: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceDisconnect(hMprServer, hInterface?.getPointer(this)) }

fun MprAdminInterfaceUpdateRoutes(hMprServer: Long, hInterface: CPointer<*>?, dwProtocolId: UInt, hEvent: CPointer<*>?): UInt = proc(procs, 148, "MPRAPI.dll", "MprAdminInterfaceUpdateRoutes").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwProtocolId.toInt(), address(hEvent)).toUInt()

fun MprAdminInterfaceUpdateRoutes(hMprServer: Long, hInterface: CValuesRef<*>?, dwProtocolId: UInt, hEvent: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceUpdateRoutes(hMprServer, hInterface?.getPointer(this), dwProtocolId, hEvent?.getPointer(this)) }

fun MprAdminInterfaceQueryUpdateResult(hMprServer: Long, hInterface: CPointer<*>?, dwProtocolId: UInt, lpdwUpdateResult: CPointer<*>?): UInt = proc(procs, 149, "MPRAPI.dll", "MprAdminInterfaceQueryUpdateResult").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hMprServer, address(hInterface), dwProtocolId.toInt(), address(lpdwUpdateResult)).toUInt()

fun MprAdminInterfaceQueryUpdateResult(hMprServer: Long, hInterface: CValuesRef<*>?, dwProtocolId: UInt, lpdwUpdateResult: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceQueryUpdateResult(hMprServer, hInterface?.getPointer(this), dwProtocolId, lpdwUpdateResult?.getPointer(this)) }

fun MprAdminInterfaceUpdatePhonebookInfo(hMprServer: Long, hInterface: CPointer<*>?): UInt = proc(procs, 150, "MPRAPI.dll", "MprAdminInterfaceUpdatePhonebookInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(hInterface)).toUInt()

fun MprAdminInterfaceUpdatePhonebookInfo(hMprServer: Long, hInterface: CValuesRef<*>?): UInt = memScoped { MprAdminInterfaceUpdatePhonebookInfo(hMprServer, hInterface?.getPointer(this)) }

fun MprAdminRegisterConnectionNotification(hMprServer: Long, hEventNotification: CPointer<*>?): UInt = proc(procs, 151, "MPRAPI.dll", "MprAdminRegisterConnectionNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(hEventNotification)).toUInt()

fun MprAdminRegisterConnectionNotification(hMprServer: Long, hEventNotification: CValuesRef<*>?): UInt = memScoped { MprAdminRegisterConnectionNotification(hMprServer, hEventNotification?.getPointer(this)) }

fun MprAdminDeregisterConnectionNotification(hMprServer: Long, hEventNotification: CPointer<*>?): UInt = proc(procs, 152, "MPRAPI.dll", "MprAdminDeregisterConnectionNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hMprServer, address(hEventNotification)).toUInt()

fun MprAdminDeregisterConnectionNotification(hMprServer: Long, hEventNotification: CValuesRef<*>?): UInt = memScoped { MprAdminDeregisterConnectionNotification(hMprServer, hEventNotification?.getPointer(this)) }

fun MprAdminMIBServerConnect(lpwsServerName: CPointer<*>?, phMibServer: CPointer<*>?): UInt = proc(procs, 153, "MPRAPI.dll", "MprAdminMIBServerConnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwsServerName), address(phMibServer)).toUInt()

fun MprAdminMIBServerConnect(lpwsServerName: CValuesRef<*>?, phMibServer: CValuesRef<*>?): UInt = memScoped { MprAdminMIBServerConnect(lpwsServerName?.getPointer(this), phMibServer?.getPointer(this)) }

fun MprAdminMIBServerDisconnect(hMibServer: Long): Unit = proc(procs, 154, "MPRAPI.dll", "MprAdminMIBServerDisconnect").toCPointer<CFunction<(Long) -> Unit>>()!!(hMibServer)

fun MprAdminMIBEntryCreate(hMibServer: Long, dwPid: UInt, dwRoutingPid: UInt, lpEntry: CPointer<*>?, dwEntrySize: UInt): UInt = proc(procs, 155, "MPRAPI.dll", "MprAdminMIBEntryCreate").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(hMibServer, dwPid.toInt(), dwRoutingPid.toInt(), address(lpEntry), dwEntrySize.toInt()).toUInt()

fun MprAdminMIBEntryCreate(hMibServer: Long, dwPid: UInt, dwRoutingPid: UInt, lpEntry: CValuesRef<*>?, dwEntrySize: UInt): UInt = memScoped { MprAdminMIBEntryCreate(hMibServer, dwPid, dwRoutingPid, lpEntry?.getPointer(this), dwEntrySize) }

fun MprAdminMIBEntryDelete(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpEntry: CPointer<*>?, dwEntrySize: UInt): UInt = proc(procs, 156, "MPRAPI.dll", "MprAdminMIBEntryDelete").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(hMibServer, dwProtocolId.toInt(), dwRoutingPid.toInt(), address(lpEntry), dwEntrySize.toInt()).toUInt()

fun MprAdminMIBEntryDelete(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpEntry: CValuesRef<*>?, dwEntrySize: UInt): UInt = memScoped { MprAdminMIBEntryDelete(hMibServer, dwProtocolId, dwRoutingPid, lpEntry?.getPointer(this), dwEntrySize) }

fun MprAdminMIBEntrySet(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpEntry: CPointer<*>?, dwEntrySize: UInt): UInt = proc(procs, 157, "MPRAPI.dll", "MprAdminMIBEntrySet").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(hMibServer, dwProtocolId.toInt(), dwRoutingPid.toInt(), address(lpEntry), dwEntrySize.toInt()).toUInt()

fun MprAdminMIBEntrySet(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpEntry: CValuesRef<*>?, dwEntrySize: UInt): UInt = memScoped { MprAdminMIBEntrySet(hMibServer, dwProtocolId, dwRoutingPid, lpEntry?.getPointer(this), dwEntrySize) }

fun MprAdminMIBEntryGet(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpInEntry: CPointer<*>?, dwInEntrySize: UInt, lplpOutEntry: CPointer<*>?, lpOutEntrySize: CPointer<*>?): UInt = proc(procs, 158, "MPRAPI.dll", "MprAdminMIBEntryGet").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(hMibServer, dwProtocolId.toInt(), dwRoutingPid.toInt(), address(lpInEntry), dwInEntrySize.toInt(), address(lplpOutEntry), address(lpOutEntrySize)).toUInt()

fun MprAdminMIBEntryGet(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpInEntry: CValuesRef<*>?, dwInEntrySize: UInt, lplpOutEntry: CValuesRef<*>?, lpOutEntrySize: CValuesRef<*>?): UInt = memScoped { MprAdminMIBEntryGet(hMibServer, dwProtocolId, dwRoutingPid, lpInEntry?.getPointer(this), dwInEntrySize, lplpOutEntry?.getPointer(this), lpOutEntrySize?.getPointer(this)) }

fun MprAdminMIBEntryGetFirst(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpInEntry: CPointer<*>?, dwInEntrySize: UInt, lplpOutEntry: CPointer<*>?, lpOutEntrySize: CPointer<*>?): UInt = proc(procs, 159, "MPRAPI.dll", "MprAdminMIBEntryGetFirst").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(hMibServer, dwProtocolId.toInt(), dwRoutingPid.toInt(), address(lpInEntry), dwInEntrySize.toInt(), address(lplpOutEntry), address(lpOutEntrySize)).toUInt()

fun MprAdminMIBEntryGetFirst(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpInEntry: CValuesRef<*>?, dwInEntrySize: UInt, lplpOutEntry: CValuesRef<*>?, lpOutEntrySize: CValuesRef<*>?): UInt = memScoped { MprAdminMIBEntryGetFirst(hMibServer, dwProtocolId, dwRoutingPid, lpInEntry?.getPointer(this), dwInEntrySize, lplpOutEntry?.getPointer(this), lpOutEntrySize?.getPointer(this)) }

fun MprAdminMIBEntryGetNext(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpInEntry: CPointer<*>?, dwInEntrySize: UInt, lplpOutEntry: CPointer<*>?, lpOutEntrySize: CPointer<*>?): UInt = proc(procs, 160, "MPRAPI.dll", "MprAdminMIBEntryGetNext").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(hMibServer, dwProtocolId.toInt(), dwRoutingPid.toInt(), address(lpInEntry), dwInEntrySize.toInt(), address(lplpOutEntry), address(lpOutEntrySize)).toUInt()

fun MprAdminMIBEntryGetNext(hMibServer: Long, dwProtocolId: UInt, dwRoutingPid: UInt, lpInEntry: CValuesRef<*>?, dwInEntrySize: UInt, lplpOutEntry: CValuesRef<*>?, lpOutEntrySize: CValuesRef<*>?): UInt = memScoped { MprAdminMIBEntryGetNext(hMibServer, dwProtocolId, dwRoutingPid, lpInEntry?.getPointer(this), dwInEntrySize, lplpOutEntry?.getPointer(this), lpOutEntrySize?.getPointer(this)) }

fun MprAdminMIBBufferFree(pBuffer: CPointer<*>?): UInt = proc(procs, 161, "MPRAPI.dll", "MprAdminMIBBufferFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBuffer)).toUInt()

fun MprAdminMIBBufferFree(pBuffer: CValuesRef<*>?): UInt = memScoped { MprAdminMIBBufferFree(pBuffer?.getPointer(this)) }

fun MprConfigServerInstall(dwLevel: UInt, pBuffer: CPointer<*>?): UInt = proc(procs, 162, "MPRAPI.dll", "MprConfigServerInstall").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwLevel.toInt(), address(pBuffer)).toUInt()

fun MprConfigServerInstall(dwLevel: UInt, pBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigServerInstall(dwLevel, pBuffer?.getPointer(this)) }

fun MprConfigServerConnect(lpwsServerName: CPointer<*>?, phMprConfig: CPointer<*>?): UInt = proc(procs, 163, "MPRAPI.dll", "MprConfigServerConnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpwsServerName), address(phMprConfig)).toUInt()

fun MprConfigServerConnect(lpwsServerName: CValuesRef<*>?, phMprConfig: CValuesRef<*>?): UInt = memScoped { MprConfigServerConnect(lpwsServerName?.getPointer(this), phMprConfig?.getPointer(this)) }

fun MprConfigServerDisconnect(hMprConfig: CPointer<*>?): Unit = proc(procs, 164, "MPRAPI.dll", "MprConfigServerDisconnect").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hMprConfig))

fun MprConfigServerDisconnect(hMprConfig: CValuesRef<*>?): Unit = memScoped { MprConfigServerDisconnect(hMprConfig?.getPointer(this)) }

fun MprConfigServerRefresh(hMprConfig: CPointer<*>?): UInt = proc(procs, 165, "MPRAPI.dll", "MprConfigServerRefresh").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMprConfig)).toUInt()

fun MprConfigServerRefresh(hMprConfig: CValuesRef<*>?): UInt = memScoped { MprConfigServerRefresh(hMprConfig?.getPointer(this)) }

fun MprConfigBufferFree(pBuffer: CPointer<*>?): UInt = proc(procs, 166, "MPRAPI.dll", "MprConfigBufferFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBuffer)).toUInt()

fun MprConfigBufferFree(pBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigBufferFree(pBuffer?.getPointer(this)) }

fun MprConfigServerGetInfo(hMprConfig: CPointer<*>?, dwLevel: UInt, lplpbBuffer: CPointer<*>?): UInt = proc(procs, 167, "MPRAPI.dll", "MprConfigServerGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hMprConfig), dwLevel.toInt(), address(lplpbBuffer)).toUInt()

fun MprConfigServerGetInfo(hMprConfig: CValuesRef<*>?, dwLevel: UInt, lplpbBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigServerGetInfo(hMprConfig?.getPointer(this), dwLevel, lplpbBuffer?.getPointer(this)) }

fun MprConfigServerSetInfo(hMprServer: Long, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 168, "MPRAPI.dll", "MprConfigServerSetInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hMprServer, dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprConfigServerSetInfo(hMprServer: Long, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigServerSetInfo(hMprServer, dwLevel, lpbBuffer?.getPointer(this)) }

fun MprConfigServerBackup(hMprConfig: CPointer<*>?, lpwsPath: CPointer<*>?): UInt = proc(procs, 169, "MPRAPI.dll", "MprConfigServerBackup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMprConfig), address(lpwsPath)).toUInt()

fun MprConfigServerBackup(hMprConfig: CValuesRef<*>?, lpwsPath: CValuesRef<*>?): UInt = memScoped { MprConfigServerBackup(hMprConfig?.getPointer(this), lpwsPath?.getPointer(this)) }

fun MprConfigServerRestore(hMprConfig: CPointer<*>?, lpwsPath: CPointer<*>?): UInt = proc(procs, 170, "MPRAPI.dll", "MprConfigServerRestore").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMprConfig), address(lpwsPath)).toUInt()

fun MprConfigServerRestore(hMprConfig: CValuesRef<*>?, lpwsPath: CValuesRef<*>?): UInt = memScoped { MprConfigServerRestore(hMprConfig?.getPointer(this), lpwsPath?.getPointer(this)) }

fun MprConfigTransportCreate(hMprConfig: CPointer<*>?, dwTransportId: UInt, lpwsTransportName: CPointer<*>?, pGlobalInfo: CPointer<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CPointer<*>?, dwClientInterfaceInfoSize: UInt, lpwsDLLPath: CPointer<*>?, phRouterTransport: CPointer<*>?): UInt = proc(procs, 171, "MPRAPI.dll", "MprConfigTransportCreate").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hMprConfig), dwTransportId.toInt(), address(lpwsTransportName), address(pGlobalInfo), dwGlobalInfoSize.toInt(), address(pClientInterfaceInfo), dwClientInterfaceInfoSize.toInt(), address(lpwsDLLPath), address(phRouterTransport)).toUInt()

fun MprConfigTransportCreate(hMprConfig: CValuesRef<*>?, dwTransportId: UInt, lpwsTransportName: CValuesRef<*>?, pGlobalInfo: CValuesRef<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CValuesRef<*>?, dwClientInterfaceInfoSize: UInt, lpwsDLLPath: CValuesRef<*>?, phRouterTransport: CValuesRef<*>?): UInt = memScoped { MprConfigTransportCreate(hMprConfig?.getPointer(this), dwTransportId, lpwsTransportName?.getPointer(this), pGlobalInfo?.getPointer(this), dwGlobalInfoSize, pClientInterfaceInfo?.getPointer(this), dwClientInterfaceInfoSize, lpwsDLLPath?.getPointer(this), phRouterTransport?.getPointer(this)) }

fun MprConfigTransportDelete(hMprConfig: CPointer<*>?, hRouterTransport: CPointer<*>?): UInt = proc(procs, 172, "MPRAPI.dll", "MprConfigTransportDelete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterTransport)).toUInt()

fun MprConfigTransportDelete(hMprConfig: CValuesRef<*>?, hRouterTransport: CValuesRef<*>?): UInt = memScoped { MprConfigTransportDelete(hMprConfig?.getPointer(this), hRouterTransport?.getPointer(this)) }

fun MprConfigTransportGetHandle(hMprConfig: CPointer<*>?, dwTransportId: UInt, phRouterTransport: CPointer<*>?): UInt = proc(procs, 173, "MPRAPI.dll", "MprConfigTransportGetHandle").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hMprConfig), dwTransportId.toInt(), address(phRouterTransport)).toUInt()

fun MprConfigTransportGetHandle(hMprConfig: CValuesRef<*>?, dwTransportId: UInt, phRouterTransport: CValuesRef<*>?): UInt = memScoped { MprConfigTransportGetHandle(hMprConfig?.getPointer(this), dwTransportId, phRouterTransport?.getPointer(this)) }

fun MprConfigTransportSetInfo(hMprConfig: CPointer<*>?, hRouterTransport: CPointer<*>?, pGlobalInfo: CPointer<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CPointer<*>?, dwClientInterfaceInfoSize: UInt, lpwsDLLPath: CPointer<*>?): UInt = proc(procs, 174, "MPRAPI.dll", "MprConfigTransportSetInfo").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hMprConfig), address(hRouterTransport), address(pGlobalInfo), dwGlobalInfoSize.toInt(), address(pClientInterfaceInfo), dwClientInterfaceInfoSize.toInt(), address(lpwsDLLPath)).toUInt()

fun MprConfigTransportSetInfo(hMprConfig: CValuesRef<*>?, hRouterTransport: CValuesRef<*>?, pGlobalInfo: CValuesRef<*>?, dwGlobalInfoSize: UInt, pClientInterfaceInfo: CValuesRef<*>?, dwClientInterfaceInfoSize: UInt, lpwsDLLPath: CValuesRef<*>?): UInt = memScoped { MprConfigTransportSetInfo(hMprConfig?.getPointer(this), hRouterTransport?.getPointer(this), pGlobalInfo?.getPointer(this), dwGlobalInfoSize, pClientInterfaceInfo?.getPointer(this), dwClientInterfaceInfoSize, lpwsDLLPath?.getPointer(this)) }

fun MprConfigTransportGetInfo(hMprConfig: CPointer<*>?, hRouterTransport: CPointer<*>?, ppGlobalInfo: CPointer<*>?, lpdwGlobalInfoSize: CPointer<*>?, ppClientInterfaceInfo: CPointer<*>?, lpdwClientInterfaceInfoSize: CPointer<*>?, lplpwsDLLPath: CPointer<*>?): UInt = proc(procs, 175, "MPRAPI.dll", "MprConfigTransportGetInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterTransport), address(ppGlobalInfo), address(lpdwGlobalInfoSize), address(ppClientInterfaceInfo), address(lpdwClientInterfaceInfoSize), address(lplpwsDLLPath)).toUInt()

fun MprConfigTransportGetInfo(hMprConfig: CValuesRef<*>?, hRouterTransport: CValuesRef<*>?, ppGlobalInfo: CValuesRef<*>?, lpdwGlobalInfoSize: CValuesRef<*>?, ppClientInterfaceInfo: CValuesRef<*>?, lpdwClientInterfaceInfoSize: CValuesRef<*>?, lplpwsDLLPath: CValuesRef<*>?): UInt = memScoped { MprConfigTransportGetInfo(hMprConfig?.getPointer(this), hRouterTransport?.getPointer(this), ppGlobalInfo?.getPointer(this), lpdwGlobalInfoSize?.getPointer(this), ppClientInterfaceInfo?.getPointer(this), lpdwClientInterfaceInfoSize?.getPointer(this), lplpwsDLLPath?.getPointer(this)) }

fun MprConfigTransportEnum(hMprConfig: CPointer<*>?, dwLevel: UInt, lplpBuffer: CPointer<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 176, "MPRAPI.dll", "MprConfigTransportEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hMprConfig), dwLevel.toInt(), address(lplpBuffer), dwPrefMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(lpdwResumeHandle)).toUInt()

fun MprConfigTransportEnum(hMprConfig: CValuesRef<*>?, dwLevel: UInt, lplpBuffer: CValuesRef<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprConfigTransportEnum(hMprConfig?.getPointer(this), dwLevel, lplpBuffer?.getPointer(this), dwPrefMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprConfigInterfaceCreate(hMprConfig: CPointer<*>?, dwLevel: UInt, lpbBuffer: CPointer<*>?, phRouterInterface: CPointer<*>?): UInt = proc(procs, 177, "MPRAPI.dll", "MprConfigInterfaceCreate").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hMprConfig), dwLevel.toInt(), address(lpbBuffer), address(phRouterInterface)).toUInt()

fun MprConfigInterfaceCreate(hMprConfig: CValuesRef<*>?, dwLevel: UInt, lpbBuffer: CValuesRef<*>?, phRouterInterface: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceCreate(hMprConfig?.getPointer(this), dwLevel, lpbBuffer?.getPointer(this), phRouterInterface?.getPointer(this)) }

fun MprConfigInterfaceDelete(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?): UInt = proc(procs, 178, "MPRAPI.dll", "MprConfigInterfaceDelete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface)).toUInt()

fun MprConfigInterfaceDelete(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceDelete(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this)) }

fun MprConfigInterfaceGetHandle(hMprConfig: CPointer<*>?, lpwsInterfaceName: CPointer<*>?, phRouterInterface: CPointer<*>?): UInt = proc(procs, 179, "MPRAPI.dll", "MprConfigInterfaceGetHandle").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(lpwsInterfaceName), address(phRouterInterface)).toUInt()

fun MprConfigInterfaceGetHandle(hMprConfig: CValuesRef<*>?, lpwsInterfaceName: CValuesRef<*>?, phRouterInterface: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceGetHandle(hMprConfig?.getPointer(this), lpwsInterfaceName?.getPointer(this), phRouterInterface?.getPointer(this)) }

fun MprConfigInterfaceGetInfo(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, dwLevel: UInt, lplpBuffer: CPointer<*>?, lpdwBufferSize: CPointer<*>?): UInt = proc(procs, 180, "MPRAPI.dll", "MprConfigInterfaceGetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), dwLevel.toInt(), address(lplpBuffer), address(lpdwBufferSize)).toUInt()

fun MprConfigInterfaceGetInfo(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, dwLevel: UInt, lplpBuffer: CValuesRef<*>?, lpdwBufferSize: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceGetInfo(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), dwLevel, lplpBuffer?.getPointer(this), lpdwBufferSize?.getPointer(this)) }

fun MprConfigInterfaceSetInfo(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, dwLevel: UInt, lpbBuffer: CPointer<*>?): UInt = proc(procs, 181, "MPRAPI.dll", "MprConfigInterfaceSetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), dwLevel.toInt(), address(lpbBuffer)).toUInt()

fun MprConfigInterfaceSetInfo(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, dwLevel: UInt, lpbBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceSetInfo(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), dwLevel, lpbBuffer?.getPointer(this)) }

fun MprConfigInterfaceEnum(hMprConfig: CPointer<*>?, dwLevel: UInt, lplpBuffer: CPointer<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 182, "MPRAPI.dll", "MprConfigInterfaceEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hMprConfig), dwLevel.toInt(), address(lplpBuffer), dwPrefMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(lpdwResumeHandle)).toUInt()

fun MprConfigInterfaceEnum(hMprConfig: CValuesRef<*>?, dwLevel: UInt, lplpBuffer: CValuesRef<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceEnum(hMprConfig?.getPointer(this), dwLevel, lplpBuffer?.getPointer(this), dwPrefMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprConfigInterfaceTransportAdd(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, dwTransportId: UInt, lpwsTransportName: CPointer<*>?, pInterfaceInfo: CPointer<*>?, dwInterfaceInfoSize: UInt, phRouterIfTransport: CPointer<*>?): UInt = proc(procs, 183, "MPRAPI.dll", "MprConfigInterfaceTransportAdd").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), dwTransportId.toInt(), address(lpwsTransportName), address(pInterfaceInfo), dwInterfaceInfoSize.toInt(), address(phRouterIfTransport)).toUInt()

fun MprConfigInterfaceTransportAdd(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, dwTransportId: UInt, lpwsTransportName: CValuesRef<*>?, pInterfaceInfo: CValuesRef<*>?, dwInterfaceInfoSize: UInt, phRouterIfTransport: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceTransportAdd(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), dwTransportId, lpwsTransportName?.getPointer(this), pInterfaceInfo?.getPointer(this), dwInterfaceInfoSize, phRouterIfTransport?.getPointer(this)) }

fun MprConfigInterfaceTransportRemove(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, hRouterIfTransport: CPointer<*>?): UInt = proc(procs, 184, "MPRAPI.dll", "MprConfigInterfaceTransportRemove").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), address(hRouterIfTransport)).toUInt()

fun MprConfigInterfaceTransportRemove(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, hRouterIfTransport: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceTransportRemove(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), hRouterIfTransport?.getPointer(this)) }

fun MprConfigInterfaceTransportGetHandle(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, dwTransportId: UInt, phRouterIfTransport: CPointer<*>?): UInt = proc(procs, 185, "MPRAPI.dll", "MprConfigInterfaceTransportGetHandle").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), dwTransportId.toInt(), address(phRouterIfTransport)).toUInt()

fun MprConfigInterfaceTransportGetHandle(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, dwTransportId: UInt, phRouterIfTransport: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceTransportGetHandle(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), dwTransportId, phRouterIfTransport?.getPointer(this)) }

fun MprConfigInterfaceTransportGetInfo(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, hRouterIfTransport: CPointer<*>?, ppInterfaceInfo: CPointer<*>?, lpdwInterfaceInfoSize: CPointer<*>?): UInt = proc(procs, 186, "MPRAPI.dll", "MprConfigInterfaceTransportGetInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), address(hRouterIfTransport), address(ppInterfaceInfo), address(lpdwInterfaceInfoSize)).toUInt()

fun MprConfigInterfaceTransportGetInfo(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, hRouterIfTransport: CValuesRef<*>?, ppInterfaceInfo: CValuesRef<*>?, lpdwInterfaceInfoSize: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceTransportGetInfo(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), hRouterIfTransport?.getPointer(this), ppInterfaceInfo?.getPointer(this), lpdwInterfaceInfoSize?.getPointer(this)) }

fun MprConfigInterfaceTransportSetInfo(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, hRouterIfTransport: CPointer<*>?, pInterfaceInfo: CPointer<*>?, dwInterfaceInfoSize: UInt): UInt = proc(procs, 187, "MPRAPI.dll", "MprConfigInterfaceTransportSetInfo").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), address(hRouterIfTransport), address(pInterfaceInfo), dwInterfaceInfoSize.toInt()).toUInt()

fun MprConfigInterfaceTransportSetInfo(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, hRouterIfTransport: CValuesRef<*>?, pInterfaceInfo: CValuesRef<*>?, dwInterfaceInfoSize: UInt): UInt = memScoped { MprConfigInterfaceTransportSetInfo(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), hRouterIfTransport?.getPointer(this), pInterfaceInfo?.getPointer(this), dwInterfaceInfoSize) }

fun MprConfigInterfaceTransportEnum(hMprConfig: CPointer<*>?, hRouterInterface: CPointer<*>?, dwLevel: UInt, lplpBuffer: CPointer<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CPointer<*>?, lpdwTotalEntries: CPointer<*>?, lpdwResumeHandle: CPointer<*>?): UInt = proc(procs, 188, "MPRAPI.dll", "MprConfigInterfaceTransportEnum").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hMprConfig), address(hRouterInterface), dwLevel.toInt(), address(lplpBuffer), dwPrefMaxLen.toInt(), address(lpdwEntriesRead), address(lpdwTotalEntries), address(lpdwResumeHandle)).toUInt()

fun MprConfigInterfaceTransportEnum(hMprConfig: CValuesRef<*>?, hRouterInterface: CValuesRef<*>?, dwLevel: UInt, lplpBuffer: CValuesRef<*>?, dwPrefMaxLen: UInt, lpdwEntriesRead: CValuesRef<*>?, lpdwTotalEntries: CValuesRef<*>?, lpdwResumeHandle: CValuesRef<*>?): UInt = memScoped { MprConfigInterfaceTransportEnum(hMprConfig?.getPointer(this), hRouterInterface?.getPointer(this), dwLevel, lplpBuffer?.getPointer(this), dwPrefMaxLen, lpdwEntriesRead?.getPointer(this), lpdwTotalEntries?.getPointer(this), lpdwResumeHandle?.getPointer(this)) }

fun MprConfigGetFriendlyName(hMprConfig: CPointer<*>?, pszGuidName: CPointer<*>?, pszBuffer: CPointer<*>?, dwBufferSize: UInt): UInt = proc(procs, 189, "MPRAPI.dll", "MprConfigGetFriendlyName").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hMprConfig), address(pszGuidName), address(pszBuffer), dwBufferSize.toInt()).toUInt()

fun MprConfigGetFriendlyName(hMprConfig: CValuesRef<*>?, pszGuidName: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, dwBufferSize: UInt): UInt = memScoped { MprConfigGetFriendlyName(hMprConfig?.getPointer(this), pszGuidName?.getPointer(this), pszBuffer?.getPointer(this), dwBufferSize) }

fun MprConfigGetGuidName(hMprConfig: CPointer<*>?, pszFriendlyName: CPointer<*>?, pszBuffer: CPointer<*>?, dwBufferSize: UInt): UInt = proc(procs, 190, "MPRAPI.dll", "MprConfigGetGuidName").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hMprConfig), address(pszFriendlyName), address(pszBuffer), dwBufferSize.toInt()).toUInt()

fun MprConfigGetGuidName(hMprConfig: CValuesRef<*>?, pszFriendlyName: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, dwBufferSize: UInt): UInt = memScoped { MprConfigGetGuidName(hMprConfig?.getPointer(this), pszFriendlyName?.getPointer(this), pszBuffer?.getPointer(this), dwBufferSize) }

fun MprConfigFilterGetInfo(hMprConfig: CPointer<*>?, dwLevel: UInt, dwTransportId: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 191, "MPRAPI.dll", "MprConfigFilterGetInfo").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hMprConfig), dwLevel.toInt(), dwTransportId.toInt(), address(lpBuffer)).toUInt()

fun MprConfigFilterGetInfo(hMprConfig: CValuesRef<*>?, dwLevel: UInt, dwTransportId: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigFilterGetInfo(hMprConfig?.getPointer(this), dwLevel, dwTransportId, lpBuffer?.getPointer(this)) }

fun MprConfigFilterSetInfo(hMprConfig: CPointer<*>?, dwLevel: UInt, dwTransportId: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 192, "MPRAPI.dll", "MprConfigFilterSetInfo").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hMprConfig), dwLevel.toInt(), dwTransportId.toInt(), address(lpBuffer)).toUInt()

fun MprConfigFilterSetInfo(hMprConfig: CValuesRef<*>?, dwLevel: UInt, dwTransportId: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { MprConfigFilterSetInfo(hMprConfig?.getPointer(this), dwLevel, dwTransportId, lpBuffer?.getPointer(this)) }

fun MprInfoCreate(dwVersion: UInt, lplpNewHeader: CPointer<*>?): UInt = proc(procs, 193, "MPRAPI.dll", "MprInfoCreate").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwVersion.toInt(), address(lplpNewHeader)).toUInt()

fun MprInfoCreate(dwVersion: UInt, lplpNewHeader: CValuesRef<*>?): UInt = memScoped { MprInfoCreate(dwVersion, lplpNewHeader?.getPointer(this)) }

fun MprInfoDelete(lpHeader: CPointer<*>?): UInt = proc(procs, 194, "MPRAPI.dll", "MprInfoDelete").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpHeader)).toUInt()

fun MprInfoDelete(lpHeader: CValuesRef<*>?): UInt = memScoped { MprInfoDelete(lpHeader?.getPointer(this)) }

fun MprInfoRemoveAll(lpHeader: CPointer<*>?, lplpNewHeader: CPointer<*>?): UInt = proc(procs, 195, "MPRAPI.dll", "MprInfoRemoveAll").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpHeader), address(lplpNewHeader)).toUInt()

fun MprInfoRemoveAll(lpHeader: CValuesRef<*>?, lplpNewHeader: CValuesRef<*>?): UInt = memScoped { MprInfoRemoveAll(lpHeader?.getPointer(this), lplpNewHeader?.getPointer(this)) }

fun MprInfoDuplicate(lpHeader: CPointer<*>?, lplpNewHeader: CPointer<*>?): UInt = proc(procs, 196, "MPRAPI.dll", "MprInfoDuplicate").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpHeader), address(lplpNewHeader)).toUInt()

fun MprInfoDuplicate(lpHeader: CValuesRef<*>?, lplpNewHeader: CValuesRef<*>?): UInt = memScoped { MprInfoDuplicate(lpHeader?.getPointer(this), lplpNewHeader?.getPointer(this)) }

fun MprInfoBlockAdd(lpHeader: CPointer<*>?, dwInfoType: UInt, dwItemSize: UInt, dwItemCount: UInt, lpItemData: CPointer<*>?, lplpNewHeader: CPointer<*>?): UInt = proc(procs, 197, "MPRAPI.dll", "MprInfoBlockAdd").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(lpHeader), dwInfoType.toInt(), dwItemSize.toInt(), dwItemCount.toInt(), address(lpItemData), address(lplpNewHeader)).toUInt()

fun MprInfoBlockAdd(lpHeader: CValuesRef<*>?, dwInfoType: UInt, dwItemSize: UInt, dwItemCount: UInt, lpItemData: CValuesRef<*>?, lplpNewHeader: CValuesRef<*>?): UInt = memScoped { MprInfoBlockAdd(lpHeader?.getPointer(this), dwInfoType, dwItemSize, dwItemCount, lpItemData?.getPointer(this), lplpNewHeader?.getPointer(this)) }

fun MprInfoBlockRemove(lpHeader: CPointer<*>?, dwInfoType: UInt, lplpNewHeader: CPointer<*>?): UInt = proc(procs, 198, "MPRAPI.dll", "MprInfoBlockRemove").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpHeader), dwInfoType.toInt(), address(lplpNewHeader)).toUInt()

fun MprInfoBlockRemove(lpHeader: CValuesRef<*>?, dwInfoType: UInt, lplpNewHeader: CValuesRef<*>?): UInt = memScoped { MprInfoBlockRemove(lpHeader?.getPointer(this), dwInfoType, lplpNewHeader?.getPointer(this)) }

fun MprInfoBlockSet(lpHeader: CPointer<*>?, dwInfoType: UInt, dwItemSize: UInt, dwItemCount: UInt, lpItemData: CPointer<*>?, lplpNewHeader: CPointer<*>?): UInt = proc(procs, 199, "MPRAPI.dll", "MprInfoBlockSet").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(lpHeader), dwInfoType.toInt(), dwItemSize.toInt(), dwItemCount.toInt(), address(lpItemData), address(lplpNewHeader)).toUInt()

fun MprInfoBlockSet(lpHeader: CValuesRef<*>?, dwInfoType: UInt, dwItemSize: UInt, dwItemCount: UInt, lpItemData: CValuesRef<*>?, lplpNewHeader: CValuesRef<*>?): UInt = memScoped { MprInfoBlockSet(lpHeader?.getPointer(this), dwInfoType, dwItemSize, dwItemCount, lpItemData?.getPointer(this), lplpNewHeader?.getPointer(this)) }

fun MprInfoBlockFind(lpHeader: CPointer<*>?, dwInfoType: UInt, lpdwItemSize: CPointer<*>?, lpdwItemCount: CPointer<*>?, lplpItemData: CPointer<*>?): UInt = proc(procs, 200, "MPRAPI.dll", "MprInfoBlockFind").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(lpHeader), dwInfoType.toInt(), address(lpdwItemSize), address(lpdwItemCount), address(lplpItemData)).toUInt()

fun MprInfoBlockFind(lpHeader: CValuesRef<*>?, dwInfoType: UInt, lpdwItemSize: CValuesRef<*>?, lpdwItemCount: CValuesRef<*>?, lplpItemData: CValuesRef<*>?): UInt = memScoped { MprInfoBlockFind(lpHeader?.getPointer(this), dwInfoType, lpdwItemSize?.getPointer(this), lpdwItemCount?.getPointer(this), lplpItemData?.getPointer(this)) }

fun MprInfoBlockQuerySize(lpHeader: CPointer<*>?): UInt = proc(procs, 201, "MPRAPI.dll", "MprInfoBlockQuerySize").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpHeader)).toUInt()

fun MprInfoBlockQuerySize(lpHeader: CValuesRef<*>?): UInt = memScoped { MprInfoBlockQuerySize(lpHeader?.getPointer(this)) }

fun MgmRegisterMProtocol(prpiInfo: CPointer<*>?, dwProtocolId: UInt, dwComponentId: UInt, phProtocol: CPointer<*>?): UInt = proc(procs, 202, "rtm.dll", "MgmRegisterMProtocol").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(prpiInfo), dwProtocolId.toInt(), dwComponentId.toInt(), address(phProtocol)).toUInt()

fun MgmRegisterMProtocol(prpiInfo: CValuesRef<*>?, dwProtocolId: UInt, dwComponentId: UInt, phProtocol: CValuesRef<*>?): UInt = memScoped { MgmRegisterMProtocol(prpiInfo?.getPointer(this), dwProtocolId, dwComponentId, phProtocol?.getPointer(this)) }

fun MgmDeRegisterMProtocol(hProtocol: CPointer<*>?): UInt = proc(procs, 203, "rtm.dll", "MgmDeRegisterMProtocol").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProtocol)).toUInt()

fun MgmDeRegisterMProtocol(hProtocol: CValuesRef<*>?): UInt = memScoped { MgmDeRegisterMProtocol(hProtocol?.getPointer(this)) }

fun MgmTakeInterfaceOwnership(hProtocol: CPointer<*>?, dwIfIndex: UInt, dwIfNextHopAddr: UInt): UInt = proc(procs, 204, "rtm.dll", "MgmTakeInterfaceOwnership").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hProtocol), dwIfIndex.toInt(), dwIfNextHopAddr.toInt()).toUInt()

fun MgmTakeInterfaceOwnership(hProtocol: CValuesRef<*>?, dwIfIndex: UInt, dwIfNextHopAddr: UInt): UInt = memScoped { MgmTakeInterfaceOwnership(hProtocol?.getPointer(this), dwIfIndex, dwIfNextHopAddr) }

fun MgmReleaseInterfaceOwnership(hProtocol: CPointer<*>?, dwIfIndex: UInt, dwIfNextHopAddr: UInt): UInt = proc(procs, 205, "rtm.dll", "MgmReleaseInterfaceOwnership").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hProtocol), dwIfIndex.toInt(), dwIfNextHopAddr.toInt()).toUInt()

fun MgmReleaseInterfaceOwnership(hProtocol: CValuesRef<*>?, dwIfIndex: UInt, dwIfNextHopAddr: UInt): UInt = memScoped { MgmReleaseInterfaceOwnership(hProtocol?.getPointer(this), dwIfIndex, dwIfNextHopAddr) }

fun MgmGetProtocolOnInterface(dwIfIndex: UInt, dwIfNextHopAddr: UInt, pdwIfProtocolId: CPointer<*>?, pdwIfComponentId: CPointer<*>?): UInt = proc(procs, 206, "rtm.dll", "MgmGetProtocolOnInterface").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(dwIfIndex.toInt(), dwIfNextHopAddr.toInt(), address(pdwIfProtocolId), address(pdwIfComponentId)).toUInt()

fun MgmGetProtocolOnInterface(dwIfIndex: UInt, dwIfNextHopAddr: UInt, pdwIfProtocolId: CValuesRef<*>?, pdwIfComponentId: CValuesRef<*>?): UInt = memScoped { MgmGetProtocolOnInterface(dwIfIndex, dwIfNextHopAddr, pdwIfProtocolId?.getPointer(this), pdwIfComponentId?.getPointer(this)) }

fun MgmAddGroupMembershipEntry(hProtocol: CPointer<*>?, dwSourceAddr: UInt, dwSourceMask: UInt, dwGroupAddr: UInt, dwGroupMask: UInt, dwIfIndex: UInt, dwIfNextHopIPAddr: UInt, dwFlags: UInt): UInt = proc(procs, 207, "rtm.dll", "MgmAddGroupMembershipEntry").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hProtocol), dwSourceAddr.toInt(), dwSourceMask.toInt(), dwGroupAddr.toInt(), dwGroupMask.toInt(), dwIfIndex.toInt(), dwIfNextHopIPAddr.toInt(), dwFlags.toInt()).toUInt()

fun MgmAddGroupMembershipEntry(hProtocol: CValuesRef<*>?, dwSourceAddr: UInt, dwSourceMask: UInt, dwGroupAddr: UInt, dwGroupMask: UInt, dwIfIndex: UInt, dwIfNextHopIPAddr: UInt, dwFlags: UInt): UInt = memScoped { MgmAddGroupMembershipEntry(hProtocol?.getPointer(this), dwSourceAddr, dwSourceMask, dwGroupAddr, dwGroupMask, dwIfIndex, dwIfNextHopIPAddr, dwFlags) }

fun MgmDeleteGroupMembershipEntry(hProtocol: CPointer<*>?, dwSourceAddr: UInt, dwSourceMask: UInt, dwGroupAddr: UInt, dwGroupMask: UInt, dwIfIndex: UInt, dwIfNextHopIPAddr: UInt, dwFlags: UInt): UInt = proc(procs, 208, "rtm.dll", "MgmDeleteGroupMembershipEntry").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hProtocol), dwSourceAddr.toInt(), dwSourceMask.toInt(), dwGroupAddr.toInt(), dwGroupMask.toInt(), dwIfIndex.toInt(), dwIfNextHopIPAddr.toInt(), dwFlags.toInt()).toUInt()

fun MgmDeleteGroupMembershipEntry(hProtocol: CValuesRef<*>?, dwSourceAddr: UInt, dwSourceMask: UInt, dwGroupAddr: UInt, dwGroupMask: UInt, dwIfIndex: UInt, dwIfNextHopIPAddr: UInt, dwFlags: UInt): UInt = memScoped { MgmDeleteGroupMembershipEntry(hProtocol?.getPointer(this), dwSourceAddr, dwSourceMask, dwGroupAddr, dwGroupMask, dwIfIndex, dwIfNextHopIPAddr, dwFlags) }

fun MgmGetMfe(pimm: CPointer<*>?, pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?): UInt = proc(procs, 209, "rtm.dll", "MgmGetMfe").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pimm), address(pdwBufferSize), address(pbBuffer)).toUInt()

fun MgmGetMfe(pimm: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?): UInt = memScoped { MgmGetMfe(pimm?.getPointer(this), pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this)) }

fun MgmGetFirstMfe(pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?, pdwNumEntries: CPointer<*>?): UInt = proc(procs, 210, "rtm.dll", "MgmGetFirstMfe").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pdwBufferSize), address(pbBuffer), address(pdwNumEntries)).toUInt()

fun MgmGetFirstMfe(pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?): UInt = memScoped { MgmGetFirstMfe(pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this), pdwNumEntries?.getPointer(this)) }

fun MgmGetNextMfe(pimmStart: CPointer<*>?, pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?, pdwNumEntries: CPointer<*>?): UInt = proc(procs, 211, "rtm.dll", "MgmGetNextMfe").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pimmStart), address(pdwBufferSize), address(pbBuffer), address(pdwNumEntries)).toUInt()

fun MgmGetNextMfe(pimmStart: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?): UInt = memScoped { MgmGetNextMfe(pimmStart?.getPointer(this), pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this), pdwNumEntries?.getPointer(this)) }

fun MgmGetMfeStats(pimm: CPointer<*>?, pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 212, "rtm.dll", "MgmGetMfeStats").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pimm), address(pdwBufferSize), address(pbBuffer), dwFlags.toInt()).toUInt()

fun MgmGetMfeStats(pimm: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { MgmGetMfeStats(pimm?.getPointer(this), pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this), dwFlags) }

fun MgmGetFirstMfeStats(pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?, pdwNumEntries: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 213, "rtm.dll", "MgmGetFirstMfeStats").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pdwBufferSize), address(pbBuffer), address(pdwNumEntries), dwFlags.toInt()).toUInt()

fun MgmGetFirstMfeStats(pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { MgmGetFirstMfeStats(pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this), pdwNumEntries?.getPointer(this), dwFlags) }

fun MgmGetNextMfeStats(pimmStart: CPointer<*>?, pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?, pdwNumEntries: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 214, "rtm.dll", "MgmGetNextMfeStats").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(pimmStart), address(pdwBufferSize), address(pbBuffer), address(pdwNumEntries), dwFlags.toInt()).toUInt()

fun MgmGetNextMfeStats(pimmStart: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { MgmGetNextMfeStats(pimmStart?.getPointer(this), pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this), pdwNumEntries?.getPointer(this), dwFlags) }

fun MgmGroupEnumerationStart(hProtocol: CPointer<*>?, metEnumType: Int, phEnumHandle: CPointer<*>?): UInt = proc(procs, 215, "rtm.dll", "MgmGroupEnumerationStart").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hProtocol), metEnumType, address(phEnumHandle)).toUInt()

fun MgmGroupEnumerationStart(hProtocol: CValuesRef<*>?, metEnumType: Int, phEnumHandle: CValuesRef<*>?): UInt = memScoped { MgmGroupEnumerationStart(hProtocol?.getPointer(this), metEnumType, phEnumHandle?.getPointer(this)) }

fun MgmGroupEnumerationGetNext(hEnum: CPointer<*>?, pdwBufferSize: CPointer<*>?, pbBuffer: CPointer<*>?, pdwNumEntries: CPointer<*>?): UInt = proc(procs, 216, "rtm.dll", "MgmGroupEnumerationGetNext").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hEnum), address(pdwBufferSize), address(pbBuffer), address(pdwNumEntries)).toUInt()

fun MgmGroupEnumerationGetNext(hEnum: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, pbBuffer: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?): UInt = memScoped { MgmGroupEnumerationGetNext(hEnum?.getPointer(this), pdwBufferSize?.getPointer(this), pbBuffer?.getPointer(this), pdwNumEntries?.getPointer(this)) }

fun MgmGroupEnumerationEnd(hEnum: CPointer<*>?): UInt = proc(procs, 217, "rtm.dll", "MgmGroupEnumerationEnd").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEnum)).toUInt()

fun MgmGroupEnumerationEnd(hEnum: CValuesRef<*>?): UInt = memScoped { MgmGroupEnumerationEnd(hEnum?.getPointer(this)) }

fun RtmConvertNetAddressToIpv6AddressAndLength(pNetAddress: CPointer<*>?, pAddress: CPointer<*>?, pLength: CPointer<*>?, dwAddressSize: UInt): UInt = proc(procs, 218, "rtm.dll", "RtmConvertNetAddressToIpv6AddressAndLength").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pNetAddress), address(pAddress), address(pLength), dwAddressSize.toInt()).toUInt()

fun RtmConvertNetAddressToIpv6AddressAndLength(pNetAddress: CValuesRef<*>?, pAddress: CValuesRef<*>?, pLength: CValuesRef<*>?, dwAddressSize: UInt): UInt = memScoped { RtmConvertNetAddressToIpv6AddressAndLength(pNetAddress?.getPointer(this), pAddress?.getPointer(this), pLength?.getPointer(this), dwAddressSize) }

fun RtmConvertIpv6AddressAndLengthToNetAddress(pNetAddress: CPointer<*>?, Address: CValue<windows.win32.networking.winsock.IN6_ADDR>, dwLength: UInt, dwAddressSize: UInt): UInt = memScoped { proc(procs, 219, "rtm.dll", "RtmConvertIpv6AddressAndLengthToNetAddress").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pNetAddress), byValue(Address.getPointer(this), sizeOf<windows.win32.networking.winsock.IN6_ADDR>()), dwLength.toInt(), dwAddressSize.toInt()).toUInt() }

fun RtmConvertIpv6AddressAndLengthToNetAddress(pNetAddress: CValuesRef<*>?, Address: CValue<windows.win32.networking.winsock.IN6_ADDR>, dwLength: UInt, dwAddressSize: UInt): UInt = memScoped { RtmConvertIpv6AddressAndLengthToNetAddress(pNetAddress?.getPointer(this), Address, dwLength, dwAddressSize) }

fun RtmRegisterEntity(RtmEntityInfo: CPointer<*>?, ExportMethods: CPointer<*>?, EventCallback: CPointer<*>?, ReserveOpaquePointer: Int, RtmRegProfile: CPointer<*>?, RtmRegHandle: CPointer<*>?): UInt = proc(procs, 220, "rtm.dll", "RtmRegisterEntity").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RtmEntityInfo), address(ExportMethods), address(EventCallback), ReserveOpaquePointer, address(RtmRegProfile), address(RtmRegHandle)).toUInt()

fun RtmRegisterEntity(RtmEntityInfo: CValuesRef<*>?, ExportMethods: CValuesRef<*>?, EventCallback: CValuesRef<*>?, ReserveOpaquePointer: Int, RtmRegProfile: CValuesRef<*>?, RtmRegHandle: CValuesRef<*>?): UInt = memScoped { RtmRegisterEntity(RtmEntityInfo?.getPointer(this), ExportMethods?.getPointer(this), EventCallback?.getPointer(this), ReserveOpaquePointer, RtmRegProfile?.getPointer(this), RtmRegHandle?.getPointer(this)) }

fun RtmDeregisterEntity(RtmRegHandle: Long): UInt = proc(procs, 221, "rtm.dll", "RtmDeregisterEntity").toCPointer<CFunction<(Long) -> Int>>()!!(RtmRegHandle).toUInt()

fun RtmGetRegisteredEntities(RtmRegHandle: Long, NumEntities: CPointer<*>?, EntityHandles: CPointer<*>?, EntityInfos: CPointer<*>?): UInt = proc(procs, 222, "rtm.dll", "RtmGetRegisteredEntities").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, address(NumEntities), address(EntityHandles), address(EntityInfos)).toUInt()

fun RtmGetRegisteredEntities(RtmRegHandle: Long, NumEntities: CValuesRef<*>?, EntityHandles: CValuesRef<*>?, EntityInfos: CValuesRef<*>?): UInt = memScoped { RtmGetRegisteredEntities(RtmRegHandle, NumEntities?.getPointer(this), EntityHandles?.getPointer(this), EntityInfos?.getPointer(this)) }

fun RtmReleaseEntities(RtmRegHandle: Long, NumEntities: UInt, EntityHandles: CPointer<*>?): UInt = proc(procs, 223, "rtm.dll", "RtmReleaseEntities").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(RtmRegHandle, NumEntities.toInt(), address(EntityHandles)).toUInt()

fun RtmReleaseEntities(RtmRegHandle: Long, NumEntities: UInt, EntityHandles: CValuesRef<*>?): UInt = memScoped { RtmReleaseEntities(RtmRegHandle, NumEntities, EntityHandles?.getPointer(this)) }

fun RtmLockDestination(RtmRegHandle: Long, DestHandle: Long, Exclusive: Int, LockDest: Int): UInt = proc(procs, 224, "rtm.dll", "RtmLockDestination").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(RtmRegHandle, DestHandle, Exclusive, LockDest).toUInt()

fun RtmGetOpaqueInformationPointer(RtmRegHandle: Long, DestHandle: Long, OpaqueInfoPointer: CPointer<*>?): UInt = proc(procs, 225, "rtm.dll", "RtmGetOpaqueInformationPointer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, DestHandle, address(OpaqueInfoPointer)).toUInt()

fun RtmGetOpaqueInformationPointer(RtmRegHandle: Long, DestHandle: Long, OpaqueInfoPointer: CValuesRef<*>?): UInt = memScoped { RtmGetOpaqueInformationPointer(RtmRegHandle, DestHandle, OpaqueInfoPointer?.getPointer(this)) }

fun RtmGetEntityMethods(RtmRegHandle: Long, EntityHandle: Long, NumMethods: CPointer<*>?, ExptMethods: CPointer<*>?): UInt = proc(procs, 226, "rtm.dll", "RtmGetEntityMethods").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, EntityHandle, address(NumMethods), address(ExptMethods)).toUInt()

fun RtmGetEntityMethods(RtmRegHandle: Long, EntityHandle: Long, NumMethods: CValuesRef<*>?, ExptMethods: CValuesRef<*>?): UInt = memScoped { RtmGetEntityMethods(RtmRegHandle, EntityHandle, NumMethods?.getPointer(this), ExptMethods?.getPointer(this)) }

fun RtmInvokeMethod(RtmRegHandle: Long, EntityHandle: Long, Input: CPointer<*>?, OutputSize: CPointer<*>?, Output: CPointer<*>?): UInt = proc(procs, 227, "rtm.dll", "RtmInvokeMethod").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, EntityHandle, address(Input), address(OutputSize), address(Output)).toUInt()

fun RtmInvokeMethod(RtmRegHandle: Long, EntityHandle: Long, Input: CValuesRef<*>?, OutputSize: CValuesRef<*>?, Output: CValuesRef<*>?): UInt = memScoped { RtmInvokeMethod(RtmRegHandle, EntityHandle, Input?.getPointer(this), OutputSize?.getPointer(this), Output?.getPointer(this)) }

fun RtmBlockMethods(RtmRegHandle: Long, TargetHandle: CPointer<*>?, TargetType: UByte, BlockingFlag: UInt): UInt = proc(procs, 228, "rtm.dll", "RtmBlockMethods").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(RtmRegHandle, address(TargetHandle), TargetType.toInt(), BlockingFlag.toInt()).toUInt()

fun RtmBlockMethods(RtmRegHandle: Long, TargetHandle: CValuesRef<*>?, TargetType: UByte, BlockingFlag: UInt): UInt = memScoped { RtmBlockMethods(RtmRegHandle, TargetHandle?.getPointer(this), TargetType, BlockingFlag) }

fun RtmGetEntityInfo(RtmRegHandle: Long, EntityHandle: Long, EntityInfo: CPointer<*>?): UInt = proc(procs, 229, "rtm.dll", "RtmGetEntityInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, EntityHandle, address(EntityInfo)).toUInt()

fun RtmGetEntityInfo(RtmRegHandle: Long, EntityHandle: Long, EntityInfo: CValuesRef<*>?): UInt = memScoped { RtmGetEntityInfo(RtmRegHandle, EntityHandle, EntityInfo?.getPointer(this)) }

fun RtmGetDestInfo(RtmRegHandle: Long, DestHandle: Long, ProtocolId: UInt, TargetViews: UInt, DestInfo: CPointer<*>?): UInt = proc(procs, 230, "rtm.dll", "RtmGetDestInfo").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, DestHandle, ProtocolId.toInt(), TargetViews.toInt(), address(DestInfo)).toUInt()

fun RtmGetDestInfo(RtmRegHandle: Long, DestHandle: Long, ProtocolId: UInt, TargetViews: UInt, DestInfo: CValuesRef<*>?): UInt = memScoped { RtmGetDestInfo(RtmRegHandle, DestHandle, ProtocolId, TargetViews, DestInfo?.getPointer(this)) }

fun RtmGetRouteInfo(RtmRegHandle: Long, RouteHandle: Long, RouteInfo: CPointer<*>?, DestAddress: CPointer<*>?): UInt = proc(procs, 231, "rtm.dll", "RtmGetRouteInfo").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, RouteHandle, address(RouteInfo), address(DestAddress)).toUInt()

fun RtmGetRouteInfo(RtmRegHandle: Long, RouteHandle: Long, RouteInfo: CValuesRef<*>?, DestAddress: CValuesRef<*>?): UInt = memScoped { RtmGetRouteInfo(RtmRegHandle, RouteHandle, RouteInfo?.getPointer(this), DestAddress?.getPointer(this)) }

fun RtmGetNextHopInfo(RtmRegHandle: Long, NextHopHandle: Long, NextHopInfo: CPointer<*>?): UInt = proc(procs, 232, "rtm.dll", "RtmGetNextHopInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, NextHopHandle, address(NextHopInfo)).toUInt()

fun RtmGetNextHopInfo(RtmRegHandle: Long, NextHopHandle: Long, NextHopInfo: CValuesRef<*>?): UInt = memScoped { RtmGetNextHopInfo(RtmRegHandle, NextHopHandle, NextHopInfo?.getPointer(this)) }

fun RtmReleaseEntityInfo(RtmRegHandle: Long, EntityInfo: CPointer<*>?): UInt = proc(procs, 233, "rtm.dll", "RtmReleaseEntityInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, address(EntityInfo)).toUInt()

fun RtmReleaseEntityInfo(RtmRegHandle: Long, EntityInfo: CValuesRef<*>?): UInt = memScoped { RtmReleaseEntityInfo(RtmRegHandle, EntityInfo?.getPointer(this)) }

fun RtmReleaseDestInfo(RtmRegHandle: Long, DestInfo: CPointer<*>?): UInt = proc(procs, 234, "rtm.dll", "RtmReleaseDestInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, address(DestInfo)).toUInt()

fun RtmReleaseDestInfo(RtmRegHandle: Long, DestInfo: CValuesRef<*>?): UInt = memScoped { RtmReleaseDestInfo(RtmRegHandle, DestInfo?.getPointer(this)) }

fun RtmReleaseRouteInfo(RtmRegHandle: Long, RouteInfo: CPointer<*>?): UInt = proc(procs, 235, "rtm.dll", "RtmReleaseRouteInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, address(RouteInfo)).toUInt()

fun RtmReleaseRouteInfo(RtmRegHandle: Long, RouteInfo: CValuesRef<*>?): UInt = memScoped { RtmReleaseRouteInfo(RtmRegHandle, RouteInfo?.getPointer(this)) }

fun RtmReleaseNextHopInfo(RtmRegHandle: Long, NextHopInfo: CPointer<*>?): UInt = proc(procs, 236, "rtm.dll", "RtmReleaseNextHopInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, address(NextHopInfo)).toUInt()

fun RtmReleaseNextHopInfo(RtmRegHandle: Long, NextHopInfo: CValuesRef<*>?): UInt = memScoped { RtmReleaseNextHopInfo(RtmRegHandle, NextHopInfo?.getPointer(this)) }

fun RtmAddRouteToDest(RtmRegHandle: Long, RouteHandle: CPointer<*>?, DestAddress: CPointer<*>?, RouteInfo: CPointer<*>?, TimeToLive: UInt, RouteListHandle: Long, NotifyType: UInt, NotifyHandle: Long, ChangeFlags: CPointer<*>?): UInt = proc(procs, 237, "rtm.dll", "RtmAddRouteToDest").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(RtmRegHandle, address(RouteHandle), address(DestAddress), address(RouteInfo), TimeToLive.toInt(), RouteListHandle, NotifyType.toInt(), NotifyHandle, address(ChangeFlags)).toUInt()

fun RtmAddRouteToDest(RtmRegHandle: Long, RouteHandle: CValuesRef<*>?, DestAddress: CValuesRef<*>?, RouteInfo: CValuesRef<*>?, TimeToLive: UInt, RouteListHandle: Long, NotifyType: UInt, NotifyHandle: Long, ChangeFlags: CValuesRef<*>?): UInt = memScoped { RtmAddRouteToDest(RtmRegHandle, RouteHandle?.getPointer(this), DestAddress?.getPointer(this), RouteInfo?.getPointer(this), TimeToLive, RouteListHandle, NotifyType, NotifyHandle, ChangeFlags?.getPointer(this)) }

fun RtmDeleteRouteToDest(RtmRegHandle: Long, RouteHandle: Long, ChangeFlags: CPointer<*>?): UInt = proc(procs, 238, "rtm.dll", "RtmDeleteRouteToDest").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, RouteHandle, address(ChangeFlags)).toUInt()

fun RtmDeleteRouteToDest(RtmRegHandle: Long, RouteHandle: Long, ChangeFlags: CValuesRef<*>?): UInt = memScoped { RtmDeleteRouteToDest(RtmRegHandle, RouteHandle, ChangeFlags?.getPointer(this)) }

fun RtmHoldDestination(RtmRegHandle: Long, DestHandle: Long, TargetViews: UInt, HoldTime: UInt): UInt = proc(procs, 239, "rtm.dll", "RtmHoldDestination").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(RtmRegHandle, DestHandle, TargetViews.toInt(), HoldTime.toInt()).toUInt()

fun RtmGetRoutePointer(RtmRegHandle: Long, RouteHandle: Long, RoutePointer: CPointer<*>?): UInt = proc(procs, 240, "rtm.dll", "RtmGetRoutePointer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, RouteHandle, address(RoutePointer)).toUInt()

fun RtmGetRoutePointer(RtmRegHandle: Long, RouteHandle: Long, RoutePointer: CValuesRef<*>?): UInt = memScoped { RtmGetRoutePointer(RtmRegHandle, RouteHandle, RoutePointer?.getPointer(this)) }

fun RtmLockRoute(RtmRegHandle: Long, RouteHandle: Long, Exclusive: Int, LockRoute: Int, RoutePointer: CPointer<*>?): UInt = proc(procs, 241, "rtm.dll", "RtmLockRoute").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, RouteHandle, Exclusive, LockRoute, address(RoutePointer)).toUInt()

fun RtmLockRoute(RtmRegHandle: Long, RouteHandle: Long, Exclusive: Int, LockRoute: Int, RoutePointer: CValuesRef<*>?): UInt = memScoped { RtmLockRoute(RtmRegHandle, RouteHandle, Exclusive, LockRoute, RoutePointer?.getPointer(this)) }

fun RtmUpdateAndUnlockRoute(RtmRegHandle: Long, RouteHandle: Long, TimeToLive: UInt, RouteListHandle: Long, NotifyType: UInt, NotifyHandle: Long, ChangeFlags: CPointer<*>?): UInt = proc(procs, 242, "rtm.dll", "RtmUpdateAndUnlockRoute").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(RtmRegHandle, RouteHandle, TimeToLive.toInt(), RouteListHandle, NotifyType.toInt(), NotifyHandle, address(ChangeFlags)).toUInt()

fun RtmUpdateAndUnlockRoute(RtmRegHandle: Long, RouteHandle: Long, TimeToLive: UInt, RouteListHandle: Long, NotifyType: UInt, NotifyHandle: Long, ChangeFlags: CValuesRef<*>?): UInt = memScoped { RtmUpdateAndUnlockRoute(RtmRegHandle, RouteHandle, TimeToLive, RouteListHandle, NotifyType, NotifyHandle, ChangeFlags?.getPointer(this)) }

fun RtmGetExactMatchDestination(RtmRegHandle: Long, DestAddress: CPointer<*>?, ProtocolId: UInt, TargetViews: UInt, DestInfo: CPointer<*>?): UInt = proc(procs, 243, "rtm.dll", "RtmGetExactMatchDestination").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, address(DestAddress), ProtocolId.toInt(), TargetViews.toInt(), address(DestInfo)).toUInt()

fun RtmGetExactMatchDestination(RtmRegHandle: Long, DestAddress: CValuesRef<*>?, ProtocolId: UInt, TargetViews: UInt, DestInfo: CValuesRef<*>?): UInt = memScoped { RtmGetExactMatchDestination(RtmRegHandle, DestAddress?.getPointer(this), ProtocolId, TargetViews, DestInfo?.getPointer(this)) }

fun RtmGetMostSpecificDestination(RtmRegHandle: Long, DestAddress: CPointer<*>?, ProtocolId: UInt, TargetViews: UInt, DestInfo: CPointer<*>?): UInt = proc(procs, 244, "rtm.dll", "RtmGetMostSpecificDestination").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, address(DestAddress), ProtocolId.toInt(), TargetViews.toInt(), address(DestInfo)).toUInt()

fun RtmGetMostSpecificDestination(RtmRegHandle: Long, DestAddress: CValuesRef<*>?, ProtocolId: UInt, TargetViews: UInt, DestInfo: CValuesRef<*>?): UInt = memScoped { RtmGetMostSpecificDestination(RtmRegHandle, DestAddress?.getPointer(this), ProtocolId, TargetViews, DestInfo?.getPointer(this)) }

fun RtmGetLessSpecificDestination(RtmRegHandle: Long, DestHandle: Long, ProtocolId: UInt, TargetViews: UInt, DestInfo: CPointer<*>?): UInt = proc(procs, 245, "rtm.dll", "RtmGetLessSpecificDestination").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, DestHandle, ProtocolId.toInt(), TargetViews.toInt(), address(DestInfo)).toUInt()

fun RtmGetLessSpecificDestination(RtmRegHandle: Long, DestHandle: Long, ProtocolId: UInt, TargetViews: UInt, DestInfo: CValuesRef<*>?): UInt = memScoped { RtmGetLessSpecificDestination(RtmRegHandle, DestHandle, ProtocolId, TargetViews, DestInfo?.getPointer(this)) }

fun RtmGetExactMatchRoute(RtmRegHandle: Long, DestAddress: CPointer<*>?, MatchingFlags: UInt, RouteInfo: CPointer<*>?, InterfaceIndex: UInt, TargetViews: UInt, RouteHandle: CPointer<*>?): UInt = proc(procs, 246, "rtm.dll", "RtmGetExactMatchRoute").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, address(DestAddress), MatchingFlags.toInt(), address(RouteInfo), InterfaceIndex.toInt(), TargetViews.toInt(), address(RouteHandle)).toUInt()

fun RtmGetExactMatchRoute(RtmRegHandle: Long, DestAddress: CValuesRef<*>?, MatchingFlags: UInt, RouteInfo: CValuesRef<*>?, InterfaceIndex: UInt, TargetViews: UInt, RouteHandle: CValuesRef<*>?): UInt = memScoped { RtmGetExactMatchRoute(RtmRegHandle, DestAddress?.getPointer(this), MatchingFlags, RouteInfo?.getPointer(this), InterfaceIndex, TargetViews, RouteHandle?.getPointer(this)) }

fun RtmIsBestRoute(RtmRegHandle: Long, RouteHandle: Long, BestInViews: CPointer<*>?): UInt = proc(procs, 247, "rtm.dll", "RtmIsBestRoute").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, RouteHandle, address(BestInViews)).toUInt()

fun RtmIsBestRoute(RtmRegHandle: Long, RouteHandle: Long, BestInViews: CValuesRef<*>?): UInt = memScoped { RtmIsBestRoute(RtmRegHandle, RouteHandle, BestInViews?.getPointer(this)) }

fun RtmAddNextHop(RtmRegHandle: Long, NextHopInfo: CPointer<*>?, NextHopHandle: CPointer<*>?, ChangeFlags: CPointer<*>?): UInt = proc(procs, 248, "rtm.dll", "RtmAddNextHop").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, address(NextHopInfo), address(NextHopHandle), address(ChangeFlags)).toUInt()

fun RtmAddNextHop(RtmRegHandle: Long, NextHopInfo: CValuesRef<*>?, NextHopHandle: CValuesRef<*>?, ChangeFlags: CValuesRef<*>?): UInt = memScoped { RtmAddNextHop(RtmRegHandle, NextHopInfo?.getPointer(this), NextHopHandle?.getPointer(this), ChangeFlags?.getPointer(this)) }

fun RtmFindNextHop(RtmRegHandle: Long, NextHopInfo: CPointer<*>?, NextHopHandle: CPointer<*>?, NextHopPointer: CPointer<*>?): UInt = proc(procs, 249, "rtm.dll", "RtmFindNextHop").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, address(NextHopInfo), address(NextHopHandle), address(NextHopPointer)).toUInt()

fun RtmFindNextHop(RtmRegHandle: Long, NextHopInfo: CValuesRef<*>?, NextHopHandle: CValuesRef<*>?, NextHopPointer: CValuesRef<*>?): UInt = memScoped { RtmFindNextHop(RtmRegHandle, NextHopInfo?.getPointer(this), NextHopHandle?.getPointer(this), NextHopPointer?.getPointer(this)) }

fun RtmDeleteNextHop(RtmRegHandle: Long, NextHopHandle: Long, NextHopInfo: CPointer<*>?): UInt = proc(procs, 250, "rtm.dll", "RtmDeleteNextHop").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, NextHopHandle, address(NextHopInfo)).toUInt()

fun RtmDeleteNextHop(RtmRegHandle: Long, NextHopHandle: Long, NextHopInfo: CValuesRef<*>?): UInt = memScoped { RtmDeleteNextHop(RtmRegHandle, NextHopHandle, NextHopInfo?.getPointer(this)) }

fun RtmGetNextHopPointer(RtmRegHandle: Long, NextHopHandle: Long, NextHopPointer: CPointer<*>?): UInt = proc(procs, 251, "rtm.dll", "RtmGetNextHopPointer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, NextHopHandle, address(NextHopPointer)).toUInt()

fun RtmGetNextHopPointer(RtmRegHandle: Long, NextHopHandle: Long, NextHopPointer: CValuesRef<*>?): UInt = memScoped { RtmGetNextHopPointer(RtmRegHandle, NextHopHandle, NextHopPointer?.getPointer(this)) }

fun RtmLockNextHop(RtmRegHandle: Long, NextHopHandle: Long, Exclusive: Int, LockNextHop: Int, NextHopPointer: CPointer<*>?): UInt = proc(procs, 252, "rtm.dll", "RtmLockNextHop").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(RtmRegHandle, NextHopHandle, Exclusive, LockNextHop, address(NextHopPointer)).toUInt()

fun RtmLockNextHop(RtmRegHandle: Long, NextHopHandle: Long, Exclusive: Int, LockNextHop: Int, NextHopPointer: CValuesRef<*>?): UInt = memScoped { RtmLockNextHop(RtmRegHandle, NextHopHandle, Exclusive, LockNextHop, NextHopPointer?.getPointer(this)) }

fun RtmCreateDestEnum(RtmRegHandle: Long, TargetViews: UInt, EnumFlags: UInt, NetAddress: CPointer<*>?, ProtocolId: UInt, RtmEnumHandle: CPointer<*>?): UInt = proc(procs, 253, "rtm.dll", "RtmCreateDestEnum").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(RtmRegHandle, TargetViews.toInt(), EnumFlags.toInt(), address(NetAddress), ProtocolId.toInt(), address(RtmEnumHandle)).toUInt()

fun RtmCreateDestEnum(RtmRegHandle: Long, TargetViews: UInt, EnumFlags: UInt, NetAddress: CValuesRef<*>?, ProtocolId: UInt, RtmEnumHandle: CValuesRef<*>?): UInt = memScoped { RtmCreateDestEnum(RtmRegHandle, TargetViews, EnumFlags, NetAddress?.getPointer(this), ProtocolId, RtmEnumHandle?.getPointer(this)) }

fun RtmGetEnumDests(RtmRegHandle: Long, EnumHandle: Long, NumDests: CPointer<*>?, DestInfos: CPointer<*>?): UInt = proc(procs, 254, "rtm.dll", "RtmGetEnumDests").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, EnumHandle, address(NumDests), address(DestInfos)).toUInt()

fun RtmGetEnumDests(RtmRegHandle: Long, EnumHandle: Long, NumDests: CValuesRef<*>?, DestInfos: CValuesRef<*>?): UInt = memScoped { RtmGetEnumDests(RtmRegHandle, EnumHandle, NumDests?.getPointer(this), DestInfos?.getPointer(this)) }

fun RtmReleaseDests(RtmRegHandle: Long, NumDests: UInt, DestInfos: CPointer<*>?): UInt = proc(procs, 255, "rtm.dll", "RtmReleaseDests").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(RtmRegHandle, NumDests.toInt(), address(DestInfos)).toUInt()

fun RtmReleaseDests(RtmRegHandle: Long, NumDests: UInt, DestInfos: CValuesRef<*>?): UInt = memScoped { RtmReleaseDests(RtmRegHandle, NumDests, DestInfos?.getPointer(this)) }

fun RtmCreateRouteEnum(RtmRegHandle: Long, DestHandle: Long, TargetViews: UInt, EnumFlags: UInt, StartDest: CPointer<*>?, MatchingFlags: UInt, CriteriaRoute: CPointer<*>?, CriteriaInterface: UInt, RtmEnumHandle: CPointer<*>?): UInt = proc(procs, 256, "rtm.dll", "RtmCreateRouteEnum").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(RtmRegHandle, DestHandle, TargetViews.toInt(), EnumFlags.toInt(), address(StartDest), MatchingFlags.toInt(), address(CriteriaRoute), CriteriaInterface.toInt(), address(RtmEnumHandle)).toUInt()

fun RtmCreateRouteEnum(RtmRegHandle: Long, DestHandle: Long, TargetViews: UInt, EnumFlags: UInt, StartDest: CValuesRef<*>?, MatchingFlags: UInt, CriteriaRoute: CValuesRef<*>?, CriteriaInterface: UInt, RtmEnumHandle: CValuesRef<*>?): UInt = memScoped { RtmCreateRouteEnum(RtmRegHandle, DestHandle, TargetViews, EnumFlags, StartDest?.getPointer(this), MatchingFlags, CriteriaRoute?.getPointer(this), CriteriaInterface, RtmEnumHandle?.getPointer(this)) }

fun RtmGetEnumRoutes(RtmRegHandle: Long, EnumHandle: Long, NumRoutes: CPointer<*>?, RouteHandles: CPointer<*>?): UInt = proc(procs, 257, "rtm.dll", "RtmGetEnumRoutes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, EnumHandle, address(NumRoutes), address(RouteHandles)).toUInt()

fun RtmGetEnumRoutes(RtmRegHandle: Long, EnumHandle: Long, NumRoutes: CValuesRef<*>?, RouteHandles: CValuesRef<*>?): UInt = memScoped { RtmGetEnumRoutes(RtmRegHandle, EnumHandle, NumRoutes?.getPointer(this), RouteHandles?.getPointer(this)) }

fun RtmReleaseRoutes(RtmRegHandle: Long, NumRoutes: UInt, RouteHandles: CPointer<*>?): UInt = proc(procs, 258, "rtm.dll", "RtmReleaseRoutes").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(RtmRegHandle, NumRoutes.toInt(), address(RouteHandles)).toUInt()

fun RtmReleaseRoutes(RtmRegHandle: Long, NumRoutes: UInt, RouteHandles: CValuesRef<*>?): UInt = memScoped { RtmReleaseRoutes(RtmRegHandle, NumRoutes, RouteHandles?.getPointer(this)) }

fun RtmCreateNextHopEnum(RtmRegHandle: Long, EnumFlags: UInt, NetAddress: CPointer<*>?, RtmEnumHandle: CPointer<*>?): UInt = proc(procs, 259, "rtm.dll", "RtmCreateNextHopEnum").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(RtmRegHandle, EnumFlags.toInt(), address(NetAddress), address(RtmEnumHandle)).toUInt()

fun RtmCreateNextHopEnum(RtmRegHandle: Long, EnumFlags: UInt, NetAddress: CValuesRef<*>?, RtmEnumHandle: CValuesRef<*>?): UInt = memScoped { RtmCreateNextHopEnum(RtmRegHandle, EnumFlags, NetAddress?.getPointer(this), RtmEnumHandle?.getPointer(this)) }

fun RtmGetEnumNextHops(RtmRegHandle: Long, EnumHandle: Long, NumNextHops: CPointer<*>?, NextHopHandles: CPointer<*>?): UInt = proc(procs, 260, "rtm.dll", "RtmGetEnumNextHops").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, EnumHandle, address(NumNextHops), address(NextHopHandles)).toUInt()

fun RtmGetEnumNextHops(RtmRegHandle: Long, EnumHandle: Long, NumNextHops: CValuesRef<*>?, NextHopHandles: CValuesRef<*>?): UInt = memScoped { RtmGetEnumNextHops(RtmRegHandle, EnumHandle, NumNextHops?.getPointer(this), NextHopHandles?.getPointer(this)) }

fun RtmReleaseNextHops(RtmRegHandle: Long, NumNextHops: UInt, NextHopHandles: CPointer<*>?): UInt = proc(procs, 261, "rtm.dll", "RtmReleaseNextHops").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(RtmRegHandle, NumNextHops.toInt(), address(NextHopHandles)).toUInt()

fun RtmReleaseNextHops(RtmRegHandle: Long, NumNextHops: UInt, NextHopHandles: CValuesRef<*>?): UInt = memScoped { RtmReleaseNextHops(RtmRegHandle, NumNextHops, NextHopHandles?.getPointer(this)) }

fun RtmDeleteEnumHandle(RtmRegHandle: Long, EnumHandle: Long): UInt = proc(procs, 262, "rtm.dll", "RtmDeleteEnumHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, EnumHandle).toUInt()

fun RtmRegisterForChangeNotification(RtmRegHandle: Long, TargetViews: UInt, NotifyFlags: UInt, NotifyContext: CPointer<*>?, NotifyHandle: CPointer<*>?): UInt = proc(procs, 263, "rtm.dll", "RtmRegisterForChangeNotification").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(RtmRegHandle, TargetViews.toInt(), NotifyFlags.toInt(), address(NotifyContext), address(NotifyHandle)).toUInt()

fun RtmRegisterForChangeNotification(RtmRegHandle: Long, TargetViews: UInt, NotifyFlags: UInt, NotifyContext: CValuesRef<*>?, NotifyHandle: CValuesRef<*>?): UInt = memScoped { RtmRegisterForChangeNotification(RtmRegHandle, TargetViews, NotifyFlags, NotifyContext?.getPointer(this), NotifyHandle?.getPointer(this)) }

fun RtmGetChangedDests(RtmRegHandle: Long, NotifyHandle: Long, NumDests: CPointer<*>?, ChangedDests: CPointer<*>?): UInt = proc(procs, 264, "rtm.dll", "RtmGetChangedDests").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, NotifyHandle, address(NumDests), address(ChangedDests)).toUInt()

fun RtmGetChangedDests(RtmRegHandle: Long, NotifyHandle: Long, NumDests: CValuesRef<*>?, ChangedDests: CValuesRef<*>?): UInt = memScoped { RtmGetChangedDests(RtmRegHandle, NotifyHandle, NumDests?.getPointer(this), ChangedDests?.getPointer(this)) }

fun RtmReleaseChangedDests(RtmRegHandle: Long, NotifyHandle: Long, NumDests: UInt, ChangedDests: CPointer<*>?): UInt = proc(procs, 265, "rtm.dll", "RtmReleaseChangedDests").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(RtmRegHandle, NotifyHandle, NumDests.toInt(), address(ChangedDests)).toUInt()

fun RtmReleaseChangedDests(RtmRegHandle: Long, NotifyHandle: Long, NumDests: UInt, ChangedDests: CValuesRef<*>?): UInt = memScoped { RtmReleaseChangedDests(RtmRegHandle, NotifyHandle, NumDests, ChangedDests?.getPointer(this)) }

fun RtmIgnoreChangedDests(RtmRegHandle: Long, NotifyHandle: Long, NumDests: UInt, ChangedDests: CPointer<*>?): UInt = proc(procs, 266, "rtm.dll", "RtmIgnoreChangedDests").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(RtmRegHandle, NotifyHandle, NumDests.toInt(), address(ChangedDests)).toUInt()

fun RtmIgnoreChangedDests(RtmRegHandle: Long, NotifyHandle: Long, NumDests: UInt, ChangedDests: CValuesRef<*>?): UInt = memScoped { RtmIgnoreChangedDests(RtmRegHandle, NotifyHandle, NumDests, ChangedDests?.getPointer(this)) }

fun RtmGetChangeStatus(RtmRegHandle: Long, NotifyHandle: Long, DestHandle: Long, ChangeStatus: CPointer<*>?): UInt = proc(procs, 267, "rtm.dll", "RtmGetChangeStatus").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, NotifyHandle, DestHandle, address(ChangeStatus)).toUInt()

fun RtmGetChangeStatus(RtmRegHandle: Long, NotifyHandle: Long, DestHandle: Long, ChangeStatus: CValuesRef<*>?): UInt = memScoped { RtmGetChangeStatus(RtmRegHandle, NotifyHandle, DestHandle, ChangeStatus?.getPointer(this)) }

fun RtmMarkDestForChangeNotification(RtmRegHandle: Long, NotifyHandle: Long, DestHandle: Long, MarkDest: Int): UInt = proc(procs, 268, "rtm.dll", "RtmMarkDestForChangeNotification").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(RtmRegHandle, NotifyHandle, DestHandle, MarkDest).toUInt()

fun RtmIsMarkedForChangeNotification(RtmRegHandle: Long, NotifyHandle: Long, DestHandle: Long, DestMarked: CPointer<*>?): UInt = proc(procs, 269, "rtm.dll", "RtmIsMarkedForChangeNotification").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, NotifyHandle, DestHandle, address(DestMarked)).toUInt()

fun RtmIsMarkedForChangeNotification(RtmRegHandle: Long, NotifyHandle: Long, DestHandle: Long, DestMarked: CValuesRef<*>?): UInt = memScoped { RtmIsMarkedForChangeNotification(RtmRegHandle, NotifyHandle, DestHandle, DestMarked?.getPointer(this)) }

fun RtmDeregisterFromChangeNotification(RtmRegHandle: Long, NotifyHandle: Long): UInt = proc(procs, 270, "rtm.dll", "RtmDeregisterFromChangeNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, NotifyHandle).toUInt()

fun RtmCreateRouteList(RtmRegHandle: Long, RouteListHandle: CPointer<*>?): UInt = proc(procs, 271, "rtm.dll", "RtmCreateRouteList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, address(RouteListHandle)).toUInt()

fun RtmCreateRouteList(RtmRegHandle: Long, RouteListHandle: CValuesRef<*>?): UInt = memScoped { RtmCreateRouteList(RtmRegHandle, RouteListHandle?.getPointer(this)) }

fun RtmInsertInRouteList(RtmRegHandle: Long, RouteListHandle: Long, NumRoutes: UInt, RouteHandles: CPointer<*>?): UInt = proc(procs, 272, "rtm.dll", "RtmInsertInRouteList").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(RtmRegHandle, RouteListHandle, NumRoutes.toInt(), address(RouteHandles)).toUInt()

fun RtmInsertInRouteList(RtmRegHandle: Long, RouteListHandle: Long, NumRoutes: UInt, RouteHandles: CValuesRef<*>?): UInt = memScoped { RtmInsertInRouteList(RtmRegHandle, RouteListHandle, NumRoutes, RouteHandles?.getPointer(this)) }

fun RtmCreateRouteListEnum(RtmRegHandle: Long, RouteListHandle: Long, RtmEnumHandle: CPointer<*>?): UInt = proc(procs, 273, "rtm.dll", "RtmCreateRouteListEnum").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(RtmRegHandle, RouteListHandle, address(RtmEnumHandle)).toUInt()

fun RtmCreateRouteListEnum(RtmRegHandle: Long, RouteListHandle: Long, RtmEnumHandle: CValuesRef<*>?): UInt = memScoped { RtmCreateRouteListEnum(RtmRegHandle, RouteListHandle, RtmEnumHandle?.getPointer(this)) }

fun RtmGetListEnumRoutes(RtmRegHandle: Long, EnumHandle: Long, NumRoutes: CPointer<*>?, RouteHandles: CPointer<*>?): UInt = proc(procs, 274, "rtm.dll", "RtmGetListEnumRoutes").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(RtmRegHandle, EnumHandle, address(NumRoutes), address(RouteHandles)).toUInt()

fun RtmGetListEnumRoutes(RtmRegHandle: Long, EnumHandle: Long, NumRoutes: CValuesRef<*>?, RouteHandles: CValuesRef<*>?): UInt = memScoped { RtmGetListEnumRoutes(RtmRegHandle, EnumHandle, NumRoutes?.getPointer(this), RouteHandles?.getPointer(this)) }

fun RtmDeleteRouteList(RtmRegHandle: Long, RouteListHandle: Long): UInt = proc(procs, 275, "rtm.dll", "RtmDeleteRouteList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RtmRegHandle, RouteListHandle).toUInt()

fun RtmReferenceHandles(RtmRegHandle: Long, NumHandles: UInt, RtmHandles: CPointer<*>?): UInt = proc(procs, 276, "rtm.dll", "RtmReferenceHandles").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(RtmRegHandle, NumHandles.toInt(), address(RtmHandles)).toUInt()

fun RtmReferenceHandles(RtmRegHandle: Long, NumHandles: UInt, RtmHandles: CValuesRef<*>?): UInt = memScoped { RtmReferenceHandles(RtmRegHandle, NumHandles, RtmHandles?.getPointer(this)) }

class GRE_CONFIG_PARAMS0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwNumPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias HRASCONN = COpaquePointer?

class IKEV2_CONFIG_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var dwNumPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwTunnelConfigParamFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val TunnelConfigParams: IKEV2_TUNNEL_CONFIG_PARAMS4 get() = memberAt(16L)
}

typealias IKEV2_ID_PAYLOAD_TYPE = Int

const val IKEV2_ID_PAYLOAD_TYPE_INVALID: Int = 0

const val IKEV2_ID_PAYLOAD_TYPE_IPV4_ADDR: Int = 1

const val IKEV2_ID_PAYLOAD_TYPE_FQDN: Int = 2

const val IKEV2_ID_PAYLOAD_TYPE_RFC822_ADDR: Int = 3

const val IKEV2_ID_PAYLOAD_TYPE_RESERVED1: Int = 4

const val IKEV2_ID_PAYLOAD_TYPE_ID_IPV6_ADDR: Int = 5

const val IKEV2_ID_PAYLOAD_TYPE_RESERVED2: Int = 6

const val IKEV2_ID_PAYLOAD_TYPE_RESERVED3: Int = 7

const val IKEV2_ID_PAYLOAD_TYPE_RESERVED4: Int = 8

const val IKEV2_ID_PAYLOAD_TYPE_DER_ASN1_DN: Int = 9

const val IKEV2_ID_PAYLOAD_TYPE_DER_ASN1_GN: Int = 10

const val IKEV2_ID_PAYLOAD_TYPE_KEY_ID: Int = 11

const val IKEV2_ID_PAYLOAD_TYPE_MAX: Int = 12

class IKEV2_PROJECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var dwIPv4NegotiationError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszRemoteAddress: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var IPv4SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var dwIPv6NegotiationError: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val bInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(84L)
    val bRemoteInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(92L)
    val bPrefix: CPointer<UByteVar> get() = arrayMemberAt(100L)
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var IPv6SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dwEncryptionMethod: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
}

class IKEV2_PROJECTION_INFO2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var dwIPv4NegotiationError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszRemoteAddress: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var IPv4SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var dwIPv6NegotiationError: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val bInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(84L)
    val bRemoteInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(92L)
    val bPrefix: CPointer<UByteVar> get() = arrayMemberAt(100L)
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var IPv6SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwEmbeddedEAPTypeId: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dwCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dwEncryptionMethod: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
}

class IKEV2_TUNNEL_CONFIG_PARAMS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwIdleTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNetworkBlackoutTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSaDataSizeForRenegotiation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwConfigOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTotalCertificates: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var certificateNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val machineCertificateName: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class IKEV2_TUNNEL_CONFIG_PARAMS3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwIdleTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNetworkBlackoutTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSaDataSizeForRenegotiation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwConfigOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTotalCertificates: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var certificateNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val machineCertificateName: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwTotalEkus: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var certificateEKUs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val machineCertificateHash: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(80L)
}

class IKEV2_TUNNEL_CONFIG_PARAMS4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var dwIdleTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNetworkBlackoutTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSaDataSizeForRenegotiation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwConfigOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTotalCertificates: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var certificateNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val machineCertificateName: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwTotalEkus: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var certificateEKUs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val machineCertificateHash: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(80L)
    var dwMmSaLifeTime: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class L2TP_CONFIG_PARAMS0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwNumPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class L2TP_CONFIG_PARAMS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwNumPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwTunnelConfigParamFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val TunnelConfigParams: L2TP_TUNNEL_CONFIG_PARAMS2 get() = memberAt(16L)
}

class L2TP_TUNNEL_CONFIG_PARAMS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwIdleTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSaDataSizeForRenegotiation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class L2TP_TUNNEL_CONFIG_PARAMS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwIdleTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSaDataSizeForRenegotiation: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMmSaLifeTime: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias MGM_ENUM_TYPES = Int

const val ANY_SOURCE: Int = 0

const val ALL_SOURCES: Int = 1

class MGM_IF_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwIfNextHopAddr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bIGMP: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bIsEnabled: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class MPRAPI_ADMIN_DLL_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var revision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var lpfnMprAdminGetIpAddressForUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpfnMprAdminReleaseIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnMprAdminGetIpv6AddressForUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpfnMprAdminReleaseIpV6AddressForUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpfnRasAdminAcceptNewLink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpfnRasAdminLinkHangupNotification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpfnRasAdminTerminateDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpfnRasAdminAcceptNewConnectionEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpfnRasAdminAcceptEndpointChangeEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpfnRasAdminAcceptReauthenticationEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpfnRasAdminConnectionHangupNotificationEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpfnRASValidatePreAuthenticatedConnectionEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class MPRAPI_OBJECT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var revision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var type: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var size: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias MPRAPI_OBJECT_TYPE = Int

const val MPRAPI_OBJECT_TYPE_RAS_CONNECTION_OBJECT: Int = 1

const val MPRAPI_OBJECT_TYPE_MPR_SERVER_OBJECT: Int = 2

const val MPRAPI_OBJECT_TYPE_MPR_SERVER_SET_CONFIG_OBJECT: Int = 3

const val MPRAPI_OBJECT_TYPE_AUTH_VALIDATION_OBJECT: Int = 4

const val MPRAPI_OBJECT_TYPE_UPDATE_CONNECTION_OBJECT: Int = 5

const val MPRAPI_OBJECT_TYPE_IF_CUSTOM_CONFIG_OBJECT: Int = 6

class MPRAPI_TUNNEL_CONFIG_PARAMS0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    val IkeConfigParams: IKEV2_CONFIG_PARAMS get() = memberAt(0L)
    val PptpConfigParams: PPTP_CONFIG_PARAMS get() = memberAt(120L)
    val L2tpConfigParams: L2TP_CONFIG_PARAMS1 get() = memberAt(128L)
    val SstpConfigParams: SSTP_CONFIG_PARAMS get() = memberAt(176L)
}

class MPRAPI_TUNNEL_CONFIG_PARAMS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    val IkeConfigParams: IKEV2_CONFIG_PARAMS get() = memberAt(0L)
    val PptpConfigParams: PPTP_CONFIG_PARAMS get() = memberAt(120L)
    val L2tpConfigParams: L2TP_CONFIG_PARAMS1 get() = memberAt(128L)
    val SstpConfigParams: SSTP_CONFIG_PARAMS get() = memberAt(176L)
    val GREConfigParams: GRE_CONFIG_PARAMS0 get() = memberAt(216L)
}

class MPR_CERT_EKU(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IsEKUOID: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pwszEKU: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MPR_CREDENTIALSEX_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbCredentialsInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MPR_CREDENTIALSEX_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbCredentialsInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MPR_DEVICE_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(292, 2)

    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(34L)
}

class MPR_DEVICE_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(34L)
    val szLocalPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(292L)
    var szAlternates: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(552L).value
        set(value) {
            memberAt<COpaquePointerVar>(552L).value = value
        }
}

typealias MPR_ET = UInt

const val MPR_ET_None: UInt = 0x0u

const val MPR_ET_Require: UInt = 0x1u

const val MPR_ET_RequireMax: UInt = 0x2u

const val MPR_ET_Optional: UInt = 0x3u

class MPR_FILTER_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var fEnable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class MPR_IFTRANSPORT_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var dwTransportId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hIfTransport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wszIfTransportName: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

class MPR_IF_CUSTOMINFOEX0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val customIkev2Config: ROUTER_IKEv2_IF_CUSTOM_CONFIG0 get() = memberAt(8L)
}

class MPR_IF_CUSTOMINFOEX1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val customIkev2Config: ROUTER_IKEv2_IF_CUSTOM_CONFIG1 get() = memberAt(8L)
}

class MPR_IF_CUSTOMINFOEX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val customIkev2Config: ROUTER_IKEv2_IF_CUSTOM_CONFIG2 get() = memberAt(8L)
}

class MPR_INTERFACE_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
    var fEnabled: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
    var dwIfType: Int
        get() = memberAt<IntVar>(532L).value
        set(value) {
            memberAt<IntVar>(532L).value = value
        }
    var dwConnectionState: Int
        get() = memberAt<IntVar>(536L).value
        set(value) {
            memberAt<IntVar>(536L).value = value
        }
    var fUnReachabilityReasons: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwLastError: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
}

class MPR_INTERFACE_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
    var fEnabled: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
    var dwIfType: Int
        get() = memberAt<IntVar>(532L).value
        set(value) {
            memberAt<IntVar>(532L).value = value
        }
    var dwConnectionState: Int
        get() = memberAt<IntVar>(536L).value
        set(value) {
            memberAt<IntVar>(536L).value = value
        }
    var fUnReachabilityReasons: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwLastError: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
    var lpwsDialoutHoursRestriction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(552L).value
        set(value) {
            memberAt<COpaquePointerVar>(552L).value = value
        }
}

class MPR_INTERFACE_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2496, 8)

    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
    var fEnabled: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
    var dwIfType: Int
        get() = memberAt<IntVar>(532L).value
        set(value) {
            memberAt<IntVar>(532L).value = value
        }
    var dwConnectionState: Int
        get() = memberAt<IntVar>(536L).value
        set(value) {
            memberAt<IntVar>(536L).value = value
        }
    var fUnReachabilityReasons: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwLastError: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
    var dwfOptions: UInt
        get() = memberAt<UIntVar>(548L).value
        set(value) {
            memberAt<UIntVar>(548L).value = value
        }
    val szLocalPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(552L)
    var szAlternates: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(816L).value
        set(value) {
            memberAt<COpaquePointerVar>(816L).value = value
        }
    var ipaddr: UInt
        get() = memberAt<UIntVar>(824L).value
        set(value) {
            memberAt<UIntVar>(824L).value = value
        }
    var ipaddrDns: UInt
        get() = memberAt<UIntVar>(828L).value
        set(value) {
            memberAt<UIntVar>(828L).value = value
        }
    var ipaddrDnsAlt: UInt
        get() = memberAt<UIntVar>(832L).value
        set(value) {
            memberAt<UIntVar>(832L).value = value
        }
    var ipaddrWins: UInt
        get() = memberAt<UIntVar>(836L).value
        set(value) {
            memberAt<UIntVar>(836L).value = value
        }
    var ipaddrWinsAlt: UInt
        get() = memberAt<UIntVar>(840L).value
        set(value) {
            memberAt<UIntVar>(840L).value = value
        }
    var dwfNetProtocols: UInt
        get() = memberAt<UIntVar>(844L).value
        set(value) {
            memberAt<UIntVar>(844L).value = value
        }
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(848L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(882L)
    val szX25PadType: CPointer<UShortVar> get() = arrayMemberAt(1140L)
    val szX25Address: CPointer<UShortVar> get() = arrayMemberAt(1206L)
    val szX25Facilities: CPointer<UShortVar> get() = arrayMemberAt(1608L)
    val szX25UserData: CPointer<UShortVar> get() = arrayMemberAt(2010L)
    var dwChannels: UInt
        get() = memberAt<UIntVar>(2412L).value
        set(value) {
            memberAt<UIntVar>(2412L).value = value
        }
    var dwSubEntries: UInt
        get() = memberAt<UIntVar>(2416L).value
        set(value) {
            memberAt<UIntVar>(2416L).value = value
        }
    var dwDialMode: UInt
        get() = memberAt<UIntVar>(2420L).value
        set(value) {
            memberAt<UIntVar>(2420L).value = value
        }
    var dwDialExtraPercent: UInt
        get() = memberAt<UIntVar>(2424L).value
        set(value) {
            memberAt<UIntVar>(2424L).value = value
        }
    var dwDialExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(2428L).value
        set(value) {
            memberAt<UIntVar>(2428L).value = value
        }
    var dwHangUpExtraPercent: UInt
        get() = memberAt<UIntVar>(2432L).value
        set(value) {
            memberAt<UIntVar>(2432L).value = value
        }
    var dwHangUpExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(2436L).value
        set(value) {
            memberAt<UIntVar>(2436L).value = value
        }
    var dwIdleDisconnectSeconds: UInt
        get() = memberAt<UIntVar>(2440L).value
        set(value) {
            memberAt<UIntVar>(2440L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(2444L).value
        set(value) {
            memberAt<UIntVar>(2444L).value = value
        }
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(2448L).value
        set(value) {
            memberAt<UIntVar>(2448L).value = value
        }
    var dwCustomAuthKey: UInt
        get() = memberAt<UIntVar>(2452L).value
        set(value) {
            memberAt<UIntVar>(2452L).value = value
        }
    var dwCustomAuthDataSize: UInt
        get() = memberAt<UIntVar>(2456L).value
        set(value) {
            memberAt<UIntVar>(2456L).value = value
        }
    var lpbCustomAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2464L).value
        set(value) {
            memberAt<COpaquePointerVar>(2464L).value = value
        }
    val guidId: GUID get() = memberAt(2472L)
    var dwVpnStrategy: UInt
        get() = memberAt<UIntVar>(2488L).value
        set(value) {
            memberAt<UIntVar>(2488L).value = value
        }
}

class MPR_INTERFACE_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2536, 8)

    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(520L).value
        set(value) {
            memberAt<COpaquePointerVar>(520L).value = value
        }
    var fEnabled: Int
        get() = memberAt<IntVar>(528L).value
        set(value) {
            memberAt<IntVar>(528L).value = value
        }
    var dwIfType: Int
        get() = memberAt<IntVar>(532L).value
        set(value) {
            memberAt<IntVar>(532L).value = value
        }
    var dwConnectionState: Int
        get() = memberAt<IntVar>(536L).value
        set(value) {
            memberAt<IntVar>(536L).value = value
        }
    var fUnReachabilityReasons: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var dwLastError: UInt
        get() = memberAt<UIntVar>(544L).value
        set(value) {
            memberAt<UIntVar>(544L).value = value
        }
    var dwfOptions: UInt
        get() = memberAt<UIntVar>(548L).value
        set(value) {
            memberAt<UIntVar>(548L).value = value
        }
    val szLocalPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(552L)
    var szAlternates: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(816L).value
        set(value) {
            memberAt<COpaquePointerVar>(816L).value = value
        }
    var ipaddr: UInt
        get() = memberAt<UIntVar>(824L).value
        set(value) {
            memberAt<UIntVar>(824L).value = value
        }
    var ipaddrDns: UInt
        get() = memberAt<UIntVar>(828L).value
        set(value) {
            memberAt<UIntVar>(828L).value = value
        }
    var ipaddrDnsAlt: UInt
        get() = memberAt<UIntVar>(832L).value
        set(value) {
            memberAt<UIntVar>(832L).value = value
        }
    var ipaddrWins: UInt
        get() = memberAt<UIntVar>(836L).value
        set(value) {
            memberAt<UIntVar>(836L).value = value
        }
    var ipaddrWinsAlt: UInt
        get() = memberAt<UIntVar>(840L).value
        set(value) {
            memberAt<UIntVar>(840L).value = value
        }
    var dwfNetProtocols: UInt
        get() = memberAt<UIntVar>(844L).value
        set(value) {
            memberAt<UIntVar>(844L).value = value
        }
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(848L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(882L)
    val szX25PadType: CPointer<UShortVar> get() = arrayMemberAt(1140L)
    val szX25Address: CPointer<UShortVar> get() = arrayMemberAt(1206L)
    val szX25Facilities: CPointer<UShortVar> get() = arrayMemberAt(1608L)
    val szX25UserData: CPointer<UShortVar> get() = arrayMemberAt(2010L)
    var dwChannels: UInt
        get() = memberAt<UIntVar>(2412L).value
        set(value) {
            memberAt<UIntVar>(2412L).value = value
        }
    var dwSubEntries: UInt
        get() = memberAt<UIntVar>(2416L).value
        set(value) {
            memberAt<UIntVar>(2416L).value = value
        }
    var dwDialMode: UInt
        get() = memberAt<UIntVar>(2420L).value
        set(value) {
            memberAt<UIntVar>(2420L).value = value
        }
    var dwDialExtraPercent: UInt
        get() = memberAt<UIntVar>(2424L).value
        set(value) {
            memberAt<UIntVar>(2424L).value = value
        }
    var dwDialExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(2428L).value
        set(value) {
            memberAt<UIntVar>(2428L).value = value
        }
    var dwHangUpExtraPercent: UInt
        get() = memberAt<UIntVar>(2432L).value
        set(value) {
            memberAt<UIntVar>(2432L).value = value
        }
    var dwHangUpExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(2436L).value
        set(value) {
            memberAt<UIntVar>(2436L).value = value
        }
    var dwIdleDisconnectSeconds: UInt
        get() = memberAt<UIntVar>(2440L).value
        set(value) {
            memberAt<UIntVar>(2440L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(2444L).value
        set(value) {
            memberAt<UIntVar>(2444L).value = value
        }
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(2448L).value
        set(value) {
            memberAt<UIntVar>(2448L).value = value
        }
    var dwCustomAuthKey: UInt
        get() = memberAt<UIntVar>(2452L).value
        set(value) {
            memberAt<UIntVar>(2452L).value = value
        }
    var dwCustomAuthDataSize: UInt
        get() = memberAt<UIntVar>(2456L).value
        set(value) {
            memberAt<UIntVar>(2456L).value = value
        }
    var lpbCustomAuthData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2464L).value
        set(value) {
            memberAt<COpaquePointerVar>(2464L).value = value
        }
    val guidId: GUID get() = memberAt(2472L)
    var dwVpnStrategy: UInt
        get() = memberAt<UIntVar>(2488L).value
        set(value) {
            memberAt<UIntVar>(2488L).value = value
        }
    var AddressCount: UInt
        get() = memberAt<UIntVar>(2492L).value
        set(value) {
            memberAt<UIntVar>(2492L).value = value
        }
    val ipv6addrDns: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(2496L)
    val ipv6addrDnsAlt: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(2512L)
    var ipv6addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2528L).value
        set(value) {
            memberAt<COpaquePointerVar>(2528L).value = value
        }
}

typealias MPR_INTERFACE_DIAL_MODE = UInt

const val MPRDM_DialFirst: UInt = 0x0u

const val MPRDM_DialAll: UInt = 0x1u

const val MPRDM_DialAsNeeded: UInt = 0x2u

class MPR_IPINIP_INTERFACE_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    val wszFriendlyName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Guid: GUID get() = memberAt(516L)
}

class MPR_SERVER_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var fLanOnlyMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwUpTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwTotalPorts: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwPortsInUse: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MPR_SERVER_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwNumPptpPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPptpPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNumL2tpPorts: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwL2tpPortFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MPR_SERVER_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwNumPptpPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPptpPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNumL2tpPorts: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwL2tpPortFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwNumSstpPorts: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwSstpPortFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class MPR_SERVER_EX0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var fLanOnlyMode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUpTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTotalPorts: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPortsInUse: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val ConfigParams: MPRAPI_TUNNEL_CONFIG_PARAMS0 get() = memberAt(24L)
}

class MPR_SERVER_EX1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(248, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var fLanOnlyMode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUpTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwTotalPorts: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPortsInUse: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val ConfigParams: MPRAPI_TUNNEL_CONFIG_PARAMS1 get() = memberAt(24L)
}

class MPR_SERVER_SET_CONFIG_EX0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var setConfigForProtocols: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ConfigParams: MPRAPI_TUNNEL_CONFIG_PARAMS0 get() = memberAt(8L)
}

class MPR_SERVER_SET_CONFIG_EX1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var setConfigForProtocols: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ConfigParams: MPRAPI_TUNNEL_CONFIG_PARAMS1 get() = memberAt(8L)
}

class MPR_TRANSPORT_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var dwTransportId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hTransport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wszTransportName: CPointer<UShortVar> get() = arrayMemberAt(16L)
}

class MPR_VPN_TRAFFIC_SELECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var protocolId: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var portStart: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var portEnd: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var tsPayloadId: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val addrStart: VPN_TS_IP_ADDRESS get() = memberAt(12L)
    val addrEnd: VPN_TS_IP_ADDRESS get() = memberAt(32L)
}

class MPR_VPN_TRAFFIC_SELECTORS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var numTsi: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var numTsr: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var tsI: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var tsR: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias MPR_VPN_TS_TYPE = Int

const val MPR_VPN_TS_IPv4_ADDR_RANGE: Int = 7

const val MPR_VPN_TS_IPv6_ADDR_RANGE: Int = 8

typealias MPR_VS = UInt

const val MPR_VS_Default: UInt = 0x0u

const val MPR_VS_PptpOnly: UInt = 0x1u

const val MPR_VS_PptpFirst: UInt = 0x2u

const val MPR_VS_L2tpOnly: UInt = 0x3u

const val MPR_VS_L2tpFirst: UInt = 0x4u

class PPP_ATCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class PPP_CCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemoteOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PPP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 4)

    val nbf: PPP_NBFCP_INFO get() = memberAt(0L)
    val ip: PPP_IPCP_INFO get() = memberAt(40L)
    val ipx: PPP_IPXCP_INFO get() = memberAt(108L)
    val at: PPP_ATCP_INFO get() = memberAt(160L)
}

class PPP_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(304, 4)

    val nbf: PPP_NBFCP_INFO get() = memberAt(0L)
    val ip: PPP_IPCP_INFO2 get() = memberAt(40L)
    val ipx: PPP_IPXCP_INFO get() = memberAt(116L)
    val at: PPP_ATCP_INFO get() = memberAt(168L)
    val ccp: PPP_CCP_INFO get() = memberAt(240L)
    val lcp: PPP_LCP_INFO get() = memberAt(260L)
}

class PPP_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(228, 4)

    val nbf: PPP_NBFCP_INFO get() = memberAt(0L)
    val ip: PPP_IPCP_INFO2 get() = memberAt(40L)
    val ipv6: PPP_IPV6_CP_INFO get() = memberAt(116L)
    val ccp: PPP_CCP_INFO get() = memberAt(164L)
    val lcp: PPP_LCP_INFO get() = memberAt(184L)
}

class PPP_IPCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszRemoteAddress: CPointer<UShortVar> get() = arrayMemberAt(36L)
}

class PPP_IPCP_INFO2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszRemoteAddress: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var dwOptions: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwRemoteOptions: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class PPP_IPV6_CP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val bInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val bRemoteInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var dwOptions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRemoteOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val bPrefix: CPointer<UByteVar> get() = arrayMemberAt(36L)
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class PPP_IPXCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

typealias PPP_LCP = UInt

const val PPP_LCP_PAP: UInt = 0xc023u

const val PPP_LCP_CHAP: UInt = 0xc223u

const val PPP_LCP_EAP: UInt = 0xc227u

const val PPP_LCP_SPAP: UInt = 0xc027u

class PPP_LCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAuthenticationData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwRemoteAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwRemoteAuthenticationData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwTerminateReason: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwRemoteTerminateReason: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwRemoteOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwRemoteEapTypeId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias PPP_LCP_INFO_AUTH_DATA = UInt

const val PPP_LCP_CHAP_MD5: UInt = 0x5u

const val PPP_LCP_CHAP_MS: UInt = 0x80u

const val PPP_LCP_CHAP_MSV2: UInt = 0x81u

class PPP_NBFCP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var dwError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszWksta: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class PPP_PROJECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var dwIPv4NegotiationError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszRemoteAddress: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var dwIPv4Options: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwIPv4RemoteOptions: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var IPv4SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var dwIPv6NegotiationError: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val bInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(92L)
    val bRemoteInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(100L)
    val bPrefix: CPointer<UByteVar> get() = arrayMemberAt(108L)
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var IPv6SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var dwLcpError: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dwAuthenticationData: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dwRemoteAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var dwRemoteAuthenticationData: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var dwLcpTerminateReason: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var dwLcpRemoteTerminateReason: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var dwLcpOptions: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var dwLcpRemoteOptions: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var dwRemoteEapTypeId: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var dwCcpError: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var dwCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var dwCcpOptions: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var dwRemoteCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var dwCcpRemoteOptions: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
}

class PPP_PROJECTION_INFO2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var dwIPv4NegotiationError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszAddress: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wszRemoteAddress: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var dwIPv4Options: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwIPv4RemoteOptions: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var IPv4SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var dwIPv6NegotiationError: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val bInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(92L)
    val bRemoteInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(100L)
    val bPrefix: CPointer<UByteVar> get() = arrayMemberAt(108L)
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var IPv6SubInterfaceIndex: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var dwLcpError: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dwAuthenticationData: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dwRemoteAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var dwRemoteAuthenticationData: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var dwLcpTerminateReason: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var dwLcpRemoteTerminateReason: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var dwLcpOptions: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var dwLcpRemoteOptions: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var dwEmbeddedEAPTypeId: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var dwRemoteEapTypeId: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var dwCcpError: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var dwCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var dwCcpOptions: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var dwRemoteCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var dwCcpRemoteOptions: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
}

class PPTP_CONFIG_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwNumPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PROJECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(192, 8)

        val PppProjectionInfo: PPP_PROJECTION_INFO get() = memberAt(0L)
        val Ikev2ProjectionInfo: IKEV2_PROJECTION_INFO get() = memberAt(0L)
    }

    var projectionInfoType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class PROJECTION_INFO2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(200, 8)

        val PppProjectionInfo: PPP_PROJECTION_INFO2 get() = memberAt(0L)
        val Ikev2ProjectionInfo: IKEV2_PROJECTION_INFO2 get() = memberAt(0L)
    }

    var projectionInfoType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class RASADPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var xDlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDlg: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class RASAMBA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szNetBiosError: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var bLana: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
}

class RASAMBW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szNetBiosError: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var bLana: UByte
        get() = memberAt<UByteVar>(42L).value
        set(value) {
            memberAt<UByteVar>(42L).value = value
        }
}

typealias RASAPIVERSION = Int

const val RASAPIVERSION_500: Int = 1

const val RASAPIVERSION_501: Int = 2

const val RASAPIVERSION_600: Int = 3

const val RASAPIVERSION_601: Int = 4

class RASAUTODIALENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 4)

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
    var dwDialingLocation: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szEntry: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class RASAUTODIALENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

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
    var dwDialingLocation: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szEntry: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class RASCOMMSETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bParity: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bStop: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bByteSize: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bAlign: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

class RASCONNA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(724, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hrasconn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    val szEntryName: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val szDeviceType: CPointer<ByteVar> get() = arrayMemberAt(269L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(286L)
    val szPhonebook: CPointer<ByteVar> get() = arrayMemberAt(415L)
    var dwSubEntry: UInt
        get() = memberAt<UIntVar>(676L).value
        set(value) {
            memberAt<UIntVar>(676L).value = value
        }
    val guidEntry: GUID get() = memberAt(680L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(696L).value
        set(value) {
            memberAt<UIntVar>(696L).value = value
        }
    val luid: platform.windows.LUID get() = memberAt(700L)
    val guidCorrelationId: GUID get() = memberAt(708L)
}

typealias RASCONNSTATE = Int

const val RASCS_OpenPort: Int = 0

const val RASCS_PortOpened: Int = 1

const val RASCS_ConnectDevice: Int = 2

const val RASCS_DeviceConnected: Int = 3

const val RASCS_AllDevicesConnected: Int = 4

const val RASCS_Authenticate: Int = 5

const val RASCS_AuthNotify: Int = 6

const val RASCS_AuthRetry: Int = 7

const val RASCS_AuthCallback: Int = 8

const val RASCS_AuthChangePassword: Int = 9

const val RASCS_AuthProject: Int = 10

const val RASCS_AuthLinkSpeed: Int = 11

const val RASCS_AuthAck: Int = 12

const val RASCS_ReAuthenticate: Int = 13

const val RASCS_Authenticated: Int = 14

const val RASCS_PrepareForCallback: Int = 15

const val RASCS_WaitForModemReset: Int = 16

const val RASCS_WaitForCallback: Int = 17

const val RASCS_Projected: Int = 18

const val RASCS_StartAuthentication: Int = 19

const val RASCS_CallbackComplete: Int = 20

const val RASCS_LogonNetwork: Int = 21

const val RASCS_SubEntryConnected: Int = 22

const val RASCS_SubEntryDisconnected: Int = 23

const val RASCS_ApplySettings: Int = 24

const val RASCS_Interactive: Int = 4096

const val RASCS_RetryAuthentication: Int = 4097

const val RASCS_CallbackSetByCaller: Int = 4098

const val RASCS_PasswordExpired: Int = 4099

const val RASCS_InvokeEapUI: Int = 4100

const val RASCS_Connected: Int = 8192

const val RASCS_Disconnected: Int = 8193

class RASCONNSTATUSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(332, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rasconnstate: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szDeviceType: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(29L)
    val szPhoneNumber: CPointer<ByteVar> get() = arrayMemberAt(158L)
    val localEndPoint: RASTUNNELENDPOINT get() = memberAt(288L)
    val remoteEndPoint: RASTUNNELENDPOINT get() = memberAt(308L)
    var rasconnsubstate: Int
        get() = memberAt<IntVar>(328L).value
        set(value) {
            memberAt<IntVar>(328L).value = value
        }
}

class RASCONNSTATUSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(608, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rasconnstate: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(46L)
    val szPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(304L)
    val localEndPoint: RASTUNNELENDPOINT get() = memberAt(564L)
    val remoteEndPoint: RASTUNNELENDPOINT get() = memberAt(584L)
    var rasconnsubstate: Int
        get() = memberAt<IntVar>(604L).value
        set(value) {
            memberAt<IntVar>(604L).value = value
        }
}

typealias RASCONNSUBSTATE = Int

const val RASCSS_None: Int = 0

const val RASCSS_Dormant: Int = 1

const val RASCSS_Reconnecting: Int = 2

const val RASCSS_Reconnected: Int = 8192

class RASCONNW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1388, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hrasconn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    val szEntryName: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(526L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(560L)
    val szPhonebook: CPointer<UShortVar> get() = arrayMemberAt(818L)
    var dwSubEntry: UInt
        get() = memberAt<UIntVar>(1340L).value
        set(value) {
            memberAt<UIntVar>(1340L).value = value
        }
    val guidEntry: GUID get() = memberAt(1344L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(1360L).value
        set(value) {
            memberAt<UIntVar>(1360L).value = value
        }
    val luid: platform.windows.LUID get() = memberAt(1364L)
    val guidCorrelationId: GUID get() = memberAt(1372L)
}

class RASCREDENTIALSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(540, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szUserName: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val szPassword: CPointer<ByteVar> get() = arrayMemberAt(265L)
    val szDomain: CPointer<ByteVar> get() = arrayMemberAt(522L)
}

class RASCREDENTIALSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1068, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szUserName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val szPassword: CPointer<UShortVar> get() = arrayMemberAt(522L)
    val szDomain: CPointer<UShortVar> get() = arrayMemberAt(1036L)
}

class RASCTRYINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCountryID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNextCountryID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCountryCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwCountryNameOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class RASCUSTOMSCRIPTEXTENSIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnRasSetCommSettings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class RASDEVINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDeviceType: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(21L)
}

class RASDEVINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(38L)
}

class RASDEVSPECIFICINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbDevSpecificInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class RASDIALDLG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var xDlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDlg: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwSubEntry: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var reserved2: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class RASDIALEXTENSIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwfOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var reserved1: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val RasEapInfo: RASEAPINFO get() = memberAt(32L)
    var fSkipPppAuth: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    val RasDevSpecificInfo: RASDEVSPECIFICINFO get() = memberAt(48L)
}

class RASDIALPARAMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1076, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szEntryName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val szPhoneNumber: CPointer<ByteVar> get() = arrayMemberAt(261L)
    val szCallbackNumber: CPointer<ByteVar> get() = arrayMemberAt(390L)
    val szUserName: CPointer<ByteVar> get() = arrayMemberAt(519L)
    val szPassword: CPointer<ByteVar> get() = arrayMemberAt(776L)
    val szDomain: CPointer<ByteVar> get() = arrayMemberAt(1033L)
    var dwSubEntry: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    var dwCallbackId: ULong
        get() = memberAt<ULongVar>(1056L).value
        set(value) {
            memberAt<ULongVar>(1056L).value = value
        }
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(1064L).value
        set(value) {
            memberAt<UIntVar>(1064L).value = value
        }
    var szEncPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1068L).value
        set(value) {
            memberAt<COpaquePointerVar>(1068L).value = value
        }
}

class RASDIALPARAMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2120, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szEntryName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val szPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(518L)
    val szCallbackNumber: CPointer<UShortVar> get() = arrayMemberAt(776L)
    val szUserName: CPointer<UShortVar> get() = arrayMemberAt(1034L)
    val szPassword: CPointer<UShortVar> get() = arrayMemberAt(1548L)
    val szDomain: CPointer<UShortVar> get() = arrayMemberAt(2062L)
    var dwSubEntry: UInt
        get() = memberAt<UIntVar>(2096L).value
        set(value) {
            memberAt<UIntVar>(2096L).value = value
        }
    var dwCallbackId: ULong
        get() = memberAt<ULongVar>(2100L).value
        set(value) {
            memberAt<ULongVar>(2100L).value = value
        }
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(2108L).value
        set(value) {
            memberAt<UIntVar>(2108L).value = value
        }
    var szEncPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2112L).value
        set(value) {
            memberAt<COpaquePointerVar>(2112L).value = value
        }
}

class RASEAPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSizeofEapInfo: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbEapInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class RASEAPUSERIDENTITYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    val szUserName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var dwSizeofEapInfo: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    val pbEapInfo: CPointer<UByteVar> get() = arrayMemberAt(264L)
}

class RASEAPUSERIDENTITYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    val szUserName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwSizeofEapInfo: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    val pbEapInfo: CPointer<UByteVar> get() = arrayMemberAt(520L)
}

class RASENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3480, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwfOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCountryID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCountryCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val szAreaCode: CPointer<ByteVar> get() = arrayMemberAt(16L)
    val szLocalPhoneNumber: CPointer<ByteVar> get() = arrayMemberAt(27L)
    var dwAlternateOffset: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    val ipaddr: RASIPADDR get() = memberAt(160L)
    val ipaddrDns: RASIPADDR get() = memberAt(164L)
    val ipaddrDnsAlt: RASIPADDR get() = memberAt(168L)
    val ipaddrWins: RASIPADDR get() = memberAt(172L)
    val ipaddrWinsAlt: RASIPADDR get() = memberAt(176L)
    var dwFrameSize: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var dwfNetProtocols: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var dwFramingProtocol: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    val szScript: CPointer<ByteVar> get() = arrayMemberAt(192L)
    val szAutodialDll: CPointer<ByteVar> get() = arrayMemberAt(452L)
    val szAutodialFunc: CPointer<ByteVar> get() = arrayMemberAt(712L)
    val szDeviceType: CPointer<ByteVar> get() = arrayMemberAt(972L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(989L)
    val szX25PadType: CPointer<ByteVar> get() = arrayMemberAt(1118L)
    val szX25Address: CPointer<ByteVar> get() = arrayMemberAt(1151L)
    val szX25Facilities: CPointer<ByteVar> get() = arrayMemberAt(1352L)
    val szX25UserData: CPointer<ByteVar> get() = arrayMemberAt(1553L)
    var dwChannels: UInt
        get() = memberAt<UIntVar>(1756L).value
        set(value) {
            memberAt<UIntVar>(1756L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(1760L).value
        set(value) {
            memberAt<UIntVar>(1760L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(1764L).value
        set(value) {
            memberAt<UIntVar>(1764L).value = value
        }
    var dwSubEntries: UInt
        get() = memberAt<UIntVar>(1768L).value
        set(value) {
            memberAt<UIntVar>(1768L).value = value
        }
    var dwDialMode: UInt
        get() = memberAt<UIntVar>(1772L).value
        set(value) {
            memberAt<UIntVar>(1772L).value = value
        }
    var dwDialExtraPercent: UInt
        get() = memberAt<UIntVar>(1776L).value
        set(value) {
            memberAt<UIntVar>(1776L).value = value
        }
    var dwDialExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(1780L).value
        set(value) {
            memberAt<UIntVar>(1780L).value = value
        }
    var dwHangUpExtraPercent: UInt
        get() = memberAt<UIntVar>(1784L).value
        set(value) {
            memberAt<UIntVar>(1784L).value = value
        }
    var dwHangUpExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(1788L).value
        set(value) {
            memberAt<UIntVar>(1788L).value = value
        }
    var dwIdleDisconnectSeconds: UInt
        get() = memberAt<UIntVar>(1792L).value
        set(value) {
            memberAt<UIntVar>(1792L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(1796L).value
        set(value) {
            memberAt<UIntVar>(1796L).value = value
        }
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(1800L).value
        set(value) {
            memberAt<UIntVar>(1800L).value = value
        }
    var dwCustomAuthKey: UInt
        get() = memberAt<UIntVar>(1804L).value
        set(value) {
            memberAt<UIntVar>(1804L).value = value
        }
    val guidId: GUID get() = memberAt(1808L)
    val szCustomDialDll: CPointer<ByteVar> get() = arrayMemberAt(1824L)
    var dwVpnStrategy: UInt
        get() = memberAt<UIntVar>(2084L).value
        set(value) {
            memberAt<UIntVar>(2084L).value = value
        }
    var dwfOptions2: UInt
        get() = memberAt<UIntVar>(2088L).value
        set(value) {
            memberAt<UIntVar>(2088L).value = value
        }
    var dwfOptions3: UInt
        get() = memberAt<UIntVar>(2092L).value
        set(value) {
            memberAt<UIntVar>(2092L).value = value
        }
    val szDnsSuffix: CPointer<ByteVar> get() = arrayMemberAt(2096L)
    var dwTcpWindowSize: UInt
        get() = memberAt<UIntVar>(2352L).value
        set(value) {
            memberAt<UIntVar>(2352L).value = value
        }
    val szPrerequisitePbk: CPointer<ByteVar> get() = arrayMemberAt(2356L)
    val szPrerequisiteEntry: CPointer<ByteVar> get() = arrayMemberAt(2616L)
    var dwRedialCount: UInt
        get() = memberAt<UIntVar>(2876L).value
        set(value) {
            memberAt<UIntVar>(2876L).value = value
        }
    var dwRedialPause: UInt
        get() = memberAt<UIntVar>(2880L).value
        set(value) {
            memberAt<UIntVar>(2880L).value = value
        }
    val ipv6addrDns: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(2884L)
    val ipv6addrDnsAlt: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(2900L)
    var dwIPv4InterfaceMetric: UInt
        get() = memberAt<UIntVar>(2916L).value
        set(value) {
            memberAt<UIntVar>(2916L).value = value
        }
    var dwIPv6InterfaceMetric: UInt
        get() = memberAt<UIntVar>(2920L).value
        set(value) {
            memberAt<UIntVar>(2920L).value = value
        }
    val ipv6addr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(2924L)
    var dwIPv6PrefixLength: UInt
        get() = memberAt<UIntVar>(2940L).value
        set(value) {
            memberAt<UIntVar>(2940L).value = value
        }
    var dwNetworkOutageTime: UInt
        get() = memberAt<UIntVar>(2944L).value
        set(value) {
            memberAt<UIntVar>(2944L).value = value
        }
    val szIDi: CPointer<ByteVar> get() = arrayMemberAt(2948L)
    val szIDr: CPointer<ByteVar> get() = arrayMemberAt(3205L)
    var fIsImsConfig: Int
        get() = memberAt<IntVar>(3464L).value
        set(value) {
            memberAt<IntVar>(3464L).value = value
        }
    var IdiType: Int
        get() = memberAt<IntVar>(3468L).value
        set(value) {
            memberAt<IntVar>(3468L).value = value
        }
    var IdrType: Int
        get() = memberAt<IntVar>(3472L).value
        set(value) {
            memberAt<IntVar>(3472L).value = value
        }
    var fDisableIKEv2Fragmentation: Int
        get() = memberAt<IntVar>(3476L).value
        set(value) {
            memberAt<IntVar>(3476L).value = value
        }
}

class RASENTRYDLGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(304, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var xDlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDlg: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val szEntry: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var dwError: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(288L).value
        set(value) {
            memberAt<ULongVar>(288L).value = value
        }
    var reserved2: ULong
        get() = memberAt<ULongVar>(296L).value
        set(value) {
            memberAt<ULongVar>(296L).value = value
        }
}

class RASENTRYDLGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var xDlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDlg: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val szEntry: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var dwError: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(544L).value
        set(value) {
            memberAt<ULongVar>(544L).value = value
        }
    var reserved2: ULong
        get() = memberAt<ULongVar>(552L).value
        set(value) {
            memberAt<ULongVar>(552L).value = value
        }
}

class RASENTRYNAMEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szEntryName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    val szPhonebookPath: CPointer<ByteVar> get() = arrayMemberAt(268L)
}

class RASENTRYNAMEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szEntryName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(520L).value
        set(value) {
            memberAt<UIntVar>(520L).value = value
        }
    val szPhonebookPath: CPointer<UShortVar> get() = arrayMemberAt(524L)
}

class RASENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6724, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwfOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCountryID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCountryCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val szAreaCode: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val szLocalPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(38L)
    var dwAlternateOffset: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
    val ipaddr: RASIPADDR get() = memberAt(300L)
    val ipaddrDns: RASIPADDR get() = memberAt(304L)
    val ipaddrDnsAlt: RASIPADDR get() = memberAt(308L)
    val ipaddrWins: RASIPADDR get() = memberAt(312L)
    val ipaddrWinsAlt: RASIPADDR get() = memberAt(316L)
    var dwFrameSize: UInt
        get() = memberAt<UIntVar>(320L).value
        set(value) {
            memberAt<UIntVar>(320L).value = value
        }
    var dwfNetProtocols: UInt
        get() = memberAt<UIntVar>(324L).value
        set(value) {
            memberAt<UIntVar>(324L).value = value
        }
    var dwFramingProtocol: UInt
        get() = memberAt<UIntVar>(328L).value
        set(value) {
            memberAt<UIntVar>(328L).value = value
        }
    val szScript: CPointer<UShortVar> get() = arrayMemberAt(332L)
    val szAutodialDll: CPointer<UShortVar> get() = arrayMemberAt(852L)
    val szAutodialFunc: CPointer<UShortVar> get() = arrayMemberAt(1372L)
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(1892L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(1926L)
    val szX25PadType: CPointer<UShortVar> get() = arrayMemberAt(2184L)
    val szX25Address: CPointer<UShortVar> get() = arrayMemberAt(2250L)
    val szX25Facilities: CPointer<UShortVar> get() = arrayMemberAt(2652L)
    val szX25UserData: CPointer<UShortVar> get() = arrayMemberAt(3054L)
    var dwChannels: UInt
        get() = memberAt<UIntVar>(3456L).value
        set(value) {
            memberAt<UIntVar>(3456L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(3460L).value
        set(value) {
            memberAt<UIntVar>(3460L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(3464L).value
        set(value) {
            memberAt<UIntVar>(3464L).value = value
        }
    var dwSubEntries: UInt
        get() = memberAt<UIntVar>(3468L).value
        set(value) {
            memberAt<UIntVar>(3468L).value = value
        }
    var dwDialMode: UInt
        get() = memberAt<UIntVar>(3472L).value
        set(value) {
            memberAt<UIntVar>(3472L).value = value
        }
    var dwDialExtraPercent: UInt
        get() = memberAt<UIntVar>(3476L).value
        set(value) {
            memberAt<UIntVar>(3476L).value = value
        }
    var dwDialExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(3480L).value
        set(value) {
            memberAt<UIntVar>(3480L).value = value
        }
    var dwHangUpExtraPercent: UInt
        get() = memberAt<UIntVar>(3484L).value
        set(value) {
            memberAt<UIntVar>(3484L).value = value
        }
    var dwHangUpExtraSampleSeconds: UInt
        get() = memberAt<UIntVar>(3488L).value
        set(value) {
            memberAt<UIntVar>(3488L).value = value
        }
    var dwIdleDisconnectSeconds: UInt
        get() = memberAt<UIntVar>(3492L).value
        set(value) {
            memberAt<UIntVar>(3492L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(3496L).value
        set(value) {
            memberAt<UIntVar>(3496L).value = value
        }
    var dwEncryptionType: UInt
        get() = memberAt<UIntVar>(3500L).value
        set(value) {
            memberAt<UIntVar>(3500L).value = value
        }
    var dwCustomAuthKey: UInt
        get() = memberAt<UIntVar>(3504L).value
        set(value) {
            memberAt<UIntVar>(3504L).value = value
        }
    val guidId: GUID get() = memberAt(3508L)
    val szCustomDialDll: CPointer<UShortVar> get() = arrayMemberAt(3524L)
    var dwVpnStrategy: UInt
        get() = memberAt<UIntVar>(4044L).value
        set(value) {
            memberAt<UIntVar>(4044L).value = value
        }
    var dwfOptions2: UInt
        get() = memberAt<UIntVar>(4048L).value
        set(value) {
            memberAt<UIntVar>(4048L).value = value
        }
    var dwfOptions3: UInt
        get() = memberAt<UIntVar>(4052L).value
        set(value) {
            memberAt<UIntVar>(4052L).value = value
        }
    val szDnsSuffix: CPointer<UShortVar> get() = arrayMemberAt(4056L)
    var dwTcpWindowSize: UInt
        get() = memberAt<UIntVar>(4568L).value
        set(value) {
            memberAt<UIntVar>(4568L).value = value
        }
    val szPrerequisitePbk: CPointer<UShortVar> get() = arrayMemberAt(4572L)
    val szPrerequisiteEntry: CPointer<UShortVar> get() = arrayMemberAt(5092L)
    var dwRedialCount: UInt
        get() = memberAt<UIntVar>(5608L).value
        set(value) {
            memberAt<UIntVar>(5608L).value = value
        }
    var dwRedialPause: UInt
        get() = memberAt<UIntVar>(5612L).value
        set(value) {
            memberAt<UIntVar>(5612L).value = value
        }
    val ipv6addrDns: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(5616L)
    val ipv6addrDnsAlt: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(5632L)
    var dwIPv4InterfaceMetric: UInt
        get() = memberAt<UIntVar>(5648L).value
        set(value) {
            memberAt<UIntVar>(5648L).value = value
        }
    var dwIPv6InterfaceMetric: UInt
        get() = memberAt<UIntVar>(5652L).value
        set(value) {
            memberAt<UIntVar>(5652L).value = value
        }
    val ipv6addr: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(5656L)
    var dwIPv6PrefixLength: UInt
        get() = memberAt<UIntVar>(5672L).value
        set(value) {
            memberAt<UIntVar>(5672L).value = value
        }
    var dwNetworkOutageTime: UInt
        get() = memberAt<UIntVar>(5676L).value
        set(value) {
            memberAt<UIntVar>(5676L).value = value
        }
    val szIDi: CPointer<UShortVar> get() = arrayMemberAt(5680L)
    val szIDr: CPointer<UShortVar> get() = arrayMemberAt(6194L)
    var fIsImsConfig: Int
        get() = memberAt<IntVar>(6708L).value
        set(value) {
            memberAt<IntVar>(6708L).value = value
        }
    var IdiType: Int
        get() = memberAt<IntVar>(6712L).value
        set(value) {
            memberAt<IntVar>(6712L).value = value
        }
    var IdrType: Int
        get() = memberAt<IntVar>(6716L).value
        set(value) {
            memberAt<IntVar>(6716L).value = value
        }
    var fDisableIKEv2Fragmentation: Int
        get() = memberAt<IntVar>(6720L).value
        set(value) {
            memberAt<IntVar>(6720L).value = value
        }
}

typealias RASENTRY_DIAL_MODE = UInt

const val RASEDM_DialAll: UInt = 0x1u

const val RASEDM_DialAsNeeded: UInt = 0x2u

class RASIKEV2_PROJECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    var dwIPv4NegotiationError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ipv4Address: windows.win32.networking.winsock.IN_ADDR get() = memberAt(4L)
    val ipv4ServerAddress: windows.win32.networking.winsock.IN_ADDR get() = memberAt(8L)
    var dwIPv6NegotiationError: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ipv6Address: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(16L)
    val ipv6ServerAddress: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(32L)
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwEncryptionMethod: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var numIPv4ServerAddresses: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ipv4ServerAddresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var numIPv6ServerAddresses: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ipv6ServerAddresses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(84L).value
        set(value) {
            memberAt<COpaquePointerVar>(84L).value = value
        }
}

typealias RASIKEV_PROJECTION_INFO_FLAGS = UInt

const val RASIKEv2_FLAGS_MOBIKESUPPORTED: UInt = 0x1u

const val RASIKEv2_FLAGS_BEHIND_NAT: UInt = 0x2u

const val RASIKEv2_FLAGS_SERVERBEHIND_NAT: UInt = 0x4u

class RASIPADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var a: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var b: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var c: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var d: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class RASIPXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szIpxAddress: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class RASNOUSERA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 4)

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
    var dwTimeoutMs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szUserName: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val szPassword: CPointer<ByteVar> get() = arrayMemberAt(269L)
    val szDomain: CPointer<ByteVar> get() = arrayMemberAt(526L)
}

class RASNOUSERW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1072, 4)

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
    var dwTimeoutMs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szUserName: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val szPassword: CPointer<UShortVar> get() = arrayMemberAt(526L)
    val szDomain: CPointer<UShortVar> get() = arrayMemberAt(1040L)
}

class RASPBDLGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var xDlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDlg: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwCallbackId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(44L).value
        set(value) {
            memberAt<ULongVar>(44L).value = value
        }
    var reserved2: ULong
        get() = memberAt<ULongVar>(52L).value
        set(value) {
            memberAt<ULongVar>(52L).value = value
        }
}

class RASPBDLGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var xDlg: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDlg: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwCallbackId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var reserved: ULong
        get() = memberAt<ULongVar>(44L).value
        set(value) {
            memberAt<ULongVar>(44L).value = value
        }
    var reserved2: ULong
        get() = memberAt<ULongVar>(52L).value
        set(value) {
            memberAt<ULongVar>(52L).value = value
        }
}

class RASPPPCCP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwServerCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwServerOptions: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class RASPPPIPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szIpAddress: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val szServerIpAddress: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var dwOptions: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwServerOptions: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class RASPPPIPV6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val bLocalInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val bPeerInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val bLocalCompressionProtocol: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val bPeerCompressionProtocol: CPointer<UByteVar> get() = arrayMemberAt(26L)
}

class RASPPPIPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szIpAddress: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val szServerIpAddress: CPointer<UShortVar> get() = arrayMemberAt(40L)
    var dwOptions: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwServerOptions: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class RASPPPIPXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szIpxAddress: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

class RASPPPLCPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1080, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fBundled: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwAuthenticationData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwServerAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwServerAuthenticationData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwServerEapTypeId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var fMultilink: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwTerminateReason: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwServerTerminateReason: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val szReplyMessage: CPointer<ByteVar> get() = arrayMemberAt(48L)
    var dwOptions: UInt
        get() = memberAt<UIntVar>(1072L).value
        set(value) {
            memberAt<UIntVar>(1072L).value = value
        }
    var dwServerOptions: UInt
        get() = memberAt<UIntVar>(1076L).value
        set(value) {
            memberAt<UIntVar>(1076L).value = value
        }
}

class RASPPPLCPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2104, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fBundled: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwAuthenticationData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwServerAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwServerAuthenticationData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwServerEapTypeId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var fMultilink: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwTerminateReason: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwServerTerminateReason: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val szReplyMessage: CPointer<UShortVar> get() = arrayMemberAt(48L)
    var dwOptions: UInt
        get() = memberAt<UIntVar>(2096L).value
        set(value) {
            memberAt<UIntVar>(2096L).value = value
        }
    var dwServerOptions: UInt
        get() = memberAt<UIntVar>(2100L).value
        set(value) {
            memberAt<UIntVar>(2100L).value = value
        }
}

class RASPPPNBFA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNetBiosError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szNetBiosError: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val szWorkstationName: CPointer<ByteVar> get() = arrayMemberAt(29L)
    var bLana: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
}

class RASPPPNBFW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNetBiosError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szNetBiosError: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val szWorkstationName: CPointer<UShortVar> get() = arrayMemberAt(46L)
    var bLana: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
}

class RASPPP_PROJECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    var dwIPv4NegotiationError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ipv4Address: windows.win32.networking.winsock.IN_ADDR get() = memberAt(4L)
    val ipv4ServerAddress: windows.win32.networking.winsock.IN_ADDR get() = memberAt(8L)
    var dwIPv4Options: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwIPv4ServerOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwIPv6NegotiationError: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val bInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val bServerInterfaceIdentifier: CPointer<UByteVar> get() = arrayMemberAt(32L)
    var fBundled: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var fMultilink: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var dwAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwAuthenticationData: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwServerAuthenticationProtocol: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwServerAuthenticationData: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwEapTypeId: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwServerEapTypeId: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwLcpOptions: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwLcpServerOptions: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwCcpError: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwCcpCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwCcpServerCompressionAlgorithm: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwCcpOptions: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var dwCcpServerOptions: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

typealias RASPPP_PROJECTION_INFO_SERVER_AUTH_DATA = UInt

const val RASLCPAD_CHAP_MD5: UInt = 0x5u

const val RASLCPAD_CHAP_MS: UInt = 0x80u

const val RASLCPAD_CHAP_MSV2: UInt = 0x81u

typealias RASPPP_PROJECTION_INFO_SERVER_AUTH_PROTOCOL = UInt

const val RASLCPAP_PAP: UInt = 0xc023u

const val RASLCPAP_SPAP: UInt = 0xc027u

const val RASLCPAP_CHAP: UInt = 0xc223u

const val RASLCPAP_EAP: UInt = 0xc227u

typealias RASPROJECTION = Int

const val RASP_Amb: Int = 65536

const val RASP_PppNbf: Int = 32831

const val RASP_PppIpx: Int = 32811

const val RASP_PppIp: Int = 32801

const val RASP_PppCcp: Int = 33021

const val RASP_PppLcp: Int = 49185

const val RASP_PppIpv6: Int = 32855

typealias RASPROJECTION_INFO_TYPE = Int

const val PROJECTION_INFO_TYPE_PPP: Int = 1

const val PROJECTION_INFO_TYPE_IKEv2: Int = 2

class RASSUBENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwfFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szDeviceType: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(25L)
    val szLocalPhoneNumber: CPointer<ByteVar> get() = arrayMemberAt(154L)
    var dwAlternateOffset: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
}

class RASSUBENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(564, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwfFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szDeviceType: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(42L)
    val szLocalPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(300L)
    var dwAlternateOffset: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
}

class RASTUNNELENDPOINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val ipv4: windows.win32.networking.winsock.IN_ADDR get() = memberAt(0L)
        val ipv6: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(0L)
    }

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class RASUPDATECONN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val localEndPoint: RASTUNNELENDPOINT get() = memberAt(16L)
    val remoteEndPoint: RASTUNNELENDPOINT get() = memberAt(36L)
}

class RAS_CONNECTION_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1128, 8)

    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwConnectDuration: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwInterfaceType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwConnectionFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(542L)
    val wszLogonDomain: CPointer<UShortVar> get() = arrayMemberAt(1056L)
    val wszRemoteComputer: CPointer<UShortVar> get() = arrayMemberAt(1088L)
}

class RAS_CONNECTION_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 8)

    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val PppInfo: PPP_INFO get() = memberAt(16L)
    var dwBytesXmited: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    var dwBytesRcved: UInt
        get() = memberAt<UIntVar>(252L).value
        set(value) {
            memberAt<UIntVar>(252L).value = value
        }
    var dwFramesXmited: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var dwFramesRcved: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var dwCrcErr: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var dwTimeoutErr: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var dwAlignmentErr: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var dwHardwareOverrunErr: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var dwFramingErr: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var dwBufferOverrunErr: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var dwCompressionRatioIn: UInt
        get() = memberAt<UIntVar>(288L).value
        set(value) {
            memberAt<UIntVar>(288L).value = value
        }
    var dwCompressionRatioOut: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
}

class RAS_CONNECTION_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(848, 8)

    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var dwInterfaceType: Int
        get() = memberAt<IntVar>(524L).value
        set(value) {
            memberAt<IntVar>(524L).value = value
        }
    val guid: GUID get() = memberAt(528L)
    val PppInfo2: PPP_INFO_2 get() = memberAt(544L)
}

class RAS_CONNECTION_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(792, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    var dwInterfaceType: Int
        get() = memberAt<IntVar>(532L).value
        set(value) {
            memberAt<IntVar>(532L).value = value
        }
    val guid: GUID get() = memberAt(536L)
    val PppInfo3: PPP_INFO_3 get() = memberAt(552L)
    var rasQuarState: Int
        get() = memberAt<IntVar>(780L).value
        set(value) {
            memberAt<IntVar>(780L).value = value
        }
    val timer: platform.windows.FILETIME get() = memberAt(784L)
}

class RAS_CONNECTION_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1696, 8)

    var dwConnectDuration: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwInterfaceType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwConnectionFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(12L)
    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(526L)
    val wszLogonDomain: CPointer<UShortVar> get() = arrayMemberAt(1040L)
    val wszRemoteComputer: CPointer<UShortVar> get() = arrayMemberAt(1072L)
    val guid: GUID get() = memberAt(1108L)
    var rasQuarState: Int
        get() = memberAt<IntVar>(1124L).value
        set(value) {
            memberAt<IntVar>(1124L).value = value
        }
    val probationTime: platform.windows.FILETIME get() = memberAt(1128L)
    val connectionStartTime: platform.windows.FILETIME get() = memberAt(1136L)
    var ullBytesXmited: ULong
        get() = memberAt<ULongVar>(1144L).value
        set(value) {
            memberAt<ULongVar>(1144L).value = value
        }
    var ullBytesRcved: ULong
        get() = memberAt<ULongVar>(1152L).value
        set(value) {
            memberAt<ULongVar>(1152L).value = value
        }
    var dwFramesXmited: UInt
        get() = memberAt<UIntVar>(1160L).value
        set(value) {
            memberAt<UIntVar>(1160L).value = value
        }
    var dwFramesRcved: UInt
        get() = memberAt<UIntVar>(1164L).value
        set(value) {
            memberAt<UIntVar>(1164L).value = value
        }
    var dwCrcErr: UInt
        get() = memberAt<UIntVar>(1168L).value
        set(value) {
            memberAt<UIntVar>(1168L).value = value
        }
    var dwTimeoutErr: UInt
        get() = memberAt<UIntVar>(1172L).value
        set(value) {
            memberAt<UIntVar>(1172L).value = value
        }
    var dwAlignmentErr: UInt
        get() = memberAt<UIntVar>(1176L).value
        set(value) {
            memberAt<UIntVar>(1176L).value = value
        }
    var dwHardwareOverrunErr: UInt
        get() = memberAt<UIntVar>(1180L).value
        set(value) {
            memberAt<UIntVar>(1180L).value = value
        }
    var dwFramingErr: UInt
        get() = memberAt<UIntVar>(1184L).value
        set(value) {
            memberAt<UIntVar>(1184L).value = value
        }
    var dwBufferOverrunErr: UInt
        get() = memberAt<UIntVar>(1188L).value
        set(value) {
            memberAt<UIntVar>(1188L).value = value
        }
    var dwCompressionRatioIn: UInt
        get() = memberAt<UIntVar>(1192L).value
        set(value) {
            memberAt<UIntVar>(1192L).value = value
        }
    var dwCompressionRatioOut: UInt
        get() = memberAt<UIntVar>(1196L).value
        set(value) {
            memberAt<UIntVar>(1196L).value = value
        }
    var dwNumSwitchOvers: UInt
        get() = memberAt<UIntVar>(1200L).value
        set(value) {
            memberAt<UIntVar>(1200L).value = value
        }
    val wszRemoteEndpointAddress: CPointer<UShortVar> get() = arrayMemberAt(1204L)
    val wszLocalEndpointAddress: CPointer<UShortVar> get() = arrayMemberAt(1334L)
    val ProjectionInfo: PROJECTION_INFO2 get() = memberAt(1464L)
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1672L).value
        set(value) {
            memberAt<COpaquePointerVar>(1672L).value = value
        }
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1680L).value
        set(value) {
            memberAt<COpaquePointerVar>(1680L).value = value
        }
    var dwDeviceType: UInt
        get() = memberAt<UIntVar>(1688L).value
        set(value) {
            memberAt<UIntVar>(1688L).value = value
        }
}

class RAS_CONNECTION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1672, 8)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var dwConnectDuration: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwInterfaceType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwConnectionFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val wszInterfaceName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val wszUserName: CPointer<UShortVar> get() = arrayMemberAt(530L)
    val wszLogonDomain: CPointer<UShortVar> get() = arrayMemberAt(1044L)
    val wszRemoteComputer: CPointer<UShortVar> get() = arrayMemberAt(1076L)
    val guid: GUID get() = memberAt(1112L)
    var rasQuarState: Int
        get() = memberAt<IntVar>(1128L).value
        set(value) {
            memberAt<IntVar>(1128L).value = value
        }
    val probationTime: platform.windows.FILETIME get() = memberAt(1132L)
    var dwBytesXmited: UInt
        get() = memberAt<UIntVar>(1140L).value
        set(value) {
            memberAt<UIntVar>(1140L).value = value
        }
    var dwBytesRcved: UInt
        get() = memberAt<UIntVar>(1144L).value
        set(value) {
            memberAt<UIntVar>(1144L).value = value
        }
    var dwFramesXmited: UInt
        get() = memberAt<UIntVar>(1148L).value
        set(value) {
            memberAt<UIntVar>(1148L).value = value
        }
    var dwFramesRcved: UInt
        get() = memberAt<UIntVar>(1152L).value
        set(value) {
            memberAt<UIntVar>(1152L).value = value
        }
    var dwCrcErr: UInt
        get() = memberAt<UIntVar>(1156L).value
        set(value) {
            memberAt<UIntVar>(1156L).value = value
        }
    var dwTimeoutErr: UInt
        get() = memberAt<UIntVar>(1160L).value
        set(value) {
            memberAt<UIntVar>(1160L).value = value
        }
    var dwAlignmentErr: UInt
        get() = memberAt<UIntVar>(1164L).value
        set(value) {
            memberAt<UIntVar>(1164L).value = value
        }
    var dwHardwareOverrunErr: UInt
        get() = memberAt<UIntVar>(1168L).value
        set(value) {
            memberAt<UIntVar>(1168L).value = value
        }
    var dwFramingErr: UInt
        get() = memberAt<UIntVar>(1172L).value
        set(value) {
            memberAt<UIntVar>(1172L).value = value
        }
    var dwBufferOverrunErr: UInt
        get() = memberAt<UIntVar>(1176L).value
        set(value) {
            memberAt<UIntVar>(1176L).value = value
        }
    var dwCompressionRatioIn: UInt
        get() = memberAt<UIntVar>(1180L).value
        set(value) {
            memberAt<UIntVar>(1180L).value = value
        }
    var dwCompressionRatioOut: UInt
        get() = memberAt<UIntVar>(1184L).value
        set(value) {
            memberAt<UIntVar>(1184L).value = value
        }
    var dwNumSwitchOvers: UInt
        get() = memberAt<UIntVar>(1188L).value
        set(value) {
            memberAt<UIntVar>(1188L).value = value
        }
    val wszRemoteEndpointAddress: CPointer<UShortVar> get() = arrayMemberAt(1192L)
    val wszLocalEndpointAddress: CPointer<UShortVar> get() = arrayMemberAt(1322L)
    val ProjectionInfo: PROJECTION_INFO get() = memberAt(1456L)
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1656L).value
        set(value) {
            memberAt<COpaquePointerVar>(1656L).value = value
        }
    var hInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(1664L).value
        set(value) {
            memberAt<COpaquePointerVar>(1664L).value = value
        }
}

typealias RAS_FLAGS = UInt

const val RAS_FLAGS_PPP_CONNECTION: UInt = 0x1u

const val RAS_FLAGS_MESSENGER_PRESENT: UInt = 0x2u

const val RAS_FLAGS_QUARANTINE_PRESENT: UInt = 0x8u

const val RAS_FLAGS_ARAP_CONNECTION: UInt = 0x10u

const val RAS_FLAGS_IKEV2_CONNECTION: UInt = 0x10u

const val RAS_FLAGS_DORMANT: UInt = 0x20u

typealias RAS_HARDWARE_CONDITION = Int

const val RAS_HARDWARE_OPERATIONAL: Int = 0

const val RAS_HARDWARE_FAILURE: Int = 1

class RAS_PORT_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(392, 8)

    var hPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwPortCondition: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwTotalNumberOfCalls: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwConnectDuration: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val wszPortName: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val wszMediaName: CPointer<UShortVar> get() = arrayMemberAt(62L)
    val wszDeviceName: CPointer<UShortVar> get() = arrayMemberAt(96L)
    val wszDeviceType: CPointer<UShortVar> get() = arrayMemberAt(354L)
}

class RAS_PORT_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var hPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwHardwareCondition: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwLineSpeed: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwBytesXmited: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwBytesRcved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwFramesXmited: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwFramesRcved: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwCrcErr: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwTimeoutErr: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwAlignmentErr: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwHardwareOverrunErr: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwFramingErr: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwBufferOverrunErr: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwCompressionRatioIn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwCompressionRatioOut: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class RAS_PORT_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(496, 8)

    var hPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hConnection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwConn_State: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val wszPortName: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val wszMediaName: CPointer<UShortVar> get() = arrayMemberAt(54L)
    val wszDeviceName: CPointer<UShortVar> get() = arrayMemberAt(88L)
    val wszDeviceType: CPointer<UShortVar> get() = arrayMemberAt(346L)
    var dwHardwareCondition: Int
        get() = memberAt<IntVar>(380L).value
        set(value) {
            memberAt<IntVar>(380L).value = value
        }
    var dwLineSpeed: UInt
        get() = memberAt<UIntVar>(384L).value
        set(value) {
            memberAt<UIntVar>(384L).value = value
        }
    var dwCrcErr: UInt
        get() = memberAt<UIntVar>(388L).value
        set(value) {
            memberAt<UIntVar>(388L).value = value
        }
    var dwSerialOverRunErrs: UInt
        get() = memberAt<UIntVar>(392L).value
        set(value) {
            memberAt<UIntVar>(392L).value = value
        }
    var dwTimeoutErr: UInt
        get() = memberAt<UIntVar>(396L).value
        set(value) {
            memberAt<UIntVar>(396L).value = value
        }
    var dwAlignmentErr: UInt
        get() = memberAt<UIntVar>(400L).value
        set(value) {
            memberAt<UIntVar>(400L).value = value
        }
    var dwHardwareOverrunErr: UInt
        get() = memberAt<UIntVar>(404L).value
        set(value) {
            memberAt<UIntVar>(404L).value = value
        }
    var dwFramingErr: UInt
        get() = memberAt<UIntVar>(408L).value
        set(value) {
            memberAt<UIntVar>(408L).value = value
        }
    var dwBufferOverrunErr: UInt
        get() = memberAt<UIntVar>(412L).value
        set(value) {
            memberAt<UIntVar>(412L).value = value
        }
    var dwCompressionRatioIn: UInt
        get() = memberAt<UIntVar>(416L).value
        set(value) {
            memberAt<UIntVar>(416L).value = value
        }
    var dwCompressionRatioOut: UInt
        get() = memberAt<UIntVar>(420L).value
        set(value) {
            memberAt<UIntVar>(420L).value = value
        }
    var dwTotalErrors: UInt
        get() = memberAt<UIntVar>(424L).value
        set(value) {
            memberAt<UIntVar>(424L).value = value
        }
    var ullBytesXmited: ULong
        get() = memberAt<ULongVar>(432L).value
        set(value) {
            memberAt<ULongVar>(432L).value = value
        }
    var ullBytesRcved: ULong
        get() = memberAt<ULongVar>(440L).value
        set(value) {
            memberAt<ULongVar>(440L).value = value
        }
    var ullFramesXmited: ULong
        get() = memberAt<ULongVar>(448L).value
        set(value) {
            memberAt<ULongVar>(448L).value = value
        }
    var ullFramesRcved: ULong
        get() = memberAt<ULongVar>(456L).value
        set(value) {
            memberAt<ULongVar>(456L).value = value
        }
    var ullBytesTxUncompressed: ULong
        get() = memberAt<ULongVar>(464L).value
        set(value) {
            memberAt<ULongVar>(464L).value = value
        }
    var ullBytesTxCompressed: ULong
        get() = memberAt<ULongVar>(472L).value
        set(value) {
            memberAt<ULongVar>(472L).value = value
        }
    var ullBytesRcvUncompressed: ULong
        get() = memberAt<ULongVar>(480L).value
        set(value) {
            memberAt<ULongVar>(480L).value = value
        }
    var ullBytesRcvCompressed: ULong
        get() = memberAt<ULongVar>(488L).value
        set(value) {
            memberAt<ULongVar>(488L).value = value
        }
}

typealias RAS_PORT_CONDITION = Int

const val RAS_PORT_NON_OPERATIONAL: Int = 0

const val RAS_PORT_DISCONNECTED: Int = 1

const val RAS_PORT_CALLING_BACK: Int = 2

const val RAS_PORT_LISTENING: Int = 3

const val RAS_PORT_AUTHENTICATING: Int = 4

const val RAS_PORT_AUTHENTICATED: Int = 5

const val RAS_PORT_INITIALIZING: Int = 6

class RAS_PROJECTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(100, 4)

        val ppp: RASPPP_PROJECTION_INFO get() = memberAt(0L)
        val ikev2: RASIKEV2_PROJECTION_INFO get() = memberAt(0L)
    }

    var version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias RAS_QUARANTINE_STATE = Int

const val RAS_QUAR_STATE_NORMAL: Int = 0

const val RAS_QUAR_STATE_QUARANTINE: Int = 1

const val RAS_QUAR_STATE_PROBATION: Int = 2

const val RAS_QUAR_STATE_NOT_CAPABLE: Int = 3

class RAS_SECURITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    var LastError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BytesReceived: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DeviceName: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

class RAS_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwBytesXmited: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwBytesRcved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFramesXmited: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwFramesRcved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCrcErr: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwTimeoutErr: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwAlignmentErr: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwHardwareOverrunErr: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwFramingErr: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwBufferOverrunErr: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwCompressionRatioIn: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCompressionRatioOut: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwBps: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwConnectDuration: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class RAS_UPDATE_CONNECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    val Header: MPRAPI_OBJECT_HEADER get() = memberAt(0L)
    var dwIfIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val wszLocalEndpointAddress: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val wszRemoteEndpointAddress: CPointer<UShortVar> get() = arrayMemberAt(138L)
}

class RAS_USER_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 2)

    var bfPrivilege: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val wszPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class RAS_USER_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(262, 2)

    var bfPrivilege: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val wszPhoneNumber: CPointer<UShortVar> get() = arrayMemberAt(2L)
    var bfPrivilege2: UByte
        get() = memberAt<UByteVar>(260L).value
        set(value) {
            memberAt<UByteVar>(260L).value = value
        }
}

typealias ROUTER_CONNECTION_STATE = Int

const val ROUTER_IF_STATE_UNREACHABLE: Int = 0

const val ROUTER_IF_STATE_DISCONNECTED: Int = 1

const val ROUTER_IF_STATE_CONNECTING: Int = 2

const val ROUTER_IF_STATE_CONNECTED: Int = 3

class ROUTER_CUSTOM_IKEv2_POLICY0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwIntegrityMethod: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEncryptionMethod: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCipherTransformConstant: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwAuthTransformConstant: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPfsGroup: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwDhGroup: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class ROUTER_IKEv2_IF_CUSTOM_CONFIG0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSaDataSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val certificateName: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(8L)
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ROUTER_IKEv2_IF_CUSTOM_CONFIG1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSaDataSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val certificateName: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(8L)
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val certificateHash: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(32L)
}

class ROUTER_IKEv2_IF_CUSTOM_CONFIG2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwSaLifeTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSaDataSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val certificateName: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(8L)
    var customPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val certificateHash: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(32L)
    var dwMmSaLifeTime: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val vpnTrafficSelectors: MPR_VPN_TRAFFIC_SELECTORS get() = memberAt(56L)
}

typealias ROUTER_INTERFACE_TYPE = Int

const val ROUTER_IF_TYPE_CLIENT: Int = 0

const val ROUTER_IF_TYPE_HOME_ROUTER: Int = 1

const val ROUTER_IF_TYPE_FULL_ROUTER: Int = 2

const val ROUTER_IF_TYPE_DEDICATED: Int = 3

const val ROUTER_IF_TYPE_INTERNAL: Int = 4

const val ROUTER_IF_TYPE_LOOPBACK: Int = 5

const val ROUTER_IF_TYPE_TUNNEL1: Int = 6

const val ROUTER_IF_TYPE_DIALOUT: Int = 7

const val ROUTER_IF_TYPE_MAX: Int = 8

class ROUTING_PROTOCOL_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwCallbackFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnRpfCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnCreationAlertCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnPruneAlertCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnJoinAlertCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnWrongIfCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnLocalJoinCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pfnLocalLeaveCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnDisableIgmpCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnEnableIgmpCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class RTM_DEST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        var ViewId: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var NumRoutes: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var Route: Long
            get() = memberAt<LongVar>(8L).value
            set(value) {
                memberAt<LongVar>(8L).value = value
            }
        var Owner: Long
            get() = memberAt<LongVar>(16L).value
            set(value) {
                memberAt<LongVar>(16L).value = value
            }
        var DestFlags: UInt
            get() = memberAt<UIntVar>(24L).value
            set(value) {
                memberAt<UIntVar>(24L).value = value
            }
        var HoldRoute: Long
            get() = memberAt<LongVar>(32L).value
            set(value) {
                memberAt<LongVar>(32L).value = value
            }
    }

    var DestHandle: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val DestAddress: RTM_NET_ADDRESS get() = memberAt(8L)
    val LastChanged: platform.windows.FILETIME get() = memberAt(28L)
    var BelongsToViews: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var NumberOfViews: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val ViewInfo: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(48L)
}

class RTM_ENTITY_EXPORT_METHODS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumMethods: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Methods: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class RTM_ENTITY_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var EntityProtocolId: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var EntityInstanceId: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var EntityId: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class RTM_ENTITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RtmInstanceId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AddressFamily: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val EntityId: RTM_ENTITY_ID get() = memberAt(8L)
}

class RTM_ENTITY_METHOD_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MethodType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InputSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val InputData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class RTM_ENTITY_METHOD_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MethodType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MethodStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OutputSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val OutputData: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

typealias RTM_EVENT_TYPE = Int

const val RTM_ENTITY_REGISTERED: Int = 0

const val RTM_ENTITY_DEREGISTERED: Int = 1

const val RTM_ROUTE_EXPIRED: Int = 2

const val RTM_CHANGE_NOTIFICATION: Int = 3

class RTM_NET_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var AddressFamily: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NumBits: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val AddrBits: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class RTM_NEXTHOP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val NextHopAddress: RTM_NET_ADDRESS get() = memberAt(0L)
    var NextHopOwner: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var InterfaceIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var State: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var EntitySpecificInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var RemoteNextHop: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class RTM_NEXTHOP_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumNextHops: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val NextHops: CPointer<LongVar> get() = arrayMemberAt(8L)
}

class RTM_PREF_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Metric: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Preference: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RTM_REGN_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MaxNextHopsInRoute: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxHandlesInEnum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ViewsSupported: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfViews: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RTM_ROUTE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var DestHandle: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var RouteOwner: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Neighbour: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var State: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var Flags1: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    val PrefInfo: RTM_PREF_INFO get() = memberAt(28L)
    var BelongsToViews: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var EntitySpecificInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val NextHopsList: RTM_NEXTHOP_LIST get() = memberAt(48L)
}

class SECURITY_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 8)

    var dwMsgId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hPort: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val UserName: CPointer<ByteVar> get() = arrayMemberAt(20L)
    val Domain: CPointer<ByteVar> get() = arrayMemberAt(277L)
}

typealias SECURITY_MESSAGE_MSG_ID = UInt

const val SECURITYMSG_SUCCESS: UInt = 0x1u

const val SECURITYMSG_FAILURE: UInt = 0x2u

const val SECURITYMSG_ERROR: UInt = 0x3u

class SOURCE_GROUP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSourceAddr: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSourceMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwGroupAddr: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwGroupMask: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SSTP_CERT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var isDefault: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val certBlob: windows.win32.security.cryptography.CRYPT_INTEGER_BLOB get() = memberAt(8L)
}

class SSTP_CONFIG_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwNumPorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPortFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var isUseHttps: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var certAlgorithm: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val sstpCertDetails: SSTP_CERT_INFO get() = memberAt(16L)
}

class VPN_TS_IP_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val v4: windows.win32.networking.winsock.IN_ADDR get() = memberAt(0L)
        val v6: windows.win32.networking.winsock.IN6_ADDR get() = memberAt(0L)
    }

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

