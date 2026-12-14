@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.functiondiscovery

import kotlinx.cinterop.*
import windows.runtime.*

const val FD_EVENTID_PRIVATE: UInt = 0x64u

const val FD_EVENTID: UInt = 0x3e8u

const val FD_EVENTID_SEARCHCOMPLETE: UInt = 0x3e8u

const val FD_EVENTID_ASYNCTHREADEXIT: UInt = 0x3e9u

const val FD_EVENTID_SEARCHSTART: UInt = 0x3eau

const val FD_EVENTID_IPADDRESSCHANGE: UInt = 0x3ebu

const val FD_EVENTID_QUERYREFRESH: UInt = 0x3ecu

val SID_PnpProvider: CValue<GUID> get() = guidOf(0x8101368eu, 0xcabbu, 0x4426u, 0xacff96c410812000uL)

val SID_UPnPActivator: CValue<GUID> get() = guidOf(0xd0d66ebu, 0xcf74u, 0x4164u, 0xb52f08344672dd46uL)

val SID_EnumInterface: CValue<GUID> get() = guidOf(0x40eab0b9u, 0x4d7fu, 0x4b53u, 0xa3341581dd9041f4uL)

val SID_PNPXPropertyStore: CValue<GUID> get() = guidOf(0xa86530b1u, 0x542fu, 0x439fu, 0xb71cb0756b13677auL)

val SID_PNPXAssociation: CValue<GUID> get() = guidOf(0xcee8ccc9u, 0x4f6bu, 0x4469u, 0xa2355a22869eef03uL)

val SID_PNPXServiceCollection: CValue<GUID> get() = guidOf(0x439e80eeu, 0xa217u, 0x4712u, 0x9fa6deabd9c2a727uL)

val SID_FDPairingHandler: CValue<GUID> get() = guidOf(0x383b69fau, 0x5486u, 0x49dau, 0x91f5d63c24c8e9d0uL)

val SID_EnumDeviceFunction: CValue<GUID> get() = guidOf(0x13e0e9e2u, 0xc3fau, 0x4e3cu, 0x906e64502fa4dc95uL)

val SID_UnpairProvider: CValue<GUID> get() = guidOf(0x89a502fcu, 0x857bu, 0x4698u, 0xa0b7027192002f9euL)

val SID_DeviceDisplayStatusManager: CValue<GUID> get() = guidOf(0xf59aa553u, 0x8309u, 0x46cau, 0x97361ac3c62d6031uL)

val SID_FunctionDiscoveryProviderRefresh: CValue<GUID> get() = guidOf(0x2b4cbdc9u, 0x31c4u, 0x40d4u, 0xa62d772aa174ed52uL)

val SID_UninstallDeviceFunction: CValue<GUID> get() = guidOf(0xc920566eu, 0x5671u, 0x4496u, 0x8025bf0b89bd44cduL)

val PKEY_FunctionInstance: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8c0c253u, 0xa154u, 0x4746u, 0x900582de5317148buL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val FMTID_FD: CValue<GUID> get() = guidOf(0x904b03a2u, 0x471du, 0x423cu, 0xa584f3483238a146uL)

const val FD_Visibility_Default: UInt = 0x0u

const val FD_Visibility_Hidden: UInt = 0x1u

val FMTID_Device: CValue<GUID> get() = guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL)

val FMTID_DeviceInterface: CValue<GUID> get() = guidOf(0x53808008u, 0x7bbu, 0x4661u, 0xbc3cb5953e708560uL)

val PKEY_DeviceDisplay_Address: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x33u
}

val PKEY_DeviceDisplay_DiscoveryMethod: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x34u
}

val PKEY_DeviceDisplay_IsEncrypted: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x35u
}

val PKEY_DeviceDisplay_IsAuthenticated: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x36u
}

val PKEY_DeviceDisplay_IsConnected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x37u
}

val PKEY_DeviceDisplay_IsPaired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x38u
}

val PKEY_DeviceDisplay_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x39u
}

val PKEY_DeviceDisplay_Version: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x41u
}

val PKEY_DeviceDisplay_Last_Seen: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x42u
}

val PKEY_DeviceDisplay_Last_Connected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x43u
}

val PKEY_DeviceDisplay_IsShowInDisconnectedState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x44u
}

val PKEY_DeviceDisplay_IsLocalMachine: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x46u
}

val PKEY_DeviceDisplay_MetadataPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x47u
}

val PKEY_DeviceDisplay_IsMetadataSearchInProgress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x48u
}

val PKEY_DeviceDisplay_MetadataChecksum: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x49u
}

val PKEY_DeviceDisplay_IsNotInterestingForDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x4au
}

val PKEY_DeviceDisplay_LaunchDeviceStageOnDeviceConnect: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x4cu
}

val PKEY_DeviceDisplay_LaunchDeviceStageFromExplorer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x4du
}

val PKEY_DeviceDisplay_BaselineExperienceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x4eu
}

val PKEY_DeviceDisplay_IsDeviceUniquelyIdentifiable: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x4fu
}

val PKEY_DeviceDisplay_AssociationArray: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x50u
}

val PKEY_DeviceDisplay_DeviceDescription1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x51u
}

val PKEY_DeviceDisplay_DeviceDescription2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x52u
}

val PKEY_DeviceDisplay_IsNotWorkingProperly: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x53u
}

val PKEY_DeviceDisplay_IsSharedDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x54u
}

val PKEY_DeviceDisplay_IsNetworkDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x55u
}

val PKEY_DeviceDisplay_IsDefaultDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x56u
}

val PKEY_DeviceDisplay_MetadataCabinet: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x57u
}

val PKEY_DeviceDisplay_RequiresPairingElevation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x58u
}

val PKEY_DeviceDisplay_ExperienceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x59u
}

val PKEY_DeviceDisplay_Category: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5au
}

val PKEY_DeviceDisplay_Category_Desc_Singular: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5bu
}

val PKEY_DeviceDisplay_Category_Desc_Plural: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5cu
}

val PKEY_DeviceDisplay_Category_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5du
}

val PKEY_DeviceDisplay_CategoryGroup_Desc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5eu
}

val PKEY_DeviceDisplay_CategoryGroup_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5fu
}

val PKEY_DeviceDisplay_PrimaryCategory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x61u
}

val PKEY_DeviceDisplay_UnpairUninstall: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x62u
}

val PKEY_DeviceDisplay_RequiresUninstallElevation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x63u
}

val PKEY_DeviceDisplay_DeviceFunctionSubRank: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_DeviceDisplay_AlwaysShowDeviceAsConnected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_DeviceDisplay_FriendlyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3000u
}

val PKEY_DeviceDisplay_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2000u
}

val PKEY_DeviceDisplay_ModelName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2002u
}

val PKEY_DeviceDisplay_ModelNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2003u
}

val PKEY_DeviceDisplay_InstallInProgress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val FMTID_Pairing: CValue<GUID> get() = guidOf(0x8807cae6u, 0x7db6u, 0x4f10u, 0x8ee4435eaa1392bcuL)

val PKEY_Pairing_ListItemText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8807cae6u, 0x7db6u, 0x4f10u, 0x8ee4435eaa1392bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_Pairing_ListItemDescription: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8807cae6u, 0x7db6u, 0x4f10u, 0x8ee4435eaa1392bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Pairing_ListItemIcon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8807cae6u, 0x7db6u, 0x4f10u, 0x8ee4435eaa1392bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Pairing_ListItemDefault: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8807cae6u, 0x7db6u, 0x4f10u, 0x8ee4435eaa1392bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Pairing_IsWifiOnlyDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8807cae6u, 0x7db6u, 0x4f10u, 0x8ee4435eaa1392bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

const val DEVICEDISPLAY_DISCOVERYMETHOD_BLUETOOTH: String = "Bluetooth"

const val DEVICEDISPLAY_DISCOVERYMETHOD_BLUETOOTH_LE: String = "Bluetooth Low Energy"

const val DEVICEDISPLAY_DISCOVERYMETHOD_NETBIOS: String = "NetBIOS"

const val DEVICEDISPLAY_DISCOVERYMETHOD_AD_PRINTER: String = "Published Printer"

const val DEVICEDISPLAY_DISCOVERYMETHOD_PNP: String = "PnP"

const val DEVICEDISPLAY_DISCOVERYMETHOD_UPNP: String = "UPnP"

const val DEVICEDISPLAY_DISCOVERYMETHOD_WSD: String = "WSD"

const val DEVICEDISPLAY_DISCOVERYMETHOD_WUSB: String = "WUSB"

const val DEVICEDISPLAY_DISCOVERYMETHOD_WFD: String = "WiFiDirect"

const val DEVICEDISPLAY_DISCOVERYMETHOD_ASP_INFRA: String = "AspInfra"

val PKEY_Device_BIOSVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xeaee7f1du, 0x6a33u, 0x44d1u, 0x94415f46def23198uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val FMTID_WSD: CValue<GUID> get() = guidOf(0x92506491u, 0xff95u, 0x4724u, 0xa05a5b81885a7c92uL)

val FMTID_PNPX: CValue<GUID> get() = guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL)

val PKEY_PNPX_GlobalIdentity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1000u
}

val PKEY_PNPX_Types: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1001u
}

val PKEY_PNPX_Scopes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1002u
}

val PKEY_PNPX_XAddrs: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1003u
}

val PKEY_PNPX_MetadataVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1004u
}

val PKEY_PNPX_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1005u
}

val PKEY_PNPX_RemoteAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1006u
}

val PKEY_PNPX_RootProxy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x1007u
}

val PKEY_PNPX_ManufacturerUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2001u
}

val PKEY_PNPX_ModelUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2004u
}

val PKEY_PNPX_Upc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2005u
}

val PKEY_PNPX_PresentationUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2006u
}

val PKEY_PNPX_FirmwareVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3001u
}

val PKEY_PNPX_SerialNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3002u
}

val PKEY_PNPX_DeviceCategory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3004u
}

val PKEY_PNPX_SecureChannel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x7001u
}

val PKEY_PNPX_CompactSignature: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x7002u
}

