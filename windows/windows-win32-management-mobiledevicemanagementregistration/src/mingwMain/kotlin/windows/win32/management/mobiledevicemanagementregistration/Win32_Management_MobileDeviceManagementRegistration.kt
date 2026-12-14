@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.management.mobiledevicemanagementregistration

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(18)

const val MENROLL_E_DEVICE_MESSAGE_FORMAT_ERROR: Int = -2145910783

const val MENROLL_E_DEVICE_AUTHENTICATION_ERROR: Int = -2145910782

const val MENROLL_E_DEVICE_AUTHORIZATION_ERROR: Int = -2145910781

const val MENROLL_E_DEVICE_CERTIFICATEREQUEST_ERROR: Int = -2145910780

const val MENROLL_E_DEVICE_CONFIGMGRSERVER_ERROR: Int = -2145910779

const val MENROLL_E_DEVICE_INTERNALSERVICE_ERROR: Int = -2145910778

const val MENROLL_E_DEVICE_INVALIDSECURITY_ERROR: Int = -2145910777

const val MENROLL_E_DEVICE_UNKNOWN_ERROR: Int = -2145910776

const val MENROLL_E_ENROLLMENT_IN_PROGRESS: Int = -2145910775

const val MENROLL_E_DEVICE_ALREADY_ENROLLED: Int = -2145910774

const val MENROLL_E_DISCOVERY_SEC_CERT_DATE_INVALID: Int = -2145910771

const val MENROLL_E_PASSWORD_NEEDED: Int = -2145910770

const val MENROLL_E_WAB_ERROR: Int = -2145910769

const val MENROLL_E_CONNECTIVITY: Int = -2145910768

const val MENROLL_E_INVALIDSSLCERT: Int = -2145910766

const val MENROLL_E_DEVICECAPREACHED: Int = -2145910765

const val MENROLL_E_DEVICENOTSUPPORTED: Int = -2145910764

const val MENROLL_E_NOT_SUPPORTED: Int = -2145910763

const val MENROLL_E_NOTELIGIBLETORENEW: Int = -2145910762

const val MENROLL_E_INMAINTENANCE: Int = -2145910761

const val MENROLL_E_USER_LICENSE: Int = -2145910760

const val MENROLL_E_ENROLLMENTDATAINVALID: Int = -2145910759

const val MENROLL_E_INSECUREREDIRECT: Int = -2145910758

const val MENROLL_E_PLATFORM_WRONG_STATE: Int = -2145910757

const val MENROLL_E_PLATFORM_LICENSE_ERROR: Int = -2145910756

const val MENROLL_E_PLATFORM_UNKNOWN_ERROR: Int = -2145910755

const val MENROLL_E_PROV_CSP_CERTSTORE: Int = -2145910754

const val MENROLL_E_PROV_CSP_W7: Int = -2145910753

const val MENROLL_E_PROV_CSP_DMCLIENT: Int = -2145910752

const val MENROLL_E_PROV_CSP_PFW: Int = -2145910751

const val MENROLL_E_PROV_CSP_MISC: Int = -2145910750

const val MENROLL_E_PROV_UNKNOWN: Int = -2145910749

const val MENROLL_E_PROV_SSLCERTNOTFOUND: Int = -2145910748

const val MENROLL_E_PROV_CSP_APPMGMT: Int = -2145910747

const val MENROLL_E_DEVICE_MANAGEMENT_BLOCKED: Int = -2145910746

const val MENROLL_E_CERTPOLICY_PRIVATEKEYCREATION_FAILED: Int = -2145910745

const val MENROLL_E_CERTAUTH_FAILED_TO_FIND_CERT: Int = -2145910744

const val MENROLL_E_EMPTY_MESSAGE: Int = -2145910743

const val MENROLL_E_USER_CANCELLED: Int = -2145910736

const val MENROLL_E_MDM_NOT_CONFIGURED: Int = -2145910735

const val MENROLL_E_CUSTOMSERVERERROR: Int = -2145910734

const val MENROLL_E_SERVER429: Int = -2145910733

const val MDM_REGISTRATION_FACILITY_CODE: UInt = 0x19u

