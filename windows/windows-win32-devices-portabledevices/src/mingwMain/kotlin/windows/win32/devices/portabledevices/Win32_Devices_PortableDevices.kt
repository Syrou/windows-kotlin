@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.portabledevices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

val DEVPKEY_MTPBTH_IsConnected: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xea1237fau, 0x589du, 0x4472u, 0x84e40abe36fd62efuL).place(fmtid.ptr)
    pid = 0x2u
}

val GUID_DEVINTERFACE_WPD: CValue<GUID> get() = guidOf(0x6ac27878u, 0xa6fau, 0x4155u, 0xba85f98f491d4f33uL)

val GUID_DEVINTERFACE_WPD_PRIVATE: CValue<GUID> get() = guidOf(0xba0c718fu, 0x4dedu, 0x49b7u, 0xbdd3fabe28661211uL)

val GUID_DEVINTERFACE_WPD_SERVICE: CValue<GUID> get() = guidOf(0x9ef44f80u, 0x3d64u, 0x4246u, 0xa6aa206f328d1edcuL)

const val WPD_CONTROL_FUNCTION_GENERIC_MESSAGE: UInt = 0x42u

const val IOCTL_WPD_MESSAGE_READWRITE_ACCESS: UInt = 0x40c108u

const val IOCTL_WPD_MESSAGE_READ_ACCESS: UInt = 0x404108u

const val WPD_DEVICE_OBJECT_ID: String = "DEVICE"

const val PORTABLE_DEVICE_TYPE: String = "PortableDeviceType"

const val PORTABLE_DEVICE_ICON: String = "Icons"

const val PORTABLE_DEVICE_NAMESPACE_TIMEOUT: String = "PortableDeviceNameSpaceTimeout"

const val PORTABLE_DEVICE_NAMESPACE_EXCLUDE_FROM_SHELL: String = "PortableDeviceNameSpaceExcludeFromShell"

const val PORTABLE_DEVICE_NAMESPACE_THUMBNAIL_CONTENT_TYPES: String = "PortableDeviceNameSpaceThumbnailContentTypes"

const val PORTABLE_DEVICE_IS_MASS_STORAGE: String = "PortableDeviceIsMassStorage"

const val PORTABLE_DEVICE_DRM_SCHEME_WMDRM10_PD: String = "WMDRM10-PD"

const val PORTABLE_DEVICE_DRM_SCHEME_PDDRM: String = "PDDRM"

const val FACILITY_WPD: UInt = 0x2au

const val E_WPD_DEVICE_ALREADY_OPENED: Int = -2144731135

const val E_WPD_DEVICE_NOT_OPEN: Int = -2144731134

const val E_WPD_OBJECT_ALREADY_ATTACHED_TO_DEVICE: Int = -2144731133

const val E_WPD_OBJECT_NOT_ATTACHED_TO_DEVICE: Int = -2144731132

const val E_WPD_OBJECT_NOT_COMMITED: Int = -2144731131

const val E_WPD_DEVICE_IS_HUNG: Int = -2144731130

const val E_WPD_SMS_INVALID_RECIPIENT: Int = -2144731036

const val E_WPD_SMS_INVALID_MESSAGE_BODY: Int = -2144731035

const val E_WPD_SMS_SERVICE_UNAVAILABLE: Int = -2144731034

const val E_WPD_SERVICE_ALREADY_OPENED: Int = -2144730936

const val E_WPD_SERVICE_NOT_OPEN: Int = -2144730935

const val E_WPD_OBJECT_ALREADY_ATTACHED_TO_SERVICE: Int = -2144730934

const val E_WPD_OBJECT_NOT_ATTACHED_TO_SERVICE: Int = -2144730933

const val E_WPD_SERVICE_BAD_PARAMETER_ORDER: Int = -2144730932

val WPD_EVENT_NOTIFICATION: CValue<GUID> get() = guidOf(0x2ba2e40au, 0x6b4cu, 0x4295u, 0xbb4326322b99aeb2uL)

val WPD_EVENT_OBJECT_ADDED: CValue<GUID> get() = guidOf(0xa726da95u, 0xe207u, 0x4b02u, 0x8d44bef2e86cbffcuL)

val WPD_EVENT_OBJECT_REMOVED: CValue<GUID> get() = guidOf(0xbe82ab88u, 0xa52cu, 0x4823u, 0x96e5d0272671fc38uL)

val WPD_EVENT_OBJECT_UPDATED: CValue<GUID> get() = guidOf(0x1445a759u, 0x2e01u, 0x485du, 0x9f27ff07dae697abuL)

val WPD_EVENT_DEVICE_RESET: CValue<GUID> get() = guidOf(0x7755cf53u, 0xc1edu, 0x44f3u, 0xb5a2451e2c376b27uL)

val WPD_EVENT_DEVICE_CAPABILITIES_UPDATED: CValue<GUID> get() = guidOf(0x36885aa1u, 0xcd54u, 0x4daau, 0xb3d0afb3e03f5999uL)

val WPD_EVENT_STORAGE_FORMAT: CValue<GUID> get() = guidOf(0x3782616bu, 0x22bcu, 0x4474u, 0xa2513070f8d38857uL)

val WPD_EVENT_OBJECT_TRANSFER_REQUESTED: CValue<GUID> get() = guidOf(0x8d16a0a1u, 0xf2c6u, 0x41dau, 0x8f195e53721adbf2uL)

val WPD_EVENT_DEVICE_REMOVED: CValue<GUID> get() = guidOf(0xe4cbca1bu, 0x6918u, 0x48b9u, 0x85ee02be7c850af9uL)

val WPD_EVENT_SERVICE_METHOD_COMPLETE: CValue<GUID> get() = guidOf(0x8a33f5f8u, 0xaccu, 0x4d9bu, 0x9cc4112d353b86cauL)

val WPD_CONTENT_TYPE_FUNCTIONAL_OBJECT: CValue<GUID> get() = guidOf(0x99ed0160u, 0x17ffu, 0x4c44u, 0x9d981d7a6f941921uL)

val WPD_CONTENT_TYPE_FOLDER: CValue<GUID> get() = guidOf(0x27e2e392u, 0xa111u, 0x48e0u, 0xab0ce17705a05f85uL)

val WPD_CONTENT_TYPE_IMAGE: CValue<GUID> get() = guidOf(0xef2107d5u, 0xa52au, 0x4243u, 0xa26b62d4176d7603uL)

val WPD_CONTENT_TYPE_DOCUMENT: CValue<GUID> get() = guidOf(0x680adf52u, 0x950au, 0x4041u, 0x9b4165e393648155uL)

val WPD_CONTENT_TYPE_CONTACT: CValue<GUID> get() = guidOf(0xeaba8313u, 0x4525u, 0x4707u, 0x9f0e87c6808e9435uL)

val WPD_CONTENT_TYPE_CONTACT_GROUP: CValue<GUID> get() = guidOf(0x346b8932u, 0x4c36u, 0x40d8u, 0x94151828291f9de9uL)

val WPD_CONTENT_TYPE_AUDIO: CValue<GUID> get() = guidOf(0x4ad2c85eu, 0x5e2du, 0x45e5u, 0x88644f229e3c6cf0uL)

val WPD_CONTENT_TYPE_VIDEO: CValue<GUID> get() = guidOf(0x9261b03cu, 0x3d78u, 0x4519u, 0x85e302c5e1f50bb9uL)

val WPD_CONTENT_TYPE_TELEVISION: CValue<GUID> get() = guidOf(0x60a169cfu, 0xf2aeu, 0x4e21u, 0x93759677f11c1c6euL)

val WPD_CONTENT_TYPE_PLAYLIST: CValue<GUID> get() = guidOf(0x1a33f7e4u, 0xaf13u, 0x48f5u, 0x994e77369dfe04a3uL)

val WPD_CONTENT_TYPE_MIXED_CONTENT_ALBUM: CValue<GUID> get() = guidOf(0xf0c3acu, 0xa593u, 0x49acu, 0x921924abca5a2563uL)

val WPD_CONTENT_TYPE_AUDIO_ALBUM: CValue<GUID> get() = guidOf(0xaa18737eu, 0x5009u, 0x48fau, 0xae2185f24383b4e6uL)

val WPD_CONTENT_TYPE_IMAGE_ALBUM: CValue<GUID> get() = guidOf(0x75793148u, 0x15f5u, 0x4a30u, 0xa81354ed8a37e226uL)

val WPD_CONTENT_TYPE_VIDEO_ALBUM: CValue<GUID> get() = guidOf(0x12b0db7u, 0xd4c1u, 0x45d6u, 0xb08194b87779614fuL)

val WPD_CONTENT_TYPE_MEMO: CValue<GUID> get() = guidOf(0x9cd20ecfu, 0x3b50u, 0x414fu, 0xa641e473ffe45751uL)

val WPD_CONTENT_TYPE_EMAIL: CValue<GUID> get() = guidOf(0x8038044au, 0x7e51u, 0x4f8fu, 0x883d1d0623d14533uL)

val WPD_CONTENT_TYPE_APPOINTMENT: CValue<GUID> get() = guidOf(0xfed060eu, 0x8793u, 0x4b1eu, 0x90c948ac389ac631uL)

val WPD_CONTENT_TYPE_TASK: CValue<GUID> get() = guidOf(0x63252f2cu, 0x887fu, 0x4cb6u, 0xb1acd29855dcef6cuL)

val WPD_CONTENT_TYPE_PROGRAM: CValue<GUID> get() = guidOf(0xd269f96au, 0x247cu, 0x4bffu, 0x98fb97f3c49220e6uL)

val WPD_CONTENT_TYPE_GENERIC_FILE: CValue<GUID> get() = guidOf(0x85e0a6u, 0x8d34u, 0x45d7u, 0xbc5c447e59c73d48uL)

val WPD_CONTENT_TYPE_CALENDAR: CValue<GUID> get() = guidOf(0xa1fd5967u, 0x6023u, 0x49a0u, 0x9df1f8060be751b0uL)

val WPD_CONTENT_TYPE_GENERIC_MESSAGE: CValue<GUID> get() = guidOf(0xe80eaaf8u, 0xb2dbu, 0x4133u, 0xb67e1bef4b4a6e5fuL)

val WPD_CONTENT_TYPE_NETWORK_ASSOCIATION: CValue<GUID> get() = guidOf(0x31da7eeu, 0x18c8u, 0x4205u, 0x847e89a11261d0f3uL)

val WPD_CONTENT_TYPE_CERTIFICATE: CValue<GUID> get() = guidOf(0xdc3876e8u, 0xa948u, 0x4060u, 0x9050cbd77e8a3d87uL)

val WPD_CONTENT_TYPE_WIRELESS_PROFILE: CValue<GUID> get() = guidOf(0xbac070au, 0x9f5fu, 0x4da4u, 0xa8f63de44d68fd6cuL)

val WPD_CONTENT_TYPE_MEDIA_CAST: CValue<GUID> get() = guidOf(0x5e88b3ccu, 0x3e65u, 0x4e62u, 0xbfff229495253ab0uL)

val WPD_CONTENT_TYPE_SECTION: CValue<GUID> get() = guidOf(0x821089f5u, 0x1d91u, 0x4dc9u, 0xbe3cbbb1b35b18ceuL)

val WPD_CONTENT_TYPE_UNSPECIFIED: CValue<GUID> get() = guidOf(0x28d8d31eu, 0x249cu, 0x454eu, 0xaabc34883168e634uL)

val WPD_CONTENT_TYPE_ALL: CValue<GUID> get() = guidOf(0x80e170d2u, 0x1055u, 0x4a3eu, 0xb95282cc4f8a8689uL)

val WPD_FUNCTIONAL_CATEGORY_DEVICE: CValue<GUID> get() = guidOf(0x8ea466bu, 0xe3a4u, 0x4336u, 0xa1f3a44d2b5c438cuL)

val WPD_FUNCTIONAL_CATEGORY_STORAGE: CValue<GUID> get() = guidOf(0x23f05bbcu, 0x15deu, 0x4c2au, 0xa55ba9af5ce412efuL)

val WPD_FUNCTIONAL_CATEGORY_STILL_IMAGE_CAPTURE: CValue<GUID> get() = guidOf(0x613ca327u, 0xab93u, 0x4900u, 0xb4fa895bb5874b79uL)

val WPD_FUNCTIONAL_CATEGORY_AUDIO_CAPTURE: CValue<GUID> get() = guidOf(0x3f2a1919u, 0xc7c2u, 0x4a00u, 0x855df57cf06debbbuL)

val WPD_FUNCTIONAL_CATEGORY_VIDEO_CAPTURE: CValue<GUID> get() = guidOf(0xe23e5f6bu, 0x7243u, 0x43aau, 0x8df10eb3d968a918uL)

val WPD_FUNCTIONAL_CATEGORY_SMS: CValue<GUID> get() = guidOf(0x44a0b1u, 0xc1e9u, 0x4afdu, 0xb358a62c6117c9cfuL)

val WPD_FUNCTIONAL_CATEGORY_RENDERING_INFORMATION: CValue<GUID> get() = guidOf(0x8600ba4u, 0xa7bau, 0x4a01u, 0xab0e0065d0a356d3uL)

val WPD_FUNCTIONAL_CATEGORY_NETWORK_CONFIGURATION: CValue<GUID> get() = guidOf(0x48f4db72u, 0x7c6au, 0x4ab0u, 0x9e1a470e3cdbf26auL)

val WPD_FUNCTIONAL_CATEGORY_ALL: CValue<GUID> get() = guidOf(0x2d8a6512u, 0xa74cu, 0x448eu, 0xba8af4ac07c49399uL)

val WPD_OBJECT_FORMAT_ICON: CValue<GUID> get() = guidOf(0x77232edu, 0x102cu, 0x4638u, 0x9c2283f142bfc822uL)

val WPD_OBJECT_FORMAT_M4A: CValue<GUID> get() = guidOf(0x30aba7acu, 0x6ffdu, 0x4c23u, 0xa3593e9b52f3f1c8uL)

val WPD_OBJECT_FORMAT_NETWORK_ASSOCIATION: CValue<GUID> get() = guidOf(0xb1020000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_X509V3CERTIFICATE: CValue<GUID> get() = guidOf(0xb1030000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MICROSOFT_WFC: CValue<GUID> get() = guidOf(0xb1040000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_3GPA: CValue<GUID> get() = guidOf(0xe5172730u, 0xf971u, 0x41efu, 0xa10b2271a0019d7auL)

val WPD_OBJECT_FORMAT_3G2A: CValue<GUID> get() = guidOf(0x1a11202du, 0x8759u, 0x4e34u, 0xba5eb1211087eee4uL)

val WPD_OBJECT_FORMAT_ALL: CValue<GUID> get() = guidOf(0xc1f62eb2u, 0x4bb3u, 0x479cu, 0x9cfa05b5f3a57b22uL)

val WPD_CATEGORY_NULL: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val WPD_PROPERTY_NULL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x0u, 0x0u, 0x0u, 0x0uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL)

val WPD_OBJECT_CONTENT_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_OBJECT_REFERENCES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_OBJECT_CONTAINER_FUNCTIONAL_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val WPD_OBJECT_GENERATE_THUMBNAIL_FROM_RESOURCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val WPD_OBJECT_HINT_LOCATION_DISPLAY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val WPD_OBJECT_PROPERTIES_V2: CValue<GUID> get() = guidOf(0x373cd3du, 0x4a46u, 0x40d7u, 0xb4d873e8da74e775uL)

val WPD_OBJECT_SUPPORTED_UNITS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x373cd3du, 0x4a46u, 0x40d7u, 0xb4d873e8da74e775uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_FUNCTIONAL_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x8f052d93u, 0xabcau, 0x4fc5u, 0xa5acb01df4dbe598uL)

val WPD_FUNCTIONAL_OBJECT_CATEGORY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8f052d93u, 0xabcau, 0x4fc5u, 0xa5acb01df4dbe598uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_STORAGE_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL)

val WPD_STORAGE_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_STORAGE_FILE_SYSTEM_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_STORAGE_CAPACITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_STORAGE_FREE_SPACE_IN_BYTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_STORAGE_FREE_SPACE_IN_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_STORAGE_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_STORAGE_SERIAL_NUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_STORAGE_MAX_OBJECT_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_STORAGE_CAPACITY_IN_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_STORAGE_ACCESS_CAPABILITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a3057au, 0x74d6u, 0x4e80u, 0xbea7dc4c212ce50auL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_NETWORK_ASSOCIATION_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xe4c93c1fu, 0xb203u, 0x43f1u, 0xa1005a07d11b0274uL)

val WPD_NETWORK_ASSOCIATION_HOST_NETWORK_IDENTIFIERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4c93c1fu, 0xb203u, 0x43f1u, 0xa1005a07d11b0274uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_NETWORK_ASSOCIATION_X509V3SEQUENCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4c93c1fu, 0xb203u, 0x43f1u, 0xa1005a07d11b0274uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_STILL_IMAGE_CAPTURE_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL)

val WPD_STILL_IMAGE_CAPTURE_RESOLUTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_STILL_IMAGE_CAPTURE_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_STILL_IMAGE_COMPRESSION_SETTING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_STILL_IMAGE_WHITE_BALANCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_STILL_IMAGE_RGB_GAIN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_STILL_IMAGE_FNUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_STILL_IMAGE_FOCAL_LENGTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_STILL_IMAGE_FOCUS_DISTANCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_STILL_IMAGE_FOCUS_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_STILL_IMAGE_EXPOSURE_METERING_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_STILL_IMAGE_FLASH_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_STILL_IMAGE_EXPOSURE_TIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_STILL_IMAGE_EXPOSURE_PROGRAM_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_STILL_IMAGE_EXPOSURE_INDEX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_STILL_IMAGE_EXPOSURE_BIAS_COMPENSATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_STILL_IMAGE_CAPTURE_DELAY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val WPD_STILL_IMAGE_CAPTURE_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val WPD_STILL_IMAGE_CONTRAST: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val WPD_STILL_IMAGE_SHARPNESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val WPD_STILL_IMAGE_DIGITAL_ZOOM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val WPD_STILL_IMAGE_EFFECT_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val WPD_STILL_IMAGE_BURST_NUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val WPD_STILL_IMAGE_BURST_INTERVAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val WPD_STILL_IMAGE_TIMELAPSE_NUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val WPD_STILL_IMAGE_TIMELAPSE_INTERVAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val WPD_STILL_IMAGE_FOCUS_METERING_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val WPD_STILL_IMAGE_UPLOAD_URL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val WPD_STILL_IMAGE_ARTIST: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val WPD_STILL_IMAGE_CAMERA_MODEL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val WPD_STILL_IMAGE_CAMERA_MANUFACTURER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x58c571ecu, 0x1bcbu, 0x42a7u, 0x8ac5bb291573a260uL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val WPD_RENDERING_INFORMATION_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xc53d039fu, 0xee23u, 0x4a31u, 0x85907639879870b4uL)

val WPD_RENDERING_INFORMATION_PROFILES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc53d039fu, 0xee23u, 0x4a31u, 0x85907639879870b4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_RENDERING_INFORMATION_PROFILE_ENTRY_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc53d039fu, 0xee23u, 0x4a31u, 0x85907639879870b4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_RENDERING_INFORMATION_PROFILE_ENTRY_CREATABLE_RESOURCES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc53d039fu, 0xee23u, 0x4a31u, 0x85907639879870b4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_CLIENT_INFORMATION_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL)

val WPD_CLIENT_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_CLIENT_MAJOR_VERSION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_CLIENT_MINOR_VERSION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_CLIENT_REVISION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_CLIENT_WMDRM_APPLICATION_PRIVATE_KEY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_CLIENT_WMDRM_APPLICATION_CERTIFICATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_CLIENT_SECURITY_QUALITY_OF_SERVICE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_CLIENT_DESIRED_ACCESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_CLIENT_SHARE_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_CLIENT_EVENT_COOKIE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_CLIENT_MINIMUM_RESULTS_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_CLIENT_MANUAL_CLOSE_ON_DISCONNECT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x204d9f0cu, 0x2292u, 0x4080u, 0x9f4240664e70f859uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_PROPERTY_ATTRIBUTES_V1: CValue<GUID> get() = guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL)

val WPD_PROPERTY_ATTRIBUTE_FORM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PROPERTY_ATTRIBUTE_CAN_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_PROPERTY_ATTRIBUTE_CAN_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PROPERTY_ATTRIBUTE_CAN_DELETE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_PROPERTY_ATTRIBUTE_DEFAULT_VALUE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_PROPERTY_ATTRIBUTE_FAST_PROPERTY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_PROPERTY_ATTRIBUTE_RANGE_MIN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_PROPERTY_ATTRIBUTE_RANGE_MAX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_PROPERTY_ATTRIBUTE_RANGE_STEP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_PROPERTY_ATTRIBUTE_ENUMERATION_ELEMENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_PROPERTY_ATTRIBUTE_REGULAR_EXPRESSION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_PROPERTY_ATTRIBUTE_MAX_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab7943d8u, 0x6332u, 0x445fu, 0xa00d8d5ef1e96f37uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_PROPERTY_ATTRIBUTES_V2: CValue<GUID> get() = guidOf(0x5d9da160u, 0x74aeu, 0x43ccu, 0x85a9fe555a80798euL)

val WPD_PROPERTY_ATTRIBUTE_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d9da160u, 0x74aeu, 0x43ccu, 0x85a9fe555a80798euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PROPERTY_ATTRIBUTE_VARTYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d9da160u, 0x74aeu, 0x43ccu, 0x85a9fe555a80798euL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_CLASS_EXTENSION_OPTIONS_V1: CValue<GUID> get() = guidOf(0x6309ffefu, 0xa87cu, 0x4ca7u, 0x8434797576e40a96uL)

val WPD_CLASS_EXTENSION_OPTIONS_SUPPORTED_CONTENT_TYPES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6309ffefu, 0xa87cu, 0x4ca7u, 0x8434797576e40a96uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_CLASS_EXTENSION_OPTIONS_DONT_REGISTER_WPD_DEVICE_INTERFACE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6309ffefu, 0xa87cu, 0x4ca7u, 0x8434797576e40a96uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_CLASS_EXTENSION_OPTIONS_REGISTER_WPD_PRIVATE_DEVICE_INTERFACE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6309ffefu, 0xa87cu, 0x4ca7u, 0x8434797576e40a96uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_CLASS_EXTENSION_OPTIONS_V2: CValue<GUID> get() = guidOf(0x3e3595dau, 0x4d71u, 0x49feu, 0xa0b4d4406c3ae93fuL)

val WPD_CLASS_EXTENSION_OPTIONS_MULTITRANSPORT_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3e3595dau, 0x4d71u, 0x49feu, 0xa0b4d4406c3ae93fuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_CLASS_EXTENSION_OPTIONS_DEVICE_IDENTIFICATION_VALUES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3e3595dau, 0x4d71u, 0x49feu, 0xa0b4d4406c3ae93fuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_CLASS_EXTENSION_OPTIONS_TRANSPORT_BANDWIDTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3e3595dau, 0x4d71u, 0x49feu, 0xa0b4d4406c3ae93fuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_CLASS_EXTENSION_OPTIONS_V3: CValue<GUID> get() = guidOf(0x65c160f8u, 0x1367u, 0x4ce2u, 0x939d8310839f0d30uL)

val WPD_CLASS_EXTENSION_OPTIONS_SILENCE_AUTOPLAY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x65c160f8u, 0x1367u, 0x4ce2u, 0x939d8310839f0d30uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_RESOURCE_ATTRIBUTES_V1: CValue<GUID> get() = guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL)

val WPD_RESOURCE_ATTRIBUTE_TOTAL_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_RESOURCE_ATTRIBUTE_CAN_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_RESOURCE_ATTRIBUTE_CAN_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_RESOURCE_ATTRIBUTE_CAN_DELETE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_RESOURCE_ATTRIBUTE_OPTIMAL_READ_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_RESOURCE_ATTRIBUTE_OPTIMAL_WRITE_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_RESOURCE_ATTRIBUTE_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_RESOURCE_ATTRIBUTE_RESOURCE_KEY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1eb6f604u, 0x9278u, 0x429fu, 0x93cc5bb8c06656b6uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_DEVICE_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL)

val WPD_DEVICE_SYNC_PARTNER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_DEVICE_FIRMWARE_VERSION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_DEVICE_POWER_LEVEL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_DEVICE_POWER_SOURCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_DEVICE_PROTOCOL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_DEVICE_MANUFACTURER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_DEVICE_MODEL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_DEVICE_SERIAL_NUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_DEVICE_SUPPORTS_NON_CONSUMABLE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_DEVICE_DATETIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_DEVICE_FRIENDLY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_DEVICE_SUPPORTED_DRM_SCHEMES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_DEVICE_SUPPORTED_FORMATS_ARE_ORDERED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_DEVICE_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_DEVICE_NETWORK_IDENTIFIER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26d4979au, 0xe643u, 0x4626u, 0x9e2b736dc0c92fdcuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_DEVICE_PROPERTIES_V2: CValue<GUID> get() = guidOf(0x463dd662u, 0x7fc4u, 0x4291u, 0x911c7f4c9cca9799uL)

val WPD_DEVICE_FUNCTIONAL_UNIQUE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x463dd662u, 0x7fc4u, 0x4291u, 0x911c7f4c9cca9799uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_DEVICE_MODEL_UNIQUE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x463dd662u, 0x7fc4u, 0x4291u, 0x911c7f4c9cca9799uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_DEVICE_TRANSPORT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x463dd662u, 0x7fc4u, 0x4291u, 0x911c7f4c9cca9799uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_DEVICE_USE_DEVICE_STAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x463dd662u, 0x7fc4u, 0x4291u, 0x911c7f4c9cca9799uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_DEVICE_PROPERTIES_V3: CValue<GUID> get() = guidOf(0x6c2b878cu, 0xc2ecu, 0x490du, 0xb425d7a75e23e5eduL)

val WPD_DEVICE_EDP_IDENTITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6c2b878cu, 0xc2ecu, 0x490du, 0xb425d7a75e23e5eduL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val WPD_SERVICE_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x7510698au, 0xcb54u, 0x481cu, 0xb8db0d75c93f1c06uL)

val WPD_SERVICE_VERSION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7510698au, 0xcb54u, 0x481cu, 0xb8db0d75c93f1c06uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_EVENT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL)

val WPD_EVENT_PARAMETER_PNP_DEVICE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_EVENT_PARAMETER_EVENT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_EVENT_PARAMETER_OPERATION_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_EVENT_PARAMETER_OPERATION_PROGRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_EVENT_PARAMETER_OBJECT_PARENT_PERSISTENT_UNIQUE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_EVENT_PARAMETER_OBJECT_CREATION_COOKIE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_EVENT_PARAMETER_CHILD_HIERARCHY_CHANGED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x15ab1953u, 0xf817u, 0x4fefu, 0xa9215676e838f6e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_EVENT_PROPERTIES_V2: CValue<GUID> get() = guidOf(0x52807b8au, 0x4914u, 0x4323u, 0x9b9a74f654b2b846uL)

