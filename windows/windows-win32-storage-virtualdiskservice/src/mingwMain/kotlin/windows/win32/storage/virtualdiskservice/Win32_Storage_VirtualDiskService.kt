@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.virtualdiskservice

import kotlinx.cinterop.*
import windows.runtime.*

const val VDS_NF_VOLUME_ARRIVE: UInt = 0x4u

const val VDS_NF_VOLUME_DEPART: UInt = 0x5u

const val VDS_NF_VOLUME_MODIFY: UInt = 0x6u

const val VDS_NF_VOLUME_REBUILDING_PROGRESS: UInt = 0x7u

const val VDS_NF_PARTITION_ARRIVE: UInt = 0xbu

const val VDS_NF_PARTITION_DEPART: UInt = 0xcu

const val VDS_NF_PARTITION_MODIFY: UInt = 0xdu

const val VDS_NF_SUB_SYSTEM_ARRIVE: UInt = 0x65u

const val VDS_NF_SUB_SYSTEM_DEPART: UInt = 0x66u

const val VDS_NF_PORTAL_ARRIVE: UInt = 0x7bu

const val VDS_NF_PORTAL_DEPART: UInt = 0x7cu

const val VDS_NF_PORTAL_MODIFY: UInt = 0x7du

const val VDS_NF_TARGET_ARRIVE: UInt = 0x7eu

const val VDS_NF_TARGET_DEPART: UInt = 0x7fu

const val VDS_NF_TARGET_MODIFY: UInt = 0x80u

const val VDS_NF_PORTAL_GROUP_ARRIVE: UInt = 0x81u

const val VDS_NF_PORTAL_GROUP_DEPART: UInt = 0x82u

const val VDS_NF_PORTAL_GROUP_MODIFY: UInt = 0x83u

const val VDS_NF_SUB_SYSTEM_MODIFY: UInt = 0x97u

const val VDS_NF_DRIVE_LETTER_FREE: UInt = 0xc9u

const val VDS_NF_DRIVE_LETTER_ASSIGN: UInt = 0xcau

const val VDS_NF_MOUNT_POINTS_CHANGE: UInt = 0xcdu

const val VDS_NF_FILE_SYSTEM_SHRINKING_PROGRESS: UInt = 0xceu

const val VDS_NF_SERVICE_OUT_OF_SYNC: UInt = 0x12du

const val GPT_PARTITION_NAME_LENGTH: UInt = 0x24u

const val VDS_HINT_FASTCRASHRECOVERYREQUIRED: Int = 1

const val VDS_HINT_MOSTLYREADS: Int = 2

const val VDS_HINT_OPTIMIZEFORSEQUENTIALREADS: Int = 4

const val VDS_HINT_OPTIMIZEFORSEQUENTIALWRITES: Int = 8

const val VDS_HINT_READBACKVERIFYENABLED: Int = 16

const val VDS_HINT_REMAPENABLED: Int = 32

const val VDS_HINT_WRITETHROUGHCACHINGENABLED: Int = 64

const val VDS_HINT_HARDWARECHECKSUMENABLED: Int = 128

const val VDS_HINT_ISYANKABLE: Int = 256

const val VDS_HINT_ALLOCATEHOTSPARE: Int = 512

const val VDS_HINT_BUSTYPE: Int = 1024

const val VDS_HINT_USEMIRROREDCACHE: Int = 2048

const val VDS_HINT_READCACHINGENABLED: Int = 4096

const val VDS_HINT_WRITECACHINGENABLED: Int = 8192

const val VDS_HINT_MEDIASCANENABLED: Int = 16384

const val VDS_HINT_CONSISTENCYCHECKENABLED: Int = 32768

const val VDS_REBUILD_PRIORITY_MIN: UInt = 0x0u

const val VDS_REBUILD_PRIORITY_MAX: UInt = 0x10u

const val VDS_POOL_ATTRIB_RAIDTYPE: Int = 1

const val VDS_POOL_ATTRIB_BUSTYPE: Int = 2

const val VDS_POOL_ATTRIB_ALLOW_SPINDOWN: Int = 4

const val VDS_POOL_ATTRIB_THIN_PROVISION: Int = 8

const val VDS_POOL_ATTRIB_NO_SINGLE_POF: Int = 16

const val VDS_POOL_ATTRIB_DATA_RDNCY_MAX: Int = 32

const val VDS_POOL_ATTRIB_DATA_RDNCY_MIN: Int = 64

const val VDS_POOL_ATTRIB_DATA_RDNCY_DEF: Int = 128

const val VDS_POOL_ATTRIB_PKG_RDNCY_MAX: Int = 256

const val VDS_POOL_ATTRIB_PKG_RDNCY_MIN: Int = 512

const val VDS_POOL_ATTRIB_PKG_RDNCY_DEF: Int = 1024

const val VDS_POOL_ATTRIB_STRIPE_SIZE: Int = 2048

const val VDS_POOL_ATTRIB_STRIPE_SIZE_MAX: Int = 4096

const val VDS_POOL_ATTRIB_STRIPE_SIZE_MIN: Int = 8192

const val VDS_POOL_ATTRIB_STRIPE_SIZE_DEF: Int = 16384

const val VDS_POOL_ATTRIB_NUM_CLMNS: Int = 32768

const val VDS_POOL_ATTRIB_NUM_CLMNS_MAX: Int = 65536

const val VDS_POOL_ATTRIB_NUM_CLMNS_MIN: Int = 131072

const val VDS_POOL_ATTRIB_NUM_CLMNS_DEF: Int = 262144

const val VDS_POOL_ATTRIB_DATA_AVL_HINT: Int = 524288

const val VDS_POOL_ATTRIB_ACCS_RNDM_HINT: Int = 1048576

const val VDS_POOL_ATTRIB_ACCS_DIR_HINT: Int = 2097152

const val VDS_POOL_ATTRIB_ACCS_SIZE_HINT: Int = 4194304

const val VDS_POOL_ATTRIB_ACCS_LTNCY_HINT: Int = 8388608

const val VDS_POOL_ATTRIB_ACCS_BDW_WT_HINT: Int = 16777216

const val VDS_POOL_ATTRIB_STOR_COST_HINT: Int = 33554432

const val VDS_POOL_ATTRIB_STOR_EFFCY_HINT: Int = 67108864

const val VDS_POOL_ATTRIB_CUSTOM_ATTRIB: Int = 134217728

const val VDS_ATTACH_VIRTUAL_DISK_FLAG_USE_FILE_ACL: UInt = 0x1u

val CLSID_VdsLoader: CValue<GUID> get() = guidOf(0x9c38ed61u, 0xd565u, 0x4728u, 0xaeeec80952f0ecdeuL)

val CLSID_VdsService: CValue<GUID> get() = guidOf(0x7d1933cbu, 0x86f6u, 0x4a98u, 0x862801be94c9a575uL)

const val MAX_FS_NAME_SIZE: UInt = 0x8u

const val MAX_FS_FORMAT_SUPPORT_NAME_SIZE: UInt = 0x20u

const val MAX_FS_ALLOWED_CLUSTER_SIZES_SIZE: UInt = 0x20u

const val VER_VDS_LUN_INFORMATION: UInt = 0x1u

const val VDS_E_NOT_SUPPORTED: Int = -2147212288

const val VDS_E_INITIALIZED_FAILED: Int = -2147212287

const val VDS_E_INITIALIZE_NOT_CALLED: Int = -2147212286

const val VDS_E_ALREADY_REGISTERED: Int = -2147212285

const val VDS_E_ANOTHER_CALL_IN_PROGRESS: Int = -2147212284

const val VDS_E_OBJECT_NOT_FOUND: Int = -2147212283

const val VDS_E_INVALID_SPACE: Int = -2147212282

const val VDS_E_PARTITION_LIMIT_REACHED: Int = -2147212281

const val VDS_E_PARTITION_NOT_EMPTY: Int = -2147212280

const val VDS_E_OPERATION_PENDING: Int = -2147212279

const val VDS_E_OPERATION_DENIED: Int = -2147212278

const val VDS_E_OBJECT_DELETED: Int = -2147212277

const val VDS_E_CANCEL_TOO_LATE: Int = -2147212276

const val VDS_E_OPERATION_CANCELED: Int = -2147212275

const val VDS_E_CANNOT_EXTEND: Int = -2147212274

const val VDS_E_NOT_ENOUGH_SPACE: Int = -2147212273

const val VDS_E_NOT_ENOUGH_DRIVE: Int = -2147212272

const val VDS_E_BAD_COOKIE: Int = -2147212271

const val VDS_E_NO_MEDIA: Int = -2147212270

const val VDS_E_DEVICE_IN_USE: Int = -2147212269

const val VDS_E_DISK_NOT_EMPTY: Int = -2147212268

const val VDS_E_INVALID_OPERATION: Int = -2147212267

const val VDS_E_PATH_NOT_FOUND: Int = -2147212266

const val VDS_E_DISK_NOT_INITIALIZED: Int = -2147212265

const val VDS_E_NOT_AN_UNALLOCATED_DISK: Int = -2147212264

const val VDS_E_UNRECOVERABLE_ERROR: Int = -2147212263

const val VDS_S_DISK_PARTIALLY_CLEANED: Int = 271386

const val VDS_E_DMADMIN_SERVICE_CONNECTION_FAILED: Int = -2147212261

const val VDS_E_PROVIDER_INITIALIZATION_FAILED: Int = -2147212260

const val VDS_E_OBJECT_EXISTS: Int = -2147212259

const val VDS_E_NO_DISKS_FOUND: Int = -2147212258

const val VDS_E_PROVIDER_CACHE_CORRUPT: Int = -2147212257

const val VDS_E_DMADMIN_METHOD_CALL_FAILED: Int = -2147212256

const val VDS_S_PROVIDER_ERROR_LOADING_CACHE: Int = 271393

const val VDS_E_PROVIDER_VOL_DEVICE_NAME_NOT_FOUND: Int = -2147212254

const val VDS_E_PROVIDER_VOL_OPEN: Int = -2147212253

const val VDS_E_DMADMIN_CORRUPT_NOTIFICATION: Int = -2147212252

const val VDS_E_INCOMPATIBLE_FILE_SYSTEM: Int = -2147212251

const val VDS_E_INCOMPATIBLE_MEDIA: Int = -2147212250

const val VDS_E_ACCESS_DENIED: Int = -2147212249

const val VDS_E_MEDIA_WRITE_PROTECTED: Int = -2147212248

const val VDS_E_BAD_LABEL: Int = -2147212247

const val VDS_E_CANT_QUICK_FORMAT: Int = -2147212246

const val VDS_E_IO_ERROR: Int = -2147212245

const val VDS_E_VOLUME_TOO_SMALL: Int = -2147212244

const val VDS_E_VOLUME_TOO_BIG: Int = -2147212243

const val VDS_E_CLUSTER_SIZE_TOO_SMALL: Int = -2147212242

const val VDS_E_CLUSTER_SIZE_TOO_BIG: Int = -2147212241

const val VDS_E_CLUSTER_COUNT_BEYOND_32BITS: Int = -2147212240

const val VDS_E_OBJECT_STATUS_FAILED: Int = -2147212239

const val VDS_E_VOLUME_INCOMPLETE: Int = -2147212238

const val VDS_E_EXTENT_SIZE_LESS_THAN_MIN: Int = -2147212237

const val VDS_S_UPDATE_BOOTFILE_FAILED: Int = 271412

const val VDS_S_BOOT_PARTITION_NUMBER_CHANGE: Int = 271414

const val VDS_E_BOOT_PARTITION_NUMBER_CHANGE: Int = -2147212234

const val VDS_E_NO_FREE_SPACE: Int = -2147212233

const val VDS_E_ACTIVE_PARTITION: Int = -2147212232

const val VDS_E_PARTITION_OF_UNKNOWN_TYPE: Int = -2147212231

const val VDS_E_LEGACY_VOLUME_FORMAT: Int = -2147212230

const val VDS_E_NON_CONTIGUOUS_DATA_PARTITIONS: Int = -2147212229

const val VDS_E_MIGRATE_OPEN_VOLUME: Int = -2147212228

const val VDS_E_VOLUME_NOT_ONLINE: Int = -2147212227

const val VDS_E_VOLUME_NOT_HEALTHY: Int = -2147212226

const val VDS_E_VOLUME_SPANS_DISKS: Int = -2147212225

const val VDS_E_REQUIRES_CONTIGUOUS_DISK_SPACE: Int = -2147212224

const val VDS_E_BAD_PROVIDER_DATA: Int = -2147212223

const val VDS_E_PROVIDER_FAILURE: Int = -2147212222

const val VDS_S_VOLUME_COMPRESS_FAILED: Int = 271427

const val VDS_E_PACK_OFFLINE: Int = -2147212220

const val VDS_E_VOLUME_NOT_A_MIRROR: Int = -2147212219

const val VDS_E_NO_EXTENTS_FOR_VOLUME: Int = -2147212218

const val VDS_E_DISK_NOT_LOADED_TO_CACHE: Int = -2147212217

const val VDS_E_INTERNAL_ERROR: Int = -2147212216

const val VDS_S_ACCESS_PATH_NOT_DELETED: Int = 279108

const val VDS_E_PROVIDER_TYPE_NOT_SUPPORTED: Int = -2147212214

const val VDS_E_DISK_NOT_ONLINE: Int = -2147212213

const val VDS_E_DISK_IN_USE_BY_VOLUME: Int = -2147212212

const val VDS_S_IN_PROGRESS: Int = 271437

const val VDS_E_ASYNC_OBJECT_FAILURE: Int = -2147212210

const val VDS_E_VOLUME_NOT_MOUNTED: Int = -2147212209

const val VDS_E_PACK_NOT_FOUND: Int = -2147212208

const val VDS_E_IMPORT_SET_INCOMPLETE: Int = -2147212207

const val VDS_E_DISK_NOT_IMPORTED: Int = -2147212206

const val VDS_E_OBJECT_OUT_OF_SYNC: Int = -2147212205

const val VDS_E_MISSING_DISK: Int = -2147212204

const val VDS_E_DISK_PNP_REG_CORRUPT: Int = -2147212203

const val VDS_E_LBN_REMAP_ENABLED_FLAG: Int = -2147212202

const val VDS_E_NO_DRIVELETTER_FLAG: Int = -2147212201

const val VDS_E_REVERT_ON_CLOSE: Int = -2147212200

const val VDS_E_REVERT_ON_CLOSE_SET: Int = -2147212199

const val VDS_E_IA64_BOOT_MIRRORED_TO_MBR: Int = -2147212198

const val VDS_S_IA64_BOOT_MIRRORED_TO_MBR: Int = 271450

const val VDS_S_UNABLE_TO_GET_GPT_ATTRIBUTES: Int = 271451

const val VDS_E_VOLUME_TEMPORARILY_DISMOUNTED: Int = -2147212196

const val VDS_E_VOLUME_PERMANENTLY_DISMOUNTED: Int = -2147212195

const val VDS_E_VOLUME_HAS_PATH: Int = -2147212194

const val VDS_E_TIMEOUT: Int = -2147212193

const val VDS_E_REPAIR_VOLUMESTATE: Int = -2147212192

const val VDS_E_LDM_TIMEOUT: Int = -2147212191

const val VDS_E_REVERT_ON_CLOSE_MISMATCH: Int = -2147212190

const val VDS_E_RETRY: Int = -2147212189

const val VDS_E_ONLINE_PACK_EXISTS: Int = -2147212188

const val VDS_S_EXTEND_FILE_SYSTEM_FAILED: Int = 271461

const val VDS_E_EXTEND_FILE_SYSTEM_FAILED: Int = -2147212186

const val VDS_S_MBR_BOOT_MIRRORED_TO_GPT: Int = 271463

const val VDS_E_MAX_USABLE_MBR: Int = -2147212184

const val VDS_S_GPT_BOOT_MIRRORED_TO_MBR: Int = -2147212183

const val VDS_E_NO_SOFTWARE_PROVIDERS_LOADED: Int = -2147212032

const val VDS_E_DISK_NOT_MISSING: Int = -2147212031

const val VDS_E_NO_VOLUME_LAYOUT: Int = -2147212030

const val VDS_E_CORRUPT_VOLUME_INFO: Int = -2147212029

const val VDS_E_INVALID_ENUMERATOR: Int = -2147212028

const val VDS_E_DRIVER_INTERNAL_ERROR: Int = -2147212027

const val VDS_E_VOLUME_INVALID_NAME: Int = -2147212025

const val VDS_S_DISK_IS_MISSING: Int = 271624

const val VDS_E_CORRUPT_PARTITION_INFO: Int = -2147212023

const val VDS_S_NONCONFORMANT_PARTITION_INFO: Int = 271626

const val VDS_E_CORRUPT_EXTENT_INFO: Int = -2147212021

const val VDS_E_DUP_EMPTY_PACK_GUID: Int = -2147212020

const val VDS_E_DRIVER_NO_PACK_NAME: Int = -2147212019

const val VDS_S_SYSTEM_PARTITION: Int = 271630

const val VDS_E_BAD_PNP_MESSAGE: Int = -2147212017

const val VDS_E_NO_PNP_DISK_ARRIVE: Int = -2147212016

const val VDS_E_NO_PNP_VOLUME_ARRIVE: Int = -2147212015

const val VDS_E_NO_PNP_DISK_REMOVE: Int = -2147212014

const val VDS_E_NO_PNP_VOLUME_REMOVE: Int = -2147212013

const val VDS_E_PROVIDER_EXITING: Int = -2147212012

const val VDS_E_EXTENT_EXCEEDS_DISK_FREE_SPACE: Int = -2147212011

const val VDS_E_MEMBER_SIZE_INVALID: Int = -2147212010

const val VDS_S_NO_NOTIFICATION: Int = 271639

const val VDS_S_DEFAULT_PLEX_MEMBER_IDS: Int = 271640

const val VDS_E_INVALID_DISK: Int = -2147212007

const val VDS_E_INVALID_PACK: Int = -2147212006

const val VDS_E_VOLUME_ON_DISK: Int = -2147212005

const val VDS_E_DRIVER_INVALID_PARAM: Int = -2147212004

const val VDS_E_TARGET_PACK_NOT_EMPTY: Int = -2147212003

const val VDS_E_CANNOT_SHRINK: Int = -2147212002

const val VDS_E_MULTIPLE_PACKS: Int = -2147212001

const val VDS_E_PACK_ONLINE: Int = -2147212000

const val VDS_E_INVALID_PLEX_COUNT: Int = -2147211999

const val VDS_E_INVALID_MEMBER_COUNT: Int = -2147211998

const val VDS_E_INVALID_PLEX_ORDER: Int = -2147211997

const val VDS_E_INVALID_MEMBER_ORDER: Int = -2147211996

const val VDS_E_INVALID_STRIPE_SIZE: Int = -2147211995

const val VDS_E_INVALID_DISK_COUNT: Int = -2147211994

const val VDS_E_INVALID_EXTENT_COUNT: Int = -2147211993

const val VDS_E_SOURCE_IS_TARGET_PACK: Int = -2147211992

const val VDS_E_VOLUME_DISK_COUNT_MAX_EXCEEDED: Int = -2147211991

const val VDS_E_CORRUPT_NOTIFICATION_INFO: Int = -2147211990

const val VDS_E_INVALID_PLEX_GUID: Int = -2147211988

const val VDS_E_DISK_NOT_FOUND_IN_PACK: Int = -2147211987

const val VDS_E_DUPLICATE_DISK: Int = -2147211986

const val VDS_E_LAST_VALID_DISK: Int = -2147211985

const val VDS_E_INVALID_SECTOR_SIZE: Int = -2147211984

const val VDS_E_ONE_EXTENT_PER_DISK: Int = -2147211983

const val VDS_E_INVALID_BLOCK_SIZE: Int = -2147211982

const val VDS_E_PLEX_SIZE_INVALID: Int = -2147211981

const val VDS_E_NO_EXTENTS_FOR_PLEX: Int = -2147211980

const val VDS_E_INVALID_PLEX_TYPE: Int = -2147211979

const val VDS_E_INVALID_PLEX_BLOCK_SIZE: Int = -2147211978

const val VDS_E_NO_HEALTHY_DISKS: Int = -2147211977

const val VDS_E_CONFIG_LIMIT: Int = -2147211976

const val VDS_E_DISK_CONFIGURATION_CORRUPTED: Int = -2147211975

const val VDS_E_DISK_CONFIGURATION_NOT_IN_SYNC: Int = -2147211974

const val VDS_E_DISK_CONFIGURATION_UPDATE_FAILED: Int = -2147211973

const val VDS_E_DISK_DYNAMIC: Int = -2147211972

const val VDS_E_DRIVER_OBJECT_NOT_FOUND: Int = -2147211971

const val VDS_E_PARTITION_NOT_CYLINDER_ALIGNED: Int = -2147211970

const val VDS_E_DISK_LAYOUT_PARTITIONS_TOO_SMALL: Int = -2147211969

const val VDS_E_DISK_IO_FAILING: Int = -2147211968

const val VDS_E_DYNAMIC_DISKS_NOT_SUPPORTED: Int = -2147211967

const val VDS_E_FAULT_TOLERANT_DISKS_NOT_SUPPORTED: Int = -2147211966

const val VDS_E_GPT_ATTRIBUTES_INVALID: Int = -2147211965

const val VDS_E_MEMBER_IS_HEALTHY: Int = -2147211964

const val VDS_E_MEMBER_REGENERATING: Int = -2147211963

const val VDS_E_PACK_NAME_INVALID: Int = -2147211962

const val VDS_E_PLEX_IS_HEALTHY: Int = -2147211961

const val VDS_E_PLEX_LAST_ACTIVE: Int = -2147211960

const val VDS_E_PLEX_MISSING: Int = -2147211959

const val VDS_E_MEMBER_MISSING: Int = -2147211958

const val VDS_E_PLEX_REGENERATING: Int = -2147211957

const val VDS_E_UNEXPECTED_DISK_LAYOUT_CHANGE: Int = -2147211955

const val VDS_E_INVALID_VOLUME_LENGTH: Int = -2147211954

const val VDS_E_VOLUME_LENGTH_NOT_SECTOR_SIZE_MULTIPLE: Int = -2147211953

const val VDS_E_VOLUME_NOT_RETAINED: Int = -2147211952

const val VDS_E_VOLUME_RETAINED: Int = -2147211951

const val VDS_E_ALIGN_BEYOND_FIRST_CYLINDER: Int = -2147211949

const val VDS_E_ALIGN_NOT_SECTOR_SIZE_MULTIPLE: Int = -2147211948

const val VDS_E_ALIGN_NOT_ZERO: Int = -2147211947

const val VDS_E_CACHE_CORRUPT: Int = -2147211946

const val VDS_E_CANNOT_CLEAR_VOLUME_FLAG: Int = -2147211945

const val VDS_E_DISK_BEING_CLEANED: Int = -2147211944

const val VDS_E_DISK_NOT_CONVERTIBLE: Int = -2147211943

const val VDS_E_DISK_REMOVEABLE: Int = -2147211942

const val VDS_E_DISK_REMOVEABLE_NOT_EMPTY: Int = -2147211941

const val VDS_E_DRIVE_LETTER_NOT_FREE: Int = -2147211940

const val VDS_E_EXTEND_MULTIPLE_DISKS_NOT_SUPPORTED: Int = -2147211939

const val VDS_E_INVALID_DRIVE_LETTER: Int = -2147211938

const val VDS_E_INVALID_DRIVE_LETTER_COUNT: Int = -2147211937

const val VDS_E_INVALID_FS_FLAG: Int = -2147211936

const val VDS_E_INVALID_FS_TYPE: Int = -2147211935

const val VDS_E_INVALID_OBJECT_TYPE: Int = -2147211934

const val VDS_E_INVALID_PARTITION_LAYOUT: Int = -2147211933

const val VDS_E_INVALID_PARTITION_STYLE: Int = -2147211932

const val VDS_E_INVALID_PARTITION_TYPE: Int = -2147211931

const val VDS_E_INVALID_PROVIDER_CLSID: Int = -2147211930

const val VDS_E_INVALID_PROVIDER_ID: Int = -2147211929

const val VDS_E_INVALID_PROVIDER_NAME: Int = -2147211928

const val VDS_E_INVALID_PROVIDER_TYPE: Int = -2147211927

const val VDS_E_INVALID_PROVIDER_VERSION_GUID: Int = -2147211926

const val VDS_E_INVALID_PROVIDER_VERSION_STRING: Int = -2147211925

const val VDS_E_INVALID_QUERY_PROVIDER_FLAG: Int = -2147211924

const val VDS_E_INVALID_SERVICE_FLAG: Int = -2147211923

const val VDS_E_INVALID_VOLUME_FLAG: Int = -2147211922

const val VDS_E_PARTITION_NOT_OEM: Int = -2147211921

const val VDS_E_PARTITION_PROTECTED: Int = -2147211920

const val VDS_E_PARTITION_STYLE_MISMATCH: Int = -2147211919

const val VDS_E_PROVIDER_INTERNAL_ERROR: Int = -2147211918

const val VDS_E_SHRINK_SIZE_LESS_THAN_MIN: Int = -2147211917

const val VDS_E_SHRINK_SIZE_TOO_BIG: Int = -2147211916

const val VDS_E_UNRECOVERABLE_PROVIDER_ERROR: Int = -2147211915

const val VDS_E_VOLUME_HIDDEN: Int = -2147211914

const val VDS_S_DISMOUNT_FAILED: Int = 271735

const val VDS_S_REMOUNT_FAILED: Int = 271736

const val VDS_E_FLAG_ALREADY_SET: Int = -2147211911

const val VDS_S_RESYNC_NOTIFICATION_TASK_FAILED: Int = 271738

const val VDS_E_DISTINCT_VOLUME: Int = -2147211909

const val VDS_E_VOLUME_NOT_FOUND_IN_PACK: Int = -2147211908

const val VDS_E_PARTITION_NON_DATA: Int = -2147211907

const val VDS_E_CRITICAL_PLEX: Int = -2147211906

const val VDS_E_VOLUME_SYNCHRONIZING: Int = -2147211905

const val VDS_E_VOLUME_REGENERATING: Int = -2147211904

const val VDS_S_VSS_FLUSH_AND_HOLD_WRITES: Int = 271745

const val VDS_S_VSS_RELEASE_WRITES: Int = 271746

const val VDS_S_FS_LOCK: Int = 271747

const val VDS_E_READONLY: Int = -2147211900

const val VDS_E_INVALID_VOLUME_TYPE: Int = -2147211899

const val VDS_E_BAD_BOOT_DISK: Int = -2147211898

const val VDS_E_LOG_UPDATE: Int = -2147211897

const val VDS_E_VOLUME_MIRRORED: Int = -2147211896

const val VDS_E_VOLUME_SIMPLE_SPANNED: Int = -2147211895

const val VDS_E_NO_VALID_LOG_COPIES: Int = -2147211894

const val VDS_S_PLEX_NOT_LOADED_TO_CACHE: Int = 271755

const val VDS_E_PLEX_NOT_LOADED_TO_CACHE: Int = -2147211893

const val VDS_E_PARTITION_MSR: Int = -2147211892

const val VDS_E_PARTITION_LDM: Int = -2147211891

const val VDS_S_WINPE_BOOTENTRY: Int = 271758

const val VDS_E_ALIGN_NOT_A_POWER_OF_TWO: Int = -2147211889

const val VDS_E_ALIGN_IS_ZERO: Int = -2147211888

const val VDS_E_SHRINK_IN_PROGRESS: Int = -2147211887

const val VDS_E_CANT_INVALIDATE_FVE: Int = -2147211886

const val VDS_E_FS_NOT_DETERMINED: Int = -2147211885

const val VDS_E_DISK_NOT_OFFLINE: Int = -2147211883

const val VDS_E_FAILED_TO_ONLINE_DISK: Int = -2147211882

const val VDS_E_FAILED_TO_OFFLINE_DISK: Int = -2147211881

const val VDS_E_BAD_REVISION_NUMBER: Int = -2147211880

const val VDS_E_SHRINK_USER_CANCELLED: Int = -2147211879

const val VDS_E_SHRINK_DIRTY_VOLUME: Int = -2147211878

const val VDS_S_NAME_TRUNCATED: Int = 272128

const val VDS_E_NAME_NOT_UNIQUE: Int = -2147211519

const val VDS_S_STATUSES_INCOMPLETELY_SET: Int = 272130

const val VDS_E_ADDRESSES_INCOMPLETELY_SET: Int = -2147211517

const val VDS_E_SECURITY_INCOMPLETELY_SET: Int = -2147211515

const val VDS_E_TARGET_SPECIFIC_NOT_SUPPORTED: Int = -2147211514

const val VDS_E_INITIATOR_SPECIFIC_NOT_SUPPORTED: Int = -2147211513

const val VDS_E_ISCSI_LOGIN_FAILED: Int = -2147211512

const val VDS_E_ISCSI_LOGOUT_FAILED: Int = -2147211511

const val VDS_E_ISCSI_SESSION_NOT_FOUND: Int = -2147211510

const val VDS_E_ASSOCIATED_LUNS_EXIST: Int = -2147211509

const val VDS_E_ASSOCIATED_PORTALS_EXIST: Int = -2147211508

const val VDS_E_NO_DISCOVERY_DOMAIN: Int = -2147211507

const val VDS_E_MULTIPLE_DISCOVERY_DOMAINS: Int = -2147211506

const val VDS_E_NO_DISK_PATHNAME: Int = -2147211505

const val VDS_E_ISCSI_LOGOUT_INCOMPLETE: Int = -2147211504

const val VDS_E_NO_VOLUME_PATHNAME: Int = -2147211503

const val VDS_E_PROVIDER_CACHE_OUTOFSYNC: Int = -2147211502

const val VDS_E_NO_IMPORT_TARGET: Int = -2147211501

const val VDS_S_ALREADY_EXISTS: Int = 272148

const val VDS_S_PROPERTIES_INCOMPLETE: Int = 272149

const val VDS_S_ISCSI_SESSION_NOT_FOUND_PERSISTENT_LOGIN_REMOVED: Int = 272384

const val VDS_S_ISCSI_PERSISTENT_LOGIN_MAY_NOT_BE_REMOVED: Int = 272385

const val VDS_S_ISCSI_LOGIN_ALREAD_EXISTS: Int = 272386

const val VDS_E_UNABLE_TO_FIND_BOOT_DISK: Int = -2147211261

const val VDS_E_INCORRECT_BOOT_VOLUME_EXTENT_INFO: Int = -2147211260

const val VDS_E_GET_SAN_POLICY: Int = -2147211259

const val VDS_E_SET_SAN_POLICY: Int = -2147211258

const val VDS_E_BOOT_DISK: Int = -2147211257

const val VDS_S_DISK_MOUNT_FAILED: Int = 272392

const val VDS_S_DISK_DISMOUNT_FAILED: Int = 272393

const val VDS_E_DISK_IS_OFFLINE: Int = -2147211254

const val VDS_E_DISK_IS_READ_ONLY: Int = -2147211253

const val VDS_E_PAGEFILE_DISK: Int = -2147211252

const val VDS_E_HIBERNATION_FILE_DISK: Int = -2147211251

const val VDS_E_CRASHDUMP_DISK: Int = -2147211250

const val VDS_E_UNABLE_TO_FIND_SYSTEM_DISK: Int = -2147211249

const val VDS_E_INCORRECT_SYSTEM_VOLUME_EXTENT_INFO: Int = -2147211248

const val VDS_E_SYSTEM_DISK: Int = -2147211247

const val VDS_E_VOLUME_SHRINK_FVE_LOCKED: Int = -2147211246

const val VDS_E_VOLUME_SHRINK_FVE_CORRUPT: Int = -2147211245

const val VDS_E_VOLUME_SHRINK_FVE_RECOVERY: Int = -2147211244

const val VDS_E_VOLUME_SHRINK_FVE: Int = -2147211243

const val VDS_E_SHRINK_OVER_DATA: Int = -2147211242

const val VDS_E_INVALID_SHRINK_SIZE: Int = -2147211241

