@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.backgroundintelligenttransferservice

import kotlinx.cinterop.*
import windows.runtime.*

const val BG_NOTIFY_JOB_TRANSFERRED: UInt = 0x1u

const val BG_NOTIFY_JOB_ERROR: UInt = 0x2u

const val BG_NOTIFY_DISABLE: UInt = 0x4u

const val BG_NOTIFY_JOB_MODIFICATION: UInt = 0x8u

const val BG_NOTIFY_FILE_TRANSFERRED: UInt = 0x10u

const val BG_NOTIFY_FILE_RANGES_TRANSFERRED: UInt = 0x20u

const val BG_JOB_ENUM_ALL_USERS: UInt = 0x1u

const val BG_COPY_FILE_OWNER: UInt = 0x1u

const val BG_COPY_FILE_GROUP: UInt = 0x2u

const val BG_COPY_FILE_DACL: UInt = 0x4u

const val BG_COPY_FILE_SACL: UInt = 0x8u

const val BG_COPY_FILE_ALL: UInt = 0xfu

const val BG_SSL_ENABLE_CRL_CHECK: UInt = 0x1u

const val BG_SSL_IGNORE_CERT_CN_INVALID: UInt = 0x2u

const val BG_SSL_IGNORE_CERT_DATE_INVALID: UInt = 0x4u

const val BG_SSL_IGNORE_UNKNOWN_CA: UInt = 0x8u

const val BG_SSL_IGNORE_CERT_WRONG_USAGE: UInt = 0x10u

const val BG_HTTP_REDIRECT_POLICY_MASK: UInt = 0x700u

const val BG_HTTP_REDIRECT_POLICY_ALLOW_SILENT: UInt = 0x0u

const val BG_HTTP_REDIRECT_POLICY_ALLOW_REPORT: UInt = 0x100u

const val BG_HTTP_REDIRECT_POLICY_DISALLOW: UInt = 0x200u

const val BG_HTTP_REDIRECT_POLICY_ALLOW_HTTPS_TO_HTTP: UInt = 0x800u

const val BG_ENABLE_PEERCACHING_CLIENT: UInt = 0x1u

const val BG_ENABLE_PEERCACHING_SERVER: UInt = 0x2u

const val BG_DISABLE_BRANCH_CACHE: UInt = 0x4u

const val BG_JOB_ENABLE_PEERCACHING_CLIENT: UInt = 0x1u

const val BG_JOB_ENABLE_PEERCACHING_SERVER: UInt = 0x2u

const val BG_JOB_DISABLE_BRANCH_CACHE: UInt = 0x4u

const val BITS_COST_STATE_UNRESTRICTED: UInt = 0x1u

const val BITS_COST_STATE_CAPPED_USAGE_UNKNOWN: UInt = 0x2u

const val BITS_COST_STATE_BELOW_CAP: UInt = 0x4u

const val BITS_COST_STATE_NEAR_CAP: UInt = 0x8u

const val BITS_COST_STATE_OVERCAP_CHARGED: UInt = 0x10u

const val BITS_COST_STATE_OVERCAP_THROTTLED: UInt = 0x20u

const val BITS_COST_STATE_USAGE_BASED: UInt = 0x40u

const val BITS_COST_STATE_ROAMING: UInt = 0x80u

const val BITS_COST_OPTION_IGNORE_CONGESTION: UInt = 0x80000000u

const val BITS_COST_STATE_RESERVED: UInt = 0x40000000u

const val QM_NOTIFY_FILE_DONE: UInt = 0x1u

const val QM_NOTIFY_JOB_DONE: UInt = 0x2u

const val QM_NOTIFY_GROUP_DONE: UInt = 0x4u

const val QM_NOTIFY_DISABLE_NOTIFY: UInt = 0x40u

const val QM_NOTIFY_USE_PROGRESSEX: UInt = 0x80u

const val QM_STATUS_FILE_COMPLETE: UInt = 0x1u

const val QM_STATUS_FILE_INCOMPLETE: UInt = 0x2u

const val QM_STATUS_JOB_COMPLETE: UInt = 0x4u

const val QM_STATUS_JOB_INCOMPLETE: UInt = 0x8u

const val QM_STATUS_JOB_ERROR: UInt = 0x10u

const val QM_STATUS_JOB_FOREGROUND: UInt = 0x20u

const val QM_STATUS_GROUP_COMPLETE: UInt = 0x40u

const val QM_STATUS_GROUP_INCOMPLETE: UInt = 0x80u

const val QM_STATUS_GROUP_SUSPENDED: UInt = 0x100u

const val QM_STATUS_GROUP_ERROR: UInt = 0x200u

const val QM_STATUS_GROUP_FOREGROUND: UInt = 0x400u

const val QM_PROTOCOL_HTTP: UInt = 0x1u

const val QM_PROTOCOL_FTP: UInt = 0x2u

const val QM_PROTOCOL_SMB: UInt = 0x3u

const val QM_PROTOCOL_CUSTOM: UInt = 0x4u

const val QM_PROGRESS_PERCENT_DONE: UInt = 0x1u

const val QM_PROGRESS_TIME_DONE: UInt = 0x2u

const val QM_PROGRESS_SIZE_DONE: UInt = 0x3u

const val QM_E_INVALID_STATE: UInt = 0x81001001u

const val QM_E_SERVICE_UNAVAILABLE: UInt = 0x81001002u

const val QM_E_DOWNLOADER_UNAVAILABLE: UInt = 0x81001003u

const val QM_E_ITEM_NOT_FOUND: UInt = 0x81001004u

const val BG_E_NOT_FOUND: Int = -2145386495

const val BG_E_INVALID_STATE: Int = -2145386494

const val BG_E_EMPTY: Int = -2145386493

const val BG_E_FILE_NOT_AVAILABLE: Int = -2145386492

const val BG_E_PROTOCOL_NOT_AVAILABLE: Int = -2145386491

const val BG_S_ERROR_CONTEXT_NONE: Int = 2097158

const val BG_E_ERROR_CONTEXT_UNKNOWN: Int = -2145386489

const val BG_E_ERROR_CONTEXT_GENERAL_QUEUE_MANAGER: Int = -2145386488

const val BG_E_ERROR_CONTEXT_LOCAL_FILE: Int = -2145386487

const val BG_E_ERROR_CONTEXT_REMOTE_FILE: Int = -2145386486

const val BG_E_ERROR_CONTEXT_GENERAL_TRANSPORT: Int = -2145386485

const val BG_E_ERROR_CONTEXT_QUEUE_MANAGER_NOTIFICATION: Int = -2145386484

const val BG_E_DESTINATION_LOCKED: Int = -2145386483

const val BG_E_VOLUME_CHANGED: Int = -2145386482

const val BG_E_ERROR_INFORMATION_UNAVAILABLE: Int = -2145386481

const val BG_E_NETWORK_DISCONNECTED: Int = -2145386480

const val BG_E_MISSING_FILE_SIZE: Int = -2145386479

const val BG_E_INSUFFICIENT_HTTP_SUPPORT: Int = -2145386478

const val BG_E_INSUFFICIENT_RANGE_SUPPORT: Int = -2145386477

const val BG_E_REMOTE_NOT_SUPPORTED: Int = -2145386476

const val BG_E_NEW_OWNER_DIFF_MAPPING: Int = -2145386475

const val BG_E_NEW_OWNER_NO_FILE_ACCESS: Int = -2145386474

const val BG_S_PARTIAL_COMPLETE: Int = 2097175

const val BG_E_PROXY_LIST_TOO_LARGE: Int = -2145386472

const val BG_E_PROXY_BYPASS_LIST_TOO_LARGE: Int = -2145386471

const val BG_S_UNABLE_TO_DELETE_FILES: Int = 2097178

const val BG_E_INVALID_SERVER_RESPONSE: Int = -2145386469

const val BG_E_TOO_MANY_FILES: Int = -2145386468

const val BG_E_LOCAL_FILE_CHANGED: Int = -2145386467

const val BG_E_ERROR_CONTEXT_REMOTE_APPLICATION: Int = -2145386466

const val BG_E_SESSION_NOT_FOUND: Int = -2145386465

const val BG_E_TOO_LARGE: Int = -2145386464

const val BG_E_STRING_TOO_LONG: Int = -2145386463

const val BG_E_CLIENT_SERVER_PROTOCOL_MISMATCH: Int = -2145386462

const val BG_E_SERVER_EXECUTE_ENABLE: Int = -2145386461

const val BG_E_NO_PROGRESS: Int = -2145386460

const val BG_E_USERNAME_TOO_LARGE: Int = -2145386459

const val BG_E_PASSWORD_TOO_LARGE: Int = -2145386458

const val BG_E_INVALID_AUTH_TARGET: Int = -2145386457

const val BG_E_INVALID_AUTH_SCHEME: Int = -2145386456

const val BG_E_FILE_NOT_FOUND: Int = -2145386455

const val BG_S_PROXY_CHANGED: Int = 2097194

const val BG_E_INVALID_RANGE: Int = -2145386453

const val BG_E_OVERLAPPING_RANGES: Int = -2145386452

const val BG_E_CONNECT_FAILURE: Int = -2145386451

const val BG_E_CONNECTION_CLOSED: Int = -2145386450

const val BG_E_BLOCKED_BY_POLICY: Int = -2145386434

const val BG_E_INVALID_PROXY_INFO: Int = -2145386433

const val BG_E_INVALID_CREDENTIALS: Int = -2145386432

const val BG_E_INVALID_HASH_ALGORITHM: Int = -2145386431

const val BG_E_RECORD_DELETED: Int = -2145386430

const val BG_E_COMMIT_IN_PROGRESS: Int = -2145386429

const val BG_E_DISCOVERY_IN_PROGRESS: Int = -2145386428

const val BG_E_UPNP_ERROR: Int = -2145386427

const val BG_E_TEST_OPTION_BLOCKED_DOWNLOAD: Int = -2145386426

const val BG_E_PEERCACHING_DISABLED: Int = -2145386425

const val BG_E_BUSYCACHERECORD: Int = -2145386424

const val BG_E_TOO_MANY_JOBS_PER_USER: Int = -2145386423

const val BG_E_TOO_MANY_JOBS_PER_MACHINE: Int = -2145386416

const val BG_E_TOO_MANY_FILES_IN_JOB: Int = -2145386415

const val BG_E_TOO_MANY_RANGES_IN_FILE: Int = -2145386414

const val BG_E_VALIDATION_FAILED: Int = -2145386413

const val BG_E_MAXDOWNLOAD_TIMEOUT: Int = -2145386412

const val BG_S_OVERRIDDEN_BY_POLICY: Int = 2097237

const val BG_E_TOKEN_REQUIRED: Int = -2145386410

const val BG_E_UNKNOWN_PROPERTY_ID: Int = -2145386409

const val BG_E_READ_ONLY_PROPERTY: Int = -2145386408

const val BG_E_BLOCKED_BY_COST_TRANSFER_POLICY: Int = -2145386407

const val BG_E_PROPERTY_SUPPORTED_FOR_DOWNLOAD_JOBS_ONLY: Int = -2145386400

const val BG_E_READ_ONLY_PROPERTY_AFTER_ADDFILE: Int = -2145386399

const val BG_E_READ_ONLY_PROPERTY_AFTER_RESUME: Int = -2145386398

const val BG_E_MAX_DOWNLOAD_SIZE_INVALID_VALUE: Int = -2145386397

const val BG_E_MAX_DOWNLOAD_SIZE_LIMIT_REACHED: Int = -2145386396

const val BG_E_STANDBY_MODE: Int = -2145386395

const val BG_E_USE_STORED_CREDENTIALS_NOT_SUPPORTED: Int = -2145386394

const val BG_E_BLOCKED_BY_BATTERY_POLICY: Int = -2145386393

const val BG_E_BLOCKED_BY_BATTERY_SAVER: Int = -2145386392

const val BG_E_WATCHDOG_TIMEOUT: Int = -2145386391

const val BG_E_APP_PACKAGE_NOT_FOUND: Int = -2145386390

const val BG_E_APP_PACKAGE_SCENARIO_NOT_SUPPORTED: Int = -2145386389

const val BG_E_DATABASE_CORRUPT: Int = -2145386388

const val BG_E_RANDOM_ACCESS_NOT_SUPPORTED: Int = -2145386387

const val BG_E_BLOCKED_BY_BACKGROUND_ACCESS_POLICY: Int = -2145386386

const val BG_E_BLOCKED_BY_GAME_MODE: Int = -2145386385

const val BG_E_BLOCKED_BY_SYSTEM_POLICY: Int = -2145386384

const val BG_E_NOT_SUPPORTED_WITH_CUSTOM_HTTP_METHOD: Int = -2145386383

const val BG_E_UNSUPPORTED_JOB_CONFIGURATION: Int = -2145386382

const val BG_E_REMOTE_FILE_CHANGED: Int = -2145386381

const val BG_E_SERVER_CERT_VALIDATION_INTERFACE_REQUIRED: Int = -2145386380

const val BG_E_READ_ONLY_WHEN_JOB_ACTIVE: Int = -2145386379

const val BG_E_ERROR_CONTEXT_SERVER_CERTIFICATE_CALLBACK: Int = -2145386378

const val BG_E_HTTP_ERROR_100: Int = -2145845148

const val BG_E_HTTP_ERROR_101: Int = -2145845147

const val BG_E_HTTP_ERROR_200: Int = -2145845048

const val BG_E_HTTP_ERROR_201: Int = -2145845047

const val BG_E_HTTP_ERROR_202: Int = -2145845046

const val BG_E_HTTP_ERROR_203: Int = -2145845045

const val BG_E_HTTP_ERROR_204: Int = -2145845044

const val BG_E_HTTP_ERROR_205: Int = -2145845043

