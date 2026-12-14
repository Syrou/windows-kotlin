@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.enhancedstorage

import kotlinx.cinterop.*
import windows.runtime.*

class ACT_AUTHORIZATION_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias ACT_AUTHORIZATION_STATE_VALUE = Int

const val ACT_UNAUTHORIZED: Int = 0

const val ACT_AUTHORIZED: Int = 1

val GUID_DEVINTERFACE_ENHANCED_STORAGE_SILO: CValue<GUID> get() = guidOf(0x3897f6a4u, 0xfd35u, 0x4bc8u, 0xa0b75dbba36adafauL)

val WPD_CATEGORY_ENHANCED_STORAGE: CValue<GUID> get() = guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL)

val ENHANCED_STORAGE_COMMAND_SILO_IS_AUTHENTICATION_SILO: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val ENHANCED_STORAGE_COMMAND_SILO_GET_AUTHENTICATION_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val ENHANCED_STORAGE_COMMAND_SILO_ENUMERATE_SILOS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val ENHANCED_STORAGE_COMMAND_CERT_HOST_CERTIFICATE_AUTHENTICATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val ENHANCED_STORAGE_COMMAND_CERT_DEVICE_CERTIFICATE_AUTHENTICATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x66u
}

val ENHANCED_STORAGE_COMMAND_CERT_ADMIN_CERTIFICATE_AUTHENTICATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val ENHANCED_STORAGE_COMMAND_CERT_INITIALIZE_TO_MANUFACTURER_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val ENHANCED_STORAGE_COMMAND_CERT_GET_CERTIFICATE_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x69u
}

val ENHANCED_STORAGE_COMMAND_CERT_GET_CERTIFICATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6au
}

val ENHANCED_STORAGE_COMMAND_CERT_SET_CERTIFICATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6bu
}

val ENHANCED_STORAGE_COMMAND_CERT_CREATE_CERTIFICATE_REQUEST: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6cu
}

val ENHANCED_STORAGE_COMMAND_CERT_UNAUTHENTICATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6eu
}

val ENHANCED_STORAGE_COMMAND_CERT_GET_SILO_CAPABILITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6fu
}

val ENHANCED_STORAGE_COMMAND_CERT_GET_SILO_CAPABILITIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x70u
}

val ENHANCED_STORAGE_COMMAND_CERT_GET_ACT_FRIENDLY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x71u
}

val ENHANCED_STORAGE_COMMAND_CERT_GET_SILO_GUID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x72u
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_AUTHORIZE_ACT_ACCESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xcbu
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_UNAUTHORIZE_ACT_ACCESS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xccu
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_QUERY_INFORMATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xcdu
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_CONFIG_ADMINISTRATOR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xceu
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_CREATE_USER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xcfu
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_DELETE_USER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xd0u
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_CHANGE_PASSWORD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xd1u
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_INITIALIZE_USER_PASSWORD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xd2u
}

val ENHANCED_STORAGE_COMMAND_PASSWORD_START_INITIALIZE_TO_MANUFACTURER_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xd3u
}

val ENHANCED_STORAGE_PROPERTY_AUTHENTICATION_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x3eeu
}

const val ENHANCED_STORAGE_AUTHN_STATE_UNKNOWN: UInt = 0x0u

const val ENHANCED_STORAGE_AUTHN_STATE_NO_AUTHENTICATION_REQUIRED: UInt = 0x1u

const val ENHANCED_STORAGE_AUTHN_STATE_NOT_AUTHENTICATED: UInt = 0x2u

const val ENHANCED_STORAGE_AUTHN_STATE_AUTHENTICATED: UInt = 0x3u

const val ENHANCED_STORAGE_AUTHN_STATE_AUTHENTICATION_DENIED: UInt = 0x80000001u

const val ENHANCED_STORAGE_AUTHN_STATE_DEVICE_ERROR: UInt = 0x80000002u

val ENHANCED_STORAGE_PROPERTY_IS_AUTHENTICATION_SILO: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x3f1u
}

val ENHANCED_STORAGE_PROPERTY_TEMPORARY_UNAUTHENTICATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x3f2u
}

val ENHANCED_STORAGE_PROPERTY_MAX_AUTH_FAILURES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d1u
}

val ENHANCED_STORAGE_PROPERTY_PASSWORD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d4u
}

val ENHANCED_STORAGE_PROPERTY_OLD_PASSWORD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d5u
}

val ENHANCED_STORAGE_PROPERTY_PASSWORD_INDICATOR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d6u
}

val ENHANCED_STORAGE_PROPERTY_NEW_PASSWORD_INDICATOR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d7u
}

val ENHANCED_STORAGE_PROPERTY_NEW_PASSWORD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d8u
}

val ENHANCED_STORAGE_PROPERTY_USER_HINT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7d9u
}

val ENHANCED_STORAGE_PROPERTY_USER_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7dau
}

val ENHANCED_STORAGE_PROPERTY_ADMIN_HINT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7dbu
}

val ENHANCED_STORAGE_PROPERTY_SILO_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7dcu
}

val ENHANCED_STORAGE_PROPERTY_SILO_FRIENDLYNAME_SPECIFIED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7ddu
}

val ENHANCED_STORAGE_PROPERTY_PASSWORD_SILO_INFO: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7deu
}

val ENHANCED_STORAGE_PROPERTY_SECURITY_IDENTIFIER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7dfu
}

val ENHANCED_STORAGE_PROPERTY_QUERY_SILO_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7e0u
}

val ENHANCED_STORAGE_PROPERTY_QUERY_SILO_RESULTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0x7e1u
}

val ENHANCED_STORAGE_PROPERTY_MAX_CERTIFICATE_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbb9u
}

val ENHANCED_STORAGE_PROPERTY_STORED_CERTIFICATE_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbbau
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_INDEX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbbbu
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbbcu
}

const val CERT_TYPE_EMPTY: UInt = 0x0u

const val CERT_TYPE_ASCm: UInt = 0x1u

const val CERT_TYPE_PCp: UInt = 0x2u

const val CERT_TYPE_ASCh: UInt = 0x3u

const val CERT_TYPE_HCh: UInt = 0x4u

const val CERT_TYPE_SIGNER: UInt = 0x6u

val ENHANCED_STORAGE_PROPERTY_VALIDATION_POLICY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbbdu
}

const val CERT_VALIDATION_POLICY_RESERVED: UInt = 0x0u

const val CERT_VALIDATION_POLICY_NONE: UInt = 0x1u

const val CERT_VALIDATION_POLICY_BASIC: UInt = 0x2u

const val CERT_VALIDATION_POLICY_EXTENDED: UInt = 0x3u

val ENHANCED_STORAGE_PROPERTY_NEXT_CERTIFICATE_INDEX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbbeu
}

val ENHANCED_STORAGE_PROPERTY_NEXT_CERTIFICATE_OF_TYPE_INDEX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbbfu
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_LENGTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc0u
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc1u
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_REQUEST: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc2u
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_CAPABILITY_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc3u
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_SILO_CAPABILITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc4u
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_SILO_CAPABILITIES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc5u
}

const val CERT_CAPABILITY_HASH_ALG: UInt = 0x1u

const val CERT_CAPABILITY_ASYMMETRIC_KEY_CRYPTOGRAPHY: UInt = 0x2u

const val CERT_CAPABILITY_SIGNATURE_ALG: UInt = 0x3u

const val CERT_CAPABILITY_CERTIFICATE_SUPPORT: UInt = 0x4u

const val CERT_CAPABILITY_OPTIONAL_FEATURES: UInt = 0x5u

const val CERT_MAX_CAPABILITY: UInt = 0xffu

const val CERT_RSA_1024_OID: String = "1.2.840.113549.1.1.1,1024"

const val CERT_RSA_2048_OID: String = "1.2.840.113549.1.1.1,2048"

const val CERT_RSA_3072_OID: String = "1.2.840.113549.1.1.1,3072"

const val CERT_RSASSA_PSS_SHA1_OID: String = "1.2.840.113549.1.1.10,1.3.14.3.2.26"

const val CERT_RSASSA_PSS_SHA256_OID: String = "1.2.840.113549.1.1.10,2.16.840.1.101.3.4.2.1"

const val CERT_RSASSA_PSS_SHA384_OID: String = "1.2.840.113549.1.1.10,2.16.840.1.101.3.4.2.2"

const val CERT_RSASSA_PSS_SHA512_OID: String = "1.2.840.113549.1.1.10,2.16.840.1.101.3.4.2.3"

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_ACT_FRIENDLY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc6u
}

val ENHANCED_STORAGE_PROPERTY_CERTIFICATE_SILO_GUID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc7u
}

val ENHANCED_STORAGE_PROPERTY_SIGNER_CERTIFICATE_INDEX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xbc8u
}

val ENHANCED_STORAGE_CAPABILITY_HASH_ALGS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xfa1u
}

val ENHANCED_STORAGE_CAPABILITY_ASYMMETRIC_KEY_CRYPTOGRAPHY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xfa2u
}

val ENHANCED_STORAGE_CAPABILITY_SIGNING_ALGS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xfa3u
}

val ENHANCED_STORAGE_CAPABILITY_RENDER_USER_DATA_UNUSABLE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xfa4u
}

val ENHANCED_STORAGE_CAPABILITY_CERTIFICATE_EXTENSION_PARSING: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91248166u, 0xb832u, 0x4ad4u, 0xbaa47ca0b6b2798cuL).place(fmtid.ptr.reinterpret())
    pid = 0xfa5u
}

val PKEY_Address_Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc07b4199u, 0xe1dfu, 0x4493u, 0xb1e1de5946fb58f8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Address_CountryCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc07b4199u, 0xe1dfu, 0x4493u, 0xb1e1de5946fb58f8uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Address_Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc07b4199u, 0xe1dfu, 0x4493u, 0xb1e1de5946fb58f8uL).place(fmtid.ptr.reinterpret())
    pid = 0x66u
}

val PKEY_Address_RegionCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc07b4199u, 0xe1dfu, 0x4493u, 0xb1e1de5946fb58f8uL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val PKEY_Address_Town: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc07b4199u, 0xe1dfu, 0x4493u, 0xb1e1de5946fb58f8uL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val PKEY_Audio_ChannelCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

const val AUDIO_CHANNELCOUNT_MONO: UInt = 0x1u

const val AUDIO_CHANNELCOUNT_STEREO: UInt = 0x2u

val PKEY_Audio_Compression: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Audio_EncodingBitrate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Audio_Format: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Audio_IsVariableBitRate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6822feeu, 0x8c17u, 0x4d62u, 0x823c8e9cfcbd1d5cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Audio_PeakValue: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2579e5d0u, 0x1116u, 0x4084u, 0xbd9a9b4f7cb4df5euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Audio_SampleRate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Audio_SampleSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Audio_StreamName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Audio_StreamNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Calendar_Duration: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x293ca35au, 0x9aau, 0x4dd2u, 0xb1801fe245728a52uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_IsOnline: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbfee9149u, 0xe3e2u, 0x49a7u, 0xa862c05988145cecuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_IsRecurring: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x315b9c8du, 0x80a9u, 0x4ef9u, 0xae168e746da51d70uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_Location: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf6272d18u, 0xceccu, 0x40b1u, 0xb26a3911717aa7bduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_OptionalAttendeeAddresses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd55bae5au, 0x3892u, 0x417au, 0xa649c6ac5aaaeab3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_OptionalAttendeeNames: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9429607u, 0x582du, 0x437fu, 0x84c3de93a2b24c3cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_OrganizerAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x744c8242u, 0x4df5u, 0x456cu, 0xab9e014efb9021e3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_OrganizerName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaaa660f9u, 0x9865u, 0x458eu, 0xb48401bc7fe3973euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_ReminderTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x72fc5ba4u, 0x24f9u, 0x4011u, 0x9f3fadd27afad818uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_RequiredAttendeeAddresses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xba7d6c3u, 0x568du, 0x4159u, 0xab91781a91fb71e5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_RequiredAttendeeNames: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb33af30bu, 0xf552u, 0x4584u, 0x936ccb93e5cda29fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_Resources: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf58a38u, 0xc54bu, 0x4c40u, 0x869697235980eae1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_ResponseStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x188c1f91u, 0x3c40u, 0x4132u, 0x9ec5d8b03b72a8a2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_ShowTimeAs: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5bf396d4u, 0x5eb2u, 0x466fu, 0xbde92fb3f2361d6euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Calendar_ShowTimeAsText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x53da57cfu, 0x62c0u, 0x45c4u, 0x81de7610bcefd7f5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_AccountName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Communication_DateItemExpires: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x428040acu, 0xa177u, 0x4c8au, 0x9760f6f761227f9auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_Direction: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8e531030u, 0xb960u, 0x4346u, 0xae0d66bc9a86fb94uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_FollowupIconIndex: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x83a6347eu, 0x6fe4u, 0x4f40u, 0xba9cc4865240d1f4uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_HeaderItem: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9c34f84u, 0x2241u, 0x4401u, 0xb607bd20ed75ae7fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_PolicyTag: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xec0b4191u, 0xab0bu, 0x4c66u, 0x90b6c6637cdebbabuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_SecurityFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8619a4b6u, 0x9f4du, 0x4429u, 0x8c0fb996ca59e335uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_Suffix: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x807b653au, 0x9e91u, 0x43efu, 0x8f9711ce04ee20c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_TaskStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbe1a72c6u, 0x9a1du, 0x46b7u, 0xafe7afaf8cef4999uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Communication_TaskStatusText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa6744477u, 0xc237u, 0x475bu, 0xa07554f34498292auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Computer_DecoratedFreeSpace: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b35u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Contact_AccountPictureDynamicVideo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb8bb018u, 0x2725u, 0x4b44u, 0x92ba7933aeb2dde7uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Contact_AccountPictureLarge: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb8bb018u, 0x2725u, 0x4b44u, 0x92ba7933aeb2dde7uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Contact_AccountPictureSmall: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb8bb018u, 0x2725u, 0x4b44u, 0x92ba7933aeb2dde7uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Contact_Anniversary: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9ad5badbu, 0xcea7u, 0x4470u, 0xa03db84e51b9949euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_AssistantName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcd102c9cu, 0x5540u, 0x4a88u, 0xa6f664e4981c8cd1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_AssistantTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9a93244du, 0xa7adu, 0x4ff8u, 0x9b9945ee4cc09af6uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Birthday: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2fu
}

val PKEY_Contact_BusinessAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x730fb6ddu, 0xcf7cu, 0x426bu, 0xa03fbd166cc9ee24uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessAddress1Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x77u
}

val PKEY_Contact_BusinessAddress1Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x75u
}

val PKEY_Contact_BusinessAddress1PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x78u
}

val PKEY_Contact_BusinessAddress1Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x76u
}

val PKEY_Contact_BusinessAddress1Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x74u
}

val PKEY_Contact_BusinessAddress2Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x7cu
}

val PKEY_Contact_BusinessAddress2Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x7au
}

val PKEY_Contact_BusinessAddress2PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x7du
}

val PKEY_Contact_BusinessAddress2Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x7bu
}

val PKEY_Contact_BusinessAddress2Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x79u
}

val PKEY_Contact_BusinessAddress3Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x81u
}

val PKEY_Contact_BusinessAddress3Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x7fu
}

val PKEY_Contact_BusinessAddress3PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x82u
}

val PKEY_Contact_BusinessAddress3Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x80u
}

val PKEY_Contact_BusinessAddress3Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x7eu
}