const val VDS_E_LUN_DISK_MISSING: Int = -2147211240

const val VDS_E_LUN_DISK_FAILED: Int = -2147211239

const val VDS_E_LUN_DISK_NOT_READY: Int = -2147211238

const val VDS_E_LUN_DISK_NO_MEDIA: Int = -2147211237

const val VDS_E_LUN_NOT_READY: Int = -2147211236

const val VDS_E_LUN_OFFLINE: Int = -2147211235

const val VDS_E_LUN_FAILED: Int = -2147211234

const val VDS_E_VOLUME_EXTEND_FVE_LOCKED: Int = -2147211233

const val VDS_E_VOLUME_EXTEND_FVE_CORRUPT: Int = -2147211232

const val VDS_E_VOLUME_EXTEND_FVE_RECOVERY: Int = -2147211231

const val VDS_E_VOLUME_EXTEND_FVE: Int = -2147211230

const val VDS_E_SECTOR_SIZE_ERROR: Int = -2147211229

const val VDS_E_INITIATOR_ADAPTER_NOT_FOUND: Int = -2147211008

const val VDS_E_TARGET_PORTAL_NOT_FOUND: Int = -2147211007

const val VDS_E_INVALID_PORT_PATH: Int = -2147211006

const val VDS_E_INVALID_ISCSI_TARGET_NAME: Int = -2147211005

const val VDS_E_SET_TUNNEL_MODE_OUTER_ADDRESS: Int = -2147211004

const val VDS_E_ISCSI_GET_IKE_INFO: Int = -2147211003

const val VDS_E_ISCSI_SET_IKE_INFO: Int = -2147211002

const val VDS_E_SUBSYSTEM_ID_IS_NULL: Int = -2147211001

const val VDS_E_ISCSI_INITIATOR_NODE_NAME: Int = -2147211000

const val VDS_E_ISCSI_GROUP_PRESHARE_KEY: Int = -2147210999

const val VDS_E_ISCSI_CHAP_SECRET: Int = -2147210998

const val VDS_E_INVALID_IP_ADDRESS: Int = -2147210997

const val VDS_E_REBOOT_REQUIRED: Int = -2147210996

const val VDS_E_VOLUME_GUID_PATHNAME_NOT_ALLOWED: Int = -2147210995

const val VDS_E_BOOT_PAGEFILE_DRIVE_LETTER: Int = -2147210994

const val VDS_E_DELETE_WITH_CRITICAL: Int = -2147210993

const val VDS_E_CLEAN_WITH_DATA: Int = -2147210992

const val VDS_E_CLEAN_WITH_OEM: Int = -2147210991

const val VDS_E_CLEAN_WITH_CRITICAL: Int = -2147210990

const val VDS_E_FORMAT_CRITICAL: Int = -2147210989

const val VDS_E_NTFS_FORMAT_NOT_SUPPORTED: Int = -2147210988

const val VDS_E_FAT32_FORMAT_NOT_SUPPORTED: Int = -2147210987

const val VDS_E_FAT_FORMAT_NOT_SUPPORTED: Int = -2147210986

const val VDS_E_FORMAT_NOT_SUPPORTED: Int = -2147210985

const val VDS_E_COMPRESSION_NOT_SUPPORTED: Int = -2147210984

const val VDS_E_VDISK_NOT_OPEN: Int = -2147210983

const val VDS_E_VDISK_INVALID_OP_STATE: Int = -2147210982

const val VDS_E_INVALID_PATH: Int = -2147210981

const val VDS_E_INVALID_ISCSI_PATH: Int = -2147210980

const val VDS_E_SHRINK_LUN_NOT_UNMASKED: Int = -2147210979

const val VDS_E_LUN_DISK_READ_ONLY: Int = -2147210978

const val VDS_E_LUN_UPDATE_DISK: Int = -2147210977

const val VDS_E_LUN_DYNAMIC: Int = -2147210976

const val VDS_E_LUN_DYNAMIC_OFFLINE: Int = -2147210975

const val VDS_E_LUN_SHRINK_GPT_HEADER: Int = -2147210974

const val VDS_E_MIRROR_NOT_SUPPORTED: Int = -2147210973

const val VDS_E_RAID5_NOT_SUPPORTED: Int = -2147210972

const val VDS_E_DISK_NOT_CONVERTIBLE_SIZE: Int = -2147210971

const val VDS_E_OFFLINE_NOT_SUPPORTED: Int = -2147210970

const val VDS_E_VDISK_PATHNAME_INVALID: Int = -2147210969

const val VDS_E_EXTEND_TOO_MANY_CLUSTERS: Int = -2147210968

const val VDS_E_EXTEND_UNKNOWN_FILESYSTEM: Int = -2147210967

const val VDS_E_SHRINK_UNKNOWN_FILESYSTEM: Int = -2147210966

const val VDS_E_VD_DISK_NOT_OPEN: Int = -2147210965

const val VDS_E_VD_DISK_IS_EXPANDING: Int = -2147210964

const val VDS_E_VD_DISK_IS_COMPACTING: Int = -2147210963

const val VDS_E_VD_DISK_IS_MERGING: Int = -2147210962

const val VDS_E_VD_IS_ATTACHED: Int = -2147210961

const val VDS_E_VD_DISK_ALREADY_OPEN: Int = -2147210960

const val VDS_E_VD_DISK_ALREADY_EXPANDING: Int = -2147210959

const val VDS_E_VD_ALREADY_COMPACTING: Int = -2147210958

const val VDS_E_VD_ALREADY_MERGING: Int = -2147210957

const val VDS_E_VD_ALREADY_ATTACHED: Int = -2147210956

const val VDS_E_VD_ALREADY_DETACHED: Int = -2147210955

const val VDS_E_VD_NOT_ATTACHED_READONLY: Int = -2147210954

const val VDS_E_VD_IS_BEING_ATTACHED: Int = -2147210953

const val VDS_E_VD_IS_BEING_DETACHED: Int = -2147210952

const val VDS_E_NO_POOL: Int = -2147210752

const val VDS_E_NO_POOL_CREATED: Int = -2147210751

const val VDS_E_NO_MAINTENANCE_MODE: Int = -2147210750

const val VDS_E_BLOCK_CLUSTERED: Int = -2147210749

const val VDS_E_DISK_HAS_BANDS: Int = -2147210748

const val VDS_E_INVALID_STATE: Int = -2147210747

const val VDS_E_REFS_FORMAT_NOT_SUPPORTED: Int = -2147210746

const val VDS_E_DELETE_WITH_BOOTBACKING: Int = -2147210745

const val VDS_E_FORMAT_WITH_BOOTBACKING: Int = -2147210744

const val VDS_E_CLEAN_WITH_BOOTBACKING: Int = -2147210743

const val VDS_E_SHRINK_EXTEND_UNALIGNED: Int = -2147210496

class CHANGE_ATTRIBUTES_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _MbrPartInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var bootIndicator: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _GptPartInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var attributes: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        val MbrPartInfo: _MbrPartInfo_e__Struct get() = memberAt(0L)
        val GptPartInfo: _GptPartInfo_e__Struct get() = memberAt(0L)
    }

    var style: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CHANGE_PARTITION_TYPE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _MbrPartInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var partitionType: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _GptPartInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            val partitionType: GUID get() = memberAt(0L)
        }

        val MbrPartInfo: _MbrPartInfo_e__Struct get() = memberAt(0L)
        val GptPartInfo: _GptPartInfo_e__Struct get() = memberAt(0L)
    }

    var style: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class CREATE_PARTITION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(112, 8)

        class _MbrPartInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var partitionType: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var bootIndicator: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        class _GptPartInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(112, 8)

            val partitionType: GUID get() = memberAt(0L)
            val partitionId: GUID get() = memberAt(16L)
            var attributes: ULong
                get() = memberAt<ULongVar>(32L).value
                set(value) {
                    memberAt<ULongVar>(32L).value = value
                }
            val name: CPointer<UShortVar> get() = arrayMemberAt(40L)
        }

        val MbrPartInfo: _MbrPartInfo_e__Struct get() = memberAt(0L)
        val GptPartInfo: _GptPartInfo_e__Struct get() = memberAt(0L)
    }

    var style: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

private fun abiIEnumVdsObject_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumVdsObject_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumVdsObject_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumVdsObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumVdsObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppObjectArray: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumVdsObject_3(ptr, celt, ppObjectArray, pcFetched))
    fun Next(celt: UInt, ppObjectArray: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppObjectArray?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumVdsObject_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumVdsObject_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumVdsObject_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x118610b7u, 0x8d94u, 0x4030u, 0xb5b8500889788e4euL)
    }
}

interface IEnumVdsObjectImpl {
    fun Next(celt: UInt, ppObjectArray: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x118610b7u, 0x8d94u, 0x4030u, 0xb5b8500889788e4euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x118610b7u, 0x8d94u, 0x4030u, 0xb5b8500889788e4euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumVdsObjectImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumVdsObjectImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumVdsObjectImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumVdsObjectImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIVdsAdmin_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), a3, address(a4), address(a5), byValue(a6.getPointer(this), sizeOf<GUID>())) }

private fun abiIVdsAdmin_4(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

open class IVdsAdmin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterProvider(providerId: CValue<GUID>, providerClsid: CValue<GUID>, pwszName: CPointer<*>?, type: Int, pwszMachineName: CPointer<*>?, pwszVersion: CPointer<*>?, guidVersionId: CValue<GUID>): Int = checkHresult(abiIVdsAdmin_3(ptr, providerId, providerClsid, pwszName, type, pwszMachineName, pwszVersion, guidVersionId))
    fun RegisterProvider(providerId: CValue<GUID>, providerClsid: CValue<GUID>, pwszName: CValuesRef<*>?, type: Int, pwszMachineName: CValuesRef<*>?, pwszVersion: CValuesRef<*>?, guidVersionId: CValue<GUID>): Int = memScoped { RegisterProvider(providerId, providerClsid, pwszName?.getPointer(this), type, pwszMachineName?.getPointer(this), pwszVersion?.getPointer(this), guidVersionId) }
    fun UnregisterProvider(providerId: CValue<GUID>): Int = checkHresult(abiIVdsAdmin_4(ptr, providerId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd188e97du, 0x85aau, 0x4d33u, 0xabc626299a10ffc1uL)
    }
}

interface IVdsAdminImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd188e97du, 0x85aau, 0x4d33u, 0xabc626299a10ffc1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd188e97du, 0x85aau, 0x4d33u, 0xabc626299a10ffc1uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIVdsAdvancedDisk_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsAdvancedDisk_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsAdvancedDisk_5(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2), address(a3))

private fun abiIVdsAdvancedDisk_6(self: COpaquePointer?, a0: ULong, a1: Int, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toLong(), a1, a2)

private fun abiIVdsAdvancedDisk_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsAdvancedDisk_8(self: COpaquePointer?, a0: ULong, a1: UShort): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIVdsAdvancedDisk_9(self: COpaquePointer?, a0: ULong, a1: UShort): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0.toLong(), a1.toInt())

private fun abiIVdsAdvancedDisk_10(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsAdvancedDisk_11(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?, a3: UInt, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2), a3.toInt(), a4, a5, a6, address(a7))

private fun abiIVdsAdvancedDisk_12(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

open class IVdsAdvancedDisk(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPartitionProperties(ullOffset: ULong, pPartitionProp: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_3(ptr, ullOffset, pPartitionProp))
    fun GetPartitionProperties(ullOffset: ULong, pPartitionProp: CValuesRef<*>?): Int = memScoped { GetPartitionProperties(ullOffset, pPartitionProp?.getPointer(this)) }
    fun QueryPartitions(ppPartitionPropArray: CPointer<*>?, plNumberOfPartitions: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_4(ptr, ppPartitionPropArray, plNumberOfPartitions))
    fun QueryPartitions(ppPartitionPropArray: CValuesRef<*>?, plNumberOfPartitions: CValuesRef<*>?): Int = memScoped { QueryPartitions(ppPartitionPropArray?.getPointer(this), plNumberOfPartitions?.getPointer(this)) }
    fun CreatePartition(ullOffset: ULong, ullSize: ULong, para: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_5(ptr, ullOffset, ullSize, para, ppAsync))
    fun CreatePartition(ullOffset: ULong, ullSize: ULong, para: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreatePartition(ullOffset, ullSize, para?.getPointer(this), ppAsync?.getPointer(this)) }
    fun DeletePartition(ullOffset: ULong, bForce: Int, bForceProtected: Int): Int = checkHresult(abiIVdsAdvancedDisk_6(ptr, ullOffset, bForce, bForceProtected))
    fun ChangeAttributes(ullOffset: ULong, para: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_7(ptr, ullOffset, para))
    fun ChangeAttributes(ullOffset: ULong, para: CValuesRef<*>?): Int = memScoped { ChangeAttributes(ullOffset, para?.getPointer(this)) }
    fun AssignDriveLetter(ullOffset: ULong, wcLetter: UShort): Int = checkHresult(abiIVdsAdvancedDisk_8(ptr, ullOffset, wcLetter))
    fun DeleteDriveLetter(ullOffset: ULong, wcLetter: UShort): Int = checkHresult(abiIVdsAdvancedDisk_9(ptr, ullOffset, wcLetter))
    fun GetDriveLetter(ullOffset: ULong, pwcLetter: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_10(ptr, ullOffset, pwcLetter))
    fun GetDriveLetter(ullOffset: ULong, pwcLetter: CValuesRef<*>?): Int = memScoped { GetDriveLetter(ullOffset, pwcLetter?.getPointer(this)) }
    fun FormatPartition(ullOffset: ULong, type: Int, pwszLabel: CPointer<*>?, dwUnitAllocationSize: UInt, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_11(ptr, ullOffset, type, pwszLabel, dwUnitAllocationSize, bForce, bQuickFormat, bEnableCompression, ppAsync))
    fun FormatPartition(ullOffset: ULong, type: Int, pwszLabel: CValuesRef<*>?, dwUnitAllocationSize: UInt, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CValuesRef<*>?): Int = memScoped { FormatPartition(ullOffset, type, pwszLabel?.getPointer(this), dwUnitAllocationSize, bForce, bQuickFormat, bEnableCompression, ppAsync?.getPointer(this)) }
    fun Clean(bForce: Int, bForceOEM: Int, bFullClean: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk_12(ptr, bForce, bForceOEM, bFullClean, ppAsync))
    fun Clean(bForce: Int, bForceOEM: Int, bFullClean: Int, ppAsync: CValuesRef<*>?): Int = memScoped { Clean(bForce, bForceOEM, bFullClean, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e6f6b40u, 0x977cu, 0x4069u, 0xbdddac710059f8c0uL)
    }
}

interface IVdsAdvancedDiskImpl {
    fun GetPartitionProperties(ullOffset: ULong, pPartitionProp: COpaquePointer?): Int
    fun QueryPartitions(ppPartitionPropArray: COpaquePointer?, plNumberOfPartitions: COpaquePointer?): Int
    fun CreatePartition(ullOffset: ULong, ullSize: ULong, para: COpaquePointer?, ppAsync: COpaquePointer?): Int
    fun DeletePartition(ullOffset: ULong, bForce: Int, bForceProtected: Int): Int
    fun ChangeAttributes(ullOffset: ULong, para: COpaquePointer?): Int
    fun AssignDriveLetter(ullOffset: ULong, wcLetter: UShort): Int
    fun DeleteDriveLetter(ullOffset: ULong, wcLetter: UShort): Int
    fun GetDriveLetter(ullOffset: ULong, pwcLetter: COpaquePointer?): Int
    fun FormatPartition(ullOffset: ULong, type: Int, pwszLabel: COpaquePointer?, dwUnitAllocationSize: UInt, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: COpaquePointer?): Int
    fun Clean(bForce: Int, bForceOEM: Int, bFullClean: Int, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e6f6b40u, 0x977cu, 0x4069u, 0xbdddac710059f8c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e6f6b40u, 0x977cu, 0x4069u, 0xbdddac710059f8c0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).GetPartitionProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).QueryPartitions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).CreatePartition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: Int -> implemented(self) { (it as IVdsAdvancedDiskImpl).DeletePartition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).ChangeAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UShort -> implemented(self) { (it as IVdsAdvancedDiskImpl).AssignDriveLetter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UShort -> implemented(self) { (it as IVdsAdvancedDiskImpl).DeleteDriveLetter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).GetDriveLetter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer?, a3: UInt, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).FormatPartition(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDiskImpl).Clean(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIVdsAdvancedDisk2_3(self: COpaquePointer?, a0: ULong, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, address(a2))

open class IVdsAdvancedDisk2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ChangePartitionType(ullOffset: ULong, bForce: Int, para: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk2_3(ptr, ullOffset, bForce, para))
    fun ChangePartitionType(ullOffset: ULong, bForce: Int, para: CValuesRef<*>?): Int = memScoped { ChangePartitionType(ullOffset, bForce, para?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9723f420u, 0x9355u, 0x42deu, 0xab66e31bb15beeacuL)
    }
}

interface IVdsAdvancedDisk2Impl {
    fun ChangePartitionType(ullOffset: ULong, bForce: Int, para: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9723f420u, 0x9355u, 0x42deu, 0xab66e31bb15beeacuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9723f420u, 0x9355u, 0x42deu, 0xab66e31bb15beeacuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDisk2Impl).ChangePartitionType(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsAdvancedDisk3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsAdvancedDisk3_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsAdvancedDisk3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pAdvDiskProp: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk3_3(ptr, pAdvDiskProp))
    fun GetProperties(pAdvDiskProp: CValuesRef<*>?): Int = memScoped { GetProperties(pAdvDiskProp?.getPointer(this)) }
    fun GetUniqueId(ppwszId: CPointer<*>?): Int = checkHresult(abiIVdsAdvancedDisk3_4(ptr, ppwszId))
    fun GetUniqueId(ppwszId: CValuesRef<*>?): Int = memScoped { GetUniqueId(ppwszId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3858c0d5u, 0xf35u, 0x4bf5u, 0x971469874963bc36uL)
    }
}

interface IVdsAdvancedDisk3Impl {
    fun GetProperties(pAdvDiskProp: COpaquePointer?): Int
    fun GetUniqueId(ppwszId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3858c0d5u, 0xf35u, 0x4bf5u, 0x971469874963bc36uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3858c0d5u, 0xf35u, 0x4bf5u, 0x971469874963bc36uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDisk3Impl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsAdvancedDisk3Impl).GetUniqueId(a0) } },
            ))
        }
    }
}

private fun abiIVdsAdviseSink_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IVdsAdviseSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNotify(lNumberOfNotifications: Int, pNotificationArray: CPointer<*>?): Int = checkHresult(abiIVdsAdviseSink_3(ptr, lNumberOfNotifications, pNotificationArray))
    fun OnNotify(lNumberOfNotifications: Int, pNotificationArray: CValuesRef<*>?): Int = memScoped { OnNotify(lNumberOfNotifications, pNotificationArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8326cd1du, 0xcf59u, 0x4936u, 0xb7865efc08798e25uL)
    }
}

interface IVdsAdviseSinkImpl {
    fun OnNotify(lNumberOfNotifications: Int, pNotificationArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8326cd1du, 0xcf59u, 0x4936u, 0xb7865efc08798e25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8326cd1du, 0xcf59u, 0x4936u, 0xb7865efc08798e25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVdsAdviseSinkImpl).OnNotify(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsAsync_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsAsync_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsAsync_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVdsAsync(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cancel(): Int = checkHresult(abiIVdsAsync_3(ptr))
    fun Wait(pHrResult: CPointer<*>?, pAsyncOut: CPointer<*>?): Int = checkHresult(abiIVdsAsync_4(ptr, pHrResult, pAsyncOut))
    fun Wait(pHrResult: CValuesRef<*>?, pAsyncOut: CValuesRef<*>?): Int = memScoped { Wait(pHrResult?.getPointer(this), pAsyncOut?.getPointer(this)) }
    fun QueryStatus(pHrResult: CPointer<*>?, pulPercentCompleted: CPointer<*>?): Int = checkHresult(abiIVdsAsync_5(ptr, pHrResult, pulPercentCompleted))
    fun QueryStatus(pHrResult: CValuesRef<*>?, pulPercentCompleted: CValuesRef<*>?): Int = memScoped { QueryStatus(pHrResult?.getPointer(this), pulPercentCompleted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5d23b6du, 0x5a55u, 0x4492u, 0x9889397a3c2d2dbcuL)
    }
}

interface IVdsAsyncImpl {
    fun Cancel(): Int
    fun Wait(pHrResult: COpaquePointer?, pAsyncOut: COpaquePointer?): Int
    fun QueryStatus(pHrResult: COpaquePointer?, pulPercentCompleted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5d23b6du, 0x5a55u, 0x4492u, 0x9889397a3c2d2dbcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5d23b6du, 0x5a55u, 0x4492u, 0x9889397a3c2d2dbcuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsAsyncImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsAsyncImpl).Wait(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsAsyncImpl).QueryStatus(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsController_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsController_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsController_5(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVdsController_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsController_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsController_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsController_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsController(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pControllerProp: CPointer<*>?): Int = checkHresult(abiIVdsController_3(ptr, pControllerProp))
    fun GetProperties(pControllerProp: CValuesRef<*>?): Int = memScoped { GetProperties(pControllerProp?.getPointer(this)) }
    fun GetSubSystem(ppSubSystem: CPointer<*>?): Int = checkHresult(abiIVdsController_4(ptr, ppSubSystem))
    fun GetSubSystem(ppSubSystem: CValuesRef<*>?): Int = memScoped { GetSubSystem(ppSubSystem?.getPointer(this)) }
    fun GetPortProperties(sPortNumber: Short, pPortProp: CPointer<*>?): Int = checkHresult(abiIVdsController_5(ptr, sPortNumber, pPortProp))
    fun GetPortProperties(sPortNumber: Short, pPortProp: CValuesRef<*>?): Int = memScoped { GetPortProperties(sPortNumber, pPortProp?.getPointer(this)) }
    fun FlushCache(): Int = checkHresult(abiIVdsController_6(ptr))
    fun InvalidateCache(): Int = checkHresult(abiIVdsController_7(ptr))
    fun Reset(): Int = checkHresult(abiIVdsController_8(ptr))
    fun QueryAssociatedLuns(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsController_9(ptr, ppEnum))
    fun QueryAssociatedLuns(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAssociatedLuns(ppEnum?.getPointer(this)) }
    fun SetStatus(status: Int): Int = checkHresult(abiIVdsController_10(ptr, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb53d96eu, 0xdffbu, 0x474au, 0xa078790d1e2bc082uL)
    }
}

interface IVdsControllerImpl {
    fun GetProperties(pControllerProp: COpaquePointer?): Int
    fun GetSubSystem(ppSubSystem: COpaquePointer?): Int
    fun GetPortProperties(sPortNumber: Short, pPortProp: COpaquePointer?): Int
    fun FlushCache(): Int
    fun InvalidateCache(): Int
    fun Reset(): Int
    fun QueryAssociatedLuns(ppEnum: COpaquePointer?): Int
    fun SetStatus(status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb53d96eu, 0xdffbu, 0x474au, 0xa078790d1e2bc082uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb53d96eu, 0xdffbu, 0x474au, 0xa078790d1e2bc082uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).GetSubSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).GetPortProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).FlushCache() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).InvalidateCache() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerImpl).QueryAssociatedLuns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsControllerImpl).SetStatus(a0) } },
            ))
        }
    }
}

private fun abiIVdsControllerControllerPort_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsControllerControllerPort(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryControllerPorts(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsControllerControllerPort_3(ptr, ppEnum))
    fun QueryControllerPorts(ppEnum: CValuesRef<*>?): Int = memScoped { QueryControllerPorts(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca5d735fu, 0x6baeu, 0x42c0u, 0xb30ef2666045ce71uL)
    }
}

interface IVdsControllerControllerPortImpl {
    fun QueryControllerPorts(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca5d735fu, 0x6baeu, 0x42c0u, 0xb30ef2666045ce71uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca5d735fu, 0x6baeu, 0x42c0u, 0xb30ef2666045ce71uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerControllerPortImpl).QueryControllerPorts(a0) } },
            ))
        }
    }
}

private fun abiIVdsControllerPort_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsControllerPort_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsControllerPort_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsControllerPort_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsControllerPort_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsControllerPort(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pPortProp: CPointer<*>?): Int = checkHresult(abiIVdsControllerPort_3(ptr, pPortProp))
    fun GetProperties(pPortProp: CValuesRef<*>?): Int = memScoped { GetProperties(pPortProp?.getPointer(this)) }
    fun GetController(ppController: CPointer<*>?): Int = checkHresult(abiIVdsControllerPort_4(ptr, ppController))
    fun GetController(ppController: CValuesRef<*>?): Int = memScoped { GetController(ppController?.getPointer(this)) }
    fun QueryAssociatedLuns(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsControllerPort_5(ptr, ppEnum))
    fun QueryAssociatedLuns(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAssociatedLuns(ppEnum?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIVdsControllerPort_6(ptr))
    fun SetStatus(status: Int): Int = checkHresult(abiIVdsControllerPort_7(ptr, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18691d0du, 0x4e7fu, 0x43e8u, 0x92e4cf44beeed11cuL)
    }
}

interface IVdsControllerPortImpl {
    fun GetProperties(pPortProp: COpaquePointer?): Int
    fun GetController(ppController: COpaquePointer?): Int
    fun QueryAssociatedLuns(ppEnum: COpaquePointer?): Int
    fun Reset(): Int
    fun SetStatus(status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18691d0du, 0x4e7fu, 0x43e8u, 0x92e4cf44beeed11cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18691d0du, 0x4e7fu, 0x43e8u, 0x92e4cf44beeed11cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerPortImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerPortImpl).GetController(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsControllerPortImpl).QueryAssociatedLuns(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsControllerPortImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsControllerPortImpl).SetStatus(a0) } },
            ))
        }
    }
}

private fun abiIVdsCreatePartitionEx_3(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3), address(a4))

open class IVdsCreatePartitionEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePartitionEx(ullOffset: ULong, ullSize: ULong, ulAlign: UInt, para: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsCreatePartitionEx_3(ptr, ullOffset, ullSize, ulAlign, para, ppAsync))
    fun CreatePartitionEx(ullOffset: ULong, ullSize: ULong, ulAlign: UInt, para: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreatePartitionEx(ullOffset, ullSize, ulAlign, para?.getPointer(this), ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9882f547u, 0xcfc3u, 0x420bu, 0x975000dfbec50662uL)
    }
}

interface IVdsCreatePartitionExImpl {
    fun CreatePartitionEx(ullOffset: ULong, ullSize: ULong, ulAlign: UInt, para: COpaquePointer?, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9882f547u, 0xcfc3u, 0x420bu, 0x975000dfbec50662uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9882f547u, 0xcfc3u, 0x420bu, 0x975000dfbec50662uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVdsCreatePartitionExImpl).CreatePartitionEx(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIVdsDisk_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsDisk_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsDisk_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsDisk_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsDisk_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsDisk_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVdsDisk_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IVdsDisk(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pDiskProperties: CPointer<*>?): Int = checkHresult(abiIVdsDisk_3(ptr, pDiskProperties))
    fun GetProperties(pDiskProperties: CValuesRef<*>?): Int = memScoped { GetProperties(pDiskProperties?.getPointer(this)) }
    fun GetPack(ppPack: CPointer<*>?): Int = checkHresult(abiIVdsDisk_4(ptr, ppPack))
    fun GetPack(ppPack: CValuesRef<*>?): Int = memScoped { GetPack(ppPack?.getPointer(this)) }
    fun GetIdentificationData(pLunInfo: CPointer<*>?): Int = checkHresult(abiIVdsDisk_5(ptr, pLunInfo))
    fun GetIdentificationData(pLunInfo: CValuesRef<*>?): Int = memScoped { GetIdentificationData(pLunInfo?.getPointer(this)) }
    fun QueryExtents(ppExtentArray: CPointer<*>?, plNumberOfExtents: CPointer<*>?): Int = checkHresult(abiIVdsDisk_6(ptr, ppExtentArray, plNumberOfExtents))
    fun QueryExtents(ppExtentArray: CValuesRef<*>?, plNumberOfExtents: CValuesRef<*>?): Int = memScoped { QueryExtents(ppExtentArray?.getPointer(this), plNumberOfExtents?.getPointer(this)) }
    fun ConvertStyle(NewStyle: Int): Int = checkHresult(abiIVdsDisk_7(ptr, NewStyle))
    fun SetFlags(ulFlags: UInt): Int = checkHresult(abiIVdsDisk_8(ptr, ulFlags))
    fun ClearFlags(ulFlags: UInt): Int = checkHresult(abiIVdsDisk_9(ptr, ulFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e5c822u, 0xf00cu, 0x47a1u, 0x8fceb244da56fd06uL)
    }
}

interface IVdsDiskImpl {
    fun GetProperties(pDiskProperties: COpaquePointer?): Int
    fun GetPack(ppPack: COpaquePointer?): Int
    fun GetIdentificationData(pLunInfo: COpaquePointer?): Int
    fun QueryExtents(ppExtentArray: COpaquePointer?, plNumberOfExtents: COpaquePointer?): Int
    fun ConvertStyle(NewStyle: Int): Int
    fun SetFlags(ulFlags: UInt): Int
    fun ClearFlags(ulFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e5c822u, 0xf00cu, 0x47a1u, 0x8fceb244da56fd06uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e5c822u, 0xf00cu, 0x47a1u, 0x8fceb244da56fd06uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDiskImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDiskImpl).GetPack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDiskImpl).GetIdentificationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsDiskImpl).QueryExtents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsDiskImpl).ConvertStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsDiskImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsDiskImpl).ClearFlags(a0) } },
            ))
        }
    }
}

private fun abiIVdsDisk2_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsDisk2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSANMode(bEnable: Int): Int = checkHresult(abiIVdsDisk2_3(ptr, bEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40f73c8bu, 0x687du, 0x4a13u, 0x8d963d7f2e683936uL)
    }
}

interface IVdsDisk2Impl {
    fun SetSANMode(bEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40f73c8bu, 0x687du, 0x4a13u, 0x8d963d7f2e683936uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40f73c8bu, 0x687du, 0x4a13u, 0x8d963d7f2e683936uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsDisk2Impl).SetSANMode(a0) } },
            ))
        }
    }
}

private fun abiIVdsDisk3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsDisk3_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IVdsDisk3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties2(pDiskProperties: CPointer<*>?): Int = checkHresult(abiIVdsDisk3_3(ptr, pDiskProperties))
    fun GetProperties2(pDiskProperties: CValuesRef<*>?): Int = memScoped { GetProperties2(pDiskProperties?.getPointer(this)) }
    fun QueryFreeExtents(ulAlign: UInt, ppFreeExtentArray: CPointer<*>?, plNumberOfFreeExtents: CPointer<*>?): Int = checkHresult(abiIVdsDisk3_4(ptr, ulAlign, ppFreeExtentArray, plNumberOfFreeExtents))
    fun QueryFreeExtents(ulAlign: UInt, ppFreeExtentArray: CValuesRef<*>?, plNumberOfFreeExtents: CValuesRef<*>?): Int = memScoped { QueryFreeExtents(ulAlign, ppFreeExtentArray?.getPointer(this), plNumberOfFreeExtents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f4b2f5du, 0xec15u, 0x4357u, 0x992f473ef10975b9uL)
    }
}

interface IVdsDisk3Impl {
    fun GetProperties2(pDiskProperties: COpaquePointer?): Int
    fun QueryFreeExtents(ulAlign: UInt, ppFreeExtentArray: COpaquePointer?, plNumberOfFreeExtents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f4b2f5du, 0xec15u, 0x4357u, 0x992f473ef10975b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f4b2f5du, 0xec15u, 0x4357u, 0x992f473ef10975b9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDisk3Impl).GetProperties2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVdsDisk3Impl).QueryFreeExtents(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsDiskOnline_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsDiskOnline_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVdsDiskOnline(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Online(): Int = checkHresult(abiIVdsDiskOnline_3(ptr))
    fun Offline(): Int = checkHresult(abiIVdsDiskOnline_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90681b1du, 0x6a7fu, 0x48e8u, 0x906131b7aa125322uL)
    }
}

