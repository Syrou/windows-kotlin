@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.fileserverresourcemanager

import kotlinx.cinterop.*
import windows.runtime.*

val AdSyncTask: CValue<GUID> get() = guidOf(0x2ae64751u, 0xb728u, 0x4d6bu, 0x97a0b2da2e7d2a3buL)

typealias AdrClientDisplayFlags = Int

const val AdrClientDisplayFlags_AllowEmailRequests: Int = 1

const val AdrClientDisplayFlags_ShowDeviceTroubleshooting: Int = 2

typealias AdrClientErrorType = Int

const val AdrClientErrorType_Unknown: Int = 0

const val AdrClientErrorType_AccessDenied: Int = 1

const val AdrClientErrorType_FileNotFound: Int = 2

typealias AdrClientFlags = Int

const val AdrClientFlags_None: Int = 0

const val AdrClientFlags_FailForLocalPaths: Int = 1

const val AdrClientFlags_FailIfNotSupportedByServer: Int = 2

const val AdrClientFlags_FailIfNotDomainJoined: Int = 4

typealias AdrEmailFlags = Int

const val AdrEmailFlags_PutDataOwnerOnToLine: Int = 1

const val AdrEmailFlags_PutAdminOnToLine: Int = 2

const val AdrEmailFlags_IncludeDeviceClaims: Int = 4

const val AdrEmailFlags_IncludeUserInfo: Int = 8

const val AdrEmailFlags_GenerateEventLog: Int = 16

const val FSRM_DISPID_FEATURE_MASK: UInt = 0xf000000u

const val FSRM_DISPID_INTERFACE_A_MASK: UInt = 0xf00000u

const val FSRM_DISPID_INTERFACE_B_MASK: UInt = 0xf0000u

const val FSRM_DISPID_INTERFACE_C_MASK: UInt = 0xf000u

const val FSRM_DISPID_INTERFACE_D_MASK: UInt = 0xf00u

const val FSRM_DISPID_IS_PROPERTY: UInt = 0x80u

const val FSRM_DISPID_METHOD_NUM_MASK: UInt = 0x7fu

const val FSRM_DISPID_FEATURE_GENERAL: UInt = 0x1000000u

const val FSRM_DISPID_FEATURE_QUOTA: UInt = 0x2000000u

const val FSRM_DISPID_FEATURE_FILESCREEN: UInt = 0x3000000u

const val FSRM_DISPID_FEATURE_REPORTS: UInt = 0x4000000u

const val FSRM_DISPID_FEATURE_CLASSIFICATION: UInt = 0x5000000u

const val FSRM_DISPID_FEATURE_PIPELINE: UInt = 0x6000000u

const val FsrmMaxNumberThresholds: UInt = 0x10u

const val FsrmMinThresholdValue: UInt = 0x1u

const val FsrmMaxThresholdValue: UInt = 0xfau

const val FsrmMinQuotaLimit: UInt = 0x400u

const val FsrmMaxExcludeFolders: UInt = 0x20u

const val FsrmMaxNumberPropertyDefinitions: UInt = 0x64u

const val MessageSizeLimit: UInt = 0x1000u

const val FsrmDaysNotSpecified: Int = -1

const val FSRM_S_PARTIAL_BATCH: Int = 283396

const val FSRM_S_PARTIAL_CLASSIFICATION: Int = 283397

const val FSRM_S_CLASSIFICATION_SCAN_FAILURES: Int = 283398

const val FSRM_E_NOT_FOUND: Int = -2147200255

const val FSRM_E_INVALID_SCHEDULER_ARGUMENT: Int = -2147200254

const val FSRM_E_ALREADY_EXISTS: Int = -2147200253

const val FSRM_E_PATH_NOT_FOUND: Int = -2147200252

const val FSRM_E_INVALID_USER: Int = -2147200251

const val FSRM_E_INVALID_PATH: Int = -2147200250

const val FSRM_E_INVALID_LIMIT: Int = -2147200249

const val FSRM_E_INVALID_NAME: Int = -2147200248

const val FSRM_E_FAIL_BATCH: Int = -2147200247

const val FSRM_E_INVALID_TEXT: Int = -2147200246

const val FSRM_E_INVALID_IMPORT_VERSION: Int = -2147200245

const val FSRM_E_OUT_OF_RANGE: Int = -2147200243

const val FSRM_E_REQD_PARAM_MISSING: Int = -2147200242

const val FSRM_E_INVALID_COMBINATION: Int = -2147200241

const val FSRM_E_DUPLICATE_NAME: Int = -2147200240

const val FSRM_E_NOT_SUPPORTED: Int = -2147200239

const val FSRM_E_DRIVER_NOT_READY: Int = -2147200237

const val FSRM_E_INSUFFICIENT_DISK: Int = -2147200236

const val FSRM_E_VOLUME_UNSUPPORTED: Int = -2147200235

const val FSRM_E_UNEXPECTED: Int = -2147200234

const val FSRM_E_INSECURE_PATH: Int = -2147200233

const val FSRM_E_INVALID_SMTP_SERVER: Int = -2147200232

const val FSRM_E_AUTO_QUOTA: Int = 283419

const val FSRM_E_EMAIL_NOT_SENT: Int = -2147200228

const val FSRM_E_INVALID_EMAIL_ADDRESS: Int = -2147200226

const val FSRM_E_FILE_SYSTEM_CORRUPT: Int = -2147200225

const val FSRM_E_LONG_CMDLINE: Int = -2147200224

const val FSRM_E_INVALID_FILEGROUP_DEFINITION: Int = -2147200223

const val FSRM_E_INVALID_DATASCREEN_DEFINITION: Int = -2147200220

const val FSRM_E_INVALID_REPORT_FORMAT: Int = -2147200216

const val FSRM_E_INVALID_REPORT_DESC: Int = -2147200215

const val FSRM_E_INVALID_FILENAME: Int = -2147200214

const val FSRM_E_SHADOW_COPY: Int = -2147200212

const val FSRM_E_XML_CORRUPTED: Int = -2147200211

const val FSRM_E_CLUSTER_NOT_RUNNING: Int = -2147200210

const val FSRM_E_STORE_NOT_INSTALLED: Int = -2147200209

const val FSRM_E_NOT_CLUSTER_VOLUME: Int = -2147200208

const val FSRM_E_DIFFERENT_CLUSTER_GROUP: Int = -2147200207

const val FSRM_E_REPORT_TYPE_ALREADY_EXISTS: Int = -2147200206

const val FSRM_E_REPORT_JOB_ALREADY_RUNNING: Int = -2147200205

const val FSRM_E_REPORT_GENERATION_ERR: Int = -2147200204

const val FSRM_E_REPORT_TASK_TRIGGER: Int = -2147200203

const val FSRM_E_LOADING_DISABLED_MODULE: Int = -2147200202

const val FSRM_E_CANNOT_AGGREGATE: Int = -2147200201

const val FSRM_E_MESSAGE_LIMIT_EXCEEDED: Int = -2147200200

const val FSRM_E_OBJECT_IN_USE: Int = -2147200199

const val FSRM_E_CANNOT_RENAME_PROPERTY: Int = -2147200198

const val FSRM_E_CANNOT_CHANGE_PROPERTY_TYPE: Int = -2147200197

const val FSRM_E_MAX_PROPERTY_DEFINITIONS: Int = -2147200196

const val FSRM_E_CLASSIFICATION_ALREADY_RUNNING: Int = -2147200195

const val FSRM_E_CLASSIFICATION_NOT_RUNNING: Int = -2147200194

const val FSRM_E_FILE_MANAGEMENT_JOB_ALREADY_RUNNING: Int = -2147200193

const val FSRM_E_FILE_MANAGEMENT_JOB_EXPIRATION: Int = -2147200192

const val FSRM_E_FILE_MANAGEMENT_JOB_CUSTOM: Int = -2147200191

const val FSRM_E_FILE_MANAGEMENT_JOB_NOTIFICATION: Int = -2147200190

const val FSRM_E_FILE_OPEN_ERROR: Int = -2147200189

const val FSRM_E_UNSECURE_LINK_TO_HOSTED_MODULE: Int = -2147200188

const val FSRM_E_CACHE_INVALID: Int = -2147200187

const val FSRM_E_CACHE_MODULE_ALREADY_EXISTS: Int = -2147200186

const val FSRM_E_FILE_MANAGEMENT_EXPIRATION_DIR_IN_SCOPE: Int = -2147200185

const val FSRM_E_FILE_MANAGEMENT_JOB_ALREADY_EXISTS: Int = -2147200184

const val FSRM_E_PROPERTY_DELETED: Int = -2147200183

const val FSRM_E_LAST_ACCESS_UPDATE_DISABLED: Int = -2147200176

const val FSRM_E_NO_PROPERTY_VALUE: Int = -2147200175

const val FSRM_E_INPROC_MODULE_BLOCKED: Int = -2147200174

const val FSRM_E_ENUM_PROPERTIES_FAILED: Int = -2147200173

const val FSRM_E_SET_PROPERTY_FAILED: Int = -2147200172

const val FSRM_E_CANNOT_STORE_PROPERTIES: Int = -2147200171

const val FSRM_E_CANNOT_ALLOW_REPARSE_POINT_TAG: Int = -2147200170

const val FSRM_E_PARTIAL_CLASSIFICATION_PROPERTY_NOT_FOUND: Int = -2147200169

const val FSRM_E_TEXTREADER_NOT_INITIALIZED: Int = -2147200168

const val FSRM_E_TEXTREADER_IFILTER_NOT_FOUND: Int = -2147200167

const val FSRM_E_PERSIST_PROPERTIES_FAILED_ENCRYPTED: Int = -2147200166

const val FSRM_E_TEXTREADER_IFILTER_CLSID_MALFORMED: Int = -2147200160

const val FSRM_E_TEXTREADER_STREAM_ERROR: Int = -2147200159

const val FSRM_E_TEXTREADER_FILENAME_TOO_LONG: Int = -2147200158

const val FSRM_E_INCOMPATIBLE_FORMAT: Int = -2147200157

const val FSRM_E_FILE_ENCRYPTED: Int = -2147200156

const val FSRM_E_PERSIST_PROPERTIES_FAILED: Int = -2147200155

const val FSRM_E_VOLUME_OFFLINE: Int = -2147200154

const val FSRM_E_FILE_MANAGEMENT_ACTION_TIMEOUT: Int = -2147200153

const val FSRM_E_FILE_MANAGEMENT_ACTION_GET_EXITCODE_FAILED: Int = -2147200152

const val FSRM_E_MODULE_INVALID_PARAM: Int = -2147200151

const val FSRM_E_MODULE_INITIALIZATION: Int = -2147200150

const val FSRM_E_MODULE_SESSION_INITIALIZATION: Int = -2147200149

const val FSRM_E_CLASSIFICATION_SCAN_FAIL: Int = -2147200148

const val FSRM_E_FILE_MANAGEMENT_JOB_NOT_LEGACY_ACCESSIBLE: Int = -2147200147

const val FSRM_E_FILE_MANAGEMENT_JOB_MAX_FILE_CONDITIONS: Int = -2147200146

const val FSRM_E_CANNOT_USE_DEPRECATED_PROPERTY: Int = -2147200145

const val FSRM_E_SYNC_TASK_TIMEOUT: Int = -2147200144

const val FSRM_E_CANNOT_USE_DELETED_PROPERTY: Int = -2147200143

const val FSRM_E_INVALID_AD_CLAIM: Int = -2147200142

const val FSRM_E_CLASSIFICATION_CANCELED: Int = -2147200141

const val FSRM_E_INVALID_FOLDER_PROPERTY_STORE: Int = -2147200140

const val FSRM_E_REBUILDING_FODLER_TYPE_INDEX: Int = -2147200139

const val FSRM_E_PROPERTY_MUST_APPLY_TO_FILES: Int = -2147200138

const val FSRM_E_CLASSIFICATION_TIMEOUT: Int = -2147200137

const val FSRM_E_CLASSIFICATION_PARTIAL_BATCH: Int = -2147200136

const val FSRM_E_CANNOT_DELETE_SYSTEM_PROPERTY: Int = -2147200135

const val FSRM_E_FILE_IN_USE: Int = -2147200134

const val FSRM_E_ERROR_NOT_ENABLED: Int = -2147200133

const val FSRM_E_CANNOT_CREATE_TEMP_COPY: Int = -2147200132

const val FSRM_E_NO_EMAIL_ADDRESS: Int = -2147200131

const val FSRM_E_ADR_MAX_EMAILS_SENT: Int = -2147200130

const val FSRM_E_PATH_NOT_IN_NAMESPACE: Int = -2147200129

const val FSRM_E_RMS_TEMPLATE_NOT_FOUND: Int = -2147200128

const val FSRM_E_SECURE_PROPERTIES_NOT_SUPPORTED: Int = -2147200127

const val FSRM_E_RMS_NO_PROTECTORS_INSTALLED: Int = -2147200126

const val FSRM_E_RMS_NO_PROTECTOR_INSTALLED_FOR_FILE: Int = -2147200125

const val FSRM_E_PROPERTY_MUST_APPLY_TO_FOLDERS: Int = -2147200124

const val FSRM_E_PROPERTY_MUST_BE_SECURE: Int = -2147200123

const val FSRM_E_PROPERTY_MUST_BE_GLOBAL: Int = -2147200122

const val FSRM_E_WMI_FAILURE: Int = -2147200121

const val FSRM_E_FILE_MANAGEMENT_JOB_RMS: Int = -2147200120

const val FSRM_E_SYNC_TASK_HAD_ERRORS: Int = -2147200119

const val FSRM_E_ADR_SRV_NOT_SUPPORTED: Int = -2147200112

const val FSRM_E_ADR_PATH_IS_LOCAL: Int = -2147200111

const val FSRM_E_ADR_NOT_DOMAIN_JOINED: Int = -2147200110

const val FSRM_E_CANNOT_REMOVE_READONLY: Int = -2147200109

const val FSRM_E_FILE_MANAGEMENT_JOB_INVALID_CONTINUOUS_CONFIG: Int = -2147200108

const val FSRM_E_LEGACY_SCHEDULE: Int = -2147200107

const val FSRM_E_CSC_PATH_NOT_SUPPORTED: Int = -2147200106

const val FSRM_E_EXPIRATION_PATH_NOT_WRITEABLE: Int = -2147200105

const val FSRM_E_EXPIRATION_PATH_TOO_LONG: Int = -2147200104

const val FSRM_E_EXPIRATION_VOLUME_NOT_NTFS: Int = -2147200103

const val FSRM_E_FILE_MANAGEMENT_JOB_DEPRECATED: Int = -2147200102

const val FSRM_E_MODULE_TIMEOUT: Int = -2147200101

open class DIFsrmClassificationEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26942db0u, 0xdabfu, 0x41d8u, 0xbbddb129a9f70424uL)
    }
}

interface DIFsrmClassificationEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26942db0u, 0xdabfu, 0x41d8u, 0xbbddb129a9f70424uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26942db0u, 0xdabfu, 0x41d8u, 0xbbddb129a9f70424uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DIFsrmClassificationEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DIFsrmClassificationEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DIFsrmClassificationEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DIFsrmClassificationEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

val FsrmAccessDeniedRemediationClient: CValue<GUID> get() = guidOf(0x100b4fc8u, 0x74c1u, 0x470fu, 0xb1b7dd7b6bae79bduL)

typealias FsrmAccountType = Int

const val FsrmAccountType_Unknown: Int = 0

const val FsrmAccountType_NetworkService: Int = 1

const val FsrmAccountType_LocalService: Int = 2

const val FsrmAccountType_LocalSystem: Int = 3

const val FsrmAccountType_InProc: Int = 4

const val FsrmAccountType_External: Int = 5

const val FsrmAccountType_Automatic: Int = 500

typealias FsrmActionType = Int

const val FsrmActionType_Unknown: Int = 0

const val FsrmActionType_EventLog: Int = 1

const val FsrmActionType_Email: Int = 2

const val FsrmActionType_Command: Int = 3

const val FsrmActionType_Report: Int = 4

typealias FsrmClassificationLoggingFlags = Int

const val FsrmClassificationLoggingFlags_None: Int = 0

const val FsrmClassificationLoggingFlags_ClassificationsInLogFile: Int = 1

const val FsrmClassificationLoggingFlags_ErrorsInLogFile: Int = 2

const val FsrmClassificationLoggingFlags_ClassificationsInSystemLog: Int = 4

const val FsrmClassificationLoggingFlags_ErrorsInSystemLog: Int = 8

val FsrmClassificationManager: CValue<GUID> get() = guidOf(0xb15c0e47u, 0xc391u, 0x45b9u, 0x95c8eb596c853f3auL)

typealias FsrmCollectionState = Int

const val FsrmCollectionState_Fetching: Int = 1

const val FsrmCollectionState_Committing: Int = 2

const val FsrmCollectionState_Complete: Int = 3

const val FsrmCollectionState_Cancelled: Int = 4

typealias FsrmCommitOptions = Int

const val FsrmCommitOptions_None: Int = 0

const val FsrmCommitOptions_Asynchronous: Int = 1

typealias FsrmEnumOptions = Int

const val FsrmEnumOptions_None: Int = 0

const val FsrmEnumOptions_Asynchronous: Int = 1

const val FsrmEnumOptions_CheckRecycleBin: Int = 2

const val FsrmEnumOptions_IncludeClusterNodes: Int = 4

const val FsrmEnumOptions_IncludeDeprecatedObjects: Int = 8

typealias FsrmEventType = Int

const val FsrmEventType_Unknown: Int = 0

const val FsrmEventType_Information: Int = 1

const val FsrmEventType_Warning: Int = 2

const val FsrmEventType_Error: Int = 3

typealias FsrmExecutionOption = Int

const val FsrmExecutionOption_Unknown: Int = 0

const val FsrmExecutionOption_EvaluateUnset: Int = 1

const val FsrmExecutionOption_ReEvaluate_ConsiderExistingValue: Int = 2

const val FsrmExecutionOption_ReEvaluate_IgnoreExistingValue: Int = 3

val FsrmExportImport: CValue<GUID> get() = guidOf(0x1482dc37u, 0xfae9u, 0x4787u, 0x90258ce4e024ab56uL)

typealias FsrmFileConditionType = Int

const val FsrmFileConditionType_Unknown: Int = 0

const val FsrmFileConditionType_Property: Int = 1

val FsrmFileGroupManager: CValue<GUID> get() = guidOf(0x8f1363f6u, 0x656fu, 0x4496u, 0x922613aecbd7718fuL)

val FsrmFileManagementJobManager: CValue<GUID> get() = guidOf(0xeb18f9b2u, 0x4c3au, 0x4321u, 0xb203205120cff614uL)

typealias FsrmFileManagementLoggingFlags = Int

const val FsrmFileManagementLoggingFlags_None: Int = 0

const val FsrmFileManagementLoggingFlags_Error: Int = 1

const val FsrmFileManagementLoggingFlags_Information: Int = 2

const val FsrmFileManagementLoggingFlags_Audit: Int = 4

typealias FsrmFileManagementType = Int

const val FsrmFileManagementType_Unknown: Int = 0

const val FsrmFileManagementType_Expiration: Int = 1

const val FsrmFileManagementType_Custom: Int = 2

const val FsrmFileManagementType_Rms: Int = 3

typealias FsrmFileScreenFlags = Int

const val FsrmFileScreenFlags_Enforce: Int = 1

val FsrmFileScreenManager: CValue<GUID> get() = guidOf(0x95941183u, 0xdb53u, 0x4c5fu, 0xb37b7d0921cf9dc7uL)

val FsrmFileScreenTemplateManager: CValue<GUID> get() = guidOf(0x243111dfu, 0xe474u, 0x46aau, 0xa054eaa33edc292auL)

typealias FsrmFileStreamingInterfaceType = Int

const val FsrmFileStreamingInterfaceType_Unknown: Int = 0

const val FsrmFileStreamingInterfaceType_ILockBytes: Int = 1

const val FsrmFileStreamingInterfaceType_IStream: Int = 2

typealias FsrmFileStreamingMode = Int

const val FsrmFileStreamingMode_Unknown: Int = 0

const val FsrmFileStreamingMode_Read: Int = 1

const val FsrmFileStreamingMode_Write: Int = 2

typealias FsrmFileSystemPropertyId = Int

const val FsrmFileSystemPropertyId_Undefined: Int = 0

const val FsrmFileSystemPropertyId_FileName: Int = 1

const val FsrmFileSystemPropertyId_DateCreated: Int = 2

const val FsrmFileSystemPropertyId_DateLastAccessed: Int = 3

const val FsrmFileSystemPropertyId_DateLastModified: Int = 4

const val FsrmFileSystemPropertyId_DateNow: Int = 5

typealias FsrmGetFilePropertyOptions = Int

const val FsrmGetFilePropertyOptions_None: Int = 0

const val FsrmGetFilePropertyOptions_NoRuleEvaluation: Int = 1

const val FsrmGetFilePropertyOptions_Persistent: Int = 2

const val FsrmGetFilePropertyOptions_FailOnPersistErrors: Int = 4

const val FsrmGetFilePropertyOptions_SkipOrphaned: Int = 8

val FsrmPathMapper: CValue<GUID> get() = guidOf(0xf3be42bdu, 0x8ac2u, 0x409eu, 0xbbd8faf9b6b41febuL)

val FsrmPipelineModuleConnector: CValue<GUID> get() = guidOf(0xc7643375u, 0x1eb5u, 0x44deu, 0xa062623547d933bcuL)

typealias FsrmPipelineModuleType = Int

const val FsrmPipelineModuleType_Unknown: Int = 0

const val FsrmPipelineModuleType_Storage: Int = 1

const val FsrmPipelineModuleType_Classifier: Int = 2

typealias FsrmPropertyBagField = Int

const val FsrmPropertyBagField_AccessVolume: Int = 0

const val FsrmPropertyBagField_VolumeGuidName: Int = 1

typealias FsrmPropertyBagFlags = Int

const val FsrmPropertyBagFlags_UpdatedByClassifier: Int = 1

const val FsrmPropertyBagFlags_FailedLoadingProperties: Int = 2

const val FsrmPropertyBagFlags_FailedSavingProperties: Int = 4

const val FsrmPropertyBagFlags_FailedClassifyingProperties: Int = 8

typealias FsrmPropertyConditionType = Int

const val FsrmPropertyConditionType_Unknown: Int = 0

const val FsrmPropertyConditionType_Equal: Int = 1

const val FsrmPropertyConditionType_NotEqual: Int = 2

const val FsrmPropertyConditionType_GreaterThan: Int = 3

const val FsrmPropertyConditionType_LessThan: Int = 4

const val FsrmPropertyConditionType_Contain: Int = 5

const val FsrmPropertyConditionType_Exist: Int = 6

const val FsrmPropertyConditionType_NotExist: Int = 7

const val FsrmPropertyConditionType_StartWith: Int = 8

const val FsrmPropertyConditionType_EndWith: Int = 9

const val FsrmPropertyConditionType_ContainedIn: Int = 10

const val FsrmPropertyConditionType_PrefixOf: Int = 11

const val FsrmPropertyConditionType_SuffixOf: Int = 12

const val FsrmPropertyConditionType_MatchesPattern: Int = 13

typealias FsrmPropertyDefinitionAppliesTo = Int

const val FsrmPropertyDefinitionAppliesTo_Files: Int = 1

const val FsrmPropertyDefinitionAppliesTo_Folders: Int = 2

typealias FsrmPropertyDefinitionFlags = Int

const val FsrmPropertyDefinitionFlags_Global: Int = 1

const val FsrmPropertyDefinitionFlags_Deprecated: Int = 2

const val FsrmPropertyDefinitionFlags_Secure: Int = 4

typealias FsrmPropertyDefinitionType = Int

const val FsrmPropertyDefinitionType_Unknown: Int = 0

const val FsrmPropertyDefinitionType_OrderedList: Int = 1

const val FsrmPropertyDefinitionType_MultiChoiceList: Int = 2

const val FsrmPropertyDefinitionType_SingleChoiceList: Int = 3

const val FsrmPropertyDefinitionType_String: Int = 4

const val FsrmPropertyDefinitionType_MultiString: Int = 5

const val FsrmPropertyDefinitionType_Int: Int = 6

const val FsrmPropertyDefinitionType_Bool: Int = 7

const val FsrmPropertyDefinitionType_Date: Int = 8

typealias FsrmPropertyFlags = Int

const val FsrmPropertyFlags_None: Int = 0

const val FsrmPropertyFlags_Orphaned: Int = 1

const val FsrmPropertyFlags_RetrievedFromCache: Int = 2

const val FsrmPropertyFlags_RetrievedFromStorage: Int = 4

const val FsrmPropertyFlags_SetByClassifier: Int = 8

const val FsrmPropertyFlags_Deleted: Int = 16

const val FsrmPropertyFlags_Reclassified: Int = 32

const val FsrmPropertyFlags_AggregationFailed: Int = 64

const val FsrmPropertyFlags_Existing: Int = 128

const val FsrmPropertyFlags_FailedLoadingProperties: Int = 256

const val FsrmPropertyFlags_FailedClassifyingProperties: Int = 512

const val FsrmPropertyFlags_FailedSavingProperties: Int = 1024

const val FsrmPropertyFlags_Secure: Int = 2048

const val FsrmPropertyFlags_PolicyDerived: Int = 4096

const val FsrmPropertyFlags_Inherited: Int = 8192

const val FsrmPropertyFlags_Manual: Int = 16384

const val FsrmPropertyFlags_ExplicitValueDeleted: Int = 32768

const val FsrmPropertyFlags_PropertyDeletedFromClear: Int = 65536

const val FsrmPropertyFlags_PropertySourceMask: Int = 14

const val FsrmPropertyFlags_PersistentMask: Int = 20480

typealias FsrmPropertyValueType = Int

const val FsrmPropertyValueType_Undefined: Int = 0

const val FsrmPropertyValueType_Literal: Int = 1

const val FsrmPropertyValueType_DateOffset: Int = 2

typealias FsrmQuotaFlags = Int

const val FsrmQuotaFlags_Enforce: Int = 256

const val FsrmQuotaFlags_Disable: Int = 512

const val FsrmQuotaFlags_StatusIncomplete: Int = 65536

const val FsrmQuotaFlags_StatusRebuilding: Int = 131072

