@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.windowsconnectnow

import kotlinx.cinterop.*
import windows.runtime.*

const val WCN_E_PEER_NOT_FOUND: Int = -2147206143

const val WCN_E_AUTHENTICATION_FAILED: Int = -2147206142

const val WCN_E_CONNECTION_REJECTED: Int = -2147206141

const val WCN_E_SESSION_TIMEDOUT: Int = -2147206140

const val WCN_E_PROTOCOL_ERROR: Int = -2147206139

const val WCN_QUERY_CONSTRAINT_USE_SOFTAP: String = "WCN.Discovery.SoftAP"

const val WCN_VALUE_DT_CATEGORY_COMPUTER: UInt = 0x1u

const val WCN_VALUE_DT_CATEGORY_INPUT_DEVICE: UInt = 0x2u

const val WCN_VALUE_DT_CATEGORY_PRINTER: UInt = 0x3u

const val WCN_VALUE_DT_CATEGORY_CAMERA: UInt = 0x4u

const val WCN_VALUE_DT_CATEGORY_STORAGE: UInt = 0x5u

const val WCN_VALUE_DT_CATEGORY_NETWORK_INFRASTRUCTURE: UInt = 0x6u

const val WCN_VALUE_DT_CATEGORY_DISPLAY: UInt = 0x7u

const val WCN_VALUE_DT_CATEGORY_MULTIMEDIA_DEVICE: UInt = 0x8u

const val WCN_VALUE_DT_CATEGORY_GAMING_DEVICE: UInt = 0x9u

const val WCN_VALUE_DT_CATEGORY_TELEPHONE: UInt = 0xau

const val WCN_VALUE_DT_CATEGORY_AUDIO_DEVICE: UInt = 0xbu

const val WCN_VALUE_DT_CATEGORY_OTHER: UInt = 0xffu

const val WCN_VALUE_DT_SUBTYPE_WIFI_OUI: UInt = 0x50f204u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__PC: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__SERVER: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__MEDIACENTER: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__ULTRAMOBILEPC: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__NOTEBOOK: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__DESKTOP: UInt = 0x6u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__MID: UInt = 0x7u

const val WCN_VALUE_DT_SUBTYPE_COMPUTER__NETBOOK: UInt = 0x8u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__KEYBOARD: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__MOUSE: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__JOYSTICK: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__TRACKBALL: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__GAMECONTROLLER: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__REMOTE: UInt = 0x6u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__TOUCHSCREEN: UInt = 0x7u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__BIOMETRICREADER: UInt = 0x8u

const val WCN_VALUE_DT_SUBTYPE_INPUT_DEVICE__BARCODEREADER: UInt = 0x9u

const val WCN_VALUE_DT_SUBTYPE_PRINTER__PRINTER: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_PRINTER__SCANNER: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_PRINTER__FAX: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_PRINTER__COPIER: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_PRINTER__ALLINONE: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_CAMERA__STILL_CAMERA: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_CAMERA__VIDEO_CAMERA: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_CAMERA__WEB_CAMERA: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_CAMERA__SECURITY_CAMERA: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_STORAGE__NAS: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_NETWORK_INFRASTRUCUTURE__AP: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_NETWORK_INFRASTRUCUTURE__ROUTER: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_NETWORK_INFRASTRUCUTURE__SWITCH: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_NETWORK_INFRASTRUCUTURE__GATEWAY: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_NETWORK_INFRASTRUCUTURE__BRIDGE: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_DISPLAY__TELEVISION: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_DISPLAY__PICTURE_FRAME: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_DISPLAY__PROJECTOR: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_DISPLAY__MONITOR: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_MULTIMEDIA_DEVICE__DAR: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_MULTIMEDIA_DEVICE__PVR: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_MULTIMEDIA_DEVICE__MCX: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_MULTIMEDIA_DEVICE__SETTOPBOX: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_MULTIMEDIA_DEVICE__MEDIA_SERVER_ADAPT_EXT: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_MULTIMEDIA_DEVICE__PVP: UInt = 0x6u

