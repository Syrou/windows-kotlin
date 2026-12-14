@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.data.rightsmanagement

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(84)

const val DRMHANDLE_INVALID: UInt = 0x0u

const val DRMENVHANDLE_INVALID: UInt = 0x0u

const val DRMQUERYHANDLE_INVALID: UInt = 0x0u

const val DRMHSESSION_INVALID: UInt = 0x0u

const val DRMPUBHANDLE_INVALID: UInt = 0x0u

const val DRM_AL_NONSILENT: UInt = 0x1u

const val DRM_AL_NOPERSIST: UInt = 0x2u

const val DRM_AL_CANCEL: UInt = 0x4u

const val DRM_AL_FETCHNOADVISORY: UInt = 0x8u

const val DRM_AL_NOUI: UInt = 0x10u

const val DRM_ACTIVATE_MACHINE: UInt = 0x1u

const val DRM_ACTIVATE_GROUPIDENTITY: UInt = 0x2u

const val DRM_ACTIVATE_TEMPORARY: UInt = 0x4u

const val DRM_ACTIVATE_CANCEL: UInt = 0x8u

const val DRM_ACTIVATE_SILENT: UInt = 0x10u

const val DRM_ACTIVATE_SHARED_GROUPIDENTITY: UInt = 0x20u

const val DRM_ACTIVATE_DELAYED: UInt = 0x40u

const val DRM_EL_MACHINE: UInt = 0x1u

const val DRM_EL_GROUPIDENTITY: UInt = 0x2u

const val DRM_EL_GROUPIDENTITY_NAME: UInt = 0x4u

const val DRM_EL_GROUPIDENTITY_LID: UInt = 0x8u

const val DRM_EL_SPECIFIED_GROUPIDENTITY: UInt = 0x10u

const val DRM_EL_EUL: UInt = 0x20u

const val DRM_EL_EUL_LID: UInt = 0x40u

const val DRM_EL_CLIENTLICENSOR: UInt = 0x80u

const val DRM_EL_CLIENTLICENSOR_LID: UInt = 0x100u

const val DRM_EL_SPECIFIED_CLIENTLICENSOR: UInt = 0x200u

const val DRM_EL_REVOCATIONLIST: UInt = 0x400u

const val DRM_EL_REVOCATIONLIST_LID: UInt = 0x800u

const val DRM_EL_EXPIRED: UInt = 0x1000u

const val DRM_EL_ISSUERNAME: UInt = 0x2000u

const val DRM_EL_ISSUANCELICENSE_TEMPLATE: UInt = 0x4000u

const val DRM_EL_ISSUANCELICENSE_TEMPLATE_LID: UInt = 0x8000u

const val DRM_ADD_LICENSE_NOPERSIST: UInt = 0x0u

const val DRM_ADD_LICENSE_PERSIST: UInt = 0x1u

const val DRM_SERVICE_TYPE_ACTIVATION: UInt = 0x1u

const val DRM_SERVICE_TYPE_CERTIFICATION: UInt = 0x2u

const val DRM_SERVICE_TYPE_PUBLISHING: UInt = 0x4u

const val DRM_SERVICE_TYPE_CLIENTLICENSOR: UInt = 0x8u

const val DRM_SERVICE_TYPE_SILENT: UInt = 0x10u

const val DRM_SERVICE_LOCATION_INTERNET: UInt = 0x1u

const val DRM_SERVICE_LOCATION_ENTERPRISE: UInt = 0x2u

const val DRM_DEFAULTGROUPIDTYPE_WINDOWSAUTH: String = "WindowsAuthProvider"

const val DRM_DEFAULTGROUPIDTYPE_PASSPORT: String = "PassportAuthProvider"

const val DRM_SIGN_ONLINE: UInt = 0x1u

const val DRM_SIGN_OFFLINE: UInt = 0x2u

const val DRM_SIGN_CANCEL: UInt = 0x4u

const val DRM_SERVER_ISSUANCELICENSE: UInt = 0x8u

const val DRM_AUTO_GENERATE_KEY: UInt = 0x10u

const val DRM_OWNER_LICENSE_NOPERSIST: UInt = 0x20u

const val DRM_REUSE_KEY: UInt = 0x40u

const val DRM_LOCKBOXTYPE_NONE: UInt = 0x0u

const val DRM_LOCKBOXTYPE_WHITEBOX: UInt = 0x1u

const val DRM_LOCKBOXTYPE_BLACKBOX: UInt = 0x2u

const val DRM_LOCKBOXTYPE_DEFAULT: UInt = 0x2u

const val DRM_AILT_NONSILENT: UInt = 0x1u

const val DRM_AILT_OBTAIN_ALL: UInt = 0x2u

const val DRM_AILT_CANCEL: UInt = 0x4u

const val MSDRM_CLIENT_ZONE: UInt = 0xcf00u

const val MSDRM_POLICY_ZONE: UInt = 0x9300u

const val DRMIDVERSION: UInt = 0x0u

const val DRMBOUNDLICENSEPARAMSVERSION: UInt = 0x1u

const val DRMBINDINGFLAGS_IGNORE_VALIDITY_INTERVALS: UInt = 0x1u

const val DRMLICENSEACQDATAVERSION: UInt = 0x0u

const val DRMACTSERVINFOVERSION: UInt = 0x0u

const val DRMCLIENTSTRUCTVERSION: UInt = 0x1u

const val DRMCALLBACKVERSION: UInt = 0x1u

fun DRMSetGlobalOptions(eGlobalOptions: Int, pvdata: CPointer<*>?, dwlen: UInt): Int = proc(procs, 0, "msdrm.dll", "DRMSetGlobalOptions").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(eGlobalOptions, address(pvdata), dwlen.toInt())

fun DRMSetGlobalOptions(eGlobalOptions: Int, pvdata: CValuesRef<*>?, dwlen: UInt): Int = memScoped { DRMSetGlobalOptions(eGlobalOptions, pvdata?.getPointer(this), dwlen) }

fun DRMGetClientVersion(pDRMClientVersionInfo: CPointer<*>?): Int = proc(procs, 1, "msdrm.dll", "DRMGetClientVersion").toCPointer<CFunction<(Long) -> Int>>()!!(address(pDRMClientVersionInfo))

fun DRMGetClientVersion(pDRMClientVersionInfo: CValuesRef<*>?): Int = memScoped { DRMGetClientVersion(pDRMClientVersionInfo?.getPointer(this)) }

fun DRMInitEnvironment(eSecurityProviderType: Int, eSpecification: Int, wszSecurityProvider: CPointer<*>?, wszManifestCredentials: CPointer<*>?, wszMachineCredentials: CPointer<*>?, phEnv: CPointer<*>?, phDefaultLibrary: CPointer<*>?): Int = proc(procs, 2, "msdrm.dll", "DRMInitEnvironment").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(eSecurityProviderType, eSpecification, address(wszSecurityProvider), address(wszManifestCredentials), address(wszMachineCredentials), address(phEnv), address(phDefaultLibrary))

fun DRMInitEnvironment(eSecurityProviderType: Int, eSpecification: Int, wszSecurityProvider: CValuesRef<*>?, wszManifestCredentials: CValuesRef<*>?, wszMachineCredentials: CValuesRef<*>?, phEnv: CValuesRef<*>?, phDefaultLibrary: CValuesRef<*>?): Int = memScoped { DRMInitEnvironment(eSecurityProviderType, eSpecification, wszSecurityProvider?.getPointer(this), wszManifestCredentials?.getPointer(this), wszMachineCredentials?.getPointer(this), phEnv?.getPointer(this), phDefaultLibrary?.getPointer(this)) }

fun DRMLoadLibrary(hEnv: UInt, eSpecification: Int, wszLibraryProvider: CPointer<*>?, wszCredentials: CPointer<*>?, phLibrary: CPointer<*>?): Int = proc(procs, 3, "msdrm.dll", "DRMLoadLibrary").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(hEnv.toInt(), eSpecification, address(wszLibraryProvider), address(wszCredentials), address(phLibrary))

fun DRMLoadLibrary(hEnv: UInt, eSpecification: Int, wszLibraryProvider: CValuesRef<*>?, wszCredentials: CValuesRef<*>?, phLibrary: CValuesRef<*>?): Int = memScoped { DRMLoadLibrary(hEnv, eSpecification, wszLibraryProvider?.getPointer(this), wszCredentials?.getPointer(this), phLibrary?.getPointer(this)) }

fun DRMCreateEnablingPrincipal(hEnv: UInt, hLibrary: UInt, wszObject: CPointer<*>?, pidPrincipal: CPointer<*>?, wszCredentials: CPointer<*>?, phEnablingPrincipal: CPointer<*>?): Int = proc(procs, 4, "msdrm.dll", "DRMCreateEnablingPrincipal").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long) -> Int>>()!!(hEnv.toInt(), hLibrary.toInt(), address(wszObject), address(pidPrincipal), address(wszCredentials), address(phEnablingPrincipal))

fun DRMCreateEnablingPrincipal(hEnv: UInt, hLibrary: UInt, wszObject: CValuesRef<*>?, pidPrincipal: CValuesRef<*>?, wszCredentials: CValuesRef<*>?, phEnablingPrincipal: CValuesRef<*>?): Int = memScoped { DRMCreateEnablingPrincipal(hEnv, hLibrary, wszObject?.getPointer(this), pidPrincipal?.getPointer(this), wszCredentials?.getPointer(this), phEnablingPrincipal?.getPointer(this)) }

fun DRMCloseHandle(handle: UInt): Int = proc(procs, 5, "msdrm.dll", "DRMCloseHandle").toCPointer<CFunction<(Int) -> Int>>()!!(handle.toInt())