val PKEY_PNPX_DeviceCertHash: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x7003u
}

const val PNPX_DEVICECATEGORY_COMPUTER: String = "Computers"

const val PNPX_DEVICECATEGORY_INPUTDEVICE: String = "Input"

const val PNPX_DEVICECATEGORY_PRINTER: String = "Printers"

const val PNPX_DEVICECATEGORY_SCANNER: String = "Scanners"

const val PNPX_DEVICECATEGORY_FAX: String = "FAX"

const val PNPX_DEVICECATEGORY_MFP: String = "MFP"

const val PNPX_DEVICECATEGORY_CAMERA: String = "Cameras"

const val PNPX_DEVICECATEGORY_STORAGE: String = "Storage"

const val PNPX_DEVICECATEGORY_NETWORK_INFRASTRUCTURE: String = "NetworkInfrastructure"

const val PNPX_DEVICECATEGORY_DISPLAYS: String = "Displays"

const val PNPX_DEVICECATEGORY_MULTIMEDIA_DEVICE: String = "MediaDevices"

const val PNPX_DEVICECATEGORY_GAMING_DEVICE: String = "Gaming"

const val PNPX_DEVICECATEGORY_TELEPHONE: String = "Phones"

const val PNPX_DEVICECATEGORY_HOME_AUTOMATION_SYSTEM: String = "HomeAutomation"

const val PNPX_DEVICECATEGORY_HOME_SECURITY_SYSTEM: String = "HomeSecurity"

const val PNPX_DEVICECATEGORY_OTHER: String = "Other"

val PKEY_PNPX_DeviceCategory_Desc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3005u
}

val PKEY_PNPX_Category_Desc_NonPlural: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3010u
}

val PKEY_PNPX_PhysicalAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3006u
}

val PKEY_PNPX_NetworkInterfaceLuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3007u
}

val PKEY_PNPX_NetworkInterfaceGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3008u
}

val PKEY_PNPX_IpAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3009u
}

val PKEY_PNPX_ServiceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4000u
}

val PKEY_PNPX_ServiceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4001u
}

val PKEY_PNPX_ServiceTypes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4002u
}

val PKEY_PNPX_ServiceControlUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4004u
}

val PKEY_PNPX_ServiceDescUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4005u
}

val PKEY_PNPX_ServiceEventSubUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4006u
}

val PKEY_PNPX_DomainName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x5000u
}

val PKEY_PNPX_ShareName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x5002u
}

val PKEY_SSDP_AltLocationInfo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x6000u
}

val PKEY_SSDP_DevLifeTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x6001u
}

val PKEY_SSDP_NetworkInterface: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x6002u
}

val FMTID_PNPXDynamicProperty: CValue<GUID> get() = guidOf(0x4fc5077eu, 0xb686u, 0x44beu, 0x93e386cafe368ccduL)

val PKEY_PNPX_Installable: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4fc5077eu, 0xb686u, 0x44beu, 0x93e386cafe368ccduL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_PNPX_Associated: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4fc5077eu, 0xb686u, 0x44beu, 0x93e386cafe368ccduL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_PNPX_CompatibleTypes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4fc5077eu, 0xb686u, 0x44beu, 0x93e386cafe368ccduL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_PNPX_InstallState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4fc5077eu, 0xb686u, 0x44beu, 0x93e386cafe368ccduL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

const val PNPX_INSTALLSTATE_NOTINSTALLED: UInt = 0x0u

const val PNPX_INSTALLSTATE_INSTALLED: UInt = 0x1u

const val PNPX_INSTALLSTATE_INSTALLING: UInt = 0x2u

const val PNPX_INSTALLSTATE_FAILED: UInt = 0x3u

val PKEY_PNPX_Removable: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x7000u
}

val PKEY_PNPX_IPBusEnumerated: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x7010u
}

val PKEY_WNET_Scope: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_WNET_Type: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_WNET_DisplayType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_WNET_Usage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_WNET_LocalName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_WNET_RemoteName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_WNET_Comment: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_WNET_Provider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdebda43au, 0x37b3u, 0x4383u, 0x91e74498da2995abuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_WCN_Version: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b80u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_WCN_RequestType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b81u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_WCN_AuthType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b82u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_WCN_EncryptType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b83u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_WCN_ConnType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b84u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_WCN_ConfigMethods: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b85u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_WCN_RfBand: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b87u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_WCN_AssocState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b88u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_WCN_ConfigError: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b89u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_WCN_ConfigState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b89u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_WCN_DevicePasswordId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b89u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_WCN_OSVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b89u, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_WCN_VendorExtension: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b8au, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_WCN_RegistrarType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b8bu, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_Hardware_Devinst: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x1001u
}

val PKEY_Hardware_DisplayAttribute: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Hardware_DriverDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Hardware_DriverProvider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Hardware_DriverVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Hardware_Function: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x1003u
}

val PKEY_Hardware_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Hardware_Image: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x1002u
}

val PKEY_Hardware_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Hardware_Model: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Hardware_Name: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Hardware_SerialNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Hardware_ShellAttributes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x1004u
}

val PKEY_Hardware_Status: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5eaf3ef2u, 0xe0cau, 0x4598u, 0xbf0671ed1d9dd953uL).place(fmtid.ptr.reinterpret())
    pid = 0x1000u
}

val PKEY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Device_DeviceDesc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_HardwareIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Device_CompatibleIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Device_Service: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Device_Class: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Device_ClassGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Device_Driver: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Device_ConfigFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Device_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Device_FriendlyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Device_LocationInfo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_Device_PDOName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Device_Capabilities: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_Device_UINumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_Device_UpperFilters: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_Device_LowerFilters: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_Device_BusTypeGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_Device_LegacyBusType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val PKEY_Device_BusNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_Device_EnumeratorName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_Device_Security: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_Device_SecuritySDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_Device_DevType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val PKEY_Device_Exclusive: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val PKEY_Device_Characteristics: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val PKEY_Device_Address: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val PKEY_Device_UINumberDescFormat: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val PKEY_Device_PowerData: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val PKEY_Device_RemovalPolicy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val PKEY_Device_RemovalPolicyDefault: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val PKEY_Device_RemovalPolicyOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val PKEY_Device_InstallState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val PKEY_Device_LocationPaths: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val PKEY_Device_BaseContainerId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val PKEY_Device_DevNodeStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_ProblemCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Device_EjectionRelations: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Device_RemovalRelations: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Device_PowerRelations: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Device_BusRelations: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Device_Parent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Device_Children: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Device_Siblings: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Device_TransportRelations: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Device_Reported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80497100u, 0x8c73u, 0x48b9u, 0xaad9ce387e19c56euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_Legacy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80497100u, 0x8c73u, 0x48b9u, 0xaad9ce387e19c56euL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Device_InstanceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x100u
}

val PKEY_Device_ContainerId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8c7ed206u, 0x3f8au, 0x4827u, 0xb3abae9e1faefc6cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_ModelId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_FriendlyNameAttributes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Device_ManufacturerAttributes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Device_PresenceNotForDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Device_SignalStrength: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Device_IsAssociateableByUserAction: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Numa_Proximity_Domain: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_Device_DHP_Rebalance_Policy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_Numa_Node: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Device_BusReportedDeviceDesc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Device_InstallInProgress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Device_DriverDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_DriverVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Device_DriverDesc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Device_DriverInfPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Device_DriverInfSection: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Device_DriverInfSectionExt: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Device_MatchingDeviceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Device_DriverProvider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Device_DriverPropPageProvider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Device_DriverCoInstallers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Device_ResourcePickerTags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Device_ResourcePickerExceptions: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Device_DriverRank: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Device_DriverLogoLevel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_Device_NoConnectSound: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_Device_GenericDriverInstalled: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_Device_AdditionalSoftwareRequested: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_Device_SafeRemovalRequired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafd97640u, 0x86a3u, 0x4210u, 0xb67c289c41aabe55uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Device_SafeRemovalRequiredOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafd97640u, 0x86a3u, 0x4210u, 0xb67c289c41aabe55uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DrvPkg_Model: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DrvPkg_VendorWebSite: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DrvPkg_DetailedDescription: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DrvPkg_DocumentationLink: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_DrvPkg_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_DrvPkg_BrandingIcon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_DeviceClass_UpperFilters: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_DeviceClass_LowerFilters: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_DeviceClass_Security: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_DeviceClass_SecuritySDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_DeviceClass_DevType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val PKEY_DeviceClass_Exclusive: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val PKEY_DeviceClass_Characteristics: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val PKEY_DeviceClass_Name: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceClass_ClassName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceClass_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DeviceClass_ClassInstaller: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_DeviceClass_PropPageProvider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_DeviceClass_NoInstallClass: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_DeviceClass_NoDisplayClass: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_DeviceClass_SilentInstall: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_DeviceClass_NoUseClass: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_DeviceClass_DefaultService: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_DeviceClass_IconPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_DeviceClass_ClassCoInstallers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x713d1703u, 0xa2e2u, 0x49f5u, 0x921456472ef3da5cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceInterface_FriendlyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceInterface_Enabled: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceInterface_ClassGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DeviceInterfaceClass_DefaultInterface: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14c83a99u, 0xb3fu, 0x44b7u, 0xbe4ca178d3990564uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

const val FD_LONGHORN: UInt = 0x1u

const val FD_SUBKEY: String = "SOFTWARE\\Microsoft\\Function Discovery\\"

const val FCTN_CATEGORY_PNP: String = "Provider\\Microsoft.Base.PnP"

const val FCTN_CATEGORY_REGISTRY: String = "Provider\\Microsoft.Base.Registry"

const val FCTN_CATEGORY_SSDP: String = "Provider\\Microsoft.Networking.SSDP"

const val FCTN_CATEGORY_WSDISCOVERY: String = "Provider\\Microsoft.Networking.WSD"

const val FCTN_CATEGORY_NETBIOS: String = "Provider\\Microsoft.Networking.Netbios"

const val FCTN_CATEGORY_WCN: String = "Provider\\Microsoft.Networking.WCN"

const val FCTN_CATEGORY_PUBLICATION: String = "Provider\\Microsoft.Base.Publication"