val PKEY_Contact_BusinessAddressCity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x402b5934u, 0xec5au, 0x48c3u, 0x93e685e86a2d934euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessAddressCountry: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb0b87314u, 0xfcf6u, 0x4febu, 0x8dffa50da6af561cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessAddressPostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe1d4a09eu, 0xd758u, 0x4cd1u, 0xb6ec34a8b5a73f80uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessAddressPostOfficeBox: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbc4e71ceu, 0x17f9u, 0x48d5u, 0xbee9021df0ea5409uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessAddressState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x446f787fu, 0x10c4u, 0x41cbu, 0xa6c44d0343551597uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessAddressStreet: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xddd1460fu, 0xc0bfu, 0x4553u, 0x8ce410433c908fb0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessEmailAddresses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf271c659u, 0x7e5eu, 0x471fu, 0xba257f77b286f836uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessFaxNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x91eff6f3u, 0x2e27u, 0x42cau, 0x933e7c999fbe310buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessHomePage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56310920u, 0x2491u, 0x4919u, 0x99ceeadb06fafdb2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_BusinessTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6a15e5a0u, 0xa1eu, 0x4cd7u, 0xbb8cd2f1b0c929bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_CallbackTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf53d1c3u, 0x49e0u, 0x4f7fu, 0x85675a821d8ac542uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_CarTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8fdc6deau, 0xb929u, 0x412bu, 0xba90397a257465feuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Children: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd4729704u, 0x8ef1u, 0x43efu, 0x90242bd381187fd5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_CompanyMainTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8589e481u, 0x6040u, 0x473du, 0xb1717fa89c2708eduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_ConnectedServiceDisplayName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x39b77f4fu, 0xa104u, 0x4863u, 0xb3952db2ad8f7bc1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_ConnectedServiceIdentities: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80f41eb8u, 0xafc4u, 0x4208u, 0xaa5fcce21a627281uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_ConnectedServiceName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb5c84c9eu, 0x5927u, 0x46b5u, 0xa3cc933c21b78469uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_ConnectedServiceSupportedActions: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa19fb7a9u, 0x24bu, 0x4371u, 0xa8bf4d29c3e4e9c9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_DataSuppliers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9660c283u, 0xfc3au, 0x4a08u, 0xa096eed3aac46da2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Department: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfc9f7306u, 0xff8fu, 0x4d49u, 0x9fb63ffe5c0951ecuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_DisplayBusinessPhoneNumbers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x364028dau, 0xd895u, 0x41feu, 0xa584302b1bb70a76uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_DisplayHomePhoneNumbers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5068bcdfu, 0xd697u, 0x4d85u, 0x8c531f1cdab01763uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_DisplayMobilePhoneNumbers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9cb0c358u, 0x9d7au, 0x46b1u, 0xb466dcc6f1a3d93duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_DisplayOtherPhoneNumbers: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3089873u, 0x8ee8u, 0x4191u, 0xbd60d31f72b7900buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_EmailAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf8fa7fa3u, 0xd12bu, 0x4785u, 0x8a4e691a94f7a3e7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_EmailAddress2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38965063u, 0xedc8u, 0x4268u, 0x8491b7723172cf29uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_EmailAddress3: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x644d37b4u, 0xe1b3u, 0x4badu, 0xb0997e7c04966acauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_EmailAddresses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84d8f337u, 0x981du, 0x44b3u, 0x9615c7596dba17e3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_EmailName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcc6f4f24u, 0x6083u, 0x4bd4u, 0x8754674d0de87ab8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_FileAsName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf1a24aa7u, 0x9ca7u, 0x40f6u, 0x89ec97def9ffe8dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_FirstName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14977844u, 0x6b49u, 0x4aadu, 0xa714a4513bf60460uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_FullName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x635e9051u, 0x50a5u, 0x4ba2u, 0xb9db4ed056c77296uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Gender: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3c8cee58u, 0xd4f0u, 0x4cf9u, 0xb7564e5d24447bcduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_GenderValue: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3c8cee58u, 0xd4f0u, 0x4cf9u, 0xb7564e5d24447bcduL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Contact_Hobbies: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5dc2253fu, 0x5e11u, 0x4adfu, 0x9cfe910dd01e3e70uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x98f98354u, 0x617au, 0x46b8u, 0x85605b1b64bf1f89uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeAddress1Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val PKEY_Contact_HomeAddress1Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x66u
}

val PKEY_Contact_HomeAddress1PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x69u
}

val PKEY_Contact_HomeAddress1Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val PKEY_Contact_HomeAddress1Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Contact_HomeAddress2Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x6du
}

val PKEY_Contact_HomeAddress2Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x6bu
}

val PKEY_Contact_HomeAddress2PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x6eu
}

val PKEY_Contact_HomeAddress2Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x6cu
}

val PKEY_Contact_HomeAddress2Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x6au
}

val PKEY_Contact_HomeAddress3Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x72u
}

val PKEY_Contact_HomeAddress3Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x70u
}

val PKEY_Contact_HomeAddress3PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x73u
}

val PKEY_Contact_HomeAddress3Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x71u
}

val PKEY_Contact_HomeAddress3Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x6fu
}

val PKEY_Contact_HomeAddressCity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x41u
}

val PKEY_Contact_HomeAddressCountry: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8a65aa1u, 0xf4c9u, 0x43ddu, 0x9ddfa33d8e7ead85uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeAddressPostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8afcc170u, 0x8a46u, 0x4b53u, 0x9eee90bae7151e62uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeAddressPostOfficeBox: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7b9f6399u, 0xa3fu, 0x4b12u, 0x89bd4adc51c918afuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeAddressState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc89a23d0u, 0x7d6du, 0x4eb8u, 0x87d4776a82d493e5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeAddressStreet: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xadef160u, 0xdb3fu, 0x4308u, 0x9a2106237b16fa2auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeEmailAddresses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56c90e9du, 0x9d46u, 0x4963u, 0x886f2e1cd9a694efuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeFaxNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x660e04d6u, 0x81abu, 0x4977u, 0xa09f82313113ab26uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_HomeTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_Contact_IMAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd68dbd8au, 0x3374u, 0x4b81u, 0x99723ec30682db3duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Initials: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf3d8f40du, 0x50cbu, 0x44a2u, 0x971840cb9119495duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_JA_CompanyNamePhonetic: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x897b3694u, 0xfe9eu, 0x43e6u, 0x8066260f590c0100uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Contact_JA_FirstNamePhonetic: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x897b3694u, 0xfe9eu, 0x43e6u, 0x8066260f590c0100uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Contact_JA_LastNamePhonetic: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x897b3694u, 0xfe9eu, 0x43e6u, 0x8066260f590c0100uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Contact_JobInfo1CompanyAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x78u
}

val PKEY_Contact_JobInfo1CompanyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x66u
}

val PKEY_Contact_JobInfo1Department: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6au
}

val PKEY_Contact_JobInfo1Manager: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x69u
}

val PKEY_Contact_JobInfo1OfficeLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val PKEY_Contact_JobInfo1Title: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val PKEY_Contact_JobInfo1YomiCompanyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Contact_JobInfo2CompanyAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x79u
}

val PKEY_Contact_JobInfo2CompanyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6cu
}

val PKEY_Contact_JobInfo2Department: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x71u
}

val PKEY_Contact_JobInfo2Manager: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x70u
}

val PKEY_Contact_JobInfo2OfficeLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6eu
}

val PKEY_Contact_JobInfo2Title: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6du
}

val PKEY_Contact_JobInfo2YomiCompanyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6bu
}

val PKEY_Contact_JobInfo3CompanyAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x7bu
}

val PKEY_Contact_JobInfo3CompanyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x73u
}

val PKEY_Contact_JobInfo3Department: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x77u
}

val PKEY_Contact_JobInfo3Manager: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x76u
}

val PKEY_Contact_JobInfo3OfficeLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x75u
}

val PKEY_Contact_JobInfo3Title: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x74u
}

val PKEY_Contact_JobInfo3YomiCompanyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x72u
}

val PKEY_Contact_JobTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Contact_Label: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x97b0ad89u, 0xdf49u, 0x49ccu, 0x834e660974fd755buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_LastName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8f367200u, 0xc270u, 0x457cu, 0xb1d4e07c5bcd90c7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_MailingAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc0ac206au, 0x827eu, 0x4650u, 0x95ae77e2bb74fcc9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_MiddleName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x47u
}

val PKEY_Contact_MobileTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val PKEY_Contact_NickName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x4au
}

val PKEY_Contact_OfficeLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Contact_OtherAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x508161fau, 0x313bu, 0x43d5u, 0x83a1c1accf68622cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherAddress1Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x86u
}

val PKEY_Contact_OtherAddress1Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x84u
}

val PKEY_Contact_OtherAddress1PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x87u
}

val PKEY_Contact_OtherAddress1Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x85u
}

val PKEY_Contact_OtherAddress1Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x83u
}

val PKEY_Contact_OtherAddress2Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x8bu
}

val PKEY_Contact_OtherAddress2Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x89u
}

val PKEY_Contact_OtherAddress2PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x8cu
}

val PKEY_Contact_OtherAddress2Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x8au
}

val PKEY_Contact_OtherAddress2Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x88u
}

val PKEY_Contact_OtherAddress3Country: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x90u
}

val PKEY_Contact_OtherAddress3Locality: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x8eu
}

val PKEY_Contact_OtherAddress3PostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x91u
}

val PKEY_Contact_OtherAddress3Region: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x8fu
}

val PKEY_Contact_OtherAddress3Street: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b6f596u, 0xd678u, 0x4bc1u, 0xb05f0203d27e8aa1uL).place(fmtid.ptr.reinterpret())
    pid = 0x8du
}

val PKEY_Contact_OtherAddressCity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6e682923u, 0x7f7bu, 0x4f0cu, 0xa337cfca296687bfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherAddressCountry: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8f167568u, 0xaaeu, 0x4322u, 0x8ed96055b7b0e398uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherAddressPostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95c656c1u, 0x2abfu, 0x4148u, 0x9ed39ec602e3b7cduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherAddressPostOfficeBox: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8b26ea41u, 0x58fu, 0x43f6u, 0xaecc4035681ce977uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherAddressState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x71b377d6u, 0xe570u, 0x425fu, 0xa170809fae73e54euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherAddressStreet: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xff962609u, 0xb7d6u, 0x4999u, 0x862d95180d529aeauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_OtherEmailAddresses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x11d6336bu, 0x38c4u, 0x4ec9u, 0x84d6eb38d0b150afuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PagerTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd6304e01u, 0xf8f5u, 0x4f45u, 0x8b15d024a6296789uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PersonalTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x45u
}

val PKEY_Contact_PhoneNumbersCanonical: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd042d2a1u, 0x927eu, 0x40b5u, 0xa5036edbd42a517euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Prefix: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x4bu
}

val PKEY_Contact_PrimaryAddressCity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc8ea94f0u, 0xa9e3u, 0x4969u, 0xa94b9c62a95324e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PrimaryAddressCountry: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe53d799du, 0xf3fu, 0x466eu, 0xb2ff74634a3cb7a4uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PrimaryAddressPostalCode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x18bbd425u, 0xecfdu, 0x46efu, 0xb6127b4a6034eda0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PrimaryAddressPostOfficeBox: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xde5ef3c7u, 0x46e1u, 0x484eu, 0x999962c5308394c1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PrimaryAddressState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf1176dfeu, 0x7138u, 0x4640u, 0x8b4cae375dc70a6duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PrimaryAddressStreet: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x63c25b20u, 0x96beu, 0x488fu, 0x8788c09c407ad812uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_PrimaryEmailAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x30u
}

val PKEY_Contact_PrimaryTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_Contact_Profession: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7268af55u, 0x1ce4u, 0x4f6eu, 0xa41fb6e4ef10e4a9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_SpouseName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9d2408b6u, 0x3167u, 0x422bu, 0x82b0f583b7a7cfe3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_Suffix: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x176dc63cu, 0x2688u, 0x4e89u, 0x8143a347800f25e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x49u
}

val PKEY_Contact_TelexNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc554493cu, 0xc1f7u, 0x40c1u, 0xa76cef8c0614003euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_TTYTDDTelephone: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaaf16bacu, 0x2b55u, 0x45e6u, 0x9f6d415eb94910dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Contact_WebPage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_Contact_Webpage2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x7cu
}

val PKEY_Contact_Webpage3: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf63dd8u, 0x22bdu, 0x4a5du, 0xba345cb0b9bdcb03uL).place(fmtid.ptr.reinterpret())
    pid = 0x7du
}

val PKEY_AcquisitionID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x65a98875u, 0x3c80u, 0x40abu, 0xabbcefdaf77dbee2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ApplicationDefinedProperties: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcdbfc167u, 0x337eu, 0x41d8u, 0xaf7c8c09205429c7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ApplicationName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_AppZoneIdentifier: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x502cfeabu, 0x47ebu, 0x459cu, 0xb960e6d8728f7701uL).place(fmtid.ptr.reinterpret())
    pid = 0x66u
}

val PKEY_Author: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_CachedFileUpdaterContentIdForConflictResolution: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x72u
}

val PKEY_CachedFileUpdaterContentIdForStream: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x71u
}

val PKEY_Capacity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b35u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Category: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Comment: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Company: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_ComputerName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_ContainedItems: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val PKEY_ContentId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x84u
}

val PKEY_ContentStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val PKEY_ContentType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_ContentUri: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x83u
}

val PKEY_Copyright: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_CreatorAppId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc2ea046eu, 0x33cu, 0x4e91u, 0xbd5bd4942f6bbe49uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_CreatorOpenWithUIOptions: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc2ea046eu, 0x33cu, 0x4e91u, 0xbd5bd4942f6bbe49uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

const val CREATOROPENWITHUIOPTION_HIDDEN: UInt = 0x0u

const val CREATOROPENWITHUIOPTION_VISIBLE: UInt = 0x1u

val PKEY_DataObjectFormat: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1e81a3f8u, 0xa30fu, 0x4247u, 0xb9ee1d0368a9425cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DateAccessed: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_DateAcquired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2cbaa8f5u, 0xd81fu, 0x47cau, 0xb17af8d822300131uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_DateArchived: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x43f8d7b7u, 0xa444u, 0x4f87u, 0x938352271c9b915cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_DateCompleted: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x72fab781u, 0xacdau, 0x43e5u, 0xb155b2434f85e678uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_DateCreated: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_DateImported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x4752u
}

val PKEY_DateModified: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_DefaultSaveLocationDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

const val ISDEFAULTSAVE_NONE: UInt = 0x0u

const val ISDEFAULTSAVE_OWNER: UInt = 0x1u

const val ISDEFAULTSAVE_NONOWNER: UInt = 0x2u

const val ISDEFAULTSAVE_BOTH: UInt = 0x3u

val PKEY_DueDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8472b5u, 0xe0afu, 0x4db2u, 0x8071c53fe76ae7ceuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_EndDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc75faa05u, 0x96fdu, 0x49e7u, 0x9cb49f601082d553uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ExpandoProperties: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6fa20de6u, 0xd11cu, 0x4d9du, 0xa15464317628c12duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_FileAllocationSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_FileAttributes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_FileCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_FileDescription: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcef7d53u, 0xfa64u, 0x11d1u, 0xa2030000f81fedeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_FileExtension: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4f10a3cu, 0x49e6u, 0x405du, 0x8288a23bd4eeaa6cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_FileFRN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_FileName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x41cf5ae0u, 0xf75au, 0x4806u, 0xbd8759c7d9248eb9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_FileOfflineAvailabilityStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val FILEOFFLINEAVAILABILITYSTATUS_NOTAVAILABLEOFFLINE: UInt = 0x0u

const val FILEOFFLINEAVAILABILITYSTATUS_PARTIAL: UInt = 0x1u

const val FILEOFFLINEAVAILABILITYSTATUS_COMPLETE: UInt = 0x2u

const val FILEOFFLINEAVAILABILITYSTATUS_COMPLETE_PINNED: UInt = 0x3u

const val FILEOFFLINEAVAILABILITYSTATUS_EXCLUDED: UInt = 0x4u

const val FILEOFFLINEAVAILABILITYSTATUS_FOLDER_EMPTY: UInt = 0x5u

val PKEY_FileOwner: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b34u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_FilePlaceholderStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_FileVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcef7d53u, 0xfa64u, 0x11d1u, 0xa2030000f81fedeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_FindData: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_FlagColor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x67df94deu, 0xca7u, 0x4d6fu, 0xb792053a3e4f03cfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_FlagColorText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x45eae747u, 0x8e2au, 0x40aeu, 0x8cbfca52aba6152auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_FlagStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

const val FLAGSTATUS_NOTFLAGGED: Int = 0

const val FLAGSTATUS_COMPLETED: Int = 1

const val FLAGSTATUS_FOLLOWUP: Int = 2

val PKEY_FlagStatusText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdc54fd2eu, 0x189du, 0x4871u, 0xaa0108c2f57a4abcuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_FolderKind: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_FolderNameDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_FreeSpace: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b35u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_FullText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1e3ee840u, 0xbc2bu, 0x476cu, 0x82372acd1a839b22uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_HighKeywords: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_Identity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa26f4afcu, 0x7346u, 0x4299u, 0xbe47eb1ae613139fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_Blob: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8c3b93a4u, 0xbaedu, 0x1a83u, 0x9a32102ee313f6ebuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_DisplayName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7d683fc9u, 0xd155u, 0x45a8u, 0xbb1f89d19bcb792fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_InternetSid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d6d5d49u, 0x265du, 0x4688u, 0x9f4e1fdd33e7cc83uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_IsMeIdentity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa4108708u, 0x9dfu, 0x4377u, 0x9dfc6d99986d5a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_KeyProviderContext: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa26f4afcu, 0x7346u, 0x4299u, 0xbe47eb1ae613139fuL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_Identity_KeyProviderName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa26f4afcu, 0x7346u, 0x4299u, 0xbe47eb1ae613139fuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Identity_LogonStatusString: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf18dedf3u, 0x337fu, 0x42c0u, 0x9e03cee08708a8c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_PrimaryEmailAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfcc16823u, 0xbaedu, 0x4f24u, 0x9b32a0982117f7fauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_PrimarySid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2b1b801eu, 0xc0c1u, 0x4987u, 0x9ec572fa89814787uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_ProviderData: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa8a74b92u, 0x361bu, 0x4e9au, 0xb7227c4a7330a312uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_ProviderID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x74a7de49u, 0xfa11u, 0x4d3du, 0xa006db7e08675916uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_QualifiedUserName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xda520e51u, 0xf4e9u, 0x4739u, 0xac8202e0a95c9030uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_UniqueID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe55fc3b0u, 0x2b60u, 0x4220u, 0x918eb21e8bf16016uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Identity_UserName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc4322503u, 0x78cau, 0x49c6u, 0x9acca68e2afd7b6buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IdentityProvider_Name: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb96eff7bu, 0x35cau, 0x4a35u, 0x860729e3a54c46eauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IdentityProvider_Picture: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2425166fu, 0x5642u, 0x4864u, 0x992f98fd98f294c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ImageParsingName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd7750ee0u, 0xc6a4u, 0x48ecu, 0xb53eb87b52e6d073uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Importance: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