const val DEVICE_ENROLLER_FACILITY_CODE: UInt = 0x18u

const val MREGISTER_E_DEVICE_MESSAGE_FORMAT_ERROR: Int = -2145845247

const val MREGISTER_E_DEVICE_AUTHENTICATION_ERROR: Int = -2145845246

const val MREGISTER_E_DEVICE_AUTHORIZATION_ERROR: Int = -2145845245

const val MREGISTER_E_DEVICE_CERTIFCATEREQUEST_ERROR: Int = -2145845244

const val MENROLL_E_DEVICE_CERTIFCATEREQUEST_ERROR: Int = -2145910780

const val MREGISTER_E_DEVICE_CONFIGMGRSERVER_ERROR: Int = -2145845243

const val MREGISTER_E_DEVICE_INTERNALSERVICE_ERROR: Int = -2145845242

const val MREGISTER_E_DEVICE_INVALIDSECURITY_ERROR: Int = -2145845241

const val MREGISTER_E_DEVICE_UNKNOWN_ERROR: Int = -2145845240

const val MREGISTER_E_REGISTRATION_IN_PROGRESS: Int = -2145845239

const val MREGISTER_E_DEVICE_ALREADY_REGISTERED: Int = -2145845238

const val MREGISTER_E_DEVICE_NOT_REGISTERED: Int = -2145845237

const val MENROLL_E_DEVICE_NOT_ENROLLED: Int = -2145910773

const val MREGISTER_E_DISCOVERY_REDIRECTED: Int = -2145845236

const val MREGISTER_E_DEVICE_NOT_AD_REGISTERED_ERROR: Int = -2145845235

const val MREGISTER_E_DISCOVERY_FAILED: Int = -2145845234

const val MENROLL_E_NOTSUPPORTED: Int = -2145910763

const val MENROLL_E_USERLICENSE: Int = -2145910760

const val MENROLL_E_USER_CANCELED: Int = -2145910742

const val DEVICEREGISTRATIONTYPE_MDM_ONLY: UInt = 0x0u

const val DEVICEREGISTRATIONTYPE_MAM: UInt = 0x5u

const val DEVICEREGISTRATIONTYPE_MDM_DEVICEWIDE_WITH_AAD: UInt = 0x6u

const val DEVICEREGISTRATIONTYPE_MDM_USERSPECIFIC_WITH_AAD: UInt = 0xdu

fun GetDeviceRegistrationInfo(DeviceInformationClass: Int, ppDeviceRegistrationInfo: CPointer<*>?): Int = proc(procs, 0, "MDMRegistration.dll", "GetDeviceRegistrationInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(DeviceInformationClass, address(ppDeviceRegistrationInfo))

fun GetDeviceRegistrationInfo(DeviceInformationClass: Int, ppDeviceRegistrationInfo: CValuesRef<*>?): Int = memScoped { GetDeviceRegistrationInfo(DeviceInformationClass, ppDeviceRegistrationInfo?.getPointer(this)) }

fun IsDeviceRegisteredWithManagement(pfIsDeviceRegisteredWithManagement: CPointer<*>?, cchUPN: UInt, pszUPN: CPointer<*>?): Int = proc(procs, 1, "MDMRegistration.dll", "IsDeviceRegisteredWithManagement").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pfIsDeviceRegisteredWithManagement), cchUPN.toInt(), address(pszUPN))

fun IsDeviceRegisteredWithManagement(pfIsDeviceRegisteredWithManagement: CValuesRef<*>?, cchUPN: UInt, pszUPN: CValuesRef<*>?): Int = memScoped { IsDeviceRegisteredWithManagement(pfIsDeviceRegisteredWithManagement?.getPointer(this), cchUPN, pszUPN?.getPointer(this)) }

fun IsManagementRegistrationAllowed(pfIsManagementRegistrationAllowed: CPointer<*>?): Int = proc(procs, 2, "MDMRegistration.dll", "IsManagementRegistrationAllowed").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfIsManagementRegistrationAllowed))

fun IsManagementRegistrationAllowed(pfIsManagementRegistrationAllowed: CValuesRef<*>?): Int = memScoped { IsManagementRegistrationAllowed(pfIsManagementRegistrationAllowed?.getPointer(this)) }

fun IsMdmUxWithoutAadAllowed(isEnrollmentAllowed: CPointer<*>?): Int = proc(procs, 3, "MDMRegistration.dll", "IsMdmUxWithoutAadAllowed").toCPointer<CFunction<(Long) -> Int>>()!!(address(isEnrollmentAllowed))

fun IsMdmUxWithoutAadAllowed(isEnrollmentAllowed: CValuesRef<*>?): Int = memScoped { IsMdmUxWithoutAadAllowed(isEnrollmentAllowed?.getPointer(this)) }

fun SetManagedExternally(IsManagedExternally: Int): Int = proc(procs, 4, "MDMRegistration.dll", "SetManagedExternally").toCPointer<CFunction<(Int) -> Int>>()!!(IsManagedExternally)

fun DiscoverManagementService(pszUPN: CPointer<*>?, ppMgmtInfo: CPointer<*>?): Int = proc(procs, 5, "MDMRegistration.dll", "DiscoverManagementService").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszUPN), address(ppMgmtInfo))

fun DiscoverManagementService(pszUPN: CValuesRef<*>?, ppMgmtInfo: CValuesRef<*>?): Int = memScoped { DiscoverManagementService(pszUPN?.getPointer(this), ppMgmtInfo?.getPointer(this)) }

fun RegisterDeviceWithManagementUsingAADCredentials(UserToken: CPointer<*>?): Int = proc(procs, 6, "MDMRegistration.dll", "RegisterDeviceWithManagementUsingAADCredentials").toCPointer<CFunction<(Long) -> Int>>()!!(address(UserToken))

fun RegisterDeviceWithManagementUsingAADCredentials(UserToken: CValuesRef<*>?): Int = memScoped { RegisterDeviceWithManagementUsingAADCredentials(UserToken?.getPointer(this)) }

fun RegisterDeviceWithManagementUsingAADDeviceCredentials(): Int = proc(procs, 7, "MDMRegistration.dll", "RegisterDeviceWithManagementUsingAADDeviceCredentials").toCPointer<CFunction<() -> Int>>()!!()

fun RegisterDeviceWithManagementUsingAADDeviceCredentials2(MDMApplicationID: CPointer<*>?): Int = proc(procs, 8, "MDMRegistration.dll", "RegisterDeviceWithManagementUsingAADDeviceCredentials2").toCPointer<CFunction<(Long) -> Int>>()!!(address(MDMApplicationID))

fun RegisterDeviceWithManagementUsingAADDeviceCredentials2(MDMApplicationID: CValuesRef<*>?): Int = memScoped { RegisterDeviceWithManagementUsingAADDeviceCredentials2(MDMApplicationID?.getPointer(this)) }

fun RegisterDeviceWithManagement(pszUPN: CPointer<*>?, ppszMDMServiceUri: CPointer<*>?, ppzsAccessToken: CPointer<*>?): Int = proc(procs, 9, "MDMRegistration.dll", "RegisterDeviceWithManagement").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszUPN), address(ppszMDMServiceUri), address(ppzsAccessToken))

fun RegisterDeviceWithManagement(pszUPN: CValuesRef<*>?, ppszMDMServiceUri: CValuesRef<*>?, ppzsAccessToken: CValuesRef<*>?): Int = memScoped { RegisterDeviceWithManagement(pszUPN?.getPointer(this), ppszMDMServiceUri?.getPointer(this), ppzsAccessToken?.getPointer(this)) }

fun UnregisterDeviceWithManagement(enrollmentID: CPointer<*>?): Int = proc(procs, 10, "MDMRegistration.dll", "UnregisterDeviceWithManagement").toCPointer<CFunction<(Long) -> Int>>()!!(address(enrollmentID))

fun UnregisterDeviceWithManagement(enrollmentID: CValuesRef<*>?): Int = memScoped { UnregisterDeviceWithManagement(enrollmentID?.getPointer(this)) }

