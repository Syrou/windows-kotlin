@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.addressbook

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(52)

class ADRENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulReserved1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cValues: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgPropVals: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ADRLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aEntries: CPointer<ADRENTRY> get() = arrayMemberAt(8L)
}

class ADRPARM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cbABContEntryID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpABContEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulHelpContext: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpszHelpFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpfnABSDI: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpfnDismiss: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpvDismissContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpszNewEntryTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpszDestWellsTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cDestFields: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var nDestFieldFocus: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var lppszDestTitles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpulDestComps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var lpContRestriction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpHierRestriction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

const val PROP_ID_SECURE_MIN: UInt = 0x67f0u

const val PROP_ID_SECURE_MAX: UInt = 0x67ffu

const val MAPI_DIM: UInt = 0x1u

const val fMapiUnicode: UInt = 0x0u

const val hrSuccess: UInt = 0x0u

const val MAPI_P1: UInt = 0x10000000u

const val MAPI_SUBMITTED: UInt = 0x80000000u

const val MAPI_SHORTTERM: UInt = 0x80u

const val MAPI_NOTRECIP: UInt = 0x40u

const val MAPI_THISSESSION: UInt = 0x20u

const val MAPI_NOW: UInt = 0x10u

const val MAPI_NOTRESERVED: UInt = 0x8u

const val MAPI_COMPOUND: UInt = 0x80u

const val cchProfileNameMax: UInt = 0x40u

const val cchProfilePassMax: UInt = 0x40u

const val MV_FLAG: UInt = 0x1000u

const val PROP_ID_NULL: UInt = 0x0u

const val PROP_ID_INVALID: UInt = 0xffffu

const val MV_INSTANCE: UInt = 0x2000u

const val TABLE_CHANGED: UInt = 0x1u

const val TABLE_ERROR: UInt = 0x2u

const val TABLE_ROW_ADDED: UInt = 0x3u

const val TABLE_ROW_DELETED: UInt = 0x4u

const val TABLE_ROW_MODIFIED: UInt = 0x5u

const val TABLE_SORT_DONE: UInt = 0x6u

const val TABLE_RESTRICT_DONE: UInt = 0x7u

const val TABLE_SETCOL_DONE: UInt = 0x8u

const val TABLE_RELOAD: UInt = 0x9u

const val szMAPINotificationMsg: String = "MAPI Notify window message"

const val MAPI_ERROR_VERSION: Int = 0

const val MAPI_USE_DEFAULT: UInt = 0x40u

const val MNID_ID: UInt = 0x0u

const val MNID_STRING: UInt = 0x1u

const val WAB_LOCAL_CONTAINERS: UInt = 0x100000u

const val WAB_PROFILE_CONTENTS: UInt = 0x200000u

const val WAB_IGNORE_PROFILES: UInt = 0x800000u

const val MAPI_ONE_OFF_NO_RICH_INFO: UInt = 0x1u

const val UI_SERVICE: UInt = 0x2u

const val SERVICE_UI_ALWAYS: UInt = 0x2u

const val SERVICE_UI_ALLOWED: UInt = 0x10u

const val UI_CURRENT_PROVIDER_FIRST: UInt = 0x4u

const val WABOBJECT_LDAPURL_RETURN_MAILUSER: UInt = 0x1u

const val WABOBJECT_ME_NEW: UInt = 0x1u

const val WABOBJECT_ME_NOCREATE: UInt = 0x2u

const val WAB_VCARD_FILE: UInt = 0x0u

const val WAB_VCARD_STREAM: UInt = 0x1u

const val WAB_USE_OE_SENDMAIL: UInt = 0x1u

const val WAB_ENABLE_PROFILES: UInt = 0x400000u

const val WAB_DISPLAY_LDAPURL: UInt = 0x1u

const val WAB_CONTEXT_ADRLIST: UInt = 0x2u

const val WAB_DISPLAY_ISNTDS: UInt = 0x4u

const val WAB_DLL_NAME: String = "WAB32.DLL"

const val WAB_DLL_PATH_KEY: String = "Software\\Microsoft\\WAB\\DLLPath"

const val E_IMAPI_REQUEST_CANCELLED: Int = -1062600702

const val E_IMAPI_RECORDER_REQUIRED: Int = -1062600701

const val S_IMAPI_SPEEDADJUSTED: Int = 11141124

const val S_IMAPI_ROTATIONADJUSTED: Int = 11141125

const val S_IMAPI_BOTHADJUSTED: Int = 11141126

const val E_IMAPI_BURN_VERIFICATION_FAILED: Int = -1062600697

const val S_IMAPI_COMMAND_HAS_SENSE_DATA: Int = 11141632

const val E_IMAPI_RECORDER_NO_SUCH_MODE_PAGE: Int = -1062600191

const val E_IMAPI_RECORDER_MEDIA_NO_MEDIA: Int = -1062600190

const val E_IMAPI_RECORDER_MEDIA_INCOMPATIBLE: Int = -1062600189

const val E_IMAPI_RECORDER_MEDIA_UPSIDE_DOWN: Int = -1062600188

const val E_IMAPI_RECORDER_MEDIA_BECOMING_READY: Int = -1062600187

const val E_IMAPI_RECORDER_MEDIA_FORMAT_IN_PROGRESS: Int = -1062600186

const val E_IMAPI_RECORDER_MEDIA_BUSY: Int = -1062600185

const val E_IMAPI_RECORDER_INVALID_MODE_PARAMETERS: Int = -1062600184

const val E_IMAPI_RECORDER_MEDIA_WRITE_PROTECTED: Int = -1062600183

const val E_IMAPI_RECORDER_NO_SUCH_FEATURE: Int = -1062600182

const val E_IMAPI_RECORDER_FEATURE_IS_NOT_CURRENT: Int = -1062600181

const val E_IMAPI_RECORDER_GET_CONFIGURATION_NOT_SUPPORTED: Int = -1062600180

const val E_IMAPI_RECORDER_COMMAND_TIMEOUT: Int = -1062600179

const val E_IMAPI_RECORDER_DVD_STRUCTURE_NOT_PRESENT: Int = -1062600178

const val E_IMAPI_RECORDER_MEDIA_SPEED_MISMATCH: Int = -1062600177

const val E_IMAPI_RECORDER_LOCKED: Int = -1062600176

const val E_IMAPI_RECORDER_CLIENT_NAME_IS_NOT_VALID: Int = -1062600175

const val E_IMAPI_RECORDER_MEDIA_NOT_FORMATTED: Int = -1062600174

const val E_IMAPI_RECORDER_INVALID_RESPONSE_FROM_DEVICE: Int = -1062599937

const val E_IMAPI_LOSS_OF_STREAMING: Int = -1062599936

const val E_IMAPI_UNEXPECTED_RESPONSE_FROM_DEVICE: Int = -1062599935

const val S_IMAPI_WRITE_NOT_IN_PROGRESS: Int = 11141890

const val E_IMAPI_DF2DATA_WRITE_IN_PROGRESS: Int = -1062599680

const val E_IMAPI_DF2DATA_WRITE_NOT_IN_PROGRESS: Int = -1062599679

const val E_IMAPI_DF2DATA_INVALID_MEDIA_STATE: Int = -1062599678

const val E_IMAPI_DF2DATA_STREAM_NOT_SUPPORTED: Int = -1062599677

const val E_IMAPI_DF2DATA_STREAM_TOO_LARGE_FOR_CURRENT_MEDIA: Int = -1062599676

const val E_IMAPI_DF2DATA_MEDIA_NOT_BLANK: Int = -1062599675

const val E_IMAPI_DF2DATA_MEDIA_IS_NOT_SUPPORTED: Int = -1062599674

const val E_IMAPI_DF2DATA_RECORDER_NOT_SUPPORTED: Int = -1062599673

const val E_IMAPI_DF2DATA_CLIENT_NAME_IS_NOT_VALID: Int = -1062599672

const val E_IMAPI_DF2TAO_WRITE_IN_PROGRESS: Int = -1062599424

const val E_IMAPI_DF2TAO_WRITE_NOT_IN_PROGRESS: Int = -1062599423

const val E_IMAPI_DF2TAO_MEDIA_IS_NOT_PREPARED: Int = -1062599422

const val E_IMAPI_DF2TAO_MEDIA_IS_PREPARED: Int = -1062599421

const val E_IMAPI_DF2TAO_PROPERTY_FOR_BLANK_MEDIA_ONLY: Int = -1062599420

const val E_IMAPI_DF2TAO_TABLE_OF_CONTENTS_EMPTY_DISC: Int = -1062599419

const val E_IMAPI_DF2TAO_MEDIA_IS_NOT_BLANK: Int = -1062599418

const val E_IMAPI_DF2TAO_MEDIA_IS_NOT_SUPPORTED: Int = -1062599417

const val E_IMAPI_DF2TAO_TRACK_LIMIT_REACHED: Int = -1062599416

const val E_IMAPI_DF2TAO_NOT_ENOUGH_SPACE: Int = -1062599415

const val E_IMAPI_DF2TAO_NO_RECORDER_SPECIFIED: Int = -1062599414

const val E_IMAPI_DF2TAO_INVALID_ISRC: Int = -1062599413

const val E_IMAPI_DF2TAO_INVALID_MCN: Int = -1062599412

const val E_IMAPI_DF2TAO_STREAM_NOT_SUPPORTED: Int = -1062599411

const val E_IMAPI_DF2TAO_RECORDER_NOT_SUPPORTED: Int = -1062599410

const val E_IMAPI_DF2TAO_CLIENT_NAME_IS_NOT_VALID: Int = -1062599409

const val E_IMAPI_DF2RAW_WRITE_IN_PROGRESS: Int = -1062599168

const val E_IMAPI_DF2RAW_WRITE_NOT_IN_PROGRESS: Int = -1062599167

const val E_IMAPI_DF2RAW_MEDIA_IS_NOT_PREPARED: Int = -1062599166

const val E_IMAPI_DF2RAW_MEDIA_IS_PREPARED: Int = -1062599165

const val E_IMAPI_DF2RAW_CLIENT_NAME_IS_NOT_VALID: Int = -1062599164

const val E_IMAPI_DF2RAW_MEDIA_IS_NOT_BLANK: Int = -1062599162

const val E_IMAPI_DF2RAW_MEDIA_IS_NOT_SUPPORTED: Int = -1062599161

const val E_IMAPI_DF2RAW_NOT_ENOUGH_SPACE: Int = -1062599159

const val E_IMAPI_DF2RAW_NO_RECORDER_SPECIFIED: Int = -1062599158

const val E_IMAPI_DF2RAW_STREAM_NOT_SUPPORTED: Int = -1062599155

const val E_IMAPI_DF2RAW_DATA_BLOCK_TYPE_NOT_SUPPORTED: Int = -1062599154

const val E_IMAPI_DF2RAW_STREAM_LEADIN_TOO_SHORT: Int = -1062599153

const val E_IMAPI_DF2RAW_RECORDER_NOT_SUPPORTED: Int = -1062599152

const val E_IMAPI_ERASE_RECORDER_IN_USE: Int = -2136340224

const val E_IMAPI_ERASE_ONLY_ONE_RECORDER_SUPPORTED: Int = -2136340223

const val E_IMAPI_ERASE_DISC_INFORMATION_TOO_SMALL: Int = -2136340222

const val E_IMAPI_ERASE_MODE_PAGE_2A_TOO_SMALL: Int = -2136340221

const val E_IMAPI_ERASE_MEDIA_IS_NOT_ERASABLE: Int = -2136340220

const val E_IMAPI_ERASE_DRIVE_FAILED_ERASE_COMMAND: Int = -2136340219

const val E_IMAPI_ERASE_TOOK_LONGER_THAN_ONE_HOUR: Int = -2136340218

const val E_IMAPI_ERASE_UNEXPECTED_DRIVE_RESPONSE_DURING_ERASE: Int = -2136340217

const val E_IMAPI_ERASE_DRIVE_FAILED_SPINUP_COMMAND: Int = -2136340216

const val E_IMAPI_ERASE_MEDIA_IS_NOT_SUPPORTED: Int = -1062598391

const val E_IMAPI_ERASE_RECORDER_NOT_SUPPORTED: Int = -1062598390

const val E_IMAPI_ERASE_CLIENT_NAME_IS_NOT_VALID: Int = -1062598389

const val E_IMAPI_RAW_IMAGE_IS_READ_ONLY: Int = -2136339968

const val E_IMAPI_RAW_IMAGE_TOO_MANY_TRACKS: Int = -2136339967

const val E_IMAPI_RAW_IMAGE_SECTOR_TYPE_NOT_SUPPORTED: Int = -2136339966

const val E_IMAPI_RAW_IMAGE_NO_TRACKS: Int = -2136339965

const val E_IMAPI_RAW_IMAGE_TRACKS_ALREADY_ADDED: Int = -2136339964

const val E_IMAPI_RAW_IMAGE_INSUFFICIENT_SPACE: Int = -2136339963

const val E_IMAPI_RAW_IMAGE_TOO_MANY_TRACK_INDEXES: Int = -2136339962

const val E_IMAPI_RAW_IMAGE_TRACK_INDEX_NOT_FOUND: Int = -2136339961

const val S_IMAPI_RAW_IMAGE_TRACK_INDEX_ALREADY_EXISTS: Int = 11143688

const val E_IMAPI_RAW_IMAGE_TRACK_INDEX_OFFSET_ZERO_CANNOT_BE_CLEARED: Int = -2136339959

const val E_IMAPI_RAW_IMAGE_TRACK_INDEX_TOO_CLOSE_TO_OTHER_INDEX: Int = -2136339958

const val FACILITY_IMAPI2: UInt = 0xaau

const val IMAPI_E_FSI_INTERNAL_ERROR: Int = -1062555392

const val IMAPI_E_INVALID_PARAM: Int = -1062555391

const val IMAPI_E_READONLY: Int = -1062555390

const val IMAPI_E_NO_OUTPUT: Int = -1062555389

const val IMAPI_E_INVALID_VOLUME_NAME: Int = -1062555388

const val IMAPI_E_INVALID_DATE: Int = -1062555387

const val IMAPI_E_FILE_SYSTEM_NOT_EMPTY: Int = -1062555386

const val IMAPI_E_NOT_FILE: Int = -1062555384

const val IMAPI_E_NOT_DIR: Int = -1062555383

const val IMAPI_E_DIR_NOT_EMPTY: Int = -1062555382

const val IMAPI_E_NOT_IN_FILE_SYSTEM: Int = -1062555381

const val IMAPI_E_INVALID_PATH: Int = -1062555376

const val IMAPI_E_RESTRICTED_NAME_VIOLATION: Int = -1062555375

const val IMAPI_E_DUP_NAME: Int = -1062555374

const val IMAPI_E_NO_UNIQUE_NAME: Int = -1062555373

const val IMAPI_E_ITEM_NOT_FOUND: Int = -1062555368

const val IMAPI_E_FILE_NOT_FOUND: Int = -1062555367

const val IMAPI_E_DIR_NOT_FOUND: Int = -1062555366

const val IMAPI_E_IMAGE_SIZE_LIMIT: Int = -1062555360

const val IMAPI_E_IMAGE_TOO_BIG: Int = -1062555359

const val IMAPI_E_DATA_STREAM_INCONSISTENCY: Int = -1062555352

const val IMAPI_E_DATA_STREAM_READ_FAILURE: Int = -1062555351

const val IMAPI_E_DATA_STREAM_CREATE_FAILURE: Int = -1062555350

const val IMAPI_E_DIRECTORY_READ_FAILURE: Int = -1062555349

const val IMAPI_E_TOO_MANY_DIRS: Int = -1062555344

const val IMAPI_E_ISO9660_LEVELS: Int = -1062555343

const val IMAPI_E_DATA_TOO_BIG: Int = -1062555342

const val IMAPI_E_INCOMPATIBLE_PREVIOUS_SESSION: Int = -1062555341