val WPD_EVENT_PARAMETER_SERVICE_METHOD_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x52807b8au, 0x4914u, 0x4323u, 0x9b9a74f654b2b846uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_EVENT_OPTIONS_V1: CValue<GUID> get() = guidOf(0xb3d8dad7u, 0xa361u, 0x4b83u, 0x8a485b02ce10713buL)

val WPD_EVENT_OPTION_IS_BROADCAST_EVENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3d8dad7u, 0xa361u, 0x4b83u, 0x8a485b02ce10713buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_EVENT_OPTION_IS_AUTOPLAY_EVENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3d8dad7u, 0xa361u, 0x4b83u, 0x8a485b02ce10713buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_EVENT_ATTRIBUTES_V1: CValue<GUID> get() = guidOf(0x10c96578u, 0x2e81u, 0x4111u, 0xaddee08ca6138f6duL)

val WPD_EVENT_ATTRIBUTE_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10c96578u, 0x2e81u, 0x4111u, 0xaddee08ca6138f6duL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_EVENT_ATTRIBUTE_PARAMETERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10c96578u, 0x2e81u, 0x4111u, 0xaddee08ca6138f6duL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_EVENT_ATTRIBUTE_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10c96578u, 0x2e81u, 0x4111u, 0xaddee08ca6138f6duL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_API_OPTIONS_V1: CValue<GUID> get() = guidOf(0x10e54a3eu, 0x52du, 0x4777u, 0xa13cde7614be2bc4uL)

val WPD_API_OPTION_USE_CLEAR_DATA_STREAM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10e54a3eu, 0x52du, 0x4777u, 0xa13cde7614be2bc4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_API_OPTION_IOCTL_ACCESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10e54a3eu, 0x52du, 0x4777u, 0xa13cde7614be2bc4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_FORMAT_ATTRIBUTES_V1: CValue<GUID> get() = guidOf(0xa0a02000u, 0xbcafu, 0x4be8u, 0xb3f5233f231cf58fuL)

val WPD_FORMAT_ATTRIBUTE_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa0a02000u, 0xbcafu, 0x4be8u, 0xb3f5233f231cf58fuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_FORMAT_ATTRIBUTE_MIMETYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa0a02000u, 0xbcafu, 0x4be8u, 0xb3f5233f231cf58fuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_METHOD_ATTRIBUTES_V1: CValue<GUID> get() = guidOf(0xf17a5071u, 0xf039u, 0x44afu, 0x8efe432cf32e432auL)

val WPD_METHOD_ATTRIBUTE_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf17a5071u, 0xf039u, 0x44afu, 0x8efe432cf32e432auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_METHOD_ATTRIBUTE_ASSOCIATED_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf17a5071u, 0xf039u, 0x44afu, 0x8efe432cf32e432auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_METHOD_ATTRIBUTE_ACCESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf17a5071u, 0xf039u, 0x44afu, 0x8efe432cf32e432auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_METHOD_ATTRIBUTE_PARAMETERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf17a5071u, 0xf039u, 0x44afu, 0x8efe432cf32e432auL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_PARAMETER_ATTRIBUTES_V1: CValue<GUID> get() = guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL)

val WPD_PARAMETER_ATTRIBUTE_ORDER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PARAMETER_ATTRIBUTE_USAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_PARAMETER_ATTRIBUTE_FORM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PARAMETER_ATTRIBUTE_DEFAULT_VALUE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_PARAMETER_ATTRIBUTE_RANGE_MIN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_PARAMETER_ATTRIBUTE_RANGE_MAX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_PARAMETER_ATTRIBUTE_RANGE_STEP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_PARAMETER_ATTRIBUTE_ENUMERATION_ELEMENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_PARAMETER_ATTRIBUTE_REGULAR_EXPRESSION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_PARAMETER_ATTRIBUTE_MAX_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_PARAMETER_ATTRIBUTE_VARTYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_PARAMETER_ATTRIBUTE_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6864dd7u, 0xf325u, 0x45eau, 0xa1d597cf73b6ca58uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_CATEGORY_COMMON: CValue<GUID> get() = guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL)

val WPD_COMMAND_COMMON_RESET_DEVICE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_COMMON_GET_OBJECT_IDS_FROM_PERSISTENT_UNIQUE_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_COMMON_SAVE_CLIENT_INFORMATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PROPERTY_COMMON_COMMAND_CATEGORY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_COMMON_COMMAND_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_COMMON_HRESULT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_COMMON_DRIVER_ERROR_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_COMMON_COMMAND_TARGET: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_COMMON_PERSISTENT_UNIQUE_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_COMMON_OBJECT_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_PROPERTY_COMMON_CLIENT_INFORMATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val WPD_PROPERTY_COMMON_CLIENT_INFORMATION_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val WPD_PROPERTY_COMMON_ACTIVITY_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val WPD_OPTION_VALID_OBJECT_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0422a9cu, 0x5dc8u, 0x4440u, 0xb5bd5df28835658auL).place(fmtid.ptr.reinterpret())
    pid = 0x1389u
}

val WPD_CATEGORY_OBJECT_ENUMERATION: CValue<GUID> get() = guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL)

val WPD_COMMAND_OBJECT_ENUMERATION_START_FIND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_OBJECT_ENUMERATION_FIND_NEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_OBJECT_ENUMERATION_END_FIND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PROPERTY_OBJECT_ENUMERATION_PARENT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_OBJECT_ENUMERATION_FILTER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_OBJECT_ENUMERATION_OBJECT_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_OBJECT_ENUMERATION_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_OBJECT_ENUMERATION_NUM_OBJECTS_REQUESTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7474e91u, 0xe7f8u, 0x4ad9u, 0xb400ad1a4b58eeecuL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_CATEGORY_OBJECT_PROPERTIES: CValue<GUID> get() = guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL)

val WPD_COMMAND_OBJECT_PROPERTIES_GET_SUPPORTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_OBJECT_PROPERTIES_GET_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_OBJECT_PROPERTIES_GET: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMAND_OBJECT_PROPERTIES_SET: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMAND_OBJECT_PROPERTIES_GET_ALL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMAND_OBJECT_PROPERTIES_DELETE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_PROPERTY_OBJECT_PROPERTIES_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_OBJECT_PROPERTIES_PROPERTY_KEYS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_OBJECT_PROPERTIES_PROPERTY_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_PROPERTY_VALUES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_PROPERTY_WRITE_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_PROPERTY_DELETE_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e5582e4u, 0x814u, 0x44e6u, 0x981ab2998d583804uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_CATEGORY_OBJECT_PROPERTIES_BULK: CValue<GUID> get() = guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL)

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_GET_VALUES_BY_OBJECT_LIST_START: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_GET_VALUES_BY_OBJECT_LIST_NEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_GET_VALUES_BY_OBJECT_LIST_END: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_GET_VALUES_BY_OBJECT_FORMAT_START: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_GET_VALUES_BY_OBJECT_FORMAT_NEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_GET_VALUES_BY_OBJECT_FORMAT_END: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_SET_VALUES_BY_OBJECT_LIST_START: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_SET_VALUES_BY_OBJECT_LIST_NEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_COMMAND_OBJECT_PROPERTIES_BULK_SET_VALUES_BY_OBJECT_LIST_END: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_OBJECT_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_VALUES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_PROPERTY_KEYS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_DEPTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_PARENT_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_OBJECT_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_OBJECT_PROPERTIES_BULK_WRITE_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11c824ddu, 0x4cdu, 0x4e4eu, 0x8c7bf6efb794d84euL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_CATEGORY_OBJECT_RESOURCES: CValue<GUID> get() = guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL)

val WPD_COMMAND_OBJECT_RESOURCES_GET_SUPPORTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_OBJECT_RESOURCES_GET_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_OBJECT_RESOURCES_OPEN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMAND_OBJECT_RESOURCES_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMAND_OBJECT_RESOURCES_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMAND_OBJECT_RESOURCES_CLOSE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_COMMAND_OBJECT_RESOURCES_DELETE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_COMMAND_OBJECT_RESOURCES_CREATE_RESOURCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_COMMAND_OBJECT_RESOURCES_REVERT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_COMMAND_OBJECT_RESOURCES_SEEK: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_COMMAND_OBJECT_RESOURCES_COMMIT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_COMMAND_OBJECT_RESOURCES_SEEK_IN_UNITS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_PROPERTY_OBJECT_RESOURCES_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_OBJECT_RESOURCES_ACCESS_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_OBJECT_RESOURCES_RESOURCE_KEYS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_OBJECT_RESOURCES_RESOURCE_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_OBJECT_RESOURCES_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_OBJECT_RESOURCES_NUM_BYTES_TO_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_OBJECT_RESOURCES_NUM_BYTES_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_OBJECT_RESOURCES_NUM_BYTES_TO_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_PROPERTY_OBJECT_RESOURCES_NUM_BYTES_WRITTEN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val WPD_PROPERTY_OBJECT_RESOURCES_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val WPD_PROPERTY_OBJECT_RESOURCES_OPTIMAL_TRANSFER_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val WPD_PROPERTY_OBJECT_RESOURCES_SEEK_OFFSET: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f4u
}

val WPD_PROPERTY_OBJECT_RESOURCES_SEEK_ORIGIN_FLAG: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f5u
}

val WPD_PROPERTY_OBJECT_RESOURCES_POSITION_FROM_START: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f6u
}

val WPD_PROPERTY_OBJECT_RESOURCES_SUPPORTS_UNITS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f7u
}

val WPD_PROPERTY_OBJECT_RESOURCES_STREAM_UNITS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x3f8u
}

val WPD_OPTION_OBJECT_RESOURCES_SEEK_ON_READ_SUPPORTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x1389u
}

val WPD_OPTION_OBJECT_RESOURCES_SEEK_ON_WRITE_SUPPORTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x138au
}

val WPD_OPTION_OBJECT_RESOURCES_NO_INPUT_BUFFER_ON_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb3a2b22du, 0xa595u, 0x4108u, 0xbe0afc3c965f3d4auL).place(fmtid.ptr.reinterpret())
    pid = 0x138bu
}

val WPD_CATEGORY_OBJECT_MANAGEMENT: CValue<GUID> get() = guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL)

val WPD_COMMAND_OBJECT_MANAGEMENT_CREATE_OBJECT_WITH_PROPERTIES_ONLY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_CREATE_OBJECT_WITH_PROPERTIES_AND_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_WRITE_OBJECT_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_COMMIT_OBJECT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_REVERT_OBJECT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_DELETE_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_MOVE_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_COPY_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_COMMAND_OBJECT_MANAGEMENT_UPDATE_OBJECT_WITH_PROPERTIES_AND_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_CREATION_PROPERTIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_NUM_BYTES_TO_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_NUM_BYTES_WRITTEN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_DELETE_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_OPTIMAL_TRANSFER_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_OBJECT_IDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_DELETE_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_DESTINATION_FOLDER_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_MOVE_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f4u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_COPY_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f5u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_UPDATE_PROPERTIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f6u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_PROPERTY_KEYS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f7u
}

val WPD_PROPERTY_OBJECT_MANAGEMENT_OBJECT_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f8u
}

val WPD_OPTION_OBJECT_MANAGEMENT_RECURSIVE_DELETE_SUPPORTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1e43ddu, 0xa9edu, 0x4341u, 0x8bcc186192aea089uL).place(fmtid.ptr.reinterpret())
    pid = 0x1389u
}

val WPD_CATEGORY_CAPABILITIES: CValue<GUID> get() = guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL)

val WPD_COMMAND_CAPABILITIES_GET_SUPPORTED_COMMANDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_CAPABILITIES_GET_COMMAND_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_CAPABILITIES_GET_SUPPORTED_FUNCTIONAL_CATEGORIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMAND_CAPABILITIES_GET_FUNCTIONAL_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMAND_CAPABILITIES_GET_SUPPORTED_CONTENT_TYPES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMAND_CAPABILITIES_GET_SUPPORTED_FORMATS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_COMMAND_CAPABILITIES_GET_SUPPORTED_FORMAT_PROPERTIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_COMMAND_CAPABILITIES_GET_FIXED_PROPERTY_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_COMMAND_CAPABILITIES_GET_SUPPORTED_EVENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_COMMAND_CAPABILITIES_GET_EVENT_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_PROPERTY_CAPABILITIES_SUPPORTED_COMMANDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_CAPABILITIES_COMMAND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_CAPABILITIES_COMMAND_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_CAPABILITIES_FUNCTIONAL_CATEGORIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_CAPABILITIES_FUNCTIONAL_CATEGORY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_CAPABILITIES_FUNCTIONAL_OBJECTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_CAPABILITIES_CONTENT_TYPES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_CAPABILITIES_CONTENT_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_PROPERTY_CAPABILITIES_FORMATS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val WPD_PROPERTY_CAPABILITIES_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val WPD_PROPERTY_CAPABILITIES_PROPERTY_KEYS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val WPD_PROPERTY_CAPABILITIES_PROPERTY_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f4u
}

val WPD_PROPERTY_CAPABILITIES_SUPPORTED_EVENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f5u
}

val WPD_PROPERTY_CAPABILITIES_EVENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f6u
}

val WPD_PROPERTY_CAPABILITIES_EVENT_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcabec78u, 0x6b74u, 0x41c6u, 0x92162639d1fce356uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f7u
}

val WPD_CATEGORY_STORAGE: CValue<GUID> get() = guidOf(0xd8f907a6u, 0x34ccu, 0x45fau, 0x97fbd007fa47ec94uL)

val WPD_COMMAND_STORAGE_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd8f907a6u, 0x34ccu, 0x45fau, 0x97fbd007fa47ec94uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_STORAGE_EJECT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd8f907a6u, 0x34ccu, 0x45fau, 0x97fbd007fa47ec94uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PROPERTY_STORAGE_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd8f907a6u, 0x34ccu, 0x45fau, 0x97fbd007fa47ec94uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_STORAGE_DESTINATION_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd8f907a6u, 0x34ccu, 0x45fau, 0x97fbd007fa47ec94uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_CATEGORY_SMS: CValue<GUID> get() = guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL)

val WPD_COMMAND_SMS_SEND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PROPERTY_SMS_RECIPIENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_SMS_MESSAGE_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_SMS_TEXT_MESSAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_SMS_BINARY_MESSAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_OPTION_SMS_BINARY_MESSAGE_SUPPORTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc25d66u, 0xfe0du, 0x4114u, 0x9097970c93e920d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x1389u
}

val WPD_CATEGORY_STILL_IMAGE_CAPTURE: CValue<GUID> get() = guidOf(0x4fcd6982u, 0x22a2u, 0x4b05u, 0xa48b62d38bf27b32uL)

val WPD_COMMAND_STILL_IMAGE_CAPTURE_INITIATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4fcd6982u, 0x22a2u, 0x4b05u, 0xa48b62d38bf27b32uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_CATEGORY_MEDIA_CAPTURE: CValue<GUID> get() = guidOf(0x59b433bau, 0xfe44u, 0x4d8du, 0x808c6bcb9b0f15e8uL)

val WPD_COMMAND_MEDIA_CAPTURE_START: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x59b433bau, 0xfe44u, 0x4d8du, 0x808c6bcb9b0f15e8uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_MEDIA_CAPTURE_STOP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x59b433bau, 0xfe44u, 0x4d8du, 0x808c6bcb9b0f15e8uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_MEDIA_CAPTURE_PAUSE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x59b433bau, 0xfe44u, 0x4d8du, 0x808c6bcb9b0f15e8uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_CATEGORY_DEVICE_HINTS: CValue<GUID> get() = guidOf(0xd5fb92bu, 0xcb46u, 0x4c4fu, 0x83430bc3d3f17c84uL)

val WPD_COMMAND_DEVICE_HINTS_GET_CONTENT_LOCATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5fb92bu, 0xcb46u, 0x4c4fu, 0x83430bc3d3f17c84uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PROPERTY_DEVICE_HINTS_CONTENT_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5fb92bu, 0xcb46u, 0x4c4fu, 0x83430bc3d3f17c84uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_DEVICE_HINTS_CONTENT_LOCATIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5fb92bu, 0xcb46u, 0x4c4fu, 0x83430bc3d3f17c84uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_CLASS_EXTENSION_V1: CValue<GUID> get() = guidOf(0x33fb0d11u, 0x64a3u, 0x4facu, 0xb4c73dfeaa99b051uL)

val WPD_COMMAND_CLASS_EXTENSION_WRITE_DEVICE_INFORMATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x33fb0d11u, 0x64a3u, 0x4facu, 0xb4c73dfeaa99b051uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PROPERTY_CLASS_EXTENSION_DEVICE_INFORMATION_VALUES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x33fb0d11u, 0x64a3u, 0x4facu, 0xb4c73dfeaa99b051uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_CLASS_EXTENSION_DEVICE_INFORMATION_WRITE_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x33fb0d11u, 0x64a3u, 0x4facu, 0xb4c73dfeaa99b051uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_CLASS_EXTENSION_V2: CValue<GUID> get() = guidOf(0x7f0779b5u, 0xfa2bu, 0x4766u, 0x9cb2f73ba30b6758uL)

val WPD_COMMAND_CLASS_EXTENSION_REGISTER_SERVICE_INTERFACES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f0779b5u, 0xfa2bu, 0x4766u, 0x9cb2f73ba30b6758uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_CLASS_EXTENSION_UNREGISTER_SERVICE_INTERFACES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f0779b5u, 0xfa2bu, 0x4766u, 0x9cb2f73ba30b6758uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_PROPERTY_CLASS_EXTENSION_SERVICE_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f0779b5u, 0xfa2bu, 0x4766u, 0x9cb2f73ba30b6758uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_CLASS_EXTENSION_SERVICE_INTERFACES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f0779b5u, 0xfa2bu, 0x4766u, 0x9cb2f73ba30b6758uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_CLASS_EXTENSION_SERVICE_REGISTRATION_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f0779b5u, 0xfa2bu, 0x4766u, 0x9cb2f73ba30b6758uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_CATEGORY_NETWORK_CONFIGURATION: CValue<GUID> get() = guidOf(0x78f9c6fcu, 0x79b8u, 0x473cu, 0x90606bd23dd072c4uL)

val WPD_COMMAND_GENERATE_KEYPAIR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78f9c6fcu, 0x79b8u, 0x473cu, 0x90606bd23dd072c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_COMMIT_KEYPAIR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78f9c6fcu, 0x79b8u, 0x473cu, 0x90606bd23dd072c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_PROCESS_WIRELESS_PROFILE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78f9c6fcu, 0x79b8u, 0x473cu, 0x90606bd23dd072c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PROPERTY_PUBLIC_KEY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78f9c6fcu, 0x79b8u, 0x473cu, 0x90606bd23dd072c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_CATEGORY_SERVICE_COMMON: CValue<GUID> get() = guidOf(0x322f071du, 0x36efu, 0x477fu, 0xb4b56f52d734baeeuL)

val WPD_COMMAND_SERVICE_COMMON_GET_SERVICE_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x322f071du, 0x36efu, 0x477fu, 0xb4b56f52d734baeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_PROPERTY_SERVICE_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x322f071du, 0x36efu, 0x477fu, 0xb4b56f52d734baeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_CATEGORY_SERVICE_CAPABILITIES: CValue<GUID> get() = guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL)

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_SUPPORTED_METHODS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_SUPPORTED_METHODS_BY_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_METHOD_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_METHOD_PARAMETER_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_SUPPORTED_FORMATS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_FORMAT_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_SUPPORTED_FORMAT_PROPERTIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_FORMAT_PROPERTY_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_SUPPORTED_EVENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_EVENT_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_EVENT_PARAMETER_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_INHERITED_SERVICES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_FORMAT_RENDERING_PROFILES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_SUPPORTED_COMMANDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_COMMAND_SERVICE_CAPABILITIES_GET_COMMAND_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_SUPPORTED_METHODS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_METHOD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_METHOD_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_PARAMETER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_PARAMETER_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_FORMATS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_FORMAT_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_PROPERTY_KEYS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_PROPERTY_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_SUPPORTED_EVENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_EVENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f4u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_EVENT_ATTRIBUTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f5u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_INHERITANCE_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f6u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_INHERITED_SERVICES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f7u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_RENDERING_PROFILES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f8u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_SUPPORTED_COMMANDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f9u
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_COMMAND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3fau
}

val WPD_PROPERTY_SERVICE_CAPABILITIES_COMMAND_OPTIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x24457e74u, 0x2e9fu, 0x44f9u, 0x8c571d1bcb170b89uL).place(fmtid.ptr.reinterpret())
    pid = 0x3fbu
}

val WPD_CATEGORY_SERVICE_METHODS: CValue<GUID> get() = guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL)

