@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(133)

class ACCESS_ALLOWED_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ACCESS_ALLOWED_CALLBACK_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ACCESS_ALLOWED_CALLBACK_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class ACCESS_ALLOWED_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class ACCESS_DENIED_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ACCESS_DENIED_CALLBACK_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ACCESS_DENIED_CALLBACK_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class ACCESS_DENIED_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class ACCESS_REASONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 4)

    val Data: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

typealias ACE_FLAGS = UInt

const val CONTAINER_INHERIT_ACE: UInt = 0x2u

const val FAILED_ACCESS_ACE_FLAG: UInt = 0x80u

const val INHERIT_ONLY_ACE: UInt = 0x8u

const val INHERITED_ACE: UInt = 0x10u

const val NO_PROPAGATE_INHERIT_ACE: UInt = 0x4u

const val OBJECT_INHERIT_ACE: UInt = 0x1u

const val SUCCESSFUL_ACCESS_ACE_FLAG: UInt = 0x40u

const val SUB_CONTAINERS_AND_OBJECTS_INHERIT: UInt = 0x3u

const val SUB_CONTAINERS_ONLY_INHERIT: UInt = 0x2u

const val SUB_OBJECTS_ONLY_INHERIT: UInt = 0x1u

const val INHERIT_NO_PROPAGATE: UInt = 0x4u

const val INHERIT_ONLY: UInt = 0x8u

const val NO_INHERITANCE: UInt = 0x0u

class ACE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var AceType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AceFlags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var AceSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias ACE_REVISION = UInt

const val ACL_REVISION: UInt = 0x2u

const val ACL_REVISION_DS: UInt = 0x4u

class ACL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var AclRevision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Sbz1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var AclSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var AceCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Sbz2: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias ACL_INFORMATION_CLASS = Int

const val AclRevisionInformation: Int = 1

const val AclSizeInformation: Int = 2

class ACL_REVISION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var AclRevision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class ACL_SIZE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var AceCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AclBytesInUse: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AclBytesFree: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias AUDIT_EVENT_TYPE = Int

const val AuditEventObjectAccess: Int = 0

const val AuditEventDirectoryServiceAccess: Int = 1

const val SECURITY_DYNAMIC_TRACKING: UByte = 1u

const val SECURITY_STATIC_TRACKING: UByte = 0u

const val SECURITY_MAX_SID_SIZE: UInt = 0x44u

val SECURITY_NULL_SID_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 0u
}

val SECURITY_WORLD_SID_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 1u
}

val SECURITY_LOCAL_SID_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 2u
}

val SECURITY_CREATOR_SID_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 3u
}

val SECURITY_NON_UNIQUE_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 4u
}

val SECURITY_NT_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 5u
}

val SECURITY_RESOURCE_MANAGER_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 9u
}

val SECURITY_APP_PACKAGE_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 15u
}

val SECURITY_MANDATORY_LABEL_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 16u
}

val SECURITY_SCOPED_POLICY_ID_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 17u
}

val SECURITY_AUTHENTICATION_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 18u
}

val SECURITY_PROCESS_TRUST_AUTHORITY: CValue<SID_IDENTIFIER_AUTHORITY> get() = cValue {
    Value[0] = 0u
    Value[1] = 0u
    Value[2] = 0u
    Value[3] = 0u
    Value[4] = 0u
    Value[5] = 19u
}

const val SE_CREATE_TOKEN_NAME: String = "SeCreateTokenPrivilege"

const val SE_ASSIGNPRIMARYTOKEN_NAME: String = "SeAssignPrimaryTokenPrivilege"

const val SE_LOCK_MEMORY_NAME: String = "SeLockMemoryPrivilege"

const val SE_INCREASE_QUOTA_NAME: String = "SeIncreaseQuotaPrivilege"

const val SE_UNSOLICITED_INPUT_NAME: String = "SeUnsolicitedInputPrivilege"

const val SE_MACHINE_ACCOUNT_NAME: String = "SeMachineAccountPrivilege"

const val SE_TCB_NAME: String = "SeTcbPrivilege"

const val SE_SECURITY_NAME: String = "SeSecurityPrivilege"

const val SE_TAKE_OWNERSHIP_NAME: String = "SeTakeOwnershipPrivilege"

const val SE_LOAD_DRIVER_NAME: String = "SeLoadDriverPrivilege"

const val SE_SYSTEM_PROFILE_NAME: String = "SeSystemProfilePrivilege"

const val SE_SYSTEMTIME_NAME: String = "SeSystemtimePrivilege"

const val SE_PROF_SINGLE_PROCESS_NAME: String = "SeProfileSingleProcessPrivilege"

const val SE_INC_BASE_PRIORITY_NAME: String = "SeIncreaseBasePriorityPrivilege"

const val SE_CREATE_PAGEFILE_NAME: String = "SeCreatePagefilePrivilege"

const val SE_CREATE_PERMANENT_NAME: String = "SeCreatePermanentPrivilege"

const val SE_BACKUP_NAME: String = "SeBackupPrivilege"

const val SE_RESTORE_NAME: String = "SeRestorePrivilege"

const val SE_SHUTDOWN_NAME: String = "SeShutdownPrivilege"

const val SE_DEBUG_NAME: String = "SeDebugPrivilege"

const val SE_AUDIT_NAME: String = "SeAuditPrivilege"

const val SE_SYSTEM_ENVIRONMENT_NAME: String = "SeSystemEnvironmentPrivilege"

const val SE_CHANGE_NOTIFY_NAME: String = "SeChangeNotifyPrivilege"

const val SE_REMOTE_SHUTDOWN_NAME: String = "SeRemoteShutdownPrivilege"

const val SE_UNDOCK_NAME: String = "SeUndockPrivilege"

const val SE_SYNC_AGENT_NAME: String = "SeSyncAgentPrivilege"

const val SE_ENABLE_DELEGATION_NAME: String = "SeEnableDelegationPrivilege"

const val SE_MANAGE_VOLUME_NAME: String = "SeManageVolumePrivilege"

const val SE_IMPERSONATE_NAME: String = "SeImpersonatePrivilege"

const val SE_CREATE_GLOBAL_NAME: String = "SeCreateGlobalPrivilege"

const val SE_TRUSTED_CREDMAN_ACCESS_NAME: String = "SeTrustedCredManAccessPrivilege"

const val SE_RELABEL_NAME: String = "SeRelabelPrivilege"

const val SE_INC_WORKING_SET_NAME: String = "SeIncreaseWorkingSetPrivilege"

const val SE_TIME_ZONE_NAME: String = "SeTimeZonePrivilege"

const val SE_CREATE_SYMBOLIC_LINK_NAME: String = "SeCreateSymbolicLinkPrivilege"

const val SE_DELEGATE_SESSION_USER_IMPERSONATE_NAME: String = "SeDelegateSessionUserImpersonatePrivilege"

const val wszCERTENROLLSHAREPATH: String = "CertSrv\\CertEnroll"

const val cwcHRESULTSTRING: UInt = 0x28u

const val szLBRACE: String = "{"

const val szRBRACE: String = "}"

const val wszLBRACE: String = "{"

const val wszRBRACE: String = "}"

const val szLPAREN: String = "("

const val szRPAREN: String = ")"

const val wszLPAREN: String = "("

const val wszRPAREN: String = ")"

const val CVT_SECONDS: UInt = 0x1u

const val cwcFILENAMESUFFIXMAX: UInt = 0x14u

const val wszFCSAPARM_SERVERDNSNAME: String = "%1"

const val wszFCSAPARM_SERVERSHORTNAME: String = "%2"

const val wszFCSAPARM_SANITIZEDCANAME: String = "%3"

const val wszFCSAPARM_CERTFILENAMESUFFIX: String = "%4"

const val wszFCSAPARM_DOMAINDN: String = "%5"

const val wszFCSAPARM_CONFIGDN: String = "%6"

const val wszFCSAPARM_SANITIZEDCANAMEHASH: String = "%7"

const val wszFCSAPARM_CRLFILENAMESUFFIX: String = "%8"

const val wszFCSAPARM_CRLDELTAFILENAMESUFFIX: String = "%9"

const val wszFCSAPARM_DSCRLATTRIBUTE: String = "%10"

const val wszFCSAPARM_DSCACERTATTRIBUTE: String = "%11"

const val wszFCSAPARM_DSUSERCERTATTRIBUTE: String = "%12"

const val wszFCSAPARM_DSKRACERTATTRIBUTE: String = "%13"

const val wszFCSAPARM_DSCROSSCERTPAIRATTRIBUTE: String = "%14"

const val SIGNING_LEVEL_FILE_CACHE_FLAG_NOT_VALIDATED: UInt = 0x1u

const val SIGNING_LEVEL_FILE_CACHE_FLAG_VALIDATE_ONLY: UInt = 0x4u

const val SIGNING_LEVEL_MICROSOFT: UInt = 0x8u

fun AccessCheck(pSecurityDescriptor: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, GenericMapping: CPointer<*>?, PrivilegeSet: CPointer<*>?, PrivilegeSetLength: CPointer<*>?, GrantedAccess: CPointer<*>?, AccessStatus: CPointer<*>?): Int = proc(procs, 0, "ADVAPI32.dll", "AccessCheck").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(ClientToken), DesiredAccess.toInt(), address(GenericMapping), address(PrivilegeSet), address(PrivilegeSetLength), address(GrantedAccess), address(AccessStatus))

fun AccessCheck(pSecurityDescriptor: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, GenericMapping: CValuesRef<*>?, PrivilegeSet: CValuesRef<*>?, PrivilegeSetLength: CValuesRef<*>?, GrantedAccess: CValuesRef<*>?, AccessStatus: CValuesRef<*>?): Int = memScoped { AccessCheck(pSecurityDescriptor?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, GenericMapping?.getPointer(this), PrivilegeSet?.getPointer(this), PrivilegeSetLength?.getPointer(this), GrantedAccess?.getPointer(this), AccessStatus?.getPointer(this)) }

fun AccessCheckAndAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, DesiredAccess: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccess: CPointer<*>?, AccessStatus: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 1, "ADVAPI32.dll", "AccessCheckAndAuditAlarmW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), DesiredAccess.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccess), address(AccessStatus), address(pfGenerateOnClose))

fun AccessCheckAndAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, DesiredAccess: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccess: CValuesRef<*>?, AccessStatus: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckAndAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), DesiredAccess, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccess?.getPointer(this), AccessStatus?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AccessCheckByType(pSecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, PrivilegeSet: CPointer<*>?, PrivilegeSetLength: CPointer<*>?, GrantedAccess: CPointer<*>?, AccessStatus: CPointer<*>?): Int = proc(procs, 2, "ADVAPI32.dll", "AccessCheckByType").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(PrincipalSelfSid), address(ClientToken), DesiredAccess.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), address(PrivilegeSet), address(PrivilegeSetLength), address(GrantedAccess), address(AccessStatus))

fun AccessCheckByType(pSecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, PrivilegeSet: CValuesRef<*>?, PrivilegeSetLength: CValuesRef<*>?, GrantedAccess: CValuesRef<*>?, AccessStatus: CValuesRef<*>?): Int = memScoped { AccessCheckByType(pSecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), PrivilegeSet?.getPointer(this), PrivilegeSetLength?.getPointer(this), GrantedAccess?.getPointer(this), AccessStatus?.getPointer(this)) }

fun AccessCheckByTypeResultList(pSecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, PrivilegeSet: CPointer<*>?, PrivilegeSetLength: CPointer<*>?, GrantedAccessList: CPointer<*>?, AccessStatusList: CPointer<*>?): Int = proc(procs, 3, "ADVAPI32.dll", "AccessCheckByTypeResultList").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(PrincipalSelfSid), address(ClientToken), DesiredAccess.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), address(PrivilegeSet), address(PrivilegeSetLength), address(GrantedAccessList), address(AccessStatusList))

fun AccessCheckByTypeResultList(pSecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, PrivilegeSet: CValuesRef<*>?, PrivilegeSetLength: CValuesRef<*>?, GrantedAccessList: CValuesRef<*>?, AccessStatusList: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeResultList(pSecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), PrivilegeSet?.getPointer(this), PrivilegeSetLength?.getPointer(this), GrantedAccessList?.getPointer(this), AccessStatusList?.getPointer(this)) }

fun AccessCheckByTypeAndAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccess: CPointer<*>?, AccessStatus: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 4, "ADVAPI32.dll", "AccessCheckByTypeAndAuditAlarmW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), address(PrincipalSelfSid), DesiredAccess.toInt(), AuditType, Flags.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccess), address(AccessStatus), address(pfGenerateOnClose))

fun AccessCheckByTypeAndAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccess: CValuesRef<*>?, AccessStatus: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeAndAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), DesiredAccess, AuditType, Flags, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccess?.getPointer(this), AccessStatus?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AccessCheckByTypeResultListAndAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccessList: CPointer<*>?, AccessStatusList: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 5, "ADVAPI32.dll", "AccessCheckByTypeResultListAndAuditAlarmW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), address(PrincipalSelfSid), DesiredAccess.toInt(), AuditType, Flags.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccessList), address(AccessStatusList), address(pfGenerateOnClose))

fun AccessCheckByTypeResultListAndAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccessList: CValuesRef<*>?, AccessStatusList: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeResultListAndAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), DesiredAccess, AuditType, Flags, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccessList?.getPointer(this), AccessStatusList?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AccessCheckByTypeResultListAndAuditAlarmByHandleW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ClientToken: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccessList: CPointer<*>?, AccessStatusList: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 6, "ADVAPI32.dll", "AccessCheckByTypeResultListAndAuditAlarmByHandleW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ClientToken), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), address(PrincipalSelfSid), DesiredAccess.toInt(), AuditType, Flags.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccessList), address(AccessStatusList), address(pfGenerateOnClose))

fun AccessCheckByTypeResultListAndAuditAlarmByHandleW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ClientToken: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccessList: CValuesRef<*>?, AccessStatusList: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeResultListAndAuditAlarmByHandleW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ClientToken?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), DesiredAccess, AuditType, Flags, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccessList?.getPointer(this), AccessStatusList?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AddAccessAllowedAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AccessMask: UInt, pSid: CPointer<*>?): Int = proc(procs, 7, "ADVAPI32.dll", "AddAccessAllowedAce").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AccessMask.toInt(), address(pSid))

fun AddAccessAllowedAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AccessMask: UInt, pSid: CValuesRef<*>?): Int = memScoped { AddAccessAllowedAce(pAcl?.getPointer(this), dwAceRevision, AccessMask, pSid?.getPointer(this)) }

fun AddAccessAllowedAceEx(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CPointer<*>?): Int = proc(procs, 8, "ADVAPI32.dll", "AddAccessAllowedAceEx").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(pSid))

fun AddAccessAllowedAceEx(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CValuesRef<*>?): Int = memScoped { AddAccessAllowedAceEx(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, pSid?.getPointer(this)) }

fun AddAccessAllowedObjectAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, ObjectTypeGuid: CPointer<*>?, InheritedObjectTypeGuid: CPointer<*>?, pSid: CPointer<*>?): Int = proc(procs, 9, "ADVAPI32.dll", "AddAccessAllowedObjectAce").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(ObjectTypeGuid), address(InheritedObjectTypeGuid), address(pSid))

fun AddAccessAllowedObjectAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, ObjectTypeGuid: CValuesRef<*>?, InheritedObjectTypeGuid: CValuesRef<*>?, pSid: CValuesRef<*>?): Int = memScoped { AddAccessAllowedObjectAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, ObjectTypeGuid?.getPointer(this), InheritedObjectTypeGuid?.getPointer(this), pSid?.getPointer(this)) }

fun AddAccessDeniedAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AccessMask: UInt, pSid: CPointer<*>?): Int = proc(procs, 10, "ADVAPI32.dll", "AddAccessDeniedAce").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AccessMask.toInt(), address(pSid))

fun AddAccessDeniedAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AccessMask: UInt, pSid: CValuesRef<*>?): Int = memScoped { AddAccessDeniedAce(pAcl?.getPointer(this), dwAceRevision, AccessMask, pSid?.getPointer(this)) }

