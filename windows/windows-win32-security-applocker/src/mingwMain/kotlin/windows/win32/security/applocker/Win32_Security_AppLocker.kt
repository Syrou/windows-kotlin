@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.applocker

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(10)

const val SAFER_SCOPEID_MACHINE: UInt = 0x1u

const val SAFER_SCOPEID_USER: UInt = 0x2u

const val SAFER_LEVELID_FULLYTRUSTED: UInt = 0x40000u

const val SAFER_LEVELID_NORMALUSER: UInt = 0x20000u

const val SAFER_LEVELID_CONSTRAINED: UInt = 0x10000u

const val SAFER_LEVELID_UNTRUSTED: UInt = 0x1000u

const val SAFER_LEVELID_DISALLOWED: UInt = 0x0u

const val SAFER_LEVEL_OPEN: UInt = 0x1u

const val SAFER_MAX_FRIENDLYNAME_SIZE: UInt = 0x100u

const val SAFER_MAX_DESCRIPTION_SIZE: UInt = 0x100u

const val SAFER_MAX_HASH_SIZE: UInt = 0x40u

const val SAFER_CRITERIA_IMAGEPATH: UInt = 0x1u

const val SAFER_CRITERIA_NOSIGNEDHASH: UInt = 0x2u

const val SAFER_CRITERIA_IMAGEHASH: UInt = 0x4u

const val SAFER_CRITERIA_AUTHENTICODE: UInt = 0x8u

const val SAFER_CRITERIA_URLZONE: UInt = 0x10u

const val SAFER_CRITERIA_APPX_PACKAGE: UInt = 0x20u

const val SAFER_CRITERIA_IMAGEPATH_NT: UInt = 0x1000u

const val SAFER_POLICY_JOBID_MASK: UInt = 0xff000000u

const val SAFER_POLICY_JOBID_CONSTRAINED: UInt = 0x4000000u

const val SAFER_POLICY_JOBID_UNTRUSTED: UInt = 0x3000000u

const val SAFER_POLICY_ONLY_EXES: UInt = 0x10000u

const val SAFER_POLICY_SANDBOX_INERT: UInt = 0x20000u

const val SAFER_POLICY_HASH_DUPLICATE: UInt = 0x40000u

const val SAFER_POLICY_ONLY_AUDIT: UInt = 0x1000u

const val SAFER_POLICY_BLOCK_CLIENT_UI: UInt = 0x2000u

const val SAFER_POLICY_UIFLAGS_MASK: UInt = 0xffu

const val SAFER_POLICY_UIFLAGS_INFORMATION_PROMPT: UInt = 0x1u

const val SAFER_POLICY_UIFLAGS_OPTION_PROMPT: UInt = 0x2u

const val SAFER_POLICY_UIFLAGS_HIDDEN: UInt = 0x4u

const val SRP_POLICY_EXE: String = "EXE"

const val SRP_POLICY_DLL: String = "DLL"

const val SRP_POLICY_MSI: String = "MSI"

const val SRP_POLICY_SCRIPT: String = "SCRIPT"

const val SRP_POLICY_SHELL: String = "SHELL"

const val SRP_POLICY_NOV2: String = "IGNORESRPV2"

const val SRP_POLICY_APPX: String = "APPX"

const val SRP_POLICY_WLDPMSI: String = "WLDPMSI"

const val SRP_POLICY_WLDPSCRIPT: String = "WLDPSCRIPT"

const val SRP_POLICY_WLDPCONFIGCI: String = "WLDPCONFIGCI"

const val SRP_POLICY_MANAGEDINSTALLER: String = "MANAGEDINSTALLER"

fun SaferGetPolicyInformation(dwScopeId: UInt, SaferPolicyInfoClass: Int, InfoBufferSize: UInt, InfoBuffer: CPointer<*>?, InfoBufferRetSize: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 0, "ADVAPI32.dll", "SaferGetPolicyInformation").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(dwScopeId.toInt(), SaferPolicyInfoClass, InfoBufferSize.toInt(), address(InfoBuffer), address(InfoBufferRetSize), address(lpReserved))

