@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.authorization

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(90)

typealias ACCESS_MODE = Int

const val NOT_USED_ACCESS: Int = 0

const val GRANT_ACCESS: Int = 1

const val SET_ACCESS: Int = 2

const val DENY_ACCESS: Int = 3

const val REVOKE_ACCESS: Int = 4

const val SET_AUDIT_SUCCESS: Int = 5

const val SET_AUDIT_FAILURE: Int = 6

class ACTRL_ACCESSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPropertyAccessList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_ACCESSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPropertyAccessList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_ACCESS_ENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val Trustee: TRUSTEE_A get() = memberAt(0L)
    var fAccessFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Access: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ProvSpecificAccess: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Inheritance: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lpInheritProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class ACTRL_ACCESS_ENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val Trustee: TRUSTEE_W get() = memberAt(0L)
    var fAccessFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Access: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ProvSpecificAccess: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Inheritance: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lpInheritProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias ACTRL_ACCESS_ENTRY_ACCESS_FLAGS = UInt

const val ACTRL_ACCESS_ALLOWED: UInt = 0x1u

const val ACTRL_ACCESS_DENIED: UInt = 0x2u

const val ACTRL_AUDIT_SUCCESS: UInt = 0x4u

const val ACTRL_AUDIT_FAILURE: UInt = 0x8u

class ACTRL_ACCESS_ENTRY_LISTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pAccessList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_ACCESS_ENTRY_LISTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pAccessList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_ACCESS_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var fAccessPermission: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpAccessPermissionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_ACCESS_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var fAccessPermission: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpAccessPermissionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_CONTROL_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpControlId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpControlName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_CONTROL_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpControlId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpControlName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ACTRL_OVERLAPPED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Provider: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Reserved1: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Reserved2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class ACTRL_PROPERTY_ENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAccessEntryList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fListFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class ACTRL_PROPERTY_ENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pAccessEntryList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fListFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class AUDIT_IP_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 1)

    val pIpAddress: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class AUDIT_OBJECT_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val ObjectType: GUID get() = memberAt(0L)
    var Flags: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Level: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var AccessMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class AUDIT_OBJECT_TYPES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pObjectTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class AUDIT_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Data0: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var String: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var u: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var psid: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pguid: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var LogonId_LowPart: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pObjectTypes: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pIpAddress: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Data1: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var LogonId_HighPart: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
}

class AUDIT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Count: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Parameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias AUDIT_PARAM_TYPE = Int

const val APT_None: Int = 1

const val APT_String: Int = 2

const val APT_Ulong: Int = 3

const val APT_Pointer: Int = 4

const val APT_Sid: Int = 5

const val APT_LogonId: Int = 6

const val APT_ObjectTypeList: Int = 7

const val APT_Luid: Int = 8

const val APT_Guid: Int = 9

const val APT_Time: Int = 10

const val APT_Int64: Int = 11

const val APT_IpAddress: Int = 12

const val APT_LogonIdWithSid: Int = 13

typealias AUTHZ_ACCESS_CHECK_FLAGS = UInt

const val AUTHZ_ACCESS_CHECK_NO_DEEP_COPY_SD: UInt = 0x1u

typealias AUTHZ_ACCESS_CHECK_RESULTS_HANDLE = COpaquePointer?

class AUTHZ_ACCESS_REPLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ResultListLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var GrantedAccessMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SaclEvaluationResults: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Error: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class AUTHZ_ACCESS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var DesiredAccess: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PrincipalSelfSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ObjectTypeList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ObjectTypeListLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var OptionalArguments: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias AUTHZ_AUDIT_EVENT_HANDLE = COpaquePointer?

typealias AUTHZ_AUDIT_EVENT_INFORMATION_CLASS = Int

const val AuthzAuditEventInfoFlags: Int = 1

const val AuthzAuditEventInfoOperationType: Int = 2

const val AuthzAuditEventInfoObjectType: Int = 3

const val AuthzAuditEventInfoObjectName: Int = 4

const val AuthzAuditEventInfoAdditionalInfo: Int = 5

typealias AUTHZ_AUDIT_EVENT_TYPE_HANDLE = COpaquePointer?

class AUTHZ_AUDIT_EVENT_TYPE_LEGACY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var CategoryId: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var AuditId: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ParameterCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class AUTHZ_AUDIT_EVENT_TYPE_OLD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RefCount: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var hAudit: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val LinkId: platform.windows.LUID get() = memberAt(24L)
    val u: AUTHZ_AUDIT_EVENT_TYPE_UNION get() = memberAt(32L)
}

class AUTHZ_AUDIT_EVENT_TYPE_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    val Legacy: AUTHZ_AUDIT_EVENT_TYPE_LEGACY get() = memberAt(0L)
}

typealias AUTHZ_CAP_CHANGE_SUBSCRIPTION_HANDLE = COpaquePointer?

typealias AUTHZ_CLIENT_CONTEXT_HANDLE = COpaquePointer?

typealias AUTHZ_CONTEXT_INFORMATION_CLASS = Int

const val AuthzContextInfoUserSid: Int = 1

const val AuthzContextInfoGroupsSids: Int = 2

const val AuthzContextInfoRestrictedSids: Int = 3

const val AuthzContextInfoPrivileges: Int = 4

const val AuthzContextInfoExpirationTime: Int = 5

const val AuthzContextInfoServerContext: Int = 6

const val AuthzContextInfoIdentifier: Int = 7

const val AuthzContextInfoSource: Int = 8

const val AuthzContextInfoAll: Int = 9

const val AuthzContextInfoAuthenticationId: Int = 10

const val AuthzContextInfoSecurityAttributes: Int = 11

const val AuthzContextInfoDeviceSids: Int = 12

const val AuthzContextInfoUserClaims: Int = 13

const val AuthzContextInfoDeviceClaims: Int = 14

const val AuthzContextInfoAppContainerSid: Int = 15

const val AuthzContextInfoCapabilitySids: Int = 16

typealias AUTHZ_GENERATE_RESULTS = UInt

const val AUTHZ_GENERATE_SUCCESS_AUDIT: UInt = 0x1u

const val AUTHZ_GENERATE_FAILURE_AUDIT: UInt = 0x2u

typealias AUTHZ_INITIALIZE_OBJECT_ACCESS_AUDIT_EVENT_FLAGS = UInt

const val AUTHZ_NO_SUCCESS_AUDIT: UInt = 0x1u

const val AUTHZ_NO_FAILURE_AUDIT: UInt = 0x2u

const val AUTHZ_NO_ALLOC_STRINGS: UInt = 0x4u

class AUTHZ_INIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var szResourceManagerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnDynamicAccessCheck: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnComputeDynamicGroups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnFreeDynamicGroups: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnGetCentralAccessPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnFreeCentralAccessPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class AUTHZ_REGISTRATION_OBJECT_TYPE_NAME_OFFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szObjectTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias AUTHZ_RESOURCE_MANAGER_FLAGS = UInt

const val AUTHZ_RM_FLAG_NO_AUDIT: UInt = 0x1u

const val AUTHZ_RM_FLAG_INITIALIZE_UNDER_IMPERSONATION: UInt = 0x2u

const val AUTHZ_RM_FLAG_NO_CENTRAL_ACCESS_POLICIES: UInt = 0x4u

typealias AUTHZ_RESOURCE_MANAGER_HANDLE = COpaquePointer?

class AUTHZ_RPC_INIT_INFO_CLIENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ObjectUuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProtSeq: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NetworkAddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Endpoint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Options: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ServerSpn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class AUTHZ_SECURITY_ATTRIBUTES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Attribute_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pAttributeV1: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var AttributeCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Attribute: _Attribute_e__Union get() = memberAt(8L)
}

typealias AUTHZ_SECURITY_ATTRIBUTE_FLAGS = UInt

const val AUTHZ_SECURITY_ATTRIBUTE_NON_INHERITABLE: UInt = 0x1u

const val AUTHZ_SECURITY_ATTRIBUTE_VALUE_CASE_SENSITIVE: UInt = 0x2u

class AUTHZ_SECURITY_ATTRIBUTE_FQBN_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class AUTHZ_SECURITY_ATTRIBUTE_OCTET_STRING_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValueLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias AUTHZ_SECURITY_ATTRIBUTE_OPERATION = Int

const val AUTHZ_SECURITY_ATTRIBUTE_OPERATION_NONE: Int = 0

const val AUTHZ_SECURITY_ATTRIBUTE_OPERATION_REPLACE_ALL: Int = 1

const val AUTHZ_SECURITY_ATTRIBUTE_OPERATION_ADD: Int = 2

const val AUTHZ_SECURITY_ATTRIBUTE_OPERATION_DELETE: Int = 3

const val AUTHZ_SECURITY_ATTRIBUTE_OPERATION_REPLACE: Int = 4

class AUTHZ_SECURITY_ATTRIBUTE_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Values_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pInt64: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pUint64: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ppString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pFqbn: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pOctetString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValueType: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ValueCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Values: _Values_e__Union get() = memberAt(24L)
}

typealias AUTHZ_SECURITY_EVENT_PROVIDER_HANDLE = COpaquePointer?

typealias AUTHZ_SID_OPERATION = Int

const val AUTHZ_SID_OPERATION_NONE: Int = 0

const val AUTHZ_SID_OPERATION_REPLACE_ALL: Int = 1

const val AUTHZ_SID_OPERATION_ADD: Int = 2

const val AUTHZ_SID_OPERATION_DELETE: Int = 3

const val AUTHZ_SID_OPERATION_REPLACE: Int = 4

class AUTHZ_SOURCE_SCHEMA_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pReserved: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pProviderGuid: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szEventSourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szEventMessageFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szEventSourceXmlSchemaFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szEventAccessStringsFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var szExecutableImagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
    var dwObjectTypeNameCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val ObjectTypeNames: CPointer<AUTHZ_REGISTRATION_OBJECT_TYPE_NAME_OFFSET> get() = arrayMemberAt(64L)
}

typealias AZ_PROP_CONSTANTS = Int

const val AZ_PROP_NAME: Int = 1

const val AZ_PROP_DESCRIPTION: Int = 2

const val AZ_PROP_WRITABLE: Int = 3

const val AZ_PROP_APPLICATION_DATA: Int = 4

const val AZ_PROP_CHILD_CREATE: Int = 5

const val AZ_MAX_APPLICATION_NAME_LENGTH: Int = 512

const val AZ_MAX_OPERATION_NAME_LENGTH: Int = 64

const val AZ_MAX_TASK_NAME_LENGTH: Int = 64

const val AZ_MAX_SCOPE_NAME_LENGTH: Int = 65536

const val AZ_MAX_GROUP_NAME_LENGTH: Int = 64

const val AZ_MAX_ROLE_NAME_LENGTH: Int = 64

const val AZ_MAX_NAME_LENGTH: Int = 65536

const val AZ_MAX_DESCRIPTION_LENGTH: Int = 1024

const val AZ_MAX_APPLICATION_DATA_LENGTH: Int = 4096

const val AZ_SUBMIT_FLAG_ABORT: Int = 1

const val AZ_SUBMIT_FLAG_FLUSH: Int = 2

const val AZ_MAX_POLICY_URL_LENGTH: Int = 65536

const val AZ_AZSTORE_FLAG_CREATE: Int = 1

const val AZ_AZSTORE_FLAG_MANAGE_STORE_ONLY: Int = 2

const val AZ_AZSTORE_FLAG_BATCH_UPDATE: Int = 4

const val AZ_AZSTORE_FLAG_AUDIT_IS_CRITICAL: Int = 8

const val AZ_AZSTORE_FORCE_APPLICATION_CLOSE: Int = 16

const val AZ_AZSTORE_NT6_FUNCTION_LEVEL: Int = 32

const val AZ_AZSTORE_FLAG_MANAGE_ONLY_PASSIVE_SUBMIT: Int = 32768

const val AZ_PROP_AZSTORE_DOMAIN_TIMEOUT: Int = 100

const val AZ_AZSTORE_DEFAULT_DOMAIN_TIMEOUT: Int = 15000

const val AZ_PROP_AZSTORE_SCRIPT_ENGINE_TIMEOUT: Int = 101

const val AZ_AZSTORE_MIN_DOMAIN_TIMEOUT: Int = 500

const val AZ_AZSTORE_MIN_SCRIPT_ENGINE_TIMEOUT: Int = 5000

const val AZ_AZSTORE_DEFAULT_SCRIPT_ENGINE_TIMEOUT: Int = 45000

const val AZ_PROP_AZSTORE_MAX_SCRIPT_ENGINES: Int = 102

const val AZ_AZSTORE_DEFAULT_MAX_SCRIPT_ENGINES: Int = 120

const val AZ_PROP_AZSTORE_MAJOR_VERSION: Int = 103

const val AZ_PROP_AZSTORE_MINOR_VERSION: Int = 104

const val AZ_PROP_AZSTORE_TARGET_MACHINE: Int = 105

const val AZ_PROP_AZTORE_IS_ADAM_INSTANCE: Int = 106

const val AZ_PROP_OPERATION_ID: Int = 200

const val AZ_PROP_TASK_OPERATIONS: Int = 300

const val AZ_PROP_TASK_BIZRULE: Int = 301

const val AZ_PROP_TASK_BIZRULE_LANGUAGE: Int = 302

const val AZ_PROP_TASK_TASKS: Int = 303

const val AZ_PROP_TASK_BIZRULE_IMPORTED_PATH: Int = 304

const val AZ_PROP_TASK_IS_ROLE_DEFINITION: Int = 305

const val AZ_MAX_TASK_BIZRULE_LENGTH: Int = 65536

const val AZ_MAX_TASK_BIZRULE_LANGUAGE_LENGTH: Int = 64

const val AZ_MAX_TASK_BIZRULE_IMPORTED_PATH_LENGTH: Int = 512

const val AZ_MAX_BIZRULE_STRING: Int = 65536

const val AZ_PROP_GROUP_TYPE: Int = 400

const val AZ_GROUPTYPE_LDAP_QUERY: Int = 1

const val AZ_GROUPTYPE_BASIC: Int = 2

const val AZ_GROUPTYPE_BIZRULE: Int = 3

const val AZ_PROP_GROUP_APP_MEMBERS: Int = 401

const val AZ_PROP_GROUP_APP_NON_MEMBERS: Int = 402

const val AZ_PROP_GROUP_LDAP_QUERY: Int = 403

const val AZ_MAX_GROUP_LDAP_QUERY_LENGTH: Int = 4096

const val AZ_PROP_GROUP_MEMBERS: Int = 404

const val AZ_PROP_GROUP_NON_MEMBERS: Int = 405

const val AZ_PROP_GROUP_MEMBERS_NAME: Int = 406

const val AZ_PROP_GROUP_NON_MEMBERS_NAME: Int = 407

const val AZ_PROP_GROUP_BIZRULE: Int = 408

const val AZ_PROP_GROUP_BIZRULE_LANGUAGE: Int = 409

const val AZ_PROP_GROUP_BIZRULE_IMPORTED_PATH: Int = 410

const val AZ_MAX_GROUP_BIZRULE_LENGTH: Int = 65536

const val AZ_MAX_GROUP_BIZRULE_LANGUAGE_LENGTH: Int = 64

const val AZ_MAX_GROUP_BIZRULE_IMPORTED_PATH_LENGTH: Int = 512

const val AZ_PROP_ROLE_APP_MEMBERS: Int = 500

const val AZ_PROP_ROLE_MEMBERS: Int = 501

const val AZ_PROP_ROLE_OPERATIONS: Int = 502

const val AZ_PROP_ROLE_TASKS: Int = 504

const val AZ_PROP_ROLE_MEMBERS_NAME: Int = 505

const val AZ_PROP_SCOPE_BIZRULES_WRITABLE: Int = 600

const val AZ_PROP_SCOPE_CAN_BE_DELEGATED: Int = 601

const val AZ_PROP_CLIENT_CONTEXT_USER_DN: Int = 700

const val AZ_PROP_CLIENT_CONTEXT_USER_SAM_COMPAT: Int = 701

const val AZ_PROP_CLIENT_CONTEXT_USER_DISPLAY: Int = 702

const val AZ_PROP_CLIENT_CONTEXT_USER_GUID: Int = 703

const val AZ_PROP_CLIENT_CONTEXT_USER_CANONICAL: Int = 704

const val AZ_PROP_CLIENT_CONTEXT_USER_UPN: Int = 705

const val AZ_PROP_CLIENT_CONTEXT_USER_DNS_SAM_COMPAT: Int = 707

const val AZ_PROP_CLIENT_CONTEXT_ROLE_FOR_ACCESS_CHECK: Int = 708

const val AZ_PROP_CLIENT_CONTEXT_LDAP_QUERY_DN: Int = 709

const val AZ_PROP_APPLICATION_AUTHZ_INTERFACE_CLSID: Int = 800

const val AZ_PROP_APPLICATION_VERSION: Int = 801

const val AZ_MAX_APPLICATION_VERSION_LENGTH: Int = 512

const val AZ_PROP_APPLICATION_NAME: Int = 802

const val AZ_PROP_APPLICATION_BIZRULE_ENABLED: Int = 803

const val AZ_PROP_APPLY_STORE_SACL: Int = 900

const val AZ_PROP_GENERATE_AUDITS: Int = 901

const val AZ_PROP_POLICY_ADMINS: Int = 902

const val AZ_PROP_POLICY_READERS: Int = 903

const val AZ_PROP_DELEGATED_POLICY_USERS: Int = 904

const val AZ_PROP_POLICY_ADMINS_NAME: Int = 905

const val AZ_PROP_POLICY_READERS_NAME: Int = 906

const val AZ_PROP_DELEGATED_POLICY_USERS_NAME: Int = 907

const val AZ_CLIENT_CONTEXT_SKIP_GROUP: Int = 1

const val AZ_CLIENT_CONTEXT_SKIP_LDAP_QUERY: Int = 1

const val AZ_CLIENT_CONTEXT_GET_GROUP_RECURSIVE: Int = 2

const val AZ_CLIENT_CONTEXT_GET_GROUPS_STORE_LEVEL_ONLY: Int = 2

const val SDDL_REVISION_1: UInt = 0x1u

const val SDDL_REVISION: UInt = 0x1u

const val SDDL_OWNER: String = "O"

const val SDDL_GROUP: String = "G"

const val SDDL_DACL: String = "D"

const val SDDL_SACL: String = "S"

const val SDDL_PROTECTED: String = "P"

const val SDDL_AUTO_INHERIT_REQ: String = "AR"

const val SDDL_AUTO_INHERITED: String = "AI"

const val SDDL_NULL_ACL: String = "NO_ACCESS_CONTROL"

const val SDDL_ACCESS_ALLOWED: String = "A"

const val SDDL_ACCESS_DENIED: String = "D"

const val SDDL_OBJECT_ACCESS_ALLOWED: String = "OA"

const val SDDL_OBJECT_ACCESS_DENIED: String = "OD"

const val SDDL_AUDIT: String = "AU"

const val SDDL_ALARM: String = "AL"

const val SDDL_OBJECT_AUDIT: String = "OU"

const val SDDL_OBJECT_ALARM: String = "OL"

const val SDDL_MANDATORY_LABEL: String = "ML"

const val SDDL_PROCESS_TRUST_LABEL: String = "TL"

const val SDDL_CALLBACK_ACCESS_ALLOWED: String = "XA"

const val SDDL_CALLBACK_ACCESS_DENIED: String = "XD"

const val SDDL_RESOURCE_ATTRIBUTE: String = "RA"

const val SDDL_SCOPED_POLICY_ID: String = "SP"

const val SDDL_CALLBACK_AUDIT: String = "XU"

const val SDDL_CALLBACK_OBJECT_ACCESS_ALLOWED: String = "ZA"

const val SDDL_ACCESS_FILTER: String = "FL"

const val SDDL_INT: String = "TI"

const val SDDL_UINT: String = "TU"

const val SDDL_WSTRING: String = "TS"

const val SDDL_SID: String = "TD"

const val SDDL_BLOB: String = "TX"

const val SDDL_BOOLEAN: String = "TB"

const val SDDL_CONTAINER_INHERIT: String = "CI"

const val SDDL_OBJECT_INHERIT: String = "OI"

const val SDDL_NO_PROPAGATE: String = "NP"

const val SDDL_INHERIT_ONLY: String = "IO"

const val SDDL_INHERITED: String = "ID"

const val SDDL_CRITICAL: String = "CR"

const val SDDL_TRUST_PROTECTED_FILTER: String = "TP"

const val SDDL_AUDIT_SUCCESS: String = "SA"

const val SDDL_AUDIT_FAILURE: String = "FA"

const val SDDL_READ_PROPERTY: String = "RP"

const val SDDL_WRITE_PROPERTY: String = "WP"

const val SDDL_CREATE_CHILD: String = "CC"

const val SDDL_DELETE_CHILD: String = "DC"

const val SDDL_LIST_CHILDREN: String = "LC"

const val SDDL_SELF_WRITE: String = "SW"

const val SDDL_LIST_OBJECT: String = "LO"

const val SDDL_DELETE_TREE: String = "DT"

const val SDDL_CONTROL_ACCESS: String = "CR"

const val SDDL_READ_CONTROL: String = "RC"

const val SDDL_WRITE_DAC: String = "WD"

const val SDDL_WRITE_OWNER: String = "WO"

const val SDDL_STANDARD_DELETE: String = "SD"

const val SDDL_GENERIC_ALL: String = "GA"

const val SDDL_GENERIC_READ: String = "GR"

const val SDDL_GENERIC_WRITE: String = "GW"

const val SDDL_GENERIC_EXECUTE: String = "GX"

const val SDDL_FILE_ALL: String = "FA"

const val SDDL_FILE_READ: String = "FR"

const val SDDL_FILE_WRITE: String = "FW"

const val SDDL_FILE_EXECUTE: String = "FX"

const val SDDL_KEY_ALL: String = "KA"

const val SDDL_KEY_READ: String = "KR"

const val SDDL_KEY_WRITE: String = "KW"

const val SDDL_KEY_EXECUTE: String = "KX"

const val SDDL_NO_WRITE_UP: String = "NW"

const val SDDL_NO_READ_UP: String = "NR"

const val SDDL_NO_EXECUTE_UP: String = "NX"

const val SDDL_ALIAS_SIZE: UInt = 0x2u

const val SDDL_DOMAIN_ADMINISTRATORS: String = "DA"

const val SDDL_DOMAIN_GUESTS: String = "DG"

const val SDDL_DOMAIN_USERS: String = "DU"

const val SDDL_ENTERPRISE_DOMAIN_CONTROLLERS: String = "ED"

const val SDDL_DOMAIN_DOMAIN_CONTROLLERS: String = "DD"

const val SDDL_DOMAIN_COMPUTERS: String = "DC"

const val SDDL_BUILTIN_ADMINISTRATORS: String = "BA"

const val SDDL_BUILTIN_GUESTS: String = "BG"

const val SDDL_BUILTIN_USERS: String = "BU"

const val SDDL_LOCAL_ADMIN: String = "LA"

const val SDDL_LOCAL_GUEST: String = "LG"

const val SDDL_ACCOUNT_OPERATORS: String = "AO"

const val SDDL_BACKUP_OPERATORS: String = "BO"

const val SDDL_PRINTER_OPERATORS: String = "PO"

const val SDDL_SERVER_OPERATORS: String = "SO"

const val SDDL_AUTHENTICATED_USERS: String = "AU"

const val SDDL_PERSONAL_SELF: String = "PS"

const val SDDL_CREATOR_OWNER: String = "CO"

const val SDDL_CREATOR_GROUP: String = "CG"

const val SDDL_LOCAL_SYSTEM: String = "SY"

const val SDDL_POWER_USERS: String = "PU"

const val SDDL_EVERYONE: String = "WD"

const val SDDL_REPLICATOR: String = "RE"

const val SDDL_INTERACTIVE: String = "IU"

const val SDDL_NETWORK: String = "NU"

const val SDDL_SERVICE: String = "SU"

const val SDDL_RESTRICTED_CODE: String = "RC"

const val SDDL_WRITE_RESTRICTED_CODE: String = "WR"

const val SDDL_ANONYMOUS: String = "AN"

const val SDDL_SCHEMA_ADMINISTRATORS: String = "SA"

const val SDDL_CERT_SERV_ADMINISTRATORS: String = "CA"

const val SDDL_RAS_SERVERS: String = "RS"

const val SDDL_ENTERPRISE_ADMINS: String = "EA"

const val SDDL_GROUP_POLICY_ADMINS: String = "PA"

const val SDDL_ALIAS_PREW2KCOMPACC: String = "RU"

const val SDDL_LOCAL_SERVICE: String = "LS"

const val SDDL_NETWORK_SERVICE: String = "NS"

const val SDDL_REMOTE_DESKTOP: String = "RD"

const val SDDL_NETWORK_CONFIGURATION_OPS: String = "NO"

const val SDDL_PERFMON_USERS: String = "MU"

const val SDDL_PERFLOG_USERS: String = "LU"

const val SDDL_IIS_USERS: String = "IS"

const val SDDL_CRYPTO_OPERATORS: String = "CY"

const val SDDL_OWNER_RIGHTS: String = "OW"

const val SDDL_EVENT_LOG_READERS: String = "ER"

const val SDDL_ENTERPRISE_RO_DCs: String = "RO"

const val SDDL_CERTSVC_DCOM_ACCESS: String = "CD"

const val SDDL_ALL_APP_PACKAGES: String = "AC"

const val SDDL_RDS_REMOTE_ACCESS_SERVERS: String = "RA"

const val SDDL_RDS_ENDPOINT_SERVERS: String = "ES"

const val SDDL_RDS_MANAGEMENT_SERVERS: String = "MS"

const val SDDL_USER_MODE_DRIVERS: String = "UD"

const val SDDL_HYPER_V_ADMINS: String = "HA"

const val SDDL_CLONEABLE_CONTROLLERS: String = "CN"

const val SDDL_ACCESS_CONTROL_ASSISTANCE_OPS: String = "AA"

const val SDDL_REMOTE_MANAGEMENT_USERS: String = "RM"

const val SDDL_AUTHORITY_ASSERTED: String = "AS"

const val SDDL_SERVICE_ASSERTED: String = "SS"

const val SDDL_PROTECTED_USERS: String = "AP"

const val SDDL_KEY_ADMINS: String = "KA"

const val SDDL_ENTERPRISE_KEY_ADMINS: String = "EK"

const val SDDL_USER_MODE_HARDWARE_OPERATORS: String = "HO"

const val SDDL_OPENSSH_USERS: String = "SH"

const val SDDL_CUA_USERS: String = "CU"

const val SDDL_ML_LOW: String = "LW"

const val SDDL_ML_MEDIUM: String = "ME"

const val SDDL_ML_MEDIUM_PLUS: String = "MP"

const val SDDL_ML_HIGH: String = "HI"

const val SDDL_ML_SYSTEM: String = "SI"

const val SDDL_SEPERATOR: String = ";"

const val SDDL_DELIMINATOR: String = ":"

const val SDDL_ACE_BEGIN: String = "("

const val SDDL_ACE_END: String = ")"

const val SDDL_ACE_COND_BEGIN: String = "("

const val SDDL_ACE_COND_END: String = ")"

const val SDDL_SPACE: String = " "

const val SDDL_ACE_COND_BLOB_PREFIX: String = "#"

const val SDDL_ACE_COND_SID_PREFIX: String = "SID"

const val SDDL_ACE_COND_ATTRIBUTE_PREFIX: String = "@"

const val SDDL_ACE_COND_USER_ATTRIBUTE_PREFIX: String = "@USER."

const val SDDL_ACE_COND_RESOURCE_ATTRIBUTE_PREFIX: String = "@RESOURCE."

const val SDDL_ACE_COND_DEVICE_ATTRIBUTE_PREFIX: String = "@DEVICE."

const val SDDL_ACE_COND_TOKEN_ATTRIBUTE_PREFIX: String = "@TOKEN."

const val INHERITED_ACCESS_ENTRY: UInt = 0x10u

const val INHERITED_PARENT: UInt = 0x10000000u

const val INHERITED_GRANDPARENT: UInt = 0x20000000u

const val ACCCTRL_DEFAULT_PROVIDERA: String = "Windows NT Access Provider"

const val ACCCTRL_DEFAULT_PROVIDERW: String = "Windows NT Access Provider"

const val ACCCTRL_DEFAULT_PROVIDER: String = "Windows NT Access Provider"

const val TRUSTEE_ACCESS_ALLOWED: Int = 1

const val TRUSTEE_ACCESS_READ: Int = 2

const val TRUSTEE_ACCESS_WRITE: Int = 4

const val TRUSTEE_ACCESS_EXPLICIT: Int = 1

const val TRUSTEE_ACCESS_ALL: Int = -1

const val ACTRL_RESERVED: UInt = 0x0u

const val ACTRL_PERM_1: UInt = 0x1u

const val ACTRL_PERM_2: UInt = 0x2u

const val ACTRL_PERM_3: UInt = 0x4u

const val ACTRL_PERM_4: UInt = 0x8u

const val ACTRL_PERM_5: UInt = 0x10u

const val ACTRL_PERM_6: UInt = 0x20u

const val ACTRL_PERM_7: UInt = 0x40u

const val ACTRL_PERM_8: UInt = 0x80u

const val ACTRL_PERM_9: UInt = 0x100u

const val ACTRL_PERM_10: UInt = 0x200u

const val ACTRL_PERM_11: UInt = 0x400u