val WPD_COMMAND_SERVICE_METHODS_START_INVOKE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMAND_SERVICE_METHODS_CANCEL_INVOKE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMAND_SERVICE_METHODS_END_INVOKE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_PROPERTY_SERVICE_METHOD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_SERVICE_METHOD_PARAMETER_VALUES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_SERVICE_METHOD_RESULT_VALUES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_SERVICE_METHOD_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_SERVICE_METHOD_HRESULT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2d521ca8u, 0xc1b0u, 0x4268u, 0xa342cf19321569bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_RESOURCE_DEFAULT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe81e79beu, 0x34f0u, 0x41bfu, 0xb53ff1a06ae87842uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_CONTACT_PHOTO: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2c4d6803u, 0x80eau, 0x4580u, 0xaf9a5be1a23eddcbuL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_THUMBNAIL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc7c407bau, 0x98fau, 0x46b5u, 0x996023fec124cfdeuL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_ICON: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf195fed8u, 0xaa28u, 0x4ee3u, 0xb153e182dd5edc39uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_AUDIO_CLIP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3bc13982u, 0x85b1u, 0x48e0u, 0x95a68d3ad06be117uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_ALBUM_ART: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf02aa354u, 0x2300u, 0x4e2du, 0xa1b93b6730f7fa21uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_GENERIC: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb9b9f515u, 0xba70u, 0x4647u, 0x94dcfa4925e95a07uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_VIDEO_CLIP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb566ee42u, 0x6368u, 0x4290u, 0x866270182fb79f20uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_RESOURCE_BRANDING_ART: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb633b1aeu, 0x6cafu, 0x4a87u, 0x958922ded6dd5899uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val WPD_OBJECT_FORMAT_PROPERTIES_ONLY: CValue<GUID> get() = guidOf(0x30010000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_UNSPECIFIED: CValue<GUID> get() = guidOf(0x30000000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_SCRIPT: CValue<GUID> get() = guidOf(0x30020000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_EXECUTABLE: CValue<GUID> get() = guidOf(0x30030000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_TEXT: CValue<GUID> get() = guidOf(0x30040000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_HTML: CValue<GUID> get() = guidOf(0x30050000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_DPOF: CValue<GUID> get() = guidOf(0x30060000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_AIFF: CValue<GUID> get() = guidOf(0x30070000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_WAVE: CValue<GUID> get() = guidOf(0x30080000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MP3: CValue<GUID> get() = guidOf(0x30090000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_AVI: CValue<GUID> get() = guidOf(0x300a0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MPEG: CValue<GUID> get() = guidOf(0x300b0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ASF: CValue<GUID> get() = guidOf(0x300c0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_EXIF: CValue<GUID> get() = guidOf(0x38010000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_TIFFEP: CValue<GUID> get() = guidOf(0x38020000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_FLASHPIX: CValue<GUID> get() = guidOf(0x38030000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_BMP: CValue<GUID> get() = guidOf(0x38040000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_CIFF: CValue<GUID> get() = guidOf(0x38050000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_GIF: CValue<GUID> get() = guidOf(0x38070000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_JFIF: CValue<GUID> get() = guidOf(0x38080000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_PCD: CValue<GUID> get() = guidOf(0x38090000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_PICT: CValue<GUID> get() = guidOf(0x380a0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_PNG: CValue<GUID> get() = guidOf(0x380b0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_TIFF: CValue<GUID> get() = guidOf(0x380d0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_TIFFIT: CValue<GUID> get() = guidOf(0x380e0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_JP2: CValue<GUID> get() = guidOf(0x380f0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_JPX: CValue<GUID> get() = guidOf(0x38100000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_WBMP: CValue<GUID> get() = guidOf(0xb8030000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_JPEGXR: CValue<GUID> get() = guidOf(0xb8040000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_WINDOWSIMAGEFORMAT: CValue<GUID> get() = guidOf(0xb8810000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_WMA: CValue<GUID> get() = guidOf(0xb9010000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_WMV: CValue<GUID> get() = guidOf(0xb9810000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_WPLPLAYLIST: CValue<GUID> get() = guidOf(0xba100000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_M3UPLAYLIST: CValue<GUID> get() = guidOf(0xba110000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MPLPLAYLIST: CValue<GUID> get() = guidOf(0xba120000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ASXPLAYLIST: CValue<GUID> get() = guidOf(0xba130000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_PLSPLAYLIST: CValue<GUID> get() = guidOf(0xba140000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ABSTRACT_CONTACT_GROUP: CValue<GUID> get() = guidOf(0xba060000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ABSTRACT_MEDIA_CAST: CValue<GUID> get() = guidOf(0xba0b0000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_VCALENDAR1: CValue<GUID> get() = guidOf(0xbe020000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ICALENDAR: CValue<GUID> get() = guidOf(0xbe030000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ABSTRACT_CONTACT: CValue<GUID> get() = guidOf(0xbb810000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_VCARD2: CValue<GUID> get() = guidOf(0xbb820000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_VCARD3: CValue<GUID> get() = guidOf(0xbb830000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_XML: CValue<GUID> get() = guidOf(0xba820000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_AAC: CValue<GUID> get() = guidOf(0xb9030000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_AUDIBLE: CValue<GUID> get() = guidOf(0xb9040000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_FLAC: CValue<GUID> get() = guidOf(0xb9060000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_QCELP: CValue<GUID> get() = guidOf(0xb9070000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_AMR: CValue<GUID> get() = guidOf(0xb9080000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_OGG: CValue<GUID> get() = guidOf(0xb9020000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MP4: CValue<GUID> get() = guidOf(0xb9820000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MP2: CValue<GUID> get() = guidOf(0xb9830000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MICROSOFT_WORD: CValue<GUID> get() = guidOf(0xba830000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MHT_COMPILED_HTML: CValue<GUID> get() = guidOf(0xba840000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MICROSOFT_EXCEL: CValue<GUID> get() = guidOf(0xba850000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MICROSOFT_POWERPOINT: CValue<GUID> get() = guidOf(0xba860000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_3GP: CValue<GUID> get() = guidOf(0xb9840000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_3G2: CValue<GUID> get() = guidOf(0xb9850000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_AVCHD: CValue<GUID> get() = guidOf(0xb9860000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_ATSCTS: CValue<GUID> get() = guidOf(0xb9870000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_DVBTS: CValue<GUID> get() = guidOf(0xb9880000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_FORMAT_MKV: CValue<GUID> get() = guidOf(0xb9900000u, 0xae6cu, 0x4804u, 0x98bac57b46965fe7uL)

val WPD_OBJECT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_OBJECT_PARENT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_OBJECT_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_OBJECT_PERSISTENT_UNIQUE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_OBJECT_FORMAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_OBJECT_ISHIDDEN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_OBJECT_ISSYSTEM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_OBJECT_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_OBJECT_ORIGINAL_FILE_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_OBJECT_NON_CONSUMABLE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_OBJECT_KEYWORDS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_OBJECT_SYNC_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_OBJECT_IS_DRM_PROTECTED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val WPD_OBJECT_DATE_CREATED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val WPD_OBJECT_DATE_MODIFIED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val WPD_OBJECT_DATE_AUTHORED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val WPD_OBJECT_BACK_REFERENCES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val WPD_OBJECT_CAN_DELETE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val WPD_OBJECT_LANGUAGE_LOCALE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef6b490du, 0x5cd8u, 0x437au, 0xaffcda8b60ee4a3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val WPD_FOLDER_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x7e9a7abfu, 0xe568u, 0x4b34u, 0xaa2f13bb12ab177duL)

val WPD_FOLDER_CONTENT_TYPES_ALLOWED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7e9a7abfu, 0xe568u, 0x4b34u, 0xaa2f13bb12ab177duL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_IMAGE_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL)

val WPD_IMAGE_BITDEPTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_IMAGE_CROPPED_STATUS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_IMAGE_COLOR_CORRECTED_STATUS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_IMAGE_FNUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_IMAGE_EXPOSURE_TIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_IMAGE_EXPOSURE_INDEX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_IMAGE_HORIZONTAL_RESOLUTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_IMAGE_VERTICAL_RESOLUTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63d64908u, 0x9fa1u, 0x479fu, 0x85ba9952216447dbuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_DOCUMENT_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xb110203u, 0xeb95u, 0x4f02u, 0x93e097c631493ad5uL)

val WPD_MEDIA_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL)

val WPD_MEDIA_TOTAL_BITRATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_MEDIA_BITRATE_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_MEDIA_COPYRIGHT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_MEDIA_SUBSCRIPTION_CONTENT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_MEDIA_USE_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_MEDIA_SKIP_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_MEDIA_LAST_ACCESSED_TIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_MEDIA_PARENTAL_RATING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_MEDIA_META_GENRE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_MEDIA_COMPOSER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_MEDIA_EFFECTIVE_RATING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_MEDIA_SUB_TITLE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_MEDIA_RELEASE_DATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_MEDIA_SAMPLE_RATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_MEDIA_STAR_RATING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_MEDIA_USER_EFFECTIVE_RATING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val WPD_MEDIA_TITLE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val WPD_MEDIA_DURATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val WPD_MEDIA_BUY_NOW: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val WPD_MEDIA_ENCODING_PROFILE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val WPD_MEDIA_WIDTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val WPD_MEDIA_HEIGHT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val WPD_MEDIA_ARTIST: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val WPD_MEDIA_ALBUM_ARTIST: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val WPD_MEDIA_OWNER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val WPD_MEDIA_MANAGING_EDITOR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val WPD_MEDIA_WEBMASTER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val WPD_MEDIA_SOURCE_URL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val WPD_MEDIA_DESTINATION_URL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val WPD_MEDIA_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val WPD_MEDIA_GENRE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val WPD_MEDIA_TIME_BOOKMARK: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val WPD_MEDIA_OBJECT_BOOKMARK: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val WPD_MEDIA_LAST_BUILD_DATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val WPD_MEDIA_BYTE_BOOKMARK: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val WPD_MEDIA_TIME_TO_LIVE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val WPD_MEDIA_GUID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val WPD_MEDIA_SUB_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x27u
}

val WPD_MEDIA_AUDIO_ENCODING_PROFILE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ed8ba05u, 0xad3u, 0x42dcu, 0xb0d0bc95ac396ac8uL).place(fmtid.ptr.reinterpret())
    pid = 0x31u
}

val WPD_CONTACT_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL)

val WPD_CONTACT_DISPLAY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_CONTACT_FIRST_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_CONTACT_MIDDLE_NAMES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_CONTACT_LAST_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_CONTACT_PREFIX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_CONTACT_SUFFIX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_CONTACT_PHONETIC_FIRST_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_CONTACT_PHONETIC_LAST_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_CONTACT_PERSONAL_FULL_POSTAL_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_CONTACT_PERSONAL_POSTAL_ADDRESS_LINE1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_CONTACT_PERSONAL_POSTAL_ADDRESS_LINE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_CONTACT_PERSONAL_POSTAL_ADDRESS_CITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_CONTACT_PERSONAL_POSTAL_ADDRESS_REGION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_CONTACT_PERSONAL_POSTAL_ADDRESS_POSTAL_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_CONTACT_PERSONAL_POSTAL_ADDRESS_COUNTRY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_CONTACT_BUSINESS_FULL_POSTAL_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val WPD_CONTACT_BUSINESS_POSTAL_ADDRESS_LINE1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val WPD_CONTACT_BUSINESS_POSTAL_ADDRESS_LINE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val WPD_CONTACT_BUSINESS_POSTAL_ADDRESS_CITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val WPD_CONTACT_BUSINESS_POSTAL_ADDRESS_REGION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val WPD_CONTACT_BUSINESS_POSTAL_ADDRESS_POSTAL_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val WPD_CONTACT_BUSINESS_POSTAL_ADDRESS_COUNTRY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val WPD_CONTACT_OTHER_FULL_POSTAL_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val WPD_CONTACT_OTHER_POSTAL_ADDRESS_LINE1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val WPD_CONTACT_OTHER_POSTAL_ADDRESS_LINE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val WPD_CONTACT_OTHER_POSTAL_ADDRESS_CITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val WPD_CONTACT_OTHER_POSTAL_ADDRESS_REGION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val WPD_CONTACT_OTHER_POSTAL_ADDRESS_POSTAL_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val WPD_CONTACT_OTHER_POSTAL_ADDRESS_POSTAL_COUNTRY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val WPD_CONTACT_PRIMARY_EMAIL_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val WPD_CONTACT_PERSONAL_EMAIL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val WPD_CONTACT_PERSONAL_EMAIL2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val WPD_CONTACT_BUSINESS_EMAIL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val WPD_CONTACT_BUSINESS_EMAIL2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val WPD_CONTACT_OTHER_EMAILS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val WPD_CONTACT_PRIMARY_PHONE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val WPD_CONTACT_PERSONAL_PHONE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val WPD_CONTACT_PERSONAL_PHONE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x27u
}

val WPD_CONTACT_BUSINESS_PHONE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x28u
}

val WPD_CONTACT_BUSINESS_PHONE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x29u
}

val WPD_CONTACT_MOBILE_PHONE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2au
}

val WPD_CONTACT_MOBILE_PHONE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2bu
}

val WPD_CONTACT_PERSONAL_FAX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2cu
}

val WPD_CONTACT_BUSINESS_FAX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2du
}

val WPD_CONTACT_PAGER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2eu
}

val WPD_CONTACT_OTHER_PHONES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x2fu
}

val WPD_CONTACT_PRIMARY_WEB_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x30u
}

val WPD_CONTACT_PERSONAL_WEB_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x31u
}

val WPD_CONTACT_BUSINESS_WEB_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x32u
}

val WPD_CONTACT_INSTANT_MESSENGER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x33u
}

val WPD_CONTACT_INSTANT_MESSENGER2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x34u
}

val WPD_CONTACT_INSTANT_MESSENGER3: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x35u
}

val WPD_CONTACT_COMPANY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x36u
}

val WPD_CONTACT_PHONETIC_COMPANY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x37u
}

val WPD_CONTACT_ROLE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x38u
}

val WPD_CONTACT_BIRTHDATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x39u
}

val WPD_CONTACT_PRIMARY_FAX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3au
}

val WPD_CONTACT_SPOUSE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3bu
}

val WPD_CONTACT_CHILDREN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3cu
}

val WPD_CONTACT_ASSISTANT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3du
}

val WPD_CONTACT_ANNIVERSARY_DATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3eu
}

val WPD_CONTACT_RINGTONE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfbd4fdabu, 0x987du, 0x4777u, 0xb3f9726185a9312buL).place(fmtid.ptr.reinterpret())
    pid = 0x3fu
}

val WPD_MUSIC_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL)

val WPD_MUSIC_ALBUM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_MUSIC_TRACK: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_MUSIC_LYRICS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_MUSIC_MOOD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_AUDIO_BITRATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_AUDIO_CHANNEL_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_AUDIO_FORMAT_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_AUDIO_BIT_DEPTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_AUDIO_BLOCK_ALIGNMENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb324f56au, 0xdc5du, 0x46e5u, 0xb6dfd2ea414888c6uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_VIDEO_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL)

val WPD_VIDEO_AUTHOR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_VIDEO_RECORDEDTV_STATION_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_VIDEO_RECORDEDTV_CHANNEL_NUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_VIDEO_RECORDEDTV_REPEAT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_VIDEO_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_VIDEO_CREDITS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_VIDEO_KEY_FRAME_DISTANCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_VIDEO_QUALITY_SETTING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_VIDEO_SCAN_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_VIDEO_BITRATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_VIDEO_FOURCC_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_VIDEO_FRAMERATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346f2163u, 0xf998u, 0x4146u, 0x8b01d19b4c00de9auL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_COMMON_INFORMATION_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL)

val WPD_COMMON_INFORMATION_SUBJECT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_COMMON_INFORMATION_BODY_TEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_COMMON_INFORMATION_PRIORITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_COMMON_INFORMATION_START_DATETIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_COMMON_INFORMATION_END_DATETIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_COMMON_INFORMATION_NOTES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb28ae94bu, 0x5a4u, 0x4e8eu, 0xbe0172cc7e099d8fuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_MEMO_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x5ffbfc7bu, 0x7483u, 0x41adu, 0xafb9da3f4e592b8duL)

val WPD_EMAIL_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL)

val WPD_EMAIL_TO_LINE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_EMAIL_CC_LINE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_EMAIL_BCC_LINE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_EMAIL_HAS_BEEN_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_EMAIL_RECEIVED_TIME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_EMAIL_HAS_ATTACHMENTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_EMAIL_SENDER_ADDRESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41f8f65au, 0x5484u, 0x4782u, 0xb13d4740dd7c37c5uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_APPOINTMENT_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL)

val WPD_APPOINTMENT_LOCATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_APPOINTMENT_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val WPD_APPOINTMENT_REQUIRED_ATTENDEES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_APPOINTMENT_OPTIONAL_ATTENDEES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val WPD_APPOINTMENT_ACCEPTED_ATTENDEES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_APPOINTMENT_RESOURCES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_APPOINTMENT_TENTATIVE_ATTENDEES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_APPOINTMENT_DECLINED_ATTENDEES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf99efd03u, 0x431du, 0x40d8u, 0xa1c94e220d9c88d3uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_TASK_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0xe354e95eu, 0xd8a0u, 0x4637u, 0xa03a0cb26838dbc7uL)

val WPD_TASK_STATUS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe354e95eu, 0xd8a0u, 0x4637u, 0xa03a0cb26838dbc7uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPD_TASK_PERCENT_COMPLETE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe354e95eu, 0xd8a0u, 0x4637u, 0xa03a0cb26838dbc7uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val WPD_TASK_REMINDER_DATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe354e95eu, 0xd8a0u, 0x4637u, 0xa03a0cb26838dbc7uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val WPD_TASK_OWNER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe354e95eu, 0xd8a0u, 0x4637u, 0xa03a0cb26838dbc7uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_SMS_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x7e1074ccu, 0x50ffu, 0x4dd1u, 0xa74253be6f093a0duL)

val WPD_SMS_PROVIDER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7e1074ccu, 0x50ffu, 0x4dd1u, 0xa74253be6f093a0duL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_SMS_TIMEOUT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7e1074ccu, 0x50ffu, 0x4dd1u, 0xa74253be6f093a0duL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_SMS_MAX_PAYLOAD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7e1074ccu, 0x50ffu, 0x4dd1u, 0xa74253be6f093a0duL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_SMS_ENCODING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7e1074ccu, 0x50ffu, 0x4dd1u, 0xa74253be6f093a0duL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPD_SECTION_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x516afd2bu, 0xc64eu, 0x44f0u, 0x98dcbee1c88f7d66uL)

val WPD_SECTION_DATA_OFFSET: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x516afd2bu, 0xc64eu, 0x44f0u, 0x98dcbee1c88f7d66uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPD_SECTION_DATA_LENGTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x516afd2bu, 0xc64eu, 0x44f0u, 0x98dcbee1c88f7d66uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPD_SECTION_DATA_UNITS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x516afd2bu, 0xc64eu, 0x44f0u, 0x98dcbee1c88f7d66uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPD_SECTION_DATA_REFERENCED_OBJECT_RESOURCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x516afd2bu, 0xc64eu, 0x44f0u, 0x98dcbee1c88f7d66uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

const val NAME_Undefined: String = "Undefined"

const val NAME_Association: String = "Association"

const val NAME_DeviceScript: String = "DeviceScript"

const val NAME_DeviceExecutable: String = "DeviceExecutable"

const val NAME_TextDocument: String = "TextDocument"

const val NAME_HTMLDocument: String = "HTMLDocument"

const val NAME_DPOFDocument: String = "DPOFDocument"

const val NAME_AIFFFile: String = "AIFFFile"

const val NAME_WAVFile: String = "WAVFile"

const val NAME_MP3File: String = "MP3File"

const val NAME_AVIFile: String = "AVIFile"

const val NAME_MPEGFile: String = "MPEGFile"

const val NAME_ASFFile: String = "ASFFile"

const val NAME_UnknownImage: String = "UnknownImage"

const val NAME_EXIFImage: String = "EXIFImage"

const val NAME_TIFFEPImage: String = "TIFFEPImage"

const val NAME_FlashPixImage: String = "FlashPixImage"

const val NAME_BMPImage: String = "BMPImage"

const val NAME_CIFFImage: String = "CIFFImage"

const val NAME_GIFImage: String = "GIFImage"

const val NAME_JFIFImage: String = "JFIFImage"

const val NAME_PCDImage: String = "PCDImage"

const val NAME_PICTImage: String = "PICTImage"

const val NAME_PNGImage: String = "PNGImage"

const val NAME_TIFFImage: String = "TIFFImage"

const val NAME_TIFFITImage: String = "TIFFITImage"

const val NAME_JP2Image: String = "JP2Image"

const val NAME_JPXImage: String = "JPXImage"

const val NAME_FirmwareFile: String = "FirmwareFile"

const val NAME_WBMPImage: String = "WBMPImage"

const val NAME_JPEGXRImage: String = "JPEGXRImage"

const val NAME_HDPhotoImage: String = "HDPhotoImage"

const val NAME_UndefinedAudio: String = "UndefinedAudio"

const val NAME_WMAFile: String = "WMAFile"

const val NAME_OGGFile: String = "OGGFile"

const val NAME_AACFile: String = "AACFile"

const val NAME_AudibleFile: String = "AudibleFile"

const val NAME_FLACFile: String = "FLACFile"

const val NAME_QCELPFile: String = "QCELPFile"

const val NAME_AMRFile: String = "AMRFile"

const val NAME_UndefinedVideo: String = "UndefinedVideo"

const val NAME_WMVFile: String = "WMVFile"

const val NAME_MPEG4File: String = "MPEG4File"

const val NAME_MPEG2File: String = "MPEG2File"

const val NAME_3GPPFile: String = "3GPPFile"

const val NAME_3GPP2File: String = "3GPP2File"

const val NAME_AVCHDFile: String = "AVCHDFile"

const val NAME_ATSCTSFile: String = "ATSCTSFile"

const val NAME_DVBTSFile: String = "DVBTSFile"

const val NAME_UndefinedCollection: String = "UndefinedCollection"

const val NAME_AbstractMultimediaAlbum: String = "AbstractMultimediaAlbum"

const val NAME_AbstractImageAlbum: String = "AbstractImageAlbum"

const val NAME_AbstractAudioAlbum: String = "AbstractAudioAlbum"

const val NAME_AbstractVideoAlbum: String = "AbstractVideoAlbum"

const val NAME_AbstractAudioVideoAlbum: String = "AbstractAudioVideoAlbum"

const val NAME_AbstractChapteredProduction: String = "AbstractChapteredProduction"

const val NAME_AbstractAudioPlaylist: String = "AbstractAudioPlaylist"

const val NAME_AbstractVideoPlaylist: String = "AbstractVideoPlaylist"

const val NAME_AbstractMediacast: String = "AbstractMediacast"

const val NAME_WPLPlaylist: String = "WPLPlaylist"

const val NAME_M3UPlaylist: String = "M3UPlaylist"

const val NAME_MPLPlaylist: String = "MPLPlaylist"

const val NAME_ASXPlaylist: String = "ASXPlaylist"

const val NAME_PSLPlaylist: String = "PSLPlaylist"

const val NAME_UndefinedDocument: String = "UndefinedDocument"

const val NAME_AbstractDocument: String = "AbstractDocument"

const val NAME_XMLDocument: String = "XMLDocument"

const val NAME_WordDocument: String = "WordDocument"

const val NAME_MHTDocument: String = "MHTDocument"

const val NAME_ExcelDocument: String = "ExcelDocument"

const val NAME_PowerPointDocument: String = "PowerPointDocument"

const val NAME_GenericObj_ObjectID: String = "ObjectID"

const val NAME_GenericObj_ReferenceParentID: String = "ReferenceParentID"

const val NAME_GenericObj_StorageID: String = "StorageID"

const val NAME_GenericObj_ObjectFormat: String = "ObjectFormat"

const val NAME_GenericObj_ProtectionStatus: String = "ProtectionStatus"

const val NAME_GenericObj_ObjectSize: String = "ObjectSize"

const val NAME_GenericObj_AssociationType: String = "AssociationType"

const val NAME_GenericObj_AssociationDesc: String = "AssociationDesc"

const val NAME_GenericObj_ObjectFileName: String = "ObjectFileName"

const val NAME_GenericObj_DateCreated: String = "DateCreated"

const val NAME_GenericObj_DateModified: String = "DateModified"

const val NAME_GenericObj_Keywords: String = "Keywords"

const val NAME_GenericObj_ParentID: String = "ParentID"

const val NAME_GenericObj_AllowedFolderContents: String = "AllowedFolderContents"

const val NAME_GenericObj_Hidden: String = "Hidden"

const val NAME_GenericObj_SystemObject: String = "SystemObject"

const val NAME_GenericObj_PersistentUID: String = "PersistentUID"

const val NAME_GenericObj_SyncID: String = "SyncID"

const val NAME_GenericObj_PropertyBag: String = "PropertyBag"

const val NAME_GenericObj_Name: String = "Name"

const val NAME_MediaObj_Artist: String = "Artist"

const val NAME_GenericObj_DateAuthored: String = "DateAuthored"

const val NAME_GenericObj_Description: String = "Description"

const val NAME_GenericObj_LanguageLocale: String = "LanguageLocale"

const val NAME_GenericObj_Copyright: String = "Copyright"

const val NAME_VideoObj_Source: String = "Source"

const val NAME_MediaObj_GeographicOrigin: String = "GeographicOrigin"

const val NAME_GenericObj_DateAdded: String = "DateAdded"

const val NAME_GenericObj_NonConsumable: String = "NonConsumable"

const val NAME_GenericObj_Corrupt: String = "Corrupt"

const val NAME_MediaObj_Width: String = "Width"

const val NAME_MediaObj_Height: String = "Height"

const val NAME_MediaObj_Duration: String = "Duration"

const val NAME_MediaObj_UserRating: String = "UserRating"

const val NAME_MediaObj_Track: String = "Track"

const val NAME_MediaObj_Genre: String = "Genre"

const val NAME_MediaObj_Credits: String = "Credits"

const val NAME_AudioObj_Lyrics: String = "Lyrics"

const val NAME_MediaObj_SubscriptionContentID: String = "SubscriptionContentID"

const val NAME_MediaObj_Producer: String = "Producer"

const val NAME_MediaObj_UseCount: String = "UseCount"

const val NAME_MediaObj_SkipCount: String = "SkipCount"

const val NAME_GenericObj_DateAccessed: String = "DateAccessed"

const val NAME_MediaObj_ParentalRating: String = "ParentalRating"

const val NAME_MediaObj_MediaType: String = "MediaType"

const val NAME_MediaObj_Composer: String = "Composer"

const val NAME_MediaObj_EffectiveRating: String = "EffectiveRating"

const val NAME_MediaObj_Subtitle: String = "Subtitle"

const val NAME_MediaObj_DateOriginalRelease: String = "DateOriginalRelease"

const val NAME_MediaObj_AlbumName: String = "AlbumName"

const val NAME_MediaObj_AlbumArtist: String = "AlbumArtist"

const val NAME_MediaObj_Mood: String = "Mood"

const val NAME_GenericObj_DRMStatus: String = "DRMStatus"

const val NAME_GenericObj_SubDescription: String = "SubDescription"

const val NAME_ImageObj_IsCropped: String = "IsCropped"

const val NAME_ImageObj_IsColorCorrected: String = "IsColorCorrected"

const val NAME_ImageObj_ImageBitDepth: String = "ImageBitDepth"

const val NAME_ImageObj_Aperature: String = "Aperature"

const val NAME_ImageObj_Exposure: String = "Exposure"

const val NAME_ImageObj_ISOSpeed: String = "ISOSpeed"

const val NAME_MediaObj_Owner: String = "Owner"

const val NAME_MediaObj_Editor: String = "Editor"

const val NAME_MediaObj_WebMaster: String = "WebMaster"

const val NAME_MediaObj_URLSource: String = "URLSource"

const val NAME_MediaObj_URLLink: String = "URLLink"

const val NAME_MediaObj_BookmarkTime: String = "BookmarkTime"

const val NAME_MediaObj_BookmarkObject: String = "BookmarkObject"

const val NAME_MediaObj_BookmarkByte: String = "BookmarkByte"

const val NAME_GenericObj_DateRevised: String = "DateRevised"

const val NAME_GenericObj_TimeToLive: String = "TimeToLive"

const val NAME_MediaObj_MediaUID: String = "MediaUID"

const val NAME_MediaObj_TotalBitRate: String = "TotalBitRate"

const val NAME_MediaObj_BitRateType: String = "BitRateType"

const val NAME_MediaObj_SampleRate: String = "SampleRate"

const val NAME_AudioObj_Channels: String = "Channels"

const val NAME_AudioObj_AudioBitDepth: String = "AudioBitDepth"

const val NAME_AudioObj_AudioBlockAlignment: String = "AudioBlockAlignment"

const val NAME_VideoObj_ScanType: String = "ScanType"

const val NAME_AudioObj_AudioFormatCode: String = "AudioFormatCode"

const val NAME_AudioObj_AudioBitRate: String = "AudioBitRate"

const val NAME_VideoObj_VideoFormatCode: String = "VideoFormatCode"

const val NAME_VideoObj_VideoBitRate: String = "VideoBitRate"

const val NAME_VideoObj_VideoFrameRate: String = "VideoFrameRate"

const val NAME_VideoObj_KeyFrameDistance: String = "KeyFrameDistance"

const val NAME_MediaObj_BufferSize: String = "BufferSize"

const val NAME_MediaObj_EncodingQuality: String = "EncodingQuality"

const val NAME_MediaObj_EncodingProfile: String = "EncodingProfile"

const val NAME_MediaObj_AudioEncodingProfile: String = "AudioEncodingProfile"

const val DEVSVC_SERVICEINFO_VERSION: UInt = 0x64u

const val DEVSVCTYPE_DEFAULT: UInt = 0x0u

const val DEVSVCTYPE_ABSTRACT: UInt = 0x1u

const val NAME_Services_ServiceDisplayName: String = "ServiceDisplayName"

const val NAME_Services_ServiceIcon: String = "ServiceIcon"

const val NAME_Services_ServiceLocale: String = "ServiceLocale"

const val NAME_CalendarSvc: String = "Calendar"

const val TYPE_CalendarSvc: UInt = 0x0u

const val NAME_CalendarSvc_SyncWindowStart: String = "SyncWindowStart"

const val NAME_CalendarSvc_SyncWindowEnd: String = "SyncWindowEnd"

const val NAME_AbstractActivity: String = "AbstractActivity"

const val NAME_AbstractActivityOccurrence: String = "AbstractActivityOccurrence"

const val NAME_VCalendar1Activity: String = "VCalendar1"

const val NAME_ICalendarActivity: String = "ICalendar"

const val NAME_CalendarObj_Location: String = "Location"

const val NAME_CalendarObj_Accepted: String = "Accepted"

const val NAME_CalendarObj_Tentative: String = "Tentative"

const val NAME_CalendarObj_Declined: String = "Declined"

const val NAME_CalendarObj_TimeZone: String = "TimeZone"

const val NAME_CalendarObj_ReminderOffset: String = "ReminderOffset"

const val NAME_CalendarObj_BusyStatus: String = "BusyStatus"

const val ENUM_CalendarObj_BusyStatusFree: UInt = 0x0u

const val ENUM_CalendarObj_BusyStatusBusy: UInt = 0x1u

const val ENUM_CalendarObj_BusyStatusOutOfOffice: UInt = 0x2u

const val ENUM_CalendarObj_BusyStatusTentative: UInt = 0x3u

const val NAME_CalendarObj_PatternStartTime: String = "PatternStartTime"

const val NAME_CalendarObj_PatternDuration: String = "PatternDuration"

const val NAME_CalendarObj_BeginDateTime: String = "BeginDateTime"

const val NAME_CalendarObj_EndDateTime: String = "EndDateTime"

const val NAME_HintsSvc: String = "Hints"

const val TYPE_HintsSvc: UInt = 0x0u

const val NAME_MessageSvc: String = "Message"

const val TYPE_MessageSvc: UInt = 0x0u

const val NAME_AbstractMessage: String = "AbstractMessage"

const val NAME_AbstractMessageFolder: String = "AbstractMessageFolder"

const val NAME_MessageObj_Subject: String = "Subject"

const val NAME_MessageObj_Body: String = "Body"

const val NAME_MessageObj_Priority: String = "Priority"

const val ENUM_MessageObj_PriorityHighest: UInt = 0x2u

const val ENUM_MessageObj_PriorityNormal: UInt = 0x1u

const val ENUM_MessageObj_PriorityLowest: UInt = 0x0u

const val NAME_MessageObj_Category: String = "Category"

const val NAME_MessageObj_Sender: String = "Sender"

const val NAME_MessageObj_To: String = "To"

const val NAME_MessageObj_CC: String = "CC"

const val NAME_MessageObj_BCC: String = "BCC"

const val NAME_MessageObj_Read: String = "Read"

const val ENUM_MessageObj_ReadFalse: UInt = 0x0u

const val ENUM_MessageObj_ReadTrue: UInt = 0xffu

const val NAME_MessageObj_ReceivedTime: String = "ReceivedTime"

const val NAME_MessageObj_PatternOriginalDateTime: String = "PatternOriginalDateTime"

const val NAME_MessageObj_PatternType: String = "PatternType"

const val ENUM_MessageObj_PatternTypeDaily: UInt = 0x1u

const val ENUM_MessageObj_PatternTypeWeekly: UInt = 0x2u

const val ENUM_MessageObj_PatternTypeMonthly: UInt = 0x3u

const val ENUM_MessageObj_PatternTypeYearly: UInt = 0x4u

const val NAME_MessageObj_PatternValidStartDate: String = "PatternValidStartDate"

const val NAME_MessageObj_PatternValidEndDate: String = "PatternValidEndDate"

const val NAME_MessageObj_PatternPeriod: String = "PatternPeriod"

const val NAME_MessageObj_PatternDayOfWeek: String = "PatternDayOfWeek"

const val FLAG_MessageObj_DayOfWeekNone: UInt = 0x0u

const val FLAG_MessageObj_DayOfWeekSunday: UInt = 0x1u

const val FLAG_MessageObj_DayOfWeekMonday: UInt = 0x2u

const val FLAG_MessageObj_DayOfWeekTuesday: UInt = 0x4u

const val FLAG_MessageObj_DayOfWeekWednesday: UInt = 0x8u

const val FLAG_MessageObj_DayOfWeekThursday: UInt = 0x10u

const val FLAG_MessageObj_DayOfWeekFriday: UInt = 0x20u

const val FLAG_MessageObj_DayOfWeekSaturday: UInt = 0x40u

const val NAME_MessageObj_PatternDayOfMonth: String = "PatternDayOfMonth"

const val RANGEMIN_MessageObj_PatternDayOfMonth: UInt = 0x1u

const val RANGEMAX_MessageObj_PatternDayOfMonth: UInt = 0x1fu

const val RANGESTEP_MessageObj_PatternDayOfMonth: UInt = 0x1u

const val NAME_MessageObj_PatternMonthOfYear: String = "PatternMonthOfYear"

const val RANGEMIN_MessageObj_PatternMonthOfYear: UInt = 0x1u

const val RANGEMAX_MessageObj_PatternMonthOfYear: UInt = 0xcu

const val RANGESTEP_MessageObj_PatternMonthOfYear: UInt = 0x1u

const val NAME_MessageObj_PatternInstance: String = "PatternInstance"

const val ENUM_MessageObj_PatternInstanceNone: UInt = 0x0u

const val ENUM_MessageObj_PatternInstanceFirst: UInt = 0x1u

const val ENUM_MessageObj_PatternInstanceSecond: UInt = 0x2u

const val ENUM_MessageObj_PatternInstanceThird: UInt = 0x3u

const val ENUM_MessageObj_PatternInstanceFourth: UInt = 0x4u

const val ENUM_MessageObj_PatternInstanceLast: UInt = 0x5u

const val NAME_MessageObj_PatternDeleteDates: String = "PatternDeleteDates"

const val NAME_DeviceMetadataSvc: String = "Metadata"

const val TYPE_DeviceMetadataSvc: UInt = 0x0u

const val NAME_DeviceMetadataCAB: String = "DeviceMetadataCAB"

const val NAME_DeviceMetadataObj_ContentID: String = "ContentID"

const val NAME_DeviceMetadataObj_DefaultCAB: String = "DefaultCAB"

const val ENUM_DeviceMetadataObj_DefaultCABFalse: UInt = 0x0u

const val ENUM_DeviceMetadataObj_DefaultCABTrue: UInt = 0x1u

const val NAME_NotesSvc: String = "Notes"

const val TYPE_NotesSvc: UInt = 0x0u

const val NAME_AbstractNote: String = "AbstractNote"

const val NAME_StatusSvc: String = "Status"

const val TYPE_StatusSvc: UInt = 0x0u

const val NAME_StatusSvc_SignalStrength: String = "SignalStrength"

const val RANGEMIN_StatusSvc_SignalStrength: UInt = 0x0u

const val RANGEMAX_StatusSvc_SignalStrength: UInt = 0x4u

const val RANGESTEP_StatusSvc_SignalStrength: UInt = 0x1u

const val NAME_StatusSvc_TextMessages: String = "TextMessages"

const val RANGEMAX_StatusSvc_TextMessages: UInt = 0xffu

const val NAME_StatusSvc_NewPictures: String = "NewPictures"

const val RANGEMAX_StatusSvc_NewPictures: UInt = 0xffffu

const val NAME_StatusSvc_MissedCalls: String = "MissedCalls"

const val RANGEMAX_StatusSvc_MissedCalls: UInt = 0xffu

const val NAME_StatusSvc_VoiceMail: String = "VoiceMail"

const val RANGEMAX_StatusSvc_VoiceMail: UInt = 0xffu

const val NAME_StatusSvc_NetworkName: String = "NetworkName"

const val NAME_StatusSvc_NetworkType: String = "NetworkType"

const val NAME_StatusSvc_Roaming: String = "Roaming"

const val ENUM_StatusSvc_RoamingInactive: UInt = 0x0u

const val ENUM_StatusSvc_RoamingActive: UInt = 0x1u

const val ENUM_StatusSvc_RoamingUnknown: UInt = 0x2u

const val NAME_StatusSvc_BatteryLife: String = "BatteryLife"

const val RANGEMIN_StatusSvc_BatteryLife: UInt = 0x0u

const val RANGEMAX_StatusSvc_BatteryLife: UInt = 0x64u

const val RANGESTEP_StatusSvc_BatteryLife: UInt = 0x1u

const val NAME_StatusSvc_ChargingState: String = "ChargingState"

const val ENUM_StatusSvc_ChargingInactive: UInt = 0x0u

const val ENUM_StatusSvc_ChargingActive: UInt = 0x1u

const val ENUM_StatusSvc_ChargingUnknown: UInt = 0x2u

const val NAME_StatusSvc_StorageCapacity: String = "StorageCapacity"

const val NAME_StatusSvc_StorageFreeSpace: String = "StorageFreeSpace"

const val NAME_SyncSvc_SyncFormat: String = "SyncFormat"

const val NAME_SyncSvc_LocalOnlyDelete: String = "LocalOnlyDelete"

const val NAME_SyncSvc_FilterType: String = "FilterType"

const val SYNCSVC_FILTER_NONE: UInt = 0x0u

const val SYNCSVC_FILTER_CONTACTS_WITH_PHONE: UInt = 0x1u

const val SYNCSVC_FILTER_TASK_ACTIVE: UInt = 0x2u

const val SYNCSVC_FILTER_CALENDAR_WINDOW_WITH_RECURRENCE: UInt = 0x3u

const val NAME_SyncSvc_SyncObjectReferences: String = "SyncObjectReferences"

const val ENUM_SyncSvc_SyncObjectReferencesDisabled: UInt = 0x0u

const val ENUM_SyncSvc_SyncObjectReferencesEnabled: UInt = 0xffu

const val NAME_SyncObj_LastAuthorProxyID: String = "LastAuthorProxyID"

const val NAME_SyncSvc_BeginSync: String = "BeginSync"

const val NAME_SyncSvc_EndSync: String = "EndSync"

const val NAME_TasksSvc: String = "Tasks"

const val TYPE_TasksSvc: UInt = 0x0u

const val NAME_TasksSvc_SyncActiveOnly: String = "FilterType"

const val NAME_AbstractTask: String = "AbstractTask"

const val NAME_TaskObj_ReminderDateTime: String = "ReminderDateTime"

const val NAME_TaskObj_Complete: String = "Complete"

const val ENUM_TaskObj_CompleteFalse: UInt = 0x0u

const val ENUM_TaskObj_CompleteTrue: UInt = 0xffu

const val NAME_TaskObj_BeginDate: String = "BeginDate"

const val NAME_TaskObj_EndDate: String = "EndDate"

val WPD_CATEGORY_MTP_EXT_VENDOR_OPERATIONS: CValue<GUID> get() = guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL)

val WPD_COMMAND_MTP_EXT_GET_SUPPORTED_VENDOR_OPCODES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val WPD_COMMAND_MTP_EXT_EXECUTE_COMMAND_WITHOUT_DATA_PHASE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val WPD_COMMAND_MTP_EXT_EXECUTE_COMMAND_WITH_DATA_TO_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val WPD_COMMAND_MTP_EXT_EXECUTE_COMMAND_WITH_DATA_TO_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val WPD_COMMAND_MTP_EXT_READ_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val WPD_COMMAND_MTP_EXT_WRITE_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val WPD_COMMAND_MTP_EXT_END_DATA_TRANSFER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val WPD_COMMAND_MTP_EXT_GET_VENDOR_EXTENSION_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val WPD_PROPERTY_MTP_EXT_OPERATION_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3e9u
}

val WPD_PROPERTY_MTP_EXT_OPERATION_PARAMS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eau
}

val WPD_PROPERTY_MTP_EXT_RESPONSE_CODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ebu
}

val WPD_PROPERTY_MTP_EXT_RESPONSE_PARAMS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3ecu
}

val WPD_PROPERTY_MTP_EXT_VENDOR_OPERATION_CODES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3edu
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_CONTEXT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_TOTAL_DATA_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3efu
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_NUM_BYTES_TO_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f0u
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_NUM_BYTES_READ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_NUM_BYTES_TO_WRITE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_NUM_BYTES_WRITTEN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val WPD_PROPERTY_MTP_EXT_TRANSFER_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f4u
}

val WPD_PROPERTY_MTP_EXT_OPTIMAL_TRANSFER_BUFFER_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f5u
}

val WPD_PROPERTY_MTP_EXT_VENDOR_EXTENSION_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0x1a2eu, 0x4106u, 0xa357771e0819fc56uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f6u
}

val WPD_PROPERTIES_MTP_VENDOR_EXTENDED_OBJECT_PROPS: CValue<GUID> get() = guidOf(0x4d545058u, 0x4fceu, 0x4578u, 0x95c88698a9bc0f49uL)

val WPD_PROPERTIES_MTP_VENDOR_EXTENDED_DEVICE_PROPS: CValue<GUID> get() = guidOf(0x4d545058u, 0x8900u, 0x40b3u, 0x8f1ddc246e1e8370uL)

val WPD_EVENT_MTP_VENDOR_EXTENDED_EVENTS: CValue<GUID> get() = guidOf(0x0u, 0x5738u, 0x4ff2u, 0x8445be3126691059uL)

val WPD_PROPERTY_MTP_EXT_EVENT_PARAMS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d545058u, 0xef88u, 0x4e4du, 0x95c34f327f728a96uL).place(fmtid.ptr.reinterpret())
    pid = 0x3f3u
}

val CLSID_WPD_NAMESPACE_EXTENSION: CValue<GUID> get() = guidOf(0x35786d3cu, 0xb075u, 0x49b9u, 0x88dd029876e11c01uL)

val WPDNSE_OBJECT_PROPERTIES_V1: CValue<GUID> get() = guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL)

val WPDNSE_OBJECT_HAS_CONTACT_PHOTO: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val WPDNSE_OBJECT_HAS_THUMBNAIL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val WPDNSE_OBJECT_HAS_ICON: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val WPDNSE_OBJECT_HAS_AUDIO_CLIP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val WPDNSE_OBJECT_HAS_ALBUM_ART: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val WPDNSE_OBJECT_OPTIMAL_READ_BLOCK_SIZE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x34d71409u, 0x4b47u, 0x4d80u, 0xaaac3a28a4a3b3e6uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

const val WPDNSE_PROPSHEET_DEVICE_GENERAL: UInt = 0x1u

const val WPDNSE_PROPSHEET_STORAGE_GENERAL: UInt = 0x2u

const val WPDNSE_PROPSHEET_CONTENT_GENERAL: UInt = 0x4u

const val WPDNSE_PROPSHEET_CONTENT_REFERENCES: UInt = 0x8u

const val WPDNSE_PROPSHEET_CONTENT_RESOURCES: UInt = 0x10u

const val WPDNSE_PROPSHEET_CONTENT_DETAILS: UInt = 0x20u

const val STR_WPDNSE_FAST_ENUM: String = "WPDNSE Fast Enum"

const val STR_WPDNSE_SIMPLE_ITEM: String = "WPDNSE SimpleItem"

const val NAME_ContactsSvc: String = "Contacts"

const val TYPE_ContactsSvc: UInt = 0x0u

const val NAME_ContactSvc_SyncWithPhoneOnly: String = "FilterType"

const val NAME_AbstractContact: String = "AbstractContact"

const val NAME_VCard2Contact: String = "VCard2Contact"

const val NAME_VCard3Contact: String = "VCard3Contact"

const val NAME_AbstractContactGroup: String = "AbstractContactGroup"

const val NAME_ContactObj_GivenName: String = "GivenName"

const val NAME_ContactObj_MiddleNames: String = "MiddleNames"

const val NAME_ContactObj_FamilyName: String = "FamilyName"

const val NAME_ContactObj_Title: String = "Title"

const val NAME_ContactObj_Suffix: String = "Suffix"

const val NAME_ContactObj_PhoneticGivenName: String = "PhoneticGivenName"

const val NAME_ContactObj_PhoneticFamilyName: String = "PhoneticFamilyName"

const val NAME_ContactObj_PersonalAddressFull: String = "PersonalAddressFull"

const val NAME_ContactObj_PersonalAddressStreet: String = "PersonalAddressStreet"

const val NAME_ContactObj_PersonalAddressLine2: String = "PersonalAddressLine2"

const val NAME_ContactObj_PersonalAddressCity: String = "PersonalAddressCity"

const val NAME_ContactObj_PersonalAddressRegion: String = "PersonalAddressRegion"

const val NAME_ContactObj_PersonalAddressPostalCode: String = "PersonalAddressPostalCode"

const val NAME_ContactObj_PersonalAddressCountry: String = "PersonalAddressCountry"

const val NAME_ContactObj_BusinessAddressFull: String = "BusinessAddressFull"

const val NAME_ContactObj_BusinessAddressStreet: String = "BusinessAddressStreet"

const val NAME_ContactObj_BusinessAddressLine2: String = "BusinessAddressLine2"

const val NAME_ContactObj_BusinessAddressCity: String = "BusinessAddressCity"

const val NAME_ContactObj_BusinessAddressRegion: String = "BusinessAddressRegion"

const val NAME_ContactObj_BusinessAddressPostalCode: String = "BusinessAddressPostalCode"

const val NAME_ContactObj_BusinessAddressCountry: String = "BusinessAddressCountry"

const val NAME_ContactObj_OtherAddressFull: String = "OtherAddressFull"

const val NAME_ContactObj_OtherAddressStreet: String = "OtherAddressStreet"

const val NAME_ContactObj_OtherAddressLine2: String = "OtherAddressLine2"

const val NAME_ContactObj_OtherAddressCity: String = "OtherAddressCity"

const val NAME_ContactObj_OtherAddressRegion: String = "OtherAddressRegion"

const val NAME_ContactObj_OtherAddressPostalCode: String = "OtherAddressPostalCode"

const val NAME_ContactObj_OtherAddressCountry: String = "OtherAddressCountry"

const val NAME_ContactObj_Email: String = "Email"

const val NAME_ContactObj_PersonalEmail: String = "PersonalEmail"

const val NAME_ContactObj_PersonalEmail2: String = "PersonalEmail2"

const val NAME_ContactObj_BusinessEmail: String = "BusinessEmail"

const val NAME_ContactObj_BusinessEmail2: String = "BusinessEmail2"

const val NAME_ContactObj_OtherEmail: String = "OtherEmail"

const val NAME_ContactObj_Phone: String = "Phone"

const val NAME_ContactObj_PersonalPhone: String = "PersonalPhone"

const val NAME_ContactObj_PersonalPhone2: String = "PersonalPhone2"

const val NAME_ContactObj_BusinessPhone: String = "BusinessPhone"

const val NAME_ContactObj_BusinessPhone2: String = "BusinessPhone2"

const val NAME_ContactObj_MobilePhone: String = "MobilePhone"

const val NAME_ContactObj_MobilePhone2: String = "MobilePhone2"

const val NAME_ContactObj_PersonalFax: String = "PersonalFax"

const val NAME_ContactObj_BusinessFax: String = "BusinessFax"

const val NAME_ContactObj_Pager: String = "Pager"

const val NAME_ContactObj_OtherPhone: String = "OtherPhone"

const val NAME_ContactObj_WebAddress: String = "WebAddress"

const val NAME_ContactObj_PersonalWebAddress: String = "PersonalWebAddress"

const val NAME_ContactObj_BusinessWebAddress: String = "BusinessWebAddress"

const val NAME_ContactObj_IMAddress: String = "IMAddress"

const val NAME_ContactObj_IMAddress2: String = "IMAddress2"

const val NAME_ContactObj_IMAddress3: String = "IMAddress3"

const val NAME_ContactObj_Organization: String = "Organization"

const val NAME_ContactObj_PhoneticOrganization: String = "PhoneticOrganization"

const val NAME_ContactObj_Role: String = "Role"

const val NAME_ContactObj_Fax: String = "Fax"

const val NAME_ContactObj_Spouse: String = "Spouse"

const val NAME_ContactObj_Children: String = "Children"

const val NAME_ContactObj_Assistant: String = "Assistant"

const val NAME_ContactObj_Ringtone: String = "Ringtone"

const val NAME_ContactObj_Birthdate: String = "Birthdate"

const val NAME_ContactObj_AnniversaryDate: String = "AnniversaryDate"

const val NAME_RingtonesSvc: String = "Ringtones"

const val TYPE_RingtonesSvc: UInt = 0x0u

const val NAME_RingtonesSvc_DefaultRingtone: String = "DefaultRingtone"

const val NAME_AnchorSyncSvc: String = "AnchorSync"

const val TYPE_AnchorSyncSvc: UInt = 0x1u

const val NAME_AnchorSyncSvc_VersionProps: String = "AnchorVersionProps"

const val NAME_AnchorSyncSvc_ReplicaID: String = "AnchorReplicaID"

const val NAME_AnchorSyncSvc_KnowledgeObjectID: String = "AnchorKnowledgeObjectID"

const val NAME_AnchorSyncSvc_LastSyncProxyID: String = "AnchorLastSyncProxyID"

const val NAME_AnchorSyncSvc_CurrentAnchor: String = "AnchorCurrentAnchor"

const val NAME_AnchorSyncSvc_ProviderVersion: String = "AnchorProviderVersion"

const val NAME_AnchorSyncSvc_SyncFormat: String = "SyncFormat"

const val NAME_AnchorSyncSvc_LocalOnlyDelete: String = "LocalOnlyDelete"

const val NAME_AnchorSyncSvc_FilterType: String = "FilterType"

const val NAME_AnchorSyncKnowledge: String = "AnchorSyncKnowledge"

const val NAME_AnchorResults: String = "AnchorResults"

const val NAME_AnchorResults_AnchorState: String = "AnchorState"

const val ENUM_AnchorResults_AnchorStateNormal: UInt = 0x0u

const val ENUM_AnchorResults_AnchorStateInvalid: UInt = 0x1u

const val ENUM_AnchorResults_AnchorStateOld: UInt = 0x2u

const val NAME_AnchorResults_Anchor: String = "Anchor"

const val NAME_AnchorResults_ResultObjectID: String = "ResultObjectID"

const val NAME_AnchorSyncSvc_GetChangesSinceAnchor: String = "GetChangesSinceAnchor"

const val NAME_AnchorSyncSvc_BeginSync: String = "BeginSync"

const val NAME_AnchorSyncSvc_EndSync: String = "EndSync"

const val ENUM_AnchorResults_ItemStateInvalid: UInt = 0x0u

const val ENUM_AnchorResults_ItemStateDeleted: UInt = 0x1u

const val ENUM_AnchorResults_ItemStateCreated: UInt = 0x2u

const val ENUM_AnchorResults_ItemStateUpdated: UInt = 0x3u

const val ENUM_AnchorResults_ItemStateChanged: UInt = 0x4u

const val NAME_FullEnumSyncSvc: String = "FullEnumSync"

const val TYPE_FullEnumSyncSvc: UInt = 0x1u

const val NAME_FullEnumSyncSvc_VersionProps: String = "FullEnumVersionProps"

const val NAME_FullEnumSyncSvc_ReplicaID: String = "FullEnumReplicaID"

const val NAME_FullEnumSyncSvc_KnowledgeObjectID: String = "FullEnumKnowledgeObjectID"

const val NAME_FullEnumSyncSvc_LastSyncProxyID: String = "FullEnumLastSyncProxyID"

const val NAME_FullEnumSyncSvc_ProviderVersion: String = "FullEnumProviderVersion"

const val NAME_FullEnumSyncSvc_SyncFormat: String = "SyncFormat"

const val NAME_FullEnumSyncSvc_LocalOnlyDelete: String = "LocalOnlyDelete"

const val NAME_FullEnumSyncSvc_FilterType: String = "FilterType"

const val NAME_FullEnumSyncKnowledge: String = "FullEnumSyncKnowledge"

const val NAME_FullEnumSyncSvc_BeginSync: String = "BeginSync"

const val NAME_FullEnumSyncSvc_EndSync: String = "EndSync"

fun DMProcessConfigXMLFiltered(pszXmlIn: CPointer<*>?, rgszAllowedCspNodes: CPointer<*>?, dwNumAllowedCspNodes: UInt, pbstrXmlOut: CPointer<*>?): Int = proc(procs, 0, "DMProcessXMLFiltered.dll", "DMProcessConfigXMLFiltered").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pszXmlIn), address(rgszAllowedCspNodes), dwNumAllowedCspNodes.toInt(), address(pbstrXmlOut))

fun DMProcessConfigXMLFiltered(pszXmlIn: CValuesRef<*>?, rgszAllowedCspNodes: CValuesRef<*>?, dwNumAllowedCspNodes: UInt, pbstrXmlOut: CValuesRef<*>?): Int = memScoped { DMProcessConfigXMLFiltered(pszXmlIn?.getPointer(this), rgszAllowedCspNodes?.getPointer(this), dwNumAllowedCspNodes, pbstrXmlOut?.getPointer(this)) }

typealias DELETE_OBJECT_OPTIONS = Int

const val PORTABLE_DEVICE_DELETE_NO_RECURSION: Int = 0

const val PORTABLE_DEVICE_DELETE_WITH_RECURSION: Int = 1

typealias DEVICE_RADIO_STATE = Int

const val DRS_RADIO_ON: Int = 0

const val DRS_SW_RADIO_OFF: Int = 1

const val DRS_HW_RADIO_OFF: Int = 2

const val DRS_SW_HW_RADIO_OFF: Int = 3

const val DRS_HW_RADIO_ON_UNCONTROLLABLE: Int = 4

const val DRS_RADIO_INVALID: Int = 5

const val DRS_HW_RADIO_OFF_UNCONTROLLABLE: Int = 6

const val DRS_RADIO_MAX: Int = 6

val EnumBthMtpConnectors: CValue<GUID> get() = guidOf(0xa1570149u, 0xe645u, 0x4f43u, 0x8b0d409b061db2fcuL)

private fun abiIConnectionRequestCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IConnectionRequestCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnComplete(hrStatus: Int): Int = checkHresult(abiIConnectionRequestCallback_3(ptr, hrStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x272c9ae0u, 0x7161u, 0x4ae0u, 0x91bd9f448ee9c427uL)
    }
}

interface IConnectionRequestCallbackImpl {
    fun OnComplete(hrStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x272c9ae0u, 0x7161u, 0x4ae0u, 0x91bd9f448ee9c427uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x272c9ae0u, 0x7161u, 0x4ae0u, 0x91bd9f448ee9c427uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IConnectionRequestCallbackImpl).OnComplete(a0) } },
            ))
        }
    }
}