interface IVdsDiskOnlineImpl {
    fun Online(): Int
    fun Offline(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90681b1du, 0x6a7fu, 0x48e8u, 0x906131b7aa125322uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90681b1du, 0x6a7fu, 0x48e8u, 0x906131b7aa125322uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsDiskOnlineImpl).Online() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsDiskOnlineImpl).Offline() } },
            ))
        }
    }
}

private fun abiIVdsDiskPartitionMF_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsDiskPartitionMF_4(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsDiskPartitionMF_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIVdsDiskPartitionMF_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UShort, a3: UInt, a4: CPointer<*>?, a5: Int, a6: Int, a7: Int, a8: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), a3.toInt(), address(a4), a5, a6, a7, address(a8))

open class IVdsDiskPartitionMF(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPartitionFileSystemProperties(ullOffset: ULong, pFileSystemProp: CPointer<*>?): Int = checkHresult(abiIVdsDiskPartitionMF_3(ptr, ullOffset, pFileSystemProp))
    fun GetPartitionFileSystemProperties(ullOffset: ULong, pFileSystemProp: CValuesRef<*>?): Int = memScoped { GetPartitionFileSystemProperties(ullOffset, pFileSystemProp?.getPointer(this)) }
    fun GetPartitionFileSystemTypeName(ullOffset: ULong, ppwszFileSystemTypeName: CPointer<*>?): Int = checkHresult(abiIVdsDiskPartitionMF_4(ptr, ullOffset, ppwszFileSystemTypeName))
    fun GetPartitionFileSystemTypeName(ullOffset: ULong, ppwszFileSystemTypeName: CValuesRef<*>?): Int = memScoped { GetPartitionFileSystemTypeName(ullOffset, ppwszFileSystemTypeName?.getPointer(this)) }
    fun QueryPartitionFileSystemFormatSupport(ullOffset: ULong, ppFileSystemSupportProps: CPointer<*>?, plNumberOfFileSystems: CPointer<*>?): Int = checkHresult(abiIVdsDiskPartitionMF_5(ptr, ullOffset, ppFileSystemSupportProps, plNumberOfFileSystems))
    fun QueryPartitionFileSystemFormatSupport(ullOffset: ULong, ppFileSystemSupportProps: CValuesRef<*>?, plNumberOfFileSystems: CValuesRef<*>?): Int = memScoped { QueryPartitionFileSystemFormatSupport(ullOffset, ppFileSystemSupportProps?.getPointer(this), plNumberOfFileSystems?.getPointer(this)) }
    fun FormatPartitionEx(ullOffset: ULong, pwszFileSystemTypeName: CPointer<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CPointer<*>?, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsDiskPartitionMF_6(ptr, ullOffset, pwszFileSystemTypeName, usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel, bForce, bQuickFormat, bEnableCompression, ppAsync))
    fun FormatPartitionEx(ullOffset: ULong, pwszFileSystemTypeName: CValuesRef<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CValuesRef<*>?, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CValuesRef<*>?): Int = memScoped { FormatPartitionEx(ullOffset, pwszFileSystemTypeName?.getPointer(this), usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel?.getPointer(this), bForce, bQuickFormat, bEnableCompression, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x538684e0u, 0xba3du, 0x4bc0u, 0xaca9164aff85c2a9uL)
    }
}

interface IVdsDiskPartitionMFImpl {
    fun GetPartitionFileSystemProperties(ullOffset: ULong, pFileSystemProp: COpaquePointer?): Int
    fun GetPartitionFileSystemTypeName(ullOffset: ULong, ppwszFileSystemTypeName: COpaquePointer?): Int
    fun QueryPartitionFileSystemFormatSupport(ullOffset: ULong, ppFileSystemSupportProps: COpaquePointer?, plNumberOfFileSystems: COpaquePointer?): Int
    fun FormatPartitionEx(ullOffset: ULong, pwszFileSystemTypeName: COpaquePointer?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: COpaquePointer?, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x538684e0u, 0xba3du, 0x4bc0u, 0xaca9164aff85c2a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x538684e0u, 0xba3du, 0x4bc0u, 0xaca9164aff85c2a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsDiskPartitionMFImpl).GetPartitionFileSystemProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsDiskPartitionMFImpl).GetPartitionFileSystemTypeName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVdsDiskPartitionMFImpl).QueryPartitionFileSystemFormatSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UShort, a3: UInt, a4: COpaquePointer?, a5: Int, a6: Int, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as IVdsDiskPartitionMFImpl).FormatPartitionEx(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

private fun abiIVdsDiskPartitionMF2_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: UShort, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2.toInt(), a3.toInt(), address(a4), a5.toInt(), address(a6))

open class IVdsDiskPartitionMF2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FormatPartitionEx2(ullOffset: ULong, pwszFileSystemTypeName: CPointer<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CPointer<*>?, Options: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsDiskPartitionMF2_3(ptr, ullOffset, pwszFileSystemTypeName, usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel, Options, ppAsync))
    fun FormatPartitionEx2(ullOffset: ULong, pwszFileSystemTypeName: CValuesRef<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CValuesRef<*>?, Options: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { FormatPartitionEx2(ullOffset, pwszFileSystemTypeName?.getPointer(this), usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel?.getPointer(this), Options, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cbe50cau, 0xf2d2u, 0x4bf4u, 0xace196896b729625uL)
    }
}

interface IVdsDiskPartitionMF2Impl {
    fun FormatPartitionEx2(ullOffset: ULong, pwszFileSystemTypeName: COpaquePointer?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: COpaquePointer?, Options: UInt, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cbe50cau, 0xf2d2u, 0x4bf4u, 0xace196896b729625uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9cbe50cau, 0xf2d2u, 0x4bf4u, 0xace196896b729625uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: UShort, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IVdsDiskPartitionMF2Impl).FormatPartitionEx2(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIVdsDrive_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsDrive_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsDrive_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsDrive_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVdsDrive_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVdsDrive_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsDrive(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pDriveProp: CPointer<*>?): Int = checkHresult(abiIVdsDrive_3(ptr, pDriveProp))
    fun GetProperties(pDriveProp: CValuesRef<*>?): Int = memScoped { GetProperties(pDriveProp?.getPointer(this)) }
    fun GetSubSystem(ppSubSystem: CPointer<*>?): Int = checkHresult(abiIVdsDrive_4(ptr, ppSubSystem))
    fun GetSubSystem(ppSubSystem: CValuesRef<*>?): Int = memScoped { GetSubSystem(ppSubSystem?.getPointer(this)) }
    fun QueryExtents(ppExtentArray: CPointer<*>?, plNumberOfExtents: CPointer<*>?): Int = checkHresult(abiIVdsDrive_5(ptr, ppExtentArray, plNumberOfExtents))
    fun QueryExtents(ppExtentArray: CValuesRef<*>?, plNumberOfExtents: CValuesRef<*>?): Int = memScoped { QueryExtents(ppExtentArray?.getPointer(this), plNumberOfExtents?.getPointer(this)) }
    fun SetFlags(ulFlags: UInt): Int = checkHresult(abiIVdsDrive_6(ptr, ulFlags))
    fun ClearFlags(ulFlags: UInt): Int = checkHresult(abiIVdsDrive_7(ptr, ulFlags))
    fun SetStatus(status: Int): Int = checkHresult(abiIVdsDrive_8(ptr, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff24efa4u, 0xaadeu, 0x4b6bu, 0x898beaa6a20887c7uL)
    }
}

interface IVdsDriveImpl {
    fun GetProperties(pDriveProp: COpaquePointer?): Int
    fun GetSubSystem(ppSubSystem: COpaquePointer?): Int
    fun QueryExtents(ppExtentArray: COpaquePointer?, plNumberOfExtents: COpaquePointer?): Int
    fun SetFlags(ulFlags: UInt): Int
    fun ClearFlags(ulFlags: UInt): Int
    fun SetStatus(status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff24efa4u, 0xaadeu, 0x4b6bu, 0x898beaa6a20887c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xff24efa4u, 0xaadeu, 0x4b6bu, 0x898beaa6a20887c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDriveImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDriveImpl).GetSubSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsDriveImpl).QueryExtents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsDriveImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsDriveImpl).ClearFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsDriveImpl).SetStatus(a0) } },
            ))
        }
    }
}

private fun abiIVdsDrive2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsDrive2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties2(pDriveProp2: CPointer<*>?): Int = checkHresult(abiIVdsDrive2_3(ptr, pDriveProp2))
    fun GetProperties2(pDriveProp2: CValuesRef<*>?): Int = memScoped { GetProperties2(pDriveProp2?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60b5a730u, 0xaddfu, 0x4436u, 0x8ca75769e2d1ffa4uL)
    }
}

interface IVdsDrive2Impl {
    fun GetProperties2(pDriveProp2: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60b5a730u, 0xaddfu, 0x4436u, 0x8ca75769e2d1ffa4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60b5a730u, 0xaddfu, 0x4436u, 0x8ca75769e2d1ffa4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsDrive2Impl).GetProperties2(a0) } },
            ))
        }
    }
}

private fun abiIVdsHbaPort_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsHbaPort_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsHbaPort(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pHbaPortProp: CPointer<*>?): Int = checkHresult(abiIVdsHbaPort_3(ptr, pHbaPortProp))
    fun GetProperties(pHbaPortProp: CValuesRef<*>?): Int = memScoped { GetProperties(pHbaPortProp?.getPointer(this)) }
    fun SetAllPathStatuses(status: Int): Int = checkHresult(abiIVdsHbaPort_4(ptr, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2abd757fu, 0x2851u, 0x4997u, 0x9a1347d2a885d6cauL)
    }
}

interface IVdsHbaPortImpl {
    fun GetProperties(pHbaPortProp: COpaquePointer?): Int
    fun SetAllPathStatuses(status: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2abd757fu, 0x2851u, 0x4997u, 0x9a1347d2a885d6cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2abd757fu, 0x2851u, 0x4997u, 0x9a1347d2a885d6cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsHbaPortImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsHbaPortImpl).SetAllPathStatuses(a0) } },
            ))
        }
    }
}

private fun abiIVdsHwProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsHwProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsHwProvider_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVdsHwProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QuerySubSystems(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsHwProvider_3(ptr, ppEnum))
    fun QuerySubSystems(ppEnum: CValuesRef<*>?): Int = memScoped { QuerySubSystems(ppEnum?.getPointer(this)) }
    fun Reenumerate(): Int = checkHresult(abiIVdsHwProvider_4(ptr))
    fun Refresh(): Int = checkHresult(abiIVdsHwProvider_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd99bdaaeu, 0xb13au, 0x4178u, 0x9fdbe27f16b4603euL)
    }
}

interface IVdsHwProviderImpl {
    fun QuerySubSystems(ppEnum: COpaquePointer?): Int
    fun Reenumerate(): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd99bdaaeu, 0xb13au, 0x4178u, 0x9fdbe27f16b4603euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd99bdaaeu, 0xb13au, 0x4178u, 0x9fdbe27f16b4603euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderImpl).QuerySubSystems(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderImpl).Reenumerate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderImpl).Refresh() } },
            ))
        }
    }
}

private fun abiIVdsHwProviderPrivate_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IVdsHwProviderPrivate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryIfCreatedLun(pwszDevicePath: CPointer<*>?, pVdsLunInformation: CPointer<*>?, pLunId: CPointer<*>?): Int = checkHresult(abiIVdsHwProviderPrivate_3(ptr, pwszDevicePath, pVdsLunInformation, pLunId))
    fun QueryIfCreatedLun(pwszDevicePath: CValuesRef<*>?, pVdsLunInformation: CValuesRef<*>?, pLunId: CValuesRef<*>?): Int = memScoped { QueryIfCreatedLun(pwszDevicePath?.getPointer(this), pVdsLunInformation?.getPointer(this), pLunId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98f17bf3u, 0x9f33u, 0x4f12u, 0x87148b4075092c2euL)
    }
}

interface IVdsHwProviderPrivateImpl {
    fun QueryIfCreatedLun(pwszDevicePath: COpaquePointer?, pVdsLunInformation: COpaquePointer?, pLunId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98f17bf3u, 0x9f33u, 0x4f12u, 0x87148b4075092c2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98f17bf3u, 0x9f33u, 0x4f12u, 0x87148b4075092c2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderPrivateImpl).QueryIfCreatedLun(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsHwProviderPrivateMpio_3(self: COpaquePointer?, a0: CValue<VDS_HBAPORT_PROP>, a1: Int): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<VDS_HBAPORT_PROP>()), a1) }

open class IVdsHwProviderPrivateMpio(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAllPathStatusesFromHbaPort(hbaPortProp: CValue<VDS_HBAPORT_PROP>, status: Int): Int = checkHresult(abiIVdsHwProviderPrivateMpio_3(ptr, hbaPortProp, status))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x310a7715u, 0xac2bu, 0x4c6fu, 0x98273d742f351676uL)
    }
}

interface IVdsHwProviderPrivateMpioImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x310a7715u, 0xac2bu, 0x4c6fu, 0x98273d742f351676uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x310a7715u, 0xac2bu, 0x4c6fu, 0x98273d742f351676uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIVdsHwProviderStoragePools_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), address(a3))

private fun abiIVdsHwProviderStoragePools_4(self: COpaquePointer?, a0: Int, a1: ULong, a2: CValue<GUID>, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), byValue(a2.getPointer(this), sizeOf<GUID>()), address(a3), address(a4), address(a5)) }

private fun abiIVdsHwProviderStoragePools_5(self: COpaquePointer?, a0: Int, a1: CValue<GUID>, a2: CPointer<*>?, a3: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2), address(a3)) }

open class IVdsHwProviderStoragePools(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryStoragePools(ulFlags: UInt, ullRemainingFreeSpace: ULong, pPoolAttributes: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsHwProviderStoragePools_3(ptr, ulFlags, ullRemainingFreeSpace, pPoolAttributes, ppEnum))
    fun QueryStoragePools(ulFlags: UInt, ullRemainingFreeSpace: ULong, pPoolAttributes: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { QueryStoragePools(ulFlags, ullRemainingFreeSpace, pPoolAttributes?.getPointer(this), ppEnum?.getPointer(this)) }
    fun CreateLunInStoragePool(type: Int, ullSizeInBytes: ULong, StoragePoolId: CValue<GUID>, pwszUnmaskingList: CPointer<*>?, pHints2: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsHwProviderStoragePools_4(ptr, type, ullSizeInBytes, StoragePoolId, pwszUnmaskingList, pHints2, ppAsync))
    fun CreateLunInStoragePool(type: Int, ullSizeInBytes: ULong, StoragePoolId: CValue<GUID>, pwszUnmaskingList: CValuesRef<*>?, pHints2: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreateLunInStoragePool(type, ullSizeInBytes, StoragePoolId, pwszUnmaskingList?.getPointer(this), pHints2?.getPointer(this), ppAsync?.getPointer(this)) }
    fun QueryMaxLunCreateSizeInStoragePool(type: Int, StoragePoolId: CValue<GUID>, pHints2: CPointer<*>?, pullMaxLunSize: CPointer<*>?): Int = checkHresult(abiIVdsHwProviderStoragePools_5(ptr, type, StoragePoolId, pHints2, pullMaxLunSize))
    fun QueryMaxLunCreateSizeInStoragePool(type: Int, StoragePoolId: CValue<GUID>, pHints2: CValuesRef<*>?, pullMaxLunSize: CValuesRef<*>?): Int = memScoped { QueryMaxLunCreateSizeInStoragePool(type, StoragePoolId, pHints2?.getPointer(this), pullMaxLunSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5b5937au, 0xf188u, 0x4c79u, 0xb86c11c920ad11b8uL)
    }
}

interface IVdsHwProviderStoragePoolsImpl {
    fun QueryStoragePools(ulFlags: UInt, ullRemainingFreeSpace: ULong, pPoolAttributes: COpaquePointer?, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5b5937au, 0xf188u, 0x4c79u, 0xb86c11c920ad11b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5b5937au, 0xf188u, 0x4c79u, 0xb86c11c920ad11b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderStoragePoolsImpl).QueryStoragePools(a0, a1, a2, a3) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIVdsHwProviderType_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsHwProviderType(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProviderType(pType: CPointer<*>?): Int = checkHresult(abiIVdsHwProviderType_3(ptr, pType))
    fun GetProviderType(pType: CValuesRef<*>?): Int = memScoped { GetProviderType(pType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e0f5166u, 0x542du, 0x4fc6u, 0x947a012174240b7euL)
    }
}

interface IVdsHwProviderTypeImpl {
    fun GetProviderType(pType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e0f5166u, 0x542du, 0x4fc6u, 0x947a012174240b7euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3e0f5166u, 0x542du, 0x4fc6u, 0x947a012174240b7euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderTypeImpl).GetProviderType(a0) } },
            ))
        }
    }
}

private fun abiIVdsHwProviderType2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsHwProviderType2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProviderType2(pType: CPointer<*>?): Int = checkHresult(abiIVdsHwProviderType2_3(ptr, pType))
    fun GetProviderType2(pType: CValuesRef<*>?): Int = memScoped { GetProviderType2(pType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8190236fu, 0xc4d0u, 0x4e81u, 0x8011d69512fcc984uL)
    }
}

interface IVdsHwProviderType2Impl {
    fun GetProviderType2(pType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8190236fu, 0xc4d0u, 0x4e81u, 0x8011d69512fcc984uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8190236fu, 0xc4d0u, 0x4e81u, 0x8011d69512fcc984uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsHwProviderType2Impl).GetProviderType2(a0) } },
            ))
        }
    }
}

private fun abiIVdsIscsiInitiatorAdapter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiInitiatorAdapter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiInitiatorAdapter_5(self: COpaquePointer?, a0: Int, a1: CValue<GUID>, a2: CValue<GUID>, a3: CValue<GUID>, a4: UInt, a5: Int, a6: Int, a7: Int, a8: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<GUID>()), byValue(a2.getPointer(this), sizeOf<GUID>()), byValue(a3.getPointer(this), sizeOf<GUID>()), a4.toInt(), a5, a6, a7, address(a8)) }

private fun abiIVdsIscsiInitiatorAdapter_6(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IVdsIscsiInitiatorAdapter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pInitiatorAdapterProp: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorAdapter_3(ptr, pInitiatorAdapterProp))
    fun GetProperties(pInitiatorAdapterProp: CValuesRef<*>?): Int = memScoped { GetProperties(pInitiatorAdapterProp?.getPointer(this)) }
    fun QueryInitiatorPortals(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorAdapter_4(ptr, ppEnum))
    fun QueryInitiatorPortals(ppEnum: CValuesRef<*>?): Int = memScoped { QueryInitiatorPortals(ppEnum?.getPointer(this)) }
    fun LoginToTarget(loginType: Int, targetId: CValue<GUID>, targetPortalId: CValue<GUID>, initiatorPortalId: CValue<GUID>, ulLoginFlags: UInt, bHeaderDigest: Int, bDataDigest: Int, authType: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorAdapter_5(ptr, loginType, targetId, targetPortalId, initiatorPortalId, ulLoginFlags, bHeaderDigest, bDataDigest, authType, ppAsync))
    fun LoginToTarget(loginType: Int, targetId: CValue<GUID>, targetPortalId: CValue<GUID>, initiatorPortalId: CValue<GUID>, ulLoginFlags: UInt, bHeaderDigest: Int, bDataDigest: Int, authType: Int, ppAsync: CValuesRef<*>?): Int = memScoped { LoginToTarget(loginType, targetId, targetPortalId, initiatorPortalId, ulLoginFlags, bHeaderDigest, bDataDigest, authType, ppAsync?.getPointer(this)) }
    fun LogoutFromTarget(targetId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorAdapter_6(ptr, targetId, ppAsync))
    fun LogoutFromTarget(targetId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { LogoutFromTarget(targetId, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb07fedd4u, 0x1682u, 0x4440u, 0x9189a39b55194dc5uL)
    }
}

interface IVdsIscsiInitiatorAdapterImpl {
    fun GetProperties(pInitiatorAdapterProp: COpaquePointer?): Int
    fun QueryInitiatorPortals(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb07fedd4u, 0x1682u, 0x4440u, 0x9189a39b55194dc5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb07fedd4u, 0x1682u, 0x4440u, 0x9189a39b55194dc5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiInitiatorAdapterImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiInitiatorAdapterImpl).QueryInitiatorPortals(a0) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIVdsIscsiInitiatorPortal_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiInitiatorPortal_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiInitiatorPortal_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsIscsiInitiatorPortal_6(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsIscsiInitiatorPortal_7(self: COpaquePointer?, a0: CValue<GUID>, a1: ULong, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toLong(), address(a2)) }

open class IVdsIscsiInitiatorPortal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pInitiatorPortalProp: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorPortal_3(ptr, pInitiatorPortalProp))
    fun GetProperties(pInitiatorPortalProp: CValuesRef<*>?): Int = memScoped { GetProperties(pInitiatorPortalProp?.getPointer(this)) }
    fun GetInitiatorAdapter(ppInitiatorAdapter: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorPortal_4(ptr, ppInitiatorAdapter))
    fun GetInitiatorAdapter(ppInitiatorAdapter: CValuesRef<*>?): Int = memScoped { GetInitiatorAdapter(ppInitiatorAdapter?.getPointer(this)) }
    fun SetIpsecTunnelAddress(pTunnelAddress: CPointer<*>?, pDestinationAddress: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorPortal_5(ptr, pTunnelAddress, pDestinationAddress))
    fun SetIpsecTunnelAddress(pTunnelAddress: CValuesRef<*>?, pDestinationAddress: CValuesRef<*>?): Int = memScoped { SetIpsecTunnelAddress(pTunnelAddress?.getPointer(this), pDestinationAddress?.getPointer(this)) }
    fun GetIpsecSecurity(targetPortalId: CValue<GUID>, pullSecurityFlags: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorPortal_6(ptr, targetPortalId, pullSecurityFlags))
    fun GetIpsecSecurity(targetPortalId: CValue<GUID>, pullSecurityFlags: CValuesRef<*>?): Int = memScoped { GetIpsecSecurity(targetPortalId, pullSecurityFlags?.getPointer(this)) }
    fun SetIpsecSecurity(targetPortalId: CValue<GUID>, ullSecurityFlags: ULong, pIpsecKey: CPointer<*>?): Int = checkHresult(abiIVdsIscsiInitiatorPortal_7(ptr, targetPortalId, ullSecurityFlags, pIpsecKey))
    fun SetIpsecSecurity(targetPortalId: CValue<GUID>, ullSecurityFlags: ULong, pIpsecKey: CValuesRef<*>?): Int = memScoped { SetIpsecSecurity(targetPortalId, ullSecurityFlags, pIpsecKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38a0a9abu, 0x7cc8u, 0x4693u, 0xac071f28bd03c3dauL)
    }
}

interface IVdsIscsiInitiatorPortalImpl {
    fun GetProperties(pInitiatorPortalProp: COpaquePointer?): Int
    fun GetInitiatorAdapter(ppInitiatorAdapter: COpaquePointer?): Int
    fun SetIpsecTunnelAddress(pTunnelAddress: COpaquePointer?, pDestinationAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38a0a9abu, 0x7cc8u, 0x4693u, 0xac071f28bd03c3dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38a0a9abu, 0x7cc8u, 0x4693u, 0xac071f28bd03c3dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiInitiatorPortalImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiInitiatorPortalImpl).GetInitiatorAdapter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiInitiatorPortalImpl).SetIpsecTunnelAddress(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIVdsIscsiPortal_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiPortal_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiPortal_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiPortal_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsIscsiPortal_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsIscsiPortal_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsIscsiPortal_9(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), address(a2))

open class IVdsIscsiPortal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pPortalProp: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortal_3(ptr, pPortalProp))
    fun GetProperties(pPortalProp: CValuesRef<*>?): Int = memScoped { GetProperties(pPortalProp?.getPointer(this)) }
    fun GetSubSystem(ppSubSystem: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortal_4(ptr, ppSubSystem))
    fun GetSubSystem(ppSubSystem: CValuesRef<*>?): Int = memScoped { GetSubSystem(ppSubSystem?.getPointer(this)) }
    fun QueryAssociatedPortalGroups(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortal_5(ptr, ppEnum))
    fun QueryAssociatedPortalGroups(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAssociatedPortalGroups(ppEnum?.getPointer(this)) }
    fun SetStatus(status: Int): Int = checkHresult(abiIVdsIscsiPortal_6(ptr, status))
    fun SetIpsecTunnelAddress(pTunnelAddress: CPointer<*>?, pDestinationAddress: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortal_7(ptr, pTunnelAddress, pDestinationAddress))
    fun SetIpsecTunnelAddress(pTunnelAddress: CValuesRef<*>?, pDestinationAddress: CValuesRef<*>?): Int = memScoped { SetIpsecTunnelAddress(pTunnelAddress?.getPointer(this), pDestinationAddress?.getPointer(this)) }
    fun GetIpsecSecurity(pInitiatorPortalAddress: CPointer<*>?, pullSecurityFlags: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortal_8(ptr, pInitiatorPortalAddress, pullSecurityFlags))
    fun GetIpsecSecurity(pInitiatorPortalAddress: CValuesRef<*>?, pullSecurityFlags: CValuesRef<*>?): Int = memScoped { GetIpsecSecurity(pInitiatorPortalAddress?.getPointer(this), pullSecurityFlags?.getPointer(this)) }
    fun SetIpsecSecurity(pInitiatorPortalAddress: CPointer<*>?, ullSecurityFlags: ULong, pIpsecKey: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortal_9(ptr, pInitiatorPortalAddress, ullSecurityFlags, pIpsecKey))
    fun SetIpsecSecurity(pInitiatorPortalAddress: CValuesRef<*>?, ullSecurityFlags: ULong, pIpsecKey: CValuesRef<*>?): Int = memScoped { SetIpsecSecurity(pInitiatorPortalAddress?.getPointer(this), ullSecurityFlags, pIpsecKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fa1499du, 0xec85u, 0x4a8au, 0xa47bff69201fcd34uL)
    }
}

interface IVdsIscsiPortalImpl {
    fun GetProperties(pPortalProp: COpaquePointer?): Int
    fun GetSubSystem(ppSubSystem: COpaquePointer?): Int
    fun QueryAssociatedPortalGroups(ppEnum: COpaquePointer?): Int
    fun SetStatus(status: Int): Int
    fun SetIpsecTunnelAddress(pTunnelAddress: COpaquePointer?, pDestinationAddress: COpaquePointer?): Int
    fun GetIpsecSecurity(pInitiatorPortalAddress: COpaquePointer?, pullSecurityFlags: COpaquePointer?): Int
    fun SetIpsecSecurity(pInitiatorPortalAddress: COpaquePointer?, ullSecurityFlags: ULong, pIpsecKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fa1499du, 0xec85u, 0x4a8au, 0xa47bff69201fcd34uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fa1499du, 0xec85u, 0x4a8au, 0xa47bff69201fcd34uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalImpl).GetSubSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalImpl).QueryAssociatedPortalGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsIscsiPortalImpl).SetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalImpl).SetIpsecTunnelAddress(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalImpl).GetIpsecSecurity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalImpl).SetIpsecSecurity(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsIscsiPortalGroup_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiPortalGroup_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiPortalGroup_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiPortalGroup_6(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsIscsiPortalGroup_7(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsIscsiPortalGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsIscsiPortalGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pPortalGroupProp: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalGroup_3(ptr, pPortalGroupProp))
    fun GetProperties(pPortalGroupProp: CValuesRef<*>?): Int = memScoped { GetProperties(pPortalGroupProp?.getPointer(this)) }
    fun GetTarget(ppTarget: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalGroup_4(ptr, ppTarget))
    fun GetTarget(ppTarget: CValuesRef<*>?): Int = memScoped { GetTarget(ppTarget?.getPointer(this)) }
    fun QueryAssociatedPortals(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalGroup_5(ptr, ppEnum))
    fun QueryAssociatedPortals(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAssociatedPortals(ppEnum?.getPointer(this)) }
    fun AddPortal(portalId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalGroup_6(ptr, portalId, ppAsync))
    fun AddPortal(portalId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { AddPortal(portalId, ppAsync?.getPointer(this)) }
    fun RemovePortal(portalId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalGroup_7(ptr, portalId, ppAsync))
    fun RemovePortal(portalId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { RemovePortal(portalId, ppAsync?.getPointer(this)) }
    fun Delete(ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalGroup_8(ptr, ppAsync))
    fun Delete(ppAsync: CValuesRef<*>?): Int = memScoped { Delete(ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfef5f89du, 0xa3ddu, 0x4b36u, 0xbf28e7dde045c593uL)
    }
}

interface IVdsIscsiPortalGroupImpl {
    fun GetProperties(pPortalGroupProp: COpaquePointer?): Int
    fun GetTarget(ppTarget: COpaquePointer?): Int
    fun QueryAssociatedPortals(ppEnum: COpaquePointer?): Int
    fun Delete(ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfef5f89du, 0xa3ddu, 0x4b36u, 0xbf28e7dde045c593uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfef5f89du, 0xa3ddu, 0x4b36u, 0xbf28e7dde045c593uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalGroupImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalGroupImpl).GetTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalGroupImpl).QueryAssociatedPortals(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalGroupImpl).Delete(a0) } },
            ))
        }
    }
}

private fun abiIVdsIscsiPortalLocal_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

open class IVdsIscsiPortalLocal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetIpsecSecurityLocal(ullSecurityFlags: ULong, pIpsecKey: CPointer<*>?): Int = checkHresult(abiIVdsIscsiPortalLocal_3(ptr, ullSecurityFlags, pIpsecKey))
    fun SetIpsecSecurityLocal(ullSecurityFlags: ULong, pIpsecKey: CValuesRef<*>?): Int = memScoped { SetIpsecSecurityLocal(ullSecurityFlags, pIpsecKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad837c28u, 0x52c1u, 0x421du, 0xbf04fae7da665396uL)
    }
}

interface IVdsIscsiPortalLocalImpl {
    fun SetIpsecSecurityLocal(ullSecurityFlags: ULong, pIpsecKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad837c28u, 0x52c1u, 0x421du, 0xbf04fae7da665396uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad837c28u, 0x52c1u, 0x421du, 0xbf04fae7da665396uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiPortalLocalImpl).SetIpsecSecurityLocal(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsIscsiTarget_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsIscsiTarget_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsIscsiTarget_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsIscsiTarget_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVdsIscsiTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pTargetProp: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_3(ptr, pTargetProp))
    fun GetProperties(pTargetProp: CValuesRef<*>?): Int = memScoped { GetProperties(pTargetProp?.getPointer(this)) }
    fun GetSubSystem(ppSubSystem: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_4(ptr, ppSubSystem))
    fun GetSubSystem(ppSubSystem: CValuesRef<*>?): Int = memScoped { GetSubSystem(ppSubSystem?.getPointer(this)) }
    fun QueryPortalGroups(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_5(ptr, ppEnum))
    fun QueryPortalGroups(ppEnum: CValuesRef<*>?): Int = memScoped { QueryPortalGroups(ppEnum?.getPointer(this)) }
    fun QueryAssociatedLuns(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_6(ptr, ppEnum))
    fun QueryAssociatedLuns(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAssociatedLuns(ppEnum?.getPointer(this)) }
    fun CreatePortalGroup(ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_7(ptr, ppAsync))
    fun CreatePortalGroup(ppAsync: CValuesRef<*>?): Int = memScoped { CreatePortalGroup(ppAsync?.getPointer(this)) }
    fun Delete(ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_8(ptr, ppAsync))
    fun Delete(ppAsync: CValuesRef<*>?): Int = memScoped { Delete(ppAsync?.getPointer(this)) }
    fun SetFriendlyName(pwszFriendlyName: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_9(ptr, pwszFriendlyName))
    fun SetFriendlyName(pwszFriendlyName: CValuesRef<*>?): Int = memScoped { SetFriendlyName(pwszFriendlyName?.getPointer(this)) }
    fun SetSharedSecret(pTargetSharedSecret: CPointer<*>?, pwszInitiatorName: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_10(ptr, pTargetSharedSecret, pwszInitiatorName))
    fun SetSharedSecret(pTargetSharedSecret: CValuesRef<*>?, pwszInitiatorName: CValuesRef<*>?): Int = memScoped { SetSharedSecret(pTargetSharedSecret?.getPointer(this), pwszInitiatorName?.getPointer(this)) }
    fun RememberInitiatorSharedSecret(pwszInitiatorName: CPointer<*>?, pInitiatorSharedSecret: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_11(ptr, pwszInitiatorName, pInitiatorSharedSecret))
    fun RememberInitiatorSharedSecret(pwszInitiatorName: CValuesRef<*>?, pInitiatorSharedSecret: CValuesRef<*>?): Int = memScoped { RememberInitiatorSharedSecret(pwszInitiatorName?.getPointer(this), pInitiatorSharedSecret?.getPointer(this)) }
    fun GetConnectedInitiators(pppwszInitiatorList: CPointer<*>?, plNumberOfInitiators: CPointer<*>?): Int = checkHresult(abiIVdsIscsiTarget_12(ptr, pppwszInitiatorList, plNumberOfInitiators))
    fun GetConnectedInitiators(pppwszInitiatorList: CValuesRef<*>?, plNumberOfInitiators: CValuesRef<*>?): Int = memScoped { GetConnectedInitiators(pppwszInitiatorList?.getPointer(this), plNumberOfInitiators?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa8f5055u, 0x83e5u, 0x4bccu, 0xaa7319851a36a849uL)
    }
}