const val ACTRL_PERM_12: UInt = 0x800u

const val ACTRL_PERM_13: UInt = 0x1000u

const val ACTRL_PERM_14: UInt = 0x2000u

const val ACTRL_PERM_15: UInt = 0x4000u

const val ACTRL_PERM_16: UInt = 0x8000u

const val ACTRL_PERM_17: UInt = 0x10000u

const val ACTRL_PERM_18: UInt = 0x20000u

const val ACTRL_PERM_19: UInt = 0x40000u

const val ACTRL_PERM_20: UInt = 0x80000u

const val ACTRL_ACCESS_PROTECTED: UInt = 0x1u

const val ACTRL_SYSTEM_ACCESS: UInt = 0x4000000u

const val ACTRL_DELETE: UInt = 0x8000000u

const val ACTRL_READ_CONTROL: UInt = 0x10000000u

const val ACTRL_CHANGE_ACCESS: UInt = 0x20000000u

const val ACTRL_CHANGE_OWNER: UInt = 0x40000000u

const val ACTRL_SYNCHRONIZE: UInt = 0x80000000u

const val ACTRL_STD_RIGHTS_ALL: UInt = 0xf8000000u

const val ACTRL_FILE_READ: UInt = 0x1u

const val ACTRL_FILE_WRITE: UInt = 0x2u

const val ACTRL_FILE_APPEND: UInt = 0x4u

const val ACTRL_FILE_READ_PROP: UInt = 0x8u

const val ACTRL_FILE_WRITE_PROP: UInt = 0x10u

const val ACTRL_FILE_EXECUTE: UInt = 0x20u

const val ACTRL_FILE_READ_ATTRIB: UInt = 0x80u

const val ACTRL_FILE_WRITE_ATTRIB: UInt = 0x100u

const val ACTRL_FILE_CREATE_PIPE: UInt = 0x200u

const val ACTRL_DIR_LIST: UInt = 0x1u

const val ACTRL_DIR_CREATE_OBJECT: UInt = 0x2u

const val ACTRL_DIR_CREATE_CHILD: UInt = 0x4u

const val ACTRL_DIR_DELETE_CHILD: UInt = 0x40u

const val ACTRL_DIR_TRAVERSE: UInt = 0x20u

const val ACTRL_KERNEL_TERMINATE: UInt = 0x1u

const val ACTRL_KERNEL_THREAD: UInt = 0x2u

const val ACTRL_KERNEL_VM: UInt = 0x4u

const val ACTRL_KERNEL_VM_READ: UInt = 0x8u

const val ACTRL_KERNEL_VM_WRITE: UInt = 0x10u

const val ACTRL_KERNEL_DUP_HANDLE: UInt = 0x20u

const val ACTRL_KERNEL_PROCESS: UInt = 0x40u

const val ACTRL_KERNEL_SET_INFO: UInt = 0x80u

const val ACTRL_KERNEL_GET_INFO: UInt = 0x100u

const val ACTRL_KERNEL_CONTROL: UInt = 0x200u

const val ACTRL_KERNEL_ALERT: UInt = 0x400u

const val ACTRL_KERNEL_GET_CONTEXT: UInt = 0x800u

const val ACTRL_KERNEL_SET_CONTEXT: UInt = 0x1000u

const val ACTRL_KERNEL_TOKEN: UInt = 0x2000u

const val ACTRL_KERNEL_IMPERSONATE: UInt = 0x4000u

const val ACTRL_KERNEL_DIMPERSONATE: UInt = 0x8000u

const val ACTRL_PRINT_SADMIN: UInt = 0x1u

const val ACTRL_PRINT_SLIST: UInt = 0x2u

const val ACTRL_PRINT_PADMIN: UInt = 0x4u

const val ACTRL_PRINT_PUSE: UInt = 0x8u

const val ACTRL_PRINT_JADMIN: UInt = 0x10u

const val ACTRL_SVC_GET_INFO: UInt = 0x1u

const val ACTRL_SVC_SET_INFO: UInt = 0x2u

const val ACTRL_SVC_STATUS: UInt = 0x4u

const val ACTRL_SVC_LIST: UInt = 0x8u

const val ACTRL_SVC_START: UInt = 0x10u

const val ACTRL_SVC_STOP: UInt = 0x20u

const val ACTRL_SVC_PAUSE: UInt = 0x40u

const val ACTRL_SVC_INTERROGATE: UInt = 0x80u

const val ACTRL_SVC_UCONTROL: UInt = 0x100u

const val ACTRL_REG_QUERY: UInt = 0x1u

const val ACTRL_REG_SET: UInt = 0x2u

const val ACTRL_REG_CREATE_CHILD: UInt = 0x4u

const val ACTRL_REG_LIST: UInt = 0x8u

const val ACTRL_REG_NOTIFY: UInt = 0x10u

const val ACTRL_REG_LINK: UInt = 0x20u

const val ACTRL_WIN_CLIPBRD: UInt = 0x1u

const val ACTRL_WIN_GLOBAL_ATOMS: UInt = 0x2u

const val ACTRL_WIN_CREATE: UInt = 0x4u

const val ACTRL_WIN_LIST_DESK: UInt = 0x8u

const val ACTRL_WIN_LIST: UInt = 0x10u

const val ACTRL_WIN_READ_ATTRIBS: UInt = 0x20u

const val ACTRL_WIN_WRITE_ATTRIBS: UInt = 0x40u

const val ACTRL_WIN_SCREEN: UInt = 0x80u

const val ACTRL_WIN_EXIT: UInt = 0x100u

const val ACTRL_ACCESS_NO_OPTIONS: UInt = 0x0u

const val ACTRL_ACCESS_SUPPORTS_OBJECT_ENTRIES: UInt = 0x1u

const val AUDIT_TYPE_LEGACY: UInt = 0x1u

const val AUDIT_TYPE_WMI: UInt = 0x2u

const val AP_ParamTypeBits: UInt = 0x8u

const val AP_ParamTypeMask: Int = 255

const val _AUTHZ_SS_MAXSIZE: UInt = 0x80u

const val APF_AuditFailure: UInt = 0x0u

const val APF_AuditSuccess: UInt = 0x1u

const val APF_ValidFlags: UInt = 0x1u

const val AUTHZP_WPD_EVENT: UInt = 0x10u

const val AUTHZ_ALLOW_MULTIPLE_SOURCE_INSTANCES: UInt = 0x1u

const val AUTHZ_MIGRATED_LEGACY_PUBLISHER: UInt = 0x2u

const val AUTHZ_AUDIT_INSTANCE_INFORMATION: UInt = 0x2u

const val AUTHZ_SKIP_TOKEN_GROUPS: UInt = 0x2u

const val AUTHZ_REQUIRE_S4U_LOGON: UInt = 0x4u

const val AUTHZ_COMPUTE_PRIVILEGES: UInt = 0x8u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_INVALID: UInt = 0x0u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_INT64: UInt = 0x1u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_UINT64: UInt = 0x2u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_STRING: UInt = 0x3u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_FQBN: UInt = 0x4u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_SID: UInt = 0x5u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_BOOLEAN: UInt = 0x6u

const val AUTHZ_SECURITY_ATTRIBUTE_TYPE_OCTET_STRING: UInt = 0x10u

const val AUTHZ_SECURITY_ATTRIBUTES_INFORMATION_VERSION_V1: UInt = 0x1u

const val AUTHZ_SECURITY_ATTRIBUTES_INFORMATION_VERSION: UInt = 0x1u

const val AUTHZ_RPC_INIT_INFO_CLIENT_VERSION_V1: UInt = 0x1u

const val AUTHZ_INIT_INFO_VERSION_V1: UInt = 0x1u

const val AUTHZ_WPD_CATEGORY_FLAG: UInt = 0x10u

const val AUTHZ_FLAG_ALLOW_MULTIPLE_SOURCE_INSTANCES: UInt = 0x1u

const val OLESCRIPT_E_SYNTAX: Int = -2147352319

fun AuthzAccessCheck(Flags: UInt, hAuthzClientContext: CPointer<*>?, pRequest: CPointer<*>?, hAuditEvent: CPointer<*>?, pSecurityDescriptor: CPointer<*>?, OptionalSecurityDescriptorArray: CPointer<*>?, OptionalSecurityDescriptorCount: UInt, pReply: CPointer<*>?, phAccessCheckResults: CPointer<*>?): Int = proc(procs, 0, "AUTHZ.dll", "AuthzAccessCheck").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(hAuthzClientContext), address(pRequest), address(hAuditEvent), address(pSecurityDescriptor), address(OptionalSecurityDescriptorArray), OptionalSecurityDescriptorCount.toInt(), address(pReply), address(phAccessCheckResults))

fun AuthzAccessCheck(Flags: UInt, hAuthzClientContext: CValuesRef<*>?, pRequest: CValuesRef<*>?, hAuditEvent: CValuesRef<*>?, pSecurityDescriptor: CValuesRef<*>?, OptionalSecurityDescriptorArray: CValuesRef<*>?, OptionalSecurityDescriptorCount: UInt, pReply: CValuesRef<*>?, phAccessCheckResults: CValuesRef<*>?): Int = memScoped { AuthzAccessCheck(Flags, hAuthzClientContext?.getPointer(this), pRequest?.getPointer(this), hAuditEvent?.getPointer(this), pSecurityDescriptor?.getPointer(this), OptionalSecurityDescriptorArray?.getPointer(this), OptionalSecurityDescriptorCount, pReply?.getPointer(this), phAccessCheckResults?.getPointer(this)) }

fun AuthzCachedAccessCheck(Flags: UInt, hAccessCheckResults: CPointer<*>?, pRequest: CPointer<*>?, hAuditEvent: CPointer<*>?, pReply: CPointer<*>?): Int = proc(procs, 1, "AUTHZ.dll", "AuthzCachedAccessCheck").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(hAccessCheckResults), address(pRequest), address(hAuditEvent), address(pReply))

fun AuthzCachedAccessCheck(Flags: UInt, hAccessCheckResults: CValuesRef<*>?, pRequest: CValuesRef<*>?, hAuditEvent: CValuesRef<*>?, pReply: CValuesRef<*>?): Int = memScoped { AuthzCachedAccessCheck(Flags, hAccessCheckResults?.getPointer(this), pRequest?.getPointer(this), hAuditEvent?.getPointer(this), pReply?.getPointer(this)) }

fun AuthzOpenObjectAudit(Flags: UInt, hAuthzClientContext: CPointer<*>?, pRequest: CPointer<*>?, hAuditEvent: CPointer<*>?, pSecurityDescriptor: CPointer<*>?, OptionalSecurityDescriptorArray: CPointer<*>?, OptionalSecurityDescriptorCount: UInt, pReply: CPointer<*>?): Int = proc(procs, 2, "AUTHZ.dll", "AuthzOpenObjectAudit").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(Flags.toInt(), address(hAuthzClientContext), address(pRequest), address(hAuditEvent), address(pSecurityDescriptor), address(OptionalSecurityDescriptorArray), OptionalSecurityDescriptorCount.toInt(), address(pReply))

fun AuthzOpenObjectAudit(Flags: UInt, hAuthzClientContext: CValuesRef<*>?, pRequest: CValuesRef<*>?, hAuditEvent: CValuesRef<*>?, pSecurityDescriptor: CValuesRef<*>?, OptionalSecurityDescriptorArray: CValuesRef<*>?, OptionalSecurityDescriptorCount: UInt, pReply: CValuesRef<*>?): Int = memScoped { AuthzOpenObjectAudit(Flags, hAuthzClientContext?.getPointer(this), pRequest?.getPointer(this), hAuditEvent?.getPointer(this), pSecurityDescriptor?.getPointer(this), OptionalSecurityDescriptorArray?.getPointer(this), OptionalSecurityDescriptorCount, pReply?.getPointer(this)) }

fun AuthzFreeHandle(hAccessCheckResults: CPointer<*>?): Int = proc(procs, 3, "AUTHZ.dll", "AuthzFreeHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hAccessCheckResults))

fun AuthzFreeHandle(hAccessCheckResults: CValuesRef<*>?): Int = memScoped { AuthzFreeHandle(hAccessCheckResults?.getPointer(this)) }

fun AuthzInitializeResourceManager(Flags: UInt, pfnDynamicAccessCheck: CPointer<*>?, pfnComputeDynamicGroups: CPointer<*>?, pfnFreeDynamicGroups: CPointer<*>?, szResourceManagerName: CPointer<*>?, phAuthzResourceManager: CPointer<*>?): Int = proc(procs, 4, "AUTHZ.dll", "AuthzInitializeResourceManager").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(pfnDynamicAccessCheck), address(pfnComputeDynamicGroups), address(pfnFreeDynamicGroups), address(szResourceManagerName), address(phAuthzResourceManager))

fun AuthzInitializeResourceManager(Flags: UInt, pfnDynamicAccessCheck: CValuesRef<*>?, pfnComputeDynamicGroups: CValuesRef<*>?, pfnFreeDynamicGroups: CValuesRef<*>?, szResourceManagerName: CValuesRef<*>?, phAuthzResourceManager: CValuesRef<*>?): Int = memScoped { AuthzInitializeResourceManager(Flags, pfnDynamicAccessCheck?.getPointer(this), pfnComputeDynamicGroups?.getPointer(this), pfnFreeDynamicGroups?.getPointer(this), szResourceManagerName?.getPointer(this), phAuthzResourceManager?.getPointer(this)) }

fun AuthzInitializeResourceManagerEx(Flags: UInt, pAuthzInitInfo: CPointer<*>?, phAuthzResourceManager: CPointer<*>?): Int = proc(procs, 5, "AUTHZ.dll", "AuthzInitializeResourceManagerEx").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(pAuthzInitInfo), address(phAuthzResourceManager))

fun AuthzInitializeResourceManagerEx(Flags: UInt, pAuthzInitInfo: CValuesRef<*>?, phAuthzResourceManager: CValuesRef<*>?): Int = memScoped { AuthzInitializeResourceManagerEx(Flags, pAuthzInitInfo?.getPointer(this), phAuthzResourceManager?.getPointer(this)) }

fun AuthzInitializeRemoteResourceManager(pRpcInitInfo: CPointer<*>?, phAuthzResourceManager: CPointer<*>?): Int = proc(procs, 6, "AUTHZ.dll", "AuthzInitializeRemoteResourceManager").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pRpcInitInfo), address(phAuthzResourceManager))

fun AuthzInitializeRemoteResourceManager(pRpcInitInfo: CValuesRef<*>?, phAuthzResourceManager: CValuesRef<*>?): Int = memScoped { AuthzInitializeRemoteResourceManager(pRpcInitInfo?.getPointer(this), phAuthzResourceManager?.getPointer(this)) }

fun AuthzFreeResourceManager(hAuthzResourceManager: CPointer<*>?): Int = proc(procs, 7, "AUTHZ.dll", "AuthzFreeResourceManager").toCPointer<CFunction<(Long) -> Int>>()!!(address(hAuthzResourceManager))

fun AuthzFreeResourceManager(hAuthzResourceManager: CValuesRef<*>?): Int = memScoped { AuthzFreeResourceManager(hAuthzResourceManager?.getPointer(this)) }

fun AuthzInitializeContextFromToken(Flags: UInt, TokenHandle: CPointer<*>?, hAuthzResourceManager: CPointer<*>?, pExpirationTime: CPointer<*>?, Identifier: CValue<platform.windows.LUID>, DynamicGroupArgs: CPointer<*>?, phAuthzClientContext: CPointer<*>?): Int = memScoped { proc(procs, 8, "AUTHZ.dll", "AuthzInitializeContextFromToken").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(TokenHandle), address(hAuthzResourceManager), address(pExpirationTime), byValue(Identifier.getPointer(this), sizeOf<platform.windows.LUID>()), address(DynamicGroupArgs), address(phAuthzClientContext)) }

fun AuthzInitializeContextFromToken(Flags: UInt, TokenHandle: CValuesRef<*>?, hAuthzResourceManager: CValuesRef<*>?, pExpirationTime: CValuesRef<*>?, Identifier: CValue<platform.windows.LUID>, DynamicGroupArgs: CValuesRef<*>?, phAuthzClientContext: CValuesRef<*>?): Int = memScoped { AuthzInitializeContextFromToken(Flags, TokenHandle?.getPointer(this), hAuthzResourceManager?.getPointer(this), pExpirationTime?.getPointer(this), Identifier, DynamicGroupArgs?.getPointer(this), phAuthzClientContext?.getPointer(this)) }

fun AuthzInitializeContextFromSid(Flags: UInt, UserSid: CPointer<*>?, hAuthzResourceManager: CPointer<*>?, pExpirationTime: CPointer<*>?, Identifier: CValue<platform.windows.LUID>, DynamicGroupArgs: CPointer<*>?, phAuthzClientContext: CPointer<*>?): Int = memScoped { proc(procs, 9, "AUTHZ.dll", "AuthzInitializeContextFromSid").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(UserSid), address(hAuthzResourceManager), address(pExpirationTime), byValue(Identifier.getPointer(this), sizeOf<platform.windows.LUID>()), address(DynamicGroupArgs), address(phAuthzClientContext)) }

fun AuthzInitializeContextFromSid(Flags: UInt, UserSid: CValuesRef<*>?, hAuthzResourceManager: CValuesRef<*>?, pExpirationTime: CValuesRef<*>?, Identifier: CValue<platform.windows.LUID>, DynamicGroupArgs: CValuesRef<*>?, phAuthzClientContext: CValuesRef<*>?): Int = memScoped { AuthzInitializeContextFromSid(Flags, UserSid?.getPointer(this), hAuthzResourceManager?.getPointer(this), pExpirationTime?.getPointer(this), Identifier, DynamicGroupArgs?.getPointer(this), phAuthzClientContext?.getPointer(this)) }

fun AuthzInitializeContextFromAuthzContext(Flags: UInt, hAuthzClientContext: CPointer<*>?, pExpirationTime: CPointer<*>?, Identifier: CValue<platform.windows.LUID>, DynamicGroupArgs: CPointer<*>?, phNewAuthzClientContext: CPointer<*>?): Int = memScoped { proc(procs, 10, "AUTHZ.dll", "AuthzInitializeContextFromAuthzContext").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(Flags.toInt(), address(hAuthzClientContext), address(pExpirationTime), byValue(Identifier.getPointer(this), sizeOf<platform.windows.LUID>()), address(DynamicGroupArgs), address(phNewAuthzClientContext)) }

fun AuthzInitializeContextFromAuthzContext(Flags: UInt, hAuthzClientContext: CValuesRef<*>?, pExpirationTime: CValuesRef<*>?, Identifier: CValue<platform.windows.LUID>, DynamicGroupArgs: CValuesRef<*>?, phNewAuthzClientContext: CValuesRef<*>?): Int = memScoped { AuthzInitializeContextFromAuthzContext(Flags, hAuthzClientContext?.getPointer(this), pExpirationTime?.getPointer(this), Identifier, DynamicGroupArgs?.getPointer(this), phNewAuthzClientContext?.getPointer(this)) }

fun AuthzInitializeCompoundContext(UserContext: CPointer<*>?, DeviceContext: CPointer<*>?, phCompoundContext: CPointer<*>?): Int = proc(procs, 11, "AUTHZ.dll", "AuthzInitializeCompoundContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(UserContext), address(DeviceContext), address(phCompoundContext))

fun AuthzInitializeCompoundContext(UserContext: CValuesRef<*>?, DeviceContext: CValuesRef<*>?, phCompoundContext: CValuesRef<*>?): Int = memScoped { AuthzInitializeCompoundContext(UserContext?.getPointer(this), DeviceContext?.getPointer(this), phCompoundContext?.getPointer(this)) }

fun AuthzAddSidsToContext(hAuthzClientContext: CPointer<*>?, Sids: CPointer<*>?, SidCount: UInt, RestrictedSids: CPointer<*>?, RestrictedSidCount: UInt, phNewAuthzClientContext: CPointer<*>?): Int = proc(procs, 12, "AUTHZ.dll", "AuthzAddSidsToContext").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hAuthzClientContext), address(Sids), SidCount.toInt(), address(RestrictedSids), RestrictedSidCount.toInt(), address(phNewAuthzClientContext))

fun AuthzAddSidsToContext(hAuthzClientContext: CValuesRef<*>?, Sids: CValuesRef<*>?, SidCount: UInt, RestrictedSids: CValuesRef<*>?, RestrictedSidCount: UInt, phNewAuthzClientContext: CValuesRef<*>?): Int = memScoped { AuthzAddSidsToContext(hAuthzClientContext?.getPointer(this), Sids?.getPointer(this), SidCount, RestrictedSids?.getPointer(this), RestrictedSidCount, phNewAuthzClientContext?.getPointer(this)) }

fun AuthzModifySecurityAttributes(hAuthzClientContext: CPointer<*>?, pOperations: CPointer<*>?, pAttributes: CPointer<*>?): Int = proc(procs, 13, "AUTHZ.dll", "AuthzModifySecurityAttributes").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hAuthzClientContext), address(pOperations), address(pAttributes))

fun AuthzModifySecurityAttributes(hAuthzClientContext: CValuesRef<*>?, pOperations: CValuesRef<*>?, pAttributes: CValuesRef<*>?): Int = memScoped { AuthzModifySecurityAttributes(hAuthzClientContext?.getPointer(this), pOperations?.getPointer(this), pAttributes?.getPointer(this)) }

fun AuthzModifyClaims(hAuthzClientContext: CPointer<*>?, ClaimClass: Int, pClaimOperations: CPointer<*>?, pClaims: CPointer<*>?): Int = proc(procs, 14, "AUTHZ.dll", "AuthzModifyClaims").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hAuthzClientContext), ClaimClass, address(pClaimOperations), address(pClaims))

fun AuthzModifyClaims(hAuthzClientContext: CValuesRef<*>?, ClaimClass: Int, pClaimOperations: CValuesRef<*>?, pClaims: CValuesRef<*>?): Int = memScoped { AuthzModifyClaims(hAuthzClientContext?.getPointer(this), ClaimClass, pClaimOperations?.getPointer(this), pClaims?.getPointer(this)) }

fun AuthzModifySids(hAuthzClientContext: CPointer<*>?, SidClass: Int, pSidOperations: CPointer<*>?, pSids: CPointer<*>?): Int = proc(procs, 15, "AUTHZ.dll", "AuthzModifySids").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hAuthzClientContext), SidClass, address(pSidOperations), address(pSids))

fun AuthzModifySids(hAuthzClientContext: CValuesRef<*>?, SidClass: Int, pSidOperations: CValuesRef<*>?, pSids: CValuesRef<*>?): Int = memScoped { AuthzModifySids(hAuthzClientContext?.getPointer(this), SidClass, pSidOperations?.getPointer(this), pSids?.getPointer(this)) }

fun AuthzSetAppContainerInformation(hAuthzClientContext: CPointer<*>?, pAppContainerSid: CPointer<*>?, CapabilityCount: UInt, pCapabilitySids: CPointer<*>?): Int = proc(procs, 16, "AUTHZ.dll", "AuthzSetAppContainerInformation").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hAuthzClientContext), address(pAppContainerSid), CapabilityCount.toInt(), address(pCapabilitySids))

fun AuthzSetAppContainerInformation(hAuthzClientContext: CValuesRef<*>?, pAppContainerSid: CValuesRef<*>?, CapabilityCount: UInt, pCapabilitySids: CValuesRef<*>?): Int = memScoped { AuthzSetAppContainerInformation(hAuthzClientContext?.getPointer(this), pAppContainerSid?.getPointer(this), CapabilityCount, pCapabilitySids?.getPointer(this)) }

fun AuthzGetInformationFromContext(hAuthzClientContext: CPointer<*>?, InfoClass: Int, BufferSize: UInt, pSizeRequired: CPointer<*>?, Buffer: CPointer<*>?): Int = proc(procs, 17, "AUTHZ.dll", "AuthzGetInformationFromContext").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hAuthzClientContext), InfoClass, BufferSize.toInt(), address(pSizeRequired), address(Buffer))

fun AuthzGetInformationFromContext(hAuthzClientContext: CValuesRef<*>?, InfoClass: Int, BufferSize: UInt, pSizeRequired: CValuesRef<*>?, Buffer: CValuesRef<*>?): Int = memScoped { AuthzGetInformationFromContext(hAuthzClientContext?.getPointer(this), InfoClass, BufferSize, pSizeRequired?.getPointer(this), Buffer?.getPointer(this)) }

fun AuthzFreeContext(hAuthzClientContext: CPointer<*>?): Int = proc(procs, 18, "AUTHZ.dll", "AuthzFreeContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(hAuthzClientContext))

fun AuthzFreeContext(hAuthzClientContext: CValuesRef<*>?): Int = memScoped { AuthzFreeContext(hAuthzClientContext?.getPointer(this)) }

fun AuthzInitializeObjectAccessAuditEvent(Flags: UInt, hAuditEventType: CPointer<*>?, szOperationType: CPointer<*>?, szObjectType: CPointer<*>?, szObjectName: CPointer<*>?, szAdditionalInfo: CPointer<*>?, phAuditEvent: CPointer<*>?, dwAdditionalParameterCount: UInt): Int = proc(procs, 19, "AUTHZ.dll", "AuthzInitializeObjectAccessAuditEvent").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(Flags.toInt(), address(hAuditEventType), address(szOperationType), address(szObjectType), address(szObjectName), address(szAdditionalInfo), address(phAuditEvent), dwAdditionalParameterCount.toInt())

fun AuthzInitializeObjectAccessAuditEvent(Flags: UInt, hAuditEventType: CValuesRef<*>?, szOperationType: CValuesRef<*>?, szObjectType: CValuesRef<*>?, szObjectName: CValuesRef<*>?, szAdditionalInfo: CValuesRef<*>?, phAuditEvent: CValuesRef<*>?, dwAdditionalParameterCount: UInt): Int = memScoped { AuthzInitializeObjectAccessAuditEvent(Flags, hAuditEventType?.getPointer(this), szOperationType?.getPointer(this), szObjectType?.getPointer(this), szObjectName?.getPointer(this), szAdditionalInfo?.getPointer(this), phAuditEvent?.getPointer(this), dwAdditionalParameterCount) }

fun AuthzInitializeObjectAccessAuditEvent2(Flags: UInt, hAuditEventType: CPointer<*>?, szOperationType: CPointer<*>?, szObjectType: CPointer<*>?, szObjectName: CPointer<*>?, szAdditionalInfo: CPointer<*>?, szAdditionalInfo2: CPointer<*>?, phAuditEvent: CPointer<*>?, dwAdditionalParameterCount: UInt): Int = proc(procs, 20, "AUTHZ.dll", "AuthzInitializeObjectAccessAuditEvent2").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(Flags.toInt(), address(hAuditEventType), address(szOperationType), address(szObjectType), address(szObjectName), address(szAdditionalInfo), address(szAdditionalInfo2), address(phAuditEvent), dwAdditionalParameterCount.toInt())

fun AuthzInitializeObjectAccessAuditEvent2(Flags: UInt, hAuditEventType: CValuesRef<*>?, szOperationType: CValuesRef<*>?, szObjectType: CValuesRef<*>?, szObjectName: CValuesRef<*>?, szAdditionalInfo: CValuesRef<*>?, szAdditionalInfo2: CValuesRef<*>?, phAuditEvent: CValuesRef<*>?, dwAdditionalParameterCount: UInt): Int = memScoped { AuthzInitializeObjectAccessAuditEvent2(Flags, hAuditEventType?.getPointer(this), szOperationType?.getPointer(this), szObjectType?.getPointer(this), szObjectName?.getPointer(this), szAdditionalInfo?.getPointer(this), szAdditionalInfo2?.getPointer(this), phAuditEvent?.getPointer(this), dwAdditionalParameterCount) }

fun AuthzFreeAuditEvent(hAuditEvent: CPointer<*>?): Int = proc(procs, 21, "AUTHZ.dll", "AuthzFreeAuditEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hAuditEvent))

fun AuthzFreeAuditEvent(hAuditEvent: CValuesRef<*>?): Int = memScoped { AuthzFreeAuditEvent(hAuditEvent?.getPointer(this)) }

fun AuthzEvaluateSacl(AuthzClientContext: CPointer<*>?, pRequest: CPointer<*>?, Sacl: CPointer<*>?, GrantedAccess: UInt, AccessGranted: Int, pbGenerateAudit: CPointer<*>?): Int = proc(procs, 22, "AUTHZ.dll", "AuthzEvaluateSacl").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(AuthzClientContext), address(pRequest), address(Sacl), GrantedAccess.toInt(), AccessGranted, address(pbGenerateAudit))

fun AuthzEvaluateSacl(AuthzClientContext: CValuesRef<*>?, pRequest: CValuesRef<*>?, Sacl: CValuesRef<*>?, GrantedAccess: UInt, AccessGranted: Int, pbGenerateAudit: CValuesRef<*>?): Int = memScoped { AuthzEvaluateSacl(AuthzClientContext?.getPointer(this), pRequest?.getPointer(this), Sacl?.getPointer(this), GrantedAccess, AccessGranted, pbGenerateAudit?.getPointer(this)) }

fun AuthzInstallSecurityEventSource(dwFlags: UInt, pRegistration: CPointer<*>?): Int = proc(procs, 23, "AUTHZ.dll", "AuthzInstallSecurityEventSource").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), address(pRegistration))

fun AuthzInstallSecurityEventSource(dwFlags: UInt, pRegistration: CValuesRef<*>?): Int = memScoped { AuthzInstallSecurityEventSource(dwFlags, pRegistration?.getPointer(this)) }

