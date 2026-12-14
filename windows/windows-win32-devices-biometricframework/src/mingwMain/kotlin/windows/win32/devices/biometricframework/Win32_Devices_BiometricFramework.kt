@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.biometricframework

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(55)

const val WINBIO_MAX_STRING_LEN: UInt = 0x100u

const val WINBIO_SCP_VERSION_1: UInt = 0x1u

const val WINBIO_SCP_RANDOM_SIZE_V1: UInt = 0x20u

const val WINBIO_SCP_DIGEST_SIZE_V1: UInt = 0x20u

const val WINBIO_SCP_CURVE_FIELD_SIZE_V1: UInt = 0x20u

const val WINBIO_SCP_PUBLIC_KEY_SIZE_V1: UInt = 0x41u

const val WINBIO_SCP_PRIVATE_KEY_SIZE_V1: UInt = 0x20u

const val WINBIO_SCP_SIGNATURE_SIZE_V1: UInt = 0x40u

const val WINBIO_SCP_ENCRYPTION_BLOCK_SIZE_V1: UInt = 0x10u

const val WINBIO_SCP_ENCRYPTION_KEY_SIZE_V1: UInt = 0x20u

const val WINBIO_BIR_ALIGN_SIZE: UInt = 0x8u

const val WINBIO_BIR_ALGIN_SIZE: UInt = 0x8u

const val WINBIO_DATA_FLAG_PRIVACY: UShort = 2u

const val WINBIO_DATA_FLAG_INTEGRITY: UShort = 1u

const val WINBIO_DATA_FLAG_SIGNED: UShort = 4u

const val WINBIO_DATA_FLAG_RAW: UShort = 32u

const val WINBIO_DATA_FLAG_INTERMEDIATE: UShort = 64u

const val WINBIO_DATA_FLAG_PROCESSED: UShort = 128u

const val WINBIO_DATA_FLAG_OPTION_MASK_PRESENT: UShort = 8u

const val WINBIO_ANSI_381_PIXELS_PER_INCH: UShort = 1u

const val WINBIO_ANSI_381_PIXELS_PER_CM: UShort = 2u

const val WINBIO_ANSI_381_IMG_UNCOMPRESSED: UShort = 0u

const val WINBIO_ANSI_381_IMG_BIT_PACKED: UShort = 1u

const val WINBIO_ANSI_381_IMG_COMPRESSED_WSQ: UShort = 2u

const val WINBIO_ANSI_381_IMG_COMPRESSED_JPEG: UShort = 3u

const val WINBIO_ANSI_381_IMG_COMPRESSED_JPEG2000: UShort = 4u

const val WINBIO_ANSI_381_IMG_COMPRESSED_PNG: UShort = 5u

const val WINBIO_ANSI_381_IMP_TYPE_LIVE_SCAN_PLAIN: UShort = 0u

const val WINBIO_ANSI_381_IMP_TYPE_LIVE_SCAN_ROLLED: UShort = 1u

const val WINBIO_ANSI_381_IMP_TYPE_NONLIVE_SCAN_PLAIN: UShort = 2u

const val WINBIO_ANSI_381_IMP_TYPE_NONLIVE_SCAN_ROLLED: UShort = 3u

const val WINBIO_ANSI_381_IMP_TYPE_LATENT: UShort = 7u

const val WINBIO_ANSI_381_IMP_TYPE_SWIPE: UShort = 8u

const val WINBIO_ANSI_381_IMP_TYPE_LIVE_SCAN_CONTACTLESS: UShort = 9u

const val FACILITY_WINBIO: UInt = 0x9u

const val FACILITY_NONE: UInt = 0x0u

const val WINBIO_E_UNSUPPORTED_FACTOR: Int = -2146861055

const val WINBIO_E_INVALID_UNIT: Int = -2146861054

const val WINBIO_E_UNKNOWN_ID: Int = -2146861053

const val WINBIO_E_CANCELED: Int = -2146861052

const val WINBIO_E_NO_MATCH: Int = -2146861051

const val WINBIO_E_CAPTURE_ABORTED: Int = -2146861050

const val WINBIO_E_ENROLLMENT_IN_PROGRESS: Int = -2146861049

const val WINBIO_E_BAD_CAPTURE: Int = -2146861048

const val WINBIO_E_INVALID_CONTROL_CODE: Int = -2146861047

const val WINBIO_E_DATA_COLLECTION_IN_PROGRESS: Int = -2146861045

const val WINBIO_E_UNSUPPORTED_DATA_FORMAT: Int = -2146861044

const val WINBIO_E_UNSUPPORTED_DATA_TYPE: Int = -2146861043

const val WINBIO_E_UNSUPPORTED_PURPOSE: Int = -2146861042

const val WINBIO_E_INVALID_DEVICE_STATE: Int = -2146861041

const val WINBIO_E_DEVICE_BUSY: Int = -2146861040

const val WINBIO_E_DATABASE_CANT_CREATE: Int = -2146861039

const val WINBIO_E_DATABASE_CANT_OPEN: Int = -2146861038

const val WINBIO_E_DATABASE_CANT_CLOSE: Int = -2146861037

const val WINBIO_E_DATABASE_CANT_ERASE: Int = -2146861036

const val WINBIO_E_DATABASE_CANT_FIND: Int = -2146861035

const val WINBIO_E_DATABASE_ALREADY_EXISTS: Int = -2146861034

const val WINBIO_E_DATABASE_FULL: Int = -2146861032

const val WINBIO_E_DATABASE_LOCKED: Int = -2146861031

const val WINBIO_E_DATABASE_CORRUPTED: Int = -2146861030

const val WINBIO_E_DATABASE_NO_SUCH_RECORD: Int = -2146861029

const val WINBIO_E_DUPLICATE_ENROLLMENT: Int = -2146861028

const val WINBIO_E_DATABASE_READ_ERROR: Int = -2146861027

const val WINBIO_E_DATABASE_WRITE_ERROR: Int = -2146861026

const val WINBIO_E_DATABASE_NO_RESULTS: Int = -2146861025

const val WINBIO_E_DATABASE_NO_MORE_RECORDS: Int = -2146861024

const val WINBIO_E_DATABASE_EOF: Int = -2146861023

const val WINBIO_E_DATABASE_BAD_INDEX_VECTOR: Int = -2146861022

const val WINBIO_E_INCORRECT_BSP: Int = -2146861020

const val WINBIO_E_INCORRECT_SENSOR_POOL: Int = -2146861019

const val WINBIO_E_NO_CAPTURE_DATA: Int = -2146861018

const val WINBIO_E_INVALID_SENSOR_MODE: Int = -2146861017

const val WINBIO_E_LOCK_VIOLATION: Int = -2146861014

const val WINBIO_E_DUPLICATE_TEMPLATE: Int = -2146861013

const val WINBIO_E_INVALID_OPERATION: Int = -2146861012

const val WINBIO_E_SESSION_BUSY: Int = -2146861011

const val WINBIO_E_CRED_PROV_DISABLED: Int = -2146861008

const val WINBIO_E_CRED_PROV_NO_CREDENTIAL: Int = -2146861007

const val WINBIO_E_DISABLED: Int = -2146861006

const val WINBIO_E_CONFIGURATION_FAILURE: Int = -2146861005

const val WINBIO_E_SENSOR_UNAVAILABLE: Int = -2146861004

const val WINBIO_E_SAS_ENABLED: Int = -2146861003

const val WINBIO_E_DEVICE_FAILURE: Int = -2146861002

const val WINBIO_E_FAST_USER_SWITCH_DISABLED: Int = -2146861001

const val WINBIO_E_NOT_ACTIVE_CONSOLE: Int = -2146861000

const val WINBIO_E_EVENT_MONITOR_ACTIVE: Int = -2146860999

const val WINBIO_E_INVALID_PROPERTY_TYPE: Int = -2146860998

const val WINBIO_E_INVALID_PROPERTY_ID: Int = -2146860997

const val WINBIO_E_UNSUPPORTED_PROPERTY: Int = -2146860996

const val WINBIO_E_ADAPTER_INTEGRITY_FAILURE: Int = -2146860995

const val WINBIO_E_INCORRECT_SESSION_TYPE: Int = -2146860994

const val WINBIO_E_SESSION_HANDLE_CLOSED: Int = -2146860993

const val WINBIO_E_DEADLOCK_DETECTED: Int = -2146860992

const val WINBIO_E_NO_PREBOOT_IDENTITY: Int = -2146860991

const val WINBIO_E_MAX_ERROR_COUNT_EXCEEDED: Int = -2146860990

const val WINBIO_E_AUTO_LOGON_DISABLED: Int = -2146860989

const val WINBIO_E_INVALID_TICKET: Int = -2146860988

const val WINBIO_E_TICKET_QUOTA_EXCEEDED: Int = -2146860987

const val WINBIO_E_DATA_PROTECTION_FAILURE: Int = -2146860986

const val WINBIO_E_CRED_PROV_SECURITY_LOCKOUT: Int = -2146860985

const val WINBIO_E_UNSUPPORTED_POOL_TYPE: Int = -2146860984

const val WINBIO_E_SELECTION_REQUIRED: Int = -2146860983

const val WINBIO_E_PRESENCE_MONITOR_ACTIVE: Int = -2146860982

const val WINBIO_E_INVALID_SUBFACTOR: Int = -2146860981

const val WINBIO_E_INVALID_CALIBRATION_FORMAT_ARRAY: Int = -2146860980