const val IMPORTANCE_LOW_MIN: Int = 0

const val IMPORTANCE_LOW_SET: Int = 1

const val IMPORTANCE_LOW_MAX: Int = 1

const val IMPORTANCE_NORMAL_MIN: Int = 2

const val IMPORTANCE_NORMAL_SET: Int = 3

const val IMPORTANCE_NORMAL_MAX: Int = 4

const val IMPORTANCE_HIGH_MIN: Int = 5

const val IMPORTANCE_HIGH_SET: Int = 5

const val IMPORTANCE_HIGH_MAX: Int = 5

val PKEY_ImportanceText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa3b29791u, 0x7713u, 0x4e1du, 0xbb4017db85f01831uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IsAttachment: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23f425cu, 0x71a1u, 0x4fa8u, 0x922f678ea4a60408uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IsDefaultNonOwnerSaveLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_IsDefaultSaveLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_IsDeleted: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5cda5fc8u, 0x33eeu, 0x4ff3u, 0x9094ae7bd8868c4duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IsEncrypted: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x90e5e14eu, 0x648bu, 0x4826u, 0xb2aaacaf790e3513uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_IsFlagged: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5da84765u, 0xe3ffu, 0x4278u, 0x86b0a27967fbdd03uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IsFlaggedComplete: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa6f360d2u, 0x55f9u, 0x48deu, 0xb909620e090a647cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IsIncomplete: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x346c8bd1u, 0x2e6au, 0x4c45u, 0x89a461b78e8e700fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_IsLocationSupported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_IsPinnedToNameSpaceTree: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_IsRead: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_IsSearchOnlyItem: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_IsSendToTarget: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val PKEY_IsShared: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef884c5bu, 0x2bfeu, 0x41bbu, 0xaae576eedf4f9902uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemAuthors: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd0a04f0au, 0x462au, 0x48a4u, 0xbb2f3706e88dbd7duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemClassType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x48658adu, 0x2db8u, 0x41a4u, 0xbbb6ac1ef1207eb1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf7db74b4u, 0x4287u, 0x4103u, 0xafbaf1b13dcd75cfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemFolderNameDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_ItemFolderPathDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_ItemFolderPathDisplayNarrow: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdabd30edu, 0x43u, 0x4789u, 0xa7f8d013a4736622uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6b8da074u, 0x3b5cu, 0x43bcu, 0x886f0a2cdce00b6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemNameDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_ItemNameDisplayWithoutExtension: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_ItemNamePrefix: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd7313ff1u, 0xa77au, 0x401cu, 0x8c993dbdd68add36uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemNameSortOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_ItemParticipants: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd4d0aa16u, 0x9948u, 0x41a4u, 0xaa85d97ff9646993uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ItemPathDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_ItemPathDisplayNarrow: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_ItemSubType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val PKEY_ItemType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_ItemTypeText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_ItemUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Keywords: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Kind: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1e3ee840u, 0xbc2bu, 0x476cu, 0x82372acd1a839b22uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

const val KIND_CALENDAR: String = "calendar"

const val KIND_COMMUNICATION: String = "communication"

const val KIND_CONTACT: String = "contact"

const val KIND_DOCUMENT: String = "document"

const val KIND_EMAIL: String = "email"

const val KIND_FEED: String = "feed"

const val KIND_FOLDER: String = "folder"

const val KIND_GAME: String = "game"

const val KIND_INSTANTMESSAGE: String = "instantmessage"

const val KIND_JOURNAL: String = "journal"

const val KIND_LINK: String = "link"

const val KIND_MOVIE: String = "movie"

const val KIND_MUSIC: String = "music"

const val KIND_NOTE: String = "note"

const val KIND_PICTURE: String = "picture"

const val KIND_PLAYLIST: String = "playlist"

const val KIND_PROGRAM: String = "program"

const val KIND_RECORDEDTV: String = "recordedtv"

const val KIND_SEARCHFOLDER: String = "searchfolder"

const val KIND_TASK: String = "task"

const val KIND_VIDEO: String = "video"

const val KIND_WEBHISTORY: String = "webhistory"

const val KIND_UNKNOWN: String = "unknown"

val PKEY_KindText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf04bef95u, 0xc585u, 0x4197u, 0xa2b7df46fdc9ee6duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Language: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val PKEY_LastSyncError: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6bu
}

val PKEY_LastSyncWarning: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x80u
}

val PKEY_LastWriterPackageFamilyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x502cfeabu, 0x47ebu, 0x459cu, 0xb960e6d8728f7701uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_LowKeywords: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_MediumKeywords: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_MileageInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfdf84370u, 0x31au, 0x4addu, 0x9e910d775f1c6605uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_MIMEType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb63e350u, 0x9cccu, 0x11d0u, 0xbcdb00805fccce04uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Null: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x0u, 0x0u, 0x0u, 0x0uL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_OfflineAvailability: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa94688b6u, 0x7d9fu, 0x4570u, 0xa648e3dfc0ab2b3fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val OFFLINEAVAILABILITY_NOT_AVAILABLE: UInt = 0x0u

const val OFFLINEAVAILABILITY_AVAILABLE: UInt = 0x1u

const val OFFLINEAVAILABILITY_ALWAYS_AVAILABLE: UInt = 0x2u

val PKEY_OfflineStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d24888fu, 0x4718u, 0x4bdau, 0xafedea0fb4386cd8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val OFFLINESTATUS_ONLINE: UInt = 0x0u

const val OFFLINESTATUS_OFFLINE: UInt = 0x1u

const val OFFLINESTATUS_OFFLINE_FORCED: UInt = 0x2u

const val OFFLINESTATUS_OFFLINE_SLOW: UInt = 0x3u

const val OFFLINESTATUS_OFFLINE_ERROR: UInt = 0x4u

const val OFFLINESTATUS_OFFLINE_ITEM_VERSION_CONFLICT: UInt = 0x5u

const val OFFLINESTATUS_OFFLINE_SUSPENDED: UInt = 0x6u

val PKEY_OriginalFileName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcef7d53u, 0xfa64u, 0x11d1u, 0xa2030000f81fedeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_OwnerSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5d76b67fu, 0x9b3du, 0x44bbu, 0xb6ae25da4f638a67uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_ParentalRating: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_ParentalRatingReason: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10984e0au, 0xf9f2u, 0x4321u, 0xb7efbaf195af4319uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ParentalRatingsOrganization: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7fe0840u, 0x1344u, 0x46f0u, 0x8d3752ed712a4bf9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ParsingBindContext: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdfb9a04du, 0x362fu, 0x4ca3u, 0xb30b0254b17b5b84uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ParsingName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_ParsingPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val PKEY_PerceivedType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_PercentFull: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b35u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Priority: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9c1fcf74u, 0x2d97u, 0x41bau, 0xb4aecb2e3661a6e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_PriorityText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd98be98bu, 0xb86bu, 0x4095u, 0xbf529d23b2e0a752uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Project: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x39a7f922u, 0x477cu, 0x48deu, 0x8bc8b28441e342e3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ProviderItemID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf21d9941u, 0x81f0u, 0x471au, 0xadee4e74b49217eduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Rating: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

const val RATING_ONE_STAR_MIN: UInt = 0x1u

const val RATING_ONE_STAR_SET: UInt = 0x1u

const val RATING_ONE_STAR_MAX: UInt = 0xcu

const val RATING_TWO_STARS_MIN: UInt = 0xdu

const val RATING_TWO_STARS_SET: UInt = 0x19u

const val RATING_TWO_STARS_MAX: UInt = 0x25u

const val RATING_THREE_STARS_MIN: UInt = 0x26u

const val RATING_THREE_STARS_SET: UInt = 0x32u

const val RATING_THREE_STARS_MAX: UInt = 0x3eu

const val RATING_FOUR_STARS_MIN: UInt = 0x3fu

const val RATING_FOUR_STARS_SET: UInt = 0x4bu

const val RATING_FOUR_STARS_MAX: UInt = 0x57u

const val RATING_FIVE_STARS_MIN: UInt = 0x58u

const val RATING_FIVE_STARS_SET: UInt = 0x63u

const val RATING_FIVE_STARS_MAX: UInt = 0x63u

val PKEY_RatingText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x90197ca7u, 0xfd8fu, 0x4e8cu, 0x9da3b57e1e609295uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_RemoteConflictingFile: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x73u
}

val PKEY_Security_AllowedEnterpriseDataProtectionIdentities: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38d43380u, 0xd418u, 0x4830u, 0x84d546935a81c5c6uL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val PKEY_Security_EncryptionOwners: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5f5aff6au, 0x37e5u, 0x4780u, 0x97ea80c7565cf535uL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val PKEY_Security_EncryptionOwnersDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xde621b8fu, 0xe125u, 0x43a3u, 0xa32d5665446d632auL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_Sensitivity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf8d3f6acu, 0x4874u, 0x42cbu, 0xbe59ab454b30716auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_SensitivityText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd0c7f054u, 0x3f72u, 0x4725u, 0x8527129a577cb269uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_SFGAOFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_SharedWith: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef884c5bu, 0x2bfeu, 0x41bbu, 0xaae576eedf4f9902uL).place(fmtid.ptr.reinterpret())
    pid = 0xc8u
}

val PKEY_ShareUserRating: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_SharingStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef884c5bu, 0x2bfeu, 0x41bbu, 0xaae576eedf4f9902uL).place(fmtid.ptr.reinterpret())
    pid = 0x12cu
}

const val SHARINGSTATUS_NOTSHARED: UInt = 0x0u

const val SHARINGSTATUS_SHARED: UInt = 0x1u

const val SHARINGSTATUS_PRIVATE: UInt = 0x2u

val PKEY_Shell_OmitFromView: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xde35258cu, 0xc695u, 0x4cbcu, 0xb98238b0ad24ced0uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_SimpleRating: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa09f084eu, 0xad41u, 0x489fu, 0x8076aa5be3082bcauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Size: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_SoftwareUsed: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x131u
}

val PKEY_SourceItem: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x668cdfa5u, 0x7a1bu, 0x4323u, 0xae4be527393a1d81uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_SourcePackageFamilyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xffae9db7u, 0x1c8du, 0x43ffu, 0x818c84403aa3732duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_StartDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x48fd6ec8u, 0x8a12u, 0x4cdfu, 0xa03e4ec5a511eddeuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Status: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x214a1u, 0x0u, 0x0u, 0xc000000000000046uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_StorageProviderCallerVersionInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_StorageProviderCustomPrimaryIcon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

const val STORAGEPROVIDERCUSTOM_ICON_PHONE: UInt = 0x0u

val PKEY_StorageProviderError: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6du
}

val PKEY_StorageProviderFileChecksum: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_StorageProviderFileCreatedBy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_StorageProviderFileDateShared: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_StorageProviderFileFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_StorageProviderFileHasConflict: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_StorageProviderFileIdentifier: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_StorageProviderFileModifiedBy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_StorageProviderFileRemoteLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_StorageProviderFileRemoteUri: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x70u
}

val PKEY_StorageProviderFileSharedBy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_StorageProviderFileVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_StorageProviderFileVersionWaterline: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_StorageProviderFullyQualifiedId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x77u
}

val PKEY_StorageProviderId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6cu
}

val PKEY_StorageProviderShareStatuses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6fu
}

const val STORAGE_PROVIDER_SHARE_STATUS_PRIVATE: String = "Private"

const val STORAGE_PROVIDER_SHARE_STATUS_SHARED: String = "Shared"

const val STORAGE_PROVIDER_SHARE_STATUS_PUBLIC: String = "Public"

const val STORAGE_PROVIDER_SHARE_STATUS_GROUP: String = "Group"

const val STORAGE_PROVIDER_SHARE_STATUS_OWNER: String = "Owner"

val PKEY_StorageProviderSharingStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x75u
}

const val STORAGE_PROVIDER_SHARINGSTATUS_NOTSHARED: UInt = 0x0u

const val STORAGE_PROVIDER_SHARINGSTATUS_SHARED: UInt = 0x1u

const val STORAGE_PROVIDER_SHARINGSTATUS_PRIVATE: UInt = 0x2u

const val STORAGE_PROVIDER_SHARINGSTATUS_PUBLIC: UInt = 0x3u

const val STORAGE_PROVIDER_SHARINGSTATUS_SHARED_OWNED: UInt = 0x4u

const val STORAGE_PROVIDER_SHARINGSTATUS_SHARED_COOWNED: UInt = 0x5u

const val STORAGE_PROVIDER_SHARINGSTATUS_PUBLIC_OWNED: UInt = 0x6u

const val STORAGE_PROVIDER_SHARINGSTATUS_PUBLIC_COOWNED: UInt = 0x7u

val PKEY_StorageProviderStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6eu
}

val PKEY_StorageProviderUserAccountKind: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

const val STORAGEPROVIDERUSERACCOUNTKIND_UNKNOWN: UInt = 0x0u

const val STORAGEPROVIDERUSERACCOUNTKIND_CONSUMER: UInt = 0x1u

const val STORAGEPROVIDERUSERACCOUNTKIND_BUSINESS: UInt = 0x2u

val PKEY_StorageProviderUserId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb2f9b9d6u, 0xfec4u, 0x4dd5u, 0x94d78957488c807buL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Subject: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_SyncTransferStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val PKEY_Thumbnail: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_ThumbnailCacheId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x446d16b1u, 0x8dadu, 0x4870u, 0xa748402ea43d788cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_ThumbnailStream: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val PKEY_Title: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_TitleSortOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf0f7984du, 0x222eu, 0x4ad2u, 0x82ab1dd8ea40e57euL).place(fmtid.ptr.reinterpret())
    pid = 0x12cu
}

val PKEY_TotalFileSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Trademarks: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcef7d53u, 0xfa64u, 0x11d1u, 0xa2030000f81fedeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_TransferOrder: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6au
}

val PKEY_TransferPosition: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val PKEY_TransferSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfceff153u, 0xe839u, 0x4cf3u, 0xa9e7ea22832094b8uL).place(fmtid.ptr.reinterpret())
    pid = 0x69u
}

val PKEY_VolumeId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x446d16b1u, 0x8dadu, 0x4870u, 0xa748402ea43d788cuL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val PKEY_ZoneIdentifier: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x502cfeabu, 0x47ebu, 0x459cu, 0xb960e6d8728f7701uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Device_PrinterURL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb48f35au, 0xbe6eu, 0x4f17u, 0xb1083c4073d1669auL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_DeviceInterface_Bluetooth_DeviceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_DeviceInterface_Bluetooth_Flags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceInterface_Bluetooth_LastConnectedTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_DeviceInterface_Bluetooth_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DeviceInterface_Bluetooth_ModelNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_DeviceInterface_Bluetooth_ProductId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_DeviceInterface_Bluetooth_ProductVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_DeviceInterface_Bluetooth_ServiceGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceInterface_Bluetooth_VendorId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_DeviceInterface_Bluetooth_VendorIdSource: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_DeviceInterface_Hid_IsReadOnly: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcbf38310u, 0x4a17u, 0x4310u, 0xa1eb247f0b67593buL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DeviceInterface_Hid_ProductId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcbf38310u, 0x4a17u, 0x4310u, 0xa1eb247f0b67593buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_DeviceInterface_Hid_UsageId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcbf38310u, 0x4a17u, 0x4310u, 0xa1eb247f0b67593buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceInterface_Hid_UsagePage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcbf38310u, 0x4a17u, 0x4310u, 0xa1eb247f0b67593buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceInterface_Hid_VendorId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcbf38310u, 0x4a17u, 0x4310u, 0xa1eb247f0b67593buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_DeviceInterface_Hid_VersionNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcbf38310u, 0x4a17u, 0x4310u, 0xa1eb247f0b67593buL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_DeviceInterface_PrinterDriverDirectory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x847c66deu, 0xb8d6u, 0x4af9u, 0xabc36f4f926bc039uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_DeviceInterface_PrinterDriverName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafc47170u, 0x14f5u, 0x498cu, 0x8f30b0d19be449c6uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_DeviceInterface_PrinterEnumerationFlag: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa00742a1u, 0xcd8cu, 0x4b37u, 0x95ab70755587767auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceInterface_PrinterName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa7b84efu, 0xc27u, 0x463fu, 0x84ef06c5070001beuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_DeviceInterface_PrinterPortName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xeec7b761u, 0x6f94u, 0x41b1u, 0x949fc729720dd13cuL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_DeviceInterface_Proximity_SupportsNfc: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfb3842cdu, 0x9e2au, 0x4f83u, 0x8fcc4b0761139ae9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceInterface_Serial_PortName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4c6bf15cu, 0x4c03u, 0x4aacu, 0x91f564c0f852bcf4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DeviceInterface_Serial_UsbProductId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4c6bf15cu, 0x4c03u, 0x4aacu, 0x91f564c0f852bcf4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceInterface_Serial_UsbVendorId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4c6bf15cu, 0x4c03u, 0x4aacu, 0x91f564c0f852bcf4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DeviceInterface_WinUsb_DeviceInterfaceClasses: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95e127b5u, 0x79ccu, 0x4e83u, 0x9c9e8422187b3e0euL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_DeviceInterface_WinUsb_UsbClass: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95e127b5u, 0x79ccu, 0x4e83u, 0x9c9e8422187b3e0euL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_DeviceInterface_WinUsb_UsbProductId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95e127b5u, 0x79ccu, 0x4e83u, 0x9c9e8422187b3e0euL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DeviceInterface_WinUsb_UsbProtocol: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95e127b5u, 0x79ccu, 0x4e83u, 0x9c9e8422187b3e0euL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_DeviceInterface_WinUsb_UsbSubClass: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95e127b5u, 0x79ccu, 0x4e83u, 0x9c9e8422187b3e0euL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_DeviceInterface_WinUsb_UsbVendorId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95e127b5u, 0x79ccu, 0x4e83u, 0x9c9e8422187b3e0euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Aep_AepId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3b2ce006u, 0x5e61u, 0x4fdeu, 0xbab89b8aac9b26dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Major: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Minor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Audio: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Capturing: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Information: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_LimitedDiscovery: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Networking: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_ObjectXfer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Positioning: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Rendering: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_Aep_Bluetooth_Cod_Services_Telephony: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5fbd34cdu, 0x561au, 0x412eu, 0xba98478a6b0fef1duL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Devices_Aep_Bluetooth_LastSeenTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bd67d8bu, 0x8bebu, 0x48d5u, 0x87e06cda3428040auL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_Aep_Bluetooth_Le_AddressType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x995ef0b0u, 0x7eb3u, 0x4a8bu, 0xb9ce068bb3f4af69uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