const val IMAPI_E_STASHFILE_OPEN_FAILURE: Int = -1062555336

const val IMAPI_E_STASHFILE_SEEK_FAILURE: Int = -1062555335

const val IMAPI_E_STASHFILE_WRITE_FAILURE: Int = -1062555334

const val IMAPI_E_STASHFILE_READ_FAILURE: Int = -1062555333

const val IMAPI_E_INVALID_WORKING_DIRECTORY: Int = -1062555328

const val IMAPI_E_WORKING_DIRECTORY_SPACE: Int = -1062555327

const val IMAPI_E_STASHFILE_MOVE: Int = -1062555326

const val IMAPI_E_BOOT_IMAGE_DATA: Int = -1062555320

const val IMAPI_E_BOOT_OBJECT_CONFLICT: Int = -1062555319

const val IMAPI_E_BOOT_EMULATION_IMAGE_SIZE_MISMATCH: Int = -1062555318

const val IMAPI_E_EMPTY_DISC: Int = -1062555312

const val IMAPI_E_NO_SUPPORTED_FILE_SYSTEM: Int = -1062555311

const val IMAPI_E_FILE_SYSTEM_NOT_FOUND: Int = -1062555310

const val IMAPI_E_FILE_SYSTEM_READ_CONSISTENCY_ERROR: Int = -1062555309

const val IMAPI_E_FILE_SYSTEM_FEATURE_NOT_SUPPORTED: Int = -1062555308

const val IMAPI_E_IMPORT_TYPE_COLLISION_FILE_EXISTS_AS_DIRECTORY: Int = -1062555307

const val IMAPI_E_IMPORT_SEEK_FAILURE: Int = -1062555306

const val IMAPI_E_IMPORT_READ_FAILURE: Int = -1062555305

const val IMAPI_E_DISC_MISMATCH: Int = -1062555304

const val IMAPI_E_IMPORT_MEDIA_NOT_ALLOWED: Int = -1062555303

const val IMAPI_E_UDF_NOT_WRITE_COMPATIBLE: Int = -1062555302

const val IMAPI_E_INCOMPATIBLE_MULTISESSION_TYPE: Int = -1062555301

const val IMAPI_E_NO_COMPATIBLE_MULTISESSION_TYPE: Int = -1062555300

const val IMAPI_E_MULTISESSION_NOT_SET: Int = -1062555299

const val IMAPI_E_IMPORT_TYPE_COLLISION_DIRECTORY_EXISTS_AS_FILE: Int = -1062555298

const val IMAPI_S_IMAGE_FEATURE_NOT_SUPPORTED: Int = 11186527

const val IMAPI_E_PROPERTY_NOT_ACCESSIBLE: Int = -1062555296

const val IMAPI_E_UDF_REVISION_CHANGE_NOT_ALLOWED: Int = -1062555295

const val IMAPI_E_BAD_MULTISESSION_PARAMETER: Int = -1062555294

const val IMAPI_E_FILE_SYSTEM_CHANGE_NOT_ALLOWED: Int = -1062555293

const val IMAPI_E_IMAGEMANAGER_IMAGE_NOT_ALIGNED: Int = -1062555136

const val IMAPI_E_IMAGEMANAGER_NO_VALID_VD_FOUND: Int = -1062555135

const val IMAPI_E_IMAGEMANAGER_NO_IMAGE: Int = -1062555134

const val IMAPI_E_IMAGEMANAGER_IMAGE_TOO_BIG: Int = -1062555133

const val MAPI_E_CALL_FAILED: Int = -2147467259

const val MAPI_E_NOT_ENOUGH_MEMORY: Int = -2147024882

const val MAPI_E_INVALID_PARAMETER: Int = -2147024809

const val MAPI_E_INTERFACE_NOT_SUPPORTED: Int = -2147467262

const val MAPI_E_NO_ACCESS: Int = -2147024891

const val TAD_ALL_ROWS: UInt = 0x1u

const val PRILOWEST: Int = -32768

const val PRIHIGHEST: UInt = 0x7fffu

const val PRIUSER: UInt = 0x0u

const val OPENSTREAMONFILE: String = "OpenStreamOnFile"

const val szHrDispatchNotifications: String = "HrDispatchNotifications"

const val szScCreateConversationIndex: String = "ScCreateConversationIndex"

fun CreateTable(lpInterface: CPointer<*>?, lpAllocateBuffer: CPointer<*>?, lpAllocateMore: CPointer<*>?, lpFreeBuffer: CPointer<*>?, lpvReserved: CPointer<*>?, ulTableType: UInt, ulPropTagIndexColumn: UInt, lpSPropTagArrayColumns: CPointer<*>?, lppTableData: CPointer<*>?): Int = proc(procs, 0, "rtm.dll", "CreateTable").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(lpInterface), address(lpAllocateBuffer), address(lpAllocateMore), address(lpFreeBuffer), address(lpvReserved), ulTableType.toInt(), ulPropTagIndexColumn.toInt(), address(lpSPropTagArrayColumns), address(lppTableData))

fun CreateTable(lpInterface: CValuesRef<*>?, lpAllocateBuffer: CValuesRef<*>?, lpAllocateMore: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?, lpvReserved: CValuesRef<*>?, ulTableType: UInt, ulPropTagIndexColumn: UInt, lpSPropTagArrayColumns: CValuesRef<*>?, lppTableData: CValuesRef<*>?): Int = memScoped { CreateTable(lpInterface?.getPointer(this), lpAllocateBuffer?.getPointer(this), lpAllocateMore?.getPointer(this), lpFreeBuffer?.getPointer(this), lpvReserved?.getPointer(this), ulTableType, ulPropTagIndexColumn, lpSPropTagArrayColumns?.getPointer(this), lppTableData?.getPointer(this)) }

fun CreateIProp(lpInterface: CPointer<*>?, lpAllocateBuffer: CPointer<*>?, lpAllocateMore: CPointer<*>?, lpFreeBuffer: CPointer<*>?, lpvReserved: CPointer<*>?, lppPropData: CPointer<*>?): Int = proc(procs, 1, "MAPI32.dll", "CreateIProp").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpInterface), address(lpAllocateBuffer), address(lpAllocateMore), address(lpFreeBuffer), address(lpvReserved), address(lppPropData))

fun CreateIProp(lpInterface: CValuesRef<*>?, lpAllocateBuffer: CValuesRef<*>?, lpAllocateMore: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?, lpvReserved: CValuesRef<*>?, lppPropData: CValuesRef<*>?): Int = memScoped { CreateIProp(lpInterface?.getPointer(this), lpAllocateBuffer?.getPointer(this), lpAllocateMore?.getPointer(this), lpFreeBuffer?.getPointer(this), lpvReserved?.getPointer(this), lppPropData?.getPointer(this)) }

fun MAPIInitIdle(lpvReserved: CPointer<*>?): Int = proc(procs, 2, "MAPI32.dll", "MAPIInitIdle").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpvReserved))

fun MAPIInitIdle(lpvReserved: CValuesRef<*>?): Int = memScoped { MAPIInitIdle(lpvReserved?.getPointer(this)) }

fun MAPIDeinitIdle(): Unit = proc(procs, 3, "MAPI32.dll", "MAPIDeinitIdle").toCPointer<CFunction<() -> Unit>>()!!()

fun FtgRegisterIdleRoutine(lpfnIdle: CPointer<*>?, lpvIdleParam: CPointer<*>?, priIdle: Short, csecIdle: UInt, iroIdle: UShort): COpaquePointer? = proc(procs, 4, "MAPI32.dll", "FtgRegisterIdleRoutine").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Long>>()!!(address(lpfnIdle), address(lpvIdleParam), priIdle.toInt(), csecIdle.toInt(), iroIdle.toInt()).toCPointer<COpaque>()

fun FtgRegisterIdleRoutine(lpfnIdle: CValuesRef<*>?, lpvIdleParam: CValuesRef<*>?, priIdle: Short, csecIdle: UInt, iroIdle: UShort): COpaquePointer? = memScoped { FtgRegisterIdleRoutine(lpfnIdle?.getPointer(this), lpvIdleParam?.getPointer(this), priIdle, csecIdle, iroIdle) }

fun DeregisterIdleRoutine(ftg: CPointer<*>?): Unit = proc(procs, 5, "MAPI32.dll", "DeregisterIdleRoutine").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ftg))

fun DeregisterIdleRoutine(ftg: CValuesRef<*>?): Unit = memScoped { DeregisterIdleRoutine(ftg?.getPointer(this)) }

fun EnableIdleRoutine(ftg: CPointer<*>?, fEnable: Int): Unit = proc(procs, 6, "MAPI32.dll", "EnableIdleRoutine").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(ftg), fEnable)

fun EnableIdleRoutine(ftg: CValuesRef<*>?, fEnable: Int): Unit = memScoped { EnableIdleRoutine(ftg?.getPointer(this), fEnable) }

fun ChangeIdleRoutine(ftg: CPointer<*>?, lpfnIdle: CPointer<*>?, lpvIdleParam: CPointer<*>?, priIdle: Short, csecIdle: UInt, iroIdle: UShort, ircIdle: UShort): Unit = proc(procs, 7, "MAPI32.dll", "ChangeIdleRoutine").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int) -> Unit>>()!!(address(ftg), address(lpfnIdle), address(lpvIdleParam), priIdle.toInt(), csecIdle.toInt(), iroIdle.toInt(), ircIdle.toInt())

fun ChangeIdleRoutine(ftg: CValuesRef<*>?, lpfnIdle: CValuesRef<*>?, lpvIdleParam: CValuesRef<*>?, priIdle: Short, csecIdle: UInt, iroIdle: UShort, ircIdle: UShort): Unit = memScoped { ChangeIdleRoutine(ftg?.getPointer(this), lpfnIdle?.getPointer(this), lpvIdleParam?.getPointer(this), priIdle, csecIdle, iroIdle, ircIdle) }

fun MAPIGetDefaultMalloc(): COpaquePointer? = proc(procs, 8, "MAPI32.dll", "MAPIGetDefaultMalloc").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun OpenStreamOnFile(lpAllocateBuffer: CPointer<*>?, lpFreeBuffer: CPointer<*>?, ulFlags: UInt, lpszFileName: CPointer<*>?, lpszPrefix: CPointer<*>?, lppStream: CPointer<*>?): Int = proc(procs, 9, "MAPI32.dll", "OpenStreamOnFile").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(lpAllocateBuffer), address(lpFreeBuffer), ulFlags.toInt(), address(lpszFileName), address(lpszPrefix), address(lppStream))

fun OpenStreamOnFile(lpAllocateBuffer: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?, ulFlags: UInt, lpszFileName: CValuesRef<*>?, lpszPrefix: CValuesRef<*>?, lppStream: CValuesRef<*>?): Int = memScoped { OpenStreamOnFile(lpAllocateBuffer?.getPointer(this), lpFreeBuffer?.getPointer(this), ulFlags, lpszFileName?.getPointer(this), lpszPrefix?.getPointer(this), lppStream?.getPointer(this)) }

fun PropCopyMore(lpSPropValueDest: CPointer<*>?, lpSPropValueSrc: CPointer<*>?, lpfAllocMore: CPointer<*>?, lpvObject: CPointer<*>?): Int = proc(procs, 10, "MAPI32.dll", "PropCopyMore").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpSPropValueDest), address(lpSPropValueSrc), address(lpfAllocMore), address(lpvObject))

fun PropCopyMore(lpSPropValueDest: CValuesRef<*>?, lpSPropValueSrc: CValuesRef<*>?, lpfAllocMore: CValuesRef<*>?, lpvObject: CValuesRef<*>?): Int = memScoped { PropCopyMore(lpSPropValueDest?.getPointer(this), lpSPropValueSrc?.getPointer(this), lpfAllocMore?.getPointer(this), lpvObject?.getPointer(this)) }

fun UlPropSize(lpSPropValue: CPointer<*>?): UInt = proc(procs, 11, "MAPI32.dll", "UlPropSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpSPropValue)).toUInt()

fun UlPropSize(lpSPropValue: CValuesRef<*>?): UInt = memScoped { UlPropSize(lpSPropValue?.getPointer(this)) }

fun FEqualNames(lpName1: CPointer<*>?, lpName2: CPointer<*>?): Int = proc(procs, 12, "MAPI32.dll", "FEqualNames").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpName1), address(lpName2))

fun FEqualNames(lpName1: CValuesRef<*>?, lpName2: CValuesRef<*>?): Int = memScoped { FEqualNames(lpName1?.getPointer(this), lpName2?.getPointer(this)) }

fun FPropContainsProp(lpSPropValueDst: CPointer<*>?, lpSPropValueSrc: CPointer<*>?, ulFuzzyLevel: UInt): Int = proc(procs, 13, "MAPI32.dll", "FPropContainsProp").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpSPropValueDst), address(lpSPropValueSrc), ulFuzzyLevel.toInt())

fun FPropContainsProp(lpSPropValueDst: CValuesRef<*>?, lpSPropValueSrc: CValuesRef<*>?, ulFuzzyLevel: UInt): Int = memScoped { FPropContainsProp(lpSPropValueDst?.getPointer(this), lpSPropValueSrc?.getPointer(this), ulFuzzyLevel) }

fun FPropCompareProp(lpSPropValue1: CPointer<*>?, ulRelOp: UInt, lpSPropValue2: CPointer<*>?): Int = proc(procs, 14, "MAPI32.dll", "FPropCompareProp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpSPropValue1), ulRelOp.toInt(), address(lpSPropValue2))

fun FPropCompareProp(lpSPropValue1: CValuesRef<*>?, ulRelOp: UInt, lpSPropValue2: CValuesRef<*>?): Int = memScoped { FPropCompareProp(lpSPropValue1?.getPointer(this), ulRelOp, lpSPropValue2?.getPointer(this)) }

fun LPropCompareProp(lpSPropValueA: CPointer<*>?, lpSPropValueB: CPointer<*>?): Int = proc(procs, 15, "MAPI32.dll", "LPropCompareProp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpSPropValueA), address(lpSPropValueB))

fun LPropCompareProp(lpSPropValueA: CValuesRef<*>?, lpSPropValueB: CValuesRef<*>?): Int = memScoped { LPropCompareProp(lpSPropValueA?.getPointer(this), lpSPropValueB?.getPointer(this)) }

fun HrAddColumns(lptbl: CPointer<*>?, lpproptagColumnsNew: CPointer<*>?, lpAllocateBuffer: CPointer<*>?, lpFreeBuffer: CPointer<*>?): Int = proc(procs, 16, "MAPI32.dll", "HrAddColumns").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lptbl), address(lpproptagColumnsNew), address(lpAllocateBuffer), address(lpFreeBuffer))

fun HrAddColumns(lptbl: CValuesRef<*>?, lpproptagColumnsNew: CValuesRef<*>?, lpAllocateBuffer: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?): Int = memScoped { HrAddColumns(lptbl?.getPointer(this), lpproptagColumnsNew?.getPointer(this), lpAllocateBuffer?.getPointer(this), lpFreeBuffer?.getPointer(this)) }

fun HrAddColumnsEx(lptbl: CPointer<*>?, lpproptagColumnsNew: CPointer<*>?, lpAllocateBuffer: CPointer<*>?, lpFreeBuffer: CPointer<*>?, lpfnFilterColumns: Long): Int = proc(procs, 17, "MAPI32.dll", "HrAddColumnsEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lptbl), address(lpproptagColumnsNew), address(lpAllocateBuffer), address(lpFreeBuffer), lpfnFilterColumns)

fun HrAddColumnsEx(lptbl: CValuesRef<*>?, lpproptagColumnsNew: CValuesRef<*>?, lpAllocateBuffer: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?, lpfnFilterColumns: Long): Int = memScoped { HrAddColumnsEx(lptbl?.getPointer(this), lpproptagColumnsNew?.getPointer(this), lpAllocateBuffer?.getPointer(this), lpFreeBuffer?.getPointer(this), lpfnFilterColumns) }

fun HrAllocAdviseSink(lpfnCallback: CPointer<*>?, lpvContext: CPointer<*>?, lppAdviseSink: CPointer<*>?): Int = proc(procs, 18, "MAPI32.dll", "HrAllocAdviseSink").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpfnCallback), address(lpvContext), address(lppAdviseSink))