fun AuthzUninstallSecurityEventSource(dwFlags: UInt, szEventSourceName: CPointer<*>?): Int = proc(procs, 24, "AUTHZ.dll", "AuthzUninstallSecurityEventSource").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), address(szEventSourceName))

fun AuthzUninstallSecurityEventSource(dwFlags: UInt, szEventSourceName: CValuesRef<*>?): Int = memScoped { AuthzUninstallSecurityEventSource(dwFlags, szEventSourceName?.getPointer(this)) }

fun AuthzEnumerateSecurityEventSources(dwFlags: UInt, Buffer: CPointer<*>?, pdwCount: CPointer<*>?, pdwLength: CPointer<*>?): Int = proc(procs, 25, "AUTHZ.dll", "AuthzEnumerateSecurityEventSources").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(Buffer), address(pdwCount), address(pdwLength))

fun AuthzEnumerateSecurityEventSources(dwFlags: UInt, Buffer: CValuesRef<*>?, pdwCount: CValuesRef<*>?, pdwLength: CValuesRef<*>?): Int = memScoped { AuthzEnumerateSecurityEventSources(dwFlags, Buffer?.getPointer(this), pdwCount?.getPointer(this), pdwLength?.getPointer(this)) }

fun AuthzRegisterSecurityEventSource(dwFlags: UInt, szEventSourceName: CPointer<*>?, phEventProvider: CPointer<*>?): Int = proc(procs, 26, "AUTHZ.dll", "AuthzRegisterSecurityEventSource").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(szEventSourceName), address(phEventProvider))

fun AuthzRegisterSecurityEventSource(dwFlags: UInt, szEventSourceName: CValuesRef<*>?, phEventProvider: CValuesRef<*>?): Int = memScoped { AuthzRegisterSecurityEventSource(dwFlags, szEventSourceName?.getPointer(this), phEventProvider?.getPointer(this)) }

fun AuthzUnregisterSecurityEventSource(dwFlags: UInt, phEventProvider: CPointer<*>?): Int = proc(procs, 27, "AUTHZ.dll", "AuthzUnregisterSecurityEventSource").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlags.toInt(), address(phEventProvider))

fun AuthzUnregisterSecurityEventSource(dwFlags: UInt, phEventProvider: CValuesRef<*>?): Int = memScoped { AuthzUnregisterSecurityEventSource(dwFlags, phEventProvider?.getPointer(this)) }

fun AuthzReportSecurityEvent(dwFlags: UInt, hEventProvider: CPointer<*>?, dwAuditId: UInt, pUserSid: CPointer<*>?, dwCount: UInt): Int = proc(procs, 28, "AUTHZ.dll", "AuthzReportSecurityEvent").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(dwFlags.toInt(), address(hEventProvider), dwAuditId.toInt(), address(pUserSid), dwCount.toInt())

fun AuthzReportSecurityEvent(dwFlags: UInt, hEventProvider: CValuesRef<*>?, dwAuditId: UInt, pUserSid: CValuesRef<*>?, dwCount: UInt): Int = memScoped { AuthzReportSecurityEvent(dwFlags, hEventProvider?.getPointer(this), dwAuditId, pUserSid?.getPointer(this), dwCount) }

fun AuthzReportSecurityEventFromParams(dwFlags: UInt, hEventProvider: CPointer<*>?, dwAuditId: UInt, pUserSid: CPointer<*>?, pParams: CPointer<*>?): Int = proc(procs, 29, "AUTHZ.dll", "AuthzReportSecurityEventFromParams").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(hEventProvider), dwAuditId.toInt(), address(pUserSid), address(pParams))

fun AuthzReportSecurityEventFromParams(dwFlags: UInt, hEventProvider: CValuesRef<*>?, dwAuditId: UInt, pUserSid: CValuesRef<*>?, pParams: CValuesRef<*>?): Int = memScoped { AuthzReportSecurityEventFromParams(dwFlags, hEventProvider?.getPointer(this), dwAuditId, pUserSid?.getPointer(this), pParams?.getPointer(this)) }

fun AuthzRegisterCapChangeNotification(phCapChangeSubscription: CPointer<*>?, pfnCapChangeCallback: CPointer<*>?, pCallbackContext: CPointer<*>?): Int = proc(procs, 30, "AUTHZ.dll", "AuthzRegisterCapChangeNotification").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(phCapChangeSubscription), address(pfnCapChangeCallback), address(pCallbackContext))

fun AuthzRegisterCapChangeNotification(phCapChangeSubscription: CValuesRef<*>?, pfnCapChangeCallback: CValuesRef<*>?, pCallbackContext: CValuesRef<*>?): Int = memScoped { AuthzRegisterCapChangeNotification(phCapChangeSubscription?.getPointer(this), pfnCapChangeCallback?.getPointer(this), pCallbackContext?.getPointer(this)) }