const val BLUETOOTH_ADDRESS_TYPE_PUBLIC: UInt = 0x0u

const val BLUETOOTH_ADDRESS_TYPE_RANDOM: UInt = 0x1u

val PKEY_Devices_Aep_Bluetooth_Le_Appearance: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x995ef0b0u, 0x7eb3u, 0x4a8bu, 0xb9ce068bb3f4af69uL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val PKEY_Devices_Aep_Bluetooth_Le_Appearance_Category: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x995ef0b0u, 0x7eb3u, 0x4a8bu, 0xb9ce068bb3f4af69uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_Aep_Bluetooth_Le_Appearance_Subcategory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x995ef0b0u, 0x7eb3u, 0x4a8bu, 0xb9ce068bb3f4af69uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_Aep_Bluetooth_Le_IsCallControlClient: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x995ef0b0u, 0x7eb3u, 0x4a8bu, 0xb9ce068bb3f4af69uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_Aep_Bluetooth_Le_IsConnectable: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x995ef0b0u, 0x7eb3u, 0x4a8bu, 0xb9ce068bb3f4af69uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_Aep_CanPair: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe7c3fb29u, 0xcaa7u, 0x4f47u, 0x8c8bbe59b330d4c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Aep_Category: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_Devices_Aep_ContainerId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe7c3fb29u, 0xcaa7u, 0x4f47u, 0x8c8bbe59b330d4c5uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Aep_DeviceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_Aep_IsConnected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_Aep_IsPaired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Devices_Aep_IsPresent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_Aep_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_Aep_ModelId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_Aep_ModelName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Aep_PointOfService_ConnectionTypes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd4bf61b3u, 0x442eu, 0x4adau, 0x882dfa7b70c832d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_Aep_ProtocolId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3b2ce006u, 0x5e61u, 0x4fdeu, 0xbab89b8aac9b26dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_Aep_SignalStrength: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa35996abu, 0x11cfu, 0x4935u, 0x8b61a6761081ecdfuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_AepContainer_CanPair: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_AepContainer_Categories: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_AepContainer_Children: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AepContainer_ContainerId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_AepContainer_DialProtocol_InstalledApplications: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_AepContainer_IsPaired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_AepContainer_IsPresent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Devices_AepContainer_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_AepContainer_ModelIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_AepContainer_ModelName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_AepContainer_ProtocolIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbba1edeu, 0x7566u, 0x4f47u, 0x90ec25fc567ced2auL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Devices_AepContainer_SupportedUriSchemes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_AepContainer_SupportsAudio: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AepContainer_SupportsCapturing: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Devices_AepContainer_SupportsImages: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_AepContainer_SupportsInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Devices_AepContainer_SupportsLimitedDiscovery: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_AepContainer_SupportsNetworking: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_AepContainer_SupportsObjectTransfer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_AepContainer_SupportsPositioning: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_AepContainer_SupportsRendering: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_AepContainer_SupportsTelephony: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Devices_AepContainer_SupportsVideo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6af55d45u, 0x38dbu, 0x4495u, 0xacb0d4728a3b8314uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_AepService_AepId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9c141a9u, 0x1b4cu, 0x4f17u, 0xa9d1f298538cadb8uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_AepService_Bluetooth_CacheMode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9744311eu, 0x7951u, 0x4b2eu, 0xb6f0ecb293cac119uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

const val BLUETOOTH_CACHE_MODE_CACHED: UInt = 0x0u

const val BLUETOOTH_CACHED_MODE_UNCACHED: UInt = 0x1u

val PKEY_Devices_AepService_Bluetooth_ServiceGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa399aac7u, 0xc265u, 0x474eu, 0xb073ffce57721716uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AepService_Bluetooth_TargetDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9744311eu, 0x7951u, 0x4b2eu, 0xb6f0ecb293cac119uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_AepService_ContainerId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x71724756u, 0x3e74u, 0x4432u, 0x9b59e7b2f668a593uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_AepService_FriendlyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x71724756u, 0x3e74u, 0x4432u, 0x9b59e7b2f668a593uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AepService_IoT_ServiceInterfaces: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x79d94e82u, 0x4d79u, 0x45aau, 0x821a74858b4e4ca6uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AepService_ParentAepIsPaired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9c141a9u, 0x1b4cu, 0x4f17u, 0xa9d1f298538cadb8uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_AepService_ProtocolId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9c141a9u, 0x1b4cu, 0x4f17u, 0xa9d1f298538cadb8uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_AepService_ServiceClassId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x71724756u, 0x3e74u, 0x4432u, 0x9b59e7b2f668a593uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_AepService_ServiceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9c141a9u, 0x1b4cu, 0x4f17u, 0xa9d1f298538cadb8uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AppPackageFamilyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x51236583u, 0xc4au, 0x4fe8u, 0xb81f166aec13f510uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Devices_AudioDevice_Microphone_EqCoefficientsDb: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8943b373u, 0x388cu, 0x4395u, 0xb557bc6dbaffafdbuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_AudioDevice_Microphone_IsFarField: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8943b373u, 0x388cu, 0x4395u, 0xb557bc6dbaffafdbuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_AudioDevice_Microphone_SensitivityInDbfs: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8943b373u, 0x388cu, 0x4395u, 0xb557bc6dbaffafdbuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_AudioDevice_Microphone_SensitivityInDbfs2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8943b373u, 0x388cu, 0x4395u, 0xb557bc6dbaffafdbuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_AudioDevice_Microphone_SignalToNoiseRatioInDb: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8943b373u, 0x388cu, 0x4395u, 0xb557bc6dbaffafdbuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_AudioDevice_RawProcessingSupported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8943b373u, 0x388cu, 0x4395u, 0xb557bc6dbaffafdbuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_AudioDevice_SpeechProcessingSupported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfb1de864u, 0xe06du, 0x47f4u, 0x82a68a0aef44493cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_BatteryLife: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_BatteryPlusCharging: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val PKEY_Devices_BatteryPlusChargingText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_Devices_Category: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5bu
}

val PKEY_Devices_CategoryGroup: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5eu
}

val PKEY_Devices_CategoryIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5au
}

val PKEY_Devices_CategoryPlural: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x5cu
}

val PKEY_Devices_ChallengeAep: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x774315eu, 0xb714u, 0x48ecu, 0x8de88125c077ac11uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_ChargingState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Devices_Children: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_ClassGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_CompatibleIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_Connected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x37u
}

val PKEY_Devices_ContainerId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8c7ed206u, 0x3f8au, 0x4827u, 0xb3abae9e1faefc6cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_DefaultTooltip: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x880f70a2u, 0x6082u, 0x47acu, 0x8aaba739d1a300c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x99u
}

val PKEY_Devices_DeviceCapabilities: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_Devices_DeviceCharacteristics: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val PKEY_Devices_DeviceDescription1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x51u
}

val PKEY_Devices_DeviceDescription2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x52u
}

val PKEY_Devices_DeviceHasProblem: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_DeviceInstanceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x100u
}

val PKEY_Devices_DeviceManufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Devices_DevObjectType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x13673f42u, 0xa3d6u, 0x49f6u, 0xb4daae46e0c5237cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_DialProtocol_InstalledApplications: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6845cc72u, 0x1b71u, 0x48c3u, 0xaf86b09171a19b14uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_DiscoveryMethod: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x34u
}

val PKEY_Devices_Dnssd_Domain: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Dnssd_FullName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_Dnssd_HostName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_Dnssd_InstanceName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_Dnssd_NetworkAdapterId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Devices_Dnssd_PortNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_Dnssd_Priority: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_Dnssd_ServiceName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Dnssd_TextAttributes: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_Dnssd_Ttl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_Dnssd_Weight: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbf79c0abu, 0xbb74u, 0x4ceeu, 0xb070470b5ae202eauL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_FriendlyName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3000u
}

val PKEY_Devices_FunctionPaths: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd08dd4c0u, 0x3a9eu, 0x462eu, 0x82907b636b2576b9uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_GlyphIcon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x51236583u, 0xc4au, 0x4fe8u, 0xb81f166aec13f510uL).place(fmtid.ptr.reinterpret())
    pid = 0x7bu
}

val PKEY_Devices_HardwareIds: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Icon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x39u
}

val PKEY_Devices_InLocalMachineContainer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8c7ed206u, 0x3f8au, 0x4827u, 0xb3abae9e1faefc6cuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_InterfaceClassGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_InterfaceEnabled: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_InterfacePaths: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd08dd4c0u, 0x3a9eu, 0x462eu, 0x82907b636b2576b9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_IpAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x3009u
}

val PKEY_Devices_IsDefault: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x56u
}

val PKEY_Devices_IsNetworkConnected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x55u
}

val PKEY_Devices_IsShared: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x54u
}

val PKEY_Devices_IsSoftwareInstalling: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_LaunchDeviceStageFromExplorer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x4du
}

val PKEY_Devices_LocalMachine: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x46u
}

val PKEY_Devices_LocationPaths: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val PKEY_Devices_Manufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2000u
}

val PKEY_Devices_MetadataPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x47u
}

val PKEY_Devices_MicrophoneArray_Geometry: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa1829ea2u, 0x27ebu, 0x459eu, 0x935db2fad7b07762uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_MissedCalls: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_ModelId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_ModelName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2002u
}

val PKEY_Devices_ModelNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2003u
}

val PKEY_Devices_NetworkedTooltip: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x880f70a2u, 0x6082u, 0x47acu, 0x8aaba739d1a300c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x98u
}

val PKEY_Devices_NetworkName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_NetworkType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_NewPictures: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_Notification: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6704b0cu, 0xe830u, 0x4c81u, 0x917891e4e95a80a0uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Notifications_LowBattery: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc4c07f2bu, 0x8524u, 0x4e66u, 0xae3aa6235f103bebuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Notifications_MissedCall: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6614ef48u, 0x4efeu, 0x4424u, 0x9edac79f404edf3euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Notifications_NewMessage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2be9260au, 0x2012u, 0x4742u, 0xa555f41b638b7dcbuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Notifications_NewVoicemail: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x59569556u, 0xa08u, 0x4212u, 0x95b9fae2ad6413dbuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Notifications_StorageFull: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa0e00ee1u, 0xf0c7u, 0x4d41u, 0xb8e726a7bd8d38b0uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Notifications_StorageFullLinkText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa0e00ee1u, 0xf0c7u, 0x4d41u, 0xb8e726a7bd8d38b0uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_NotificationStore: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6704b0cu, 0xe830u, 0x4c81u, 0x917891e4e95a80a0uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_NotWorkingProperly: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x53u
}

val PKEY_Devices_Paired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr.reinterpret())
    pid = 0x38u
}

val PKEY_Devices_Panel_PanelGroup: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8dbc9c86u, 0x97a9u, 0x4bffu, 0x9bc6bfe95d3e6daduL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Panel_PanelId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8dbc9c86u, 0x97a9u, 0x4bffu, 0x9bc6bfe95d3e6daduL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Parent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_PhoneLineTransportDevice_Connected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaecf2fe8u, 0x1d00u, 0x4feeu, 0x8a6da70d719b772buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_PhysicalDeviceLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_PlaybackPositionPercent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3633de59u, 0x6825u, 0x4381u, 0xa49b9f6ba13a1471uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_PlaybackState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3633de59u, 0x6825u, 0x4381u, 0xa49b9f6ba13a1471uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

const val PLAYBACKSTATE_UNKNOWN: UInt = 0x0u

const val PLAYBACKSTATE_STOPPED: UInt = 0x1u

const val PLAYBACKSTATE_PLAYING: UInt = 0x2u

const val PLAYBACKSTATE_TRANSITIONING: UInt = 0x3u

const val PLAYBACKSTATE_PAUSED: UInt = 0x4u

const val PLAYBACKSTATE_RECORDINGPAUSED: UInt = 0x5u

const val PLAYBACKSTATE_RECORDING: UInt = 0x6u

const val PLAYBACKSTATE_NOMEDIA: UInt = 0x7u

val PKEY_Devices_PlaybackTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3633de59u, 0x6825u, 0x4381u, 0xa49b9f6ba13a1471uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Present: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_PresentationUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x2006u
}

val PKEY_Devices_PrimaryCategory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd08dd4c0u, 0x3a9eu, 0x462eu, 0x82907b636b2576b9uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_RemainingDuration: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3633de59u, 0x6825u, 0x4381u, 0xa49b9f6ba13a1471uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_RestrictedInterface: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_Roaming: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_SafeRemovalRequired: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xafd97640u, 0x86a3u, 0x4210u, 0xb67c289c41aabe55uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_SchematicName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_ServiceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4000u
}

val PKEY_Devices_ServiceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr.reinterpret())
    pid = 0x4001u
}

val PKEY_Devices_SharedTooltip: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x880f70a2u, 0x6082u, 0x47acu, 0x8aaba739d1a300c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x97u
}

val PKEY_Devices_SignalStrength: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_SmartCards_ReaderKind: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd6b5b883u, 0x18bdu, 0x4b4du, 0xb2ec9e38affeda82uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Status: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd08dd4c0u, 0x3a9eu, 0x462eu, 0x82907b636b2576b9uL).place(fmtid.ptr.reinterpret())
    pid = 0x103u
}

val PKEY_Devices_Status1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd08dd4c0u, 0x3a9eu, 0x462eu, 0x82907b636b2576b9uL).place(fmtid.ptr.reinterpret())
    pid = 0x101u
}

val PKEY_Devices_Status2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd08dd4c0u, 0x3a9eu, 0x462eu, 0x82907b636b2576b9uL).place(fmtid.ptr.reinterpret())
    pid = 0x102u
}