fun HrAllocAdviseSink(lpfnCallback: CValuesRef<*>?, lpvContext: CValuesRef<*>?, lppAdviseSink: CValuesRef<*>?): Int = memScoped { HrAllocAdviseSink(lpfnCallback?.getPointer(this), lpvContext?.getPointer(this), lppAdviseSink?.getPointer(this)) }

fun HrThisThreadAdviseSink(lpAdviseSink: CPointer<*>?, lppAdviseSink: CPointer<*>?): Int = proc(procs, 19, "MAPI32.dll", "HrThisThreadAdviseSink").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpAdviseSink), address(lppAdviseSink))

fun HrThisThreadAdviseSink(lpAdviseSink: CValuesRef<*>?, lppAdviseSink: CValuesRef<*>?): Int = memScoped { HrThisThreadAdviseSink(lpAdviseSink?.getPointer(this), lppAdviseSink?.getPointer(this)) }

fun HrDispatchNotifications(ulFlags: UInt): Int = proc(procs, 20, "MAPI32.dll", "HrDispatchNotifications").toCPointer<CFunction<(Int) -> Int>>()!!(ulFlags.toInt())

fun BuildDisplayTable(lpAllocateBuffer: CPointer<*>?, lpAllocateMore: CPointer<*>?, lpFreeBuffer: CPointer<*>?, lpMalloc: CPointer<*>?, hInstance: CPointer<*>?, cPages: UInt, lpPage: CPointer<*>?, ulFlags: UInt, lppTable: CPointer<*>?, lppTblData: CPointer<*>?): Int = proc(procs, 21, "MAPI32.dll", "BuildDisplayTable").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(lpAllocateBuffer), address(lpAllocateMore), address(lpFreeBuffer), address(lpMalloc), address(hInstance), cPages.toInt(), address(lpPage), ulFlags.toInt(), address(lppTable), address(lppTblData))

fun BuildDisplayTable(lpAllocateBuffer: CValuesRef<*>?, lpAllocateMore: CValuesRef<*>?, lpFreeBuffer: CValuesRef<*>?, lpMalloc: CValuesRef<*>?, hInstance: CValuesRef<*>?, cPages: UInt, lpPage: CValuesRef<*>?, ulFlags: UInt, lppTable: CValuesRef<*>?, lppTblData: CValuesRef<*>?): Int = memScoped { BuildDisplayTable(lpAllocateBuffer?.getPointer(this), lpAllocateMore?.getPointer(this), lpFreeBuffer?.getPointer(this), lpMalloc?.getPointer(this), hInstance?.getPointer(this), cPages, lpPage?.getPointer(this), ulFlags, lppTable?.getPointer(this), lppTblData?.getPointer(this)) }

fun ScCountNotifications(cNotifications: Int, lpNotifications: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 22, "MAPI32.dll", "ScCountNotifications").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cNotifications, address(lpNotifications), address(lpcb))

fun ScCountNotifications(cNotifications: Int, lpNotifications: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ScCountNotifications(cNotifications, lpNotifications?.getPointer(this), lpcb?.getPointer(this)) }

fun ScCopyNotifications(cNotification: Int, lpNotifications: CPointer<*>?, lpvDst: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 23, "MAPI32.dll", "ScCopyNotifications").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cNotification, address(lpNotifications), address(lpvDst), address(lpcb))

fun ScCopyNotifications(cNotification: Int, lpNotifications: CValuesRef<*>?, lpvDst: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ScCopyNotifications(cNotification, lpNotifications?.getPointer(this), lpvDst?.getPointer(this), lpcb?.getPointer(this)) }

fun ScRelocNotifications(cNotification: Int, lpNotifications: CPointer<*>?, lpvBaseOld: CPointer<*>?, lpvBaseNew: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 24, "MAPI32.dll", "ScRelocNotifications").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(cNotification, address(lpNotifications), address(lpvBaseOld), address(lpvBaseNew), address(lpcb))

fun ScRelocNotifications(cNotification: Int, lpNotifications: CValuesRef<*>?, lpvBaseOld: CValuesRef<*>?, lpvBaseNew: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ScRelocNotifications(cNotification, lpNotifications?.getPointer(this), lpvBaseOld?.getPointer(this), lpvBaseNew?.getPointer(this), lpcb?.getPointer(this)) }

fun ScCountProps(cValues: Int, lpPropArray: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 25, "MAPI32.dll", "ScCountProps").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cValues, address(lpPropArray), address(lpcb))

fun ScCountProps(cValues: Int, lpPropArray: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ScCountProps(cValues, lpPropArray?.getPointer(this), lpcb?.getPointer(this)) }

fun LpValFindProp(ulPropTag: UInt, cValues: UInt, lpPropArray: CPointer<*>?): COpaquePointer? = proc(procs, 26, "MAPI32.dll", "LpValFindProp").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(ulPropTag.toInt(), cValues.toInt(), address(lpPropArray)).toCPointer<COpaque>()

fun LpValFindProp(ulPropTag: UInt, cValues: UInt, lpPropArray: CValuesRef<*>?): COpaquePointer? = memScoped { LpValFindProp(ulPropTag, cValues, lpPropArray?.getPointer(this)) }

fun ScCopyProps(cValues: Int, lpPropArray: CPointer<*>?, lpvDst: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 27, "MAPI32.dll", "ScCopyProps").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cValues, address(lpPropArray), address(lpvDst), address(lpcb))

fun ScCopyProps(cValues: Int, lpPropArray: CValuesRef<*>?, lpvDst: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ScCopyProps(cValues, lpPropArray?.getPointer(this), lpvDst?.getPointer(this), lpcb?.getPointer(this)) }

fun ScRelocProps(cValues: Int, lpPropArray: CPointer<*>?, lpvBaseOld: CPointer<*>?, lpvBaseNew: CPointer<*>?, lpcb: CPointer<*>?): Int = proc(procs, 28, "MAPI32.dll", "ScRelocProps").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(cValues, address(lpPropArray), address(lpvBaseOld), address(lpvBaseNew), address(lpcb))

fun ScRelocProps(cValues: Int, lpPropArray: CValuesRef<*>?, lpvBaseOld: CValuesRef<*>?, lpvBaseNew: CValuesRef<*>?, lpcb: CValuesRef<*>?): Int = memScoped { ScRelocProps(cValues, lpPropArray?.getPointer(this), lpvBaseOld?.getPointer(this), lpvBaseNew?.getPointer(this), lpcb?.getPointer(this)) }

fun ScDupPropset(cValues: Int, lpPropArray: CPointer<*>?, lpAllocateBuffer: CPointer<*>?, lppPropArray: CPointer<*>?): Int = proc(procs, 29, "MAPI32.dll", "ScDupPropset").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cValues, address(lpPropArray), address(lpAllocateBuffer), address(lppPropArray))

fun ScDupPropset(cValues: Int, lpPropArray: CValuesRef<*>?, lpAllocateBuffer: CValuesRef<*>?, lppPropArray: CValuesRef<*>?): Int = memScoped { ScDupPropset(cValues, lpPropArray?.getPointer(this), lpAllocateBuffer?.getPointer(this), lppPropArray?.getPointer(this)) }

fun UlAddRef(lpunk: CPointer<*>?): UInt = proc(procs, 30, "MAPI32.dll", "UlAddRef").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpunk)).toUInt()

fun UlAddRef(lpunk: CValuesRef<*>?): UInt = memScoped { UlAddRef(lpunk?.getPointer(this)) }

fun UlRelease(lpunk: CPointer<*>?): UInt = proc(procs, 31, "MAPI32.dll", "UlRelease").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpunk)).toUInt()

fun UlRelease(lpunk: CValuesRef<*>?): UInt = memScoped { UlRelease(lpunk?.getPointer(this)) }

fun HrGetOneProp(lpMapiProp: CPointer<*>?, ulPropTag: UInt, lppProp: CPointer<*>?): Int = proc(procs, 32, "MAPI32.dll", "HrGetOneProp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpMapiProp), ulPropTag.toInt(), address(lppProp))

fun HrGetOneProp(lpMapiProp: CValuesRef<*>?, ulPropTag: UInt, lppProp: CValuesRef<*>?): Int = memScoped { HrGetOneProp(lpMapiProp?.getPointer(this), ulPropTag, lppProp?.getPointer(this)) }

fun HrSetOneProp(lpMapiProp: CPointer<*>?, lpProp: CPointer<*>?): Int = proc(procs, 33, "MAPI32.dll", "HrSetOneProp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpMapiProp), address(lpProp))

fun HrSetOneProp(lpMapiProp: CValuesRef<*>?, lpProp: CValuesRef<*>?): Int = memScoped { HrSetOneProp(lpMapiProp?.getPointer(this), lpProp?.getPointer(this)) }

fun FPropExists(lpMapiProp: CPointer<*>?, ulPropTag: UInt): Int = proc(procs, 34, "MAPI32.dll", "FPropExists").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpMapiProp), ulPropTag.toInt())

fun FPropExists(lpMapiProp: CValuesRef<*>?, ulPropTag: UInt): Int = memScoped { FPropExists(lpMapiProp?.getPointer(this), ulPropTag) }

fun PpropFindProp(lpPropArray: CPointer<*>?, cValues: UInt, ulPropTag: UInt): COpaquePointer? = proc(procs, 35, "MAPI32.dll", "PpropFindProp").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(lpPropArray), cValues.toInt(), ulPropTag.toInt()).toCPointer<COpaque>()

fun PpropFindProp(lpPropArray: CValuesRef<*>?, cValues: UInt, ulPropTag: UInt): COpaquePointer? = memScoped { PpropFindProp(lpPropArray?.getPointer(this), cValues, ulPropTag) }

fun FreePadrlist(lpAdrlist: CPointer<*>?): Unit = proc(procs, 36, "MAPI32.dll", "FreePadrlist").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpAdrlist))

fun FreePadrlist(lpAdrlist: CValuesRef<*>?): Unit = memScoped { FreePadrlist(lpAdrlist?.getPointer(this)) }

fun FreeProws(lpRows: CPointer<*>?): Unit = proc(procs, 37, "MAPI32.dll", "FreeProws").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpRows))

fun FreeProws(lpRows: CValuesRef<*>?): Unit = memScoped { FreeProws(lpRows?.getPointer(this)) }

fun HrQueryAllRows(lpTable: CPointer<*>?, lpPropTags: CPointer<*>?, lpRestriction: CPointer<*>?, lpSortOrderSet: CPointer<*>?, crowsMax: Int, lppRows: CPointer<*>?): Int = proc(procs, 38, "MAPI32.dll", "HrQueryAllRows").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpTable), address(lpPropTags), address(lpRestriction), address(lpSortOrderSet), crowsMax, address(lppRows))

fun HrQueryAllRows(lpTable: CValuesRef<*>?, lpPropTags: CValuesRef<*>?, lpRestriction: CValuesRef<*>?, lpSortOrderSet: CValuesRef<*>?, crowsMax: Int, lppRows: CValuesRef<*>?): Int = memScoped { HrQueryAllRows(lpTable?.getPointer(this), lpPropTags?.getPointer(this), lpRestriction?.getPointer(this), lpSortOrderSet?.getPointer(this), crowsMax, lppRows?.getPointer(this)) }

fun SzFindCh(lpsz: CPointer<*>?, ch: UShort): COpaquePointer? = proc(procs, 39, "MAPI32.dll", "SzFindCh").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpsz), ch.toInt()).toCPointer<COpaque>()

fun SzFindCh(lpsz: CValuesRef<*>?, ch: UShort): COpaquePointer? = memScoped { SzFindCh(lpsz?.getPointer(this), ch) }

fun SzFindLastCh(lpsz: CPointer<*>?, ch: UShort): COpaquePointer? = proc(procs, 40, "MAPI32.dll", "SzFindLastCh").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpsz), ch.toInt()).toCPointer<COpaque>()

fun SzFindLastCh(lpsz: CValuesRef<*>?, ch: UShort): COpaquePointer? = memScoped { SzFindLastCh(lpsz?.getPointer(this), ch) }

fun SzFindSz(lpsz: CPointer<*>?, lpszKey: CPointer<*>?): COpaquePointer? = proc(procs, 41, "MAPI32.dll", "SzFindSz").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpsz), address(lpszKey)).toCPointer<COpaque>()

fun SzFindSz(lpsz: CValuesRef<*>?, lpszKey: CValuesRef<*>?): COpaquePointer? = memScoped { SzFindSz(lpsz?.getPointer(this), lpszKey?.getPointer(this)) }

fun UFromSz(lpsz: CPointer<*>?): UInt = proc(procs, 42, "MAPI32.dll", "UFromSz").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpsz)).toUInt()

fun UFromSz(lpsz: CValuesRef<*>?): UInt = memScoped { UFromSz(lpsz?.getPointer(this)) }

fun ScUNCFromLocalPath(lpszLocal: CPointer<*>?, lpszUNC: CPointer<*>?, cchUNC: UInt): Int = proc(procs, 43, "MAPI32.dll", "ScUNCFromLocalPath").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszLocal), address(lpszUNC), cchUNC.toInt())

fun ScUNCFromLocalPath(lpszLocal: CValuesRef<*>?, lpszUNC: CValuesRef<*>?, cchUNC: UInt): Int = memScoped { ScUNCFromLocalPath(lpszLocal?.getPointer(this), lpszUNC?.getPointer(this), cchUNC) }

fun ScLocalPathFromUNC(lpszUNC: CPointer<*>?, lpszLocal: CPointer<*>?, cchLocal: UInt): Int = proc(procs, 44, "MAPI32.dll", "ScLocalPathFromUNC").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszUNC), address(lpszLocal), cchLocal.toInt())

fun ScLocalPathFromUNC(lpszUNC: CValuesRef<*>?, lpszLocal: CValuesRef<*>?, cchLocal: UInt): Int = memScoped { ScLocalPathFromUNC(lpszUNC?.getPointer(this), lpszLocal?.getPointer(this), cchLocal) }

fun ScCreateConversationIndex(cbParent: UInt, lpbParent: CPointer<*>?, lpcbConvIndex: CPointer<*>?, lppbConvIndex: CPointer<*>?): Int = proc(procs, 45, "MAPI32.dll", "ScCreateConversationIndex").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(cbParent.toInt(), address(lpbParent), address(lpcbConvIndex), address(lppbConvIndex))

fun ScCreateConversationIndex(cbParent: UInt, lpbParent: CValuesRef<*>?, lpcbConvIndex: CValuesRef<*>?, lppbConvIndex: CValuesRef<*>?): Int = memScoped { ScCreateConversationIndex(cbParent, lpbParent?.getPointer(this), lpcbConvIndex?.getPointer(this), lppbConvIndex?.getPointer(this)) }

fun WrapStoreEntryID(ulFlags: UInt, lpszDLLName: CPointer<*>?, cbOrigEntry: UInt, lpOrigEntry: CPointer<*>?, lpcbWrappedEntry: CPointer<*>?, lppWrappedEntry: CPointer<*>?): Int = proc(procs, 46, "MAPI32.dll", "WrapStoreEntryID").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long) -> Int>>()!!(ulFlags.toInt(), address(lpszDLLName), cbOrigEntry.toInt(), address(lpOrigEntry), address(lpcbWrappedEntry), address(lppWrappedEntry))

fun WrapStoreEntryID(ulFlags: UInt, lpszDLLName: CValuesRef<*>?, cbOrigEntry: UInt, lpOrigEntry: CValuesRef<*>?, lpcbWrappedEntry: CValuesRef<*>?, lppWrappedEntry: CValuesRef<*>?): Int = memScoped { WrapStoreEntryID(ulFlags, lpszDLLName?.getPointer(this), cbOrigEntry, lpOrigEntry?.getPointer(this), lpcbWrappedEntry?.getPointer(this), lppWrappedEntry?.getPointer(this)) }