fun AuthzUnregisterCapChangeNotification(hCapChangeSubscription: CPointer<*>?): Int = proc(procs, 31, "AUTHZ.dll", "AuthzUnregisterCapChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCapChangeSubscription))

fun AuthzUnregisterCapChangeNotification(hCapChangeSubscription: CValuesRef<*>?): Int = memScoped { AuthzUnregisterCapChangeNotification(hCapChangeSubscription?.getPointer(this)) }

fun AuthzFreeCentralAccessPolicyCache(): Int = proc(procs, 32, "AUTHZ.dll", "AuthzFreeCentralAccessPolicyCache").toCPointer<CFunction<() -> Int>>()!!()

fun SetEntriesInAclA(cCountOfExplicitEntries: UInt, pListOfExplicitEntries: CPointer<*>?, OldAcl: CPointer<*>?, NewAcl: CPointer<*>?): UInt = proc(procs, 33, "ADVAPI32.dll", "SetEntriesInAclA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cCountOfExplicitEntries.toInt(), address(pListOfExplicitEntries), address(OldAcl), address(NewAcl)).toUInt()

fun SetEntriesInAclA(cCountOfExplicitEntries: UInt, pListOfExplicitEntries: CValuesRef<*>?, OldAcl: CValuesRef<*>?, NewAcl: CValuesRef<*>?): UInt = memScoped { SetEntriesInAclA(cCountOfExplicitEntries, pListOfExplicitEntries?.getPointer(this), OldAcl?.getPointer(this), NewAcl?.getPointer(this)) }

fun SetEntriesInAclW(cCountOfExplicitEntries: UInt, pListOfExplicitEntries: CPointer<*>?, OldAcl: CPointer<*>?, NewAcl: CPointer<*>?): UInt = proc(procs, 34, "ADVAPI32.dll", "SetEntriesInAclW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cCountOfExplicitEntries.toInt(), address(pListOfExplicitEntries), address(OldAcl), address(NewAcl)).toUInt()

fun SetEntriesInAclW(cCountOfExplicitEntries: UInt, pListOfExplicitEntries: CValuesRef<*>?, OldAcl: CValuesRef<*>?, NewAcl: CValuesRef<*>?): UInt = memScoped { SetEntriesInAclW(cCountOfExplicitEntries, pListOfExplicitEntries?.getPointer(this), OldAcl?.getPointer(this), NewAcl?.getPointer(this)) }

fun GetExplicitEntriesFromAclA(pacl: CPointer<*>?, pcCountOfExplicitEntries: CPointer<*>?, pListOfExplicitEntries: CPointer<*>?): UInt = proc(procs, 35, "ADVAPI32.dll", "GetExplicitEntriesFromAclA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pacl), address(pcCountOfExplicitEntries), address(pListOfExplicitEntries)).toUInt()

fun GetExplicitEntriesFromAclA(pacl: CValuesRef<*>?, pcCountOfExplicitEntries: CValuesRef<*>?, pListOfExplicitEntries: CValuesRef<*>?): UInt = memScoped { GetExplicitEntriesFromAclA(pacl?.getPointer(this), pcCountOfExplicitEntries?.getPointer(this), pListOfExplicitEntries?.getPointer(this)) }

fun GetExplicitEntriesFromAclW(pacl: CPointer<*>?, pcCountOfExplicitEntries: CPointer<*>?, pListOfExplicitEntries: CPointer<*>?): UInt = proc(procs, 36, "ADVAPI32.dll", "GetExplicitEntriesFromAclW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pacl), address(pcCountOfExplicitEntries), address(pListOfExplicitEntries)).toUInt()

fun GetExplicitEntriesFromAclW(pacl: CValuesRef<*>?, pcCountOfExplicitEntries: CValuesRef<*>?, pListOfExplicitEntries: CValuesRef<*>?): UInt = memScoped { GetExplicitEntriesFromAclW(pacl?.getPointer(this), pcCountOfExplicitEntries?.getPointer(this), pListOfExplicitEntries?.getPointer(this)) }

fun GetEffectiveRightsFromAclA(pacl: CPointer<*>?, pTrustee: CPointer<*>?, pAccessRights: CPointer<*>?): UInt = proc(procs, 37, "ADVAPI32.dll", "GetEffectiveRightsFromAclA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pacl), address(pTrustee), address(pAccessRights)).toUInt()

fun GetEffectiveRightsFromAclA(pacl: CValuesRef<*>?, pTrustee: CValuesRef<*>?, pAccessRights: CValuesRef<*>?): UInt = memScoped { GetEffectiveRightsFromAclA(pacl?.getPointer(this), pTrustee?.getPointer(this), pAccessRights?.getPointer(this)) }

fun GetEffectiveRightsFromAclW(pacl: CPointer<*>?, pTrustee: CPointer<*>?, pAccessRights: CPointer<*>?): UInt = proc(procs, 38, "ADVAPI32.dll", "GetEffectiveRightsFromAclW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pacl), address(pTrustee), address(pAccessRights)).toUInt()

fun GetEffectiveRightsFromAclW(pacl: CValuesRef<*>?, pTrustee: CValuesRef<*>?, pAccessRights: CValuesRef<*>?): UInt = memScoped { GetEffectiveRightsFromAclW(pacl?.getPointer(this), pTrustee?.getPointer(this), pAccessRights?.getPointer(this)) }

fun GetAuditedPermissionsFromAclA(pacl: CPointer<*>?, pTrustee: CPointer<*>?, pSuccessfulAuditedRights: CPointer<*>?, pFailedAuditRights: CPointer<*>?): UInt = proc(procs, 39, "ADVAPI32.dll", "GetAuditedPermissionsFromAclA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pacl), address(pTrustee), address(pSuccessfulAuditedRights), address(pFailedAuditRights)).toUInt()

fun GetAuditedPermissionsFromAclA(pacl: CValuesRef<*>?, pTrustee: CValuesRef<*>?, pSuccessfulAuditedRights: CValuesRef<*>?, pFailedAuditRights: CValuesRef<*>?): UInt = memScoped { GetAuditedPermissionsFromAclA(pacl?.getPointer(this), pTrustee?.getPointer(this), pSuccessfulAuditedRights?.getPointer(this), pFailedAuditRights?.getPointer(this)) }

fun GetAuditedPermissionsFromAclW(pacl: CPointer<*>?, pTrustee: CPointer<*>?, pSuccessfulAuditedRights: CPointer<*>?, pFailedAuditRights: CPointer<*>?): UInt = proc(procs, 40, "ADVAPI32.dll", "GetAuditedPermissionsFromAclW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pacl), address(pTrustee), address(pSuccessfulAuditedRights), address(pFailedAuditRights)).toUInt()

fun GetAuditedPermissionsFromAclW(pacl: CValuesRef<*>?, pTrustee: CValuesRef<*>?, pSuccessfulAuditedRights: CValuesRef<*>?, pFailedAuditRights: CValuesRef<*>?): UInt = memScoped { GetAuditedPermissionsFromAclW(pacl?.getPointer(this), pTrustee?.getPointer(this), pSuccessfulAuditedRights?.getPointer(this), pFailedAuditRights?.getPointer(this)) }

fun GetNamedSecurityInfoA(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, ppsidOwner: CPointer<*>?, ppsidGroup: CPointer<*>?, ppDacl: CPointer<*>?, ppSacl: CPointer<*>?, ppSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 41, "ADVAPI32.dll", "GetNamedSecurityInfoA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(ppsidOwner), address(ppsidGroup), address(ppDacl), address(ppSacl), address(ppSecurityDescriptor)).toUInt()

fun GetNamedSecurityInfoA(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, ppsidOwner: CValuesRef<*>?, ppsidGroup: CValuesRef<*>?, ppDacl: CValuesRef<*>?, ppSacl: CValuesRef<*>?, ppSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { GetNamedSecurityInfoA(pObjectName?.getPointer(this), ObjectType, SecurityInfo, ppsidOwner?.getPointer(this), ppsidGroup?.getPointer(this), ppDacl?.getPointer(this), ppSacl?.getPointer(this), ppSecurityDescriptor?.getPointer(this)) }

fun GetNamedSecurityInfoW(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, ppsidOwner: CPointer<*>?, ppsidGroup: CPointer<*>?, ppDacl: CPointer<*>?, ppSacl: CPointer<*>?, ppSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 42, "ADVAPI32.dll", "GetNamedSecurityInfoW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(ppsidOwner), address(ppsidGroup), address(ppDacl), address(ppSacl), address(ppSecurityDescriptor)).toUInt()

fun GetNamedSecurityInfoW(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, ppsidOwner: CValuesRef<*>?, ppsidGroup: CValuesRef<*>?, ppDacl: CValuesRef<*>?, ppSacl: CValuesRef<*>?, ppSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { GetNamedSecurityInfoW(pObjectName?.getPointer(this), ObjectType, SecurityInfo, ppsidOwner?.getPointer(this), ppsidGroup?.getPointer(this), ppDacl?.getPointer(this), ppSacl?.getPointer(this), ppSecurityDescriptor?.getPointer(this)) }

fun GetSecurityInfo(handle: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, ppsidOwner: CPointer<*>?, ppsidGroup: CPointer<*>?, ppDacl: CPointer<*>?, ppSacl: CPointer<*>?, ppSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 43, "ADVAPI32.dll", "GetSecurityInfo").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(handle), ObjectType, SecurityInfo.toInt(), address(ppsidOwner), address(ppsidGroup), address(ppDacl), address(ppSacl), address(ppSecurityDescriptor)).toUInt()

fun GetSecurityInfo(handle: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, ppsidOwner: CValuesRef<*>?, ppsidGroup: CValuesRef<*>?, ppDacl: CValuesRef<*>?, ppSacl: CValuesRef<*>?, ppSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { GetSecurityInfo(handle?.getPointer(this), ObjectType, SecurityInfo, ppsidOwner?.getPointer(this), ppsidGroup?.getPointer(this), ppDacl?.getPointer(this), ppSacl?.getPointer(this), ppSecurityDescriptor?.getPointer(this)) }

fun SetNamedSecurityInfoA(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, psidOwner: CPointer<*>?, psidGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?): UInt = proc(procs, 44, "ADVAPI32.dll", "SetNamedSecurityInfoA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(psidOwner), address(psidGroup), address(pDacl), address(pSacl)).toUInt()

fun SetNamedSecurityInfoA(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, psidOwner: CValuesRef<*>?, psidGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?): UInt = memScoped { SetNamedSecurityInfoA(pObjectName?.getPointer(this), ObjectType, SecurityInfo, psidOwner?.getPointer(this), psidGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this)) }

fun SetNamedSecurityInfoW(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, psidOwner: CPointer<*>?, psidGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?): UInt = proc(procs, 45, "ADVAPI32.dll", "SetNamedSecurityInfoW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(psidOwner), address(psidGroup), address(pDacl), address(pSacl)).toUInt()

fun SetNamedSecurityInfoW(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, psidOwner: CValuesRef<*>?, psidGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?): UInt = memScoped { SetNamedSecurityInfoW(pObjectName?.getPointer(this), ObjectType, SecurityInfo, psidOwner?.getPointer(this), psidGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this)) }

fun SetSecurityInfo(handle: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, psidOwner: CPointer<*>?, psidGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?): UInt = proc(procs, 46, "ADVAPI32.dll", "SetSecurityInfo").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(handle), ObjectType, SecurityInfo.toInt(), address(psidOwner), address(psidGroup), address(pDacl), address(pSacl)).toUInt()

fun SetSecurityInfo(handle: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, psidOwner: CValuesRef<*>?, psidGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?): UInt = memScoped { SetSecurityInfo(handle?.getPointer(this), ObjectType, SecurityInfo, psidOwner?.getPointer(this), psidGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this)) }

fun GetInheritanceSourceA(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, Container: Int, pObjectClassGuids: CPointer<*>?, GuidCount: UInt, pAcl: CPointer<*>?, pfnArray: CPointer<*>?, pGenericMapping: CPointer<*>?, pInheritArray: CPointer<*>?): UInt = proc(procs, 47, "ADVAPI32.dll", "GetInheritanceSourceA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), Container, address(pObjectClassGuids), GuidCount.toInt(), address(pAcl), address(pfnArray), address(pGenericMapping), address(pInheritArray)).toUInt()

fun GetInheritanceSourceA(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, Container: Int, pObjectClassGuids: CValuesRef<*>?, GuidCount: UInt, pAcl: CValuesRef<*>?, pfnArray: CValuesRef<*>?, pGenericMapping: CValuesRef<*>?, pInheritArray: CValuesRef<*>?): UInt = memScoped { GetInheritanceSourceA(pObjectName?.getPointer(this), ObjectType, SecurityInfo, Container, pObjectClassGuids?.getPointer(this), GuidCount, pAcl?.getPointer(this), pfnArray?.getPointer(this), pGenericMapping?.getPointer(this), pInheritArray?.getPointer(this)) }

fun GetInheritanceSourceW(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, Container: Int, pObjectClassGuids: CPointer<*>?, GuidCount: UInt, pAcl: CPointer<*>?, pfnArray: CPointer<*>?, pGenericMapping: CPointer<*>?, pInheritArray: CPointer<*>?): UInt = proc(procs, 48, "ADVAPI32.dll", "GetInheritanceSourceW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), Container, address(pObjectClassGuids), GuidCount.toInt(), address(pAcl), address(pfnArray), address(pGenericMapping), address(pInheritArray)).toUInt()

fun GetInheritanceSourceW(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, Container: Int, pObjectClassGuids: CValuesRef<*>?, GuidCount: UInt, pAcl: CValuesRef<*>?, pfnArray: CValuesRef<*>?, pGenericMapping: CValuesRef<*>?, pInheritArray: CValuesRef<*>?): UInt = memScoped { GetInheritanceSourceW(pObjectName?.getPointer(this), ObjectType, SecurityInfo, Container, pObjectClassGuids?.getPointer(this), GuidCount, pAcl?.getPointer(this), pfnArray?.getPointer(this), pGenericMapping?.getPointer(this), pInheritArray?.getPointer(this)) }

fun FreeInheritedFromArray(pInheritArray: CPointer<*>?, AceCnt: UShort, pfnArray: CPointer<*>?): UInt = proc(procs, 49, "ADVAPI32.dll", "FreeInheritedFromArray").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pInheritArray), AceCnt.toInt(), address(pfnArray)).toUInt()

fun FreeInheritedFromArray(pInheritArray: CValuesRef<*>?, AceCnt: UShort, pfnArray: CValuesRef<*>?): UInt = memScoped { FreeInheritedFromArray(pInheritArray?.getPointer(this), AceCnt, pfnArray?.getPointer(this)) }

fun TreeResetNamedSecurityInfoA(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CPointer<*>?, pGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?, KeepExplicit: Int, fnProgress: CPointer<*>?, ProgressInvokeSetting: Int, Args: CPointer<*>?): UInt = proc(procs, 50, "ADVAPI32.dll", "TreeResetNamedSecurityInfoA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(pOwner), address(pGroup), address(pDacl), address(pSacl), KeepExplicit, address(fnProgress), ProgressInvokeSetting, address(Args)).toUInt()

fun TreeResetNamedSecurityInfoA(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CValuesRef<*>?, pGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?, KeepExplicit: Int, fnProgress: CValuesRef<*>?, ProgressInvokeSetting: Int, Args: CValuesRef<*>?): UInt = memScoped { TreeResetNamedSecurityInfoA(pObjectName?.getPointer(this), ObjectType, SecurityInfo, pOwner?.getPointer(this), pGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this), KeepExplicit, fnProgress?.getPointer(this), ProgressInvokeSetting, Args?.getPointer(this)) }

fun TreeResetNamedSecurityInfoW(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CPointer<*>?, pGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?, KeepExplicit: Int, fnProgress: CPointer<*>?, ProgressInvokeSetting: Int, Args: CPointer<*>?): UInt = proc(procs, 51, "ADVAPI32.dll", "TreeResetNamedSecurityInfoW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(pOwner), address(pGroup), address(pDacl), address(pSacl), KeepExplicit, address(fnProgress), ProgressInvokeSetting, address(Args)).toUInt()

fun TreeResetNamedSecurityInfoW(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CValuesRef<*>?, pGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?, KeepExplicit: Int, fnProgress: CValuesRef<*>?, ProgressInvokeSetting: Int, Args: CValuesRef<*>?): UInt = memScoped { TreeResetNamedSecurityInfoW(pObjectName?.getPointer(this), ObjectType, SecurityInfo, pOwner?.getPointer(this), pGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this), KeepExplicit, fnProgress?.getPointer(this), ProgressInvokeSetting, Args?.getPointer(this)) }

fun TreeSetNamedSecurityInfoA(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CPointer<*>?, pGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?, dwAction: UInt, fnProgress: CPointer<*>?, ProgressInvokeSetting: Int, Args: CPointer<*>?): UInt = proc(procs, 52, "ADVAPI32.dll", "TreeSetNamedSecurityInfoA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(pOwner), address(pGroup), address(pDacl), address(pSacl), dwAction.toInt(), address(fnProgress), ProgressInvokeSetting, address(Args)).toUInt()

fun TreeSetNamedSecurityInfoA(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CValuesRef<*>?, pGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?, dwAction: UInt, fnProgress: CValuesRef<*>?, ProgressInvokeSetting: Int, Args: CValuesRef<*>?): UInt = memScoped { TreeSetNamedSecurityInfoA(pObjectName?.getPointer(this), ObjectType, SecurityInfo, pOwner?.getPointer(this), pGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this), dwAction, fnProgress?.getPointer(this), ProgressInvokeSetting, Args?.getPointer(this)) }

fun TreeSetNamedSecurityInfoW(pObjectName: CPointer<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CPointer<*>?, pGroup: CPointer<*>?, pDacl: CPointer<*>?, pSacl: CPointer<*>?, dwAction: UInt, fnProgress: CPointer<*>?, ProgressInvokeSetting: Int, Args: CPointer<*>?): UInt = proc(procs, 53, "ADVAPI32.dll", "TreeSetNamedSecurityInfoW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pObjectName), ObjectType, SecurityInfo.toInt(), address(pOwner), address(pGroup), address(pDacl), address(pSacl), dwAction.toInt(), address(fnProgress), ProgressInvokeSetting, address(Args)).toUInt()

fun TreeSetNamedSecurityInfoW(pObjectName: CValuesRef<*>?, ObjectType: Int, SecurityInfo: UInt, pOwner: CValuesRef<*>?, pGroup: CValuesRef<*>?, pDacl: CValuesRef<*>?, pSacl: CValuesRef<*>?, dwAction: UInt, fnProgress: CValuesRef<*>?, ProgressInvokeSetting: Int, Args: CValuesRef<*>?): UInt = memScoped { TreeSetNamedSecurityInfoW(pObjectName?.getPointer(this), ObjectType, SecurityInfo, pOwner?.getPointer(this), pGroup?.getPointer(this), pDacl?.getPointer(this), pSacl?.getPointer(this), dwAction, fnProgress?.getPointer(this), ProgressInvokeSetting, Args?.getPointer(this)) }

fun BuildSecurityDescriptorA(pOwner: CPointer<*>?, pGroup: CPointer<*>?, cCountOfAccessEntries: UInt, pListOfAccessEntries: CPointer<*>?, cCountOfAuditEntries: UInt, pListOfAuditEntries: CPointer<*>?, pOldSD: CPointer<*>?, pSizeNewSD: CPointer<*>?, pNewSD: CPointer<*>?): UInt = proc(procs, 54, "ADVAPI32.dll", "BuildSecurityDescriptorA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pOwner), address(pGroup), cCountOfAccessEntries.toInt(), address(pListOfAccessEntries), cCountOfAuditEntries.toInt(), address(pListOfAuditEntries), address(pOldSD), address(pSizeNewSD), address(pNewSD)).toUInt()

fun BuildSecurityDescriptorA(pOwner: CValuesRef<*>?, pGroup: CValuesRef<*>?, cCountOfAccessEntries: UInt, pListOfAccessEntries: CValuesRef<*>?, cCountOfAuditEntries: UInt, pListOfAuditEntries: CValuesRef<*>?, pOldSD: CValuesRef<*>?, pSizeNewSD: CValuesRef<*>?, pNewSD: CValuesRef<*>?): UInt = memScoped { BuildSecurityDescriptorA(pOwner?.getPointer(this), pGroup?.getPointer(this), cCountOfAccessEntries, pListOfAccessEntries?.getPointer(this), cCountOfAuditEntries, pListOfAuditEntries?.getPointer(this), pOldSD?.getPointer(this), pSizeNewSD?.getPointer(this), pNewSD?.getPointer(this)) }

fun BuildSecurityDescriptorW(pOwner: CPointer<*>?, pGroup: CPointer<*>?, cCountOfAccessEntries: UInt, pListOfAccessEntries: CPointer<*>?, cCountOfAuditEntries: UInt, pListOfAuditEntries: CPointer<*>?, pOldSD: CPointer<*>?, pSizeNewSD: CPointer<*>?, pNewSD: CPointer<*>?): UInt = proc(procs, 55, "ADVAPI32.dll", "BuildSecurityDescriptorW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pOwner), address(pGroup), cCountOfAccessEntries.toInt(), address(pListOfAccessEntries), cCountOfAuditEntries.toInt(), address(pListOfAuditEntries), address(pOldSD), address(pSizeNewSD), address(pNewSD)).toUInt()

fun BuildSecurityDescriptorW(pOwner: CValuesRef<*>?, pGroup: CValuesRef<*>?, cCountOfAccessEntries: UInt, pListOfAccessEntries: CValuesRef<*>?, cCountOfAuditEntries: UInt, pListOfAuditEntries: CValuesRef<*>?, pOldSD: CValuesRef<*>?, pSizeNewSD: CValuesRef<*>?, pNewSD: CValuesRef<*>?): UInt = memScoped { BuildSecurityDescriptorW(pOwner?.getPointer(this), pGroup?.getPointer(this), cCountOfAccessEntries, pListOfAccessEntries?.getPointer(this), cCountOfAuditEntries, pListOfAuditEntries?.getPointer(this), pOldSD?.getPointer(this), pSizeNewSD?.getPointer(this), pNewSD?.getPointer(this)) }

fun LookupSecurityDescriptorPartsA(ppOwner: CPointer<*>?, ppGroup: CPointer<*>?, pcCountOfAccessEntries: CPointer<*>?, ppListOfAccessEntries: CPointer<*>?, pcCountOfAuditEntries: CPointer<*>?, ppListOfAuditEntries: CPointer<*>?, pSD: CPointer<*>?): UInt = proc(procs, 56, "ADVAPI32.dll", "LookupSecurityDescriptorPartsA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ppOwner), address(ppGroup), address(pcCountOfAccessEntries), address(ppListOfAccessEntries), address(pcCountOfAuditEntries), address(ppListOfAuditEntries), address(pSD)).toUInt()

fun LookupSecurityDescriptorPartsA(ppOwner: CValuesRef<*>?, ppGroup: CValuesRef<*>?, pcCountOfAccessEntries: CValuesRef<*>?, ppListOfAccessEntries: CValuesRef<*>?, pcCountOfAuditEntries: CValuesRef<*>?, ppListOfAuditEntries: CValuesRef<*>?, pSD: CValuesRef<*>?): UInt = memScoped { LookupSecurityDescriptorPartsA(ppOwner?.getPointer(this), ppGroup?.getPointer(this), pcCountOfAccessEntries?.getPointer(this), ppListOfAccessEntries?.getPointer(this), pcCountOfAuditEntries?.getPointer(this), ppListOfAuditEntries?.getPointer(this), pSD?.getPointer(this)) }

fun LookupSecurityDescriptorPartsW(ppOwner: CPointer<*>?, ppGroup: CPointer<*>?, pcCountOfAccessEntries: CPointer<*>?, ppListOfAccessEntries: CPointer<*>?, pcCountOfAuditEntries: CPointer<*>?, ppListOfAuditEntries: CPointer<*>?, pSD: CPointer<*>?): UInt = proc(procs, 57, "ADVAPI32.dll", "LookupSecurityDescriptorPartsW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(ppOwner), address(ppGroup), address(pcCountOfAccessEntries), address(ppListOfAccessEntries), address(pcCountOfAuditEntries), address(ppListOfAuditEntries), address(pSD)).toUInt()

fun LookupSecurityDescriptorPartsW(ppOwner: CValuesRef<*>?, ppGroup: CValuesRef<*>?, pcCountOfAccessEntries: CValuesRef<*>?, ppListOfAccessEntries: CValuesRef<*>?, pcCountOfAuditEntries: CValuesRef<*>?, ppListOfAuditEntries: CValuesRef<*>?, pSD: CValuesRef<*>?): UInt = memScoped { LookupSecurityDescriptorPartsW(ppOwner?.getPointer(this), ppGroup?.getPointer(this), pcCountOfAccessEntries?.getPointer(this), ppListOfAccessEntries?.getPointer(this), pcCountOfAuditEntries?.getPointer(this), ppListOfAuditEntries?.getPointer(this), pSD?.getPointer(this)) }

fun BuildExplicitAccessWithNameA(pExplicitAccess: CPointer<*>?, pTrusteeName: CPointer<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = proc(procs, 58, "ADVAPI32.dll", "BuildExplicitAccessWithNameA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Unit>>()!!(address(pExplicitAccess), address(pTrusteeName), AccessPermissions.toInt(), AccessMode, Inheritance.toInt())

fun BuildExplicitAccessWithNameA(pExplicitAccess: CValuesRef<*>?, pTrusteeName: CValuesRef<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = memScoped { BuildExplicitAccessWithNameA(pExplicitAccess?.getPointer(this), pTrusteeName?.getPointer(this), AccessPermissions, AccessMode, Inheritance) }

fun BuildExplicitAccessWithNameW(pExplicitAccess: CPointer<*>?, pTrusteeName: CPointer<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = proc(procs, 59, "ADVAPI32.dll", "BuildExplicitAccessWithNameW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Unit>>()!!(address(pExplicitAccess), address(pTrusteeName), AccessPermissions.toInt(), AccessMode, Inheritance.toInt())

fun BuildExplicitAccessWithNameW(pExplicitAccess: CValuesRef<*>?, pTrusteeName: CValuesRef<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = memScoped { BuildExplicitAccessWithNameW(pExplicitAccess?.getPointer(this), pTrusteeName?.getPointer(this), AccessPermissions, AccessMode, Inheritance) }

fun BuildImpersonateExplicitAccessWithNameA(pExplicitAccess: CPointer<*>?, pTrusteeName: CPointer<*>?, pTrustee: CPointer<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = proc(procs, 60, "ADVAPI32.dll", "BuildImpersonateExplicitAccessWithNameA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Unit>>()!!(address(pExplicitAccess), address(pTrusteeName), address(pTrustee), AccessPermissions.toInt(), AccessMode, Inheritance.toInt())

fun BuildImpersonateExplicitAccessWithNameA(pExplicitAccess: CValuesRef<*>?, pTrusteeName: CValuesRef<*>?, pTrustee: CValuesRef<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = memScoped { BuildImpersonateExplicitAccessWithNameA(pExplicitAccess?.getPointer(this), pTrusteeName?.getPointer(this), pTrustee?.getPointer(this), AccessPermissions, AccessMode, Inheritance) }

fun BuildImpersonateExplicitAccessWithNameW(pExplicitAccess: CPointer<*>?, pTrusteeName: CPointer<*>?, pTrustee: CPointer<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = proc(procs, 61, "ADVAPI32.dll", "BuildImpersonateExplicitAccessWithNameW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Unit>>()!!(address(pExplicitAccess), address(pTrusteeName), address(pTrustee), AccessPermissions.toInt(), AccessMode, Inheritance.toInt())

fun BuildImpersonateExplicitAccessWithNameW(pExplicitAccess: CValuesRef<*>?, pTrusteeName: CValuesRef<*>?, pTrustee: CValuesRef<*>?, AccessPermissions: UInt, AccessMode: Int, Inheritance: UInt): Unit = memScoped { BuildImpersonateExplicitAccessWithNameW(pExplicitAccess?.getPointer(this), pTrusteeName?.getPointer(this), pTrustee?.getPointer(this), AccessPermissions, AccessMode, Inheritance) }

fun BuildTrusteeWithNameA(pTrustee: CPointer<*>?, pName: CPointer<*>?): Unit = proc(procs, 62, "ADVAPI32.dll", "BuildTrusteeWithNameA").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pTrustee), address(pName))

fun BuildTrusteeWithNameA(pTrustee: CValuesRef<*>?, pName: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithNameA(pTrustee?.getPointer(this), pName?.getPointer(this)) }

fun BuildTrusteeWithNameW(pTrustee: CPointer<*>?, pName: CPointer<*>?): Unit = proc(procs, 63, "ADVAPI32.dll", "BuildTrusteeWithNameW").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pTrustee), address(pName))

fun BuildTrusteeWithNameW(pTrustee: CValuesRef<*>?, pName: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithNameW(pTrustee?.getPointer(this), pName?.getPointer(this)) }

fun BuildImpersonateTrusteeA(pTrustee: CPointer<*>?, pImpersonateTrustee: CPointer<*>?): Unit = proc(procs, 64, "ADVAPI32.dll", "BuildImpersonateTrusteeA").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pTrustee), address(pImpersonateTrustee))

fun BuildImpersonateTrusteeA(pTrustee: CValuesRef<*>?, pImpersonateTrustee: CValuesRef<*>?): Unit = memScoped { BuildImpersonateTrusteeA(pTrustee?.getPointer(this), pImpersonateTrustee?.getPointer(this)) }

fun BuildImpersonateTrusteeW(pTrustee: CPointer<*>?, pImpersonateTrustee: CPointer<*>?): Unit = proc(procs, 65, "ADVAPI32.dll", "BuildImpersonateTrusteeW").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pTrustee), address(pImpersonateTrustee))

fun BuildImpersonateTrusteeW(pTrustee: CValuesRef<*>?, pImpersonateTrustee: CValuesRef<*>?): Unit = memScoped { BuildImpersonateTrusteeW(pTrustee?.getPointer(this), pImpersonateTrustee?.getPointer(this)) }

fun BuildTrusteeWithSidA(pTrustee: CPointer<*>?, pSid: CPointer<*>?): Unit = proc(procs, 66, "ADVAPI32.dll", "BuildTrusteeWithSidA").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pTrustee), address(pSid))

fun BuildTrusteeWithSidA(pTrustee: CValuesRef<*>?, pSid: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithSidA(pTrustee?.getPointer(this), pSid?.getPointer(this)) }

fun BuildTrusteeWithSidW(pTrustee: CPointer<*>?, pSid: CPointer<*>?): Unit = proc(procs, 67, "ADVAPI32.dll", "BuildTrusteeWithSidW").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pTrustee), address(pSid))

fun BuildTrusteeWithSidW(pTrustee: CValuesRef<*>?, pSid: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithSidW(pTrustee?.getPointer(this), pSid?.getPointer(this)) }

fun BuildTrusteeWithObjectsAndSidA(pTrustee: CPointer<*>?, pObjSid: CPointer<*>?, pObjectGuid: CPointer<*>?, pInheritedObjectGuid: CPointer<*>?, pSid: CPointer<*>?): Unit = proc(procs, 68, "ADVAPI32.dll", "BuildTrusteeWithObjectsAndSidA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(pTrustee), address(pObjSid), address(pObjectGuid), address(pInheritedObjectGuid), address(pSid))

fun BuildTrusteeWithObjectsAndSidA(pTrustee: CValuesRef<*>?, pObjSid: CValuesRef<*>?, pObjectGuid: CValuesRef<*>?, pInheritedObjectGuid: CValuesRef<*>?, pSid: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithObjectsAndSidA(pTrustee?.getPointer(this), pObjSid?.getPointer(this), pObjectGuid?.getPointer(this), pInheritedObjectGuid?.getPointer(this), pSid?.getPointer(this)) }

fun BuildTrusteeWithObjectsAndSidW(pTrustee: CPointer<*>?, pObjSid: CPointer<*>?, pObjectGuid: CPointer<*>?, pInheritedObjectGuid: CPointer<*>?, pSid: CPointer<*>?): Unit = proc(procs, 69, "ADVAPI32.dll", "BuildTrusteeWithObjectsAndSidW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(pTrustee), address(pObjSid), address(pObjectGuid), address(pInheritedObjectGuid), address(pSid))

fun BuildTrusteeWithObjectsAndSidW(pTrustee: CValuesRef<*>?, pObjSid: CValuesRef<*>?, pObjectGuid: CValuesRef<*>?, pInheritedObjectGuid: CValuesRef<*>?, pSid: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithObjectsAndSidW(pTrustee?.getPointer(this), pObjSid?.getPointer(this), pObjectGuid?.getPointer(this), pInheritedObjectGuid?.getPointer(this), pSid?.getPointer(this)) }

fun BuildTrusteeWithObjectsAndNameA(pTrustee: CPointer<*>?, pObjName: CPointer<*>?, ObjectType: Int, ObjectTypeName: CPointer<*>?, InheritedObjectTypeName: CPointer<*>?, Name: CPointer<*>?): Unit = proc(procs, 70, "ADVAPI32.dll", "BuildTrusteeWithObjectsAndNameA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Unit>>()!!(address(pTrustee), address(pObjName), ObjectType, address(ObjectTypeName), address(InheritedObjectTypeName), address(Name))

fun BuildTrusteeWithObjectsAndNameA(pTrustee: CValuesRef<*>?, pObjName: CValuesRef<*>?, ObjectType: Int, ObjectTypeName: CValuesRef<*>?, InheritedObjectTypeName: CValuesRef<*>?, Name: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithObjectsAndNameA(pTrustee?.getPointer(this), pObjName?.getPointer(this), ObjectType, ObjectTypeName?.getPointer(this), InheritedObjectTypeName?.getPointer(this), Name?.getPointer(this)) }

fun BuildTrusteeWithObjectsAndNameW(pTrustee: CPointer<*>?, pObjName: CPointer<*>?, ObjectType: Int, ObjectTypeName: CPointer<*>?, InheritedObjectTypeName: CPointer<*>?, Name: CPointer<*>?): Unit = proc(procs, 71, "ADVAPI32.dll", "BuildTrusteeWithObjectsAndNameW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Unit>>()!!(address(pTrustee), address(pObjName), ObjectType, address(ObjectTypeName), address(InheritedObjectTypeName), address(Name))

fun BuildTrusteeWithObjectsAndNameW(pTrustee: CValuesRef<*>?, pObjName: CValuesRef<*>?, ObjectType: Int, ObjectTypeName: CValuesRef<*>?, InheritedObjectTypeName: CValuesRef<*>?, Name: CValuesRef<*>?): Unit = memScoped { BuildTrusteeWithObjectsAndNameW(pTrustee?.getPointer(this), pObjName?.getPointer(this), ObjectType, ObjectTypeName?.getPointer(this), InheritedObjectTypeName?.getPointer(this), Name?.getPointer(this)) }

fun GetTrusteeNameA(pTrustee: CPointer<*>?): COpaquePointer? = proc(procs, 72, "ADVAPI32.dll", "GetTrusteeNameA").toCPointer<CFunction<(Long) -> Long>>()!!(address(pTrustee)).toCPointer<COpaque>()

fun GetTrusteeNameA(pTrustee: CValuesRef<*>?): COpaquePointer? = memScoped { GetTrusteeNameA(pTrustee?.getPointer(this)) }

fun GetTrusteeNameW(pTrustee: CPointer<*>?): COpaquePointer? = proc(procs, 73, "ADVAPI32.dll", "GetTrusteeNameW").toCPointer<CFunction<(Long) -> Long>>()!!(address(pTrustee)).toCPointer<COpaque>()

fun GetTrusteeNameW(pTrustee: CValuesRef<*>?): COpaquePointer? = memScoped { GetTrusteeNameW(pTrustee?.getPointer(this)) }

fun GetTrusteeTypeA(pTrustee: CPointer<*>?): Int = proc(procs, 74, "ADVAPI32.dll", "GetTrusteeTypeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTrustee))

fun GetTrusteeTypeA(pTrustee: CValuesRef<*>?): Int = memScoped { GetTrusteeTypeA(pTrustee?.getPointer(this)) }

fun GetTrusteeTypeW(pTrustee: CPointer<*>?): Int = proc(procs, 75, "ADVAPI32.dll", "GetTrusteeTypeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTrustee))

fun GetTrusteeTypeW(pTrustee: CValuesRef<*>?): Int = memScoped { GetTrusteeTypeW(pTrustee?.getPointer(this)) }

fun GetTrusteeFormA(pTrustee: CPointer<*>?): Int = proc(procs, 76, "ADVAPI32.dll", "GetTrusteeFormA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTrustee))

fun GetTrusteeFormA(pTrustee: CValuesRef<*>?): Int = memScoped { GetTrusteeFormA(pTrustee?.getPointer(this)) }

fun GetTrusteeFormW(pTrustee: CPointer<*>?): Int = proc(procs, 77, "ADVAPI32.dll", "GetTrusteeFormW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTrustee))

fun GetTrusteeFormW(pTrustee: CValuesRef<*>?): Int = memScoped { GetTrusteeFormW(pTrustee?.getPointer(this)) }

fun GetMultipleTrusteeOperationA(pTrustee: CPointer<*>?): Int = proc(procs, 78, "ADVAPI32.dll", "GetMultipleTrusteeOperationA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTrustee))

fun GetMultipleTrusteeOperationA(pTrustee: CValuesRef<*>?): Int = memScoped { GetMultipleTrusteeOperationA(pTrustee?.getPointer(this)) }

fun GetMultipleTrusteeOperationW(pTrustee: CPointer<*>?): Int = proc(procs, 79, "ADVAPI32.dll", "GetMultipleTrusteeOperationW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pTrustee))

fun GetMultipleTrusteeOperationW(pTrustee: CValuesRef<*>?): Int = memScoped { GetMultipleTrusteeOperationW(pTrustee?.getPointer(this)) }

fun GetMultipleTrusteeA(pTrustee: CPointer<*>?): COpaquePointer? = proc(procs, 80, "ADVAPI32.dll", "GetMultipleTrusteeA").toCPointer<CFunction<(Long) -> Long>>()!!(address(pTrustee)).toCPointer<COpaque>()

fun GetMultipleTrusteeA(pTrustee: CValuesRef<*>?): COpaquePointer? = memScoped { GetMultipleTrusteeA(pTrustee?.getPointer(this)) }

fun GetMultipleTrusteeW(pTrustee: CPointer<*>?): COpaquePointer? = proc(procs, 81, "ADVAPI32.dll", "GetMultipleTrusteeW").toCPointer<CFunction<(Long) -> Long>>()!!(address(pTrustee)).toCPointer<COpaque>()

fun GetMultipleTrusteeW(pTrustee: CValuesRef<*>?): COpaquePointer? = memScoped { GetMultipleTrusteeW(pTrustee?.getPointer(this)) }

fun ConvertSidToStringSidA(Sid: CPointer<*>?, StringSid: CPointer<*>?): Int = proc(procs, 82, "ADVAPI32.dll", "ConvertSidToStringSidA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Sid), address(StringSid))

fun ConvertSidToStringSidA(Sid: CValuesRef<*>?, StringSid: CValuesRef<*>?): Int = memScoped { ConvertSidToStringSidA(Sid?.getPointer(this), StringSid?.getPointer(this)) }

fun ConvertSidToStringSidW(Sid: CPointer<*>?, StringSid: CPointer<*>?): Int = proc(procs, 83, "ADVAPI32.dll", "ConvertSidToStringSidW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Sid), address(StringSid))

fun ConvertSidToStringSidW(Sid: CValuesRef<*>?, StringSid: CValuesRef<*>?): Int = memScoped { ConvertSidToStringSidW(Sid?.getPointer(this), StringSid?.getPointer(this)) }

fun ConvertStringSidToSidA(StringSid: CPointer<*>?, Sid: CPointer<*>?): Int = proc(procs, 84, "ADVAPI32.dll", "ConvertStringSidToSidA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(StringSid), address(Sid))

fun ConvertStringSidToSidA(StringSid: CValuesRef<*>?, Sid: CValuesRef<*>?): Int = memScoped { ConvertStringSidToSidA(StringSid?.getPointer(this), Sid?.getPointer(this)) }

fun ConvertStringSidToSidW(StringSid: CPointer<*>?, Sid: CPointer<*>?): Int = proc(procs, 85, "ADVAPI32.dll", "ConvertStringSidToSidW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(StringSid), address(Sid))

fun ConvertStringSidToSidW(StringSid: CValuesRef<*>?, Sid: CValuesRef<*>?): Int = memScoped { ConvertStringSidToSidW(StringSid?.getPointer(this), Sid?.getPointer(this)) }

fun ConvertStringSecurityDescriptorToSecurityDescriptorA(StringSecurityDescriptor: CPointer<*>?, StringSDRevision: UInt, SecurityDescriptor: CPointer<*>?, SecurityDescriptorSize: CPointer<*>?): Int = proc(procs, 86, "ADVAPI32.dll", "ConvertStringSecurityDescriptorToSecurityDescriptorA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(StringSecurityDescriptor), StringSDRevision.toInt(), address(SecurityDescriptor), address(SecurityDescriptorSize))

fun ConvertStringSecurityDescriptorToSecurityDescriptorA(StringSecurityDescriptor: CValuesRef<*>?, StringSDRevision: UInt, SecurityDescriptor: CValuesRef<*>?, SecurityDescriptorSize: CValuesRef<*>?): Int = memScoped { ConvertStringSecurityDescriptorToSecurityDescriptorA(StringSecurityDescriptor?.getPointer(this), StringSDRevision, SecurityDescriptor?.getPointer(this), SecurityDescriptorSize?.getPointer(this)) }

fun ConvertStringSecurityDescriptorToSecurityDescriptorW(StringSecurityDescriptor: CPointer<*>?, StringSDRevision: UInt, SecurityDescriptor: CPointer<*>?, SecurityDescriptorSize: CPointer<*>?): Int = proc(procs, 87, "ADVAPI32.dll", "ConvertStringSecurityDescriptorToSecurityDescriptorW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(StringSecurityDescriptor), StringSDRevision.toInt(), address(SecurityDescriptor), address(SecurityDescriptorSize))

fun ConvertStringSecurityDescriptorToSecurityDescriptorW(StringSecurityDescriptor: CValuesRef<*>?, StringSDRevision: UInt, SecurityDescriptor: CValuesRef<*>?, SecurityDescriptorSize: CValuesRef<*>?): Int = memScoped { ConvertStringSecurityDescriptorToSecurityDescriptorW(StringSecurityDescriptor?.getPointer(this), StringSDRevision, SecurityDescriptor?.getPointer(this), SecurityDescriptorSize?.getPointer(this)) }

fun ConvertSecurityDescriptorToStringSecurityDescriptorA(SecurityDescriptor: CPointer<*>?, RequestedStringSDRevision: UInt, SecurityInformation: UInt, StringSecurityDescriptor: CPointer<*>?, StringSecurityDescriptorLen: CPointer<*>?): Int = proc(procs, 88, "ADVAPI32.dll", "ConvertSecurityDescriptorToStringSecurityDescriptorA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(SecurityDescriptor), RequestedStringSDRevision.toInt(), SecurityInformation.toInt(), address(StringSecurityDescriptor), address(StringSecurityDescriptorLen))

fun ConvertSecurityDescriptorToStringSecurityDescriptorA(SecurityDescriptor: CValuesRef<*>?, RequestedStringSDRevision: UInt, SecurityInformation: UInt, StringSecurityDescriptor: CValuesRef<*>?, StringSecurityDescriptorLen: CValuesRef<*>?): Int = memScoped { ConvertSecurityDescriptorToStringSecurityDescriptorA(SecurityDescriptor?.getPointer(this), RequestedStringSDRevision, SecurityInformation, StringSecurityDescriptor?.getPointer(this), StringSecurityDescriptorLen?.getPointer(this)) }

fun ConvertSecurityDescriptorToStringSecurityDescriptorW(SecurityDescriptor: CPointer<*>?, RequestedStringSDRevision: UInt, SecurityInformation: UInt, StringSecurityDescriptor: CPointer<*>?, StringSecurityDescriptorLen: CPointer<*>?): Int = proc(procs, 89, "ADVAPI32.dll", "ConvertSecurityDescriptorToStringSecurityDescriptorW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(SecurityDescriptor), RequestedStringSDRevision.toInt(), SecurityInformation.toInt(), address(StringSecurityDescriptor), address(StringSecurityDescriptorLen))

fun ConvertSecurityDescriptorToStringSecurityDescriptorW(SecurityDescriptor: CValuesRef<*>?, RequestedStringSDRevision: UInt, SecurityInformation: UInt, StringSecurityDescriptor: CValuesRef<*>?, StringSecurityDescriptorLen: CValuesRef<*>?): Int = memScoped { ConvertSecurityDescriptorToStringSecurityDescriptorW(SecurityDescriptor?.getPointer(this), RequestedStringSDRevision, SecurityInformation, StringSecurityDescriptor?.getPointer(this), StringSecurityDescriptorLen?.getPointer(this)) }

val AzAuthorizationStore: CValue<GUID> get() = guidOf(0xb2bcff59u, 0xa757u, 0x4b0bu, 0xa1bcea69981da69euL)

val AzBizRuleContext: CValue<GUID> get() = guidOf(0x5c2dc96fu, 0x8d51u, 0x434bu, 0xb33c379bccae77c3uL)

val AzPrincipalLocator: CValue<GUID> get() = guidOf(0x483afb5du, 0x70dfu, 0x4e16u, 0xabdca1de4d015a3euL)

class EXPLICIT_ACCESS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var grfAccessPermissions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var grfAccessMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var grfInheritance: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Trustee: TRUSTEE_A get() = memberAt(16L)
}

class EXPLICIT_ACCESS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var grfAccessPermissions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var grfAccessMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var grfInheritance: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Trustee: TRUSTEE_W get() = memberAt(16L)
}

class FN_OBJECT_MGR_FUNCTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Placeholder: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

private fun abiIAzApplication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzApplication_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzApplication_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_22(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_23(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 41).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 44).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 47).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 48).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_50(self: COpaquePointer?, a0: ULong, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplication_51(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 51).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_52(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 52).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_53(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 53).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 54).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIAzApplication_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_56(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 56).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_57(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 57).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_58(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIAzApplication_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_62(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 62).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_63(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 63).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 64).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 66).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplication_67(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 67).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IAzApplication(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzApplication_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIAzApplication_8(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzApplication_9(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzApplication_10(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_ApplicationData(pbstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzApplication_11(ptr, pbstrApplicationData))
    fun get_ApplicationData(pbstrApplicationData: CValuesRef<*>?): Int = memScoped { get_ApplicationData(pbstrApplicationData?.getPointer(this)) }
    fun put_ApplicationData(bstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzApplication_12(ptr, bstrApplicationData))
    fun put_ApplicationData(bstrApplicationData: CValuesRef<*>?): Int = memScoped { put_ApplicationData(bstrApplicationData?.getPointer(this)) }
    fun get_AuthzInterfaceClsid(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_13(ptr, pbstrProp))
    fun get_AuthzInterfaceClsid(pbstrProp: CValuesRef<*>?): Int = memScoped { get_AuthzInterfaceClsid(pbstrProp?.getPointer(this)) }
    fun put_AuthzInterfaceClsid(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_14(ptr, bstrProp))
    fun put_AuthzInterfaceClsid(bstrProp: CValuesRef<*>?): Int = memScoped { put_AuthzInterfaceClsid(bstrProp?.getPointer(this)) }
    fun get_Version(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_15(ptr, pbstrProp))
    fun get_Version(pbstrProp: CValuesRef<*>?): Int = memScoped { get_Version(pbstrProp?.getPointer(this)) }
    fun put_Version(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_16(ptr, bstrProp))
    fun put_Version(bstrProp: CValuesRef<*>?): Int = memScoped { put_Version(bstrProp?.getPointer(this)) }
    fun get_GenerateAudits(pbProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_17(ptr, pbProp))
    fun get_GenerateAudits(pbProp: CValuesRef<*>?): Int = memScoped { get_GenerateAudits(pbProp?.getPointer(this)) }
    fun put_GenerateAudits(bProp: Int): Int = checkHresult(abiIAzApplication_18(ptr, bProp))
    fun get_ApplyStoreSacl(pbProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_19(ptr, pbProp))
    fun get_ApplyStoreSacl(pbProp: CValuesRef<*>?): Int = memScoped { get_ApplyStoreSacl(pbProp?.getPointer(this)) }
    fun put_ApplyStoreSacl(bProp: Int): Int = checkHresult(abiIAzApplication_20(ptr, bProp))
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_21(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplication_22(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_23(ptr, lPropId, varProp, varReserved))
    fun get_PolicyAdministrators(pvarAdmins: CPointer<*>?): Int = checkHresult(abiIAzApplication_24(ptr, pvarAdmins))
    fun get_PolicyAdministrators(pvarAdmins: CValuesRef<*>?): Int = memScoped { get_PolicyAdministrators(pvarAdmins?.getPointer(this)) }
    fun get_PolicyReaders(pvarReaders: CPointer<*>?): Int = checkHresult(abiIAzApplication_25(ptr, pvarReaders))
    fun get_PolicyReaders(pvarReaders: CValuesRef<*>?): Int = memScoped { get_PolicyReaders(pvarReaders?.getPointer(this)) }
    fun AddPolicyAdministrator(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_26(ptr, bstrAdmin, varReserved))
    fun AddPolicyAdministrator(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyAdministrator(bstrAdmin?.getPointer(this), varReserved) }
    fun DeletePolicyAdministrator(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_27(ptr, bstrAdmin, varReserved))
    fun DeletePolicyAdministrator(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyAdministrator(bstrAdmin?.getPointer(this), varReserved) }
    fun AddPolicyReader(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_28(ptr, bstrReader, varReserved))
    fun AddPolicyReader(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyReader(bstrReader?.getPointer(this), varReserved) }
    fun DeletePolicyReader(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_29(ptr, bstrReader, varReserved))
    fun DeletePolicyReader(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyReader(bstrReader?.getPointer(this), varReserved) }
    fun get_Scopes(ppScopeCollection: CPointer<*>?): Int = checkHresult(abiIAzApplication_30(ptr, ppScopeCollection))
    fun get_Scopes(ppScopeCollection: CValuesRef<*>?): Int = memScoped { get_Scopes(ppScopeCollection?.getPointer(this)) }
    fun OpenScope(bstrScopeName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppScope: CPointer<*>?): Int = checkHresult(abiIAzApplication_31(ptr, bstrScopeName, varReserved, ppScope))
    fun OpenScope(bstrScopeName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppScope: CValuesRef<*>?): Int = memScoped { OpenScope(bstrScopeName?.getPointer(this), varReserved, ppScope?.getPointer(this)) }
    fun CreateScope(bstrScopeName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppScope: CPointer<*>?): Int = checkHresult(abiIAzApplication_32(ptr, bstrScopeName, varReserved, ppScope))
    fun CreateScope(bstrScopeName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppScope: CValuesRef<*>?): Int = memScoped { CreateScope(bstrScopeName?.getPointer(this), varReserved, ppScope?.getPointer(this)) }
    fun DeleteScope(bstrScopeName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_33(ptr, bstrScopeName, varReserved))
    fun DeleteScope(bstrScopeName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteScope(bstrScopeName?.getPointer(this), varReserved) }
    fun get_Operations(ppOperationCollection: CPointer<*>?): Int = checkHresult(abiIAzApplication_34(ptr, ppOperationCollection))
    fun get_Operations(ppOperationCollection: CValuesRef<*>?): Int = memScoped { get_Operations(ppOperationCollection?.getPointer(this)) }
    fun OpenOperation(bstrOperationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppOperation: CPointer<*>?): Int = checkHresult(abiIAzApplication_35(ptr, bstrOperationName, varReserved, ppOperation))
    fun OpenOperation(bstrOperationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppOperation: CValuesRef<*>?): Int = memScoped { OpenOperation(bstrOperationName?.getPointer(this), varReserved, ppOperation?.getPointer(this)) }
    fun CreateOperation(bstrOperationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppOperation: CPointer<*>?): Int = checkHresult(abiIAzApplication_36(ptr, bstrOperationName, varReserved, ppOperation))
    fun CreateOperation(bstrOperationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppOperation: CValuesRef<*>?): Int = memScoped { CreateOperation(bstrOperationName?.getPointer(this), varReserved, ppOperation?.getPointer(this)) }
    fun DeleteOperation(bstrOperationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_37(ptr, bstrOperationName, varReserved))
    fun DeleteOperation(bstrOperationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteOperation(bstrOperationName?.getPointer(this), varReserved) }
    fun get_Tasks(ppTaskCollection: CPointer<*>?): Int = checkHresult(abiIAzApplication_38(ptr, ppTaskCollection))
    fun get_Tasks(ppTaskCollection: CValuesRef<*>?): Int = memScoped { get_Tasks(ppTaskCollection?.getPointer(this)) }
    fun OpenTask(bstrTaskName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CPointer<*>?): Int = checkHresult(abiIAzApplication_39(ptr, bstrTaskName, varReserved, ppTask))
    fun OpenTask(bstrTaskName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CValuesRef<*>?): Int = memScoped { OpenTask(bstrTaskName?.getPointer(this), varReserved, ppTask?.getPointer(this)) }
    fun CreateTask(bstrTaskName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CPointer<*>?): Int = checkHresult(abiIAzApplication_40(ptr, bstrTaskName, varReserved, ppTask))
    fun CreateTask(bstrTaskName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CValuesRef<*>?): Int = memScoped { CreateTask(bstrTaskName?.getPointer(this), varReserved, ppTask?.getPointer(this)) }
    fun DeleteTask(bstrTaskName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_41(ptr, bstrTaskName, varReserved))
    fun DeleteTask(bstrTaskName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteTask(bstrTaskName?.getPointer(this), varReserved) }
    fun get_ApplicationGroups(ppGroupCollection: CPointer<*>?): Int = checkHresult(abiIAzApplication_42(ptr, ppGroupCollection))
    fun get_ApplicationGroups(ppGroupCollection: CValuesRef<*>?): Int = memScoped { get_ApplicationGroups(ppGroupCollection?.getPointer(this)) }
    fun OpenApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CPointer<*>?): Int = checkHresult(abiIAzApplication_43(ptr, bstrGroupName, varReserved, ppGroup))
    fun OpenApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CValuesRef<*>?): Int = memScoped { OpenApplicationGroup(bstrGroupName?.getPointer(this), varReserved, ppGroup?.getPointer(this)) }
    fun CreateApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CPointer<*>?): Int = checkHresult(abiIAzApplication_44(ptr, bstrGroupName, varReserved, ppGroup))
    fun CreateApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CValuesRef<*>?): Int = memScoped { CreateApplicationGroup(bstrGroupName?.getPointer(this), varReserved, ppGroup?.getPointer(this)) }
    fun DeleteApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_45(ptr, bstrGroupName, varReserved))
    fun DeleteApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteApplicationGroup(bstrGroupName?.getPointer(this), varReserved) }
    fun get_Roles(ppRoleCollection: CPointer<*>?): Int = checkHresult(abiIAzApplication_46(ptr, ppRoleCollection))
    fun get_Roles(ppRoleCollection: CValuesRef<*>?): Int = memScoped { get_Roles(ppRoleCollection?.getPointer(this)) }
    fun OpenRole(bstrRoleName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CPointer<*>?): Int = checkHresult(abiIAzApplication_47(ptr, bstrRoleName, varReserved, ppRole))
    fun OpenRole(bstrRoleName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CValuesRef<*>?): Int = memScoped { OpenRole(bstrRoleName?.getPointer(this), varReserved, ppRole?.getPointer(this)) }
    fun CreateRole(bstrRoleName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CPointer<*>?): Int = checkHresult(abiIAzApplication_48(ptr, bstrRoleName, varReserved, ppRole))
    fun CreateRole(bstrRoleName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CValuesRef<*>?): Int = memScoped { CreateRole(bstrRoleName?.getPointer(this), varReserved, ppRole?.getPointer(this)) }
    fun DeleteRole(bstrRoleName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_49(ptr, bstrRoleName, varReserved))
    fun DeleteRole(bstrRoleName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteRole(bstrRoleName?.getPointer(this), varReserved) }
    fun InitializeClientContextFromToken(ullTokenHandle: ULong, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CPointer<*>?): Int = checkHresult(abiIAzApplication_50(ptr, ullTokenHandle, varReserved, ppClientContext))
    fun InitializeClientContextFromToken(ullTokenHandle: ULong, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CValuesRef<*>?): Int = memScoped { InitializeClientContextFromToken(ullTokenHandle, varReserved, ppClientContext?.getPointer(this)) }
    fun AddPropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_51(ptr, lPropId, varProp, varReserved))
    fun DeletePropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_52(ptr, lPropId, varProp, varReserved))
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_53(ptr, lFlags, varReserved))
    fun InitializeClientContextFromName(ClientName: CPointer<*>?, DomainName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CPointer<*>?): Int = checkHresult(abiIAzApplication_54(ptr, ClientName, DomainName, varReserved, ppClientContext))
    fun InitializeClientContextFromName(ClientName: CValuesRef<*>?, DomainName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CValuesRef<*>?): Int = memScoped { InitializeClientContextFromName(ClientName?.getPointer(this), DomainName?.getPointer(this), varReserved, ppClientContext?.getPointer(this)) }
    fun get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers: CPointer<*>?): Int = checkHresult(abiIAzApplication_55(ptr, pvarDelegatedPolicyUsers))
    fun get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers: CValuesRef<*>?): Int = memScoped { get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers?.getPointer(this)) }
    fun AddDelegatedPolicyUser(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_56(ptr, bstrDelegatedPolicyUser, varReserved))
    fun AddDelegatedPolicyUser(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddDelegatedPolicyUser(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun DeleteDelegatedPolicyUser(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_57(ptr, bstrDelegatedPolicyUser, varReserved))
    fun DeleteDelegatedPolicyUser(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteDelegatedPolicyUser(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun InitializeClientContextFromStringSid(SidString: CPointer<*>?, lOptions: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CPointer<*>?): Int = checkHresult(abiIAzApplication_58(ptr, SidString, lOptions, varReserved, ppClientContext))
    fun InitializeClientContextFromStringSid(SidString: CValuesRef<*>?, lOptions: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CValuesRef<*>?): Int = memScoped { InitializeClientContextFromStringSid(SidString?.getPointer(this), lOptions, varReserved, ppClientContext?.getPointer(this)) }
    fun get_PolicyAdministratorsName(pvarAdmins: CPointer<*>?): Int = checkHresult(abiIAzApplication_59(ptr, pvarAdmins))
    fun get_PolicyAdministratorsName(pvarAdmins: CValuesRef<*>?): Int = memScoped { get_PolicyAdministratorsName(pvarAdmins?.getPointer(this)) }
    fun get_PolicyReadersName(pvarReaders: CPointer<*>?): Int = checkHresult(abiIAzApplication_60(ptr, pvarReaders))
    fun get_PolicyReadersName(pvarReaders: CValuesRef<*>?): Int = memScoped { get_PolicyReadersName(pvarReaders?.getPointer(this)) }
    fun AddPolicyAdministratorName(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_61(ptr, bstrAdmin, varReserved))
    fun AddPolicyAdministratorName(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyAdministratorName(bstrAdmin?.getPointer(this), varReserved) }
    fun DeletePolicyAdministratorName(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_62(ptr, bstrAdmin, varReserved))
    fun DeletePolicyAdministratorName(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyAdministratorName(bstrAdmin?.getPointer(this), varReserved) }
    fun AddPolicyReaderName(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_63(ptr, bstrReader, varReserved))
    fun AddPolicyReaderName(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyReaderName(bstrReader?.getPointer(this), varReserved) }
    fun DeletePolicyReaderName(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_64(ptr, bstrReader, varReserved))
    fun DeletePolicyReaderName(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyReaderName(bstrReader?.getPointer(this), varReserved) }
    fun get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers: CPointer<*>?): Int = checkHresult(abiIAzApplication_65(ptr, pvarDelegatedPolicyUsers))
    fun get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers: CValuesRef<*>?): Int = memScoped { get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers?.getPointer(this)) }
    fun AddDelegatedPolicyUserName(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_66(ptr, bstrDelegatedPolicyUser, varReserved))
    fun AddDelegatedPolicyUserName(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddDelegatedPolicyUserName(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun DeleteDelegatedPolicyUserName(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplication_67(ptr, bstrDelegatedPolicyUser, varReserved))
    fun DeleteDelegatedPolicyUserName(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteDelegatedPolicyUserName(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x987bc7c7u, 0xb813u, 0x4d27u, 0xbede6ba5ae867e95uL)
    }
}

interface IAzApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_ApplicationData(pbstrApplicationData: COpaquePointer?): Int
    fun put_ApplicationData(bstrApplicationData: COpaquePointer?): Int
    fun get_AuthzInterfaceClsid(pbstrProp: COpaquePointer?): Int
    fun put_AuthzInterfaceClsid(bstrProp: COpaquePointer?): Int
    fun get_Version(pbstrProp: COpaquePointer?): Int
    fun put_Version(bstrProp: COpaquePointer?): Int
    fun get_GenerateAudits(pbProp: COpaquePointer?): Int
    fun put_GenerateAudits(bProp: Int): Int
    fun get_ApplyStoreSacl(pbProp: COpaquePointer?): Int
    fun put_ApplyStoreSacl(bProp: Int): Int
    fun get_Writable(pfProp: COpaquePointer?): Int
    fun get_PolicyAdministrators(pvarAdmins: COpaquePointer?): Int
    fun get_PolicyReaders(pvarReaders: COpaquePointer?): Int
    fun get_Scopes(ppScopeCollection: COpaquePointer?): Int
    fun get_Operations(ppOperationCollection: COpaquePointer?): Int
    fun get_Tasks(ppTaskCollection: COpaquePointer?): Int
    fun get_ApplicationGroups(ppGroupCollection: COpaquePointer?): Int
    fun get_Roles(ppRoleCollection: COpaquePointer?): Int
    fun get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers: COpaquePointer?): Int
    fun get_PolicyAdministratorsName(pvarAdmins: COpaquePointer?): Int
    fun get_PolicyReadersName(pvarReaders: COpaquePointer?): Int
    fun get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x987bc7c7u, 0xb813u, 0x4d27u, 0xbede6ba5ae867e95uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x987bc7c7u, 0xb813u, 0x4d27u, 0xbede6ba5ae867e95uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_AuthzInterfaceClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).put_AuthzInterfaceClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplicationImpl).put_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplicationImpl).put_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Writable(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Scopes(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Operations(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Tasks(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_Roles(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_DelegatedPolicyUsers(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationImpl).get_DelegatedPolicyUsersName(a0) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIAzApplication2_68(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 68).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIAzApplication2_69(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 69).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

open class IAzApplication2(ptr: COpaquePointer) : IAzApplication(ptr) {
    fun InitializeClientContextFromToken2(ulTokenHandleLowPart: UInt, ulTokenHandleHighPart: UInt, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CPointer<*>?): Int = checkHresult(abiIAzApplication2_68(ptr, ulTokenHandleLowPart, ulTokenHandleHighPart, varReserved, ppClientContext))
    fun InitializeClientContextFromToken2(ulTokenHandleLowPart: UInt, ulTokenHandleHighPart: UInt, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CValuesRef<*>?): Int = memScoped { InitializeClientContextFromToken2(ulTokenHandleLowPart, ulTokenHandleHighPart, varReserved, ppClientContext?.getPointer(this)) }
    fun InitializeClientContext2(IdentifyingString: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CPointer<*>?): Int = checkHresult(abiIAzApplication2_69(ptr, IdentifyingString, varReserved, ppClientContext))
    fun InitializeClientContext2(IdentifyingString: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppClientContext: CValuesRef<*>?): Int = memScoped { InitializeClientContext2(IdentifyingString?.getPointer(this), varReserved, ppClientContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86a68afu, 0xa249u, 0x437cu, 0xb18dd4d86d6a9660uL)
    }
}

interface IAzApplication2Impl : IAzApplicationImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86a68afu, 0xa249u, 0x437cu, 0xb18dd4d86d6a9660uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86a68afu, 0xa249u, 0x437cu, 0xb18dd4d86d6a9660uL), guidOf(0x987bc7c7u, 0xb813u, 0x4d27u, 0xbede6ba5ae867e95uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_AuthzInterfaceClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).put_AuthzInterfaceClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplication2Impl).put_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplication2Impl).put_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Writable(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Scopes(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Operations(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Tasks(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_Roles(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_DelegatedPolicyUsers(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication2Impl).get_DelegatedPolicyUsersName(a0) } },
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAzApplication3_70(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_71(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_72(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication3_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication3_75(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_76(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication3_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication3_79(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_80(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzApplication3_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication3_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplication3_83(self: COpaquePointer?, a0: Short): Int = method(self, 83).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IAzApplication3(ptr: COpaquePointer) : IAzApplication2(ptr) {
    fun ScopeExists(bstrScopeName: CPointer<*>?, pbExist: CPointer<*>?): Int = checkHresult(abiIAzApplication3_70(ptr, bstrScopeName, pbExist))
    fun ScopeExists(bstrScopeName: CValuesRef<*>?, pbExist: CValuesRef<*>?): Int = memScoped { ScopeExists(bstrScopeName?.getPointer(this), pbExist?.getPointer(this)) }
    fun OpenScope2(bstrScopeName: CPointer<*>?, ppScope2: CPointer<*>?): Int = checkHresult(abiIAzApplication3_71(ptr, bstrScopeName, ppScope2))
    fun OpenScope2(bstrScopeName: CValuesRef<*>?, ppScope2: CValuesRef<*>?): Int = memScoped { OpenScope2(bstrScopeName?.getPointer(this), ppScope2?.getPointer(this)) }
    fun CreateScope2(bstrScopeName: CPointer<*>?, ppScope2: CPointer<*>?): Int = checkHresult(abiIAzApplication3_72(ptr, bstrScopeName, ppScope2))
    fun CreateScope2(bstrScopeName: CValuesRef<*>?, ppScope2: CValuesRef<*>?): Int = memScoped { CreateScope2(bstrScopeName?.getPointer(this), ppScope2?.getPointer(this)) }
    fun DeleteScope2(bstrScopeName: CPointer<*>?): Int = checkHresult(abiIAzApplication3_73(ptr, bstrScopeName))
    fun DeleteScope2(bstrScopeName: CValuesRef<*>?): Int = memScoped { DeleteScope2(bstrScopeName?.getPointer(this)) }
    fun get_RoleDefinitions(ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzApplication3_74(ptr, ppRoleDefinitions))
    fun get_RoleDefinitions(ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { get_RoleDefinitions(ppRoleDefinitions?.getPointer(this)) }
    fun CreateRoleDefinition(bstrRoleDefinitionName: CPointer<*>?, ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzApplication3_75(ptr, bstrRoleDefinitionName, ppRoleDefinitions))
    fun CreateRoleDefinition(bstrRoleDefinitionName: CValuesRef<*>?, ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { CreateRoleDefinition(bstrRoleDefinitionName?.getPointer(this), ppRoleDefinitions?.getPointer(this)) }
    fun OpenRoleDefinition(bstrRoleDefinitionName: CPointer<*>?, ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzApplication3_76(ptr, bstrRoleDefinitionName, ppRoleDefinitions))
    fun OpenRoleDefinition(bstrRoleDefinitionName: CValuesRef<*>?, ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { OpenRoleDefinition(bstrRoleDefinitionName?.getPointer(this), ppRoleDefinitions?.getPointer(this)) }
    fun DeleteRoleDefinition(bstrRoleDefinitionName: CPointer<*>?): Int = checkHresult(abiIAzApplication3_77(ptr, bstrRoleDefinitionName))
    fun DeleteRoleDefinition(bstrRoleDefinitionName: CValuesRef<*>?): Int = memScoped { DeleteRoleDefinition(bstrRoleDefinitionName?.getPointer(this)) }
    fun get_RoleAssignments(ppRoleAssignments: CPointer<*>?): Int = checkHresult(abiIAzApplication3_78(ptr, ppRoleAssignments))
    fun get_RoleAssignments(ppRoleAssignments: CValuesRef<*>?): Int = memScoped { get_RoleAssignments(ppRoleAssignments?.getPointer(this)) }
    fun CreateRoleAssignment(bstrRoleAssignmentName: CPointer<*>?, ppRoleAssignment: CPointer<*>?): Int = checkHresult(abiIAzApplication3_79(ptr, bstrRoleAssignmentName, ppRoleAssignment))
    fun CreateRoleAssignment(bstrRoleAssignmentName: CValuesRef<*>?, ppRoleAssignment: CValuesRef<*>?): Int = memScoped { CreateRoleAssignment(bstrRoleAssignmentName?.getPointer(this), ppRoleAssignment?.getPointer(this)) }
    fun OpenRoleAssignment(bstrRoleAssignmentName: CPointer<*>?, ppRoleAssignment: CPointer<*>?): Int = checkHresult(abiIAzApplication3_80(ptr, bstrRoleAssignmentName, ppRoleAssignment))
    fun OpenRoleAssignment(bstrRoleAssignmentName: CValuesRef<*>?, ppRoleAssignment: CValuesRef<*>?): Int = memScoped { OpenRoleAssignment(bstrRoleAssignmentName?.getPointer(this), ppRoleAssignment?.getPointer(this)) }
    fun DeleteRoleAssignment(bstrRoleAssignmentName: CPointer<*>?): Int = checkHresult(abiIAzApplication3_81(ptr, bstrRoleAssignmentName))
    fun DeleteRoleAssignment(bstrRoleAssignmentName: CValuesRef<*>?): Int = memScoped { DeleteRoleAssignment(bstrRoleAssignmentName?.getPointer(this)) }
    fun get_BizRulesEnabled(pbEnabled: CPointer<*>?): Int = checkHresult(abiIAzApplication3_82(ptr, pbEnabled))
    fun get_BizRulesEnabled(pbEnabled: CValuesRef<*>?): Int = memScoped { get_BizRulesEnabled(pbEnabled?.getPointer(this)) }
    fun put_BizRulesEnabled(bEnabled: Short): Int = checkHresult(abiIAzApplication3_83(ptr, bEnabled))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x181c845eu, 0x7196u, 0x4a7du, 0xac2e020c0bb7a303uL)
    }
}

interface IAzApplication3Impl : IAzApplication2Impl {
    fun ScopeExists(bstrScopeName: COpaquePointer?, pbExist: COpaquePointer?): Int
    fun OpenScope2(bstrScopeName: COpaquePointer?, ppScope2: COpaquePointer?): Int
    fun CreateScope2(bstrScopeName: COpaquePointer?, ppScope2: COpaquePointer?): Int
    fun DeleteScope2(bstrScopeName: COpaquePointer?): Int
    fun get_RoleDefinitions(ppRoleDefinitions: COpaquePointer?): Int
    fun CreateRoleDefinition(bstrRoleDefinitionName: COpaquePointer?, ppRoleDefinitions: COpaquePointer?): Int
    fun OpenRoleDefinition(bstrRoleDefinitionName: COpaquePointer?, ppRoleDefinitions: COpaquePointer?): Int
    fun DeleteRoleDefinition(bstrRoleDefinitionName: COpaquePointer?): Int
    fun get_RoleAssignments(ppRoleAssignments: COpaquePointer?): Int
    fun CreateRoleAssignment(bstrRoleAssignmentName: COpaquePointer?, ppRoleAssignment: COpaquePointer?): Int
    fun OpenRoleAssignment(bstrRoleAssignmentName: COpaquePointer?, ppRoleAssignment: COpaquePointer?): Int
    fun DeleteRoleAssignment(bstrRoleAssignmentName: COpaquePointer?): Int
    fun get_BizRulesEnabled(pbEnabled: COpaquePointer?): Int
    fun put_BizRulesEnabled(bEnabled: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x181c845eu, 0x7196u, 0x4a7du, 0xac2e020c0bb7a303uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x181c845eu, 0x7196u, 0x4a7du, 0xac2e020c0bb7a303uL), guidOf(0x86a68afu, 0xa249u, 0x437cu, 0xb18dd4d86d6a9660uL), guidOf(0x987bc7c7u, 0xb813u, 0x4d27u, 0xbede6ba5ae867e95uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_AuthzInterfaceClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).put_AuthzInterfaceClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplication3Impl).put_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplication3Impl).put_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Writable(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Scopes(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Operations(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Tasks(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_Roles(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_DelegatedPolicyUsers(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_DelegatedPolicyUsersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).ScopeExists(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).OpenScope2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).CreateScope2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).DeleteScope2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_RoleDefinitions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).CreateRoleDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).OpenRoleDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).DeleteRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_RoleAssignments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).CreateRoleAssignment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).OpenRoleAssignment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).DeleteRoleAssignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplication3Impl).get_BizRulesEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAzApplication3Impl).put_BizRulesEnabled(a0) } },
            ))
        }
    }
}

private fun abiIAzApplicationGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzApplicationGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_28(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzApplicationGroup_29(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_30(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_31(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_32(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzApplicationGroup_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzApplicationGroup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_8(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Type(plProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_9(ptr, plProp))
    fun get_Type(plProp: CValuesRef<*>?): Int = memScoped { get_Type(plProp?.getPointer(this)) }
    fun put_Type(lProp: Int): Int = checkHresult(abiIAzApplicationGroup_10(ptr, lProp))
    fun get_LdapQuery(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_11(ptr, pbstrProp))
    fun get_LdapQuery(pbstrProp: CValuesRef<*>?): Int = memScoped { get_LdapQuery(pbstrProp?.getPointer(this)) }
    fun put_LdapQuery(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_12(ptr, bstrProp))
    fun put_LdapQuery(bstrProp: CValuesRef<*>?): Int = memScoped { put_LdapQuery(bstrProp?.getPointer(this)) }
    fun get_AppMembers(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_13(ptr, pvarProp))
    fun get_AppMembers(pvarProp: CValuesRef<*>?): Int = memScoped { get_AppMembers(pvarProp?.getPointer(this)) }
    fun get_AppNonMembers(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_14(ptr, pvarProp))
    fun get_AppNonMembers(pvarProp: CValuesRef<*>?): Int = memScoped { get_AppNonMembers(pvarProp?.getPointer(this)) }
    fun get_Members(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_15(ptr, pvarProp))
    fun get_Members(pvarProp: CValuesRef<*>?): Int = memScoped { get_Members(pvarProp?.getPointer(this)) }
    fun get_NonMembers(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_16(ptr, pvarProp))
    fun get_NonMembers(pvarProp: CValuesRef<*>?): Int = memScoped { get_NonMembers(pvarProp?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_17(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_18(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun AddAppMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_19(ptr, bstrProp, varReserved))
    fun AddAppMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddAppMember(bstrProp?.getPointer(this), varReserved) }
    fun DeleteAppMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_20(ptr, bstrProp, varReserved))
    fun DeleteAppMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteAppMember(bstrProp?.getPointer(this), varReserved) }
    fun AddAppNonMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_21(ptr, bstrProp, varReserved))
    fun AddAppNonMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddAppNonMember(bstrProp?.getPointer(this), varReserved) }
    fun DeleteAppNonMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_22(ptr, bstrProp, varReserved))
    fun DeleteAppNonMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteAppNonMember(bstrProp?.getPointer(this), varReserved) }
    fun AddMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_23(ptr, bstrProp, varReserved))
    fun AddMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddMember(bstrProp?.getPointer(this), varReserved) }
    fun DeleteMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_24(ptr, bstrProp, varReserved))
    fun DeleteMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteMember(bstrProp?.getPointer(this), varReserved) }
    fun AddNonMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_25(ptr, bstrProp, varReserved))
    fun AddNonMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddNonMember(bstrProp?.getPointer(this), varReserved) }
    fun DeleteNonMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_26(ptr, bstrProp, varReserved))
    fun DeleteNonMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteNonMember(bstrProp?.getPointer(this), varReserved) }
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_27(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_28(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_29(ptr, lPropId, varProp, varReserved))
    fun AddPropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_30(ptr, lPropId, varProp, varReserved))
    fun DeletePropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_31(ptr, lPropId, varProp, varReserved))
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_32(ptr, lFlags, varReserved))
    fun AddMemberName(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_33(ptr, bstrProp, varReserved))
    fun AddMemberName(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddMemberName(bstrProp?.getPointer(this), varReserved) }
    fun DeleteMemberName(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_34(ptr, bstrProp, varReserved))
    fun DeleteMemberName(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteMemberName(bstrProp?.getPointer(this), varReserved) }
    fun AddNonMemberName(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_35(ptr, bstrProp, varReserved))
    fun AddNonMemberName(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddNonMemberName(bstrProp?.getPointer(this), varReserved) }
    fun DeleteNonMemberName(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzApplicationGroup_36(ptr, bstrProp, varReserved))
    fun DeleteNonMemberName(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteNonMemberName(bstrProp?.getPointer(this), varReserved) }
    fun get_MembersName(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_37(ptr, pvarProp))
    fun get_MembersName(pvarProp: CValuesRef<*>?): Int = memScoped { get_MembersName(pvarProp?.getPointer(this)) }
    fun get_NonMembersName(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup_38(ptr, pvarProp))
    fun get_NonMembersName(pvarProp: CValuesRef<*>?): Int = memScoped { get_NonMembersName(pvarProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1b744cdu, 0x58a6u, 0x4e06u, 0x9fbf36f6d779e21euL)
    }
}

interface IAzApplicationGroupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Type(plProp: COpaquePointer?): Int
    fun put_Type(lProp: Int): Int
    fun get_LdapQuery(pbstrProp: COpaquePointer?): Int
    fun put_LdapQuery(bstrProp: COpaquePointer?): Int
    fun get_AppMembers(pvarProp: COpaquePointer?): Int
    fun get_AppNonMembers(pvarProp: COpaquePointer?): Int
    fun get_Members(pvarProp: COpaquePointer?): Int
    fun get_NonMembers(pvarProp: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_Writable(pfProp: COpaquePointer?): Int
    fun get_MembersName(pvarProp: COpaquePointer?): Int
    fun get_NonMembersName(pvarProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1b744cdu, 0x58a6u, 0x4e06u, 0x9fbf36f6d779e21euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1b744cdu, 0x58a6u, 0x4e06u, 0x9fbf36f6d779e21euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplicationGroupImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_LdapQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).put_LdapQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_AppMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_AppNonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_NonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).put_Description(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_MembersName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupImpl).get_NonMembersName(a0) } },
            ))
        }
    }
}

private fun abiIAzApplicationGroup2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup2_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup2_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup2_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroup2_45(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IAzApplicationGroup2(ptr: COpaquePointer) : IAzApplicationGroup(ptr) {
    fun get_BizRule(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_39(ptr, pbstrProp))
    fun get_BizRule(pbstrProp: CValuesRef<*>?): Int = memScoped { get_BizRule(pbstrProp?.getPointer(this)) }
    fun put_BizRule(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_40(ptr, bstrProp))
    fun put_BizRule(bstrProp: CValuesRef<*>?): Int = memScoped { put_BizRule(bstrProp?.getPointer(this)) }
    fun get_BizRuleLanguage(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_41(ptr, pbstrProp))
    fun get_BizRuleLanguage(pbstrProp: CValuesRef<*>?): Int = memScoped { get_BizRuleLanguage(pbstrProp?.getPointer(this)) }
    fun put_BizRuleLanguage(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_42(ptr, bstrProp))
    fun put_BizRuleLanguage(bstrProp: CValuesRef<*>?): Int = memScoped { put_BizRuleLanguage(bstrProp?.getPointer(this)) }
    fun get_BizRuleImportedPath(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_43(ptr, pbstrProp))
    fun get_BizRuleImportedPath(pbstrProp: CValuesRef<*>?): Int = memScoped { get_BizRuleImportedPath(pbstrProp?.getPointer(this)) }
    fun put_BizRuleImportedPath(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_44(ptr, bstrProp))
    fun put_BizRuleImportedPath(bstrProp: CValuesRef<*>?): Int = memScoped { put_BizRuleImportedPath(bstrProp?.getPointer(this)) }
    fun RoleAssignments(bstrScopeName: CPointer<*>?, bRecursive: Short, ppRoleAssignments: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroup2_45(ptr, bstrScopeName, bRecursive, ppRoleAssignments))
    fun RoleAssignments(bstrScopeName: CValuesRef<*>?, bRecursive: Short, ppRoleAssignments: CValuesRef<*>?): Int = memScoped { RoleAssignments(bstrScopeName?.getPointer(this), bRecursive, ppRoleAssignments?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f0613fcu, 0xb71au, 0x464eu, 0xa11d5b881a56cefauL)
    }
}

interface IAzApplicationGroup2Impl : IAzApplicationGroupImpl {
    fun get_BizRule(pbstrProp: COpaquePointer?): Int
    fun put_BizRule(bstrProp: COpaquePointer?): Int
    fun get_BizRuleLanguage(pbstrProp: COpaquePointer?): Int
    fun put_BizRuleLanguage(bstrProp: COpaquePointer?): Int
    fun get_BizRuleImportedPath(pbstrProp: COpaquePointer?): Int
    fun put_BizRuleImportedPath(bstrProp: COpaquePointer?): Int
    fun RoleAssignments(bstrScopeName: COpaquePointer?, bRecursive: Short, ppRoleAssignments: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f0613fcu, 0xb71au, 0x464eu, 0xa11d5b881a56cefauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f0613fcu, 0xb71au, 0x464eu, 0xa11d5b881a56cefauL), guidOf(0xf1b744cdu, 0x58a6u, 0x4e06u, 0x9fbf36f6d779e21euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzApplicationGroup2Impl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_LdapQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).put_LdapQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_AppMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_AppNonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_NonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).put_Description(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_MembersName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_NonMembersName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).put_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).put_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).get_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).put_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroup2Impl).RoleAssignments(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAzApplicationGroups_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzApplicationGroups_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplicationGroups_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzApplicationGroups(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroups_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroups_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzApplicationGroups_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce66ad5u, 0x9f3cu, 0x469du, 0xa911b99887a7e685uL)
    }
}