val FsrmQuotaManager: CValue<GUID> get() = guidOf(0x90dcab7fu, 0x347cu, 0x4bfcu, 0xb543540326305fbeuL)

val FsrmQuotaTemplateManager: CValue<GUID> get() = guidOf(0x97d3d443u, 0x251cu, 0x4337u, 0x81e7b32e8f4ee65euL)

typealias FsrmReportFilter = Int

const val FsrmReportFilter_MinSize: Int = 1

const val FsrmReportFilter_MinAgeDays: Int = 2

const val FsrmReportFilter_MaxAgeDays: Int = 3

const val FsrmReportFilter_MinQuotaUsage: Int = 4

const val FsrmReportFilter_FileGroups: Int = 5

const val FsrmReportFilter_Owners: Int = 6

const val FsrmReportFilter_NamePattern: Int = 7

const val FsrmReportFilter_Property: Int = 8

typealias FsrmReportFormat = Int

const val FsrmReportFormat_Unknown: Int = 0

const val FsrmReportFormat_DHtml: Int = 1

const val FsrmReportFormat_Html: Int = 2

const val FsrmReportFormat_Txt: Int = 3

const val FsrmReportFormat_Csv: Int = 4

const val FsrmReportFormat_Xml: Int = 5

typealias FsrmReportGenerationContext = Int

const val FsrmReportGenerationContext_Undefined: Int = 1

const val FsrmReportGenerationContext_ScheduledReport: Int = 2

const val FsrmReportGenerationContext_InteractiveReport: Int = 3

const val FsrmReportGenerationContext_IncidentReport: Int = 4

typealias FsrmReportLimit = Int

const val FsrmReportLimit_MaxFiles: Int = 1

const val FsrmReportLimit_MaxFileGroups: Int = 2

const val FsrmReportLimit_MaxOwners: Int = 3

const val FsrmReportLimit_MaxFilesPerFileGroup: Int = 4

const val FsrmReportLimit_MaxFilesPerOwner: Int = 5

const val FsrmReportLimit_MaxFilesPerDuplGroup: Int = 6

const val FsrmReportLimit_MaxDuplicateGroups: Int = 7

const val FsrmReportLimit_MaxQuotas: Int = 8

const val FsrmReportLimit_MaxFileScreenEvents: Int = 9

const val FsrmReportLimit_MaxPropertyValues: Int = 10

const val FsrmReportLimit_MaxFilesPerPropertyValue: Int = 11

const val FsrmReportLimit_MaxFolders: Int = 12

val FsrmReportManager: CValue<GUID> get() = guidOf(0x58ef37u, 0xaa66u, 0x4c48u, 0xbd5b2fce432ab0c8uL)

typealias FsrmReportRunningStatus = Int

const val FsrmReportRunningStatus_Unknown: Int = 0

const val FsrmReportRunningStatus_NotRunning: Int = 1

const val FsrmReportRunningStatus_Queued: Int = 2

const val FsrmReportRunningStatus_Running: Int = 3

val FsrmReportScheduler: CValue<GUID> get() = guidOf(0xea25f1b8u, 0x1b8du, 0x4290u, 0x8ee8e17c12c2fe20uL)

typealias FsrmReportType = Int

const val FsrmReportType_Unknown: Int = 0

const val FsrmReportType_LargeFiles: Int = 1

const val FsrmReportType_FilesByType: Int = 2

const val FsrmReportType_LeastRecentlyAccessed: Int = 3

const val FsrmReportType_MostRecentlyAccessed: Int = 4

const val FsrmReportType_QuotaUsage: Int = 5

const val FsrmReportType_FilesByOwner: Int = 6

const val FsrmReportType_ExportReport: Int = 7

const val FsrmReportType_DuplicateFiles: Int = 8

const val FsrmReportType_FileScreenAudit: Int = 9

const val FsrmReportType_FilesByProperty: Int = 10

const val FsrmReportType_AutomaticClassification: Int = 11

const val FsrmReportType_Expiration: Int = 12

const val FsrmReportType_FoldersByProperty: Int = 13

typealias FsrmRuleFlags = Int

const val FsrmRuleFlags_Disabled: Int = 256

const val FsrmRuleFlags_ClearAutomaticallyClassifiedProperty: Int = 1024

const val FsrmRuleFlags_ClearManuallyClassifiedProperty: Int = 2048

const val FsrmRuleFlags_Invalid: Int = 4096

typealias FsrmRuleType = Int

const val FsrmRuleType_Unknown: Int = 0

const val FsrmRuleType_Classification: Int = 1

const val FsrmRuleType_Generic: Int = 2

val FsrmSetting: CValue<GUID> get() = guidOf(0xf556d708u, 0x6d4du, 0x4594u, 0x9c617dbb0dae2a46uL)

typealias FsrmStorageModuleCaps = Int

const val FsrmStorageModuleCaps_Unknown: Int = 0

const val FsrmStorageModuleCaps_CanGet: Int = 1

const val FsrmStorageModuleCaps_CanSet: Int = 2

const val FsrmStorageModuleCaps_CanHandleDirectories: Int = 4

const val FsrmStorageModuleCaps_CanHandleFiles: Int = 8

typealias FsrmStorageModuleType = Int

const val FsrmStorageModuleType_Unknown: Int = 0

const val FsrmStorageModuleType_Cache: Int = 1

const val FsrmStorageModuleType_InFile: Int = 2

const val FsrmStorageModuleType_Database: Int = 3

const val FsrmStorageModuleType_System: Int = 100

typealias FsrmTemplateApplyOptions = Int

const val FsrmTemplateApplyOptions_ApplyToDerivedMatching: Int = 1

const val FsrmTemplateApplyOptions_ApplyToDerivedAll: Int = 2

private fun abiIFsrmAccessDeniedRemediationClient_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2, a3, address(a4), address(a5), address(a6))

open class IFsrmAccessDeniedRemediationClient(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Show(parentWnd: ULong, accessPath: CPointer<*>?, errorType: Int, flags: Int, windowTitle: CPointer<*>?, windowMessage: CPointer<*>?, result: CPointer<*>?): Int = checkHresult(abiIFsrmAccessDeniedRemediationClient_7(ptr, parentWnd, accessPath, errorType, flags, windowTitle, windowMessage, result))
    fun Show(parentWnd: ULong, accessPath: CValuesRef<*>?, errorType: Int, flags: Int, windowTitle: CValuesRef<*>?, windowMessage: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { Show(parentWnd, accessPath?.getPointer(this), errorType, flags, windowTitle?.getPointer(this), windowMessage?.getPointer(this), result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40002314u, 0x590bu, 0x45a5u, 0x8e1b8c05da527e52uL)
    }
}

interface IFsrmAccessDeniedRemediationClientImpl : windows.win32.system.com.IDispatchImpl {
    fun Show(parentWnd: ULong, accessPath: COpaquePointer?, errorType: Int, flags: Int, windowTitle: COpaquePointer?, windowMessage: COpaquePointer?, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40002314u, 0x590bu, 0x45a5u, 0x8e1b8c05da527e52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40002314u, 0x590bu, 0x45a5u, 0x8e1b8c05da527e52uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAccessDeniedRemediationClientImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmAccessDeniedRemediationClientImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmAccessDeniedRemediationClientImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmAccessDeniedRemediationClientImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IFsrmAccessDeniedRemediationClientImpl).Show(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIFsrmAction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmAction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmAction_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmAction_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmAction_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmAction(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(id: CPointer<*>?): Int = checkHresult(abiIFsrmAction_7(ptr, id))
    fun get_Id(id: CValuesRef<*>?): Int = memScoped { get_Id(id?.getPointer(this)) }
    fun get_ActionType(actionType: CPointer<*>?): Int = checkHresult(abiIFsrmAction_8(ptr, actionType))
    fun get_ActionType(actionType: CValuesRef<*>?): Int = memScoped { get_ActionType(actionType?.getPointer(this)) }
    fun get_RunLimitInterval(minutes: CPointer<*>?): Int = checkHresult(abiIFsrmAction_9(ptr, minutes))
    fun get_RunLimitInterval(minutes: CValuesRef<*>?): Int = memScoped { get_RunLimitInterval(minutes?.getPointer(this)) }
    fun put_RunLimitInterval(minutes: Int): Int = checkHresult(abiIFsrmAction_10(ptr, minutes))
    fun Delete(): Int = checkHresult(abiIFsrmAction_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL)
    }
}

interface IFsrmActionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(id: COpaquePointer?): Int
    fun get_ActionType(actionType: COpaquePointer?): Int
    fun get_RunLimitInterval(minutes: COpaquePointer?): Int
    fun put_RunLimitInterval(minutes: Int): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).get_ActionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).get_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionImpl).put_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmActionImpl).Delete() } },
            ))
        }
    }
}

private fun abiIFsrmActionCommand_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmActionCommand_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmActionCommand_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmActionCommand_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionCommand_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsrmActionCommand(ptr: COpaquePointer) : IFsrmAction(ptr) {
    fun get_ExecutablePath(executablePath: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_12(ptr, executablePath))
    fun get_ExecutablePath(executablePath: CValuesRef<*>?): Int = memScoped { get_ExecutablePath(executablePath?.getPointer(this)) }
    fun put_ExecutablePath(executablePath: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_13(ptr, executablePath))
    fun put_ExecutablePath(executablePath: CValuesRef<*>?): Int = memScoped { put_ExecutablePath(executablePath?.getPointer(this)) }
    fun get_Arguments(arguments: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_14(ptr, arguments))
    fun get_Arguments(arguments: CValuesRef<*>?): Int = memScoped { get_Arguments(arguments?.getPointer(this)) }
    fun put_Arguments(arguments: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_15(ptr, arguments))
    fun put_Arguments(arguments: CValuesRef<*>?): Int = memScoped { put_Arguments(arguments?.getPointer(this)) }
    fun get_Account(account: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_16(ptr, account))
    fun get_Account(account: CValuesRef<*>?): Int = memScoped { get_Account(account?.getPointer(this)) }
    fun put_Account(account: Int): Int = checkHresult(abiIFsrmActionCommand_17(ptr, account))
    fun get_WorkingDirectory(workingDirectory: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_18(ptr, workingDirectory))
    fun get_WorkingDirectory(workingDirectory: CValuesRef<*>?): Int = memScoped { get_WorkingDirectory(workingDirectory?.getPointer(this)) }
    fun put_WorkingDirectory(workingDirectory: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_19(ptr, workingDirectory))
    fun put_WorkingDirectory(workingDirectory: CValuesRef<*>?): Int = memScoped { put_WorkingDirectory(workingDirectory?.getPointer(this)) }
    fun get_MonitorCommand(monitorCommand: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_20(ptr, monitorCommand))
    fun get_MonitorCommand(monitorCommand: CValuesRef<*>?): Int = memScoped { get_MonitorCommand(monitorCommand?.getPointer(this)) }
    fun put_MonitorCommand(monitorCommand: Short): Int = checkHresult(abiIFsrmActionCommand_21(ptr, monitorCommand))
    fun get_KillTimeOut(minutes: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_22(ptr, minutes))
    fun get_KillTimeOut(minutes: CValuesRef<*>?): Int = memScoped { get_KillTimeOut(minutes?.getPointer(this)) }
    fun put_KillTimeOut(minutes: Int): Int = checkHresult(abiIFsrmActionCommand_23(ptr, minutes))
    fun get_LogResult(logResults: CPointer<*>?): Int = checkHresult(abiIFsrmActionCommand_24(ptr, logResults))
    fun get_LogResult(logResults: CValuesRef<*>?): Int = memScoped { get_LogResult(logResults?.getPointer(this)) }
    fun put_LogResult(logResults: Short): Int = checkHresult(abiIFsrmActionCommand_25(ptr, logResults))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12937789u, 0xe247u, 0x4917u, 0x9c20f3ee9c7ee783uL)
    }
}

interface IFsrmActionCommandImpl : IFsrmActionImpl {
    fun get_ExecutablePath(executablePath: COpaquePointer?): Int
    fun put_ExecutablePath(executablePath: COpaquePointer?): Int
    fun get_Arguments(arguments: COpaquePointer?): Int
    fun put_Arguments(arguments: COpaquePointer?): Int
    fun get_Account(account: COpaquePointer?): Int
    fun put_Account(account: Int): Int
    fun get_WorkingDirectory(workingDirectory: COpaquePointer?): Int
    fun put_WorkingDirectory(workingDirectory: COpaquePointer?): Int
    fun get_MonitorCommand(monitorCommand: COpaquePointer?): Int
    fun put_MonitorCommand(monitorCommand: Short): Int
    fun get_KillTimeOut(minutes: COpaquePointer?): Int
    fun put_KillTimeOut(minutes: Int): Int
    fun get_LogResult(logResults: COpaquePointer?): Int
    fun put_LogResult(logResults: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12937789u, 0xe247u, 0x4917u, 0x9c20f3ee9c7ee783uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12937789u, 0xe247u, 0x4917u, 0x9c20f3ee9c7ee783uL), guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_ActionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionCommandImpl).put_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_ExecutablePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).put_ExecutablePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_Arguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).put_Arguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionCommandImpl).put_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).put_WorkingDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_MonitorCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmActionCommandImpl).put_MonitorCommand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_KillTimeOut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionCommandImpl).put_KillTimeOut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionCommandImpl).get_LogResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmActionCommandImpl).put_LogResult(a0) } },
            ))
        }
    }
}

private fun abiIFsrmActionEmail_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmActionEmail(ptr: COpaquePointer) : IFsrmAction(ptr) {
    fun get_MailFrom(mailFrom: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_12(ptr, mailFrom))
    fun get_MailFrom(mailFrom: CValuesRef<*>?): Int = memScoped { get_MailFrom(mailFrom?.getPointer(this)) }
    fun put_MailFrom(mailFrom: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_13(ptr, mailFrom))
    fun put_MailFrom(mailFrom: CValuesRef<*>?): Int = memScoped { put_MailFrom(mailFrom?.getPointer(this)) }
    fun get_MailReplyTo(mailReplyTo: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_14(ptr, mailReplyTo))
    fun get_MailReplyTo(mailReplyTo: CValuesRef<*>?): Int = memScoped { get_MailReplyTo(mailReplyTo?.getPointer(this)) }
    fun put_MailReplyTo(mailReplyTo: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_15(ptr, mailReplyTo))
    fun put_MailReplyTo(mailReplyTo: CValuesRef<*>?): Int = memScoped { put_MailReplyTo(mailReplyTo?.getPointer(this)) }
    fun get_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_16(ptr, mailTo))
    fun get_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { get_MailTo(mailTo?.getPointer(this)) }
    fun put_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_17(ptr, mailTo))
    fun put_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { put_MailTo(mailTo?.getPointer(this)) }
    fun get_MailCc(mailCc: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_18(ptr, mailCc))
    fun get_MailCc(mailCc: CValuesRef<*>?): Int = memScoped { get_MailCc(mailCc?.getPointer(this)) }
    fun put_MailCc(mailCc: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_19(ptr, mailCc))
    fun put_MailCc(mailCc: CValuesRef<*>?): Int = memScoped { put_MailCc(mailCc?.getPointer(this)) }
    fun get_MailBcc(mailBcc: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_20(ptr, mailBcc))
    fun get_MailBcc(mailBcc: CValuesRef<*>?): Int = memScoped { get_MailBcc(mailBcc?.getPointer(this)) }
    fun put_MailBcc(mailBcc: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_21(ptr, mailBcc))
    fun put_MailBcc(mailBcc: CValuesRef<*>?): Int = memScoped { put_MailBcc(mailBcc?.getPointer(this)) }
    fun get_MailSubject(mailSubject: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_22(ptr, mailSubject))
    fun get_MailSubject(mailSubject: CValuesRef<*>?): Int = memScoped { get_MailSubject(mailSubject?.getPointer(this)) }
    fun put_MailSubject(mailSubject: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_23(ptr, mailSubject))
    fun put_MailSubject(mailSubject: CValuesRef<*>?): Int = memScoped { put_MailSubject(mailSubject?.getPointer(this)) }
    fun get_MessageText(messageText: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_24(ptr, messageText))
    fun get_MessageText(messageText: CValuesRef<*>?): Int = memScoped { get_MessageText(messageText?.getPointer(this)) }
    fun put_MessageText(messageText: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail_25(ptr, messageText))
    fun put_MessageText(messageText: CValuesRef<*>?): Int = memScoped { put_MessageText(messageText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd646567du, 0x26aeu, 0x4caau, 0x9f844e0aad207fcauL)
    }
}

interface IFsrmActionEmailImpl : IFsrmActionImpl {
    fun get_MailFrom(mailFrom: COpaquePointer?): Int
    fun put_MailFrom(mailFrom: COpaquePointer?): Int
    fun get_MailReplyTo(mailReplyTo: COpaquePointer?): Int
    fun put_MailReplyTo(mailReplyTo: COpaquePointer?): Int
    fun get_MailTo(mailTo: COpaquePointer?): Int
    fun put_MailTo(mailTo: COpaquePointer?): Int
    fun get_MailCc(mailCc: COpaquePointer?): Int
    fun put_MailCc(mailCc: COpaquePointer?): Int
    fun get_MailBcc(mailBcc: COpaquePointer?): Int
    fun put_MailBcc(mailBcc: COpaquePointer?): Int
    fun get_MailSubject(mailSubject: COpaquePointer?): Int
    fun put_MailSubject(mailSubject: COpaquePointer?): Int
    fun get_MessageText(messageText: COpaquePointer?): Int
    fun put_MessageText(messageText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd646567du, 0x26aeu, 0x4caau, 0x9f844e0aad207fcauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd646567du, 0x26aeu, 0x4caau, 0x9f844e0aad207fcauL), guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_ActionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionEmailImpl).put_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MailFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MailFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MailReplyTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MailReplyTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MailCc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MailCc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MailBcc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MailBcc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MailSubject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MailSubject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).get_MessageText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmailImpl).put_MessageText(a0) } },
            ))
        }
    }
}

private fun abiIFsrmActionEmail2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEmail2_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IFsrmActionEmail2(ptr: COpaquePointer) : IFsrmActionEmail(ptr) {
    fun get_AttachmentFileListSize(attachmentFileListSize: CPointer<*>?): Int = checkHresult(abiIFsrmActionEmail2_26(ptr, attachmentFileListSize))
    fun get_AttachmentFileListSize(attachmentFileListSize: CValuesRef<*>?): Int = memScoped { get_AttachmentFileListSize(attachmentFileListSize?.getPointer(this)) }
    fun put_AttachmentFileListSize(attachmentFileListSize: Int): Int = checkHresult(abiIFsrmActionEmail2_27(ptr, attachmentFileListSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8276702fu, 0x2532u, 0x4839u, 0x89bf4872609a2ea4uL)
    }
}

interface IFsrmActionEmail2Impl : IFsrmActionEmailImpl {
    fun get_AttachmentFileListSize(attachmentFileListSize: COpaquePointer?): Int
    fun put_AttachmentFileListSize(attachmentFileListSize: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8276702fu, 0x2532u, 0x4839u, 0x89bf4872609a2ea4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8276702fu, 0x2532u, 0x4839u, 0x89bf4872609a2ea4uL), guidOf(0xd646567du, 0x26aeu, 0x4caau, 0x9f844e0aad207fcauL), guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_ActionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionEmail2Impl).put_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MailFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MailFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MailReplyTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MailReplyTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MailCc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MailCc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MailBcc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MailBcc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MailSubject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MailSubject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_MessageText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).put_MessageText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEmail2Impl).get_AttachmentFileListSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionEmail2Impl).put_AttachmentFileListSize(a0) } },
            ))
        }
    }
}

private fun abiIFsrmActionEventLog_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEventLog_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmActionEventLog_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionEventLog_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmActionEventLog(ptr: COpaquePointer) : IFsrmAction(ptr) {
    fun get_EventType(eventType: CPointer<*>?): Int = checkHresult(abiIFsrmActionEventLog_12(ptr, eventType))
    fun get_EventType(eventType: CValuesRef<*>?): Int = memScoped { get_EventType(eventType?.getPointer(this)) }
    fun put_EventType(eventType: Int): Int = checkHresult(abiIFsrmActionEventLog_13(ptr, eventType))
    fun get_MessageText(messageText: CPointer<*>?): Int = checkHresult(abiIFsrmActionEventLog_14(ptr, messageText))
    fun get_MessageText(messageText: CValuesRef<*>?): Int = memScoped { get_MessageText(messageText?.getPointer(this)) }
    fun put_MessageText(messageText: CPointer<*>?): Int = checkHresult(abiIFsrmActionEventLog_15(ptr, messageText))
    fun put_MessageText(messageText: CValuesRef<*>?): Int = memScoped { put_MessageText(messageText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c8f96c3u, 0x5d94u, 0x4f37u, 0xa4f4f56ab463546fuL)
    }
}

interface IFsrmActionEventLogImpl : IFsrmActionImpl {
    fun get_EventType(eventType: COpaquePointer?): Int
    fun put_EventType(eventType: Int): Int
    fun get_MessageText(messageText: COpaquePointer?): Int
    fun put_MessageText(messageText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c8f96c3u, 0x5d94u, 0x4f37u, 0xa4f4f56ab463546fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c8f96c3u, 0x5d94u, 0x4f37u, 0xa4f4f56ab463546fuL), guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).get_ActionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).get_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionEventLogImpl).put_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).get_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionEventLogImpl).put_EventType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).get_MessageText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionEventLogImpl).put_MessageText(a0) } },
            ))
        }
    }
}

private fun abiIFsrmActionReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionReport_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionReport_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmActionReport_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmActionReport(ptr: COpaquePointer) : IFsrmAction(ptr) {
    fun get_ReportTypes(reportTypes: CPointer<*>?): Int = checkHresult(abiIFsrmActionReport_12(ptr, reportTypes))
    fun get_ReportTypes(reportTypes: CValuesRef<*>?): Int = memScoped { get_ReportTypes(reportTypes?.getPointer(this)) }
    fun put_ReportTypes(reportTypes: CPointer<*>?): Int = checkHresult(abiIFsrmActionReport_13(ptr, reportTypes))
    fun put_ReportTypes(reportTypes: CValuesRef<*>?): Int = memScoped { put_ReportTypes(reportTypes?.getPointer(this)) }
    fun get_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmActionReport_14(ptr, mailTo))
    fun get_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { get_MailTo(mailTo?.getPointer(this)) }
    fun put_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmActionReport_15(ptr, mailTo))
    fun put_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { put_MailTo(mailTo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dbe63c4u, 0xb340u, 0x48a0u, 0xa5b0158e07fc567euL)
    }
}

interface IFsrmActionReportImpl : IFsrmActionImpl {
    fun get_ReportTypes(reportTypes: COpaquePointer?): Int
    fun put_ReportTypes(reportTypes: COpaquePointer?): Int
    fun get_MailTo(mailTo: COpaquePointer?): Int
    fun put_MailTo(mailTo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dbe63c4u, 0xb340u, 0x48a0u, 0xa5b0158e07fc567euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2dbe63c4u, 0xb340u, 0x48a0u, 0xa5b0158e07fc567euL), guidOf(0x6cd6408au, 0xae60u, 0x463bu, 0x9ef1e117534d69dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).get_ActionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).get_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmActionReportImpl).put_RunLimitInterval(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).get_ReportTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).put_ReportTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).get_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmActionReportImpl).put_MailTo(a0) } },
            ))
        }
    }
}

private fun abiIFsrmAutoApplyQuota_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmAutoApplyQuota_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmAutoApplyQuota_30(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IFsrmAutoApplyQuota(ptr: COpaquePointer) : IFsrmQuotaObject(ptr) {
    fun get_ExcludeFolders(folders: CPointer<*>?): Int = checkHresult(abiIFsrmAutoApplyQuota_28(ptr, folders))
    fun get_ExcludeFolders(folders: CValuesRef<*>?): Int = memScoped { get_ExcludeFolders(folders?.getPointer(this)) }
    fun put_ExcludeFolders(folders: CPointer<*>?): Int = checkHresult(abiIFsrmAutoApplyQuota_29(ptr, folders))
    fun put_ExcludeFolders(folders: CValuesRef<*>?): Int = memScoped { put_ExcludeFolders(folders?.getPointer(this)) }
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: CPointer<*>?): Int = checkHresult(abiIFsrmAutoApplyQuota_30(ptr, commitOptions, applyOptions, derivedObjectsResult))
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: CValuesRef<*>?): Int = memScoped { CommitAndUpdateDerived(commitOptions, applyOptions, derivedObjectsResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf82e5729u, 0x6abau, 0x4740u, 0xbfc7c7f58f75fb7buL)
    }
}