fun RTFSync(lpMessage: CPointer<*>?, ulFlags: UInt, lpfMessageUpdated: CPointer<*>?): Int = proc(procs, 47, "MAPI32.dll", "RTFSync").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpMessage), ulFlags.toInt(), address(lpfMessageUpdated))

fun RTFSync(lpMessage: CValuesRef<*>?, ulFlags: UInt, lpfMessageUpdated: CValuesRef<*>?): Int = memScoped { RTFSync(lpMessage?.getPointer(this), ulFlags, lpfMessageUpdated?.getPointer(this)) }

fun WrapCompressedRTFStream(lpCompressedRTFStream: CPointer<*>?, ulFlags: UInt, lpUncompressedRTFStream: CPointer<*>?): Int = proc(procs, 48, "MAPI32.dll", "WrapCompressedRTFStream").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpCompressedRTFStream), ulFlags.toInt(), address(lpUncompressedRTFStream))

fun WrapCompressedRTFStream(lpCompressedRTFStream: CValuesRef<*>?, ulFlags: UInt, lpUncompressedRTFStream: CValuesRef<*>?): Int = memScoped { WrapCompressedRTFStream(lpCompressedRTFStream?.getPointer(this), ulFlags, lpUncompressedRTFStream?.getPointer(this)) }

fun HrIStorageFromStream(lpUnkIn: CPointer<*>?, lpInterface: CPointer<*>?, ulFlags: UInt, lppStorageOut: CPointer<*>?): Int = proc(procs, 49, "MAPI32.dll", "HrIStorageFromStream").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpUnkIn), address(lpInterface), ulFlags.toInt(), address(lppStorageOut))

fun HrIStorageFromStream(lpUnkIn: CValuesRef<*>?, lpInterface: CValuesRef<*>?, ulFlags: UInt, lppStorageOut: CValuesRef<*>?): Int = memScoped { HrIStorageFromStream(lpUnkIn?.getPointer(this), lpInterface?.getPointer(this), ulFlags, lppStorageOut?.getPointer(this)) }

fun ScInitMapiUtil(ulFlags: UInt): Int = proc(procs, 50, "MAPI32.dll", "ScInitMapiUtil").toCPointer<CFunction<(Int) -> Int>>()!!(ulFlags.toInt())

fun DeinitMapiUtil(): Unit = proc(procs, 51, "MAPI32.dll", "DeinitMapiUtil").toCPointer<CFunction<() -> Unit>>()!!()

class DTBLBUTTON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulbLpszLabel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPRControl: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DTBLCHECKBOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulbLpszLabel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPRPropertyName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DTBLCOMBOBOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulbLpszCharsAllowed: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulNumCharsAllowed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPRPropertyName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulPRTableName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DTBLDDLBX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPRDisplayProperty: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPRSetProperty: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPRTableName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DTBLEDIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulbLpszCharsAllowed: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulNumCharsAllowed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DTBLGROUPBOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulbLpszLabel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DTBLLABEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulbLpszLabelName: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DTBLLBX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPRSetProperty: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPRTableName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DTBLMVDDLBX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulMVPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DTBLMVLISTBOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulMVPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DTBLPAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ulbLpszLabel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulbLpszComponent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulContext: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DTBLRADIOBUTTON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulbLpszLabel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulcButtons: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lReturnValue: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DTCTL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _ctl_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lpv: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lplabel: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpedit: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lplbx: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpcombobox: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpddlbx: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpcheckbox: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpgroupbox: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpbutton: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpradiobutton: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpmvlbx: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpmvddlbx: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lppage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ulCtlType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulCtlFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpbNotif: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbNotif: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpszFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulItemID: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val ctl: _ctl_e__Union get() = memberAt(40L)
}

class DTPAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lpszComponent: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ulItemID: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var cctl: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszResourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var lpctl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ENTRYID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    val abFlags: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val ab: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class ERROR_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbEntryID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var scode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpMAPIError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class EXTENDED_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cb: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbEventParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class FLATENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val abEntry: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class FLATENTRYLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val abEntries: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class FLATMTSIDLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cMTSIDs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbMTSIDs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val abMTSIDs: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class FlagList(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ulFlag: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

typealias Gender = Int

const val genderUnspecified: Int = 0

const val genderFemale: Int = 1

const val genderMale: Int = 2

private fun abiIABContainer_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIABContainer_20(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toInt())

private fun abiIABContainer_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIABContainer_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IABContainer(ptr: COpaquePointer) : IMAPIContainer(ptr) {
    fun CreateEntry(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulCreateFlags: UInt, lppMAPIPropEntry: CPointer<*>?): Int = checkHresult(abiIABContainer_19(ptr, cbEntryID, lpEntryID, ulCreateFlags, lppMAPIPropEntry))
    fun CreateEntry(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulCreateFlags: UInt, lppMAPIPropEntry: CValuesRef<*>?): Int = memScoped { CreateEntry(cbEntryID, lpEntryID?.getPointer(this), ulCreateFlags, lppMAPIPropEntry?.getPointer(this)) }
    fun CopyEntries(lpEntries: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIABContainer_20(ptr, lpEntries, ulUIParam, lpProgress, ulFlags))
    fun CopyEntries(lpEntries: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { CopyEntries(lpEntries?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun DeleteEntries(lpEntries: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIABContainer_21(ptr, lpEntries, ulFlags))
    fun DeleteEntries(lpEntries: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { DeleteEntries(lpEntries?.getPointer(this), ulFlags) }
    fun ResolveNames(lpPropTagArray: CPointer<*>?, ulFlags: UInt, lpAdrList: CPointer<*>?, lpFlagList: CPointer<*>?): Int = checkHresult(abiIABContainer_22(ptr, lpPropTagArray, ulFlags, lpAdrList, lpFlagList))
    fun ResolveNames(lpPropTagArray: CValuesRef<*>?, ulFlags: UInt, lpAdrList: CValuesRef<*>?, lpFlagList: CValuesRef<*>?): Int = memScoped { ResolveNames(lpPropTagArray?.getPointer(this), ulFlags, lpAdrList?.getPointer(this), lpFlagList?.getPointer(this)) }
}

private fun abiIAddrBook_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIAddrBook_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIAddrBook_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIAddrBook_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAddrBook_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIAddrBook_19(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6), address(a7))

private fun abiIAddrBook_20(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

private fun abiIAddrBook_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAddrBook_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7), a8.toInt())

private fun abiIAddrBook_23(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIAddrBook_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIAddrBook_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAddrBook_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAddrBook_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAddrBook_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAddrBook_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAddrBook_30(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAddrBook_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IAddrBook(ptr: COpaquePointer) : IMAPIProp(ptr) {
    fun OpenEntry(cbEntryID: UInt, lpEntryID: CPointer<*>?, lpInterface: CPointer<*>?, ulFlags: UInt, lpulObjType: CPointer<*>?, lppUnk: CPointer<*>?): Int = checkHresult(abiIAddrBook_14(ptr, cbEntryID, lpEntryID, lpInterface, ulFlags, lpulObjType, lppUnk))
    fun OpenEntry(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, lpInterface: CValuesRef<*>?, ulFlags: UInt, lpulObjType: CValuesRef<*>?, lppUnk: CValuesRef<*>?): Int = memScoped { OpenEntry(cbEntryID, lpEntryID?.getPointer(this), lpInterface?.getPointer(this), ulFlags, lpulObjType?.getPointer(this), lppUnk?.getPointer(this)) }
    fun CompareEntryIDs(cbEntryID1: UInt, lpEntryID1: CPointer<*>?, cbEntryID2: UInt, lpEntryID2: CPointer<*>?, ulFlags: UInt, lpulResult: CPointer<*>?): Int = checkHresult(abiIAddrBook_15(ptr, cbEntryID1, lpEntryID1, cbEntryID2, lpEntryID2, ulFlags, lpulResult))
    fun CompareEntryIDs(cbEntryID1: UInt, lpEntryID1: CValuesRef<*>?, cbEntryID2: UInt, lpEntryID2: CValuesRef<*>?, ulFlags: UInt, lpulResult: CValuesRef<*>?): Int = memScoped { CompareEntryIDs(cbEntryID1, lpEntryID1?.getPointer(this), cbEntryID2, lpEntryID2?.getPointer(this), ulFlags, lpulResult?.getPointer(this)) }
    fun Advise(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulEventMask: UInt, lpAdviseSink: CPointer<*>?, lpulConnection: CPointer<*>?): Int = checkHresult(abiIAddrBook_16(ptr, cbEntryID, lpEntryID, ulEventMask, lpAdviseSink, lpulConnection))
    fun Advise(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulEventMask: UInt, lpAdviseSink: CValuesRef<*>?, lpulConnection: CValuesRef<*>?): Int = memScoped { Advise(cbEntryID, lpEntryID?.getPointer(this), ulEventMask, lpAdviseSink?.getPointer(this), lpulConnection?.getPointer(this)) }
    fun Unadvise(ulConnection: UInt): Int = checkHresult(abiIAddrBook_17(ptr, ulConnection))
    fun CreateOneOff(lpszName: CPointer<*>?, lpszAdrType: CPointer<*>?, lpszAddress: CPointer<*>?, ulFlags: UInt, lpcbEntryID: CPointer<*>?, lppEntryID: CPointer<*>?): Int = checkHresult(abiIAddrBook_18(ptr, lpszName, lpszAdrType, lpszAddress, ulFlags, lpcbEntryID, lppEntryID))
    fun CreateOneOff(lpszName: CValuesRef<*>?, lpszAdrType: CValuesRef<*>?, lpszAddress: CValuesRef<*>?, ulFlags: UInt, lpcbEntryID: CValuesRef<*>?, lppEntryID: CValuesRef<*>?): Int = memScoped { CreateOneOff(lpszName?.getPointer(this), lpszAdrType?.getPointer(this), lpszAddress?.getPointer(this), ulFlags, lpcbEntryID?.getPointer(this), lppEntryID?.getPointer(this)) }
    fun NewEntry(ulUIParam: UInt, ulFlags: UInt, cbEIDContainer: UInt, lpEIDContainer: CPointer<*>?, cbEIDNewEntryTpl: UInt, lpEIDNewEntryTpl: CPointer<*>?, lpcbEIDNewEntry: CPointer<*>?, lppEIDNewEntry: CPointer<*>?): Int = checkHresult(abiIAddrBook_19(ptr, ulUIParam, ulFlags, cbEIDContainer, lpEIDContainer, cbEIDNewEntryTpl, lpEIDNewEntryTpl, lpcbEIDNewEntry, lppEIDNewEntry))
    fun NewEntry(ulUIParam: UInt, ulFlags: UInt, cbEIDContainer: UInt, lpEIDContainer: CValuesRef<*>?, cbEIDNewEntryTpl: UInt, lpEIDNewEntryTpl: CValuesRef<*>?, lpcbEIDNewEntry: CValuesRef<*>?, lppEIDNewEntry: CValuesRef<*>?): Int = memScoped { NewEntry(ulUIParam, ulFlags, cbEIDContainer, lpEIDContainer?.getPointer(this), cbEIDNewEntryTpl, lpEIDNewEntryTpl?.getPointer(this), lpcbEIDNewEntry?.getPointer(this), lppEIDNewEntry?.getPointer(this)) }
    fun ResolveName(ulUIParam: ULong, ulFlags: UInt, lpszNewEntryTitle: CPointer<*>?, lpAdrList: CPointer<*>?): Int = checkHresult(abiIAddrBook_20(ptr, ulUIParam, ulFlags, lpszNewEntryTitle, lpAdrList))
    fun ResolveName(ulUIParam: ULong, ulFlags: UInt, lpszNewEntryTitle: CValuesRef<*>?, lpAdrList: CValuesRef<*>?): Int = memScoped { ResolveName(ulUIParam, ulFlags, lpszNewEntryTitle?.getPointer(this), lpAdrList?.getPointer(this)) }
    fun Address(lpulUIParam: CPointer<*>?, lpAdrParms: CPointer<*>?, lppAdrList: CPointer<*>?): Int = checkHresult(abiIAddrBook_21(ptr, lpulUIParam, lpAdrParms, lppAdrList))
    fun Address(lpulUIParam: CValuesRef<*>?, lpAdrParms: CValuesRef<*>?, lppAdrList: CValuesRef<*>?): Int = memScoped { Address(lpulUIParam?.getPointer(this), lpAdrParms?.getPointer(this), lppAdrList?.getPointer(this)) }
    fun Details(lpulUIParam: CPointer<*>?, lpfnDismiss: CPointer<*>?, lpvDismissContext: CPointer<*>?, cbEntryID: UInt, lpEntryID: CPointer<*>?, lpfButtonCallback: CPointer<*>?, lpvButtonContext: CPointer<*>?, lpszButtonText: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIAddrBook_22(ptr, lpulUIParam, lpfnDismiss, lpvDismissContext, cbEntryID, lpEntryID, lpfButtonCallback, lpvButtonContext, lpszButtonText, ulFlags))
    fun Details(lpulUIParam: CValuesRef<*>?, lpfnDismiss: CValuesRef<*>?, lpvDismissContext: CValuesRef<*>?, cbEntryID: UInt, lpEntryID: CValuesRef<*>?, lpfButtonCallback: CValuesRef<*>?, lpvButtonContext: CValuesRef<*>?, lpszButtonText: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { Details(lpulUIParam?.getPointer(this), lpfnDismiss?.getPointer(this), lpvDismissContext?.getPointer(this), cbEntryID, lpEntryID?.getPointer(this), lpfButtonCallback?.getPointer(this), lpvButtonContext?.getPointer(this), lpszButtonText?.getPointer(this), ulFlags) }
    fun RecipOptions(ulUIParam: UInt, ulFlags: UInt, lpRecip: CPointer<*>?): Int = checkHresult(abiIAddrBook_23(ptr, ulUIParam, ulFlags, lpRecip))
    fun RecipOptions(ulUIParam: UInt, ulFlags: UInt, lpRecip: CValuesRef<*>?): Int = memScoped { RecipOptions(ulUIParam, ulFlags, lpRecip?.getPointer(this)) }
    fun QueryDefaultRecipOpt(lpszAdrType: CPointer<*>?, ulFlags: UInt, lpcValues: CPointer<*>?, lppOptions: CPointer<*>?): Int = checkHresult(abiIAddrBook_24(ptr, lpszAdrType, ulFlags, lpcValues, lppOptions))
    fun QueryDefaultRecipOpt(lpszAdrType: CValuesRef<*>?, ulFlags: UInt, lpcValues: CValuesRef<*>?, lppOptions: CValuesRef<*>?): Int = memScoped { QueryDefaultRecipOpt(lpszAdrType?.getPointer(this), ulFlags, lpcValues?.getPointer(this), lppOptions?.getPointer(this)) }
    fun GetPAB(lpcbEntryID: CPointer<*>?, lppEntryID: CPointer<*>?): Int = checkHresult(abiIAddrBook_25(ptr, lpcbEntryID, lppEntryID))
    fun GetPAB(lpcbEntryID: CValuesRef<*>?, lppEntryID: CValuesRef<*>?): Int = memScoped { GetPAB(lpcbEntryID?.getPointer(this), lppEntryID?.getPointer(this)) }
    fun SetPAB(cbEntryID: UInt, lpEntryID: CPointer<*>?): Int = checkHresult(abiIAddrBook_26(ptr, cbEntryID, lpEntryID))
    fun SetPAB(cbEntryID: UInt, lpEntryID: CValuesRef<*>?): Int = memScoped { SetPAB(cbEntryID, lpEntryID?.getPointer(this)) }
    fun GetDefaultDir(lpcbEntryID: CPointer<*>?, lppEntryID: CPointer<*>?): Int = checkHresult(abiIAddrBook_27(ptr, lpcbEntryID, lppEntryID))
    fun GetDefaultDir(lpcbEntryID: CValuesRef<*>?, lppEntryID: CValuesRef<*>?): Int = memScoped { GetDefaultDir(lpcbEntryID?.getPointer(this), lppEntryID?.getPointer(this)) }
    fun SetDefaultDir(cbEntryID: UInt, lpEntryID: CPointer<*>?): Int = checkHresult(abiIAddrBook_28(ptr, cbEntryID, lpEntryID))
    fun SetDefaultDir(cbEntryID: UInt, lpEntryID: CValuesRef<*>?): Int = memScoped { SetDefaultDir(cbEntryID, lpEntryID?.getPointer(this)) }
    fun GetSearchPath(ulFlags: UInt, lppSearchPath: CPointer<*>?): Int = checkHresult(abiIAddrBook_29(ptr, ulFlags, lppSearchPath))
    fun GetSearchPath(ulFlags: UInt, lppSearchPath: CValuesRef<*>?): Int = memScoped { GetSearchPath(ulFlags, lppSearchPath?.getPointer(this)) }
    fun SetSearchPath(ulFlags: UInt, lpSearchPath: CPointer<*>?): Int = checkHresult(abiIAddrBook_30(ptr, ulFlags, lpSearchPath))
    fun SetSearchPath(ulFlags: UInt, lpSearchPath: CValuesRef<*>?): Int = memScoped { SetSearchPath(ulFlags, lpSearchPath?.getPointer(this)) }
    fun PrepareRecips(ulFlags: UInt, lpPropTagArray: CPointer<*>?, lpRecipList: CPointer<*>?): Int = checkHresult(abiIAddrBook_31(ptr, ulFlags, lpPropTagArray, lpRecipList))
    fun PrepareRecips(ulFlags: UInt, lpPropTagArray: CValuesRef<*>?, lpRecipList: CValuesRef<*>?): Int = memScoped { PrepareRecips(ulFlags, lpPropTagArray?.getPointer(this), lpRecipList?.getPointer(this)) }
}

open class IAttach(ptr: COpaquePointer) : IMAPIProp(ptr) {
}

private fun abiIDistList_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIDistList_20(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toInt())

private fun abiIDistList_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDistList_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IDistList(ptr: COpaquePointer) : IMAPIContainer(ptr) {
    fun CreateEntry(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulCreateFlags: UInt, lppMAPIPropEntry: CPointer<*>?): Int = checkHresult(abiIDistList_19(ptr, cbEntryID, lpEntryID, ulCreateFlags, lppMAPIPropEntry))
    fun CreateEntry(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulCreateFlags: UInt, lppMAPIPropEntry: CValuesRef<*>?): Int = memScoped { CreateEntry(cbEntryID, lpEntryID?.getPointer(this), ulCreateFlags, lppMAPIPropEntry?.getPointer(this)) }
    fun CopyEntries(lpEntries: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIDistList_20(ptr, lpEntries, ulUIParam, lpProgress, ulFlags))
    fun CopyEntries(lpEntries: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { CopyEntries(lpEntries?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun DeleteEntries(lpEntries: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIDistList_21(ptr, lpEntries, ulFlags))
    fun DeleteEntries(lpEntries: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { DeleteEntries(lpEntries?.getPointer(this), ulFlags) }
    fun ResolveNames(lpPropTagArray: CPointer<*>?, ulFlags: UInt, lpAdrList: CPointer<*>?, lpFlagList: CPointer<*>?): Int = checkHresult(abiIDistList_22(ptr, lpPropTagArray, ulFlags, lpAdrList, lpFlagList))
    fun ResolveNames(lpPropTagArray: CValuesRef<*>?, ulFlags: UInt, lpAdrList: CValuesRef<*>?, lpFlagList: CValuesRef<*>?): Int = memScoped { ResolveNames(lpPropTagArray?.getPointer(this), ulFlags, lpAdrList?.getPointer(this), lpFlagList?.getPointer(this)) }
}

private fun abiIMAPIAdviseSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UInt = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUInt()

open class IMAPIAdviseSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNotify(cNotif: UInt, lpNotifications: CPointer<*>?): UInt = abiIMAPIAdviseSink_3(ptr, cNotif, lpNotifications)
    fun OnNotify(cNotif: UInt, lpNotifications: CValuesRef<*>?): UInt = memScoped { OnNotify(cNotif, lpNotifications?.getPointer(this)) }
}

private fun abiIMAPIContainer_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMAPIContainer_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMAPIContainer_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIMAPIContainer_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIMAPIContainer_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IMAPIContainer(ptr: COpaquePointer) : IMAPIProp(ptr) {
    fun GetContentsTable(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIMAPIContainer_14(ptr, ulFlags, lppTable))
    fun GetContentsTable(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetContentsTable(ulFlags, lppTable?.getPointer(this)) }
    fun GetHierarchyTable(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIMAPIContainer_15(ptr, ulFlags, lppTable))
    fun GetHierarchyTable(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetHierarchyTable(ulFlags, lppTable?.getPointer(this)) }
    fun OpenEntry(cbEntryID: UInt, lpEntryID: CPointer<*>?, lpInterface: CPointer<*>?, ulFlags: UInt, lpulObjType: CPointer<*>?, lppUnk: CPointer<*>?): Int = checkHresult(abiIMAPIContainer_16(ptr, cbEntryID, lpEntryID, lpInterface, ulFlags, lpulObjType, lppUnk))
    fun OpenEntry(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, lpInterface: CValuesRef<*>?, ulFlags: UInt, lpulObjType: CValuesRef<*>?, lppUnk: CValuesRef<*>?): Int = memScoped { OpenEntry(cbEntryID, lpEntryID?.getPointer(this), lpInterface?.getPointer(this), ulFlags, lpulObjType?.getPointer(this), lppUnk?.getPointer(this)) }
    fun SetSearchCriteria(lpRestriction: CPointer<*>?, lpContainerList: CPointer<*>?, ulSearchFlags: UInt): Int = checkHresult(abiIMAPIContainer_17(ptr, lpRestriction, lpContainerList, ulSearchFlags))
    fun SetSearchCriteria(lpRestriction: CValuesRef<*>?, lpContainerList: CValuesRef<*>?, ulSearchFlags: UInt): Int = memScoped { SetSearchCriteria(lpRestriction?.getPointer(this), lpContainerList?.getPointer(this), ulSearchFlags) }
    fun GetSearchCriteria(ulFlags: UInt, lppRestriction: CPointer<*>?, lppContainerList: CPointer<*>?, lpulSearchState: CPointer<*>?): Int = checkHresult(abiIMAPIContainer_18(ptr, ulFlags, lppRestriction, lppContainerList, lpulSearchState))
    fun GetSearchCriteria(ulFlags: UInt, lppRestriction: CValuesRef<*>?, lppContainerList: CValuesRef<*>?, lpulSearchState: CValuesRef<*>?): Int = memScoped { GetSearchCriteria(ulFlags, lppRestriction?.getPointer(this), lppContainerList?.getPointer(this), lpulSearchState?.getPointer(this)) }
}

private fun abiIMAPIControl_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIMAPIControl_4(self: COpaquePointer?, a0: UInt, a1: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong())

private fun abiIMAPIControl_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMAPIControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CPointer<*>?): Int = checkHresult(abiIMAPIControl_3(ptr, hResult, ulFlags, lppMAPIError))
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CValuesRef<*>?): Int = memScoped { GetLastError(hResult, ulFlags, lppMAPIError?.getPointer(this)) }
    fun Activate(ulFlags: UInt, ulUIParam: ULong): Int = checkHresult(abiIMAPIControl_4(ptr, ulFlags, ulUIParam))
    fun GetState(ulFlags: UInt, lpulState: CPointer<*>?): Int = checkHresult(abiIMAPIControl_5(ptr, ulFlags, lpulState))
    fun GetState(ulFlags: UInt, lpulState: CValuesRef<*>?): Int = memScoped { GetState(ulFlags, lpulState?.getPointer(this)) }
}

private fun abiIMAPIFolder_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMAPIFolder_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?, a5: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toLong(), address(a4), a5.toInt())

private fun abiIMAPIFolder_21(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toInt())

private fun abiIMAPIFolder_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIMAPIFolder_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: ULong, a6: CPointer<*>?, a7: UInt): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), a5.toLong(), address(a6), a7.toInt())

private fun abiIMAPIFolder_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: ULong, a3: CPointer<*>?, a4: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toLong(), address(a3), a4.toInt())

private fun abiIMAPIFolder_25(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), a3.toInt())