interface IAzApplicationGroupsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ce66ad5u, 0x9f3cu, 0x469du, 0xa911b99887a7e685uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ce66ad5u, 0x9f3cu, 0x469du, 0xa911b99887a7e685uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationGroupsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzApplications_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzApplications_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzApplications_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzApplications(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzApplications_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzApplications_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzApplications_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x929b11a9u, 0x95c5u, 0x4a84u, 0xa29a20ad42c2f16cuL)
    }
}

interface IAzApplicationsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x929b11a9u, 0x95c5u, 0x4a84u, 0xa29a20ad42c2f16cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x929b11a9u, 0x95c5u, 0x4a84u, 0xa29a20ad42c2f16cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzApplicationsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzAuthorizationStore_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzAuthorizationStore_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzAuthorizationStore_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzAuthorizationStore_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzAuthorizationStore_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_20(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzAuthorizationStore_21(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_22(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_23(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_31(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_32(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzAuthorizationStore_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzAuthorizationStore_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 38).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzAuthorizationStore_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzAuthorizationStore_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_41(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 41).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_47(self: COpaquePointer?, a0: Int): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzAuthorizationStore_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 51).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 52).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_56(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 56).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzAuthorizationStore_57(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IAzAuthorizationStore(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_7(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_8(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_ApplicationData(pbstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_9(ptr, pbstrApplicationData))
    fun get_ApplicationData(pbstrApplicationData: CValuesRef<*>?): Int = memScoped { get_ApplicationData(pbstrApplicationData?.getPointer(this)) }
    fun put_ApplicationData(bstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_10(ptr, bstrApplicationData))
    fun put_ApplicationData(bstrApplicationData: CValuesRef<*>?): Int = memScoped { put_ApplicationData(bstrApplicationData?.getPointer(this)) }
    fun get_DomainTimeout(plProp: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_11(ptr, plProp))
    fun get_DomainTimeout(plProp: CValuesRef<*>?): Int = memScoped { get_DomainTimeout(plProp?.getPointer(this)) }
    fun put_DomainTimeout(lProp: Int): Int = checkHresult(abiIAzAuthorizationStore_12(ptr, lProp))
    fun get_ScriptEngineTimeout(plProp: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_13(ptr, plProp))
    fun get_ScriptEngineTimeout(plProp: CValuesRef<*>?): Int = memScoped { get_ScriptEngineTimeout(plProp?.getPointer(this)) }
    fun put_ScriptEngineTimeout(lProp: Int): Int = checkHresult(abiIAzAuthorizationStore_14(ptr, lProp))
    fun get_MaxScriptEngines(plProp: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_15(ptr, plProp))
    fun get_MaxScriptEngines(plProp: CValuesRef<*>?): Int = memScoped { get_MaxScriptEngines(plProp?.getPointer(this)) }
    fun put_MaxScriptEngines(lProp: Int): Int = checkHresult(abiIAzAuthorizationStore_16(ptr, lProp))
    fun get_GenerateAudits(pbProp: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_17(ptr, pbProp))
    fun get_GenerateAudits(pbProp: CValuesRef<*>?): Int = memScoped { get_GenerateAudits(pbProp?.getPointer(this)) }
    fun put_GenerateAudits(bProp: Int): Int = checkHresult(abiIAzAuthorizationStore_18(ptr, bProp))
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_19(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_20(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_21(ptr, lPropId, varProp, varReserved))
    fun AddPropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_22(ptr, lPropId, varProp, varReserved))
    fun DeletePropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_23(ptr, lPropId, varProp, varReserved))
    fun get_PolicyAdministrators(pvarAdmins: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_24(ptr, pvarAdmins))
    fun get_PolicyAdministrators(pvarAdmins: CValuesRef<*>?): Int = memScoped { get_PolicyAdministrators(pvarAdmins?.getPointer(this)) }
    fun get_PolicyReaders(pvarReaders: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_25(ptr, pvarReaders))
    fun get_PolicyReaders(pvarReaders: CValuesRef<*>?): Int = memScoped { get_PolicyReaders(pvarReaders?.getPointer(this)) }
    fun AddPolicyAdministrator(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_26(ptr, bstrAdmin, varReserved))
    fun AddPolicyAdministrator(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyAdministrator(bstrAdmin?.getPointer(this), varReserved) }
    fun DeletePolicyAdministrator(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_27(ptr, bstrAdmin, varReserved))
    fun DeletePolicyAdministrator(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyAdministrator(bstrAdmin?.getPointer(this), varReserved) }
    fun AddPolicyReader(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_28(ptr, bstrReader, varReserved))
    fun AddPolicyReader(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyReader(bstrReader?.getPointer(this), varReserved) }
    fun DeletePolicyReader(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_29(ptr, bstrReader, varReserved))
    fun DeletePolicyReader(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyReader(bstrReader?.getPointer(this), varReserved) }
    fun Initialize(lFlags: Int, bstrPolicyURL: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_30(ptr, lFlags, bstrPolicyURL, varReserved))
    fun Initialize(lFlags: Int, bstrPolicyURL: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { Initialize(lFlags, bstrPolicyURL?.getPointer(this), varReserved) }
    fun UpdateCache(varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_31(ptr, varReserved))
    fun Delete(varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_32(ptr, varReserved))
    fun get_Applications(ppAppCollection: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_33(ptr, ppAppCollection))
    fun get_Applications(ppAppCollection: CValuesRef<*>?): Int = memScoped { get_Applications(ppAppCollection?.getPointer(this)) }
    fun OpenApplication(bstrApplicationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_34(ptr, bstrApplicationName, varReserved, ppApplication))
    fun OpenApplication(bstrApplicationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CValuesRef<*>?): Int = memScoped { OpenApplication(bstrApplicationName?.getPointer(this), varReserved, ppApplication?.getPointer(this)) }
    fun CreateApplication(bstrApplicationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_35(ptr, bstrApplicationName, varReserved, ppApplication))
    fun CreateApplication(bstrApplicationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CValuesRef<*>?): Int = memScoped { CreateApplication(bstrApplicationName?.getPointer(this), varReserved, ppApplication?.getPointer(this)) }
    fun DeleteApplication(bstrApplicationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_36(ptr, bstrApplicationName, varReserved))
    fun DeleteApplication(bstrApplicationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteApplication(bstrApplicationName?.getPointer(this), varReserved) }
    fun get_ApplicationGroups(ppGroupCollection: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_37(ptr, ppGroupCollection))
    fun get_ApplicationGroups(ppGroupCollection: CValuesRef<*>?): Int = memScoped { get_ApplicationGroups(ppGroupCollection?.getPointer(this)) }
    fun CreateApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_38(ptr, bstrGroupName, varReserved, ppGroup))
    fun CreateApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CValuesRef<*>?): Int = memScoped { CreateApplicationGroup(bstrGroupName?.getPointer(this), varReserved, ppGroup?.getPointer(this)) }
    fun OpenApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_39(ptr, bstrGroupName, varReserved, ppGroup))
    fun OpenApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CValuesRef<*>?): Int = memScoped { OpenApplicationGroup(bstrGroupName?.getPointer(this), varReserved, ppGroup?.getPointer(this)) }
    fun DeleteApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_40(ptr, bstrGroupName, varReserved))
    fun DeleteApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteApplicationGroup(bstrGroupName?.getPointer(this), varReserved) }
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_41(ptr, lFlags, varReserved))
    fun get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_42(ptr, pvarDelegatedPolicyUsers))
    fun get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers: CValuesRef<*>?): Int = memScoped { get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers?.getPointer(this)) }
    fun AddDelegatedPolicyUser(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_43(ptr, bstrDelegatedPolicyUser, varReserved))
    fun AddDelegatedPolicyUser(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddDelegatedPolicyUser(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun DeleteDelegatedPolicyUser(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_44(ptr, bstrDelegatedPolicyUser, varReserved))
    fun DeleteDelegatedPolicyUser(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteDelegatedPolicyUser(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun get_TargetMachine(pbstrTargetMachine: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_45(ptr, pbstrTargetMachine))
    fun get_TargetMachine(pbstrTargetMachine: CValuesRef<*>?): Int = memScoped { get_TargetMachine(pbstrTargetMachine?.getPointer(this)) }
    fun get_ApplyStoreSacl(pbApplyStoreSacl: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_46(ptr, pbApplyStoreSacl))
    fun get_ApplyStoreSacl(pbApplyStoreSacl: CValuesRef<*>?): Int = memScoped { get_ApplyStoreSacl(pbApplyStoreSacl?.getPointer(this)) }
    fun put_ApplyStoreSacl(bApplyStoreSacl: Int): Int = checkHresult(abiIAzAuthorizationStore_47(ptr, bApplyStoreSacl))
    fun get_PolicyAdministratorsName(pvarAdmins: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_48(ptr, pvarAdmins))
    fun get_PolicyAdministratorsName(pvarAdmins: CValuesRef<*>?): Int = memScoped { get_PolicyAdministratorsName(pvarAdmins?.getPointer(this)) }
    fun get_PolicyReadersName(pvarReaders: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_49(ptr, pvarReaders))
    fun get_PolicyReadersName(pvarReaders: CValuesRef<*>?): Int = memScoped { get_PolicyReadersName(pvarReaders?.getPointer(this)) }
    fun AddPolicyAdministratorName(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_50(ptr, bstrAdmin, varReserved))
    fun AddPolicyAdministratorName(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyAdministratorName(bstrAdmin?.getPointer(this), varReserved) }
    fun DeletePolicyAdministratorName(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_51(ptr, bstrAdmin, varReserved))
    fun DeletePolicyAdministratorName(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyAdministratorName(bstrAdmin?.getPointer(this), varReserved) }
    fun AddPolicyReaderName(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_52(ptr, bstrReader, varReserved))
    fun AddPolicyReaderName(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyReaderName(bstrReader?.getPointer(this), varReserved) }
    fun DeletePolicyReaderName(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_53(ptr, bstrReader, varReserved))
    fun DeletePolicyReaderName(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyReaderName(bstrReader?.getPointer(this), varReserved) }
    fun get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore_54(ptr, pvarDelegatedPolicyUsers))
    fun get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers: CValuesRef<*>?): Int = memScoped { get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers?.getPointer(this)) }
    fun AddDelegatedPolicyUserName(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_55(ptr, bstrDelegatedPolicyUser, varReserved))
    fun AddDelegatedPolicyUserName(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddDelegatedPolicyUserName(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun DeleteDelegatedPolicyUserName(bstrDelegatedPolicyUser: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzAuthorizationStore_56(ptr, bstrDelegatedPolicyUser, varReserved))
    fun DeleteDelegatedPolicyUserName(bstrDelegatedPolicyUser: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteDelegatedPolicyUserName(bstrDelegatedPolicyUser?.getPointer(this), varReserved) }
    fun CloseApplication(bstrApplicationName: CPointer<*>?, lFlag: Int): Int = checkHresult(abiIAzAuthorizationStore_57(ptr, bstrApplicationName, lFlag))
    fun CloseApplication(bstrApplicationName: CValuesRef<*>?, lFlag: Int): Int = memScoped { CloseApplication(bstrApplicationName?.getPointer(this), lFlag) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedbd9ca9u, 0x9b82u, 0x4f6au, 0x9e8b98301e450f14uL)
    }
}

interface IAzAuthorizationStoreImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_ApplicationData(pbstrApplicationData: COpaquePointer?): Int
    fun put_ApplicationData(bstrApplicationData: COpaquePointer?): Int
    fun get_DomainTimeout(plProp: COpaquePointer?): Int
    fun put_DomainTimeout(lProp: Int): Int
    fun get_ScriptEngineTimeout(plProp: COpaquePointer?): Int
    fun put_ScriptEngineTimeout(lProp: Int): Int
    fun get_MaxScriptEngines(plProp: COpaquePointer?): Int
    fun put_MaxScriptEngines(lProp: Int): Int
    fun get_GenerateAudits(pbProp: COpaquePointer?): Int
    fun put_GenerateAudits(bProp: Int): Int
    fun get_Writable(pfProp: COpaquePointer?): Int
    fun get_PolicyAdministrators(pvarAdmins: COpaquePointer?): Int
    fun get_PolicyReaders(pvarReaders: COpaquePointer?): Int
    fun get_Applications(ppAppCollection: COpaquePointer?): Int
    fun get_ApplicationGroups(ppGroupCollection: COpaquePointer?): Int
    fun get_DelegatedPolicyUsers(pvarDelegatedPolicyUsers: COpaquePointer?): Int
    fun get_TargetMachine(pbstrTargetMachine: COpaquePointer?): Int
    fun get_ApplyStoreSacl(pbApplyStoreSacl: COpaquePointer?): Int
    fun put_ApplyStoreSacl(bApplyStoreSacl: Int): Int
    fun get_PolicyAdministratorsName(pvarAdmins: COpaquePointer?): Int
    fun get_PolicyReadersName(pvarReaders: COpaquePointer?): Int
    fun get_DelegatedPolicyUsersName(pvarDelegatedPolicyUsers: COpaquePointer?): Int
    fun CloseApplication(bstrApplicationName: COpaquePointer?, lFlag: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedbd9ca9u, 0x9b82u, 0x4f6au, 0x9e8b98301e450f14uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedbd9ca9u, 0x9b82u, 0x4f6au, 0x9e8b98301e450f14uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_DomainTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_DomainTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_ScriptEngineTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_ScriptEngineTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_MaxScriptEngines(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_MaxScriptEngines(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_Applications(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_DelegatedPolicyUsers(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_TargetMachine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStoreImpl).put_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStoreImpl).get_DelegatedPolicyUsersName(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAzAuthorizationStoreImpl).CloseApplication(a0, a1) } },
            ))
        }
    }
}

