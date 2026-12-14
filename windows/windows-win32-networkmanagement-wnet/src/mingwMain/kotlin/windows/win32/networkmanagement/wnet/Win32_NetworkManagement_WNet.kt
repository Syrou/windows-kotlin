@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.wnet

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(65)

const val WNGETCON_CONNECTED: UInt = 0x0u

const val WNGETCON_DISCONNECTED: UInt = 0x1u

const val WNNC_SPEC_VERSION: UInt = 0x1u

const val WNNC_SPEC_VERSION51: UInt = 0x50001u

const val WNNC_NET_TYPE: UInt = 0x2u

const val WNNC_NET_NONE: UInt = 0x0u

const val WNNC_DRIVER_VERSION: UInt = 0x3u

const val WNNC_USER: UInt = 0x4u

const val WNNC_USR_GETUSER: UInt = 0x1u

const val WNNC_CONNECTION: UInt = 0x6u

const val WNNC_CON_ADDCONNECTION: UInt = 0x1u

const val WNNC_CON_CANCELCONNECTION: UInt = 0x2u

const val WNNC_CON_GETCONNECTIONS: UInt = 0x4u

const val WNNC_CON_ADDCONNECTION3: UInt = 0x8u

const val WNNC_CON_ADDCONNECTION4: UInt = 0x10u

const val WNNC_CON_CANCELCONNECTION2: UInt = 0x20u

const val WNNC_CON_GETPERFORMANCE: UInt = 0x40u

const val WNNC_CON_DEFER: UInt = 0x80u

const val WNNC_DIALOG: UInt = 0x8u

const val WNNC_DLG_DEVICEMODE: UInt = 0x1u

const val WNNC_DLG_PROPERTYDIALOG: UInt = 0x20u

const val WNNC_DLG_SEARCHDIALOG: UInt = 0x40u

const val WNNC_DLG_FORMATNETWORKNAME: UInt = 0x80u

const val WNNC_DLG_PERMISSIONEDITOR: UInt = 0x100u

const val WNNC_DLG_GETRESOURCEPARENT: UInt = 0x200u

const val WNNC_DLG_GETRESOURCEINFORMATION: UInt = 0x800u

const val WNNC_ADMIN: UInt = 0x9u

const val WNNC_ADM_GETDIRECTORYTYPE: UInt = 0x1u

const val WNNC_ADM_DIRECTORYNOTIFY: UInt = 0x2u

const val WNNC_ENUMERATION: UInt = 0xbu

const val WNNC_ENUM_GLOBAL: UInt = 0x1u

const val WNNC_ENUM_LOCAL: UInt = 0x2u

const val WNNC_ENUM_CONTEXT: UInt = 0x4u

const val WNNC_ENUM_SHAREABLE: UInt = 0x8u

const val WNNC_START: UInt = 0xcu

const val WNNC_WAIT_FOR_START: UInt = 0x1u

const val WNNC_CONNECTION_FLAGS: UInt = 0xdu

const val WNTYPE_DRIVE: UInt = 0x1u

const val WNTYPE_FILE: UInt = 0x2u

const val WNTYPE_PRINTER: UInt = 0x3u

const val WNTYPE_COMM: UInt = 0x4u

const val WNSRCH_REFRESH_FIRST_LEVEL: UInt = 0x1u

const val WNDT_NORMAL: UInt = 0x0u

const val WNDT_NETWORK: UInt = 0x1u

const val WN_NETWORK_CLASS: UInt = 0x1u

const val WN_CREDENTIAL_CLASS: UInt = 0x2u

const val WN_PRIMARY_AUTHENT_CLASS: UInt = 0x4u

const val WN_SERVICE_CLASS: UInt = 0x8u

const val WN_VALID_LOGON_ACCOUNT: UInt = 0x1u

const val WN_NT_PASSWORD_CHANGED: UInt = 0x2u

const val NOTIFY_PRE: UInt = 0x1u

const val NOTIFY_POST: UInt = 0x2u

const val WNPERMC_PERM: UInt = 0x1u

const val WNPERMC_AUDIT: UInt = 0x2u

const val WNPERMC_OWNER: UInt = 0x4u

const val RESOURCE_RECENT: UInt = 0x4u

const val RESOURCETYPE_RESERVED: UInt = 0x8u

const val RESOURCETYPE_UNKNOWN: UInt = 0xffffffffu

const val RESOURCEUSAGE_NOLOCALDEVICE: UInt = 0x4u

const val RESOURCEUSAGE_SIBLING: UInt = 0x8u

const val RESOURCEUSAGE_RESERVED: UInt = 0x80000000u

const val RESOURCEDISPLAYTYPE_NETWORK: UInt = 0x6u

const val RESOURCEDISPLAYTYPE_ROOT: UInt = 0x7u

const val RESOURCEDISPLAYTYPE_SHAREADMIN: UInt = 0x8u

const val RESOURCEDISPLAYTYPE_DIRECTORY: UInt = 0x9u

const val RESOURCEDISPLAYTYPE_NDSCONTAINER: UInt = 0xbu

const val NETPROPERTY_PERSISTENT: UInt = 0x1u

const val WNFMT_INENUM: UInt = 0x10u

const val WNFMT_CONNECTION: UInt = 0x20u

const val WNCON_FORNETCARD: UInt = 0x1u

const val WNCON_NOTROUTED: UInt = 0x2u

const val WNCON_SLOWLINK: UInt = 0x4u

const val WNCON_DYNAMIC: UInt = 0x8u