fun DRMCloseEnvironmentHandle(hEnv: UInt): Int = proc(procs, 6, "msdrm.dll", "DRMCloseEnvironmentHandle").toCPointer<CFunction<(Int) -> Int>>()!!(hEnv.toInt())

fun DRMDuplicateHandle(hToCopy: UInt, phCopy: CPointer<*>?): Int = proc(procs, 7, "msdrm.dll", "DRMDuplicateHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hToCopy.toInt(), address(phCopy))

fun DRMDuplicateHandle(hToCopy: UInt, phCopy: CValuesRef<*>?): Int = memScoped { DRMDuplicateHandle(hToCopy, phCopy?.getPointer(this)) }

fun DRMDuplicateEnvironmentHandle(hToCopy: UInt, phCopy: CPointer<*>?): Int = proc(procs, 8, "msdrm.dll", "DRMDuplicateEnvironmentHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hToCopy.toInt(), address(phCopy))

fun DRMDuplicateEnvironmentHandle(hToCopy: UInt, phCopy: CValuesRef<*>?): Int = memScoped { DRMDuplicateEnvironmentHandle(hToCopy, phCopy?.getPointer(this)) }

fun DRMRegisterRevocationList(hEnv: UInt, wszRevocationList: CPointer<*>?): Int = proc(procs, 9, "msdrm.dll", "DRMRegisterRevocationList").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hEnv.toInt(), address(wszRevocationList))

fun DRMRegisterRevocationList(hEnv: UInt, wszRevocationList: CValuesRef<*>?): Int = memScoped { DRMRegisterRevocationList(hEnv, wszRevocationList?.getPointer(this)) }

fun DRMCheckSecurity(hEnv: UInt, cLevel: UInt): Int = proc(procs, 10, "msdrm.dll", "DRMCheckSecurity").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hEnv.toInt(), cLevel.toInt())

fun DRMRegisterContent(fRegister: Int): Int = proc(procs, 11, "msdrm.dll", "DRMRegisterContent").toCPointer<CFunction<(Int) -> Int>>()!!(fRegister)

fun DRMEncrypt(hCryptoProvider: UInt, iPosition: UInt, cNumInBytes: UInt, pbInData: CPointer<*>?, pcNumOutBytes: CPointer<*>?, pbOutData: CPointer<*>?): Int = proc(procs, 12, "msdrm.dll", "DRMEncrypt").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(hCryptoProvider.toInt(), iPosition.toInt(), cNumInBytes.toInt(), address(pbInData), address(pcNumOutBytes), address(pbOutData))

fun DRMEncrypt(hCryptoProvider: UInt, iPosition: UInt, cNumInBytes: UInt, pbInData: CValuesRef<*>?, pcNumOutBytes: CValuesRef<*>?, pbOutData: CValuesRef<*>?): Int = memScoped { DRMEncrypt(hCryptoProvider, iPosition, cNumInBytes, pbInData?.getPointer(this), pcNumOutBytes?.getPointer(this), pbOutData?.getPointer(this)) }

fun DRMDecrypt(hCryptoProvider: UInt, iPosition: UInt, cNumInBytes: UInt, pbInData: CPointer<*>?, pcNumOutBytes: CPointer<*>?, pbOutData: CPointer<*>?): Int = proc(procs, 13, "msdrm.dll", "DRMDecrypt").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(hCryptoProvider.toInt(), iPosition.toInt(), cNumInBytes.toInt(), address(pbInData), address(pcNumOutBytes), address(pbOutData))

fun DRMDecrypt(hCryptoProvider: UInt, iPosition: UInt, cNumInBytes: UInt, pbInData: CValuesRef<*>?, pcNumOutBytes: CValuesRef<*>?, pbOutData: CValuesRef<*>?): Int = memScoped { DRMDecrypt(hCryptoProvider, iPosition, cNumInBytes, pbInData?.getPointer(this), pcNumOutBytes?.getPointer(this), pbOutData?.getPointer(this)) }

fun DRMCreateBoundLicense(hEnv: UInt, pParams: CPointer<*>?, wszLicenseChain: CPointer<*>?, phBoundLicense: CPointer<*>?, phErrorLog: CPointer<*>?): Int = proc(procs, 14, "msdrm.dll", "DRMCreateBoundLicense").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(hEnv.toInt(), address(pParams), address(wszLicenseChain), address(phBoundLicense), address(phErrorLog))

fun DRMCreateBoundLicense(hEnv: UInt, pParams: CValuesRef<*>?, wszLicenseChain: CValuesRef<*>?, phBoundLicense: CValuesRef<*>?, phErrorLog: CValuesRef<*>?): Int = memScoped { DRMCreateBoundLicense(hEnv, pParams?.getPointer(this), wszLicenseChain?.getPointer(this), phBoundLicense?.getPointer(this), phErrorLog?.getPointer(this)) }

fun DRMCreateEnablingBitsDecryptor(hBoundLicense: UInt, wszRight: CPointer<*>?, hAuxLib: UInt, wszAuxPlug: CPointer<*>?, phDecryptor: CPointer<*>?): Int = proc(procs, 15, "msdrm.dll", "DRMCreateEnablingBitsDecryptor").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(hBoundLicense.toInt(), address(wszRight), hAuxLib.toInt(), address(wszAuxPlug), address(phDecryptor))

fun DRMCreateEnablingBitsDecryptor(hBoundLicense: UInt, wszRight: CValuesRef<*>?, hAuxLib: UInt, wszAuxPlug: CValuesRef<*>?, phDecryptor: CValuesRef<*>?): Int = memScoped { DRMCreateEnablingBitsDecryptor(hBoundLicense, wszRight?.getPointer(this), hAuxLib, wszAuxPlug?.getPointer(this), phDecryptor?.getPointer(this)) }

fun DRMCreateEnablingBitsEncryptor(hBoundLicense: UInt, wszRight: CPointer<*>?, hAuxLib: UInt, wszAuxPlug: CPointer<*>?, phEncryptor: CPointer<*>?): Int = proc(procs, 16, "msdrm.dll", "DRMCreateEnablingBitsEncryptor").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(hBoundLicense.toInt(), address(wszRight), hAuxLib.toInt(), address(wszAuxPlug), address(phEncryptor))

fun DRMCreateEnablingBitsEncryptor(hBoundLicense: UInt, wszRight: CValuesRef<*>?, hAuxLib: UInt, wszAuxPlug: CValuesRef<*>?, phEncryptor: CValuesRef<*>?): Int = memScoped { DRMCreateEnablingBitsEncryptor(hBoundLicense, wszRight?.getPointer(this), hAuxLib, wszAuxPlug?.getPointer(this), phEncryptor?.getPointer(this)) }

fun DRMAttest(hEnablingPrincipal: UInt, wszData: CPointer<*>?, eType: Int, pcAttestedBlob: CPointer<*>?, wszAttestedBlob: CPointer<*>?): Int = proc(procs, 17, "msdrm.dll", "DRMAttest").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(hEnablingPrincipal.toInt(), address(wszData), eType, address(pcAttestedBlob), address(wszAttestedBlob))

fun DRMAttest(hEnablingPrincipal: UInt, wszData: CValuesRef<*>?, eType: Int, pcAttestedBlob: CValuesRef<*>?, wszAttestedBlob: CValuesRef<*>?): Int = memScoped { DRMAttest(hEnablingPrincipal, wszData?.getPointer(this), eType, pcAttestedBlob?.getPointer(this), wszAttestedBlob?.getPointer(this)) }

fun DRMGetTime(hEnv: UInt, eTimerIdType: Int, poTimeObject: CPointer<*>?): Int = proc(procs, 18, "msdrm.dll", "DRMGetTime").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hEnv.toInt(), eTimerIdType, address(poTimeObject))

fun DRMGetTime(hEnv: UInt, eTimerIdType: Int, poTimeObject: CValuesRef<*>?): Int = memScoped { DRMGetTime(hEnv, eTimerIdType, poTimeObject?.getPointer(this)) }

fun DRMGetInfo(handle: UInt, wszAttribute: CPointer<*>?, peEncoding: CPointer<*>?, pcBuffer: CPointer<*>?, pbBuffer: CPointer<*>?): Int = proc(procs, 19, "msdrm.dll", "DRMGetInfo").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(handle.toInt(), address(wszAttribute), address(peEncoding), address(pcBuffer), address(pbBuffer))

fun DRMGetInfo(handle: UInt, wszAttribute: CValuesRef<*>?, peEncoding: CValuesRef<*>?, pcBuffer: CValuesRef<*>?, pbBuffer: CValuesRef<*>?): Int = memScoped { DRMGetInfo(handle, wszAttribute?.getPointer(this), peEncoding?.getPointer(this), pcBuffer?.getPointer(this), pbBuffer?.getPointer(this)) }

fun DRMGetEnvironmentInfo(handle: UInt, wszAttribute: CPointer<*>?, peEncoding: CPointer<*>?, pcBuffer: CPointer<*>?, pbBuffer: CPointer<*>?): Int = proc(procs, 20, "msdrm.dll", "DRMGetEnvironmentInfo").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(handle.toInt(), address(wszAttribute), address(peEncoding), address(pcBuffer), address(pbBuffer))

fun DRMGetEnvironmentInfo(handle: UInt, wszAttribute: CValuesRef<*>?, peEncoding: CValuesRef<*>?, pcBuffer: CValuesRef<*>?, pbBuffer: CValuesRef<*>?): Int = memScoped { DRMGetEnvironmentInfo(handle, wszAttribute?.getPointer(this), peEncoding?.getPointer(this), pcBuffer?.getPointer(this), pbBuffer?.getPointer(this)) }