const val FCTN_CATEGORY_PNPXASSOCIATION: String = "Provider\\Microsoft.PnPX.Association"

const val FCTN_CATEGORY_BT: String = "Provider\\Microsoft.Devices.Bluetooth"

const val FCTN_CATEGORY_WUSB: String = "Provider\\Microsoft.Devices.WirelessUSB"

const val FCTN_CATEGORY_DEVICEDISPLAYOBJECTS: String = "Provider\\Microsoft.Base.DeviceDisplayObjects"

const val FCTN_CATEGORY_DEVQUERYOBJECTS: String = "Provider\\Microsoft.Base.DevQueryObjects"

const val FCTN_CATEGORY_NETWORKDEVICES: String = "Layered\\Microsoft.Networking.Devices"

const val FCTN_CATEGORY_DEVICES: String = "Layered\\Microsoft.Base.Devices"

const val FCTN_CATEGORY_DEVICEFUNCTIONENUMERATORS: String = "Layered\\Microsoft.Devices.FunctionEnumerators"

const val FCTN_CATEGORY_DEVICEPAIRING: String = "Layered\\Microsoft.Base.DevicePairing"

const val FCTN_SUBCAT_DEVICES_WSDPRINTERS: String = "WSDPrinters"

const val FCTN_SUBCAT_NETWORKDEVICES_SSDP: String = "SSDP"

const val FCTN_SUBCAT_NETWORKDEVICES_WSD: String = "WSD"

const val FCTN_SUBCAT_REG_PUBLICATION: String = "Publication"

const val FCTN_SUBCAT_REG_DIRECTED: String = "Directed"

const val MAX_FDCONSTRAINTNAME_LENGTH: UInt = 0x64u

const val MAX_FDCONSTRAINTVALUE_LENGTH: UInt = 0x3e8u

const val FD_QUERYCONSTRAINT_PROVIDERINSTANCEID: String = "ProviderInstanceID"

const val FD_QUERYCONSTRAINT_SUBCATEGORY: String = "Subcategory"

const val FD_QUERYCONSTRAINT_RECURSESUBCATEGORY: String = "RecurseSubcategory"

const val FD_QUERYCONSTRAINT_VISIBILITY: String = "Visibility"

const val FD_QUERYCONSTRAINT_COMCLSCONTEXT: String = "COMClsContext"

const val FD_QUERYCONSTRAINT_ROUTINGSCOPE: String = "RoutingScope"

const val FD_CONSTRAINTVALUE_TRUE: String = "TRUE"

const val FD_CONSTRAINTVALUE_FALSE: String = "FALSE"

const val FD_CONSTRAINTVALUE_RECURSESUBCATEGORY_TRUE: String = "TRUE"

const val FD_CONSTRAINTVALUE_VISIBILITY_DEFAULT: String = "0"

const val FD_CONSTRAINTVALUE_VISIBILITY_ALL: String = "1"

const val FD_CONSTRAINTVALUE_COMCLSCONTEXT_INPROC_SERVER: String = "1"

const val FD_CONSTRAINTVALUE_COMCLSCONTEXT_LOCAL_SERVER: String = "4"

const val FD_CONSTRAINTVALUE_PAIRED: String = "Paired"

const val FD_CONSTRAINTVALUE_UNPAIRED: String = "UnPaired"

const val FD_CONSTRAINTVALUE_ALL: String = "All"

const val FD_CONSTRAINTVALUE_ROUTINGSCOPE_ALL: String = "All"

const val FD_CONSTRAINTVALUE_ROUTINGSCOPE_DIRECT: String = "Direct"

const val FD_QUERYCONSTRAINT_PAIRING_STATE: String = "PairingState"

const val FD_QUERYCONSTRAINT_INQUIRY_TIMEOUT: String = "InquiryModeTimeout"

const val PROVIDERPNP_QUERYCONSTRAINT_INTERFACECLASS: String = "InterfaceClass"

const val PROVIDERPNP_QUERYCONSTRAINT_NOTPRESENT: String = "NotPresent"

const val PROVIDERPNP_QUERYCONSTRAINT_NOTIFICATIONSONLY: String = "NotifyOnly"

const val PNP_CONSTRAINTVALUE_NOTPRESENT: String = "TRUE"

const val PNP_CONSTRAINTVALUE_NOTIFICATIONSONLY: String = "TRUE"

const val PROVIDERSSDP_QUERYCONSTRAINT_TYPE: String = "Type"

const val PROVIDERSSDP_QUERYCONSTRAINT_CUSTOMXMLPROPERTY: String = "CustomXmlProperty"

const val SSDP_CONSTRAINTVALUE_TYPE_ALL: String = "ssdp:all"

const val SSDP_CONSTRAINTVALUE_TYPE_ROOT: String = "upnp:rootdevice"

const val SSDP_CONSTRAINTVALUE_TYPE_DEVICE_PREFIX: String = "urn:schemas-upnp-org:device:"

const val SSDP_CONSTRAINTVALUE_TYPE_SVC_PREFIX: String = "urn:schemas-upnp-org:service:"

const val PROVIDERWSD_QUERYCONSTRAINT_DIRECTEDADDRESS: String = "RemoteAddress"

const val PROVIDERWSD_QUERYCONSTRAINT_TYPE: String = "Type"

const val PROVIDERWSD_QUERYCONSTRAINT_SCOPE: String = "Scope"

const val PROVIDERWSD_QUERYCONSTRAINT_SECURITY_REQUIREMENTS: String = "SecurityRequirements"

const val PROVIDERWSD_QUERYCONSTRAINT_SSL_CERT_FOR_CLIENT_AUTH: String = "SSLClientAuthCert"

const val PROVIDERWSD_QUERYCONSTRAINT_SSL_CERTHASH_FOR_SERVER_AUTH: String = "SSLServerAuthCertHash"

const val WSD_CONSTRAINTVALUE_REQUIRE_SECURECHANNEL: String = "1"

const val WSD_CONSTRAINTVALUE_REQUIRE_SECURECHANNEL_AND_COMPACTSIGNATURE: String = "2"

const val WSD_CONSTRAINTVALUE_NO_TRUST_VERIFICATION: String = "3"

const val PROVIDERWNET_QUERYCONSTRAINT_TYPE: String = "Type"

const val PROVIDERWNET_QUERYCONSTRAINT_PROPERTIES: String = "Properties"

const val PROVIDERWNET_QUERYCONSTRAINT_RESOURCETYPE: String = "ResourceType"

const val WNET_CONSTRAINTVALUE_TYPE_ALL: String = "All"

const val WNET_CONSTRAINTVALUE_TYPE_SERVER: String = "Server"

const val WNET_CONSTRAINTVALUE_TYPE_DOMAIN: String = "Domain"

const val WNET_CONSTRAINTVALUE_PROPERTIES_ALL: String = "All"

const val WNET_CONSTRAINTVALUE_PROPERTIES_LIMITED: String = "Limited"

const val WNET_CONSTRAINTVALUE_RESOURCETYPE_DISK: String = "Disk"

const val WNET_CONSTRAINTVALUE_RESOURCETYPE_PRINTER: String = "Printer"

const val WNET_CONSTRAINTVALUE_RESOURCETYPE_DISKORPRINTER: String = "DiskOrPrinter"

const val ONLINE_PROVIDER_DEVICES_QUERYCONSTRAINT_OWNERNAME: String = "OwnerName"

const val PROVIDERDDO_QUERYCONSTRAINT_DEVICEFUNCTIONDISPLAYOBJECTS: String = "DeviceFunctionDisplayObjects"

const val PROVIDERDDO_QUERYCONSTRAINT_ONLYCONNECTEDDEVICES: String = "OnlyConnectedDevices"

const val PROVIDERDDO_QUERYCONSTRAINT_DEVICEINTERFACES: String = "DeviceInterfaces"

const val E_FDPAIRING_NOCONNECTION: Int = -1882193919

const val E_FDPAIRING_HWFAILURE: Int = -1882193918

const val E_FDPAIRING_AUTHFAILURE: Int = -1882193917

const val E_FDPAIRING_CONNECTTIMEOUT: Int = -1882193916

const val E_FDPAIRING_TOOMANYCONNECTIONS: Int = -1882193915

const val E_FDPAIRING_AUTHNOTALLOWED: Int = -1882193914

const val E_FDPAIRING_IPBUSDISABLED: Int = -1882193913

const val E_FDPAIRING_NOPROFILES: Int = -1882193912

val LIBID_PNPXAssociation: CValue<GUID> get() = guidOf(0xcee8ccc9u, 0x4f6bu, 0x4469u, 0xa2355a22869eef03uL)

val FunctionDiscovery: CValue<GUID> get() = guidOf(0xc72be2ecu, 0x8e90u, 0x452cu, 0xb29aab8ff1c071fcuL)

val FunctionInstanceCollection: CValue<GUID> get() = guidOf(0xba818ce5u, 0xb55fu, 0x443fu, 0xad392fe89be6191fuL)

private fun abiIFunctionDiscovery_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIFunctionDiscovery_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFunctionDiscovery_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiIFunctionDiscovery_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIFunctionDiscovery_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIFunctionDiscovery_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