const val BG_E_HTTP_ERROR_206: Int = -2145845042

const val BG_E_HTTP_ERROR_300: Int = -2145844948

const val BG_E_HTTP_ERROR_301: Int = -2145844947

const val BG_E_HTTP_ERROR_302: Int = -2145844946

const val BG_E_HTTP_ERROR_303: Int = -2145844945

const val BG_E_HTTP_ERROR_304: Int = -2145844944

const val BG_E_HTTP_ERROR_305: Int = -2145844943

const val BG_E_HTTP_ERROR_307: Int = -2145844941

const val BG_E_HTTP_ERROR_400: Int = -2145844848

const val BG_E_HTTP_ERROR_401: Int = -2145844847

const val BG_E_HTTP_ERROR_402: Int = -2145844846

const val BG_E_HTTP_ERROR_403: Int = -2145844845

const val BG_E_HTTP_ERROR_404: Int = -2145844844

const val BG_E_HTTP_ERROR_405: Int = -2145844843

const val BG_E_HTTP_ERROR_406: Int = -2145844842

const val BG_E_HTTP_ERROR_407: Int = -2145844841

const val BG_E_HTTP_ERROR_408: Int = -2145844840

const val BG_E_HTTP_ERROR_409: Int = -2145844839

const val BG_E_HTTP_ERROR_410: Int = -2145844838

const val BG_E_HTTP_ERROR_411: Int = -2145844837

const val BG_E_HTTP_ERROR_412: Int = -2145844836

const val BG_E_HTTP_ERROR_413: Int = -2145844835

const val BG_E_HTTP_ERROR_414: Int = -2145844834

const val BG_E_HTTP_ERROR_415: Int = -2145844833

const val BG_E_HTTP_ERROR_416: Int = -2145844832

const val BG_E_HTTP_ERROR_417: Int = -2145844831

const val BG_E_HTTP_ERROR_449: Int = -2145844799

const val BG_E_HTTP_ERROR_500: Int = -2145844748

const val BG_E_HTTP_ERROR_501: Int = -2145844747

const val BG_E_HTTP_ERROR_502: Int = -2145844746

const val BG_E_HTTP_ERROR_503: Int = -2145844745

const val BG_E_HTTP_ERROR_504: Int = -2145844744

const val BG_E_HTTP_ERROR_505: Int = -2145844743

const val BITS_MC_JOB_CANCELLED: Int = -2145828864

const val BITS_MC_FILE_DELETION_FAILED: Int = -2145828863

const val BITS_MC_FILE_DELETION_FAILED_MORE: Int = -2145828862

const val BITS_MC_JOB_PROPERTY_CHANGE: Int = -2145828861

const val BITS_MC_JOB_TAKE_OWNERSHIP: Int = -2145828860

const val BITS_MC_JOB_SCAVENGED: Int = -2145828859

const val BITS_MC_JOB_NOTIFICATION_FAILURE: Int = -2145828858

const val BITS_MC_STATE_FILE_CORRUPT: Int = -2145828857

const val BITS_MC_FAILED_TO_START: Int = -2145828856

const val BITS_MC_FATAL_IGD_ERROR: Int = -2145828855

const val BITS_MC_PEERCACHING_PORT: Int = -2145828854

const val BITS_MC_WSD_PORT: Int = -2145828853

val LIBID_BackgroundCopyManager: CValue<GUID> get() = guidOf(0x4991d34bu, 0x80a1u, 0x4291u, 0x83b63328366b9097uL)

val LIBID_BackgroundCopyManager1_5: CValue<GUID> get() = guidOf(0xf087771fu, 0xd74fu, 0x4c1au, 0xbb8ae16aca9124eauL)

val LIBID_BackgroundCopyManager2_0: CValue<GUID> get() = guidOf(0x6d18ad12u, 0xbde3u, 0x4393u, 0xb311099c346e6df9uL)

val LIBID_BackgroundCopyManager2_5: CValue<GUID> get() = guidOf(0x3ca98d6u, 0xff5du, 0x49b8u, 0xabc603dd84127020uL)

val LIBID_BackgroundCopyManager3_0: CValue<GUID> get() = guidOf(0x659cdea7u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

val LIBID_BackgroundCopyManager4_0: CValue<GUID> get() = guidOf(0xbb6df56bu, 0xcaceu, 0x11dcu, 0x99920019b93a3a84uL)

val LIBID_BackgroundCopyManager5_0: CValue<GUID> get() = guidOf(0x1ecca34cu, 0xe88au, 0x44e3u, 0x8d6a8921bde9e452uL)

val LIBID_BackgroundCopyManager10_1: CValue<GUID> get() = guidOf(0x4bd3e4e1u, 0x7bd4u, 0x4a2bu, 0x9964496400de5193uL)

val LIBID_BackgroundCopyManager10_2: CValue<GUID> get() = guidOf(0x4575438fu, 0xa6c8u, 0x4976u, 0xb0fe2f26b80d959euL)

val LIBID_BackgroundCopyManager10_3: CValue<GUID> get() = guidOf(0x5fd42ad5u, 0xc04eu, 0x4d36u, 0xadc7e08ff15737aduL)

val LIBID_BackgroundCopyQMgr: CValue<GUID> get() = guidOf(0x69ad4aeeu, 0x51beu, 0x439bu, 0xa92c86ae490e8b30uL)

private fun abiAsyncIBackgroundCopyCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiAsyncIBackgroundCopyCallback_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIBackgroundCopyCallback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiAsyncIBackgroundCopyCallback_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiAsyncIBackgroundCopyCallback_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiAsyncIBackgroundCopyCallback_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class AsyncIBackgroundCopyCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin_JobTransferred(pJob: CPointer<*>?): Int = checkHresult(abiAsyncIBackgroundCopyCallback_3(ptr, pJob))
    fun Begin_JobTransferred(pJob: CValuesRef<*>?): Int = memScoped { Begin_JobTransferred(pJob?.getPointer(this)) }
    fun Finish_JobTransferred(): Int = checkHresult(abiAsyncIBackgroundCopyCallback_4(ptr))
    fun Begin_JobError(pJob: CPointer<*>?, pError: CPointer<*>?): Int = checkHresult(abiAsyncIBackgroundCopyCallback_5(ptr, pJob, pError))
    fun Begin_JobError(pJob: CValuesRef<*>?, pError: CValuesRef<*>?): Int = memScoped { Begin_JobError(pJob?.getPointer(this), pError?.getPointer(this)) }
    fun Finish_JobError(): Int = checkHresult(abiAsyncIBackgroundCopyCallback_6(ptr))
    fun Begin_JobModification(pJob: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiAsyncIBackgroundCopyCallback_7(ptr, pJob, dwReserved))
    fun Begin_JobModification(pJob: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { Begin_JobModification(pJob?.getPointer(this), dwReserved) }
    fun Finish_JobModification(): Int = checkHresult(abiAsyncIBackgroundCopyCallback_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca29d251u, 0xb4bbu, 0x4679u, 0xa3d9ae8006119d54uL)
    }
}

interface AsyncIBackgroundCopyCallbackImpl {
    fun Begin_JobTransferred(pJob: COpaquePointer?): Int
    fun Finish_JobTransferred(): Int
    fun Begin_JobError(pJob: COpaquePointer?, pError: COpaquePointer?): Int
    fun Finish_JobError(): Int
    fun Begin_JobModification(pJob: COpaquePointer?, dwReserved: UInt): Int
    fun Finish_JobModification(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca29d251u, 0xb4bbu, 0x4679u, 0xa3d9ae8006119d54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca29d251u, 0xb4bbu, 0x4679u, 0xa3d9ae8006119d54uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AsyncIBackgroundCopyCallbackImpl).Begin_JobTransferred(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIBackgroundCopyCallbackImpl).Finish_JobTransferred() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as AsyncIBackgroundCopyCallbackImpl).Begin_JobError(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIBackgroundCopyCallbackImpl).Finish_JobError() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as AsyncIBackgroundCopyCallbackImpl).Begin_JobModification(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as AsyncIBackgroundCopyCallbackImpl).Finish_JobModification() } },
            ))
        }
    }
}

class BG_AUTH_CREDENTIALS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Target: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Scheme: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Credentials: BG_AUTH_CREDENTIALS_UNION get() = memberAt(8L)
}

class BG_AUTH_CREDENTIALS_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Basic: BG_BASIC_CREDENTIALS get() = memberAt(0L)
}

typealias BG_AUTH_SCHEME = Int

const val BG_AUTH_SCHEME_BASIC: Int = 1

const val BG_AUTH_SCHEME_DIGEST: Int = 2

const val BG_AUTH_SCHEME_NTLM: Int = 3

const val BG_AUTH_SCHEME_NEGOTIATE: Int = 4

const val BG_AUTH_SCHEME_PASSPORT: Int = 5

typealias BG_AUTH_TARGET = Int

const val BG_AUTH_TARGET_SERVER: Int = 1

const val BG_AUTH_TARGET_PROXY: Int = 2

class BG_BASIC_CREDENTIALS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var UserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Password: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias BG_CERT_STORE_LOCATION = Int

const val BG_CERT_STORE_LOCATION_CURRENT_USER: Int = 0

const val BG_CERT_STORE_LOCATION_LOCAL_MACHINE: Int = 1

const val BG_CERT_STORE_LOCATION_CURRENT_SERVICE: Int = 2

const val BG_CERT_STORE_LOCATION_SERVICES: Int = 3

const val BG_CERT_STORE_LOCATION_USERS: Int = 4

const val BG_CERT_STORE_LOCATION_CURRENT_USER_GROUP_POLICY: Int = 5

const val BG_CERT_STORE_LOCATION_LOCAL_MACHINE_GROUP_POLICY: Int = 6

const val BG_CERT_STORE_LOCATION_LOCAL_MACHINE_ENTERPRISE: Int = 7

typealias BG_ERROR_CONTEXT = Int

const val BG_ERROR_CONTEXT_NONE: Int = 0

const val BG_ERROR_CONTEXT_UNKNOWN: Int = 1

const val BG_ERROR_CONTEXT_GENERAL_QUEUE_MANAGER: Int = 2

const val BG_ERROR_CONTEXT_QUEUE_MANAGER_NOTIFICATION: Int = 3

const val BG_ERROR_CONTEXT_LOCAL_FILE: Int = 4

const val BG_ERROR_CONTEXT_REMOTE_FILE: Int = 5

const val BG_ERROR_CONTEXT_GENERAL_TRANSPORT: Int = 6

const val BG_ERROR_CONTEXT_REMOTE_APPLICATION: Int = 7

const val BG_ERROR_CONTEXT_SERVER_CERTIFICATE_CALLBACK: Int = 8

class BG_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class BG_FILE_PROGRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var BytesTotal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BytesTransferred: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Completed: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class BG_FILE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InitialOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias BG_JOB_PRIORITY = Int

const val BG_JOB_PRIORITY_FOREGROUND: Int = 0

const val BG_JOB_PRIORITY_HIGH: Int = 1

const val BG_JOB_PRIORITY_NORMAL: Int = 2

const val BG_JOB_PRIORITY_LOW: Int = 3

class BG_JOB_PROGRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var BytesTotal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BytesTransferred: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var FilesTotal: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var FilesTransferred: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias BG_JOB_PROXY_USAGE = Int

const val BG_JOB_PROXY_USAGE_PRECONFIG: Int = 0

const val BG_JOB_PROXY_USAGE_NO_PROXY: Int = 1

const val BG_JOB_PROXY_USAGE_OVERRIDE: Int = 2

const val BG_JOB_PROXY_USAGE_AUTODETECT: Int = 3

class BG_JOB_REPLY_PROGRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BytesTotal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BytesTransferred: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias BG_JOB_STATE = Int

const val BG_JOB_STATE_QUEUED: Int = 0

const val BG_JOB_STATE_CONNECTING: Int = 1

const val BG_JOB_STATE_TRANSFERRING: Int = 2

const val BG_JOB_STATE_SUSPENDED: Int = 3

const val BG_JOB_STATE_ERROR: Int = 4

const val BG_JOB_STATE_TRANSIENT_ERROR: Int = 5

const val BG_JOB_STATE_TRANSFERRED: Int = 6

const val BG_JOB_STATE_ACKNOWLEDGED: Int = 7

const val BG_JOB_STATE_CANCELLED: Int = 8

class BG_JOB_TIMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val CreationTime: platform.windows.FILETIME get() = memberAt(0L)
    val ModificationTime: platform.windows.FILETIME get() = memberAt(8L)
    val TransferCompletionTime: platform.windows.FILETIME get() = memberAt(16L)
}

typealias BG_JOB_TYPE = Int

const val BG_JOB_TYPE_DOWNLOAD: Int = 0

const val BG_JOB_TYPE_UPLOAD: Int = 1

const val BG_JOB_TYPE_UPLOAD_REPLY: Int = 2

typealias BG_TOKEN = UInt

const val BG_TOKEN_LOCAL_FILE: UInt = 0x1u

const val BG_TOKEN_NETWORK: UInt = 0x2u

val BITSExtensionSetupFactory: CValue<GUID> get() = guidOf(0xefbbab68u, 0x7286u, 0x4783u, 0x94bf9461d8b7e7e9uL)

typealias BITS_FILE_PROPERTY_ID = Int

const val BITS_FILE_PROPERTY_ID_HTTP_RESPONSE_HEADERS: Int = 1

class BITS_FILE_PROPERTY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var String: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias BITS_JOB_PROPERTY_ID = Int

const val BITS_JOB_PROPERTY_ID_COST_FLAGS: Int = 1

const val BITS_JOB_PROPERTY_NOTIFICATION_CLSID: Int = 2

const val BITS_JOB_PROPERTY_DYNAMIC_CONTENT: Int = 3