interface IVdsIscsiTargetImpl {
    fun GetProperties(pTargetProp: COpaquePointer?): Int
    fun GetSubSystem(ppSubSystem: COpaquePointer?): Int
    fun QueryPortalGroups(ppEnum: COpaquePointer?): Int
    fun QueryAssociatedLuns(ppEnum: COpaquePointer?): Int
    fun CreatePortalGroup(ppAsync: COpaquePointer?): Int
    fun Delete(ppAsync: COpaquePointer?): Int
    fun SetFriendlyName(pwszFriendlyName: COpaquePointer?): Int
    fun SetSharedSecret(pTargetSharedSecret: COpaquePointer?, pwszInitiatorName: COpaquePointer?): Int
    fun RememberInitiatorSharedSecret(pwszInitiatorName: COpaquePointer?, pInitiatorSharedSecret: COpaquePointer?): Int
    fun GetConnectedInitiators(pppwszInitiatorList: COpaquePointer?, plNumberOfInitiators: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa8f5055u, 0x83e5u, 0x4bccu, 0xaa7319851a36a849uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa8f5055u, 0x83e5u, 0x4bccu, 0xaa7319851a36a849uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).GetSubSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).QueryPortalGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).QueryAssociatedLuns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).CreatePortalGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).SetFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).SetSharedSecret(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).RememberInitiatorSharedSecret(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsIscsiTargetImpl).GetConnectedInitiators(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsLun_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2, address(a3))

private fun abiIVdsLun_8(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsLun_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_10(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsLun_11(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsLun_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsLun_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiIVdsLun_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsLun_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IVdsLun(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pLunProp: CPointer<*>?): Int = checkHresult(abiIVdsLun_3(ptr, pLunProp))
    fun GetProperties(pLunProp: CValuesRef<*>?): Int = memScoped { GetProperties(pLunProp?.getPointer(this)) }
    fun GetSubSystem(ppSubSystem: CPointer<*>?): Int = checkHresult(abiIVdsLun_4(ptr, ppSubSystem))
    fun GetSubSystem(ppSubSystem: CValuesRef<*>?): Int = memScoped { GetSubSystem(ppSubSystem?.getPointer(this)) }
    fun GetIdentificationData(pLunInfo: CPointer<*>?): Int = checkHresult(abiIVdsLun_5(ptr, pLunInfo))
    fun GetIdentificationData(pLunInfo: CValuesRef<*>?): Int = memScoped { GetIdentificationData(pLunInfo?.getPointer(this)) }
    fun QueryActiveControllers(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsLun_6(ptr, ppEnum))
    fun QueryActiveControllers(ppEnum: CValuesRef<*>?): Int = memScoped { QueryActiveControllers(ppEnum?.getPointer(this)) }
    fun Extend(ullNumberOfBytesToAdd: ULong, pDriveIdArray: CPointer<*>?, lNumberOfDrives: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsLun_7(ptr, ullNumberOfBytesToAdd, pDriveIdArray, lNumberOfDrives, ppAsync))
    fun Extend(ullNumberOfBytesToAdd: ULong, pDriveIdArray: CValuesRef<*>?, lNumberOfDrives: Int, ppAsync: CValuesRef<*>?): Int = memScoped { Extend(ullNumberOfBytesToAdd, pDriveIdArray?.getPointer(this), lNumberOfDrives, ppAsync?.getPointer(this)) }
    fun Shrink(ullNumberOfBytesToRemove: ULong, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsLun_8(ptr, ullNumberOfBytesToRemove, ppAsync))
    fun Shrink(ullNumberOfBytesToRemove: ULong, ppAsync: CValuesRef<*>?): Int = memScoped { Shrink(ullNumberOfBytesToRemove, ppAsync?.getPointer(this)) }
    fun QueryPlexes(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsLun_9(ptr, ppEnum))
    fun QueryPlexes(ppEnum: CValuesRef<*>?): Int = memScoped { QueryPlexes(ppEnum?.getPointer(this)) }
    fun AddPlex(lunId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsLun_10(ptr, lunId, ppAsync))
    fun AddPlex(lunId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { AddPlex(lunId, ppAsync?.getPointer(this)) }
    fun RemovePlex(plexId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsLun_11(ptr, plexId, ppAsync))
    fun RemovePlex(plexId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { RemovePlex(plexId, ppAsync?.getPointer(this)) }
    fun Recover(ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsLun_12(ptr, ppAsync))
    fun Recover(ppAsync: CValuesRef<*>?): Int = memScoped { Recover(ppAsync?.getPointer(this)) }
    fun SetMask(pwszUnmaskingList: CPointer<*>?): Int = checkHresult(abiIVdsLun_13(ptr, pwszUnmaskingList))
    fun SetMask(pwszUnmaskingList: CValuesRef<*>?): Int = memScoped { SetMask(pwszUnmaskingList?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIVdsLun_14(ptr))
    fun AssociateControllers(pActiveControllerIdArray: CPointer<*>?, lNumberOfActiveControllers: Int, pInactiveControllerIdArray: CPointer<*>?, lNumberOfInactiveControllers: Int): Int = checkHresult(abiIVdsLun_15(ptr, pActiveControllerIdArray, lNumberOfActiveControllers, pInactiveControllerIdArray, lNumberOfInactiveControllers))
    fun AssociateControllers(pActiveControllerIdArray: CValuesRef<*>?, lNumberOfActiveControllers: Int, pInactiveControllerIdArray: CValuesRef<*>?, lNumberOfInactiveControllers: Int): Int = memScoped { AssociateControllers(pActiveControllerIdArray?.getPointer(this), lNumberOfActiveControllers, pInactiveControllerIdArray?.getPointer(this), lNumberOfInactiveControllers) }
    fun QueryHints(pHints: CPointer<*>?): Int = checkHresult(abiIVdsLun_16(ptr, pHints))
    fun QueryHints(pHints: CValuesRef<*>?): Int = memScoped { QueryHints(pHints?.getPointer(this)) }
    fun ApplyHints(pHints: CPointer<*>?): Int = checkHresult(abiIVdsLun_17(ptr, pHints))
    fun ApplyHints(pHints: CValuesRef<*>?): Int = memScoped { ApplyHints(pHints?.getPointer(this)) }
    fun SetStatus(status: Int): Int = checkHresult(abiIVdsLun_18(ptr, status))
    fun QueryMaxLunExtendSize(pDriveIdArray: CPointer<*>?, lNumberOfDrives: Int, pullMaxBytesToBeAdded: CPointer<*>?): Int = checkHresult(abiIVdsLun_19(ptr, pDriveIdArray, lNumberOfDrives, pullMaxBytesToBeAdded))
    fun QueryMaxLunExtendSize(pDriveIdArray: CValuesRef<*>?, lNumberOfDrives: Int, pullMaxBytesToBeAdded: CValuesRef<*>?): Int = memScoped { QueryMaxLunExtendSize(pDriveIdArray?.getPointer(this), lNumberOfDrives, pullMaxBytesToBeAdded?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3540a9c7u, 0xe60fu, 0x4111u, 0xa8408bba6c2c83d8uL)
    }
}

interface IVdsLunImpl {
    fun GetProperties(pLunProp: COpaquePointer?): Int
    fun GetSubSystem(ppSubSystem: COpaquePointer?): Int
    fun GetIdentificationData(pLunInfo: COpaquePointer?): Int
    fun QueryActiveControllers(ppEnum: COpaquePointer?): Int
    fun Extend(ullNumberOfBytesToAdd: ULong, pDriveIdArray: COpaquePointer?, lNumberOfDrives: Int, ppAsync: COpaquePointer?): Int
    fun Shrink(ullNumberOfBytesToRemove: ULong, ppAsync: COpaquePointer?): Int
    fun QueryPlexes(ppEnum: COpaquePointer?): Int
    fun Recover(ppAsync: COpaquePointer?): Int
    fun SetMask(pwszUnmaskingList: COpaquePointer?): Int
    fun Delete(): Int
    fun AssociateControllers(pActiveControllerIdArray: COpaquePointer?, lNumberOfActiveControllers: Int, pInactiveControllerIdArray: COpaquePointer?, lNumberOfInactiveControllers: Int): Int
    fun QueryHints(pHints: COpaquePointer?): Int
    fun ApplyHints(pHints: COpaquePointer?): Int
    fun SetStatus(status: Int): Int
    fun QueryMaxLunExtendSize(pDriveIdArray: COpaquePointer?, lNumberOfDrives: Int, pullMaxBytesToBeAdded: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3540a9c7u, 0xe60fu, 0x4111u, 0xa8408bba6c2c83d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3540a9c7u, 0xe60fu, 0x4111u, 0xa8408bba6c2c83d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).GetSubSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).GetIdentificationData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).QueryActiveControllers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).Extend(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).Shrink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).QueryPlexes(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).Recover(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).SetMask(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IVdsLunImpl).AssociateControllers(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).QueryHints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).ApplyHints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsLunImpl).SetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IVdsLunImpl).QueryMaxLunExtendSize(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsLun2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLun2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLun2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryHints2(pHints2: CPointer<*>?): Int = checkHresult(abiIVdsLun2_3(ptr, pHints2))
    fun QueryHints2(pHints2: CValuesRef<*>?): Int = memScoped { QueryHints2(pHints2?.getPointer(this)) }
    fun ApplyHints2(pHints2: CPointer<*>?): Int = checkHresult(abiIVdsLun2_4(ptr, pHints2))
    fun ApplyHints2(pHints2: CValuesRef<*>?): Int = memScoped { ApplyHints2(pHints2?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5b3a735u, 0x9efbu, 0x499au, 0x80714394d9ee6fcbuL)
    }
}

interface IVdsLun2Impl {
    fun QueryHints2(pHints2: COpaquePointer?): Int
    fun ApplyHints2(pHints2: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5b3a735u, 0x9efbu, 0x499au, 0x80714394d9ee6fcbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5b3a735u, 0x9efbu, 0x499au, 0x80714394d9ee6fcbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLun2Impl).QueryHints2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLun2Impl).ApplyHints2(a0) } },
            ))
        }
    }
}

private fun abiIVdsLunControllerPorts_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiIVdsLunControllerPorts_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLunControllerPorts(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AssociateControllerPorts(pActiveControllerPortIdArray: CPointer<*>?, lNumberOfActiveControllerPorts: Int, pInactiveControllerPortIdArray: CPointer<*>?, lNumberOfInactiveControllerPorts: Int): Int = checkHresult(abiIVdsLunControllerPorts_3(ptr, pActiveControllerPortIdArray, lNumberOfActiveControllerPorts, pInactiveControllerPortIdArray, lNumberOfInactiveControllerPorts))
    fun AssociateControllerPorts(pActiveControllerPortIdArray: CValuesRef<*>?, lNumberOfActiveControllerPorts: Int, pInactiveControllerPortIdArray: CValuesRef<*>?, lNumberOfInactiveControllerPorts: Int): Int = memScoped { AssociateControllerPorts(pActiveControllerPortIdArray?.getPointer(this), lNumberOfActiveControllerPorts, pInactiveControllerPortIdArray?.getPointer(this), lNumberOfInactiveControllerPorts) }
    fun QueryActiveControllerPorts(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsLunControllerPorts_4(ptr, ppEnum))
    fun QueryActiveControllerPorts(ppEnum: CValuesRef<*>?): Int = memScoped { QueryActiveControllerPorts(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x451fe266u, 0xda6du, 0x406au, 0xbb6082e534f85aebuL)
    }
}

interface IVdsLunControllerPortsImpl {
    fun AssociateControllerPorts(pActiveControllerPortIdArray: COpaquePointer?, lNumberOfActiveControllerPorts: Int, pInactiveControllerPortIdArray: COpaquePointer?, lNumberOfInactiveControllerPorts: Int): Int
    fun QueryActiveControllerPorts(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x451fe266u, 0xda6du, 0x406au, 0xbb6082e534f85aebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x451fe266u, 0xda6du, 0x406au, 0xbb6082e534f85aebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IVdsLunControllerPortsImpl).AssociateControllerPorts(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunControllerPortsImpl).QueryActiveControllerPorts(a0) } },
            ))
        }
    }
}

private fun abiIVdsLunIscsi_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIVdsLunIscsi_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLunIscsi(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AssociateTargets(pTargetIdArray: CPointer<*>?, lNumberOfTargets: Int): Int = checkHresult(abiIVdsLunIscsi_3(ptr, pTargetIdArray, lNumberOfTargets))
    fun AssociateTargets(pTargetIdArray: CValuesRef<*>?, lNumberOfTargets: Int): Int = memScoped { AssociateTargets(pTargetIdArray?.getPointer(this), lNumberOfTargets) }
    fun QueryAssociatedTargets(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsLunIscsi_4(ptr, ppEnum))
    fun QueryAssociatedTargets(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAssociatedTargets(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7c1e64u, 0xb59bu, 0x45aeu, 0xb86a2c2cc6a42067uL)
    }
}

interface IVdsLunIscsiImpl {
    fun AssociateTargets(pTargetIdArray: COpaquePointer?, lNumberOfTargets: Int): Int
    fun QueryAssociatedTargets(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7c1e64u, 0xb59bu, 0x45aeu, 0xb86a2c2cc6a42067uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7c1e64u, 0xb59bu, 0x45aeu, 0xb86a2c2cc6a42067uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IVdsLunIscsiImpl).AssociateTargets(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunIscsiImpl).QueryAssociatedTargets(a0) } },
            ))
        }
    }
}

private fun abiIVdsLunMpio_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsLunMpio_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVdsLunMpio_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiIVdsLunMpio_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLunMpio(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPathInfo(ppPaths: CPointer<*>?, plNumberOfPaths: CPointer<*>?): Int = checkHresult(abiIVdsLunMpio_3(ptr, ppPaths, plNumberOfPaths))
    fun GetPathInfo(ppPaths: CValuesRef<*>?, plNumberOfPaths: CValuesRef<*>?): Int = memScoped { GetPathInfo(ppPaths?.getPointer(this), plNumberOfPaths?.getPointer(this)) }
    fun GetLoadBalancePolicy(pPolicy: CPointer<*>?, ppPaths: CPointer<*>?, plNumberOfPaths: CPointer<*>?): Int = checkHresult(abiIVdsLunMpio_4(ptr, pPolicy, ppPaths, plNumberOfPaths))
    fun GetLoadBalancePolicy(pPolicy: CValuesRef<*>?, ppPaths: CValuesRef<*>?, plNumberOfPaths: CValuesRef<*>?): Int = memScoped { GetLoadBalancePolicy(pPolicy?.getPointer(this), ppPaths?.getPointer(this), plNumberOfPaths?.getPointer(this)) }
    fun SetLoadBalancePolicy(policy: Int, pPaths: CPointer<*>?, lNumberOfPaths: Int): Int = checkHresult(abiIVdsLunMpio_5(ptr, policy, pPaths, lNumberOfPaths))
    fun SetLoadBalancePolicy(policy: Int, pPaths: CValuesRef<*>?, lNumberOfPaths: Int): Int = memScoped { SetLoadBalancePolicy(policy, pPaths?.getPointer(this), lNumberOfPaths) }
    fun GetSupportedLbPolicies(pulLbFlags: CPointer<*>?): Int = checkHresult(abiIVdsLunMpio_6(ptr, pulLbFlags))
    fun GetSupportedLbPolicies(pulLbFlags: CValuesRef<*>?): Int = memScoped { GetSupportedLbPolicies(pulLbFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c5fbae3u, 0x333au, 0x48a1u, 0xa98233c15788cde3uL)
    }
}

interface IVdsLunMpioImpl {
    fun GetPathInfo(ppPaths: COpaquePointer?, plNumberOfPaths: COpaquePointer?): Int
    fun GetLoadBalancePolicy(pPolicy: COpaquePointer?, ppPaths: COpaquePointer?, plNumberOfPaths: COpaquePointer?): Int
    fun SetLoadBalancePolicy(policy: Int, pPaths: COpaquePointer?, lNumberOfPaths: Int): Int
    fun GetSupportedLbPolicies(pulLbFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c5fbae3u, 0x333au, 0x48a1u, 0xa98233c15788cde3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c5fbae3u, 0x333au, 0x48a1u, 0xa98233c15788cde3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsLunMpioImpl).GetPathInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVdsLunMpioImpl).GetLoadBalancePolicy(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IVdsLunMpioImpl).SetLoadBalancePolicy(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunMpioImpl).GetSupportedLbPolicies(a0) } },
            ))
        }
    }
}

private fun abiIVdsLunNaming_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLunNaming(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFriendlyName(pwszFriendlyName: CPointer<*>?): Int = checkHresult(abiIVdsLunNaming_3(ptr, pwszFriendlyName))
    fun SetFriendlyName(pwszFriendlyName: CValuesRef<*>?): Int = memScoped { SetFriendlyName(pwszFriendlyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x907504cbu, 0x6b4eu, 0x4d88u, 0xa34d17ba661fbb06uL)
    }
}

interface IVdsLunNamingImpl {
    fun SetFriendlyName(pwszFriendlyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x907504cbu, 0x6b4eu, 0x4d88u, 0xa34d17ba661fbb06uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x907504cbu, 0x6b4eu, 0x4d88u, 0xa34d17ba661fbb06uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunNamingImpl).SetFriendlyName(a0) } },
            ))
        }
    }
}

private fun abiIVdsLunNumber_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLunNumber(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLunNumber(pulLunNumber: CPointer<*>?): Int = checkHresult(abiIVdsLunNumber_3(ptr, pulLunNumber))
    fun GetLunNumber(pulLunNumber: CValuesRef<*>?): Int = memScoped { GetLunNumber(pulLunNumber?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3f95e46u, 0x54b3u, 0x41f9u, 0xb6780f1871443a08uL)
    }
}

interface IVdsLunNumberImpl {
    fun GetLunNumber(pulLunNumber: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3f95e46u, 0x54b3u, 0x41f9u, 0xb6780f1871443a08uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3f95e46u, 0x54b3u, 0x41f9u, 0xb6780f1871443a08uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunNumberImpl).GetLunNumber(a0) } },
            ))
        }
    }
}

private fun abiIVdsLunPlex_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLunPlex_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLunPlex_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsLunPlex_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsLunPlex_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsLunPlex(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pPlexProp: CPointer<*>?): Int = checkHresult(abiIVdsLunPlex_3(ptr, pPlexProp))
    fun GetProperties(pPlexProp: CValuesRef<*>?): Int = memScoped { GetProperties(pPlexProp?.getPointer(this)) }
    fun GetLun(ppLun: CPointer<*>?): Int = checkHresult(abiIVdsLunPlex_4(ptr, ppLun))
    fun GetLun(ppLun: CValuesRef<*>?): Int = memScoped { GetLun(ppLun?.getPointer(this)) }
    fun QueryExtents(ppExtentArray: CPointer<*>?, plNumberOfExtents: CPointer<*>?): Int = checkHresult(abiIVdsLunPlex_5(ptr, ppExtentArray, plNumberOfExtents))
    fun QueryExtents(ppExtentArray: CValuesRef<*>?, plNumberOfExtents: CValuesRef<*>?): Int = memScoped { QueryExtents(ppExtentArray?.getPointer(this), plNumberOfExtents?.getPointer(this)) }
    fun QueryHints(pHints: CPointer<*>?): Int = checkHresult(abiIVdsLunPlex_6(ptr, pHints))
    fun QueryHints(pHints: CValuesRef<*>?): Int = memScoped { QueryHints(pHints?.getPointer(this)) }
    fun ApplyHints(pHints: CPointer<*>?): Int = checkHresult(abiIVdsLunPlex_7(ptr, pHints))
    fun ApplyHints(pHints: CValuesRef<*>?): Int = memScoped { ApplyHints(pHints?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee1a790u, 0x5d2eu, 0x4abbu, 0x8c99c481e8be2138uL)
    }
}

interface IVdsLunPlexImpl {
    fun GetProperties(pPlexProp: COpaquePointer?): Int
    fun GetLun(ppLun: COpaquePointer?): Int
    fun QueryExtents(ppExtentArray: COpaquePointer?, plNumberOfExtents: COpaquePointer?): Int
    fun QueryHints(pHints: COpaquePointer?): Int
    fun ApplyHints(pHints: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee1a790u, 0x5d2eu, 0x4abbu, 0x8c99c481e8be2138uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee1a790u, 0x5d2eu, 0x4abbu, 0x8c99c481e8be2138uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunPlexImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunPlexImpl).GetLun(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsLunPlexImpl).QueryExtents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunPlexImpl).QueryHints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsLunPlexImpl).ApplyHints(a0) } },
            ))
        }
    }
}

private fun abiIVdsMaintenance_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsMaintenance_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsMaintenance_5(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IVdsMaintenance(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartMaintenance(operation0: Int): Int = checkHresult(abiIVdsMaintenance_3(ptr, operation0))
    fun StopMaintenance(operation0: Int): Int = checkHresult(abiIVdsMaintenance_4(ptr, operation0))
    fun PulseMaintenance(operation0: Int, ulCount: UInt): Int = checkHresult(abiIVdsMaintenance_5(ptr, operation0, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaebeef3u, 0x8523u, 0x47edu, 0xa2b905cecce2a1aeuL)
    }
}

interface IVdsMaintenanceImpl {
    fun StartMaintenance(operation0: Int): Int
    fun StopMaintenance(operation0: Int): Int
    fun PulseMaintenance(operation0: Int, ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaebeef3u, 0x8523u, 0x47edu, 0xa2b905cecce2a1aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdaebeef3u, 0x8523u, 0x47edu, 0xa2b905cecce2a1aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsMaintenanceImpl).StartMaintenance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsMaintenanceImpl).StopMaintenance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IVdsMaintenanceImpl).PulseMaintenance(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsOpenVDisk_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3.toInt(), address(a4))

private fun abiIVdsOpenVDisk_4(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIVdsOpenVDisk_5(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIVdsOpenVDisk_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIVdsOpenVDisk_7(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIVdsOpenVDisk_8(self: COpaquePointer?, a0: Int, a1: ULong, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), address(a2))

open class IVdsOpenVDisk(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Attach(pStringSecurityDescriptor: CPointer<*>?, Flags: Int, ProviderSpecificFlags: UInt, TimeoutInMs: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsOpenVDisk_3(ptr, pStringSecurityDescriptor, Flags, ProviderSpecificFlags, TimeoutInMs, ppAsync))
    fun Attach(pStringSecurityDescriptor: CValuesRef<*>?, Flags: Int, ProviderSpecificFlags: UInt, TimeoutInMs: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { Attach(pStringSecurityDescriptor?.getPointer(this), Flags, ProviderSpecificFlags, TimeoutInMs, ppAsync?.getPointer(this)) }
    fun Detach(Flags: Int, ProviderSpecificFlags: UInt): Int = checkHresult(abiIVdsOpenVDisk_4(ptr, Flags, ProviderSpecificFlags))
    fun DetachAndDelete(Flags: Int, ProviderSpecificFlags: UInt): Int = checkHresult(abiIVdsOpenVDisk_5(ptr, Flags, ProviderSpecificFlags))
    fun Compact(Flags: Int, Reserved: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsOpenVDisk_6(ptr, Flags, Reserved, ppAsync))
    fun Compact(Flags: Int, Reserved: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { Compact(Flags, Reserved, ppAsync?.getPointer(this)) }
    fun Merge(Flags: Int, MergeDepth: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsOpenVDisk_7(ptr, Flags, MergeDepth, ppAsync))
    fun Merge(Flags: Int, MergeDepth: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { Merge(Flags, MergeDepth, ppAsync?.getPointer(this)) }
    fun Expand(Flags: Int, NewSize: ULong, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsOpenVDisk_8(ptr, Flags, NewSize, ppAsync))
    fun Expand(Flags: Int, NewSize: ULong, ppAsync: CValuesRef<*>?): Int = memScoped { Expand(Flags, NewSize, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75c8f324u, 0xf715u, 0x4fe3u, 0xa28ef9011b61a4a1uL)
    }
}

interface IVdsOpenVDiskImpl {
    fun Attach(pStringSecurityDescriptor: COpaquePointer?, Flags: Int, ProviderSpecificFlags: UInt, TimeoutInMs: UInt, ppAsync: COpaquePointer?): Int
    fun Detach(Flags: Int, ProviderSpecificFlags: UInt): Int
    fun DetachAndDelete(Flags: Int, ProviderSpecificFlags: UInt): Int
    fun Compact(Flags: Int, Reserved: UInt, ppAsync: COpaquePointer?): Int
    fun Merge(Flags: Int, MergeDepth: UInt, ppAsync: COpaquePointer?): Int
    fun Expand(Flags: Int, NewSize: ULong, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75c8f324u, 0xf715u, 0x4fe3u, 0xa28ef9011b61a4a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75c8f324u, 0xf715u, 0x4fe3u, 0xa28ef9011b61a4a1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVdsOpenVDiskImpl).Attach(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IVdsOpenVDiskImpl).Detach(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IVdsOpenVDiskImpl).DetachAndDelete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVdsOpenVDiskImpl).Compact(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVdsOpenVDiskImpl).Merge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IVdsOpenVDiskImpl).Expand(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsPack_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsPack_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsPack_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsPack_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsPack_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, a3.toInt(), address(a4))

private fun abiIVdsPack_8(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: Int): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, a2) }

private fun abiIVdsPack_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<GUID>, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<GUID>()), a3, a4, address(a5), address(a6)) }

private fun abiIVdsPack_10(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>, a2: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2)) }

private fun abiIVdsPack_11(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIVdsPack_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsPack(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pPackProp: CPointer<*>?): Int = checkHresult(abiIVdsPack_3(ptr, pPackProp))
    fun GetProperties(pPackProp: CValuesRef<*>?): Int = memScoped { GetProperties(pPackProp?.getPointer(this)) }
    fun GetProvider(ppProvider: CPointer<*>?): Int = checkHresult(abiIVdsPack_4(ptr, ppProvider))
    fun GetProvider(ppProvider: CValuesRef<*>?): Int = memScoped { GetProvider(ppProvider?.getPointer(this)) }
    fun QueryVolumes(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsPack_5(ptr, ppEnum))
    fun QueryVolumes(ppEnum: CValuesRef<*>?): Int = memScoped { QueryVolumes(ppEnum?.getPointer(this)) }
    fun QueryDisks(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsPack_6(ptr, ppEnum))
    fun QueryDisks(ppEnum: CValuesRef<*>?): Int = memScoped { QueryDisks(ppEnum?.getPointer(this)) }
    fun CreateVolume(type: Int, pInputDiskArray: CPointer<*>?, lNumberOfDisks: Int, ulStripeSize: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsPack_7(ptr, type, pInputDiskArray, lNumberOfDisks, ulStripeSize, ppAsync))
    fun CreateVolume(type: Int, pInputDiskArray: CValuesRef<*>?, lNumberOfDisks: Int, ulStripeSize: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { CreateVolume(type, pInputDiskArray?.getPointer(this), lNumberOfDisks, ulStripeSize, ppAsync?.getPointer(this)) }
    fun AddDisk(DiskId: CValue<GUID>, PartitionStyle: Int, bAsHotSpare: Int): Int = checkHresult(abiIVdsPack_8(ptr, DiskId, PartitionStyle, bAsHotSpare))
    fun MigrateDisks(pDiskArray: CPointer<*>?, lNumberOfDisks: Int, TargetPack: CValue<GUID>, bForce: Int, bQueryOnly: Int, pResults: CPointer<*>?, pbRebootNeeded: CPointer<*>?): Int = checkHresult(abiIVdsPack_9(ptr, pDiskArray, lNumberOfDisks, TargetPack, bForce, bQueryOnly, pResults, pbRebootNeeded))
    fun MigrateDisks(pDiskArray: CValuesRef<*>?, lNumberOfDisks: Int, TargetPack: CValue<GUID>, bForce: Int, bQueryOnly: Int, pResults: CValuesRef<*>?, pbRebootNeeded: CValuesRef<*>?): Int = memScoped { MigrateDisks(pDiskArray?.getPointer(this), lNumberOfDisks, TargetPack, bForce, bQueryOnly, pResults?.getPointer(this), pbRebootNeeded?.getPointer(this)) }
    fun ReplaceDisk(OldDiskId: CValue<GUID>, NewDiskId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsPack_10(ptr, OldDiskId, NewDiskId, ppAsync))
    fun ReplaceDisk(OldDiskId: CValue<GUID>, NewDiskId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { ReplaceDisk(OldDiskId, NewDiskId, ppAsync?.getPointer(this)) }
    fun RemoveMissingDisk(DiskId: CValue<GUID>): Int = checkHresult(abiIVdsPack_11(ptr, DiskId))
    fun Recover(ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsPack_12(ptr, ppAsync))
    fun Recover(ppAsync: CValuesRef<*>?): Int = memScoped { Recover(ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b69d7f5u, 0x9d94u, 0x4648u, 0x91ca79939ba263bfuL)
    }
}

interface IVdsPackImpl {
    fun GetProperties(pPackProp: COpaquePointer?): Int
    fun GetProvider(ppProvider: COpaquePointer?): Int
    fun QueryVolumes(ppEnum: COpaquePointer?): Int
    fun QueryDisks(ppEnum: COpaquePointer?): Int
    fun CreateVolume(type: Int, pInputDiskArray: COpaquePointer?, lNumberOfDisks: Int, ulStripeSize: UInt, ppAsync: COpaquePointer?): Int
    fun Recover(ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b69d7f5u, 0x9d94u, 0x4648u, 0x91ca79939ba263bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b69d7f5u, 0x9d94u, 0x4648u, 0x91ca79939ba263bfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsPackImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsPackImpl).GetProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsPackImpl).QueryVolumes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsPackImpl).QueryDisks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVdsPackImpl).CreateVolume(a0, a1, a2, a3, a4) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsPackImpl).Recover(a0) } },
            ))
        }
    }
}

private fun abiIVdsPack2_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, a3.toInt(), a4.toInt(), address(a5))

open class IVdsPack2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateVolume2(type: Int, pInputDiskArray: CPointer<*>?, lNumberOfDisks: Int, ulStripeSize: UInt, ulAlign: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsPack2_3(ptr, type, pInputDiskArray, lNumberOfDisks, ulStripeSize, ulAlign, ppAsync))
    fun CreateVolume2(type: Int, pInputDiskArray: CValuesRef<*>?, lNumberOfDisks: Int, ulStripeSize: UInt, ulAlign: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { CreateVolume2(type, pInputDiskArray?.getPointer(this), lNumberOfDisks, ulStripeSize, ulAlign, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13b50bffu, 0x290au, 0x47ddu, 0x8558b7c58db1a71auL)
    }
}