open class IFunctionDiscovery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInstanceCollection(pszCategory: CPointer<*>?, pszSubCategory: CPointer<*>?, fIncludeAllSubCategories: Int, ppIFunctionInstanceCollection: CPointer<*>?): Int = checkHresult(abiIFunctionDiscovery_3(ptr, pszCategory, pszSubCategory, fIncludeAllSubCategories, ppIFunctionInstanceCollection))
    fun GetInstanceCollection(pszCategory: CValuesRef<*>?, pszSubCategory: CValuesRef<*>?, fIncludeAllSubCategories: Int, ppIFunctionInstanceCollection: CValuesRef<*>?): Int = memScoped { GetInstanceCollection(pszCategory?.getPointer(this), pszSubCategory?.getPointer(this), fIncludeAllSubCategories, ppIFunctionInstanceCollection?.getPointer(this)) }
    fun GetInstance(pszFunctionInstanceIdentity: CPointer<*>?, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionDiscovery_4(ptr, pszFunctionInstanceIdentity, ppIFunctionInstance))
    fun GetInstance(pszFunctionInstanceIdentity: CValuesRef<*>?, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { GetInstance(pszFunctionInstanceIdentity?.getPointer(this), ppIFunctionInstance?.getPointer(this)) }
    fun CreateInstanceCollectionQuery(pszCategory: CPointer<*>?, pszSubCategory: CPointer<*>?, fIncludeAllSubCategories: Int, pIFunctionDiscoveryNotification: CPointer<*>?, pfdqcQueryContext: CPointer<*>?, ppIFunctionInstanceCollectionQuery: CPointer<*>?): Int = checkHresult(abiIFunctionDiscovery_5(ptr, pszCategory, pszSubCategory, fIncludeAllSubCategories, pIFunctionDiscoveryNotification, pfdqcQueryContext, ppIFunctionInstanceCollectionQuery))
    fun CreateInstanceCollectionQuery(pszCategory: CValuesRef<*>?, pszSubCategory: CValuesRef<*>?, fIncludeAllSubCategories: Int, pIFunctionDiscoveryNotification: CValuesRef<*>?, pfdqcQueryContext: CValuesRef<*>?, ppIFunctionInstanceCollectionQuery: CValuesRef<*>?): Int = memScoped { CreateInstanceCollectionQuery(pszCategory?.getPointer(this), pszSubCategory?.getPointer(this), fIncludeAllSubCategories, pIFunctionDiscoveryNotification?.getPointer(this), pfdqcQueryContext?.getPointer(this), ppIFunctionInstanceCollectionQuery?.getPointer(this)) }
    fun CreateInstanceQuery(pszFunctionInstanceIdentity: CPointer<*>?, pIFunctionDiscoveryNotification: CPointer<*>?, pfdqcQueryContext: CPointer<*>?, ppIFunctionInstanceQuery: CPointer<*>?): Int = checkHresult(abiIFunctionDiscovery_6(ptr, pszFunctionInstanceIdentity, pIFunctionDiscoveryNotification, pfdqcQueryContext, ppIFunctionInstanceQuery))
    fun CreateInstanceQuery(pszFunctionInstanceIdentity: CValuesRef<*>?, pIFunctionDiscoveryNotification: CValuesRef<*>?, pfdqcQueryContext: CValuesRef<*>?, ppIFunctionInstanceQuery: CValuesRef<*>?): Int = memScoped { CreateInstanceQuery(pszFunctionInstanceIdentity?.getPointer(this), pIFunctionDiscoveryNotification?.getPointer(this), pfdqcQueryContext?.getPointer(this), ppIFunctionInstanceQuery?.getPointer(this)) }
    fun AddInstance(enumSystemVisibility: Int, pszCategory: CPointer<*>?, pszSubCategory: CPointer<*>?, pszCategoryIdentity: CPointer<*>?, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionDiscovery_7(ptr, enumSystemVisibility, pszCategory, pszSubCategory, pszCategoryIdentity, ppIFunctionInstance))
    fun AddInstance(enumSystemVisibility: Int, pszCategory: CValuesRef<*>?, pszSubCategory: CValuesRef<*>?, pszCategoryIdentity: CValuesRef<*>?, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { AddInstance(enumSystemVisibility, pszCategory?.getPointer(this), pszSubCategory?.getPointer(this), pszCategoryIdentity?.getPointer(this), ppIFunctionInstance?.getPointer(this)) }
    fun RemoveInstance(enumSystemVisibility: Int, pszCategory: CPointer<*>?, pszSubCategory: CPointer<*>?, pszCategoryIdentity: CPointer<*>?): Int = checkHresult(abiIFunctionDiscovery_8(ptr, enumSystemVisibility, pszCategory, pszSubCategory, pszCategoryIdentity))
    fun RemoveInstance(enumSystemVisibility: Int, pszCategory: CValuesRef<*>?, pszSubCategory: CValuesRef<*>?, pszCategoryIdentity: CValuesRef<*>?): Int = memScoped { RemoveInstance(enumSystemVisibility, pszCategory?.getPointer(this), pszSubCategory?.getPointer(this), pszCategoryIdentity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4df99b70u, 0xe148u, 0x4432u, 0xb0044c9eeb535a5euL)
    }
}

interface IFunctionDiscoveryImpl {
    fun GetInstanceCollection(pszCategory: COpaquePointer?, pszSubCategory: COpaquePointer?, fIncludeAllSubCategories: Int, ppIFunctionInstanceCollection: COpaquePointer?): Int
    fun GetInstance(pszFunctionInstanceIdentity: COpaquePointer?, ppIFunctionInstance: COpaquePointer?): Int
    fun CreateInstanceCollectionQuery(pszCategory: COpaquePointer?, pszSubCategory: COpaquePointer?, fIncludeAllSubCategories: Int, pIFunctionDiscoveryNotification: COpaquePointer?, pfdqcQueryContext: COpaquePointer?, ppIFunctionInstanceCollectionQuery: COpaquePointer?): Int
    fun CreateInstanceQuery(pszFunctionInstanceIdentity: COpaquePointer?, pIFunctionDiscoveryNotification: COpaquePointer?, pfdqcQueryContext: COpaquePointer?, ppIFunctionInstanceQuery: COpaquePointer?): Int
    fun AddInstance(enumSystemVisibility: Int, pszCategory: COpaquePointer?, pszSubCategory: COpaquePointer?, pszCategoryIdentity: COpaquePointer?, ppIFunctionInstance: COpaquePointer?): Int
    fun RemoveInstance(enumSystemVisibility: Int, pszCategory: COpaquePointer?, pszSubCategory: COpaquePointer?, pszCategoryIdentity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4df99b70u, 0xe148u, 0x4432u, 0xb0044c9eeb535a5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4df99b70u, 0xe148u, 0x4432u, 0xb0044c9eeb535a5euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryImpl).GetInstanceCollection(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryImpl).GetInstance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryImpl).CreateInstanceCollectionQuery(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryImpl).CreateInstanceQuery(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryImpl).AddInstance(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryImpl).RemoveInstance(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIFunctionDiscoveryNotification_3(self: COpaquePointer?, a0: Int, a1: ULong, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), address(a2))

private fun abiIFunctionDiscoveryNotification_4(self: COpaquePointer?, a0: Int, a1: ULong, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), address(a2))

private fun abiIFunctionDiscoveryNotification_5(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2))

open class IFunctionDiscoveryNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUpdate(enumQueryUpdateAction: Int, fdqcQueryContext: ULong, pIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryNotification_3(ptr, enumQueryUpdateAction, fdqcQueryContext, pIFunctionInstance))
    fun OnUpdate(enumQueryUpdateAction: Int, fdqcQueryContext: ULong, pIFunctionInstance: CValuesRef<*>?): Int = memScoped { OnUpdate(enumQueryUpdateAction, fdqcQueryContext, pIFunctionInstance?.getPointer(this)) }
    fun OnError(hr: Int, fdqcQueryContext: ULong, pszProvider: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryNotification_4(ptr, hr, fdqcQueryContext, pszProvider))
    fun OnError(hr: Int, fdqcQueryContext: ULong, pszProvider: CValuesRef<*>?): Int = memScoped { OnError(hr, fdqcQueryContext, pszProvider?.getPointer(this)) }
    fun OnEvent(dwEventID: UInt, fdqcQueryContext: ULong, pszProvider: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryNotification_5(ptr, dwEventID, fdqcQueryContext, pszProvider))
    fun OnEvent(dwEventID: UInt, fdqcQueryContext: ULong, pszProvider: CValuesRef<*>?): Int = memScoped { OnEvent(dwEventID, fdqcQueryContext, pszProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f6c1ba8u, 0x5330u, 0x422eu, 0xa368572b244d3f87uL)
    }
}

interface IFunctionDiscoveryNotificationImpl {
    fun OnUpdate(enumQueryUpdateAction: Int, fdqcQueryContext: ULong, pIFunctionInstance: COpaquePointer?): Int
    fun OnError(hr: Int, fdqcQueryContext: ULong, pszProvider: COpaquePointer?): Int
    fun OnEvent(dwEventID: UInt, fdqcQueryContext: ULong, pszProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f6c1ba8u, 0x5330u, 0x422eu, 0xa368572b244d3f87uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f6c1ba8u, 0x5330u, 0x422eu, 0xa368572b244d3f87uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryNotificationImpl).OnUpdate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryNotificationImpl).OnError(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryNotificationImpl).OnEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFunctionDiscoveryProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIFunctionDiscoveryProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFunctionDiscoveryProvider_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFunctionDiscoveryProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIFunctionDiscoveryProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIFunctionDiscoveryProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIFunctionDiscoveryProvider_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIFunctionDiscoveryProvider_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