const val BITS_JOB_PROPERTY_HIGH_PERFORMANCE: Int = 4

const val BITS_JOB_PROPERTY_MAX_DOWNLOAD_SIZE: Int = 5

const val BITS_JOB_PROPERTY_USE_STORED_CREDENTIALS: Int = 7

const val BITS_JOB_PROPERTY_MINIMUM_NOTIFICATION_INTERVAL_MS: Int = 9

const val BITS_JOB_PROPERTY_ON_DEMAND_MODE: Int = 10

class BITS_JOB_PROPERTY_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Dword: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ClsID: GUID get() = memberAt(0L)
    var Enable: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Uint64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Target: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias BITS_JOB_TRANSFER_POLICY = Int

const val BITS_JOB_TRANSFER_POLICY_ALWAYS: Int = -2147483393

const val BITS_JOB_TRANSFER_POLICY_NOT_ROAMING: Int = -2147483521

const val BITS_JOB_TRANSFER_POLICY_NO_SURCHARGE: Int = -2147483537

const val BITS_JOB_TRANSFER_POLICY_STANDARD: Int = -2147483545

const val BITS_JOB_TRANSFER_POLICY_UNRESTRICTED: Int = -2147483615

val BackgroundCopyManager: CValue<GUID> get() = guidOf(0x4991d34bu, 0x80a1u, 0x4291u, 0x83b63328366b9097uL)

val BackgroundCopyManager10_1: CValue<GUID> get() = guidOf(0x4bd3e4e1u, 0x7bd4u, 0x4a2bu, 0x9964496400de5193uL)

val BackgroundCopyManager10_2: CValue<GUID> get() = guidOf(0x4575438fu, 0xa6c8u, 0x4976u, 0xb0fe2f26b80d959euL)

val BackgroundCopyManager10_3: CValue<GUID> get() = guidOf(0x5fd42ad5u, 0xc04eu, 0x4d36u, 0xadc7e08ff15737aduL)

val BackgroundCopyManager1_5: CValue<GUID> get() = guidOf(0xf087771fu, 0xd74fu, 0x4c1au, 0xbb8ae16aca9124eauL)

val BackgroundCopyManager2_0: CValue<GUID> get() = guidOf(0x6d18ad12u, 0xbde3u, 0x4393u, 0xb311099c346e6df9uL)

val BackgroundCopyManager2_5: CValue<GUID> get() = guidOf(0x3ca98d6u, 0xff5du, 0x49b8u, 0xabc603dd84127020uL)

val BackgroundCopyManager3_0: CValue<GUID> get() = guidOf(0x659cdea7u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

val BackgroundCopyManager4_0: CValue<GUID> get() = guidOf(0xbb6df56bu, 0xcaceu, 0x11dcu, 0x99920019b93a3a84uL)

val BackgroundCopyManager5_0: CValue<GUID> get() = guidOf(0x1ecca34cu, 0xe88au, 0x44e3u, 0x8d6a8921bde9e452uL)

val BackgroundCopyQMgr: CValue<GUID> get() = guidOf(0x69ad4aeeu, 0x51beu, 0x439bu, 0xa92c86ae490e8b30uL)

class FILESETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var bstrRemoteFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var bstrLocalFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSizeHint: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias GROUPPROP = Int

const val GROUPPROP_PRIORITY: Int = 0

const val GROUPPROP_REMOTEUSERID: Int = 1

const val GROUPPROP_REMOTEUSERPWD: Int = 2

const val GROUPPROP_LOCALUSERID: Int = 3

const val GROUPPROP_LOCALUSERPWD: Int = 4

const val GROUPPROP_PROTOCOLFLAGS: Int = 5

const val GROUPPROP_NOTIFYFLAGS: Int = 6

const val GROUPPROP_NOTIFYCLSID: Int = 7

const val GROUPPROP_PROGRESSSIZE: Int = 8

const val GROUPPROP_PROGRESSPERCENT: Int = 9

const val GROUPPROP_PROGRESSTIME: Int = 10

const val GROUPPROP_DISPLAYNAME: Int = 11

const val GROUPPROP_DESCRIPTION: Int = 12

private fun abiIBITSExtensionSetup_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBITSExtensionSetup_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBITSExtensionSetup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBITSExtensionSetup_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBITSExtensionSetup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun EnableBITSUploads(): Int = checkHresult(abiIBITSExtensionSetup_7(ptr))
    fun DisableBITSUploads(): Int = checkHresult(abiIBITSExtensionSetup_8(ptr))
    fun GetCleanupTaskName(pTaskName: CPointer<*>?): Int = checkHresult(abiIBITSExtensionSetup_9(ptr, pTaskName))
    fun GetCleanupTaskName(pTaskName: CValuesRef<*>?): Int = memScoped { GetCleanupTaskName(pTaskName?.getPointer(this)) }
    fun GetCleanupTask(riid: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIBITSExtensionSetup_10(ptr, riid, ppUnk))
    fun GetCleanupTask(riid: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetCleanupTask(riid?.getPointer(this), ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29cfbbf7u, 0x9e4u, 0x4b97u, 0xb0bcf2287e3d8eb3uL)
    }
}

interface IBITSExtensionSetupImpl : windows.win32.system.com.IDispatchImpl {
    fun EnableBITSUploads(): Int
    fun DisableBITSUploads(): Int
    fun GetCleanupTaskName(pTaskName: COpaquePointer?): Int
    fun GetCleanupTask(riid: COpaquePointer?, ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29cfbbf7u, 0x9e4u, 0x4b97u, 0xb0bcf2287e3d8eb3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29cfbbf7u, 0x9e4u, 0x4b97u, 0xb0bcf2287e3d8eb3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).EnableBITSUploads() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).DisableBITSUploads() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).GetCleanupTaskName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupImpl).GetCleanupTask(a0, a1) } },
            ))
        }
    }
}

private fun abiIBITSExtensionSetupFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBITSExtensionSetupFactory(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetObject(Path: CPointer<*>?, ppExtensionSetup: CPointer<*>?): Int = checkHresult(abiIBITSExtensionSetupFactory_7(ptr, Path, ppExtensionSetup))
    fun GetObject(Path: CValuesRef<*>?, ppExtensionSetup: CValuesRef<*>?): Int = memScoped { GetObject(Path?.getPointer(this), ppExtensionSetup?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5d2d542u, 0x5503u, 0x4e64u, 0x8b4872ef91a32ee1uL)
    }
}

interface IBITSExtensionSetupFactoryImpl : windows.win32.system.com.IDispatchImpl {
    fun GetObject(Path: COpaquePointer?, ppExtensionSetup: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5d2d542u, 0x5503u, 0x4e64u, 0x8b4872ef91a32ee1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5d2d542u, 0x5503u, 0x4e64u, 0x8b4872ef91a32ee1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupFactoryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupFactoryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupFactoryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupFactoryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBITSExtensionSetupFactoryImpl).GetObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyCallback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IBackgroundCopyCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun JobTransferred(pJob: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyCallback_3(ptr, pJob))
    fun JobTransferred(pJob: CValuesRef<*>?): Int = memScoped { JobTransferred(pJob?.getPointer(this)) }
    fun JobError(pJob: CPointer<*>?, pError: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyCallback_4(ptr, pJob, pError))
    fun JobError(pJob: CValuesRef<*>?, pError: CValuesRef<*>?): Int = memScoped { JobError(pJob?.getPointer(this), pError?.getPointer(this)) }
    fun JobModification(pJob: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIBackgroundCopyCallback_5(ptr, pJob, dwReserved))
    fun JobModification(pJob: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { JobModification(pJob?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97ea99c7u, 0x186u, 0x4ad4u, 0x8df9c5b4e0ed6b22uL)
    }
}

interface IBackgroundCopyCallbackImpl {
    fun JobTransferred(pJob: COpaquePointer?): Int
    fun JobError(pJob: COpaquePointer?, pError: COpaquePointer?): Int
    fun JobModification(pJob: COpaquePointer?, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97ea99c7u, 0x186u, 0x4ad4u, 0x8df9c5b4e0ed6b22uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97ea99c7u, 0x186u, 0x4ad4u, 0x8df9c5b4e0ed6b22uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallbackImpl).JobTransferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallbackImpl).JobError(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IBackgroundCopyCallbackImpl).JobModification(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyCallback1_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), a5.toInt(), a6.toInt())

private fun abiIBackgroundCopyCallback1_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), a4.toInt())

private fun abiIBackgroundCopyCallback1_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), a4.toInt(), a5.toInt(), address(a6))

open class IBackgroundCopyCallback1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStatus(pGroup: CPointer<*>?, pJob: CPointer<*>?, dwFileIndex: UInt, dwStatus: UInt, dwNumOfRetries: UInt, dwWin32Result: UInt, dwTransportResult: UInt): Int = checkHresult(abiIBackgroundCopyCallback1_3(ptr, pGroup, pJob, dwFileIndex, dwStatus, dwNumOfRetries, dwWin32Result, dwTransportResult))
    fun OnStatus(pGroup: CValuesRef<*>?, pJob: CValuesRef<*>?, dwFileIndex: UInt, dwStatus: UInt, dwNumOfRetries: UInt, dwWin32Result: UInt, dwTransportResult: UInt): Int = memScoped { OnStatus(pGroup?.getPointer(this), pJob?.getPointer(this), dwFileIndex, dwStatus, dwNumOfRetries, dwWin32Result, dwTransportResult) }
    fun OnProgress(ProgressType: UInt, pGroup: CPointer<*>?, pJob: CPointer<*>?, dwFileIndex: UInt, dwProgressValue: UInt): Int = checkHresult(abiIBackgroundCopyCallback1_4(ptr, ProgressType, pGroup, pJob, dwFileIndex, dwProgressValue))
    fun OnProgress(ProgressType: UInt, pGroup: CValuesRef<*>?, pJob: CValuesRef<*>?, dwFileIndex: UInt, dwProgressValue: UInt): Int = memScoped { OnProgress(ProgressType, pGroup?.getPointer(this), pJob?.getPointer(this), dwFileIndex, dwProgressValue) }
    fun OnProgressEx(ProgressType: UInt, pGroup: CPointer<*>?, pJob: CPointer<*>?, dwFileIndex: UInt, dwProgressValue: UInt, dwByteArraySize: UInt, pByte: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyCallback1_5(ptr, ProgressType, pGroup, pJob, dwFileIndex, dwProgressValue, dwByteArraySize, pByte))
    fun OnProgressEx(ProgressType: UInt, pGroup: CValuesRef<*>?, pJob: CValuesRef<*>?, dwFileIndex: UInt, dwProgressValue: UInt, dwByteArraySize: UInt, pByte: CValuesRef<*>?): Int = memScoped { OnProgressEx(ProgressType, pGroup?.getPointer(this), pJob?.getPointer(this), dwFileIndex, dwProgressValue, dwByteArraySize, pByte?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f6593u, 0x3800u, 0x4e08u, 0x9b5999fa59addf82uL)
    }
}