fun AddAccessDeniedAceEx(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CPointer<*>?): Int = proc(procs, 11, "ADVAPI32.dll", "AddAccessDeniedAceEx").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(pSid))

fun AddAccessDeniedAceEx(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CValuesRef<*>?): Int = memScoped { AddAccessDeniedAceEx(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, pSid?.getPointer(this)) }

fun AddAccessDeniedObjectAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, ObjectTypeGuid: CPointer<*>?, InheritedObjectTypeGuid: CPointer<*>?, pSid: CPointer<*>?): Int = proc(procs, 12, "ADVAPI32.dll", "AddAccessDeniedObjectAce").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(ObjectTypeGuid), address(InheritedObjectTypeGuid), address(pSid))

fun AddAccessDeniedObjectAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, ObjectTypeGuid: CValuesRef<*>?, InheritedObjectTypeGuid: CValuesRef<*>?, pSid: CValuesRef<*>?): Int = memScoped { AddAccessDeniedObjectAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, ObjectTypeGuid?.getPointer(this), InheritedObjectTypeGuid?.getPointer(this), pSid?.getPointer(this)) }

fun AddAce(pAcl: CPointer<*>?, dwAceRevision: UInt, dwStartingAceIndex: UInt, pAceList: CPointer<*>?, nAceListLength: UInt): Int = proc(procs, 13, "ADVAPI32.dll", "AddAce").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), dwStartingAceIndex.toInt(), address(pAceList), nAceListLength.toInt())

fun AddAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, dwStartingAceIndex: UInt, pAceList: CValuesRef<*>?, nAceListLength: UInt): Int = memScoped { AddAce(pAcl?.getPointer(this), dwAceRevision, dwStartingAceIndex, pAceList?.getPointer(this), nAceListLength) }

fun AddAuditAccessAce(pAcl: CPointer<*>?, dwAceRevision: UInt, dwAccessMask: UInt, pSid: CPointer<*>?, bAuditSuccess: Int, bAuditFailure: Int): Int = proc(procs, 14, "ADVAPI32.dll", "AddAuditAccessAce").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), dwAccessMask.toInt(), address(pSid), bAuditSuccess, bAuditFailure)

fun AddAuditAccessAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, dwAccessMask: UInt, pSid: CValuesRef<*>?, bAuditSuccess: Int, bAuditFailure: Int): Int = memScoped { AddAuditAccessAce(pAcl?.getPointer(this), dwAceRevision, dwAccessMask, pSid?.getPointer(this), bAuditSuccess, bAuditFailure) }

fun AddAuditAccessAceEx(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, dwAccessMask: UInt, pSid: CPointer<*>?, bAuditSuccess: Int, bAuditFailure: Int): Int = proc(procs, 15, "ADVAPI32.dll", "AddAuditAccessAceEx").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), dwAccessMask.toInt(), address(pSid), bAuditSuccess, bAuditFailure)

fun AddAuditAccessAceEx(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, dwAccessMask: UInt, pSid: CValuesRef<*>?, bAuditSuccess: Int, bAuditFailure: Int): Int = memScoped { AddAuditAccessAceEx(pAcl?.getPointer(this), dwAceRevision, AceFlags, dwAccessMask, pSid?.getPointer(this), bAuditSuccess, bAuditFailure) }

fun AddAuditAccessObjectAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, ObjectTypeGuid: CPointer<*>?, InheritedObjectTypeGuid: CPointer<*>?, pSid: CPointer<*>?, bAuditSuccess: Int, bAuditFailure: Int): Int = proc(procs, 16, "ADVAPI32.dll", "AddAuditAccessObjectAce").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Int, Int) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(ObjectTypeGuid), address(InheritedObjectTypeGuid), address(pSid), bAuditSuccess, bAuditFailure)

fun AddAuditAccessObjectAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, ObjectTypeGuid: CValuesRef<*>?, InheritedObjectTypeGuid: CValuesRef<*>?, pSid: CValuesRef<*>?, bAuditSuccess: Int, bAuditFailure: Int): Int = memScoped { AddAuditAccessObjectAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, ObjectTypeGuid?.getPointer(this), InheritedObjectTypeGuid?.getPointer(this), pSid?.getPointer(this), bAuditSuccess, bAuditFailure) }

fun AddMandatoryAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, MandatoryPolicy: UInt, pLabelSid: CPointer<*>?): Int = proc(procs, 17, "ADVAPI32.dll", "AddMandatoryAce").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), MandatoryPolicy.toInt(), address(pLabelSid))

fun AddMandatoryAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, MandatoryPolicy: UInt, pLabelSid: CValuesRef<*>?): Int = memScoped { AddMandatoryAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, MandatoryPolicy, pLabelSid?.getPointer(this)) }

fun AddResourceAttributeAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CPointer<*>?, pAttributeInfo: CPointer<*>?, pReturnLength: CPointer<*>?): Int = proc(procs, 18, "KERNEL32.dll", "AddResourceAttributeAce").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(pSid), address(pAttributeInfo), address(pReturnLength))

fun AddResourceAttributeAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CValuesRef<*>?, pAttributeInfo: CValuesRef<*>?, pReturnLength: CValuesRef<*>?): Int = memScoped { AddResourceAttributeAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, pSid?.getPointer(this), pAttributeInfo?.getPointer(this), pReturnLength?.getPointer(this)) }

fun AddScopedPolicyIDAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CPointer<*>?): Int = proc(procs, 19, "KERNEL32.dll", "AddScopedPolicyIDAce").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AccessMask.toInt(), address(pSid))

fun AddScopedPolicyIDAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AccessMask: UInt, pSid: CValuesRef<*>?): Int = memScoped { AddScopedPolicyIDAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, AccessMask, pSid?.getPointer(this)) }

fun AdjustTokenGroups(TokenHandle: CPointer<*>?, ResetToDefault: Int, NewState: CPointer<*>?, BufferLength: UInt, PreviousState: CPointer<*>?, ReturnLength: CPointer<*>?): Int = proc(procs, 20, "ADVAPI32.dll", "AdjustTokenGroups").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(TokenHandle), ResetToDefault, address(NewState), BufferLength.toInt(), address(PreviousState), address(ReturnLength))

fun AdjustTokenGroups(TokenHandle: CValuesRef<*>?, ResetToDefault: Int, NewState: CValuesRef<*>?, BufferLength: UInt, PreviousState: CValuesRef<*>?, ReturnLength: CValuesRef<*>?): Int = memScoped { AdjustTokenGroups(TokenHandle?.getPointer(this), ResetToDefault, NewState?.getPointer(this), BufferLength, PreviousState?.getPointer(this), ReturnLength?.getPointer(this)) }

fun AdjustTokenPrivileges(TokenHandle: CPointer<*>?, DisableAllPrivileges: Int, NewState: CPointer<*>?, BufferLength: UInt, PreviousState: CPointer<*>?, ReturnLength: CPointer<*>?): Int = proc(procs, 21, "ADVAPI32.dll", "AdjustTokenPrivileges").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(TokenHandle), DisableAllPrivileges, address(NewState), BufferLength.toInt(), address(PreviousState), address(ReturnLength))

fun AdjustTokenPrivileges(TokenHandle: CValuesRef<*>?, DisableAllPrivileges: Int, NewState: CValuesRef<*>?, BufferLength: UInt, PreviousState: CValuesRef<*>?, ReturnLength: CValuesRef<*>?): Int = memScoped { AdjustTokenPrivileges(TokenHandle?.getPointer(this), DisableAllPrivileges, NewState?.getPointer(this), BufferLength, PreviousState?.getPointer(this), ReturnLength?.getPointer(this)) }

fun AllocateAndInitializeSid(pIdentifierAuthority: CPointer<*>?, nSubAuthorityCount: UByte, nSubAuthority0: UInt, nSubAuthority1: UInt, nSubAuthority2: UInt, nSubAuthority3: UInt, nSubAuthority4: UInt, nSubAuthority5: UInt, nSubAuthority6: UInt, nSubAuthority7: UInt, pSid: CPointer<*>?): Int = proc(procs, 22, "ADVAPI32.dll", "AllocateAndInitializeSid").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(pIdentifierAuthority), nSubAuthorityCount.toInt(), nSubAuthority0.toInt(), nSubAuthority1.toInt(), nSubAuthority2.toInt(), nSubAuthority3.toInt(), nSubAuthority4.toInt(), nSubAuthority5.toInt(), nSubAuthority6.toInt(), nSubAuthority7.toInt(), address(pSid))

fun AllocateAndInitializeSid(pIdentifierAuthority: CValuesRef<*>?, nSubAuthorityCount: UByte, nSubAuthority0: UInt, nSubAuthority1: UInt, nSubAuthority2: UInt, nSubAuthority3: UInt, nSubAuthority4: UInt, nSubAuthority5: UInt, nSubAuthority6: UInt, nSubAuthority7: UInt, pSid: CValuesRef<*>?): Int = memScoped { AllocateAndInitializeSid(pIdentifierAuthority?.getPointer(this), nSubAuthorityCount, nSubAuthority0, nSubAuthority1, nSubAuthority2, nSubAuthority3, nSubAuthority4, nSubAuthority5, nSubAuthority6, nSubAuthority7, pSid?.getPointer(this)) }

fun AllocateLocallyUniqueId(Luid: CPointer<*>?): Int = proc(procs, 23, "ADVAPI32.dll", "AllocateLocallyUniqueId").toCPointer<CFunction<(Long) -> Int>>()!!(address(Luid))

fun AllocateLocallyUniqueId(Luid: CValuesRef<*>?): Int = memScoped { AllocateLocallyUniqueId(Luid?.getPointer(this)) }

fun AreAllAccessesGranted(GrantedAccess: UInt, DesiredAccess: UInt): Int = proc(procs, 24, "ADVAPI32.dll", "AreAllAccessesGranted").toCPointer<CFunction<(Int, Int) -> Int>>()!!(GrantedAccess.toInt(), DesiredAccess.toInt())

fun AreAnyAccessesGranted(GrantedAccess: UInt, DesiredAccess: UInt): Int = proc(procs, 25, "ADVAPI32.dll", "AreAnyAccessesGranted").toCPointer<CFunction<(Int, Int) -> Int>>()!!(GrantedAccess.toInt(), DesiredAccess.toInt())

fun CheckTokenMembership(TokenHandle: CPointer<*>?, SidToCheck: CPointer<*>?, IsMember: CPointer<*>?): Int = proc(procs, 26, "ADVAPI32.dll", "CheckTokenMembership").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(TokenHandle), address(SidToCheck), address(IsMember))

fun CheckTokenMembership(TokenHandle: CValuesRef<*>?, SidToCheck: CValuesRef<*>?, IsMember: CValuesRef<*>?): Int = memScoped { CheckTokenMembership(TokenHandle?.getPointer(this), SidToCheck?.getPointer(this), IsMember?.getPointer(this)) }

fun CheckTokenCapability(TokenHandle: CPointer<*>?, CapabilitySidToCheck: CPointer<*>?, HasCapability: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "CheckTokenCapability").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(TokenHandle), address(CapabilitySidToCheck), address(HasCapability))

fun CheckTokenCapability(TokenHandle: CValuesRef<*>?, CapabilitySidToCheck: CValuesRef<*>?, HasCapability: CValuesRef<*>?): Int = memScoped { CheckTokenCapability(TokenHandle?.getPointer(this), CapabilitySidToCheck?.getPointer(this), HasCapability?.getPointer(this)) }

fun GetAppContainerAce(Acl: CPointer<*>?, StartingAceIndex: UInt, AppContainerAce: CPointer<*>?, AppContainerAceIndex: CPointer<*>?): Int = proc(procs, 28, "KERNEL32.dll", "GetAppContainerAce").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Acl), StartingAceIndex.toInt(), address(AppContainerAce), address(AppContainerAceIndex))

fun GetAppContainerAce(Acl: CValuesRef<*>?, StartingAceIndex: UInt, AppContainerAce: CValuesRef<*>?, AppContainerAceIndex: CValuesRef<*>?): Int = memScoped { GetAppContainerAce(Acl?.getPointer(this), StartingAceIndex, AppContainerAce?.getPointer(this), AppContainerAceIndex?.getPointer(this)) }

fun CheckTokenMembershipEx(TokenHandle: CPointer<*>?, SidToCheck: CPointer<*>?, Flags: UInt, IsMember: CPointer<*>?): Int = proc(procs, 29, "KERNEL32.dll", "CheckTokenMembershipEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(TokenHandle), address(SidToCheck), Flags.toInt(), address(IsMember))

fun CheckTokenMembershipEx(TokenHandle: CValuesRef<*>?, SidToCheck: CValuesRef<*>?, Flags: UInt, IsMember: CValuesRef<*>?): Int = memScoped { CheckTokenMembershipEx(TokenHandle?.getPointer(this), SidToCheck?.getPointer(this), Flags, IsMember?.getPointer(this)) }

fun ConvertToAutoInheritPrivateObjectSecurity(ParentDescriptor: CPointer<*>?, CurrentSecurityDescriptor: CPointer<*>?, NewSecurityDescriptor: CPointer<*>?, ObjectType: CPointer<*>?, IsDirectoryObject: UByte, GenericMapping: CPointer<*>?): Int = proc(procs, 30, "ADVAPI32.dll", "ConvertToAutoInheritPrivateObjectSecurity").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(ParentDescriptor), address(CurrentSecurityDescriptor), address(NewSecurityDescriptor), address(ObjectType), IsDirectoryObject.toInt(), address(GenericMapping))

fun ConvertToAutoInheritPrivateObjectSecurity(ParentDescriptor: CValuesRef<*>?, CurrentSecurityDescriptor: CValuesRef<*>?, NewSecurityDescriptor: CValuesRef<*>?, ObjectType: CValuesRef<*>?, IsDirectoryObject: UByte, GenericMapping: CValuesRef<*>?): Int = memScoped { ConvertToAutoInheritPrivateObjectSecurity(ParentDescriptor?.getPointer(this), CurrentSecurityDescriptor?.getPointer(this), NewSecurityDescriptor?.getPointer(this), ObjectType?.getPointer(this), IsDirectoryObject, GenericMapping?.getPointer(this)) }

fun CopySid(nDestinationSidLength: UInt, pDestinationSid: CPointer<*>?, pSourceSid: CPointer<*>?): Int = proc(procs, 31, "ADVAPI32.dll", "CopySid").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(nDestinationSidLength.toInt(), address(pDestinationSid), address(pSourceSid))

fun CopySid(nDestinationSidLength: UInt, pDestinationSid: CValuesRef<*>?, pSourceSid: CValuesRef<*>?): Int = memScoped { CopySid(nDestinationSidLength, pDestinationSid?.getPointer(this), pSourceSid?.getPointer(this)) }

fun CreatePrivateObjectSecurity(ParentDescriptor: CPointer<*>?, CreatorDescriptor: CPointer<*>?, NewDescriptor: CPointer<*>?, IsDirectoryObject: Int, Token: CPointer<*>?, GenericMapping: CPointer<*>?): Int = proc(procs, 32, "ADVAPI32.dll", "CreatePrivateObjectSecurity").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ParentDescriptor), address(CreatorDescriptor), address(NewDescriptor), IsDirectoryObject, address(Token), address(GenericMapping))

fun CreatePrivateObjectSecurity(ParentDescriptor: CValuesRef<*>?, CreatorDescriptor: CValuesRef<*>?, NewDescriptor: CValuesRef<*>?, IsDirectoryObject: Int, Token: CValuesRef<*>?, GenericMapping: CValuesRef<*>?): Int = memScoped { CreatePrivateObjectSecurity(ParentDescriptor?.getPointer(this), CreatorDescriptor?.getPointer(this), NewDescriptor?.getPointer(this), IsDirectoryObject, Token?.getPointer(this), GenericMapping?.getPointer(this)) }

fun CreatePrivateObjectSecurityEx(ParentDescriptor: CPointer<*>?, CreatorDescriptor: CPointer<*>?, NewDescriptor: CPointer<*>?, ObjectType: CPointer<*>?, IsContainerObject: Int, AutoInheritFlags: UInt, Token: CPointer<*>?, GenericMapping: CPointer<*>?): Int = proc(procs, 33, "ADVAPI32.dll", "CreatePrivateObjectSecurityEx").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(ParentDescriptor), address(CreatorDescriptor), address(NewDescriptor), address(ObjectType), IsContainerObject, AutoInheritFlags.toInt(), address(Token), address(GenericMapping))