open class IFunctionDiscoveryProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pIFunctionDiscoveryProviderFactory: CPointer<*>?, pIFunctionDiscoveryNotification: CPointer<*>?, lcidUserDefault: UInt, pdwStgAccessCapabilities: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProvider_3(ptr, pIFunctionDiscoveryProviderFactory, pIFunctionDiscoveryNotification, lcidUserDefault, pdwStgAccessCapabilities))
    fun Initialize(pIFunctionDiscoveryProviderFactory: CValuesRef<*>?, pIFunctionDiscoveryNotification: CValuesRef<*>?, lcidUserDefault: UInt, pdwStgAccessCapabilities: CValuesRef<*>?): Int = memScoped { Initialize(pIFunctionDiscoveryProviderFactory?.getPointer(this), pIFunctionDiscoveryNotification?.getPointer(this), lcidUserDefault, pdwStgAccessCapabilities?.getPointer(this)) }
    fun Query(pIFunctionDiscoveryProviderQuery: CPointer<*>?, ppIFunctionInstanceCollection: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProvider_4(ptr, pIFunctionDiscoveryProviderQuery, ppIFunctionInstanceCollection))
    fun Query(pIFunctionDiscoveryProviderQuery: CValuesRef<*>?, ppIFunctionInstanceCollection: CValuesRef<*>?): Int = memScoped { Query(pIFunctionDiscoveryProviderQuery?.getPointer(this), ppIFunctionInstanceCollection?.getPointer(this)) }
    fun EndQuery(): Int = checkHresult(abiIFunctionDiscoveryProvider_5(ptr))
    fun InstancePropertyStoreValidateAccess(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, dwStgAccess: UInt): Int = checkHresult(abiIFunctionDiscoveryProvider_6(ptr, pIFunctionInstance, iProviderInstanceContext, dwStgAccess))
    fun InstancePropertyStoreValidateAccess(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, dwStgAccess: UInt): Int = memScoped { InstancePropertyStoreValidateAccess(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, dwStgAccess) }
    fun InstancePropertyStoreOpen(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, dwStgAccess: UInt, ppIPropertyStore: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProvider_7(ptr, pIFunctionInstance, iProviderInstanceContext, dwStgAccess, ppIPropertyStore))
    fun InstancePropertyStoreOpen(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, dwStgAccess: UInt, ppIPropertyStore: CValuesRef<*>?): Int = memScoped { InstancePropertyStoreOpen(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, dwStgAccess, ppIPropertyStore?.getPointer(this)) }
    fun InstancePropertyStoreFlush(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long): Int = checkHresult(abiIFunctionDiscoveryProvider_8(ptr, pIFunctionInstance, iProviderInstanceContext))
    fun InstancePropertyStoreFlush(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long): Int = memScoped { InstancePropertyStoreFlush(pIFunctionInstance?.getPointer(this), iProviderInstanceContext) }
    fun InstanceQueryService(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, guidService: CPointer<*>?, riid: CPointer<*>?, ppIUnknown: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProvider_9(ptr, pIFunctionInstance, iProviderInstanceContext, guidService, riid, ppIUnknown))
    fun InstanceQueryService(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, guidService: CValuesRef<*>?, riid: CValuesRef<*>?, ppIUnknown: CValuesRef<*>?): Int = memScoped { InstanceQueryService(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, guidService?.getPointer(this), riid?.getPointer(this), ppIUnknown?.getPointer(this)) }
    fun InstanceReleased(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long): Int = checkHresult(abiIFunctionDiscoveryProvider_10(ptr, pIFunctionInstance, iProviderInstanceContext))
    fun InstanceReleased(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long): Int = memScoped { InstanceReleased(pIFunctionInstance?.getPointer(this), iProviderInstanceContext) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcde394fu, 0x1478u, 0x4813u, 0xa402f6fb10657222uL)
    }
}

interface IFunctionDiscoveryProviderImpl {
    fun Initialize(pIFunctionDiscoveryProviderFactory: COpaquePointer?, pIFunctionDiscoveryNotification: COpaquePointer?, lcidUserDefault: UInt, pdwStgAccessCapabilities: COpaquePointer?): Int
    fun Query(pIFunctionDiscoveryProviderQuery: COpaquePointer?, ppIFunctionInstanceCollection: COpaquePointer?): Int
    fun EndQuery(): Int
    fun InstancePropertyStoreValidateAccess(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, dwStgAccess: UInt): Int
    fun InstancePropertyStoreOpen(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, dwStgAccess: UInt, ppIPropertyStore: COpaquePointer?): Int
    fun InstancePropertyStoreFlush(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long): Int
    fun InstanceQueryService(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, guidService: COpaquePointer?, riid: COpaquePointer?, ppIUnknown: COpaquePointer?): Int
    fun InstanceReleased(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcde394fu, 0x1478u, 0x4813u, 0xa402f6fb10657222uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcde394fu, 0x1478u, 0x4813u, 0xa402f6fb10657222uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).Initialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).Query(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).EndQuery() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: UInt -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).InstancePropertyStoreValidateAccess(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).InstancePropertyStoreOpen(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).InstancePropertyStoreFlush(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).InstanceQueryService(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IFunctionDiscoveryProviderImpl).InstanceReleased(a0, a1) } },
            ))
        }
    }
}

private fun abiIFunctionDiscoveryProviderFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFunctionDiscoveryProviderFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4), address(a5))

private fun abiIFunctionDiscoveryProviderFactory_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFunctionDiscoveryProviderFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePropertyStore(ppIPropertyStore: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderFactory_3(ptr, ppIPropertyStore))
    fun CreatePropertyStore(ppIPropertyStore: CValuesRef<*>?): Int = memScoped { CreatePropertyStore(ppIPropertyStore?.getPointer(this)) }
    fun CreateInstance(pszSubCategory: CPointer<*>?, pszProviderInstanceIdentity: CPointer<*>?, iProviderInstanceContext: Long, pIPropertyStore: CPointer<*>?, pIFunctionDiscoveryProvider: CPointer<*>?, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderFactory_4(ptr, pszSubCategory, pszProviderInstanceIdentity, iProviderInstanceContext, pIPropertyStore, pIFunctionDiscoveryProvider, ppIFunctionInstance))
    fun CreateInstance(pszSubCategory: CValuesRef<*>?, pszProviderInstanceIdentity: CValuesRef<*>?, iProviderInstanceContext: Long, pIPropertyStore: CValuesRef<*>?, pIFunctionDiscoveryProvider: CValuesRef<*>?, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { CreateInstance(pszSubCategory?.getPointer(this), pszProviderInstanceIdentity?.getPointer(this), iProviderInstanceContext, pIPropertyStore?.getPointer(this), pIFunctionDiscoveryProvider?.getPointer(this), ppIFunctionInstance?.getPointer(this)) }
    fun CreateFunctionInstanceCollection(ppIFunctionInstanceCollection: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderFactory_5(ptr, ppIFunctionInstanceCollection))
    fun CreateFunctionInstanceCollection(ppIFunctionInstanceCollection: CValuesRef<*>?): Int = memScoped { CreateFunctionInstanceCollection(ppIFunctionInstanceCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86443ff0u, 0x1ad5u, 0x4e68u, 0xa45a40c2c329de3buL)
    }
}

interface IFunctionDiscoveryProviderFactoryImpl {
    fun CreatePropertyStore(ppIPropertyStore: COpaquePointer?): Int
    fun CreateInstance(pszSubCategory: COpaquePointer?, pszProviderInstanceIdentity: COpaquePointer?, iProviderInstanceContext: Long, pIPropertyStore: COpaquePointer?, pIFunctionDiscoveryProvider: COpaquePointer?, ppIFunctionInstance: COpaquePointer?): Int
    fun CreateFunctionInstanceCollection(ppIFunctionInstanceCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86443ff0u, 0x1ad5u, 0x4e68u, 0xa45a40c2c329de3buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86443ff0u, 0x1ad5u, 0x4e68u, 0xa45a40c2c329de3buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderFactoryImpl).CreatePropertyStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderFactoryImpl).CreateInstance(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderFactoryImpl).CreateFunctionInstanceCollection(a0) } },
            ))
        }
    }
}

private fun abiIFunctionDiscoveryProviderQuery_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFunctionDiscoveryProviderQuery_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFunctionDiscoveryProviderQuery_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFunctionDiscoveryProviderQuery_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFunctionDiscoveryProviderQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsInstanceQuery(pisInstanceQuery: CPointer<*>?, ppszConstraintValue: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderQuery_3(ptr, pisInstanceQuery, ppszConstraintValue))
    fun IsInstanceQuery(pisInstanceQuery: CValuesRef<*>?, ppszConstraintValue: CValuesRef<*>?): Int = memScoped { IsInstanceQuery(pisInstanceQuery?.getPointer(this), ppszConstraintValue?.getPointer(this)) }
    fun IsSubcategoryQuery(pisSubcategoryQuery: CPointer<*>?, ppszConstraintValue: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderQuery_4(ptr, pisSubcategoryQuery, ppszConstraintValue))
    fun IsSubcategoryQuery(pisSubcategoryQuery: CValuesRef<*>?, ppszConstraintValue: CValuesRef<*>?): Int = memScoped { IsSubcategoryQuery(pisSubcategoryQuery?.getPointer(this), ppszConstraintValue?.getPointer(this)) }
    fun GetQueryConstraints(ppIProviderQueryConstraints: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderQuery_5(ptr, ppIProviderQueryConstraints))
    fun GetQueryConstraints(ppIProviderQueryConstraints: CValuesRef<*>?): Int = memScoped { GetQueryConstraints(ppIProviderQueryConstraints?.getPointer(this)) }
    fun GetPropertyConstraints(ppIProviderPropertyConstraints: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryProviderQuery_6(ptr, ppIProviderPropertyConstraints))
    fun GetPropertyConstraints(ppIProviderPropertyConstraints: CValuesRef<*>?): Int = memScoped { GetPropertyConstraints(ppIProviderPropertyConstraints?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6876ea98u, 0xbaecu, 0x46dbu, 0xbc2075a76e267a3auL)
    }
}

interface IFunctionDiscoveryProviderQueryImpl {
    fun IsInstanceQuery(pisInstanceQuery: COpaquePointer?, ppszConstraintValue: COpaquePointer?): Int
    fun IsSubcategoryQuery(pisSubcategoryQuery: COpaquePointer?, ppszConstraintValue: COpaquePointer?): Int
    fun GetQueryConstraints(ppIProviderQueryConstraints: COpaquePointer?): Int
    fun GetPropertyConstraints(ppIProviderPropertyConstraints: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6876ea98u, 0xbaecu, 0x46dbu, 0xbc2075a76e267a3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6876ea98u, 0xbaecu, 0x46dbu, 0xbc2075a76e267a3auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderQueryImpl).IsInstanceQuery(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderQueryImpl).IsSubcategoryQuery(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderQueryImpl).GetQueryConstraints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryProviderQueryImpl).GetPropertyConstraints(a0) } },
            ))
        }
    }
}

private fun abiIFunctionDiscoveryServiceProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IFunctionDiscoveryServiceProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pIFunctionInstance: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIFunctionDiscoveryServiceProvider_3(ptr, pIFunctionInstance, riid, ppv))
    fun Initialize(pIFunctionInstance: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Initialize(pIFunctionInstance?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c81ed02u, 0x1b04u, 0x43f2u, 0xa45169966cbcd1c2uL)
    }
}