const val WINBIO_E_NO_SUPPORTED_CALIBRATION_FORMAT: Int = -2146860979

const val WINBIO_E_UNSUPPORTED_SENSOR_CALIBRATION_FORMAT: Int = -2146860978

const val WINBIO_E_CALIBRATION_BUFFER_TOO_SMALL: Int = -2146860977

const val WINBIO_E_CALIBRATION_BUFFER_TOO_LARGE: Int = -2146860976

const val WINBIO_E_CALIBRATION_BUFFER_INVALID: Int = -2146860975

const val WINBIO_E_INVALID_KEY_IDENTIFIER: Int = -2146860974

const val WINBIO_E_KEY_CREATION_FAILED: Int = -2146860973

const val WINBIO_E_KEY_IDENTIFIER_BUFFER_TOO_SMALL: Int = -2146860972

const val WINBIO_E_PROPERTY_UNAVAILABLE: Int = -2146860971

const val WINBIO_E_POLICY_PROTECTION_UNAVAILABLE: Int = -2146860970

const val WINBIO_E_INSECURE_SENSOR: Int = -2146860969

const val WINBIO_E_INVALID_BUFFER_ID: Int = -2146860968

const val WINBIO_E_INVALID_BUFFER: Int = -2146860967

const val WINBIO_E_TRUSTLET_INTEGRITY_FAIL: Int = -2146860966

const val WINBIO_E_ENROLLMENT_CANCELED_BY_SUSPEND: Int = -2146860965

const val WINBIO_I_MORE_DATA: Int = 589825

const val WINBIO_I_EXTENDED_STATUS_INFORMATION: Int = 589826

val GUID_DEVINTERFACE_BIOMETRIC_READER: CValue<GUID> get() = guidOf(0xe2b5183au, 0x99eau, 0x4cc3u, 0xad6b80ca8d715b80uL)

const val IOCTL_BIOMETRIC_VENDOR: UInt = 0x442000u

const val WINBIO_WBDI_MAJOR_VERSION: UInt = 0x1u

const val WINBIO_WBDI_MINOR_VERSION: UInt = 0x0u

fun WinBioEnumServiceProviders(Factor: UInt, BspSchemaArray: CPointer<*>?, BspCount: CPointer<*>?): Int = proc(procs, 0, "winbio.dll", "WinBioEnumServiceProviders").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Factor.toInt(), address(BspSchemaArray), address(BspCount))

fun WinBioEnumServiceProviders(Factor: UInt, BspSchemaArray: CValuesRef<*>?, BspCount: CValuesRef<*>?): Int = memScoped { WinBioEnumServiceProviders(Factor, BspSchemaArray?.getPointer(this), BspCount?.getPointer(this)) }

fun WinBioEnumBiometricUnits(Factor: UInt, UnitSchemaArray: CPointer<*>?, UnitCount: CPointer<*>?): Int = proc(procs, 1, "winbio.dll", "WinBioEnumBiometricUnits").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Factor.toInt(), address(UnitSchemaArray), address(UnitCount))

fun WinBioEnumBiometricUnits(Factor: UInt, UnitSchemaArray: CValuesRef<*>?, UnitCount: CValuesRef<*>?): Int = memScoped { WinBioEnumBiometricUnits(Factor, UnitSchemaArray?.getPointer(this), UnitCount?.getPointer(this)) }

fun WinBioEnumDatabases(Factor: UInt, StorageSchemaArray: CPointer<*>?, StorageCount: CPointer<*>?): Int = proc(procs, 2, "winbio.dll", "WinBioEnumDatabases").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Factor.toInt(), address(StorageSchemaArray), address(StorageCount))

fun WinBioEnumDatabases(Factor: UInt, StorageSchemaArray: CValuesRef<*>?, StorageCount: CValuesRef<*>?): Int = memScoped { WinBioEnumDatabases(Factor, StorageSchemaArray?.getPointer(this), StorageCount?.getPointer(this)) }

fun WinBioAsyncOpenFramework(NotificationMethod: Int, TargetWindow: CPointer<*>?, MessageCode: UInt, CallbackRoutine: CPointer<*>?, UserData: CPointer<*>?, AsynchronousOpen: Int, FrameworkHandle: CPointer<*>?): Int = proc(procs, 3, "winbio.dll", "WinBioAsyncOpenFramework").toCPointer<CFunction<(Int, Long, Int, Long, Long, Int, Long) -> Int>>()!!(NotificationMethod, address(TargetWindow), MessageCode.toInt(), address(CallbackRoutine), address(UserData), AsynchronousOpen, address(FrameworkHandle))

fun WinBioAsyncOpenFramework(NotificationMethod: Int, TargetWindow: CValuesRef<*>?, MessageCode: UInt, CallbackRoutine: CValuesRef<*>?, UserData: CValuesRef<*>?, AsynchronousOpen: Int, FrameworkHandle: CValuesRef<*>?): Int = memScoped { WinBioAsyncOpenFramework(NotificationMethod, TargetWindow?.getPointer(this), MessageCode, CallbackRoutine?.getPointer(this), UserData?.getPointer(this), AsynchronousOpen, FrameworkHandle?.getPointer(this)) }

fun WinBioCloseFramework(FrameworkHandle: UInt): Int = proc(procs, 4, "winbio.dll", "WinBioCloseFramework").toCPointer<CFunction<(Int) -> Int>>()!!(FrameworkHandle.toInt())

fun WinBioAsyncEnumServiceProviders(FrameworkHandle: UInt, Factor: UInt): Int = proc(procs, 5, "winbio.dll", "WinBioAsyncEnumServiceProviders").toCPointer<CFunction<(Int, Int) -> Int>>()!!(FrameworkHandle.toInt(), Factor.toInt())

fun WinBioAsyncEnumBiometricUnits(FrameworkHandle: UInt, Factor: UInt): Int = proc(procs, 6, "winbio.dll", "WinBioAsyncEnumBiometricUnits").toCPointer<CFunction<(Int, Int) -> Int>>()!!(FrameworkHandle.toInt(), Factor.toInt())

fun WinBioAsyncEnumDatabases(FrameworkHandle: UInt, Factor: UInt): Int = proc(procs, 7, "winbio.dll", "WinBioAsyncEnumDatabases").toCPointer<CFunction<(Int, Int) -> Int>>()!!(FrameworkHandle.toInt(), Factor.toInt())

fun WinBioAsyncMonitorFrameworkChanges(FrameworkHandle: UInt, ChangeTypes: UInt): Int = proc(procs, 8, "winbio.dll", "WinBioAsyncMonitorFrameworkChanges").toCPointer<CFunction<(Int, Int) -> Int>>()!!(FrameworkHandle.toInt(), ChangeTypes.toInt())

fun WinBioOpenSession(Factor: UInt, PoolType: UInt, Flags: UInt, UnitArray: CPointer<*>?, UnitCount: ULong, DatabaseId: CPointer<*>?, SessionHandle: CPointer<*>?): Int = proc(procs, 9, "winbio.dll", "WinBioOpenSession").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(Factor.toInt(), PoolType.toInt(), Flags.toInt(), address(UnitArray), UnitCount.toLong(), address(DatabaseId), address(SessionHandle))

fun WinBioOpenSession(Factor: UInt, PoolType: UInt, Flags: UInt, UnitArray: CValuesRef<*>?, UnitCount: ULong, DatabaseId: CValuesRef<*>?, SessionHandle: CValuesRef<*>?): Int = memScoped { WinBioOpenSession(Factor, PoolType, Flags, UnitArray?.getPointer(this), UnitCount, DatabaseId?.getPointer(this), SessionHandle?.getPointer(this)) }

fun WinBioAsyncOpenSession(Factor: UInt, PoolType: UInt, Flags: UInt, UnitArray: CPointer<*>?, UnitCount: ULong, DatabaseId: CPointer<*>?, NotificationMethod: Int, TargetWindow: CPointer<*>?, MessageCode: UInt, CallbackRoutine: CPointer<*>?, UserData: CPointer<*>?, AsynchronousOpen: Int, SessionHandle: CPointer<*>?): Int = proc(procs, 10, "winbio.dll", "WinBioAsyncOpenSession").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Int, Long, Int, Long, Long, Int, Long) -> Int>>()!!(Factor.toInt(), PoolType.toInt(), Flags.toInt(), address(UnitArray), UnitCount.toLong(), address(DatabaseId), NotificationMethod, address(TargetWindow), MessageCode.toInt(), address(CallbackRoutine), address(UserData), AsynchronousOpen, address(SessionHandle))

fun WinBioAsyncOpenSession(Factor: UInt, PoolType: UInt, Flags: UInt, UnitArray: CValuesRef<*>?, UnitCount: ULong, DatabaseId: CValuesRef<*>?, NotificationMethod: Int, TargetWindow: CValuesRef<*>?, MessageCode: UInt, CallbackRoutine: CValuesRef<*>?, UserData: CValuesRef<*>?, AsynchronousOpen: Int, SessionHandle: CValuesRef<*>?): Int = memScoped { WinBioAsyncOpenSession(Factor, PoolType, Flags, UnitArray?.getPointer(this), UnitCount, DatabaseId?.getPointer(this), NotificationMethod, TargetWindow?.getPointer(this), MessageCode, CallbackRoutine?.getPointer(this), UserData?.getPointer(this), AsynchronousOpen, SessionHandle?.getPointer(this)) }