fun SaferGetPolicyInformation(dwScopeId: UInt, SaferPolicyInfoClass: Int, InfoBufferSize: UInt, InfoBuffer: CValuesRef<*>?, InfoBufferRetSize: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { SaferGetPolicyInformation(dwScopeId, SaferPolicyInfoClass, InfoBufferSize, InfoBuffer?.getPointer(this), InfoBufferRetSize?.getPointer(this), lpReserved?.getPointer(this)) }

fun SaferSetPolicyInformation(dwScopeId: UInt, SaferPolicyInfoClass: Int, InfoBufferSize: UInt, InfoBuffer: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 1, "ADVAPI32.dll", "SaferSetPolicyInformation").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwScopeId.toInt(), SaferPolicyInfoClass, InfoBufferSize.toInt(), address(InfoBuffer), address(lpReserved))

fun SaferSetPolicyInformation(dwScopeId: UInt, SaferPolicyInfoClass: Int, InfoBufferSize: UInt, InfoBuffer: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { SaferSetPolicyInformation(dwScopeId, SaferPolicyInfoClass, InfoBufferSize, InfoBuffer?.getPointer(this), lpReserved?.getPointer(this)) }

fun SaferCreateLevel(dwScopeId: UInt, dwLevelId: UInt, OpenFlags: UInt, pLevelHandle: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 2, "ADVAPI32.dll", "SaferCreateLevel").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(dwScopeId.toInt(), dwLevelId.toInt(), OpenFlags.toInt(), address(pLevelHandle), address(lpReserved))

fun SaferCreateLevel(dwScopeId: UInt, dwLevelId: UInt, OpenFlags: UInt, pLevelHandle: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { SaferCreateLevel(dwScopeId, dwLevelId, OpenFlags, pLevelHandle?.getPointer(this), lpReserved?.getPointer(this)) }

fun SaferCloseLevel(hLevelHandle: CPointer<*>?): Int = proc(procs, 3, "ADVAPI32.dll", "SaferCloseLevel").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLevelHandle))

fun SaferCloseLevel(hLevelHandle: CValuesRef<*>?): Int = memScoped { SaferCloseLevel(hLevelHandle?.getPointer(this)) }

fun SaferIdentifyLevel(dwNumProperties: UInt, pCodeProperties: CPointer<*>?, pLevelHandle: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 4, "ADVAPI32.dll", "SaferIdentifyLevel").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwNumProperties.toInt(), address(pCodeProperties), address(pLevelHandle), address(lpReserved))

fun SaferIdentifyLevel(dwNumProperties: UInt, pCodeProperties: CValuesRef<*>?, pLevelHandle: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { SaferIdentifyLevel(dwNumProperties, pCodeProperties?.getPointer(this), pLevelHandle?.getPointer(this), lpReserved?.getPointer(this)) }

fun SaferComputeTokenFromLevel(LevelHandle: CPointer<*>?, InAccessToken: CPointer<*>?, OutAccessToken: CPointer<*>?, dwFlags: UInt, lpReserved: CPointer<*>?): Int = proc(procs, 5, "ADVAPI32.dll", "SaferComputeTokenFromLevel").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(LevelHandle), address(InAccessToken), address(OutAccessToken), dwFlags.toInt(), address(lpReserved))

fun SaferComputeTokenFromLevel(LevelHandle: CValuesRef<*>?, InAccessToken: CValuesRef<*>?, OutAccessToken: CValuesRef<*>?, dwFlags: UInt, lpReserved: CValuesRef<*>?): Int = memScoped { SaferComputeTokenFromLevel(LevelHandle?.getPointer(this), InAccessToken?.getPointer(this), OutAccessToken?.getPointer(this), dwFlags, lpReserved?.getPointer(this)) }