private fun abiIAzAuthorizationStore2_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzAuthorizationStore2_59(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 59).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

open class IAzAuthorizationStore2(ptr: COpaquePointer) : IAzAuthorizationStore(ptr) {
    fun OpenApplication2(bstrApplicationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore2_58(ptr, bstrApplicationName, varReserved, ppApplication))
    fun OpenApplication2(bstrApplicationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CValuesRef<*>?): Int = memScoped { OpenApplication2(bstrApplicationName?.getPointer(this), varReserved, ppApplication?.getPointer(this)) }
    fun CreateApplication2(bstrApplicationName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore2_59(ptr, bstrApplicationName, varReserved, ppApplication))
    fun CreateApplication2(bstrApplicationName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppApplication: CValuesRef<*>?): Int = memScoped { CreateApplication2(bstrApplicationName?.getPointer(this), varReserved, ppApplication?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb11e5584u, 0xd577u, 0x4273u, 0xb6c50973e0f8e80duL)
    }
}

interface IAzAuthorizationStore2Impl : IAzAuthorizationStoreImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb11e5584u, 0xd577u, 0x4273u, 0xb6c50973e0f8e80duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb11e5584u, 0xd577u, 0x4273u, 0xb6c50973e0f8e80duL), guidOf(0xedbd9ca9u, 0x9b82u, 0x4f6au, 0x9e8b98301e450f14uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_DomainTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_DomainTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_ScriptEngineTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_ScriptEngineTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_MaxScriptEngines(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_MaxScriptEngines(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_Applications(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_DelegatedPolicyUsers(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_TargetMachine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore2Impl).put_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore2Impl).get_DelegatedPolicyUsersName(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAzAuthorizationStore2Impl).CloseApplication(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIAzAuthorizationStore3_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore3_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzAuthorizationStore3_62(self: COpaquePointer?, a0: Int): Int = method(self, 62).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzAuthorizationStore3_63(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzAuthorizationStore3_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAzAuthorizationStore3(ptr: COpaquePointer) : IAzAuthorizationStore2(ptr) {
    fun IsUpdateNeeded(pbIsUpdateNeeded: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore3_60(ptr, pbIsUpdateNeeded))
    fun IsUpdateNeeded(pbIsUpdateNeeded: CValuesRef<*>?): Int = memScoped { IsUpdateNeeded(pbIsUpdateNeeded?.getPointer(this)) }
    fun BizruleGroupSupported(pbSupported: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore3_61(ptr, pbSupported))
    fun BizruleGroupSupported(pbSupported: CValuesRef<*>?): Int = memScoped { BizruleGroupSupported(pbSupported?.getPointer(this)) }
    fun UpgradeStoresFunctionalLevel(lFunctionalLevel: Int): Int = checkHresult(abiIAzAuthorizationStore3_62(ptr, lFunctionalLevel))
    fun IsFunctionalLevelUpgradeSupported(lFunctionalLevel: Int, pbSupported: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore3_63(ptr, lFunctionalLevel, pbSupported))
    fun IsFunctionalLevelUpgradeSupported(lFunctionalLevel: Int, pbSupported: CValuesRef<*>?): Int = memScoped { IsFunctionalLevelUpgradeSupported(lFunctionalLevel, pbSupported?.getPointer(this)) }
    fun GetSchemaVersion(plMajorVersion: CPointer<*>?, plMinorVersion: CPointer<*>?): Int = checkHresult(abiIAzAuthorizationStore3_64(ptr, plMajorVersion, plMinorVersion))
    fun GetSchemaVersion(plMajorVersion: CValuesRef<*>?, plMinorVersion: CValuesRef<*>?): Int = memScoped { GetSchemaVersion(plMajorVersion?.getPointer(this), plMinorVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabc08425u, 0xc86u, 0x4fa0u, 0x9be37189956c926euL)
    }
}

interface IAzAuthorizationStore3Impl : IAzAuthorizationStore2Impl {
    fun IsUpdateNeeded(pbIsUpdateNeeded: COpaquePointer?): Int
    fun BizruleGroupSupported(pbSupported: COpaquePointer?): Int
    fun UpgradeStoresFunctionalLevel(lFunctionalLevel: Int): Int
    fun IsFunctionalLevelUpgradeSupported(lFunctionalLevel: Int, pbSupported: COpaquePointer?): Int
    fun GetSchemaVersion(plMajorVersion: COpaquePointer?, plMinorVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabc08425u, 0xc86u, 0x4fa0u, 0x9be37189956c926euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xabc08425u, 0xc86u, 0x4fa0u, 0x9be37189956c926euL), guidOf(0xb11e5584u, 0xd577u, 0x4273u, 0xb6c50973e0f8e80duL), guidOf(0xedbd9ca9u, 0x9b82u, 0x4f6au, 0x9e8b98301e450f14uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_DomainTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_DomainTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_ScriptEngineTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_ScriptEngineTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_MaxScriptEngines(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_MaxScriptEngines(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_GenerateAudits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_Applications(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_DelegatedPolicyUsers(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_TargetMachine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).put_ApplyStoreSacl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).get_DelegatedPolicyUsersName(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).CloseApplication(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).IsUpdateNeeded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).BizruleGroupSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzAuthorizationStore3Impl).UpgradeStoresFunctionalLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).IsFunctionalLevelUpgradeSupported(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzAuthorizationStore3Impl).GetSchemaVersion(a0, a1) } },
            ))
        }
    }
}

private fun abiIAzBizRuleContext_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzBizRuleContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzBizRuleContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzBizRuleContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAzBizRuleContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_BusinessRuleResult(bResult: Int): Int = checkHresult(abiIAzBizRuleContext_7(ptr, bResult))
    fun put_BusinessRuleString(bstrBusinessRuleString: CPointer<*>?): Int = checkHresult(abiIAzBizRuleContext_8(ptr, bstrBusinessRuleString))
    fun put_BusinessRuleString(bstrBusinessRuleString: CValuesRef<*>?): Int = memScoped { put_BusinessRuleString(bstrBusinessRuleString?.getPointer(this)) }
    fun get_BusinessRuleString(pbstrBusinessRuleString: CPointer<*>?): Int = checkHresult(abiIAzBizRuleContext_9(ptr, pbstrBusinessRuleString))
    fun get_BusinessRuleString(pbstrBusinessRuleString: CValuesRef<*>?): Int = memScoped { get_BusinessRuleString(pbstrBusinessRuleString?.getPointer(this)) }
    fun GetParameter(bstrParameterName: CPointer<*>?, pvarParameterValue: CPointer<*>?): Int = checkHresult(abiIAzBizRuleContext_10(ptr, bstrParameterName, pvarParameterValue))
    fun GetParameter(bstrParameterName: CValuesRef<*>?, pvarParameterValue: CValuesRef<*>?): Int = memScoped { GetParameter(bstrParameterName?.getPointer(this), pvarParameterValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe192f17du, 0xd59fu, 0x455eu, 0xa152940316cd77b2uL)
    }
}

interface IAzBizRuleContextImpl : windows.win32.system.com.IDispatchImpl {
    fun put_BusinessRuleResult(bResult: Int): Int
    fun put_BusinessRuleString(bstrBusinessRuleString: COpaquePointer?): Int
    fun get_BusinessRuleString(pbstrBusinessRuleString: COpaquePointer?): Int
    fun GetParameter(bstrParameterName: COpaquePointer?, pvarParameterValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe192f17du, 0xd59fu, 0x455eu, 0xa152940316cd77b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe192f17du, 0xd59fu, 0x455eu, 0xa152940316cd77b2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzBizRuleContextImpl).put_BusinessRuleResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).put_BusinessRuleString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).get_BusinessRuleString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzBizRuleContextImpl).GetParameter(a0, a1) } },
            ))
        }
    }
}

private fun abiIAzBizRuleInterfaces_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzBizRuleInterfaces_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzBizRuleInterfaces_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAzBizRuleInterfaces_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzBizRuleInterfaces_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAzBizRuleInterfaces_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzBizRuleInterfaces(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AddInterface(bstrInterfaceName: CPointer<*>?, lInterfaceFlag: Int, varInterface: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzBizRuleInterfaces_7(ptr, bstrInterfaceName, lInterfaceFlag, varInterface))
    fun AddInterface(bstrInterfaceName: CValuesRef<*>?, lInterfaceFlag: Int, varInterface: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddInterface(bstrInterfaceName?.getPointer(this), lInterfaceFlag, varInterface) }
    fun AddInterfaces(varInterfaceNames: CValue<windows.win32.system.variant.VARIANT>, varInterfaceFlags: CValue<windows.win32.system.variant.VARIANT>, varInterfaces: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzBizRuleInterfaces_8(ptr, varInterfaceNames, varInterfaceFlags, varInterfaces))
    fun GetInterfaceValue(bstrInterfaceName: CPointer<*>?, lInterfaceFlag: CPointer<*>?, varInterface: CPointer<*>?): Int = checkHresult(abiIAzBizRuleInterfaces_9(ptr, bstrInterfaceName, lInterfaceFlag, varInterface))
    fun GetInterfaceValue(bstrInterfaceName: CValuesRef<*>?, lInterfaceFlag: CValuesRef<*>?, varInterface: CValuesRef<*>?): Int = memScoped { GetInterfaceValue(bstrInterfaceName?.getPointer(this), lInterfaceFlag?.getPointer(this), varInterface?.getPointer(this)) }
    fun Remove(bstrInterfaceName: CPointer<*>?): Int = checkHresult(abiIAzBizRuleInterfaces_10(ptr, bstrInterfaceName))
    fun Remove(bstrInterfaceName: CValuesRef<*>?): Int = memScoped { Remove(bstrInterfaceName?.getPointer(this)) }
    fun RemoveAll(): Int = checkHresult(abiIAzBizRuleInterfaces_11(ptr))
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzBizRuleInterfaces_12(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe94128c7u, 0xe9dau, 0x44ccu, 0xb0bd53036f3aab3duL)
    }
}

interface IAzBizRuleInterfacesImpl : windows.win32.system.com.IDispatchImpl {
    fun GetInterfaceValue(bstrInterfaceName: COpaquePointer?, lInterfaceFlag: COpaquePointer?, varInterface: COpaquePointer?): Int
    fun Remove(bstrInterfaceName: COpaquePointer?): Int
    fun RemoveAll(): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe94128c7u, 0xe9dau, 0x44ccu, 0xb0bd53036f3aab3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe94128c7u, 0xe9dau, 0x44ccu, 0xb0bd53036f3aab3duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).GetInterfaceValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).RemoveAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleInterfacesImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIAzBizRuleParameters_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzBizRuleParameters_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzBizRuleParameters_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzBizRuleParameters_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzBizRuleParameters_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAzBizRuleParameters_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzBizRuleParameters(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AddParameter(bstrParameterName: CPointer<*>?, varParameterValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzBizRuleParameters_7(ptr, bstrParameterName, varParameterValue))
    fun AddParameter(bstrParameterName: CValuesRef<*>?, varParameterValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddParameter(bstrParameterName?.getPointer(this), varParameterValue) }
    fun AddParameters(varParameterNames: CValue<windows.win32.system.variant.VARIANT>, varParameterValues: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzBizRuleParameters_8(ptr, varParameterNames, varParameterValues))
    fun GetParameterValue(bstrParameterName: CPointer<*>?, pvarParameterValue: CPointer<*>?): Int = checkHresult(abiIAzBizRuleParameters_9(ptr, bstrParameterName, pvarParameterValue))
    fun GetParameterValue(bstrParameterName: CValuesRef<*>?, pvarParameterValue: CValuesRef<*>?): Int = memScoped { GetParameterValue(bstrParameterName?.getPointer(this), pvarParameterValue?.getPointer(this)) }
    fun Remove(varParameterName: CPointer<*>?): Int = checkHresult(abiIAzBizRuleParameters_10(ptr, varParameterName))
    fun Remove(varParameterName: CValuesRef<*>?): Int = memScoped { Remove(varParameterName?.getPointer(this)) }
    fun RemoveAll(): Int = checkHresult(abiIAzBizRuleParameters_11(ptr))
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzBizRuleParameters_12(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc17685fu, 0xe25du, 0x4dcdu, 0xbae1276ec9533cb5uL)
    }
}

interface IAzBizRuleParametersImpl : windows.win32.system.com.IDispatchImpl {
    fun GetParameterValue(bstrParameterName: COpaquePointer?, pvarParameterValue: COpaquePointer?): Int
    fun Remove(varParameterName: COpaquePointer?): Int
    fun RemoveAll(): Int
    fun get_Count(plCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc17685fu, 0xe25du, 0x4dcdu, 0xbae1276ec9533cb5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc17685fu, 0xe25du, 0x4dcdu, 0xbae1276ec9533cb5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).GetParameterValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).RemoveAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzBizRuleParametersImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIAzClientContext_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CValue<windows.win32.system.variant.VARIANT>, a4: CValue<windows.win32.system.variant.VARIANT>, a5: CValue<windows.win32.system.variant.VARIANT>, a6: CValue<windows.win32.system.variant.VARIANT>, a7: CValue<windows.win32.system.variant.VARIANT>, a8: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a4.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a5.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a6.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a7.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a8)) }

private fun abiIAzClientContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_16(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzClientContext_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzClientContext_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzClientContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun AccessCheck(bstrObjectName: CPointer<*>?, varScopeNames: CValue<windows.win32.system.variant.VARIANT>, varOperations: CValue<windows.win32.system.variant.VARIANT>, varParameterNames: CValue<windows.win32.system.variant.VARIANT>, varParameterValues: CValue<windows.win32.system.variant.VARIANT>, varInterfaceNames: CValue<windows.win32.system.variant.VARIANT>, varInterfaceFlags: CValue<windows.win32.system.variant.VARIANT>, varInterfaces: CValue<windows.win32.system.variant.VARIANT>, pvarResults: CPointer<*>?): Int = checkHresult(abiIAzClientContext_7(ptr, bstrObjectName, varScopeNames, varOperations, varParameterNames, varParameterValues, varInterfaceNames, varInterfaceFlags, varInterfaces, pvarResults))
    fun AccessCheck(bstrObjectName: CValuesRef<*>?, varScopeNames: CValue<windows.win32.system.variant.VARIANT>, varOperations: CValue<windows.win32.system.variant.VARIANT>, varParameterNames: CValue<windows.win32.system.variant.VARIANT>, varParameterValues: CValue<windows.win32.system.variant.VARIANT>, varInterfaceNames: CValue<windows.win32.system.variant.VARIANT>, varInterfaceFlags: CValue<windows.win32.system.variant.VARIANT>, varInterfaces: CValue<windows.win32.system.variant.VARIANT>, pvarResults: CValuesRef<*>?): Int = memScoped { AccessCheck(bstrObjectName?.getPointer(this), varScopeNames, varOperations, varParameterNames, varParameterValues, varInterfaceNames, varInterfaceFlags, varInterfaces, pvarResults?.getPointer(this)) }
    fun GetBusinessRuleString(pbstrBusinessRuleString: CPointer<*>?): Int = checkHresult(abiIAzClientContext_8(ptr, pbstrBusinessRuleString))
    fun GetBusinessRuleString(pbstrBusinessRuleString: CValuesRef<*>?): Int = memScoped { GetBusinessRuleString(pbstrBusinessRuleString?.getPointer(this)) }
    fun get_UserDn(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_9(ptr, pbstrProp))
    fun get_UserDn(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserDn(pbstrProp?.getPointer(this)) }
    fun get_UserSamCompat(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_10(ptr, pbstrProp))
    fun get_UserSamCompat(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserSamCompat(pbstrProp?.getPointer(this)) }
    fun get_UserDisplay(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_11(ptr, pbstrProp))
    fun get_UserDisplay(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserDisplay(pbstrProp?.getPointer(this)) }
    fun get_UserGuid(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_12(ptr, pbstrProp))
    fun get_UserGuid(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserGuid(pbstrProp?.getPointer(this)) }
    fun get_UserCanonical(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_13(ptr, pbstrProp))
    fun get_UserCanonical(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserCanonical(pbstrProp?.getPointer(this)) }
    fun get_UserUpn(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_14(ptr, pbstrProp))
    fun get_UserUpn(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserUpn(pbstrProp?.getPointer(this)) }
    fun get_UserDnsSamCompat(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_15(ptr, pbstrProp))
    fun get_UserDnsSamCompat(pbstrProp: CValuesRef<*>?): Int = memScoped { get_UserDnsSamCompat(pbstrProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_16(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun GetRoles(bstrScopeName: CPointer<*>?, pvarRoleNames: CPointer<*>?): Int = checkHresult(abiIAzClientContext_17(ptr, bstrScopeName, pvarRoleNames))
    fun GetRoles(bstrScopeName: CValuesRef<*>?, pvarRoleNames: CValuesRef<*>?): Int = memScoped { GetRoles(bstrScopeName?.getPointer(this), pvarRoleNames?.getPointer(this)) }
    fun get_RoleForAccessCheck(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_18(ptr, pbstrProp))
    fun get_RoleForAccessCheck(pbstrProp: CValuesRef<*>?): Int = memScoped { get_RoleForAccessCheck(pbstrProp?.getPointer(this)) }
    fun put_RoleForAccessCheck(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzClientContext_19(ptr, bstrProp))
    fun put_RoleForAccessCheck(bstrProp: CValuesRef<*>?): Int = memScoped { put_RoleForAccessCheck(bstrProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeff1f00bu, 0x488au, 0x466du, 0xafd9a401c5f9eef5uL)
    }
}

interface IAzClientContextImpl : windows.win32.system.com.IDispatchImpl {
    fun GetBusinessRuleString(pbstrBusinessRuleString: COpaquePointer?): Int
    fun get_UserDn(pbstrProp: COpaquePointer?): Int
    fun get_UserSamCompat(pbstrProp: COpaquePointer?): Int
    fun get_UserDisplay(pbstrProp: COpaquePointer?): Int
    fun get_UserGuid(pbstrProp: COpaquePointer?): Int
    fun get_UserCanonical(pbstrProp: COpaquePointer?): Int
    fun get_UserUpn(pbstrProp: COpaquePointer?): Int
    fun get_UserDnsSamCompat(pbstrProp: COpaquePointer?): Int
    fun GetRoles(bstrScopeName: COpaquePointer?, pvarRoleNames: COpaquePointer?): Int
    fun get_RoleForAccessCheck(pbstrProp: COpaquePointer?): Int
    fun put_RoleForAccessCheck(bstrProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeff1f00bu, 0x488au, 0x466du, 0xafd9a401c5f9eef5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeff1f00bu, 0x488au, 0x466du, 0xafd9a401c5f9eef5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).GetBusinessRuleString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserDn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserSamCompat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserDisplay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserUpn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_UserDnsSamCompat(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).GetRoles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).get_RoleForAccessCheck(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContextImpl).put_RoleForAccessCheck(a0) } },
            ))
        }
    }
}