val PKEY_Devices_StorageCapacity: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_StorageFreeSpace: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Devices_StorageFreeSpacePercent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Devices_TextMessages: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_Voicemail: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49cd1f76u, 0x5626u, 0x4b17u, 0xa4e818b4aa1a2213uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_WiaDeviceType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6bdd1fc6u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_WiFi_InterfaceGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xef1167ebu, 0xcbfcu, 0x4341u, 0xa568a7c91a68982cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_WiFiAware_IsSupported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9d2e9e67u, 0x70d4u, 0x4d1au, 0xaefd113cf6a7dfcauL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_WiFiDirect_DeviceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Devices_WiFiDirect_GroupId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_WiFiDirect_InformationElements: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Devices_WiFiDirect_InterfaceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_WiFiDirect_InterfaceGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_WiFiDirect_IsConnected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_WiFiDirect_IsLegacyDevice: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_WiFiDirect_IsMiracastLcpSupported: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Devices_WiFiDirect_IsVisible: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_WiFiDirect_MiracastVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Devices_WiFiDirect_Services: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Devices_WiFiDirect_SupportedChannelList: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1506935du, 0xe3e7u, 0x450fu, 0x863782233ebe5f6euL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Devices_WiFiDirectServices_AdvertisementId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Devices_WiFiDirectServices_RequestServiceInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Devices_WiFiDirectServices_ServiceAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_WiFiDirectServices_ServiceConfigMethods: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Devices_WiFiDirectServices_ServiceInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Devices_WiFiDirectServices_ServiceName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x31b37743u, 0x7c5eu, 0x4005u, 0x93e6e953f92b82e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Devices_WinPhone8CameraFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb7b4d61cu, 0x5a64u, 0x4187u, 0xa52eb1539f359099uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Devices_Wwan_InterfaceGuid: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xff1167ebu, 0xcbfcu, 0x4341u, 0xa568a7c91a68982cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Storage_Portable: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d1ebee8u, 0x803u, 0x4774u, 0x9842b77db50265e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Storage_RemovableMedia: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d1ebee8u, 0x803u, 0x4774u, 0x9842b77db50265e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Storage_SystemCritical: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4d1ebee8u, 0x803u, 0x4774u, 0x9842b77db50265e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Document_ByteCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Document_CharacterCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Document_ClientID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x276d7bb0u, 0x5b34u, 0x4fb0u, 0xaa4b158ed12a1809uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Document_Contributor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf334115eu, 0xda1bu, 0x4509u, 0x9b3d119504dc7abbuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Document_DateCreated: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Document_DatePrinted: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Document_DateSaved: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Document_Division: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1e005ee6u, 0xbf27u, 0x428bu, 0xb01c79676acd2870uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Document_DocumentID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe08805c8u, 0xe395u, 0x40dfu, 0x80d254f0d6c43154uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Document_HiddenSlideCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Document_LastAuthor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Document_LineCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Document_Manager: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Document_MultimediaClipCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Document_NoteCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Document_PageCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Document_ParagraphCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Document_PresentationFormat: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Document_RevisionNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Document_Security: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_Document_SlideCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Document_Template: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Document_TotalEditingTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Document_Version: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd5cdd502u, 0x2e9cu, 0x101bu, 0x939708002b2cf9aeuL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val PKEY_Document_WordCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf29f85e0u, 0x4ff9u, 0x1068u, 0xab9108002b27b3d9uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_DRM_DatePlayExpires: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaeac19e4u, 0x89aeu, 0x4508u, 0xb9b7bb867abee2eduL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_DRM_DatePlayStarts: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaeac19e4u, 0x89aeu, 0x4508u, 0xb9b7bb867abee2eduL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_DRM_Description: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaeac19e4u, 0x89aeu, 0x4508u, 0xb9b7bb867abee2eduL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_DRM_IsDisabled: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaeac19e4u, 0x89aeu, 0x4508u, 0xb9b7bb867abee2eduL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_DRM_IsProtected: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaeac19e4u, 0x89aeu, 0x4508u, 0xb9b7bb867abee2eduL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_DRM_PlayCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaeac19e4u, 0x89aeu, 0x4508u, 0xb9b7bb867abee2eduL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_GPS_Altitude: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x827edb4fu, 0x5b73u, 0x44a7u, 0x891dfdffabea35cauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_AltitudeDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x78342dcbu, 0xe358u, 0x4145u, 0xae9a6bfe4e0f9f51uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_AltitudeNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2dad1eb7u, 0x816du, 0x40d3u, 0x9ec3c9773be2aadeuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_AltitudeRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x46ac629du, 0x75eau, 0x4515u, 0x867f6dc4321c5844uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_AreaInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x972e333eu, 0xac7eu, 0x49f1u, 0x8adfa70d07a9bcabuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Date: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3602c812u, 0xf3bu, 0x45f0u, 0x85ad603468d69423uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestBearing: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc66d4b3cu, 0xe888u, 0x47ccu, 0xb99f9dca3ee34deauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestBearingDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7abcf4f8u, 0x7c3fu, 0x4988u, 0xac918d2c2e97eca5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestBearingNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xba3b1da9u, 0x86eeu, 0x4b5du, 0xa2a4a271a429f0cfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestBearingRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9ab84393u, 0x2a0fu, 0x4b75u, 0xbb227279786977cbuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestDistance: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa93eae04u, 0x6804u, 0x4f24u, 0xac8109b266452118uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestDistanceDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9bc2c99bu, 0xac71u, 0x4127u, 0x9d1c2596d0d7dcb7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestDistanceNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2bda47dau, 0x8c6u, 0x4fe1u, 0x80bca72fc517c5d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestDistanceRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xed4df2d3u, 0x8695u, 0x450bu, 0x856ff5c1c53acb66uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLatitude: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9d1d7cc5u, 0x5c39u, 0x451cu, 0x86b3928e2d18cc47uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLatitudeDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3a372292u, 0x7fcau, 0x49a7u, 0x99d5e47bb2d4e7abuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLatitudeNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xecf4b6f6u, 0xd5a6u, 0x433cu, 0xbb924076650fc890uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLatitudeRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcea820b9u, 0xce61u, 0x4885u, 0xa128005d9087c192uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLongitude: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x47a96261u, 0xcb4cu, 0x4807u, 0x8ad340b9d9dbc6bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLongitudeDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x425d69e5u, 0x48adu, 0x4900u, 0x8d806eb6b8d0ac86uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLongitudeNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa3250282u, 0xfb6du, 0x48d5u, 0x9a89dbcace75cccfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DestLongitudeRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x182c1ea6u, 0x7c1cu, 0x4083u, 0xab4bac6c9f4ed128uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Differential: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaaf4ee25u, 0xbd3bu, 0x4dd7u, 0xbfc447f77bb00f6duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DOP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcf8fb02u, 0x1837u, 0x42f1u, 0xa697a7017aa289b9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DOPDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa0be94c5u, 0x50bau, 0x487bu, 0xbd350654be8881eduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_DOPNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x47166b16u, 0x364fu, 0x4aa0u, 0x9f31e2ab3df449c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_ImgDirection: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x16473c91u, 0xd017u, 0x4ed9u, 0xba4db6baa55dbcf8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_ImgDirectionDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10b24595u, 0x41a2u, 0x4e20u, 0x93c25761c1395f32uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_ImgDirectionNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdc5877c7u, 0x225fu, 0x45f7u, 0xbac7e81334b6130auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_ImgDirectionRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa4aaa5b7u, 0x1ad0u, 0x445fu, 0x811a0f8f6e67f6b5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Latitude: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8727cfffu, 0x4868u, 0x4ec6u, 0xad5b81b98521d1abuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LatitudeDecimal: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf55cde2u, 0x4f49u, 0x450du, 0x92c1dcd16301b1b7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LatitudeDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x16e634eeu, 0x2bffu, 0x497bu, 0xbd8a4341ad39eeb9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LatitudeNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7ddaaad1u, 0xccc8u, 0x41aeu, 0xb750b2cb8031aea2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LatitudeRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x29c0252u, 0x5b86u, 0x46c7u, 0xaca02769ffc8e3d4uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Longitude: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc4c4dbb2u, 0xb593u, 0x466bu, 0xbbdad03d27d5e43auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LongitudeDecimal: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4679c1b5u, 0x844du, 0x4590u, 0xbaf5f322231f1b81uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LongitudeDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbe6e176cu, 0x4534u, 0x4d2cu, 0xace531dedac1606buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LongitudeNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2b0f689u, 0xa914u, 0x4e45u, 0x821d1dda452ed2c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_LongitudeRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x33dcf22bu, 0x28d5u, 0x464cu, 0x80351ee9efd25278uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_MapDatum: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2ca2dae6u, 0xeddcu, 0x407du, 0xbef1773942abfa95uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_MeasureMode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa015ed5du, 0xaaeau, 0x4d58u, 0x8a863c586920ea0buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_ProcessingMethod: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x59d49e61u, 0x840fu, 0x4aa9u, 0xa939e2099b7f6399uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Satellites: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x467ee575u, 0x1f25u, 0x4557u, 0xad4eb8b58b0d9c15uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Speed: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xda5d0862u, 0x6e76u, 0x4e1bu, 0xbabd70021bd25494uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_SpeedDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7d122d5au, 0xae5eu, 0x4335u, 0x8841d71e7ce72f53uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_SpeedNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xacc9ce3du, 0xc213u, 0x4942u, 0x8b486d0820f21c6duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_SpeedRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xecf7f4c9u, 0x544fu, 0x4d6du, 0x9d988ad79adaf453uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Status: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x125491f4u, 0x818fu, 0x46b2u, 0x91b5d537753617b2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_Track: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x76c09943u, 0x7c33u, 0x49e3u, 0x9e7ecdba872cfadauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_TrackDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc8d1920cu, 0x1f6u, 0x40c0u, 0xac862f3a4ad00770uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_TrackNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x702926f4u, 0x44a6u, 0x43e1u, 0xae7145627116893buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_TrackRef: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x35dbe6feu, 0x44c3u, 0x4400u, 0xaaaed2c799c407e8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_GPS_VersionID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x22704da4u, 0xc6b2u, 0x4a99u, 0x8e56f16df8c92599uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_History_VisitCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5cbf2787u, 0x48cfu, 0x4208u, 0xb90eee5e5d420294uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Image_BitDepth: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Image_ColorSpace: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0xa001u
}

val PKEY_Image_CompressedBitsPerPixel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x364b6fa9u, 0x37abu, 0x482au, 0xbe2bae02f60d4318uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Image_CompressedBitsPerPixelDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1f8844e1u, 0x24adu, 0x4508u, 0x9dfd5326a415ce02uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Image_CompressedBitsPerPixelNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd21a7148u, 0xd32cu, 0x4624u, 0x8900277210f79c0fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Image_Compression: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x103u
}

val PKEY_Image_CompressionText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f08e66fu, 0x2f44u, 0x4bb9u, 0xa682ac35d2562322uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Image_Dimensions: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Image_HorizontalResolution: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Image_HorizontalSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Image_ImageID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x10dabe05u, 0x32aau, 0x4c29u, 0xbf1a63e2d220587fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Image_ResolutionUnit: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x19b51fa6u, 0x1f92u, 0x4a5cu, 0xab487df0abd67444uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Image_VerticalResolution: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Image_VerticalSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Journal_Contacts: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdea7c82cu, 0x1d89u, 0x4a66u, 0x9427a4e3debabcb1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Journal_EntryType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x95beb1fcu, 0x326du, 0x4644u, 0xb396cd3ed90e6ddfuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_LayoutPattern_ContentViewModeForBrowse: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x1f4u
}

const val LAYOUTPATTERN_CVMFB_ALPHA: String = "alpha"

const val LAYOUTPATTERN_CVMFB_BETA: String = "beta"

const val LAYOUTPATTERN_CVMFB_GAMMA: String = "gamma"

const val LAYOUTPATTERN_CVMFB_DELTA: String = "delta"

val PKEY_LayoutPattern_ContentViewModeForSearch: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x1f5u
}

const val LAYOUTPATTERN_CVMFS_ALPHA: String = "alpha"

const val LAYOUTPATTERN_CVMFS_BETA: String = "beta"

const val LAYOUTPATTERN_CVMFS_GAMMA: String = "gamma"

const val LAYOUTPATTERN_CVMFS_DELTA: String = "delta"

val PKEY_History_SelectionCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1ce0d6bcu, 0x536cu, 0x4600u, 0xb0dd7e0c66b350d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_History_TargetUrlHostName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1ce0d6bcu, 0x536cu, 0x4600u, 0xb0dd7e0c66b350d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Link_Arguments: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x436f2667u, 0x14e2u, 0x4febu, 0xb30a146c53b5b674uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Link_Comment: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb9b4b3fcu, 0x2b51u, 0x4a42u, 0xb5d8324146afcf25uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Link_DateVisited: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5cbf2787u, 0x48cfu, 0x4208u, 0xb90eee5e5d420294uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_Link_Description: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5cbf2787u, 0x48cfu, 0x4208u, 0xb90eee5e5d420294uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_Link_FeedItemLocalId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8a2f99f9u, 0x3c37u, 0x465du, 0xa8d769777a246d0cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Link_Status: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb9b4b3fcu, 0x2b51u, 0x4a42u, 0xb5d8324146afcf25uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

const val LINK_STATUS_RESOLVED: Int = 1

const val LINK_STATUS_BROKEN: Int = 2

val PKEY_Link_TargetExtension: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7a7d76f4u, 0xb630u, 0x4bd7u, 0x95ff37cc51a975c9uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Link_TargetParsingPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb9b4b3fcu, 0x2b51u, 0x4a42u, 0xb5d8324146afcf25uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Link_TargetSFGAOFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb9b4b3fcu, 0x2b51u, 0x4a42u, 0xb5d8324146afcf25uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Link_TargetUrlHostName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8a2f99f9u, 0x3c37u, 0x465du, 0xa8d769777a246d0cuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Link_TargetUrlPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8a2f99f9u, 0x3c37u, 0x465du, 0xa8d769777a246d0cuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Media_AuthorUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val PKEY_Media_AverageLevel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9edd5b6u, 0xb301u, 0x43c5u, 0x9990d00302effd46uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Media_ClassPrimaryID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Media_ClassSecondaryID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Media_CollectionGroupID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_Media_CollectionID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val PKEY_Media_ContentDistributor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_Media_ContentID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_Media_CreatorApplication: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val PKEY_Media_CreatorApplicationVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val PKEY_Media_DateEncoded: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2e4b640du, 0x5019u, 0x46d8u, 0x888155414cc5caa0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Media_DateReleased: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xde41cc29u, 0x6971u, 0x4290u, 0xb472f59f2e2f31e2uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Media_DlnaProfileID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcfa31b45u, 0x525du, 0x4998u, 0xbb443f7d81542fa4uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Media_Duration: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440490u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Media_DVDID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_Media_EncodedBy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val PKEY_Media_EncodingSettings: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val PKEY_Media_EpisodeNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Media_FrameCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6444048fu, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Media_MCDI: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Media_MetadataContentProvider: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_Media_Producer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val PKEY_Media_PromotionUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val PKEY_Media_ProtectionType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val PKEY_Media_ProviderRating: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x27u
}

val PKEY_Media_ProviderStyle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x28u
}

val PKEY_Media_Publisher: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val PKEY_Media_SeasonNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Media_SeriesName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2au
}

val PKEY_Media_SubscriptionContentId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9aebae7au, 0x9644u, 0x487du, 0xa92c657585ed751auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Media_SubTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val PKEY_Media_ThumbnailLargePath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2fu
}

val PKEY_Media_ThumbnailLargeUri: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x30u
}

val PKEY_Media_ThumbnailSmallPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x31u
}

val PKEY_Media_ThumbnailSmallUri: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x32u
}

val PKEY_Media_UniqueFileIdentifier: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val PKEY_Media_UserNoAutoInfo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x29u
}

val PKEY_Media_UserWebUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val PKEY_Media_Writer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_Media_Year: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Message_AttachmentContents: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3143bf7cu, 0x80a8u, 0x4854u, 0x8880e2e40189bdd0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_AttachmentNames: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_Message_BccAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Message_BccName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Message_CcAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Message_CcName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Message_ConversationID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdc8f80bdu, 0xaf1eu, 0x4289u, 0x85b63dfc1b493992uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_ConversationIndex: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdc8f80bdu, 0xaf1eu, 0x4289u, 0x85b63dfc1b493992uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Message_DateReceived: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_Message_DateSent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_Message_Flags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa82d9ee7u, 0xca67u, 0x4312u, 0x965e226bcea85023uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_FromAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Message_FromName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_Message_HasAttachments: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9c1fcf74u, 0x2d97u, 0x41bau, 0xb4aecb2e3661a6e4uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Message_IsFwdOrReply: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9a9bc088u, 0x4f6du, 0x469eu, 0x9919e705412040f9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_MessageClass: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcd9ed458u, 0x8ceu, 0x418fu, 0xa70ef912c7bb9c5cuL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val PKEY_Message_Participants: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a9ba605u, 0x8e7cu, 0x4d11u, 0xad7da50ada18ba1buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Message_ProofInProgress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9098f33cu, 0x9a7du, 0x48a8u, 0x8de52e1227a64e91uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_SenderAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbe1c8e7u, 0x1981u, 0x4676u, 0xae14fdd78f05a6e7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_SenderName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xda41cfau, 0xd224u, 0x4a18u, 0xae2f596158db4b3auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_Store: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_Message_ToAddress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Message_ToDoFlags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1f856a9fu, 0x6900u, 0x4abau, 0x95052d5f1b4d66cbuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_ToDoTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbccc8a3cu, 0x8cefu, 0x42e5u, 0x9b1cc69079398bc7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Message_ToName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3e0584cu, 0xb788u, 0x4a5au, 0xbb207f5a44c9acdduL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_MsGraph_ActivityType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_MsGraph_CompositeId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_MsGraph_DateLastShared: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_MsGraph_DriveId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_MsGraph_GraphFileType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_MsGraph_IconUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_MsGraph_ItemId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_MsGraph_PrimaryActivityActorDisplayName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_MsGraph_PrimaryActivityActorUpn: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_MsGraph_RecommendationReason: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_MsGraph_RecommendationReferenceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_MsGraph_RecommendationResultSourceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_MsGraph_SharedByEmail: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_MsGraph_SharedByName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_MsGraph_WebAccountId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4f85567eu, 0xfff0u, 0x4df5u, 0xb1d998b314ff0729uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Music_AlbumArtist: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Music_AlbumArtistSortOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf1fdb4afu, 0xf78cu, 0x466cu, 0xbb0556e92db0b8ecuL).place(fmtid.ptr.reinterpret())
    pid = 0x67u
}

val PKEY_Music_AlbumID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Music_AlbumTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Music_AlbumTitleSortOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x13eb7ffcu, 0xec89u, 0x4346u, 0xb19dccc6f1784223uL).place(fmtid.ptr.reinterpret())
    pid = 0x65u
}

val PKEY_Music_Artist: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Music_ArtistSortOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdeeb2db5u, 0x696u, 0x4ce0u, 0x94fea01f77a45fb5uL).place(fmtid.ptr.reinterpret())
    pid = 0x66u
}

val PKEY_Music_BeatsPerMinute: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val PKEY_Music_Composer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_Music_ComposerSortOverride: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbc20a3u, 0xbd48u, 0x4085u, 0x872ca88d77f5097euL).place(fmtid.ptr.reinterpret())
    pid = 0x69u
}