interface IBackgroundCopyCallback1Impl {
    fun OnStatus(pGroup: COpaquePointer?, pJob: COpaquePointer?, dwFileIndex: UInt, dwStatus: UInt, dwNumOfRetries: UInt, dwWin32Result: UInt, dwTransportResult: UInt): Int
    fun OnProgress(ProgressType: UInt, pGroup: COpaquePointer?, pJob: COpaquePointer?, dwFileIndex: UInt, dwProgressValue: UInt): Int
    fun OnProgressEx(ProgressType: UInt, pGroup: COpaquePointer?, pJob: COpaquePointer?, dwFileIndex: UInt, dwProgressValue: UInt, dwByteArraySize: UInt, pByte: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f6593u, 0x3800u, 0x4e08u, 0x9b5999fa59addf82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84f6593u, 0x3800u, 0x4e08u, 0x9b5999fa59addf82uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: UInt -> implemented(self) { (it as IBackgroundCopyCallback1Impl).OnStatus(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt -> implemented(self) { (it as IBackgroundCopyCallback1Impl).OnProgress(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback1Impl).OnProgressEx(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyCallback2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBackgroundCopyCallback2(ptr: COpaquePointer) : IBackgroundCopyCallback(ptr) {
    fun FileTransferred(pJob: CPointer<*>?, pFile: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyCallback2_6(ptr, pJob, pFile))
    fun FileTransferred(pJob: CValuesRef<*>?, pFile: CValuesRef<*>?): Int = memScoped { FileTransferred(pJob?.getPointer(this), pFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeacu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IBackgroundCopyCallback2Impl : IBackgroundCopyCallbackImpl {
    fun FileTransferred(pJob: COpaquePointer?, pFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeacu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdeacu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x97ea99c7u, 0x186u, 0x4ad4u, 0x8df9c5b4e0ed6b22uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback2Impl).JobTransferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback2Impl).JobError(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IBackgroundCopyCallback2Impl).JobModification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback2Impl).FileTransferred(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyCallback3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IBackgroundCopyCallback3(ptr: COpaquePointer) : IBackgroundCopyCallback2(ptr) {
    fun FileRangesTransferred(job: CPointer<*>?, file: CPointer<*>?, rangeCount: UInt, ranges: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyCallback3_7(ptr, job, file, rangeCount, ranges))
    fun FileRangesTransferred(job: CValuesRef<*>?, file: CValuesRef<*>?, rangeCount: UInt, ranges: CValuesRef<*>?): Int = memScoped { FileRangesTransferred(job?.getPointer(this), file?.getPointer(this), rangeCount, ranges?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98c97bd2u, 0xe32bu, 0x4ad8u, 0xa52895fd8b16bd42uL)
    }
}

interface IBackgroundCopyCallback3Impl : IBackgroundCopyCallback2Impl {
    fun FileRangesTransferred(job: COpaquePointer?, file: COpaquePointer?, rangeCount: UInt, ranges: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98c97bd2u, 0xe32bu, 0x4ad8u, 0xa52895fd8b16bd42uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98c97bd2u, 0xe32bu, 0x4ad8u, 0xa52895fd8b16bd42uL), guidOf(0x659cdeacu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x97ea99c7u, 0x186u, 0x4ad4u, 0x8df9c5b4e0ed6b22uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback3Impl).JobTransferred(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback3Impl).JobError(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IBackgroundCopyCallback3Impl).JobModification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback3Impl).FileTransferred(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyCallback3Impl).FileRangesTransferred(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyError_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyError_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyError_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyError_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetError(pContext: CPointer<*>?, pCode: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyError_3(ptr, pContext, pCode))
    fun GetError(pContext: CValuesRef<*>?, pCode: CValuesRef<*>?): Int = memScoped { GetError(pContext?.getPointer(this), pCode?.getPointer(this)) }
    fun GetFile(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyError_4(ptr, pVal))
    fun GetFile(pVal: CValuesRef<*>?): Int = memScoped { GetFile(pVal?.getPointer(this)) }
    fun GetErrorDescription(LanguageId: UInt, pErrorDescription: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyError_5(ptr, LanguageId, pErrorDescription))
    fun GetErrorDescription(LanguageId: UInt, pErrorDescription: CValuesRef<*>?): Int = memScoped { GetErrorDescription(LanguageId, pErrorDescription?.getPointer(this)) }
    fun GetErrorContextDescription(LanguageId: UInt, pContextDescription: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyError_6(ptr, LanguageId, pContextDescription))
    fun GetErrorContextDescription(LanguageId: UInt, pContextDescription: CValuesRef<*>?): Int = memScoped { GetErrorContextDescription(LanguageId, pContextDescription?.getPointer(this)) }
    fun GetProtocol(pProtocol: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyError_7(ptr, pProtocol))
    fun GetProtocol(pProtocol: CValuesRef<*>?): Int = memScoped { GetProtocol(pProtocol?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19c613a0u, 0xfcb8u, 0x4f28u, 0x81ae897c3d078f81uL)
    }
}

interface IBackgroundCopyErrorImpl {
    fun GetError(pContext: COpaquePointer?, pCode: COpaquePointer?): Int
    fun GetFile(pVal: COpaquePointer?): Int
    fun GetErrorDescription(LanguageId: UInt, pErrorDescription: COpaquePointer?): Int
    fun GetErrorContextDescription(LanguageId: UInt, pContextDescription: COpaquePointer?): Int
    fun GetProtocol(pProtocol: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19c613a0u, 0xfcb8u, 0x4f28u, 0x81ae897c3d078f81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19c613a0u, 0xfcb8u, 0x4f28u, 0x81ae897c3d078f81uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyErrorImpl).GetError(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyErrorImpl).GetFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyErrorImpl).GetErrorDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyErrorImpl).GetErrorContextDescription(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyErrorImpl).GetProtocol(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyFile_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyFile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyFile_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyFile(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRemoteName(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile_3(ptr, pVal))
    fun GetRemoteName(pVal: CValuesRef<*>?): Int = memScoped { GetRemoteName(pVal?.getPointer(this)) }
    fun GetLocalName(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile_4(ptr, pVal))
    fun GetLocalName(pVal: CValuesRef<*>?): Int = memScoped { GetLocalName(pVal?.getPointer(this)) }
    fun GetProgress(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile_5(ptr, pVal))
    fun GetProgress(pVal: CValuesRef<*>?): Int = memScoped { GetProgress(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)
    }
}

interface IBackgroundCopyFileImpl {
    fun GetRemoteName(pVal: COpaquePointer?): Int
    fun GetLocalName(pVal: COpaquePointer?): Int
    fun GetProgress(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFileImpl).GetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFileImpl).GetLocalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFileImpl).GetProgress(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyFile2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyFile2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyFile2(ptr: COpaquePointer) : IBackgroundCopyFile(ptr) {
    fun GetFileRanges(RangeCount: CPointer<*>?, Ranges: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile2_6(ptr, RangeCount, Ranges))
    fun GetFileRanges(RangeCount: CValuesRef<*>?, Ranges: CValuesRef<*>?): Int = memScoped { GetFileRanges(RangeCount?.getPointer(this), Ranges?.getPointer(this)) }
    fun SetRemoteName(Val: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile2_7(ptr, Val))
    fun SetRemoteName(Val: CValuesRef<*>?): Int = memScoped { SetRemoteName(Val?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL)
    }
}

interface IBackgroundCopyFile2Impl : IBackgroundCopyFileImpl {
    fun GetFileRanges(RangeCount: COpaquePointer?, Ranges: COpaquePointer?): Int
    fun SetRemoteName(Val: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL), guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile2Impl).GetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile2Impl).GetLocalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile2Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile2Impl).GetFileRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile2Impl).SetRemoteName(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyFile3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyFile3_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundCopyFile3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyFile3_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyFile3(ptr: COpaquePointer) : IBackgroundCopyFile2(ptr) {
    fun GetTemporaryName(pFilename: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile3_8(ptr, pFilename))
    fun GetTemporaryName(pFilename: CValuesRef<*>?): Int = memScoped { GetTemporaryName(pFilename?.getPointer(this)) }
    fun SetValidationState(state: Int): Int = checkHresult(abiIBackgroundCopyFile3_9(ptr, state))
    fun GetValidationState(pState: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile3_10(ptr, pState))
    fun GetValidationState(pState: CValuesRef<*>?): Int = memScoped { GetValidationState(pState?.getPointer(this)) }
    fun IsDownloadedFromPeer(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile3_11(ptr, pVal))
    fun IsDownloadedFromPeer(pVal: CValuesRef<*>?): Int = memScoped { IsDownloadedFromPeer(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeaau, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IBackgroundCopyFile3Impl : IBackgroundCopyFile2Impl {
    fun GetTemporaryName(pFilename: COpaquePointer?): Int
    fun SetValidationState(state: Int): Int
    fun GetValidationState(pState: COpaquePointer?): Int
    fun IsDownloadedFromPeer(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeaau, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdeaau, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL), guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).GetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).GetLocalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).GetFileRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).SetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).GetTemporaryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyFile3Impl).SetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).GetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile3Impl).IsDownloadedFromPeer(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyFile4_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBackgroundCopyFile4(ptr: COpaquePointer) : IBackgroundCopyFile3(ptr) {
    fun GetPeerDownloadStats(pFromOrigin: CPointer<*>?, pFromPeers: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile4_12(ptr, pFromOrigin, pFromPeers))
    fun GetPeerDownloadStats(pFromOrigin: CValuesRef<*>?, pFromPeers: CValuesRef<*>?): Int = memScoped { GetPeerDownloadStats(pFromOrigin?.getPointer(this), pFromPeers?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef7e0655u, 0x7888u, 0x4960u, 0xb0e5730846e03492uL)
    }
}

interface IBackgroundCopyFile4Impl : IBackgroundCopyFile3Impl {
    fun GetPeerDownloadStats(pFromOrigin: COpaquePointer?, pFromPeers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef7e0655u, 0x7888u, 0x4960u, 0xb0e5730846e03492uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef7e0655u, 0x7888u, 0x4960u, 0xb0e5730846e03492uL), guidOf(0x659cdeaau, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL), guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetLocalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetFileRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).SetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetTemporaryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyFile4Impl).SetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).IsDownloadedFromPeer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile4Impl).GetPeerDownloadStats(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyFile5_13(self: COpaquePointer?, a0: Int, a1: CValue<BITS_FILE_PROPERTY_VALUE>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<BITS_FILE_PROPERTY_VALUE>())) }

private fun abiIBackgroundCopyFile5_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IBackgroundCopyFile5(ptr: COpaquePointer) : IBackgroundCopyFile4(ptr) {
    fun SetProperty(PropertyId: Int, PropertyValue: CValue<BITS_FILE_PROPERTY_VALUE>): Int = checkHresult(abiIBackgroundCopyFile5_13(ptr, PropertyId, PropertyValue))
    fun GetProperty(PropertyId: Int, PropertyValue: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile5_14(ptr, PropertyId, PropertyValue))
    fun GetProperty(PropertyId: Int, PropertyValue: CValuesRef<*>?): Int = memScoped { GetProperty(PropertyId, PropertyValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85c1657fu, 0xdafcu, 0x40e8u, 0x8834df18ea25717euL)
    }
}

interface IBackgroundCopyFile5Impl : IBackgroundCopyFile4Impl {
    fun GetProperty(PropertyId: Int, PropertyValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85c1657fu, 0xdafcu, 0x40e8u, 0x8834df18ea25717euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85c1657fu, 0xdafcu, 0x40e8u, 0x8834df18ea25717euL), guidOf(0xef7e0655u, 0x7888u, 0x4960u, 0xb0e5730846e03492uL), guidOf(0x659cdeaau, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL), guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetLocalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetFileRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).SetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetTemporaryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyFile5Impl).SetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).IsDownloadedFromPeer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetPeerDownloadStats(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile5Impl).GetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyFile6_15(self: COpaquePointer?, a0: ULong): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIBackgroundCopyFile6_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyFile6_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBackgroundCopyFile6(ptr: COpaquePointer) : IBackgroundCopyFile5(ptr) {
    fun UpdateDownloadPosition(offset: ULong): Int = checkHresult(abiIBackgroundCopyFile6_15(ptr, offset))
    fun RequestFileRanges(rangeCount: UInt, ranges: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile6_16(ptr, rangeCount, ranges))
    fun RequestFileRanges(rangeCount: UInt, ranges: CValuesRef<*>?): Int = memScoped { RequestFileRanges(rangeCount, ranges?.getPointer(this)) }
    fun GetFilledFileRanges(rangeCount: CPointer<*>?, ranges: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyFile6_17(ptr, rangeCount, ranges))
    fun GetFilledFileRanges(rangeCount: CValuesRef<*>?, ranges: CValuesRef<*>?): Int = memScoped { GetFilledFileRanges(rangeCount?.getPointer(this), ranges?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf6784f7u, 0xd677u, 0x49fdu, 0x9368cb47aee9d1aduL)
    }
}