interface IFsrmAutoApplyQuotaImpl : IFsrmQuotaObjectImpl {
    fun get_ExcludeFolders(folders: COpaquePointer?): Int
    fun put_ExcludeFolders(folders: COpaquePointer?): Int
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf82e5729u, 0x6abau, 0x4740u, 0xbfc7c7f58f75fb7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf82e5729u, 0x6abau, 0x4740u, 0xbfc7c7f58f75fb7buL), guidOf(0x42dc3511u, 0x61d5u, 0x48aeu, 0xb6dc59fc00c0a8d6uL), guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_QuotaLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).put_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_Thresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).AddThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).DeleteThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).ModifyThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).CreateThresholdAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).EnumThresholdActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_UserSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_SourceTemplateName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_MatchesSourceTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).ApplyTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).get_ExcludeFolders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).put_ExcludeFolders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmAutoApplyQuotaImpl).CommitAndUpdateDerived(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmClassificationManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmClassificationManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmClassificationManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmClassificationManager_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationManager_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmClassificationManager_21(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFsrmClassificationManager_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmClassificationManager_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmClassificationManager_24(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFsrmClassificationManager_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmClassificationManager_26(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmClassificationManager_27(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmClassificationManager_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmClassificationManager_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFsrmClassificationManager_30(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmClassificationManager_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIFsrmClassificationManager_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmClassificationManager_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFsrmClassificationManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ClassificationReportFormats(formats: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_7(ptr, formats))
    fun get_ClassificationReportFormats(formats: CValuesRef<*>?): Int = memScoped { get_ClassificationReportFormats(formats?.getPointer(this)) }
    fun put_ClassificationReportFormats(formats: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_8(ptr, formats))
    fun put_ClassificationReportFormats(formats: CValuesRef<*>?): Int = memScoped { put_ClassificationReportFormats(formats?.getPointer(this)) }
    fun get_Logging(logging: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_9(ptr, logging))
    fun get_Logging(logging: CValuesRef<*>?): Int = memScoped { get_Logging(logging?.getPointer(this)) }
    fun put_Logging(logging: Int): Int = checkHresult(abiIFsrmClassificationManager_10(ptr, logging))
    fun get_ClassificationReportMailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_11(ptr, mailTo))
    fun get_ClassificationReportMailTo(mailTo: CValuesRef<*>?): Int = memScoped { get_ClassificationReportMailTo(mailTo?.getPointer(this)) }
    fun put_ClassificationReportMailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_12(ptr, mailTo))
    fun put_ClassificationReportMailTo(mailTo: CValuesRef<*>?): Int = memScoped { put_ClassificationReportMailTo(mailTo?.getPointer(this)) }
    fun get_ClassificationReportEnabled(reportEnabled: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_13(ptr, reportEnabled))
    fun get_ClassificationReportEnabled(reportEnabled: CValuesRef<*>?): Int = memScoped { get_ClassificationReportEnabled(reportEnabled?.getPointer(this)) }
    fun put_ClassificationReportEnabled(reportEnabled: Short): Int = checkHresult(abiIFsrmClassificationManager_14(ptr, reportEnabled))
    fun get_ClassificationLastReportPathWithoutExtension(lastReportPath: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_15(ptr, lastReportPath))
    fun get_ClassificationLastReportPathWithoutExtension(lastReportPath: CValuesRef<*>?): Int = memScoped { get_ClassificationLastReportPathWithoutExtension(lastReportPath?.getPointer(this)) }
    fun get_ClassificationLastError(lastError: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_16(ptr, lastError))
    fun get_ClassificationLastError(lastError: CValuesRef<*>?): Int = memScoped { get_ClassificationLastError(lastError?.getPointer(this)) }
    fun get_ClassificationRunningStatus(runningStatus: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_17(ptr, runningStatus))
    fun get_ClassificationRunningStatus(runningStatus: CValuesRef<*>?): Int = memScoped { get_ClassificationRunningStatus(runningStatus?.getPointer(this)) }
    fun EnumPropertyDefinitions(options: Int, propertyDefinitions: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_18(ptr, options, propertyDefinitions))
    fun EnumPropertyDefinitions(options: Int, propertyDefinitions: CValuesRef<*>?): Int = memScoped { EnumPropertyDefinitions(options, propertyDefinitions?.getPointer(this)) }
    fun CreatePropertyDefinition(propertyDefinition: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_19(ptr, propertyDefinition))
    fun CreatePropertyDefinition(propertyDefinition: CValuesRef<*>?): Int = memScoped { CreatePropertyDefinition(propertyDefinition?.getPointer(this)) }
    fun GetPropertyDefinition(propertyName: CPointer<*>?, propertyDefinition: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_20(ptr, propertyName, propertyDefinition))
    fun GetPropertyDefinition(propertyName: CValuesRef<*>?, propertyDefinition: CValuesRef<*>?): Int = memScoped { GetPropertyDefinition(propertyName?.getPointer(this), propertyDefinition?.getPointer(this)) }
    fun EnumRules(ruleType: Int, options: Int, Rules: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_21(ptr, ruleType, options, Rules))
    fun EnumRules(ruleType: Int, options: Int, Rules: CValuesRef<*>?): Int = memScoped { EnumRules(ruleType, options, Rules?.getPointer(this)) }
    fun CreateRule(ruleType: Int, Rule: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_22(ptr, ruleType, Rule))
    fun CreateRule(ruleType: Int, Rule: CValuesRef<*>?): Int = memScoped { CreateRule(ruleType, Rule?.getPointer(this)) }
    fun GetRule(ruleName: CPointer<*>?, ruleType: Int, Rule: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_23(ptr, ruleName, ruleType, Rule))
    fun GetRule(ruleName: CValuesRef<*>?, ruleType: Int, Rule: CValuesRef<*>?): Int = memScoped { GetRule(ruleName?.getPointer(this), ruleType, Rule?.getPointer(this)) }
    fun EnumModuleDefinitions(moduleType: Int, options: Int, moduleDefinitions: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_24(ptr, moduleType, options, moduleDefinitions))
    fun EnumModuleDefinitions(moduleType: Int, options: Int, moduleDefinitions: CValuesRef<*>?): Int = memScoped { EnumModuleDefinitions(moduleType, options, moduleDefinitions?.getPointer(this)) }
    fun CreateModuleDefinition(moduleType: Int, moduleDefinition: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_25(ptr, moduleType, moduleDefinition))
    fun CreateModuleDefinition(moduleType: Int, moduleDefinition: CValuesRef<*>?): Int = memScoped { CreateModuleDefinition(moduleType, moduleDefinition?.getPointer(this)) }
    fun GetModuleDefinition(moduleName: CPointer<*>?, moduleType: Int, moduleDefinition: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_26(ptr, moduleName, moduleType, moduleDefinition))
    fun GetModuleDefinition(moduleName: CValuesRef<*>?, moduleType: Int, moduleDefinition: CValuesRef<*>?): Int = memScoped { GetModuleDefinition(moduleName?.getPointer(this), moduleType, moduleDefinition?.getPointer(this)) }
    fun RunClassification(context: Int, reserved: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_27(ptr, context, reserved))
    fun RunClassification(context: Int, reserved: CValuesRef<*>?): Int = memScoped { RunClassification(context, reserved?.getPointer(this)) }
    fun WaitForClassificationCompletion(waitSeconds: Int, completed: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_28(ptr, waitSeconds, completed))
    fun WaitForClassificationCompletion(waitSeconds: Int, completed: CValuesRef<*>?): Int = memScoped { WaitForClassificationCompletion(waitSeconds, completed?.getPointer(this)) }
    fun CancelClassification(): Int = checkHresult(abiIFsrmClassificationManager_29(ptr))
    fun EnumFileProperties(filePath: CPointer<*>?, options: Int, fileProperties: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_30(ptr, filePath, options, fileProperties))
    fun EnumFileProperties(filePath: CValuesRef<*>?, options: Int, fileProperties: CValuesRef<*>?): Int = memScoped { EnumFileProperties(filePath?.getPointer(this), options, fileProperties?.getPointer(this)) }
    fun GetFileProperty(filePath: CPointer<*>?, propertyName: CPointer<*>?, options: Int, property: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_31(ptr, filePath, propertyName, options, property))
    fun GetFileProperty(filePath: CValuesRef<*>?, propertyName: CValuesRef<*>?, options: Int, property: CValuesRef<*>?): Int = memScoped { GetFileProperty(filePath?.getPointer(this), propertyName?.getPointer(this), options, property?.getPointer(this)) }
    fun SetFileProperty(filePath: CPointer<*>?, propertyName: CPointer<*>?, propertyValue: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_32(ptr, filePath, propertyName, propertyValue))
    fun SetFileProperty(filePath: CValuesRef<*>?, propertyName: CValuesRef<*>?, propertyValue: CValuesRef<*>?): Int = memScoped { SetFileProperty(filePath?.getPointer(this), propertyName?.getPointer(this), propertyValue?.getPointer(this)) }
    fun ClearFileProperty(filePath: CPointer<*>?, property: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationManager_33(ptr, filePath, property))
    fun ClearFileProperty(filePath: CValuesRef<*>?, property: CValuesRef<*>?): Int = memScoped { ClearFileProperty(filePath?.getPointer(this), property?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2dc89dau, 0xee91u, 0x48a0u, 0x85d8cc72a56f7d04uL)
    }
}

interface IFsrmClassificationManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ClassificationReportFormats(formats: COpaquePointer?): Int
    fun put_ClassificationReportFormats(formats: COpaquePointer?): Int
    fun get_Logging(logging: COpaquePointer?): Int
    fun put_Logging(logging: Int): Int
    fun get_ClassificationReportMailTo(mailTo: COpaquePointer?): Int
    fun put_ClassificationReportMailTo(mailTo: COpaquePointer?): Int
    fun get_ClassificationReportEnabled(reportEnabled: COpaquePointer?): Int
    fun put_ClassificationReportEnabled(reportEnabled: Short): Int
    fun get_ClassificationLastReportPathWithoutExtension(lastReportPath: COpaquePointer?): Int
    fun get_ClassificationLastError(lastError: COpaquePointer?): Int
    fun get_ClassificationRunningStatus(runningStatus: COpaquePointer?): Int
    fun EnumPropertyDefinitions(options: Int, propertyDefinitions: COpaquePointer?): Int
    fun CreatePropertyDefinition(propertyDefinition: COpaquePointer?): Int
    fun GetPropertyDefinition(propertyName: COpaquePointer?, propertyDefinition: COpaquePointer?): Int
    fun EnumRules(ruleType: Int, options: Int, Rules: COpaquePointer?): Int
    fun CreateRule(ruleType: Int, Rule: COpaquePointer?): Int
    fun GetRule(ruleName: COpaquePointer?, ruleType: Int, Rule: COpaquePointer?): Int
    fun EnumModuleDefinitions(moduleType: Int, options: Int, moduleDefinitions: COpaquePointer?): Int
    fun CreateModuleDefinition(moduleType: Int, moduleDefinition: COpaquePointer?): Int
    fun GetModuleDefinition(moduleName: COpaquePointer?, moduleType: Int, moduleDefinition: COpaquePointer?): Int
    fun RunClassification(context: Int, reserved: COpaquePointer?): Int
    fun WaitForClassificationCompletion(waitSeconds: Int, completed: COpaquePointer?): Int
    fun CancelClassification(): Int
    fun EnumFileProperties(filePath: COpaquePointer?, options: Int, fileProperties: COpaquePointer?): Int
    fun GetFileProperty(filePath: COpaquePointer?, propertyName: COpaquePointer?, options: Int, property: COpaquePointer?): Int
    fun SetFileProperty(filePath: COpaquePointer?, propertyName: COpaquePointer?, propertyValue: COpaquePointer?): Int
    fun ClearFileProperty(filePath: COpaquePointer?, property: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2dc89dau, 0xee91u, 0x48a0u, 0x85d8cc72a56f7d04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2dc89dau, 0xee91u, 0x48a0u, 0x85d8cc72a56f7d04uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_ClassificationReportFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).put_ClassificationReportFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_Logging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmClassificationManagerImpl).put_Logging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_ClassificationReportMailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).put_ClassificationReportMailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_ClassificationReportEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmClassificationManagerImpl).put_ClassificationReportEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_ClassificationLastReportPathWithoutExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_ClassificationLastError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).get_ClassificationRunningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).EnumPropertyDefinitions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).CreatePropertyDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetPropertyDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).EnumRules(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).CreateRule(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetRule(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).EnumModuleDefinitions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).CreateModuleDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetModuleDefinition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).RunClassification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).WaitForClassificationCompletion(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).CancelClassification() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).EnumFileProperties(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).GetFileProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).SetFileProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManagerImpl).ClearFileProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmClassificationManager2_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

open class IFsrmClassificationManager2(ptr: COpaquePointer) : IFsrmClassificationManager(ptr) {
    fun ClassifyFiles(filePaths: CPointer<*>?, propertyNames: CPointer<*>?, propertyValues: CPointer<*>?, options: Int): Int = checkHresult(abiIFsrmClassificationManager2_34(ptr, filePaths, propertyNames, propertyValues, options))
    fun ClassifyFiles(filePaths: CValuesRef<*>?, propertyNames: CValuesRef<*>?, propertyValues: CValuesRef<*>?, options: Int): Int = memScoped { ClassifyFiles(filePaths?.getPointer(this), propertyNames?.getPointer(this), propertyValues?.getPointer(this), options) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c1c9u, 0x127eu, 0x4765u, 0xba076a3147bca112uL)
    }
}

interface IFsrmClassificationManager2Impl : IFsrmClassificationManagerImpl {
    fun ClassifyFiles(filePaths: COpaquePointer?, propertyNames: COpaquePointer?, propertyValues: COpaquePointer?, options: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c1c9u, 0x127eu, 0x4765u, 0xba076a3147bca112uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c1c9u, 0x127eu, 0x4765u, 0xba076a3147bca112uL), guidOf(0xd2dc89dau, 0xee91u, 0x48a0u, 0x85d8cc72a56f7d04uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_ClassificationReportFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).put_ClassificationReportFormats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_Logging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmClassificationManager2Impl).put_Logging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_ClassificationReportMailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).put_ClassificationReportMailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_ClassificationReportEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmClassificationManager2Impl).put_ClassificationReportEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_ClassificationLastReportPathWithoutExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_ClassificationLastError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).get_ClassificationRunningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).EnumPropertyDefinitions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).CreatePropertyDefinition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetPropertyDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).EnumRules(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).CreateRule(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetRule(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).EnumModuleDefinitions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).CreateModuleDefinition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetModuleDefinition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).RunClassification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).WaitForClassificationCompletion(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).CancelClassification() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).EnumFileProperties(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).GetFileProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).SetFileProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationManager2Impl).ClearFileProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IFsrmClassificationManager2Impl).ClassifyFiles(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIFsrmClassificationRule_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationRule_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmClassificationRule_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationRule_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationRule_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassificationRule_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmClassificationRule(ptr: COpaquePointer) : IFsrmRule(ptr) {
    fun get_ExecutionOption(executionOption: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationRule_24(ptr, executionOption))
    fun get_ExecutionOption(executionOption: CValuesRef<*>?): Int = memScoped { get_ExecutionOption(executionOption?.getPointer(this)) }
    fun put_ExecutionOption(executionOption: Int): Int = checkHresult(abiIFsrmClassificationRule_25(ptr, executionOption))
    fun get_PropertyAffected(property: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationRule_26(ptr, property))
    fun get_PropertyAffected(property: CValuesRef<*>?): Int = memScoped { get_PropertyAffected(property?.getPointer(this)) }
    fun put_PropertyAffected(property: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationRule_27(ptr, property))
    fun put_PropertyAffected(property: CValuesRef<*>?): Int = memScoped { put_PropertyAffected(property?.getPointer(this)) }
    fun get_Value(value0: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationRule_28(ptr, value0))
    fun get_Value(value0: CValuesRef<*>?): Int = memScoped { get_Value(value0?.getPointer(this)) }
    fun put_Value(value0: CPointer<*>?): Int = checkHresult(abiIFsrmClassificationRule_29(ptr, value0))
    fun put_Value(value0: CValuesRef<*>?): Int = memScoped { put_Value(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafc052c2u, 0x5315u, 0x45abu, 0x841bc6db0e120148uL)
    }
}

interface IFsrmClassificationRuleImpl : IFsrmRuleImpl {
    fun get_ExecutionOption(executionOption: COpaquePointer?): Int
    fun put_ExecutionOption(executionOption: Int): Int
    fun get_PropertyAffected(property: COpaquePointer?): Int
    fun put_PropertyAffected(property: COpaquePointer?): Int
    fun get_Value(value0: COpaquePointer?): Int
    fun put_Value(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xafc052c2u, 0x5315u, 0x45abu, 0x841bc6db0e120148uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xafc052c2u, 0x5315u, 0x45abu, 0x841bc6db0e120148uL), guidOf(0xcb0df960u, 0x16f5u, 0x4495u, 0x90793f9360d831dfuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_RuleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_ModuleDefinitionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_ModuleDefinitionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_RuleFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_RuleFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_LastModified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_ExecutionOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_ExecutionOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_PropertyAffected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_PropertyAffected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassificationRuleImpl).put_Value(a0) } },
            ))
        }
    }
}

private fun abiIFsrmClassifierModuleDefinition_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassifierModuleDefinition_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassifierModuleDefinition_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassifierModuleDefinition_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassifierModuleDefinition_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassifierModuleDefinition_36(self: COpaquePointer?, a0: Short): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsrmClassifierModuleDefinition(ptr: COpaquePointer) : IFsrmPipelineModuleDefinition(ptr) {
    fun get_PropertiesAffected(propertiesAffected: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleDefinition_31(ptr, propertiesAffected))
    fun get_PropertiesAffected(propertiesAffected: CValuesRef<*>?): Int = memScoped { get_PropertiesAffected(propertiesAffected?.getPointer(this)) }
    fun put_PropertiesAffected(propertiesAffected: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleDefinition_32(ptr, propertiesAffected))
    fun put_PropertiesAffected(propertiesAffected: CValuesRef<*>?): Int = memScoped { put_PropertiesAffected(propertiesAffected?.getPointer(this)) }
    fun get_PropertiesUsed(propertiesUsed: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleDefinition_33(ptr, propertiesUsed))
    fun get_PropertiesUsed(propertiesUsed: CValuesRef<*>?): Int = memScoped { get_PropertiesUsed(propertiesUsed?.getPointer(this)) }
    fun put_PropertiesUsed(propertiesUsed: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleDefinition_34(ptr, propertiesUsed))
    fun put_PropertiesUsed(propertiesUsed: CValuesRef<*>?): Int = memScoped { put_PropertiesUsed(propertiesUsed?.getPointer(this)) }
    fun get_NeedsExplicitValue(needsExplicitValue: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleDefinition_35(ptr, needsExplicitValue))
    fun get_NeedsExplicitValue(needsExplicitValue: CValuesRef<*>?): Int = memScoped { get_NeedsExplicitValue(needsExplicitValue?.getPointer(this)) }
    fun put_NeedsExplicitValue(needsExplicitValue: Short): Int = checkHresult(abiIFsrmClassifierModuleDefinition_36(ptr, needsExplicitValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb36ea26u, 0x6318u, 0x4b8cu, 0x8592f72dd602e7a5uL)
    }
}

interface IFsrmClassifierModuleDefinitionImpl : IFsrmPipelineModuleDefinitionImpl {
    fun get_PropertiesAffected(propertiesAffected: COpaquePointer?): Int
    fun put_PropertiesAffected(propertiesAffected: COpaquePointer?): Int
    fun get_PropertiesUsed(propertiesUsed: COpaquePointer?): Int
    fun put_PropertiesUsed(propertiesUsed: COpaquePointer?): Int
    fun get_NeedsExplicitValue(needsExplicitValue: COpaquePointer?): Int
    fun put_NeedsExplicitValue(needsExplicitValue: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb36ea26u, 0x6318u, 0x4b8cu, 0x8592f72dd602e7a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb36ea26u, 0x6318u, 0x4b8cu, 0x8592f72dd602e7a5uL), guidOf(0x515c1277u, 0x2c81u, 0x440eu, 0x8fcf367921ed4f59uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_ModuleClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_ModuleClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_ModuleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_NeedsFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_NeedsFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_SupportedExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_SupportedExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_PropertiesAffected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_PropertiesAffected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_PropertiesUsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_PropertiesUsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).get_NeedsExplicitValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmClassifierModuleDefinitionImpl).put_NeedsExplicitValue(a0) } },
            ))
        }
    }
}

private fun abiIFsrmClassifierModuleImplementation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmClassifierModuleImplementation_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmClassifierModuleImplementation_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmClassifierModuleImplementation_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CValue<GUID>, a4: CValue<GUID>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), byValue(a3.getPointer(this), sizeOf<GUID>()), byValue(a4.getPointer(this), sizeOf<GUID>())) }

private fun abiIFsrmClassifierModuleImplementation_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<GUID>, a3: CValue<GUID>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<GUID>()), byValue(a3.getPointer(this), sizeOf<GUID>())) }

private fun abiIFsrmClassifierModuleImplementation_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmClassifierModuleImplementation(ptr: COpaquePointer) : IFsrmPipelineModuleImplementation(ptr) {
    fun get_LastModified(lastModified: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleImplementation_9(ptr, lastModified))
    fun get_LastModified(lastModified: CValuesRef<*>?): Int = memScoped { get_LastModified(lastModified?.getPointer(this)) }
    fun UseRulesAndDefinitions(rules: CPointer<*>?, propertyDefinitions: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleImplementation_10(ptr, rules, propertyDefinitions))
    fun UseRulesAndDefinitions(rules: CValuesRef<*>?, propertyDefinitions: CValuesRef<*>?): Int = memScoped { UseRulesAndDefinitions(rules?.getPointer(this), propertyDefinitions?.getPointer(this)) }
    fun OnBeginFile(propertyBag: CPointer<*>?, arrayRuleIds: CPointer<*>?): Int = checkHresult(abiIFsrmClassifierModuleImplementation_11(ptr, propertyBag, arrayRuleIds))
    fun OnBeginFile(propertyBag: CValuesRef<*>?, arrayRuleIds: CValuesRef<*>?): Int = memScoped { OnBeginFile(propertyBag?.getPointer(this), arrayRuleIds?.getPointer(this)) }
    fun DoesPropertyValueApply(property: CPointer<*>?, value0: CPointer<*>?, applyValue: CPointer<*>?, idRule: CValue<GUID>, idPropDef: CValue<GUID>): Int = checkHresult(abiIFsrmClassifierModuleImplementation_12(ptr, property, value0, applyValue, idRule, idPropDef))
    fun DoesPropertyValueApply(property: CValuesRef<*>?, value0: CValuesRef<*>?, applyValue: CValuesRef<*>?, idRule: CValue<GUID>, idPropDef: CValue<GUID>): Int = memScoped { DoesPropertyValueApply(property?.getPointer(this), value0?.getPointer(this), applyValue?.getPointer(this), idRule, idPropDef) }
    fun GetPropertyValueToApply(property: CPointer<*>?, value0: CPointer<*>?, idRule: CValue<GUID>, idPropDef: CValue<GUID>): Int = checkHresult(abiIFsrmClassifierModuleImplementation_13(ptr, property, value0, idRule, idPropDef))
    fun GetPropertyValueToApply(property: CValuesRef<*>?, value0: CValuesRef<*>?, idRule: CValue<GUID>, idPropDef: CValue<GUID>): Int = memScoped { GetPropertyValueToApply(property?.getPointer(this), value0?.getPointer(this), idRule, idPropDef) }
    fun OnEndFile(): Int = checkHresult(abiIFsrmClassifierModuleImplementation_14(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c968fc6u, 0x6edbu, 0x4051u, 0x9c1873b7291ae106uL)
    }
}

interface IFsrmClassifierModuleImplementationImpl : IFsrmPipelineModuleImplementationImpl {
    fun get_LastModified(lastModified: COpaquePointer?): Int
    fun UseRulesAndDefinitions(rules: COpaquePointer?, propertyDefinitions: COpaquePointer?): Int
    fun OnBeginFile(propertyBag: COpaquePointer?, arrayRuleIds: COpaquePointer?): Int
    fun OnEndFile(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c968fc6u, 0x6edbu, 0x4051u, 0x9c1873b7291ae106uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c968fc6u, 0x6edbu, 0x4051u, 0x9c1873b7291ae106uL), guidOf(0xb7907906u, 0x2b02u, 0x4cb5u, 0x84a9fdf54613d6cduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).OnLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).OnUnload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).get_LastModified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).UseRulesAndDefinitions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).OnBeginFile(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmClassifierModuleImplementationImpl).OnEndFile() } },
            ))
        }
    }
}

private fun abiIFsrmCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmCollection_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmCollection_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFsrmCollection_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmCollection_13(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IFsrmCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(unknown: CPointer<*>?): Int = checkHresult(abiIFsrmCollection_7(ptr, unknown))
    fun get__NewEnum(unknown: CValuesRef<*>?): Int = memScoped { get__NewEnum(unknown?.getPointer(this)) }
    fun get_Item(index: Int, item: CPointer<*>?): Int = checkHresult(abiIFsrmCollection_8(ptr, index, item))
    fun get_Item(index: Int, item: CValuesRef<*>?): Int = memScoped { get_Item(index, item?.getPointer(this)) }
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiIFsrmCollection_9(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun get_State(state: CPointer<*>?): Int = checkHresult(abiIFsrmCollection_10(ptr, state))
    fun get_State(state: CValuesRef<*>?): Int = memScoped { get_State(state?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIFsrmCollection_11(ptr))
    fun WaitForCompletion(waitSeconds: Int, completed: CPointer<*>?): Int = checkHresult(abiIFsrmCollection_12(ptr, waitSeconds, completed))
    fun WaitForCompletion(waitSeconds: Int, completed: CValuesRef<*>?): Int = memScoped { WaitForCompletion(waitSeconds, completed?.getPointer(this)) }
    fun GetById(id: CValue<GUID>, entry: CPointer<*>?): Int = checkHresult(abiIFsrmCollection_13(ptr, id, entry))
    fun GetById(id: CValue<GUID>, entry: CValuesRef<*>?): Int = memScoped { GetById(id, entry?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf76fbf3bu, 0x8dddu, 0x4b42u, 0xb05acb1c3ff1fee8uL)
    }
}

interface IFsrmCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(unknown: COpaquePointer?): Int
    fun get_Item(index: Int, item: COpaquePointer?): Int
    fun get_Count(count: COpaquePointer?): Int
    fun get_State(state: COpaquePointer?): Int
    fun Cancel(): Int
    fun WaitForCompletion(waitSeconds: Int, completed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf76fbf3bu, 0x8dddu, 0x4b42u, 0xb05acb1c3ff1fee8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf76fbf3bu, 0x8dddu, 0x4b42u, 0xb05acb1c3ff1fee8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmCollectionImpl).WaitForCompletion(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIFsrmCommittableCollection_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFsrmCommittableCollection(ptr: COpaquePointer) : IFsrmMutableCollection(ptr) {
    fun Commit(options: Int, results: CPointer<*>?): Int = checkHresult(abiIFsrmCommittableCollection_18(ptr, options, results))
    fun Commit(options: Int, results: CValuesRef<*>?): Int = memScoped { Commit(options, results?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96deb3b5u, 0x8b91u, 0x4a2au, 0x9d9380a35d8aa847uL)
    }
}

interface IFsrmCommittableCollectionImpl : IFsrmMutableCollectionImpl {
    fun Commit(options: Int, results: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96deb3b5u, 0x8b91u, 0x4a2au, 0x9d9380a35d8aa847uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96deb3b5u, 0x8b91u, 0x4a2au, 0x9d9380a35d8aa847uL), guidOf(0x1bb617b8u, 0x3886u, 0x49dcu, 0xaf82a6c90fa35ddauL), guidOf(0xf76fbf3bu, 0x8dddu, 0x4b42u, 0xb05acb1c3ff1fee8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).WaitForCompletion(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmCommittableCollectionImpl).Remove(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmCommittableCollectionImpl).Commit(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmDerivedObjectsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmDerivedObjectsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmDerivedObjectsResult(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DerivedObjects(derivedObjects: CPointer<*>?): Int = checkHresult(abiIFsrmDerivedObjectsResult_7(ptr, derivedObjects))
    fun get_DerivedObjects(derivedObjects: CValuesRef<*>?): Int = memScoped { get_DerivedObjects(derivedObjects?.getPointer(this)) }
    fun get_Results(results: CPointer<*>?): Int = checkHresult(abiIFsrmDerivedObjectsResult_8(ptr, results))
    fun get_Results(results: CValuesRef<*>?): Int = memScoped { get_Results(results?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39322a2du, 0x38eeu, 0x4d0du, 0x8095421a80849a82uL)
    }
}

interface IFsrmDerivedObjectsResultImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DerivedObjects(derivedObjects: COpaquePointer?): Int
    fun get_Results(results: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39322a2du, 0x38eeu, 0x4d0du, 0x8095421a80849a82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39322a2du, 0x38eeu, 0x4d0du, 0x8095421a80849a82uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmDerivedObjectsResultImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmDerivedObjectsResultImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmDerivedObjectsResultImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmDerivedObjectsResultImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmDerivedObjectsResultImpl).get_DerivedObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmDerivedObjectsResultImpl).get_Results(a0) } },
            ))
        }
    }
}