fun CreatePrivateObjectSecurityEx(ParentDescriptor: CValuesRef<*>?, CreatorDescriptor: CValuesRef<*>?, NewDescriptor: CValuesRef<*>?, ObjectType: CValuesRef<*>?, IsContainerObject: Int, AutoInheritFlags: UInt, Token: CValuesRef<*>?, GenericMapping: CValuesRef<*>?): Int = memScoped { CreatePrivateObjectSecurityEx(ParentDescriptor?.getPointer(this), CreatorDescriptor?.getPointer(this), NewDescriptor?.getPointer(this), ObjectType?.getPointer(this), IsContainerObject, AutoInheritFlags, Token?.getPointer(this), GenericMapping?.getPointer(this)) }

fun CreatePrivateObjectSecurityWithMultipleInheritance(ParentDescriptor: CPointer<*>?, CreatorDescriptor: CPointer<*>?, NewDescriptor: CPointer<*>?, ObjectTypes: CPointer<*>?, GuidCount: UInt, IsContainerObject: Int, AutoInheritFlags: UInt, Token: CPointer<*>?, GenericMapping: CPointer<*>?): Int = proc(procs, 34, "ADVAPI32.dll", "CreatePrivateObjectSecurityWithMultipleInheritance").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(ParentDescriptor), address(CreatorDescriptor), address(NewDescriptor), address(ObjectTypes), GuidCount.toInt(), IsContainerObject, AutoInheritFlags.toInt(), address(Token), address(GenericMapping))

fun CreatePrivateObjectSecurityWithMultipleInheritance(ParentDescriptor: CValuesRef<*>?, CreatorDescriptor: CValuesRef<*>?, NewDescriptor: CValuesRef<*>?, ObjectTypes: CValuesRef<*>?, GuidCount: UInt, IsContainerObject: Int, AutoInheritFlags: UInt, Token: CValuesRef<*>?, GenericMapping: CValuesRef<*>?): Int = memScoped { CreatePrivateObjectSecurityWithMultipleInheritance(ParentDescriptor?.getPointer(this), CreatorDescriptor?.getPointer(this), NewDescriptor?.getPointer(this), ObjectTypes?.getPointer(this), GuidCount, IsContainerObject, AutoInheritFlags, Token?.getPointer(this), GenericMapping?.getPointer(this)) }

fun CreateRestrictedToken(ExistingTokenHandle: CPointer<*>?, Flags: UInt, DisableSidCount: UInt, SidsToDisable: CPointer<*>?, DeletePrivilegeCount: UInt, PrivilegesToDelete: CPointer<*>?, RestrictedSidCount: UInt, SidsToRestrict: CPointer<*>?, NewTokenHandle: CPointer<*>?): Int = proc(procs, 35, "ADVAPI32.dll", "CreateRestrictedToken").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(ExistingTokenHandle), Flags.toInt(), DisableSidCount.toInt(), address(SidsToDisable), DeletePrivilegeCount.toInt(), address(PrivilegesToDelete), RestrictedSidCount.toInt(), address(SidsToRestrict), address(NewTokenHandle))

fun CreateRestrictedToken(ExistingTokenHandle: CValuesRef<*>?, Flags: UInt, DisableSidCount: UInt, SidsToDisable: CValuesRef<*>?, DeletePrivilegeCount: UInt, PrivilegesToDelete: CValuesRef<*>?, RestrictedSidCount: UInt, SidsToRestrict: CValuesRef<*>?, NewTokenHandle: CValuesRef<*>?): Int = memScoped { CreateRestrictedToken(ExistingTokenHandle?.getPointer(this), Flags, DisableSidCount, SidsToDisable?.getPointer(this), DeletePrivilegeCount, PrivilegesToDelete?.getPointer(this), RestrictedSidCount, SidsToRestrict?.getPointer(this), NewTokenHandle?.getPointer(this)) }

fun CreateWellKnownSid(WellKnownSidType: Int, DomainSid: CPointer<*>?, pSid: CPointer<*>?, cbSid: CPointer<*>?): Int = proc(procs, 36, "ADVAPI32.dll", "CreateWellKnownSid").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(WellKnownSidType, address(DomainSid), address(pSid), address(cbSid))

fun CreateWellKnownSid(WellKnownSidType: Int, DomainSid: CValuesRef<*>?, pSid: CValuesRef<*>?, cbSid: CValuesRef<*>?): Int = memScoped { CreateWellKnownSid(WellKnownSidType, DomainSid?.getPointer(this), pSid?.getPointer(this), cbSid?.getPointer(this)) }

fun EqualDomainSid(pSid1: CPointer<*>?, pSid2: CPointer<*>?, pfEqual: CPointer<*>?): Int = proc(procs, 37, "ADVAPI32.dll", "EqualDomainSid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSid1), address(pSid2), address(pfEqual))

fun EqualDomainSid(pSid1: CValuesRef<*>?, pSid2: CValuesRef<*>?, pfEqual: CValuesRef<*>?): Int = memScoped { EqualDomainSid(pSid1?.getPointer(this), pSid2?.getPointer(this), pfEqual?.getPointer(this)) }

fun DeleteAce(pAcl: CPointer<*>?, dwAceIndex: UInt): Int = proc(procs, 38, "ADVAPI32.dll", "DeleteAce").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pAcl), dwAceIndex.toInt())

fun DeleteAce(pAcl: CValuesRef<*>?, dwAceIndex: UInt): Int = memScoped { DeleteAce(pAcl?.getPointer(this), dwAceIndex) }

fun DestroyPrivateObjectSecurity(ObjectDescriptor: CPointer<*>?): Int = proc(procs, 39, "ADVAPI32.dll", "DestroyPrivateObjectSecurity").toCPointer<CFunction<(Long) -> Int>>()!!(address(ObjectDescriptor))

fun DestroyPrivateObjectSecurity(ObjectDescriptor: CValuesRef<*>?): Int = memScoped { DestroyPrivateObjectSecurity(ObjectDescriptor?.getPointer(this)) }

fun DuplicateToken(ExistingTokenHandle: CPointer<*>?, ImpersonationLevel: Int, DuplicateTokenHandle: CPointer<*>?): Int = proc(procs, 40, "ADVAPI32.dll", "DuplicateToken").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ExistingTokenHandle), ImpersonationLevel, address(DuplicateTokenHandle))

fun DuplicateToken(ExistingTokenHandle: CValuesRef<*>?, ImpersonationLevel: Int, DuplicateTokenHandle: CValuesRef<*>?): Int = memScoped { DuplicateToken(ExistingTokenHandle?.getPointer(this), ImpersonationLevel, DuplicateTokenHandle?.getPointer(this)) }

fun DuplicateTokenEx(hExistingToken: CPointer<*>?, dwDesiredAccess: UInt, lpTokenAttributes: CPointer<*>?, ImpersonationLevel: Int, TokenType: Int, phNewToken: CPointer<*>?): Int = proc(procs, 41, "ADVAPI32.dll", "DuplicateTokenEx").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hExistingToken), dwDesiredAccess.toInt(), address(lpTokenAttributes), ImpersonationLevel, TokenType, address(phNewToken))

fun DuplicateTokenEx(hExistingToken: CValuesRef<*>?, dwDesiredAccess: UInt, lpTokenAttributes: CValuesRef<*>?, ImpersonationLevel: Int, TokenType: Int, phNewToken: CValuesRef<*>?): Int = memScoped { DuplicateTokenEx(hExistingToken?.getPointer(this), dwDesiredAccess, lpTokenAttributes?.getPointer(this), ImpersonationLevel, TokenType, phNewToken?.getPointer(this)) }

fun EqualPrefixSid(pSid1: CPointer<*>?, pSid2: CPointer<*>?): Int = proc(procs, 42, "ADVAPI32.dll", "EqualPrefixSid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSid1), address(pSid2))

fun EqualPrefixSid(pSid1: CValuesRef<*>?, pSid2: CValuesRef<*>?): Int = memScoped { EqualPrefixSid(pSid1?.getPointer(this), pSid2?.getPointer(this)) }

fun EqualSid(pSid1: CPointer<*>?, pSid2: CPointer<*>?): Int = proc(procs, 43, "ADVAPI32.dll", "EqualSid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pSid1), address(pSid2))

fun EqualSid(pSid1: CValuesRef<*>?, pSid2: CValuesRef<*>?): Int = memScoped { EqualSid(pSid1?.getPointer(this), pSid2?.getPointer(this)) }

fun FindFirstFreeAce(pAcl: CPointer<*>?, pAce: CPointer<*>?): Int = proc(procs, 44, "ADVAPI32.dll", "FindFirstFreeAce").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pAcl), address(pAce))

fun FindFirstFreeAce(pAcl: CValuesRef<*>?, pAce: CValuesRef<*>?): Int = memScoped { FindFirstFreeAce(pAcl?.getPointer(this), pAce?.getPointer(this)) }

fun FreeSid(pSid: CPointer<*>?): COpaquePointer? = proc(procs, 45, "ADVAPI32.dll", "FreeSid").toCPointer<CFunction<(Long) -> Long>>()!!(address(pSid)).toCPointer<COpaque>()

fun FreeSid(pSid: CValuesRef<*>?): COpaquePointer? = memScoped { FreeSid(pSid?.getPointer(this)) }

fun GetAce(pAcl: CPointer<*>?, dwAceIndex: UInt, pAce: CPointer<*>?): Int = proc(procs, 46, "ADVAPI32.dll", "GetAce").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pAcl), dwAceIndex.toInt(), address(pAce))

fun GetAce(pAcl: CValuesRef<*>?, dwAceIndex: UInt, pAce: CValuesRef<*>?): Int = memScoped { GetAce(pAcl?.getPointer(this), dwAceIndex, pAce?.getPointer(this)) }

fun GetAclInformation(pAcl: CPointer<*>?, pAclInformation: CPointer<*>?, nAclInformationLength: UInt, dwAclInformationClass: Int): Int = proc(procs, 47, "ADVAPI32.dll", "GetAclInformation").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pAcl), address(pAclInformation), nAclInformationLength.toInt(), dwAclInformationClass)

fun GetAclInformation(pAcl: CValuesRef<*>?, pAclInformation: CValuesRef<*>?, nAclInformationLength: UInt, dwAclInformationClass: Int): Int = memScoped { GetAclInformation(pAcl?.getPointer(this), pAclInformation?.getPointer(this), nAclInformationLength, dwAclInformationClass) }

fun GetFileSecurityW(lpFileName: CPointer<*>?, RequestedInformation: UInt, pSecurityDescriptor: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 48, "ADVAPI32.dll", "GetFileSecurityW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(lpFileName), RequestedInformation.toInt(), address(pSecurityDescriptor), nLength.toInt(), address(lpnLengthNeeded))

fun GetFileSecurityW(lpFileName: CValuesRef<*>?, RequestedInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { GetFileSecurityW(lpFileName?.getPointer(this), RequestedInformation, pSecurityDescriptor?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun GetKernelObjectSecurity(Handle: CPointer<*>?, RequestedInformation: UInt, pSecurityDescriptor: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 49, "ADVAPI32.dll", "GetKernelObjectSecurity").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(Handle), RequestedInformation.toInt(), address(pSecurityDescriptor), nLength.toInt(), address(lpnLengthNeeded))

fun GetKernelObjectSecurity(Handle: CValuesRef<*>?, RequestedInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { GetKernelObjectSecurity(Handle?.getPointer(this), RequestedInformation, pSecurityDescriptor?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun GetLengthSid(pSid: CPointer<*>?): UInt = proc(procs, 50, "ADVAPI32.dll", "GetLengthSid").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSid)).toUInt()

fun GetLengthSid(pSid: CValuesRef<*>?): UInt = memScoped { GetLengthSid(pSid?.getPointer(this)) }

fun GetPrivateObjectSecurity(ObjectDescriptor: CPointer<*>?, SecurityInformation: UInt, ResultantDescriptor: CPointer<*>?, DescriptorLength: UInt, ReturnLength: CPointer<*>?): Int = proc(procs, 51, "ADVAPI32.dll", "GetPrivateObjectSecurity").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ObjectDescriptor), SecurityInformation.toInt(), address(ResultantDescriptor), DescriptorLength.toInt(), address(ReturnLength))

fun GetPrivateObjectSecurity(ObjectDescriptor: CValuesRef<*>?, SecurityInformation: UInt, ResultantDescriptor: CValuesRef<*>?, DescriptorLength: UInt, ReturnLength: CValuesRef<*>?): Int = memScoped { GetPrivateObjectSecurity(ObjectDescriptor?.getPointer(this), SecurityInformation, ResultantDescriptor?.getPointer(this), DescriptorLength, ReturnLength?.getPointer(this)) }

fun GetSecurityDescriptorControl(pSecurityDescriptor: CPointer<*>?, pControl: CPointer<*>?, lpdwRevision: CPointer<*>?): Int = proc(procs, 52, "ADVAPI32.dll", "GetSecurityDescriptorControl").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(pControl), address(lpdwRevision))

fun GetSecurityDescriptorControl(pSecurityDescriptor: CValuesRef<*>?, pControl: CValuesRef<*>?, lpdwRevision: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptorControl(pSecurityDescriptor?.getPointer(this), pControl?.getPointer(this), lpdwRevision?.getPointer(this)) }

fun GetSecurityDescriptorDacl(pSecurityDescriptor: CPointer<*>?, lpbDaclPresent: CPointer<*>?, pDacl: CPointer<*>?, lpbDaclDefaulted: CPointer<*>?): Int = proc(procs, 53, "ADVAPI32.dll", "GetSecurityDescriptorDacl").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(lpbDaclPresent), address(pDacl), address(lpbDaclDefaulted))

fun GetSecurityDescriptorDacl(pSecurityDescriptor: CValuesRef<*>?, lpbDaclPresent: CValuesRef<*>?, pDacl: CValuesRef<*>?, lpbDaclDefaulted: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptorDacl(pSecurityDescriptor?.getPointer(this), lpbDaclPresent?.getPointer(this), pDacl?.getPointer(this), lpbDaclDefaulted?.getPointer(this)) }

fun GetSecurityDescriptorGroup(pSecurityDescriptor: CPointer<*>?, pGroup: CPointer<*>?, lpbGroupDefaulted: CPointer<*>?): Int = proc(procs, 54, "ADVAPI32.dll", "GetSecurityDescriptorGroup").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(pGroup), address(lpbGroupDefaulted))

fun GetSecurityDescriptorGroup(pSecurityDescriptor: CValuesRef<*>?, pGroup: CValuesRef<*>?, lpbGroupDefaulted: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptorGroup(pSecurityDescriptor?.getPointer(this), pGroup?.getPointer(this), lpbGroupDefaulted?.getPointer(this)) }

fun GetSecurityDescriptorLength(pSecurityDescriptor: CPointer<*>?): UInt = proc(procs, 55, "ADVAPI32.dll", "GetSecurityDescriptorLength").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSecurityDescriptor)).toUInt()

fun GetSecurityDescriptorLength(pSecurityDescriptor: CValuesRef<*>?): UInt = memScoped { GetSecurityDescriptorLength(pSecurityDescriptor?.getPointer(this)) }

fun GetSecurityDescriptorOwner(pSecurityDescriptor: CPointer<*>?, pOwner: CPointer<*>?, lpbOwnerDefaulted: CPointer<*>?): Int = proc(procs, 56, "ADVAPI32.dll", "GetSecurityDescriptorOwner").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(pOwner), address(lpbOwnerDefaulted))

fun GetSecurityDescriptorOwner(pSecurityDescriptor: CValuesRef<*>?, pOwner: CValuesRef<*>?, lpbOwnerDefaulted: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptorOwner(pSecurityDescriptor?.getPointer(this), pOwner?.getPointer(this), lpbOwnerDefaulted?.getPointer(this)) }