fun WinBioCloseSession(SessionHandle: UInt): Int = proc(procs, 11, "winbio.dll", "WinBioCloseSession").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioVerify(SessionHandle: UInt, Identity: CPointer<*>?, SubFactor: UByte, UnitId: CPointer<*>?, Match: CPointer<*>?, RejectDetail: CPointer<*>?): Int = proc(procs, 12, "winbio.dll", "WinBioVerify").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(Identity), SubFactor.toInt(), address(UnitId), address(Match), address(RejectDetail))

fun WinBioVerify(SessionHandle: UInt, Identity: CValuesRef<*>?, SubFactor: UByte, UnitId: CValuesRef<*>?, Match: CValuesRef<*>?, RejectDetail: CValuesRef<*>?): Int = memScoped { WinBioVerify(SessionHandle, Identity?.getPointer(this), SubFactor, UnitId?.getPointer(this), Match?.getPointer(this), RejectDetail?.getPointer(this)) }

fun WinBioVerifyWithCallback(SessionHandle: UInt, Identity: CPointer<*>?, SubFactor: UByte, VerifyCallback: CPointer<*>?, VerifyCallbackContext: CPointer<*>?): Int = proc(procs, 13, "winbio.dll", "WinBioVerifyWithCallback").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(Identity), SubFactor.toInt(), address(VerifyCallback), address(VerifyCallbackContext))

fun WinBioVerifyWithCallback(SessionHandle: UInt, Identity: CValuesRef<*>?, SubFactor: UByte, VerifyCallback: CValuesRef<*>?, VerifyCallbackContext: CValuesRef<*>?): Int = memScoped { WinBioVerifyWithCallback(SessionHandle, Identity?.getPointer(this), SubFactor, VerifyCallback?.getPointer(this), VerifyCallbackContext?.getPointer(this)) }

fun WinBioIdentify(SessionHandle: UInt, UnitId: CPointer<*>?, Identity: CPointer<*>?, SubFactor: CPointer<*>?, RejectDetail: CPointer<*>?): Int = proc(procs, 14, "winbio.dll", "WinBioIdentify").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(UnitId), address(Identity), address(SubFactor), address(RejectDetail))

fun WinBioIdentify(SessionHandle: UInt, UnitId: CValuesRef<*>?, Identity: CValuesRef<*>?, SubFactor: CValuesRef<*>?, RejectDetail: CValuesRef<*>?): Int = memScoped { WinBioIdentify(SessionHandle, UnitId?.getPointer(this), Identity?.getPointer(this), SubFactor?.getPointer(this), RejectDetail?.getPointer(this)) }

fun WinBioIdentifyWithCallback(SessionHandle: UInt, IdentifyCallback: CPointer<*>?, IdentifyCallbackContext: CPointer<*>?): Int = proc(procs, 15, "winbio.dll", "WinBioIdentifyWithCallback").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(IdentifyCallback), address(IdentifyCallbackContext))

fun WinBioIdentifyWithCallback(SessionHandle: UInt, IdentifyCallback: CValuesRef<*>?, IdentifyCallbackContext: CValuesRef<*>?): Int = memScoped { WinBioIdentifyWithCallback(SessionHandle, IdentifyCallback?.getPointer(this), IdentifyCallbackContext?.getPointer(this)) }

fun WinBioWait(SessionHandle: UInt): Int = proc(procs, 16, "winbio.dll", "WinBioWait").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioCancel(SessionHandle: UInt): Int = proc(procs, 17, "winbio.dll", "WinBioCancel").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioLocateSensor(SessionHandle: UInt, UnitId: CPointer<*>?): Int = proc(procs, 18, "winbio.dll", "WinBioLocateSensor").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SessionHandle.toInt(), address(UnitId))

fun WinBioLocateSensor(SessionHandle: UInt, UnitId: CValuesRef<*>?): Int = memScoped { WinBioLocateSensor(SessionHandle, UnitId?.getPointer(this)) }

fun WinBioLocateSensorWithCallback(SessionHandle: UInt, LocateCallback: CPointer<*>?, LocateCallbackContext: CPointer<*>?): Int = proc(procs, 19, "winbio.dll", "WinBioLocateSensorWithCallback").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(LocateCallback), address(LocateCallbackContext))

fun WinBioLocateSensorWithCallback(SessionHandle: UInt, LocateCallback: CValuesRef<*>?, LocateCallbackContext: CValuesRef<*>?): Int = memScoped { WinBioLocateSensorWithCallback(SessionHandle, LocateCallback?.getPointer(this), LocateCallbackContext?.getPointer(this)) }

fun WinBioEnrollBegin(SessionHandle: UInt, SubFactor: UByte, UnitId: UInt): Int = proc(procs, 20, "winbio.dll", "WinBioEnrollBegin").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(SessionHandle.toInt(), SubFactor.toInt(), UnitId.toInt())

fun WinBioEnrollSelect(SessionHandle: UInt, SelectorValue: ULong): Int = proc(procs, 21, "winbio.dll", "WinBioEnrollSelect").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SessionHandle.toInt(), SelectorValue.toLong())

fun WinBioEnrollCapture(SessionHandle: UInt, RejectDetail: CPointer<*>?): Int = proc(procs, 22, "winbio.dll", "WinBioEnrollCapture").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SessionHandle.toInt(), address(RejectDetail))

fun WinBioEnrollCapture(SessionHandle: UInt, RejectDetail: CValuesRef<*>?): Int = memScoped { WinBioEnrollCapture(SessionHandle, RejectDetail?.getPointer(this)) }

fun WinBioEnrollCaptureWithCallback(SessionHandle: UInt, EnrollCallback: CPointer<*>?, EnrollCallbackContext: CPointer<*>?): Int = proc(procs, 23, "winbio.dll", "WinBioEnrollCaptureWithCallback").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(EnrollCallback), address(EnrollCallbackContext))

fun WinBioEnrollCaptureWithCallback(SessionHandle: UInt, EnrollCallback: CValuesRef<*>?, EnrollCallbackContext: CValuesRef<*>?): Int = memScoped { WinBioEnrollCaptureWithCallback(SessionHandle, EnrollCallback?.getPointer(this), EnrollCallbackContext?.getPointer(this)) }

fun WinBioEnrollCommit(SessionHandle: UInt, Identity: CPointer<*>?, IsNewTemplate: CPointer<*>?): Int = proc(procs, 24, "winbio.dll", "WinBioEnrollCommit").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), address(Identity), address(IsNewTemplate))

fun WinBioEnrollCommit(SessionHandle: UInt, Identity: CValuesRef<*>?, IsNewTemplate: CValuesRef<*>?): Int = memScoped { WinBioEnrollCommit(SessionHandle, Identity?.getPointer(this), IsNewTemplate?.getPointer(this)) }

fun WinBioEnrollDiscard(SessionHandle: UInt): Int = proc(procs, 25, "winbio.dll", "WinBioEnrollDiscard").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioEnumEnrollments(SessionHandle: UInt, UnitId: UInt, Identity: CPointer<*>?, SubFactorArray: CPointer<*>?, SubFactorCount: CPointer<*>?): Int = proc(procs, 26, "winbio.dll", "WinBioEnumEnrollments").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt(), address(Identity), address(SubFactorArray), address(SubFactorCount))

fun WinBioEnumEnrollments(SessionHandle: UInt, UnitId: UInt, Identity: CValuesRef<*>?, SubFactorArray: CValuesRef<*>?, SubFactorCount: CValuesRef<*>?): Int = memScoped { WinBioEnumEnrollments(SessionHandle, UnitId, Identity?.getPointer(this), SubFactorArray?.getPointer(this), SubFactorCount?.getPointer(this)) }

fun WinBioImproveBegin(SessionHandle: UInt, UnitId: UInt): Int = proc(procs, 27, "winbio.dll", "WinBioImproveBegin").toCPointer<CFunction<(Int, Int) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt())

fun WinBioImproveEnd(SessionHandle: UInt): Int = proc(procs, 28, "winbio.dll", "WinBioImproveEnd").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioRegisterEventMonitor(SessionHandle: UInt, EventMask: UInt, EventCallback: CPointer<*>?, EventCallbackContext: CPointer<*>?): Int = proc(procs, 29, "winbio.dll", "WinBioRegisterEventMonitor").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), EventMask.toInt(), address(EventCallback), address(EventCallbackContext))

fun WinBioRegisterEventMonitor(SessionHandle: UInt, EventMask: UInt, EventCallback: CValuesRef<*>?, EventCallbackContext: CValuesRef<*>?): Int = memScoped { WinBioRegisterEventMonitor(SessionHandle, EventMask, EventCallback?.getPointer(this), EventCallbackContext?.getPointer(this)) }

fun WinBioUnregisterEventMonitor(SessionHandle: UInt): Int = proc(procs, 30, "winbio.dll", "WinBioUnregisterEventMonitor").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioMonitorPresence(SessionHandle: UInt, UnitId: UInt): Int = proc(procs, 31, "winbio.dll", "WinBioMonitorPresence").toCPointer<CFunction<(Int, Int) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt())

fun WinBioCaptureSample(SessionHandle: UInt, Purpose: UByte, Flags: UByte, UnitId: CPointer<*>?, Sample: CPointer<*>?, SampleSize: CPointer<*>?, RejectDetail: CPointer<*>?): Int = proc(procs, 32, "winbio.dll", "WinBioCaptureSample").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(SessionHandle.toInt(), Purpose.toInt(), Flags.toInt(), address(UnitId), address(Sample), address(SampleSize), address(RejectDetail))