private fun abiIFsrmExportImport_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmExportImport_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIFsrmExportImport_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmExportImport_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIFsrmExportImport_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmExportImport_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IFsrmExportImport(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ExportFileGroups(filePath: CPointer<*>?, fileGroupNamesSafeArray: CPointer<*>?, remoteHost: CPointer<*>?): Int = checkHresult(abiIFsrmExportImport_7(ptr, filePath, fileGroupNamesSafeArray, remoteHost))
    fun ExportFileGroups(filePath: CValuesRef<*>?, fileGroupNamesSafeArray: CValuesRef<*>?, remoteHost: CValuesRef<*>?): Int = memScoped { ExportFileGroups(filePath?.getPointer(this), fileGroupNamesSafeArray?.getPointer(this), remoteHost?.getPointer(this)) }
    fun ImportFileGroups(filePath: CPointer<*>?, fileGroupNamesSafeArray: CPointer<*>?, remoteHost: CPointer<*>?, fileGroups: CPointer<*>?): Int = checkHresult(abiIFsrmExportImport_8(ptr, filePath, fileGroupNamesSafeArray, remoteHost, fileGroups))
    fun ImportFileGroups(filePath: CValuesRef<*>?, fileGroupNamesSafeArray: CValuesRef<*>?, remoteHost: CValuesRef<*>?, fileGroups: CValuesRef<*>?): Int = memScoped { ImportFileGroups(filePath?.getPointer(this), fileGroupNamesSafeArray?.getPointer(this), remoteHost?.getPointer(this), fileGroups?.getPointer(this)) }
    fun ExportFileScreenTemplates(filePath: CPointer<*>?, templateNamesSafeArray: CPointer<*>?, remoteHost: CPointer<*>?): Int = checkHresult(abiIFsrmExportImport_9(ptr, filePath, templateNamesSafeArray, remoteHost))
    fun ExportFileScreenTemplates(filePath: CValuesRef<*>?, templateNamesSafeArray: CValuesRef<*>?, remoteHost: CValuesRef<*>?): Int = memScoped { ExportFileScreenTemplates(filePath?.getPointer(this), templateNamesSafeArray?.getPointer(this), remoteHost?.getPointer(this)) }
    fun ImportFileScreenTemplates(filePath: CPointer<*>?, templateNamesSafeArray: CPointer<*>?, remoteHost: CPointer<*>?, templates: CPointer<*>?): Int = checkHresult(abiIFsrmExportImport_10(ptr, filePath, templateNamesSafeArray, remoteHost, templates))
    fun ImportFileScreenTemplates(filePath: CValuesRef<*>?, templateNamesSafeArray: CValuesRef<*>?, remoteHost: CValuesRef<*>?, templates: CValuesRef<*>?): Int = memScoped { ImportFileScreenTemplates(filePath?.getPointer(this), templateNamesSafeArray?.getPointer(this), remoteHost?.getPointer(this), templates?.getPointer(this)) }
    fun ExportQuotaTemplates(filePath: CPointer<*>?, templateNamesSafeArray: CPointer<*>?, remoteHost: CPointer<*>?): Int = checkHresult(abiIFsrmExportImport_11(ptr, filePath, templateNamesSafeArray, remoteHost))
    fun ExportQuotaTemplates(filePath: CValuesRef<*>?, templateNamesSafeArray: CValuesRef<*>?, remoteHost: CValuesRef<*>?): Int = memScoped { ExportQuotaTemplates(filePath?.getPointer(this), templateNamesSafeArray?.getPointer(this), remoteHost?.getPointer(this)) }
    fun ImportQuotaTemplates(filePath: CPointer<*>?, templateNamesSafeArray: CPointer<*>?, remoteHost: CPointer<*>?, templates: CPointer<*>?): Int = checkHresult(abiIFsrmExportImport_12(ptr, filePath, templateNamesSafeArray, remoteHost, templates))
    fun ImportQuotaTemplates(filePath: CValuesRef<*>?, templateNamesSafeArray: CValuesRef<*>?, remoteHost: CValuesRef<*>?, templates: CValuesRef<*>?): Int = memScoped { ImportQuotaTemplates(filePath?.getPointer(this), templateNamesSafeArray?.getPointer(this), remoteHost?.getPointer(this), templates?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefcb0ab1u, 0x16c4u, 0x4a79u, 0x812c725614c3306buL)
    }
}

interface IFsrmExportImportImpl : windows.win32.system.com.IDispatchImpl {
    fun ExportFileGroups(filePath: COpaquePointer?, fileGroupNamesSafeArray: COpaquePointer?, remoteHost: COpaquePointer?): Int
    fun ImportFileGroups(filePath: COpaquePointer?, fileGroupNamesSafeArray: COpaquePointer?, remoteHost: COpaquePointer?, fileGroups: COpaquePointer?): Int
    fun ExportFileScreenTemplates(filePath: COpaquePointer?, templateNamesSafeArray: COpaquePointer?, remoteHost: COpaquePointer?): Int
    fun ImportFileScreenTemplates(filePath: COpaquePointer?, templateNamesSafeArray: COpaquePointer?, remoteHost: COpaquePointer?, templates: COpaquePointer?): Int
    fun ExportQuotaTemplates(filePath: COpaquePointer?, templateNamesSafeArray: COpaquePointer?, remoteHost: COpaquePointer?): Int
    fun ImportQuotaTemplates(filePath: COpaquePointer?, templateNamesSafeArray: COpaquePointer?, remoteHost: COpaquePointer?, templates: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefcb0ab1u, 0x16c4u, 0x4a79u, 0x812c725614c3306buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xefcb0ab1u, 0x16c4u, 0x4a79u, 0x812c725614c3306buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).ExportFileGroups(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).ImportFileGroups(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).ExportFileScreenTemplates(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).ImportFileScreenTemplates(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).ExportQuotaTemplates(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFsrmExportImportImpl).ImportQuotaTemplates(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIFsrmFileCondition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileCondition_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmFileCondition(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(pVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileCondition_7(ptr, pVal))
    fun get_Type(pVal: CValuesRef<*>?): Int = memScoped { get_Type(pVal?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFsrmFileCondition_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70684ffcu, 0x691au, 0x4a1au, 0xb92297752e138cc1uL)
    }
}

interface IFsrmFileConditionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(pVal: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70684ffcu, 0x691au, 0x4a1au, 0xb92297752e138cc1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70684ffcu, 0x691au, 0x4a1au, 0xb92297752e138cc1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionImpl).Delete() } },
            ))
        }
    }
}

private fun abiIFsrmFileConditionProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileConditionProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileConditionProperty_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileConditionProperty_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileConditionProperty_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileConditionProperty_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileConditionProperty_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileConditionProperty_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileConditionProperty_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileConditionProperty_18(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IFsrmFileConditionProperty(ptr: COpaquePointer) : IFsrmFileCondition(ptr) {
    fun get_PropertyName(pVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileConditionProperty_9(ptr, pVal))
    fun get_PropertyName(pVal: CValuesRef<*>?): Int = memScoped { get_PropertyName(pVal?.getPointer(this)) }
    fun put_PropertyName(newVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileConditionProperty_10(ptr, newVal))
    fun put_PropertyName(newVal: CValuesRef<*>?): Int = memScoped { put_PropertyName(newVal?.getPointer(this)) }
    fun get_PropertyId(pVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileConditionProperty_11(ptr, pVal))
    fun get_PropertyId(pVal: CValuesRef<*>?): Int = memScoped { get_PropertyId(pVal?.getPointer(this)) }
    fun put_PropertyId(newVal: Int): Int = checkHresult(abiIFsrmFileConditionProperty_12(ptr, newVal))
    fun get_Operator(pVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileConditionProperty_13(ptr, pVal))
    fun get_Operator(pVal: CValuesRef<*>?): Int = memScoped { get_Operator(pVal?.getPointer(this)) }
    fun put_Operator(newVal: Int): Int = checkHresult(abiIFsrmFileConditionProperty_14(ptr, newVal))
    fun get_ValueType(pVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileConditionProperty_15(ptr, pVal))
    fun get_ValueType(pVal: CValuesRef<*>?): Int = memScoped { get_ValueType(pVal?.getPointer(this)) }
    fun put_ValueType(newVal: Int): Int = checkHresult(abiIFsrmFileConditionProperty_16(ptr, newVal))
    fun get_Value(pVal: CPointer<*>?): Int = checkHresult(abiIFsrmFileConditionProperty_17(ptr, pVal))
    fun get_Value(pVal: CValuesRef<*>?): Int = memScoped { get_Value(pVal?.getPointer(this)) }
    fun put_Value(newVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFsrmFileConditionProperty_18(ptr, newVal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81926775u, 0xb981u, 0x4479u, 0x988fda171d627360uL)
    }
}

interface IFsrmFileConditionPropertyImpl : IFsrmFileConditionImpl {
    fun get_PropertyName(pVal: COpaquePointer?): Int
    fun put_PropertyName(newVal: COpaquePointer?): Int
    fun get_PropertyId(pVal: COpaquePointer?): Int
    fun put_PropertyId(newVal: Int): Int
    fun get_Operator(pVal: COpaquePointer?): Int
    fun put_Operator(newVal: Int): Int
    fun get_ValueType(pVal: COpaquePointer?): Int
    fun put_ValueType(newVal: Int): Int
    fun get_Value(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81926775u, 0xb981u, 0x4479u, 0x988fda171d627360uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81926775u, 0xb981u, 0x4479u, 0x988fda171d627360uL), guidOf(0x70684ffcu, 0x691au, 0x4a1au, 0xb92297752e138cc1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).get_PropertyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).put_PropertyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).get_PropertyId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).put_PropertyId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).get_Operator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).put_Operator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).get_ValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).put_ValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileConditionPropertyImpl).get_Value(a0) } },
                null,
            ))
        }
    }
}

private fun abiIFsrmFileGroup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroup_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroup_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroup_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmFileGroup(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroup_12(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroup_13(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Members(members: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroup_14(ptr, members))
    fun get_Members(members: CValuesRef<*>?): Int = memScoped { get_Members(members?.getPointer(this)) }
    fun put_Members(members: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroup_15(ptr, members))
    fun put_Members(members: CValuesRef<*>?): Int = memScoped { put_Members(members?.getPointer(this)) }
    fun get_NonMembers(nonMembers: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroup_16(ptr, nonMembers))
    fun get_NonMembers(nonMembers: CValuesRef<*>?): Int = memScoped { get_NonMembers(nonMembers?.getPointer(this)) }
    fun put_NonMembers(nonMembers: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroup_17(ptr, nonMembers))
    fun put_NonMembers(nonMembers: CValuesRef<*>?): Int = memScoped { put_NonMembers(nonMembers?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dd04909u, 0xe34u, 0x4d55u, 0xafaa89e1f1a1bbb9uL)
    }
}

interface IFsrmFileGroupImpl : IFsrmObjectImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Members(members: COpaquePointer?): Int
    fun put_Members(members: COpaquePointer?): Int
    fun get_NonMembers(nonMembers: COpaquePointer?): Int
    fun put_NonMembers(nonMembers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dd04909u, 0xe34u, 0x4d55u, 0xafaa89e1f1a1bbb9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8dd04909u, 0xe34u, 0x4d55u, 0xafaa89e1f1a1bbb9uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).put_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).get_NonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImpl).put_NonMembers(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileGroupImported_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroupImported_19(self: COpaquePointer?, a0: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsrmFileGroupImported(ptr: COpaquePointer) : IFsrmFileGroup(ptr) {
    fun get_OverwriteOnCommit(overwrite: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroupImported_18(ptr, overwrite))
    fun get_OverwriteOnCommit(overwrite: CValuesRef<*>?): Int = memScoped { get_OverwriteOnCommit(overwrite?.getPointer(this)) }
    fun put_OverwriteOnCommit(overwrite: Short): Int = checkHresult(abiIFsrmFileGroupImported_19(ptr, overwrite))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad55f10bu, 0x5f11u, 0x4be7u, 0x94efd9ee2e470deduL)
    }
}

interface IFsrmFileGroupImportedImpl : IFsrmFileGroupImpl {
    fun get_OverwriteOnCommit(overwrite: COpaquePointer?): Int
    fun put_OverwriteOnCommit(overwrite: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad55f10bu, 0x5f11u, 0x4be7u, 0x94efd9ee2e470deduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad55f10bu, 0x5f11u, 0x4be7u, 0x94efd9ee2e470deduL), guidOf(0x8dd04909u, 0xe34u, 0x4d55u, 0xafaa89e1f1a1bbb9uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).put_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).get_NonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).put_NonMembers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupImportedImpl).get_OverwriteOnCommit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmFileGroupImportedImpl).put_OverwriteOnCommit(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileGroupManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileGroupManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileGroupManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmFileGroupManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileGroupManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IFsrmFileGroupManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateFileGroup(fileGroup: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroupManager_7(ptr, fileGroup))
    fun CreateFileGroup(fileGroup: CValuesRef<*>?): Int = memScoped { CreateFileGroup(fileGroup?.getPointer(this)) }
    fun GetFileGroup(name: CPointer<*>?, fileGroup: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroupManager_8(ptr, name, fileGroup))
    fun GetFileGroup(name: CValuesRef<*>?, fileGroup: CValuesRef<*>?): Int = memScoped { GetFileGroup(name?.getPointer(this), fileGroup?.getPointer(this)) }
    fun EnumFileGroups(options: Int, fileGroups: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroupManager_9(ptr, options, fileGroups))
    fun EnumFileGroups(options: Int, fileGroups: CValuesRef<*>?): Int = memScoped { EnumFileGroups(options, fileGroups?.getPointer(this)) }
    fun ExportFileGroups(fileGroupNamesArray: CPointer<*>?, serializedFileGroups: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroupManager_10(ptr, fileGroupNamesArray, serializedFileGroups))
    fun ExportFileGroups(fileGroupNamesArray: CValuesRef<*>?, serializedFileGroups: CValuesRef<*>?): Int = memScoped { ExportFileGroups(fileGroupNamesArray?.getPointer(this), serializedFileGroups?.getPointer(this)) }
    fun ImportFileGroups(serializedFileGroups: CPointer<*>?, fileGroupNamesArray: CPointer<*>?, fileGroups: CPointer<*>?): Int = checkHresult(abiIFsrmFileGroupManager_11(ptr, serializedFileGroups, fileGroupNamesArray, fileGroups))
    fun ImportFileGroups(serializedFileGroups: CValuesRef<*>?, fileGroupNamesArray: CValuesRef<*>?, fileGroups: CValuesRef<*>?): Int = memScoped { ImportFileGroups(serializedFileGroups?.getPointer(this), fileGroupNamesArray?.getPointer(this), fileGroups?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x426677d5u, 0x18cu, 0x485cu, 0x8a5120b86d00bdc4uL)
    }
}