fun SaferGetLevelInformation(LevelHandle: CPointer<*>?, dwInfoType: Int, lpQueryBuffer: CPointer<*>?, dwInBufferSize: UInt, lpdwOutBufferSize: CPointer<*>?): Int = proc(procs, 6, "ADVAPI32.dll", "SaferGetLevelInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(LevelHandle), dwInfoType, address(lpQueryBuffer), dwInBufferSize.toInt(), address(lpdwOutBufferSize))

fun SaferGetLevelInformation(LevelHandle: CValuesRef<*>?, dwInfoType: Int, lpQueryBuffer: CValuesRef<*>?, dwInBufferSize: UInt, lpdwOutBufferSize: CValuesRef<*>?): Int = memScoped { SaferGetLevelInformation(LevelHandle?.getPointer(this), dwInfoType, lpQueryBuffer?.getPointer(this), dwInBufferSize, lpdwOutBufferSize?.getPointer(this)) }

fun SaferSetLevelInformation(LevelHandle: CPointer<*>?, dwInfoType: Int, lpQueryBuffer: CPointer<*>?, dwInBufferSize: UInt): Int = proc(procs, 7, "ADVAPI32.dll", "SaferSetLevelInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(LevelHandle), dwInfoType, address(lpQueryBuffer), dwInBufferSize.toInt())

fun SaferSetLevelInformation(LevelHandle: CValuesRef<*>?, dwInfoType: Int, lpQueryBuffer: CValuesRef<*>?, dwInBufferSize: UInt): Int = memScoped { SaferSetLevelInformation(LevelHandle?.getPointer(this), dwInfoType, lpQueryBuffer?.getPointer(this), dwInBufferSize) }

fun SaferRecordEventLogEntry(hLevel: CPointer<*>?, szTargetPath: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 8, "ADVAPI32.dll", "SaferRecordEventLogEntry").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLevel), address(szTargetPath), address(lpReserved))

fun SaferRecordEventLogEntry(hLevel: CValuesRef<*>?, szTargetPath: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { SaferRecordEventLogEntry(hLevel?.getPointer(this), szTargetPath?.getPointer(this), lpReserved?.getPointer(this)) }

fun SaferiIsExecutableFileType(szFullPathname: CPointer<*>?, bFromShellExecute: UByte): Int = proc(procs, 9, "ADVAPI32.dll", "SaferiIsExecutableFileType").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(szFullPathname), bFromShellExecute.toInt())

fun SaferiIsExecutableFileType(szFullPathname: CValuesRef<*>?, bFromShellExecute: UByte): Int = memScoped { SaferiIsExecutableFileType(szFullPathname?.getPointer(this), bFromShellExecute) }

class SAFER_CODE_PROPERTIES_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCheckFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ImagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hImageFileHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var UrlZoneId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ImageHash: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var dwImageHashSize: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var ImageSize: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var HashAlgorithm: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var pByteBlock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var dwWVTUIChoice: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
}

class SAFER_CODE_PROPERTIES_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCheckFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ImagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hImageFileHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var UrlZoneId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ImageHash: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var dwImageHashSize: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var ImageSize: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var HashAlgorithm: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var pByteBlock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var dwWVTUIChoice: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var PackageMoniker: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var PackagePublisher: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var PackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var PackageVersion: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var PackageIsFramework: Int
        get() = memberAt<IntVar>(168L).value
        set(value) {
            memberAt<IntVar>(168L).value = value
        }
}

typealias SAFER_COMPUTE_TOKEN_FROM_LEVEL_FLAGS = UInt

const val SAFER_TOKEN_NULL_IF_EQUAL: UInt = 0x1u

const val SAFER_TOKEN_COMPARE_ONLY: UInt = 0x2u

const val SAFER_TOKEN_MAKE_INERT: UInt = 0x4u

const val SAFER_TOKEN_WANT_FLAGS: UInt = 0x8u