interface IBackgroundCopyFile6Impl : IBackgroundCopyFile5Impl {
    fun UpdateDownloadPosition(offset: ULong): Int
    fun RequestFileRanges(rangeCount: UInt, ranges: COpaquePointer?): Int
    fun GetFilledFileRanges(rangeCount: COpaquePointer?, ranges: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf6784f7u, 0xd677u, 0x49fdu, 0x9368cb47aee9d1aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf6784f7u, 0xd677u, 0x49fdu, 0x9368cb47aee9d1aduL), guidOf(0x85c1657fu, 0xdafcu, 0x40e8u, 0x8834df18ea25717euL), guidOf(0xef7e0655u, 0x7888u, 0x4960u, 0xb0e5730846e03492uL), guidOf(0x659cdeaau, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x83e81b93u, 0x873u, 0x474du, 0x8a8cf2018b1a939cuL), guidOf(0x1b7bd23u, 0xfb88u, 0x4a77u, 0x84905891d3e4653auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetLocalName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetFileRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).SetRemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetTemporaryName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyFile6Impl).SetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetValidationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).IsDownloadedFromPeer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetPeerDownloadStats(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IBackgroundCopyFile6Impl).UpdateDownloadPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).RequestFileRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyFile6Impl).GetFilledFileRanges(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyGroup_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBackgroundCopyGroup_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBackgroundCopyGroup_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyGroup_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyGroup_7(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIBackgroundCopyGroup_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyGroup_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyGroup_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyGroup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyGroup_13(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIBackgroundCopyGroup_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyGroup_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyGroup_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyGroup_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBackgroundCopyGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProp(propID: Int, pvarVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_3(ptr, propID, pvarVal))
    fun GetProp(propID: Int, pvarVal: CValuesRef<*>?): Int = memScoped { GetProp(propID, pvarVal?.getPointer(this)) }
    fun SetProp(propID: Int, pvarVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_4(ptr, propID, pvarVal))
    fun SetProp(propID: Int, pvarVal: CValuesRef<*>?): Int = memScoped { SetProp(propID, pvarVal?.getPointer(this)) }
    fun GetProgress(dwFlags: UInt, pdwProgress: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_5(ptr, dwFlags, pdwProgress))
    fun GetProgress(dwFlags: UInt, pdwProgress: CValuesRef<*>?): Int = memScoped { GetProgress(dwFlags, pdwProgress?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?, pdwJobIndex: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_6(ptr, pdwStatus, pdwJobIndex))
    fun GetStatus(pdwStatus: CValuesRef<*>?, pdwJobIndex: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this), pdwJobIndex?.getPointer(this)) }
    fun GetJob(jobID: CValue<GUID>, ppJob: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_7(ptr, jobID, ppJob))
    fun GetJob(jobID: CValue<GUID>, ppJob: CValuesRef<*>?): Int = memScoped { GetJob(jobID, ppJob?.getPointer(this)) }
    fun SuspendGroup(): Int = checkHresult(abiIBackgroundCopyGroup_8(ptr))
    fun ResumeGroup(): Int = checkHresult(abiIBackgroundCopyGroup_9(ptr))
    fun CancelGroup(): Int = checkHresult(abiIBackgroundCopyGroup_10(ptr))
    fun get_Size(pdwSize: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_11(ptr, pdwSize))
    fun get_Size(pdwSize: CValuesRef<*>?): Int = memScoped { get_Size(pdwSize?.getPointer(this)) }
    fun get_GroupID(pguidGroupID: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_12(ptr, pguidGroupID))
    fun get_GroupID(pguidGroupID: CValuesRef<*>?): Int = memScoped { get_GroupID(pguidGroupID?.getPointer(this)) }
    fun CreateJob(guidJobID: CValue<GUID>, ppJob: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_13(ptr, guidJobID, ppJob))
    fun CreateJob(guidJobID: CValue<GUID>, ppJob: CValuesRef<*>?): Int = memScoped { CreateJob(guidJobID, ppJob?.getPointer(this)) }
    fun EnumJobs(dwFlags: UInt, ppEnumJobs: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_14(ptr, dwFlags, ppEnumJobs))
    fun EnumJobs(dwFlags: UInt, ppEnumJobs: CValuesRef<*>?): Int = memScoped { EnumJobs(dwFlags, ppEnumJobs?.getPointer(this)) }
    fun SwitchToForeground(): Int = checkHresult(abiIBackgroundCopyGroup_15(ptr))
    fun QueryNewJobInterface(iid: CPointer<*>?, pUnk: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_16(ptr, iid, pUnk))
    fun QueryNewJobInterface(iid: CValuesRef<*>?, pUnk: CValuesRef<*>?): Int = memScoped { QueryNewJobInterface(iid?.getPointer(this), pUnk?.getPointer(this)) }
    fun SetNotificationPointer(iid: CPointer<*>?, pUnk: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyGroup_17(ptr, iid, pUnk))
    fun SetNotificationPointer(iid: CValuesRef<*>?, pUnk: CValuesRef<*>?): Int = memScoped { SetNotificationPointer(iid?.getPointer(this), pUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ded80a7u, 0x53eau, 0x424fu, 0x8a0417fea9adc4f5uL)
    }
}

interface IBackgroundCopyGroupImpl {
    fun GetProp(propID: Int, pvarVal: COpaquePointer?): Int
    fun SetProp(propID: Int, pvarVal: COpaquePointer?): Int
    fun GetProgress(dwFlags: UInt, pdwProgress: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?, pdwJobIndex: COpaquePointer?): Int
    fun SuspendGroup(): Int
    fun ResumeGroup(): Int
    fun CancelGroup(): Int
    fun get_Size(pdwSize: COpaquePointer?): Int
    fun get_GroupID(pguidGroupID: COpaquePointer?): Int
    fun EnumJobs(dwFlags: UInt, ppEnumJobs: COpaquePointer?): Int
    fun SwitchToForeground(): Int
    fun QueryNewJobInterface(iid: COpaquePointer?, pUnk: COpaquePointer?): Int
    fun SetNotificationPointer(iid: COpaquePointer?, pUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ded80a7u, 0x53eau, 0x424fu, 0x8a0417fea9adc4f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ded80a7u, 0x53eau, 0x424fu, 0x8a0417fea9adc4f5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).GetProp(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).SetProp(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).GetProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).GetStatus(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).SuspendGroup() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).ResumeGroup() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).CancelGroup() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).get_GroupID(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).EnumJobs(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).SwitchToForeground() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).QueryNewJobInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyGroupImpl).SetNotificationPointer(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJob_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyJob_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyJob_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJob_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJob_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJob_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJob_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundCopyJob_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_23(self: COpaquePointer?, a0: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJob_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_27(self: COpaquePointer?, a0: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJob_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_29(self: COpaquePointer?, a0: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJob_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob_32(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIBackgroundCopyJob_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIBackgroundCopyJob_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IBackgroundCopyJob(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddFileSet(cFileCount: UInt, pFileSet: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_3(ptr, cFileCount, pFileSet))
    fun AddFileSet(cFileCount: UInt, pFileSet: CValuesRef<*>?): Int = memScoped { AddFileSet(cFileCount, pFileSet?.getPointer(this)) }
    fun AddFile(RemoteUrl: CPointer<*>?, LocalName: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_4(ptr, RemoteUrl, LocalName))
    fun AddFile(RemoteUrl: CValuesRef<*>?, LocalName: CValuesRef<*>?): Int = memScoped { AddFile(RemoteUrl?.getPointer(this), LocalName?.getPointer(this)) }
    fun EnumFiles(pEnum: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_5(ptr, pEnum))
    fun EnumFiles(pEnum: CValuesRef<*>?): Int = memScoped { EnumFiles(pEnum?.getPointer(this)) }
    fun Suspend(): Int = checkHresult(abiIBackgroundCopyJob_6(ptr))
    fun Resume(): Int = checkHresult(abiIBackgroundCopyJob_7(ptr))
    fun Cancel(): Int = checkHresult(abiIBackgroundCopyJob_8(ptr))
    fun Complete(): Int = checkHresult(abiIBackgroundCopyJob_9(ptr))
    fun GetId(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_10(ptr, pVal))
    fun GetId(pVal: CValuesRef<*>?): Int = memScoped { GetId(pVal?.getPointer(this)) }
    fun GetType(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_11(ptr, pVal))
    fun GetType(pVal: CValuesRef<*>?): Int = memScoped { GetType(pVal?.getPointer(this)) }
    fun GetProgress(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_12(ptr, pVal))
    fun GetProgress(pVal: CValuesRef<*>?): Int = memScoped { GetProgress(pVal?.getPointer(this)) }
    fun GetTimes(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_13(ptr, pVal))
    fun GetTimes(pVal: CValuesRef<*>?): Int = memScoped { GetTimes(pVal?.getPointer(this)) }
    fun GetState(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_14(ptr, pVal))
    fun GetState(pVal: CValuesRef<*>?): Int = memScoped { GetState(pVal?.getPointer(this)) }
    fun GetError(ppError: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_15(ptr, ppError))
    fun GetError(ppError: CValuesRef<*>?): Int = memScoped { GetError(ppError?.getPointer(this)) }
    fun GetOwner(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_16(ptr, pVal))
    fun GetOwner(pVal: CValuesRef<*>?): Int = memScoped { GetOwner(pVal?.getPointer(this)) }
    fun SetDisplayName(Val: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_17(ptr, Val))
    fun SetDisplayName(Val: CValuesRef<*>?): Int = memScoped { SetDisplayName(Val?.getPointer(this)) }
    fun GetDisplayName(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_18(ptr, pVal))
    fun GetDisplayName(pVal: CValuesRef<*>?): Int = memScoped { GetDisplayName(pVal?.getPointer(this)) }
    fun SetDescription(Val: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_19(ptr, Val))
    fun SetDescription(Val: CValuesRef<*>?): Int = memScoped { SetDescription(Val?.getPointer(this)) }
    fun GetDescription(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_20(ptr, pVal))
    fun GetDescription(pVal: CValuesRef<*>?): Int = memScoped { GetDescription(pVal?.getPointer(this)) }
    fun SetPriority(Val: Int): Int = checkHresult(abiIBackgroundCopyJob_21(ptr, Val))
    fun GetPriority(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_22(ptr, pVal))
    fun GetPriority(pVal: CValuesRef<*>?): Int = memScoped { GetPriority(pVal?.getPointer(this)) }
    fun SetNotifyFlags(Val: UInt): Int = checkHresult(abiIBackgroundCopyJob_23(ptr, Val))
    fun GetNotifyFlags(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_24(ptr, pVal))
    fun GetNotifyFlags(pVal: CValuesRef<*>?): Int = memScoped { GetNotifyFlags(pVal?.getPointer(this)) }
    fun SetNotifyInterface(Val: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_25(ptr, Val))
    fun SetNotifyInterface(Val: CValuesRef<*>?): Int = memScoped { SetNotifyInterface(Val?.getPointer(this)) }
    fun GetNotifyInterface(pVal: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_26(ptr, pVal))
    fun GetNotifyInterface(pVal: CValuesRef<*>?): Int = memScoped { GetNotifyInterface(pVal?.getPointer(this)) }
    fun SetMinimumRetryDelay(Seconds: UInt): Int = checkHresult(abiIBackgroundCopyJob_27(ptr, Seconds))
    fun GetMinimumRetryDelay(Seconds: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_28(ptr, Seconds))
    fun GetMinimumRetryDelay(Seconds: CValuesRef<*>?): Int = memScoped { GetMinimumRetryDelay(Seconds?.getPointer(this)) }
    fun SetNoProgressTimeout(Seconds: UInt): Int = checkHresult(abiIBackgroundCopyJob_29(ptr, Seconds))
    fun GetNoProgressTimeout(Seconds: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_30(ptr, Seconds))
    fun GetNoProgressTimeout(Seconds: CValuesRef<*>?): Int = memScoped { GetNoProgressTimeout(Seconds?.getPointer(this)) }
    fun GetErrorCount(Errors: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_31(ptr, Errors))
    fun GetErrorCount(Errors: CValuesRef<*>?): Int = memScoped { GetErrorCount(Errors?.getPointer(this)) }
    fun SetProxySettings(ProxyUsage: Int, ProxyList: CPointer<*>?, ProxyBypassList: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_32(ptr, ProxyUsage, ProxyList, ProxyBypassList))
    fun SetProxySettings(ProxyUsage: Int, ProxyList: CValuesRef<*>?, ProxyBypassList: CValuesRef<*>?): Int = memScoped { SetProxySettings(ProxyUsage, ProxyList?.getPointer(this), ProxyBypassList?.getPointer(this)) }
    fun GetProxySettings(pProxyUsage: CPointer<*>?, pProxyList: CPointer<*>?, pProxyBypassList: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob_33(ptr, pProxyUsage, pProxyList, pProxyBypassList))
    fun GetProxySettings(pProxyUsage: CValuesRef<*>?, pProxyList: CValuesRef<*>?, pProxyBypassList: CValuesRef<*>?): Int = memScoped { GetProxySettings(pProxyUsage?.getPointer(this), pProxyList?.getPointer(this), pProxyBypassList?.getPointer(this)) }
    fun TakeOwnership(): Int = checkHresult(abiIBackgroundCopyJob_34(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)
    }
}

interface IBackgroundCopyJobImpl {
    fun AddFileSet(cFileCount: UInt, pFileSet: COpaquePointer?): Int
    fun AddFile(RemoteUrl: COpaquePointer?, LocalName: COpaquePointer?): Int
    fun EnumFiles(pEnum: COpaquePointer?): Int
    fun Suspend(): Int
    fun Resume(): Int
    fun Cancel(): Int
    fun Complete(): Int
    fun GetId(pVal: COpaquePointer?): Int
    fun GetType(pVal: COpaquePointer?): Int
    fun GetProgress(pVal: COpaquePointer?): Int
    fun GetTimes(pVal: COpaquePointer?): Int
    fun GetState(pVal: COpaquePointer?): Int
    fun GetError(ppError: COpaquePointer?): Int
    fun GetOwner(pVal: COpaquePointer?): Int
    fun SetDisplayName(Val: COpaquePointer?): Int
    fun GetDisplayName(pVal: COpaquePointer?): Int
    fun SetDescription(Val: COpaquePointer?): Int
    fun GetDescription(pVal: COpaquePointer?): Int
    fun SetPriority(Val: Int): Int
    fun GetPriority(pVal: COpaquePointer?): Int
    fun SetNotifyFlags(Val: UInt): Int
    fun GetNotifyFlags(pVal: COpaquePointer?): Int
    fun SetNotifyInterface(Val: COpaquePointer?): Int
    fun GetNotifyInterface(pVal: COpaquePointer?): Int
    fun SetMinimumRetryDelay(Seconds: UInt): Int
    fun GetMinimumRetryDelay(Seconds: COpaquePointer?): Int
    fun SetNoProgressTimeout(Seconds: UInt): Int
    fun GetNoProgressTimeout(Seconds: COpaquePointer?): Int
    fun GetErrorCount(Errors: COpaquePointer?): Int
    fun SetProxySettings(ProxyUsage: Int, ProxyList: COpaquePointer?, ProxyBypassList: COpaquePointer?): Int
    fun GetProxySettings(pProxyUsage: COpaquePointer?, pProxyList: COpaquePointer?, pProxyBypassList: COpaquePointer?): Int
    fun TakeOwnership(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).AddFileSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).EnumFiles(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).Complete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyJobImpl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJobImpl).SetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).SetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJobImpl).SetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJobImpl).SetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetErrorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).SetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).GetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobImpl).TakeOwnership() } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJob1_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJob1_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyJob1_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIBackgroundCopyJob1_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyJob1_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyJob1_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob1_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJob1_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyJob1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CancelJob(): Int = checkHresult(abiIBackgroundCopyJob1_3(ptr))
    fun GetProgress(dwFlags: UInt, pdwProgress: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob1_4(ptr, dwFlags, pdwProgress))
    fun GetProgress(dwFlags: UInt, pdwProgress: CValuesRef<*>?): Int = memScoped { GetProgress(dwFlags, pdwProgress?.getPointer(this)) }
    fun GetStatus(pdwStatus: CPointer<*>?, pdwWin32Result: CPointer<*>?, pdwTransportResult: CPointer<*>?, pdwNumOfRetries: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob1_5(ptr, pdwStatus, pdwWin32Result, pdwTransportResult, pdwNumOfRetries))
    fun GetStatus(pdwStatus: CValuesRef<*>?, pdwWin32Result: CValuesRef<*>?, pdwTransportResult: CValuesRef<*>?, pdwNumOfRetries: CValuesRef<*>?): Int = memScoped { GetStatus(pdwStatus?.getPointer(this), pdwWin32Result?.getPointer(this), pdwTransportResult?.getPointer(this), pdwNumOfRetries?.getPointer(this)) }
    fun AddFiles(cFileCount: UInt, ppFileSet: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob1_6(ptr, cFileCount, ppFileSet))
    fun AddFiles(cFileCount: UInt, ppFileSet: CValuesRef<*>?): Int = memScoped { AddFiles(cFileCount, ppFileSet?.getPointer(this)) }
    fun GetFile(cFileIndex: UInt, pFileInfo: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob1_7(ptr, cFileIndex, pFileInfo))
    fun GetFile(cFileIndex: UInt, pFileInfo: CValuesRef<*>?): Int = memScoped { GetFile(cFileIndex, pFileInfo?.getPointer(this)) }
    fun GetFileCount(pdwFileCount: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob1_8(ptr, pdwFileCount))
    fun GetFileCount(pdwFileCount: CValuesRef<*>?): Int = memScoped { GetFileCount(pdwFileCount?.getPointer(this)) }
    fun SwitchToForeground(): Int = checkHresult(abiIBackgroundCopyJob1_9(ptr))
    fun get_JobID(pguidJobID: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob1_10(ptr, pguidJobID))
    fun get_JobID(pguidJobID: CValuesRef<*>?): Int = memScoped { get_JobID(pguidJobID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f5553cu, 0x2031u, 0x4629u, 0xbb182645a6970947uL)
    }
}