private fun abiIEnumPortableDeviceConnectors_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumPortableDeviceConnectors_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumPortableDeviceConnectors_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumPortableDeviceConnectors_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumPortableDeviceConnectors(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cRequested: UInt, pConnectors: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumPortableDeviceConnectors_3(ptr, cRequested, pConnectors, pcFetched))
    fun Next(cRequested: UInt, pConnectors: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cRequested, pConnectors?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cConnectors: UInt): Int = checkHresult(abiIEnumPortableDeviceConnectors_4(ptr, cConnectors))
    fun Reset(): Int = checkHresult(abiIEnumPortableDeviceConnectors_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumPortableDeviceConnectors_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfdef549u, 0x9247u, 0x454fu, 0xbd8206fe80853faauL)
    }
}

interface IEnumPortableDeviceConnectorsImpl {
    fun Next(cRequested: UInt, pConnectors: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cConnectors: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfdef549u, 0x9247u, 0x454fu, 0xbd8206fe80853faauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbfdef549u, 0x9247u, 0x454fu, 0xbd8206fe80853faauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceConnectorsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumPortableDeviceConnectorsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceConnectorsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceConnectorsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumPortableDeviceObjectIDs_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumPortableDeviceObjectIDs_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumPortableDeviceObjectIDs_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumPortableDeviceObjectIDs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumPortableDeviceObjectIDs_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IEnumPortableDeviceObjectIDs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cObjects: UInt, pObjIDs: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumPortableDeviceObjectIDs_3(ptr, cObjects, pObjIDs, pcFetched))
    fun Next(cObjects: UInt, pObjIDs: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cObjects, pObjIDs?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cObjects: UInt): Int = checkHresult(abiIEnumPortableDeviceObjectIDs_4(ptr, cObjects))
    fun Reset(): Int = checkHresult(abiIEnumPortableDeviceObjectIDs_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumPortableDeviceObjectIDs_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIEnumPortableDeviceObjectIDs_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10ece955u, 0xcf41u, 0x4728u, 0xbfa041eedf1bbf19uL)
    }
}