class SAFER_HASH_IDENTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1144, 8)

    val header: SAFER_IDENTIFICATION_HEADER get() = memberAt(0L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(32L)
    val FriendlyName: CPointer<UShortVar> get() = arrayMemberAt(544L)
    var HashSize: UInt
        get() = memberAt<UIntVar>(1056L).value
        set(value) {
            memberAt<UIntVar>(1056L).value = value
        }
    val ImageHash: CPointer<UByteVar> get() = arrayMemberAt(1060L)
    var HashAlgorithm: UInt
        get() = memberAt<UIntVar>(1124L).value
        set(value) {
            memberAt<UIntVar>(1124L).value = value
        }
    var ImageSize: Long
        get() = memberAt<LongVar>(1128L).value
        set(value) {
            memberAt<LongVar>(1128L).value = value
        }
    var dwSaferFlags: UInt
        get() = memberAt<UIntVar>(1136L).value
        set(value) {
            memberAt<UIntVar>(1136L).value = value
        }
}

class SAFER_HASH_IDENTIFICATION2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1216, 8)

    val hashIdentification: SAFER_HASH_IDENTIFICATION get() = memberAt(0L)
    var HashSize: UInt
        get() = memberAt<UIntVar>(1144L).value
        set(value) {
            memberAt<UIntVar>(1144L).value = value
        }
    val ImageHash: CPointer<UByteVar> get() = arrayMemberAt(1148L)
    var HashAlgorithm: UInt
        get() = memberAt<UIntVar>(1212L).value
        set(value) {
            memberAt<UIntVar>(1212L).value = value
        }
}

class SAFER_IDENTIFICATION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwIdentificationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cbStructSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val IdentificationGuid: GUID get() = memberAt(8L)
    val lastModified: platform.windows.FILETIME get() = memberAt(24L)
}

typealias SAFER_IDENTIFICATION_TYPES = Int

const val SaferIdentityDefault: Int = 0

const val SaferIdentityTypeImageName: Int = 1

const val SaferIdentityTypeImageHash: Int = 2

const val SaferIdentityTypeUrlZone: Int = 3

const val SaferIdentityTypeCertificate: Int = 4

typealias SAFER_OBJECT_INFO_CLASS = Int

const val SaferObjectLevelId: Int = 1

const val SaferObjectScopeId: Int = 2

const val SaferObjectFriendlyName: Int = 3

const val SaferObjectDescription: Int = 4

const val SaferObjectBuiltin: Int = 5

const val SaferObjectDisallowed: Int = 6

const val SaferObjectDisableMaxPrivilege: Int = 7

const val SaferObjectInvertDeletedPrivileges: Int = 8

const val SaferObjectDeletedPrivileges: Int = 9

const val SaferObjectDefaultOwner: Int = 10

const val SaferObjectSidsToDisable: Int = 11

const val SaferObjectRestrictedSidsInverted: Int = 12

const val SaferObjectRestrictedSidsAdded: Int = 13

const val SaferObjectAllIdentificationGuids: Int = 14

const val SaferObjectSingleIdentification: Int = 15

const val SaferObjectExtendedError: Int = 16

class SAFER_PATHNAME_IDENTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    val header: SAFER_IDENTIFICATION_HEADER get() = memberAt(0L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(32L)
    var ImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(544L).value
        set(value) {
            memberAt<COpaquePointerVar>(544L).value = value
        }
    var dwSaferFlags: UInt
        get() = memberAt<UIntVar>(552L).value
        set(value) {
            memberAt<UIntVar>(552L).value = value
        }
}

typealias SAFER_POLICY_INFO_CLASS = Int

const val SaferPolicyLevelList: Int = 1

const val SaferPolicyEnableTransparentEnforcement: Int = 2

const val SaferPolicyDefaultLevel: Int = 3

const val SaferPolicyEvaluateUserScope: Int = 4

const val SaferPolicyScopeFlags: Int = 5

const val SaferPolicyDefaultLevelFlags: Int = 6

const val SaferPolicyAuthenticodeEnabled: Int = 7

class SAFER_URLZONE_IDENTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val header: SAFER_IDENTIFICATION_HEADER get() = memberAt(0L)
    var UrlZoneId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwSaferFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