fun WNetAddConnectionA(lpRemoteName: CPointer<*>?, lpPassword: CPointer<*>?, lpLocalName: CPointer<*>?): UInt = proc(procs, 0, "MPR.dll", "WNetAddConnectionA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpRemoteName), address(lpPassword), address(lpLocalName)).toUInt()

fun WNetAddConnectionA(lpRemoteName: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpLocalName: CValuesRef<*>?): UInt = memScoped { WNetAddConnectionA(lpRemoteName?.getPointer(this), lpPassword?.getPointer(this), lpLocalName?.getPointer(this)) }

fun WNetAddConnectionW(lpRemoteName: CPointer<*>?, lpPassword: CPointer<*>?, lpLocalName: CPointer<*>?): UInt = proc(procs, 1, "MPR.dll", "WNetAddConnectionW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpRemoteName), address(lpPassword), address(lpLocalName)).toUInt()

fun WNetAddConnectionW(lpRemoteName: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpLocalName: CValuesRef<*>?): UInt = memScoped { WNetAddConnectionW(lpRemoteName?.getPointer(this), lpPassword?.getPointer(this), lpLocalName?.getPointer(this)) }

fun WNetAddConnection2A(lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 2, "MPR.dll", "WNetAddConnection2A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpNetResource), address(lpPassword), address(lpUserName), dwFlags.toInt()).toUInt()

fun WNetAddConnection2A(lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { WNetAddConnection2A(lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserName?.getPointer(this), dwFlags) }

fun WNetAddConnection2W(lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 3, "MPR.dll", "WNetAddConnection2W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpNetResource), address(lpPassword), address(lpUserName), dwFlags.toInt()).toUInt()

fun WNetAddConnection2W(lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { WNetAddConnection2W(lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserName?.getPointer(this), dwFlags) }

fun WNetAddConnection3A(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 4, "MPR.dll", "WNetAddConnection3A").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(lpPassword), address(lpUserName), dwFlags.toInt()).toUInt()

fun WNetAddConnection3A(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { WNetAddConnection3A(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserName?.getPointer(this), dwFlags) }

fun WNetAddConnection3W(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 5, "MPR.dll", "WNetAddConnection3W").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(lpPassword), address(lpUserName), dwFlags.toInt()).toUInt()

fun WNetAddConnection3W(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { WNetAddConnection3W(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserName?.getPointer(this), dwFlags) }

fun WNetAddConnection4A(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, pAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CPointer<*>?, cbUseOptions: UInt): UInt = proc(procs, 6, "MPR.dll", "WNetAddConnection4A").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(pAuthBuffer), cbAuthBuffer.toInt(), dwFlags.toInt(), address(lpUseOptions), cbUseOptions.toInt()).toUInt()

fun WNetAddConnection4A(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, pAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CValuesRef<*>?, cbUseOptions: UInt): UInt = memScoped { WNetAddConnection4A(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), pAuthBuffer?.getPointer(this), cbAuthBuffer, dwFlags, lpUseOptions?.getPointer(this), cbUseOptions) }

fun WNetAddConnection4W(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, pAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CPointer<*>?, cbUseOptions: UInt): UInt = proc(procs, 7, "MPR.dll", "WNetAddConnection4W").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(pAuthBuffer), cbAuthBuffer.toInt(), dwFlags.toInt(), address(lpUseOptions), cbUseOptions.toInt()).toUInt()

fun WNetAddConnection4W(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, pAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CValuesRef<*>?, cbUseOptions: UInt): UInt = memScoped { WNetAddConnection4W(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), pAuthBuffer?.getPointer(this), cbAuthBuffer, dwFlags, lpUseOptions?.getPointer(this), cbUseOptions) }

fun WNetCancelConnectionA(lpName: CPointer<*>?, fForce: Int): UInt = proc(procs, 8, "MPR.dll", "WNetCancelConnectionA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpName), fForce).toUInt()

fun WNetCancelConnectionA(lpName: CValuesRef<*>?, fForce: Int): UInt = memScoped { WNetCancelConnectionA(lpName?.getPointer(this), fForce) }

fun WNetCancelConnectionW(lpName: CPointer<*>?, fForce: Int): UInt = proc(procs, 9, "MPR.dll", "WNetCancelConnectionW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpName), fForce).toUInt()

fun WNetCancelConnectionW(lpName: CValuesRef<*>?, fForce: Int): UInt = memScoped { WNetCancelConnectionW(lpName?.getPointer(this), fForce) }

fun WNetCancelConnection2A(lpName: CPointer<*>?, dwFlags: UInt, fForce: Int): UInt = proc(procs, 10, "MPR.dll", "WNetCancelConnection2A").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpName), dwFlags.toInt(), fForce).toUInt()

fun WNetCancelConnection2A(lpName: CValuesRef<*>?, dwFlags: UInt, fForce: Int): UInt = memScoped { WNetCancelConnection2A(lpName?.getPointer(this), dwFlags, fForce) }

fun WNetCancelConnection2W(lpName: CPointer<*>?, dwFlags: UInt, fForce: Int): UInt = proc(procs, 11, "MPR.dll", "WNetCancelConnection2W").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpName), dwFlags.toInt(), fForce).toUInt()

fun WNetCancelConnection2W(lpName: CValuesRef<*>?, dwFlags: UInt, fForce: Int): UInt = memScoped { WNetCancelConnection2W(lpName?.getPointer(this), dwFlags, fForce) }