fun GetSecurityDescriptorRMControl(SecurityDescriptor: CPointer<*>?, RMControl: CPointer<*>?): UInt = proc(procs, 57, "ADVAPI32.dll", "GetSecurityDescriptorRMControl").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SecurityDescriptor), address(RMControl)).toUInt()

fun GetSecurityDescriptorRMControl(SecurityDescriptor: CValuesRef<*>?, RMControl: CValuesRef<*>?): UInt = memScoped { GetSecurityDescriptorRMControl(SecurityDescriptor?.getPointer(this), RMControl?.getPointer(this)) }

fun GetSecurityDescriptorSacl(pSecurityDescriptor: CPointer<*>?, lpbSaclPresent: CPointer<*>?, pSacl: CPointer<*>?, lpbSaclDefaulted: CPointer<*>?): Int = proc(procs, 58, "ADVAPI32.dll", "GetSecurityDescriptorSacl").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSecurityDescriptor), address(lpbSaclPresent), address(pSacl), address(lpbSaclDefaulted))

fun GetSecurityDescriptorSacl(pSecurityDescriptor: CValuesRef<*>?, lpbSaclPresent: CValuesRef<*>?, pSacl: CValuesRef<*>?, lpbSaclDefaulted: CValuesRef<*>?): Int = memScoped { GetSecurityDescriptorSacl(pSecurityDescriptor?.getPointer(this), lpbSaclPresent?.getPointer(this), pSacl?.getPointer(this), lpbSaclDefaulted?.getPointer(this)) }

fun GetSidIdentifierAuthority(pSid: CPointer<*>?): COpaquePointer? = proc(procs, 59, "ADVAPI32.dll", "GetSidIdentifierAuthority").toCPointer<CFunction<(Long) -> Long>>()!!(address(pSid)).toCPointer<COpaque>()

fun GetSidIdentifierAuthority(pSid: CValuesRef<*>?): COpaquePointer? = memScoped { GetSidIdentifierAuthority(pSid?.getPointer(this)) }

fun GetSidLengthRequired(nSubAuthorityCount: UByte): UInt = proc(procs, 60, "ADVAPI32.dll", "GetSidLengthRequired").toCPointer<CFunction<(Int) -> Int>>()!!(nSubAuthorityCount.toInt()).toUInt()

fun GetSidSubAuthority(pSid: CPointer<*>?, nSubAuthority: UInt): COpaquePointer? = proc(procs, 61, "ADVAPI32.dll", "GetSidSubAuthority").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pSid), nSubAuthority.toInt()).toCPointer<COpaque>()

fun GetSidSubAuthority(pSid: CValuesRef<*>?, nSubAuthority: UInt): COpaquePointer? = memScoped { GetSidSubAuthority(pSid?.getPointer(this), nSubAuthority) }

fun GetSidSubAuthorityCount(pSid: CPointer<*>?): COpaquePointer? = proc(procs, 62, "ADVAPI32.dll", "GetSidSubAuthorityCount").toCPointer<CFunction<(Long) -> Long>>()!!(address(pSid)).toCPointer<COpaque>()

fun GetSidSubAuthorityCount(pSid: CValuesRef<*>?): COpaquePointer? = memScoped { GetSidSubAuthorityCount(pSid?.getPointer(this)) }

fun GetTokenInformation(TokenHandle: CPointer<*>?, TokenInformationClass: Int, TokenInformation: CPointer<*>?, TokenInformationLength: UInt, ReturnLength: CPointer<*>?): Int = proc(procs, 63, "ADVAPI32.dll", "GetTokenInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(TokenHandle), TokenInformationClass, address(TokenInformation), TokenInformationLength.toInt(), address(ReturnLength))

fun GetTokenInformation(TokenHandle: CValuesRef<*>?, TokenInformationClass: Int, TokenInformation: CValuesRef<*>?, TokenInformationLength: UInt, ReturnLength: CValuesRef<*>?): Int = memScoped { GetTokenInformation(TokenHandle?.getPointer(this), TokenInformationClass, TokenInformation?.getPointer(this), TokenInformationLength, ReturnLength?.getPointer(this)) }

fun GetWindowsAccountDomainSid(pSid: CPointer<*>?, pDomainSid: CPointer<*>?, cbDomainSid: CPointer<*>?): Int = proc(procs, 64, "ADVAPI32.dll", "GetWindowsAccountDomainSid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSid), address(pDomainSid), address(cbDomainSid))

fun GetWindowsAccountDomainSid(pSid: CValuesRef<*>?, pDomainSid: CValuesRef<*>?, cbDomainSid: CValuesRef<*>?): Int = memScoped { GetWindowsAccountDomainSid(pSid?.getPointer(this), pDomainSid?.getPointer(this), cbDomainSid?.getPointer(this)) }

fun ImpersonateAnonymousToken(ThreadHandle: CPointer<*>?): Int = proc(procs, 65, "ADVAPI32.dll", "ImpersonateAnonymousToken").toCPointer<CFunction<(Long) -> Int>>()!!(address(ThreadHandle))

fun ImpersonateAnonymousToken(ThreadHandle: CValuesRef<*>?): Int = memScoped { ImpersonateAnonymousToken(ThreadHandle?.getPointer(this)) }

fun ImpersonateLoggedOnUser(hToken: CPointer<*>?): Int = proc(procs, 66, "ADVAPI32.dll", "ImpersonateLoggedOnUser").toCPointer<CFunction<(Long) -> Int>>()!!(address(hToken))

fun ImpersonateLoggedOnUser(hToken: CValuesRef<*>?): Int = memScoped { ImpersonateLoggedOnUser(hToken?.getPointer(this)) }

fun ImpersonateSelf(ImpersonationLevel: Int): Int = proc(procs, 67, "ADVAPI32.dll", "ImpersonateSelf").toCPointer<CFunction<(Int) -> Int>>()!!(ImpersonationLevel)

fun InitializeAcl(pAcl: CPointer<*>?, nAclLength: UInt, dwAclRevision: UInt): Int = proc(procs, 68, "ADVAPI32.dll", "InitializeAcl").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pAcl), nAclLength.toInt(), dwAclRevision.toInt())

fun InitializeAcl(pAcl: CValuesRef<*>?, nAclLength: UInt, dwAclRevision: UInt): Int = memScoped { InitializeAcl(pAcl?.getPointer(this), nAclLength, dwAclRevision) }

fun InitializeSecurityDescriptor(pSecurityDescriptor: CPointer<*>?, dwRevision: UInt): Int = proc(procs, 69, "ADVAPI32.dll", "InitializeSecurityDescriptor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pSecurityDescriptor), dwRevision.toInt())

fun InitializeSecurityDescriptor(pSecurityDescriptor: CValuesRef<*>?, dwRevision: UInt): Int = memScoped { InitializeSecurityDescriptor(pSecurityDescriptor?.getPointer(this), dwRevision) }

fun InitializeSid(Sid: CPointer<*>?, pIdentifierAuthority: CPointer<*>?, nSubAuthorityCount: UByte): Int = proc(procs, 70, "ADVAPI32.dll", "InitializeSid").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Sid), address(pIdentifierAuthority), nSubAuthorityCount.toInt())

fun InitializeSid(Sid: CValuesRef<*>?, pIdentifierAuthority: CValuesRef<*>?, nSubAuthorityCount: UByte): Int = memScoped { InitializeSid(Sid?.getPointer(this), pIdentifierAuthority?.getPointer(this), nSubAuthorityCount) }

fun IsTokenRestricted(TokenHandle: CPointer<*>?): Int = proc(procs, 71, "ADVAPI32.dll", "IsTokenRestricted").toCPointer<CFunction<(Long) -> Int>>()!!(address(TokenHandle))

fun IsTokenRestricted(TokenHandle: CValuesRef<*>?): Int = memScoped { IsTokenRestricted(TokenHandle?.getPointer(this)) }

fun IsValidAcl(pAcl: CPointer<*>?): Int = proc(procs, 72, "ADVAPI32.dll", "IsValidAcl").toCPointer<CFunction<(Long) -> Int>>()!!(address(pAcl))

fun IsValidAcl(pAcl: CValuesRef<*>?): Int = memScoped { IsValidAcl(pAcl?.getPointer(this)) }

fun IsValidSecurityDescriptor(pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 73, "ADVAPI32.dll", "IsValidSecurityDescriptor").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSecurityDescriptor))

fun IsValidSecurityDescriptor(pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { IsValidSecurityDescriptor(pSecurityDescriptor?.getPointer(this)) }

fun IsValidSid(pSid: CPointer<*>?): Int = proc(procs, 74, "ADVAPI32.dll", "IsValidSid").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSid))

fun IsValidSid(pSid: CValuesRef<*>?): Int = memScoped { IsValidSid(pSid?.getPointer(this)) }

fun IsWellKnownSid(pSid: CPointer<*>?, WellKnownSidType: Int): Int = proc(procs, 75, "ADVAPI32.dll", "IsWellKnownSid").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pSid), WellKnownSidType)

fun IsWellKnownSid(pSid: CValuesRef<*>?, WellKnownSidType: Int): Int = memScoped { IsWellKnownSid(pSid?.getPointer(this), WellKnownSidType) }

fun MakeAbsoluteSD(pSelfRelativeSecurityDescriptor: CPointer<*>?, pAbsoluteSecurityDescriptor: CPointer<*>?, lpdwAbsoluteSecurityDescriptorSize: CPointer<*>?, pDacl: CPointer<*>?, lpdwDaclSize: CPointer<*>?, pSacl: CPointer<*>?, lpdwSaclSize: CPointer<*>?, pOwner: CPointer<*>?, lpdwOwnerSize: CPointer<*>?, pPrimaryGroup: CPointer<*>?, lpdwPrimaryGroupSize: CPointer<*>?): Int = proc(procs, 76, "ADVAPI32.dll", "MakeAbsoluteSD").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSelfRelativeSecurityDescriptor), address(pAbsoluteSecurityDescriptor), address(lpdwAbsoluteSecurityDescriptorSize), address(pDacl), address(lpdwDaclSize), address(pSacl), address(lpdwSaclSize), address(pOwner), address(lpdwOwnerSize), address(pPrimaryGroup), address(lpdwPrimaryGroupSize))

fun MakeAbsoluteSD(pSelfRelativeSecurityDescriptor: CValuesRef<*>?, pAbsoluteSecurityDescriptor: CValuesRef<*>?, lpdwAbsoluteSecurityDescriptorSize: CValuesRef<*>?, pDacl: CValuesRef<*>?, lpdwDaclSize: CValuesRef<*>?, pSacl: CValuesRef<*>?, lpdwSaclSize: CValuesRef<*>?, pOwner: CValuesRef<*>?, lpdwOwnerSize: CValuesRef<*>?, pPrimaryGroup: CValuesRef<*>?, lpdwPrimaryGroupSize: CValuesRef<*>?): Int = memScoped { MakeAbsoluteSD(pSelfRelativeSecurityDescriptor?.getPointer(this), pAbsoluteSecurityDescriptor?.getPointer(this), lpdwAbsoluteSecurityDescriptorSize?.getPointer(this), pDacl?.getPointer(this), lpdwDaclSize?.getPointer(this), pSacl?.getPointer(this), lpdwSaclSize?.getPointer(this), pOwner?.getPointer(this), lpdwOwnerSize?.getPointer(this), pPrimaryGroup?.getPointer(this), lpdwPrimaryGroupSize?.getPointer(this)) }

fun MakeSelfRelativeSD(pAbsoluteSecurityDescriptor: CPointer<*>?, pSelfRelativeSecurityDescriptor: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 77, "ADVAPI32.dll", "MakeSelfRelativeSD").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pAbsoluteSecurityDescriptor), address(pSelfRelativeSecurityDescriptor), address(lpdwBufferLength))

fun MakeSelfRelativeSD(pAbsoluteSecurityDescriptor: CValuesRef<*>?, pSelfRelativeSecurityDescriptor: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { MakeSelfRelativeSD(pAbsoluteSecurityDescriptor?.getPointer(this), pSelfRelativeSecurityDescriptor?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun MapGenericMask(AccessMask: CPointer<*>?, GenericMapping: CPointer<*>?): Unit = proc(procs, 78, "ADVAPI32.dll", "MapGenericMask").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(AccessMask), address(GenericMapping))

fun MapGenericMask(AccessMask: CValuesRef<*>?, GenericMapping: CValuesRef<*>?): Unit = memScoped { MapGenericMask(AccessMask?.getPointer(this), GenericMapping?.getPointer(this)) }

fun ObjectCloseAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, GenerateOnClose: Int): Int = proc(procs, 79, "ADVAPI32.dll", "ObjectCloseAuditAlarmW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(SubsystemName), address(HandleId), GenerateOnClose)

fun ObjectCloseAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, GenerateOnClose: Int): Int = memScoped { ObjectCloseAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), GenerateOnClose) }

fun ObjectDeleteAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, GenerateOnClose: Int): Int = proc(procs, 80, "ADVAPI32.dll", "ObjectDeleteAuditAlarmW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(SubsystemName), address(HandleId), GenerateOnClose)

fun ObjectDeleteAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, GenerateOnClose: Int): Int = memScoped { ObjectDeleteAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), GenerateOnClose) }

fun ObjectOpenAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, pSecurityDescriptor: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, GrantedAccess: UInt, Privileges: CPointer<*>?, ObjectCreation: Int, AccessGranted: Int, GenerateOnClose: CPointer<*>?): Int = proc(procs, 81, "ADVAPI32.dll", "ObjectOpenAuditAlarmW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(pSecurityDescriptor), address(ClientToken), DesiredAccess.toInt(), GrantedAccess.toInt(), address(Privileges), ObjectCreation, AccessGranted, address(GenerateOnClose))

fun ObjectOpenAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, pSecurityDescriptor: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, GrantedAccess: UInt, Privileges: CValuesRef<*>?, ObjectCreation: Int, AccessGranted: Int, GenerateOnClose: CValuesRef<*>?): Int = memScoped { ObjectOpenAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), pSecurityDescriptor?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, GrantedAccess, Privileges?.getPointer(this), ObjectCreation, AccessGranted, GenerateOnClose?.getPointer(this)) }

fun ObjectPrivilegeAuditAlarmW(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, Privileges: CPointer<*>?, AccessGranted: Int): Int = proc(procs, 82, "ADVAPI32.dll", "ObjectPrivilegeAuditAlarmW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ClientToken), DesiredAccess.toInt(), address(Privileges), AccessGranted)

fun ObjectPrivilegeAuditAlarmW(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, Privileges: CValuesRef<*>?, AccessGranted: Int): Int = memScoped { ObjectPrivilegeAuditAlarmW(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, Privileges?.getPointer(this), AccessGranted) }

fun PrivilegeCheck(ClientToken: CPointer<*>?, RequiredPrivileges: CPointer<*>?, pfResult: CPointer<*>?): Int = proc(procs, 83, "ADVAPI32.dll", "PrivilegeCheck").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ClientToken), address(RequiredPrivileges), address(pfResult))

fun PrivilegeCheck(ClientToken: CValuesRef<*>?, RequiredPrivileges: CValuesRef<*>?, pfResult: CValuesRef<*>?): Int = memScoped { PrivilegeCheck(ClientToken?.getPointer(this), RequiredPrivileges?.getPointer(this), pfResult?.getPointer(this)) }

fun PrivilegedServiceAuditAlarmW(SubsystemName: CPointer<*>?, ServiceName: CPointer<*>?, ClientToken: CPointer<*>?, Privileges: CPointer<*>?, AccessGranted: Int): Int = proc(procs, 84, "ADVAPI32.dll", "PrivilegedServiceAuditAlarmW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(SubsystemName), address(ServiceName), address(ClientToken), address(Privileges), AccessGranted)

fun PrivilegedServiceAuditAlarmW(SubsystemName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, ClientToken: CValuesRef<*>?, Privileges: CValuesRef<*>?, AccessGranted: Int): Int = memScoped { PrivilegedServiceAuditAlarmW(SubsystemName?.getPointer(this), ServiceName?.getPointer(this), ClientToken?.getPointer(this), Privileges?.getPointer(this), AccessGranted) }

fun QuerySecurityAccessMask(SecurityInformation: UInt, DesiredAccess: CPointer<*>?): Unit = proc(procs, 85, "ADVAPI32.dll", "QuerySecurityAccessMask").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(SecurityInformation.toInt(), address(DesiredAccess))

fun QuerySecurityAccessMask(SecurityInformation: UInt, DesiredAccess: CValuesRef<*>?): Unit = memScoped { QuerySecurityAccessMask(SecurityInformation, DesiredAccess?.getPointer(this)) }

fun RevertToSelf(): Int = proc(procs, 86, "ADVAPI32.dll", "RevertToSelf").toCPointer<CFunction<() -> Int>>()!!()

fun SetAclInformation(pAcl: CPointer<*>?, pAclInformation: CPointer<*>?, nAclInformationLength: UInt, dwAclInformationClass: Int): Int = proc(procs, 87, "ADVAPI32.dll", "SetAclInformation").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pAcl), address(pAclInformation), nAclInformationLength.toInt(), dwAclInformationClass)