fun DRMGetProcAddress(hLibrary: UInt, wszProcName: CPointer<*>?, ppfnProcAddress: CPointer<*>?): Int = proc(procs, 21, "msdrm.dll", "DRMGetProcAddress").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hLibrary.toInt(), address(wszProcName), address(ppfnProcAddress))

fun DRMGetProcAddress(hLibrary: UInt, wszProcName: CValuesRef<*>?, ppfnProcAddress: CValuesRef<*>?): Int = memScoped { DRMGetProcAddress(hLibrary, wszProcName?.getPointer(this), ppfnProcAddress?.getPointer(this)) }

fun DRMGetBoundLicenseObjectCount(hQueryRoot: UInt, wszSubObjectType: CPointer<*>?, pcSubObjects: CPointer<*>?): Int = proc(procs, 22, "msdrm.dll", "DRMGetBoundLicenseObjectCount").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszSubObjectType), address(pcSubObjects))

fun DRMGetBoundLicenseObjectCount(hQueryRoot: UInt, wszSubObjectType: CValuesRef<*>?, pcSubObjects: CValuesRef<*>?): Int = memScoped { DRMGetBoundLicenseObjectCount(hQueryRoot, wszSubObjectType?.getPointer(this), pcSubObjects?.getPointer(this)) }

fun DRMGetBoundLicenseObject(hQueryRoot: UInt, wszSubObjectType: CPointer<*>?, iWhich: UInt, phSubObject: CPointer<*>?): Int = proc(procs, 23, "msdrm.dll", "DRMGetBoundLicenseObject").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszSubObjectType), iWhich.toInt(), address(phSubObject))

fun DRMGetBoundLicenseObject(hQueryRoot: UInt, wszSubObjectType: CValuesRef<*>?, iWhich: UInt, phSubObject: CValuesRef<*>?): Int = memScoped { DRMGetBoundLicenseObject(hQueryRoot, wszSubObjectType?.getPointer(this), iWhich, phSubObject?.getPointer(this)) }

fun DRMGetBoundLicenseAttributeCount(hQueryRoot: UInt, wszAttribute: CPointer<*>?, pcAttributes: CPointer<*>?): Int = proc(procs, 24, "msdrm.dll", "DRMGetBoundLicenseAttributeCount").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszAttribute), address(pcAttributes))

fun DRMGetBoundLicenseAttributeCount(hQueryRoot: UInt, wszAttribute: CValuesRef<*>?, pcAttributes: CValuesRef<*>?): Int = memScoped { DRMGetBoundLicenseAttributeCount(hQueryRoot, wszAttribute?.getPointer(this), pcAttributes?.getPointer(this)) }

fun DRMGetBoundLicenseAttribute(hQueryRoot: UInt, wszAttribute: CPointer<*>?, iWhich: UInt, peEncoding: CPointer<*>?, pcBuffer: CPointer<*>?, pbBuffer: CPointer<*>?): Int = proc(procs, 25, "msdrm.dll", "DRMGetBoundLicenseAttribute").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszAttribute), iWhich.toInt(), address(peEncoding), address(pcBuffer), address(pbBuffer))

fun DRMGetBoundLicenseAttribute(hQueryRoot: UInt, wszAttribute: CValuesRef<*>?, iWhich: UInt, peEncoding: CValuesRef<*>?, pcBuffer: CValuesRef<*>?, pbBuffer: CValuesRef<*>?): Int = memScoped { DRMGetBoundLicenseAttribute(hQueryRoot, wszAttribute?.getPointer(this), iWhich, peEncoding?.getPointer(this), pcBuffer?.getPointer(this), pbBuffer?.getPointer(this)) }

fun DRMCreateClientSession(pfnCallback: CPointer<*>?, uCallbackVersion: UInt, wszGroupIDProviderType: CPointer<*>?, wszGroupID: CPointer<*>?, phClient: CPointer<*>?): Int = proc(procs, 26, "msdrm.dll", "DRMCreateClientSession").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pfnCallback), uCallbackVersion.toInt(), address(wszGroupIDProviderType), address(wszGroupID), address(phClient))

fun DRMCreateClientSession(pfnCallback: CValuesRef<*>?, uCallbackVersion: UInt, wszGroupIDProviderType: CValuesRef<*>?, wszGroupID: CValuesRef<*>?, phClient: CValuesRef<*>?): Int = memScoped { DRMCreateClientSession(pfnCallback?.getPointer(this), uCallbackVersion, wszGroupIDProviderType?.getPointer(this), wszGroupID?.getPointer(this), phClient?.getPointer(this)) }

fun DRMIsActivated(hClient: UInt, uFlags: UInt, pActServInfo: CPointer<*>?): Int = proc(procs, 27, "msdrm.dll", "DRMIsActivated").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hClient.toInt(), uFlags.toInt(), address(pActServInfo))

fun DRMIsActivated(hClient: UInt, uFlags: UInt, pActServInfo: CValuesRef<*>?): Int = memScoped { DRMIsActivated(hClient, uFlags, pActServInfo?.getPointer(this)) }

fun DRMActivate(hClient: UInt, uFlags: UInt, uLangID: UInt, pActServInfo: CPointer<*>?, pvContext: CPointer<*>?, hParentWnd: CPointer<*>?): Int = proc(procs, 28, "msdrm.dll", "DRMActivate").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(hClient.toInt(), uFlags.toInt(), uLangID.toInt(), address(pActServInfo), address(pvContext), address(hParentWnd))

fun DRMActivate(hClient: UInt, uFlags: UInt, uLangID: UInt, pActServInfo: CValuesRef<*>?, pvContext: CValuesRef<*>?, hParentWnd: CValuesRef<*>?): Int = memScoped { DRMActivate(hClient, uFlags, uLangID, pActServInfo?.getPointer(this), pvContext?.getPointer(this), hParentWnd?.getPointer(this)) }

fun DRMGetServiceLocation(hClient: UInt, uServiceType: UInt, uServiceLocation: UInt, wszIssuanceLicense: CPointer<*>?, puServiceURLLength: CPointer<*>?, wszServiceURL: CPointer<*>?): Int = proc(procs, 29, "msdrm.dll", "DRMGetServiceLocation").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(hClient.toInt(), uServiceType.toInt(), uServiceLocation.toInt(), address(wszIssuanceLicense), address(puServiceURLLength), address(wszServiceURL))

fun DRMGetServiceLocation(hClient: UInt, uServiceType: UInt, uServiceLocation: UInt, wszIssuanceLicense: CValuesRef<*>?, puServiceURLLength: CValuesRef<*>?, wszServiceURL: CValuesRef<*>?): Int = memScoped { DRMGetServiceLocation(hClient, uServiceType, uServiceLocation, wszIssuanceLicense?.getPointer(this), puServiceURLLength?.getPointer(this), wszServiceURL?.getPointer(this)) }

fun DRMCreateLicenseStorageSession(hEnv: UInt, hDefaultLibrary: UInt, hClient: UInt, uFlags: UInt, wszIssuanceLicense: CPointer<*>?, phLicenseStorage: CPointer<*>?): Int = proc(procs, 30, "msdrm.dll", "DRMCreateLicenseStorageSession").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long) -> Int>>()!!(hEnv.toInt(), hDefaultLibrary.toInt(), hClient.toInt(), uFlags.toInt(), address(wszIssuanceLicense), address(phLicenseStorage))

fun DRMCreateLicenseStorageSession(hEnv: UInt, hDefaultLibrary: UInt, hClient: UInt, uFlags: UInt, wszIssuanceLicense: CValuesRef<*>?, phLicenseStorage: CValuesRef<*>?): Int = memScoped { DRMCreateLicenseStorageSession(hEnv, hDefaultLibrary, hClient, uFlags, wszIssuanceLicense?.getPointer(this), phLicenseStorage?.getPointer(this)) }

fun DRMAddLicense(hLicenseStorage: UInt, uFlags: UInt, wszLicense: CPointer<*>?): Int = proc(procs, 31, "msdrm.dll", "DRMAddLicense").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hLicenseStorage.toInt(), uFlags.toInt(), address(wszLicense))

fun DRMAddLicense(hLicenseStorage: UInt, uFlags: UInt, wszLicense: CValuesRef<*>?): Int = memScoped { DRMAddLicense(hLicenseStorage, uFlags, wszLicense?.getPointer(this)) }

fun DRMAcquireAdvisories(hLicenseStorage: UInt, wszLicense: CPointer<*>?, wszURL: CPointer<*>?, pvContext: CPointer<*>?): Int = proc(procs, 32, "msdrm.dll", "DRMAcquireAdvisories").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(hLicenseStorage.toInt(), address(wszLicense), address(wszURL), address(pvContext))