fun WinBioCaptureSample(SessionHandle: UInt, Purpose: UByte, Flags: UByte, UnitId: CValuesRef<*>?, Sample: CValuesRef<*>?, SampleSize: CValuesRef<*>?, RejectDetail: CValuesRef<*>?): Int = memScoped { WinBioCaptureSample(SessionHandle, Purpose, Flags, UnitId?.getPointer(this), Sample?.getPointer(this), SampleSize?.getPointer(this), RejectDetail?.getPointer(this)) }

fun WinBioCaptureSampleWithCallback(SessionHandle: UInt, Purpose: UByte, Flags: UByte, CaptureCallback: CPointer<*>?, CaptureCallbackContext: CPointer<*>?): Int = proc(procs, 33, "winbio.dll", "WinBioCaptureSampleWithCallback").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), Purpose.toInt(), Flags.toInt(), address(CaptureCallback), address(CaptureCallbackContext))

fun WinBioCaptureSampleWithCallback(SessionHandle: UInt, Purpose: UByte, Flags: UByte, CaptureCallback: CValuesRef<*>?, CaptureCallbackContext: CValuesRef<*>?): Int = memScoped { WinBioCaptureSampleWithCallback(SessionHandle, Purpose, Flags, CaptureCallback?.getPointer(this), CaptureCallbackContext?.getPointer(this)) }

fun WinBioDeleteTemplate(SessionHandle: UInt, UnitId: UInt, Identity: CPointer<*>?, SubFactor: UByte): Int = proc(procs, 34, "winbio.dll", "WinBioDeleteTemplate").toCPointer<CFunction<(Int, Int, Long, Int) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt(), address(Identity), SubFactor.toInt())

fun WinBioDeleteTemplate(SessionHandle: UInt, UnitId: UInt, Identity: CValuesRef<*>?, SubFactor: UByte): Int = memScoped { WinBioDeleteTemplate(SessionHandle, UnitId, Identity?.getPointer(this), SubFactor) }

fun WinBioLockUnit(SessionHandle: UInt, UnitId: UInt): Int = proc(procs, 35, "winbio.dll", "WinBioLockUnit").toCPointer<CFunction<(Int, Int) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt())

fun WinBioUnlockUnit(SessionHandle: UInt, UnitId: UInt): Int = proc(procs, 36, "winbio.dll", "WinBioUnlockUnit").toCPointer<CFunction<(Int, Int) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt())

fun WinBioControlUnit(SessionHandle: UInt, UnitId: UInt, Component: UInt, ControlCode: UInt, SendBuffer: CPointer<*>?, SendBufferSize: ULong, ReceiveBuffer: CPointer<*>?, ReceiveBufferSize: ULong, ReceiveDataSize: CPointer<*>?, OperationStatus: CPointer<*>?): Int = proc(procs, 37, "winbio.dll", "WinBioControlUnit").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt(), Component.toInt(), ControlCode.toInt(), address(SendBuffer), SendBufferSize.toLong(), address(ReceiveBuffer), ReceiveBufferSize.toLong(), address(ReceiveDataSize), address(OperationStatus))

fun WinBioControlUnit(SessionHandle: UInt, UnitId: UInt, Component: UInt, ControlCode: UInt, SendBuffer: CValuesRef<*>?, SendBufferSize: ULong, ReceiveBuffer: CValuesRef<*>?, ReceiveBufferSize: ULong, ReceiveDataSize: CValuesRef<*>?, OperationStatus: CValuesRef<*>?): Int = memScoped { WinBioControlUnit(SessionHandle, UnitId, Component, ControlCode, SendBuffer?.getPointer(this), SendBufferSize, ReceiveBuffer?.getPointer(this), ReceiveBufferSize, ReceiveDataSize?.getPointer(this), OperationStatus?.getPointer(this)) }

fun WinBioControlUnitPrivileged(SessionHandle: UInt, UnitId: UInt, Component: UInt, ControlCode: UInt, SendBuffer: CPointer<*>?, SendBufferSize: ULong, ReceiveBuffer: CPointer<*>?, ReceiveBufferSize: ULong, ReceiveDataSize: CPointer<*>?, OperationStatus: CPointer<*>?): Int = proc(procs, 38, "winbio.dll", "WinBioControlUnitPrivileged").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(SessionHandle.toInt(), UnitId.toInt(), Component.toInt(), ControlCode.toInt(), address(SendBuffer), SendBufferSize.toLong(), address(ReceiveBuffer), ReceiveBufferSize.toLong(), address(ReceiveDataSize), address(OperationStatus))

fun WinBioControlUnitPrivileged(SessionHandle: UInt, UnitId: UInt, Component: UInt, ControlCode: UInt, SendBuffer: CValuesRef<*>?, SendBufferSize: ULong, ReceiveBuffer: CValuesRef<*>?, ReceiveBufferSize: ULong, ReceiveDataSize: CValuesRef<*>?, OperationStatus: CValuesRef<*>?): Int = memScoped { WinBioControlUnitPrivileged(SessionHandle, UnitId, Component, ControlCode, SendBuffer?.getPointer(this), SendBufferSize, ReceiveBuffer?.getPointer(this), ReceiveBufferSize, ReceiveDataSize?.getPointer(this), OperationStatus?.getPointer(this)) }

fun WinBioGetProperty(SessionHandle: UInt, PropertyType: UInt, PropertyId: UInt, UnitId: UInt, Identity: CPointer<*>?, SubFactor: UByte, PropertyBuffer: CPointer<*>?, PropertyBufferSize: CPointer<*>?): Int = proc(procs, 39, "winbio.dll", "WinBioGetProperty").toCPointer<CFunction<(Int, Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), PropertyType.toInt(), PropertyId.toInt(), UnitId.toInt(), address(Identity), SubFactor.toInt(), address(PropertyBuffer), address(PropertyBufferSize))

fun WinBioGetProperty(SessionHandle: UInt, PropertyType: UInt, PropertyId: UInt, UnitId: UInt, Identity: CValuesRef<*>?, SubFactor: UByte, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: CValuesRef<*>?): Int = memScoped { WinBioGetProperty(SessionHandle, PropertyType, PropertyId, UnitId, Identity?.getPointer(this), SubFactor, PropertyBuffer?.getPointer(this), PropertyBufferSize?.getPointer(this)) }

fun WinBioSetProperty(SessionHandle: UInt, PropertyType: UInt, PropertyId: UInt, UnitId: UInt, Identity: CPointer<*>?, SubFactor: UByte, PropertyBuffer: CPointer<*>?, PropertyBufferSize: ULong): Int = proc(procs, 40, "winbio.dll", "WinBioSetProperty").toCPointer<CFunction<(Int, Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(SessionHandle.toInt(), PropertyType.toInt(), PropertyId.toInt(), UnitId.toInt(), address(Identity), SubFactor.toInt(), address(PropertyBuffer), PropertyBufferSize.toLong())

fun WinBioSetProperty(SessionHandle: UInt, PropertyType: UInt, PropertyId: UInt, UnitId: UInt, Identity: CValuesRef<*>?, SubFactor: UByte, PropertyBuffer: CValuesRef<*>?, PropertyBufferSize: ULong): Int = memScoped { WinBioSetProperty(SessionHandle, PropertyType, PropertyId, UnitId, Identity?.getPointer(this), SubFactor, PropertyBuffer?.getPointer(this), PropertyBufferSize) }

fun WinBioFree(Address: CPointer<*>?): Int = proc(procs, 41, "winbio.dll", "WinBioFree").toCPointer<CFunction<(Long) -> Int>>()!!(address(Address))

fun WinBioFree(Address: CValuesRef<*>?): Int = memScoped { WinBioFree(Address?.getPointer(this)) }

fun WinBioSetCredential(Type: Int, Credential: CPointer<*>?, CredentialSize: ULong, Format: Int): Int = proc(procs, 42, "winbio.dll", "WinBioSetCredential").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(Type, address(Credential), CredentialSize.toLong(), Format)

fun WinBioSetCredential(Type: Int, Credential: CValuesRef<*>?, CredentialSize: ULong, Format: Int): Int = memScoped { WinBioSetCredential(Type, Credential?.getPointer(this), CredentialSize, Format) }

fun WinBioRemoveCredential(Identity: CValue<WINBIO_IDENTITY>, Type: Int): Int = memScoped { proc(procs, 43, "winbio.dll", "WinBioRemoveCredential").toCPointer<CFunction<(Long, Int) -> Int>>()!!(byValue(Identity.getPointer(this), sizeOf<WINBIO_IDENTITY>()), Type) }

fun WinBioRemoveAllCredentials(): Int = proc(procs, 44, "winbio.dll", "WinBioRemoveAllCredentials").toCPointer<CFunction<() -> Int>>()!!()

fun WinBioRemoveAllDomainCredentials(): Int = proc(procs, 45, "winbio.dll", "WinBioRemoveAllDomainCredentials").toCPointer<CFunction<() -> Int>>()!!()

fun WinBioGetCredentialState(Identity: CValue<WINBIO_IDENTITY>, Type: Int, CredentialState: CPointer<*>?): Int = memScoped { proc(procs, 46, "winbio.dll", "WinBioGetCredentialState").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(Identity.getPointer(this), sizeOf<WINBIO_IDENTITY>()), Type, address(CredentialState)) }

fun WinBioGetCredentialState(Identity: CValue<WINBIO_IDENTITY>, Type: Int, CredentialState: CValuesRef<*>?): Int = memScoped { WinBioGetCredentialState(Identity, Type, CredentialState?.getPointer(this)) }