fun WNetGetConnectionA(lpLocalName: CPointer<*>?, lpRemoteName: CPointer<*>?, lpnLength: CPointer<*>?): UInt = proc(procs, 12, "MPR.dll", "WNetGetConnectionA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpLocalName), address(lpRemoteName), address(lpnLength)).toUInt()

fun WNetGetConnectionA(lpLocalName: CValuesRef<*>?, lpRemoteName: CValuesRef<*>?, lpnLength: CValuesRef<*>?): UInt = memScoped { WNetGetConnectionA(lpLocalName?.getPointer(this), lpRemoteName?.getPointer(this), lpnLength?.getPointer(this)) }

fun WNetGetConnectionW(lpLocalName: CPointer<*>?, lpRemoteName: CPointer<*>?, lpnLength: CPointer<*>?): UInt = proc(procs, 13, "MPR.dll", "WNetGetConnectionW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpLocalName), address(lpRemoteName), address(lpnLength)).toUInt()

fun WNetGetConnectionW(lpLocalName: CValuesRef<*>?, lpRemoteName: CValuesRef<*>?, lpnLength: CValuesRef<*>?): UInt = memScoped { WNetGetConnectionW(lpLocalName?.getPointer(this), lpRemoteName?.getPointer(this), lpnLength?.getPointer(this)) }

fun WNetUseConnectionA(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserId: CPointer<*>?, dwFlags: UInt, lpAccessName: CPointer<*>?, lpBufferSize: CPointer<*>?, lpResult: CPointer<*>?): UInt = proc(procs, 14, "MPR.dll", "WNetUseConnectionA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(lpPassword), address(lpUserId), dwFlags.toInt(), address(lpAccessName), address(lpBufferSize), address(lpResult)).toUInt()

fun WNetUseConnectionA(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserId: CValuesRef<*>?, dwFlags: UInt, lpAccessName: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?, lpResult: CValuesRef<*>?): UInt = memScoped { WNetUseConnectionA(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserId?.getPointer(this), dwFlags, lpAccessName?.getPointer(this), lpBufferSize?.getPointer(this), lpResult?.getPointer(this)) }

fun WNetUseConnectionW(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserId: CPointer<*>?, dwFlags: UInt, lpAccessName: CPointer<*>?, lpBufferSize: CPointer<*>?, lpResult: CPointer<*>?): UInt = proc(procs, 15, "MPR.dll", "WNetUseConnectionW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(lpPassword), address(lpUserId), dwFlags.toInt(), address(lpAccessName), address(lpBufferSize), address(lpResult)).toUInt()

fun WNetUseConnectionW(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserId: CValuesRef<*>?, dwFlags: UInt, lpAccessName: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?, lpResult: CValuesRef<*>?): UInt = memScoped { WNetUseConnectionW(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserId?.getPointer(this), dwFlags, lpAccessName?.getPointer(this), lpBufferSize?.getPointer(this), lpResult?.getPointer(this)) }

fun WNetUseConnection4A(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, pAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CPointer<*>?, cbUseOptions: UInt, lpAccessName: CPointer<*>?, lpBufferSize: CPointer<*>?, lpResult: CPointer<*>?): UInt = proc(procs, 16, "MPR.dll", "WNetUseConnection4A").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(pAuthBuffer), cbAuthBuffer.toInt(), dwFlags.toInt(), address(lpUseOptions), cbUseOptions.toInt(), address(lpAccessName), address(lpBufferSize), address(lpResult)).toUInt()

fun WNetUseConnection4A(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, pAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CValuesRef<*>?, cbUseOptions: UInt, lpAccessName: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?, lpResult: CValuesRef<*>?): UInt = memScoped { WNetUseConnection4A(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), pAuthBuffer?.getPointer(this), cbAuthBuffer, dwFlags, lpUseOptions?.getPointer(this), cbUseOptions, lpAccessName?.getPointer(this), lpBufferSize?.getPointer(this), lpResult?.getPointer(this)) }

fun WNetUseConnection4W(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, pAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CPointer<*>?, cbUseOptions: UInt, lpAccessName: CPointer<*>?, lpBufferSize: CPointer<*>?, lpResult: CPointer<*>?): UInt = proc(procs, 17, "MPR.dll", "WNetUseConnection4W").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(pAuthBuffer), cbAuthBuffer.toInt(), dwFlags.toInt(), address(lpUseOptions), cbUseOptions.toInt(), address(lpAccessName), address(lpBufferSize), address(lpResult)).toUInt()

fun WNetUseConnection4W(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, pAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CValuesRef<*>?, cbUseOptions: UInt, lpAccessName: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?, lpResult: CValuesRef<*>?): UInt = memScoped { WNetUseConnection4W(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), pAuthBuffer?.getPointer(this), cbAuthBuffer, dwFlags, lpUseOptions?.getPointer(this), cbUseOptions, lpAccessName?.getPointer(this), lpBufferSize?.getPointer(this), lpResult?.getPointer(this)) }

fun WNetConnectionDialog(hwnd: CPointer<*>?, dwType: UInt): UInt = proc(procs, 18, "MPR.dll", "WNetConnectionDialog").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), dwType.toInt()).toUInt()

fun WNetConnectionDialog(hwnd: CValuesRef<*>?, dwType: UInt): UInt = memScoped { WNetConnectionDialog(hwnd?.getPointer(this), dwType) }

fun WNetDisconnectDialog(hwnd: CPointer<*>?, dwType: UInt): UInt = proc(procs, 19, "MPR.dll", "WNetDisconnectDialog").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), dwType.toInt()).toUInt()

fun WNetDisconnectDialog(hwnd: CValuesRef<*>?, dwType: UInt): UInt = memScoped { WNetDisconnectDialog(hwnd?.getPointer(this), dwType) }

fun WNetConnectionDialog1A(lpConnDlgStruct: CPointer<*>?): UInt = proc(procs, 20, "MPR.dll", "WNetConnectionDialog1A").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConnDlgStruct)).toUInt()

fun WNetConnectionDialog1A(lpConnDlgStruct: CValuesRef<*>?): UInt = memScoped { WNetConnectionDialog1A(lpConnDlgStruct?.getPointer(this)) }

fun WNetConnectionDialog1W(lpConnDlgStruct: CPointer<*>?): UInt = proc(procs, 21, "MPR.dll", "WNetConnectionDialog1W").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConnDlgStruct)).toUInt()

fun WNetConnectionDialog1W(lpConnDlgStruct: CValuesRef<*>?): UInt = memScoped { WNetConnectionDialog1W(lpConnDlgStruct?.getPointer(this)) }

fun WNetDisconnectDialog1A(lpConnDlgStruct: CPointer<*>?): UInt = proc(procs, 22, "MPR.dll", "WNetDisconnectDialog1A").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConnDlgStruct)).toUInt()

fun WNetDisconnectDialog1A(lpConnDlgStruct: CValuesRef<*>?): UInt = memScoped { WNetDisconnectDialog1A(lpConnDlgStruct?.getPointer(this)) }