fun DRMAcquireAdvisories(hLicenseStorage: UInt, wszLicense: CValuesRef<*>?, wszURL: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { DRMAcquireAdvisories(hLicenseStorage, wszLicense?.getPointer(this), wszURL?.getPointer(this), pvContext?.getPointer(this)) }

fun DRMEnumerateLicense(hSession: UInt, uFlags: UInt, uIndex: UInt, pfSharedFlag: CPointer<*>?, puCertificateDataLen: CPointer<*>?, wszCertificateData: CPointer<*>?): Int = proc(procs, 33, "msdrm.dll", "DRMEnumerateLicense").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(hSession.toInt(), uFlags.toInt(), uIndex.toInt(), address(pfSharedFlag), address(puCertificateDataLen), address(wszCertificateData))

fun DRMEnumerateLicense(hSession: UInt, uFlags: UInt, uIndex: UInt, pfSharedFlag: CValuesRef<*>?, puCertificateDataLen: CValuesRef<*>?, wszCertificateData: CValuesRef<*>?): Int = memScoped { DRMEnumerateLicense(hSession, uFlags, uIndex, pfSharedFlag?.getPointer(this), puCertificateDataLen?.getPointer(this), wszCertificateData?.getPointer(this)) }

fun DRMAcquireLicense(hSession: UInt, uFlags: UInt, wszGroupIdentityCredential: CPointer<*>?, wszRequestedRights: CPointer<*>?, wszCustomData: CPointer<*>?, wszURL: CPointer<*>?, pvContext: CPointer<*>?): Int = proc(procs, 34, "msdrm.dll", "DRMAcquireLicense").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(hSession.toInt(), uFlags.toInt(), address(wszGroupIdentityCredential), address(wszRequestedRights), address(wszCustomData), address(wszURL), address(pvContext))

fun DRMAcquireLicense(hSession: UInt, uFlags: UInt, wszGroupIdentityCredential: CValuesRef<*>?, wszRequestedRights: CValuesRef<*>?, wszCustomData: CValuesRef<*>?, wszURL: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { DRMAcquireLicense(hSession, uFlags, wszGroupIdentityCredential?.getPointer(this), wszRequestedRights?.getPointer(this), wszCustomData?.getPointer(this), wszURL?.getPointer(this), pvContext?.getPointer(this)) }

fun DRMDeleteLicense(hSession: UInt, wszLicenseId: CPointer<*>?): Int = proc(procs, 35, "msdrm.dll", "DRMDeleteLicense").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hSession.toInt(), address(wszLicenseId))

fun DRMDeleteLicense(hSession: UInt, wszLicenseId: CValuesRef<*>?): Int = memScoped { DRMDeleteLicense(hSession, wszLicenseId?.getPointer(this)) }

fun DRMCloseSession(hSession: UInt): Int = proc(procs, 36, "msdrm.dll", "DRMCloseSession").toCPointer<CFunction<(Int) -> Int>>()!!(hSession.toInt())

fun DRMDuplicateSession(hSessionIn: UInt, phSessionOut: CPointer<*>?): Int = proc(procs, 37, "msdrm.dll", "DRMDuplicateSession").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hSessionIn.toInt(), address(phSessionOut))

fun DRMDuplicateSession(hSessionIn: UInt, phSessionOut: CValuesRef<*>?): Int = memScoped { DRMDuplicateSession(hSessionIn, phSessionOut?.getPointer(this)) }

fun DRMGetSecurityProvider(uFlags: UInt, puTypeLen: CPointer<*>?, wszType: CPointer<*>?, puPathLen: CPointer<*>?, wszPath: CPointer<*>?): Int = proc(procs, 38, "msdrm.dll", "DRMGetSecurityProvider").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(uFlags.toInt(), address(puTypeLen), address(wszType), address(puPathLen), address(wszPath))

fun DRMGetSecurityProvider(uFlags: UInt, puTypeLen: CValuesRef<*>?, wszType: CValuesRef<*>?, puPathLen: CValuesRef<*>?, wszPath: CValuesRef<*>?): Int = memScoped { DRMGetSecurityProvider(uFlags, puTypeLen?.getPointer(this), wszType?.getPointer(this), puPathLen?.getPointer(this), wszPath?.getPointer(this)) }

fun DRMEncode(wszAlgID: CPointer<*>?, uDataLen: UInt, pbDecodedData: CPointer<*>?, puEncodedStringLen: CPointer<*>?, wszEncodedString: CPointer<*>?): Int = proc(procs, 39, "msdrm.dll", "DRMEncode").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(wszAlgID), uDataLen.toInt(), address(pbDecodedData), address(puEncodedStringLen), address(wszEncodedString))

fun DRMEncode(wszAlgID: CValuesRef<*>?, uDataLen: UInt, pbDecodedData: CValuesRef<*>?, puEncodedStringLen: CValuesRef<*>?, wszEncodedString: CValuesRef<*>?): Int = memScoped { DRMEncode(wszAlgID?.getPointer(this), uDataLen, pbDecodedData?.getPointer(this), puEncodedStringLen?.getPointer(this), wszEncodedString?.getPointer(this)) }

fun DRMDecode(wszAlgID: CPointer<*>?, wszEncodedString: CPointer<*>?, puDecodedDataLen: CPointer<*>?, pbDecodedData: CPointer<*>?): Int = proc(procs, 40, "msdrm.dll", "DRMDecode").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(wszAlgID), address(wszEncodedString), address(puDecodedDataLen), address(pbDecodedData))

fun DRMDecode(wszAlgID: CValuesRef<*>?, wszEncodedString: CValuesRef<*>?, puDecodedDataLen: CValuesRef<*>?, pbDecodedData: CValuesRef<*>?): Int = memScoped { DRMDecode(wszAlgID?.getPointer(this), wszEncodedString?.getPointer(this), puDecodedDataLen?.getPointer(this), pbDecodedData?.getPointer(this)) }

fun DRMConstructCertificateChain(cCertificates: UInt, rgwszCertificates: CPointer<*>?, pcChain: CPointer<*>?, wszChain: CPointer<*>?): Int = proc(procs, 41, "msdrm.dll", "DRMConstructCertificateChain").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cCertificates.toInt(), address(rgwszCertificates), address(pcChain), address(wszChain))

fun DRMConstructCertificateChain(cCertificates: UInt, rgwszCertificates: CValuesRef<*>?, pcChain: CValuesRef<*>?, wszChain: CValuesRef<*>?): Int = memScoped { DRMConstructCertificateChain(cCertificates, rgwszCertificates?.getPointer(this), pcChain?.getPointer(this), wszChain?.getPointer(this)) }

fun DRMParseUnboundLicense(wszCertificate: CPointer<*>?, phQueryRoot: CPointer<*>?): Int = proc(procs, 42, "msdrm.dll", "DRMParseUnboundLicense").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(wszCertificate), address(phQueryRoot))

fun DRMParseUnboundLicense(wszCertificate: CValuesRef<*>?, phQueryRoot: CValuesRef<*>?): Int = memScoped { DRMParseUnboundLicense(wszCertificate?.getPointer(this), phQueryRoot?.getPointer(this)) }

fun DRMCloseQueryHandle(hQuery: UInt): Int = proc(procs, 43, "msdrm.dll", "DRMCloseQueryHandle").toCPointer<CFunction<(Int) -> Int>>()!!(hQuery.toInt())

fun DRMGetUnboundLicenseObjectCount(hQueryRoot: UInt, wszSubObjectType: CPointer<*>?, pcSubObjects: CPointer<*>?): Int = proc(procs, 44, "msdrm.dll", "DRMGetUnboundLicenseObjectCount").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszSubObjectType), address(pcSubObjects))

fun DRMGetUnboundLicenseObjectCount(hQueryRoot: UInt, wszSubObjectType: CValuesRef<*>?, pcSubObjects: CValuesRef<*>?): Int = memScoped { DRMGetUnboundLicenseObjectCount(hQueryRoot, wszSubObjectType?.getPointer(this), pcSubObjects?.getPointer(this)) }

fun DRMGetUnboundLicenseObject(hQueryRoot: UInt, wszSubObjectType: CPointer<*>?, iIndex: UInt, phSubQuery: CPointer<*>?): Int = proc(procs, 45, "msdrm.dll", "DRMGetUnboundLicenseObject").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszSubObjectType), iIndex.toInt(), address(phSubQuery))

fun DRMGetUnboundLicenseObject(hQueryRoot: UInt, wszSubObjectType: CValuesRef<*>?, iIndex: UInt, phSubQuery: CValuesRef<*>?): Int = memScoped { DRMGetUnboundLicenseObject(hQueryRoot, wszSubObjectType?.getPointer(this), iIndex, phSubQuery?.getPointer(this)) }

fun DRMGetUnboundLicenseAttributeCount(hQueryRoot: UInt, wszAttributeType: CPointer<*>?, pcAttributes: CPointer<*>?): Int = proc(procs, 46, "msdrm.dll", "DRMGetUnboundLicenseAttributeCount").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszAttributeType), address(pcAttributes))

fun DRMGetUnboundLicenseAttributeCount(hQueryRoot: UInt, wszAttributeType: CValuesRef<*>?, pcAttributes: CValuesRef<*>?): Int = memScoped { DRMGetUnboundLicenseAttributeCount(hQueryRoot, wszAttributeType?.getPointer(this), pcAttributes?.getPointer(this)) }

fun DRMGetUnboundLicenseAttribute(hQueryRoot: UInt, wszAttributeType: CPointer<*>?, iWhich: UInt, peEncoding: CPointer<*>?, pcBuffer: CPointer<*>?, pbBuffer: CPointer<*>?): Int = proc(procs, 47, "msdrm.dll", "DRMGetUnboundLicenseAttribute").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(hQueryRoot.toInt(), address(wszAttributeType), iWhich.toInt(), address(peEncoding), address(pcBuffer), address(pbBuffer))

fun DRMGetUnboundLicenseAttribute(hQueryRoot: UInt, wszAttributeType: CValuesRef<*>?, iWhich: UInt, peEncoding: CValuesRef<*>?, pcBuffer: CValuesRef<*>?, pbBuffer: CValuesRef<*>?): Int = memScoped { DRMGetUnboundLicenseAttribute(hQueryRoot, wszAttributeType?.getPointer(this), iWhich, peEncoding?.getPointer(this), pcBuffer?.getPointer(this), pbBuffer?.getPointer(this)) }