interface IFsrmFileGroupManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateFileGroup(fileGroup: COpaquePointer?): Int
    fun GetFileGroup(name: COpaquePointer?, fileGroup: COpaquePointer?): Int
    fun EnumFileGroups(options: Int, fileGroups: COpaquePointer?): Int
    fun ExportFileGroups(fileGroupNamesArray: COpaquePointer?, serializedFileGroups: COpaquePointer?): Int
    fun ImportFileGroups(serializedFileGroups: COpaquePointer?, fileGroupNamesArray: COpaquePointer?, fileGroups: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x426677d5u, 0x18cu, 0x485cu, 0x8a5120b86d00bdc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x426677d5u, 0x18cu, 0x485cu, 0x8a5120b86d00bdc4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).CreateFileGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).GetFileGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).EnumFileGroups(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).ExportFileGroups(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileGroupManagerImpl).ImportFileGroups(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmFileManagementJob_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmFileManagementJob_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmFileManagementJob_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_40(self: COpaquePointer?, a0: Double): Int = method(self, 40).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJob_51(self: COpaquePointer?, a0: Int): Int = method(self, 51).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_52(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmFileManagementJob_53(self: COpaquePointer?): Int = method(self, 53).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFsrmFileManagementJob_54(self: COpaquePointer?, a0: Int): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_55(self: COpaquePointer?, a0: Int): Int = method(self, 55).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileManagementJob_56(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIFsrmFileManagementJob_57(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFsrmFileManagementJob_58(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmFileManagementJob_59(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileManagementJob_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmFileManagementJob(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_12(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_13(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_NamespaceRoots(namespaceRoots: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_14(ptr, namespaceRoots))
    fun get_NamespaceRoots(namespaceRoots: CValuesRef<*>?): Int = memScoped { get_NamespaceRoots(namespaceRoots?.getPointer(this)) }
    fun put_NamespaceRoots(namespaceRoots: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_15(ptr, namespaceRoots))
    fun put_NamespaceRoots(namespaceRoots: CValuesRef<*>?): Int = memScoped { put_NamespaceRoots(namespaceRoots?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_16(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiIFsrmFileManagementJob_17(ptr, enabled))
    fun get_OperationType(operationType: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_18(ptr, operationType))
    fun get_OperationType(operationType: CValuesRef<*>?): Int = memScoped { get_OperationType(operationType?.getPointer(this)) }
    fun put_OperationType(operationType: Int): Int = checkHresult(abiIFsrmFileManagementJob_19(ptr, operationType))
    fun get_ExpirationDirectory(expirationDirectory: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_20(ptr, expirationDirectory))
    fun get_ExpirationDirectory(expirationDirectory: CValuesRef<*>?): Int = memScoped { get_ExpirationDirectory(expirationDirectory?.getPointer(this)) }
    fun put_ExpirationDirectory(expirationDirectory: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_21(ptr, expirationDirectory))
    fun put_ExpirationDirectory(expirationDirectory: CValuesRef<*>?): Int = memScoped { put_ExpirationDirectory(expirationDirectory?.getPointer(this)) }
    fun get_CustomAction(action: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_22(ptr, action))
    fun get_CustomAction(action: CValuesRef<*>?): Int = memScoped { get_CustomAction(action?.getPointer(this)) }
    fun get_Notifications(notifications: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_23(ptr, notifications))
    fun get_Notifications(notifications: CValuesRef<*>?): Int = memScoped { get_Notifications(notifications?.getPointer(this)) }
    fun get_Logging(loggingFlags: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_24(ptr, loggingFlags))
    fun get_Logging(loggingFlags: CValuesRef<*>?): Int = memScoped { get_Logging(loggingFlags?.getPointer(this)) }
    fun put_Logging(loggingFlags: Int): Int = checkHresult(abiIFsrmFileManagementJob_25(ptr, loggingFlags))
    fun get_ReportEnabled(reportEnabled: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_26(ptr, reportEnabled))
    fun get_ReportEnabled(reportEnabled: CValuesRef<*>?): Int = memScoped { get_ReportEnabled(reportEnabled?.getPointer(this)) }
    fun put_ReportEnabled(reportEnabled: Short): Int = checkHresult(abiIFsrmFileManagementJob_27(ptr, reportEnabled))
    fun get_Formats(formats: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_28(ptr, formats))
    fun get_Formats(formats: CValuesRef<*>?): Int = memScoped { get_Formats(formats?.getPointer(this)) }
    fun put_Formats(formats: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_29(ptr, formats))
    fun put_Formats(formats: CValuesRef<*>?): Int = memScoped { put_Formats(formats?.getPointer(this)) }
    fun get_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_30(ptr, mailTo))
    fun get_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { get_MailTo(mailTo?.getPointer(this)) }
    fun put_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_31(ptr, mailTo))
    fun put_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { put_MailTo(mailTo?.getPointer(this)) }
    fun get_DaysSinceFileCreated(daysSinceCreation: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_32(ptr, daysSinceCreation))
    fun get_DaysSinceFileCreated(daysSinceCreation: CValuesRef<*>?): Int = memScoped { get_DaysSinceFileCreated(daysSinceCreation?.getPointer(this)) }
    fun put_DaysSinceFileCreated(daysSinceCreation: Int): Int = checkHresult(abiIFsrmFileManagementJob_33(ptr, daysSinceCreation))
    fun get_DaysSinceFileLastAccessed(daysSinceAccess: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_34(ptr, daysSinceAccess))
    fun get_DaysSinceFileLastAccessed(daysSinceAccess: CValuesRef<*>?): Int = memScoped { get_DaysSinceFileLastAccessed(daysSinceAccess?.getPointer(this)) }
    fun put_DaysSinceFileLastAccessed(daysSinceAccess: Int): Int = checkHresult(abiIFsrmFileManagementJob_35(ptr, daysSinceAccess))
    fun get_DaysSinceFileLastModified(daysSinceModify: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_36(ptr, daysSinceModify))
    fun get_DaysSinceFileLastModified(daysSinceModify: CValuesRef<*>?): Int = memScoped { get_DaysSinceFileLastModified(daysSinceModify?.getPointer(this)) }
    fun put_DaysSinceFileLastModified(daysSinceModify: Int): Int = checkHresult(abiIFsrmFileManagementJob_37(ptr, daysSinceModify))
    fun get_PropertyConditions(propertyConditions: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_38(ptr, propertyConditions))
    fun get_PropertyConditions(propertyConditions: CValuesRef<*>?): Int = memScoped { get_PropertyConditions(propertyConditions?.getPointer(this)) }
    fun get_FromDate(fromDate: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_39(ptr, fromDate))
    fun get_FromDate(fromDate: CValuesRef<*>?): Int = memScoped { get_FromDate(fromDate?.getPointer(this)) }
    fun put_FromDate(fromDate: Double): Int = checkHresult(abiIFsrmFileManagementJob_40(ptr, fromDate))
    fun get_Task(taskName: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_41(ptr, taskName))
    fun get_Task(taskName: CValuesRef<*>?): Int = memScoped { get_Task(taskName?.getPointer(this)) }
    fun put_Task(taskName: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_42(ptr, taskName))
    fun put_Task(taskName: CValuesRef<*>?): Int = memScoped { put_Task(taskName?.getPointer(this)) }
    fun get_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_43(ptr, parameters))
    fun get_Parameters(parameters: CValuesRef<*>?): Int = memScoped { get_Parameters(parameters?.getPointer(this)) }
    fun put_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_44(ptr, parameters))
    fun put_Parameters(parameters: CValuesRef<*>?): Int = memScoped { put_Parameters(parameters?.getPointer(this)) }
    fun get_RunningStatus(runningStatus: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_45(ptr, runningStatus))
    fun get_RunningStatus(runningStatus: CValuesRef<*>?): Int = memScoped { get_RunningStatus(runningStatus?.getPointer(this)) }
    fun get_LastError(lastError: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_46(ptr, lastError))
    fun get_LastError(lastError: CValuesRef<*>?): Int = memScoped { get_LastError(lastError?.getPointer(this)) }
    fun get_LastReportPathWithoutExtension(path: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_47(ptr, path))
    fun get_LastReportPathWithoutExtension(path: CValuesRef<*>?): Int = memScoped { get_LastReportPathWithoutExtension(path?.getPointer(this)) }
    fun get_LastRun(lastRun: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_48(ptr, lastRun))
    fun get_LastRun(lastRun: CValuesRef<*>?): Int = memScoped { get_LastRun(lastRun?.getPointer(this)) }
    fun get_FileNamePattern(fileNamePattern: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_49(ptr, fileNamePattern))
    fun get_FileNamePattern(fileNamePattern: CValuesRef<*>?): Int = memScoped { get_FileNamePattern(fileNamePattern?.getPointer(this)) }
    fun put_FileNamePattern(fileNamePattern: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_50(ptr, fileNamePattern))
    fun put_FileNamePattern(fileNamePattern: CValuesRef<*>?): Int = memScoped { put_FileNamePattern(fileNamePattern?.getPointer(this)) }
    fun Run(context: Int): Int = checkHresult(abiIFsrmFileManagementJob_51(ptr, context))
    fun WaitForCompletion(waitSeconds: Int, completed: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_52(ptr, waitSeconds, completed))
    fun WaitForCompletion(waitSeconds: Int, completed: CValuesRef<*>?): Int = memScoped { WaitForCompletion(waitSeconds, completed?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIFsrmFileManagementJob_53(ptr))
    fun AddNotification(days: Int): Int = checkHresult(abiIFsrmFileManagementJob_54(ptr, days))
    fun DeleteNotification(days: Int): Int = checkHresult(abiIFsrmFileManagementJob_55(ptr, days))
    fun ModifyNotification(days: Int, newDays: Int): Int = checkHresult(abiIFsrmFileManagementJob_56(ptr, days, newDays))
    fun CreateNotificationAction(days: Int, actionType: Int, action: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_57(ptr, days, actionType, action))
    fun CreateNotificationAction(days: Int, actionType: Int, action: CValuesRef<*>?): Int = memScoped { CreateNotificationAction(days, actionType, action?.getPointer(this)) }
    fun EnumNotificationActions(days: Int, actions: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_58(ptr, days, actions))
    fun EnumNotificationActions(days: Int, actions: CValuesRef<*>?): Int = memScoped { EnumNotificationActions(days, actions?.getPointer(this)) }
    fun CreatePropertyCondition(name: CPointer<*>?, propertyCondition: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_59(ptr, name, propertyCondition))
    fun CreatePropertyCondition(name: CValuesRef<*>?, propertyCondition: CValuesRef<*>?): Int = memScoped { CreatePropertyCondition(name?.getPointer(this), propertyCondition?.getPointer(this)) }
    fun CreateCustomAction(customAction: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJob_60(ptr, customAction))
    fun CreateCustomAction(customAction: CValuesRef<*>?): Int = memScoped { CreateCustomAction(customAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x770687eu, 0x9f36u, 0x4d6fu, 0x8778599d188461c9uL)
    }
}

interface IFsrmFileManagementJobImpl : IFsrmObjectImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_NamespaceRoots(namespaceRoots: COpaquePointer?): Int
    fun put_NamespaceRoots(namespaceRoots: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_OperationType(operationType: COpaquePointer?): Int
    fun put_OperationType(operationType: Int): Int
    fun get_ExpirationDirectory(expirationDirectory: COpaquePointer?): Int
    fun put_ExpirationDirectory(expirationDirectory: COpaquePointer?): Int
    fun get_CustomAction(action: COpaquePointer?): Int
    fun get_Notifications(notifications: COpaquePointer?): Int
    fun get_Logging(loggingFlags: COpaquePointer?): Int
    fun put_Logging(loggingFlags: Int): Int
    fun get_ReportEnabled(reportEnabled: COpaquePointer?): Int
    fun put_ReportEnabled(reportEnabled: Short): Int
    fun get_Formats(formats: COpaquePointer?): Int
    fun put_Formats(formats: COpaquePointer?): Int
    fun get_MailTo(mailTo: COpaquePointer?): Int
    fun put_MailTo(mailTo: COpaquePointer?): Int
    fun get_DaysSinceFileCreated(daysSinceCreation: COpaquePointer?): Int
    fun put_DaysSinceFileCreated(daysSinceCreation: Int): Int
    fun get_DaysSinceFileLastAccessed(daysSinceAccess: COpaquePointer?): Int
    fun put_DaysSinceFileLastAccessed(daysSinceAccess: Int): Int
    fun get_DaysSinceFileLastModified(daysSinceModify: COpaquePointer?): Int
    fun put_DaysSinceFileLastModified(daysSinceModify: Int): Int
    fun get_PropertyConditions(propertyConditions: COpaquePointer?): Int
    fun get_FromDate(fromDate: COpaquePointer?): Int
    fun put_FromDate(fromDate: Double): Int
    fun get_Task(taskName: COpaquePointer?): Int
    fun put_Task(taskName: COpaquePointer?): Int
    fun get_Parameters(parameters: COpaquePointer?): Int
    fun put_Parameters(parameters: COpaquePointer?): Int
    fun get_RunningStatus(runningStatus: COpaquePointer?): Int
    fun get_LastError(lastError: COpaquePointer?): Int
    fun get_LastReportPathWithoutExtension(path: COpaquePointer?): Int
    fun get_LastRun(lastRun: COpaquePointer?): Int
    fun get_FileNamePattern(fileNamePattern: COpaquePointer?): Int
    fun put_FileNamePattern(fileNamePattern: COpaquePointer?): Int
    fun Run(context: Int): Int
    fun WaitForCompletion(waitSeconds: Int, completed: COpaquePointer?): Int
    fun Cancel(): Int
    fun AddNotification(days: Int): Int
    fun DeleteNotification(days: Int): Int
    fun ModifyNotification(days: Int, newDays: Int): Int
    fun CreateNotificationAction(days: Int, actionType: Int, action: COpaquePointer?): Int
    fun EnumNotificationActions(days: Int, actions: COpaquePointer?): Int
    fun CreatePropertyCondition(name: COpaquePointer?, propertyCondition: COpaquePointer?): Int
    fun CreateCustomAction(customAction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x770687eu, 0x9f36u, 0x4d6fu, 0x8778599d188461c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x770687eu, 0x9f36u, 0x4d6fu, 0x8778599d188461c9uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_OperationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_OperationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_ExpirationDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_ExpirationDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_CustomAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Notifications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Logging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Logging(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_ReportEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_ReportEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Formats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Formats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_DaysSinceFileCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_DaysSinceFileCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_DaysSinceFileLastAccessed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_DaysSinceFileLastAccessed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_DaysSinceFileLastModified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_DaysSinceFileLastModified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_PropertyConditions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_FromDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_FromDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_RunningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_LastError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_LastReportPathWithoutExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_LastRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).get_FileNamePattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).put_FileNamePattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).Run(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).WaitForCompletion(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).AddNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).DeleteNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmFileManagementJobImpl).ModifyNotification(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).CreateNotificationAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).EnumNotificationActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).CreatePropertyCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobImpl).CreateCustomAction(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileManagementJobManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJobManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJobManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmFileManagementJobManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileManagementJobManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFsrmFileManagementJobManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ActionVariables(variables: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJobManager_7(ptr, variables))
    fun get_ActionVariables(variables: CValuesRef<*>?): Int = memScoped { get_ActionVariables(variables?.getPointer(this)) }
    fun get_ActionVariableDescriptions(descriptions: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJobManager_8(ptr, descriptions))
    fun get_ActionVariableDescriptions(descriptions: CValuesRef<*>?): Int = memScoped { get_ActionVariableDescriptions(descriptions?.getPointer(this)) }
    fun EnumFileManagementJobs(options: Int, fileManagementJobs: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJobManager_9(ptr, options, fileManagementJobs))
    fun EnumFileManagementJobs(options: Int, fileManagementJobs: CValuesRef<*>?): Int = memScoped { EnumFileManagementJobs(options, fileManagementJobs?.getPointer(this)) }
    fun CreateFileManagementJob(fileManagementJob: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJobManager_10(ptr, fileManagementJob))
    fun CreateFileManagementJob(fileManagementJob: CValuesRef<*>?): Int = memScoped { CreateFileManagementJob(fileManagementJob?.getPointer(this)) }
    fun GetFileManagementJob(name: CPointer<*>?, fileManagementJob: CPointer<*>?): Int = checkHresult(abiIFsrmFileManagementJobManager_11(ptr, name, fileManagementJob))
    fun GetFileManagementJob(name: CValuesRef<*>?, fileManagementJob: CValuesRef<*>?): Int = memScoped { GetFileManagementJob(name?.getPointer(this), fileManagementJob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee321ecbu, 0xd95eu, 0x48e9u, 0x907cc7685a013235uL)
    }
}

interface IFsrmFileManagementJobManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ActionVariables(variables: COpaquePointer?): Int
    fun get_ActionVariableDescriptions(descriptions: COpaquePointer?): Int
    fun EnumFileManagementJobs(options: Int, fileManagementJobs: COpaquePointer?): Int
    fun CreateFileManagementJob(fileManagementJob: COpaquePointer?): Int
    fun GetFileManagementJob(name: COpaquePointer?, fileManagementJob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee321ecbu, 0xd95eu, 0x48e9u, 0x907cc7685a013235uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee321ecbu, 0xd95eu, 0x48e9u, 0x907cc7685a013235uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).get_ActionVariables(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).get_ActionVariableDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).EnumFileManagementJobs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).CreateFileManagementJob(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileManagementJobManagerImpl).GetFileManagementJob(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreen_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreen_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreen_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreen_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreen_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreen_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmFileScreen(ptr: COpaquePointer) : IFsrmFileScreenBase(ptr) {
    fun get_Path(path: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreen_18(ptr, path))
    fun get_Path(path: CValuesRef<*>?): Int = memScoped { get_Path(path?.getPointer(this)) }
    fun get_SourceTemplateName(fileScreenTemplateName: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreen_19(ptr, fileScreenTemplateName))
    fun get_SourceTemplateName(fileScreenTemplateName: CValuesRef<*>?): Int = memScoped { get_SourceTemplateName(fileScreenTemplateName?.getPointer(this)) }
    fun get_MatchesSourceTemplate(matches: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreen_20(ptr, matches))
    fun get_MatchesSourceTemplate(matches: CValuesRef<*>?): Int = memScoped { get_MatchesSourceTemplate(matches?.getPointer(this)) }
    fun get_UserSid(userSid: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreen_21(ptr, userSid))
    fun get_UserSid(userSid: CValuesRef<*>?): Int = memScoped { get_UserSid(userSid?.getPointer(this)) }
    fun get_UserAccount(userAccount: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreen_22(ptr, userAccount))
    fun get_UserAccount(userAccount: CValuesRef<*>?): Int = memScoped { get_UserAccount(userAccount?.getPointer(this)) }
    fun ApplyTemplate(fileScreenTemplateName: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreen_23(ptr, fileScreenTemplateName))
    fun ApplyTemplate(fileScreenTemplateName: CValuesRef<*>?): Int = memScoped { ApplyTemplate(fileScreenTemplateName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f6325d3u, 0xce88u, 0x4733u, 0x84c12d6aefc5ea07uL)
    }
}

interface IFsrmFileScreenImpl : IFsrmFileScreenBaseImpl {
    fun get_Path(path: COpaquePointer?): Int
    fun get_SourceTemplateName(fileScreenTemplateName: COpaquePointer?): Int
    fun get_MatchesSourceTemplate(matches: COpaquePointer?): Int
    fun get_UserSid(userSid: COpaquePointer?): Int
    fun get_UserAccount(userAccount: COpaquePointer?): Int
    fun ApplyTemplate(fileScreenTemplateName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f6325d3u, 0xce88u, 0x4733u, 0x84c12d6aefc5ea07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f6325d3u, 0xce88u, 0x4733u, 0x84c12d6aefc5ea07uL), guidOf(0xf3637e80u, 0x5b22u, 0x4a2bu, 0xa637bbb642b41cfcuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).put_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileScreenImpl).put_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).CreateAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).EnumActions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_SourceTemplateName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_MatchesSourceTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_UserSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenImpl).ApplyTemplate(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreenBase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenBase_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenBase_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenBase_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmFileScreenBase_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmFileScreenBase_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmFileScreenBase(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_BlockedFileGroups(blockList: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenBase_12(ptr, blockList))
    fun get_BlockedFileGroups(blockList: CValuesRef<*>?): Int = memScoped { get_BlockedFileGroups(blockList?.getPointer(this)) }
    fun put_BlockedFileGroups(blockList: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenBase_13(ptr, blockList))
    fun put_BlockedFileGroups(blockList: CValuesRef<*>?): Int = memScoped { put_BlockedFileGroups(blockList?.getPointer(this)) }
    fun get_FileScreenFlags(fileScreenFlags: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenBase_14(ptr, fileScreenFlags))
    fun get_FileScreenFlags(fileScreenFlags: CValuesRef<*>?): Int = memScoped { get_FileScreenFlags(fileScreenFlags?.getPointer(this)) }
    fun put_FileScreenFlags(fileScreenFlags: Int): Int = checkHresult(abiIFsrmFileScreenBase_15(ptr, fileScreenFlags))
    fun CreateAction(actionType: Int, action: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenBase_16(ptr, actionType, action))
    fun CreateAction(actionType: Int, action: CValuesRef<*>?): Int = memScoped { CreateAction(actionType, action?.getPointer(this)) }
    fun EnumActions(actions: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenBase_17(ptr, actions))
    fun EnumActions(actions: CValuesRef<*>?): Int = memScoped { EnumActions(actions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3637e80u, 0x5b22u, 0x4a2bu, 0xa637bbb642b41cfcuL)
    }
}

interface IFsrmFileScreenBaseImpl : IFsrmObjectImpl {
    fun get_BlockedFileGroups(blockList: COpaquePointer?): Int
    fun put_BlockedFileGroups(blockList: COpaquePointer?): Int
    fun get_FileScreenFlags(fileScreenFlags: COpaquePointer?): Int
    fun put_FileScreenFlags(fileScreenFlags: Int): Int
    fun CreateAction(actionType: Int, action: COpaquePointer?): Int
    fun EnumActions(actions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3637e80u, 0x5b22u, 0x4a2bu, 0xa637bbb642b41cfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf3637e80u, 0x5b22u, 0x4a2bu, 0xa637bbb642b41cfcuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).get_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).put_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).get_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileScreenBaseImpl).put_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).CreateAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenBaseImpl).EnumActions(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreenException_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenException_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenException_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmFileScreenException(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_Path(path: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenException_12(ptr, path))
    fun get_Path(path: CValuesRef<*>?): Int = memScoped { get_Path(path?.getPointer(this)) }
    fun get_AllowedFileGroups(allowList: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenException_13(ptr, allowList))
    fun get_AllowedFileGroups(allowList: CValuesRef<*>?): Int = memScoped { get_AllowedFileGroups(allowList?.getPointer(this)) }
    fun put_AllowedFileGroups(allowList: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenException_14(ptr, allowList))
    fun put_AllowedFileGroups(allowList: CValuesRef<*>?): Int = memScoped { put_AllowedFileGroups(allowList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbee7ce02u, 0xdf77u, 0x4515u, 0x938978f01c5afc1auL)
    }
}

interface IFsrmFileScreenExceptionImpl : IFsrmObjectImpl {
    fun get_Path(path: COpaquePointer?): Int
    fun get_AllowedFileGroups(allowList: COpaquePointer?): Int
    fun put_AllowedFileGroups(allowList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbee7ce02u, 0xdf77u, 0x4515u, 0x938978f01c5afc1auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbee7ce02u, 0xdf77u, 0x4515u, 0x938978f01c5afc1auL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).get_AllowedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenExceptionImpl).put_AllowedFileGroups(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreenManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileScreenManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileScreenManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmFileScreenManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileScreenManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileScreenManager_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmFileScreenManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmFileScreenManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ActionVariables(variables: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_7(ptr, variables))
    fun get_ActionVariables(variables: CValuesRef<*>?): Int = memScoped { get_ActionVariables(variables?.getPointer(this)) }
    fun get_ActionVariableDescriptions(descriptions: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_8(ptr, descriptions))
    fun get_ActionVariableDescriptions(descriptions: CValuesRef<*>?): Int = memScoped { get_ActionVariableDescriptions(descriptions?.getPointer(this)) }
    fun CreateFileScreen(path: CPointer<*>?, fileScreen: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_9(ptr, path, fileScreen))
    fun CreateFileScreen(path: CValuesRef<*>?, fileScreen: CValuesRef<*>?): Int = memScoped { CreateFileScreen(path?.getPointer(this), fileScreen?.getPointer(this)) }
    fun GetFileScreen(path: CPointer<*>?, fileScreen: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_10(ptr, path, fileScreen))
    fun GetFileScreen(path: CValuesRef<*>?, fileScreen: CValuesRef<*>?): Int = memScoped { GetFileScreen(path?.getPointer(this), fileScreen?.getPointer(this)) }
    fun EnumFileScreens(path: CPointer<*>?, options: Int, fileScreens: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_11(ptr, path, options, fileScreens))
    fun EnumFileScreens(path: CValuesRef<*>?, options: Int, fileScreens: CValuesRef<*>?): Int = memScoped { EnumFileScreens(path?.getPointer(this), options, fileScreens?.getPointer(this)) }
    fun CreateFileScreenException(path: CPointer<*>?, fileScreenException: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_12(ptr, path, fileScreenException))
    fun CreateFileScreenException(path: CValuesRef<*>?, fileScreenException: CValuesRef<*>?): Int = memScoped { CreateFileScreenException(path?.getPointer(this), fileScreenException?.getPointer(this)) }
    fun GetFileScreenException(path: CPointer<*>?, fileScreenException: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_13(ptr, path, fileScreenException))
    fun GetFileScreenException(path: CValuesRef<*>?, fileScreenException: CValuesRef<*>?): Int = memScoped { GetFileScreenException(path?.getPointer(this), fileScreenException?.getPointer(this)) }
    fun EnumFileScreenExceptions(path: CPointer<*>?, options: Int, fileScreenExceptions: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_14(ptr, path, options, fileScreenExceptions))
    fun EnumFileScreenExceptions(path: CValuesRef<*>?, options: Int, fileScreenExceptions: CValuesRef<*>?): Int = memScoped { EnumFileScreenExceptions(path?.getPointer(this), options, fileScreenExceptions?.getPointer(this)) }
    fun CreateFileScreenCollection(collection: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenManager_15(ptr, collection))
    fun CreateFileScreenCollection(collection: CValuesRef<*>?): Int = memScoped { CreateFileScreenCollection(collection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff4fa04eu, 0x5a94u, 0x4bdau, 0xa3a0d5b4d3c52ebauL)
    }
}

interface IFsrmFileScreenManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ActionVariables(variables: COpaquePointer?): Int
    fun get_ActionVariableDescriptions(descriptions: COpaquePointer?): Int
    fun CreateFileScreen(path: COpaquePointer?, fileScreen: COpaquePointer?): Int
    fun GetFileScreen(path: COpaquePointer?, fileScreen: COpaquePointer?): Int
    fun EnumFileScreens(path: COpaquePointer?, options: Int, fileScreens: COpaquePointer?): Int
    fun CreateFileScreenException(path: COpaquePointer?, fileScreenException: COpaquePointer?): Int
    fun GetFileScreenException(path: COpaquePointer?, fileScreenException: COpaquePointer?): Int
    fun EnumFileScreenExceptions(path: COpaquePointer?, options: Int, fileScreenExceptions: COpaquePointer?): Int
    fun CreateFileScreenCollection(collection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff4fa04eu, 0x5a94u, 0x4bdau, 0xa3a0d5b4d3c52ebauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xff4fa04eu, 0x5a94u, 0x4bdau, 0xa3a0d5b4d3c52ebauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).get_ActionVariables(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).get_ActionVariableDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).CreateFileScreen(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).GetFileScreen(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).EnumFileScreens(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).CreateFileScreenException(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).GetFileScreenException(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).EnumFileScreenExceptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenManagerImpl).CreateFileScreenCollection(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreenTemplate_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenTemplate_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenTemplate_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenTemplate_21(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IFsrmFileScreenTemplate(ptr: COpaquePointer) : IFsrmFileScreenBase(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplate_18(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplate_19(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun CopyTemplate(fileScreenTemplateName: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplate_20(ptr, fileScreenTemplateName))
    fun CopyTemplate(fileScreenTemplateName: CValuesRef<*>?): Int = memScoped { CopyTemplate(fileScreenTemplateName?.getPointer(this)) }
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplate_21(ptr, commitOptions, applyOptions, derivedObjectsResult))
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: CValuesRef<*>?): Int = memScoped { CommitAndUpdateDerived(commitOptions, applyOptions, derivedObjectsResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x205bebf8u, 0xdd93u, 0x452au, 0x95a632b566b35828uL)
    }
}

interface IFsrmFileScreenTemplateImpl : IFsrmFileScreenBaseImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun CopyTemplate(fileScreenTemplateName: COpaquePointer?): Int
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x205bebf8u, 0xdd93u, 0x452au, 0x95a632b566b35828uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x205bebf8u, 0xdd93u, 0x452au, 0x95a632b566b35828uL), guidOf(0xf3637e80u, 0x5b22u, 0x4a2bu, 0xa637bbb642b41cfcuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).get_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).put_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).get_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).put_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).CreateAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).EnumActions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).CopyTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImpl).CommitAndUpdateDerived(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreenTemplateImported_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenTemplateImported_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsrmFileScreenTemplateImported(ptr: COpaquePointer) : IFsrmFileScreenTemplate(ptr) {
    fun get_OverwriteOnCommit(overwrite: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplateImported_22(ptr, overwrite))
    fun get_OverwriteOnCommit(overwrite: CValuesRef<*>?): Int = memScoped { get_OverwriteOnCommit(overwrite?.getPointer(this)) }
    fun put_OverwriteOnCommit(overwrite: Short): Int = checkHresult(abiIFsrmFileScreenTemplateImported_23(ptr, overwrite))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1010359u, 0x3e5du, 0x4ecdu, 0x9fe4ef48622fdf30uL)
    }
}

interface IFsrmFileScreenTemplateImportedImpl : IFsrmFileScreenTemplateImpl {
    fun get_OverwriteOnCommit(overwrite: COpaquePointer?): Int
    fun put_OverwriteOnCommit(overwrite: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1010359u, 0x3e5du, 0x4ecdu, 0x9fe4ef48622fdf30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1010359u, 0x3e5du, 0x4ecdu, 0x9fe4ef48622fdf30uL), guidOf(0x205bebf8u, 0xdd93u, 0x452au, 0x95a632b566b35828uL), guidOf(0xf3637e80u, 0x5b22u, 0x4a2bu, 0xa637bbb642b41cfcuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).get_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).put_BlockedFileGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).get_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).put_FileScreenFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).CreateAction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).EnumActions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).CopyTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).CommitAndUpdateDerived(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).get_OverwriteOnCommit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmFileScreenTemplateImportedImpl).put_OverwriteOnCommit(a0) } },
            ))
        }
    }
}

private fun abiIFsrmFileScreenTemplateManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmFileScreenTemplateManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileScreenTemplateManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmFileScreenTemplateManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmFileScreenTemplateManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IFsrmFileScreenTemplateManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateTemplate(fileScreenTemplate: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplateManager_7(ptr, fileScreenTemplate))
    fun CreateTemplate(fileScreenTemplate: CValuesRef<*>?): Int = memScoped { CreateTemplate(fileScreenTemplate?.getPointer(this)) }
    fun GetTemplate(name: CPointer<*>?, fileScreenTemplate: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplateManager_8(ptr, name, fileScreenTemplate))
    fun GetTemplate(name: CValuesRef<*>?, fileScreenTemplate: CValuesRef<*>?): Int = memScoped { GetTemplate(name?.getPointer(this), fileScreenTemplate?.getPointer(this)) }
    fun EnumTemplates(options: Int, fileScreenTemplates: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplateManager_9(ptr, options, fileScreenTemplates))
    fun EnumTemplates(options: Int, fileScreenTemplates: CValuesRef<*>?): Int = memScoped { EnumTemplates(options, fileScreenTemplates?.getPointer(this)) }
    fun ExportTemplates(fileScreenTemplateNamesArray: CPointer<*>?, serializedFileScreenTemplates: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplateManager_10(ptr, fileScreenTemplateNamesArray, serializedFileScreenTemplates))
    fun ExportTemplates(fileScreenTemplateNamesArray: CValuesRef<*>?, serializedFileScreenTemplates: CValuesRef<*>?): Int = memScoped { ExportTemplates(fileScreenTemplateNamesArray?.getPointer(this), serializedFileScreenTemplates?.getPointer(this)) }
    fun ImportTemplates(serializedFileScreenTemplates: CPointer<*>?, fileScreenTemplateNamesArray: CPointer<*>?, fileScreenTemplates: CPointer<*>?): Int = checkHresult(abiIFsrmFileScreenTemplateManager_11(ptr, serializedFileScreenTemplates, fileScreenTemplateNamesArray, fileScreenTemplates))
    fun ImportTemplates(serializedFileScreenTemplates: CValuesRef<*>?, fileScreenTemplateNamesArray: CValuesRef<*>?, fileScreenTemplates: CValuesRef<*>?): Int = memScoped { ImportTemplates(serializedFileScreenTemplates?.getPointer(this), fileScreenTemplateNamesArray?.getPointer(this), fileScreenTemplates?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfe36cbau, 0x1949u, 0x4e74u, 0xa14ff1d580ceaf13uL)
    }
}

interface IFsrmFileScreenTemplateManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateTemplate(fileScreenTemplate: COpaquePointer?): Int
    fun GetTemplate(name: COpaquePointer?, fileScreenTemplate: COpaquePointer?): Int
    fun EnumTemplates(options: Int, fileScreenTemplates: COpaquePointer?): Int
    fun ExportTemplates(fileScreenTemplateNamesArray: COpaquePointer?, serializedFileScreenTemplates: COpaquePointer?): Int
    fun ImportTemplates(serializedFileScreenTemplates: COpaquePointer?, fileScreenTemplateNamesArray: COpaquePointer?, fileScreenTemplates: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfe36cbau, 0x1949u, 0x4e74u, 0xa14ff1d580ceaf13uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcfe36cbau, 0x1949u, 0x4e74u, 0xa14ff1d580ceaf13uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).CreateTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).GetTemplate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).EnumTemplates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).ExportTemplates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmFileScreenTemplateManagerImpl).ImportTemplates(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmMutableCollection_14(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFsrmMutableCollection_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmMutableCollection_16(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIFsrmMutableCollection_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmMutableCollection(ptr: COpaquePointer) : IFsrmCollection(ptr) {
    fun Add(item: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFsrmMutableCollection_14(ptr, item))
    fun Remove(index: Int): Int = checkHresult(abiIFsrmMutableCollection_15(ptr, index))
    fun RemoveById(id: CValue<GUID>): Int = checkHresult(abiIFsrmMutableCollection_16(ptr, id))
    fun Clone(collection: CPointer<*>?): Int = checkHresult(abiIFsrmMutableCollection_17(ptr, collection))
    fun Clone(collection: CValuesRef<*>?): Int = memScoped { Clone(collection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb617b8u, 0x3886u, 0x49dcu, 0xaf82a6c90fa35ddauL)
    }
}

interface IFsrmMutableCollectionImpl : IFsrmCollectionImpl {
    fun Remove(index: Int): Int
    fun Clone(collection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bb617b8u, 0x3886u, 0x49dcu, 0xaf82a6c90fa35ddauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1bb617b8u, 0x3886u, 0x49dcu, 0xaf82a6c90fa35ddauL), guidOf(0xf76fbf3bu, 0x8dddu, 0x4b42u, 0xb05acb1c3ff1fee8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).get_Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).WaitForCompletion(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmMutableCollectionImpl).Remove(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmMutableCollectionImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIFsrmObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmObject_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmObject_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmObject_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFsrmObject_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmObject(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(id: CPointer<*>?): Int = checkHresult(abiIFsrmObject_7(ptr, id))
    fun get_Id(id: CValuesRef<*>?): Int = memScoped { get_Id(id?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIFsrmObject_8(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun put_Description(description: CPointer<*>?): Int = checkHresult(abiIFsrmObject_9(ptr, description))
    fun put_Description(description: CValuesRef<*>?): Int = memScoped { put_Description(description?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFsrmObject_10(ptr))
    fun Commit(): Int = checkHresult(abiIFsrmObject_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL)
    }
}

interface IFsrmObjectImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(id: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int
    fun put_Description(description: COpaquePointer?): Int
    fun Delete(): Int
    fun Commit(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmObjectImpl).Commit() } },
            ))
        }
    }
}

private fun abiIFsrmPathMapper_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFsrmPathMapper(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetSharePathsForLocalPath(localPath: CPointer<*>?, sharePaths: CPointer<*>?): Int = checkHresult(abiIFsrmPathMapper_7(ptr, localPath, sharePaths))
    fun GetSharePathsForLocalPath(localPath: CValuesRef<*>?, sharePaths: CValuesRef<*>?): Int = memScoped { GetSharePathsForLocalPath(localPath?.getPointer(this), sharePaths?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f4dbfffu, 0x6920u, 0x4821u, 0xa6c3b7e94c1fd60cuL)
    }
}

interface IFsrmPathMapperImpl : windows.win32.system.com.IDispatchImpl {
    fun GetSharePathsForLocalPath(localPath: COpaquePointer?, sharePaths: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f4dbfffu, 0x6920u, 0x4821u, 0xa6c3b7e94c1fd60cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f4dbfffu, 0x6920u, 0x4821u, 0xa6c3b7e94c1fd60cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPathMapperImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPathMapperImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPathMapperImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPathMapperImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPathMapperImpl).GetSharePathsForLocalPath(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmPipelineModuleConnector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleConnector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleConnector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleConnector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleConnector_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFsrmPipelineModuleConnector(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ModuleImplementation(pipelineModuleImplementation: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleConnector_7(ptr, pipelineModuleImplementation))
    fun get_ModuleImplementation(pipelineModuleImplementation: CValuesRef<*>?): Int = memScoped { get_ModuleImplementation(pipelineModuleImplementation?.getPointer(this)) }
    fun get_ModuleName(userName: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleConnector_8(ptr, userName))
    fun get_ModuleName(userName: CValuesRef<*>?): Int = memScoped { get_ModuleName(userName?.getPointer(this)) }
    fun get_HostingUserAccount(userAccount: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleConnector_9(ptr, userAccount))
    fun get_HostingUserAccount(userAccount: CValuesRef<*>?): Int = memScoped { get_HostingUserAccount(userAccount?.getPointer(this)) }
    fun get_HostingProcessPid(pid: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleConnector_10(ptr, pid))
    fun get_HostingProcessPid(pid: CValuesRef<*>?): Int = memScoped { get_HostingProcessPid(pid?.getPointer(this)) }
    fun Bind(moduleDefinition: CPointer<*>?, moduleImplementation: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleConnector_11(ptr, moduleDefinition, moduleImplementation))
    fun Bind(moduleDefinition: CValuesRef<*>?, moduleImplementation: CValuesRef<*>?): Int = memScoped { Bind(moduleDefinition?.getPointer(this), moduleImplementation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc16014f3u, 0x9aa1u, 0x46b3u, 0xb0a7ab146eb205f2uL)
    }
}

interface IFsrmPipelineModuleConnectorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ModuleImplementation(pipelineModuleImplementation: COpaquePointer?): Int
    fun get_ModuleName(userName: COpaquePointer?): Int
    fun get_HostingUserAccount(userAccount: COpaquePointer?): Int
    fun get_HostingProcessPid(pid: COpaquePointer?): Int
    fun Bind(moduleDefinition: COpaquePointer?, moduleImplementation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc16014f3u, 0x9aa1u, 0x46b3u, 0xb0a7ab146eb205f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc16014f3u, 0x9aa1u, 0x46b3u, 0xb0a7ab146eb205f2uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).get_ModuleImplementation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).get_ModuleName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).get_HostingUserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).get_HostingProcessPid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleConnectorImpl).Bind(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmPipelineModuleDefinition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmPipelineModuleDefinition_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_24(self: COpaquePointer?, a0: Short): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmPipelineModuleDefinition_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmPipelineModuleDefinition_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPipelineModuleDefinition_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmPipelineModuleDefinition(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_ModuleClsid(moduleClsid: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_12(ptr, moduleClsid))
    fun get_ModuleClsid(moduleClsid: CValuesRef<*>?): Int = memScoped { get_ModuleClsid(moduleClsid?.getPointer(this)) }
    fun put_ModuleClsid(moduleClsid: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_13(ptr, moduleClsid))
    fun put_ModuleClsid(moduleClsid: CValuesRef<*>?): Int = memScoped { put_ModuleClsid(moduleClsid?.getPointer(this)) }
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_14(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_15(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Company(company: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_16(ptr, company))
    fun get_Company(company: CValuesRef<*>?): Int = memScoped { get_Company(company?.getPointer(this)) }
    fun put_Company(company: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_17(ptr, company))
    fun put_Company(company: CValuesRef<*>?): Int = memScoped { put_Company(company?.getPointer(this)) }
    fun get_Version(version: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_18(ptr, version))
    fun get_Version(version: CValuesRef<*>?): Int = memScoped { get_Version(version?.getPointer(this)) }
    fun put_Version(version: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_19(ptr, version))
    fun put_Version(version: CValuesRef<*>?): Int = memScoped { put_Version(version?.getPointer(this)) }
    fun get_ModuleType(moduleType: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_20(ptr, moduleType))
    fun get_ModuleType(moduleType: CValuesRef<*>?): Int = memScoped { get_ModuleType(moduleType?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_21(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiIFsrmPipelineModuleDefinition_22(ptr, enabled))
    fun get_NeedsFileContent(needsFileContent: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_23(ptr, needsFileContent))
    fun get_NeedsFileContent(needsFileContent: CValuesRef<*>?): Int = memScoped { get_NeedsFileContent(needsFileContent?.getPointer(this)) }
    fun put_NeedsFileContent(needsFileContent: Short): Int = checkHresult(abiIFsrmPipelineModuleDefinition_24(ptr, needsFileContent))
    fun get_Account(retrievalAccount: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_25(ptr, retrievalAccount))
    fun get_Account(retrievalAccount: CValuesRef<*>?): Int = memScoped { get_Account(retrievalAccount?.getPointer(this)) }
    fun put_Account(retrievalAccount: Int): Int = checkHresult(abiIFsrmPipelineModuleDefinition_26(ptr, retrievalAccount))
    fun get_SupportedExtensions(supportedExtensions: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_27(ptr, supportedExtensions))
    fun get_SupportedExtensions(supportedExtensions: CValuesRef<*>?): Int = memScoped { get_SupportedExtensions(supportedExtensions?.getPointer(this)) }
    fun put_SupportedExtensions(supportedExtensions: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_28(ptr, supportedExtensions))
    fun put_SupportedExtensions(supportedExtensions: CValuesRef<*>?): Int = memScoped { put_SupportedExtensions(supportedExtensions?.getPointer(this)) }
    fun get_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_29(ptr, parameters))
    fun get_Parameters(parameters: CValuesRef<*>?): Int = memScoped { get_Parameters(parameters?.getPointer(this)) }
    fun put_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleDefinition_30(ptr, parameters))
    fun put_Parameters(parameters: CValuesRef<*>?): Int = memScoped { put_Parameters(parameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x515c1277u, 0x2c81u, 0x440eu, 0x8fcf367921ed4f59uL)
    }
}

interface IFsrmPipelineModuleDefinitionImpl : IFsrmObjectImpl {
    fun get_ModuleClsid(moduleClsid: COpaquePointer?): Int
    fun put_ModuleClsid(moduleClsid: COpaquePointer?): Int
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Company(company: COpaquePointer?): Int
    fun put_Company(company: COpaquePointer?): Int
    fun get_Version(version: COpaquePointer?): Int
    fun put_Version(version: COpaquePointer?): Int
    fun get_ModuleType(moduleType: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_NeedsFileContent(needsFileContent: COpaquePointer?): Int
    fun put_NeedsFileContent(needsFileContent: Short): Int
    fun get_Account(retrievalAccount: COpaquePointer?): Int
    fun put_Account(retrievalAccount: Int): Int
    fun get_SupportedExtensions(supportedExtensions: COpaquePointer?): Int
    fun put_SupportedExtensions(supportedExtensions: COpaquePointer?): Int
    fun get_Parameters(parameters: COpaquePointer?): Int
    fun put_Parameters(parameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x515c1277u, 0x2c81u, 0x440eu, 0x8fcf367921ed4f59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x515c1277u, 0x2c81u, 0x440eu, 0x8fcf367921ed4f59uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_ModuleClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_ModuleClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_ModuleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_NeedsFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_NeedsFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_SupportedExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_SupportedExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleDefinitionImpl).put_Parameters(a0) } },
            ))
        }
    }
}

private fun abiIFsrmPipelineModuleImplementation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmPipelineModuleImplementation_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmPipelineModuleImplementation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnLoad(moduleDefinition: CPointer<*>?, moduleConnector: CPointer<*>?): Int = checkHresult(abiIFsrmPipelineModuleImplementation_7(ptr, moduleDefinition, moduleConnector))
    fun OnLoad(moduleDefinition: CValuesRef<*>?, moduleConnector: CValuesRef<*>?): Int = memScoped { OnLoad(moduleDefinition?.getPointer(this), moduleConnector?.getPointer(this)) }
    fun OnUnload(): Int = checkHresult(abiIFsrmPipelineModuleImplementation_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7907906u, 0x2b02u, 0x4cb5u, 0x84a9fdf54613d6cduL)
    }
}

interface IFsrmPipelineModuleImplementationImpl : windows.win32.system.com.IDispatchImpl {
    fun OnLoad(moduleDefinition: COpaquePointer?, moduleConnector: COpaquePointer?): Int
    fun OnUnload(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7907906u, 0x2b02u, 0x4cb5u, 0x84a9fdf54613d6cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7907906u, 0x2b02u, 0x4cb5u, 0x84a9fdf54613d6cduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleImplementationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleImplementationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleImplementationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleImplementationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleImplementationImpl).OnLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPipelineModuleImplementationImpl).OnUnload() } },
            ))
        }
    }
}

private fun abiIFsrmProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmProperty_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun get_Value(value0: CPointer<*>?): Int = checkHresult(abiIFsrmProperty_8(ptr, value0))
    fun get_Value(value0: CValuesRef<*>?): Int = memScoped { get_Value(value0?.getPointer(this)) }
    fun get_Sources(sources: CPointer<*>?): Int = checkHresult(abiIFsrmProperty_9(ptr, sources))
    fun get_Sources(sources: CValuesRef<*>?): Int = memScoped { get_Sources(sources?.getPointer(this)) }
    fun get_PropertyFlags(flags: CPointer<*>?): Int = checkHresult(abiIFsrmProperty_10(ptr, flags))
    fun get_PropertyFlags(flags: CValuesRef<*>?): Int = memScoped { get_PropertyFlags(flags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a73fee4u, 0x4102u, 0x4fccu, 0x9ffb38614f9ee768uL)
    }
}

interface IFsrmPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun get_Value(value0: COpaquePointer?): Int
    fun get_Sources(sources: COpaquePointer?): Int
    fun get_PropertyFlags(flags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a73fee4u, 0x4102u, 0x4fccu, 0x9ffb38614f9ee768uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a73fee4u, 0x4102u, 0x4fccu, 0x9ffb38614f9ee768uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).get_Sources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyImpl).get_PropertyFlags(a0) } },
            ))
        }
    }
}

private fun abiIFsrmPropertyBag_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmPropertyBag_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmPropertyBag_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyBag_27(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IFsrmPropertyBag(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun get_RelativePath(path: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_8(ptr, path))
    fun get_RelativePath(path: CValuesRef<*>?): Int = memScoped { get_RelativePath(path?.getPointer(this)) }
    fun get_VolumeName(volumeName: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_9(ptr, volumeName))
    fun get_VolumeName(volumeName: CValuesRef<*>?): Int = memScoped { get_VolumeName(volumeName?.getPointer(this)) }
    fun get_RelativeNamespaceRoot(relativeNamespaceRoot: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_10(ptr, relativeNamespaceRoot))
    fun get_RelativeNamespaceRoot(relativeNamespaceRoot: CValuesRef<*>?): Int = memScoped { get_RelativeNamespaceRoot(relativeNamespaceRoot?.getPointer(this)) }
    fun get_VolumeIndex(volumeId: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_11(ptr, volumeId))
    fun get_VolumeIndex(volumeId: CValuesRef<*>?): Int = memScoped { get_VolumeIndex(volumeId?.getPointer(this)) }
    fun get_FileId(fileId: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_12(ptr, fileId))
    fun get_FileId(fileId: CValuesRef<*>?): Int = memScoped { get_FileId(fileId?.getPointer(this)) }
    fun get_ParentDirectoryId(parentDirectoryId: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_13(ptr, parentDirectoryId))
    fun get_ParentDirectoryId(parentDirectoryId: CValuesRef<*>?): Int = memScoped { get_ParentDirectoryId(parentDirectoryId?.getPointer(this)) }
    fun get_Size(size: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_14(ptr, size))
    fun get_Size(size: CValuesRef<*>?): Int = memScoped { get_Size(size?.getPointer(this)) }
    fun get_SizeAllocated(sizeAllocated: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_15(ptr, sizeAllocated))
    fun get_SizeAllocated(sizeAllocated: CValuesRef<*>?): Int = memScoped { get_SizeAllocated(sizeAllocated?.getPointer(this)) }
    fun get_CreationTime(creationTime: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_16(ptr, creationTime))
    fun get_CreationTime(creationTime: CValuesRef<*>?): Int = memScoped { get_CreationTime(creationTime?.getPointer(this)) }
    fun get_LastAccessTime(lastAccessTime: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_17(ptr, lastAccessTime))
    fun get_LastAccessTime(lastAccessTime: CValuesRef<*>?): Int = memScoped { get_LastAccessTime(lastAccessTime?.getPointer(this)) }
    fun get_LastModificationTime(lastModificationTime: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_18(ptr, lastModificationTime))
    fun get_LastModificationTime(lastModificationTime: CValuesRef<*>?): Int = memScoped { get_LastModificationTime(lastModificationTime?.getPointer(this)) }
    fun get_Attributes(attributes: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_19(ptr, attributes))
    fun get_Attributes(attributes: CValuesRef<*>?): Int = memScoped { get_Attributes(attributes?.getPointer(this)) }
    fun get_OwnerSid(ownerSid: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_20(ptr, ownerSid))
    fun get_OwnerSid(ownerSid: CValuesRef<*>?): Int = memScoped { get_OwnerSid(ownerSid?.getPointer(this)) }
    fun get_FilePropertyNames(filePropertyNames: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_21(ptr, filePropertyNames))
    fun get_FilePropertyNames(filePropertyNames: CValuesRef<*>?): Int = memScoped { get_FilePropertyNames(filePropertyNames?.getPointer(this)) }
    fun get_Messages(messages: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_22(ptr, messages))
    fun get_Messages(messages: CValuesRef<*>?): Int = memScoped { get_Messages(messages?.getPointer(this)) }
    fun get_PropertyBagFlags(flags: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_23(ptr, flags))
    fun get_PropertyBagFlags(flags: CValuesRef<*>?): Int = memScoped { get_PropertyBagFlags(flags?.getPointer(this)) }
    fun GetFileProperty(name: CPointer<*>?, fileProperty: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_24(ptr, name, fileProperty))
    fun GetFileProperty(name: CValuesRef<*>?, fileProperty: CValuesRef<*>?): Int = memScoped { GetFileProperty(name?.getPointer(this), fileProperty?.getPointer(this)) }
    fun SetFileProperty(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_25(ptr, name, value0))
    fun SetFileProperty(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetFileProperty(name?.getPointer(this), value0?.getPointer(this)) }
    fun AddMessage(message: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_26(ptr, message))
    fun AddMessage(message: CValuesRef<*>?): Int = memScoped { AddMessage(message?.getPointer(this)) }
    fun GetFileStreamInterface(accessMode: Int, interfaceType: Int, pStreamInterface: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag_27(ptr, accessMode, interfaceType, pStreamInterface))
    fun GetFileStreamInterface(accessMode: Int, interfaceType: Int, pStreamInterface: CValuesRef<*>?): Int = memScoped { GetFileStreamInterface(accessMode, interfaceType, pStreamInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x774589d1u, 0xd300u, 0x4f7au, 0x9a24f7b766800250uL)
    }
}

interface IFsrmPropertyBagImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun get_RelativePath(path: COpaquePointer?): Int
    fun get_VolumeName(volumeName: COpaquePointer?): Int
    fun get_RelativeNamespaceRoot(relativeNamespaceRoot: COpaquePointer?): Int
    fun get_VolumeIndex(volumeId: COpaquePointer?): Int
    fun get_FileId(fileId: COpaquePointer?): Int
    fun get_ParentDirectoryId(parentDirectoryId: COpaquePointer?): Int
    fun get_Size(size: COpaquePointer?): Int
    fun get_SizeAllocated(sizeAllocated: COpaquePointer?): Int
    fun get_CreationTime(creationTime: COpaquePointer?): Int
    fun get_LastAccessTime(lastAccessTime: COpaquePointer?): Int
    fun get_LastModificationTime(lastModificationTime: COpaquePointer?): Int
    fun get_Attributes(attributes: COpaquePointer?): Int
    fun get_OwnerSid(ownerSid: COpaquePointer?): Int
    fun get_FilePropertyNames(filePropertyNames: COpaquePointer?): Int
    fun get_Messages(messages: COpaquePointer?): Int
    fun get_PropertyBagFlags(flags: COpaquePointer?): Int
    fun GetFileProperty(name: COpaquePointer?, fileProperty: COpaquePointer?): Int
    fun SetFileProperty(name: COpaquePointer?, value0: COpaquePointer?): Int
    fun AddMessage(message: COpaquePointer?): Int
    fun GetFileStreamInterface(accessMode: Int, interfaceType: Int, pStreamInterface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x774589d1u, 0xd300u, 0x4f7au, 0x9a24f7b766800250uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x774589d1u, 0xd300u, 0x4f7au, 0x9a24f7b766800250uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_RelativePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_RelativeNamespaceRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_VolumeIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_FileId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_ParentDirectoryId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_SizeAllocated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_LastAccessTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_LastModificationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_Attributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_OwnerSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_FilePropertyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_Messages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).get_PropertyBagFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).GetFileProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).SetFileProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).AddMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBagImpl).GetFileStreamInterface(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmPropertyBag2_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmPropertyBag2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmPropertyBag2(ptr: COpaquePointer) : IFsrmPropertyBag(ptr) {
    fun GetFieldValue(field: Int, value0: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag2_28(ptr, field, value0))
    fun GetFieldValue(field: Int, value0: CValuesRef<*>?): Int = memScoped { GetFieldValue(field, value0?.getPointer(this)) }
    fun GetUntrustedInFileProperties(props: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyBag2_29(ptr, props))
    fun GetUntrustedInFileProperties(props: CValuesRef<*>?): Int = memScoped { GetUntrustedInFileProperties(props?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe46bdbdu, 0x2402u, 0x4fedu, 0x9c309266e6eb2cc9uL)
    }
}

interface IFsrmPropertyBag2Impl : IFsrmPropertyBagImpl {
    fun GetFieldValue(field: Int, value0: COpaquePointer?): Int
    fun GetUntrustedInFileProperties(props: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe46bdbdu, 0x2402u, 0x4fedu, 0x9c309266e6eb2cc9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe46bdbdu, 0x2402u, 0x4fedu, 0x9c309266e6eb2cc9uL), guidOf(0x774589d1u, 0xd300u, 0x4f7au, 0x9a24f7b766800250uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_RelativePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_VolumeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_RelativeNamespaceRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_VolumeIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_FileId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_ParentDirectoryId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_SizeAllocated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_CreationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_LastAccessTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_LastModificationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_Attributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_OwnerSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_FilePropertyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_Messages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).get_PropertyBagFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetFileProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).SetFileProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).AddMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetFileStreamInterface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetFieldValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyBag2Impl).GetUntrustedInFileProperties(a0) } },
            ))
        }
    }
}

private fun abiIFsrmPropertyCondition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyCondition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyCondition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyCondition_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmPropertyCondition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyCondition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyCondition_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmPropertyCondition(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyCondition_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyCondition_8(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Type(type: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyCondition_9(ptr, type))
    fun get_Type(type: CValuesRef<*>?): Int = memScoped { get_Type(type?.getPointer(this)) }
    fun put_Type(type: Int): Int = checkHresult(abiIFsrmPropertyCondition_10(ptr, type))
    fun get_Value(value0: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyCondition_11(ptr, value0))
    fun get_Value(value0: CValuesRef<*>?): Int = memScoped { get_Value(value0?.getPointer(this)) }
    fun put_Value(value0: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyCondition_12(ptr, value0))
    fun put_Value(value0: CValuesRef<*>?): Int = memScoped { put_Value(value0?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIFsrmPropertyCondition_13(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x326af66fu, 0x2ac0u, 0x4f68u, 0xbf8c4759f054fa29uL)
    }
}

interface IFsrmPropertyConditionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Type(type: COpaquePointer?): Int
    fun put_Type(type: Int): Int
    fun get_Value(value0: COpaquePointer?): Int
    fun put_Value(value0: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x326af66fu, 0x2ac0u, 0x4f68u, 0xbf8c4759f054fa29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x326af66fu, 0x2ac0u, 0x4f68u, 0xbf8c4759f054fa29uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmPropertyConditionImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).put_Value(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyConditionImpl).Delete() } },
            ))
        }
    }
}

private fun abiIFsrmPropertyDefinition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmPropertyDefinition_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmPropertyDefinition(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_12(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_13(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Type(type: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_14(ptr, type))
    fun get_Type(type: CValuesRef<*>?): Int = memScoped { get_Type(type?.getPointer(this)) }
    fun put_Type(type: Int): Int = checkHresult(abiIFsrmPropertyDefinition_15(ptr, type))
    fun get_PossibleValues(possibleValues: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_16(ptr, possibleValues))
    fun get_PossibleValues(possibleValues: CValuesRef<*>?): Int = memScoped { get_PossibleValues(possibleValues?.getPointer(this)) }
    fun put_PossibleValues(possibleValues: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_17(ptr, possibleValues))
    fun put_PossibleValues(possibleValues: CValuesRef<*>?): Int = memScoped { put_PossibleValues(possibleValues?.getPointer(this)) }
    fun get_ValueDescriptions(valueDescriptions: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_18(ptr, valueDescriptions))
    fun get_ValueDescriptions(valueDescriptions: CValuesRef<*>?): Int = memScoped { get_ValueDescriptions(valueDescriptions?.getPointer(this)) }
    fun put_ValueDescriptions(valueDescriptions: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_19(ptr, valueDescriptions))
    fun put_ValueDescriptions(valueDescriptions: CValuesRef<*>?): Int = memScoped { put_ValueDescriptions(valueDescriptions?.getPointer(this)) }
    fun get_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_20(ptr, parameters))
    fun get_Parameters(parameters: CValuesRef<*>?): Int = memScoped { get_Parameters(parameters?.getPointer(this)) }
    fun put_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition_21(ptr, parameters))
    fun put_Parameters(parameters: CValuesRef<*>?): Int = memScoped { put_Parameters(parameters?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xede0150fu, 0xe9a3u, 0x419cu, 0x877c01fe5d24c5d3uL)
    }
}

interface IFsrmPropertyDefinitionImpl : IFsrmObjectImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Type(type: COpaquePointer?): Int
    fun put_Type(type: Int): Int
    fun get_PossibleValues(possibleValues: COpaquePointer?): Int
    fun put_PossibleValues(possibleValues: COpaquePointer?): Int
    fun get_ValueDescriptions(valueDescriptions: COpaquePointer?): Int
    fun put_ValueDescriptions(valueDescriptions: COpaquePointer?): Int
    fun get_Parameters(parameters: COpaquePointer?): Int
    fun put_Parameters(parameters: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xede0150fu, 0xe9a3u, 0x419cu, 0x877c01fe5d24c5d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xede0150fu, 0xe9a3u, 0x419cu, 0x877c01fe5d24c5d3uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_PossibleValues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).put_PossibleValues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_ValueDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).put_ValueDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionImpl).put_Parameters(a0) } },
            ))
        }
    }
}

private fun abiIFsrmPropertyDefinition2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinition2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmPropertyDefinition2(ptr: COpaquePointer) : IFsrmPropertyDefinition(ptr) {
    fun get_PropertyDefinitionFlags(propertyDefinitionFlags: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition2_22(ptr, propertyDefinitionFlags))
    fun get_PropertyDefinitionFlags(propertyDefinitionFlags: CValuesRef<*>?): Int = memScoped { get_PropertyDefinitionFlags(propertyDefinitionFlags?.getPointer(this)) }
    fun get_DisplayName(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition2_23(ptr, name))
    fun get_DisplayName(name: CValuesRef<*>?): Int = memScoped { get_DisplayName(name?.getPointer(this)) }
    fun put_DisplayName(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition2_24(ptr, name))
    fun put_DisplayName(name: CValuesRef<*>?): Int = memScoped { put_DisplayName(name?.getPointer(this)) }
    fun get_AppliesTo(appliesTo: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition2_25(ptr, appliesTo))
    fun get_AppliesTo(appliesTo: CValuesRef<*>?): Int = memScoped { get_AppliesTo(appliesTo?.getPointer(this)) }
    fun get_ValueDefinitions(valueDefinitions: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinition2_26(ptr, valueDefinitions))
    fun get_ValueDefinitions(valueDefinitions: CValuesRef<*>?): Int = memScoped { get_ValueDefinitions(valueDefinitions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47782152u, 0xd16cu, 0x4229u, 0xb4e10ddfe308b9f6uL)
    }
}