val PKEY_Music_Conductor: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val PKEY_Music_ContentGroupDescription: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val PKEY_Music_DiscNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6afe7437u, 0x9bcdu, 0x49c7u, 0x80fe4a5c65fa5874uL).place(fmtid.ptr.reinterpret())
    pid = 0x68u
}

val PKEY_Music_DisplayArtist: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfd122953u, 0xfa93u, 0x4ef7u, 0x92c304c946b2f7c8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Music_Genre: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Music_InitialKey: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val PKEY_Music_IsCompilation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc449d5cbu, 0x9ea4u, 0x4809u, 0x82e8af9d59ded6d1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Music_Lyrics: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Music_Mood: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x27u
}

val PKEY_Music_PartOfSet: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val PKEY_Music_Period: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val PKEY_Music_SynchronizedLyrics: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6b223b6au, 0x162eu, 0x4aa9u, 0xb39f05d678fc6d77uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Music_TrackNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x56a3372eu, 0xce9cu, 0x11d2u, 0x9f0e006097c686f6uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Note_Color: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4776cafau, 0xbce4u, 0x4cb1u, 0xa23e265e76d8eb11uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Note_ColorText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x46b4e8deu, 0xcdb2u, 0x440du, 0x885c1658eb65b914uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Aperture: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9202u
}

val PKEY_Photo_ApertureDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe1a9a38bu, 0x6685u, 0x46bdu, 0x875e570dc7ad7320uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ApertureNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x337ececu, 0x39fbu, 0x4581u, 0xa0bd4c4cc51e9914uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Brightness: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1a701bf6u, 0x478cu, 0x4361u, 0x83ab3701bb053c58uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_BrightnessDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6ebe6946u, 0x2321u, 0x440au, 0x90f0c043efd32476uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_BrightnessNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9e7d118fu, 0xb314u, 0x45a0u, 0x8cfbd654b917c9e9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_CameraManufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x10fu
}

val PKEY_Photo_CameraModel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x110u
}

val PKEY_Photo_CameraSerialNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x111u
}

val PKEY_Photo_Contrast: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2a785ba9u, 0x8d23u, 0x4dedu, 0x82e660a350c86a10uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val PHOTO_CONTRAST_NORMAL: UInt = 0x0u

const val PHOTO_CONTRAST_SOFT: UInt = 0x1u

const val PHOTO_CONTRAST_HARD: UInt = 0x2u

val PKEY_Photo_ContrastText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x59dde9f2u, 0x5253u, 0x40eau, 0x9a8b479e96c6249auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_DateTaken: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9003u
}

val PKEY_Photo_DigitalZoom: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf85bf840u, 0xa925u, 0x4bc2u, 0xb0c48e36b598679euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_DigitalZoomDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x745baf0eu, 0xe5c1u, 0x4cfbu, 0x8a1bd031a0a52393uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_DigitalZoomNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x16cbb924u, 0x6500u, 0x473bu, 0xa5bef1599bcbe413uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Event: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x4748u
}

val PKEY_Photo_EXIFVersion: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd35f743au, 0xeb2eu, 0x47f2u, 0xa286844132cb1427uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureBias: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9204u
}

val PKEY_Photo_ExposureBiasDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xab205e50u, 0x4b7u, 0x461cu, 0xa18c2f233836e627uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureBiasNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x738bf284u, 0x1d87u, 0x420bu, 0x92cf5834bf6ef9eduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureIndex: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x967b5af8u, 0x995au, 0x46edu, 0x9e1135b3c5b9782duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureIndexDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x93112f89u, 0xc28bu, 0x492fu, 0x8a9d4be2062cee8auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureIndexNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcdedcf30u, 0x8919u, 0x44dfu, 0x8f4c4eb2ffdb8d89uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureProgram: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x8822u
}

const val PHOTO_EXPOSUREPROGRAM_UNKNOWN: UInt = 0x0u

const val PHOTO_EXPOSUREPROGRAM_MANUAL: UInt = 0x1u

const val PHOTO_EXPOSUREPROGRAM_NORMAL: UInt = 0x2u

const val PHOTO_EXPOSUREPROGRAM_APERTURE: UInt = 0x3u

const val PHOTO_EXPOSUREPROGRAM_SHUTTER: UInt = 0x4u

const val PHOTO_EXPOSUREPROGRAM_CREATIVE: UInt = 0x5u

const val PHOTO_EXPOSUREPROGRAM_ACTION: UInt = 0x6u

const val PHOTO_EXPOSUREPROGRAM_PORTRAIT: UInt = 0x7u

const val PHOTO_EXPOSUREPROGRAM_LANDSCAPE: UInt = 0x8u

val PKEY_Photo_ExposureProgramText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfec690b7u, 0x5f30u, 0x4646u, 0xae474caafba884a3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x829au
}

val PKEY_Photo_ExposureTimeDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55e98597u, 0xad16u, 0x42e0u, 0xb62421599a199838uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ExposureTimeNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x257e44e2u, 0x9031u, 0x4323u, 0xac3885c552871b2euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Flash: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9209u
}

const val PHOTO_FLASH_NONE: UInt = 0x0u

const val PHOTO_FLASH_FLASH: UInt = 0x1u

const val PHOTO_FLASH_WITHOUTSTROBE: UInt = 0x5u

const val PHOTO_FLASH_WITHSTROBE: UInt = 0x7u

const val PHOTO_FLASH_FLASH_COMPULSORY: UInt = 0x9u

const val PHOTO_FLASH_FLASH_COMPULSORY_NORETURNLIGHT: UInt = 0xdu

const val PHOTO_FLASH_FLASH_COMPULSORY_RETURNLIGHT: UInt = 0xfu

const val PHOTO_FLASH_NONE_COMPULSORY: UInt = 0x10u

const val PHOTO_FLASH_NONE_AUTO: UInt = 0x18u

const val PHOTO_FLASH_FLASH_AUTO: UInt = 0x19u

const val PHOTO_FLASH_FLASH_AUTO_NORETURNLIGHT: UInt = 0x1du

const val PHOTO_FLASH_FLASH_AUTO_RETURNLIGHT: UInt = 0x1fu

const val PHOTO_FLASH_NOFUNCTION: UInt = 0x20u

const val PHOTO_FLASH_FLASH_REDEYE: UInt = 0x41u

const val PHOTO_FLASH_FLASH_REDEYE_NORETURNLIGHT: UInt = 0x45u

const val PHOTO_FLASH_FLASH_REDEYE_RETURNLIGHT: UInt = 0x47u

const val PHOTO_FLASH_FLASH_COMPULSORY_REDEYE: UInt = 0x49u

const val PHOTO_FLASH_FLASH_COMPULSORY_REDEYE_NORETURNLIGHT: UInt = 0x4du

const val PHOTO_FLASH_FLASH_COMPULSORY_REDEYE_RETURNLIGHT: UInt = 0x4fu

const val PHOTO_FLASH_FLASH_AUTO_REDEYE: UInt = 0x59u

const val PHOTO_FLASH_FLASH_AUTO_REDEYE_NORETURNLIGHT: UInt = 0x5du

const val PHOTO_FLASH_FLASH_AUTO_REDEYE_RETURNLIGHT: UInt = 0x5fu

val PKEY_Photo_FlashEnergy: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0xa20bu
}

val PKEY_Photo_FlashEnergyDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd7b61c70u, 0x6323u, 0x49cdu, 0xa5fcc84277162c97uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FlashEnergyNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfcad3d3du, 0x858u, 0x400fu, 0xaaa32f66cce2a6bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FlashManufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xaabaf6c9u, 0xe0c5u, 0x4719u, 0x858557b103e584feuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FlashModel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfe83bb35u, 0x4d1au, 0x42e2u, 0x916b06f3e1af719euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FlashText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6b8b68f6u, 0x200bu, 0x47eau, 0x8d25d8050f57339fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x829du
}

val PKEY_Photo_FNumberDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe92a2496u, 0x223bu, 0x4463u, 0xa4e330eabba79d80uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FNumberNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1b97738au, 0xfdfcu, 0x462fu, 0x9d931957e08be90cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalLength: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x920au
}

val PKEY_Photo_FocalLengthDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x305bc615u, 0xdca1u, 0x44a5u, 0x9fd410c0ba79412euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalLengthInFilm: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa0e74609u, 0xb84du, 0x4f49u, 0xb860462bd9971f98uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalLengthNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x776b6b3bu, 0x1e3du, 0x4b0cu, 0x9a0e8fbaf2a8492auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalPlaneXResolution: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcfc08d97u, 0xc6f7u, 0x4484u, 0x89ddebef4356fe76uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalPlaneXResolutionDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x933f3f5u, 0x4786u, 0x4f46u, 0xa8e8d64dd37fa521uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalPlaneXResolutionNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdccb10afu, 0xb4e2u, 0x4b88u, 0x95f9031b4d5ab490uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalPlaneYResolution: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4fffe4d0u, 0x914fu, 0x4ac4u, 0x8d6fc9c61de169b1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalPlaneYResolutionDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1d6179a6u, 0xa876u, 0x4031u, 0xb0133347b2b64dc8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_FocalPlaneYResolutionNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa2e541c5u, 0x4440u, 0x4ba8u, 0x867e75cfc06828cduL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_GainControl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfa304789u, 0xc7u, 0x4d80u, 0x904a1e4dcc7265aauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val PHOTO_GAINCONTROL_NONE: Double = 0.0

const val PHOTO_GAINCONTROL_LOWGAINUP: Double = 1.0

const val PHOTO_GAINCONTROL_HIGHGAINUP: Double = 2.0

const val PHOTO_GAINCONTROL_LOWGAINDOWN: Double = 3.0

const val PHOTO_GAINCONTROL_HIGHGAINDOWN: Double = 4.0

val PKEY_Photo_GainControlDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x42864dfdu, 0x9da4u, 0x4f77u, 0xbded4aad7b256735uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_GainControlNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8e8ecf7cu, 0xb7b8u, 0x4eb8u, 0xa63f0ee715c96f9euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_GainControlText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc06238b2u, 0xbf9u, 0x4279u, 0xa72325856715cb9duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ISOSpeed: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x8827u
}

val PKEY_Photo_LensManufacturer: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe6ddcaf7u, 0x29c5u, 0x4f0au, 0x9a68d19412ec7090uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_LensModel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe1277516u, 0x2b5fu, 0x4869u, 0x89b12e585bd38b7auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_LightSource: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9208u
}

const val PHOTO_LIGHTSOURCE_UNKNOWN: UInt = 0x0u

const val PHOTO_LIGHTSOURCE_DAYLIGHT: UInt = 0x1u

const val PHOTO_LIGHTSOURCE_FLUORESCENT: UInt = 0x2u

const val PHOTO_LIGHTSOURCE_TUNGSTEN: UInt = 0x3u

const val PHOTO_LIGHTSOURCE_STANDARD_A: UInt = 0x11u

const val PHOTO_LIGHTSOURCE_STANDARD_B: UInt = 0x12u

const val PHOTO_LIGHTSOURCE_STANDARD_C: UInt = 0x13u

const val PHOTO_LIGHTSOURCE_D55: UInt = 0x14u

const val PHOTO_LIGHTSOURCE_D65: UInt = 0x15u

const val PHOTO_LIGHTSOURCE_D75: UInt = 0x16u

val PKEY_Photo_MakerNote: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfa303353u, 0xb659u, 0x4052u, 0x85e9bcac79549b84uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_MakerNoteOffset: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x813f4124u, 0x34e6u, 0x4d17u, 0xab3e6b1f3c2247a1uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_MaxAperture: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8f6d7c2u, 0xe3f2u, 0x44fcu, 0xaf1e5aa5c81a2d3euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_MaxApertureDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc77724d4u, 0x601fu, 0x46c5u, 0x9b89c53f93bceb77uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_MaxApertureNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc107e191u, 0xa459u, 0x44c5u, 0x9ae6b952ad4b906duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_MeteringMode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9207u
}

val PKEY_Photo_MeteringModeText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf628fd8cu, 0x7ba8u, 0x465au, 0xa65bc5aa79263a9euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Orientation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x112u
}

val PKEY_Photo_OrientationText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa9ea193cu, 0xc511u, 0x498au, 0xa06b58e2776dcc28uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_PeopleNames: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe8309b6eu, 0x84cu, 0x49b4u, 0xb1fc90a80331b638uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_PhotometricInterpretation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x341796f1u, 0x1df9u, 0x4b1cu, 0xa56491bdefa43877uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_PhotometricInterpretationText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x821437d6u, 0x9eabu, 0x4765u, 0xa5893b1cbbd22a61uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ProgramMode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d217f6du, 0x3f6au, 0x4825u, 0xb4705f03ca2fbe9buL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val PHOTO_PROGRAMMODE_NOTDEFINED: UInt = 0x0u

const val PHOTO_PROGRAMMODE_MANUAL: UInt = 0x1u

const val PHOTO_PROGRAMMODE_NORMAL: UInt = 0x2u

const val PHOTO_PROGRAMMODE_APERTURE: UInt = 0x3u

const val PHOTO_PROGRAMMODE_SHUTTER: UInt = 0x4u

const val PHOTO_PROGRAMMODE_CREATIVE: UInt = 0x5u

const val PHOTO_PROGRAMMODE_ACTION: UInt = 0x6u

const val PHOTO_PROGRAMMODE_PORTRAIT: UInt = 0x7u

const val PHOTO_PROGRAMMODE_LANDSCAPE: UInt = 0x8u

val PKEY_Photo_ProgramModeText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7fe3aa27u, 0x2648u, 0x42f3u, 0x89b0454e5cb150c3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_RelatedSoundFile: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x318a6b45u, 0x87fu, 0x4dc2u, 0xb8cc05359551fc9euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Saturation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49237325u, 0xa95au, 0x4f67u, 0xb211816b2d45d2e0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val PHOTO_SATURATION_NORMAL: UInt = 0x0u

const val PHOTO_SATURATION_LOW: UInt = 0x1u

const val PHOTO_SATURATION_HIGH: UInt = 0x2u

val PKEY_Photo_SaturationText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x61478c08u, 0xb600u, 0x4a84u, 0xbbe4e99c45f0a072uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_Sharpness: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xfc6976dbu, 0x8349u, 0x4970u, 0xae97b3c5316a08f0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val PHOTO_SHARPNESS_NORMAL: UInt = 0x0u

const val PHOTO_SHARPNESS_SOFT: UInt = 0x1u

const val PHOTO_SHARPNESS_HARD: UInt = 0x2u

val PKEY_Photo_SharpnessText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x51ec3f47u, 0xdd50u, 0x421du, 0x8769334f50424b1euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ShutterSpeed: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9201u
}

val PKEY_Photo_ShutterSpeedDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe13d8975u, 0x81c7u, 0x4948u, 0xae3f37cae11e8ff7uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_ShutterSpeedNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x16ea4042u, 0xd6f4u, 0x4bcau, 0x83497c78d30fb333uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_SubjectDistance: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x14b81da1u, 0x135u, 0x4d31u, 0x96d96cbfc9671a99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9206u
}

val PKEY_Photo_SubjectDistanceDenominator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc840a88u, 0xb043u, 0x466du, 0x9766d4b26da3fa77uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_SubjectDistanceNumerator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8af4961cu, 0xf526u, 0x43e5u, 0xaa81db768219178duL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_TagViewAggregate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb812f15du, 0xc2d8u, 0x4bbfu, 0xbacd79744346113fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_TranscodedForSync: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9a8ebb75u, 0x6458u, 0x4e82u, 0xbacb35c0095b03bbuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Photo_WhiteBalance: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xee3d3d8au, 0x5381u, 0x4cfau, 0xb13baaf66b5f4ec9uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

const val PHOTO_WHITEBALANCE_AUTO: UInt = 0x0u

const val PHOTO_WHITEBALANCE_MANUAL: UInt = 0x1u