fun DRMGetCertificateChainCount(wszChain: CPointer<*>?, pcCertCount: CPointer<*>?): Int = proc(procs, 48, "msdrm.dll", "DRMGetCertificateChainCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(wszChain), address(pcCertCount))

fun DRMGetCertificateChainCount(wszChain: CValuesRef<*>?, pcCertCount: CValuesRef<*>?): Int = memScoped { DRMGetCertificateChainCount(wszChain?.getPointer(this), pcCertCount?.getPointer(this)) }

fun DRMDeconstructCertificateChain(wszChain: CPointer<*>?, iWhich: UInt, pcCert: CPointer<*>?, wszCert: CPointer<*>?): Int = proc(procs, 49, "msdrm.dll", "DRMDeconstructCertificateChain").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(wszChain), iWhich.toInt(), address(pcCert), address(wszCert))

fun DRMDeconstructCertificateChain(wszChain: CValuesRef<*>?, iWhich: UInt, pcCert: CValuesRef<*>?, wszCert: CValuesRef<*>?): Int = memScoped { DRMDeconstructCertificateChain(wszChain?.getPointer(this), iWhich, pcCert?.getPointer(this), wszCert?.getPointer(this)) }

fun DRMVerify(wszData: CPointer<*>?, pcAttestedData: CPointer<*>?, wszAttestedData: CPointer<*>?, peType: CPointer<*>?, pcPrincipal: CPointer<*>?, wszPrincipal: CPointer<*>?, pcManifest: CPointer<*>?, wszManifest: CPointer<*>?): Int = proc(procs, 50, "msdrm.dll", "DRMVerify").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(wszData), address(pcAttestedData), address(wszAttestedData), address(peType), address(pcPrincipal), address(wszPrincipal), address(pcManifest), address(wszManifest))

fun DRMVerify(wszData: CValuesRef<*>?, pcAttestedData: CValuesRef<*>?, wszAttestedData: CValuesRef<*>?, peType: CValuesRef<*>?, pcPrincipal: CValuesRef<*>?, wszPrincipal: CValuesRef<*>?, pcManifest: CValuesRef<*>?, wszManifest: CValuesRef<*>?): Int = memScoped { DRMVerify(wszData?.getPointer(this), pcAttestedData?.getPointer(this), wszAttestedData?.getPointer(this), peType?.getPointer(this), pcPrincipal?.getPointer(this), wszPrincipal?.getPointer(this), pcManifest?.getPointer(this), wszManifest?.getPointer(this)) }

fun DRMCreateUser(wszUserName: CPointer<*>?, wszUserId: CPointer<*>?, wszUserIdType: CPointer<*>?, phUser: CPointer<*>?): Int = proc(procs, 51, "msdrm.dll", "DRMCreateUser").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(wszUserName), address(wszUserId), address(wszUserIdType), address(phUser))

fun DRMCreateUser(wszUserName: CValuesRef<*>?, wszUserId: CValuesRef<*>?, wszUserIdType: CValuesRef<*>?, phUser: CValuesRef<*>?): Int = memScoped { DRMCreateUser(wszUserName?.getPointer(this), wszUserId?.getPointer(this), wszUserIdType?.getPointer(this), phUser?.getPointer(this)) }

fun DRMCreateRight(wszRightName: CPointer<*>?, pstFrom: CPointer<*>?, pstUntil: CPointer<*>?, cExtendedInfo: UInt, pwszExtendedInfoName: CPointer<*>?, pwszExtendedInfoValue: CPointer<*>?, phRight: CPointer<*>?): Int = proc(procs, 52, "msdrm.dll", "DRMCreateRight").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(wszRightName), address(pstFrom), address(pstUntil), cExtendedInfo.toInt(), address(pwszExtendedInfoName), address(pwszExtendedInfoValue), address(phRight))

fun DRMCreateRight(wszRightName: CValuesRef<*>?, pstFrom: CValuesRef<*>?, pstUntil: CValuesRef<*>?, cExtendedInfo: UInt, pwszExtendedInfoName: CValuesRef<*>?, pwszExtendedInfoValue: CValuesRef<*>?, phRight: CValuesRef<*>?): Int = memScoped { DRMCreateRight(wszRightName?.getPointer(this), pstFrom?.getPointer(this), pstUntil?.getPointer(this), cExtendedInfo, pwszExtendedInfoName?.getPointer(this), pwszExtendedInfoValue?.getPointer(this), phRight?.getPointer(this)) }

fun DRMCreateIssuanceLicense(pstTimeFrom: CPointer<*>?, pstTimeUntil: CPointer<*>?, wszReferralInfoName: CPointer<*>?, wszReferralInfoURL: CPointer<*>?, hOwner: UInt, wszIssuanceLicense: CPointer<*>?, hBoundLicense: UInt, phIssuanceLicense: CPointer<*>?): Int = proc(procs, 53, "msdrm.dll", "DRMCreateIssuanceLicense").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pstTimeFrom), address(pstTimeUntil), address(wszReferralInfoName), address(wszReferralInfoURL), hOwner.toInt(), address(wszIssuanceLicense), hBoundLicense.toInt(), address(phIssuanceLicense))

fun DRMCreateIssuanceLicense(pstTimeFrom: CValuesRef<*>?, pstTimeUntil: CValuesRef<*>?, wszReferralInfoName: CValuesRef<*>?, wszReferralInfoURL: CValuesRef<*>?, hOwner: UInt, wszIssuanceLicense: CValuesRef<*>?, hBoundLicense: UInt, phIssuanceLicense: CValuesRef<*>?): Int = memScoped { DRMCreateIssuanceLicense(pstTimeFrom?.getPointer(this), pstTimeUntil?.getPointer(this), wszReferralInfoName?.getPointer(this), wszReferralInfoURL?.getPointer(this), hOwner, wszIssuanceLicense?.getPointer(this), hBoundLicense, phIssuanceLicense?.getPointer(this)) }

fun DRMAddRightWithUser(hIssuanceLicense: UInt, hRight: UInt, hUser: UInt): Int = proc(procs, 54, "msdrm.dll", "DRMAddRightWithUser").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hIssuanceLicense.toInt(), hRight.toInt(), hUser.toInt())

fun DRMClearAllRights(hIssuanceLicense: UInt): Int = proc(procs, 55, "msdrm.dll", "DRMClearAllRights").toCPointer<CFunction<(Int) -> Int>>()!!(hIssuanceLicense.toInt())

fun DRMSetMetaData(hIssuanceLicense: UInt, wszContentId: CPointer<*>?, wszContentIdType: CPointer<*>?, wszSKUId: CPointer<*>?, wszSKUIdType: CPointer<*>?, wszContentType: CPointer<*>?, wszContentName: CPointer<*>?): Int = proc(procs, 56, "msdrm.dll", "DRMSetMetaData").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(wszContentId), address(wszContentIdType), address(wszSKUId), address(wszSKUIdType), address(wszContentType), address(wszContentName))

fun DRMSetMetaData(hIssuanceLicense: UInt, wszContentId: CValuesRef<*>?, wszContentIdType: CValuesRef<*>?, wszSKUId: CValuesRef<*>?, wszSKUIdType: CValuesRef<*>?, wszContentType: CValuesRef<*>?, wszContentName: CValuesRef<*>?): Int = memScoped { DRMSetMetaData(hIssuanceLicense, wszContentId?.getPointer(this), wszContentIdType?.getPointer(this), wszSKUId?.getPointer(this), wszSKUIdType?.getPointer(this), wszContentType?.getPointer(this), wszContentName?.getPointer(this)) }

fun DRMSetUsagePolicy(hIssuanceLicense: UInt, eUsagePolicyType: Int, fDelete: Int, fExclusion: Int, wszName: CPointer<*>?, wszMinVersion: CPointer<*>?, wszMaxVersion: CPointer<*>?, wszPublicKey: CPointer<*>?, wszDigestAlgorithm: CPointer<*>?, pbDigest: CPointer<*>?, cbDigest: UInt): Int = proc(procs, 57, "msdrm.dll", "DRMSetUsagePolicy").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(hIssuanceLicense.toInt(), eUsagePolicyType, fDelete, fExclusion, address(wszName), address(wszMinVersion), address(wszMaxVersion), address(wszPublicKey), address(wszDigestAlgorithm), address(pbDigest), cbDigest.toInt())

fun DRMSetUsagePolicy(hIssuanceLicense: UInt, eUsagePolicyType: Int, fDelete: Int, fExclusion: Int, wszName: CValuesRef<*>?, wszMinVersion: CValuesRef<*>?, wszMaxVersion: CValuesRef<*>?, wszPublicKey: CValuesRef<*>?, wszDigestAlgorithm: CValuesRef<*>?, pbDigest: CValuesRef<*>?, cbDigest: UInt): Int = memScoped { DRMSetUsagePolicy(hIssuanceLicense, eUsagePolicyType, fDelete, fExclusion, wszName?.getPointer(this), wszMinVersion?.getPointer(this), wszMaxVersion?.getPointer(this), wszPublicKey?.getPointer(this), wszDigestAlgorithm?.getPointer(this), pbDigest?.getPointer(this), cbDigest) }

fun DRMSetRevocationPoint(hIssuanceLicense: UInt, fDelete: Int, wszId: CPointer<*>?, wszIdType: CPointer<*>?, wszURL: CPointer<*>?, pstFrequency: CPointer<*>?, wszName: CPointer<*>?, wszPublicKey: CPointer<*>?): Int = proc(procs, 58, "msdrm.dll", "DRMSetRevocationPoint").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), fDelete, address(wszId), address(wszIdType), address(wszURL), address(pstFrequency), address(wszName), address(wszPublicKey))