fun SetAclInformation(pAcl: CValuesRef<*>?, pAclInformation: CValuesRef<*>?, nAclInformationLength: UInt, dwAclInformationClass: Int): Int = memScoped { SetAclInformation(pAcl?.getPointer(this), pAclInformation?.getPointer(this), nAclInformationLength, dwAclInformationClass) }

fun SetFileSecurityW(lpFileName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 88, "ADVAPI32.dll", "SetFileSecurityW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), SecurityInformation.toInt(), address(pSecurityDescriptor))

fun SetFileSecurityW(lpFileName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { SetFileSecurityW(lpFileName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun SetKernelObjectSecurity(Handle: CPointer<*>?, SecurityInformation: UInt, SecurityDescriptor: CPointer<*>?): Int = proc(procs, 89, "ADVAPI32.dll", "SetKernelObjectSecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Handle), SecurityInformation.toInt(), address(SecurityDescriptor))

fun SetKernelObjectSecurity(Handle: CValuesRef<*>?, SecurityInformation: UInt, SecurityDescriptor: CValuesRef<*>?): Int = memScoped { SetKernelObjectSecurity(Handle?.getPointer(this), SecurityInformation, SecurityDescriptor?.getPointer(this)) }

fun SetPrivateObjectSecurity(SecurityInformation: UInt, ModificationDescriptor: CPointer<*>?, ObjectsSecurityDescriptor: CPointer<*>?, GenericMapping: CPointer<*>?, Token: CPointer<*>?): Int = proc(procs, 90, "ADVAPI32.dll", "SetPrivateObjectSecurity").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(SecurityInformation.toInt(), address(ModificationDescriptor), address(ObjectsSecurityDescriptor), address(GenericMapping), address(Token))

fun SetPrivateObjectSecurity(SecurityInformation: UInt, ModificationDescriptor: CValuesRef<*>?, ObjectsSecurityDescriptor: CValuesRef<*>?, GenericMapping: CValuesRef<*>?, Token: CValuesRef<*>?): Int = memScoped { SetPrivateObjectSecurity(SecurityInformation, ModificationDescriptor?.getPointer(this), ObjectsSecurityDescriptor?.getPointer(this), GenericMapping?.getPointer(this), Token?.getPointer(this)) }

fun SetPrivateObjectSecurityEx(SecurityInformation: UInt, ModificationDescriptor: CPointer<*>?, ObjectsSecurityDescriptor: CPointer<*>?, AutoInheritFlags: UInt, GenericMapping: CPointer<*>?, Token: CPointer<*>?): Int = proc(procs, 91, "ADVAPI32.dll", "SetPrivateObjectSecurityEx").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long) -> Int>>()!!(SecurityInformation.toInt(), address(ModificationDescriptor), address(ObjectsSecurityDescriptor), AutoInheritFlags.toInt(), address(GenericMapping), address(Token))

fun SetPrivateObjectSecurityEx(SecurityInformation: UInt, ModificationDescriptor: CValuesRef<*>?, ObjectsSecurityDescriptor: CValuesRef<*>?, AutoInheritFlags: UInt, GenericMapping: CValuesRef<*>?, Token: CValuesRef<*>?): Int = memScoped { SetPrivateObjectSecurityEx(SecurityInformation, ModificationDescriptor?.getPointer(this), ObjectsSecurityDescriptor?.getPointer(this), AutoInheritFlags, GenericMapping?.getPointer(this), Token?.getPointer(this)) }

fun SetSecurityAccessMask(SecurityInformation: UInt, DesiredAccess: CPointer<*>?): Unit = proc(procs, 92, "ADVAPI32.dll", "SetSecurityAccessMask").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(SecurityInformation.toInt(), address(DesiredAccess))

fun SetSecurityAccessMask(SecurityInformation: UInt, DesiredAccess: CValuesRef<*>?): Unit = memScoped { SetSecurityAccessMask(SecurityInformation, DesiredAccess?.getPointer(this)) }

fun SetSecurityDescriptorControl(pSecurityDescriptor: CPointer<*>?, ControlBitsOfInterest: UShort, ControlBitsToSet: UShort): Int = proc(procs, 93, "ADVAPI32.dll", "SetSecurityDescriptorControl").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pSecurityDescriptor), ControlBitsOfInterest.toInt(), ControlBitsToSet.toInt())

fun SetSecurityDescriptorControl(pSecurityDescriptor: CValuesRef<*>?, ControlBitsOfInterest: UShort, ControlBitsToSet: UShort): Int = memScoped { SetSecurityDescriptorControl(pSecurityDescriptor?.getPointer(this), ControlBitsOfInterest, ControlBitsToSet) }

fun SetSecurityDescriptorDacl(pSecurityDescriptor: CPointer<*>?, bDaclPresent: Int, pDacl: CPointer<*>?, bDaclDefaulted: Int): Int = proc(procs, 94, "ADVAPI32.dll", "SetSecurityDescriptorDacl").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pSecurityDescriptor), bDaclPresent, address(pDacl), bDaclDefaulted)

fun SetSecurityDescriptorDacl(pSecurityDescriptor: CValuesRef<*>?, bDaclPresent: Int, pDacl: CValuesRef<*>?, bDaclDefaulted: Int): Int = memScoped { SetSecurityDescriptorDacl(pSecurityDescriptor?.getPointer(this), bDaclPresent, pDacl?.getPointer(this), bDaclDefaulted) }

fun SetSecurityDescriptorGroup(pSecurityDescriptor: CPointer<*>?, pGroup: CPointer<*>?, bGroupDefaulted: Int): Int = proc(procs, 95, "ADVAPI32.dll", "SetSecurityDescriptorGroup").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pSecurityDescriptor), address(pGroup), bGroupDefaulted)

fun SetSecurityDescriptorGroup(pSecurityDescriptor: CValuesRef<*>?, pGroup: CValuesRef<*>?, bGroupDefaulted: Int): Int = memScoped { SetSecurityDescriptorGroup(pSecurityDescriptor?.getPointer(this), pGroup?.getPointer(this), bGroupDefaulted) }

fun SetSecurityDescriptorOwner(pSecurityDescriptor: CPointer<*>?, pOwner: CPointer<*>?, bOwnerDefaulted: Int): Int = proc(procs, 96, "ADVAPI32.dll", "SetSecurityDescriptorOwner").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pSecurityDescriptor), address(pOwner), bOwnerDefaulted)

fun SetSecurityDescriptorOwner(pSecurityDescriptor: CValuesRef<*>?, pOwner: CValuesRef<*>?, bOwnerDefaulted: Int): Int = memScoped { SetSecurityDescriptorOwner(pSecurityDescriptor?.getPointer(this), pOwner?.getPointer(this), bOwnerDefaulted) }

fun SetSecurityDescriptorRMControl(SecurityDescriptor: CPointer<*>?, RMControl: CPointer<*>?): UInt = proc(procs, 97, "ADVAPI32.dll", "SetSecurityDescriptorRMControl").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SecurityDescriptor), address(RMControl)).toUInt()

fun SetSecurityDescriptorRMControl(SecurityDescriptor: CValuesRef<*>?, RMControl: CValuesRef<*>?): UInt = memScoped { SetSecurityDescriptorRMControl(SecurityDescriptor?.getPointer(this), RMControl?.getPointer(this)) }

fun SetSecurityDescriptorSacl(pSecurityDescriptor: CPointer<*>?, bSaclPresent: Int, pSacl: CPointer<*>?, bSaclDefaulted: Int): Int = proc(procs, 98, "ADVAPI32.dll", "SetSecurityDescriptorSacl").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pSecurityDescriptor), bSaclPresent, address(pSacl), bSaclDefaulted)

fun SetSecurityDescriptorSacl(pSecurityDescriptor: CValuesRef<*>?, bSaclPresent: Int, pSacl: CValuesRef<*>?, bSaclDefaulted: Int): Int = memScoped { SetSecurityDescriptorSacl(pSecurityDescriptor?.getPointer(this), bSaclPresent, pSacl?.getPointer(this), bSaclDefaulted) }

fun SetTokenInformation(TokenHandle: CPointer<*>?, TokenInformationClass: Int, TokenInformation: CPointer<*>?, TokenInformationLength: UInt): Int = proc(procs, 99, "ADVAPI32.dll", "SetTokenInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(TokenHandle), TokenInformationClass, address(TokenInformation), TokenInformationLength.toInt())

fun SetTokenInformation(TokenHandle: CValuesRef<*>?, TokenInformationClass: Int, TokenInformation: CValuesRef<*>?, TokenInformationLength: UInt): Int = memScoped { SetTokenInformation(TokenHandle?.getPointer(this), TokenInformationClass, TokenInformation?.getPointer(this), TokenInformationLength) }

fun SetCachedSigningLevel(SourceFiles: CPointer<*>?, SourceFileCount: UInt, Flags: UInt, TargetFile: CPointer<*>?): Int = proc(procs, 100, "KERNEL32.dll", "SetCachedSigningLevel").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(SourceFiles), SourceFileCount.toInt(), Flags.toInt(), address(TargetFile))

fun SetCachedSigningLevel(SourceFiles: CValuesRef<*>?, SourceFileCount: UInt, Flags: UInt, TargetFile: CValuesRef<*>?): Int = memScoped { SetCachedSigningLevel(SourceFiles?.getPointer(this), SourceFileCount, Flags, TargetFile?.getPointer(this)) }

fun GetCachedSigningLevel(File: CPointer<*>?, Flags: CPointer<*>?, SigningLevel: CPointer<*>?, Thumbprint: CPointer<*>?, ThumbprintSize: CPointer<*>?, ThumbprintAlgorithm: CPointer<*>?): Int = proc(procs, 101, "KERNEL32.dll", "GetCachedSigningLevel").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(File), address(Flags), address(SigningLevel), address(Thumbprint), address(ThumbprintSize), address(ThumbprintAlgorithm))

fun GetCachedSigningLevel(File: CValuesRef<*>?, Flags: CValuesRef<*>?, SigningLevel: CValuesRef<*>?, Thumbprint: CValuesRef<*>?, ThumbprintSize: CValuesRef<*>?, ThumbprintAlgorithm: CValuesRef<*>?): Int = memScoped { GetCachedSigningLevel(File?.getPointer(this), Flags?.getPointer(this), SigningLevel?.getPointer(this), Thumbprint?.getPointer(this), ThumbprintSize?.getPointer(this), ThumbprintAlgorithm?.getPointer(this)) }

fun DeriveCapabilitySidsFromName(CapName: CPointer<*>?, CapabilityGroupSids: CPointer<*>?, CapabilityGroupSidCount: CPointer<*>?, CapabilitySids: CPointer<*>?, CapabilitySidCount: CPointer<*>?): Int = proc(procs, 102, "api-ms-win-security-base-l1-2-2.dll", "DeriveCapabilitySidsFromName").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(CapName), address(CapabilityGroupSids), address(CapabilityGroupSidCount), address(CapabilitySids), address(CapabilitySidCount))

fun DeriveCapabilitySidsFromName(CapName: CValuesRef<*>?, CapabilityGroupSids: CValuesRef<*>?, CapabilityGroupSidCount: CValuesRef<*>?, CapabilitySids: CValuesRef<*>?, CapabilitySidCount: CValuesRef<*>?): Int = memScoped { DeriveCapabilitySidsFromName(CapName?.getPointer(this), CapabilityGroupSids?.getPointer(this), CapabilityGroupSidCount?.getPointer(this), CapabilitySids?.getPointer(this), CapabilitySidCount?.getPointer(this)) }

fun RtlNormalizeSecurityDescriptor(SecurityDescriptor: CPointer<*>?, SecurityDescriptorLength: UInt, NewSecurityDescriptor: CPointer<*>?, NewSecurityDescriptorLength: CPointer<*>?, CheckOnly: UByte): UByte = proc(procs, 103, "ntdll.dll", "RtlNormalizeSecurityDescriptor").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(SecurityDescriptor), SecurityDescriptorLength.toInt(), address(NewSecurityDescriptor), address(NewSecurityDescriptorLength), CheckOnly.toInt()).toUByte()

fun RtlNormalizeSecurityDescriptor(SecurityDescriptor: CValuesRef<*>?, SecurityDescriptorLength: UInt, NewSecurityDescriptor: CValuesRef<*>?, NewSecurityDescriptorLength: CValuesRef<*>?, CheckOnly: UByte): UByte = memScoped { RtlNormalizeSecurityDescriptor(SecurityDescriptor?.getPointer(this), SecurityDescriptorLength, NewSecurityDescriptor?.getPointer(this), NewSecurityDescriptorLength?.getPointer(this), CheckOnly) }

fun SetUserObjectSecurity(hObj: CPointer<*>?, pSIRequested: CPointer<*>?, pSID: CPointer<*>?): Int = proc(procs, 104, "USER32.dll", "SetUserObjectSecurity").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hObj), address(pSIRequested), address(pSID))

fun SetUserObjectSecurity(hObj: CValuesRef<*>?, pSIRequested: CValuesRef<*>?, pSID: CValuesRef<*>?): Int = memScoped { SetUserObjectSecurity(hObj?.getPointer(this), pSIRequested?.getPointer(this), pSID?.getPointer(this)) }

fun GetUserObjectSecurity(hObj: CPointer<*>?, pSIRequested: CPointer<*>?, pSID: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 105, "USER32.dll", "GetUserObjectSecurity").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hObj), address(pSIRequested), address(pSID), nLength.toInt(), address(lpnLengthNeeded))