interface IVdsPack2Impl {
    fun CreateVolume2(type: Int, pInputDiskArray: COpaquePointer?, lNumberOfDisks: Int, ulStripeSize: UInt, ulAlign: UInt, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13b50bffu, 0x290au, 0x47ddu, 0x8558b7c58db1a71auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13b50bffu, 0x290au, 0x47ddu, 0x8558b7c58db1a71auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IVdsPack2Impl).CreateVolume2(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIVdsProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pProviderProp: CPointer<*>?): Int = checkHresult(abiIVdsProvider_3(ptr, pProviderProp))
    fun GetProperties(pProviderProp: CValuesRef<*>?): Int = memScoped { GetProperties(pProviderProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10c5e575u, 0x7984u, 0x4e81u, 0xa56b431f5f92ae42uL)
    }
}

interface IVdsProviderImpl {
    fun GetProperties(pProviderProp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10c5e575u, 0x7984u, 0x4e81u, 0xa56b431f5f92ae42uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10c5e575u, 0x7984u, 0x4e81u, 0xa56b431f5f92ae42uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsProviderImpl).GetProperties(a0) } },
            ))
        }
    }
}

private fun abiIVdsProviderPrivate_3(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2)) }

private fun abiIVdsProviderPrivate_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsProviderPrivate_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsProviderPrivate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObject(ObjectId: CValue<GUID>, type: Int, ppObjectUnk: CPointer<*>?): Int = checkHresult(abiIVdsProviderPrivate_3(ptr, ObjectId, type, ppObjectUnk))
    fun GetObject(ObjectId: CValue<GUID>, type: Int, ppObjectUnk: CValuesRef<*>?): Int = memScoped { GetObject(ObjectId, type, ppObjectUnk?.getPointer(this)) }
    fun OnLoad(pwszMachineName: CPointer<*>?, pCallbackObject: CPointer<*>?): Int = checkHresult(abiIVdsProviderPrivate_4(ptr, pwszMachineName, pCallbackObject))
    fun OnLoad(pwszMachineName: CValuesRef<*>?, pCallbackObject: CValuesRef<*>?): Int = memScoped { OnLoad(pwszMachineName?.getPointer(this), pCallbackObject?.getPointer(this)) }
    fun OnUnload(bForceUnload: Int): Int = checkHresult(abiIVdsProviderPrivate_5(ptr, bForceUnload))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f3cd41u, 0xb7e8u, 0x48ffu, 0x94729dff018aa292uL)
    }
}

interface IVdsProviderPrivateImpl {
    fun OnLoad(pwszMachineName: COpaquePointer?, pCallbackObject: COpaquePointer?): Int
    fun OnUnload(bForceUnload: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11f3cd41u, 0xb7e8u, 0x48ffu, 0x94729dff018aa292uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11f3cd41u, 0xb7e8u, 0x48ffu, 0x94729dff018aa292uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsProviderPrivateImpl).OnLoad(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsProviderPrivateImpl).OnUnload(a0) } },
            ))
        }
    }
}

private fun abiIVdsProviderSupport_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsProviderSupport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVersionSupport(ulVersionSupport: CPointer<*>?): Int = checkHresult(abiIVdsProviderSupport_3(ptr, ulVersionSupport))
    fun GetVersionSupport(ulVersionSupport: CValuesRef<*>?): Int = memScoped { GetVersionSupport(ulVersionSupport?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1732be13u, 0xe8f9u, 0x4a03u, 0xbfbc5f616aa66ce1uL)
    }
}

interface IVdsProviderSupportImpl {
    fun GetVersionSupport(ulVersionSupport: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1732be13u, 0xe8f9u, 0x4a03u, 0xbfbc5f616aa66ce1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1732be13u, 0xe8f9u, 0x4a03u, 0xbfbc5f616aa66ce1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsProviderSupportImpl).GetVersionSupport(a0) } },
            ))
        }
    }
}

private fun abiIVdsRemovable_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsRemovable_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVdsRemovable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryMedia(): Int = checkHresult(abiIVdsRemovable_3(ptr))
    fun Eject(): Int = checkHresult(abiIVdsRemovable_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x316560bu, 0x5db4u, 0x4ed9u, 0xbbb5213436ddc0d9uL)
    }
}

interface IVdsRemovableImpl {
    fun QueryMedia(): Int
    fun Eject(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x316560bu, 0x5db4u, 0x4ed9u, 0xbbb5213436ddc0d9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x316560bu, 0x5db4u, 0x4ed9u, 0xbbb5213436ddc0d9uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsRemovableImpl).QueryMedia() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsRemovableImpl).Eject() } },
            ))
        }
    }
}

private fun abiIVdsService_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsService_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsService_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsService_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVdsService_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsService_9(self: COpaquePointer?, a0: CValue<GUID>, a1: Int, a2: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1, address(a2)) }

private fun abiIVdsService_10(self: COpaquePointer?, a0: UShort, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIVdsService_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsService_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsService_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsService_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsService_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsService_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVdsService_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsService_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVdsService_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IVdsService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsServiceReady(): Int = checkHresult(abiIVdsService_3(ptr))
    fun WaitForServiceReady(): Int = checkHresult(abiIVdsService_4(ptr))
    fun GetProperties(pServiceProp: CPointer<*>?): Int = checkHresult(abiIVdsService_5(ptr, pServiceProp))
    fun GetProperties(pServiceProp: CValuesRef<*>?): Int = memScoped { GetProperties(pServiceProp?.getPointer(this)) }
    fun QueryProviders(masks: UInt, ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsService_6(ptr, masks, ppEnum))
    fun QueryProviders(masks: UInt, ppEnum: CValuesRef<*>?): Int = memScoped { QueryProviders(masks, ppEnum?.getPointer(this)) }
    fun QueryMaskedDisks(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsService_7(ptr, ppEnum))
    fun QueryMaskedDisks(ppEnum: CValuesRef<*>?): Int = memScoped { QueryMaskedDisks(ppEnum?.getPointer(this)) }
    fun QueryUnallocatedDisks(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsService_8(ptr, ppEnum))
    fun QueryUnallocatedDisks(ppEnum: CValuesRef<*>?): Int = memScoped { QueryUnallocatedDisks(ppEnum?.getPointer(this)) }
    fun GetObject(ObjectId: CValue<GUID>, type: Int, ppObjectUnk: CPointer<*>?): Int = checkHresult(abiIVdsService_9(ptr, ObjectId, type, ppObjectUnk))
    fun GetObject(ObjectId: CValue<GUID>, type: Int, ppObjectUnk: CValuesRef<*>?): Int = memScoped { GetObject(ObjectId, type, ppObjectUnk?.getPointer(this)) }
    fun QueryDriveLetters(wcFirstLetter: UShort, count: UInt, pDriveLetterPropArray: CPointer<*>?): Int = checkHresult(abiIVdsService_10(ptr, wcFirstLetter, count, pDriveLetterPropArray))
    fun QueryDriveLetters(wcFirstLetter: UShort, count: UInt, pDriveLetterPropArray: CValuesRef<*>?): Int = memScoped { QueryDriveLetters(wcFirstLetter, count, pDriveLetterPropArray?.getPointer(this)) }
    fun QueryFileSystemTypes(ppFileSystemTypeProps: CPointer<*>?, plNumberOfFileSystems: CPointer<*>?): Int = checkHresult(abiIVdsService_11(ptr, ppFileSystemTypeProps, plNumberOfFileSystems))
    fun QueryFileSystemTypes(ppFileSystemTypeProps: CValuesRef<*>?, plNumberOfFileSystems: CValuesRef<*>?): Int = memScoped { QueryFileSystemTypes(ppFileSystemTypeProps?.getPointer(this), plNumberOfFileSystems?.getPointer(this)) }
    fun Reenumerate(): Int = checkHresult(abiIVdsService_12(ptr))
    fun Refresh(): Int = checkHresult(abiIVdsService_13(ptr))
    fun CleanupObsoleteMountPoints(): Int = checkHresult(abiIVdsService_14(ptr))
    fun Advise(pSink: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiIVdsService_15(ptr, pSink, pdwCookie))
    fun Advise(pSink: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { Advise(pSink?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun Unadvise(dwCookie: UInt): Int = checkHresult(abiIVdsService_16(ptr, dwCookie))
    fun Reboot(): Int = checkHresult(abiIVdsService_17(ptr))
    fun SetFlags(ulFlags: UInt): Int = checkHresult(abiIVdsService_18(ptr, ulFlags))
    fun ClearFlags(ulFlags: UInt): Int = checkHresult(abiIVdsService_19(ptr, ulFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x818a8efu, 0x9ba9u, 0x40d8u, 0xa6f9e22833cc771euL)
    }
}

interface IVdsServiceImpl {
    fun IsServiceReady(): Int
    fun WaitForServiceReady(): Int
    fun GetProperties(pServiceProp: COpaquePointer?): Int
    fun QueryProviders(masks: UInt, ppEnum: COpaquePointer?): Int
    fun QueryMaskedDisks(ppEnum: COpaquePointer?): Int
    fun QueryUnallocatedDisks(ppEnum: COpaquePointer?): Int
    fun QueryDriveLetters(wcFirstLetter: UShort, count: UInt, pDriveLetterPropArray: COpaquePointer?): Int
    fun QueryFileSystemTypes(ppFileSystemTypeProps: COpaquePointer?, plNumberOfFileSystems: COpaquePointer?): Int
    fun Reenumerate(): Int
    fun Refresh(): Int
    fun CleanupObsoleteMountPoints(): Int
    fun Advise(pSink: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun Unadvise(dwCookie: UInt): Int
    fun Reboot(): Int
    fun SetFlags(ulFlags: UInt): Int
    fun ClearFlags(ulFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x818a8efu, 0x9ba9u, 0x40d8u, 0xa6f9e22833cc771euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x818a8efu, 0x9ba9u, 0x40d8u, 0xa6f9e22833cc771euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).IsServiceReady() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).WaitForServiceReady() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).QueryProviders(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).QueryMaskedDisks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).QueryUnallocatedDisks(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).QueryDriveLetters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).QueryFileSystemTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).Reenumerate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).Refresh() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).CleanupObsoleteMountPoints() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsServiceImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsServiceImpl).Reboot() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsServiceImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsServiceImpl).ClearFlags(a0) } },
            ))
        }
    }
}

private fun abiIVdsServiceHba_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsServiceHba(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryHbaPorts(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsServiceHba_3(ptr, ppEnum))
    fun QueryHbaPorts(ppEnum: CValuesRef<*>?): Int = memScoped { QueryHbaPorts(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac13689u, 0x3134u, 0x47c6u, 0xa17c4669216801beuL)
    }
}

interface IVdsServiceHbaImpl {
    fun QueryHbaPorts(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac13689u, 0x3134u, 0x47c6u, 0xa17c4669216801beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xac13689u, 0x3134u, 0x47c6u, 0xa17c4669216801beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceHbaImpl).QueryHbaPorts(a0) } },
            ))
        }
    }
}

private fun abiIVdsServiceInitialization_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsServiceInitialization(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pwszMachineName: CPointer<*>?): Int = checkHresult(abiIVdsServiceInitialization_3(ptr, pwszMachineName))
    fun Initialize(pwszMachineName: CValuesRef<*>?): Int = memScoped { Initialize(pwszMachineName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4afc3636u, 0xdb01u, 0x4052u, 0x80c303bbcb8d3c69uL)
    }
}

interface IVdsServiceInitializationImpl {
    fun Initialize(pwszMachineName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4afc3636u, 0xdb01u, 0x4052u, 0x80c303bbcb8d3c69uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4afc3636u, 0xdb01u, 0x4052u, 0x80c303bbcb8d3c69uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceInitializationImpl).Initialize(a0) } },
            ))
        }
    }
}

private fun abiIVdsServiceIscsi_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsServiceIscsi_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsServiceIscsi_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsServiceIscsi_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsServiceIscsi_7(self: COpaquePointer?, a0: CValue<GUID>, a1: ULong, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toLong(), address(a2)) }

private fun abiIVdsServiceIscsi_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIVdsServiceIscsi_9(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IVdsServiceIscsi(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInitiatorName(ppwszIscsiName: CPointer<*>?): Int = checkHresult(abiIVdsServiceIscsi_3(ptr, ppwszIscsiName))
    fun GetInitiatorName(ppwszIscsiName: CValuesRef<*>?): Int = memScoped { GetInitiatorName(ppwszIscsiName?.getPointer(this)) }
    fun QueryInitiatorAdapters(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsServiceIscsi_4(ptr, ppEnum))
    fun QueryInitiatorAdapters(ppEnum: CValuesRef<*>?): Int = memScoped { QueryInitiatorAdapters(ppEnum?.getPointer(this)) }
    fun SetIpsecGroupPresharedKey(pIpsecKey: CPointer<*>?): Int = checkHresult(abiIVdsServiceIscsi_5(ptr, pIpsecKey))
    fun SetIpsecGroupPresharedKey(pIpsecKey: CValuesRef<*>?): Int = memScoped { SetIpsecGroupPresharedKey(pIpsecKey?.getPointer(this)) }
    fun SetAllIpsecTunnelAddresses(pTunnelAddress: CPointer<*>?, pDestinationAddress: CPointer<*>?): Int = checkHresult(abiIVdsServiceIscsi_6(ptr, pTunnelAddress, pDestinationAddress))
    fun SetAllIpsecTunnelAddresses(pTunnelAddress: CValuesRef<*>?, pDestinationAddress: CValuesRef<*>?): Int = memScoped { SetAllIpsecTunnelAddresses(pTunnelAddress?.getPointer(this), pDestinationAddress?.getPointer(this)) }
    fun SetAllIpsecSecurity(targetPortalId: CValue<GUID>, ullSecurityFlags: ULong, pIpsecKey: CPointer<*>?): Int = checkHresult(abiIVdsServiceIscsi_7(ptr, targetPortalId, ullSecurityFlags, pIpsecKey))
    fun SetAllIpsecSecurity(targetPortalId: CValue<GUID>, ullSecurityFlags: ULong, pIpsecKey: CValuesRef<*>?): Int = memScoped { SetAllIpsecSecurity(targetPortalId, ullSecurityFlags, pIpsecKey?.getPointer(this)) }
    fun SetInitiatorSharedSecret(pInitiatorSharedSecret: CPointer<*>?, targetId: CValue<GUID>): Int = checkHresult(abiIVdsServiceIscsi_8(ptr, pInitiatorSharedSecret, targetId))
    fun SetInitiatorSharedSecret(pInitiatorSharedSecret: CValuesRef<*>?, targetId: CValue<GUID>): Int = memScoped { SetInitiatorSharedSecret(pInitiatorSharedSecret?.getPointer(this), targetId) }
    fun RememberTargetSharedSecret(targetId: CValue<GUID>, pTargetSharedSecret: CPointer<*>?): Int = checkHresult(abiIVdsServiceIscsi_9(ptr, targetId, pTargetSharedSecret))
    fun RememberTargetSharedSecret(targetId: CValue<GUID>, pTargetSharedSecret: CValuesRef<*>?): Int = memScoped { RememberTargetSharedSecret(targetId, pTargetSharedSecret?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14fbe036u, 0x3ed7u, 0x4e10u, 0x90e9a5ff991aff01uL)
    }
}

interface IVdsServiceIscsiImpl {
    fun GetInitiatorName(ppwszIscsiName: COpaquePointer?): Int
    fun QueryInitiatorAdapters(ppEnum: COpaquePointer?): Int
    fun SetIpsecGroupPresharedKey(pIpsecKey: COpaquePointer?): Int
    fun SetAllIpsecTunnelAddresses(pTunnelAddress: COpaquePointer?, pDestinationAddress: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14fbe036u, 0x3ed7u, 0x4e10u, 0x90e9a5ff991aff01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14fbe036u, 0x3ed7u, 0x4e10u, 0x90e9a5ff991aff01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceIscsiImpl).GetInitiatorName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceIscsiImpl).QueryInitiatorAdapters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceIscsiImpl).SetIpsecGroupPresharedKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceIscsiImpl).SetAllIpsecTunnelAddresses(a0, a1) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIVdsServiceLoader_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVdsServiceLoader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadService(pwszMachineName: CPointer<*>?, ppService: CPointer<*>?): Int = checkHresult(abiIVdsServiceLoader_3(ptr, pwszMachineName, ppService))
    fun LoadService(pwszMachineName: CValuesRef<*>?, ppService: CValuesRef<*>?): Int = memScoped { LoadService(pwszMachineName?.getPointer(this), ppService?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0393303u, 0x90d4u, 0x4a97u, 0xab71e9b671ee2729uL)
    }
}

interface IVdsServiceLoaderImpl {
    fun LoadService(pwszMachineName: COpaquePointer?, ppService: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0393303u, 0x90d4u, 0x4a97u, 0xab71e9b671ee2729uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0393303u, 0x90d4u, 0x4a97u, 0xab71e9b671ee2729uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceLoaderImpl).LoadService(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsServiceSAN_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsServiceSAN_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IVdsServiceSAN(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSANPolicy(pSanPolicy: CPointer<*>?): Int = checkHresult(abiIVdsServiceSAN_3(ptr, pSanPolicy))
    fun GetSANPolicy(pSanPolicy: CValuesRef<*>?): Int = memScoped { GetSANPolicy(pSanPolicy?.getPointer(this)) }
    fun SetSANPolicy(SanPolicy: Int): Int = checkHresult(abiIVdsServiceSAN_4(ptr, SanPolicy))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc5d23e8u, 0xa88bu, 0x41a5u, 0x8de02d2f73c5a630uL)
    }
}

interface IVdsServiceSANImpl {
    fun GetSANPolicy(pSanPolicy: COpaquePointer?): Int
    fun SetSANPolicy(SanPolicy: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc5d23e8u, 0xa88bu, 0x41a5u, 0x8de02d2f73c5a630uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc5d23e8u, 0xa88bu, 0x41a5u, 0x8de02d2f73c5a630uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsServiceSANImpl).GetSANPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsServiceSANImpl).SetSANPolicy(a0) } },
            ))
        }
    }
}

private fun abiIVdsServiceSw_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVdsServiceSw(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDiskObject(pwszDeviceID: CPointer<*>?, ppDiskUnk: CPointer<*>?): Int = checkHresult(abiIVdsServiceSw_3(ptr, pwszDeviceID, ppDiskUnk))
    fun GetDiskObject(pwszDeviceID: CValuesRef<*>?, ppDiskUnk: CValuesRef<*>?): Int = memScoped { GetDiskObject(pwszDeviceID?.getPointer(this), ppDiskUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15fc031cu, 0x652u, 0x4306u, 0xb2c3f558b8f837e2uL)
    }
}

interface IVdsServiceSwImpl {
    fun GetDiskObject(pwszDeviceID: COpaquePointer?, ppDiskUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15fc031cu, 0x652u, 0x4306u, 0xb2c3f558b8f837e2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15fc031cu, 0x652u, 0x4306u, 0xb2c3f558b8f837e2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceSwImpl).GetDiskObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsServiceUninstallDisk_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsServiceUninstallDisk_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UByte, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

open class IVdsServiceUninstallDisk(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDiskIdFromLunInfo(pLunInfo: CPointer<*>?, pDiskId: CPointer<*>?): Int = checkHresult(abiIVdsServiceUninstallDisk_3(ptr, pLunInfo, pDiskId))
    fun GetDiskIdFromLunInfo(pLunInfo: CValuesRef<*>?, pDiskId: CValuesRef<*>?): Int = memScoped { GetDiskIdFromLunInfo(pLunInfo?.getPointer(this), pDiskId?.getPointer(this)) }
    fun UninstallDisks(pDiskIdArray: CPointer<*>?, ulCount: UInt, bForce: UByte, pbReboot: CPointer<*>?, pResults: CPointer<*>?): Int = checkHresult(abiIVdsServiceUninstallDisk_4(ptr, pDiskIdArray, ulCount, bForce, pbReboot, pResults))
    fun UninstallDisks(pDiskIdArray: CValuesRef<*>?, ulCount: UInt, bForce: UByte, pbReboot: CValuesRef<*>?, pResults: CValuesRef<*>?): Int = memScoped { UninstallDisks(pDiskIdArray?.getPointer(this), ulCount, bForce, pbReboot?.getPointer(this), pResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6b22da8u, 0xf903u, 0x4be7u, 0xb492c09d875ac9dauL)
    }
}

interface IVdsServiceUninstallDiskImpl {
    fun GetDiskIdFromLunInfo(pLunInfo: COpaquePointer?, pDiskId: COpaquePointer?): Int
    fun UninstallDisks(pDiskIdArray: COpaquePointer?, ulCount: UInt, bForce: UByte, pbReboot: COpaquePointer?, pResults: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6b22da8u, 0xf903u, 0x4be7u, 0xb492c09d875ac9dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6b22da8u, 0xf903u, 0x4be7u, 0xb492c09d875ac9dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsServiceUninstallDiskImpl).GetDiskIdFromLunInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UByte, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVdsServiceUninstallDiskImpl).UninstallDisks(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIVdsStoragePool_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsStoragePool_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsStoragePool_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsStoragePool_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsStoragePool_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsStoragePool_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsStoragePool(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProvider(ppProvider: CPointer<*>?): Int = checkHresult(abiIVdsStoragePool_3(ptr, ppProvider))
    fun GetProvider(ppProvider: CValuesRef<*>?): Int = memScoped { GetProvider(ppProvider?.getPointer(this)) }
    fun GetProperties(pStoragePoolProp: CPointer<*>?): Int = checkHresult(abiIVdsStoragePool_4(ptr, pStoragePoolProp))
    fun GetProperties(pStoragePoolProp: CValuesRef<*>?): Int = memScoped { GetProperties(pStoragePoolProp?.getPointer(this)) }
    fun GetAttributes(pStoragePoolAttributes: CPointer<*>?): Int = checkHresult(abiIVdsStoragePool_5(ptr, pStoragePoolAttributes))
    fun GetAttributes(pStoragePoolAttributes: CValuesRef<*>?): Int = memScoped { GetAttributes(pStoragePoolAttributes?.getPointer(this)) }
    fun QueryDriveExtents(ppExtentArray: CPointer<*>?, plNumberOfExtents: CPointer<*>?): Int = checkHresult(abiIVdsStoragePool_6(ptr, ppExtentArray, plNumberOfExtents))
    fun QueryDriveExtents(ppExtentArray: CValuesRef<*>?, plNumberOfExtents: CValuesRef<*>?): Int = memScoped { QueryDriveExtents(ppExtentArray?.getPointer(this), plNumberOfExtents?.getPointer(this)) }
    fun QueryAllocatedLuns(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsStoragePool_7(ptr, ppEnum))
    fun QueryAllocatedLuns(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAllocatedLuns(ppEnum?.getPointer(this)) }
    fun QueryAllocatedStoragePools(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsStoragePool_8(ptr, ppEnum))
    fun QueryAllocatedStoragePools(ppEnum: CValuesRef<*>?): Int = memScoped { QueryAllocatedStoragePools(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932ca8cfu, 0xeb3u, 0x4ba8u, 0x962022665d7f8450uL)
    }
}

interface IVdsStoragePoolImpl {
    fun GetProvider(ppProvider: COpaquePointer?): Int
    fun GetProperties(pStoragePoolProp: COpaquePointer?): Int
    fun GetAttributes(pStoragePoolAttributes: COpaquePointer?): Int
    fun QueryDriveExtents(ppExtentArray: COpaquePointer?, plNumberOfExtents: COpaquePointer?): Int
    fun QueryAllocatedLuns(ppEnum: COpaquePointer?): Int
    fun QueryAllocatedStoragePools(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x932ca8cfu, 0xeb3u, 0x4ba8u, 0x962022665d7f8450uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x932ca8cfu, 0xeb3u, 0x4ba8u, 0x962022665d7f8450uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsStoragePoolImpl).GetProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsStoragePoolImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsStoragePoolImpl).GetAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsStoragePoolImpl).QueryDriveExtents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsStoragePoolImpl).QueryAllocatedLuns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsStoragePoolImpl).QueryAllocatedStoragePools(a0) } },
            ))
        }
    }
}

private fun abiIVdsSubSystem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystem_8(self: COpaquePointer?, a0: Short, a1: Short, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIVdsSubSystem_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsSubSystem_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiIVdsSubSystem_11(self: COpaquePointer?, a0: Int, a1: ULong, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), address(a2), a3, address(a4), address(a5), address(a6))

private fun abiIVdsSubSystem_12(self: COpaquePointer?, a0: CValue<GUID>, a1: CValue<GUID>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), byValue(a1.getPointer(this), sizeOf<GUID>())) }

private fun abiIVdsSubSystem_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsSubSystem_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

open class IVdsSubSystem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pSubSystemProp: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_3(ptr, pSubSystemProp))
    fun GetProperties(pSubSystemProp: CValuesRef<*>?): Int = memScoped { GetProperties(pSubSystemProp?.getPointer(this)) }
    fun GetProvider(ppProvider: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_4(ptr, ppProvider))
    fun GetProvider(ppProvider: CValuesRef<*>?): Int = memScoped { GetProvider(ppProvider?.getPointer(this)) }
    fun QueryControllers(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_5(ptr, ppEnum))
    fun QueryControllers(ppEnum: CValuesRef<*>?): Int = memScoped { QueryControllers(ppEnum?.getPointer(this)) }
    fun QueryLuns(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_6(ptr, ppEnum))
    fun QueryLuns(ppEnum: CValuesRef<*>?): Int = memScoped { QueryLuns(ppEnum?.getPointer(this)) }
    fun QueryDrives(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_7(ptr, ppEnum))
    fun QueryDrives(ppEnum: CValuesRef<*>?): Int = memScoped { QueryDrives(ppEnum?.getPointer(this)) }
    fun GetDrive(sBusNumber: Short, sSlotNumber: Short, ppDrive: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_8(ptr, sBusNumber, sSlotNumber, ppDrive))
    fun GetDrive(sBusNumber: Short, sSlotNumber: Short, ppDrive: CValuesRef<*>?): Int = memScoped { GetDrive(sBusNumber, sSlotNumber, ppDrive?.getPointer(this)) }
    fun Reenumerate(): Int = checkHresult(abiIVdsSubSystem_9(ptr))
    fun SetControllerStatus(pOnlineControllerIdArray: CPointer<*>?, lNumberOfOnlineControllers: Int, pOfflineControllerIdArray: CPointer<*>?, lNumberOfOfflineControllers: Int): Int = checkHresult(abiIVdsSubSystem_10(ptr, pOnlineControllerIdArray, lNumberOfOnlineControllers, pOfflineControllerIdArray, lNumberOfOfflineControllers))
    fun SetControllerStatus(pOnlineControllerIdArray: CValuesRef<*>?, lNumberOfOnlineControllers: Int, pOfflineControllerIdArray: CValuesRef<*>?, lNumberOfOfflineControllers: Int): Int = memScoped { SetControllerStatus(pOnlineControllerIdArray?.getPointer(this), lNumberOfOnlineControllers, pOfflineControllerIdArray?.getPointer(this), lNumberOfOfflineControllers) }
    fun CreateLun(type: Int, ullSizeInBytes: ULong, pDriveIdArray: CPointer<*>?, lNumberOfDrives: Int, pwszUnmaskingList: CPointer<*>?, pHints: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_11(ptr, type, ullSizeInBytes, pDriveIdArray, lNumberOfDrives, pwszUnmaskingList, pHints, ppAsync))
    fun CreateLun(type: Int, ullSizeInBytes: ULong, pDriveIdArray: CValuesRef<*>?, lNumberOfDrives: Int, pwszUnmaskingList: CValuesRef<*>?, pHints: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreateLun(type, ullSizeInBytes, pDriveIdArray?.getPointer(this), lNumberOfDrives, pwszUnmaskingList?.getPointer(this), pHints?.getPointer(this), ppAsync?.getPointer(this)) }
    fun ReplaceDrive(DriveToBeReplaced: CValue<GUID>, ReplacementDrive: CValue<GUID>): Int = checkHresult(abiIVdsSubSystem_12(ptr, DriveToBeReplaced, ReplacementDrive))
    fun SetStatus(status: Int): Int = checkHresult(abiIVdsSubSystem_13(ptr, status))
    fun QueryMaxLunCreateSize(type: Int, pDriveIdArray: CPointer<*>?, lNumberOfDrives: Int, pHints: CPointer<*>?, pullMaxLunSize: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem_14(ptr, type, pDriveIdArray, lNumberOfDrives, pHints, pullMaxLunSize))
    fun QueryMaxLunCreateSize(type: Int, pDriveIdArray: CValuesRef<*>?, lNumberOfDrives: Int, pHints: CValuesRef<*>?, pullMaxLunSize: CValuesRef<*>?): Int = memScoped { QueryMaxLunCreateSize(type, pDriveIdArray?.getPointer(this), lNumberOfDrives, pHints?.getPointer(this), pullMaxLunSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fcee2d3u, 0x6d90u, 0x4f91u, 0x80e2a5c7caaca9d8uL)
    }
}

interface IVdsSubSystemImpl {
    fun GetProperties(pSubSystemProp: COpaquePointer?): Int
    fun GetProvider(ppProvider: COpaquePointer?): Int
    fun QueryControllers(ppEnum: COpaquePointer?): Int
    fun QueryLuns(ppEnum: COpaquePointer?): Int
    fun QueryDrives(ppEnum: COpaquePointer?): Int
    fun GetDrive(sBusNumber: Short, sSlotNumber: Short, ppDrive: COpaquePointer?): Int
    fun Reenumerate(): Int
    fun SetControllerStatus(pOnlineControllerIdArray: COpaquePointer?, lNumberOfOnlineControllers: Int, pOfflineControllerIdArray: COpaquePointer?, lNumberOfOfflineControllers: Int): Int
    fun CreateLun(type: Int, ullSizeInBytes: ULong, pDriveIdArray: COpaquePointer?, lNumberOfDrives: Int, pwszUnmaskingList: COpaquePointer?, pHints: COpaquePointer?, ppAsync: COpaquePointer?): Int
    fun SetStatus(status: Int): Int
    fun QueryMaxLunCreateSize(type: Int, pDriveIdArray: COpaquePointer?, lNumberOfDrives: Int, pHints: COpaquePointer?, pullMaxLunSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fcee2d3u, 0x6d90u, 0x4f91u, 0x80e2a5c7caaca9d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6fcee2d3u, 0x6d90u, 0x4f91u, 0x80e2a5c7caaca9d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).GetProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).QueryControllers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).QueryLuns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).QueryDrives(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).GetDrive(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).Reenumerate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IVdsSubSystemImpl).SetControllerStatus(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).CreateLun(a0, a1, a2, a3, a4, a5, a6) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsSubSystemImpl).SetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImpl).QueryMaxLunCreateSize(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIVdsSubSystem2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystem2_4(self: COpaquePointer?, a0: Short, a1: Short, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIVdsSubSystem2_5(self: COpaquePointer?, a0: Int, a1: ULong, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), address(a2), a3, address(a4), address(a5), address(a6))

private fun abiIVdsSubSystem2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

open class IVdsSubSystem2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties2(pSubSystemProp2: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem2_3(ptr, pSubSystemProp2))
    fun GetProperties2(pSubSystemProp2: CValuesRef<*>?): Int = memScoped { GetProperties2(pSubSystemProp2?.getPointer(this)) }
    fun GetDrive2(sBusNumber: Short, sSlotNumber: Short, ulEnclosureNumber: UInt, ppDrive: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem2_4(ptr, sBusNumber, sSlotNumber, ulEnclosureNumber, ppDrive))
    fun GetDrive2(sBusNumber: Short, sSlotNumber: Short, ulEnclosureNumber: UInt, ppDrive: CValuesRef<*>?): Int = memScoped { GetDrive2(sBusNumber, sSlotNumber, ulEnclosureNumber, ppDrive?.getPointer(this)) }
    fun CreateLun2(type: Int, ullSizeInBytes: ULong, pDriveIdArray: CPointer<*>?, lNumberOfDrives: Int, pwszUnmaskingList: CPointer<*>?, pHints2: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem2_5(ptr, type, ullSizeInBytes, pDriveIdArray, lNumberOfDrives, pwszUnmaskingList, pHints2, ppAsync))
    fun CreateLun2(type: Int, ullSizeInBytes: ULong, pDriveIdArray: CValuesRef<*>?, lNumberOfDrives: Int, pwszUnmaskingList: CValuesRef<*>?, pHints2: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreateLun2(type, ullSizeInBytes, pDriveIdArray?.getPointer(this), lNumberOfDrives, pwszUnmaskingList?.getPointer(this), pHints2?.getPointer(this), ppAsync?.getPointer(this)) }
    fun QueryMaxLunCreateSize2(type: Int, pDriveIdArray: CPointer<*>?, lNumberOfDrives: Int, pHints2: CPointer<*>?, pullMaxLunSize: CPointer<*>?): Int = checkHresult(abiIVdsSubSystem2_6(ptr, type, pDriveIdArray, lNumberOfDrives, pHints2, pullMaxLunSize))
    fun QueryMaxLunCreateSize2(type: Int, pDriveIdArray: CValuesRef<*>?, lNumberOfDrives: Int, pHints2: CValuesRef<*>?, pullMaxLunSize: CValuesRef<*>?): Int = memScoped { QueryMaxLunCreateSize2(type, pDriveIdArray?.getPointer(this), lNumberOfDrives, pHints2?.getPointer(this), pullMaxLunSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe666735u, 0x7800u, 0x4a77u, 0x9d9c40f85b87e292uL)
    }
}