fun DRMSetRevocationPoint(hIssuanceLicense: UInt, fDelete: Int, wszId: CValuesRef<*>?, wszIdType: CValuesRef<*>?, wszURL: CValuesRef<*>?, pstFrequency: CValuesRef<*>?, wszName: CValuesRef<*>?, wszPublicKey: CValuesRef<*>?): Int = memScoped { DRMSetRevocationPoint(hIssuanceLicense, fDelete, wszId?.getPointer(this), wszIdType?.getPointer(this), wszURL?.getPointer(this), pstFrequency?.getPointer(this), wszName?.getPointer(this), wszPublicKey?.getPointer(this)) }

fun DRMSetApplicationSpecificData(hIssuanceLicense: UInt, fDelete: Int, wszName: CPointer<*>?, wszValue: CPointer<*>?): Int = proc(procs, 59, "msdrm.dll", "DRMSetApplicationSpecificData").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), fDelete, address(wszName), address(wszValue))

fun DRMSetApplicationSpecificData(hIssuanceLicense: UInt, fDelete: Int, wszName: CValuesRef<*>?, wszValue: CValuesRef<*>?): Int = memScoped { DRMSetApplicationSpecificData(hIssuanceLicense, fDelete, wszName?.getPointer(this), wszValue?.getPointer(this)) }

fun DRMSetNameAndDescription(hIssuanceLicense: UInt, fDelete: Int, lcid: UInt, wszName: CPointer<*>?, wszDescription: CPointer<*>?): Int = proc(procs, 60, "msdrm.dll", "DRMSetNameAndDescription").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), fDelete, lcid.toInt(), address(wszName), address(wszDescription))

fun DRMSetNameAndDescription(hIssuanceLicense: UInt, fDelete: Int, lcid: UInt, wszName: CValuesRef<*>?, wszDescription: CValuesRef<*>?): Int = memScoped { DRMSetNameAndDescription(hIssuanceLicense, fDelete, lcid, wszName?.getPointer(this), wszDescription?.getPointer(this)) }

fun DRMSetIntervalTime(hIssuanceLicense: UInt, cDays: UInt): Int = proc(procs, 61, "msdrm.dll", "DRMSetIntervalTime").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hIssuanceLicense.toInt(), cDays.toInt())

fun DRMGetIssuanceLicenseTemplate(hIssuanceLicense: UInt, puIssuanceLicenseTemplateLength: CPointer<*>?, wszIssuanceLicenseTemplate: CPointer<*>?): Int = proc(procs, 62, "msdrm.dll", "DRMGetIssuanceLicenseTemplate").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(puIssuanceLicenseTemplateLength), address(wszIssuanceLicenseTemplate))

fun DRMGetIssuanceLicenseTemplate(hIssuanceLicense: UInt, puIssuanceLicenseTemplateLength: CValuesRef<*>?, wszIssuanceLicenseTemplate: CValuesRef<*>?): Int = memScoped { DRMGetIssuanceLicenseTemplate(hIssuanceLicense, puIssuanceLicenseTemplateLength?.getPointer(this), wszIssuanceLicenseTemplate?.getPointer(this)) }

fun DRMGetSignedIssuanceLicense(hEnv: UInt, hIssuanceLicense: UInt, uFlags: UInt, pbSymKey: CPointer<*>?, cbSymKey: UInt, wszSymKeyType: CPointer<*>?, wszClientLicensorCertificate: CPointer<*>?, pfnCallback: CPointer<*>?, wszURL: CPointer<*>?, pvContext: CPointer<*>?): Int = proc(procs, 63, "msdrm.dll", "DRMGetSignedIssuanceLicense").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(hEnv.toInt(), hIssuanceLicense.toInt(), uFlags.toInt(), address(pbSymKey), cbSymKey.toInt(), address(wszSymKeyType), address(wszClientLicensorCertificate), address(pfnCallback), address(wszURL), address(pvContext))

fun DRMGetSignedIssuanceLicense(hEnv: UInt, hIssuanceLicense: UInt, uFlags: UInt, pbSymKey: CValuesRef<*>?, cbSymKey: UInt, wszSymKeyType: CValuesRef<*>?, wszClientLicensorCertificate: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, wszURL: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { DRMGetSignedIssuanceLicense(hEnv, hIssuanceLicense, uFlags, pbSymKey?.getPointer(this), cbSymKey, wszSymKeyType?.getPointer(this), wszClientLicensorCertificate?.getPointer(this), pfnCallback?.getPointer(this), wszURL?.getPointer(this), pvContext?.getPointer(this)) }

fun DRMGetSignedIssuanceLicenseEx(hEnv: UInt, hIssuanceLicense: UInt, uFlags: UInt, pbSymKey: CPointer<*>?, cbSymKey: UInt, wszSymKeyType: CPointer<*>?, pvReserved: CPointer<*>?, hEnablingPrincipal: UInt, hBoundLicenseCLC: UInt, pfnCallback: CPointer<*>?, pvContext: CPointer<*>?): Int = proc(procs, 64, "msdrm.dll", "DRMGetSignedIssuanceLicenseEx").toCPointer<CFunction<(Int, Int, Int, Long, Int, Long, Long, Int, Int, Long, Long) -> Int>>()!!(hEnv.toInt(), hIssuanceLicense.toInt(), uFlags.toInt(), address(pbSymKey), cbSymKey.toInt(), address(wszSymKeyType), address(pvReserved), hEnablingPrincipal.toInt(), hBoundLicenseCLC.toInt(), address(pfnCallback), address(pvContext))

fun DRMGetSignedIssuanceLicenseEx(hEnv: UInt, hIssuanceLicense: UInt, uFlags: UInt, pbSymKey: CValuesRef<*>?, cbSymKey: UInt, wszSymKeyType: CValuesRef<*>?, pvReserved: CValuesRef<*>?, hEnablingPrincipal: UInt, hBoundLicenseCLC: UInt, pfnCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { DRMGetSignedIssuanceLicenseEx(hEnv, hIssuanceLicense, uFlags, pbSymKey?.getPointer(this), cbSymKey, wszSymKeyType?.getPointer(this), pvReserved?.getPointer(this), hEnablingPrincipal, hBoundLicenseCLC, pfnCallback?.getPointer(this), pvContext?.getPointer(this)) }

fun DRMClosePubHandle(hPub: UInt): Int = proc(procs, 65, "msdrm.dll", "DRMClosePubHandle").toCPointer<CFunction<(Int) -> Int>>()!!(hPub.toInt())

fun DRMDuplicatePubHandle(hPubIn: UInt, phPubOut: CPointer<*>?): Int = proc(procs, 66, "msdrm.dll", "DRMDuplicatePubHandle").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hPubIn.toInt(), address(phPubOut))

fun DRMDuplicatePubHandle(hPubIn: UInt, phPubOut: CValuesRef<*>?): Int = memScoped { DRMDuplicatePubHandle(hPubIn, phPubOut?.getPointer(this)) }

fun DRMGetUserInfo(hUser: UInt, puUserNameLength: CPointer<*>?, wszUserName: CPointer<*>?, puUserIdLength: CPointer<*>?, wszUserId: CPointer<*>?, puUserIdTypeLength: CPointer<*>?, wszUserIdType: CPointer<*>?): Int = proc(procs, 67, "msdrm.dll", "DRMGetUserInfo").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hUser.toInt(), address(puUserNameLength), address(wszUserName), address(puUserIdLength), address(wszUserId), address(puUserIdTypeLength), address(wszUserIdType))

fun DRMGetUserInfo(hUser: UInt, puUserNameLength: CValuesRef<*>?, wszUserName: CValuesRef<*>?, puUserIdLength: CValuesRef<*>?, wszUserId: CValuesRef<*>?, puUserIdTypeLength: CValuesRef<*>?, wszUserIdType: CValuesRef<*>?): Int = memScoped { DRMGetUserInfo(hUser, puUserNameLength?.getPointer(this), wszUserName?.getPointer(this), puUserIdLength?.getPointer(this), wszUserId?.getPointer(this), puUserIdTypeLength?.getPointer(this), wszUserIdType?.getPointer(this)) }

fun DRMGetRightInfo(hRight: UInt, puRightNameLength: CPointer<*>?, wszRightName: CPointer<*>?, pstFrom: CPointer<*>?, pstUntil: CPointer<*>?): Int = proc(procs, 68, "msdrm.dll", "DRMGetRightInfo").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(hRight.toInt(), address(puRightNameLength), address(wszRightName), address(pstFrom), address(pstUntil))

fun DRMGetRightInfo(hRight: UInt, puRightNameLength: CValuesRef<*>?, wszRightName: CValuesRef<*>?, pstFrom: CValuesRef<*>?, pstUntil: CValuesRef<*>?): Int = memScoped { DRMGetRightInfo(hRight, puRightNameLength?.getPointer(this), wszRightName?.getPointer(this), pstFrom?.getPointer(this), pstUntil?.getPointer(this)) }

fun DRMGetRightExtendedInfo(hRight: UInt, uIndex: UInt, puExtendedInfoNameLength: CPointer<*>?, wszExtendedInfoName: CPointer<*>?, puExtendedInfoValueLength: CPointer<*>?, wszExtendedInfoValue: CPointer<*>?): Int = proc(procs, 69, "msdrm.dll", "DRMGetRightExtendedInfo").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long) -> Int>>()!!(hRight.toInt(), uIndex.toInt(), address(puExtendedInfoNameLength), address(wszExtendedInfoName), address(puExtendedInfoValueLength), address(wszExtendedInfoValue))