interface IEnumPortableDeviceObjectIDsImpl {
    fun Next(cObjects: UInt, pObjIDs: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cObjects: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10ece955u, 0xcf41u, 0x4728u, 0xbfa041eedf1bbf19uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10ece955u, 0xcf41u, 0x4728u, 0xbfa041eedf1bbf19uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceObjectIDsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumPortableDeviceObjectIDsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceObjectIDsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceObjectIDsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumPortableDeviceObjectIDsImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIMediaRadioManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaRadioManager_4(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IMediaRadioManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRadioInstances(ppCollection: CPointer<*>?): Int = checkHresult(abiIMediaRadioManager_3(ptr, ppCollection))
    fun GetRadioInstances(ppCollection: CValuesRef<*>?): Int = memScoped { GetRadioInstances(ppCollection?.getPointer(this)) }
    fun OnSystemRadioStateChange(sysRadioState: Int, uTimeoutSec: UInt): Int = checkHresult(abiIMediaRadioManager_4(ptr, sysRadioState, uTimeoutSec))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cfdcab5u, 0xfc47u, 0x42a5u, 0x9241074b58830e73uL)
    }
}

interface IMediaRadioManagerImpl {
    fun GetRadioInstances(ppCollection: COpaquePointer?): Int
    fun OnSystemRadioStateChange(sysRadioState: Int, uTimeoutSec: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cfdcab5u, 0xfc47u, 0x42a5u, 0x9241074b58830e73uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6cfdcab5u, 0xfc47u, 0x42a5u, 0x9241074b58830e73uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMediaRadioManagerImpl).GetRadioInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IMediaRadioManagerImpl).OnSystemRadioStateChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIMediaRadioManagerNotifySink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaRadioManagerNotifySink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaRadioManagerNotifySink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IMediaRadioManagerNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnInstanceAdd(pRadioInstance: CPointer<*>?): Int = checkHresult(abiIMediaRadioManagerNotifySink_3(ptr, pRadioInstance))
    fun OnInstanceAdd(pRadioInstance: CValuesRef<*>?): Int = memScoped { OnInstanceAdd(pRadioInstance?.getPointer(this)) }
    fun OnInstanceRemove(bstrRadioInstanceId: CPointer<*>?): Int = checkHresult(abiIMediaRadioManagerNotifySink_4(ptr, bstrRadioInstanceId))
    fun OnInstanceRemove(bstrRadioInstanceId: CValuesRef<*>?): Int = memScoped { OnInstanceRemove(bstrRadioInstanceId?.getPointer(this)) }
    fun OnInstanceRadioChange(bstrRadioInstanceId: CPointer<*>?, radioState: Int): Int = checkHresult(abiIMediaRadioManagerNotifySink_5(ptr, bstrRadioInstanceId, radioState))
    fun OnInstanceRadioChange(bstrRadioInstanceId: CValuesRef<*>?, radioState: Int): Int = memScoped { OnInstanceRadioChange(bstrRadioInstanceId?.getPointer(this), radioState) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89d81f5fu, 0xc147u, 0x49edu, 0xa11c77b20c31e7c9uL)
    }
}