fun GetDeviceManagementConfigInfo(providerID: CPointer<*>?, configStringBufferLength: CPointer<*>?, configString: CPointer<*>?): Int = proc(procs, 11, "MDMRegistration.dll", "GetDeviceManagementConfigInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(providerID), address(configStringBufferLength), address(configString))

fun GetDeviceManagementConfigInfo(providerID: CValuesRef<*>?, configStringBufferLength: CValuesRef<*>?, configString: CValuesRef<*>?): Int = memScoped { GetDeviceManagementConfigInfo(providerID?.getPointer(this), configStringBufferLength?.getPointer(this), configString?.getPointer(this)) }

fun SetDeviceManagementConfigInfo(providerID: CPointer<*>?, configString: CPointer<*>?): Int = proc(procs, 12, "MDMRegistration.dll", "SetDeviceManagementConfigInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(providerID), address(configString))

fun SetDeviceManagementConfigInfo(providerID: CValuesRef<*>?, configString: CValuesRef<*>?): Int = memScoped { SetDeviceManagementConfigInfo(providerID?.getPointer(this), configString?.getPointer(this)) }

fun GetManagementAppHyperlink(cchHyperlink: UInt, pszHyperlink: CPointer<*>?): Int = proc(procs, 13, "MDMRegistration.dll", "GetManagementAppHyperlink").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cchHyperlink.toInt(), address(pszHyperlink))

fun GetManagementAppHyperlink(cchHyperlink: UInt, pszHyperlink: CValuesRef<*>?): Int = memScoped { GetManagementAppHyperlink(cchHyperlink, pszHyperlink?.getPointer(this)) }

fun DiscoverManagementServiceEx(pszUPN: CPointer<*>?, pszDiscoveryServiceCandidate: CPointer<*>?, ppMgmtInfo: CPointer<*>?): Int = proc(procs, 14, "MDMRegistration.dll", "DiscoverManagementServiceEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszUPN), address(pszDiscoveryServiceCandidate), address(ppMgmtInfo))

fun DiscoverManagementServiceEx(pszUPN: CValuesRef<*>?, pszDiscoveryServiceCandidate: CValuesRef<*>?, ppMgmtInfo: CValuesRef<*>?): Int = memScoped { DiscoverManagementServiceEx(pszUPN?.getPointer(this), pszDiscoveryServiceCandidate?.getPointer(this), ppMgmtInfo?.getPointer(this)) }

fun RegisterDeviceWithLocalManagement(alreadyRegistered: CPointer<*>?): Int = proc(procs, 15, "MDMLocalManagement.dll", "RegisterDeviceWithLocalManagement").toCPointer<CFunction<(Long) -> Int>>()!!(address(alreadyRegistered))

fun RegisterDeviceWithLocalManagement(alreadyRegistered: CValuesRef<*>?): Int = memScoped { RegisterDeviceWithLocalManagement(alreadyRegistered?.getPointer(this)) }

fun ApplyLocalManagementSyncML(syncMLRequest: CPointer<*>?, syncMLResult: CPointer<*>?): Int = proc(procs, 16, "MDMLocalManagement.dll", "ApplyLocalManagementSyncML").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(syncMLRequest), address(syncMLResult))

fun ApplyLocalManagementSyncML(syncMLRequest: CValuesRef<*>?, syncMLResult: CValuesRef<*>?): Int = memScoped { ApplyLocalManagementSyncML(syncMLRequest?.getPointer(this), syncMLResult?.getPointer(this)) }

fun UnregisterDeviceWithLocalManagement(): Int = proc(procs, 17, "MDMLocalManagement.dll", "UnregisterDeviceWithLocalManagement").toCPointer<CFunction<() -> Int>>()!!()

class MANAGEMENT_REGISTRATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fDeviceRegisteredWithManagement: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwDeviceRegistionKind: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszUPN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszMDMServiceUri: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MANAGEMENT_SERVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszMDMServiceUri: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszAuthenticationUri: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias REGISTRATION_INFORMATION_CLASS = Int

const val DeviceRegistrationBasicInfo: Int = 1

const val MaxDeviceInfoClass: Int = 2