fun DRMGetRightExtendedInfo(hRight: UInt, uIndex: UInt, puExtendedInfoNameLength: CValuesRef<*>?, wszExtendedInfoName: CValuesRef<*>?, puExtendedInfoValueLength: CValuesRef<*>?, wszExtendedInfoValue: CValuesRef<*>?): Int = memScoped { DRMGetRightExtendedInfo(hRight, uIndex, puExtendedInfoNameLength?.getPointer(this), wszExtendedInfoName?.getPointer(this), puExtendedInfoValueLength?.getPointer(this), wszExtendedInfoValue?.getPointer(this)) }

fun DRMGetUsers(hIssuanceLicense: UInt, uIndex: UInt, phUser: CPointer<*>?): Int = proc(procs, 70, "msdrm.dll", "DRMGetUsers").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(hIssuanceLicense.toInt(), uIndex.toInt(), address(phUser))

fun DRMGetUsers(hIssuanceLicense: UInt, uIndex: UInt, phUser: CValuesRef<*>?): Int = memScoped { DRMGetUsers(hIssuanceLicense, uIndex, phUser?.getPointer(this)) }

fun DRMGetUserRights(hIssuanceLicense: UInt, hUser: UInt, uIndex: UInt, phRight: CPointer<*>?): Int = proc(procs, 71, "msdrm.dll", "DRMGetUserRights").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(hIssuanceLicense.toInt(), hUser.toInt(), uIndex.toInt(), address(phRight))

fun DRMGetUserRights(hIssuanceLicense: UInt, hUser: UInt, uIndex: UInt, phRight: CValuesRef<*>?): Int = memScoped { DRMGetUserRights(hIssuanceLicense, hUser, uIndex, phRight?.getPointer(this)) }

fun DRMGetMetaData(hIssuanceLicense: UInt, puContentIdLength: CPointer<*>?, wszContentId: CPointer<*>?, puContentIdTypeLength: CPointer<*>?, wszContentIdType: CPointer<*>?, puSKUIdLength: CPointer<*>?, wszSKUId: CPointer<*>?, puSKUIdTypeLength: CPointer<*>?, wszSKUIdType: CPointer<*>?, puContentTypeLength: CPointer<*>?, wszContentType: CPointer<*>?, puContentNameLength: CPointer<*>?, wszContentName: CPointer<*>?): Int = proc(procs, 72, "msdrm.dll", "DRMGetMetaData").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(puContentIdLength), address(wszContentId), address(puContentIdTypeLength), address(wszContentIdType), address(puSKUIdLength), address(wszSKUId), address(puSKUIdTypeLength), address(wszSKUIdType), address(puContentTypeLength), address(wszContentType), address(puContentNameLength), address(wszContentName))

fun DRMGetMetaData(hIssuanceLicense: UInt, puContentIdLength: CValuesRef<*>?, wszContentId: CValuesRef<*>?, puContentIdTypeLength: CValuesRef<*>?, wszContentIdType: CValuesRef<*>?, puSKUIdLength: CValuesRef<*>?, wszSKUId: CValuesRef<*>?, puSKUIdTypeLength: CValuesRef<*>?, wszSKUIdType: CValuesRef<*>?, puContentTypeLength: CValuesRef<*>?, wszContentType: CValuesRef<*>?, puContentNameLength: CValuesRef<*>?, wszContentName: CValuesRef<*>?): Int = memScoped { DRMGetMetaData(hIssuanceLicense, puContentIdLength?.getPointer(this), wszContentId?.getPointer(this), puContentIdTypeLength?.getPointer(this), wszContentIdType?.getPointer(this), puSKUIdLength?.getPointer(this), wszSKUId?.getPointer(this), puSKUIdTypeLength?.getPointer(this), wszSKUIdType?.getPointer(this), puContentTypeLength?.getPointer(this), wszContentType?.getPointer(this), puContentNameLength?.getPointer(this), wszContentName?.getPointer(this)) }

fun DRMGetApplicationSpecificData(hIssuanceLicense: UInt, uIndex: UInt, puNameLength: CPointer<*>?, wszName: CPointer<*>?, puValueLength: CPointer<*>?, wszValue: CPointer<*>?): Int = proc(procs, 73, "msdrm.dll", "DRMGetApplicationSpecificData").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), uIndex.toInt(), address(puNameLength), address(wszName), address(puValueLength), address(wszValue))

fun DRMGetApplicationSpecificData(hIssuanceLicense: UInt, uIndex: UInt, puNameLength: CValuesRef<*>?, wszName: CValuesRef<*>?, puValueLength: CValuesRef<*>?, wszValue: CValuesRef<*>?): Int = memScoped { DRMGetApplicationSpecificData(hIssuanceLicense, uIndex, puNameLength?.getPointer(this), wszName?.getPointer(this), puValueLength?.getPointer(this), wszValue?.getPointer(this)) }

fun DRMGetIssuanceLicenseInfo(hIssuanceLicense: UInt, pstTimeFrom: CPointer<*>?, pstTimeUntil: CPointer<*>?, uFlags: UInt, puDistributionPointNameLength: CPointer<*>?, wszDistributionPointName: CPointer<*>?, puDistributionPointURLLength: CPointer<*>?, wszDistributionPointURL: CPointer<*>?, phOwner: CPointer<*>?, pfOfficial: CPointer<*>?): Int = proc(procs, 74, "msdrm.dll", "DRMGetIssuanceLicenseInfo").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(pstTimeFrom), address(pstTimeUntil), uFlags.toInt(), address(puDistributionPointNameLength), address(wszDistributionPointName), address(puDistributionPointURLLength), address(wszDistributionPointURL), address(phOwner), address(pfOfficial))

fun DRMGetIssuanceLicenseInfo(hIssuanceLicense: UInt, pstTimeFrom: CValuesRef<*>?, pstTimeUntil: CValuesRef<*>?, uFlags: UInt, puDistributionPointNameLength: CValuesRef<*>?, wszDistributionPointName: CValuesRef<*>?, puDistributionPointURLLength: CValuesRef<*>?, wszDistributionPointURL: CValuesRef<*>?, phOwner: CValuesRef<*>?, pfOfficial: CValuesRef<*>?): Int = memScoped { DRMGetIssuanceLicenseInfo(hIssuanceLicense, pstTimeFrom?.getPointer(this), pstTimeUntil?.getPointer(this), uFlags, puDistributionPointNameLength?.getPointer(this), wszDistributionPointName?.getPointer(this), puDistributionPointURLLength?.getPointer(this), wszDistributionPointURL?.getPointer(this), phOwner?.getPointer(this), pfOfficial?.getPointer(this)) }

fun DRMGetRevocationPoint(hIssuanceLicense: UInt, puIdLength: CPointer<*>?, wszId: CPointer<*>?, puIdTypeLength: CPointer<*>?, wszIdType: CPointer<*>?, puURLLength: CPointer<*>?, wszRL: CPointer<*>?, pstFrequency: CPointer<*>?, puNameLength: CPointer<*>?, wszName: CPointer<*>?, puPublicKeyLength: CPointer<*>?, wszPublicKey: CPointer<*>?): Int = proc(procs, 75, "msdrm.dll", "DRMGetRevocationPoint").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(puIdLength), address(wszId), address(puIdTypeLength), address(wszIdType), address(puURLLength), address(wszRL), address(pstFrequency), address(puNameLength), address(wszName), address(puPublicKeyLength), address(wszPublicKey))

fun DRMGetRevocationPoint(hIssuanceLicense: UInt, puIdLength: CValuesRef<*>?, wszId: CValuesRef<*>?, puIdTypeLength: CValuesRef<*>?, wszIdType: CValuesRef<*>?, puURLLength: CValuesRef<*>?, wszRL: CValuesRef<*>?, pstFrequency: CValuesRef<*>?, puNameLength: CValuesRef<*>?, wszName: CValuesRef<*>?, puPublicKeyLength: CValuesRef<*>?, wszPublicKey: CValuesRef<*>?): Int = memScoped { DRMGetRevocationPoint(hIssuanceLicense, puIdLength?.getPointer(this), wszId?.getPointer(this), puIdTypeLength?.getPointer(this), wszIdType?.getPointer(this), puURLLength?.getPointer(this), wszRL?.getPointer(this), pstFrequency?.getPointer(this), puNameLength?.getPointer(this), wszName?.getPointer(this), puPublicKeyLength?.getPointer(this), wszPublicKey?.getPointer(this)) }

fun DRMGetUsagePolicy(hIssuanceLicense: UInt, uIndex: UInt, peUsagePolicyType: CPointer<*>?, pfExclusion: CPointer<*>?, puNameLength: CPointer<*>?, wszName: CPointer<*>?, puMinVersionLength: CPointer<*>?, wszMinVersion: CPointer<*>?, puMaxVersionLength: CPointer<*>?, wszMaxVersion: CPointer<*>?, puPublicKeyLength: CPointer<*>?, wszPublicKey: CPointer<*>?, puDigestAlgorithmLength: CPointer<*>?, wszDigestAlgorithm: CPointer<*>?, pcbDigest: CPointer<*>?, pbDigest: CPointer<*>?): Int = proc(procs, 76, "msdrm.dll", "DRMGetUsagePolicy").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), uIndex.toInt(), address(peUsagePolicyType), address(pfExclusion), address(puNameLength), address(wszName), address(puMinVersionLength), address(wszMinVersion), address(puMaxVersionLength), address(wszMaxVersion), address(puPublicKeyLength), address(wszPublicKey), address(puDigestAlgorithmLength), address(wszDigestAlgorithm), address(pcbDigest), address(pbDigest))