fun GetUserObjectSecurity(hObj: CValuesRef<*>?, pSIRequested: CValuesRef<*>?, pSID: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { GetUserObjectSecurity(hObj?.getPointer(this), pSIRequested?.getPointer(this), pSID?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun AccessCheckAndAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, DesiredAccess: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccess: CPointer<*>?, AccessStatus: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 106, "ADVAPI32.dll", "AccessCheckAndAuditAlarmA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), DesiredAccess.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccess), address(AccessStatus), address(pfGenerateOnClose))

fun AccessCheckAndAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, DesiredAccess: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccess: CValuesRef<*>?, AccessStatus: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckAndAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), DesiredAccess, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccess?.getPointer(this), AccessStatus?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AccessCheckByTypeAndAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccess: CPointer<*>?, AccessStatus: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 107, "ADVAPI32.dll", "AccessCheckByTypeAndAuditAlarmA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), address(PrincipalSelfSid), DesiredAccess.toInt(), AuditType, Flags.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccess), address(AccessStatus), address(pfGenerateOnClose))

fun AccessCheckByTypeAndAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccess: CValuesRef<*>?, AccessStatus: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeAndAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), DesiredAccess, AuditType, Flags, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccess?.getPointer(this), AccessStatus?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AccessCheckByTypeResultListAndAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccess: CPointer<*>?, AccessStatusList: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 108, "ADVAPI32.dll", "AccessCheckByTypeResultListAndAuditAlarmA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), address(PrincipalSelfSid), DesiredAccess.toInt(), AuditType, Flags.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccess), address(AccessStatusList), address(pfGenerateOnClose))

fun AccessCheckByTypeResultListAndAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccess: CValuesRef<*>?, AccessStatusList: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeResultListAndAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), DesiredAccess, AuditType, Flags, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccess?.getPointer(this), AccessStatusList?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun AccessCheckByTypeResultListAndAuditAlarmByHandleA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ClientToken: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, SecurityDescriptor: CPointer<*>?, PrincipalSelfSid: CPointer<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CPointer<*>?, ObjectTypeListLength: UInt, GenericMapping: CPointer<*>?, ObjectCreation: Int, GrantedAccess: CPointer<*>?, AccessStatusList: CPointer<*>?, pfGenerateOnClose: CPointer<*>?): Int = proc(procs, 109, "ADVAPI32.dll", "AccessCheckByTypeResultListAndAuditAlarmByHandleA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ClientToken), address(ObjectTypeName), address(ObjectName), address(SecurityDescriptor), address(PrincipalSelfSid), DesiredAccess.toInt(), AuditType, Flags.toInt(), address(ObjectTypeList), ObjectTypeListLength.toInt(), address(GenericMapping), ObjectCreation, address(GrantedAccess), address(AccessStatusList), address(pfGenerateOnClose))

fun AccessCheckByTypeResultListAndAuditAlarmByHandleA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ClientToken: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, PrincipalSelfSid: CValuesRef<*>?, DesiredAccess: UInt, AuditType: Int, Flags: UInt, ObjectTypeList: CValuesRef<*>?, ObjectTypeListLength: UInt, GenericMapping: CValuesRef<*>?, ObjectCreation: Int, GrantedAccess: CValuesRef<*>?, AccessStatusList: CValuesRef<*>?, pfGenerateOnClose: CValuesRef<*>?): Int = memScoped { AccessCheckByTypeResultListAndAuditAlarmByHandleA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ClientToken?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), SecurityDescriptor?.getPointer(this), PrincipalSelfSid?.getPointer(this), DesiredAccess, AuditType, Flags, ObjectTypeList?.getPointer(this), ObjectTypeListLength, GenericMapping?.getPointer(this), ObjectCreation, GrantedAccess?.getPointer(this), AccessStatusList?.getPointer(this), pfGenerateOnClose?.getPointer(this)) }

fun ObjectOpenAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ObjectTypeName: CPointer<*>?, ObjectName: CPointer<*>?, pSecurityDescriptor: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, GrantedAccess: UInt, Privileges: CPointer<*>?, ObjectCreation: Int, AccessGranted: Int, GenerateOnClose: CPointer<*>?): Int = proc(procs, 110, "ADVAPI32.dll", "ObjectOpenAuditAlarmA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ObjectTypeName), address(ObjectName), address(pSecurityDescriptor), address(ClientToken), DesiredAccess.toInt(), GrantedAccess.toInt(), address(Privileges), ObjectCreation, AccessGranted, address(GenerateOnClose))

fun ObjectOpenAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ObjectTypeName: CValuesRef<*>?, ObjectName: CValuesRef<*>?, pSecurityDescriptor: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, GrantedAccess: UInt, Privileges: CValuesRef<*>?, ObjectCreation: Int, AccessGranted: Int, GenerateOnClose: CValuesRef<*>?): Int = memScoped { ObjectOpenAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ObjectTypeName?.getPointer(this), ObjectName?.getPointer(this), pSecurityDescriptor?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, GrantedAccess, Privileges?.getPointer(this), ObjectCreation, AccessGranted, GenerateOnClose?.getPointer(this)) }

fun ObjectPrivilegeAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, ClientToken: CPointer<*>?, DesiredAccess: UInt, Privileges: CPointer<*>?, AccessGranted: Int): Int = proc(procs, 111, "ADVAPI32.dll", "ObjectPrivilegeAuditAlarmA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(SubsystemName), address(HandleId), address(ClientToken), DesiredAccess.toInt(), address(Privileges), AccessGranted)

fun ObjectPrivilegeAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, ClientToken: CValuesRef<*>?, DesiredAccess: UInt, Privileges: CValuesRef<*>?, AccessGranted: Int): Int = memScoped { ObjectPrivilegeAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), ClientToken?.getPointer(this), DesiredAccess, Privileges?.getPointer(this), AccessGranted) }

fun ObjectCloseAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, GenerateOnClose: Int): Int = proc(procs, 112, "ADVAPI32.dll", "ObjectCloseAuditAlarmA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(SubsystemName), address(HandleId), GenerateOnClose)

fun ObjectCloseAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, GenerateOnClose: Int): Int = memScoped { ObjectCloseAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), GenerateOnClose) }

fun ObjectDeleteAuditAlarmA(SubsystemName: CPointer<*>?, HandleId: CPointer<*>?, GenerateOnClose: Int): Int = proc(procs, 113, "ADVAPI32.dll", "ObjectDeleteAuditAlarmA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(SubsystemName), address(HandleId), GenerateOnClose)

fun ObjectDeleteAuditAlarmA(SubsystemName: CValuesRef<*>?, HandleId: CValuesRef<*>?, GenerateOnClose: Int): Int = memScoped { ObjectDeleteAuditAlarmA(SubsystemName?.getPointer(this), HandleId?.getPointer(this), GenerateOnClose) }

fun PrivilegedServiceAuditAlarmA(SubsystemName: CPointer<*>?, ServiceName: CPointer<*>?, ClientToken: CPointer<*>?, Privileges: CPointer<*>?, AccessGranted: Int): Int = proc(procs, 114, "ADVAPI32.dll", "PrivilegedServiceAuditAlarmA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(SubsystemName), address(ServiceName), address(ClientToken), address(Privileges), AccessGranted)

fun PrivilegedServiceAuditAlarmA(SubsystemName: CValuesRef<*>?, ServiceName: CValuesRef<*>?, ClientToken: CValuesRef<*>?, Privileges: CValuesRef<*>?, AccessGranted: Int): Int = memScoped { PrivilegedServiceAuditAlarmA(SubsystemName?.getPointer(this), ServiceName?.getPointer(this), ClientToken?.getPointer(this), Privileges?.getPointer(this), AccessGranted) }

fun AddConditionalAce(pAcl: CPointer<*>?, dwAceRevision: UInt, AceFlags: UInt, AceType: UByte, AccessMask: UInt, pSid: CPointer<*>?, ConditionStr: CPointer<*>?, ReturnLength: CPointer<*>?): Int = proc(procs, 115, "ADVAPI32.dll", "AddConditionalAce").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pAcl), dwAceRevision.toInt(), AceFlags.toInt(), AceType.toInt(), AccessMask.toInt(), address(pSid), address(ConditionStr), address(ReturnLength))

fun AddConditionalAce(pAcl: CValuesRef<*>?, dwAceRevision: UInt, AceFlags: UInt, AceType: UByte, AccessMask: UInt, pSid: CValuesRef<*>?, ConditionStr: CValuesRef<*>?, ReturnLength: CValuesRef<*>?): Int = memScoped { AddConditionalAce(pAcl?.getPointer(this), dwAceRevision, AceFlags, AceType, AccessMask, pSid?.getPointer(this), ConditionStr?.getPointer(this), ReturnLength?.getPointer(this)) }

