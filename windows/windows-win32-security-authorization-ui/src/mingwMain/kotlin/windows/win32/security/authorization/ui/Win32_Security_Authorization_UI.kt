@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.authorization.ui

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(3)

const val SI_EDIT_PERMS: Int = 0

const val SI_EDIT_OWNER: Int = 1

const val SI_CONTAINER: Int = 4

const val SI_READONLY: Int = 8

const val SI_RESET: Int = 32

const val SI_OWNER_READONLY: Int = 64

const val SI_OWNER_RECURSE: Int = 256

const val SI_NO_ACL_PROTECT: Int = 512

const val SI_NO_TREE_APPLY: Int = 1024

const val SI_PAGE_TITLE: Int = 2048

const val SI_SERVER_IS_DC: Int = 4096

const val SI_RESET_DACL_TREE: Int = 16384

const val SI_RESET_SACL_TREE: Int = 32768

const val SI_OBJECT_GUID: Int = 65536

const val SI_ACCESS_SPECIFIC: Int = 65536

const val SI_ACCESS_GENERAL: Int = 131072

const val SI_ACCESS_CONTAINER: Int = 262144

const val SI_ACCESS_PROPERTY: Int = 524288

const val DOBJ_RES_CONT: Int = 1

const val DOBJ_RES_ROOT: Int = 2

const val DOBJ_VOL_NTACLS: Int = 4

const val DOBJ_COND_NTACLS: Int = 8

const val DOBJ_RIBBON_LAUNCH: Int = 16

const val CFSTR_ACLUI_SID_INFO_LIST: String = "CFSTR_ACLUI_SID_INFO_LIST"

const val SECURITY_OBJECT_ID_OBJECT_SD: UInt = 0x1u

const val SECURITY_OBJECT_ID_SHARE: UInt = 0x2u

const val SECURITY_OBJECT_ID_CENTRAL_POLICY: UInt = 0x3u

const val SECURITY_OBJECT_ID_CENTRAL_ACCESS_RULE: UInt = 0x4u

fun CreateSecurityPage(psi: CPointer<*>?): COpaquePointer? = proc(procs, 0, "ACLUI.dll", "CreateSecurityPage").toCPointer<CFunction<(Long) -> Long>>()!!(address(psi)).toCPointer<COpaque>()

fun CreateSecurityPage(psi: CValuesRef<*>?): COpaquePointer? = memScoped { CreateSecurityPage(psi?.getPointer(this)) }

fun EditSecurity(hwndOwner: CPointer<*>?, psi: CPointer<*>?): Int = proc(procs, 1, "ACLUI.dll", "EditSecurity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwndOwner), address(psi))

fun EditSecurity(hwndOwner: CValuesRef<*>?, psi: CValuesRef<*>?): Int = memScoped { EditSecurity(hwndOwner?.getPointer(this), psi?.getPointer(this)) }

fun EditSecurityAdvanced(hwndOwner: CPointer<*>?, psi: CPointer<*>?, uSIPage: Int): Int = proc(procs, 2, "ACLUI.dll", "EditSecurityAdvanced").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwndOwner), address(psi), uSIPage)

fun EditSecurityAdvanced(hwndOwner: CValuesRef<*>?, psi: CValuesRef<*>?, uSIPage: Int): Int = memScoped { EditSecurityAdvanced(hwndOwner?.getPointer(this), psi?.getPointer(this), uSIPage) }

class EFFPERM_RESULT_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fEvaluated: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var cObjectTypeListLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pObjectTypeList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pGrantedAccessList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

private fun abiIEffectivePermission_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

open class IEffectivePermission(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEffectivePermission(pguidObjectType: CPointer<*>?, pUserSid: CPointer<*>?, pszServerName: CPointer<*>?, pSD: CPointer<*>?, ppObjectTypeList: CPointer<*>?, pcObjectTypeListLength: CPointer<*>?, ppGrantedAccessList: CPointer<*>?, pcGrantedAccessListLength: CPointer<*>?): Int = checkHresult(abiIEffectivePermission_3(ptr, pguidObjectType, pUserSid, pszServerName, pSD, ppObjectTypeList, pcObjectTypeListLength, ppGrantedAccessList, pcGrantedAccessListLength))
    fun GetEffectivePermission(pguidObjectType: CValuesRef<*>?, pUserSid: CValuesRef<*>?, pszServerName: CValuesRef<*>?, pSD: CValuesRef<*>?, ppObjectTypeList: CValuesRef<*>?, pcObjectTypeListLength: CValuesRef<*>?, ppGrantedAccessList: CValuesRef<*>?, pcGrantedAccessListLength: CValuesRef<*>?): Int = memScoped { GetEffectivePermission(pguidObjectType?.getPointer(this), pUserSid?.getPointer(this), pszServerName?.getPointer(this), pSD?.getPointer(this), ppObjectTypeList?.getPointer(this), pcObjectTypeListLength?.getPointer(this), ppGrantedAccessList?.getPointer(this), pcGrantedAccessListLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3853dc76u, 0x9f35u, 0x407cu, 0x88a1d19344365fbcuL)
    }
}