interface IFunctionDiscoveryServiceProviderImpl {
    fun Initialize(pIFunctionInstance: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c81ed02u, 0x1b04u, 0x43f2u, 0xa45169966cbcd1c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c81ed02u, 0x1b04u, 0x43f2u, 0xa45169966cbcd1c2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFunctionDiscoveryServiceProviderImpl).Initialize(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFunctionInstance_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFunctionInstance_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFunctionInstance_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFunctionInstance_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFunctionInstance(ptr: COpaquePointer) : windows.win32.system.com.IServiceProvider(ptr) {
    fun GetID(ppszCoMemIdentity: CPointer<*>?): Int = checkHresult(abiIFunctionInstance_4(ptr, ppszCoMemIdentity))
    fun GetID(ppszCoMemIdentity: CValuesRef<*>?): Int = memScoped { GetID(ppszCoMemIdentity?.getPointer(this)) }
    fun GetProviderInstanceID(ppszCoMemProviderInstanceIdentity: CPointer<*>?): Int = checkHresult(abiIFunctionInstance_5(ptr, ppszCoMemProviderInstanceIdentity))
    fun GetProviderInstanceID(ppszCoMemProviderInstanceIdentity: CValuesRef<*>?): Int = memScoped { GetProviderInstanceID(ppszCoMemProviderInstanceIdentity?.getPointer(this)) }
    fun OpenPropertyStore(dwStgAccess: UInt, ppIPropertyStore: CPointer<*>?): Int = checkHresult(abiIFunctionInstance_6(ptr, dwStgAccess, ppIPropertyStore))
    fun OpenPropertyStore(dwStgAccess: UInt, ppIPropertyStore: CValuesRef<*>?): Int = memScoped { OpenPropertyStore(dwStgAccess, ppIPropertyStore?.getPointer(this)) }
    fun GetCategory(ppszCoMemCategory: CPointer<*>?, ppszCoMemSubCategory: CPointer<*>?): Int = checkHresult(abiIFunctionInstance_7(ptr, ppszCoMemCategory, ppszCoMemSubCategory))
    fun GetCategory(ppszCoMemCategory: CValuesRef<*>?, ppszCoMemSubCategory: CValuesRef<*>?): Int = memScoped { GetCategory(ppszCoMemCategory?.getPointer(this), ppszCoMemSubCategory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33591c10u, 0xbedu, 0x4f02u, 0xb0ab1530d5533ee9uL)
    }
}

interface IFunctionInstanceImpl : windows.win32.system.com.IServiceProviderImpl {
    fun GetID(ppszCoMemIdentity: COpaquePointer?): Int
    fun GetProviderInstanceID(ppszCoMemProviderInstanceIdentity: COpaquePointer?): Int
    fun OpenPropertyStore(dwStgAccess: UInt, ppIPropertyStore: COpaquePointer?): Int
    fun GetCategory(ppszCoMemCategory: COpaquePointer?, ppszCoMemSubCategory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33591c10u, 0xbedu, 0x4f02u, 0xb0ab1530d5533ee9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33591c10u, 0xbedu, 0x4f02u, 0xb0ab1530d5533ee9uL), guidOf(0x6d5140c1u, 0x7436u, 0x11ceu, 0x803400aa006009fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceImpl).QueryService(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceImpl).GetProviderInstanceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceImpl).OpenPropertyStore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceImpl).GetCategory(a0, a1) } },
            ))
        }
    }
}

private fun abiIFunctionInstanceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFunctionInstanceCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFunctionInstanceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFunctionInstanceCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFunctionInstanceCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFunctionInstanceCollection_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFunctionInstanceCollection_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFunctionInstanceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollection_3(ptr, pdwCount))
    fun GetCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(pdwCount?.getPointer(this)) }
    fun Get(pszInstanceIdentity: CPointer<*>?, pdwIndex: CPointer<*>?, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollection_4(ptr, pszInstanceIdentity, pdwIndex, ppIFunctionInstance))
    fun Get(pszInstanceIdentity: CValuesRef<*>?, pdwIndex: CValuesRef<*>?, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { Get(pszInstanceIdentity?.getPointer(this), pdwIndex?.getPointer(this), ppIFunctionInstance?.getPointer(this)) }
    fun Item(dwIndex: UInt, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollection_5(ptr, dwIndex, ppIFunctionInstance))
    fun Item(dwIndex: UInt, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { Item(dwIndex, ppIFunctionInstance?.getPointer(this)) }
    fun Add(pIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollection_6(ptr, pIFunctionInstance))
    fun Add(pIFunctionInstance: CValuesRef<*>?): Int = memScoped { Add(pIFunctionInstance?.getPointer(this)) }
    fun Remove(dwIndex: UInt, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollection_7(ptr, dwIndex, ppIFunctionInstance))
    fun Remove(dwIndex: UInt, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { Remove(dwIndex, ppIFunctionInstance?.getPointer(this)) }
    fun Delete(dwIndex: UInt): Int = checkHresult(abiIFunctionInstanceCollection_8(ptr, dwIndex))
    fun DeleteAll(): Int = checkHresult(abiIFunctionInstanceCollection_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0a3d895u, 0x855cu, 0x42a2u, 0x948d2f97d450ecb1uL)
    }
}

interface IFunctionInstanceCollectionImpl {
    fun GetCount(pdwCount: COpaquePointer?): Int
    fun Get(pszInstanceIdentity: COpaquePointer?, pdwIndex: COpaquePointer?, ppIFunctionInstance: COpaquePointer?): Int
    fun Item(dwIndex: UInt, ppIFunctionInstance: COpaquePointer?): Int
    fun Add(pIFunctionInstance: COpaquePointer?): Int
    fun Remove(dwIndex: UInt, ppIFunctionInstance: COpaquePointer?): Int
    fun Delete(dwIndex: UInt): Int
    fun DeleteAll(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0a3d895u, 0x855cu, 0x42a2u, 0x948d2f97d450ecb1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0a3d895u, 0x855cu, 0x42a2u, 0x948d2f97d450ecb1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionImpl).Get(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IFunctionInstanceCollectionImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionImpl).DeleteAll() } },
            ))
        }
    }
}

private fun abiIFunctionInstanceCollectionQuery_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFunctionInstanceCollectionQuery_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIFunctionInstanceCollectionQuery_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFunctionInstanceCollectionQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddQueryConstraint(pszConstraintName: CPointer<*>?, pszConstraintValue: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollectionQuery_3(ptr, pszConstraintName, pszConstraintValue))
    fun AddQueryConstraint(pszConstraintName: CValuesRef<*>?, pszConstraintValue: CValuesRef<*>?): Int = memScoped { AddQueryConstraint(pszConstraintName?.getPointer(this), pszConstraintValue?.getPointer(this)) }
    fun AddPropertyConstraint(Key: CPointer<*>?, pv: CPointer<*>?, enumPropertyConstraint: Int): Int = checkHresult(abiIFunctionInstanceCollectionQuery_4(ptr, Key, pv, enumPropertyConstraint))
    fun AddPropertyConstraint(Key: CValuesRef<*>?, pv: CValuesRef<*>?, enumPropertyConstraint: Int): Int = memScoped { AddPropertyConstraint(Key?.getPointer(this), pv?.getPointer(this), enumPropertyConstraint) }
    fun Execute(ppIFunctionInstanceCollection: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceCollectionQuery_5(ptr, ppIFunctionInstanceCollection))
    fun Execute(ppIFunctionInstanceCollection: CValuesRef<*>?): Int = memScoped { Execute(ppIFunctionInstanceCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57cc6fd2u, 0xc09au, 0x4289u, 0xbb7225f04142058euL)
    }
}

interface IFunctionInstanceCollectionQueryImpl {
    fun AddQueryConstraint(pszConstraintName: COpaquePointer?, pszConstraintValue: COpaquePointer?): Int
    fun AddPropertyConstraint(Key: COpaquePointer?, pv: COpaquePointer?, enumPropertyConstraint: Int): Int
    fun Execute(ppIFunctionInstanceCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57cc6fd2u, 0xc09au, 0x4289u, 0xbb7225f04142058euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57cc6fd2u, 0xc09au, 0x4289u, 0xbb7225f04142058euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionQueryImpl).AddQueryConstraint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IFunctionInstanceCollectionQueryImpl).AddPropertyConstraint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceCollectionQueryImpl).Execute(a0) } },
            ))
        }
    }
}

private fun abiIFunctionInstanceQuery_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFunctionInstanceQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Execute(ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIFunctionInstanceQuery_3(ptr, ppIFunctionInstance))
    fun Execute(ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { Execute(ppIFunctionInstance?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6242bc6bu, 0x90ecu, 0x4b37u, 0xbb46e229fd84ed95uL)
    }
}

interface IFunctionInstanceQueryImpl {
    fun Execute(ppIFunctionInstance: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6242bc6bu, 0x90ecu, 0x4b37u, 0xbb46e229fd84ed95uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6242bc6bu, 0x90ecu, 0x4b37u, 0xbb46e229fd84ed95uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFunctionInstanceQueryImpl).Execute(a0) } },
            ))
        }
    }
}

private fun abiIPNPXAssociation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPNPXAssociation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPNPXAssociation_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPNPXAssociation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Associate(pszSubcategory: CPointer<*>?): Int = checkHresult(abiIPNPXAssociation_3(ptr, pszSubcategory))
    fun Associate(pszSubcategory: CValuesRef<*>?): Int = memScoped { Associate(pszSubcategory?.getPointer(this)) }
    fun Unassociate(pszSubcategory: CPointer<*>?): Int = checkHresult(abiIPNPXAssociation_4(ptr, pszSubcategory))
    fun Unassociate(pszSubcategory: CValuesRef<*>?): Int = memScoped { Unassociate(pszSubcategory?.getPointer(this)) }
    fun Delete(pszSubcategory: CPointer<*>?): Int = checkHresult(abiIPNPXAssociation_5(ptr, pszSubcategory))
    fun Delete(pszSubcategory: CValuesRef<*>?): Int = memScoped { Delete(pszSubcategory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd7e521u, 0x4da6u, 0x42d5u, 0x81ba1981b6b94075uL)
    }
}