private fun abiIAzClientContext2_20(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIAzClientContext2_21(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAzClientContext2_22(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzClientContext2_23(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzClientContext2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzClientContext2(ptr: COpaquePointer) : IAzClientContext(ptr) {
    fun GetAssignedScopesPage(lOptions: Int, PageSize: Int, pvarCursor: CPointer<*>?, pvarScopeNames: CPointer<*>?): Int = checkHresult(abiIAzClientContext2_20(ptr, lOptions, PageSize, pvarCursor, pvarScopeNames))
    fun GetAssignedScopesPage(lOptions: Int, PageSize: Int, pvarCursor: CValuesRef<*>?, pvarScopeNames: CValuesRef<*>?): Int = memScoped { GetAssignedScopesPage(lOptions, PageSize, pvarCursor?.getPointer(this), pvarScopeNames?.getPointer(this)) }
    fun AddRoles(varRoles: CValue<windows.win32.system.variant.VARIANT>, bstrScopeName: CPointer<*>?): Int = checkHresult(abiIAzClientContext2_21(ptr, varRoles, bstrScopeName))
    fun AddRoles(varRoles: CValue<windows.win32.system.variant.VARIANT>, bstrScopeName: CValuesRef<*>?): Int = memScoped { AddRoles(varRoles, bstrScopeName?.getPointer(this)) }
    fun AddApplicationGroups(varApplicationGroups: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzClientContext2_22(ptr, varApplicationGroups))
    fun AddStringSids(varStringSids: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzClientContext2_23(ptr, varStringSids))
    fun put_LDAPQueryDN(bstrLDAPQueryDN: CPointer<*>?): Int = checkHresult(abiIAzClientContext2_24(ptr, bstrLDAPQueryDN))
    fun put_LDAPQueryDN(bstrLDAPQueryDN: CValuesRef<*>?): Int = memScoped { put_LDAPQueryDN(bstrLDAPQueryDN?.getPointer(this)) }
    fun get_LDAPQueryDN(pbstrLDAPQueryDN: CPointer<*>?): Int = checkHresult(abiIAzClientContext2_25(ptr, pbstrLDAPQueryDN))
    fun get_LDAPQueryDN(pbstrLDAPQueryDN: CValuesRef<*>?): Int = memScoped { get_LDAPQueryDN(pbstrLDAPQueryDN?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b0c92b8u, 0x208au, 0x488au, 0x8f81e4edb22111cduL)
    }
}

interface IAzClientContext2Impl : IAzClientContextImpl {
    fun GetAssignedScopesPage(lOptions: Int, PageSize: Int, pvarCursor: COpaquePointer?, pvarScopeNames: COpaquePointer?): Int
    fun put_LDAPQueryDN(bstrLDAPQueryDN: COpaquePointer?): Int
    fun get_LDAPQueryDN(pbstrLDAPQueryDN: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b0c92b8u, 0x208au, 0x488au, 0x8f81e4edb22111cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b0c92b8u, 0x208au, 0x488au, 0x8f81e4edb22111cduL), guidOf(0xeff1f00bu, 0x488au, 0x466du, 0xafd9a401c5f9eef5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).GetBusinessRuleString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserDn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserSamCompat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserDisplay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserUpn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_UserDnsSamCompat(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).GetRoles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_RoleForAccessCheck(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).put_RoleForAccessCheck(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).GetAssignedScopesPage(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).put_LDAPQueryDN(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext2Impl).get_LDAPQueryDN(a0) } },
            ))
        }
    }
}

private fun abiIAzClientContext3_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIAzClientContext3_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAzClientContext3_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzClientContext3_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzClientContext3_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext3_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzClientContext3_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIAzClientContext3_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzClientContext3(ptr: COpaquePointer) : IAzClientContext2(ptr) {
    fun AccessCheck2(bstrObjectName: CPointer<*>?, bstrScopeName: CPointer<*>?, lOperation: Int, plResult: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_26(ptr, bstrObjectName, bstrScopeName, lOperation, plResult))
    fun AccessCheck2(bstrObjectName: CValuesRef<*>?, bstrScopeName: CValuesRef<*>?, lOperation: Int, plResult: CValuesRef<*>?): Int = memScoped { AccessCheck2(bstrObjectName?.getPointer(this), bstrScopeName?.getPointer(this), lOperation, plResult?.getPointer(this)) }
    fun IsInRoleAssignment(bstrScopeName: CPointer<*>?, bstrRoleName: CPointer<*>?, pbIsInRole: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_27(ptr, bstrScopeName, bstrRoleName, pbIsInRole))
    fun IsInRoleAssignment(bstrScopeName: CValuesRef<*>?, bstrRoleName: CValuesRef<*>?, pbIsInRole: CValuesRef<*>?): Int = memScoped { IsInRoleAssignment(bstrScopeName?.getPointer(this), bstrRoleName?.getPointer(this), pbIsInRole?.getPointer(this)) }
    fun GetOperations(bstrScopeName: CPointer<*>?, ppOperationCollection: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_28(ptr, bstrScopeName, ppOperationCollection))
    fun GetOperations(bstrScopeName: CValuesRef<*>?, ppOperationCollection: CValuesRef<*>?): Int = memScoped { GetOperations(bstrScopeName?.getPointer(this), ppOperationCollection?.getPointer(this)) }
    fun GetTasks(bstrScopeName: CPointer<*>?, ppTaskCollection: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_29(ptr, bstrScopeName, ppTaskCollection))
    fun GetTasks(bstrScopeName: CValuesRef<*>?, ppTaskCollection: CValuesRef<*>?): Int = memScoped { GetTasks(bstrScopeName?.getPointer(this), ppTaskCollection?.getPointer(this)) }
    fun get_BizRuleParameters(ppBizRuleParam: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_30(ptr, ppBizRuleParam))
    fun get_BizRuleParameters(ppBizRuleParam: CValuesRef<*>?): Int = memScoped { get_BizRuleParameters(ppBizRuleParam?.getPointer(this)) }
    fun get_BizRuleInterfaces(ppBizRuleInterfaces: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_31(ptr, ppBizRuleInterfaces))
    fun get_BizRuleInterfaces(ppBizRuleInterfaces: CValuesRef<*>?): Int = memScoped { get_BizRuleInterfaces(ppBizRuleInterfaces?.getPointer(this)) }
    fun GetGroups(bstrScopeName: CPointer<*>?, ulOptions: UInt, pGroupArray: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_32(ptr, bstrScopeName, ulOptions, pGroupArray))
    fun GetGroups(bstrScopeName: CValuesRef<*>?, ulOptions: UInt, pGroupArray: CValuesRef<*>?): Int = memScoped { GetGroups(bstrScopeName?.getPointer(this), ulOptions, pGroupArray?.getPointer(this)) }
    fun get_Sids(pStringSidArray: CPointer<*>?): Int = checkHresult(abiIAzClientContext3_33(ptr, pStringSidArray))
    fun get_Sids(pStringSidArray: CValuesRef<*>?): Int = memScoped { get_Sids(pStringSidArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11894fdeu, 0x1debu, 0x4b4bu, 0x89076d1cda1f5d4fuL)
    }
}

interface IAzClientContext3Impl : IAzClientContext2Impl {
    fun AccessCheck2(bstrObjectName: COpaquePointer?, bstrScopeName: COpaquePointer?, lOperation: Int, plResult: COpaquePointer?): Int
    fun IsInRoleAssignment(bstrScopeName: COpaquePointer?, bstrRoleName: COpaquePointer?, pbIsInRole: COpaquePointer?): Int
    fun GetOperations(bstrScopeName: COpaquePointer?, ppOperationCollection: COpaquePointer?): Int
    fun GetTasks(bstrScopeName: COpaquePointer?, ppTaskCollection: COpaquePointer?): Int
    fun get_BizRuleParameters(ppBizRuleParam: COpaquePointer?): Int
    fun get_BizRuleInterfaces(ppBizRuleInterfaces: COpaquePointer?): Int
    fun GetGroups(bstrScopeName: COpaquePointer?, ulOptions: UInt, pGroupArray: COpaquePointer?): Int
    fun get_Sids(pStringSidArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11894fdeu, 0x1debu, 0x4b4bu, 0x89076d1cda1f5d4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11894fdeu, 0x1debu, 0x4b4bu, 0x89076d1cda1f5d4fuL), guidOf(0x2b0c92b8u, 0x208au, 0x488au, 0x8f81e4edb22111cduL), guidOf(0xeff1f00bu, 0x488au, 0x466du, 0xafd9a401c5f9eef5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetBusinessRuleString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserDn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserSamCompat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserDisplay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserUpn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_UserDnsSamCompat(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetRoles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_RoleForAccessCheck(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).put_RoleForAccessCheck(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetAssignedScopesPage(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).put_LDAPQueryDN(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_LDAPQueryDN(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).AccessCheck2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).IsInRoleAssignment(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetOperations(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetTasks(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_BizRuleParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_BizRuleInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).GetGroups(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzClientContext3Impl).get_Sids(a0) } },
            ))
        }
    }
}

private fun abiIAzNameResolver_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAzNameResolver_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2)) }

open class IAzNameResolver(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun NameFromSid(bstrSid: CPointer<*>?, pSidType: CPointer<*>?, pbstrName: CPointer<*>?): Int = checkHresult(abiIAzNameResolver_7(ptr, bstrSid, pSidType, pbstrName))
    fun NameFromSid(bstrSid: CValuesRef<*>?, pSidType: CValuesRef<*>?, pbstrName: CValuesRef<*>?): Int = memScoped { NameFromSid(bstrSid?.getPointer(this), pSidType?.getPointer(this), pbstrName?.getPointer(this)) }
    fun NamesFromSids(vSids: CValue<windows.win32.system.variant.VARIANT>, pvSidTypes: CPointer<*>?, pvNames: CPointer<*>?): Int = checkHresult(abiIAzNameResolver_8(ptr, vSids, pvSidTypes, pvNames))
    fun NamesFromSids(vSids: CValue<windows.win32.system.variant.VARIANT>, pvSidTypes: CValuesRef<*>?, pvNames: CValuesRef<*>?): Int = memScoped { NamesFromSids(vSids, pvSidTypes?.getPointer(this), pvNames?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x504d0f15u, 0x73e2u, 0x43dfu, 0xa870a64f40714f53uL)
    }
}

interface IAzNameResolverImpl : windows.win32.system.com.IDispatchImpl {
    fun NameFromSid(bstrSid: COpaquePointer?, pSidType: COpaquePointer?, pbstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x504d0f15u, 0x73e2u, 0x43dfu, 0xa870a64f40714f53uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x504d0f15u, 0x73e2u, 0x43dfu, 0xa870a64f40714f53uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzNameResolverImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzNameResolverImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzNameResolverImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzNameResolverImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAzNameResolverImpl).NameFromSid(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIAzObjectPicker_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAzObjectPicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzObjectPicker(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetPrincipals(hParentWnd: CPointer<*>?, bstrTitle: CPointer<*>?, pvSidTypes: CPointer<*>?, pvNames: CPointer<*>?, pvSids: CPointer<*>?): Int = checkHresult(abiIAzObjectPicker_7(ptr, hParentWnd, bstrTitle, pvSidTypes, pvNames, pvSids))
    fun GetPrincipals(hParentWnd: CValuesRef<*>?, bstrTitle: CValuesRef<*>?, pvSidTypes: CValuesRef<*>?, pvNames: CValuesRef<*>?, pvSids: CValuesRef<*>?): Int = memScoped { GetPrincipals(hParentWnd?.getPointer(this), bstrTitle?.getPointer(this), pvSidTypes?.getPointer(this), pvNames?.getPointer(this), pvSids?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzObjectPicker_8(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63130a48u, 0x699au, 0x42d8u, 0xbf01c62ac3fb79f9uL)
    }
}

interface IAzObjectPickerImpl : windows.win32.system.com.IDispatchImpl {
    fun GetPrincipals(hParentWnd: COpaquePointer?, bstrTitle: COpaquePointer?, pvSidTypes: COpaquePointer?, pvNames: COpaquePointer?, pvSids: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63130a48u, 0x699au, 0x42d8u, 0xbf01c62ac3fb79f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63130a48u, 0x699au, 0x42d8u, 0xbf01c62ac3fb79f9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzObjectPickerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzObjectPickerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzObjectPickerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzObjectPickerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAzObjectPickerImpl).GetPrincipals(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzObjectPickerImpl).get_Name(a0) } },
            ))
        }
    }
}

private fun abiIAzOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzOperation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperation_16(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzOperation_17(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzOperation_18(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IAzOperation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzOperation_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIAzOperation_8(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzOperation_9(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzOperation_10(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_ApplicationData(pbstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzOperation_11(ptr, pbstrApplicationData))
    fun get_ApplicationData(pbstrApplicationData: CValuesRef<*>?): Int = memScoped { get_ApplicationData(pbstrApplicationData?.getPointer(this)) }
    fun put_ApplicationData(bstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzOperation_12(ptr, bstrApplicationData))
    fun put_ApplicationData(bstrApplicationData: CValuesRef<*>?): Int = memScoped { put_ApplicationData(bstrApplicationData?.getPointer(this)) }
    fun get_OperationID(plProp: CPointer<*>?): Int = checkHresult(abiIAzOperation_13(ptr, plProp))
    fun get_OperationID(plProp: CValuesRef<*>?): Int = memScoped { get_OperationID(plProp?.getPointer(this)) }
    fun put_OperationID(lProp: Int): Int = checkHresult(abiIAzOperation_14(ptr, lProp))
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzOperation_15(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzOperation_16(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzOperation_17(ptr, lPropId, varProp, varReserved))
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzOperation_18(ptr, lFlags, varReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e56b24fu, 0xea01u, 0x4d61u, 0xbe44c49b5e4eaf74uL)
    }
}

interface IAzOperationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_ApplicationData(pbstrApplicationData: COpaquePointer?): Int
    fun put_ApplicationData(bstrApplicationData: COpaquePointer?): Int
    fun get_OperationID(plProp: COpaquePointer?): Int
    fun put_OperationID(lProp: Int): Int
    fun get_Writable(pfProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e56b24fu, 0xea01u, 0x4d61u, 0xbe44c49b5e4eaf74uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e56b24fu, 0xea01u, 0x4d61u, 0xbe44c49b5e4eaf74uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).get_OperationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzOperationImpl).put_OperationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationImpl).get_Writable(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAzOperation2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IAzOperation2(ptr: COpaquePointer) : IAzOperation(ptr) {
    fun RoleAssignments(bstrScopeName: CPointer<*>?, bRecursive: Short, ppRoleAssignments: CPointer<*>?): Int = checkHresult(abiIAzOperation2_19(ptr, bstrScopeName, bRecursive, ppRoleAssignments))
    fun RoleAssignments(bstrScopeName: CValuesRef<*>?, bRecursive: Short, ppRoleAssignments: CValuesRef<*>?): Int = memScoped { RoleAssignments(bstrScopeName?.getPointer(this), bRecursive, ppRoleAssignments?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f5ea01fu, 0x44a2u, 0x4184u, 0x9c48a75b4dcc8cccuL)
    }
}

interface IAzOperation2Impl : IAzOperationImpl {
    fun RoleAssignments(bstrScopeName: COpaquePointer?, bRecursive: Short, ppRoleAssignments: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f5ea01fu, 0x44a2u, 0x4184u, 0x9c48a75b4dcc8cccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f5ea01fu, 0x44a2u, 0x4184u, 0x9c48a75b4dcc8cccuL), guidOf(0x5e56b24fu, 0xea01u, 0x4d61u, 0xbe44c49b5e4eaf74uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).get_OperationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzOperation2Impl).put_OperationID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).get_Writable(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IAzOperation2Impl).RoleAssignments(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAzOperations_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzOperations_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzOperations_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzOperations(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzOperations_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzOperations_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzOperations_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90ef9c07u, 0x9706u, 0x49d9u, 0xaf800438a5f3ec35uL)
    }
}

interface IAzOperationsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90ef9c07u, 0x9706u, 0x49d9u, 0xaf800438a5f3ec35uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90ef9c07u, 0x9706u, 0x49d9u, 0xaf800438a5f3ec35uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzOperationsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzPrincipalLocator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzPrincipalLocator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzPrincipalLocator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_NameResolver(ppNameResolver: CPointer<*>?): Int = checkHresult(abiIAzPrincipalLocator_7(ptr, ppNameResolver))
    fun get_NameResolver(ppNameResolver: CValuesRef<*>?): Int = memScoped { get_NameResolver(ppNameResolver?.getPointer(this)) }
    fun get_ObjectPicker(ppObjectPicker: CPointer<*>?): Int = checkHresult(abiIAzPrincipalLocator_8(ptr, ppObjectPicker))
    fun get_ObjectPicker(ppObjectPicker: CValuesRef<*>?): Int = memScoped { get_ObjectPicker(ppObjectPicker?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5c3507du, 0xad6au, 0x4992u, 0x9c7f74ab480b44ccuL)
    }
}

interface IAzPrincipalLocatorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_NameResolver(ppNameResolver: COpaquePointer?): Int
    fun get_ObjectPicker(ppObjectPicker: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5c3507du, 0xad6au, 0x4992u, 0x9c7f74ab480b44ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5c3507du, 0xad6au, 0x4992u, 0x9c7f74ab480b44ccuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzPrincipalLocatorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzPrincipalLocatorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzPrincipalLocatorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzPrincipalLocatorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzPrincipalLocatorImpl).get_NameResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzPrincipalLocatorImpl).get_ObjectPicker(a0) } },
            ))
        }
    }
}

private fun abiIAzRole_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_22(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzRole_23(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRole_28(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_29(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_30(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzRole_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzRole(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzRole_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIAzRole_8(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzRole_9(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzRole_10(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_ApplicationData(pbstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzRole_11(ptr, pbstrApplicationData))
    fun get_ApplicationData(pbstrApplicationData: CValuesRef<*>?): Int = memScoped { get_ApplicationData(pbstrApplicationData?.getPointer(this)) }
    fun put_ApplicationData(bstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzRole_12(ptr, bstrApplicationData))
    fun put_ApplicationData(bstrApplicationData: CValuesRef<*>?): Int = memScoped { put_ApplicationData(bstrApplicationData?.getPointer(this)) }
    fun AddAppMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_13(ptr, bstrProp, varReserved))
    fun AddAppMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddAppMember(bstrProp?.getPointer(this), varReserved) }
    fun DeleteAppMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_14(ptr, bstrProp, varReserved))
    fun DeleteAppMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteAppMember(bstrProp?.getPointer(this), varReserved) }
    fun AddTask(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_15(ptr, bstrProp, varReserved))
    fun AddTask(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddTask(bstrProp?.getPointer(this), varReserved) }
    fun DeleteTask(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_16(ptr, bstrProp, varReserved))
    fun DeleteTask(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteTask(bstrProp?.getPointer(this), varReserved) }
    fun AddOperation(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_17(ptr, bstrProp, varReserved))
    fun AddOperation(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddOperation(bstrProp?.getPointer(this), varReserved) }
    fun DeleteOperation(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_18(ptr, bstrProp, varReserved))
    fun DeleteOperation(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteOperation(bstrProp?.getPointer(this), varReserved) }
    fun AddMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_19(ptr, bstrProp, varReserved))
    fun AddMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddMember(bstrProp?.getPointer(this), varReserved) }
    fun DeleteMember(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_20(ptr, bstrProp, varReserved))
    fun DeleteMember(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteMember(bstrProp?.getPointer(this), varReserved) }
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzRole_21(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzRole_22(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_23(ptr, lPropId, varProp, varReserved))
    fun get_AppMembers(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzRole_24(ptr, pvarProp))
    fun get_AppMembers(pvarProp: CValuesRef<*>?): Int = memScoped { get_AppMembers(pvarProp?.getPointer(this)) }
    fun get_Members(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzRole_25(ptr, pvarProp))
    fun get_Members(pvarProp: CValuesRef<*>?): Int = memScoped { get_Members(pvarProp?.getPointer(this)) }
    fun get_Operations(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzRole_26(ptr, pvarProp))
    fun get_Operations(pvarProp: CValuesRef<*>?): Int = memScoped { get_Operations(pvarProp?.getPointer(this)) }
    fun get_Tasks(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzRole_27(ptr, pvarProp))
    fun get_Tasks(pvarProp: CValuesRef<*>?): Int = memScoped { get_Tasks(pvarProp?.getPointer(this)) }
    fun AddPropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_28(ptr, lPropId, varProp, varReserved))
    fun DeletePropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_29(ptr, lPropId, varProp, varReserved))
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_30(ptr, lFlags, varReserved))
    fun AddMemberName(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_31(ptr, bstrProp, varReserved))
    fun AddMemberName(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddMemberName(bstrProp?.getPointer(this), varReserved) }
    fun DeleteMemberName(bstrProp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzRole_32(ptr, bstrProp, varReserved))
    fun DeleteMemberName(bstrProp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteMemberName(bstrProp?.getPointer(this), varReserved) }
    fun get_MembersName(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzRole_33(ptr, pvarProp))
    fun get_MembersName(pvarProp: CValuesRef<*>?): Int = memScoped { get_MembersName(pvarProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x859e0d8du, 0x62d7u, 0x41d8u, 0xa034c0cd5d43fdfauL)
    }
}

interface IAzRoleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_ApplicationData(pbstrApplicationData: COpaquePointer?): Int
    fun put_ApplicationData(bstrApplicationData: COpaquePointer?): Int
    fun get_Writable(pfProp: COpaquePointer?): Int
    fun get_AppMembers(pvarProp: COpaquePointer?): Int
    fun get_Members(pvarProp: COpaquePointer?): Int
    fun get_Operations(pvarProp: COpaquePointer?): Int
    fun get_Tasks(pvarProp: COpaquePointer?): Int
    fun get_MembersName(pvarProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x859e0d8du, 0x62d7u, 0x41d8u, 0xa034c0cd5d43fdfauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x859e0d8du, 0x62d7u, 0x41d8u, 0xa034c0cd5d43fdfauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).put_ApplicationData(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_Writable(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_AppMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_Operations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleImpl).get_MembersName(a0) } },
            ))
        }
    }
}

private fun abiIAzRoleAssignment_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleAssignment_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleAssignment_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleAssignment_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzRoleAssignment(ptr: COpaquePointer) : IAzRole(ptr) {
    fun AddRoleDefinition(bstrRoleDefinition: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignment_34(ptr, bstrRoleDefinition))
    fun AddRoleDefinition(bstrRoleDefinition: CValuesRef<*>?): Int = memScoped { AddRoleDefinition(bstrRoleDefinition?.getPointer(this)) }
    fun DeleteRoleDefinition(bstrRoleDefinition: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignment_35(ptr, bstrRoleDefinition))
    fun DeleteRoleDefinition(bstrRoleDefinition: CValuesRef<*>?): Int = memScoped { DeleteRoleDefinition(bstrRoleDefinition?.getPointer(this)) }
    fun get_RoleDefinitions(ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignment_36(ptr, ppRoleDefinitions))
    fun get_RoleDefinitions(ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { get_RoleDefinitions(ppRoleDefinitions?.getPointer(this)) }
    fun get_Scope(ppScope: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignment_37(ptr, ppScope))
    fun get_Scope(ppScope: CValuesRef<*>?): Int = memScoped { get_Scope(ppScope?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55647d31u, 0xd5au, 0x4fa3u, 0xb4ac2b5f9ad5ab76uL)
    }
}

interface IAzRoleAssignmentImpl : IAzRoleImpl {
    fun AddRoleDefinition(bstrRoleDefinition: COpaquePointer?): Int
    fun DeleteRoleDefinition(bstrRoleDefinition: COpaquePointer?): Int
    fun get_RoleDefinitions(ppRoleDefinitions: COpaquePointer?): Int
    fun get_Scope(ppScope: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55647d31u, 0xd5au, 0x4fa3u, 0xb4ac2b5f9ad5ab76uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55647d31u, 0xd5au, 0x4fa3u, 0xb4ac2b5f9ad5ab76uL), guidOf(0x859e0d8du, 0x62d7u, 0x41d8u, 0xa034c0cd5d43fdfauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).put_ApplicationData(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Writable(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_AppMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Operations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_MembersName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).AddRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).DeleteRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_RoleDefinitions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentImpl).get_Scope(a0) } },
            ))
        }
    }
}

private fun abiIAzRoleAssignments_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzRoleAssignments_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleAssignments_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzRoleAssignments(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignments_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignments_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzRoleAssignments_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c80b900u, 0xfcebu, 0x4d73u, 0xa0f4c83b0bbf2481uL)
    }
}

interface IAzRoleAssignmentsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c80b900u, 0xfcebu, 0x4d73u, 0xa0f4c83b0bbf2481uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c80b900u, 0xfcebu, 0x4d73u, 0xa0f4c83b0bbf2481uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleAssignmentsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzRoleDefinition_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIAzRoleDefinition_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleDefinition_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleDefinition_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzRoleDefinition(ptr: COpaquePointer) : IAzTask(ptr) {
    fun RoleAssignments(bstrScopeName: CPointer<*>?, bRecursive: Short, ppRoleAssignments: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinition_33(ptr, bstrScopeName, bRecursive, ppRoleAssignments))
    fun RoleAssignments(bstrScopeName: CValuesRef<*>?, bRecursive: Short, ppRoleAssignments: CValuesRef<*>?): Int = memScoped { RoleAssignments(bstrScopeName?.getPointer(this), bRecursive, ppRoleAssignments?.getPointer(this)) }
    fun AddRoleDefinition(bstrRoleDefinition: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinition_34(ptr, bstrRoleDefinition))
    fun AddRoleDefinition(bstrRoleDefinition: CValuesRef<*>?): Int = memScoped { AddRoleDefinition(bstrRoleDefinition?.getPointer(this)) }
    fun DeleteRoleDefinition(bstrRoleDefinition: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinition_35(ptr, bstrRoleDefinition))
    fun DeleteRoleDefinition(bstrRoleDefinition: CValuesRef<*>?): Int = memScoped { DeleteRoleDefinition(bstrRoleDefinition?.getPointer(this)) }
    fun get_RoleDefinitions(ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinition_36(ptr, ppRoleDefinitions))
    fun get_RoleDefinitions(ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { get_RoleDefinitions(ppRoleDefinitions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd97fcea1u, 0x2599u, 0x44f1u, 0x9fc358e9fbe09466uL)
    }
}

interface IAzRoleDefinitionImpl : IAzTaskImpl {
    fun RoleAssignments(bstrScopeName: COpaquePointer?, bRecursive: Short, ppRoleAssignments: COpaquePointer?): Int
    fun AddRoleDefinition(bstrRoleDefinition: COpaquePointer?): Int
    fun DeleteRoleDefinition(bstrRoleDefinition: COpaquePointer?): Int
    fun get_RoleDefinitions(ppRoleDefinitions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd97fcea1u, 0x2599u, 0x44f1u, 0x9fc358e9fbe09466uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd97fcea1u, 0x2599u, 0x44f1u, 0x9fc358e9fbe09466uL), guidOf(0xcb94e592u, 0x2e0eu, 0x4a6cu, 0xa336b89a6dc1e388uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).put_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).put_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).put_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_IsRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzRoleDefinitionImpl).put_IsRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_Operations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).RoleAssignments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).AddRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).DeleteRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionImpl).get_RoleDefinitions(a0) } },
            ))
        }
    }
}

private fun abiIAzRoleDefinitions_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzRoleDefinitions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoleDefinitions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzRoleDefinitions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinitions_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinitions_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzRoleDefinitions_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x881f25a5u, 0xd755u, 0x4550u, 0x957ad503a3b34001uL)
    }
}