interface IBackgroundCopyJob1Impl {
    fun CancelJob(): Int
    fun GetProgress(dwFlags: UInt, pdwProgress: COpaquePointer?): Int
    fun GetStatus(pdwStatus: COpaquePointer?, pdwWin32Result: COpaquePointer?, pdwTransportResult: COpaquePointer?, pdwNumOfRetries: COpaquePointer?): Int
    fun AddFiles(cFileCount: UInt, ppFileSet: COpaquePointer?): Int
    fun GetFile(cFileIndex: UInt, pFileInfo: COpaquePointer?): Int
    fun GetFileCount(pdwFileCount: COpaquePointer?): Int
    fun SwitchToForeground(): Int
    fun get_JobID(pguidJobID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f5553cu, 0x2031u, 0x4629u, 0xbb182645a6970947uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59f5553cu, 0x2031u, 0x4629u, 0xbb182645a6970947uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).CancelJob() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).GetProgress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).GetStatus(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).AddFiles(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).GetFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).GetFileCount(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).SwitchToForeground() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob1Impl).get_JobID(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJob2_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyJob2_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyJob2_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob2_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyJob2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob2_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob2_42(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IBackgroundCopyJob2(ptr: COpaquePointer) : IBackgroundCopyJob(ptr) {
    fun SetNotifyCmdLine(Program: CPointer<*>?, Parameters: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_35(ptr, Program, Parameters))
    fun SetNotifyCmdLine(Program: CValuesRef<*>?, Parameters: CValuesRef<*>?): Int = memScoped { SetNotifyCmdLine(Program?.getPointer(this), Parameters?.getPointer(this)) }
    fun GetNotifyCmdLine(pProgram: CPointer<*>?, pParameters: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_36(ptr, pProgram, pParameters))
    fun GetNotifyCmdLine(pProgram: CValuesRef<*>?, pParameters: CValuesRef<*>?): Int = memScoped { GetNotifyCmdLine(pProgram?.getPointer(this), pParameters?.getPointer(this)) }
    fun GetReplyProgress(pProgress: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_37(ptr, pProgress))
    fun GetReplyProgress(pProgress: CValuesRef<*>?): Int = memScoped { GetReplyProgress(pProgress?.getPointer(this)) }
    fun GetReplyData(ppBuffer: CPointer<*>?, pLength: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_38(ptr, ppBuffer, pLength))
    fun GetReplyData(ppBuffer: CValuesRef<*>?, pLength: CValuesRef<*>?): Int = memScoped { GetReplyData(ppBuffer?.getPointer(this), pLength?.getPointer(this)) }
    fun SetReplyFileName(ReplyFileName: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_39(ptr, ReplyFileName))
    fun SetReplyFileName(ReplyFileName: CValuesRef<*>?): Int = memScoped { SetReplyFileName(ReplyFileName?.getPointer(this)) }
    fun GetReplyFileName(pReplyFileName: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_40(ptr, pReplyFileName))
    fun GetReplyFileName(pReplyFileName: CValuesRef<*>?): Int = memScoped { GetReplyFileName(pReplyFileName?.getPointer(this)) }
    fun SetCredentials(credentials: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob2_41(ptr, credentials))
    fun SetCredentials(credentials: CValuesRef<*>?): Int = memScoped { SetCredentials(credentials?.getPointer(this)) }
    fun RemoveCredentials(Target: Int, Scheme: Int): Int = checkHresult(abiIBackgroundCopyJob2_42(ptr, Target, Scheme))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54b50739u, 0x686fu, 0x45ebu, 0x9dffd6a9a0faa9afuL)
    }
}

interface IBackgroundCopyJob2Impl : IBackgroundCopyJobImpl {
    fun SetNotifyCmdLine(Program: COpaquePointer?, Parameters: COpaquePointer?): Int
    fun GetNotifyCmdLine(pProgram: COpaquePointer?, pParameters: COpaquePointer?): Int
    fun GetReplyProgress(pProgress: COpaquePointer?): Int
    fun GetReplyData(ppBuffer: COpaquePointer?, pLength: COpaquePointer?): Int
    fun SetReplyFileName(ReplyFileName: COpaquePointer?): Int
    fun GetReplyFileName(pReplyFileName: COpaquePointer?): Int
    fun SetCredentials(credentials: COpaquePointer?): Int
    fun RemoveCredentials(Target: Int, Scheme: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54b50739u, 0x686fu, 0x45ebu, 0x9dffd6a9a0faa9afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54b50739u, 0x686fu, 0x45ebu, 0x9dffd6a9a0faa9afuL), guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).AddFileSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).EnumFiles(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).Complete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetErrorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).TakeOwnership() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetReplyProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetReplyData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).GetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob2Impl).SetCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IBackgroundCopyJob2Impl).RemoveCredentials(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJob3_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyJob3_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIBackgroundCopyJob3_45(self: COpaquePointer?, a0: UInt): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJob3_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyJob3(ptr: COpaquePointer) : IBackgroundCopyJob2(ptr) {
    fun ReplaceRemotePrefix(OldPrefix: CPointer<*>?, NewPrefix: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob3_43(ptr, OldPrefix, NewPrefix))
    fun ReplaceRemotePrefix(OldPrefix: CValuesRef<*>?, NewPrefix: CValuesRef<*>?): Int = memScoped { ReplaceRemotePrefix(OldPrefix?.getPointer(this), NewPrefix?.getPointer(this)) }
    fun AddFileWithRanges(RemoteUrl: CPointer<*>?, LocalName: CPointer<*>?, RangeCount: UInt, Ranges: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob3_44(ptr, RemoteUrl, LocalName, RangeCount, Ranges))
    fun AddFileWithRanges(RemoteUrl: CValuesRef<*>?, LocalName: CValuesRef<*>?, RangeCount: UInt, Ranges: CValuesRef<*>?): Int = memScoped { AddFileWithRanges(RemoteUrl?.getPointer(this), LocalName?.getPointer(this), RangeCount, Ranges?.getPointer(this)) }
    fun SetFileACLFlags(Flags: UInt): Int = checkHresult(abiIBackgroundCopyJob3_45(ptr, Flags))
    fun GetFileACLFlags(Flags: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob3_46(ptr, Flags))
    fun GetFileACLFlags(Flags: CValuesRef<*>?): Int = memScoped { GetFileACLFlags(Flags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x443c8934u, 0x90ffu, 0x48edu, 0xbcde26f5c7450042uL)
    }
}

interface IBackgroundCopyJob3Impl : IBackgroundCopyJob2Impl {
    fun ReplaceRemotePrefix(OldPrefix: COpaquePointer?, NewPrefix: COpaquePointer?): Int
    fun AddFileWithRanges(RemoteUrl: COpaquePointer?, LocalName: COpaquePointer?, RangeCount: UInt, Ranges: COpaquePointer?): Int
    fun SetFileACLFlags(Flags: UInt): Int
    fun GetFileACLFlags(Flags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x443c8934u, 0x90ffu, 0x48edu, 0xbcde26f5c7450042uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x443c8934u, 0x90ffu, 0x48edu, 0xbcde26f5c7450042uL), guidOf(0x54b50739u, 0x686fu, 0x45ebu, 0x9dffd6a9a0faa9afuL), guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).AddFileSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).EnumFiles(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).Complete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetErrorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).TakeOwnership() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetReplyProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetReplyData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IBackgroundCopyJob3Impl).RemoveCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).ReplaceRemotePrefix(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).AddFileWithRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob3Impl).SetFileACLFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob3Impl).GetFileACLFlags(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJob4_47(self: COpaquePointer?, a0: UInt): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJob4_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob4_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob4_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJob4_51(self: COpaquePointer?, a0: UInt): Int = method(self, 51).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJob4_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyJob4(ptr: COpaquePointer) : IBackgroundCopyJob3(ptr) {
    fun SetPeerCachingFlags(Flags: UInt): Int = checkHresult(abiIBackgroundCopyJob4_47(ptr, Flags))
    fun GetPeerCachingFlags(pFlags: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob4_48(ptr, pFlags))
    fun GetPeerCachingFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetPeerCachingFlags(pFlags?.getPointer(this)) }
    fun GetOwnerIntegrityLevel(pLevel: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob4_49(ptr, pLevel))
    fun GetOwnerIntegrityLevel(pLevel: CValuesRef<*>?): Int = memScoped { GetOwnerIntegrityLevel(pLevel?.getPointer(this)) }
    fun GetOwnerElevationState(pElevated: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob4_50(ptr, pElevated))
    fun GetOwnerElevationState(pElevated: CValuesRef<*>?): Int = memScoped { GetOwnerElevationState(pElevated?.getPointer(this)) }
    fun SetMaximumDownloadTime(Timeout: UInt): Int = checkHresult(abiIBackgroundCopyJob4_51(ptr, Timeout))
    fun GetMaximumDownloadTime(pTimeout: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob4_52(ptr, pTimeout))
    fun GetMaximumDownloadTime(pTimeout: CValuesRef<*>?): Int = memScoped { GetMaximumDownloadTime(pTimeout?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeaeu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IBackgroundCopyJob4Impl : IBackgroundCopyJob3Impl {
    fun SetPeerCachingFlags(Flags: UInt): Int
    fun GetPeerCachingFlags(pFlags: COpaquePointer?): Int
    fun GetOwnerIntegrityLevel(pLevel: COpaquePointer?): Int
    fun GetOwnerElevationState(pElevated: COpaquePointer?): Int
    fun SetMaximumDownloadTime(Timeout: UInt): Int
    fun GetMaximumDownloadTime(pTimeout: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeaeu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdeaeu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x443c8934u, 0x90ffu, 0x48edu, 0xbcde26f5c7450042uL), guidOf(0x54b50739u, 0x686fu, 0x45ebu, 0x9dffd6a9a0faa9afuL), guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).AddFileSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).EnumFiles(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).Complete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetErrorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).TakeOwnership() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetReplyProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetReplyData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IBackgroundCopyJob4Impl).RemoveCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).ReplaceRemotePrefix(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).AddFileWithRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetFileACLFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetFileACLFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetPeerCachingFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetPeerCachingFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetOwnerIntegrityLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetOwnerElevationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob4Impl).SetMaximumDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob4Impl).GetMaximumDownloadTime(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJob5_53(self: COpaquePointer?, a0: Int, a1: CValue<BITS_JOB_PROPERTY_VALUE>): Int = memScoped { method(self, 53).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<BITS_JOB_PROPERTY_VALUE>())) }