fun WNetDisconnectDialog1W(lpConnDlgStruct: CPointer<*>?): UInt = proc(procs, 23, "MPR.dll", "WNetDisconnectDialog1W").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpConnDlgStruct)).toUInt()

fun WNetDisconnectDialog1W(lpConnDlgStruct: CValuesRef<*>?): UInt = memScoped { WNetDisconnectDialog1W(lpConnDlgStruct?.getPointer(this)) }

fun WNetOpenEnumA(dwScope: UInt, dwType: UInt, dwUsage: UInt, lpNetResource: CPointer<*>?, lphEnum: CPointer<*>?): UInt = proc(procs, 24, "MPR.dll", "WNetOpenEnumA").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwScope.toInt(), dwType.toInt(), dwUsage.toInt(), address(lpNetResource), address(lphEnum)).toUInt()

fun WNetOpenEnumA(dwScope: UInt, dwType: UInt, dwUsage: UInt, lpNetResource: CValuesRef<*>?, lphEnum: CValuesRef<*>?): UInt = memScoped { WNetOpenEnumA(dwScope, dwType, dwUsage, lpNetResource?.getPointer(this), lphEnum?.getPointer(this)) }

fun WNetOpenEnumW(dwScope: UInt, dwType: UInt, dwUsage: UInt, lpNetResource: CPointer<*>?, lphEnum: CPointer<*>?): UInt = proc(procs, 25, "MPR.dll", "WNetOpenEnumW").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwScope.toInt(), dwType.toInt(), dwUsage.toInt(), address(lpNetResource), address(lphEnum)).toUInt()

fun WNetOpenEnumW(dwScope: UInt, dwType: UInt, dwUsage: UInt, lpNetResource: CValuesRef<*>?, lphEnum: CValuesRef<*>?): UInt = memScoped { WNetOpenEnumW(dwScope, dwType, dwUsage, lpNetResource?.getPointer(this), lphEnum?.getPointer(this)) }