fun WinBioLogonIdentifiedUser(SessionHandle: UInt): Int = proc(procs, 47, "winbio.dll", "WinBioLogonIdentifiedUser").toCPointer<CFunction<(Int) -> Int>>()!!(SessionHandle.toInt())

fun WinBioGetEnrolledFactors(AccountOwner: CPointer<*>?, EnrolledFactors: CPointer<*>?): Int = proc(procs, 48, "winbio.dll", "WinBioGetEnrolledFactors").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(AccountOwner), address(EnrolledFactors))

fun WinBioGetEnrolledFactors(AccountOwner: CValuesRef<*>?, EnrolledFactors: CValuesRef<*>?): Int = memScoped { WinBioGetEnrolledFactors(AccountOwner?.getPointer(this), EnrolledFactors?.getPointer(this)) }

fun WinBioGetEnabledSetting(Value: CPointer<*>?, Source: CPointer<*>?): Unit = proc(procs, 49, "winbio.dll", "WinBioGetEnabledSetting").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(Value), address(Source))

fun WinBioGetEnabledSetting(Value: CValuesRef<*>?, Source: CValuesRef<*>?): Unit = memScoped { WinBioGetEnabledSetting(Value?.getPointer(this), Source?.getPointer(this)) }

fun WinBioGetLogonSetting(Value: CPointer<*>?, Source: CPointer<*>?): Unit = proc(procs, 50, "winbio.dll", "WinBioGetLogonSetting").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(Value), address(Source))

fun WinBioGetLogonSetting(Value: CValuesRef<*>?, Source: CValuesRef<*>?): Unit = memScoped { WinBioGetLogonSetting(Value?.getPointer(this), Source?.getPointer(this)) }

fun WinBioGetDomainLogonSetting(Value: CPointer<*>?, Source: CPointer<*>?): Unit = proc(procs, 51, "winbio.dll", "WinBioGetDomainLogonSetting").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(Value), address(Source))

fun WinBioGetDomainLogonSetting(Value: CValuesRef<*>?, Source: CValuesRef<*>?): Unit = memScoped { WinBioGetDomainLogonSetting(Value?.getPointer(this), Source?.getPointer(this)) }

fun WinBioIsESSCapable(Value: CPointer<*>?): Int = proc(procs, 52, "winbio.dll", "WinBioIsESSCapable").toCPointer<CFunction<(Long) -> Int>>()!!(address(Value))

fun WinBioIsESSCapable(Value: CValuesRef<*>?): Int = memScoped { WinBioIsESSCapable(Value?.getPointer(this)) }

fun WinBioAcquireFocus(): Int = proc(procs, 53, "winbio.dll", "WinBioAcquireFocus").toCPointer<CFunction<() -> Int>>()!!()

fun WinBioReleaseFocus(): Int = proc(procs, 54, "winbio.dll", "WinBioReleaseFocus").toCPointer<CFunction<() -> Int>>()!!()

class WINBIO_ACCOUNT_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    val Identity: WINBIO_IDENTITY get() = memberAt(0L)
    var AntiSpoofBehavior: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
}

class WINBIO_ADAPTER_INTERFACE_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var MajorVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WINBIO_ANTI_SPOOF_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Action: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Source: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WINBIO_ANTI_SPOOF_POLICY_ACTION = Int

const val WINBIO_ANTI_SPOOF_DISABLE: Int = 0

const val WINBIO_ANTI_SPOOF_ENABLE: Int = 1

const val WINBIO_ANTI_SPOOF_REMOVE: Int = 2

typealias WINBIO_ASYNC_NOTIFICATION_METHOD = Int

const val WINBIO_ASYNC_NOTIFY_NONE: Int = 0

const val WINBIO_ASYNC_NOTIFY_CALLBACK: Int = 1

const val WINBIO_ASYNC_NOTIFY_MESSAGE: Int = 2

const val WINBIO_ASYNC_NOTIFY_MAXIMUM_VALUE: Int = 3

class WINBIO_ASYNC_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(360, 8)

    class _Parameters_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(320, 8)

        class _Verify_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Match: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _Identify_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(84, 4)

            val Identity: WINBIO_IDENTITY get() = memberAt(0L)
            var SubFactor: UByte
                get() = memberAt<UByteVar>(76L).value
                set(value) {
                    memberAt<UByteVar>(76L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(80L).value
                set(value) {
                    memberAt<UIntVar>(80L).value = value
                }
        }

        class _EnrollBegin_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var SubFactor: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _EnrollCapture_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var RejectDetail: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _EnrollCommit_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(80, 4)

            val Identity: WINBIO_IDENTITY get() = memberAt(0L)
            var IsNewTemplate: UByte
                get() = memberAt<UByteVar>(76L).value
                set(value) {
                    memberAt<UByteVar>(76L).value = value
                }
        }

        class _EnumEnrollments_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(96, 8)

            val Identity: WINBIO_IDENTITY get() = memberAt(0L)
            var SubFactorCount: ULong
                get() = memberAt<ULongVar>(80L).value
                set(value) {
                    memberAt<ULongVar>(80L).value = value
                }
            var SubFactorArray: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(88L).value
                set(value) {
                    memberAt<COpaquePointerVar>(88L).value = value
                }
        }

        class _CaptureSample_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var Sample: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var SampleSize: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
        }

        class _DeleteTemplate_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(80, 4)

            val Identity: WINBIO_IDENTITY get() = memberAt(0L)
            var SubFactor: UByte
                get() = memberAt<UByteVar>(76L).value
                set(value) {
                    memberAt<UByteVar>(76L).value = value
                }
        }

        class _GetProperty_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(104, 8)

            var PropertyType: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PropertyId: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val Identity: WINBIO_IDENTITY get() = memberAt(8L)
            var SubFactor: UByte
                get() = memberAt<UByteVar>(84L).value
                set(value) {
                    memberAt<UByteVar>(84L).value = value
                }
            var PropertyBufferSize: ULong
                get() = memberAt<ULongVar>(88L).value
                set(value) {
                    memberAt<ULongVar>(88L).value = value
                }
            var PropertyBuffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(96L).value
                set(value) {
                    memberAt<COpaquePointerVar>(96L).value = value
                }
        }

        class _SetProperty_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(104, 8)

            var PropertyType: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PropertyId: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val Identity: WINBIO_IDENTITY get() = memberAt(8L)
            var SubFactor: UByte
                get() = memberAt<UByteVar>(84L).value
                set(value) {
                    memberAt<UByteVar>(84L).value = value
                }
            var PropertyBufferSize: ULong
                get() = memberAt<ULongVar>(88L).value
                set(value) {
                    memberAt<ULongVar>(88L).value = value
                }
            var PropertyBuffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(96L).value
                set(value) {
                    memberAt<COpaquePointerVar>(96L).value = value
                }
        }

        class _GetEvent_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(92, 4)

            val Event: WINBIO_EVENT get() = memberAt(0L)
        }

        class _ControlUnit_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(56, 8)

            var Component: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var ControlCode: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var OperationStatus: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var SendBuffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var SendBufferSize: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var ReceiveBuffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(32L).value
                set(value) {
                    memberAt<COpaquePointerVar>(32L).value = value
                }
            var ReceiveBufferSize: ULong
                get() = memberAt<ULongVar>(40L).value
                set(value) {
                    memberAt<ULongVar>(40L).value = value
                }
            var ReceiveDataSize: ULong
                get() = memberAt<ULongVar>(48L).value
                set(value) {
                    memberAt<ULongVar>(48L).value = value
                }
        }

        class _EnumServiceProviders_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var BspCount: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var BspSchemaArray: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _EnumBiometricUnits_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var UnitCount: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var UnitSchemaArray: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _EnumDatabases_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var StorageCount: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var StorageSchemaArray: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _VerifyAndReleaseTicket_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var Match: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var Ticket: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
        }

        class _IdentifyAndReleaseTicket_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(96, 8)

            val Identity: WINBIO_IDENTITY get() = memberAt(0L)
            var SubFactor: UByte
                get() = memberAt<UByteVar>(76L).value
                set(value) {
                    memberAt<UByteVar>(76L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(80L).value
                set(value) {
                    memberAt<UIntVar>(80L).value = value
                }
            var Ticket: ULong
                get() = memberAt<ULongVar>(88L).value
                set(value) {
                    memberAt<ULongVar>(88L).value = value
                }
        }

        class _EnrollSelect_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var SelectorValue: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        class _MonitorPresence_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var ChangeType: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PresenceCount: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
            var PresenceArray: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        class _GetProtectionPolicy_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(320, 8)

            val Identity: WINBIO_IDENTITY get() = memberAt(0L)
            val Policy: WINBIO_PROTECTION_POLICY get() = memberAt(80L)
        }

        class _NotifyUnitStatusChange_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            val ExtendedStatus: WINBIO_EXTENDED_UNIT_STATUS get() = memberAt(0L)
        }

        val Verify: _Verify_e__Struct get() = memberAt(0L)
        val Identify: _Identify_e__Struct get() = memberAt(0L)
        val EnrollBegin: _EnrollBegin_e__Struct get() = memberAt(0L)
        val EnrollCapture: _EnrollCapture_e__Struct get() = memberAt(0L)
        val EnrollCommit: _EnrollCommit_e__Struct get() = memberAt(0L)
        val EnumEnrollments: _EnumEnrollments_e__Struct get() = memberAt(0L)
        val CaptureSample: _CaptureSample_e__Struct get() = memberAt(0L)
        val DeleteTemplate: _DeleteTemplate_e__Struct get() = memberAt(0L)
        val GetProperty: _GetProperty_e__Struct get() = memberAt(0L)
        val SetProperty: _SetProperty_e__Struct get() = memberAt(0L)
        val GetEvent: _GetEvent_e__Struct get() = memberAt(0L)
        val ControlUnit: _ControlUnit_e__Struct get() = memberAt(0L)
        val EnumServiceProviders: _EnumServiceProviders_e__Struct get() = memberAt(0L)
        val EnumBiometricUnits: _EnumBiometricUnits_e__Struct get() = memberAt(0L)
        val EnumDatabases: _EnumDatabases_e__Struct get() = memberAt(0L)
        val VerifyAndReleaseTicket: _VerifyAndReleaseTicket_e__Struct get() = memberAt(0L)
        val IdentifyAndReleaseTicket: _IdentifyAndReleaseTicket_e__Struct get() = memberAt(0L)
        val EnrollSelect: _EnrollSelect_e__Struct get() = memberAt(0L)
        val MonitorPresence: _MonitorPresence_e__Struct get() = memberAt(0L)
        val GetProtectionPolicy: _GetProtectionPolicy_e__Struct get() = memberAt(0L)
        val NotifyUnitStatusChange: _NotifyUnitStatusChange_e__Struct get() = memberAt(0L)
    }

    var SessionHandle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Operation: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SequenceNumber: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TimeStamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ApiStatus: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var UnitId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var UserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Parameters: _Parameters_e__Union get() = memberAt(40L)
}