private fun abiIBackgroundCopyJob5_54(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IBackgroundCopyJob5(ptr: COpaquePointer) : IBackgroundCopyJob4(ptr) {
    fun SetProperty(PropertyId: Int, PropertyValue: CValue<BITS_JOB_PROPERTY_VALUE>): Int = checkHresult(abiIBackgroundCopyJob5_53(ptr, PropertyId, PropertyValue))
    fun GetProperty(PropertyId: Int, PropertyValue: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJob5_54(ptr, PropertyId, PropertyValue))
    fun GetProperty(PropertyId: Int, PropertyValue: CValuesRef<*>?): Int = memScoped { GetProperty(PropertyId, PropertyValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe847030cu, 0xbbbau, 0x4657u, 0xaf6d484aa42bf1feuL)
    }
}

interface IBackgroundCopyJob5Impl : IBackgroundCopyJob4Impl {
    fun GetProperty(PropertyId: Int, PropertyValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe847030cu, 0xbbbau, 0x4657u, 0xaf6d484aa42bf1feuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe847030cu, 0xbbbau, 0x4657u, 0xaf6d484aa42bf1feuL), guidOf(0x659cdeaeu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL), guidOf(0x443c8934u, 0x90ffu, 0x48edu, 0xbcde26f5c7450042uL), guidOf(0x54b50739u, 0x686fu, 0x45ebu, 0x9dffd6a9a0faa9afuL), guidOf(0x37668d37u, 0x507eu, 0x4160u, 0x931626306d150b12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).AddFileSet(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).AddFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).EnumFiles(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).Suspend() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).Cancel() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).Complete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetTimes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetPriority(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetNotifyFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetNotifyInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetMinimumRetryDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetNoProgressTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetErrorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetProxySettings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).TakeOwnership() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetNotifyCmdLine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetReplyProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetReplyData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetReplyFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetCredentials(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IBackgroundCopyJob5Impl).RemoveCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).ReplaceRemotePrefix(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).AddFileWithRanges(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetFileACLFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetFileACLFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetPeerCachingFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetPeerCachingFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetOwnerIntegrityLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetOwnerElevationState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJob5Impl).SetMaximumDownloadTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetMaximumDownloadTime(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJob5Impl).GetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJobHttpOptions_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIBackgroundCopyJobHttpOptions_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIBackgroundCopyJobHttpOptions_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundCopyJobHttpOptions_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIBackgroundCopyJobHttpOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJobHttpOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJobHttpOptions_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBackgroundCopyJobHttpOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyJobHttpOptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetClientCertificateByID(StoreLocation: Int, StoreName: CPointer<*>?, pCertHashBlob: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_3(ptr, StoreLocation, StoreName, pCertHashBlob))
    fun SetClientCertificateByID(StoreLocation: Int, StoreName: CValuesRef<*>?, pCertHashBlob: CValuesRef<*>?): Int = memScoped { SetClientCertificateByID(StoreLocation, StoreName?.getPointer(this), pCertHashBlob?.getPointer(this)) }
    fun SetClientCertificateByName(StoreLocation: Int, StoreName: CPointer<*>?, SubjectName: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_4(ptr, StoreLocation, StoreName, SubjectName))
    fun SetClientCertificateByName(StoreLocation: Int, StoreName: CValuesRef<*>?, SubjectName: CValuesRef<*>?): Int = memScoped { SetClientCertificateByName(StoreLocation, StoreName?.getPointer(this), SubjectName?.getPointer(this)) }
    fun RemoveClientCertificate(): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_5(ptr))
    fun GetClientCertificate(pStoreLocation: CPointer<*>?, pStoreName: CPointer<*>?, ppCertHashBlob: CPointer<*>?, pSubjectName: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_6(ptr, pStoreLocation, pStoreName, ppCertHashBlob, pSubjectName))
    fun GetClientCertificate(pStoreLocation: CValuesRef<*>?, pStoreName: CValuesRef<*>?, ppCertHashBlob: CValuesRef<*>?, pSubjectName: CValuesRef<*>?): Int = memScoped { GetClientCertificate(pStoreLocation?.getPointer(this), pStoreName?.getPointer(this), ppCertHashBlob?.getPointer(this), pSubjectName?.getPointer(this)) }
    fun SetCustomHeaders(RequestHeaders: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_7(ptr, RequestHeaders))
    fun SetCustomHeaders(RequestHeaders: CValuesRef<*>?): Int = memScoped { SetCustomHeaders(RequestHeaders?.getPointer(this)) }
    fun GetCustomHeaders(pRequestHeaders: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_8(ptr, pRequestHeaders))
    fun GetCustomHeaders(pRequestHeaders: CValuesRef<*>?): Int = memScoped { GetCustomHeaders(pRequestHeaders?.getPointer(this)) }
    fun SetSecurityFlags(Flags: UInt): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_9(ptr, Flags))
    fun GetSecurityFlags(pFlags: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions_10(ptr, pFlags))
    fun GetSecurityFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetSecurityFlags(pFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1bd1079u, 0x9f01u, 0x4bdcu, 0x8036f09b70095066uL)
    }
}

interface IBackgroundCopyJobHttpOptionsImpl {
    fun SetClientCertificateByID(StoreLocation: Int, StoreName: COpaquePointer?, pCertHashBlob: COpaquePointer?): Int
    fun SetClientCertificateByName(StoreLocation: Int, StoreName: COpaquePointer?, SubjectName: COpaquePointer?): Int
    fun RemoveClientCertificate(): Int
    fun GetClientCertificate(pStoreLocation: COpaquePointer?, pStoreName: COpaquePointer?, ppCertHashBlob: COpaquePointer?, pSubjectName: COpaquePointer?): Int
    fun SetCustomHeaders(RequestHeaders: COpaquePointer?): Int
    fun GetCustomHeaders(pRequestHeaders: COpaquePointer?): Int
    fun SetSecurityFlags(Flags: UInt): Int
    fun GetSecurityFlags(pFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1bd1079u, 0x9f01u, 0x4bdcu, 0x8036f09b70095066uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1bd1079u, 0x9f01u, 0x4bdcu, 0x8036f09b70095066uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).SetClientCertificateByID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).SetClientCertificateByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).RemoveClientCertificate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).GetClientCertificate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).SetCustomHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).GetCustomHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).SetSecurityFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptionsImpl).GetSecurityFlags(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJobHttpOptions2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJobHttpOptions2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBackgroundCopyJobHttpOptions2(ptr: COpaquePointer) : IBackgroundCopyJobHttpOptions(ptr) {
    fun SetHttpMethod(method0: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions2_11(ptr, method0))
    fun SetHttpMethod(method0: CValuesRef<*>?): Int = memScoped { SetHttpMethod(method0?.getPointer(this)) }
    fun GetHttpMethod(method0: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions2_12(ptr, method0))
    fun GetHttpMethod(method0: CValuesRef<*>?): Int = memScoped { GetHttpMethod(method0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb591a192u, 0xa405u, 0x4fc3u, 0x83234c5c542578fcuL)
    }
}

interface IBackgroundCopyJobHttpOptions2Impl : IBackgroundCopyJobHttpOptionsImpl {
    fun SetHttpMethod(method0: COpaquePointer?): Int
    fun GetHttpMethod(method0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb591a192u, 0xa405u, 0x4fc3u, 0x83234c5c542578fcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb591a192u, 0xa405u, 0x4fc3u, 0x83234c5c542578fcuL), guidOf(0xf1bd1079u, 0x9f01u, 0x4bdcu, 0x8036f09b70095066uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).SetClientCertificateByID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).SetClientCertificateByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).RemoveClientCertificate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).GetClientCertificate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).SetCustomHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).GetCustomHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).SetSecurityFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).GetSecurityFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).SetHttpMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions2Impl).GetHttpMethod(a0) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyJobHttpOptions3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundCopyJobHttpOptions3_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IBackgroundCopyJobHttpOptions3(ptr: COpaquePointer) : IBackgroundCopyJobHttpOptions2(ptr) {
    fun SetServerCertificateValidationInterface(certValidationCallback: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyJobHttpOptions3_13(ptr, certValidationCallback))
    fun SetServerCertificateValidationInterface(certValidationCallback: CValuesRef<*>?): Int = memScoped { SetServerCertificateValidationInterface(certValidationCallback?.getPointer(this)) }
    fun MakeCustomHeadersWriteOnly(): Int = checkHresult(abiIBackgroundCopyJobHttpOptions3_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a9263d3u, 0xfd4cu, 0x4edau, 0x9b2830132a4d4e3cuL)
    }
}

interface IBackgroundCopyJobHttpOptions3Impl : IBackgroundCopyJobHttpOptions2Impl {
    fun SetServerCertificateValidationInterface(certValidationCallback: COpaquePointer?): Int
    fun MakeCustomHeadersWriteOnly(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a9263d3u, 0xfd4cu, 0x4edau, 0x9b2830132a4d4e3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a9263d3u, 0xfd4cu, 0x4edau, 0x9b2830132a4d4e3cuL), guidOf(0xb591a192u, 0xa405u, 0x4fc3u, 0x83234c5c542578fcuL), guidOf(0xf1bd1079u, 0x9f01u, 0x4bdcu, 0x8036f09b70095066uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).SetClientCertificateByID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).SetClientCertificateByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).RemoveClientCertificate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).GetClientCertificate(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).SetCustomHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).GetCustomHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).SetSecurityFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).GetSecurityFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).SetHttpMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).GetHttpMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).SetServerCertificateValidationInterface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyJobHttpOptions3Impl).MakeCustomHeadersWriteOnly() } },
            ))
        }
    }
}

private fun abiIBackgroundCopyManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIBackgroundCopyManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundCopyManager_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIBackgroundCopyManager_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IBackgroundCopyManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateJob(DisplayName: CPointer<*>?, Type: Int, pJobId: CPointer<*>?, ppJob: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyManager_3(ptr, DisplayName, Type, pJobId, ppJob))
    fun CreateJob(DisplayName: CValuesRef<*>?, Type: Int, pJobId: CValuesRef<*>?, ppJob: CValuesRef<*>?): Int = memScoped { CreateJob(DisplayName?.getPointer(this), Type, pJobId?.getPointer(this), ppJob?.getPointer(this)) }
    fun GetJob(jobID: CPointer<*>?, ppJob: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyManager_4(ptr, jobID, ppJob))
    fun GetJob(jobID: CValuesRef<*>?, ppJob: CValuesRef<*>?): Int = memScoped { GetJob(jobID?.getPointer(this), ppJob?.getPointer(this)) }
    fun EnumJobs(dwFlags: UInt, ppEnum: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyManager_5(ptr, dwFlags, ppEnum))
    fun EnumJobs(dwFlags: UInt, ppEnum: CValuesRef<*>?): Int = memScoped { EnumJobs(dwFlags, ppEnum?.getPointer(this)) }
    fun GetErrorDescription(hResult: Int, LanguageId: UInt, pErrorDescription: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyManager_6(ptr, hResult, LanguageId, pErrorDescription))
    fun GetErrorDescription(hResult: Int, LanguageId: UInt, pErrorDescription: CValuesRef<*>?): Int = memScoped { GetErrorDescription(hResult, LanguageId, pErrorDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ce34c0du, 0xdc9u, 0x4c1fu, 0x897cdaa1b78cee7cuL)
    }
}

interface IBackgroundCopyManagerImpl {
    fun CreateJob(DisplayName: COpaquePointer?, Type: Int, pJobId: COpaquePointer?, ppJob: COpaquePointer?): Int
    fun GetJob(jobID: COpaquePointer?, ppJob: COpaquePointer?): Int
    fun EnumJobs(dwFlags: UInt, ppEnum: COpaquePointer?): Int
    fun GetErrorDescription(hResult: Int, LanguageId: UInt, pErrorDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ce34c0du, 0xdc9u, 0x4c1fu, 0x897cdaa1b78cee7cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ce34c0du, 0xdc9u, 0x4c1fu, 0x897cdaa1b78cee7cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyManagerImpl).CreateJob(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyManagerImpl).GetJob(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyManagerImpl).EnumJobs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyManagerImpl).GetErrorDescription(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyQMgr_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIBackgroundCopyQMgr_4(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIBackgroundCopyQMgr_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IBackgroundCopyQMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateGroup(guidGroupID: CValue<GUID>, ppGroup: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyQMgr_3(ptr, guidGroupID, ppGroup))
    fun CreateGroup(guidGroupID: CValue<GUID>, ppGroup: CValuesRef<*>?): Int = memScoped { CreateGroup(guidGroupID, ppGroup?.getPointer(this)) }
    fun GetGroup(groupID: CValue<GUID>, ppGroup: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyQMgr_4(ptr, groupID, ppGroup))
    fun GetGroup(groupID: CValue<GUID>, ppGroup: CValuesRef<*>?): Int = memScoped { GetGroup(groupID, ppGroup?.getPointer(this)) }
    fun EnumGroups(dwFlags: UInt, ppEnumGroups: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyQMgr_5(ptr, dwFlags, ppEnumGroups))
    fun EnumGroups(dwFlags: UInt, ppEnumGroups: CValuesRef<*>?): Int = memScoped { EnumGroups(dwFlags, ppEnumGroups?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16f41c69u, 0x9f5u, 0x41d2u, 0x8cd83c08c47bc8a8uL)
    }
}

interface IBackgroundCopyQMgrImpl {
    fun EnumGroups(dwFlags: UInt, ppEnumGroups: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16f41c69u, 0x9f5u, 0x41d2u, 0x8cd83c08c47bc8a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16f41c69u, 0x9f5u, 0x41d2u, 0x8cd83c08c47bc8a8uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyQMgrImpl).EnumGroups(a0, a1) } },
            ))
        }
    }
}

private fun abiIBackgroundCopyServerCertificateValidationCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), address(a6))

open class IBackgroundCopyServerCertificateValidationCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ValidateServerCertificate(job: CPointer<*>?, file: CPointer<*>?, certLength: UInt, certData: CPointer<*>?, certEncodingType: UInt, certStoreLength: UInt, certStoreData: CPointer<*>?): Int = checkHresult(abiIBackgroundCopyServerCertificateValidationCallback_3(ptr, job, file, certLength, certData, certEncodingType, certStoreLength, certStoreData))
    fun ValidateServerCertificate(job: CValuesRef<*>?, file: CValuesRef<*>?, certLength: UInt, certData: CValuesRef<*>?, certEncodingType: UInt, certStoreLength: UInt, certStoreData: CValuesRef<*>?): Int = memScoped { ValidateServerCertificate(job?.getPointer(this), file?.getPointer(this), certLength, certData?.getPointer(this), certEncodingType, certStoreLength, certStoreData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cec0d02u, 0xdef7u, 0x4158u, 0x813ac32a46945ff7uL)
    }
}

interface IBackgroundCopyServerCertificateValidationCallbackImpl {
    fun ValidateServerCertificate(job: COpaquePointer?, file: COpaquePointer?, certLength: UInt, certData: COpaquePointer?, certEncodingType: UInt, certStoreLength: UInt, certStoreData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cec0d02u, 0xdef7u, 0x4158u, 0x813ac32a46945ff7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4cec0d02u, 0xdef7u, 0x4158u, 0x813ac32a46945ff7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IBackgroundCopyServerCertificateValidationCallbackImpl).ValidateServerCertificate(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIBitsPeer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBitsPeer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPeerName(pName: CPointer<*>?): Int = checkHresult(abiIBitsPeer_3(ptr, pName))
    fun GetPeerName(pName: CValuesRef<*>?): Int = memScoped { GetPeerName(pName?.getPointer(this)) }
    fun IsAuthenticated(pAuth: CPointer<*>?): Int = checkHresult(abiIBitsPeer_4(ptr, pAuth))
    fun IsAuthenticated(pAuth: CValuesRef<*>?): Int = memScoped { IsAuthenticated(pAuth?.getPointer(this)) }
    fun IsAvailable(pOnline: CPointer<*>?): Int = checkHresult(abiIBitsPeer_5(ptr, pOnline))
    fun IsAvailable(pOnline: CValuesRef<*>?): Int = memScoped { IsAvailable(pOnline?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdea2u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IBitsPeerImpl {
    fun GetPeerName(pName: COpaquePointer?): Int
    fun IsAuthenticated(pAuth: COpaquePointer?): Int
    fun IsAvailable(pOnline: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdea2u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdea2u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerImpl).GetPeerName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerImpl).IsAuthenticated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerImpl).IsAvailable(a0) } },
            ))
        }
    }
}