interface IEffectivePermissionImpl {
    fun GetEffectivePermission(pguidObjectType: COpaquePointer?, pUserSid: COpaquePointer?, pszServerName: COpaquePointer?, pSD: COpaquePointer?, ppObjectTypeList: COpaquePointer?, pcObjectTypeListLength: COpaquePointer?, ppGrantedAccessList: COpaquePointer?, pcGrantedAccessListLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3853dc76u, 0x9f35u, 0x407cu, 0x88a1d19344365fbcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3853dc76u, 0x9f35u, 0x407cu, 0x88a1d19344365fbcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IEffectivePermissionImpl).GetEffectivePermission(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIEffectivePermission2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12), address(a13))

open class IEffectivePermission2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ComputeEffectivePermissionWithSecondarySecurity(pSid: CPointer<*>?, pDeviceSid: CPointer<*>?, pszServerName: CPointer<*>?, pSecurityObjects: CPointer<*>?, dwSecurityObjectCount: UInt, pUserGroups: CPointer<*>?, pAuthzUserGroupsOperations: CPointer<*>?, pDeviceGroups: CPointer<*>?, pAuthzDeviceGroupsOperations: CPointer<*>?, pAuthzUserClaims: CPointer<*>?, pAuthzUserClaimsOperations: CPointer<*>?, pAuthzDeviceClaims: CPointer<*>?, pAuthzDeviceClaimsOperations: CPointer<*>?, pEffpermResultLists: CPointer<*>?): Int = checkHresult(abiIEffectivePermission2_3(ptr, pSid, pDeviceSid, pszServerName, pSecurityObjects, dwSecurityObjectCount, pUserGroups, pAuthzUserGroupsOperations, pDeviceGroups, pAuthzDeviceGroupsOperations, pAuthzUserClaims, pAuthzUserClaimsOperations, pAuthzDeviceClaims, pAuthzDeviceClaimsOperations, pEffpermResultLists))
    fun ComputeEffectivePermissionWithSecondarySecurity(pSid: CValuesRef<*>?, pDeviceSid: CValuesRef<*>?, pszServerName: CValuesRef<*>?, pSecurityObjects: CValuesRef<*>?, dwSecurityObjectCount: UInt, pUserGroups: CValuesRef<*>?, pAuthzUserGroupsOperations: CValuesRef<*>?, pDeviceGroups: CValuesRef<*>?, pAuthzDeviceGroupsOperations: CValuesRef<*>?, pAuthzUserClaims: CValuesRef<*>?, pAuthzUserClaimsOperations: CValuesRef<*>?, pAuthzDeviceClaims: CValuesRef<*>?, pAuthzDeviceClaimsOperations: CValuesRef<*>?, pEffpermResultLists: CValuesRef<*>?): Int = memScoped { ComputeEffectivePermissionWithSecondarySecurity(pSid?.getPointer(this), pDeviceSid?.getPointer(this), pszServerName?.getPointer(this), pSecurityObjects?.getPointer(this), dwSecurityObjectCount, pUserGroups?.getPointer(this), pAuthzUserGroupsOperations?.getPointer(this), pDeviceGroups?.getPointer(this), pAuthzDeviceGroupsOperations?.getPointer(this), pAuthzUserClaims?.getPointer(this), pAuthzUserClaimsOperations?.getPointer(this), pAuthzDeviceClaims?.getPointer(this), pAuthzDeviceClaimsOperations?.getPointer(this), pEffpermResultLists?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x941fabcau, 0xdd47u, 0x4fcau, 0x90bbb0e10255f20duL)
    }
}