const val WCN_VALUE_DT_SUBTYPE_GAMING_DEVICE__XBOX: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_GAMING_DEVICE__XBOX360: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_GAMING_DEVICE__PLAYSTATION: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_GAMING_DEVICE__CONSOLE_ADAPT: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_GAMING_DEVICE__PORTABLE: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_TELEPHONE__WINDOWS_MOBILE: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_TELEPHONE__PHONE_SINGLEMODE: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_TELEPHONE__PHONE_DUALMODE: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_TELEPHONE__SMARTPHONE_SINGLEMODE: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_TELEPHONE__SMARTPHONE_DUALMODE: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__TUNER_RECEIVER: UInt = 0x1u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__SPEAKERS: UInt = 0x2u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__PMP: UInt = 0x3u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__HEADSET: UInt = 0x4u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__HEADPHONES: UInt = 0x5u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__MICROPHONE: UInt = 0x6u

const val WCN_VALUE_DT_SUBTYPE_AUDIO_DEVICE__HOMETHEATER: UInt = 0x7u

const val WCN_API_MAX_BUFFER_SIZE: UInt = 0x830u

const val WCN_MICROSOFT_VENDOR_ID: UInt = 0x137u

const val WCN_NO_SUBTYPE: UInt = 0xfffffffeu

const val WCN_FLAG_DISCOVERY_VE: UInt = 0x1u

const val WCN_FLAG_AUTHENTICATED_VE: UInt = 0x2u

const val WCN_FLAG_ENCRYPTED_VE: UInt = 0x4u

val SID_WcnProvider: CValue<GUID> get() = guidOf(0xc100becau, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)

val PKEY_WCN_DeviceType_Category: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b8bu, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_WCN_DeviceType_SubCategoryOUI: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b8bu, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_WCN_DeviceType_SubCategory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b8bu, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_WCN_SSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x88190b8bu, 0x4684u, 0x11dau, 0xa26a0002b3988e81uL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

private fun abiIWCNConnectNotify_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWCNConnectNotify_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IWCNConnectNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectSucceeded(): Int = checkHresult(abiIWCNConnectNotify_3(ptr))
    fun ConnectFailed(hrFailure: Int): Int = checkHresult(abiIWCNConnectNotify_4(ptr, hrFailure))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc100be9fu, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)
    }
}

interface IWCNConnectNotifyImpl {
    fun ConnectSucceeded(): Int
    fun ConnectFailed(hrFailure: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc100be9fu, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc100be9fu, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWCNConnectNotifyImpl).ConnectSucceeded() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWCNConnectNotifyImpl).ConnectFailed(a0) } },
            ))
        }
    }
}