private fun abiIMAPIFolder_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMAPIFolder_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIMAPIFolder_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMAPIFolder_29(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt())

open class IMAPIFolder(ptr: COpaquePointer) : IMAPIContainer(ptr) {
    fun CreateMessage(lpInterface: CPointer<*>?, ulFlags: UInt, lppMessage: CPointer<*>?): Int = checkHresult(abiIMAPIFolder_19(ptr, lpInterface, ulFlags, lppMessage))
    fun CreateMessage(lpInterface: CValuesRef<*>?, ulFlags: UInt, lppMessage: CValuesRef<*>?): Int = memScoped { CreateMessage(lpInterface?.getPointer(this), ulFlags, lppMessage?.getPointer(this)) }
    fun CopyMessages(lpMsgList: CPointer<*>?, lpInterface: CPointer<*>?, lpDestFolder: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_20(ptr, lpMsgList, lpInterface, lpDestFolder, ulUIParam, lpProgress, ulFlags))
    fun CopyMessages(lpMsgList: CValuesRef<*>?, lpInterface: CValuesRef<*>?, lpDestFolder: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { CopyMessages(lpMsgList?.getPointer(this), lpInterface?.getPointer(this), lpDestFolder?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun DeleteMessages(lpMsgList: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_21(ptr, lpMsgList, ulUIParam, lpProgress, ulFlags))
    fun DeleteMessages(lpMsgList: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { DeleteMessages(lpMsgList?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun CreateFolder(ulFolderType: UInt, lpszFolderName: CPointer<*>?, lpszFolderComment: CPointer<*>?, lpInterface: CPointer<*>?, ulFlags: UInt, lppFolder: CPointer<*>?): Int = checkHresult(abiIMAPIFolder_22(ptr, ulFolderType, lpszFolderName, lpszFolderComment, lpInterface, ulFlags, lppFolder))
    fun CreateFolder(ulFolderType: UInt, lpszFolderName: CValuesRef<*>?, lpszFolderComment: CValuesRef<*>?, lpInterface: CValuesRef<*>?, ulFlags: UInt, lppFolder: CValuesRef<*>?): Int = memScoped { CreateFolder(ulFolderType, lpszFolderName?.getPointer(this), lpszFolderComment?.getPointer(this), lpInterface?.getPointer(this), ulFlags, lppFolder?.getPointer(this)) }
    fun CopyFolder(cbEntryID: UInt, lpEntryID: CPointer<*>?, lpInterface: CPointer<*>?, lpDestFolder: CPointer<*>?, lpszNewFolderName: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_23(ptr, cbEntryID, lpEntryID, lpInterface, lpDestFolder, lpszNewFolderName, ulUIParam, lpProgress, ulFlags))
    fun CopyFolder(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, lpInterface: CValuesRef<*>?, lpDestFolder: CValuesRef<*>?, lpszNewFolderName: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { CopyFolder(cbEntryID, lpEntryID?.getPointer(this), lpInterface?.getPointer(this), lpDestFolder?.getPointer(this), lpszNewFolderName?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun DeleteFolder(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_24(ptr, cbEntryID, lpEntryID, ulUIParam, lpProgress, ulFlags))
    fun DeleteFolder(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { DeleteFolder(cbEntryID, lpEntryID?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun SetReadFlags(lpMsgList: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_25(ptr, lpMsgList, ulUIParam, lpProgress, ulFlags))
    fun SetReadFlags(lpMsgList: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { SetReadFlags(lpMsgList?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun GetMessageStatus(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulFlags: UInt, lpulMessageStatus: CPointer<*>?): Int = checkHresult(abiIMAPIFolder_26(ptr, cbEntryID, lpEntryID, ulFlags, lpulMessageStatus))
    fun GetMessageStatus(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulFlags: UInt, lpulMessageStatus: CValuesRef<*>?): Int = memScoped { GetMessageStatus(cbEntryID, lpEntryID?.getPointer(this), ulFlags, lpulMessageStatus?.getPointer(this)) }
    fun SetMessageStatus(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulNewStatus: UInt, ulNewStatusMask: UInt, lpulOldStatus: CPointer<*>?): Int = checkHresult(abiIMAPIFolder_27(ptr, cbEntryID, lpEntryID, ulNewStatus, ulNewStatusMask, lpulOldStatus))
    fun SetMessageStatus(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulNewStatus: UInt, ulNewStatusMask: UInt, lpulOldStatus: CValuesRef<*>?): Int = memScoped { SetMessageStatus(cbEntryID, lpEntryID?.getPointer(this), ulNewStatus, ulNewStatusMask, lpulOldStatus?.getPointer(this)) }
    fun SaveContentsSort(lpSortCriteria: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_28(ptr, lpSortCriteria, ulFlags))
    fun SaveContentsSort(lpSortCriteria: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { SaveContentsSort(lpSortCriteria?.getPointer(this), ulFlags) }
    fun EmptyFolder(ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIFolder_29(ptr, ulUIParam, lpProgress, ulFlags))
    fun EmptyFolder(ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { EmptyFolder(ulUIParam, lpProgress?.getPointer(this), ulFlags) }
}

private fun abiIMAPIProgress_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIMAPIProgress_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMAPIProgress_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMAPIProgress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMAPIProgress_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IMAPIProgress(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Progress(ulValue: UInt, ulCount: UInt, ulTotal: UInt): Int = checkHresult(abiIMAPIProgress_3(ptr, ulValue, ulCount, ulTotal))
    fun GetFlags(lpulFlags: CPointer<*>?): Int = checkHresult(abiIMAPIProgress_4(ptr, lpulFlags))
    fun GetFlags(lpulFlags: CValuesRef<*>?): Int = memScoped { GetFlags(lpulFlags?.getPointer(this)) }
    fun GetMax(lpulMax: CPointer<*>?): Int = checkHresult(abiIMAPIProgress_5(ptr, lpulMax))
    fun GetMax(lpulMax: CValuesRef<*>?): Int = memScoped { GetMax(lpulMax?.getPointer(this)) }
    fun GetMin(lpulMin: CPointer<*>?): Int = checkHresult(abiIMAPIProgress_6(ptr, lpulMin))
    fun GetMin(lpulMin: CValuesRef<*>?): Int = memScoped { GetMin(lpulMin?.getPointer(this)) }
    fun SetLimits(lpulMin: CPointer<*>?, lpulMax: CPointer<*>?, lpulFlags: CPointer<*>?): Int = checkHresult(abiIMAPIProgress_7(ptr, lpulMin, lpulMax, lpulFlags))
    fun SetLimits(lpulMin: CValuesRef<*>?, lpulMax: CValuesRef<*>?, lpulFlags: CValuesRef<*>?): Int = memScoped { SetLimits(lpulMin?.getPointer(this), lpulMax?.getPointer(this), lpulFlags?.getPointer(this)) }
}

private fun abiIMAPIProp_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIMAPIProp_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMAPIProp_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMAPIProp_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMAPIProp_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIMAPIProp_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMAPIProp_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMAPIProp_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toLong(), address(a4), address(a5), address(a6), a7.toInt(), address(a8))

private fun abiIMAPIProp_11(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIMAPIProp_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIMAPIProp_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

open class IMAPIProp(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CPointer<*>?): Int = checkHresult(abiIMAPIProp_3(ptr, hResult, ulFlags, lppMAPIError))
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CValuesRef<*>?): Int = memScoped { GetLastError(hResult, ulFlags, lppMAPIError?.getPointer(this)) }
    fun SaveChanges(ulFlags: UInt): Int = checkHresult(abiIMAPIProp_4(ptr, ulFlags))
    fun GetProps(lpPropTagArray: CPointer<*>?, ulFlags: UInt, lpcValues: CPointer<*>?, lppPropArray: CPointer<*>?): Int = checkHresult(abiIMAPIProp_5(ptr, lpPropTagArray, ulFlags, lpcValues, lppPropArray))
    fun GetProps(lpPropTagArray: CValuesRef<*>?, ulFlags: UInt, lpcValues: CValuesRef<*>?, lppPropArray: CValuesRef<*>?): Int = memScoped { GetProps(lpPropTagArray?.getPointer(this), ulFlags, lpcValues?.getPointer(this), lppPropArray?.getPointer(this)) }
    fun GetPropList(ulFlags: UInt, lppPropTagArray: CPointer<*>?): Int = checkHresult(abiIMAPIProp_6(ptr, ulFlags, lppPropTagArray))
    fun GetPropList(ulFlags: UInt, lppPropTagArray: CValuesRef<*>?): Int = memScoped { GetPropList(ulFlags, lppPropTagArray?.getPointer(this)) }
    fun OpenProperty(ulPropTag: UInt, lpiid: CPointer<*>?, ulInterfaceOptions: UInt, ulFlags: UInt, lppUnk: CPointer<*>?): Int = checkHresult(abiIMAPIProp_7(ptr, ulPropTag, lpiid, ulInterfaceOptions, ulFlags, lppUnk))
    fun OpenProperty(ulPropTag: UInt, lpiid: CValuesRef<*>?, ulInterfaceOptions: UInt, ulFlags: UInt, lppUnk: CValuesRef<*>?): Int = memScoped { OpenProperty(ulPropTag, lpiid?.getPointer(this), ulInterfaceOptions, ulFlags, lppUnk?.getPointer(this)) }
    fun SetProps(cValues: UInt, lpPropArray: CPointer<*>?, lppProblems: CPointer<*>?): Int = checkHresult(abiIMAPIProp_8(ptr, cValues, lpPropArray, lppProblems))
    fun SetProps(cValues: UInt, lpPropArray: CValuesRef<*>?, lppProblems: CValuesRef<*>?): Int = memScoped { SetProps(cValues, lpPropArray?.getPointer(this), lppProblems?.getPointer(this)) }
    fun DeleteProps(lpPropTagArray: CPointer<*>?, lppProblems: CPointer<*>?): Int = checkHresult(abiIMAPIProp_9(ptr, lpPropTagArray, lppProblems))
    fun DeleteProps(lpPropTagArray: CValuesRef<*>?, lppProblems: CValuesRef<*>?): Int = memScoped { DeleteProps(lpPropTagArray?.getPointer(this), lppProblems?.getPointer(this)) }
    fun CopyTo(ciidExclude: UInt, rgiidExclude: CPointer<*>?, lpExcludeProps: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, lpInterface: CPointer<*>?, lpDestObj: CPointer<*>?, ulFlags: UInt, lppProblems: CPointer<*>?): Int = checkHresult(abiIMAPIProp_10(ptr, ciidExclude, rgiidExclude, lpExcludeProps, ulUIParam, lpProgress, lpInterface, lpDestObj, ulFlags, lppProblems))
    fun CopyTo(ciidExclude: UInt, rgiidExclude: CValuesRef<*>?, lpExcludeProps: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, lpInterface: CValuesRef<*>?, lpDestObj: CValuesRef<*>?, ulFlags: UInt, lppProblems: CValuesRef<*>?): Int = memScoped { CopyTo(ciidExclude, rgiidExclude?.getPointer(this), lpExcludeProps?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), lpInterface?.getPointer(this), lpDestObj?.getPointer(this), ulFlags, lppProblems?.getPointer(this)) }
    fun CopyProps(lpIncludeProps: CPointer<*>?, ulUIParam: ULong, lpProgress: CPointer<*>?, lpInterface: CPointer<*>?, lpDestObj: CPointer<*>?, ulFlags: UInt, lppProblems: CPointer<*>?): Int = checkHresult(abiIMAPIProp_11(ptr, lpIncludeProps, ulUIParam, lpProgress, lpInterface, lpDestObj, ulFlags, lppProblems))
    fun CopyProps(lpIncludeProps: CValuesRef<*>?, ulUIParam: ULong, lpProgress: CValuesRef<*>?, lpInterface: CValuesRef<*>?, lpDestObj: CValuesRef<*>?, ulFlags: UInt, lppProblems: CValuesRef<*>?): Int = memScoped { CopyProps(lpIncludeProps?.getPointer(this), ulUIParam, lpProgress?.getPointer(this), lpInterface?.getPointer(this), lpDestObj?.getPointer(this), ulFlags, lppProblems?.getPointer(this)) }
    fun GetNamesFromIDs(lppPropTags: CPointer<*>?, lpPropSetGuid: CPointer<*>?, ulFlags: UInt, lpcPropNames: CPointer<*>?, lpppPropNames: CPointer<*>?): Int = checkHresult(abiIMAPIProp_12(ptr, lppPropTags, lpPropSetGuid, ulFlags, lpcPropNames, lpppPropNames))
    fun GetNamesFromIDs(lppPropTags: CValuesRef<*>?, lpPropSetGuid: CValuesRef<*>?, ulFlags: UInt, lpcPropNames: CValuesRef<*>?, lpppPropNames: CValuesRef<*>?): Int = memScoped { GetNamesFromIDs(lppPropTags?.getPointer(this), lpPropSetGuid?.getPointer(this), ulFlags, lpcPropNames?.getPointer(this), lpppPropNames?.getPointer(this)) }
    fun GetIDsFromNames(cPropNames: UInt, lppPropNames: CPointer<*>?, ulFlags: UInt, lppPropTags: CPointer<*>?): Int = checkHresult(abiIMAPIProp_13(ptr, cPropNames, lppPropNames, ulFlags, lppPropTags))
    fun GetIDsFromNames(cPropNames: UInt, lppPropNames: CValuesRef<*>?, ulFlags: UInt, lppPropTags: CValuesRef<*>?): Int = memScoped { GetIDsFromNames(cPropNames, lppPropNames?.getPointer(this), ulFlags, lppPropTags?.getPointer(this)) }
}

private fun abiIMAPIStatus_14(self: COpaquePointer?, a0: ULong, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIMAPIStatus_15(self: COpaquePointer?, a0: ULong, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIMAPIStatus_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIMAPIStatus_17(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), a3.toInt())

open class IMAPIStatus(ptr: COpaquePointer) : IMAPIProp(ptr) {
    fun ValidateState(ulUIParam: ULong, ulFlags: UInt): Int = checkHresult(abiIMAPIStatus_14(ptr, ulUIParam, ulFlags))
    fun SettingsDialog(ulUIParam: ULong, ulFlags: UInt): Int = checkHresult(abiIMAPIStatus_15(ptr, ulUIParam, ulFlags))
    fun ChangePassword(lpOldPass: CPointer<*>?, lpNewPass: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIStatus_16(ptr, lpOldPass, lpNewPass, ulFlags))
    fun ChangePassword(lpOldPass: CValuesRef<*>?, lpNewPass: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { ChangePassword(lpOldPass?.getPointer(this), lpNewPass?.getPointer(this), ulFlags) }
    fun FlushQueues(ulUIParam: ULong, cbTargetTransport: UInt, lpTargetTransport: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPIStatus_17(ptr, ulUIParam, cbTargetTransport, lpTargetTransport, ulFlags))
    fun FlushQueues(ulUIParam: ULong, cbTargetTransport: UInt, lpTargetTransport: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { FlushQueues(ulUIParam, cbTargetTransport, lpTargetTransport?.getPointer(this), ulFlags) }
}

private fun abiIMAPITable_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIMAPITable_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMAPITable_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMAPITable_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMAPITable_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMAPITable_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMAPITable_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMAPITable_10(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIMAPITable_11(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMAPITable_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMAPITable_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIMAPITable_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMAPITable_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMAPITable_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMAPITable_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMAPITable_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMAPITable_19(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIMAPITable_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMAPITable_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5))

private fun abiIMAPITable_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMAPITable_23(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMAPITable_24(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIMAPITable_25(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IMAPITable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CPointer<*>?): Int = checkHresult(abiIMAPITable_3(ptr, hResult, ulFlags, lppMAPIError))
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CValuesRef<*>?): Int = memScoped { GetLastError(hResult, ulFlags, lppMAPIError?.getPointer(this)) }
    fun Advise(ulEventMask: UInt, lpAdviseSink: CPointer<*>?, lpulConnection: CPointer<*>?): Int = checkHresult(abiIMAPITable_4(ptr, ulEventMask, lpAdviseSink, lpulConnection))
    fun Advise(ulEventMask: UInt, lpAdviseSink: CValuesRef<*>?, lpulConnection: CValuesRef<*>?): Int = memScoped { Advise(ulEventMask, lpAdviseSink?.getPointer(this), lpulConnection?.getPointer(this)) }
    fun Unadvise(ulConnection: UInt): Int = checkHresult(abiIMAPITable_5(ptr, ulConnection))
    fun GetStatus(lpulTableStatus: CPointer<*>?, lpulTableType: CPointer<*>?): Int = checkHresult(abiIMAPITable_6(ptr, lpulTableStatus, lpulTableType))
    fun GetStatus(lpulTableStatus: CValuesRef<*>?, lpulTableType: CValuesRef<*>?): Int = memScoped { GetStatus(lpulTableStatus?.getPointer(this), lpulTableType?.getPointer(this)) }
    fun SetColumns(lpPropTagArray: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPITable_7(ptr, lpPropTagArray, ulFlags))
    fun SetColumns(lpPropTagArray: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { SetColumns(lpPropTagArray?.getPointer(this), ulFlags) }
    fun QueryColumns(ulFlags: UInt, lpPropTagArray: CPointer<*>?): Int = checkHresult(abiIMAPITable_8(ptr, ulFlags, lpPropTagArray))
    fun QueryColumns(ulFlags: UInt, lpPropTagArray: CValuesRef<*>?): Int = memScoped { QueryColumns(ulFlags, lpPropTagArray?.getPointer(this)) }
    fun GetRowCount(ulFlags: UInt, lpulCount: CPointer<*>?): Int = checkHresult(abiIMAPITable_9(ptr, ulFlags, lpulCount))
    fun GetRowCount(ulFlags: UInt, lpulCount: CValuesRef<*>?): Int = memScoped { GetRowCount(ulFlags, lpulCount?.getPointer(this)) }
    fun SeekRow(bkOrigin: UInt, lRowCount: Int, lplRowsSought: CPointer<*>?): Int = checkHresult(abiIMAPITable_10(ptr, bkOrigin, lRowCount, lplRowsSought))
    fun SeekRow(bkOrigin: UInt, lRowCount: Int, lplRowsSought: CValuesRef<*>?): Int = memScoped { SeekRow(bkOrigin, lRowCount, lplRowsSought?.getPointer(this)) }
    fun SeekRowApprox(ulNumerator: UInt, ulDenominator: UInt): Int = checkHresult(abiIMAPITable_11(ptr, ulNumerator, ulDenominator))
    fun QueryPosition(lpulRow: CPointer<*>?, lpulNumerator: CPointer<*>?, lpulDenominator: CPointer<*>?): Int = checkHresult(abiIMAPITable_12(ptr, lpulRow, lpulNumerator, lpulDenominator))
    fun QueryPosition(lpulRow: CValuesRef<*>?, lpulNumerator: CValuesRef<*>?, lpulDenominator: CValuesRef<*>?): Int = memScoped { QueryPosition(lpulRow?.getPointer(this), lpulNumerator?.getPointer(this), lpulDenominator?.getPointer(this)) }
    fun FindRow(lpRestriction: CPointer<*>?, bkOrigin: UInt, ulFlags: UInt): Int = checkHresult(abiIMAPITable_13(ptr, lpRestriction, bkOrigin, ulFlags))
    fun FindRow(lpRestriction: CValuesRef<*>?, bkOrigin: UInt, ulFlags: UInt): Int = memScoped { FindRow(lpRestriction?.getPointer(this), bkOrigin, ulFlags) }
    fun Restrict(lpRestriction: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPITable_14(ptr, lpRestriction, ulFlags))
    fun Restrict(lpRestriction: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { Restrict(lpRestriction?.getPointer(this), ulFlags) }
    fun CreateBookmark(lpbkPosition: CPointer<*>?): Int = checkHresult(abiIMAPITable_15(ptr, lpbkPosition))
    fun CreateBookmark(lpbkPosition: CValuesRef<*>?): Int = memScoped { CreateBookmark(lpbkPosition?.getPointer(this)) }
    fun FreeBookmark(bkPosition: UInt): Int = checkHresult(abiIMAPITable_16(ptr, bkPosition))
    fun SortTable(lpSortCriteria: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMAPITable_17(ptr, lpSortCriteria, ulFlags))
    fun SortTable(lpSortCriteria: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { SortTable(lpSortCriteria?.getPointer(this), ulFlags) }
    fun QuerySortOrder(lppSortCriteria: CPointer<*>?): Int = checkHresult(abiIMAPITable_18(ptr, lppSortCriteria))
    fun QuerySortOrder(lppSortCriteria: CValuesRef<*>?): Int = memScoped { QuerySortOrder(lppSortCriteria?.getPointer(this)) }
    fun QueryRows(lRowCount: Int, ulFlags: UInt, lppRows: CPointer<*>?): Int = checkHresult(abiIMAPITable_19(ptr, lRowCount, ulFlags, lppRows))
    fun QueryRows(lRowCount: Int, ulFlags: UInt, lppRows: CValuesRef<*>?): Int = memScoped { QueryRows(lRowCount, ulFlags, lppRows?.getPointer(this)) }
    fun Abort(): Int = checkHresult(abiIMAPITable_20(ptr))
    fun ExpandRow(cbInstanceKey: UInt, pbInstanceKey: CPointer<*>?, ulRowCount: UInt, ulFlags: UInt, lppRows: CPointer<*>?, lpulMoreRows: CPointer<*>?): Int = checkHresult(abiIMAPITable_21(ptr, cbInstanceKey, pbInstanceKey, ulRowCount, ulFlags, lppRows, lpulMoreRows))
    fun ExpandRow(cbInstanceKey: UInt, pbInstanceKey: CValuesRef<*>?, ulRowCount: UInt, ulFlags: UInt, lppRows: CValuesRef<*>?, lpulMoreRows: CValuesRef<*>?): Int = memScoped { ExpandRow(cbInstanceKey, pbInstanceKey?.getPointer(this), ulRowCount, ulFlags, lppRows?.getPointer(this), lpulMoreRows?.getPointer(this)) }
    fun CollapseRow(cbInstanceKey: UInt, pbInstanceKey: CPointer<*>?, ulFlags: UInt, lpulRowCount: CPointer<*>?): Int = checkHresult(abiIMAPITable_22(ptr, cbInstanceKey, pbInstanceKey, ulFlags, lpulRowCount))
    fun CollapseRow(cbInstanceKey: UInt, pbInstanceKey: CValuesRef<*>?, ulFlags: UInt, lpulRowCount: CValuesRef<*>?): Int = memScoped { CollapseRow(cbInstanceKey, pbInstanceKey?.getPointer(this), ulFlags, lpulRowCount?.getPointer(this)) }
    fun WaitForCompletion(ulFlags: UInt, ulTimeout: UInt, lpulTableStatus: CPointer<*>?): Int = checkHresult(abiIMAPITable_23(ptr, ulFlags, ulTimeout, lpulTableStatus))
    fun WaitForCompletion(ulFlags: UInt, ulTimeout: UInt, lpulTableStatus: CValuesRef<*>?): Int = memScoped { WaitForCompletion(ulFlags, ulTimeout, lpulTableStatus?.getPointer(this)) }
    fun GetCollapseState(ulFlags: UInt, cbInstanceKey: UInt, lpbInstanceKey: CPointer<*>?, lpcbCollapseState: CPointer<*>?, lppbCollapseState: CPointer<*>?): Int = checkHresult(abiIMAPITable_24(ptr, ulFlags, cbInstanceKey, lpbInstanceKey, lpcbCollapseState, lppbCollapseState))
    fun GetCollapseState(ulFlags: UInt, cbInstanceKey: UInt, lpbInstanceKey: CValuesRef<*>?, lpcbCollapseState: CValuesRef<*>?, lppbCollapseState: CValuesRef<*>?): Int = memScoped { GetCollapseState(ulFlags, cbInstanceKey, lpbInstanceKey?.getPointer(this), lpcbCollapseState?.getPointer(this), lppbCollapseState?.getPointer(this)) }
    fun SetCollapseState(ulFlags: UInt, cbCollapseState: UInt, pbCollapseState: CPointer<*>?, lpbkLocation: CPointer<*>?): Int = checkHresult(abiIMAPITable_25(ptr, ulFlags, cbCollapseState, pbCollapseState, lpbkLocation))
    fun SetCollapseState(ulFlags: UInt, cbCollapseState: UInt, pbCollapseState: CValuesRef<*>?, lpbkLocation: CValuesRef<*>?): Int = memScoped { SetCollapseState(ulFlags, cbCollapseState, pbCollapseState?.getPointer(this), lpbkLocation?.getPointer(this)) }
}

open class IMailUser(ptr: COpaquePointer) : IMAPIProp(ptr) {
}

private fun abiIMessage_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMessage_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMessage_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMessage_17(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toInt())

private fun abiIMessage_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMessage_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMessage_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMessage_21(self: COpaquePointer?, a0: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IMessage(ptr: COpaquePointer) : IMAPIProp(ptr) {
    fun GetAttachmentTable(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIMessage_14(ptr, ulFlags, lppTable))
    fun GetAttachmentTable(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetAttachmentTable(ulFlags, lppTable?.getPointer(this)) }
    fun OpenAttach(ulAttachmentNum: UInt, lpInterface: CPointer<*>?, ulFlags: UInt, lppAttach: CPointer<*>?): Int = checkHresult(abiIMessage_15(ptr, ulAttachmentNum, lpInterface, ulFlags, lppAttach))
    fun OpenAttach(ulAttachmentNum: UInt, lpInterface: CValuesRef<*>?, ulFlags: UInt, lppAttach: CValuesRef<*>?): Int = memScoped { OpenAttach(ulAttachmentNum, lpInterface?.getPointer(this), ulFlags, lppAttach?.getPointer(this)) }
    fun CreateAttach(lpInterface: CPointer<*>?, ulFlags: UInt, lpulAttachmentNum: CPointer<*>?, lppAttach: CPointer<*>?): Int = checkHresult(abiIMessage_16(ptr, lpInterface, ulFlags, lpulAttachmentNum, lppAttach))
    fun CreateAttach(lpInterface: CValuesRef<*>?, ulFlags: UInt, lpulAttachmentNum: CValuesRef<*>?, lppAttach: CValuesRef<*>?): Int = memScoped { CreateAttach(lpInterface?.getPointer(this), ulFlags, lpulAttachmentNum?.getPointer(this), lppAttach?.getPointer(this)) }
    fun DeleteAttach(ulAttachmentNum: UInt, ulUIParam: ULong, lpProgress: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMessage_17(ptr, ulAttachmentNum, ulUIParam, lpProgress, ulFlags))
    fun DeleteAttach(ulAttachmentNum: UInt, ulUIParam: ULong, lpProgress: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { DeleteAttach(ulAttachmentNum, ulUIParam, lpProgress?.getPointer(this), ulFlags) }
    fun GetRecipientTable(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIMessage_18(ptr, ulFlags, lppTable))
    fun GetRecipientTable(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetRecipientTable(ulFlags, lppTable?.getPointer(this)) }
    fun ModifyRecipients(ulFlags: UInt, lpMods: CPointer<*>?): Int = checkHresult(abiIMessage_19(ptr, ulFlags, lpMods))
    fun ModifyRecipients(ulFlags: UInt, lpMods: CValuesRef<*>?): Int = memScoped { ModifyRecipients(ulFlags, lpMods?.getPointer(this)) }
    fun SubmitMessage(ulFlags: UInt): Int = checkHresult(abiIMessage_20(ptr, ulFlags))
    fun SetReadFlag(ulFlags: UInt): Int = checkHresult(abiIMessage_21(ptr, ulFlags))
}

private fun abiIMsgStore_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIMsgStore_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMsgStore_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIMsgStore_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIMsgStore_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMsgStore_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIMsgStore_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMsgStore_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMsgStore_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIMsgStore_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMsgStore_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMsgStore_25(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMsgStore_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMsgStore(ptr: COpaquePointer) : IMAPIProp(ptr) {
    fun Advise(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulEventMask: UInt, lpAdviseSink: CPointer<*>?, lpulConnection: CPointer<*>?): Int = checkHresult(abiIMsgStore_14(ptr, cbEntryID, lpEntryID, ulEventMask, lpAdviseSink, lpulConnection))
    fun Advise(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulEventMask: UInt, lpAdviseSink: CValuesRef<*>?, lpulConnection: CValuesRef<*>?): Int = memScoped { Advise(cbEntryID, lpEntryID?.getPointer(this), ulEventMask, lpAdviseSink?.getPointer(this), lpulConnection?.getPointer(this)) }
    fun Unadvise(ulConnection: UInt): Int = checkHresult(abiIMsgStore_15(ptr, ulConnection))
    fun CompareEntryIDs(cbEntryID1: UInt, lpEntryID1: CPointer<*>?, cbEntryID2: UInt, lpEntryID2: CPointer<*>?, ulFlags: UInt, lpulResult: CPointer<*>?): Int = checkHresult(abiIMsgStore_16(ptr, cbEntryID1, lpEntryID1, cbEntryID2, lpEntryID2, ulFlags, lpulResult))
    fun CompareEntryIDs(cbEntryID1: UInt, lpEntryID1: CValuesRef<*>?, cbEntryID2: UInt, lpEntryID2: CValuesRef<*>?, ulFlags: UInt, lpulResult: CValuesRef<*>?): Int = memScoped { CompareEntryIDs(cbEntryID1, lpEntryID1?.getPointer(this), cbEntryID2, lpEntryID2?.getPointer(this), ulFlags, lpulResult?.getPointer(this)) }
    fun OpenEntry(cbEntryID: UInt, lpEntryID: CPointer<*>?, lpInterface: CPointer<*>?, ulFlags: UInt, lpulObjType: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIMsgStore_17(ptr, cbEntryID, lpEntryID, lpInterface, ulFlags, lpulObjType, ppUnk))
    fun OpenEntry(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, lpInterface: CValuesRef<*>?, ulFlags: UInt, lpulObjType: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { OpenEntry(cbEntryID, lpEntryID?.getPointer(this), lpInterface?.getPointer(this), ulFlags, lpulObjType?.getPointer(this), ppUnk?.getPointer(this)) }
    fun SetReceiveFolder(lpszMessageClass: CPointer<*>?, ulFlags: UInt, cbEntryID: UInt, lpEntryID: CPointer<*>?): Int = checkHresult(abiIMsgStore_18(ptr, lpszMessageClass, ulFlags, cbEntryID, lpEntryID))
    fun SetReceiveFolder(lpszMessageClass: CValuesRef<*>?, ulFlags: UInt, cbEntryID: UInt, lpEntryID: CValuesRef<*>?): Int = memScoped { SetReceiveFolder(lpszMessageClass?.getPointer(this), ulFlags, cbEntryID, lpEntryID?.getPointer(this)) }
    fun GetReceiveFolder(lpszMessageClass: CPointer<*>?, ulFlags: UInt, lpcbEntryID: CPointer<*>?, lppEntryID: CPointer<*>?, lppszExplicitClass: CPointer<*>?): Int = checkHresult(abiIMsgStore_19(ptr, lpszMessageClass, ulFlags, lpcbEntryID, lppEntryID, lppszExplicitClass))
    fun GetReceiveFolder(lpszMessageClass: CValuesRef<*>?, ulFlags: UInt, lpcbEntryID: CValuesRef<*>?, lppEntryID: CValuesRef<*>?, lppszExplicitClass: CValuesRef<*>?): Int = memScoped { GetReceiveFolder(lpszMessageClass?.getPointer(this), ulFlags, lpcbEntryID?.getPointer(this), lppEntryID?.getPointer(this), lppszExplicitClass?.getPointer(this)) }
    fun GetReceiveFolderTable(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIMsgStore_20(ptr, ulFlags, lppTable))
    fun GetReceiveFolderTable(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetReceiveFolderTable(ulFlags, lppTable?.getPointer(this)) }
    fun StoreLogoff(lpulFlags: CPointer<*>?): Int = checkHresult(abiIMsgStore_21(ptr, lpulFlags))
    fun StoreLogoff(lpulFlags: CValuesRef<*>?): Int = memScoped { StoreLogoff(lpulFlags?.getPointer(this)) }
    fun AbortSubmit(cbEntryID: UInt, lpEntryID: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIMsgStore_22(ptr, cbEntryID, lpEntryID, ulFlags))
    fun AbortSubmit(cbEntryID: UInt, lpEntryID: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { AbortSubmit(cbEntryID, lpEntryID?.getPointer(this), ulFlags) }
    fun GetOutgoingQueue(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIMsgStore_23(ptr, ulFlags, lppTable))
    fun GetOutgoingQueue(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetOutgoingQueue(ulFlags, lppTable?.getPointer(this)) }
    fun SetLockState(lpMessage: CPointer<*>?, ulLockState: UInt): Int = checkHresult(abiIMsgStore_24(ptr, lpMessage, ulLockState))
    fun SetLockState(lpMessage: CValuesRef<*>?, ulLockState: UInt): Int = memScoped { SetLockState(lpMessage?.getPointer(this), ulLockState) }
    fun FinishedMsg(ulFlags: UInt, cbEntryID: UInt, lpEntryID: CPointer<*>?): Int = checkHresult(abiIMsgStore_25(ptr, ulFlags, cbEntryID, lpEntryID))
    fun FinishedMsg(ulFlags: UInt, cbEntryID: UInt, lpEntryID: CValuesRef<*>?): Int = memScoped { FinishedMsg(ulFlags, cbEntryID, lpEntryID?.getPointer(this)) }
    fun NotifyNewMail(lpNotification: CPointer<*>?): Int = checkHresult(abiIMsgStore_26(ptr, lpNotification))
    fun NotifyNewMail(lpNotification: CValuesRef<*>?): Int = memScoped { NotifyNewMail(lpNotification?.getPointer(this)) }
}

open class IProfSect(ptr: COpaquePointer) : IMAPIProp(ptr) {
}

private fun abiIPropData_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPropData_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropData_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPropData_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPropData(ptr: COpaquePointer) : IMAPIProp(ptr) {
    fun HrSetObjAccess(ulAccess: UInt): Int = checkHresult(abiIPropData_14(ptr, ulAccess))
    fun HrSetPropAccess(lpPropTagArray: CPointer<*>?, rgulAccess: CPointer<*>?): Int = checkHresult(abiIPropData_15(ptr, lpPropTagArray, rgulAccess))
    fun HrSetPropAccess(lpPropTagArray: CValuesRef<*>?, rgulAccess: CValuesRef<*>?): Int = memScoped { HrSetPropAccess(lpPropTagArray?.getPointer(this), rgulAccess?.getPointer(this)) }
    fun HrGetPropAccess(lppPropTagArray: CPointer<*>?, lprgulAccess: CPointer<*>?): Int = checkHresult(abiIPropData_16(ptr, lppPropTagArray, lprgulAccess))
    fun HrGetPropAccess(lppPropTagArray: CValuesRef<*>?, lprgulAccess: CValuesRef<*>?): Int = memScoped { HrGetPropAccess(lppPropTagArray?.getPointer(this), lprgulAccess?.getPointer(this)) }
    fun HrAddObjProps(lppPropTagArray: CPointer<*>?, lprgulAccess: CPointer<*>?): Int = checkHresult(abiIPropData_17(ptr, lppPropTagArray, lprgulAccess))
    fun HrAddObjProps(lppPropTagArray: CValuesRef<*>?, lprgulAccess: CValuesRef<*>?): Int = memScoped { HrAddObjProps(lppPropTagArray?.getPointer(this), lprgulAccess?.getPointer(this)) }
}

private fun abiIProviderAdmin_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIProviderAdmin_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIProviderAdmin_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: ULong, a4: UInt, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toLong(), a4.toInt(), address(a5))

private fun abiIProviderAdmin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProviderAdmin_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

open class IProviderAdmin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CPointer<*>?): Int = checkHresult(abiIProviderAdmin_3(ptr, hResult, ulFlags, lppMAPIError))
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CValuesRef<*>?): Int = memScoped { GetLastError(hResult, ulFlags, lppMAPIError?.getPointer(this)) }
    fun GetProviderTable(ulFlags: UInt, lppTable: CPointer<*>?): Int = checkHresult(abiIProviderAdmin_4(ptr, ulFlags, lppTable))
    fun GetProviderTable(ulFlags: UInt, lppTable: CValuesRef<*>?): Int = memScoped { GetProviderTable(ulFlags, lppTable?.getPointer(this)) }
    fun CreateProvider(lpszProvider: CPointer<*>?, cValues: UInt, lpProps: CPointer<*>?, ulUIParam: ULong, ulFlags: UInt, lpUID: CPointer<*>?): Int = checkHresult(abiIProviderAdmin_5(ptr, lpszProvider, cValues, lpProps, ulUIParam, ulFlags, lpUID))
    fun CreateProvider(lpszProvider: CValuesRef<*>?, cValues: UInt, lpProps: CValuesRef<*>?, ulUIParam: ULong, ulFlags: UInt, lpUID: CValuesRef<*>?): Int = memScoped { CreateProvider(lpszProvider?.getPointer(this), cValues, lpProps?.getPointer(this), ulUIParam, ulFlags, lpUID?.getPointer(this)) }
    fun DeleteProvider(lpUID: CPointer<*>?): Int = checkHresult(abiIProviderAdmin_6(ptr, lpUID))
    fun DeleteProvider(lpUID: CValuesRef<*>?): Int = memScoped { DeleteProvider(lpUID?.getPointer(this)) }
    fun OpenProfileSection(lpUID: CPointer<*>?, lpInterface: CPointer<*>?, ulFlags: UInt, lppProfSect: CPointer<*>?): Int = checkHresult(abiIProviderAdmin_7(ptr, lpUID, lpInterface, ulFlags, lppProfSect))
    fun OpenProfileSection(lpUID: CValuesRef<*>?, lpInterface: CValuesRef<*>?, ulFlags: UInt, lppProfSect: CValuesRef<*>?): Int = memScoped { OpenProfileSection(lpUID?.getPointer(this), lpInterface?.getPointer(this), ulFlags, lppProfSect?.getPointer(this)) }
}

private fun abiITableData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiITableData_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableData_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableData_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITableData_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITableData_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiITableData_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITableData_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITableData_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class ITableData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HrGetView(lpSSortOrderSet: CPointer<*>?, lpfCallerRelease: CPointer<*>?, ulCallerData: UInt, lppMAPITable: CPointer<*>?): Int = checkHresult(abiITableData_3(ptr, lpSSortOrderSet, lpfCallerRelease, ulCallerData, lppMAPITable))
    fun HrGetView(lpSSortOrderSet: CValuesRef<*>?, lpfCallerRelease: CValuesRef<*>?, ulCallerData: UInt, lppMAPITable: CValuesRef<*>?): Int = memScoped { HrGetView(lpSSortOrderSet?.getPointer(this), lpfCallerRelease?.getPointer(this), ulCallerData, lppMAPITable?.getPointer(this)) }
    fun HrModifyRow(param0: CPointer<*>?): Int = checkHresult(abiITableData_4(ptr, param0))
    fun HrModifyRow(param0: CValuesRef<*>?): Int = memScoped { HrModifyRow(param0?.getPointer(this)) }
    fun HrDeleteRow(lpSPropValue: CPointer<*>?): Int = checkHresult(abiITableData_5(ptr, lpSPropValue))
    fun HrDeleteRow(lpSPropValue: CValuesRef<*>?): Int = memScoped { HrDeleteRow(lpSPropValue?.getPointer(this)) }
    fun HrQueryRow(lpsPropValue: CPointer<*>?, lppSRow: CPointer<*>?, lpuliRow: CPointer<*>?): Int = checkHresult(abiITableData_6(ptr, lpsPropValue, lppSRow, lpuliRow))
    fun HrQueryRow(lpsPropValue: CValuesRef<*>?, lppSRow: CValuesRef<*>?, lpuliRow: CValuesRef<*>?): Int = memScoped { HrQueryRow(lpsPropValue?.getPointer(this), lppSRow?.getPointer(this), lpuliRow?.getPointer(this)) }
    fun HrEnumRow(ulRowNumber: UInt, lppSRow: CPointer<*>?): Int = checkHresult(abiITableData_7(ptr, ulRowNumber, lppSRow))
    fun HrEnumRow(ulRowNumber: UInt, lppSRow: CValuesRef<*>?): Int = memScoped { HrEnumRow(ulRowNumber, lppSRow?.getPointer(this)) }
    fun HrNotify(ulFlags: UInt, cValues: UInt, lpSPropValue: CPointer<*>?): Int = checkHresult(abiITableData_8(ptr, ulFlags, cValues, lpSPropValue))
    fun HrNotify(ulFlags: UInt, cValues: UInt, lpSPropValue: CValuesRef<*>?): Int = memScoped { HrNotify(ulFlags, cValues, lpSPropValue?.getPointer(this)) }
    fun HrInsertRow(uliRow: UInt, lpSRow: CPointer<*>?): Int = checkHresult(abiITableData_9(ptr, uliRow, lpSRow))
    fun HrInsertRow(uliRow: UInt, lpSRow: CValuesRef<*>?): Int = memScoped { HrInsertRow(uliRow, lpSRow?.getPointer(this)) }
    fun HrModifyRows(ulFlags: UInt, lpSRowSet: CPointer<*>?): Int = checkHresult(abiITableData_10(ptr, ulFlags, lpSRowSet))
    fun HrModifyRows(ulFlags: UInt, lpSRowSet: CValuesRef<*>?): Int = memScoped { HrModifyRows(ulFlags, lpSRowSet?.getPointer(this)) }
    fun HrDeleteRows(ulFlags: UInt, lprowsetToDelete: CPointer<*>?, cRowsDeleted: CPointer<*>?): Int = checkHresult(abiITableData_11(ptr, ulFlags, lprowsetToDelete, cRowsDeleted))
    fun HrDeleteRows(ulFlags: UInt, lprowsetToDelete: CValuesRef<*>?, cRowsDeleted: CValuesRef<*>?): Int = memScoped { HrDeleteRows(ulFlags, lprowsetToDelete?.getPointer(this), cRowsDeleted?.getPointer(this)) }
}

private fun abiIWABExtInit_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWABExtInit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(lpWABExtDisplay: CPointer<*>?): Int = checkHresult(abiIWABExtInit_3(ptr, lpWABExtDisplay))
    fun Initialize(lpWABExtDisplay: CValuesRef<*>?): Int = memScoped { Initialize(lpWABExtDisplay?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea22ebf0u, 0x87a4u, 0x11d1u, 0x9acf00a0c91f9c8buL)
    }
}

interface IWABExtInitImpl {
    fun Initialize(lpWABExtDisplay: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea22ebf0u, 0x87a4u, 0x11d1u, 0x9acf00a0c91f9c8buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea22ebf0u, 0x87a4u, 0x11d1u, 0x9acf00a0c91f9c8buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWABExtInitImpl).Initialize(a0) } },
            ))
        }
    }
}

private fun abiIWABObject_3(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIWABObject_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWABObject_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWABObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWABObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWABObject_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWABObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWABObject_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWABObject_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIWABObject_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWABObject_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWABObject_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIWABObject_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<SBinary>, a3: CPointer<*>?): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<SBinary>()), address(a3)) }

open class IWABObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CPointer<*>?): Int = checkHresult(abiIWABObject_3(ptr, hResult, ulFlags, lppMAPIError))
    fun GetLastError(hResult: Int, ulFlags: UInt, lppMAPIError: CValuesRef<*>?): Int = memScoped { GetLastError(hResult, ulFlags, lppMAPIError?.getPointer(this)) }
    fun AllocateBuffer(cbSize: UInt, lppBuffer: CPointer<*>?): Int = checkHresult(abiIWABObject_4(ptr, cbSize, lppBuffer))
    fun AllocateBuffer(cbSize: UInt, lppBuffer: CValuesRef<*>?): Int = memScoped { AllocateBuffer(cbSize, lppBuffer?.getPointer(this)) }
    fun AllocateMore(cbSize: UInt, lpObject: CPointer<*>?, lppBuffer: CPointer<*>?): Int = checkHresult(abiIWABObject_5(ptr, cbSize, lpObject, lppBuffer))
    fun AllocateMore(cbSize: UInt, lpObject: CValuesRef<*>?, lppBuffer: CValuesRef<*>?): Int = memScoped { AllocateMore(cbSize, lpObject?.getPointer(this), lppBuffer?.getPointer(this)) }
    fun FreeBuffer(lpBuffer: CPointer<*>?): Int = checkHresult(abiIWABObject_6(ptr, lpBuffer))
    fun FreeBuffer(lpBuffer: CValuesRef<*>?): Int = memScoped { FreeBuffer(lpBuffer?.getPointer(this)) }
    fun Backup(lpFileName: CPointer<*>?): Int = checkHresult(abiIWABObject_7(ptr, lpFileName))
    fun Backup(lpFileName: CValuesRef<*>?): Int = memScoped { Backup(lpFileName?.getPointer(this)) }
    fun Import(lpWIP: CPointer<*>?): Int = checkHresult(abiIWABObject_8(ptr, lpWIP))
    fun Import(lpWIP: CValuesRef<*>?): Int = memScoped { Import(lpWIP?.getPointer(this)) }
    fun Find(lpIAB: CPointer<*>?, hWnd: CPointer<*>?): Int = checkHresult(abiIWABObject_9(ptr, lpIAB, hWnd))
    fun Find(lpIAB: CValuesRef<*>?, hWnd: CValuesRef<*>?): Int = memScoped { Find(lpIAB?.getPointer(this), hWnd?.getPointer(this)) }
    fun VCardDisplay(lpIAB: CPointer<*>?, hWnd: CPointer<*>?, lpszFileName: CPointer<*>?): Int = checkHresult(abiIWABObject_10(ptr, lpIAB, hWnd, lpszFileName))
    fun VCardDisplay(lpIAB: CValuesRef<*>?, hWnd: CValuesRef<*>?, lpszFileName: CValuesRef<*>?): Int = memScoped { VCardDisplay(lpIAB?.getPointer(this), hWnd?.getPointer(this), lpszFileName?.getPointer(this)) }
    fun LDAPUrl(lpIAB: CPointer<*>?, hWnd: CPointer<*>?, ulFlags: UInt, lpszURL: CPointer<*>?, lppMailUser: CPointer<*>?): Int = checkHresult(abiIWABObject_11(ptr, lpIAB, hWnd, ulFlags, lpszURL, lppMailUser))
    fun LDAPUrl(lpIAB: CValuesRef<*>?, hWnd: CValuesRef<*>?, ulFlags: UInt, lpszURL: CValuesRef<*>?, lppMailUser: CValuesRef<*>?): Int = memScoped { LDAPUrl(lpIAB?.getPointer(this), hWnd?.getPointer(this), ulFlags, lpszURL?.getPointer(this), lppMailUser?.getPointer(this)) }
    fun VCardCreate(lpIAB: CPointer<*>?, ulFlags: UInt, lpszVCard: CPointer<*>?, lpMailUser: CPointer<*>?): Int = checkHresult(abiIWABObject_12(ptr, lpIAB, ulFlags, lpszVCard, lpMailUser))
    fun VCardCreate(lpIAB: CValuesRef<*>?, ulFlags: UInt, lpszVCard: CValuesRef<*>?, lpMailUser: CValuesRef<*>?): Int = memScoped { VCardCreate(lpIAB?.getPointer(this), ulFlags, lpszVCard?.getPointer(this), lpMailUser?.getPointer(this)) }
    fun VCardRetrieve(lpIAB: CPointer<*>?, ulFlags: UInt, lpszVCard: CPointer<*>?, lppMailUser: CPointer<*>?): Int = checkHresult(abiIWABObject_13(ptr, lpIAB, ulFlags, lpszVCard, lppMailUser))
    fun VCardRetrieve(lpIAB: CValuesRef<*>?, ulFlags: UInt, lpszVCard: CValuesRef<*>?, lppMailUser: CValuesRef<*>?): Int = memScoped { VCardRetrieve(lpIAB?.getPointer(this), ulFlags, lpszVCard?.getPointer(this), lppMailUser?.getPointer(this)) }
    fun GetMe(lpIAB: CPointer<*>?, ulFlags: UInt, lpdwAction: CPointer<*>?, lpsbEID: CPointer<*>?, hwnd: CPointer<*>?): Int = checkHresult(abiIWABObject_14(ptr, lpIAB, ulFlags, lpdwAction, lpsbEID, hwnd))
    fun GetMe(lpIAB: CValuesRef<*>?, ulFlags: UInt, lpdwAction: CValuesRef<*>?, lpsbEID: CValuesRef<*>?, hwnd: CValuesRef<*>?): Int = memScoped { GetMe(lpIAB?.getPointer(this), ulFlags, lpdwAction?.getPointer(this), lpsbEID?.getPointer(this), hwnd?.getPointer(this)) }
    fun SetMe(lpIAB: CPointer<*>?, ulFlags: UInt, sbEID: CValue<SBinary>, hwnd: CPointer<*>?): Int = checkHresult(abiIWABObject_15(ptr, lpIAB, ulFlags, sbEID, hwnd))
    fun SetMe(lpIAB: CValuesRef<*>?, ulFlags: UInt, sbEID: CValue<SBinary>, hwnd: CValuesRef<*>?): Int = memScoped { SetMe(lpIAB?.getPointer(this), ulFlags, sbEID, hwnd?.getPointer(this)) }
}

typealias LPWABACTIONITEM = Long

class MAPIERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszComponent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulLowLevelError: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulContext: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class MAPINAMEID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Kind_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lID: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var lpwstrName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var lpguid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulKind: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Kind: _Kind_e__Union get() = memberAt(16L)
}

class MAPIUID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val ab: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class MTSID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ab: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class NEWMAIL_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbEntryID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbParentID: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpParentID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpszMessageClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ulMessageFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 8)

        val err: ERROR_NOTIFICATION get() = memberAt(0L)
        val newmail: NEWMAIL_NOTIFICATION get() = memberAt(0L)
        val obj: OBJECT_NOTIFICATION get() = memberAt(0L)
        val tab: TABLE_NOTIFICATION get() = memberAt(0L)
        val ext: EXTENDED_NOTIFICATION get() = memberAt(0L)
        val statobj: STATUS_OBJECT_NOTIFICATION get() = memberAt(0L)
    }

    var ulEventType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulAlignPad: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val info: _info_e__Union get() = memberAt(8L)
}

class NOTIFKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ab: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class OBJECT_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbEntryID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulObjType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbParentID: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lpParentID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbOldID: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpOldID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbOldParentID: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpOldParentID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpPropTagArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SAndRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cRes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SAppTimeArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SBinary(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SBinaryArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpbin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SBitMaskRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var relBMR: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SCommentRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpProp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SComparePropsRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var relop: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPropTag2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SContentRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulFuzzyLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpProp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SCurrencyArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpcur: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SDateTimeArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpft: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SDoubleArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpdbl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SExistRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulReserved1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulReserved2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SGuidArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpguid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SLPSTRArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lppszA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SLargeIntegerArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpli: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SLongArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SNotRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SOrRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cRes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SPropProblem(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ulIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var scode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class SPropProblemArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cProblem: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aProblem: CPointer<SPropProblem> get() = arrayMemberAt(4L)
}

class SPropTagArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aulPropTag: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class SPropValue(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ulPropTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAlignPad: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Value: __UPV get() = memberAt(8L)
}

class SPropertyRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var relop: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpProp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SRealArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpflt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _res_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val resCompareProps: SComparePropsRestriction get() = memberAt(0L)
        val resAnd: SAndRestriction get() = memberAt(0L)
        val resOr: SOrRestriction get() = memberAt(0L)
        val resNot: SNotRestriction get() = memberAt(0L)
        val resContent: SContentRestriction get() = memberAt(0L)
        val resProperty: SPropertyRestriction get() = memberAt(0L)
        val resBitMask: SBitMaskRestriction get() = memberAt(0L)
        val resSize: SSizeRestriction get() = memberAt(0L)
        val resExist: SExistRestriction get() = memberAt(0L)
        val resSub: SSubRestriction get() = memberAt(0L)
        val resComment: SCommentRestriction get() = memberAt(0L)
    }

    var rt: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val res: _res_e__Union get() = memberAt(8L)
}

class SRow(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulAdrEntryPad: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cValues: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpProps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SRowSet(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cRows: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aRow: CPointer<SRow> get() = arrayMemberAt(8L)
}

class SShortArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpi: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SSizeRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var relop: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulPropTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cb: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class SSortOrder(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulPropTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulOrder: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SSortOrderSet(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cSorts: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCategories: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cExpanded: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val aSort: CPointer<SSortOrder> get() = arrayMemberAt(12L)
}

class SSubRestriction(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulSubObject: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpRes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class STATUS_OBJECT_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbEntryID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpEntryID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cValues: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpPropVals: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SWStringArray(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cValues: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lppszW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class TABLE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var ulTableEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hResult: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val propIndex: SPropValue get() = memberAt(8L)
    val propPrior: SPropValue get() = memberAt(32L)
    val row: SRow get() = memberAt(56L)
    var ulPad: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class WABEXTDISPLAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpWABObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpAdrBook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpPropObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fReadOnly: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var fDataChanged: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpsz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class WABIMPORTPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpAdrBook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpszFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WAB_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val guidPSExt: GUID get() = memberAt(28L)
}

class __UPV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var i: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var l: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ul: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flt: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var dbl: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var b: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val cur: windows.win32.system.com.CY get() = memberAt(0L)
    var at: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    val ft: platform.windows.FILETIME get() = memberAt(0L)
    var lpszA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val bin: SBinary get() = memberAt(0L)
    var lpszW: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpguid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var li: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val MVi: SShortArray get() = memberAt(0L)
    val MVl: SLongArray get() = memberAt(0L)
    val MVflt: SRealArray get() = memberAt(0L)
    val MVdbl: SDoubleArray get() = memberAt(0L)
    val MVcur: SCurrencyArray get() = memberAt(0L)
    val MVat: SAppTimeArray get() = memberAt(0L)
    val MVft: SDateTimeArray get() = memberAt(0L)
    val MVbin: SBinaryArray get() = memberAt(0L)
    val MVszA: SLPSTRArray get() = memberAt(0L)
    val MVszW: SWStringArray get() = memberAt(0L)
    val MVguid: SGuidArray get() = memberAt(0L)
    val MVli: SLargeIntegerArray get() = memberAt(0L)
    var err: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