interface IMediaRadioManagerNotifySinkImpl {
    fun OnInstanceAdd(pRadioInstance: COpaquePointer?): Int
    fun OnInstanceRemove(bstrRadioInstanceId: COpaquePointer?): Int
    fun OnInstanceRadioChange(bstrRadioInstanceId: COpaquePointer?, radioState: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89d81f5fu, 0xc147u, 0x49edu, 0xa11c77b20c31e7c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89d81f5fu, 0xc147u, 0x49edu, 0xa11c77b20c31e7c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMediaRadioManagerNotifySinkImpl).OnInstanceAdd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMediaRadioManagerNotifySinkImpl).OnInstanceRemove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IMediaRadioManagerNotifySinkImpl).OnInstanceRadioChange(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDevice_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDevice_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPortableDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevice_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDevice_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDevice_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIPortableDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevice_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPortableDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pszPnPDeviceID: CPointer<*>?, pClientInfo: CPointer<*>?): Int = checkHresult(abiIPortableDevice_3(ptr, pszPnPDeviceID, pClientInfo))
    fun Open(pszPnPDeviceID: CValuesRef<*>?, pClientInfo: CValuesRef<*>?): Int = memScoped { Open(pszPnPDeviceID?.getPointer(this), pClientInfo?.getPointer(this)) }
    fun SendCommand(dwFlags: UInt, pParameters: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDevice_4(ptr, dwFlags, pParameters, ppResults))
    fun SendCommand(dwFlags: UInt, pParameters: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { SendCommand(dwFlags, pParameters?.getPointer(this), ppResults?.getPointer(this)) }
    fun Content(ppContent: CPointer<*>?): Int = checkHresult(abiIPortableDevice_5(ptr, ppContent))
    fun Content(ppContent: CValuesRef<*>?): Int = memScoped { Content(ppContent?.getPointer(this)) }
    fun Capabilities(ppCapabilities: CPointer<*>?): Int = checkHresult(abiIPortableDevice_6(ptr, ppCapabilities))
    fun Capabilities(ppCapabilities: CValuesRef<*>?): Int = memScoped { Capabilities(ppCapabilities?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDevice_7(ptr))
    fun Close(): Int = checkHresult(abiIPortableDevice_8(ptr))
    fun Advise(dwFlags: UInt, pCallback: CPointer<*>?, pParameters: CPointer<*>?, ppszCookie: CPointer<*>?): Int = checkHresult(abiIPortableDevice_9(ptr, dwFlags, pCallback, pParameters, ppszCookie))
    fun Advise(dwFlags: UInt, pCallback: CValuesRef<*>?, pParameters: CValuesRef<*>?, ppszCookie: CValuesRef<*>?): Int = memScoped { Advise(dwFlags, pCallback?.getPointer(this), pParameters?.getPointer(this), ppszCookie?.getPointer(this)) }
    fun Unadvise(pszCookie: CPointer<*>?): Int = checkHresult(abiIPortableDevice_10(ptr, pszCookie))
    fun Unadvise(pszCookie: CValuesRef<*>?): Int = memScoped { Unadvise(pszCookie?.getPointer(this)) }
    fun GetPnPDeviceID(ppszPnPDeviceID: CPointer<*>?): Int = checkHresult(abiIPortableDevice_11(ptr, ppszPnPDeviceID))
    fun GetPnPDeviceID(ppszPnPDeviceID: CValuesRef<*>?): Int = memScoped { GetPnPDeviceID(ppszPnPDeviceID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x625e2df8u, 0x6392u, 0x4cf0u, 0x9ad13cfa5f17775cuL)
    }
}

interface IPortableDeviceImpl {
    fun Open(pszPnPDeviceID: COpaquePointer?, pClientInfo: COpaquePointer?): Int
    fun SendCommand(dwFlags: UInt, pParameters: COpaquePointer?, ppResults: COpaquePointer?): Int
    fun Content(ppContent: COpaquePointer?): Int
    fun Capabilities(ppCapabilities: COpaquePointer?): Int
    fun Cancel(): Int
    fun Close(): Int
    fun Advise(dwFlags: UInt, pCallback: COpaquePointer?, pParameters: COpaquePointer?, ppszCookie: COpaquePointer?): Int
    fun Unadvise(pszCookie: COpaquePointer?): Int
    fun GetPnPDeviceID(ppszPnPDeviceID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x625e2df8u, 0x6392u, 0x4cf0u, 0x9ad13cfa5f17775cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x625e2df8u, 0x6392u, 0x4cf0u, 0x9ad13cfa5f17775cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Open(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).SendCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Content(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Capabilities(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Advise(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceImpl).GetPnPDeviceID(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceCapabilities_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceCapabilities_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceCapabilities_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceCapabilities_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPortableDeviceCapabilities(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedCommands(ppCommands: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_3(ptr, ppCommands))
    fun GetSupportedCommands(ppCommands: CValuesRef<*>?): Int = memScoped { GetSupportedCommands(ppCommands?.getPointer(this)) }
    fun GetCommandOptions(Command: CPointer<*>?, ppOptions: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_4(ptr, Command, ppOptions))
    fun GetCommandOptions(Command: CValuesRef<*>?, ppOptions: CValuesRef<*>?): Int = memScoped { GetCommandOptions(Command?.getPointer(this), ppOptions?.getPointer(this)) }
    fun GetFunctionalCategories(ppCategories: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_5(ptr, ppCategories))
    fun GetFunctionalCategories(ppCategories: CValuesRef<*>?): Int = memScoped { GetFunctionalCategories(ppCategories?.getPointer(this)) }
    fun GetFunctionalObjects(Category: CPointer<*>?, ppObjectIDs: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_6(ptr, Category, ppObjectIDs))
    fun GetFunctionalObjects(Category: CValuesRef<*>?, ppObjectIDs: CValuesRef<*>?): Int = memScoped { GetFunctionalObjects(Category?.getPointer(this), ppObjectIDs?.getPointer(this)) }
    fun GetSupportedContentTypes(Category: CPointer<*>?, ppContentTypes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_7(ptr, Category, ppContentTypes))
    fun GetSupportedContentTypes(Category: CValuesRef<*>?, ppContentTypes: CValuesRef<*>?): Int = memScoped { GetSupportedContentTypes(Category?.getPointer(this), ppContentTypes?.getPointer(this)) }
    fun GetSupportedFormats(ContentType: CPointer<*>?, ppFormats: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_8(ptr, ContentType, ppFormats))
    fun GetSupportedFormats(ContentType: CValuesRef<*>?, ppFormats: CValuesRef<*>?): Int = memScoped { GetSupportedFormats(ContentType?.getPointer(this), ppFormats?.getPointer(this)) }
    fun GetSupportedFormatProperties(Format: CPointer<*>?, ppKeys: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_9(ptr, Format, ppKeys))
    fun GetSupportedFormatProperties(Format: CValuesRef<*>?, ppKeys: CValuesRef<*>?): Int = memScoped { GetSupportedFormatProperties(Format?.getPointer(this), ppKeys?.getPointer(this)) }
    fun GetFixedPropertyAttributes(Format: CPointer<*>?, Key: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_10(ptr, Format, Key, ppAttributes))
    fun GetFixedPropertyAttributes(Format: CValuesRef<*>?, Key: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetFixedPropertyAttributes(Format?.getPointer(this), Key?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceCapabilities_11(ptr))
    fun GetSupportedEvents(ppEvents: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_12(ptr, ppEvents))
    fun GetSupportedEvents(ppEvents: CValuesRef<*>?): Int = memScoped { GetSupportedEvents(ppEvents?.getPointer(this)) }
    fun GetEventOptions(Event: CPointer<*>?, ppOptions: CPointer<*>?): Int = checkHresult(abiIPortableDeviceCapabilities_13(ptr, Event, ppOptions))
    fun GetEventOptions(Event: CValuesRef<*>?, ppOptions: CValuesRef<*>?): Int = memScoped { GetEventOptions(Event?.getPointer(this), ppOptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c8c6dbfu, 0xe3dcu, 0x4061u, 0xbecc8542e810d126uL)
    }
}

interface IPortableDeviceCapabilitiesImpl {
    fun GetSupportedCommands(ppCommands: COpaquePointer?): Int
    fun GetCommandOptions(Command: COpaquePointer?, ppOptions: COpaquePointer?): Int
    fun GetFunctionalCategories(ppCategories: COpaquePointer?): Int
    fun GetFunctionalObjects(Category: COpaquePointer?, ppObjectIDs: COpaquePointer?): Int
    fun GetSupportedContentTypes(Category: COpaquePointer?, ppContentTypes: COpaquePointer?): Int
    fun GetSupportedFormats(ContentType: COpaquePointer?, ppFormats: COpaquePointer?): Int
    fun GetSupportedFormatProperties(Format: COpaquePointer?, ppKeys: COpaquePointer?): Int
    fun GetFixedPropertyAttributes(Format: COpaquePointer?, Key: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun Cancel(): Int
    fun GetSupportedEvents(ppEvents: COpaquePointer?): Int
    fun GetEventOptions(Event: COpaquePointer?, ppOptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c8c6dbfu, 0xe3dcu, 0x4061u, 0xbecc8542e810d126uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c8c6dbfu, 0xe3dcu, 0x4061u, 0xbecc8542e810d126uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetSupportedCommands(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetCommandOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetFunctionalCategories(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetFunctionalObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetSupportedContentTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetSupportedFormats(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetSupportedFormatProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetFixedPropertyAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetSupportedEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceCapabilitiesImpl).GetEventOptions(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDeviceConnector_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceConnector_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceConnector_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceConnector_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPortableDeviceConnector_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIPortableDeviceConnector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPortableDeviceConnector(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Connect(pCallback: CPointer<*>?): Int = checkHresult(abiIPortableDeviceConnector_3(ptr, pCallback))
    fun Connect(pCallback: CValuesRef<*>?): Int = memScoped { Connect(pCallback?.getPointer(this)) }
    fun Disconnect(pCallback: CPointer<*>?): Int = checkHresult(abiIPortableDeviceConnector_4(ptr, pCallback))
    fun Disconnect(pCallback: CValuesRef<*>?): Int = memScoped { Disconnect(pCallback?.getPointer(this)) }
    fun Cancel(pCallback: CPointer<*>?): Int = checkHresult(abiIPortableDeviceConnector_5(ptr, pCallback))
    fun Cancel(pCallback: CValuesRef<*>?): Int = memScoped { Cancel(pCallback?.getPointer(this)) }
    fun GetProperty(pPropertyKey: CPointer<*>?, pPropertyType: CPointer<*>?, ppData: CPointer<*>?, pcbData: CPointer<*>?): Int = checkHresult(abiIPortableDeviceConnector_6(ptr, pPropertyKey, pPropertyType, ppData, pcbData))
    fun GetProperty(pPropertyKey: CValuesRef<*>?, pPropertyType: CValuesRef<*>?, ppData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { GetProperty(pPropertyKey?.getPointer(this), pPropertyType?.getPointer(this), ppData?.getPointer(this), pcbData?.getPointer(this)) }
    fun SetProperty(pPropertyKey: CPointer<*>?, PropertyType: UInt, pData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIPortableDeviceConnector_7(ptr, pPropertyKey, PropertyType, pData, cbData))
    fun SetProperty(pPropertyKey: CValuesRef<*>?, PropertyType: UInt, pData: CValuesRef<*>?, cbData: UInt): Int = memScoped { SetProperty(pPropertyKey?.getPointer(this), PropertyType, pData?.getPointer(this), cbData) }
    fun GetPnPID(ppwszPnPID: CPointer<*>?): Int = checkHresult(abiIPortableDeviceConnector_8(ptr, ppwszPnPID))
    fun GetPnPID(ppwszPnPID: CValuesRef<*>?): Int = memScoped { GetPnPID(ppwszPnPID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x625e2df8u, 0x6392u, 0x4cf0u, 0x9ad13cfa5f17775cuL)
    }
}

interface IPortableDeviceConnectorImpl {
    fun Connect(pCallback: COpaquePointer?): Int
    fun Disconnect(pCallback: COpaquePointer?): Int
    fun Cancel(pCallback: COpaquePointer?): Int
    fun GetProperty(pPropertyKey: COpaquePointer?, pPropertyType: COpaquePointer?, ppData: COpaquePointer?, pcbData: COpaquePointer?): Int
    fun SetProperty(pPropertyKey: COpaquePointer?, PropertyType: UInt, pData: COpaquePointer?, cbData: UInt): Int
    fun GetPnPID(ppwszPnPID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x625e2df8u, 0x6392u, 0x4cf0u, 0x9ad13cfa5f17775cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x625e2df8u, 0x6392u, 0x4cf0u, 0x9ad13cfa5f17775cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceConnectorImpl).Connect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceConnectorImpl).Disconnect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceConnectorImpl).Cancel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceConnectorImpl).GetProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPortableDeviceConnectorImpl).SetProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceConnectorImpl).GetPnPID(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceContent_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIPortableDeviceContent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceContent_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceContent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceContent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPortableDeviceContent_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPortableDeviceContent_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceContent_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceContent_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceContent_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPortableDeviceContent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumObjects(dwFlags: UInt, pszParentObjectID: CPointer<*>?, pFilter: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_3(ptr, dwFlags, pszParentObjectID, pFilter, ppEnum))
    fun EnumObjects(dwFlags: UInt, pszParentObjectID: CValuesRef<*>?, pFilter: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumObjects(dwFlags, pszParentObjectID?.getPointer(this), pFilter?.getPointer(this), ppEnum?.getPointer(this)) }
    fun Properties(ppProperties: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_4(ptr, ppProperties))
    fun Properties(ppProperties: CValuesRef<*>?): Int = memScoped { Properties(ppProperties?.getPointer(this)) }
    fun Transfer(ppResources: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_5(ptr, ppResources))
    fun Transfer(ppResources: CValuesRef<*>?): Int = memScoped { Transfer(ppResources?.getPointer(this)) }
    fun CreateObjectWithPropertiesOnly(pValues: CPointer<*>?, ppszObjectID: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_6(ptr, pValues, ppszObjectID))
    fun CreateObjectWithPropertiesOnly(pValues: CValuesRef<*>?, ppszObjectID: CValuesRef<*>?): Int = memScoped { CreateObjectWithPropertiesOnly(pValues?.getPointer(this), ppszObjectID?.getPointer(this)) }
    fun CreateObjectWithPropertiesAndData(pValues: CPointer<*>?, ppData: CPointer<*>?, pdwOptimalWriteBufferSize: CPointer<*>?, ppszCookie: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_7(ptr, pValues, ppData, pdwOptimalWriteBufferSize, ppszCookie))
    fun CreateObjectWithPropertiesAndData(pValues: CValuesRef<*>?, ppData: CValuesRef<*>?, pdwOptimalWriteBufferSize: CValuesRef<*>?, ppszCookie: CValuesRef<*>?): Int = memScoped { CreateObjectWithPropertiesAndData(pValues?.getPointer(this), ppData?.getPointer(this), pdwOptimalWriteBufferSize?.getPointer(this), ppszCookie?.getPointer(this)) }
    fun Delete(dwOptions: UInt, pObjectIDs: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_8(ptr, dwOptions, pObjectIDs, ppResults))
    fun Delete(dwOptions: UInt, pObjectIDs: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { Delete(dwOptions, pObjectIDs?.getPointer(this), ppResults?.getPointer(this)) }
    fun GetObjectIDsFromPersistentUniqueIDs(pPersistentUniqueIDs: CPointer<*>?, ppObjectIDs: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_9(ptr, pPersistentUniqueIDs, ppObjectIDs))
    fun GetObjectIDsFromPersistentUniqueIDs(pPersistentUniqueIDs: CValuesRef<*>?, ppObjectIDs: CValuesRef<*>?): Int = memScoped { GetObjectIDsFromPersistentUniqueIDs(pPersistentUniqueIDs?.getPointer(this), ppObjectIDs?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceContent_10(ptr))
    fun Move(pObjectIDs: CPointer<*>?, pszDestinationFolderObjectID: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_11(ptr, pObjectIDs, pszDestinationFolderObjectID, ppResults))
    fun Move(pObjectIDs: CValuesRef<*>?, pszDestinationFolderObjectID: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { Move(pObjectIDs?.getPointer(this), pszDestinationFolderObjectID?.getPointer(this), ppResults?.getPointer(this)) }
    fun Copy(pObjectIDs: CPointer<*>?, pszDestinationFolderObjectID: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent_12(ptr, pObjectIDs, pszDestinationFolderObjectID, ppResults))
    fun Copy(pObjectIDs: CValuesRef<*>?, pszDestinationFolderObjectID: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { Copy(pObjectIDs?.getPointer(this), pszDestinationFolderObjectID?.getPointer(this), ppResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a96ed84u, 0x7c73u, 0x4480u, 0x9938bf5af477d426uL)
    }
}

interface IPortableDeviceContentImpl {
    fun EnumObjects(dwFlags: UInt, pszParentObjectID: COpaquePointer?, pFilter: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun Properties(ppProperties: COpaquePointer?): Int
    fun Transfer(ppResources: COpaquePointer?): Int
    fun CreateObjectWithPropertiesOnly(pValues: COpaquePointer?, ppszObjectID: COpaquePointer?): Int
    fun CreateObjectWithPropertiesAndData(pValues: COpaquePointer?, ppData: COpaquePointer?, pdwOptimalWriteBufferSize: COpaquePointer?, ppszCookie: COpaquePointer?): Int
    fun Delete(dwOptions: UInt, pObjectIDs: COpaquePointer?, ppResults: COpaquePointer?): Int
    fun GetObjectIDsFromPersistentUniqueIDs(pPersistentUniqueIDs: COpaquePointer?, ppObjectIDs: COpaquePointer?): Int
    fun Cancel(): Int
    fun Move(pObjectIDs: COpaquePointer?, pszDestinationFolderObjectID: COpaquePointer?, ppResults: COpaquePointer?): Int
    fun Copy(pObjectIDs: COpaquePointer?, pszDestinationFolderObjectID: COpaquePointer?, ppResults: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a96ed84u, 0x7c73u, 0x4480u, 0x9938bf5af477d426uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a96ed84u, 0x7c73u, 0x4480u, 0x9938bf5af477d426uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).EnumObjects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).Transfer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).CreateObjectWithPropertiesOnly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).CreateObjectWithPropertiesAndData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).GetObjectIDsFromPersistentUniqueIDs(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContentImpl).Copy(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPortableDeviceContent2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IPortableDeviceContent2(ptr: COpaquePointer) : IPortableDeviceContent(ptr) {
    fun UpdateObjectWithPropertiesAndData(pszObjectID: CPointer<*>?, pProperties: CPointer<*>?, ppData: CPointer<*>?, pdwOptimalWriteBufferSize: CPointer<*>?): Int = checkHresult(abiIPortableDeviceContent2_13(ptr, pszObjectID, pProperties, ppData, pdwOptimalWriteBufferSize))
    fun UpdateObjectWithPropertiesAndData(pszObjectID: CValuesRef<*>?, pProperties: CValuesRef<*>?, ppData: CValuesRef<*>?, pdwOptimalWriteBufferSize: CValuesRef<*>?): Int = memScoped { UpdateObjectWithPropertiesAndData(pszObjectID?.getPointer(this), pProperties?.getPointer(this), ppData?.getPointer(this), pdwOptimalWriteBufferSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b4add96u, 0xf6bfu, 0x4034u, 0x8708eca72bf10554uL)
    }
}

interface IPortableDeviceContent2Impl : IPortableDeviceContentImpl {
    fun UpdateObjectWithPropertiesAndData(pszObjectID: COpaquePointer?, pProperties: COpaquePointer?, ppData: COpaquePointer?, pdwOptimalWriteBufferSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b4add96u, 0xf6bfu, 0x4034u, 0x8708eca72bf10554uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b4add96u, 0xf6bfu, 0x4034u, 0x8708eca72bf10554uL), guidOf(0x6a96ed84u, 0x7c73u, 0x4480u, 0x9938bf5af477d426uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).EnumObjects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).Transfer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).CreateObjectWithPropertiesOnly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).CreateObjectWithPropertiesAndData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).GetObjectIDsFromPersistentUniqueIDs(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).Copy(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceContent2Impl).UpdateObjectWithPropertiesAndData(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPortableDeviceDataStream_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceDataStream_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPortableDeviceDataStream(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun GetObjectID(ppszObjectID: CPointer<*>?): Int = checkHresult(abiIPortableDeviceDataStream_14(ptr, ppszObjectID))
    fun GetObjectID(ppszObjectID: CValuesRef<*>?): Int = memScoped { GetObjectID(ppszObjectID?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceDataStream_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88e04db3u, 0x1012u, 0x4d64u, 0x9996f703a950d3f4uL)
    }
}

interface IPortableDeviceDataStreamImpl : windows.win32.system.com.IStreamImpl {
    fun GetObjectID(ppszObjectID: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88e04db3u, 0x1012u, 0x4d64u, 0x9996f703a950d3f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88e04db3u, 0x1012u, 0x4d64u, 0x9996f703a950d3f4uL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IPortableDeviceDataStreamImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IPortableDeviceDataStreamImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IPortableDeviceDataStreamImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).GetObjectID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDataStreamImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPortableDeviceDispatchFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPortableDeviceDispatchFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceDispatch(pszPnPDeviceID: CPointer<*>?, ppDeviceDispatch: CPointer<*>?): Int = checkHresult(abiIPortableDeviceDispatchFactory_3(ptr, pszPnPDeviceID, ppDeviceDispatch))
    fun GetDeviceDispatch(pszPnPDeviceID: CValuesRef<*>?, ppDeviceDispatch: CValuesRef<*>?): Int = memScoped { GetDeviceDispatch(pszPnPDeviceID?.getPointer(this), ppDeviceDispatch?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e1eafc3u, 0xe3d7u, 0x4132u, 0x96fa759c0f9d1e0fuL)
    }
}

interface IPortableDeviceDispatchFactoryImpl {
    fun GetDeviceDispatch(pszPnPDeviceID: COpaquePointer?, ppDeviceDispatch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e1eafc3u, 0xe3d7u, 0x4132u, 0x96fa759c0f9d1e0fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e1eafc3u, 0xe3d7u, 0x4132u, 0x96fa759c0f9d1e0fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceDispatchFactoryImpl).GetDeviceDispatch(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDeviceEventCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPortableDeviceEventCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnEvent(pEventParameters: CPointer<*>?): Int = checkHresult(abiIPortableDeviceEventCallback_3(ptr, pEventParameters))
    fun OnEvent(pEventParameters: CValuesRef<*>?): Int = memScoped { OnEvent(pEventParameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8792a31u, 0xf385u, 0x493cu, 0xa89340f64eb45f6euL)
    }
}

interface IPortableDeviceEventCallbackImpl {
    fun OnEvent(pEventParameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8792a31u, 0xf385u, 0x493cu, 0xa89340f64eb45f6euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8792a31u, 0xf385u, 0x493cu, 0xa89340f64eb45f6euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceEventCallbackImpl).OnEvent(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceKeyCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceKeyCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPortableDeviceKeyCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceKeyCollection_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceKeyCollection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPortableDeviceKeyCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcElems: CPointer<*>?): Int = checkHresult(abiIPortableDeviceKeyCollection_3(ptr, pcElems))
    fun GetCount(pcElems: CValuesRef<*>?): Int = memScoped { GetCount(pcElems?.getPointer(this)) }
    fun GetAt(dwIndex: UInt, pKey: CPointer<*>?): Int = checkHresult(abiIPortableDeviceKeyCollection_4(ptr, dwIndex, pKey))
    fun GetAt(dwIndex: UInt, pKey: CValuesRef<*>?): Int = memScoped { GetAt(dwIndex, pKey?.getPointer(this)) }
    fun Add(Key: CPointer<*>?): Int = checkHresult(abiIPortableDeviceKeyCollection_5(ptr, Key))
    fun Add(Key: CValuesRef<*>?): Int = memScoped { Add(Key?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIPortableDeviceKeyCollection_6(ptr))
    fun RemoveAt(dwIndex: UInt): Int = checkHresult(abiIPortableDeviceKeyCollection_7(ptr, dwIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdada2357u, 0xe0adu, 0x492eu, 0x98dbdd61c53ba353uL)
    }
}

interface IPortableDeviceKeyCollectionImpl {
    fun GetCount(pcElems: COpaquePointer?): Int
    fun GetAt(dwIndex: UInt, pKey: COpaquePointer?): Int
    fun Add(Key: COpaquePointer?): Int
    fun Clear(): Int
    fun RemoveAt(dwIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdada2357u, 0xe0adu, 0x492eu, 0x98dbdd61c53ba353uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdada2357u, 0xe0adu, 0x492eu, 0x98dbdd61c53ba353uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceKeyCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceKeyCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceKeyCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceKeyCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPortableDeviceKeyCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceManager_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIPortableDeviceManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPortableDeviceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDevices(pPnPDeviceIDs: CPointer<*>?, pcPnPDeviceIDs: CPointer<*>?): Int = checkHresult(abiIPortableDeviceManager_3(ptr, pPnPDeviceIDs, pcPnPDeviceIDs))
    fun GetDevices(pPnPDeviceIDs: CValuesRef<*>?, pcPnPDeviceIDs: CValuesRef<*>?): Int = memScoped { GetDevices(pPnPDeviceIDs?.getPointer(this), pcPnPDeviceIDs?.getPointer(this)) }
    fun RefreshDeviceList(): Int = checkHresult(abiIPortableDeviceManager_4(ptr))
    fun GetDeviceFriendlyName(pszPnPDeviceID: CPointer<*>?, pDeviceFriendlyName: CPointer<*>?, pcchDeviceFriendlyName: CPointer<*>?): Int = checkHresult(abiIPortableDeviceManager_5(ptr, pszPnPDeviceID, pDeviceFriendlyName, pcchDeviceFriendlyName))
    fun GetDeviceFriendlyName(pszPnPDeviceID: CValuesRef<*>?, pDeviceFriendlyName: CValuesRef<*>?, pcchDeviceFriendlyName: CValuesRef<*>?): Int = memScoped { GetDeviceFriendlyName(pszPnPDeviceID?.getPointer(this), pDeviceFriendlyName?.getPointer(this), pcchDeviceFriendlyName?.getPointer(this)) }
    fun GetDeviceDescription(pszPnPDeviceID: CPointer<*>?, pDeviceDescription: CPointer<*>?, pcchDeviceDescription: CPointer<*>?): Int = checkHresult(abiIPortableDeviceManager_6(ptr, pszPnPDeviceID, pDeviceDescription, pcchDeviceDescription))
    fun GetDeviceDescription(pszPnPDeviceID: CValuesRef<*>?, pDeviceDescription: CValuesRef<*>?, pcchDeviceDescription: CValuesRef<*>?): Int = memScoped { GetDeviceDescription(pszPnPDeviceID?.getPointer(this), pDeviceDescription?.getPointer(this), pcchDeviceDescription?.getPointer(this)) }
    fun GetDeviceManufacturer(pszPnPDeviceID: CPointer<*>?, pDeviceManufacturer: CPointer<*>?, pcchDeviceManufacturer: CPointer<*>?): Int = checkHresult(abiIPortableDeviceManager_7(ptr, pszPnPDeviceID, pDeviceManufacturer, pcchDeviceManufacturer))
    fun GetDeviceManufacturer(pszPnPDeviceID: CValuesRef<*>?, pDeviceManufacturer: CValuesRef<*>?, pcchDeviceManufacturer: CValuesRef<*>?): Int = memScoped { GetDeviceManufacturer(pszPnPDeviceID?.getPointer(this), pDeviceManufacturer?.getPointer(this), pcchDeviceManufacturer?.getPointer(this)) }
    fun GetDeviceProperty(pszPnPDeviceID: CPointer<*>?, pszDevicePropertyName: CPointer<*>?, pData: CPointer<*>?, pcbData: CPointer<*>?, pdwType: CPointer<*>?): Int = checkHresult(abiIPortableDeviceManager_8(ptr, pszPnPDeviceID, pszDevicePropertyName, pData, pcbData, pdwType))
    fun GetDeviceProperty(pszPnPDeviceID: CValuesRef<*>?, pszDevicePropertyName: CValuesRef<*>?, pData: CValuesRef<*>?, pcbData: CValuesRef<*>?, pdwType: CValuesRef<*>?): Int = memScoped { GetDeviceProperty(pszPnPDeviceID?.getPointer(this), pszDevicePropertyName?.getPointer(this), pData?.getPointer(this), pcbData?.getPointer(this), pdwType?.getPointer(this)) }
    fun GetPrivateDevices(pPnPDeviceIDs: CPointer<*>?, pcPnPDeviceIDs: CPointer<*>?): Int = checkHresult(abiIPortableDeviceManager_9(ptr, pPnPDeviceIDs, pcPnPDeviceIDs))
    fun GetPrivateDevices(pPnPDeviceIDs: CValuesRef<*>?, pcPnPDeviceIDs: CValuesRef<*>?): Int = memScoped { GetPrivateDevices(pPnPDeviceIDs?.getPointer(this), pcPnPDeviceIDs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1567595u, 0x4c2fu, 0x4574u, 0xa6faecef917b9a40uL)
    }
}

interface IPortableDeviceManagerImpl {
    fun GetDevices(pPnPDeviceIDs: COpaquePointer?, pcPnPDeviceIDs: COpaquePointer?): Int
    fun RefreshDeviceList(): Int
    fun GetDeviceFriendlyName(pszPnPDeviceID: COpaquePointer?, pDeviceFriendlyName: COpaquePointer?, pcchDeviceFriendlyName: COpaquePointer?): Int
    fun GetDeviceDescription(pszPnPDeviceID: COpaquePointer?, pDeviceDescription: COpaquePointer?, pcchDeviceDescription: COpaquePointer?): Int
    fun GetDeviceManufacturer(pszPnPDeviceID: COpaquePointer?, pDeviceManufacturer: COpaquePointer?, pcchDeviceManufacturer: COpaquePointer?): Int
    fun GetDeviceProperty(pszPnPDeviceID: COpaquePointer?, pszDevicePropertyName: COpaquePointer?, pData: COpaquePointer?, pcbData: COpaquePointer?, pdwType: COpaquePointer?): Int
    fun GetPrivateDevices(pPnPDeviceIDs: COpaquePointer?, pcPnPDeviceIDs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1567595u, 0x4c2fu, 0x4574u, 0xa6faecef917b9a40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1567595u, 0x4c2fu, 0x4574u, 0xa6faecef917b9a40uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).GetDevices(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).RefreshDeviceList() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).GetDeviceFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).GetDeviceDescription(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).GetDeviceProperty(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceManagerImpl).GetPrivateDevices(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDevicePropVariantCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevicePropVariantCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPortableDevicePropVariantCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevicePropVariantCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevicePropVariantCollection_7(self: COpaquePointer?, a0: UShort): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPortableDevicePropVariantCollection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDevicePropVariantCollection_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPortableDevicePropVariantCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcElems: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropVariantCollection_3(ptr, pcElems))
    fun GetCount(pcElems: CValuesRef<*>?): Int = memScoped { GetCount(pcElems?.getPointer(this)) }
    fun GetAt(dwIndex: UInt, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropVariantCollection_4(ptr, dwIndex, pValue))
    fun GetAt(dwIndex: UInt, pValue: CValuesRef<*>?): Int = memScoped { GetAt(dwIndex, pValue?.getPointer(this)) }
    fun Add(pValue: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropVariantCollection_5(ptr, pValue))
    fun Add(pValue: CValuesRef<*>?): Int = memScoped { Add(pValue?.getPointer(this)) }
    fun GetType(pvt: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropVariantCollection_6(ptr, pvt))
    fun GetType(pvt: CValuesRef<*>?): Int = memScoped { GetType(pvt?.getPointer(this)) }
    fun ChangeType(vt: UShort): Int = checkHresult(abiIPortableDevicePropVariantCollection_7(ptr, vt))
    fun Clear(): Int = checkHresult(abiIPortableDevicePropVariantCollection_8(ptr))
    fun RemoveAt(dwIndex: UInt): Int = checkHresult(abiIPortableDevicePropVariantCollection_9(ptr, dwIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89b2e422u, 0x4f1bu, 0x4316u, 0xbcefa44afea83eb3uL)
    }
}

interface IPortableDevicePropVariantCollectionImpl {
    fun GetCount(pcElems: COpaquePointer?): Int
    fun GetAt(dwIndex: UInt, pValue: COpaquePointer?): Int
    fun Add(pValue: COpaquePointer?): Int
    fun GetType(pvt: COpaquePointer?): Int
    fun ChangeType(vt: UShort): Int
    fun Clear(): Int
    fun RemoveAt(dwIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89b2e422u, 0x4f1bu, 0x4316u, 0xbcefa44afea83eb3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89b2e422u, 0x4f1bu, 0x4316u, 0xbcefa44afea83eb3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).ChangeType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPortableDevicePropVariantCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceProperties_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceProperties_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceProperties_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceProperties_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPortableDeviceProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedProperties(pszObjectID: CPointer<*>?, ppKeys: CPointer<*>?): Int = checkHresult(abiIPortableDeviceProperties_3(ptr, pszObjectID, ppKeys))
    fun GetSupportedProperties(pszObjectID: CValuesRef<*>?, ppKeys: CValuesRef<*>?): Int = memScoped { GetSupportedProperties(pszObjectID?.getPointer(this), ppKeys?.getPointer(this)) }
    fun GetPropertyAttributes(pszObjectID: CPointer<*>?, Key: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceProperties_4(ptr, pszObjectID, Key, ppAttributes))
    fun GetPropertyAttributes(pszObjectID: CValuesRef<*>?, Key: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetPropertyAttributes(pszObjectID?.getPointer(this), Key?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetValues(pszObjectID: CPointer<*>?, pKeys: CPointer<*>?, ppValues: CPointer<*>?): Int = checkHresult(abiIPortableDeviceProperties_5(ptr, pszObjectID, pKeys, ppValues))
    fun GetValues(pszObjectID: CValuesRef<*>?, pKeys: CValuesRef<*>?, ppValues: CValuesRef<*>?): Int = memScoped { GetValues(pszObjectID?.getPointer(this), pKeys?.getPointer(this), ppValues?.getPointer(this)) }
    fun SetValues(pszObjectID: CPointer<*>?, pValues: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceProperties_6(ptr, pszObjectID, pValues, ppResults))
    fun SetValues(pszObjectID: CValuesRef<*>?, pValues: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { SetValues(pszObjectID?.getPointer(this), pValues?.getPointer(this), ppResults?.getPointer(this)) }
    fun Delete(pszObjectID: CPointer<*>?, pKeys: CPointer<*>?): Int = checkHresult(abiIPortableDeviceProperties_7(ptr, pszObjectID, pKeys))
    fun Delete(pszObjectID: CValuesRef<*>?, pKeys: CValuesRef<*>?): Int = memScoped { Delete(pszObjectID?.getPointer(this), pKeys?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceProperties_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f6d695cu, 0x3dfu, 0x4439u, 0xa80959266beee3a6uL)
    }
}

interface IPortableDevicePropertiesImpl {
    fun GetSupportedProperties(pszObjectID: COpaquePointer?, ppKeys: COpaquePointer?): Int
    fun GetPropertyAttributes(pszObjectID: COpaquePointer?, Key: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetValues(pszObjectID: COpaquePointer?, pKeys: COpaquePointer?, ppValues: COpaquePointer?): Int
    fun SetValues(pszObjectID: COpaquePointer?, pValues: COpaquePointer?, ppResults: COpaquePointer?): Int
    fun Delete(pszObjectID: COpaquePointer?, pKeys: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f6d695cu, 0x3dfu, 0x4439u, 0xa80959266beee3a6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f6d695cu, 0x3dfu, 0x4439u, 0xa80959266beee3a6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesImpl).GetSupportedProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesImpl).GetPropertyAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesImpl).GetValues(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesImpl).SetValues(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPortableDevicePropertiesBulk_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPortableDevicePropertiesBulk_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIPortableDevicePropertiesBulk_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDevicePropertiesBulk_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevicePropertiesBulk_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPortableDevicePropertiesBulk(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueueGetValuesByObjectList(pObjectIDs: CPointer<*>?, pKeys: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulk_3(ptr, pObjectIDs, pKeys, pCallback, pContext))
    fun QueueGetValuesByObjectList(pObjectIDs: CValuesRef<*>?, pKeys: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { QueueGetValuesByObjectList(pObjectIDs?.getPointer(this), pKeys?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this)) }
    fun QueueGetValuesByObjectFormat(pguidObjectFormat: CPointer<*>?, pszParentObjectID: CPointer<*>?, dwDepth: UInt, pKeys: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulk_4(ptr, pguidObjectFormat, pszParentObjectID, dwDepth, pKeys, pCallback, pContext))
    fun QueueGetValuesByObjectFormat(pguidObjectFormat: CValuesRef<*>?, pszParentObjectID: CValuesRef<*>?, dwDepth: UInt, pKeys: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { QueueGetValuesByObjectFormat(pguidObjectFormat?.getPointer(this), pszParentObjectID?.getPointer(this), dwDepth, pKeys?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this)) }
    fun QueueSetValuesByObjectList(pObjectValues: CPointer<*>?, pCallback: CPointer<*>?, pContext: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulk_5(ptr, pObjectValues, pCallback, pContext))
    fun QueueSetValuesByObjectList(pObjectValues: CValuesRef<*>?, pCallback: CValuesRef<*>?, pContext: CValuesRef<*>?): Int = memScoped { QueueSetValuesByObjectList(pObjectValues?.getPointer(this), pCallback?.getPointer(this), pContext?.getPointer(this)) }
    fun Start(pContext: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulk_6(ptr, pContext))
    fun Start(pContext: CValuesRef<*>?): Int = memScoped { Start(pContext?.getPointer(this)) }
    fun Cancel(pContext: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulk_7(ptr, pContext))
    fun Cancel(pContext: CValuesRef<*>?): Int = memScoped { Cancel(pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x482b05c0u, 0x4056u, 0x44edu, 0x9e0f5e23b009da93uL)
    }
}

interface IPortableDevicePropertiesBulkImpl {
    fun QueueGetValuesByObjectList(pObjectIDs: COpaquePointer?, pKeys: COpaquePointer?, pCallback: COpaquePointer?, pContext: COpaquePointer?): Int
    fun QueueGetValuesByObjectFormat(pguidObjectFormat: COpaquePointer?, pszParentObjectID: COpaquePointer?, dwDepth: UInt, pKeys: COpaquePointer?, pCallback: COpaquePointer?, pContext: COpaquePointer?): Int
    fun QueueSetValuesByObjectList(pObjectValues: COpaquePointer?, pCallback: COpaquePointer?, pContext: COpaquePointer?): Int
    fun Start(pContext: COpaquePointer?): Int
    fun Cancel(pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x482b05c0u, 0x4056u, 0x44edu, 0x9e0f5e23b009da93uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x482b05c0u, 0x4056u, 0x44edu, 0x9e0f5e23b009da93uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkImpl).QueueGetValuesByObjectList(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkImpl).QueueGetValuesByObjectFormat(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkImpl).QueueSetValuesByObjectList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkImpl).Cancel(a0) } },
            ))
        }
    }
}

private fun abiIPortableDevicePropertiesBulkCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDevicePropertiesBulkCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDevicePropertiesBulkCallback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IPortableDevicePropertiesBulkCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStart(pContext: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulkCallback_3(ptr, pContext))
    fun OnStart(pContext: CValuesRef<*>?): Int = memScoped { OnStart(pContext?.getPointer(this)) }
    fun OnProgress(pContext: CPointer<*>?, pResults: CPointer<*>?): Int = checkHresult(abiIPortableDevicePropertiesBulkCallback_4(ptr, pContext, pResults))
    fun OnProgress(pContext: CValuesRef<*>?, pResults: CValuesRef<*>?): Int = memScoped { OnProgress(pContext?.getPointer(this), pResults?.getPointer(this)) }
    fun OnEnd(pContext: CPointer<*>?, hrStatus: Int): Int = checkHresult(abiIPortableDevicePropertiesBulkCallback_5(ptr, pContext, hrStatus))
    fun OnEnd(pContext: CValuesRef<*>?, hrStatus: Int): Int = memScoped { OnEnd(pContext?.getPointer(this), hrStatus) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9deacb80u, 0x11e8u, 0x40e3u, 0xa9f3f557986a7845uL)
    }
}

interface IPortableDevicePropertiesBulkCallbackImpl {
    fun OnStart(pContext: COpaquePointer?): Int
    fun OnProgress(pContext: COpaquePointer?, pResults: COpaquePointer?): Int
    fun OnEnd(pContext: COpaquePointer?, hrStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9deacb80u, 0x11e8u, 0x40e3u, 0xa9f3f557986a7845uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9deacb80u, 0x11e8u, 0x40e3u, 0xa9f3f557986a7845uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkCallbackImpl).OnStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDevicePropertiesBulkCallbackImpl).OnProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPortableDevicePropertiesBulkCallbackImpl).OnEnd(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDeviceResources_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceResources_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceResources_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIPortableDeviceResources_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceResources_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceResources_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IPortableDeviceResources(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedResources(pszObjectID: CPointer<*>?, ppKeys: CPointer<*>?): Int = checkHresult(abiIPortableDeviceResources_3(ptr, pszObjectID, ppKeys))
    fun GetSupportedResources(pszObjectID: CValuesRef<*>?, ppKeys: CValuesRef<*>?): Int = memScoped { GetSupportedResources(pszObjectID?.getPointer(this), ppKeys?.getPointer(this)) }
    fun GetResourceAttributes(pszObjectID: CPointer<*>?, Key: CPointer<*>?, ppResourceAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceResources_4(ptr, pszObjectID, Key, ppResourceAttributes))
    fun GetResourceAttributes(pszObjectID: CValuesRef<*>?, Key: CValuesRef<*>?, ppResourceAttributes: CValuesRef<*>?): Int = memScoped { GetResourceAttributes(pszObjectID?.getPointer(this), Key?.getPointer(this), ppResourceAttributes?.getPointer(this)) }
    fun GetStream(pszObjectID: CPointer<*>?, Key: CPointer<*>?, dwMode: UInt, pdwOptimalBufferSize: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiIPortableDeviceResources_5(ptr, pszObjectID, Key, dwMode, pdwOptimalBufferSize, ppStream))
    fun GetStream(pszObjectID: CValuesRef<*>?, Key: CValuesRef<*>?, dwMode: UInt, pdwOptimalBufferSize: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { GetStream(pszObjectID?.getPointer(this), Key?.getPointer(this), dwMode, pdwOptimalBufferSize?.getPointer(this), ppStream?.getPointer(this)) }
    fun Delete(pszObjectID: CPointer<*>?, pKeys: CPointer<*>?): Int = checkHresult(abiIPortableDeviceResources_6(ptr, pszObjectID, pKeys))
    fun Delete(pszObjectID: CValuesRef<*>?, pKeys: CValuesRef<*>?): Int = memScoped { Delete(pszObjectID?.getPointer(this), pKeys?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceResources_7(ptr))
    fun CreateResource(pResourceAttributes: CPointer<*>?, ppData: CPointer<*>?, pdwOptimalWriteBufferSize: CPointer<*>?, ppszCookie: CPointer<*>?): Int = checkHresult(abiIPortableDeviceResources_8(ptr, pResourceAttributes, ppData, pdwOptimalWriteBufferSize, ppszCookie))
    fun CreateResource(pResourceAttributes: CValuesRef<*>?, ppData: CValuesRef<*>?, pdwOptimalWriteBufferSize: CValuesRef<*>?, ppszCookie: CValuesRef<*>?): Int = memScoped { CreateResource(pResourceAttributes?.getPointer(this), ppData?.getPointer(this), pdwOptimalWriteBufferSize?.getPointer(this), ppszCookie?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd8878acu, 0xd841u, 0x4d17u, 0x891ce6829cdb6934uL)
    }
}

interface IPortableDeviceResourcesImpl {
    fun GetSupportedResources(pszObjectID: COpaquePointer?, ppKeys: COpaquePointer?): Int
    fun GetResourceAttributes(pszObjectID: COpaquePointer?, Key: COpaquePointer?, ppResourceAttributes: COpaquePointer?): Int
    fun GetStream(pszObjectID: COpaquePointer?, Key: COpaquePointer?, dwMode: UInt, pdwOptimalBufferSize: COpaquePointer?, ppStream: COpaquePointer?): Int
    fun Delete(pszObjectID: COpaquePointer?, pKeys: COpaquePointer?): Int
    fun Cancel(): Int
    fun CreateResource(pResourceAttributes: COpaquePointer?, ppData: COpaquePointer?, pdwOptimalWriteBufferSize: COpaquePointer?, ppszCookie: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd8878acu, 0xd841u, 0x4d17u, 0x891ce6829cdb6934uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd8878acu, 0xd841u, 0x4d17u, 0x891ce6829cdb6934uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceResourcesImpl).GetSupportedResources(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceResourcesImpl).GetResourceAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPortableDeviceResourcesImpl).GetStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceResourcesImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceResourcesImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceResourcesImpl).CreateResource(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPortableDeviceService_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceService_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceService_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceService_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceService_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceService_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIPortableDeviceService_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceService_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IPortableDeviceService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pszPnPServiceID: CPointer<*>?, pClientInfo: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_3(ptr, pszPnPServiceID, pClientInfo))
    fun Open(pszPnPServiceID: CValuesRef<*>?, pClientInfo: CValuesRef<*>?): Int = memScoped { Open(pszPnPServiceID?.getPointer(this), pClientInfo?.getPointer(this)) }
    fun Capabilities(ppCapabilities: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_4(ptr, ppCapabilities))
    fun Capabilities(ppCapabilities: CValuesRef<*>?): Int = memScoped { Capabilities(ppCapabilities?.getPointer(this)) }
    fun Content(ppContent: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_5(ptr, ppContent))
    fun Content(ppContent: CValuesRef<*>?): Int = memScoped { Content(ppContent?.getPointer(this)) }
    fun Methods(ppMethods: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_6(ptr, ppMethods))
    fun Methods(ppMethods: CValuesRef<*>?): Int = memScoped { Methods(ppMethods?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceService_7(ptr))
    fun Close(): Int = checkHresult(abiIPortableDeviceService_8(ptr))
    fun GetServiceObjectID(ppszServiceObjectID: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_9(ptr, ppszServiceObjectID))
    fun GetServiceObjectID(ppszServiceObjectID: CValuesRef<*>?): Int = memScoped { GetServiceObjectID(ppszServiceObjectID?.getPointer(this)) }
    fun GetPnPServiceID(ppszPnPServiceID: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_10(ptr, ppszPnPServiceID))
    fun GetPnPServiceID(ppszPnPServiceID: CValuesRef<*>?): Int = memScoped { GetPnPServiceID(ppszPnPServiceID?.getPointer(this)) }
    fun Advise(dwFlags: UInt, pCallback: CPointer<*>?, pParameters: CPointer<*>?, ppszCookie: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_11(ptr, dwFlags, pCallback, pParameters, ppszCookie))
    fun Advise(dwFlags: UInt, pCallback: CValuesRef<*>?, pParameters: CValuesRef<*>?, ppszCookie: CValuesRef<*>?): Int = memScoped { Advise(dwFlags, pCallback?.getPointer(this), pParameters?.getPointer(this), ppszCookie?.getPointer(this)) }
    fun Unadvise(pszCookie: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_12(ptr, pszCookie))
    fun Unadvise(pszCookie: CValuesRef<*>?): Int = memScoped { Unadvise(pszCookie?.getPointer(this)) }
    fun SendCommand(dwFlags: UInt, pParameters: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceService_13(ptr, dwFlags, pParameters, ppResults))
    fun SendCommand(dwFlags: UInt, pParameters: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { SendCommand(dwFlags, pParameters?.getPointer(this), ppResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3bd3a44u, 0xd7b5u, 0x40a9u, 0x98b72fa4d01dec08uL)
    }
}

interface IPortableDeviceServiceImpl {
    fun Open(pszPnPServiceID: COpaquePointer?, pClientInfo: COpaquePointer?): Int
    fun Capabilities(ppCapabilities: COpaquePointer?): Int
    fun Content(ppContent: COpaquePointer?): Int
    fun Methods(ppMethods: COpaquePointer?): Int
    fun Cancel(): Int
    fun Close(): Int
    fun GetServiceObjectID(ppszServiceObjectID: COpaquePointer?): Int
    fun GetPnPServiceID(ppszPnPServiceID: COpaquePointer?): Int
    fun Advise(dwFlags: UInt, pCallback: COpaquePointer?, pParameters: COpaquePointer?, ppszCookie: COpaquePointer?): Int
    fun Unadvise(pszCookie: COpaquePointer?): Int
    fun SendCommand(dwFlags: UInt, pParameters: COpaquePointer?, ppResults: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3bd3a44u, 0xd7b5u, 0x40a9u, 0x98b72fa4d01dec08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3bd3a44u, 0xd7b5u, 0x40a9u, 0x98b72fa4d01dec08uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Open(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Capabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Content(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Methods(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).GetServiceObjectID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).GetPnPServiceID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Advise(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceImpl).SendCommand(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPortableDeviceServiceActivation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceServiceActivation_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPortableDeviceServiceActivation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenAsync(pszPnPServiceID: CPointer<*>?, pClientInfo: CPointer<*>?, pCallback: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceActivation_3(ptr, pszPnPServiceID, pClientInfo, pCallback))
    fun OpenAsync(pszPnPServiceID: CValuesRef<*>?, pClientInfo: CValuesRef<*>?, pCallback: CValuesRef<*>?): Int = memScoped { OpenAsync(pszPnPServiceID?.getPointer(this), pClientInfo?.getPointer(this), pCallback?.getPointer(this)) }
    fun CancelOpenAsync(): Int = checkHresult(abiIPortableDeviceServiceActivation_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe56b0534u, 0xd9b9u, 0x425cu, 0x9b9975f97cb3d7c8uL)
    }
}

interface IPortableDeviceServiceActivationImpl {
    fun OpenAsync(pszPnPServiceID: COpaquePointer?, pClientInfo: COpaquePointer?, pCallback: COpaquePointer?): Int
    fun CancelOpenAsync(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe56b0534u, 0xd9b9u, 0x425cu, 0x9b9975f97cb3d7c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe56b0534u, 0xd9b9u, 0x425cu, 0x9b9975f97cb3d7c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceActivationImpl).OpenAsync(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceActivationImpl).CancelOpenAsync() } },
            ))
        }
    }
}

private fun abiIPortableDeviceServiceCapabilities_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceServiceCapabilities_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceServiceCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceServiceCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceServiceCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceServiceCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceServiceCapabilities_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPortableDeviceServiceCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceServiceCapabilities_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceServiceCapabilities_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPortableDeviceServiceCapabilities(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedMethods(ppMethods: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_3(ptr, ppMethods))
    fun GetSupportedMethods(ppMethods: CValuesRef<*>?): Int = memScoped { GetSupportedMethods(ppMethods?.getPointer(this)) }
    fun GetSupportedMethodsByFormat(Format: CPointer<*>?, ppMethods: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_4(ptr, Format, ppMethods))
    fun GetSupportedMethodsByFormat(Format: CValuesRef<*>?, ppMethods: CValuesRef<*>?): Int = memScoped { GetSupportedMethodsByFormat(Format?.getPointer(this), ppMethods?.getPointer(this)) }
    fun GetMethodAttributes(Method: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_5(ptr, Method, ppAttributes))
    fun GetMethodAttributes(Method: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetMethodAttributes(Method?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetMethodParameterAttributes(Method: CPointer<*>?, Parameter: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_6(ptr, Method, Parameter, ppAttributes))
    fun GetMethodParameterAttributes(Method: CValuesRef<*>?, Parameter: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetMethodParameterAttributes(Method?.getPointer(this), Parameter?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetSupportedFormats(ppFormats: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_7(ptr, ppFormats))
    fun GetSupportedFormats(ppFormats: CValuesRef<*>?): Int = memScoped { GetSupportedFormats(ppFormats?.getPointer(this)) }
    fun GetFormatAttributes(Format: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_8(ptr, Format, ppAttributes))
    fun GetFormatAttributes(Format: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetFormatAttributes(Format?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetSupportedFormatProperties(Format: CPointer<*>?, ppKeys: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_9(ptr, Format, ppKeys))
    fun GetSupportedFormatProperties(Format: CValuesRef<*>?, ppKeys: CValuesRef<*>?): Int = memScoped { GetSupportedFormatProperties(Format?.getPointer(this), ppKeys?.getPointer(this)) }
    fun GetFormatPropertyAttributes(Format: CPointer<*>?, Property: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_10(ptr, Format, Property, ppAttributes))
    fun GetFormatPropertyAttributes(Format: CValuesRef<*>?, Property: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetFormatPropertyAttributes(Format?.getPointer(this), Property?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetSupportedEvents(ppEvents: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_11(ptr, ppEvents))
    fun GetSupportedEvents(ppEvents: CValuesRef<*>?): Int = memScoped { GetSupportedEvents(ppEvents?.getPointer(this)) }
    fun GetEventAttributes(Event: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_12(ptr, Event, ppAttributes))
    fun GetEventAttributes(Event: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetEventAttributes(Event?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetEventParameterAttributes(Event: CPointer<*>?, Parameter: CPointer<*>?, ppAttributes: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_13(ptr, Event, Parameter, ppAttributes))
    fun GetEventParameterAttributes(Event: CValuesRef<*>?, Parameter: CValuesRef<*>?, ppAttributes: CValuesRef<*>?): Int = memScoped { GetEventParameterAttributes(Event?.getPointer(this), Parameter?.getPointer(this), ppAttributes?.getPointer(this)) }
    fun GetInheritedServices(dwInheritanceType: UInt, ppServices: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_14(ptr, dwInheritanceType, ppServices))
    fun GetInheritedServices(dwInheritanceType: UInt, ppServices: CValuesRef<*>?): Int = memScoped { GetInheritedServices(dwInheritanceType, ppServices?.getPointer(this)) }
    fun GetFormatRenderingProfiles(Format: CPointer<*>?, ppRenderingProfiles: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_15(ptr, Format, ppRenderingProfiles))
    fun GetFormatRenderingProfiles(Format: CValuesRef<*>?, ppRenderingProfiles: CValuesRef<*>?): Int = memScoped { GetFormatRenderingProfiles(Format?.getPointer(this), ppRenderingProfiles?.getPointer(this)) }
    fun GetSupportedCommands(ppCommands: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_16(ptr, ppCommands))
    fun GetSupportedCommands(ppCommands: CValuesRef<*>?): Int = memScoped { GetSupportedCommands(ppCommands?.getPointer(this)) }
    fun GetCommandOptions(Command: CPointer<*>?, ppOptions: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceCapabilities_17(ptr, Command, ppOptions))
    fun GetCommandOptions(Command: CValuesRef<*>?, ppOptions: CValuesRef<*>?): Int = memScoped { GetCommandOptions(Command?.getPointer(this), ppOptions?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceServiceCapabilities_18(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24dbd89du, 0x413eu, 0x43e0u, 0xbd5b197f3c56c886uL)
    }
}

interface IPortableDeviceServiceCapabilitiesImpl {
    fun GetSupportedMethods(ppMethods: COpaquePointer?): Int
    fun GetSupportedMethodsByFormat(Format: COpaquePointer?, ppMethods: COpaquePointer?): Int
    fun GetMethodAttributes(Method: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetMethodParameterAttributes(Method: COpaquePointer?, Parameter: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetSupportedFormats(ppFormats: COpaquePointer?): Int
    fun GetFormatAttributes(Format: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetSupportedFormatProperties(Format: COpaquePointer?, ppKeys: COpaquePointer?): Int
    fun GetFormatPropertyAttributes(Format: COpaquePointer?, Property: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetSupportedEvents(ppEvents: COpaquePointer?): Int
    fun GetEventAttributes(Event: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetEventParameterAttributes(Event: COpaquePointer?, Parameter: COpaquePointer?, ppAttributes: COpaquePointer?): Int
    fun GetInheritedServices(dwInheritanceType: UInt, ppServices: COpaquePointer?): Int
    fun GetFormatRenderingProfiles(Format: COpaquePointer?, ppRenderingProfiles: COpaquePointer?): Int
    fun GetSupportedCommands(ppCommands: COpaquePointer?): Int
    fun GetCommandOptions(Command: COpaquePointer?, ppOptions: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24dbd89du, 0x413eu, 0x43e0u, 0xbd5b197f3c56c886uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24dbd89du, 0x413eu, 0x43e0u, 0xbd5b197f3c56c886uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetSupportedMethods(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetSupportedMethodsByFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetMethodAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetMethodParameterAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetSupportedFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetFormatAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetSupportedFormatProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetFormatPropertyAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetSupportedEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetEventAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetEventParameterAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetInheritedServices(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetFormatRenderingProfiles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetSupportedCommands(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).GetCommandOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceCapabilitiesImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPortableDeviceServiceManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPortableDeviceServiceManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPortableDeviceServiceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceServices(pszPnPDeviceID: CPointer<*>?, guidServiceCategory: CPointer<*>?, pServices: CPointer<*>?, pcServices: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceManager_3(ptr, pszPnPDeviceID, guidServiceCategory, pServices, pcServices))
    fun GetDeviceServices(pszPnPDeviceID: CValuesRef<*>?, guidServiceCategory: CValuesRef<*>?, pServices: CValuesRef<*>?, pcServices: CValuesRef<*>?): Int = memScoped { GetDeviceServices(pszPnPDeviceID?.getPointer(this), guidServiceCategory?.getPointer(this), pServices?.getPointer(this), pcServices?.getPointer(this)) }
    fun GetDeviceForService(pszPnPServiceID: CPointer<*>?, ppszPnPDeviceID: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceManager_4(ptr, pszPnPServiceID, ppszPnPDeviceID))
    fun GetDeviceForService(pszPnPServiceID: CValuesRef<*>?, ppszPnPDeviceID: CValuesRef<*>?): Int = memScoped { GetDeviceForService(pszPnPServiceID?.getPointer(this), ppszPnPDeviceID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8abc4e9u, 0xa84au, 0x47a9u, 0x80b3c5d9b172a961uL)
    }
}

interface IPortableDeviceServiceManagerImpl {
    fun GetDeviceServices(pszPnPDeviceID: COpaquePointer?, guidServiceCategory: COpaquePointer?, pServices: COpaquePointer?, pcServices: COpaquePointer?): Int
    fun GetDeviceForService(pszPnPServiceID: COpaquePointer?, ppszPnPDeviceID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8abc4e9u, 0xa84au, 0x47a9u, 0x80b3c5d9b172a961uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8abc4e9u, 0xa84au, 0x47a9u, 0x80b3c5d9b172a961uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceManagerImpl).GetDeviceServices(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceManagerImpl).GetDeviceForService(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDeviceServiceMethodCallback_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IPortableDeviceServiceMethodCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnComplete(hrStatus: Int, pResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceMethodCallback_3(ptr, hrStatus, pResults))
    fun OnComplete(hrStatus: Int, pResults: CValuesRef<*>?): Int = memScoped { OnComplete(hrStatus, pResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc424233cu, 0xafceu, 0x4828u, 0xa7567ed7a2350083uL)
    }
}

interface IPortableDeviceServiceMethodCallbackImpl {
    fun OnComplete(hrStatus: Int, pResults: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc424233cu, 0xafceu, 0x4828u, 0xa7567ed7a2350083uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc424233cu, 0xafceu, 0x4828u, 0xa7567ed7a2350083uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceMethodCallbackImpl).OnComplete(a0, a1) } },
            ))
        }
    }
}

private fun abiIPortableDeviceServiceMethods_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceServiceMethods_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceServiceMethods_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPortableDeviceServiceMethods(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(Method: CPointer<*>?, pParameters: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceMethods_3(ptr, Method, pParameters, ppResults))
    fun Invoke(Method: CValuesRef<*>?, pParameters: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { Invoke(Method?.getPointer(this), pParameters?.getPointer(this), ppResults?.getPointer(this)) }
    fun InvokeAsync(Method: CPointer<*>?, pParameters: CPointer<*>?, pCallback: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceMethods_4(ptr, Method, pParameters, pCallback))
    fun InvokeAsync(Method: CValuesRef<*>?, pParameters: CValuesRef<*>?, pCallback: CValuesRef<*>?): Int = memScoped { InvokeAsync(Method?.getPointer(this), pParameters?.getPointer(this), pCallback?.getPointer(this)) }
    fun Cancel(pCallback: CPointer<*>?): Int = checkHresult(abiIPortableDeviceServiceMethods_5(ptr, pCallback))
    fun Cancel(pCallback: CValuesRef<*>?): Int = memScoped { Cancel(pCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20333c9u, 0xfd34u, 0x412du, 0xa381cc6f2d820df7uL)
    }
}

interface IPortableDeviceServiceMethodsImpl {
    fun Invoke(Method: COpaquePointer?, pParameters: COpaquePointer?, ppResults: COpaquePointer?): Int
    fun InvokeAsync(Method: COpaquePointer?, pParameters: COpaquePointer?, pCallback: COpaquePointer?): Int
    fun Cancel(pCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20333c9u, 0xfd34u, 0x412du, 0xa381cc6f2d820df7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe20333c9u, 0xfd34u, 0x412du, 0xa381cc6f2d820df7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceMethodsImpl).Invoke(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceMethodsImpl).InvokeAsync(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceServiceMethodsImpl).Cancel(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceServiceOpenCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPortableDeviceServiceOpenCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnComplete(hrStatus: Int): Int = checkHresult(abiIPortableDeviceServiceOpenCallback_3(ptr, hrStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbced49c8u, 0x8efeu, 0x41edu, 0x960b61313abd47a9uL)
    }
}

interface IPortableDeviceServiceOpenCallbackImpl {
    fun OnComplete(hrStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbced49c8u, 0x8efeu, 0x41edu, 0x960b61313abd47a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbced49c8u, 0x8efeu, 0x41edu, 0x960b61313abd47a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPortableDeviceServiceOpenCallbackImpl).OnComplete(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceUnitsStream_3(self: COpaquePointer?, a0: Long, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiIPortableDeviceUnitsStream_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPortableDeviceUnitsStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SeekInUnits(dlibMove: Long, units: Int, dwOrigin: UInt, plibNewPosition: CPointer<*>?): Int = checkHresult(abiIPortableDeviceUnitsStream_3(ptr, dlibMove, units, dwOrigin, plibNewPosition))
    fun SeekInUnits(dlibMove: Long, units: Int, dwOrigin: UInt, plibNewPosition: CValuesRef<*>?): Int = memScoped { SeekInUnits(dlibMove, units, dwOrigin, plibNewPosition?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIPortableDeviceUnitsStream_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e98025fu, 0xbfc4u, 0x47a2u, 0x9a5fbc900a507c67uL)
    }
}

interface IPortableDeviceUnitsStreamImpl {
    fun SeekInUnits(dlibMove: Long, units: Int, dwOrigin: UInt, plibNewPosition: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e98025fu, 0xbfc4u, 0x47a2u, 0x9a5fbc900a507c67uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e98025fu, 0xbfc4u, 0x47a2u, 0x9a5fbc900a507c67uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPortableDeviceUnitsStreamImpl).SeekInUnits(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceUnitsStreamImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPortableDeviceValues_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceValues_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPortableDeviceValues_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPortableDeviceValues_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPortableDeviceValues_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_13(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIPortableDeviceValues_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPortableDeviceValues_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Float): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPortableDeviceValues_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPortableDeviceValues_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPortableDeviceValues_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIPortableDeviceValues_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPortableDeviceValues_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceValues_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceValues_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceValues_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceValues_42(self: COpaquePointer?): Int = method(self, 42).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPortableDeviceValues(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_3(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }
    fun GetAt(index: UInt, pKey: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_4(ptr, index, pKey, pValue))
    fun GetAt(index: UInt, pKey: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetAt(index, pKey?.getPointer(this), pValue?.getPointer(this)) }
    fun SetValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_5(ptr, key, pValue))
    fun SetValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun GetValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_6(ptr, key, pValue))
    fun GetValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetStringValue(key: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_7(ptr, key, Value))
    fun SetStringValue(key: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { SetStringValue(key?.getPointer(this), Value?.getPointer(this)) }
    fun GetStringValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_8(ptr, key, pValue))
    fun GetStringValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetStringValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetUnsignedIntegerValue(key: CPointer<*>?, Value: UInt): Int = checkHresult(abiIPortableDeviceValues_9(ptr, key, Value))
    fun SetUnsignedIntegerValue(key: CValuesRef<*>?, Value: UInt): Int = memScoped { SetUnsignedIntegerValue(key?.getPointer(this), Value) }
    fun GetUnsignedIntegerValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_10(ptr, key, pValue))
    fun GetUnsignedIntegerValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetUnsignedIntegerValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetSignedIntegerValue(key: CPointer<*>?, Value: Int): Int = checkHresult(abiIPortableDeviceValues_11(ptr, key, Value))
    fun SetSignedIntegerValue(key: CValuesRef<*>?, Value: Int): Int = memScoped { SetSignedIntegerValue(key?.getPointer(this), Value) }
    fun GetSignedIntegerValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_12(ptr, key, pValue))
    fun GetSignedIntegerValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetSignedIntegerValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetUnsignedLargeIntegerValue(key: CPointer<*>?, Value: ULong): Int = checkHresult(abiIPortableDeviceValues_13(ptr, key, Value))
    fun SetUnsignedLargeIntegerValue(key: CValuesRef<*>?, Value: ULong): Int = memScoped { SetUnsignedLargeIntegerValue(key?.getPointer(this), Value) }
    fun GetUnsignedLargeIntegerValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_14(ptr, key, pValue))
    fun GetUnsignedLargeIntegerValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetUnsignedLargeIntegerValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetSignedLargeIntegerValue(key: CPointer<*>?, Value: Long): Int = checkHresult(abiIPortableDeviceValues_15(ptr, key, Value))
    fun SetSignedLargeIntegerValue(key: CValuesRef<*>?, Value: Long): Int = memScoped { SetSignedLargeIntegerValue(key?.getPointer(this), Value) }
    fun GetSignedLargeIntegerValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_16(ptr, key, pValue))
    fun GetSignedLargeIntegerValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetSignedLargeIntegerValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetFloatValue(key: CPointer<*>?, Value: Float): Int = checkHresult(abiIPortableDeviceValues_17(ptr, key, Value))
    fun SetFloatValue(key: CValuesRef<*>?, Value: Float): Int = memScoped { SetFloatValue(key?.getPointer(this), Value) }
    fun GetFloatValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_18(ptr, key, pValue))
    fun GetFloatValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetFloatValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetErrorValue(key: CPointer<*>?, Value: Int): Int = checkHresult(abiIPortableDeviceValues_19(ptr, key, Value))
    fun SetErrorValue(key: CValuesRef<*>?, Value: Int): Int = memScoped { SetErrorValue(key?.getPointer(this), Value) }
    fun GetErrorValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_20(ptr, key, pValue))
    fun GetErrorValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetErrorValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetKeyValue(key: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_21(ptr, key, Value))
    fun SetKeyValue(key: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { SetKeyValue(key?.getPointer(this), Value?.getPointer(this)) }
    fun GetKeyValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_22(ptr, key, pValue))
    fun GetKeyValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetKeyValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetBoolValue(key: CPointer<*>?, Value: Int): Int = checkHresult(abiIPortableDeviceValues_23(ptr, key, Value))
    fun SetBoolValue(key: CValuesRef<*>?, Value: Int): Int = memScoped { SetBoolValue(key?.getPointer(this), Value) }
    fun GetBoolValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_24(ptr, key, pValue))
    fun GetBoolValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetBoolValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetIUnknownValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_25(ptr, key, pValue))
    fun SetIUnknownValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetIUnknownValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun GetIUnknownValue(key: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_26(ptr, key, ppValue))
    fun GetIUnknownValue(key: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetIUnknownValue(key?.getPointer(this), ppValue?.getPointer(this)) }
    fun SetGuidValue(key: CPointer<*>?, Value: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_27(ptr, key, Value))
    fun SetGuidValue(key: CValuesRef<*>?, Value: CValuesRef<*>?): Int = memScoped { SetGuidValue(key?.getPointer(this), Value?.getPointer(this)) }
    fun GetGuidValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_28(ptr, key, pValue))
    fun GetGuidValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetGuidValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun SetBufferValue(key: CPointer<*>?, pValue: CPointer<*>?, cbValue: UInt): Int = checkHresult(abiIPortableDeviceValues_29(ptr, key, pValue, cbValue))
    fun SetBufferValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?, cbValue: UInt): Int = memScoped { SetBufferValue(key?.getPointer(this), pValue?.getPointer(this), cbValue) }
    fun GetBufferValue(key: CPointer<*>?, ppValue: CPointer<*>?, pcbValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_30(ptr, key, ppValue, pcbValue))
    fun GetBufferValue(key: CValuesRef<*>?, ppValue: CValuesRef<*>?, pcbValue: CValuesRef<*>?): Int = memScoped { GetBufferValue(key?.getPointer(this), ppValue?.getPointer(this), pcbValue?.getPointer(this)) }
    fun SetIPortableDeviceValuesValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_31(ptr, key, pValue))
    fun SetIPortableDeviceValuesValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetIPortableDeviceValuesValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun GetIPortableDeviceValuesValue(key: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_32(ptr, key, ppValue))
    fun GetIPortableDeviceValuesValue(key: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetIPortableDeviceValuesValue(key?.getPointer(this), ppValue?.getPointer(this)) }
    fun SetIPortableDevicePropVariantCollectionValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_33(ptr, key, pValue))
    fun SetIPortableDevicePropVariantCollectionValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetIPortableDevicePropVariantCollectionValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun GetIPortableDevicePropVariantCollectionValue(key: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_34(ptr, key, ppValue))
    fun GetIPortableDevicePropVariantCollectionValue(key: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetIPortableDevicePropVariantCollectionValue(key?.getPointer(this), ppValue?.getPointer(this)) }
    fun SetIPortableDeviceKeyCollectionValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_35(ptr, key, pValue))
    fun SetIPortableDeviceKeyCollectionValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetIPortableDeviceKeyCollectionValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun GetIPortableDeviceKeyCollectionValue(key: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_36(ptr, key, ppValue))
    fun GetIPortableDeviceKeyCollectionValue(key: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetIPortableDeviceKeyCollectionValue(key?.getPointer(this), ppValue?.getPointer(this)) }
    fun SetIPortableDeviceValuesCollectionValue(key: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_37(ptr, key, pValue))
    fun SetIPortableDeviceValuesCollectionValue(key: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SetIPortableDeviceValuesCollectionValue(key?.getPointer(this), pValue?.getPointer(this)) }
    fun GetIPortableDeviceValuesCollectionValue(key: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_38(ptr, key, ppValue))
    fun GetIPortableDeviceValuesCollectionValue(key: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetIPortableDeviceValuesCollectionValue(key?.getPointer(this), ppValue?.getPointer(this)) }
    fun RemoveValue(key: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_39(ptr, key))
    fun RemoveValue(key: CValuesRef<*>?): Int = memScoped { RemoveValue(key?.getPointer(this)) }
    fun CopyValuesFromPropertyStore(pStore: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_40(ptr, pStore))
    fun CopyValuesFromPropertyStore(pStore: CValuesRef<*>?): Int = memScoped { CopyValuesFromPropertyStore(pStore?.getPointer(this)) }
    fun CopyValuesToPropertyStore(pStore: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValues_41(ptr, pStore))
    fun CopyValuesToPropertyStore(pStore: CValuesRef<*>?): Int = memScoped { CopyValuesToPropertyStore(pStore?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIPortableDeviceValues_42(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6848f6f2u, 0x3155u, 0x4f86u, 0xb6f5263eeeab3143uL)
    }
}

interface IPortableDeviceValuesImpl {
    fun GetCount(pcelt: COpaquePointer?): Int
    fun GetAt(index: UInt, pKey: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetStringValue(key: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetStringValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetUnsignedIntegerValue(key: COpaquePointer?, Value: UInt): Int
    fun GetUnsignedIntegerValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetSignedIntegerValue(key: COpaquePointer?, Value: Int): Int
    fun GetSignedIntegerValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetUnsignedLargeIntegerValue(key: COpaquePointer?, Value: ULong): Int
    fun GetUnsignedLargeIntegerValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetSignedLargeIntegerValue(key: COpaquePointer?, Value: Long): Int
    fun GetSignedLargeIntegerValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetFloatValue(key: COpaquePointer?, Value: Float): Int
    fun GetFloatValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetErrorValue(key: COpaquePointer?, Value: Int): Int
    fun GetErrorValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetKeyValue(key: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetKeyValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetBoolValue(key: COpaquePointer?, Value: Int): Int
    fun GetBoolValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetIUnknownValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetIUnknownValue(key: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun SetGuidValue(key: COpaquePointer?, Value: COpaquePointer?): Int
    fun GetGuidValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun SetBufferValue(key: COpaquePointer?, pValue: COpaquePointer?, cbValue: UInt): Int
    fun GetBufferValue(key: COpaquePointer?, ppValue: COpaquePointer?, pcbValue: COpaquePointer?): Int
    fun SetIPortableDeviceValuesValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetIPortableDeviceValuesValue(key: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun SetIPortableDevicePropVariantCollectionValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetIPortableDevicePropVariantCollectionValue(key: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun SetIPortableDeviceKeyCollectionValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetIPortableDeviceKeyCollectionValue(key: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun SetIPortableDeviceValuesCollectionValue(key: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetIPortableDeviceValuesCollectionValue(key: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun RemoveValue(key: COpaquePointer?): Int
    fun CopyValuesFromPropertyStore(pStore: COpaquePointer?): Int
    fun CopyValuesToPropertyStore(pStore: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6848f6f2u, 0x3155u, 0x4f86u, 0xb6f5263eeeab3143uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6848f6f2u, 0x3155u, 0x4f86u, 0xb6f5263eeeab3143uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetStringValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPortableDeviceValuesImpl).SetUnsignedIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetUnsignedIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPortableDeviceValuesImpl).SetSignedIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetSignedIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IPortableDeviceValuesImpl).SetUnsignedLargeIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetUnsignedLargeIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IPortableDeviceValuesImpl).SetSignedLargeIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetSignedLargeIntegerValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float -> implemented(self) { (it as IPortableDeviceValuesImpl).SetFloatValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetFloatValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPortableDeviceValuesImpl).SetErrorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetErrorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetKeyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetKeyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPortableDeviceValuesImpl).SetBoolValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetBoolValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetIUnknownValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetIUnknownValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetGuidValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetGuidValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IPortableDeviceValuesImpl).SetBufferValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetBufferValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetIPortableDeviceValuesValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetIPortableDeviceValuesValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetIPortableDevicePropVariantCollectionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetIPortableDevicePropVariantCollectionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetIPortableDeviceKeyCollectionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetIPortableDeviceKeyCollectionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).SetIPortableDeviceValuesCollectionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).GetIPortableDeviceValuesCollectionValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).RemoveValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).CopyValuesFromPropertyStore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).CopyValuesToPropertyStore(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesImpl).Clear() } },
            ))
        }
    }
}

private fun abiIPortableDeviceValuesCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceValuesCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPortableDeviceValuesCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPortableDeviceValuesCollection_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPortableDeviceValuesCollection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPortableDeviceValuesCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcElems: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValuesCollection_3(ptr, pcElems))
    fun GetCount(pcElems: CValuesRef<*>?): Int = memScoped { GetCount(pcElems?.getPointer(this)) }
    fun GetAt(dwIndex: UInt, ppValues: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValuesCollection_4(ptr, dwIndex, ppValues))
    fun GetAt(dwIndex: UInt, ppValues: CValuesRef<*>?): Int = memScoped { GetAt(dwIndex, ppValues?.getPointer(this)) }
    fun Add(pValues: CPointer<*>?): Int = checkHresult(abiIPortableDeviceValuesCollection_5(ptr, pValues))
    fun Add(pValues: CValuesRef<*>?): Int = memScoped { Add(pValues?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIPortableDeviceValuesCollection_6(ptr))
    fun RemoveAt(dwIndex: UInt): Int = checkHresult(abiIPortableDeviceValuesCollection_7(ptr, dwIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e3f2d79u, 0x4e07u, 0x48c4u, 0x8208d8c2e5af4a99uL)
    }
}

interface IPortableDeviceValuesCollectionImpl {
    fun GetCount(pcElems: COpaquePointer?): Int
    fun GetAt(dwIndex: UInt, ppValues: COpaquePointer?): Int
    fun Add(pValues: COpaquePointer?): Int
    fun Clear(): Int
    fun RemoveAt(dwIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e3f2d79u, 0x4e07u, 0x48c4u, 0x8208d8c2e5af4a99uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e3f2d79u, 0x4e07u, 0x48c4u, 0x8208d8c2e5af4a99uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPortableDeviceValuesCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPortableDeviceValuesCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIPortableDeviceWebControl_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPortableDeviceWebControl_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPortableDeviceWebControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetDeviceFromId(deviceId: CPointer<*>?, ppDevice: CPointer<*>?): Int = checkHresult(abiIPortableDeviceWebControl_7(ptr, deviceId, ppDevice))
    fun GetDeviceFromId(deviceId: CValuesRef<*>?, ppDevice: CValuesRef<*>?): Int = memScoped { GetDeviceFromId(deviceId?.getPointer(this), ppDevice?.getPointer(this)) }
    fun GetDeviceFromIdAsync(deviceId: CPointer<*>?, pCompletionHandler: CPointer<*>?, pErrorHandler: CPointer<*>?): Int = checkHresult(abiIPortableDeviceWebControl_8(ptr, deviceId, pCompletionHandler, pErrorHandler))
    fun GetDeviceFromIdAsync(deviceId: CValuesRef<*>?, pCompletionHandler: CValuesRef<*>?, pErrorHandler: CValuesRef<*>?): Int = memScoped { GetDeviceFromIdAsync(deviceId?.getPointer(this), pCompletionHandler?.getPointer(this), pErrorHandler?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94fc7953u, 0x5ca1u, 0x483au, 0x8aeedf52e7747d00uL)
    }
}

interface IPortableDeviceWebControlImpl : windows.win32.system.com.IDispatchImpl {
    fun GetDeviceFromId(deviceId: COpaquePointer?, ppDevice: COpaquePointer?): Int
    fun GetDeviceFromIdAsync(deviceId: COpaquePointer?, pCompletionHandler: COpaquePointer?, pErrorHandler: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94fc7953u, 0x5ca1u, 0x483au, 0x8aeedf52e7747d00uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94fc7953u, 0x5ca1u, 0x483au, 0x8aeedf52e7747d00uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPortableDeviceWebControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceWebControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPortableDeviceWebControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPortableDeviceWebControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPortableDeviceWebControlImpl).GetDeviceFromId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPortableDeviceWebControlImpl).GetDeviceFromIdAsync(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRadioInstance_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadioInstance_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadioInstance_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRadioInstance_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadioInstance_7(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIRadioInstance_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRadioInstance_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRadioInstance(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRadioManagerSignature(pguidSignature: CPointer<*>?): Int = checkHresult(abiIRadioInstance_3(ptr, pguidSignature))
    fun GetRadioManagerSignature(pguidSignature: CValuesRef<*>?): Int = memScoped { GetRadioManagerSignature(pguidSignature?.getPointer(this)) }
    fun GetInstanceSignature(pbstrId: CPointer<*>?): Int = checkHresult(abiIRadioInstance_4(ptr, pbstrId))
    fun GetInstanceSignature(pbstrId: CValuesRef<*>?): Int = memScoped { GetInstanceSignature(pbstrId?.getPointer(this)) }
    fun GetFriendlyName(lcid: UInt, pbstrName: CPointer<*>?): Int = checkHresult(abiIRadioInstance_5(ptr, lcid, pbstrName))
    fun GetFriendlyName(lcid: UInt, pbstrName: CValuesRef<*>?): Int = memScoped { GetFriendlyName(lcid, pbstrName?.getPointer(this)) }
    fun GetRadioState(pRadioState: CPointer<*>?): Int = checkHresult(abiIRadioInstance_6(ptr, pRadioState))
    fun GetRadioState(pRadioState: CValuesRef<*>?): Int = memScoped { GetRadioState(pRadioState?.getPointer(this)) }
    fun SetRadioState(radioState: Int, uTimeoutSec: UInt): Int = checkHresult(abiIRadioInstance_7(ptr, radioState, uTimeoutSec))
    fun IsMultiComm(): Int = abiIRadioInstance_8(ptr)
    fun IsAssociatingDevice(): Int = abiIRadioInstance_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70aa1c9eu, 0xf2b4u, 0x4c61u, 0x86d36b9fb75fd1a2uL)
    }
}

interface IRadioInstanceImpl {
    fun GetRadioManagerSignature(pguidSignature: COpaquePointer?): Int
    fun GetInstanceSignature(pbstrId: COpaquePointer?): Int
    fun GetFriendlyName(lcid: UInt, pbstrName: COpaquePointer?): Int
    fun GetRadioState(pRadioState: COpaquePointer?): Int
    fun SetRadioState(radioState: Int, uTimeoutSec: UInt): Int
    fun IsMultiComm(): Int
    fun IsAssociatingDevice(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70aa1c9eu, 0xf2b4u, 0x4c61u, 0x86d36b9fb75fd1a2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70aa1c9eu, 0xf2b4u, 0x4c61u, 0x86d36b9fb75fd1a2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadioInstanceImpl).GetRadioManagerSignature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadioInstanceImpl).GetInstanceSignature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRadioInstanceImpl).GetFriendlyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadioInstanceImpl).GetRadioState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IRadioInstanceImpl).SetRadioState(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRadioInstanceImpl).IsMultiComm() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRadioInstanceImpl).IsAssociatingDevice() } },
            ))
        }
    }
}