interface IPNPXAssociationImpl {
    fun Associate(pszSubcategory: COpaquePointer?): Int
    fun Unassociate(pszSubcategory: COpaquePointer?): Int
    fun Delete(pszSubcategory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd7e521u, 0x4da6u, 0x42d5u, 0x81ba1981b6b94075uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd7e521u, 0x4da6u, 0x42d5u, 0x81ba1981b6b94075uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPNPXAssociationImpl).Associate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPNPXAssociationImpl).Unassociate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPNPXAssociationImpl).Delete(a0) } },
            ))
        }
    }
}

private fun abiIPNPXDeviceAssociation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPNPXDeviceAssociation_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPNPXDeviceAssociation_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPNPXDeviceAssociation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Associate(pszSubCategory: CPointer<*>?, pIFunctionDiscoveryNotification: CPointer<*>?): Int = checkHresult(abiIPNPXDeviceAssociation_3(ptr, pszSubCategory, pIFunctionDiscoveryNotification))
    fun Associate(pszSubCategory: CValuesRef<*>?, pIFunctionDiscoveryNotification: CValuesRef<*>?): Int = memScoped { Associate(pszSubCategory?.getPointer(this), pIFunctionDiscoveryNotification?.getPointer(this)) }
    fun Unassociate(pszSubCategory: CPointer<*>?, pIFunctionDiscoveryNotification: CPointer<*>?): Int = checkHresult(abiIPNPXDeviceAssociation_4(ptr, pszSubCategory, pIFunctionDiscoveryNotification))
    fun Unassociate(pszSubCategory: CValuesRef<*>?, pIFunctionDiscoveryNotification: CValuesRef<*>?): Int = memScoped { Unassociate(pszSubCategory?.getPointer(this), pIFunctionDiscoveryNotification?.getPointer(this)) }
    fun Delete(pszSubcategory: CPointer<*>?, pIFunctionDiscoveryNotification: CPointer<*>?): Int = checkHresult(abiIPNPXDeviceAssociation_5(ptr, pszSubcategory, pIFunctionDiscoveryNotification))
    fun Delete(pszSubcategory: CValuesRef<*>?, pIFunctionDiscoveryNotification: CValuesRef<*>?): Int = memScoped { Delete(pszSubcategory?.getPointer(this), pIFunctionDiscoveryNotification?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeed366d0u, 0x35b8u, 0x4fc5u, 0x8d207e5bd31f6deduL)
    }
}

interface IPNPXDeviceAssociationImpl {
    fun Associate(pszSubCategory: COpaquePointer?, pIFunctionDiscoveryNotification: COpaquePointer?): Int
    fun Unassociate(pszSubCategory: COpaquePointer?, pIFunctionDiscoveryNotification: COpaquePointer?): Int
    fun Delete(pszSubcategory: COpaquePointer?, pIFunctionDiscoveryNotification: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeed366d0u, 0x35b8u, 0x4fc5u, 0x8d207e5bd31f6deduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeed366d0u, 0x35b8u, 0x4fc5u, 0x8d207e5bd31f6deduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPNPXDeviceAssociationImpl).Associate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPNPXDeviceAssociationImpl).Unassociate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPNPXDeviceAssociationImpl).Delete(a0, a1) } },
            ))
        }
    }
}

private fun abiIPropertyStoreCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyStoreCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPropertyStoreCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyStoreCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyStoreCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyStoreCollection_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPropertyStoreCollection_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPropertyStoreCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCollection_3(ptr, pdwCount))
    fun GetCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(pdwCount?.getPointer(this)) }
    fun Get(pszInstanceIdentity: CPointer<*>?, pdwIndex: CPointer<*>?, ppIPropertyStore: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCollection_4(ptr, pszInstanceIdentity, pdwIndex, ppIPropertyStore))
    fun Get(pszInstanceIdentity: CValuesRef<*>?, pdwIndex: CValuesRef<*>?, ppIPropertyStore: CValuesRef<*>?): Int = memScoped { Get(pszInstanceIdentity?.getPointer(this), pdwIndex?.getPointer(this), ppIPropertyStore?.getPointer(this)) }
    fun Item(dwIndex: UInt, ppIPropertyStore: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCollection_5(ptr, dwIndex, ppIPropertyStore))
    fun Item(dwIndex: UInt, ppIPropertyStore: CValuesRef<*>?): Int = memScoped { Item(dwIndex, ppIPropertyStore?.getPointer(this)) }
    fun Add(pIPropertyStore: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCollection_6(ptr, pIPropertyStore))
    fun Add(pIPropertyStore: CValuesRef<*>?): Int = memScoped { Add(pIPropertyStore?.getPointer(this)) }
    fun Remove(dwIndex: UInt, pIPropertyStore: CPointer<*>?): Int = checkHresult(abiIPropertyStoreCollection_7(ptr, dwIndex, pIPropertyStore))
    fun Remove(dwIndex: UInt, pIPropertyStore: CValuesRef<*>?): Int = memScoped { Remove(dwIndex, pIPropertyStore?.getPointer(this)) }
    fun Delete(dwIndex: UInt): Int = checkHresult(abiIPropertyStoreCollection_8(ptr, dwIndex))
    fun DeleteAll(): Int = checkHresult(abiIPropertyStoreCollection_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd14d9c30u, 0x12d2u, 0x42d8u, 0xbce4c60c2bb226fauL)
    }
}

interface IPropertyStoreCollectionImpl {
    fun GetCount(pdwCount: COpaquePointer?): Int
    fun Get(pszInstanceIdentity: COpaquePointer?, pdwIndex: COpaquePointer?, ppIPropertyStore: COpaquePointer?): Int
    fun Item(dwIndex: UInt, ppIPropertyStore: COpaquePointer?): Int
    fun Add(pIPropertyStore: COpaquePointer?): Int
    fun Remove(dwIndex: UInt, pIPropertyStore: COpaquePointer?): Int
    fun Delete(dwIndex: UInt): Int
    fun DeleteAll(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd14d9c30u, 0x12d2u, 0x42d8u, 0xbce4c60c2bb226fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd14d9c30u, 0x12d2u, 0x42d8u, 0xbce4c60c2bb226fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCollectionImpl).Get(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCollectionImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCollectionImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPropertyStoreCollectionImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyStoreCollectionImpl).DeleteAll() } },
            ))
        }
    }
}

private fun abiIProviderProperties_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIProviderProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIProviderProperties_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIProviderProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IProviderProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, pdwCount: CPointer<*>?): Int = checkHresult(abiIProviderProperties_3(ptr, pIFunctionInstance, iProviderInstanceContext, pdwCount))
    fun GetCount(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, pdwCount?.getPointer(this)) }
    fun GetAt(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, dwIndex: UInt, pKey: CPointer<*>?): Int = checkHresult(abiIProviderProperties_4(ptr, pIFunctionInstance, iProviderInstanceContext, dwIndex, pKey))
    fun GetAt(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, dwIndex: UInt, pKey: CValuesRef<*>?): Int = memScoped { GetAt(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, dwIndex, pKey?.getPointer(this)) }
    fun GetValue(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, Key: CPointer<*>?, ppropVar: CPointer<*>?): Int = checkHresult(abiIProviderProperties_5(ptr, pIFunctionInstance, iProviderInstanceContext, Key, ppropVar))
    fun GetValue(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, Key: CValuesRef<*>?, ppropVar: CValuesRef<*>?): Int = memScoped { GetValue(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, Key?.getPointer(this), ppropVar?.getPointer(this)) }
    fun SetValue(pIFunctionInstance: CPointer<*>?, iProviderInstanceContext: Long, Key: CPointer<*>?, ppropVar: CPointer<*>?): Int = checkHresult(abiIProviderProperties_6(ptr, pIFunctionInstance, iProviderInstanceContext, Key, ppropVar))
    fun SetValue(pIFunctionInstance: CValuesRef<*>?, iProviderInstanceContext: Long, Key: CValuesRef<*>?, ppropVar: CValuesRef<*>?): Int = memScoped { SetValue(pIFunctionInstance?.getPointer(this), iProviderInstanceContext, Key?.getPointer(this), ppropVar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf986ea6u, 0x3b5fu, 0x4c5fu, 0xb88a2f8b20ceef17uL)
    }
}