interface IEffectivePermission2Impl {
    fun ComputeEffectivePermissionWithSecondarySecurity(pSid: COpaquePointer?, pDeviceSid: COpaquePointer?, pszServerName: COpaquePointer?, pSecurityObjects: COpaquePointer?, dwSecurityObjectCount: UInt, pUserGroups: COpaquePointer?, pAuthzUserGroupsOperations: COpaquePointer?, pDeviceGroups: COpaquePointer?, pAuthzDeviceGroupsOperations: COpaquePointer?, pAuthzUserClaims: COpaquePointer?, pAuthzUserClaimsOperations: COpaquePointer?, pAuthzDeviceClaims: COpaquePointer?, pAuthzDeviceClaimsOperations: COpaquePointer?, pEffpermResultLists: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x941fabcau, 0xdd47u, 0x4fcau, 0x90bbb0e10255f20duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x941fabcau, 0xdd47u, 0x4fcau, 0x90bbb0e10255f20duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer? -> implemented(self) { (it as IEffectivePermission2Impl).ComputeEffectivePermissionWithSecondarySecurity(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13) } },
            ))
        }
    }
}

private fun abiISecurityInformation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityInformation_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiISecurityInformation_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISecurityInformation_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiISecurityInformation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISecurityInformation_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecurityInformation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class ISecurityInformation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectInformation(pObjectInfo: CPointer<*>?): Int = checkHresult(abiISecurityInformation_3(ptr, pObjectInfo))
    fun GetObjectInformation(pObjectInfo: CValuesRef<*>?): Int = memScoped { GetObjectInformation(pObjectInfo?.getPointer(this)) }
    fun GetSecurity(RequestedInformation: UInt, ppSecurityDescriptor: CPointer<*>?, fDefault: Int): Int = checkHresult(abiISecurityInformation_4(ptr, RequestedInformation, ppSecurityDescriptor, fDefault))
    fun GetSecurity(RequestedInformation: UInt, ppSecurityDescriptor: CValuesRef<*>?, fDefault: Int): Int = memScoped { GetSecurity(RequestedInformation, ppSecurityDescriptor?.getPointer(this), fDefault) }
    fun SetSecurity(SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = checkHresult(abiISecurityInformation_5(ptr, SecurityInformation, pSecurityDescriptor))
    fun SetSecurity(SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { SetSecurity(SecurityInformation, pSecurityDescriptor?.getPointer(this)) }
    fun GetAccessRights(pguidObjectType: CPointer<*>?, dwFlags: UInt, ppAccess: CPointer<*>?, pcAccesses: CPointer<*>?, piDefaultAccess: CPointer<*>?): Int = checkHresult(abiISecurityInformation_6(ptr, pguidObjectType, dwFlags, ppAccess, pcAccesses, piDefaultAccess))
    fun GetAccessRights(pguidObjectType: CValuesRef<*>?, dwFlags: UInt, ppAccess: CValuesRef<*>?, pcAccesses: CValuesRef<*>?, piDefaultAccess: CValuesRef<*>?): Int = memScoped { GetAccessRights(pguidObjectType?.getPointer(this), dwFlags, ppAccess?.getPointer(this), pcAccesses?.getPointer(this), piDefaultAccess?.getPointer(this)) }
    fun MapGeneric(pguidObjectType: CPointer<*>?, pAceFlags: CPointer<*>?, pMask: CPointer<*>?): Int = checkHresult(abiISecurityInformation_7(ptr, pguidObjectType, pAceFlags, pMask))
    fun MapGeneric(pguidObjectType: CValuesRef<*>?, pAceFlags: CValuesRef<*>?, pMask: CValuesRef<*>?): Int = memScoped { MapGeneric(pguidObjectType?.getPointer(this), pAceFlags?.getPointer(this), pMask?.getPointer(this)) }
    fun GetInheritTypes(ppInheritTypes: CPointer<*>?, pcInheritTypes: CPointer<*>?): Int = checkHresult(abiISecurityInformation_8(ptr, ppInheritTypes, pcInheritTypes))
    fun GetInheritTypes(ppInheritTypes: CValuesRef<*>?, pcInheritTypes: CValuesRef<*>?): Int = memScoped { GetInheritTypes(ppInheritTypes?.getPointer(this), pcInheritTypes?.getPointer(this)) }
    fun PropertySheetPageCallback(hwnd: CPointer<*>?, uMsg: UInt, uPage: Int): Int = checkHresult(abiISecurityInformation_9(ptr, hwnd, uMsg, uPage))
    fun PropertySheetPageCallback(hwnd: CValuesRef<*>?, uMsg: UInt, uPage: Int): Int = memScoped { PropertySheetPageCallback(hwnd?.getPointer(this), uMsg, uPage) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x965fc360u, 0x16ffu, 0x11d0u, 0x91cb00aa00bbb723uL)
    }
}