class WINBIO_BDB_ANSI_381_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var RecordLength: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var FormatIdentifier: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var VersionNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ProductId: WINBIO_REGISTERED_FORMAT get() = memberAt(16L)
    var CaptureDeviceId: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var ImageAcquisitionLevel: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var HorizontalScanResolution: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var VerticalScanResolution: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var HorizontalImageResolution: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var VerticalImageResolution: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var ElementCount: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var ScaleUnits: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
    var PixelDepth: UByte
        get() = memberAt<UByteVar>(34L).value
        set(value) {
            memberAt<UByteVar>(34L).value = value
        }
    var ImageCompressionAlg: UByte
        get() = memberAt<UByteVar>(35L).value
        set(value) {
            memberAt<UByteVar>(35L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
}

class WINBIO_BDB_ANSI_381_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var BlockLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HorizontalLineLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var VerticalLineLength: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Position: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var CountOfViews: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var ViewNumber: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ImageQuality: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var ImpressionType: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
}

class WINBIO_BIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val HeaderBlock: WINBIO_BIR_DATA get() = memberAt(0L)
    val StandardDataBlock: WINBIO_BIR_DATA get() = memberAt(8L)
    val VendorDataBlock: WINBIO_BIR_DATA get() = memberAt(16L)
    val SignatureBlock: WINBIO_BIR_DATA get() = memberAt(24L)
}

class WINBIO_BIR_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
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

class WINBIO_BIR_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _ValidityPeriod_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var BeginDate: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var EndDate: Long
            get() = memberAt<LongVar>(8L).value
            set(value) {
                memberAt<LongVar>(8L).value = value
            }
    }

    var ValidFields: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HeaderVersion: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var PatronHeaderVersion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var DataFlags: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Subtype: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var Purpose: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var DataQuality: Byte
        get() = memberAt<ByteVar>(14L).value
        set(value) {
            memberAt<ByteVar>(14L).value = value
        }
    var CreationDate: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val ValidityPeriod: _ValidityPeriod_e__Struct get() = memberAt(24L)
    val BiometricDataFormat: WINBIO_REGISTERED_FORMAT get() = memberAt(40L)
    val ProductId: WINBIO_REGISTERED_FORMAT get() = memberAt(44L)
}

class WINBIO_BLANK_PAYLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WINBIO_BSP_SCHEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1052, 4)

    var BiometricFactor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val BspId: GUID get() = memberAt(4L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val Vendor: CPointer<UShortVar> get() = arrayMemberAt(532L)
    val Version: WINBIO_VERSION get() = memberAt(1044L)
}

class WINBIO_CALIBRATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val CalibrationData: WINBIO_DATA get() = memberAt(8L)
}

class WINBIO_CAPTURE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SensorStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RejectDetail: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val CaptureData: WINBIO_DATA get() = memberAt(16L)
}

class WINBIO_CAPTURE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Purpose: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Format: WINBIO_REGISTERED_FORMAT get() = memberAt(6L)
    val VendorFormat: GUID get() = memberAt(12L)
    var Flags: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
}

typealias WINBIO_COMPONENT = UInt

const val WINBIO_COMPONENT_SENSOR: UInt = 0x1u

const val WINBIO_COMPONENT_ENGINE: UInt = 0x2u

const val WINBIO_COMPONENT_STORAGE: UInt = 0x3u

class WINBIO_CONNECTED_SENSOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var biometricType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var isEnhancedSignInSecurityCapable: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WINBIO_CREDENTIAL_FORMAT = Int

const val WINBIO_PASSWORD_GENERIC: Int = 1

const val WINBIO_PASSWORD_PACKED: Int = 2

const val WINBIO_PASSWORD_PROTECTED: Int = 3

typealias WINBIO_CREDENTIAL_STATE = Int

const val WINBIO_CREDENTIAL_NOT_SET: Int = 1

const val WINBIO_CREDENTIAL_SET: Int = 2

typealias WINBIO_CREDENTIAL_TYPE = Int

const val WINBIO_CREDENTIAL_PASSWORD: Int = 1

const val WINBIO_CREDENTIAL_ALL: Int = -1

class WINBIO_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class WINBIO_DIAGNOSTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SensorStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val VendorDiagnostics: WINBIO_DATA get() = memberAt(12L)
}

class WINBIO_ENCRYPTED_CAPTURE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Purpose: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Format: WINBIO_REGISTERED_FORMAT get() = memberAt(6L)
    val VendorFormat: GUID get() = memberAt(12L)
    var Flags: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var NonceSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WINBIO_ENGINE_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(360, 8)

    val Version: WINBIO_ADAPTER_INTERFACE_VERSION get() = memberAt(0L)
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val AdapterId: GUID get() = memberAt(16L)
    var Attach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Detach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClearContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var QueryPreferredFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var QueryIndexVectorSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var QueryHashAlgorithms: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var SetHashAlgorithm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var QuerySampleHint: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var AcceptSampleData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var ExportEngineData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var VerifyFeatureSet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var IdentifyFeatureSet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var CreateEnrollment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var UpdateEnrollment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var GetEnrollmentStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var GetEnrollmentHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var CheckForDuplicate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var CommitEnrollment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var DiscardEnrollment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var ControlUnit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var ControlUnitPrivileged: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var NotifyPowerChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var Reserved_1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var PipelineInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var PipelineCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var Activate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var Deactivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var QueryExtendedInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var IdentifyAll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var SetEnrollmentSelector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var SetEnrollmentParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var QueryExtendedEnrollmentStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var RefreshCache: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var SelectCalibrationFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var QueryCalibrationData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var SetAccountPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var CreateKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
    var IdentifyFeatureSetSecure: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var AcceptPrivateSensorTypeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(336L).value
        set(value) {
            memberAt<COpaquePointerVar>(336L).value = value
        }
    var CreateEnrollmentAuthenticated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(344L).value
        set(value) {
            memberAt<COpaquePointerVar>(344L).value = value
        }
    var IdentifyFeatureSetAuthenticated: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(352L).value
        set(value) {
            memberAt<COpaquePointerVar>(352L).value = value
        }
}

typealias WINBIO_ESS_STATE_FLAGS = Int

const val WINBIO_ESS_REQUIRES_TPM2: Int = 1

const val WINBIO_ESS_REQUIRES_VBS_CAPABLE: Int = 2

const val WINBIO_ESS_REQUIRES_NON_VBS_WINDOWS_HELLO_ABSENCE: Int = 4

const val WINBIO_ESS_REQUIRES_VBS_WINDOWS_HELLO: Int = 8

const val WINBIO_ESS_REQUIRES_VBS_RUNNING: Int = 16

const val WINBIO_ESS_REQUIRES_VBS_ENCRYPTION_KEY: Int = 32

const val WINBIO_ESS_REQUIRES_ENABLEMENT: Int = 64

const val WINBIO_ESS_MANAGED_BY_POLICY: Int = 128

const val WINBIO_ESS_REQUIRES_NON_VBS_BIOMETRIC_ENROLLMENT_ABSENCE: Int = 256

const val WINBIO_ESS_REQUIRES_VBS_BIOMETRIC_ENROLLMENT: Int = 512

const val WINBIO_ESS_REQUIRES_FACE_SENSOR: Int = 1024

const val WINBIO_ESS_REQUIRES_FPR_SENSOR: Int = 2048

const val WINBIO_ESS_REQUIRES_ISOLATED_PROCESS: Int = 4096

const val WINBIO_ESS_BLOCKED_NON_ESS_FPR: Int = 8192

const val WINBIO_ESS_BLOCKED_NON_ESS_CAMERA: Int = 16384

const val WINBIO_ESS_SOURCE_DEFAULT: Int = 32768