fun WNetEnumResourceA(hEnum: CPointer<*>?, lpcCount: CPointer<*>?, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 26, "MPR.dll", "WNetEnumResourceA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hEnum), address(lpcCount), address(lpBuffer), address(lpBufferSize)).toUInt()

fun WNetEnumResourceA(hEnum: CValuesRef<*>?, lpcCount: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { WNetEnumResourceA(hEnum?.getPointer(this), lpcCount?.getPointer(this), lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun WNetEnumResourceW(hEnum: CPointer<*>?, lpcCount: CPointer<*>?, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 27, "MPR.dll", "WNetEnumResourceW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hEnum), address(lpcCount), address(lpBuffer), address(lpBufferSize)).toUInt()

fun WNetEnumResourceW(hEnum: CValuesRef<*>?, lpcCount: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { WNetEnumResourceW(hEnum?.getPointer(this), lpcCount?.getPointer(this), lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun WNetCloseEnum(hEnum: CPointer<*>?): UInt = proc(procs, 28, "MPR.dll", "WNetCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEnum)).toUInt()

fun WNetCloseEnum(hEnum: CValuesRef<*>?): UInt = memScoped { WNetCloseEnum(hEnum?.getPointer(this)) }

fun WNetGetResourceParentA(lpNetResource: CPointer<*>?, lpBuffer: CPointer<*>?, lpcbBuffer: CPointer<*>?): UInt = proc(procs, 29, "MPR.dll", "WNetGetResourceParentA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpBuffer), address(lpcbBuffer)).toUInt()

fun WNetGetResourceParentA(lpNetResource: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpcbBuffer: CValuesRef<*>?): UInt = memScoped { WNetGetResourceParentA(lpNetResource?.getPointer(this), lpBuffer?.getPointer(this), lpcbBuffer?.getPointer(this)) }

fun WNetGetResourceParentW(lpNetResource: CPointer<*>?, lpBuffer: CPointer<*>?, lpcbBuffer: CPointer<*>?): UInt = proc(procs, 30, "MPR.dll", "WNetGetResourceParentW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpBuffer), address(lpcbBuffer)).toUInt()

fun WNetGetResourceParentW(lpNetResource: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpcbBuffer: CValuesRef<*>?): UInt = memScoped { WNetGetResourceParentW(lpNetResource?.getPointer(this), lpBuffer?.getPointer(this), lpcbBuffer?.getPointer(this)) }

fun WNetGetResourceInformationA(lpNetResource: CPointer<*>?, lpBuffer: CPointer<*>?, lpcbBuffer: CPointer<*>?, lplpSystem: CPointer<*>?): UInt = proc(procs, 31, "MPR.dll", "WNetGetResourceInformationA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpBuffer), address(lpcbBuffer), address(lplpSystem)).toUInt()

fun WNetGetResourceInformationA(lpNetResource: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpcbBuffer: CValuesRef<*>?, lplpSystem: CValuesRef<*>?): UInt = memScoped { WNetGetResourceInformationA(lpNetResource?.getPointer(this), lpBuffer?.getPointer(this), lpcbBuffer?.getPointer(this), lplpSystem?.getPointer(this)) }

fun WNetGetResourceInformationW(lpNetResource: CPointer<*>?, lpBuffer: CPointer<*>?, lpcbBuffer: CPointer<*>?, lplpSystem: CPointer<*>?): UInt = proc(procs, 32, "MPR.dll", "WNetGetResourceInformationW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpBuffer), address(lpcbBuffer), address(lplpSystem)).toUInt()

fun WNetGetResourceInformationW(lpNetResource: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpcbBuffer: CValuesRef<*>?, lplpSystem: CValuesRef<*>?): UInt = memScoped { WNetGetResourceInformationW(lpNetResource?.getPointer(this), lpBuffer?.getPointer(this), lpcbBuffer?.getPointer(this), lplpSystem?.getPointer(this)) }

fun WNetGetUniversalNameA(lpLocalPath: CPointer<*>?, dwInfoLevel: UInt, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 33, "MPR.dll", "WNetGetUniversalNameA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpLocalPath), dwInfoLevel.toInt(), address(lpBuffer), address(lpBufferSize)).toUInt()

fun WNetGetUniversalNameA(lpLocalPath: CValuesRef<*>?, dwInfoLevel: UInt, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { WNetGetUniversalNameA(lpLocalPath?.getPointer(this), dwInfoLevel, lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun WNetGetUniversalNameW(lpLocalPath: CPointer<*>?, dwInfoLevel: UInt, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 34, "MPR.dll", "WNetGetUniversalNameW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpLocalPath), dwInfoLevel.toInt(), address(lpBuffer), address(lpBufferSize)).toUInt()

fun WNetGetUniversalNameW(lpLocalPath: CValuesRef<*>?, dwInfoLevel: UInt, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { WNetGetUniversalNameW(lpLocalPath?.getPointer(this), dwInfoLevel, lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun WNetGetUserA(lpName: CPointer<*>?, lpUserName: CPointer<*>?, lpnLength: CPointer<*>?): UInt = proc(procs, 35, "MPR.dll", "WNetGetUserA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpName), address(lpUserName), address(lpnLength)).toUInt()

fun WNetGetUserA(lpName: CValuesRef<*>?, lpUserName: CValuesRef<*>?, lpnLength: CValuesRef<*>?): UInt = memScoped { WNetGetUserA(lpName?.getPointer(this), lpUserName?.getPointer(this), lpnLength?.getPointer(this)) }

fun WNetGetUserW(lpName: CPointer<*>?, lpUserName: CPointer<*>?, lpnLength: CPointer<*>?): UInt = proc(procs, 36, "MPR.dll", "WNetGetUserW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpName), address(lpUserName), address(lpnLength)).toUInt()

fun WNetGetUserW(lpName: CValuesRef<*>?, lpUserName: CValuesRef<*>?, lpnLength: CValuesRef<*>?): UInt = memScoped { WNetGetUserW(lpName?.getPointer(this), lpUserName?.getPointer(this), lpnLength?.getPointer(this)) }

fun WNetGetProviderNameA(dwNetType: UInt, lpProviderName: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 37, "MPR.dll", "WNetGetProviderNameA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwNetType.toInt(), address(lpProviderName), address(lpBufferSize)).toUInt()

fun WNetGetProviderNameA(dwNetType: UInt, lpProviderName: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { WNetGetProviderNameA(dwNetType, lpProviderName?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun WNetGetProviderNameW(dwNetType: UInt, lpProviderName: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 38, "MPR.dll", "WNetGetProviderNameW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwNetType.toInt(), address(lpProviderName), address(lpBufferSize)).toUInt()

fun WNetGetProviderNameW(dwNetType: UInt, lpProviderName: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { WNetGetProviderNameW(dwNetType, lpProviderName?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun WNetGetNetworkInformationA(lpProvider: CPointer<*>?, lpNetInfoStruct: CPointer<*>?): UInt = proc(procs, 39, "MPR.dll", "WNetGetNetworkInformationA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpProvider), address(lpNetInfoStruct)).toUInt()

fun WNetGetNetworkInformationA(lpProvider: CValuesRef<*>?, lpNetInfoStruct: CValuesRef<*>?): UInt = memScoped { WNetGetNetworkInformationA(lpProvider?.getPointer(this), lpNetInfoStruct?.getPointer(this)) }

fun WNetGetNetworkInformationW(lpProvider: CPointer<*>?, lpNetInfoStruct: CPointer<*>?): UInt = proc(procs, 40, "MPR.dll", "WNetGetNetworkInformationW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpProvider), address(lpNetInfoStruct)).toUInt()

fun WNetGetNetworkInformationW(lpProvider: CValuesRef<*>?, lpNetInfoStruct: CValuesRef<*>?): UInt = memScoped { WNetGetNetworkInformationW(lpProvider?.getPointer(this), lpNetInfoStruct?.getPointer(this)) }

fun WNetGetLastErrorA(lpError: CPointer<*>?, lpErrorBuf: CPointer<*>?, nErrorBufSize: UInt, lpNameBuf: CPointer<*>?, nNameBufSize: UInt): UInt = proc(procs, 41, "MPR.dll", "WNetGetLastErrorA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(lpError), address(lpErrorBuf), nErrorBufSize.toInt(), address(lpNameBuf), nNameBufSize.toInt()).toUInt()

fun WNetGetLastErrorA(lpError: CValuesRef<*>?, lpErrorBuf: CValuesRef<*>?, nErrorBufSize: UInt, lpNameBuf: CValuesRef<*>?, nNameBufSize: UInt): UInt = memScoped { WNetGetLastErrorA(lpError?.getPointer(this), lpErrorBuf?.getPointer(this), nErrorBufSize, lpNameBuf?.getPointer(this), nNameBufSize) }

fun WNetGetLastErrorW(lpError: CPointer<*>?, lpErrorBuf: CPointer<*>?, nErrorBufSize: UInt, lpNameBuf: CPointer<*>?, nNameBufSize: UInt): UInt = proc(procs, 42, "MPR.dll", "WNetGetLastErrorW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(lpError), address(lpErrorBuf), nErrorBufSize.toInt(), address(lpNameBuf), nNameBufSize.toInt()).toUInt()

fun WNetGetLastErrorW(lpError: CValuesRef<*>?, lpErrorBuf: CValuesRef<*>?, nErrorBufSize: UInt, lpNameBuf: CValuesRef<*>?, nNameBufSize: UInt): UInt = memScoped { WNetGetLastErrorW(lpError?.getPointer(this), lpErrorBuf?.getPointer(this), nErrorBufSize, lpNameBuf?.getPointer(this), nNameBufSize) }

fun MultinetGetConnectionPerformanceA(lpNetResource: CPointer<*>?, lpNetConnectInfoStruct: CPointer<*>?): UInt = proc(procs, 43, "MPR.dll", "MultinetGetConnectionPerformanceA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpNetResource), address(lpNetConnectInfoStruct)).toUInt()

fun MultinetGetConnectionPerformanceA(lpNetResource: CValuesRef<*>?, lpNetConnectInfoStruct: CValuesRef<*>?): UInt = memScoped { MultinetGetConnectionPerformanceA(lpNetResource?.getPointer(this), lpNetConnectInfoStruct?.getPointer(this)) }

fun MultinetGetConnectionPerformanceW(lpNetResource: CPointer<*>?, lpNetConnectInfoStruct: CPointer<*>?): UInt = proc(procs, 44, "MPR.dll", "MultinetGetConnectionPerformanceW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpNetResource), address(lpNetConnectInfoStruct)).toUInt()

fun MultinetGetConnectionPerformanceW(lpNetResource: CValuesRef<*>?, lpNetConnectInfoStruct: CValuesRef<*>?): UInt = memScoped { MultinetGetConnectionPerformanceW(lpNetResource?.getPointer(this), lpNetConnectInfoStruct?.getPointer(this)) }

fun NPAddConnection(lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserName: CPointer<*>?): UInt = proc(procs, 45, "davclnt.dll", "NPAddConnection").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpPassword), address(lpUserName)).toUInt()

fun NPAddConnection(lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserName: CValuesRef<*>?): UInt = memScoped { NPAddConnection(lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserName?.getPointer(this)) }

fun NPAddConnection3(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, lpPassword: CPointer<*>?, lpUserName: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 46, "davclnt.dll", "NPAddConnection3").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(lpPassword), address(lpUserName), dwFlags.toInt()).toUInt()

fun NPAddConnection3(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, lpPassword: CValuesRef<*>?, lpUserName: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { NPAddConnection3(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), lpPassword?.getPointer(this), lpUserName?.getPointer(this), dwFlags) }

fun NPAddConnection4(hwndOwner: CPointer<*>?, lpNetResource: CPointer<*>?, lpAuthBuffer: CPointer<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CPointer<*>?, cbUseOptions: UInt): UInt = proc(procs, 47, "NTLANMAN.dll", "NPAddConnection4").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hwndOwner), address(lpNetResource), address(lpAuthBuffer), cbAuthBuffer.toInt(), dwFlags.toInt(), address(lpUseOptions), cbUseOptions.toInt()).toUInt()

fun NPAddConnection4(hwndOwner: CValuesRef<*>?, lpNetResource: CValuesRef<*>?, lpAuthBuffer: CValuesRef<*>?, cbAuthBuffer: UInt, dwFlags: UInt, lpUseOptions: CValuesRef<*>?, cbUseOptions: UInt): UInt = memScoped { NPAddConnection4(hwndOwner?.getPointer(this), lpNetResource?.getPointer(this), lpAuthBuffer?.getPointer(this), cbAuthBuffer, dwFlags, lpUseOptions?.getPointer(this), cbUseOptions) }

fun NPCancelConnection(lpName: CPointer<*>?, fForce: Int): UInt = proc(procs, 48, "davclnt.dll", "NPCancelConnection").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpName), fForce).toUInt()

fun NPCancelConnection(lpName: CValuesRef<*>?, fForce: Int): UInt = memScoped { NPCancelConnection(lpName?.getPointer(this), fForce) }

fun NPCancelConnection2(lpName: CPointer<*>?, fForce: Int, dwFlags: UInt): UInt = proc(procs, 49, "NTLANMAN.dll", "NPCancelConnection2").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpName), fForce, dwFlags.toInt()).toUInt()

fun NPCancelConnection2(lpName: CValuesRef<*>?, fForce: Int, dwFlags: UInt): UInt = memScoped { NPCancelConnection2(lpName?.getPointer(this), fForce, dwFlags) }

fun NPGetConnection(lpLocalName: CPointer<*>?, lpRemoteName: CPointer<*>?, lpnBufferLen: CPointer<*>?): UInt = proc(procs, 50, "davclnt.dll", "NPGetConnection").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpLocalName), address(lpRemoteName), address(lpnBufferLen)).toUInt()

fun NPGetConnection(lpLocalName: CValuesRef<*>?, lpRemoteName: CValuesRef<*>?, lpnBufferLen: CValuesRef<*>?): UInt = memScoped { NPGetConnection(lpLocalName?.getPointer(this), lpRemoteName?.getPointer(this), lpnBufferLen?.getPointer(this)) }

fun NPGetConnection3(lpLocalName: CPointer<*>?, dwLevel: UInt, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 51, "NTLANMAN.dll", "NPGetConnection3").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpLocalName), dwLevel.toInt(), address(lpBuffer), address(lpBufferSize)).toUInt()

fun NPGetConnection3(lpLocalName: CValuesRef<*>?, dwLevel: UInt, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { NPGetConnection3(lpLocalName?.getPointer(this), dwLevel, lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun NPGetUniversalName(lpLocalPath: CPointer<*>?, dwInfoLevel: UInt, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 52, "davclnt.dll", "NPGetUniversalName").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpLocalPath), dwInfoLevel.toInt(), address(lpBuffer), address(lpBufferSize)).toUInt()

fun NPGetUniversalName(lpLocalPath: CValuesRef<*>?, dwInfoLevel: UInt, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { NPGetUniversalName(lpLocalPath?.getPointer(this), dwInfoLevel, lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun NPGetConnectionPerformance(lpRemoteName: CPointer<*>?, lpNetConnectInfo: CPointer<*>?): UInt = proc(procs, 53, "NTLANMAN.dll", "NPGetConnectionPerformance").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpRemoteName), address(lpNetConnectInfo)).toUInt()

fun NPGetConnectionPerformance(lpRemoteName: CValuesRef<*>?, lpNetConnectInfo: CValuesRef<*>?): UInt = memScoped { NPGetConnectionPerformance(lpRemoteName?.getPointer(this), lpNetConnectInfo?.getPointer(this)) }

fun NPOpenEnum(dwScope: UInt, dwType: UInt, dwUsage: UInt, lpNetResource: CPointer<*>?, lphEnum: CPointer<*>?): UInt = proc(procs, 54, "davclnt.dll", "NPOpenEnum").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwScope.toInt(), dwType.toInt(), dwUsage.toInt(), address(lpNetResource), address(lphEnum)).toUInt()

fun NPOpenEnum(dwScope: UInt, dwType: UInt, dwUsage: UInt, lpNetResource: CValuesRef<*>?, lphEnum: CValuesRef<*>?): UInt = memScoped { NPOpenEnum(dwScope, dwType, dwUsage, lpNetResource?.getPointer(this), lphEnum?.getPointer(this)) }

fun NPEnumResource(hEnum: CPointer<*>?, lpcCount: CPointer<*>?, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 55, "davclnt.dll", "NPEnumResource").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hEnum), address(lpcCount), address(lpBuffer), address(lpBufferSize)).toUInt()

fun NPEnumResource(hEnum: CValuesRef<*>?, lpcCount: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { NPEnumResource(hEnum?.getPointer(this), lpcCount?.getPointer(this), lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun NPCloseEnum(hEnum: CPointer<*>?): UInt = proc(procs, 56, "davclnt.dll", "NPCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEnum)).toUInt()

fun NPCloseEnum(hEnum: CValuesRef<*>?): UInt = memScoped { NPCloseEnum(hEnum?.getPointer(this)) }

fun NPGetCaps(ndex: UInt): UInt = proc(procs, 57, "davclnt.dll", "NPGetCaps").toCPointer<CFunction<(Int) -> Int>>()!!(ndex.toInt()).toUInt()

fun NPGetUser(lpName: CPointer<*>?, lpUserName: CPointer<*>?, lpnBufferLen: CPointer<*>?): UInt = proc(procs, 58, "davclnt.dll", "NPGetUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpName), address(lpUserName), address(lpnBufferLen)).toUInt()

fun NPGetUser(lpName: CValuesRef<*>?, lpUserName: CValuesRef<*>?, lpnBufferLen: CValuesRef<*>?): UInt = memScoped { NPGetUser(lpName?.getPointer(this), lpUserName?.getPointer(this), lpnBufferLen?.getPointer(this)) }

fun NPGetPersistentUseOptionsForConnection(lpRemotePath: CPointer<*>?, lpReadUseOptions: CPointer<*>?, cbReadUseOptions: UInt, lpWriteUseOptions: CPointer<*>?, lpSizeWriteUseOptions: CPointer<*>?): UInt = proc(procs, 59, "NTLANMAN.dll", "NPGetPersistentUseOptionsForConnection").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(lpRemotePath), address(lpReadUseOptions), cbReadUseOptions.toInt(), address(lpWriteUseOptions), address(lpSizeWriteUseOptions)).toUInt()

fun NPGetPersistentUseOptionsForConnection(lpRemotePath: CValuesRef<*>?, lpReadUseOptions: CValuesRef<*>?, cbReadUseOptions: UInt, lpWriteUseOptions: CValuesRef<*>?, lpSizeWriteUseOptions: CValuesRef<*>?): UInt = memScoped { NPGetPersistentUseOptionsForConnection(lpRemotePath?.getPointer(this), lpReadUseOptions?.getPointer(this), cbReadUseOptions, lpWriteUseOptions?.getPointer(this), lpSizeWriteUseOptions?.getPointer(this)) }

fun NPGetResourceParent(lpNetResource: CPointer<*>?, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?): UInt = proc(procs, 60, "davclnt.dll", "NPGetResourceParent").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpBuffer), address(lpBufferSize)).toUInt()

fun NPGetResourceParent(lpNetResource: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?): UInt = memScoped { NPGetResourceParent(lpNetResource?.getPointer(this), lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this)) }

fun NPGetResourceInformation(lpNetResource: CPointer<*>?, lpBuffer: CPointer<*>?, lpBufferSize: CPointer<*>?, lplpSystem: CPointer<*>?): UInt = proc(procs, 61, "davclnt.dll", "NPGetResourceInformation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpNetResource), address(lpBuffer), address(lpBufferSize), address(lplpSystem)).toUInt()

fun NPGetResourceInformation(lpNetResource: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, lpBufferSize: CValuesRef<*>?, lplpSystem: CValuesRef<*>?): UInt = memScoped { NPGetResourceInformation(lpNetResource?.getPointer(this), lpBuffer?.getPointer(this), lpBufferSize?.getPointer(this), lplpSystem?.getPointer(this)) }

fun NPFormatNetworkName(lpRemoteName: CPointer<*>?, lpFormattedName: CPointer<*>?, lpnLength: CPointer<*>?, dwFlags: UInt, dwAveCharPerLine: UInt): UInt = proc(procs, 62, "davclnt.dll", "NPFormatNetworkName").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(lpRemoteName), address(lpFormattedName), address(lpnLength), dwFlags.toInt(), dwAveCharPerLine.toInt()).toUInt()

fun NPFormatNetworkName(lpRemoteName: CValuesRef<*>?, lpFormattedName: CValuesRef<*>?, lpnLength: CValuesRef<*>?, dwFlags: UInt, dwAveCharPerLine: UInt): UInt = memScoped { NPFormatNetworkName(lpRemoteName?.getPointer(this), lpFormattedName?.getPointer(this), lpnLength?.getPointer(this), dwFlags, dwAveCharPerLine) }

fun WNetSetLastErrorA(err: UInt, lpError: CPointer<*>?, lpProviders: CPointer<*>?): Unit = proc(procs, 63, "MPR.dll", "WNetSetLastErrorA").toCPointer<CFunction<(Int, Long, Long) -> Unit>>()!!(err.toInt(), address(lpError), address(lpProviders))

fun WNetSetLastErrorA(err: UInt, lpError: CValuesRef<*>?, lpProviders: CValuesRef<*>?): Unit = memScoped { WNetSetLastErrorA(err, lpError?.getPointer(this), lpProviders?.getPointer(this)) }

fun WNetSetLastErrorW(err: UInt, lpError: CPointer<*>?, lpProviders: CPointer<*>?): Unit = proc(procs, 64, "MPR.dll", "WNetSetLastErrorW").toCPointer<CFunction<(Int, Long, Long) -> Unit>>()!!(err.toInt(), address(lpError), address(lpProviders))

fun WNetSetLastErrorW(err: UInt, lpError: CValuesRef<*>?, lpProviders: CValuesRef<*>?): Unit = memScoped { WNetSetLastErrorW(err, lpError?.getPointer(this), lpProviders?.getPointer(this)) }

class CONNECTDLGSTRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStructure: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpConnRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwDevNum: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class CONNECTDLGSTRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStructure: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpConnRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwDevNum: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias CONNECTDLGSTRUCT_FLAGS = UInt

const val CONNDLG_RO_PATH: UInt = 0x1u

const val CONNDLG_CONN_POINT: UInt = 0x2u

const val CONNDLG_USE_MRU: UInt = 0x4u

const val CONNDLG_HIDE_BOX: UInt = 0x8u

const val CONNDLG_PERSIST: UInt = 0x10u

const val CONNDLG_NOT_PERSIST: UInt = 0x20u

class DISCDLGSTRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStructure: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpRemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DISCDLGSTRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStructure: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpRemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias DISCDLGSTRUCT_FLAGS = UInt

const val DISC_UPDATE_PROFILE: UInt = 0x1u

const val DISC_NO_FORCE: UInt = 0x40u

class NETCONNECTINFOSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbStructure: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSpeed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDelay: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwOptDataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NETINFOSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStructure: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProviderVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCharacteristics: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwHandle: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var wNetType: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var dwPrinters: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwDrives: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias NETINFOSTRUCT_CHARACTERISTICS = UInt

const val NETINFO_DLL16: UInt = 0x1u

const val NETINFO_DISKRED: UInt = 0x4u

const val NETINFO_PRINTERRED: UInt = 0x8u

class NETRESOURCEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwScope: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDisplayType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwUsage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpRemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class NETRESOURCEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwScope: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwDisplayType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwUsage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpRemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias NETWORK_NAME_FORMAT_FLAGS = UInt

const val WNFMT_MULTILINE: UInt = 0x1u

const val WNFMT_ABBREVIATED: UInt = 0x2u

typealias NET_CONNECT_FLAGS = UInt

const val CONNECT_UPDATE_PROFILE: UInt = 0x1u

const val CONNECT_UPDATE_RECENT: UInt = 0x2u

const val CONNECT_TEMPORARY: UInt = 0x4u

const val CONNECT_INTERACTIVE: UInt = 0x8u

const val CONNECT_PROMPT: UInt = 0x10u

const val CONNECT_NEED_DRIVE: UInt = 0x20u

const val CONNECT_REFCOUNT: UInt = 0x40u

const val CONNECT_REDIRECT: UInt = 0x80u

const val CONNECT_LOCALDRIVE: UInt = 0x100u

const val CONNECT_CURRENT_MEDIA: UInt = 0x200u

const val CONNECT_DEFERRED: UInt = 0x400u

const val CONNECT_RESERVED: UInt = 0xff000000u

const val CONNECT_COMMANDLINE: UInt = 0x800u

const val CONNECT_CMD_SAVECRED: UInt = 0x1000u

const val CONNECT_CRED_RESET: UInt = 0x2000u

const val CONNECT_REQUIRE_INTEGRITY: UInt = 0x4000u

const val CONNECT_REQUIRE_PRIVACY: UInt = 0x8000u

const val CONNECT_WRITE_THROUGH_SEMANTICS: UInt = 0x10000u

const val CONNECT_GLOBAL_MAPPING: UInt = 0x40000u

typealias NET_RESOURCE_SCOPE = UInt

const val RESOURCE_CONNECTED: UInt = 0x1u

const val RESOURCE_CONTEXT: UInt = 0x5u

const val RESOURCE_GLOBALNET: UInt = 0x2u

const val RESOURCE_REMEMBERED: UInt = 0x3u

typealias NET_RESOURCE_TYPE = UInt

const val RESOURCETYPE_ANY: UInt = 0x0u

const val RESOURCETYPE_DISK: UInt = 0x1u

const val RESOURCETYPE_PRINT: UInt = 0x2u

class NOTIFYADD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val NetResource: NETRESOURCEA get() = memberAt(8L)
    var dwAddFlags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class NOTIFYCANCEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fForce: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class NOTIFYINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNotifyStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOperationStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias NPDIRECTORY_NOTIFY_OPERATION = UInt

const val WNDN_MKDIR: UInt = 0x1u

const val WNDN_RMDIR: UInt = 0x2u

const val WNDN_MVDIR: UInt = 0x3u

typealias NP_PROPERTY_DIALOG_SELECTION = UInt

const val WNPS_FILE: UInt = 0x0u

const val WNPS_DIR: UInt = 0x1u

const val WNPS_MULT: UInt = 0x2u

class REMOTE_NAME_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpUniversalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpConnectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpRemainingPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class REMOTE_NAME_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpUniversalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpConnectionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpRemainingPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias UNC_INFO_LEVEL = UInt

const val UNIVERSAL_NAME_INFO_LEVEL: UInt = 0x1u

const val REMOTE_NAME_INFO_LEVEL: UInt = 0x2u

class UNIVERSAL_NAME_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpUniversalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class UNIVERSAL_NAME_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var lpUniversalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias WNET_OPEN_ENUM_USAGE = UInt

const val RESOURCEUSAGE_NONE: UInt = 0x0u

const val RESOURCEUSAGE_CONNECTABLE: UInt = 0x1u

const val RESOURCEUSAGE_CONTAINER: UInt = 0x2u

const val RESOURCEUSAGE_ATTACHED: UInt = 0x10u

const val RESOURCEUSAGE_ALL: UInt = 0x13u

typealias WNPERM_DLG = UInt

const val WNPERM_DLG_PERM: UInt = 0x0u

const val WNPERM_DLG_AUDIT: UInt = 0x1u

const val WNPERM_DLG_OWNER: UInt = 0x2u