fun SetFileSecurityA(lpFileName: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 116, "ADVAPI32.dll", "SetFileSecurityA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), SecurityInformation.toInt(), address(pSecurityDescriptor))

fun SetFileSecurityA(lpFileName: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { SetFileSecurityA(lpFileName?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun GetFileSecurityA(lpFileName: CPointer<*>?, RequestedInformation: UInt, pSecurityDescriptor: CPointer<*>?, nLength: UInt, lpnLengthNeeded: CPointer<*>?): Int = proc(procs, 117, "ADVAPI32.dll", "GetFileSecurityA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(lpFileName), RequestedInformation.toInt(), address(pSecurityDescriptor), nLength.toInt(), address(lpnLengthNeeded))

fun GetFileSecurityA(lpFileName: CValuesRef<*>?, RequestedInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, nLength: UInt, lpnLengthNeeded: CValuesRef<*>?): Int = memScoped { GetFileSecurityA(lpFileName?.getPointer(this), RequestedInformation, pSecurityDescriptor?.getPointer(this), nLength, lpnLengthNeeded?.getPointer(this)) }

fun LookupAccountSidA(lpSystemName: CPointer<*>?, Sid: CPointer<*>?, Name: CPointer<*>?, cchName: CPointer<*>?, ReferencedDomainName: CPointer<*>?, cchReferencedDomainName: CPointer<*>?, peUse: CPointer<*>?): Int = proc(procs, 118, "ADVAPI32.dll", "LookupAccountSidA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(Sid), address(Name), address(cchName), address(ReferencedDomainName), address(cchReferencedDomainName), address(peUse))

fun LookupAccountSidA(lpSystemName: CValuesRef<*>?, Sid: CValuesRef<*>?, Name: CValuesRef<*>?, cchName: CValuesRef<*>?, ReferencedDomainName: CValuesRef<*>?, cchReferencedDomainName: CValuesRef<*>?, peUse: CValuesRef<*>?): Int = memScoped { LookupAccountSidA(lpSystemName?.getPointer(this), Sid?.getPointer(this), Name?.getPointer(this), cchName?.getPointer(this), ReferencedDomainName?.getPointer(this), cchReferencedDomainName?.getPointer(this), peUse?.getPointer(this)) }

fun LookupAccountSidW(lpSystemName: CPointer<*>?, Sid: CPointer<*>?, Name: CPointer<*>?, cchName: CPointer<*>?, ReferencedDomainName: CPointer<*>?, cchReferencedDomainName: CPointer<*>?, peUse: CPointer<*>?): Int = proc(procs, 119, "ADVAPI32.dll", "LookupAccountSidW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(Sid), address(Name), address(cchName), address(ReferencedDomainName), address(cchReferencedDomainName), address(peUse))

fun LookupAccountSidW(lpSystemName: CValuesRef<*>?, Sid: CValuesRef<*>?, Name: CValuesRef<*>?, cchName: CValuesRef<*>?, ReferencedDomainName: CValuesRef<*>?, cchReferencedDomainName: CValuesRef<*>?, peUse: CValuesRef<*>?): Int = memScoped { LookupAccountSidW(lpSystemName?.getPointer(this), Sid?.getPointer(this), Name?.getPointer(this), cchName?.getPointer(this), ReferencedDomainName?.getPointer(this), cchReferencedDomainName?.getPointer(this), peUse?.getPointer(this)) }

fun LookupAccountNameA(lpSystemName: CPointer<*>?, lpAccountName: CPointer<*>?, Sid: CPointer<*>?, cbSid: CPointer<*>?, ReferencedDomainName: CPointer<*>?, cchReferencedDomainName: CPointer<*>?, peUse: CPointer<*>?): Int = proc(procs, 120, "ADVAPI32.dll", "LookupAccountNameA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpAccountName), address(Sid), address(cbSid), address(ReferencedDomainName), address(cchReferencedDomainName), address(peUse))

fun LookupAccountNameA(lpSystemName: CValuesRef<*>?, lpAccountName: CValuesRef<*>?, Sid: CValuesRef<*>?, cbSid: CValuesRef<*>?, ReferencedDomainName: CValuesRef<*>?, cchReferencedDomainName: CValuesRef<*>?, peUse: CValuesRef<*>?): Int = memScoped { LookupAccountNameA(lpSystemName?.getPointer(this), lpAccountName?.getPointer(this), Sid?.getPointer(this), cbSid?.getPointer(this), ReferencedDomainName?.getPointer(this), cchReferencedDomainName?.getPointer(this), peUse?.getPointer(this)) }

fun LookupAccountNameW(lpSystemName: CPointer<*>?, lpAccountName: CPointer<*>?, Sid: CPointer<*>?, cbSid: CPointer<*>?, ReferencedDomainName: CPointer<*>?, cchReferencedDomainName: CPointer<*>?, peUse: CPointer<*>?): Int = proc(procs, 121, "ADVAPI32.dll", "LookupAccountNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpAccountName), address(Sid), address(cbSid), address(ReferencedDomainName), address(cchReferencedDomainName), address(peUse))

fun LookupAccountNameW(lpSystemName: CValuesRef<*>?, lpAccountName: CValuesRef<*>?, Sid: CValuesRef<*>?, cbSid: CValuesRef<*>?, ReferencedDomainName: CValuesRef<*>?, cchReferencedDomainName: CValuesRef<*>?, peUse: CValuesRef<*>?): Int = memScoped { LookupAccountNameW(lpSystemName?.getPointer(this), lpAccountName?.getPointer(this), Sid?.getPointer(this), cbSid?.getPointer(this), ReferencedDomainName?.getPointer(this), cchReferencedDomainName?.getPointer(this), peUse?.getPointer(this)) }

fun LookupPrivilegeValueA(lpSystemName: CPointer<*>?, lpName: CPointer<*>?, lpLuid: CPointer<*>?): Int = proc(procs, 122, "ADVAPI32.dll", "LookupPrivilegeValueA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpName), address(lpLuid))

fun LookupPrivilegeValueA(lpSystemName: CValuesRef<*>?, lpName: CValuesRef<*>?, lpLuid: CValuesRef<*>?): Int = memScoped { LookupPrivilegeValueA(lpSystemName?.getPointer(this), lpName?.getPointer(this), lpLuid?.getPointer(this)) }

fun LookupPrivilegeValueW(lpSystemName: CPointer<*>?, lpName: CPointer<*>?, lpLuid: CPointer<*>?): Int = proc(procs, 123, "ADVAPI32.dll", "LookupPrivilegeValueW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpName), address(lpLuid))

fun LookupPrivilegeValueW(lpSystemName: CValuesRef<*>?, lpName: CValuesRef<*>?, lpLuid: CValuesRef<*>?): Int = memScoped { LookupPrivilegeValueW(lpSystemName?.getPointer(this), lpName?.getPointer(this), lpLuid?.getPointer(this)) }

fun LookupPrivilegeNameA(lpSystemName: CPointer<*>?, lpLuid: CPointer<*>?, lpName: CPointer<*>?, cchName: CPointer<*>?): Int = proc(procs, 124, "ADVAPI32.dll", "LookupPrivilegeNameA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpLuid), address(lpName), address(cchName))

fun LookupPrivilegeNameA(lpSystemName: CValuesRef<*>?, lpLuid: CValuesRef<*>?, lpName: CValuesRef<*>?, cchName: CValuesRef<*>?): Int = memScoped { LookupPrivilegeNameA(lpSystemName?.getPointer(this), lpLuid?.getPointer(this), lpName?.getPointer(this), cchName?.getPointer(this)) }

fun LookupPrivilegeNameW(lpSystemName: CPointer<*>?, lpLuid: CPointer<*>?, lpName: CPointer<*>?, cchName: CPointer<*>?): Int = proc(procs, 125, "ADVAPI32.dll", "LookupPrivilegeNameW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpLuid), address(lpName), address(cchName))

fun LookupPrivilegeNameW(lpSystemName: CValuesRef<*>?, lpLuid: CValuesRef<*>?, lpName: CValuesRef<*>?, cchName: CValuesRef<*>?): Int = memScoped { LookupPrivilegeNameW(lpSystemName?.getPointer(this), lpLuid?.getPointer(this), lpName?.getPointer(this), cchName?.getPointer(this)) }

fun LookupPrivilegeDisplayNameA(lpSystemName: CPointer<*>?, lpName: CPointer<*>?, lpDisplayName: CPointer<*>?, cchDisplayName: CPointer<*>?, lpLanguageId: CPointer<*>?): Int = proc(procs, 126, "ADVAPI32.dll", "LookupPrivilegeDisplayNameA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpName), address(lpDisplayName), address(cchDisplayName), address(lpLanguageId))

fun LookupPrivilegeDisplayNameA(lpSystemName: CValuesRef<*>?, lpName: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, cchDisplayName: CValuesRef<*>?, lpLanguageId: CValuesRef<*>?): Int = memScoped { LookupPrivilegeDisplayNameA(lpSystemName?.getPointer(this), lpName?.getPointer(this), lpDisplayName?.getPointer(this), cchDisplayName?.getPointer(this), lpLanguageId?.getPointer(this)) }

fun LookupPrivilegeDisplayNameW(lpSystemName: CPointer<*>?, lpName: CPointer<*>?, lpDisplayName: CPointer<*>?, cchDisplayName: CPointer<*>?, lpLanguageId: CPointer<*>?): Int = proc(procs, 127, "ADVAPI32.dll", "LookupPrivilegeDisplayNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpSystemName), address(lpName), address(lpDisplayName), address(cchDisplayName), address(lpLanguageId))

fun LookupPrivilegeDisplayNameW(lpSystemName: CValuesRef<*>?, lpName: CValuesRef<*>?, lpDisplayName: CValuesRef<*>?, cchDisplayName: CValuesRef<*>?, lpLanguageId: CValuesRef<*>?): Int = memScoped { LookupPrivilegeDisplayNameW(lpSystemName?.getPointer(this), lpName?.getPointer(this), lpDisplayName?.getPointer(this), cchDisplayName?.getPointer(this), lpLanguageId?.getPointer(this)) }

fun LogonUserA(lpszUsername: CPointer<*>?, lpszDomain: CPointer<*>?, lpszPassword: CPointer<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CPointer<*>?): Int = proc(procs, 128, "ADVAPI32.dll", "LogonUserA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(lpszUsername), address(lpszDomain), address(lpszPassword), dwLogonType.toInt(), dwLogonProvider.toInt(), address(phToken))

fun LogonUserA(lpszUsername: CValuesRef<*>?, lpszDomain: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CValuesRef<*>?): Int = memScoped { LogonUserA(lpszUsername?.getPointer(this), lpszDomain?.getPointer(this), lpszPassword?.getPointer(this), dwLogonType, dwLogonProvider, phToken?.getPointer(this)) }

fun LogonUserW(lpszUsername: CPointer<*>?, lpszDomain: CPointer<*>?, lpszPassword: CPointer<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CPointer<*>?): Int = proc(procs, 129, "ADVAPI32.dll", "LogonUserW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(lpszUsername), address(lpszDomain), address(lpszPassword), dwLogonType.toInt(), dwLogonProvider.toInt(), address(phToken))

fun LogonUserW(lpszUsername: CValuesRef<*>?, lpszDomain: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CValuesRef<*>?): Int = memScoped { LogonUserW(lpszUsername?.getPointer(this), lpszDomain?.getPointer(this), lpszPassword?.getPointer(this), dwLogonType, dwLogonProvider, phToken?.getPointer(this)) }

fun LogonUserExA(lpszUsername: CPointer<*>?, lpszDomain: CPointer<*>?, lpszPassword: CPointer<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CPointer<*>?, ppLogonSid: CPointer<*>?, ppProfileBuffer: CPointer<*>?, pdwProfileLength: CPointer<*>?, pQuotaLimits: CPointer<*>?): Int = proc(procs, 130, "ADVAPI32.dll", "LogonUserExA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpszUsername), address(lpszDomain), address(lpszPassword), dwLogonType.toInt(), dwLogonProvider.toInt(), address(phToken), address(ppLogonSid), address(ppProfileBuffer), address(pdwProfileLength), address(pQuotaLimits))

fun LogonUserExA(lpszUsername: CValuesRef<*>?, lpszDomain: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CValuesRef<*>?, ppLogonSid: CValuesRef<*>?, ppProfileBuffer: CValuesRef<*>?, pdwProfileLength: CValuesRef<*>?, pQuotaLimits: CValuesRef<*>?): Int = memScoped { LogonUserExA(lpszUsername?.getPointer(this), lpszDomain?.getPointer(this), lpszPassword?.getPointer(this), dwLogonType, dwLogonProvider, phToken?.getPointer(this), ppLogonSid?.getPointer(this), ppProfileBuffer?.getPointer(this), pdwProfileLength?.getPointer(this), pQuotaLimits?.getPointer(this)) }

fun LogonUserExW(lpszUsername: CPointer<*>?, lpszDomain: CPointer<*>?, lpszPassword: CPointer<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CPointer<*>?, ppLogonSid: CPointer<*>?, ppProfileBuffer: CPointer<*>?, pdwProfileLength: CPointer<*>?, pQuotaLimits: CPointer<*>?): Int = proc(procs, 131, "ADVAPI32.dll", "LogonUserExW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpszUsername), address(lpszDomain), address(lpszPassword), dwLogonType.toInt(), dwLogonProvider.toInt(), address(phToken), address(ppLogonSid), address(ppProfileBuffer), address(pdwProfileLength), address(pQuotaLimits))

fun LogonUserExW(lpszUsername: CValuesRef<*>?, lpszDomain: CValuesRef<*>?, lpszPassword: CValuesRef<*>?, dwLogonType: UInt, dwLogonProvider: UInt, phToken: CValuesRef<*>?, ppLogonSid: CValuesRef<*>?, ppProfileBuffer: CValuesRef<*>?, pdwProfileLength: CValuesRef<*>?, pQuotaLimits: CValuesRef<*>?): Int = memScoped { LogonUserExW(lpszUsername?.getPointer(this), lpszDomain?.getPointer(this), lpszPassword?.getPointer(this), dwLogonType, dwLogonProvider, phToken?.getPointer(this), ppLogonSid?.getPointer(this), ppProfileBuffer?.getPointer(this), pdwProfileLength?.getPointer(this), pQuotaLimits?.getPointer(this)) }

fun RtlConvertSidToUnicodeString(UnicodeString: CPointer<*>?, Sid: CPointer<*>?, AllocateDestinationString: UByte): Int = proc(procs, 132, "ntdll.dll", "RtlConvertSidToUnicodeString").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(UnicodeString), address(Sid), AllocateDestinationString.toInt())

fun RtlConvertSidToUnicodeString(UnicodeString: CValuesRef<*>?, Sid: CValuesRef<*>?, AllocateDestinationString: UByte): Int = memScoped { RtlConvertSidToUnicodeString(UnicodeString?.getPointer(this), Sid?.getPointer(this), AllocateDestinationString) }

class CLAIM_SECURITY_ATTRIBUTES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

typealias CLAIM_SECURITY_ATTRIBUTE_FLAGS = UInt

const val CLAIM_SECURITY_ATTRIBUTE_NON_INHERITABLE: UInt = 0x1u

const val CLAIM_SECURITY_ATTRIBUTE_VALUE_CASE_SENSITIVE: UInt = 0x2u

const val CLAIM_SECURITY_ATTRIBUTE_USE_FOR_DENY_ONLY: UInt = 0x4u

const val CLAIM_SECURITY_ATTRIBUTE_DISABLED_BY_DEFAULT: UInt = 0x8u

const val CLAIM_SECURITY_ATTRIBUTE_DISABLED: UInt = 0x10u

const val CLAIM_SECURITY_ATTRIBUTE_MANDATORY: UInt = 0x20u

class CLAIM_SECURITY_ATTRIBUTE_FQBN_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CLAIM_SECURITY_ATTRIBUTE_OCTET_STRING_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class CLAIM_SECURITY_ATTRIBUTE_RELATIVE_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Values_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        val pInt64: CPointer<UIntVar> get() = arrayMemberAt(0L)
        val pUint64: CPointer<UIntVar> get() = arrayMemberAt(0L)
        val ppString: CPointer<UIntVar> get() = arrayMemberAt(0L)
        val pFqbn: CPointer<UIntVar> get() = arrayMemberAt(0L)
        val pOctetString: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    var Name: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ValueType: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ValueCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Values: _Values_e__Union get() = memberAt(16L)
}

class CLAIM_SECURITY_ATTRIBUTE_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

    var Name: COpaquePointer?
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

typealias CLAIM_SECURITY_ATTRIBUTE_VALUE_TYPE = UShort

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_INT64: UShort = 1u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_UINT64: UShort = 2u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_STRING: UShort = 3u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_OCTET_STRING: UShort = 16u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_FQBN: UShort = 4u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_SID: UShort = 5u

const val CLAIM_SECURITY_ATTRIBUTE_TYPE_BOOLEAN: UShort = 6u

typealias CREATE_RESTRICTED_TOKEN_FLAGS = UInt

const val DISABLE_MAX_PRIVILEGE: UInt = 0x1u

const val SANDBOX_INERT: UInt = 0x2u

const val LUA_TOKEN: UInt = 0x4u

const val WRITE_RESTRICTED: UInt = 0x8u

typealias ENUM_PERIOD = Int

const val ENUM_PERIOD_INVALID: Int = -1

const val ENUM_PERIOD_SECONDS: Int = 0

const val ENUM_PERIOD_MINUTES: Int = 1

const val ENUM_PERIOD_HOURS: Int = 2

const val ENUM_PERIOD_DAYS: Int = 3

const val ENUM_PERIOD_WEEKS: Int = 4

const val ENUM_PERIOD_MONTHS: Int = 5

const val ENUM_PERIOD_YEARS: Int = 6

class GENERIC_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var GenericRead: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var GenericWrite: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GenericExecute: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var GenericAll: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class LLFILETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ll: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        val ft: platform.windows.FILETIME get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias LOGON32_LOGON = UInt

const val LOGON32_LOGON_BATCH: UInt = 0x4u

const val LOGON32_LOGON_INTERACTIVE: UInt = 0x2u

const val LOGON32_LOGON_NETWORK: UInt = 0x3u

const val LOGON32_LOGON_NETWORK_CLEARTEXT: UInt = 0x8u

const val LOGON32_LOGON_NEW_CREDENTIALS: UInt = 0x9u

const val LOGON32_LOGON_SERVICE: UInt = 0x5u

const val LOGON32_LOGON_UNLOCK: UInt = 0x7u

typealias LOGON32_PROVIDER = UInt

const val LOGON32_PROVIDER_DEFAULT: UInt = 0x0u

const val LOGON32_PROVIDER_WINNT50: UInt = 0x3u

const val LOGON32_PROVIDER_WINNT40: UInt = 0x2u

class LUID_AND_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Luid: platform.windows.LUID get() = memberAt(0L)
    var Attributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias MANDATORY_LEVEL = Int

const val MandatoryLevelUntrusted: Int = 0

const val MandatoryLevelLow: Int = 1

const val MandatoryLevelMedium: Int = 2

const val MandatoryLevelHigh: Int = 3

const val MandatoryLevelSystem: Int = 4

const val MandatoryLevelSecureProcess: Int = 5

const val MandatoryLevelCount: Int = 6

typealias NCRYPT_DESCRIPTOR_HANDLE = COpaquePointer?

typealias NCRYPT_STREAM_HANDLE = COpaquePointer?

typealias OBJECT_SECURITY_INFORMATION = UInt

const val ATTRIBUTE_SECURITY_INFORMATION: UInt = 0x20u

const val BACKUP_SECURITY_INFORMATION: UInt = 0x10000u

const val DACL_SECURITY_INFORMATION: UInt = 0x4u

const val GROUP_SECURITY_INFORMATION: UInt = 0x2u

const val LABEL_SECURITY_INFORMATION: UInt = 0x10u

const val OWNER_SECURITY_INFORMATION: UInt = 0x1u

const val PROTECTED_DACL_SECURITY_INFORMATION: UInt = 0x80000000u

const val PROTECTED_SACL_SECURITY_INFORMATION: UInt = 0x40000000u

const val SACL_SECURITY_INFORMATION: UInt = 0x8u

const val SCOPE_SECURITY_INFORMATION: UInt = 0x40u

const val UNPROTECTED_DACL_SECURITY_INFORMATION: UInt = 0x20000000u

const val UNPROTECTED_SACL_SECURITY_INFORMATION: UInt = 0x10000000u

class OBJECT_TYPE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Level: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Sbz: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ObjectType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PRIVILEGE_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var PrivilegeCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Control: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Privilege: CPointer<LUID_AND_ATTRIBUTES> get() = arrayMemberAt(8L)
}

typealias PSECURITY_DESCRIPTOR = COpaquePointer?

typealias PSID = COpaquePointer?

class QUOTA_LIMITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var PagedPoolLimit: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NonPagedPoolLimit: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var MinimumWorkingSetSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MaximumWorkingSetSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var PagefileLimit: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var TimeLimit: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

typealias SAFER_LEVEL_HANDLE = COpaquePointer?

class SECURITY_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var nLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bInheritHandle: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias SECURITY_AUTO_INHERIT_FLAGS = UInt

const val SEF_AVOID_OWNER_CHECK: UInt = 0x10u

const val SEF_AVOID_OWNER_RESTRICTION: UInt = 0x1000u

const val SEF_AVOID_PRIVILEGE_CHECK: UInt = 0x8u

const val SEF_DACL_AUTO_INHERIT: UInt = 0x1u

const val SEF_DEFAULT_DESCRIPTOR_FOR_OBJECT: UInt = 0x4u

const val SEF_DEFAULT_GROUP_FROM_PARENT: UInt = 0x40u

const val SEF_DEFAULT_OWNER_FROM_PARENT: UInt = 0x20u

const val SEF_MACL_NO_EXECUTE_UP: UInt = 0x400u

const val SEF_MACL_NO_READ_UP: UInt = 0x200u

const val SEF_MACL_NO_WRITE_UP: UInt = 0x100u

const val SEF_SACL_AUTO_INHERIT: UInt = 0x2u

class SECURITY_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var AppContainerSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Capabilities: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CapabilityCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SECURITY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Revision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Sbz1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Control: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Owner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Group: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Sacl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Dacl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias SECURITY_DESCRIPTOR_CONTROL = UShort

const val SE_OWNER_DEFAULTED: UShort = 1u

const val SE_GROUP_DEFAULTED: UShort = 2u

const val SE_DACL_PRESENT: UShort = 4u

const val SE_DACL_DEFAULTED: UShort = 8u

const val SE_SACL_PRESENT: UShort = 16u

const val SE_SACL_DEFAULTED: UShort = 32u

const val SE_DACL_AUTO_INHERIT_REQ: UShort = 256u

const val SE_SACL_AUTO_INHERIT_REQ: UShort = 512u

const val SE_DACL_AUTO_INHERITED: UShort = 1024u

const val SE_SACL_AUTO_INHERITED: UShort = 2048u

const val SE_DACL_PROTECTED: UShort = 4096u

const val SE_SACL_PROTECTED: UShort = 8192u

const val SE_RM_CONTROL_VALID: UShort = 16384u

const val SE_SELF_RELATIVE: UShort = 32768u

class SECURITY_DESCRIPTOR_RELATIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Revision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Sbz1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Control: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Owner: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Group: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Sacl: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Dacl: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias SECURITY_IMPERSONATION_LEVEL = Int

const val SecurityAnonymous: Int = 0

const val SecurityIdentification: Int = 1

const val SecurityImpersonation: Int = 2

const val SecurityDelegation: Int = 3

class SECURITY_QUALITY_OF_SERVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ImpersonationLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ContextTrackingMode: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var EffectiveOnly: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class SE_ACCESS_REPLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ResultListCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GrantedAccess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AccessStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var AccessReason: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Privileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SE_ACCESS_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SeSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DesiredAccess: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PreviouslyGrantedAccess: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var PrincipalSelfSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var GenericMapping: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ObjectTypeListCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ObjectTypeList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class SE_IMPERSONATION_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Token: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CopyOnOpen: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var EffectiveOnly: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var Level: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class SE_SECURITY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SE_SID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    val Sid: SID get() = memberAt(0L)
    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class SID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Revision: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var SubAuthorityCount: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val IdentifierAuthority: SID_IDENTIFIER_AUTHORITY get() = memberAt(2L)
    val SubAuthority: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class SID_AND_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Sid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SID_AND_ATTRIBUTES_HASH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    var SidCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SidAttr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Hash: CPointer<ULongVar> get() = arrayMemberAt(16L)
}

class SID_IDENTIFIER_AUTHORITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    val Value: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias SID_NAME_USE = Int

const val SidTypeUser: Int = 1

const val SidTypeGroup: Int = 2

const val SidTypeDomain: Int = 3

const val SidTypeAlias: Int = 4

const val SidTypeWellKnownGroup: Int = 5

const val SidTypeDeletedAccount: Int = 6

const val SidTypeInvalid: Int = 7

const val SidTypeUnknown: Int = 8

const val SidTypeComputer: Int = 9

const val SidTypeLabel: Int = 10

const val SidTypeLogonSession: Int = 11

class SYSTEM_ACCESS_FILTER_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_ALARM_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_ALARM_CALLBACK_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_ALARM_CALLBACK_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class SYSTEM_ALARM_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class SYSTEM_AUDIT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_AUDIT_CALLBACK_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_AUDIT_CALLBACK_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class SYSTEM_AUDIT_OBJECT_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ObjectType: GUID get() = memberAt(12L)
    val InheritedObjectType: GUID get() = memberAt(28L)
    var SidStart: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias SYSTEM_AUDIT_OBJECT_ACE_FLAGS = UInt

const val ACE_OBJECT_TYPE_PRESENT: UInt = 0x1u

const val ACE_INHERITED_OBJECT_TYPE_PRESENT: UInt = 0x2u

class SYSTEM_MANDATORY_LABEL_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_PROCESS_TRUST_LABEL_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_RESOURCE_ATTRIBUTE_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SYSTEM_SCOPED_POLICY_ID_ACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ACE_HEADER get() = memberAt(0L)
    var Mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SidStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class TOKEN_ACCESS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SidHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var RestrictedSidHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Privileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val AuthenticationId: platform.windows.LUID get() = memberAt(24L)
    var TokenType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ImpersonationLevel: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val MandatoryPolicy: TOKEN_MANDATORY_POLICY get() = memberAt(40L)
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var AppContainerNumber: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PackageSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var CapabilitiesHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var TrustLevelSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var SecurityAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias TOKEN_ACCESS_MASK = UInt

const val TOKEN_DELETE: UInt = 0x10000u

const val TOKEN_READ_CONTROL: UInt = 0x20000u

const val TOKEN_WRITE_DAC: UInt = 0x40000u

const val TOKEN_WRITE_OWNER: UInt = 0x80000u

const val TOKEN_ACCESS_SYSTEM_SECURITY: UInt = 0x1000000u

const val TOKEN_ASSIGN_PRIMARY: UInt = 0x1u

const val TOKEN_DUPLICATE: UInt = 0x2u

const val TOKEN_IMPERSONATE: UInt = 0x4u

const val TOKEN_QUERY: UInt = 0x8u

const val TOKEN_QUERY_SOURCE: UInt = 0x10u

const val TOKEN_ADJUST_PRIVILEGES: UInt = 0x20u

const val TOKEN_ADJUST_GROUPS: UInt = 0x40u

const val TOKEN_ADJUST_DEFAULT: UInt = 0x80u

const val TOKEN_ADJUST_SESSIONID: UInt = 0x100u

const val TOKEN_READ: UInt = 0x20008u

const val TOKEN_WRITE: UInt = 0x200e0u

const val TOKEN_EXECUTE: UInt = 0x20000u

const val TOKEN_TRUST_CONSTRAINT_MASK: UInt = 0x20018u

const val TOKEN_ACCESS_PSEUDO_HANDLE_WIN8: UInt = 0x18u

const val TOKEN_ACCESS_PSEUDO_HANDLE: UInt = 0x18u

const val TOKEN_ALL_ACCESS: UInt = 0xf01ffu

class TOKEN_APPCONTAINER_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var TokenAppContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TOKEN_AUDIT_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(31, 1)

    val PerUserPolicy: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class TOKEN_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val TokenId: platform.windows.LUID get() = memberAt(0L)
    val AuthenticationId: platform.windows.LUID get() = memberAt(8L)
    val ModifiedId: platform.windows.LUID get() = memberAt(16L)
    val TokenSource: TOKEN_SOURCE get() = memberAt(24L)
}

class TOKEN_DEFAULT_DACL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var DefaultDacl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TOKEN_DEVICE_CLAIMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var DeviceClaims: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TOKEN_ELEVATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var TokenIsElevated: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias TOKEN_ELEVATION_TYPE = Int

const val TokenElevationTypeDefault: Int = 1

const val TokenElevationTypeFull: Int = 2

const val TokenElevationTypeLimited: Int = 3

class TOKEN_GROUPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var GroupCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Groups: CPointer<SID_AND_ATTRIBUTES> get() = arrayMemberAt(8L)
}

class TOKEN_GROUPS_AND_PRIVILEGES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var SidCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SidLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Sids: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RestrictedSidCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var RestrictedSidLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var RestrictedSids: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var PrivilegeCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var PrivilegeLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Privileges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val AuthenticationId: platform.windows.LUID get() = memberAt(48L)
}

typealias TOKEN_INFORMATION_CLASS = Int

const val TokenUser: Int = 1

const val TokenGroups: Int = 2

const val TokenPrivileges: Int = 3

const val TokenOwner: Int = 4

const val TokenPrimaryGroup: Int = 5

const val TokenDefaultDacl: Int = 6

const val TokenSource: Int = 7

const val TokenType: Int = 8

const val TokenImpersonationLevel: Int = 9

const val TokenStatistics: Int = 10

const val TokenRestrictedSids: Int = 11

const val TokenSessionId: Int = 12

const val TokenGroupsAndPrivileges: Int = 13

const val TokenSessionReference: Int = 14

const val TokenSandBoxInert: Int = 15

const val TokenAuditPolicy: Int = 16

const val TokenOrigin: Int = 17

const val TokenElevationType: Int = 18

const val TokenLinkedToken: Int = 19

const val TokenElevation: Int = 20

const val TokenHasRestrictions: Int = 21

const val TokenAccessInformation: Int = 22

const val TokenVirtualizationAllowed: Int = 23

const val TokenVirtualizationEnabled: Int = 24

const val TokenIntegrityLevel: Int = 25

const val TokenUIAccess: Int = 26

const val TokenMandatoryPolicy: Int = 27

const val TokenLogonSid: Int = 28

const val TokenIsAppContainer: Int = 29

const val TokenCapabilities: Int = 30

const val TokenAppContainerSid: Int = 31

const val TokenAppContainerNumber: Int = 32

const val TokenUserClaimAttributes: Int = 33

const val TokenDeviceClaimAttributes: Int = 34

const val TokenRestrictedUserClaimAttributes: Int = 35

const val TokenRestrictedDeviceClaimAttributes: Int = 36

const val TokenDeviceGroups: Int = 37

const val TokenRestrictedDeviceGroups: Int = 38

const val TokenSecurityAttributes: Int = 39

const val TokenIsRestricted: Int = 40

const val TokenProcessTrustLevel: Int = 41

const val TokenPrivateNameSpace: Int = 42

const val TokenSingletonAttributes: Int = 43

const val TokenBnoIsolation: Int = 44

const val TokenChildProcessFlags: Int = 45

const val TokenIsLessPrivilegedAppContainer: Int = 46

const val TokenIsSandboxed: Int = 47

const val TokenIsAppSilo: Int = 48

const val TokenLoggingInformation: Int = 49

const val TokenLearningMode: Int = 50

const val TokenIsSystemManagedAdmin: Int = 51

const val TokenIsInstaller: Int = 52

const val MaxTokenInfoClass: Int = 53

class TOKEN_LINKED_TOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var LinkedToken: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TOKEN_MANDATORY_LABEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Label: SID_AND_ATTRIBUTES get() = memberAt(0L)
}

class TOKEN_MANDATORY_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Policy: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias TOKEN_MANDATORY_POLICY_ID = UInt

const val TOKEN_MANDATORY_POLICY_OFF: UInt = 0x0u

const val TOKEN_MANDATORY_POLICY_NO_WRITE_UP: UInt = 0x1u

const val TOKEN_MANDATORY_POLICY_NEW_PROCESS_MIN: UInt = 0x2u

const val TOKEN_MANDATORY_POLICY_VALID_MASK: UInt = 0x3u

class TOKEN_ORIGIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val OriginatingLogonSession: platform.windows.LUID get() = memberAt(0L)
}

class TOKEN_OWNER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Owner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TOKEN_PRIMARY_GROUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var PrimaryGroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class TOKEN_PRIVILEGES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PrivilegeCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Privileges: CPointer<LUID_AND_ATTRIBUTES> get() = arrayMemberAt(4L)
}

typealias TOKEN_PRIVILEGES_ATTRIBUTES = UInt

const val SE_PRIVILEGE_ENABLED: UInt = 0x2u

const val SE_PRIVILEGE_ENABLED_BY_DEFAULT: UInt = 0x1u

const val SE_PRIVILEGE_REMOVED: UInt = 0x4u

const val SE_PRIVILEGE_USED_FOR_ACCESS: UInt = 0x80000000u

class TOKEN_SOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val SourceName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val SourceIdentifier: platform.windows.LUID get() = memberAt(8L)
}

class TOKEN_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val TokenId: platform.windows.LUID get() = memberAt(0L)
    val AuthenticationId: platform.windows.LUID get() = memberAt(8L)
    var ExpirationTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var TokenType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ImpersonationLevel: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var DynamicCharged: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DynamicAvailable: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var GroupCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PrivilegeCount: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val ModifiedId: platform.windows.LUID get() = memberAt(48L)
}

typealias TOKEN_TYPE = Int

const val TokenPrimary: Int = 1

const val TokenImpersonation: Int = 2

class TOKEN_USER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val User: SID_AND_ATTRIBUTES get() = memberAt(0L)
}

class TOKEN_USER_CLAIMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var UserClaims: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias WELL_KNOWN_SID_TYPE = Int

const val WinNullSid: Int = 0

const val WinWorldSid: Int = 1

const val WinLocalSid: Int = 2

const val WinCreatorOwnerSid: Int = 3

const val WinCreatorGroupSid: Int = 4

const val WinCreatorOwnerServerSid: Int = 5

const val WinCreatorGroupServerSid: Int = 6

const val WinNtAuthoritySid: Int = 7

const val WinDialupSid: Int = 8

const val WinNetworkSid: Int = 9

const val WinBatchSid: Int = 10

const val WinInteractiveSid: Int = 11

const val WinServiceSid: Int = 12

const val WinAnonymousSid: Int = 13

const val WinProxySid: Int = 14

const val WinEnterpriseControllersSid: Int = 15

const val WinSelfSid: Int = 16

const val WinAuthenticatedUserSid: Int = 17

const val WinRestrictedCodeSid: Int = 18

const val WinTerminalServerSid: Int = 19

const val WinRemoteLogonIdSid: Int = 20

const val WinLogonIdsSid: Int = 21

const val WinLocalSystemSid: Int = 22

const val WinLocalServiceSid: Int = 23

const val WinNetworkServiceSid: Int = 24

const val WinBuiltinDomainSid: Int = 25

const val WinBuiltinAdministratorsSid: Int = 26

const val WinBuiltinUsersSid: Int = 27

const val WinBuiltinGuestsSid: Int = 28

const val WinBuiltinPowerUsersSid: Int = 29

const val WinBuiltinAccountOperatorsSid: Int = 30

const val WinBuiltinSystemOperatorsSid: Int = 31

const val WinBuiltinPrintOperatorsSid: Int = 32

const val WinBuiltinBackupOperatorsSid: Int = 33

const val WinBuiltinReplicatorSid: Int = 34

const val WinBuiltinPreWindows2000CompatibleAccessSid: Int = 35

const val WinBuiltinRemoteDesktopUsersSid: Int = 36

const val WinBuiltinNetworkConfigurationOperatorsSid: Int = 37

const val WinAccountAdministratorSid: Int = 38

const val WinAccountGuestSid: Int = 39

const val WinAccountKrbtgtSid: Int = 40

const val WinAccountDomainAdminsSid: Int = 41

const val WinAccountDomainUsersSid: Int = 42

const val WinAccountDomainGuestsSid: Int = 43

const val WinAccountComputersSid: Int = 44

const val WinAccountControllersSid: Int = 45

const val WinAccountCertAdminsSid: Int = 46

const val WinAccountSchemaAdminsSid: Int = 47

const val WinAccountEnterpriseAdminsSid: Int = 48

const val WinAccountPolicyAdminsSid: Int = 49

const val WinAccountRasAndIasServersSid: Int = 50

const val WinNTLMAuthenticationSid: Int = 51

const val WinDigestAuthenticationSid: Int = 52

const val WinSChannelAuthenticationSid: Int = 53

const val WinThisOrganizationSid: Int = 54

const val WinOtherOrganizationSid: Int = 55

const val WinBuiltinIncomingForestTrustBuildersSid: Int = 56

const val WinBuiltinPerfMonitoringUsersSid: Int = 57

const val WinBuiltinPerfLoggingUsersSid: Int = 58

const val WinBuiltinAuthorizationAccessSid: Int = 59

const val WinBuiltinTerminalServerLicenseServersSid: Int = 60

const val WinBuiltinDCOMUsersSid: Int = 61

const val WinBuiltinIUsersSid: Int = 62

const val WinIUserSid: Int = 63

const val WinBuiltinCryptoOperatorsSid: Int = 64

const val WinUntrustedLabelSid: Int = 65

const val WinLowLabelSid: Int = 66

const val WinMediumLabelSid: Int = 67

const val WinHighLabelSid: Int = 68

const val WinSystemLabelSid: Int = 69

const val WinWriteRestrictedCodeSid: Int = 70

const val WinCreatorOwnerRightsSid: Int = 71

const val WinCacheablePrincipalsGroupSid: Int = 72

const val WinNonCacheablePrincipalsGroupSid: Int = 73

const val WinEnterpriseReadonlyControllersSid: Int = 74

const val WinAccountReadonlyControllersSid: Int = 75

const val WinBuiltinEventLogReadersGroup: Int = 76

const val WinNewEnterpriseReadonlyControllersSid: Int = 77

const val WinBuiltinCertSvcDComAccessGroup: Int = 78

const val WinMediumPlusLabelSid: Int = 79

const val WinLocalLogonSid: Int = 80

const val WinConsoleLogonSid: Int = 81

const val WinThisOrganizationCertificateSid: Int = 82

const val WinApplicationPackageAuthoritySid: Int = 83

const val WinBuiltinAnyPackageSid: Int = 84

const val WinCapabilityInternetClientSid: Int = 85

const val WinCapabilityInternetClientServerSid: Int = 86

const val WinCapabilityPrivateNetworkClientServerSid: Int = 87

const val WinCapabilityPicturesLibrarySid: Int = 88

const val WinCapabilityVideosLibrarySid: Int = 89

const val WinCapabilityMusicLibrarySid: Int = 90

const val WinCapabilityDocumentsLibrarySid: Int = 91

const val WinCapabilitySharedUserCertificatesSid: Int = 92

const val WinCapabilityEnterpriseAuthenticationSid: Int = 93

const val WinCapabilityRemovableStorageSid: Int = 94

const val WinBuiltinRDSRemoteAccessServersSid: Int = 95

const val WinBuiltinRDSEndpointServersSid: Int = 96

const val WinBuiltinRDSManagementServersSid: Int = 97

const val WinUserModeDriversSid: Int = 98

const val WinBuiltinHyperVAdminsSid: Int = 99

const val WinAccountCloneableControllersSid: Int = 100

const val WinBuiltinAccessControlAssistanceOperatorsSid: Int = 101

const val WinBuiltinRemoteManagementUsersSid: Int = 102

const val WinAuthenticationAuthorityAssertedSid: Int = 103

const val WinAuthenticationServiceAssertedSid: Int = 104

const val WinLocalAccountSid: Int = 105

const val WinLocalAccountAndAdministratorSid: Int = 106

const val WinAccountProtectedUsersSid: Int = 107

const val WinCapabilityAppointmentsSid: Int = 108

const val WinCapabilityContactsSid: Int = 109

const val WinAccountDefaultSystemManagedSid: Int = 110

const val WinBuiltinDefaultSystemManagedGroupSid: Int = 111

const val WinBuiltinStorageReplicaAdminsSid: Int = 112

const val WinAccountKeyAdminsSid: Int = 113

const val WinAccountEnterpriseKeyAdminsSid: Int = 114

const val WinAuthenticationKeyTrustSid: Int = 115

const val WinAuthenticationKeyPropertyMFASid: Int = 116

const val WinAuthenticationKeyPropertyAttestationSid: Int = 117

const val WinAuthenticationFreshKeyAuthSid: Int = 118

const val WinBuiltinDeviceOwnersSid: Int = 119

const val WinBuiltinUserModeHardwareOperatorsSid: Int = 120

const val WinBuiltinOpenSSHUsersSid: Int = 121

const val WinBuiltinCUAUsersSid: Int = 122