private fun abiIWCNDevice_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIWCNDevice_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWCNDevice_5(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIWCNDevice_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWCNDevice_7(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIWCNDevice_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWCNDevice_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWCNDevice_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWCNDevice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWCNDevice_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWCNDevice_13(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toInt(), address(a7))

open class IWCNDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPassword(Type: Int, dwPasswordLength: UInt, pbPassword: CPointer<*>?): Int = checkHresult(abiIWCNDevice_3(ptr, Type, dwPasswordLength, pbPassword))
    fun SetPassword(Type: Int, dwPasswordLength: UInt, pbPassword: CValuesRef<*>?): Int = memScoped { SetPassword(Type, dwPasswordLength, pbPassword?.getPointer(this)) }
    fun Connect(pNotify: CPointer<*>?): Int = checkHresult(abiIWCNDevice_4(ptr, pNotify))
    fun Connect(pNotify: CValuesRef<*>?): Int = memScoped { Connect(pNotify?.getPointer(this)) }
    fun GetAttribute(AttributeType: Int, dwMaxBufferSize: UInt, pbBuffer: CPointer<*>?, pdwBufferUsed: CPointer<*>?): Int = checkHresult(abiIWCNDevice_5(ptr, AttributeType, dwMaxBufferSize, pbBuffer, pdwBufferUsed))
    fun GetAttribute(AttributeType: Int, dwMaxBufferSize: UInt, pbBuffer: CValuesRef<*>?, pdwBufferUsed: CValuesRef<*>?): Int = memScoped { GetAttribute(AttributeType, dwMaxBufferSize, pbBuffer?.getPointer(this), pdwBufferUsed?.getPointer(this)) }
    fun GetIntegerAttribute(AttributeType: Int, puInteger: CPointer<*>?): Int = checkHresult(abiIWCNDevice_6(ptr, AttributeType, puInteger))
    fun GetIntegerAttribute(AttributeType: Int, puInteger: CValuesRef<*>?): Int = memScoped { GetIntegerAttribute(AttributeType, puInteger?.getPointer(this)) }
    fun GetStringAttribute(AttributeType: Int, cchMaxString: UInt, wszString: CPointer<*>?): Int = checkHresult(abiIWCNDevice_7(ptr, AttributeType, cchMaxString, wszString))
    fun GetStringAttribute(AttributeType: Int, cchMaxString: UInt, wszString: CValuesRef<*>?): Int = memScoped { GetStringAttribute(AttributeType, cchMaxString, wszString?.getPointer(this)) }
    fun GetNetworkProfile(cchMaxStringLength: UInt, wszProfile: CPointer<*>?): Int = checkHresult(abiIWCNDevice_8(ptr, cchMaxStringLength, wszProfile))
    fun GetNetworkProfile(cchMaxStringLength: UInt, wszProfile: CValuesRef<*>?): Int = memScoped { GetNetworkProfile(cchMaxStringLength, wszProfile?.getPointer(this)) }
    fun SetNetworkProfile(pszProfileXml: CPointer<*>?): Int = checkHresult(abiIWCNDevice_9(ptr, pszProfileXml))
    fun SetNetworkProfile(pszProfileXml: CValuesRef<*>?): Int = memScoped { SetNetworkProfile(pszProfileXml?.getPointer(this)) }
    fun GetVendorExtension(pVendorExtSpec: CPointer<*>?, dwMaxBufferSize: UInt, pbBuffer: CPointer<*>?, pdwBufferUsed: CPointer<*>?): Int = checkHresult(abiIWCNDevice_10(ptr, pVendorExtSpec, dwMaxBufferSize, pbBuffer, pdwBufferUsed))
    fun GetVendorExtension(pVendorExtSpec: CValuesRef<*>?, dwMaxBufferSize: UInt, pbBuffer: CValuesRef<*>?, pdwBufferUsed: CValuesRef<*>?): Int = memScoped { GetVendorExtension(pVendorExtSpec?.getPointer(this), dwMaxBufferSize, pbBuffer?.getPointer(this), pdwBufferUsed?.getPointer(this)) }
    fun SetVendorExtension(pVendorExtSpec: CPointer<*>?, cbBuffer: UInt, pbBuffer: CPointer<*>?): Int = checkHresult(abiIWCNDevice_11(ptr, pVendorExtSpec, cbBuffer, pbBuffer))
    fun SetVendorExtension(pVendorExtSpec: CValuesRef<*>?, cbBuffer: UInt, pbBuffer: CValuesRef<*>?): Int = memScoped { SetVendorExtension(pVendorExtSpec?.getPointer(this), cbBuffer, pbBuffer?.getPointer(this)) }
    fun Unadvise(): Int = checkHresult(abiIWCNDevice_12(ptr))
    fun SetNFCPasswordParams(Type: Int, dwOOBPasswordID: UInt, dwPasswordLength: UInt, pbPassword: CPointer<*>?, dwRemotePublicKeyHashLength: UInt, pbRemotePublicKeyHash: CPointer<*>?, dwDHKeyBlobLength: UInt, pbDHKeyBlob: CPointer<*>?): Int = checkHresult(abiIWCNDevice_13(ptr, Type, dwOOBPasswordID, dwPasswordLength, pbPassword, dwRemotePublicKeyHashLength, pbRemotePublicKeyHash, dwDHKeyBlobLength, pbDHKeyBlob))
    fun SetNFCPasswordParams(Type: Int, dwOOBPasswordID: UInt, dwPasswordLength: UInt, pbPassword: CValuesRef<*>?, dwRemotePublicKeyHashLength: UInt, pbRemotePublicKeyHash: CValuesRef<*>?, dwDHKeyBlobLength: UInt, pbDHKeyBlob: CValuesRef<*>?): Int = memScoped { SetNFCPasswordParams(Type, dwOOBPasswordID, dwPasswordLength, pbPassword?.getPointer(this), dwRemotePublicKeyHashLength, pbRemotePublicKeyHash?.getPointer(this), dwDHKeyBlobLength, pbDHKeyBlob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc100be9cu, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)
    }
}

interface IWCNDeviceImpl {
    fun SetPassword(Type: Int, dwPasswordLength: UInt, pbPassword: COpaquePointer?): Int
    fun Connect(pNotify: COpaquePointer?): Int
    fun GetAttribute(AttributeType: Int, dwMaxBufferSize: UInt, pbBuffer: COpaquePointer?, pdwBufferUsed: COpaquePointer?): Int
    fun GetIntegerAttribute(AttributeType: Int, puInteger: COpaquePointer?): Int
    fun GetStringAttribute(AttributeType: Int, cchMaxString: UInt, wszString: COpaquePointer?): Int
    fun GetNetworkProfile(cchMaxStringLength: UInt, wszProfile: COpaquePointer?): Int
    fun SetNetworkProfile(pszProfileXml: COpaquePointer?): Int
    fun GetVendorExtension(pVendorExtSpec: COpaquePointer?, dwMaxBufferSize: UInt, pbBuffer: COpaquePointer?, pdwBufferUsed: COpaquePointer?): Int
    fun SetVendorExtension(pVendorExtSpec: COpaquePointer?, cbBuffer: UInt, pbBuffer: COpaquePointer?): Int
    fun Unadvise(): Int
    fun SetNFCPasswordParams(Type: Int, dwOOBPasswordID: UInt, dwPasswordLength: UInt, pbPassword: COpaquePointer?, dwRemotePublicKeyHashLength: UInt, pbRemotePublicKeyHash: COpaquePointer?, dwDHKeyBlobLength: UInt, pbDHKeyBlob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc100be9cu, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc100be9cu, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).SetPassword(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).Connect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).GetAttribute(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).GetIntegerAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).GetStringAttribute(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).GetNetworkProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).SetNetworkProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).GetVendorExtension(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).SetVendorExtension(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).Unadvise() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IWCNDeviceImpl).SetNFCPasswordParams(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

val WCNDeviceObject: CValue<GUID> get() = guidOf(0xc100bea7u, 0xd33au, 0x4a4bu, 0xbf23bbef4663d017uL)

typealias WCN_ATTRIBUTE_TYPE = Int

const val WCN_TYPE_AP_CHANNEL: Int = 0

const val WCN_TYPE_ASSOCIATION_STATE: Int = 1

const val WCN_TYPE_AUTHENTICATION_TYPE: Int = 2

const val WCN_TYPE_AUTHENTICATION_TYPE_FLAGS: Int = 3

const val WCN_TYPE_AUTHENTICATOR: Int = 4

const val WCN_TYPE_CONFIG_METHODS: Int = 5

const val WCN_TYPE_CONFIGURATION_ERROR: Int = 6

const val WCN_TYPE_CONFIRMATION_URL4: Int = 7

const val WCN_TYPE_CONFIRMATION_URL6: Int = 8

const val WCN_TYPE_CONNECTION_TYPE: Int = 9

const val WCN_TYPE_CONNECTION_TYPE_FLAGS: Int = 10

const val WCN_TYPE_CREDENTIAL: Int = 11

const val WCN_TYPE_DEVICE_NAME: Int = 12

const val WCN_TYPE_DEVICE_PASSWORD_ID: Int = 13

const val WCN_TYPE_E_HASH1: Int = 14

const val WCN_TYPE_E_HASH2: Int = 15

const val WCN_TYPE_E_SNONCE1: Int = 16

const val WCN_TYPE_E_SNONCE2: Int = 17

const val WCN_TYPE_ENCRYPTED_SETTINGS: Int = 18

const val WCN_TYPE_ENCRYPTION_TYPE: Int = 19

const val WCN_TYPE_ENCRYPTION_TYPE_FLAGS: Int = 20

const val WCN_TYPE_ENROLLEE_NONCE: Int = 21

const val WCN_TYPE_FEATURE_ID: Int = 22

const val WCN_TYPE_IDENTITY: Int = 23

const val WCN_TYPE_IDENTITY_PROOF: Int = 24

const val WCN_TYPE_KEY_WRAP_AUTHENTICATOR: Int = 25

const val WCN_TYPE_KEY_IDENTIFIER: Int = 26

const val WCN_TYPE_MAC_ADDRESS: Int = 27

const val WCN_TYPE_MANUFACTURER: Int = 28

const val WCN_TYPE_MESSAGE_TYPE: Int = 29

const val WCN_TYPE_MODEL_NAME: Int = 30

const val WCN_TYPE_MODEL_NUMBER: Int = 31

const val WCN_TYPE_NETWORK_INDEX: Int = 32

const val WCN_TYPE_NETWORK_KEY: Int = 33

const val WCN_TYPE_NETWORK_KEY_INDEX: Int = 34

const val WCN_TYPE_NEW_DEVICE_NAME: Int = 35

const val WCN_TYPE_NEW_PASSWORD: Int = 36

const val WCN_TYPE_OOB_DEVICE_PASSWORD: Int = 37

const val WCN_TYPE_OS_VERSION: Int = 38

const val WCN_TYPE_POWER_LEVEL: Int = 39

const val WCN_TYPE_PSK_CURRENT: Int = 40

const val WCN_TYPE_PSK_MAX: Int = 41

const val WCN_TYPE_PUBLIC_KEY: Int = 42

const val WCN_TYPE_RADIO_ENABLED: Int = 43

const val WCN_TYPE_REBOOT: Int = 44

const val WCN_TYPE_REGISTRAR_CURRENT: Int = 45

const val WCN_TYPE_REGISTRAR_ESTABLISHED: Int = 46

const val WCN_TYPE_REGISTRAR_LIST: Int = 47

const val WCN_TYPE_REGISTRAR_MAX: Int = 48

const val WCN_TYPE_REGISTRAR_NONCE: Int = 49

const val WCN_TYPE_REQUEST_TYPE: Int = 50

const val WCN_TYPE_RESPONSE_TYPE: Int = 51

const val WCN_TYPE_RF_BANDS: Int = 52

const val WCN_TYPE_R_HASH1: Int = 53

const val WCN_TYPE_R_HASH2: Int = 54

const val WCN_TYPE_R_SNONCE1: Int = 55

const val WCN_TYPE_R_SNONCE2: Int = 56

const val WCN_TYPE_SELECTED_REGISTRAR: Int = 57

const val WCN_TYPE_SERIAL_NUMBER: Int = 58

const val WCN_TYPE_WI_FI_PROTECTED_SETUP_STATE: Int = 59

const val WCN_TYPE_SSID: Int = 60

const val WCN_TYPE_TOTAL_NETWORKS: Int = 61

const val WCN_TYPE_UUID_E: Int = 62

const val WCN_TYPE_UUID_R: Int = 63

const val WCN_TYPE_VENDOR_EXTENSION: Int = 64

const val WCN_TYPE_VERSION: Int = 65

const val WCN_TYPE_X_509_CERTIFICATE_REQUEST: Int = 66

const val WCN_TYPE_X_509_CERTIFICATE: Int = 67

const val WCN_TYPE_EAP_IDENTITY: Int = 68

const val WCN_TYPE_MESSAGE_COUNTER: Int = 69

const val WCN_TYPE_PUBLIC_KEY_HASH: Int = 70

const val WCN_TYPE_REKEY_KEY: Int = 71

const val WCN_TYPE_KEY_LIFETIME: Int = 72

const val WCN_TYPE_PERMITTED_CONFIG_METHODS: Int = 73

const val WCN_TYPE_SELECTED_REGISTRAR_CONFIG_METHODS: Int = 74

const val WCN_TYPE_PRIMARY_DEVICE_TYPE: Int = 75

const val WCN_TYPE_SECONDARY_DEVICE_TYPE_LIST: Int = 76

const val WCN_TYPE_PORTABLE_DEVICE: Int = 77

const val WCN_TYPE_AP_SETUP_LOCKED: Int = 78

const val WCN_TYPE_APPLICATION_EXTENSION: Int = 79

const val WCN_TYPE_EAP_TYPE: Int = 80

const val WCN_TYPE_INITIALIZATION_VECTOR: Int = 81

const val WCN_TYPE_KEY_PROVIDED_AUTOMATICALLY: Int = 82

const val WCN_TYPE_802_1X_ENABLED: Int = 83

const val WCN_TYPE_APPSESSIONKEY: Int = 84

const val WCN_TYPE_WEPTRANSMITKEY: Int = 85

const val WCN_TYPE_UUID: Int = 86

const val WCN_TYPE_PRIMARY_DEVICE_TYPE_CATEGORY: Int = 87

const val WCN_TYPE_PRIMARY_DEVICE_TYPE_SUBCATEGORY_OUI: Int = 88

const val WCN_TYPE_PRIMARY_DEVICE_TYPE_SUBCATEGORY: Int = 89

const val WCN_TYPE_CURRENT_SSID: Int = 90

const val WCN_TYPE_BSSID: Int = 91

const val WCN_TYPE_DOT11_MAC_ADDRESS: Int = 92

const val WCN_TYPE_AUTHORIZED_MACS: Int = 93

const val WCN_TYPE_NETWORK_KEY_SHAREABLE: Int = 94

const val WCN_TYPE_REQUEST_TO_ENROLL: Int = 95

const val WCN_TYPE_REQUESTED_DEVICE_TYPE: Int = 96

const val WCN_TYPE_SETTINGS_DELAY_TIME: Int = 97

const val WCN_TYPE_VERSION2: Int = 98

const val WCN_TYPE_VENDOR_EXTENSION_WFA: Int = 99

const val WCN_NUM_ATTRIBUTE_TYPES: Int = 100

typealias WCN_PASSWORD_TYPE = Int

const val WCN_PASSWORD_TYPE_PUSH_BUTTON: Int = 0

const val WCN_PASSWORD_TYPE_PIN: Int = 1

const val WCN_PASSWORD_TYPE_PIN_REGISTRAR_SPECIFIED: Int = 2

const val WCN_PASSWORD_TYPE_OOB_SPECIFIED: Int = 3

const val WCN_PASSWORD_TYPE_WFDS: Int = 4

typealias WCN_SESSION_STATUS = Int

const val WCN_SESSION_STATUS_SUCCESS: Int = 0

const val WCN_SESSION_STATUS_FAILURE_GENERIC: Int = 1

const val WCN_SESSION_STATUS_FAILURE_TIMEOUT: Int = 2

typealias WCN_VALUE_TYPE_ASSOCIATION_STATE = Int

const val WCN_VALUE_AS_NOT_ASSOCIATED: Int = 0

const val WCN_VALUE_AS_CONNECTION_SUCCESS: Int = 1

const val WCN_VALUE_AS_CONFIGURATION_FAILURE: Int = 2

const val WCN_VALUE_AS_ASSOCIATION_FAILURE: Int = 3

const val WCN_VALUE_AS_IP_FAILURE: Int = 4

typealias WCN_VALUE_TYPE_AUTHENTICATION_TYPE = Int

const val WCN_VALUE_AT_OPEN: Int = 1

const val WCN_VALUE_AT_WPAPSK: Int = 2

const val WCN_VALUE_AT_SHARED: Int = 4

const val WCN_VALUE_AT_WPA: Int = 8

const val WCN_VALUE_AT_WPA2: Int = 16

const val WCN_VALUE_AT_WPA2PSK: Int = 32

const val WCN_VALUE_AT_WPAWPA2PSK_MIXED: Int = 34

typealias WCN_VALUE_TYPE_BOOLEAN = Int

const val WCN_VALUE_FALSE: Int = 0

const val WCN_VALUE_TRUE: Int = 1

typealias WCN_VALUE_TYPE_CONFIGURATION_ERROR = Int

const val WCN_VALUE_CE_NO_ERROR: Int = 0

const val WCN_VALUE_CE_OOB_INTERFACE_READ_ERROR: Int = 1

const val WCN_VALUE_CE_DECRYPTION_CRC_FAILURE: Int = 2

const val WCN_VALUE_CE_2_4_CHANNEL_NOT_SUPPORTED: Int = 3

const val WCN_VALUE_CE_5_0_CHANNEL_NOT_SUPPORTED: Int = 4

const val WCN_VALUE_CE_SIGNAL_TOO_WEAK: Int = 5

const val WCN_VALUE_CE_NETWORK_AUTHENTICATION_FAILURE: Int = 6

const val WCN_VALUE_CE_NETWORK_ASSOCIATION_FAILURE: Int = 7

const val WCN_VALUE_CE_NO_DHCP_RESPONSE: Int = 8

const val WCN_VALUE_CE_FAILED_DHCP_CONFIG: Int = 9

const val WCN_VALUE_CE_IP_ADDRESS_CONFLICT: Int = 10

const val WCN_VALUE_CE_COULD_NOT_CONNECT_TO_REGISTRAR: Int = 11

const val WCN_VALUE_CE_MULTIPLE_PBC_SESSIONS_DETECTED: Int = 12

const val WCN_VALUE_CE_ROGUE_ACTIVITY_SUSPECTED: Int = 13

const val WCN_VALUE_CE_DEVICE_BUSY: Int = 14

const val WCN_VALUE_CE_SETUP_LOCKED: Int = 15

const val WCN_VALUE_CE_MESSAGE_TIMEOUT: Int = 16

const val WCN_VALUE_CE_REGISTRATION_SESSION_TIMEOUT: Int = 17

const val WCN_VALUE_CE_DEVICE_PASSWORD_AUTH_FAILURE: Int = 18

typealias WCN_VALUE_TYPE_CONFIG_METHODS = Int

const val WCN_VALUE_CM_USBA: Int = 1

const val WCN_VALUE_CM_ETHERNET: Int = 2

const val WCN_VALUE_CM_LABEL: Int = 4

const val WCN_VALUE_CM_DISPLAY: Int = 8

const val WCN_VALUE_CM_EXTERNAL_NFC: Int = 16

const val WCN_VALUE_CM_INTEGRATED_NFC: Int = 32

const val WCN_VALUE_CM_NFC_INTERFACE: Int = 64

const val WCN_VALUE_CM_PUSHBUTTON: Int = 128

const val WCN_VALUE_CM_KEYPAD: Int = 256

const val WCN_VALUE_CM_VIRT_PUSHBUTTON: Int = 640

const val WCN_VALUE_CM_PHYS_PUSHBUTTON: Int = 1152

const val WCN_VALUE_CM_VIRT_DISPLAY: Int = 8200

const val WCN_VALUE_CM_PHYS_DISPLAY: Int = 16392

typealias WCN_VALUE_TYPE_CONNECTION_TYPE = Int

const val WCN_VALUE_CT_ESS: Int = 1

const val WCN_VALUE_CT_IBSS: Int = 2

typealias WCN_VALUE_TYPE_DEVICE_PASSWORD_ID = Int

const val WCN_VALUE_DP_DEFAULT: Int = 0

const val WCN_VALUE_DP_USER_SPECIFIED: Int = 1

const val WCN_VALUE_DP_MACHINE_SPECIFIED: Int = 2

const val WCN_VALUE_DP_REKEY: Int = 3

const val WCN_VALUE_DP_PUSHBUTTON: Int = 4

const val WCN_VALUE_DP_REGISTRAR_SPECIFIED: Int = 5

const val WCN_VALUE_DP_NFC_CONNECTION_HANDOVER: Int = 7

const val WCN_VALUE_DP_WFD_SERVICES: Int = 8

const val WCN_VALUE_DP_OUTOFBAND_MIN: Int = 16

const val WCN_VALUE_DP_OUTOFBAND_MAX: Int = 65535

typealias WCN_VALUE_TYPE_ENCRYPTION_TYPE = Int

const val WCN_VALUE_ET_NONE: Int = 1

const val WCN_VALUE_ET_WEP: Int = 2

const val WCN_VALUE_ET_TKIP: Int = 4

const val WCN_VALUE_ET_AES: Int = 8

const val WCN_VALUE_ET_TKIP_AES_MIXED: Int = 12

typealias WCN_VALUE_TYPE_MESSAGE_TYPE = Int

const val WCN_VALUE_MT_BEACON: Int = 1

const val WCN_VALUE_MT_PROBE_REQUEST: Int = 2

const val WCN_VALUE_MT_PROBE_RESPONSE: Int = 3

const val WCN_VALUE_MT_M1: Int = 4

const val WCN_VALUE_MT_M2: Int = 5

const val WCN_VALUE_MT_M2D: Int = 6

const val WCN_VALUE_MT_M3: Int = 7

const val WCN_VALUE_MT_M4: Int = 8

const val WCN_VALUE_MT_M5: Int = 9

const val WCN_VALUE_MT_M6: Int = 10

const val WCN_VALUE_MT_M7: Int = 11

const val WCN_VALUE_MT_M8: Int = 12

const val WCN_VALUE_MT_ACK: Int = 13

const val WCN_VALUE_MT_NACK: Int = 14

const val WCN_VALUE_MT_DONE: Int = 15

class WCN_VALUE_TYPE_PRIMARY_DEVICE_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var Category: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var SubCategoryOUI: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    var SubCategory: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias WCN_VALUE_TYPE_REQUEST_TYPE = Int

const val WCN_VALUE_ReqT_ENROLLEE_INFO: Int = 0

const val WCN_VALUE_ReqT_ENROLLEE_OPEN_1X: Int = 1

const val WCN_VALUE_ReqT_REGISTRAR: Int = 2

const val WCN_VALUE_ReqT_MANAGER_REGISTRAR: Int = 3

typealias WCN_VALUE_TYPE_RESPONSE_TYPE = Int

const val WCN_VALUE_RspT_ENROLLEE_INFO: Int = 0

const val WCN_VALUE_RspT_ENROLLEE_OPEN_1X: Int = 1

const val WCN_VALUE_RspT_REGISTRAR: Int = 2

const val WCN_VALUE_RspT_AP: Int = 3

typealias WCN_VALUE_TYPE_RF_BANDS = Int

const val WCN_VALUE_RB_24GHZ: Int = 1

const val WCN_VALUE_RB_50GHZ: Int = 2

typealias WCN_VALUE_TYPE_VERSION = Int

const val WCN_VALUE_VERSION_1_0: Int = 16

const val WCN_VALUE_VERSION_2_0: Int = 32

typealias WCN_VALUE_TYPE_WI_FI_PROTECTED_SETUP_STATE = Int

const val WCN_VALUE_SS_RESERVED00: Int = 0

const val WCN_VALUE_SS_NOT_CONFIGURED: Int = 1

const val WCN_VALUE_SS_CONFIGURED: Int = 2

class WCN_VENDOR_EXTENSION_SPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var VendorId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Index: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