class WINBIO_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    class _Parameters_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(88, 4)

        class _Unclaimed_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var UnitId: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _UnclaimedIdentify_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(88, 4)

            var UnitId: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val Identity: WINBIO_IDENTITY get() = memberAt(4L)
            var SubFactor: UByte
                get() = memberAt<UByteVar>(80L).value
                set(value) {
                    memberAt<UByteVar>(80L).value = value
                }
            var RejectDetail: UInt
                get() = memberAt<UIntVar>(84L).value
                set(value) {
                    memberAt<UIntVar>(84L).value = value
                }
        }

        class _Error_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var ErrorCode: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val Unclaimed: _Unclaimed_e__Struct get() = memberAt(0L)
        val UnclaimedIdentify: _UnclaimedIdentify_e__Struct get() = memberAt(0L)
        val Error: _Error_e__Struct get() = memberAt(0L)
    }

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Parameters: _Parameters_e__Union get() = memberAt(4L)
}

class WINBIO_EXTENDED_ENGINE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Specific_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(28, 4)

        class _FacialFeatures_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            class _EnrollmentRequirements_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var Null: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
            }

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val EnrollmentRequirements: _EnrollmentRequirements_e__Struct get() = memberAt(4L)
        }

        class _Fingerprint_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(28, 4)

            class _EnrollmentRequirements_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(24, 4)

                var GeneralSamples: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var Center: UInt
                    get() = memberAt<UIntVar>(4L).value
                    set(value) {
                        memberAt<UIntVar>(4L).value = value
                    }
                var TopEdge: UInt
                    get() = memberAt<UIntVar>(8L).value
                    set(value) {
                        memberAt<UIntVar>(8L).value = value
                    }
                var BottomEdge: UInt
                    get() = memberAt<UIntVar>(12L).value
                    set(value) {
                        memberAt<UIntVar>(12L).value = value
                    }
                var LeftEdge: UInt
                    get() = memberAt<UIntVar>(16L).value
                    set(value) {
                        memberAt<UIntVar>(16L).value = value
                    }
                var RightEdge: UInt
                    get() = memberAt<UIntVar>(20L).value
                    set(value) {
                        memberAt<UIntVar>(20L).value = value
                    }
            }

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val EnrollmentRequirements: _EnrollmentRequirements_e__Struct get() = memberAt(4L)
        }

        class _Iris_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            class _EnrollmentRequirements_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var Null: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
            }

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val EnrollmentRequirements: _EnrollmentRequirements_e__Struct get() = memberAt(4L)
        }

        class _Voice_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            class _EnrollmentRequirements_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var Null: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
            }

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val EnrollmentRequirements: _EnrollmentRequirements_e__Struct get() = memberAt(4L)
        }

        var Null: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val FacialFeatures: _FacialFeatures_e__Struct get() = memberAt(0L)
        val Fingerprint: _Fingerprint_e__Struct get() = memberAt(0L)
        val Iris: _Iris_e__Struct get() = memberAt(0L)
        val Voice: _Voice_e__Struct get() = memberAt(0L)
    }

    var GenericEngineCapabilities: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Factor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Specific: _Specific_e__Union get() = memberAt(8L)
}

class WINBIO_EXTENDED_ENROLLMENT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SubFactor: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class WINBIO_EXTENDED_ENROLLMENT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(376, 8)

    class _Specific_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(352, 8)

        class _FacialFeatures_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(348, 4)

            class _OpaqueEngineData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(328, 4)

                val AdapterId: GUID get() = memberAt(0L)
                val Data: CPointer<UIntVar> get() = arrayMemberAt(16L)
            }

            val BoundingBox: platform.windows.RECT get() = memberAt(0L)
            var Distance: Int
                get() = memberAt<IntVar>(16L).value
                set(value) {
                    memberAt<IntVar>(16L).value = value
                }
            val OpaqueEngineData: _OpaqueEngineData_e__Struct get() = memberAt(20L)
        }

        class _Fingerprint_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var GeneralSamples: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Center: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var TopEdge: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var BottomEdge: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var LeftEdge: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var RightEdge: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _Iris_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(96, 8)

            class _Point3D_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(24, 8)

                var X: Double
                    get() = memberAt<DoubleVar>(0L).value
                    set(value) {
                        memberAt<DoubleVar>(0L).value = value
                    }
                var Y: Double
                    get() = memberAt<DoubleVar>(8L).value
                    set(value) {
                        memberAt<DoubleVar>(8L).value = value
                    }
                var Z: Double
                    get() = memberAt<DoubleVar>(16L).value
                    set(value) {
                        memberAt<DoubleVar>(16L).value = value
                    }
            }

            val EyeBoundingBox_1: platform.windows.RECT get() = memberAt(0L)
            val EyeBoundingBox_2: platform.windows.RECT get() = memberAt(16L)
            val PupilCenter_1: platform.windows.POINT get() = memberAt(32L)
            val PupilCenter_2: platform.windows.POINT get() = memberAt(40L)
            var Distance: Int
                get() = memberAt<IntVar>(48L).value
                set(value) {
                    memberAt<IntVar>(48L).value = value
                }
            var GridPointCompletionPercent: UInt
                get() = memberAt<UIntVar>(52L).value
                set(value) {
                    memberAt<UIntVar>(52L).value = value
                }
            var GridPointIndex: UShort
                get() = memberAt<UShortVar>(56L).value
                set(value) {
                    memberAt<UShortVar>(56L).value = value
                }
            val Point3D: _Point3D_e__Struct get() = memberAt(64L)
            var StopCaptureAndShowCriticalFeedback: Int
                get() = memberAt<IntVar>(88L).value
                set(value) {
                    memberAt<IntVar>(88L).value = value
                }
        }

        class _Voice_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Reserved: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Null: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val FacialFeatures: _FacialFeatures_e__Struct get() = memberAt(0L)
        val Fingerprint: _Fingerprint_e__Struct get() = memberAt(0L)
        val Iris: _Iris_e__Struct get() = memberAt(0L)
        val Voice: _Voice_e__Struct get() = memberAt(0L)
    }

    var TemplateStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var RejectDetail: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PercentComplete: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Factor: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var SubFactor: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val Specific: _Specific_e__Union get() = memberAt(24L)
}

class WINBIO_EXTENDED_SENSOR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1080, 4)

    class _Specific_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1072, 4)

        class _FacialFeatures_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1072, 4)

            class _HardwareInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(1044, 4)

                val ColorSensorId: CPointer<UShortVar> get() = arrayMemberAt(0L)
                val InfraredSensorId: CPointer<UShortVar> get() = arrayMemberAt(520L)
                var InfraredSensorRotationAngle: UInt
                    get() = memberAt<UIntVar>(1040L).value
                    set(value) {
                        memberAt<UIntVar>(1040L).value = value
                    }
            }

            val FrameSize: platform.windows.RECT get() = memberAt(0L)
            val FrameOffset: platform.windows.POINT get() = memberAt(16L)
            var MandatoryOrientation: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
            val HardwareInfo: _HardwareInfo_e__Struct get() = memberAt(28L)
        }

        class _Fingerprint_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Reserved: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Iris_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(28, 4)

            val FrameSize: platform.windows.RECT get() = memberAt(0L)
            val FrameOffset: platform.windows.POINT get() = memberAt(16L)
            var MandatoryOrientation: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
        }

        class _Voice_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Reserved: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Null: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val FacialFeatures: _FacialFeatures_e__Struct get() = memberAt(0L)
        val Fingerprint: _Fingerprint_e__Struct get() = memberAt(0L)
        val Iris: _Iris_e__Struct get() = memberAt(0L)
        val Voice: _Voice_e__Struct get() = memberAt(0L)
    }

    var GenericSensorCapabilities: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Factor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Specific: _Specific_e__Union get() = memberAt(8L)
}

class WINBIO_EXTENDED_STORAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Specific_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _FacialFeatures_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Fingerprint_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Iris_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Voice_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Capabilities: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Null: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val FacialFeatures: _FacialFeatures_e__Struct get() = memberAt(0L)
        val Fingerprint: _Fingerprint_e__Struct get() = memberAt(0L)
        val Iris: _Iris_e__Struct get() = memberAt(0L)
        val Voice: _Voice_e__Struct get() = memberAt(0L)
    }

    var GenericStorageCapabilities: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Factor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Specific: _Specific_e__Union get() = memberAt(8L)
}

class WINBIO_EXTENDED_UNIT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Availability: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReasonCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WINBIO_FP_BU_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var SensorAttached: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CreationResult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WINBIO_FRAMEWORK_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(384, 8)

    val Version: WINBIO_ADAPTER_INTERFACE_VERSION get() = memberAt(0L)
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val AdapterId: GUID get() = memberAt(16L)
    var SetUnitStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var VsmStorageAttach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var VsmStorageDetach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var VsmStorageClearContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var VsmStorageCreateDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var VsmStorageOpenDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var VsmStorageCloseDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var VsmStorageDeleteRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var VsmStorageNotifyPowerChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var VsmStoragePipelineInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var VsmStoragePipelineCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var VsmStorageActivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var VsmStorageDeactivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var VsmStorageQueryExtendedInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var VsmStorageCacheClear: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var VsmStorageCacheImportBegin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var VsmStorageCacheImportNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var VsmStorageCacheImportEnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var VsmStorageCacheExportBegin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var VsmStorageCacheExportNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var VsmStorageCacheExportEnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var VsmSensorAttach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var VsmSensorDetach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var VsmSensorClearContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var VsmSensorPushDataToEngine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var VsmSensorNotifyPowerChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var VsmSensorPipelineInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var VsmSensorPipelineCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var VsmSensorActivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var VsmSensorDeactivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var VsmSensorAsyncImportRawBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var VsmSensorAsyncImportSecureBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var Reserved1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var Reserved2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var Reserved3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var Reserved4: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var Reserved5: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(320L).value
        set(value) {
            memberAt<COpaquePointerVar>(320L).value = value
        }
    var AllocateMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var FreeMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(336L).value
        set(value) {
            memberAt<COpaquePointerVar>(336L).value = value
        }
    var GetProperty: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(344L).value
        set(value) {
            memberAt<COpaquePointerVar>(344L).value = value
        }
    var LockAndValidateSecureBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(352L).value
        set(value) {
            memberAt<COpaquePointerVar>(352L).value = value
        }
    var ReleaseSecureBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(360L).value
        set(value) {
            memberAt<COpaquePointerVar>(360L).value = value
        }
    var QueryAuthorizedEnrollments: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(368L).value
        set(value) {
            memberAt<COpaquePointerVar>(368L).value = value
        }
    var DecryptSample: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(376L).value
        set(value) {
            memberAt<COpaquePointerVar>(376L).value = value
        }
}