private fun abiIRadioInstanceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRadioInstanceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IRadioInstanceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(pcInstance: CPointer<*>?): Int = checkHresult(abiIRadioInstanceCollection_3(ptr, pcInstance))
    fun GetCount(pcInstance: CValuesRef<*>?): Int = memScoped { GetCount(pcInstance?.getPointer(this)) }
    fun GetAt(uIndex: UInt, ppRadioInstance: CPointer<*>?): Int = checkHresult(abiIRadioInstanceCollection_4(ptr, uIndex, ppRadioInstance))
    fun GetAt(uIndex: UInt, ppRadioInstance: CValuesRef<*>?): Int = memScoped { GetAt(uIndex, ppRadioInstance?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5791faeu, 0x5665u, 0x4e0cu, 0x95be5fde31644185uL)
    }
}

interface IRadioInstanceCollectionImpl {
    fun GetCount(pcInstance: COpaquePointer?): Int
    fun GetAt(uIndex: UInt, ppRadioInstance: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5791faeu, 0x5665u, 0x4e0cu, 0x95be5fde31644185uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5791faeu, 0x5665u, 0x4e0cu, 0x95be5fde31644185uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRadioInstanceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRadioInstanceCollectionImpl).GetAt(a0, a1) } },
            ))
        }
    }
}

private fun abiIWpdSerializer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWpdSerializer_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWpdSerializer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWpdSerializer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWpdSerializer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIPortableDeviceValuesFromBuffer(pBuffer: CPointer<*>?, dwInputBufferLength: UInt, ppParams: CPointer<*>?): Int = checkHresult(abiIWpdSerializer_3(ptr, pBuffer, dwInputBufferLength, ppParams))
    fun GetIPortableDeviceValuesFromBuffer(pBuffer: CValuesRef<*>?, dwInputBufferLength: UInt, ppParams: CValuesRef<*>?): Int = memScoped { GetIPortableDeviceValuesFromBuffer(pBuffer?.getPointer(this), dwInputBufferLength, ppParams?.getPointer(this)) }
    fun WriteIPortableDeviceValuesToBuffer(dwOutputBufferLength: UInt, pResults: CPointer<*>?, pBuffer: CPointer<*>?, pdwBytesWritten: CPointer<*>?): Int = checkHresult(abiIWpdSerializer_4(ptr, dwOutputBufferLength, pResults, pBuffer, pdwBytesWritten))
    fun WriteIPortableDeviceValuesToBuffer(dwOutputBufferLength: UInt, pResults: CValuesRef<*>?, pBuffer: CValuesRef<*>?, pdwBytesWritten: CValuesRef<*>?): Int = memScoped { WriteIPortableDeviceValuesToBuffer(dwOutputBufferLength, pResults?.getPointer(this), pBuffer?.getPointer(this), pdwBytesWritten?.getPointer(this)) }
    fun GetBufferFromIPortableDeviceValues(pSource: CPointer<*>?, ppBuffer: CPointer<*>?, pdwBufferSize: CPointer<*>?): Int = checkHresult(abiIWpdSerializer_5(ptr, pSource, ppBuffer, pdwBufferSize))
    fun GetBufferFromIPortableDeviceValues(pSource: CValuesRef<*>?, ppBuffer: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?): Int = memScoped { GetBufferFromIPortableDeviceValues(pSource?.getPointer(this), ppBuffer?.getPointer(this), pdwBufferSize?.getPointer(this)) }
    fun GetSerializedSize(pSource: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIWpdSerializer_6(ptr, pSource, pdwSize))
    fun GetSerializedSize(pSource: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetSerializedSize(pSource?.getPointer(this), pdwSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32f4002u, 0xbb27u, 0x45ffu, 0xaf4f06631c1e8daduL)
    }
}

