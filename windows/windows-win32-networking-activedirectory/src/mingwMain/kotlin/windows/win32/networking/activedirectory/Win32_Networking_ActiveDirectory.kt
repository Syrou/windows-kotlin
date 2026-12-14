@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.activedirectory

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(158)

typealias ADSI_DIALECT_ENUM = Int

const val ADSI_DIALECT_LDAP: Int = 0

const val ADSI_DIALECT_SQL: Int = 1

class ADSPROPERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hwndPage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPageTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszObjPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszObjClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var pszError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class ADSPROPINITPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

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
    var hr: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pDsObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzCN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pWritableAttrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias ADSTYPE = Int

const val ADSTYPE_INVALID: Int = 0

const val ADSTYPE_DN_STRING: Int = 1

const val ADSTYPE_CASE_EXACT_STRING: Int = 2

const val ADSTYPE_CASE_IGNORE_STRING: Int = 3

const val ADSTYPE_PRINTABLE_STRING: Int = 4

const val ADSTYPE_NUMERIC_STRING: Int = 5

const val ADSTYPE_BOOLEAN: Int = 6

const val ADSTYPE_INTEGER: Int = 7

const val ADSTYPE_OCTET_STRING: Int = 8

const val ADSTYPE_UTC_TIME: Int = 9

const val ADSTYPE_LARGE_INTEGER: Int = 10

const val ADSTYPE_PROV_SPECIFIC: Int = 11

const val ADSTYPE_OBJECT_CLASS: Int = 12

const val ADSTYPE_CASEIGNORE_LIST: Int = 13

const val ADSTYPE_OCTET_LIST: Int = 14

const val ADSTYPE_PATH: Int = 15

const val ADSTYPE_POSTALADDRESS: Int = 16

const val ADSTYPE_TIMESTAMP: Int = 17

const val ADSTYPE_BACKLINK: Int = 18

const val ADSTYPE_TYPEDNAME: Int = 19

const val ADSTYPE_HOLD: Int = 20

const val ADSTYPE_NETADDRESS: Int = 21

const val ADSTYPE_REPLICAPOINTER: Int = 22

const val ADSTYPE_FAXNUMBER: Int = 23

const val ADSTYPE_EMAIL: Int = 24

const val ADSTYPE_NT_SECURITY_DESCRIPTOR: Int = 25

const val ADSTYPE_UNKNOWN: Int = 26

const val ADSTYPE_DN_WITH_BINARY: Int = 27

const val ADSTYPE_DN_WITH_STRING: Int = 28

class ADSVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var DNString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var CaseExactString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var CaseIgnoreString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var PrintableString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var NumericString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Boolean: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Integer: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val OctetString: ADS_OCTET_STRING get() = memberAt(0L)
        val UTCTime: platform.windows.SYSTEMTIME get() = memberAt(0L)
        var LargeInteger: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var ClassName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val ProviderSpecific: ADS_PROV_SPECIFIC get() = memberAt(0L)
        var pCaseIgnoreList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pOctetList: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pPath: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pPostalAddress: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Timestamp: ADS_TIMESTAMP get() = memberAt(0L)
        val BackLink: ADS_BACKLINK get() = memberAt(0L)
        var pTypedName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Hold: ADS_HOLD get() = memberAt(0L)
        var pNetAddress: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pReplicaPointer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pFaxNumber: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val Email: ADS_EMAIL get() = memberAt(0L)
        val SecurityDescriptor: ADS_NT_SECURITY_DESCRIPTOR get() = memberAt(0L)
        var pDNWithBinary: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pDNWithString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias ADS_ACEFLAG_ENUM = Int

const val ADS_ACEFLAG_INHERIT_ACE: Int = 2

const val ADS_ACEFLAG_NO_PROPAGATE_INHERIT_ACE: Int = 4

const val ADS_ACEFLAG_INHERIT_ONLY_ACE: Int = 8

const val ADS_ACEFLAG_INHERITED_ACE: Int = 16

const val ADS_ACEFLAG_VALID_INHERIT_FLAGS: Int = 31

const val ADS_ACEFLAG_SUCCESSFUL_ACCESS: Int = 64

const val ADS_ACEFLAG_FAILED_ACCESS: Int = 128

typealias ADS_ACETYPE_ENUM = Int

const val ADS_ACETYPE_ACCESS_ALLOWED: Int = 0

const val ADS_ACETYPE_ACCESS_DENIED: Int = 1

const val ADS_ACETYPE_SYSTEM_AUDIT: Int = 2

const val ADS_ACETYPE_ACCESS_ALLOWED_OBJECT: Int = 5

const val ADS_ACETYPE_ACCESS_DENIED_OBJECT: Int = 6

const val ADS_ACETYPE_SYSTEM_AUDIT_OBJECT: Int = 7

const val ADS_ACETYPE_SYSTEM_ALARM_OBJECT: Int = 8

const val ADS_ACETYPE_ACCESS_ALLOWED_CALLBACK: Int = 9

const val ADS_ACETYPE_ACCESS_DENIED_CALLBACK: Int = 10

const val ADS_ACETYPE_ACCESS_ALLOWED_CALLBACK_OBJECT: Int = 11

const val ADS_ACETYPE_ACCESS_DENIED_CALLBACK_OBJECT: Int = 12

const val ADS_ACETYPE_SYSTEM_AUDIT_CALLBACK: Int = 13

const val ADS_ACETYPE_SYSTEM_ALARM_CALLBACK: Int = 14

const val ADS_ACETYPE_SYSTEM_AUDIT_CALLBACK_OBJECT: Int = 15

const val ADS_ACETYPE_SYSTEM_ALARM_CALLBACK_OBJECT: Int = 16

class ADS_ATTR_DEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszAttrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwADsType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwMinRange: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMaxRange: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fMultiValued: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class ADS_ATTR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszAttrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwControlCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwADsType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pADsValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwNumValues: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias ADS_AUTHENTICATION_ENUM = UInt

const val ADS_SECURE_AUTHENTICATION: UInt = 0x1u

const val ADS_USE_ENCRYPTION: UInt = 0x2u

const val ADS_USE_SSL: UInt = 0x2u

const val ADS_READONLY_SERVER: UInt = 0x4u

const val ADS_PROMPT_CREDENTIALS: UInt = 0x8u

const val ADS_NO_AUTHENTICATION: UInt = 0x10u

const val ADS_FAST_BIND: UInt = 0x20u

const val ADS_USE_SIGNING: UInt = 0x40u

const val ADS_USE_SEALING: UInt = 0x80u

const val ADS_USE_DELEGATION: UInt = 0x100u

const val ADS_SERVER_BIND: UInt = 0x200u

const val ADS_NO_REFERRAL_CHASING: UInt = 0x400u

const val ADS_AUTH_RESERVED: UInt = 0x80000000u

class ADS_BACKLINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RemoteID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ADS_CASEIGNORE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var String: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias ADS_CHASE_REFERRALS_ENUM = Int

const val ADS_CHASE_REFERRALS_NEVER: Int = 0

const val ADS_CHASE_REFERRALS_SUBORDINATE: Int = 32

const val ADS_CHASE_REFERRALS_EXTERNAL: Int = 64

const val ADS_CHASE_REFERRALS_ALWAYS: Int = 96

class ADS_CLASS_DEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var pszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwMandatoryAttrs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ppszMandatoryAttrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var optionalAttrs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ppszOptionalAttrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwNamingAttrs: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ppszNamingAttrs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwSuperClasses: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ppszSuperClasses: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var fIsContainer: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

typealias ADS_DEREFENUM = Int

const val ADS_DEREF_NEVER: Int = 0

const val ADS_DEREF_SEARCHING: Int = 1

const val ADS_DEREF_FINDING: Int = 2

const val ADS_DEREF_ALWAYS: Int = 3

typealias ADS_DISPLAY_ENUM = Int

const val ADS_DISPLAY_FULL: Int = 1

const val ADS_DISPLAY_VALUE_ONLY: Int = 2

class ADS_DN_WITH_BINARY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpBinaryValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszDNString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class ADS_DN_WITH_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszStringValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszDNString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ADS_EMAIL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias ADS_ESCAPE_MODE_ENUM = Int

const val ADS_ESCAPEDMODE_DEFAULT: Int = 1

const val ADS_ESCAPEDMODE_ON: Int = 2

const val ADS_ESCAPEDMODE_OFF: Int = 3

const val ADS_ESCAPEDMODE_OFF_EX: Int = 4

class ADS_FAXNUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var TelephoneNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var NumberOfBits: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Parameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias ADS_FLAGTYPE_ENUM = Int

const val ADS_FLAG_OBJECT_TYPE_PRESENT: Int = 1

const val ADS_FLAG_INHERITED_OBJECT_TYPE_PRESENT: Int = 2

typealias ADS_FORMAT_ENUM = Int

const val ADS_FORMAT_WINDOWS: Int = 1

const val ADS_FORMAT_WINDOWS_NO_SERVER: Int = 2

const val ADS_FORMAT_WINDOWS_DN: Int = 3

const val ADS_FORMAT_WINDOWS_PARENT: Int = 4

const val ADS_FORMAT_X500: Int = 5

const val ADS_FORMAT_X500_NO_SERVER: Int = 6

const val ADS_FORMAT_X500_DN: Int = 7

const val ADS_FORMAT_X500_PARENT: Int = 8

const val ADS_FORMAT_SERVER: Int = 9

const val ADS_FORMAT_PROVIDER: Int = 10

const val ADS_FORMAT_LEAF: Int = 11

typealias ADS_GROUP_TYPE_ENUM = Int

const val ADS_GROUP_TYPE_GLOBAL_GROUP: Int = 2

const val ADS_GROUP_TYPE_DOMAIN_LOCAL_GROUP: Int = 4

const val ADS_GROUP_TYPE_LOCAL_GROUP: Int = 4

const val ADS_GROUP_TYPE_UNIVERSAL_GROUP: Int = 8

const val ADS_GROUP_TYPE_SECURITY_ENABLED: Int = -2147483648

class ADS_HOLD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Amount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias ADS_NAME_INITTYPE_ENUM = Int

const val ADS_NAME_INITTYPE_DOMAIN: Int = 1

const val ADS_NAME_INITTYPE_SERVER: Int = 2

const val ADS_NAME_INITTYPE_GC: Int = 3

typealias ADS_NAME_TYPE_ENUM = Int

const val ADS_NAME_TYPE_1779: Int = 1

const val ADS_NAME_TYPE_CANONICAL: Int = 2

const val ADS_NAME_TYPE_NT4: Int = 3

const val ADS_NAME_TYPE_DISPLAY: Int = 4

const val ADS_NAME_TYPE_DOMAIN_SIMPLE: Int = 5

const val ADS_NAME_TYPE_ENTERPRISE_SIMPLE: Int = 6

const val ADS_NAME_TYPE_GUID: Int = 7

const val ADS_NAME_TYPE_UNKNOWN: Int = 8

const val ADS_NAME_TYPE_USER_PRINCIPAL_NAME: Int = 9

const val ADS_NAME_TYPE_CANONICAL_EX: Int = 10

const val ADS_NAME_TYPE_SERVICE_PRINCIPAL_NAME: Int = 11

const val ADS_NAME_TYPE_SID_OR_SID_HISTORY_NAME: Int = 12

class ADS_NETADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AddressType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AddressLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ADS_NT_SECURITY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ADS_OBJECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszRDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszObjectDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszParentDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszSchemaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class ADS_OCTET_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class ADS_OCTET_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias ADS_OPTION_ENUM = Int

const val ADS_OPTION_SERVERNAME: Int = 0

const val ADS_OPTION_REFERRALS: Int = 1

const val ADS_OPTION_PAGE_SIZE: Int = 2

const val ADS_OPTION_SECURITY_MASK: Int = 3

const val ADS_OPTION_MUTUAL_AUTH_STATUS: Int = 4

const val ADS_OPTION_QUOTA: Int = 5

const val ADS_OPTION_PASSWORD_PORTNUMBER: Int = 6

const val ADS_OPTION_PASSWORD_METHOD: Int = 7

const val ADS_OPTION_ACCUMULATIVE_MODIFICATION: Int = 8

const val ADS_OPTION_SKIP_SID_LOOKUP: Int = 9

typealias ADS_PASSWORD_ENCODING_ENUM = Int

const val ADS_PASSWORD_ENCODE_REQUIRE_SSL: Int = 0

const val ADS_PASSWORD_ENCODE_CLEAR: Int = 1

class ADS_PATH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias ADS_PATHTYPE_ENUM = Int

const val ADS_PATH_FILE: Int = 1

const val ADS_PATH_FILESHARE: Int = 2

const val ADS_PATH_REGISTRY: Int = 3

class ADS_POSTALADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val PostalAddress: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
}

typealias ADS_PREFERENCES_ENUM = Int

const val ADSIPROP_ASYNCHRONOUS: Int = 0

const val ADSIPROP_DEREF_ALIASES: Int = 1

const val ADSIPROP_SIZE_LIMIT: Int = 2

const val ADSIPROP_TIME_LIMIT: Int = 3

const val ADSIPROP_ATTRIBTYPES_ONLY: Int = 4

const val ADSIPROP_SEARCH_SCOPE: Int = 5

const val ADSIPROP_TIMEOUT: Int = 6

const val ADSIPROP_PAGESIZE: Int = 7

const val ADSIPROP_PAGED_TIME_LIMIT: Int = 8

const val ADSIPROP_CHASE_REFERRALS: Int = 9

const val ADSIPROP_SORT_ON: Int = 10

const val ADSIPROP_CACHE_RESULTS: Int = 11

const val ADSIPROP_ADSIFLAG: Int = 12

typealias ADS_PROPERTY_OPERATION_ENUM = Int

const val ADS_PROPERTY_CLEAR: Int = 1

const val ADS_PROPERTY_UPDATE: Int = 2

const val ADS_PROPERTY_APPEND: Int = 3

const val ADS_PROPERTY_DELETE: Int = 4

class ADS_PROV_SPECIFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ADS_REPLICAPOINTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ReplicaType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ReplicaNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ReplicaAddressHints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias ADS_RIGHTS_ENUM = Int

const val ADS_RIGHT_DELETE: Int = 65536

const val ADS_RIGHT_READ_CONTROL: Int = 131072

const val ADS_RIGHT_WRITE_DAC: Int = 262144

const val ADS_RIGHT_WRITE_OWNER: Int = 524288

const val ADS_RIGHT_SYNCHRONIZE: Int = 1048576

const val ADS_RIGHT_ACCESS_SYSTEM_SECURITY: Int = 16777216

const val ADS_RIGHT_GENERIC_READ: Int = -2147483648

const val ADS_RIGHT_GENERIC_WRITE: Int = 1073741824

const val ADS_RIGHT_GENERIC_EXECUTE: Int = 536870912

const val ADS_RIGHT_GENERIC_ALL: Int = 268435456

const val ADS_RIGHT_DS_CREATE_CHILD: Int = 1

const val ADS_RIGHT_DS_DELETE_CHILD: Int = 2

const val ADS_RIGHT_ACTRL_DS_LIST: Int = 4

const val ADS_RIGHT_DS_SELF: Int = 8

const val ADS_RIGHT_DS_READ_PROP: Int = 16

const val ADS_RIGHT_DS_WRITE_PROP: Int = 32

const val ADS_RIGHT_DS_DELETE_TREE: Int = 64

const val ADS_RIGHT_DS_LIST_OBJECT: Int = 128

const val ADS_RIGHT_DS_CONTROL_ACCESS: Int = 256

typealias ADS_SCOPEENUM = Int

const val ADS_SCOPE_BASE: Int = 0

const val ADS_SCOPE_ONELEVEL: Int = 1

const val ADS_SCOPE_SUBTREE: Int = 2

typealias ADS_SD_CONTROL_ENUM = Int

const val ADS_SD_CONTROL_SE_OWNER_DEFAULTED: Int = 1

const val ADS_SD_CONTROL_SE_GROUP_DEFAULTED: Int = 2

const val ADS_SD_CONTROL_SE_DACL_PRESENT: Int = 4

const val ADS_SD_CONTROL_SE_DACL_DEFAULTED: Int = 8

const val ADS_SD_CONTROL_SE_SACL_PRESENT: Int = 16

const val ADS_SD_CONTROL_SE_SACL_DEFAULTED: Int = 32

const val ADS_SD_CONTROL_SE_DACL_AUTO_INHERIT_REQ: Int = 256

const val ADS_SD_CONTROL_SE_SACL_AUTO_INHERIT_REQ: Int = 512

const val ADS_SD_CONTROL_SE_DACL_AUTO_INHERITED: Int = 1024

const val ADS_SD_CONTROL_SE_SACL_AUTO_INHERITED: Int = 2048

const val ADS_SD_CONTROL_SE_DACL_PROTECTED: Int = 4096

const val ADS_SD_CONTROL_SE_SACL_PROTECTED: Int = 8192

const val ADS_SD_CONTROL_SE_SELF_RELATIVE: Int = 32768

typealias ADS_SD_FORMAT_ENUM = Int

const val ADS_SD_FORMAT_IID: Int = 1

const val ADS_SD_FORMAT_RAW: Int = 2

const val ADS_SD_FORMAT_HEXSTRING: Int = 3

typealias ADS_SD_REVISION_ENUM = Int

const val ADS_SD_REVISION_DS: Int = 4

typealias ADS_SEARCHPREF_ENUM = Int

const val ADS_SEARCHPREF_ASYNCHRONOUS: Int = 0

const val ADS_SEARCHPREF_DEREF_ALIASES: Int = 1

const val ADS_SEARCHPREF_SIZE_LIMIT: Int = 2

const val ADS_SEARCHPREF_TIME_LIMIT: Int = 3

const val ADS_SEARCHPREF_ATTRIBTYPES_ONLY: Int = 4

const val ADS_SEARCHPREF_SEARCH_SCOPE: Int = 5

const val ADS_SEARCHPREF_TIMEOUT: Int = 6

const val ADS_SEARCHPREF_PAGESIZE: Int = 7

const val ADS_SEARCHPREF_PAGED_TIME_LIMIT: Int = 8

const val ADS_SEARCHPREF_CHASE_REFERRALS: Int = 9

const val ADS_SEARCHPREF_SORT_ON: Int = 10

const val ADS_SEARCHPREF_CACHE_RESULTS: Int = 11

const val ADS_SEARCHPREF_DIRSYNC: Int = 12

const val ADS_SEARCHPREF_TOMBSTONE: Int = 13

const val ADS_SEARCHPREF_VLV: Int = 14

const val ADS_SEARCHPREF_ATTRIBUTE_QUERY: Int = 15

const val ADS_SEARCHPREF_SECURITY_MASK: Int = 16

const val ADS_SEARCHPREF_DIRSYNC_FLAG: Int = 17

const val ADS_SEARCHPREF_EXTENDED_DN: Int = 18

class ADS_SEARCHPREF_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSearchPref: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val vValue: ADSVALUE get() = memberAt(8L)
    var dwStatus: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class ADS_SEARCH_COLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszAttrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwADsType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pADsValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwNumValues: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias ADS_SEARCH_HANDLE = Long

typealias ADS_SECURITY_INFO_ENUM = Int

const val ADS_SECURITY_INFO_OWNER: Int = 1

const val ADS_SECURITY_INFO_GROUP: Int = 2

const val ADS_SECURITY_INFO_DACL: Int = 4

const val ADS_SECURITY_INFO_SACL: Int = 8

typealias ADS_SETTYPE_ENUM = Int

const val ADS_SETTYPE_FULL: Int = 1

const val ADS_SETTYPE_PROVIDER: Int = 2

const val ADS_SETTYPE_SERVER: Int = 3

const val ADS_SETTYPE_DN: Int = 4

class ADS_SORTKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszAttrType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fReverseorder: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias ADS_STATUSENUM = Int

const val ADS_STATUS_S_OK: Int = 0

const val ADS_STATUS_INVALID_SEARCHPREF: Int = 1

const val ADS_STATUS_INVALID_SEARCHPREFVALUE: Int = 2

typealias ADS_SYSTEMFLAG_ENUM = Int

const val ADS_SYSTEMFLAG_DISALLOW_DELETE: Int = -2147483648

const val ADS_SYSTEMFLAG_CONFIG_ALLOW_RENAME: Int = 1073741824

const val ADS_SYSTEMFLAG_CONFIG_ALLOW_MOVE: Int = 536870912

const val ADS_SYSTEMFLAG_CONFIG_ALLOW_LIMITED_MOVE: Int = 268435456

const val ADS_SYSTEMFLAG_DOMAIN_DISALLOW_RENAME: Int = 134217728

const val ADS_SYSTEMFLAG_DOMAIN_DISALLOW_MOVE: Int = 67108864

const val ADS_SYSTEMFLAG_CR_NTDS_NC: Int = 1

const val ADS_SYSTEMFLAG_CR_NTDS_DOMAIN: Int = 2

const val ADS_SYSTEMFLAG_ATTR_NOT_REPLICATED: Int = 1

const val ADS_SYSTEMFLAG_ATTR_IS_CONSTRUCTED: Int = 4

class ADS_TIMESTAMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var WholeSeconds: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EventID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ADS_TYPEDNAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Level: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Interval: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias ADS_USER_FLAG_ENUM = Int

const val ADS_UF_SCRIPT: Int = 1

const val ADS_UF_ACCOUNTDISABLE: Int = 2

const val ADS_UF_HOMEDIR_REQUIRED: Int = 8

const val ADS_UF_LOCKOUT: Int = 16

const val ADS_UF_PASSWD_NOTREQD: Int = 32

const val ADS_UF_PASSWD_CANT_CHANGE: Int = 64

const val ADS_UF_ENCRYPTED_TEXT_PASSWORD_ALLOWED: Int = 128

const val ADS_UF_TEMP_DUPLICATE_ACCOUNT: Int = 256

const val ADS_UF_NORMAL_ACCOUNT: Int = 512

const val ADS_UF_INTERDOMAIN_TRUST_ACCOUNT: Int = 2048

const val ADS_UF_WORKSTATION_TRUST_ACCOUNT: Int = 4096

const val ADS_UF_SERVER_TRUST_ACCOUNT: Int = 8192

const val ADS_UF_DONT_EXPIRE_PASSWD: Int = 65536

const val ADS_UF_MNS_LOGON_ACCOUNT: Int = 131072

const val ADS_UF_SMARTCARD_REQUIRED: Int = 262144

const val ADS_UF_TRUSTED_FOR_DELEGATION: Int = 524288

const val ADS_UF_NOT_DELEGATED: Int = 1048576

const val ADS_UF_USE_DES_KEY_ONLY: Int = 2097152

const val ADS_UF_DONT_REQUIRE_PREAUTH: Int = 4194304

const val ADS_UF_PASSWORD_EXPIRED: Int = 8388608

const val ADS_UF_TRUSTED_TO_AUTHENTICATE_FOR_DELEGATION: Int = 16777216

class ADS_VLV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwBeforeCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAfterCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwContentCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pszTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwContextIDLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpContextID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

val ADSystemInfo: CValue<GUID> get() = guidOf(0x50b6327fu, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL)

val ADsSecurityUtility: CValue<GUID> get() = guidOf(0xf270c64au, 0xffb8u, 0x4ae4u, 0x85fe3a75e5347966uL)

val AccessControlEntry: CValue<GUID> get() = guidOf(0xb75ac000u, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)

val AccessControlList: CValue<GUID> get() = guidOf(0xb85ea052u, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)

const val WM_ADSPROP_NOTIFY_PAGEINIT: UInt = 0x84du

const val WM_ADSPROP_NOTIFY_PAGEHWND: UInt = 0x84eu

const val WM_ADSPROP_NOTIFY_CHANGE: UInt = 0x84fu

const val WM_ADSPROP_NOTIFY_APPLY: UInt = 0x850u

const val WM_ADSPROP_NOTIFY_SETFOCUS: UInt = 0x851u

const val WM_ADSPROP_NOTIFY_FOREGROUND: UInt = 0x852u

const val WM_ADSPROP_NOTIFY_EXIT: UInt = 0x853u

const val WM_ADSPROP_NOTIFY_ERROR: UInt = 0x856u

val CLSID_CommonQuery: CValue<GUID> get() = guidOf(0x83bc5ec0u, 0x6f2au, 0x11d0u, 0xa1c400aa00c16e65uL)

const val QUERYFORM_CHANGESFORMLIST: ULong = 0x1uL

const val QUERYFORM_CHANGESOPTFORMLIST: ULong = 0x2uL

const val CQFF_NOGLOBALPAGES: UInt = 0x1u

const val CQFF_ISOPTIONAL: UInt = 0x2u

const val CQPM_INITIALIZE: UInt = 0x1u

const val CQPM_RELEASE: UInt = 0x2u

const val CQPM_ENABLE: UInt = 0x3u

const val CQPM_GETPARAMETERS: UInt = 0x5u

const val CQPM_CLEARFORM: UInt = 0x6u

const val CQPM_PERSIST: UInt = 0x7u

const val CQPM_HELP: UInt = 0x8u

const val CQPM_SETDEFAULTPARAMETERS: UInt = 0x9u

const val CQPM_HANDLERSPECIFIC: UInt = 0x10000000u

const val OQWF_OKCANCEL: UInt = 0x1u

const val OQWF_DEFAULTFORM: UInt = 0x2u

const val OQWF_SINGLESELECT: UInt = 0x4u

const val OQWF_LOADQUERY: UInt = 0x8u

const val OQWF_REMOVESCOPES: UInt = 0x10u

const val OQWF_REMOVEFORMS: UInt = 0x20u

const val OQWF_ISSUEONOPEN: UInt = 0x40u

const val OQWF_SHOWOPTIONAL: UInt = 0x80u

const val OQWF_SAVEQUERYONOK: UInt = 0x200u

const val OQWF_HIDEMENUS: UInt = 0x400u

const val OQWF_HIDESEARCHUI: UInt = 0x800u

const val OQWF_PARAMISPROPERTYBAG: UInt = 0x80000000u

val CLSID_DsAdminCreateObj: CValue<GUID> get() = guidOf(0xe301a009u, 0xf901u, 0x11d2u, 0x82b900c04f68928buL)

const val DSA_NEWOBJ_CTX_PRECOMMIT: UInt = 0x1u

const val DSA_NEWOBJ_CTX_COMMIT: UInt = 0x2u

const val DSA_NEWOBJ_CTX_POSTCOMMIT: UInt = 0x3u

const val DSA_NEWOBJ_CTX_CLEANUP: UInt = 0x4u

const val DSA_NOTIFY_DEL: UInt = 0x1u

const val DSA_NOTIFY_REN: UInt = 0x2u

const val DSA_NOTIFY_MOV: UInt = 0x4u

const val DSA_NOTIFY_PROP: UInt = 0x8u

const val DSA_NOTIFY_FLAG_ADDITIONAL_DATA: UInt = 0x2u

const val DSA_NOTIFY_FLAG_FORCE_ADDITIONAL_DATA: UInt = 0x1u

val CLSID_MicrosoftDS: CValue<GUID> get() = guidOf(0xfe1290f0u, 0xcfbdu, 0x11cfu, 0xa33000aa00c16e65uL)

val CLSID_DsPropertyPages: CValue<GUID> get() = guidOf(0xd45d530u, 0x764bu, 0x11d0u, 0xa1ca00aa00c16e65uL)

val CLSID_DsDomainTreeBrowser: CValue<GUID> get() = guidOf(0x1698790au, 0xe2b4u, 0x11d0u, 0xb0b100c04fd8dca6uL)

val CLSID_DsDisplaySpecifier: CValue<GUID> get() = guidOf(0x1ab4a8c0u, 0x6a0bu, 0x11d2u, 0xad4900c04fa31a86uL)

val CLSID_DsFolderProperties: CValue<GUID> get() = guidOf(0x9e51e0d0u, 0x6e0fu, 0x11d2u, 0x960100c04fa31a86uL)

const val DSOBJECT_ISCONTAINER: UInt = 0x1u

const val DSOBJECT_READONLYPAGES: UInt = 0x80000000u

const val DSPROVIDER_UNUSED_0: UInt = 0x1u

const val DSPROVIDER_UNUSED_1: UInt = 0x2u

const val DSPROVIDER_UNUSED_2: UInt = 0x4u

const val DSPROVIDER_UNUSED_3: UInt = 0x8u

const val DSPROVIDER_ADVANCED: UInt = 0x10u

const val DSPROVIDER_AD_LDS: UInt = 0x20u

const val CFSTR_DSOBJECTNAMES: String = "DsObjectNames"

const val CFSTR_DS_DISPLAY_SPEC_OPTIONS: String = "DsDisplaySpecOptions"

const val CFSTR_DSDISPLAYSPECOPTIONS: String = "DsDisplaySpecOptions"

const val DS_PROP_SHELL_PREFIX: String = "shell"

const val DS_PROP_ADMIN_PREFIX: String = "admin"

const val DSDSOF_HASUSERANDSERVERINFO: UInt = 0x1u

const val DSDSOF_SIMPLEAUTHENTICATE: UInt = 0x2u

const val DSDSOF_DONTSIGNSEAL: UInt = 0x4u

const val DSDSOF_DSAVAILABLE: UInt = 0x40000000u

const val CFSTR_DSPROPERTYPAGEINFO: String = "DsPropPageInfo"

const val DSPROP_ATTRCHANGED_MSG: String = "DsPropAttrChanged"

const val DBDTF_RETURNFQDN: UInt = 0x1u

const val DBDTF_RETURNMIXEDDOMAINS: UInt = 0x2u

const val DBDTF_RETURNEXTERNAL: UInt = 0x4u

const val DBDTF_RETURNINBOUND: UInt = 0x8u

const val DBDTF_RETURNINOUTBOUND: UInt = 0x10u

const val DSSSF_SIMPLEAUTHENTICATE: UInt = 0x1u

const val DSSSF_DONTSIGNSEAL: UInt = 0x2u

const val DSSSF_DSAVAILABLE: UInt = 0x80000000u

const val DSGIF_ISNORMAL: UInt = 0x0u

const val DSGIF_ISOPEN: UInt = 0x1u

const val DSGIF_ISDISABLED: UInt = 0x2u

const val DSGIF_ISMASK: UInt = 0xfu

const val DSGIF_GETDEFAULTICON: UInt = 0x10u

const val DSGIF_DEFAULTISCONTAINER: UInt = 0x20u

const val DSICCF_IGNORETREATASLEAF: UInt = 0x1u

const val DSECAF_NOTLISTED: UInt = 0x1u

const val DSCCIF_HASWIZARDDIALOG: UInt = 0x1u

const val DSCCIF_HASWIZARDPRIMARYPAGE: UInt = 0x2u

const val DSBI_NOBUTTONS: UInt = 0x1u

const val DSBI_NOLINES: UInt = 0x2u

const val DSBI_NOLINESATROOT: UInt = 0x4u

const val DSBI_CHECKBOXES: UInt = 0x100u

const val DSBI_NOROOT: UInt = 0x10000u

const val DSBI_INCLUDEHIDDEN: UInt = 0x20000u

const val DSBI_EXPANDONOPEN: UInt = 0x40000u

const val DSBI_ENTIREDIRECTORY: UInt = 0x90000u

const val DSBI_RETURN_FORMAT: UInt = 0x100000u

const val DSBI_HASCREDENTIALS: UInt = 0x200000u

const val DSBI_IGNORETREATASLEAF: UInt = 0x400000u

const val DSBI_SIMPLEAUTHENTICATE: UInt = 0x800000u

const val DSBI_RETURNOBJECTCLASS: UInt = 0x1000000u

const val DSBI_DONTSIGNSEAL: UInt = 0x2000000u

const val DSB_MAX_DISPLAYNAME_CHARS: UInt = 0x40u

const val DSBF_STATE: UInt = 0x1u

const val DSBF_ICONLOCATION: UInt = 0x2u

const val DSBF_DISPLAYNAME: UInt = 0x4u

const val DSBS_CHECKED: UInt = 0x1u

const val DSBS_HIDDEN: UInt = 0x2u

const val DSBS_ROOT: UInt = 0x4u

const val DSBM_QUERYINSERTW: UInt = 0x64u

const val DSBM_QUERYINSERTA: UInt = 0x65u

const val DSBM_QUERYINSERT: UInt = 0x64u

const val DSBM_CHANGEIMAGESTATE: UInt = 0x66u

const val DSBM_HELP: UInt = 0x67u

const val DSBM_CONTEXTMENU: UInt = 0x68u

const val DSBID_BANNER: UInt = 0x100u

const val DSBID_CONTAINERLIST: UInt = 0x101u

const val DS_FORCE_REDISCOVERY: UInt = 0x1u

const val DS_DIRECTORY_SERVICE_REQUIRED: UInt = 0x10u

const val DS_DIRECTORY_SERVICE_PREFERRED: UInt = 0x20u

const val DS_GC_SERVER_REQUIRED: UInt = 0x40u

const val DS_PDC_REQUIRED: UInt = 0x80u

const val DS_BACKGROUND_ONLY: UInt = 0x100u

const val DS_IP_REQUIRED: UInt = 0x200u

const val DS_KDC_REQUIRED: UInt = 0x400u

const val DS_TIMESERV_REQUIRED: UInt = 0x800u

const val DS_WRITABLE_REQUIRED: UInt = 0x1000u

const val DS_GOOD_TIMESERV_PREFERRED: UInt = 0x2000u

const val DS_AVOID_SELF: UInt = 0x4000u

const val DS_ONLY_LDAP_NEEDED: UInt = 0x8000u

const val DS_IS_FLAT_NAME: UInt = 0x10000u

const val DS_IS_DNS_NAME: UInt = 0x20000u

const val DS_TRY_NEXTCLOSEST_SITE: UInt = 0x40000u

const val DS_DIRECTORY_SERVICE_6_REQUIRED: UInt = 0x80000u

const val DS_WEB_SERVICE_REQUIRED: UInt = 0x100000u

const val DS_DIRECTORY_SERVICE_8_REQUIRED: UInt = 0x200000u

const val DS_DIRECTORY_SERVICE_9_REQUIRED: UInt = 0x400000u

const val DS_DIRECTORY_SERVICE_10_REQUIRED: UInt = 0x800000u

const val DS_KEY_LIST_SUPPORT_REQUIRED: UInt = 0x1000000u

const val DS_DIRECTORY_SERVICE_13_REQUIRED: UInt = 0x2000000u

const val DS_DIRECTORY_SERVICE_12_REQUIRED: UInt = 0x4000000u

const val DS_RETURN_DNS_NAME: UInt = 0x40000000u

const val DS_RETURN_FLAT_NAME: UInt = 0x80000000u

const val DS_PDC_FLAG: UInt = 0x1u

const val DS_GC_FLAG: UInt = 0x4u

const val DS_LDAP_FLAG: UInt = 0x8u

const val DS_DS_FLAG: UInt = 0x10u

const val DS_KDC_FLAG: UInt = 0x20u

const val DS_TIMESERV_FLAG: UInt = 0x40u

const val DS_CLOSEST_FLAG: UInt = 0x80u

const val DS_WRITABLE_FLAG: UInt = 0x100u

const val DS_GOOD_TIMESERV_FLAG: UInt = 0x200u

const val DS_NDNC_FLAG: UInt = 0x400u

const val DS_SELECT_SECRET_DOMAIN_6_FLAG: UInt = 0x800u

const val DS_FULL_SECRET_DOMAIN_6_FLAG: UInt = 0x1000u

const val DS_WS_FLAG: UInt = 0x2000u

const val DS_DS_8_FLAG: UInt = 0x4000u

const val DS_DS_9_FLAG: UInt = 0x8000u

const val DS_DS_10_FLAG: UInt = 0x10000u

const val DS_KEY_LIST_FLAG: UInt = 0x20000u

const val DS_DS_13_FLAG: UInt = 0x40000u

const val DS_DS_12_FLAG: UInt = 0x80000u

const val DS_PING_FLAGS: UInt = 0xfffffu

const val DS_DNS_CONTROLLER_FLAG: UInt = 0x20000000u

const val DS_DNS_DOMAIN_FLAG: UInt = 0x40000000u

const val DS_DNS_FOREST_FLAG: UInt = 0x80000000u

const val DS_DOMAIN_IN_FOREST: UInt = 0x1u

const val DS_DOMAIN_DIRECT_OUTBOUND: UInt = 0x2u

const val DS_DOMAIN_TREE_ROOT: UInt = 0x4u

const val DS_DOMAIN_PRIMARY: UInt = 0x8u

const val DS_DOMAIN_NATIVE_MODE: UInt = 0x10u

const val DS_DOMAIN_DIRECT_INBOUND: UInt = 0x20u

const val DS_GFTI_UPDATE_TDO: UInt = 0x1u

const val DS_GFTI_VALID_FLAGS: UInt = 0x1u

const val DS_ONLY_DO_SITE_NAME: UInt = 0x1u

const val DS_NOTIFY_AFTER_SITE_RECORDS: UInt = 0x2u

val CLSID_DsQuery: CValue<GUID> get() = guidOf(0x8a23e65eu, 0x31c2u, 0x11d0u, 0x891c00a024ab2dbbuL)

val CLSID_DsFindObjects: CValue<GUID> get() = guidOf(0x83ee3fe1u, 0x57d9u, 0x11d0u, 0xb93200a024ab2dbbuL)

val CLSID_DsFindPeople: CValue<GUID> get() = guidOf(0x83ee3fe2u, 0x57d9u, 0x11d0u, 0xb93200a024ab2dbbuL)

val CLSID_DsFindPrinter: CValue<GUID> get() = guidOf(0xb577f070u, 0x7ee2u, 0x11d0u, 0x913f00aa00c16e65uL)

val CLSID_DsFindComputer: CValue<GUID> get() = guidOf(0x16006700u, 0x87adu, 0x11d0u, 0x914000aa00c16e65uL)

val CLSID_DsFindVolume: CValue<GUID> get() = guidOf(0xc1b3cbf1u, 0x886au, 0x11d0u, 0x914000aa00c16e65uL)

val CLSID_DsFindContainer: CValue<GUID> get() = guidOf(0xc1b3cbf2u, 0x886au, 0x11d0u, 0x914000aa00c16e65uL)

val CLSID_DsFindAdvanced: CValue<GUID> get() = guidOf(0x83ee3fe3u, 0x57d9u, 0x11d0u, 0xb93200a024ab2dbbuL)

val CLSID_DsFindDomainController: CValue<GUID> get() = guidOf(0x538c7b7eu, 0xd25eu, 0x11d0u, 0x974200a0c906af45uL)

val CLSID_DsFindWriteableDomainController: CValue<GUID> get() = guidOf(0x7cbef079u, 0xaa84u, 0x444bu, 0xbc7068e41283eabcuL)

val CLSID_DsFindFrsMembers: CValue<GUID> get() = guidOf(0x94ce4b18u, 0xb3d3u, 0x11d1u, 0xb9b400c04fd8d5b0uL)

const val DSQPF_NOSAVE: UInt = 0x1u

const val DSQPF_SAVELOCATION: UInt = 0x2u

const val DSQPF_SHOWHIDDENOBJECTS: UInt = 0x4u

const val DSQPF_ENABLEADMINFEATURES: UInt = 0x8u

const val DSQPF_ENABLEADVANCEDFEATURES: UInt = 0x10u

const val DSQPF_HASCREDENTIALS: UInt = 0x20u

const val DSQPF_NOCHOOSECOLUMNS: UInt = 0x40u

const val CFSTR_DSQUERYPARAMS: String = "DsQueryParameters"

const val CFSTR_DSQUERYSCOPE: String = "DsQueryScope"

const val DSQPM_GETCLASSLIST: UInt = 0x10000000u

const val DSQPM_HELPTOPICS: UInt = 0x10000001u

const val DSROLE_PRIMARY_DS_RUNNING: UInt = 0x1u

const val DSROLE_PRIMARY_DS_MIXED_MODE: UInt = 0x2u

const val DSROLE_UPGRADE_IN_PROGRESS: UInt = 0x4u

const val DSROLE_PRIMARY_DS_READONLY: UInt = 0x8u

const val DSROLE_PRIMARY_DOMAIN_GUID_PRESENT: UInt = 0x1000000u

const val ADS_ATTR_CLEAR: UInt = 0x1u

const val ADS_ATTR_UPDATE: UInt = 0x2u

const val ADS_ATTR_APPEND: UInt = 0x3u

const val ADS_ATTR_DELETE: UInt = 0x4u

const val ADS_EXT_MINEXTDISPID: UInt = 0x1u

const val ADS_EXT_MAXEXTDISPID: UInt = 0xffffffu

const val ADS_EXT_INITCREDENTIALS: UInt = 0x1u

const val ADS_EXT_INITIALIZE_COMPLETE: UInt = 0x2u

const val DS_BEHAVIOR_WIN2000: UInt = 0x0u

const val DS_BEHAVIOR_WIN2003_WITH_MIXED_DOMAINS: UInt = 0x1u

const val DS_BEHAVIOR_WIN2003: UInt = 0x2u

const val DS_BEHAVIOR_WIN2008: UInt = 0x3u

const val DS_BEHAVIOR_WIN2008R2: UInt = 0x4u

const val DS_BEHAVIOR_WIN2012: UInt = 0x5u

const val DS_BEHAVIOR_WIN2012R2: UInt = 0x6u

const val DS_BEHAVIOR_WIN2016: UInt = 0x7u

const val DS_BEHAVIOR_WIN2025: UInt = 0xau

const val DS_BEHAVIOR_LONGHORN: UInt = 0x3u

const val DS_BEHAVIOR_WIN7: UInt = 0x4u

const val DS_BEHAVIOR_WIN8: UInt = 0x5u

const val DS_BEHAVIOR_WINBLUE: UInt = 0x6u

const val DS_BEHAVIOR_WINTHRESHOLD: UInt = 0x7u

const val DS_SYNCED_EVENT_NAME: String = "NTDSInitialSyncsCompleted"

const val DS_SYNCED_EVENT_NAME_W: String = "NTDSInitialSyncsCompleted"

const val ACTRL_DS_OPEN: UInt = 0x0u

const val ACTRL_DS_CREATE_CHILD: UInt = 0x1u

const val ACTRL_DS_DELETE_CHILD: UInt = 0x2u

const val ACTRL_DS_LIST: UInt = 0x4u

const val ACTRL_DS_SELF: UInt = 0x8u

const val ACTRL_DS_READ_PROP: UInt = 0x10u

const val ACTRL_DS_WRITE_PROP: UInt = 0x20u

const val ACTRL_DS_DELETE_TREE: UInt = 0x40u

const val ACTRL_DS_LIST_OBJECT: UInt = 0x80u

const val ACTRL_DS_CONTROL_ACCESS: UInt = 0x100u

const val NTDSAPI_BIND_ALLOW_DELEGATION: UInt = 0x1u

const val NTDSAPI_BIND_FIND_BINDING: UInt = 0x2u

const val NTDSAPI_BIND_FORCE_KERBEROS: UInt = 0x4u

const val DS_REPSYNC_ASYNCHRONOUS_OPERATION: UInt = 0x1u

const val DS_REPSYNC_WRITEABLE: UInt = 0x2u

const val DS_REPSYNC_PERIODIC: UInt = 0x4u

const val DS_REPSYNC_INTERSITE_MESSAGING: UInt = 0x8u

const val DS_REPSYNC_FULL: UInt = 0x20u

const val DS_REPSYNC_URGENT: UInt = 0x40u

const val DS_REPSYNC_NO_DISCARD: UInt = 0x80u

const val DS_REPSYNC_FORCE: UInt = 0x100u

const val DS_REPSYNC_ADD_REFERENCE: UInt = 0x200u

const val DS_REPSYNC_NEVER_COMPLETED: UInt = 0x400u

const val DS_REPSYNC_TWO_WAY: UInt = 0x800u

const val DS_REPSYNC_NEVER_NOTIFY: UInt = 0x1000u

const val DS_REPSYNC_INITIAL: UInt = 0x2000u

const val DS_REPSYNC_USE_COMPRESSION: UInt = 0x4000u

const val DS_REPSYNC_ABANDONED: UInt = 0x8000u

const val DS_REPSYNC_SELECT_SECRETS: UInt = 0x8000u

const val DS_REPSYNC_INITIAL_IN_PROGRESS: UInt = 0x10000u

const val DS_REPSYNC_PARTIAL_ATTRIBUTE_SET: UInt = 0x20000u

const val DS_REPSYNC_REQUEUE: UInt = 0x40000u

const val DS_REPSYNC_NOTIFICATION: UInt = 0x80000u

const val DS_REPSYNC_ASYNCHRONOUS_REPLICA: UInt = 0x100000u

const val DS_REPSYNC_CRITICAL: UInt = 0x200000u

const val DS_REPSYNC_FULL_IN_PROGRESS: UInt = 0x400000u

const val DS_REPSYNC_PREEMPTED: UInt = 0x800000u

const val DS_REPSYNC_NONGC_RO_REPLICA: UInt = 0x1000000u

const val DS_REPADD_ASYNCHRONOUS_OPERATION: UInt = 0x1u

const val DS_REPADD_WRITEABLE: UInt = 0x2u

const val DS_REPADD_INITIAL: UInt = 0x4u

const val DS_REPADD_PERIODIC: UInt = 0x8u

const val DS_REPADD_INTERSITE_MESSAGING: UInt = 0x10u

const val DS_REPADD_ASYNCHRONOUS_REPLICA: UInt = 0x20u

const val DS_REPADD_DISABLE_NOTIFICATION: UInt = 0x40u

const val DS_REPADD_DISABLE_PERIODIC: UInt = 0x80u

const val DS_REPADD_USE_COMPRESSION: UInt = 0x100u

const val DS_REPADD_NEVER_NOTIFY: UInt = 0x200u

const val DS_REPADD_TWO_WAY: UInt = 0x400u

const val DS_REPADD_CRITICAL: UInt = 0x800u

const val DS_REPADD_SELECT_SECRETS: UInt = 0x1000u

const val DS_REPADD_NONGC_RO_REPLICA: UInt = 0x1000000u

const val DS_REPDEL_ASYNCHRONOUS_OPERATION: UInt = 0x1u

const val DS_REPDEL_WRITEABLE: UInt = 0x2u

const val DS_REPDEL_INTERSITE_MESSAGING: UInt = 0x4u

const val DS_REPDEL_IGNORE_ERRORS: UInt = 0x8u

const val DS_REPDEL_LOCAL_ONLY: UInt = 0x10u

const val DS_REPDEL_NO_SOURCE: UInt = 0x20u

const val DS_REPDEL_REF_OK: UInt = 0x40u

const val DS_REPMOD_ASYNCHRONOUS_OPERATION: UInt = 0x1u

const val DS_REPMOD_WRITEABLE: UInt = 0x2u

const val DS_REPMOD_UPDATE_FLAGS: UInt = 0x1u

const val DS_REPMOD_UPDATE_INSTANCE: UInt = 0x2u

const val DS_REPMOD_UPDATE_ADDRESS: UInt = 0x2u

const val DS_REPMOD_UPDATE_SCHEDULE: UInt = 0x4u

const val DS_REPMOD_UPDATE_RESULT: UInt = 0x8u

const val DS_REPMOD_UPDATE_TRANSPORT: UInt = 0x10u

const val DS_REPUPD_ASYNCHRONOUS_OPERATION: UInt = 0x1u

const val DS_REPUPD_WRITEABLE: UInt = 0x2u

const val DS_REPUPD_ADD_REFERENCE: UInt = 0x4u

const val DS_REPUPD_DELETE_REFERENCE: UInt = 0x8u

const val DS_REPUPD_REFERENCE_GCSPN: UInt = 0x10u

const val DS_INSTANCETYPE_IS_NC_HEAD: UInt = 0x1u

const val DS_INSTANCETYPE_NC_IS_WRITEABLE: UInt = 0x4u

const val DS_INSTANCETYPE_NC_COMING: UInt = 0x10u

const val DS_INSTANCETYPE_NC_GOING: UInt = 0x20u

const val NTDSDSA_OPT_IS_GC: UInt = 0x1u

const val NTDSDSA_OPT_DISABLE_INBOUND_REPL: UInt = 0x2u

const val NTDSDSA_OPT_DISABLE_OUTBOUND_REPL: UInt = 0x4u

const val NTDSDSA_OPT_DISABLE_NTDSCONN_XLATE: UInt = 0x8u

const val NTDSDSA_OPT_DISABLE_SPN_REGISTRATION: UInt = 0x10u

const val NTDSDSA_OPT_GENERATE_OWN_TOPO: UInt = 0x20u

const val NTDSDSA_OPT_BLOCK_RPC: UInt = 0x40u

const val NTDSCONN_OPT_IS_GENERATED: UInt = 0x1u

const val NTDSCONN_OPT_TWOWAY_SYNC: UInt = 0x2u

const val NTDSCONN_OPT_OVERRIDE_NOTIFY_DEFAULT: UInt = 0x4u

const val NTDSCONN_OPT_USE_NOTIFY: UInt = 0x8u

const val NTDSCONN_OPT_DISABLE_INTERSITE_COMPRESSION: UInt = 0x10u

const val NTDSCONN_OPT_USER_OWNED_SCHEDULE: UInt = 0x20u

const val NTDSCONN_OPT_RODC_TOPOLOGY: UInt = 0x40u

const val NTDSCONN_KCC_NO_REASON: UInt = 0x0u

const val NTDSCONN_KCC_GC_TOPOLOGY: UInt = 0x1u

const val NTDSCONN_KCC_RING_TOPOLOGY: UInt = 0x2u

const val NTDSCONN_KCC_MINIMIZE_HOPS_TOPOLOGY: UInt = 0x4u

const val NTDSCONN_KCC_STALE_SERVERS_TOPOLOGY: UInt = 0x8u

const val NTDSCONN_KCC_OSCILLATING_CONNECTION_TOPOLOGY: UInt = 0x10u

const val NTDSCONN_KCC_INTERSITE_GC_TOPOLOGY: UInt = 0x20u

const val NTDSCONN_KCC_INTERSITE_TOPOLOGY: UInt = 0x40u

const val NTDSCONN_KCC_SERVER_FAILOVER_TOPOLOGY: UInt = 0x80u

const val NTDSCONN_KCC_SITE_FAILOVER_TOPOLOGY: UInt = 0x100u

const val NTDSCONN_KCC_REDUNDANT_SERVER_TOPOLOGY: UInt = 0x200u

const val FRSCONN_PRIORITY_MASK: UInt = 0x70000000u

const val FRSCONN_MAX_PRIORITY: UInt = 0x8u

const val NTDSCONN_OPT_IGNORE_SCHEDULE_MASK: UInt = 0x80000000u

const val NTDSSETTINGS_OPT_IS_AUTO_TOPOLOGY_DISABLED: UInt = 0x1u

const val NTDSSETTINGS_OPT_IS_TOPL_CLEANUP_DISABLED: UInt = 0x2u

const val NTDSSETTINGS_OPT_IS_TOPL_MIN_HOPS_DISABLED: UInt = 0x4u

const val NTDSSETTINGS_OPT_IS_TOPL_DETECT_STALE_DISABLED: UInt = 0x8u

const val NTDSSETTINGS_OPT_IS_INTER_SITE_AUTO_TOPOLOGY_DISABLED: UInt = 0x10u

const val NTDSSETTINGS_OPT_IS_GROUP_CACHING_ENABLED: UInt = 0x20u

const val NTDSSETTINGS_OPT_FORCE_KCC_WHISTLER_BEHAVIOR: UInt = 0x40u

const val NTDSSETTINGS_OPT_FORCE_KCC_W2K_ELECTION: UInt = 0x80u

const val NTDSSETTINGS_OPT_IS_RAND_BH_SELECTION_DISABLED: UInt = 0x100u

const val NTDSSETTINGS_OPT_IS_SCHEDULE_HASHING_ENABLED: UInt = 0x200u

const val NTDSSETTINGS_OPT_IS_REDUNDANT_SERVER_TOPOLOGY_ENABLED: UInt = 0x400u

const val NTDSSETTINGS_OPT_W2K3_IGNORE_SCHEDULES: UInt = 0x800u

const val NTDSSETTINGS_OPT_W2K3_BRIDGES_REQUIRED: UInt = 0x1000u

const val NTDSSETTINGS_DEFAULT_SERVER_REDUNDANCY: UInt = 0x2u

const val NTDSTRANSPORT_OPT_IGNORE_SCHEDULES: UInt = 0x1u

const val NTDSTRANSPORT_OPT_BRIDGES_REQUIRED: UInt = 0x2u

const val NTDSSITECONN_OPT_USE_NOTIFY: UInt = 0x1u

const val NTDSSITECONN_OPT_TWOWAY_SYNC: UInt = 0x2u

const val NTDSSITECONN_OPT_DISABLE_COMPRESSION: UInt = 0x4u

const val NTDSSITELINK_OPT_USE_NOTIFY: UInt = 0x1u

const val NTDSSITELINK_OPT_TWOWAY_SYNC: UInt = 0x2u

const val NTDSSITELINK_OPT_DISABLE_COMPRESSION: UInt = 0x4u

const val GUID_USERS_CONTAINER_A: String = "a9d1ca15768811d1aded00c04fd8d5cd"

const val GUID_COMPUTRS_CONTAINER_A: String = "aa312825768811d1aded00c04fd8d5cd"

const val GUID_SYSTEMS_CONTAINER_A: String = "ab1d30f3768811d1aded00c04fd8d5cd"

const val GUID_DOMAIN_CONTROLLERS_CONTAINER_A: String = "a361b2ffffd211d1aa4b00c04fd7d83a"

const val GUID_INFRASTRUCTURE_CONTAINER_A: String = "2fbac1870ade11d297c400c04fd8d5cd"

const val GUID_DELETED_OBJECTS_CONTAINER_A: String = "18e2ea80684f11d2b9aa00c04f79f805"

const val GUID_LOSTANDFOUND_CONTAINER_A: String = "ab8153b7768811d1aded00c04fd8d5cd"

const val GUID_FOREIGNSECURITYPRINCIPALS_CONTAINER_A: String = "22b70c67d56e4efb91e9300fca3dc1aa"

const val GUID_PROGRAM_DATA_CONTAINER_A: String = "09460c08ae1e4a4ea0f64aee7daa1e5a"

const val GUID_MICROSOFT_PROGRAM_DATA_CONTAINER_A: String = "f4be92a4c777485e878e9421d53087db"

const val GUID_NTDS_QUOTAS_CONTAINER_A: String = "6227f0af1fc2410d8e3bb10615bb5b0f"

const val GUID_USERS_CONTAINER_W: String = "a9d1ca15768811d1aded00c04fd8d5cd"

const val GUID_COMPUTRS_CONTAINER_W: String = "aa312825768811d1aded00c04fd8d5cd"

const val GUID_SYSTEMS_CONTAINER_W: String = "ab1d30f3768811d1aded00c04fd8d5cd"

const val GUID_DOMAIN_CONTROLLERS_CONTAINER_W: String = "a361b2ffffd211d1aa4b00c04fd7d83a"

const val GUID_INFRASTRUCTURE_CONTAINER_W: String = "2fbac1870ade11d297c400c04fd8d5cd"

const val GUID_DELETED_OBJECTS_CONTAINER_W: String = "18e2ea80684f11d2b9aa00c04f79f805"

const val GUID_LOSTANDFOUND_CONTAINER_W: String = "ab8153b7768811d1aded00c04fd8d5cd"

const val GUID_FOREIGNSECURITYPRINCIPALS_CONTAINER_W: String = "22b70c67d56e4efb91e9300fca3dc1aa"

const val GUID_PROGRAM_DATA_CONTAINER_W: String = "09460c08ae1e4a4ea0f64aee7daa1e5a"

const val GUID_MICROSOFT_PROGRAM_DATA_CONTAINER_W: String = "f4be92a4c777485e878e9421d53087db"

const val GUID_NTDS_QUOTAS_CONTAINER_W: String = "6227f0af1fc2410d8e3bb10615bb5b0f"

const val GUID_MANAGED_SERVICE_ACCOUNTS_CONTAINER_W: String = "1EB93889E40C45DF9F0C64D23BBB6237"

const val GUID_KEYS_CONTAINER_W: String = "683A24E2E8164BD3AF86AC3C2CF3F981"

const val DS_REPSYNCALL_NO_OPTIONS: UInt = 0x0u

const val DS_REPSYNCALL_ABORT_IF_SERVER_UNAVAILABLE: UInt = 0x1u

const val DS_REPSYNCALL_SYNC_ADJACENT_SERVERS_ONLY: UInt = 0x2u

const val DS_REPSYNCALL_ID_SERVERS_BY_DN: UInt = 0x4u

const val DS_REPSYNCALL_DO_NOT_SYNC: UInt = 0x8u

const val DS_REPSYNCALL_SKIP_INITIAL_CHECK: UInt = 0x10u

const val DS_REPSYNCALL_PUSH_CHANGES_OUTWARD: UInt = 0x20u

const val DS_REPSYNCALL_CROSS_SITE_BOUNDARIES: UInt = 0x40u

const val DS_LIST_DSA_OBJECT_FOR_SERVER: UInt = 0x0u

const val DS_LIST_DNS_HOST_NAME_FOR_SERVER: UInt = 0x1u

const val DS_LIST_ACCOUNT_OBJECT_FOR_SERVER: UInt = 0x2u

const val DS_ROLE_SCHEMA_OWNER: UInt = 0x0u

const val DS_ROLE_DOMAIN_OWNER: UInt = 0x1u

const val DS_ROLE_PDC_OWNER: UInt = 0x2u

const val DS_ROLE_RID_OWNER: UInt = 0x3u

const val DS_ROLE_INFRASTRUCTURE_OWNER: UInt = 0x4u

const val DS_SCHEMA_GUID_NOT_FOUND: UInt = 0x0u

const val DS_SCHEMA_GUID_ATTR: UInt = 0x1u

const val DS_SCHEMA_GUID_ATTR_SET: UInt = 0x2u

const val DS_SCHEMA_GUID_CLASS: UInt = 0x3u

const val DS_SCHEMA_GUID_CONTROL_RIGHT: UInt = 0x4u

const val DS_KCC_FLAG_ASYNC_OP: UInt = 0x1u

const val DS_KCC_FLAG_DAMPED: UInt = 0x2u

const val DS_EXIST_ADVISORY_MODE: UInt = 0x1u

const val DS_REPL_INFO_FLAG_IMPROVE_LINKED_ATTRS: UInt = 0x1u

const val DS_REPL_NBR_WRITEABLE: UInt = 0x10u

const val DS_REPL_NBR_SYNC_ON_STARTUP: UInt = 0x20u

const val DS_REPL_NBR_DO_SCHEDULED_SYNCS: UInt = 0x40u

const val DS_REPL_NBR_USE_ASYNC_INTERSITE_TRANSPORT: UInt = 0x80u

const val DS_REPL_NBR_TWO_WAY_SYNC: UInt = 0x200u

const val DS_REPL_NBR_NONGC_RO_REPLICA: UInt = 0x400u

const val DS_REPL_NBR_RETURN_OBJECT_PARENTS: UInt = 0x800u

const val DS_REPL_NBR_SELECT_SECRETS: UInt = 0x1000u

const val DS_REPL_NBR_FULL_SYNC_IN_PROGRESS: UInt = 0x10000u

const val DS_REPL_NBR_FULL_SYNC_NEXT_PACKET: UInt = 0x20000u

const val DS_REPL_NBR_GCSPN: UInt = 0x100000u

const val DS_REPL_NBR_NEVER_SYNCED: UInt = 0x200000u

const val DS_REPL_NBR_PREEMPTED: UInt = 0x1000000u

const val DS_REPL_NBR_IGNORE_CHANGE_NOTIFICATIONS: UInt = 0x4000000u

const val DS_REPL_NBR_DISABLE_SCHEDULED_SYNC: UInt = 0x8000000u

const val DS_REPL_NBR_COMPRESS_CHANGES: UInt = 0x10000000u

const val DS_REPL_NBR_NO_CHANGE_NOTIFICATIONS: UInt = 0x20000000u

const val DS_REPL_NBR_PARTIAL_ATTRIBUTE_SET: UInt = 0x40000000u

const val ADAM_SCP_SITE_NAME_STRING: String = "site:"

const val ADAM_SCP_SITE_NAME_STRING_W: String = "site:"

const val ADAM_SCP_PARTITION_STRING: String = "partition:"

const val ADAM_SCP_PARTITION_STRING_W: String = "partition:"

const val ADAM_SCP_INSTANCE_NAME_STRING: String = "instance:"

const val ADAM_SCP_INSTANCE_NAME_STRING_W: String = "instance:"

const val ADAM_SCP_FSMO_STRING: String = "fsmo:"

const val ADAM_SCP_FSMO_STRING_W: String = "fsmo:"

const val ADAM_SCP_FSMO_NAMING_STRING: String = "naming"

const val ADAM_SCP_FSMO_NAMING_STRING_W: String = "naming"

const val ADAM_SCP_FSMO_SCHEMA_STRING: String = "schema"

const val ADAM_SCP_FSMO_SCHEMA_STRING_W: String = "schema"

const val ADAM_REPL_AUTHENTICATION_MODE_NEGOTIATE_PASS_THROUGH: UInt = 0x0u

const val ADAM_REPL_AUTHENTICATION_MODE_NEGOTIATE: UInt = 0x1u

const val ADAM_REPL_AUTHENTICATION_MODE_MUTUAL_AUTH_REQUIRED: UInt = 0x2u

const val FLAG_FOREST_OPTIONAL_FEATURE: UInt = 0x1u

const val FLAG_DOMAIN_OPTIONAL_FEATURE: UInt = 0x2u

const val FLAG_DISABLABLE_OPTIONAL_FEATURE: UInt = 0x4u

const val FLAG_SERVER_OPTIONAL_FEATURE: UInt = 0x8u

const val GUID_RECYCLE_BIN_OPTIONAL_FEATURE_A: String = "d8dc6d76d0ac5e44f3b9a7f9b6744f2a"

const val GUID_RECYCLE_BIN_OPTIONAL_FEATURE_W: String = "d8dc6d76d0ac5e44f3b9a7f9b6744f2a"

const val GUID_PRIVILEGED_ACCESS_MANAGEMENT_OPTIONAL_FEATURE_A: String = "73e843ece8cc4046b4ab07ffe4ab5bcd"

const val GUID_PRIVILEGED_ACCESS_MANAGEMENT_OPTIONAL_FEATURE_W: String = "73e843ece8cc4046b4ab07ffe4ab5bcd"

const val GUID_DATABASE_32K_PAGES_OPTIONAL_FEATURE_A: String = "c62a9852731e4f75ae2473ae2775aab8"

const val GUID_DATABASE_32K_PAGES_OPTIONAL_FEATURE_W: String = "c62a9852731e4f75ae2473ae2775aab8"

const val GUID_DATABASE_32K_PAGES_OPTIONAL_FEATURE_BYTE: String = "Æ*Rs\u001eOu®\$s®'uª¸"

const val CFSTR_DSOP_DS_SELECTION_LIST: String = "CFSTR_DSOP_DS_SELECTION_LIST"

const val DSOP_SCOPE_TYPE_TARGET_COMPUTER: UInt = 0x1u

const val DSOP_SCOPE_TYPE_UPLEVEL_JOINED_DOMAIN: UInt = 0x2u

const val DSOP_SCOPE_TYPE_DOWNLEVEL_JOINED_DOMAIN: UInt = 0x4u

const val DSOP_SCOPE_TYPE_ENTERPRISE_DOMAIN: UInt = 0x8u

const val DSOP_SCOPE_TYPE_GLOBAL_CATALOG: UInt = 0x10u

const val DSOP_SCOPE_TYPE_EXTERNAL_UPLEVEL_DOMAIN: UInt = 0x20u

const val DSOP_SCOPE_TYPE_EXTERNAL_DOWNLEVEL_DOMAIN: UInt = 0x40u

const val DSOP_SCOPE_TYPE_WORKGROUP: UInt = 0x80u

const val DSOP_SCOPE_TYPE_USER_ENTERED_UPLEVEL_SCOPE: UInt = 0x100u

const val DSOP_SCOPE_TYPE_USER_ENTERED_DOWNLEVEL_SCOPE: UInt = 0x200u

const val DSOP_SCOPE_FLAG_STARTING_SCOPE: UInt = 0x1u

const val DSOP_SCOPE_FLAG_WANT_PROVIDER_WINNT: UInt = 0x2u

const val DSOP_SCOPE_FLAG_WANT_PROVIDER_LDAP: UInt = 0x4u

const val DSOP_SCOPE_FLAG_WANT_PROVIDER_GC: UInt = 0x8u

const val DSOP_SCOPE_FLAG_WANT_SID_PATH: UInt = 0x10u

const val DSOP_SCOPE_FLAG_WANT_DOWNLEVEL_BUILTIN_PATH: UInt = 0x20u

const val DSOP_SCOPE_FLAG_DEFAULT_FILTER_USERS: UInt = 0x40u

const val DSOP_SCOPE_FLAG_DEFAULT_FILTER_GROUPS: UInt = 0x80u

const val DSOP_SCOPE_FLAG_DEFAULT_FILTER_COMPUTERS: UInt = 0x100u

const val DSOP_SCOPE_FLAG_DEFAULT_FILTER_CONTACTS: UInt = 0x200u

const val DSOP_SCOPE_FLAG_DEFAULT_FILTER_SERVICE_ACCOUNTS: UInt = 0x400u

const val DSOP_SCOPE_FLAG_DEFAULT_FILTER_PASSWORDSETTINGS_OBJECTS: UInt = 0x800u

const val DSOP_FILTER_INCLUDE_ADVANCED_VIEW: UInt = 0x1u

const val DSOP_FILTER_USERS: UInt = 0x2u

const val DSOP_FILTER_BUILTIN_GROUPS: UInt = 0x4u

const val DSOP_FILTER_WELL_KNOWN_PRINCIPALS: UInt = 0x8u

const val DSOP_FILTER_UNIVERSAL_GROUPS_DL: UInt = 0x10u

const val DSOP_FILTER_UNIVERSAL_GROUPS_SE: UInt = 0x20u

const val DSOP_FILTER_GLOBAL_GROUPS_DL: UInt = 0x40u

const val DSOP_FILTER_GLOBAL_GROUPS_SE: UInt = 0x80u

const val DSOP_FILTER_DOMAIN_LOCAL_GROUPS_DL: UInt = 0x100u

const val DSOP_FILTER_DOMAIN_LOCAL_GROUPS_SE: UInt = 0x200u

const val DSOP_FILTER_CONTACTS: UInt = 0x400u

const val DSOP_FILTER_COMPUTERS: UInt = 0x800u

const val DSOP_FILTER_SERVICE_ACCOUNTS: UInt = 0x1000u

const val DSOP_FILTER_PASSWORDSETTINGS_OBJECTS: UInt = 0x2000u

const val DSOP_DOWNLEVEL_FILTER_USERS: UInt = 0x80000001u

const val DSOP_DOWNLEVEL_FILTER_LOCAL_GROUPS: UInt = 0x80000002u

const val DSOP_DOWNLEVEL_FILTER_GLOBAL_GROUPS: UInt = 0x80000004u

const val DSOP_DOWNLEVEL_FILTER_COMPUTERS: UInt = 0x80000008u

const val DSOP_DOWNLEVEL_FILTER_WORLD: UInt = 0x80000010u

const val DSOP_DOWNLEVEL_FILTER_AUTHENTICATED_USER: UInt = 0x80000020u

const val DSOP_DOWNLEVEL_FILTER_ANONYMOUS: UInt = 0x80000040u

const val DSOP_DOWNLEVEL_FILTER_BATCH: UInt = 0x80000080u

const val DSOP_DOWNLEVEL_FILTER_CREATOR_OWNER: UInt = 0x80000100u

const val DSOP_DOWNLEVEL_FILTER_CREATOR_GROUP: UInt = 0x80000200u

const val DSOP_DOWNLEVEL_FILTER_DIALUP: UInt = 0x80000400u

const val DSOP_DOWNLEVEL_FILTER_INTERACTIVE: UInt = 0x80000800u

const val DSOP_DOWNLEVEL_FILTER_NETWORK: UInt = 0x80001000u

const val DSOP_DOWNLEVEL_FILTER_SERVICE: UInt = 0x80002000u

const val DSOP_DOWNLEVEL_FILTER_SYSTEM: UInt = 0x80004000u

const val DSOP_DOWNLEVEL_FILTER_EXCLUDE_BUILTIN_GROUPS: UInt = 0x80008000u

const val DSOP_DOWNLEVEL_FILTER_TERMINAL_SERVER: UInt = 0x80010000u

const val DSOP_DOWNLEVEL_FILTER_ALL_WELLKNOWN_SIDS: UInt = 0x80020000u

const val DSOP_DOWNLEVEL_FILTER_LOCAL_SERVICE: UInt = 0x80040000u

const val DSOP_DOWNLEVEL_FILTER_NETWORK_SERVICE: UInt = 0x80080000u

const val DSOP_DOWNLEVEL_FILTER_REMOTE_LOGON: UInt = 0x80100000u

const val DSOP_DOWNLEVEL_FILTER_INTERNET_USER: UInt = 0x80200000u

const val DSOP_DOWNLEVEL_FILTER_OWNER_RIGHTS: UInt = 0x80400000u

const val DSOP_DOWNLEVEL_FILTER_SERVICES: UInt = 0x80800000u

const val DSOP_DOWNLEVEL_FILTER_LOCAL_LOGON: UInt = 0x81000000u

const val DSOP_DOWNLEVEL_FILTER_THIS_ORG_CERT: UInt = 0x82000000u

const val DSOP_DOWNLEVEL_FILTER_IIS_APP_POOL: UInt = 0x84000000u

const val DSOP_DOWNLEVEL_FILTER_ALL_APP_PACKAGES: UInt = 0x88000000u

const val DSOP_DOWNLEVEL_FILTER_LOCAL_ACCOUNTS: UInt = 0x90000000u

const val DSOP_FLAG_MULTISELECT: UInt = 0x1u

const val DSOP_FLAG_SKIP_TARGET_COMPUTER_DC_CHECK: UInt = 0x2u

const val SCHEDULE_INTERVAL: UInt = 0x0u

const val SCHEDULE_BANDWIDTH: UInt = 0x1u

const val SCHEDULE_PRIORITY: UInt = 0x2u

const val FACILITY_NTDSB: UInt = 0x800u

const val FACILITY_BACKUP: UInt = 0x7ffu

const val FACILITY_SYSTEM: UInt = 0x0u

const val hrNone: Int = 0

const val hrNyi: Int = -1073741823

const val hrInvalidParam: Int = -939589631

const val hrError: Int = -939589630

const val hrInvalidHandle: Int = -939589629

const val hrRestoreInProgress: Int = -939589628

const val hrAlreadyOpen: Int = -939589627

const val hrInvalidRecips: Int = -939589626

const val hrCouldNotConnect: Int = -939589625

const val hrRestoreMapExists: Int = -939589624

const val hrIncrementalBackupDisabled: Int = -939589623

const val hrLogFileNotFound: Int = -939589622

const val hrCircularLogging: Int = -939589621

const val hrNoFullRestore: Int = -939589620

const val hrCommunicationError: Int = -939589619

const val hrFullBackupNotTaken: Int = -939589618

const val hrMissingExpiryToken: Int = -939589617

const val hrUnknownExpiryTokenFormat: Int = -939589616

const val hrContentsExpired: Int = -939589615

const val hrFileClose: Int = -939523994

const val hrOutOfThreads: Int = -939523993

const val hrTooManyIO: Int = -939523991

const val hrBFNotSynchronous: Int = -2013265720

const val hrBFPageNotFound: Int = -2013265719

const val hrBFInUse: Int = -939523894

const val hrPMRecDeleted: Int = -939523794

const val hrRemainingVersions: Int = -2013265599

const val hrFLDKeyTooBig: Int = -2013265520

const val hrFLDTooManySegments: Int = -939523695

const val hrFLDNullKey: Int = -2013265518

const val hrLogFileCorrupt: Int = -939523595

const val hrNoBackupDirectory: Int = -939523593

const val hrBackupDirectoryNotEmpty: Int = -939523592

const val hrBackupInProgress: Int = -939523591

const val hrMissingPreviousLogFile: Int = -939523587

const val hrLogWriteFail: Int = -939523586

const val hrBadLogVersion: Int = -939523582

const val hrInvalidLogSequence: Int = -939523581

const val hrLoggingDisabled: Int = -939523580

const val hrLogBufferTooSmall: Int = -939523579

const val hrLogSequenceEnd: Int = -939523577

const val hrNoBackup: Int = -939523576

const val hrInvalidBackupSequence: Int = -939523575

const val hrBackupNotAllowedYet: Int = -939523573

const val hrDeleteBackupFileFail: Int = -939523572

const val hrMakeBackupDirectoryFail: Int = -939523571

const val hrInvalidBackup: Int = -939523570

const val hrRecoveredWithErrors: Int = -939523569

const val hrMissingLogFile: Int = -939523568

const val hrLogDiskFull: Int = -939523567

const val hrBadLogSignature: Int = -939523566

const val hrBadDbSignature: Int = -939523565

const val hrBadCheckpointSignature: Int = -939523564

const val hrCheckpointCorrupt: Int = -939523563

const val hrDatabaseInconsistent: Int = -939523546

const val hrConsistentTimeMismatch: Int = -939523545

const val hrPatchFileMismatch: Int = -939523544

const val hrRestoreLogTooLow: Int = -939523543

const val hrRestoreLogTooHigh: Int = -939523542

const val hrGivenLogFileHasBadSignature: Int = -939523541

const val hrGivenLogFileIsNotContiguous: Int = -939523540

const val hrMissingRestoreLogFiles: Int = -939523539

const val hrExistingLogFileHasBadSignature: Int = -2013265362

const val hrExistingLogFileIsNotContiguous: Int = -2013265361

const val hrMissingFullBackup: Int = -939523536

const val hrBadBackupDatabaseSize: Int = -939523535

const val hrTermInProgress: Int = -939523096

const val hrFeatureNotAvailable: Int = -939523095

const val hrInvalidName: Int = -939523094

const val hrInvalidParameter: Int = -939523093

const val hrColumnNull: Int = -2013264916

const val hrBufferTruncated: Int = -2013264914

const val hrDatabaseAttached: Int = -2013264913

const val hrInvalidDatabaseId: Int = -939523086

const val hrOutOfMemory: Int = -939523085

const val hrOutOfDatabaseSpace: Int = -939523084

const val hrOutOfCursors: Int = -939523083

const val hrOutOfBuffers: Int = -939523082

const val hrTooManyIndexes: Int = -939523081

const val hrTooManyKeys: Int = -939523080

const val hrRecordDeleted: Int = -939523079

const val hrReadVerifyFailure: Int = -939523078

const val hrOutOfFileHandles: Int = -939523076

const val hrDiskIO: Int = -939523074

const val hrInvalidPath: Int = -939523073

const val hrRecordTooBig: Int = -939523070

const val hrTooManyOpenDatabases: Int = -939523069

const val hrInvalidDatabase: Int = -939523068

const val hrNotInitialized: Int = -939523067

const val hrAlreadyInitialized: Int = -939523066

const val hrFileAccessDenied: Int = -939523064

const val hrBufferTooSmall: Int = -939523058

const val hrSeekNotEqual: Int = -2013264881

const val hrTooManyColumns: Int = -939523056

const val hrContainerNotEmpty: Int = -939523053

const val hrInvalidFilename: Int = -939523052

const val hrInvalidBookmark: Int = -939523051

const val hrColumnInUse: Int = -939523050

const val hrInvalidBufferSize: Int = -939523049

const val hrColumnNotUpdatable: Int = -939523048

const val hrIndexInUse: Int = -939523045

const val hrNullKeyDisallowed: Int = -939523043

const val hrNotInTransaction: Int = -939523042

const val hrNoIdleActivity: Int = -2013264862

const val hrTooManyActiveUsers: Int = -939523037

const val hrInvalidCountry: Int = -939523035

const val hrInvalidLanguageId: Int = -939523034

const val hrInvalidCodePage: Int = -939523033

const val hrNoWriteLock: Int = -2013264853

const val hrColumnSetNull: Int = -2013264852

const val hrVersionStoreOutOfMemory: Int = -939523027

const val hrCurrencyStackOutOfMemory: Int = -939523026

const val hrOutOfSessions: Int = -939522995

const val hrWriteConflict: Int = -939522994

const val hrTransTooDeep: Int = -939522993

const val hrInvalidSesid: Int = -939522992

const val hrSessionWriteConflict: Int = -939522989

const val hrInTransaction: Int = -939522988

const val hrDatabaseDuplicate: Int = -939522895

const val hrDatabaseInUse: Int = -939522894

const val hrDatabaseNotFound: Int = -939522893

const val hrDatabaseInvalidName: Int = -939522892

const val hrDatabaseInvalidPages: Int = -939522891

const val hrDatabaseCorrupted: Int = -939522890

const val hrDatabaseLocked: Int = -939522889

const val hrTableEmpty: Int = -2013264619

const val hrTableLocked: Int = -939522794

const val hrTableDuplicate: Int = -939522793

const val hrTableInUse: Int = -939522792

const val hrObjectNotFound: Int = -939522791

const val hrCannotRename: Int = -939522790

const val hrDensityInvalid: Int = -939522789

const val hrTableNotEmpty: Int = -939522788

const val hrInvalidTableId: Int = -939522786

const val hrTooManyOpenTables: Int = -939522785

const val hrIllegalOperation: Int = -939522784

const val hrObjectDuplicate: Int = -939522782

const val hrInvalidObject: Int = -939522780

const val hrIndexCantBuild: Int = -939522695

const val hrIndexHasPrimary: Int = -939522694

const val hrIndexDuplicate: Int = -939522693

const val hrIndexNotFound: Int = -939522692

const val hrIndexMustStay: Int = -939522691

const val hrIndexInvalidDef: Int = -939522690

const val hrIndexHasClustered: Int = -939522688

const val hrCreateIndexFailed: Int = -2013264511

const val hrTooManyOpenIndexes: Int = -939522686

const val hrColumnLong: Int = -939522595

const val hrColumnDoesNotFit: Int = -939522593

const val hrNullInvalid: Int = -939522592

const val hrColumnIndexed: Int = -939522591

const val hrColumnTooBig: Int = -939522590

const val hrColumnNotFound: Int = -939522589

const val hrColumnDuplicate: Int = -939522588

const val hrColumn2ndSysMaint: Int = -939522586

const val hrInvalidColumnType: Int = -939522585

const val hrColumnMaxTruncated: Int = -2013264408

const val hrColumnCannotIndex: Int = -939522583

const val hrTaggedNotNULL: Int = -939522582

const val hrNoCurrentIndex: Int = -939522581

const val hrKeyIsMade: Int = -939522580

const val hrBadColumnId: Int = -939522579

const val hrBadItagSequence: Int = -939522578

const val hrCannotBeTagged: Int = -939522575

const val hrRecordNotFound: Int = -939522495

const val hrNoCurrentRecord: Int = -939522493

const val hrRecordClusteredChanged: Int = -939522492

const val hrKeyDuplicate: Int = -939522491

const val hrAlreadyPrepared: Int = -939522489

const val hrKeyNotMade: Int = -939522488

const val hrUpdateNotPrepared: Int = -939522487

const val hrwrnDataHasChanged: Int = -2013264310

const val hrerrDataHasChanged: Int = -939522485

const val hrKeyChanged: Int = -2013264302

const val hrTooManySorts: Int = -939522395

const val hrInvalidOnSort: Int = -939522394

const val hrTempFileOpenError: Int = -939522293

const val hrTooManyAttachedDatabases: Int = -939522291

const val hrDiskFull: Int = -939522288

const val hrPermissionDenied: Int = -939522287

const val hrFileNotFound: Int = -939522285

const val hrFileOpenReadOnly: Int = -2013264107

const val hrAfterInitialization: Int = -939522246

const val hrLogCorrupted: Int = -939522244

const val hrInvalidOperation: Int = -939522190

const val hrAccessDenied: Int = -939522189

val CLSID_DsObjectPicker: CValue<GUID> get() = guidOf(0x17d6ccd8u, 0x3b7bu, 0x11d2u, 0xb9e000c04fd8dbf7uL)

fun ADsGetObject(lpszPathName: CPointer<*>?, riid: CPointer<*>?, ppObject: CPointer<*>?): Int = proc(procs, 0, "ACTIVEDS.dll", "ADsGetObject").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpszPathName), address(riid), address(ppObject))

fun ADsGetObject(lpszPathName: CValuesRef<*>?, riid: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { ADsGetObject(lpszPathName?.getPointer(this), riid?.getPointer(this), ppObject?.getPointer(this)) }

fun ADsBuildEnumerator(pADsContainer: CPointer<*>?, ppEnumVariant: CPointer<*>?): Int = proc(procs, 1, "ACTIVEDS.dll", "ADsBuildEnumerator").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pADsContainer), address(ppEnumVariant))

fun ADsBuildEnumerator(pADsContainer: CValuesRef<*>?, ppEnumVariant: CValuesRef<*>?): Int = memScoped { ADsBuildEnumerator(pADsContainer?.getPointer(this), ppEnumVariant?.getPointer(this)) }

fun ADsFreeEnumerator(pEnumVariant: CPointer<*>?): Int = proc(procs, 2, "ACTIVEDS.dll", "ADsFreeEnumerator").toCPointer<CFunction<(Long) -> Int>>()!!(address(pEnumVariant))

fun ADsFreeEnumerator(pEnumVariant: CValuesRef<*>?): Int = memScoped { ADsFreeEnumerator(pEnumVariant?.getPointer(this)) }

fun ADsEnumerateNext(pEnumVariant: CPointer<*>?, cElements: UInt, pvar: CPointer<*>?, pcElementsFetched: CPointer<*>?): Int = proc(procs, 3, "ACTIVEDS.dll", "ADsEnumerateNext").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pEnumVariant), cElements.toInt(), address(pvar), address(pcElementsFetched))

fun ADsEnumerateNext(pEnumVariant: CValuesRef<*>?, cElements: UInt, pvar: CValuesRef<*>?, pcElementsFetched: CValuesRef<*>?): Int = memScoped { ADsEnumerateNext(pEnumVariant?.getPointer(this), cElements, pvar?.getPointer(this), pcElementsFetched?.getPointer(this)) }

fun ADsBuildVarArrayStr(lppPathNames: CPointer<*>?, dwPathNames: UInt, pVar: CPointer<*>?): Int = proc(procs, 4, "ACTIVEDS.dll", "ADsBuildVarArrayStr").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lppPathNames), dwPathNames.toInt(), address(pVar))

fun ADsBuildVarArrayStr(lppPathNames: CValuesRef<*>?, dwPathNames: UInt, pVar: CValuesRef<*>?): Int = memScoped { ADsBuildVarArrayStr(lppPathNames?.getPointer(this), dwPathNames, pVar?.getPointer(this)) }

fun ADsBuildVarArrayInt(lpdwObjectTypes: CPointer<*>?, dwObjectTypes: UInt, pVar: CPointer<*>?): Int = proc(procs, 5, "ACTIVEDS.dll", "ADsBuildVarArrayInt").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpdwObjectTypes), dwObjectTypes.toInt(), address(pVar))

fun ADsBuildVarArrayInt(lpdwObjectTypes: CValuesRef<*>?, dwObjectTypes: UInt, pVar: CValuesRef<*>?): Int = memScoped { ADsBuildVarArrayInt(lpdwObjectTypes?.getPointer(this), dwObjectTypes, pVar?.getPointer(this)) }

fun ADsOpenObject(lpszPathName: CPointer<*>?, lpszUserName: CPointer<*>?, lpszPassword: CPointer<*>?, dwReserved: UInt, riid: CPointer<*>?, ppObject: CPointer<*>?): Int = proc(procs, 6, "ACTIVEDS.dll", "ADsOpenObject").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpszPathName), address(lpszUserName), address(lpszPassword), dwReserved.toInt(), address(riid), address(ppObject))

fun ADsOpenObject(lpszPathName: CValuesRef<*>?, lpszUserName: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, dwReserved: UInt, riid: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { ADsOpenObject(lpszPathName?.getPointer(this), lpszUserName?.getPointer(this), lpszPassword?.getPointer(this), dwReserved, riid?.getPointer(this), ppObject?.getPointer(this)) }

fun ADsGetLastError(lpError: CPointer<*>?, lpErrorBuf: CPointer<*>?, dwErrorBufLen: UInt, lpNameBuf: CPointer<*>?, dwNameBufLen: UInt): Int = proc(procs, 7, "ACTIVEDS.dll", "ADsGetLastError").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(lpError), address(lpErrorBuf), dwErrorBufLen.toInt(), address(lpNameBuf), dwNameBufLen.toInt())

fun ADsGetLastError(lpError: CValuesRef<*>?, lpErrorBuf: CValuesRef<*>?, dwErrorBufLen: UInt, lpNameBuf: CValuesRef<*>?, dwNameBufLen: UInt): Int = memScoped { ADsGetLastError(lpError?.getPointer(this), lpErrorBuf?.getPointer(this), dwErrorBufLen, lpNameBuf?.getPointer(this), dwNameBufLen) }

fun ADsSetLastError(dwErr: UInt, pszError: CPointer<*>?, pszProvider: CPointer<*>?): Unit = proc(procs, 8, "ACTIVEDS.dll", "ADsSetLastError").toCPointer<CFunction<(Int, Long, Long) -> Unit>>()!!(dwErr.toInt(), address(pszError), address(pszProvider))

fun ADsSetLastError(dwErr: UInt, pszError: CValuesRef<*>?, pszProvider: CValuesRef<*>?): Unit = memScoped { ADsSetLastError(dwErr, pszError?.getPointer(this), pszProvider?.getPointer(this)) }

fun AllocADsMem(cb: UInt): COpaquePointer? = proc(procs, 9, "ACTIVEDS.dll", "AllocADsMem").toCPointer<CFunction<(Int) -> Long>>()!!(cb.toInt()).toCPointer<COpaque>()

fun FreeADsMem(pMem: CPointer<*>?): Int = proc(procs, 10, "ACTIVEDS.dll", "FreeADsMem").toCPointer<CFunction<(Long) -> Int>>()!!(address(pMem))

fun FreeADsMem(pMem: CValuesRef<*>?): Int = memScoped { FreeADsMem(pMem?.getPointer(this)) }

fun ReallocADsMem(pOldMem: CPointer<*>?, cbOld: UInt, cbNew: UInt): COpaquePointer? = proc(procs, 11, "ACTIVEDS.dll", "ReallocADsMem").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(pOldMem), cbOld.toInt(), cbNew.toInt()).toCPointer<COpaque>()

fun ReallocADsMem(pOldMem: CValuesRef<*>?, cbOld: UInt, cbNew: UInt): COpaquePointer? = memScoped { ReallocADsMem(pOldMem?.getPointer(this), cbOld, cbNew) }

fun AllocADsStr(pStr: CPointer<*>?): COpaquePointer? = proc(procs, 12, "ACTIVEDS.dll", "AllocADsStr").toCPointer<CFunction<(Long) -> Long>>()!!(address(pStr)).toCPointer<COpaque>()

fun AllocADsStr(pStr: CValuesRef<*>?): COpaquePointer? = memScoped { AllocADsStr(pStr?.getPointer(this)) }

fun FreeADsStr(pStr: CPointer<*>?): Int = proc(procs, 13, "ACTIVEDS.dll", "FreeADsStr").toCPointer<CFunction<(Long) -> Int>>()!!(address(pStr))

fun FreeADsStr(pStr: CValuesRef<*>?): Int = memScoped { FreeADsStr(pStr?.getPointer(this)) }

fun ReallocADsStr(ppStr: CPointer<*>?, pStr: CPointer<*>?): Int = proc(procs, 14, "ACTIVEDS.dll", "ReallocADsStr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppStr), address(pStr))

fun ReallocADsStr(ppStr: CValuesRef<*>?, pStr: CValuesRef<*>?): Int = memScoped { ReallocADsStr(ppStr?.getPointer(this), pStr?.getPointer(this)) }

fun ADsEncodeBinaryData(pbSrcData: CPointer<*>?, dwSrcLen: UInt, ppszDestData: CPointer<*>?): Int = proc(procs, 15, "ACTIVEDS.dll", "ADsEncodeBinaryData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pbSrcData), dwSrcLen.toInt(), address(ppszDestData))

fun ADsEncodeBinaryData(pbSrcData: CValuesRef<*>?, dwSrcLen: UInt, ppszDestData: CValuesRef<*>?): Int = memScoped { ADsEncodeBinaryData(pbSrcData?.getPointer(this), dwSrcLen, ppszDestData?.getPointer(this)) }

fun ADsDecodeBinaryData(szSrcData: CPointer<*>?, ppbDestData: CPointer<*>?, pdwDestLen: CPointer<*>?): Int = proc(procs, 16, "ACTIVEDS.dll", "ADsDecodeBinaryData").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szSrcData), address(ppbDestData), address(pdwDestLen))

fun ADsDecodeBinaryData(szSrcData: CValuesRef<*>?, ppbDestData: CValuesRef<*>?, pdwDestLen: CValuesRef<*>?): Int = memScoped { ADsDecodeBinaryData(szSrcData?.getPointer(this), ppbDestData?.getPointer(this), pdwDestLen?.getPointer(this)) }

fun PropVariantToAdsType(pVariant: CPointer<*>?, dwNumVariant: UInt, ppAdsValues: CPointer<*>?, pdwNumValues: CPointer<*>?): Int = proc(procs, 17, "ACTIVEDS.dll", "PropVariantToAdsType").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pVariant), dwNumVariant.toInt(), address(ppAdsValues), address(pdwNumValues))

fun PropVariantToAdsType(pVariant: CValuesRef<*>?, dwNumVariant: UInt, ppAdsValues: CValuesRef<*>?, pdwNumValues: CValuesRef<*>?): Int = memScoped { PropVariantToAdsType(pVariant?.getPointer(this), dwNumVariant, ppAdsValues?.getPointer(this), pdwNumValues?.getPointer(this)) }

fun AdsTypeToPropVariant(pAdsValues: CPointer<*>?, dwNumValues: UInt, pVariant: CPointer<*>?): Int = proc(procs, 18, "ACTIVEDS.dll", "AdsTypeToPropVariant").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pAdsValues), dwNumValues.toInt(), address(pVariant))

fun AdsTypeToPropVariant(pAdsValues: CValuesRef<*>?, dwNumValues: UInt, pVariant: CValuesRef<*>?): Int = memScoped { AdsTypeToPropVariant(pAdsValues?.getPointer(this), dwNumValues, pVariant?.getPointer(this)) }

fun AdsFreeAdsValues(pAdsValues: CPointer<*>?, dwNumValues: UInt): Unit = proc(procs, 19, "ACTIVEDS.dll", "AdsFreeAdsValues").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(pAdsValues), dwNumValues.toInt())

fun AdsFreeAdsValues(pAdsValues: CValuesRef<*>?, dwNumValues: UInt): Unit = memScoped { AdsFreeAdsValues(pAdsValues?.getPointer(this), dwNumValues) }

fun BinarySDToSecurityDescriptor(pSecurityDescriptor: CPointer<*>?, pVarsec: CPointer<*>?, pszServerName: CPointer<*>?, userName: CPointer<*>?, passWord: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 20, "ACTIVEDS.dll", "BinarySDToSecurityDescriptor").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(pSecurityDescriptor), address(pVarsec), address(pszServerName), address(userName), address(passWord), dwFlags.toInt())

fun BinarySDToSecurityDescriptor(pSecurityDescriptor: CValuesRef<*>?, pVarsec: CValuesRef<*>?, pszServerName: CValuesRef<*>?, userName: CValuesRef<*>?, passWord: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BinarySDToSecurityDescriptor(pSecurityDescriptor?.getPointer(this), pVarsec?.getPointer(this), pszServerName?.getPointer(this), userName?.getPointer(this), passWord?.getPointer(this), dwFlags) }

fun SecurityDescriptorToBinarySD(vVarSecDes: CValue<windows.win32.system.variant.VARIANT>, ppSecurityDescriptor: CPointer<*>?, pdwSDLength: CPointer<*>?, pszServerName: CPointer<*>?, userName: CPointer<*>?, passWord: CPointer<*>?, dwFlags: UInt): Int = memScoped { proc(procs, 21, "ACTIVEDS.dll", "SecurityDescriptorToBinarySD").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(byValue(vVarSecDes.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(ppSecurityDescriptor), address(pdwSDLength), address(pszServerName), address(userName), address(passWord), dwFlags.toInt()) }

fun SecurityDescriptorToBinarySD(vVarSecDes: CValue<windows.win32.system.variant.VARIANT>, ppSecurityDescriptor: CValuesRef<*>?, pdwSDLength: CValuesRef<*>?, pszServerName: CValuesRef<*>?, userName: CValuesRef<*>?, passWord: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SecurityDescriptorToBinarySD(vVarSecDes, ppSecurityDescriptor?.getPointer(this), pdwSDLength?.getPointer(this), pszServerName?.getPointer(this), userName?.getPointer(this), passWord?.getPointer(this), dwFlags) }

fun DsBrowseForContainerW(pInfo: CPointer<*>?): Int = proc(procs, 22, "dsuiext.dll", "DsBrowseForContainerW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInfo))

fun DsBrowseForContainerW(pInfo: CValuesRef<*>?): Int = memScoped { DsBrowseForContainerW(pInfo?.getPointer(this)) }

fun DsBrowseForContainerA(pInfo: CPointer<*>?): Int = proc(procs, 23, "dsuiext.dll", "DsBrowseForContainerA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInfo))

fun DsBrowseForContainerA(pInfo: CValuesRef<*>?): Int = memScoped { DsBrowseForContainerA(pInfo?.getPointer(this)) }

fun DsGetIcon(dwFlags: UInt, pszObjectClass: CPointer<*>?, cxImage: Int, cyImage: Int): COpaquePointer? = proc(procs, 24, "dsuiext.dll", "DsGetIcon").toCPointer<CFunction<(Int, Long, Int, Int) -> Long>>()!!(dwFlags.toInt(), address(pszObjectClass), cxImage, cyImage).toCPointer<COpaque>()

fun DsGetIcon(dwFlags: UInt, pszObjectClass: CValuesRef<*>?, cxImage: Int, cyImage: Int): COpaquePointer? = memScoped { DsGetIcon(dwFlags, pszObjectClass?.getPointer(this), cxImage, cyImage) }

fun DsGetFriendlyClassName(pszObjectClass: CPointer<*>?, pszBuffer: CPointer<*>?, cchBuffer: UInt): Int = proc(procs, 25, "dsuiext.dll", "DsGetFriendlyClassName").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszObjectClass), address(pszBuffer), cchBuffer.toInt())

fun DsGetFriendlyClassName(pszObjectClass: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, cchBuffer: UInt): Int = memScoped { DsGetFriendlyClassName(pszObjectClass?.getPointer(this), pszBuffer?.getPointer(this), cchBuffer) }

fun ADsPropCreateNotifyObj(pAppThdDataObj: CPointer<*>?, pwzADsObjName: CPointer<*>?, phNotifyObj: CPointer<*>?): Int = proc(procs, 26, "dsprop.dll", "ADsPropCreateNotifyObj").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pAppThdDataObj), address(pwzADsObjName), address(phNotifyObj))

fun ADsPropCreateNotifyObj(pAppThdDataObj: CValuesRef<*>?, pwzADsObjName: CValuesRef<*>?, phNotifyObj: CValuesRef<*>?): Int = memScoped { ADsPropCreateNotifyObj(pAppThdDataObj?.getPointer(this), pwzADsObjName?.getPointer(this), phNotifyObj?.getPointer(this)) }

fun ADsPropGetInitInfo(hNotifyObj: CPointer<*>?, pInitParams: CPointer<*>?): Int = proc(procs, 27, "dsprop.dll", "ADsPropGetInitInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hNotifyObj), address(pInitParams))

fun ADsPropGetInitInfo(hNotifyObj: CValuesRef<*>?, pInitParams: CValuesRef<*>?): Int = memScoped { ADsPropGetInitInfo(hNotifyObj?.getPointer(this), pInitParams?.getPointer(this)) }

fun ADsPropSetHwndWithTitle(hNotifyObj: CPointer<*>?, hPage: CPointer<*>?, ptzTitle: CPointer<*>?): Int = proc(procs, 28, "dsprop.dll", "ADsPropSetHwndWithTitle").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hNotifyObj), address(hPage), address(ptzTitle))

fun ADsPropSetHwndWithTitle(hNotifyObj: CValuesRef<*>?, hPage: CValuesRef<*>?, ptzTitle: CValuesRef<*>?): Int = memScoped { ADsPropSetHwndWithTitle(hNotifyObj?.getPointer(this), hPage?.getPointer(this), ptzTitle?.getPointer(this)) }

fun ADsPropSetHwnd(hNotifyObj: CPointer<*>?, hPage: CPointer<*>?): Int = proc(procs, 29, "dsprop.dll", "ADsPropSetHwnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hNotifyObj), address(hPage))

fun ADsPropSetHwnd(hNotifyObj: CValuesRef<*>?, hPage: CValuesRef<*>?): Int = memScoped { ADsPropSetHwnd(hNotifyObj?.getPointer(this), hPage?.getPointer(this)) }

fun ADsPropCheckIfWritable(pwzAttr: CPointer<*>?, pWritableAttrs: CPointer<*>?): Int = proc(procs, 30, "dsprop.dll", "ADsPropCheckIfWritable").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pwzAttr), address(pWritableAttrs))

fun ADsPropCheckIfWritable(pwzAttr: CValuesRef<*>?, pWritableAttrs: CValuesRef<*>?): Int = memScoped { ADsPropCheckIfWritable(pwzAttr?.getPointer(this), pWritableAttrs?.getPointer(this)) }

fun ADsPropSendErrorMessage(hNotifyObj: CPointer<*>?, pError: CPointer<*>?): Int = proc(procs, 31, "dsprop.dll", "ADsPropSendErrorMessage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hNotifyObj), address(pError))

fun ADsPropSendErrorMessage(hNotifyObj: CValuesRef<*>?, pError: CValuesRef<*>?): Int = memScoped { ADsPropSendErrorMessage(hNotifyObj?.getPointer(this), pError?.getPointer(this)) }

fun ADsPropShowErrorDialog(hNotifyObj: CPointer<*>?, hPage: CPointer<*>?): Int = proc(procs, 32, "dsprop.dll", "ADsPropShowErrorDialog").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hNotifyObj), address(hPage))

fun ADsPropShowErrorDialog(hNotifyObj: CValuesRef<*>?, hPage: CValuesRef<*>?): Int = memScoped { ADsPropShowErrorDialog(hNotifyObj?.getPointer(this), hPage?.getPointer(this)) }

fun DsMakeSpnW(ServiceClass: CPointer<*>?, ServiceName: CPointer<*>?, InstanceName: CPointer<*>?, InstancePort: UShort, Referrer: CPointer<*>?, pcSpnLength: CPointer<*>?, pszSpn: CPointer<*>?): UInt = proc(procs, 33, "DSPARSE.dll", "DsMakeSpnW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServiceClass), address(ServiceName), address(InstanceName), InstancePort.toInt(), address(Referrer), address(pcSpnLength), address(pszSpn)).toUInt()

fun DsMakeSpnW(ServiceClass: CValuesRef<*>?, ServiceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, InstancePort: UShort, Referrer: CValuesRef<*>?, pcSpnLength: CValuesRef<*>?, pszSpn: CValuesRef<*>?): UInt = memScoped { DsMakeSpnW(ServiceClass?.getPointer(this), ServiceName?.getPointer(this), InstanceName?.getPointer(this), InstancePort, Referrer?.getPointer(this), pcSpnLength?.getPointer(this), pszSpn?.getPointer(this)) }

fun DsMakeSpnA(ServiceClass: CPointer<*>?, ServiceName: CPointer<*>?, InstanceName: CPointer<*>?, InstancePort: UShort, Referrer: CPointer<*>?, pcSpnLength: CPointer<*>?, pszSpn: CPointer<*>?): UInt = proc(procs, 34, "DSPARSE.dll", "DsMakeSpnA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(ServiceClass), address(ServiceName), address(InstanceName), InstancePort.toInt(), address(Referrer), address(pcSpnLength), address(pszSpn)).toUInt()

fun DsMakeSpnA(ServiceClass: CValuesRef<*>?, ServiceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, InstancePort: UShort, Referrer: CValuesRef<*>?, pcSpnLength: CValuesRef<*>?, pszSpn: CValuesRef<*>?): UInt = memScoped { DsMakeSpnA(ServiceClass?.getPointer(this), ServiceName?.getPointer(this), InstanceName?.getPointer(this), InstancePort, Referrer?.getPointer(this), pcSpnLength?.getPointer(this), pszSpn?.getPointer(this)) }

fun DsCrackSpnA(pszSpn: CPointer<*>?, pcServiceClass: CPointer<*>?, ServiceClass: CPointer<*>?, pcServiceName: CPointer<*>?, ServiceName: CPointer<*>?, pcInstanceName: CPointer<*>?, InstanceName: CPointer<*>?, pInstancePort: CPointer<*>?): UInt = proc(procs, 35, "DSPARSE.dll", "DsCrackSpnA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszSpn), address(pcServiceClass), address(ServiceClass), address(pcServiceName), address(ServiceName), address(pcInstanceName), address(InstanceName), address(pInstancePort)).toUInt()

fun DsCrackSpnA(pszSpn: CValuesRef<*>?, pcServiceClass: CValuesRef<*>?, ServiceClass: CValuesRef<*>?, pcServiceName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, pcInstanceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, pInstancePort: CValuesRef<*>?): UInt = memScoped { DsCrackSpnA(pszSpn?.getPointer(this), pcServiceClass?.getPointer(this), ServiceClass?.getPointer(this), pcServiceName?.getPointer(this), ServiceName?.getPointer(this), pcInstanceName?.getPointer(this), InstanceName?.getPointer(this), pInstancePort?.getPointer(this)) }

fun DsCrackSpnW(pszSpn: CPointer<*>?, pcServiceClass: CPointer<*>?, ServiceClass: CPointer<*>?, pcServiceName: CPointer<*>?, ServiceName: CPointer<*>?, pcInstanceName: CPointer<*>?, InstanceName: CPointer<*>?, pInstancePort: CPointer<*>?): UInt = proc(procs, 36, "DSPARSE.dll", "DsCrackSpnW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszSpn), address(pcServiceClass), address(ServiceClass), address(pcServiceName), address(ServiceName), address(pcInstanceName), address(InstanceName), address(pInstancePort)).toUInt()

fun DsCrackSpnW(pszSpn: CValuesRef<*>?, pcServiceClass: CValuesRef<*>?, ServiceClass: CValuesRef<*>?, pcServiceName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, pcInstanceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, pInstancePort: CValuesRef<*>?): UInt = memScoped { DsCrackSpnW(pszSpn?.getPointer(this), pcServiceClass?.getPointer(this), ServiceClass?.getPointer(this), pcServiceName?.getPointer(this), ServiceName?.getPointer(this), pcInstanceName?.getPointer(this), InstanceName?.getPointer(this), pInstancePort?.getPointer(this)) }

fun DsQuoteRdnValueW(cUnquotedRdnValueLength: UInt, psUnquotedRdnValue: CPointer<*>?, pcQuotedRdnValueLength: CPointer<*>?, psQuotedRdnValue: CPointer<*>?): UInt = proc(procs, 37, "DSPARSE.dll", "DsQuoteRdnValueW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cUnquotedRdnValueLength.toInt(), address(psUnquotedRdnValue), address(pcQuotedRdnValueLength), address(psQuotedRdnValue)).toUInt()

fun DsQuoteRdnValueW(cUnquotedRdnValueLength: UInt, psUnquotedRdnValue: CValuesRef<*>?, pcQuotedRdnValueLength: CValuesRef<*>?, psQuotedRdnValue: CValuesRef<*>?): UInt = memScoped { DsQuoteRdnValueW(cUnquotedRdnValueLength, psUnquotedRdnValue?.getPointer(this), pcQuotedRdnValueLength?.getPointer(this), psQuotedRdnValue?.getPointer(this)) }

fun DsQuoteRdnValueA(cUnquotedRdnValueLength: UInt, psUnquotedRdnValue: CPointer<*>?, pcQuotedRdnValueLength: CPointer<*>?, psQuotedRdnValue: CPointer<*>?): UInt = proc(procs, 38, "DSPARSE.dll", "DsQuoteRdnValueA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cUnquotedRdnValueLength.toInt(), address(psUnquotedRdnValue), address(pcQuotedRdnValueLength), address(psQuotedRdnValue)).toUInt()

fun DsQuoteRdnValueA(cUnquotedRdnValueLength: UInt, psUnquotedRdnValue: CValuesRef<*>?, pcQuotedRdnValueLength: CValuesRef<*>?, psQuotedRdnValue: CValuesRef<*>?): UInt = memScoped { DsQuoteRdnValueA(cUnquotedRdnValueLength, psUnquotedRdnValue?.getPointer(this), pcQuotedRdnValueLength?.getPointer(this), psQuotedRdnValue?.getPointer(this)) }

fun DsUnquoteRdnValueW(cQuotedRdnValueLength: UInt, psQuotedRdnValue: CPointer<*>?, pcUnquotedRdnValueLength: CPointer<*>?, psUnquotedRdnValue: CPointer<*>?): UInt = proc(procs, 39, "DSPARSE.dll", "DsUnquoteRdnValueW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cQuotedRdnValueLength.toInt(), address(psQuotedRdnValue), address(pcUnquotedRdnValueLength), address(psUnquotedRdnValue)).toUInt()

fun DsUnquoteRdnValueW(cQuotedRdnValueLength: UInt, psQuotedRdnValue: CValuesRef<*>?, pcUnquotedRdnValueLength: CValuesRef<*>?, psUnquotedRdnValue: CValuesRef<*>?): UInt = memScoped { DsUnquoteRdnValueW(cQuotedRdnValueLength, psQuotedRdnValue?.getPointer(this), pcUnquotedRdnValueLength?.getPointer(this), psUnquotedRdnValue?.getPointer(this)) }

fun DsUnquoteRdnValueA(cQuotedRdnValueLength: UInt, psQuotedRdnValue: CPointer<*>?, pcUnquotedRdnValueLength: CPointer<*>?, psUnquotedRdnValue: CPointer<*>?): UInt = proc(procs, 40, "DSPARSE.dll", "DsUnquoteRdnValueA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cQuotedRdnValueLength.toInt(), address(psQuotedRdnValue), address(pcUnquotedRdnValueLength), address(psUnquotedRdnValue)).toUInt()

fun DsUnquoteRdnValueA(cQuotedRdnValueLength: UInt, psQuotedRdnValue: CValuesRef<*>?, pcUnquotedRdnValueLength: CValuesRef<*>?, psUnquotedRdnValue: CValuesRef<*>?): UInt = memScoped { DsUnquoteRdnValueA(cQuotedRdnValueLength, psQuotedRdnValue?.getPointer(this), pcUnquotedRdnValueLength?.getPointer(this), psUnquotedRdnValue?.getPointer(this)) }

fun DsGetRdnW(ppDN: CPointer<*>?, pcDN: CPointer<*>?, ppKey: CPointer<*>?, pcKey: CPointer<*>?, ppVal: CPointer<*>?, pcVal: CPointer<*>?): UInt = proc(procs, 41, "DSPARSE.dll", "DsGetRdnW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ppDN), address(pcDN), address(ppKey), address(pcKey), address(ppVal), address(pcVal)).toUInt()

fun DsGetRdnW(ppDN: CValuesRef<*>?, pcDN: CValuesRef<*>?, ppKey: CValuesRef<*>?, pcKey: CValuesRef<*>?, ppVal: CValuesRef<*>?, pcVal: CValuesRef<*>?): UInt = memScoped { DsGetRdnW(ppDN?.getPointer(this), pcDN?.getPointer(this), ppKey?.getPointer(this), pcKey?.getPointer(this), ppVal?.getPointer(this), pcVal?.getPointer(this)) }

fun DsCrackUnquotedMangledRdnW(pszRDN: CPointer<*>?, cchRDN: UInt, pGuid: CPointer<*>?, peDsMangleFor: CPointer<*>?): Int = proc(procs, 42, "DSPARSE.dll", "DsCrackUnquotedMangledRdnW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pszRDN), cchRDN.toInt(), address(pGuid), address(peDsMangleFor))

fun DsCrackUnquotedMangledRdnW(pszRDN: CValuesRef<*>?, cchRDN: UInt, pGuid: CValuesRef<*>?, peDsMangleFor: CValuesRef<*>?): Int = memScoped { DsCrackUnquotedMangledRdnW(pszRDN?.getPointer(this), cchRDN, pGuid?.getPointer(this), peDsMangleFor?.getPointer(this)) }

fun DsCrackUnquotedMangledRdnA(pszRDN: CPointer<*>?, cchRDN: UInt, pGuid: CPointer<*>?, peDsMangleFor: CPointer<*>?): Int = proc(procs, 43, "DSPARSE.dll", "DsCrackUnquotedMangledRdnA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pszRDN), cchRDN.toInt(), address(pGuid), address(peDsMangleFor))

fun DsCrackUnquotedMangledRdnA(pszRDN: CValuesRef<*>?, cchRDN: UInt, pGuid: CValuesRef<*>?, peDsMangleFor: CValuesRef<*>?): Int = memScoped { DsCrackUnquotedMangledRdnA(pszRDN?.getPointer(this), cchRDN, pGuid?.getPointer(this), peDsMangleFor?.getPointer(this)) }

fun DsIsMangledRdnValueW(pszRdn: CPointer<*>?, cRdn: UInt, eDsMangleForDesired: Int): Int = proc(procs, 44, "DSPARSE.dll", "DsIsMangledRdnValueW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pszRdn), cRdn.toInt(), eDsMangleForDesired)

fun DsIsMangledRdnValueW(pszRdn: CValuesRef<*>?, cRdn: UInt, eDsMangleForDesired: Int): Int = memScoped { DsIsMangledRdnValueW(pszRdn?.getPointer(this), cRdn, eDsMangleForDesired) }

fun DsIsMangledRdnValueA(pszRdn: CPointer<*>?, cRdn: UInt, eDsMangleForDesired: Int): Int = proc(procs, 45, "DSPARSE.dll", "DsIsMangledRdnValueA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pszRdn), cRdn.toInt(), eDsMangleForDesired)

fun DsIsMangledRdnValueA(pszRdn: CValuesRef<*>?, cRdn: UInt, eDsMangleForDesired: Int): Int = memScoped { DsIsMangledRdnValueA(pszRdn?.getPointer(this), cRdn, eDsMangleForDesired) }

fun DsIsMangledDnA(pszDn: CPointer<*>?, eDsMangleFor: Int): Int = proc(procs, 46, "DSPARSE.dll", "DsIsMangledDnA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszDn), eDsMangleFor)

fun DsIsMangledDnA(pszDn: CValuesRef<*>?, eDsMangleFor: Int): Int = memScoped { DsIsMangledDnA(pszDn?.getPointer(this), eDsMangleFor) }

fun DsIsMangledDnW(pszDn: CPointer<*>?, eDsMangleFor: Int): Int = proc(procs, 47, "DSPARSE.dll", "DsIsMangledDnW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pszDn), eDsMangleFor)

fun DsIsMangledDnW(pszDn: CValuesRef<*>?, eDsMangleFor: Int): Int = memScoped { DsIsMangledDnW(pszDn?.getPointer(this), eDsMangleFor) }

fun DsCrackSpn2A(pszSpn: CPointer<*>?, cSpn: UInt, pcServiceClass: CPointer<*>?, ServiceClass: CPointer<*>?, pcServiceName: CPointer<*>?, ServiceName: CPointer<*>?, pcInstanceName: CPointer<*>?, InstanceName: CPointer<*>?, pInstancePort: CPointer<*>?): UInt = proc(procs, 48, "DSPARSE.dll", "DsCrackSpn2A").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszSpn), cSpn.toInt(), address(pcServiceClass), address(ServiceClass), address(pcServiceName), address(ServiceName), address(pcInstanceName), address(InstanceName), address(pInstancePort)).toUInt()

fun DsCrackSpn2A(pszSpn: CValuesRef<*>?, cSpn: UInt, pcServiceClass: CValuesRef<*>?, ServiceClass: CValuesRef<*>?, pcServiceName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, pcInstanceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, pInstancePort: CValuesRef<*>?): UInt = memScoped { DsCrackSpn2A(pszSpn?.getPointer(this), cSpn, pcServiceClass?.getPointer(this), ServiceClass?.getPointer(this), pcServiceName?.getPointer(this), ServiceName?.getPointer(this), pcInstanceName?.getPointer(this), InstanceName?.getPointer(this), pInstancePort?.getPointer(this)) }

fun DsCrackSpn2W(pszSpn: CPointer<*>?, cSpn: UInt, pcServiceClass: CPointer<*>?, ServiceClass: CPointer<*>?, pcServiceName: CPointer<*>?, ServiceName: CPointer<*>?, pcInstanceName: CPointer<*>?, InstanceName: CPointer<*>?, pInstancePort: CPointer<*>?): UInt = proc(procs, 49, "DSPARSE.dll", "DsCrackSpn2W").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszSpn), cSpn.toInt(), address(pcServiceClass), address(ServiceClass), address(pcServiceName), address(ServiceName), address(pcInstanceName), address(InstanceName), address(pInstancePort)).toUInt()

fun DsCrackSpn2W(pszSpn: CValuesRef<*>?, cSpn: UInt, pcServiceClass: CValuesRef<*>?, ServiceClass: CValuesRef<*>?, pcServiceName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, pcInstanceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, pInstancePort: CValuesRef<*>?): UInt = memScoped { DsCrackSpn2W(pszSpn?.getPointer(this), cSpn, pcServiceClass?.getPointer(this), ServiceClass?.getPointer(this), pcServiceName?.getPointer(this), ServiceName?.getPointer(this), pcInstanceName?.getPointer(this), InstanceName?.getPointer(this), pInstancePort?.getPointer(this)) }

fun DsCrackSpn3W(pszSpn: CPointer<*>?, cSpn: UInt, pcHostName: CPointer<*>?, HostName: CPointer<*>?, pcInstanceName: CPointer<*>?, InstanceName: CPointer<*>?, pPortNumber: CPointer<*>?, pcDomainName: CPointer<*>?, DomainName: CPointer<*>?, pcRealmName: CPointer<*>?, RealmName: CPointer<*>?): UInt = proc(procs, 50, "DSPARSE.dll", "DsCrackSpn3W").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszSpn), cSpn.toInt(), address(pcHostName), address(HostName), address(pcInstanceName), address(InstanceName), address(pPortNumber), address(pcDomainName), address(DomainName), address(pcRealmName), address(RealmName)).toUInt()

fun DsCrackSpn3W(pszSpn: CValuesRef<*>?, cSpn: UInt, pcHostName: CValuesRef<*>?, HostName: CValuesRef<*>?, pcInstanceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, pPortNumber: CValuesRef<*>?, pcDomainName: CValuesRef<*>?, DomainName: CValuesRef<*>?, pcRealmName: CValuesRef<*>?, RealmName: CValuesRef<*>?): UInt = memScoped { DsCrackSpn3W(pszSpn?.getPointer(this), cSpn, pcHostName?.getPointer(this), HostName?.getPointer(this), pcInstanceName?.getPointer(this), InstanceName?.getPointer(this), pPortNumber?.getPointer(this), pcDomainName?.getPointer(this), DomainName?.getPointer(this), pcRealmName?.getPointer(this), RealmName?.getPointer(this)) }

fun DsCrackSpn4W(pszSpn: CPointer<*>?, cSpn: UInt, pcHostName: CPointer<*>?, HostName: CPointer<*>?, pcInstanceName: CPointer<*>?, InstanceName: CPointer<*>?, pcPortName: CPointer<*>?, PortName: CPointer<*>?, pcDomainName: CPointer<*>?, DomainName: CPointer<*>?, pcRealmName: CPointer<*>?, RealmName: CPointer<*>?): UInt = proc(procs, 51, "DSPARSE.dll", "DsCrackSpn4W").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszSpn), cSpn.toInt(), address(pcHostName), address(HostName), address(pcInstanceName), address(InstanceName), address(pcPortName), address(PortName), address(pcDomainName), address(DomainName), address(pcRealmName), address(RealmName)).toUInt()

fun DsCrackSpn4W(pszSpn: CValuesRef<*>?, cSpn: UInt, pcHostName: CValuesRef<*>?, HostName: CValuesRef<*>?, pcInstanceName: CValuesRef<*>?, InstanceName: CValuesRef<*>?, pcPortName: CValuesRef<*>?, PortName: CValuesRef<*>?, pcDomainName: CValuesRef<*>?, DomainName: CValuesRef<*>?, pcRealmName: CValuesRef<*>?, RealmName: CValuesRef<*>?): UInt = memScoped { DsCrackSpn4W(pszSpn?.getPointer(this), cSpn, pcHostName?.getPointer(this), HostName?.getPointer(this), pcInstanceName?.getPointer(this), InstanceName?.getPointer(this), pcPortName?.getPointer(this), PortName?.getPointer(this), pcDomainName?.getPointer(this), DomainName?.getPointer(this), pcRealmName?.getPointer(this), RealmName?.getPointer(this)) }

fun DsBindW(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 52, "NTDSAPI.dll", "DsBindW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(phDS)).toUInt()

fun DsBindW(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindW(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindA(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 53, "NTDSAPI.dll", "DsBindA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(phDS)).toUInt()

fun DsBindA(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindA(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindWithCredW(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 54, "NTDSAPI.dll", "DsBindWithCredW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(AuthIdentity), address(phDS)).toUInt()

fun DsBindWithCredW(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindWithCredW(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindWithCredA(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 55, "NTDSAPI.dll", "DsBindWithCredA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(AuthIdentity), address(phDS)).toUInt()

fun DsBindWithCredA(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindWithCredA(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindWithSpnW(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, ServicePrincipalName: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 56, "NTDSAPI.dll", "DsBindWithSpnW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(AuthIdentity), address(ServicePrincipalName), address(phDS)).toUInt()

fun DsBindWithSpnW(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, ServicePrincipalName: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindWithSpnW(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), ServicePrincipalName?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindWithSpnA(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, ServicePrincipalName: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 57, "NTDSAPI.dll", "DsBindWithSpnA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(AuthIdentity), address(ServicePrincipalName), address(phDS)).toUInt()

fun DsBindWithSpnA(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, ServicePrincipalName: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindWithSpnA(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), ServicePrincipalName?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindWithSpnExW(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, ServicePrincipalName: CPointer<*>?, BindFlags: UInt, phDS: CPointer<*>?): UInt = proc(procs, 58, "NTDSAPI.dll", "DsBindWithSpnExW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(AuthIdentity), address(ServicePrincipalName), BindFlags.toInt(), address(phDS)).toUInt()

fun DsBindWithSpnExW(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, ServicePrincipalName: CValuesRef<*>?, BindFlags: UInt, phDS: CValuesRef<*>?): UInt = memScoped { DsBindWithSpnExW(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), ServicePrincipalName?.getPointer(this), BindFlags, phDS?.getPointer(this)) }

fun DsBindWithSpnExA(DomainControllerName: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, ServicePrincipalName: CPointer<*>?, BindFlags: UInt, phDS: CPointer<*>?): UInt = proc(procs, 59, "NTDSAPI.dll", "DsBindWithSpnExA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(DomainControllerName), address(DnsDomainName), address(AuthIdentity), address(ServicePrincipalName), BindFlags.toInt(), address(phDS)).toUInt()

fun DsBindWithSpnExA(DomainControllerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, ServicePrincipalName: CValuesRef<*>?, BindFlags: UInt, phDS: CValuesRef<*>?): UInt = memScoped { DsBindWithSpnExA(DomainControllerName?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), ServicePrincipalName?.getPointer(this), BindFlags, phDS?.getPointer(this)) }

fun DsBindByInstanceW(ServerName: CPointer<*>?, Annotation: CPointer<*>?, InstanceGuid: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, ServicePrincipalName: CPointer<*>?, BindFlags: UInt, phDS: CPointer<*>?): UInt = proc(procs, 60, "NTDSAPI.dll", "DsBindByInstanceW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ServerName), address(Annotation), address(InstanceGuid), address(DnsDomainName), address(AuthIdentity), address(ServicePrincipalName), BindFlags.toInt(), address(phDS)).toUInt()

fun DsBindByInstanceW(ServerName: CValuesRef<*>?, Annotation: CValuesRef<*>?, InstanceGuid: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, ServicePrincipalName: CValuesRef<*>?, BindFlags: UInt, phDS: CValuesRef<*>?): UInt = memScoped { DsBindByInstanceW(ServerName?.getPointer(this), Annotation?.getPointer(this), InstanceGuid?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), ServicePrincipalName?.getPointer(this), BindFlags, phDS?.getPointer(this)) }

fun DsBindByInstanceA(ServerName: CPointer<*>?, Annotation: CPointer<*>?, InstanceGuid: CPointer<*>?, DnsDomainName: CPointer<*>?, AuthIdentity: CPointer<*>?, ServicePrincipalName: CPointer<*>?, BindFlags: UInt, phDS: CPointer<*>?): UInt = proc(procs, 61, "NTDSAPI.dll", "DsBindByInstanceA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ServerName), address(Annotation), address(InstanceGuid), address(DnsDomainName), address(AuthIdentity), address(ServicePrincipalName), BindFlags.toInt(), address(phDS)).toUInt()

fun DsBindByInstanceA(ServerName: CValuesRef<*>?, Annotation: CValuesRef<*>?, InstanceGuid: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, AuthIdentity: CValuesRef<*>?, ServicePrincipalName: CValuesRef<*>?, BindFlags: UInt, phDS: CValuesRef<*>?): UInt = memScoped { DsBindByInstanceA(ServerName?.getPointer(this), Annotation?.getPointer(this), InstanceGuid?.getPointer(this), DnsDomainName?.getPointer(this), AuthIdentity?.getPointer(this), ServicePrincipalName?.getPointer(this), BindFlags, phDS?.getPointer(this)) }

fun DsBindToISTGW(SiteName: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 62, "NTDSAPI.dll", "DsBindToISTGW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SiteName), address(phDS)).toUInt()

fun DsBindToISTGW(SiteName: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindToISTGW(SiteName?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindToISTGA(SiteName: CPointer<*>?, phDS: CPointer<*>?): UInt = proc(procs, 63, "NTDSAPI.dll", "DsBindToISTGA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SiteName), address(phDS)).toUInt()

fun DsBindToISTGA(SiteName: CValuesRef<*>?, phDS: CValuesRef<*>?): UInt = memScoped { DsBindToISTGA(SiteName?.getPointer(this), phDS?.getPointer(this)) }

fun DsBindingSetTimeout(hDS: CPointer<*>?, cTimeoutSecs: UInt): UInt = proc(procs, 64, "NTDSAPI.dll", "DsBindingSetTimeout").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hDS), cTimeoutSecs.toInt()).toUInt()

fun DsBindingSetTimeout(hDS: CValuesRef<*>?, cTimeoutSecs: UInt): UInt = memScoped { DsBindingSetTimeout(hDS?.getPointer(this), cTimeoutSecs) }

fun DsUnBindW(phDS: CPointer<*>?): UInt = proc(procs, 65, "NTDSAPI.dll", "DsUnBindW").toCPointer<CFunction<(Long) -> Int>>()!!(address(phDS)).toUInt()

fun DsUnBindW(phDS: CValuesRef<*>?): UInt = memScoped { DsUnBindW(phDS?.getPointer(this)) }

fun DsUnBindA(phDS: CPointer<*>?): UInt = proc(procs, 66, "NTDSAPI.dll", "DsUnBindA").toCPointer<CFunction<(Long) -> Int>>()!!(address(phDS)).toUInt()

fun DsUnBindA(phDS: CValuesRef<*>?): UInt = memScoped { DsUnBindA(phDS?.getPointer(this)) }

fun DsMakePasswordCredentialsW(User: CPointer<*>?, Domain: CPointer<*>?, Password: CPointer<*>?, pAuthIdentity: CPointer<*>?): UInt = proc(procs, 67, "NTDSAPI.dll", "DsMakePasswordCredentialsW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(User), address(Domain), address(Password), address(pAuthIdentity)).toUInt()

fun DsMakePasswordCredentialsW(User: CValuesRef<*>?, Domain: CValuesRef<*>?, Password: CValuesRef<*>?, pAuthIdentity: CValuesRef<*>?): UInt = memScoped { DsMakePasswordCredentialsW(User?.getPointer(this), Domain?.getPointer(this), Password?.getPointer(this), pAuthIdentity?.getPointer(this)) }

fun DsMakePasswordCredentialsA(User: CPointer<*>?, Domain: CPointer<*>?, Password: CPointer<*>?, pAuthIdentity: CPointer<*>?): UInt = proc(procs, 68, "NTDSAPI.dll", "DsMakePasswordCredentialsA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(User), address(Domain), address(Password), address(pAuthIdentity)).toUInt()

fun DsMakePasswordCredentialsA(User: CValuesRef<*>?, Domain: CValuesRef<*>?, Password: CValuesRef<*>?, pAuthIdentity: CValuesRef<*>?): UInt = memScoped { DsMakePasswordCredentialsA(User?.getPointer(this), Domain?.getPointer(this), Password?.getPointer(this), pAuthIdentity?.getPointer(this)) }

fun DsFreePasswordCredentials(AuthIdentity: CPointer<*>?): Unit = proc(procs, 69, "NTDSAPI.dll", "DsFreePasswordCredentials").toCPointer<CFunction<(Long) -> Unit>>()!!(address(AuthIdentity))

fun DsFreePasswordCredentials(AuthIdentity: CValuesRef<*>?): Unit = memScoped { DsFreePasswordCredentials(AuthIdentity?.getPointer(this)) }

fun DsCrackNamesW(hDS: CPointer<*>?, flags: Int, formatOffered: Int, formatDesired: Int, cNames: UInt, rpNames: CPointer<*>?, ppResult: CPointer<*>?): UInt = proc(procs, 70, "NTDSAPI.dll", "DsCrackNamesW").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(hDS), flags, formatOffered, formatDesired, cNames.toInt(), address(rpNames), address(ppResult)).toUInt()

fun DsCrackNamesW(hDS: CValuesRef<*>?, flags: Int, formatOffered: Int, formatDesired: Int, cNames: UInt, rpNames: CValuesRef<*>?, ppResult: CValuesRef<*>?): UInt = memScoped { DsCrackNamesW(hDS?.getPointer(this), flags, formatOffered, formatDesired, cNames, rpNames?.getPointer(this), ppResult?.getPointer(this)) }

fun DsCrackNamesA(hDS: CPointer<*>?, flags: Int, formatOffered: Int, formatDesired: Int, cNames: UInt, rpNames: CPointer<*>?, ppResult: CPointer<*>?): UInt = proc(procs, 71, "NTDSAPI.dll", "DsCrackNamesA").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(hDS), flags, formatOffered, formatDesired, cNames.toInt(), address(rpNames), address(ppResult)).toUInt()

fun DsCrackNamesA(hDS: CValuesRef<*>?, flags: Int, formatOffered: Int, formatDesired: Int, cNames: UInt, rpNames: CValuesRef<*>?, ppResult: CValuesRef<*>?): UInt = memScoped { DsCrackNamesA(hDS?.getPointer(this), flags, formatOffered, formatDesired, cNames, rpNames?.getPointer(this), ppResult?.getPointer(this)) }

fun DsFreeNameResultW(pResult: CPointer<*>?): Unit = proc(procs, 72, "NTDSAPI.dll", "DsFreeNameResultW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pResult))

fun DsFreeNameResultW(pResult: CValuesRef<*>?): Unit = memScoped { DsFreeNameResultW(pResult?.getPointer(this)) }

fun DsFreeNameResultA(pResult: CPointer<*>?): Unit = proc(procs, 73, "NTDSAPI.dll", "DsFreeNameResultA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pResult))

fun DsFreeNameResultA(pResult: CValuesRef<*>?): Unit = memScoped { DsFreeNameResultA(pResult?.getPointer(this)) }

fun DsGetSpnA(ServiceType: Int, ServiceClass: CPointer<*>?, ServiceName: CPointer<*>?, InstancePort: UShort, cInstanceNames: UShort, pInstanceNames: CPointer<*>?, pInstancePorts: CPointer<*>?, pcSpn: CPointer<*>?, prpszSpn: CPointer<*>?): UInt = proc(procs, 74, "NTDSAPI.dll", "DsGetSpnA").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(ServiceType, address(ServiceClass), address(ServiceName), InstancePort.toInt(), cInstanceNames.toInt(), address(pInstanceNames), address(pInstancePorts), address(pcSpn), address(prpszSpn)).toUInt()

fun DsGetSpnA(ServiceType: Int, ServiceClass: CValuesRef<*>?, ServiceName: CValuesRef<*>?, InstancePort: UShort, cInstanceNames: UShort, pInstanceNames: CValuesRef<*>?, pInstancePorts: CValuesRef<*>?, pcSpn: CValuesRef<*>?, prpszSpn: CValuesRef<*>?): UInt = memScoped { DsGetSpnA(ServiceType, ServiceClass?.getPointer(this), ServiceName?.getPointer(this), InstancePort, cInstanceNames, pInstanceNames?.getPointer(this), pInstancePorts?.getPointer(this), pcSpn?.getPointer(this), prpszSpn?.getPointer(this)) }

fun DsGetSpnW(ServiceType: Int, ServiceClass: CPointer<*>?, ServiceName: CPointer<*>?, InstancePort: UShort, cInstanceNames: UShort, pInstanceNames: CPointer<*>?, pInstancePorts: CPointer<*>?, pcSpn: CPointer<*>?, prpszSpn: CPointer<*>?): UInt = proc(procs, 75, "NTDSAPI.dll", "DsGetSpnW").toCPointer<CFunction<(Int, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(ServiceType, address(ServiceClass), address(ServiceName), InstancePort.toInt(), cInstanceNames.toInt(), address(pInstanceNames), address(pInstancePorts), address(pcSpn), address(prpszSpn)).toUInt()

fun DsGetSpnW(ServiceType: Int, ServiceClass: CValuesRef<*>?, ServiceName: CValuesRef<*>?, InstancePort: UShort, cInstanceNames: UShort, pInstanceNames: CValuesRef<*>?, pInstancePorts: CValuesRef<*>?, pcSpn: CValuesRef<*>?, prpszSpn: CValuesRef<*>?): UInt = memScoped { DsGetSpnW(ServiceType, ServiceClass?.getPointer(this), ServiceName?.getPointer(this), InstancePort, cInstanceNames, pInstanceNames?.getPointer(this), pInstancePorts?.getPointer(this), pcSpn?.getPointer(this), prpszSpn?.getPointer(this)) }

fun DsFreeSpnArrayA(cSpn: UInt, rpszSpn: CPointer<*>?): Unit = proc(procs, 76, "NTDSAPI.dll", "DsFreeSpnArrayA").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(cSpn.toInt(), address(rpszSpn))

fun DsFreeSpnArrayA(cSpn: UInt, rpszSpn: CValuesRef<*>?): Unit = memScoped { DsFreeSpnArrayA(cSpn, rpszSpn?.getPointer(this)) }

fun DsFreeSpnArrayW(cSpn: UInt, rpszSpn: CPointer<*>?): Unit = proc(procs, 77, "NTDSAPI.dll", "DsFreeSpnArrayW").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(cSpn.toInt(), address(rpszSpn))

fun DsFreeSpnArrayW(cSpn: UInt, rpszSpn: CValuesRef<*>?): Unit = memScoped { DsFreeSpnArrayW(cSpn, rpszSpn?.getPointer(this)) }

fun DsWriteAccountSpnA(hDS: CPointer<*>?, Operation: Int, pszAccount: CPointer<*>?, cSpn: UInt, rpszSpn: CPointer<*>?): UInt = proc(procs, 78, "NTDSAPI.dll", "DsWriteAccountSpnA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hDS), Operation, address(pszAccount), cSpn.toInt(), address(rpszSpn)).toUInt()

fun DsWriteAccountSpnA(hDS: CValuesRef<*>?, Operation: Int, pszAccount: CValuesRef<*>?, cSpn: UInt, rpszSpn: CValuesRef<*>?): UInt = memScoped { DsWriteAccountSpnA(hDS?.getPointer(this), Operation, pszAccount?.getPointer(this), cSpn, rpszSpn?.getPointer(this)) }

fun DsWriteAccountSpnW(hDS: CPointer<*>?, Operation: Int, pszAccount: CPointer<*>?, cSpn: UInt, rpszSpn: CPointer<*>?): UInt = proc(procs, 79, "NTDSAPI.dll", "DsWriteAccountSpnW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hDS), Operation, address(pszAccount), cSpn.toInt(), address(rpszSpn)).toUInt()

fun DsWriteAccountSpnW(hDS: CValuesRef<*>?, Operation: Int, pszAccount: CValuesRef<*>?, cSpn: UInt, rpszSpn: CValuesRef<*>?): UInt = memScoped { DsWriteAccountSpnW(hDS?.getPointer(this), Operation, pszAccount?.getPointer(this), cSpn, rpszSpn?.getPointer(this)) }

fun DsClientMakeSpnForTargetServerW(ServiceClass: CPointer<*>?, ServiceName: CPointer<*>?, pcSpnLength: CPointer<*>?, pszSpn: CPointer<*>?): UInt = proc(procs, 80, "NTDSAPI.dll", "DsClientMakeSpnForTargetServerW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ServiceClass), address(ServiceName), address(pcSpnLength), address(pszSpn)).toUInt()

fun DsClientMakeSpnForTargetServerW(ServiceClass: CValuesRef<*>?, ServiceName: CValuesRef<*>?, pcSpnLength: CValuesRef<*>?, pszSpn: CValuesRef<*>?): UInt = memScoped { DsClientMakeSpnForTargetServerW(ServiceClass?.getPointer(this), ServiceName?.getPointer(this), pcSpnLength?.getPointer(this), pszSpn?.getPointer(this)) }

fun DsClientMakeSpnForTargetServerA(ServiceClass: CPointer<*>?, ServiceName: CPointer<*>?, pcSpnLength: CPointer<*>?, pszSpn: CPointer<*>?): UInt = proc(procs, 81, "NTDSAPI.dll", "DsClientMakeSpnForTargetServerA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ServiceClass), address(ServiceName), address(pcSpnLength), address(pszSpn)).toUInt()

fun DsClientMakeSpnForTargetServerA(ServiceClass: CValuesRef<*>?, ServiceName: CValuesRef<*>?, pcSpnLength: CValuesRef<*>?, pszSpn: CValuesRef<*>?): UInt = memScoped { DsClientMakeSpnForTargetServerA(ServiceClass?.getPointer(this), ServiceName?.getPointer(this), pcSpnLength?.getPointer(this), pszSpn?.getPointer(this)) }

fun DsServerRegisterSpnA(Operation: Int, ServiceClass: CPointer<*>?, UserObjectDN: CPointer<*>?): UInt = proc(procs, 82, "NTDSAPI.dll", "DsServerRegisterSpnA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Operation, address(ServiceClass), address(UserObjectDN)).toUInt()

fun DsServerRegisterSpnA(Operation: Int, ServiceClass: CValuesRef<*>?, UserObjectDN: CValuesRef<*>?): UInt = memScoped { DsServerRegisterSpnA(Operation, ServiceClass?.getPointer(this), UserObjectDN?.getPointer(this)) }

fun DsServerRegisterSpnW(Operation: Int, ServiceClass: CPointer<*>?, UserObjectDN: CPointer<*>?): UInt = proc(procs, 83, "NTDSAPI.dll", "DsServerRegisterSpnW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Operation, address(ServiceClass), address(UserObjectDN)).toUInt()

fun DsServerRegisterSpnW(Operation: Int, ServiceClass: CValuesRef<*>?, UserObjectDN: CValuesRef<*>?): UInt = memScoped { DsServerRegisterSpnW(Operation, ServiceClass?.getPointer(this), UserObjectDN?.getPointer(this)) }

fun DsReplicaSyncA(hDS: CPointer<*>?, NameContext: CPointer<*>?, pUuidDsaSrc: CPointer<*>?, Options: UInt): UInt = proc(procs, 84, "NTDSAPI.dll", "DsReplicaSyncA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(pUuidDsaSrc), Options.toInt()).toUInt()

fun DsReplicaSyncA(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, pUuidDsaSrc: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaSyncA(hDS?.getPointer(this), NameContext?.getPointer(this), pUuidDsaSrc?.getPointer(this), Options) }

fun DsReplicaSyncW(hDS: CPointer<*>?, NameContext: CPointer<*>?, pUuidDsaSrc: CPointer<*>?, Options: UInt): UInt = proc(procs, 85, "NTDSAPI.dll", "DsReplicaSyncW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(pUuidDsaSrc), Options.toInt()).toUInt()

fun DsReplicaSyncW(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, pUuidDsaSrc: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaSyncW(hDS?.getPointer(this), NameContext?.getPointer(this), pUuidDsaSrc?.getPointer(this), Options) }

fun DsReplicaAddA(hDS: CPointer<*>?, NameContext: CPointer<*>?, SourceDsaDn: CPointer<*>?, TransportDn: CPointer<*>?, SourceDsaAddress: CPointer<*>?, pSchedule: CPointer<*>?, Options: UInt): UInt = proc(procs, 86, "NTDSAPI.dll", "DsReplicaAddA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(SourceDsaDn), address(TransportDn), address(SourceDsaAddress), address(pSchedule), Options.toInt()).toUInt()

fun DsReplicaAddA(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, SourceDsaDn: CValuesRef<*>?, TransportDn: CValuesRef<*>?, SourceDsaAddress: CValuesRef<*>?, pSchedule: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaAddA(hDS?.getPointer(this), NameContext?.getPointer(this), SourceDsaDn?.getPointer(this), TransportDn?.getPointer(this), SourceDsaAddress?.getPointer(this), pSchedule?.getPointer(this), Options) }

fun DsReplicaAddW(hDS: CPointer<*>?, NameContext: CPointer<*>?, SourceDsaDn: CPointer<*>?, TransportDn: CPointer<*>?, SourceDsaAddress: CPointer<*>?, pSchedule: CPointer<*>?, Options: UInt): UInt = proc(procs, 87, "NTDSAPI.dll", "DsReplicaAddW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(SourceDsaDn), address(TransportDn), address(SourceDsaAddress), address(pSchedule), Options.toInt()).toUInt()

fun DsReplicaAddW(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, SourceDsaDn: CValuesRef<*>?, TransportDn: CValuesRef<*>?, SourceDsaAddress: CValuesRef<*>?, pSchedule: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaAddW(hDS?.getPointer(this), NameContext?.getPointer(this), SourceDsaDn?.getPointer(this), TransportDn?.getPointer(this), SourceDsaAddress?.getPointer(this), pSchedule?.getPointer(this), Options) }

fun DsReplicaDelA(hDS: CPointer<*>?, NameContext: CPointer<*>?, DsaSrc: CPointer<*>?, Options: UInt): UInt = proc(procs, 88, "NTDSAPI.dll", "DsReplicaDelA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(DsaSrc), Options.toInt()).toUInt()

fun DsReplicaDelA(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, DsaSrc: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaDelA(hDS?.getPointer(this), NameContext?.getPointer(this), DsaSrc?.getPointer(this), Options) }

fun DsReplicaDelW(hDS: CPointer<*>?, NameContext: CPointer<*>?, DsaSrc: CPointer<*>?, Options: UInt): UInt = proc(procs, 89, "NTDSAPI.dll", "DsReplicaDelW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(DsaSrc), Options.toInt()).toUInt()

fun DsReplicaDelW(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, DsaSrc: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaDelW(hDS?.getPointer(this), NameContext?.getPointer(this), DsaSrc?.getPointer(this), Options) }

fun DsReplicaModifyA(hDS: CPointer<*>?, NameContext: CPointer<*>?, pUuidSourceDsa: CPointer<*>?, TransportDn: CPointer<*>?, SourceDsaAddress: CPointer<*>?, pSchedule: CPointer<*>?, ReplicaFlags: UInt, ModifyFields: UInt, Options: UInt): UInt = proc(procs, 90, "NTDSAPI.dll", "DsReplicaModifyA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(hDS), address(NameContext), address(pUuidSourceDsa), address(TransportDn), address(SourceDsaAddress), address(pSchedule), ReplicaFlags.toInt(), ModifyFields.toInt(), Options.toInt()).toUInt()

fun DsReplicaModifyA(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, pUuidSourceDsa: CValuesRef<*>?, TransportDn: CValuesRef<*>?, SourceDsaAddress: CValuesRef<*>?, pSchedule: CValuesRef<*>?, ReplicaFlags: UInt, ModifyFields: UInt, Options: UInt): UInt = memScoped { DsReplicaModifyA(hDS?.getPointer(this), NameContext?.getPointer(this), pUuidSourceDsa?.getPointer(this), TransportDn?.getPointer(this), SourceDsaAddress?.getPointer(this), pSchedule?.getPointer(this), ReplicaFlags, ModifyFields, Options) }

fun DsReplicaModifyW(hDS: CPointer<*>?, NameContext: CPointer<*>?, pUuidSourceDsa: CPointer<*>?, TransportDn: CPointer<*>?, SourceDsaAddress: CPointer<*>?, pSchedule: CPointer<*>?, ReplicaFlags: UInt, ModifyFields: UInt, Options: UInt): UInt = proc(procs, 91, "NTDSAPI.dll", "DsReplicaModifyW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(hDS), address(NameContext), address(pUuidSourceDsa), address(TransportDn), address(SourceDsaAddress), address(pSchedule), ReplicaFlags.toInt(), ModifyFields.toInt(), Options.toInt()).toUInt()

fun DsReplicaModifyW(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, pUuidSourceDsa: CValuesRef<*>?, TransportDn: CValuesRef<*>?, SourceDsaAddress: CValuesRef<*>?, pSchedule: CValuesRef<*>?, ReplicaFlags: UInt, ModifyFields: UInt, Options: UInt): UInt = memScoped { DsReplicaModifyW(hDS?.getPointer(this), NameContext?.getPointer(this), pUuidSourceDsa?.getPointer(this), TransportDn?.getPointer(this), SourceDsaAddress?.getPointer(this), pSchedule?.getPointer(this), ReplicaFlags, ModifyFields, Options) }

fun DsReplicaUpdateRefsA(hDS: CPointer<*>?, NameContext: CPointer<*>?, DsaDest: CPointer<*>?, pUuidDsaDest: CPointer<*>?, Options: UInt): UInt = proc(procs, 92, "NTDSAPI.dll", "DsReplicaUpdateRefsA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(DsaDest), address(pUuidDsaDest), Options.toInt()).toUInt()

fun DsReplicaUpdateRefsA(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, DsaDest: CValuesRef<*>?, pUuidDsaDest: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaUpdateRefsA(hDS?.getPointer(this), NameContext?.getPointer(this), DsaDest?.getPointer(this), pUuidDsaDest?.getPointer(this), Options) }

fun DsReplicaUpdateRefsW(hDS: CPointer<*>?, NameContext: CPointer<*>?, DsaDest: CPointer<*>?, pUuidDsaDest: CPointer<*>?, Options: UInt): UInt = proc(procs, 93, "NTDSAPI.dll", "DsReplicaUpdateRefsW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(DsaDest), address(pUuidDsaDest), Options.toInt()).toUInt()

fun DsReplicaUpdateRefsW(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, DsaDest: CValuesRef<*>?, pUuidDsaDest: CValuesRef<*>?, Options: UInt): UInt = memScoped { DsReplicaUpdateRefsW(hDS?.getPointer(this), NameContext?.getPointer(this), DsaDest?.getPointer(this), pUuidDsaDest?.getPointer(this), Options) }

fun DsReplicaSyncAllA(hDS: CPointer<*>?, pszNameContext: CPointer<*>?, ulFlags: UInt, pFnCallBack: Long, pCallbackData: CPointer<*>?, pErrors: CPointer<*>?): UInt = proc(procs, 94, "NTDSAPI.dll", "DsReplicaSyncAllA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hDS), address(pszNameContext), ulFlags.toInt(), pFnCallBack, address(pCallbackData), address(pErrors)).toUInt()

fun DsReplicaSyncAllA(hDS: CValuesRef<*>?, pszNameContext: CValuesRef<*>?, ulFlags: UInt, pFnCallBack: Long, pCallbackData: CValuesRef<*>?, pErrors: CValuesRef<*>?): UInt = memScoped { DsReplicaSyncAllA(hDS?.getPointer(this), pszNameContext?.getPointer(this), ulFlags, pFnCallBack, pCallbackData?.getPointer(this), pErrors?.getPointer(this)) }

fun DsReplicaSyncAllW(hDS: CPointer<*>?, pszNameContext: CPointer<*>?, ulFlags: UInt, pFnCallBack: Long, pCallbackData: CPointer<*>?, pErrors: CPointer<*>?): UInt = proc(procs, 95, "NTDSAPI.dll", "DsReplicaSyncAllW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hDS), address(pszNameContext), ulFlags.toInt(), pFnCallBack, address(pCallbackData), address(pErrors)).toUInt()

fun DsReplicaSyncAllW(hDS: CValuesRef<*>?, pszNameContext: CValuesRef<*>?, ulFlags: UInt, pFnCallBack: Long, pCallbackData: CValuesRef<*>?, pErrors: CValuesRef<*>?): UInt = memScoped { DsReplicaSyncAllW(hDS?.getPointer(this), pszNameContext?.getPointer(this), ulFlags, pFnCallBack, pCallbackData?.getPointer(this), pErrors?.getPointer(this)) }

fun DsRemoveDsServerW(hDs: CPointer<*>?, ServerDN: CPointer<*>?, DomainDN: CPointer<*>?, fLastDcInDomain: CPointer<*>?, fCommit: Int): UInt = proc(procs, 96, "NTDSAPI.dll", "DsRemoveDsServerW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDs), address(ServerDN), address(DomainDN), address(fLastDcInDomain), fCommit).toUInt()

fun DsRemoveDsServerW(hDs: CValuesRef<*>?, ServerDN: CValuesRef<*>?, DomainDN: CValuesRef<*>?, fLastDcInDomain: CValuesRef<*>?, fCommit: Int): UInt = memScoped { DsRemoveDsServerW(hDs?.getPointer(this), ServerDN?.getPointer(this), DomainDN?.getPointer(this), fLastDcInDomain?.getPointer(this), fCommit) }

fun DsRemoveDsServerA(hDs: CPointer<*>?, ServerDN: CPointer<*>?, DomainDN: CPointer<*>?, fLastDcInDomain: CPointer<*>?, fCommit: Int): UInt = proc(procs, 97, "NTDSAPI.dll", "DsRemoveDsServerA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDs), address(ServerDN), address(DomainDN), address(fLastDcInDomain), fCommit).toUInt()

fun DsRemoveDsServerA(hDs: CValuesRef<*>?, ServerDN: CValuesRef<*>?, DomainDN: CValuesRef<*>?, fLastDcInDomain: CValuesRef<*>?, fCommit: Int): UInt = memScoped { DsRemoveDsServerA(hDs?.getPointer(this), ServerDN?.getPointer(this), DomainDN?.getPointer(this), fLastDcInDomain?.getPointer(this), fCommit) }

fun DsRemoveDsDomainW(hDs: CPointer<*>?, DomainDN: CPointer<*>?): UInt = proc(procs, 98, "NTDSAPI.dll", "DsRemoveDsDomainW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDs), address(DomainDN)).toUInt()

fun DsRemoveDsDomainW(hDs: CValuesRef<*>?, DomainDN: CValuesRef<*>?): UInt = memScoped { DsRemoveDsDomainW(hDs?.getPointer(this), DomainDN?.getPointer(this)) }

fun DsRemoveDsDomainA(hDs: CPointer<*>?, DomainDN: CPointer<*>?): UInt = proc(procs, 99, "NTDSAPI.dll", "DsRemoveDsDomainA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDs), address(DomainDN)).toUInt()

fun DsRemoveDsDomainA(hDs: CValuesRef<*>?, DomainDN: CValuesRef<*>?): UInt = memScoped { DsRemoveDsDomainA(hDs?.getPointer(this), DomainDN?.getPointer(this)) }

fun DsListSitesA(hDs: CPointer<*>?, ppSites: CPointer<*>?): UInt = proc(procs, 100, "NTDSAPI.dll", "DsListSitesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDs), address(ppSites)).toUInt()

fun DsListSitesA(hDs: CValuesRef<*>?, ppSites: CValuesRef<*>?): UInt = memScoped { DsListSitesA(hDs?.getPointer(this), ppSites?.getPointer(this)) }

fun DsListSitesW(hDs: CPointer<*>?, ppSites: CPointer<*>?): UInt = proc(procs, 101, "NTDSAPI.dll", "DsListSitesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDs), address(ppSites)).toUInt()

fun DsListSitesW(hDs: CValuesRef<*>?, ppSites: CValuesRef<*>?): UInt = memScoped { DsListSitesW(hDs?.getPointer(this), ppSites?.getPointer(this)) }

fun DsListServersInSiteA(hDs: CPointer<*>?, site: CPointer<*>?, ppServers: CPointer<*>?): UInt = proc(procs, 102, "NTDSAPI.dll", "DsListServersInSiteA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDs), address(site), address(ppServers)).toUInt()

fun DsListServersInSiteA(hDs: CValuesRef<*>?, site: CValuesRef<*>?, ppServers: CValuesRef<*>?): UInt = memScoped { DsListServersInSiteA(hDs?.getPointer(this), site?.getPointer(this), ppServers?.getPointer(this)) }

fun DsListServersInSiteW(hDs: CPointer<*>?, site: CPointer<*>?, ppServers: CPointer<*>?): UInt = proc(procs, 103, "NTDSAPI.dll", "DsListServersInSiteW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDs), address(site), address(ppServers)).toUInt()

fun DsListServersInSiteW(hDs: CValuesRef<*>?, site: CValuesRef<*>?, ppServers: CValuesRef<*>?): UInt = memScoped { DsListServersInSiteW(hDs?.getPointer(this), site?.getPointer(this), ppServers?.getPointer(this)) }

fun DsListDomainsInSiteA(hDs: CPointer<*>?, site: CPointer<*>?, ppDomains: CPointer<*>?): UInt = proc(procs, 104, "NTDSAPI.dll", "DsListDomainsInSiteA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDs), address(site), address(ppDomains)).toUInt()

fun DsListDomainsInSiteA(hDs: CValuesRef<*>?, site: CValuesRef<*>?, ppDomains: CValuesRef<*>?): UInt = memScoped { DsListDomainsInSiteA(hDs?.getPointer(this), site?.getPointer(this), ppDomains?.getPointer(this)) }

fun DsListDomainsInSiteW(hDs: CPointer<*>?, site: CPointer<*>?, ppDomains: CPointer<*>?): UInt = proc(procs, 105, "NTDSAPI.dll", "DsListDomainsInSiteW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDs), address(site), address(ppDomains)).toUInt()

fun DsListDomainsInSiteW(hDs: CValuesRef<*>?, site: CValuesRef<*>?, ppDomains: CValuesRef<*>?): UInt = memScoped { DsListDomainsInSiteW(hDs?.getPointer(this), site?.getPointer(this), ppDomains?.getPointer(this)) }

fun DsListServersForDomainInSiteA(hDs: CPointer<*>?, domain: CPointer<*>?, site: CPointer<*>?, ppServers: CPointer<*>?): UInt = proc(procs, 106, "NTDSAPI.dll", "DsListServersForDomainInSiteA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDs), address(domain), address(site), address(ppServers)).toUInt()

fun DsListServersForDomainInSiteA(hDs: CValuesRef<*>?, domain: CValuesRef<*>?, site: CValuesRef<*>?, ppServers: CValuesRef<*>?): UInt = memScoped { DsListServersForDomainInSiteA(hDs?.getPointer(this), domain?.getPointer(this), site?.getPointer(this), ppServers?.getPointer(this)) }

fun DsListServersForDomainInSiteW(hDs: CPointer<*>?, domain: CPointer<*>?, site: CPointer<*>?, ppServers: CPointer<*>?): UInt = proc(procs, 107, "NTDSAPI.dll", "DsListServersForDomainInSiteW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDs), address(domain), address(site), address(ppServers)).toUInt()

fun DsListServersForDomainInSiteW(hDs: CValuesRef<*>?, domain: CValuesRef<*>?, site: CValuesRef<*>?, ppServers: CValuesRef<*>?): UInt = memScoped { DsListServersForDomainInSiteW(hDs?.getPointer(this), domain?.getPointer(this), site?.getPointer(this), ppServers?.getPointer(this)) }

fun DsListInfoForServerA(hDs: CPointer<*>?, server: CPointer<*>?, ppInfo: CPointer<*>?): UInt = proc(procs, 108, "NTDSAPI.dll", "DsListInfoForServerA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDs), address(server), address(ppInfo)).toUInt()

fun DsListInfoForServerA(hDs: CValuesRef<*>?, server: CValuesRef<*>?, ppInfo: CValuesRef<*>?): UInt = memScoped { DsListInfoForServerA(hDs?.getPointer(this), server?.getPointer(this), ppInfo?.getPointer(this)) }

fun DsListInfoForServerW(hDs: CPointer<*>?, server: CPointer<*>?, ppInfo: CPointer<*>?): UInt = proc(procs, 109, "NTDSAPI.dll", "DsListInfoForServerW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDs), address(server), address(ppInfo)).toUInt()

fun DsListInfoForServerW(hDs: CValuesRef<*>?, server: CValuesRef<*>?, ppInfo: CValuesRef<*>?): UInt = memScoped { DsListInfoForServerW(hDs?.getPointer(this), server?.getPointer(this), ppInfo?.getPointer(this)) }

fun DsListRolesA(hDs: CPointer<*>?, ppRoles: CPointer<*>?): UInt = proc(procs, 110, "NTDSAPI.dll", "DsListRolesA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDs), address(ppRoles)).toUInt()

fun DsListRolesA(hDs: CValuesRef<*>?, ppRoles: CValuesRef<*>?): UInt = memScoped { DsListRolesA(hDs?.getPointer(this), ppRoles?.getPointer(this)) }

fun DsListRolesW(hDs: CPointer<*>?, ppRoles: CPointer<*>?): UInt = proc(procs, 111, "NTDSAPI.dll", "DsListRolesW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDs), address(ppRoles)).toUInt()

fun DsListRolesW(hDs: CValuesRef<*>?, ppRoles: CValuesRef<*>?): UInt = memScoped { DsListRolesW(hDs?.getPointer(this), ppRoles?.getPointer(this)) }

fun DsQuerySitesByCostW(hDS: CPointer<*>?, pwszFromSite: CPointer<*>?, rgwszToSites: CPointer<*>?, cToSites: UInt, dwFlags: UInt, prgSiteInfo: CPointer<*>?): UInt = proc(procs, 112, "NTDSAPI.dll", "DsQuerySitesByCostW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hDS), address(pwszFromSite), address(rgwszToSites), cToSites.toInt(), dwFlags.toInt(), address(prgSiteInfo)).toUInt()

fun DsQuerySitesByCostW(hDS: CValuesRef<*>?, pwszFromSite: CValuesRef<*>?, rgwszToSites: CValuesRef<*>?, cToSites: UInt, dwFlags: UInt, prgSiteInfo: CValuesRef<*>?): UInt = memScoped { DsQuerySitesByCostW(hDS?.getPointer(this), pwszFromSite?.getPointer(this), rgwszToSites?.getPointer(this), cToSites, dwFlags, prgSiteInfo?.getPointer(this)) }

fun DsQuerySitesByCostA(hDS: CPointer<*>?, pszFromSite: CPointer<*>?, rgszToSites: CPointer<*>?, cToSites: UInt, dwFlags: UInt, prgSiteInfo: CPointer<*>?): UInt = proc(procs, 113, "NTDSAPI.dll", "DsQuerySitesByCostA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hDS), address(pszFromSite), address(rgszToSites), cToSites.toInt(), dwFlags.toInt(), address(prgSiteInfo)).toUInt()

fun DsQuerySitesByCostA(hDS: CValuesRef<*>?, pszFromSite: CValuesRef<*>?, rgszToSites: CValuesRef<*>?, cToSites: UInt, dwFlags: UInt, prgSiteInfo: CValuesRef<*>?): UInt = memScoped { DsQuerySitesByCostA(hDS?.getPointer(this), pszFromSite?.getPointer(this), rgszToSites?.getPointer(this), cToSites, dwFlags, prgSiteInfo?.getPointer(this)) }

fun DsQuerySitesFree(rgSiteInfo: CPointer<*>?): Unit = proc(procs, 114, "NTDSAPI.dll", "DsQuerySitesFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(rgSiteInfo))

fun DsQuerySitesFree(rgSiteInfo: CValuesRef<*>?): Unit = memScoped { DsQuerySitesFree(rgSiteInfo?.getPointer(this)) }

fun DsMapSchemaGuidsA(hDs: CPointer<*>?, cGuids: UInt, rGuids: CPointer<*>?, ppGuidMap: CPointer<*>?): UInt = proc(procs, 115, "NTDSAPI.dll", "DsMapSchemaGuidsA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDs), cGuids.toInt(), address(rGuids), address(ppGuidMap)).toUInt()

fun DsMapSchemaGuidsA(hDs: CValuesRef<*>?, cGuids: UInt, rGuids: CValuesRef<*>?, ppGuidMap: CValuesRef<*>?): UInt = memScoped { DsMapSchemaGuidsA(hDs?.getPointer(this), cGuids, rGuids?.getPointer(this), ppGuidMap?.getPointer(this)) }

fun DsFreeSchemaGuidMapA(pGuidMap: CPointer<*>?): Unit = proc(procs, 116, "NTDSAPI.dll", "DsFreeSchemaGuidMapA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pGuidMap))

fun DsFreeSchemaGuidMapA(pGuidMap: CValuesRef<*>?): Unit = memScoped { DsFreeSchemaGuidMapA(pGuidMap?.getPointer(this)) }

fun DsMapSchemaGuidsW(hDs: CPointer<*>?, cGuids: UInt, rGuids: CPointer<*>?, ppGuidMap: CPointer<*>?): UInt = proc(procs, 117, "NTDSAPI.dll", "DsMapSchemaGuidsW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDs), cGuids.toInt(), address(rGuids), address(ppGuidMap)).toUInt()

fun DsMapSchemaGuidsW(hDs: CValuesRef<*>?, cGuids: UInt, rGuids: CValuesRef<*>?, ppGuidMap: CValuesRef<*>?): UInt = memScoped { DsMapSchemaGuidsW(hDs?.getPointer(this), cGuids, rGuids?.getPointer(this), ppGuidMap?.getPointer(this)) }

fun DsFreeSchemaGuidMapW(pGuidMap: CPointer<*>?): Unit = proc(procs, 118, "NTDSAPI.dll", "DsFreeSchemaGuidMapW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pGuidMap))

fun DsFreeSchemaGuidMapW(pGuidMap: CValuesRef<*>?): Unit = memScoped { DsFreeSchemaGuidMapW(pGuidMap?.getPointer(this)) }

fun DsGetDomainControllerInfoA(hDs: CPointer<*>?, DomainName: CPointer<*>?, InfoLevel: UInt, pcOut: CPointer<*>?, ppInfo: CPointer<*>?): UInt = proc(procs, 119, "NTDSAPI.dll", "DsGetDomainControllerInfoA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hDs), address(DomainName), InfoLevel.toInt(), address(pcOut), address(ppInfo)).toUInt()

fun DsGetDomainControllerInfoA(hDs: CValuesRef<*>?, DomainName: CValuesRef<*>?, InfoLevel: UInt, pcOut: CValuesRef<*>?, ppInfo: CValuesRef<*>?): UInt = memScoped { DsGetDomainControllerInfoA(hDs?.getPointer(this), DomainName?.getPointer(this), InfoLevel, pcOut?.getPointer(this), ppInfo?.getPointer(this)) }

fun DsGetDomainControllerInfoW(hDs: CPointer<*>?, DomainName: CPointer<*>?, InfoLevel: UInt, pcOut: CPointer<*>?, ppInfo: CPointer<*>?): UInt = proc(procs, 120, "NTDSAPI.dll", "DsGetDomainControllerInfoW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hDs), address(DomainName), InfoLevel.toInt(), address(pcOut), address(ppInfo)).toUInt()

fun DsGetDomainControllerInfoW(hDs: CValuesRef<*>?, DomainName: CValuesRef<*>?, InfoLevel: UInt, pcOut: CValuesRef<*>?, ppInfo: CValuesRef<*>?): UInt = memScoped { DsGetDomainControllerInfoW(hDs?.getPointer(this), DomainName?.getPointer(this), InfoLevel, pcOut?.getPointer(this), ppInfo?.getPointer(this)) }

fun DsFreeDomainControllerInfoA(InfoLevel: UInt, cInfo: UInt, pInfo: CPointer<*>?): Unit = proc(procs, 121, "NTDSAPI.dll", "DsFreeDomainControllerInfoA").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(InfoLevel.toInt(), cInfo.toInt(), address(pInfo))

fun DsFreeDomainControllerInfoA(InfoLevel: UInt, cInfo: UInt, pInfo: CValuesRef<*>?): Unit = memScoped { DsFreeDomainControllerInfoA(InfoLevel, cInfo, pInfo?.getPointer(this)) }

fun DsFreeDomainControllerInfoW(InfoLevel: UInt, cInfo: UInt, pInfo: CPointer<*>?): Unit = proc(procs, 122, "NTDSAPI.dll", "DsFreeDomainControllerInfoW").toCPointer<CFunction<(Int, Int, Long) -> Unit>>()!!(InfoLevel.toInt(), cInfo.toInt(), address(pInfo))

fun DsFreeDomainControllerInfoW(InfoLevel: UInt, cInfo: UInt, pInfo: CValuesRef<*>?): Unit = memScoped { DsFreeDomainControllerInfoW(InfoLevel, cInfo, pInfo?.getPointer(this)) }

fun DsReplicaConsistencyCheck(hDS: CPointer<*>?, TaskID: Int, dwFlags: UInt): UInt = proc(procs, 123, "NTDSAPI.dll", "DsReplicaConsistencyCheck").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hDS), TaskID, dwFlags.toInt()).toUInt()

fun DsReplicaConsistencyCheck(hDS: CValuesRef<*>?, TaskID: Int, dwFlags: UInt): UInt = memScoped { DsReplicaConsistencyCheck(hDS?.getPointer(this), TaskID, dwFlags) }

fun DsReplicaVerifyObjectsW(hDS: CPointer<*>?, NameContext: CPointer<*>?, pUuidDsaSrc: CPointer<*>?, ulOptions: UInt): UInt = proc(procs, 124, "NTDSAPI.dll", "DsReplicaVerifyObjectsW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(pUuidDsaSrc), ulOptions.toInt()).toUInt()

fun DsReplicaVerifyObjectsW(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, pUuidDsaSrc: CValuesRef<*>?, ulOptions: UInt): UInt = memScoped { DsReplicaVerifyObjectsW(hDS?.getPointer(this), NameContext?.getPointer(this), pUuidDsaSrc?.getPointer(this), ulOptions) }

fun DsReplicaVerifyObjectsA(hDS: CPointer<*>?, NameContext: CPointer<*>?, pUuidDsaSrc: CPointer<*>?, ulOptions: UInt): UInt = proc(procs, 125, "NTDSAPI.dll", "DsReplicaVerifyObjectsA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hDS), address(NameContext), address(pUuidDsaSrc), ulOptions.toInt()).toUInt()

fun DsReplicaVerifyObjectsA(hDS: CValuesRef<*>?, NameContext: CValuesRef<*>?, pUuidDsaSrc: CValuesRef<*>?, ulOptions: UInt): UInt = memScoped { DsReplicaVerifyObjectsA(hDS?.getPointer(this), NameContext?.getPointer(this), pUuidDsaSrc?.getPointer(this), ulOptions) }

fun DsReplicaGetInfoW(hDS: CPointer<*>?, InfoType: Int, pszObject: CPointer<*>?, puuidForSourceDsaObjGuid: CPointer<*>?, ppInfo: CPointer<*>?): UInt = proc(procs, 126, "NTDSAPI.dll", "DsReplicaGetInfoW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hDS), InfoType, address(pszObject), address(puuidForSourceDsaObjGuid), address(ppInfo)).toUInt()

fun DsReplicaGetInfoW(hDS: CValuesRef<*>?, InfoType: Int, pszObject: CValuesRef<*>?, puuidForSourceDsaObjGuid: CValuesRef<*>?, ppInfo: CValuesRef<*>?): UInt = memScoped { DsReplicaGetInfoW(hDS?.getPointer(this), InfoType, pszObject?.getPointer(this), puuidForSourceDsaObjGuid?.getPointer(this), ppInfo?.getPointer(this)) }

fun DsReplicaGetInfo2W(hDS: CPointer<*>?, InfoType: Int, pszObject: CPointer<*>?, puuidForSourceDsaObjGuid: CPointer<*>?, pszAttributeName: CPointer<*>?, pszValue: CPointer<*>?, dwFlags: UInt, dwEnumerationContext: UInt, ppInfo: CPointer<*>?): UInt = proc(procs, 127, "NTDSAPI.dll", "DsReplicaGetInfo2W").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hDS), InfoType, address(pszObject), address(puuidForSourceDsaObjGuid), address(pszAttributeName), address(pszValue), dwFlags.toInt(), dwEnumerationContext.toInt(), address(ppInfo)).toUInt()

fun DsReplicaGetInfo2W(hDS: CValuesRef<*>?, InfoType: Int, pszObject: CValuesRef<*>?, puuidForSourceDsaObjGuid: CValuesRef<*>?, pszAttributeName: CValuesRef<*>?, pszValue: CValuesRef<*>?, dwFlags: UInt, dwEnumerationContext: UInt, ppInfo: CValuesRef<*>?): UInt = memScoped { DsReplicaGetInfo2W(hDS?.getPointer(this), InfoType, pszObject?.getPointer(this), puuidForSourceDsaObjGuid?.getPointer(this), pszAttributeName?.getPointer(this), pszValue?.getPointer(this), dwFlags, dwEnumerationContext, ppInfo?.getPointer(this)) }

fun DsReplicaFreeInfo(InfoType: Int, pInfo: CPointer<*>?): Unit = proc(procs, 128, "NTDSAPI.dll", "DsReplicaFreeInfo").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(InfoType, address(pInfo))

fun DsReplicaFreeInfo(InfoType: Int, pInfo: CValuesRef<*>?): Unit = memScoped { DsReplicaFreeInfo(InfoType, pInfo?.getPointer(this)) }

fun DsAddSidHistoryW(hDS: CPointer<*>?, Flags: UInt, SrcDomain: CPointer<*>?, SrcPrincipal: CPointer<*>?, SrcDomainController: CPointer<*>?, SrcDomainCreds: CPointer<*>?, DstDomain: CPointer<*>?, DstPrincipal: CPointer<*>?): UInt = proc(procs, 129, "NTDSAPI.dll", "DsAddSidHistoryW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hDS), Flags.toInt(), address(SrcDomain), address(SrcPrincipal), address(SrcDomainController), address(SrcDomainCreds), address(DstDomain), address(DstPrincipal)).toUInt()

fun DsAddSidHistoryW(hDS: CValuesRef<*>?, Flags: UInt, SrcDomain: CValuesRef<*>?, SrcPrincipal: CValuesRef<*>?, SrcDomainController: CValuesRef<*>?, SrcDomainCreds: CValuesRef<*>?, DstDomain: CValuesRef<*>?, DstPrincipal: CValuesRef<*>?): UInt = memScoped { DsAddSidHistoryW(hDS?.getPointer(this), Flags, SrcDomain?.getPointer(this), SrcPrincipal?.getPointer(this), SrcDomainController?.getPointer(this), SrcDomainCreds?.getPointer(this), DstDomain?.getPointer(this), DstPrincipal?.getPointer(this)) }

fun DsAddSidHistoryA(hDS: CPointer<*>?, Flags: UInt, SrcDomain: CPointer<*>?, SrcPrincipal: CPointer<*>?, SrcDomainController: CPointer<*>?, SrcDomainCreds: CPointer<*>?, DstDomain: CPointer<*>?, DstPrincipal: CPointer<*>?): UInt = proc(procs, 130, "NTDSAPI.dll", "DsAddSidHistoryA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hDS), Flags.toInt(), address(SrcDomain), address(SrcPrincipal), address(SrcDomainController), address(SrcDomainCreds), address(DstDomain), address(DstPrincipal)).toUInt()

fun DsAddSidHistoryA(hDS: CValuesRef<*>?, Flags: UInt, SrcDomain: CValuesRef<*>?, SrcPrincipal: CValuesRef<*>?, SrcDomainController: CValuesRef<*>?, SrcDomainCreds: CValuesRef<*>?, DstDomain: CValuesRef<*>?, DstPrincipal: CValuesRef<*>?): UInt = memScoped { DsAddSidHistoryA(hDS?.getPointer(this), Flags, SrcDomain?.getPointer(this), SrcPrincipal?.getPointer(this), SrcDomainController?.getPointer(this), SrcDomainCreds?.getPointer(this), DstDomain?.getPointer(this), DstPrincipal?.getPointer(this)) }

fun DsInheritSecurityIdentityW(hDS: CPointer<*>?, Flags: UInt, SrcPrincipal: CPointer<*>?, DstPrincipal: CPointer<*>?): UInt = proc(procs, 131, "NTDSAPI.dll", "DsInheritSecurityIdentityW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDS), Flags.toInt(), address(SrcPrincipal), address(DstPrincipal)).toUInt()

fun DsInheritSecurityIdentityW(hDS: CValuesRef<*>?, Flags: UInt, SrcPrincipal: CValuesRef<*>?, DstPrincipal: CValuesRef<*>?): UInt = memScoped { DsInheritSecurityIdentityW(hDS?.getPointer(this), Flags, SrcPrincipal?.getPointer(this), DstPrincipal?.getPointer(this)) }

fun DsInheritSecurityIdentityA(hDS: CPointer<*>?, Flags: UInt, SrcPrincipal: CPointer<*>?, DstPrincipal: CPointer<*>?): UInt = proc(procs, 132, "NTDSAPI.dll", "DsInheritSecurityIdentityA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDS), Flags.toInt(), address(SrcPrincipal), address(DstPrincipal)).toUInt()

fun DsInheritSecurityIdentityA(hDS: CValuesRef<*>?, Flags: UInt, SrcPrincipal: CValuesRef<*>?, DstPrincipal: CValuesRef<*>?): UInt = memScoped { DsInheritSecurityIdentityA(hDS?.getPointer(this), Flags, SrcPrincipal?.getPointer(this), DstPrincipal?.getPointer(this)) }

fun DsRoleGetPrimaryDomainInformation(lpServer: CPointer<*>?, InfoLevel: Int, Buffer: CPointer<*>?): UInt = proc(procs, 133, "NETAPI32.dll", "DsRoleGetPrimaryDomainInformation").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpServer), InfoLevel, address(Buffer)).toUInt()

fun DsRoleGetPrimaryDomainInformation(lpServer: CValuesRef<*>?, InfoLevel: Int, Buffer: CValuesRef<*>?): UInt = memScoped { DsRoleGetPrimaryDomainInformation(lpServer?.getPointer(this), InfoLevel, Buffer?.getPointer(this)) }

fun DsRoleFreeMemory(Buffer: CPointer<*>?): Unit = proc(procs, 134, "NETAPI32.dll", "DsRoleFreeMemory").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Buffer))

fun DsRoleFreeMemory(Buffer: CValuesRef<*>?): Unit = memScoped { DsRoleFreeMemory(Buffer?.getPointer(this)) }

fun DsGetDcNameA(ComputerName: CPointer<*>?, DomainName: CPointer<*>?, DomainGuid: CPointer<*>?, SiteName: CPointer<*>?, Flags: UInt, DomainControllerInfo: CPointer<*>?): UInt = proc(procs, 135, "NETAPI32.dll", "DsGetDcNameA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ComputerName), address(DomainName), address(DomainGuid), address(SiteName), Flags.toInt(), address(DomainControllerInfo)).toUInt()

fun DsGetDcNameA(ComputerName: CValuesRef<*>?, DomainName: CValuesRef<*>?, DomainGuid: CValuesRef<*>?, SiteName: CValuesRef<*>?, Flags: UInt, DomainControllerInfo: CValuesRef<*>?): UInt = memScoped { DsGetDcNameA(ComputerName?.getPointer(this), DomainName?.getPointer(this), DomainGuid?.getPointer(this), SiteName?.getPointer(this), Flags, DomainControllerInfo?.getPointer(this)) }

fun DsGetDcNameW(ComputerName: CPointer<*>?, DomainName: CPointer<*>?, DomainGuid: CPointer<*>?, SiteName: CPointer<*>?, Flags: UInt, DomainControllerInfo: CPointer<*>?): UInt = proc(procs, 136, "NETAPI32.dll", "DsGetDcNameW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ComputerName), address(DomainName), address(DomainGuid), address(SiteName), Flags.toInt(), address(DomainControllerInfo)).toUInt()

fun DsGetDcNameW(ComputerName: CValuesRef<*>?, DomainName: CValuesRef<*>?, DomainGuid: CValuesRef<*>?, SiteName: CValuesRef<*>?, Flags: UInt, DomainControllerInfo: CValuesRef<*>?): UInt = memScoped { DsGetDcNameW(ComputerName?.getPointer(this), DomainName?.getPointer(this), DomainGuid?.getPointer(this), SiteName?.getPointer(this), Flags, DomainControllerInfo?.getPointer(this)) }

fun DsGetSiteNameA(ComputerName: CPointer<*>?, SiteName: CPointer<*>?): UInt = proc(procs, 137, "NETAPI32.dll", "DsGetSiteNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ComputerName), address(SiteName)).toUInt()

fun DsGetSiteNameA(ComputerName: CValuesRef<*>?, SiteName: CValuesRef<*>?): UInt = memScoped { DsGetSiteNameA(ComputerName?.getPointer(this), SiteName?.getPointer(this)) }

fun DsGetSiteNameW(ComputerName: CPointer<*>?, SiteName: CPointer<*>?): UInt = proc(procs, 138, "NETAPI32.dll", "DsGetSiteNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ComputerName), address(SiteName)).toUInt()

fun DsGetSiteNameW(ComputerName: CValuesRef<*>?, SiteName: CValuesRef<*>?): UInt = memScoped { DsGetSiteNameW(ComputerName?.getPointer(this), SiteName?.getPointer(this)) }

fun DsValidateSubnetNameW(SubnetName: CPointer<*>?): UInt = proc(procs, 139, "NETAPI32.dll", "DsValidateSubnetNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(SubnetName)).toUInt()

fun DsValidateSubnetNameW(SubnetName: CValuesRef<*>?): UInt = memScoped { DsValidateSubnetNameW(SubnetName?.getPointer(this)) }

fun DsValidateSubnetNameA(SubnetName: CPointer<*>?): UInt = proc(procs, 140, "NETAPI32.dll", "DsValidateSubnetNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(SubnetName)).toUInt()

fun DsValidateSubnetNameA(SubnetName: CValuesRef<*>?): UInt = memScoped { DsValidateSubnetNameA(SubnetName?.getPointer(this)) }

fun DsAddressToSiteNamesW(ComputerName: CPointer<*>?, EntryCount: UInt, SocketAddresses: CPointer<*>?, SiteNames: CPointer<*>?): UInt = proc(procs, 141, "NETAPI32.dll", "DsAddressToSiteNamesW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ComputerName), EntryCount.toInt(), address(SocketAddresses), address(SiteNames)).toUInt()

fun DsAddressToSiteNamesW(ComputerName: CValuesRef<*>?, EntryCount: UInt, SocketAddresses: CValuesRef<*>?, SiteNames: CValuesRef<*>?): UInt = memScoped { DsAddressToSiteNamesW(ComputerName?.getPointer(this), EntryCount, SocketAddresses?.getPointer(this), SiteNames?.getPointer(this)) }

fun DsAddressToSiteNamesA(ComputerName: CPointer<*>?, EntryCount: UInt, SocketAddresses: CPointer<*>?, SiteNames: CPointer<*>?): UInt = proc(procs, 142, "NETAPI32.dll", "DsAddressToSiteNamesA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ComputerName), EntryCount.toInt(), address(SocketAddresses), address(SiteNames)).toUInt()

fun DsAddressToSiteNamesA(ComputerName: CValuesRef<*>?, EntryCount: UInt, SocketAddresses: CValuesRef<*>?, SiteNames: CValuesRef<*>?): UInt = memScoped { DsAddressToSiteNamesA(ComputerName?.getPointer(this), EntryCount, SocketAddresses?.getPointer(this), SiteNames?.getPointer(this)) }

fun DsAddressToSiteNamesExW(ComputerName: CPointer<*>?, EntryCount: UInt, SocketAddresses: CPointer<*>?, SiteNames: CPointer<*>?, SubnetNames: CPointer<*>?): UInt = proc(procs, 143, "NETAPI32.dll", "DsAddressToSiteNamesExW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(ComputerName), EntryCount.toInt(), address(SocketAddresses), address(SiteNames), address(SubnetNames)).toUInt()

fun DsAddressToSiteNamesExW(ComputerName: CValuesRef<*>?, EntryCount: UInt, SocketAddresses: CValuesRef<*>?, SiteNames: CValuesRef<*>?, SubnetNames: CValuesRef<*>?): UInt = memScoped { DsAddressToSiteNamesExW(ComputerName?.getPointer(this), EntryCount, SocketAddresses?.getPointer(this), SiteNames?.getPointer(this), SubnetNames?.getPointer(this)) }

fun DsAddressToSiteNamesExA(ComputerName: CPointer<*>?, EntryCount: UInt, SocketAddresses: CPointer<*>?, SiteNames: CPointer<*>?, SubnetNames: CPointer<*>?): UInt = proc(procs, 144, "NETAPI32.dll", "DsAddressToSiteNamesExA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(ComputerName), EntryCount.toInt(), address(SocketAddresses), address(SiteNames), address(SubnetNames)).toUInt()

fun DsAddressToSiteNamesExA(ComputerName: CValuesRef<*>?, EntryCount: UInt, SocketAddresses: CValuesRef<*>?, SiteNames: CValuesRef<*>?, SubnetNames: CValuesRef<*>?): UInt = memScoped { DsAddressToSiteNamesExA(ComputerName?.getPointer(this), EntryCount, SocketAddresses?.getPointer(this), SiteNames?.getPointer(this), SubnetNames?.getPointer(this)) }

fun DsEnumerateDomainTrustsW(ServerName: CPointer<*>?, Flags: UInt, Domains: CPointer<*>?, DomainCount: CPointer<*>?): UInt = proc(procs, 145, "NETAPI32.dll", "DsEnumerateDomainTrustsW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerName), Flags.toInt(), address(Domains), address(DomainCount)).toUInt()

fun DsEnumerateDomainTrustsW(ServerName: CValuesRef<*>?, Flags: UInt, Domains: CValuesRef<*>?, DomainCount: CValuesRef<*>?): UInt = memScoped { DsEnumerateDomainTrustsW(ServerName?.getPointer(this), Flags, Domains?.getPointer(this), DomainCount?.getPointer(this)) }

fun DsEnumerateDomainTrustsA(ServerName: CPointer<*>?, Flags: UInt, Domains: CPointer<*>?, DomainCount: CPointer<*>?): UInt = proc(procs, 146, "NETAPI32.dll", "DsEnumerateDomainTrustsA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ServerName), Flags.toInt(), address(Domains), address(DomainCount)).toUInt()

fun DsEnumerateDomainTrustsA(ServerName: CValuesRef<*>?, Flags: UInt, Domains: CValuesRef<*>?, DomainCount: CValuesRef<*>?): UInt = memScoped { DsEnumerateDomainTrustsA(ServerName?.getPointer(this), Flags, Domains?.getPointer(this), DomainCount?.getPointer(this)) }

fun DsGetForestTrustInformationW(ServerName: CPointer<*>?, TrustedDomainName: CPointer<*>?, Flags: UInt, ForestTrustInfo: CPointer<*>?): UInt = proc(procs, 147, "NETAPI32.dll", "DsGetForestTrustInformationW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ServerName), address(TrustedDomainName), Flags.toInt(), address(ForestTrustInfo)).toUInt()

fun DsGetForestTrustInformationW(ServerName: CValuesRef<*>?, TrustedDomainName: CValuesRef<*>?, Flags: UInt, ForestTrustInfo: CValuesRef<*>?): UInt = memScoped { DsGetForestTrustInformationW(ServerName?.getPointer(this), TrustedDomainName?.getPointer(this), Flags, ForestTrustInfo?.getPointer(this)) }

fun DsMergeForestTrustInformationW(DomainName: CPointer<*>?, NewForestTrustInfo: CPointer<*>?, OldForestTrustInfo: CPointer<*>?, MergedForestTrustInfo: CPointer<*>?): UInt = proc(procs, 148, "NETAPI32.dll", "DsMergeForestTrustInformationW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(DomainName), address(NewForestTrustInfo), address(OldForestTrustInfo), address(MergedForestTrustInfo)).toUInt()

fun DsMergeForestTrustInformationW(DomainName: CValuesRef<*>?, NewForestTrustInfo: CValuesRef<*>?, OldForestTrustInfo: CValuesRef<*>?, MergedForestTrustInfo: CValuesRef<*>?): UInt = memScoped { DsMergeForestTrustInformationW(DomainName?.getPointer(this), NewForestTrustInfo?.getPointer(this), OldForestTrustInfo?.getPointer(this), MergedForestTrustInfo?.getPointer(this)) }

fun DsGetDcSiteCoverageW(ServerName: CPointer<*>?, EntryCount: CPointer<*>?, SiteNames: CPointer<*>?): UInt = proc(procs, 149, "NETAPI32.dll", "DsGetDcSiteCoverageW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerName), address(EntryCount), address(SiteNames)).toUInt()

fun DsGetDcSiteCoverageW(ServerName: CValuesRef<*>?, EntryCount: CValuesRef<*>?, SiteNames: CValuesRef<*>?): UInt = memScoped { DsGetDcSiteCoverageW(ServerName?.getPointer(this), EntryCount?.getPointer(this), SiteNames?.getPointer(this)) }

fun DsGetDcSiteCoverageA(ServerName: CPointer<*>?, EntryCount: CPointer<*>?, SiteNames: CPointer<*>?): UInt = proc(procs, 150, "NETAPI32.dll", "DsGetDcSiteCoverageA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ServerName), address(EntryCount), address(SiteNames)).toUInt()

fun DsGetDcSiteCoverageA(ServerName: CValuesRef<*>?, EntryCount: CValuesRef<*>?, SiteNames: CValuesRef<*>?): UInt = memScoped { DsGetDcSiteCoverageA(ServerName?.getPointer(this), EntryCount?.getPointer(this), SiteNames?.getPointer(this)) }

fun DsDeregisterDnsHostRecordsW(ServerName: CPointer<*>?, DnsDomainName: CPointer<*>?, DomainGuid: CPointer<*>?, DsaGuid: CPointer<*>?, DnsHostName: CPointer<*>?): UInt = proc(procs, 151, "NETAPI32.dll", "DsDeregisterDnsHostRecordsW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ServerName), address(DnsDomainName), address(DomainGuid), address(DsaGuid), address(DnsHostName)).toUInt()

fun DsDeregisterDnsHostRecordsW(ServerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, DomainGuid: CValuesRef<*>?, DsaGuid: CValuesRef<*>?, DnsHostName: CValuesRef<*>?): UInt = memScoped { DsDeregisterDnsHostRecordsW(ServerName?.getPointer(this), DnsDomainName?.getPointer(this), DomainGuid?.getPointer(this), DsaGuid?.getPointer(this), DnsHostName?.getPointer(this)) }

fun DsDeregisterDnsHostRecordsA(ServerName: CPointer<*>?, DnsDomainName: CPointer<*>?, DomainGuid: CPointer<*>?, DsaGuid: CPointer<*>?, DnsHostName: CPointer<*>?): UInt = proc(procs, 152, "NETAPI32.dll", "DsDeregisterDnsHostRecordsA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ServerName), address(DnsDomainName), address(DomainGuid), address(DsaGuid), address(DnsHostName)).toUInt()

fun DsDeregisterDnsHostRecordsA(ServerName: CValuesRef<*>?, DnsDomainName: CValuesRef<*>?, DomainGuid: CValuesRef<*>?, DsaGuid: CValuesRef<*>?, DnsHostName: CValuesRef<*>?): UInt = memScoped { DsDeregisterDnsHostRecordsA(ServerName?.getPointer(this), DnsDomainName?.getPointer(this), DomainGuid?.getPointer(this), DsaGuid?.getPointer(this), DnsHostName?.getPointer(this)) }

fun DsGetDcOpenW(DnsName: CPointer<*>?, OptionFlags: UInt, SiteName: CPointer<*>?, DomainGuid: CPointer<*>?, DnsForestName: CPointer<*>?, DcFlags: UInt, RetGetDcContext: CPointer<*>?): UInt = proc(procs, 153, "NETAPI32.dll", "DsGetDcOpenW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(DnsName), OptionFlags.toInt(), address(SiteName), address(DomainGuid), address(DnsForestName), DcFlags.toInt(), address(RetGetDcContext)).toUInt()

fun DsGetDcOpenW(DnsName: CValuesRef<*>?, OptionFlags: UInt, SiteName: CValuesRef<*>?, DomainGuid: CValuesRef<*>?, DnsForestName: CValuesRef<*>?, DcFlags: UInt, RetGetDcContext: CValuesRef<*>?): UInt = memScoped { DsGetDcOpenW(DnsName?.getPointer(this), OptionFlags, SiteName?.getPointer(this), DomainGuid?.getPointer(this), DnsForestName?.getPointer(this), DcFlags, RetGetDcContext?.getPointer(this)) }

fun DsGetDcOpenA(DnsName: CPointer<*>?, OptionFlags: UInt, SiteName: CPointer<*>?, DomainGuid: CPointer<*>?, DnsForestName: CPointer<*>?, DcFlags: UInt, RetGetDcContext: CPointer<*>?): UInt = proc(procs, 154, "NETAPI32.dll", "DsGetDcOpenA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(DnsName), OptionFlags.toInt(), address(SiteName), address(DomainGuid), address(DnsForestName), DcFlags.toInt(), address(RetGetDcContext)).toUInt()

fun DsGetDcOpenA(DnsName: CValuesRef<*>?, OptionFlags: UInt, SiteName: CValuesRef<*>?, DomainGuid: CValuesRef<*>?, DnsForestName: CValuesRef<*>?, DcFlags: UInt, RetGetDcContext: CValuesRef<*>?): UInt = memScoped { DsGetDcOpenA(DnsName?.getPointer(this), OptionFlags, SiteName?.getPointer(this), DomainGuid?.getPointer(this), DnsForestName?.getPointer(this), DcFlags, RetGetDcContext?.getPointer(this)) }

fun DsGetDcNextW(GetDcContextHandle: CPointer<*>?, SockAddressCount: CPointer<*>?, SockAddresses: CPointer<*>?, DnsHostName: CPointer<*>?): UInt = proc(procs, 155, "NETAPI32.dll", "DsGetDcNextW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(GetDcContextHandle), address(SockAddressCount), address(SockAddresses), address(DnsHostName)).toUInt()

fun DsGetDcNextW(GetDcContextHandle: CValuesRef<*>?, SockAddressCount: CValuesRef<*>?, SockAddresses: CValuesRef<*>?, DnsHostName: CValuesRef<*>?): UInt = memScoped { DsGetDcNextW(GetDcContextHandle?.getPointer(this), SockAddressCount?.getPointer(this), SockAddresses?.getPointer(this), DnsHostName?.getPointer(this)) }

fun DsGetDcNextA(GetDcContextHandle: CPointer<*>?, SockAddressCount: CPointer<*>?, SockAddresses: CPointer<*>?, DnsHostName: CPointer<*>?): UInt = proc(procs, 156, "NETAPI32.dll", "DsGetDcNextA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(GetDcContextHandle), address(SockAddressCount), address(SockAddresses), address(DnsHostName)).toUInt()

fun DsGetDcNextA(GetDcContextHandle: CValuesRef<*>?, SockAddressCount: CValuesRef<*>?, SockAddresses: CValuesRef<*>?, DnsHostName: CValuesRef<*>?): UInt = memScoped { DsGetDcNextA(GetDcContextHandle?.getPointer(this), SockAddressCount?.getPointer(this), SockAddresses?.getPointer(this), DnsHostName?.getPointer(this)) }

fun DsGetDcCloseW(GetDcContextHandle: CPointer<*>?): Unit = proc(procs, 157, "NETAPI32.dll", "DsGetDcCloseW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(GetDcContextHandle))

fun DsGetDcCloseW(GetDcContextHandle: CValuesRef<*>?): Unit = memScoped { DsGetDcCloseW(GetDcContextHandle?.getPointer(this)) }

val BackLink: CValue<GUID> get() = guidOf(0xfcbf906fu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

class CQFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val clsid: GUID get() = memberAt(8L)
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CQPAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pPageProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var idPageName: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var idPageTemplate: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var pDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

val CaseIgnoreList: CValue<GUID> get() = guidOf(0x15f88a55u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

val DNWithBinary: CValue<GUID> get() = guidOf(0x7e99c0a3u, 0xf935u, 0x11d2u, 0xba9600c04fb6d0d1uL)

val DNWithString: CValue<GUID> get() = guidOf(0x334857ccu, 0xf934u, 0x11d2u, 0xba9600c04fb6d0d1uL)

class DOMAINDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszNCName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszTrustParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszObjectClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fDownLevel: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var pdChildList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pdNextSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DOMAIN_CONTROLLER_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var DomainControllerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DomainControllerAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DomainControllerAddressType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val DomainGuid: GUID get() = memberAt(20L)
    var DomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DnsForestName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var DcSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ClientSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DOMAIN_CONTROLLER_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var DomainControllerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DomainControllerAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DomainControllerAddressType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val DomainGuid: GUID get() = memberAt(20L)
    var DomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DnsForestName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var DcSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ClientSiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DOMAIN_TREE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dsSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val aDomains: CPointer<DOMAINDESC> get() = arrayMemberAt(8L)
}

class DSA_NEWOBJ_DISPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hObjClassIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszWizTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszContDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DSBITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(368, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszADsPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwStateMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val szDisplayName: CPointer<ByteVar> get() = arrayMemberAt(36L)
    val szIconLocation: CPointer<ByteVar> get() = arrayMemberAt(100L)
    var iIconResID: Int
        get() = memberAt<IntVar>(360L).value
        set(value) {
            memberAt<IntVar>(360L).value = value
        }
}

class DSBITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(688, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszADsPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwStateMask: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val szDisplayName: CPointer<UShortVar> get() = arrayMemberAt(36L)
    val szIconLocation: CPointer<UShortVar> get() = arrayMemberAt(164L)
    var iIconResID: Int
        get() = memberAt<IntVar>(684L).value
        set(value) {
            memberAt<IntVar>(684L).value = value
        }
}

class DSBROWSEINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cchPath: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var dwReturnFormat: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pszObjectClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var cchObjectClass: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
}

class DSBROWSEINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cchPath: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var dwReturnFormat: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pszObjectClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var cchObjectClass: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
}

class DSCLASSCREATIONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val clsidWizardDialog: GUID get() = memberAt(4L)
    val clsidWizardPrimaryPage: GUID get() = memberAt(20L)
    var cWizardExtensions: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val aWizardExtensions: CPointer<GUID> get() = arrayMemberAt(40L)
}

class DSCOLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fmt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var idsName: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var offsetProperty: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DSDISPLAYSPECOPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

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
    var offsetAttribPrefix: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var offsetUserName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var offsetPassword: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var offsetServer: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var offsetServerConfigPath: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DSOBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProviderFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var offsetName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var offsetClass: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DSOBJECTNAMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val clsidNamespace: GUID get() = memberAt(0L)
    var cItems: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val aObjects: CPointer<DSOBJECT> get() = arrayMemberAt(20L)
}

class DSOP_FILTER_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Uplevel: DSOP_UPLEVEL_FILTER_FLAGS get() = memberAt(0L)
    var flDownlevel: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DSOP_INIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwzTargetComputer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cDsScopeInfos: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var aDsScopeInfos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var flOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cAttributesToFetch: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var apwzAttributeNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DSOP_SCOPE_INIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var flScope: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val FilterFlags: DSOP_FILTER_FLAGS get() = memberAt(12L)
    var pwzDcName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwzADsPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class DSOP_UPLEVEL_FILTER_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var flBothModes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flMixedModeOnly: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var flNativeModeOnly: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DSPROPERTYPAGEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var offsetString: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class DSQUERYCLASSLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cClasses: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val offsetClass: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class DSQUERYINITPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pDefaultScope: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDefaultSaveLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pServer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DSQUERYPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var offsetQuery: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iColumns: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val aColumns: CPointer<DSCOLUMN> get() = arrayMemberAt(28L)
}

typealias DSROLE_MACHINE_ROLE = Int

const val DsRole_RoleStandaloneWorkstation: Int = 0

const val DsRole_RoleMemberWorkstation: Int = 1

const val DsRole_RoleStandaloneServer: Int = 2

const val DsRole_RoleMemberServer: Int = 3

const val DsRole_RoleBackupDomainController: Int = 4

const val DsRole_RolePrimaryDomainController: Int = 5

typealias DSROLE_OPERATION_STATE = Int

const val DsRoleOperationIdle: Int = 0

const val DsRoleOperationActive: Int = 1

const val DsRoleOperationNeedReboot: Int = 2

class DSROLE_OPERATION_STATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var OperationState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class DSROLE_PRIMARY_DOMAIN_INFO_BASIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var MachineRole: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DomainNameFlat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DomainNameDns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DomainForestName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val DomainGuid: GUID get() = memberAt(32L)
}

typealias DSROLE_PRIMARY_DOMAIN_INFO_LEVEL = Int

const val DsRolePrimaryDomainInfoBasic: Int = 1

const val DsRoleUpgradeStatus: Int = 2

const val DsRoleOperationState: Int = 3

typealias DSROLE_SERVER_STATE = Int

const val DsRoleServerUnknown: Int = 0

const val DsRoleServerPrimary: Int = 1

const val DsRoleServerBackup: Int = 2

class DSROLE_UPGRADE_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var OperationState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PreviousServerState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class DS_DOMAIN_CONTROLLER_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ComputerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var fIsPdc: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var fDsEnabled: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

class DS_DOMAIN_CONTROLLER_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var NetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ComputerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ServerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var fIsPdc: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var fDsEnabled: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

class DS_DOMAIN_CONTROLLER_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var NetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SiteObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ComputerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ServerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NtdsDsaObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fIsPdc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var fDsEnabled: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var fIsGc: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    val SiteObjectGuid: GUID get() = memberAt(68L)
    val ComputerObjectGuid: GUID get() = memberAt(84L)
    val ServerObjectGuid: GUID get() = memberAt(100L)
    val NtdsDsaObjectGuid: GUID get() = memberAt(116L)
}

class DS_DOMAIN_CONTROLLER_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var NetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SiteObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ComputerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ServerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NtdsDsaObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fIsPdc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var fDsEnabled: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var fIsGc: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    val SiteObjectGuid: GUID get() = memberAt(68L)
    val ComputerObjectGuid: GUID get() = memberAt(84L)
    val ServerObjectGuid: GUID get() = memberAt(100L)
    val NtdsDsaObjectGuid: GUID get() = memberAt(116L)
}

class DS_DOMAIN_CONTROLLER_INFO_3A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var NetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SiteObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ComputerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ServerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NtdsDsaObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fIsPdc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var fDsEnabled: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var fIsGc: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var fIsRodc: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    val SiteObjectGuid: GUID get() = memberAt(72L)
    val ComputerObjectGuid: GUID get() = memberAt(88L)
    val ServerObjectGuid: GUID get() = memberAt(104L)
    val NtdsDsaObjectGuid: GUID get() = memberAt(120L)
}

class DS_DOMAIN_CONTROLLER_INFO_3W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var NetbiosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsHostName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SiteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SiteObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ComputerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ServerObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NtdsDsaObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var fIsPdc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var fDsEnabled: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var fIsGc: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var fIsRodc: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    val SiteObjectGuid: GUID get() = memberAt(72L)
    val ComputerObjectGuid: GUID get() = memberAt(88L)
    val ServerObjectGuid: GUID get() = memberAt(104L)
    val NtdsDsaObjectGuid: GUID get() = memberAt(120L)
}

class DS_DOMAIN_TRUSTSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var NetbiosDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ParentIndex: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TrustType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var TrustAttributes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DomainSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val DomainGuid: GUID get() = memberAt(40L)
}

class DS_DOMAIN_TRUSTSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var NetbiosDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DnsDomainName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ParentIndex: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TrustType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var TrustAttributes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DomainSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val DomainGuid: GUID get() = memberAt(40L)
}

typealias DS_KCC_TASKID = Int

const val DS_KCC_TASKID_UPDATE_TOPOLOGY: Int = 0

typealias DS_MANGLE_FOR = Int

const val DS_MANGLE_UNKNOWN: Int = 0

const val DS_MANGLE_OBJECT_RDN_FOR_DELETION: Int = 1

const val DS_MANGLE_OBJECT_RDN_FOR_NAME_CONFLICT: Int = 2

typealias DS_NAME_ERROR = Int

const val DS_NAME_NO_ERROR: Int = 0

const val DS_NAME_ERROR_RESOLVING: Int = 1

const val DS_NAME_ERROR_NOT_FOUND: Int = 2

const val DS_NAME_ERROR_NOT_UNIQUE: Int = 3

const val DS_NAME_ERROR_NO_MAPPING: Int = 4

const val DS_NAME_ERROR_DOMAIN_ONLY: Int = 5

const val DS_NAME_ERROR_NO_SYNTACTICAL_MAPPING: Int = 6

const val DS_NAME_ERROR_TRUST_REFERRAL: Int = 7

typealias DS_NAME_FLAGS = Int

const val DS_NAME_NO_FLAGS: Int = 0

const val DS_NAME_FLAG_SYNTACTICAL_ONLY: Int = 1

const val DS_NAME_FLAG_EVAL_AT_DC: Int = 2

const val DS_NAME_FLAG_GCVERIFY: Int = 4

const val DS_NAME_FLAG_TRUST_REFERRAL: Int = 8

typealias DS_NAME_FORMAT = Int

const val DS_UNKNOWN_NAME: Int = 0

const val DS_FQDN_1779_NAME: Int = 1

const val DS_NT4_ACCOUNT_NAME: Int = 2

const val DS_DISPLAY_NAME: Int = 3

const val DS_UNIQUE_ID_NAME: Int = 6

const val DS_CANONICAL_NAME: Int = 7

const val DS_USER_PRINCIPAL_NAME: Int = 8

const val DS_CANONICAL_NAME_EX: Int = 9

const val DS_SERVICE_PRINCIPAL_NAME: Int = 10

const val DS_SID_OR_SID_HISTORY_NAME: Int = 11

const val DS_DNS_DOMAIN_NAME: Int = 12

class DS_NAME_RESULTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DS_NAME_RESULTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DS_NAME_RESULT_ITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var status: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DS_NAME_RESULT_ITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var status: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DS_REPL_ATTR_META_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pszAttributeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(12L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(20L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class DS_REPL_ATTR_META_DATA_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var pszAttributeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(12L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(20L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pszLastOriginatingDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DS_REPL_ATTR_META_DATA_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var oszAttributeName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(8L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(16L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var oszLastOriginatingDsaDN: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class DS_REPL_ATTR_VALUE_META_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEnumerationContext: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgMetaData: CPointer<DS_REPL_VALUE_META_DATA> get() = arrayMemberAt(8L)
}

class DS_REPL_ATTR_VALUE_META_DATA_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEnumerationContext: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgMetaData: CPointer<DS_REPL_VALUE_META_DATA_2> get() = arrayMemberAt(8L)
}

class DS_REPL_ATTR_VALUE_META_DATA_EXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var cNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEnumerationContext: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgMetaData: CPointer<DS_REPL_VALUE_META_DATA_EXT> get() = arrayMemberAt(8L)
}

class DS_REPL_CURSOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val uuidSourceDsaInvocationID: GUID get() = memberAt(0L)
    var usnAttributeFilter: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class DS_REPL_CURSORS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cNumCursors: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgCursor: CPointer<DS_REPL_CURSOR> get() = arrayMemberAt(8L)
}

class DS_REPL_CURSORS_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cNumCursors: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEnumerationContext: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgCursor: CPointer<DS_REPL_CURSOR_2> get() = arrayMemberAt(8L)
}

class DS_REPL_CURSORS_3W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cNumCursors: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwEnumerationContext: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgCursor: CPointer<DS_REPL_CURSOR_3W> get() = arrayMemberAt(8L)
}

class DS_REPL_CURSOR_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val uuidSourceDsaInvocationID: GUID get() = memberAt(0L)
    var usnAttributeFilter: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val ftimeLastSyncSuccess: platform.windows.FILETIME get() = memberAt(24L)
}

class DS_REPL_CURSOR_3W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val uuidSourceDsaInvocationID: GUID get() = memberAt(0L)
    var usnAttributeFilter: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val ftimeLastSyncSuccess: platform.windows.FILETIME get() = memberAt(24L)
    var pszSourceDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DS_REPL_CURSOR_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val uuidSourceDsaInvocationID: GUID get() = memberAt(0L)
    var usnAttributeFilter: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val ftimeLastSyncSuccess: platform.windows.FILETIME get() = memberAt(24L)
    var oszSourceDsaDN: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias DS_REPL_INFO_TYPE = Int

const val DS_REPL_INFO_NEIGHBORS: Int = 0

const val DS_REPL_INFO_CURSORS_FOR_NC: Int = 1

const val DS_REPL_INFO_METADATA_FOR_OBJ: Int = 2

const val DS_REPL_INFO_KCC_DSA_CONNECT_FAILURES: Int = 3

const val DS_REPL_INFO_KCC_DSA_LINK_FAILURES: Int = 4

const val DS_REPL_INFO_PENDING_OPS: Int = 5

const val DS_REPL_INFO_METADATA_FOR_ATTR_VALUE: Int = 6

const val DS_REPL_INFO_CURSORS_2_FOR_NC: Int = 7

const val DS_REPL_INFO_CURSORS_3_FOR_NC: Int = 8

const val DS_REPL_INFO_METADATA_2_FOR_OBJ: Int = 9

const val DS_REPL_INFO_METADATA_2_FOR_ATTR_VALUE: Int = 10

const val DS_REPL_INFO_METADATA_EXT_FOR_ATTR_VALUE: Int = 11

const val DS_REPL_INFO_TYPE_MAX: Int = 12

class DS_REPL_KCC_DSA_FAILURESW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgDsaFailure: CPointer<DS_REPL_KCC_DSA_FAILUREW> get() = arrayMemberAt(8L)
}

class DS_REPL_KCC_DSA_FAILUREW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val uuidDsaObjGuid: GUID get() = memberAt(8L)
    val ftimeFirstFailure: platform.windows.FILETIME get() = memberAt(24L)
    var cNumFailures: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwLastResult: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DS_REPL_KCC_DSA_FAILUREW_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var oszDsaDN: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val uuidDsaObjGuid: GUID get() = memberAt(4L)
    val ftimeFirstFailure: platform.windows.FILETIME get() = memberAt(20L)
    var cNumFailures: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwLastResult: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DS_REPL_NEIGHBORSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var cNumNeighbors: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgNeighbor: CPointer<DS_REPL_NEIGHBORW> get() = arrayMemberAt(8L)
}

class DS_REPL_NEIGHBORW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var pszNamingContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSourceDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszSourceDsaAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszAsyncIntersiteTransportDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwReplicaFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val uuidNamingContextObjGuid: GUID get() = memberAt(40L)
    val uuidSourceDsaObjGuid: GUID get() = memberAt(56L)
    val uuidSourceDsaInvocationID: GUID get() = memberAt(72L)
    val uuidAsyncIntersiteTransportObjGuid: GUID get() = memberAt(88L)
    var usnLastObjChangeSynced: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var usnAttributeFilter: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    val ftimeLastSyncSuccess: platform.windows.FILETIME get() = memberAt(120L)
    val ftimeLastSyncAttempt: platform.windows.FILETIME get() = memberAt(128L)
    var dwLastSyncResult: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var cNumConsecutiveSyncFailures: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
}

class DS_REPL_NEIGHBORW_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var oszNamingContext: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var oszSourceDsaDN: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var oszSourceDsaAddress: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var oszAsyncIntersiteTransportDN: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwReplicaFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val uuidNamingContextObjGuid: GUID get() = memberAt(24L)
    val uuidSourceDsaObjGuid: GUID get() = memberAt(40L)
    val uuidSourceDsaInvocationID: GUID get() = memberAt(56L)
    val uuidAsyncIntersiteTransportObjGuid: GUID get() = memberAt(72L)
    var usnLastObjChangeSynced: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var usnAttributeFilter: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    val ftimeLastSyncSuccess: platform.windows.FILETIME get() = memberAt(104L)
    val ftimeLastSyncAttempt: platform.windows.FILETIME get() = memberAt(112L)
    var dwLastSyncResult: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var cNumConsecutiveSyncFailures: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
}

class DS_REPL_OBJ_META_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgMetaData: CPointer<DS_REPL_ATTR_META_DATA> get() = arrayMemberAt(8L)
}

class DS_REPL_OBJ_META_DATA_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cNumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rgMetaData: CPointer<DS_REPL_ATTR_META_DATA_2> get() = arrayMemberAt(8L)
}

class DS_REPL_OPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val ftimeEnqueued: platform.windows.FILETIME get() = memberAt(0L)
    var ulSerialNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPriority: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var OpType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ulOptions: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszNamingContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszDsaAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val uuidNamingContextObjGuid: GUID get() = memberAt(48L)
    val uuidDsaObjGuid: GUID get() = memberAt(64L)
}

class DS_REPL_OPW_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    val ftimeEnqueued: platform.windows.FILETIME get() = memberAt(0L)
    var ulSerialNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPriority: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var OpType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ulOptions: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var oszNamingContext: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var oszDsaDN: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var oszDsaAddress: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val uuidNamingContextObjGuid: GUID get() = memberAt(36L)
    val uuidDsaObjGuid: GUID get() = memberAt(52L)
}

typealias DS_REPL_OP_TYPE = Int

const val DS_REPL_OP_TYPE_SYNC: Int = 0

const val DS_REPL_OP_TYPE_ADD: Int = 1

const val DS_REPL_OP_TYPE_DELETE: Int = 2

const val DS_REPL_OP_TYPE_MODIFY: Int = 3

const val DS_REPL_OP_TYPE_UPDATE_REFS: Int = 4

class DS_REPL_PENDING_OPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val ftimeCurrentOpStarted: platform.windows.FILETIME get() = memberAt(0L)
    var cNumPendingOps: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val rgPendingOp: CPointer<DS_REPL_OPW> get() = arrayMemberAt(16L)
}

class DS_REPL_QUEUE_STATISTICSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val ftimeCurrentOpStarted: platform.windows.FILETIME get() = memberAt(0L)
    var cNumPendingOps: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ftimeOldestSync: platform.windows.FILETIME get() = memberAt(12L)
    val ftimeOldestAdd: platform.windows.FILETIME get() = memberAt(20L)
    val ftimeOldestMod: platform.windows.FILETIME get() = memberAt(28L)
    val ftimeOldestDel: platform.windows.FILETIME get() = memberAt(36L)
    val ftimeOldestUpdRefs: platform.windows.FILETIME get() = memberAt(44L)
}

class DS_REPL_VALUE_META_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var pszAttributeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszObjectDn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val ftimeDeleted: platform.windows.FILETIME get() = memberAt(32L)
    val ftimeCreated: platform.windows.FILETIME get() = memberAt(40L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(52L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(60L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
}

class DS_REPL_VALUE_META_DATA_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var pszAttributeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszObjectDn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val ftimeDeleted: platform.windows.FILETIME get() = memberAt(32L)
    val ftimeCreated: platform.windows.FILETIME get() = memberAt(40L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(52L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(60L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var pszLastOriginatingDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class DS_REPL_VALUE_META_DATA_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var oszAttributeName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var oszObjectDn: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var obData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ftimeDeleted: platform.windows.FILETIME get() = memberAt(16L)
    val ftimeCreated: platform.windows.FILETIME get() = memberAt(24L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(36L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(44L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var oszLastOriginatingDsaDN: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class DS_REPL_VALUE_META_DATA_BLOB_EXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var oszAttributeName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var oszObjectDn: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var obData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ftimeDeleted: platform.windows.FILETIME get() = memberAt(16L)
    val ftimeCreated: platform.windows.FILETIME get() = memberAt(24L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(36L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(44L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var oszLastOriginatingDsaDN: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwUserIdentifier: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwPriorLinkState: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwCurrentLinkState: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class DS_REPL_VALUE_META_DATA_EXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var pszAttributeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszObjectDn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val ftimeDeleted: platform.windows.FILETIME get() = memberAt(32L)
    val ftimeCreated: platform.windows.FILETIME get() = memberAt(40L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ftimeLastOriginatingChange: platform.windows.FILETIME get() = memberAt(52L)
    val uuidLastOriginatingDsaInvocationID: GUID get() = memberAt(60L)
    var usnOriginatingChange: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var usnLocalChange: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var pszLastOriginatingDsaDN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwUserIdentifier: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var dwPriorLinkState: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var dwCurrentLinkState: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class DS_REPSYNCALL_ERRINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszSvrId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var error: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwWin32Err: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pszSrcId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DS_REPSYNCALL_ERRINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pszSvrId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var error: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwWin32Err: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pszSrcId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias DS_REPSYNCALL_ERROR = Int

const val DS_REPSYNCALL_WIN32_ERROR_CONTACTING_SERVER: Int = 0

const val DS_REPSYNCALL_WIN32_ERROR_REPLICATING: Int = 1

const val DS_REPSYNCALL_SERVER_UNREACHABLE: Int = 2

typealias DS_REPSYNCALL_EVENT = Int

const val DS_REPSYNCALL_EVENT_ERROR: Int = 0

const val DS_REPSYNCALL_EVENT_SYNC_STARTED: Int = 1

const val DS_REPSYNCALL_EVENT_SYNC_COMPLETED: Int = 2

const val DS_REPSYNCALL_EVENT_FINISHED: Int = 3

class DS_REPSYNCALL_SYNCA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszSrcId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszDstId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszNC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pguidSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pguidDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DS_REPSYNCALL_SYNCW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszSrcId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszDstId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszNC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pguidSrc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pguidDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DS_REPSYNCALL_UPDATEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var event: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pErrInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSync: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DS_REPSYNCALL_UPDATEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var event: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pErrInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSync: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DS_SCHEMA_GUID_MAPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val guid: GUID get() = memberAt(0L)
    var guidType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DS_SCHEMA_GUID_MAPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val guid: GUID get() = memberAt(0L)
    var guidType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DS_SELECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pwzName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwzADsPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwzClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwzUPN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pvarFetchedAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var flScopeType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class DS_SELECTION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cFetchedAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val aDsSelection: CPointer<DS_SELECTION> get() = arrayMemberAt(8L)
}

class DS_SITE_COST_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var errorCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cost: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DS_SPN_NAME_TYPE = Int

const val DS_SPN_DNS_HOST: Int = 0

const val DS_SPN_DN_HOST: Int = 1

const val DS_SPN_NB_HOST: Int = 2

const val DS_SPN_DOMAIN: Int = 3

const val DS_SPN_NB_DOMAIN: Int = 4

const val DS_SPN_SERVICE: Int = 5

typealias DS_SPN_WRITE_OP = Int

const val DS_SPN_ADD_SPN_OP: Int = 0

const val DS_SPN_REPLACE_SPN_OP: Int = 1

const val DS_SPN_DELETE_SPN_OP: Int = 2

val Email: CValue<GUID> get() = guidOf(0x8f92a857u, 0x478eu, 0x11d1u, 0xa3b400c04fb950dcuL)

val FaxNumber: CValue<GUID> get() = guidOf(0xa5062215u, 0x4681u, 0x11d1u, 0xa3b400c04fb950dcuL)

val Hold: CValue<GUID> get() = guidOf(0xb3ad3e13u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

private fun abiIADs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADs_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADs_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADs_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIADs_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADs_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIADs_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADs_19(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1) }

open class IADs(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(retval: CPointer<*>?): Int = checkHresult(abiIADs_7(ptr, retval))
    fun get_Name(retval: CValuesRef<*>?): Int = memScoped { get_Name(retval?.getPointer(this)) }
    fun get_Class(retval: CPointer<*>?): Int = checkHresult(abiIADs_8(ptr, retval))
    fun get_Class(retval: CValuesRef<*>?): Int = memScoped { get_Class(retval?.getPointer(this)) }
    fun get_GUID(retval: CPointer<*>?): Int = checkHresult(abiIADs_9(ptr, retval))
    fun get_GUID(retval: CValuesRef<*>?): Int = memScoped { get_GUID(retval?.getPointer(this)) }
    fun get_ADsPath(retval: CPointer<*>?): Int = checkHresult(abiIADs_10(ptr, retval))
    fun get_ADsPath(retval: CValuesRef<*>?): Int = memScoped { get_ADsPath(retval?.getPointer(this)) }
    fun get_Parent(retval: CPointer<*>?): Int = checkHresult(abiIADs_11(ptr, retval))
    fun get_Parent(retval: CValuesRef<*>?): Int = memScoped { get_Parent(retval?.getPointer(this)) }
    fun get_Schema(retval: CPointer<*>?): Int = checkHresult(abiIADs_12(ptr, retval))
    fun get_Schema(retval: CValuesRef<*>?): Int = memScoped { get_Schema(retval?.getPointer(this)) }
    fun GetInfo(): Int = checkHresult(abiIADs_13(ptr))
    fun SetInfo(): Int = checkHresult(abiIADs_14(ptr))
    fun Get(bstrName: CPointer<*>?, pvProp: CPointer<*>?): Int = checkHresult(abiIADs_15(ptr, bstrName, pvProp))
    fun Get(bstrName: CValuesRef<*>?, pvProp: CValuesRef<*>?): Int = memScoped { Get(bstrName?.getPointer(this), pvProp?.getPointer(this)) }
    fun Put(bstrName: CPointer<*>?, vProp: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADs_16(ptr, bstrName, vProp))
    fun Put(bstrName: CValuesRef<*>?, vProp: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { Put(bstrName?.getPointer(this), vProp) }
    fun GetEx(bstrName: CPointer<*>?, pvProp: CPointer<*>?): Int = checkHresult(abiIADs_17(ptr, bstrName, pvProp))
    fun GetEx(bstrName: CValuesRef<*>?, pvProp: CValuesRef<*>?): Int = memScoped { GetEx(bstrName?.getPointer(this), pvProp?.getPointer(this)) }
    fun PutEx(lnControlCode: Int, bstrName: CPointer<*>?, vProp: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADs_18(ptr, lnControlCode, bstrName, vProp))
    fun PutEx(lnControlCode: Int, bstrName: CValuesRef<*>?, vProp: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { PutEx(lnControlCode, bstrName?.getPointer(this), vProp) }
    fun GetInfoEx(vProperties: CValue<windows.win32.system.variant.VARIANT>, lnReserved: Int): Int = checkHresult(abiIADs_19(ptr, vProperties, lnReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL)
    }
}

interface IADsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(retval: COpaquePointer?): Int
    fun get_Class(retval: COpaquePointer?): Int
    fun get_GUID(retval: COpaquePointer?): Int
    fun get_ADsPath(retval: COpaquePointer?): Int
    fun get_Parent(retval: COpaquePointer?): Int
    fun get_Schema(retval: COpaquePointer?): Int
    fun GetInfo(): Int
    fun SetInfo(): Int
    fun Get(bstrName: COpaquePointer?, pvProp: COpaquePointer?): Int
    fun GetEx(bstrName: COpaquePointer?, pvProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsImpl).GetEx(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIADsADSystemInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsADSystemInfo_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIADsADSystemInfo_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsADSystemInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsADSystemInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_UserName(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_7(ptr, retval))
    fun get_UserName(retval: CValuesRef<*>?): Int = memScoped { get_UserName(retval?.getPointer(this)) }
    fun get_ComputerName(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_8(ptr, retval))
    fun get_ComputerName(retval: CValuesRef<*>?): Int = memScoped { get_ComputerName(retval?.getPointer(this)) }
    fun get_SiteName(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_9(ptr, retval))
    fun get_SiteName(retval: CValuesRef<*>?): Int = memScoped { get_SiteName(retval?.getPointer(this)) }
    fun get_DomainShortName(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_10(ptr, retval))
    fun get_DomainShortName(retval: CValuesRef<*>?): Int = memScoped { get_DomainShortName(retval?.getPointer(this)) }
    fun get_DomainDNSName(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_11(ptr, retval))
    fun get_DomainDNSName(retval: CValuesRef<*>?): Int = memScoped { get_DomainDNSName(retval?.getPointer(this)) }
    fun get_ForestDNSName(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_12(ptr, retval))
    fun get_ForestDNSName(retval: CValuesRef<*>?): Int = memScoped { get_ForestDNSName(retval?.getPointer(this)) }
    fun get_PDCRoleOwner(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_13(ptr, retval))
    fun get_PDCRoleOwner(retval: CValuesRef<*>?): Int = memScoped { get_PDCRoleOwner(retval?.getPointer(this)) }
    fun get_SchemaRoleOwner(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_14(ptr, retval))
    fun get_SchemaRoleOwner(retval: CValuesRef<*>?): Int = memScoped { get_SchemaRoleOwner(retval?.getPointer(this)) }
    fun get_IsNativeMode(retval: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_15(ptr, retval))
    fun get_IsNativeMode(retval: CValuesRef<*>?): Int = memScoped { get_IsNativeMode(retval?.getPointer(this)) }
    fun GetAnyDCName(pszDCName: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_16(ptr, pszDCName))
    fun GetAnyDCName(pszDCName: CValuesRef<*>?): Int = memScoped { GetAnyDCName(pszDCName?.getPointer(this)) }
    fun GetDCSiteName(szServer: CPointer<*>?, pszSiteName: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_17(ptr, szServer, pszSiteName))
    fun GetDCSiteName(szServer: CValuesRef<*>?, pszSiteName: CValuesRef<*>?): Int = memScoped { GetDCSiteName(szServer?.getPointer(this), pszSiteName?.getPointer(this)) }
    fun RefreshSchemaCache(): Int = checkHresult(abiIADsADSystemInfo_18(ptr))
    fun GetTrees(pvTrees: CPointer<*>?): Int = checkHresult(abiIADsADSystemInfo_19(ptr, pvTrees))
    fun GetTrees(pvTrees: CValuesRef<*>?): Int = memScoped { GetTrees(pvTrees?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bb11929u, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL)
    }
}

interface IADsADSystemInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_UserName(retval: COpaquePointer?): Int
    fun get_ComputerName(retval: COpaquePointer?): Int
    fun get_SiteName(retval: COpaquePointer?): Int
    fun get_DomainShortName(retval: COpaquePointer?): Int
    fun get_DomainDNSName(retval: COpaquePointer?): Int
    fun get_ForestDNSName(retval: COpaquePointer?): Int
    fun get_PDCRoleOwner(retval: COpaquePointer?): Int
    fun get_SchemaRoleOwner(retval: COpaquePointer?): Int
    fun get_IsNativeMode(retval: COpaquePointer?): Int
    fun GetAnyDCName(pszDCName: COpaquePointer?): Int
    fun GetDCSiteName(szServer: COpaquePointer?, pszSiteName: COpaquePointer?): Int
    fun RefreshSchemaCache(): Int
    fun GetTrees(pvTrees: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bb11929u, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5bb11929u, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_ComputerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_SiteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_DomainShortName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_DomainDNSName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_ForestDNSName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_PDCRoleOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_SchemaRoleOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).get_IsNativeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).GetAnyDCName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).GetDCSiteName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).RefreshSchemaCache() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsADSystemInfoImpl).GetTrees(a0) } },
            ))
        }
    }
}

private fun abiIADsAccessControlEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAccessControlEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAccessControlEntry_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAccessControlEntry_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAccessControlEntry_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlEntry_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsAccessControlEntry(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AccessMask(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_7(ptr, retval))
    fun get_AccessMask(retval: CValuesRef<*>?): Int = memScoped { get_AccessMask(retval?.getPointer(this)) }
    fun put_AccessMask(lnAccessMask: Int): Int = checkHresult(abiIADsAccessControlEntry_8(ptr, lnAccessMask))
    fun get_AceType(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_9(ptr, retval))
    fun get_AceType(retval: CValuesRef<*>?): Int = memScoped { get_AceType(retval?.getPointer(this)) }
    fun put_AceType(lnAceType: Int): Int = checkHresult(abiIADsAccessControlEntry_10(ptr, lnAceType))
    fun get_AceFlags(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_11(ptr, retval))
    fun get_AceFlags(retval: CValuesRef<*>?): Int = memScoped { get_AceFlags(retval?.getPointer(this)) }
    fun put_AceFlags(lnAceFlags: Int): Int = checkHresult(abiIADsAccessControlEntry_12(ptr, lnAceFlags))
    fun get_Flags(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_13(ptr, retval))
    fun get_Flags(retval: CValuesRef<*>?): Int = memScoped { get_Flags(retval?.getPointer(this)) }
    fun put_Flags(lnFlags: Int): Int = checkHresult(abiIADsAccessControlEntry_14(ptr, lnFlags))
    fun get_ObjectType(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_15(ptr, retval))
    fun get_ObjectType(retval: CValuesRef<*>?): Int = memScoped { get_ObjectType(retval?.getPointer(this)) }
    fun put_ObjectType(bstrObjectType: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_16(ptr, bstrObjectType))
    fun put_ObjectType(bstrObjectType: CValuesRef<*>?): Int = memScoped { put_ObjectType(bstrObjectType?.getPointer(this)) }
    fun get_InheritedObjectType(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_17(ptr, retval))
    fun get_InheritedObjectType(retval: CValuesRef<*>?): Int = memScoped { get_InheritedObjectType(retval?.getPointer(this)) }
    fun put_InheritedObjectType(bstrInheritedObjectType: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_18(ptr, bstrInheritedObjectType))
    fun put_InheritedObjectType(bstrInheritedObjectType: CValuesRef<*>?): Int = memScoped { put_InheritedObjectType(bstrInheritedObjectType?.getPointer(this)) }
    fun get_Trustee(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_19(ptr, retval))
    fun get_Trustee(retval: CValuesRef<*>?): Int = memScoped { get_Trustee(retval?.getPointer(this)) }
    fun put_Trustee(bstrTrustee: CPointer<*>?): Int = checkHresult(abiIADsAccessControlEntry_20(ptr, bstrTrustee))
    fun put_Trustee(bstrTrustee: CValuesRef<*>?): Int = memScoped { put_Trustee(bstrTrustee?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4f3a14cu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)
    }
}

interface IADsAccessControlEntryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AccessMask(retval: COpaquePointer?): Int
    fun put_AccessMask(lnAccessMask: Int): Int
    fun get_AceType(retval: COpaquePointer?): Int
    fun put_AceType(lnAceType: Int): Int
    fun get_AceFlags(retval: COpaquePointer?): Int
    fun put_AceFlags(lnAceFlags: Int): Int
    fun get_Flags(retval: COpaquePointer?): Int
    fun put_Flags(lnFlags: Int): Int
    fun get_ObjectType(retval: COpaquePointer?): Int
    fun put_ObjectType(bstrObjectType: COpaquePointer?): Int
    fun get_InheritedObjectType(retval: COpaquePointer?): Int
    fun put_InheritedObjectType(bstrInheritedObjectType: COpaquePointer?): Int
    fun get_Trustee(retval: COpaquePointer?): Int
    fun put_Trustee(bstrTrustee: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4f3a14cu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb4f3a14cu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_AccessMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAccessControlEntryImpl).put_AccessMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_AceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAccessControlEntryImpl).put_AceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_AceFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAccessControlEntryImpl).put_AceFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAccessControlEntryImpl).put_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_ObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).put_ObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_InheritedObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).put_InheritedObjectType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).get_Trustee(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlEntryImpl).put_Trustee(a0) } },
            ))
        }
    }
}

private fun abiIADsAccessControlList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlList_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAccessControlList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlList_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAccessControlList_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlList_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlList_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAccessControlList_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsAccessControlList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AclRevision(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlList_7(ptr, retval))
    fun get_AclRevision(retval: CValuesRef<*>?): Int = memScoped { get_AclRevision(retval?.getPointer(this)) }
    fun put_AclRevision(lnAclRevision: Int): Int = checkHresult(abiIADsAccessControlList_8(ptr, lnAclRevision))
    fun get_AceCount(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlList_9(ptr, retval))
    fun get_AceCount(retval: CValuesRef<*>?): Int = memScoped { get_AceCount(retval?.getPointer(this)) }
    fun put_AceCount(lnAceCount: Int): Int = checkHresult(abiIADsAccessControlList_10(ptr, lnAceCount))
    fun AddAce(pAccessControlEntry: CPointer<*>?): Int = checkHresult(abiIADsAccessControlList_11(ptr, pAccessControlEntry))
    fun AddAce(pAccessControlEntry: CValuesRef<*>?): Int = memScoped { AddAce(pAccessControlEntry?.getPointer(this)) }
    fun RemoveAce(pAccessControlEntry: CPointer<*>?): Int = checkHresult(abiIADsAccessControlList_12(ptr, pAccessControlEntry))
    fun RemoveAce(pAccessControlEntry: CValuesRef<*>?): Int = memScoped { RemoveAce(pAccessControlEntry?.getPointer(this)) }
    fun CopyAccessList(ppAccessControlList: CPointer<*>?): Int = checkHresult(abiIADsAccessControlList_13(ptr, ppAccessControlList))
    fun CopyAccessList(ppAccessControlList: CValuesRef<*>?): Int = memScoped { CopyAccessList(ppAccessControlList?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIADsAccessControlList_14(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7ee91ccu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)
    }
}

interface IADsAccessControlListImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AclRevision(retval: COpaquePointer?): Int
    fun put_AclRevision(lnAclRevision: Int): Int
    fun get_AceCount(retval: COpaquePointer?): Int
    fun put_AceCount(lnAceCount: Int): Int
    fun AddAce(pAccessControlEntry: COpaquePointer?): Int
    fun RemoveAce(pAccessControlEntry: COpaquePointer?): Int
    fun CopyAccessList(ppAccessControlList: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7ee91ccu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7ee91ccu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).get_AclRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAccessControlListImpl).put_AclRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).get_AceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAccessControlListImpl).put_AceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).AddAce(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).RemoveAce(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).CopyAccessList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAccessControlListImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIADsAcl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAcl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAcl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAcl_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAcl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAcl_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsAcl_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsAcl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ProtectedAttrName(retval: CPointer<*>?): Int = checkHresult(abiIADsAcl_7(ptr, retval))
    fun get_ProtectedAttrName(retval: CValuesRef<*>?): Int = memScoped { get_ProtectedAttrName(retval?.getPointer(this)) }
    fun put_ProtectedAttrName(bstrProtectedAttrName: CPointer<*>?): Int = checkHresult(abiIADsAcl_8(ptr, bstrProtectedAttrName))
    fun put_ProtectedAttrName(bstrProtectedAttrName: CValuesRef<*>?): Int = memScoped { put_ProtectedAttrName(bstrProtectedAttrName?.getPointer(this)) }
    fun get_SubjectName(retval: CPointer<*>?): Int = checkHresult(abiIADsAcl_9(ptr, retval))
    fun get_SubjectName(retval: CValuesRef<*>?): Int = memScoped { get_SubjectName(retval?.getPointer(this)) }
    fun put_SubjectName(bstrSubjectName: CPointer<*>?): Int = checkHresult(abiIADsAcl_10(ptr, bstrSubjectName))
    fun put_SubjectName(bstrSubjectName: CValuesRef<*>?): Int = memScoped { put_SubjectName(bstrSubjectName?.getPointer(this)) }
    fun get_Privileges(retval: CPointer<*>?): Int = checkHresult(abiIADsAcl_11(ptr, retval))
    fun get_Privileges(retval: CValuesRef<*>?): Int = memScoped { get_Privileges(retval?.getPointer(this)) }
    fun put_Privileges(lnPrivileges: Int): Int = checkHresult(abiIADsAcl_12(ptr, lnPrivileges))
    fun CopyAcl(ppAcl: CPointer<*>?): Int = checkHresult(abiIADsAcl_13(ptr, ppAcl))
    fun CopyAcl(ppAcl: CValuesRef<*>?): Int = memScoped { CopyAcl(ppAcl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8452d3abu, 0x869u, 0x11d1u, 0xa37700c04fb950dcuL)
    }
}

interface IADsAclImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ProtectedAttrName(retval: COpaquePointer?): Int
    fun put_ProtectedAttrName(bstrProtectedAttrName: COpaquePointer?): Int
    fun get_SubjectName(retval: COpaquePointer?): Int
    fun put_SubjectName(bstrSubjectName: COpaquePointer?): Int
    fun get_Privileges(retval: COpaquePointer?): Int
    fun put_Privileges(lnPrivileges: Int): Int
    fun CopyAcl(ppAcl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8452d3abu, 0x869u, 0x11d1u, 0xa37700c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8452d3abu, 0x869u, 0x11d1u, 0xa37700c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).get_ProtectedAttrName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).put_ProtectedAttrName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).get_SubjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).put_SubjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).get_Privileges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsAclImpl).put_Privileges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAclImpl).CopyAcl(a0) } },
            ))
        }
    }
}

private fun abiIADsAggregatee_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAggregatee_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsAggregatee_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAggregatee_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsAggregatee(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectAsAggregatee(pOuterUnknown: CPointer<*>?): Int = checkHresult(abiIADsAggregatee_3(ptr, pOuterUnknown))
    fun ConnectAsAggregatee(pOuterUnknown: CValuesRef<*>?): Int = memScoped { ConnectAsAggregatee(pOuterUnknown?.getPointer(this)) }
    fun DisconnectAsAggregatee(): Int = checkHresult(abiIADsAggregatee_4(ptr))
    fun RelinquishInterface(riid: CPointer<*>?): Int = checkHresult(abiIADsAggregatee_5(ptr, riid))
    fun RelinquishInterface(riid: CValuesRef<*>?): Int = memScoped { RelinquishInterface(riid?.getPointer(this)) }
    fun RestoreInterface(riid: CPointer<*>?): Int = checkHresult(abiIADsAggregatee_6(ptr, riid))
    fun RestoreInterface(riid: CValuesRef<*>?): Int = memScoped { RestoreInterface(riid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1346ce8cu, 0x9039u, 0x11d0u, 0x852800c04fd8d503uL)
    }
}

interface IADsAggregateeImpl {
    fun ConnectAsAggregatee(pOuterUnknown: COpaquePointer?): Int
    fun DisconnectAsAggregatee(): Int
    fun RelinquishInterface(riid: COpaquePointer?): Int
    fun RestoreInterface(riid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1346ce8cu, 0x9039u, 0x11d0u, 0x852800c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1346ce8cu, 0x9039u, 0x11d0u, 0x852800c04fd8d503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAggregateeImpl).ConnectAsAggregatee(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsAggregateeImpl).DisconnectAsAggregatee() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAggregateeImpl).RelinquishInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAggregateeImpl).RestoreInterface(a0) } },
            ))
        }
    }
}

private fun abiIADsAggregator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsAggregator_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IADsAggregator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ConnectAsAggregator(pAggregatee: CPointer<*>?): Int = checkHresult(abiIADsAggregator_3(ptr, pAggregatee))
    fun ConnectAsAggregator(pAggregatee: CValuesRef<*>?): Int = memScoped { ConnectAsAggregator(pAggregatee?.getPointer(this)) }
    fun DisconnectAsAggregator(): Int = checkHresult(abiIADsAggregator_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52db5fb0u, 0x941fu, 0x11d0u, 0x852900c04fd8d503uL)
    }
}

interface IADsAggregatorImpl {
    fun ConnectAsAggregator(pAggregatee: COpaquePointer?): Int
    fun DisconnectAsAggregator(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52db5fb0u, 0x941fu, 0x11d0u, 0x852900c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52db5fb0u, 0x941fu, 0x11d0u, 0x852900c04fd8d503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsAggregatorImpl).ConnectAsAggregator(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsAggregatorImpl).DisconnectAsAggregator() } },
            ))
        }
    }
}

private fun abiIADsBackLink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsBackLink_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsBackLink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsBackLink_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsBackLink(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_RemoteID(retval: CPointer<*>?): Int = checkHresult(abiIADsBackLink_7(ptr, retval))
    fun get_RemoteID(retval: CValuesRef<*>?): Int = memScoped { get_RemoteID(retval?.getPointer(this)) }
    fun put_RemoteID(lnRemoteID: Int): Int = checkHresult(abiIADsBackLink_8(ptr, lnRemoteID))
    fun get_ObjectName(retval: CPointer<*>?): Int = checkHresult(abiIADsBackLink_9(ptr, retval))
    fun get_ObjectName(retval: CValuesRef<*>?): Int = memScoped { get_ObjectName(retval?.getPointer(this)) }
    fun put_ObjectName(bstrObjectName: CPointer<*>?): Int = checkHresult(abiIADsBackLink_10(ptr, bstrObjectName))
    fun put_ObjectName(bstrObjectName: CValuesRef<*>?): Int = memScoped { put_ObjectName(bstrObjectName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd1302bdu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsBackLinkImpl : windows.win32.system.com.IDispatchImpl {
    fun get_RemoteID(retval: COpaquePointer?): Int
    fun put_RemoteID(lnRemoteID: Int): Int
    fun get_ObjectName(retval: COpaquePointer?): Int
    fun put_ObjectName(bstrObjectName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd1302bdu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd1302bdu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).get_RemoteID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsBackLinkImpl).put_RemoteID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).get_ObjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsBackLinkImpl).put_ObjectName(a0) } },
            ))
        }
    }
}

private fun abiIADsCaseIgnoreList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsCaseIgnoreList_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsCaseIgnoreList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CaseIgnoreList(retval: CPointer<*>?): Int = checkHresult(abiIADsCaseIgnoreList_7(ptr, retval))
    fun get_CaseIgnoreList(retval: CValuesRef<*>?): Int = memScoped { get_CaseIgnoreList(retval?.getPointer(this)) }
    fun put_CaseIgnoreList(vCaseIgnoreList: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsCaseIgnoreList_8(ptr, vCaseIgnoreList))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b66b533u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)
    }
}

interface IADsCaseIgnoreListImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CaseIgnoreList(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b66b533u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b66b533u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsCaseIgnoreListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsCaseIgnoreListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsCaseIgnoreListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsCaseIgnoreListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsCaseIgnoreListImpl).get_CaseIgnoreList(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsClass_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsClass_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_28(self: COpaquePointer?, a0: Short): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsClass_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_30(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_32(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_34(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_36(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_38(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_40(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_42(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsClass_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_44(self: COpaquePointer?, a0: Short): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsClass_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsClass_48(self: COpaquePointer?, a0: Int): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsClass_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsClass(ptr: COpaquePointer) : IADs(ptr) {
    fun get_PrimaryInterface(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_20(ptr, retval))
    fun get_PrimaryInterface(retval: CValuesRef<*>?): Int = memScoped { get_PrimaryInterface(retval?.getPointer(this)) }
    fun get_CLSID(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_21(ptr, retval))
    fun get_CLSID(retval: CValuesRef<*>?): Int = memScoped { get_CLSID(retval?.getPointer(this)) }
    fun put_CLSID(bstrCLSID: CPointer<*>?): Int = checkHresult(abiIADsClass_22(ptr, bstrCLSID))
    fun put_CLSID(bstrCLSID: CValuesRef<*>?): Int = memScoped { put_CLSID(bstrCLSID?.getPointer(this)) }
    fun get_OID(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_23(ptr, retval))
    fun get_OID(retval: CValuesRef<*>?): Int = memScoped { get_OID(retval?.getPointer(this)) }
    fun put_OID(bstrOID: CPointer<*>?): Int = checkHresult(abiIADsClass_24(ptr, bstrOID))
    fun put_OID(bstrOID: CValuesRef<*>?): Int = memScoped { put_OID(bstrOID?.getPointer(this)) }
    fun get_Abstract(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_25(ptr, retval))
    fun get_Abstract(retval: CValuesRef<*>?): Int = memScoped { get_Abstract(retval?.getPointer(this)) }
    fun put_Abstract(fAbstract: Short): Int = checkHresult(abiIADsClass_26(ptr, fAbstract))
    fun get_Auxiliary(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_27(ptr, retval))
    fun get_Auxiliary(retval: CValuesRef<*>?): Int = memScoped { get_Auxiliary(retval?.getPointer(this)) }
    fun put_Auxiliary(fAuxiliary: Short): Int = checkHresult(abiIADsClass_28(ptr, fAuxiliary))
    fun get_MandatoryProperties(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_29(ptr, retval))
    fun get_MandatoryProperties(retval: CValuesRef<*>?): Int = memScoped { get_MandatoryProperties(retval?.getPointer(this)) }
    fun put_MandatoryProperties(vMandatoryProperties: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_30(ptr, vMandatoryProperties))
    fun get_OptionalProperties(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_31(ptr, retval))
    fun get_OptionalProperties(retval: CValuesRef<*>?): Int = memScoped { get_OptionalProperties(retval?.getPointer(this)) }
    fun put_OptionalProperties(vOptionalProperties: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_32(ptr, vOptionalProperties))
    fun get_NamingProperties(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_33(ptr, retval))
    fun get_NamingProperties(retval: CValuesRef<*>?): Int = memScoped { get_NamingProperties(retval?.getPointer(this)) }
    fun put_NamingProperties(vNamingProperties: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_34(ptr, vNamingProperties))
    fun get_DerivedFrom(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_35(ptr, retval))
    fun get_DerivedFrom(retval: CValuesRef<*>?): Int = memScoped { get_DerivedFrom(retval?.getPointer(this)) }
    fun put_DerivedFrom(vDerivedFrom: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_36(ptr, vDerivedFrom))
    fun get_AuxDerivedFrom(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_37(ptr, retval))
    fun get_AuxDerivedFrom(retval: CValuesRef<*>?): Int = memScoped { get_AuxDerivedFrom(retval?.getPointer(this)) }
    fun put_AuxDerivedFrom(vAuxDerivedFrom: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_38(ptr, vAuxDerivedFrom))
    fun get_PossibleSuperiors(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_39(ptr, retval))
    fun get_PossibleSuperiors(retval: CValuesRef<*>?): Int = memScoped { get_PossibleSuperiors(retval?.getPointer(this)) }
    fun put_PossibleSuperiors(vPossibleSuperiors: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_40(ptr, vPossibleSuperiors))
    fun get_Containment(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_41(ptr, retval))
    fun get_Containment(retval: CValuesRef<*>?): Int = memScoped { get_Containment(retval?.getPointer(this)) }
    fun put_Containment(vContainment: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsClass_42(ptr, vContainment))
    fun get_Container(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_43(ptr, retval))
    fun get_Container(retval: CValuesRef<*>?): Int = memScoped { get_Container(retval?.getPointer(this)) }
    fun put_Container(fContainer: Short): Int = checkHresult(abiIADsClass_44(ptr, fContainer))
    fun get_HelpFileName(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_45(ptr, retval))
    fun get_HelpFileName(retval: CValuesRef<*>?): Int = memScoped { get_HelpFileName(retval?.getPointer(this)) }
    fun put_HelpFileName(bstrHelpFileName: CPointer<*>?): Int = checkHresult(abiIADsClass_46(ptr, bstrHelpFileName))
    fun put_HelpFileName(bstrHelpFileName: CValuesRef<*>?): Int = memScoped { put_HelpFileName(bstrHelpFileName?.getPointer(this)) }
    fun get_HelpFileContext(retval: CPointer<*>?): Int = checkHresult(abiIADsClass_47(ptr, retval))
    fun get_HelpFileContext(retval: CValuesRef<*>?): Int = memScoped { get_HelpFileContext(retval?.getPointer(this)) }
    fun put_HelpFileContext(lnHelpFileContext: Int): Int = checkHresult(abiIADsClass_48(ptr, lnHelpFileContext))
    fun Qualifiers(ppQualifiers: CPointer<*>?): Int = checkHresult(abiIADsClass_49(ptr, ppQualifiers))
    fun Qualifiers(ppQualifiers: CValuesRef<*>?): Int = memScoped { Qualifiers(ppQualifiers?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f93dd0u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL)
    }
}

interface IADsClassImpl : IADsImpl {
    fun get_PrimaryInterface(retval: COpaquePointer?): Int
    fun get_CLSID(retval: COpaquePointer?): Int
    fun put_CLSID(bstrCLSID: COpaquePointer?): Int
    fun get_OID(retval: COpaquePointer?): Int
    fun put_OID(bstrOID: COpaquePointer?): Int
    fun get_Abstract(retval: COpaquePointer?): Int
    fun put_Abstract(fAbstract: Short): Int
    fun get_Auxiliary(retval: COpaquePointer?): Int
    fun put_Auxiliary(fAuxiliary: Short): Int
    fun get_MandatoryProperties(retval: COpaquePointer?): Int
    fun get_OptionalProperties(retval: COpaquePointer?): Int
    fun get_NamingProperties(retval: COpaquePointer?): Int
    fun get_DerivedFrom(retval: COpaquePointer?): Int
    fun get_AuxDerivedFrom(retval: COpaquePointer?): Int
    fun get_PossibleSuperiors(retval: COpaquePointer?): Int
    fun get_Containment(retval: COpaquePointer?): Int
    fun get_Container(retval: COpaquePointer?): Int
    fun put_Container(fContainer: Short): Int
    fun get_HelpFileName(retval: COpaquePointer?): Int
    fun put_HelpFileName(bstrHelpFileName: COpaquePointer?): Int
    fun get_HelpFileContext(retval: COpaquePointer?): Int
    fun put_HelpFileContext(lnHelpFileContext: Int): Int
    fun Qualifiers(ppQualifiers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f93dd0u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8f93dd0u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_PrimaryInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_CLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).put_CLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_OID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).put_OID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Abstract(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsClassImpl).put_Abstract(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Auxiliary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsClassImpl).put_Auxiliary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_MandatoryProperties(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_OptionalProperties(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_NamingProperties(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_DerivedFrom(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_AuxDerivedFrom(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_PossibleSuperiors(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Containment(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_Container(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsClassImpl).put_Container(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_HelpFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).put_HelpFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).get_HelpFileContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsClassImpl).put_HelpFileContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsClassImpl).Qualifiers(a0) } },
            ))
        }
    }
}

private fun abiIADsCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IADsCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(ppEnumerator: CPointer<*>?): Int = checkHresult(abiIADsCollection_7(ptr, ppEnumerator))
    fun get__NewEnum(ppEnumerator: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumerator?.getPointer(this)) }
    fun Add(bstrName: CPointer<*>?, vItem: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsCollection_8(ptr, bstrName, vItem))
    fun Add(bstrName: CValuesRef<*>?, vItem: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { Add(bstrName?.getPointer(this), vItem) }
    fun Remove(bstrItemToBeRemoved: CPointer<*>?): Int = checkHresult(abiIADsCollection_9(ptr, bstrItemToBeRemoved))
    fun Remove(bstrItemToBeRemoved: CValuesRef<*>?): Int = memScoped { Remove(bstrItemToBeRemoved?.getPointer(this)) }
    fun GetObject(bstrName: CPointer<*>?, pvItem: CPointer<*>?): Int = checkHresult(abiIADsCollection_10(ptr, bstrName, pvItem))
    fun GetObject(bstrName: CValuesRef<*>?, pvItem: CValuesRef<*>?): Int = memScoped { GetObject(bstrName?.getPointer(this), pvItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b945e0u, 0x253bu, 0x11cfu, 0xa98800aa006bc149uL)
    }
}

interface IADsCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(ppEnumerator: COpaquePointer?): Int
    fun Remove(bstrItemToBeRemoved: COpaquePointer?): Int
    fun GetObject(bstrName: COpaquePointer?, pvItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b945e0u, 0x253bu, 0x11cfu, 0xa98800aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72b945e0u, 0x253bu, 0x11cfu, 0xa98800aa006bc149uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsCollectionImpl).GetObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIADsComputer_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputer_51(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsComputer(ptr: COpaquePointer) : IADs(ptr) {
    fun get_ComputerID(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_20(ptr, retval))
    fun get_ComputerID(retval: CValuesRef<*>?): Int = memScoped { get_ComputerID(retval?.getPointer(this)) }
    fun get_Site(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_21(ptr, retval))
    fun get_Site(retval: CValuesRef<*>?): Int = memScoped { get_Site(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_22(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsComputer_23(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_Location(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_24(ptr, retval))
    fun get_Location(retval: CValuesRef<*>?): Int = memScoped { get_Location(retval?.getPointer(this)) }
    fun put_Location(bstrLocation: CPointer<*>?): Int = checkHresult(abiIADsComputer_25(ptr, bstrLocation))
    fun put_Location(bstrLocation: CValuesRef<*>?): Int = memScoped { put_Location(bstrLocation?.getPointer(this)) }
    fun get_PrimaryUser(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_26(ptr, retval))
    fun get_PrimaryUser(retval: CValuesRef<*>?): Int = memScoped { get_PrimaryUser(retval?.getPointer(this)) }
    fun put_PrimaryUser(bstrPrimaryUser: CPointer<*>?): Int = checkHresult(abiIADsComputer_27(ptr, bstrPrimaryUser))
    fun put_PrimaryUser(bstrPrimaryUser: CValuesRef<*>?): Int = memScoped { put_PrimaryUser(bstrPrimaryUser?.getPointer(this)) }
    fun get_Owner(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_28(ptr, retval))
    fun get_Owner(retval: CValuesRef<*>?): Int = memScoped { get_Owner(retval?.getPointer(this)) }
    fun put_Owner(bstrOwner: CPointer<*>?): Int = checkHresult(abiIADsComputer_29(ptr, bstrOwner))
    fun put_Owner(bstrOwner: CValuesRef<*>?): Int = memScoped { put_Owner(bstrOwner?.getPointer(this)) }
    fun get_Division(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_30(ptr, retval))
    fun get_Division(retval: CValuesRef<*>?): Int = memScoped { get_Division(retval?.getPointer(this)) }
    fun put_Division(bstrDivision: CPointer<*>?): Int = checkHresult(abiIADsComputer_31(ptr, bstrDivision))
    fun put_Division(bstrDivision: CValuesRef<*>?): Int = memScoped { put_Division(bstrDivision?.getPointer(this)) }
    fun get_Department(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_32(ptr, retval))
    fun get_Department(retval: CValuesRef<*>?): Int = memScoped { get_Department(retval?.getPointer(this)) }
    fun put_Department(bstrDepartment: CPointer<*>?): Int = checkHresult(abiIADsComputer_33(ptr, bstrDepartment))
    fun put_Department(bstrDepartment: CValuesRef<*>?): Int = memScoped { put_Department(bstrDepartment?.getPointer(this)) }
    fun get_Role(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_34(ptr, retval))
    fun get_Role(retval: CValuesRef<*>?): Int = memScoped { get_Role(retval?.getPointer(this)) }
    fun put_Role(bstrRole: CPointer<*>?): Int = checkHresult(abiIADsComputer_35(ptr, bstrRole))
    fun put_Role(bstrRole: CValuesRef<*>?): Int = memScoped { put_Role(bstrRole?.getPointer(this)) }
    fun get_OperatingSystem(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_36(ptr, retval))
    fun get_OperatingSystem(retval: CValuesRef<*>?): Int = memScoped { get_OperatingSystem(retval?.getPointer(this)) }
    fun put_OperatingSystem(bstrOperatingSystem: CPointer<*>?): Int = checkHresult(abiIADsComputer_37(ptr, bstrOperatingSystem))
    fun put_OperatingSystem(bstrOperatingSystem: CValuesRef<*>?): Int = memScoped { put_OperatingSystem(bstrOperatingSystem?.getPointer(this)) }
    fun get_OperatingSystemVersion(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_38(ptr, retval))
    fun get_OperatingSystemVersion(retval: CValuesRef<*>?): Int = memScoped { get_OperatingSystemVersion(retval?.getPointer(this)) }
    fun put_OperatingSystemVersion(bstrOperatingSystemVersion: CPointer<*>?): Int = checkHresult(abiIADsComputer_39(ptr, bstrOperatingSystemVersion))
    fun put_OperatingSystemVersion(bstrOperatingSystemVersion: CValuesRef<*>?): Int = memScoped { put_OperatingSystemVersion(bstrOperatingSystemVersion?.getPointer(this)) }
    fun get_Model(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_40(ptr, retval))
    fun get_Model(retval: CValuesRef<*>?): Int = memScoped { get_Model(retval?.getPointer(this)) }
    fun put_Model(bstrModel: CPointer<*>?): Int = checkHresult(abiIADsComputer_41(ptr, bstrModel))
    fun put_Model(bstrModel: CValuesRef<*>?): Int = memScoped { put_Model(bstrModel?.getPointer(this)) }
    fun get_Processor(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_42(ptr, retval))
    fun get_Processor(retval: CValuesRef<*>?): Int = memScoped { get_Processor(retval?.getPointer(this)) }
    fun put_Processor(bstrProcessor: CPointer<*>?): Int = checkHresult(abiIADsComputer_43(ptr, bstrProcessor))
    fun put_Processor(bstrProcessor: CValuesRef<*>?): Int = memScoped { put_Processor(bstrProcessor?.getPointer(this)) }
    fun get_ProcessorCount(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_44(ptr, retval))
    fun get_ProcessorCount(retval: CValuesRef<*>?): Int = memScoped { get_ProcessorCount(retval?.getPointer(this)) }
    fun put_ProcessorCount(bstrProcessorCount: CPointer<*>?): Int = checkHresult(abiIADsComputer_45(ptr, bstrProcessorCount))
    fun put_ProcessorCount(bstrProcessorCount: CValuesRef<*>?): Int = memScoped { put_ProcessorCount(bstrProcessorCount?.getPointer(this)) }
    fun get_MemorySize(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_46(ptr, retval))
    fun get_MemorySize(retval: CValuesRef<*>?): Int = memScoped { get_MemorySize(retval?.getPointer(this)) }
    fun put_MemorySize(bstrMemorySize: CPointer<*>?): Int = checkHresult(abiIADsComputer_47(ptr, bstrMemorySize))
    fun put_MemorySize(bstrMemorySize: CValuesRef<*>?): Int = memScoped { put_MemorySize(bstrMemorySize?.getPointer(this)) }
    fun get_StorageCapacity(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_48(ptr, retval))
    fun get_StorageCapacity(retval: CValuesRef<*>?): Int = memScoped { get_StorageCapacity(retval?.getPointer(this)) }
    fun put_StorageCapacity(bstrStorageCapacity: CPointer<*>?): Int = checkHresult(abiIADsComputer_49(ptr, bstrStorageCapacity))
    fun put_StorageCapacity(bstrStorageCapacity: CValuesRef<*>?): Int = memScoped { put_StorageCapacity(bstrStorageCapacity?.getPointer(this)) }
    fun get_NetAddresses(retval: CPointer<*>?): Int = checkHresult(abiIADsComputer_50(ptr, retval))
    fun get_NetAddresses(retval: CValuesRef<*>?): Int = memScoped { get_NetAddresses(retval?.getPointer(this)) }
    fun put_NetAddresses(vNetAddresses: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsComputer_51(ptr, vNetAddresses))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefe3cc70u, 0x1d9fu, 0x11cfu, 0xb1f302608c9e7553uL)
    }
}

interface IADsComputerImpl : IADsImpl {
    fun get_ComputerID(retval: COpaquePointer?): Int
    fun get_Site(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_Location(retval: COpaquePointer?): Int
    fun put_Location(bstrLocation: COpaquePointer?): Int
    fun get_PrimaryUser(retval: COpaquePointer?): Int
    fun put_PrimaryUser(bstrPrimaryUser: COpaquePointer?): Int
    fun get_Owner(retval: COpaquePointer?): Int
    fun put_Owner(bstrOwner: COpaquePointer?): Int
    fun get_Division(retval: COpaquePointer?): Int
    fun put_Division(bstrDivision: COpaquePointer?): Int
    fun get_Department(retval: COpaquePointer?): Int
    fun put_Department(bstrDepartment: COpaquePointer?): Int
    fun get_Role(retval: COpaquePointer?): Int
    fun put_Role(bstrRole: COpaquePointer?): Int
    fun get_OperatingSystem(retval: COpaquePointer?): Int
    fun put_OperatingSystem(bstrOperatingSystem: COpaquePointer?): Int
    fun get_OperatingSystemVersion(retval: COpaquePointer?): Int
    fun put_OperatingSystemVersion(bstrOperatingSystemVersion: COpaquePointer?): Int
    fun get_Model(retval: COpaquePointer?): Int
    fun put_Model(bstrModel: COpaquePointer?): Int
    fun get_Processor(retval: COpaquePointer?): Int
    fun put_Processor(bstrProcessor: COpaquePointer?): Int
    fun get_ProcessorCount(retval: COpaquePointer?): Int
    fun put_ProcessorCount(bstrProcessorCount: COpaquePointer?): Int
    fun get_MemorySize(retval: COpaquePointer?): Int
    fun put_MemorySize(bstrMemorySize: COpaquePointer?): Int
    fun get_StorageCapacity(retval: COpaquePointer?): Int
    fun put_StorageCapacity(bstrStorageCapacity: COpaquePointer?): Int
    fun get_NetAddresses(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefe3cc70u, 0x1d9fu, 0x11cfu, 0xb1f302608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xefe3cc70u, 0x1d9fu, 0x11cfu, 0xb1f302608c9e7553uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_ComputerID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Site(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Location(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Location(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_PrimaryUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_PrimaryUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Owner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Owner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Division(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Division(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Department(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Department(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Role(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Role(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_OperatingSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_OperatingSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_OperatingSystemVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_OperatingSystemVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Model(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Model(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_Processor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_Processor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_ProcessorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_ProcessorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_MemorySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_MemorySize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_StorageCapacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).put_StorageCapacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerImpl).get_NetAddresses(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsComputerOperations_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsComputerOperations_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IADsComputerOperations(ptr: COpaquePointer) : IADs(ptr) {
    fun Status(ppObject: CPointer<*>?): Int = checkHresult(abiIADsComputerOperations_20(ptr, ppObject))
    fun Status(ppObject: CValuesRef<*>?): Int = memScoped { Status(ppObject?.getPointer(this)) }
    fun Shutdown(bReboot: Short): Int = checkHresult(abiIADsComputerOperations_21(ptr, bReboot))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef497680u, 0x1d9fu, 0x11cfu, 0xb1f302608c9e7553uL)
    }
}

interface IADsComputerOperationsImpl : IADsImpl {
    fun Status(ppObject: COpaquePointer?): Int
    fun Shutdown(bReboot: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef497680u, 0x1d9fu, 0x11cfu, 0xb1f302608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef497680u, 0x1d9fu, 0x11cfu, 0xb1f302608c9e7553uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsComputerOperationsImpl).Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsComputerOperationsImpl).Shutdown(a0) } },
            ))
        }
    }
}

private fun abiIADsContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsContainer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsContainer_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsContainer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsContainer_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsContainer_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIADsContainer_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIADsContainer_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIADsContainer_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIADsContainer_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IADsContainer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIADsContainer_7(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIADsContainer_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Filter(pVar: CPointer<*>?): Int = checkHresult(abiIADsContainer_9(ptr, pVar))
    fun get_Filter(pVar: CValuesRef<*>?): Int = memScoped { get_Filter(pVar?.getPointer(this)) }
    fun put_Filter(Var: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsContainer_10(ptr, Var))
    fun get_Hints(pvFilter: CPointer<*>?): Int = checkHresult(abiIADsContainer_11(ptr, pvFilter))
    fun get_Hints(pvFilter: CValuesRef<*>?): Int = memScoped { get_Hints(pvFilter?.getPointer(this)) }
    fun put_Hints(vHints: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsContainer_12(ptr, vHints))
    fun GetObject(ClassName: CPointer<*>?, RelativeName: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIADsContainer_13(ptr, ClassName, RelativeName, ppObject))
    fun GetObject(ClassName: CValuesRef<*>?, RelativeName: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { GetObject(ClassName?.getPointer(this), RelativeName?.getPointer(this), ppObject?.getPointer(this)) }
    fun Create(ClassName: CPointer<*>?, RelativeName: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIADsContainer_14(ptr, ClassName, RelativeName, ppObject))
    fun Create(ClassName: CValuesRef<*>?, RelativeName: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { Create(ClassName?.getPointer(this), RelativeName?.getPointer(this), ppObject?.getPointer(this)) }
    fun Delete(bstrClassName: CPointer<*>?, bstrRelativeName: CPointer<*>?): Int = checkHresult(abiIADsContainer_15(ptr, bstrClassName, bstrRelativeName))
    fun Delete(bstrClassName: CValuesRef<*>?, bstrRelativeName: CValuesRef<*>?): Int = memScoped { Delete(bstrClassName?.getPointer(this), bstrRelativeName?.getPointer(this)) }
    fun CopyHere(SourceName: CPointer<*>?, NewName: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIADsContainer_16(ptr, SourceName, NewName, ppObject))
    fun CopyHere(SourceName: CValuesRef<*>?, NewName: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { CopyHere(SourceName?.getPointer(this), NewName?.getPointer(this), ppObject?.getPointer(this)) }
    fun MoveHere(SourceName: CPointer<*>?, NewName: CPointer<*>?, ppObject: CPointer<*>?): Int = checkHresult(abiIADsContainer_17(ptr, SourceName, NewName, ppObject))
    fun MoveHere(SourceName: CValuesRef<*>?, NewName: CValuesRef<*>?, ppObject: CValuesRef<*>?): Int = memScoped { MoveHere(SourceName?.getPointer(this), NewName?.getPointer(this), ppObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1677d0u, 0xfd16u, 0x11ceu, 0xabc402608c9e7553uL)
    }
}

interface IADsContainerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(retval: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Filter(pVar: COpaquePointer?): Int
    fun get_Hints(pvFilter: COpaquePointer?): Int
    fun GetObject(ClassName: COpaquePointer?, RelativeName: COpaquePointer?, ppObject: COpaquePointer?): Int
    fun Create(ClassName: COpaquePointer?, RelativeName: COpaquePointer?, ppObject: COpaquePointer?): Int
    fun Delete(bstrClassName: COpaquePointer?, bstrRelativeName: COpaquePointer?): Int
    fun CopyHere(SourceName: COpaquePointer?, NewName: COpaquePointer?, ppObject: COpaquePointer?): Int
    fun MoveHere(SourceName: COpaquePointer?, NewName: COpaquePointer?, ppObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1677d0u, 0xfd16u, 0x11ceu, 0xabc402608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1677d0u, 0xfd16u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).get_Filter(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).get_Hints(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).GetObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).Create(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).Delete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).CopyHere(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IADsContainerImpl).MoveHere(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIADsDNWithBinary_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDNWithBinary_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsDNWithBinary_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDNWithBinary_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsDNWithBinary(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_BinaryValue(retval: CPointer<*>?): Int = checkHresult(abiIADsDNWithBinary_7(ptr, retval))
    fun get_BinaryValue(retval: CValuesRef<*>?): Int = memScoped { get_BinaryValue(retval?.getPointer(this)) }
    fun put_BinaryValue(vBinaryValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsDNWithBinary_8(ptr, vBinaryValue))
    fun get_DNString(retval: CPointer<*>?): Int = checkHresult(abiIADsDNWithBinary_9(ptr, retval))
    fun get_DNString(retval: CValuesRef<*>?): Int = memScoped { get_DNString(retval?.getPointer(this)) }
    fun put_DNString(bstrDNString: CPointer<*>?): Int = checkHresult(abiIADsDNWithBinary_10(ptr, bstrDNString))
    fun put_DNString(bstrDNString: CValuesRef<*>?): Int = memScoped { put_DNString(bstrDNString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e99c0a2u, 0xf935u, 0x11d2u, 0xba9600c04fb6d0d1uL)
    }
}

interface IADsDNWithBinaryImpl : windows.win32.system.com.IDispatchImpl {
    fun get_BinaryValue(retval: COpaquePointer?): Int
    fun get_DNString(retval: COpaquePointer?): Int
    fun put_DNString(bstrDNString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e99c0a2u, 0xf935u, 0x11d2u, 0xba9600c04fb6d0d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e99c0a2u, 0xf935u, 0x11d2u, 0xba9600c04fb6d0d1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).get_BinaryValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).get_DNString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithBinaryImpl).put_DNString(a0) } },
            ))
        }
    }
}

private fun abiIADsDNWithString_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDNWithString_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDNWithString_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDNWithString_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsDNWithString(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StringValue(retval: CPointer<*>?): Int = checkHresult(abiIADsDNWithString_7(ptr, retval))
    fun get_StringValue(retval: CValuesRef<*>?): Int = memScoped { get_StringValue(retval?.getPointer(this)) }
    fun put_StringValue(bstrStringValue: CPointer<*>?): Int = checkHresult(abiIADsDNWithString_8(ptr, bstrStringValue))
    fun put_StringValue(bstrStringValue: CValuesRef<*>?): Int = memScoped { put_StringValue(bstrStringValue?.getPointer(this)) }
    fun get_DNString(retval: CPointer<*>?): Int = checkHresult(abiIADsDNWithString_9(ptr, retval))
    fun get_DNString(retval: CValuesRef<*>?): Int = memScoped { get_DNString(retval?.getPointer(this)) }
    fun put_DNString(bstrDNString: CPointer<*>?): Int = checkHresult(abiIADsDNWithString_10(ptr, bstrDNString))
    fun put_DNString(bstrDNString: CValuesRef<*>?): Int = memScoped { put_DNString(bstrDNString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x370df02eu, 0xf934u, 0x11d2u, 0xba9600c04fb6d0d1uL)
    }
}

interface IADsDNWithStringImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StringValue(retval: COpaquePointer?): Int
    fun put_StringValue(bstrStringValue: COpaquePointer?): Int
    fun get_DNString(retval: COpaquePointer?): Int
    fun put_DNString(bstrDNString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x370df02eu, 0xf934u, 0x11d2u, 0xba9600c04fb6d0d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x370df02eu, 0xf934u, 0x11d2u, 0xba9600c04fb6d0d1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).get_StringValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).put_StringValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).get_DNString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDNWithStringImpl).put_DNString(a0) } },
            ))
        }
    }
}

private fun abiIADsDeleteOps_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsDeleteOps(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun DeleteObject(lnFlags: Int): Int = checkHresult(abiIADsDeleteOps_7(ptr, lnFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2bd0902u, 0x8878u, 0x11d1u, 0x8c2100c04fd8d503uL)
    }
}

interface IADsDeleteOpsImpl : windows.win32.system.com.IDispatchImpl {
    fun DeleteObject(lnFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2bd0902u, 0x8878u, 0x11d1u, 0x8c2100c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2bd0902u, 0x8878u, 0x11d1u, 0x8c2100c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDeleteOpsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsDeleteOpsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsDeleteOpsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsDeleteOpsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDeleteOpsImpl).DeleteObject(a0) } },
            ))
        }
    }
}

private fun abiIADsDomain_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsDomain_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsDomain_36(self: COpaquePointer?, a0: Int): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsDomain(ptr: COpaquePointer) : IADs(ptr) {
    fun get_IsWorkgroup(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_20(ptr, retval))
    fun get_IsWorkgroup(retval: CValuesRef<*>?): Int = memScoped { get_IsWorkgroup(retval?.getPointer(this)) }
    fun get_MinPasswordLength(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_21(ptr, retval))
    fun get_MinPasswordLength(retval: CValuesRef<*>?): Int = memScoped { get_MinPasswordLength(retval?.getPointer(this)) }
    fun put_MinPasswordLength(lnMinPasswordLength: Int): Int = checkHresult(abiIADsDomain_22(ptr, lnMinPasswordLength))
    fun get_MinPasswordAge(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_23(ptr, retval))
    fun get_MinPasswordAge(retval: CValuesRef<*>?): Int = memScoped { get_MinPasswordAge(retval?.getPointer(this)) }
    fun put_MinPasswordAge(lnMinPasswordAge: Int): Int = checkHresult(abiIADsDomain_24(ptr, lnMinPasswordAge))
    fun get_MaxPasswordAge(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_25(ptr, retval))
    fun get_MaxPasswordAge(retval: CValuesRef<*>?): Int = memScoped { get_MaxPasswordAge(retval?.getPointer(this)) }
    fun put_MaxPasswordAge(lnMaxPasswordAge: Int): Int = checkHresult(abiIADsDomain_26(ptr, lnMaxPasswordAge))
    fun get_MaxBadPasswordsAllowed(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_27(ptr, retval))
    fun get_MaxBadPasswordsAllowed(retval: CValuesRef<*>?): Int = memScoped { get_MaxBadPasswordsAllowed(retval?.getPointer(this)) }
    fun put_MaxBadPasswordsAllowed(lnMaxBadPasswordsAllowed: Int): Int = checkHresult(abiIADsDomain_28(ptr, lnMaxBadPasswordsAllowed))
    fun get_PasswordHistoryLength(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_29(ptr, retval))
    fun get_PasswordHistoryLength(retval: CValuesRef<*>?): Int = memScoped { get_PasswordHistoryLength(retval?.getPointer(this)) }
    fun put_PasswordHistoryLength(lnPasswordHistoryLength: Int): Int = checkHresult(abiIADsDomain_30(ptr, lnPasswordHistoryLength))
    fun get_PasswordAttributes(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_31(ptr, retval))
    fun get_PasswordAttributes(retval: CValuesRef<*>?): Int = memScoped { get_PasswordAttributes(retval?.getPointer(this)) }
    fun put_PasswordAttributes(lnPasswordAttributes: Int): Int = checkHresult(abiIADsDomain_32(ptr, lnPasswordAttributes))
    fun get_AutoUnlockInterval(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_33(ptr, retval))
    fun get_AutoUnlockInterval(retval: CValuesRef<*>?): Int = memScoped { get_AutoUnlockInterval(retval?.getPointer(this)) }
    fun put_AutoUnlockInterval(lnAutoUnlockInterval: Int): Int = checkHresult(abiIADsDomain_34(ptr, lnAutoUnlockInterval))
    fun get_LockoutObservationInterval(retval: CPointer<*>?): Int = checkHresult(abiIADsDomain_35(ptr, retval))
    fun get_LockoutObservationInterval(retval: CValuesRef<*>?): Int = memScoped { get_LockoutObservationInterval(retval?.getPointer(this)) }
    fun put_LockoutObservationInterval(lnLockoutObservationInterval: Int): Int = checkHresult(abiIADsDomain_36(ptr, lnLockoutObservationInterval))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4c220u, 0xfd16u, 0x11ceu, 0xabc402608c9e7553uL)
    }
}

interface IADsDomainImpl : IADsImpl {
    fun get_IsWorkgroup(retval: COpaquePointer?): Int
    fun get_MinPasswordLength(retval: COpaquePointer?): Int
    fun put_MinPasswordLength(lnMinPasswordLength: Int): Int
    fun get_MinPasswordAge(retval: COpaquePointer?): Int
    fun put_MinPasswordAge(lnMinPasswordAge: Int): Int
    fun get_MaxPasswordAge(retval: COpaquePointer?): Int
    fun put_MaxPasswordAge(lnMaxPasswordAge: Int): Int
    fun get_MaxBadPasswordsAllowed(retval: COpaquePointer?): Int
    fun put_MaxBadPasswordsAllowed(lnMaxBadPasswordsAllowed: Int): Int
    fun get_PasswordHistoryLength(retval: COpaquePointer?): Int
    fun put_PasswordHistoryLength(lnPasswordHistoryLength: Int): Int
    fun get_PasswordAttributes(retval: COpaquePointer?): Int
    fun put_PasswordAttributes(lnPasswordAttributes: Int): Int
    fun get_AutoUnlockInterval(retval: COpaquePointer?): Int
    fun put_AutoUnlockInterval(lnAutoUnlockInterval: Int): Int
    fun get_LockoutObservationInterval(retval: COpaquePointer?): Int
    fun put_LockoutObservationInterval(lnLockoutObservationInterval: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4c220u, 0xfd16u, 0x11ceu, 0xabc402608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4c220u, 0xfd16u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_IsWorkgroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_MinPasswordLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_MinPasswordLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_MinPasswordAge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_MinPasswordAge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_MaxPasswordAge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_MaxPasswordAge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_MaxBadPasswordsAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_MaxBadPasswordsAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_PasswordHistoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_PasswordHistoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_PasswordAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_PasswordAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_AutoUnlockInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_AutoUnlockInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsDomainImpl).get_LockoutObservationInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsDomainImpl).put_LockoutObservationInterval(a0) } },
            ))
        }
    }
}

private fun abiIADsEmail_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsEmail_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsEmail_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsEmail_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsEmail(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(retval: CPointer<*>?): Int = checkHresult(abiIADsEmail_7(ptr, retval))
    fun get_Type(retval: CValuesRef<*>?): Int = memScoped { get_Type(retval?.getPointer(this)) }
    fun put_Type(lnType: Int): Int = checkHresult(abiIADsEmail_8(ptr, lnType))
    fun get_Address(retval: CPointer<*>?): Int = checkHresult(abiIADsEmail_9(ptr, retval))
    fun get_Address(retval: CValuesRef<*>?): Int = memScoped { get_Address(retval?.getPointer(this)) }
    fun put_Address(bstrAddress: CPointer<*>?): Int = checkHresult(abiIADsEmail_10(ptr, bstrAddress))
    fun put_Address(bstrAddress: CValuesRef<*>?): Int = memScoped { put_Address(bstrAddress?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97af011au, 0x478eu, 0x11d1u, 0xa3b400c04fb950dcuL)
    }
}

interface IADsEmailImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(retval: COpaquePointer?): Int
    fun put_Type(lnType: Int): Int
    fun get_Address(retval: COpaquePointer?): Int
    fun put_Address(bstrAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97af011au, 0x478eu, 0x11d1u, 0xa3b400c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97af011au, 0x478eu, 0x11d1u, 0xa3b400c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsEmailImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).get_Address(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsEmailImpl).put_Address(a0) } },
            ))
        }
    }
}

private fun abiIADsExtension_3(self: COpaquePointer?, a0: UInt, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsExtension_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIADsExtension_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: UShort, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

open class IADsExtension(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Operate(dwCode: UInt, varData1: CValue<windows.win32.system.variant.VARIANT>, varData2: CValue<windows.win32.system.variant.VARIANT>, varData3: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsExtension_3(ptr, dwCode, varData1, varData2, varData3))
    fun PrivateGetIDsOfNames(riid: CPointer<*>?, rgszNames: CPointer<*>?, cNames: UInt, lcid: UInt, rgDispid: CPointer<*>?): Int = checkHresult(abiIADsExtension_4(ptr, riid, rgszNames, cNames, lcid, rgDispid))
    fun PrivateGetIDsOfNames(riid: CValuesRef<*>?, rgszNames: CValuesRef<*>?, cNames: UInt, lcid: UInt, rgDispid: CValuesRef<*>?): Int = memScoped { PrivateGetIDsOfNames(riid?.getPointer(this), rgszNames?.getPointer(this), cNames, lcid, rgDispid?.getPointer(this)) }
    fun PrivateInvoke(dispidMember: Int, riid: CPointer<*>?, lcid: UInt, wFlags: UShort, pdispparams: CPointer<*>?, pvarResult: CPointer<*>?, pexcepinfo: CPointer<*>?, puArgErr: CPointer<*>?): Int = checkHresult(abiIADsExtension_5(ptr, dispidMember, riid, lcid, wFlags, pdispparams, pvarResult, pexcepinfo, puArgErr))
    fun PrivateInvoke(dispidMember: Int, riid: CValuesRef<*>?, lcid: UInt, wFlags: UShort, pdispparams: CValuesRef<*>?, pvarResult: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?, puArgErr: CValuesRef<*>?): Int = memScoped { PrivateInvoke(dispidMember, riid?.getPointer(this), lcid, wFlags, pdispparams?.getPointer(this), pvarResult?.getPointer(this), pexcepinfo?.getPointer(this), puArgErr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d35553cu, 0xd2b0u, 0x11d1u, 0xb17b0000f87593a0uL)
    }
}

interface IADsExtensionImpl {
    fun PrivateGetIDsOfNames(riid: COpaquePointer?, rgszNames: COpaquePointer?, cNames: UInt, lcid: UInt, rgDispid: COpaquePointer?): Int
    fun PrivateInvoke(dispidMember: Int, riid: COpaquePointer?, lcid: UInt, wFlags: UShort, pdispparams: COpaquePointer?, pvarResult: COpaquePointer?, pexcepinfo: COpaquePointer?, puArgErr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d35553cu, 0xd2b0u, 0x11d1u, 0xb17b0000f87593a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d35553cu, 0xd2b0u, 0x11d1u, 0xb17b0000f87593a0uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsExtensionImpl).PrivateGetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsExtensionImpl).PrivateInvoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIADsFaxNumber_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFaxNumber_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFaxNumber_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFaxNumber_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsFaxNumber(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_TelephoneNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsFaxNumber_7(ptr, retval))
    fun get_TelephoneNumber(retval: CValuesRef<*>?): Int = memScoped { get_TelephoneNumber(retval?.getPointer(this)) }
    fun put_TelephoneNumber(bstrTelephoneNumber: CPointer<*>?): Int = checkHresult(abiIADsFaxNumber_8(ptr, bstrTelephoneNumber))
    fun put_TelephoneNumber(bstrTelephoneNumber: CValuesRef<*>?): Int = memScoped { put_TelephoneNumber(bstrTelephoneNumber?.getPointer(this)) }
    fun get_Parameters(retval: CPointer<*>?): Int = checkHresult(abiIADsFaxNumber_9(ptr, retval))
    fun get_Parameters(retval: CValuesRef<*>?): Int = memScoped { get_Parameters(retval?.getPointer(this)) }
    fun put_Parameters(vParameters: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsFaxNumber_10(ptr, vParameters))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa910dea9u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)
    }
}

interface IADsFaxNumberImpl : windows.win32.system.com.IDispatchImpl {
    fun get_TelephoneNumber(retval: COpaquePointer?): Int
    fun put_TelephoneNumber(bstrTelephoneNumber: COpaquePointer?): Int
    fun get_Parameters(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa910dea9u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa910dea9u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).get_TelephoneNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).put_TelephoneNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFaxNumberImpl).get_Parameters(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsFileService_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileService_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileService_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileService_47(self: COpaquePointer?, a0: Int): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsFileService(ptr: COpaquePointer) : IADsService(ptr) {
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsFileService_44(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsFileService_45(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_MaxUserCount(retval: CPointer<*>?): Int = checkHresult(abiIADsFileService_46(ptr, retval))
    fun get_MaxUserCount(retval: CValuesRef<*>?): Int = memScoped { get_MaxUserCount(retval?.getPointer(this)) }
    fun put_MaxUserCount(lnMaxUserCount: Int): Int = checkHresult(abiIADsFileService_47(ptr, lnMaxUserCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa89d1900u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)
    }
}

interface IADsFileServiceImpl : IADsServiceImpl {
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_MaxUserCount(retval: COpaquePointer?): Int
    fun put_MaxUserCount(lnMaxUserCount: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa89d1900u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa89d1900u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL), guidOf(0x68af66e0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_HostComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_HostComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_ServiceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsFileServiceImpl).put_ServiceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_StartType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsFileServiceImpl).put_StartType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_StartupParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_StartupParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_ErrorControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsFileServiceImpl).put_ErrorControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_LoadOrderGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_LoadOrderGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_ServiceAccountName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_ServiceAccountName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_ServiceAccountPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_ServiceAccountPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Dependencies(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceImpl).get_MaxUserCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsFileServiceImpl).put_MaxUserCount(a0) } },
            ))
        }
    }
}

private fun abiIADsFileServiceOperations_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileServiceOperations_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsFileServiceOperations(ptr: COpaquePointer) : IADsServiceOperations(ptr) {
    fun Sessions(ppSessions: CPointer<*>?): Int = checkHresult(abiIADsFileServiceOperations_26(ptr, ppSessions))
    fun Sessions(ppSessions: CValuesRef<*>?): Int = memScoped { Sessions(ppSessions?.getPointer(this)) }
    fun Resources(ppResources: CPointer<*>?): Int = checkHresult(abiIADsFileServiceOperations_27(ptr, ppResources))
    fun Resources(ppResources: CValuesRef<*>?): Int = memScoped { Resources(ppResources?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa02ded10u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)
    }
}

interface IADsFileServiceOperationsImpl : IADsServiceOperationsImpl {
    fun Sessions(ppSessions: COpaquePointer?): Int
    fun Resources(ppResources: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa02ded10u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa02ded10u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL), guidOf(0x5d7b33f0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Continue() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).SetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Sessions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileServiceOperationsImpl).Resources(a0) } },
            ))
        }
    }
}

private fun abiIADsFileShare_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsFileShare_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsFileShare(ptr: COpaquePointer) : IADs(ptr) {
    fun get_CurrentUserCount(retval: CPointer<*>?): Int = checkHresult(abiIADsFileShare_20(ptr, retval))
    fun get_CurrentUserCount(retval: CValuesRef<*>?): Int = memScoped { get_CurrentUserCount(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsFileShare_21(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsFileShare_22(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_HostComputer(retval: CPointer<*>?): Int = checkHresult(abiIADsFileShare_23(ptr, retval))
    fun get_HostComputer(retval: CValuesRef<*>?): Int = memScoped { get_HostComputer(retval?.getPointer(this)) }
    fun put_HostComputer(bstrHostComputer: CPointer<*>?): Int = checkHresult(abiIADsFileShare_24(ptr, bstrHostComputer))
    fun put_HostComputer(bstrHostComputer: CValuesRef<*>?): Int = memScoped { put_HostComputer(bstrHostComputer?.getPointer(this)) }
    fun get_Path(retval: CPointer<*>?): Int = checkHresult(abiIADsFileShare_25(ptr, retval))
    fun get_Path(retval: CValuesRef<*>?): Int = memScoped { get_Path(retval?.getPointer(this)) }
    fun put_Path(bstrPath: CPointer<*>?): Int = checkHresult(abiIADsFileShare_26(ptr, bstrPath))
    fun put_Path(bstrPath: CValuesRef<*>?): Int = memScoped { put_Path(bstrPath?.getPointer(this)) }
    fun get_MaxUserCount(retval: CPointer<*>?): Int = checkHresult(abiIADsFileShare_27(ptr, retval))
    fun get_MaxUserCount(retval: CValuesRef<*>?): Int = memScoped { get_MaxUserCount(retval?.getPointer(this)) }
    fun put_MaxUserCount(lnMaxUserCount: Int): Int = checkHresult(abiIADsFileShare_28(ptr, lnMaxUserCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb6dcaf0u, 0x4b83u, 0x11cfu, 0xa99500aa006bc149uL)
    }
}

interface IADsFileShareImpl : IADsImpl {
    fun get_CurrentUserCount(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_HostComputer(retval: COpaquePointer?): Int
    fun put_HostComputer(bstrHostComputer: COpaquePointer?): Int
    fun get_Path(retval: COpaquePointer?): Int
    fun put_Path(bstrPath: COpaquePointer?): Int
    fun get_MaxUserCount(retval: COpaquePointer?): Int
    fun put_MaxUserCount(lnMaxUserCount: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb6dcaf0u, 0x4b83u, 0x11cfu, 0xa99500aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeb6dcaf0u, 0x4b83u, 0x11cfu, 0xa99500aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_CurrentUserCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_HostComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).put_HostComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).put_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsFileShareImpl).get_MaxUserCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsFileShareImpl).put_MaxUserCount(a0) } },
            ))
        }
    }
}

private fun abiIADsGroup_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsGroup_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsGroup_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsGroup_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIADsGroup_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsGroup_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsGroup(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsGroup_20(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsGroup_21(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun Members(ppMembers: CPointer<*>?): Int = checkHresult(abiIADsGroup_22(ptr, ppMembers))
    fun Members(ppMembers: CValuesRef<*>?): Int = memScoped { Members(ppMembers?.getPointer(this)) }
    fun IsMember(bstrMember: CPointer<*>?, bMember: CPointer<*>?): Int = checkHresult(abiIADsGroup_23(ptr, bstrMember, bMember))
    fun IsMember(bstrMember: CValuesRef<*>?, bMember: CValuesRef<*>?): Int = memScoped { IsMember(bstrMember?.getPointer(this), bMember?.getPointer(this)) }
    fun Add(bstrNewItem: CPointer<*>?): Int = checkHresult(abiIADsGroup_24(ptr, bstrNewItem))
    fun Add(bstrNewItem: CValuesRef<*>?): Int = memScoped { Add(bstrNewItem?.getPointer(this)) }
    fun Remove(bstrItemToBeRemoved: CPointer<*>?): Int = checkHresult(abiIADsGroup_25(ptr, bstrItemToBeRemoved))
    fun Remove(bstrItemToBeRemoved: CValuesRef<*>?): Int = memScoped { Remove(bstrItemToBeRemoved?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27636b00u, 0x410fu, 0x11cfu, 0xb1ff02608c9e7553uL)
    }
}

interface IADsGroupImpl : IADsImpl {
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun Members(ppMembers: COpaquePointer?): Int
    fun IsMember(bstrMember: COpaquePointer?, bMember: COpaquePointer?): Int
    fun Add(bstrNewItem: COpaquePointer?): Int
    fun Remove(bstrItemToBeRemoved: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27636b00u, 0x410fu, 0x11cfu, 0xb1ff02608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27636b00u, 0x410fu, 0x11cfu, 0xb1ff02608c9e7553uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).IsMember(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsGroupImpl).Remove(a0) } },
            ))
        }
    }
}

private fun abiIADsHold_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsHold_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsHold_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsHold_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsHold(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ObjectName(retval: CPointer<*>?): Int = checkHresult(abiIADsHold_7(ptr, retval))
    fun get_ObjectName(retval: CValuesRef<*>?): Int = memScoped { get_ObjectName(retval?.getPointer(this)) }
    fun put_ObjectName(bstrObjectName: CPointer<*>?): Int = checkHresult(abiIADsHold_8(ptr, bstrObjectName))
    fun put_ObjectName(bstrObjectName: CValuesRef<*>?): Int = memScoped { put_ObjectName(bstrObjectName?.getPointer(this)) }
    fun get_Amount(retval: CPointer<*>?): Int = checkHresult(abiIADsHold_9(ptr, retval))
    fun get_Amount(retval: CValuesRef<*>?): Int = memScoped { get_Amount(retval?.getPointer(this)) }
    fun put_Amount(lnAmount: Int): Int = checkHresult(abiIADsHold_10(ptr, lnAmount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3eb3b37u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsHoldImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ObjectName(retval: COpaquePointer?): Int
    fun put_ObjectName(bstrObjectName: COpaquePointer?): Int
    fun get_Amount(retval: COpaquePointer?): Int
    fun put_Amount(lnAmount: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3eb3b37u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb3eb3b37u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).get_ObjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).put_ObjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsHoldImpl).get_Amount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsHoldImpl).put_Amount(a0) } },
            ))
        }
    }
}

private fun abiIADsLargeInteger_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLargeInteger_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsLargeInteger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLargeInteger_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsLargeInteger(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_HighPart(retval: CPointer<*>?): Int = checkHresult(abiIADsLargeInteger_7(ptr, retval))
    fun get_HighPart(retval: CValuesRef<*>?): Int = memScoped { get_HighPart(retval?.getPointer(this)) }
    fun put_HighPart(lnHighPart: Int): Int = checkHresult(abiIADsLargeInteger_8(ptr, lnHighPart))
    fun get_LowPart(retval: CPointer<*>?): Int = checkHresult(abiIADsLargeInteger_9(ptr, retval))
    fun get_LowPart(retval: CValuesRef<*>?): Int = memScoped { get_LowPart(retval?.getPointer(this)) }
    fun put_LowPart(lnLowPart: Int): Int = checkHresult(abiIADsLargeInteger_10(ptr, lnLowPart))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9068270bu, 0x939u, 0x11d1u, 0x8be100c04fd8d503uL)
    }
}

interface IADsLargeIntegerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_HighPart(retval: COpaquePointer?): Int
    fun put_HighPart(lnHighPart: Int): Int
    fun get_LowPart(retval: COpaquePointer?): Int
    fun put_LowPart(lnLowPart: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9068270bu, 0x939u, 0x11d1u, 0x8be100c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9068270bu, 0x939u, 0x11d1u, 0x8be100c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLargeIntegerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsLargeIntegerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsLargeIntegerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsLargeIntegerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLargeIntegerImpl).get_HighPart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsLargeIntegerImpl).put_HighPart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLargeIntegerImpl).get_LowPart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsLargeIntegerImpl).put_LowPart(a0) } },
            ))
        }
    }
}

private fun abiIADsLocality_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsLocality_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsLocality(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsLocality_20(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsLocality_21(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_LocalityName(retval: CPointer<*>?): Int = checkHresult(abiIADsLocality_22(ptr, retval))
    fun get_LocalityName(retval: CValuesRef<*>?): Int = memScoped { get_LocalityName(retval?.getPointer(this)) }
    fun put_LocalityName(bstrLocalityName: CPointer<*>?): Int = checkHresult(abiIADsLocality_23(ptr, bstrLocalityName))
    fun put_LocalityName(bstrLocalityName: CValuesRef<*>?): Int = memScoped { put_LocalityName(bstrLocalityName?.getPointer(this)) }
    fun get_PostalAddress(retval: CPointer<*>?): Int = checkHresult(abiIADsLocality_24(ptr, retval))
    fun get_PostalAddress(retval: CValuesRef<*>?): Int = memScoped { get_PostalAddress(retval?.getPointer(this)) }
    fun put_PostalAddress(bstrPostalAddress: CPointer<*>?): Int = checkHresult(abiIADsLocality_25(ptr, bstrPostalAddress))
    fun put_PostalAddress(bstrPostalAddress: CValuesRef<*>?): Int = memScoped { put_PostalAddress(bstrPostalAddress?.getPointer(this)) }
    fun get_SeeAlso(retval: CPointer<*>?): Int = checkHresult(abiIADsLocality_26(ptr, retval))
    fun get_SeeAlso(retval: CValuesRef<*>?): Int = memScoped { get_SeeAlso(retval?.getPointer(this)) }
    fun put_SeeAlso(vSeeAlso: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsLocality_27(ptr, vSeeAlso))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa05e03a2u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL)
    }
}

interface IADsLocalityImpl : IADsImpl {
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_LocalityName(retval: COpaquePointer?): Int
    fun put_LocalityName(bstrLocalityName: COpaquePointer?): Int
    fun get_PostalAddress(retval: COpaquePointer?): Int
    fun put_PostalAddress(bstrPostalAddress: COpaquePointer?): Int
    fun get_SeeAlso(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa05e03a2u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa05e03a2u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_LocalityName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).put_LocalityName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_PostalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).put_PostalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsLocalityImpl).get_SeeAlso(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsMembers_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsMembers_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsMembers_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsMembers_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsMembers(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIADsMembers_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumerator: CPointer<*>?): Int = checkHresult(abiIADsMembers_8(ptr, ppEnumerator))
    fun get__NewEnum(ppEnumerator: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumerator?.getPointer(this)) }
    fun get_Filter(pvFilter: CPointer<*>?): Int = checkHresult(abiIADsMembers_9(ptr, pvFilter))
    fun get_Filter(pvFilter: CValuesRef<*>?): Int = memScoped { get_Filter(pvFilter?.getPointer(this)) }
    fun put_Filter(pvFilter: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsMembers_10(ptr, pvFilter))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x451a0030u, 0x72ecu, 0x11cfu, 0xb03b00aa006e0975uL)
    }
}

interface IADsMembersImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumerator: COpaquePointer?): Int
    fun get_Filter(pvFilter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x451a0030u, 0x72ecu, 0x11cfu, 0xb03b00aa006e0975uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x451a0030u, 0x72ecu, 0x11cfu, 0xb03b00aa006e0975uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsMembersImpl).get_Filter(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsNameTranslate_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsNameTranslate_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIADsNameTranslate_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIADsNameTranslate_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIADsNameTranslate_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIADsNameTranslate_12(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsNameTranslate_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IADsNameTranslate(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_ChaseReferral(lnChaseReferral: Int): Int = checkHresult(abiIADsNameTranslate_7(ptr, lnChaseReferral))
    fun Init(lnSetType: Int, bstrADsPath: CPointer<*>?): Int = checkHresult(abiIADsNameTranslate_8(ptr, lnSetType, bstrADsPath))
    fun Init(lnSetType: Int, bstrADsPath: CValuesRef<*>?): Int = memScoped { Init(lnSetType, bstrADsPath?.getPointer(this)) }
    fun InitEx(lnSetType: Int, bstrADsPath: CPointer<*>?, bstrUserID: CPointer<*>?, bstrDomain: CPointer<*>?, bstrPassword: CPointer<*>?): Int = checkHresult(abiIADsNameTranslate_9(ptr, lnSetType, bstrADsPath, bstrUserID, bstrDomain, bstrPassword))
    fun InitEx(lnSetType: Int, bstrADsPath: CValuesRef<*>?, bstrUserID: CValuesRef<*>?, bstrDomain: CValuesRef<*>?, bstrPassword: CValuesRef<*>?): Int = memScoped { InitEx(lnSetType, bstrADsPath?.getPointer(this), bstrUserID?.getPointer(this), bstrDomain?.getPointer(this), bstrPassword?.getPointer(this)) }
    fun Set(lnSetType: Int, bstrADsPath: CPointer<*>?): Int = checkHresult(abiIADsNameTranslate_10(ptr, lnSetType, bstrADsPath))
    fun Set(lnSetType: Int, bstrADsPath: CValuesRef<*>?): Int = memScoped { Set(lnSetType, bstrADsPath?.getPointer(this)) }
    fun Get(lnFormatType: Int, pbstrADsPath: CPointer<*>?): Int = checkHresult(abiIADsNameTranslate_11(ptr, lnFormatType, pbstrADsPath))
    fun Get(lnFormatType: Int, pbstrADsPath: CValuesRef<*>?): Int = memScoped { Get(lnFormatType, pbstrADsPath?.getPointer(this)) }
    fun SetEx(lnFormatType: Int, pvar: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsNameTranslate_12(ptr, lnFormatType, pvar))
    fun GetEx(lnFormatType: Int, pvar: CPointer<*>?): Int = checkHresult(abiIADsNameTranslate_13(ptr, lnFormatType, pvar))
    fun GetEx(lnFormatType: Int, pvar: CValuesRef<*>?): Int = memScoped { GetEx(lnFormatType, pvar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1b272a3u, 0x3625u, 0x11d1u, 0xa3a400c04fb950dcuL)
    }
}

interface IADsNameTranslateImpl : windows.win32.system.com.IDispatchImpl {
    fun put_ChaseReferral(lnChaseReferral: Int): Int
    fun Init(lnSetType: Int, bstrADsPath: COpaquePointer?): Int
    fun InitEx(lnSetType: Int, bstrADsPath: COpaquePointer?, bstrUserID: COpaquePointer?, bstrDomain: COpaquePointer?, bstrPassword: COpaquePointer?): Int
    fun Set(lnSetType: Int, bstrADsPath: COpaquePointer?): Int
    fun Get(lnFormatType: Int, pbstrADsPath: COpaquePointer?): Int
    fun GetEx(lnFormatType: Int, pvar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1b272a3u, 0x3625u, 0x11d1u, 0xa3a400c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb1b272a3u, 0x3625u, 0x11d1u, 0xa3a400c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsNameTranslateImpl).put_ChaseReferral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).Init(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).InitEx(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).Set(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsNameTranslateImpl).GetEx(a0, a1) } },
            ))
        }
    }
}

private fun abiIADsNamespaces_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsNamespaces_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsNamespaces(ptr: COpaquePointer) : IADs(ptr) {
    fun get_DefaultContainer(retval: CPointer<*>?): Int = checkHresult(abiIADsNamespaces_20(ptr, retval))
    fun get_DefaultContainer(retval: CValuesRef<*>?): Int = memScoped { get_DefaultContainer(retval?.getPointer(this)) }
    fun put_DefaultContainer(bstrDefaultContainer: CPointer<*>?): Int = checkHresult(abiIADsNamespaces_21(ptr, bstrDefaultContainer))
    fun put_DefaultContainer(bstrDefaultContainer: CValuesRef<*>?): Int = memScoped { put_DefaultContainer(bstrDefaultContainer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b96ba0u, 0xb330u, 0x11cfu, 0xa9ad00aa006bc149uL)
    }
}

interface IADsNamespacesImpl : IADsImpl {
    fun get_DefaultContainer(retval: COpaquePointer?): Int
    fun put_DefaultContainer(bstrDefaultContainer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b96ba0u, 0xb330u, 0x11cfu, 0xa9ad00aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28b96ba0u, 0xb330u, 0x11cfu, 0xa9ad00aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).get_DefaultContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNamespacesImpl).put_DefaultContainer(a0) } },
            ))
        }
    }
}

private fun abiIADsNetAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsNetAddress_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsNetAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsNetAddress_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsNetAddress(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AddressType(retval: CPointer<*>?): Int = checkHresult(abiIADsNetAddress_7(ptr, retval))
    fun get_AddressType(retval: CValuesRef<*>?): Int = memScoped { get_AddressType(retval?.getPointer(this)) }
    fun put_AddressType(lnAddressType: Int): Int = checkHresult(abiIADsNetAddress_8(ptr, lnAddressType))
    fun get_Address(retval: CPointer<*>?): Int = checkHresult(abiIADsNetAddress_9(ptr, retval))
    fun get_Address(retval: CValuesRef<*>?): Int = memScoped { get_Address(retval?.getPointer(this)) }
    fun put_Address(vAddress: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsNetAddress_10(ptr, vAddress))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb21a50a9u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsNetAddressImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AddressType(retval: COpaquePointer?): Int
    fun put_AddressType(lnAddressType: Int): Int
    fun get_Address(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb21a50a9u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb21a50a9u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNetAddressImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsNetAddressImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsNetAddressImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsNetAddressImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNetAddressImpl).get_AddressType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsNetAddressImpl).put_AddressType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsNetAddressImpl).get_Address(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsO_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsO_31(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsO(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsO_20(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsO_21(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_LocalityName(retval: CPointer<*>?): Int = checkHresult(abiIADsO_22(ptr, retval))
    fun get_LocalityName(retval: CValuesRef<*>?): Int = memScoped { get_LocalityName(retval?.getPointer(this)) }
    fun put_LocalityName(bstrLocalityName: CPointer<*>?): Int = checkHresult(abiIADsO_23(ptr, bstrLocalityName))
    fun put_LocalityName(bstrLocalityName: CValuesRef<*>?): Int = memScoped { put_LocalityName(bstrLocalityName?.getPointer(this)) }
    fun get_PostalAddress(retval: CPointer<*>?): Int = checkHresult(abiIADsO_24(ptr, retval))
    fun get_PostalAddress(retval: CValuesRef<*>?): Int = memScoped { get_PostalAddress(retval?.getPointer(this)) }
    fun put_PostalAddress(bstrPostalAddress: CPointer<*>?): Int = checkHresult(abiIADsO_25(ptr, bstrPostalAddress))
    fun put_PostalAddress(bstrPostalAddress: CValuesRef<*>?): Int = memScoped { put_PostalAddress(bstrPostalAddress?.getPointer(this)) }
    fun get_TelephoneNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsO_26(ptr, retval))
    fun get_TelephoneNumber(retval: CValuesRef<*>?): Int = memScoped { get_TelephoneNumber(retval?.getPointer(this)) }
    fun put_TelephoneNumber(bstrTelephoneNumber: CPointer<*>?): Int = checkHresult(abiIADsO_27(ptr, bstrTelephoneNumber))
    fun put_TelephoneNumber(bstrTelephoneNumber: CValuesRef<*>?): Int = memScoped { put_TelephoneNumber(bstrTelephoneNumber?.getPointer(this)) }
    fun get_FaxNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsO_28(ptr, retval))
    fun get_FaxNumber(retval: CValuesRef<*>?): Int = memScoped { get_FaxNumber(retval?.getPointer(this)) }
    fun put_FaxNumber(bstrFaxNumber: CPointer<*>?): Int = checkHresult(abiIADsO_29(ptr, bstrFaxNumber))
    fun put_FaxNumber(bstrFaxNumber: CValuesRef<*>?): Int = memScoped { put_FaxNumber(bstrFaxNumber?.getPointer(this)) }
    fun get_SeeAlso(retval: CPointer<*>?): Int = checkHresult(abiIADsO_30(ptr, retval))
    fun get_SeeAlso(retval: CValuesRef<*>?): Int = memScoped { get_SeeAlso(retval?.getPointer(this)) }
    fun put_SeeAlso(vSeeAlso: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsO_31(ptr, vSeeAlso))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1cd2dc6u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL)
    }
}

interface IADsOImpl : IADsImpl {
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_LocalityName(retval: COpaquePointer?): Int
    fun put_LocalityName(bstrLocalityName: COpaquePointer?): Int
    fun get_PostalAddress(retval: COpaquePointer?): Int
    fun put_PostalAddress(bstrPostalAddress: COpaquePointer?): Int
    fun get_TelephoneNumber(retval: COpaquePointer?): Int
    fun put_TelephoneNumber(bstrTelephoneNumber: COpaquePointer?): Int
    fun get_FaxNumber(retval: COpaquePointer?): Int
    fun put_FaxNumber(bstrFaxNumber: COpaquePointer?): Int
    fun get_SeeAlso(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1cd2dc6u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1cd2dc6u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsOImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsOImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsOImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsOImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsOImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsOImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsOImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_LocalityName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).put_LocalityName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_PostalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).put_PostalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_TelephoneNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).put_TelephoneNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).put_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOImpl).get_SeeAlso(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsOU_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_31(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsOU_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOU_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsOU(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_20(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsOU_21(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_LocalityName(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_22(ptr, retval))
    fun get_LocalityName(retval: CValuesRef<*>?): Int = memScoped { get_LocalityName(retval?.getPointer(this)) }
    fun put_LocalityName(bstrLocalityName: CPointer<*>?): Int = checkHresult(abiIADsOU_23(ptr, bstrLocalityName))
    fun put_LocalityName(bstrLocalityName: CValuesRef<*>?): Int = memScoped { put_LocalityName(bstrLocalityName?.getPointer(this)) }
    fun get_PostalAddress(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_24(ptr, retval))
    fun get_PostalAddress(retval: CValuesRef<*>?): Int = memScoped { get_PostalAddress(retval?.getPointer(this)) }
    fun put_PostalAddress(bstrPostalAddress: CPointer<*>?): Int = checkHresult(abiIADsOU_25(ptr, bstrPostalAddress))
    fun put_PostalAddress(bstrPostalAddress: CValuesRef<*>?): Int = memScoped { put_PostalAddress(bstrPostalAddress?.getPointer(this)) }
    fun get_TelephoneNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_26(ptr, retval))
    fun get_TelephoneNumber(retval: CValuesRef<*>?): Int = memScoped { get_TelephoneNumber(retval?.getPointer(this)) }
    fun put_TelephoneNumber(bstrTelephoneNumber: CPointer<*>?): Int = checkHresult(abiIADsOU_27(ptr, bstrTelephoneNumber))
    fun put_TelephoneNumber(bstrTelephoneNumber: CValuesRef<*>?): Int = memScoped { put_TelephoneNumber(bstrTelephoneNumber?.getPointer(this)) }
    fun get_FaxNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_28(ptr, retval))
    fun get_FaxNumber(retval: CValuesRef<*>?): Int = memScoped { get_FaxNumber(retval?.getPointer(this)) }
    fun put_FaxNumber(bstrFaxNumber: CPointer<*>?): Int = checkHresult(abiIADsOU_29(ptr, bstrFaxNumber))
    fun put_FaxNumber(bstrFaxNumber: CValuesRef<*>?): Int = memScoped { put_FaxNumber(bstrFaxNumber?.getPointer(this)) }
    fun get_SeeAlso(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_30(ptr, retval))
    fun get_SeeAlso(retval: CValuesRef<*>?): Int = memScoped { get_SeeAlso(retval?.getPointer(this)) }
    fun put_SeeAlso(vSeeAlso: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsOU_31(ptr, vSeeAlso))
    fun get_BusinessCategory(retval: CPointer<*>?): Int = checkHresult(abiIADsOU_32(ptr, retval))
    fun get_BusinessCategory(retval: CValuesRef<*>?): Int = memScoped { get_BusinessCategory(retval?.getPointer(this)) }
    fun put_BusinessCategory(bstrBusinessCategory: CPointer<*>?): Int = checkHresult(abiIADsOU_33(ptr, bstrBusinessCategory))
    fun put_BusinessCategory(bstrBusinessCategory: CValuesRef<*>?): Int = memScoped { put_BusinessCategory(bstrBusinessCategory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2f733b8u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL)
    }
}

interface IADsOUImpl : IADsImpl {
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_LocalityName(retval: COpaquePointer?): Int
    fun put_LocalityName(bstrLocalityName: COpaquePointer?): Int
    fun get_PostalAddress(retval: COpaquePointer?): Int
    fun put_PostalAddress(bstrPostalAddress: COpaquePointer?): Int
    fun get_TelephoneNumber(retval: COpaquePointer?): Int
    fun put_TelephoneNumber(bstrTelephoneNumber: COpaquePointer?): Int
    fun get_FaxNumber(retval: COpaquePointer?): Int
    fun put_FaxNumber(bstrFaxNumber: COpaquePointer?): Int
    fun get_SeeAlso(retval: COpaquePointer?): Int
    fun get_BusinessCategory(retval: COpaquePointer?): Int
    fun put_BusinessCategory(bstrBusinessCategory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2f733b8u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2f733b8u, 0xeffeu, 0x11cfu, 0x8abc00c04fd8d503uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_LocalityName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).put_LocalityName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_PostalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).put_PostalAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_TelephoneNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).put_TelephoneNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).put_FaxNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_SeeAlso(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).get_BusinessCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOUImpl).put_BusinessCategory(a0) } },
            ))
        }
    }
}

private fun abiIADsObjectOptions_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIADsObjectOptions_8(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsObjectOptions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetOption(lnOption: Int, pvValue: CPointer<*>?): Int = checkHresult(abiIADsObjectOptions_7(ptr, lnOption, pvValue))
    fun GetOption(lnOption: Int, pvValue: CValuesRef<*>?): Int = memScoped { GetOption(lnOption, pvValue?.getPointer(this)) }
    fun SetOption(lnOption: Int, vValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsObjectOptions_8(ptr, lnOption, vValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46f14fdau, 0x232bu, 0x11d1u, 0xa80800c04fd8d5a8uL)
    }
}

interface IADsObjectOptionsImpl : windows.win32.system.com.IDispatchImpl {
    fun GetOption(lnOption: Int, pvValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46f14fdau, 0x232bu, 0x11d1u, 0xa80800c04fd8d5a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46f14fdau, 0x232bu, 0x11d1u, 0xa80800c04fd8d5a8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsObjectOptionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsObjectOptionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsObjectOptionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsObjectOptionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsObjectOptionsImpl).GetOption(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIADsOctetList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsOctetList_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsOctetList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_OctetList(retval: CPointer<*>?): Int = checkHresult(abiIADsOctetList_7(ptr, retval))
    fun get_OctetList(retval: CValuesRef<*>?): Int = memScoped { get_OctetList(retval?.getPointer(this)) }
    fun put_OctetList(vOctetList: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsOctetList_8(ptr, vOctetList))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b28b80fu, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)
    }
}

interface IADsOctetListImpl : windows.win32.system.com.IDispatchImpl {
    fun get_OctetList(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b28b80fu, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7b28b80fu, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOctetListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsOctetListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsOctetListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsOctetListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOctetListImpl).get_OctetList(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsOpenDSObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

open class IADsOpenDSObject(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OpenDSObject(lpszDNName: CPointer<*>?, lpszUserName: CPointer<*>?, lpszPassword: CPointer<*>?, lnReserved: Int, ppOleDsObj: CPointer<*>?): Int = checkHresult(abiIADsOpenDSObject_7(ptr, lpszDNName, lpszUserName, lpszPassword, lnReserved, ppOleDsObj))
    fun OpenDSObject(lpszDNName: CValuesRef<*>?, lpszUserName: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, lnReserved: Int, ppOleDsObj: CValuesRef<*>?): Int = memScoped { OpenDSObject(lpszDNName?.getPointer(this), lpszUserName?.getPointer(this), lpszPassword?.getPointer(this), lnReserved, ppOleDsObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddf2891eu, 0xf9cu, 0x11d0u, 0x8ad400c04fd8d503uL)
    }
}

interface IADsOpenDSObjectImpl : windows.win32.system.com.IDispatchImpl {
    fun OpenDSObject(lpszDNName: COpaquePointer?, lpszUserName: COpaquePointer?, lpszPassword: COpaquePointer?, lnReserved: Int, ppOleDsObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddf2891eu, 0xf9cu, 0x11d0u, 0x8ad400c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xddf2891eu, 0xf9cu, 0x11d0u, 0x8ad400c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsOpenDSObjectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsOpenDSObjectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsOpenDSObjectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsOpenDSObjectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IADsOpenDSObjectImpl).OpenDSObject(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIADsPath_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPath_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPath_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPath_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPath_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPath_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsPath(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(retval: CPointer<*>?): Int = checkHresult(abiIADsPath_7(ptr, retval))
    fun get_Type(retval: CValuesRef<*>?): Int = memScoped { get_Type(retval?.getPointer(this)) }
    fun put_Type(lnType: Int): Int = checkHresult(abiIADsPath_8(ptr, lnType))
    fun get_VolumeName(retval: CPointer<*>?): Int = checkHresult(abiIADsPath_9(ptr, retval))
    fun get_VolumeName(retval: CValuesRef<*>?): Int = memScoped { get_VolumeName(retval?.getPointer(this)) }
    fun put_VolumeName(bstrVolumeName: CPointer<*>?): Int = checkHresult(abiIADsPath_10(ptr, bstrVolumeName))
    fun put_VolumeName(bstrVolumeName: CValuesRef<*>?): Int = memScoped { put_VolumeName(bstrVolumeName?.getPointer(this)) }
    fun get_Path(retval: CPointer<*>?): Int = checkHresult(abiIADsPath_11(ptr, retval))
    fun get_Path(retval: CValuesRef<*>?): Int = memScoped { get_Path(retval?.getPointer(this)) }
    fun put_Path(bstrPath: CPointer<*>?): Int = checkHresult(abiIADsPath_12(ptr, bstrPath))
    fun put_Path(bstrPath: CValuesRef<*>?): Int = memScoped { put_Path(bstrPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb287fcd5u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsPathImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(retval: COpaquePointer?): Int
    fun put_Type(lnType: Int): Int
    fun get_VolumeName(retval: COpaquePointer?): Int
    fun put_VolumeName(bstrVolumeName: COpaquePointer?): Int
    fun get_Path(retval: COpaquePointer?): Int
    fun put_Path(bstrPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb287fcd5u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb287fcd5u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPathImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).put_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathImpl).put_Path(a0) } },
            ))
        }
    }
}

private fun abiIADsPathname_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIADsPathname_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPathname_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIADsPathname_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPathname_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIADsPathname_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPathname_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPathname_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPathname_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIADsPathname_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPathname_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsPathname(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Set(bstrADsPath: CPointer<*>?, lnSetType: Int): Int = checkHresult(abiIADsPathname_7(ptr, bstrADsPath, lnSetType))
    fun Set(bstrADsPath: CValuesRef<*>?, lnSetType: Int): Int = memScoped { Set(bstrADsPath?.getPointer(this), lnSetType) }
    fun SetDisplayType(lnDisplayType: Int): Int = checkHresult(abiIADsPathname_8(ptr, lnDisplayType))
    fun Retrieve(lnFormatType: Int, pbstrADsPath: CPointer<*>?): Int = checkHresult(abiIADsPathname_9(ptr, lnFormatType, pbstrADsPath))
    fun Retrieve(lnFormatType: Int, pbstrADsPath: CValuesRef<*>?): Int = memScoped { Retrieve(lnFormatType, pbstrADsPath?.getPointer(this)) }
    fun GetNumElements(plnNumPathElements: CPointer<*>?): Int = checkHresult(abiIADsPathname_10(ptr, plnNumPathElements))
    fun GetNumElements(plnNumPathElements: CValuesRef<*>?): Int = memScoped { GetNumElements(plnNumPathElements?.getPointer(this)) }
    fun GetElement(lnElementIndex: Int, pbstrElement: CPointer<*>?): Int = checkHresult(abiIADsPathname_11(ptr, lnElementIndex, pbstrElement))
    fun GetElement(lnElementIndex: Int, pbstrElement: CValuesRef<*>?): Int = memScoped { GetElement(lnElementIndex, pbstrElement?.getPointer(this)) }
    fun AddLeafElement(bstrLeafElement: CPointer<*>?): Int = checkHresult(abiIADsPathname_12(ptr, bstrLeafElement))
    fun AddLeafElement(bstrLeafElement: CValuesRef<*>?): Int = memScoped { AddLeafElement(bstrLeafElement?.getPointer(this)) }
    fun RemoveLeafElement(): Int = checkHresult(abiIADsPathname_13(ptr))
    fun CopyPath(ppAdsPath: CPointer<*>?): Int = checkHresult(abiIADsPathname_14(ptr, ppAdsPath))
    fun CopyPath(ppAdsPath: CValuesRef<*>?): Int = memScoped { CopyPath(ppAdsPath?.getPointer(this)) }
    fun GetEscapedElement(lnReserved: Int, bstrInStr: CPointer<*>?, pbstrOutStr: CPointer<*>?): Int = checkHresult(abiIADsPathname_15(ptr, lnReserved, bstrInStr, pbstrOutStr))
    fun GetEscapedElement(lnReserved: Int, bstrInStr: CValuesRef<*>?, pbstrOutStr: CValuesRef<*>?): Int = memScoped { GetEscapedElement(lnReserved, bstrInStr?.getPointer(this), pbstrOutStr?.getPointer(this)) }
    fun get_EscapedMode(retval: CPointer<*>?): Int = checkHresult(abiIADsPathname_16(ptr, retval))
    fun get_EscapedMode(retval: CValuesRef<*>?): Int = memScoped { get_EscapedMode(retval?.getPointer(this)) }
    fun put_EscapedMode(lnEscapedMode: Int): Int = checkHresult(abiIADsPathname_17(ptr, lnEscapedMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd592aed4u, 0xf420u, 0x11d0u, 0xa36e00c04fb950dcuL)
    }
}

interface IADsPathnameImpl : windows.win32.system.com.IDispatchImpl {
    fun Set(bstrADsPath: COpaquePointer?, lnSetType: Int): Int
    fun SetDisplayType(lnDisplayType: Int): Int
    fun Retrieve(lnFormatType: Int, pbstrADsPath: COpaquePointer?): Int
    fun GetNumElements(plnNumPathElements: COpaquePointer?): Int
    fun GetElement(lnElementIndex: Int, pbstrElement: COpaquePointer?): Int
    fun AddLeafElement(bstrLeafElement: COpaquePointer?): Int
    fun RemoveLeafElement(): Int
    fun CopyPath(ppAdsPath: COpaquePointer?): Int
    fun GetEscapedElement(lnReserved: Int, bstrInStr: COpaquePointer?, pbstrOutStr: COpaquePointer?): Int
    fun get_EscapedMode(retval: COpaquePointer?): Int
    fun put_EscapedMode(lnEscapedMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd592aed4u, 0xf420u, 0x11d0u, 0xa36e00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd592aed4u, 0xf420u, 0x11d0u, 0xa36e00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IADsPathnameImpl).Set(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPathnameImpl).SetDisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).Retrieve(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).GetNumElements(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).GetElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).AddLeafElement(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).RemoveLeafElement() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).CopyPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).GetEscapedElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPathnameImpl).get_EscapedMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPathnameImpl).put_EscapedMode(a0) } },
            ))
        }
    }
}

private fun abiIADsPostalAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPostalAddress_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsPostalAddress(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PostalAddress(retval: CPointer<*>?): Int = checkHresult(abiIADsPostalAddress_7(ptr, retval))
    fun get_PostalAddress(retval: CValuesRef<*>?): Int = memScoped { get_PostalAddress(retval?.getPointer(this)) }
    fun put_PostalAddress(vPostalAddress: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPostalAddress_8(ptr, vPostalAddress))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7adecf29u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)
    }
}

interface IADsPostalAddressImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PostalAddress(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7adecf29u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7adecf29u, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPostalAddressImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPostalAddressImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPostalAddressImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPostalAddressImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPostalAddressImpl).get_PostalAddress(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsPrintJob_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintJob_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_31(self: COpaquePointer?, a0: Double): Int = method(self, 31).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintJob_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_33(self: COpaquePointer?, a0: Double): Int = method(self, 33).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintJob_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJob_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsPrintJob(ptr: COpaquePointer) : IADs(ptr) {
    fun get_HostPrintQueue(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_20(ptr, retval))
    fun get_HostPrintQueue(retval: CValuesRef<*>?): Int = memScoped { get_HostPrintQueue(retval?.getPointer(this)) }
    fun get_User(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_21(ptr, retval))
    fun get_User(retval: CValuesRef<*>?): Int = memScoped { get_User(retval?.getPointer(this)) }
    fun get_UserPath(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_22(ptr, retval))
    fun get_UserPath(retval: CValuesRef<*>?): Int = memScoped { get_UserPath(retval?.getPointer(this)) }
    fun get_TimeSubmitted(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_23(ptr, retval))
    fun get_TimeSubmitted(retval: CValuesRef<*>?): Int = memScoped { get_TimeSubmitted(retval?.getPointer(this)) }
    fun get_TotalPages(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_24(ptr, retval))
    fun get_TotalPages(retval: CValuesRef<*>?): Int = memScoped { get_TotalPages(retval?.getPointer(this)) }
    fun get_Size(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_25(ptr, retval))
    fun get_Size(retval: CValuesRef<*>?): Int = memScoped { get_Size(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_26(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_27(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_Priority(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_28(ptr, retval))
    fun get_Priority(retval: CValuesRef<*>?): Int = memScoped { get_Priority(retval?.getPointer(this)) }
    fun put_Priority(lnPriority: Int): Int = checkHresult(abiIADsPrintJob_29(ptr, lnPriority))
    fun get_StartTime(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_30(ptr, retval))
    fun get_StartTime(retval: CValuesRef<*>?): Int = memScoped { get_StartTime(retval?.getPointer(this)) }
    fun put_StartTime(daStartTime: Double): Int = checkHresult(abiIADsPrintJob_31(ptr, daStartTime))
    fun get_UntilTime(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_32(ptr, retval))
    fun get_UntilTime(retval: CValuesRef<*>?): Int = memScoped { get_UntilTime(retval?.getPointer(this)) }
    fun put_UntilTime(daUntilTime: Double): Int = checkHresult(abiIADsPrintJob_33(ptr, daUntilTime))
    fun get_Notify(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_34(ptr, retval))
    fun get_Notify(retval: CValuesRef<*>?): Int = memScoped { get_Notify(retval?.getPointer(this)) }
    fun put_Notify(bstrNotify: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_35(ptr, bstrNotify))
    fun put_Notify(bstrNotify: CValuesRef<*>?): Int = memScoped { put_Notify(bstrNotify?.getPointer(this)) }
    fun get_NotifyPath(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_36(ptr, retval))
    fun get_NotifyPath(retval: CValuesRef<*>?): Int = memScoped { get_NotifyPath(retval?.getPointer(this)) }
    fun put_NotifyPath(bstrNotifyPath: CPointer<*>?): Int = checkHresult(abiIADsPrintJob_37(ptr, bstrNotifyPath))
    fun put_NotifyPath(bstrNotifyPath: CValuesRef<*>?): Int = memScoped { put_NotifyPath(bstrNotifyPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32fb6780u, 0x1ed0u, 0x11cfu, 0xa98800aa006bc149uL)
    }
}

interface IADsPrintJobImpl : IADsImpl {
    fun get_HostPrintQueue(retval: COpaquePointer?): Int
    fun get_User(retval: COpaquePointer?): Int
    fun get_UserPath(retval: COpaquePointer?): Int
    fun get_TimeSubmitted(retval: COpaquePointer?): Int
    fun get_TotalPages(retval: COpaquePointer?): Int
    fun get_Size(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_Priority(retval: COpaquePointer?): Int
    fun put_Priority(lnPriority: Int): Int
    fun get_StartTime(retval: COpaquePointer?): Int
    fun put_StartTime(daStartTime: Double): Int
    fun get_UntilTime(retval: COpaquePointer?): Int
    fun put_UntilTime(daUntilTime: Double): Int
    fun get_Notify(retval: COpaquePointer?): Int
    fun put_Notify(bstrNotify: COpaquePointer?): Int
    fun get_NotifyPath(retval: COpaquePointer?): Int
    fun put_NotifyPath(bstrNotifyPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32fb6780u, 0x1ed0u, 0x11cfu, 0xa98800aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x32fb6780u, 0x1ed0u, 0x11cfu, 0xa98800aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_HostPrintQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_User(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_UserPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_TimeSubmitted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_TotalPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPrintJobImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsPrintJobImpl).put_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_UntilTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsPrintJobImpl).put_UntilTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_Notify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).put_Notify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).get_NotifyPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobImpl).put_NotifyPath(a0) } },
            ))
        }
    }
}

private fun abiIADsPrintJobOperations_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJobOperations_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJobOperations_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJobOperations_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintJobOperations_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintJobOperations_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPrintJobOperations_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IADsPrintJobOperations(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Status(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJobOperations_20(ptr, retval))
    fun get_Status(retval: CValuesRef<*>?): Int = memScoped { get_Status(retval?.getPointer(this)) }
    fun get_TimeElapsed(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJobOperations_21(ptr, retval))
    fun get_TimeElapsed(retval: CValuesRef<*>?): Int = memScoped { get_TimeElapsed(retval?.getPointer(this)) }
    fun get_PagesPrinted(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJobOperations_22(ptr, retval))
    fun get_PagesPrinted(retval: CValuesRef<*>?): Int = memScoped { get_PagesPrinted(retval?.getPointer(this)) }
    fun get_Position(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintJobOperations_23(ptr, retval))
    fun get_Position(retval: CValuesRef<*>?): Int = memScoped { get_Position(retval?.getPointer(this)) }
    fun put_Position(lnPosition: Int): Int = checkHresult(abiIADsPrintJobOperations_24(ptr, lnPosition))
    fun Pause(): Int = checkHresult(abiIADsPrintJobOperations_25(ptr))
    fun Resume(): Int = checkHresult(abiIADsPrintJobOperations_26(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a52db30u, 0x1ecfu, 0x11cfu, 0xa98800aa006bc149uL)
    }
}

interface IADsPrintJobOperationsImpl : IADsImpl {
    fun get_Status(retval: COpaquePointer?): Int
    fun get_TimeElapsed(retval: COpaquePointer?): Int
    fun get_PagesPrinted(retval: COpaquePointer?): Int
    fun get_Position(retval: COpaquePointer?): Int
    fun put_Position(lnPosition: Int): Int
    fun Pause(): Int
    fun Resume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a52db30u, 0x1ecfu, 0x11cfu, 0xa98800aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a52db30u, 0x1ecfu, 0x11cfu, 0xa98800aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_TimeElapsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_PagesPrinted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).get_Position(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPrintJobOperationsImpl).put_Position(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintJobOperationsImpl).Resume() } },
            ))
        }
    }
}

private fun abiIADsPrintQueue_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_33(self: COpaquePointer?, a0: Double): Int = method(self, 33).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintQueue_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_35(self: COpaquePointer?, a0: Double): Int = method(self, 35).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintQueue_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintQueue_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPrintQueue_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_43(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsPrintQueue_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueue_45(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsPrintQueue(ptr: COpaquePointer) : IADs(ptr) {
    fun get_PrinterPath(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_20(ptr, retval))
    fun get_PrinterPath(retval: CValuesRef<*>?): Int = memScoped { get_PrinterPath(retval?.getPointer(this)) }
    fun put_PrinterPath(bstrPrinterPath: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_21(ptr, bstrPrinterPath))
    fun put_PrinterPath(bstrPrinterPath: CValuesRef<*>?): Int = memScoped { put_PrinterPath(bstrPrinterPath?.getPointer(this)) }
    fun get_Model(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_22(ptr, retval))
    fun get_Model(retval: CValuesRef<*>?): Int = memScoped { get_Model(retval?.getPointer(this)) }
    fun put_Model(bstrModel: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_23(ptr, bstrModel))
    fun put_Model(bstrModel: CValuesRef<*>?): Int = memScoped { put_Model(bstrModel?.getPointer(this)) }
    fun get_Datatype(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_24(ptr, retval))
    fun get_Datatype(retval: CValuesRef<*>?): Int = memScoped { get_Datatype(retval?.getPointer(this)) }
    fun put_Datatype(bstrDatatype: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_25(ptr, bstrDatatype))
    fun put_Datatype(bstrDatatype: CValuesRef<*>?): Int = memScoped { put_Datatype(bstrDatatype?.getPointer(this)) }
    fun get_PrintProcessor(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_26(ptr, retval))
    fun get_PrintProcessor(retval: CValuesRef<*>?): Int = memScoped { get_PrintProcessor(retval?.getPointer(this)) }
    fun put_PrintProcessor(bstrPrintProcessor: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_27(ptr, bstrPrintProcessor))
    fun put_PrintProcessor(bstrPrintProcessor: CValuesRef<*>?): Int = memScoped { put_PrintProcessor(bstrPrintProcessor?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_28(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_29(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_Location(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_30(ptr, retval))
    fun get_Location(retval: CValuesRef<*>?): Int = memScoped { get_Location(retval?.getPointer(this)) }
    fun put_Location(bstrLocation: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_31(ptr, bstrLocation))
    fun put_Location(bstrLocation: CValuesRef<*>?): Int = memScoped { put_Location(bstrLocation?.getPointer(this)) }
    fun get_StartTime(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_32(ptr, retval))
    fun get_StartTime(retval: CValuesRef<*>?): Int = memScoped { get_StartTime(retval?.getPointer(this)) }
    fun put_StartTime(daStartTime: Double): Int = checkHresult(abiIADsPrintQueue_33(ptr, daStartTime))
    fun get_UntilTime(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_34(ptr, retval))
    fun get_UntilTime(retval: CValuesRef<*>?): Int = memScoped { get_UntilTime(retval?.getPointer(this)) }
    fun put_UntilTime(daUntilTime: Double): Int = checkHresult(abiIADsPrintQueue_35(ptr, daUntilTime))
    fun get_DefaultJobPriority(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_36(ptr, retval))
    fun get_DefaultJobPriority(retval: CValuesRef<*>?): Int = memScoped { get_DefaultJobPriority(retval?.getPointer(this)) }
    fun put_DefaultJobPriority(lnDefaultJobPriority: Int): Int = checkHresult(abiIADsPrintQueue_37(ptr, lnDefaultJobPriority))
    fun get_Priority(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_38(ptr, retval))
    fun get_Priority(retval: CValuesRef<*>?): Int = memScoped { get_Priority(retval?.getPointer(this)) }
    fun put_Priority(lnPriority: Int): Int = checkHresult(abiIADsPrintQueue_39(ptr, lnPriority))
    fun get_BannerPage(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_40(ptr, retval))
    fun get_BannerPage(retval: CValuesRef<*>?): Int = memScoped { get_BannerPage(retval?.getPointer(this)) }
    fun put_BannerPage(bstrBannerPage: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_41(ptr, bstrBannerPage))
    fun put_BannerPage(bstrBannerPage: CValuesRef<*>?): Int = memScoped { put_BannerPage(bstrBannerPage?.getPointer(this)) }
    fun get_PrintDevices(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_42(ptr, retval))
    fun get_PrintDevices(retval: CValuesRef<*>?): Int = memScoped { get_PrintDevices(retval?.getPointer(this)) }
    fun put_PrintDevices(vPrintDevices: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPrintQueue_43(ptr, vPrintDevices))
    fun get_NetAddresses(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueue_44(ptr, retval))
    fun get_NetAddresses(retval: CValuesRef<*>?): Int = memScoped { get_NetAddresses(retval?.getPointer(this)) }
    fun put_NetAddresses(vNetAddresses: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPrintQueue_45(ptr, vNetAddresses))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb15160d0u, 0x1226u, 0x11cfu, 0xa98500aa006bc149uL)
    }
}

interface IADsPrintQueueImpl : IADsImpl {
    fun get_PrinterPath(retval: COpaquePointer?): Int
    fun put_PrinterPath(bstrPrinterPath: COpaquePointer?): Int
    fun get_Model(retval: COpaquePointer?): Int
    fun put_Model(bstrModel: COpaquePointer?): Int
    fun get_Datatype(retval: COpaquePointer?): Int
    fun put_Datatype(bstrDatatype: COpaquePointer?): Int
    fun get_PrintProcessor(retval: COpaquePointer?): Int
    fun put_PrintProcessor(bstrPrintProcessor: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_Location(retval: COpaquePointer?): Int
    fun put_Location(bstrLocation: COpaquePointer?): Int
    fun get_StartTime(retval: COpaquePointer?): Int
    fun put_StartTime(daStartTime: Double): Int
    fun get_UntilTime(retval: COpaquePointer?): Int
    fun put_UntilTime(daUntilTime: Double): Int
    fun get_DefaultJobPriority(retval: COpaquePointer?): Int
    fun put_DefaultJobPriority(lnDefaultJobPriority: Int): Int
    fun get_Priority(retval: COpaquePointer?): Int
    fun put_Priority(lnPriority: Int): Int
    fun get_BannerPage(retval: COpaquePointer?): Int
    fun put_BannerPage(bstrBannerPage: COpaquePointer?): Int
    fun get_PrintDevices(retval: COpaquePointer?): Int
    fun get_NetAddresses(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb15160d0u, 0x1226u, 0x11cfu, 0xa98500aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb15160d0u, 0x1226u, 0x11cfu, 0xa98500aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_PrinterPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_PrinterPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Model(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_Model(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Datatype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_Datatype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_PrintProcessor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_PrintProcessor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Location(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_Location(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsPrintQueueImpl).put_StartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_UntilTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsPrintQueueImpl).put_UntilTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_DefaultJobPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPrintQueueImpl).put_DefaultJobPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPrintQueueImpl).put_Priority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_BannerPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).put_BannerPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_PrintDevices(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueImpl).get_NetAddresses(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsPrintQueueOperations_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueueOperations_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPrintQueueOperations_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPrintQueueOperations_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPrintQueueOperations_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IADsPrintQueueOperations(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Status(retval: CPointer<*>?): Int = checkHresult(abiIADsPrintQueueOperations_20(ptr, retval))
    fun get_Status(retval: CValuesRef<*>?): Int = memScoped { get_Status(retval?.getPointer(this)) }
    fun PrintJobs(pObject: CPointer<*>?): Int = checkHresult(abiIADsPrintQueueOperations_21(ptr, pObject))
    fun PrintJobs(pObject: CValuesRef<*>?): Int = memScoped { PrintJobs(pObject?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiIADsPrintQueueOperations_22(ptr))
    fun Resume(): Int = checkHresult(abiIADsPrintQueueOperations_23(ptr))
    fun Purge(): Int = checkHresult(abiIADsPrintQueueOperations_24(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x124be5c0u, 0x156eu, 0x11cfu, 0xa98600aa006bc149uL)
    }
}

interface IADsPrintQueueOperationsImpl : IADsImpl {
    fun get_Status(retval: COpaquePointer?): Int
    fun PrintJobs(pObject: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun Purge(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x124be5c0u, 0x156eu, 0x11cfu, 0xa98600aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x124be5c0u, 0x156eu, 0x11cfu, 0xa98600aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).PrintJobs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPrintQueueOperationsImpl).Purge() } },
            ))
        }
    }
}

private fun abiIADsProperty_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsProperty_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsProperty_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsProperty_29(self: COpaquePointer?, a0: Short): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsProperty_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsProperty(ptr: COpaquePointer) : IADs(ptr) {
    fun get_OID(retval: CPointer<*>?): Int = checkHresult(abiIADsProperty_20(ptr, retval))
    fun get_OID(retval: CValuesRef<*>?): Int = memScoped { get_OID(retval?.getPointer(this)) }
    fun put_OID(bstrOID: CPointer<*>?): Int = checkHresult(abiIADsProperty_21(ptr, bstrOID))
    fun put_OID(bstrOID: CValuesRef<*>?): Int = memScoped { put_OID(bstrOID?.getPointer(this)) }
    fun get_Syntax(retval: CPointer<*>?): Int = checkHresult(abiIADsProperty_22(ptr, retval))
    fun get_Syntax(retval: CValuesRef<*>?): Int = memScoped { get_Syntax(retval?.getPointer(this)) }
    fun put_Syntax(bstrSyntax: CPointer<*>?): Int = checkHresult(abiIADsProperty_23(ptr, bstrSyntax))
    fun put_Syntax(bstrSyntax: CValuesRef<*>?): Int = memScoped { put_Syntax(bstrSyntax?.getPointer(this)) }
    fun get_MaxRange(retval: CPointer<*>?): Int = checkHresult(abiIADsProperty_24(ptr, retval))
    fun get_MaxRange(retval: CValuesRef<*>?): Int = memScoped { get_MaxRange(retval?.getPointer(this)) }
    fun put_MaxRange(lnMaxRange: Int): Int = checkHresult(abiIADsProperty_25(ptr, lnMaxRange))
    fun get_MinRange(retval: CPointer<*>?): Int = checkHresult(abiIADsProperty_26(ptr, retval))
    fun get_MinRange(retval: CValuesRef<*>?): Int = memScoped { get_MinRange(retval?.getPointer(this)) }
    fun put_MinRange(lnMinRange: Int): Int = checkHresult(abiIADsProperty_27(ptr, lnMinRange))
    fun get_MultiValued(retval: CPointer<*>?): Int = checkHresult(abiIADsProperty_28(ptr, retval))
    fun get_MultiValued(retval: CValuesRef<*>?): Int = memScoped { get_MultiValued(retval?.getPointer(this)) }
    fun put_MultiValued(fMultiValued: Short): Int = checkHresult(abiIADsProperty_29(ptr, fMultiValued))
    fun Qualifiers(ppQualifiers: CPointer<*>?): Int = checkHresult(abiIADsProperty_30(ptr, ppQualifiers))
    fun Qualifiers(ppQualifiers: CValuesRef<*>?): Int = memScoped { Qualifiers(ppQualifiers?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f93dd3u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL)
    }
}

interface IADsPropertyImpl : IADsImpl {
    fun get_OID(retval: COpaquePointer?): Int
    fun put_OID(bstrOID: COpaquePointer?): Int
    fun get_Syntax(retval: COpaquePointer?): Int
    fun put_Syntax(bstrSyntax: COpaquePointer?): Int
    fun get_MaxRange(retval: COpaquePointer?): Int
    fun put_MaxRange(lnMaxRange: Int): Int
    fun get_MinRange(retval: COpaquePointer?): Int
    fun put_MinRange(lnMinRange: Int): Int
    fun get_MultiValued(retval: COpaquePointer?): Int
    fun put_MultiValued(fMultiValued: Short): Int
    fun Qualifiers(ppQualifiers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f93dd3u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8f93dd3u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_OID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).put_OID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_Syntax(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).put_Syntax(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_MaxRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyImpl).put_MaxRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_MinRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyImpl).put_MinRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).get_MultiValued(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsPropertyImpl).put_MultiValued(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyImpl).Qualifiers(a0) } },
            ))
        }
    }
}

private fun abiIADsPropertyEntry_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPropertyEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyEntry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyEntry_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPropertyEntry_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyEntry_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPropertyEntry_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyEntry_15(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsPropertyEntry(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Clear(): Int = checkHresult(abiIADsPropertyEntry_7(ptr))
    fun get_Name(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyEntry_8(ptr, retval))
    fun get_Name(retval: CValuesRef<*>?): Int = memScoped { get_Name(retval?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIADsPropertyEntry_9(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_ADsType(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyEntry_10(ptr, retval))
    fun get_ADsType(retval: CValuesRef<*>?): Int = memScoped { get_ADsType(retval?.getPointer(this)) }
    fun put_ADsType(lnADsType: Int): Int = checkHresult(abiIADsPropertyEntry_11(ptr, lnADsType))
    fun get_ControlCode(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyEntry_12(ptr, retval))
    fun get_ControlCode(retval: CValuesRef<*>?): Int = memScoped { get_ControlCode(retval?.getPointer(this)) }
    fun put_ControlCode(lnControlCode: Int): Int = checkHresult(abiIADsPropertyEntry_13(ptr, lnControlCode))
    fun get_Values(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyEntry_14(ptr, retval))
    fun get_Values(retval: CValuesRef<*>?): Int = memScoped { get_Values(retval?.getPointer(this)) }
    fun put_Values(vValues: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPropertyEntry_15(ptr, vValues))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5792c8eu, 0x941fu, 0x11d0u, 0x852900c04fd8d503uL)
    }
}

interface IADsPropertyEntryImpl : windows.win32.system.com.IDispatchImpl {
    fun Clear(): Int
    fun get_Name(retval: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_ADsType(retval: COpaquePointer?): Int
    fun put_ADsType(lnADsType: Int): Int
    fun get_ControlCode(retval: COpaquePointer?): Int
    fun put_ControlCode(lnControlCode: Int): Int
    fun get_Values(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5792c8eu, 0x941fu, 0x11d0u, 0x852900c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5792c8eu, 0x941fu, 0x11d0u, 0x852900c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).get_ADsType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyEntryImpl).put_ADsType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).get_ControlCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyEntryImpl).put_ControlCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyEntryImpl).get_Values(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsPropertyList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyList_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPropertyList_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPropertyList_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIADsPropertyList_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIADsPropertyList_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsPropertyList_14(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsPropertyList_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IADsPropertyList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PropertyCount(plCount: CPointer<*>?): Int = checkHresult(abiIADsPropertyList_7(ptr, plCount))
    fun get_PropertyCount(plCount: CValuesRef<*>?): Int = memScoped { get_PropertyCount(plCount?.getPointer(this)) }
    fun Next(pVariant: CPointer<*>?): Int = checkHresult(abiIADsPropertyList_8(ptr, pVariant))
    fun Next(pVariant: CValuesRef<*>?): Int = memScoped { Next(pVariant?.getPointer(this)) }
    fun Skip(cElements: Int): Int = checkHresult(abiIADsPropertyList_9(ptr, cElements))
    fun Reset(): Int = checkHresult(abiIADsPropertyList_10(ptr))
    fun Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pVariant: CPointer<*>?): Int = checkHresult(abiIADsPropertyList_11(ptr, varIndex, pVariant))
    fun Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pVariant: CValuesRef<*>?): Int = memScoped { Item(varIndex, pVariant?.getPointer(this)) }
    fun GetPropertyItem(bstrName: CPointer<*>?, lnADsType: Int, pVariant: CPointer<*>?): Int = checkHresult(abiIADsPropertyList_12(ptr, bstrName, lnADsType, pVariant))
    fun GetPropertyItem(bstrName: CValuesRef<*>?, lnADsType: Int, pVariant: CValuesRef<*>?): Int = memScoped { GetPropertyItem(bstrName?.getPointer(this), lnADsType, pVariant?.getPointer(this)) }
    fun PutPropertyItem(varData: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPropertyList_13(ptr, varData))
    fun ResetPropertyItem(varEntry: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPropertyList_14(ptr, varEntry))
    fun PurgePropertyList(): Int = checkHresult(abiIADsPropertyList_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6f602b6u, 0x8f69u, 0x11d0u, 0x852800c04fd8d503uL)
    }
}

interface IADsPropertyListImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PropertyCount(plCount: COpaquePointer?): Int
    fun Next(pVariant: COpaquePointer?): Int
    fun Skip(cElements: Int): Int
    fun Reset(): Int
    fun GetPropertyItem(bstrName: COpaquePointer?, lnADsType: Int, pVariant: COpaquePointer?): Int
    fun PurgePropertyList(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6f602b6u, 0x8f69u, 0x11d0u, 0x852800c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc6f602b6u, 0x8f69u, 0x11d0u, 0x852800c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).get_PropertyCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).Next(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyListImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).Reset() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).GetPropertyItem(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPropertyListImpl).PurgePropertyList() } },
            ))
        }
    }
}

private fun abiIADsPropertyValue_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsPropertyValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPropertyValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPropertyValue_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsPropertyValue_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_25(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsPropertyValue_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsPropertyValue_31(self: COpaquePointer?, a0: Double): Int = method(self, 31).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

open class IADsPropertyValue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Clear(): Int = checkHresult(abiIADsPropertyValue_7(ptr))
    fun get_ADsType(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_8(ptr, retval))
    fun get_ADsType(retval: CValuesRef<*>?): Int = memScoped { get_ADsType(retval?.getPointer(this)) }
    fun put_ADsType(lnADsType: Int): Int = checkHresult(abiIADsPropertyValue_9(ptr, lnADsType))
    fun get_DNString(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_10(ptr, retval))
    fun get_DNString(retval: CValuesRef<*>?): Int = memScoped { get_DNString(retval?.getPointer(this)) }
    fun put_DNString(bstrDNString: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_11(ptr, bstrDNString))
    fun put_DNString(bstrDNString: CValuesRef<*>?): Int = memScoped { put_DNString(bstrDNString?.getPointer(this)) }
    fun get_CaseExactString(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_12(ptr, retval))
    fun get_CaseExactString(retval: CValuesRef<*>?): Int = memScoped { get_CaseExactString(retval?.getPointer(this)) }
    fun put_CaseExactString(bstrCaseExactString: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_13(ptr, bstrCaseExactString))
    fun put_CaseExactString(bstrCaseExactString: CValuesRef<*>?): Int = memScoped { put_CaseExactString(bstrCaseExactString?.getPointer(this)) }
    fun get_CaseIgnoreString(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_14(ptr, retval))
    fun get_CaseIgnoreString(retval: CValuesRef<*>?): Int = memScoped { get_CaseIgnoreString(retval?.getPointer(this)) }
    fun put_CaseIgnoreString(bstrCaseIgnoreString: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_15(ptr, bstrCaseIgnoreString))
    fun put_CaseIgnoreString(bstrCaseIgnoreString: CValuesRef<*>?): Int = memScoped { put_CaseIgnoreString(bstrCaseIgnoreString?.getPointer(this)) }
    fun get_PrintableString(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_16(ptr, retval))
    fun get_PrintableString(retval: CValuesRef<*>?): Int = memScoped { get_PrintableString(retval?.getPointer(this)) }
    fun put_PrintableString(bstrPrintableString: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_17(ptr, bstrPrintableString))
    fun put_PrintableString(bstrPrintableString: CValuesRef<*>?): Int = memScoped { put_PrintableString(bstrPrintableString?.getPointer(this)) }
    fun get_NumericString(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_18(ptr, retval))
    fun get_NumericString(retval: CValuesRef<*>?): Int = memScoped { get_NumericString(retval?.getPointer(this)) }
    fun put_NumericString(bstrNumericString: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_19(ptr, bstrNumericString))
    fun put_NumericString(bstrNumericString: CValuesRef<*>?): Int = memScoped { put_NumericString(bstrNumericString?.getPointer(this)) }
    fun get_Boolean(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_20(ptr, retval))
    fun get_Boolean(retval: CValuesRef<*>?): Int = memScoped { get_Boolean(retval?.getPointer(this)) }
    fun put_Boolean(lnBoolean: Int): Int = checkHresult(abiIADsPropertyValue_21(ptr, lnBoolean))
    fun get_Integer(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_22(ptr, retval))
    fun get_Integer(retval: CValuesRef<*>?): Int = memScoped { get_Integer(retval?.getPointer(this)) }
    fun put_Integer(lnInteger: Int): Int = checkHresult(abiIADsPropertyValue_23(ptr, lnInteger))
    fun get_OctetString(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_24(ptr, retval))
    fun get_OctetString(retval: CValuesRef<*>?): Int = memScoped { get_OctetString(retval?.getPointer(this)) }
    fun put_OctetString(vOctetString: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPropertyValue_25(ptr, vOctetString))
    fun get_SecurityDescriptor(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_26(ptr, retval))
    fun get_SecurityDescriptor(retval: CValuesRef<*>?): Int = memScoped { get_SecurityDescriptor(retval?.getPointer(this)) }
    fun put_SecurityDescriptor(pSecurityDescriptor: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_27(ptr, pSecurityDescriptor))
    fun put_SecurityDescriptor(pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { put_SecurityDescriptor(pSecurityDescriptor?.getPointer(this)) }
    fun get_LargeInteger(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_28(ptr, retval))
    fun get_LargeInteger(retval: CValuesRef<*>?): Int = memScoped { get_LargeInteger(retval?.getPointer(this)) }
    fun put_LargeInteger(pLargeInteger: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_29(ptr, pLargeInteger))
    fun put_LargeInteger(pLargeInteger: CValuesRef<*>?): Int = memScoped { put_LargeInteger(pLargeInteger?.getPointer(this)) }
    fun get_UTCTime(retval: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue_30(ptr, retval))
    fun get_UTCTime(retval: CValuesRef<*>?): Int = memScoped { get_UTCTime(retval?.getPointer(this)) }
    fun put_UTCTime(daUTCTime: Double): Int = checkHresult(abiIADsPropertyValue_31(ptr, daUTCTime))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79fa9ad0u, 0xa97cu, 0x11d0u, 0x853400c04fd8d503uL)
    }
}

interface IADsPropertyValueImpl : windows.win32.system.com.IDispatchImpl {
    fun Clear(): Int
    fun get_ADsType(retval: COpaquePointer?): Int
    fun put_ADsType(lnADsType: Int): Int
    fun get_DNString(retval: COpaquePointer?): Int
    fun put_DNString(bstrDNString: COpaquePointer?): Int
    fun get_CaseExactString(retval: COpaquePointer?): Int
    fun put_CaseExactString(bstrCaseExactString: COpaquePointer?): Int
    fun get_CaseIgnoreString(retval: COpaquePointer?): Int
    fun put_CaseIgnoreString(bstrCaseIgnoreString: COpaquePointer?): Int
    fun get_PrintableString(retval: COpaquePointer?): Int
    fun put_PrintableString(bstrPrintableString: COpaquePointer?): Int
    fun get_NumericString(retval: COpaquePointer?): Int
    fun put_NumericString(bstrNumericString: COpaquePointer?): Int
    fun get_Boolean(retval: COpaquePointer?): Int
    fun put_Boolean(lnBoolean: Int): Int
    fun get_Integer(retval: COpaquePointer?): Int
    fun put_Integer(lnInteger: Int): Int
    fun get_OctetString(retval: COpaquePointer?): Int
    fun get_SecurityDescriptor(retval: COpaquePointer?): Int
    fun put_SecurityDescriptor(pSecurityDescriptor: COpaquePointer?): Int
    fun get_LargeInteger(retval: COpaquePointer?): Int
    fun put_LargeInteger(pLargeInteger: COpaquePointer?): Int
    fun get_UTCTime(retval: COpaquePointer?): Int
    fun put_UTCTime(daUTCTime: Double): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79fa9ad0u, 0xa97cu, 0x11d0u, 0x853400c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79fa9ad0u, 0xa97cu, 0x11d0u, 0x853400c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_ADsType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyValueImpl).put_ADsType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_DNString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_DNString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_CaseExactString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_CaseExactString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_CaseIgnoreString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_CaseIgnoreString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_PrintableString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_PrintableString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_NumericString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_NumericString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_Boolean(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyValueImpl).put_Boolean(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_Integer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsPropertyValueImpl).put_Integer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_OctetString(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_SecurityDescriptor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_SecurityDescriptor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_LargeInteger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).put_LargeInteger(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValueImpl).get_UTCTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsPropertyValueImpl).put_UTCTime(a0) } },
            ))
        }
    }
}

private fun abiIADsPropertyValue2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIADsPropertyValue2_8(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsPropertyValue2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetObjectProperty(lnADsType: CPointer<*>?, pvProp: CPointer<*>?): Int = checkHresult(abiIADsPropertyValue2_7(ptr, lnADsType, pvProp))
    fun GetObjectProperty(lnADsType: CValuesRef<*>?, pvProp: CValuesRef<*>?): Int = memScoped { GetObjectProperty(lnADsType?.getPointer(this), pvProp?.getPointer(this)) }
    fun PutObjectProperty(lnADsType: Int, vProp: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsPropertyValue2_8(ptr, lnADsType, vProp))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x306e831cu, 0x5bc7u, 0x11d1u, 0xa3b800c04fb950dcuL)
    }
}

interface IADsPropertyValue2Impl : windows.win32.system.com.IDispatchImpl {
    fun GetObjectProperty(lnADsType: COpaquePointer?, pvProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x306e831cu, 0x5bc7u, 0x11d1u, 0xa3b800c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x306e831cu, 0x5bc7u, 0x11d1u, 0xa3b800c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsPropertyValue2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsPropertyValue2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsPropertyValue2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsPropertyValue2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsPropertyValue2Impl).GetObjectProperty(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIADsReplicaPointer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsReplicaPointer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsReplicaPointer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsReplicaPointer_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsReplicaPointer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsReplicaPointer_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsReplicaPointer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsReplicaPointer_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsReplicaPointer_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsReplicaPointer_16(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsReplicaPointer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ServerName(retval: CPointer<*>?): Int = checkHresult(abiIADsReplicaPointer_7(ptr, retval))
    fun get_ServerName(retval: CValuesRef<*>?): Int = memScoped { get_ServerName(retval?.getPointer(this)) }
    fun put_ServerName(bstrServerName: CPointer<*>?): Int = checkHresult(abiIADsReplicaPointer_8(ptr, bstrServerName))
    fun put_ServerName(bstrServerName: CValuesRef<*>?): Int = memScoped { put_ServerName(bstrServerName?.getPointer(this)) }
    fun get_ReplicaType(retval: CPointer<*>?): Int = checkHresult(abiIADsReplicaPointer_9(ptr, retval))
    fun get_ReplicaType(retval: CValuesRef<*>?): Int = memScoped { get_ReplicaType(retval?.getPointer(this)) }
    fun put_ReplicaType(lnReplicaType: Int): Int = checkHresult(abiIADsReplicaPointer_10(ptr, lnReplicaType))
    fun get_ReplicaNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsReplicaPointer_11(ptr, retval))
    fun get_ReplicaNumber(retval: CValuesRef<*>?): Int = memScoped { get_ReplicaNumber(retval?.getPointer(this)) }
    fun put_ReplicaNumber(lnReplicaNumber: Int): Int = checkHresult(abiIADsReplicaPointer_12(ptr, lnReplicaNumber))
    fun get_Count(retval: CPointer<*>?): Int = checkHresult(abiIADsReplicaPointer_13(ptr, retval))
    fun get_Count(retval: CValuesRef<*>?): Int = memScoped { get_Count(retval?.getPointer(this)) }
    fun put_Count(lnCount: Int): Int = checkHresult(abiIADsReplicaPointer_14(ptr, lnCount))
    fun get_ReplicaAddressHints(retval: CPointer<*>?): Int = checkHresult(abiIADsReplicaPointer_15(ptr, retval))
    fun get_ReplicaAddressHints(retval: CValuesRef<*>?): Int = memScoped { get_ReplicaAddressHints(retval?.getPointer(this)) }
    fun put_ReplicaAddressHints(vReplicaAddressHints: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsReplicaPointer_16(ptr, vReplicaAddressHints))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf60fb803u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsReplicaPointerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ServerName(retval: COpaquePointer?): Int
    fun put_ServerName(bstrServerName: COpaquePointer?): Int
    fun get_ReplicaType(retval: COpaquePointer?): Int
    fun put_ReplicaType(lnReplicaType: Int): Int
    fun get_ReplicaNumber(retval: COpaquePointer?): Int
    fun put_ReplicaNumber(lnReplicaNumber: Int): Int
    fun get_Count(retval: COpaquePointer?): Int
    fun put_Count(lnCount: Int): Int
    fun get_ReplicaAddressHints(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf60fb803u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf60fb803u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).get_ServerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).put_ServerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).get_ReplicaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsReplicaPointerImpl).put_ReplicaType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).get_ReplicaNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsReplicaPointerImpl).put_ReplicaNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsReplicaPointerImpl).put_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsReplicaPointerImpl).get_ReplicaAddressHints(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsResource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsResource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsResource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsResource_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsResource(ptr: COpaquePointer) : IADs(ptr) {
    fun get_User(retval: CPointer<*>?): Int = checkHresult(abiIADsResource_20(ptr, retval))
    fun get_User(retval: CValuesRef<*>?): Int = memScoped { get_User(retval?.getPointer(this)) }
    fun get_UserPath(retval: CPointer<*>?): Int = checkHresult(abiIADsResource_21(ptr, retval))
    fun get_UserPath(retval: CValuesRef<*>?): Int = memScoped { get_UserPath(retval?.getPointer(this)) }
    fun get_Path(retval: CPointer<*>?): Int = checkHresult(abiIADsResource_22(ptr, retval))
    fun get_Path(retval: CValuesRef<*>?): Int = memScoped { get_Path(retval?.getPointer(this)) }
    fun get_LockCount(retval: CPointer<*>?): Int = checkHresult(abiIADsResource_23(ptr, retval))
    fun get_LockCount(retval: CValuesRef<*>?): Int = memScoped { get_LockCount(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34a05b20u, 0x4aabu, 0x11cfu, 0xae2c00aa006ebfb9uL)
    }
}

interface IADsResourceImpl : IADsImpl {
    fun get_User(retval: COpaquePointer?): Int
    fun get_UserPath(retval: COpaquePointer?): Int
    fun get_Path(retval: COpaquePointer?): Int
    fun get_LockCount(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34a05b20u, 0x4aabu, 0x11cfu, 0xae2c00aa006ebfb9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34a05b20u, 0x4aabu, 0x11cfu, 0xae2c00aa006ebfb9uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_User(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_UserPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsResourceImpl).get_LockCount(a0) } },
            ))
        }
    }
}

private fun abiIADsSecurityDescriptor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsSecurityDescriptor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsSecurityDescriptor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsSecurityDescriptor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsSecurityDescriptor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsSecurityDescriptor_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityDescriptor_26(self: COpaquePointer?, a0: Short): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsSecurityDescriptor_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsSecurityDescriptor(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Revision(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_7(ptr, retval))
    fun get_Revision(retval: CValuesRef<*>?): Int = memScoped { get_Revision(retval?.getPointer(this)) }
    fun put_Revision(lnRevision: Int): Int = checkHresult(abiIADsSecurityDescriptor_8(ptr, lnRevision))
    fun get_Control(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_9(ptr, retval))
    fun get_Control(retval: CValuesRef<*>?): Int = memScoped { get_Control(retval?.getPointer(this)) }
    fun put_Control(lnControl: Int): Int = checkHresult(abiIADsSecurityDescriptor_10(ptr, lnControl))
    fun get_Owner(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_11(ptr, retval))
    fun get_Owner(retval: CValuesRef<*>?): Int = memScoped { get_Owner(retval?.getPointer(this)) }
    fun put_Owner(bstrOwner: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_12(ptr, bstrOwner))
    fun put_Owner(bstrOwner: CValuesRef<*>?): Int = memScoped { put_Owner(bstrOwner?.getPointer(this)) }
    fun get_OwnerDefaulted(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_13(ptr, retval))
    fun get_OwnerDefaulted(retval: CValuesRef<*>?): Int = memScoped { get_OwnerDefaulted(retval?.getPointer(this)) }
    fun put_OwnerDefaulted(fOwnerDefaulted: Short): Int = checkHresult(abiIADsSecurityDescriptor_14(ptr, fOwnerDefaulted))
    fun get_Group(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_15(ptr, retval))
    fun get_Group(retval: CValuesRef<*>?): Int = memScoped { get_Group(retval?.getPointer(this)) }
    fun put_Group(bstrGroup: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_16(ptr, bstrGroup))
    fun put_Group(bstrGroup: CValuesRef<*>?): Int = memScoped { put_Group(bstrGroup?.getPointer(this)) }
    fun get_GroupDefaulted(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_17(ptr, retval))
    fun get_GroupDefaulted(retval: CValuesRef<*>?): Int = memScoped { get_GroupDefaulted(retval?.getPointer(this)) }
    fun put_GroupDefaulted(fGroupDefaulted: Short): Int = checkHresult(abiIADsSecurityDescriptor_18(ptr, fGroupDefaulted))
    fun get_DiscretionaryAcl(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_19(ptr, retval))
    fun get_DiscretionaryAcl(retval: CValuesRef<*>?): Int = memScoped { get_DiscretionaryAcl(retval?.getPointer(this)) }
    fun put_DiscretionaryAcl(pDiscretionaryAcl: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_20(ptr, pDiscretionaryAcl))
    fun put_DiscretionaryAcl(pDiscretionaryAcl: CValuesRef<*>?): Int = memScoped { put_DiscretionaryAcl(pDiscretionaryAcl?.getPointer(this)) }
    fun get_DaclDefaulted(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_21(ptr, retval))
    fun get_DaclDefaulted(retval: CValuesRef<*>?): Int = memScoped { get_DaclDefaulted(retval?.getPointer(this)) }
    fun put_DaclDefaulted(fDaclDefaulted: Short): Int = checkHresult(abiIADsSecurityDescriptor_22(ptr, fDaclDefaulted))
    fun get_SystemAcl(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_23(ptr, retval))
    fun get_SystemAcl(retval: CValuesRef<*>?): Int = memScoped { get_SystemAcl(retval?.getPointer(this)) }
    fun put_SystemAcl(pSystemAcl: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_24(ptr, pSystemAcl))
    fun put_SystemAcl(pSystemAcl: CValuesRef<*>?): Int = memScoped { put_SystemAcl(pSystemAcl?.getPointer(this)) }
    fun get_SaclDefaulted(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_25(ptr, retval))
    fun get_SaclDefaulted(retval: CValuesRef<*>?): Int = memScoped { get_SaclDefaulted(retval?.getPointer(this)) }
    fun put_SaclDefaulted(fSaclDefaulted: Short): Int = checkHresult(abiIADsSecurityDescriptor_26(ptr, fSaclDefaulted))
    fun CopySecurityDescriptor(ppSecurityDescriptor: CPointer<*>?): Int = checkHresult(abiIADsSecurityDescriptor_27(ptr, ppSecurityDescriptor))
    fun CopySecurityDescriptor(ppSecurityDescriptor: CValuesRef<*>?): Int = memScoped { CopySecurityDescriptor(ppSecurityDescriptor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8c787cau, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)
    }
}

interface IADsSecurityDescriptorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Revision(retval: COpaquePointer?): Int
    fun put_Revision(lnRevision: Int): Int
    fun get_Control(retval: COpaquePointer?): Int
    fun put_Control(lnControl: Int): Int
    fun get_Owner(retval: COpaquePointer?): Int
    fun put_Owner(bstrOwner: COpaquePointer?): Int
    fun get_OwnerDefaulted(retval: COpaquePointer?): Int
    fun put_OwnerDefaulted(fOwnerDefaulted: Short): Int
    fun get_Group(retval: COpaquePointer?): Int
    fun put_Group(bstrGroup: COpaquePointer?): Int
    fun get_GroupDefaulted(retval: COpaquePointer?): Int
    fun put_GroupDefaulted(fGroupDefaulted: Short): Int
    fun get_DiscretionaryAcl(retval: COpaquePointer?): Int
    fun put_DiscretionaryAcl(pDiscretionaryAcl: COpaquePointer?): Int
    fun get_DaclDefaulted(retval: COpaquePointer?): Int
    fun put_DaclDefaulted(fDaclDefaulted: Short): Int
    fun get_SystemAcl(retval: COpaquePointer?): Int
    fun put_SystemAcl(pSystemAcl: COpaquePointer?): Int
    fun get_SaclDefaulted(retval: COpaquePointer?): Int
    fun put_SaclDefaulted(fSaclDefaulted: Short): Int
    fun CopySecurityDescriptor(ppSecurityDescriptor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8c787cau, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8c787cau, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_Revision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_Revision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_Control(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_Control(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_Owner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_Owner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_OwnerDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_OwnerDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_Group(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_Group(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_GroupDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_GroupDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_DiscretionaryAcl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_DiscretionaryAcl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_DaclDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_DaclDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_SystemAcl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_SystemAcl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).get_SaclDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsSecurityDescriptorImpl).put_SaclDefaulted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityDescriptorImpl).CopySecurityDescriptor(a0) } },
            ))
        }
    }
}

private fun abiIADsSecurityUtility_7(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1, a2, address(a3)) }

private fun abiIADsSecurityUtility_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>, a3: Int): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a3) }

private fun abiIADsSecurityUtility_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1, a2, address(a3)) }

private fun abiIADsSecurityUtility_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSecurityUtility_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsSecurityUtility(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetSecurityDescriptor(varPath: CValue<windows.win32.system.variant.VARIANT>, lPathFormat: Int, lFormat: Int, pVariant: CPointer<*>?): Int = checkHresult(abiIADsSecurityUtility_7(ptr, varPath, lPathFormat, lFormat, pVariant))
    fun GetSecurityDescriptor(varPath: CValue<windows.win32.system.variant.VARIANT>, lPathFormat: Int, lFormat: Int, pVariant: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptor(varPath, lPathFormat, lFormat, pVariant?.getPointer(this)) }
    fun SetSecurityDescriptor(varPath: CValue<windows.win32.system.variant.VARIANT>, lPathFormat: Int, varData: CValue<windows.win32.system.variant.VARIANT>, lDataFormat: Int): Int = checkHresult(abiIADsSecurityUtility_8(ptr, varPath, lPathFormat, varData, lDataFormat))
    fun ConvertSecurityDescriptor(varSD: CValue<windows.win32.system.variant.VARIANT>, lDataFormat: Int, lOutFormat: Int, pResult: CPointer<*>?): Int = checkHresult(abiIADsSecurityUtility_9(ptr, varSD, lDataFormat, lOutFormat, pResult))
    fun ConvertSecurityDescriptor(varSD: CValue<windows.win32.system.variant.VARIANT>, lDataFormat: Int, lOutFormat: Int, pResult: CValuesRef<*>?): Int = memScoped { ConvertSecurityDescriptor(varSD, lDataFormat, lOutFormat, pResult?.getPointer(this)) }
    fun get_SecurityMask(retval: CPointer<*>?): Int = checkHresult(abiIADsSecurityUtility_10(ptr, retval))
    fun get_SecurityMask(retval: CValuesRef<*>?): Int = memScoped { get_SecurityMask(retval?.getPointer(this)) }
    fun put_SecurityMask(lnSecurityMask: Int): Int = checkHresult(abiIADsSecurityUtility_11(ptr, lnSecurityMask))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa63251b2u, 0x5f21u, 0x474bu, 0xab524a8efad10895uL)
    }
}

interface IADsSecurityUtilityImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SecurityMask(retval: COpaquePointer?): Int
    fun put_SecurityMask(lnSecurityMask: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa63251b2u, 0x5f21u, 0x474bu, 0xab524a8efad10895uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa63251b2u, 0x5f21u, 0x474bu, 0xab524a8efad10895uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityUtilityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsSecurityUtilityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsSecurityUtilityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsSecurityUtilityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSecurityUtilityImpl).get_SecurityMask(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsSecurityUtilityImpl).put_SecurityMask(a0) } },
            ))
        }
    }
}

private fun abiIADsService_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsService_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsService_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsService_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsService_43(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IADsService(ptr: COpaquePointer) : IADs(ptr) {
    fun get_HostComputer(retval: CPointer<*>?): Int = checkHresult(abiIADsService_20(ptr, retval))
    fun get_HostComputer(retval: CValuesRef<*>?): Int = memScoped { get_HostComputer(retval?.getPointer(this)) }
    fun put_HostComputer(bstrHostComputer: CPointer<*>?): Int = checkHresult(abiIADsService_21(ptr, bstrHostComputer))
    fun put_HostComputer(bstrHostComputer: CValuesRef<*>?): Int = memScoped { put_HostComputer(bstrHostComputer?.getPointer(this)) }
    fun get_DisplayName(retval: CPointer<*>?): Int = checkHresult(abiIADsService_22(ptr, retval))
    fun get_DisplayName(retval: CValuesRef<*>?): Int = memScoped { get_DisplayName(retval?.getPointer(this)) }
    fun put_DisplayName(bstrDisplayName: CPointer<*>?): Int = checkHresult(abiIADsService_23(ptr, bstrDisplayName))
    fun put_DisplayName(bstrDisplayName: CValuesRef<*>?): Int = memScoped { put_DisplayName(bstrDisplayName?.getPointer(this)) }
    fun get_Version(retval: CPointer<*>?): Int = checkHresult(abiIADsService_24(ptr, retval))
    fun get_Version(retval: CValuesRef<*>?): Int = memScoped { get_Version(retval?.getPointer(this)) }
    fun put_Version(bstrVersion: CPointer<*>?): Int = checkHresult(abiIADsService_25(ptr, bstrVersion))
    fun put_Version(bstrVersion: CValuesRef<*>?): Int = memScoped { put_Version(bstrVersion?.getPointer(this)) }
    fun get_ServiceType(retval: CPointer<*>?): Int = checkHresult(abiIADsService_26(ptr, retval))
    fun get_ServiceType(retval: CValuesRef<*>?): Int = memScoped { get_ServiceType(retval?.getPointer(this)) }
    fun put_ServiceType(lnServiceType: Int): Int = checkHresult(abiIADsService_27(ptr, lnServiceType))
    fun get_StartType(retval: CPointer<*>?): Int = checkHresult(abiIADsService_28(ptr, retval))
    fun get_StartType(retval: CValuesRef<*>?): Int = memScoped { get_StartType(retval?.getPointer(this)) }
    fun put_StartType(lnStartType: Int): Int = checkHresult(abiIADsService_29(ptr, lnStartType))
    fun get_Path(retval: CPointer<*>?): Int = checkHresult(abiIADsService_30(ptr, retval))
    fun get_Path(retval: CValuesRef<*>?): Int = memScoped { get_Path(retval?.getPointer(this)) }
    fun put_Path(bstrPath: CPointer<*>?): Int = checkHresult(abiIADsService_31(ptr, bstrPath))
    fun put_Path(bstrPath: CValuesRef<*>?): Int = memScoped { put_Path(bstrPath?.getPointer(this)) }
    fun get_StartupParameters(retval: CPointer<*>?): Int = checkHresult(abiIADsService_32(ptr, retval))
    fun get_StartupParameters(retval: CValuesRef<*>?): Int = memScoped { get_StartupParameters(retval?.getPointer(this)) }
    fun put_StartupParameters(bstrStartupParameters: CPointer<*>?): Int = checkHresult(abiIADsService_33(ptr, bstrStartupParameters))
    fun put_StartupParameters(bstrStartupParameters: CValuesRef<*>?): Int = memScoped { put_StartupParameters(bstrStartupParameters?.getPointer(this)) }
    fun get_ErrorControl(retval: CPointer<*>?): Int = checkHresult(abiIADsService_34(ptr, retval))
    fun get_ErrorControl(retval: CValuesRef<*>?): Int = memScoped { get_ErrorControl(retval?.getPointer(this)) }
    fun put_ErrorControl(lnErrorControl: Int): Int = checkHresult(abiIADsService_35(ptr, lnErrorControl))
    fun get_LoadOrderGroup(retval: CPointer<*>?): Int = checkHresult(abiIADsService_36(ptr, retval))
    fun get_LoadOrderGroup(retval: CValuesRef<*>?): Int = memScoped { get_LoadOrderGroup(retval?.getPointer(this)) }
    fun put_LoadOrderGroup(bstrLoadOrderGroup: CPointer<*>?): Int = checkHresult(abiIADsService_37(ptr, bstrLoadOrderGroup))
    fun put_LoadOrderGroup(bstrLoadOrderGroup: CValuesRef<*>?): Int = memScoped { put_LoadOrderGroup(bstrLoadOrderGroup?.getPointer(this)) }
    fun get_ServiceAccountName(retval: CPointer<*>?): Int = checkHresult(abiIADsService_38(ptr, retval))
    fun get_ServiceAccountName(retval: CValuesRef<*>?): Int = memScoped { get_ServiceAccountName(retval?.getPointer(this)) }
    fun put_ServiceAccountName(bstrServiceAccountName: CPointer<*>?): Int = checkHresult(abiIADsService_39(ptr, bstrServiceAccountName))
    fun put_ServiceAccountName(bstrServiceAccountName: CValuesRef<*>?): Int = memScoped { put_ServiceAccountName(bstrServiceAccountName?.getPointer(this)) }
    fun get_ServiceAccountPath(retval: CPointer<*>?): Int = checkHresult(abiIADsService_40(ptr, retval))
    fun get_ServiceAccountPath(retval: CValuesRef<*>?): Int = memScoped { get_ServiceAccountPath(retval?.getPointer(this)) }
    fun put_ServiceAccountPath(bstrServiceAccountPath: CPointer<*>?): Int = checkHresult(abiIADsService_41(ptr, bstrServiceAccountPath))
    fun put_ServiceAccountPath(bstrServiceAccountPath: CValuesRef<*>?): Int = memScoped { put_ServiceAccountPath(bstrServiceAccountPath?.getPointer(this)) }
    fun get_Dependencies(retval: CPointer<*>?): Int = checkHresult(abiIADsService_42(ptr, retval))
    fun get_Dependencies(retval: CValuesRef<*>?): Int = memScoped { get_Dependencies(retval?.getPointer(this)) }
    fun put_Dependencies(vDependencies: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsService_43(ptr, vDependencies))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68af66e0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)
    }
}

interface IADsServiceImpl : IADsImpl {
    fun get_HostComputer(retval: COpaquePointer?): Int
    fun put_HostComputer(bstrHostComputer: COpaquePointer?): Int
    fun get_DisplayName(retval: COpaquePointer?): Int
    fun put_DisplayName(bstrDisplayName: COpaquePointer?): Int
    fun get_Version(retval: COpaquePointer?): Int
    fun put_Version(bstrVersion: COpaquePointer?): Int
    fun get_ServiceType(retval: COpaquePointer?): Int
    fun put_ServiceType(lnServiceType: Int): Int
    fun get_StartType(retval: COpaquePointer?): Int
    fun put_StartType(lnStartType: Int): Int
    fun get_Path(retval: COpaquePointer?): Int
    fun put_Path(bstrPath: COpaquePointer?): Int
    fun get_StartupParameters(retval: COpaquePointer?): Int
    fun put_StartupParameters(bstrStartupParameters: COpaquePointer?): Int
    fun get_ErrorControl(retval: COpaquePointer?): Int
    fun put_ErrorControl(lnErrorControl: Int): Int
    fun get_LoadOrderGroup(retval: COpaquePointer?): Int
    fun put_LoadOrderGroup(bstrLoadOrderGroup: COpaquePointer?): Int
    fun get_ServiceAccountName(retval: COpaquePointer?): Int
    fun put_ServiceAccountName(bstrServiceAccountName: COpaquePointer?): Int
    fun get_ServiceAccountPath(retval: COpaquePointer?): Int
    fun put_ServiceAccountPath(bstrServiceAccountPath: COpaquePointer?): Int
    fun get_Dependencies(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68af66e0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68af66e0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_HostComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_HostComputer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_ServiceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsServiceImpl).put_ServiceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_StartType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsServiceImpl).put_StartType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_StartupParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_StartupParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_ErrorControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsServiceImpl).put_ErrorControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_LoadOrderGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_LoadOrderGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_ServiceAccountName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_ServiceAccountName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_ServiceAccountPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).put_ServiceAccountPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceImpl).get_Dependencies(a0) } },
                null,
            ))
        }
    }
}

private fun abiIADsServiceOperations_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsServiceOperations_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsServiceOperations_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsServiceOperations_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsServiceOperations_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADsServiceOperations_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsServiceOperations(ptr: COpaquePointer) : IADs(ptr) {
    fun get_Status(retval: CPointer<*>?): Int = checkHresult(abiIADsServiceOperations_20(ptr, retval))
    fun get_Status(retval: CValuesRef<*>?): Int = memScoped { get_Status(retval?.getPointer(this)) }
    fun Start(): Int = checkHresult(abiIADsServiceOperations_21(ptr))
    fun Stop(): Int = checkHresult(abiIADsServiceOperations_22(ptr))
    fun Pause(): Int = checkHresult(abiIADsServiceOperations_23(ptr))
    fun Continue(): Int = checkHresult(abiIADsServiceOperations_24(ptr))
    fun SetPassword(bstrNewPassword: CPointer<*>?): Int = checkHresult(abiIADsServiceOperations_25(ptr, bstrNewPassword))
    fun SetPassword(bstrNewPassword: CValuesRef<*>?): Int = memScoped { SetPassword(bstrNewPassword?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d7b33f0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)
    }
}

interface IADsServiceOperationsImpl : IADsImpl {
    fun get_Status(retval: COpaquePointer?): Int
    fun Start(): Int
    fun Stop(): Int
    fun Pause(): Int
    fun Continue(): Int
    fun SetPassword(bstrNewPassword: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d7b33f0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d7b33f0u, 0x31cau, 0x11cfu, 0xa98a00aa006bc149uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).Continue() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsServiceOperationsImpl).SetPassword(a0) } },
            ))
        }
    }
}

private fun abiIADsSession_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSession_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSession_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSession_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSession_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSession_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsSession(ptr: COpaquePointer) : IADs(ptr) {
    fun get_User(retval: CPointer<*>?): Int = checkHresult(abiIADsSession_20(ptr, retval))
    fun get_User(retval: CValuesRef<*>?): Int = memScoped { get_User(retval?.getPointer(this)) }
    fun get_UserPath(retval: CPointer<*>?): Int = checkHresult(abiIADsSession_21(ptr, retval))
    fun get_UserPath(retval: CValuesRef<*>?): Int = memScoped { get_UserPath(retval?.getPointer(this)) }
    fun get_Computer(retval: CPointer<*>?): Int = checkHresult(abiIADsSession_22(ptr, retval))
    fun get_Computer(retval: CValuesRef<*>?): Int = memScoped { get_Computer(retval?.getPointer(this)) }
    fun get_ComputerPath(retval: CPointer<*>?): Int = checkHresult(abiIADsSession_23(ptr, retval))
    fun get_ComputerPath(retval: CValuesRef<*>?): Int = memScoped { get_ComputerPath(retval?.getPointer(this)) }
    fun get_ConnectTime(retval: CPointer<*>?): Int = checkHresult(abiIADsSession_24(ptr, retval))
    fun get_ConnectTime(retval: CValuesRef<*>?): Int = memScoped { get_ConnectTime(retval?.getPointer(this)) }
    fun get_IdleTime(retval: CPointer<*>?): Int = checkHresult(abiIADsSession_25(ptr, retval))
    fun get_IdleTime(retval: CValuesRef<*>?): Int = memScoped { get_IdleTime(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x398b7da0u, 0x4aabu, 0x11cfu, 0xae2c00aa006ebfb9uL)
    }
}

interface IADsSessionImpl : IADsImpl {
    fun get_User(retval: COpaquePointer?): Int
    fun get_UserPath(retval: COpaquePointer?): Int
    fun get_Computer(retval: COpaquePointer?): Int
    fun get_ComputerPath(retval: COpaquePointer?): Int
    fun get_ConnectTime(retval: COpaquePointer?): Int
    fun get_IdleTime(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x398b7da0u, 0x4aabu, 0x11cfu, 0xae2c00aa006ebfb9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x398b7da0u, 0x4aabu, 0x11cfu, 0xae2c00aa006ebfb9uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_User(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_UserPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_Computer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_ComputerPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_ConnectTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSessionImpl).get_IdleTime(a0) } },
            ))
        }
    }
}

private fun abiIADsSyntax_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsSyntax_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsSyntax(ptr: COpaquePointer) : IADs(ptr) {
    fun get_OleAutoDataType(retval: CPointer<*>?): Int = checkHresult(abiIADsSyntax_20(ptr, retval))
    fun get_OleAutoDataType(retval: CValuesRef<*>?): Int = memScoped { get_OleAutoDataType(retval?.getPointer(this)) }
    fun put_OleAutoDataType(lnOleAutoDataType: Int): Int = checkHresult(abiIADsSyntax_21(ptr, lnOleAutoDataType))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f93dd2u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL)
    }
}

interface IADsSyntaxImpl : IADsImpl {
    fun get_OleAutoDataType(retval: COpaquePointer?): Int
    fun put_OleAutoDataType(lnOleAutoDataType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f93dd2u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8f93dd2u, 0x4ae0u, 0x11cfu, 0x9e7300aa004a5691uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsSyntaxImpl).get_OleAutoDataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsSyntaxImpl).put_OleAutoDataType(a0) } },
            ))
        }
    }
}

private fun abiIADsTimestamp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTimestamp_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTimestamp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTimestamp_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsTimestamp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_WholeSeconds(retval: CPointer<*>?): Int = checkHresult(abiIADsTimestamp_7(ptr, retval))
    fun get_WholeSeconds(retval: CValuesRef<*>?): Int = memScoped { get_WholeSeconds(retval?.getPointer(this)) }
    fun put_WholeSeconds(lnWholeSeconds: Int): Int = checkHresult(abiIADsTimestamp_8(ptr, lnWholeSeconds))
    fun get_EventID(retval: CPointer<*>?): Int = checkHresult(abiIADsTimestamp_9(ptr, retval))
    fun get_EventID(retval: CValuesRef<*>?): Int = memScoped { get_EventID(retval?.getPointer(this)) }
    fun put_EventID(lnEventID: Int): Int = checkHresult(abiIADsTimestamp_10(ptr, lnEventID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2f5a901u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsTimestampImpl : windows.win32.system.com.IDispatchImpl {
    fun get_WholeSeconds(retval: COpaquePointer?): Int
    fun put_WholeSeconds(lnWholeSeconds: Int): Int
    fun get_EventID(retval: COpaquePointer?): Int
    fun put_EventID(lnEventID: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2f5a901u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2f5a901u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTimestampImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsTimestampImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsTimestampImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsTimestampImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTimestampImpl).get_WholeSeconds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTimestampImpl).put_WholeSeconds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTimestampImpl).get_EventID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTimestampImpl).put_EventID(a0) } },
            ))
        }
    }
}

private fun abiIADsTypedName_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTypedName_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTypedName_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTypedName_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsTypedName_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsTypedName_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IADsTypedName(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ObjectName(retval: CPointer<*>?): Int = checkHresult(abiIADsTypedName_7(ptr, retval))
    fun get_ObjectName(retval: CValuesRef<*>?): Int = memScoped { get_ObjectName(retval?.getPointer(this)) }
    fun put_ObjectName(bstrObjectName: CPointer<*>?): Int = checkHresult(abiIADsTypedName_8(ptr, bstrObjectName))
    fun put_ObjectName(bstrObjectName: CValuesRef<*>?): Int = memScoped { put_ObjectName(bstrObjectName?.getPointer(this)) }
    fun get_Level(retval: CPointer<*>?): Int = checkHresult(abiIADsTypedName_9(ptr, retval))
    fun get_Level(retval: CValuesRef<*>?): Int = memScoped { get_Level(retval?.getPointer(this)) }
    fun put_Level(lnLevel: Int): Int = checkHresult(abiIADsTypedName_10(ptr, lnLevel))
    fun get_Interval(retval: CPointer<*>?): Int = checkHresult(abiIADsTypedName_11(ptr, retval))
    fun get_Interval(retval: CValuesRef<*>?): Int = memScoped { get_Interval(retval?.getPointer(this)) }
    fun put_Interval(lnInterval: Int): Int = checkHresult(abiIADsTypedName_12(ptr, lnInterval))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb371a349u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)
    }
}

interface IADsTypedNameImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ObjectName(retval: COpaquePointer?): Int
    fun put_ObjectName(bstrObjectName: COpaquePointer?): Int
    fun get_Level(retval: COpaquePointer?): Int
    fun put_Level(lnLevel: Int): Int
    fun get_Interval(retval: COpaquePointer?): Int
    fun put_Interval(lnInterval: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb371a349u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb371a349u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).get_ObjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).put_ObjectName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).get_Level(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTypedNameImpl).put_Level(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsTypedNameImpl).get_Interval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsTypedNameImpl).put_Interval(a0) } },
            ))
        }
    }
}

private fun abiIADsUser_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_51(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_53(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_55(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_57(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_59(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_61(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_63(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_65(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_67(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_69(self: COpaquePointer?, a0: Short): Int = method(self, 69).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsUser_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_71(self: COpaquePointer?, a0: Double): Int = method(self, 71).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_73(self: COpaquePointer?, a0: Int): Int = method(self, 73).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_75(self: COpaquePointer?, a0: Int): Int = method(self, 75).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_77(self: COpaquePointer?, a0: Short): Int = method(self, 77).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsUser_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_79(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_81(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_83(self: COpaquePointer?, a0: Int): Int = method(self, 83).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_85(self: COpaquePointer?, a0: Int): Int = method(self, 85).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_87(self: COpaquePointer?, a0: Double): Int = method(self, 87).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_89(self: COpaquePointer?, a0: Int): Int = method(self, 89).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIADsUser_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_91(self: COpaquePointer?, a0: Short): Int = method(self, 91).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsUser_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_93(self: COpaquePointer?, a0: Short): Int = method(self, 93).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIADsUser_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_99(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 99).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_100(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_103(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_104(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 104).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_105(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 105).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIADsUser_106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_107(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 107).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 109).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsUser_110(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 110).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IADsUser(ptr: COpaquePointer) : IADs(ptr) {
    fun get_BadLoginAddress(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_20(ptr, retval))
    fun get_BadLoginAddress(retval: CValuesRef<*>?): Int = memScoped { get_BadLoginAddress(retval?.getPointer(this)) }
    fun get_BadLoginCount(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_21(ptr, retval))
    fun get_BadLoginCount(retval: CValuesRef<*>?): Int = memScoped { get_BadLoginCount(retval?.getPointer(this)) }
    fun get_LastLogin(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_22(ptr, retval))
    fun get_LastLogin(retval: CValuesRef<*>?): Int = memScoped { get_LastLogin(retval?.getPointer(this)) }
    fun get_LastLogoff(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_23(ptr, retval))
    fun get_LastLogoff(retval: CValuesRef<*>?): Int = memScoped { get_LastLogoff(retval?.getPointer(this)) }
    fun get_LastFailedLogin(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_24(ptr, retval))
    fun get_LastFailedLogin(retval: CValuesRef<*>?): Int = memScoped { get_LastFailedLogin(retval?.getPointer(this)) }
    fun get_PasswordLastChanged(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_25(ptr, retval))
    fun get_PasswordLastChanged(retval: CValuesRef<*>?): Int = memScoped { get_PasswordLastChanged(retval?.getPointer(this)) }
    fun get_Description(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_26(ptr, retval))
    fun get_Description(retval: CValuesRef<*>?): Int = memScoped { get_Description(retval?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIADsUser_27(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_Division(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_28(ptr, retval))
    fun get_Division(retval: CValuesRef<*>?): Int = memScoped { get_Division(retval?.getPointer(this)) }
    fun put_Division(bstrDivision: CPointer<*>?): Int = checkHresult(abiIADsUser_29(ptr, bstrDivision))
    fun put_Division(bstrDivision: CValuesRef<*>?): Int = memScoped { put_Division(bstrDivision?.getPointer(this)) }
    fun get_Department(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_30(ptr, retval))
    fun get_Department(retval: CValuesRef<*>?): Int = memScoped { get_Department(retval?.getPointer(this)) }
    fun put_Department(bstrDepartment: CPointer<*>?): Int = checkHresult(abiIADsUser_31(ptr, bstrDepartment))
    fun put_Department(bstrDepartment: CValuesRef<*>?): Int = memScoped { put_Department(bstrDepartment?.getPointer(this)) }
    fun get_EmployeeID(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_32(ptr, retval))
    fun get_EmployeeID(retval: CValuesRef<*>?): Int = memScoped { get_EmployeeID(retval?.getPointer(this)) }
    fun put_EmployeeID(bstrEmployeeID: CPointer<*>?): Int = checkHresult(abiIADsUser_33(ptr, bstrEmployeeID))
    fun put_EmployeeID(bstrEmployeeID: CValuesRef<*>?): Int = memScoped { put_EmployeeID(bstrEmployeeID?.getPointer(this)) }
    fun get_FullName(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_34(ptr, retval))
    fun get_FullName(retval: CValuesRef<*>?): Int = memScoped { get_FullName(retval?.getPointer(this)) }
    fun put_FullName(bstrFullName: CPointer<*>?): Int = checkHresult(abiIADsUser_35(ptr, bstrFullName))
    fun put_FullName(bstrFullName: CValuesRef<*>?): Int = memScoped { put_FullName(bstrFullName?.getPointer(this)) }
    fun get_FirstName(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_36(ptr, retval))
    fun get_FirstName(retval: CValuesRef<*>?): Int = memScoped { get_FirstName(retval?.getPointer(this)) }
    fun put_FirstName(bstrFirstName: CPointer<*>?): Int = checkHresult(abiIADsUser_37(ptr, bstrFirstName))
    fun put_FirstName(bstrFirstName: CValuesRef<*>?): Int = memScoped { put_FirstName(bstrFirstName?.getPointer(this)) }
    fun get_LastName(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_38(ptr, retval))
    fun get_LastName(retval: CValuesRef<*>?): Int = memScoped { get_LastName(retval?.getPointer(this)) }
    fun put_LastName(bstrLastName: CPointer<*>?): Int = checkHresult(abiIADsUser_39(ptr, bstrLastName))
    fun put_LastName(bstrLastName: CValuesRef<*>?): Int = memScoped { put_LastName(bstrLastName?.getPointer(this)) }
    fun get_OtherName(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_40(ptr, retval))
    fun get_OtherName(retval: CValuesRef<*>?): Int = memScoped { get_OtherName(retval?.getPointer(this)) }
    fun put_OtherName(bstrOtherName: CPointer<*>?): Int = checkHresult(abiIADsUser_41(ptr, bstrOtherName))
    fun put_OtherName(bstrOtherName: CValuesRef<*>?): Int = memScoped { put_OtherName(bstrOtherName?.getPointer(this)) }
    fun get_NamePrefix(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_42(ptr, retval))
    fun get_NamePrefix(retval: CValuesRef<*>?): Int = memScoped { get_NamePrefix(retval?.getPointer(this)) }
    fun put_NamePrefix(bstrNamePrefix: CPointer<*>?): Int = checkHresult(abiIADsUser_43(ptr, bstrNamePrefix))
    fun put_NamePrefix(bstrNamePrefix: CValuesRef<*>?): Int = memScoped { put_NamePrefix(bstrNamePrefix?.getPointer(this)) }
    fun get_NameSuffix(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_44(ptr, retval))
    fun get_NameSuffix(retval: CValuesRef<*>?): Int = memScoped { get_NameSuffix(retval?.getPointer(this)) }
    fun put_NameSuffix(bstrNameSuffix: CPointer<*>?): Int = checkHresult(abiIADsUser_45(ptr, bstrNameSuffix))
    fun put_NameSuffix(bstrNameSuffix: CValuesRef<*>?): Int = memScoped { put_NameSuffix(bstrNameSuffix?.getPointer(this)) }
    fun get_Title(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_46(ptr, retval))
    fun get_Title(retval: CValuesRef<*>?): Int = memScoped { get_Title(retval?.getPointer(this)) }
    fun put_Title(bstrTitle: CPointer<*>?): Int = checkHresult(abiIADsUser_47(ptr, bstrTitle))
    fun put_Title(bstrTitle: CValuesRef<*>?): Int = memScoped { put_Title(bstrTitle?.getPointer(this)) }
    fun get_Manager(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_48(ptr, retval))
    fun get_Manager(retval: CValuesRef<*>?): Int = memScoped { get_Manager(retval?.getPointer(this)) }
    fun put_Manager(bstrManager: CPointer<*>?): Int = checkHresult(abiIADsUser_49(ptr, bstrManager))
    fun put_Manager(bstrManager: CValuesRef<*>?): Int = memScoped { put_Manager(bstrManager?.getPointer(this)) }
    fun get_TelephoneHome(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_50(ptr, retval))
    fun get_TelephoneHome(retval: CValuesRef<*>?): Int = memScoped { get_TelephoneHome(retval?.getPointer(this)) }
    fun put_TelephoneHome(vTelephoneHome: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_51(ptr, vTelephoneHome))
    fun get_TelephoneMobile(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_52(ptr, retval))
    fun get_TelephoneMobile(retval: CValuesRef<*>?): Int = memScoped { get_TelephoneMobile(retval?.getPointer(this)) }
    fun put_TelephoneMobile(vTelephoneMobile: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_53(ptr, vTelephoneMobile))
    fun get_TelephoneNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_54(ptr, retval))
    fun get_TelephoneNumber(retval: CValuesRef<*>?): Int = memScoped { get_TelephoneNumber(retval?.getPointer(this)) }
    fun put_TelephoneNumber(vTelephoneNumber: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_55(ptr, vTelephoneNumber))
    fun get_TelephonePager(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_56(ptr, retval))
    fun get_TelephonePager(retval: CValuesRef<*>?): Int = memScoped { get_TelephonePager(retval?.getPointer(this)) }
    fun put_TelephonePager(vTelephonePager: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_57(ptr, vTelephonePager))
    fun get_FaxNumber(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_58(ptr, retval))
    fun get_FaxNumber(retval: CValuesRef<*>?): Int = memScoped { get_FaxNumber(retval?.getPointer(this)) }
    fun put_FaxNumber(vFaxNumber: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_59(ptr, vFaxNumber))
    fun get_OfficeLocations(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_60(ptr, retval))
    fun get_OfficeLocations(retval: CValuesRef<*>?): Int = memScoped { get_OfficeLocations(retval?.getPointer(this)) }
    fun put_OfficeLocations(vOfficeLocations: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_61(ptr, vOfficeLocations))
    fun get_PostalAddresses(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_62(ptr, retval))
    fun get_PostalAddresses(retval: CValuesRef<*>?): Int = memScoped { get_PostalAddresses(retval?.getPointer(this)) }
    fun put_PostalAddresses(vPostalAddresses: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_63(ptr, vPostalAddresses))
    fun get_PostalCodes(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_64(ptr, retval))
    fun get_PostalCodes(retval: CValuesRef<*>?): Int = memScoped { get_PostalCodes(retval?.getPointer(this)) }
    fun put_PostalCodes(vPostalCodes: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_65(ptr, vPostalCodes))
    fun get_SeeAlso(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_66(ptr, retval))
    fun get_SeeAlso(retval: CValuesRef<*>?): Int = memScoped { get_SeeAlso(retval?.getPointer(this)) }
    fun put_SeeAlso(vSeeAlso: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_67(ptr, vSeeAlso))
    fun get_AccountDisabled(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_68(ptr, retval))
    fun get_AccountDisabled(retval: CValuesRef<*>?): Int = memScoped { get_AccountDisabled(retval?.getPointer(this)) }
    fun put_AccountDisabled(fAccountDisabled: Short): Int = checkHresult(abiIADsUser_69(ptr, fAccountDisabled))
    fun get_AccountExpirationDate(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_70(ptr, retval))
    fun get_AccountExpirationDate(retval: CValuesRef<*>?): Int = memScoped { get_AccountExpirationDate(retval?.getPointer(this)) }
    fun put_AccountExpirationDate(daAccountExpirationDate: Double): Int = checkHresult(abiIADsUser_71(ptr, daAccountExpirationDate))
    fun get_GraceLoginsAllowed(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_72(ptr, retval))
    fun get_GraceLoginsAllowed(retval: CValuesRef<*>?): Int = memScoped { get_GraceLoginsAllowed(retval?.getPointer(this)) }
    fun put_GraceLoginsAllowed(lnGraceLoginsAllowed: Int): Int = checkHresult(abiIADsUser_73(ptr, lnGraceLoginsAllowed))
    fun get_GraceLoginsRemaining(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_74(ptr, retval))
    fun get_GraceLoginsRemaining(retval: CValuesRef<*>?): Int = memScoped { get_GraceLoginsRemaining(retval?.getPointer(this)) }
    fun put_GraceLoginsRemaining(lnGraceLoginsRemaining: Int): Int = checkHresult(abiIADsUser_75(ptr, lnGraceLoginsRemaining))
    fun get_IsAccountLocked(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_76(ptr, retval))
    fun get_IsAccountLocked(retval: CValuesRef<*>?): Int = memScoped { get_IsAccountLocked(retval?.getPointer(this)) }
    fun put_IsAccountLocked(fIsAccountLocked: Short): Int = checkHresult(abiIADsUser_77(ptr, fIsAccountLocked))
    fun get_LoginHours(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_78(ptr, retval))
    fun get_LoginHours(retval: CValuesRef<*>?): Int = memScoped { get_LoginHours(retval?.getPointer(this)) }
    fun put_LoginHours(vLoginHours: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_79(ptr, vLoginHours))
    fun get_LoginWorkstations(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_80(ptr, retval))
    fun get_LoginWorkstations(retval: CValuesRef<*>?): Int = memScoped { get_LoginWorkstations(retval?.getPointer(this)) }
    fun put_LoginWorkstations(vLoginWorkstations: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_81(ptr, vLoginWorkstations))
    fun get_MaxLogins(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_82(ptr, retval))
    fun get_MaxLogins(retval: CValuesRef<*>?): Int = memScoped { get_MaxLogins(retval?.getPointer(this)) }
    fun put_MaxLogins(lnMaxLogins: Int): Int = checkHresult(abiIADsUser_83(ptr, lnMaxLogins))
    fun get_MaxStorage(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_84(ptr, retval))
    fun get_MaxStorage(retval: CValuesRef<*>?): Int = memScoped { get_MaxStorage(retval?.getPointer(this)) }
    fun put_MaxStorage(lnMaxStorage: Int): Int = checkHresult(abiIADsUser_85(ptr, lnMaxStorage))
    fun get_PasswordExpirationDate(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_86(ptr, retval))
    fun get_PasswordExpirationDate(retval: CValuesRef<*>?): Int = memScoped { get_PasswordExpirationDate(retval?.getPointer(this)) }
    fun put_PasswordExpirationDate(daPasswordExpirationDate: Double): Int = checkHresult(abiIADsUser_87(ptr, daPasswordExpirationDate))
    fun get_PasswordMinimumLength(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_88(ptr, retval))
    fun get_PasswordMinimumLength(retval: CValuesRef<*>?): Int = memScoped { get_PasswordMinimumLength(retval?.getPointer(this)) }
    fun put_PasswordMinimumLength(lnPasswordMinimumLength: Int): Int = checkHresult(abiIADsUser_89(ptr, lnPasswordMinimumLength))
    fun get_PasswordRequired(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_90(ptr, retval))
    fun get_PasswordRequired(retval: CValuesRef<*>?): Int = memScoped { get_PasswordRequired(retval?.getPointer(this)) }
    fun put_PasswordRequired(fPasswordRequired: Short): Int = checkHresult(abiIADsUser_91(ptr, fPasswordRequired))
    fun get_RequireUniquePassword(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_92(ptr, retval))
    fun get_RequireUniquePassword(retval: CValuesRef<*>?): Int = memScoped { get_RequireUniquePassword(retval?.getPointer(this)) }
    fun put_RequireUniquePassword(fRequireUniquePassword: Short): Int = checkHresult(abiIADsUser_93(ptr, fRequireUniquePassword))
    fun get_EmailAddress(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_94(ptr, retval))
    fun get_EmailAddress(retval: CValuesRef<*>?): Int = memScoped { get_EmailAddress(retval?.getPointer(this)) }
    fun put_EmailAddress(bstrEmailAddress: CPointer<*>?): Int = checkHresult(abiIADsUser_95(ptr, bstrEmailAddress))
    fun put_EmailAddress(bstrEmailAddress: CValuesRef<*>?): Int = memScoped { put_EmailAddress(bstrEmailAddress?.getPointer(this)) }
    fun get_HomeDirectory(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_96(ptr, retval))
    fun get_HomeDirectory(retval: CValuesRef<*>?): Int = memScoped { get_HomeDirectory(retval?.getPointer(this)) }
    fun put_HomeDirectory(bstrHomeDirectory: CPointer<*>?): Int = checkHresult(abiIADsUser_97(ptr, bstrHomeDirectory))
    fun put_HomeDirectory(bstrHomeDirectory: CValuesRef<*>?): Int = memScoped { put_HomeDirectory(bstrHomeDirectory?.getPointer(this)) }
    fun get_Languages(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_98(ptr, retval))
    fun get_Languages(retval: CValuesRef<*>?): Int = memScoped { get_Languages(retval?.getPointer(this)) }
    fun put_Languages(vLanguages: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_99(ptr, vLanguages))
    fun get_Profile(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_100(ptr, retval))
    fun get_Profile(retval: CValuesRef<*>?): Int = memScoped { get_Profile(retval?.getPointer(this)) }
    fun put_Profile(bstrProfile: CPointer<*>?): Int = checkHresult(abiIADsUser_101(ptr, bstrProfile))
    fun put_Profile(bstrProfile: CValuesRef<*>?): Int = memScoped { put_Profile(bstrProfile?.getPointer(this)) }
    fun get_LoginScript(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_102(ptr, retval))
    fun get_LoginScript(retval: CValuesRef<*>?): Int = memScoped { get_LoginScript(retval?.getPointer(this)) }
    fun put_LoginScript(bstrLoginScript: CPointer<*>?): Int = checkHresult(abiIADsUser_103(ptr, bstrLoginScript))
    fun put_LoginScript(bstrLoginScript: CValuesRef<*>?): Int = memScoped { put_LoginScript(bstrLoginScript?.getPointer(this)) }
    fun get_Picture(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_104(ptr, retval))
    fun get_Picture(retval: CValuesRef<*>?): Int = memScoped { get_Picture(retval?.getPointer(this)) }
    fun put_Picture(vPicture: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIADsUser_105(ptr, vPicture))
    fun get_HomePage(retval: CPointer<*>?): Int = checkHresult(abiIADsUser_106(ptr, retval))
    fun get_HomePage(retval: CValuesRef<*>?): Int = memScoped { get_HomePage(retval?.getPointer(this)) }
    fun put_HomePage(bstrHomePage: CPointer<*>?): Int = checkHresult(abiIADsUser_107(ptr, bstrHomePage))
    fun put_HomePage(bstrHomePage: CValuesRef<*>?): Int = memScoped { put_HomePage(bstrHomePage?.getPointer(this)) }
    fun Groups(ppGroups: CPointer<*>?): Int = checkHresult(abiIADsUser_108(ptr, ppGroups))
    fun Groups(ppGroups: CValuesRef<*>?): Int = memScoped { Groups(ppGroups?.getPointer(this)) }
    fun SetPassword(NewPassword: CPointer<*>?): Int = checkHresult(abiIADsUser_109(ptr, NewPassword))
    fun SetPassword(NewPassword: CValuesRef<*>?): Int = memScoped { SetPassword(NewPassword?.getPointer(this)) }
    fun ChangePassword(bstrOldPassword: CPointer<*>?, bstrNewPassword: CPointer<*>?): Int = checkHresult(abiIADsUser_110(ptr, bstrOldPassword, bstrNewPassword))
    fun ChangePassword(bstrOldPassword: CValuesRef<*>?, bstrNewPassword: CValuesRef<*>?): Int = memScoped { ChangePassword(bstrOldPassword?.getPointer(this), bstrNewPassword?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e37e320u, 0x17e2u, 0x11cfu, 0xabc402608c9e7553uL)
    }
}

interface IADsUserImpl : IADsImpl {
    fun get_BadLoginAddress(retval: COpaquePointer?): Int
    fun get_BadLoginCount(retval: COpaquePointer?): Int
    fun get_LastLogin(retval: COpaquePointer?): Int
    fun get_LastLogoff(retval: COpaquePointer?): Int
    fun get_LastFailedLogin(retval: COpaquePointer?): Int
    fun get_PasswordLastChanged(retval: COpaquePointer?): Int
    fun get_Description(retval: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_Division(retval: COpaquePointer?): Int
    fun put_Division(bstrDivision: COpaquePointer?): Int
    fun get_Department(retval: COpaquePointer?): Int
    fun put_Department(bstrDepartment: COpaquePointer?): Int
    fun get_EmployeeID(retval: COpaquePointer?): Int
    fun put_EmployeeID(bstrEmployeeID: COpaquePointer?): Int
    fun get_FullName(retval: COpaquePointer?): Int
    fun put_FullName(bstrFullName: COpaquePointer?): Int
    fun get_FirstName(retval: COpaquePointer?): Int
    fun put_FirstName(bstrFirstName: COpaquePointer?): Int
    fun get_LastName(retval: COpaquePointer?): Int
    fun put_LastName(bstrLastName: COpaquePointer?): Int
    fun get_OtherName(retval: COpaquePointer?): Int
    fun put_OtherName(bstrOtherName: COpaquePointer?): Int
    fun get_NamePrefix(retval: COpaquePointer?): Int
    fun put_NamePrefix(bstrNamePrefix: COpaquePointer?): Int
    fun get_NameSuffix(retval: COpaquePointer?): Int
    fun put_NameSuffix(bstrNameSuffix: COpaquePointer?): Int
    fun get_Title(retval: COpaquePointer?): Int
    fun put_Title(bstrTitle: COpaquePointer?): Int
    fun get_Manager(retval: COpaquePointer?): Int
    fun put_Manager(bstrManager: COpaquePointer?): Int
    fun get_TelephoneHome(retval: COpaquePointer?): Int
    fun get_TelephoneMobile(retval: COpaquePointer?): Int
    fun get_TelephoneNumber(retval: COpaquePointer?): Int
    fun get_TelephonePager(retval: COpaquePointer?): Int
    fun get_FaxNumber(retval: COpaquePointer?): Int
    fun get_OfficeLocations(retval: COpaquePointer?): Int
    fun get_PostalAddresses(retval: COpaquePointer?): Int
    fun get_PostalCodes(retval: COpaquePointer?): Int
    fun get_SeeAlso(retval: COpaquePointer?): Int
    fun get_AccountDisabled(retval: COpaquePointer?): Int
    fun put_AccountDisabled(fAccountDisabled: Short): Int
    fun get_AccountExpirationDate(retval: COpaquePointer?): Int
    fun put_AccountExpirationDate(daAccountExpirationDate: Double): Int
    fun get_GraceLoginsAllowed(retval: COpaquePointer?): Int
    fun put_GraceLoginsAllowed(lnGraceLoginsAllowed: Int): Int
    fun get_GraceLoginsRemaining(retval: COpaquePointer?): Int
    fun put_GraceLoginsRemaining(lnGraceLoginsRemaining: Int): Int
    fun get_IsAccountLocked(retval: COpaquePointer?): Int
    fun put_IsAccountLocked(fIsAccountLocked: Short): Int
    fun get_LoginHours(retval: COpaquePointer?): Int
    fun get_LoginWorkstations(retval: COpaquePointer?): Int
    fun get_MaxLogins(retval: COpaquePointer?): Int
    fun put_MaxLogins(lnMaxLogins: Int): Int
    fun get_MaxStorage(retval: COpaquePointer?): Int
    fun put_MaxStorage(lnMaxStorage: Int): Int
    fun get_PasswordExpirationDate(retval: COpaquePointer?): Int
    fun put_PasswordExpirationDate(daPasswordExpirationDate: Double): Int
    fun get_PasswordMinimumLength(retval: COpaquePointer?): Int
    fun put_PasswordMinimumLength(lnPasswordMinimumLength: Int): Int
    fun get_PasswordRequired(retval: COpaquePointer?): Int
    fun put_PasswordRequired(fPasswordRequired: Short): Int
    fun get_RequireUniquePassword(retval: COpaquePointer?): Int
    fun put_RequireUniquePassword(fRequireUniquePassword: Short): Int
    fun get_EmailAddress(retval: COpaquePointer?): Int
    fun put_EmailAddress(bstrEmailAddress: COpaquePointer?): Int
    fun get_HomeDirectory(retval: COpaquePointer?): Int
    fun put_HomeDirectory(bstrHomeDirectory: COpaquePointer?): Int
    fun get_Languages(retval: COpaquePointer?): Int
    fun get_Profile(retval: COpaquePointer?): Int
    fun put_Profile(bstrProfile: COpaquePointer?): Int
    fun get_LoginScript(retval: COpaquePointer?): Int
    fun put_LoginScript(bstrLoginScript: COpaquePointer?): Int
    fun get_Picture(retval: COpaquePointer?): Int
    fun get_HomePage(retval: COpaquePointer?): Int
    fun put_HomePage(bstrHomePage: COpaquePointer?): Int
    fun Groups(ppGroups: COpaquePointer?): Int
    fun SetPassword(NewPassword: COpaquePointer?): Int
    fun ChangePassword(bstrOldPassword: COpaquePointer?, bstrNewPassword: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e37e320u, 0x17e2u, 0x11cfu, 0xabc402608c9e7553uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e37e320u, 0x17e2u, 0x11cfu, 0xabc402608c9e7553uL), guidOf(0xfd8256d0u, 0xfd15u, 0x11ceu, 0xabc402608c9e7553uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Class(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_GUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_ADsPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Schema(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).GetInfo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).SetInfo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).Get(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).GetEx(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_BadLoginAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_BadLoginCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LastLogin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LastLogoff(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LastFailedLogin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_PasswordLastChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Division(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_Division(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Department(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_Department(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_EmployeeID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_EmployeeID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_FullName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_FullName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_FirstName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_FirstName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LastName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_LastName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_OtherName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_OtherName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_NamePrefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_NamePrefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_NameSuffix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_NameSuffix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Manager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_Manager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_TelephoneHome(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_TelephoneMobile(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_TelephoneNumber(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_TelephonePager(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_FaxNumber(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_OfficeLocations(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_PostalAddresses(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_PostalCodes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_SeeAlso(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_AccountDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsUserImpl).put_AccountDisabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_AccountExpirationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsUserImpl).put_AccountExpirationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_GraceLoginsAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsUserImpl).put_GraceLoginsAllowed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_GraceLoginsRemaining(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsUserImpl).put_GraceLoginsRemaining(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_IsAccountLocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsUserImpl).put_IsAccountLocked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LoginHours(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LoginWorkstations(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_MaxLogins(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsUserImpl).put_MaxLogins(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_MaxStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsUserImpl).put_MaxStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_PasswordExpirationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IADsUserImpl).put_PasswordExpirationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_PasswordMinimumLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IADsUserImpl).put_PasswordMinimumLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_PasswordRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsUserImpl).put_PasswordRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_RequireUniquePassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IADsUserImpl).put_RequireUniquePassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_EmailAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_EmailAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_HomeDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_HomeDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Languages(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_Profile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_LoginScript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_LoginScript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_Picture(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).get_HomePage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).put_HomePage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).Groups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).SetPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IADsUserImpl).ChangePassword(a0, a1) } },
            ))
        }
    }
}

private fun abiIADsWinNTSystemInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsWinNTSystemInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsWinNTSystemInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIADsWinNTSystemInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADsWinNTSystemInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_UserName(retval: CPointer<*>?): Int = checkHresult(abiIADsWinNTSystemInfo_7(ptr, retval))
    fun get_UserName(retval: CValuesRef<*>?): Int = memScoped { get_UserName(retval?.getPointer(this)) }
    fun get_ComputerName(retval: CPointer<*>?): Int = checkHresult(abiIADsWinNTSystemInfo_8(ptr, retval))
    fun get_ComputerName(retval: CValuesRef<*>?): Int = memScoped { get_ComputerName(retval?.getPointer(this)) }
    fun get_DomainName(retval: CPointer<*>?): Int = checkHresult(abiIADsWinNTSystemInfo_9(ptr, retval))
    fun get_DomainName(retval: CValuesRef<*>?): Int = memScoped { get_DomainName(retval?.getPointer(this)) }
    fun get_PDC(retval: CPointer<*>?): Int = checkHresult(abiIADsWinNTSystemInfo_10(ptr, retval))
    fun get_PDC(retval: CValuesRef<*>?): Int = memScoped { get_PDC(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c6d65dcu, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL)
    }
}

interface IADsWinNTSystemInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_UserName(retval: COpaquePointer?): Int
    fun get_ComputerName(retval: COpaquePointer?): Int
    fun get_DomainName(retval: COpaquePointer?): Int
    fun get_PDC(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c6d65dcu, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c6d65dcu, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).get_UserName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).get_ComputerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).get_DomainName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADsWinNTSystemInfoImpl).get_PDC(a0) } },
            ))
        }
    }
}

private fun abiICommonQuery_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ICommonQuery(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenQueryWindow(hwndParent: CPointer<*>?, pQueryWnd: CPointer<*>?, ppDataObject: CPointer<*>?): Int = checkHresult(abiICommonQuery_3(ptr, hwndParent, pQueryWnd, ppDataObject))
    fun OpenQueryWindow(hwndParent: CValuesRef<*>?, pQueryWnd: CValuesRef<*>?, ppDataObject: CValuesRef<*>?): Int = memScoped { OpenQueryWindow(hwndParent?.getPointer(this), pQueryWnd?.getPointer(this), ppDataObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab50dec0u, 0x6f1du, 0x11d0u, 0xa1c400aa00c16e65uL)
    }
}

interface ICommonQueryImpl {
    fun OpenQueryWindow(hwndParent: COpaquePointer?, pQueryWnd: COpaquePointer?, ppDataObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab50dec0u, 0x6f1du, 0x11d0u, 0xa1c400aa00c16e65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab50dec0u, 0x6f1du, 0x11d0u, 0xa1c400aa00c16e65uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICommonQueryImpl).OpenQueryWindow(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDirectoryObject_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectoryObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDirectoryObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDirectoryObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIDirectoryObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectoryObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectInformation(ppObjInfo: CPointer<*>?): Int = checkHresult(abiIDirectoryObject_3(ptr, ppObjInfo))
    fun GetObjectInformation(ppObjInfo: CValuesRef<*>?): Int = memScoped { GetObjectInformation(ppObjInfo?.getPointer(this)) }
    fun GetObjectAttributes(pAttributeNames: CPointer<*>?, dwNumberAttributes: UInt, ppAttributeEntries: CPointer<*>?, pdwNumAttributesReturned: CPointer<*>?): Int = checkHresult(abiIDirectoryObject_4(ptr, pAttributeNames, dwNumberAttributes, ppAttributeEntries, pdwNumAttributesReturned))
    fun GetObjectAttributes(pAttributeNames: CValuesRef<*>?, dwNumberAttributes: UInt, ppAttributeEntries: CValuesRef<*>?, pdwNumAttributesReturned: CValuesRef<*>?): Int = memScoped { GetObjectAttributes(pAttributeNames?.getPointer(this), dwNumberAttributes, ppAttributeEntries?.getPointer(this), pdwNumAttributesReturned?.getPointer(this)) }
    fun SetObjectAttributes(pAttributeEntries: CPointer<*>?, dwNumAttributes: UInt, pdwNumAttributesModified: CPointer<*>?): Int = checkHresult(abiIDirectoryObject_5(ptr, pAttributeEntries, dwNumAttributes, pdwNumAttributesModified))
    fun SetObjectAttributes(pAttributeEntries: CValuesRef<*>?, dwNumAttributes: UInt, pdwNumAttributesModified: CValuesRef<*>?): Int = memScoped { SetObjectAttributes(pAttributeEntries?.getPointer(this), dwNumAttributes, pdwNumAttributesModified?.getPointer(this)) }
    fun CreateDSObject(pszRDNName: CPointer<*>?, pAttributeEntries: CPointer<*>?, dwNumAttributes: UInt, ppObject: CPointer<*>?): Int = checkHresult(abiIDirectoryObject_6(ptr, pszRDNName, pAttributeEntries, dwNumAttributes, ppObject))
    fun CreateDSObject(pszRDNName: CValuesRef<*>?, pAttributeEntries: CValuesRef<*>?, dwNumAttributes: UInt, ppObject: CValuesRef<*>?): Int = memScoped { CreateDSObject(pszRDNName?.getPointer(this), pAttributeEntries?.getPointer(this), dwNumAttributes, ppObject?.getPointer(this)) }
    fun DeleteDSObject(pszRDNName: CPointer<*>?): Int = checkHresult(abiIDirectoryObject_7(ptr, pszRDNName))
    fun DeleteDSObject(pszRDNName: CValuesRef<*>?): Int = memScoped { DeleteDSObject(pszRDNName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe798de2cu, 0x22e4u, 0x11d0u, 0x84fe00c04fd8d503uL)
    }
}

interface IDirectoryObjectImpl {
    fun GetObjectInformation(ppObjInfo: COpaquePointer?): Int
    fun GetObjectAttributes(pAttributeNames: COpaquePointer?, dwNumberAttributes: UInt, ppAttributeEntries: COpaquePointer?, pdwNumAttributesReturned: COpaquePointer?): Int
    fun SetObjectAttributes(pAttributeEntries: COpaquePointer?, dwNumAttributes: UInt, pdwNumAttributesModified: COpaquePointer?): Int
    fun CreateDSObject(pszRDNName: COpaquePointer?, pAttributeEntries: COpaquePointer?, dwNumAttributes: UInt, ppObject: COpaquePointer?): Int
    fun DeleteDSObject(pszRDNName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe798de2cu, 0x22e4u, 0x11d0u, 0x84fe00c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe798de2cu, 0x22e4u, 0x11d0u, 0x84fe00c04fd8d503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectoryObjectImpl).GetObjectInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectoryObjectImpl).GetObjectAttributes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDirectoryObjectImpl).SetObjectAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDirectoryObjectImpl).CreateDSObject(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectoryObjectImpl).DeleteDSObject(a0) } },
            ))
        }
    }
}

private fun abiIDirectorySchemaMgmt_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDirectorySchemaMgmt_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectorySchemaMgmt_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectorySchemaMgmt_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectorySchemaMgmt_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDirectorySchemaMgmt_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectorySchemaMgmt_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectorySchemaMgmt_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectorySchemaMgmt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumAttributes(ppszAttrNames: CPointer<*>?, dwNumAttributes: UInt, ppAttrDefinition: CPointer<*>?, pdwNumAttributes: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_3(ptr, ppszAttrNames, dwNumAttributes, ppAttrDefinition, pdwNumAttributes))
    fun EnumAttributes(ppszAttrNames: CValuesRef<*>?, dwNumAttributes: UInt, ppAttrDefinition: CValuesRef<*>?, pdwNumAttributes: CValuesRef<*>?): Int = memScoped { EnumAttributes(ppszAttrNames?.getPointer(this), dwNumAttributes, ppAttrDefinition?.getPointer(this), pdwNumAttributes?.getPointer(this)) }
    fun CreateAttributeDefinition(pszAttributeName: CPointer<*>?, pAttributeDefinition: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_4(ptr, pszAttributeName, pAttributeDefinition))
    fun CreateAttributeDefinition(pszAttributeName: CValuesRef<*>?, pAttributeDefinition: CValuesRef<*>?): Int = memScoped { CreateAttributeDefinition(pszAttributeName?.getPointer(this), pAttributeDefinition?.getPointer(this)) }
    fun WriteAttributeDefinition(pszAttributeName: CPointer<*>?, pAttributeDefinition: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_5(ptr, pszAttributeName, pAttributeDefinition))
    fun WriteAttributeDefinition(pszAttributeName: CValuesRef<*>?, pAttributeDefinition: CValuesRef<*>?): Int = memScoped { WriteAttributeDefinition(pszAttributeName?.getPointer(this), pAttributeDefinition?.getPointer(this)) }
    fun DeleteAttributeDefinition(pszAttributeName: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_6(ptr, pszAttributeName))
    fun DeleteAttributeDefinition(pszAttributeName: CValuesRef<*>?): Int = memScoped { DeleteAttributeDefinition(pszAttributeName?.getPointer(this)) }
    fun EnumClasses(ppszClassNames: CPointer<*>?, dwNumClasses: UInt, ppClassDefinition: CPointer<*>?, pdwNumClasses: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_7(ptr, ppszClassNames, dwNumClasses, ppClassDefinition, pdwNumClasses))
    fun EnumClasses(ppszClassNames: CValuesRef<*>?, dwNumClasses: UInt, ppClassDefinition: CValuesRef<*>?, pdwNumClasses: CValuesRef<*>?): Int = memScoped { EnumClasses(ppszClassNames?.getPointer(this), dwNumClasses, ppClassDefinition?.getPointer(this), pdwNumClasses?.getPointer(this)) }
    fun WriteClassDefinition(pszClassName: CPointer<*>?, pClassDefinition: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_8(ptr, pszClassName, pClassDefinition))
    fun WriteClassDefinition(pszClassName: CValuesRef<*>?, pClassDefinition: CValuesRef<*>?): Int = memScoped { WriteClassDefinition(pszClassName?.getPointer(this), pClassDefinition?.getPointer(this)) }
    fun CreateClassDefinition(pszClassName: CPointer<*>?, pClassDefinition: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_9(ptr, pszClassName, pClassDefinition))
    fun CreateClassDefinition(pszClassName: CValuesRef<*>?, pClassDefinition: CValuesRef<*>?): Int = memScoped { CreateClassDefinition(pszClassName?.getPointer(this), pClassDefinition?.getPointer(this)) }
    fun DeleteClassDefinition(pszClassName: CPointer<*>?): Int = checkHresult(abiIDirectorySchemaMgmt_10(ptr, pszClassName))
    fun DeleteClassDefinition(pszClassName: CValuesRef<*>?): Int = memScoped { DeleteClassDefinition(pszClassName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75db3b9cu, 0xa4d8u, 0x11d0u, 0xa79c00c04fd8d5a8uL)
    }
}

interface IDirectorySchemaMgmtImpl {
    fun EnumAttributes(ppszAttrNames: COpaquePointer?, dwNumAttributes: UInt, ppAttrDefinition: COpaquePointer?, pdwNumAttributes: COpaquePointer?): Int
    fun CreateAttributeDefinition(pszAttributeName: COpaquePointer?, pAttributeDefinition: COpaquePointer?): Int
    fun WriteAttributeDefinition(pszAttributeName: COpaquePointer?, pAttributeDefinition: COpaquePointer?): Int
    fun DeleteAttributeDefinition(pszAttributeName: COpaquePointer?): Int
    fun EnumClasses(ppszClassNames: COpaquePointer?, dwNumClasses: UInt, ppClassDefinition: COpaquePointer?, pdwNumClasses: COpaquePointer?): Int
    fun WriteClassDefinition(pszClassName: COpaquePointer?, pClassDefinition: COpaquePointer?): Int
    fun CreateClassDefinition(pszClassName: COpaquePointer?, pClassDefinition: COpaquePointer?): Int
    fun DeleteClassDefinition(pszClassName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75db3b9cu, 0xa4d8u, 0x11d0u, 0xa79c00c04fd8d5a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75db3b9cu, 0xa4d8u, 0x11d0u, 0xa79c00c04fd8d5a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).EnumAttributes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).CreateAttributeDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).WriteAttributeDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).DeleteAttributeDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).EnumClasses(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).WriteClassDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).CreateClassDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectorySchemaMgmtImpl).DeleteClassDefinition(a0) } },
            ))
        }
    }
}

private fun abiIDirectorySearch_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectorySearch_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIDirectorySearch_5(self: COpaquePointer?, a0: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDirectorySearch_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDirectorySearch_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDirectorySearch_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDirectorySearch_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDirectorySearch_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDirectorySearch_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectorySearch_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

open class IDirectorySearch(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSearchPreference(pSearchPrefs: CPointer<*>?, dwNumPrefs: UInt): Int = checkHresult(abiIDirectorySearch_3(ptr, pSearchPrefs, dwNumPrefs))
    fun SetSearchPreference(pSearchPrefs: CValuesRef<*>?, dwNumPrefs: UInt): Int = memScoped { SetSearchPreference(pSearchPrefs?.getPointer(this), dwNumPrefs) }
    fun ExecuteSearch(pszSearchFilter: CPointer<*>?, pAttributeNames: CPointer<*>?, dwNumberAttributes: UInt, phSearchResult: CPointer<*>?): Int = checkHresult(abiIDirectorySearch_4(ptr, pszSearchFilter, pAttributeNames, dwNumberAttributes, phSearchResult))
    fun ExecuteSearch(pszSearchFilter: CValuesRef<*>?, pAttributeNames: CValuesRef<*>?, dwNumberAttributes: UInt, phSearchResult: CValuesRef<*>?): Int = memScoped { ExecuteSearch(pszSearchFilter?.getPointer(this), pAttributeNames?.getPointer(this), dwNumberAttributes, phSearchResult?.getPointer(this)) }
    fun AbandonSearch(phSearchResult: Long): Int = checkHresult(abiIDirectorySearch_5(ptr, phSearchResult))
    fun GetFirstRow(hSearchResult: Long): Int = checkHresult(abiIDirectorySearch_6(ptr, hSearchResult))
    fun GetNextRow(hSearchResult: Long): Int = checkHresult(abiIDirectorySearch_7(ptr, hSearchResult))
    fun GetPreviousRow(hSearchResult: Long): Int = checkHresult(abiIDirectorySearch_8(ptr, hSearchResult))
    fun GetNextColumnName(hSearchHandle: Long, ppszColumnName: CPointer<*>?): Int = checkHresult(abiIDirectorySearch_9(ptr, hSearchHandle, ppszColumnName))
    fun GetNextColumnName(hSearchHandle: Long, ppszColumnName: CValuesRef<*>?): Int = memScoped { GetNextColumnName(hSearchHandle, ppszColumnName?.getPointer(this)) }
    fun GetColumn(hSearchResult: Long, szColumnName: CPointer<*>?, pSearchColumn: CPointer<*>?): Int = checkHresult(abiIDirectorySearch_10(ptr, hSearchResult, szColumnName, pSearchColumn))
    fun GetColumn(hSearchResult: Long, szColumnName: CValuesRef<*>?, pSearchColumn: CValuesRef<*>?): Int = memScoped { GetColumn(hSearchResult, szColumnName?.getPointer(this), pSearchColumn?.getPointer(this)) }
    fun FreeColumn(pSearchColumn: CPointer<*>?): Int = checkHresult(abiIDirectorySearch_11(ptr, pSearchColumn))
    fun FreeColumn(pSearchColumn: CValuesRef<*>?): Int = memScoped { FreeColumn(pSearchColumn?.getPointer(this)) }
    fun CloseSearchHandle(hSearchResult: Long): Int = checkHresult(abiIDirectorySearch_12(ptr, hSearchResult))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x109ba8ecu, 0x92f0u, 0x11d0u, 0xa79000c04fd8d5a8uL)
    }
}

interface IDirectorySearchImpl {
    fun SetSearchPreference(pSearchPrefs: COpaquePointer?, dwNumPrefs: UInt): Int
    fun ExecuteSearch(pszSearchFilter: COpaquePointer?, pAttributeNames: COpaquePointer?, dwNumberAttributes: UInt, phSearchResult: COpaquePointer?): Int
    fun AbandonSearch(phSearchResult: Long): Int
    fun GetFirstRow(hSearchResult: Long): Int
    fun GetNextRow(hSearchResult: Long): Int
    fun GetPreviousRow(hSearchResult: Long): Int
    fun GetNextColumnName(hSearchHandle: Long, ppszColumnName: COpaquePointer?): Int
    fun GetColumn(hSearchResult: Long, szColumnName: COpaquePointer?, pSearchColumn: COpaquePointer?): Int
    fun FreeColumn(pSearchColumn: COpaquePointer?): Int
    fun CloseSearchHandle(hSearchResult: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x109ba8ecu, 0x92f0u, 0x11d0u, 0xa79000c04fd8d5a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x109ba8ecu, 0x92f0u, 0x11d0u, 0xa79000c04fd8d5a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectorySearchImpl).SetSearchPreference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDirectorySearchImpl).ExecuteSearch(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDirectorySearchImpl).AbandonSearch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDirectorySearchImpl).GetFirstRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDirectorySearchImpl).GetNextRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDirectorySearchImpl).GetPreviousRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IDirectorySearchImpl).GetNextColumnName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectorySearchImpl).GetColumn(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectorySearchImpl).FreeColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDirectorySearchImpl).CloseSearchHandle(a0) } },
            ))
        }
    }
}

private fun abiIDsAdminCreateObj_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDsAdminCreateObj_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDsAdminCreateObj(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pADsContainerObj: CPointer<*>?, pADsCopySource: CPointer<*>?, lpszClassName: CPointer<*>?): Int = checkHresult(abiIDsAdminCreateObj_3(ptr, pADsContainerObj, pADsCopySource, lpszClassName))
    fun Initialize(pADsContainerObj: CValuesRef<*>?, pADsCopySource: CValuesRef<*>?, lpszClassName: CValuesRef<*>?): Int = memScoped { Initialize(pADsContainerObj?.getPointer(this), pADsCopySource?.getPointer(this), lpszClassName?.getPointer(this)) }
    fun CreateModal(hwndParent: CPointer<*>?, ppADsObj: CPointer<*>?): Int = checkHresult(abiIDsAdminCreateObj_4(ptr, hwndParent, ppADsObj))
    fun CreateModal(hwndParent: CValuesRef<*>?, ppADsObj: CValuesRef<*>?): Int = memScoped { CreateModal(hwndParent?.getPointer(this), ppADsObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53554a38u, 0xf902u, 0x11d2u, 0x82b900c04f68928buL)
    }
}

interface IDsAdminCreateObjImpl {
    fun Initialize(pADsContainerObj: COpaquePointer?, pADsCopySource: COpaquePointer?, lpszClassName: COpaquePointer?): Int
    fun CreateModal(hwndParent: COpaquePointer?, ppADsObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53554a38u, 0xf902u, 0x11d2u, 0x82b900c04f68928buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53554a38u, 0xf902u, 0x11d2u, 0x82b900c04f68928buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDsAdminCreateObjImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsAdminCreateObjImpl).CreateModal(a0, a1) } },
            ))
        }
    }
}

private fun abiIDsAdminNewObj_3(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIDsAdminNewObj_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDsAdminNewObj(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetButtons(nCurrIndex: UInt, bValid: Int): Int = checkHresult(abiIDsAdminNewObj_3(ptr, nCurrIndex, bValid))
    fun GetPageCounts(pnTotal: CPointer<*>?, pnStartIndex: CPointer<*>?): Int = checkHresult(abiIDsAdminNewObj_4(ptr, pnTotal, pnStartIndex))
    fun GetPageCounts(pnTotal: CValuesRef<*>?, pnStartIndex: CValuesRef<*>?): Int = memScoped { GetPageCounts(pnTotal?.getPointer(this), pnStartIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2573587u, 0xe6fcu, 0x11d2u, 0x82af00c04f68928buL)
    }
}

interface IDsAdminNewObjImpl {
    fun SetButtons(nCurrIndex: UInt, bValid: Int): Int
    fun GetPageCounts(pnTotal: COpaquePointer?, pnStartIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2573587u, 0xe6fcu, 0x11d2u, 0x82af00c04f68928buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2573587u, 0xe6fcu, 0x11d2u, 0x82af00c04f68928buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IDsAdminNewObjImpl).SetButtons(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsAdminNewObjImpl).GetPageCounts(a0, a1) } },
            ))
        }
    }
}

private fun abiIDsAdminNewObjExt_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDsAdminNewObjExt_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDsAdminNewObjExt_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDsAdminNewObjExt_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDsAdminNewObjExt_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIDsAdminNewObjExt_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDsAdminNewObjExt(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pADsContainerObj: CPointer<*>?, pADsCopySource: CPointer<*>?, lpszClassName: CPointer<*>?, pDsAdminNewObj: CPointer<*>?, pDispInfo: CPointer<*>?): Int = checkHresult(abiIDsAdminNewObjExt_3(ptr, pADsContainerObj, pADsCopySource, lpszClassName, pDsAdminNewObj, pDispInfo))
    fun Initialize(pADsContainerObj: CValuesRef<*>?, pADsCopySource: CValuesRef<*>?, lpszClassName: CValuesRef<*>?, pDsAdminNewObj: CValuesRef<*>?, pDispInfo: CValuesRef<*>?): Int = memScoped { Initialize(pADsContainerObj?.getPointer(this), pADsCopySource?.getPointer(this), lpszClassName?.getPointer(this), pDsAdminNewObj?.getPointer(this), pDispInfo?.getPointer(this)) }
    fun AddPages(lpfnAddPage: CPointer<*>?, lParam: Long): Int = checkHresult(abiIDsAdminNewObjExt_4(ptr, lpfnAddPage, lParam))
    fun AddPages(lpfnAddPage: CValuesRef<*>?, lParam: Long): Int = memScoped { AddPages(lpfnAddPage?.getPointer(this), lParam) }
    fun SetObject(pADsObj: CPointer<*>?): Int = checkHresult(abiIDsAdminNewObjExt_5(ptr, pADsObj))
    fun SetObject(pADsObj: CValuesRef<*>?): Int = memScoped { SetObject(pADsObj?.getPointer(this)) }
    fun WriteData(hWnd: CPointer<*>?, uContext: UInt): Int = checkHresult(abiIDsAdminNewObjExt_6(ptr, hWnd, uContext))
    fun WriteData(hWnd: CValuesRef<*>?, uContext: UInt): Int = memScoped { WriteData(hWnd?.getPointer(this), uContext) }
    fun OnError(hWnd: CPointer<*>?, hr: Int, uContext: UInt): Int = checkHresult(abiIDsAdminNewObjExt_7(ptr, hWnd, hr, uContext))
    fun OnError(hWnd: CValuesRef<*>?, hr: Int, uContext: UInt): Int = memScoped { OnError(hWnd?.getPointer(this), hr, uContext) }
    fun GetSummaryInfo(pBstrText: CPointer<*>?): Int = checkHresult(abiIDsAdminNewObjExt_8(ptr, pBstrText))
    fun GetSummaryInfo(pBstrText: CValuesRef<*>?): Int = memScoped { GetSummaryInfo(pBstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6088eae2u, 0xe7bfu, 0x11d2u, 0x82af00c04f68928buL)
    }
}

interface IDsAdminNewObjExtImpl {
    fun Initialize(pADsContainerObj: COpaquePointer?, pADsCopySource: COpaquePointer?, lpszClassName: COpaquePointer?, pDsAdminNewObj: COpaquePointer?, pDispInfo: COpaquePointer?): Int
    fun AddPages(lpfnAddPage: COpaquePointer?, lParam: Long): Int
    fun SetObject(pADsObj: COpaquePointer?): Int
    fun WriteData(hWnd: COpaquePointer?, uContext: UInt): Int
    fun OnError(hWnd: COpaquePointer?, hr: Int, uContext: UInt): Int
    fun GetSummaryInfo(pBstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6088eae2u, 0xe7bfu, 0x11d2u, 0x82af00c04f68928buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6088eae2u, 0xe7bfu, 0x11d2u, 0x82af00c04f68928buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDsAdminNewObjExtImpl).Initialize(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IDsAdminNewObjExtImpl).AddPages(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsAdminNewObjExtImpl).SetObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDsAdminNewObjExtImpl).WriteData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IDsAdminNewObjExtImpl).OnError(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsAdminNewObjExtImpl).GetSummaryInfo(a0) } },
            ))
        }
    }
}

private fun abiIDsAdminNewObjPrimarySite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDsAdminNewObjPrimarySite_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDsAdminNewObjPrimarySite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateNew(pszName: CPointer<*>?): Int = checkHresult(abiIDsAdminNewObjPrimarySite_3(ptr, pszName))
    fun CreateNew(pszName: CValuesRef<*>?): Int = memScoped { CreateNew(pszName?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiIDsAdminNewObjPrimarySite_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe2b487eu, 0xf904u, 0x11d2u, 0x82b900c04f68928buL)
    }
}

interface IDsAdminNewObjPrimarySiteImpl {
    fun CreateNew(pszName: COpaquePointer?): Int
    fun Commit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe2b487eu, 0xf904u, 0x11d2u, 0x82b900c04f68928buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe2b487eu, 0xf904u, 0x11d2u, 0x82b900c04f68928buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsAdminNewObjPrimarySiteImpl).CreateNew(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDsAdminNewObjPrimarySiteImpl).Commit() } },
            ))
        }
    }
}

private fun abiIDsAdminNotifyHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDsAdminNotifyHandler_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIDsAdminNotifyHandler_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDsAdminNotifyHandler_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDsAdminNotifyHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pExtraInfo: CPointer<*>?, puEventFlags: CPointer<*>?): Int = checkHresult(abiIDsAdminNotifyHandler_3(ptr, pExtraInfo, puEventFlags))
    fun Initialize(pExtraInfo: CValuesRef<*>?, puEventFlags: CValuesRef<*>?): Int = memScoped { Initialize(pExtraInfo?.getPointer(this), puEventFlags?.getPointer(this)) }
    fun Begin(uEvent: UInt, pArg1: CPointer<*>?, pArg2: CPointer<*>?, puFlags: CPointer<*>?, pBstr: CPointer<*>?): Int = checkHresult(abiIDsAdminNotifyHandler_4(ptr, uEvent, pArg1, pArg2, puFlags, pBstr))
    fun Begin(uEvent: UInt, pArg1: CValuesRef<*>?, pArg2: CValuesRef<*>?, puFlags: CValuesRef<*>?, pBstr: CValuesRef<*>?): Int = memScoped { Begin(uEvent, pArg1?.getPointer(this), pArg2?.getPointer(this), puFlags?.getPointer(this), pBstr?.getPointer(this)) }
    fun Notify(nItem: UInt, uFlags: UInt): Int = checkHresult(abiIDsAdminNotifyHandler_5(ptr, nItem, uFlags))
    fun End(): Int = checkHresult(abiIDsAdminNotifyHandler_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4a2b8b3u, 0x5a18u, 0x11d2u, 0x97c100a0c9a06d2duL)
    }
}

interface IDsAdminNotifyHandlerImpl {
    fun Initialize(pExtraInfo: COpaquePointer?, puEventFlags: COpaquePointer?): Int
    fun Begin(uEvent: UInt, pArg1: COpaquePointer?, pArg2: COpaquePointer?, puFlags: COpaquePointer?, pBstr: COpaquePointer?): Int
    fun Notify(nItem: UInt, uFlags: UInt): Int
    fun End(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4a2b8b3u, 0x5a18u, 0x11d2u, 0x97c100a0c9a06d2duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4a2b8b3u, 0x5a18u, 0x11d2u, 0x97c100a0c9a06d2duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsAdminNotifyHandlerImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDsAdminNotifyHandlerImpl).Begin(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDsAdminNotifyHandlerImpl).Notify(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDsAdminNotifyHandlerImpl).End() } },
            ))
        }
    }
}

private fun abiIDsBrowseDomainTree_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIDsBrowseDomainTree_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDsBrowseDomainTree_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDsBrowseDomainTree_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDsBrowseDomainTree_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDsBrowseDomainTree(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BrowseTo(hwndParent: CPointer<*>?, ppszTargetPath: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDsBrowseDomainTree_3(ptr, hwndParent, ppszTargetPath, dwFlags))
    fun BrowseTo(hwndParent: CValuesRef<*>?, ppszTargetPath: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { BrowseTo(hwndParent?.getPointer(this), ppszTargetPath?.getPointer(this), dwFlags) }
    fun GetDomains(ppDomainTree: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDsBrowseDomainTree_4(ptr, ppDomainTree, dwFlags))
    fun GetDomains(ppDomainTree: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetDomains(ppDomainTree?.getPointer(this), dwFlags) }
    fun FreeDomains(ppDomainTree: CPointer<*>?): Int = checkHresult(abiIDsBrowseDomainTree_5(ptr, ppDomainTree))
    fun FreeDomains(ppDomainTree: CValuesRef<*>?): Int = memScoped { FreeDomains(ppDomainTree?.getPointer(this)) }
    fun FlushCachedDomains(): Int = checkHresult(abiIDsBrowseDomainTree_6(ptr))
    fun SetComputer(pszComputerName: CPointer<*>?, pszUserName: CPointer<*>?, pszPassword: CPointer<*>?): Int = checkHresult(abiIDsBrowseDomainTree_7(ptr, pszComputerName, pszUserName, pszPassword))
    fun SetComputer(pszComputerName: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pszPassword: CValuesRef<*>?): Int = memScoped { SetComputer(pszComputerName?.getPointer(this), pszUserName?.getPointer(this), pszPassword?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cabcf1eu, 0x78f5u, 0x11d2u, 0x960c00c04fa31a86uL)
    }
}

interface IDsBrowseDomainTreeImpl {
    fun BrowseTo(hwndParent: COpaquePointer?, ppszTargetPath: COpaquePointer?, dwFlags: UInt): Int
    fun GetDomains(ppDomainTree: COpaquePointer?, dwFlags: UInt): Int
    fun FreeDomains(ppDomainTree: COpaquePointer?): Int
    fun FlushCachedDomains(): Int
    fun SetComputer(pszComputerName: COpaquePointer?, pszUserName: COpaquePointer?, pszPassword: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cabcf1eu, 0x78f5u, 0x11d2u, 0x960c00c04fa31a86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7cabcf1eu, 0x78f5u, 0x11d2u, 0x960c00c04fa31a86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDsBrowseDomainTreeImpl).BrowseTo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDsBrowseDomainTreeImpl).GetDomains(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsBrowseDomainTreeImpl).FreeDomains(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDsBrowseDomainTreeImpl).FlushCachedDomains() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDsBrowseDomainTreeImpl).SetComputer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDsDisplaySpecifier_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIDsDisplaySpecifier_4(self: COpaquePointer?, a0: UShort): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDsDisplaySpecifier_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDsDisplaySpecifier_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, address(a4))

private fun abiIDsDisplaySpecifier_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: Int): COpaquePointer? = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Long>>()!!(address(self), address(a0), a1.toInt(), a2, a3).toCPointer<COpaque>()

private fun abiIDsDisplaySpecifier_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIDsDisplaySpecifier_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIDsDisplaySpecifier_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIDsDisplaySpecifier_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDsDisplaySpecifier_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIDsDisplaySpecifier_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDsDisplaySpecifier(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetServer(pszServer: CPointer<*>?, pszUserName: CPointer<*>?, pszPassword: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIDsDisplaySpecifier_3(ptr, pszServer, pszUserName, pszPassword, dwFlags))
    fun SetServer(pszServer: CValuesRef<*>?, pszUserName: CValuesRef<*>?, pszPassword: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetServer(pszServer?.getPointer(this), pszUserName?.getPointer(this), pszPassword?.getPointer(this), dwFlags) }
    fun SetLanguageID(langid: UShort): Int = checkHresult(abiIDsDisplaySpecifier_4(ptr, langid))
    fun GetDisplaySpecifier(pszObjectClass: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDsDisplaySpecifier_5(ptr, pszObjectClass, riid, ppv))
    fun GetDisplaySpecifier(pszObjectClass: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetDisplaySpecifier(pszObjectClass?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetIconLocation(pszObjectClass: CPointer<*>?, dwFlags: UInt, pszBuffer: CPointer<*>?, cchBuffer: Int, presid: CPointer<*>?): Int = checkHresult(abiIDsDisplaySpecifier_6(ptr, pszObjectClass, dwFlags, pszBuffer, cchBuffer, presid))
    fun GetIconLocation(pszObjectClass: CValuesRef<*>?, dwFlags: UInt, pszBuffer: CValuesRef<*>?, cchBuffer: Int, presid: CValuesRef<*>?): Int = memScoped { GetIconLocation(pszObjectClass?.getPointer(this), dwFlags, pszBuffer?.getPointer(this), cchBuffer, presid?.getPointer(this)) }
    fun GetIcon(pszObjectClass: CPointer<*>?, dwFlags: UInt, cxIcon: Int, cyIcon: Int): COpaquePointer? = abiIDsDisplaySpecifier_7(ptr, pszObjectClass, dwFlags, cxIcon, cyIcon)
    fun GetIcon(pszObjectClass: CValuesRef<*>?, dwFlags: UInt, cxIcon: Int, cyIcon: Int): COpaquePointer? = memScoped { GetIcon(pszObjectClass?.getPointer(this), dwFlags, cxIcon, cyIcon) }
    fun GetFriendlyClassName(pszObjectClass: CPointer<*>?, pszBuffer: CPointer<*>?, cchBuffer: Int): Int = checkHresult(abiIDsDisplaySpecifier_8(ptr, pszObjectClass, pszBuffer, cchBuffer))
    fun GetFriendlyClassName(pszObjectClass: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, cchBuffer: Int): Int = memScoped { GetFriendlyClassName(pszObjectClass?.getPointer(this), pszBuffer?.getPointer(this), cchBuffer) }
    fun GetFriendlyAttributeName(pszObjectClass: CPointer<*>?, pszAttributeName: CPointer<*>?, pszBuffer: CPointer<*>?, cchBuffer: UInt): Int = checkHresult(abiIDsDisplaySpecifier_9(ptr, pszObjectClass, pszAttributeName, pszBuffer, cchBuffer))
    fun GetFriendlyAttributeName(pszObjectClass: CValuesRef<*>?, pszAttributeName: CValuesRef<*>?, pszBuffer: CValuesRef<*>?, cchBuffer: UInt): Int = memScoped { GetFriendlyAttributeName(pszObjectClass?.getPointer(this), pszAttributeName?.getPointer(this), pszBuffer?.getPointer(this), cchBuffer) }
    fun IsClassContainer(pszObjectClass: CPointer<*>?, pszADsPath: CPointer<*>?, dwFlags: UInt): Int = abiIDsDisplaySpecifier_10(ptr, pszObjectClass, pszADsPath, dwFlags)
    fun IsClassContainer(pszObjectClass: CValuesRef<*>?, pszADsPath: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { IsClassContainer(pszObjectClass?.getPointer(this), pszADsPath?.getPointer(this), dwFlags) }
    fun GetClassCreationInfo(pszObjectClass: CPointer<*>?, ppdscci: CPointer<*>?): Int = checkHresult(abiIDsDisplaySpecifier_11(ptr, pszObjectClass, ppdscci))
    fun GetClassCreationInfo(pszObjectClass: CValuesRef<*>?, ppdscci: CValuesRef<*>?): Int = memScoped { GetClassCreationInfo(pszObjectClass?.getPointer(this), ppdscci?.getPointer(this)) }
    fun EnumClassAttributes(pszObjectClass: CPointer<*>?, pcbEnum: CPointer<*>?, lParam: Long): Int = checkHresult(abiIDsDisplaySpecifier_12(ptr, pszObjectClass, pcbEnum, lParam))
    fun EnumClassAttributes(pszObjectClass: CValuesRef<*>?, pcbEnum: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumClassAttributes(pszObjectClass?.getPointer(this), pcbEnum?.getPointer(this), lParam) }
    fun GetAttributeADsType(pszAttributeName: CPointer<*>?): Int = abiIDsDisplaySpecifier_13(ptr, pszAttributeName)
    fun GetAttributeADsType(pszAttributeName: CValuesRef<*>?): Int = memScoped { GetAttributeADsType(pszAttributeName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ab4a8c0u, 0x6a0bu, 0x11d2u, 0xad4900c04fa31a86uL)
    }
}

interface IDsDisplaySpecifierImpl {
    fun SetServer(pszServer: COpaquePointer?, pszUserName: COpaquePointer?, pszPassword: COpaquePointer?, dwFlags: UInt): Int
    fun SetLanguageID(langid: UShort): Int
    fun GetDisplaySpecifier(pszObjectClass: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetIconLocation(pszObjectClass: COpaquePointer?, dwFlags: UInt, pszBuffer: COpaquePointer?, cchBuffer: Int, presid: COpaquePointer?): Int
    fun GetFriendlyClassName(pszObjectClass: COpaquePointer?, pszBuffer: COpaquePointer?, cchBuffer: Int): Int
    fun GetFriendlyAttributeName(pszObjectClass: COpaquePointer?, pszAttributeName: COpaquePointer?, pszBuffer: COpaquePointer?, cchBuffer: UInt): Int
    fun IsClassContainer(pszObjectClass: COpaquePointer?, pszADsPath: COpaquePointer?, dwFlags: UInt): Int
    fun GetClassCreationInfo(pszObjectClass: COpaquePointer?, ppdscci: COpaquePointer?): Int
    fun EnumClassAttributes(pszObjectClass: COpaquePointer?, pcbEnum: COpaquePointer?, lParam: Long): Int
    fun GetAttributeADsType(pszAttributeName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ab4a8c0u, 0x6a0bu, 0x11d2u, 0xad4900c04fa31a86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ab4a8c0u, 0x6a0bu, 0x11d2u, 0xad4900c04fa31a86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDsDisplaySpecifierImpl).SetServer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IDsDisplaySpecifierImpl).SetLanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDsDisplaySpecifierImpl).GetDisplaySpecifier(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDsDisplaySpecifierImpl).GetIconLocation(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDsDisplaySpecifierImpl).GetFriendlyClassName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IDsDisplaySpecifierImpl).GetFriendlyAttributeName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDsDisplaySpecifierImpl).IsClassContainer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsDisplaySpecifierImpl).GetClassCreationInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IDsDisplaySpecifierImpl).EnumClassAttributes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsDisplaySpecifierImpl).GetAttributeADsType(a0) } },
            ))
        }
    }
}

private fun abiIDsObjectPicker_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDsObjectPicker_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDsObjectPicker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pInitInfo: CPointer<*>?): Int = checkHresult(abiIDsObjectPicker_3(ptr, pInitInfo))
    fun Initialize(pInitInfo: CValuesRef<*>?): Int = memScoped { Initialize(pInitInfo?.getPointer(this)) }
    fun InvokeDialog(hwndParent: CPointer<*>?, ppdoSelections: CPointer<*>?): Int = checkHresult(abiIDsObjectPicker_4(ptr, hwndParent, ppdoSelections))
    fun InvokeDialog(hwndParent: CValuesRef<*>?, ppdoSelections: CValuesRef<*>?): Int = memScoped { InvokeDialog(hwndParent?.getPointer(this), ppdoSelections?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc87e64eu, 0x3b7au, 0x11d2u, 0xb9e000c04fd8dbf7uL)
    }
}

interface IDsObjectPickerImpl {
    fun Initialize(pInitInfo: COpaquePointer?): Int
    fun InvokeDialog(hwndParent: COpaquePointer?, ppdoSelections: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc87e64eu, 0x3b7au, 0x11d2u, 0xb9e000c04fd8dbf7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc87e64eu, 0x3b7au, 0x11d2u, 0xb9e000c04fd8dbf7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsObjectPickerImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsObjectPickerImpl).InvokeDialog(a0, a1) } },
            ))
        }
    }
}

private fun abiIDsObjectPickerCredentials_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDsObjectPickerCredentials(ptr: COpaquePointer) : IDsObjectPicker(ptr) {
    fun SetCredentials(szUserName: CPointer<*>?, szPassword: CPointer<*>?): Int = checkHresult(abiIDsObjectPickerCredentials_5(ptr, szUserName, szPassword))
    fun SetCredentials(szUserName: CValuesRef<*>?, szPassword: CValuesRef<*>?): Int = memScoped { SetCredentials(szUserName?.getPointer(this), szPassword?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2d3ec9bu, 0xd041u, 0x445au, 0x8f164748de8fb1cfuL)
    }
}

interface IDsObjectPickerCredentialsImpl : IDsObjectPickerImpl {
    fun SetCredentials(szUserName: COpaquePointer?, szPassword: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2d3ec9bu, 0xd041u, 0x445au, 0x8f164748de8fb1cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2d3ec9bu, 0xd041u, 0x445au, 0x8f164748de8fb1cfuL), guidOf(0xc87e64eu, 0x3b7au, 0x11d2u, 0xb9e000c04fd8dbf7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDsObjectPickerCredentialsImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsObjectPickerCredentialsImpl).InvokeDialog(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDsObjectPickerCredentialsImpl).SetCredentials(a0, a1) } },
            ))
        }
    }
}

private fun abiIPersistQuery_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPersistQuery_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

private fun abiIPersistQuery_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIPersistQuery_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPersistQuery_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIPersistQuery_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIPersistQuery_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPersistQuery(ptr: COpaquePointer) : windows.win32.system.com.IPersist(ptr) {
    fun WriteString(pSection: CPointer<*>?, pValueName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPersistQuery_4(ptr, pSection, pValueName, pValue))
    fun WriteString(pSection: CValuesRef<*>?, pValueName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { WriteString(pSection?.getPointer(this), pValueName?.getPointer(this), pValue?.getPointer(this)) }
    fun ReadString(pSection: CPointer<*>?, pValueName: CPointer<*>?, pBuffer: CPointer<*>?, cchBuffer: Int): Int = checkHresult(abiIPersistQuery_5(ptr, pSection, pValueName, pBuffer, cchBuffer))
    fun ReadString(pSection: CValuesRef<*>?, pValueName: CValuesRef<*>?, pBuffer: CValuesRef<*>?, cchBuffer: Int): Int = memScoped { ReadString(pSection?.getPointer(this), pValueName?.getPointer(this), pBuffer?.getPointer(this), cchBuffer) }
    fun WriteInt(pSection: CPointer<*>?, pValueName: CPointer<*>?, value0: Int): Int = checkHresult(abiIPersistQuery_6(ptr, pSection, pValueName, value0))
    fun WriteInt(pSection: CValuesRef<*>?, pValueName: CValuesRef<*>?, value0: Int): Int = memScoped { WriteInt(pSection?.getPointer(this), pValueName?.getPointer(this), value0) }
    fun ReadInt(pSection: CPointer<*>?, pValueName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIPersistQuery_7(ptr, pSection, pValueName, pValue))
    fun ReadInt(pSection: CValuesRef<*>?, pValueName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { ReadInt(pSection?.getPointer(this), pValueName?.getPointer(this), pValue?.getPointer(this)) }
    fun WriteStruct(pSection: CPointer<*>?, pValueName: CPointer<*>?, pStruct: CPointer<*>?, cbStruct: UInt): Int = checkHresult(abiIPersistQuery_8(ptr, pSection, pValueName, pStruct, cbStruct))
    fun WriteStruct(pSection: CValuesRef<*>?, pValueName: CValuesRef<*>?, pStruct: CValuesRef<*>?, cbStruct: UInt): Int = memScoped { WriteStruct(pSection?.getPointer(this), pValueName?.getPointer(this), pStruct?.getPointer(this), cbStruct) }
    fun ReadStruct(pSection: CPointer<*>?, pValueName: CPointer<*>?, pStruct: CPointer<*>?, cbStruct: UInt): Int = checkHresult(abiIPersistQuery_9(ptr, pSection, pValueName, pStruct, cbStruct))
    fun ReadStruct(pSection: CValuesRef<*>?, pValueName: CValuesRef<*>?, pStruct: CValuesRef<*>?, cbStruct: UInt): Int = memScoped { ReadStruct(pSection?.getPointer(this), pValueName?.getPointer(this), pStruct?.getPointer(this), cbStruct) }
    fun Clear(): Int = checkHresult(abiIPersistQuery_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a3114b8u, 0xa62eu, 0x11d0u, 0xa6c500a0c906af45uL)
    }
}

interface IPersistQueryImpl : windows.win32.system.com.IPersistImpl {
    fun WriteString(pSection: COpaquePointer?, pValueName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun ReadString(pSection: COpaquePointer?, pValueName: COpaquePointer?, pBuffer: COpaquePointer?, cchBuffer: Int): Int
    fun WriteInt(pSection: COpaquePointer?, pValueName: COpaquePointer?, value0: Int): Int
    fun ReadInt(pSection: COpaquePointer?, pValueName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun WriteStruct(pSection: COpaquePointer?, pValueName: COpaquePointer?, pStruct: COpaquePointer?, cbStruct: UInt): Int
    fun ReadStruct(pSection: COpaquePointer?, pValueName: COpaquePointer?, pStruct: COpaquePointer?, cbStruct: UInt): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a3114b8u, 0xa62eu, 0x11d0u, 0xa6c500a0c906af45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a3114b8u, 0xa62eu, 0x11d0u, 0xa6c500a0c906af45uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistQueryImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPersistQueryImpl).WriteString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IPersistQueryImpl).ReadString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPersistQueryImpl).WriteInt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPersistQueryImpl).ReadInt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPersistQueryImpl).WriteStruct(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IPersistQueryImpl).ReadStruct(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistQueryImpl).Clear() } },
            ))
        }
    }
}

private fun abiIPrivateDispatch_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrivateDispatch_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrivateDispatch_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIPrivateDispatch_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIPrivateDispatch_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: UShort, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

open class IPrivateDispatch(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ADSIInitializeDispatchManager(dwExtensionId: Int): Int = checkHresult(abiIPrivateDispatch_3(ptr, dwExtensionId))
    fun ADSIGetTypeInfoCount(pctinfo: CPointer<*>?): Int = checkHresult(abiIPrivateDispatch_4(ptr, pctinfo))
    fun ADSIGetTypeInfoCount(pctinfo: CValuesRef<*>?): Int = memScoped { ADSIGetTypeInfoCount(pctinfo?.getPointer(this)) }
    fun ADSIGetTypeInfo(itinfo: UInt, lcid: UInt, pptinfo: CPointer<*>?): Int = checkHresult(abiIPrivateDispatch_5(ptr, itinfo, lcid, pptinfo))
    fun ADSIGetTypeInfo(itinfo: UInt, lcid: UInt, pptinfo: CValuesRef<*>?): Int = memScoped { ADSIGetTypeInfo(itinfo, lcid, pptinfo?.getPointer(this)) }
    fun ADSIGetIDsOfNames(riid: CPointer<*>?, rgszNames: CPointer<*>?, cNames: UInt, lcid: UInt, rgdispid: CPointer<*>?): Int = checkHresult(abiIPrivateDispatch_6(ptr, riid, rgszNames, cNames, lcid, rgdispid))
    fun ADSIGetIDsOfNames(riid: CValuesRef<*>?, rgszNames: CValuesRef<*>?, cNames: UInt, lcid: UInt, rgdispid: CValuesRef<*>?): Int = memScoped { ADSIGetIDsOfNames(riid?.getPointer(this), rgszNames?.getPointer(this), cNames, lcid, rgdispid?.getPointer(this)) }
    fun ADSIInvoke(dispidMember: Int, riid: CPointer<*>?, lcid: UInt, wFlags: UShort, pdispparams: CPointer<*>?, pvarResult: CPointer<*>?, pexcepinfo: CPointer<*>?, puArgErr: CPointer<*>?): Int = checkHresult(abiIPrivateDispatch_7(ptr, dispidMember, riid, lcid, wFlags, pdispparams, pvarResult, pexcepinfo, puArgErr))
    fun ADSIInvoke(dispidMember: Int, riid: CValuesRef<*>?, lcid: UInt, wFlags: UShort, pdispparams: CValuesRef<*>?, pvarResult: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?, puArgErr: CValuesRef<*>?): Int = memScoped { ADSIInvoke(dispidMember, riid?.getPointer(this), lcid, wFlags, pdispparams?.getPointer(this), pvarResult?.getPointer(this), pexcepinfo?.getPointer(this), puArgErr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86ab4bbeu, 0x65f6u, 0x11d1u, 0x8c1300c04fd8d503uL)
    }
}

interface IPrivateDispatchImpl {
    fun ADSIInitializeDispatchManager(dwExtensionId: Int): Int
    fun ADSIGetTypeInfoCount(pctinfo: COpaquePointer?): Int
    fun ADSIGetTypeInfo(itinfo: UInt, lcid: UInt, pptinfo: COpaquePointer?): Int
    fun ADSIGetIDsOfNames(riid: COpaquePointer?, rgszNames: COpaquePointer?, cNames: UInt, lcid: UInt, rgdispid: COpaquePointer?): Int
    fun ADSIInvoke(dispidMember: Int, riid: COpaquePointer?, lcid: UInt, wFlags: UShort, pdispparams: COpaquePointer?, pvarResult: COpaquePointer?, pexcepinfo: COpaquePointer?, puArgErr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86ab4bbeu, 0x65f6u, 0x11d1u, 0x8c1300c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86ab4bbeu, 0x65f6u, 0x11d1u, 0x8c1300c04fd8d503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrivateDispatchImpl).ADSIInitializeDispatchManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrivateDispatchImpl).ADSIGetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrivateDispatchImpl).ADSIGetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrivateDispatchImpl).ADSIGetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrivateDispatchImpl).ADSIInvoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIPrivateUnknown_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIPrivateUnknown_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrivateUnknown(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ADSIInitializeObject(lpszUserName: CPointer<*>?, lpszPassword: CPointer<*>?, lnReserved: Int): Int = checkHresult(abiIPrivateUnknown_3(ptr, lpszUserName, lpszPassword, lnReserved))
    fun ADSIInitializeObject(lpszUserName: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, lnReserved: Int): Int = memScoped { ADSIInitializeObject(lpszUserName?.getPointer(this), lpszPassword?.getPointer(this), lnReserved) }
    fun ADSIReleaseObject(): Int = checkHresult(abiIPrivateUnknown_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89126babu, 0x6eadu, 0x11d1u, 0x8c1800c04fd8d503uL)
    }
}

interface IPrivateUnknownImpl {
    fun ADSIInitializeObject(lpszUserName: COpaquePointer?, lpszPassword: COpaquePointer?, lnReserved: Int): Int
    fun ADSIReleaseObject(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89126babu, 0x6eadu, 0x11d1u, 0x8c1800c04fd8d503uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89126babu, 0x6eadu, 0x11d1u, 0x8c1800c04fd8d503uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPrivateUnknownImpl).ADSIInitializeObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrivateUnknownImpl).ADSIReleaseObject() } },
            ))
        }
    }
}

private fun abiIQueryForm_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryForm_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIQueryForm_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

open class IQueryForm(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(hkForm: CPointer<*>?): Int = checkHresult(abiIQueryForm_3(ptr, hkForm))
    fun Initialize(hkForm: CValuesRef<*>?): Int = memScoped { Initialize(hkForm?.getPointer(this)) }
    fun AddForms(pAddFormsProc: CPointer<*>?, lParam: Long): Int = checkHresult(abiIQueryForm_4(ptr, pAddFormsProc, lParam))
    fun AddForms(pAddFormsProc: CValuesRef<*>?, lParam: Long): Int = memScoped { AddForms(pAddFormsProc?.getPointer(this), lParam) }
    fun AddPages(pAddPagesProc: CPointer<*>?, lParam: Long): Int = checkHresult(abiIQueryForm_5(ptr, pAddPagesProc, lParam))
    fun AddPages(pAddPagesProc: CValuesRef<*>?, lParam: Long): Int = memScoped { AddPages(pAddPagesProc?.getPointer(this), lParam) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cfcee30u, 0x39bdu, 0x11d0u, 0xb8d100a024ab2dbbuL)
    }
}

interface IQueryFormImpl {
    fun Initialize(hkForm: COpaquePointer?): Int
    fun AddForms(pAddFormsProc: COpaquePointer?, lParam: Long): Int
    fun AddPages(pAddPagesProc: COpaquePointer?, lParam: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cfcee30u, 0x39bdu, 0x11d0u, 0xb8d100a024ab2dbbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cfcee30u, 0x39bdu, 0x11d0u, 0xb8d100a024ab2dbbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQueryFormImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IQueryFormImpl).AddForms(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IQueryFormImpl).AddPages(a0, a1) } },
            ))
        }
    }
}

val LargeInteger: CValue<GUID> get() = guidOf(0x927971f5u, 0x939u, 0x11d1u, 0x8be100c04fd8d503uL)

val NameTranslate: CValue<GUID> get() = guidOf(0x274fae1fu, 0x3626u, 0x11d1u, 0xa3a400c04fb950dcuL)

val NetAddress: CValue<GUID> get() = guidOf(0xb0b71247u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

class OPENQUERYWINDOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pFormParameters: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ppbFormParameters: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val clsidHandler: GUID get() = memberAt(8L)
    var pHandlerParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val clsidDefaultForm: GUID get() = memberAt(32L)
    var pPersistQuery: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
}

val OctetList: CValue<GUID> get() = guidOf(0x1241400fu, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

val Path: CValue<GUID> get() = guidOf(0xb2538919u, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

val Pathname: CValue<GUID> get() = guidOf(0x80d0d78u, 0xf421u, 0x11d0u, 0xa36e00c04fb950dcuL)

val PostalAddress: CValue<GUID> get() = guidOf(0xa75afcdu, 0x4680u, 0x11d1u, 0xa3b400c04fb950dcuL)

val PropertyEntry: CValue<GUID> get() = guidOf(0x72d3edc2u, 0xa4c4u, 0x11d0u, 0x853300c04fd8d503uL)

val PropertyValue: CValue<GUID> get() = guidOf(0x7b9e38b0u, 0xa97cu, 0x11d0u, 0x853400c04fd8d503uL)

val ReplicaPointer: CValue<GUID> get() = guidOf(0xf5d1badfu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

class SCHEDULE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Bandwidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumberOfSchedules: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Schedules: CPointer<SCHEDULE_HEADER> get() = arrayMemberAt(12L)
}

class SCHEDULE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

val SecurityDescriptor: CValue<GUID> get() = guidOf(0xb958f73cu, 0x9bddu, 0x11d0u, 0x852c00c04fd8d503uL)

val Timestamp: CValue<GUID> get() = guidOf(0xb2bed2ebu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

val TypedName: CValue<GUID> get() = guidOf(0xb33143cbu, 0x4080u, 0x11d1u, 0xa3ac00c04fb950dcuL)

val WinNTSystemInfo: CValue<GUID> get() = guidOf(0x66182ec4u, 0xafd1u, 0x11d2u, 0x9cb90000f87a369euL)