class WINBIO_GESTURE_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Size: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BiometricType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MatchType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ProtectionType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WINBIO_GET_INDICATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var IndicatorStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WINBIO_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    class _Value_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(72, 4)

        class _AccountSid_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(72, 4)

            var Size: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
        }

        var Null: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Wildcard: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val TemplateGuid: GUID get() = memberAt(0L)
        val AccountSid: _AccountSid_e__Struct get() = memberAt(0L)
        val SecureId: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Value: _Value_e__Union get() = memberAt(4L)
}

class WINBIO_NOTIFY_WAKE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Reason: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WINBIO_PIPELINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var SensorHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var EngineHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var StorageHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SensorInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var EngineInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var StorageInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SensorContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var EngineContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var StorageContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var FrameworkInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias WINBIO_POLICY_SOURCE = Int

const val WINBIO_POLICY_UNKNOWN: Int = 0

const val WINBIO_POLICY_DEFAULT: Int = 1

const val WINBIO_POLICY_LOCAL: Int = 2

const val WINBIO_POLICY_ADMIN: Int = 3

typealias WINBIO_POOL = UInt

const val WINBIO_POOL_SYSTEM: UInt = 0x1u

const val WINBIO_POOL_PRIVATE: UInt = 0x2u

class WINBIO_PRESENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(496, 8)

    class _Authorization_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(36, 4)

        var Size: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
    }

    var Factor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubFactor: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var RejectDetail: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Identity: WINBIO_IDENTITY get() = memberAt(16L)
    var TrackingId: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var Ticket: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    val Properties: WINBIO_PRESENCE_PROPERTIES get() = memberAt(112L)
    val Authorization: _Authorization_e__Struct get() = memberAt(460L)
}

class WINBIO_PRESENCE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(348, 4)

    class _FacialFeatures_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(348, 4)

        class _OpaqueEngineData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(328, 4)

            val AdapterId: GUID get() = memberAt(0L)
            val Data: CPointer<UIntVar> get() = arrayMemberAt(16L)
        }

        val BoundingBox: platform.windows.RECT get() = memberAt(0L)
        var Distance: Int
            get() = memberAt<IntVar>(16L).value
            set(value) {
                memberAt<IntVar>(16L).value = value
            }
        val OpaqueEngineData: _OpaqueEngineData_e__Struct get() = memberAt(20L)
    }

    class _Iris_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(52, 4)

        val EyeBoundingBox_1: platform.windows.RECT get() = memberAt(0L)
        val EyeBoundingBox_2: platform.windows.RECT get() = memberAt(16L)
        val PupilCenter_1: platform.windows.POINT get() = memberAt(32L)
        val PupilCenter_2: platform.windows.POINT get() = memberAt(40L)
        var Distance: Int
            get() = memberAt<IntVar>(48L).value
            set(value) {
                memberAt<IntVar>(48L).value = value
            }
    }

    val FacialFeatures: _FacialFeatures_e__Struct get() = memberAt(0L)
    val Iris: _Iris_e__Struct get() = memberAt(0L)
}

class WINBIO_PRIVATE_SENSOR_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val PrivateSensorTypeInfo: WINBIO_DATA get() = memberAt(8L)
}

class WINBIO_PROTECTION_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Identity: WINBIO_IDENTITY get() = memberAt(4L)
    val DatabaseId: GUID get() = memberAt(80L)
    var UserState: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var PolicySize: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    val Policy: CPointer<UByteVar> get() = arrayMemberAt(112L)
}

class WINBIO_REGISTERED_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Owner: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WINBIO_SECURE_BUFFER_HEADER_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ValidationTag: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class WINBIO_SECURE_CONNECTION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ModelCertificateSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IntermediateCA1Size: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var IntermediateCA2Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WINBIO_SECURE_CONNECTION_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class WINBIO_SENSOR_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1580, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val WinBioVersion: WINBIO_VERSION get() = memberAt(8L)
    var SensorType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SensorSubType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Capabilities: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ManufacturerName: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val ModelName: CPointer<UShortVar> get() = arrayMemberAt(540L)
    val SerialNumber: CPointer<UShortVar> get() = arrayMemberAt(1052L)
    val FirmwareVersion: WINBIO_VERSION get() = memberAt(1564L)
    var SupportedFormatEntries: UInt
        get() = memberAt<UIntVar>(1572L).value
        set(value) {
            memberAt<UIntVar>(1572L).value = value
        }
    val SupportedFormat: CPointer<WINBIO_REGISTERED_FORMAT> get() = arrayMemberAt(1576L)
}

class WINBIO_SENSOR_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    val Version: WINBIO_ADAPTER_INTERFACE_VERSION get() = memberAt(0L)
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val AdapterId: GUID get() = memberAt(16L)
    var Attach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Detach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClearContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var QueryStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Reset: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var SetMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var SetIndicatorStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var GetIndicatorStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var StartCapture: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var FinishCapture: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var ExportSensorData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var Cancel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var PushDataToEngine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var ControlUnit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var ControlUnitPrivileged: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var NotifyPowerChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var PipelineInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var PipelineCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var Activate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var Deactivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var QueryExtendedInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var QueryCalibrationFormats: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var SetCalibrationFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var AcceptCalibrationData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var AsyncImportRawBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var AsyncImportSecureBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var QueryPrivateSensorType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var ConnectSecure: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var StartCaptureEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var StartNotifyWake: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var FinishNotifyWake: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
}

typealias WINBIO_SETTING_SOURCE = UInt

const val WINBIO_SETTING_SOURCE_INVALID: UInt = 0x0u

const val WINBIO_SETTING_SOURCE_DEFAULT: UInt = 0x1u

const val WINBIO_SETTING_SOURCE_LOCAL: UInt = 0x3u

const val WINBIO_SETTING_SOURCE_POLICY: UInt = 0x2u

class WINBIO_SET_INDICATOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IndicatorStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WINBIO_STORAGE_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    val Version: WINBIO_ADAPTER_INTERFACE_VERSION get() = memberAt(0L)
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val AdapterId: GUID get() = memberAt(16L)
    var Attach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Detach: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ClearContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var CreateDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var EraseDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var OpenDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var CloseDatabase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var GetDataFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var GetDatabaseSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var AddRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var DeleteRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var QueryBySubject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var QueryByContent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var GetRecordCount: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var FirstRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var NextRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var GetCurrentRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var ControlUnit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var ControlUnitPrivileged: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var NotifyPowerChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var PipelineInit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var PipelineCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var Activate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var Deactivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var QueryExtendedInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var NotifyDatabaseChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var Reserved1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var Reserved2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var UpdateRecordBegin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var UpdateRecordCommit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
}

class WINBIO_STORAGE_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Identity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SubFactor: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var IndexVector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var IndexElementCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var TemplateBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var TemplateBlobSize: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var PayloadBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var PayloadBlobSize: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class WINBIO_STORAGE_SCHEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1064, 4)

    var BiometricFactor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DatabaseId: GUID get() = memberAt(4L)
    val DataFormat: GUID get() = memberAt(20L)
    var Attributes: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val FilePath: CPointer<UShortVar> get() = arrayMemberAt(40L)
    val ConnectionString: CPointer<UShortVar> get() = arrayMemberAt(552L)
}

class WINBIO_SUPPORTED_ALGORITHMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WinBioHresult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var NumberOfAlgorithms: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val AlgorithmData: WINBIO_DATA get() = memberAt(12L)
}

class WINBIO_UNIT_SCHEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2588, 4)

    var UnitId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PoolType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BiometricFactor: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SensorSubType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Capabilities: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val DeviceInstanceId: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(532L)
    val Manufacturer: CPointer<UShortVar> get() = arrayMemberAt(1044L)
    val Model: CPointer<UShortVar> get() = arrayMemberAt(1556L)
    val SerialNumber: CPointer<UShortVar> get() = arrayMemberAt(2068L)
    val FirmwareVersion: WINBIO_VERSION get() = memberAt(2580L)
}

class WINBIO_UPDATE_FIRMWARE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var PayloadSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FirmwareData: WINBIO_DATA get() = memberAt(4L)
}

class WINBIO_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WINIBIO_ENGINE_CONTEXT = Long

typealias WINIBIO_SENSOR_CONTEXT = Long

typealias WINIBIO_STORAGE_CONTEXT = Long