interface IWpdSerializerImpl {
    fun GetIPortableDeviceValuesFromBuffer(pBuffer: COpaquePointer?, dwInputBufferLength: UInt, ppParams: COpaquePointer?): Int
    fun WriteIPortableDeviceValuesToBuffer(dwOutputBufferLength: UInt, pResults: COpaquePointer?, pBuffer: COpaquePointer?, pdwBytesWritten: COpaquePointer?): Int
    fun GetBufferFromIPortableDeviceValues(pSource: COpaquePointer?, ppBuffer: COpaquePointer?, pdwBufferSize: COpaquePointer?): Int
    fun GetSerializedSize(pSource: COpaquePointer?, pdwSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32f4002u, 0xbb27u, 0x45ffu, 0xaf4f06631c1e8daduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb32f4002u, 0xbb27u, 0x45ffu, 0xaf4f06631c1e8daduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWpdSerializerImpl).GetIPortableDeviceValuesFromBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWpdSerializerImpl).WriteIPortableDeviceValuesToBuffer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWpdSerializerImpl).GetBufferFromIPortableDeviceValues(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWpdSerializerImpl).GetSerializedSize(a0, a1) } },
            ))
        }
    }
}

val PortableDevice: CValue<GUID> get() = guidOf(0x728a21c5u, 0x3d9eu, 0x48d7u, 0x9810864848f0f404uL)

val PortableDeviceDispatchFactory: CValue<GUID> get() = guidOf(0x43232233u, 0x8338u, 0x4658u, 0xae010b4ae830b6b0uL)

val PortableDeviceFTM: CValue<GUID> get() = guidOf(0xf7c0039au, 0x4762u, 0x488au, 0xb4b3760ef9a1ba9buL)

val PortableDeviceKeyCollection: CValue<GUID> get() = guidOf(0xde2d022du, 0x2480u, 0x43beu, 0x97f0d1fa2cf98f4fuL)

val PortableDeviceManager: CValue<GUID> get() = guidOf(0xaf10cecu, 0x2ecdu, 0x4b92u, 0x958134f6ae0637f3uL)

val PortableDevicePropVariantCollection: CValue<GUID> get() = guidOf(0x8a99e2fu, 0x6d6du, 0x4b80u, 0xaf5abaf2bcbe4cb9uL)

val PortableDeviceService: CValue<GUID> get() = guidOf(0xef5db4c2u, 0x9312u, 0x422cu, 0x9152411cd9c4dd84uL)

val PortableDeviceServiceFTM: CValue<GUID> get() = guidOf(0x1649b154u, 0xc794u, 0x497au, 0x9b03f3f0121302f3uL)

val PortableDeviceValues: CValue<GUID> get() = guidOf(0xc15d503u, 0xd017u, 0x47ceu, 0x90167b3f978721ccuL)

val PortableDeviceValuesCollection: CValue<GUID> get() = guidOf(0x3882134du, 0x14cfu, 0x4220u, 0x9cb4435f86d83f60uL)

val PortableDeviceWebControl: CValue<GUID> get() = guidOf(0x186dd02cu, 0x2decu, 0x41b5u, 0xa7d4b59056fade51uL)

typealias SMS_MESSAGE_TYPES = Int

const val SMS_TEXT_MESSAGE: Int = 0

const val SMS_BINARY_MESSAGE: Int = 1

typealias SYSTEM_RADIO_STATE = Int

const val SRS_RADIO_ENABLED: Int = 0

const val SRS_RADIO_DISABLED: Int = 1

typealias WPD_BITRATE_TYPES = Int

const val WPD_BITRATE_TYPE_UNUSED: Int = 0

const val WPD_BITRATE_TYPE_DISCRETE: Int = 1

const val WPD_BITRATE_TYPE_VARIABLE: Int = 2

const val WPD_BITRATE_TYPE_FREE: Int = 3

typealias WPD_CAPTURE_MODES = Int

const val WPD_CAPTURE_MODE_UNDEFINED: Int = 0

const val WPD_CAPTURE_MODE_NORMAL: Int = 1

const val WPD_CAPTURE_MODE_BURST: Int = 2

const val WPD_CAPTURE_MODE_TIMELAPSE: Int = 3

typealias WPD_COLOR_CORRECTED_STATUS_VALUES = Int

const val WPD_COLOR_CORRECTED_STATUS_NOT_CORRECTED: Int = 0

const val WPD_COLOR_CORRECTED_STATUS_CORRECTED: Int = 1

const val WPD_COLOR_CORRECTED_STATUS_SHOULD_NOT_BE_CORRECTED: Int = 2

class WPD_COMMAND_ACCESS_LOOKUP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val Command: platform.windows.PROPERTYKEY get() = memberAt(0L)
    var AccessType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val AccessProperty: platform.windows.PROPERTYKEY get() = memberAt(24L)
}

typealias WPD_COMMAND_ACCESS_TYPES = Int

const val WPD_COMMAND_ACCESS_READ: Int = 1

const val WPD_COMMAND_ACCESS_READWRITE: Int = 3

const val WPD_COMMAND_ACCESS_FROM_PROPERTY_WITH_STGM_ACCESS: Int = 4

const val WPD_COMMAND_ACCESS_FROM_PROPERTY_WITH_FILE_ACCESS: Int = 8

const val WPD_COMMAND_ACCESS_FROM_ATTRIBUTE_WITH_METHOD_ACCESS: Int = 16

typealias WPD_CROPPED_STATUS_VALUES = Int

const val WPD_CROPPED_STATUS_NOT_CROPPED: Int = 0

const val WPD_CROPPED_STATUS_CROPPED: Int = 1

const val WPD_CROPPED_STATUS_SHOULD_NOT_BE_CROPPED: Int = 2

typealias WPD_DEVICE_TRANSPORTS = Int

const val WPD_DEVICE_TRANSPORT_UNSPECIFIED: Int = 0

const val WPD_DEVICE_TRANSPORT_USB: Int = 1

const val WPD_DEVICE_TRANSPORT_IP: Int = 2

const val WPD_DEVICE_TRANSPORT_BLUETOOTH: Int = 3

typealias WPD_DEVICE_TYPES = Int

const val WPD_DEVICE_TYPE_GENERIC: Int = 0

const val WPD_DEVICE_TYPE_CAMERA: Int = 1

const val WPD_DEVICE_TYPE_MEDIA_PLAYER: Int = 2

const val WPD_DEVICE_TYPE_PHONE: Int = 3

const val WPD_DEVICE_TYPE_VIDEO: Int = 4

const val WPD_DEVICE_TYPE_PERSONAL_INFORMATION_MANAGER: Int = 5

const val WPD_DEVICE_TYPE_AUDIO_RECORDER: Int = 6

typealias WPD_EFFECT_MODES = Int

const val WPD_EFFECT_MODE_UNDEFINED: Int = 0

const val WPD_EFFECT_MODE_COLOR: Int = 1

const val WPD_EFFECT_MODE_BLACK_AND_WHITE: Int = 2

const val WPD_EFFECT_MODE_SEPIA: Int = 3

typealias WPD_EXPOSURE_METERING_MODES = Int

const val WPD_EXPOSURE_METERING_MODE_UNDEFINED: Int = 0

const val WPD_EXPOSURE_METERING_MODE_AVERAGE: Int = 1

const val WPD_EXPOSURE_METERING_MODE_CENTER_WEIGHTED_AVERAGE: Int = 2

const val WPD_EXPOSURE_METERING_MODE_MULTI_SPOT: Int = 3

const val WPD_EXPOSURE_METERING_MODE_CENTER_SPOT: Int = 4

typealias WPD_EXPOSURE_PROGRAM_MODES = Int

const val WPD_EXPOSURE_PROGRAM_MODE_UNDEFINED: Int = 0

const val WPD_EXPOSURE_PROGRAM_MODE_MANUAL: Int = 1

const val WPD_EXPOSURE_PROGRAM_MODE_AUTO: Int = 2

const val WPD_EXPOSURE_PROGRAM_MODE_APERTURE_PRIORITY: Int = 3

const val WPD_EXPOSURE_PROGRAM_MODE_SHUTTER_PRIORITY: Int = 4

const val WPD_EXPOSURE_PROGRAM_MODE_CREATIVE: Int = 5

const val WPD_EXPOSURE_PROGRAM_MODE_ACTION: Int = 6

const val WPD_EXPOSURE_PROGRAM_MODE_PORTRAIT: Int = 7

typealias WPD_FLASH_MODES = Int

const val WPD_FLASH_MODE_UNDEFINED: Int = 0

const val WPD_FLASH_MODE_AUTO: Int = 1

const val WPD_FLASH_MODE_OFF: Int = 2

const val WPD_FLASH_MODE_FILL: Int = 3

const val WPD_FLASH_MODE_RED_EYE_AUTO: Int = 4

const val WPD_FLASH_MODE_RED_EYE_FILL: Int = 5

const val WPD_FLASH_MODE_EXTERNAL_SYNC: Int = 6

typealias WPD_FOCUS_METERING_MODES = Int

const val WPD_FOCUS_METERING_MODE_UNDEFINED: Int = 0

const val WPD_FOCUS_METERING_MODE_CENTER_SPOT: Int = 1

const val WPD_FOCUS_METERING_MODE_MULTI_SPOT: Int = 2

typealias WPD_FOCUS_MODES = Int

const val WPD_FOCUS_UNDEFINED: Int = 0

const val WPD_FOCUS_MANUAL: Int = 1

const val WPD_FOCUS_AUTOMATIC: Int = 2

const val WPD_FOCUS_AUTOMATIC_MACRO: Int = 3

typealias WPD_META_GENRES = Int

const val WPD_META_GENRE_UNUSED: Int = 0

const val WPD_META_GENRE_GENERIC_MUSIC_AUDIO_FILE: Int = 1

const val WPD_META_GENRE_GENERIC_NON_MUSIC_AUDIO_FILE: Int = 17

const val WPD_META_GENRE_SPOKEN_WORD_AUDIO_BOOK_FILES: Int = 18

const val WPD_META_GENRE_SPOKEN_WORD_FILES_NON_AUDIO_BOOK: Int = 19

const val WPD_META_GENRE_SPOKEN_WORD_NEWS: Int = 20

const val WPD_META_GENRE_SPOKEN_WORD_TALK_SHOWS: Int = 21

const val WPD_META_GENRE_GENERIC_VIDEO_FILE: Int = 33

const val WPD_META_GENRE_NEWS_VIDEO_FILE: Int = 34

const val WPD_META_GENRE_MUSIC_VIDEO_FILE: Int = 35

const val WPD_META_GENRE_HOME_VIDEO_FILE: Int = 36

const val WPD_META_GENRE_FEATURE_FILM_VIDEO_FILE: Int = 37

const val WPD_META_GENRE_TELEVISION_VIDEO_FILE: Int = 38

const val WPD_META_GENRE_TRAINING_EDUCATIONAL_VIDEO_FILE: Int = 39

const val WPD_META_GENRE_PHOTO_MONTAGE_VIDEO_FILE: Int = 40

const val WPD_META_GENRE_GENERIC_NON_AUDIO_NON_VIDEO: Int = 48

const val WPD_META_GENRE_AUDIO_PODCAST: Int = 64

const val WPD_META_GENRE_VIDEO_PODCAST: Int = 65

const val WPD_META_GENRE_MIXED_PODCAST: Int = 66

typealias WPD_OPERATION_STATES = Int

const val WPD_OPERATION_STATE_UNSPECIFIED: Int = 0

const val WPD_OPERATION_STATE_STARTED: Int = 1

const val WPD_OPERATION_STATE_RUNNING: Int = 2

const val WPD_OPERATION_STATE_PAUSED: Int = 3

const val WPD_OPERATION_STATE_CANCELLED: Int = 4

const val WPD_OPERATION_STATE_FINISHED: Int = 5

const val WPD_OPERATION_STATE_ABORTED: Int = 6

typealias WPD_PARAMETER_USAGE_TYPES = Int

const val WPD_PARAMETER_USAGE_RETURN: Int = 0

const val WPD_PARAMETER_USAGE_IN: Int = 1

const val WPD_PARAMETER_USAGE_OUT: Int = 2

const val WPD_PARAMETER_USAGE_INOUT: Int = 3

typealias WPD_POWER_SOURCES = Int

const val WPD_POWER_SOURCE_BATTERY: Int = 0

const val WPD_POWER_SOURCE_EXTERNAL: Int = 1

typealias WPD_RENDERING_INFORMATION_PROFILE_ENTRY_TYPES = Int

const val WPD_RENDERING_INFORMATION_PROFILE_ENTRY_TYPE_OBJECT: Int = 0

const val WPD_RENDERING_INFORMATION_PROFILE_ENTRY_TYPE_RESOURCE: Int = 1

typealias WPD_SECTION_DATA_UNITS_VALUES = Int

const val WPD_SECTION_DATA_UNITS_BYTES: Int = 0

const val WPD_SECTION_DATA_UNITS_MILLISECONDS: Int = 1

typealias WPD_SERVICE_INHERITANCE_TYPES = Int

const val WPD_SERVICE_INHERITANCE_IMPLEMENTATION: Int = 0

typealias WPD_SMS_ENCODING_TYPES = Int

const val SMS_ENCODING_7_BIT: Int = 0

const val SMS_ENCODING_8_BIT: Int = 1

const val SMS_ENCODING_UTF_16: Int = 2

typealias WPD_STORAGE_ACCESS_CAPABILITY_VALUES = Int

const val WPD_STORAGE_ACCESS_CAPABILITY_READWRITE: Int = 0

const val WPD_STORAGE_ACCESS_CAPABILITY_READ_ONLY_WITHOUT_OBJECT_DELETION: Int = 1

const val WPD_STORAGE_ACCESS_CAPABILITY_READ_ONLY_WITH_OBJECT_DELETION: Int = 2

typealias WPD_STORAGE_TYPE_VALUES = Int

const val WPD_STORAGE_TYPE_UNDEFINED: Int = 0

const val WPD_STORAGE_TYPE_FIXED_ROM: Int = 1

const val WPD_STORAGE_TYPE_REMOVABLE_ROM: Int = 2

const val WPD_STORAGE_TYPE_FIXED_RAM: Int = 3

const val WPD_STORAGE_TYPE_REMOVABLE_RAM: Int = 4

typealias WPD_STREAM_UNITS = Int

const val WPD_STREAM_UNITS_BYTES: Int = 0

const val WPD_STREAM_UNITS_FRAMES: Int = 1

const val WPD_STREAM_UNITS_ROWS: Int = 2

const val WPD_STREAM_UNITS_MILLISECONDS: Int = 4

const val WPD_STREAM_UNITS_MICROSECONDS: Int = 8

typealias WPD_VIDEO_SCAN_TYPES = Int

const val WPD_VIDEO_SCAN_TYPE_UNUSED: Int = 0

const val WPD_VIDEO_SCAN_TYPE_PROGRESSIVE: Int = 1

const val WPD_VIDEO_SCAN_TYPE_FIELD_INTERLEAVED_UPPER_FIRST: Int = 2

const val WPD_VIDEO_SCAN_TYPE_FIELD_INTERLEAVED_LOWER_FIRST: Int = 3

const val WPD_VIDEO_SCAN_TYPE_FIELD_SINGLE_UPPER_FIRST: Int = 4

const val WPD_VIDEO_SCAN_TYPE_FIELD_SINGLE_LOWER_FIRST: Int = 5

const val WPD_VIDEO_SCAN_TYPE_MIXED_INTERLACE: Int = 6

const val WPD_VIDEO_SCAN_TYPE_MIXED_INTERLACE_AND_PROGRESSIVE: Int = 7

typealias WPD_WHITE_BALANCE_SETTINGS = Int

const val WPD_WHITE_BALANCE_UNDEFINED: Int = 0

const val WPD_WHITE_BALANCE_MANUAL: Int = 1

const val WPD_WHITE_BALANCE_AUTOMATIC: Int = 2

const val WPD_WHITE_BALANCE_ONE_PUSH_AUTOMATIC: Int = 3

const val WPD_WHITE_BALANCE_DAYLIGHT: Int = 4

const val WPD_WHITE_BALANCE_FLORESCENT: Int = 5

const val WPD_WHITE_BALANCE_TUNGSTEN: Int = 6

const val WPD_WHITE_BALANCE_FLASH: Int = 7

typealias WpdAttributeForm = Int

const val WPD_PROPERTY_ATTRIBUTE_FORM_UNSPECIFIED: Int = 0

const val WPD_PROPERTY_ATTRIBUTE_FORM_RANGE: Int = 1

const val WPD_PROPERTY_ATTRIBUTE_FORM_ENUMERATION: Int = 2

const val WPD_PROPERTY_ATTRIBUTE_FORM_REGULAR_EXPRESSION: Int = 3

const val WPD_PROPERTY_ATTRIBUTE_FORM_OBJECT_IDENTIFIER: Int = 4

typealias WpdParameterAttributeForm = Int

const val WPD_PARAMETER_ATTRIBUTE_FORM_UNSPECIFIED: Int = 0

const val WPD_PARAMETER_ATTRIBUTE_FORM_RANGE: Int = 1

const val WPD_PARAMETER_ATTRIBUTE_FORM_ENUMERATION: Int = 2

const val WPD_PARAMETER_ATTRIBUTE_FORM_REGULAR_EXPRESSION: Int = 3

const val WPD_PARAMETER_ATTRIBUTE_FORM_OBJECT_IDENTIFIER: Int = 4

val WpdSerializer: CValue<GUID> get() = guidOf(0xb91a74bu, 0xad7cu, 0x4a9du, 0xb56329eef9167172uL)