interface IVdsSubSystem2Impl {
    fun GetProperties2(pSubSystemProp2: COpaquePointer?): Int
    fun GetDrive2(sBusNumber: Short, sSlotNumber: Short, ulEnclosureNumber: UInt, ppDrive: COpaquePointer?): Int
    fun CreateLun2(type: Int, ullSizeInBytes: ULong, pDriveIdArray: COpaquePointer?, lNumberOfDrives: Int, pwszUnmaskingList: COpaquePointer?, pHints2: COpaquePointer?, ppAsync: COpaquePointer?): Int
    fun QueryMaxLunCreateSize2(type: Int, pDriveIdArray: COpaquePointer?, lNumberOfDrives: Int, pHints2: COpaquePointer?, pullMaxLunSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe666735u, 0x7800u, 0x4a77u, 0x9d9c40f85b87e292uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbe666735u, 0x7800u, 0x4a77u, 0x9d9c40f85b87e292uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystem2Impl).GetProperties2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Short, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IVdsSubSystem2Impl).GetDrive2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IVdsSubSystem2Impl).CreateLun2(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVdsSubSystem2Impl).QueryMaxLunCreateSize2(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIVdsSubSystemImportTarget_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystemImportTarget_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsSubSystemImportTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetImportTarget(ppwszIscsiName: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemImportTarget_3(ptr, ppwszIscsiName))
    fun GetImportTarget(ppwszIscsiName: CValuesRef<*>?): Int = memScoped { GetImportTarget(ppwszIscsiName?.getPointer(this)) }
    fun SetImportTarget(pwszIscsiName: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemImportTarget_4(ptr, pwszIscsiName))
    fun SetImportTarget(pwszIscsiName: CValuesRef<*>?): Int = memScoped { SetImportTarget(pwszIscsiName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83bfb87fu, 0x43fbu, 0x4903u, 0xbaa6127f01029eecuL)
    }
}

interface IVdsSubSystemImportTargetImpl {
    fun GetImportTarget(ppwszIscsiName: COpaquePointer?): Int
    fun SetImportTarget(pwszIscsiName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83bfb87fu, 0x43fbu, 0x4903u, 0xbaa6127f01029eecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x83bfb87fu, 0x43fbu, 0x4903u, 0xbaa6127f01029eecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImportTargetImpl).GetImportTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemImportTargetImpl).SetImportTarget(a0) } },
            ))
        }
    }
}

private fun abiIVdsSubSystemInterconnect_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsSubSystemInterconnect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedInterconnects(pulSupportedInterconnectsFlag: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemInterconnect_3(ptr, pulSupportedInterconnectsFlag))
    fun GetSupportedInterconnects(pulSupportedInterconnectsFlag: CValuesRef<*>?): Int = memScoped { GetSupportedInterconnects(pulSupportedInterconnectsFlag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e6fa560u, 0xc141u, 0x477bu, 0x83ba0b6c38f7febfuL)
    }
}

interface IVdsSubSystemInterconnectImpl {
    fun GetSupportedInterconnects(pulSupportedInterconnectsFlag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e6fa560u, 0xc141u, 0x477bu, 0x83ba0b6c38f7febfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e6fa560u, 0xc141u, 0x477bu, 0x83ba0b6c38f7febfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemInterconnectImpl).GetSupportedInterconnects(a0) } },
            ))
        }
    }
}

private fun abiIVdsSubSystemIscsi_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystemIscsi_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSubSystemIscsi_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVdsSubSystemIscsi_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsSubSystemIscsi(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryTargets(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemIscsi_3(ptr, ppEnum))
    fun QueryTargets(ppEnum: CValuesRef<*>?): Int = memScoped { QueryTargets(ppEnum?.getPointer(this)) }
    fun QueryPortals(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemIscsi_4(ptr, ppEnum))
    fun QueryPortals(ppEnum: CValuesRef<*>?): Int = memScoped { QueryPortals(ppEnum?.getPointer(this)) }
    fun CreateTarget(pwszIscsiName: CPointer<*>?, pwszFriendlyName: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemIscsi_5(ptr, pwszIscsiName, pwszFriendlyName, ppAsync))
    fun CreateTarget(pwszIscsiName: CValuesRef<*>?, pwszFriendlyName: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreateTarget(pwszIscsiName?.getPointer(this), pwszFriendlyName?.getPointer(this), ppAsync?.getPointer(this)) }
    fun SetIpsecGroupPresharedKey(pIpsecKey: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemIscsi_6(ptr, pIpsecKey))
    fun SetIpsecGroupPresharedKey(pIpsecKey: CValuesRef<*>?): Int = memScoped { SetIpsecGroupPresharedKey(pIpsecKey?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27346fu, 0x40d0u, 0x4b45u, 0x8cec5906dc0380c8uL)
    }
}

interface IVdsSubSystemIscsiImpl {
    fun QueryTargets(ppEnum: COpaquePointer?): Int
    fun QueryPortals(ppEnum: COpaquePointer?): Int
    fun CreateTarget(pwszIscsiName: COpaquePointer?, pwszFriendlyName: COpaquePointer?, ppAsync: COpaquePointer?): Int
    fun SetIpsecGroupPresharedKey(pIpsecKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27346fu, 0x40d0u, 0x4b45u, 0x8cec5906dc0380c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27346fu, 0x40d0u, 0x4b45u, 0x8cec5906dc0380c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemIscsiImpl).QueryTargets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemIscsiImpl).QueryPortals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemIscsiImpl).CreateTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemIscsiImpl).SetIpsecGroupPresharedKey(a0) } },
            ))
        }
    }
}

private fun abiIVdsSubSystemNaming_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsSubSystemNaming(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFriendlyName(pwszFriendlyName: CPointer<*>?): Int = checkHresult(abiIVdsSubSystemNaming_3(ptr, pwszFriendlyName))
    fun SetFriendlyName(pwszFriendlyName: CValuesRef<*>?): Int = memScoped { SetFriendlyName(pwszFriendlyName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd70faa3u, 0x9cd4u, 0x4900u, 0xaa206981b6aafc75uL)
    }
}

interface IVdsSubSystemNamingImpl {
    fun SetFriendlyName(pwszFriendlyName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd70faa3u, 0x9cd4u, 0x4900u, 0xaa206981b6aafc75uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd70faa3u, 0x9cd4u, 0x4900u, 0xaa206981b6aafc75uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSubSystemNamingImpl).SetFriendlyName(a0) } },
            ))
        }
    }
}

private fun abiIVdsSwProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsSwProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsSwProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryPacks(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsSwProvider_3(ptr, ppEnum))
    fun QueryPacks(ppEnum: CValuesRef<*>?): Int = memScoped { QueryPacks(ppEnum?.getPointer(this)) }
    fun CreatePack(ppPack: CPointer<*>?): Int = checkHresult(abiIVdsSwProvider_4(ptr, ppPack))
    fun CreatePack(ppPack: CValuesRef<*>?): Int = memScoped { CreatePack(ppPack?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9aa58360u, 0xce33u, 0x4f92u, 0xb658ed24b14425b8uL)
    }
}

interface IVdsSwProviderImpl {
    fun QueryPacks(ppEnum: COpaquePointer?): Int
    fun CreatePack(ppPack: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9aa58360u, 0xce33u, 0x4f92u, 0xb658ed24b14425b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9aa58360u, 0xce33u, 0x4f92u, 0xb658ed24b14425b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSwProviderImpl).QueryPacks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsSwProviderImpl).CreatePack(a0) } },
            ))
        }
    }
}

private fun abiIVdsVDisk_3(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

private fun abiIVdsVDisk_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVDisk_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVDisk_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsVDisk(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(AccessMask: Int, Flags: Int, ReadWriteDepth: UInt, ppOpenVDisk: CPointer<*>?): Int = checkHresult(abiIVdsVDisk_3(ptr, AccessMask, Flags, ReadWriteDepth, ppOpenVDisk))
    fun Open(AccessMask: Int, Flags: Int, ReadWriteDepth: UInt, ppOpenVDisk: CValuesRef<*>?): Int = memScoped { Open(AccessMask, Flags, ReadWriteDepth, ppOpenVDisk?.getPointer(this)) }
    fun GetProperties(pDiskProperties: CPointer<*>?): Int = checkHresult(abiIVdsVDisk_4(ptr, pDiskProperties))
    fun GetProperties(pDiskProperties: CValuesRef<*>?): Int = memScoped { GetProperties(pDiskProperties?.getPointer(this)) }
    fun GetHostVolume(ppVolume: CPointer<*>?): Int = checkHresult(abiIVdsVDisk_5(ptr, ppVolume))
    fun GetHostVolume(ppVolume: CValuesRef<*>?): Int = memScoped { GetHostVolume(ppVolume?.getPointer(this)) }
    fun GetDeviceName(ppDeviceName: CPointer<*>?): Int = checkHresult(abiIVdsVDisk_6(ptr, ppDeviceName))
    fun GetDeviceName(ppDeviceName: CValuesRef<*>?): Int = memScoped { GetDeviceName(ppDeviceName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e062b84u, 0xe5e6u, 0x4b4bu, 0x8a2567b81e8f13e8uL)
    }
}

interface IVdsVDiskImpl {
    fun Open(AccessMask: Int, Flags: Int, ReadWriteDepth: UInt, ppOpenVDisk: COpaquePointer?): Int
    fun GetProperties(pDiskProperties: COpaquePointer?): Int
    fun GetHostVolume(ppVolume: COpaquePointer?): Int
    fun GetDeviceName(ppDeviceName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e062b84u, 0xe5e6u, 0x4b4bu, 0x8a2567b81e8f13e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e062b84u, 0xe5e6u, 0x4b4bu, 0x8a2567b81e8f13e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IVdsVDiskImpl).Open(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVDiskImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVDiskImpl).GetHostVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVDiskImpl).GetDeviceName(a0) } },
            ))
        }
    }
}

private fun abiIVdsVdProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVdProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4.toInt(), a5.toInt(), address(a6), address(a7))

private fun abiIVdsVdProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVdsVdProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsVdProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVdsVdProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryVDisks(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsVdProvider_3(ptr, ppEnum))
    fun QueryVDisks(ppEnum: CValuesRef<*>?): Int = memScoped { QueryVDisks(ppEnum?.getPointer(this)) }
    fun CreateVDisk(VirtualDeviceType: CPointer<*>?, pPath: CPointer<*>?, pStringSecurityDescriptor: CPointer<*>?, Flags: Int, ProviderSpecificFlags: UInt, Reserved: UInt, pCreateDiskParameters: CPointer<*>?, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVdProvider_4(ptr, VirtualDeviceType, pPath, pStringSecurityDescriptor, Flags, ProviderSpecificFlags, Reserved, pCreateDiskParameters, ppAsync))
    fun CreateVDisk(VirtualDeviceType: CValuesRef<*>?, pPath: CValuesRef<*>?, pStringSecurityDescriptor: CValuesRef<*>?, Flags: Int, ProviderSpecificFlags: UInt, Reserved: UInt, pCreateDiskParameters: CValuesRef<*>?, ppAsync: CValuesRef<*>?): Int = memScoped { CreateVDisk(VirtualDeviceType?.getPointer(this), pPath?.getPointer(this), pStringSecurityDescriptor?.getPointer(this), Flags, ProviderSpecificFlags, Reserved, pCreateDiskParameters?.getPointer(this), ppAsync?.getPointer(this)) }
    fun AddVDisk(VirtualDeviceType: CPointer<*>?, pPath: CPointer<*>?, ppVDisk: CPointer<*>?): Int = checkHresult(abiIVdsVdProvider_5(ptr, VirtualDeviceType, pPath, ppVDisk))
    fun AddVDisk(VirtualDeviceType: CValuesRef<*>?, pPath: CValuesRef<*>?, ppVDisk: CValuesRef<*>?): Int = memScoped { AddVDisk(VirtualDeviceType?.getPointer(this), pPath?.getPointer(this), ppVDisk?.getPointer(this)) }
    fun GetDiskFromVDisk(pVDisk: CPointer<*>?, ppDisk: CPointer<*>?): Int = checkHresult(abiIVdsVdProvider_6(ptr, pVDisk, ppDisk))
    fun GetDiskFromVDisk(pVDisk: CValuesRef<*>?, ppDisk: CValuesRef<*>?): Int = memScoped { GetDiskFromVDisk(pVDisk?.getPointer(this), ppDisk?.getPointer(this)) }
    fun GetVDiskFromDisk(pDisk: CPointer<*>?, ppVDisk: CPointer<*>?): Int = checkHresult(abiIVdsVdProvider_7(ptr, pDisk, ppVDisk))
    fun GetVDiskFromDisk(pDisk: CValuesRef<*>?, ppVDisk: CValuesRef<*>?): Int = memScoped { GetVDiskFromDisk(pDisk?.getPointer(this), ppVDisk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb481498cu, 0x8354u, 0x45f9u, 0x84a00bdd2832a91fuL)
    }
}

interface IVdsVdProviderImpl {
    fun QueryVDisks(ppEnum: COpaquePointer?): Int
    fun CreateVDisk(VirtualDeviceType: COpaquePointer?, pPath: COpaquePointer?, pStringSecurityDescriptor: COpaquePointer?, Flags: Int, ProviderSpecificFlags: UInt, Reserved: UInt, pCreateDiskParameters: COpaquePointer?, ppAsync: COpaquePointer?): Int
    fun AddVDisk(VirtualDeviceType: COpaquePointer?, pPath: COpaquePointer?, ppVDisk: COpaquePointer?): Int
    fun GetDiskFromVDisk(pVDisk: COpaquePointer?, ppDisk: COpaquePointer?): Int
    fun GetVDiskFromDisk(pDisk: COpaquePointer?, ppVDisk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb481498cu, 0x8354u, 0x45f9u, 0x84a00bdd2832a91fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb481498cu, 0x8354u, 0x45f9u, 0x84a00bdd2832a91fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVdProviderImpl).QueryVDisks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVdsVdProviderImpl).CreateVDisk(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVdsVdProviderImpl).AddVDisk(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVdProviderImpl).GetDiskFromVDisk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVdProviderImpl).GetVDiskFromDisk(a0, a1) } },
            ))
        }
    }
}

private fun abiIVdsVolume_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolume_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolume_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolume_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIVdsVolume_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIVdsVolume_8(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsVolume_9(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsVolume_10(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIVdsVolume_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVdsVolume_12(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVdsVolume_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IVdsVolume(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pVolumeProperties: CPointer<*>?): Int = checkHresult(abiIVdsVolume_3(ptr, pVolumeProperties))
    fun GetProperties(pVolumeProperties: CValuesRef<*>?): Int = memScoped { GetProperties(pVolumeProperties?.getPointer(this)) }
    fun GetPack(ppPack: CPointer<*>?): Int = checkHresult(abiIVdsVolume_4(ptr, ppPack))
    fun GetPack(ppPack: CValuesRef<*>?): Int = memScoped { GetPack(ppPack?.getPointer(this)) }
    fun QueryPlexes(ppEnum: CPointer<*>?): Int = checkHresult(abiIVdsVolume_5(ptr, ppEnum))
    fun QueryPlexes(ppEnum: CValuesRef<*>?): Int = memScoped { QueryPlexes(ppEnum?.getPointer(this)) }
    fun Extend(pInputDiskArray: CPointer<*>?, lNumberOfDisks: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolume_6(ptr, pInputDiskArray, lNumberOfDisks, ppAsync))
    fun Extend(pInputDiskArray: CValuesRef<*>?, lNumberOfDisks: Int, ppAsync: CValuesRef<*>?): Int = memScoped { Extend(pInputDiskArray?.getPointer(this), lNumberOfDisks, ppAsync?.getPointer(this)) }
    fun Shrink(ullNumberOfBytesToRemove: ULong, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolume_7(ptr, ullNumberOfBytesToRemove, ppAsync))
    fun Shrink(ullNumberOfBytesToRemove: ULong, ppAsync: CValuesRef<*>?): Int = memScoped { Shrink(ullNumberOfBytesToRemove, ppAsync?.getPointer(this)) }
    fun AddPlex(VolumeId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolume_8(ptr, VolumeId, ppAsync))
    fun AddPlex(VolumeId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { AddPlex(VolumeId, ppAsync?.getPointer(this)) }
    fun BreakPlex(plexId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolume_9(ptr, plexId, ppAsync))
    fun BreakPlex(plexId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { BreakPlex(plexId, ppAsync?.getPointer(this)) }
    fun RemovePlex(plexId: CValue<GUID>, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolume_10(ptr, plexId, ppAsync))
    fun RemovePlex(plexId: CValue<GUID>, ppAsync: CValuesRef<*>?): Int = memScoped { RemovePlex(plexId, ppAsync?.getPointer(this)) }
    fun Delete(bForce: Int): Int = checkHresult(abiIVdsVolume_11(ptr, bForce))
    fun SetFlags(ulFlags: UInt, bRevertOnClose: Int): Int = checkHresult(abiIVdsVolume_12(ptr, ulFlags, bRevertOnClose))
    fun ClearFlags(ulFlags: UInt): Int = checkHresult(abiIVdsVolume_13(ptr, ulFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88306bb2u, 0xe71fu, 0x478cu, 0x86a279da200a0f11uL)
    }
}

interface IVdsVolumeImpl {
    fun GetProperties(pVolumeProperties: COpaquePointer?): Int
    fun GetPack(ppPack: COpaquePointer?): Int
    fun QueryPlexes(ppEnum: COpaquePointer?): Int
    fun Extend(pInputDiskArray: COpaquePointer?, lNumberOfDisks: Int, ppAsync: COpaquePointer?): Int
    fun Shrink(ullNumberOfBytesToRemove: ULong, ppAsync: COpaquePointer?): Int
    fun Delete(bForce: Int): Int
    fun SetFlags(ulFlags: UInt, bRevertOnClose: Int): Int
    fun ClearFlags(ulFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88306bb2u, 0xe71fu, 0x478cu, 0x86a279da200a0f11uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88306bb2u, 0xe71fu, 0x478cu, 0x86a279da200a0f11uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeImpl).GetPack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeImpl).QueryPlexes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IVdsVolumeImpl).Extend(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IVdsVolumeImpl).Shrink(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IVdsVolumeImpl).Delete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IVdsVolumeImpl).SetFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsVolumeImpl).ClearFlags(a0) } },
            ))
        }
    }
}

private fun abiIVdsVolume2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVdsVolume2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties2(pVolumeProperties: CPointer<*>?): Int = checkHresult(abiIVdsVolume2_3(ptr, pVolumeProperties))
    fun GetProperties2(pVolumeProperties: CValuesRef<*>?): Int = memScoped { GetProperties2(pVolumeProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72ae6713u, 0xdcbbu, 0x4a03u, 0xb36b371f6ac6b53duL)
    }
}

interface IVdsVolume2Impl {
    fun GetProperties2(pVolumeProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72ae6713u, 0xdcbbu, 0x4a03u, 0xb36b371f6ac6b53duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72ae6713u, 0xdcbbu, 0x4a03u, 0xb36b371f6ac6b53duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolume2Impl).GetProperties2(a0) } },
            ))
        }
    }
}

private fun abiIVdsVolumeMF_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolumeMF_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int, a5: Int, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3, a4, a5, address(a6))

private fun abiIVdsVolumeMF_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolumeMF_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsVolumeMF_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsVolumeMF_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIVdsVolumeMF_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVdsVolumeMF_10(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIVdsVolumeMF_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVdsVolumeMF_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IVdsVolumeMF(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFileSystemProperties(pFileSystemProp: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF_3(ptr, pFileSystemProp))
    fun GetFileSystemProperties(pFileSystemProp: CValuesRef<*>?): Int = memScoped { GetFileSystemProperties(pFileSystemProp?.getPointer(this)) }
    fun Format(type: Int, pwszLabel: CPointer<*>?, dwUnitAllocationSize: UInt, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF_4(ptr, type, pwszLabel, dwUnitAllocationSize, bForce, bQuickFormat, bEnableCompression, ppAsync))
    fun Format(type: Int, pwszLabel: CValuesRef<*>?, dwUnitAllocationSize: UInt, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CValuesRef<*>?): Int = memScoped { Format(type, pwszLabel?.getPointer(this), dwUnitAllocationSize, bForce, bQuickFormat, bEnableCompression, ppAsync?.getPointer(this)) }
    fun AddAccessPath(pwszPath: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF_5(ptr, pwszPath))
    fun AddAccessPath(pwszPath: CValuesRef<*>?): Int = memScoped { AddAccessPath(pwszPath?.getPointer(this)) }
    fun QueryAccessPaths(pwszPathArray: CPointer<*>?, plNumberOfAccessPaths: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF_6(ptr, pwszPathArray, plNumberOfAccessPaths))
    fun QueryAccessPaths(pwszPathArray: CValuesRef<*>?, plNumberOfAccessPaths: CValuesRef<*>?): Int = memScoped { QueryAccessPaths(pwszPathArray?.getPointer(this), plNumberOfAccessPaths?.getPointer(this)) }
    fun QueryReparsePoints(ppReparsePointProps: CPointer<*>?, plNumberOfReparsePointProps: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF_7(ptr, ppReparsePointProps, plNumberOfReparsePointProps))
    fun QueryReparsePoints(ppReparsePointProps: CValuesRef<*>?, plNumberOfReparsePointProps: CValuesRef<*>?): Int = memScoped { QueryReparsePoints(ppReparsePointProps?.getPointer(this), plNumberOfReparsePointProps?.getPointer(this)) }
    fun DeleteAccessPath(pwszPath: CPointer<*>?, bForce: Int): Int = checkHresult(abiIVdsVolumeMF_8(ptr, pwszPath, bForce))
    fun DeleteAccessPath(pwszPath: CValuesRef<*>?, bForce: Int): Int = memScoped { DeleteAccessPath(pwszPath?.getPointer(this), bForce) }
    fun Mount(): Int = checkHresult(abiIVdsVolumeMF_9(ptr))
    fun Dismount(bForce: Int, bPermanent: Int): Int = checkHresult(abiIVdsVolumeMF_10(ptr, bForce, bPermanent))
    fun SetFileSystemFlags(ulFlags: UInt): Int = checkHresult(abiIVdsVolumeMF_11(ptr, ulFlags))
    fun ClearFileSystemFlags(ulFlags: UInt): Int = checkHresult(abiIVdsVolumeMF_12(ptr, ulFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee2d5dedu, 0x6236u, 0x4169u, 0x931db9778ce03dc6uL)
    }
}

interface IVdsVolumeMFImpl {
    fun GetFileSystemProperties(pFileSystemProp: COpaquePointer?): Int
    fun Format(type: Int, pwszLabel: COpaquePointer?, dwUnitAllocationSize: UInt, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: COpaquePointer?): Int
    fun AddAccessPath(pwszPath: COpaquePointer?): Int
    fun QueryAccessPaths(pwszPathArray: COpaquePointer?, plNumberOfAccessPaths: COpaquePointer?): Int
    fun QueryReparsePoints(ppReparsePointProps: COpaquePointer?, plNumberOfReparsePointProps: COpaquePointer?): Int
    fun DeleteAccessPath(pwszPath: COpaquePointer?, bForce: Int): Int
    fun Mount(): Int
    fun Dismount(bForce: Int, bPermanent: Int): Int
    fun SetFileSystemFlags(ulFlags: UInt): Int
    fun ClearFileSystemFlags(ulFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee2d5dedu, 0x6236u, 0x4169u, 0x931db9778ce03dc6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee2d5dedu, 0x6236u, 0x4169u, 0x931db9778ce03dc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMFImpl).GetFileSystemProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMFImpl).Format(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMFImpl).AddAccessPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMFImpl).QueryAccessPaths(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMFImpl).QueryReparsePoints(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IVdsVolumeMFImpl).DeleteAccessPath(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMFImpl).Mount() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IVdsVolumeMFImpl).Dismount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsVolumeMFImpl).SetFileSystemFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IVdsVolumeMFImpl).ClearFileSystemFlags(a0) } },
            ))
        }
    }
}

private fun abiIVdsVolumeMF2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolumeMF2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsVolumeMF2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UInt, a3: CPointer<*>?, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4, a5, a6, address(a7))

open class IVdsVolumeMF2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFileSystemTypeName(ppwszFileSystemTypeName: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF2_3(ptr, ppwszFileSystemTypeName))
    fun GetFileSystemTypeName(ppwszFileSystemTypeName: CValuesRef<*>?): Int = memScoped { GetFileSystemTypeName(ppwszFileSystemTypeName?.getPointer(this)) }
    fun QueryFileSystemFormatSupport(ppFileSystemSupportProps: CPointer<*>?, plNumberOfFileSystems: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF2_4(ptr, ppFileSystemSupportProps, plNumberOfFileSystems))
    fun QueryFileSystemFormatSupport(ppFileSystemSupportProps: CValuesRef<*>?, plNumberOfFileSystems: CValuesRef<*>?): Int = memScoped { QueryFileSystemFormatSupport(ppFileSystemSupportProps?.getPointer(this), plNumberOfFileSystems?.getPointer(this)) }
    fun FormatEx(pwszFileSystemTypeName: CPointer<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CPointer<*>?, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF2_5(ptr, pwszFileSystemTypeName, usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel, bForce, bQuickFormat, bEnableCompression, ppAsync))
    fun FormatEx(pwszFileSystemTypeName: CValuesRef<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CValuesRef<*>?, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: CValuesRef<*>?): Int = memScoped { FormatEx(pwszFileSystemTypeName?.getPointer(this), usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel?.getPointer(this), bForce, bQuickFormat, bEnableCompression, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dbcee9au, 0x6343u, 0x4651u, 0xb85f5e75d74d983cuL)
    }
}

interface IVdsVolumeMF2Impl {
    fun GetFileSystemTypeName(ppwszFileSystemTypeName: COpaquePointer?): Int
    fun QueryFileSystemFormatSupport(ppFileSystemSupportProps: COpaquePointer?, plNumberOfFileSystems: COpaquePointer?): Int
    fun FormatEx(pwszFileSystemTypeName: COpaquePointer?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: COpaquePointer?, bForce: Int, bQuickFormat: Int, bEnableCompression: Int, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dbcee9au, 0x6343u, 0x4651u, 0xb85f5e75d74d983cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4dbcee9au, 0x6343u, 0x4651u, 0xb85f5e75d74d983cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMF2Impl).GetFileSystemTypeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMF2Impl).QueryFileSystemFormatSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMF2Impl).FormatEx(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIVdsVolumeMF3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsVolumeMF3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIVdsVolumeMF3_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVdsVolumeMF3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryVolumeGuidPathnames(pwszPathArray: CPointer<*>?, pulNumberOfPaths: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF3_3(ptr, pwszPathArray, pulNumberOfPaths))
    fun QueryVolumeGuidPathnames(pwszPathArray: CValuesRef<*>?, pulNumberOfPaths: CValuesRef<*>?): Int = memScoped { QueryVolumeGuidPathnames(pwszPathArray?.getPointer(this), pulNumberOfPaths?.getPointer(this)) }
    fun FormatEx2(pwszFileSystemTypeName: CPointer<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CPointer<*>?, Options: UInt, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolumeMF3_4(ptr, pwszFileSystemTypeName, usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel, Options, ppAsync))
    fun FormatEx2(pwszFileSystemTypeName: CValuesRef<*>?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: CValuesRef<*>?, Options: UInt, ppAsync: CValuesRef<*>?): Int = memScoped { FormatEx2(pwszFileSystemTypeName?.getPointer(this), usFileSystemRevision, ulDesiredUnitAllocationSize, pwszLabel?.getPointer(this), Options, ppAsync?.getPointer(this)) }
    fun OfflineVolume(): Int = checkHresult(abiIVdsVolumeMF3_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6788faf9u, 0x214eu, 0x4b85u, 0xba59266953616e09uL)
    }
}

interface IVdsVolumeMF3Impl {
    fun QueryVolumeGuidPathnames(pwszPathArray: COpaquePointer?, pulNumberOfPaths: COpaquePointer?): Int
    fun FormatEx2(pwszFileSystemTypeName: COpaquePointer?, usFileSystemRevision: UShort, ulDesiredUnitAllocationSize: UInt, pwszLabel: COpaquePointer?, Options: UInt, ppAsync: COpaquePointer?): Int
    fun OfflineVolume(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6788faf9u, 0x214eu, 0x4b85u, 0xba59266953616e09uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6788faf9u, 0x214eu, 0x4b85u, 0xba59266953616e09uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMF3Impl).QueryVolumeGuidPathnames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMF3Impl).FormatEx2(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsVolumeMF3Impl).OfflineVolume() } },
            ))
        }
    }
}

private fun abiIVdsVolumeOnline_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVdsVolumeOnline(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Online(): Int = checkHresult(abiIVdsVolumeOnline_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be2275au, 0xb315u, 0x4f70u, 0x9e44879b3a2a53f2uL)
    }
}

interface IVdsVolumeOnlineImpl {
    fun Online(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1be2275au, 0xb315u, 0x4f70u, 0x9e44879b3a2a53f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1be2275au, 0xb315u, 0x4f70u, 0x9e44879b3a2a53f2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVdsVolumeOnlineImpl).Online() } },
            ))
        }
    }
}

private fun abiIVdsVolumePlex_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolumePlex_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolumePlex_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVdsVolumePlex_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IVdsVolumePlex(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperties(pPlexProperties: CPointer<*>?): Int = checkHresult(abiIVdsVolumePlex_3(ptr, pPlexProperties))
    fun GetProperties(pPlexProperties: CValuesRef<*>?): Int = memScoped { GetProperties(pPlexProperties?.getPointer(this)) }
    fun GetVolume(ppVolume: CPointer<*>?): Int = checkHresult(abiIVdsVolumePlex_4(ptr, ppVolume))
    fun GetVolume(ppVolume: CValuesRef<*>?): Int = memScoped { GetVolume(ppVolume?.getPointer(this)) }
    fun QueryExtents(ppExtentArray: CPointer<*>?, plNumberOfExtents: CPointer<*>?): Int = checkHresult(abiIVdsVolumePlex_5(ptr, ppExtentArray, plNumberOfExtents))
    fun QueryExtents(ppExtentArray: CValuesRef<*>?, plNumberOfExtents: CValuesRef<*>?): Int = memScoped { QueryExtents(ppExtentArray?.getPointer(this), plNumberOfExtents?.getPointer(this)) }
    fun Repair(pInputDiskArray: CPointer<*>?, lNumberOfDisks: Int, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolumePlex_6(ptr, pInputDiskArray, lNumberOfDisks, ppAsync))
    fun Repair(pInputDiskArray: CValuesRef<*>?, lNumberOfDisks: Int, ppAsync: CValuesRef<*>?): Int = memScoped { Repair(pInputDiskArray?.getPointer(this), lNumberOfDisks, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4daa0135u, 0xe1d1u, 0x40f1u, 0xaaa53cc1e53221c3uL)
    }
}