interface IAzRoleDefinitionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x881f25a5u, 0xd755u, 0x4550u, 0x957ad503a3b34001uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x881f25a5u, 0xd755u, 0x4550u, 0x957ad503a3b34001uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRoleDefinitionsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzRoles_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzRoles_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzRoles_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzRoles(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzRoles_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzRoles_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzRoles_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95e0f119u, 0x13b4u, 0x4daeu, 0xb65f2f7d60d822e4uL)
    }
}

interface IAzRolesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95e0f119u, 0x13b4u, 0x4daeu, 0xb65f2f7d60d822e4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95e0f119u, 0x13b4u, 0x4daeu, 0xb65f2f7d60d822e4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzRolesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzScope_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_14(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_15(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_16(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_17(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzScope_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_36(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 41).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzScope_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IAzScope(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzScope_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIAzScope_8(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzScope_9(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzScope_10(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_ApplicationData(pbstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzScope_11(ptr, pbstrApplicationData))
    fun get_ApplicationData(pbstrApplicationData: CValuesRef<*>?): Int = memScoped { get_ApplicationData(pbstrApplicationData?.getPointer(this)) }
    fun put_ApplicationData(bstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzScope_12(ptr, bstrApplicationData))
    fun put_ApplicationData(bstrApplicationData: CValuesRef<*>?): Int = memScoped { put_ApplicationData(bstrApplicationData?.getPointer(this)) }
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzScope_13(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzScope_14(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_15(ptr, lPropId, varProp, varReserved))
    fun AddPropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_16(ptr, lPropId, varProp, varReserved))
    fun DeletePropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_17(ptr, lPropId, varProp, varReserved))
    fun get_PolicyAdministrators(pvarAdmins: CPointer<*>?): Int = checkHresult(abiIAzScope_18(ptr, pvarAdmins))
    fun get_PolicyAdministrators(pvarAdmins: CValuesRef<*>?): Int = memScoped { get_PolicyAdministrators(pvarAdmins?.getPointer(this)) }
    fun get_PolicyReaders(pvarReaders: CPointer<*>?): Int = checkHresult(abiIAzScope_19(ptr, pvarReaders))
    fun get_PolicyReaders(pvarReaders: CValuesRef<*>?): Int = memScoped { get_PolicyReaders(pvarReaders?.getPointer(this)) }
    fun AddPolicyAdministrator(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_20(ptr, bstrAdmin, varReserved))
    fun AddPolicyAdministrator(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyAdministrator(bstrAdmin?.getPointer(this), varReserved) }
    fun DeletePolicyAdministrator(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_21(ptr, bstrAdmin, varReserved))
    fun DeletePolicyAdministrator(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyAdministrator(bstrAdmin?.getPointer(this), varReserved) }
    fun AddPolicyReader(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_22(ptr, bstrReader, varReserved))
    fun AddPolicyReader(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyReader(bstrReader?.getPointer(this), varReserved) }
    fun DeletePolicyReader(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_23(ptr, bstrReader, varReserved))
    fun DeletePolicyReader(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyReader(bstrReader?.getPointer(this), varReserved) }
    fun get_ApplicationGroups(ppGroupCollection: CPointer<*>?): Int = checkHresult(abiIAzScope_24(ptr, ppGroupCollection))
    fun get_ApplicationGroups(ppGroupCollection: CValuesRef<*>?): Int = memScoped { get_ApplicationGroups(ppGroupCollection?.getPointer(this)) }
    fun OpenApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CPointer<*>?): Int = checkHresult(abiIAzScope_25(ptr, bstrGroupName, varReserved, ppGroup))
    fun OpenApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CValuesRef<*>?): Int = memScoped { OpenApplicationGroup(bstrGroupName?.getPointer(this), varReserved, ppGroup?.getPointer(this)) }
    fun CreateApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CPointer<*>?): Int = checkHresult(abiIAzScope_26(ptr, bstrGroupName, varReserved, ppGroup))
    fun CreateApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppGroup: CValuesRef<*>?): Int = memScoped { CreateApplicationGroup(bstrGroupName?.getPointer(this), varReserved, ppGroup?.getPointer(this)) }
    fun DeleteApplicationGroup(bstrGroupName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_27(ptr, bstrGroupName, varReserved))
    fun DeleteApplicationGroup(bstrGroupName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteApplicationGroup(bstrGroupName?.getPointer(this), varReserved) }
    fun get_Roles(ppRoleCollection: CPointer<*>?): Int = checkHresult(abiIAzScope_28(ptr, ppRoleCollection))
    fun get_Roles(ppRoleCollection: CValuesRef<*>?): Int = memScoped { get_Roles(ppRoleCollection?.getPointer(this)) }
    fun OpenRole(bstrRoleName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CPointer<*>?): Int = checkHresult(abiIAzScope_29(ptr, bstrRoleName, varReserved, ppRole))
    fun OpenRole(bstrRoleName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CValuesRef<*>?): Int = memScoped { OpenRole(bstrRoleName?.getPointer(this), varReserved, ppRole?.getPointer(this)) }
    fun CreateRole(bstrRoleName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CPointer<*>?): Int = checkHresult(abiIAzScope_30(ptr, bstrRoleName, varReserved, ppRole))
    fun CreateRole(bstrRoleName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppRole: CValuesRef<*>?): Int = memScoped { CreateRole(bstrRoleName?.getPointer(this), varReserved, ppRole?.getPointer(this)) }
    fun DeleteRole(bstrRoleName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_31(ptr, bstrRoleName, varReserved))
    fun DeleteRole(bstrRoleName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteRole(bstrRoleName?.getPointer(this), varReserved) }
    fun get_Tasks(ppTaskCollection: CPointer<*>?): Int = checkHresult(abiIAzScope_32(ptr, ppTaskCollection))
    fun get_Tasks(ppTaskCollection: CValuesRef<*>?): Int = memScoped { get_Tasks(ppTaskCollection?.getPointer(this)) }
    fun OpenTask(bstrTaskName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CPointer<*>?): Int = checkHresult(abiIAzScope_33(ptr, bstrTaskName, varReserved, ppTask))
    fun OpenTask(bstrTaskName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CValuesRef<*>?): Int = memScoped { OpenTask(bstrTaskName?.getPointer(this), varReserved, ppTask?.getPointer(this)) }
    fun CreateTask(bstrTaskName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CPointer<*>?): Int = checkHresult(abiIAzScope_34(ptr, bstrTaskName, varReserved, ppTask))
    fun CreateTask(bstrTaskName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>, ppTask: CValuesRef<*>?): Int = memScoped { CreateTask(bstrTaskName?.getPointer(this), varReserved, ppTask?.getPointer(this)) }
    fun DeleteTask(bstrTaskName: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_35(ptr, bstrTaskName, varReserved))
    fun DeleteTask(bstrTaskName: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteTask(bstrTaskName?.getPointer(this), varReserved) }
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_36(ptr, lFlags, varReserved))
    fun get_CanBeDelegated(pfProp: CPointer<*>?): Int = checkHresult(abiIAzScope_37(ptr, pfProp))
    fun get_CanBeDelegated(pfProp: CValuesRef<*>?): Int = memScoped { get_CanBeDelegated(pfProp?.getPointer(this)) }
    fun get_BizrulesWritable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzScope_38(ptr, pfProp))
    fun get_BizrulesWritable(pfProp: CValuesRef<*>?): Int = memScoped { get_BizrulesWritable(pfProp?.getPointer(this)) }
    fun get_PolicyAdministratorsName(pvarAdmins: CPointer<*>?): Int = checkHresult(abiIAzScope_39(ptr, pvarAdmins))
    fun get_PolicyAdministratorsName(pvarAdmins: CValuesRef<*>?): Int = memScoped { get_PolicyAdministratorsName(pvarAdmins?.getPointer(this)) }
    fun get_PolicyReadersName(pvarReaders: CPointer<*>?): Int = checkHresult(abiIAzScope_40(ptr, pvarReaders))
    fun get_PolicyReadersName(pvarReaders: CValuesRef<*>?): Int = memScoped { get_PolicyReadersName(pvarReaders?.getPointer(this)) }
    fun AddPolicyAdministratorName(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_41(ptr, bstrAdmin, varReserved))
    fun AddPolicyAdministratorName(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyAdministratorName(bstrAdmin?.getPointer(this), varReserved) }
    fun DeletePolicyAdministratorName(bstrAdmin: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_42(ptr, bstrAdmin, varReserved))
    fun DeletePolicyAdministratorName(bstrAdmin: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyAdministratorName(bstrAdmin?.getPointer(this), varReserved) }
    fun AddPolicyReaderName(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_43(ptr, bstrReader, varReserved))
    fun AddPolicyReaderName(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddPolicyReaderName(bstrReader?.getPointer(this), varReserved) }
    fun DeletePolicyReaderName(bstrReader: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzScope_44(ptr, bstrReader, varReserved))
    fun DeletePolicyReaderName(bstrReader: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeletePolicyReaderName(bstrReader?.getPointer(this), varReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe52487u, 0xe08du, 0x4514u, 0xb62e877d5645f5abuL)
    }
}

interface IAzScopeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_ApplicationData(pbstrApplicationData: COpaquePointer?): Int
    fun put_ApplicationData(bstrApplicationData: COpaquePointer?): Int
    fun get_Writable(pfProp: COpaquePointer?): Int
    fun get_PolicyAdministrators(pvarAdmins: COpaquePointer?): Int
    fun get_PolicyReaders(pvarReaders: COpaquePointer?): Int
    fun get_ApplicationGroups(ppGroupCollection: COpaquePointer?): Int
    fun get_Roles(ppRoleCollection: COpaquePointer?): Int
    fun get_Tasks(ppTaskCollection: COpaquePointer?): Int
    fun get_CanBeDelegated(pfProp: COpaquePointer?): Int
    fun get_BizrulesWritable(pfProp: COpaquePointer?): Int
    fun get_PolicyAdministratorsName(pvarAdmins: COpaquePointer?): Int
    fun get_PolicyReadersName(pvarReaders: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe52487u, 0xe08du, 0x4514u, 0xb62e877d5645f5abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe52487u, 0xe08du, 0x4514u, 0xb62e877d5645f5abuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_Roles(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_CanBeDelegated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_BizrulesWritable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopeImpl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAzScope2_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope2_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzScope2_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzScope2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope2_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScope2_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzScope2_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAzScope2_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzScope2(ptr: COpaquePointer) : IAzScope(ptr) {
    fun get_RoleDefinitions(ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzScope2_45(ptr, ppRoleDefinitions))
    fun get_RoleDefinitions(ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { get_RoleDefinitions(ppRoleDefinitions?.getPointer(this)) }
    fun CreateRoleDefinition(bstrRoleDefinitionName: CPointer<*>?, ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzScope2_46(ptr, bstrRoleDefinitionName, ppRoleDefinitions))
    fun CreateRoleDefinition(bstrRoleDefinitionName: CValuesRef<*>?, ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { CreateRoleDefinition(bstrRoleDefinitionName?.getPointer(this), ppRoleDefinitions?.getPointer(this)) }
    fun OpenRoleDefinition(bstrRoleDefinitionName: CPointer<*>?, ppRoleDefinitions: CPointer<*>?): Int = checkHresult(abiIAzScope2_47(ptr, bstrRoleDefinitionName, ppRoleDefinitions))
    fun OpenRoleDefinition(bstrRoleDefinitionName: CValuesRef<*>?, ppRoleDefinitions: CValuesRef<*>?): Int = memScoped { OpenRoleDefinition(bstrRoleDefinitionName?.getPointer(this), ppRoleDefinitions?.getPointer(this)) }
    fun DeleteRoleDefinition(bstrRoleDefinitionName: CPointer<*>?): Int = checkHresult(abiIAzScope2_48(ptr, bstrRoleDefinitionName))
    fun DeleteRoleDefinition(bstrRoleDefinitionName: CValuesRef<*>?): Int = memScoped { DeleteRoleDefinition(bstrRoleDefinitionName?.getPointer(this)) }
    fun get_RoleAssignments(ppRoleAssignments: CPointer<*>?): Int = checkHresult(abiIAzScope2_49(ptr, ppRoleAssignments))
    fun get_RoleAssignments(ppRoleAssignments: CValuesRef<*>?): Int = memScoped { get_RoleAssignments(ppRoleAssignments?.getPointer(this)) }
    fun CreateRoleAssignment(bstrRoleAssignmentName: CPointer<*>?, ppRoleAssignment: CPointer<*>?): Int = checkHresult(abiIAzScope2_50(ptr, bstrRoleAssignmentName, ppRoleAssignment))
    fun CreateRoleAssignment(bstrRoleAssignmentName: CValuesRef<*>?, ppRoleAssignment: CValuesRef<*>?): Int = memScoped { CreateRoleAssignment(bstrRoleAssignmentName?.getPointer(this), ppRoleAssignment?.getPointer(this)) }
    fun OpenRoleAssignment(bstrRoleAssignmentName: CPointer<*>?, ppRoleAssignment: CPointer<*>?): Int = checkHresult(abiIAzScope2_51(ptr, bstrRoleAssignmentName, ppRoleAssignment))
    fun OpenRoleAssignment(bstrRoleAssignmentName: CValuesRef<*>?, ppRoleAssignment: CValuesRef<*>?): Int = memScoped { OpenRoleAssignment(bstrRoleAssignmentName?.getPointer(this), ppRoleAssignment?.getPointer(this)) }
    fun DeleteRoleAssignment(bstrRoleAssignmentName: CPointer<*>?): Int = checkHresult(abiIAzScope2_52(ptr, bstrRoleAssignmentName))
    fun DeleteRoleAssignment(bstrRoleAssignmentName: CValuesRef<*>?): Int = memScoped { DeleteRoleAssignment(bstrRoleAssignmentName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee9fe8c9u, 0xc9f3u, 0x40e2u, 0xaa12d1d8599727fduL)
    }
}

interface IAzScope2Impl : IAzScopeImpl {
    fun get_RoleDefinitions(ppRoleDefinitions: COpaquePointer?): Int
    fun CreateRoleDefinition(bstrRoleDefinitionName: COpaquePointer?, ppRoleDefinitions: COpaquePointer?): Int
    fun OpenRoleDefinition(bstrRoleDefinitionName: COpaquePointer?, ppRoleDefinitions: COpaquePointer?): Int
    fun DeleteRoleDefinition(bstrRoleDefinitionName: COpaquePointer?): Int
    fun get_RoleAssignments(ppRoleAssignments: COpaquePointer?): Int
    fun CreateRoleAssignment(bstrRoleAssignmentName: COpaquePointer?, ppRoleAssignment: COpaquePointer?): Int
    fun OpenRoleAssignment(bstrRoleAssignmentName: COpaquePointer?, ppRoleAssignment: COpaquePointer?): Int
    fun DeleteRoleAssignment(bstrRoleAssignmentName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee9fe8c9u, 0xc9f3u, 0x40e2u, 0xaa12d1d8599727fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee9fe8c9u, 0xc9f3u, 0x40e2u, 0xaa12d1d8599727fduL), guidOf(0xe52487u, 0xe08du, 0x4514u, 0xb62e877d5645f5abuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_PolicyAdministrators(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_PolicyReaders(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_ApplicationGroups(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_Roles(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_CanBeDelegated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_BizrulesWritable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_PolicyAdministratorsName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_PolicyReadersName(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_RoleDefinitions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).CreateRoleDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).OpenRoleDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).DeleteRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).get_RoleAssignments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).CreateRoleAssignment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).OpenRoleAssignment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScope2Impl).DeleteRoleAssignment(a0) } },
            ))
        }
    }
}

private fun abiIAzScopes_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzScopes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzScopes_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzScopes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzScopes_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzScopes_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzScopes_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78e14853u, 0x9f5eu, 0x406du, 0x9b916bdba6973510uL)
    }
}

interface IAzScopesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78e14853u, 0x9f5eu, 0x406du, 0x9b916bdba6973510uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x78e14853u, 0x9f5eu, 0x406du, 0x9b916bdba6973510uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzScopesImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIAzTask_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAzTask_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTask_28(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 28).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAzTask_29(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_30(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_31(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAzTask_32(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IAzTask(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIAzTask_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrName: CPointer<*>?): Int = checkHresult(abiIAzTask_8(ptr, bstrName))
    fun put_Name(bstrName: CValuesRef<*>?): Int = memScoped { put_Name(bstrName?.getPointer(this)) }
    fun get_Description(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIAzTask_9(ptr, pbstrDescription))
    fun get_Description(pbstrDescription: CValuesRef<*>?): Int = memScoped { get_Description(pbstrDescription?.getPointer(this)) }
    fun put_Description(bstrDescription: CPointer<*>?): Int = checkHresult(abiIAzTask_10(ptr, bstrDescription))
    fun put_Description(bstrDescription: CValuesRef<*>?): Int = memScoped { put_Description(bstrDescription?.getPointer(this)) }
    fun get_ApplicationData(pbstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzTask_11(ptr, pbstrApplicationData))
    fun get_ApplicationData(pbstrApplicationData: CValuesRef<*>?): Int = memScoped { get_ApplicationData(pbstrApplicationData?.getPointer(this)) }
    fun put_ApplicationData(bstrApplicationData: CPointer<*>?): Int = checkHresult(abiIAzTask_12(ptr, bstrApplicationData))
    fun put_ApplicationData(bstrApplicationData: CValuesRef<*>?): Int = memScoped { put_ApplicationData(bstrApplicationData?.getPointer(this)) }
    fun get_BizRule(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzTask_13(ptr, pbstrProp))
    fun get_BizRule(pbstrProp: CValuesRef<*>?): Int = memScoped { get_BizRule(pbstrProp?.getPointer(this)) }
    fun put_BizRule(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzTask_14(ptr, bstrProp))
    fun put_BizRule(bstrProp: CValuesRef<*>?): Int = memScoped { put_BizRule(bstrProp?.getPointer(this)) }
    fun get_BizRuleLanguage(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzTask_15(ptr, pbstrProp))
    fun get_BizRuleLanguage(pbstrProp: CValuesRef<*>?): Int = memScoped { get_BizRuleLanguage(pbstrProp?.getPointer(this)) }
    fun put_BizRuleLanguage(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzTask_16(ptr, bstrProp))
    fun put_BizRuleLanguage(bstrProp: CValuesRef<*>?): Int = memScoped { put_BizRuleLanguage(bstrProp?.getPointer(this)) }
    fun get_BizRuleImportedPath(pbstrProp: CPointer<*>?): Int = checkHresult(abiIAzTask_17(ptr, pbstrProp))
    fun get_BizRuleImportedPath(pbstrProp: CValuesRef<*>?): Int = memScoped { get_BizRuleImportedPath(pbstrProp?.getPointer(this)) }
    fun put_BizRuleImportedPath(bstrProp: CPointer<*>?): Int = checkHresult(abiIAzTask_18(ptr, bstrProp))
    fun put_BizRuleImportedPath(bstrProp: CValuesRef<*>?): Int = memScoped { put_BizRuleImportedPath(bstrProp?.getPointer(this)) }
    fun get_IsRoleDefinition(pfProp: CPointer<*>?): Int = checkHresult(abiIAzTask_19(ptr, pfProp))
    fun get_IsRoleDefinition(pfProp: CValuesRef<*>?): Int = memScoped { get_IsRoleDefinition(pfProp?.getPointer(this)) }
    fun put_IsRoleDefinition(fProp: Int): Int = checkHresult(abiIAzTask_20(ptr, fProp))
    fun get_Operations(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzTask_21(ptr, pvarProp))
    fun get_Operations(pvarProp: CValuesRef<*>?): Int = memScoped { get_Operations(pvarProp?.getPointer(this)) }
    fun get_Tasks(pvarProp: CPointer<*>?): Int = checkHresult(abiIAzTask_22(ptr, pvarProp))
    fun get_Tasks(pvarProp: CValuesRef<*>?): Int = memScoped { get_Tasks(pvarProp?.getPointer(this)) }
    fun AddOperation(bstrOp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_23(ptr, bstrOp, varReserved))
    fun AddOperation(bstrOp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddOperation(bstrOp?.getPointer(this), varReserved) }
    fun DeleteOperation(bstrOp: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_24(ptr, bstrOp, varReserved))
    fun DeleteOperation(bstrOp: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteOperation(bstrOp?.getPointer(this), varReserved) }
    fun AddTask(bstrTask: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_25(ptr, bstrTask, varReserved))
    fun AddTask(bstrTask: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddTask(bstrTask?.getPointer(this), varReserved) }
    fun DeleteTask(bstrTask: CPointer<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_26(ptr, bstrTask, varReserved))
    fun DeleteTask(bstrTask: CValuesRef<*>?, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { DeleteTask(bstrTask?.getPointer(this), varReserved) }
    fun get_Writable(pfProp: CPointer<*>?): Int = checkHresult(abiIAzTask_27(ptr, pfProp))
    fun get_Writable(pfProp: CValuesRef<*>?): Int = memScoped { get_Writable(pfProp?.getPointer(this)) }
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CPointer<*>?): Int = checkHresult(abiIAzTask_28(ptr, lPropId, varReserved, pvarProp))
    fun GetProperty(lPropId: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>, pvarProp: CValuesRef<*>?): Int = memScoped { GetProperty(lPropId, varReserved, pvarProp?.getPointer(this)) }
    fun SetProperty(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_29(ptr, lPropId, varProp, varReserved))
    fun AddPropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_30(ptr, lPropId, varProp, varReserved))
    fun DeletePropertyItem(lPropId: Int, varProp: CValue<windows.win32.system.variant.VARIANT>, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_31(ptr, lPropId, varProp, varReserved))
    fun Submit(lFlags: Int, varReserved: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAzTask_32(ptr, lFlags, varReserved))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb94e592u, 0x2e0eu, 0x4a6cu, 0xa336b89a6dc1e388uL)
    }
}

interface IAzTaskImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrName: COpaquePointer?): Int
    fun get_Description(pbstrDescription: COpaquePointer?): Int
    fun put_Description(bstrDescription: COpaquePointer?): Int
    fun get_ApplicationData(pbstrApplicationData: COpaquePointer?): Int
    fun put_ApplicationData(bstrApplicationData: COpaquePointer?): Int
    fun get_BizRule(pbstrProp: COpaquePointer?): Int
    fun put_BizRule(bstrProp: COpaquePointer?): Int
    fun get_BizRuleLanguage(pbstrProp: COpaquePointer?): Int
    fun put_BizRuleLanguage(bstrProp: COpaquePointer?): Int
    fun get_BizRuleImportedPath(pbstrProp: COpaquePointer?): Int
    fun put_BizRuleImportedPath(bstrProp: COpaquePointer?): Int
    fun get_IsRoleDefinition(pfProp: COpaquePointer?): Int
    fun put_IsRoleDefinition(fProp: Int): Int
    fun get_Operations(pvarProp: COpaquePointer?): Int
    fun get_Tasks(pvarProp: COpaquePointer?): Int
    fun get_Writable(pfProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb94e592u, 0x2e0eu, 0x4a6cu, 0xa336b89a6dc1e388uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb94e592u, 0x2e0eu, 0x4a6cu, 0xa336b89a6dc1e388uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).put_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).put_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).put_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_IsRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzTaskImpl).put_IsRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_Operations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTaskImpl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAzTask2_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IAzTask2(ptr: COpaquePointer) : IAzTask(ptr) {
    fun RoleAssignments(bstrScopeName: CPointer<*>?, bRecursive: Short, ppRoleAssignments: CPointer<*>?): Int = checkHresult(abiIAzTask2_33(ptr, bstrScopeName, bRecursive, ppRoleAssignments))
    fun RoleAssignments(bstrScopeName: CValuesRef<*>?, bRecursive: Short, ppRoleAssignments: CValuesRef<*>?): Int = memScoped { RoleAssignments(bstrScopeName?.getPointer(this), bRecursive, ppRoleAssignments?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a9a5eeu, 0x48c8u, 0x4832u, 0x9025aad503c46526uL)
    }
}

interface IAzTask2Impl : IAzTaskImpl {
    fun RoleAssignments(bstrScopeName: COpaquePointer?, bRecursive: Short, ppRoleAssignments: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a9a5eeu, 0x48c8u, 0x4832u, 0x9025aad503c46526uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a9a5eeu, 0x48c8u, 0x4832u, 0x9025aad503c46526uL), guidOf(0xcb94e592u, 0x2e0eu, 0x4a6cu, 0xa336b89a6dc1e388uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).put_ApplicationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).put_BizRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).put_BizRuleLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).put_BizRuleImportedPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_IsRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAzTask2Impl).put_IsRoleDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_Operations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_Tasks(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).get_Writable(a0) } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IAzTask2Impl).RoleAssignments(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAzTasks_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAzTasks_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAzTasks_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAzTasks(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Item(Index: Int, pvarObtPtr: CPointer<*>?): Int = checkHresult(abiIAzTasks_7(ptr, Index, pvarObtPtr))
    fun get_Item(Index: Int, pvarObtPtr: CValuesRef<*>?): Int = memScoped { get_Item(Index, pvarObtPtr?.getPointer(this)) }
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiIAzTasks_8(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(ppEnumPtr: CPointer<*>?): Int = checkHresult(abiIAzTasks_9(ptr, ppEnumPtr))
    fun get__NewEnum(ppEnumPtr: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppEnumPtr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb338ccabu, 0x4c85u, 0x4388u, 0x8c0ac58592bad398uL)
    }
}

interface IAzTasksImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Item(Index: Int, pvarObtPtr: COpaquePointer?): Int
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(ppEnumPtr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb338ccabu, 0x4c85u, 0x4388u, 0x8c0ac58592bad398uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb338ccabu, 0x4c85u, 0x4388u, 0x8c0ac58592bad398uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAzTasksImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

class INHERITED_FROMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GenerationGap: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var AncestorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class INHERITED_FROMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GenerationGap: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var AncestorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias MULTIPLE_TRUSTEE_OPERATION = Int

const val NO_MULTIPLE_TRUSTEE: Int = 0

const val TRUSTEE_IS_IMPERSONATE: Int = 1

class OBJECTS_AND_NAME_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ObjectsPresent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ObjectType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ObjectTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InheritedObjectTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ptstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class OBJECTS_AND_NAME_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ObjectsPresent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ObjectType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ObjectTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InheritedObjectTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ptstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class OBJECTS_AND_SID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ObjectsPresent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ObjectTypeGuid: GUID get() = memberAt(4L)
    val InheritedObjectTypeGuid: GUID get() = memberAt(20L)
    var pSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias PROG_INVOKE_SETTING = Int

const val ProgressInvokeNever: Int = 1

const val ProgressInvokeEveryObject: Int = 2

const val ProgressInvokeOnError: Int = 3

const val ProgressCancelOperation: Int = 4

const val ProgressRetryOperation: Int = 5

const val ProgressInvokePrePostError: Int = 6

typealias SE_OBJECT_TYPE = Int

const val SE_UNKNOWN_OBJECT_TYPE: Int = 0

const val SE_FILE_OBJECT: Int = 1

const val SE_SERVICE: Int = 2

const val SE_PRINTER: Int = 3

const val SE_REGISTRY_KEY: Int = 4

const val SE_LMSHARE: Int = 5

const val SE_KERNEL_OBJECT: Int = 6

const val SE_WINDOW_OBJECT: Int = 7

const val SE_DS_OBJECT: Int = 8

const val SE_DS_OBJECT_ALL: Int = 9

const val SE_PROVIDER_DEFINED_OBJECT: Int = 10

const val SE_WMIGUID_OBJECT: Int = 11

const val SE_REGISTRY_WOW64_32KEY: Int = 12

const val SE_REGISTRY_WOW64_64KEY: Int = 13

typealias TREE_SEC_INFO = UInt

const val TREE_SEC_INFO_SET: UInt = 0x1u

const val TREE_SEC_INFO_RESET: UInt = 0x2u

const val TREE_SEC_INFO_RESET_KEEP_EXPLICIT: UInt = 0x3u

class TRUSTEE_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pMultipleTrustee: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MultipleTrusteeOperation: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var TrusteeForm: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var TrusteeType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ptstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class TRUSTEE_ACCESSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Access: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fAccessFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fReturnedAccess: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class TRUSTEE_ACCESSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Access: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fAccessFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fReturnedAccess: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias TRUSTEE_FORM = Int

const val TRUSTEE_IS_SID: Int = 0

const val TRUSTEE_IS_NAME: Int = 1

const val TRUSTEE_BAD_FORM: Int = 2

const val TRUSTEE_IS_OBJECTS_AND_SID: Int = 3

const val TRUSTEE_IS_OBJECTS_AND_NAME: Int = 4

typealias TRUSTEE_TYPE = Int

const val TRUSTEE_IS_UNKNOWN: Int = 0

const val TRUSTEE_IS_USER: Int = 1

const val TRUSTEE_IS_GROUP: Int = 2

const val TRUSTEE_IS_DOMAIN: Int = 3

const val TRUSTEE_IS_ALIAS: Int = 4

const val TRUSTEE_IS_WELL_KNOWN_GROUP: Int = 5

const val TRUSTEE_IS_DELETED: Int = 6

const val TRUSTEE_IS_INVALID: Int = 7

const val TRUSTEE_IS_COMPUTER: Int = 8

class TRUSTEE_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pMultipleTrustee: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MultipleTrusteeOperation: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var TrusteeForm: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var TrusteeType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ptstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