interface IFsrmPropertyDefinition2Impl : IFsrmPropertyDefinitionImpl {
    fun get_PropertyDefinitionFlags(propertyDefinitionFlags: COpaquePointer?): Int
    fun get_DisplayName(name: COpaquePointer?): Int
    fun put_DisplayName(name: COpaquePointer?): Int
    fun get_AppliesTo(appliesTo: COpaquePointer?): Int
    fun get_ValueDefinitions(valueDefinitions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47782152u, 0xd16cu, 0x4229u, 0xb4e10ddfe308b9f6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x47782152u, 0xd16cu, 0x4229u, 0xb4e10ddfe308b9f6uL), guidOf(0xede0150fu, 0xe9a3u, 0x419cu, 0x877c01fe5d24c5d3uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_PossibleValues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_PossibleValues(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_ValueDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_ValueDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_PropertyDefinitionFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_AppliesTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinition2Impl).get_ValueDefinitions(a0) } },
            ))
        }
    }
}

private fun abiIFsrmPropertyDefinitionValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinitionValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinitionValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmPropertyDefinitionValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmPropertyDefinitionValue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinitionValue_7(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun get_DisplayName(displayName: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinitionValue_8(ptr, displayName))
    fun get_DisplayName(displayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(displayName?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinitionValue_9(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun get_UniqueID(uniqueID: CPointer<*>?): Int = checkHresult(abiIFsrmPropertyDefinitionValue_10(ptr, uniqueID))
    fun get_UniqueID(uniqueID: CValuesRef<*>?): Int = memScoped { get_UniqueID(uniqueID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe946d148u, 0xbd67u, 0x4178u, 0x8e221c44925ed710uL)
    }
}

interface IFsrmPropertyDefinitionValueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun get_DisplayName(displayName: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int
    fun get_UniqueID(uniqueID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe946d148u, 0xbd67u, 0x4178u, 0x8e221c44925ed710uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe946d148u, 0xbd67u, 0x4178u, 0x8e221c44925ed710uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmPropertyDefinitionValueImpl).get_UniqueID(a0) } },
            ))
        }
    }
}

private fun abiIFsrmQuota_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuota_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuota_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuota_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFsrmQuota_32(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmQuota(ptr: COpaquePointer) : IFsrmQuotaObject(ptr) {
    fun get_QuotaUsed(used: CPointer<*>?): Int = checkHresult(abiIFsrmQuota_28(ptr, used))
    fun get_QuotaUsed(used: CValuesRef<*>?): Int = memScoped { get_QuotaUsed(used?.getPointer(this)) }
    fun get_QuotaPeakUsage(peakUsage: CPointer<*>?): Int = checkHresult(abiIFsrmQuota_29(ptr, peakUsage))
    fun get_QuotaPeakUsage(peakUsage: CValuesRef<*>?): Int = memScoped { get_QuotaPeakUsage(peakUsage?.getPointer(this)) }
    fun get_QuotaPeakUsageTime(peakUsageDateTime: CPointer<*>?): Int = checkHresult(abiIFsrmQuota_30(ptr, peakUsageDateTime))
    fun get_QuotaPeakUsageTime(peakUsageDateTime: CValuesRef<*>?): Int = memScoped { get_QuotaPeakUsageTime(peakUsageDateTime?.getPointer(this)) }
    fun ResetPeakUsage(): Int = checkHresult(abiIFsrmQuota_31(ptr))
    fun RefreshUsageProperties(): Int = checkHresult(abiIFsrmQuota_32(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x377f739du, 0x9647u, 0x4b8eu, 0x97d25ffce6d759cduL)
    }
}

interface IFsrmQuotaImpl : IFsrmQuotaObjectImpl {
    fun get_QuotaUsed(used: COpaquePointer?): Int
    fun get_QuotaPeakUsage(peakUsage: COpaquePointer?): Int
    fun get_QuotaPeakUsageTime(peakUsageDateTime: COpaquePointer?): Int
    fun ResetPeakUsage(): Int
    fun RefreshUsageProperties(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x377f739du, 0x9647u, 0x4b8eu, 0x97d25ffce6d759cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x377f739du, 0x9647u, 0x4b8eu, 0x97d25ffce6d759cduL), guidOf(0x42dc3511u, 0x61d5u, 0x48aeu, 0xb6dc59fc00c0a8d6uL), guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_QuotaLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaImpl).put_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_Thresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaImpl).AddThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaImpl).DeleteThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmQuotaImpl).ModifyThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).CreateThresholdAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).EnumThresholdActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_UserSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_SourceTemplateName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_MatchesSourceTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).ApplyTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_QuotaUsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_QuotaPeakUsage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).get_QuotaPeakUsageTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).ResetPeakUsage() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaImpl).RefreshUsageProperties() } },
            ))
        }
    }
}

private fun abiIFsrmQuotaBase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaBase_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFsrmQuotaBase_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaBase_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmQuotaBase_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaBase_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmQuotaBase_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmQuotaBase_19(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIFsrmQuotaBase_20(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFsrmQuotaBase_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFsrmQuotaBase(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_QuotaLimit(quotaLimit: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaBase_12(ptr, quotaLimit))
    fun get_QuotaLimit(quotaLimit: CValuesRef<*>?): Int = memScoped { get_QuotaLimit(quotaLimit?.getPointer(this)) }
    fun put_QuotaLimit(quotaLimit: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFsrmQuotaBase_13(ptr, quotaLimit))
    fun get_QuotaFlags(quotaFlags: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaBase_14(ptr, quotaFlags))
    fun get_QuotaFlags(quotaFlags: CValuesRef<*>?): Int = memScoped { get_QuotaFlags(quotaFlags?.getPointer(this)) }
    fun put_QuotaFlags(quotaFlags: Int): Int = checkHresult(abiIFsrmQuotaBase_15(ptr, quotaFlags))
    fun get_Thresholds(thresholds: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaBase_16(ptr, thresholds))
    fun get_Thresholds(thresholds: CValuesRef<*>?): Int = memScoped { get_Thresholds(thresholds?.getPointer(this)) }
    fun AddThreshold(threshold: Int): Int = checkHresult(abiIFsrmQuotaBase_17(ptr, threshold))
    fun DeleteThreshold(threshold: Int): Int = checkHresult(abiIFsrmQuotaBase_18(ptr, threshold))
    fun ModifyThreshold(threshold: Int, newThreshold: Int): Int = checkHresult(abiIFsrmQuotaBase_19(ptr, threshold, newThreshold))
    fun CreateThresholdAction(threshold: Int, actionType: Int, action: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaBase_20(ptr, threshold, actionType, action))
    fun CreateThresholdAction(threshold: Int, actionType: Int, action: CValuesRef<*>?): Int = memScoped { CreateThresholdAction(threshold, actionType, action?.getPointer(this)) }
    fun EnumThresholdActions(threshold: Int, actions: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaBase_21(ptr, threshold, actions))
    fun EnumThresholdActions(threshold: Int, actions: CValuesRef<*>?): Int = memScoped { EnumThresholdActions(threshold, actions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL)
    }
}

interface IFsrmQuotaBaseImpl : IFsrmObjectImpl {
    fun get_QuotaLimit(quotaLimit: COpaquePointer?): Int
    fun get_QuotaFlags(quotaFlags: COpaquePointer?): Int
    fun put_QuotaFlags(quotaFlags: Int): Int
    fun get_Thresholds(thresholds: COpaquePointer?): Int
    fun AddThreshold(threshold: Int): Int
    fun DeleteThreshold(threshold: Int): Int
    fun ModifyThreshold(threshold: Int, newThreshold: Int): Int
    fun CreateThresholdAction(threshold: Int, actionType: Int, action: COpaquePointer?): Int
    fun EnumThresholdActions(threshold: Int, actions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).get_QuotaLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).get_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaBaseImpl).put_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).get_Thresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaBaseImpl).AddThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaBaseImpl).DeleteThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmQuotaBaseImpl).ModifyThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).CreateThresholdAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaBaseImpl).EnumThresholdActions(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmQuotaManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmQuotaManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmQuotaManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmQuotaManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmQuotaManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmQuotaManager_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmQuotaManager_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmQuotaManager_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFsrmQuotaManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmQuotaManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ActionVariables(variables: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_7(ptr, variables))
    fun get_ActionVariables(variables: CValuesRef<*>?): Int = memScoped { get_ActionVariables(variables?.getPointer(this)) }
    fun get_ActionVariableDescriptions(descriptions: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_8(ptr, descriptions))
    fun get_ActionVariableDescriptions(descriptions: CValuesRef<*>?): Int = memScoped { get_ActionVariableDescriptions(descriptions?.getPointer(this)) }
    fun CreateQuota(path: CPointer<*>?, quota: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_9(ptr, path, quota))
    fun CreateQuota(path: CValuesRef<*>?, quota: CValuesRef<*>?): Int = memScoped { CreateQuota(path?.getPointer(this), quota?.getPointer(this)) }
    fun CreateAutoApplyQuota(quotaTemplateName: CPointer<*>?, path: CPointer<*>?, quota: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_10(ptr, quotaTemplateName, path, quota))
    fun CreateAutoApplyQuota(quotaTemplateName: CValuesRef<*>?, path: CValuesRef<*>?, quota: CValuesRef<*>?): Int = memScoped { CreateAutoApplyQuota(quotaTemplateName?.getPointer(this), path?.getPointer(this), quota?.getPointer(this)) }
    fun GetQuota(path: CPointer<*>?, quota: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_11(ptr, path, quota))
    fun GetQuota(path: CValuesRef<*>?, quota: CValuesRef<*>?): Int = memScoped { GetQuota(path?.getPointer(this), quota?.getPointer(this)) }
    fun GetAutoApplyQuota(path: CPointer<*>?, quota: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_12(ptr, path, quota))
    fun GetAutoApplyQuota(path: CValuesRef<*>?, quota: CValuesRef<*>?): Int = memScoped { GetAutoApplyQuota(path?.getPointer(this), quota?.getPointer(this)) }
    fun GetRestrictiveQuota(path: CPointer<*>?, quota: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_13(ptr, path, quota))
    fun GetRestrictiveQuota(path: CValuesRef<*>?, quota: CValuesRef<*>?): Int = memScoped { GetRestrictiveQuota(path?.getPointer(this), quota?.getPointer(this)) }
    fun EnumQuotas(path: CPointer<*>?, options: Int, quotas: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_14(ptr, path, options, quotas))
    fun EnumQuotas(path: CValuesRef<*>?, options: Int, quotas: CValuesRef<*>?): Int = memScoped { EnumQuotas(path?.getPointer(this), options, quotas?.getPointer(this)) }
    fun EnumAutoApplyQuotas(path: CPointer<*>?, options: Int, quotas: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_15(ptr, path, options, quotas))
    fun EnumAutoApplyQuotas(path: CValuesRef<*>?, options: Int, quotas: CValuesRef<*>?): Int = memScoped { EnumAutoApplyQuotas(path?.getPointer(this), options, quotas?.getPointer(this)) }
    fun EnumEffectiveQuotas(path: CPointer<*>?, options: Int, quotas: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_16(ptr, path, options, quotas))
    fun EnumEffectiveQuotas(path: CValuesRef<*>?, options: Int, quotas: CValuesRef<*>?): Int = memScoped { EnumEffectiveQuotas(path?.getPointer(this), options, quotas?.getPointer(this)) }
    fun Scan(strPath: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_17(ptr, strPath))
    fun Scan(strPath: CValuesRef<*>?): Int = memScoped { Scan(strPath?.getPointer(this)) }
    fun CreateQuotaCollection(collection: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManager_18(ptr, collection))
    fun CreateQuotaCollection(collection: CValuesRef<*>?): Int = memScoped { CreateQuotaCollection(collection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bb68c7du, 0x19d8u, 0x4ffbu, 0x809ebe4fc1734014uL)
    }
}

interface IFsrmQuotaManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ActionVariables(variables: COpaquePointer?): Int
    fun get_ActionVariableDescriptions(descriptions: COpaquePointer?): Int
    fun CreateQuota(path: COpaquePointer?, quota: COpaquePointer?): Int
    fun CreateAutoApplyQuota(quotaTemplateName: COpaquePointer?, path: COpaquePointer?, quota: COpaquePointer?): Int
    fun GetQuota(path: COpaquePointer?, quota: COpaquePointer?): Int
    fun GetAutoApplyQuota(path: COpaquePointer?, quota: COpaquePointer?): Int
    fun GetRestrictiveQuota(path: COpaquePointer?, quota: COpaquePointer?): Int
    fun EnumQuotas(path: COpaquePointer?, options: Int, quotas: COpaquePointer?): Int
    fun EnumAutoApplyQuotas(path: COpaquePointer?, options: Int, quotas: COpaquePointer?): Int
    fun EnumEffectiveQuotas(path: COpaquePointer?, options: Int, quotas: COpaquePointer?): Int
    fun Scan(strPath: COpaquePointer?): Int
    fun CreateQuotaCollection(collection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8bb68c7du, 0x19d8u, 0x4ffbu, 0x809ebe4fc1734014uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8bb68c7du, 0x19d8u, 0x4ffbu, 0x809ebe4fc1734014uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).get_ActionVariables(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).get_ActionVariableDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).CreateQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).CreateAutoApplyQuota(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).GetQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).GetAutoApplyQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).GetRestrictiveQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).EnumQuotas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).EnumAutoApplyQuotas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).EnumEffectiveQuotas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).Scan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerImpl).CreateQuotaCollection(a0) } },
            ))
        }
    }
}

private fun abiIFsrmQuotaManagerEx_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IFsrmQuotaManagerEx(ptr: COpaquePointer) : IFsrmQuotaManager(ptr) {
    fun IsAffectedByQuota(path: CPointer<*>?, options: Int, affected: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaManagerEx_19(ptr, path, options, affected))
    fun IsAffectedByQuota(path: CValuesRef<*>?, options: Int, affected: CValuesRef<*>?): Int = memScoped { IsAffectedByQuota(path?.getPointer(this), options, affected?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4846cb01u, 0xd430u, 0x494fu, 0xabb4b1054999fb09uL)
    }
}

interface IFsrmQuotaManagerExImpl : IFsrmQuotaManagerImpl {
    fun IsAffectedByQuota(path: COpaquePointer?, options: Int, affected: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4846cb01u, 0xd430u, 0x494fu, 0xabb4b1054999fb09uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4846cb01u, 0xd430u, 0x494fu, 0xabb4b1054999fb09uL), guidOf(0x8bb68c7du, 0x19d8u, 0x4ffbu, 0x809ebe4fc1734014uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).get_ActionVariables(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).get_ActionVariableDescriptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).CreateQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).CreateAutoApplyQuota(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).GetQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).GetAutoApplyQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).GetRestrictiveQuota(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).EnumQuotas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).EnumAutoApplyQuotas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).EnumEffectiveQuotas(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).Scan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).CreateQuotaCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaManagerExImpl).IsAffectedByQuota(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmQuotaObject_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaObject_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaObject_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaObject_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaObject_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaObject_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmQuotaObject(ptr: COpaquePointer) : IFsrmQuotaBase(ptr) {
    fun get_Path(path: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaObject_22(ptr, path))
    fun get_Path(path: CValuesRef<*>?): Int = memScoped { get_Path(path?.getPointer(this)) }
    fun get_UserSid(userSid: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaObject_23(ptr, userSid))
    fun get_UserSid(userSid: CValuesRef<*>?): Int = memScoped { get_UserSid(userSid?.getPointer(this)) }
    fun get_UserAccount(userAccount: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaObject_24(ptr, userAccount))
    fun get_UserAccount(userAccount: CValuesRef<*>?): Int = memScoped { get_UserAccount(userAccount?.getPointer(this)) }
    fun get_SourceTemplateName(quotaTemplateName: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaObject_25(ptr, quotaTemplateName))
    fun get_SourceTemplateName(quotaTemplateName: CValuesRef<*>?): Int = memScoped { get_SourceTemplateName(quotaTemplateName?.getPointer(this)) }
    fun get_MatchesSourceTemplate(matches: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaObject_26(ptr, matches))
    fun get_MatchesSourceTemplate(matches: CValuesRef<*>?): Int = memScoped { get_MatchesSourceTemplate(matches?.getPointer(this)) }
    fun ApplyTemplate(quotaTemplateName: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaObject_27(ptr, quotaTemplateName))
    fun ApplyTemplate(quotaTemplateName: CValuesRef<*>?): Int = memScoped { ApplyTemplate(quotaTemplateName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42dc3511u, 0x61d5u, 0x48aeu, 0xb6dc59fc00c0a8d6uL)
    }
}

interface IFsrmQuotaObjectImpl : IFsrmQuotaBaseImpl {
    fun get_Path(path: COpaquePointer?): Int
    fun get_UserSid(userSid: COpaquePointer?): Int
    fun get_UserAccount(userAccount: COpaquePointer?): Int
    fun get_SourceTemplateName(quotaTemplateName: COpaquePointer?): Int
    fun get_MatchesSourceTemplate(matches: COpaquePointer?): Int
    fun ApplyTemplate(quotaTemplateName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42dc3511u, 0x61d5u, 0x48aeu, 0xb6dc59fc00c0a8d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x42dc3511u, 0x61d5u, 0x48aeu, 0xb6dc59fc00c0a8d6uL), guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_QuotaLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaObjectImpl).put_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_Thresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaObjectImpl).AddThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaObjectImpl).DeleteThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmQuotaObjectImpl).ModifyThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).CreateThresholdAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).EnumThresholdActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_UserSid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_SourceTemplateName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).get_MatchesSourceTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaObjectImpl).ApplyTemplate(a0) } },
            ))
        }
    }
}

private fun abiIFsrmQuotaTemplate_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaTemplate_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaTemplate_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaTemplate_25(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IFsrmQuotaTemplate(ptr: COpaquePointer) : IFsrmQuotaBase(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplate_22(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplate_23(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun CopyTemplate(quotaTemplateName: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplate_24(ptr, quotaTemplateName))
    fun CopyTemplate(quotaTemplateName: CValuesRef<*>?): Int = memScoped { CopyTemplate(quotaTemplateName?.getPointer(this)) }
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplate_25(ptr, commitOptions, applyOptions, derivedObjectsResult))
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: CValuesRef<*>?): Int = memScoped { CommitAndUpdateDerived(commitOptions, applyOptions, derivedObjectsResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2efab31u, 0x295eu, 0x46bbu, 0xb976e86d58b52e8buL)
    }
}

interface IFsrmQuotaTemplateImpl : IFsrmQuotaBaseImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun CopyTemplate(quotaTemplateName: COpaquePointer?): Int
    fun CommitAndUpdateDerived(commitOptions: Int, applyOptions: Int, derivedObjectsResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2efab31u, 0x295eu, 0x46bbu, 0xb976e86d58b52e8buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2efab31u, 0x295eu, 0x46bbu, 0xb976e86d58b52e8buL), guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).get_QuotaLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).get_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaTemplateImpl).put_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).get_Thresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaTemplateImpl).AddThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaTemplateImpl).DeleteThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmQuotaTemplateImpl).ModifyThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).CreateThresholdAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).EnumThresholdActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).CopyTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImpl).CommitAndUpdateDerived(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmQuotaTemplateImported_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaTemplateImported_27(self: COpaquePointer?, a0: Short): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsrmQuotaTemplateImported(ptr: COpaquePointer) : IFsrmQuotaTemplate(ptr) {
    fun get_OverwriteOnCommit(overwrite: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplateImported_26(ptr, overwrite))
    fun get_OverwriteOnCommit(overwrite: CValuesRef<*>?): Int = memScoped { get_OverwriteOnCommit(overwrite?.getPointer(this)) }
    fun put_OverwriteOnCommit(overwrite: Short): Int = checkHresult(abiIFsrmQuotaTemplateImported_27(ptr, overwrite))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a2bf113u, 0xa329u, 0x44ccu, 0x809a5c00fce8da40uL)
    }
}

interface IFsrmQuotaTemplateImportedImpl : IFsrmQuotaTemplateImpl {
    fun get_OverwriteOnCommit(overwrite: COpaquePointer?): Int
    fun put_OverwriteOnCommit(overwrite: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a2bf113u, 0xa329u, 0x44ccu, 0x809a5c00fce8da40uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a2bf113u, 0xa329u, 0x44ccu, 0x809a5c00fce8da40uL), guidOf(0xa2efab31u, 0x295eu, 0x46bbu, 0xb976e86d58b52e8buL), guidOf(0x1568a795u, 0x3924u, 0x4118u, 0xb74b68d8f0fa5dafuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_QuotaLimit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).put_QuotaFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_Thresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).AddThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).DeleteThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).ModifyThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).CreateThresholdAction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).EnumThresholdActions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).CopyTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).CommitAndUpdateDerived(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).get_OverwriteOnCommit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmQuotaTemplateImportedImpl).put_OverwriteOnCommit(a0) } },
            ))
        }
    }
}

private fun abiIFsrmQuotaTemplateManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmQuotaTemplateManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmQuotaTemplateManager_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmQuotaTemplateManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmQuotaTemplateManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IFsrmQuotaTemplateManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun CreateTemplate(quotaTemplate: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplateManager_7(ptr, quotaTemplate))
    fun CreateTemplate(quotaTemplate: CValuesRef<*>?): Int = memScoped { CreateTemplate(quotaTemplate?.getPointer(this)) }
    fun GetTemplate(name: CPointer<*>?, quotaTemplate: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplateManager_8(ptr, name, quotaTemplate))
    fun GetTemplate(name: CValuesRef<*>?, quotaTemplate: CValuesRef<*>?): Int = memScoped { GetTemplate(name?.getPointer(this), quotaTemplate?.getPointer(this)) }
    fun EnumTemplates(options: Int, quotaTemplates: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplateManager_9(ptr, options, quotaTemplates))
    fun EnumTemplates(options: Int, quotaTemplates: CValuesRef<*>?): Int = memScoped { EnumTemplates(options, quotaTemplates?.getPointer(this)) }
    fun ExportTemplates(quotaTemplateNamesArray: CPointer<*>?, serializedQuotaTemplates: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplateManager_10(ptr, quotaTemplateNamesArray, serializedQuotaTemplates))
    fun ExportTemplates(quotaTemplateNamesArray: CValuesRef<*>?, serializedQuotaTemplates: CValuesRef<*>?): Int = memScoped { ExportTemplates(quotaTemplateNamesArray?.getPointer(this), serializedQuotaTemplates?.getPointer(this)) }
    fun ImportTemplates(serializedQuotaTemplates: CPointer<*>?, quotaTemplateNamesArray: CPointer<*>?, quotaTemplates: CPointer<*>?): Int = checkHresult(abiIFsrmQuotaTemplateManager_11(ptr, serializedQuotaTemplates, quotaTemplateNamesArray, quotaTemplates))
    fun ImportTemplates(serializedQuotaTemplates: CValuesRef<*>?, quotaTemplateNamesArray: CValuesRef<*>?, quotaTemplates: CValuesRef<*>?): Int = memScoped { ImportTemplates(serializedQuotaTemplates?.getPointer(this), quotaTemplateNamesArray?.getPointer(this), quotaTemplates?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4173ac41u, 0x172du, 0x4d52u, 0x963cfdc7e415f717uL)
    }
}

interface IFsrmQuotaTemplateManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun CreateTemplate(quotaTemplate: COpaquePointer?): Int
    fun GetTemplate(name: COpaquePointer?, quotaTemplate: COpaquePointer?): Int
    fun EnumTemplates(options: Int, quotaTemplates: COpaquePointer?): Int
    fun ExportTemplates(quotaTemplateNamesArray: COpaquePointer?, serializedQuotaTemplates: COpaquePointer?): Int
    fun ImportTemplates(serializedQuotaTemplates: COpaquePointer?, quotaTemplateNamesArray: COpaquePointer?, quotaTemplates: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4173ac41u, 0x172du, 0x4d52u, 0x963cfdc7e415f717uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4173ac41u, 0x172du, 0x4d52u, 0x963cfdc7e415f717uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).CreateTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).GetTemplate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).EnumTemplates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).ExportTemplates(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmQuotaTemplateManagerImpl).ImportTemplates(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIFsrmReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReport_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReport_14(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFsrmReport_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmReport(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Type(reportType: CPointer<*>?): Int = checkHresult(abiIFsrmReport_7(ptr, reportType))
    fun get_Type(reportType: CValuesRef<*>?): Int = memScoped { get_Type(reportType?.getPointer(this)) }
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmReport_8(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmReport_9(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIFsrmReport_10(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun put_Description(description: CPointer<*>?): Int = checkHresult(abiIFsrmReport_11(ptr, description))
    fun put_Description(description: CValuesRef<*>?): Int = memScoped { put_Description(description?.getPointer(this)) }
    fun get_LastGeneratedFileNamePrefix(prefix: CPointer<*>?): Int = checkHresult(abiIFsrmReport_12(ptr, prefix))
    fun get_LastGeneratedFileNamePrefix(prefix: CValuesRef<*>?): Int = memScoped { get_LastGeneratedFileNamePrefix(prefix?.getPointer(this)) }
    fun GetFilter(filter: Int, filterValue: CPointer<*>?): Int = checkHresult(abiIFsrmReport_13(ptr, filter, filterValue))
    fun GetFilter(filter: Int, filterValue: CValuesRef<*>?): Int = memScoped { GetFilter(filter, filterValue?.getPointer(this)) }
    fun SetFilter(filter: Int, filterValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFsrmReport_14(ptr, filter, filterValue))
    fun Delete(): Int = checkHresult(abiIFsrmReport_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8cc81d9u, 0x46b8u, 0x4fa4u, 0xbfa54aa9dec9b638uL)
    }
}

interface IFsrmReportImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Type(reportType: COpaquePointer?): Int
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int
    fun put_Description(description: COpaquePointer?): Int
    fun get_LastGeneratedFileNamePrefix(prefix: COpaquePointer?): Int
    fun GetFilter(filter: Int, filterValue: COpaquePointer?): Int
    fun Delete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8cc81d9u, 0x46b8u, 0x4fa4u, 0xbfa54aa9dec9b638uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8cc81d9u, 0x46b8u, 0x4fa4u, 0xbfa54aa9dec9b638uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).get_LastGeneratedFileNamePrefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).GetFilter(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmReportImpl).Delete() } },
            ))
        }
    }
}