interface IVdsVolumePlexImpl {
    fun GetProperties(pPlexProperties: COpaquePointer?): Int
    fun GetVolume(ppVolume: COpaquePointer?): Int
    fun QueryExtents(ppExtentArray: COpaquePointer?, plNumberOfExtents: COpaquePointer?): Int
    fun Repair(pInputDiskArray: COpaquePointer?, lNumberOfDisks: Int, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4daa0135u, 0xe1d1u, 0x40f1u, 0xaaa53cc1e53221c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4daa0135u, 0xe1d1u, 0x40f1u, 0xaaa53cc1e53221c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumePlexImpl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumePlexImpl).GetVolume(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVdsVolumePlexImpl).QueryExtents(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IVdsVolumePlexImpl).Repair(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVdsVolumeShrink_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVdsVolumeShrink_4(self: COpaquePointer?, a0: ULong, a1: ULong, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), address(a2))

open class IVdsVolumeShrink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryMaxReclaimableBytes(pullMaxNumberOfReclaimableBytes: CPointer<*>?): Int = checkHresult(abiIVdsVolumeShrink_3(ptr, pullMaxNumberOfReclaimableBytes))
    fun QueryMaxReclaimableBytes(pullMaxNumberOfReclaimableBytes: CValuesRef<*>?): Int = memScoped { QueryMaxReclaimableBytes(pullMaxNumberOfReclaimableBytes?.getPointer(this)) }
    fun Shrink(ullDesiredNumberOfReclaimableBytes: ULong, ullMinNumberOfReclaimableBytes: ULong, ppAsync: CPointer<*>?): Int = checkHresult(abiIVdsVolumeShrink_4(ptr, ullDesiredNumberOfReclaimableBytes, ullMinNumberOfReclaimableBytes, ppAsync))
    fun Shrink(ullDesiredNumberOfReclaimableBytes: ULong, ullMinNumberOfReclaimableBytes: ULong, ppAsync: CValuesRef<*>?): Int = memScoped { Shrink(ullDesiredNumberOfReclaimableBytes, ullMinNumberOfReclaimableBytes, ppAsync?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd68168c9u, 0x82a2u, 0x4f85u, 0xb6e974707c49a58fuL)
    }
}

interface IVdsVolumeShrinkImpl {
    fun QueryMaxReclaimableBytes(pullMaxNumberOfReclaimableBytes: COpaquePointer?): Int
    fun Shrink(ullDesiredNumberOfReclaimableBytes: ULong, ullMinNumberOfReclaimableBytes: ULong, ppAsync: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd68168c9u, 0x82a2u, 0x4f85u, 0xb6e974707c49a58fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd68168c9u, 0x82a2u, 0x4f85u, 0xb6e974707c49a58fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVdsVolumeShrinkImpl).QueryMaxReclaimableBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: COpaquePointer? -> implemented(self) { (it as IVdsVolumeShrinkImpl).Shrink(a0, a1, a2) } },
            ))
        }
    }
}

class VDS_ADVANCEDDISK_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var dwSignature: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val DiskGuid: GUID get() = memberAt(0L)
    }

    var pwszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszPathname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pswzIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var usIdentifierFormat: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var ulNumber: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var pwszSerialNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pwszFirmwareVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pwszManufacturer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pwszModel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ullTotalSize: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var ullAllocatedSize: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var ulLogicalSectorSize: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ulPhysicalSectorSize: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var ulPartitionCount: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var BusType: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var PartitionStyle: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(124L)
    var ulFlags: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var dwDeviceType: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
}

class VDS_ASYNC_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _cp(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var ullOffset: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            val volumeId: GUID get() = memberAt(8L)
        }

        class _cv(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pVolumeUnk: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _bvp(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pVolumeUnk: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _sv(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var ullReclaimedBytes: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        class _cl(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pLunUnk: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _ct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pTargetUnk: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _cpg(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pPortalGroupUnk: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _cvd(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var pVDiskUnk: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val cp: _cp get() = memberAt(0L)
        val cv: _cv get() = memberAt(0L)
        val bvp: _bvp get() = memberAt(0L)
        val sv: _sv get() = memberAt(0L)
        val cl: _cl get() = memberAt(0L)
        val ct: _ct get() = memberAt(0L)
        val cpg: _cpg get() = memberAt(0L)
        val cvd: _cvd get() = memberAt(0L)
    }

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias VDS_ASYNC_OUTPUT_TYPE = Int

const val VDS_ASYNCOUT_UNKNOWN: Int = 0

const val VDS_ASYNCOUT_CREATEVOLUME: Int = 1

const val VDS_ASYNCOUT_EXTENDVOLUME: Int = 2

const val VDS_ASYNCOUT_SHRINKVOLUME: Int = 3

const val VDS_ASYNCOUT_ADDVOLUMEPLEX: Int = 4

const val VDS_ASYNCOUT_BREAKVOLUMEPLEX: Int = 5

const val VDS_ASYNCOUT_REMOVEVOLUMEPLEX: Int = 6

const val VDS_ASYNCOUT_REPAIRVOLUMEPLEX: Int = 7

const val VDS_ASYNCOUT_RECOVERPACK: Int = 8

const val VDS_ASYNCOUT_REPLACEDISK: Int = 9

const val VDS_ASYNCOUT_CREATEPARTITION: Int = 10

const val VDS_ASYNCOUT_CLEAN: Int = 11

const val VDS_ASYNCOUT_CREATELUN: Int = 50

const val VDS_ASYNCOUT_ADDLUNPLEX: Int = 52

const val VDS_ASYNCOUT_REMOVELUNPLEX: Int = 53

const val VDS_ASYNCOUT_EXTENDLUN: Int = 54

const val VDS_ASYNCOUT_SHRINKLUN: Int = 55

const val VDS_ASYNCOUT_RECOVERLUN: Int = 56

const val VDS_ASYNCOUT_LOGINTOTARGET: Int = 60

const val VDS_ASYNCOUT_LOGOUTFROMTARGET: Int = 61

const val VDS_ASYNCOUT_CREATETARGET: Int = 62

const val VDS_ASYNCOUT_CREATEPORTALGROUP: Int = 63

const val VDS_ASYNCOUT_DELETETARGET: Int = 64

const val VDS_ASYNCOUT_ADDPORTAL: Int = 65

const val VDS_ASYNCOUT_REMOVEPORTAL: Int = 66

const val VDS_ASYNCOUT_DELETEPORTALGROUP: Int = 67

const val VDS_ASYNCOUT_FORMAT: Int = 101

const val VDS_ASYNCOUT_CREATE_VDISK: Int = 200

const val VDS_ASYNCOUT_ATTACH_VDISK: Int = 201

const val VDS_ASYNCOUT_COMPACT_VDISK: Int = 202

const val VDS_ASYNCOUT_MERGE_VDISK: Int = 203

const val VDS_ASYNCOUT_EXPAND_VDISK: Int = 204

class VDS_CONTROLLER_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val controllerId: GUID get() = memberAt(4L)
}

class VDS_CONTROLLER_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val id: GUID get() = memberAt(0L)
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var sNumberOfPorts: Short
        get() = memberAt<ShortVar>(40L).value
        set(value) {
            memberAt<ShortVar>(40L).value = value
        }
}

typealias VDS_CONTROLLER_STATUS = Int

const val VDS_CS_UNKNOWN: Int = 0

const val VDS_CS_ONLINE: Int = 1

const val VDS_CS_NOT_READY: Int = 2

const val VDS_CS_OFFLINE: Int = 4

const val VDS_CS_FAILED: Int = 5

const val VDS_CS_REMOVED: Int = 8

class VDS_CREATE_VDISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val UniqueId: GUID get() = memberAt(0L)
    var MaximumSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var BlockSizeInBytes: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SectorSizeInBytes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pParentPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pSourcePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class VDS_DISK_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val diskId: GUID get() = memberAt(0L)
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ullOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    val volumeId: GUID get() = memberAt(40L)
    val plexId: GUID get() = memberAt(56L)
    var memberIdx: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias VDS_DISK_EXTENT_TYPE = Int

const val VDS_DET_UNKNOWN: Int = 0

const val VDS_DET_FREE: Int = 1

const val VDS_DET_DATA: Int = 2

const val VDS_DET_OEM: Int = 3

const val VDS_DET_ESP: Int = 4

const val VDS_DET_MSR: Int = 5

const val VDS_DET_LDM: Int = 6

const val VDS_DET_CLUSTER: Int = 7

const val VDS_DET_UNUSABLE: Int = 32767

typealias VDS_DISK_FLAG = Int

const val VDS_DF_AUDIO_CD: Int = 1

const val VDS_DF_HOTSPARE: Int = 2

const val VDS_DF_RESERVE_CAPABLE: Int = 4

const val VDS_DF_MASKED: Int = 8

const val VDS_DF_STYLE_CONVERTIBLE: Int = 16

const val VDS_DF_CLUSTERED: Int = 32

const val VDS_DF_READ_ONLY: Int = 64

const val VDS_DF_SYSTEM_DISK: Int = 128

const val VDS_DF_BOOT_DISK: Int = 256

const val VDS_DF_PAGEFILE_DISK: Int = 512

const val VDS_DF_HIBERNATIONFILE_DISK: Int = 1024

const val VDS_DF_CRASHDUMP_DISK: Int = 2048

const val VDS_DF_HAS_ARC_PATH: Int = 4096

const val VDS_DF_DYNAMIC: Int = 8192

const val VDS_DF_BOOT_FROM_DISK: Int = 16384

const val VDS_DF_CURRENT_READ_ONLY: Int = 32768

const val VDS_DF_REFS_NOT_SUPPORTED: Int = 65536

class VDS_DISK_FREE_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val diskId: GUID get() = memberAt(0L)
    var ullOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class VDS_DISK_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val diskId: GUID get() = memberAt(4L)
}

typealias VDS_DISK_OFFLINE_REASON = Int

const val VDSDiskOfflineReasonNone: Int = 0

const val VDSDiskOfflineReasonPolicy: Int = 1

const val VDSDiskOfflineReasonRedundantPath: Int = 2

const val VDSDiskOfflineReasonSnapshot: Int = 3

const val VDSDiskOfflineReasonCollision: Int = 4

const val VDSDiskOfflineReasonResourceExhaustion: Int = 5

const val VDSDiskOfflineReasonWriteFailure: Int = 6

const val VDSDiskOfflineReasonDIScan: Int = 7

const val VDSDiskOfflineReasonLostDataPersistence: Int = 8

class VDS_DISK_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var dwSignature: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val DiskGuid: GUID get() = memberAt(0L)
    }

    val id: GUID get() = memberAt(0L)
    var status: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ReserveMode: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dwDeviceType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwMediaType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ulBytesPerSector: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulSectorsPerTrack: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulTracksPerCylinder: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var BusType: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var PartitionStyle: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(72L)
    var pwszDiskAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pwszAdaptorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pwszDevicePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class VDS_DISK_PROP2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var dwSignature: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val DiskGuid: GUID get() = memberAt(0L)
    }

    val id: GUID get() = memberAt(0L)
    var status: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var OfflineReason: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ReserveMode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwDeviceType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwMediaType: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ulBytesPerSector: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulSectorsPerTrack: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulTracksPerCylinder: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var BusType: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var PartitionStyle: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(72L)
    var pwszDiskAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pwszAdaptorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pwszDevicePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pwszLocationPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

typealias VDS_DISK_STATUS = Int

const val VDS_DS_UNKNOWN: Int = 0

const val VDS_DS_ONLINE: Int = 1

const val VDS_DS_NOT_READY: Int = 2

const val VDS_DS_NO_MEDIA: Int = 3

const val VDS_DS_FAILED: Int = 5

const val VDS_DS_MISSING: Int = 6

const val VDS_DS_OFFLINE: Int = 4

class VDS_DRIVE_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val id: GUID get() = memberAt(0L)
    val LunId: GUID get() = memberAt(16L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var bUsed: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

typealias VDS_DRIVE_FLAG = Int

const val VDS_DRF_HOTSPARE: Int = 1

const val VDS_DRF_ASSIGNED: Int = 2

const val VDS_DRF_UNASSIGNED: Int = 4

const val VDS_DRF_HOTSPARE_IN_USE: Int = 8

const val VDS_DRF_HOTSPARE_STANDBY: Int = 16

typealias VDS_DRIVE_LETTER_FLAG = Int

const val VDS_DLF_NON_PERSISTENT: Int = 1

class VDS_DRIVE_LETTER_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wcLetter: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val volumeId: GUID get() = memberAt(8L)
}

class VDS_DRIVE_LETTER_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var wcLetter: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val volumeId: GUID get() = memberAt(4L)
    var ulFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var bUsed: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class VDS_DRIVE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val driveId: GUID get() = memberAt(4L)
}

class VDS_DRIVE_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val id: GUID get() = memberAt(0L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var sInternalBusNumber: Short
        get() = memberAt<ShortVar>(52L).value
        set(value) {
            memberAt<ShortVar>(52L).value = value
        }
    var sSlotNumber: Short
        get() = memberAt<ShortVar>(54L).value
        set(value) {
            memberAt<ShortVar>(54L).value = value
        }
}

class VDS_DRIVE_PROP2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val id: GUID get() = memberAt(0L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var sInternalBusNumber: Short
        get() = memberAt<ShortVar>(52L).value
        set(value) {
            memberAt<ShortVar>(52L).value = value
        }
    var sSlotNumber: Short
        get() = memberAt<ShortVar>(54L).value
        set(value) {
            memberAt<ShortVar>(54L).value = value
        }
    var ulEnclosureNumber: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var busType: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var ulSpindleSpeed: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias VDS_DRIVE_STATUS = Int

const val VDS_DRS_UNKNOWN: Int = 0

const val VDS_DRS_ONLINE: Int = 1

const val VDS_DRS_NOT_READY: Int = 2

const val VDS_DRS_OFFLINE: Int = 4

const val VDS_DRS_FAILED: Int = 5

const val VDS_DRS_REMOVED: Int = 8

typealias VDS_FILE_SYSTEM_FLAG = Int

const val VDS_FSF_SUPPORT_FORMAT: Int = 1

const val VDS_FSF_SUPPORT_QUICK_FORMAT: Int = 2

const val VDS_FSF_SUPPORT_COMPRESS: Int = 4

const val VDS_FSF_SUPPORT_SPECIFY_LABEL: Int = 8

const val VDS_FSF_SUPPORT_MOUNT_POINT: Int = 16

const val VDS_FSF_SUPPORT_REMOVABLE_MEDIA: Int = 32

const val VDS_FSF_SUPPORT_EXTEND: Int = 64

const val VDS_FSF_ALLOCATION_UNIT_512: Int = 65536

const val VDS_FSF_ALLOCATION_UNIT_1K: Int = 131072

const val VDS_FSF_ALLOCATION_UNIT_2K: Int = 262144

const val VDS_FSF_ALLOCATION_UNIT_4K: Int = 524288

const val VDS_FSF_ALLOCATION_UNIT_8K: Int = 1048576

const val VDS_FSF_ALLOCATION_UNIT_16K: Int = 2097152

const val VDS_FSF_ALLOCATION_UNIT_32K: Int = 4194304

const val VDS_FSF_ALLOCATION_UNIT_64K: Int = 8388608

const val VDS_FSF_ALLOCATION_UNIT_128K: Int = 16777216

const val VDS_FSF_ALLOCATION_UNIT_256K: Int = 33554432

typealias VDS_FILE_SYSTEM_FORMAT_SUPPORT_FLAG = Int

const val VDS_FSS_DEFAULT: Int = 1

const val VDS_FSS_PREVIOUS_REVISION: Int = 2

const val VDS_FSS_RECOMMENDED: Int = 4

class VDS_FILE_SYSTEM_FORMAT_SUPPORT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(204, 4)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usRevision: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ulDefaultUnitAllocationSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val rgulAllowedUnitAllocationSizes: CPointer<UIntVar> get() = arrayMemberAt(12L)
    val wszName: CPointer<UShortVar> get() = arrayMemberAt(140L)
}

class VDS_FILE_SYSTEM_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val volumeId: GUID get() = memberAt(4L)
    var dwPercentCompleted: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class VDS_FILE_SYSTEM_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val volumeId: GUID get() = memberAt(4L)
    var ulFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ullTotalAllocationUnits: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ullAvailableAllocationUnits: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ulAllocationUnitSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pwszLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias VDS_FILE_SYSTEM_PROP_FLAG = Int

const val VDS_FPF_COMPRESSED: Int = 1

typealias VDS_FILE_SYSTEM_TYPE = Int

const val VDS_FST_UNKNOWN: Int = 0

const val VDS_FST_RAW: Int = 1

const val VDS_FST_FAT: Int = 2

const val VDS_FST_FAT32: Int = 3

const val VDS_FST_NTFS: Int = 4

const val VDS_FST_CDFS: Int = 5

const val VDS_FST_UDF: Int = 6

const val VDS_FST_EXFAT: Int = 7

const val VDS_FST_CSVFS: Int = 8

const val VDS_FST_REFS: Int = 9

class VDS_FILE_SYSTEM_TYPE_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val wszName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    var ulFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulCompressionFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulMaxLableLength: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pwszIllegalLabelCharSet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias VDS_FORMAT_OPTION_FLAGS = Int

const val VDS_FSOF_NONE: Int = 0

const val VDS_FSOF_FORCE: Int = 1

const val VDS_FSOF_QUICK: Int = 2

const val VDS_FSOF_COMPRESSION: Int = 4

const val VDS_FSOF_DUPLICATE_METADATA: Int = 8

class VDS_HBAPORT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    val id: GUID get() = memberAt(0L)
    val wwnNode: VDS_WWN get() = memberAt(16L)
    val wwnPort: VDS_WWN get() = memberAt(24L)
    var type: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var ulPortSpeed: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulSupportedPortSpeed: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias VDS_HBAPORT_SPEED_FLAG = Int

const val VDS_HSF_UNKNOWN: Int = 0

const val VDS_HSF_1GBIT: Int = 1

const val VDS_HSF_2GBIT: Int = 2

const val VDS_HSF_10GBIT: Int = 4

const val VDS_HSF_4GBIT: Int = 8

const val VDS_HSF_NOT_NEGOTIATED: Int = 32768

typealias VDS_HBAPORT_STATUS = Int

const val VDS_HPS_UNKNOWN: Int = 1

const val VDS_HPS_ONLINE: Int = 2

const val VDS_HPS_OFFLINE: Int = 3

const val VDS_HPS_BYPASSED: Int = 4

const val VDS_HPS_DIAGNOSTICS: Int = 5

const val VDS_HPS_LINKDOWN: Int = 6

const val VDS_HPS_ERROR: Int = 7

const val VDS_HPS_LOOPBACK: Int = 8

typealias VDS_HBAPORT_TYPE = Int

const val VDS_HPT_UNKNOWN: Int = 1

const val VDS_HPT_OTHER: Int = 2

const val VDS_HPT_NOTPRESENT: Int = 3

const val VDS_HPT_NPORT: Int = 5

const val VDS_HPT_NLPORT: Int = 6

const val VDS_HPT_FLPORT: Int = 7

const val VDS_HPT_FPORT: Int = 8

const val VDS_HPT_EPORT: Int = 9

const val VDS_HPT_GPORT: Int = 10

const val VDS_HPT_LPORT: Int = 20

const val VDS_HPT_PTP: Int = 21

typealias VDS_HEALTH = Int

const val VDS_H_UNKNOWN: Int = 0

const val VDS_H_HEALTHY: Int = 1

const val VDS_H_REBUILDING: Int = 2

const val VDS_H_STALE: Int = 3

const val VDS_H_FAILING: Int = 4

const val VDS_H_FAILING_REDUNDANCY: Int = 5

const val VDS_H_FAILED_REDUNDANCY: Int = 6

const val VDS_H_FAILED_REDUNDANCY_FAILING: Int = 7

const val VDS_H_FAILED: Int = 8

const val VDS_H_REPLACED: Int = 9

const val VDS_H_PENDING_FAILURE: Int = 10

const val VDS_H_DEGRADED: Int = 11

class VDS_HINTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var ullHintMask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullExpectedMaximumSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ulOptimalReadSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulOptimalReadAlignment: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulOptimalWriteSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulOptimalWriteAlignment: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulMaximumDriveCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulStripeSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var bFastCrashRecoveryRequired: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var bMostlyReads: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var bOptimizeForSequentialReads: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var bOptimizeForSequentialWrites: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var bRemapEnabled: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var bReadBackVerifyEnabled: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var bWriteThroughCachingEnabled: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var bHardwareChecksumEnabled: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var bIsYankable: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(76L).value
        set(value) {
            memberAt<ShortVar>(76L).value = value
        }
}

class VDS_HINTS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var ullHintMask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullExpectedMaximumSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ulOptimalReadSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulOptimalReadAlignment: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulOptimalWriteSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulOptimalWriteAlignment: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulMaximumDriveCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulStripeSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulReserved1: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulReserved2: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ulReserved3: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var bFastCrashRecoveryRequired: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var bMostlyReads: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var bOptimizeForSequentialReads: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var bOptimizeForSequentialWrites: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var bRemapEnabled: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var bReadBackVerifyEnabled: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var bWriteThroughCachingEnabled: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var bHardwareChecksumEnabled: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var bIsYankable: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var bAllocateHotSpare: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var bUseMirroredCache: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var bReadCachingEnabled: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var bWriteCachingEnabled: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var bMediaScanEnabled: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var bConsistencyCheckEnabled: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var BusType: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var bReserved1: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var bReserved2: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var bReserved3: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(128L).value
        set(value) {
            memberAt<ShortVar>(128L).value = value
        }
}

typealias VDS_HWPROVIDER_TYPE = Int

const val VDS_HWT_UNKNOWN: Int = 0

const val VDS_HWT_PCI_RAID: Int = 1

const val VDS_HWT_FIBRE_CHANNEL: Int = 2

const val VDS_HWT_ISCSI: Int = 3

const val VDS_HWT_SAS: Int = 4

const val VDS_HWT_HYBRID: Int = 5

class VDS_INPUT_DISK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val diskId: GUID get() = memberAt(0L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val plexId: GUID get() = memberAt(24L)
    var memberIdx: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class VDS_INTERCONNECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var m_addressType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var m_cbPort: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_pbPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var m_cbAddress: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var m_pbAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias VDS_INTERCONNECT_ADDRESS_TYPE = Int

const val VDS_IA_UNKNOWN: Int = 0

const val VDS_IA_FCFS: Int = 1

const val VDS_IA_FCPH: Int = 2

const val VDS_IA_FCPH3: Int = 3

const val VDS_IA_MAC: Int = 4

const val VDS_IA_SCSI: Int = 5

typealias VDS_INTERCONNECT_FLAG = Int

const val VDS_ITF_PCI_RAID: Int = 1

const val VDS_ITF_FIBRE_CHANNEL: Int = 2

const val VDS_ITF_ISCSI: Int = 4

const val VDS_ITF_SAS: Int = 8

class VDS_IPADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ipv4Address: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ipv6Address: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var ulIpv6FlowInfo: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulIpv6ScopeId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val wszTextAddress: CPointer<UShortVar> get() = arrayMemberAt(32L)
    var ulPort: UInt
        get() = memberAt<UIntVar>(548L).value
        set(value) {
            memberAt<UIntVar>(548L).value = value
        }
}

typealias VDS_IPADDRESS_TYPE = Int

const val VDS_IPT_TEXT: Int = 0

const val VDS_IPT_IPV4: Int = 1

const val VDS_IPT_IPV6: Int = 2

const val VDS_IPT_EMPTY: Int = 3

typealias VDS_ISCSI_AUTH_TYPE = Int

const val VDS_IAT_NONE: Int = 0

const val VDS_IAT_CHAP: Int = 1

const val VDS_IAT_MUTUAL_CHAP: Int = 2

class VDS_ISCSI_INITIATOR_ADAPTER_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val id: GUID get() = memberAt(0L)
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class VDS_ISCSI_INITIATOR_PORTAL_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(572, 4)

    val id: GUID get() = memberAt(0L)
    val address: VDS_IPADDRESS get() = memberAt(16L)
    var ulPortIndex: UInt
        get() = memberAt<UIntVar>(568L).value
        set(value) {
            memberAt<UIntVar>(568L).value = value
        }
}

typealias VDS_ISCSI_IPSEC_FLAG = Int

const val VDS_IIF_VALID: Int = 1

const val VDS_IIF_IKE: Int = 2

const val VDS_IIF_MAIN_MODE: Int = 4

const val VDS_IIF_AGGRESSIVE_MODE: Int = 8

const val VDS_IIF_PFS_ENABLE: Int = 16

const val VDS_IIF_TRANSPORT_MODE_PREFERRED: Int = 32

const val VDS_IIF_TUNNEL_MODE_PREFERRED: Int = 64

class VDS_ISCSI_IPSEC_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulKeySize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias VDS_ISCSI_LOGIN_FLAG = Int

const val VDS_ILF_REQUIRE_IPSEC: Int = 1

const val VDS_ILF_MULTIPATH_ENABLED: Int = 2

typealias VDS_ISCSI_LOGIN_TYPE = Int

const val VDS_ILT_MANUAL: Int = 0

const val VDS_ILT_PERSISTENT: Int = 1

const val VDS_ILT_BOOT: Int = 2

class VDS_ISCSI_PORTALGROUP_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val id: GUID get() = memberAt(0L)
    var tag: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class VDS_ISCSI_PORTAL_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(572, 4)

    val id: GUID get() = memberAt(0L)
    val address: VDS_IPADDRESS get() = memberAt(16L)
    var status: Int
        get() = memberAt<IntVar>(568L).value
        set(value) {
            memberAt<IntVar>(568L).value = value
        }
}

typealias VDS_ISCSI_PORTAL_STATUS = Int

const val VDS_IPS_UNKNOWN: Int = 0

const val VDS_IPS_ONLINE: Int = 1

const val VDS_IPS_NOT_READY: Int = 2

const val VDS_IPS_OFFLINE: Int = 4

const val VDS_IPS_FAILED: Int = 5

class VDS_ISCSI_SHARED_SECRET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pSharedSecret: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulSharedSecretSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class VDS_ISCSI_TARGET_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val id: GUID get() = memberAt(0L)
    var pwszIscsiName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var bChapEnabled: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias VDS_LOADBALANCE_POLICY_ENUM = Int

const val VDS_LBP_UNKNOWN: Int = 0

const val VDS_LBP_FAILOVER: Int = 1

const val VDS_LBP_ROUND_ROBIN: Int = 2

const val VDS_LBP_ROUND_ROBIN_WITH_SUBSET: Int = 3

const val VDS_LBP_DYN_LEAST_QUEUE_DEPTH: Int = 4

const val VDS_LBP_WEIGHTED_PATHS: Int = 5

const val VDS_LBP_LEAST_BLOCKS: Int = 6

const val VDS_LBP_VENDOR_SPECIFIC: Int = 7

typealias VDS_LUN_FLAG = Int

const val VDS_LF_LBN_REMAP_ENABLED: Int = 1

const val VDS_LF_READ_BACK_VERIFY_ENABLED: Int = 2

const val VDS_LF_WRITE_THROUGH_CACHING_ENABLED: Int = 4

const val VDS_LF_HARDWARE_CHECKSUM_ENABLED: Int = 8

const val VDS_LF_READ_CACHE_ENABLED: Int = 16

const val VDS_LF_WRITE_CACHE_ENABLED: Int = 32

const val VDS_LF_MEDIA_SCAN_ENABLED: Int = 64

const val VDS_LF_CONSISTENCY_CHECK_ENABLED: Int = 128

const val VDS_LF_SNAPSHOT: Int = 256

class VDS_LUN_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var m_version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_DeviceType: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var m_DeviceTypeModifier: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var m_bCommandQueueing: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var m_BusType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var m_szVendorId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var m_szProductId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var m_szProductRevision: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var m_szSerialNumber: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val m_diskSignature: GUID get() = memberAt(48L)
    val m_deviceIdDescriptor: VDS_STORAGE_DEVICE_ID_DESCRIPTOR get() = memberAt(64L)
    var m_cInterconnects: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var m_rgInterconnects: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class VDS_LUN_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val LunId: GUID get() = memberAt(4L)
}

typealias VDS_LUN_PLEX_FLAG = Int

const val VDS_LPF_LBN_REMAP_ENABLED: Int = 1

class VDS_LUN_PLEX_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val id: GUID get() = memberAt(0L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var TransitionState: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulStripeSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(48L).value
        set(value) {
            memberAt<ShortVar>(48L).value = value
        }
}

typealias VDS_LUN_PLEX_STATUS = Int

const val VDS_LPS_UNKNOWN: Int = 0

const val VDS_LPS_ONLINE: Int = 1

const val VDS_LPS_NOT_READY: Int = 2

const val VDS_LPS_OFFLINE: Int = 4

const val VDS_LPS_FAILED: Int = 5

typealias VDS_LUN_PLEX_TYPE = Int

const val VDS_LPT_UNKNOWN: Int = 0

const val VDS_LPT_SIMPLE: Int = 10

const val VDS_LPT_SPAN: Int = 11

const val VDS_LPT_STRIPE: Int = 12

const val VDS_LPT_PARITY: Int = 14

const val VDS_LPT_RAID2: Int = 15

const val VDS_LPT_RAID3: Int = 16

const val VDS_LPT_RAID4: Int = 17

const val VDS_LPT_RAID5: Int = 18

const val VDS_LPT_RAID6: Int = 19

const val VDS_LPT_RAID03: Int = 21

const val VDS_LPT_RAID05: Int = 22

const val VDS_LPT_RAID10: Int = 23

const val VDS_LPT_RAID15: Int = 24

const val VDS_LPT_RAID30: Int = 25

const val VDS_LPT_RAID50: Int = 26

const val VDS_LPT_RAID53: Int = 28

const val VDS_LPT_RAID60: Int = 29

class VDS_LUN_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val id: GUID get() = memberAt(0L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwszUnmaskingList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var TransitionState: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(68L).value
        set(value) {
            memberAt<ShortVar>(68L).value = value
        }
}

typealias VDS_LUN_RESERVE_MODE = Int

const val VDS_LRM_NONE: Int = 0

const val VDS_LRM_EXCLUSIVE_RW: Int = 1

const val VDS_LRM_EXCLUSIVE_RO: Int = 2

const val VDS_LRM_SHARED_RO: Int = 3

const val VDS_LRM_SHARED_RW: Int = 4

typealias VDS_LUN_STATUS = Int

const val VDS_LS_UNKNOWN: Int = 0

const val VDS_LS_ONLINE: Int = 1

const val VDS_LS_NOT_READY: Int = 2

const val VDS_LS_OFFLINE: Int = 4

const val VDS_LS_FAILED: Int = 5

typealias VDS_LUN_TYPE = Int

const val VDS_LT_UNKNOWN: Int = 0

const val VDS_LT_DEFAULT: Int = 1

const val VDS_LT_FAULT_TOLERANT: Int = 2

const val VDS_LT_NON_FAULT_TOLERANT: Int = 3

const val VDS_LT_SIMPLE: Int = 10

const val VDS_LT_SPAN: Int = 11

const val VDS_LT_STRIPE: Int = 12

const val VDS_LT_MIRROR: Int = 13