private fun abiIBitsPeerCacheAdministration_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitsPeerCacheAdministration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitsPeerCacheAdministration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitsPeerCacheAdministration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBitsPeerCacheAdministration_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitsPeerCacheAdministration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheAdministration_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitsPeerCacheAdministration_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IBitsPeerCacheAdministration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMaximumCacheSize(pBytes: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_3(ptr, pBytes))
    fun GetMaximumCacheSize(pBytes: CValuesRef<*>?): Int = memScoped { GetMaximumCacheSize(pBytes?.getPointer(this)) }
    fun SetMaximumCacheSize(Bytes: UInt): Int = checkHresult(abiIBitsPeerCacheAdministration_4(ptr, Bytes))
    fun GetMaximumContentAge(pSeconds: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_5(ptr, pSeconds))
    fun GetMaximumContentAge(pSeconds: CValuesRef<*>?): Int = memScoped { GetMaximumContentAge(pSeconds?.getPointer(this)) }
    fun SetMaximumContentAge(Seconds: UInt): Int = checkHresult(abiIBitsPeerCacheAdministration_6(ptr, Seconds))
    fun GetConfigurationFlags(pFlags: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_7(ptr, pFlags))
    fun GetConfigurationFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetConfigurationFlags(pFlags?.getPointer(this)) }
    fun SetConfigurationFlags(Flags: UInt): Int = checkHresult(abiIBitsPeerCacheAdministration_8(ptr, Flags))
    fun EnumRecords(ppEnum: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_9(ptr, ppEnum))
    fun EnumRecords(ppEnum: CValuesRef<*>?): Int = memScoped { EnumRecords(ppEnum?.getPointer(this)) }
    fun GetRecord(id: CPointer<*>?, ppRecord: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_10(ptr, id, ppRecord))
    fun GetRecord(id: CValuesRef<*>?, ppRecord: CValuesRef<*>?): Int = memScoped { GetRecord(id?.getPointer(this), ppRecord?.getPointer(this)) }
    fun ClearRecords(): Int = checkHresult(abiIBitsPeerCacheAdministration_11(ptr))
    fun DeleteRecord(id: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_12(ptr, id))
    fun DeleteRecord(id: CValuesRef<*>?): Int = memScoped { DeleteRecord(id?.getPointer(this)) }
    fun DeleteUrl(url: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_13(ptr, url))
    fun DeleteUrl(url: CValuesRef<*>?): Int = memScoped { DeleteUrl(url?.getPointer(this)) }
    fun EnumPeers(ppEnum: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheAdministration_14(ptr, ppEnum))
    fun EnumPeers(ppEnum: CValuesRef<*>?): Int = memScoped { EnumPeers(ppEnum?.getPointer(this)) }
    fun ClearPeers(): Int = checkHresult(abiIBitsPeerCacheAdministration_15(ptr))
    fun DiscoverPeers(): Int = checkHresult(abiIBitsPeerCacheAdministration_16(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeadu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IBitsPeerCacheAdministrationImpl {
    fun GetMaximumCacheSize(pBytes: COpaquePointer?): Int
    fun SetMaximumCacheSize(Bytes: UInt): Int
    fun GetMaximumContentAge(pSeconds: COpaquePointer?): Int
    fun SetMaximumContentAge(Seconds: UInt): Int
    fun GetConfigurationFlags(pFlags: COpaquePointer?): Int
    fun SetConfigurationFlags(Flags: UInt): Int
    fun EnumRecords(ppEnum: COpaquePointer?): Int
    fun GetRecord(id: COpaquePointer?, ppRecord: COpaquePointer?): Int
    fun ClearRecords(): Int
    fun DeleteRecord(id: COpaquePointer?): Int
    fun DeleteUrl(url: COpaquePointer?): Int
    fun EnumPeers(ppEnum: COpaquePointer?): Int
    fun ClearPeers(): Int
    fun DiscoverPeers(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeadu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdeadu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).GetMaximumCacheSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).SetMaximumCacheSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).GetMaximumContentAge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).SetMaximumContentAge(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).GetConfigurationFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).SetConfigurationFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).EnumRecords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).GetRecord(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).ClearRecords() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).DeleteRecord(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).DeleteUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).EnumPeers(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).ClearPeers() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheAdministrationImpl).DiscoverPeers() } },
            ))
        }
    }
}

private fun abiIBitsPeerCacheRecord_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheRecord_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheRecord_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheRecord_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheRecord_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsPeerCacheRecord_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitsPeerCacheRecord_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBitsPeerCacheRecord(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetId(pVal: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheRecord_3(ptr, pVal))
    fun GetId(pVal: CValuesRef<*>?): Int = memScoped { GetId(pVal?.getPointer(this)) }
    fun GetOriginUrl(pVal: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheRecord_4(ptr, pVal))
    fun GetOriginUrl(pVal: CValuesRef<*>?): Int = memScoped { GetOriginUrl(pVal?.getPointer(this)) }
    fun GetFileSize(pVal: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheRecord_5(ptr, pVal))
    fun GetFileSize(pVal: CValuesRef<*>?): Int = memScoped { GetFileSize(pVal?.getPointer(this)) }
    fun GetFileModificationTime(pVal: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheRecord_6(ptr, pVal))
    fun GetFileModificationTime(pVal: CValuesRef<*>?): Int = memScoped { GetFileModificationTime(pVal?.getPointer(this)) }
    fun GetLastAccessTime(pVal: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheRecord_7(ptr, pVal))
    fun GetLastAccessTime(pVal: CValuesRef<*>?): Int = memScoped { GetLastAccessTime(pVal?.getPointer(this)) }
    fun IsFileValidated(): Int = checkHresult(abiIBitsPeerCacheRecord_8(ptr))
    fun GetFileRanges(pRangeCount: CPointer<*>?, ppRanges: CPointer<*>?): Int = checkHresult(abiIBitsPeerCacheRecord_9(ptr, pRangeCount, ppRanges))
    fun GetFileRanges(pRangeCount: CValuesRef<*>?, ppRanges: CValuesRef<*>?): Int = memScoped { GetFileRanges(pRangeCount?.getPointer(this), ppRanges?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeafu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IBitsPeerCacheRecordImpl {
    fun GetId(pVal: COpaquePointer?): Int
    fun GetOriginUrl(pVal: COpaquePointer?): Int
    fun GetFileSize(pVal: COpaquePointer?): Int
    fun GetFileModificationTime(pVal: COpaquePointer?): Int
    fun GetLastAccessTime(pVal: COpaquePointer?): Int
    fun IsFileValidated(): Int
    fun GetFileRanges(pRangeCount: COpaquePointer?, ppRanges: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdeafu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdeafu, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).GetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).GetOriginUrl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).GetFileModificationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).GetLastAccessTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).IsFileValidated() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBitsPeerCacheRecordImpl).GetFileRanges(a0, a1) } },
            ))
        }
    }
}

private fun abiIBitsTokenOptions_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBitsTokenOptions_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBitsTokenOptions_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitsTokenOptions_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBitsTokenOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBitsTokenOptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetHelperTokenFlags(UsageFlags: UInt): Int = checkHresult(abiIBitsTokenOptions_3(ptr, UsageFlags))
    fun GetHelperTokenFlags(pFlags: CPointer<*>?): Int = checkHresult(abiIBitsTokenOptions_4(ptr, pFlags))
    fun GetHelperTokenFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetHelperTokenFlags(pFlags?.getPointer(this)) }
    fun SetHelperToken(): Int = checkHresult(abiIBitsTokenOptions_5(ptr))
    fun ClearHelperToken(): Int = checkHresult(abiIBitsTokenOptions_6(ptr))
    fun GetHelperTokenSid(pSid: CPointer<*>?): Int = checkHresult(abiIBitsTokenOptions_7(ptr, pSid))
    fun GetHelperTokenSid(pSid: CValuesRef<*>?): Int = memScoped { GetHelperTokenSid(pSid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a2584c3u, 0xf7d2u, 0x457au, 0x9a5e22b67bffc7d2uL)
    }
}

interface IBitsTokenOptionsImpl {
    fun SetHelperTokenFlags(UsageFlags: UInt): Int
    fun GetHelperTokenFlags(pFlags: COpaquePointer?): Int
    fun SetHelperToken(): Int
    fun ClearHelperToken(): Int
    fun GetHelperTokenSid(pSid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a2584c3u, 0xf7d2u, 0x457au, 0x9a5e22b67bffc7d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a2584c3u, 0xf7d2u, 0x457au, 0x9a5e22b67bffc7d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IBitsTokenOptionsImpl).SetHelperTokenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsTokenOptionsImpl).GetHelperTokenFlags(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBitsTokenOptionsImpl).SetHelperToken() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBitsTokenOptionsImpl).ClearHelperToken() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBitsTokenOptionsImpl).GetHelperTokenSid(a0) } },
            ))
        }
    }
}

private fun abiIEnumBackgroundCopyFiles_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumBackgroundCopyFiles_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumBackgroundCopyFiles_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumBackgroundCopyFiles_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumBackgroundCopyFiles_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumBackgroundCopyFiles(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyFiles_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumBackgroundCopyFiles_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumBackgroundCopyFiles_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyFiles_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyFiles_7(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca51e165u, 0xc365u, 0x424cu, 0x8d4124aaa4ff3c40uL)
    }
}

interface IEnumBackgroundCopyFilesImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca51e165u, 0xc365u, 0x424cu, 0x8d4124aaa4ff3c40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca51e165u, 0xc365u, 0x424cu, 0x8d4124aaa4ff3c40uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyFilesImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumBackgroundCopyFilesImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyFilesImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyFilesImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyFilesImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumBackgroundCopyGroups_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumBackgroundCopyGroups_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumBackgroundCopyGroups_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumBackgroundCopyGroups_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumBackgroundCopyGroups_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumBackgroundCopyGroups(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyGroups_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumBackgroundCopyGroups_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumBackgroundCopyGroups_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyGroups_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyGroups_7(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd993e603u, 0x4aa4u, 0x47c5u, 0x8665c20d39c2ba4fuL)
    }
}

interface IEnumBackgroundCopyGroupsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd993e603u, 0x4aa4u, 0x47c5u, 0x8665c20d39c2ba4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd993e603u, 0x4aa4u, 0x47c5u, 0x8665c20d39c2ba4fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyGroupsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumBackgroundCopyGroupsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyGroupsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyGroupsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyGroupsImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumBackgroundCopyJobs_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumBackgroundCopyJobs_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumBackgroundCopyJobs_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumBackgroundCopyJobs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumBackgroundCopyJobs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumBackgroundCopyJobs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyJobs_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumBackgroundCopyJobs_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumBackgroundCopyJobs_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyJobs_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyJobs_7(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1af4f612u, 0x3b71u, 0x466fu, 0x8f587b6f73ac57aduL)
    }
}

interface IEnumBackgroundCopyJobsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1af4f612u, 0x3b71u, 0x466fu, 0x8f587b6f73ac57aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1af4f612u, 0x3b71u, 0x466fu, 0x8f587b6f73ac57aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumBackgroundCopyJobsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobsImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumBackgroundCopyJobs1_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumBackgroundCopyJobs1_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumBackgroundCopyJobs1_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumBackgroundCopyJobs1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumBackgroundCopyJobs1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumBackgroundCopyJobs1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyJobs1_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumBackgroundCopyJobs1_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumBackgroundCopyJobs1_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyJobs1_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiIEnumBackgroundCopyJobs1_7(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8baeba9du, 0x8f1cu, 0x42c4u, 0xb82c09ae79980d25uL)
    }
}

interface IEnumBackgroundCopyJobs1Impl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8baeba9du, 0x8f1cu, 0x42c4u, 0xb82c09ae79980d25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8baeba9du, 0x8f1cu, 0x42c4u, 0xb82c09ae79980d25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobs1Impl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumBackgroundCopyJobs1Impl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobs1Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobs1Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBackgroundCopyJobs1Impl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumBitsPeerCacheRecords_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumBitsPeerCacheRecords_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumBitsPeerCacheRecords_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumBitsPeerCacheRecords_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumBitsPeerCacheRecords_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumBitsPeerCacheRecords(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumBitsPeerCacheRecords_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumBitsPeerCacheRecords_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumBitsPeerCacheRecords_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumBitsPeerCacheRecords_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiIEnumBitsPeerCacheRecords_7(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdea4u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IEnumBitsPeerCacheRecordsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdea4u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdea4u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeerCacheRecordsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumBitsPeerCacheRecordsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeerCacheRecordsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeerCacheRecordsImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeerCacheRecordsImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumBitsPeers_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumBitsPeers_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumBitsPeers_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumBitsPeers_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumBitsPeers_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumBitsPeers(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumBitsPeers_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumBitsPeers_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumBitsPeers_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumBitsPeers_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }
    fun GetCount(puCount: CPointer<*>?): Int = checkHresult(abiIEnumBitsPeers_7(ptr, puCount))
    fun GetCount(puCount: CValuesRef<*>?): Int = memScoped { GetCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdea5u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)
    }
}

interface IEnumBitsPeersImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int
    fun GetCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x659cdea5u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x659cdea5u, 0x489eu, 0x11d9u, 0xa9cd000d56965251uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeersImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumBitsPeersImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeersImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeersImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumBitsPeersImpl).GetCount(a0) } },
            ))
        }
    }
}