interface ISecurityInformationImpl {
    fun GetObjectInformation(pObjectInfo: COpaquePointer?): Int
    fun GetSecurity(RequestedInformation: UInt, ppSecurityDescriptor: COpaquePointer?, fDefault: Int): Int
    fun SetSecurity(SecurityInformation: UInt, pSecurityDescriptor: COpaquePointer?): Int
    fun GetAccessRights(pguidObjectType: COpaquePointer?, dwFlags: UInt, ppAccess: COpaquePointer?, pcAccesses: COpaquePointer?, piDefaultAccess: COpaquePointer?): Int
    fun MapGeneric(pguidObjectType: COpaquePointer?, pAceFlags: COpaquePointer?, pMask: COpaquePointer?): Int
    fun GetInheritTypes(ppInheritTypes: COpaquePointer?, pcInheritTypes: COpaquePointer?): Int
    fun PropertySheetPageCallback(hwnd: COpaquePointer?, uMsg: UInt, uPage: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x965fc360u, 0x16ffu, 0x11d0u, 0x91cb00aa00bbb723uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x965fc360u, 0x16ffu, 0x11d0u, 0x91cb00aa00bbb723uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityInformationImpl).GetObjectInformation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISecurityInformationImpl).GetSecurity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISecurityInformationImpl).SetSecurity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ISecurityInformationImpl).GetAccessRights(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISecurityInformationImpl).MapGeneric(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISecurityInformationImpl).GetInheritTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as ISecurityInformationImpl).PropertySheetPageCallback(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISecurityInformation2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityInformation2_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ISecurityInformation2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsDaclCanonical(pDacl: CPointer<*>?): Int = abiISecurityInformation2_3(ptr, pDacl)
    fun IsDaclCanonical(pDacl: CValuesRef<*>?): Int = memScoped { IsDaclCanonical(pDacl?.getPointer(this)) }
    fun LookupSids(cSids: UInt, rgpSids: CPointer<*>?, ppdo: CPointer<*>?): Int = checkHresult(abiISecurityInformation2_4(ptr, cSids, rgpSids, ppdo))
    fun LookupSids(cSids: UInt, rgpSids: CValuesRef<*>?, ppdo: CValuesRef<*>?): Int = memScoped { LookupSids(cSids, rgpSids?.getPointer(this), ppdo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3ccfdb4u, 0x6f88u, 0x11d2u, 0xa3ce00c04fb1782auL)
    }
}

interface ISecurityInformation2Impl {
    fun IsDaclCanonical(pDacl: COpaquePointer?): Int
    fun LookupSids(cSids: UInt, rgpSids: COpaquePointer?, ppdo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3ccfdb4u, 0x6f88u, 0x11d2u, 0xa3ce00c04fb1782auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3ccfdb4u, 0x6f88u, 0x11d2u, 0xa3ce00c04fb1782auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityInformation2Impl).IsDaclCanonical(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISecurityInformation2Impl).LookupSids(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISecurityInformation3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecurityInformation3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISecurityInformation3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFullResourceName(ppszResourceName: CPointer<*>?): Int = checkHresult(abiISecurityInformation3_3(ptr, ppszResourceName))
    fun GetFullResourceName(ppszResourceName: CValuesRef<*>?): Int = memScoped { GetFullResourceName(ppszResourceName?.getPointer(this)) }
    fun OpenElevatedEditor(hWnd: CPointer<*>?, uPage: Int): Int = checkHresult(abiISecurityInformation3_4(ptr, hWnd, uPage))
    fun OpenElevatedEditor(hWnd: CValuesRef<*>?, uPage: Int): Int = memScoped { OpenElevatedEditor(hWnd?.getPointer(this), uPage) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2cdc9ccu, 0x31bdu, 0x4f8fu, 0x8c8bb641af516a1auL)
    }
}

interface ISecurityInformation3Impl {
    fun GetFullResourceName(ppszResourceName: COpaquePointer?): Int
    fun OpenElevatedEditor(hWnd: COpaquePointer?, uPage: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2cdc9ccu, 0x31bdu, 0x4f8fu, 0x8c8bb641af516a1auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe2cdc9ccu, 0x31bdu, 0x4f8fu, 0x8c8bb641af516a1auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISecurityInformation3Impl).GetFullResourceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISecurityInformation3Impl).OpenElevatedEditor(a0, a1) } },
            ))
        }
    }
}

private fun abiISecurityInformation4_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISecurityInformation4(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSecondarySecurity(pSecurityObjects: CPointer<*>?, pSecurityObjectCount: CPointer<*>?): Int = checkHresult(abiISecurityInformation4_3(ptr, pSecurityObjects, pSecurityObjectCount))
    fun GetSecondarySecurity(pSecurityObjects: CValuesRef<*>?, pSecurityObjectCount: CValuesRef<*>?): Int = memScoped { GetSecondarySecurity(pSecurityObjects?.getPointer(this), pSecurityObjectCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea961070u, 0xcd14u, 0x4621u, 0xace4f63c03e583e4uL)
    }
}

