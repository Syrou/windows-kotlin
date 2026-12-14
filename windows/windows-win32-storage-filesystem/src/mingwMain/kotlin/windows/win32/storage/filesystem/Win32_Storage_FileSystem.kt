@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.filesystem

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(422)

const val MAXIMUM_REPARSE_DATA_BUFFER_SIZE: UInt = 0x4000u

const val EA_CONTAINER_NAME: String = "ContainerName"

const val EA_CONTAINER_SIZE: String = "ContainerSize"

const val CLFS_BASELOG_EXTENSION: String = ".blf"

const val CLFS_FLAG_REENTRANT_FILE_SYSTEM: UInt = 0x8u

const val CLFS_FLAG_NON_REENTRANT_FILTER: UInt = 0x10u

const val CLFS_FLAG_REENTRANT_FILTER: UInt = 0x20u

const val CLFS_FLAG_IGNORE_SHARE_ACCESS: UInt = 0x40u

const val CLFS_FLAG_READ_IN_PROGRESS: UInt = 0x80u

const val CLFS_FLAG_MINIFILTER_LEVEL: UInt = 0x100u

const val CLFS_FLAG_HIDDEN_SYSTEM_LOG: UInt = 0x200u

const val CLFS_MARSHALLING_FLAG_NONE: UInt = 0x0u

const val CLFS_MARSHALLING_FLAG_DISABLE_BUFF_INIT: UInt = 0x1u

const val CLFS_FLAG_FILTER_INTERMEDIATE_LEVEL: UInt = 0x10u

const val CLFS_FLAG_FILTER_TOP_LEVEL: UInt = 0x20u

const val CLFS_CONTAINER_STREAM_PREFIX: String = "%BLF%:"

const val CLFS_CONTAINER_RELATIVE_PREFIX: String = "%BLF%\\"

const val TRANSACTION_MANAGER_VOLATILE: UInt = 0x1u

const val TRANSACTION_MANAGER_COMMIT_DEFAULT: UInt = 0x0u

const val TRANSACTION_MANAGER_COMMIT_SYSTEM_VOLUME: UInt = 0x2u

const val TRANSACTION_MANAGER_COMMIT_SYSTEM_HIVES: UInt = 0x4u

const val TRANSACTION_MANAGER_COMMIT_LOWEST: UInt = 0x8u

const val TRANSACTION_MANAGER_CORRUPT_FOR_RECOVERY: UInt = 0x10u

const val TRANSACTION_MANAGER_CORRUPT_FOR_PROGRESS: UInt = 0x20u

const val TRANSACTION_MANAGER_MAXIMUM_OPTION: UInt = 0x3fu

const val TRANSACTION_DO_NOT_PROMOTE: UInt = 0x1u

const val TRANSACTION_MAXIMUM_OPTION: UInt = 0x1u

const val RESOURCE_MANAGER_VOLATILE: UInt = 0x1u

const val RESOURCE_MANAGER_COMMUNICATION: UInt = 0x2u

const val RESOURCE_MANAGER_MAXIMUM_OPTION: UInt = 0x3u

const val CRM_PROTOCOL_EXPLICIT_MARSHAL_ONLY: UInt = 0x1u

const val CRM_PROTOCOL_DYNAMIC_MARSHAL_INFO: UInt = 0x2u

const val CRM_PROTOCOL_MAXIMUM_OPTION: UInt = 0x3u

const val ENLISTMENT_SUPERIOR: UInt = 0x1u

const val ENLISTMENT_MAXIMUM_OPTION: UInt = 0x1u

const val TRANSACTION_NOTIFY_MASK: UInt = 0x3fffffffu

const val TRANSACTION_NOTIFY_PREPREPARE: UInt = 0x1u

const val TRANSACTION_NOTIFY_PREPARE: UInt = 0x2u

const val TRANSACTION_NOTIFY_COMMIT: UInt = 0x4u

const val TRANSACTION_NOTIFY_ROLLBACK: UInt = 0x8u

const val TRANSACTION_NOTIFY_PREPREPARE_COMPLETE: UInt = 0x10u

const val TRANSACTION_NOTIFY_PREPARE_COMPLETE: UInt = 0x20u

const val TRANSACTION_NOTIFY_COMMIT_COMPLETE: UInt = 0x40u

const val TRANSACTION_NOTIFY_ROLLBACK_COMPLETE: UInt = 0x80u

const val TRANSACTION_NOTIFY_RECOVER: UInt = 0x100u

const val TRANSACTION_NOTIFY_SINGLE_PHASE_COMMIT: UInt = 0x200u

const val TRANSACTION_NOTIFY_DELEGATE_COMMIT: UInt = 0x400u

const val TRANSACTION_NOTIFY_RECOVER_QUERY: UInt = 0x800u

const val TRANSACTION_NOTIFY_ENLIST_PREPREPARE: UInt = 0x1000u

const val TRANSACTION_NOTIFY_LAST_RECOVER: UInt = 0x2000u

const val TRANSACTION_NOTIFY_INDOUBT: UInt = 0x4000u

const val TRANSACTION_NOTIFY_PROPAGATE_PULL: UInt = 0x8000u

const val TRANSACTION_NOTIFY_PROPAGATE_PUSH: UInt = 0x10000u

const val TRANSACTION_NOTIFY_MARSHAL: UInt = 0x20000u

const val TRANSACTION_NOTIFY_ENLIST_MASK: UInt = 0x40000u

const val TRANSACTION_NOTIFY_RM_DISCONNECTED: UInt = 0x1000000u

const val TRANSACTION_NOTIFY_TM_ONLINE: UInt = 0x2000000u

const val TRANSACTION_NOTIFY_COMMIT_REQUEST: UInt = 0x4000000u

const val TRANSACTION_NOTIFY_PROMOTE: UInt = 0x8000000u

const val TRANSACTION_NOTIFY_PROMOTE_NEW: UInt = 0x10000000u

const val TRANSACTION_NOTIFY_REQUEST_OUTCOME: UInt = 0x20000000u

const val TRANSACTION_NOTIFY_COMMIT_FINALIZE: UInt = 0x40000000u

const val TRANSACTIONMANAGER_OBJECT_PATH: String = "\\TransactionManager\\"

const val TRANSACTION_OBJECT_PATH: String = "\\Transaction\\"

const val ENLISTMENT_OBJECT_PATH: String = "\\Enlistment\\"

const val RESOURCE_MANAGER_OBJECT_PATH: String = "\\ResourceManager\\"

const val TRANSACTION_NOTIFICATION_TM_ONLINE_FLAG_IS_CLUSTERED: UInt = 0x1u

const val KTM_MARSHAL_BLOB_VERSION_MAJOR: UInt = 0x1u

const val KTM_MARSHAL_BLOB_VERSION_MINOR: UInt = 0x1u

const val MAX_TRANSACTION_DESCRIPTION_LENGTH: UInt = 0x40u

const val MAX_RESOURCEMANAGER_DESCRIPTION_LENGTH: UInt = 0x40u

const val IOCTL_VOLUME_BASE: UInt = 0x56u

const val IOCTL_VOLUME_GET_VOLUME_DISK_EXTENTS: UInt = 0x560000u

const val IOCTL_VOLUME_ONLINE: UInt = 0x56c008u

const val IOCTL_VOLUME_OFFLINE: UInt = 0x56c00cu

const val IOCTL_VOLUME_IS_CLUSTERED: UInt = 0x560030u

const val IOCTL_VOLUME_GET_GPT_ATTRIBUTES: UInt = 0x560038u

const val IOCTL_VOLUME_SUPPORTS_ONLINE_OFFLINE: UInt = 0x560004u

const val IOCTL_VOLUME_IS_OFFLINE: UInt = 0x560010u

const val IOCTL_VOLUME_IS_IO_CAPABLE: UInt = 0x560014u

const val IOCTL_VOLUME_QUERY_FAILOVER_SET: UInt = 0x560018u

const val IOCTL_VOLUME_QUERY_VOLUME_NUMBER: UInt = 0x56001cu

const val IOCTL_VOLUME_LOGICAL_TO_PHYSICAL: UInt = 0x560020u

const val IOCTL_VOLUME_PHYSICAL_TO_LOGICAL: UInt = 0x560024u

const val IOCTL_VOLUME_IS_PARTITION: UInt = 0x560028u

const val IOCTL_VOLUME_READ_PLEX: UInt = 0x56402eu

const val IOCTL_VOLUME_SET_GPT_ATTRIBUTES: UInt = 0x560034u

const val IOCTL_VOLUME_GET_BC_PROPERTIES: UInt = 0x56403cu

const val IOCTL_VOLUME_ALLOCATE_BC_STREAM: UInt = 0x56c040u

const val IOCTL_VOLUME_FREE_BC_STREAM: UInt = 0x56c044u

const val IOCTL_VOLUME_BC_VERSION: UInt = 0x1u

const val IOCTL_VOLUME_IS_DYNAMIC: UInt = 0x560048u

const val IOCTL_VOLUME_PREPARE_FOR_CRITICAL_IO: UInt = 0x56c04cu

const val IOCTL_VOLUME_QUERY_ALLOCATION_HINT: UInt = 0x564052u

const val IOCTL_VOLUME_UPDATE_PROPERTIES: UInt = 0x560054u

const val IOCTL_VOLUME_QUERY_MINIMUM_SHRINK_SIZE: UInt = 0x564058u

const val IOCTL_VOLUME_PREPARE_FOR_SHRINK: UInt = 0x56c05cu

const val IOCTL_VOLUME_IS_CSV: UInt = 0x560060u

const val IOCTL_VOLUME_POST_ONLINE: UInt = 0x56c064u

const val IOCTL_VOLUME_GET_CSVBLOCKCACHE_CALLBACK: UInt = 0x56c068u

const val CSV_BLOCK_CACHE_CALLBACK_VERSION: UInt = 0x1u

const val CSV_BLOCK_AND_FILE_CACHE_CALLBACK_VERSION: UInt = 0x2u

val PARTITION_BASIC_DATA_GUID: CValue<GUID> get() = guidOf(0xebd0a0a2u, 0xb9e5u, 0x4433u, 0x87c068b6b72699c7uL)

val PARTITION_BSP_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x4df9u, 0x45b9u, 0x8e9e2370f006457cuL)

val PARTITION_CLUSTER_GUID: CValue<GUID> get() = guidOf(0xdb97dba9u, 0x840u, 0x4baeu, 0x97f0ffb9a327c7e1uL)

val PARTITION_DPP_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x94cbu, 0x43f0u, 0xa533d73c10cfa57duL)

val PARTITION_ENTRY_UNUSED_GUID: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val PARTITION_LDM_DATA_GUID: CValue<GUID> get() = guidOf(0xaf9b60a0u, 0x1431u, 0x4f62u, 0xbc683311714a69aduL)

val PARTITION_LDM_METADATA_GUID: CValue<GUID> get() = guidOf(0x5808c8aau, 0x7e8fu, 0x42e0u, 0x85d2e1e90434cfb3uL)

val PARTITION_MAIN_OS_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x8f45u, 0x405eu, 0x8a23186d8a4330d3uL)

val PARTITION_MSFT_RECOVERY_GUID: CValue<GUID> get() = guidOf(0xde94bba4u, 0x6d1u, 0x4d40u, 0xa16abfd50179d6acuL)

val PARTITION_MSFT_RESERVED_GUID: CValue<GUID> get() = guidOf(0xe3c9e316u, 0xb5cu, 0x4db8u, 0x817df92df00215aeuL)

val PARTITION_MSFT_SNAPSHOT_GUID: CValue<GUID> get() = guidOf(0xcaddebf1u, 0x4400u, 0x4de8u, 0xb10312117dcf3ccfuL)

val PARTITION_OS_DATA_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x23f2u, 0x44d5u, 0xa83067bbdaa609f9uL)

val PARTITION_PATCH_GUID: CValue<GUID> get() = guidOf(0x8967a686u, 0x96aau, 0x6aa8u, 0x9589a84256541090uL)

val PARTITION_PRE_INSTALLED_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x7fe0u, 0x4196u, 0x9b42427b51643484uL)

val PARTITION_SBL_CACHE_SSD_GUID: CValue<GUID> get() = guidOf(0xeeff8352u, 0xdd2au, 0x44dbu, 0xae83bee1cf7481dcuL)

val PARTITION_SBL_CACHE_SSD_RESERVED_GUID: CValue<GUID> get() = guidOf(0xdcc0c7c1u, 0x55adu, 0x4f17u, 0x9d434bc776e0117euL)

val PARTITION_SBL_CACHE_HDD_GUID: CValue<GUID> get() = guidOf(0x3aaa829u, 0xebfcu, 0x4e7eu, 0xaac9c4d76c63b24buL)

val PARTITION_SERVICING_FILES_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x432eu, 0x4014u, 0xae4c8deaa9c0006auL)

val PARTITION_SERVICING_METADATA_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0xc691u, 0x4a05u, 0xbb4e703dafd229ceuL)

val PARTITION_SERVICING_RESERVE_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0x4b81u, 0x460bu, 0xa319ffb6fe136d14uL)

val PARTITION_SERVICING_STAGING_ROOT_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0xe84du, 0x4e84u, 0xaaf3ecbbbd04b9dfuL)

val PARTITION_SPACES_GUID: CValue<GUID> get() = guidOf(0xe75caf8fu, 0xf680u, 0x4ceeu, 0xafa3b001e56efc2duL)

val PARTITION_SPACES_DATA_GUID: CValue<GUID> get() = guidOf(0xe7addcb4u, 0xdc34u, 0x4539u, 0x9a76ebbd07be6f7euL)

val PARTITION_SYSTEM_GUID: CValue<GUID> get() = guidOf(0xc12a7328u, 0xf81fu, 0x11d2u, 0xba4b00a0c93ec93buL)

val PARTITION_WINDOWS_SYSTEM_GUID: CValue<GUID> get() = guidOf(0x57434f53u, 0xe3e3u, 0x4631u, 0xa5c526d2243873aauL)

const val _FT_TYPES_DEFINITION_: UInt = 0x1u

const val CLFS_MGMT_POLICY_VERSION: UInt = 0x1u

const val LOG_POLICY_OVERWRITE: UInt = 0x1u

const val LOG_POLICY_PERSIST: UInt = 0x2u

const val CLFS_MGMT_CLIENT_REGISTRATION_VERSION: UInt = 0x1u

val CLSID_DiskQuotaControl: CValue<GUID> get() = guidOf(0x7988b571u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)

const val DISKQUOTA_STATE_DISABLED: UInt = 0x0u

const val DISKQUOTA_STATE_TRACK: UInt = 0x1u

const val DISKQUOTA_STATE_ENFORCE: UInt = 0x2u

const val DISKQUOTA_STATE_MASK: UInt = 0x3u

const val DISKQUOTA_FILESTATE_INCOMPLETE: UInt = 0x100u

const val DISKQUOTA_FILESTATE_REBUILDING: UInt = 0x200u

const val DISKQUOTA_FILESTATE_MASK: UInt = 0x300u

const val DISKQUOTA_LOGFLAG_USER_THRESHOLD: UInt = 0x1u

const val DISKQUOTA_LOGFLAG_USER_LIMIT: UInt = 0x2u

const val DISKQUOTA_USER_ACCOUNT_RESOLVED: UInt = 0x0u

const val DISKQUOTA_USER_ACCOUNT_UNAVAILABLE: UInt = 0x1u

const val DISKQUOTA_USER_ACCOUNT_DELETED: UInt = 0x2u

const val DISKQUOTA_USER_ACCOUNT_INVALID: UInt = 0x3u

const val DISKQUOTA_USER_ACCOUNT_UNKNOWN: UInt = 0x4u

const val DISKQUOTA_USER_ACCOUNT_UNRESOLVED: UInt = 0x5u

const val INVALID_FILE_SIZE: UInt = 0xffffffffu

const val INVALID_SET_FILE_POINTER: UInt = 0xffffffffu

const val INVALID_FILE_ATTRIBUTES: UInt = 0xffffffffu

const val SHARE_NETNAME_PARMNUM: UInt = 0x1u

const val SHARE_TYPE_PARMNUM: UInt = 0x3u

const val SHARE_REMARK_PARMNUM: UInt = 0x4u

const val SHARE_PERMISSIONS_PARMNUM: UInt = 0x5u

const val SHARE_MAX_USES_PARMNUM: UInt = 0x6u

const val SHARE_CURRENT_USES_PARMNUM: UInt = 0x7u

const val SHARE_PATH_PARMNUM: UInt = 0x8u

const val SHARE_PASSWD_PARMNUM: UInt = 0x9u

const val SHARE_FILE_SD_PARMNUM: UInt = 0x1f5u

const val SHARE_SERVER_PARMNUM: UInt = 0x1f7u

const val SHARE_QOS_POLICY_PARMNUM: UInt = 0x1f8u

const val SHI1_NUM_ELEMENTS: UInt = 0x4u

const val SHI2_NUM_ELEMENTS: UInt = 0xau

const val STYPE_RESERVED1: UInt = 0x1000000u

const val STYPE_RESERVED2: UInt = 0x2000000u

const val STYPE_RESERVED3: UInt = 0x4000000u

const val STYPE_RESERVED4: UInt = 0x8000000u

const val STYPE_RESERVED5: UInt = 0x100000u

const val STYPE_RESERVED_ALL: UInt = 0x3fffff00u

const val SHI_USES_UNLIMITED: UInt = 0xffffffffu

const val SHI1005_FLAGS_DFS: UInt = 0x1u

const val SHI1005_FLAGS_DFS_ROOT: UInt = 0x2u

const val CSC_MASK_EXT: UInt = 0x2030u

const val CSC_MASK: UInt = 0x30u

const val CSC_CACHE_MANUAL_REINT: UInt = 0x0u

const val CSC_CACHE_AUTO_REINT: UInt = 0x10u

const val CSC_CACHE_VDO: UInt = 0x20u

const val CSC_CACHE_NONE: UInt = 0x30u

const val SHI1005_FLAGS_RESTRICT_EXCLUSIVE_OPENS: UInt = 0x100u

const val SHI1005_FLAGS_FORCE_SHARED_DELETE: UInt = 0x200u

const val SHI1005_FLAGS_ALLOW_NAMESPACE_CACHING: UInt = 0x400u

const val SHI1005_FLAGS_ACCESS_BASED_DIRECTORY_ENUM: UInt = 0x800u

const val SHI1005_FLAGS_FORCE_LEVELII_OPLOCK: UInt = 0x1000u

const val SHI1005_FLAGS_ENABLE_HASH: UInt = 0x2000u

const val SHI1005_FLAGS_ENABLE_CA: UInt = 0x4000u

const val SHI1005_FLAGS_ENCRYPT_DATA: UInt = 0x8000u

const val SHI1005_FLAGS_RESERVED: UInt = 0x10000u

const val SHI1005_FLAGS_DISABLE_CLIENT_BUFFERING: UInt = 0x20000u

const val SHI1005_FLAGS_IDENTITY_REMOTING: UInt = 0x40000u

const val SHI1005_FLAGS_CLUSTER_MANAGED: UInt = 0x80000u

const val SHI1005_FLAGS_COMPRESS_DATA: UInt = 0x100000u

const val SHI1005_FLAGS_ISOLATED_TRANSPORT: UInt = 0x200000u

const val SHI1005_FLAGS_DISABLE_DIRECTORY_HANDLE_LEASING: UInt = 0x400000u

const val SHI1005_FLAGS_DISABLE_CLIENT_METADATA_CACHING: UInt = 0x800000u

const val SESI1_NUM_ELEMENTS: UInt = 0x8u

const val SESI2_NUM_ELEMENTS: UInt = 0x9u

const val STATSOPT_CLR: UInt = 0x1u

const val LZERROR_BADINHANDLE: Int = -1

const val LZERROR_BADOUTHANDLE: Int = -2

const val LZERROR_READ: Int = -3

const val LZERROR_WRITE: Int = -4

const val LZERROR_GLOBALLOC: Int = -5

const val LZERROR_GLOBLOCK: Int = -6

const val LZERROR_BADVALUE: Int = -7

const val LZERROR_UNKNOWNALG: Int = -8

const val NTMS_OBJECTNAME_LENGTH: UInt = 0x40u

const val NTMS_DESCRIPTION_LENGTH: UInt = 0x7fu

const val NTMS_DEVICENAME_LENGTH: UInt = 0x40u

const val NTMS_SERIALNUMBER_LENGTH: UInt = 0x20u

const val NTMS_REVISION_LENGTH: UInt = 0x20u

const val NTMS_BARCODE_LENGTH: UInt = 0x40u

const val NTMS_SEQUENCE_LENGTH: UInt = 0x20u

const val NTMS_VENDORNAME_LENGTH: UInt = 0x80u

const val NTMS_PRODUCTNAME_LENGTH: UInt = 0x80u

const val NTMS_USERNAME_LENGTH: UInt = 0x40u

const val NTMS_APPLICATIONNAME_LENGTH: UInt = 0x40u

const val NTMS_COMPUTERNAME_LENGTH: UInt = 0x40u

const val NTMS_I1_MESSAGE_LENGTH: UInt = 0x7fu

const val NTMS_MESSAGE_LENGTH: UInt = 0x100u

const val NTMS_POOLHIERARCHY_LENGTH: UInt = 0x200u

const val NTMS_OMIDLABELID_LENGTH: UInt = 0xffu

const val NTMS_OMIDLABELTYPE_LENGTH: UInt = 0x40u

const val NTMS_OMIDLABELINFO_LENGTH: UInt = 0x100u

const val NTMS_MAXATTR_LENGTH: UInt = 0x10000u

const val NTMS_MAXATTR_NAMELEN: UInt = 0x20u

const val NTMSMLI_MAXTYPE: UInt = 0x40u

const val NTMSMLI_MAXIDSIZE: UInt = 0x100u

const val NTMSMLI_MAXAPPDESCR: UInt = 0x100u

const val TXF_LOG_RECORD_GENERIC_TYPE_COMMIT: UInt = 0x1u

const val TXF_LOG_RECORD_GENERIC_TYPE_ABORT: UInt = 0x2u

const val TXF_LOG_RECORD_GENERIC_TYPE_PREPARE: UInt = 0x4u

const val TXF_LOG_RECORD_GENERIC_TYPE_DATA: UInt = 0x8u

const val VS_VERSION_INFO: UInt = 0x1u

const val VS_USER_DEFINED: UInt = 0x64u

const val VS_FFI_SIGNATURE: Int = -17890115

const val VS_FFI_STRUCVERSION: Int = 65536

const val VS_FFI_FILEFLAGSMASK: Int = 63

const val WINEFS_SETUSERKEY_SET_CAPABILITIES: UInt = 0x1u

const val EFS_COMPATIBILITY_VERSION_NCRYPT_PROTECTOR: UInt = 0x5u

const val EFS_COMPATIBILITY_VERSION_PFILE_PROTECTOR: UInt = 0x6u

const val EFS_SUBVER_UNKNOWN: UInt = 0x0u

const val EFS_EFS_SUBVER_EFS_CERT: UInt = 0x1u

const val EFS_PFILE_SUBVER_RMS: UInt = 0x2u

const val EFS_PFILE_SUBVER_APPX: UInt = 0x3u

const val MAX_SID_SIZE: UInt = 0x100u

const val EFS_METADATA_ADD_USER: UInt = 0x1u

const val EFS_METADATA_REMOVE_USER: UInt = 0x2u

const val EFS_METADATA_REPLACE_USER: UInt = 0x4u

const val EFS_METADATA_GENERAL_OP: UInt = 0x8u

const val WOF_PROVIDER_WIM: UInt = 0x1u

const val WOF_PROVIDER_FILE: UInt = 0x2u

const val WIM_PROVIDER_HASH_SIZE: UInt = 0x14u

const val WIM_BOOT_OS_WIM: UInt = 0x1u

const val WIM_BOOT_NOT_OS_WIM: UInt = 0x0u

const val WIM_ENTRY_FLAG_NOT_ACTIVE: UInt = 0x1u

const val WIM_ENTRY_FLAG_SUSPENDED: UInt = 0x2u

const val WIM_EXTERNAL_FILE_INFO_FLAG_NOT_ACTIVE: UInt = 0x1u

const val WIM_EXTERNAL_FILE_INFO_FLAG_SUSPENDED: UInt = 0x2u

const val FILE_PROVIDER_COMPRESSION_XPRESS4K: UInt = 0x0u

const val FILE_PROVIDER_COMPRESSION_LZX: UInt = 0x1u

const val FILE_PROVIDER_COMPRESSION_XPRESS8K: UInt = 0x2u

const val FILE_PROVIDER_COMPRESSION_XPRESS16K: UInt = 0x3u

const val COPYFILE2_MESSAGE_COPY_OFFLOAD: Int = 1

const val COPYFILE2_IO_CYCLE_SIZE_MIN: UInt = 0x1000u

const val COPYFILE2_IO_CYCLE_SIZE_MAX: UInt = 0x40000000u

const val COPYFILE2_IO_RATE_MIN: UInt = 0x200u

const val ClfsNullRecord: UByte = 0u

const val ClfsDataRecord: UByte = 1u

const val ClfsRestartRecord: UByte = 2u

const val ClfsClientRecord: UByte = 3u

const val ClsContainerInitializing: UInt = 0x1u

const val ClsContainerInactive: UInt = 0x2u

const val ClsContainerActive: UInt = 0x4u

const val ClsContainerActivePendingDelete: UInt = 0x8u

const val ClsContainerPendingArchive: UInt = 0x10u

const val ClsContainerPendingArchiveAndDelete: UInt = 0x20u

const val ClfsContainerInitializing: UInt = 0x1u

const val ClfsContainerInactive: UInt = 0x2u

const val ClfsContainerActive: UInt = 0x4u

const val ClfsContainerActivePendingDelete: UInt = 0x8u

const val ClfsContainerPendingArchive: UInt = 0x10u

const val ClfsContainerPendingArchiveAndDelete: UInt = 0x20u

const val CLFS_MAX_CONTAINER_INFO: UInt = 0x100u

const val CLFS_SCAN_INIT: UByte = 1u

const val CLFS_SCAN_FORWARD: UByte = 2u

const val CLFS_SCAN_BACKWARD: UByte = 4u

const val CLFS_SCAN_CLOSE: UByte = 8u

const val CLFS_SCAN_INITIALIZED: UByte = 16u

const val CLFS_SCAN_BUFFERED: UByte = 32u

fun SearchPathW(lpPath: CPointer<*>?, lpFileName: CPointer<*>?, lpExtension: CPointer<*>?, nBufferLength: UInt, lpBuffer: CPointer<*>?, lpFilePart: CPointer<*>?): UInt = proc(procs, 0, "KERNEL32.dll", "SearchPathW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpPath), address(lpFileName), address(lpExtension), nBufferLength.toInt(), address(lpBuffer), address(lpFilePart)).toUInt()

fun SearchPathW(lpPath: CValuesRef<*>?, lpFileName: CValuesRef<*>?, lpExtension: CValuesRef<*>?, nBufferLength: UInt, lpBuffer: CValuesRef<*>?, lpFilePart: CValuesRef<*>?): UInt = memScoped { SearchPathW(lpPath?.getPointer(this), lpFileName?.getPointer(this), lpExtension?.getPointer(this), nBufferLength, lpBuffer?.getPointer(this), lpFilePart?.getPointer(this)) }

fun SearchPathA(lpPath: CPointer<*>?, lpFileName: CPointer<*>?, lpExtension: CPointer<*>?, nBufferLength: UInt, lpBuffer: CPointer<*>?, lpFilePart: CPointer<*>?): UInt = proc(procs, 1, "KERNEL32.dll", "SearchPathA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpPath), address(lpFileName), address(lpExtension), nBufferLength.toInt(), address(lpBuffer), address(lpFilePart)).toUInt()

fun SearchPathA(lpPath: CValuesRef<*>?, lpFileName: CValuesRef<*>?, lpExtension: CValuesRef<*>?, nBufferLength: UInt, lpBuffer: CValuesRef<*>?, lpFilePart: CValuesRef<*>?): UInt = memScoped { SearchPathA(lpPath?.getPointer(this), lpFileName?.getPointer(this), lpExtension?.getPointer(this), nBufferLength, lpBuffer?.getPointer(this), lpFilePart?.getPointer(this)) }

fun CompareFileTime(lpFileTime1: CPointer<*>?, lpFileTime2: CPointer<*>?): Int = proc(procs, 2, "KERNEL32.dll", "CompareFileTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileTime1), address(lpFileTime2))

fun CompareFileTime(lpFileTime1: CValuesRef<*>?, lpFileTime2: CValuesRef<*>?): Int = memScoped { CompareFileTime(lpFileTime1?.getPointer(this), lpFileTime2?.getPointer(this)) }

fun CreateDirectoryA(lpPathName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "CreateDirectoryA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpPathName), address(lpSecurityAttributes))

fun CreateDirectoryA(lpPathName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateDirectoryA(lpPathName?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateDirectoryW(lpPathName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 4, "KERNEL32.dll", "CreateDirectoryW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpPathName), address(lpSecurityAttributes))

fun CreateDirectoryW(lpPathName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateDirectoryW(lpPathName?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateFileA(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CPointer<*>?): COpaquePointer? = proc(procs, 5, "KERNEL32.dll", "CreateFileA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwCreationDisposition.toInt(), dwFlagsAndAttributes.toInt(), address(hTemplateFile)).toCPointer<COpaque>()

fun CreateFileA(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileA(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwCreationDisposition, dwFlagsAndAttributes, hTemplateFile?.getPointer(this)) }

fun CreateFileW(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CPointer<*>?): COpaquePointer? = proc(procs, 6, "KERNEL32.dll", "CreateFileW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwCreationDisposition.toInt(), dwFlagsAndAttributes.toInt(), address(hTemplateFile)).toCPointer<COpaque>()

fun CreateFileW(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileW(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwCreationDisposition, dwFlagsAndAttributes, hTemplateFile?.getPointer(this)) }

fun DefineDosDeviceW(dwFlags: UInt, lpDeviceName: CPointer<*>?, lpTargetPath: CPointer<*>?): Int = proc(procs, 7, "KERNEL32.dll", "DefineDosDeviceW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpDeviceName), address(lpTargetPath))

fun DefineDosDeviceW(dwFlags: UInt, lpDeviceName: CValuesRef<*>?, lpTargetPath: CValuesRef<*>?): Int = memScoped { DefineDosDeviceW(dwFlags, lpDeviceName?.getPointer(this), lpTargetPath?.getPointer(this)) }

fun DeleteFileA(lpFileName: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "DeleteFileA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun DeleteFileA(lpFileName: CValuesRef<*>?): Int = memScoped { DeleteFileA(lpFileName?.getPointer(this)) }

fun DeleteFileW(lpFileName: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "DeleteFileW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun DeleteFileW(lpFileName: CValuesRef<*>?): Int = memScoped { DeleteFileW(lpFileName?.getPointer(this)) }

fun DeleteVolumeMountPointW(lpszVolumeMountPoint: CPointer<*>?): Int = proc(procs, 10, "KERNEL32.dll", "DeleteVolumeMountPointW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszVolumeMountPoint))

fun DeleteVolumeMountPointW(lpszVolumeMountPoint: CValuesRef<*>?): Int = memScoped { DeleteVolumeMountPointW(lpszVolumeMountPoint?.getPointer(this)) }

fun FileTimeToLocalFileTime(lpFileTime: CPointer<*>?, lpLocalFileTime: CPointer<*>?): Int = proc(procs, 11, "KERNEL32.dll", "FileTimeToLocalFileTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileTime), address(lpLocalFileTime))

fun FileTimeToLocalFileTime(lpFileTime: CValuesRef<*>?, lpLocalFileTime: CValuesRef<*>?): Int = memScoped { FileTimeToLocalFileTime(lpFileTime?.getPointer(this), lpLocalFileTime?.getPointer(this)) }

fun FindClose(hFindFile: CPointer<*>?): Int = proc(procs, 12, "KERNEL32.dll", "FindClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFindFile))

fun FindClose(hFindFile: CValuesRef<*>?): Int = memScoped { FindClose(hFindFile?.getPointer(this)) }

fun FindCloseChangeNotification(hChangeHandle: CPointer<*>?): Int = proc(procs, 13, "KERNEL32.dll", "FindCloseChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(hChangeHandle))

fun FindCloseChangeNotification(hChangeHandle: CValuesRef<*>?): Int = memScoped { FindCloseChangeNotification(hChangeHandle?.getPointer(this)) }

fun FindFirstChangeNotificationA(lpPathName: CPointer<*>?, bWatchSubtree: Int, dwNotifyFilter: UInt): COpaquePointer? = proc(procs, 14, "KERNEL32.dll", "FindFirstChangeNotificationA").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(lpPathName), bWatchSubtree, dwNotifyFilter.toInt()).toCPointer<COpaque>()

fun FindFirstChangeNotificationA(lpPathName: CValuesRef<*>?, bWatchSubtree: Int, dwNotifyFilter: UInt): COpaquePointer? = memScoped { FindFirstChangeNotificationA(lpPathName?.getPointer(this), bWatchSubtree, dwNotifyFilter) }

fun FindFirstChangeNotificationW(lpPathName: CPointer<*>?, bWatchSubtree: Int, dwNotifyFilter: UInt): COpaquePointer? = proc(procs, 15, "KERNEL32.dll", "FindFirstChangeNotificationW").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(lpPathName), bWatchSubtree, dwNotifyFilter.toInt()).toCPointer<COpaque>()

fun FindFirstChangeNotificationW(lpPathName: CValuesRef<*>?, bWatchSubtree: Int, dwNotifyFilter: UInt): COpaquePointer? = memScoped { FindFirstChangeNotificationW(lpPathName?.getPointer(this), bWatchSubtree, dwNotifyFilter) }

fun FindFirstFileA(lpFileName: CPointer<*>?, lpFindFileData: CPointer<*>?): COpaquePointer? = proc(procs, 16, "KERNEL32.dll", "FindFirstFileA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpFileName), address(lpFindFileData)).toCPointer<COpaque>()

fun FindFirstFileA(lpFileName: CValuesRef<*>?, lpFindFileData: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstFileA(lpFileName?.getPointer(this), lpFindFileData?.getPointer(this)) }

fun FindFirstFileW(lpFileName: CPointer<*>?, lpFindFileData: CPointer<*>?): COpaquePointer? = proc(procs, 17, "KERNEL32.dll", "FindFirstFileW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpFileName), address(lpFindFileData)).toCPointer<COpaque>()

fun FindFirstFileW(lpFileName: CValuesRef<*>?, lpFindFileData: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstFileW(lpFileName?.getPointer(this), lpFindFileData?.getPointer(this)) }

fun FindFirstFileExA(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFindFileData: CPointer<*>?, fSearchOp: Int, lpSearchFilter: CPointer<*>?, dwAdditionalFlags: UInt): COpaquePointer? = proc(procs, 18, "KERNEL32.dll", "FindFirstFileExA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Long>>()!!(address(lpFileName), fInfoLevelId, address(lpFindFileData), fSearchOp, address(lpSearchFilter), dwAdditionalFlags.toInt()).toCPointer<COpaque>()

fun FindFirstFileExA(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFindFileData: CValuesRef<*>?, fSearchOp: Int, lpSearchFilter: CValuesRef<*>?, dwAdditionalFlags: UInt): COpaquePointer? = memScoped { FindFirstFileExA(lpFileName?.getPointer(this), fInfoLevelId, lpFindFileData?.getPointer(this), fSearchOp, lpSearchFilter?.getPointer(this), dwAdditionalFlags) }

fun FindFirstFileExW(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFindFileData: CPointer<*>?, fSearchOp: Int, lpSearchFilter: CPointer<*>?, dwAdditionalFlags: UInt): COpaquePointer? = proc(procs, 19, "KERNEL32.dll", "FindFirstFileExW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Long>>()!!(address(lpFileName), fInfoLevelId, address(lpFindFileData), fSearchOp, address(lpSearchFilter), dwAdditionalFlags.toInt()).toCPointer<COpaque>()

fun FindFirstFileExW(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFindFileData: CValuesRef<*>?, fSearchOp: Int, lpSearchFilter: CValuesRef<*>?, dwAdditionalFlags: UInt): COpaquePointer? = memScoped { FindFirstFileExW(lpFileName?.getPointer(this), fInfoLevelId, lpFindFileData?.getPointer(this), fSearchOp, lpSearchFilter?.getPointer(this), dwAdditionalFlags) }

fun FindFirstVolumeW(lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): COpaquePointer? = proc(procs, 20, "KERNEL32.dll", "FindFirstVolumeW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpszVolumeName), cchBufferLength.toInt()).toCPointer<COpaque>()

fun FindFirstVolumeW(lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): COpaquePointer? = memScoped { FindFirstVolumeW(lpszVolumeName?.getPointer(this), cchBufferLength) }

fun FindNextChangeNotification(hChangeHandle: CPointer<*>?): Int = proc(procs, 21, "KERNEL32.dll", "FindNextChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(address(hChangeHandle))

fun FindNextChangeNotification(hChangeHandle: CValuesRef<*>?): Int = memScoped { FindNextChangeNotification(hChangeHandle?.getPointer(this)) }

fun FindNextFileA(hFindFile: CPointer<*>?, lpFindFileData: CPointer<*>?): Int = proc(procs, 22, "KERNEL32.dll", "FindNextFileA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFindFile), address(lpFindFileData))

fun FindNextFileA(hFindFile: CValuesRef<*>?, lpFindFileData: CValuesRef<*>?): Int = memScoped { FindNextFileA(hFindFile?.getPointer(this), lpFindFileData?.getPointer(this)) }

fun FindNextFileW(hFindFile: CPointer<*>?, lpFindFileData: CPointer<*>?): Int = proc(procs, 23, "KERNEL32.dll", "FindNextFileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFindFile), address(lpFindFileData))

fun FindNextFileW(hFindFile: CValuesRef<*>?, lpFindFileData: CValuesRef<*>?): Int = memScoped { FindNextFileW(hFindFile?.getPointer(this), lpFindFileData?.getPointer(this)) }

fun FindNextVolumeW(hFindVolume: CPointer<*>?, lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 24, "KERNEL32.dll", "FindNextVolumeW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hFindVolume), address(lpszVolumeName), cchBufferLength.toInt())

fun FindNextVolumeW(hFindVolume: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { FindNextVolumeW(hFindVolume?.getPointer(this), lpszVolumeName?.getPointer(this), cchBufferLength) }

fun FindVolumeClose(hFindVolume: CPointer<*>?): Int = proc(procs, 25, "KERNEL32.dll", "FindVolumeClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFindVolume))

fun FindVolumeClose(hFindVolume: CValuesRef<*>?): Int = memScoped { FindVolumeClose(hFindVolume?.getPointer(this)) }

fun FlushFileBuffers(hFile: CPointer<*>?): Int = proc(procs, 26, "KERNEL32.dll", "FlushFileBuffers").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile))

fun FlushFileBuffers(hFile: CValuesRef<*>?): Int = memScoped { FlushFileBuffers(hFile?.getPointer(this)) }

fun GetDiskFreeSpaceA(lpRootPathName: CPointer<*>?, lpSectorsPerCluster: CPointer<*>?, lpBytesPerSector: CPointer<*>?, lpNumberOfFreeClusters: CPointer<*>?, lpTotalNumberOfClusters: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "GetDiskFreeSpaceA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpRootPathName), address(lpSectorsPerCluster), address(lpBytesPerSector), address(lpNumberOfFreeClusters), address(lpTotalNumberOfClusters))

fun GetDiskFreeSpaceA(lpRootPathName: CValuesRef<*>?, lpSectorsPerCluster: CValuesRef<*>?, lpBytesPerSector: CValuesRef<*>?, lpNumberOfFreeClusters: CValuesRef<*>?, lpTotalNumberOfClusters: CValuesRef<*>?): Int = memScoped { GetDiskFreeSpaceA(lpRootPathName?.getPointer(this), lpSectorsPerCluster?.getPointer(this), lpBytesPerSector?.getPointer(this), lpNumberOfFreeClusters?.getPointer(this), lpTotalNumberOfClusters?.getPointer(this)) }

fun GetDiskFreeSpaceW(lpRootPathName: CPointer<*>?, lpSectorsPerCluster: CPointer<*>?, lpBytesPerSector: CPointer<*>?, lpNumberOfFreeClusters: CPointer<*>?, lpTotalNumberOfClusters: CPointer<*>?): Int = proc(procs, 28, "KERNEL32.dll", "GetDiskFreeSpaceW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpRootPathName), address(lpSectorsPerCluster), address(lpBytesPerSector), address(lpNumberOfFreeClusters), address(lpTotalNumberOfClusters))

fun GetDiskFreeSpaceW(lpRootPathName: CValuesRef<*>?, lpSectorsPerCluster: CValuesRef<*>?, lpBytesPerSector: CValuesRef<*>?, lpNumberOfFreeClusters: CValuesRef<*>?, lpTotalNumberOfClusters: CValuesRef<*>?): Int = memScoped { GetDiskFreeSpaceW(lpRootPathName?.getPointer(this), lpSectorsPerCluster?.getPointer(this), lpBytesPerSector?.getPointer(this), lpNumberOfFreeClusters?.getPointer(this), lpTotalNumberOfClusters?.getPointer(this)) }

fun GetDiskFreeSpaceExA(lpDirectoryName: CPointer<*>?, lpFreeBytesAvailableToCaller: CPointer<*>?, lpTotalNumberOfBytes: CPointer<*>?, lpTotalNumberOfFreeBytes: CPointer<*>?): Int = proc(procs, 29, "KERNEL32.dll", "GetDiskFreeSpaceExA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpDirectoryName), address(lpFreeBytesAvailableToCaller), address(lpTotalNumberOfBytes), address(lpTotalNumberOfFreeBytes))

fun GetDiskFreeSpaceExA(lpDirectoryName: CValuesRef<*>?, lpFreeBytesAvailableToCaller: CValuesRef<*>?, lpTotalNumberOfBytes: CValuesRef<*>?, lpTotalNumberOfFreeBytes: CValuesRef<*>?): Int = memScoped { GetDiskFreeSpaceExA(lpDirectoryName?.getPointer(this), lpFreeBytesAvailableToCaller?.getPointer(this), lpTotalNumberOfBytes?.getPointer(this), lpTotalNumberOfFreeBytes?.getPointer(this)) }

fun GetDiskFreeSpaceExW(lpDirectoryName: CPointer<*>?, lpFreeBytesAvailableToCaller: CPointer<*>?, lpTotalNumberOfBytes: CPointer<*>?, lpTotalNumberOfFreeBytes: CPointer<*>?): Int = proc(procs, 30, "KERNEL32.dll", "GetDiskFreeSpaceExW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpDirectoryName), address(lpFreeBytesAvailableToCaller), address(lpTotalNumberOfBytes), address(lpTotalNumberOfFreeBytes))

fun GetDiskFreeSpaceExW(lpDirectoryName: CValuesRef<*>?, lpFreeBytesAvailableToCaller: CValuesRef<*>?, lpTotalNumberOfBytes: CValuesRef<*>?, lpTotalNumberOfFreeBytes: CValuesRef<*>?): Int = memScoped { GetDiskFreeSpaceExW(lpDirectoryName?.getPointer(this), lpFreeBytesAvailableToCaller?.getPointer(this), lpTotalNumberOfBytes?.getPointer(this), lpTotalNumberOfFreeBytes?.getPointer(this)) }

fun GetDiskSpaceInformationA(rootPath: CPointer<*>?, diskSpaceInfo: CPointer<*>?): Int = proc(procs, 31, "KERNEL32.dll", "GetDiskSpaceInformationA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rootPath), address(diskSpaceInfo))

fun GetDiskSpaceInformationA(rootPath: CValuesRef<*>?, diskSpaceInfo: CValuesRef<*>?): Int = memScoped { GetDiskSpaceInformationA(rootPath?.getPointer(this), diskSpaceInfo?.getPointer(this)) }

fun GetDiskSpaceInformationW(rootPath: CPointer<*>?, diskSpaceInfo: CPointer<*>?): Int = proc(procs, 32, "KERNEL32.dll", "GetDiskSpaceInformationW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rootPath), address(diskSpaceInfo))

fun GetDiskSpaceInformationW(rootPath: CValuesRef<*>?, diskSpaceInfo: CValuesRef<*>?): Int = memScoped { GetDiskSpaceInformationW(rootPath?.getPointer(this), diskSpaceInfo?.getPointer(this)) }

fun GetDriveTypeA(lpRootPathName: CPointer<*>?): UInt = proc(procs, 33, "KERNEL32.dll", "GetDriveTypeA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpRootPathName)).toUInt()

fun GetDriveTypeA(lpRootPathName: CValuesRef<*>?): UInt = memScoped { GetDriveTypeA(lpRootPathName?.getPointer(this)) }

fun GetDriveTypeW(lpRootPathName: CPointer<*>?): UInt = proc(procs, 34, "KERNEL32.dll", "GetDriveTypeW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpRootPathName)).toUInt()

fun GetDriveTypeW(lpRootPathName: CValuesRef<*>?): UInt = memScoped { GetDriveTypeW(lpRootPathName?.getPointer(this)) }

fun GetFileAttributesA(lpFileName: CPointer<*>?): UInt = proc(procs, 35, "KERNEL32.dll", "GetFileAttributesA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName)).toUInt()

fun GetFileAttributesA(lpFileName: CValuesRef<*>?): UInt = memScoped { GetFileAttributesA(lpFileName?.getPointer(this)) }

fun GetFileAttributesW(lpFileName: CPointer<*>?): UInt = proc(procs, 36, "KERNEL32.dll", "GetFileAttributesW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName)).toUInt()

fun GetFileAttributesW(lpFileName: CValuesRef<*>?): UInt = memScoped { GetFileAttributesW(lpFileName?.getPointer(this)) }

fun GetFileAttributesExA(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFileInformation: CPointer<*>?): Int = proc(procs, 37, "KERNEL32.dll", "GetFileAttributesExA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), fInfoLevelId, address(lpFileInformation))

fun GetFileAttributesExA(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFileInformation: CValuesRef<*>?): Int = memScoped { GetFileAttributesExA(lpFileName?.getPointer(this), fInfoLevelId, lpFileInformation?.getPointer(this)) }

fun GetFileAttributesExW(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFileInformation: CPointer<*>?): Int = proc(procs, 38, "KERNEL32.dll", "GetFileAttributesExW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), fInfoLevelId, address(lpFileInformation))

fun GetFileAttributesExW(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFileInformation: CValuesRef<*>?): Int = memScoped { GetFileAttributesExW(lpFileName?.getPointer(this), fInfoLevelId, lpFileInformation?.getPointer(this)) }

fun GetFileInformationByHandle(hFile: CPointer<*>?, lpFileInformation: CPointer<*>?): Int = proc(procs, 39, "KERNEL32.dll", "GetFileInformationByHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpFileInformation))

fun GetFileInformationByHandle(hFile: CValuesRef<*>?, lpFileInformation: CValuesRef<*>?): Int = memScoped { GetFileInformationByHandle(hFile?.getPointer(this), lpFileInformation?.getPointer(this)) }

fun GetFileSize(hFile: CPointer<*>?, lpFileSizeHigh: CPointer<*>?): UInt = proc(procs, 40, "KERNEL32.dll", "GetFileSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpFileSizeHigh)).toUInt()

fun GetFileSize(hFile: CValuesRef<*>?, lpFileSizeHigh: CValuesRef<*>?): UInt = memScoped { GetFileSize(hFile?.getPointer(this), lpFileSizeHigh?.getPointer(this)) }

fun GetFileSizeEx(hFile: CPointer<*>?, lpFileSize: CPointer<*>?): Int = proc(procs, 41, "KERNEL32.dll", "GetFileSizeEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpFileSize))

fun GetFileSizeEx(hFile: CValuesRef<*>?, lpFileSize: CValuesRef<*>?): Int = memScoped { GetFileSizeEx(hFile?.getPointer(this), lpFileSize?.getPointer(this)) }

fun GetFileType(hFile: CPointer<*>?): UInt = proc(procs, 42, "KERNEL32.dll", "GetFileType").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile)).toUInt()

fun GetFileType(hFile: CValuesRef<*>?): UInt = memScoped { GetFileType(hFile?.getPointer(this)) }

fun GetFinalPathNameByHandleA(hFile: CPointer<*>?, lpszFilePath: CPointer<*>?, cchFilePath: UInt, dwFlags: UInt): UInt = proc(procs, 43, "KERNEL32.dll", "GetFinalPathNameByHandleA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hFile), address(lpszFilePath), cchFilePath.toInt(), dwFlags.toInt()).toUInt()

fun GetFinalPathNameByHandleA(hFile: CValuesRef<*>?, lpszFilePath: CValuesRef<*>?, cchFilePath: UInt, dwFlags: UInt): UInt = memScoped { GetFinalPathNameByHandleA(hFile?.getPointer(this), lpszFilePath?.getPointer(this), cchFilePath, dwFlags) }

fun GetFinalPathNameByHandleW(hFile: CPointer<*>?, lpszFilePath: CPointer<*>?, cchFilePath: UInt, dwFlags: UInt): UInt = proc(procs, 44, "KERNEL32.dll", "GetFinalPathNameByHandleW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hFile), address(lpszFilePath), cchFilePath.toInt(), dwFlags.toInt()).toUInt()

fun GetFinalPathNameByHandleW(hFile: CValuesRef<*>?, lpszFilePath: CValuesRef<*>?, cchFilePath: UInt, dwFlags: UInt): UInt = memScoped { GetFinalPathNameByHandleW(hFile?.getPointer(this), lpszFilePath?.getPointer(this), cchFilePath, dwFlags) }

fun GetFileTime(hFile: CPointer<*>?, lpCreationTime: CPointer<*>?, lpLastAccessTime: CPointer<*>?, lpLastWriteTime: CPointer<*>?): Int = proc(procs, 45, "KERNEL32.dll", "GetFileTime").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hFile), address(lpCreationTime), address(lpLastAccessTime), address(lpLastWriteTime))

fun GetFileTime(hFile: CValuesRef<*>?, lpCreationTime: CValuesRef<*>?, lpLastAccessTime: CValuesRef<*>?, lpLastWriteTime: CValuesRef<*>?): Int = memScoped { GetFileTime(hFile?.getPointer(this), lpCreationTime?.getPointer(this), lpLastAccessTime?.getPointer(this), lpLastWriteTime?.getPointer(this)) }

fun GetFullPathNameW(lpFileName: CPointer<*>?, nBufferLength: UInt, lpBuffer: CPointer<*>?, lpFilePart: CPointer<*>?): UInt = proc(procs, 46, "KERNEL32.dll", "GetFullPathNameW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpFileName), nBufferLength.toInt(), address(lpBuffer), address(lpFilePart)).toUInt()

fun GetFullPathNameW(lpFileName: CValuesRef<*>?, nBufferLength: UInt, lpBuffer: CValuesRef<*>?, lpFilePart: CValuesRef<*>?): UInt = memScoped { GetFullPathNameW(lpFileName?.getPointer(this), nBufferLength, lpBuffer?.getPointer(this), lpFilePart?.getPointer(this)) }

fun GetFullPathNameA(lpFileName: CPointer<*>?, nBufferLength: UInt, lpBuffer: CPointer<*>?, lpFilePart: CPointer<*>?): UInt = proc(procs, 47, "KERNEL32.dll", "GetFullPathNameA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpFileName), nBufferLength.toInt(), address(lpBuffer), address(lpFilePart)).toUInt()

fun GetFullPathNameA(lpFileName: CValuesRef<*>?, nBufferLength: UInt, lpBuffer: CValuesRef<*>?, lpFilePart: CValuesRef<*>?): UInt = memScoped { GetFullPathNameA(lpFileName?.getPointer(this), nBufferLength, lpBuffer?.getPointer(this), lpFilePart?.getPointer(this)) }

fun GetLogicalDrives(): UInt = proc(procs, 48, "KERNEL32.dll", "GetLogicalDrives").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetLogicalDriveStringsW(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 49, "KERNEL32.dll", "GetLogicalDriveStringsW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetLogicalDriveStringsW(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetLogicalDriveStringsW(nBufferLength, lpBuffer?.getPointer(this)) }

fun GetLongPathNameA(lpszShortPath: CPointer<*>?, lpszLongPath: CPointer<*>?, cchBuffer: UInt): UInt = proc(procs, 50, "KERNEL32.dll", "GetLongPathNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszShortPath), address(lpszLongPath), cchBuffer.toInt()).toUInt()

fun GetLongPathNameA(lpszShortPath: CValuesRef<*>?, lpszLongPath: CValuesRef<*>?, cchBuffer: UInt): UInt = memScoped { GetLongPathNameA(lpszShortPath?.getPointer(this), lpszLongPath?.getPointer(this), cchBuffer) }

fun GetLongPathNameW(lpszShortPath: CPointer<*>?, lpszLongPath: CPointer<*>?, cchBuffer: UInt): UInt = proc(procs, 51, "KERNEL32.dll", "GetLongPathNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszShortPath), address(lpszLongPath), cchBuffer.toInt()).toUInt()

fun GetLongPathNameW(lpszShortPath: CValuesRef<*>?, lpszLongPath: CValuesRef<*>?, cchBuffer: UInt): UInt = memScoped { GetLongPathNameW(lpszShortPath?.getPointer(this), lpszLongPath?.getPointer(this), cchBuffer) }

fun AreShortNamesEnabled(Handle: CPointer<*>?, Enabled: CPointer<*>?): Int = proc(procs, 52, "KERNEL32.dll", "AreShortNamesEnabled").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Handle), address(Enabled))

fun AreShortNamesEnabled(Handle: CValuesRef<*>?, Enabled: CValuesRef<*>?): Int = memScoped { AreShortNamesEnabled(Handle?.getPointer(this), Enabled?.getPointer(this)) }

fun GetShortPathNameW(lpszLongPath: CPointer<*>?, lpszShortPath: CPointer<*>?, cchBuffer: UInt): UInt = proc(procs, 53, "KERNEL32.dll", "GetShortPathNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszLongPath), address(lpszShortPath), cchBuffer.toInt()).toUInt()

fun GetShortPathNameW(lpszLongPath: CValuesRef<*>?, lpszShortPath: CValuesRef<*>?, cchBuffer: UInt): UInt = memScoped { GetShortPathNameW(lpszLongPath?.getPointer(this), lpszShortPath?.getPointer(this), cchBuffer) }

fun GetTempFileNameW(lpPathName: CPointer<*>?, lpPrefixString: CPointer<*>?, uUnique: UInt, lpTempFileName: CPointer<*>?): UInt = proc(procs, 54, "KERNEL32.dll", "GetTempFileNameW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpPathName), address(lpPrefixString), uUnique.toInt(), address(lpTempFileName)).toUInt()

fun GetTempFileNameW(lpPathName: CValuesRef<*>?, lpPrefixString: CValuesRef<*>?, uUnique: UInt, lpTempFileName: CValuesRef<*>?): UInt = memScoped { GetTempFileNameW(lpPathName?.getPointer(this), lpPrefixString?.getPointer(this), uUnique, lpTempFileName?.getPointer(this)) }

fun GetVolumeInformationByHandleW(hFile: CPointer<*>?, lpVolumeNameBuffer: CPointer<*>?, nVolumeNameSize: UInt, lpVolumeSerialNumber: CPointer<*>?, lpMaximumComponentLength: CPointer<*>?, lpFileSystemFlags: CPointer<*>?, lpFileSystemNameBuffer: CPointer<*>?, nFileSystemNameSize: UInt): Int = proc(procs, 55, "KERNEL32.dll", "GetVolumeInformationByHandleW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(hFile), address(lpVolumeNameBuffer), nVolumeNameSize.toInt(), address(lpVolumeSerialNumber), address(lpMaximumComponentLength), address(lpFileSystemFlags), address(lpFileSystemNameBuffer), nFileSystemNameSize.toInt())

fun GetVolumeInformationByHandleW(hFile: CValuesRef<*>?, lpVolumeNameBuffer: CValuesRef<*>?, nVolumeNameSize: UInt, lpVolumeSerialNumber: CValuesRef<*>?, lpMaximumComponentLength: CValuesRef<*>?, lpFileSystemFlags: CValuesRef<*>?, lpFileSystemNameBuffer: CValuesRef<*>?, nFileSystemNameSize: UInt): Int = memScoped { GetVolumeInformationByHandleW(hFile?.getPointer(this), lpVolumeNameBuffer?.getPointer(this), nVolumeNameSize, lpVolumeSerialNumber?.getPointer(this), lpMaximumComponentLength?.getPointer(this), lpFileSystemFlags?.getPointer(this), lpFileSystemNameBuffer?.getPointer(this), nFileSystemNameSize) }

fun GetVolumeInformationW(lpRootPathName: CPointer<*>?, lpVolumeNameBuffer: CPointer<*>?, nVolumeNameSize: UInt, lpVolumeSerialNumber: CPointer<*>?, lpMaximumComponentLength: CPointer<*>?, lpFileSystemFlags: CPointer<*>?, lpFileSystemNameBuffer: CPointer<*>?, nFileSystemNameSize: UInt): Int = proc(procs, 56, "KERNEL32.dll", "GetVolumeInformationW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(lpRootPathName), address(lpVolumeNameBuffer), nVolumeNameSize.toInt(), address(lpVolumeSerialNumber), address(lpMaximumComponentLength), address(lpFileSystemFlags), address(lpFileSystemNameBuffer), nFileSystemNameSize.toInt())

fun GetVolumeInformationW(lpRootPathName: CValuesRef<*>?, lpVolumeNameBuffer: CValuesRef<*>?, nVolumeNameSize: UInt, lpVolumeSerialNumber: CValuesRef<*>?, lpMaximumComponentLength: CValuesRef<*>?, lpFileSystemFlags: CValuesRef<*>?, lpFileSystemNameBuffer: CValuesRef<*>?, nFileSystemNameSize: UInt): Int = memScoped { GetVolumeInformationW(lpRootPathName?.getPointer(this), lpVolumeNameBuffer?.getPointer(this), nVolumeNameSize, lpVolumeSerialNumber?.getPointer(this), lpMaximumComponentLength?.getPointer(this), lpFileSystemFlags?.getPointer(this), lpFileSystemNameBuffer?.getPointer(this), nFileSystemNameSize) }

fun GetVolumePathNameW(lpszFileName: CPointer<*>?, lpszVolumePathName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 57, "KERNEL32.dll", "GetVolumePathNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszFileName), address(lpszVolumePathName), cchBufferLength.toInt())

fun GetVolumePathNameW(lpszFileName: CValuesRef<*>?, lpszVolumePathName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { GetVolumePathNameW(lpszFileName?.getPointer(this), lpszVolumePathName?.getPointer(this), cchBufferLength) }

fun LocalFileTimeToFileTime(lpLocalFileTime: CPointer<*>?, lpFileTime: CPointer<*>?): Int = proc(procs, 58, "KERNEL32.dll", "LocalFileTimeToFileTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpLocalFileTime), address(lpFileTime))

fun LocalFileTimeToFileTime(lpLocalFileTime: CValuesRef<*>?, lpFileTime: CValuesRef<*>?): Int = memScoped { LocalFileTimeToFileTime(lpLocalFileTime?.getPointer(this), lpFileTime?.getPointer(this)) }

fun LockFile(hFile: CPointer<*>?, dwFileOffsetLow: UInt, dwFileOffsetHigh: UInt, nNumberOfBytesToLockLow: UInt, nNumberOfBytesToLockHigh: UInt): Int = proc(procs, 59, "KERNEL32.dll", "LockFile").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hFile), dwFileOffsetLow.toInt(), dwFileOffsetHigh.toInt(), nNumberOfBytesToLockLow.toInt(), nNumberOfBytesToLockHigh.toInt())

fun LockFile(hFile: CValuesRef<*>?, dwFileOffsetLow: UInt, dwFileOffsetHigh: UInt, nNumberOfBytesToLockLow: UInt, nNumberOfBytesToLockHigh: UInt): Int = memScoped { LockFile(hFile?.getPointer(this), dwFileOffsetLow, dwFileOffsetHigh, nNumberOfBytesToLockLow, nNumberOfBytesToLockHigh) }

fun LockFileEx(hFile: CPointer<*>?, dwFlags: UInt, dwReserved: UInt, nNumberOfBytesToLockLow: UInt, nNumberOfBytesToLockHigh: UInt, lpOverlapped: CPointer<*>?): Int = proc(procs, 60, "KERNEL32.dll", "LockFileEx").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(hFile), dwFlags.toInt(), dwReserved.toInt(), nNumberOfBytesToLockLow.toInt(), nNumberOfBytesToLockHigh.toInt(), address(lpOverlapped))

fun LockFileEx(hFile: CValuesRef<*>?, dwFlags: UInt, dwReserved: UInt, nNumberOfBytesToLockLow: UInt, nNumberOfBytesToLockHigh: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { LockFileEx(hFile?.getPointer(this), dwFlags, dwReserved, nNumberOfBytesToLockLow, nNumberOfBytesToLockHigh, lpOverlapped?.getPointer(this)) }

fun QueryDosDeviceW(lpDeviceName: CPointer<*>?, lpTargetPath: CPointer<*>?, ucchMax: UInt): UInt = proc(procs, 61, "KERNEL32.dll", "QueryDosDeviceW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpDeviceName), address(lpTargetPath), ucchMax.toInt()).toUInt()

fun QueryDosDeviceW(lpDeviceName: CValuesRef<*>?, lpTargetPath: CValuesRef<*>?, ucchMax: UInt): UInt = memScoped { QueryDosDeviceW(lpDeviceName?.getPointer(this), lpTargetPath?.getPointer(this), ucchMax) }

fun ReadFile(hFile: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfBytesToRead: UInt, lpNumberOfBytesRead: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 62, "KERNEL32.dll", "ReadFile").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hFile), address(lpBuffer), nNumberOfBytesToRead.toInt(), address(lpNumberOfBytesRead), address(lpOverlapped))

fun ReadFile(hFile: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfBytesToRead: UInt, lpNumberOfBytesRead: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { ReadFile(hFile?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfBytesToRead, lpNumberOfBytesRead?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun ReadFileEx(hFile: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfBytesToRead: UInt, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 63, "KERNEL32.dll", "ReadFileEx").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hFile), address(lpBuffer), nNumberOfBytesToRead.toInt(), address(lpOverlapped), address(lpCompletionRoutine))

fun ReadFileEx(hFile: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfBytesToRead: UInt, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { ReadFileEx(hFile?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfBytesToRead, lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun ReadFileScatter(hFile: CPointer<*>?, aSegmentArray: CPointer<*>?, nNumberOfBytesToRead: UInt, lpReserved: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 64, "KERNEL32.dll", "ReadFileScatter").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hFile), address(aSegmentArray), nNumberOfBytesToRead.toInt(), address(lpReserved), address(lpOverlapped))

fun ReadFileScatter(hFile: CValuesRef<*>?, aSegmentArray: CValuesRef<*>?, nNumberOfBytesToRead: UInt, lpReserved: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { ReadFileScatter(hFile?.getPointer(this), aSegmentArray?.getPointer(this), nNumberOfBytesToRead, lpReserved?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun RemoveDirectoryA(lpPathName: CPointer<*>?): Int = proc(procs, 65, "KERNEL32.dll", "RemoveDirectoryA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun RemoveDirectoryA(lpPathName: CValuesRef<*>?): Int = memScoped { RemoveDirectoryA(lpPathName?.getPointer(this)) }

fun RemoveDirectoryW(lpPathName: CPointer<*>?): Int = proc(procs, 66, "KERNEL32.dll", "RemoveDirectoryW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun RemoveDirectoryW(lpPathName: CValuesRef<*>?): Int = memScoped { RemoveDirectoryW(lpPathName?.getPointer(this)) }

fun SetEndOfFile(hFile: CPointer<*>?): Int = proc(procs, 67, "KERNEL32.dll", "SetEndOfFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFile))

fun SetEndOfFile(hFile: CValuesRef<*>?): Int = memScoped { SetEndOfFile(hFile?.getPointer(this)) }

fun SetFileAttributesA(lpFileName: CPointer<*>?, dwFileAttributes: UInt): Int = proc(procs, 68, "KERNEL32.dll", "SetFileAttributesA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), dwFileAttributes.toInt())

fun SetFileAttributesA(lpFileName: CValuesRef<*>?, dwFileAttributes: UInt): Int = memScoped { SetFileAttributesA(lpFileName?.getPointer(this), dwFileAttributes) }

fun SetFileAttributesW(lpFileName: CPointer<*>?, dwFileAttributes: UInt): Int = proc(procs, 69, "KERNEL32.dll", "SetFileAttributesW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), dwFileAttributes.toInt())

fun SetFileAttributesW(lpFileName: CValuesRef<*>?, dwFileAttributes: UInt): Int = memScoped { SetFileAttributesW(lpFileName?.getPointer(this), dwFileAttributes) }

fun SetFileInformationByHandle(hFile: CPointer<*>?, FileInformationClass: Int, lpFileInformation: CPointer<*>?, dwBufferSize: UInt): Int = proc(procs, 70, "KERNEL32.dll", "SetFileInformationByHandle").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hFile), FileInformationClass, address(lpFileInformation), dwBufferSize.toInt())

fun SetFileInformationByHandle(hFile: CValuesRef<*>?, FileInformationClass: Int, lpFileInformation: CValuesRef<*>?, dwBufferSize: UInt): Int = memScoped { SetFileInformationByHandle(hFile?.getPointer(this), FileInformationClass, lpFileInformation?.getPointer(this), dwBufferSize) }

fun SetFilePointer(hFile: CPointer<*>?, lDistanceToMove: Int, lpDistanceToMoveHigh: CPointer<*>?, dwMoveMethod: UInt): UInt = proc(procs, 71, "KERNEL32.dll", "SetFilePointer").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hFile), lDistanceToMove, address(lpDistanceToMoveHigh), dwMoveMethod.toInt()).toUInt()

fun SetFilePointer(hFile: CValuesRef<*>?, lDistanceToMove: Int, lpDistanceToMoveHigh: CValuesRef<*>?, dwMoveMethod: UInt): UInt = memScoped { SetFilePointer(hFile?.getPointer(this), lDistanceToMove, lpDistanceToMoveHigh?.getPointer(this), dwMoveMethod) }

fun SetFilePointerEx(hFile: CPointer<*>?, liDistanceToMove: Long, lpNewFilePointer: CPointer<*>?, dwMoveMethod: UInt): Int = proc(procs, 72, "KERNEL32.dll", "SetFilePointerEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hFile), liDistanceToMove, address(lpNewFilePointer), dwMoveMethod.toInt())

fun SetFilePointerEx(hFile: CValuesRef<*>?, liDistanceToMove: Long, lpNewFilePointer: CValuesRef<*>?, dwMoveMethod: UInt): Int = memScoped { SetFilePointerEx(hFile?.getPointer(this), liDistanceToMove, lpNewFilePointer?.getPointer(this), dwMoveMethod) }

fun SetFileTime(hFile: CPointer<*>?, lpCreationTime: CPointer<*>?, lpLastAccessTime: CPointer<*>?, lpLastWriteTime: CPointer<*>?): Int = proc(procs, 73, "KERNEL32.dll", "SetFileTime").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hFile), address(lpCreationTime), address(lpLastAccessTime), address(lpLastWriteTime))

fun SetFileTime(hFile: CValuesRef<*>?, lpCreationTime: CValuesRef<*>?, lpLastAccessTime: CValuesRef<*>?, lpLastWriteTime: CValuesRef<*>?): Int = memScoped { SetFileTime(hFile?.getPointer(this), lpCreationTime?.getPointer(this), lpLastAccessTime?.getPointer(this), lpLastWriteTime?.getPointer(this)) }

fun SetFileValidData(hFile: CPointer<*>?, ValidDataLength: Long): Int = proc(procs, 74, "KERNEL32.dll", "SetFileValidData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), ValidDataLength)

fun SetFileValidData(hFile: CValuesRef<*>?, ValidDataLength: Long): Int = memScoped { SetFileValidData(hFile?.getPointer(this), ValidDataLength) }

fun UnlockFile(hFile: CPointer<*>?, dwFileOffsetLow: UInt, dwFileOffsetHigh: UInt, nNumberOfBytesToUnlockLow: UInt, nNumberOfBytesToUnlockHigh: UInt): Int = proc(procs, 75, "KERNEL32.dll", "UnlockFile").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hFile), dwFileOffsetLow.toInt(), dwFileOffsetHigh.toInt(), nNumberOfBytesToUnlockLow.toInt(), nNumberOfBytesToUnlockHigh.toInt())

fun UnlockFile(hFile: CValuesRef<*>?, dwFileOffsetLow: UInt, dwFileOffsetHigh: UInt, nNumberOfBytesToUnlockLow: UInt, nNumberOfBytesToUnlockHigh: UInt): Int = memScoped { UnlockFile(hFile?.getPointer(this), dwFileOffsetLow, dwFileOffsetHigh, nNumberOfBytesToUnlockLow, nNumberOfBytesToUnlockHigh) }

fun UnlockFileEx(hFile: CPointer<*>?, dwReserved: UInt, nNumberOfBytesToUnlockLow: UInt, nNumberOfBytesToUnlockHigh: UInt, lpOverlapped: CPointer<*>?): Int = proc(procs, 76, "KERNEL32.dll", "UnlockFileEx").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(hFile), dwReserved.toInt(), nNumberOfBytesToUnlockLow.toInt(), nNumberOfBytesToUnlockHigh.toInt(), address(lpOverlapped))

fun UnlockFileEx(hFile: CValuesRef<*>?, dwReserved: UInt, nNumberOfBytesToUnlockLow: UInt, nNumberOfBytesToUnlockHigh: UInt, lpOverlapped: CValuesRef<*>?): Int = memScoped { UnlockFileEx(hFile?.getPointer(this), dwReserved, nNumberOfBytesToUnlockLow, nNumberOfBytesToUnlockHigh, lpOverlapped?.getPointer(this)) }

fun WriteFile(hFile: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfBytesToWrite: UInt, lpNumberOfBytesWritten: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 77, "KERNEL32.dll", "WriteFile").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hFile), address(lpBuffer), nNumberOfBytesToWrite.toInt(), address(lpNumberOfBytesWritten), address(lpOverlapped))

fun WriteFile(hFile: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfBytesToWrite: UInt, lpNumberOfBytesWritten: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { WriteFile(hFile?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfBytesToWrite, lpNumberOfBytesWritten?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun WriteFileEx(hFile: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfBytesToWrite: UInt, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 78, "KERNEL32.dll", "WriteFileEx").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hFile), address(lpBuffer), nNumberOfBytesToWrite.toInt(), address(lpOverlapped), address(lpCompletionRoutine))

fun WriteFileEx(hFile: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfBytesToWrite: UInt, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WriteFileEx(hFile?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfBytesToWrite, lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WriteFileGather(hFile: CPointer<*>?, aSegmentArray: CPointer<*>?, nNumberOfBytesToWrite: UInt, lpReserved: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 79, "KERNEL32.dll", "WriteFileGather").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hFile), address(aSegmentArray), nNumberOfBytesToWrite.toInt(), address(lpReserved), address(lpOverlapped))

fun WriteFileGather(hFile: CValuesRef<*>?, aSegmentArray: CValuesRef<*>?, nNumberOfBytesToWrite: UInt, lpReserved: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { WriteFileGather(hFile?.getPointer(this), aSegmentArray?.getPointer(this), nNumberOfBytesToWrite, lpReserved?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun GetTempPathW(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 80, "KERNEL32.dll", "GetTempPathW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetTempPathW(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetTempPathW(nBufferLength, lpBuffer?.getPointer(this)) }

fun GetVolumeNameForVolumeMountPointW(lpszVolumeMountPoint: CPointer<*>?, lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 81, "KERNEL32.dll", "GetVolumeNameForVolumeMountPointW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszVolumeMountPoint), address(lpszVolumeName), cchBufferLength.toInt())

fun GetVolumeNameForVolumeMountPointW(lpszVolumeMountPoint: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { GetVolumeNameForVolumeMountPointW(lpszVolumeMountPoint?.getPointer(this), lpszVolumeName?.getPointer(this), cchBufferLength) }

fun GetVolumePathNamesForVolumeNameW(lpszVolumeName: CPointer<*>?, lpszVolumePathNames: CPointer<*>?, cchBufferLength: UInt, lpcchReturnLength: CPointer<*>?): Int = proc(procs, 82, "KERNEL32.dll", "GetVolumePathNamesForVolumeNameW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpszVolumeName), address(lpszVolumePathNames), cchBufferLength.toInt(), address(lpcchReturnLength))

fun GetVolumePathNamesForVolumeNameW(lpszVolumeName: CValuesRef<*>?, lpszVolumePathNames: CValuesRef<*>?, cchBufferLength: UInt, lpcchReturnLength: CValuesRef<*>?): Int = memScoped { GetVolumePathNamesForVolumeNameW(lpszVolumeName?.getPointer(this), lpszVolumePathNames?.getPointer(this), cchBufferLength, lpcchReturnLength?.getPointer(this)) }

fun CreateFile2(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationDisposition: UInt, pCreateExParams: CPointer<*>?): COpaquePointer? = proc(procs, 83, "KERNEL32.dll", "CreateFile2").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), dwCreationDisposition.toInt(), address(pCreateExParams)).toCPointer<COpaque>()

fun CreateFile2(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationDisposition: UInt, pCreateExParams: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFile2(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, dwCreationDisposition, pCreateExParams?.getPointer(this)) }

fun SetFileIoOverlappedRange(FileHandle: CPointer<*>?, OverlappedRangeStart: CPointer<*>?, Length: UInt): Int = proc(procs, 84, "KERNEL32.dll", "SetFileIoOverlappedRange").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(FileHandle), address(OverlappedRangeStart), Length.toInt())

fun SetFileIoOverlappedRange(FileHandle: CValuesRef<*>?, OverlappedRangeStart: CValuesRef<*>?, Length: UInt): Int = memScoped { SetFileIoOverlappedRange(FileHandle?.getPointer(this), OverlappedRangeStart?.getPointer(this), Length) }

fun GetCompressedFileSizeA(lpFileName: CPointer<*>?, lpFileSizeHigh: CPointer<*>?): UInt = proc(procs, 85, "KERNEL32.dll", "GetCompressedFileSizeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(lpFileSizeHigh)).toUInt()

fun GetCompressedFileSizeA(lpFileName: CValuesRef<*>?, lpFileSizeHigh: CValuesRef<*>?): UInt = memScoped { GetCompressedFileSizeA(lpFileName?.getPointer(this), lpFileSizeHigh?.getPointer(this)) }

fun GetCompressedFileSizeW(lpFileName: CPointer<*>?, lpFileSizeHigh: CPointer<*>?): UInt = proc(procs, 86, "KERNEL32.dll", "GetCompressedFileSizeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(lpFileSizeHigh)).toUInt()

fun GetCompressedFileSizeW(lpFileName: CValuesRef<*>?, lpFileSizeHigh: CValuesRef<*>?): UInt = memScoped { GetCompressedFileSizeW(lpFileName?.getPointer(this), lpFileSizeHigh?.getPointer(this)) }

fun FindFirstStreamW(lpFileName: CPointer<*>?, InfoLevel: Int, lpFindStreamData: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 87, "KERNEL32.dll", "FindFirstStreamW").toCPointer<CFunction<(Long, Int, Long, Int) -> Long>>()!!(address(lpFileName), InfoLevel, address(lpFindStreamData), dwFlags.toInt()).toCPointer<COpaque>()

fun FindFirstStreamW(lpFileName: CValuesRef<*>?, InfoLevel: Int, lpFindStreamData: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { FindFirstStreamW(lpFileName?.getPointer(this), InfoLevel, lpFindStreamData?.getPointer(this), dwFlags) }

fun FindNextStreamW(hFindStream: CPointer<*>?, lpFindStreamData: CPointer<*>?): Int = proc(procs, 88, "KERNEL32.dll", "FindNextStreamW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFindStream), address(lpFindStreamData))

fun FindNextStreamW(hFindStream: CValuesRef<*>?, lpFindStreamData: CValuesRef<*>?): Int = memScoped { FindNextStreamW(hFindStream?.getPointer(this), lpFindStreamData?.getPointer(this)) }

fun AreFileApisANSI(): Int = proc(procs, 89, "KERNEL32.dll", "AreFileApisANSI").toCPointer<CFunction<() -> Int>>()!!()

fun GetTempPathA(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 90, "KERNEL32.dll", "GetTempPathA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetTempPathA(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetTempPathA(nBufferLength, lpBuffer?.getPointer(this)) }

fun FindFirstFileNameW(lpFileName: CPointer<*>?, dwFlags: UInt, StringLength: CPointer<*>?, LinkName: CPointer<*>?): COpaquePointer? = proc(procs, 91, "KERNEL32.dll", "FindFirstFileNameW").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(lpFileName), dwFlags.toInt(), address(StringLength), address(LinkName)).toCPointer<COpaque>()

fun FindFirstFileNameW(lpFileName: CValuesRef<*>?, dwFlags: UInt, StringLength: CValuesRef<*>?, LinkName: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstFileNameW(lpFileName?.getPointer(this), dwFlags, StringLength?.getPointer(this), LinkName?.getPointer(this)) }

fun FindNextFileNameW(hFindStream: CPointer<*>?, StringLength: CPointer<*>?, LinkName: CPointer<*>?): Int = proc(procs, 92, "KERNEL32.dll", "FindNextFileNameW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hFindStream), address(StringLength), address(LinkName))

fun FindNextFileNameW(hFindStream: CValuesRef<*>?, StringLength: CValuesRef<*>?, LinkName: CValuesRef<*>?): Int = memScoped { FindNextFileNameW(hFindStream?.getPointer(this), StringLength?.getPointer(this), LinkName?.getPointer(this)) }

fun GetVolumeInformationA(lpRootPathName: CPointer<*>?, lpVolumeNameBuffer: CPointer<*>?, nVolumeNameSize: UInt, lpVolumeSerialNumber: CPointer<*>?, lpMaximumComponentLength: CPointer<*>?, lpFileSystemFlags: CPointer<*>?, lpFileSystemNameBuffer: CPointer<*>?, nFileSystemNameSize: UInt): Int = proc(procs, 93, "KERNEL32.dll", "GetVolumeInformationA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(lpRootPathName), address(lpVolumeNameBuffer), nVolumeNameSize.toInt(), address(lpVolumeSerialNumber), address(lpMaximumComponentLength), address(lpFileSystemFlags), address(lpFileSystemNameBuffer), nFileSystemNameSize.toInt())

fun GetVolumeInformationA(lpRootPathName: CValuesRef<*>?, lpVolumeNameBuffer: CValuesRef<*>?, nVolumeNameSize: UInt, lpVolumeSerialNumber: CValuesRef<*>?, lpMaximumComponentLength: CValuesRef<*>?, lpFileSystemFlags: CValuesRef<*>?, lpFileSystemNameBuffer: CValuesRef<*>?, nFileSystemNameSize: UInt): Int = memScoped { GetVolumeInformationA(lpRootPathName?.getPointer(this), lpVolumeNameBuffer?.getPointer(this), nVolumeNameSize, lpVolumeSerialNumber?.getPointer(this), lpMaximumComponentLength?.getPointer(this), lpFileSystemFlags?.getPointer(this), lpFileSystemNameBuffer?.getPointer(this), nFileSystemNameSize) }

fun GetTempFileNameA(lpPathName: CPointer<*>?, lpPrefixString: CPointer<*>?, uUnique: UInt, lpTempFileName: CPointer<*>?): UInt = proc(procs, 94, "KERNEL32.dll", "GetTempFileNameA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpPathName), address(lpPrefixString), uUnique.toInt(), address(lpTempFileName)).toUInt()

fun GetTempFileNameA(lpPathName: CValuesRef<*>?, lpPrefixString: CValuesRef<*>?, uUnique: UInt, lpTempFileName: CValuesRef<*>?): UInt = memScoped { GetTempFileNameA(lpPathName?.getPointer(this), lpPrefixString?.getPointer(this), uUnique, lpTempFileName?.getPointer(this)) }

fun SetFileApisToOEM(): Unit = proc(procs, 95, "KERNEL32.dll", "SetFileApisToOEM").toCPointer<CFunction<() -> Unit>>()!!()

fun SetFileApisToANSI(): Unit = proc(procs, 96, "KERNEL32.dll", "SetFileApisToANSI").toCPointer<CFunction<() -> Unit>>()!!()

fun GetTempPath2W(BufferLength: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 97, "KERNEL32.dll", "GetTempPath2W").toCPointer<CFunction<(Int, Long) -> Int>>()!!(BufferLength.toInt(), address(Buffer)).toUInt()

fun GetTempPath2W(BufferLength: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { GetTempPath2W(BufferLength, Buffer?.getPointer(this)) }

fun GetTempPath2A(BufferLength: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 98, "KERNEL32.dll", "GetTempPath2A").toCPointer<CFunction<(Int, Long) -> Int>>()!!(BufferLength.toInt(), address(Buffer)).toUInt()

fun GetTempPath2A(BufferLength: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { GetTempPath2A(BufferLength, Buffer?.getPointer(this)) }

fun CreateFile3(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationDisposition: UInt, pCreateExParams: CPointer<*>?): COpaquePointer? = proc(procs, 99, "KERNEL32.dll", "CreateFile3").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), dwCreationDisposition.toInt(), address(pCreateExParams)).toCPointer<COpaque>()

fun CreateFile3(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationDisposition: UInt, pCreateExParams: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFile3(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, dwCreationDisposition, pCreateExParams?.getPointer(this)) }

fun CreateDirectory2A(lpPathName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, DirectoryFlags: Int, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 100, "KERNEL32.dll", "CreateDirectory2A").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Long>>()!!(address(lpPathName), dwDesiredAccess.toInt(), dwShareMode.toInt(), DirectoryFlags, address(lpSecurityAttributes)).toCPointer<COpaque>()

fun CreateDirectory2A(lpPathName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, DirectoryFlags: Int, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDirectory2A(lpPathName?.getPointer(this), dwDesiredAccess, dwShareMode, DirectoryFlags, lpSecurityAttributes?.getPointer(this)) }

fun CreateDirectory2W(lpPathName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, DirectoryFlags: Int, lpSecurityAttributes: CPointer<*>?): COpaquePointer? = proc(procs, 101, "KERNEL32.dll", "CreateDirectory2W").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Long>>()!!(address(lpPathName), dwDesiredAccess.toInt(), dwShareMode.toInt(), DirectoryFlags, address(lpSecurityAttributes)).toCPointer<COpaque>()

fun CreateDirectory2W(lpPathName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, DirectoryFlags: Int, lpSecurityAttributes: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDirectory2W(lpPathName?.getPointer(this), dwDesiredAccess, dwShareMode, DirectoryFlags, lpSecurityAttributes?.getPointer(this)) }

fun RemoveDirectory2A(lpPathName: CPointer<*>?, DirectoryFlags: Int): Int = proc(procs, 102, "KERNEL32.dll", "RemoveDirectory2A").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpPathName), DirectoryFlags)

fun RemoveDirectory2A(lpPathName: CValuesRef<*>?, DirectoryFlags: Int): Int = memScoped { RemoveDirectory2A(lpPathName?.getPointer(this), DirectoryFlags) }

fun RemoveDirectory2W(lpPathName: CPointer<*>?, DirectoryFlags: Int): Int = proc(procs, 103, "KERNEL32.dll", "RemoveDirectory2W").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpPathName), DirectoryFlags)

fun RemoveDirectory2W(lpPathName: CValuesRef<*>?, DirectoryFlags: Int): Int = memScoped { RemoveDirectory2W(lpPathName?.getPointer(this), DirectoryFlags) }

fun DeleteFile2A(lpFileName: CPointer<*>?, Flags: UInt): Int = proc(procs, 104, "KERNEL32.dll", "DeleteFile2A").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), Flags.toInt())

fun DeleteFile2A(lpFileName: CValuesRef<*>?, Flags: UInt): Int = memScoped { DeleteFile2A(lpFileName?.getPointer(this), Flags) }

fun DeleteFile2W(lpFileName: CPointer<*>?, Flags: UInt): Int = proc(procs, 105, "KERNEL32.dll", "DeleteFile2W").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), Flags.toInt())

fun DeleteFile2W(lpFileName: CValuesRef<*>?, Flags: UInt): Int = memScoped { DeleteFile2W(lpFileName?.getPointer(this), Flags) }

fun CopyFileFromAppW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, bFailIfExists: Int): Int = proc(procs, 106, "api-ms-win-core-file-fromapp-l1-1-0.dll", "CopyFileFromAppW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), bFailIfExists)

fun CopyFileFromAppW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, bFailIfExists: Int): Int = memScoped { CopyFileFromAppW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), bFailIfExists) }

fun CreateDirectoryFromAppW(lpPathName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 107, "api-ms-win-core-file-fromapp-l1-1-0.dll", "CreateDirectoryFromAppW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpPathName), address(lpSecurityAttributes))

fun CreateDirectoryFromAppW(lpPathName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateDirectoryFromAppW(lpPathName?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateFileFromAppW(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CPointer<*>?): COpaquePointer? = proc(procs, 108, "api-ms-win-core-file-fromapp-l1-1-0.dll", "CreateFileFromAppW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwCreationDisposition.toInt(), dwFlagsAndAttributes.toInt(), address(hTemplateFile)).toCPointer<COpaque>()

fun CreateFileFromAppW(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileFromAppW(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwCreationDisposition, dwFlagsAndAttributes, hTemplateFile?.getPointer(this)) }

fun CreateFile2FromAppW(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationDisposition: UInt, pCreateExParams: CPointer<*>?): COpaquePointer? = proc(procs, 109, "api-ms-win-core-file-fromapp-l1-1-0.dll", "CreateFile2FromAppW").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), dwCreationDisposition.toInt(), address(pCreateExParams)).toCPointer<COpaque>()

fun CreateFile2FromAppW(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationDisposition: UInt, pCreateExParams: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFile2FromAppW(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, dwCreationDisposition, pCreateExParams?.getPointer(this)) }

fun DeleteFileFromAppW(lpFileName: CPointer<*>?): Int = proc(procs, 110, "api-ms-win-core-file-fromapp-l1-1-0.dll", "DeleteFileFromAppW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun DeleteFileFromAppW(lpFileName: CValuesRef<*>?): Int = memScoped { DeleteFileFromAppW(lpFileName?.getPointer(this)) }

fun FindFirstFileExFromAppW(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFindFileData: CPointer<*>?, fSearchOp: Int, lpSearchFilter: CPointer<*>?, dwAdditionalFlags: UInt): COpaquePointer? = proc(procs, 111, "api-ms-win-core-file-fromapp-l1-1-0.dll", "FindFirstFileExFromAppW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Long>>()!!(address(lpFileName), fInfoLevelId, address(lpFindFileData), fSearchOp, address(lpSearchFilter), dwAdditionalFlags.toInt()).toCPointer<COpaque>()

fun FindFirstFileExFromAppW(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFindFileData: CValuesRef<*>?, fSearchOp: Int, lpSearchFilter: CValuesRef<*>?, dwAdditionalFlags: UInt): COpaquePointer? = memScoped { FindFirstFileExFromAppW(lpFileName?.getPointer(this), fInfoLevelId, lpFindFileData?.getPointer(this), fSearchOp, lpSearchFilter?.getPointer(this), dwAdditionalFlags) }

fun GetFileAttributesExFromAppW(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFileInformation: CPointer<*>?): Int = proc(procs, 112, "api-ms-win-core-file-fromapp-l1-1-0.dll", "GetFileAttributesExFromAppW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), fInfoLevelId, address(lpFileInformation))

fun GetFileAttributesExFromAppW(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFileInformation: CValuesRef<*>?): Int = memScoped { GetFileAttributesExFromAppW(lpFileName?.getPointer(this), fInfoLevelId, lpFileInformation?.getPointer(this)) }

fun MoveFileFromAppW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?): Int = proc(procs, 113, "api-ms-win-core-file-fromapp-l1-1-0.dll", "MoveFileFromAppW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName))

fun MoveFileFromAppW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?): Int = memScoped { MoveFileFromAppW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this)) }

fun RemoveDirectoryFromAppW(lpPathName: CPointer<*>?): Int = proc(procs, 114, "api-ms-win-core-file-fromapp-l1-1-0.dll", "RemoveDirectoryFromAppW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun RemoveDirectoryFromAppW(lpPathName: CValuesRef<*>?): Int = memScoped { RemoveDirectoryFromAppW(lpPathName?.getPointer(this)) }

fun ReplaceFileFromAppW(lpReplacedFileName: CPointer<*>?, lpReplacementFileName: CPointer<*>?, lpBackupFileName: CPointer<*>?, dwReplaceFlags: UInt, lpExclude: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 115, "api-ms-win-core-file-fromapp-l1-1-0.dll", "ReplaceFileFromAppW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpReplacedFileName), address(lpReplacementFileName), address(lpBackupFileName), dwReplaceFlags.toInt(), address(lpExclude), address(lpReserved))

fun ReplaceFileFromAppW(lpReplacedFileName: CValuesRef<*>?, lpReplacementFileName: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?, dwReplaceFlags: UInt, lpExclude: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { ReplaceFileFromAppW(lpReplacedFileName?.getPointer(this), lpReplacementFileName?.getPointer(this), lpBackupFileName?.getPointer(this), dwReplaceFlags, lpExclude?.getPointer(this), lpReserved?.getPointer(this)) }

fun SetFileAttributesFromAppW(lpFileName: CPointer<*>?, dwFileAttributes: UInt): Int = proc(procs, 116, "api-ms-win-core-file-fromapp-l1-1-0.dll", "SetFileAttributesFromAppW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), dwFileAttributes.toInt())

fun SetFileAttributesFromAppW(lpFileName: CValuesRef<*>?, dwFileAttributes: UInt): Int = memScoped { SetFileAttributesFromAppW(lpFileName?.getPointer(this), dwFileAttributes) }

fun VerFindFileA(uFlags: UInt, szFileName: CPointer<*>?, szWinDir: CPointer<*>?, szAppDir: CPointer<*>?, szCurDir: CPointer<*>?, puCurDirLen: CPointer<*>?, szDestDir: CPointer<*>?, puDestDirLen: CPointer<*>?): UInt = proc(procs, 117, "VERSION.dll", "VerFindFileA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(uFlags.toInt(), address(szFileName), address(szWinDir), address(szAppDir), address(szCurDir), address(puCurDirLen), address(szDestDir), address(puDestDirLen)).toUInt()

fun VerFindFileA(uFlags: UInt, szFileName: CValuesRef<*>?, szWinDir: CValuesRef<*>?, szAppDir: CValuesRef<*>?, szCurDir: CValuesRef<*>?, puCurDirLen: CValuesRef<*>?, szDestDir: CValuesRef<*>?, puDestDirLen: CValuesRef<*>?): UInt = memScoped { VerFindFileA(uFlags, szFileName?.getPointer(this), szWinDir?.getPointer(this), szAppDir?.getPointer(this), szCurDir?.getPointer(this), puCurDirLen?.getPointer(this), szDestDir?.getPointer(this), puDestDirLen?.getPointer(this)) }

fun VerFindFileW(uFlags: UInt, szFileName: CPointer<*>?, szWinDir: CPointer<*>?, szAppDir: CPointer<*>?, szCurDir: CPointer<*>?, puCurDirLen: CPointer<*>?, szDestDir: CPointer<*>?, puDestDirLen: CPointer<*>?): UInt = proc(procs, 118, "VERSION.dll", "VerFindFileW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(uFlags.toInt(), address(szFileName), address(szWinDir), address(szAppDir), address(szCurDir), address(puCurDirLen), address(szDestDir), address(puDestDirLen)).toUInt()

fun VerFindFileW(uFlags: UInt, szFileName: CValuesRef<*>?, szWinDir: CValuesRef<*>?, szAppDir: CValuesRef<*>?, szCurDir: CValuesRef<*>?, puCurDirLen: CValuesRef<*>?, szDestDir: CValuesRef<*>?, puDestDirLen: CValuesRef<*>?): UInt = memScoped { VerFindFileW(uFlags, szFileName?.getPointer(this), szWinDir?.getPointer(this), szAppDir?.getPointer(this), szCurDir?.getPointer(this), puCurDirLen?.getPointer(this), szDestDir?.getPointer(this), puDestDirLen?.getPointer(this)) }

fun VerInstallFileA(uFlags: UInt, szSrcFileName: CPointer<*>?, szDestFileName: CPointer<*>?, szSrcDir: CPointer<*>?, szDestDir: CPointer<*>?, szCurDir: CPointer<*>?, szTmpFile: CPointer<*>?, puTmpFileLen: CPointer<*>?): UInt = proc(procs, 119, "VERSION.dll", "VerInstallFileA").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(uFlags.toInt(), address(szSrcFileName), address(szDestFileName), address(szSrcDir), address(szDestDir), address(szCurDir), address(szTmpFile), address(puTmpFileLen)).toUInt()

fun VerInstallFileA(uFlags: UInt, szSrcFileName: CValuesRef<*>?, szDestFileName: CValuesRef<*>?, szSrcDir: CValuesRef<*>?, szDestDir: CValuesRef<*>?, szCurDir: CValuesRef<*>?, szTmpFile: CValuesRef<*>?, puTmpFileLen: CValuesRef<*>?): UInt = memScoped { VerInstallFileA(uFlags, szSrcFileName?.getPointer(this), szDestFileName?.getPointer(this), szSrcDir?.getPointer(this), szDestDir?.getPointer(this), szCurDir?.getPointer(this), szTmpFile?.getPointer(this), puTmpFileLen?.getPointer(this)) }

fun VerInstallFileW(uFlags: UInt, szSrcFileName: CPointer<*>?, szDestFileName: CPointer<*>?, szSrcDir: CPointer<*>?, szDestDir: CPointer<*>?, szCurDir: CPointer<*>?, szTmpFile: CPointer<*>?, puTmpFileLen: CPointer<*>?): UInt = proc(procs, 120, "VERSION.dll", "VerInstallFileW").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(uFlags.toInt(), address(szSrcFileName), address(szDestFileName), address(szSrcDir), address(szDestDir), address(szCurDir), address(szTmpFile), address(puTmpFileLen)).toUInt()

fun VerInstallFileW(uFlags: UInt, szSrcFileName: CValuesRef<*>?, szDestFileName: CValuesRef<*>?, szSrcDir: CValuesRef<*>?, szDestDir: CValuesRef<*>?, szCurDir: CValuesRef<*>?, szTmpFile: CValuesRef<*>?, puTmpFileLen: CValuesRef<*>?): UInt = memScoped { VerInstallFileW(uFlags, szSrcFileName?.getPointer(this), szDestFileName?.getPointer(this), szSrcDir?.getPointer(this), szDestDir?.getPointer(this), szCurDir?.getPointer(this), szTmpFile?.getPointer(this), puTmpFileLen?.getPointer(this)) }

fun GetFileVersionInfoSizeA(lptstrFilename: CPointer<*>?, lpdwHandle: CPointer<*>?): UInt = proc(procs, 121, "VERSION.dll", "GetFileVersionInfoSizeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lptstrFilename), address(lpdwHandle)).toUInt()

fun GetFileVersionInfoSizeA(lptstrFilename: CValuesRef<*>?, lpdwHandle: CValuesRef<*>?): UInt = memScoped { GetFileVersionInfoSizeA(lptstrFilename?.getPointer(this), lpdwHandle?.getPointer(this)) }

fun GetFileVersionInfoSizeW(lptstrFilename: CPointer<*>?, lpdwHandle: CPointer<*>?): UInt = proc(procs, 122, "VERSION.dll", "GetFileVersionInfoSizeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lptstrFilename), address(lpdwHandle)).toUInt()

fun GetFileVersionInfoSizeW(lptstrFilename: CValuesRef<*>?, lpdwHandle: CValuesRef<*>?): UInt = memScoped { GetFileVersionInfoSizeW(lptstrFilename?.getPointer(this), lpdwHandle?.getPointer(this)) }

fun GetFileVersionInfoA(lptstrFilename: CPointer<*>?, dwHandle: UInt, dwLen: UInt, lpData: CPointer<*>?): Int = proc(procs, 123, "VERSION.dll", "GetFileVersionInfoA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lptstrFilename), dwHandle.toInt(), dwLen.toInt(), address(lpData))

fun GetFileVersionInfoA(lptstrFilename: CValuesRef<*>?, dwHandle: UInt, dwLen: UInt, lpData: CValuesRef<*>?): Int = memScoped { GetFileVersionInfoA(lptstrFilename?.getPointer(this), dwHandle, dwLen, lpData?.getPointer(this)) }

fun GetFileVersionInfoW(lptstrFilename: CPointer<*>?, dwHandle: UInt, dwLen: UInt, lpData: CPointer<*>?): Int = proc(procs, 124, "VERSION.dll", "GetFileVersionInfoW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lptstrFilename), dwHandle.toInt(), dwLen.toInt(), address(lpData))

fun GetFileVersionInfoW(lptstrFilename: CValuesRef<*>?, dwHandle: UInt, dwLen: UInt, lpData: CValuesRef<*>?): Int = memScoped { GetFileVersionInfoW(lptstrFilename?.getPointer(this), dwHandle, dwLen, lpData?.getPointer(this)) }

fun GetFileVersionInfoSizeExA(dwFlags: UInt, lpwstrFilename: CPointer<*>?, lpdwHandle: CPointer<*>?): UInt = proc(procs, 125, "VERSION.dll", "GetFileVersionInfoSizeExA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpwstrFilename), address(lpdwHandle)).toUInt()

fun GetFileVersionInfoSizeExA(dwFlags: UInt, lpwstrFilename: CValuesRef<*>?, lpdwHandle: CValuesRef<*>?): UInt = memScoped { GetFileVersionInfoSizeExA(dwFlags, lpwstrFilename?.getPointer(this), lpdwHandle?.getPointer(this)) }

fun GetFileVersionInfoSizeExW(dwFlags: UInt, lpwstrFilename: CPointer<*>?, lpdwHandle: CPointer<*>?): UInt = proc(procs, 126, "VERSION.dll", "GetFileVersionInfoSizeExW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpwstrFilename), address(lpdwHandle)).toUInt()

fun GetFileVersionInfoSizeExW(dwFlags: UInt, lpwstrFilename: CValuesRef<*>?, lpdwHandle: CValuesRef<*>?): UInt = memScoped { GetFileVersionInfoSizeExW(dwFlags, lpwstrFilename?.getPointer(this), lpdwHandle?.getPointer(this)) }

fun GetFileVersionInfoExA(dwFlags: UInt, lpwstrFilename: CPointer<*>?, dwHandle: UInt, dwLen: UInt, lpData: CPointer<*>?): Int = proc(procs, 127, "VERSION.dll", "GetFileVersionInfoExA").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(dwFlags.toInt(), address(lpwstrFilename), dwHandle.toInt(), dwLen.toInt(), address(lpData))

fun GetFileVersionInfoExA(dwFlags: UInt, lpwstrFilename: CValuesRef<*>?, dwHandle: UInt, dwLen: UInt, lpData: CValuesRef<*>?): Int = memScoped { GetFileVersionInfoExA(dwFlags, lpwstrFilename?.getPointer(this), dwHandle, dwLen, lpData?.getPointer(this)) }

fun GetFileVersionInfoExW(dwFlags: UInt, lpwstrFilename: CPointer<*>?, dwHandle: UInt, dwLen: UInt, lpData: CPointer<*>?): Int = proc(procs, 128, "VERSION.dll", "GetFileVersionInfoExW").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(dwFlags.toInt(), address(lpwstrFilename), dwHandle.toInt(), dwLen.toInt(), address(lpData))

fun GetFileVersionInfoExW(dwFlags: UInt, lpwstrFilename: CValuesRef<*>?, dwHandle: UInt, dwLen: UInt, lpData: CValuesRef<*>?): Int = memScoped { GetFileVersionInfoExW(dwFlags, lpwstrFilename?.getPointer(this), dwHandle, dwLen, lpData?.getPointer(this)) }

fun VerLanguageNameA(wLang: UInt, szLang: CPointer<*>?, cchLang: UInt): UInt = proc(procs, 129, "KERNEL32.dll", "VerLanguageNameA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(wLang.toInt(), address(szLang), cchLang.toInt()).toUInt()

fun VerLanguageNameA(wLang: UInt, szLang: CValuesRef<*>?, cchLang: UInt): UInt = memScoped { VerLanguageNameA(wLang, szLang?.getPointer(this), cchLang) }

fun VerLanguageNameW(wLang: UInt, szLang: CPointer<*>?, cchLang: UInt): UInt = proc(procs, 130, "KERNEL32.dll", "VerLanguageNameW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(wLang.toInt(), address(szLang), cchLang.toInt()).toUInt()

fun VerLanguageNameW(wLang: UInt, szLang: CValuesRef<*>?, cchLang: UInt): UInt = memScoped { VerLanguageNameW(wLang, szLang?.getPointer(this), cchLang) }

fun VerQueryValueA(pBlock: CPointer<*>?, lpSubBlock: CPointer<*>?, lplpBuffer: CPointer<*>?, puLen: CPointer<*>?): Int = proc(procs, 131, "VERSION.dll", "VerQueryValueA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pBlock), address(lpSubBlock), address(lplpBuffer), address(puLen))

fun VerQueryValueA(pBlock: CValuesRef<*>?, lpSubBlock: CValuesRef<*>?, lplpBuffer: CValuesRef<*>?, puLen: CValuesRef<*>?): Int = memScoped { VerQueryValueA(pBlock?.getPointer(this), lpSubBlock?.getPointer(this), lplpBuffer?.getPointer(this), puLen?.getPointer(this)) }

fun VerQueryValueW(pBlock: CPointer<*>?, lpSubBlock: CPointer<*>?, lplpBuffer: CPointer<*>?, puLen: CPointer<*>?): Int = proc(procs, 132, "VERSION.dll", "VerQueryValueW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pBlock), address(lpSubBlock), address(lplpBuffer), address(puLen))

fun VerQueryValueW(pBlock: CValuesRef<*>?, lpSubBlock: CValuesRef<*>?, lplpBuffer: CValuesRef<*>?, puLen: CValuesRef<*>?): Int = memScoped { VerQueryValueW(pBlock?.getPointer(this), lpSubBlock?.getPointer(this), lplpBuffer?.getPointer(this), puLen?.getPointer(this)) }

fun LsnEqual(plsn1: CPointer<*>?, plsn2: CPointer<*>?): UByte = proc(procs, 133, "clfsw32.dll", "LsnEqual").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(plsn1), address(plsn2)).toUByte()

fun LsnEqual(plsn1: CValuesRef<*>?, plsn2: CValuesRef<*>?): UByte = memScoped { LsnEqual(plsn1?.getPointer(this), plsn2?.getPointer(this)) }

fun LsnLess(plsn1: CPointer<*>?, plsn2: CPointer<*>?): UByte = proc(procs, 134, "clfsw32.dll", "LsnLess").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(plsn1), address(plsn2)).toUByte()

fun LsnLess(plsn1: CValuesRef<*>?, plsn2: CValuesRef<*>?): UByte = memScoped { LsnLess(plsn1?.getPointer(this), plsn2?.getPointer(this)) }

fun LsnGreater(plsn1: CPointer<*>?, plsn2: CPointer<*>?): UByte = proc(procs, 135, "clfsw32.dll", "LsnGreater").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(plsn1), address(plsn2)).toUByte()

fun LsnGreater(plsn1: CValuesRef<*>?, plsn2: CValuesRef<*>?): UByte = memScoped { LsnGreater(plsn1?.getPointer(this), plsn2?.getPointer(this)) }

fun LsnNull(plsn: CPointer<*>?): UByte = proc(procs, 136, "clfsw32.dll", "LsnNull").toCPointer<CFunction<(Long) -> Int>>()!!(address(plsn)).toUByte()

fun LsnNull(plsn: CValuesRef<*>?): UByte = memScoped { LsnNull(plsn?.getPointer(this)) }

fun LsnContainer(plsn: CPointer<*>?): UInt = proc(procs, 137, "clfsw32.dll", "LsnContainer").toCPointer<CFunction<(Long) -> Int>>()!!(address(plsn)).toUInt()

fun LsnContainer(plsn: CValuesRef<*>?): UInt = memScoped { LsnContainer(plsn?.getPointer(this)) }

fun LsnBlockOffset(plsn: CPointer<*>?): UInt = proc(procs, 138, "clfsw32.dll", "LsnBlockOffset").toCPointer<CFunction<(Long) -> Int>>()!!(address(plsn)).toUInt()

fun LsnBlockOffset(plsn: CValuesRef<*>?): UInt = memScoped { LsnBlockOffset(plsn?.getPointer(this)) }

fun LsnRecordSequence(plsn: CPointer<*>?): UInt = proc(procs, 139, "clfsw32.dll", "LsnRecordSequence").toCPointer<CFunction<(Long) -> Int>>()!!(address(plsn)).toUInt()

fun LsnRecordSequence(plsn: CValuesRef<*>?): UInt = memScoped { LsnRecordSequence(plsn?.getPointer(this)) }

fun LsnInvalid(plsn: CPointer<*>?): UByte = proc(procs, 140, "clfsw32.dll", "LsnInvalid").toCPointer<CFunction<(Long) -> Int>>()!!(address(plsn)).toUByte()

fun LsnInvalid(plsn: CValuesRef<*>?): UByte = memScoped { LsnInvalid(plsn?.getPointer(this)) }

fun CreateLogFile(pszLogFileName: CPointer<*>?, fDesiredAccess: UInt, dwShareMode: UInt, psaLogFile: CPointer<*>?, fCreateDisposition: UInt, fFlagsAndAttributes: UInt): COpaquePointer? = proc(procs, 141, "clfsw32.dll", "CreateLogFile").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Long>>()!!(address(pszLogFileName), fDesiredAccess.toInt(), dwShareMode.toInt(), address(psaLogFile), fCreateDisposition.toInt(), fFlagsAndAttributes.toInt()).toCPointer<COpaque>()

fun CreateLogFile(pszLogFileName: CValuesRef<*>?, fDesiredAccess: UInt, dwShareMode: UInt, psaLogFile: CValuesRef<*>?, fCreateDisposition: UInt, fFlagsAndAttributes: UInt): COpaquePointer? = memScoped { CreateLogFile(pszLogFileName?.getPointer(this), fDesiredAccess, dwShareMode, psaLogFile?.getPointer(this), fCreateDisposition, fFlagsAndAttributes) }

fun DeleteLogByHandle(hLog: CPointer<*>?): Int = proc(procs, 142, "clfsw32.dll", "DeleteLogByHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLog))

fun DeleteLogByHandle(hLog: CValuesRef<*>?): Int = memScoped { DeleteLogByHandle(hLog?.getPointer(this)) }

fun DeleteLogFile(pszLogFileName: CPointer<*>?, pvReserved: CPointer<*>?): Int = proc(procs, 143, "clfsw32.dll", "DeleteLogFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszLogFileName), address(pvReserved))

fun DeleteLogFile(pszLogFileName: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { DeleteLogFile(pszLogFileName?.getPointer(this), pvReserved?.getPointer(this)) }

fun AddLogContainer(hLog: CPointer<*>?, pcbContainer: CPointer<*>?, pwszContainerPath: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 144, "clfsw32.dll", "AddLogContainer").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hLog), address(pcbContainer), address(pwszContainerPath), address(pReserved))

fun AddLogContainer(hLog: CValuesRef<*>?, pcbContainer: CValuesRef<*>?, pwszContainerPath: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { AddLogContainer(hLog?.getPointer(this), pcbContainer?.getPointer(this), pwszContainerPath?.getPointer(this), pReserved?.getPointer(this)) }

fun AddLogContainerSet(hLog: CPointer<*>?, cContainer: UShort, pcbContainer: CPointer<*>?, rgwszContainerPath: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 145, "clfsw32.dll", "AddLogContainerSet").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hLog), cContainer.toInt(), address(pcbContainer), address(rgwszContainerPath), address(pReserved))

fun AddLogContainerSet(hLog: CValuesRef<*>?, cContainer: UShort, pcbContainer: CValuesRef<*>?, rgwszContainerPath: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { AddLogContainerSet(hLog?.getPointer(this), cContainer, pcbContainer?.getPointer(this), rgwszContainerPath?.getPointer(this), pReserved?.getPointer(this)) }

fun RemoveLogContainer(hLog: CPointer<*>?, pwszContainerPath: CPointer<*>?, fForce: Int, pReserved: CPointer<*>?): Int = proc(procs, 146, "clfsw32.dll", "RemoveLogContainer").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hLog), address(pwszContainerPath), fForce, address(pReserved))

fun RemoveLogContainer(hLog: CValuesRef<*>?, pwszContainerPath: CValuesRef<*>?, fForce: Int, pReserved: CValuesRef<*>?): Int = memScoped { RemoveLogContainer(hLog?.getPointer(this), pwszContainerPath?.getPointer(this), fForce, pReserved?.getPointer(this)) }

fun RemoveLogContainerSet(hLog: CPointer<*>?, cContainer: UShort, rgwszContainerPath: CPointer<*>?, fForce: Int, pReserved: CPointer<*>?): Int = proc(procs, 147, "clfsw32.dll", "RemoveLogContainerSet").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hLog), cContainer.toInt(), address(rgwszContainerPath), fForce, address(pReserved))

fun RemoveLogContainerSet(hLog: CValuesRef<*>?, cContainer: UShort, rgwszContainerPath: CValuesRef<*>?, fForce: Int, pReserved: CValuesRef<*>?): Int = memScoped { RemoveLogContainerSet(hLog?.getPointer(this), cContainer, rgwszContainerPath?.getPointer(this), fForce, pReserved?.getPointer(this)) }

fun SetLogArchiveTail(hLog: CPointer<*>?, plsnArchiveTail: CPointer<*>?, pReserved: CPointer<*>?): Int = proc(procs, 148, "clfsw32.dll", "SetLogArchiveTail").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLog), address(plsnArchiveTail), address(pReserved))

fun SetLogArchiveTail(hLog: CValuesRef<*>?, plsnArchiveTail: CValuesRef<*>?, pReserved: CValuesRef<*>?): Int = memScoped { SetLogArchiveTail(hLog?.getPointer(this), plsnArchiveTail?.getPointer(this), pReserved?.getPointer(this)) }

fun SetEndOfLog(hLog: CPointer<*>?, plsnEnd: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 149, "clfsw32.dll", "SetEndOfLog").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLog), address(plsnEnd), address(lpOverlapped))

fun SetEndOfLog(hLog: CValuesRef<*>?, plsnEnd: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { SetEndOfLog(hLog?.getPointer(this), plsnEnd?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun TruncateLog(pvMarshal: CPointer<*>?, plsnEnd: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 150, "clfsw32.dll", "TruncateLog").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvMarshal), address(plsnEnd), address(lpOverlapped))

fun TruncateLog(pvMarshal: CValuesRef<*>?, plsnEnd: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { TruncateLog(pvMarshal?.getPointer(this), plsnEnd?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun CreateLogContainerScanContext(hLog: CPointer<*>?, cFromContainer: UInt, cContainers: UInt, eScanMode: UByte, pcxScan: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 151, "clfsw32.dll", "CreateLogContainerScanContext").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(hLog), cFromContainer.toInt(), cContainers.toInt(), eScanMode.toInt(), address(pcxScan), address(pOverlapped))

fun CreateLogContainerScanContext(hLog: CValuesRef<*>?, cFromContainer: UInt, cContainers: UInt, eScanMode: UByte, pcxScan: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { CreateLogContainerScanContext(hLog?.getPointer(this), cFromContainer, cContainers, eScanMode, pcxScan?.getPointer(this), pOverlapped?.getPointer(this)) }

fun ScanLogContainers(pcxScan: CPointer<*>?, eScanMode: UByte, pReserved: CPointer<*>?): Int = proc(procs, 152, "clfsw32.dll", "ScanLogContainers").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pcxScan), eScanMode.toInt(), address(pReserved))

fun ScanLogContainers(pcxScan: CValuesRef<*>?, eScanMode: UByte, pReserved: CValuesRef<*>?): Int = memScoped { ScanLogContainers(pcxScan?.getPointer(this), eScanMode, pReserved?.getPointer(this)) }

fun AlignReservedLog(pvMarshal: CPointer<*>?, cReservedRecords: UInt, rgcbReservation: CPointer<*>?, pcbAlignReservation: CPointer<*>?): Int = proc(procs, 153, "clfsw32.dll", "AlignReservedLog").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pvMarshal), cReservedRecords.toInt(), address(rgcbReservation), address(pcbAlignReservation))

fun AlignReservedLog(pvMarshal: CValuesRef<*>?, cReservedRecords: UInt, rgcbReservation: CValuesRef<*>?, pcbAlignReservation: CValuesRef<*>?): Int = memScoped { AlignReservedLog(pvMarshal?.getPointer(this), cReservedRecords, rgcbReservation?.getPointer(this), pcbAlignReservation?.getPointer(this)) }

fun AllocReservedLog(pvMarshal: CPointer<*>?, cReservedRecords: UInt, pcbAdjustment: CPointer<*>?): Int = proc(procs, 154, "clfsw32.dll", "AllocReservedLog").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pvMarshal), cReservedRecords.toInt(), address(pcbAdjustment))

fun AllocReservedLog(pvMarshal: CValuesRef<*>?, cReservedRecords: UInt, pcbAdjustment: CValuesRef<*>?): Int = memScoped { AllocReservedLog(pvMarshal?.getPointer(this), cReservedRecords, pcbAdjustment?.getPointer(this)) }

fun FreeReservedLog(pvMarshal: CPointer<*>?, cReservedRecords: UInt, pcbAdjustment: CPointer<*>?): Int = proc(procs, 155, "clfsw32.dll", "FreeReservedLog").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pvMarshal), cReservedRecords.toInt(), address(pcbAdjustment))

fun FreeReservedLog(pvMarshal: CValuesRef<*>?, cReservedRecords: UInt, pcbAdjustment: CValuesRef<*>?): Int = memScoped { FreeReservedLog(pvMarshal?.getPointer(this), cReservedRecords, pcbAdjustment?.getPointer(this)) }

fun GetLogFileInformation(hLog: CPointer<*>?, pinfoBuffer: CPointer<*>?, cbBuffer: CPointer<*>?): Int = proc(procs, 156, "clfsw32.dll", "GetLogFileInformation").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLog), address(pinfoBuffer), address(cbBuffer))

fun GetLogFileInformation(hLog: CValuesRef<*>?, pinfoBuffer: CValuesRef<*>?, cbBuffer: CValuesRef<*>?): Int = memScoped { GetLogFileInformation(hLog?.getPointer(this), pinfoBuffer?.getPointer(this), cbBuffer?.getPointer(this)) }

fun SetLogArchiveMode(hLog: CPointer<*>?, eMode: Int): Int = proc(procs, 157, "clfsw32.dll", "SetLogArchiveMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hLog), eMode)

fun SetLogArchiveMode(hLog: CValuesRef<*>?, eMode: Int): Int = memScoped { SetLogArchiveMode(hLog?.getPointer(this), eMode) }

fun ReadLogRestartArea(pvMarshal: CPointer<*>?, ppvRestartBuffer: CPointer<*>?, pcbRestartBuffer: CPointer<*>?, plsn: CPointer<*>?, ppvContext: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 158, "clfsw32.dll", "ReadLogRestartArea").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pvMarshal), address(ppvRestartBuffer), address(pcbRestartBuffer), address(plsn), address(ppvContext), address(pOverlapped))

fun ReadLogRestartArea(pvMarshal: CValuesRef<*>?, ppvRestartBuffer: CValuesRef<*>?, pcbRestartBuffer: CValuesRef<*>?, plsn: CValuesRef<*>?, ppvContext: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { ReadLogRestartArea(pvMarshal?.getPointer(this), ppvRestartBuffer?.getPointer(this), pcbRestartBuffer?.getPointer(this), plsn?.getPointer(this), ppvContext?.getPointer(this), pOverlapped?.getPointer(this)) }

fun ReadPreviousLogRestartArea(pvReadContext: CPointer<*>?, ppvRestartBuffer: CPointer<*>?, pcbRestartBuffer: CPointer<*>?, plsnRestart: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 159, "clfsw32.dll", "ReadPreviousLogRestartArea").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pvReadContext), address(ppvRestartBuffer), address(pcbRestartBuffer), address(plsnRestart), address(pOverlapped))

fun ReadPreviousLogRestartArea(pvReadContext: CValuesRef<*>?, ppvRestartBuffer: CValuesRef<*>?, pcbRestartBuffer: CValuesRef<*>?, plsnRestart: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { ReadPreviousLogRestartArea(pvReadContext?.getPointer(this), ppvRestartBuffer?.getPointer(this), pcbRestartBuffer?.getPointer(this), plsnRestart?.getPointer(this), pOverlapped?.getPointer(this)) }

fun WriteLogRestartArea(pvMarshal: CPointer<*>?, pvRestartBuffer: CPointer<*>?, cbRestartBuffer: UInt, plsnBase: CPointer<*>?, fFlags: UInt, pcbWritten: CPointer<*>?, plsnNext: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 160, "clfsw32.dll", "WriteLogRestartArea").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(pvMarshal), address(pvRestartBuffer), cbRestartBuffer.toInt(), address(plsnBase), fFlags.toInt(), address(pcbWritten), address(plsnNext), address(pOverlapped))

fun WriteLogRestartArea(pvMarshal: CValuesRef<*>?, pvRestartBuffer: CValuesRef<*>?, cbRestartBuffer: UInt, plsnBase: CValuesRef<*>?, fFlags: UInt, pcbWritten: CValuesRef<*>?, plsnNext: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { WriteLogRestartArea(pvMarshal?.getPointer(this), pvRestartBuffer?.getPointer(this), cbRestartBuffer, plsnBase?.getPointer(this), fFlags, pcbWritten?.getPointer(this), plsnNext?.getPointer(this), pOverlapped?.getPointer(this)) }

fun GetLogReservationInfo(pvMarshal: CPointer<*>?, pcbRecordNumber: CPointer<*>?, pcbUserReservation: CPointer<*>?, pcbCommitReservation: CPointer<*>?): Int = proc(procs, 161, "clfsw32.dll", "GetLogReservationInfo").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pvMarshal), address(pcbRecordNumber), address(pcbUserReservation), address(pcbCommitReservation))

fun GetLogReservationInfo(pvMarshal: CValuesRef<*>?, pcbRecordNumber: CValuesRef<*>?, pcbUserReservation: CValuesRef<*>?, pcbCommitReservation: CValuesRef<*>?): Int = memScoped { GetLogReservationInfo(pvMarshal?.getPointer(this), pcbRecordNumber?.getPointer(this), pcbUserReservation?.getPointer(this), pcbCommitReservation?.getPointer(this)) }

fun AdvanceLogBase(pvMarshal: CPointer<*>?, plsnBase: CPointer<*>?, fFlags: UInt, pOverlapped: CPointer<*>?): Int = proc(procs, 162, "clfsw32.dll", "AdvanceLogBase").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pvMarshal), address(plsnBase), fFlags.toInt(), address(pOverlapped))

fun AdvanceLogBase(pvMarshal: CValuesRef<*>?, plsnBase: CValuesRef<*>?, fFlags: UInt, pOverlapped: CValuesRef<*>?): Int = memScoped { AdvanceLogBase(pvMarshal?.getPointer(this), plsnBase?.getPointer(this), fFlags, pOverlapped?.getPointer(this)) }

fun CloseAndResetLogFile(hLog: CPointer<*>?): Int = proc(procs, 163, "clfsw32.dll", "CloseAndResetLogFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLog))

fun CloseAndResetLogFile(hLog: CValuesRef<*>?): Int = memScoped { CloseAndResetLogFile(hLog?.getPointer(this)) }

fun CreateLogMarshallingArea(hLog: CPointer<*>?, pfnAllocBuffer: CPointer<*>?, pfnFreeBuffer: CPointer<*>?, pvBlockAllocContext: CPointer<*>?, cbMarshallingBuffer: UInt, cMaxWriteBuffers: UInt, cMaxReadBuffers: UInt, ppvMarshal: CPointer<*>?): Int = proc(procs, 164, "clfsw32.dll", "CreateLogMarshallingArea").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(hLog), address(pfnAllocBuffer), address(pfnFreeBuffer), address(pvBlockAllocContext), cbMarshallingBuffer.toInt(), cMaxWriteBuffers.toInt(), cMaxReadBuffers.toInt(), address(ppvMarshal))

fun CreateLogMarshallingArea(hLog: CValuesRef<*>?, pfnAllocBuffer: CValuesRef<*>?, pfnFreeBuffer: CValuesRef<*>?, pvBlockAllocContext: CValuesRef<*>?, cbMarshallingBuffer: UInt, cMaxWriteBuffers: UInt, cMaxReadBuffers: UInt, ppvMarshal: CValuesRef<*>?): Int = memScoped { CreateLogMarshallingArea(hLog?.getPointer(this), pfnAllocBuffer?.getPointer(this), pfnFreeBuffer?.getPointer(this), pvBlockAllocContext?.getPointer(this), cbMarshallingBuffer, cMaxWriteBuffers, cMaxReadBuffers, ppvMarshal?.getPointer(this)) }

fun DeleteLogMarshallingArea(pvMarshal: CPointer<*>?): Int = proc(procs, 165, "clfsw32.dll", "DeleteLogMarshallingArea").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvMarshal))

fun DeleteLogMarshallingArea(pvMarshal: CValuesRef<*>?): Int = memScoped { DeleteLogMarshallingArea(pvMarshal?.getPointer(this)) }

fun ReserveAndAppendLog(pvMarshal: CPointer<*>?, rgWriteEntries: CPointer<*>?, cWriteEntries: UInt, plsnUndoNext: CPointer<*>?, plsnPrevious: CPointer<*>?, cReserveRecords: UInt, rgcbReservation: CPointer<*>?, fFlags: UInt, plsn: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 166, "clfsw32.dll", "ReserveAndAppendLog").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pvMarshal), address(rgWriteEntries), cWriteEntries.toInt(), address(plsnUndoNext), address(plsnPrevious), cReserveRecords.toInt(), address(rgcbReservation), fFlags.toInt(), address(plsn), address(pOverlapped))

fun ReserveAndAppendLog(pvMarshal: CValuesRef<*>?, rgWriteEntries: CValuesRef<*>?, cWriteEntries: UInt, plsnUndoNext: CValuesRef<*>?, plsnPrevious: CValuesRef<*>?, cReserveRecords: UInt, rgcbReservation: CValuesRef<*>?, fFlags: UInt, plsn: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { ReserveAndAppendLog(pvMarshal?.getPointer(this), rgWriteEntries?.getPointer(this), cWriteEntries, plsnUndoNext?.getPointer(this), plsnPrevious?.getPointer(this), cReserveRecords, rgcbReservation?.getPointer(this), fFlags, plsn?.getPointer(this), pOverlapped?.getPointer(this)) }

fun ReserveAndAppendLogAligned(pvMarshal: CPointer<*>?, rgWriteEntries: CPointer<*>?, cWriteEntries: UInt, cbEntryAlignment: UInt, plsnUndoNext: CPointer<*>?, plsnPrevious: CPointer<*>?, cReserveRecords: UInt, rgcbReservation: CPointer<*>?, fFlags: UInt, plsn: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 167, "clfsw32.dll", "ReserveAndAppendLogAligned").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pvMarshal), address(rgWriteEntries), cWriteEntries.toInt(), cbEntryAlignment.toInt(), address(plsnUndoNext), address(plsnPrevious), cReserveRecords.toInt(), address(rgcbReservation), fFlags.toInt(), address(plsn), address(pOverlapped))

fun ReserveAndAppendLogAligned(pvMarshal: CValuesRef<*>?, rgWriteEntries: CValuesRef<*>?, cWriteEntries: UInt, cbEntryAlignment: UInt, plsnUndoNext: CValuesRef<*>?, plsnPrevious: CValuesRef<*>?, cReserveRecords: UInt, rgcbReservation: CValuesRef<*>?, fFlags: UInt, plsn: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { ReserveAndAppendLogAligned(pvMarshal?.getPointer(this), rgWriteEntries?.getPointer(this), cWriteEntries, cbEntryAlignment, plsnUndoNext?.getPointer(this), plsnPrevious?.getPointer(this), cReserveRecords, rgcbReservation?.getPointer(this), fFlags, plsn?.getPointer(this), pOverlapped?.getPointer(this)) }

fun FlushLogBuffers(pvMarshal: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 168, "clfsw32.dll", "FlushLogBuffers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvMarshal), address(pOverlapped))

fun FlushLogBuffers(pvMarshal: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { FlushLogBuffers(pvMarshal?.getPointer(this), pOverlapped?.getPointer(this)) }

fun FlushLogToLsn(pvMarshalContext: CPointer<*>?, plsnFlush: CPointer<*>?, plsnLastFlushed: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 169, "clfsw32.dll", "FlushLogToLsn").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pvMarshalContext), address(plsnFlush), address(plsnLastFlushed), address(pOverlapped))

fun FlushLogToLsn(pvMarshalContext: CValuesRef<*>?, plsnFlush: CValuesRef<*>?, plsnLastFlushed: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { FlushLogToLsn(pvMarshalContext?.getPointer(this), plsnFlush?.getPointer(this), plsnLastFlushed?.getPointer(this), pOverlapped?.getPointer(this)) }

fun ReadLogRecord(pvMarshal: CPointer<*>?, plsnFirst: CPointer<*>?, eContextMode: Int, ppvReadBuffer: CPointer<*>?, pcbReadBuffer: CPointer<*>?, peRecordType: CPointer<*>?, plsnUndoNext: CPointer<*>?, plsnPrevious: CPointer<*>?, ppvReadContext: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 170, "clfsw32.dll", "ReadLogRecord").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pvMarshal), address(plsnFirst), eContextMode, address(ppvReadBuffer), address(pcbReadBuffer), address(peRecordType), address(plsnUndoNext), address(plsnPrevious), address(ppvReadContext), address(pOverlapped))

fun ReadLogRecord(pvMarshal: CValuesRef<*>?, plsnFirst: CValuesRef<*>?, eContextMode: Int, ppvReadBuffer: CValuesRef<*>?, pcbReadBuffer: CValuesRef<*>?, peRecordType: CValuesRef<*>?, plsnUndoNext: CValuesRef<*>?, plsnPrevious: CValuesRef<*>?, ppvReadContext: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { ReadLogRecord(pvMarshal?.getPointer(this), plsnFirst?.getPointer(this), eContextMode, ppvReadBuffer?.getPointer(this), pcbReadBuffer?.getPointer(this), peRecordType?.getPointer(this), plsnUndoNext?.getPointer(this), plsnPrevious?.getPointer(this), ppvReadContext?.getPointer(this), pOverlapped?.getPointer(this)) }

fun ReadNextLogRecord(pvReadContext: CPointer<*>?, ppvBuffer: CPointer<*>?, pcbBuffer: CPointer<*>?, peRecordType: CPointer<*>?, plsnUser: CPointer<*>?, plsnUndoNext: CPointer<*>?, plsnPrevious: CPointer<*>?, plsnRecord: CPointer<*>?, pOverlapped: CPointer<*>?): Int = proc(procs, 171, "clfsw32.dll", "ReadNextLogRecord").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pvReadContext), address(ppvBuffer), address(pcbBuffer), address(peRecordType), address(plsnUser), address(plsnUndoNext), address(plsnPrevious), address(plsnRecord), address(pOverlapped))

fun ReadNextLogRecord(pvReadContext: CValuesRef<*>?, ppvBuffer: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?, peRecordType: CValuesRef<*>?, plsnUser: CValuesRef<*>?, plsnUndoNext: CValuesRef<*>?, plsnPrevious: CValuesRef<*>?, plsnRecord: CValuesRef<*>?, pOverlapped: CValuesRef<*>?): Int = memScoped { ReadNextLogRecord(pvReadContext?.getPointer(this), ppvBuffer?.getPointer(this), pcbBuffer?.getPointer(this), peRecordType?.getPointer(this), plsnUser?.getPointer(this), plsnUndoNext?.getPointer(this), plsnPrevious?.getPointer(this), plsnRecord?.getPointer(this), pOverlapped?.getPointer(this)) }

fun TerminateReadLog(pvCursorContext: CPointer<*>?): Int = proc(procs, 172, "clfsw32.dll", "TerminateReadLog").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvCursorContext))

fun TerminateReadLog(pvCursorContext: CValuesRef<*>?): Int = memScoped { TerminateReadLog(pvCursorContext?.getPointer(this)) }

fun PrepareLogArchive(hLog: CPointer<*>?, pszBaseLogFileName: CPointer<*>?, cLen: UInt, plsnLow: CPointer<*>?, plsnHigh: CPointer<*>?, pcActualLength: CPointer<*>?, poffBaseLogFileData: CPointer<*>?, pcbBaseLogFileLength: CPointer<*>?, plsnBase: CPointer<*>?, plsnLast: CPointer<*>?, plsnCurrentArchiveTail: CPointer<*>?, ppvArchiveContext: CPointer<*>?): Int = proc(procs, 173, "clfsw32.dll", "PrepareLogArchive").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hLog), address(pszBaseLogFileName), cLen.toInt(), address(plsnLow), address(plsnHigh), address(pcActualLength), address(poffBaseLogFileData), address(pcbBaseLogFileLength), address(plsnBase), address(plsnLast), address(plsnCurrentArchiveTail), address(ppvArchiveContext))

fun PrepareLogArchive(hLog: CValuesRef<*>?, pszBaseLogFileName: CValuesRef<*>?, cLen: UInt, plsnLow: CValuesRef<*>?, plsnHigh: CValuesRef<*>?, pcActualLength: CValuesRef<*>?, poffBaseLogFileData: CValuesRef<*>?, pcbBaseLogFileLength: CValuesRef<*>?, plsnBase: CValuesRef<*>?, plsnLast: CValuesRef<*>?, plsnCurrentArchiveTail: CValuesRef<*>?, ppvArchiveContext: CValuesRef<*>?): Int = memScoped { PrepareLogArchive(hLog?.getPointer(this), pszBaseLogFileName?.getPointer(this), cLen, plsnLow?.getPointer(this), plsnHigh?.getPointer(this), pcActualLength?.getPointer(this), poffBaseLogFileData?.getPointer(this), pcbBaseLogFileLength?.getPointer(this), plsnBase?.getPointer(this), plsnLast?.getPointer(this), plsnCurrentArchiveTail?.getPointer(this), ppvArchiveContext?.getPointer(this)) }

fun ReadLogArchiveMetadata(pvArchiveContext: CPointer<*>?, cbOffset: UInt, cbBytesToRead: UInt, pbReadBuffer: CPointer<*>?, pcbBytesRead: CPointer<*>?): Int = proc(procs, 174, "clfsw32.dll", "ReadLogArchiveMetadata").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pvArchiveContext), cbOffset.toInt(), cbBytesToRead.toInt(), address(pbReadBuffer), address(pcbBytesRead))

fun ReadLogArchiveMetadata(pvArchiveContext: CValuesRef<*>?, cbOffset: UInt, cbBytesToRead: UInt, pbReadBuffer: CValuesRef<*>?, pcbBytesRead: CValuesRef<*>?): Int = memScoped { ReadLogArchiveMetadata(pvArchiveContext?.getPointer(this), cbOffset, cbBytesToRead, pbReadBuffer?.getPointer(this), pcbBytesRead?.getPointer(this)) }

fun GetNextLogArchiveExtent(pvArchiveContext: CPointer<*>?, rgadExtent: CPointer<*>?, cDescriptors: UInt, pcDescriptorsReturned: CPointer<*>?): Int = proc(procs, 175, "clfsw32.dll", "GetNextLogArchiveExtent").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pvArchiveContext), address(rgadExtent), cDescriptors.toInt(), address(pcDescriptorsReturned))

fun GetNextLogArchiveExtent(pvArchiveContext: CValuesRef<*>?, rgadExtent: CValuesRef<*>?, cDescriptors: UInt, pcDescriptorsReturned: CValuesRef<*>?): Int = memScoped { GetNextLogArchiveExtent(pvArchiveContext?.getPointer(this), rgadExtent?.getPointer(this), cDescriptors, pcDescriptorsReturned?.getPointer(this)) }

fun TerminateLogArchive(pvArchiveContext: CPointer<*>?): Int = proc(procs, 176, "clfsw32.dll", "TerminateLogArchive").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvArchiveContext))

fun TerminateLogArchive(pvArchiveContext: CValuesRef<*>?): Int = memScoped { TerminateLogArchive(pvArchiveContext?.getPointer(this)) }

fun ValidateLog(pszLogFileName: CPointer<*>?, psaLogFile: CPointer<*>?, pinfoBuffer: CPointer<*>?, pcbBuffer: CPointer<*>?): Int = proc(procs, 177, "clfsw32.dll", "ValidateLog").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszLogFileName), address(psaLogFile), address(pinfoBuffer), address(pcbBuffer))

fun ValidateLog(pszLogFileName: CValuesRef<*>?, psaLogFile: CValuesRef<*>?, pinfoBuffer: CValuesRef<*>?, pcbBuffer: CValuesRef<*>?): Int = memScoped { ValidateLog(pszLogFileName?.getPointer(this), psaLogFile?.getPointer(this), pinfoBuffer?.getPointer(this), pcbBuffer?.getPointer(this)) }

fun GetLogContainerName(hLog: CPointer<*>?, cidLogicalContainer: UInt, pwstrContainerName: CPointer<*>?, cLenContainerName: UInt, pcActualLenContainerName: CPointer<*>?): Int = proc(procs, 178, "clfsw32.dll", "GetLogContainerName").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hLog), cidLogicalContainer.toInt(), address(pwstrContainerName), cLenContainerName.toInt(), address(pcActualLenContainerName))

fun GetLogContainerName(hLog: CValuesRef<*>?, cidLogicalContainer: UInt, pwstrContainerName: CValuesRef<*>?, cLenContainerName: UInt, pcActualLenContainerName: CValuesRef<*>?): Int = memScoped { GetLogContainerName(hLog?.getPointer(this), cidLogicalContainer, pwstrContainerName?.getPointer(this), cLenContainerName, pcActualLenContainerName?.getPointer(this)) }

fun GetLogIoStatistics(hLog: CPointer<*>?, pvStatsBuffer: CPointer<*>?, cbStatsBuffer: UInt, eStatsClass: Int, pcbStatsWritten: CPointer<*>?): Int = proc(procs, 179, "clfsw32.dll", "GetLogIoStatistics").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hLog), address(pvStatsBuffer), cbStatsBuffer.toInt(), eStatsClass, address(pcbStatsWritten))

fun GetLogIoStatistics(hLog: CValuesRef<*>?, pvStatsBuffer: CValuesRef<*>?, cbStatsBuffer: UInt, eStatsClass: Int, pcbStatsWritten: CValuesRef<*>?): Int = memScoped { GetLogIoStatistics(hLog?.getPointer(this), pvStatsBuffer?.getPointer(this), cbStatsBuffer, eStatsClass, pcbStatsWritten?.getPointer(this)) }

fun RegisterManageableLogClient(hLog: CPointer<*>?, pCallbacks: CPointer<*>?): Int = proc(procs, 180, "clfsw32.dll", "RegisterManageableLogClient").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hLog), address(pCallbacks))

fun RegisterManageableLogClient(hLog: CValuesRef<*>?, pCallbacks: CValuesRef<*>?): Int = memScoped { RegisterManageableLogClient(hLog?.getPointer(this), pCallbacks?.getPointer(this)) }

fun DeregisterManageableLogClient(hLog: CPointer<*>?): Int = proc(procs, 181, "clfsw32.dll", "DeregisterManageableLogClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLog))

fun DeregisterManageableLogClient(hLog: CValuesRef<*>?): Int = memScoped { DeregisterManageableLogClient(hLog?.getPointer(this)) }

fun ReadLogNotification(hLog: CPointer<*>?, pNotification: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 182, "clfsw32.dll", "ReadLogNotification").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLog), address(pNotification), address(lpOverlapped))

fun ReadLogNotification(hLog: CValuesRef<*>?, pNotification: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { ReadLogNotification(hLog?.getPointer(this), pNotification?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun InstallLogPolicy(hLog: CPointer<*>?, pPolicy: CPointer<*>?): Int = proc(procs, 183, "clfsw32.dll", "InstallLogPolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hLog), address(pPolicy))

fun InstallLogPolicy(hLog: CValuesRef<*>?, pPolicy: CValuesRef<*>?): Int = memScoped { InstallLogPolicy(hLog?.getPointer(this), pPolicy?.getPointer(this)) }

fun RemoveLogPolicy(hLog: CPointer<*>?, ePolicyType: Int): Int = proc(procs, 184, "clfsw32.dll", "RemoveLogPolicy").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hLog), ePolicyType)

fun RemoveLogPolicy(hLog: CValuesRef<*>?, ePolicyType: Int): Int = memScoped { RemoveLogPolicy(hLog?.getPointer(this), ePolicyType) }

fun QueryLogPolicy(hLog: CPointer<*>?, ePolicyType: Int, pPolicyBuffer: CPointer<*>?, pcbPolicyBuffer: CPointer<*>?): Int = proc(procs, 185, "clfsw32.dll", "QueryLogPolicy").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hLog), ePolicyType, address(pPolicyBuffer), address(pcbPolicyBuffer))

fun QueryLogPolicy(hLog: CValuesRef<*>?, ePolicyType: Int, pPolicyBuffer: CValuesRef<*>?, pcbPolicyBuffer: CValuesRef<*>?): Int = memScoped { QueryLogPolicy(hLog?.getPointer(this), ePolicyType, pPolicyBuffer?.getPointer(this), pcbPolicyBuffer?.getPointer(this)) }

fun SetLogFileSizeWithPolicy(hLog: CPointer<*>?, pDesiredSize: CPointer<*>?, pResultingSize: CPointer<*>?): Int = proc(procs, 186, "clfsw32.dll", "SetLogFileSizeWithPolicy").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLog), address(pDesiredSize), address(pResultingSize))

fun SetLogFileSizeWithPolicy(hLog: CValuesRef<*>?, pDesiredSize: CValuesRef<*>?, pResultingSize: CValuesRef<*>?): Int = memScoped { SetLogFileSizeWithPolicy(hLog?.getPointer(this), pDesiredSize?.getPointer(this), pResultingSize?.getPointer(this)) }

fun HandleLogFull(hLog: CPointer<*>?): Int = proc(procs, 187, "clfsw32.dll", "HandleLogFull").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLog))

fun HandleLogFull(hLog: CValuesRef<*>?): Int = memScoped { HandleLogFull(hLog?.getPointer(this)) }

fun LogTailAdvanceFailure(hLog: CPointer<*>?, dwReason: UInt): Int = proc(procs, 188, "clfsw32.dll", "LogTailAdvanceFailure").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hLog), dwReason.toInt())

fun LogTailAdvanceFailure(hLog: CValuesRef<*>?, dwReason: UInt): Int = memScoped { LogTailAdvanceFailure(hLog?.getPointer(this), dwReason) }

fun RegisterForLogWriteNotification(hLog: CPointer<*>?, cbThreshold: UInt, fEnable: Int): Int = proc(procs, 189, "clfsw32.dll", "RegisterForLogWriteNotification").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hLog), cbThreshold.toInt(), fEnable)

fun RegisterForLogWriteNotification(hLog: CValuesRef<*>?, cbThreshold: UInt, fEnable: Int): Int = memScoped { RegisterForLogWriteNotification(hLog?.getPointer(this), cbThreshold, fEnable) }

fun QueryUsersOnEncryptedFile(lpFileName: CPointer<*>?, pUsers: CPointer<*>?): UInt = proc(procs, 190, "ADVAPI32.dll", "QueryUsersOnEncryptedFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(pUsers)).toUInt()

fun QueryUsersOnEncryptedFile(lpFileName: CValuesRef<*>?, pUsers: CValuesRef<*>?): UInt = memScoped { QueryUsersOnEncryptedFile(lpFileName?.getPointer(this), pUsers?.getPointer(this)) }

fun QueryRecoveryAgentsOnEncryptedFile(lpFileName: CPointer<*>?, pRecoveryAgents: CPointer<*>?): UInt = proc(procs, 191, "ADVAPI32.dll", "QueryRecoveryAgentsOnEncryptedFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(pRecoveryAgents)).toUInt()

fun QueryRecoveryAgentsOnEncryptedFile(lpFileName: CValuesRef<*>?, pRecoveryAgents: CValuesRef<*>?): UInt = memScoped { QueryRecoveryAgentsOnEncryptedFile(lpFileName?.getPointer(this), pRecoveryAgents?.getPointer(this)) }

fun RemoveUsersFromEncryptedFile(lpFileName: CPointer<*>?, pHashes: CPointer<*>?): UInt = proc(procs, 192, "ADVAPI32.dll", "RemoveUsersFromEncryptedFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(pHashes)).toUInt()

fun RemoveUsersFromEncryptedFile(lpFileName: CValuesRef<*>?, pHashes: CValuesRef<*>?): UInt = memScoped { RemoveUsersFromEncryptedFile(lpFileName?.getPointer(this), pHashes?.getPointer(this)) }

fun AddUsersToEncryptedFile(lpFileName: CPointer<*>?, pEncryptionCertificates: CPointer<*>?): UInt = proc(procs, 193, "ADVAPI32.dll", "AddUsersToEncryptedFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(pEncryptionCertificates)).toUInt()

fun AddUsersToEncryptedFile(lpFileName: CValuesRef<*>?, pEncryptionCertificates: CValuesRef<*>?): UInt = memScoped { AddUsersToEncryptedFile(lpFileName?.getPointer(this), pEncryptionCertificates?.getPointer(this)) }

fun SetUserFileEncryptionKey(pEncryptionCertificate: CPointer<*>?): UInt = proc(procs, 194, "ADVAPI32.dll", "SetUserFileEncryptionKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(pEncryptionCertificate)).toUInt()

fun SetUserFileEncryptionKey(pEncryptionCertificate: CValuesRef<*>?): UInt = memScoped { SetUserFileEncryptionKey(pEncryptionCertificate?.getPointer(this)) }

fun SetUserFileEncryptionKeyEx(pEncryptionCertificate: CPointer<*>?, dwCapabilities: UInt, dwFlags: UInt, pvReserved: CPointer<*>?): UInt = proc(procs, 195, "ADVAPI32.dll", "SetUserFileEncryptionKeyEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pEncryptionCertificate), dwCapabilities.toInt(), dwFlags.toInt(), address(pvReserved)).toUInt()

fun SetUserFileEncryptionKeyEx(pEncryptionCertificate: CValuesRef<*>?, dwCapabilities: UInt, dwFlags: UInt, pvReserved: CValuesRef<*>?): UInt = memScoped { SetUserFileEncryptionKeyEx(pEncryptionCertificate?.getPointer(this), dwCapabilities, dwFlags, pvReserved?.getPointer(this)) }

fun FreeEncryptionCertificateHashList(pUsers: CPointer<*>?): Unit = proc(procs, 196, "ADVAPI32.dll", "FreeEncryptionCertificateHashList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pUsers))

fun FreeEncryptionCertificateHashList(pUsers: CValuesRef<*>?): Unit = memScoped { FreeEncryptionCertificateHashList(pUsers?.getPointer(this)) }

fun EncryptionDisable(DirPath: CPointer<*>?, Disable: Int): Int = proc(procs, 197, "ADVAPI32.dll", "EncryptionDisable").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(DirPath), Disable)

fun EncryptionDisable(DirPath: CValuesRef<*>?, Disable: Int): Int = memScoped { EncryptionDisable(DirPath?.getPointer(this), Disable) }

fun DuplicateEncryptionInfoFile(SrcFileName: CPointer<*>?, DstFileName: CPointer<*>?, dwCreationDistribution: UInt, dwAttributes: UInt, lpSecurityAttributes: CPointer<*>?): UInt = proc(procs, 198, "ADVAPI32.dll", "DuplicateEncryptionInfoFile").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(SrcFileName), address(DstFileName), dwCreationDistribution.toInt(), dwAttributes.toInt(), address(lpSecurityAttributes)).toUInt()

fun DuplicateEncryptionInfoFile(SrcFileName: CValuesRef<*>?, DstFileName: CValuesRef<*>?, dwCreationDistribution: UInt, dwAttributes: UInt, lpSecurityAttributes: CValuesRef<*>?): UInt = memScoped { DuplicateEncryptionInfoFile(SrcFileName?.getPointer(this), DstFileName?.getPointer(this), dwCreationDistribution, dwAttributes, lpSecurityAttributes?.getPointer(this)) }

fun GetEncryptedFileMetadata(lpFileName: CPointer<*>?, pcbMetadata: CPointer<*>?, ppbMetadata: CPointer<*>?): UInt = proc(procs, 199, "ADVAPI32.dll", "GetEncryptedFileMetadata").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileName), address(pcbMetadata), address(ppbMetadata)).toUInt()

fun GetEncryptedFileMetadata(lpFileName: CValuesRef<*>?, pcbMetadata: CValuesRef<*>?, ppbMetadata: CValuesRef<*>?): UInt = memScoped { GetEncryptedFileMetadata(lpFileName?.getPointer(this), pcbMetadata?.getPointer(this), ppbMetadata?.getPointer(this)) }

fun SetEncryptedFileMetadata(lpFileName: CPointer<*>?, pbOldMetadata: CPointer<*>?, pbNewMetadata: CPointer<*>?, pOwnerHash: CPointer<*>?, dwOperation: UInt, pCertificatesAdded: CPointer<*>?): UInt = proc(procs, 200, "ADVAPI32.dll", "SetEncryptedFileMetadata").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpFileName), address(pbOldMetadata), address(pbNewMetadata), address(pOwnerHash), dwOperation.toInt(), address(pCertificatesAdded)).toUInt()

fun SetEncryptedFileMetadata(lpFileName: CValuesRef<*>?, pbOldMetadata: CValuesRef<*>?, pbNewMetadata: CValuesRef<*>?, pOwnerHash: CValuesRef<*>?, dwOperation: UInt, pCertificatesAdded: CValuesRef<*>?): UInt = memScoped { SetEncryptedFileMetadata(lpFileName?.getPointer(this), pbOldMetadata?.getPointer(this), pbNewMetadata?.getPointer(this), pOwnerHash?.getPointer(this), dwOperation, pCertificatesAdded?.getPointer(this)) }

fun FreeEncryptedFileMetadata(pbMetadata: CPointer<*>?): Unit = proc(procs, 201, "ADVAPI32.dll", "FreeEncryptedFileMetadata").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pbMetadata))

fun FreeEncryptedFileMetadata(pbMetadata: CValuesRef<*>?): Unit = memScoped { FreeEncryptedFileMetadata(pbMetadata?.getPointer(this)) }

fun LZStart(): Int = proc(procs, 202, "KERNEL32.dll", "LZStart").toCPointer<CFunction<() -> Int>>()!!()

fun LZDone(): Unit = proc(procs, 203, "KERNEL32.dll", "LZDone").toCPointer<CFunction<() -> Unit>>()!!()

fun CopyLZFile(hfSource: Int, hfDest: Int): Int = proc(procs, 204, "KERNEL32.dll", "CopyLZFile").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hfSource, hfDest)

fun LZCopy(hfSource: Int, hfDest: Int): Int = proc(procs, 205, "KERNEL32.dll", "LZCopy").toCPointer<CFunction<(Int, Int) -> Int>>()!!(hfSource, hfDest)

fun LZInit(hfSource: Int): Int = proc(procs, 206, "KERNEL32.dll", "LZInit").toCPointer<CFunction<(Int) -> Int>>()!!(hfSource)

fun GetExpandedNameA(lpszSource: CPointer<*>?, lpszBuffer: CPointer<*>?): Int = proc(procs, 207, "KERNEL32.dll", "GetExpandedNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszSource), address(lpszBuffer))

fun GetExpandedNameA(lpszSource: CValuesRef<*>?, lpszBuffer: CValuesRef<*>?): Int = memScoped { GetExpandedNameA(lpszSource?.getPointer(this), lpszBuffer?.getPointer(this)) }

fun GetExpandedNameW(lpszSource: CPointer<*>?, lpszBuffer: CPointer<*>?): Int = proc(procs, 208, "KERNEL32.dll", "GetExpandedNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszSource), address(lpszBuffer))

fun GetExpandedNameW(lpszSource: CValuesRef<*>?, lpszBuffer: CValuesRef<*>?): Int = memScoped { GetExpandedNameW(lpszSource?.getPointer(this), lpszBuffer?.getPointer(this)) }

fun LZOpenFileA(lpFileName: CPointer<*>?, lpReOpenBuf: CPointer<*>?, wStyle: UShort): Int = proc(procs, 209, "KERNEL32.dll", "LZOpenFileA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpFileName), address(lpReOpenBuf), wStyle.toInt())

fun LZOpenFileA(lpFileName: CValuesRef<*>?, lpReOpenBuf: CValuesRef<*>?, wStyle: UShort): Int = memScoped { LZOpenFileA(lpFileName?.getPointer(this), lpReOpenBuf?.getPointer(this), wStyle) }

fun LZOpenFileW(lpFileName: CPointer<*>?, lpReOpenBuf: CPointer<*>?, wStyle: UShort): Int = proc(procs, 210, "KERNEL32.dll", "LZOpenFileW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpFileName), address(lpReOpenBuf), wStyle.toInt())

fun LZOpenFileW(lpFileName: CValuesRef<*>?, lpReOpenBuf: CValuesRef<*>?, wStyle: UShort): Int = memScoped { LZOpenFileW(lpFileName?.getPointer(this), lpReOpenBuf?.getPointer(this), wStyle) }

fun LZSeek(hFile: Int, lOffset: Int, iOrigin: Int): Int = proc(procs, 211, "KERNEL32.dll", "LZSeek").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(hFile, lOffset, iOrigin)

fun LZRead(hFile: Int, lpBuffer: CPointer<*>?, cbRead: Int): Int = proc(procs, 212, "KERNEL32.dll", "LZRead").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(hFile, address(lpBuffer), cbRead)

fun LZRead(hFile: Int, lpBuffer: CValuesRef<*>?, cbRead: Int): Int = memScoped { LZRead(hFile, lpBuffer?.getPointer(this), cbRead) }

fun LZClose(hFile: Int): Unit = proc(procs, 213, "KERNEL32.dll", "LZClose").toCPointer<CFunction<(Int) -> Unit>>()!!(hFile)

fun WofShouldCompressBinaries(Volume: CPointer<*>?, Algorithm: CPointer<*>?): Int = proc(procs, 214, "WOFUTIL.dll", "WofShouldCompressBinaries").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Volume), address(Algorithm))

fun WofShouldCompressBinaries(Volume: CValuesRef<*>?, Algorithm: CValuesRef<*>?): Int = memScoped { WofShouldCompressBinaries(Volume?.getPointer(this), Algorithm?.getPointer(this)) }

fun WofGetDriverVersion(FileOrVolumeHandle: CPointer<*>?, Provider: UInt, WofVersion: CPointer<*>?): Int = proc(procs, 215, "WOFUTIL.dll", "WofGetDriverVersion").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FileOrVolumeHandle), Provider.toInt(), address(WofVersion))

fun WofGetDriverVersion(FileOrVolumeHandle: CValuesRef<*>?, Provider: UInt, WofVersion: CValuesRef<*>?): Int = memScoped { WofGetDriverVersion(FileOrVolumeHandle?.getPointer(this), Provider, WofVersion?.getPointer(this)) }

fun WofSetFileDataLocation(FileHandle: CPointer<*>?, Provider: UInt, ExternalFileInfo: CPointer<*>?, Length: UInt): Int = proc(procs, 216, "WOFUTIL.dll", "WofSetFileDataLocation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(FileHandle), Provider.toInt(), address(ExternalFileInfo), Length.toInt())

fun WofSetFileDataLocation(FileHandle: CValuesRef<*>?, Provider: UInt, ExternalFileInfo: CValuesRef<*>?, Length: UInt): Int = memScoped { WofSetFileDataLocation(FileHandle?.getPointer(this), Provider, ExternalFileInfo?.getPointer(this), Length) }

fun WofIsExternalFile(FilePath: CPointer<*>?, IsExternalFile: CPointer<*>?, Provider: CPointer<*>?, ExternalFileInfo: CPointer<*>?, BufferLength: CPointer<*>?): Int = proc(procs, 217, "WOFUTIL.dll", "WofIsExternalFile").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(FilePath), address(IsExternalFile), address(Provider), address(ExternalFileInfo), address(BufferLength))

fun WofIsExternalFile(FilePath: CValuesRef<*>?, IsExternalFile: CValuesRef<*>?, Provider: CValuesRef<*>?, ExternalFileInfo: CValuesRef<*>?, BufferLength: CValuesRef<*>?): Int = memScoped { WofIsExternalFile(FilePath?.getPointer(this), IsExternalFile?.getPointer(this), Provider?.getPointer(this), ExternalFileInfo?.getPointer(this), BufferLength?.getPointer(this)) }

fun WofEnumEntries(VolumeName: CPointer<*>?, Provider: UInt, EnumProc: CPointer<*>?, UserData: CPointer<*>?): Int = proc(procs, 218, "WOFUTIL.dll", "WofEnumEntries").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VolumeName), Provider.toInt(), address(EnumProc), address(UserData))

fun WofEnumEntries(VolumeName: CValuesRef<*>?, Provider: UInt, EnumProc: CValuesRef<*>?, UserData: CValuesRef<*>?): Int = memScoped { WofEnumEntries(VolumeName?.getPointer(this), Provider, EnumProc?.getPointer(this), UserData?.getPointer(this)) }

fun WofWimAddEntry(VolumeName: CPointer<*>?, WimPath: CPointer<*>?, WimType: UInt, WimIndex: UInt, DataSourceId: CPointer<*>?): Int = proc(procs, 219, "WOFUTIL.dll", "WofWimAddEntry").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(VolumeName), address(WimPath), WimType.toInt(), WimIndex.toInt(), address(DataSourceId))

fun WofWimAddEntry(VolumeName: CValuesRef<*>?, WimPath: CValuesRef<*>?, WimType: UInt, WimIndex: UInt, DataSourceId: CValuesRef<*>?): Int = memScoped { WofWimAddEntry(VolumeName?.getPointer(this), WimPath?.getPointer(this), WimType, WimIndex, DataSourceId?.getPointer(this)) }

fun WofWimEnumFiles(VolumeName: CPointer<*>?, DataSourceId: Long, EnumProc: CPointer<*>?, UserData: CPointer<*>?): Int = proc(procs, 220, "WOFUTIL.dll", "WofWimEnumFiles").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(VolumeName), DataSourceId, address(EnumProc), address(UserData))

fun WofWimEnumFiles(VolumeName: CValuesRef<*>?, DataSourceId: Long, EnumProc: CValuesRef<*>?, UserData: CValuesRef<*>?): Int = memScoped { WofWimEnumFiles(VolumeName?.getPointer(this), DataSourceId, EnumProc?.getPointer(this), UserData?.getPointer(this)) }

fun WofWimSuspendEntry(VolumeName: CPointer<*>?, DataSourceId: Long): Int = proc(procs, 221, "WOFUTIL.dll", "WofWimSuspendEntry").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VolumeName), DataSourceId)

fun WofWimSuspendEntry(VolumeName: CValuesRef<*>?, DataSourceId: Long): Int = memScoped { WofWimSuspendEntry(VolumeName?.getPointer(this), DataSourceId) }

fun WofWimRemoveEntry(VolumeName: CPointer<*>?, DataSourceId: Long): Int = proc(procs, 222, "WOFUTIL.dll", "WofWimRemoveEntry").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VolumeName), DataSourceId)

fun WofWimRemoveEntry(VolumeName: CValuesRef<*>?, DataSourceId: Long): Int = memScoped { WofWimRemoveEntry(VolumeName?.getPointer(this), DataSourceId) }

fun WofWimUpdateEntry(VolumeName: CPointer<*>?, DataSourceId: Long, NewWimPath: CPointer<*>?): Int = proc(procs, 223, "WOFUTIL.dll", "WofWimUpdateEntry").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(VolumeName), DataSourceId, address(NewWimPath))

fun WofWimUpdateEntry(VolumeName: CValuesRef<*>?, DataSourceId: Long, NewWimPath: CValuesRef<*>?): Int = memScoped { WofWimUpdateEntry(VolumeName?.getPointer(this), DataSourceId, NewWimPath?.getPointer(this)) }

fun WofFileEnumFiles(VolumeName: CPointer<*>?, Algorithm: UInt, EnumProc: CPointer<*>?, UserData: CPointer<*>?): Int = proc(procs, 224, "WOFUTIL.dll", "WofFileEnumFiles").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VolumeName), Algorithm.toInt(), address(EnumProc), address(UserData))

fun WofFileEnumFiles(VolumeName: CValuesRef<*>?, Algorithm: UInt, EnumProc: CValuesRef<*>?, UserData: CValuesRef<*>?): Int = memScoped { WofFileEnumFiles(VolumeName?.getPointer(this), Algorithm, EnumProc?.getPointer(this), UserData?.getPointer(this)) }

fun TxfLogCreateFileReadContext(LogPath: CPointer<*>?, BeginningLsn: CValue<CLS_LSN>, EndingLsn: CValue<CLS_LSN>, TxfFileId: CPointer<*>?, TxfLogContext: CPointer<*>?): Int = memScoped { proc(procs, 225, "txfw32.dll", "TxfLogCreateFileReadContext").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(LogPath), byValue(BeginningLsn.getPointer(this), sizeOf<CLS_LSN>()), byValue(EndingLsn.getPointer(this), sizeOf<CLS_LSN>()), address(TxfFileId), address(TxfLogContext)) }

fun TxfLogCreateFileReadContext(LogPath: CValuesRef<*>?, BeginningLsn: CValue<CLS_LSN>, EndingLsn: CValue<CLS_LSN>, TxfFileId: CValuesRef<*>?, TxfLogContext: CValuesRef<*>?): Int = memScoped { TxfLogCreateFileReadContext(LogPath?.getPointer(this), BeginningLsn, EndingLsn, TxfFileId?.getPointer(this), TxfLogContext?.getPointer(this)) }

fun TxfLogCreateRangeReadContext(LogPath: CPointer<*>?, BeginningLsn: CValue<CLS_LSN>, EndingLsn: CValue<CLS_LSN>, BeginningVirtualClock: CPointer<*>?, EndingVirtualClock: CPointer<*>?, RecordTypeMask: UInt, TxfLogContext: CPointer<*>?): Int = memScoped { proc(procs, 226, "txfw32.dll", "TxfLogCreateRangeReadContext").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(LogPath), byValue(BeginningLsn.getPointer(this), sizeOf<CLS_LSN>()), byValue(EndingLsn.getPointer(this), sizeOf<CLS_LSN>()), address(BeginningVirtualClock), address(EndingVirtualClock), RecordTypeMask.toInt(), address(TxfLogContext)) }

fun TxfLogCreateRangeReadContext(LogPath: CValuesRef<*>?, BeginningLsn: CValue<CLS_LSN>, EndingLsn: CValue<CLS_LSN>, BeginningVirtualClock: CValuesRef<*>?, EndingVirtualClock: CValuesRef<*>?, RecordTypeMask: UInt, TxfLogContext: CValuesRef<*>?): Int = memScoped { TxfLogCreateRangeReadContext(LogPath?.getPointer(this), BeginningLsn, EndingLsn, BeginningVirtualClock?.getPointer(this), EndingVirtualClock?.getPointer(this), RecordTypeMask, TxfLogContext?.getPointer(this)) }

fun TxfLogDestroyReadContext(TxfLogContext: CPointer<*>?): Int = proc(procs, 227, "txfw32.dll", "TxfLogDestroyReadContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(TxfLogContext))

fun TxfLogDestroyReadContext(TxfLogContext: CValuesRef<*>?): Int = memScoped { TxfLogDestroyReadContext(TxfLogContext?.getPointer(this)) }

fun TxfLogReadRecords(TxfLogContext: CPointer<*>?, BufferLength: UInt, Buffer: CPointer<*>?, BytesUsed: CPointer<*>?, RecordCount: CPointer<*>?): Int = proc(procs, 228, "txfw32.dll", "TxfLogReadRecords").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(TxfLogContext), BufferLength.toInt(), address(Buffer), address(BytesUsed), address(RecordCount))

fun TxfLogReadRecords(TxfLogContext: CValuesRef<*>?, BufferLength: UInt, Buffer: CValuesRef<*>?, BytesUsed: CValuesRef<*>?, RecordCount: CValuesRef<*>?): Int = memScoped { TxfLogReadRecords(TxfLogContext?.getPointer(this), BufferLength, Buffer?.getPointer(this), BytesUsed?.getPointer(this), RecordCount?.getPointer(this)) }

fun TxfReadMetadataInfo(FileHandle: CPointer<*>?, TxfFileId: CPointer<*>?, LastLsn: CPointer<*>?, TransactionState: CPointer<*>?, LockingTransaction: CPointer<*>?): Int = proc(procs, 229, "txfw32.dll", "TxfReadMetadataInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(FileHandle), address(TxfFileId), address(LastLsn), address(TransactionState), address(LockingTransaction))

fun TxfReadMetadataInfo(FileHandle: CValuesRef<*>?, TxfFileId: CValuesRef<*>?, LastLsn: CValuesRef<*>?, TransactionState: CValuesRef<*>?, LockingTransaction: CValuesRef<*>?): Int = memScoped { TxfReadMetadataInfo(FileHandle?.getPointer(this), TxfFileId?.getPointer(this), LastLsn?.getPointer(this), TransactionState?.getPointer(this), LockingTransaction?.getPointer(this)) }

fun TxfLogRecordGetFileName(RecordBuffer: CPointer<*>?, RecordBufferLengthInBytes: UInt, NameBuffer: CPointer<*>?, NameBufferLengthInBytes: CPointer<*>?, TxfId: CPointer<*>?): Int = proc(procs, 230, "txfw32.dll", "TxfLogRecordGetFileName").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(RecordBuffer), RecordBufferLengthInBytes.toInt(), address(NameBuffer), address(NameBufferLengthInBytes), address(TxfId))

fun TxfLogRecordGetFileName(RecordBuffer: CValuesRef<*>?, RecordBufferLengthInBytes: UInt, NameBuffer: CValuesRef<*>?, NameBufferLengthInBytes: CValuesRef<*>?, TxfId: CValuesRef<*>?): Int = memScoped { TxfLogRecordGetFileName(RecordBuffer?.getPointer(this), RecordBufferLengthInBytes, NameBuffer?.getPointer(this), NameBufferLengthInBytes?.getPointer(this), TxfId?.getPointer(this)) }

fun TxfLogRecordGetGenericType(RecordBuffer: CPointer<*>?, RecordBufferLengthInBytes: UInt, GenericType: CPointer<*>?, VirtualClock: CPointer<*>?): Int = proc(procs, 231, "txfw32.dll", "TxfLogRecordGetGenericType").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(RecordBuffer), RecordBufferLengthInBytes.toInt(), address(GenericType), address(VirtualClock))

fun TxfLogRecordGetGenericType(RecordBuffer: CValuesRef<*>?, RecordBufferLengthInBytes: UInt, GenericType: CValuesRef<*>?, VirtualClock: CValuesRef<*>?): Int = memScoped { TxfLogRecordGetGenericType(RecordBuffer?.getPointer(this), RecordBufferLengthInBytes, GenericType?.getPointer(this), VirtualClock?.getPointer(this)) }

fun TxfSetThreadMiniVersionForCreate(MiniVersion: UShort): Unit = proc(procs, 232, "txfw32.dll", "TxfSetThreadMiniVersionForCreate").toCPointer<CFunction<(Int) -> Unit>>()!!(MiniVersion.toInt())

fun TxfGetThreadMiniVersionForCreate(MiniVersion: CPointer<*>?): Unit = proc(procs, 233, "txfw32.dll", "TxfGetThreadMiniVersionForCreate").toCPointer<CFunction<(Long) -> Unit>>()!!(address(MiniVersion))

fun TxfGetThreadMiniVersionForCreate(MiniVersion: CValuesRef<*>?): Unit = memScoped { TxfGetThreadMiniVersionForCreate(MiniVersion?.getPointer(this)) }

fun CreateTransaction(lpTransactionAttributes: CPointer<*>?, UOW: CPointer<*>?, CreateOptions: UInt, IsolationLevel: UInt, IsolationFlags: UInt, Timeout: UInt, Description: CPointer<*>?): COpaquePointer? = proc(procs, 234, "ktmw32.dll", "CreateTransaction").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Long>>()!!(address(lpTransactionAttributes), address(UOW), CreateOptions.toInt(), IsolationLevel.toInt(), IsolationFlags.toInt(), Timeout.toInt(), address(Description)).toCPointer<COpaque>()

fun CreateTransaction(lpTransactionAttributes: CValuesRef<*>?, UOW: CValuesRef<*>?, CreateOptions: UInt, IsolationLevel: UInt, IsolationFlags: UInt, Timeout: UInt, Description: CValuesRef<*>?): COpaquePointer? = memScoped { CreateTransaction(lpTransactionAttributes?.getPointer(this), UOW?.getPointer(this), CreateOptions, IsolationLevel, IsolationFlags, Timeout, Description?.getPointer(this)) }

fun OpenTransaction(dwDesiredAccess: UInt, TransactionId: CPointer<*>?): COpaquePointer? = proc(procs, 235, "ktmw32.dll", "OpenTransaction").toCPointer<CFunction<(Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), address(TransactionId)).toCPointer<COpaque>()

fun OpenTransaction(dwDesiredAccess: UInt, TransactionId: CValuesRef<*>?): COpaquePointer? = memScoped { OpenTransaction(dwDesiredAccess, TransactionId?.getPointer(this)) }

fun CommitTransaction(TransactionHandle: CPointer<*>?): Int = proc(procs, 236, "ktmw32.dll", "CommitTransaction").toCPointer<CFunction<(Long) -> Int>>()!!(address(TransactionHandle))

fun CommitTransaction(TransactionHandle: CValuesRef<*>?): Int = memScoped { CommitTransaction(TransactionHandle?.getPointer(this)) }

fun CommitTransactionAsync(TransactionHandle: CPointer<*>?): Int = proc(procs, 237, "ktmw32.dll", "CommitTransactionAsync").toCPointer<CFunction<(Long) -> Int>>()!!(address(TransactionHandle))

fun CommitTransactionAsync(TransactionHandle: CValuesRef<*>?): Int = memScoped { CommitTransactionAsync(TransactionHandle?.getPointer(this)) }

fun RollbackTransaction(TransactionHandle: CPointer<*>?): Int = proc(procs, 238, "ktmw32.dll", "RollbackTransaction").toCPointer<CFunction<(Long) -> Int>>()!!(address(TransactionHandle))

fun RollbackTransaction(TransactionHandle: CValuesRef<*>?): Int = memScoped { RollbackTransaction(TransactionHandle?.getPointer(this)) }

fun RollbackTransactionAsync(TransactionHandle: CPointer<*>?): Int = proc(procs, 239, "ktmw32.dll", "RollbackTransactionAsync").toCPointer<CFunction<(Long) -> Int>>()!!(address(TransactionHandle))

fun RollbackTransactionAsync(TransactionHandle: CValuesRef<*>?): Int = memScoped { RollbackTransactionAsync(TransactionHandle?.getPointer(this)) }

fun GetTransactionId(TransactionHandle: CPointer<*>?, TransactionId: CPointer<*>?): Int = proc(procs, 240, "ktmw32.dll", "GetTransactionId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TransactionHandle), address(TransactionId))

fun GetTransactionId(TransactionHandle: CValuesRef<*>?, TransactionId: CValuesRef<*>?): Int = memScoped { GetTransactionId(TransactionHandle?.getPointer(this), TransactionId?.getPointer(this)) }

fun GetTransactionInformation(TransactionHandle: CPointer<*>?, Outcome: CPointer<*>?, IsolationLevel: CPointer<*>?, IsolationFlags: CPointer<*>?, Timeout: CPointer<*>?, BufferLength: UInt, Description: CPointer<*>?): Int = proc(procs, 241, "ktmw32.dll", "GetTransactionInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(TransactionHandle), address(Outcome), address(IsolationLevel), address(IsolationFlags), address(Timeout), BufferLength.toInt(), address(Description))

fun GetTransactionInformation(TransactionHandle: CValuesRef<*>?, Outcome: CValuesRef<*>?, IsolationLevel: CValuesRef<*>?, IsolationFlags: CValuesRef<*>?, Timeout: CValuesRef<*>?, BufferLength: UInt, Description: CValuesRef<*>?): Int = memScoped { GetTransactionInformation(TransactionHandle?.getPointer(this), Outcome?.getPointer(this), IsolationLevel?.getPointer(this), IsolationFlags?.getPointer(this), Timeout?.getPointer(this), BufferLength, Description?.getPointer(this)) }

fun SetTransactionInformation(TransactionHandle: CPointer<*>?, IsolationLevel: UInt, IsolationFlags: UInt, Timeout: UInt, Description: CPointer<*>?): Int = proc(procs, 242, "ktmw32.dll", "SetTransactionInformation").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(TransactionHandle), IsolationLevel.toInt(), IsolationFlags.toInt(), Timeout.toInt(), address(Description))

fun SetTransactionInformation(TransactionHandle: CValuesRef<*>?, IsolationLevel: UInt, IsolationFlags: UInt, Timeout: UInt, Description: CValuesRef<*>?): Int = memScoped { SetTransactionInformation(TransactionHandle?.getPointer(this), IsolationLevel, IsolationFlags, Timeout, Description?.getPointer(this)) }

fun CreateTransactionManager(lpTransactionAttributes: CPointer<*>?, LogFileName: CPointer<*>?, CreateOptions: UInt, CommitStrength: UInt): COpaquePointer? = proc(procs, 243, "ktmw32.dll", "CreateTransactionManager").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpTransactionAttributes), address(LogFileName), CreateOptions.toInt(), CommitStrength.toInt()).toCPointer<COpaque>()

fun CreateTransactionManager(lpTransactionAttributes: CValuesRef<*>?, LogFileName: CValuesRef<*>?, CreateOptions: UInt, CommitStrength: UInt): COpaquePointer? = memScoped { CreateTransactionManager(lpTransactionAttributes?.getPointer(this), LogFileName?.getPointer(this), CreateOptions, CommitStrength) }

fun OpenTransactionManager(LogFileName: CPointer<*>?, DesiredAccess: UInt, OpenOptions: UInt): COpaquePointer? = proc(procs, 244, "ktmw32.dll", "OpenTransactionManager").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(LogFileName), DesiredAccess.toInt(), OpenOptions.toInt()).toCPointer<COpaque>()

fun OpenTransactionManager(LogFileName: CValuesRef<*>?, DesiredAccess: UInt, OpenOptions: UInt): COpaquePointer? = memScoped { OpenTransactionManager(LogFileName?.getPointer(this), DesiredAccess, OpenOptions) }

fun OpenTransactionManagerById(TransactionManagerId: CPointer<*>?, DesiredAccess: UInt, OpenOptions: UInt): COpaquePointer? = proc(procs, 245, "ktmw32.dll", "OpenTransactionManagerById").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(TransactionManagerId), DesiredAccess.toInt(), OpenOptions.toInt()).toCPointer<COpaque>()

fun OpenTransactionManagerById(TransactionManagerId: CValuesRef<*>?, DesiredAccess: UInt, OpenOptions: UInt): COpaquePointer? = memScoped { OpenTransactionManagerById(TransactionManagerId?.getPointer(this), DesiredAccess, OpenOptions) }

fun RenameTransactionManager(LogFileName: CPointer<*>?, ExistingTransactionManagerGuid: CPointer<*>?): Int = proc(procs, 246, "ktmw32.dll", "RenameTransactionManager").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(LogFileName), address(ExistingTransactionManagerGuid))

fun RenameTransactionManager(LogFileName: CValuesRef<*>?, ExistingTransactionManagerGuid: CValuesRef<*>?): Int = memScoped { RenameTransactionManager(LogFileName?.getPointer(this), ExistingTransactionManagerGuid?.getPointer(this)) }

fun RollforwardTransactionManager(TransactionManagerHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 247, "ktmw32.dll", "RollforwardTransactionManager").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TransactionManagerHandle), address(TmVirtualClock))

fun RollforwardTransactionManager(TransactionManagerHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { RollforwardTransactionManager(TransactionManagerHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun RecoverTransactionManager(TransactionManagerHandle: CPointer<*>?): Int = proc(procs, 248, "ktmw32.dll", "RecoverTransactionManager").toCPointer<CFunction<(Long) -> Int>>()!!(address(TransactionManagerHandle))

fun RecoverTransactionManager(TransactionManagerHandle: CValuesRef<*>?): Int = memScoped { RecoverTransactionManager(TransactionManagerHandle?.getPointer(this)) }

fun GetCurrentClockTransactionManager(TransactionManagerHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 249, "ktmw32.dll", "GetCurrentClockTransactionManager").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TransactionManagerHandle), address(TmVirtualClock))

fun GetCurrentClockTransactionManager(TransactionManagerHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { GetCurrentClockTransactionManager(TransactionManagerHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun GetTransactionManagerId(TransactionManagerHandle: CPointer<*>?, TransactionManagerId: CPointer<*>?): Int = proc(procs, 250, "ktmw32.dll", "GetTransactionManagerId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TransactionManagerHandle), address(TransactionManagerId))

fun GetTransactionManagerId(TransactionManagerHandle: CValuesRef<*>?, TransactionManagerId: CValuesRef<*>?): Int = memScoped { GetTransactionManagerId(TransactionManagerHandle?.getPointer(this), TransactionManagerId?.getPointer(this)) }

fun CreateResourceManager(lpResourceManagerAttributes: CPointer<*>?, ResourceManagerId: CPointer<*>?, CreateOptions: UInt, TmHandle: CPointer<*>?, Description: CPointer<*>?): COpaquePointer? = proc(procs, 251, "ktmw32.dll", "CreateResourceManager").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(lpResourceManagerAttributes), address(ResourceManagerId), CreateOptions.toInt(), address(TmHandle), address(Description)).toCPointer<COpaque>()

fun CreateResourceManager(lpResourceManagerAttributes: CValuesRef<*>?, ResourceManagerId: CValuesRef<*>?, CreateOptions: UInt, TmHandle: CValuesRef<*>?, Description: CValuesRef<*>?): COpaquePointer? = memScoped { CreateResourceManager(lpResourceManagerAttributes?.getPointer(this), ResourceManagerId?.getPointer(this), CreateOptions, TmHandle?.getPointer(this), Description?.getPointer(this)) }

fun OpenResourceManager(dwDesiredAccess: UInt, TmHandle: CPointer<*>?, ResourceManagerId: CPointer<*>?): COpaquePointer? = proc(procs, 252, "ktmw32.dll", "OpenResourceManager").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(dwDesiredAccess.toInt(), address(TmHandle), address(ResourceManagerId)).toCPointer<COpaque>()

fun OpenResourceManager(dwDesiredAccess: UInt, TmHandle: CValuesRef<*>?, ResourceManagerId: CValuesRef<*>?): COpaquePointer? = memScoped { OpenResourceManager(dwDesiredAccess, TmHandle?.getPointer(this), ResourceManagerId?.getPointer(this)) }

fun RecoverResourceManager(ResourceManagerHandle: CPointer<*>?): Int = proc(procs, 253, "ktmw32.dll", "RecoverResourceManager").toCPointer<CFunction<(Long) -> Int>>()!!(address(ResourceManagerHandle))

fun RecoverResourceManager(ResourceManagerHandle: CValuesRef<*>?): Int = memScoped { RecoverResourceManager(ResourceManagerHandle?.getPointer(this)) }

fun GetNotificationResourceManager(ResourceManagerHandle: CPointer<*>?, TransactionNotification: CPointer<*>?, NotificationLength: UInt, dwMilliseconds: UInt, ReturnLength: CPointer<*>?): Int = proc(procs, 254, "ktmw32.dll", "GetNotificationResourceManager").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(ResourceManagerHandle), address(TransactionNotification), NotificationLength.toInt(), dwMilliseconds.toInt(), address(ReturnLength))

fun GetNotificationResourceManager(ResourceManagerHandle: CValuesRef<*>?, TransactionNotification: CValuesRef<*>?, NotificationLength: UInt, dwMilliseconds: UInt, ReturnLength: CValuesRef<*>?): Int = memScoped { GetNotificationResourceManager(ResourceManagerHandle?.getPointer(this), TransactionNotification?.getPointer(this), NotificationLength, dwMilliseconds, ReturnLength?.getPointer(this)) }

fun GetNotificationResourceManagerAsync(ResourceManagerHandle: CPointer<*>?, TransactionNotification: CPointer<*>?, TransactionNotificationLength: UInt, ReturnLength: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 255, "ktmw32.dll", "GetNotificationResourceManagerAsync").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(ResourceManagerHandle), address(TransactionNotification), TransactionNotificationLength.toInt(), address(ReturnLength), address(lpOverlapped))

fun GetNotificationResourceManagerAsync(ResourceManagerHandle: CValuesRef<*>?, TransactionNotification: CValuesRef<*>?, TransactionNotificationLength: UInt, ReturnLength: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { GetNotificationResourceManagerAsync(ResourceManagerHandle?.getPointer(this), TransactionNotification?.getPointer(this), TransactionNotificationLength, ReturnLength?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun SetResourceManagerCompletionPort(ResourceManagerHandle: CPointer<*>?, IoCompletionPortHandle: CPointer<*>?, CompletionKey: ULong): Int = proc(procs, 256, "ktmw32.dll", "SetResourceManagerCompletionPort").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ResourceManagerHandle), address(IoCompletionPortHandle), CompletionKey.toLong())

fun SetResourceManagerCompletionPort(ResourceManagerHandle: CValuesRef<*>?, IoCompletionPortHandle: CValuesRef<*>?, CompletionKey: ULong): Int = memScoped { SetResourceManagerCompletionPort(ResourceManagerHandle?.getPointer(this), IoCompletionPortHandle?.getPointer(this), CompletionKey) }

fun CreateEnlistment(lpEnlistmentAttributes: CPointer<*>?, ResourceManagerHandle: CPointer<*>?, TransactionHandle: CPointer<*>?, NotificationMask: UInt, CreateOptions: UInt, EnlistmentKey: CPointer<*>?): COpaquePointer? = proc(procs, 257, "ktmw32.dll", "CreateEnlistment").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Long>>()!!(address(lpEnlistmentAttributes), address(ResourceManagerHandle), address(TransactionHandle), NotificationMask.toInt(), CreateOptions.toInt(), address(EnlistmentKey)).toCPointer<COpaque>()

fun CreateEnlistment(lpEnlistmentAttributes: CValuesRef<*>?, ResourceManagerHandle: CValuesRef<*>?, TransactionHandle: CValuesRef<*>?, NotificationMask: UInt, CreateOptions: UInt, EnlistmentKey: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEnlistment(lpEnlistmentAttributes?.getPointer(this), ResourceManagerHandle?.getPointer(this), TransactionHandle?.getPointer(this), NotificationMask, CreateOptions, EnlistmentKey?.getPointer(this)) }

fun OpenEnlistment(dwDesiredAccess: UInt, ResourceManagerHandle: CPointer<*>?, EnlistmentId: CPointer<*>?): COpaquePointer? = proc(procs, 258, "ktmw32.dll", "OpenEnlistment").toCPointer<CFunction<(Int, Long, Long) -> Long>>()!!(dwDesiredAccess.toInt(), address(ResourceManagerHandle), address(EnlistmentId)).toCPointer<COpaque>()

fun OpenEnlistment(dwDesiredAccess: UInt, ResourceManagerHandle: CValuesRef<*>?, EnlistmentId: CValuesRef<*>?): COpaquePointer? = memScoped { OpenEnlistment(dwDesiredAccess, ResourceManagerHandle?.getPointer(this), EnlistmentId?.getPointer(this)) }

fun RecoverEnlistment(EnlistmentHandle: CPointer<*>?, EnlistmentKey: CPointer<*>?): Int = proc(procs, 259, "ktmw32.dll", "RecoverEnlistment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(EnlistmentKey))

fun RecoverEnlistment(EnlistmentHandle: CValuesRef<*>?, EnlistmentKey: CValuesRef<*>?): Int = memScoped { RecoverEnlistment(EnlistmentHandle?.getPointer(this), EnlistmentKey?.getPointer(this)) }

fun GetEnlistmentRecoveryInformation(EnlistmentHandle: CPointer<*>?, BufferSize: UInt, Buffer: CPointer<*>?, BufferUsed: CPointer<*>?): Int = proc(procs, 260, "ktmw32.dll", "GetEnlistmentRecoveryInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(EnlistmentHandle), BufferSize.toInt(), address(Buffer), address(BufferUsed))

fun GetEnlistmentRecoveryInformation(EnlistmentHandle: CValuesRef<*>?, BufferSize: UInt, Buffer: CValuesRef<*>?, BufferUsed: CValuesRef<*>?): Int = memScoped { GetEnlistmentRecoveryInformation(EnlistmentHandle?.getPointer(this), BufferSize, Buffer?.getPointer(this), BufferUsed?.getPointer(this)) }

fun GetEnlistmentId(EnlistmentHandle: CPointer<*>?, EnlistmentId: CPointer<*>?): Int = proc(procs, 261, "ktmw32.dll", "GetEnlistmentId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(EnlistmentId))

fun GetEnlistmentId(EnlistmentHandle: CValuesRef<*>?, EnlistmentId: CValuesRef<*>?): Int = memScoped { GetEnlistmentId(EnlistmentHandle?.getPointer(this), EnlistmentId?.getPointer(this)) }

fun SetEnlistmentRecoveryInformation(EnlistmentHandle: CPointer<*>?, BufferSize: UInt, Buffer: CPointer<*>?): Int = proc(procs, 262, "ktmw32.dll", "SetEnlistmentRecoveryInformation").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(EnlistmentHandle), BufferSize.toInt(), address(Buffer))

fun SetEnlistmentRecoveryInformation(EnlistmentHandle: CValuesRef<*>?, BufferSize: UInt, Buffer: CValuesRef<*>?): Int = memScoped { SetEnlistmentRecoveryInformation(EnlistmentHandle?.getPointer(this), BufferSize, Buffer?.getPointer(this)) }

fun PrepareEnlistment(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 263, "ktmw32.dll", "PrepareEnlistment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun PrepareEnlistment(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { PrepareEnlistment(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun PrePrepareEnlistment(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 264, "ktmw32.dll", "PrePrepareEnlistment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun PrePrepareEnlistment(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { PrePrepareEnlistment(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun CommitEnlistment(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 265, "ktmw32.dll", "CommitEnlistment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun CommitEnlistment(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { CommitEnlistment(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun RollbackEnlistment(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 266, "ktmw32.dll", "RollbackEnlistment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun RollbackEnlistment(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { RollbackEnlistment(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun PrePrepareComplete(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 267, "ktmw32.dll", "PrePrepareComplete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun PrePrepareComplete(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { PrePrepareComplete(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun PrepareComplete(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 268, "ktmw32.dll", "PrepareComplete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun PrepareComplete(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { PrepareComplete(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun ReadOnlyEnlistment(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 269, "ktmw32.dll", "ReadOnlyEnlistment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun ReadOnlyEnlistment(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { ReadOnlyEnlistment(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun CommitComplete(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 270, "ktmw32.dll", "CommitComplete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun CommitComplete(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { CommitComplete(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun RollbackComplete(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 271, "ktmw32.dll", "RollbackComplete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun RollbackComplete(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { RollbackComplete(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun SinglePhaseReject(EnlistmentHandle: CPointer<*>?, TmVirtualClock: CPointer<*>?): Int = proc(procs, 272, "ktmw32.dll", "SinglePhaseReject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(EnlistmentHandle), address(TmVirtualClock))

fun SinglePhaseReject(EnlistmentHandle: CValuesRef<*>?, TmVirtualClock: CValuesRef<*>?): Int = memScoped { SinglePhaseReject(EnlistmentHandle?.getPointer(this), TmVirtualClock?.getPointer(this)) }

fun NetShareAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 273, "NETAPI32.dll", "NetShareAdd").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetShareAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetShareAdd(servername?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetShareEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 274, "NETAPI32.dll", "NetShareEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetShareEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetShareEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetShareEnumSticky(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 275, "NETAPI32.dll", "NetShareEnumSticky").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetShareEnumSticky(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetShareEnumSticky(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetShareGetInfo(servername: CPointer<*>?, netname: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 276, "NETAPI32.dll", "NetShareGetInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(servername), address(netname), level.toInt(), address(bufptr)).toUInt()

fun NetShareGetInfo(servername: CValuesRef<*>?, netname: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetShareGetInfo(servername?.getPointer(this), netname?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetShareSetInfo(servername: CPointer<*>?, netname: CPointer<*>?, level: UInt, buf: CPointer<*>?, parm_err: CPointer<*>?): UInt = proc(procs, 277, "NETAPI32.dll", "NetShareSetInfo").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(servername), address(netname), level.toInt(), address(buf), address(parm_err)).toUInt()

fun NetShareSetInfo(servername: CValuesRef<*>?, netname: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?, parm_err: CValuesRef<*>?): UInt = memScoped { NetShareSetInfo(servername?.getPointer(this), netname?.getPointer(this), level, buf?.getPointer(this), parm_err?.getPointer(this)) }

fun NetShareDel(servername: CPointer<*>?, netname: CPointer<*>?, reserved: UInt): UInt = proc(procs, 278, "NETAPI32.dll", "NetShareDel").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(servername), address(netname), reserved.toInt()).toUInt()

fun NetShareDel(servername: CValuesRef<*>?, netname: CValuesRef<*>?, reserved: UInt): UInt = memScoped { NetShareDel(servername?.getPointer(this), netname?.getPointer(this), reserved) }

fun NetShareDelSticky(servername: CPointer<*>?, netname: CPointer<*>?, reserved: UInt): UInt = proc(procs, 279, "NETAPI32.dll", "NetShareDelSticky").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(servername), address(netname), reserved.toInt()).toUInt()

fun NetShareDelSticky(servername: CValuesRef<*>?, netname: CValuesRef<*>?, reserved: UInt): UInt = memScoped { NetShareDelSticky(servername?.getPointer(this), netname?.getPointer(this), reserved) }

fun NetShareCheck(servername: CPointer<*>?, device: CPointer<*>?, type: CPointer<*>?): UInt = proc(procs, 280, "NETAPI32.dll", "NetShareCheck").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(servername), address(device), address(type)).toUInt()

fun NetShareCheck(servername: CValuesRef<*>?, device: CValuesRef<*>?, type: CValuesRef<*>?): UInt = memScoped { NetShareCheck(servername?.getPointer(this), device?.getPointer(this), type?.getPointer(this)) }

fun NetShareDelEx(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?): UInt = proc(procs, 281, "NETAPI32.dll", "NetShareDelEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf)).toUInt()

fun NetShareDelEx(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?): UInt = memScoped { NetShareDelEx(servername?.getPointer(this), level, buf?.getPointer(this)) }

fun NetServerAliasAdd(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?): UInt = proc(procs, 282, "NETAPI32.dll", "NetServerAliasAdd").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf)).toUInt()

fun NetServerAliasAdd(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?): UInt = memScoped { NetServerAliasAdd(servername?.getPointer(this), level, buf?.getPointer(this)) }

fun NetServerAliasDel(servername: CPointer<*>?, level: UInt, buf: CPointer<*>?): UInt = proc(procs, 283, "NETAPI32.dll", "NetServerAliasDel").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(servername), level.toInt(), address(buf)).toUInt()

fun NetServerAliasDel(servername: CValuesRef<*>?, level: UInt, buf: CValuesRef<*>?): UInt = memScoped { NetServerAliasDel(servername?.getPointer(this), level, buf?.getPointer(this)) }

fun NetServerAliasEnum(servername: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resumehandle: CPointer<*>?): UInt = proc(procs, 284, "NETAPI32.dll", "NetServerAliasEnum").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resumehandle)).toUInt()

fun NetServerAliasEnum(servername: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resumehandle: CValuesRef<*>?): UInt = memScoped { NetServerAliasEnum(servername?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resumehandle?.getPointer(this)) }

fun NetSessionEnum(servername: CPointer<*>?, UncClientName: CPointer<*>?, username: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 285, "NETAPI32.dll", "NetSessionEnum").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), address(UncClientName), address(username), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetSessionEnum(servername: CValuesRef<*>?, UncClientName: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetSessionEnum(servername?.getPointer(this), UncClientName?.getPointer(this), username?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetSessionDel(servername: CPointer<*>?, UncClientName: CPointer<*>?, username: CPointer<*>?): UInt = proc(procs, 286, "NETAPI32.dll", "NetSessionDel").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(servername), address(UncClientName), address(username)).toUInt()

fun NetSessionDel(servername: CValuesRef<*>?, UncClientName: CValuesRef<*>?, username: CValuesRef<*>?): UInt = memScoped { NetSessionDel(servername?.getPointer(this), UncClientName?.getPointer(this), username?.getPointer(this)) }

fun NetSessionGetInfo(servername: CPointer<*>?, UncClientName: CPointer<*>?, username: CPointer<*>?, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 287, "NETAPI32.dll", "NetSessionGetInfo").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(servername), address(UncClientName), address(username), level.toInt(), address(bufptr)).toUInt()

fun NetSessionGetInfo(servername: CValuesRef<*>?, UncClientName: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetSessionGetInfo(servername?.getPointer(this), UncClientName?.getPointer(this), username?.getPointer(this), level, bufptr?.getPointer(this)) }

fun NetConnectionEnum(servername: CPointer<*>?, qualifier: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 288, "NETAPI32.dll", "NetConnectionEnum").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), address(qualifier), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetConnectionEnum(servername: CValuesRef<*>?, qualifier: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetConnectionEnum(servername?.getPointer(this), qualifier?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetFileClose(servername: CPointer<*>?, fileid: UInt): UInt = proc(procs, 289, "NETAPI32.dll", "NetFileClose").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(servername), fileid.toInt()).toUInt()

fun NetFileClose(servername: CValuesRef<*>?, fileid: UInt): UInt = memScoped { NetFileClose(servername?.getPointer(this), fileid) }

fun NetFileEnum(servername: CPointer<*>?, basepath: CPointer<*>?, username: CPointer<*>?, level: UInt, bufptr: CPointer<*>?, prefmaxlen: UInt, entriesread: CPointer<*>?, totalentries: CPointer<*>?, resume_handle: CPointer<*>?): UInt = proc(procs, 290, "NETAPI32.dll", "NetFileEnum").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(servername), address(basepath), address(username), level.toInt(), address(bufptr), prefmaxlen.toInt(), address(entriesread), address(totalentries), address(resume_handle)).toUInt()

fun NetFileEnum(servername: CValuesRef<*>?, basepath: CValuesRef<*>?, username: CValuesRef<*>?, level: UInt, bufptr: CValuesRef<*>?, prefmaxlen: UInt, entriesread: CValuesRef<*>?, totalentries: CValuesRef<*>?, resume_handle: CValuesRef<*>?): UInt = memScoped { NetFileEnum(servername?.getPointer(this), basepath?.getPointer(this), username?.getPointer(this), level, bufptr?.getPointer(this), prefmaxlen, entriesread?.getPointer(this), totalentries?.getPointer(this), resume_handle?.getPointer(this)) }

fun NetFileGetInfo(servername: CPointer<*>?, fileid: UInt, level: UInt, bufptr: CPointer<*>?): UInt = proc(procs, 291, "NETAPI32.dll", "NetFileGetInfo").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(servername), fileid.toInt(), level.toInt(), address(bufptr)).toUInt()

fun NetFileGetInfo(servername: CValuesRef<*>?, fileid: UInt, level: UInt, bufptr: CValuesRef<*>?): UInt = memScoped { NetFileGetInfo(servername?.getPointer(this), fileid, level, bufptr?.getPointer(this)) }

fun NetStatisticsGet(ServerName: CPointer<*>?, Service: CPointer<*>?, Level: UInt, Options: UInt, Buffer: CPointer<*>?): UInt = proc(procs, 292, "NETAPI32.dll", "NetStatisticsGet").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(ServerName), address(Service), Level.toInt(), Options.toInt(), address(Buffer)).toUInt()

fun NetStatisticsGet(ServerName: CValuesRef<*>?, Service: CValuesRef<*>?, Level: UInt, Options: UInt, Buffer: CValuesRef<*>?): UInt = memScoped { NetStatisticsGet(ServerName?.getPointer(this), Service?.getPointer(this), Level, Options, Buffer?.getPointer(this)) }

fun QueryIoRingCapabilities(capabilities: CPointer<*>?): Int = proc(procs, 293, "api-ms-win-core-ioring-l1-1-0.dll", "QueryIoRingCapabilities").toCPointer<CFunction<(Long) -> Int>>()!!(address(capabilities))

fun QueryIoRingCapabilities(capabilities: CValuesRef<*>?): Int = memScoped { QueryIoRingCapabilities(capabilities?.getPointer(this)) }

fun IsIoRingOpSupported(ioRing: CPointer<*>?, op0: Int): Int = proc(procs, 294, "api-ms-win-core-ioring-l1-1-0.dll", "IsIoRingOpSupported").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(ioRing), op0)

fun IsIoRingOpSupported(ioRing: CValuesRef<*>?, op0: Int): Int = memScoped { IsIoRingOpSupported(ioRing?.getPointer(this), op0) }

fun CreateIoRing(ioringVersion: Int, flags: CValue<IORING_CREATE_FLAGS>, submissionQueueSize: UInt, completionQueueSize: UInt, h: CPointer<*>?): Int = memScoped { proc(procs, 295, "api-ms-win-core-ioring-l1-1-0.dll", "CreateIoRing").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(ioringVersion, byValue(flags.getPointer(this), sizeOf<IORING_CREATE_FLAGS>()), submissionQueueSize.toInt(), completionQueueSize.toInt(), address(h)) }

fun CreateIoRing(ioringVersion: Int, flags: CValue<IORING_CREATE_FLAGS>, submissionQueueSize: UInt, completionQueueSize: UInt, h: CValuesRef<*>?): Int = memScoped { CreateIoRing(ioringVersion, flags, submissionQueueSize, completionQueueSize, h?.getPointer(this)) }

fun GetIoRingInfo(ioRing: CPointer<*>?, info: CPointer<*>?): Int = proc(procs, 296, "api-ms-win-core-ioring-l1-1-0.dll", "GetIoRingInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ioRing), address(info))

fun GetIoRingInfo(ioRing: CValuesRef<*>?, info: CValuesRef<*>?): Int = memScoped { GetIoRingInfo(ioRing?.getPointer(this), info?.getPointer(this)) }

fun SubmitIoRing(ioRing: CPointer<*>?, waitOperations: UInt, milliseconds: UInt, submittedEntries: CPointer<*>?): Int = proc(procs, 297, "api-ms-win-core-ioring-l1-1-0.dll", "SubmitIoRing").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ioRing), waitOperations.toInt(), milliseconds.toInt(), address(submittedEntries))

fun SubmitIoRing(ioRing: CValuesRef<*>?, waitOperations: UInt, milliseconds: UInt, submittedEntries: CValuesRef<*>?): Int = memScoped { SubmitIoRing(ioRing?.getPointer(this), waitOperations, milliseconds, submittedEntries?.getPointer(this)) }

fun CloseIoRing(ioRing: CPointer<*>?): Int = proc(procs, 298, "api-ms-win-core-ioring-l1-1-0.dll", "CloseIoRing").toCPointer<CFunction<(Long) -> Int>>()!!(address(ioRing))

fun CloseIoRing(ioRing: CValuesRef<*>?): Int = memScoped { CloseIoRing(ioRing?.getPointer(this)) }

fun PopIoRingCompletion(ioRing: CPointer<*>?, cqe: CPointer<*>?): Int = proc(procs, 299, "api-ms-win-core-ioring-l1-1-0.dll", "PopIoRingCompletion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ioRing), address(cqe))

fun PopIoRingCompletion(ioRing: CValuesRef<*>?, cqe: CValuesRef<*>?): Int = memScoped { PopIoRingCompletion(ioRing?.getPointer(this), cqe?.getPointer(this)) }

fun SetIoRingCompletionEvent(ioRing: CPointer<*>?, hEvent: CPointer<*>?): Int = proc(procs, 300, "api-ms-win-core-ioring-l1-1-0.dll", "SetIoRingCompletionEvent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ioRing), address(hEvent))

fun SetIoRingCompletionEvent(ioRing: CValuesRef<*>?, hEvent: CValuesRef<*>?): Int = memScoped { SetIoRingCompletionEvent(ioRing?.getPointer(this), hEvent?.getPointer(this)) }

fun BuildIoRingCancelRequest(ioRing: CPointer<*>?, file: CValue<IORING_HANDLE_REF>, opToCancel: ULong, userData: ULong): Int = memScoped { proc(procs, 301, "api-ms-win-core-ioring-l1-1-0.dll", "BuildIoRingCancelRequest").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ioRing), byValue(file.getPointer(this), sizeOf<IORING_HANDLE_REF>()), opToCancel.toLong(), userData.toLong()) }

fun BuildIoRingCancelRequest(ioRing: CValuesRef<*>?, file: CValue<IORING_HANDLE_REF>, opToCancel: ULong, userData: ULong): Int = memScoped { BuildIoRingCancelRequest(ioRing?.getPointer(this), file, opToCancel, userData) }

fun BuildIoRingReadFile(ioRing: CPointer<*>?, fileRef: CValue<IORING_HANDLE_REF>, dataRef: CValue<IORING_BUFFER_REF>, numberOfBytesToRead: UInt, fileOffset: ULong, userData: ULong, sqeFlags: Int): Int = memScoped { proc(procs, 302, "api-ms-win-core-ioring-l1-1-0.dll", "BuildIoRingReadFile").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(ioRing), byValue(fileRef.getPointer(this), sizeOf<IORING_HANDLE_REF>()), byValue(dataRef.getPointer(this), sizeOf<IORING_BUFFER_REF>()), numberOfBytesToRead.toInt(), fileOffset.toLong(), userData.toLong(), sqeFlags) }

fun BuildIoRingReadFile(ioRing: CValuesRef<*>?, fileRef: CValue<IORING_HANDLE_REF>, dataRef: CValue<IORING_BUFFER_REF>, numberOfBytesToRead: UInt, fileOffset: ULong, userData: ULong, sqeFlags: Int): Int = memScoped { BuildIoRingReadFile(ioRing?.getPointer(this), fileRef, dataRef, numberOfBytesToRead, fileOffset, userData, sqeFlags) }

fun BuildIoRingRegisterFileHandles(ioRing: CPointer<*>?, count: UInt, handles: CPointer<*>?, userData: ULong): Int = proc(procs, 303, "api-ms-win-core-ioring-l1-1-0.dll", "BuildIoRingRegisterFileHandles").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ioRing), count.toInt(), address(handles), userData.toLong())

fun BuildIoRingRegisterFileHandles(ioRing: CValuesRef<*>?, count: UInt, handles: CValuesRef<*>?, userData: ULong): Int = memScoped { BuildIoRingRegisterFileHandles(ioRing?.getPointer(this), count, handles?.getPointer(this), userData) }

fun BuildIoRingRegisterBuffers(ioRing: CPointer<*>?, count: UInt, buffers: CPointer<*>?, userData: ULong): Int = proc(procs, 304, "api-ms-win-core-ioring-l1-1-0.dll", "BuildIoRingRegisterBuffers").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(ioRing), count.toInt(), address(buffers), userData.toLong())

fun BuildIoRingRegisterBuffers(ioRing: CValuesRef<*>?, count: UInt, buffers: CValuesRef<*>?, userData: ULong): Int = memScoped { BuildIoRingRegisterBuffers(ioRing?.getPointer(this), count, buffers?.getPointer(this), userData) }

fun BuildIoRingWriteFile(ioRing: CPointer<*>?, fileRef: CValue<IORING_HANDLE_REF>, bufferRef: CValue<IORING_BUFFER_REF>, numberOfBytesToWrite: UInt, fileOffset: ULong, writeFlags: Int, userData: ULong, sqeFlags: Int): Int = memScoped { proc(procs, 305, "KERNEL32.dll", "BuildIoRingWriteFile").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(ioRing), byValue(fileRef.getPointer(this), sizeOf<IORING_HANDLE_REF>()), byValue(bufferRef.getPointer(this), sizeOf<IORING_BUFFER_REF>()), numberOfBytesToWrite.toInt(), fileOffset.toLong(), writeFlags, userData.toLong(), sqeFlags) }

fun BuildIoRingWriteFile(ioRing: CValuesRef<*>?, fileRef: CValue<IORING_HANDLE_REF>, bufferRef: CValue<IORING_BUFFER_REF>, numberOfBytesToWrite: UInt, fileOffset: ULong, writeFlags: Int, userData: ULong, sqeFlags: Int): Int = memScoped { BuildIoRingWriteFile(ioRing?.getPointer(this), fileRef, bufferRef, numberOfBytesToWrite, fileOffset, writeFlags, userData, sqeFlags) }

fun BuildIoRingFlushFile(ioRing: CPointer<*>?, fileRef: CValue<IORING_HANDLE_REF>, flushMode: Int, userData: ULong, sqeFlags: Int): Int = memScoped { proc(procs, 306, "KERNEL32.dll", "BuildIoRingFlushFile").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(ioRing), byValue(fileRef.getPointer(this), sizeOf<IORING_HANDLE_REF>()), flushMode, userData.toLong(), sqeFlags) }

fun BuildIoRingFlushFile(ioRing: CValuesRef<*>?, fileRef: CValue<IORING_HANDLE_REF>, flushMode: Int, userData: ULong, sqeFlags: Int): Int = memScoped { BuildIoRingFlushFile(ioRing?.getPointer(this), fileRef, flushMode, userData, sqeFlags) }

fun BuildIoRingReadFileScatter(ioRing: CPointer<*>?, fileRef: CValue<IORING_HANDLE_REF>, segmentCount: UInt, segmentArray: CPointer<*>?, numberOfBytesToRead: UInt, fileOffset: ULong, userData: ULong, sqeFlags: Int): Int = memScoped { proc(procs, 307, "KERNEL32.dll", "BuildIoRingReadFileScatter").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long, Int) -> Int>>()!!(address(ioRing), byValue(fileRef.getPointer(this), sizeOf<IORING_HANDLE_REF>()), segmentCount.toInt(), address(segmentArray), numberOfBytesToRead.toInt(), fileOffset.toLong(), userData.toLong(), sqeFlags) }

fun BuildIoRingReadFileScatter(ioRing: CValuesRef<*>?, fileRef: CValue<IORING_HANDLE_REF>, segmentCount: UInt, segmentArray: CValuesRef<*>?, numberOfBytesToRead: UInt, fileOffset: ULong, userData: ULong, sqeFlags: Int): Int = memScoped { BuildIoRingReadFileScatter(ioRing?.getPointer(this), fileRef, segmentCount, segmentArray?.getPointer(this), numberOfBytesToRead, fileOffset, userData, sqeFlags) }

fun BuildIoRingWriteFileGather(ioRing: CPointer<*>?, fileRef: CValue<IORING_HANDLE_REF>, segmentCount: UInt, segmentArray: CPointer<*>?, numberOfBytesToWrite: UInt, fileOffset: ULong, writeFlags: Int, userData: ULong, sqeFlags: Int): Int = memScoped { proc(procs, 308, "KERNEL32.dll", "BuildIoRingWriteFileGather").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(ioRing), byValue(fileRef.getPointer(this), sizeOf<IORING_HANDLE_REF>()), segmentCount.toInt(), address(segmentArray), numberOfBytesToWrite.toInt(), fileOffset.toLong(), writeFlags, userData.toLong(), sqeFlags) }

fun BuildIoRingWriteFileGather(ioRing: CValuesRef<*>?, fileRef: CValue<IORING_HANDLE_REF>, segmentCount: UInt, segmentArray: CValuesRef<*>?, numberOfBytesToWrite: UInt, fileOffset: ULong, writeFlags: Int, userData: ULong, sqeFlags: Int): Int = memScoped { BuildIoRingWriteFileGather(ioRing?.getPointer(this), fileRef, segmentCount, segmentArray?.getPointer(this), numberOfBytesToWrite, fileOffset, writeFlags, userData, sqeFlags) }

fun CreateBindLink(virtualPath: CPointer<*>?, backingPath: CPointer<*>?, createBindLinkFlags: Int, exceptionCount: UInt, exceptionPaths: CPointer<*>?): Int = proc(procs, 309, "BINDFLTAPI.dll", "CreateBindLink").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(virtualPath), address(backingPath), createBindLinkFlags, exceptionCount.toInt(), address(exceptionPaths))

fun CreateBindLink(virtualPath: CValuesRef<*>?, backingPath: CValuesRef<*>?, createBindLinkFlags: Int, exceptionCount: UInt, exceptionPaths: CValuesRef<*>?): Int = memScoped { CreateBindLink(virtualPath?.getPointer(this), backingPath?.getPointer(this), createBindLinkFlags, exceptionCount, exceptionPaths?.getPointer(this)) }

fun RemoveBindLink(virtualPath: CPointer<*>?): Int = proc(procs, 310, "BINDFLTAPI.dll", "RemoveBindLink").toCPointer<CFunction<(Long) -> Int>>()!!(address(virtualPath))

fun RemoveBindLink(virtualPath: CValuesRef<*>?): Int = memScoped { RemoveBindLink(virtualPath?.getPointer(this)) }

fun Wow64EnableWow64FsRedirection(Wow64FsEnableRedirection: UByte): UByte = proc(procs, 311, "KERNEL32.dll", "Wow64EnableWow64FsRedirection").toCPointer<CFunction<(Int) -> Int>>()!!(Wow64FsEnableRedirection.toInt()).toUByte()

fun Wow64DisableWow64FsRedirection(OldValue: CPointer<*>?): Int = proc(procs, 312, "KERNEL32.dll", "Wow64DisableWow64FsRedirection").toCPointer<CFunction<(Long) -> Int>>()!!(address(OldValue))

fun Wow64DisableWow64FsRedirection(OldValue: CValuesRef<*>?): Int = memScoped { Wow64DisableWow64FsRedirection(OldValue?.getPointer(this)) }

fun Wow64RevertWow64FsRedirection(OlValue: CPointer<*>?): Int = proc(procs, 313, "KERNEL32.dll", "Wow64RevertWow64FsRedirection").toCPointer<CFunction<(Long) -> Int>>()!!(address(OlValue))

fun Wow64RevertWow64FsRedirection(OlValue: CValuesRef<*>?): Int = memScoped { Wow64RevertWow64FsRedirection(OlValue?.getPointer(this)) }

fun GetBinaryTypeA(lpApplicationName: CPointer<*>?, lpBinaryType: CPointer<*>?): Int = proc(procs, 314, "KERNEL32.dll", "GetBinaryTypeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpApplicationName), address(lpBinaryType))

fun GetBinaryTypeA(lpApplicationName: CValuesRef<*>?, lpBinaryType: CValuesRef<*>?): Int = memScoped { GetBinaryTypeA(lpApplicationName?.getPointer(this), lpBinaryType?.getPointer(this)) }

fun GetBinaryTypeW(lpApplicationName: CPointer<*>?, lpBinaryType: CPointer<*>?): Int = proc(procs, 315, "KERNEL32.dll", "GetBinaryTypeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpApplicationName), address(lpBinaryType))

fun GetBinaryTypeW(lpApplicationName: CValuesRef<*>?, lpBinaryType: CValuesRef<*>?): Int = memScoped { GetBinaryTypeW(lpApplicationName?.getPointer(this), lpBinaryType?.getPointer(this)) }

fun GetShortPathNameA(lpszLongPath: CPointer<*>?, lpszShortPath: CPointer<*>?, cchBuffer: UInt): UInt = proc(procs, 316, "KERNEL32.dll", "GetShortPathNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszLongPath), address(lpszShortPath), cchBuffer.toInt()).toUInt()

fun GetShortPathNameA(lpszLongPath: CValuesRef<*>?, lpszShortPath: CValuesRef<*>?, cchBuffer: UInt): UInt = memScoped { GetShortPathNameA(lpszLongPath?.getPointer(this), lpszShortPath?.getPointer(this), cchBuffer) }

fun GetLongPathNameTransactedA(lpszShortPath: CPointer<*>?, lpszLongPath: CPointer<*>?, cchBuffer: UInt, hTransaction: CPointer<*>?): UInt = proc(procs, 317, "KERNEL32.dll", "GetLongPathNameTransactedA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpszShortPath), address(lpszLongPath), cchBuffer.toInt(), address(hTransaction)).toUInt()

fun GetLongPathNameTransactedA(lpszShortPath: CValuesRef<*>?, lpszLongPath: CValuesRef<*>?, cchBuffer: UInt, hTransaction: CValuesRef<*>?): UInt = memScoped { GetLongPathNameTransactedA(lpszShortPath?.getPointer(this), lpszLongPath?.getPointer(this), cchBuffer, hTransaction?.getPointer(this)) }

fun GetLongPathNameTransactedW(lpszShortPath: CPointer<*>?, lpszLongPath: CPointer<*>?, cchBuffer: UInt, hTransaction: CPointer<*>?): UInt = proc(procs, 318, "KERNEL32.dll", "GetLongPathNameTransactedW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpszShortPath), address(lpszLongPath), cchBuffer.toInt(), address(hTransaction)).toUInt()

fun GetLongPathNameTransactedW(lpszShortPath: CValuesRef<*>?, lpszLongPath: CValuesRef<*>?, cchBuffer: UInt, hTransaction: CValuesRef<*>?): UInt = memScoped { GetLongPathNameTransactedW(lpszShortPath?.getPointer(this), lpszLongPath?.getPointer(this), cchBuffer, hTransaction?.getPointer(this)) }

fun SetFileCompletionNotificationModes(FileHandle: CPointer<*>?, Flags: UByte): Int = proc(procs, 319, "KERNEL32.dll", "SetFileCompletionNotificationModes").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(FileHandle), Flags.toInt())

fun SetFileCompletionNotificationModes(FileHandle: CValuesRef<*>?, Flags: UByte): Int = memScoped { SetFileCompletionNotificationModes(FileHandle?.getPointer(this), Flags) }

fun SetFileShortNameA(hFile: CPointer<*>?, lpShortName: CPointer<*>?): Int = proc(procs, 320, "KERNEL32.dll", "SetFileShortNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpShortName))

fun SetFileShortNameA(hFile: CValuesRef<*>?, lpShortName: CValuesRef<*>?): Int = memScoped { SetFileShortNameA(hFile?.getPointer(this), lpShortName?.getPointer(this)) }

fun SetFileShortNameW(hFile: CPointer<*>?, lpShortName: CPointer<*>?): Int = proc(procs, 321, "KERNEL32.dll", "SetFileShortNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(lpShortName))

fun SetFileShortNameW(hFile: CValuesRef<*>?, lpShortName: CValuesRef<*>?): Int = memScoped { SetFileShortNameW(hFile?.getPointer(this), lpShortName?.getPointer(this)) }

fun SetTapePosition(hDevice: CPointer<*>?, dwPositionMethod: UInt, dwPartition: UInt, dwOffsetLow: UInt, dwOffsetHigh: UInt, bImmediate: Int): UInt = proc(procs, 322, "KERNEL32.dll", "SetTapePosition").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hDevice), dwPositionMethod.toInt(), dwPartition.toInt(), dwOffsetLow.toInt(), dwOffsetHigh.toInt(), bImmediate).toUInt()

fun SetTapePosition(hDevice: CValuesRef<*>?, dwPositionMethod: UInt, dwPartition: UInt, dwOffsetLow: UInt, dwOffsetHigh: UInt, bImmediate: Int): UInt = memScoped { SetTapePosition(hDevice?.getPointer(this), dwPositionMethod, dwPartition, dwOffsetLow, dwOffsetHigh, bImmediate) }

fun GetTapePosition(hDevice: CPointer<*>?, dwPositionType: UInt, lpdwPartition: CPointer<*>?, lpdwOffsetLow: CPointer<*>?, lpdwOffsetHigh: CPointer<*>?): UInt = proc(procs, 323, "KERNEL32.dll", "GetTapePosition").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hDevice), dwPositionType.toInt(), address(lpdwPartition), address(lpdwOffsetLow), address(lpdwOffsetHigh)).toUInt()

fun GetTapePosition(hDevice: CValuesRef<*>?, dwPositionType: UInt, lpdwPartition: CValuesRef<*>?, lpdwOffsetLow: CValuesRef<*>?, lpdwOffsetHigh: CValuesRef<*>?): UInt = memScoped { GetTapePosition(hDevice?.getPointer(this), dwPositionType, lpdwPartition?.getPointer(this), lpdwOffsetLow?.getPointer(this), lpdwOffsetHigh?.getPointer(this)) }

fun PrepareTape(hDevice: CPointer<*>?, dwOperation: UInt, bImmediate: Int): UInt = proc(procs, 324, "KERNEL32.dll", "PrepareTape").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hDevice), dwOperation.toInt(), bImmediate).toUInt()

fun PrepareTape(hDevice: CValuesRef<*>?, dwOperation: UInt, bImmediate: Int): UInt = memScoped { PrepareTape(hDevice?.getPointer(this), dwOperation, bImmediate) }

fun EraseTape(hDevice: CPointer<*>?, dwEraseType: UInt, bImmediate: Int): UInt = proc(procs, 325, "KERNEL32.dll", "EraseTape").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hDevice), dwEraseType.toInt(), bImmediate).toUInt()

fun EraseTape(hDevice: CValuesRef<*>?, dwEraseType: UInt, bImmediate: Int): UInt = memScoped { EraseTape(hDevice?.getPointer(this), dwEraseType, bImmediate) }

fun CreateTapePartition(hDevice: CPointer<*>?, dwPartitionMethod: UInt, dwCount: UInt, dwSize: UInt): UInt = proc(procs, 326, "KERNEL32.dll", "CreateTapePartition").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hDevice), dwPartitionMethod.toInt(), dwCount.toInt(), dwSize.toInt()).toUInt()

fun CreateTapePartition(hDevice: CValuesRef<*>?, dwPartitionMethod: UInt, dwCount: UInt, dwSize: UInt): UInt = memScoped { CreateTapePartition(hDevice?.getPointer(this), dwPartitionMethod, dwCount, dwSize) }

fun WriteTapemark(hDevice: CPointer<*>?, dwTapemarkType: UInt, dwTapemarkCount: UInt, bImmediate: Int): UInt = proc(procs, 327, "KERNEL32.dll", "WriteTapemark").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hDevice), dwTapemarkType.toInt(), dwTapemarkCount.toInt(), bImmediate).toUInt()

fun WriteTapemark(hDevice: CValuesRef<*>?, dwTapemarkType: UInt, dwTapemarkCount: UInt, bImmediate: Int): UInt = memScoped { WriteTapemark(hDevice?.getPointer(this), dwTapemarkType, dwTapemarkCount, bImmediate) }

fun GetTapeStatus(hDevice: CPointer<*>?): UInt = proc(procs, 328, "KERNEL32.dll", "GetTapeStatus").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDevice)).toUInt()

fun GetTapeStatus(hDevice: CValuesRef<*>?): UInt = memScoped { GetTapeStatus(hDevice?.getPointer(this)) }

fun GetTapeParameters(hDevice: CPointer<*>?, dwOperation: UInt, lpdwSize: CPointer<*>?, lpTapeInformation: CPointer<*>?): UInt = proc(procs, 329, "KERNEL32.dll", "GetTapeParameters").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hDevice), dwOperation.toInt(), address(lpdwSize), address(lpTapeInformation)).toUInt()

fun GetTapeParameters(hDevice: CValuesRef<*>?, dwOperation: UInt, lpdwSize: CValuesRef<*>?, lpTapeInformation: CValuesRef<*>?): UInt = memScoped { GetTapeParameters(hDevice?.getPointer(this), dwOperation, lpdwSize?.getPointer(this), lpTapeInformation?.getPointer(this)) }

fun SetTapeParameters(hDevice: CPointer<*>?, dwOperation: UInt, lpTapeInformation: CPointer<*>?): UInt = proc(procs, 330, "KERNEL32.dll", "SetTapeParameters").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hDevice), dwOperation.toInt(), address(lpTapeInformation)).toUInt()

fun SetTapeParameters(hDevice: CValuesRef<*>?, dwOperation: UInt, lpTapeInformation: CValuesRef<*>?): UInt = memScoped { SetTapeParameters(hDevice?.getPointer(this), dwOperation, lpTapeInformation?.getPointer(this)) }

fun EncryptFileA(lpFileName: CPointer<*>?): Int = proc(procs, 331, "ADVAPI32.dll", "EncryptFileA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun EncryptFileA(lpFileName: CValuesRef<*>?): Int = memScoped { EncryptFileA(lpFileName?.getPointer(this)) }

fun EncryptFileW(lpFileName: CPointer<*>?): Int = proc(procs, 332, "ADVAPI32.dll", "EncryptFileW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun EncryptFileW(lpFileName: CValuesRef<*>?): Int = memScoped { EncryptFileW(lpFileName?.getPointer(this)) }

fun DecryptFileA(lpFileName: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 333, "ADVAPI32.dll", "DecryptFileA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), dwReserved.toInt())

fun DecryptFileA(lpFileName: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { DecryptFileA(lpFileName?.getPointer(this), dwReserved) }

fun DecryptFileW(lpFileName: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 334, "ADVAPI32.dll", "DecryptFileW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpFileName), dwReserved.toInt())

fun DecryptFileW(lpFileName: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { DecryptFileW(lpFileName?.getPointer(this), dwReserved) }

fun FileEncryptionStatusA(lpFileName: CPointer<*>?, lpStatus: CPointer<*>?): Int = proc(procs, 335, "ADVAPI32.dll", "FileEncryptionStatusA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(lpStatus))

fun FileEncryptionStatusA(lpFileName: CValuesRef<*>?, lpStatus: CValuesRef<*>?): Int = memScoped { FileEncryptionStatusA(lpFileName?.getPointer(this), lpStatus?.getPointer(this)) }

fun FileEncryptionStatusW(lpFileName: CPointer<*>?, lpStatus: CPointer<*>?): Int = proc(procs, 336, "ADVAPI32.dll", "FileEncryptionStatusW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(lpStatus))

fun FileEncryptionStatusW(lpFileName: CValuesRef<*>?, lpStatus: CValuesRef<*>?): Int = memScoped { FileEncryptionStatusW(lpFileName?.getPointer(this), lpStatus?.getPointer(this)) }

fun OpenEncryptedFileRawA(lpFileName: CPointer<*>?, ulFlags: UInt, pvContext: CPointer<*>?): UInt = proc(procs, 337, "ADVAPI32.dll", "OpenEncryptedFileRawA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), ulFlags.toInt(), address(pvContext)).toUInt()

fun OpenEncryptedFileRawA(lpFileName: CValuesRef<*>?, ulFlags: UInt, pvContext: CValuesRef<*>?): UInt = memScoped { OpenEncryptedFileRawA(lpFileName?.getPointer(this), ulFlags, pvContext?.getPointer(this)) }

fun OpenEncryptedFileRawW(lpFileName: CPointer<*>?, ulFlags: UInt, pvContext: CPointer<*>?): UInt = proc(procs, 338, "ADVAPI32.dll", "OpenEncryptedFileRawW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), ulFlags.toInt(), address(pvContext)).toUInt()

fun OpenEncryptedFileRawW(lpFileName: CValuesRef<*>?, ulFlags: UInt, pvContext: CValuesRef<*>?): UInt = memScoped { OpenEncryptedFileRawW(lpFileName?.getPointer(this), ulFlags, pvContext?.getPointer(this)) }

fun ReadEncryptedFileRaw(pfExportCallback: CPointer<*>?, pvCallbackContext: CPointer<*>?, pvContext: CPointer<*>?): UInt = proc(procs, 339, "ADVAPI32.dll", "ReadEncryptedFileRaw").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfExportCallback), address(pvCallbackContext), address(pvContext)).toUInt()

fun ReadEncryptedFileRaw(pfExportCallback: CValuesRef<*>?, pvCallbackContext: CValuesRef<*>?, pvContext: CValuesRef<*>?): UInt = memScoped { ReadEncryptedFileRaw(pfExportCallback?.getPointer(this), pvCallbackContext?.getPointer(this), pvContext?.getPointer(this)) }

fun WriteEncryptedFileRaw(pfImportCallback: CPointer<*>?, pvCallbackContext: CPointer<*>?, pvContext: CPointer<*>?): UInt = proc(procs, 340, "ADVAPI32.dll", "WriteEncryptedFileRaw").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfImportCallback), address(pvCallbackContext), address(pvContext)).toUInt()

fun WriteEncryptedFileRaw(pfImportCallback: CValuesRef<*>?, pvCallbackContext: CValuesRef<*>?, pvContext: CValuesRef<*>?): UInt = memScoped { WriteEncryptedFileRaw(pfImportCallback?.getPointer(this), pvCallbackContext?.getPointer(this), pvContext?.getPointer(this)) }

fun CloseEncryptedFileRaw(pvContext: CPointer<*>?): Unit = proc(procs, 341, "ADVAPI32.dll", "CloseEncryptedFileRaw").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pvContext))

fun CloseEncryptedFileRaw(pvContext: CValuesRef<*>?): Unit = memScoped { CloseEncryptedFileRaw(pvContext?.getPointer(this)) }

fun OpenFile(lpFileName: CPointer<*>?, lpReOpenBuff: CPointer<*>?, uStyle: UInt): Int = proc(procs, 342, "KERNEL32.dll", "OpenFile").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpFileName), address(lpReOpenBuff), uStyle.toInt())

fun OpenFile(lpFileName: CValuesRef<*>?, lpReOpenBuff: CValuesRef<*>?, uStyle: UInt): Int = memScoped { OpenFile(lpFileName?.getPointer(this), lpReOpenBuff?.getPointer(this), uStyle) }

fun BackupRead(hFile: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfBytesToRead: UInt, lpNumberOfBytesRead: CPointer<*>?, bAbort: Int, bProcessSecurity: Int, lpContext: CPointer<*>?): Int = proc(procs, 343, "KERNEL32.dll", "BackupRead").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hFile), address(lpBuffer), nNumberOfBytesToRead.toInt(), address(lpNumberOfBytesRead), bAbort, bProcessSecurity, address(lpContext))

fun BackupRead(hFile: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfBytesToRead: UInt, lpNumberOfBytesRead: CValuesRef<*>?, bAbort: Int, bProcessSecurity: Int, lpContext: CValuesRef<*>?): Int = memScoped { BackupRead(hFile?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfBytesToRead, lpNumberOfBytesRead?.getPointer(this), bAbort, bProcessSecurity, lpContext?.getPointer(this)) }

fun BackupSeek(hFile: CPointer<*>?, dwLowBytesToSeek: UInt, dwHighBytesToSeek: UInt, lpdwLowByteSeeked: CPointer<*>?, lpdwHighByteSeeked: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 344, "KERNEL32.dll", "BackupSeek").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hFile), dwLowBytesToSeek.toInt(), dwHighBytesToSeek.toInt(), address(lpdwLowByteSeeked), address(lpdwHighByteSeeked), address(lpContext))

fun BackupSeek(hFile: CValuesRef<*>?, dwLowBytesToSeek: UInt, dwHighBytesToSeek: UInt, lpdwLowByteSeeked: CValuesRef<*>?, lpdwHighByteSeeked: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { BackupSeek(hFile?.getPointer(this), dwLowBytesToSeek, dwHighBytesToSeek, lpdwLowByteSeeked?.getPointer(this), lpdwHighByteSeeked?.getPointer(this), lpContext?.getPointer(this)) }

fun BackupWrite(hFile: CPointer<*>?, lpBuffer: CPointer<*>?, nNumberOfBytesToWrite: UInt, lpNumberOfBytesWritten: CPointer<*>?, bAbort: Int, bProcessSecurity: Int, lpContext: CPointer<*>?): Int = proc(procs, 345, "KERNEL32.dll", "BackupWrite").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hFile), address(lpBuffer), nNumberOfBytesToWrite.toInt(), address(lpNumberOfBytesWritten), bAbort, bProcessSecurity, address(lpContext))

fun BackupWrite(hFile: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nNumberOfBytesToWrite: UInt, lpNumberOfBytesWritten: CValuesRef<*>?, bAbort: Int, bProcessSecurity: Int, lpContext: CValuesRef<*>?): Int = memScoped { BackupWrite(hFile?.getPointer(this), lpBuffer?.getPointer(this), nNumberOfBytesToWrite, lpNumberOfBytesWritten?.getPointer(this), bAbort, bProcessSecurity, lpContext?.getPointer(this)) }

fun GetLogicalDriveStringsA(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 346, "KERNEL32.dll", "GetLogicalDriveStringsA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetLogicalDriveStringsA(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetLogicalDriveStringsA(nBufferLength, lpBuffer?.getPointer(this)) }

fun SetSearchPathMode(Flags: UInt): Int = proc(procs, 347, "KERNEL32.dll", "SetSearchPathMode").toCPointer<CFunction<(Int) -> Int>>()!!(Flags.toInt())

fun CreateDirectoryExA(lpTemplateDirectory: CPointer<*>?, lpNewDirectory: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 348, "KERNEL32.dll", "CreateDirectoryExA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTemplateDirectory), address(lpNewDirectory), address(lpSecurityAttributes))

fun CreateDirectoryExA(lpTemplateDirectory: CValuesRef<*>?, lpNewDirectory: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateDirectoryExA(lpTemplateDirectory?.getPointer(this), lpNewDirectory?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateDirectoryExW(lpTemplateDirectory: CPointer<*>?, lpNewDirectory: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 349, "KERNEL32.dll", "CreateDirectoryExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpTemplateDirectory), address(lpNewDirectory), address(lpSecurityAttributes))

fun CreateDirectoryExW(lpTemplateDirectory: CValuesRef<*>?, lpNewDirectory: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateDirectoryExW(lpTemplateDirectory?.getPointer(this), lpNewDirectory?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateDirectoryTransactedA(lpTemplateDirectory: CPointer<*>?, lpNewDirectory: CPointer<*>?, lpSecurityAttributes: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 350, "KERNEL32.dll", "CreateDirectoryTransactedA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpTemplateDirectory), address(lpNewDirectory), address(lpSecurityAttributes), address(hTransaction))

fun CreateDirectoryTransactedA(lpTemplateDirectory: CValuesRef<*>?, lpNewDirectory: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { CreateDirectoryTransactedA(lpTemplateDirectory?.getPointer(this), lpNewDirectory?.getPointer(this), lpSecurityAttributes?.getPointer(this), hTransaction?.getPointer(this)) }

fun CreateDirectoryTransactedW(lpTemplateDirectory: CPointer<*>?, lpNewDirectory: CPointer<*>?, lpSecurityAttributes: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 351, "KERNEL32.dll", "CreateDirectoryTransactedW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpTemplateDirectory), address(lpNewDirectory), address(lpSecurityAttributes), address(hTransaction))

fun CreateDirectoryTransactedW(lpTemplateDirectory: CValuesRef<*>?, lpNewDirectory: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { CreateDirectoryTransactedW(lpTemplateDirectory?.getPointer(this), lpNewDirectory?.getPointer(this), lpSecurityAttributes?.getPointer(this), hTransaction?.getPointer(this)) }

fun RemoveDirectoryTransactedA(lpPathName: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 352, "KERNEL32.dll", "RemoveDirectoryTransactedA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpPathName), address(hTransaction))

fun RemoveDirectoryTransactedA(lpPathName: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { RemoveDirectoryTransactedA(lpPathName?.getPointer(this), hTransaction?.getPointer(this)) }

fun RemoveDirectoryTransactedW(lpPathName: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 353, "KERNEL32.dll", "RemoveDirectoryTransactedW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpPathName), address(hTransaction))

fun RemoveDirectoryTransactedW(lpPathName: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { RemoveDirectoryTransactedW(lpPathName?.getPointer(this), hTransaction?.getPointer(this)) }

fun GetFullPathNameTransactedA(lpFileName: CPointer<*>?, nBufferLength: UInt, lpBuffer: CPointer<*>?, lpFilePart: CPointer<*>?, hTransaction: CPointer<*>?): UInt = proc(procs, 354, "KERNEL32.dll", "GetFullPathNameTransactedA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(lpFileName), nBufferLength.toInt(), address(lpBuffer), address(lpFilePart), address(hTransaction)).toUInt()

fun GetFullPathNameTransactedA(lpFileName: CValuesRef<*>?, nBufferLength: UInt, lpBuffer: CValuesRef<*>?, lpFilePart: CValuesRef<*>?, hTransaction: CValuesRef<*>?): UInt = memScoped { GetFullPathNameTransactedA(lpFileName?.getPointer(this), nBufferLength, lpBuffer?.getPointer(this), lpFilePart?.getPointer(this), hTransaction?.getPointer(this)) }

fun GetFullPathNameTransactedW(lpFileName: CPointer<*>?, nBufferLength: UInt, lpBuffer: CPointer<*>?, lpFilePart: CPointer<*>?, hTransaction: CPointer<*>?): UInt = proc(procs, 355, "KERNEL32.dll", "GetFullPathNameTransactedW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(lpFileName), nBufferLength.toInt(), address(lpBuffer), address(lpFilePart), address(hTransaction)).toUInt()

fun GetFullPathNameTransactedW(lpFileName: CValuesRef<*>?, nBufferLength: UInt, lpBuffer: CValuesRef<*>?, lpFilePart: CValuesRef<*>?, hTransaction: CValuesRef<*>?): UInt = memScoped { GetFullPathNameTransactedW(lpFileName?.getPointer(this), nBufferLength, lpBuffer?.getPointer(this), lpFilePart?.getPointer(this), hTransaction?.getPointer(this)) }

fun DefineDosDeviceA(dwFlags: UInt, lpDeviceName: CPointer<*>?, lpTargetPath: CPointer<*>?): Int = proc(procs, 356, "KERNEL32.dll", "DefineDosDeviceA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpDeviceName), address(lpTargetPath))

fun DefineDosDeviceA(dwFlags: UInt, lpDeviceName: CValuesRef<*>?, lpTargetPath: CValuesRef<*>?): Int = memScoped { DefineDosDeviceA(dwFlags, lpDeviceName?.getPointer(this), lpTargetPath?.getPointer(this)) }

fun QueryDosDeviceA(lpDeviceName: CPointer<*>?, lpTargetPath: CPointer<*>?, ucchMax: UInt): UInt = proc(procs, 357, "KERNEL32.dll", "QueryDosDeviceA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpDeviceName), address(lpTargetPath), ucchMax.toInt()).toUInt()

fun QueryDosDeviceA(lpDeviceName: CValuesRef<*>?, lpTargetPath: CValuesRef<*>?, ucchMax: UInt): UInt = memScoped { QueryDosDeviceA(lpDeviceName?.getPointer(this), lpTargetPath?.getPointer(this), ucchMax) }

fun CreateFileTransactedA(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CPointer<*>?, hTransaction: CPointer<*>?, pusMiniVersion: CPointer<*>?, lpExtendedParameter: CPointer<*>?): COpaquePointer? = proc(procs, 358, "KERNEL32.dll", "CreateFileTransactedA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long, Long, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwCreationDisposition.toInt(), dwFlagsAndAttributes.toInt(), address(hTemplateFile), address(hTransaction), address(pusMiniVersion), address(lpExtendedParameter)).toCPointer<COpaque>()

fun CreateFileTransactedA(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CValuesRef<*>?, hTransaction: CValuesRef<*>?, pusMiniVersion: CValuesRef<*>?, lpExtendedParameter: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileTransactedA(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwCreationDisposition, dwFlagsAndAttributes, hTemplateFile?.getPointer(this), hTransaction?.getPointer(this), pusMiniVersion?.getPointer(this), lpExtendedParameter?.getPointer(this)) }

fun CreateFileTransactedW(lpFileName: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CPointer<*>?, hTransaction: CPointer<*>?, pusMiniVersion: CPointer<*>?, lpExtendedParameter: CPointer<*>?): COpaquePointer? = proc(procs, 359, "KERNEL32.dll", "CreateFileTransactedW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long, Long, Long) -> Long>>()!!(address(lpFileName), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwCreationDisposition.toInt(), dwFlagsAndAttributes.toInt(), address(hTemplateFile), address(hTransaction), address(pusMiniVersion), address(lpExtendedParameter)).toCPointer<COpaque>()

fun CreateFileTransactedW(lpFileName: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwCreationDisposition: UInt, dwFlagsAndAttributes: UInt, hTemplateFile: CValuesRef<*>?, hTransaction: CValuesRef<*>?, pusMiniVersion: CValuesRef<*>?, lpExtendedParameter: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFileTransactedW(lpFileName?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwCreationDisposition, dwFlagsAndAttributes, hTemplateFile?.getPointer(this), hTransaction?.getPointer(this), pusMiniVersion?.getPointer(this), lpExtendedParameter?.getPointer(this)) }

fun ReOpenFile(hOriginalFile: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwFlagsAndAttributes: UInt): COpaquePointer? = proc(procs, 360, "KERNEL32.dll", "ReOpenFile").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(hOriginalFile), dwDesiredAccess.toInt(), dwShareMode.toInt(), dwFlagsAndAttributes.toInt()).toCPointer<COpaque>()

fun ReOpenFile(hOriginalFile: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwFlagsAndAttributes: UInt): COpaquePointer? = memScoped { ReOpenFile(hOriginalFile?.getPointer(this), dwDesiredAccess, dwShareMode, dwFlagsAndAttributes) }

fun SetFileAttributesTransactedA(lpFileName: CPointer<*>?, dwFileAttributes: UInt, hTransaction: CPointer<*>?): Int = proc(procs, 361, "KERNEL32.dll", "SetFileAttributesTransactedA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), dwFileAttributes.toInt(), address(hTransaction))

fun SetFileAttributesTransactedA(lpFileName: CValuesRef<*>?, dwFileAttributes: UInt, hTransaction: CValuesRef<*>?): Int = memScoped { SetFileAttributesTransactedA(lpFileName?.getPointer(this), dwFileAttributes, hTransaction?.getPointer(this)) }

fun SetFileAttributesTransactedW(lpFileName: CPointer<*>?, dwFileAttributes: UInt, hTransaction: CPointer<*>?): Int = proc(procs, 362, "KERNEL32.dll", "SetFileAttributesTransactedW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpFileName), dwFileAttributes.toInt(), address(hTransaction))

fun SetFileAttributesTransactedW(lpFileName: CValuesRef<*>?, dwFileAttributes: UInt, hTransaction: CValuesRef<*>?): Int = memScoped { SetFileAttributesTransactedW(lpFileName?.getPointer(this), dwFileAttributes, hTransaction?.getPointer(this)) }

fun GetFileAttributesTransactedA(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFileInformation: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 363, "KERNEL32.dll", "GetFileAttributesTransactedA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpFileName), fInfoLevelId, address(lpFileInformation), address(hTransaction))

fun GetFileAttributesTransactedA(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFileInformation: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { GetFileAttributesTransactedA(lpFileName?.getPointer(this), fInfoLevelId, lpFileInformation?.getPointer(this), hTransaction?.getPointer(this)) }

fun GetFileAttributesTransactedW(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFileInformation: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 364, "KERNEL32.dll", "GetFileAttributesTransactedW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpFileName), fInfoLevelId, address(lpFileInformation), address(hTransaction))

fun GetFileAttributesTransactedW(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFileInformation: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { GetFileAttributesTransactedW(lpFileName?.getPointer(this), fInfoLevelId, lpFileInformation?.getPointer(this), hTransaction?.getPointer(this)) }

fun GetCompressedFileSizeTransactedA(lpFileName: CPointer<*>?, lpFileSizeHigh: CPointer<*>?, hTransaction: CPointer<*>?): UInt = proc(procs, 365, "KERNEL32.dll", "GetCompressedFileSizeTransactedA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileName), address(lpFileSizeHigh), address(hTransaction)).toUInt()

fun GetCompressedFileSizeTransactedA(lpFileName: CValuesRef<*>?, lpFileSizeHigh: CValuesRef<*>?, hTransaction: CValuesRef<*>?): UInt = memScoped { GetCompressedFileSizeTransactedA(lpFileName?.getPointer(this), lpFileSizeHigh?.getPointer(this), hTransaction?.getPointer(this)) }

fun GetCompressedFileSizeTransactedW(lpFileName: CPointer<*>?, lpFileSizeHigh: CPointer<*>?, hTransaction: CPointer<*>?): UInt = proc(procs, 366, "KERNEL32.dll", "GetCompressedFileSizeTransactedW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileName), address(lpFileSizeHigh), address(hTransaction)).toUInt()

fun GetCompressedFileSizeTransactedW(lpFileName: CValuesRef<*>?, lpFileSizeHigh: CValuesRef<*>?, hTransaction: CValuesRef<*>?): UInt = memScoped { GetCompressedFileSizeTransactedW(lpFileName?.getPointer(this), lpFileSizeHigh?.getPointer(this), hTransaction?.getPointer(this)) }

fun DeleteFileTransactedA(lpFileName: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 367, "KERNEL32.dll", "DeleteFileTransactedA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(hTransaction))

fun DeleteFileTransactedA(lpFileName: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { DeleteFileTransactedA(lpFileName?.getPointer(this), hTransaction?.getPointer(this)) }

fun DeleteFileTransactedW(lpFileName: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 368, "KERNEL32.dll", "DeleteFileTransactedW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpFileName), address(hTransaction))

fun DeleteFileTransactedW(lpFileName: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { DeleteFileTransactedW(lpFileName?.getPointer(this), hTransaction?.getPointer(this)) }

fun CheckNameLegalDOS8Dot3A(lpName: CPointer<*>?, lpOemName: CPointer<*>?, OemNameSize: UInt, pbNameContainsSpaces: CPointer<*>?, pbNameLegal: CPointer<*>?): Int = proc(procs, 369, "KERNEL32.dll", "CheckNameLegalDOS8Dot3A").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(lpName), address(lpOemName), OemNameSize.toInt(), address(pbNameContainsSpaces), address(pbNameLegal))

fun CheckNameLegalDOS8Dot3A(lpName: CValuesRef<*>?, lpOemName: CValuesRef<*>?, OemNameSize: UInt, pbNameContainsSpaces: CValuesRef<*>?, pbNameLegal: CValuesRef<*>?): Int = memScoped { CheckNameLegalDOS8Dot3A(lpName?.getPointer(this), lpOemName?.getPointer(this), OemNameSize, pbNameContainsSpaces?.getPointer(this), pbNameLegal?.getPointer(this)) }

fun CheckNameLegalDOS8Dot3W(lpName: CPointer<*>?, lpOemName: CPointer<*>?, OemNameSize: UInt, pbNameContainsSpaces: CPointer<*>?, pbNameLegal: CPointer<*>?): Int = proc(procs, 370, "KERNEL32.dll", "CheckNameLegalDOS8Dot3W").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(lpName), address(lpOemName), OemNameSize.toInt(), address(pbNameContainsSpaces), address(pbNameLegal))

fun CheckNameLegalDOS8Dot3W(lpName: CValuesRef<*>?, lpOemName: CValuesRef<*>?, OemNameSize: UInt, pbNameContainsSpaces: CValuesRef<*>?, pbNameLegal: CValuesRef<*>?): Int = memScoped { CheckNameLegalDOS8Dot3W(lpName?.getPointer(this), lpOemName?.getPointer(this), OemNameSize, pbNameContainsSpaces?.getPointer(this), pbNameLegal?.getPointer(this)) }

fun FindFirstFileTransactedA(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFindFileData: CPointer<*>?, fSearchOp: Int, lpSearchFilter: CPointer<*>?, dwAdditionalFlags: UInt, hTransaction: CPointer<*>?): COpaquePointer? = proc(procs, 371, "KERNEL32.dll", "FindFirstFileTransactedA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Long>>()!!(address(lpFileName), fInfoLevelId, address(lpFindFileData), fSearchOp, address(lpSearchFilter), dwAdditionalFlags.toInt(), address(hTransaction)).toCPointer<COpaque>()

fun FindFirstFileTransactedA(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFindFileData: CValuesRef<*>?, fSearchOp: Int, lpSearchFilter: CValuesRef<*>?, dwAdditionalFlags: UInt, hTransaction: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstFileTransactedA(lpFileName?.getPointer(this), fInfoLevelId, lpFindFileData?.getPointer(this), fSearchOp, lpSearchFilter?.getPointer(this), dwAdditionalFlags, hTransaction?.getPointer(this)) }

fun FindFirstFileTransactedW(lpFileName: CPointer<*>?, fInfoLevelId: Int, lpFindFileData: CPointer<*>?, fSearchOp: Int, lpSearchFilter: CPointer<*>?, dwAdditionalFlags: UInt, hTransaction: CPointer<*>?): COpaquePointer? = proc(procs, 372, "KERNEL32.dll", "FindFirstFileTransactedW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Long>>()!!(address(lpFileName), fInfoLevelId, address(lpFindFileData), fSearchOp, address(lpSearchFilter), dwAdditionalFlags.toInt(), address(hTransaction)).toCPointer<COpaque>()

fun FindFirstFileTransactedW(lpFileName: CValuesRef<*>?, fInfoLevelId: Int, lpFindFileData: CValuesRef<*>?, fSearchOp: Int, lpSearchFilter: CValuesRef<*>?, dwAdditionalFlags: UInt, hTransaction: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstFileTransactedW(lpFileName?.getPointer(this), fInfoLevelId, lpFindFileData?.getPointer(this), fSearchOp, lpSearchFilter?.getPointer(this), dwAdditionalFlags, hTransaction?.getPointer(this)) }

fun CopyFileA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, bFailIfExists: Int): Int = proc(procs, 373, "KERNEL32.dll", "CopyFileA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), bFailIfExists)

fun CopyFileA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, bFailIfExists: Int): Int = memScoped { CopyFileA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), bFailIfExists) }

fun CopyFileW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, bFailIfExists: Int): Int = proc(procs, 374, "KERNEL32.dll", "CopyFileW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), bFailIfExists)

fun CopyFileW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, bFailIfExists: Int): Int = memScoped { CopyFileW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), bFailIfExists) }

fun CopyFileExA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, pbCancel: CPointer<*>?, dwCopyFlags: UInt): Int = proc(procs, 375, "KERNEL32.dll", "CopyFileExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), address(pbCancel), dwCopyFlags.toInt())

fun CopyFileExA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, pbCancel: CValuesRef<*>?, dwCopyFlags: UInt): Int = memScoped { CopyFileExA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), pbCancel?.getPointer(this), dwCopyFlags) }

fun CopyFileExW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, pbCancel: CPointer<*>?, dwCopyFlags: UInt): Int = proc(procs, 376, "KERNEL32.dll", "CopyFileExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), address(pbCancel), dwCopyFlags.toInt())

fun CopyFileExW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, pbCancel: CValuesRef<*>?, dwCopyFlags: UInt): Int = memScoped { CopyFileExW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), pbCancel?.getPointer(this), dwCopyFlags) }

fun CopyFileTransactedA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, pbCancel: CPointer<*>?, dwCopyFlags: UInt, hTransaction: CPointer<*>?): Int = proc(procs, 377, "KERNEL32.dll", "CopyFileTransactedA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), address(pbCancel), dwCopyFlags.toInt(), address(hTransaction))

fun CopyFileTransactedA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, pbCancel: CValuesRef<*>?, dwCopyFlags: UInt, hTransaction: CValuesRef<*>?): Int = memScoped { CopyFileTransactedA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), pbCancel?.getPointer(this), dwCopyFlags, hTransaction?.getPointer(this)) }

fun CopyFileTransactedW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, pbCancel: CPointer<*>?, dwCopyFlags: UInt, hTransaction: CPointer<*>?): Int = proc(procs, 378, "KERNEL32.dll", "CopyFileTransactedW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), address(pbCancel), dwCopyFlags.toInt(), address(hTransaction))

fun CopyFileTransactedW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, pbCancel: CValuesRef<*>?, dwCopyFlags: UInt, hTransaction: CValuesRef<*>?): Int = memScoped { CopyFileTransactedW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), pbCancel?.getPointer(this), dwCopyFlags, hTransaction?.getPointer(this)) }

fun CopyFile2(pwszExistingFileName: CPointer<*>?, pwszNewFileName: CPointer<*>?, pExtendedParameters: CPointer<*>?): Int = proc(procs, 379, "KERNEL32.dll", "CopyFile2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwszExistingFileName), address(pwszNewFileName), address(pExtendedParameters))

fun CopyFile2(pwszExistingFileName: CValuesRef<*>?, pwszNewFileName: CValuesRef<*>?, pExtendedParameters: CValuesRef<*>?): Int = memScoped { CopyFile2(pwszExistingFileName?.getPointer(this), pwszNewFileName?.getPointer(this), pExtendedParameters?.getPointer(this)) }

fun MoveFileA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?): Int = proc(procs, 380, "KERNEL32.dll", "MoveFileA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName))

fun MoveFileA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?): Int = memScoped { MoveFileA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this)) }

fun MoveFileW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?): Int = proc(procs, 381, "KERNEL32.dll", "MoveFileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName))

fun MoveFileW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?): Int = memScoped { MoveFileW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this)) }

fun MoveFileExA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 382, "KERNEL32.dll", "MoveFileExA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), dwFlags.toInt())

fun MoveFileExA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { MoveFileExA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), dwFlags) }

fun MoveFileExW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 383, "KERNEL32.dll", "MoveFileExW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), dwFlags.toInt())

fun MoveFileExW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { MoveFileExW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), dwFlags) }

fun MoveFileWithProgressA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 384, "KERNEL32.dll", "MoveFileWithProgressA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), dwFlags.toInt())

fun MoveFileWithProgressA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { MoveFileWithProgressA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), dwFlags) }

fun MoveFileWithProgressW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 385, "KERNEL32.dll", "MoveFileWithProgressW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), dwFlags.toInt())

fun MoveFileWithProgressW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { MoveFileWithProgressW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), dwFlags) }

fun MoveFileTransactedA(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, dwFlags: UInt, hTransaction: CPointer<*>?): Int = proc(procs, 386, "KERNEL32.dll", "MoveFileTransactedA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), dwFlags.toInt(), address(hTransaction))

fun MoveFileTransactedA(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, dwFlags: UInt, hTransaction: CValuesRef<*>?): Int = memScoped { MoveFileTransactedA(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), dwFlags, hTransaction?.getPointer(this)) }

fun MoveFileTransactedW(lpExistingFileName: CPointer<*>?, lpNewFileName: CPointer<*>?, lpProgressRoutine: CPointer<*>?, lpData: CPointer<*>?, dwFlags: UInt, hTransaction: CPointer<*>?): Int = proc(procs, 387, "KERNEL32.dll", "MoveFileTransactedW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(lpExistingFileName), address(lpNewFileName), address(lpProgressRoutine), address(lpData), dwFlags.toInt(), address(hTransaction))

fun MoveFileTransactedW(lpExistingFileName: CValuesRef<*>?, lpNewFileName: CValuesRef<*>?, lpProgressRoutine: CValuesRef<*>?, lpData: CValuesRef<*>?, dwFlags: UInt, hTransaction: CValuesRef<*>?): Int = memScoped { MoveFileTransactedW(lpExistingFileName?.getPointer(this), lpNewFileName?.getPointer(this), lpProgressRoutine?.getPointer(this), lpData?.getPointer(this), dwFlags, hTransaction?.getPointer(this)) }

fun ReplaceFileA(lpReplacedFileName: CPointer<*>?, lpReplacementFileName: CPointer<*>?, lpBackupFileName: CPointer<*>?, dwReplaceFlags: UInt, lpExclude: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 388, "KERNEL32.dll", "ReplaceFileA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpReplacedFileName), address(lpReplacementFileName), address(lpBackupFileName), dwReplaceFlags.toInt(), address(lpExclude), address(lpReserved))

fun ReplaceFileA(lpReplacedFileName: CValuesRef<*>?, lpReplacementFileName: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?, dwReplaceFlags: UInt, lpExclude: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { ReplaceFileA(lpReplacedFileName?.getPointer(this), lpReplacementFileName?.getPointer(this), lpBackupFileName?.getPointer(this), dwReplaceFlags, lpExclude?.getPointer(this), lpReserved?.getPointer(this)) }

fun ReplaceFileW(lpReplacedFileName: CPointer<*>?, lpReplacementFileName: CPointer<*>?, lpBackupFileName: CPointer<*>?, dwReplaceFlags: UInt, lpExclude: CPointer<*>?, lpReserved: CPointer<*>?): Int = proc(procs, 389, "KERNEL32.dll", "ReplaceFileW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpReplacedFileName), address(lpReplacementFileName), address(lpBackupFileName), dwReplaceFlags.toInt(), address(lpExclude), address(lpReserved))

fun ReplaceFileW(lpReplacedFileName: CValuesRef<*>?, lpReplacementFileName: CValuesRef<*>?, lpBackupFileName: CValuesRef<*>?, dwReplaceFlags: UInt, lpExclude: CValuesRef<*>?, lpReserved: CValuesRef<*>?): Int = memScoped { ReplaceFileW(lpReplacedFileName?.getPointer(this), lpReplacementFileName?.getPointer(this), lpBackupFileName?.getPointer(this), dwReplaceFlags, lpExclude?.getPointer(this), lpReserved?.getPointer(this)) }

fun CreateHardLinkA(lpFileName: CPointer<*>?, lpExistingFileName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 390, "KERNEL32.dll", "CreateHardLinkA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileName), address(lpExistingFileName), address(lpSecurityAttributes))

fun CreateHardLinkA(lpFileName: CValuesRef<*>?, lpExistingFileName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateHardLinkA(lpFileName?.getPointer(this), lpExistingFileName?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateHardLinkW(lpFileName: CPointer<*>?, lpExistingFileName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?): Int = proc(procs, 391, "KERNEL32.dll", "CreateHardLinkW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFileName), address(lpExistingFileName), address(lpSecurityAttributes))

fun CreateHardLinkW(lpFileName: CValuesRef<*>?, lpExistingFileName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?): Int = memScoped { CreateHardLinkW(lpFileName?.getPointer(this), lpExistingFileName?.getPointer(this), lpSecurityAttributes?.getPointer(this)) }

fun CreateHardLinkTransactedA(lpFileName: CPointer<*>?, lpExistingFileName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 392, "KERNEL32.dll", "CreateHardLinkTransactedA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpFileName), address(lpExistingFileName), address(lpSecurityAttributes), address(hTransaction))

fun CreateHardLinkTransactedA(lpFileName: CValuesRef<*>?, lpExistingFileName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { CreateHardLinkTransactedA(lpFileName?.getPointer(this), lpExistingFileName?.getPointer(this), lpSecurityAttributes?.getPointer(this), hTransaction?.getPointer(this)) }

fun CreateHardLinkTransactedW(lpFileName: CPointer<*>?, lpExistingFileName: CPointer<*>?, lpSecurityAttributes: CPointer<*>?, hTransaction: CPointer<*>?): Int = proc(procs, 393, "KERNEL32.dll", "CreateHardLinkTransactedW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpFileName), address(lpExistingFileName), address(lpSecurityAttributes), address(hTransaction))

fun CreateHardLinkTransactedW(lpFileName: CValuesRef<*>?, lpExistingFileName: CValuesRef<*>?, lpSecurityAttributes: CValuesRef<*>?, hTransaction: CValuesRef<*>?): Int = memScoped { CreateHardLinkTransactedW(lpFileName?.getPointer(this), lpExistingFileName?.getPointer(this), lpSecurityAttributes?.getPointer(this), hTransaction?.getPointer(this)) }

fun FindFirstStreamTransactedW(lpFileName: CPointer<*>?, InfoLevel: Int, lpFindStreamData: CPointer<*>?, dwFlags: UInt, hTransaction: CPointer<*>?): COpaquePointer? = proc(procs, 394, "KERNEL32.dll", "FindFirstStreamTransactedW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Long>>()!!(address(lpFileName), InfoLevel, address(lpFindStreamData), dwFlags.toInt(), address(hTransaction)).toCPointer<COpaque>()

fun FindFirstStreamTransactedW(lpFileName: CValuesRef<*>?, InfoLevel: Int, lpFindStreamData: CValuesRef<*>?, dwFlags: UInt, hTransaction: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstStreamTransactedW(lpFileName?.getPointer(this), InfoLevel, lpFindStreamData?.getPointer(this), dwFlags, hTransaction?.getPointer(this)) }

fun FindFirstFileNameTransactedW(lpFileName: CPointer<*>?, dwFlags: UInt, StringLength: CPointer<*>?, LinkName: CPointer<*>?, hTransaction: CPointer<*>?): COpaquePointer? = proc(procs, 395, "KERNEL32.dll", "FindFirstFileNameTransactedW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Long>>()!!(address(lpFileName), dwFlags.toInt(), address(StringLength), address(LinkName), address(hTransaction)).toCPointer<COpaque>()

fun FindFirstFileNameTransactedW(lpFileName: CValuesRef<*>?, dwFlags: UInt, StringLength: CValuesRef<*>?, LinkName: CValuesRef<*>?, hTransaction: CValuesRef<*>?): COpaquePointer? = memScoped { FindFirstFileNameTransactedW(lpFileName?.getPointer(this), dwFlags, StringLength?.getPointer(this), LinkName?.getPointer(this), hTransaction?.getPointer(this)) }

fun SetVolumeLabelA(lpRootPathName: CPointer<*>?, lpVolumeName: CPointer<*>?): Int = proc(procs, 396, "KERNEL32.dll", "SetVolumeLabelA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpRootPathName), address(lpVolumeName))

fun SetVolumeLabelA(lpRootPathName: CValuesRef<*>?, lpVolumeName: CValuesRef<*>?): Int = memScoped { SetVolumeLabelA(lpRootPathName?.getPointer(this), lpVolumeName?.getPointer(this)) }

fun SetVolumeLabelW(lpRootPathName: CPointer<*>?, lpVolumeName: CPointer<*>?): Int = proc(procs, 397, "KERNEL32.dll", "SetVolumeLabelW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpRootPathName), address(lpVolumeName))

fun SetVolumeLabelW(lpRootPathName: CValuesRef<*>?, lpVolumeName: CValuesRef<*>?): Int = memScoped { SetVolumeLabelW(lpRootPathName?.getPointer(this), lpVolumeName?.getPointer(this)) }

fun SetFileBandwidthReservation(hFile: CPointer<*>?, nPeriodMilliseconds: UInt, nBytesPerPeriod: UInt, bDiscardable: Int, lpTransferSize: CPointer<*>?, lpNumOutstandingRequests: CPointer<*>?): Int = proc(procs, 398, "KERNEL32.dll", "SetFileBandwidthReservation").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(hFile), nPeriodMilliseconds.toInt(), nBytesPerPeriod.toInt(), bDiscardable, address(lpTransferSize), address(lpNumOutstandingRequests))

fun SetFileBandwidthReservation(hFile: CValuesRef<*>?, nPeriodMilliseconds: UInt, nBytesPerPeriod: UInt, bDiscardable: Int, lpTransferSize: CValuesRef<*>?, lpNumOutstandingRequests: CValuesRef<*>?): Int = memScoped { SetFileBandwidthReservation(hFile?.getPointer(this), nPeriodMilliseconds, nBytesPerPeriod, bDiscardable, lpTransferSize?.getPointer(this), lpNumOutstandingRequests?.getPointer(this)) }

fun GetFileBandwidthReservation(hFile: CPointer<*>?, lpPeriodMilliseconds: CPointer<*>?, lpBytesPerPeriod: CPointer<*>?, pDiscardable: CPointer<*>?, lpTransferSize: CPointer<*>?, lpNumOutstandingRequests: CPointer<*>?): Int = proc(procs, 399, "KERNEL32.dll", "GetFileBandwidthReservation").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hFile), address(lpPeriodMilliseconds), address(lpBytesPerPeriod), address(pDiscardable), address(lpTransferSize), address(lpNumOutstandingRequests))

fun GetFileBandwidthReservation(hFile: CValuesRef<*>?, lpPeriodMilliseconds: CValuesRef<*>?, lpBytesPerPeriod: CValuesRef<*>?, pDiscardable: CValuesRef<*>?, lpTransferSize: CValuesRef<*>?, lpNumOutstandingRequests: CValuesRef<*>?): Int = memScoped { GetFileBandwidthReservation(hFile?.getPointer(this), lpPeriodMilliseconds?.getPointer(this), lpBytesPerPeriod?.getPointer(this), pDiscardable?.getPointer(this), lpTransferSize?.getPointer(this), lpNumOutstandingRequests?.getPointer(this)) }

fun ReadDirectoryChangesW(hDirectory: CPointer<*>?, lpBuffer: CPointer<*>?, nBufferLength: UInt, bWatchSubtree: Int, dwNotifyFilter: UInt, lpBytesReturned: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 400, "KERNEL32.dll", "ReadDirectoryChangesW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(hDirectory), address(lpBuffer), nBufferLength.toInt(), bWatchSubtree, dwNotifyFilter.toInt(), address(lpBytesReturned), address(lpOverlapped), address(lpCompletionRoutine))

fun ReadDirectoryChangesW(hDirectory: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nBufferLength: UInt, bWatchSubtree: Int, dwNotifyFilter: UInt, lpBytesReturned: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { ReadDirectoryChangesW(hDirectory?.getPointer(this), lpBuffer?.getPointer(this), nBufferLength, bWatchSubtree, dwNotifyFilter, lpBytesReturned?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun ReadDirectoryChangesExW(hDirectory: CPointer<*>?, lpBuffer: CPointer<*>?, nBufferLength: UInt, bWatchSubtree: Int, dwNotifyFilter: UInt, lpBytesReturned: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?, ReadDirectoryNotifyInformationClass: Int): Int = proc(procs, 401, "KERNEL32.dll", "ReadDirectoryChangesExW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Int) -> Int>>()!!(address(hDirectory), address(lpBuffer), nBufferLength.toInt(), bWatchSubtree, dwNotifyFilter.toInt(), address(lpBytesReturned), address(lpOverlapped), address(lpCompletionRoutine), ReadDirectoryNotifyInformationClass)

fun ReadDirectoryChangesExW(hDirectory: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nBufferLength: UInt, bWatchSubtree: Int, dwNotifyFilter: UInt, lpBytesReturned: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?, ReadDirectoryNotifyInformationClass: Int): Int = memScoped { ReadDirectoryChangesExW(hDirectory?.getPointer(this), lpBuffer?.getPointer(this), nBufferLength, bWatchSubtree, dwNotifyFilter, lpBytesReturned?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this), ReadDirectoryNotifyInformationClass) }

fun FindFirstVolumeA(lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): COpaquePointer? = proc(procs, 402, "KERNEL32.dll", "FindFirstVolumeA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpszVolumeName), cchBufferLength.toInt()).toCPointer<COpaque>()

fun FindFirstVolumeA(lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): COpaquePointer? = memScoped { FindFirstVolumeA(lpszVolumeName?.getPointer(this), cchBufferLength) }

fun FindNextVolumeA(hFindVolume: CPointer<*>?, lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 403, "KERNEL32.dll", "FindNextVolumeA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hFindVolume), address(lpszVolumeName), cchBufferLength.toInt())

fun FindNextVolumeA(hFindVolume: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { FindNextVolumeA(hFindVolume?.getPointer(this), lpszVolumeName?.getPointer(this), cchBufferLength) }

fun FindFirstVolumeMountPointA(lpszRootPathName: CPointer<*>?, lpszVolumeMountPoint: CPointer<*>?, cchBufferLength: UInt): COpaquePointer? = proc(procs, 404, "KERNEL32.dll", "FindFirstVolumeMountPointA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpszRootPathName), address(lpszVolumeMountPoint), cchBufferLength.toInt()).toCPointer<COpaque>()

fun FindFirstVolumeMountPointA(lpszRootPathName: CValuesRef<*>?, lpszVolumeMountPoint: CValuesRef<*>?, cchBufferLength: UInt): COpaquePointer? = memScoped { FindFirstVolumeMountPointA(lpszRootPathName?.getPointer(this), lpszVolumeMountPoint?.getPointer(this), cchBufferLength) }

fun FindFirstVolumeMountPointW(lpszRootPathName: CPointer<*>?, lpszVolumeMountPoint: CPointer<*>?, cchBufferLength: UInt): COpaquePointer? = proc(procs, 405, "KERNEL32.dll", "FindFirstVolumeMountPointW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpszRootPathName), address(lpszVolumeMountPoint), cchBufferLength.toInt()).toCPointer<COpaque>()

fun FindFirstVolumeMountPointW(lpszRootPathName: CValuesRef<*>?, lpszVolumeMountPoint: CValuesRef<*>?, cchBufferLength: UInt): COpaquePointer? = memScoped { FindFirstVolumeMountPointW(lpszRootPathName?.getPointer(this), lpszVolumeMountPoint?.getPointer(this), cchBufferLength) }

fun FindNextVolumeMountPointA(hFindVolumeMountPoint: CPointer<*>?, lpszVolumeMountPoint: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 406, "KERNEL32.dll", "FindNextVolumeMountPointA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hFindVolumeMountPoint), address(lpszVolumeMountPoint), cchBufferLength.toInt())

fun FindNextVolumeMountPointA(hFindVolumeMountPoint: CValuesRef<*>?, lpszVolumeMountPoint: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { FindNextVolumeMountPointA(hFindVolumeMountPoint?.getPointer(this), lpszVolumeMountPoint?.getPointer(this), cchBufferLength) }

fun FindNextVolumeMountPointW(hFindVolumeMountPoint: CPointer<*>?, lpszVolumeMountPoint: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 407, "KERNEL32.dll", "FindNextVolumeMountPointW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hFindVolumeMountPoint), address(lpszVolumeMountPoint), cchBufferLength.toInt())

fun FindNextVolumeMountPointW(hFindVolumeMountPoint: CValuesRef<*>?, lpszVolumeMountPoint: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { FindNextVolumeMountPointW(hFindVolumeMountPoint?.getPointer(this), lpszVolumeMountPoint?.getPointer(this), cchBufferLength) }

fun FindVolumeMountPointClose(hFindVolumeMountPoint: CPointer<*>?): Int = proc(procs, 408, "KERNEL32.dll", "FindVolumeMountPointClose").toCPointer<CFunction<(Long) -> Int>>()!!(address(hFindVolumeMountPoint))

fun FindVolumeMountPointClose(hFindVolumeMountPoint: CValuesRef<*>?): Int = memScoped { FindVolumeMountPointClose(hFindVolumeMountPoint?.getPointer(this)) }

fun SetVolumeMountPointA(lpszVolumeMountPoint: CPointer<*>?, lpszVolumeName: CPointer<*>?): Int = proc(procs, 409, "KERNEL32.dll", "SetVolumeMountPointA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszVolumeMountPoint), address(lpszVolumeName))

fun SetVolumeMountPointA(lpszVolumeMountPoint: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?): Int = memScoped { SetVolumeMountPointA(lpszVolumeMountPoint?.getPointer(this), lpszVolumeName?.getPointer(this)) }

fun SetVolumeMountPointW(lpszVolumeMountPoint: CPointer<*>?, lpszVolumeName: CPointer<*>?): Int = proc(procs, 410, "KERNEL32.dll", "SetVolumeMountPointW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszVolumeMountPoint), address(lpszVolumeName))

fun SetVolumeMountPointW(lpszVolumeMountPoint: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?): Int = memScoped { SetVolumeMountPointW(lpszVolumeMountPoint?.getPointer(this), lpszVolumeName?.getPointer(this)) }

fun DeleteVolumeMountPointA(lpszVolumeMountPoint: CPointer<*>?): Int = proc(procs, 411, "KERNEL32.dll", "DeleteVolumeMountPointA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszVolumeMountPoint))

fun DeleteVolumeMountPointA(lpszVolumeMountPoint: CValuesRef<*>?): Int = memScoped { DeleteVolumeMountPointA(lpszVolumeMountPoint?.getPointer(this)) }

fun GetVolumeNameForVolumeMountPointA(lpszVolumeMountPoint: CPointer<*>?, lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 412, "KERNEL32.dll", "GetVolumeNameForVolumeMountPointA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszVolumeMountPoint), address(lpszVolumeName), cchBufferLength.toInt())

fun GetVolumeNameForVolumeMountPointA(lpszVolumeMountPoint: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { GetVolumeNameForVolumeMountPointA(lpszVolumeMountPoint?.getPointer(this), lpszVolumeName?.getPointer(this), cchBufferLength) }

fun GetVolumePathNameA(lpszFileName: CPointer<*>?, lpszVolumePathName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 413, "KERNEL32.dll", "GetVolumePathNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszFileName), address(lpszVolumePathName), cchBufferLength.toInt())

fun GetVolumePathNameA(lpszFileName: CValuesRef<*>?, lpszVolumePathName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { GetVolumePathNameA(lpszFileName?.getPointer(this), lpszVolumePathName?.getPointer(this), cchBufferLength) }

fun GetVolumePathNamesForVolumeNameA(lpszVolumeName: CPointer<*>?, lpszVolumePathNames: CPointer<*>?, cchBufferLength: UInt, lpcchReturnLength: CPointer<*>?): Int = proc(procs, 414, "KERNEL32.dll", "GetVolumePathNamesForVolumeNameA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpszVolumeName), address(lpszVolumePathNames), cchBufferLength.toInt(), address(lpcchReturnLength))

fun GetVolumePathNamesForVolumeNameA(lpszVolumeName: CValuesRef<*>?, lpszVolumePathNames: CValuesRef<*>?, cchBufferLength: UInt, lpcchReturnLength: CValuesRef<*>?): Int = memScoped { GetVolumePathNamesForVolumeNameA(lpszVolumeName?.getPointer(this), lpszVolumePathNames?.getPointer(this), cchBufferLength, lpcchReturnLength?.getPointer(this)) }

fun GetFileInformationByHandleEx(hFile: CPointer<*>?, FileInformationClass: Int, lpFileInformation: CPointer<*>?, dwBufferSize: UInt): Int = proc(procs, 415, "KERNEL32.dll", "GetFileInformationByHandleEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hFile), FileInformationClass, address(lpFileInformation), dwBufferSize.toInt())

fun GetFileInformationByHandleEx(hFile: CValuesRef<*>?, FileInformationClass: Int, lpFileInformation: CValuesRef<*>?, dwBufferSize: UInt): Int = memScoped { GetFileInformationByHandleEx(hFile?.getPointer(this), FileInformationClass, lpFileInformation?.getPointer(this), dwBufferSize) }

fun GetFileInformationByName(FileName: CPointer<*>?, FileInformationClass: Int, FileInfoBuffer: CPointer<*>?, FileInfoBufferSize: UInt): Int = proc(procs, 416, "KERNEL32.dll", "GetFileInformationByName").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(FileName), FileInformationClass, address(FileInfoBuffer), FileInfoBufferSize.toInt())

fun GetFileInformationByName(FileName: CValuesRef<*>?, FileInformationClass: Int, FileInfoBuffer: CValuesRef<*>?, FileInfoBufferSize: UInt): Int = memScoped { GetFileInformationByName(FileName?.getPointer(this), FileInformationClass, FileInfoBuffer?.getPointer(this), FileInfoBufferSize) }

fun OpenFileById(hVolumeHint: CPointer<*>?, lpFileId: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CPointer<*>?, dwFlagsAndAttributes: UInt): COpaquePointer? = proc(procs, 417, "KERNEL32.dll", "OpenFileById").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Long>>()!!(address(hVolumeHint), address(lpFileId), dwDesiredAccess.toInt(), dwShareMode.toInt(), address(lpSecurityAttributes), dwFlagsAndAttributes.toInt()).toCPointer<COpaque>()

fun OpenFileById(hVolumeHint: CValuesRef<*>?, lpFileId: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, lpSecurityAttributes: CValuesRef<*>?, dwFlagsAndAttributes: UInt): COpaquePointer? = memScoped { OpenFileById(hVolumeHint?.getPointer(this), lpFileId?.getPointer(this), dwDesiredAccess, dwShareMode, lpSecurityAttributes?.getPointer(this), dwFlagsAndAttributes) }

fun CreateSymbolicLinkA(lpSymlinkFileName: CPointer<*>?, lpTargetFileName: CPointer<*>?, dwFlags: UInt): UByte = proc(procs, 418, "KERNEL32.dll", "CreateSymbolicLinkA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpSymlinkFileName), address(lpTargetFileName), dwFlags.toInt()).toUByte()

fun CreateSymbolicLinkA(lpSymlinkFileName: CValuesRef<*>?, lpTargetFileName: CValuesRef<*>?, dwFlags: UInt): UByte = memScoped { CreateSymbolicLinkA(lpSymlinkFileName?.getPointer(this), lpTargetFileName?.getPointer(this), dwFlags) }

fun CreateSymbolicLinkW(lpSymlinkFileName: CPointer<*>?, lpTargetFileName: CPointer<*>?, dwFlags: UInt): UByte = proc(procs, 419, "KERNEL32.dll", "CreateSymbolicLinkW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpSymlinkFileName), address(lpTargetFileName), dwFlags.toInt()).toUByte()

fun CreateSymbolicLinkW(lpSymlinkFileName: CValuesRef<*>?, lpTargetFileName: CValuesRef<*>?, dwFlags: UInt): UByte = memScoped { CreateSymbolicLinkW(lpSymlinkFileName?.getPointer(this), lpTargetFileName?.getPointer(this), dwFlags) }

fun CreateSymbolicLinkTransactedA(lpSymlinkFileName: CPointer<*>?, lpTargetFileName: CPointer<*>?, dwFlags: UInt, hTransaction: CPointer<*>?): UByte = proc(procs, 420, "KERNEL32.dll", "CreateSymbolicLinkTransactedA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpSymlinkFileName), address(lpTargetFileName), dwFlags.toInt(), address(hTransaction)).toUByte()

fun CreateSymbolicLinkTransactedA(lpSymlinkFileName: CValuesRef<*>?, lpTargetFileName: CValuesRef<*>?, dwFlags: UInt, hTransaction: CValuesRef<*>?): UByte = memScoped { CreateSymbolicLinkTransactedA(lpSymlinkFileName?.getPointer(this), lpTargetFileName?.getPointer(this), dwFlags, hTransaction?.getPointer(this)) }

fun CreateSymbolicLinkTransactedW(lpSymlinkFileName: CPointer<*>?, lpTargetFileName: CPointer<*>?, dwFlags: UInt, hTransaction: CPointer<*>?): UByte = proc(procs, 421, "KERNEL32.dll", "CreateSymbolicLinkTransactedW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpSymlinkFileName), address(lpTargetFileName), dwFlags.toInt(), address(hTransaction)).toUByte()

fun CreateSymbolicLinkTransactedW(lpSymlinkFileName: CValuesRef<*>?, lpTargetFileName: CValuesRef<*>?, dwFlags: UInt, hTransaction: CValuesRef<*>?): UByte = memScoped { CreateSymbolicLinkTransactedW(lpSymlinkFileName?.getPointer(this), lpTargetFileName?.getPointer(this), dwFlags, hTransaction?.getPointer(this)) }

class BY_HANDLE_FILE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwFileAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ftCreationTime: platform.windows.FILETIME get() = memberAt(4L)
    val ftLastAccessTime: platform.windows.FILETIME get() = memberAt(12L)
    val ftLastWriteTime: platform.windows.FILETIME get() = memberAt(20L)
    var dwVolumeSerialNumber: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var nFileSizeHigh: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var nFileSizeLow: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var nNumberOfLinks: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFileIndexHigh: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var nFileIndexLow: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias CLFS_CONTEXT_MODE = Int

const val ClfsContextNone: Int = 0

const val ClfsContextUndoNext: Int = 1

const val ClfsContextPrevious: Int = 2

const val ClfsContextForward: Int = 3

typealias CLFS_FLAG = UInt

const val CLFS_FLAG_FORCE_APPEND: UInt = 0x1u

const val CLFS_FLAG_FORCE_FLUSH: UInt = 0x2u

const val CLFS_FLAG_NO_FLAGS: UInt = 0x0u

const val CLFS_FLAG_USE_RESERVATION: UInt = 0x4u

typealias CLFS_IOSTATS_CLASS = Int

const val ClfsIoStatsDefault: Int = 0

const val ClfsIoStatsMax: Int = 65535

typealias CLFS_LOG_ARCHIVE_MODE = Int

const val ClfsLogArchiveEnabled: Int = 1

const val ClfsLogArchiveDisabled: Int = 2

class CLFS_LOG_NAME_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var NameLengthInBytes: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Name: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class CLFS_MGMT_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Notification: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Lsn: CLS_LSN get() = memberAt(8L)
    var LogIsPinned: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

typealias CLFS_MGMT_NOTIFICATION_TYPE = Int

const val ClfsMgmtAdvanceTailNotification: Int = 0

const val ClfsMgmtLogFullHandlerNotification: Int = 1

const val ClfsMgmtLogUnpinnedNotification: Int = 2

const val ClfsMgmtLogWriteNotification: Int = 3

class CLFS_MGMT_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _PolicyParameters_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _MaximumSize_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Containers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _MinimumSize_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Containers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _NewContainerSize_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var SizeInBytes: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _GrowthRate_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var AbsoluteGrowthInContainers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var RelativeGrowthPercentage: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _LogTail_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var MinimumAvailablePercentage: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var MinimumAvailableContainers: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _AutoShrink_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Percentage: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _AutoGrow_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Enabled: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _NewContainerPrefix_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var PrefixLengthInBytes: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            val PrefixString: CPointer<UShortVar> get() = arrayMemberAt(2L)
        }

        class _NewContainerSuffix_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var NextContainerSuffix: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        class _NewContainerExtension_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var ExtensionLengthInBytes: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            val ExtensionString: CPointer<UShortVar> get() = arrayMemberAt(2L)
        }

        val MaximumSize: _MaximumSize_e__Struct get() = memberAt(0L)
        val MinimumSize: _MinimumSize_e__Struct get() = memberAt(0L)
        val NewContainerSize: _NewContainerSize_e__Struct get() = memberAt(0L)
        val GrowthRate: _GrowthRate_e__Struct get() = memberAt(0L)
        val LogTail: _LogTail_e__Struct get() = memberAt(0L)
        val AutoShrink: _AutoShrink_e__Struct get() = memberAt(0L)
        val AutoGrow: _AutoGrow_e__Struct get() = memberAt(0L)
        val NewContainerPrefix: _NewContainerPrefix_e__Struct get() = memberAt(0L)
        val NewContainerSuffix: _NewContainerSuffix_e__Struct get() = memberAt(0L)
        val NewContainerExtension: _NewContainerExtension_e__Struct get() = memberAt(0L)
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LengthInBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PolicyFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PolicyType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val PolicyParameters: _PolicyParameters_e__Union get() = memberAt(16L)
}

typealias CLFS_MGMT_POLICY_TYPE = Int

const val ClfsMgmtPolicyMaximumSize: Int = 0

const val ClfsMgmtPolicyMinimumSize: Int = 1

const val ClfsMgmtPolicyNewContainerSize: Int = 2

const val ClfsMgmtPolicyGrowthRate: Int = 3

const val ClfsMgmtPolicyLogTail: Int = 4

const val ClfsMgmtPolicyAutoShrink: Int = 5

const val ClfsMgmtPolicyAutoGrow: Int = 6

const val ClfsMgmtPolicyNewContainerPrefix: Int = 7

const val ClfsMgmtPolicyNewContainerSuffix: Int = 8

const val ClfsMgmtPolicyNewContainerExtension: Int = 9

const val ClfsMgmtPolicyInvalid: Int = 10

class CLFS_NODE_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbNode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CLFS_PHYSICAL_LSN_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var StreamIdentifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val VirtualLsn: CLS_LSN get() = memberAt(8L)
    val PhysicalLsn: CLS_LSN get() = memberAt(16L)
}

class CLFS_STREAM_ID_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var StreamIdentifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class CLS_ARCHIVE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(592, 8)

    var coffLow: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var coffHigh: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val infoContainer: CLS_CONTAINER_INFORMATION get() = memberAt(16L)
}

class CLS_CONTAINER_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(576, 8)

    var FileAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CreationTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var LastAccessTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var LastWriteTime: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ContainerSize: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var FileNameActualLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(48L)
    var State: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
    var PhysicalContainerId: UInt
        get() = memberAt<UIntVar>(564L).value
        set(value) {
            memberAt<UIntVar>(564L).value = value
        }
    var LogicalContainerId: UInt
        get() = memberAt<UIntVar>(568L).value
        set(value) {
            memberAt<UIntVar>(568L).value = value
        }
}

typealias CLS_CONTEXT_MODE = Int

const val ClsContextNone: Int = 0

const val ClsContextUndoNext: Int = 1

const val ClsContextPrevious: Int = 2

const val ClsContextForward: Int = 3

class CLS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var TotalAvailable: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var CurrentAvailable: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var TotalReservation: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var BaseFileSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ContainerSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var TotalContainers: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var FreeContainers: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var TotalClients: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var FlushThreshold: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SectorSize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val MinArchiveTailLsn: CLS_LSN get() = memberAt(64L)
    val BaseLsn: CLS_LSN get() = memberAt(72L)
    val LastFlushedLsn: CLS_LSN get() = memberAt(80L)
    val LastLsn: CLS_LSN get() = memberAt(88L)
    val RestartLsn: CLS_LSN get() = memberAt(96L)
    val Identity: GUID get() = memberAt(104L)
}

typealias CLS_IOSTATS_CLASS = Int

const val ClsIoStatsDefault: Int = 0

const val ClsIoStatsMax: Int = 65535

class CLS_IO_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdrIoStats: CLS_IO_STATISTICS_HEADER get() = memberAt(0L)
    var cFlush: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var cbFlush: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var cMetaFlush: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var cbMetaFlush: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class CLS_IO_STATISTICS_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var ubMajorVersion: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ubMinorVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var eStatsClass: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cbLength: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var coffData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias CLS_LOG_INFORMATION_CLASS = Int

const val ClfsLogBasicInformation: Int = 0

const val ClfsLogBasicInformationPhysical: Int = 1

const val ClfsLogPhysicalNameInformation: Int = 2

const val ClfsLogStreamIdentifierInformation: Int = 3

const val ClfsLogSystemMarkingInformation: Int = 4

const val ClfsLogPhysicalLsnInformation: Int = 5

class CLS_LSN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Internal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class CLS_SCAN_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val cidNode: CLFS_NODE_ID get() = memberAt(0L)
    var hLog: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cContainers: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cContainersReturned: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var eScanMode: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var pinfoContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class CLS_WRITE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ByteLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias COMPRESSION_FORMAT = UShort

const val COMPRESSION_FORMAT_NONE: UShort = 0u

const val COMPRESSION_FORMAT_DEFAULT: UShort = 1u

const val COMPRESSION_FORMAT_LZNT1: UShort = 2u

const val COMPRESSION_FORMAT_XPRESS: UShort = 3u

const val COMPRESSION_FORMAT_XPRESS_HUFF: UShort = 4u

const val COMPRESSION_FORMAT_XP10: UShort = 5u

const val COMPRESSION_FORMAT_LZ4: UShort = 6u

const val COMPRESSION_FORMAT_DEFLATE: UShort = 7u

const val COMPRESSION_FORMAT_ZLIB: UShort = 8u

class CONNECTION_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var coni0_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class CONNECTION_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var coni1_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var coni1_type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var coni1_num_opens: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var coni1_num_users: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var coni1_time: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var coni1_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var coni1_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias COPYFILE2_COPY_PHASE = Int

const val COPYFILE2_PHASE_NONE: Int = 0

const val COPYFILE2_PHASE_PREPARE_SOURCE: Int = 1

const val COPYFILE2_PHASE_PREPARE_DEST: Int = 2

const val COPYFILE2_PHASE_READ_SOURCE: Int = 3

const val COPYFILE2_PHASE_WRITE_DESTINATION: Int = 4

const val COPYFILE2_PHASE_SERVER_COPY: Int = 5

const val COPYFILE2_PHASE_NAMEGRAFT_COPY: Int = 6

const val COPYFILE2_PHASE_MAX: Int = 7

class COPYFILE2_CREATE_OPLOCK_KEYS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val ParentOplockKey: GUID get() = memberAt(0L)
    val TargetOplockKey: GUID get() = memberAt(16L)
}

class COPYFILE2_EXTENDED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCopyFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pfCancel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pProgressRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pvCallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class COPYFILE2_EXTENDED_PARAMETERS_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCopyFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pfCancel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pProgressRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pvCallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwCopyFlagsV2: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ioDesiredSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ioDesiredRate: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pProgressRoutineOld: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var SourceOplockKeys: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val reserved: CPointer<COpaquePointerVar> get() = arrayMemberAt(64L)
}

class COPYFILE2_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(72, 8)

        class _ChunkStarted_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(56, 8)

            var dwStreamNumber: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwReserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var hSourceFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var hDestinationFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var uliChunkNumber: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var uliChunkSize: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
            var uliStreamSize: ULong
                get() = memberAt<ULongVar>(40L).value
                set(value) {
                    memberAt<ULongVar>(40L).value = value
                }
            var uliTotalFileSize: ULong
                get() = memberAt<ULongVar>(48L).value
                set(value) {
                    memberAt<ULongVar>(48L).value = value
                }
        }

        class _ChunkFinished_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(72, 8)

            var dwStreamNumber: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwFlags: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var hSourceFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var hDestinationFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var uliChunkNumber: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var uliChunkSize: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
            var uliStreamSize: ULong
                get() = memberAt<ULongVar>(40L).value
                set(value) {
                    memberAt<ULongVar>(40L).value = value
                }
            var uliStreamBytesTransferred: ULong
                get() = memberAt<ULongVar>(48L).value
                set(value) {
                    memberAt<ULongVar>(48L).value = value
                }
            var uliTotalFileSize: ULong
                get() = memberAt<ULongVar>(56L).value
                set(value) {
                    memberAt<ULongVar>(56L).value = value
                }
            var uliTotalBytesTransferred: ULong
                get() = memberAt<ULongVar>(64L).value
                set(value) {
                    memberAt<ULongVar>(64L).value = value
                }
        }

        class _StreamStarted_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 8)

            var dwStreamNumber: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwReserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var hSourceFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var hDestinationFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var uliStreamSize: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var uliTotalFileSize: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
        }

        class _StreamFinished_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(56, 8)

            var dwStreamNumber: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwReserved: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var hSourceFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var hDestinationFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var uliStreamSize: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var uliStreamBytesTransferred: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
            var uliTotalFileSize: ULong
                get() = memberAt<ULongVar>(40L).value
                set(value) {
                    memberAt<ULongVar>(40L).value = value
                }
            var uliTotalBytesTransferred: ULong
                get() = memberAt<ULongVar>(48L).value
                set(value) {
                    memberAt<ULongVar>(48L).value = value
                }
        }

        class _PollContinue_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var dwReserved: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Error_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(56, 8)

            var CopyPhase: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var dwStreamNumber: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var hrFailure: Int
                get() = memberAt<IntVar>(8L).value
                set(value) {
                    memberAt<IntVar>(8L).value = value
                }
            var dwReserved: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var uliChunkNumber: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
            var uliStreamSize: ULong
                get() = memberAt<ULongVar>(24L).value
                set(value) {
                    memberAt<ULongVar>(24L).value = value
                }
            var uliStreamBytesTransferred: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
            var uliTotalFileSize: ULong
                get() = memberAt<ULongVar>(40L).value
                set(value) {
                    memberAt<ULongVar>(40L).value = value
                }
            var uliTotalBytesTransferred: ULong
                get() = memberAt<ULongVar>(48L).value
                set(value) {
                    memberAt<ULongVar>(48L).value = value
                }
        }

        class _SparseChunkStatus_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var uliChunkNumber: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var uliChunkSize: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
            var uliChunkOffset: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
        }

        val ChunkStarted: _ChunkStarted_e__Struct get() = memberAt(0L)
        val ChunkFinished: _ChunkFinished_e__Struct get() = memberAt(0L)
        val StreamStarted: _StreamStarted_e__Struct get() = memberAt(0L)
        val StreamFinished: _StreamFinished_e__Struct get() = memberAt(0L)
        val PollContinue: _PollContinue_e__Struct get() = memberAt(0L)
        val Error: _Error_e__Struct get() = memberAt(0L)
        val SparseChunkStatus: _SparseChunkStatus_e__Struct get() = memberAt(0L)
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwPadding: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Info: _Info_e__Union get() = memberAt(8L)
}

typealias COPYFILE2_MESSAGE_ACTION = Int

const val COPYFILE2_PROGRESS_CONTINUE: Int = 0

const val COPYFILE2_PROGRESS_CANCEL: Int = 1

const val COPYFILE2_PROGRESS_STOP: Int = 2

const val COPYFILE2_PROGRESS_QUIET: Int = 3

const val COPYFILE2_PROGRESS_PAUSE: Int = 4

typealias COPYFILE2_MESSAGE_TYPE = Int

const val COPYFILE2_CALLBACK_NONE: Int = 0

const val COPYFILE2_CALLBACK_CHUNK_STARTED: Int = 1

const val COPYFILE2_CALLBACK_CHUNK_FINISHED: Int = 2

const val COPYFILE2_CALLBACK_STREAM_STARTED: Int = 3

const val COPYFILE2_CALLBACK_STREAM_FINISHED: Int = 4

const val COPYFILE2_CALLBACK_POLL_CONTINUE: Int = 5

const val COPYFILE2_CALLBACK_ERROR: Int = 6

const val COPYFILE2_CALLBACK_SPARSE_CHUNK_STARTED: Int = 7

const val COPYFILE2_CALLBACK_SPARSE_CHUNK_FINISHED: Int = 8

const val COPYFILE2_CALLBACK_MAX: Int = 9

typealias COPYFILE2_V2_FLAGS = UInt

const val COPY_FILE2_V2_DONT_COPY_JUNCTIONS: UInt = 0x1u

const val COPY_FILE2_V2_DISABLE_BLOCK_CLONING: UInt = 0x2u

const val COPY_FILE2_V2_VALID_FLAGS: UInt = 0x3u

typealias COPYFILE_FLAGS = UInt

const val COPY_FILE_FAIL_IF_EXISTS: UInt = 0x1u

const val COPY_FILE_RESTARTABLE: UInt = 0x2u

const val COPY_FILE_OPEN_SOURCE_FOR_WRITE: UInt = 0x4u

const val COPY_FILE_ALLOW_DECRYPTED_DESTINATION: UInt = 0x8u

const val COPY_FILE_COPY_SYMLINK: UInt = 0x800u

const val COPY_FILE_NO_BUFFERING: UInt = 0x1000u

const val COPY_FILE_REQUEST_SECURITY_PRIVILEGES: UInt = 0x2000u

const val COPY_FILE_RESUME_FROM_PAUSE: UInt = 0x4000u

const val COPY_FILE_NO_OFFLOAD: UInt = 0x40000u

const val COPY_FILE_IGNORE_EDP_BLOCK: UInt = 0x400000u

const val COPY_FILE_IGNORE_SOURCE_ENCRYPTION: UInt = 0x800000u

const val COPY_FILE_DONT_REQUEST_DEST_WRITE_DAC: UInt = 0x2000000u

const val COPY_FILE_REQUEST_COMPRESSED_TRAFFIC: UInt = 0x10000000u

const val COPY_FILE_OPEN_AND_COPY_REPARSE_POINT: UInt = 0x200000u

const val COPY_FILE_DIRECTORY: UInt = 0x80u

const val COPY_FILE_SKIP_ALTERNATE_STREAMS: UInt = 0x8000u

const val COPY_FILE_DISABLE_PRE_ALLOCATION: UInt = 0x4000000u

const val COPY_FILE_ENABLE_LOW_FREE_SPACE_MODE: UInt = 0x8000000u

const val COPY_FILE_ENABLE_SPARSE_COPY: UInt = 0x20000000u

const val COPY_FILE_DISABLE_SPARSE_COPY: UInt = 0x80000000u

typealias COPYPROGRESSROUTINE_PROGRESS = UInt

const val PROGRESS_CONTINUE: UInt = 0x0u

const val PROGRESS_CANCEL: UInt = 0x1u

const val PROGRESS_STOP: UInt = 0x2u

const val PROGRESS_QUIET: UInt = 0x3u

class CREATEFILE2_EXTENDED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFileAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFileFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSecurityQosFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpSecurityAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hTemplateFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class CREATEFILE3_EXTENDED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFileAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFileFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSecurityQosFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpSecurityAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hTemplateFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias CREATE_BIND_LINK_FLAGS = Int

const val CREATE_BIND_LINK_FLAG_NONE: Int = 0

const val CREATE_BIND_LINK_FLAG_READ_ONLY: Int = 1

const val CREATE_BIND_LINK_FLAG_MERGED: Int = 2

typealias CREATE_TAPE_PARTITION_METHOD = UInt

const val TAPE_FIXED_PARTITIONS: UInt = 0x0u

const val TAPE_INITIATOR_PARTITIONS: UInt = 0x2u

const val TAPE_SELECT_PARTITIONS: UInt = 0x1u

typealias DEFINE_DOS_DEVICE_FLAGS = UInt

const val DDD_RAW_TARGET_PATH: UInt = 0x1u

const val DDD_REMOVE_DEFINITION: UInt = 0x2u

const val DDD_EXACT_MATCH_ON_REMOVE: UInt = 0x4u

const val DDD_NO_BROADCAST_SYSTEM: UInt = 0x8u

const val DDD_LUID_BROADCAST_DRIVE: UInt = 0x10u

typealias DIRECTORY_FLAGS = Int

const val DIRECTORY_FLAGS_NONE: Int = 0

const val DIRECTORY_FLAGS_DISALLOW_PATH_REDIRECTS: Int = 1

typealias DISKQUOTA_USERNAME_RESOLVE = UInt

const val DISKQUOTA_USERNAME_RESOLVE_ASYNC: UInt = 0x2u

const val DISKQUOTA_USERNAME_RESOLVE_NONE: UInt = 0x0u

const val DISKQUOTA_USERNAME_RESOLVE_SYNC: UInt = 0x1u

class DISKQUOTA_USER_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var QuotaUsed: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var QuotaThreshold: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var QuotaLimit: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class DISK_SPACE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ActualTotalAllocationUnits: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ActualAvailableAllocationUnits: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ActualPoolUnavailableAllocationUnits: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var CallerTotalAllocationUnits: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var CallerAvailableAllocationUnits: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var CallerPoolUnavailableAllocationUnits: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var UsedAllocationUnits: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var TotalReservedAllocationUnits: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var VolumeStorageReserveAllocationUnits: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var AvailableCommittedAllocationUnits: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var PoolAvailableAllocationUnits: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var SectorsPerAllocationUnit: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var BytesPerSector: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class EFS_CERTIFICATE_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwCertEncodingType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EFS_COMPATIBILITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var EfsVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class EFS_DECRYPTION_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwDecryptionError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwHashOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbHash: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EFS_ENCRYPTION_STATUS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var bHasCurrentKey: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwEncryptionError: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class EFS_HASH_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EFS_KEY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Entropy: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Algorithm: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var KeyLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class EFS_PIN_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbPadding: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EFS_RPC_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class EFS_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var EfsVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SubVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ENCRYPTED_FILE_METADATA_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwEfsAccessType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCertificatesAdded: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEncryptionCertificate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pEfsStreamSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ENCRYPTION_CERTIFICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbTotalLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pCertBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class ENCRYPTION_CERTIFICATE_HASH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbTotalLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pHash: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpDisplayInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ENCRYPTION_CERTIFICATE_HASH_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nCert_Hash: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pUsers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ENCRYPTION_CERTIFICATE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nUsers: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pUsers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class ENCRYPTION_PROTECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbTotalLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pUserSid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpProtectorDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class ENCRYPTION_PROTECTOR_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nProtectors: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pProtectors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias ERASE_TAPE_TYPE = UInt

const val TAPE_ERASE_LONG: UInt = 0x1u

const val TAPE_ERASE_SHORT: UInt = 0x0u

class FH_OVERLAPPED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var Internal: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var InternalHigh: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var OffsetHigh: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var hEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Reserved1: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Reserved3: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Reserved4: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

typealias FILE_ACCESS_RIGHTS = UInt

const val FILE_READ_DATA: UInt = 0x1u

const val FILE_LIST_DIRECTORY: UInt = 0x1u

const val FILE_WRITE_DATA: UInt = 0x2u

const val FILE_ADD_FILE: UInt = 0x2u

const val FILE_APPEND_DATA: UInt = 0x4u

const val FILE_ADD_SUBDIRECTORY: UInt = 0x4u

const val FILE_CREATE_PIPE_INSTANCE: UInt = 0x4u

const val FILE_READ_EA: UInt = 0x8u

const val FILE_WRITE_EA: UInt = 0x10u

const val FILE_EXECUTE: UInt = 0x20u

const val FILE_TRAVERSE: UInt = 0x20u

const val FILE_DELETE_CHILD: UInt = 0x40u

const val FILE_READ_ATTRIBUTES: UInt = 0x80u

const val FILE_WRITE_ATTRIBUTES: UInt = 0x100u

const val DELETE: UInt = 0x10000u

const val READ_CONTROL: UInt = 0x20000u

const val WRITE_DAC: UInt = 0x40000u

const val WRITE_OWNER: UInt = 0x80000u

const val SYNCHRONIZE: UInt = 0x100000u

const val STANDARD_RIGHTS_REQUIRED: UInt = 0xf0000u

const val STANDARD_RIGHTS_READ: UInt = 0x20000u

const val STANDARD_RIGHTS_WRITE: UInt = 0x20000u

const val STANDARD_RIGHTS_EXECUTE: UInt = 0x20000u

const val STANDARD_RIGHTS_ALL: UInt = 0x1f0000u

const val SPECIFIC_RIGHTS_ALL: UInt = 0xffffu

const val FILE_ALL_ACCESS: UInt = 0x1f01ffu

const val FILE_GENERIC_READ: UInt = 0x120089u

const val FILE_GENERIC_WRITE: UInt = 0x120116u

const val FILE_GENERIC_EXECUTE: UInt = 0x1200a0u

typealias FILE_ACTION = UInt

const val FILE_ACTION_ADDED: UInt = 0x1u

const val FILE_ACTION_REMOVED: UInt = 0x2u

const val FILE_ACTION_MODIFIED: UInt = 0x3u

const val FILE_ACTION_RENAMED_OLD_NAME: UInt = 0x4u

const val FILE_ACTION_RENAMED_NEW_NAME: UInt = 0x5u

class FILE_ALIGNMENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var AlignmentRequirement: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class FILE_ALLOCATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var AllocationSize: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class FILE_ATTRIBUTE_TAG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FileAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReparseTag: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class FILE_BASIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var CreationTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class FILE_CASE_SENSITIVE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class FILE_COMPRESSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CompressedFileSize: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var CompressionFormat: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var CompressionUnitShift: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ChunkShift: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var ClusterShift: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(13L)
}

typealias FILE_CREATION_DISPOSITION = UInt

const val CREATE_NEW: UInt = 0x1u

const val CREATE_ALWAYS: UInt = 0x2u

const val OPEN_EXISTING: UInt = 0x3u

const val OPEN_ALWAYS: UInt = 0x4u

const val TRUNCATE_EXISTING: UInt = 0x5u

typealias FILE_DEVICE_TYPE = UInt

const val FILE_DEVICE_CD_ROM: UInt = 0x2u

const val FILE_DEVICE_DISK: UInt = 0x7u

const val FILE_DEVICE_TAPE: UInt = 0x1fu

const val FILE_DEVICE_DVD: UInt = 0x33u

class FILE_DISPOSITION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var DeleteFile: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class FILE_DISPOSITION_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias FILE_DISPOSITION_INFO_EX_FLAGS = UInt

const val FILE_DISPOSITION_FLAG_DO_NOT_DELETE: UInt = 0x0u

const val FILE_DISPOSITION_FLAG_DELETE: UInt = 0x1u

const val FILE_DISPOSITION_FLAG_POSIX_SEMANTICS: UInt = 0x2u

const val FILE_DISPOSITION_FLAG_FORCE_IMAGE_SECTION_CHECK: UInt = 0x4u

const val FILE_DISPOSITION_FLAG_ON_CLOSE: UInt = 0x8u

const val FILE_DISPOSITION_FLAG_IGNORE_READONLY_ATTRIBUTE: UInt = 0x10u

class FILE_END_OF_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var EndOfFile: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class FILE_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var VolumeOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ExtentLength: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias FILE_FLAGS_AND_ATTRIBUTES = UInt

const val FILE_ATTRIBUTE_READONLY: UInt = 0x1u

const val FILE_ATTRIBUTE_HIDDEN: UInt = 0x2u

const val FILE_ATTRIBUTE_SYSTEM: UInt = 0x4u

const val FILE_ATTRIBUTE_DIRECTORY: UInt = 0x10u

const val FILE_ATTRIBUTE_ARCHIVE: UInt = 0x20u

const val FILE_ATTRIBUTE_DEVICE: UInt = 0x40u

const val FILE_ATTRIBUTE_NORMAL: UInt = 0x80u

const val FILE_ATTRIBUTE_TEMPORARY: UInt = 0x100u

const val FILE_ATTRIBUTE_SPARSE_FILE: UInt = 0x200u

const val FILE_ATTRIBUTE_REPARSE_POINT: UInt = 0x400u

const val FILE_ATTRIBUTE_COMPRESSED: UInt = 0x800u

const val FILE_ATTRIBUTE_OFFLINE: UInt = 0x1000u

const val FILE_ATTRIBUTE_NOT_CONTENT_INDEXED: UInt = 0x2000u

const val FILE_ATTRIBUTE_ENCRYPTED: UInt = 0x4000u

const val FILE_ATTRIBUTE_INTEGRITY_STREAM: UInt = 0x8000u

const val FILE_ATTRIBUTE_VIRTUAL: UInt = 0x10000u

const val FILE_ATTRIBUTE_NO_SCRUB_DATA: UInt = 0x20000u

const val FILE_ATTRIBUTE_EA: UInt = 0x40000u

const val FILE_ATTRIBUTE_PINNED: UInt = 0x80000u

const val FILE_ATTRIBUTE_UNPINNED: UInt = 0x100000u

const val FILE_ATTRIBUTE_RECALL_ON_OPEN: UInt = 0x40000u

const val FILE_ATTRIBUTE_RECALL_ON_DATA_ACCESS: UInt = 0x400000u

const val FILE_FLAG_WRITE_THROUGH: UInt = 0x80000000u

const val FILE_FLAG_OVERLAPPED: UInt = 0x40000000u

const val FILE_FLAG_NO_BUFFERING: UInt = 0x20000000u

const val FILE_FLAG_RANDOM_ACCESS: UInt = 0x10000000u

const val FILE_FLAG_SEQUENTIAL_SCAN: UInt = 0x8000000u

const val FILE_FLAG_DELETE_ON_CLOSE: UInt = 0x4000000u

const val FILE_FLAG_BACKUP_SEMANTICS: UInt = 0x2000000u

const val FILE_FLAG_POSIX_SEMANTICS: UInt = 0x1000000u

const val FILE_FLAG_SESSION_AWARE: UInt = 0x800000u

const val FILE_FLAG_OPEN_REPARSE_POINT: UInt = 0x200000u

const val FILE_FLAG_OPEN_NO_RECALL: UInt = 0x100000u

const val FILE_FLAG_FIRST_PIPE_INSTANCE: UInt = 0x80000u

const val PIPE_ACCESS_DUPLEX: UInt = 0x3u

const val PIPE_ACCESS_INBOUND: UInt = 0x1u

const val PIPE_ACCESS_OUTBOUND: UInt = 0x2u

const val SECURITY_ANONYMOUS: UInt = 0x0u

const val SECURITY_IDENTIFICATION: UInt = 0x10000u

const val SECURITY_IMPERSONATION: UInt = 0x20000u

const val SECURITY_DELEGATION: UInt = 0x30000u

const val SECURITY_CONTEXT_TRACKING: UInt = 0x40000u

const val SECURITY_EFFECTIVE_ONLY: UInt = 0x80000u

const val SECURITY_SQOS_PRESENT: UInt = 0x100000u

const val SECURITY_VALID_SQOS_FLAGS: UInt = 0x1f0000u

typealias FILE_FLUSH_MODE = Int

const val FILE_FLUSH_DEFAULT: Int = 0

const val FILE_FLUSH_DATA: Int = 1

const val FILE_FLUSH_MIN_METADATA: Int = 2

const val FILE_FLUSH_NO_SYNC: Int = 3

class FILE_FULL_DIR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var AllocationSize: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var EaSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(68L)
}

class FILE_ID_128(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val Identifier: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class FILE_ID_BOTH_DIR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var AllocationSize: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var EaSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ShortNameLength: Byte
        get() = memberAt<ByteVar>(68L).value
        set(value) {
            memberAt<ByteVar>(68L).value = value
        }
    val ShortName: CPointer<UShortVar> get() = arrayMemberAt(70L)
    var FileId: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(104L)
}

class FILE_ID_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var FileId: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        val ObjectId: GUID get() = memberAt(0L)
        val ExtendedFileId: FILE_ID_128 get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class FILE_ID_EXTD_DIR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FileIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var AllocationSize: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var EaSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ReparsePointTag: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val FileId: FILE_ID_128 get() = memberAt(72L)
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(88L)
}

class FILE_ID_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var VolumeSerialNumber: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val FileId: FILE_ID_128 get() = memberAt(8L)
}

typealias FILE_ID_TYPE = Int

const val FileIdType: Int = 0

const val ObjectIdType: Int = 1

const val ExtendedFileIdType: Int = 2

const val MaximumFileIdType: Int = 3

class FILE_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var fi2_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class FILE_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var fi3_id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fi3_permissions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fi3_num_locks: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fi3_pathname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fi3_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias FILE_INFO_BY_HANDLE_CLASS = Int

const val FileBasicInfo: Int = 0

const val FileStandardInfo: Int = 1

const val FileNameInfo: Int = 2

const val FileRenameInfo: Int = 3

const val FileDispositionInfo: Int = 4

const val FileAllocationInfo: Int = 5

const val FileEndOfFileInfo: Int = 6

const val FileStreamInfo: Int = 7

const val FileCompressionInfo: Int = 8

const val FileAttributeTagInfo: Int = 9

const val FileIdBothDirectoryInfo: Int = 10

const val FileIdBothDirectoryRestartInfo: Int = 11

const val FileIoPriorityHintInfo: Int = 12

const val FileRemoteProtocolInfo: Int = 13

const val FileFullDirectoryInfo: Int = 14

const val FileFullDirectoryRestartInfo: Int = 15

const val FileStorageInfo: Int = 16

const val FileAlignmentInfo: Int = 17

const val FileIdInfo: Int = 18

const val FileIdExtdDirectoryInfo: Int = 19

const val FileIdExtdDirectoryRestartInfo: Int = 20

const val FileDispositionInfoEx: Int = 21

const val FileRenameInfoEx: Int = 22

const val FileCaseSensitiveInfo: Int = 23

const val FileNormalizedNameInfo: Int = 24

const val MaximumFileInfoByHandleClass: Int = 25

typealias FILE_INFO_BY_NAME_CLASS = Int

const val FileStatByNameInfo: Int = 0

const val FileStatLxByNameInfo: Int = 1

const val FileCaseSensitiveByNameInfo: Int = 2

const val FileStatBasicByNameInfo: Int = 3

const val MaximumFileInfoByNameClass: Int = 4

typealias FILE_INFO_FLAGS_PERMISSIONS = UInt

const val PERM_FILE_READ: UInt = 0x1u

const val PERM_FILE_WRITE: UInt = 0x2u

const val PERM_FILE_CREATE: UInt = 0x4u

class FILE_IO_PRIORITY_HINT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var PriorityHint: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class FILE_NAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FileNameLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

typealias FILE_NOTIFY_CHANGE = UInt

const val FILE_NOTIFY_CHANGE_FILE_NAME: UInt = 0x1u

const val FILE_NOTIFY_CHANGE_DIR_NAME: UInt = 0x2u

const val FILE_NOTIFY_CHANGE_ATTRIBUTES: UInt = 0x4u

const val FILE_NOTIFY_CHANGE_SIZE: UInt = 0x8u

const val FILE_NOTIFY_CHANGE_LAST_WRITE: UInt = 0x10u

const val FILE_NOTIFY_CHANGE_LAST_ACCESS: UInt = 0x20u

const val FILE_NOTIFY_CHANGE_CREATION: UInt = 0x40u

const val FILE_NOTIFY_CHANGE_SECURITY: UInt = 0x100u

class FILE_NOTIFY_EXTENDED_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ReparsePointTag: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var EaSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Action: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastModificationTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastChangeTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var AllocatedLength: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var FileSize: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(60L)
    var FileId: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var ParentFileId: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(84L)
}

class FILE_NOTIFY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Action: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class FILE_REMOTE_PROTOCOL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(116, 4)

    class _GenericReserved_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 4)

        val Reserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    class _ProtocolSpecific_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(64, 4)

        class _Smb2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            class _Server_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var Capabilities: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
            }

            class _Share_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 4)

                var Capabilities: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var ShareFlags: UInt
                    get() = memberAt<UIntVar>(4L).value
                    set(value) {
                        memberAt<UIntVar>(4L).value = value
                    }
            }

            val Server: _Server_e__Struct get() = memberAt(0L)
            val Share: _Share_e__Struct get() = memberAt(4L)
        }

        val Smb2: _Smb2_e__Struct get() = memberAt(0L)
        val Reserved: CPointer<UIntVar> get() = arrayMemberAt(0L)
    }

    var StructureVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var StructureSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Protocol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ProtocolMajorVersion: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var ProtocolMinorVersion: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var ProtocolRevision: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val GenericReserved: _GenericReserved_e__Struct get() = memberAt(20L)
    val ProtocolSpecific: _ProtocolSpecific_e__Union get() = memberAt(52L)
}

class FILE_RENAME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ReplaceIfExists: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var RootDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val FileName: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class FILE_SEGMENT_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Alignment: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias FILE_SHARE_MODE = UInt

const val FILE_SHARE_NONE: UInt = 0x0u

const val FILE_SHARE_DELETE: UInt = 0x4u

const val FILE_SHARE_READ: UInt = 0x1u

const val FILE_SHARE_WRITE: UInt = 0x2u

class FILE_STANDARD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var AllocationSize: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var NumberOfLinks: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DeletePending: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var Directory: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
}

class FILE_STAT_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var FileId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var AllocationSize: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var EndOfFile: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ReparseTag: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var NumberOfLinks: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var DeviceType: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var DeviceCharacteristics: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var VolumeSerialNumber: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    val FileId128: FILE_ID_128 get() = memberAt(88L)
}

class FILE_STORAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var LogicalBytesPerSector: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PhysicalBytesPerSectorForAtomicity: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PhysicalBytesPerSectorForPerformance: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FileSystemEffectivePhysicalBytesPerSectorForAtomicity: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ByteOffsetForSectorAlignment: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ByteOffsetForPartitionAlignment: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class FILE_STREAM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StreamNameLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StreamSize: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var StreamAllocationSize: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val StreamName: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

typealias FILE_TYPE = UInt

const val FILE_TYPE_UNKNOWN: UInt = 0x0u

const val FILE_TYPE_DISK: UInt = 0x1u

const val FILE_TYPE_CHAR: UInt = 0x2u

const val FILE_TYPE_PIPE: UInt = 0x3u

const val FILE_TYPE_REMOTE: UInt = 0x8000u

typealias FILE_WRITE_FLAGS = Int

const val FILE_WRITE_FLAGS_NONE: Int = 0

const val FILE_WRITE_FLAGS_WRITE_THROUGH: Int = 1

typealias FINDEX_INFO_LEVELS = Int

const val FindExInfoStandard: Int = 0

const val FindExInfoBasic: Int = 1

const val FindExInfoMaxInfoLevel: Int = 2

typealias FINDEX_SEARCH_OPS = Int

const val FindExSearchNameMatch: Int = 0

const val FindExSearchLimitToDirectories: Int = 1

const val FindExSearchLimitToDevices: Int = 2

const val FindExSearchMaxSearchOp: Int = 3

typealias FIND_FIRST_EX_FLAGS = UInt

const val FIND_FIRST_EX_CASE_SENSITIVE: UInt = 0x1u

const val FIND_FIRST_EX_LARGE_FETCH: UInt = 0x2u

const val FIND_FIRST_EX_ON_DISK_ENTRIES_ONLY: UInt = 0x4u

class FIO_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var m_dwTempHack: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_dwSignature: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_hFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var m_dwLinesOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var m_dwHeaderLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias GETFINALPATHNAMEBYHANDLE_FLAGS = UInt

const val VOLUME_NAME_DOS: UInt = 0x0u

const val VOLUME_NAME_GUID: UInt = 0x1u

const val VOLUME_NAME_NT: UInt = 0x2u

const val VOLUME_NAME_NONE: UInt = 0x4u

const val FILE_NAME_NORMALIZED: UInt = 0x0u

const val FILE_NAME_OPENED: UInt = 0x8u

typealias GET_FILEEX_INFO_LEVELS = Int

const val GetFileExInfoStandard: Int = 0

const val GetFileExMaxInfoLevel: Int = 1

typealias GET_FILE_VERSION_INFO_FLAGS = UInt

const val FILE_VER_GET_LOCALISED: UInt = 0x1u

const val FILE_VER_GET_NEUTRAL: UInt = 0x2u

const val FILE_VER_GET_PREFETCHED: UInt = 0x4u

typealias GET_TAPE_DRIVE_PARAMETERS_OPERATION = UInt

const val GET_TAPE_DRIVE_INFORMATION: UInt = 0x1u

const val GET_TAPE_MEDIA_INFORMATION: UInt = 0x0u

typealias HIORING = COpaquePointer?

private fun abiIDiskQuotaControl_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIDiskQuotaControl_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiskQuotaControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDiskQuotaControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDiskQuotaControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaControl_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDiskQuotaControl_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaControl_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDiskQuotaControl_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDiskQuotaControl_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDiskQuotaControl_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDiskQuotaControl_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDiskQuotaControl_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiskQuotaControl_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaControl_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDiskQuotaControl(ptr: COpaquePointer) : windows.win32.system.com.IConnectionPointContainer(ptr) {
    fun Initialize(pszPath: CPointer<*>?, bReadWrite: Int): Int = checkHresult(abiIDiskQuotaControl_5(ptr, pszPath, bReadWrite))
    fun Initialize(pszPath: CValuesRef<*>?, bReadWrite: Int): Int = memScoped { Initialize(pszPath?.getPointer(this), bReadWrite) }
    fun SetQuotaState(dwState: UInt): Int = checkHresult(abiIDiskQuotaControl_6(ptr, dwState))
    fun GetQuotaState(pdwState: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_7(ptr, pdwState))
    fun GetQuotaState(pdwState: CValuesRef<*>?): Int = memScoped { GetQuotaState(pdwState?.getPointer(this)) }
    fun SetQuotaLogFlags(dwFlags: UInt): Int = checkHresult(abiIDiskQuotaControl_8(ptr, dwFlags))
    fun GetQuotaLogFlags(pdwFlags: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_9(ptr, pdwFlags))
    fun GetQuotaLogFlags(pdwFlags: CValuesRef<*>?): Int = memScoped { GetQuotaLogFlags(pdwFlags?.getPointer(this)) }
    fun SetDefaultQuotaThreshold(llThreshold: Long): Int = checkHresult(abiIDiskQuotaControl_10(ptr, llThreshold))
    fun GetDefaultQuotaThreshold(pllThreshold: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_11(ptr, pllThreshold))
    fun GetDefaultQuotaThreshold(pllThreshold: CValuesRef<*>?): Int = memScoped { GetDefaultQuotaThreshold(pllThreshold?.getPointer(this)) }
    fun GetDefaultQuotaThresholdText(pszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIDiskQuotaControl_12(ptr, pszText, cchText))
    fun GetDefaultQuotaThresholdText(pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetDefaultQuotaThresholdText(pszText?.getPointer(this), cchText) }
    fun SetDefaultQuotaLimit(llLimit: Long): Int = checkHresult(abiIDiskQuotaControl_13(ptr, llLimit))
    fun GetDefaultQuotaLimit(pllLimit: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_14(ptr, pllLimit))
    fun GetDefaultQuotaLimit(pllLimit: CValuesRef<*>?): Int = memScoped { GetDefaultQuotaLimit(pllLimit?.getPointer(this)) }
    fun GetDefaultQuotaLimitText(pszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIDiskQuotaControl_15(ptr, pszText, cchText))
    fun GetDefaultQuotaLimitText(pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetDefaultQuotaLimitText(pszText?.getPointer(this), cchText) }
    fun AddUserSid(pUserSid: CPointer<*>?, fNameResolution: UInt, ppUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_16(ptr, pUserSid, fNameResolution, ppUser))
    fun AddUserSid(pUserSid: CValuesRef<*>?, fNameResolution: UInt, ppUser: CValuesRef<*>?): Int = memScoped { AddUserSid(pUserSid?.getPointer(this), fNameResolution, ppUser?.getPointer(this)) }
    fun AddUserName(pszLogonName: CPointer<*>?, fNameResolution: UInt, ppUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_17(ptr, pszLogonName, fNameResolution, ppUser))
    fun AddUserName(pszLogonName: CValuesRef<*>?, fNameResolution: UInt, ppUser: CValuesRef<*>?): Int = memScoped { AddUserName(pszLogonName?.getPointer(this), fNameResolution, ppUser?.getPointer(this)) }
    fun DeleteUser(pUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_18(ptr, pUser))
    fun DeleteUser(pUser: CValuesRef<*>?): Int = memScoped { DeleteUser(pUser?.getPointer(this)) }
    fun FindUserSid(pUserSid: CPointer<*>?, fNameResolution: UInt, ppUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_19(ptr, pUserSid, fNameResolution, ppUser))
    fun FindUserSid(pUserSid: CValuesRef<*>?, fNameResolution: UInt, ppUser: CValuesRef<*>?): Int = memScoped { FindUserSid(pUserSid?.getPointer(this), fNameResolution, ppUser?.getPointer(this)) }
    fun FindUserName(pszLogonName: CPointer<*>?, ppUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_20(ptr, pszLogonName, ppUser))
    fun FindUserName(pszLogonName: CValuesRef<*>?, ppUser: CValuesRef<*>?): Int = memScoped { FindUserName(pszLogonName?.getPointer(this), ppUser?.getPointer(this)) }
    fun CreateEnumUsers(rgpUserSids: CPointer<*>?, cpSids: UInt, fNameResolution: UInt, ppEnum: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_21(ptr, rgpUserSids, cpSids, fNameResolution, ppEnum))
    fun CreateEnumUsers(rgpUserSids: CValuesRef<*>?, cpSids: UInt, fNameResolution: UInt, ppEnum: CValuesRef<*>?): Int = memScoped { CreateEnumUsers(rgpUserSids?.getPointer(this), cpSids, fNameResolution, ppEnum?.getPointer(this)) }
    fun CreateUserBatch(ppBatch: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_22(ptr, ppBatch))
    fun CreateUserBatch(ppBatch: CValuesRef<*>?): Int = memScoped { CreateUserBatch(ppBatch?.getPointer(this)) }
    fun InvalidateSidNameCache(): Int = checkHresult(abiIDiskQuotaControl_23(ptr))
    fun GiveUserNameResolutionPriority(pUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaControl_24(ptr, pUser))
    fun GiveUserNameResolutionPriority(pUser: CValuesRef<*>?): Int = memScoped { GiveUserNameResolutionPriority(pUser?.getPointer(this)) }
    fun ShutdownNameResolution(): Int = checkHresult(abiIDiskQuotaControl_25(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b572u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)
    }
}

interface IDiskQuotaControlImpl : windows.win32.system.com.IConnectionPointContainerImpl {
    fun Initialize(pszPath: COpaquePointer?, bReadWrite: Int): Int
    fun SetQuotaState(dwState: UInt): Int
    fun GetQuotaState(pdwState: COpaquePointer?): Int
    fun SetQuotaLogFlags(dwFlags: UInt): Int
    fun GetQuotaLogFlags(pdwFlags: COpaquePointer?): Int
    fun SetDefaultQuotaThreshold(llThreshold: Long): Int
    fun GetDefaultQuotaThreshold(pllThreshold: COpaquePointer?): Int
    fun GetDefaultQuotaThresholdText(pszText: COpaquePointer?, cchText: UInt): Int
    fun SetDefaultQuotaLimit(llLimit: Long): Int
    fun GetDefaultQuotaLimit(pllLimit: COpaquePointer?): Int
    fun GetDefaultQuotaLimitText(pszText: COpaquePointer?, cchText: UInt): Int
    fun AddUserSid(pUserSid: COpaquePointer?, fNameResolution: UInt, ppUser: COpaquePointer?): Int
    fun AddUserName(pszLogonName: COpaquePointer?, fNameResolution: UInt, ppUser: COpaquePointer?): Int
    fun DeleteUser(pUser: COpaquePointer?): Int
    fun FindUserSid(pUserSid: COpaquePointer?, fNameResolution: UInt, ppUser: COpaquePointer?): Int
    fun FindUserName(pszLogonName: COpaquePointer?, ppUser: COpaquePointer?): Int
    fun CreateEnumUsers(rgpUserSids: COpaquePointer?, cpSids: UInt, fNameResolution: UInt, ppEnum: COpaquePointer?): Int
    fun CreateUserBatch(ppBatch: COpaquePointer?): Int
    fun InvalidateSidNameCache(): Int
    fun GiveUserNameResolutionPriority(pUser: COpaquePointer?): Int
    fun ShutdownNameResolution(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b572u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7988b572u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL), guidOf(0xb196b284u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).EnumConnectionPoints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).FindConnectionPoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDiskQuotaControlImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDiskQuotaControlImpl).SetQuotaState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).GetQuotaState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDiskQuotaControlImpl).SetQuotaLogFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).GetQuotaLogFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDiskQuotaControlImpl).SetDefaultQuotaThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).GetDefaultQuotaThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaControlImpl).GetDefaultQuotaThresholdText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDiskQuotaControlImpl).SetDefaultQuotaLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).GetDefaultQuotaLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaControlImpl).GetDefaultQuotaLimitText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).AddUserSid(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).AddUserName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).DeleteUser(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).FindUserSid(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).FindUserName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).CreateEnumUsers(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).CreateUserBatch(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).InvalidateSidNameCache() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).GiveUserNameResolutionPriority(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiskQuotaControlImpl).ShutdownNameResolution() } },
            ))
        }
    }
}

private fun abiIDiskQuotaEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiskQuotaEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUserNameChanged(pUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaEvents_3(ptr, pUser))
    fun OnUserNameChanged(pUser: CValuesRef<*>?): Int = memScoped { OnUserNameChanged(pUser?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b579u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)
    }
}

interface IDiskQuotaEventsImpl {
    fun OnUserNameChanged(pUser: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b579u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7988b579u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaEventsImpl).OnUserNameChanged(a0) } },
            ))
        }
    }
}

private fun abiIDiskQuotaUser_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUser_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIDiskQuotaUser_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUser_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaUser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUser_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaUser_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUser_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaUser_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDiskQuotaUser_14(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDiskQuotaUser_15(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDiskQuotaUser_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiskQuotaUser_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDiskQuotaUser(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetID(pulID: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUser_3(ptr, pulID))
    fun GetID(pulID: CValuesRef<*>?): Int = memScoped { GetID(pulID?.getPointer(this)) }
    fun GetName(pszAccountContainer: CPointer<*>?, cchAccountContainer: UInt, pszLogonName: CPointer<*>?, cchLogonName: UInt, pszDisplayName: CPointer<*>?, cchDisplayName: UInt): Int = checkHresult(abiIDiskQuotaUser_4(ptr, pszAccountContainer, cchAccountContainer, pszLogonName, cchLogonName, pszDisplayName, cchDisplayName))
    fun GetName(pszAccountContainer: CValuesRef<*>?, cchAccountContainer: UInt, pszLogonName: CValuesRef<*>?, cchLogonName: UInt, pszDisplayName: CValuesRef<*>?, cchDisplayName: UInt): Int = memScoped { GetName(pszAccountContainer?.getPointer(this), cchAccountContainer, pszLogonName?.getPointer(this), cchLogonName, pszDisplayName?.getPointer(this), cchDisplayName) }
    fun GetSidLength(pdwLength: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUser_5(ptr, pdwLength))
    fun GetSidLength(pdwLength: CValuesRef<*>?): Int = memScoped { GetSidLength(pdwLength?.getPointer(this)) }
    fun GetSid(pbSidBuffer: CPointer<*>?, cbSidBuffer: UInt): Int = checkHresult(abiIDiskQuotaUser_6(ptr, pbSidBuffer, cbSidBuffer))
    fun GetSid(pbSidBuffer: CValuesRef<*>?, cbSidBuffer: UInt): Int = memScoped { GetSid(pbSidBuffer?.getPointer(this), cbSidBuffer) }
    fun GetQuotaThreshold(pllThreshold: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUser_7(ptr, pllThreshold))
    fun GetQuotaThreshold(pllThreshold: CValuesRef<*>?): Int = memScoped { GetQuotaThreshold(pllThreshold?.getPointer(this)) }
    fun GetQuotaThresholdText(pszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIDiskQuotaUser_8(ptr, pszText, cchText))
    fun GetQuotaThresholdText(pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetQuotaThresholdText(pszText?.getPointer(this), cchText) }
    fun GetQuotaLimit(pllLimit: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUser_9(ptr, pllLimit))
    fun GetQuotaLimit(pllLimit: CValuesRef<*>?): Int = memScoped { GetQuotaLimit(pllLimit?.getPointer(this)) }
    fun GetQuotaLimitText(pszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIDiskQuotaUser_10(ptr, pszText, cchText))
    fun GetQuotaLimitText(pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetQuotaLimitText(pszText?.getPointer(this), cchText) }
    fun GetQuotaUsed(pllUsed: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUser_11(ptr, pllUsed))
    fun GetQuotaUsed(pllUsed: CValuesRef<*>?): Int = memScoped { GetQuotaUsed(pllUsed?.getPointer(this)) }
    fun GetQuotaUsedText(pszText: CPointer<*>?, cchText: UInt): Int = checkHresult(abiIDiskQuotaUser_12(ptr, pszText, cchText))
    fun GetQuotaUsedText(pszText: CValuesRef<*>?, cchText: UInt): Int = memScoped { GetQuotaUsedText(pszText?.getPointer(this), cchText) }
    fun GetQuotaInformation(pbQuotaInfo: CPointer<*>?, cbQuotaInfo: UInt): Int = checkHresult(abiIDiskQuotaUser_13(ptr, pbQuotaInfo, cbQuotaInfo))
    fun GetQuotaInformation(pbQuotaInfo: CValuesRef<*>?, cbQuotaInfo: UInt): Int = memScoped { GetQuotaInformation(pbQuotaInfo?.getPointer(this), cbQuotaInfo) }
    fun SetQuotaThreshold(llThreshold: Long, fWriteThrough: Int): Int = checkHresult(abiIDiskQuotaUser_14(ptr, llThreshold, fWriteThrough))
    fun SetQuotaLimit(llLimit: Long, fWriteThrough: Int): Int = checkHresult(abiIDiskQuotaUser_15(ptr, llLimit, fWriteThrough))
    fun Invalidate(): Int = checkHresult(abiIDiskQuotaUser_16(ptr))
    fun GetAccountStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUser_17(ptr, pdwStatus))
    fun GetAccountStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetAccountStatus(pdwStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b574u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)
    }
}

interface IDiskQuotaUserImpl {
    fun GetID(pulID: COpaquePointer?): Int
    fun GetName(pszAccountContainer: COpaquePointer?, cchAccountContainer: UInt, pszLogonName: COpaquePointer?, cchLogonName: UInt, pszDisplayName: COpaquePointer?, cchDisplayName: UInt): Int
    fun GetSidLength(pdwLength: COpaquePointer?): Int
    fun GetSid(pbSidBuffer: COpaquePointer?, cbSidBuffer: UInt): Int
    fun GetQuotaThreshold(pllThreshold: COpaquePointer?): Int
    fun GetQuotaThresholdText(pszText: COpaquePointer?, cchText: UInt): Int
    fun GetQuotaLimit(pllLimit: COpaquePointer?): Int
    fun GetQuotaLimitText(pszText: COpaquePointer?, cchText: UInt): Int
    fun GetQuotaUsed(pllUsed: COpaquePointer?): Int
    fun GetQuotaUsedText(pszText: COpaquePointer?, cchText: UInt): Int
    fun GetQuotaInformation(pbQuotaInfo: COpaquePointer?, cbQuotaInfo: UInt): Int
    fun SetQuotaThreshold(llThreshold: Long, fWriteThrough: Int): Int
    fun SetQuotaLimit(llLimit: Long, fWriteThrough: Int): Int
    fun Invalidate(): Int
    fun GetAccountStatus(pdwStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b574u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7988b574u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IDiskQuotaUserImpl).GetName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).GetSidLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaUserImpl).GetSid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaThreshold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaThresholdText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaLimitText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaUsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaUsedText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDiskQuotaUserImpl).GetQuotaInformation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IDiskQuotaUserImpl).SetQuotaThreshold(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IDiskQuotaUserImpl).SetQuotaLimit(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).Invalidate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserImpl).GetAccountStatus(a0) } },
            ))
        }
    }
}

private fun abiIDiskQuotaUserBatch_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUserBatch_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiskQuotaUserBatch_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDiskQuotaUserBatch_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDiskQuotaUserBatch(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(pUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUserBatch_3(ptr, pUser))
    fun Add(pUser: CValuesRef<*>?): Int = memScoped { Add(pUser?.getPointer(this)) }
    fun Remove(pUser: CPointer<*>?): Int = checkHresult(abiIDiskQuotaUserBatch_4(ptr, pUser))
    fun Remove(pUser: CValuesRef<*>?): Int = memScoped { Remove(pUser?.getPointer(this)) }
    fun RemoveAll(): Int = checkHresult(abiIDiskQuotaUserBatch_5(ptr))
    fun FlushToDisk(): Int = checkHresult(abiIDiskQuotaUserBatch_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b576u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)
    }
}

interface IDiskQuotaUserBatchImpl {
    fun Add(pUser: COpaquePointer?): Int
    fun Remove(pUser: COpaquePointer?): Int
    fun RemoveAll(): Int
    fun FlushToDisk(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b576u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7988b576u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserBatchImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserBatchImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserBatchImpl).RemoveAll() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDiskQuotaUserBatchImpl).FlushToDisk() } },
            ))
        }
    }
}

private fun abiIEnumDiskQuotaUsers_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumDiskQuotaUsers_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumDiskQuotaUsers_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumDiskQuotaUsers_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumDiskQuotaUsers(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cUsers: UInt, rgUsers: CPointer<*>?, pcUsersFetched: CPointer<*>?): Int = checkHresult(abiIEnumDiskQuotaUsers_3(ptr, cUsers, rgUsers, pcUsersFetched))
    fun Next(cUsers: UInt, rgUsers: CValuesRef<*>?, pcUsersFetched: CValuesRef<*>?): Int = memScoped { Next(cUsers, rgUsers?.getPointer(this), pcUsersFetched?.getPointer(this)) }
    fun Skip(cUsers: UInt): Int = checkHresult(abiIEnumDiskQuotaUsers_4(ptr, cUsers))
    fun Reset(): Int = checkHresult(abiIEnumDiskQuotaUsers_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumDiskQuotaUsers_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b577u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)
    }
}

interface IEnumDiskQuotaUsersImpl {
    fun Next(cUsers: UInt, rgUsers: COpaquePointer?, pcUsersFetched: COpaquePointer?): Int
    fun Skip(cUsers: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7988b577u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7988b577u, 0xec89u, 0x11cfu, 0x9c0000aa00a14f56uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumDiskQuotaUsersImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumDiskQuotaUsersImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumDiskQuotaUsersImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumDiskQuotaUsersImpl).Clone(a0) } },
            ))
        }
    }
}

class IORING_BUFFER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Address: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class IORING_BUFFER_REF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class BufferUnion(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Address: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val IndexAndOffset: IORING_REGISTERED_BUFFER get() = memberAt(0L)
    }

    var Kind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Buffer: BufferUnion get() = memberAt(8L)
}

class IORING_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MaxVersion: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaxSubmissionQueueSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxCompletionQueueSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FeatureFlags: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class IORING_CQE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var UserData: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ResultCode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Information: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias IORING_CREATE_ADVISORY_FLAGS = Int

const val IORING_CREATE_ADVISORY_FLAGS_NONE: Int = 0

const val IORING_CREATE_SKIP_BUILDER_PARAM_CHECKS: Int = 1

class IORING_CREATE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Required: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Advisory: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias IORING_CREATE_REQUIRED_FLAGS = Int

const val IORING_CREATE_REQUIRED_FLAGS_NONE: Int = 0

typealias IORING_FEATURE_FLAGS = Int

const val IORING_FEATURE_FLAGS_NONE: Int = 0

const val IORING_FEATURE_UM_EMULATION: Int = 1

const val IORING_FEATURE_SET_COMPLETION_EVENT: Int = 2

class IORING_HANDLE_REF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class HandleUnion(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Handle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Index: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Kind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Handle: HandleUnion get() = memberAt(8L)
}

class IORING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var IoRingVersion: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Flags: IORING_CREATE_FLAGS get() = memberAt(4L)
    var SubmissionQueueSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CompletionQueueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias IORING_OP_CODE = Int

const val IORING_OP_NOP: Int = 0

const val IORING_OP_READ: Int = 1

const val IORING_OP_REGISTER_FILES: Int = 2

const val IORING_OP_REGISTER_BUFFERS: Int = 3

const val IORING_OP_CANCEL: Int = 4

const val IORING_OP_WRITE: Int = 5

const val IORING_OP_FLUSH: Int = 6

const val IORING_OP_READ_SCATTER: Int = 7

const val IORING_OP_WRITE_GATHER: Int = 8

typealias IORING_REF_KIND = Int

const val IORING_REF_RAW: Int = 0

const val IORING_REF_REGISTERED: Int = 1

class IORING_REGISTERED_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var BufferIndex: UInt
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

typealias IORING_SQE_FLAGS = Int

const val IOSQE_FLAGS_NONE: Int = 0

const val IOSQE_FLAGS_DRAIN_PRECEDING_OPS: Int = 1

typealias IORING_VERSION = Int

const val IORING_VERSION_INVALID: Int = 0

const val IORING_VERSION_1: Int = 1

const val IORING_VERSION_2: Int = 2

const val IORING_VERSION_3: Int = 300

const val IORING_VERSION_4: Int = 400

class KCRM_MARSHAL_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var VersionMajor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VersionMinor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumProtocols: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Unused: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class KCRM_PROTOCOL_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val ProtocolId: GUID get() = memberAt(0L)
    var StaticInfoLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TransactionIdInfoLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Unused1: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Unused2: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class KCRM_TRANSACTION_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 4)

    val UOW: GUID get() = memberAt(0L)
    val TmIdentity: GUID get() = memberAt(16L)
    var IsolationLevel: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var IsolationFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Description: CPointer<UShortVar> get() = arrayMemberAt(44L)
}

typealias LOCK_FILE_FLAGS = UInt

const val LOCKFILE_EXCLUSIVE_LOCK: UInt = 0x2u

const val LOCKFILE_FAIL_IMMEDIATELY: UInt = 0x1u

class LOG_MANAGEMENT_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AdvanceTailCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var LogFullHandlerCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var LogUnpinnedCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias LPPROGRESS_ROUTINE_CALLBACK_REASON = UInt

const val CALLBACK_CHUNK_FINISHED: UInt = 0x0u

const val CALLBACK_STREAM_SWITCH: UInt = 0x1u

typealias LZOPENFILE_STYLE = UShort

const val OF_CANCEL: UShort = 2048u

const val OF_CREATE: UShort = 4096u

const val OF_DELETE: UShort = 512u

const val OF_EXIST: UShort = 16384u

const val OF_PARSE: UShort = 256u

const val OF_PROMPT: UShort = 8192u

const val OF_READ: UShort = 0u

const val OF_READWRITE: UShort = 2u

const val OF_REOPEN: UShort = 32768u

const val OF_SHARE_DENY_NONE: UShort = 64u

const val OF_SHARE_DENY_READ: UShort = 48u

const val OF_SHARE_DENY_WRITE: UShort = 32u

const val OF_SHARE_EXCLUSIVE: UShort = 16u

const val OF_WRITE: UShort = 1u

const val OF_SHARE_COMPAT: UShort = 0u

const val OF_VERIFY: UShort = 1024u

typealias MOVE_FILE_FLAGS = UInt

const val MOVEFILE_COPY_ALLOWED: UInt = 0x2u

const val MOVEFILE_CREATE_HARDLINK: UInt = 0x10u

const val MOVEFILE_DELAY_UNTIL_REBOOT: UInt = 0x4u

const val MOVEFILE_REPLACE_EXISTING: UInt = 0x1u

const val MOVEFILE_WRITE_THROUGH: UInt = 0x8u

const val MOVEFILE_FAIL_IF_NOT_TRACKABLE: UInt = 0x20u

class MediaLabelInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(900, 4)

    val LabelType: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var LabelIDSize: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val LabelID: CPointer<UByteVar> get() = arrayMemberAt(132L)
    val LabelAppDescr: CPointer<UShortVar> get() = arrayMemberAt(388L)
}

class NAME_CACHE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var m_dwSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NTMS_ALLOCATION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val AllocatedFrom: GUID get() = memberAt(16L)
}

class NTMS_ASYNC_IO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val OperationId: GUID get() = memberAt(0L)
    val EventId: GUID get() = memberAt(16L)
    var dwOperationType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwResult: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwAsyncState: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var hEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var bOnStateChange: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class NTMS_CHANGERINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ChangerType: GUID get() = memberAt(4L)
    val szSerialNumber: CPointer<ByteVar> get() = arrayMemberAt(20L)
    val szRevision: CPointer<ByteVar> get() = arrayMemberAt(52L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(84L)
    var ScsiPort: UShort
        get() = memberAt<UShortVar>(148L).value
        set(value) {
            memberAt<UShortVar>(148L).value = value
        }
    var ScsiBus: UShort
        get() = memberAt<UShortVar>(150L).value
        set(value) {
            memberAt<UShortVar>(150L).value = value
        }
    var ScsiTarget: UShort
        get() = memberAt<UShortVar>(152L).value
        set(value) {
            memberAt<UShortVar>(152L).value = value
        }
    var ScsiLun: UShort
        get() = memberAt<UShortVar>(154L).value
        set(value) {
            memberAt<UShortVar>(154L).value = value
        }
    val Library: GUID get() = memberAt(156L)
}

class NTMS_CHANGERINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(300, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ChangerType: GUID get() = memberAt(4L)
    val szSerialNumber: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val szRevision: CPointer<UShortVar> get() = arrayMemberAt(84L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(148L)
    var ScsiPort: UShort
        get() = memberAt<UShortVar>(276L).value
        set(value) {
            memberAt<UShortVar>(276L).value = value
        }
    var ScsiBus: UShort
        get() = memberAt<UShortVar>(278L).value
        set(value) {
            memberAt<UShortVar>(278L).value = value
        }
    var ScsiTarget: UShort
        get() = memberAt<UShortVar>(280L).value
        set(value) {
            memberAt<UShortVar>(280L).value = value
        }
    var ScsiLun: UShort
        get() = memberAt<UShortVar>(282L).value
        set(value) {
            memberAt<UShortVar>(282L).value = value
        }
    val Library: GUID get() = memberAt(284L)
}

class NTMS_CHANGERTYPEINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 4)

    val szVendor: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val szProduct: CPointer<ByteVar> get() = arrayMemberAt(128L)
    var DeviceType: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
}

class NTMS_CHANGERTYPEINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(516, 4)

    val szVendor: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szProduct: CPointer<UShortVar> get() = arrayMemberAt(256L)
    var DeviceType: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
}

class NTMS_COMPUTERINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwLibRequestPurgeTime: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOpRequestPurgeTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLibRequestFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwOpRequestFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwMediaPoolPolicy: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NTMS_DRIVEINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DriveType: GUID get() = memberAt(8L)
    val szDeviceName: CPointer<ByteVar> get() = arrayMemberAt(24L)
    val szSerialNumber: CPointer<ByteVar> get() = arrayMemberAt(88L)
    val szRevision: CPointer<ByteVar> get() = arrayMemberAt(120L)
    var ScsiPort: UShort
        get() = memberAt<UShortVar>(152L).value
        set(value) {
            memberAt<UShortVar>(152L).value = value
        }
    var ScsiBus: UShort
        get() = memberAt<UShortVar>(154L).value
        set(value) {
            memberAt<UShortVar>(154L).value = value
        }
    var ScsiTarget: UShort
        get() = memberAt<UShortVar>(156L).value
        set(value) {
            memberAt<UShortVar>(156L).value = value
        }
    var ScsiLun: UShort
        get() = memberAt<UShortVar>(158L).value
        set(value) {
            memberAt<UShortVar>(158L).value = value
        }
    var dwMountCount: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    val LastCleanedTs: platform.windows.SYSTEMTIME get() = memberAt(164L)
    val SavedPartitionId: GUID get() = memberAt(180L)
    val Library: GUID get() = memberAt(196L)
    val Reserved: GUID get() = memberAt(212L)
    var dwDeferDismountDelay: UInt
        get() = memberAt<UIntVar>(228L).value
        set(value) {
            memberAt<UIntVar>(228L).value = value
        }
}

class NTMS_DRIVEINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(360, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DriveType: GUID get() = memberAt(8L)
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(24L)
    val szSerialNumber: CPointer<UShortVar> get() = arrayMemberAt(152L)
    val szRevision: CPointer<UShortVar> get() = arrayMemberAt(216L)
    var ScsiPort: UShort
        get() = memberAt<UShortVar>(280L).value
        set(value) {
            memberAt<UShortVar>(280L).value = value
        }
    var ScsiBus: UShort
        get() = memberAt<UShortVar>(282L).value
        set(value) {
            memberAt<UShortVar>(282L).value = value
        }
    var ScsiTarget: UShort
        get() = memberAt<UShortVar>(284L).value
        set(value) {
            memberAt<UShortVar>(284L).value = value
        }
    var ScsiLun: UShort
        get() = memberAt<UShortVar>(286L).value
        set(value) {
            memberAt<UShortVar>(286L).value = value
        }
    var dwMountCount: UInt
        get() = memberAt<UIntVar>(288L).value
        set(value) {
            memberAt<UIntVar>(288L).value = value
        }
    val LastCleanedTs: platform.windows.SYSTEMTIME get() = memberAt(292L)
    val SavedPartitionId: GUID get() = memberAt(308L)
    val Library: GUID get() = memberAt(324L)
    val Reserved: GUID get() = memberAt(340L)
    var dwDeferDismountDelay: UInt
        get() = memberAt<UIntVar>(356L).value
        set(value) {
            memberAt<UIntVar>(356L).value = value
        }
}

class NTMS_DRIVETYPEINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    val szVendor: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val szProduct: CPointer<ByteVar> get() = arrayMemberAt(128L)
    var NumberOfHeads: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var DeviceType: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
}

class NTMS_DRIVETYPEINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 4)

    val szVendor: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szProduct: CPointer<UShortVar> get() = arrayMemberAt(256L)
    var NumberOfHeads: UInt
        get() = memberAt<UIntVar>(512L).value
        set(value) {
            memberAt<UIntVar>(512L).value = value
        }
    var DeviceType: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
}

class NTMS_FILESYSTEM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(644, 4)

    val FileSystemType: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val VolumeName: CPointer<UShortVar> get() = arrayMemberAt(128L)
    var SerialNumber: UInt
        get() = memberAt<UIntVar>(640L).value
        set(value) {
            memberAt<UIntVar>(640L).value = value
        }
}

class NTMS_I1_LIBRARYINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 4)

    var LibraryType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val CleanerSlot: GUID get() = memberAt(4L)
    val CleanerSlotDefault: GUID get() = memberAt(20L)
    var LibrarySupportsDriveCleaning: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var BarCodeReaderInstalled: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var InventoryMethod: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCleanerUsesRemaining: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var FirstDriveNumber: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwNumberOfDrives: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var FirstSlotNumber: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwNumberOfSlots: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var FirstDoorNumber: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwNumberOfDoors: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var FirstPortNumber: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwNumberOfPorts: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var FirstChangerNumber: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwNumberOfChangers: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwNumberOfMedia: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var dwNumberOfMediaTypes: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var dwNumberOfLibRequests: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val Reserved: GUID get() = memberAt(104L)
}

class NTMS_I1_LIBREQUESTINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(316, 4)

    var OperationCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationOption: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PartitionId: GUID get() = memberAt(12L)
    val DriveId: GUID get() = memberAt(28L)
    val PhysMediaId: GUID get() = memberAt(44L)
    val Library: GUID get() = memberAt(60L)
    val SlotId: GUID get() = memberAt(76L)
    val TimeQueued: platform.windows.SYSTEMTIME get() = memberAt(92L)
    val TimeCompleted: platform.windows.SYSTEMTIME get() = memberAt(108L)
    val szApplication: CPointer<ByteVar> get() = arrayMemberAt(124L)
    val szUser: CPointer<ByteVar> get() = arrayMemberAt(188L)
    val szComputer: CPointer<ByteVar> get() = arrayMemberAt(252L)
}

class NTMS_I1_LIBREQUESTINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(508, 4)

    var OperationCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationOption: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PartitionId: GUID get() = memberAt(12L)
    val DriveId: GUID get() = memberAt(28L)
    val PhysMediaId: GUID get() = memberAt(44L)
    val Library: GUID get() = memberAt(60L)
    val SlotId: GUID get() = memberAt(76L)
    val TimeQueued: platform.windows.SYSTEMTIME get() = memberAt(92L)
    val TimeCompleted: platform.windows.SYSTEMTIME get() = memberAt(108L)
    val szApplication: CPointer<UShortVar> get() = arrayMemberAt(124L)
    val szUser: CPointer<UShortVar> get() = arrayMemberAt(252L)
    val szComputer: CPointer<UShortVar> get() = arrayMemberAt(380L)
}

class NTMS_I1_OBJECTINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(884, 4)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(628, 4)

        val Drive: NTMS_DRIVEINFORMATIONA get() = memberAt(0L)
        val DriveType: NTMS_DRIVETYPEINFORMATIONA get() = memberAt(0L)
        val Library: NTMS_I1_LIBRARYINFORMATION get() = memberAt(0L)
        val Changer: NTMS_CHANGERINFORMATIONA get() = memberAt(0L)
        val ChangerType: NTMS_CHANGERTYPEINFORMATIONA get() = memberAt(0L)
        val StorageSlot: NTMS_STORAGESLOTINFORMATION get() = memberAt(0L)
        val IEDoor: NTMS_IEDOORINFORMATION get() = memberAt(0L)
        val IEPort: NTMS_IEPORTINFORMATION get() = memberAt(0L)
        val PhysicalMedia: NTMS_I1_PMIDINFORMATIONA get() = memberAt(0L)
        val LogicalMedia: NTMS_LMIDINFORMATION get() = memberAt(0L)
        val Partition: NTMS_I1_PARTITIONINFORMATIONA get() = memberAt(0L)
        val MediaPool: NTMS_MEDIAPOOLINFORMATION get() = memberAt(0L)
        val MediaType: NTMS_MEDIATYPEINFORMATION get() = memberAt(0L)
        val LibRequest: NTMS_I1_LIBREQUESTINFORMATIONA get() = memberAt(0L)
        val OpRequest: NTMS_I1_OPREQUESTINFORMATIONA get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Created: platform.windows.SYSTEMTIME get() = memberAt(8L)
    val Modified: platform.windows.SYSTEMTIME get() = memberAt(24L)
    val ObjectGuid: GUID get() = memberAt(40L)
    var Enabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwOperationalState: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val szName: CPointer<ByteVar> get() = arrayMemberAt(64L)
    val szDescription: CPointer<ByteVar> get() = arrayMemberAt(128L)
    val Info: _Info_e__Union get() = memberAt(256L)
}

class NTMS_I1_OBJECTINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1396, 4)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(948, 4)

        val Drive: NTMS_DRIVEINFORMATIONW get() = memberAt(0L)
        val DriveType: NTMS_DRIVETYPEINFORMATIONW get() = memberAt(0L)
        val Library: NTMS_I1_LIBRARYINFORMATION get() = memberAt(0L)
        val Changer: NTMS_CHANGERINFORMATIONW get() = memberAt(0L)
        val ChangerType: NTMS_CHANGERTYPEINFORMATIONW get() = memberAt(0L)
        val StorageSlot: NTMS_STORAGESLOTINFORMATION get() = memberAt(0L)
        val IEDoor: NTMS_IEDOORINFORMATION get() = memberAt(0L)
        val IEPort: NTMS_IEPORTINFORMATION get() = memberAt(0L)
        val PhysicalMedia: NTMS_I1_PMIDINFORMATIONW get() = memberAt(0L)
        val LogicalMedia: NTMS_LMIDINFORMATION get() = memberAt(0L)
        val Partition: NTMS_I1_PARTITIONINFORMATIONW get() = memberAt(0L)
        val MediaPool: NTMS_MEDIAPOOLINFORMATION get() = memberAt(0L)
        val MediaType: NTMS_MEDIATYPEINFORMATION get() = memberAt(0L)
        val LibRequest: NTMS_I1_LIBREQUESTINFORMATIONW get() = memberAt(0L)
        val OpRequest: NTMS_I1_OPREQUESTINFORMATIONW get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Created: platform.windows.SYSTEMTIME get() = memberAt(8L)
    val Modified: platform.windows.SYSTEMTIME get() = memberAt(24L)
    val ObjectGuid: GUID get() = memberAt(40L)
    var Enabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwOperationalState: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val szName: CPointer<UShortVar> get() = arrayMemberAt(64L)
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(192L)
    val Info: _Info_e__Union get() = memberAt(448L)
}

class NTMS_I1_OPREQUESTINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(384, 4)

    var Request: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(4L)
    var State: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szMessage: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var Arg1Type: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    val Arg1: GUID get() = memberAt(156L)
    var Arg2Type: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    val Arg2: GUID get() = memberAt(176L)
    val szApplication: CPointer<ByteVar> get() = arrayMemberAt(192L)
    val szUser: CPointer<ByteVar> get() = arrayMemberAt(256L)
    val szComputer: CPointer<ByteVar> get() = arrayMemberAt(320L)
}

class NTMS_I1_OPREQUESTINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(704, 4)

    var Request: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(4L)
    var State: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szMessage: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var Arg1Type: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    val Arg1: GUID get() = memberAt(284L)
    var Arg2Type: UInt
        get() = memberAt<UIntVar>(300L).value
        set(value) {
            memberAt<UIntVar>(300L).value = value
        }
    val Arg2: GUID get() = memberAt(304L)
    val szApplication: CPointer<UShortVar> get() = arrayMemberAt(320L)
    val szUser: CPointer<UShortVar> get() = arrayMemberAt(448L)
    val szComputer: CPointer<UShortVar> get() = arrayMemberAt(576L)
}

class NTMS_I1_PARTITIONINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(628, 4)

    val PhysicalMedia: GUID get() = memberAt(0L)
    val LogicalMedia: GUID get() = memberAt(16L)
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Side: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var dwOmidLabelIdLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val OmidLabelId: CPointer<UByteVar> get() = arrayMemberAt(44L)
    val szOmidLabelType: CPointer<ByteVar> get() = arrayMemberAt(299L)
    val szOmidLabelInfo: CPointer<ByteVar> get() = arrayMemberAt(363L)
    var dwMountCount: UInt
        get() = memberAt<UIntVar>(620L).value
        set(value) {
            memberAt<UIntVar>(620L).value = value
        }
    var dwAllocateCount: UInt
        get() = memberAt<UIntVar>(624L).value
        set(value) {
            memberAt<UIntVar>(624L).value = value
        }
}

class NTMS_I1_PARTITIONINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(948, 4)

    val PhysicalMedia: GUID get() = memberAt(0L)
    val LogicalMedia: GUID get() = memberAt(16L)
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Side: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var dwOmidLabelIdLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val OmidLabelId: CPointer<UByteVar> get() = arrayMemberAt(44L)
    val szOmidLabelType: CPointer<UShortVar> get() = arrayMemberAt(300L)
    val szOmidLabelInfo: CPointer<UShortVar> get() = arrayMemberAt(428L)
    var dwMountCount: UInt
        get() = memberAt<UIntVar>(940L).value
        set(value) {
            memberAt<UIntVar>(940L).value = value
        }
    var dwAllocateCount: UInt
        get() = memberAt<UIntVar>(944L).value
        set(value) {
            memberAt<UIntVar>(944L).value = value
        }
}

class NTMS_I1_PMIDINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 4)

    val CurrentLibrary: GUID get() = memberAt(0L)
    val MediaPool: GUID get() = memberAt(16L)
    val Location: GUID get() = memberAt(32L)
    var LocationType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val MediaType: GUID get() = memberAt(52L)
    val HomeSlot: GUID get() = memberAt(68L)
    val szBarCode: CPointer<ByteVar> get() = arrayMemberAt(84L)
    var BarCodeState: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    val szSequenceNumber: CPointer<ByteVar> get() = arrayMemberAt(152L)
    var MediaState: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var dwNumberOfPartitions: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
}

class NTMS_I1_PMIDINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 4)

    val CurrentLibrary: GUID get() = memberAt(0L)
    val MediaPool: GUID get() = memberAt(16L)
    val Location: GUID get() = memberAt(32L)
    var LocationType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val MediaType: GUID get() = memberAt(52L)
    val HomeSlot: GUID get() = memberAt(68L)
    val szBarCode: CPointer<UShortVar> get() = arrayMemberAt(84L)
    var BarCodeState: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    val szSequenceNumber: CPointer<UShortVar> get() = arrayMemberAt(216L)
    var MediaState: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var dwNumberOfPartitions: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
}

class NTMS_IEDOORINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxOpenSecs: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val Library: GUID get() = memberAt(12L)
}

class NTMS_IEPORTINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Content: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxExtendSecs: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Library: GUID get() = memberAt(16L)
}

class NTMS_LIBRARYINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 4)

    var LibraryType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val CleanerSlot: GUID get() = memberAt(4L)
    val CleanerSlotDefault: GUID get() = memberAt(20L)
    var LibrarySupportsDriveCleaning: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var BarCodeReaderInstalled: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var InventoryMethod: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCleanerUsesRemaining: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var FirstDriveNumber: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwNumberOfDrives: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var FirstSlotNumber: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwNumberOfSlots: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var FirstDoorNumber: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwNumberOfDoors: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var FirstPortNumber: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwNumberOfPorts: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var FirstChangerNumber: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwNumberOfChangers: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwNumberOfMedia: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var dwNumberOfMediaTypes: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var dwNumberOfLibRequests: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val Reserved: GUID get() = memberAt(104L)
    var AutoRecovery: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
}

class NTMS_LIBREQUESTINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(340, 4)

    var OperationCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationOption: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PartitionId: GUID get() = memberAt(12L)
    val DriveId: GUID get() = memberAt(28L)
    val PhysMediaId: GUID get() = memberAt(44L)
    val Library: GUID get() = memberAt(60L)
    val SlotId: GUID get() = memberAt(76L)
    val TimeQueued: platform.windows.SYSTEMTIME get() = memberAt(92L)
    val TimeCompleted: platform.windows.SYSTEMTIME get() = memberAt(108L)
    val szApplication: CPointer<ByteVar> get() = arrayMemberAt(124L)
    val szUser: CPointer<ByteVar> get() = arrayMemberAt(188L)
    val szComputer: CPointer<ByteVar> get() = arrayMemberAt(252L)
    var dwErrorCode: UInt
        get() = memberAt<UIntVar>(316L).value
        set(value) {
            memberAt<UIntVar>(316L).value = value
        }
    val WorkItemId: GUID get() = memberAt(320L)
    var dwPriority: UInt
        get() = memberAt<UIntVar>(336L).value
        set(value) {
            memberAt<UIntVar>(336L).value = value
        }
}

class NTMS_LIBREQUESTINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var OperationCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OperationOption: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val PartitionId: GUID get() = memberAt(12L)
    val DriveId: GUID get() = memberAt(28L)
    val PhysMediaId: GUID get() = memberAt(44L)
    val Library: GUID get() = memberAt(60L)
    val SlotId: GUID get() = memberAt(76L)
    val TimeQueued: platform.windows.SYSTEMTIME get() = memberAt(92L)
    val TimeCompleted: platform.windows.SYSTEMTIME get() = memberAt(108L)
    val szApplication: CPointer<UShortVar> get() = arrayMemberAt(124L)
    val szUser: CPointer<UShortVar> get() = arrayMemberAt(252L)
    val szComputer: CPointer<UShortVar> get() = arrayMemberAt(380L)
    var dwErrorCode: UInt
        get() = memberAt<UIntVar>(508L).value
        set(value) {
            memberAt<UIntVar>(508L).value = value
        }
    val WorkItemId: GUID get() = memberAt(512L)
    var dwPriority: UInt
        get() = memberAt<UIntVar>(528L).value
        set(value) {
            memberAt<UIntVar>(528L).value = value
        }
}

class NTMS_LMIDINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val MediaPool: GUID get() = memberAt(0L)
    var dwNumberOfPartitions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NTMS_MEDIAPOOLINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var PoolType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val MediaType: GUID get() = memberAt(4L)
    val Parent: GUID get() = memberAt(20L)
    var AllocationPolicy: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DeallocationPolicy: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwMaxAllocates: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwNumberOfPhysicalMedia: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwNumberOfLogicalMedia: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwNumberOfMediaPools: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class NTMS_MEDIATYPEINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MediaType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfSides: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ReadWriteCharacteristics: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DeviceType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NTMS_MOUNT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NTMS_NOTIFICATIONINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwOperation: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ObjectId: GUID get() = memberAt(4L)
}

class NTMS_OBJECTINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(896, 8)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(640, 8)

        val Drive: NTMS_DRIVEINFORMATIONA get() = memberAt(0L)
        val DriveType: NTMS_DRIVETYPEINFORMATIONA get() = memberAt(0L)
        val Library: NTMS_LIBRARYINFORMATION get() = memberAt(0L)
        val Changer: NTMS_CHANGERINFORMATIONA get() = memberAt(0L)
        val ChangerType: NTMS_CHANGERTYPEINFORMATIONA get() = memberAt(0L)
        val StorageSlot: NTMS_STORAGESLOTINFORMATION get() = memberAt(0L)
        val IEDoor: NTMS_IEDOORINFORMATION get() = memberAt(0L)
        val IEPort: NTMS_IEPORTINFORMATION get() = memberAt(0L)
        val PhysicalMedia: NTMS_PMIDINFORMATIONA get() = memberAt(0L)
        val LogicalMedia: NTMS_LMIDINFORMATION get() = memberAt(0L)
        val Partition: NTMS_PARTITIONINFORMATIONA get() = memberAt(0L)
        val MediaPool: NTMS_MEDIAPOOLINFORMATION get() = memberAt(0L)
        val MediaType: NTMS_MEDIATYPEINFORMATION get() = memberAt(0L)
        val LibRequest: NTMS_LIBREQUESTINFORMATIONA get() = memberAt(0L)
        val OpRequest: NTMS_OPREQUESTINFORMATIONA get() = memberAt(0L)
        val Computer: NTMS_COMPUTERINFORMATION get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Created: platform.windows.SYSTEMTIME get() = memberAt(8L)
    val Modified: platform.windows.SYSTEMTIME get() = memberAt(24L)
    val ObjectGuid: GUID get() = memberAt(40L)
    var Enabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwOperationalState: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val szName: CPointer<ByteVar> get() = arrayMemberAt(64L)
    val szDescription: CPointer<ByteVar> get() = arrayMemberAt(128L)
    val Info: _Info_e__Union get() = memberAt(256L)
}

class NTMS_OBJECTINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1408, 8)

    class _Info_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(960, 8)

        val Drive: NTMS_DRIVEINFORMATIONW get() = memberAt(0L)
        val DriveType: NTMS_DRIVETYPEINFORMATIONW get() = memberAt(0L)
        val Library: NTMS_LIBRARYINFORMATION get() = memberAt(0L)
        val Changer: NTMS_CHANGERINFORMATIONW get() = memberAt(0L)
        val ChangerType: NTMS_CHANGERTYPEINFORMATIONW get() = memberAt(0L)
        val StorageSlot: NTMS_STORAGESLOTINFORMATION get() = memberAt(0L)
        val IEDoor: NTMS_IEDOORINFORMATION get() = memberAt(0L)
        val IEPort: NTMS_IEPORTINFORMATION get() = memberAt(0L)
        val PhysicalMedia: NTMS_PMIDINFORMATIONW get() = memberAt(0L)
        val LogicalMedia: NTMS_LMIDINFORMATION get() = memberAt(0L)
        val Partition: NTMS_PARTITIONINFORMATIONW get() = memberAt(0L)
        val MediaPool: NTMS_MEDIAPOOLINFORMATION get() = memberAt(0L)
        val MediaType: NTMS_MEDIATYPEINFORMATION get() = memberAt(0L)
        val LibRequest: NTMS_LIBREQUESTINFORMATIONW get() = memberAt(0L)
        val OpRequest: NTMS_OPREQUESTINFORMATIONW get() = memberAt(0L)
        val Computer: NTMS_COMPUTERINFORMATION get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Created: platform.windows.SYSTEMTIME get() = memberAt(8L)
    val Modified: platform.windows.SYSTEMTIME get() = memberAt(24L)
    val ObjectGuid: GUID get() = memberAt(40L)
    var Enabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwOperationalState: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val szName: CPointer<UShortVar> get() = arrayMemberAt(64L)
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(192L)
    val Info: _Info_e__Union get() = memberAt(448L)
}

typealias NTMS_OMID_TYPE = UInt

const val NTMS_OMID_TYPE_FILESYSTEM_INFO: UInt = 0x2u

const val NTMS_OMID_TYPE_RAW_LABEL: UInt = 0x1u

class NTMS_OPREQUESTINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 4)

    var Request: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(4L)
    var State: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szMessage: CPointer<ByteVar> get() = arrayMemberAt(24L)
    var Arg1Type: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    val Arg1: GUID get() = memberAt(284L)
    var Arg2Type: UInt
        get() = memberAt<UIntVar>(300L).value
        set(value) {
            memberAt<UIntVar>(300L).value = value
        }
    val Arg2: GUID get() = memberAt(304L)
    val szApplication: CPointer<ByteVar> get() = arrayMemberAt(320L)
    val szUser: CPointer<ByteVar> get() = arrayMemberAt(384L)
    val szComputer: CPointer<ByteVar> get() = arrayMemberAt(448L)
}

class NTMS_OPREQUESTINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(960, 4)

    var Request: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(4L)
    var State: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val szMessage: CPointer<UShortVar> get() = arrayMemberAt(24L)
    var Arg1Type: UInt
        get() = memberAt<UIntVar>(536L).value
        set(value) {
            memberAt<UIntVar>(536L).value = value
        }
    val Arg1: GUID get() = memberAt(540L)
    var Arg2Type: UInt
        get() = memberAt<UIntVar>(556L).value
        set(value) {
            memberAt<UIntVar>(556L).value = value
        }
    val Arg2: GUID get() = memberAt(560L)
    val szApplication: CPointer<UShortVar> get() = arrayMemberAt(576L)
    val szUser: CPointer<UShortVar> get() = arrayMemberAt(704L)
    val szComputer: CPointer<UShortVar> get() = arrayMemberAt(832L)
}

class NTMS_PARTITIONINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(640, 8)

    val PhysicalMedia: GUID get() = memberAt(0L)
    val LogicalMedia: GUID get() = memberAt(16L)
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Side: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var dwOmidLabelIdLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val OmidLabelId: CPointer<UByteVar> get() = arrayMemberAt(44L)
    val szOmidLabelType: CPointer<ByteVar> get() = arrayMemberAt(299L)
    val szOmidLabelInfo: CPointer<ByteVar> get() = arrayMemberAt(363L)
    var dwMountCount: UInt
        get() = memberAt<UIntVar>(620L).value
        set(value) {
            memberAt<UIntVar>(620L).value = value
        }
    var dwAllocateCount: UInt
        get() = memberAt<UIntVar>(624L).value
        set(value) {
            memberAt<UIntVar>(624L).value = value
        }
    var Capacity: Long
        get() = memberAt<LongVar>(632L).value
        set(value) {
            memberAt<LongVar>(632L).value = value
        }
}

class NTMS_PARTITIONINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(960, 8)

    val PhysicalMedia: GUID get() = memberAt(0L)
    val LogicalMedia: GUID get() = memberAt(16L)
    var State: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Side: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var dwOmidLabelIdLength: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val OmidLabelId: CPointer<UByteVar> get() = arrayMemberAt(44L)
    val szOmidLabelType: CPointer<UShortVar> get() = arrayMemberAt(300L)
    val szOmidLabelInfo: CPointer<UShortVar> get() = arrayMemberAt(428L)
    var dwMountCount: UInt
        get() = memberAt<UIntVar>(940L).value
        set(value) {
            memberAt<UIntVar>(940L).value = value
        }
    var dwAllocateCount: UInt
        get() = memberAt<UIntVar>(944L).value
        set(value) {
            memberAt<UIntVar>(944L).value = value
        }
    var Capacity: Long
        get() = memberAt<LongVar>(952L).value
        set(value) {
            memberAt<LongVar>(952L).value = value
        }
}

class NTMS_PMIDINFORMATIONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 4)

    val CurrentLibrary: GUID get() = memberAt(0L)
    val MediaPool: GUID get() = memberAt(16L)
    val Location: GUID get() = memberAt(32L)
    var LocationType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val MediaType: GUID get() = memberAt(52L)
    val HomeSlot: GUID get() = memberAt(68L)
    val szBarCode: CPointer<ByteVar> get() = arrayMemberAt(84L)
    var BarCodeState: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    val szSequenceNumber: CPointer<ByteVar> get() = arrayMemberAt(152L)
    var MediaState: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var dwNumberOfPartitions: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var dwMediaTypeCode: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwDensityCode: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    val MountedPartition: GUID get() = memberAt(200L)
}

class NTMS_PMIDINFORMATIONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 4)

    val CurrentLibrary: GUID get() = memberAt(0L)
    val MediaPool: GUID get() = memberAt(16L)
    val Location: GUID get() = memberAt(32L)
    var LocationType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val MediaType: GUID get() = memberAt(52L)
    val HomeSlot: GUID get() = memberAt(68L)
    val szBarCode: CPointer<UShortVar> get() = arrayMemberAt(84L)
    var BarCodeState: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    val szSequenceNumber: CPointer<UShortVar> get() = arrayMemberAt(216L)
    var MediaState: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var dwNumberOfPartitions: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var dwMediaTypeCode: UInt
        get() = memberAt<UIntVar>(288L).value
        set(value) {
            memberAt<UIntVar>(288L).value = value
        }
    var dwDensityCode: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
    val MountedPartition: GUID get() = memberAt(296L)
}

class NTMS_STORAGESLOTINFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var State: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Library: GUID get() = memberAt(8L)
}

typealias NtmsAccessMask = Int

const val NTMS_USE_ACCESS: Int = 1

const val NTMS_MODIFY_ACCESS: Int = 2

const val NTMS_CONTROL_ACCESS: Int = 4

typealias NtmsAllocateOptions = Int

const val NTMS_ALLOCATE_NEW: Int = 1

const val NTMS_ALLOCATE_NEXT: Int = 2

const val NTMS_ALLOCATE_ERROR_IF_UNAVAILABLE: Int = 4

typealias NtmsAllocationPolicy = Int

const val NTMS_ALLOCATE_FROMSCRATCH: Int = 1

typealias NtmsAsyncOperations = Int

const val NTMS_ASYNCOP_MOUNT: Int = 1

typealias NtmsAsyncStatus = Int

const val NTMS_ASYNCSTATE_QUEUED: Int = 0

const val NTMS_ASYNCSTATE_WAIT_RESOURCE: Int = 1

const val NTMS_ASYNCSTATE_WAIT_OPERATOR: Int = 2

const val NTMS_ASYNCSTATE_INPROCESS: Int = 3

const val NTMS_ASYNCSTATE_COMPLETE: Int = 4

typealias NtmsBarCodeState = Int

const val NTMS_BARCODESTATE_OK: Int = 1

const val NTMS_BARCODESTATE_UNREADABLE: Int = 2

typealias NtmsCreateNtmsMediaOptions = Int

const val NTMS_ERROR_ON_DUPLICATE: Int = 1

typealias NtmsCreateOptions = Int

const val NTMS_OPEN_EXISTING: Int = 1

const val NTMS_CREATE_NEW: Int = 2

const val NTMS_OPEN_ALWAYS: Int = 3

typealias NtmsDeallocationPolicy = Int

const val NTMS_DEALLOCATE_TOSCRATCH: Int = 1

typealias NtmsDismountOptions = Int

const val NTMS_DISMOUNT_DEFERRED: Int = 1

const val NTMS_DISMOUNT_IMMEDIATE: Int = 2

typealias NtmsDoorState = Int

const val NTMS_DOORSTATE_UNKNOWN: Int = 0

const val NTMS_DOORSTATE_CLOSED: Int = 1

const val NTMS_DOORSTATE_OPEN: Int = 2

typealias NtmsDriveState = Int

const val NTMS_DRIVESTATE_DISMOUNTED: Int = 0

const val NTMS_DRIVESTATE_MOUNTED: Int = 1

const val NTMS_DRIVESTATE_LOADED: Int = 2

const val NTMS_DRIVESTATE_UNLOADED: Int = 5

const val NTMS_DRIVESTATE_BEING_CLEANED: Int = 6

const val NTMS_DRIVESTATE_DISMOUNTABLE: Int = 7

typealias NtmsDriveType = Int

const val NTMS_UNKNOWN_DRIVE: Int = 0

typealias NtmsEjectOperation = Int

const val NTMS_EJECT_START: Int = 0

const val NTMS_EJECT_STOP: Int = 1

const val NTMS_EJECT_QUEUE: Int = 2

const val NTMS_EJECT_FORCE: Int = 3

const val NTMS_EJECT_IMMEDIATE: Int = 4

const val NTMS_EJECT_ASK_USER: Int = 5

typealias NtmsEnumerateOption = Int

const val NTMS_ENUM_DEFAULT: Int = 0

const val NTMS_ENUM_ROOTPOOL: Int = 1

typealias NtmsInjectOperation = Int

const val NTMS_INJECT_START: Int = 0

const val NTMS_INJECT_STOP: Int = 1

const val NTMS_INJECT_RETRACT: Int = 2

const val NTMS_INJECT_STARTMANY: Int = 3

typealias NtmsInventoryMethod = Int

const val NTMS_INVENTORY_NONE: Int = 0

const val NTMS_INVENTORY_FAST: Int = 1

const val NTMS_INVENTORY_OMID: Int = 2

const val NTMS_INVENTORY_DEFAULT: Int = 3

const val NTMS_INVENTORY_SLOT: Int = 4

const val NTMS_INVENTORY_STOP: Int = 5

const val NTMS_INVENTORY_MAX: Int = 6

typealias NtmsLibRequestFlags = Int

const val NTMS_LIBREQFLAGS_NOAUTOPURGE: Int = 1

const val NTMS_LIBREQFLAGS_NOFAILEDPURGE: Int = 2

typealias NtmsLibraryFlags = Int

const val NTMS_LIBRARYFLAG_FIXEDOFFLINE: Int = 1

const val NTMS_LIBRARYFLAG_CLEANERPRESENT: Int = 2

const val NTMS_LIBRARYFLAG_AUTODETECTCHANGE: Int = 4

const val NTMS_LIBRARYFLAG_IGNORECLEANERUSESREMAINING: Int = 8

const val NTMS_LIBRARYFLAG_RECOGNIZECLEANERBARCODE: Int = 16

typealias NtmsLibraryType = Int

const val NTMS_LIBRARYTYPE_UNKNOWN: Int = 0

const val NTMS_LIBRARYTYPE_OFFLINE: Int = 1

const val NTMS_LIBRARYTYPE_ONLINE: Int = 2

const val NTMS_LIBRARYTYPE_STANDALONE: Int = 3

typealias NtmsLmOperation = Int

const val NTMS_LM_REMOVE: Int = 0

const val NTMS_LM_DISABLECHANGER: Int = 1

const val NTMS_LM_DISABLELIBRARY: Int = 1

const val NTMS_LM_ENABLECHANGER: Int = 2

const val NTMS_LM_ENABLELIBRARY: Int = 2

const val NTMS_LM_DISABLEDRIVE: Int = 3

const val NTMS_LM_ENABLEDRIVE: Int = 4

const val NTMS_LM_DISABLEMEDIA: Int = 5

const val NTMS_LM_ENABLEMEDIA: Int = 6

const val NTMS_LM_UPDATEOMID: Int = 7

const val NTMS_LM_INVENTORY: Int = 8

const val NTMS_LM_DOORACCESS: Int = 9

const val NTMS_LM_EJECT: Int = 10

const val NTMS_LM_EJECTCLEANER: Int = 11

const val NTMS_LM_INJECT: Int = 12

const val NTMS_LM_INJECTCLEANER: Int = 13

const val NTMS_LM_PROCESSOMID: Int = 14

const val NTMS_LM_CLEANDRIVE: Int = 15

const val NTMS_LM_DISMOUNT: Int = 16

const val NTMS_LM_MOUNT: Int = 17

const val NTMS_LM_WRITESCRATCH: Int = 18

const val NTMS_LM_CLASSIFY: Int = 19

const val NTMS_LM_RESERVECLEANER: Int = 20

const val NTMS_LM_RELEASECLEANER: Int = 21

const val NTMS_LM_MAXWORKITEM: Int = 22

typealias NtmsLmState = Int

const val NTMS_LM_QUEUED: Int = 0

const val NTMS_LM_INPROCESS: Int = 1

const val NTMS_LM_PASSED: Int = 2

const val NTMS_LM_FAILED: Int = 3

const val NTMS_LM_INVALID: Int = 4

const val NTMS_LM_WAITING: Int = 5

const val NTMS_LM_DEFERRED: Int = 6

const val NTMS_LM_DEFFERED: Int = 6

const val NTMS_LM_CANCELLED: Int = 7

const val NTMS_LM_STOPPED: Int = 8

typealias NtmsMediaPoolPolicy = Int

const val NTMS_POOLPOLICY_PURGEOFFLINESCRATCH: Int = 1

const val NTMS_POOLPOLICY_KEEPOFFLINEIMPORT: Int = 2

typealias NtmsMediaState = Int

const val NTMS_MEDIASTATE_IDLE: Int = 0

const val NTMS_MEDIASTATE_INUSE: Int = 1

const val NTMS_MEDIASTATE_MOUNTED: Int = 2

const val NTMS_MEDIASTATE_LOADED: Int = 3

const val NTMS_MEDIASTATE_UNLOADED: Int = 4

const val NTMS_MEDIASTATE_OPERROR: Int = 5

const val NTMS_MEDIASTATE_OPREQ: Int = 6

typealias NtmsMountOptions = Int

const val NTMS_MOUNT_READ: Int = 1

const val NTMS_MOUNT_WRITE: Int = 2

const val NTMS_MOUNT_ERROR_NOT_AVAILABLE: Int = 4

const val NTMS_MOUNT_ERROR_IF_UNAVAILABLE: Int = 4

const val NTMS_MOUNT_ERROR_OFFLINE: Int = 8

const val NTMS_MOUNT_ERROR_IF_OFFLINE: Int = 8

const val NTMS_MOUNT_SPECIFIC_DRIVE: Int = 16

const val NTMS_MOUNT_NOWAIT: Int = 32

typealias NtmsMountPriority = Int

const val NTMS_PRIORITY_DEFAULT: Int = 0

const val NTMS_PRIORITY_HIGHEST: Int = 15

const val NTMS_PRIORITY_HIGH: Int = 7

const val NTMS_PRIORITY_NORMAL: Int = 0

const val NTMS_PRIORITY_LOW: Int = -7

const val NTMS_PRIORITY_LOWEST: Int = -15

typealias NtmsNotificationOperations = Int

const val NTMS_OBJ_UPDATE: Int = 1

const val NTMS_OBJ_INSERT: Int = 2

const val NTMS_OBJ_DELETE: Int = 3

const val NTMS_EVENT_SIGNAL: Int = 4

const val NTMS_EVENT_COMPLETE: Int = 5

typealias NtmsObjectsTypes = Int

const val NTMS_UNKNOWN: Int = 0

const val NTMS_OBJECT: Int = 1

const val NTMS_CHANGER: Int = 2

const val NTMS_CHANGER_TYPE: Int = 3

const val NTMS_COMPUTER: Int = 4

const val NTMS_DRIVE: Int = 5

const val NTMS_DRIVE_TYPE: Int = 6

const val NTMS_IEDOOR: Int = 7

const val NTMS_IEPORT: Int = 8

const val NTMS_LIBRARY: Int = 9

const val NTMS_LIBREQUEST: Int = 10

const val NTMS_LOGICAL_MEDIA: Int = 11

const val NTMS_MEDIA_POOL: Int = 12

const val NTMS_MEDIA_TYPE: Int = 13

const val NTMS_PARTITION: Int = 14

const val NTMS_PHYSICAL_MEDIA: Int = 15

const val NTMS_STORAGESLOT: Int = 16

const val NTMS_OPREQUEST: Int = 17

const val NTMS_UI_DESTINATION: Int = 18

const val NTMS_NUMBER_OF_OBJECT_TYPES: Int = 19

typealias NtmsOpRequestFlags = Int

const val NTMS_OPREQFLAGS_NOAUTOPURGE: Int = 1

const val NTMS_OPREQFLAGS_NOFAILEDPURGE: Int = 2

const val NTMS_OPREQFLAGS_NOALERTS: Int = 16

const val NTMS_OPREQFLAGS_NOTRAYICON: Int = 32

typealias NtmsOperationalState = Int

const val NTMS_READY: Int = 0

const val NTMS_INITIALIZING: Int = 10

const val NTMS_NEEDS_SERVICE: Int = 20

const val NTMS_NOT_PRESENT: Int = 21

typealias NtmsOpreqCommand = Int

const val NTMS_OPREQ_UNKNOWN: Int = 0

const val NTMS_OPREQ_NEWMEDIA: Int = 1

const val NTMS_OPREQ_CLEANER: Int = 2

const val NTMS_OPREQ_DEVICESERVICE: Int = 3

const val NTMS_OPREQ_MOVEMEDIA: Int = 4

const val NTMS_OPREQ_MESSAGE: Int = 5

typealias NtmsOpreqState = Int

const val NTMS_OPSTATE_UNKNOWN: Int = 0

const val NTMS_OPSTATE_SUBMITTED: Int = 1

const val NTMS_OPSTATE_ACTIVE: Int = 2

const val NTMS_OPSTATE_INPROGRESS: Int = 3

const val NTMS_OPSTATE_REFUSED: Int = 4

const val NTMS_OPSTATE_COMPLETE: Int = 5

typealias NtmsPartitionState = Int

const val NTMS_PARTSTATE_UNKNOWN: Int = 0

const val NTMS_PARTSTATE_UNPREPARED: Int = 1

const val NTMS_PARTSTATE_INCOMPATIBLE: Int = 2

const val NTMS_PARTSTATE_DECOMMISSIONED: Int = 3

const val NTMS_PARTSTATE_AVAILABLE: Int = 4

const val NTMS_PARTSTATE_ALLOCATED: Int = 5

const val NTMS_PARTSTATE_COMPLETE: Int = 6

const val NTMS_PARTSTATE_FOREIGN: Int = 7

const val NTMS_PARTSTATE_IMPORT: Int = 8

const val NTMS_PARTSTATE_RESERVED: Int = 9

typealias NtmsPoolType = Int

const val NTMS_POOLTYPE_UNKNOWN: Int = 0

const val NTMS_POOLTYPE_SCRATCH: Int = 1

const val NTMS_POOLTYPE_FOREIGN: Int = 2

const val NTMS_POOLTYPE_IMPORT: Int = 3

const val NTMS_POOLTYPE_APPLICATION: Int = 1000

typealias NtmsPortContent = Int

const val NTMS_PORTCONTENT_UNKNOWN: Int = 0

const val NTMS_PORTCONTENT_FULL: Int = 1

const val NTMS_PORTCONTENT_EMPTY: Int = 2

typealias NtmsPortPosition = Int

const val NTMS_PORTPOSITION_UNKNOWN: Int = 0

const val NTMS_PORTPOSITION_EXTENDED: Int = 1

const val NTMS_PORTPOSITION_RETRACTED: Int = 2

typealias NtmsReadWriteCharacteristics = Int

const val NTMS_MEDIARW_UNKNOWN: Int = 0

const val NTMS_MEDIARW_REWRITABLE: Int = 1

const val NTMS_MEDIARW_WRITEONCE: Int = 2

const val NTMS_MEDIARW_READONLY: Int = 3

typealias NtmsSessionOptions = Int

const val NTMS_SESSION_QUERYEXPEDITE: Int = 1

typealias NtmsSlotState = Int

const val NTMS_SLOTSTATE_UNKNOWN: Int = 0

const val NTMS_SLOTSTATE_FULL: Int = 1

const val NTMS_SLOTSTATE_EMPTY: Int = 2

const val NTMS_SLOTSTATE_NOTPRESENT: Int = 3

const val NTMS_SLOTSTATE_NEEDSINVENTORY: Int = 4

typealias NtmsUIOperations = Int

const val NTMS_UIDEST_ADD: Int = 1

const val NTMS_UIDEST_DELETE: Int = 2

const val NTMS_UIDEST_DELETEALL: Int = 3

const val NTMS_UIOPERATION_MAX: Int = 4

typealias NtmsUITypes = Int

const val NTMS_UITYPE_INVALID: Int = 0

const val NTMS_UITYPE_INFO: Int = 1

const val NTMS_UITYPE_REQ: Int = 2

const val NTMS_UITYPE_ERR: Int = 3

const val NTMS_UITYPE_MAX: Int = 4

class OFSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 2)

    var cBytes: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var fFixedDisk: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nErrCode: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val szPathName: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

typealias PREPARE_TAPE_OPERATION = UInt

const val TAPE_FORMAT: UInt = 0x5u

const val TAPE_LOAD: UInt = 0x0u

const val TAPE_LOCK: UInt = 0x3u

const val TAPE_TENSION: UInt = 0x2u

const val TAPE_UNLOAD: UInt = 0x1u

const val TAPE_UNLOCK: UInt = 0x4u

typealias PRIORITY_HINT = Int

const val IoPriorityHintVeryLow: Int = 0

const val IoPriorityHintLow: Int = 1

const val IoPriorityHintNormal: Int = 2

const val MaximumIoPriorityHintType: Int = 3

typealias READ_DIRECTORY_NOTIFY_INFORMATION_CLASS = Int

const val ReadDirectoryNotifyInformation: Int = 1

const val ReadDirectoryNotifyExtendedInformation: Int = 2

const val ReadDirectoryNotifyFullInformation: Int = 3

const val ReadDirectoryNotifyMaximumInformation: Int = 4

class REPARSE_GUID_DATA_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _GenericReparseBuffer_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        val DataBuffer: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var ReparseTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReparseDataLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val ReparseGuid: GUID get() = memberAt(8L)
    val GenericReparseBuffer: _GenericReparseBuffer_e__Struct get() = memberAt(24L)
}

typealias REPLACE_FILE_FLAGS = UInt

const val REPLACEFILE_WRITE_THROUGH: UInt = 0x1u

const val REPLACEFILE_IGNORE_MERGE_ERRORS: UInt = 0x2u

const val REPLACEFILE_IGNORE_ACL_ERRORS: UInt = 0x4u

class SERVER_ALIAS_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var srvai0_alias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var srvai0_target: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var srvai0_default: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var srvai0_reserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SESSION_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var sesi0_cname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SESSION_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var sesi1_cname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sesi1_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sesi1_num_opens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sesi1_time: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sesi1_idle_time: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sesi1_user_flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class SESSION_INFO_10(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var sesi10_cname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sesi10_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sesi10_time: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sesi10_idle_time: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class SESSION_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var sesi2_cname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sesi2_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sesi2_num_opens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sesi2_time: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sesi2_idle_time: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sesi2_user_flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sesi2_cltype_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SESSION_INFO_502(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var sesi502_cname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var sesi502_username: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var sesi502_num_opens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sesi502_time: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sesi502_idle_time: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sesi502_user_flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sesi502_cltype_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var sesi502_transport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias SESSION_INFO_USER_FLAGS = UInt

const val SESS_GUEST: UInt = 0x1u

const val SESS_NOENCRYPTION: UInt = 0x2u

typealias SET_FILE_POINTER_MOVE_METHOD = UInt

const val FILE_BEGIN: UInt = 0x0u

const val FILE_CURRENT: UInt = 0x1u

const val FILE_END: UInt = 0x2u

class SHARE_INFO_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var shi0_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SHARE_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var shi1_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var shi1_type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var shi1_remark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SHARE_INFO_1004(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var shi1004_remark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SHARE_INFO_1005(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var shi1005_flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SHARE_INFO_1006(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var shi1006_max_uses: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SHARE_INFO_1501(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var shi1501_reserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var shi1501_security_descriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SHARE_INFO_1503(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val shi1503_sharefilter: GUID get() = memberAt(0L)
}

class SHARE_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var shi2_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var shi2_type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var shi2_remark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var shi2_permissions: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var shi2_max_uses: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var shi2_current_uses: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var shi2_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var shi2_passwd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class SHARE_INFO_501(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var shi501_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var shi501_type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var shi501_remark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var shi501_flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SHARE_INFO_502(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var shi502_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var shi502_type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var shi502_remark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var shi502_permissions: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var shi502_max_uses: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var shi502_current_uses: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var shi502_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var shi502_passwd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var shi502_reserved: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var shi502_security_descriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class SHARE_INFO_503(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var shi503_netname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var shi503_type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var shi503_remark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var shi503_permissions: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var shi503_max_uses: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var shi503_current_uses: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var shi503_path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var shi503_passwd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var shi503_servername: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var shi503_reserved: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var shi503_security_descriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias SHARE_INFO_PERMISSIONS = UInt

const val ACCESS_READ: UInt = 0x1u

const val ACCESS_WRITE: UInt = 0x2u

const val ACCESS_CREATE: UInt = 0x4u

const val ACCESS_EXEC: UInt = 0x8u

const val ACCESS_DELETE: UInt = 0x10u

const val ACCESS_ATRIB: UInt = 0x20u

const val ACCESS_PERM: UInt = 0x40u

const val ACCESS_ALL: UInt = 0x8000u

typealias SHARE_TYPE = UInt

const val STYPE_DISKTREE: UInt = 0x0u

const val STYPE_PRINTQ: UInt = 0x1u

const val STYPE_DEVICE: UInt = 0x2u

const val STYPE_IPC: UInt = 0x3u

const val STYPE_SPECIAL: UInt = 0x80000000u

const val STYPE_TEMPORARY: UInt = 0x40000000u

const val STYPE_MASK: UInt = 0xffu

class STAT_SERVER_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var sts0_start: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var sts0_fopens: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sts0_devopens: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var sts0_jobsqueued: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var sts0_sopens: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var sts0_stimedout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var sts0_serrorout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var sts0_pwerrors: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var sts0_permerrors: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var sts0_syserrors: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var sts0_bytessent_low: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var sts0_bytessent_high: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var sts0_bytesrcvd_low: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var sts0_bytesrcvd_high: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var sts0_avresponse: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var sts0_reqbufneed: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var sts0_bigbufneed: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class STAT_WORKSTATION_0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    var StatisticsStartTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var BytesReceived: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SmbsReceived: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var PagingReadBytesRequested: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var NonPagingReadBytesRequested: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var CacheReadBytesRequested: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var NetworkReadBytesRequested: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var BytesTransmitted: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var SmbsTransmitted: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var PagingWriteBytesRequested: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var NonPagingWriteBytesRequested: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var CacheWriteBytesRequested: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var NetworkWriteBytesRequested: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var InitiallyFailedOperations: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var FailedCompletionOperations: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ReadOperations: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var RandomReadOperations: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var ReadSmbs: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var LargeReadSmbs: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var SmallReadSmbs: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var WriteOperations: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var RandomWriteOperations: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var WriteSmbs: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var LargeWriteSmbs: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var SmallWriteSmbs: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var RawReadsDenied: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var RawWritesDenied: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var NetworkErrors: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var Sessions: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var FailedSessions: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var Reconnects: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var CoreConnects: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var Lanman20Connects: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var Lanman21Connects: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var LanmanNtConnects: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var ServerDisconnects: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var HungSessions: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var UseCount: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var FailedUseCount: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var CurrentCommands: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
}

typealias STORAGE_BUS_TYPE = Int

const val BusTypeUnknown: Int = 0

const val BusTypeScsi: Int = 1

const val BusTypeAtapi: Int = 2

const val BusTypeAta: Int = 3

const val BusType1394: Int = 4

const val BusTypeSsa: Int = 5

const val BusTypeFibre: Int = 6

const val BusTypeUsb: Int = 7

const val BusTypeRAID: Int = 8

const val BusTypeiScsi: Int = 9

const val BusTypeSas: Int = 10

const val BusTypeSata: Int = 11

const val BusTypeSd: Int = 12

const val BusTypeMmc: Int = 13

const val BusTypeVirtual: Int = 14

const val BusTypeFileBackedVirtual: Int = 15

const val BusTypeSpaces: Int = 16

const val BusTypeNvme: Int = 17

const val BusTypeSCM: Int = 18

const val BusTypeUfs: Int = 19

const val BusTypeNvmeof: Int = 20

const val BusTypeMax: Int = 21

const val BusTypeMaxReserved: Int = 127

typealias STREAM_INFO_LEVELS = Int

const val FindStreamInfoStandard: Int = 0

const val FindStreamInfoMaxInfoLevel: Int = 1

typealias SYMBOLIC_LINK_FLAGS = UInt

const val SYMBOLIC_LINK_FLAG_DIRECTORY: UInt = 0x1u

const val SYMBOLIC_LINK_FLAG_ALLOW_UNPRIVILEGED_CREATE: UInt = 0x2u

typealias TAPEMARK_TYPE = UInt

const val TAPE_FILEMARKS: UInt = 0x1u

const val TAPE_LONG_FILEMARKS: UInt = 0x3u

const val TAPE_SETMARKS: UInt = 0x0u

const val TAPE_SHORT_FILEMARKS: UInt = 0x2u

class TAPE_ERASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Immediate: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class TAPE_GET_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Partition: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Offset: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias TAPE_INFORMATION_TYPE = UInt

const val SET_TAPE_DRIVE_INFORMATION: UInt = 0x1u

const val SET_TAPE_MEDIA_INFORMATION: UInt = 0x0u

typealias TAPE_POSITION_METHOD = UInt

const val TAPE_ABSOLUTE_BLOCK: UInt = 0x1u

const val TAPE_LOGICAL_BLOCK: UInt = 0x2u

const val TAPE_REWIND: UInt = 0x0u

const val TAPE_SPACE_END_OF_DATA: UInt = 0x4u

const val TAPE_SPACE_FILEMARKS: UInt = 0x6u

const val TAPE_SPACE_RELATIVE_BLOCKS: UInt = 0x5u

const val TAPE_SPACE_SEQUENTIAL_FMKS: UInt = 0x7u

const val TAPE_SPACE_SEQUENTIAL_SMKS: UInt = 0x9u

const val TAPE_SPACE_SETMARKS: UInt = 0x8u

typealias TAPE_POSITION_TYPE = UInt

const val TAPE_ABSOLUTE_POSITION: UInt = 0x0u

const val TAPE_LOGICAL_POSITION: UInt = 0x1u

class TAPE_PREPARE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Operation: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Immediate: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class TAPE_SET_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Method: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Partition: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Offset: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Immediate: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class TAPE_WRITE_MARKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Immediate: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class TRANSACTION_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var TransactionKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var TransactionNotification: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TmVirtualClock: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var ArgumentLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class TRANSACTION_NOTIFICATION_MARSHAL_ARGUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var MarshalCookie: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val UOW: GUID get() = memberAt(4L)
}

class TRANSACTION_NOTIFICATION_PROPAGATE_ARGUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var PropagationCookie: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val UOW: GUID get() = memberAt(4L)
    val TmIdentity: GUID get() = memberAt(20L)
    var BufferLength: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class TRANSACTION_NOTIFICATION_RECOVERY_ARGUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val EnlistmentId: GUID get() = memberAt(0L)
    val UOW: GUID get() = memberAt(16L)
}

class TRANSACTION_NOTIFICATION_SAVEPOINT_ARGUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var SavepointId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class TRANSACTION_NOTIFICATION_TM_ONLINE_ARGUMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val TmIdentity: GUID get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias TRANSACTION_OUTCOME = Int

const val TransactionOutcomeUndetermined: Int = 1

const val TransactionOutcomeCommitted: Int = 2

const val TransactionOutcomeAborted: Int = 3

typealias TXFS_MINIVERSION = UInt

const val TXFS_MINIVERSION_COMMITTED_VIEW: UInt = 0x0u

const val TXFS_MINIVERSION_DIRTY_VIEW: UInt = 0xffffu

const val TXFS_MINIVERSION_DEFAULT_VIEW: UInt = 0xfffeu

class TXF_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var LowPart: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var HighPart: Long
            get() = memberAt<LongVar>(8L).value
            set(value) {
                memberAt<LongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class TXF_LOG_RECORD_AFFECTED_FILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RecordLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val TxfFileId: TXF_ID get() = memberAt(12L)
    val KtmGuid: GUID get() = memberAt(28L)
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var FileNameByteOffsetInStructure: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class TXF_LOG_RECORD_BASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RecordType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RecordLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TXF_LOG_RECORD_TRUNCATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RecordType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RecordLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val TxfFileId: TXF_ID get() = memberAt(12L)
    val KtmGuid: GUID get() = memberAt(28L)
    var NewFileSize: Long
        get() = memberAt<LongVar>(44L).value
        set(value) {
            memberAt<LongVar>(44L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var FileNameByteOffsetInStructure: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias TXF_LOG_RECORD_TYPE = UShort

const val TXF_LOG_RECORD_TYPE_AFFECTED_FILE: UShort = 4u

const val TXF_LOG_RECORD_TYPE_TRUNCATE: UShort = 2u

const val TXF_LOG_RECORD_TYPE_WRITE: UShort = 1u

class TXF_LOG_RECORD_WRITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RecordType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RecordLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val TxfFileId: TXF_ID get() = memberAt(12L)
    val KtmGuid: GUID get() = memberAt(28L)
    var ByteOffsetInFile: Long
        get() = memberAt<LongVar>(44L).value
        set(value) {
            memberAt<LongVar>(44L).value = value
        }
    var NumBytesWritten: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ByteOffsetInStructure: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var FileNameLength: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var FileNameByteOffsetInStructure: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias VER_FIND_FILE_FLAGS = UInt

const val VFFF_ISSHAREDFILE: UInt = 0x1u

typealias VER_FIND_FILE_STATUS = UInt

const val VFF_CURNEDEST: UInt = 0x1u

const val VFF_FILEINUSE: UInt = 0x2u

const val VFF_BUFFTOOSMALL: UInt = 0x4u

typealias VER_INSTALL_FILE_FLAGS = UInt

const val VIFF_FORCEINSTALL: UInt = 0x1u

const val VIFF_DONTDELETEOLD: UInt = 0x2u

typealias VER_INSTALL_FILE_STATUS = UInt

const val VIF_TEMPFILE: UInt = 0x1u

const val VIF_MISMATCH: UInt = 0x2u

const val VIF_SRCOLD: UInt = 0x4u

const val VIF_DIFFLANG: UInt = 0x8u

const val VIF_DIFFCODEPG: UInt = 0x10u

const val VIF_DIFFTYPE: UInt = 0x20u

const val VIF_WRITEPROT: UInt = 0x40u

const val VIF_FILEINUSE: UInt = 0x80u

const val VIF_OUTOFSPACE: UInt = 0x100u

const val VIF_ACCESSVIOLATION: UInt = 0x200u

const val VIF_SHARINGVIOLATION: UInt = 0x400u

const val VIF_CANNOTCREATE: UInt = 0x800u

const val VIF_CANNOTDELETE: UInt = 0x1000u

const val VIF_CANNOTRENAME: UInt = 0x2000u

const val VIF_CANNOTDELETECUR: UInt = 0x4000u

const val VIF_OUTOFMEMORY: UInt = 0x8000u

const val VIF_CANNOTREADSRC: UInt = 0x10000u

const val VIF_CANNOTREADDST: UInt = 0x20000u

const val VIF_BUFFTOOSMALL: UInt = 0x40000u

const val VIF_CANNOTLOADLZ32: UInt = 0x80000u

const val VIF_CANNOTLOADCABINET: UInt = 0x100000u

class VOLUME_ALLOCATE_BC_STREAM_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RequestsPerPeriod: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Period: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RetryFailures: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var Discardable: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var LowestByteOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var HighestByteOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var AccessType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var AccessMode: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class VOLUME_ALLOCATE_BC_STREAM_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RequestSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NumOutStandingRequests: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class VOLUME_ALLOCATION_HINT_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ClusterSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfClusters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StartingClusterNumber: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class VOLUME_ALLOCATION_HINT_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val Bitmap: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class VOLUME_CRITICAL_IO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var AccessType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ExtentsCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Extents: CPointer<FILE_EXTENT> get() = arrayMemberAt(8L)
}

class VOLUME_FAILOVER_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NumberOfDisks: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DiskNumbers: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class VOLUME_GET_BC_PROPERTIES_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var LowestByteOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var HighestByteOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var AccessType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AccessMode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class VOLUME_GET_BC_PROPERTIES_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var MaximumRequestsPerPeriod: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinimumPeriod: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaximumRequestSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var EstimatedTimePerRequest: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumOutStandingRequests: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var RequestSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class VOLUME_LOGICAL_OFFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var LogicalOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

class VOLUME_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var VolumeNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val VolumeManagerName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class VOLUME_PHYSICAL_OFFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DiskNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Offset: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class VOLUME_PHYSICAL_OFFSETS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var NumberOfPhysicalOffsets: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PhysicalOffset: CPointer<VOLUME_PHYSICAL_OFFSET> get() = arrayMemberAt(8L)
}

class VOLUME_READ_PLEX_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ByteOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PlexNumber: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class VOLUME_SET_GPT_ATTRIBUTES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GptAttributes: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var RevertOnClose: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var ApplyToAllConnectedVolumes: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class VOLUME_SHRINK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var VolumeSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class VS_FIXEDFILEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var dwSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStrucVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFileVersionMS: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFileVersionLS: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwProductVersionMS: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwProductVersionLS: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwFileFlagsMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwFileFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwFileOS: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwFileType: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwFileSubtype: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwFileDateMS: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwFileDateLS: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias VS_FIXEDFILEINFO_FILE_FLAGS = UInt

const val VS_FF_DEBUG: UInt = 0x1u

const val VS_FF_PRERELEASE: UInt = 0x2u

const val VS_FF_PATCHED: UInt = 0x4u

const val VS_FF_PRIVATEBUILD: UInt = 0x8u

const val VS_FF_INFOINFERRED: UInt = 0x10u

const val VS_FF_SPECIALBUILD: UInt = 0x20u

typealias VS_FIXEDFILEINFO_FILE_OS = UInt

const val VOS_UNKNOWN: UInt = 0x0u

const val VOS_DOS: UInt = 0x10000u

const val VOS_OS216: UInt = 0x20000u

const val VOS_OS232: UInt = 0x30000u

const val VOS_NT: UInt = 0x40000u

const val VOS_WINCE: UInt = 0x50000u

const val VOS__BASE: UInt = 0x0u

const val VOS__WINDOWS16: UInt = 0x1u

const val VOS__PM16: UInt = 0x2u

const val VOS__PM32: UInt = 0x3u

const val VOS__WINDOWS32: UInt = 0x4u

const val VOS_DOS_WINDOWS16: UInt = 0x10001u

const val VOS_DOS_WINDOWS32: UInt = 0x10004u

const val VOS_OS216_PM16: UInt = 0x20002u

const val VOS_OS232_PM32: UInt = 0x30003u

const val VOS_NT_WINDOWS32: UInt = 0x40004u

typealias VS_FIXEDFILEINFO_FILE_SUBTYPE = Int

const val VFT2_UNKNOWN: Int = 0

const val VFT2_DRV_PRINTER: Int = 1

const val VFT2_DRV_KEYBOARD: Int = 2

const val VFT2_DRV_LANGUAGE: Int = 3

const val VFT2_DRV_DISPLAY: Int = 4

const val VFT2_DRV_MOUSE: Int = 5

const val VFT2_DRV_NETWORK: Int = 6

const val VFT2_DRV_SYSTEM: Int = 7

const val VFT2_DRV_INSTALLABLE: Int = 8

const val VFT2_DRV_SOUND: Int = 9

const val VFT2_DRV_COMM: Int = 10

const val VFT2_DRV_INPUTMETHOD: Int = 11

const val VFT2_DRV_VERSIONED_PRINTER: Int = 12

const val VFT2_FONT_RASTER: Int = 1

const val VFT2_FONT_VECTOR: Int = 2

const val VFT2_FONT_TRUETYPE: Int = 3

typealias VS_FIXEDFILEINFO_FILE_TYPE = Int

const val VFT_UNKNOWN: Int = 0

const val VFT_APP: Int = 1

const val VFT_DLL: Int = 2

const val VFT_DRV: Int = 3

const val VFT_FONT: Int = 4

const val VFT_VXD: Int = 5

const val VFT_STATIC_LIB: Int = 7

class WIM_ENTRY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var WimEntryInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WimType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DataSourceId: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val WimGuid: GUID get() = memberAt(16L)
    var WimPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var WimIndex: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class WIM_EXTERNAL_FILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DataSourceId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val ResourceHash: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var Flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WIN32_FILE_ATTRIBUTE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwFileAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ftCreationTime: platform.windows.FILETIME get() = memberAt(4L)
    val ftLastAccessTime: platform.windows.FILETIME get() = memberAt(12L)
    val ftLastWriteTime: platform.windows.FILETIME get() = memberAt(20L)
    var nFileSizeHigh: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var nFileSizeLow: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class WIN32_FIND_DATAA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 4)

    var dwFileAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ftCreationTime: platform.windows.FILETIME get() = memberAt(4L)
    val ftLastAccessTime: platform.windows.FILETIME get() = memberAt(12L)
    val ftLastWriteTime: platform.windows.FILETIME get() = memberAt(20L)
    var nFileSizeHigh: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var nFileSizeLow: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwReserved0: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val cFileName: CPointer<ByteVar> get() = arrayMemberAt(44L)
    val cAlternateFileName: CPointer<ByteVar> get() = arrayMemberAt(304L)
}

class WIN32_FIND_DATAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(592, 4)

    var dwFileAttributes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ftCreationTime: platform.windows.FILETIME get() = memberAt(4L)
    val ftLastAccessTime: platform.windows.FILETIME get() = memberAt(12L)
    val ftLastWriteTime: platform.windows.FILETIME get() = memberAt(20L)
    var nFileSizeHigh: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var nFileSizeLow: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwReserved0: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val cFileName: CPointer<UShortVar> get() = arrayMemberAt(44L)
    val cAlternateFileName: CPointer<UShortVar> get() = arrayMemberAt(564L)
}

class WIN32_FIND_STREAM_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(600, 8)

    var StreamSize: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val cStreamName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class WIN32_STREAM_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwStreamId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStreamAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var dwStreamNameSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val cStreamName: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

typealias WIN_STREAM_ID = UInt

const val BACKUP_ALTERNATE_DATA: UInt = 0x4u

const val BACKUP_DATA: UInt = 0x1u

const val BACKUP_EA_DATA: UInt = 0x2u

const val BACKUP_LINK: UInt = 0x5u

const val BACKUP_OBJECT_ID: UInt = 0x7u

const val BACKUP_PROPERTY_DATA: UInt = 0x6u

const val BACKUP_REPARSE_DATA: UInt = 0x8u

const val BACKUP_SECURITY_DATA: UInt = 0x3u

const val BACKUP_SPARSE_BLOCK: UInt = 0x9u

const val BACKUP_TXFS_DATA: UInt = 0xau

class WOF_FILE_COMPRESSION_INFO_V0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Algorithm: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WOF_FILE_COMPRESSION_INFO_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Algorithm: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