fun DRMGetUsagePolicy(hIssuanceLicense: UInt, uIndex: UInt, peUsagePolicyType: CValuesRef<*>?, pfExclusion: CValuesRef<*>?, puNameLength: CValuesRef<*>?, wszName: CValuesRef<*>?, puMinVersionLength: CValuesRef<*>?, wszMinVersion: CValuesRef<*>?, puMaxVersionLength: CValuesRef<*>?, wszMaxVersion: CValuesRef<*>?, puPublicKeyLength: CValuesRef<*>?, wszPublicKey: CValuesRef<*>?, puDigestAlgorithmLength: CValuesRef<*>?, wszDigestAlgorithm: CValuesRef<*>?, pcbDigest: CValuesRef<*>?, pbDigest: CValuesRef<*>?): Int = memScoped { DRMGetUsagePolicy(hIssuanceLicense, uIndex, peUsagePolicyType?.getPointer(this), pfExclusion?.getPointer(this), puNameLength?.getPointer(this), wszName?.getPointer(this), puMinVersionLength?.getPointer(this), wszMinVersion?.getPointer(this), puMaxVersionLength?.getPointer(this), wszMaxVersion?.getPointer(this), puPublicKeyLength?.getPointer(this), wszPublicKey?.getPointer(this), puDigestAlgorithmLength?.getPointer(this), wszDigestAlgorithm?.getPointer(this), pcbDigest?.getPointer(this), pbDigest?.getPointer(this)) }

fun DRMGetNameAndDescription(hIssuanceLicense: UInt, uIndex: UInt, pulcid: CPointer<*>?, puNameLength: CPointer<*>?, wszName: CPointer<*>?, puDescriptionLength: CPointer<*>?, wszDescription: CPointer<*>?): Int = proc(procs, 77, "msdrm.dll", "DRMGetNameAndDescription").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), uIndex.toInt(), address(pulcid), address(puNameLength), address(wszName), address(puDescriptionLength), address(wszDescription))

fun DRMGetNameAndDescription(hIssuanceLicense: UInt, uIndex: UInt, pulcid: CValuesRef<*>?, puNameLength: CValuesRef<*>?, wszName: CValuesRef<*>?, puDescriptionLength: CValuesRef<*>?, wszDescription: CValuesRef<*>?): Int = memScoped { DRMGetNameAndDescription(hIssuanceLicense, uIndex, pulcid?.getPointer(this), puNameLength?.getPointer(this), wszName?.getPointer(this), puDescriptionLength?.getPointer(this), wszDescription?.getPointer(this)) }

fun DRMGetOwnerLicense(hIssuanceLicense: UInt, puOwnerLicenseLength: CPointer<*>?, wszOwnerLicense: CPointer<*>?): Int = proc(procs, 78, "msdrm.dll", "DRMGetOwnerLicense").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(puOwnerLicenseLength), address(wszOwnerLicense))

fun DRMGetOwnerLicense(hIssuanceLicense: UInt, puOwnerLicenseLength: CValuesRef<*>?, wszOwnerLicense: CValuesRef<*>?): Int = memScoped { DRMGetOwnerLicense(hIssuanceLicense, puOwnerLicenseLength?.getPointer(this), wszOwnerLicense?.getPointer(this)) }

fun DRMGetIntervalTime(hIssuanceLicense: UInt, pcDays: CPointer<*>?): Int = proc(procs, 79, "msdrm.dll", "DRMGetIntervalTime").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hIssuanceLicense.toInt(), address(pcDays))

fun DRMGetIntervalTime(hIssuanceLicense: UInt, pcDays: CValuesRef<*>?): Int = memScoped { DRMGetIntervalTime(hIssuanceLicense, pcDays?.getPointer(this)) }

fun DRMRepair(): Int = proc(procs, 80, "msdrm.dll", "DRMRepair").toCPointer<CFunction<() -> Int>>()!!()

fun DRMRegisterProtectedWindow(hEnv: UInt, hwnd: CPointer<*>?): Int = proc(procs, 81, "msdrm.dll", "DRMRegisterProtectedWindow").toCPointer<CFunction<(Int, Long) -> Int>>()!!(hEnv.toInt(), address(hwnd))

fun DRMRegisterProtectedWindow(hEnv: UInt, hwnd: CValuesRef<*>?): Int = memScoped { DRMRegisterProtectedWindow(hEnv, hwnd?.getPointer(this)) }

fun DRMIsWindowProtected(hwnd: CPointer<*>?, pfProtected: CPointer<*>?): Int = proc(procs, 82, "msdrm.dll", "DRMIsWindowProtected").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pfProtected))

fun DRMIsWindowProtected(hwnd: CValuesRef<*>?, pfProtected: CValuesRef<*>?): Int = memScoped { DRMIsWindowProtected(hwnd?.getPointer(this), pfProtected?.getPointer(this)) }

fun DRMAcquireIssuanceLicenseTemplate(hClient: UInt, uFlags: UInt, pvReserved: CPointer<*>?, cTemplates: UInt, pwszTemplateIds: CPointer<*>?, wszUrl: CPointer<*>?, pvContext: CPointer<*>?): Int = proc(procs, 83, "msdrm.dll", "DRMAcquireIssuanceLicenseTemplate").toCPointer<CFunction<(Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(hClient.toInt(), uFlags.toInt(), address(pvReserved), cTemplates.toInt(), address(pwszTemplateIds), address(wszUrl), address(pvContext))

fun DRMAcquireIssuanceLicenseTemplate(hClient: UInt, uFlags: UInt, pvReserved: CValuesRef<*>?, cTemplates: UInt, pwszTemplateIds: CValuesRef<*>?, wszUrl: CValuesRef<*>?, pvContext: CValuesRef<*>?): Int = memScoped { DRMAcquireIssuanceLicenseTemplate(hClient, uFlags, pvReserved?.getPointer(this), cTemplates, pwszTemplateIds?.getPointer(this), wszUrl?.getPointer(this), pvContext?.getPointer(this)) }

typealias DRMATTESTTYPE = Int

const val DRMATTESTTYPE_FULLENVIRONMENT: Int = 0

const val DRMATTESTTYPE_HASHONLY: Int = 1

class DRMBOUNDLICENSEPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hEnablingPrincipal: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hSecureStore: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wszRightsRequested: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wszRightsGroup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val idResource: DRMID get() = memberAt(32L)
    var cAuthenticatorCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var rghAuthenticators: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var wszDefaultEnablingPrincipalCredentials: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

typealias DRMENCODINGTYPE = Int

const val DRMENCODINGTYPE_BASE64: Int = 0

const val DRMENCODINGTYPE_STRING: Int = 1

const val DRMENCODINGTYPE_LONG: Int = 2

const val DRMENCODINGTYPE_TIME: Int = 3

const val DRMENCODINGTYPE_UINT: Int = 4

const val DRMENCODINGTYPE_RAW: Int = 5

typealias DRMGLOBALOPTIONS = Int

const val DRMGLOBALOPTIONS_USE_WINHTTP: Int = 0

const val DRMGLOBALOPTIONS_USE_SERVERSECURITYPROCESSOR: Int = 1

class DRMID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszIDType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias DRMSECURITYPROVIDERTYPE = Int

const val DRMSECURITYPROVIDERTYPE_SOFTWARESECREP: Int = 0

typealias DRMSPECTYPE = Int

const val DRMSPECTYPE_UNKNOWN: Int = 0

const val DRMSPECTYPE_FILENAME: Int = 1

typealias DRMTIMETYPE = Int

const val DRMTIMETYPE_SYSTEMUTC: Int = 0

const val DRMTIMETYPE_SYSTEMLOCAL: Int = 1

class DRM_ACTSERV_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszPubKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DRM_CLIENT_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1556, 4)

    var uStructVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val dwVersion: CPointer<UIntVar> get() = arrayMemberAt(4L)
    val wszHierarchy: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val wszProductId: CPointer<UShortVar> get() = arrayMemberAt(532L)
    val wszProductDescription: CPointer<UShortVar> get() = arrayMemberAt(1044L)
}

typealias DRM_DISTRIBUTION_POINT_INFO = Int

const val DRM_DISTRIBUTION_POINT_LICENSE_ACQUISITION: Int = 0

const val DRM_DISTRIBUTION_POINT_PUBLISHING: Int = 1

const val DRM_DISTRIBUTION_POINT_REFERRAL_INFO: Int = 2

class DRM_LICENSE_ACQ_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var uVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wszLocalFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pbPostData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwPostDataSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias DRM_STATUS_MSG = Int

const val DRM_MSG_ACTIVATE_MACHINE: Int = 0

const val DRM_MSG_ACTIVATE_GROUPIDENTITY: Int = 1

const val DRM_MSG_ACQUIRE_LICENSE: Int = 2

const val DRM_MSG_ACQUIRE_ADVISORY: Int = 3

const val DRM_MSG_SIGN_ISSUANCE_LICENSE: Int = 4

const val DRM_MSG_ACQUIRE_CLIENTLICENSOR: Int = 5

const val DRM_MSG_ACQUIRE_ISSUANCE_LICENSE_TEMPLATE: Int = 6

typealias DRM_USAGEPOLICY_TYPE = Int

const val DRM_USAGEPOLICY_TYPE_BYNAME: Int = 0

const val DRM_USAGEPOLICY_TYPE_BYPUBLICKEY: Int = 1

const val DRM_USAGEPOLICY_TYPE_BYDIGEST: Int = 2

const val DRM_USAGEPOLICY_TYPE_OSEXCLUSION: Int = 3