const val VDS_LT_PARITY: Int = 14

const val VDS_LT_RAID2: Int = 15

const val VDS_LT_RAID3: Int = 16

const val VDS_LT_RAID4: Int = 17

const val VDS_LT_RAID5: Int = 18

const val VDS_LT_RAID6: Int = 19

const val VDS_LT_RAID01: Int = 20

const val VDS_LT_RAID03: Int = 21

const val VDS_LT_RAID05: Int = 22

const val VDS_LT_RAID10: Int = 23

const val VDS_LT_RAID15: Int = 24

const val VDS_LT_RAID30: Int = 25

const val VDS_LT_RAID50: Int = 26

const val VDS_LT_RAID51: Int = 27

const val VDS_LT_RAID53: Int = 28

const val VDS_LT_RAID60: Int = 29

const val VDS_LT_RAID61: Int = 30

typealias VDS_MAINTENANCE_OPERATION = Int

const val BlinkLight: Int = 1

const val BeepAlarm: Int = 2

const val SpinDown: Int = 3

const val SpinUp: Int = 4

const val Ping: Int = 5

class VDS_MOUNT_POINT_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val volumeId: GUID get() = memberAt(4L)
}

typealias VDS_NF_CONTROLLER = UInt

const val VDS_NF_CONTROLLER_ARRIVE: UInt = 0x67u

const val VDS_NF_CONTROLLER_DEPART: UInt = 0x68u

const val VDS_NF_CONTROLLER_MODIFY: UInt = 0x15eu

const val VDS_NF_CONTROLLER_REMOVED: UInt = 0x15fu

typealias VDS_NF_DISK = UInt

const val VDS_NF_DISK_ARRIVE: UInt = 0x8u

const val VDS_NF_DISK_DEPART: UInt = 0x9u

const val VDS_NF_DISK_MODIFY: UInt = 0xau

typealias VDS_NF_DRIVE = UInt

const val VDS_NF_DRIVE_ARRIVE: UInt = 0x69u

const val VDS_NF_DRIVE_DEPART: UInt = 0x6au

const val VDS_NF_DRIVE_MODIFY: UInt = 0x6bu

const val VDS_NF_DRIVE_REMOVED: UInt = 0x162u

typealias VDS_NF_FILE_SYSTEM = UInt

const val VDS_NF_FILE_SYSTEM_MODIFY: UInt = 0xcbu

const val VDS_NF_FILE_SYSTEM_FORMAT_PROGRESS: UInt = 0xccu

typealias VDS_NF_LUN = UInt

const val VDS_NF_LUN_ARRIVE: UInt = 0x6cu

const val VDS_NF_LUN_DEPART: UInt = 0x6du

const val VDS_NF_LUN_MODIFY: UInt = 0x6eu

typealias VDS_NF_PACK = UInt

const val VDS_NF_PACK_ARRIVE: UInt = 0x1u

const val VDS_NF_PACK_DEPART: UInt = 0x2u

const val VDS_NF_PACK_MODIFY: UInt = 0x3u

typealias VDS_NF_PORT = UInt

const val VDS_NF_PORT_ARRIVE: UInt = 0x79u

const val VDS_NF_PORT_DEPART: UInt = 0x7au

const val VDS_NF_PORT_MODIFY: UInt = 0x160u

const val VDS_NF_PORT_REMOVED: UInt = 0x161u

class VDS_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        val Pack: VDS_PACK_NOTIFICATION get() = memberAt(0L)
        val Disk: VDS_DISK_NOTIFICATION get() = memberAt(0L)
        val Volume: VDS_VOLUME_NOTIFICATION get() = memberAt(0L)
        val Partition: VDS_PARTITION_NOTIFICATION get() = memberAt(0L)
        val Letter: VDS_DRIVE_LETTER_NOTIFICATION get() = memberAt(0L)
        val FileSystem: VDS_FILE_SYSTEM_NOTIFICATION get() = memberAt(0L)
        val MountPoint: VDS_MOUNT_POINT_NOTIFICATION get() = memberAt(0L)
        val SubSystem: VDS_SUB_SYSTEM_NOTIFICATION get() = memberAt(0L)
        val Controller: VDS_CONTROLLER_NOTIFICATION get() = memberAt(0L)
        val Drive: VDS_DRIVE_NOTIFICATION get() = memberAt(0L)
        val Lun: VDS_LUN_NOTIFICATION get() = memberAt(0L)
        val Port: VDS_PORT_NOTIFICATION get() = memberAt(0L)
        val Portal: VDS_PORTAL_NOTIFICATION get() = memberAt(0L)
        val Target: VDS_TARGET_NOTIFICATION get() = memberAt(0L)
        val PortalGroup: VDS_PORTAL_GROUP_NOTIFICATION get() = memberAt(0L)
        val Service: VDS_SERVICE_NOTIFICATION get() = memberAt(0L)
    }

    var objectType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias VDS_NOTIFICATION_TARGET_TYPE = Int

const val VDS_NTT_UNKNOWN: Int = 0

const val VDS_NTT_PACK: Int = 10

const val VDS_NTT_VOLUME: Int = 11

const val VDS_NTT_DISK: Int = 13

const val VDS_NTT_PARTITION: Int = 60

const val VDS_NTT_DRIVE_LETTER: Int = 61

const val VDS_NTT_FILE_SYSTEM: Int = 62

const val VDS_NTT_MOUNT_POINT: Int = 63

const val VDS_NTT_SUB_SYSTEM: Int = 30

const val VDS_NTT_CONTROLLER: Int = 31

const val VDS_NTT_DRIVE: Int = 32

const val VDS_NTT_LUN: Int = 33

const val VDS_NTT_PORT: Int = 35

const val VDS_NTT_PORTAL: Int = 36

const val VDS_NTT_TARGET: Int = 37

const val VDS_NTT_PORTAL_GROUP: Int = 38

const val VDS_NTT_SERVICE: Int = 200

typealias VDS_OBJECT_TYPE = Int

const val VDS_OT_UNKNOWN: Int = 0

const val VDS_OT_PROVIDER: Int = 1

const val VDS_OT_PACK: Int = 10

const val VDS_OT_VOLUME: Int = 11

const val VDS_OT_VOLUME_PLEX: Int = 12

const val VDS_OT_DISK: Int = 13

const val VDS_OT_SUB_SYSTEM: Int = 30

const val VDS_OT_CONTROLLER: Int = 31

const val VDS_OT_DRIVE: Int = 32

const val VDS_OT_LUN: Int = 33

const val VDS_OT_LUN_PLEX: Int = 34

const val VDS_OT_PORT: Int = 35

const val VDS_OT_PORTAL: Int = 36

const val VDS_OT_TARGET: Int = 37

const val VDS_OT_PORTAL_GROUP: Int = 38

const val VDS_OT_STORAGE_POOL: Int = 39

const val VDS_OT_HBAPORT: Int = 90

const val VDS_OT_INIT_ADAPTER: Int = 91

const val VDS_OT_INIT_PORTAL: Int = 92

const val VDS_OT_ASYNC: Int = 100

const val VDS_OT_ENUM: Int = 101

const val VDS_OT_VDISK: Int = 200

const val VDS_OT_OPEN_VDISK: Int = 201

typealias VDS_PACK_FLAG = Int

const val VDS_PKF_FOREIGN: Int = 1

const val VDS_PKF_NOQUORUM: Int = 2

const val VDS_PKF_POLICY: Int = 4

const val VDS_PKF_CORRUPTED: Int = 8

const val VDS_PKF_ONLINE_ERROR: Int = 16

class VDS_PACK_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val packId: GUID get() = memberAt(4L)
}

class VDS_PACK_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val id: GUID get() = memberAt(0L)
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias VDS_PACK_STATUS = Int

const val VDS_PS_UNKNOWN: Int = 0

const val VDS_PS_ONLINE: Int = 1

const val VDS_PS_OFFLINE: Int = 4

typealias VDS_PARTITION_FLAG = Int

const val VDS_PTF_SYSTEM: Int = 1

class VDS_PARTITION_INFORMATION_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(112, 8)

        val Mbr: VDS_PARTITION_INFO_MBR get() = memberAt(0L)
        val Gpt: VDS_PARTITION_INFO_GPT get() = memberAt(0L)
    }

    var dwPartitionStyle: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ullStartingOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ullPartitionLength: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwPartitionNumber: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var bRewritePartition: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

class VDS_PARTITION_INFO_GPT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val partitionType: GUID get() = memberAt(0L)
    val partitionId: GUID get() = memberAt(16L)
    var attributes: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    val name: CPointer<UShortVar> get() = arrayMemberAt(40L)
}

class VDS_PARTITION_INFO_MBR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var partitionType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bootIndicator: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var recognizedPartition: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var hiddenSectors: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class VDS_PARTITION_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val diskId: GUID get() = memberAt(4L)
    var ullOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class VDS_PARTITION_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(112, 8)

        val Mbr: VDS_PARTITION_INFO_MBR get() = memberAt(0L)
        val Gpt: VDS_PARTITION_INFO_GPT get() = memberAt(0L)
    }

    var PartitionStyle: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulPartitionNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ullOffset: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

typealias VDS_PARTITION_STYLE = Int

const val VDS_PST_UNKNOWN: Int = 0

const val VDS_PST_MBR: Int = 1

const val VDS_PST_GPT: Int = 2

class VDS_PATH_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ullSourceId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ullPathId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class VDS_PATH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val controllerPortId: GUID get() = memberAt(0L)
        val targetPortalId: GUID get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val hbaPortId: GUID get() = memberAt(0L)
        val initiatorAdapterId: GUID get() = memberAt(0L)
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pHbaPortProp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pInitiatorPortalIpAddr: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val pathId: VDS_PATH_ID get() = memberAt(0L)
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(40L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(56L)
}

class VDS_PATH_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val pathId: VDS_PATH_ID get() = memberAt(0L)
    var bPrimaryPath: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ulWeight: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias VDS_PATH_STATUS = Int

const val VDS_MPS_UNKNOWN: Int = 0

const val VDS_MPS_ONLINE: Int = 1

const val VDS_MPS_FAILED: Int = 5

const val VDS_MPS_STANDBY: Int = 7

class VDS_POOL_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var ullAttributeMask: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var raidType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var busType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pwszIntendedUsage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var bSpinDown: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bIsThinProvisioned: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var ullProvisionedSpace: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var bNoSinglePointOfFailure: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var ulDataRedundancyMax: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ulDataRedundancyMin: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulDataRedundancyDefault: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulPackageRedundancyMax: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulPackageRedundancyMin: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ulPackageRedundancyDefault: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ulStripeSize: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ulStripeSizeMax: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var ulStripeSizeMin: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var ulDefaultStripeSize: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ulNumberOfColumns: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var ulNumberOfColumnsMax: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var ulNumberOfColumnsMin: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var ulDefaultNumberofColumns: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ulDataAvailabilityHint: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var ulAccessRandomnessHint: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var ulAccessDirectionHint: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ulAccessSizeHint: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var ulAccessLatencyHint: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var ulAccessBandwidthWeightHint: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var ulStorageCostHint: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var ulStorageEfficiencyHint: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var ulNumOfCustomAttributes: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var pPoolCustomAttributes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var bReserved1: Int
        get() = memberAt<IntVar>(144L).value
        set(value) {
            memberAt<IntVar>(144L).value = value
        }
    var bReserved2: Int
        get() = memberAt<IntVar>(148L).value
        set(value) {
            memberAt<IntVar>(148L).value = value
        }
    var ulReserved1: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var ulReserved2: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var ullReserved1: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    var ullReserved2: ULong
        get() = memberAt<ULongVar>(168L).value
        set(value) {
            memberAt<ULongVar>(168L).value = value
        }
}

class VDS_POOL_CUSTOM_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VDS_PORTAL_GROUP_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val portalGroupId: GUID get() = memberAt(4L)
}

class VDS_PORTAL_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val portalId: GUID get() = memberAt(4L)
}

class VDS_PORT_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val portId: GUID get() = memberAt(4L)
}

class VDS_PORT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val id: GUID get() = memberAt(0L)
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias VDS_PORT_STATUS = Int

const val VDS_PRS_UNKNOWN: Int = 0

const val VDS_PRS_ONLINE: Int = 1

const val VDS_PRS_NOT_READY: Int = 2

const val VDS_PRS_OFFLINE: Int = 4

const val VDS_PRS_FAILED: Int = 5

const val VDS_PRS_REMOVED: Int = 8

typealias VDS_PROVIDER_FLAG = Int

const val VDS_PF_DYNAMIC: Int = 1

const val VDS_PF_INTERNAL_HARDWARE_PROVIDER: Int = 2

const val VDS_PF_ONE_DISK_ONLY_PER_PACK: Int = 4

const val VDS_PF_ONE_PACK_ONLINE_ONLY: Int = 8

const val VDS_PF_VOLUME_SPACE_MUST_BE_CONTIGUOUS: Int = 16

const val VDS_PF_SUPPORT_DYNAMIC: Int = -2147483648

const val VDS_PF_SUPPORT_FAULT_TOLERANT: Int = 1073741824

const val VDS_PF_SUPPORT_DYNAMIC_1394: Int = 536870912

const val VDS_PF_SUPPORT_MIRROR: Int = 32

const val VDS_PF_SUPPORT_RAID5: Int = 64

typealias VDS_PROVIDER_LBSUPPORT_FLAG = Int

const val VDS_LBF_FAILOVER: Int = 1

const val VDS_LBF_ROUND_ROBIN: Int = 2

const val VDS_LBF_ROUND_ROBIN_WITH_SUBSET: Int = 4

const val VDS_LBF_DYN_LEAST_QUEUE_DEPTH: Int = 8

const val VDS_LBF_WEIGHTED_PATHS: Int = 16

const val VDS_LBF_LEAST_BLOCKS: Int = 32

const val VDS_LBF_VENDOR_SPECIFIC: Int = 64

class VDS_PROVIDER_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val id: GUID get() = memberAt(0L)
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val guidVersionId: GUID get() = memberAt(24L)
    var pwszVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulStripeSizeFlags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(60L).value
        set(value) {
            memberAt<ShortVar>(60L).value = value
        }
}

typealias VDS_PROVIDER_TYPE = Int

const val VDS_PT_UNKNOWN: Int = 0

const val VDS_PT_SOFTWARE: Int = 1

const val VDS_PT_HARDWARE: Int = 2

const val VDS_PT_VIRTUALDISK: Int = 3

const val VDS_PT_MAX: Int = 4

typealias VDS_QUERY_PROVIDER_FLAG = Int

const val VDS_QUERY_SOFTWARE_PROVIDERS: Int = 1

const val VDS_QUERY_HARDWARE_PROVIDERS: Int = 2

const val VDS_QUERY_VIRTUALDISK_PROVIDERS: Int = 4

typealias VDS_RAID_TYPE = Int

const val VDS_RT_UNKNOWN: Int = 0

const val VDS_RT_RAID0: Int = 10

const val VDS_RT_RAID1: Int = 11

const val VDS_RT_RAID2: Int = 12

const val VDS_RT_RAID3: Int = 13

const val VDS_RT_RAID4: Int = 14

const val VDS_RT_RAID5: Int = 15

const val VDS_RT_RAID6: Int = 16

const val VDS_RT_RAID01: Int = 17

const val VDS_RT_RAID03: Int = 18

const val VDS_RT_RAID05: Int = 19

const val VDS_RT_RAID10: Int = 20

const val VDS_RT_RAID15: Int = 21

const val VDS_RT_RAID30: Int = 22

const val VDS_RT_RAID50: Int = 23

const val VDS_RT_RAID51: Int = 24

const val VDS_RT_RAID53: Int = 25

const val VDS_RT_RAID60: Int = 26

const val VDS_RT_RAID61: Int = 27

typealias VDS_RECOVER_ACTION = Int

const val VDS_RA_UNKNOWN: Int = 0

const val VDS_RA_REFRESH: Int = 1

const val VDS_RA_RESTART: Int = 2

class VDS_REPARSE_POINT_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val SourceVolumeId: GUID get() = memberAt(0L)
    var pwszPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias VDS_SAN_POLICY = Int

const val VDS_SP_UNKNOWN: Int = 0

const val VDS_SP_ONLINE: Int = 1

const val VDS_SP_OFFLINE_SHARED: Int = 2

const val VDS_SP_OFFLINE: Int = 3

const val VDS_SP_OFFLINE_INTERNAL: Int = 4

const val VDS_SP_MAX: Int = 5

typealias VDS_SERVICE_FLAG = Int

const val VDS_SVF_SUPPORT_DYNAMIC: Int = 1

const val VDS_SVF_SUPPORT_FAULT_TOLERANT: Int = 2

const val VDS_SVF_SUPPORT_GPT: Int = 4

const val VDS_SVF_SUPPORT_DYNAMIC_1394: Int = 8

const val VDS_SVF_CLUSTER_SERVICE_CONFIGURED: Int = 16

const val VDS_SVF_AUTO_MOUNT_OFF: Int = 32

const val VDS_SVF_OS_UNINSTALL_VALID: Int = 64

const val VDS_SVF_EFI: Int = 128

const val VDS_SVF_SUPPORT_MIRROR: Int = 256

const val VDS_SVF_SUPPORT_RAID5: Int = 512

const val VDS_SVF_SUPPORT_REFS: Int = 1024

class VDS_SERVICE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var action: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class VDS_SERVICE_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pwszVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias VDS_STORAGE_BUS_TYPE = Int

const val VDSBusTypeUnknown: Int = 0

const val VDSBusTypeScsi: Int = 1

const val VDSBusTypeAtapi: Int = 2

const val VDSBusTypeAta: Int = 3

const val VDSBusType1394: Int = 4

const val VDSBusTypeSsa: Int = 5

const val VDSBusTypeFibre: Int = 6

const val VDSBusTypeUsb: Int = 7

const val VDSBusTypeRAID: Int = 8

const val VDSBusTypeiScsi: Int = 9

const val VDSBusTypeSas: Int = 10

const val VDSBusTypeSata: Int = 11

const val VDSBusTypeSd: Int = 12

const val VDSBusTypeMmc: Int = 13

const val VDSBusTypeMax: Int = 14

const val VDSBusTypeVirtual: Int = 14

const val VDSBusTypeFileBackedVirtual: Int = 15

const val VDSBusTypeSpaces: Int = 16

const val VDSBusTypeNVMe: Int = 17

const val VDSBusTypeScm: Int = 18

const val VDSBusTypeUfs: Int = 19

const val VDSBusTypeMaxReserved: Int = 127

class VDS_STORAGE_DEVICE_ID_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_cIdentifiers: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_rgIdentifiers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VDS_STORAGE_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var m_CodeSet: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var m_Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var m_cbIdentifier: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var m_rgbIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias VDS_STORAGE_IDENTIFIER_CODE_SET = Int

const val VDSStorageIdCodeSetReserved: Int = 0

const val VDSStorageIdCodeSetBinary: Int = 1

const val VDSStorageIdCodeSetAscii: Int = 2

const val VDSStorageIdCodeSetUtf8: Int = 3

typealias VDS_STORAGE_IDENTIFIER_TYPE = Int

const val VDSStorageIdTypeVendorSpecific: Int = 0

const val VDSStorageIdTypeVendorId: Int = 1

const val VDSStorageIdTypeEUI64: Int = 2

const val VDSStorageIdTypeFCPHName: Int = 3

const val VDSStorageIdTypePortRelative: Int = 4

const val VDSStorageIdTypeTargetPortGroup: Int = 5

const val VDSStorageIdTypeLogicalUnitGroup: Int = 6

const val VDSStorageIdTypeMD5LogicalUnitIdentifier: Int = 7

const val VDSStorageIdTypeScsiNameString: Int = 8

class VDS_STORAGE_POOL_DRIVE_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val id: GUID get() = memberAt(0L)
    var ullSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var bUsed: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class VDS_STORAGE_POOL_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val id: GUID get() = memberAt(0L)
    var status: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ullTotalConsumedSpace: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ullTotalManagedSpace: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var ullRemainingFreeSpace: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
}

typealias VDS_STORAGE_POOL_STATUS = Int

const val VDS_SPS_UNKNOWN: Int = 0

const val VDS_SPS_ONLINE: Int = 1

const val VDS_SPS_NOT_READY: Int = 2

const val VDS_SPS_OFFLINE: Int = 4

typealias VDS_STORAGE_POOL_TYPE = Int

const val VDS_SPT_UNKNOWN: Int = 0

const val VDS_SPT_PRIMORDIAL: Int = 1

const val VDS_SPT_CONCRETE: Int = 2

typealias VDS_SUB_SYSTEM_FLAG = Int

const val VDS_SF_LUN_MASKING_CAPABLE: Int = 1

const val VDS_SF_LUN_PLEXING_CAPABLE: Int = 2

const val VDS_SF_LUN_REMAPPING_CAPABLE: Int = 4

const val VDS_SF_DRIVE_EXTENT_CAPABLE: Int = 8

const val VDS_SF_HARDWARE_CHECKSUM_CAPABLE: Int = 16

const val VDS_SF_RADIUS_CAPABLE: Int = 32

const val VDS_SF_READ_BACK_VERIFY_CAPABLE: Int = 64

const val VDS_SF_WRITE_THROUGH_CACHING_CAPABLE: Int = 128

const val VDS_SF_SUPPORTS_FAULT_TOLERANT_LUNS: Int = 512

const val VDS_SF_SUPPORTS_NON_FAULT_TOLERANT_LUNS: Int = 1024

const val VDS_SF_SUPPORTS_SIMPLE_LUNS: Int = 2048

const val VDS_SF_SUPPORTS_SPAN_LUNS: Int = 4096

const val VDS_SF_SUPPORTS_STRIPE_LUNS: Int = 8192

const val VDS_SF_SUPPORTS_MIRROR_LUNS: Int = 16384

const val VDS_SF_SUPPORTS_PARITY_LUNS: Int = 32768

const val VDS_SF_SUPPORTS_AUTH_CHAP: Int = 65536

const val VDS_SF_SUPPORTS_AUTH_MUTUAL_CHAP: Int = 131072

const val VDS_SF_SUPPORTS_SIMPLE_TARGET_CONFIG: Int = 262144

const val VDS_SF_SUPPORTS_LUN_NUMBER: Int = 524288

const val VDS_SF_SUPPORTS_MIRRORED_CACHE: Int = 1048576

const val VDS_SF_READ_CACHING_CAPABLE: Int = 2097152

const val VDS_SF_WRITE_CACHING_CAPABLE: Int = 4194304

const val VDS_SF_MEDIA_SCAN_CAPABLE: Int = 8388608

const val VDS_SF_CONSISTENCY_CHECK_CAPABLE: Int = 16777216

class VDS_SUB_SYSTEM_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val subSystemId: GUID get() = memberAt(4L)
}

class VDS_SUB_SYSTEM_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val id: GUID get() = memberAt(0L)
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulStripeSizeFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var sNumberOfInternalBuses: Short
        get() = memberAt<ShortVar>(48L).value
        set(value) {
            memberAt<ShortVar>(48L).value = value
        }
    var sMaxNumberOfSlotsEachBus: Short
        get() = memberAt<ShortVar>(50L).value
        set(value) {
            memberAt<ShortVar>(50L).value = value
        }
    var sMaxNumberOfControllers: Short
        get() = memberAt<ShortVar>(52L).value
        set(value) {
            memberAt<ShortVar>(52L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(54L).value
        set(value) {
            memberAt<ShortVar>(54L).value = value
        }
}

class VDS_SUB_SYSTEM_PROP2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val id: GUID get() = memberAt(0L)
    var pwszFriendlyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszIdentification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulStripeSizeFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulSupportedRaidTypeFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var sNumberOfInternalBuses: Short
        get() = memberAt<ShortVar>(52L).value
        set(value) {
            memberAt<ShortVar>(52L).value = value
        }
    var sMaxNumberOfSlotsEachBus: Short
        get() = memberAt<ShortVar>(54L).value
        set(value) {
            memberAt<ShortVar>(54L).value = value
        }
    var sMaxNumberOfControllers: Short
        get() = memberAt<ShortVar>(56L).value
        set(value) {
            memberAt<ShortVar>(56L).value = value
        }
    var sRebuildPriority: Short
        get() = memberAt<ShortVar>(58L).value
        set(value) {
            memberAt<ShortVar>(58L).value = value
        }
    var ulNumberOfEnclosures: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

typealias VDS_SUB_SYSTEM_STATUS = Int

const val VDS_SSS_UNKNOWN: Int = 0

const val VDS_SSS_ONLINE: Int = 1

const val VDS_SSS_NOT_READY: Int = 2

const val VDS_SSS_OFFLINE: Int = 4

const val VDS_SSS_FAILED: Int = 5

const val VDS_SSS_PARTIALLY_MANAGED: Int = 9

typealias VDS_SUB_SYSTEM_SUPPORTED_RAID_TYPE_FLAG = Int

const val VDS_SF_SUPPORTS_RAID2_LUNS: Int = 1

const val VDS_SF_SUPPORTS_RAID3_LUNS: Int = 2

const val VDS_SF_SUPPORTS_RAID4_LUNS: Int = 4

const val VDS_SF_SUPPORTS_RAID5_LUNS: Int = 8

const val VDS_SF_SUPPORTS_RAID6_LUNS: Int = 16

const val VDS_SF_SUPPORTS_RAID01_LUNS: Int = 32

const val VDS_SF_SUPPORTS_RAID03_LUNS: Int = 64

const val VDS_SF_SUPPORTS_RAID05_LUNS: Int = 128

const val VDS_SF_SUPPORTS_RAID10_LUNS: Int = 256

const val VDS_SF_SUPPORTS_RAID15_LUNS: Int = 512

const val VDS_SF_SUPPORTS_RAID30_LUNS: Int = 1024

const val VDS_SF_SUPPORTS_RAID50_LUNS: Int = 2048

const val VDS_SF_SUPPORTS_RAID51_LUNS: Int = 4096

const val VDS_SF_SUPPORTS_RAID53_LUNS: Int = 8192

const val VDS_SF_SUPPORTS_RAID60_LUNS: Int = 16384

const val VDS_SF_SUPPORTS_RAID61_LUNS: Int = 32768

class VDS_TARGET_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val targetId: GUID get() = memberAt(4L)
}

typealias VDS_TRANSITION_STATE = Int

const val VDS_TS_UNKNOWN: Int = 0

const val VDS_TS_STABLE: Int = 1

const val VDS_TS_EXTENDING: Int = 2

const val VDS_TS_SHRINKING: Int = 3

const val VDS_TS_RECONFIGING: Int = 4

const val VDS_TS_RESTRIPING: Int = 5

class VDS_VDISK_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Id: GUID get() = memberAt(0L)
    var State: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val VirtualDeviceType: windows.win32.storage.vhd.VIRTUAL_STORAGE_TYPE get() = memberAt(20L)
    var VirtualSize: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var PhysicalSize: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var pPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pDeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var DiskFlag: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var bIsChild: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var pParentPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias VDS_VDISK_STATE = Int

const val VDS_VST_UNKNOWN: Int = 0

const val VDS_VST_ADDED: Int = 1

const val VDS_VST_OPEN: Int = 2

const val VDS_VST_ATTACH_PENDING: Int = 3

const val VDS_VST_ATTACHED_NOT_OPEN: Int = 4

const val VDS_VST_ATTACHED: Int = 5

const val VDS_VST_DETACH_PENDING: Int = 6

const val VDS_VST_COMPACTING: Int = 7

const val VDS_VST_MERGING: Int = 8

const val VDS_VST_EXPANDING: Int = 9

const val VDS_VST_DELETED: Int = 10

const val VDS_VST_MAX: Int = 11

typealias VDS_VERSION_SUPPORT_FLAG = Int

const val VDS_VSF_1_0: Int = 1

const val VDS_VSF_1_1: Int = 2

const val VDS_VSF_2_0: Int = 4

const val VDS_VSF_2_1: Int = 8

const val VDS_VSF_3_0: Int = 16

typealias VDS_VOLUME_FLAG = Int

const val VDS_VF_SYSTEM_VOLUME: Int = 1

const val VDS_VF_BOOT_VOLUME: Int = 2

const val VDS_VF_ACTIVE: Int = 4

const val VDS_VF_READONLY: Int = 8

const val VDS_VF_HIDDEN: Int = 16

const val VDS_VF_CAN_EXTEND: Int = 32

const val VDS_VF_CAN_SHRINK: Int = 64

const val VDS_VF_PAGEFILE: Int = 128

const val VDS_VF_HIBERNATION: Int = 256

const val VDS_VF_CRASHDUMP: Int = 512

const val VDS_VF_INSTALLABLE: Int = 1024

const val VDS_VF_LBN_REMAP_ENABLED: Int = 2048

const val VDS_VF_FORMATTING: Int = 4096

const val VDS_VF_NOT_FORMATTABLE: Int = 8192

const val VDS_VF_NTFS_NOT_SUPPORTED: Int = 16384

const val VDS_VF_FAT32_NOT_SUPPORTED: Int = 32768

const val VDS_VF_FAT_NOT_SUPPORTED: Int = 65536

const val VDS_VF_NO_DEFAULT_DRIVE_LETTER: Int = 131072

const val VDS_VF_PERMANENTLY_DISMOUNTED: Int = 262144

const val VDS_VF_PERMANENT_DISMOUNT_SUPPORTED: Int = 524288

const val VDS_VF_SHADOW_COPY: Int = 1048576

const val VDS_VF_FVE_ENABLED: Int = 2097152

const val VDS_VF_DIRTY: Int = 4194304

const val VDS_VF_REFS_NOT_SUPPORTED: Int = 8388608

const val VDS_VF_BACKS_BOOT_VOLUME: Int = 16777216

const val VDS_VF_BACKED_BY_WIM_IMAGE: Int = 33554432

class VDS_VOLUME_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var ulEvent: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val volumeId: GUID get() = memberAt(4L)
    val plexId: GUID get() = memberAt(20L)
    var ulPercentCompleted: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class VDS_VOLUME_PLEX_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val id: GUID get() = memberAt(0L)
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var TransitionState: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ulStripeSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulNumberOfMembers: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias VDS_VOLUME_PLEX_STATUS = Int

const val VDS_VPS_UNKNOWN: Int = 0

const val VDS_VPS_ONLINE: Int = 1

const val VDS_VPS_NO_MEDIA: Int = 3

const val VDS_VPS_FAILED: Int = 5

typealias VDS_VOLUME_PLEX_TYPE = Int

const val VDS_VPT_UNKNOWN: Int = 0

const val VDS_VPT_SIMPLE: Int = 10

const val VDS_VPT_SPAN: Int = 11

const val VDS_VPT_STRIPE: Int = 12

const val VDS_VPT_PARITY: Int = 14

class VDS_VOLUME_PROP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val id: GUID get() = memberAt(0L)
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var TransitionState: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RecommendedFileSystemType: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class VDS_VOLUME_PROP2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val id: GUID get() = memberAt(0L)
    var type: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var health: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var TransitionState: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var ullSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RecommendedFileSystemType: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var cbUniqueId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pUniqueId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias VDS_VOLUME_STATUS = Int

const val VDS_VS_UNKNOWN: Int = 0

const val VDS_VS_ONLINE: Int = 1

const val VDS_VS_NO_MEDIA: Int = 3

const val VDS_VS_FAILED: Int = 5

const val VDS_VS_OFFLINE: Int = 4

typealias VDS_VOLUME_TYPE = Int

const val VDS_VT_UNKNOWN: Int = 0

const val VDS_VT_SIMPLE: Int = 10

const val VDS_VT_SPAN: Int = 11

const val VDS_VT_STRIPE: Int = 12

const val VDS_VT_MIRROR: Int = 13

const val VDS_VT_PARITY: Int = 14

class VDS_WWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val rguchWwn: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias __VDS_PARTITION_STYLE = Int

const val VDS_PARTITION_STYLE_MBR: Int = 0

const val VDS_PARTITION_STYLE_GPT: Int = 1

const val VDS_PARTITION_STYLE_RAW: Int = 2