private fun abiIFsrmReportJob_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportJob_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReportJob_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmReportJob_27(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReportJob_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFsrmReportJob(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_Task(taskName: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_12(ptr, taskName))
    fun get_Task(taskName: CValuesRef<*>?): Int = memScoped { get_Task(taskName?.getPointer(this)) }
    fun put_Task(taskName: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_13(ptr, taskName))
    fun put_Task(taskName: CValuesRef<*>?): Int = memScoped { put_Task(taskName?.getPointer(this)) }
    fun get_NamespaceRoots(namespaceRoots: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_14(ptr, namespaceRoots))
    fun get_NamespaceRoots(namespaceRoots: CValuesRef<*>?): Int = memScoped { get_NamespaceRoots(namespaceRoots?.getPointer(this)) }
    fun put_NamespaceRoots(namespaceRoots: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_15(ptr, namespaceRoots))
    fun put_NamespaceRoots(namespaceRoots: CValuesRef<*>?): Int = memScoped { put_NamespaceRoots(namespaceRoots?.getPointer(this)) }
    fun get_Formats(formats: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_16(ptr, formats))
    fun get_Formats(formats: CValuesRef<*>?): Int = memScoped { get_Formats(formats?.getPointer(this)) }
    fun put_Formats(formats: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_17(ptr, formats))
    fun put_Formats(formats: CValuesRef<*>?): Int = memScoped { put_Formats(formats?.getPointer(this)) }
    fun get_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_18(ptr, mailTo))
    fun get_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { get_MailTo(mailTo?.getPointer(this)) }
    fun put_MailTo(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_19(ptr, mailTo))
    fun put_MailTo(mailTo: CValuesRef<*>?): Int = memScoped { put_MailTo(mailTo?.getPointer(this)) }
    fun get_RunningStatus(runningStatus: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_20(ptr, runningStatus))
    fun get_RunningStatus(runningStatus: CValuesRef<*>?): Int = memScoped { get_RunningStatus(runningStatus?.getPointer(this)) }
    fun get_LastRun(lastRun: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_21(ptr, lastRun))
    fun get_LastRun(lastRun: CValuesRef<*>?): Int = memScoped { get_LastRun(lastRun?.getPointer(this)) }
    fun get_LastError(lastError: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_22(ptr, lastError))
    fun get_LastError(lastError: CValuesRef<*>?): Int = memScoped { get_LastError(lastError?.getPointer(this)) }
    fun get_LastGeneratedInDirectory(path: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_23(ptr, path))
    fun get_LastGeneratedInDirectory(path: CValuesRef<*>?): Int = memScoped { get_LastGeneratedInDirectory(path?.getPointer(this)) }
    fun EnumReports(reports: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_24(ptr, reports))
    fun EnumReports(reports: CValuesRef<*>?): Int = memScoped { EnumReports(reports?.getPointer(this)) }
    fun CreateReport(reportType: Int, report: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_25(ptr, reportType, report))
    fun CreateReport(reportType: Int, report: CValuesRef<*>?): Int = memScoped { CreateReport(reportType, report?.getPointer(this)) }
    fun Run(context: Int): Int = checkHresult(abiIFsrmReportJob_26(ptr, context))
    fun WaitForCompletion(waitSeconds: Int, completed: CPointer<*>?): Int = checkHresult(abiIFsrmReportJob_27(ptr, waitSeconds, completed))
    fun WaitForCompletion(waitSeconds: Int, completed: CValuesRef<*>?): Int = memScoped { WaitForCompletion(waitSeconds, completed?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIFsrmReportJob_28(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e87280u, 0x715cu, 0x4c7du, 0xa280ea1651a19fefuL)
    }
}

interface IFsrmReportJobImpl : IFsrmObjectImpl {
    fun get_Task(taskName: COpaquePointer?): Int
    fun put_Task(taskName: COpaquePointer?): Int
    fun get_NamespaceRoots(namespaceRoots: COpaquePointer?): Int
    fun put_NamespaceRoots(namespaceRoots: COpaquePointer?): Int
    fun get_Formats(formats: COpaquePointer?): Int
    fun put_Formats(formats: COpaquePointer?): Int
    fun get_MailTo(mailTo: COpaquePointer?): Int
    fun put_MailTo(mailTo: COpaquePointer?): Int
    fun get_RunningStatus(runningStatus: COpaquePointer?): Int
    fun get_LastRun(lastRun: COpaquePointer?): Int
    fun get_LastError(lastError: COpaquePointer?): Int
    fun get_LastGeneratedInDirectory(path: COpaquePointer?): Int
    fun EnumReports(reports: COpaquePointer?): Int
    fun CreateReport(reportType: Int, report: COpaquePointer?): Int
    fun Run(context: Int): Int
    fun WaitForCompletion(waitSeconds: Int, completed: COpaquePointer?): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38e87280u, 0x715cu, 0x4c7du, 0xa280ea1651a19fefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38e87280u, 0x715cu, 0x4c7du, 0xa280ea1651a19fefuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).put_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).put_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_Formats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).put_Formats(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).put_MailTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_RunningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_LastRun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_LastError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).get_LastGeneratedInDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).EnumReports(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).CreateReport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmReportJobImpl).Run(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).WaitForCompletion(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmReportJobImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIFsrmReportManager_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReportManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFsrmReportManager_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReportManager_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReportManager_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFsrmReportManager_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIFsrmReportManager_14(self: COpaquePointer?, a0: Int, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFsrmReportManager_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFsrmReportManager_16(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IFsrmReportManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun EnumReportJobs(options: Int, reportJobs: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_7(ptr, options, reportJobs))
    fun EnumReportJobs(options: Int, reportJobs: CValuesRef<*>?): Int = memScoped { EnumReportJobs(options, reportJobs?.getPointer(this)) }
    fun CreateReportJob(reportJob: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_8(ptr, reportJob))
    fun CreateReportJob(reportJob: CValuesRef<*>?): Int = memScoped { CreateReportJob(reportJob?.getPointer(this)) }
    fun GetReportJob(taskName: CPointer<*>?, reportJob: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_9(ptr, taskName, reportJob))
    fun GetReportJob(taskName: CValuesRef<*>?, reportJob: CValuesRef<*>?): Int = memScoped { GetReportJob(taskName?.getPointer(this), reportJob?.getPointer(this)) }
    fun GetOutputDirectory(context: Int, path: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_10(ptr, context, path))
    fun GetOutputDirectory(context: Int, path: CValuesRef<*>?): Int = memScoped { GetOutputDirectory(context, path?.getPointer(this)) }
    fun SetOutputDirectory(context: Int, path: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_11(ptr, context, path))
    fun SetOutputDirectory(context: Int, path: CValuesRef<*>?): Int = memScoped { SetOutputDirectory(context, path?.getPointer(this)) }
    fun IsFilterValidForReportType(reportType: Int, filter: Int, valid: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_12(ptr, reportType, filter, valid))
    fun IsFilterValidForReportType(reportType: Int, filter: Int, valid: CValuesRef<*>?): Int = memScoped { IsFilterValidForReportType(reportType, filter, valid?.getPointer(this)) }
    fun GetDefaultFilter(reportType: Int, filter: Int, filterValue: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_13(ptr, reportType, filter, filterValue))
    fun GetDefaultFilter(reportType: Int, filter: Int, filterValue: CValuesRef<*>?): Int = memScoped { GetDefaultFilter(reportType, filter, filterValue?.getPointer(this)) }
    fun SetDefaultFilter(reportType: Int, filter: Int, filterValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFsrmReportManager_14(ptr, reportType, filter, filterValue))
    fun GetReportSizeLimit(limit: Int, limitValue: CPointer<*>?): Int = checkHresult(abiIFsrmReportManager_15(ptr, limit, limitValue))
    fun GetReportSizeLimit(limit: Int, limitValue: CValuesRef<*>?): Int = memScoped { GetReportSizeLimit(limit, limitValue?.getPointer(this)) }
    fun SetReportSizeLimit(limit: Int, limitValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFsrmReportManager_16(ptr, limit, limitValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27b899feu, 0x6ffau, 0x4481u, 0xa184d3daade8a02buL)
    }
}

interface IFsrmReportManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun EnumReportJobs(options: Int, reportJobs: COpaquePointer?): Int
    fun CreateReportJob(reportJob: COpaquePointer?): Int
    fun GetReportJob(taskName: COpaquePointer?, reportJob: COpaquePointer?): Int
    fun GetOutputDirectory(context: Int, path: COpaquePointer?): Int
    fun SetOutputDirectory(context: Int, path: COpaquePointer?): Int
    fun IsFilterValidForReportType(reportType: Int, filter: Int, valid: COpaquePointer?): Int
    fun GetDefaultFilter(reportType: Int, filter: Int, filterValue: COpaquePointer?): Int
    fun GetReportSizeLimit(limit: Int, limitValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27b899feu, 0x6ffau, 0x4481u, 0xa184d3daade8a02buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27b899feu, 0x6ffau, 0x4481u, 0xa184d3daade8a02buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).EnumReportJobs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).CreateReportJob(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetReportJob(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetOutputDirectory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).SetOutputDirectory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).IsFilterValidForReportType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetDefaultFilter(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmReportManagerImpl).GetReportSizeLimit(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIFsrmReportScheduler_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmReportScheduler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmReportScheduler_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFsrmReportScheduler_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmReportScheduler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun VerifyNamespaces(namespacesSafeArray: CPointer<*>?): Int = checkHresult(abiIFsrmReportScheduler_7(ptr, namespacesSafeArray))
    fun VerifyNamespaces(namespacesSafeArray: CValuesRef<*>?): Int = memScoped { VerifyNamespaces(namespacesSafeArray?.getPointer(this)) }
    fun CreateScheduleTask(taskName: CPointer<*>?, namespacesSafeArray: CPointer<*>?, serializedTask: CPointer<*>?): Int = checkHresult(abiIFsrmReportScheduler_8(ptr, taskName, namespacesSafeArray, serializedTask))
    fun CreateScheduleTask(taskName: CValuesRef<*>?, namespacesSafeArray: CValuesRef<*>?, serializedTask: CValuesRef<*>?): Int = memScoped { CreateScheduleTask(taskName?.getPointer(this), namespacesSafeArray?.getPointer(this), serializedTask?.getPointer(this)) }
    fun ModifyScheduleTask(taskName: CPointer<*>?, namespacesSafeArray: CPointer<*>?, serializedTask: CPointer<*>?): Int = checkHresult(abiIFsrmReportScheduler_9(ptr, taskName, namespacesSafeArray, serializedTask))
    fun ModifyScheduleTask(taskName: CValuesRef<*>?, namespacesSafeArray: CValuesRef<*>?, serializedTask: CValuesRef<*>?): Int = memScoped { ModifyScheduleTask(taskName?.getPointer(this), namespacesSafeArray?.getPointer(this), serializedTask?.getPointer(this)) }
    fun DeleteScheduleTask(taskName: CPointer<*>?): Int = checkHresult(abiIFsrmReportScheduler_10(ptr, taskName))
    fun DeleteScheduleTask(taskName: CValuesRef<*>?): Int = memScoped { DeleteScheduleTask(taskName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6879caf9u, 0x6617u, 0x4484u, 0x871971c3d8645f94uL)
    }
}

interface IFsrmReportSchedulerImpl : windows.win32.system.com.IDispatchImpl {
    fun VerifyNamespaces(namespacesSafeArray: COpaquePointer?): Int
    fun CreateScheduleTask(taskName: COpaquePointer?, namespacesSafeArray: COpaquePointer?, serializedTask: COpaquePointer?): Int
    fun ModifyScheduleTask(taskName: COpaquePointer?, namespacesSafeArray: COpaquePointer?, serializedTask: COpaquePointer?): Int
    fun DeleteScheduleTask(taskName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6879caf9u, 0x6617u, 0x4484u, 0x871971c3d8645f94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6879caf9u, 0x6617u, 0x4484u, 0x871971c3d8645f94uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).VerifyNamespaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).CreateScheduleTask(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).ModifyScheduleTask(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmReportSchedulerImpl).DeleteScheduleTask(a0) } },
            ))
        }
    }
}

private fun abiIFsrmRule_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmRule_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmRule_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmRule(ptr: COpaquePointer) : IFsrmObject(ptr) {
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmRule_12(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFsrmRule_13(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_RuleType(ruleType: CPointer<*>?): Int = checkHresult(abiIFsrmRule_14(ptr, ruleType))
    fun get_RuleType(ruleType: CValuesRef<*>?): Int = memScoped { get_RuleType(ruleType?.getPointer(this)) }
    fun get_ModuleDefinitionName(moduleDefinitionName: CPointer<*>?): Int = checkHresult(abiIFsrmRule_15(ptr, moduleDefinitionName))
    fun get_ModuleDefinitionName(moduleDefinitionName: CValuesRef<*>?): Int = memScoped { get_ModuleDefinitionName(moduleDefinitionName?.getPointer(this)) }
    fun put_ModuleDefinitionName(moduleDefinitionName: CPointer<*>?): Int = checkHresult(abiIFsrmRule_16(ptr, moduleDefinitionName))
    fun put_ModuleDefinitionName(moduleDefinitionName: CValuesRef<*>?): Int = memScoped { put_ModuleDefinitionName(moduleDefinitionName?.getPointer(this)) }
    fun get_NamespaceRoots(namespaceRoots: CPointer<*>?): Int = checkHresult(abiIFsrmRule_17(ptr, namespaceRoots))
    fun get_NamespaceRoots(namespaceRoots: CValuesRef<*>?): Int = memScoped { get_NamespaceRoots(namespaceRoots?.getPointer(this)) }
    fun put_NamespaceRoots(namespaceRoots: CPointer<*>?): Int = checkHresult(abiIFsrmRule_18(ptr, namespaceRoots))
    fun put_NamespaceRoots(namespaceRoots: CValuesRef<*>?): Int = memScoped { put_NamespaceRoots(namespaceRoots?.getPointer(this)) }
    fun get_RuleFlags(ruleFlags: CPointer<*>?): Int = checkHresult(abiIFsrmRule_19(ptr, ruleFlags))
    fun get_RuleFlags(ruleFlags: CValuesRef<*>?): Int = memScoped { get_RuleFlags(ruleFlags?.getPointer(this)) }
    fun put_RuleFlags(ruleFlags: Int): Int = checkHresult(abiIFsrmRule_20(ptr, ruleFlags))
    fun get_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmRule_21(ptr, parameters))
    fun get_Parameters(parameters: CValuesRef<*>?): Int = memScoped { get_Parameters(parameters?.getPointer(this)) }
    fun put_Parameters(parameters: CPointer<*>?): Int = checkHresult(abiIFsrmRule_22(ptr, parameters))
    fun put_Parameters(parameters: CValuesRef<*>?): Int = memScoped { put_Parameters(parameters?.getPointer(this)) }
    fun get_LastModified(lastModified: CPointer<*>?): Int = checkHresult(abiIFsrmRule_23(ptr, lastModified))
    fun get_LastModified(lastModified: CValuesRef<*>?): Int = memScoped { get_LastModified(lastModified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb0df960u, 0x16f5u, 0x4495u, 0x90793f9360d831dfuL)
    }
}

interface IFsrmRuleImpl : IFsrmObjectImpl {
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_RuleType(ruleType: COpaquePointer?): Int
    fun get_ModuleDefinitionName(moduleDefinitionName: COpaquePointer?): Int
    fun put_ModuleDefinitionName(moduleDefinitionName: COpaquePointer?): Int
    fun get_NamespaceRoots(namespaceRoots: COpaquePointer?): Int
    fun put_NamespaceRoots(namespaceRoots: COpaquePointer?): Int
    fun get_RuleFlags(ruleFlags: COpaquePointer?): Int
    fun put_RuleFlags(ruleFlags: Int): Int
    fun get_Parameters(parameters: COpaquePointer?): Int
    fun put_Parameters(parameters: COpaquePointer?): Int
    fun get_LastModified(lastModified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb0df960u, 0x16f5u, 0x4495u, 0x90793f9360d831dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb0df960u, 0x16f5u, 0x4495u, 0x90793f9360d831dfuL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_RuleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_ModuleDefinitionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).put_ModuleDefinitionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).put_NamespaceRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_RuleFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmRuleImpl).put_RuleFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).put_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmRuleImpl).get_LastModified(a0) } },
            ))
        }
    }
}

private fun abiIFsrmSetting_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmSetting_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFsrmSetting_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmSetting_18(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIFsrmSetting_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IFsrmSetting(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_SmtpServer(smtpServer: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_7(ptr, smtpServer))
    fun get_SmtpServer(smtpServer: CValuesRef<*>?): Int = memScoped { get_SmtpServer(smtpServer?.getPointer(this)) }
    fun put_SmtpServer(smtpServer: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_8(ptr, smtpServer))
    fun put_SmtpServer(smtpServer: CValuesRef<*>?): Int = memScoped { put_SmtpServer(smtpServer?.getPointer(this)) }
    fun get_MailFrom(mailFrom: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_9(ptr, mailFrom))
    fun get_MailFrom(mailFrom: CValuesRef<*>?): Int = memScoped { get_MailFrom(mailFrom?.getPointer(this)) }
    fun put_MailFrom(mailFrom: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_10(ptr, mailFrom))
    fun put_MailFrom(mailFrom: CValuesRef<*>?): Int = memScoped { put_MailFrom(mailFrom?.getPointer(this)) }
    fun get_AdminEmail(adminEmail: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_11(ptr, adminEmail))
    fun get_AdminEmail(adminEmail: CValuesRef<*>?): Int = memScoped { get_AdminEmail(adminEmail?.getPointer(this)) }
    fun put_AdminEmail(adminEmail: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_12(ptr, adminEmail))
    fun put_AdminEmail(adminEmail: CValuesRef<*>?): Int = memScoped { put_AdminEmail(adminEmail?.getPointer(this)) }
    fun get_DisableCommandLine(disableCommandLine: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_13(ptr, disableCommandLine))
    fun get_DisableCommandLine(disableCommandLine: CValuesRef<*>?): Int = memScoped { get_DisableCommandLine(disableCommandLine?.getPointer(this)) }
    fun put_DisableCommandLine(disableCommandLine: Short): Int = checkHresult(abiIFsrmSetting_14(ptr, disableCommandLine))
    fun get_EnableScreeningAudit(enableScreeningAudit: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_15(ptr, enableScreeningAudit))
    fun get_EnableScreeningAudit(enableScreeningAudit: CValuesRef<*>?): Int = memScoped { get_EnableScreeningAudit(enableScreeningAudit?.getPointer(this)) }
    fun put_EnableScreeningAudit(enableScreeningAudit: Short): Int = checkHresult(abiIFsrmSetting_16(ptr, enableScreeningAudit))
    fun EmailTest(mailTo: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_17(ptr, mailTo))
    fun EmailTest(mailTo: CValuesRef<*>?): Int = memScoped { EmailTest(mailTo?.getPointer(this)) }
    fun SetActionRunLimitInterval(actionType: Int, delayTimeMinutes: Int): Int = checkHresult(abiIFsrmSetting_18(ptr, actionType, delayTimeMinutes))
    fun GetActionRunLimitInterval(actionType: Int, delayTimeMinutes: CPointer<*>?): Int = checkHresult(abiIFsrmSetting_19(ptr, actionType, delayTimeMinutes))
    fun GetActionRunLimitInterval(actionType: Int, delayTimeMinutes: CValuesRef<*>?): Int = memScoped { GetActionRunLimitInterval(actionType, delayTimeMinutes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf411d4fdu, 0x14beu, 0x4260u, 0x8c4003b7c95e608auL)
    }
}

interface IFsrmSettingImpl : windows.win32.system.com.IDispatchImpl {
    fun get_SmtpServer(smtpServer: COpaquePointer?): Int
    fun put_SmtpServer(smtpServer: COpaquePointer?): Int
    fun get_MailFrom(mailFrom: COpaquePointer?): Int
    fun put_MailFrom(mailFrom: COpaquePointer?): Int
    fun get_AdminEmail(adminEmail: COpaquePointer?): Int
    fun put_AdminEmail(adminEmail: COpaquePointer?): Int
    fun get_DisableCommandLine(disableCommandLine: COpaquePointer?): Int
    fun put_DisableCommandLine(disableCommandLine: Short): Int
    fun get_EnableScreeningAudit(enableScreeningAudit: COpaquePointer?): Int
    fun put_EnableScreeningAudit(enableScreeningAudit: Short): Int
    fun EmailTest(mailTo: COpaquePointer?): Int
    fun SetActionRunLimitInterval(actionType: Int, delayTimeMinutes: Int): Int
    fun GetActionRunLimitInterval(actionType: Int, delayTimeMinutes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf411d4fdu, 0x14beu, 0x4260u, 0x8c4003b7c95e608auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf411d4fdu, 0x14beu, 0x4260u, 0x8c4003b7c95e608auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).get_SmtpServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).put_SmtpServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).get_MailFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).put_MailFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).get_AdminEmail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).put_AdminEmail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).get_DisableCommandLine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmSettingImpl).put_DisableCommandLine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).get_EnableScreeningAudit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmSettingImpl).put_EnableScreeningAudit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).EmailTest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFsrmSettingImpl).SetActionRunLimitInterval(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFsrmSettingImpl).GetActionRunLimitInterval(a0, a1) } },
            ))
        }
    }
}

private fun abiIFsrmStorageModuleDefinition_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmStorageModuleDefinition_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmStorageModuleDefinition_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmStorageModuleDefinition_34(self: COpaquePointer?, a0: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFsrmStorageModuleDefinition_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmStorageModuleDefinition_36(self: COpaquePointer?, a0: Short): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IFsrmStorageModuleDefinition(ptr: COpaquePointer) : IFsrmPipelineModuleDefinition(ptr) {
    fun get_Capabilities(capabilities: CPointer<*>?): Int = checkHresult(abiIFsrmStorageModuleDefinition_31(ptr, capabilities))
    fun get_Capabilities(capabilities: CValuesRef<*>?): Int = memScoped { get_Capabilities(capabilities?.getPointer(this)) }
    fun put_Capabilities(capabilities: Int): Int = checkHresult(abiIFsrmStorageModuleDefinition_32(ptr, capabilities))
    fun get_StorageType(storageType: CPointer<*>?): Int = checkHresult(abiIFsrmStorageModuleDefinition_33(ptr, storageType))
    fun get_StorageType(storageType: CValuesRef<*>?): Int = memScoped { get_StorageType(storageType?.getPointer(this)) }
    fun put_StorageType(storageType: Int): Int = checkHresult(abiIFsrmStorageModuleDefinition_34(ptr, storageType))
    fun get_UpdatesFileContent(updatesFileContent: CPointer<*>?): Int = checkHresult(abiIFsrmStorageModuleDefinition_35(ptr, updatesFileContent))
    fun get_UpdatesFileContent(updatesFileContent: CValuesRef<*>?): Int = memScoped { get_UpdatesFileContent(updatesFileContent?.getPointer(this)) }
    fun put_UpdatesFileContent(updatesFileContent: Short): Int = checkHresult(abiIFsrmStorageModuleDefinition_36(ptr, updatesFileContent))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15a81350u, 0x497du, 0x4abau, 0x80e9d4dbcc5521feuL)
    }
}

interface IFsrmStorageModuleDefinitionImpl : IFsrmPipelineModuleDefinitionImpl {
    fun get_Capabilities(capabilities: COpaquePointer?): Int
    fun put_Capabilities(capabilities: Int): Int
    fun get_StorageType(storageType: COpaquePointer?): Int
    fun put_StorageType(storageType: Int): Int
    fun get_UpdatesFileContent(updatesFileContent: COpaquePointer?): Int
    fun put_UpdatesFileContent(updatesFileContent: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15a81350u, 0x497du, 0x4abau, 0x80e9d4dbcc5521feuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15a81350u, 0x497du, 0x4abau, 0x80e9d4dbcc5521feuL), guidOf(0x515c1277u, 0x2c81u, 0x440eu, 0x8fcf367921ed4f59uL), guidOf(0x22bcef93u, 0x4a3fu, 0x4183u, 0x89f92f8b8a628aeeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_ModuleClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_ModuleClsid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Company(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_ModuleType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_NeedsFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_NeedsFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Account(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_SupportedExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_SupportedExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Parameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_Capabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_Capabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_StorageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_StorageType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).get_UpdatesFileContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFsrmStorageModuleDefinitionImpl).put_UpdatesFileContent(a0) } },
            ))
        }
    }
}

private fun abiIFsrmStorageModuleImplementation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmStorageModuleImplementation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFsrmStorageModuleImplementation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFsrmStorageModuleImplementation(ptr: COpaquePointer) : IFsrmPipelineModuleImplementation(ptr) {
    fun UseDefinitions(propertyDefinitions: CPointer<*>?): Int = checkHresult(abiIFsrmStorageModuleImplementation_9(ptr, propertyDefinitions))
    fun UseDefinitions(propertyDefinitions: CValuesRef<*>?): Int = memScoped { UseDefinitions(propertyDefinitions?.getPointer(this)) }
    fun LoadProperties(propertyBag: CPointer<*>?): Int = checkHresult(abiIFsrmStorageModuleImplementation_10(ptr, propertyBag))
    fun LoadProperties(propertyBag: CValuesRef<*>?): Int = memScoped { LoadProperties(propertyBag?.getPointer(this)) }
    fun SaveProperties(propertyBag: CPointer<*>?): Int = checkHresult(abiIFsrmStorageModuleImplementation_11(ptr, propertyBag))
    fun SaveProperties(propertyBag: CValuesRef<*>?): Int = memScoped { SaveProperties(propertyBag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf4a0dau, 0x895au, 0x4e50u, 0x8712a96724bcec64uL)
    }
}

interface IFsrmStorageModuleImplementationImpl : IFsrmPipelineModuleImplementationImpl {
    fun UseDefinitions(propertyDefinitions: COpaquePointer?): Int
    fun LoadProperties(propertyBag: COpaquePointer?): Int
    fun SaveProperties(propertyBag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf4a0dau, 0x895au, 0x4e50u, 0x8712a96724bcec64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf4a0dau, 0x895au, 0x4e50u, 0x8712a96724bcec64uL), guidOf(0xb7907906u, 0x2b02u, 0x4cb5u, 0x84a9fdf54613d6cduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).OnLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).OnUnload() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).UseDefinitions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).LoadProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFsrmStorageModuleImplementationImpl).SaveProperties(a0) } },
            ))
        }
    }
}