interface IProviderPropertiesImpl {
    fun GetCount(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, pdwCount: COpaquePointer?): Int
    fun GetAt(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, dwIndex: UInt, pKey: COpaquePointer?): Int
    fun GetValue(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, Key: COpaquePointer?, ppropVar: COpaquePointer?): Int
    fun SetValue(pIFunctionInstance: COpaquePointer?, iProviderInstanceContext: Long, Key: COpaquePointer?, ppropVar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf986ea6u, 0x3b5fu, 0x4c5fu, 0xb88a2f8b20ceef17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf986ea6u, 0x3b5fu, 0x4c5fu, 0xb88a2f8b20ceef17uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IProviderPropertiesImpl).GetCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IProviderPropertiesImpl).GetAt(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IProviderPropertiesImpl).GetValue(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IProviderPropertiesImpl).SetValue(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIProviderPropertyConstraintCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderPropertyConstraintCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProviderPropertyConstraintCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIProviderPropertyConstraintCollection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProviderPropertyConstraintCollection_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIProviderPropertyConstraintCollection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IProviderPropertyConstraintCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIProviderPropertyConstraintCollection_3(ptr, pdwCount))
    fun GetCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(pdwCount?.getPointer(this)) }
    fun Get(Key: CPointer<*>?, pPropVar: CPointer<*>?, pdwPropertyConstraint: CPointer<*>?): Int = checkHresult(abiIProviderPropertyConstraintCollection_4(ptr, Key, pPropVar, pdwPropertyConstraint))
    fun Get(Key: CValuesRef<*>?, pPropVar: CValuesRef<*>?, pdwPropertyConstraint: CValuesRef<*>?): Int = memScoped { Get(Key?.getPointer(this), pPropVar?.getPointer(this), pdwPropertyConstraint?.getPointer(this)) }
    fun Item(dwIndex: UInt, pKey: CPointer<*>?, pPropVar: CPointer<*>?, pdwPropertyConstraint: CPointer<*>?): Int = checkHresult(abiIProviderPropertyConstraintCollection_5(ptr, dwIndex, pKey, pPropVar, pdwPropertyConstraint))
    fun Item(dwIndex: UInt, pKey: CValuesRef<*>?, pPropVar: CValuesRef<*>?, pdwPropertyConstraint: CValuesRef<*>?): Int = memScoped { Item(dwIndex, pKey?.getPointer(this), pPropVar?.getPointer(this), pdwPropertyConstraint?.getPointer(this)) }
    fun Next(pKey: CPointer<*>?, pPropVar: CPointer<*>?, pdwPropertyConstraint: CPointer<*>?): Int = checkHresult(abiIProviderPropertyConstraintCollection_6(ptr, pKey, pPropVar, pdwPropertyConstraint))
    fun Next(pKey: CValuesRef<*>?, pPropVar: CValuesRef<*>?, pdwPropertyConstraint: CValuesRef<*>?): Int = memScoped { Next(pKey?.getPointer(this), pPropVar?.getPointer(this), pdwPropertyConstraint?.getPointer(this)) }
    fun Skip(): Int = checkHresult(abiIProviderPropertyConstraintCollection_7(ptr))
    fun Reset(): Int = checkHresult(abiIProviderPropertyConstraintCollection_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4fae42fu, 0x5778u, 0x4a13u, 0x8540b5fd8c1398dduL)
    }
}

interface IProviderPropertyConstraintCollectionImpl {
    fun GetCount(pdwCount: COpaquePointer?): Int
    fun Get(Key: COpaquePointer?, pPropVar: COpaquePointer?, pdwPropertyConstraint: COpaquePointer?): Int
    fun Item(dwIndex: UInt, pKey: COpaquePointer?, pPropVar: COpaquePointer?, pdwPropertyConstraint: COpaquePointer?): Int
    fun Next(pKey: COpaquePointer?, pPropVar: COpaquePointer?, pdwPropertyConstraint: COpaquePointer?): Int
    fun Skip(): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4fae42fu, 0x5778u, 0x4a13u, 0x8540b5fd8c1398dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4fae42fu, 0x5778u, 0x4a13u, 0x8540b5fd8c1398dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProviderPropertyConstraintCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IProviderPropertyConstraintCollectionImpl).Get(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IProviderPropertyConstraintCollectionImpl).Item(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IProviderPropertyConstraintCollectionImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IProviderPropertyConstraintCollectionImpl).Skip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IProviderPropertyConstraintCollectionImpl).Reset() } },
            ))
        }
    }
}

private fun abiIProviderPublishing_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIProviderPublishing_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IProviderPublishing(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstance(enumVisibilityFlags: Int, pszSubCategory: CPointer<*>?, pszProviderInstanceIdentity: CPointer<*>?, ppIFunctionInstance: CPointer<*>?): Int = checkHresult(abiIProviderPublishing_3(ptr, enumVisibilityFlags, pszSubCategory, pszProviderInstanceIdentity, ppIFunctionInstance))
    fun CreateInstance(enumVisibilityFlags: Int, pszSubCategory: CValuesRef<*>?, pszProviderInstanceIdentity: CValuesRef<*>?, ppIFunctionInstance: CValuesRef<*>?): Int = memScoped { CreateInstance(enumVisibilityFlags, pszSubCategory?.getPointer(this), pszProviderInstanceIdentity?.getPointer(this), ppIFunctionInstance?.getPointer(this)) }
    fun RemoveInstance(enumVisibilityFlags: Int, pszSubCategory: CPointer<*>?, pszProviderInstanceIdentity: CPointer<*>?): Int = checkHresult(abiIProviderPublishing_4(ptr, enumVisibilityFlags, pszSubCategory, pszProviderInstanceIdentity))
    fun RemoveInstance(enumVisibilityFlags: Int, pszSubCategory: CValuesRef<*>?, pszProviderInstanceIdentity: CValuesRef<*>?): Int = memScoped { RemoveInstance(enumVisibilityFlags, pszSubCategory?.getPointer(this), pszProviderInstanceIdentity?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1b9a04u, 0x206cu, 0x4a05u, 0xa0c81635a21a2b7cuL)
    }
}

interface IProviderPublishingImpl {
    fun CreateInstance(enumVisibilityFlags: Int, pszSubCategory: COpaquePointer?, pszProviderInstanceIdentity: COpaquePointer?, ppIFunctionInstance: COpaquePointer?): Int
    fun RemoveInstance(enumVisibilityFlags: Int, pszSubCategory: COpaquePointer?, pszProviderInstanceIdentity: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1b9a04u, 0x206cu, 0x4a05u, 0xa0c81635a21a2b7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd1b9a04u, 0x206cu, 0x4a05u, 0xa0c81635a21a2b7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IProviderPublishingImpl).CreateInstance(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IProviderPublishingImpl).RemoveInstance(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIProviderQueryConstraintCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderQueryConstraintCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProviderQueryConstraintCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIProviderQueryConstraintCollection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProviderQueryConstraintCollection_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIProviderQueryConstraintCollection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IProviderQueryConstraintCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pdwCount: CPointer<*>?): Int = checkHresult(abiIProviderQueryConstraintCollection_3(ptr, pdwCount))
    fun GetCount(pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(pdwCount?.getPointer(this)) }
    fun Get(pszConstraintName: CPointer<*>?, ppszConstraintValue: CPointer<*>?): Int = checkHresult(abiIProviderQueryConstraintCollection_4(ptr, pszConstraintName, ppszConstraintValue))
    fun Get(pszConstraintName: CValuesRef<*>?, ppszConstraintValue: CValuesRef<*>?): Int = memScoped { Get(pszConstraintName?.getPointer(this), ppszConstraintValue?.getPointer(this)) }
    fun Item(dwIndex: UInt, ppszConstraintName: CPointer<*>?, ppszConstraintValue: CPointer<*>?): Int = checkHresult(abiIProviderQueryConstraintCollection_5(ptr, dwIndex, ppszConstraintName, ppszConstraintValue))
    fun Item(dwIndex: UInt, ppszConstraintName: CValuesRef<*>?, ppszConstraintValue: CValuesRef<*>?): Int = memScoped { Item(dwIndex, ppszConstraintName?.getPointer(this), ppszConstraintValue?.getPointer(this)) }
    fun Next(ppszConstraintName: CPointer<*>?, ppszConstraintValue: CPointer<*>?): Int = checkHresult(abiIProviderQueryConstraintCollection_6(ptr, ppszConstraintName, ppszConstraintValue))
    fun Next(ppszConstraintName: CValuesRef<*>?, ppszConstraintValue: CValuesRef<*>?): Int = memScoped { Next(ppszConstraintName?.getPointer(this), ppszConstraintValue?.getPointer(this)) }
    fun Skip(): Int = checkHresult(abiIProviderQueryConstraintCollection_7(ptr))
    fun Reset(): Int = checkHresult(abiIProviderQueryConstraintCollection_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c243e11u, 0x3261u, 0x4bcdu, 0xb92284a873d460aeuL)
    }
}

interface IProviderQueryConstraintCollectionImpl {
    fun GetCount(pdwCount: COpaquePointer?): Int
    fun Get(pszConstraintName: COpaquePointer?, ppszConstraintValue: COpaquePointer?): Int
    fun Item(dwIndex: UInt, ppszConstraintName: COpaquePointer?, ppszConstraintValue: COpaquePointer?): Int
    fun Next(ppszConstraintName: COpaquePointer?, ppszConstraintValue: COpaquePointer?): Int
    fun Skip(): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c243e11u, 0x3261u, 0x4bcdu, 0xb92284a873d460aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c243e11u, 0x3261u, 0x4bcdu, 0xb92284a873d460aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProviderQueryConstraintCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProviderQueryConstraintCollectionImpl).Get(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IProviderQueryConstraintCollectionImpl).Item(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProviderQueryConstraintCollectionImpl).Next(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IProviderQueryConstraintCollectionImpl).Skip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IProviderQueryConstraintCollectionImpl).Reset() } },
            ))
        }
    }
}

val PNPXAssociation: CValue<GUID> get() = guidOf(0xcee8ccc9u, 0x4f6bu, 0x4469u, 0xa2355a22869eef03uL)

val PNPXPairingHandler: CValue<GUID> get() = guidOf(0xb8a27942u, 0xade7u, 0x4085u, 0xaa6e4fadc7ada1efuL)

typealias PropertyConstraint = Int

const val QC_EQUALS: Int = 0

const val QC_NOTEQUAL: Int = 1

const val QC_LESSTHAN: Int = 2

const val QC_LESSTHANOREQUAL: Int = 3

const val QC_GREATERTHAN: Int = 4

const val QC_GREATERTHANOREQUAL: Int = 5

const val QC_STARTSWITH: Int = 6

const val QC_EXISTS: Int = 7

const val QC_DOESNOTEXIST: Int = 8

const val QC_CONTAINS: Int = 9

val PropertyStore: CValue<GUID> get() = guidOf(0xe4796550u, 0xdf61u, 0x448bu, 0x919313fc1341b163uL)

val PropertyStoreCollection: CValue<GUID> get() = guidOf(0xedd36029u, 0xd753u, 0x4862u, 0xaa5b5bccad2a4d29uL)

typealias QueryCategoryType = Int

const val QCT_PROVIDER: Int = 0

const val QCT_LAYERED: Int = 1

typealias QueryUpdateAction = Int

const val QUA_ADD: Int = 0

const val QUA_REMOVE: Int = 1

const val QUA_CHANGE: Int = 2

typealias SystemVisibilityFlags = Int

const val SVF_SYSTEM: Int = 0

const val SVF_USER: Int = 1