interface ISecurityInformation4Impl {
    fun GetSecondarySecurity(pSecurityObjects: COpaquePointer?, pSecurityObjectCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea961070u, 0xcd14u, 0x4621u, 0xace4f63c03e583e4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea961070u, 0xcd14u, 0x4621u, 0xace4f63c03e583e4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISecurityInformation4Impl).GetSecondarySecurity(a0, a1) } },
            ))
        }
    }
}

private fun abiISecurityObjectTypeInfo_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ISecurityObjectTypeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInheritSource(si: UInt, pACL: CPointer<*>?, ppInheritArray: CPointer<*>?): Int = checkHresult(abiISecurityObjectTypeInfo_3(ptr, si, pACL, ppInheritArray))
    fun GetInheritSource(si: UInt, pACL: CValuesRef<*>?, ppInheritArray: CValuesRef<*>?): Int = memScoped { GetInheritSource(si, pACL?.getPointer(this), ppInheritArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc3066ebu, 0x79efu, 0x444bu, 0x9111d18a75ebf2fauL)
    }
}

interface ISecurityObjectTypeInfoImpl {
    fun GetInheritSource(si: UInt, pACL: COpaquePointer?, ppInheritArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc3066ebu, 0x79efu, 0x444bu, 0x9111d18a75ebf2fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc3066ebu, 0x79efu, 0x444bu, 0x9111d18a75ebf2fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISecurityObjectTypeInfoImpl).GetInheritSource(a0, a1, a2) } },
            ))
        }
    }
}

typealias SECURITY_INFO_PAGE_FLAGS = UInt

const val SI_ADVANCED: UInt = 0x10u

const val SI_EDIT_AUDITS: UInt = 0x2u

const val SI_EDIT_PROPERTIES: UInt = 0x80u

class SECURITY_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pData2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbData2: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Id: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var fWellKnown: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
}

class SID_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwzCommonName: COpaquePointer?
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
}

class SID_INFO_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cItems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aSidInfo: CPointer<SID_INFO> get() = arrayMemberAt(8L)
}

class SI_ACCESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pguid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var mask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SI_INHERIT_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pguid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SI_OBJECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszPageTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val guidObjectType: GUID get() = memberAt(40L)
}

typealias SI_OBJECT_INFO_FLAGS = UInt

const val SI_AUDITS_ELEVATION_REQUIRED: UInt = 0x2000000u

const val SI_DISABLE_DENY_ACE: UInt = 0x80000000u

const val SI_EDIT_EFFECTIVE: UInt = 0x20000u

const val SI_ENABLE_CENTRAL_POLICY: UInt = 0x40000000u

const val SI_ENABLE_EDIT_ATTRIBUTE_CONDITION: UInt = 0x20000000u

const val SI_MAY_WRITE: UInt = 0x10000000u

const val SI_NO_ADDITIONAL_PERMISSION: UInt = 0x200000u

const val SI_OWNER_ELEVATION_REQUIRED: UInt = 0x4000000u

const val SI_PERMS_ELEVATION_REQUIRED: UInt = 0x1000000u

const val SI_RESET_DACL: UInt = 0x40000u

const val SI_RESET_OWNER: UInt = 0x100000u

const val SI_RESET_SACL: UInt = 0x80000u

const val SI_SCOPE_ELEVATION_REQUIRED: UInt = 0x8000000u

const val SI_VIEW_ONLY: UInt = 0x400000u

typealias SI_PAGE_ACTIVATED = Int

const val SI_SHOW_DEFAULT: Int = 0

const val SI_SHOW_PERM_ACTIVATED: Int = 1

const val SI_SHOW_AUDIT_ACTIVATED: Int = 2

const val SI_SHOW_OWNER_ACTIVATED: Int = 3

const val SI_SHOW_EFFECTIVE_ACTIVATED: Int = 4

const val SI_SHOW_SHARE_ACTIVATED: Int = 5

const val SI_SHOW_CENTRAL_POLICY_ACTIVATED: Int = 6

typealias SI_PAGE_TYPE = Int

const val SI_PAGE_PERM: Int = 0

const val SI_PAGE_ADVPERM: Int = 1

const val SI_PAGE_AUDIT: Int = 2

const val SI_PAGE_OWNER: Int = 3

const val SI_PAGE_EFFECTIVE: Int = 4

const val SI_PAGE_TAKEOWNERSHIP: Int = 5

const val SI_PAGE_SHARE: Int = 6