val PKEY_Photo_WhiteBalanceText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6336b95eu, 0xc7a7u, 0x426du, 0x86fd7ae3d39c84b4uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Advanced: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x900a403bu, 0x97bu, 0x4b95u, 0x8ae2071fdaeeb118uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Audio: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2804d469u, 0x788fu, 0x48aau, 0x857071b9c187e138uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Calendar: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9973d2b5u, 0xbfd8u, 0x438au, 0xba945349b293181auL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Camera: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xde00de32u, 0x547eu, 0x4981u, 0xad4b542f2e9007d8uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Contact: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdf975fd3u, 0x250au, 0x4004u, 0x858f34e29a3e37aauL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Content: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd0dab0bau, 0x368au, 0x4050u, 0xa8826c010fd19a4fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Description: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8969b275u, 0x9475u, 0x4e00u, 0xa887ff93b8b41e44uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_FileSystem: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3a7d2c1u, 0x80fcu, 0x4b40u, 0x8f3430ea111bdc2euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_General: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcc301630u, 0xb192u, 0x4c22u, 0xb3729f4c6d338e07uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_GPS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf3713adau, 0x90e3u, 0x4e11u, 0xaae5fdc17685b9beuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Image: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe3690a87u, 0xfa8u, 0x4a2au, 0x9a9ffce8827055acuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Media: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x61872cf7u, 0x6b5eu, 0x4b4bu, 0xac2d59da84459248uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_MediaAdvanced: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8859a284u, 0xde7eu, 0x4642u, 0x99bad431d044b1ecuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Message: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7fd7259du, 0x16b4u, 0x4135u, 0x9f977c96ecd2fa9euL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Music: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x68dd6094u, 0x7216u, 0x40f1u, 0xa02943fe7127043fuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Origin: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2598d2fbu, 0x5569u, 0x4367u, 0x95df5cd3a177e1a5uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_PhotoAdvanced: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcb2bf5au, 0x9ee7u, 0x4a86u, 0x8222f01e07fdadafuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_RecordedTV: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe7b33238u, 0x6584u, 0x4170u, 0xa5c0ac25efd9da56uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropGroup_Video: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbebe0920u, 0x7671u, 0x4c54u, 0xa3eb49fddfc191eeuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_InfoTipText: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_PropList_ConflictPrompt: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_PropList_ContentViewModeForBrowse: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_PropList_ContentViewModeForSearch: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_PropList_ExtendedTileInfo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_PropList_FileOperationPrompt: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_PropList_FullDetails: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_PropList_InfoTip: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_PropList_NonPersonal: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49d1091fu, 0x82eu, 0x493fu, 0xb23fd2308aa9668cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_PropList_PreviewDetails: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_PropList_PreviewTitle: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_PropList_QuickTip: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_PropList_TileInfo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc9944a21u, 0xa406u, 0x48feu, 0x8225aec7e24c211buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_PropList_XPDetailsPanel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf2275480u, 0xf782u, 0x4291u, 0xbd94f13693513aecuL).place(fmtid.ptr.reinterpret())
    pid = 0x0u
}

val PKEY_RecordedTV_ChannelNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_RecordedTV_Credits: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_RecordedTV_DateContentExpires: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val PKEY_RecordedTV_EpisodeName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_RecordedTV_IsATSCContent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_RecordedTV_IsClosedCaptioningAvailable: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_RecordedTV_IsDTVContent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_RecordedTV_IsHDContent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val PKEY_RecordedTV_IsRepeatBroadcast: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_RecordedTV_IsSAP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val PKEY_RecordedTV_NetworkAffiliation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2c53c813u, 0xfb63u, 0x4e22u, 0xa1ab0b331ca1e273uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_RecordedTV_OriginalBroadcastDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x4684fe97u, 0x8765u, 0x4842u, 0x9c13f006447b178cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_RecordedTV_ProgramDescription: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_RecordedTV_RecordingTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa5477f61u, 0x7a82u, 0x4ecau, 0x9dde98b69b2479b3uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_RecordedTV_StationCallSign: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x6d748de2u, 0x8d38u, 0x4cc3u, 0xac60f009b057c557uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_RecordedTV_StationName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1b5439e7u, 0xeba1u, 0x4af8u, 0xbdd77af1d4549493uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_LocationEmptyString: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x62d2d9abu, 0x8b64u, 0x498du, 0xb865402d4796f865uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Search_AutoCategory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val PKEY_Search_AutoSummary: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x560c36c0u, 0x503au, 0x11cfu, 0xbaa100004c752a9auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Search_ContainerHash: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbceee283u, 0x35dfu, 0x4d53u, 0x826af36a3eefc6beuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Search_Contents: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val PKEY_Search_EntryID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Search_ExtendedProperties: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7b03b546u, 0xfa4fu, 0x4a52u, 0xa2fe03d5311e5865uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Search_GatherTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb63e350u, 0x9cccu, 0x11d0u, 0xbcdb00805fccce04uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Search_HitCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Search_IsClosedDirectory: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb63e343u, 0x9cccu, 0x11d0u, 0xbcdb00805fccce04uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_Search_IsFullyContained: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb63e343u, 0x9cccu, 0x11d0u, 0xbcdb00805fccce04uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_Search_MatchKind: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

const val MATCH_KIND_LEXICAL: Int = 1

const val MATCH_KIND_SEMANTIC: Int = 2

val PKEY_Search_MatchTags: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val PKEY_Search_OcrContent: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val PKEY_Search_QueryFocusedSummary: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x560c36c0u, 0x503au, 0x11cfu, 0xbaa100004c752a9auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Search_QueryFocusedSummaryWithFallback: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x560c36c0u, 0x503au, 0x11cfu, 0xbaa100004c752a9auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Search_QueryPropertyHits: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_Search_Rank: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x49691c90u, 0x7e17u, 0x101au, 0xa91c08002b2ecda9uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Search_Store: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xa06992b3u, 0x8cafu, 0x4ed7u, 0xa547b259e32ac9fcuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Search_UrlToIndex: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb63e343u, 0x9cccu, 0x11d0u, 0xbcdb00805fccce04uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Search_UrlToIndexWithModificationTime: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb63e343u, 0x9cccu, 0x11d0u, 0xbcdb00805fccce04uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val PKEY_Supplemental_Album: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc73b141u, 0x39d6u, 0x4653u, 0xa683cab291eaf95buL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Supplemental_AlbumID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc73b141u, 0x39d6u, 0x4653u, 0xa683cab291eaf95buL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Supplemental_Location: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc73b141u, 0x39d6u, 0x4653u, 0xa683cab291eaf95buL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_Supplemental_Person: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc73b141u, 0x39d6u, 0x4653u, 0xa683cab291eaf95buL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Supplemental_ResourceId: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc73b141u, 0x39d6u, 0x4653u, 0xa683cab291eaf95buL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Supplemental_Tag: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xc73b141u, 0x39d6u, 0x4653u, 0xa683cab291eaf95buL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_ActivityDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_ActivityIcon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val PKEY_ActivityInfo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val PKEY_DescriptionID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Home_Grouping: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

const val HOMEGROUPING_UNSPECIFIED: UInt = 0x0u

const val HOMEGROUPING_FREQUENT: UInt = 0x1u

const val HOMEGROUPING_PINNED: UInt = 0x2u

const val HOMEGROUPING_RECENT: UInt = 0x3u

const val HOMEGROUPING_RECOMMENDATIONS: UInt = 0x4u

const val HOMEGROUPING_SHARED: UInt = 0x5u

val PKEY_Home_IsPinned: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Home_ItemFolderPathDisplay: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Home_RecommendationActivityDate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val PKEY_Home_RecommendationProviderSource: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5ca9b1cbu, 0xc69fu, 0x404bu, 0xabc6fd336793a6a7uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val PKEY_Home_RecommendationReasonIcon: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val PKEY_Home_Recommended: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_InternalName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcef7d53u, 0xfa64u, 0x11d1u, 0xa2030000f81fedeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_LibraryLocationsCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x908696c7u, 0x8f87u, 0x44f2u, 0x80eda8c1c6894575uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Link_TargetSFGAOFlagsStrings: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd6942081u, 0xd53bu, 0x443du, 0xad475e059d9cd27auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Link_TargetUrl: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x5cbf2787u, 0x48cfu, 0x4208u, 0xb90eee5e5d420294uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_NamespaceCLSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x28636aa6u, 0x953du, 0x11d2u, 0xb5d600c04fd918d0uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Shell_CopilotKeyProviderFastPathMessage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38652bcau, 0x4329u, 0x4e74u, 0x86f939cf29345eeauL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Shell_SFGAOFlagsStrings: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd6942081u, 0xd53bu, 0x443du, 0xad475e059d9cd27auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

const val SFGAOSTR_FILESYS: String = "filesys"

const val SFGAOSTR_FILEANC: String = "fileanc"

const val SFGAOSTR_STORAGEANC: String = "storageanc"

const val SFGAOSTR_STREAM: String = "stream"

const val SFGAOSTR_LINK: String = "link"

const val SFGAOSTR_HIDDEN: String = "hidden"

const val SFGAOSTR_SUPERHIDDEN: String = "superhidden"

const val SFGAOSTR_FOLDER: String = "folder"

const val SFGAOSTR_NONENUM: String = "nonenum"

const val SFGAOSTR_BROWSABLE: String = "browsable"

const val SFGAOSTR_SYSTEM: String = "system"

const val SFGAOSTR_PLACEHOLDER: String = "placeholder"

val PKEY_StatusBarSelectedItemCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26dc287cu, 0x6e3du, 0x4bd3u, 0xb2b06a26ba2e346duL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_StatusBarViewItemCount: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x26dc287cu, 0x6e3du, 0x4bd3u, 0xb2b06a26ba2e346duL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_StorageProviderState: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe77e90dfu, 0x6271u, 0x4f5bu, 0x834f2dd1f245dda4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

const val STORAGEPROVIDERSTATE_NONE: UInt = 0x0u

const val STORAGEPROVIDERSTATE_SPARSE: UInt = 0x1u

const val STORAGEPROVIDERSTATE_IN_SYNC: UInt = 0x2u

const val STORAGEPROVIDERSTATE_PINNED: UInt = 0x3u

const val STORAGEPROVIDERSTATE_PENDING_UPLOAD: UInt = 0x4u

const val STORAGEPROVIDERSTATE_PENDING_DOWNLOAD: UInt = 0x5u

const val STORAGEPROVIDERSTATE_TRANSFERRING: UInt = 0x6u

const val STORAGEPROVIDERSTATE_ERROR: UInt = 0x7u

const val STORAGEPROVIDERSTATE_WARNING: UInt = 0x8u

const val STORAGEPROVIDERSTATE_EXCLUDED: UInt = 0x9u

const val STORAGEPROVIDERSTATE_PENDING_UNSPECIFIED: UInt = 0xau

val PKEY_StorageProviderTransferProgress: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe77e90dfu, 0x6271u, 0x4f5bu, 0x834f2dd1f245dda4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_WebAccountID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x30c8eef4u, 0xa832u, 0x41e2u, 0xab32e3c3ca28fd29uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_AppUserModel_ExcludeFromShowInNewInstall: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_AppUserModel_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_AppUserModel_IsDestListSeparator: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_AppUserModel_IsDualMode: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_AppUserModel_PreventPinning: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_AppUserModel_RelaunchCommand: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_AppUserModel_RelaunchDisplayNameResource: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_AppUserModel_RelaunchIconResource: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_AppUserModel_SettingsCommand: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val PKEY_AppUserModel_StartPinOption: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

const val APPUSERMODEL_STARTPINOPTION_DEFAULT: UInt = 0x0u

const val APPUSERMODEL_STARTPINOPTION_NOPINONINSTALL: UInt = 0x1u

const val APPUSERMODEL_STARTPINOPTION_USERPINNED: UInt = 0x2u

val PKEY_AppUserModel_ToastActivatorCLSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val PKEY_AppUserModel_UninstallCommand: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val PKEY_AppUserModel_VisualElementsManifestHintPath: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9f4c2855u, 0x9f79u, 0x4b39u, 0xa8d0e1d42de1d5f3uL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val PKEY_EdgeGesture_DisableTouchWhenFullscreen: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x32ce38b2u, 0x2c9au, 0x41b1u, 0x9bc5b3784394aa44uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Software_DateLastUsed: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x841e4f90u, 0xff59u, 0x4d16u, 0x8947e81bbffab36duL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val PKEY_Software_ProductName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xcef7d53u, 0xfa64u, 0x11d1u, 0xa2030000f81fedeeuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Sync_Comments: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val PKEY_Sync_ConflictDescription: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xce50c159u, 0x2fb8u, 0x41fdu, 0xbe68d3e042e274bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Sync_ConflictFirstLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xce50c159u, 0x2fb8u, 0x41fdu, 0xbe68d3e042e274bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Sync_ConflictSecondLocation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xce50c159u, 0x2fb8u, 0x41fdu, 0xbe68d3e042e274bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_Sync_HandlerCollectionID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Sync_HandlerID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Sync_HandlerName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xce50c159u, 0x2fb8u, 0x41fdu, 0xbe68d3e042e274bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Sync_HandlerType: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

const val SYNC_HANDLERTYPE_OTHER: UInt = 0x0u

const val SYNC_HANDLERTYPE_PROGRAMS: UInt = 0x1u

const val SYNC_HANDLERTYPE_DEVICES: UInt = 0x2u

const val SYNC_HANDLERTYPE_FOLDERS: UInt = 0x3u

const val SYNC_HANDLERTYPE_WEBSERVICES: UInt = 0x4u

const val SYNC_HANDLERTYPE_COMPUTERS: UInt = 0x5u

val PKEY_Sync_HandlerTypeLabel: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Sync_ItemID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Sync_ItemName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xce50c159u, 0x2fb8u, 0x41fdu, 0xbe68d3e042e274bcuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Sync_ProgressPercentage: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val PKEY_Sync_State: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

const val SYNC_STATE_NOTSETUP: UInt = 0x0u

const val SYNC_STATE_SYNCNOTRUN: UInt = 0x1u

const val SYNC_STATE_IDLE: UInt = 0x2u

const val SYNC_STATE_ERROR: UInt = 0x3u

const val SYNC_STATE_PENDING: UInt = 0x4u

const val SYNC_STATE_SYNCING: UInt = 0x5u

val PKEY_Sync_Status: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7bd5533eu, 0xaf15u, 0x44dbu, 0xb8c8bd6624e1d032uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Task_BillingInformation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd37d52c6u, 0x261cu, 0x4303u, 0x82b308b926ac6f12uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Task_CompletionStatus: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x84d8a0au, 0xe6d5u, 0x40deu, 0xbf1fc8820e7c877cuL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Task_Owner: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8c7cc5fu, 0x60f2u, 0x4494u, 0xad7555e3e0b5add0uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Video_Compression: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val PKEY_Video_Director: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440492u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val PKEY_Video_EncodingBitrate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_Video_FourCC: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2cu
}

val PKEY_Video_FrameHeight: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Video_FrameRate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_Video_FrameWidth: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_Video_HorizontalAspectRatio: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2au
}

val PKEY_Video_IsSpherical: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x64u
}

val PKEY_Video_IsStereo: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x62u
}

val PKEY_Video_Orientation: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x63u
}

val PKEY_Video_SampleSize: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_Video_StreamName: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Video_StreamNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val PKEY_Video_TotalBitrate: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2bu
}

val PKEY_Video_TranscodedForSync: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2eu
}

val PKEY_Video_VerticalAspectRatio: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64440491u, 0x4c8bu, 0x11d1u, 0x8b70080036b11a03uL).place(fmtid.ptr.reinterpret())
    pid = 0x2du
}

val PKEY_Volume_FileSystem: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b35u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_Volume_IsMappedDrive: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x149c0b69u, 0x2c2du, 0x48fcu, 0x808fd318d78c4636uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_Volume_IsRoot: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x9b174b35u, 0x40ffu, 0x11d2u, 0xa27e00c04fc30871uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

const val ACT_AUTHORIZE_ON_RESUME: UInt = 0x1u

const val ACT_AUTHORIZE_ON_SESSION_UNLOCK: UInt = 0x2u

const val ACT_UNAUTHORIZE_ON_SUSPEND: UInt = 0x1u

const val ACT_UNAUTHORIZE_ON_SESSION_LOCK: UInt = 0x2u

const val ES_RESERVED_COM_ERROR_START: UInt = 0x0u

const val ES_RESERVED_COM_ERROR_END: UInt = 0x1ffu

const val ES_GENERAL_ERROR_START: UInt = 0x200u

const val ES_GENERAL_ERROR_END: UInt = 0x3ffu

const val ES_AUTHN_ERROR_START: UInt = 0x400u

const val ES_AUTHN_ERROR_END: UInt = 0x4ffu

const val ES_RESERVED_SILO_ERROR_START: UInt = 0x500u

const val ES_RESERVED_SILO_ERROR_END: UInt = 0xfffu

const val ES_PW_SILO_ERROR_START: UInt = 0x1100u

const val ES_PW_SILO_ERROR_END: UInt = 0x11ffu

const val ES_RESERVED_SILO_SPECIFIC_ERROR_START: UInt = 0x1200u

const val ES_RESERVED_SILO_SPECIFIC_ERROR_END: UInt = 0xbfffu

const val ES_VENDOR_ERROR_START: UInt = 0xc000u

const val ES_VENDOR_ERROR_END: UInt = 0xffffu

const val FACILITY_ENHANCED_STORAGE: UInt = 0x4u

const val ES_E_INVALID_RESPONSE: UInt = 0xc0040200u

const val ES_E_UNPROVISIONED_HARDWARE: UInt = 0xc0040204u

const val ES_E_UNSUPPORTED_HARDWARE: UInt = 0xc0040205u

const val ES_E_INCOMPLETE_COMMAND: UInt = 0xc0040206u

const val ES_E_BAD_SEQUENCE: UInt = 0xc0040207u

const val ES_E_NO_PROBE: UInt = 0xc0040208u

const val ES_E_INVALID_SILO: UInt = 0xc0040209u

const val ES_E_INVALID_CAPABILITY: UInt = 0xc004020au

const val ES_E_GROUP_POLICY_FORBIDDEN_USE: UInt = 0xc004020bu

const val ES_E_GROUP_POLICY_FORBIDDEN_OPERATION: UInt = 0xc004020cu

const val ES_E_INVALID_PARAM_COMBINATION: UInt = 0xc004020du

const val ES_E_INVALID_PARAM_LENGTH: UInt = 0xc004020eu

const val ES_E_INCONSISTENT_PARAM_LENGTH: UInt = 0xc004020fu

const val ES_E_NO_AUTHENTICATION_REQUIRED: UInt = 0xc0040400u

const val ES_E_INVALID_FIELD_IDENTIFIER: UInt = 0xc0041100u

const val ES_E_CHALLENGE_MISMATCH: UInt = 0xc0041101u

const val ES_E_CHALLENGE_SIZE_MISMATCH: UInt = 0xc0041102u

const val ES_E_FRIENDLY_NAME_TOO_LONG: UInt = 0xc0041103u

const val ES_E_SILO_NAME_TOO_LONG: UInt = 0xc0041104u

const val ES_E_PASSWORD_TOO_LONG: UInt = 0xc0041105u

const val ES_E_PASSWORD_HINT_TOO_LONG: UInt = 0xc0041106u

const val ES_E_OTHER_SECURITY_PROTOCOL_ACTIVE: UInt = 0xc0041107u

const val ES_E_DEVICE_DIGEST_MISSING: UInt = 0xc0041108u

const val ES_E_NOT_AUTHORIZED_UNEXPECTED: UInt = 0xc0041109u

const val ES_E_AUTHORIZED_UNEXPECTED: UInt = 0xc004110au

const val ES_E_PROVISIONED_UNEXPECTED: UInt = 0xc004110bu

const val ES_E_UNKNOWN_DIGEST_ALGORITHM: UInt = 0xc004110cu

class ENHANCED_STORAGE_PASSWORD_SILO_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var CurrentAdminFailures: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var CurrentUserFailures: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var TotalUserAuthenticationCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TotalAdminAuthenticationCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FipsCompliant: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var SecurityIDAvailable: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var InitializeInProgress: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ITMSArmed: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ITMSArmable: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var UserCreated: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ResetOnPORDefault: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var ResetOnPORCurrent: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var MaxAdminFailures: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var MaxUserFailures: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var TimeToCompleteInitialization: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var TimeRemainingToCompleteInitialization: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MinTimeToAuthenticate: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var MaxAdminPasswordSize: UByte
        get() = memberAt<UByteVar>(60L).value
        set(value) {
            memberAt<UByteVar>(60L).value = value
        }
    var MinAdminPasswordSize: UByte
        get() = memberAt<UByteVar>(61L).value
        set(value) {
            memberAt<UByteVar>(61L).value = value
        }
    var MaxAdminHintSize: UByte
        get() = memberAt<UByteVar>(62L).value
        set(value) {
            memberAt<UByteVar>(62L).value = value
        }
    var MaxUserPasswordSize: UByte
        get() = memberAt<UByteVar>(63L).value
        set(value) {
            memberAt<UByteVar>(63L).value = value
        }
    var MinUserPasswordSize: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var MaxUserHintSize: UByte
        get() = memberAt<UByteVar>(65L).value
        set(value) {
            memberAt<UByteVar>(65L).value = value
        }
    var MaxUserNameSize: UByte
        get() = memberAt<UByteVar>(66L).value
        set(value) {
            memberAt<UByteVar>(66L).value = value
        }
    var MaxSiloNameSize: UByte
        get() = memberAt<UByteVar>(67L).value
        set(value) {
            memberAt<UByteVar>(67L).value = value
        }
    var MaxChallengeSize: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
}

val EnhancedStorageACT: CValue<GUID> get() = guidOf(0xaf076a15u, 0x2eceu, 0x4ad4u, 0xbb2129f040e176d8uL)

val EnhancedStorageSilo: CValue<GUID> get() = guidOf(0xcb25220cu, 0x76c7u, 0x4feeu, 0x842bf3383cd022bcuL)

val EnhancedStorageSiloAction: CValue<GUID> get() = guidOf(0x886d29ddu, 0xb506u, 0x466bu, 0x9fbfb44ff383fb3fuL)

val EnumEnhancedStorageACT: CValue<GUID> get() = guidOf(0xfe841493u, 0x835cu, 0x4fa3u, 0xb6ccb4b2d4719848uL)

private fun abiIEnhancedStorageACT_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIEnhancedStorageACT_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnhancedStorageACT_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageACT_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageACT_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageACT_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IEnhancedStorageACT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Authorize(hwndParent: UInt, dwFlags: UInt): Int = checkHresult(abiIEnhancedStorageACT_3(ptr, hwndParent, dwFlags))
    fun Unauthorize(): Int = checkHresult(abiIEnhancedStorageACT_4(ptr))
    fun GetAuthorizationState(pState: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT_5(ptr, pState))
    fun GetAuthorizationState(pState: CValuesRef<*>?): Int = memScoped { GetAuthorizationState(pState?.getPointer(this)) }
    fun GetMatchingVolume(ppwszVolume: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT_6(ptr, ppwszVolume))
    fun GetMatchingVolume(ppwszVolume: CValuesRef<*>?): Int = memScoped { GetMatchingVolume(ppwszVolume?.getPointer(this)) }
    fun GetUniqueIdentity(ppwszIdentity: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT_7(ptr, ppwszIdentity))
    fun GetUniqueIdentity(ppwszIdentity: CValuesRef<*>?): Int = memScoped { GetUniqueIdentity(ppwszIdentity?.getPointer(this)) }
    fun GetSilos(pppIEnhancedStorageSilos: CPointer<*>?, pcEnhancedStorageSilos: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT_8(ptr, pppIEnhancedStorageSilos, pcEnhancedStorageSilos))
    fun GetSilos(pppIEnhancedStorageSilos: CValuesRef<*>?, pcEnhancedStorageSilos: CValuesRef<*>?): Int = memScoped { GetSilos(pppIEnhancedStorageSilos?.getPointer(this), pcEnhancedStorageSilos?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e7781f4u, 0xe0f2u, 0x4239u, 0xb976a01abab52930uL)
    }
}

interface IEnhancedStorageACTImpl {
    fun Authorize(hwndParent: UInt, dwFlags: UInt): Int
    fun Unauthorize(): Int
    fun GetAuthorizationState(pState: COpaquePointer?): Int
    fun GetMatchingVolume(ppwszVolume: COpaquePointer?): Int
    fun GetUniqueIdentity(ppwszIdentity: COpaquePointer?): Int
    fun GetSilos(pppIEnhancedStorageSilos: COpaquePointer?, pcEnhancedStorageSilos: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e7781f4u, 0xe0f2u, 0x4239u, 0xb976a01abab52930uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e7781f4u, 0xe0f2u, 0x4239u, 0xb976a01abab52930uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IEnhancedStorageACTImpl).Authorize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACTImpl).Unauthorize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACTImpl).GetAuthorizationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACTImpl).GetMatchingVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACTImpl).GetUniqueIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACTImpl).GetSilos(a0, a1) } },
            ))
        }
    }
}

private fun abiIEnhancedStorageACT2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageACT2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnhancedStorageACT2(ptr: COpaquePointer) : IEnhancedStorageACT(ptr) {
    fun GetDeviceName(ppwszDeviceName: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT2_9(ptr, ppwszDeviceName))
    fun GetDeviceName(ppwszDeviceName: CValuesRef<*>?): Int = memScoped { GetDeviceName(ppwszDeviceName?.getPointer(this)) }
    fun IsDeviceRemovable(pIsDeviceRemovable: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT2_10(ptr, pIsDeviceRemovable))
    fun IsDeviceRemovable(pIsDeviceRemovable: CValuesRef<*>?): Int = memScoped { IsDeviceRemovable(pIsDeviceRemovable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4da57d2eu, 0x8eb3u, 0x41f6u, 0xa07e98b52b88242buL)
    }
}

interface IEnhancedStorageACT2Impl : IEnhancedStorageACTImpl {
    fun GetDeviceName(ppwszDeviceName: COpaquePointer?): Int
    fun IsDeviceRemovable(pIsDeviceRemovable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4da57d2eu, 0x8eb3u, 0x41f6u, 0xa07e98b52b88242buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4da57d2eu, 0x8eb3u, 0x41f6u, 0xa07e98b52b88242buL), guidOf(0x6e7781f4u, 0xe0f2u, 0x4239u, 0xb976a01abab52930uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IEnhancedStorageACT2Impl).Authorize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).Unauthorize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).GetAuthorizationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).GetMatchingVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).GetUniqueIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).GetSilos(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).GetDeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT2Impl).IsDeviceRemovable(a0) } },
            ))
        }
    }
}

private fun abiIEnhancedStorageACT3_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnhancedStorageACT3_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageACT3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnhancedStorageACT3(ptr: COpaquePointer) : IEnhancedStorageACT2(ptr) {
    fun UnauthorizeEx(dwFlags: UInt): Int = checkHresult(abiIEnhancedStorageACT3_11(ptr, dwFlags))
    fun IsQueueFrozen(pIsQueueFrozen: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT3_12(ptr, pIsQueueFrozen))
    fun IsQueueFrozen(pIsQueueFrozen: CValuesRef<*>?): Int = memScoped { IsQueueFrozen(pIsQueueFrozen?.getPointer(this)) }
    fun GetShellExtSupport(pShellExtSupport: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageACT3_13(ptr, pShellExtSupport))
    fun GetShellExtSupport(pShellExtSupport: CValuesRef<*>?): Int = memScoped { GetShellExtSupport(pShellExtSupport?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22150a1u, 0x113du, 0x11dfu, 0xbb61001aa01bbc58uL)
    }
}

interface IEnhancedStorageACT3Impl : IEnhancedStorageACT2Impl {
    fun UnauthorizeEx(dwFlags: UInt): Int
    fun IsQueueFrozen(pIsQueueFrozen: COpaquePointer?): Int
    fun GetShellExtSupport(pShellExtSupport: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22150a1u, 0x113du, 0x11dfu, 0xbb61001aa01bbc58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22150a1u, 0x113du, 0x11dfu, 0xbb61001aa01bbc58uL), guidOf(0x4da57d2eu, 0x8eb3u, 0x41f6u, 0xa07e98b52b88242buL), guidOf(0x6e7781f4u, 0xe0f2u, 0x4239u, 0xb976a01abab52930uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IEnhancedStorageACT3Impl).Authorize(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).Unauthorize() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).GetAuthorizationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).GetMatchingVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).GetUniqueIdentity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).GetSilos(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).GetDeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).IsDeviceRemovable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnhancedStorageACT3Impl).UnauthorizeEx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).IsQueueFrozen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageACT3Impl).GetShellExtSupport(a0) } },
            ))
        }
    }
}

private fun abiIEnhancedStorageSilo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageSilo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEnhancedStorageSilo_5(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIEnhancedStorageSilo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageSilo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnhancedStorageSilo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInfo(pSiloInfo: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSilo_3(ptr, pSiloInfo))
    fun GetInfo(pSiloInfo: CValuesRef<*>?): Int = memScoped { GetInfo(pSiloInfo?.getPointer(this)) }
    fun GetActions(pppIEnhancedStorageSiloActions: CPointer<*>?, pcEnhancedStorageSiloActions: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSilo_4(ptr, pppIEnhancedStorageSiloActions, pcEnhancedStorageSiloActions))
    fun GetActions(pppIEnhancedStorageSiloActions: CValuesRef<*>?, pcEnhancedStorageSiloActions: CValuesRef<*>?): Int = memScoped { GetActions(pppIEnhancedStorageSiloActions?.getPointer(this), pcEnhancedStorageSiloActions?.getPointer(this)) }
    fun SendCommand(Command: UByte, pbCommandBuffer: CPointer<*>?, cbCommandBuffer: UInt, pbResponseBuffer: CPointer<*>?, pcbResponseBuffer: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSilo_5(ptr, Command, pbCommandBuffer, cbCommandBuffer, pbResponseBuffer, pcbResponseBuffer))
    fun SendCommand(Command: UByte, pbCommandBuffer: CValuesRef<*>?, cbCommandBuffer: UInt, pbResponseBuffer: CValuesRef<*>?, pcbResponseBuffer: CValuesRef<*>?): Int = memScoped { SendCommand(Command, pbCommandBuffer?.getPointer(this), cbCommandBuffer, pbResponseBuffer?.getPointer(this), pcbResponseBuffer?.getPointer(this)) }
    fun GetPortableDevice(ppIPortableDevice: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSilo_6(ptr, ppIPortableDevice))
    fun GetPortableDevice(ppIPortableDevice: CValuesRef<*>?): Int = memScoped { GetPortableDevice(ppIPortableDevice?.getPointer(this)) }
    fun GetDevicePath(ppwszSiloDevicePath: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSilo_7(ptr, ppwszSiloDevicePath))
    fun GetDevicePath(ppwszSiloDevicePath: CValuesRef<*>?): Int = memScoped { GetDevicePath(ppwszSiloDevicePath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5aef78c6u, 0x2242u, 0x4703u, 0xbf4944b29357a359uL)
    }
}

interface IEnhancedStorageSiloImpl {
    fun GetInfo(pSiloInfo: COpaquePointer?): Int
    fun GetActions(pppIEnhancedStorageSiloActions: COpaquePointer?, pcEnhancedStorageSiloActions: COpaquePointer?): Int
    fun SendCommand(Command: UByte, pbCommandBuffer: COpaquePointer?, cbCommandBuffer: UInt, pbResponseBuffer: COpaquePointer?, pcbResponseBuffer: COpaquePointer?): Int
    fun GetPortableDevice(ppIPortableDevice: COpaquePointer?): Int
    fun GetDevicePath(ppwszSiloDevicePath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5aef78c6u, 0x2242u, 0x4703u, 0xbf4944b29357a359uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5aef78c6u, 0x2242u, 0x4703u, 0xbf4944b29357a359uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloImpl).GetInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloImpl).GetActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UByte, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloImpl).SendCommand(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloImpl).GetPortableDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloImpl).GetDevicePath(a0) } },
            ))
        }
    }
}

private fun abiIEnhancedStorageSiloAction_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageSiloAction_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedStorageSiloAction_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IEnhancedStorageSiloAction(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(ppwszActionName: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSiloAction_3(ptr, ppwszActionName))
    fun GetName(ppwszActionName: CValuesRef<*>?): Int = memScoped { GetName(ppwszActionName?.getPointer(this)) }
    fun GetDescription(ppwszActionDescription: CPointer<*>?): Int = checkHresult(abiIEnhancedStorageSiloAction_4(ptr, ppwszActionDescription))
    fun GetDescription(ppwszActionDescription: CValuesRef<*>?): Int = memScoped { GetDescription(ppwszActionDescription?.getPointer(this)) }
    fun Invoke(): Int = checkHresult(abiIEnhancedStorageSiloAction_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6f7f311u, 0x206fu, 0x4ff8u, 0x9c4b27efee77a86fuL)
    }
}

interface IEnhancedStorageSiloActionImpl {
    fun GetName(ppwszActionName: COpaquePointer?): Int
    fun GetDescription(ppwszActionDescription: COpaquePointer?): Int
    fun Invoke(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6f7f311u, 0x206fu, 0x4ff8u, 0x9c4b27efee77a86fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6f7f311u, 0x206fu, 0x4ff8u, 0x9c4b27efee77a86fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloActionImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloActionImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnhancedStorageSiloActionImpl).Invoke() } },
            ))
        }
    }
}

private fun abiIEnumEnhancedStorageACT_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEnumEnhancedStorageACT_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IEnumEnhancedStorageACT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetACTs(pppIEnhancedStorageACTs: CPointer<*>?, pcEnhancedStorageACTs: CPointer<*>?): Int = checkHresult(abiIEnumEnhancedStorageACT_3(ptr, pppIEnhancedStorageACTs, pcEnhancedStorageACTs))
    fun GetACTs(pppIEnhancedStorageACTs: CValuesRef<*>?, pcEnhancedStorageACTs: CValuesRef<*>?): Int = memScoped { GetACTs(pppIEnhancedStorageACTs?.getPointer(this), pcEnhancedStorageACTs?.getPointer(this)) }
    fun GetMatchingACT(szVolume: CPointer<*>?, ppIEnhancedStorageACT: CPointer<*>?): Int = checkHresult(abiIEnumEnhancedStorageACT_4(ptr, szVolume, ppIEnhancedStorageACT))
    fun GetMatchingACT(szVolume: CValuesRef<*>?, ppIEnhancedStorageACT: CValuesRef<*>?): Int = memScoped { GetMatchingACT(szVolume?.getPointer(this), ppIEnhancedStorageACT?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b224bdu, 0x1335u, 0x4631u, 0xa7ffcfd3a92646d7uL)
    }
}

interface IEnumEnhancedStorageACTImpl {
    fun GetACTs(pppIEnhancedStorageACTs: COpaquePointer?, pcEnhancedStorageACTs: COpaquePointer?): Int
    fun GetMatchingACT(szVolume: COpaquePointer?, ppIEnhancedStorageACT: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b224bdu, 0x1335u, 0x4631u, 0xa7ffcfd3a92646d7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b224bdu, 0x1335u, 0x4631u, 0xa7ffcfd3a92646d7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnumEnhancedStorageACTImpl).GetACTs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEnumEnhancedStorageACTImpl).GetMatchingACT(a0, a1) } },
            ))
        }
    }
}

class SILO_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulSTID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SpecificationMajor: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var SpecificationMinor: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var ImplementationMajor: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ImplementationMinor: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var type: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var capabilities: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

