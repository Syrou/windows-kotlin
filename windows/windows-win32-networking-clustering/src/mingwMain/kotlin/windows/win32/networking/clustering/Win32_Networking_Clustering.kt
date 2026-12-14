@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.clustering

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(406)

const val CLUSTER_VERSION_FLAG_MIXED_MODE: UInt = 0x1u

const val CLUSTER_VERSION_UNKNOWN: UInt = 0xffffffffu

const val NT4_MAJOR_VERSION: UInt = 0x1u

const val NT4SP4_MAJOR_VERSION: UInt = 0x2u

const val NT5_MAJOR_VERSION: UInt = 0x3u

const val NT51_MAJOR_VERSION: UInt = 0x4u

const val NT6_MAJOR_VERSION: UInt = 0x5u

const val NT7_MAJOR_VERSION: UInt = 0x6u

const val NT8_MAJOR_VERSION: UInt = 0x7u

const val NT9_MAJOR_VERSION: UInt = 0x8u

const val NT10_MAJOR_VERSION: UInt = 0x9u

const val NT11_MAJOR_VERSION: UInt = 0xau

const val NT12_MAJOR_VERSION: UInt = 0xbu

const val NT13_MAJOR_VERSION: UInt = 0xcu

const val NT14_MAJOR_VERSION: UInt = 0xeu

const val WS2016_TP4_UPGRADE_VERSION: UInt = 0x6u

const val WS2016_TP5_UPGRADE_VERSION: UInt = 0x7u

const val WS2016_RTM_UPGRADE_VERSION: UInt = 0x8u

const val RS3_UPGRADE_VERSION: UInt = 0x1u

const val RS4_UPGRADE_VERSION: UInt = 0x2u

const val RS5_UPGRADE_VERSION: UInt = 0x3u

const val NINETEEN_H1_UPGRADE_VERSION: UInt = 0x1u

const val NINETEEN_H2_UPGRADE_VERSION: UInt = 0x2u

const val MN_UPGRADE_VERSION: UInt = 0x3u

const val FE_UPGRADE_VERSION: UInt = 0x4u

const val FE_22H2_UPGRADE_VERSION: UInt = 0x5u

const val CA_UPGRADE_VERSION: UInt = 0x1u

const val NI_UPGRADE_VERSION: UInt = 0x2u

const val CU_UPGRADE_VERSION: UInt = 0x3u

const val ZN_UPGRADE_VERSION: UInt = 0x4u

const val GA_UPGRADE_VERSION: UInt = 0x5u

const val GE_UPGRADE_VERSION: UInt = 0x6u

const val DT_UPGRADE_VERSION: UInt = 0x1u

const val SE_UPGRADE_VERSION: UInt = 0x2u

const val HCI_UPGRADE_BIT: UInt = 0x8000u

const val CLUSREG_NAME_MIXED_MODE: String = "MixedMode"

const val CLUSAPI_VERSION_SERVER2008: UInt = 0x600u

const val CLUSAPI_VERSION_SERVER2008R2: UInt = 0x700u

const val CLUSAPI_VERSION_WINDOWS8: UInt = 0x701u

const val CLUSAPI_VERSION_WINDOWSBLUE: UInt = 0x702u

const val CLUSAPI_VERSION_WINTHRESHOLD: UInt = 0x703u

const val CLUSAPI_VERSION_RS3: UInt = 0xa00u

const val CLUSAPI_VERSION_NI: UInt = 0xa0cu

const val CLUSAPI_VERSION_CU: UInt = 0xc03u

const val CLUSAPI_VERSION_ZN: UInt = 0xc04u

const val CLUSAPI_VERSION_GA: UInt = 0xc05u

const val CLUSAPI_VERSION_GE: UInt = 0xc06u

const val CLUSAPI_VERSION_DT: UInt = 0xc07u

const val CLUSAPI_VERSION: UInt = 0xc07u

const val CREATE_CLUSTER_VERSION: UInt = 0x600u

const val CREATE_CLUSTER_MAJOR_VERSION_MASK: UInt = 0xffffff00u

const val MAX_CLUSTERNAME_LENGTH: UInt = 0x3fu

const val CLUSTER_INSTALLED: UInt = 0x1u

const val CLUSTER_CONFIGURED: UInt = 0x2u

const val CLUSTER_RUNNING: UInt = 0x10u

const val CLUS_HYBRID_QUORUM: UInt = 0x400u

const val CLUS_NODE_MAJORITY_QUORUM: UInt = 0x0u

const val CLUSCTL_RESOURCE_STATE_CHANGE_REASON_VERSION_1: UInt = 0x1u

const val CLUSREG_DATABASE_SYNC_WRITE_TO_ALL_NODES: UInt = 0x1u

const val CLUSREG_DATABASE_ISOLATE_READ: UInt = 0x2u

const val CLUSTER_ENUM_ITEM_VERSION_1: UInt = 0x1u

const val CLUSTER_ENUM_ITEM_VERSION: UInt = 0x1u

const val CLUSTER_CREATE_GROUP_INFO_VERSION_1: UInt = 0x1u

const val CLUSTER_CREATE_GROUP_INFO_VERSION: UInt = 0x1u

const val GROUPSET_READY_SETTING_DELAY: UInt = 0x1u

const val GROUPSET_READY_SETTING_ONLINE: UInt = 0x2u

const val GROUPSET_READY_SETTING_OS_HEARTBEAT: UInt = 0x3u

const val GROUPSET_READY_SETTING_APPLICATION_READY: UInt = 0x4u

const val CLUS_GRP_MOVE_ALLOWED: UInt = 0x0u

const val CLUS_GRP_MOVE_LOCKED: UInt = 0x1u

const val CLUSAPI_READ_ACCESS: Int = 1

const val CLUSAPI_CHANGE_ACCESS: Int = 2

const val CLUSAPI_NO_ACCESS: Int = 4

const val CLUSTER_SET_ACCESS_TYPE_ALLOWED: UInt = 0x0u

const val CLUSTER_SET_ACCESS_TYPE_DENIED: UInt = 0x1u

const val CLUSTER_DELETE_ACCESS_CONTROL_ENTRY: UInt = 0x2u

const val CLUSGROUPSET_STATUS_GROUPS_PENDING: ULong = 0x1uL

const val CLUSGROUPSET_STATUS_GROUPS_ONLINE: ULong = 0x2uL

const val CLUSGROUPSET_STATUS_OS_HEARTBEAT: ULong = 0x4uL

const val CLUSGROUPSET_STATUS_APPLICATION_READY: ULong = 0x8uL

const val CLUSTER_AVAILABILITY_SET_CONFIG_V1: UInt = 0x1u

const val CLUSTER_GROUP_ENUM_ITEM_VERSION_1: UInt = 0x1u

const val CLUSTER_GROUP_ENUM_ITEM_VERSION: UInt = 0x1u

const val CLUSTER_RESOURCE_ENUM_ITEM_VERSION_1: UInt = 0x1u

const val CLUSTER_RESOURCE_ENUM_ITEM_VERSION: UInt = 0x1u

const val CLUSAPI_NODE_PAUSE_REMAIN_ON_PAUSED_NODE_ON_MOVE_ERROR: UInt = 0x1u

const val CLUSAPI_NODE_AVOID_PLACEMENT: UInt = 0x2u

const val CLUSAPI_NODE_PAUSE_RETRY_DRAIN_ON_FAILURE: UInt = 0x4u

const val CLUSAPI_NODE_RESUME_FAILBACK_STORAGE: UInt = 0x1u

const val CLUSAPI_NODE_RESUME_FAILBACK_VMS: UInt = 0x2u

const val CLUSAPI_NODE_RESUME_FAILBACK_PINNED_VMS_ONLY: UInt = 0x4u

const val CLUSAPI_NODE_RESUME_FAILBACK_VMS_FORCEFULLY: UInt = 0x8u

const val CLUSGRP_STATUS_LOCKED_MODE: ULong = 0x1uL

const val CLUSGRP_STATUS_PREEMPTED: ULong = 0x2uL

const val CLUSGRP_STATUS_WAITING_IN_QUEUE_FOR_MOVE: ULong = 0x4uL

const val CLUSGRP_STATUS_PHYSICAL_RESOURCES_LACKING: ULong = 0x8uL

const val CLUSGRP_STATUS_WAITING_TO_START: ULong = 0x10uL

const val CLUSGRP_STATUS_EMBEDDED_FAILURE: ULong = 0x20uL

const val CLUSGRP_STATUS_OFFLINE_DUE_TO_ANTIAFFINITY_CONFLICT: ULong = 0x40uL

const val CLUSGRP_STATUS_NETWORK_FAILURE: ULong = 0x80uL

const val CLUSGRP_STATUS_UNMONITORED: ULong = 0x100uL

const val CLUSGRP_STATUS_OS_HEARTBEAT: ULong = 0x200uL

const val CLUSGRP_STATUS_APPLICATION_READY: ULong = 0x400uL

const val CLUSGRP_STATUS_OFFLINE_NOT_LOCAL_DISK_OWNER: ULong = 0x800uL

const val CLUSGRP_STATUS_WAITING_FOR_DEPENDENCIES: ULong = 0x1000uL

const val CLUSRES_STATUS_LOCKED_MODE: ULong = 0x1uL

const val CLUSRES_STATUS_EMBEDDED_FAILURE: ULong = 0x2uL

const val CLUSRES_STATUS_FAILED_DUE_TO_INSUFFICIENT_CPU: ULong = 0x4uL

const val CLUSRES_STATUS_FAILED_DUE_TO_INSUFFICIENT_MEMORY: ULong = 0x8uL

const val CLUSRES_STATUS_FAILED_DUE_TO_INSUFFICIENT_GENERIC_RESOURCES: ULong = 0x10uL

const val CLUSRES_STATUS_NETWORK_FAILURE: ULong = 0x20uL

const val CLUSRES_STATUS_UNMONITORED: ULong = 0x40uL

const val CLUSRES_STATUS_OS_HEARTBEAT: ULong = 0x80uL

const val CLUSRES_STATUS_APPLICATION_READY: ULong = 0x100uL

const val CLUSRES_STATUS_OFFLINE_NOT_LOCAL_DISK_OWNER: ULong = 0x200uL

const val CLUSAPI_GROUP_ONLINE_IGNORE_RESOURCE_STATUS: UInt = 0x1u

const val CLUSAPI_GROUP_ONLINE_SYNCHRONOUS: UInt = 0x2u

const val CLUSAPI_GROUP_ONLINE_BEST_POSSIBLE_NODE: UInt = 0x4u

const val CLUSAPI_GROUP_ONLINE_IGNORE_AFFINITY_RULE: UInt = 0x8u

const val CLUSAPI_GROUP_OFFLINE_IGNORE_RESOURCE_STATUS: UInt = 0x1u

const val CLUSAPI_RESOURCE_ONLINE_IGNORE_RESOURCE_STATUS: UInt = 0x1u

const val CLUSAPI_RESOURCE_ONLINE_DO_NOT_UPDATE_PERSISTENT_STATE: UInt = 0x2u

const val CLUSAPI_RESOURCE_ONLINE_NECESSARY_FOR_QUORUM: UInt = 0x4u

const val CLUSAPI_RESOURCE_ONLINE_BEST_POSSIBLE_NODE: UInt = 0x8u

const val CLUSAPI_RESOURCE_ONLINE_IGNORE_AFFINITY_RULE: UInt = 0x20u

const val CLUSAPI_RESOURCE_OFFLINE_IGNORE_RESOURCE_STATUS: UInt = 0x1u

const val CLUSAPI_RESOURCE_OFFLINE_FORCE_WITH_TERMINATION: UInt = 0x2u

const val CLUSAPI_RESOURCE_OFFLINE_DO_NOT_UPDATE_PERSISTENT_STATE: UInt = 0x4u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_NONE: UInt = 0x0u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_UNKNOWN: UInt = 0x1u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_MOVING: UInt = 0x2u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_USER_REQUESTED: UInt = 0x4u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_BEING_DELETED: UInt = 0x8u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_BEING_RESTARTED: UInt = 0x10u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_PREEMPTED: UInt = 0x20u

const val CLUSAPI_RESOURCE_OFFLINE_REASON_SHUTTING_DOWN: UInt = 0x40u

const val CLUSAPI_GROUP_MOVE_IGNORE_RESOURCE_STATUS: UInt = 0x1u

const val CLUSAPI_GROUP_MOVE_RETURN_TO_SOURCE_NODE_ON_ERROR: UInt = 0x2u

const val CLUSAPI_GROUP_MOVE_QUEUE_ENABLED: UInt = 0x4u

const val CLUSAPI_GROUP_MOVE_HIGH_PRIORITY_START: UInt = 0x8u

const val CLUSAPI_GROUP_MOVE_FAILBACK: UInt = 0x10u

const val CLUSAPI_GROUP_MOVE_IGNORE_AFFINITY_RULE: UInt = 0x20u

const val CLUSAPI_CHANGE_RESOURCE_GROUP_FORCE_MOVE_TO_CSV: ULong = 0x1uL

const val CLUSAPI_VALID_CHANGE_RESOURCE_GROUP_FLAGS: ULong = 0x1uL

const val GROUP_FAILURE_INFO_VERSION_1: UInt = 0x1u

const val RESOURCE_FAILURE_INFO_VERSION_1: UInt = 0x1u

const val CLUS_ACCESS_ANY: UInt = 0x0u

const val CLUS_ACCESS_READ: UInt = 0x1u

const val CLUS_ACCESS_WRITE: UInt = 0x2u

const val CLUS_NO_MODIFY: UInt = 0x0u

const val CLUS_MODIFY: UInt = 0x1u

const val CLUS_NOT_GLOBAL: UInt = 0x0u

const val CLUS_GLOBAL: UInt = 0x1u

const val CLUSCTL_ACCESS_SHIFT: UInt = 0x0u

const val CLUSCTL_FUNCTION_SHIFT: UInt = 0x2u

const val CLCTL_INTERNAL_SHIFT: UInt = 0x14u

const val CLCTL_USER_SHIFT: UInt = 0x15u

const val CLCTL_MODIFY_SHIFT: UInt = 0x16u

const val CLCTL_GLOBAL_SHIFT: UInt = 0x17u

const val CLUSCTL_OBJECT_SHIFT: UInt = 0x18u

const val CLUSCTL_CONTROL_CODE_MASK: UInt = 0x3fffffu

const val CLUSCTL_OBJECT_MASK: UInt = 0xffu

const val CLUSCTL_ACCESS_MODE_MASK: UInt = 0x3u

const val CLCTL_CLUSTER_BASE: UInt = 0x0u

const val BitLockerEnabled: Int = 1

const val BitLockerDecrypted: Int = 4

const val BitlockerEncrypted: Int = 8

const val BitLockerDecrypting: Int = 16

const val BitlockerEncrypting: Int = 32

const val BitLockerPaused: Int = 64

const val BitLockerStopped: Int = 128

const val RedirectedIOReasonUserRequest: ULong = 0x1uL

const val RedirectedIOReasonUnsafeFileSystemFilter: ULong = 0x2uL

const val RedirectedIOReasonUnsafeVolumeFilter: ULong = 0x4uL

const val RedirectedIOReasonFileSystemTiering: ULong = 0x8uL

const val RedirectedIOReasonBitLockerInitializing: ULong = 0x10uL

const val RedirectedIOReasonReFs: ULong = 0x20uL

const val RedirectedIOReasonMax: ULong = 0x8000000000000000uL

const val VolumeRedirectedIOReasonNoDiskConnectivity: ULong = 0x1uL

const val VolumeRedirectedIOReasonStorageSpaceNotAttached: ULong = 0x2uL

const val VolumeRedirectedIOReasonVolumeReplicationEnabled: ULong = 0x4uL

const val VolumeRedirectedIOReasonMax: ULong = 0x8000000000000000uL

const val MAX_OBJECTID: UInt = 0x40u

const val MAX_CO_PASSWORD_LENGTH: UInt = 0x10u

const val GUID_PRESENT: UInt = 0x1u

const val CREATEDC_PRESENT: UInt = 0x2u

const val MAX_CO_PASSWORD_LENGTHEX: UInt = 0x7fu

const val MAX_CO_PASSWORD_STORAGEEX: UInt = 0x80u

const val MAX_CREATINGDC_LENGTH: UInt = 0x100u

const val DNS_LENGTH: UInt = 0x40u

const val MAINTENANCE_MODE_V2_SIG: UInt = 0xabbaf00fu

const val NNLEN: UInt = 0x50u

const val CLUS_RESTYPE_NAME_GENAPP: String = "Generic Application"

const val CLUS_RESTYPE_NAME_GENSVC: String = "Generic Service"

const val CLUS_RESTYPE_NAME_GENSCRIPT: String = "Generic Script"

const val CLUS_RESTYPE_NAME_IPADDR: String = "IP Address"

const val CLUS_RESTYPE_NAME_NETNAME: String = "Network Name"

const val CLUS_RESTYPE_NAME_DNN: String = "Distributed Network Name"

const val CLUS_RESTYPE_NAME_FILESHR: String = "File Share"

const val CLUS_RESTYPE_NAME_PRTSPLR: String = "Print Spooler"

const val CLUS_RESTYPE_NAME_IPV6_NATIVE: String = "IPv6 Address"

const val CLUS_RESTYPE_NAME_IPV6_TUNNEL: String = "IPv6 Tunnel Address"

const val CLUS_RESTYPE_NAME_VSSTASK: String = "Volume Shadow Copy Service Task"

const val CLUS_RESTYPE_NAME_WINS: String = "WINS Service"

const val CLUS_RESTYPE_NAME_DHCP: String = "DHCP Service"

const val CLUS_RESTYPE_NAME_MSMQ: String = "Microsoft Message Queue Server"

const val CLUS_RESTYPE_NAME_NEW_MSMQ: String = "MSMQ"

const val CLUS_RESTYPE_NAME_MSMQ_TRIGGER: String = "MSMQTriggers"

const val CLUS_RESTYPE_NAME_MSDTC: String = "Distributed Transaction Coordinator"

const val CLUS_RESTYPE_NAME_NFS: String = "NFS Share"

const val CLUS_RESTYPE_NAME_NETWORK_FILE_SYSTEM: String = "Network File System"

const val CLUS_RESTYPE_NAME_ISNS: String = "Microsoft iSNS"

const val CLUS_RESTYPE_NAME_HARDDISK: String = "Physical Disk"

const val CLUS_RESTYPE_NAME_PHYS_DISK: String = "Physical Disk"

const val CLUS_RESTYPE_NAME_FSWITNESS: String = "File Share Witness"

const val CLUS_RESTYPE_NAME_FILESERVER: String = "File Server"

const val CLUS_RESTYPE_NAME_SODAFILESERVER: String = "Scale Out File Server"

const val CLUS_RESTYPE_NAME_DFS: String = "Distributed File System"

const val CLUS_RESTYPE_NAME_DFSR: String = "DFS Replicated Folder"

const val CLUS_RESTYPE_NAME_VM: String = "Virtual Machine"

const val CLUS_RESTYPE_NAME_VM_CONFIG: String = "Virtual Machine Configuration"

const val CLUS_RESTYPE_NAME_ISCSITARGET: String = "iSCSI Target Server"

const val CLUS_RESTYPE_NAME_STORAGE_POOL: String = "Storage Pool"

const val CLUS_RESTYPE_NAME_TASKSCHEDULER: String = "Task Scheduler"

const val CLUS_RESTYPE_NAME_VMREPLICA_BROKER: String = "Virtual Machine Replication Broker"

const val CLUS_RESTYPE_NAME_VMREPLICA_COORDINATOR: String = "Virtual Machine Replication Coordinator"

const val CLUS_RESTYPE_NAME_NFS_V2: String = "Network File System"

const val CLUS_RESTYPE_NAME_NFS_MSNS: String = "NFS Multi Server Namespace"

const val CLUS_RESTYPE_NAME_CAU: String = "ClusterAwareUpdatingResource"

const val CLUS_RESTYPE_NAME_NV_PROVIDER_ADDRESS: String = "Provider Address"

const val CLUS_RESTYPE_NAME_NAT: String = "Nat"

const val CLUS_RESTYPE_NAME_STORAGE_POLICIES: String = "Storage Policies"

const val CLUS_RESTYPE_NAME_STORQOS: String = "Storage QoS Policy Manager"

const val CLUS_RESTYPE_NAME_HEALTH_SERVICE: String = "Health Service"

const val CLUS_RESTYPE_NAME_VM_WMI: String = "Virtual Machine Cluster WMI"

const val CLUS_RESTYPE_NAME_SDDC_MANAGEMENT: String = "SDDC Management"

const val CLUS_RESTYPE_NAME_HCSVM: String = "HCS Virtual Machine"

const val CLUS_RESTYPE_NAME_VIRTUAL_IPV4: String = "Disjoint IPv4 Address"

const val CLUS_RESTYPE_NAME_VIRTUAL_IPV6: String = "Disjoint IPv6 Address"

const val CLUS_RESTYPE_NAME_CLOUD_WITNESS: String = "Cloud Witness"

const val CLUS_RESTYPE_NAME_STORAGE_REPLICA: String = "Storage Replica"

const val CLUS_RESTYPE_NAME_CROSS_CLUSTER: String = "Cross Cluster Dependency Orchestrator"

const val CLUS_RESTYPE_NAME_SCALEOUT_MASTER: String = "Scaleout Master"

const val CLUS_RESTYPE_NAME_SCALEOUT_WORKER: String = "Scaleout Worker"

const val CLUS_RESTYPE_NAME_CONTAINER: String = "Container"

const val CLUS_RES_NAME_SCALEOUT_MASTER: String = "Scaleout Master"

const val CLUS_RES_NAME_SCALEOUT_WORKER: String = "Scaleout Worker"

const val CLUS_RESTYPE_NAME_KEY_VALUE_STORE: String = "Key Value Store"

const val CLUSREG_NAME_CLUS_DESC: String = "Description"

const val CLUSREG_NAME_CLUS_SD: String = "Security Descriptor"

const val CLUSREG_NAME_CLUS_DEFAULT_NETWORK_ROLE: String = "DefaultNetworkRole"

const val CLUSREG_NAME_QUORUM_ARBITRATION_TIMEOUT: String = "QuorumArbitrationTimeMax"

const val CLUSTER_HANG_TIMEOUT_KEYNAME: String = "ClusSvcHangTimeout"

const val CLUSTER_HANG_RECOVERY_ACTION_KEYNAME: String = "HangRecoveryAction"

const val CLUSTER_CSA_VSS_STATE: String = "BackupInProgress"

const val CLUSTER_REQUEST_REPLY_TIMEOUT: String = "RequestReplyTimeout"

const val CLUSTER_WITNESS_FAILED_RESTART_INTERVAL: String = "WitnessRestartInterval"

const val CLUSTER_WITNESS_DATABASE_WRITE_TIMEOUT: String = "WitnessDatabaseWriteTimeout"

const val CLUSTER_ADD_EVICT_DELAY: String = "AddEvictDelay"

const val CLUSREG_NAME_FIXQUORUM: String = "FixQuorum"

const val CLUSREG_NAME_PREVENTQUORUM: String = "PreventQuorum"

const val CLUSREG_NAME_IGNORE_PERSISTENT_STATE: String = "IgnorePersistentStateOnStartup"

const val CLUSTER_SHARED_VOLUMES_ROOT: String = "SharedVolumesRoot"

const val ENABLE_CLUSTER_SHARED_VOLUMES: String = "EnableSharedVolumes"

const val CLUSTER_SHARED_VOLUME_VSS_WRITER_OPERATION_TIMEOUT: String = "SharedVolumeVssWriterOperationTimeout"

const val USE_CLIENT_ACCESS_NETWORKS_FOR_CSV: String = "UseClientAccessNetworksForSharedVolumes"

const val CLUSTER_CSV_COMPATIBLE_FILTERS: String = "SharedVolumeCompatibleFilters"

const val CLUSTER_CSV_INCOMPATIBLE_FILTERS: String = "SharedVolumeIncompatibleFilters"

const val CLUSTER_GROUP_WAIT_DELAY: String = "ClusterGroupWaitDelay"

const val MINIMUM_PREEMPTOR_PRIORITY: String = "MinimumPreemptorPriority"

const val MINIMUM_NEVER_PREEMPT_PRIORITY: String = "MinimumNeverPreemptPriority"

const val CLUSTER_ENFORCED_ANTIAFFINITY: String = "ClusterEnforcedAntiaffinity"

const val CLUSREG_NAME_SHUTDOWN_TIMEOUT_MINUTES: String = "ShutdownTimeoutInMinutes"

const val CLUSREG_NAME_CSV_MDS_SD: String = "SharedVolumeSecurityDescriptor"

const val CLUSREG_NAME_FAILOVER_MOVE_MIGRATION_TYPE: String = "FailoverMoveMigrationType"

const val CLUSREG_NAME_CSV_BLOCK_CACHE: String = "BlockCacheSize"

const val CLUSREG_NAME_ROUTE_HISTORY_LENGTH: String = "RouteHistoryLength"

const val CLUSREG_NAME_LAST_RECENT_EVENTS_RESET_TIME: String = "RecentEventsResetTime"

const val CLUSREG_NAME_DRAIN_ON_SHUTDOWN: String = "DrainOnShutdown"

const val CLUSREG_NAME_NETFT_IPSEC_ENABLED: String = "NetftIPSecEnabled"

const val CLUSREG_NAME_WITNESS_DYNAMIC_WEIGHT: String = "WitnessDynamicWeight"

const val CLUSREG_NAME_MESSAGE_BUFFER_LENGTH: String = "MessageBufferLength"

const val CLUSREG_NAME_DATABASE_READ_WRITE_MODE: String = "DatabaseReadWriteMode"

const val CLUSREG_NAME_FUNCTIONAL_LEVEL: String = "ClusterFunctionalLevel"

const val CLUSREG_NAME_UPGRADE_VERSION: String = "ClusterUpgradeVersion"

const val CLUSREG_NAME_RESILIENCY_LEVEL: String = "ResiliencyLevel"

const val CLUSREG_NAME_RESILIENCY_DEFAULT_SECONDS: String = "ResiliencyDefaultPeriod"

const val CLUSREG_NAME_QUARANTINE_THRESHOLD: String = "QuarantineThreshold"

const val CLUSREG_NAME_QUARANTINE_DURATION: String = "QuarantineDuration"

const val CLUSTER_S2D_ENABLED: String = "S2DEnabled"

const val CLUSTER_S2D_BUS_TYPES: String = "S2DBusTypes"

const val CLUSTER_S2D_CACHE_PAGE_SIZE_KBYTES: String = "S2DCachePageSizeKBytes"

const val CLUSTER_S2D_OPTIMIZATIONS: String = "S2DOptimizations"

const val CLUSTER_S2D_IO_LATENCY_THRESHOLD: String = "S2DIOLatencyThreshold"

const val CLUSTER_S2D_CACHE_DESIRED_STATE: String = "S2DCacheDesiredState"

const val CLUSTER_S2D_CACHE_METADATA_RESERVE: String = "S2DCacheMetadataReserveBytes"

const val CLUSTER_S2D_CACHE_FLASH_RESERVE_PERCENT: String = "S2DCacheFlashReservePercent"

const val CLUSTER_S2D_CACHE_BEHAVIOR_FLAGS: String = "S2DCacheBehavior"

const val CLUSTER_NAME_PREFERRED_SITE: String = "PreferredSite"

const val CLUSTER_NAME_AUTO_BALANCER_MODE: String = "AutoBalancerMode"

const val CLUSTER_NAME_AUTO_BALANCER_LEVEL: String = "AutoBalancerLevel"

const val CLUSREG_NAME_GROUP_DEPENDENCY_TIMEOUT: String = "GroupDependencyTimeout"

const val CLUSREG_NAME_PLACEMENT_OPTIONS: String = "PlacementOptions"

const val CLUSREG_NAME_ENABLED_EVENT_LOGS: String = "EnabledEventLogs"

const val CLUSREG_NAME_MAX_PARALLEL_MIGRATIONS: String = "MaximumParallelMigrations"

const val CLUSREG_NAME_ACCELERATED_NETWORKING_ENABLED: String = "AcceleratedNetworkingEnabled"

const val CLUSREG_NAME_ACCELERATED_NETWORKING_NODE_RESERVE: String = "AcceleratedNetworkingNodeReserve"

const val CLUSREG_NAME_SAME_SUBNET_DELAY: String = "SameSubnetDelay"

const val CLUSREG_NAME_CROSS_SUBNET_DELAY: String = "CrossSubnetDelay"

const val CLUSREG_NAME_CROSS_SITE_DELAY: String = "CrossSiteDelay"

const val CLUSREG_NAME_SAME_SUBNET_THRESHOLD: String = "SameSubnetThreshold"

const val CLUSREG_NAME_CROSS_SUBNET_THRESHOLD: String = "CrossSubnetThreshold"

const val CLUSREG_NAME_CROSS_SITE_THRESHOLD: String = "CrossSiteThreshold"

const val CLUSREG_NAME_PLUMB_ALL_CROSS_SUBNET_ROUTES: String = "PlumbAllCrossSubnetRoutes"

const val CLUSREG_NAME_NODE_NAME: String = "NodeName"

const val CLUSREG_NAME_NODE_HIGHEST_VERSION: String = "NodeHighestVersion"

const val CLUSREG_NAME_NODE_LOWEST_VERSION: String = "NodeLowestVersion"

const val CLUSREG_NAME_NODE_DESC: String = "Description"

const val CLUSREG_NAME_NODE_MAJOR_VERSION: String = "MajorVersion"

const val CLUSREG_NAME_NODE_MINOR_VERSION: String = "MinorVersion"

const val CLUSREG_NAME_NODE_BUILD_NUMBER: String = "BuildNumber"

const val CLUSREG_NAME_NODE_CSDVERSION: String = "CSDVersion"

const val CLUSREG_NAME_NODE_WEIGHT: String = "NodeWeight"

const val CLUSREG_NAME_NODE_DYNAMIC_WEIGHT: String = "DynamicWeight"

const val CLUSREG_NAME_NODE_IS_PRIMARY: String = "IsPrimary"

const val CLUSREG_NAME_NODE_DRAIN_STATUS: String = "NodeDrainStatus"

const val CLUSREG_NAME_NODE_DRAIN_TARGET: String = "NodeDrainTarget"

const val CLUSREG_NAME_NODE_NEEDS_PQ: String = "NeedsPreventQuorum"

const val CLUSREG_NAME_NODE_FDID: String = "FaultDomainId"

const val CLUSREG_NAME_NODE_STATUS_INFO: String = "StatusInformation"

const val CLUSREG_NAME_NODE_FAULT_DOMAIN: String = "FaultDomain"

const val CLUSREG_NAME_NODE_MODEL: String = "Model"

const val CLUSREG_NAME_NODE_SERIALNUMBER: String = "SerialNumber"

const val CLUSREG_NAME_NODE_MANUFACTURER: String = "Manufacturer"

const val CLUSREG_NAME_NODE_UNIQUEID: String = "UniqueID"

const val CLUSREG_NAME_NODE_DRAIN_ERROR_CODE: String = "DrainErrorCode"

const val CLUSREG_NAME_NODE_FAILBACK_STATUS: String = "NodeFailbackStatus"

const val CLUSREG_NAME_NODE_FAILBACK_ERROR_CODE: String = "FailbackErrorCode"

const val CLUSREG_NAME_NODE_HYPERTHREADING_ENABLED: String = "HyperthreadingEnabled"

const val CLUSREG_NAME_GRP_NAME: String = "Name"

const val CLUSREG_NAME_GRP_TYPE: String = "GroupType"

const val CLUSREG_NAME_GRP_DESC: String = "Description"

const val CLUSREG_NAME_GRP_PERSISTENT_STATE: String = "PersistentState"

const val CLUSREG_NAME_GRP_FAILBACK_TYPE: String = "AutoFailbackType"

const val CLUSREG_NAME_GRP_FAILBACK_WIN_START: String = "FailbackWindowStart"

const val CLUSREG_NAME_GRP_FAILBACK_WIN_END: String = "FailbackWindowEnd"

const val CLUSREG_NAME_GRP_FAILOVER_THRESHOLD: String = "FailoverThreshold"

const val CLUSREG_NAME_GRP_FAILOVER_PERIOD: String = "FailoverPeriod"

const val CLUSREG_NAME_GRP_PRIORITY: String = "Priority"

const val CLUSREG_NAME_GRP_DEFAULT_OWNER: String = "DefaultOwner"

const val CLUSREG_NAME_GRP_STATUS_INFORMATION: String = "StatusInformation"

const val CLUSREG_NAME_GRP_ANTI_AFFINITY_CLASS_NAME: String = "AntiAffinityClassNames"

const val CLUSREG_NAME_GRP_START_DELAY: String = "GroupStartDelay"

const val CLUSREG_NAME_GRP_CCF_EPOCH: String = "CCFEpoch"

const val CLUSREG_NAME_GRP_CCF_EPOCH_HIGH: String = "CCFEpochHigh"

const val CLUSREG_NAME_GRP_RESILIENCY_PERIOD: String = "ResiliencyPeriod"

const val CLUSREG_NAME_GRP_PREFERRED_SITE: String = "PreferredSite"

const val CLUSREG_NAME_GRP_COLD_START_SETTING: String = "ColdStartSetting"

const val CLUSREG_NAME_GRP_FAULT_DOMAIN: String = "FaultDomain"

const val CLUSREG_NAME_GRP_UPDATE_DOMAIN: String = "UpdateDomain"

const val CLUSREG_NAME_GRP_PLACEMENT_OPTIONS: String = "PlacementOptions"

const val CLUSREG_NAME_GRP_LOCK_MOVE: String = "LockedFromMoving"

const val CLUSREG_NAME_RES_NAME: String = "Name"

const val CLUSREG_NAME_RES_TYPE: String = "Type"

const val CLUSREG_NAME_RES_DESC: String = "Description"

const val CLUSREG_NAME_RES_SEPARATE_MONITOR: String = "SeparateMonitor"

const val CLUSREG_NAME_RES_PERSISTENT_STATE: String = "PersistentState"

const val CLUSREG_NAME_RES_LOOKS_ALIVE: String = "LooksAlivePollInterval"

const val CLUSREG_NAME_RES_IS_ALIVE: String = "IsAlivePollInterval"

const val CLUSREG_NAME_RES_RESTART_ACTION: String = "RestartAction"

const val CLUSREG_NAME_RES_RESTART_THRESHOLD: String = "RestartThreshold"

const val CLUSREG_NAME_RES_RESTART_PERIOD: String = "RestartPeriod"

const val CLUSREG_NAME_RES_RESTART_DELAY: String = "RestartDelay"

const val CLUSREG_NAME_RES_RETRY_PERIOD_ON_FAILURE: String = "RetryPeriodOnFailure"

const val CLUSREG_NAME_RES_EMBEDDED_FAILURE_ACTION: String = "EmbeddedFailureAction"

const val CLUSREG_NAME_RES_PENDING_TIMEOUT: String = "PendingTimeout"

const val CLUSREG_NAME_RES_DEADLOCK_TIMEOUT: String = "DeadlockTimeout"

const val CLUSREG_NAME_RES_MONITOR_PID: String = "MonitorProcessId"

const val CLUSREG_NAME_RES_STATUS_INFORMATION: String = "StatusInformation"

const val CLUSREG_NAME_RES_LAST_OPERATION_STATUS_CODE: String = "LastOperationStatusCode"

const val CLUSREG_NAME_RES_DATA1: String = "ResourceSpecificData1"

const val CLUSREG_NAME_RES_DATA2: String = "ResourceSpecificData2"

const val CLUSREG_NAME_RES_STATUS: String = "ResourceSpecificStatus"

const val CLUSREG_NAME_RESTYPE_NAME: String = "Name"

const val CLUSREG_NAME_RESTYPE_DESC: String = "Description"

const val CLUSREG_NAME_RESTYPE_DLL_NAME: String = "DllName"

const val CLUSREG_NAME_RESTYPE_ADMIN_EXTENSIONS: String = "AdminExtensions"

const val CLUSREG_NAME_RESTYPE_LOOKS_ALIVE: String = "LooksAlivePollInterval"

const val CLUSREG_NAME_RESTYPE_IS_ALIVE: String = "IsAlivePollInterval"

const val CLUSREG_NAME_RESTYPE_PENDING_TIMEOUT: String = "PendingTimeout"

const val CLUSREG_NAME_RESTYPE_DEADLOCK_TIMEOUT: String = "DeadlockTimeout"

const val CLUSREG_NAME_RESTYPE_DUMP_POLICY: String = "DumpPolicy"

const val CLUSREG_NAME_RESTYPE_DUMP_LOG_QUERY: String = "DumpLogQuery"

const val CLUSREG_NAME_RESTYPE_DUMP_SERVICES: String = "DumpServices"

const val CLUSREG_NAME_RESTYPE_ENABLED_EVENT_LOGS: String = "EnabledEventLogs"

const val CLUSREG_NAME_RESTYPE_MAX_MONITORS: String = "MaximumMonitors"

const val CLUSREG_NAME_RESTYPE_WPR_START_AFTER: String = "WprStartAfter"

const val CLUSREG_NAME_RESTYPE_WPR_PROFILES: String = "WprProfiles"

const val CLUSREG_NAME_NET_NAME: String = "Name"

const val CLUSREG_NAME_NET_IPV6_ADDRESSES: String = "IPv6Addresses"

const val CLUSREG_NAME_NET_IPV6_PREFIXLENGTHS: String = "IPv6PrefixLengths"

const val CLUSREG_NAME_NET_IPV4_ADDRESSES: String = "IPv4Addresses"

const val CLUSREG_NAME_NET_IPV4_PREFIXLENGTHS: String = "IPv4PrefixLengths"

const val CLUSREG_NAME_NET_ADDRESS: String = "Address"

const val CLUSREG_NAME_NET_ADDRESS_MASK: String = "AddressMask"

const val CLUSREG_NAME_NET_DESC: String = "Description"

const val CLUSREG_NAME_NET_ROLE: String = "Role"

const val CLUSREG_NAME_NET_SPEED: String = "LinkSpeed"

const val CLUSREG_NAME_NET_RDMA_CAPABLE: String = "RdmaCapable"

const val CLUSREG_NAME_NET_RSS_CAPABLE: String = "RssCapable"

const val CLUSREG_NAME_NET_METRIC: String = "Metric"

const val CLUSREG_NAME_NET_AUTOMETRIC: String = "AutoMetric"

const val CLUSREG_NAME_NETIFACE_NAME: String = "Name"

const val CLUSREG_NAME_NETIFACE_NODE: String = "Node"

const val CLUSREG_NAME_NETIFACE_NETWORK: String = "Network"

const val CLUSREG_NAME_NETIFACE_ADAPTER_NAME: String = "Adapter"

const val CLUSREG_NAME_NETIFACE_ADAPTER_ID: String = "AdapterId"

const val CLUSREG_NAME_NETIFACE_DHCP_ENABLED: String = "DhcpEnabled"

const val CLUSREG_NAME_NETIFACE_IPV6_ADDRESSES: String = "IPv6Addresses"

const val CLUSREG_NAME_NETIFACE_IPV4_ADDRESSES: String = "IPv4Addresses"

const val CLUSREG_NAME_NETIFACE_ADDRESS: String = "Address"

const val CLUSREG_NAME_NETIFACE_DESC: String = "Description"

const val CLUSREG_NAME_GROUPSET_NAME: String = "Name"

const val CLUSREG_NAME_GROUPSET_STARTUP_SETTING: String = "StartupSetting"

const val CLUSREG_NAME_GROUPSET_STARTUP_COUNT: String = "StartupCount"

const val CLUSREG_NAME_GROUPSET_STARTUP_DELAY: String = "StartupDelay"

const val CLUSREG_NAME_GROUPSET_IS_GLOBAL: String = "IsGlobal"

const val CLUSREG_NAME_GROUPSET_STATUS_INFORMATION: String = "StatusInformation"

const val CLUSREG_NAME_GROUPSET_IS_AVAILABILITY_SET: String = "IsAvailabilitySet"

const val CLUSREG_NAME_GROUPSET_UPDATE_DOMAINS: String = "UpdateDomains"

const val CLUSREG_NAME_GROUPSET_FAULT_DOMAINS: String = "FaultDomains"

const val CLUSREG_NAME_GROUPSET_RESERVE_NODE: String = "ReserveSpareNode"

const val CLUSREG_NAME_GROUPSET_AVAILABILITY_SET_INDEX_TO_NODE_MAPPING: String = "NodeDomainInfo"

const val CLUSREG_NAME_AFFINITYRULE_NAME: String = "Name"

const val CLUSREG_NAME_AFFINITYRULE_TYPE: String = "RuleType"

const val CLUSREG_NAME_AFFINITYRULE_GROUPS: String = "Groups"

const val CLUSREG_NAME_AFFINITYRULE_ENABLED: String = "Enabled"

const val CLUSREG_NAME_AFFINITYRULE_SOFTANTIAFFINITY: String = "SoftAntiAffinity"

const val CLUSREG_NAME_START_MEMORY: String = "StartMemory"

const val CLUSREG_NAME_VIRTUAL_NUMA_COUNT: String = "VirtualNumaCount"

const val CLUSREG_NAME_DDA_DEVICE_ALLOCATIONS: String = "DdaDeviceAllocations"

const val CLUSREG_NAME_GPUP_DEVICE_ALLOCATIONS: String = "GpupDeviceAllocations"

const val CLUSREG_NAME_PHYSDISK_DISKIDTYPE: String = "DiskIdType"

const val CLUSREG_NAME_PHYSDISK_DISKSIGNATURE: String = "DiskSignature"

const val CLUSREG_NAME_PHYSDISK_DISKIDGUID: String = "DiskIdGuid"

const val CLUSREG_NAME_PHYSDISK_DISKRUNCHKDSK: String = "DiskRunChkDsk"

const val CLUSREG_NAME_PHYSDISK_DISKUNIQUEIDS: String = "DiskUniqueIds"

const val CLUSREG_NAME_PHYSDISK_DISKVOLUMEINFO: String = "DiskVolumeInfo"

const val CLUSREG_NAME_PHYSDISK_DISKARBTYPE: String = "DiskArbType"

const val CLUSREG_NAME_PHYSDISK_DISKARBINTERVAL: String = "DiskArbInterval"

const val CLUSREG_NAME_PHYSDISK_DISKPATH: String = "DiskPath"

const val CLUSREG_NAME_PHYSDISK_DISKRELOAD: String = "DiskReload"

const val CLUSREG_NAME_PHYSDISK_MAINTMODE: String = "MaintenanceMode"

const val CLUSREG_NAME_PHYSDISK_DISKIODELAY: String = "MaxIoLatency"

const val CLUSREG_NAME_PHYSDISK_MIGRATEFIXUP: String = "MigrateDriveLetters"

const val CLUSREG_NAME_PHYSDISK_CSVWRITETHROUGH: String = "CsvEnforceWriteThrough"

const val CLUSREG_NAME_PHYSDISK_CSVBLOCKCACHE: String = "EnableBlockCache"

const val CLUSREG_NAME_PHYSDISK_FASTONLINEARBITRATE: String = "FastOnlineArbitrate"

const val CLUSREG_NAME_PHYSDISK_SPACEIDGUID: String = "VirtualDiskId"

const val CLUSREG_NAME_STORAGESPACE_POOLIDGUID: String = "PoolId"

const val CLUSREG_NAME_PHYSDISK_CSVSNAPSHOTDIFFAREASIZE: String = "SnapshotDiffSize"

const val CLUSREG_NAME_PHYSDISK_CSVSNAPSHOTAGELIMIT: String = "SnapshotAgeLimit"

const val CLUSREG_NAME_PHYSDISK_DISKGUID: String = "DiskGuid"

const val CLUSREG_NAME_PHYSDISK_VOLSNAPACTIVATETIMEOUT: String = "VolsnapActivateTimeout"

const val CLUSREG_NAME_PHYSDISK_DISKRECOVERYACTION: String = "DiskRecoveryAction"

const val CLUSREG_NAME_STORAGESPACE_NAME: String = "VirtualDiskName"

const val CLUSREG_NAME_STORAGESPACE_DESCRIPTION: String = "VirtualDiskDescription"

const val CLUSREG_NAME_STORAGESPACE_HEALTH: String = "VirtualDiskHealth"

const val CLUSREG_NAME_STORAGESPACE_STATE: String = "VirtualDiskState"

const val CLUSREG_NAME_STORAGESPACE_PROVISIONING: String = "VirtualDiskProvisioning"

const val CLUSREG_NAME_STORAGESPACE_RESILIENCYTYPE: String = "VirtualDiskResiliencyType"

const val CLUSREG_NAME_STORAGESPACE_RESILIENCYCOLUMNS: String = "VirtualDiskResiliencyColumns"

const val CLUSREG_NAME_STORAGESPACE_RESILIENCYINTERLEAVE: String = "VirtualDiskResiliencyInterleave"

const val CLUSREG_NAME_GENAPP_COMMAND_LINE: String = "CommandLine"

const val CLUSREG_NAME_GENAPP_CURRENT_DIRECTORY: String = "CurrentDirectory"

const val CLUSREG_NAME_GENAPP_USE_NETWORK_NAME: String = "UseNetworkName"

const val CLUSREG_NAME_GENSCRIPT_SCRIPT_FILEPATH: String = "ScriptFilepath"

const val CLUSREG_NAME_GENSVC_SERVICE_NAME: String = "ServiceName"

const val CLUSREG_NAME_GENSVC_STARTUP_PARAMS: String = "StartupParameters"

const val CLUSREG_NAME_GENSVC_USE_NETWORK_NAME: String = "UseNetworkName"

const val CLUSREG_NAME_IPADDR_NETWORK: String = "Network"

const val CLUSREG_NAME_IPADDR_ADDRESS: String = "Address"

const val CLUSREG_NAME_IPADDR_SUBNET_MASK: String = "SubnetMask"

const val CLUSREG_NAME_IPADDR_ENABLE_NETBIOS: String = "EnableNetBIOS"

const val CLUSREG_NAME_IPADDR_OVERRIDE_ADDRMATCH: String = "OverrideAddressMatch"

const val CLUSREG_NAME_IPADDR_ENABLE_DHCP: String = "EnableDhcp"

const val CLUSREG_NAME_IPADDR_LEASE_OBTAINED_TIME: String = "LeaseObtainedTime"

const val CLUSREG_NAME_IPADDR_LEASE_TERMINATES_TIME: String = "LeaseExpiresTime"

const val CLUSREG_NAME_IPADDR_T1: String = "T1"

const val CLUSREG_NAME_IPADDR_T2: String = "T2"

const val CLUSREG_NAME_IPADDR_DHCP_SERVER: String = "DhcpServer"

const val CLUSREG_NAME_IPADDR_DHCP_ADDRESS: String = "DhcpAddress"

const val CLUSREG_NAME_IPADDR_DHCP_SUBNET_MASK: String = "DhcpSubnetMask"

const val CLUSREG_NAME_IPADDR_SHARED_NETNAME: String = "SharedNetname"

const val CLUSREG_NAME_IPADDR_PROBE_PORT: String = "ProbePort"

const val CLUSREG_NAME_IPADDR_PROBE_FAILURE_THRESHOLD: String = "ProbeFailureThreshold"

const val CLUSREG_NAME_IPV6_NATIVE_NETWORK: String = "Network"

const val CLUSREG_NAME_IPV6_NATIVE_ADDRESS: String = "Address"

const val CLUSREG_NAME_IPV6_NATIVE_PREFIX_LENGTH: String = "PrefixLength"

const val CLUSREG_NAME_IPV6_TUNNEL_ADDRESS: String = "Address"

const val CLUSREG_NAME_IPV6_TUNNEL_TUNNELTYPE: String = "TunnelType"

const val CLUSREG_NAME_NETNAME_NAME: String = "Name"

const val CLUSREG_NAME_NETNAME_CREATING_DC: String = "CreatingDC"

const val CLUSREG_NAME_NETNAME_OBJECT_ID: String = "ObjectGUID"

const val CLUSREG_NAME_NETNAME_DNS_NAME: String = "DnsName"

const val CLUSREG_NAME_NETNAME_REMAP_PIPE_NAMES: String = "RemapPipeNames"

const val CLUSREG_NAME_NETNAME_RESOURCE_DATA: String = "ResourceData"

const val CLUSREG_NAME_NETNAME_STATUS_NETBIOS: String = "StatusNetBIOS"

const val CLUSREG_NAME_NETNAME_STATUS_DNS: String = "StatusDNS"

const val CLUSREG_NAME_NETNAME_STATUS_KERBEROS: String = "StatusKerberos"

const val CLUSREG_NAME_NETNAME_VCO_CONTAINER: String = "VcoContainer"

const val CLUSREG_NAME_NETNAME_LAST_DNS_UPDATE: String = "LastDNSUpdateTime"

const val CLUSREG_NAME_NETNAME_CONTAINERGUID: String = "CryptoContainerGUID"

const val CLUSREG_NAME_NETNAME_HOST_TTL: String = "HostRecordTTL"

const val CLUSREG_NAME_NETNAME_PUBLISH_PTR: String = "PublishPTRRecords"

const val CLUSREG_NAME_NETNAME_REMOVEVCO_ONDELETE: String = "DeleteVcoOnResCleanup"

const val CLUSREG_NAME_NETNAME_REGISTER_ALL_IP: String = "RegisterAllProvidersIP"

const val CLUSREG_KEYNAME_OBJECTGUIDS: String = "ObjectGUIDs"

const val CLUSREG_NAME_NETNAME_EXCLUDE_NETWORKS: String = "ExcludeNetworks"

const val CLUSREG_NAME_NETNAME_ALIASES: String = "Aliases"

const val CLUSREG_NAME_NETNAME_IN_USE_NETWORKS: String = "InUseNetworks"

const val CLUSREG_NAME_NETNAME_DNS_SUFFIX: String = "DnsSuffix"

const val CLUSREG_NAME_NETNAME_AD_AWARE: String = "ADAware"

const val CLUSREG_NAME_NETNAME_DNN_DISABLE_CLONES: String = "DisableClones"

const val CLUSREG_NAME_NETNAME_USE_DYNAMIC_DNS: String = "UseDynamicDNS"

const val CLUSREG_NAME_NETNAME_DNS_AUTHENTICATION: String = "DnsAuthenticationMode"

const val CLUSREG_NAME_NETNAME_USE_DNS: String = "DnsEnabled"

const val CLUSREG_NAME_PRTSPOOL_DEFAULT_SPOOL_DIR: String = "DefaultSpoolDirectory"

const val CLUSREG_NAME_PRTSPOOL_TIMEOUT: String = "JobCompletionTimeout"

const val CLUSREG_NAME_FILESHR_SERVER_NAME: String = "ServerName"

const val CLUSREG_NAME_FILESHR_SHARE_NAME: String = "ShareName"

const val CLUSREG_NAME_FILESHR_PATH: String = "Path"

const val CLUSREG_NAME_FILESHR_REMARK: String = "Remark"

const val CLUSREG_NAME_FILESHR_MAX_USERS: String = "MaxUsers"

const val CLUSREG_NAME_FILESHR_SD: String = "Security Descriptor"

const val CLUSREG_NAME_FILESHR_SHARE_SUBDIRS: String = "ShareSubDirs"

const val CLUSREG_NAME_FILESHR_HIDE_SUBDIR_SHARES: String = "HideSubDirShares"

const val CLUSREG_NAME_FILESHR_IS_DFS_ROOT: String = "IsDfsRoot"

const val CLUSREG_NAME_FILESHR_SHARE_FLAGS: String = "ShareFlags"

const val CLUSREG_NAME_FILESHR_CA_TIMEOUT: String = "CATimeout"

const val CLUSREG_NAME_FILESHR_QOS_FLOWSCOPE: String = "QosFlowScope"

const val CLUSREG_NAME_FILESHR_QOS_POLICYID: String = "QosPolicyId"

const val CLUSREG_NAME_DHCP_DATABASE_PATH: String = "DatabasePath"

const val CLUSREG_NAME_DHCP_BACKUP_PATH: String = "BackupPath"

const val CLUSREG_NAME_LOG_FILE_PATH: String = "LogFilePath"

const val CLUSREG_NAME_WINS_DATABASE_PATH: String = "DatabasePath"

const val CLUSREG_NAME_WINS_BACKUP_PATH: String = "BackupPath"

const val CLUSREG_NAME_VSSTASK_CURRENTDIRECTORY: String = "CurrentDirectory"

const val CLUSREG_NAME_VSSTASK_APPNAME: String = "ApplicationName"

const val CLUSREG_NAME_VSSTASK_APPPARAMS: String = "ApplicationParams"

const val CLUSREG_NAME_VSSTASK_TRIGGERARRAY: String = "TriggerArray"

const val CLUSREG_NAME_FSWITNESS_SHARE_PATH: String = "SharePath"

const val CLUSREG_NAME_FSWITNESS_ARB_DELAY: String = "ArbitrationDelay"

const val CLUSREG_NAME_FSWITNESS_IMPERSONATE_CNO: String = "ImpersonateCNO"

const val CLUSREG_NAME_STORAGESPACE_POOLNAME: String = "Name"

const val CLUSREG_NAME_STORAGESPACE_POOLDESC: String = "Description"

const val CLUSREG_NAME_STORAGESPACE_POOLDRIVEIDS: String = "DriveIds"

const val CLUSREG_NAME_STORAGESPACE_POOLHEALTH: String = "Health"

const val CLUSREG_NAME_STORAGESPACE_POOLSTATE: String = "State"

const val CLUSREG_NAME_STORAGESPACE_POOLTOTALCAPACITY: String = "TotalCapacity"

const val CLUSREG_NAME_STORAGESPACE_POOLCONSUMEDCAPACITY: String = "ConsumedCapacity"

const val CLUSREG_NAME_STORAGESPACE_POOLARBITRATE: String = "Arbitrate"

const val CLUSREG_NAME_STORAGESPACE_POOLREEVALTIMEOUT: String = "ReEvaluatePlacementTimeout"

const val CLUSREG_NAME_STORAGESPACE_POOLQUORUMSHARE: String = "PoolQuorumShare"

const val CLUSREG_NAME_STORAGESPACE_POOLQUORUMUSERACCOUNT: String = "PoolQuorumUserAccount"

const val CLUSREG_NAME_SOFS_SMBASYMMETRYMODE: String = "SmbAsymmetryMode"

const val CLUSREG_NAME_VIP_PREFIX_LENGTH: String = "PrefixLength"

const val CLUSREG_NAME_VIP_ADAPTER_NAME: String = "AdapterName"

const val CLUSREG_NAME_VIP_ADDRESS: String = "Address"

const val CLUSREG_NAME_VIP_VSID: String = "VSID"

const val CLUSREG_NAME_VIP_RDID: String = "RDID"

const val CLUSREG_NAME_CLOUDWITNESS_PRIMARY_TOKEN: String = "PrimaryToken"

const val CLUSREG_NAME_CLOUDWITNESS_PRIMARY_KEY: String = "PrimaryKey"

const val CLUSREG_NAME_CLOUDWITNESS_ACCOUNT_NAME: String = "AccountName"

const val CLUSREG_NAME_CLOUDWITNESS_ENDPOINT_INFO: String = "EndpointInfo"

const val CLUSREG_NAME_CLOUDWITNESS_CONTAINER_NAME: String = "ContainerName"

const val CLUSREG_NAME_CLOUDWITNESS_MANAGED_IDENTITY: String = "IsManagedIdentity"

const val CLOUD_WITNESS_CONTAINER_NAME: String = "msft-cloud-witness"

const val CLUS_NAME_RES_TYPE_SOURCE_RESID: String = "SourceResourceId"

const val CLUS_NAME_RES_TYPE_TARGET_RESID: String = "TargetResourceId"

const val CLUS_NAME_RES_TYPE_SOURCE_VOLUMES: String = "SourceVolumes"

const val CLUS_NAME_RES_TYPE_TARGET_VOLUMES: String = "TargetVolumes"

const val CLUS_NAME_RES_TYPE_DATA_RESID: String = "DataResourceId"

const val CLUS_NAME_RES_TYPE_LOG_RESID: String = "LogResourceId"

const val CLUS_NAME_RES_TYPE_LOG_VOLUME: String = "LogVolume"

const val CLUS_NAME_RES_TYPE_REPLICATION_GROUPID: String = "ReplicationGroupId"

const val CLUS_NAME_RES_TYPE_CLUSTER_GROUPID: String = "ClusterGroupId"

const val CLUS_NAME_RES_TYPE_REPLICATION_GROUP_TYPE: String = "ReplicationClusterGroupType"

const val CLUS_NAME_RES_TYPE_MINIMUM_LOG_SIZE: String = "MinimumLogSizeInBytes"

const val CLUS_NAME_RES_TYPE_UNIT_LOG_SIZE_CHANGE: String = "UnitOfLogSizeChangeInBytes"

const val CLUS_NAME_RES_TYPE_LOG_MULTIPLE: String = "LogSizeMultiple"

const val CLUSREG_NAME_KEYVALUESTORE_NAME: String = "KeyValueStores"

const val CLUSREG_NAME_KEYVALUESTORE_MANAGERNAME: String = "ManagerName"

const val CLUSREG_NAME_KEYVALUESTORE_MANAGERPATH: String = "ManagerPath"

const val SR_REPLICATED_PARTITION_DISALLOW_MULTINODE_IO: UInt = 0x1u

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS_EX2_FLAG_ADD_VOLUME_INFO: UInt = 0x1u

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS_EX2_FLAG_FILTER_BY_POOL: UInt = 0x2u

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS_EX2_FLAG_INCLUDE_NON_SHARED_DISKS: UInt = 0x4u

const val STARTUP_ROUTINE: String = "Startup"

const val CLRES_VERSION_V1_00: UInt = 0x100u

const val STARTUP_EX_ROUTINE: String = "StartupEx"

const val CLRES_VERSION_V2_00: UInt = 0x200u

const val CLRES_VERSION_V3_00: UInt = 0x300u

const val CLRES_VERSION_V4_00: UInt = 0x400u

const val CLUSCTL_GET_OPERATION_CONTEXT_PARAMS_VERSION_1: UInt = 0x1u

const val CLUSRES_NAME_GET_OPERATION_CONTEXT_FLAGS: String = "Flags"

const val CLUSRESDLL_STATUS_OFFLINE_BUSY: UInt = 0x1u

const val CLUSRESDLL_STATUS_OFFLINE_SOURCE_THROTTLED: UInt = 0x2u

const val CLUSRESDLL_STATUS_OFFLINE_DESTINATION_THROTTLED: UInt = 0x4u

const val CLUSRESDLL_STATUS_OFFLINE_DESTINATION_REJECTED: UInt = 0x8u

const val CLUSRESDLL_STATUS_INSUFFICIENT_MEMORY: UInt = 0x10u

const val CLUSRESDLL_STATUS_INSUFFICIENT_PROCESSOR: UInt = 0x20u

const val CLUSRESDLL_STATUS_INSUFFICIENT_OTHER_RESOURCES: UInt = 0x40u

const val CLUSRESDLL_STATUS_INVALID_PARAMETERS: UInt = 0x80u

const val CLUSRESDLL_STATUS_NETWORK_NOT_AVAILABLE: UInt = 0x100u

const val CLUSRESDLL_STATUS_DO_NOT_COLLECT_WER_REPORT: UInt = 0x40000000u

const val CLUSRESDLL_STATUS_DUMP_NOW: UInt = 0x80000000u

const val CLUS_RESDLL_OPEN_RECOVER_MONITOR_STATE: UInt = 0x1u

const val CLUS_RESDLL_ONLINE_RECOVER_MONITOR_STATE: UInt = 0x1u

const val CLUS_RESDLL_ONLINE_IGNORE_RESOURCE_STATUS: UInt = 0x2u

const val CLUS_RESDLL_ONLINE_RETURN_TO_SOURCE_NODE_ON_ERROR: UInt = 0x4u

const val CLUS_RESDLL_ONLINE_RESTORE_ONLINE_STATE: UInt = 0x8u

const val CLUS_RESDLL_ONLINE_IGNORE_NETWORK_CONNECTIVITY: UInt = 0x10u

const val CLUS_RESDLL_OFFLINE_IGNORE_RESOURCE_STATUS: UInt = 0x1u

const val CLUS_RESDLL_OFFLINE_RETURN_TO_SOURCE_NODE_ON_ERROR: UInt = 0x2u

const val CLUS_RESDLL_OFFLINE_QUEUE_ENABLED: UInt = 0x4u

const val CLUS_RESDLL_OFFLINE_RETURNING_TO_SOURCE_NODE_BECAUSE_OF_ERROR: UInt = 0x8u

const val CLUS_RESDLL_OFFLINE_DUE_TO_EMBEDDED_FAILURE: UInt = 0x10u

const val CLUS_RESDLL_OFFLINE_IGNORE_NETWORK_CONNECTIVITY: UInt = 0x20u

const val CLUS_RESDLL_OFFLINE_DO_NOT_UPDATE_PERSISTENT_STATE: UInt = 0x40u

const val CLUS_RESDLL_OPEN_DONT_DELETE_TEMP_DISK: UInt = 0x2u

const val RESTYPE_MONITOR_SHUTTING_DOWN_NODE_STOP: UInt = 0x1u

const val RESTYPE_MONITOR_SHUTTING_DOWN_CLUSSVC_CRASH: UInt = 0x2u

const val RESUTIL_PROPITEM_READ_ONLY: UInt = 0x1u

const val RESUTIL_PROPITEM_REQUIRED: UInt = 0x2u

const val RESUTIL_PROPITEM_SIGNED: UInt = 0x4u

const val RESUTIL_PROPITEM_IN_MEMORY: UInt = 0x8u

const val LOCKED_MODE_FLAGS_DONT_REMOVE_FROM_MOVE_QUEUE: UInt = 0x1u

const val CLUSRES_DISABLE_WPR_WATCHDOG_FOR_ONLINE_CALLS: UInt = 0x1u

const val CLUSRES_DISABLE_WPR_WATCHDOG_FOR_OFFLINE_CALLS: UInt = 0x2u

const val CLUSTER_HEALTH_FAULT_PROPERTY_NAME: String = "ClusterHealth"

const val CLUSTER_HEALTH_FAULT_ARGS: UInt = 0x7u

const val CLUSTER_HEALTH_FAULT_ID: UInt = 0x0u

const val CLUSTER_HEALTH_FAULT_ERRORTYPE: UInt = 0x1u

const val CLUSTER_HEALTH_FAULT_ERRORCODE: UInt = 0x2u

const val CLUSTER_HEALTH_FAULT_DESCRIPTION: UInt = 0x3u

const val CLUSTER_HEALTH_FAULT_PROVIDER: UInt = 0x4u

const val CLUSTER_HEALTH_FAULT_FLAGS: UInt = 0x5u

const val CLUSTER_HEALTH_FAULT_RESERVED: UInt = 0x6u

const val CLUSTER_HEALTH_FAULT_ID_LABEL: String = "Id"

const val CLUSTER_HEALTH_FAULT_ERRORTYPE_LABEL: String = "ErrorType"

const val CLUSTER_HEALTH_FAULT_ERRORCODE_LABEL: String = "ErrorCode"

const val CLUSTER_HEALTH_FAULT_DESCRIPTION_LABEL: String = "Description"

const val CLUSTER_HEALTH_FAULT_PROVIDER_LABEL: String = "Provider"

const val CLUSTER_HEALTH_FAULT_FLAGS_LABEL: String = "Flags"

const val CLUSTER_HEALTH_FAULT_RESERVED_LABEL: String = "Reserved"

const val CLUS_CREATE_CRYPT_CONTAINER_NOT_FOUND: UInt = 0x1u

const val SET_APPINSTANCE_CSV_FLAGS_VALID_ONLY_IF_CSV_COORDINATOR: UInt = 0x1u

fun ClusapiSetReasonHandler(lpHandler: CPointer<*>?): COpaquePointer? = proc(procs, 0, "CLUSAPI.dll", "ClusapiSetReasonHandler").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpHandler)).toCPointer<COpaque>()

fun ClusapiSetReasonHandler(lpHandler: CValuesRef<*>?): COpaquePointer? = memScoped { ClusapiSetReasonHandler(lpHandler?.getPointer(this)) }

fun GetNodeClusterState(lpszNodeName: CPointer<*>?, pdwClusterState: CPointer<*>?): UInt = proc(procs, 1, "CLUSAPI.dll", "GetNodeClusterState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszNodeName), address(pdwClusterState)).toUInt()

fun GetNodeClusterState(lpszNodeName: CValuesRef<*>?, pdwClusterState: CValuesRef<*>?): UInt = memScoped { GetNodeClusterState(lpszNodeName?.getPointer(this), pdwClusterState?.getPointer(this)) }

fun OpenCluster(lpszClusterName: CPointer<*>?): Long = proc(procs, 2, "CLUSAPI.dll", "OpenCluster").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpszClusterName))

fun OpenCluster(lpszClusterName: CValuesRef<*>?): Long = memScoped { OpenCluster(lpszClusterName?.getPointer(this)) }

fun OpenClusterEx(lpszClusterName: CPointer<*>?, DesiredAccess: UInt, GrantedAccess: CPointer<*>?): Long = proc(procs, 3, "CLUSAPI.dll", "OpenClusterEx").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(lpszClusterName), DesiredAccess.toInt(), address(GrantedAccess))

fun OpenClusterEx(lpszClusterName: CValuesRef<*>?, DesiredAccess: UInt, GrantedAccess: CValuesRef<*>?): Long = memScoped { OpenClusterEx(lpszClusterName?.getPointer(this), DesiredAccess, GrantedAccess?.getPointer(this)) }

fun CloseCluster(hCluster: Long): Int = proc(procs, 4, "CLUSAPI.dll", "CloseCluster").toCPointer<CFunction<(Long) -> Int>>()!!(hCluster)

fun SetClusterName(hCluster: Long, lpszNewClusterName: CPointer<*>?): UInt = proc(procs, 5, "CLUSAPI.dll", "SetClusterName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(lpszNewClusterName)).toUInt()

fun SetClusterName(hCluster: Long, lpszNewClusterName: CValuesRef<*>?): UInt = memScoped { SetClusterName(hCluster, lpszNewClusterName?.getPointer(this)) }

fun SetClusterNameEx(hCluster: Long, lpszNewClusterName: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 6, "CLUSAPI.dll", "SetClusterNameEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hCluster, address(lpszNewClusterName), address(lpszReason)).toUInt()

fun SetClusterNameEx(hCluster: Long, lpszNewClusterName: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterNameEx(hCluster, lpszNewClusterName?.getPointer(this), lpszReason?.getPointer(this)) }

fun GetClusterInformation(hCluster: Long, lpszClusterName: CPointer<*>?, lpcchClusterName: CPointer<*>?, lpClusterInfo: CPointer<*>?): UInt = proc(procs, 7, "CLUSAPI.dll", "GetClusterInformation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hCluster, address(lpszClusterName), address(lpcchClusterName), address(lpClusterInfo)).toUInt()

fun GetClusterInformation(hCluster: Long, lpszClusterName: CValuesRef<*>?, lpcchClusterName: CValuesRef<*>?, lpClusterInfo: CValuesRef<*>?): UInt = memScoped { GetClusterInformation(hCluster, lpszClusterName?.getPointer(this), lpcchClusterName?.getPointer(this), lpClusterInfo?.getPointer(this)) }

fun GetClusterQuorumResource(hCluster: Long, lpszResourceName: CPointer<*>?, lpcchResourceName: CPointer<*>?, lpszDeviceName: CPointer<*>?, lpcchDeviceName: CPointer<*>?, lpdwMaxQuorumLogSize: CPointer<*>?): UInt = proc(procs, 8, "CLUSAPI.dll", "GetClusterQuorumResource").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(hCluster, address(lpszResourceName), address(lpcchResourceName), address(lpszDeviceName), address(lpcchDeviceName), address(lpdwMaxQuorumLogSize)).toUInt()

fun GetClusterQuorumResource(hCluster: Long, lpszResourceName: CValuesRef<*>?, lpcchResourceName: CValuesRef<*>?, lpszDeviceName: CValuesRef<*>?, lpcchDeviceName: CValuesRef<*>?, lpdwMaxQuorumLogSize: CValuesRef<*>?): UInt = memScoped { GetClusterQuorumResource(hCluster, lpszResourceName?.getPointer(this), lpcchResourceName?.getPointer(this), lpszDeviceName?.getPointer(this), lpcchDeviceName?.getPointer(this), lpdwMaxQuorumLogSize?.getPointer(this)) }

fun SetClusterQuorumResource(hResource: Long, lpszDeviceName: CPointer<*>?, dwMaxQuoLogSize: UInt): UInt = proc(procs, 9, "CLUSAPI.dll", "SetClusterQuorumResource").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hResource, address(lpszDeviceName), dwMaxQuoLogSize.toInt()).toUInt()

fun SetClusterQuorumResource(hResource: Long, lpszDeviceName: CValuesRef<*>?, dwMaxQuoLogSize: UInt): UInt = memScoped { SetClusterQuorumResource(hResource, lpszDeviceName?.getPointer(this), dwMaxQuoLogSize) }

fun SetClusterQuorumResourceEx(hResource: Long, lpszDeviceName: CPointer<*>?, dwMaxQuorumLogSize: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 10, "CLUSAPI.dll", "SetClusterQuorumResourceEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hResource, address(lpszDeviceName), dwMaxQuorumLogSize.toInt(), address(lpszReason)).toUInt()

fun SetClusterQuorumResourceEx(hResource: Long, lpszDeviceName: CValuesRef<*>?, dwMaxQuorumLogSize: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterQuorumResourceEx(hResource, lpszDeviceName?.getPointer(this), dwMaxQuorumLogSize, lpszReason?.getPointer(this)) }

fun BackupClusterDatabase(hCluster: Long, lpszPathName: CPointer<*>?): UInt = proc(procs, 11, "CLUSAPI.dll", "BackupClusterDatabase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(lpszPathName)).toUInt()

fun BackupClusterDatabase(hCluster: Long, lpszPathName: CValuesRef<*>?): UInt = memScoped { BackupClusterDatabase(hCluster, lpszPathName?.getPointer(this)) }

fun RestoreClusterDatabase(lpszPathName: CPointer<*>?, bForce: Int, lpszQuorumDriveLetter: CPointer<*>?): UInt = proc(procs, 12, "CLUSAPI.dll", "RestoreClusterDatabase").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpszPathName), bForce, address(lpszQuorumDriveLetter)).toUInt()

fun RestoreClusterDatabase(lpszPathName: CValuesRef<*>?, bForce: Int, lpszQuorumDriveLetter: CValuesRef<*>?): UInt = memScoped { RestoreClusterDatabase(lpszPathName?.getPointer(this), bForce, lpszQuorumDriveLetter?.getPointer(this)) }

fun SetClusterNetworkPriorityOrder(hCluster: Long, NetworkCount: UInt, NetworkList: CPointer<*>?): UInt = proc(procs, 13, "CLUSAPI.dll", "SetClusterNetworkPriorityOrder").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hCluster, NetworkCount.toInt(), address(NetworkList)).toUInt()

fun SetClusterNetworkPriorityOrder(hCluster: Long, NetworkCount: UInt, NetworkList: CValuesRef<*>?): UInt = memScoped { SetClusterNetworkPriorityOrder(hCluster, NetworkCount, NetworkList?.getPointer(this)) }

fun SetClusterServiceAccountPassword(lpszClusterName: CPointer<*>?, lpszNewPassword: CPointer<*>?, dwFlags: UInt, lpReturnStatusBuffer: CPointer<*>?, lpcbReturnStatusBufferSize: CPointer<*>?): UInt = proc(procs, 14, "CLUSAPI.dll", "SetClusterServiceAccountPassword").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(lpszClusterName), address(lpszNewPassword), dwFlags.toInt(), address(lpReturnStatusBuffer), address(lpcbReturnStatusBufferSize)).toUInt()

fun SetClusterServiceAccountPassword(lpszClusterName: CValuesRef<*>?, lpszNewPassword: CValuesRef<*>?, dwFlags: UInt, lpReturnStatusBuffer: CValuesRef<*>?, lpcbReturnStatusBufferSize: CValuesRef<*>?): UInt = memScoped { SetClusterServiceAccountPassword(lpszClusterName?.getPointer(this), lpszNewPassword?.getPointer(this), dwFlags, lpReturnStatusBuffer?.getPointer(this), lpcbReturnStatusBufferSize?.getPointer(this)) }

fun ClusterControl(hCluster: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 15, "CLUSAPI.dll", "ClusterControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCluster, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterControl(hCluster: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterControl(hCluster, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterControlEx(hCluster: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 16, "CLUSAPI.dll", "ClusterControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hCluster, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterControlEx(hCluster: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterControlEx(hCluster, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterUpgradeFunctionalLevel(hCluster: Long, perform: Int, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?): UInt = proc(procs, 17, "CLUSAPI.dll", "ClusterUpgradeFunctionalLevel").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hCluster, perform, address(pfnProgressCallback), address(pvCallbackArg)).toUInt()

fun ClusterUpgradeFunctionalLevel(hCluster: Long, perform: Int, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?): UInt = memScoped { ClusterUpgradeFunctionalLevel(hCluster, perform, pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this)) }

fun CreateClusterNotifyPortV2(hChange: Long, hCluster: Long, Filters: CPointer<*>?, dwFilterCount: UInt, dwNotifyKey: ULong): Long = proc(procs, 18, "CLUSAPI.dll", "CreateClusterNotifyPortV2").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Long>>()!!(hChange, hCluster, address(Filters), dwFilterCount.toInt(), dwNotifyKey.toLong())

fun CreateClusterNotifyPortV2(hChange: Long, hCluster: Long, Filters: CValuesRef<*>?, dwFilterCount: UInt, dwNotifyKey: ULong): Long = memScoped { CreateClusterNotifyPortV2(hChange, hCluster, Filters?.getPointer(this), dwFilterCount, dwNotifyKey) }

fun RegisterClusterNotifyV2(hChange: Long, Filter: CValue<NOTIFY_FILTER_AND_TYPE>, hObject: CPointer<*>?, dwNotifyKey: ULong): UInt = memScoped { proc(procs, 19, "CLUSAPI.dll", "RegisterClusterNotifyV2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hChange, byValue(Filter.getPointer(this), sizeOf<NOTIFY_FILTER_AND_TYPE>()), address(hObject), dwNotifyKey.toLong()).toUInt() }

fun RegisterClusterNotifyV2(hChange: Long, Filter: CValue<NOTIFY_FILTER_AND_TYPE>, hObject: CValuesRef<*>?, dwNotifyKey: ULong): UInt = memScoped { RegisterClusterNotifyV2(hChange, Filter, hObject?.getPointer(this), dwNotifyKey) }

fun GetNotifyEventHandle(hChange: Long, lphTargetEvent: CPointer<*>?): UInt = proc(procs, 20, "CLUSAPI.dll", "GetNotifyEventHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hChange, address(lphTargetEvent)).toUInt()

fun GetNotifyEventHandle(hChange: Long, lphTargetEvent: CValuesRef<*>?): UInt = memScoped { GetNotifyEventHandle(hChange, lphTargetEvent?.getPointer(this)) }

fun GetClusterNotifyV2(hChange: Long, lpdwNotifyKey: CPointer<*>?, pFilterAndType: CPointer<*>?, buffer: CPointer<*>?, lpbBufferSize: CPointer<*>?, lpszObjectId: CPointer<*>?, lpcchObjectId: CPointer<*>?, lpszParentId: CPointer<*>?, lpcchParentId: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?, lpszType: CPointer<*>?, lpcchType: CPointer<*>?, dwMilliseconds: UInt): UInt = proc(procs, 21, "CLUSAPI.dll", "GetClusterNotifyV2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(hChange, address(lpdwNotifyKey), address(pFilterAndType), address(buffer), address(lpbBufferSize), address(lpszObjectId), address(lpcchObjectId), address(lpszParentId), address(lpcchParentId), address(lpszName), address(lpcchName), address(lpszType), address(lpcchType), dwMilliseconds.toInt()).toUInt()

fun GetClusterNotifyV2(hChange: Long, lpdwNotifyKey: CValuesRef<*>?, pFilterAndType: CValuesRef<*>?, buffer: CValuesRef<*>?, lpbBufferSize: CValuesRef<*>?, lpszObjectId: CValuesRef<*>?, lpcchObjectId: CValuesRef<*>?, lpszParentId: CValuesRef<*>?, lpcchParentId: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?, lpszType: CValuesRef<*>?, lpcchType: CValuesRef<*>?, dwMilliseconds: UInt): UInt = memScoped { GetClusterNotifyV2(hChange, lpdwNotifyKey?.getPointer(this), pFilterAndType?.getPointer(this), buffer?.getPointer(this), lpbBufferSize?.getPointer(this), lpszObjectId?.getPointer(this), lpcchObjectId?.getPointer(this), lpszParentId?.getPointer(this), lpcchParentId?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this), lpszType?.getPointer(this), lpcchType?.getPointer(this), dwMilliseconds) }

fun CreateClusterNotifyPort(hChange: Long, hCluster: Long, dwFilter: UInt, dwNotifyKey: ULong): Long = proc(procs, 22, "CLUSAPI.dll", "CreateClusterNotifyPort").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(hChange, hCluster, dwFilter.toInt(), dwNotifyKey.toLong())

fun RegisterClusterNotify(hChange: Long, dwFilterType: UInt, hObject: CPointer<*>?, dwNotifyKey: ULong): UInt = proc(procs, 23, "CLUSAPI.dll", "RegisterClusterNotify").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hChange, dwFilterType.toInt(), address(hObject), dwNotifyKey.toLong()).toUInt()

fun RegisterClusterNotify(hChange: Long, dwFilterType: UInt, hObject: CValuesRef<*>?, dwNotifyKey: ULong): UInt = memScoped { RegisterClusterNotify(hChange, dwFilterType, hObject?.getPointer(this), dwNotifyKey) }

fun GetClusterNotify(hChange: Long, lpdwNotifyKey: CPointer<*>?, lpdwFilterType: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?, dwMilliseconds: UInt): UInt = proc(procs, 24, "CLUSAPI.dll", "GetClusterNotify").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(hChange, address(lpdwNotifyKey), address(lpdwFilterType), address(lpszName), address(lpcchName), dwMilliseconds.toInt()).toUInt()

fun GetClusterNotify(hChange: Long, lpdwNotifyKey: CValuesRef<*>?, lpdwFilterType: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?, dwMilliseconds: UInt): UInt = memScoped { GetClusterNotify(hChange, lpdwNotifyKey?.getPointer(this), lpdwFilterType?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this), dwMilliseconds) }

fun CloseClusterNotifyPort(hChange: Long): Int = proc(procs, 25, "CLUSAPI.dll", "CloseClusterNotifyPort").toCPointer<CFunction<(Long) -> Int>>()!!(hChange)

fun ClusterOpenEnum(hCluster: Long, dwType: UInt): Long = proc(procs, 26, "CLUSAPI.dll", "ClusterOpenEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hCluster, dwType.toInt())

fun ClusterGetEnumCount(hEnum: Long): UInt = proc(procs, 27, "CLUSAPI.dll", "ClusterGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hEnum).toUInt()

fun ClusterEnum(hEnum: Long, dwIndex: UInt, lpdwType: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 28, "CLUSAPI.dll", "ClusterEnum").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hEnum, dwIndex.toInt(), address(lpdwType), address(lpszName), address(lpcchName)).toUInt()

fun ClusterEnum(hEnum: Long, dwIndex: UInt, lpdwType: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterEnum(hEnum, dwIndex, lpdwType?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterCloseEnum(hEnum: Long): UInt = proc(procs, 29, "CLUSAPI.dll", "ClusterCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hEnum).toUInt()

fun ClusterOpenEnumEx(hCluster: Long, dwType: UInt, pOptions: CPointer<*>?): Long = proc(procs, 30, "CLUSAPI.dll", "ClusterOpenEnumEx").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(hCluster, dwType.toInt(), address(pOptions))

fun ClusterOpenEnumEx(hCluster: Long, dwType: UInt, pOptions: CValuesRef<*>?): Long = memScoped { ClusterOpenEnumEx(hCluster, dwType, pOptions?.getPointer(this)) }

fun ClusterGetEnumCountEx(hClusterEnum: Long): UInt = proc(procs, 31, "CLUSAPI.dll", "ClusterGetEnumCountEx").toCPointer<CFunction<(Long) -> Int>>()!!(hClusterEnum).toUInt()

fun ClusterEnumEx(hClusterEnum: Long, dwIndex: UInt, pItem: CPointer<*>?, cbItem: CPointer<*>?): UInt = proc(procs, 32, "CLUSAPI.dll", "ClusterEnumEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hClusterEnum, dwIndex.toInt(), address(pItem), address(cbItem)).toUInt()

fun ClusterEnumEx(hClusterEnum: Long, dwIndex: UInt, pItem: CValuesRef<*>?, cbItem: CValuesRef<*>?): UInt = memScoped { ClusterEnumEx(hClusterEnum, dwIndex, pItem?.getPointer(this), cbItem?.getPointer(this)) }

fun ClusterCloseEnumEx(hClusterEnum: Long): UInt = proc(procs, 33, "CLUSAPI.dll", "ClusterCloseEnumEx").toCPointer<CFunction<(Long) -> Int>>()!!(hClusterEnum).toUInt()

fun CreateClusterGroupSet(hCluster: Long, groupSetName: CPointer<*>?): Long = proc(procs, 34, "CLUSAPI.dll", "CreateClusterGroupSet").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(groupSetName))

fun CreateClusterGroupSet(hCluster: Long, groupSetName: CValuesRef<*>?): Long = memScoped { CreateClusterGroupSet(hCluster, groupSetName?.getPointer(this)) }

fun OpenClusterGroupSet(hCluster: Long, lpszGroupSetName: CPointer<*>?): Long = proc(procs, 35, "CLUSAPI.dll", "OpenClusterGroupSet").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszGroupSetName))

fun OpenClusterGroupSet(hCluster: Long, lpszGroupSetName: CValuesRef<*>?): Long = memScoped { OpenClusterGroupSet(hCluster, lpszGroupSetName?.getPointer(this)) }

fun CloseClusterGroupSet(hGroupSet: Long): Int = proc(procs, 36, "CLUSAPI.dll", "CloseClusterGroupSet").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupSet)

fun DeleteClusterGroupSet(hGroupSet: Long): UInt = proc(procs, 37, "CLUSAPI.dll", "DeleteClusterGroupSet").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupSet).toUInt()

fun DeleteClusterGroupSetEx(hGroupSet: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 38, "CLUSAPI.dll", "DeleteClusterGroupSetEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroupSet, address(lpszReason)).toUInt()

fun DeleteClusterGroupSetEx(hGroupSet: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { DeleteClusterGroupSetEx(hGroupSet, lpszReason?.getPointer(this)) }

fun ClusterAddGroupToGroupSet(hGroupSet: Long, hGroup: Long): UInt = proc(procs, 39, "CLUSAPI.dll", "ClusterAddGroupToGroupSet").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroupSet, hGroup).toUInt()

fun ClusterAddGroupToGroupSetWithDomains(hGroupSet: Long, hGroup: Long, faultDomain: UInt, updateDomain: UInt): UInt = proc(procs, 40, "CLUSAPI.dll", "ClusterAddGroupToGroupSetWithDomains").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(hGroupSet, hGroup, faultDomain.toInt(), updateDomain.toInt()).toUInt()

fun ClusterAddGroupToGroupSetWithDomainsEx(hGroupSet: Long, hGroup: Long, faultDomain: UInt, updateDomain: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 41, "CLUSAPI.dll", "ClusterAddGroupToGroupSetWithDomainsEx").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hGroupSet, hGroup, faultDomain.toInt(), updateDomain.toInt(), address(lpszReason)).toUInt()

fun ClusterAddGroupToGroupSetWithDomainsEx(hGroupSet: Long, hGroup: Long, faultDomain: UInt, updateDomain: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterAddGroupToGroupSetWithDomainsEx(hGroupSet, hGroup, faultDomain, updateDomain, lpszReason?.getPointer(this)) }

fun ClusterRemoveGroupFromGroupSet(hGroup: Long): UInt = proc(procs, 42, "CLUSAPI.dll", "ClusterRemoveGroupFromGroupSet").toCPointer<CFunction<(Long) -> Int>>()!!(hGroup).toUInt()

fun ClusterRemoveGroupFromGroupSetEx(hGroup: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 43, "CLUSAPI.dll", "ClusterRemoveGroupFromGroupSetEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, address(lpszReason)).toUInt()

fun ClusterRemoveGroupFromGroupSetEx(hGroup: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterRemoveGroupFromGroupSetEx(hGroup, lpszReason?.getPointer(this)) }

fun ClusterGroupSetControl(hGroupSet: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 44, "CLUSAPI.dll", "ClusterGroupSetControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hGroupSet, hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterGroupSetControl(hGroupSet: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterGroupSetControl(hGroupSet, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterGroupSetControlEx(hGroupSet: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 45, "CLUSAPI.dll", "ClusterGroupSetControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hGroupSet, hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterGroupSetControlEx(hGroupSet: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterGroupSetControlEx(hGroupSet, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun AddClusterGroupDependency(hDependentGroup: Long, hProviderGroup: Long): UInt = proc(procs, 46, "CLUSAPI.dll", "AddClusterGroupDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hDependentGroup, hProviderGroup).toUInt()

fun AddClusterGroupDependencyEx(hDependentGroup: Long, hProviderGroup: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 47, "CLUSAPI.dll", "AddClusterGroupDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hDependentGroup, hProviderGroup, address(lpszReason)).toUInt()

fun AddClusterGroupDependencyEx(hDependentGroup: Long, hProviderGroup: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { AddClusterGroupDependencyEx(hDependentGroup, hProviderGroup, lpszReason?.getPointer(this)) }

fun SetGroupDependencyExpression(hGroup: Long, lpszDependencyExpression: CPointer<*>?): UInt = proc(procs, 48, "CLUSAPI.dll", "SetGroupDependencyExpression").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, address(lpszDependencyExpression)).toUInt()

fun SetGroupDependencyExpression(hGroup: Long, lpszDependencyExpression: CValuesRef<*>?): UInt = memScoped { SetGroupDependencyExpression(hGroup, lpszDependencyExpression?.getPointer(this)) }

fun SetGroupDependencyExpressionEx(hGroup: Long, lpszDependencyExpression: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 49, "CLUSAPI.dll", "SetGroupDependencyExpressionEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroup, address(lpszDependencyExpression), address(lpszReason)).toUInt()

fun SetGroupDependencyExpressionEx(hGroup: Long, lpszDependencyExpression: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetGroupDependencyExpressionEx(hGroup, lpszDependencyExpression?.getPointer(this), lpszReason?.getPointer(this)) }

fun RemoveClusterGroupDependency(hGroup: Long, hDependsOn: Long): UInt = proc(procs, 50, "CLUSAPI.dll", "RemoveClusterGroupDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, hDependsOn).toUInt()

fun RemoveClusterGroupDependencyEx(hGroup: Long, hDependsOn: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 51, "CLUSAPI.dll", "RemoveClusterGroupDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroup, hDependsOn, address(lpszReason)).toUInt()

fun RemoveClusterGroupDependencyEx(hGroup: Long, hDependsOn: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { RemoveClusterGroupDependencyEx(hGroup, hDependsOn, lpszReason?.getPointer(this)) }

fun AddClusterGroupSetDependency(hDependentGroupSet: Long, hProviderGroupSet: Long): UInt = proc(procs, 52, "CLUSAPI.dll", "AddClusterGroupSetDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hDependentGroupSet, hProviderGroupSet).toUInt()

fun AddClusterGroupSetDependencyEx(hDependentGroupSet: Long, hProviderGroupSet: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 53, "CLUSAPI.dll", "AddClusterGroupSetDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hDependentGroupSet, hProviderGroupSet, address(lpszReason)).toUInt()

fun AddClusterGroupSetDependencyEx(hDependentGroupSet: Long, hProviderGroupSet: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { AddClusterGroupSetDependencyEx(hDependentGroupSet, hProviderGroupSet, lpszReason?.getPointer(this)) }

fun SetClusterGroupSetDependencyExpression(hGroupSet: Long, lpszDependencyExprssion: CPointer<*>?): UInt = proc(procs, 54, "CLUSAPI.dll", "SetClusterGroupSetDependencyExpression").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroupSet, address(lpszDependencyExprssion)).toUInt()

fun SetClusterGroupSetDependencyExpression(hGroupSet: Long, lpszDependencyExprssion: CValuesRef<*>?): UInt = memScoped { SetClusterGroupSetDependencyExpression(hGroupSet, lpszDependencyExprssion?.getPointer(this)) }

fun SetClusterGroupSetDependencyExpressionEx(hGroupSet: Long, lpszDependencyExpression: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 55, "CLUSAPI.dll", "SetClusterGroupSetDependencyExpressionEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroupSet, address(lpszDependencyExpression), address(lpszReason)).toUInt()

fun SetClusterGroupSetDependencyExpressionEx(hGroupSet: Long, lpszDependencyExpression: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterGroupSetDependencyExpressionEx(hGroupSet, lpszDependencyExpression?.getPointer(this), lpszReason?.getPointer(this)) }

fun RemoveClusterGroupSetDependency(hGroupSet: Long, hDependsOn: Long): UInt = proc(procs, 56, "CLUSAPI.dll", "RemoveClusterGroupSetDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroupSet, hDependsOn).toUInt()

fun RemoveClusterGroupSetDependencyEx(hGroupSet: Long, hDependsOn: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 57, "CLUSAPI.dll", "RemoveClusterGroupSetDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroupSet, hDependsOn, address(lpszReason)).toUInt()

fun RemoveClusterGroupSetDependencyEx(hGroupSet: Long, hDependsOn: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { RemoveClusterGroupSetDependencyEx(hGroupSet, hDependsOn, lpszReason?.getPointer(this)) }

fun AddClusterGroupToGroupSetDependency(hDependentGroup: Long, hProviderGroupSet: Long): UInt = proc(procs, 58, "CLUSAPI.dll", "AddClusterGroupToGroupSetDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hDependentGroup, hProviderGroupSet).toUInt()

fun AddClusterGroupToGroupSetDependencyEx(hDependentGroup: Long, hProviderGroupSet: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 59, "CLUSAPI.dll", "AddClusterGroupToGroupSetDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hDependentGroup, hProviderGroupSet, address(lpszReason)).toUInt()

fun AddClusterGroupToGroupSetDependencyEx(hDependentGroup: Long, hProviderGroupSet: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { AddClusterGroupToGroupSetDependencyEx(hDependentGroup, hProviderGroupSet, lpszReason?.getPointer(this)) }

fun RemoveClusterGroupToGroupSetDependency(hGroup: Long, hDependsOn: Long): UInt = proc(procs, 60, "CLUSAPI.dll", "RemoveClusterGroupToGroupSetDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, hDependsOn).toUInt()

fun RemoveClusterGroupToGroupSetDependencyEx(hGroup: Long, hDependsOn: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 61, "CLUSAPI.dll", "RemoveClusterGroupToGroupSetDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroup, hDependsOn, address(lpszReason)).toUInt()

fun RemoveClusterGroupToGroupSetDependencyEx(hGroup: Long, hDependsOn: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { RemoveClusterGroupToGroupSetDependencyEx(hGroup, hDependsOn, lpszReason?.getPointer(this)) }

fun ClusterGroupSetOpenEnum(hCluster: Long): Long = proc(procs, 62, "CLUSAPI.dll", "ClusterGroupSetOpenEnum").toCPointer<CFunction<(Long) -> Long>>()!!(hCluster)

fun ClusterGroupSetGetEnumCount(hGroupSetEnum: Long): UInt = proc(procs, 63, "CLUSAPI.dll", "ClusterGroupSetGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupSetEnum).toUInt()

fun ClusterGroupSetEnum(hGroupSetEnum: Long, dwIndex: UInt, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 64, "CLUSAPI.dll", "ClusterGroupSetEnum").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hGroupSetEnum, dwIndex.toInt(), address(lpszName), address(lpcchName)).toUInt()

fun ClusterGroupSetEnum(hGroupSetEnum: Long, dwIndex: UInt, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterGroupSetEnum(hGroupSetEnum, dwIndex, lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterGroupSetCloseEnum(hGroupSetEnum: Long): UInt = proc(procs, 65, "CLUSAPI.dll", "ClusterGroupSetCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupSetEnum).toUInt()

fun AddCrossClusterGroupSetDependency(hDependentGroupSet: Long, lpRemoteClusterName: CPointer<*>?, lpRemoteGroupSetName: CPointer<*>?): UInt = proc(procs, 66, "CLUSAPI.dll", "AddCrossClusterGroupSetDependency").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hDependentGroupSet, address(lpRemoteClusterName), address(lpRemoteGroupSetName)).toUInt()

fun AddCrossClusterGroupSetDependency(hDependentGroupSet: Long, lpRemoteClusterName: CValuesRef<*>?, lpRemoteGroupSetName: CValuesRef<*>?): UInt = memScoped { AddCrossClusterGroupSetDependency(hDependentGroupSet, lpRemoteClusterName?.getPointer(this), lpRemoteGroupSetName?.getPointer(this)) }

fun RemoveCrossClusterGroupSetDependency(hDependentGroupSet: Long, lpRemoteClusterName: CPointer<*>?, lpRemoteGroupSetName: CPointer<*>?): UInt = proc(procs, 67, "CLUSAPI.dll", "RemoveCrossClusterGroupSetDependency").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hDependentGroupSet, address(lpRemoteClusterName), address(lpRemoteGroupSetName)).toUInt()

fun RemoveCrossClusterGroupSetDependency(hDependentGroupSet: Long, lpRemoteClusterName: CValuesRef<*>?, lpRemoteGroupSetName: CValuesRef<*>?): UInt = memScoped { RemoveCrossClusterGroupSetDependency(hDependentGroupSet, lpRemoteClusterName?.getPointer(this), lpRemoteGroupSetName?.getPointer(this)) }

fun CreateClusterAvailabilitySet(hCluster: Long, lpAvailabilitySetName: CPointer<*>?, pAvailabilitySetConfig: CPointer<*>?): Long = proc(procs, 68, "CLUSAPI.dll", "CreateClusterAvailabilitySet").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(hCluster, address(lpAvailabilitySetName), address(pAvailabilitySetConfig))

fun CreateClusterAvailabilitySet(hCluster: Long, lpAvailabilitySetName: CValuesRef<*>?, pAvailabilitySetConfig: CValuesRef<*>?): Long = memScoped { CreateClusterAvailabilitySet(hCluster, lpAvailabilitySetName?.getPointer(this), pAvailabilitySetConfig?.getPointer(this)) }

fun ClusterNodeReplacement(hCluster: Long, lpszNodeNameCurrent: CPointer<*>?, lpszNodeNameNew: CPointer<*>?): UInt = proc(procs, 69, "CLUSAPI.dll", "ClusterNodeReplacement").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hCluster, address(lpszNodeNameCurrent), address(lpszNodeNameNew)).toUInt()

fun ClusterNodeReplacement(hCluster: Long, lpszNodeNameCurrent: CValuesRef<*>?, lpszNodeNameNew: CValuesRef<*>?): UInt = memScoped { ClusterNodeReplacement(hCluster, lpszNodeNameCurrent?.getPointer(this), lpszNodeNameNew?.getPointer(this)) }

fun ClusterCreateAffinityRule(hCluster: Long, ruleName: CPointer<*>?, ruleType: Int): UInt = proc(procs, 70, "CLUSAPI.dll", "ClusterCreateAffinityRule").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCluster, address(ruleName), ruleType).toUInt()

fun ClusterCreateAffinityRule(hCluster: Long, ruleName: CValuesRef<*>?, ruleType: Int): UInt = memScoped { ClusterCreateAffinityRule(hCluster, ruleName?.getPointer(this), ruleType) }

fun ClusterRemoveAffinityRule(hCluster: Long, ruleName: CPointer<*>?): UInt = proc(procs, 71, "CLUSAPI.dll", "ClusterRemoveAffinityRule").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(ruleName)).toUInt()

fun ClusterRemoveAffinityRule(hCluster: Long, ruleName: CValuesRef<*>?): UInt = memScoped { ClusterRemoveAffinityRule(hCluster, ruleName?.getPointer(this)) }

fun ClusterAddGroupToAffinityRule(hCluster: Long, ruleName: CPointer<*>?, hGroup: Long): UInt = proc(procs, 72, "CLUSAPI.dll", "ClusterAddGroupToAffinityRule").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hCluster, address(ruleName), hGroup).toUInt()

fun ClusterAddGroupToAffinityRule(hCluster: Long, ruleName: CValuesRef<*>?, hGroup: Long): UInt = memScoped { ClusterAddGroupToAffinityRule(hCluster, ruleName?.getPointer(this), hGroup) }

fun ClusterRemoveGroupFromAffinityRule(hCluster: Long, ruleName: CPointer<*>?, hGroup: Long): UInt = proc(procs, 73, "CLUSAPI.dll", "ClusterRemoveGroupFromAffinityRule").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hCluster, address(ruleName), hGroup).toUInt()

fun ClusterRemoveGroupFromAffinityRule(hCluster: Long, ruleName: CValuesRef<*>?, hGroup: Long): UInt = memScoped { ClusterRemoveGroupFromAffinityRule(hCluster, ruleName?.getPointer(this), hGroup) }

fun ClusterAffinityRuleControl(hCluster: Long, affinityRuleName: CPointer<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 74, "CLUSAPI.dll", "ClusterAffinityRuleControl").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCluster, address(affinityRuleName), hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterAffinityRuleControl(hCluster: Long, affinityRuleName: CValuesRef<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterAffinityRuleControl(hCluster, affinityRuleName?.getPointer(this), hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun OpenClusterNode(hCluster: Long, lpszNodeName: CPointer<*>?): Long = proc(procs, 75, "CLUSAPI.dll", "OpenClusterNode").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszNodeName))

fun OpenClusterNode(hCluster: Long, lpszNodeName: CValuesRef<*>?): Long = memScoped { OpenClusterNode(hCluster, lpszNodeName?.getPointer(this)) }

fun OpenClusterNodeEx(hCluster: Long, lpszNodeName: CPointer<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CPointer<*>?): Long = proc(procs, 76, "CLUSAPI.dll", "OpenClusterNodeEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(hCluster, address(lpszNodeName), dwDesiredAccess.toInt(), address(lpdwGrantedAccess))

fun OpenClusterNodeEx(hCluster: Long, lpszNodeName: CValuesRef<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CValuesRef<*>?): Long = memScoped { OpenClusterNodeEx(hCluster, lpszNodeName?.getPointer(this), dwDesiredAccess, lpdwGrantedAccess?.getPointer(this)) }

fun OpenClusterNodeById(hCluster: Long, nodeId: UInt): Long = proc(procs, 77, "CLUSAPI.dll", "OpenClusterNodeById").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hCluster, nodeId.toInt())

fun CloseClusterNode(hNode: Long): Int = proc(procs, 78, "CLUSAPI.dll", "CloseClusterNode").toCPointer<CFunction<(Long) -> Int>>()!!(hNode)

fun GetClusterNodeState(hNode: Long): Int = proc(procs, 79, "CLUSAPI.dll", "GetClusterNodeState").toCPointer<CFunction<(Long) -> Int>>()!!(hNode)

fun GetClusterNodeId(hNode: Long, lpszNodeId: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 80, "CLUSAPI.dll", "GetClusterNodeId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hNode, address(lpszNodeId), address(lpcchName)).toUInt()

fun GetClusterNodeId(hNode: Long, lpszNodeId: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { GetClusterNodeId(hNode, lpszNodeId?.getPointer(this), lpcchName?.getPointer(this)) }

fun GetClusterFromNode(hNode: Long): Long = proc(procs, 81, "CLUSAPI.dll", "GetClusterFromNode").toCPointer<CFunction<(Long) -> Long>>()!!(hNode)

fun PauseClusterNode(hNode: Long): UInt = proc(procs, 82, "CLUSAPI.dll", "PauseClusterNode").toCPointer<CFunction<(Long) -> Int>>()!!(hNode).toUInt()

fun ResumeClusterNode(hNode: Long): UInt = proc(procs, 83, "CLUSAPI.dll", "ResumeClusterNode").toCPointer<CFunction<(Long) -> Int>>()!!(hNode).toUInt()

fun EvictClusterNode(hNode: Long): UInt = proc(procs, 84, "CLUSAPI.dll", "EvictClusterNode").toCPointer<CFunction<(Long) -> Int>>()!!(hNode).toUInt()

fun ClusterNetInterfaceOpenEnum(hCluster: Long, lpszNodeName: CPointer<*>?, lpszNetworkName: CPointer<*>?): Long = proc(procs, 85, "CLUSAPI.dll", "ClusterNetInterfaceOpenEnum").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(hCluster, address(lpszNodeName), address(lpszNetworkName))

fun ClusterNetInterfaceOpenEnum(hCluster: Long, lpszNodeName: CValuesRef<*>?, lpszNetworkName: CValuesRef<*>?): Long = memScoped { ClusterNetInterfaceOpenEnum(hCluster, lpszNodeName?.getPointer(this), lpszNetworkName?.getPointer(this)) }

fun ClusterNetInterfaceEnum(hNetInterfaceEnum: Long, dwIndex: UInt, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 86, "CLUSAPI.dll", "ClusterNetInterfaceEnum").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hNetInterfaceEnum, dwIndex.toInt(), address(lpszName), address(lpcchName)).toUInt()

fun ClusterNetInterfaceEnum(hNetInterfaceEnum: Long, dwIndex: UInt, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterNetInterfaceEnum(hNetInterfaceEnum, dwIndex, lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterNetInterfaceCloseEnum(hNetInterfaceEnum: Long): UInt = proc(procs, 87, "CLUSAPI.dll", "ClusterNetInterfaceCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hNetInterfaceEnum).toUInt()

fun ClusterNodeOpenEnum(hNode: Long, dwType: UInt): Long = proc(procs, 88, "CLUSAPI.dll", "ClusterNodeOpenEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hNode, dwType.toInt())

fun ClusterNodeOpenEnumEx(hNode: Long, dwType: UInt, pOptions: CPointer<*>?): Long = proc(procs, 89, "CLUSAPI.dll", "ClusterNodeOpenEnumEx").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(hNode, dwType.toInt(), address(pOptions))

fun ClusterNodeOpenEnumEx(hNode: Long, dwType: UInt, pOptions: CValuesRef<*>?): Long = memScoped { ClusterNodeOpenEnumEx(hNode, dwType, pOptions?.getPointer(this)) }

fun ClusterNodeGetEnumCountEx(hNodeEnum: Long): UInt = proc(procs, 90, "CLUSAPI.dll", "ClusterNodeGetEnumCountEx").toCPointer<CFunction<(Long) -> Int>>()!!(hNodeEnum).toUInt()

fun ClusterNodeEnumEx(hNodeEnum: Long, dwIndex: UInt, pItem: CPointer<*>?, cbItem: CPointer<*>?): UInt = proc(procs, 91, "CLUSAPI.dll", "ClusterNodeEnumEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hNodeEnum, dwIndex.toInt(), address(pItem), address(cbItem)).toUInt()

fun ClusterNodeEnumEx(hNodeEnum: Long, dwIndex: UInt, pItem: CValuesRef<*>?, cbItem: CValuesRef<*>?): UInt = memScoped { ClusterNodeEnumEx(hNodeEnum, dwIndex, pItem?.getPointer(this), cbItem?.getPointer(this)) }

fun ClusterNodeCloseEnumEx(hNodeEnum: Long): UInt = proc(procs, 92, "CLUSAPI.dll", "ClusterNodeCloseEnumEx").toCPointer<CFunction<(Long) -> Int>>()!!(hNodeEnum).toUInt()

fun ClusterNodeGetEnumCount(hNodeEnum: Long): UInt = proc(procs, 93, "CLUSAPI.dll", "ClusterNodeGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hNodeEnum).toUInt()

fun ClusterNodeCloseEnum(hNodeEnum: Long): UInt = proc(procs, 94, "CLUSAPI.dll", "ClusterNodeCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hNodeEnum).toUInt()

fun ClusterNodeEnum(hNodeEnum: Long, dwIndex: UInt, lpdwType: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 95, "CLUSAPI.dll", "ClusterNodeEnum").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hNodeEnum, dwIndex.toInt(), address(lpdwType), address(lpszName), address(lpcchName)).toUInt()

fun ClusterNodeEnum(hNodeEnum: Long, dwIndex: UInt, lpdwType: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterNodeEnum(hNodeEnum, dwIndex, lpdwType?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun EvictClusterNodeEx(hNode: Long, dwTimeOut: UInt, phrCleanupStatus: CPointer<*>?): UInt = proc(procs, 96, "CLUSAPI.dll", "EvictClusterNodeEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hNode, dwTimeOut.toInt(), address(phrCleanupStatus)).toUInt()

fun EvictClusterNodeEx(hNode: Long, dwTimeOut: UInt, phrCleanupStatus: CValuesRef<*>?): UInt = memScoped { EvictClusterNodeEx(hNode, dwTimeOut, phrCleanupStatus?.getPointer(this)) }

fun EvictClusterNodeEx2(hNode: Long, dwTimeout: UInt, phrCleanupStatus: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 97, "CLUSAPI.dll", "EvictClusterNodeEx2").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hNode, dwTimeout.toInt(), address(phrCleanupStatus), address(lpszReason)).toUInt()

fun EvictClusterNodeEx2(hNode: Long, dwTimeout: UInt, phrCleanupStatus: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { EvictClusterNodeEx2(hNode, dwTimeout, phrCleanupStatus?.getPointer(this), lpszReason?.getPointer(this)) }

fun GetClusterResourceTypeKey(hCluster: Long, lpszTypeName: CPointer<*>?, samDesired: UInt): COpaquePointer? = proc(procs, 98, "CLUSAPI.dll", "GetClusterResourceTypeKey").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(hCluster, address(lpszTypeName), samDesired.toInt()).toCPointer<COpaque>()

fun GetClusterResourceTypeKey(hCluster: Long, lpszTypeName: CValuesRef<*>?, samDesired: UInt): COpaquePointer? = memScoped { GetClusterResourceTypeKey(hCluster, lpszTypeName?.getPointer(this), samDesired) }

fun CreateClusterGroup(hCluster: Long, lpszGroupName: CPointer<*>?): Long = proc(procs, 99, "CLUSAPI.dll", "CreateClusterGroup").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszGroupName))

fun CreateClusterGroup(hCluster: Long, lpszGroupName: CValuesRef<*>?): Long = memScoped { CreateClusterGroup(hCluster, lpszGroupName?.getPointer(this)) }

fun OpenClusterGroup(hCluster: Long, lpszGroupName: CPointer<*>?): Long = proc(procs, 100, "CLUSAPI.dll", "OpenClusterGroup").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszGroupName))

fun OpenClusterGroup(hCluster: Long, lpszGroupName: CValuesRef<*>?): Long = memScoped { OpenClusterGroup(hCluster, lpszGroupName?.getPointer(this)) }

fun OpenClusterGroupEx(hCluster: Long, lpszGroupName: CPointer<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CPointer<*>?): Long = proc(procs, 101, "CLUSAPI.dll", "OpenClusterGroupEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(hCluster, address(lpszGroupName), dwDesiredAccess.toInt(), address(lpdwGrantedAccess))

fun OpenClusterGroupEx(hCluster: Long, lpszGroupName: CValuesRef<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CValuesRef<*>?): Long = memScoped { OpenClusterGroupEx(hCluster, lpszGroupName?.getPointer(this), dwDesiredAccess, lpdwGrantedAccess?.getPointer(this)) }

fun PauseClusterNodeEx(hNode: Long, bDrainNode: Int, dwPauseFlags: UInt, hNodeDrainTarget: Long): UInt = proc(procs, 102, "CLUSAPI.dll", "PauseClusterNodeEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(hNode, bDrainNode, dwPauseFlags.toInt(), hNodeDrainTarget).toUInt()

fun PauseClusterNodeEx2(hNode: Long, bDrainNode: Int, dwPauseFlags: UInt, hNodeDrainTarget: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 103, "CLUSAPI.dll", "PauseClusterNodeEx2").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(hNode, bDrainNode, dwPauseFlags.toInt(), hNodeDrainTarget, address(lpszReason)).toUInt()

fun PauseClusterNodeEx2(hNode: Long, bDrainNode: Int, dwPauseFlags: UInt, hNodeDrainTarget: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { PauseClusterNodeEx2(hNode, bDrainNode, dwPauseFlags, hNodeDrainTarget, lpszReason?.getPointer(this)) }

fun ResumeClusterNodeEx(hNode: Long, eResumeFailbackType: Int, dwResumeFlagsReserved: UInt): UInt = proc(procs, 104, "CLUSAPI.dll", "ResumeClusterNodeEx").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(hNode, eResumeFailbackType, dwResumeFlagsReserved.toInt()).toUInt()

fun ResumeClusterNodeEx2(hNode: Long, eResumeFailbackType: Int, dwResumeFlagsReserved: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 105, "CLUSAPI.dll", "ResumeClusterNodeEx2").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(hNode, eResumeFailbackType, dwResumeFlagsReserved.toInt(), address(lpszReason)).toUInt()

fun ResumeClusterNodeEx2(hNode: Long, eResumeFailbackType: Int, dwResumeFlagsReserved: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { ResumeClusterNodeEx2(hNode, eResumeFailbackType, dwResumeFlagsReserved, lpszReason?.getPointer(this)) }

fun CreateClusterGroupEx(hCluster: Long, lpszGroupName: CPointer<*>?, pGroupInfo: CPointer<*>?): Long = proc(procs, 106, "CLUSAPI.dll", "CreateClusterGroupEx").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(hCluster, address(lpszGroupName), address(pGroupInfo))

fun CreateClusterGroupEx(hCluster: Long, lpszGroupName: CValuesRef<*>?, pGroupInfo: CValuesRef<*>?): Long = memScoped { CreateClusterGroupEx(hCluster, lpszGroupName?.getPointer(this), pGroupInfo?.getPointer(this)) }

fun ClusterGroupOpenEnumEx(hCluster: Long, lpszProperties: CPointer<*>?, cbProperties: UInt, lpszRoProperties: CPointer<*>?, cbRoProperties: UInt, dwFlags: UInt): Long = proc(procs, 107, "CLUSAPI.dll", "ClusterGroupOpenEnumEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Long>>()!!(hCluster, address(lpszProperties), cbProperties.toInt(), address(lpszRoProperties), cbRoProperties.toInt(), dwFlags.toInt())

fun ClusterGroupOpenEnumEx(hCluster: Long, lpszProperties: CValuesRef<*>?, cbProperties: UInt, lpszRoProperties: CValuesRef<*>?, cbRoProperties: UInt, dwFlags: UInt): Long = memScoped { ClusterGroupOpenEnumEx(hCluster, lpszProperties?.getPointer(this), cbProperties, lpszRoProperties?.getPointer(this), cbRoProperties, dwFlags) }

fun ClusterGroupGetEnumCountEx(hGroupEnumEx: Long): UInt = proc(procs, 108, "CLUSAPI.dll", "ClusterGroupGetEnumCountEx").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupEnumEx).toUInt()

fun ClusterGroupEnumEx(hGroupEnumEx: Long, dwIndex: UInt, pItem: CPointer<*>?, cbItem: CPointer<*>?): UInt = proc(procs, 109, "CLUSAPI.dll", "ClusterGroupEnumEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hGroupEnumEx, dwIndex.toInt(), address(pItem), address(cbItem)).toUInt()

fun ClusterGroupEnumEx(hGroupEnumEx: Long, dwIndex: UInt, pItem: CValuesRef<*>?, cbItem: CValuesRef<*>?): UInt = memScoped { ClusterGroupEnumEx(hGroupEnumEx, dwIndex, pItem?.getPointer(this), cbItem?.getPointer(this)) }

fun ClusterGroupCloseEnumEx(hGroupEnumEx: Long): UInt = proc(procs, 110, "CLUSAPI.dll", "ClusterGroupCloseEnumEx").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupEnumEx).toUInt()

fun ClusterResourceOpenEnumEx(hCluster: Long, lpszProperties: CPointer<*>?, cbProperties: UInt, lpszRoProperties: CPointer<*>?, cbRoProperties: UInt, dwFlags: UInt): Long = proc(procs, 111, "CLUSAPI.dll", "ClusterResourceOpenEnumEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Long>>()!!(hCluster, address(lpszProperties), cbProperties.toInt(), address(lpszRoProperties), cbRoProperties.toInt(), dwFlags.toInt())

fun ClusterResourceOpenEnumEx(hCluster: Long, lpszProperties: CValuesRef<*>?, cbProperties: UInt, lpszRoProperties: CValuesRef<*>?, cbRoProperties: UInt, dwFlags: UInt): Long = memScoped { ClusterResourceOpenEnumEx(hCluster, lpszProperties?.getPointer(this), cbProperties, lpszRoProperties?.getPointer(this), cbRoProperties, dwFlags) }

fun ClusterResourceGetEnumCountEx(hResourceEnumEx: Long): UInt = proc(procs, 112, "CLUSAPI.dll", "ClusterResourceGetEnumCountEx").toCPointer<CFunction<(Long) -> Int>>()!!(hResourceEnumEx).toUInt()

fun ClusterResourceEnumEx(hResourceEnumEx: Long, dwIndex: UInt, pItem: CPointer<*>?, cbItem: CPointer<*>?): UInt = proc(procs, 113, "CLUSAPI.dll", "ClusterResourceEnumEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hResourceEnumEx, dwIndex.toInt(), address(pItem), address(cbItem)).toUInt()

fun ClusterResourceEnumEx(hResourceEnumEx: Long, dwIndex: UInt, pItem: CValuesRef<*>?, cbItem: CValuesRef<*>?): UInt = memScoped { ClusterResourceEnumEx(hResourceEnumEx, dwIndex, pItem?.getPointer(this), cbItem?.getPointer(this)) }

fun ClusterResourceCloseEnumEx(hResourceEnumEx: Long): UInt = proc(procs, 114, "CLUSAPI.dll", "ClusterResourceCloseEnumEx").toCPointer<CFunction<(Long) -> Int>>()!!(hResourceEnumEx).toUInt()

fun OnlineClusterGroupEx(hGroup: Long, hDestinationNode: Long, dwOnlineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt): UInt = proc(procs, 115, "CLUSAPI.dll", "OnlineClusterGroupEx").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(hGroup, hDestinationNode, dwOnlineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt()).toUInt()

fun OnlineClusterGroupEx(hGroup: Long, hDestinationNode: Long, dwOnlineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt): UInt = memScoped { OnlineClusterGroupEx(hGroup, hDestinationNode, dwOnlineFlags, lpInBuffer?.getPointer(this), cbInBufferSize) }

fun OfflineClusterGroupEx(hGroup: Long, dwOfflineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt): UInt = proc(procs, 116, "CLUSAPI.dll", "OfflineClusterGroupEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hGroup, dwOfflineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt()).toUInt()

fun OfflineClusterGroupEx(hGroup: Long, dwOfflineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt): UInt = memScoped { OfflineClusterGroupEx(hGroup, dwOfflineFlags, lpInBuffer?.getPointer(this), cbInBufferSize) }

fun OnlineClusterGroupEx2(hGroup: Long, hDestinationNode: Long, dwOnlineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 117, "CLUSAPI.dll", "OnlineClusterGroupEx2").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(hGroup, hDestinationNode, dwOnlineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpszReason)).toUInt()

fun OnlineClusterGroupEx2(hGroup: Long, hDestinationNode: Long, dwOnlineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { OnlineClusterGroupEx2(hGroup, hDestinationNode, dwOnlineFlags, lpInBuffer?.getPointer(this), cbInBufferSize, lpszReason?.getPointer(this)) }

fun OfflineClusterGroupEx2(hGroup: Long, dwOfflineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 118, "CLUSAPI.dll", "OfflineClusterGroupEx2").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hGroup, dwOfflineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpszReason)).toUInt()

fun OfflineClusterGroupEx2(hGroup: Long, dwOfflineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { OfflineClusterGroupEx2(hGroup, dwOfflineFlags, lpInBuffer?.getPointer(this), cbInBufferSize, lpszReason?.getPointer(this)) }

fun OnlineClusterResourceEx(hResource: Long, dwOnlineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt): UInt = proc(procs, 119, "CLUSAPI.dll", "OnlineClusterResourceEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hResource, dwOnlineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt()).toUInt()

fun OnlineClusterResourceEx(hResource: Long, dwOnlineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt): UInt = memScoped { OnlineClusterResourceEx(hResource, dwOnlineFlags, lpInBuffer?.getPointer(this), cbInBufferSize) }

fun OnlineClusterResourceEx2(hResource: Long, dwOnlineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 120, "CLUSAPI.dll", "OnlineClusterResourceEx2").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hResource, dwOnlineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpszReason)).toUInt()

fun OnlineClusterResourceEx2(hResource: Long, dwOnlineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { OnlineClusterResourceEx2(hResource, dwOnlineFlags, lpInBuffer?.getPointer(this), cbInBufferSize, lpszReason?.getPointer(this)) }

fun OfflineClusterResourceEx(hResource: Long, dwOfflineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt): UInt = proc(procs, 121, "CLUSAPI.dll", "OfflineClusterResourceEx").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hResource, dwOfflineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt()).toUInt()

fun OfflineClusterResourceEx(hResource: Long, dwOfflineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt): UInt = memScoped { OfflineClusterResourceEx(hResource, dwOfflineFlags, lpInBuffer?.getPointer(this), cbInBufferSize) }

fun OfflineClusterResourceEx2(hResource: Long, dwOfflineFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 122, "CLUSAPI.dll", "OfflineClusterResourceEx2").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hResource, dwOfflineFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpszReason)).toUInt()

fun OfflineClusterResourceEx2(hResource: Long, dwOfflineFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { OfflineClusterResourceEx2(hResource, dwOfflineFlags, lpInBuffer?.getPointer(this), cbInBufferSize, lpszReason?.getPointer(this)) }

fun MoveClusterGroupEx(hGroup: Long, hDestinationNode: Long, dwMoveFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt): UInt = proc(procs, 123, "CLUSAPI.dll", "MoveClusterGroupEx").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(hGroup, hDestinationNode, dwMoveFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt()).toUInt()

fun MoveClusterGroupEx(hGroup: Long, hDestinationNode: Long, dwMoveFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt): UInt = memScoped { MoveClusterGroupEx(hGroup, hDestinationNode, dwMoveFlags, lpInBuffer?.getPointer(this), cbInBufferSize) }

fun MoveClusterGroupEx2(hGroup: Long, hDestinationNode: Long, dwMoveFlags: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 124, "CLUSAPI.dll", "MoveClusterGroupEx2").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(hGroup, hDestinationNode, dwMoveFlags.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpszReason)).toUInt()

fun MoveClusterGroupEx2(hGroup: Long, hDestinationNode: Long, dwMoveFlags: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { MoveClusterGroupEx2(hGroup, hDestinationNode, dwMoveFlags, lpInBuffer?.getPointer(this), cbInBufferSize, lpszReason?.getPointer(this)) }

fun CancelClusterGroupOperation(hGroup: Long, dwCancelFlags_RESERVED: UInt): UInt = proc(procs, 125, "CLUSAPI.dll", "CancelClusterGroupOperation").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hGroup, dwCancelFlags_RESERVED.toInt()).toUInt()

fun RestartClusterResource(hResource: Long, dwFlags: UInt): UInt = proc(procs, 126, "CLUSAPI.dll", "RestartClusterResource").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hResource, dwFlags.toInt()).toUInt()

fun RestartClusterResourceEx(hResource: Long, dwFlags: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 127, "CLUSAPI.dll", "RestartClusterResourceEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hResource, dwFlags.toInt(), address(lpszReason)).toUInt()

fun RestartClusterResourceEx(hResource: Long, dwFlags: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { RestartClusterResourceEx(hResource, dwFlags, lpszReason?.getPointer(this)) }

fun CloseClusterGroup(hGroup: Long): Int = proc(procs, 128, "CLUSAPI.dll", "CloseClusterGroup").toCPointer<CFunction<(Long) -> Int>>()!!(hGroup)

fun GetClusterFromGroup(hGroup: Long): Long = proc(procs, 129, "CLUSAPI.dll", "GetClusterFromGroup").toCPointer<CFunction<(Long) -> Long>>()!!(hGroup)

fun GetClusterGroupState(hGroup: Long, lpszNodeName: CPointer<*>?, lpcchNodeName: CPointer<*>?): Int = proc(procs, 130, "CLUSAPI.dll", "GetClusterGroupState").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroup, address(lpszNodeName), address(lpcchNodeName))

fun GetClusterGroupState(hGroup: Long, lpszNodeName: CValuesRef<*>?, lpcchNodeName: CValuesRef<*>?): Int = memScoped { GetClusterGroupState(hGroup, lpszNodeName?.getPointer(this), lpcchNodeName?.getPointer(this)) }

fun SetClusterGroupName(hGroup: Long, lpszGroupName: CPointer<*>?): UInt = proc(procs, 131, "CLUSAPI.dll", "SetClusterGroupName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, address(lpszGroupName)).toUInt()

fun SetClusterGroupName(hGroup: Long, lpszGroupName: CValuesRef<*>?): UInt = memScoped { SetClusterGroupName(hGroup, lpszGroupName?.getPointer(this)) }

fun SetClusterGroupNodeList(hGroup: Long, NodeCount: UInt, NodeList: CPointer<*>?): UInt = proc(procs, 132, "CLUSAPI.dll", "SetClusterGroupNodeList").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hGroup, NodeCount.toInt(), address(NodeList)).toUInt()

fun SetClusterGroupNodeList(hGroup: Long, NodeCount: UInt, NodeList: CValuesRef<*>?): UInt = memScoped { SetClusterGroupNodeList(hGroup, NodeCount, NodeList?.getPointer(this)) }

fun SetClusterGroupNameEx(hGroup: Long, lpszGroupName: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 133, "CLUSAPI.dll", "SetClusterGroupNameEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hGroup, address(lpszGroupName), address(lpszReason)).toUInt()

fun SetClusterGroupNameEx(hGroup: Long, lpszGroupName: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterGroupNameEx(hGroup, lpszGroupName?.getPointer(this), lpszReason?.getPointer(this)) }

fun SetClusterGroupNodeListEx(hGroup: Long, NodeCount: UInt, NodeList: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 134, "CLUSAPI.dll", "SetClusterGroupNodeListEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hGroup, NodeCount.toInt(), address(NodeList), address(lpszReason)).toUInt()

fun SetClusterGroupNodeListEx(hGroup: Long, NodeCount: UInt, NodeList: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterGroupNodeListEx(hGroup, NodeCount, NodeList?.getPointer(this), lpszReason?.getPointer(this)) }

fun OnlineClusterGroup(hGroup: Long, hDestinationNode: Long): UInt = proc(procs, 135, "CLUSAPI.dll", "OnlineClusterGroup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, hDestinationNode).toUInt()

fun MoveClusterGroup(hGroup: Long, hDestinationNode: Long): UInt = proc(procs, 136, "CLUSAPI.dll", "MoveClusterGroup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, hDestinationNode).toUInt()

fun OfflineClusterGroup(hGroup: Long): UInt = proc(procs, 137, "CLUSAPI.dll", "OfflineClusterGroup").toCPointer<CFunction<(Long) -> Int>>()!!(hGroup).toUInt()

fun DeleteClusterGroup(hGroup: Long): UInt = proc(procs, 138, "CLUSAPI.dll", "DeleteClusterGroup").toCPointer<CFunction<(Long) -> Int>>()!!(hGroup).toUInt()

fun DestroyClusterGroup(hGroup: Long): UInt = proc(procs, 139, "CLUSAPI.dll", "DestroyClusterGroup").toCPointer<CFunction<(Long) -> Int>>()!!(hGroup).toUInt()

fun DeleteClusterGroupEx(hGroup: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 140, "CLUSAPI.dll", "DeleteClusterGroupEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, address(lpszReason)).toUInt()

fun DeleteClusterGroupEx(hGroup: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { DeleteClusterGroupEx(hGroup, lpszReason?.getPointer(this)) }

fun DestroyClusterGroupEx(hGroup: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 141, "CLUSAPI.dll", "DestroyClusterGroupEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, address(lpszReason)).toUInt()

fun DestroyClusterGroupEx(hGroup: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { DestroyClusterGroupEx(hGroup, lpszReason?.getPointer(this)) }

fun ClusterGroupOpenEnum(hGroup: Long, dwType: UInt): Long = proc(procs, 142, "CLUSAPI.dll", "ClusterGroupOpenEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hGroup, dwType.toInt())

fun ClusterGroupGetEnumCount(hGroupEnum: Long): UInt = proc(procs, 143, "CLUSAPI.dll", "ClusterGroupGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupEnum).toUInt()

fun ClusterGroupEnum(hGroupEnum: Long, dwIndex: UInt, lpdwType: CPointer<*>?, lpszResourceName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 144, "CLUSAPI.dll", "ClusterGroupEnum").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hGroupEnum, dwIndex.toInt(), address(lpdwType), address(lpszResourceName), address(lpcchName)).toUInt()

fun ClusterGroupEnum(hGroupEnum: Long, dwIndex: UInt, lpdwType: CValuesRef<*>?, lpszResourceName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterGroupEnum(hGroupEnum, dwIndex, lpdwType?.getPointer(this), lpszResourceName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterGroupCloseEnum(hGroupEnum: Long): UInt = proc(procs, 145, "CLUSAPI.dll", "ClusterGroupCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hGroupEnum).toUInt()

fun CreateClusterResource(hGroup: Long, lpszResourceName: CPointer<*>?, lpszResourceType: CPointer<*>?, dwFlags: UInt): Long = proc(procs, 146, "CLUSAPI.dll", "CreateClusterResource").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(hGroup, address(lpszResourceName), address(lpszResourceType), dwFlags.toInt())

fun CreateClusterResource(hGroup: Long, lpszResourceName: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?, dwFlags: UInt): Long = memScoped { CreateClusterResource(hGroup, lpszResourceName?.getPointer(this), lpszResourceType?.getPointer(this), dwFlags) }

fun CreateClusterResourceEx(hGroup: Long, lpszResourceName: CPointer<*>?, lpszResourceType: CPointer<*>?, dwFlags: UInt, lpszReason: CPointer<*>?): Long = proc(procs, 147, "CLUSAPI.dll", "CreateClusterResourceEx").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Long>>()!!(hGroup, address(lpszResourceName), address(lpszResourceType), dwFlags.toInt(), address(lpszReason))

fun CreateClusterResourceEx(hGroup: Long, lpszResourceName: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?, dwFlags: UInt, lpszReason: CValuesRef<*>?): Long = memScoped { CreateClusterResourceEx(hGroup, lpszResourceName?.getPointer(this), lpszResourceType?.getPointer(this), dwFlags, lpszReason?.getPointer(this)) }

fun OpenClusterResource(hCluster: Long, lpszResourceName: CPointer<*>?): Long = proc(procs, 148, "CLUSAPI.dll", "OpenClusterResource").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszResourceName))

fun OpenClusterResource(hCluster: Long, lpszResourceName: CValuesRef<*>?): Long = memScoped { OpenClusterResource(hCluster, lpszResourceName?.getPointer(this)) }

fun OpenClusterResourceEx(hCluster: Long, lpszResourceName: CPointer<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CPointer<*>?): Long = proc(procs, 149, "CLUSAPI.dll", "OpenClusterResourceEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(hCluster, address(lpszResourceName), dwDesiredAccess.toInt(), address(lpdwGrantedAccess))

fun OpenClusterResourceEx(hCluster: Long, lpszResourceName: CValuesRef<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CValuesRef<*>?): Long = memScoped { OpenClusterResourceEx(hCluster, lpszResourceName?.getPointer(this), dwDesiredAccess, lpdwGrantedAccess?.getPointer(this)) }

fun CloseClusterResource(hResource: Long): Int = proc(procs, 150, "CLUSAPI.dll", "CloseClusterResource").toCPointer<CFunction<(Long) -> Int>>()!!(hResource)

fun GetClusterFromResource(hResource: Long): Long = proc(procs, 151, "CLUSAPI.dll", "GetClusterFromResource").toCPointer<CFunction<(Long) -> Long>>()!!(hResource)

fun DeleteClusterResource(hResource: Long): UInt = proc(procs, 152, "CLUSAPI.dll", "DeleteClusterResource").toCPointer<CFunction<(Long) -> Int>>()!!(hResource).toUInt()

fun DeleteClusterResourceEx(hResource: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 153, "CLUSAPI.dll", "DeleteClusterResourceEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, address(lpszReason)).toUInt()

fun DeleteClusterResourceEx(hResource: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { DeleteClusterResourceEx(hResource, lpszReason?.getPointer(this)) }

fun GetClusterResourceState(hResource: Long, lpszNodeName: CPointer<*>?, lpcchNodeName: CPointer<*>?, lpszGroupName: CPointer<*>?, lpcchGroupName: CPointer<*>?): Int = proc(procs, 154, "CLUSAPI.dll", "GetClusterResourceState").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hResource, address(lpszNodeName), address(lpcchNodeName), address(lpszGroupName), address(lpcchGroupName))

fun GetClusterResourceState(hResource: Long, lpszNodeName: CValuesRef<*>?, lpcchNodeName: CValuesRef<*>?, lpszGroupName: CValuesRef<*>?, lpcchGroupName: CValuesRef<*>?): Int = memScoped { GetClusterResourceState(hResource, lpszNodeName?.getPointer(this), lpcchNodeName?.getPointer(this), lpszGroupName?.getPointer(this), lpcchGroupName?.getPointer(this)) }

fun SetClusterResourceName(hResource: Long, lpszResourceName: CPointer<*>?): UInt = proc(procs, 155, "CLUSAPI.dll", "SetClusterResourceName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, address(lpszResourceName)).toUInt()

fun SetClusterResourceName(hResource: Long, lpszResourceName: CValuesRef<*>?): UInt = memScoped { SetClusterResourceName(hResource, lpszResourceName?.getPointer(this)) }

fun SetClusterResourceNameEx(hResource: Long, lpszResourceName: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 156, "CLUSAPI.dll", "SetClusterResourceNameEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, address(lpszResourceName), address(lpszReason)).toUInt()

fun SetClusterResourceNameEx(hResource: Long, lpszResourceName: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterResourceNameEx(hResource, lpszResourceName?.getPointer(this), lpszReason?.getPointer(this)) }

fun FailClusterResource(hResource: Long): UInt = proc(procs, 157, "CLUSAPI.dll", "FailClusterResource").toCPointer<CFunction<(Long) -> Int>>()!!(hResource).toUInt()

fun FailClusterResourceEx(hResource: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 158, "CLUSAPI.dll", "FailClusterResourceEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, address(lpszReason)).toUInt()

fun FailClusterResourceEx(hResource: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { FailClusterResourceEx(hResource, lpszReason?.getPointer(this)) }

fun OnlineClusterResource(hResource: Long): UInt = proc(procs, 159, "CLUSAPI.dll", "OnlineClusterResource").toCPointer<CFunction<(Long) -> Int>>()!!(hResource).toUInt()

fun OfflineClusterResource(hResource: Long): UInt = proc(procs, 160, "CLUSAPI.dll", "OfflineClusterResource").toCPointer<CFunction<(Long) -> Int>>()!!(hResource).toUInt()

fun ChangeClusterResourceGroup(hResource: Long, hGroup: Long): UInt = proc(procs, 161, "CLUSAPI.dll", "ChangeClusterResourceGroup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, hGroup).toUInt()

fun ChangeClusterResourceGroupEx(hResource: Long, hGroup: Long, Flags: ULong): UInt = proc(procs, 162, "CLUSAPI.dll", "ChangeClusterResourceGroupEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, hGroup, Flags.toLong()).toUInt()

fun ChangeClusterResourceGroupEx2(hResource: Long, hGroup: Long, Flags: ULong, lpszReason: CPointer<*>?): UInt = proc(procs, 163, "CLUSAPI.dll", "ChangeClusterResourceGroupEx2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hResource, hGroup, Flags.toLong(), address(lpszReason)).toUInt()

fun ChangeClusterResourceGroupEx2(hResource: Long, hGroup: Long, Flags: ULong, lpszReason: CValuesRef<*>?): UInt = memScoped { ChangeClusterResourceGroupEx2(hResource, hGroup, Flags, lpszReason?.getPointer(this)) }

fun AddClusterResourceNode(hResource: Long, hNode: Long): UInt = proc(procs, 164, "CLUSAPI.dll", "AddClusterResourceNode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, hNode).toUInt()

fun RemoveClusterResourceNode(hResource: Long, hNode: Long): UInt = proc(procs, 165, "CLUSAPI.dll", "RemoveClusterResourceNode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, hNode).toUInt()

fun AddClusterResourceNodeEx(hResource: Long, hNode: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 166, "CLUSAPI.dll", "AddClusterResourceNodeEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, hNode, address(lpszReason)).toUInt()

fun AddClusterResourceNodeEx(hResource: Long, hNode: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { AddClusterResourceNodeEx(hResource, hNode, lpszReason?.getPointer(this)) }

fun RemoveClusterResourceNodeEx(hResource: Long, hNode: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 167, "CLUSAPI.dll", "RemoveClusterResourceNodeEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, hNode, address(lpszReason)).toUInt()

fun RemoveClusterResourceNodeEx(hResource: Long, hNode: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { RemoveClusterResourceNodeEx(hResource, hNode, lpszReason?.getPointer(this)) }

fun AddClusterResourceDependency(hResource: Long, hDependsOn: Long): UInt = proc(procs, 168, "CLUSAPI.dll", "AddClusterResourceDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, hDependsOn).toUInt()

fun RemoveClusterResourceDependency(hResource: Long, hDependsOn: Long): UInt = proc(procs, 169, "CLUSAPI.dll", "RemoveClusterResourceDependency").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, hDependsOn).toUInt()

fun AddClusterResourceDependencyEx(hResource: Long, hDependsOn: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 170, "CLUSAPI.dll", "AddClusterResourceDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, hDependsOn, address(lpszReason)).toUInt()

fun AddClusterResourceDependencyEx(hResource: Long, hDependsOn: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { AddClusterResourceDependencyEx(hResource, hDependsOn, lpszReason?.getPointer(this)) }

fun RemoveClusterResourceDependencyEx(hResource: Long, hDependsOn: Long, lpszReason: CPointer<*>?): UInt = proc(procs, 171, "CLUSAPI.dll", "RemoveClusterResourceDependencyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, hDependsOn, address(lpszReason)).toUInt()

fun RemoveClusterResourceDependencyEx(hResource: Long, hDependsOn: Long, lpszReason: CValuesRef<*>?): UInt = memScoped { RemoveClusterResourceDependencyEx(hResource, hDependsOn, lpszReason?.getPointer(this)) }

fun SetClusterResourceDependencyExpression(hResource: Long, lpszDependencyExpression: CPointer<*>?): UInt = proc(procs, 172, "CLUSAPI.dll", "SetClusterResourceDependencyExpression").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, address(lpszDependencyExpression)).toUInt()

fun SetClusterResourceDependencyExpression(hResource: Long, lpszDependencyExpression: CValuesRef<*>?): UInt = memScoped { SetClusterResourceDependencyExpression(hResource, lpszDependencyExpression?.getPointer(this)) }

fun GetClusterResourceDependencyExpression(hResource: Long, lpszDependencyExpression: CPointer<*>?, lpcchDependencyExpression: CPointer<*>?): UInt = proc(procs, 173, "CLUSAPI.dll", "GetClusterResourceDependencyExpression").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, address(lpszDependencyExpression), address(lpcchDependencyExpression)).toUInt()

fun GetClusterResourceDependencyExpression(hResource: Long, lpszDependencyExpression: CValuesRef<*>?, lpcchDependencyExpression: CValuesRef<*>?): UInt = memScoped { GetClusterResourceDependencyExpression(hResource, lpszDependencyExpression?.getPointer(this), lpcchDependencyExpression?.getPointer(this)) }

fun AddResourceToClusterSharedVolumes(hResource: Long): UInt = proc(procs, 174, "CLUSAPI.dll", "AddResourceToClusterSharedVolumes").toCPointer<CFunction<(Long) -> Int>>()!!(hResource).toUInt()

fun RemoveResourceFromClusterSharedVolumes(hResource: Long): UInt = proc(procs, 175, "CLUSAPI.dll", "RemoveResourceFromClusterSharedVolumes").toCPointer<CFunction<(Long) -> Int>>()!!(hResource).toUInt()

fun IsFileOnClusterSharedVolume(lpszPathName: CPointer<*>?, pbFileIsOnSharedVolume: CPointer<*>?): UInt = proc(procs, 176, "CLUSAPI.dll", "IsFileOnClusterSharedVolume").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszPathName), address(pbFileIsOnSharedVolume)).toUInt()

fun IsFileOnClusterSharedVolume(lpszPathName: CValuesRef<*>?, pbFileIsOnSharedVolume: CValuesRef<*>?): UInt = memScoped { IsFileOnClusterSharedVolume(lpszPathName?.getPointer(this), pbFileIsOnSharedVolume?.getPointer(this)) }

fun ClusterSharedVolumeSetSnapshotState(guidSnapshotSet: CValue<GUID>, lpszVolumeName: CPointer<*>?, state: Int): UInt = memScoped { proc(procs, 177, "CLUSAPI.dll", "ClusterSharedVolumeSetSnapshotState").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(byValue(guidSnapshotSet.getPointer(this), sizeOf<GUID>()), address(lpszVolumeName), state).toUInt() }

fun ClusterSharedVolumeSetSnapshotState(guidSnapshotSet: CValue<GUID>, lpszVolumeName: CValuesRef<*>?, state: Int): UInt = memScoped { ClusterSharedVolumeSetSnapshotState(guidSnapshotSet, lpszVolumeName?.getPointer(this), state) }

fun CanResourceBeDependent(hResource: Long, hResourceDependent: Long): Int = proc(procs, 178, "CLUSAPI.dll", "CanResourceBeDependent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hResource, hResourceDependent)

fun ClusterResourceControl(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 179, "CLUSAPI.dll", "ClusterResourceControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hResource, hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterResourceControl(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterResourceControl(hResource, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterResourceControlAsUser(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 180, "CLUSAPI.dll", "ClusterResourceControlAsUser").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hResource, hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterResourceControlAsUser(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterResourceControlAsUser(hResource, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterResourceTypeControl(hCluster: Long, lpszResourceTypeName: CPointer<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 181, "CLUSAPI.dll", "ClusterResourceTypeControl").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCluster, address(lpszResourceTypeName), hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterResourceTypeControl(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterResourceTypeControl(hCluster, lpszResourceTypeName?.getPointer(this), hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterResourceTypeControlAsUser(hCluster: Long, lpszResourceTypeName: CPointer<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 182, "CLUSAPI.dll", "ClusterResourceTypeControlAsUser").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hCluster, address(lpszResourceTypeName), hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterResourceTypeControlAsUser(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterResourceTypeControlAsUser(hCluster, lpszResourceTypeName?.getPointer(this), hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterGroupControl(hGroup: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 183, "CLUSAPI.dll", "ClusterGroupControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hGroup, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterGroupControl(hGroup: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterGroupControl(hGroup, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterResourceControlEx(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 184, "CLUSAPI.dll", "ClusterResourceControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hResource, hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterResourceControlEx(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterResourceControlEx(hResource, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterResourceControlAsUserEx(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, cbInBufferSize: UInt, lpOutBuffer: CPointer<*>?, cbOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 185, "CLUSAPI.dll", "ClusterResourceControlAsUserEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hResource, hHostNode, dwControlCode.toInt(), address(lpInBuffer), cbInBufferSize.toInt(), address(lpOutBuffer), cbOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterResourceControlAsUserEx(hResource: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, cbInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, cbOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterResourceControlAsUserEx(hResource, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), cbInBufferSize, lpOutBuffer?.getPointer(this), cbOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterResourceTypeControlEx(hCluster: Long, lpszResourceTypeName: CPointer<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 186, "CLUSAPI.dll", "ClusterResourceTypeControlEx").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hCluster, address(lpszResourceTypeName), hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterResourceTypeControlEx(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterResourceTypeControlEx(hCluster, lpszResourceTypeName?.getPointer(this), hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterResourceTypeControlAsUserEx(hCluster: Long, lpszResourceTypeName: CPointer<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 187, "CLUSAPI.dll", "ClusterResourceTypeControlAsUserEx").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hCluster, address(lpszResourceTypeName), hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterResourceTypeControlAsUserEx(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterResourceTypeControlAsUserEx(hCluster, lpszResourceTypeName?.getPointer(this), hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterGroupControlEx(hGroup: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 188, "CLUSAPI.dll", "ClusterGroupControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hGroup, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterGroupControlEx(hGroup: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterGroupControlEx(hGroup, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterNodeControl(hNode: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 189, "CLUSAPI.dll", "ClusterNodeControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hNode, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterNodeControl(hNode: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterNodeControl(hNode, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterNodeControlEx(hNode: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 190, "CLUSAPI.dll", "ClusterNodeControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hNode, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterNodeControlEx(hNode: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterNodeControlEx(hNode, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun GetClusterResourceNetworkName(hResource: Long, lpBuffer: CPointer<*>?, nSize: CPointer<*>?): Int = proc(procs, 191, "CLUSAPI.dll", "GetClusterResourceNetworkName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, address(lpBuffer), address(nSize))

fun GetClusterResourceNetworkName(hResource: Long, lpBuffer: CValuesRef<*>?, nSize: CValuesRef<*>?): Int = memScoped { GetClusterResourceNetworkName(hResource, lpBuffer?.getPointer(this), nSize?.getPointer(this)) }

fun ClusterResourceOpenEnum(hResource: Long, dwType: UInt): Long = proc(procs, 192, "CLUSAPI.dll", "ClusterResourceOpenEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hResource, dwType.toInt())

fun ClusterResourceGetEnumCount(hResEnum: Long): UInt = proc(procs, 193, "CLUSAPI.dll", "ClusterResourceGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hResEnum).toUInt()

fun ClusterResourceEnum(hResEnum: Long, dwIndex: UInt, lpdwType: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 194, "CLUSAPI.dll", "ClusterResourceEnum").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hResEnum, dwIndex.toInt(), address(lpdwType), address(lpszName), address(lpcchName)).toUInt()

fun ClusterResourceEnum(hResEnum: Long, dwIndex: UInt, lpdwType: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterResourceEnum(hResEnum, dwIndex, lpdwType?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterResourceCloseEnum(hResEnum: Long): UInt = proc(procs, 195, "CLUSAPI.dll", "ClusterResourceCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hResEnum).toUInt()

fun CreateClusterResourceType(hCluster: Long, lpszResourceTypeName: CPointer<*>?, lpszDisplayName: CPointer<*>?, lpszResourceTypeDll: CPointer<*>?, dwLooksAlivePollInterval: UInt, dwIsAlivePollInterval: UInt): UInt = proc(procs, 196, "CLUSAPI.dll", "CreateClusterResourceType").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(hCluster, address(lpszResourceTypeName), address(lpszDisplayName), address(lpszResourceTypeDll), dwLooksAlivePollInterval.toInt(), dwIsAlivePollInterval.toInt()).toUInt()

fun CreateClusterResourceType(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, lpszDisplayName: CValuesRef<*>?, lpszResourceTypeDll: CValuesRef<*>?, dwLooksAlivePollInterval: UInt, dwIsAlivePollInterval: UInt): UInt = memScoped { CreateClusterResourceType(hCluster, lpszResourceTypeName?.getPointer(this), lpszDisplayName?.getPointer(this), lpszResourceTypeDll?.getPointer(this), dwLooksAlivePollInterval, dwIsAlivePollInterval) }

fun DeleteClusterResourceType(hCluster: Long, lpszResourceTypeName: CPointer<*>?): UInt = proc(procs, 197, "CLUSAPI.dll", "DeleteClusterResourceType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(lpszResourceTypeName)).toUInt()

fun DeleteClusterResourceType(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?): UInt = memScoped { DeleteClusterResourceType(hCluster, lpszResourceTypeName?.getPointer(this)) }

fun CreateClusterResourceTypeEx(hCluster: Long, lpszResourceTypeName: CPointer<*>?, lpszDisplayName: CPointer<*>?, lpszResourceTypeDll: CPointer<*>?, dwLooksAlivePollInterval: UInt, dwIsAlivePollInterval: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 198, "CLUSAPI.dll", "CreateClusterResourceTypeEx").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(hCluster, address(lpszResourceTypeName), address(lpszDisplayName), address(lpszResourceTypeDll), dwLooksAlivePollInterval.toInt(), dwIsAlivePollInterval.toInt(), address(lpszReason)).toUInt()

fun CreateClusterResourceTypeEx(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, lpszDisplayName: CValuesRef<*>?, lpszResourceTypeDll: CValuesRef<*>?, dwLooksAlivePollInterval: UInt, dwIsAlivePollInterval: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { CreateClusterResourceTypeEx(hCluster, lpszResourceTypeName?.getPointer(this), lpszDisplayName?.getPointer(this), lpszResourceTypeDll?.getPointer(this), dwLooksAlivePollInterval, dwIsAlivePollInterval, lpszReason?.getPointer(this)) }

fun DeleteClusterResourceTypeEx(hCluster: Long, lpszTypeName: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 199, "CLUSAPI.dll", "DeleteClusterResourceTypeEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hCluster, address(lpszTypeName), address(lpszReason)).toUInt()

fun DeleteClusterResourceTypeEx(hCluster: Long, lpszTypeName: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { DeleteClusterResourceTypeEx(hCluster, lpszTypeName?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterResourceTypeOpenEnum(hCluster: Long, lpszResourceTypeName: CPointer<*>?, dwType: UInt): Long = proc(procs, 200, "CLUSAPI.dll", "ClusterResourceTypeOpenEnum").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(hCluster, address(lpszResourceTypeName), dwType.toInt())

fun ClusterResourceTypeOpenEnum(hCluster: Long, lpszResourceTypeName: CValuesRef<*>?, dwType: UInt): Long = memScoped { ClusterResourceTypeOpenEnum(hCluster, lpszResourceTypeName?.getPointer(this), dwType) }

fun ClusterResourceTypeGetEnumCount(hResTypeEnum: Long): UInt = proc(procs, 201, "CLUSAPI.dll", "ClusterResourceTypeGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hResTypeEnum).toUInt()

fun ClusterResourceTypeEnum(hResTypeEnum: Long, dwIndex: UInt, lpdwType: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 202, "CLUSAPI.dll", "ClusterResourceTypeEnum").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hResTypeEnum, dwIndex.toInt(), address(lpdwType), address(lpszName), address(lpcchName)).toUInt()

fun ClusterResourceTypeEnum(hResTypeEnum: Long, dwIndex: UInt, lpdwType: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterResourceTypeEnum(hResTypeEnum, dwIndex, lpdwType?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterResourceTypeCloseEnum(hResTypeEnum: Long): UInt = proc(procs, 203, "CLUSAPI.dll", "ClusterResourceTypeCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hResTypeEnum).toUInt()

fun OpenClusterNetwork(hCluster: Long, lpszNetworkName: CPointer<*>?): Long = proc(procs, 204, "CLUSAPI.dll", "OpenClusterNetwork").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszNetworkName))

fun OpenClusterNetwork(hCluster: Long, lpszNetworkName: CValuesRef<*>?): Long = memScoped { OpenClusterNetwork(hCluster, lpszNetworkName?.getPointer(this)) }

fun OpenClusterNetworkEx(hCluster: Long, lpszNetworkName: CPointer<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CPointer<*>?): Long = proc(procs, 205, "CLUSAPI.dll", "OpenClusterNetworkEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(hCluster, address(lpszNetworkName), dwDesiredAccess.toInt(), address(lpdwGrantedAccess))

fun OpenClusterNetworkEx(hCluster: Long, lpszNetworkName: CValuesRef<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CValuesRef<*>?): Long = memScoped { OpenClusterNetworkEx(hCluster, lpszNetworkName?.getPointer(this), dwDesiredAccess, lpdwGrantedAccess?.getPointer(this)) }

fun CloseClusterNetwork(hNetwork: Long): Int = proc(procs, 206, "CLUSAPI.dll", "CloseClusterNetwork").toCPointer<CFunction<(Long) -> Int>>()!!(hNetwork)

fun GetClusterFromNetwork(hNetwork: Long): Long = proc(procs, 207, "CLUSAPI.dll", "GetClusterFromNetwork").toCPointer<CFunction<(Long) -> Long>>()!!(hNetwork)

fun ClusterNetworkOpenEnum(hNetwork: Long, dwType: UInt): Long = proc(procs, 208, "CLUSAPI.dll", "ClusterNetworkOpenEnum").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hNetwork, dwType.toInt())

fun ClusterNetworkGetEnumCount(hNetworkEnum: Long): UInt = proc(procs, 209, "CLUSAPI.dll", "ClusterNetworkGetEnumCount").toCPointer<CFunction<(Long) -> Int>>()!!(hNetworkEnum).toUInt()

fun ClusterNetworkEnum(hNetworkEnum: Long, dwIndex: UInt, lpdwType: CPointer<*>?, lpszName: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 210, "CLUSAPI.dll", "ClusterNetworkEnum").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hNetworkEnum, dwIndex.toInt(), address(lpdwType), address(lpszName), address(lpcchName)).toUInt()

fun ClusterNetworkEnum(hNetworkEnum: Long, dwIndex: UInt, lpdwType: CValuesRef<*>?, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { ClusterNetworkEnum(hNetworkEnum, dwIndex, lpdwType?.getPointer(this), lpszName?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterNetworkCloseEnum(hNetworkEnum: Long): UInt = proc(procs, 211, "CLUSAPI.dll", "ClusterNetworkCloseEnum").toCPointer<CFunction<(Long) -> Int>>()!!(hNetworkEnum).toUInt()

fun GetClusterNetworkState(hNetwork: Long): Int = proc(procs, 212, "CLUSAPI.dll", "GetClusterNetworkState").toCPointer<CFunction<(Long) -> Int>>()!!(hNetwork)

fun SetClusterNetworkName(hNetwork: Long, lpszName: CPointer<*>?): UInt = proc(procs, 213, "CLUSAPI.dll", "SetClusterNetworkName").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hNetwork, address(lpszName)).toUInt()

fun SetClusterNetworkName(hNetwork: Long, lpszName: CValuesRef<*>?): UInt = memScoped { SetClusterNetworkName(hNetwork, lpszName?.getPointer(this)) }

fun SetClusterNetworkNameEx(hNetwork: Long, lpszName: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 214, "CLUSAPI.dll", "SetClusterNetworkNameEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hNetwork, address(lpszName), address(lpszReason)).toUInt()

fun SetClusterNetworkNameEx(hNetwork: Long, lpszName: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { SetClusterNetworkNameEx(hNetwork, lpszName?.getPointer(this), lpszReason?.getPointer(this)) }

fun GetClusterNetworkId(hNetwork: Long, lpszNetworkId: CPointer<*>?, lpcchName: CPointer<*>?): UInt = proc(procs, 215, "CLUSAPI.dll", "GetClusterNetworkId").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hNetwork, address(lpszNetworkId), address(lpcchName)).toUInt()

fun GetClusterNetworkId(hNetwork: Long, lpszNetworkId: CValuesRef<*>?, lpcchName: CValuesRef<*>?): UInt = memScoped { GetClusterNetworkId(hNetwork, lpszNetworkId?.getPointer(this), lpcchName?.getPointer(this)) }

fun ClusterNetworkControl(hNetwork: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 216, "CLUSAPI.dll", "ClusterNetworkControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hNetwork, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterNetworkControl(hNetwork: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterNetworkControl(hNetwork, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterNetworkControlEx(hNetwork: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 217, "CLUSAPI.dll", "ClusterNetworkControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hNetwork, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterNetworkControlEx(hNetwork: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterNetworkControlEx(hNetwork, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun OpenClusterNetInterface(hCluster: Long, lpszInterfaceName: CPointer<*>?): Long = proc(procs, 218, "CLUSAPI.dll", "OpenClusterNetInterface").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hCluster, address(lpszInterfaceName))

fun OpenClusterNetInterface(hCluster: Long, lpszInterfaceName: CValuesRef<*>?): Long = memScoped { OpenClusterNetInterface(hCluster, lpszInterfaceName?.getPointer(this)) }

fun OpenClusterNetInterfaceEx(hCluster: Long, lpszInterfaceName: CPointer<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CPointer<*>?): Long = proc(procs, 219, "CLUSAPI.dll", "OpenClusterNetInterfaceEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(hCluster, address(lpszInterfaceName), dwDesiredAccess.toInt(), address(lpdwGrantedAccess))

fun OpenClusterNetInterfaceEx(hCluster: Long, lpszInterfaceName: CValuesRef<*>?, dwDesiredAccess: UInt, lpdwGrantedAccess: CValuesRef<*>?): Long = memScoped { OpenClusterNetInterfaceEx(hCluster, lpszInterfaceName?.getPointer(this), dwDesiredAccess, lpdwGrantedAccess?.getPointer(this)) }

fun GetClusterNetInterface(hCluster: Long, lpszNodeName: CPointer<*>?, lpszNetworkName: CPointer<*>?, lpszInterfaceName: CPointer<*>?, lpcchInterfaceName: CPointer<*>?): UInt = proc(procs, 220, "CLUSAPI.dll", "GetClusterNetInterface").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hCluster, address(lpszNodeName), address(lpszNetworkName), address(lpszInterfaceName), address(lpcchInterfaceName)).toUInt()

fun GetClusterNetInterface(hCluster: Long, lpszNodeName: CValuesRef<*>?, lpszNetworkName: CValuesRef<*>?, lpszInterfaceName: CValuesRef<*>?, lpcchInterfaceName: CValuesRef<*>?): UInt = memScoped { GetClusterNetInterface(hCluster, lpszNodeName?.getPointer(this), lpszNetworkName?.getPointer(this), lpszInterfaceName?.getPointer(this), lpcchInterfaceName?.getPointer(this)) }

fun CloseClusterNetInterface(hNetInterface: Long): Int = proc(procs, 221, "CLUSAPI.dll", "CloseClusterNetInterface").toCPointer<CFunction<(Long) -> Int>>()!!(hNetInterface)

fun GetClusterFromNetInterface(hNetInterface: Long): Long = proc(procs, 222, "CLUSAPI.dll", "GetClusterFromNetInterface").toCPointer<CFunction<(Long) -> Long>>()!!(hNetInterface)

fun GetClusterNetInterfaceState(hNetInterface: Long): Int = proc(procs, 223, "CLUSAPI.dll", "GetClusterNetInterfaceState").toCPointer<CFunction<(Long) -> Int>>()!!(hNetInterface)

fun ClusterNetInterfaceControl(hNetInterface: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?): UInt = proc(procs, 224, "CLUSAPI.dll", "ClusterNetInterfaceControl").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(hNetInterface, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned)).toUInt()

fun ClusterNetInterfaceControl(hNetInterface: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?): UInt = memScoped { ClusterNetInterfaceControl(hNetInterface, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this)) }

fun ClusterNetInterfaceControlEx(hNetInterface: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CPointer<*>?, nInBufferSize: UInt, lpOutBuffer: CPointer<*>?, nOutBufferSize: UInt, lpBytesReturned: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 225, "CLUSAPI.dll", "ClusterNetInterfaceControlEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(hNetInterface, hHostNode, dwControlCode.toInt(), address(lpInBuffer), nInBufferSize.toInt(), address(lpOutBuffer), nOutBufferSize.toInt(), address(lpBytesReturned), address(lpszReason)).toUInt()

fun ClusterNetInterfaceControlEx(hNetInterface: Long, hHostNode: Long, dwControlCode: UInt, lpInBuffer: CValuesRef<*>?, nInBufferSize: UInt, lpOutBuffer: CValuesRef<*>?, nOutBufferSize: UInt, lpBytesReturned: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterNetInterfaceControlEx(hNetInterface, hHostNode, dwControlCode, lpInBuffer?.getPointer(this), nInBufferSize, lpOutBuffer?.getPointer(this), nOutBufferSize, lpBytesReturned?.getPointer(this), lpszReason?.getPointer(this)) }

fun GetClusterKey(hCluster: Long, samDesired: UInt): COpaquePointer? = proc(procs, 226, "CLUSAPI.dll", "GetClusterKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hCluster, samDesired.toInt()).toCPointer<COpaque>()

fun GetClusterGroupKey(hGroup: Long, samDesired: UInt): COpaquePointer? = proc(procs, 227, "CLUSAPI.dll", "GetClusterGroupKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hGroup, samDesired.toInt()).toCPointer<COpaque>()

fun GetClusterResourceKey(hResource: Long, samDesired: UInt): COpaquePointer? = proc(procs, 228, "CLUSAPI.dll", "GetClusterResourceKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hResource, samDesired.toInt()).toCPointer<COpaque>()

fun GetClusterNodeKey(hNode: Long, samDesired: UInt): COpaquePointer? = proc(procs, 229, "CLUSAPI.dll", "GetClusterNodeKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hNode, samDesired.toInt()).toCPointer<COpaque>()

fun GetClusterNetworkKey(hNetwork: Long, samDesired: UInt): COpaquePointer? = proc(procs, 230, "CLUSAPI.dll", "GetClusterNetworkKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hNetwork, samDesired.toInt()).toCPointer<COpaque>()

fun GetClusterNetInterfaceKey(hNetInterface: Long, samDesired: UInt): COpaquePointer? = proc(procs, 231, "CLUSAPI.dll", "GetClusterNetInterfaceKey").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hNetInterface, samDesired.toInt()).toCPointer<COpaque>()

fun ClusterRegCreateKey(hKey: CPointer<*>?, lpszSubKey: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?): Int = proc(procs, 232, "CLUSAPI.dll", "ClusterRegCreateKey").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpszSubKey), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition))

fun ClusterRegCreateKey(hKey: CValuesRef<*>?, lpszSubKey: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?): Int = memScoped { ClusterRegCreateKey(hKey?.getPointer(this), lpszSubKey?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this)) }

fun ClusterRegCreateKeyEx(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CPointer<*>?, phkResult: CPointer<*>?, lpdwDisposition: CPointer<*>?, lpszReason: CPointer<*>?): Int = proc(procs, 233, "CLUSAPI.dll", "ClusterRegCreateKeyEx").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), dwOptions.toInt(), samDesired.toInt(), address(lpSecurityAttributes), address(phkResult), address(lpdwDisposition), address(lpszReason))

fun ClusterRegCreateKeyEx(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, dwOptions: UInt, samDesired: UInt, lpSecurityAttributes: CValuesRef<*>?, phkResult: CValuesRef<*>?, lpdwDisposition: CValuesRef<*>?, lpszReason: CValuesRef<*>?): Int = memScoped { ClusterRegCreateKeyEx(hKey?.getPointer(this), lpSubKey?.getPointer(this), dwOptions, samDesired, lpSecurityAttributes?.getPointer(this), phkResult?.getPointer(this), lpdwDisposition?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterRegOpenKey(hKey: CPointer<*>?, lpszSubKey: CPointer<*>?, samDesired: UInt, phkResult: CPointer<*>?): Int = proc(procs, 234, "CLUSAPI.dll", "ClusterRegOpenKey").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hKey), address(lpszSubKey), samDesired.toInt(), address(phkResult))

fun ClusterRegOpenKey(hKey: CValuesRef<*>?, lpszSubKey: CValuesRef<*>?, samDesired: UInt, phkResult: CValuesRef<*>?): Int = memScoped { ClusterRegOpenKey(hKey?.getPointer(this), lpszSubKey?.getPointer(this), samDesired, phkResult?.getPointer(this)) }

fun ClusterRegDeleteKey(hKey: CPointer<*>?, lpszSubKey: CPointer<*>?): Int = proc(procs, 235, "CLUSAPI.dll", "ClusterRegDeleteKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpszSubKey))

fun ClusterRegDeleteKey(hKey: CValuesRef<*>?, lpszSubKey: CValuesRef<*>?): Int = memScoped { ClusterRegDeleteKey(hKey?.getPointer(this), lpszSubKey?.getPointer(this)) }

fun ClusterRegDeleteKeyEx(hKey: CPointer<*>?, lpSubKey: CPointer<*>?, lpszReason: CPointer<*>?): Int = proc(procs, 236, "CLUSAPI.dll", "ClusterRegDeleteKeyEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpSubKey), address(lpszReason))

fun ClusterRegDeleteKeyEx(hKey: CValuesRef<*>?, lpSubKey: CValuesRef<*>?, lpszReason: CValuesRef<*>?): Int = memScoped { ClusterRegDeleteKeyEx(hKey?.getPointer(this), lpSubKey?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterRegCloseKey(hKey: CPointer<*>?): Int = proc(procs, 237, "CLUSAPI.dll", "ClusterRegCloseKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(hKey))

fun ClusterRegCloseKey(hKey: CValuesRef<*>?): Int = memScoped { ClusterRegCloseKey(hKey?.getPointer(this)) }

fun ClusterRegEnumKey(hKey: CPointer<*>?, dwIndex: UInt, lpszName: CPointer<*>?, lpcchName: CPointer<*>?, lpftLastWriteTime: CPointer<*>?): Int = proc(procs, 238, "CLUSAPI.dll", "ClusterRegEnumKey").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpszName), address(lpcchName), address(lpftLastWriteTime))

fun ClusterRegEnumKey(hKey: CValuesRef<*>?, dwIndex: UInt, lpszName: CValuesRef<*>?, lpcchName: CValuesRef<*>?, lpftLastWriteTime: CValuesRef<*>?): Int = memScoped { ClusterRegEnumKey(hKey?.getPointer(this), dwIndex, lpszName?.getPointer(this), lpcchName?.getPointer(this), lpftLastWriteTime?.getPointer(this)) }

fun ClusterRegSetValue(hKey: CPointer<*>?, lpszValueName: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 239, "CLUSAPI.dll", "ClusterRegSetValue").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hKey), address(lpszValueName), dwType.toInt(), address(lpData), cbData.toInt()).toUInt()

fun ClusterRegSetValue(hKey: CValuesRef<*>?, lpszValueName: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { ClusterRegSetValue(hKey?.getPointer(this), lpszValueName?.getPointer(this), dwType, lpData?.getPointer(this), cbData) }

fun ClusterRegDeleteValue(hKey: CPointer<*>?, lpszValueName: CPointer<*>?): UInt = proc(procs, 240, "CLUSAPI.dll", "ClusterRegDeleteValue").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(lpszValueName)).toUInt()

fun ClusterRegDeleteValue(hKey: CValuesRef<*>?, lpszValueName: CValuesRef<*>?): UInt = memScoped { ClusterRegDeleteValue(hKey?.getPointer(this), lpszValueName?.getPointer(this)) }

fun ClusterRegSetValueEx(hKey: CPointer<*>?, lpszValueName: CPointer<*>?, dwType: UInt, lpData: CPointer<*>?, cbData: UInt, lpszReason: CPointer<*>?): UInt = proc(procs, 241, "CLUSAPI.dll", "ClusterRegSetValueEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hKey), address(lpszValueName), dwType.toInt(), address(lpData), cbData.toInt(), address(lpszReason)).toUInt()

fun ClusterRegSetValueEx(hKey: CValuesRef<*>?, lpszValueName: CValuesRef<*>?, dwType: UInt, lpData: CValuesRef<*>?, cbData: UInt, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterRegSetValueEx(hKey?.getPointer(this), lpszValueName?.getPointer(this), dwType, lpData?.getPointer(this), cbData, lpszReason?.getPointer(this)) }

fun ClusterRegDeleteValueEx(hKey: CPointer<*>?, lpszValueName: CPointer<*>?, lpszReason: CPointer<*>?): UInt = proc(procs, 242, "CLUSAPI.dll", "ClusterRegDeleteValueEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hKey), address(lpszValueName), address(lpszReason)).toUInt()

fun ClusterRegDeleteValueEx(hKey: CValuesRef<*>?, lpszValueName: CValuesRef<*>?, lpszReason: CValuesRef<*>?): UInt = memScoped { ClusterRegDeleteValueEx(hKey?.getPointer(this), lpszValueName?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterRegQueryValue(hKey: CPointer<*>?, lpszValueName: CPointer<*>?, lpdwValueType: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): Int = proc(procs, 243, "CLUSAPI.dll", "ClusterRegQueryValue").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpszValueName), address(lpdwValueType), address(lpData), address(lpcbData))

fun ClusterRegQueryValue(hKey: CValuesRef<*>?, lpszValueName: CValuesRef<*>?, lpdwValueType: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): Int = memScoped { ClusterRegQueryValue(hKey?.getPointer(this), lpszValueName?.getPointer(this), lpdwValueType?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun ClusterRegEnumValue(hKey: CPointer<*>?, dwIndex: UInt, lpszValueName: CPointer<*>?, lpcchValueName: CPointer<*>?, lpdwType: CPointer<*>?, lpData: CPointer<*>?, lpcbData: CPointer<*>?): UInt = proc(procs, 244, "CLUSAPI.dll", "ClusterRegEnumValue").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), dwIndex.toInt(), address(lpszValueName), address(lpcchValueName), address(lpdwType), address(lpData), address(lpcbData)).toUInt()

fun ClusterRegEnumValue(hKey: CValuesRef<*>?, dwIndex: UInt, lpszValueName: CValuesRef<*>?, lpcchValueName: CValuesRef<*>?, lpdwType: CValuesRef<*>?, lpData: CValuesRef<*>?, lpcbData: CValuesRef<*>?): UInt = memScoped { ClusterRegEnumValue(hKey?.getPointer(this), dwIndex, lpszValueName?.getPointer(this), lpcchValueName?.getPointer(this), lpdwType?.getPointer(this), lpData?.getPointer(this), lpcbData?.getPointer(this)) }

fun ClusterRegQueryInfoKey(hKey: CPointer<*>?, lpcSubKeys: CPointer<*>?, lpcchMaxSubKeyLen: CPointer<*>?, lpcValues: CPointer<*>?, lpcchMaxValueNameLen: CPointer<*>?, lpcbMaxValueLen: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?, lpftLastWriteTime: CPointer<*>?): Int = proc(procs, 245, "CLUSAPI.dll", "ClusterRegQueryInfoKey").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hKey), address(lpcSubKeys), address(lpcchMaxSubKeyLen), address(lpcValues), address(lpcchMaxValueNameLen), address(lpcbMaxValueLen), address(lpcbSecurityDescriptor), address(lpftLastWriteTime))

fun ClusterRegQueryInfoKey(hKey: CValuesRef<*>?, lpcSubKeys: CValuesRef<*>?, lpcchMaxSubKeyLen: CValuesRef<*>?, lpcValues: CValuesRef<*>?, lpcchMaxValueNameLen: CValuesRef<*>?, lpcbMaxValueLen: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?, lpftLastWriteTime: CValuesRef<*>?): Int = memScoped { ClusterRegQueryInfoKey(hKey?.getPointer(this), lpcSubKeys?.getPointer(this), lpcchMaxSubKeyLen?.getPointer(this), lpcValues?.getPointer(this), lpcchMaxValueNameLen?.getPointer(this), lpcbMaxValueLen?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this), lpftLastWriteTime?.getPointer(this)) }

fun ClusterRegGetKeySecurity(hKey: CPointer<*>?, RequestedInformation: UInt, pSecurityDescriptor: CPointer<*>?, lpcbSecurityDescriptor: CPointer<*>?): Int = proc(procs, 246, "CLUSAPI.dll", "ClusterRegGetKeySecurity").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hKey), RequestedInformation.toInt(), address(pSecurityDescriptor), address(lpcbSecurityDescriptor))

fun ClusterRegGetKeySecurity(hKey: CValuesRef<*>?, RequestedInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, lpcbSecurityDescriptor: CValuesRef<*>?): Int = memScoped { ClusterRegGetKeySecurity(hKey?.getPointer(this), RequestedInformation, pSecurityDescriptor?.getPointer(this), lpcbSecurityDescriptor?.getPointer(this)) }

fun ClusterRegSetKeySecurity(hKey: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?): Int = proc(procs, 247, "CLUSAPI.dll", "ClusterRegSetKeySecurity").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hKey), SecurityInformation.toInt(), address(pSecurityDescriptor))

fun ClusterRegSetKeySecurity(hKey: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?): Int = memScoped { ClusterRegSetKeySecurity(hKey?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this)) }

fun ClusterRegSetKeySecurityEx(hKey: CPointer<*>?, SecurityInformation: UInt, pSecurityDescriptor: CPointer<*>?, lpszReason: CPointer<*>?): Int = proc(procs, 248, "CLUSAPI.dll", "ClusterRegSetKeySecurityEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hKey), SecurityInformation.toInt(), address(pSecurityDescriptor), address(lpszReason))

fun ClusterRegSetKeySecurityEx(hKey: CValuesRef<*>?, SecurityInformation: UInt, pSecurityDescriptor: CValuesRef<*>?, lpszReason: CValuesRef<*>?): Int = memScoped { ClusterRegSetKeySecurityEx(hKey?.getPointer(this), SecurityInformation, pSecurityDescriptor?.getPointer(this), lpszReason?.getPointer(this)) }

fun ClusterRegSyncDatabase(hCluster: Long, flags: UInt): Int = proc(procs, 249, "CLUSAPI.dll", "ClusterRegSyncDatabase").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hCluster, flags.toInt())

fun ClusterRegCreateBatch(hKey: CPointer<*>?, pHREGBATCH: CPointer<*>?): Int = proc(procs, 250, "CLUSAPI.dll", "ClusterRegCreateBatch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(pHREGBATCH))

fun ClusterRegCreateBatch(hKey: CValuesRef<*>?, pHREGBATCH: CValuesRef<*>?): Int = memScoped { ClusterRegCreateBatch(hKey?.getPointer(this), pHREGBATCH?.getPointer(this)) }

fun ClusterRegBatchAddCommand(hRegBatch: Long, dwCommand: Int, wzName: CPointer<*>?, dwOptions: UInt, lpData: CPointer<*>?, cbData: UInt): Int = proc(procs, 251, "CLUSAPI.dll", "ClusterRegBatchAddCommand").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(hRegBatch, dwCommand, address(wzName), dwOptions.toInt(), address(lpData), cbData.toInt())

fun ClusterRegBatchAddCommand(hRegBatch: Long, dwCommand: Int, wzName: CValuesRef<*>?, dwOptions: UInt, lpData: CValuesRef<*>?, cbData: UInt): Int = memScoped { ClusterRegBatchAddCommand(hRegBatch, dwCommand, wzName?.getPointer(this), dwOptions, lpData?.getPointer(this), cbData) }

fun ClusterRegCloseBatch(hRegBatch: Long, bCommit: Int, failedCommandNumber: CPointer<*>?): Int = proc(procs, 252, "CLUSAPI.dll", "ClusterRegCloseBatch").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hRegBatch, bCommit, address(failedCommandNumber))

fun ClusterRegCloseBatch(hRegBatch: Long, bCommit: Int, failedCommandNumber: CValuesRef<*>?): Int = memScoped { ClusterRegCloseBatch(hRegBatch, bCommit, failedCommandNumber?.getPointer(this)) }

fun ClusterRegCloseBatchEx(hRegBatch: Long, flags: UInt, failedCommandNumber: CPointer<*>?): Int = proc(procs, 253, "CLUSAPI.dll", "ClusterRegCloseBatchEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hRegBatch, flags.toInt(), address(failedCommandNumber))

fun ClusterRegCloseBatchEx(hRegBatch: Long, flags: UInt, failedCommandNumber: CValuesRef<*>?): Int = memScoped { ClusterRegCloseBatchEx(hRegBatch, flags, failedCommandNumber?.getPointer(this)) }

fun ClusterRegBatchReadCommand(hBatchNotification: Long, pBatchCommand: CPointer<*>?): Int = proc(procs, 254, "CLUSAPI.dll", "ClusterRegBatchReadCommand").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hBatchNotification, address(pBatchCommand))

fun ClusterRegBatchReadCommand(hBatchNotification: Long, pBatchCommand: CValuesRef<*>?): Int = memScoped { ClusterRegBatchReadCommand(hBatchNotification, pBatchCommand?.getPointer(this)) }

fun ClusterRegBatchCloseNotification(hBatchNotification: Long): Int = proc(procs, 255, "CLUSAPI.dll", "ClusterRegBatchCloseNotification").toCPointer<CFunction<(Long) -> Int>>()!!(hBatchNotification)

fun ClusterRegCreateBatchNotifyPort(hKey: CPointer<*>?, phBatchNotifyPort: CPointer<*>?): Int = proc(procs, 256, "CLUSAPI.dll", "ClusterRegCreateBatchNotifyPort").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(phBatchNotifyPort))

fun ClusterRegCreateBatchNotifyPort(hKey: CValuesRef<*>?, phBatchNotifyPort: CValuesRef<*>?): Int = memScoped { ClusterRegCreateBatchNotifyPort(hKey?.getPointer(this), phBatchNotifyPort?.getPointer(this)) }

fun ClusterRegCloseBatchNotifyPort(hBatchNotifyPort: Long): Int = proc(procs, 257, "CLUSAPI.dll", "ClusterRegCloseBatchNotifyPort").toCPointer<CFunction<(Long) -> Int>>()!!(hBatchNotifyPort)

fun ClusterRegGetBatchNotification(hBatchNotify: Long, phBatchNotification: CPointer<*>?): Int = proc(procs, 258, "CLUSAPI.dll", "ClusterRegGetBatchNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hBatchNotify, address(phBatchNotification))

fun ClusterRegGetBatchNotification(hBatchNotify: Long, phBatchNotification: CValuesRef<*>?): Int = memScoped { ClusterRegGetBatchNotification(hBatchNotify, phBatchNotification?.getPointer(this)) }

fun ClusterRegCreateReadBatch(hKey: CPointer<*>?, phRegReadBatch: CPointer<*>?): Int = proc(procs, 259, "CLUSAPI.dll", "ClusterRegCreateReadBatch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hKey), address(phRegReadBatch))

fun ClusterRegCreateReadBatch(hKey: CValuesRef<*>?, phRegReadBatch: CValuesRef<*>?): Int = memScoped { ClusterRegCreateReadBatch(hKey?.getPointer(this), phRegReadBatch?.getPointer(this)) }

fun ClusterRegReadBatchAddCommand(hRegReadBatch: Long, wzSubkeyName: CPointer<*>?, wzValueName: CPointer<*>?): Int = proc(procs, 260, "CLUSAPI.dll", "ClusterRegReadBatchAddCommand").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hRegReadBatch, address(wzSubkeyName), address(wzValueName))

fun ClusterRegReadBatchAddCommand(hRegReadBatch: Long, wzSubkeyName: CValuesRef<*>?, wzValueName: CValuesRef<*>?): Int = memScoped { ClusterRegReadBatchAddCommand(hRegReadBatch, wzSubkeyName?.getPointer(this), wzValueName?.getPointer(this)) }

fun ClusterRegCloseReadBatch(hRegReadBatch: Long, phRegReadBatchReply: CPointer<*>?): Int = proc(procs, 261, "CLUSAPI.dll", "ClusterRegCloseReadBatch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hRegReadBatch, address(phRegReadBatchReply))

fun ClusterRegCloseReadBatch(hRegReadBatch: Long, phRegReadBatchReply: CValuesRef<*>?): Int = memScoped { ClusterRegCloseReadBatch(hRegReadBatch, phRegReadBatchReply?.getPointer(this)) }

fun ClusterRegCloseReadBatchEx(hRegReadBatch: Long, flags: UInt, phRegReadBatchReply: CPointer<*>?): Int = proc(procs, 262, "CLUSAPI.dll", "ClusterRegCloseReadBatchEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hRegReadBatch, flags.toInt(), address(phRegReadBatchReply))

fun ClusterRegCloseReadBatchEx(hRegReadBatch: Long, flags: UInt, phRegReadBatchReply: CValuesRef<*>?): Int = memScoped { ClusterRegCloseReadBatchEx(hRegReadBatch, flags, phRegReadBatchReply?.getPointer(this)) }

fun ClusterRegReadBatchReplyNextCommand(hRegReadBatchReply: Long, pBatchCommand: CPointer<*>?): Int = proc(procs, 263, "CLUSAPI.dll", "ClusterRegReadBatchReplyNextCommand").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hRegReadBatchReply, address(pBatchCommand))

fun ClusterRegReadBatchReplyNextCommand(hRegReadBatchReply: Long, pBatchCommand: CValuesRef<*>?): Int = memScoped { ClusterRegReadBatchReplyNextCommand(hRegReadBatchReply, pBatchCommand?.getPointer(this)) }

fun ClusterRegCloseReadBatchReply(hRegReadBatchReply: Long): Int = proc(procs, 264, "CLUSAPI.dll", "ClusterRegCloseReadBatchReply").toCPointer<CFunction<(Long) -> Int>>()!!(hRegReadBatchReply)

fun ClusterSetAccountAccess(hCluster: Long, szAccountSID: CPointer<*>?, dwAccess: UInt, dwControlType: UInt): UInt = proc(procs, 265, "CLUSAPI.dll", "ClusterSetAccountAccess").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(hCluster, address(szAccountSID), dwAccess.toInt(), dwControlType.toInt()).toUInt()

fun ClusterSetAccountAccess(hCluster: Long, szAccountSID: CValuesRef<*>?, dwAccess: UInt, dwControlType: UInt): UInt = memScoped { ClusterSetAccountAccess(hCluster, szAccountSID?.getPointer(this), dwAccess, dwControlType) }

fun CreateCluster(pConfig: CPointer<*>?, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?): Long = proc(procs, 266, "CLUSAPI.dll", "CreateCluster").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pConfig), address(pfnProgressCallback), address(pvCallbackArg))

fun CreateCluster(pConfig: CValuesRef<*>?, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?): Long = memScoped { CreateCluster(pConfig?.getPointer(this), pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this)) }

fun CreateClusterNameAccount(hCluster: Long, pConfig: CPointer<*>?, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?): UInt = proc(procs, 267, "CLUSAPI.dll", "CreateClusterNameAccount").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hCluster, address(pConfig), address(pfnProgressCallback), address(pvCallbackArg)).toUInt()

fun CreateClusterNameAccount(hCluster: Long, pConfig: CValuesRef<*>?, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?): UInt = memScoped { CreateClusterNameAccount(hCluster, pConfig?.getPointer(this), pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this)) }

fun RemoveClusterNameAccount(hCluster: Long, bDeleteComputerObjects: Int): UInt = proc(procs, 268, "CLUSAPI.dll", "RemoveClusterNameAccount").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hCluster, bDeleteComputerObjects).toUInt()

fun RepairClusterNameAccount(hCluster: Long, pConfig: CPointer<*>?, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?): UInt = proc(procs, 269, "CLUSAPI.dll", "RepairClusterNameAccount").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hCluster, address(pConfig), address(pfnProgressCallback), address(pvCallbackArg)).toUInt()

fun RepairClusterNameAccount(hCluster: Long, pConfig: CValuesRef<*>?, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?): UInt = memScoped { RepairClusterNameAccount(hCluster, pConfig?.getPointer(this), pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this)) }

fun DetermineCNOResTypeFromNodelist(cNodes: UInt, ppszNodeNames: CPointer<*>?, pCNOResType: CPointer<*>?): UInt = proc(procs, 270, "CLUSAPI.dll", "DetermineCNOResTypeFromNodelist").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cNodes.toInt(), address(ppszNodeNames), address(pCNOResType)).toUInt()

fun DetermineCNOResTypeFromNodelist(cNodes: UInt, ppszNodeNames: CValuesRef<*>?, pCNOResType: CValuesRef<*>?): UInt = memScoped { DetermineCNOResTypeFromNodelist(cNodes, ppszNodeNames?.getPointer(this), pCNOResType?.getPointer(this)) }

fun DetermineCNOResTypeFromCluster(hCluster: Long, pCNOResType: CPointer<*>?): UInt = proc(procs, 271, "CLUSAPI.dll", "DetermineCNOResTypeFromCluster").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(pCNOResType)).toUInt()

fun DetermineCNOResTypeFromCluster(hCluster: Long, pCNOResType: CValuesRef<*>?): UInt = memScoped { DetermineCNOResTypeFromCluster(hCluster, pCNOResType?.getPointer(this)) }

fun DetermineClusterCloudTypeFromNodelist(cNodes: UInt, ppszNodeNames: CPointer<*>?, pCloudType: CPointer<*>?): UInt = proc(procs, 272, "CLUSAPI.dll", "DetermineClusterCloudTypeFromNodelist").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cNodes.toInt(), address(ppszNodeNames), address(pCloudType)).toUInt()

fun DetermineClusterCloudTypeFromNodelist(cNodes: UInt, ppszNodeNames: CValuesRef<*>?, pCloudType: CValuesRef<*>?): UInt = memScoped { DetermineClusterCloudTypeFromNodelist(cNodes, ppszNodeNames?.getPointer(this), pCloudType?.getPointer(this)) }

fun DetermineClusterCloudTypeFromCluster(hCluster: Long, pCloudType: CPointer<*>?): UInt = proc(procs, 273, "CLUSAPI.dll", "DetermineClusterCloudTypeFromCluster").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(pCloudType)).toUInt()

fun DetermineClusterCloudTypeFromCluster(hCluster: Long, pCloudType: CValuesRef<*>?): UInt = memScoped { DetermineClusterCloudTypeFromCluster(hCluster, pCloudType?.getPointer(this)) }

fun GetNodeCloudTypeDW(ppszNodeName: CPointer<*>?, NodeCloudType: CPointer<*>?): UInt = proc(procs, 274, "CLUSAPI.dll", "GetNodeCloudTypeDW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppszNodeName), address(NodeCloudType)).toUInt()

fun GetNodeCloudTypeDW(ppszNodeName: CValuesRef<*>?, NodeCloudType: CValuesRef<*>?): UInt = memScoped { GetNodeCloudTypeDW(ppszNodeName?.getPointer(this), NodeCloudType?.getPointer(this)) }

fun RegisterClusterResourceTypeNotifyV2(hChange: Long, hCluster: Long, Flags: Long, resTypeName: CPointer<*>?, dwNotifyKey: ULong): UInt = proc(procs, 275, "CLUSAPI.dll", "RegisterClusterResourceTypeNotifyV2").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hChange, hCluster, Flags, address(resTypeName), dwNotifyKey.toLong()).toUInt()

fun RegisterClusterResourceTypeNotifyV2(hChange: Long, hCluster: Long, Flags: Long, resTypeName: CValuesRef<*>?, dwNotifyKey: ULong): UInt = memScoped { RegisterClusterResourceTypeNotifyV2(hChange, hCluster, Flags, resTypeName?.getPointer(this), dwNotifyKey) }

fun AddClusterNode(hCluster: Long, lpszNodeName: CPointer<*>?, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?): Long = proc(procs, 276, "CLUSAPI.dll", "AddClusterNode").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(hCluster, address(lpszNodeName), address(pfnProgressCallback), address(pvCallbackArg))

fun AddClusterNode(hCluster: Long, lpszNodeName: CValuesRef<*>?, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?): Long = memScoped { AddClusterNode(hCluster, lpszNodeName?.getPointer(this), pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this)) }

fun AddClusterStorageNode(hCluster: Long, lpszNodeName: CPointer<*>?, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?, lpszClusterStorageNodeDescription: CPointer<*>?, lpszClusterStorageNodeLocation: CPointer<*>?): UInt = proc(procs, 277, "CLUSAPI.dll", "AddClusterStorageNode").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(hCluster, address(lpszNodeName), address(pfnProgressCallback), address(pvCallbackArg), address(lpszClusterStorageNodeDescription), address(lpszClusterStorageNodeLocation)).toUInt()

fun AddClusterStorageNode(hCluster: Long, lpszNodeName: CValuesRef<*>?, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?, lpszClusterStorageNodeDescription: CValuesRef<*>?, lpszClusterStorageNodeLocation: CValuesRef<*>?): UInt = memScoped { AddClusterStorageNode(hCluster, lpszNodeName?.getPointer(this), pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this), lpszClusterStorageNodeDescription?.getPointer(this), lpszClusterStorageNodeLocation?.getPointer(this)) }

fun AddClusterNodeEx(hCluster: Long, lpszNodeName: CPointer<*>?, dwFlags: UInt, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?): Long = proc(procs, 278, "CLUSAPI.dll", "AddClusterNodeEx").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(hCluster, address(lpszNodeName), dwFlags.toInt(), address(pfnProgressCallback), address(pvCallbackArg))

fun AddClusterNodeEx(hCluster: Long, lpszNodeName: CValuesRef<*>?, dwFlags: UInt, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?): Long = memScoped { AddClusterNodeEx(hCluster, lpszNodeName?.getPointer(this), dwFlags, pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this)) }

fun RemoveClusterStorageNode(hCluster: Long, lpszClusterStorageEnclosureName: CPointer<*>?, dwTimeout: UInt, dwFlags: UInt): UInt = proc(procs, 279, "CLUSAPI.dll", "RemoveClusterStorageNode").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(hCluster, address(lpszClusterStorageEnclosureName), dwTimeout.toInt(), dwFlags.toInt()).toUInt()

fun RemoveClusterStorageNode(hCluster: Long, lpszClusterStorageEnclosureName: CValuesRef<*>?, dwTimeout: UInt, dwFlags: UInt): UInt = memScoped { RemoveClusterStorageNode(hCluster, lpszClusterStorageEnclosureName?.getPointer(this), dwTimeout, dwFlags) }

fun DestroyCluster(hCluster: Long, pfnProgressCallback: CPointer<*>?, pvCallbackArg: CPointer<*>?, fdeleteVirtualComputerObjects: Int): UInt = proc(procs, 280, "CLUSAPI.dll", "DestroyCluster").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hCluster, address(pfnProgressCallback), address(pvCallbackArg), fdeleteVirtualComputerObjects).toUInt()

fun DestroyCluster(hCluster: Long, pfnProgressCallback: CValuesRef<*>?, pvCallbackArg: CValuesRef<*>?, fdeleteVirtualComputerObjects: Int): UInt = memScoped { DestroyCluster(hCluster, pfnProgressCallback?.getPointer(this), pvCallbackArg?.getPointer(this), fdeleteVirtualComputerObjects) }

fun InitializeClusterHealthFault(clusterHealthFault: CPointer<*>?): UInt = proc(procs, 281, "RESUTILS.dll", "InitializeClusterHealthFault").toCPointer<CFunction<(Long) -> Int>>()!!(address(clusterHealthFault)).toUInt()

fun InitializeClusterHealthFault(clusterHealthFault: CValuesRef<*>?): UInt = memScoped { InitializeClusterHealthFault(clusterHealthFault?.getPointer(this)) }

fun InitializeClusterHealthFaultArray(clusterHealthFaultArray: CPointer<*>?): UInt = proc(procs, 282, "RESUTILS.dll", "InitializeClusterHealthFaultArray").toCPointer<CFunction<(Long) -> Int>>()!!(address(clusterHealthFaultArray)).toUInt()

fun InitializeClusterHealthFaultArray(clusterHealthFaultArray: CValuesRef<*>?): UInt = memScoped { InitializeClusterHealthFaultArray(clusterHealthFaultArray?.getPointer(this)) }

fun FreeClusterHealthFault(clusterHealthFault: CPointer<*>?): UInt = proc(procs, 283, "RESUTILS.dll", "FreeClusterHealthFault").toCPointer<CFunction<(Long) -> Int>>()!!(address(clusterHealthFault)).toUInt()

fun FreeClusterHealthFault(clusterHealthFault: CValuesRef<*>?): UInt = memScoped { FreeClusterHealthFault(clusterHealthFault?.getPointer(this)) }

fun FreeClusterHealthFaultArray(clusterHealthFaultArray: CPointer<*>?): UInt = proc(procs, 284, "RESUTILS.dll", "FreeClusterHealthFaultArray").toCPointer<CFunction<(Long) -> Int>>()!!(address(clusterHealthFaultArray)).toUInt()

fun FreeClusterHealthFaultArray(clusterHealthFaultArray: CValuesRef<*>?): UInt = memScoped { FreeClusterHealthFaultArray(clusterHealthFaultArray?.getPointer(this)) }

fun ClusGetClusterHealthFaults(hCluster: Long, objects: CPointer<*>?, flags: UInt): UInt = proc(procs, 285, "RESUTILS.dll", "ClusGetClusterHealthFaults").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCluster, address(objects), flags.toInt()).toUInt()

fun ClusGetClusterHealthFaults(hCluster: Long, objects: CValuesRef<*>?, flags: UInt): UInt = memScoped { ClusGetClusterHealthFaults(hCluster, objects?.getPointer(this), flags) }

fun ClusRemoveClusterHealthFault(hCluster: Long, id: CPointer<*>?, flags: UInt): UInt = proc(procs, 286, "RESUTILS.dll", "ClusRemoveClusterHealthFault").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCluster, address(id), flags.toInt()).toUInt()

fun ClusRemoveClusterHealthFault(hCluster: Long, id: CValuesRef<*>?, flags: UInt): UInt = memScoped { ClusRemoveClusterHealthFault(hCluster, id?.getPointer(this), flags) }

fun ClusAddClusterHealthFault(hCluster: Long, failure: CPointer<*>?, param2: UInt): UInt = proc(procs, 287, "RESUTILS.dll", "ClusAddClusterHealthFault").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hCluster, address(failure), param2.toInt()).toUInt()

fun ClusAddClusterHealthFault(hCluster: Long, failure: CValuesRef<*>?, param2: UInt): UInt = memScoped { ClusAddClusterHealthFault(hCluster, failure?.getPointer(this), param2) }

fun ResUtilStartResourceService(pszServiceName: CPointer<*>?, phServiceHandle: CPointer<*>?): UInt = proc(procs, 288, "RESUTILS.dll", "ResUtilStartResourceService").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszServiceName), address(phServiceHandle)).toUInt()

fun ResUtilStartResourceService(pszServiceName: CValuesRef<*>?, phServiceHandle: CValuesRef<*>?): UInt = memScoped { ResUtilStartResourceService(pszServiceName?.getPointer(this), phServiceHandle?.getPointer(this)) }

fun ResUtilVerifyResourceService(pszServiceName: CPointer<*>?): UInt = proc(procs, 289, "RESUTILS.dll", "ResUtilVerifyResourceService").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszServiceName)).toUInt()

fun ResUtilVerifyResourceService(pszServiceName: CValuesRef<*>?): UInt = memScoped { ResUtilVerifyResourceService(pszServiceName?.getPointer(this)) }

fun ResUtilStopResourceService(pszServiceName: CPointer<*>?): UInt = proc(procs, 290, "RESUTILS.dll", "ResUtilStopResourceService").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszServiceName)).toUInt()

fun ResUtilStopResourceService(pszServiceName: CValuesRef<*>?): UInt = memScoped { ResUtilStopResourceService(pszServiceName?.getPointer(this)) }

fun ResUtilVerifyService(hServiceHandle: CPointer<*>?): UInt = proc(procs, 291, "RESUTILS.dll", "ResUtilVerifyService").toCPointer<CFunction<(Long) -> Int>>()!!(address(hServiceHandle)).toUInt()

fun ResUtilVerifyService(hServiceHandle: CValuesRef<*>?): UInt = memScoped { ResUtilVerifyService(hServiceHandle?.getPointer(this)) }

fun ResUtilStopService(hServiceHandle: CPointer<*>?): UInt = proc(procs, 292, "RESUTILS.dll", "ResUtilStopService").toCPointer<CFunction<(Long) -> Int>>()!!(address(hServiceHandle)).toUInt()

fun ResUtilStopService(hServiceHandle: CValuesRef<*>?): UInt = memScoped { ResUtilStopService(hServiceHandle?.getPointer(this)) }

fun ResUtilCreateDirectoryTree(pszPath: CPointer<*>?): UInt = proc(procs, 293, "RESUTILS.dll", "ResUtilCreateDirectoryTree").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPath)).toUInt()

fun ResUtilCreateDirectoryTree(pszPath: CValuesRef<*>?): UInt = memScoped { ResUtilCreateDirectoryTree(pszPath?.getPointer(this)) }

fun ResUtilIsPathValid(pszPath: CPointer<*>?): Int = proc(procs, 294, "RESUTILS.dll", "ResUtilIsPathValid").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPath))

fun ResUtilIsPathValid(pszPath: CValuesRef<*>?): Int = memScoped { ResUtilIsPathValid(pszPath?.getPointer(this)) }

fun ResUtilEnumProperties(pPropertyTable: CPointer<*>?, pszOutProperties: CPointer<*>?, cbOutPropertiesSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 295, "RESUTILS.dll", "ResUtilEnumProperties").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pPropertyTable), address(pszOutProperties), cbOutPropertiesSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilEnumProperties(pPropertyTable: CValuesRef<*>?, pszOutProperties: CValuesRef<*>?, cbOutPropertiesSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilEnumProperties(pPropertyTable?.getPointer(this), pszOutProperties?.getPointer(this), cbOutPropertiesSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilEnumPrivateProperties(hkeyClusterKey: CPointer<*>?, pszOutProperties: CPointer<*>?, cbOutPropertiesSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 296, "RESUTILS.dll", "ResUtilEnumPrivateProperties").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszOutProperties), cbOutPropertiesSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilEnumPrivateProperties(hkeyClusterKey: CValuesRef<*>?, pszOutProperties: CValuesRef<*>?, cbOutPropertiesSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilEnumPrivateProperties(hkeyClusterKey?.getPointer(this), pszOutProperties?.getPointer(this), cbOutPropertiesSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilGetProperties(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, pOutPropertyList: CPointer<*>?, cbOutPropertyListSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 297, "RESUTILS.dll", "ResUtilGetProperties").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(pOutPropertyList), cbOutPropertyListSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilGetProperties(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, pOutPropertyList: CValuesRef<*>?, cbOutPropertyListSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilGetProperties(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), pOutPropertyList?.getPointer(this), cbOutPropertyListSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilGetAllProperties(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, pOutPropertyList: CPointer<*>?, cbOutPropertyListSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 298, "RESUTILS.dll", "ResUtilGetAllProperties").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(pOutPropertyList), cbOutPropertyListSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilGetAllProperties(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, pOutPropertyList: CValuesRef<*>?, cbOutPropertyListSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilGetAllProperties(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), pOutPropertyList?.getPointer(this), cbOutPropertyListSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilGetPrivateProperties(hkeyClusterKey: CPointer<*>?, pOutPropertyList: CPointer<*>?, cbOutPropertyListSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 299, "RESUTILS.dll", "ResUtilGetPrivateProperties").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pOutPropertyList), cbOutPropertyListSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilGetPrivateProperties(hkeyClusterKey: CValuesRef<*>?, pOutPropertyList: CValuesRef<*>?, cbOutPropertyListSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilGetPrivateProperties(hkeyClusterKey?.getPointer(this), pOutPropertyList?.getPointer(this), cbOutPropertyListSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilGetPropertySize(hkeyClusterKey: CPointer<*>?, pPropertyTableItem: CPointer<*>?, pcbOutPropertyListSize: CPointer<*>?, pnPropertyCount: CPointer<*>?): UInt = proc(procs, 300, "RESUTILS.dll", "ResUtilGetPropertySize").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTableItem), address(pcbOutPropertyListSize), address(pnPropertyCount)).toUInt()

fun ResUtilGetPropertySize(hkeyClusterKey: CValuesRef<*>?, pPropertyTableItem: CValuesRef<*>?, pcbOutPropertyListSize: CValuesRef<*>?, pnPropertyCount: CValuesRef<*>?): UInt = memScoped { ResUtilGetPropertySize(hkeyClusterKey?.getPointer(this), pPropertyTableItem?.getPointer(this), pcbOutPropertyListSize?.getPointer(this), pnPropertyCount?.getPointer(this)) }

fun ResUtilGetProperty(hkeyClusterKey: CPointer<*>?, pPropertyTableItem: CPointer<*>?, pOutPropertyItem: CPointer<*>?, pcbOutPropertyItemSize: CPointer<*>?): UInt = proc(procs, 301, "RESUTILS.dll", "ResUtilGetProperty").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTableItem), address(pOutPropertyItem), address(pcbOutPropertyItemSize)).toUInt()

fun ResUtilGetProperty(hkeyClusterKey: CValuesRef<*>?, pPropertyTableItem: CValuesRef<*>?, pOutPropertyItem: CValuesRef<*>?, pcbOutPropertyItemSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetProperty(hkeyClusterKey?.getPointer(this), pPropertyTableItem?.getPointer(this), pOutPropertyItem?.getPointer(this), pcbOutPropertyItemSize?.getPointer(this)) }

fun ResUtilVerifyPropertyTable(pPropertyTable: CPointer<*>?, Reserved: CPointer<*>?, bAllowUnknownProperties: Int, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt, pOutParams: CPointer<*>?): UInt = proc(procs, 302, "RESUTILS.dll", "ResUtilVerifyPropertyTable").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pPropertyTable), address(Reserved), bAllowUnknownProperties, address(pInPropertyList), cbInPropertyListSize.toInt(), address(pOutParams)).toUInt()

fun ResUtilVerifyPropertyTable(pPropertyTable: CValuesRef<*>?, Reserved: CValuesRef<*>?, bAllowUnknownProperties: Int, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt, pOutParams: CValuesRef<*>?): UInt = memScoped { ResUtilVerifyPropertyTable(pPropertyTable?.getPointer(this), Reserved?.getPointer(this), bAllowUnknownProperties, pInPropertyList?.getPointer(this), cbInPropertyListSize, pOutParams?.getPointer(this)) }

fun ResUtilSetPropertyTable(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, Reserved: CPointer<*>?, bAllowUnknownProperties: Int, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt, pOutParams: CPointer<*>?): UInt = proc(procs, 303, "RESUTILS.dll", "ResUtilSetPropertyTable").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(Reserved), bAllowUnknownProperties, address(pInPropertyList), cbInPropertyListSize.toInt(), address(pOutParams)).toUInt()

fun ResUtilSetPropertyTable(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, Reserved: CValuesRef<*>?, bAllowUnknownProperties: Int, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt, pOutParams: CValuesRef<*>?): UInt = memScoped { ResUtilSetPropertyTable(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), Reserved?.getPointer(this), bAllowUnknownProperties, pInPropertyList?.getPointer(this), cbInPropertyListSize, pOutParams?.getPointer(this)) }

fun ResUtilSetPropertyTableEx(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, Reserved: CPointer<*>?, bAllowUnknownProperties: Int, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt, bForceWrite: Int, pOutParams: CPointer<*>?): UInt = proc(procs, 304, "RESUTILS.dll", "ResUtilSetPropertyTableEx").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(Reserved), bAllowUnknownProperties, address(pInPropertyList), cbInPropertyListSize.toInt(), bForceWrite, address(pOutParams)).toUInt()

fun ResUtilSetPropertyTableEx(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, Reserved: CValuesRef<*>?, bAllowUnknownProperties: Int, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt, bForceWrite: Int, pOutParams: CValuesRef<*>?): UInt = memScoped { ResUtilSetPropertyTableEx(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), Reserved?.getPointer(this), bAllowUnknownProperties, pInPropertyList?.getPointer(this), cbInPropertyListSize, bForceWrite, pOutParams?.getPointer(this)) }

fun ResUtilSetPropertyParameterBlock(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, Reserved: CPointer<*>?, pInParams: CPointer<*>?, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt, pOutParams: CPointer<*>?): UInt = proc(procs, 305, "RESUTILS.dll", "ResUtilSetPropertyParameterBlock").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(Reserved), address(pInParams), address(pInPropertyList), cbInPropertyListSize.toInt(), address(pOutParams)).toUInt()

fun ResUtilSetPropertyParameterBlock(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, Reserved: CValuesRef<*>?, pInParams: CValuesRef<*>?, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt, pOutParams: CValuesRef<*>?): UInt = memScoped { ResUtilSetPropertyParameterBlock(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), Reserved?.getPointer(this), pInParams?.getPointer(this), pInPropertyList?.getPointer(this), cbInPropertyListSize, pOutParams?.getPointer(this)) }

fun ResUtilSetPropertyParameterBlockEx(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, Reserved: CPointer<*>?, pInParams: CPointer<*>?, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt, bForceWrite: Int, pOutParams: CPointer<*>?): UInt = proc(procs, 306, "RESUTILS.dll", "ResUtilSetPropertyParameterBlockEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(Reserved), address(pInParams), address(pInPropertyList), cbInPropertyListSize.toInt(), bForceWrite, address(pOutParams)).toUInt()

fun ResUtilSetPropertyParameterBlockEx(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, Reserved: CValuesRef<*>?, pInParams: CValuesRef<*>?, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt, bForceWrite: Int, pOutParams: CValuesRef<*>?): UInt = memScoped { ResUtilSetPropertyParameterBlockEx(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), Reserved?.getPointer(this), pInParams?.getPointer(this), pInPropertyList?.getPointer(this), cbInPropertyListSize, bForceWrite, pOutParams?.getPointer(this)) }

fun ResUtilSetUnknownProperties(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt): UInt = proc(procs, 307, "RESUTILS.dll", "ResUtilSetUnknownProperties").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(pInPropertyList), cbInPropertyListSize.toInt()).toUInt()

fun ResUtilSetUnknownProperties(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt): UInt = memScoped { ResUtilSetUnknownProperties(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), pInPropertyList?.getPointer(this), cbInPropertyListSize) }

fun ResUtilGetPropertiesToParameterBlock(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, pOutParams: CPointer<*>?, bCheckForRequiredProperties: Int, pszNameOfPropInError: CPointer<*>?): UInt = proc(procs, 308, "RESUTILS.dll", "ResUtilGetPropertiesToParameterBlock").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(pOutParams), bCheckForRequiredProperties, address(pszNameOfPropInError)).toUInt()

fun ResUtilGetPropertiesToParameterBlock(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, pOutParams: CValuesRef<*>?, bCheckForRequiredProperties: Int, pszNameOfPropInError: CValuesRef<*>?): UInt = memScoped { ResUtilGetPropertiesToParameterBlock(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), pOutParams?.getPointer(this), bCheckForRequiredProperties, pszNameOfPropInError?.getPointer(this)) }

fun ResUtilPropertyListFromParameterBlock(pPropertyTable: CPointer<*>?, pOutPropertyList: CPointer<*>?, pcbOutPropertyListSize: CPointer<*>?, pInParams: CPointer<*>?, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 309, "RESUTILS.dll", "ResUtilPropertyListFromParameterBlock").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pPropertyTable), address(pOutPropertyList), address(pcbOutPropertyListSize), address(pInParams), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilPropertyListFromParameterBlock(pPropertyTable: CValuesRef<*>?, pOutPropertyList: CValuesRef<*>?, pcbOutPropertyListSize: CValuesRef<*>?, pInParams: CValuesRef<*>?, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilPropertyListFromParameterBlock(pPropertyTable?.getPointer(this), pOutPropertyList?.getPointer(this), pcbOutPropertyListSize?.getPointer(this), pInParams?.getPointer(this), pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilDupParameterBlock(pOutParams: CPointer<*>?, pInParams: CPointer<*>?, pPropertyTable: CPointer<*>?): UInt = proc(procs, 310, "RESUTILS.dll", "ResUtilDupParameterBlock").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pOutParams), address(pInParams), address(pPropertyTable)).toUInt()

fun ResUtilDupParameterBlock(pOutParams: CValuesRef<*>?, pInParams: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?): UInt = memScoped { ResUtilDupParameterBlock(pOutParams?.getPointer(this), pInParams?.getPointer(this), pPropertyTable?.getPointer(this)) }

fun ResUtilFreeParameterBlock(pOutParams: CPointer<*>?, pInParams: CPointer<*>?, pPropertyTable: CPointer<*>?): Unit = proc(procs, 311, "RESUTILS.dll", "ResUtilFreeParameterBlock").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(pOutParams), address(pInParams), address(pPropertyTable))

fun ResUtilFreeParameterBlock(pOutParams: CValuesRef<*>?, pInParams: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?): Unit = memScoped { ResUtilFreeParameterBlock(pOutParams?.getPointer(this), pInParams?.getPointer(this), pPropertyTable?.getPointer(this)) }

fun ResUtilAddUnknownProperties(hkeyClusterKey: CPointer<*>?, pPropertyTable: CPointer<*>?, pOutPropertyList: CPointer<*>?, pcbOutPropertyListSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 312, "RESUTILS.dll", "ResUtilAddUnknownProperties").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pPropertyTable), address(pOutPropertyList), pcbOutPropertyListSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilAddUnknownProperties(hkeyClusterKey: CValuesRef<*>?, pPropertyTable: CValuesRef<*>?, pOutPropertyList: CValuesRef<*>?, pcbOutPropertyListSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilAddUnknownProperties(hkeyClusterKey?.getPointer(this), pPropertyTable?.getPointer(this), pOutPropertyList?.getPointer(this), pcbOutPropertyListSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilSetPrivatePropertyList(hkeyClusterKey: CPointer<*>?, pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt): UInt = proc(procs, 313, "RESUTILS.dll", "ResUtilSetPrivatePropertyList").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hkeyClusterKey), address(pInPropertyList), cbInPropertyListSize.toInt()).toUInt()

fun ResUtilSetPrivatePropertyList(hkeyClusterKey: CValuesRef<*>?, pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt): UInt = memScoped { ResUtilSetPrivatePropertyList(hkeyClusterKey?.getPointer(this), pInPropertyList?.getPointer(this), cbInPropertyListSize) }

fun ResUtilVerifyPrivatePropertyList(pInPropertyList: CPointer<*>?, cbInPropertyListSize: UInt): UInt = proc(procs, 314, "RESUTILS.dll", "ResUtilVerifyPrivatePropertyList").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pInPropertyList), cbInPropertyListSize.toInt()).toUInt()

fun ResUtilVerifyPrivatePropertyList(pInPropertyList: CValuesRef<*>?, cbInPropertyListSize: UInt): UInt = memScoped { ResUtilVerifyPrivatePropertyList(pInPropertyList?.getPointer(this), cbInPropertyListSize) }

fun ResUtilDupString(pszInString: CPointer<*>?): COpaquePointer? = proc(procs, 315, "RESUTILS.dll", "ResUtilDupString").toCPointer<CFunction<(Long) -> Long>>()!!(address(pszInString)).toCPointer<COpaque>()

fun ResUtilDupString(pszInString: CValuesRef<*>?): COpaquePointer? = memScoped { ResUtilDupString(pszInString?.getPointer(this)) }

fun ResUtilGetBinaryValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, ppbOutValue: CPointer<*>?, pcbOutValueSize: CPointer<*>?): UInt = proc(procs, 316, "RESUTILS.dll", "ResUtilGetBinaryValue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(ppbOutValue), address(pcbOutValueSize)).toUInt()

fun ResUtilGetBinaryValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, ppbOutValue: CValuesRef<*>?, pcbOutValueSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetBinaryValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), ppbOutValue?.getPointer(this), pcbOutValueSize?.getPointer(this)) }

fun ResUtilGetSzValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?): COpaquePointer? = proc(procs, 317, "RESUTILS.dll", "ResUtilGetSzValue").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hkeyClusterKey), address(pszValueName)).toCPointer<COpaque>()

fun ResUtilGetSzValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?): COpaquePointer? = memScoped { ResUtilGetSzValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this)) }

fun ResUtilGetDwordValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, pdwOutValue: CPointer<*>?, dwDefaultValue: UInt): UInt = proc(procs, 318, "RESUTILS.dll", "ResUtilGetDwordValue").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(pdwOutValue), dwDefaultValue.toInt()).toUInt()

fun ResUtilGetDwordValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pdwOutValue: CValuesRef<*>?, dwDefaultValue: UInt): UInt = memScoped { ResUtilGetDwordValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), pdwOutValue?.getPointer(this), dwDefaultValue) }

fun ResUtilGetQwordValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, pqwOutValue: CPointer<*>?, qwDefaultValue: ULong): UInt = proc(procs, 319, "RESUTILS.dll", "ResUtilGetQwordValue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(pqwOutValue), qwDefaultValue.toLong()).toUInt()

fun ResUtilGetQwordValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pqwOutValue: CValuesRef<*>?, qwDefaultValue: ULong): UInt = memScoped { ResUtilGetQwordValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), pqwOutValue?.getPointer(this), qwDefaultValue) }

fun ResUtilSetBinaryValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, pbNewValue: CPointer<*>?, cbNewValueSize: UInt, ppbOutValue: CPointer<*>?, pcbOutValueSize: CPointer<*>?): UInt = proc(procs, 320, "RESUTILS.dll", "ResUtilSetBinaryValue").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(pbNewValue), cbNewValueSize.toInt(), address(ppbOutValue), address(pcbOutValueSize)).toUInt()

fun ResUtilSetBinaryValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pbNewValue: CValuesRef<*>?, cbNewValueSize: UInt, ppbOutValue: CValuesRef<*>?, pcbOutValueSize: CValuesRef<*>?): UInt = memScoped { ResUtilSetBinaryValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), pbNewValue?.getPointer(this), cbNewValueSize, ppbOutValue?.getPointer(this), pcbOutValueSize?.getPointer(this)) }

fun ResUtilSetSzValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, pszNewValue: CPointer<*>?, ppszOutString: CPointer<*>?): UInt = proc(procs, 321, "RESUTILS.dll", "ResUtilSetSzValue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(pszNewValue), address(ppszOutString)).toUInt()

fun ResUtilSetSzValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pszNewValue: CValuesRef<*>?, ppszOutString: CValuesRef<*>?): UInt = memScoped { ResUtilSetSzValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), pszNewValue?.getPointer(this), ppszOutString?.getPointer(this)) }

fun ResUtilSetExpandSzValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, pszNewValue: CPointer<*>?, ppszOutString: CPointer<*>?): UInt = proc(procs, 322, "RESUTILS.dll", "ResUtilSetExpandSzValue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(pszNewValue), address(ppszOutString)).toUInt()

fun ResUtilSetExpandSzValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pszNewValue: CValuesRef<*>?, ppszOutString: CValuesRef<*>?): UInt = memScoped { ResUtilSetExpandSzValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), pszNewValue?.getPointer(this), ppszOutString?.getPointer(this)) }

fun ResUtilSetMultiSzValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, pszNewValue: CPointer<*>?, cbNewValueSize: UInt, ppszOutValue: CPointer<*>?, pcbOutValueSize: CPointer<*>?): UInt = proc(procs, 323, "RESUTILS.dll", "ResUtilSetMultiSzValue").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), address(pszNewValue), cbNewValueSize.toInt(), address(ppszOutValue), address(pcbOutValueSize)).toUInt()

fun ResUtilSetMultiSzValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, pszNewValue: CValuesRef<*>?, cbNewValueSize: UInt, ppszOutValue: CValuesRef<*>?, pcbOutValueSize: CValuesRef<*>?): UInt = memScoped { ResUtilSetMultiSzValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), pszNewValue?.getPointer(this), cbNewValueSize, ppszOutValue?.getPointer(this), pcbOutValueSize?.getPointer(this)) }

fun ResUtilSetDwordValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, dwNewValue: UInt, pdwOutValue: CPointer<*>?): UInt = proc(procs, 324, "RESUTILS.dll", "ResUtilSetDwordValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), dwNewValue.toInt(), address(pdwOutValue)).toUInt()

fun ResUtilSetDwordValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, dwNewValue: UInt, pdwOutValue: CValuesRef<*>?): UInt = memScoped { ResUtilSetDwordValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), dwNewValue, pdwOutValue?.getPointer(this)) }

fun ResUtilSetQwordValue(hkeyClusterKey: CPointer<*>?, pszValueName: CPointer<*>?, qwNewValue: ULong, pqwOutValue: CPointer<*>?): UInt = proc(procs, 325, "RESUTILS.dll", "ResUtilSetQwordValue").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hkeyClusterKey), address(pszValueName), qwNewValue.toLong(), address(pqwOutValue)).toUInt()

fun ResUtilSetQwordValue(hkeyClusterKey: CValuesRef<*>?, pszValueName: CValuesRef<*>?, qwNewValue: ULong, pqwOutValue: CValuesRef<*>?): UInt = memScoped { ResUtilSetQwordValue(hkeyClusterKey?.getPointer(this), pszValueName?.getPointer(this), qwNewValue, pqwOutValue?.getPointer(this)) }

fun ResUtilSetValueEx(hkeyClusterKey: CPointer<*>?, valueName: CPointer<*>?, valueType: UInt, valueData: CPointer<*>?, valueSize: UInt, flags: UInt): UInt = proc(procs, 326, "RESUTILS.dll", "ResUtilSetValueEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hkeyClusterKey), address(valueName), valueType.toInt(), address(valueData), valueSize.toInt(), flags.toInt()).toUInt()

fun ResUtilSetValueEx(hkeyClusterKey: CValuesRef<*>?, valueName: CValuesRef<*>?, valueType: UInt, valueData: CValuesRef<*>?, valueSize: UInt, flags: UInt): UInt = memScoped { ResUtilSetValueEx(hkeyClusterKey?.getPointer(this), valueName?.getPointer(this), valueType, valueData?.getPointer(this), valueSize, flags) }

fun ResUtilGetBinaryProperty(ppbOutValue: CPointer<*>?, pcbOutValueSize: CPointer<*>?, pValueStruct: CPointer<*>?, pbOldValue: CPointer<*>?, cbOldValueSize: UInt, ppPropertyList: CPointer<*>?, pcbPropertyListSize: CPointer<*>?): UInt = proc(procs, 327, "RESUTILS.dll", "ResUtilGetBinaryProperty").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ppbOutValue), address(pcbOutValueSize), address(pValueStruct), address(pbOldValue), cbOldValueSize.toInt(), address(ppPropertyList), address(pcbPropertyListSize)).toUInt()

fun ResUtilGetBinaryProperty(ppbOutValue: CValuesRef<*>?, pcbOutValueSize: CValuesRef<*>?, pValueStruct: CValuesRef<*>?, pbOldValue: CValuesRef<*>?, cbOldValueSize: UInt, ppPropertyList: CValuesRef<*>?, pcbPropertyListSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetBinaryProperty(ppbOutValue?.getPointer(this), pcbOutValueSize?.getPointer(this), pValueStruct?.getPointer(this), pbOldValue?.getPointer(this), cbOldValueSize, ppPropertyList?.getPointer(this), pcbPropertyListSize?.getPointer(this)) }

fun ResUtilGetSzProperty(ppszOutValue: CPointer<*>?, pValueStruct: CPointer<*>?, pszOldValue: CPointer<*>?, ppPropertyList: CPointer<*>?, pcbPropertyListSize: CPointer<*>?): UInt = proc(procs, 328, "RESUTILS.dll", "ResUtilGetSzProperty").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(ppszOutValue), address(pValueStruct), address(pszOldValue), address(ppPropertyList), address(pcbPropertyListSize)).toUInt()

fun ResUtilGetSzProperty(ppszOutValue: CValuesRef<*>?, pValueStruct: CValuesRef<*>?, pszOldValue: CValuesRef<*>?, ppPropertyList: CValuesRef<*>?, pcbPropertyListSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetSzProperty(ppszOutValue?.getPointer(this), pValueStruct?.getPointer(this), pszOldValue?.getPointer(this), ppPropertyList?.getPointer(this), pcbPropertyListSize?.getPointer(this)) }

fun ResUtilGetMultiSzProperty(ppszOutValue: CPointer<*>?, pcbOutValueSize: CPointer<*>?, pValueStruct: CPointer<*>?, pszOldValue: CPointer<*>?, cbOldValueSize: UInt, ppPropertyList: CPointer<*>?, pcbPropertyListSize: CPointer<*>?): UInt = proc(procs, 329, "RESUTILS.dll", "ResUtilGetMultiSzProperty").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(ppszOutValue), address(pcbOutValueSize), address(pValueStruct), address(pszOldValue), cbOldValueSize.toInt(), address(ppPropertyList), address(pcbPropertyListSize)).toUInt()

fun ResUtilGetMultiSzProperty(ppszOutValue: CValuesRef<*>?, pcbOutValueSize: CValuesRef<*>?, pValueStruct: CValuesRef<*>?, pszOldValue: CValuesRef<*>?, cbOldValueSize: UInt, ppPropertyList: CValuesRef<*>?, pcbPropertyListSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetMultiSzProperty(ppszOutValue?.getPointer(this), pcbOutValueSize?.getPointer(this), pValueStruct?.getPointer(this), pszOldValue?.getPointer(this), cbOldValueSize, ppPropertyList?.getPointer(this), pcbPropertyListSize?.getPointer(this)) }

fun ResUtilGetDwordProperty(pdwOutValue: CPointer<*>?, pValueStruct: CPointer<*>?, dwOldValue: UInt, dwMinimum: UInt, dwMaximum: UInt, ppPropertyList: CPointer<*>?, pcbPropertyListSize: CPointer<*>?): UInt = proc(procs, 330, "RESUTILS.dll", "ResUtilGetDwordProperty").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(pdwOutValue), address(pValueStruct), dwOldValue.toInt(), dwMinimum.toInt(), dwMaximum.toInt(), address(ppPropertyList), address(pcbPropertyListSize)).toUInt()

fun ResUtilGetDwordProperty(pdwOutValue: CValuesRef<*>?, pValueStruct: CValuesRef<*>?, dwOldValue: UInt, dwMinimum: UInt, dwMaximum: UInt, ppPropertyList: CValuesRef<*>?, pcbPropertyListSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetDwordProperty(pdwOutValue?.getPointer(this), pValueStruct?.getPointer(this), dwOldValue, dwMinimum, dwMaximum, ppPropertyList?.getPointer(this), pcbPropertyListSize?.getPointer(this)) }

fun ResUtilGetLongProperty(plOutValue: CPointer<*>?, pValueStruct: CPointer<*>?, lOldValue: Int, lMinimum: Int, lMaximum: Int, ppPropertyList: CPointer<*>?, pcbPropertyListSize: CPointer<*>?): UInt = proc(procs, 331, "RESUTILS.dll", "ResUtilGetLongProperty").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(plOutValue), address(pValueStruct), lOldValue, lMinimum, lMaximum, address(ppPropertyList), address(pcbPropertyListSize)).toUInt()

fun ResUtilGetLongProperty(plOutValue: CValuesRef<*>?, pValueStruct: CValuesRef<*>?, lOldValue: Int, lMinimum: Int, lMaximum: Int, ppPropertyList: CValuesRef<*>?, pcbPropertyListSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetLongProperty(plOutValue?.getPointer(this), pValueStruct?.getPointer(this), lOldValue, lMinimum, lMaximum, ppPropertyList?.getPointer(this), pcbPropertyListSize?.getPointer(this)) }

fun ResUtilGetFileTimeProperty(pftOutValue: CPointer<*>?, pValueStruct: CPointer<*>?, ftOldValue: CValue<platform.windows.FILETIME>, ftMinimum: CValue<platform.windows.FILETIME>, ftMaximum: CValue<platform.windows.FILETIME>, ppPropertyList: CPointer<*>?, pcbPropertyListSize: CPointer<*>?): UInt = memScoped { proc(procs, 332, "RESUTILS.dll", "ResUtilGetFileTimeProperty").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pftOutValue), address(pValueStruct), byValue(ftOldValue.getPointer(this), sizeOf<platform.windows.FILETIME>()), byValue(ftMinimum.getPointer(this), sizeOf<platform.windows.FILETIME>()), byValue(ftMaximum.getPointer(this), sizeOf<platform.windows.FILETIME>()), address(ppPropertyList), address(pcbPropertyListSize)).toUInt() }

fun ResUtilGetFileTimeProperty(pftOutValue: CValuesRef<*>?, pValueStruct: CValuesRef<*>?, ftOldValue: CValue<platform.windows.FILETIME>, ftMinimum: CValue<platform.windows.FILETIME>, ftMaximum: CValue<platform.windows.FILETIME>, ppPropertyList: CValuesRef<*>?, pcbPropertyListSize: CValuesRef<*>?): UInt = memScoped { ResUtilGetFileTimeProperty(pftOutValue?.getPointer(this), pValueStruct?.getPointer(this), ftOldValue, ftMinimum, ftMaximum, ppPropertyList?.getPointer(this), pcbPropertyListSize?.getPointer(this)) }

fun ResUtilGetEnvironmentWithNetName(hResource: Long): COpaquePointer? = proc(procs, 333, "RESUTILS.dll", "ResUtilGetEnvironmentWithNetName").toCPointer<CFunction<(Long) -> Long>>()!!(hResource).toCPointer<COpaque>()

fun ResUtilFreeEnvironment(lpEnvironment: CPointer<*>?): UInt = proc(procs, 334, "RESUTILS.dll", "ResUtilFreeEnvironment").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpEnvironment)).toUInt()

fun ResUtilFreeEnvironment(lpEnvironment: CValuesRef<*>?): UInt = memScoped { ResUtilFreeEnvironment(lpEnvironment?.getPointer(this)) }

fun ResUtilExpandEnvironmentStrings(pszSrc: CPointer<*>?): COpaquePointer? = proc(procs, 335, "RESUTILS.dll", "ResUtilExpandEnvironmentStrings").toCPointer<CFunction<(Long) -> Long>>()!!(address(pszSrc)).toCPointer<COpaque>()

fun ResUtilExpandEnvironmentStrings(pszSrc: CValuesRef<*>?): COpaquePointer? = memScoped { ResUtilExpandEnvironmentStrings(pszSrc?.getPointer(this)) }

fun ResUtilSetResourceServiceEnvironment(pszServiceName: CPointer<*>?, hResource: Long, pfnLogEvent: CPointer<*>?, hResourceHandle: Long): UInt = proc(procs, 336, "RESUTILS.dll", "ResUtilSetResourceServiceEnvironment").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pszServiceName), hResource, address(pfnLogEvent), hResourceHandle).toUInt()

fun ResUtilSetResourceServiceEnvironment(pszServiceName: CValuesRef<*>?, hResource: Long, pfnLogEvent: CValuesRef<*>?, hResourceHandle: Long): UInt = memScoped { ResUtilSetResourceServiceEnvironment(pszServiceName?.getPointer(this), hResource, pfnLogEvent?.getPointer(this), hResourceHandle) }

fun ResUtilRemoveResourceServiceEnvironment(pszServiceName: CPointer<*>?, pfnLogEvent: CPointer<*>?, hResourceHandle: Long): UInt = proc(procs, 337, "RESUTILS.dll", "ResUtilRemoveResourceServiceEnvironment").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszServiceName), address(pfnLogEvent), hResourceHandle).toUInt()

fun ResUtilRemoveResourceServiceEnvironment(pszServiceName: CValuesRef<*>?, pfnLogEvent: CValuesRef<*>?, hResourceHandle: Long): UInt = memScoped { ResUtilRemoveResourceServiceEnvironment(pszServiceName?.getPointer(this), pfnLogEvent?.getPointer(this), hResourceHandle) }

fun ResUtilSetResourceServiceStartParameters(pszServiceName: CPointer<*>?, schSCMHandle: CPointer<*>?, phService: CPointer<*>?, pfnLogEvent: CPointer<*>?, hResourceHandle: Long): UInt = proc(procs, 338, "RESUTILS.dll", "ResUtilSetResourceServiceStartParameters").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pszServiceName), address(schSCMHandle), address(phService), address(pfnLogEvent), hResourceHandle).toUInt()

fun ResUtilSetResourceServiceStartParameters(pszServiceName: CValuesRef<*>?, schSCMHandle: CValuesRef<*>?, phService: CValuesRef<*>?, pfnLogEvent: CValuesRef<*>?, hResourceHandle: Long): UInt = memScoped { ResUtilSetResourceServiceStartParameters(pszServiceName?.getPointer(this), schSCMHandle?.getPointer(this), phService?.getPointer(this), pfnLogEvent?.getPointer(this), hResourceHandle) }

fun ResUtilFindSzProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pszPropertyValue: CPointer<*>?): UInt = proc(procs, 339, "RESUTILS.dll", "ResUtilFindSzProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pszPropertyValue)).toUInt()

fun ResUtilFindSzProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pszPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindSzProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pszPropertyValue?.getPointer(this)) }

fun ResUtilFindExpandSzProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pszPropertyValue: CPointer<*>?): UInt = proc(procs, 340, "RESUTILS.dll", "ResUtilFindExpandSzProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pszPropertyValue)).toUInt()

fun ResUtilFindExpandSzProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pszPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindExpandSzProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pszPropertyValue?.getPointer(this)) }

fun ResUtilFindExpandedSzProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pszPropertyValue: CPointer<*>?): UInt = proc(procs, 341, "RESUTILS.dll", "ResUtilFindExpandedSzProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pszPropertyValue)).toUInt()

fun ResUtilFindExpandedSzProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pszPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindExpandedSzProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pszPropertyValue?.getPointer(this)) }

fun ResUtilFindDwordProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pdwPropertyValue: CPointer<*>?): UInt = proc(procs, 342, "RESUTILS.dll", "ResUtilFindDwordProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pdwPropertyValue)).toUInt()

fun ResUtilFindDwordProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pdwPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindDwordProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pdwPropertyValue?.getPointer(this)) }

fun ResUtilFindBinaryProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pbPropertyValue: CPointer<*>?, pcbPropertyValueSize: CPointer<*>?): UInt = proc(procs, 343, "RESUTILS.dll", "ResUtilFindBinaryProperty").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pbPropertyValue), address(pcbPropertyValueSize)).toUInt()

fun ResUtilFindBinaryProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pbPropertyValue: CValuesRef<*>?, pcbPropertyValueSize: CValuesRef<*>?): UInt = memScoped { ResUtilFindBinaryProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pbPropertyValue?.getPointer(this), pcbPropertyValueSize?.getPointer(this)) }

fun ResUtilFindMultiSzProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pszPropertyValue: CPointer<*>?, pcbPropertyValueSize: CPointer<*>?): UInt = proc(procs, 344, "RESUTILS.dll", "ResUtilFindMultiSzProperty").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pszPropertyValue), address(pcbPropertyValueSize)).toUInt()

fun ResUtilFindMultiSzProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pszPropertyValue: CValuesRef<*>?, pcbPropertyValueSize: CValuesRef<*>?): UInt = memScoped { ResUtilFindMultiSzProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pszPropertyValue?.getPointer(this), pcbPropertyValueSize?.getPointer(this)) }

fun ResUtilFindLongProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, plPropertyValue: CPointer<*>?): UInt = proc(procs, 345, "RESUTILS.dll", "ResUtilFindLongProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(plPropertyValue)).toUInt()

fun ResUtilFindLongProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, plPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindLongProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), plPropertyValue?.getPointer(this)) }

fun ResUtilFindULargeIntegerProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, plPropertyValue: CPointer<*>?): UInt = proc(procs, 346, "RESUTILS.dll", "ResUtilFindULargeIntegerProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(plPropertyValue)).toUInt()

fun ResUtilFindULargeIntegerProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, plPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindULargeIntegerProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), plPropertyValue?.getPointer(this)) }

fun ResUtilFindFileTimeProperty(pPropertyList: CPointer<*>?, cbPropertyListSize: UInt, pszPropertyName: CPointer<*>?, pftPropertyValue: CPointer<*>?): UInt = proc(procs, 347, "RESUTILS.dll", "ResUtilFindFileTimeProperty").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pPropertyList), cbPropertyListSize.toInt(), address(pszPropertyName), address(pftPropertyValue)).toUInt()

fun ResUtilFindFileTimeProperty(pPropertyList: CValuesRef<*>?, cbPropertyListSize: UInt, pszPropertyName: CValuesRef<*>?, pftPropertyValue: CValuesRef<*>?): UInt = memScoped { ResUtilFindFileTimeProperty(pPropertyList?.getPointer(this), cbPropertyListSize, pszPropertyName?.getPointer(this), pftPropertyValue?.getPointer(this)) }

fun ClusWorkerCreate(lpWorker: CPointer<*>?, lpStartAddress: CPointer<*>?, lpParameter: CPointer<*>?): UInt = proc(procs, 348, "RESUTILS.dll", "ClusWorkerCreate").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpWorker), address(lpStartAddress), address(lpParameter)).toUInt()

fun ClusWorkerCreate(lpWorker: CValuesRef<*>?, lpStartAddress: CValuesRef<*>?, lpParameter: CValuesRef<*>?): UInt = memScoped { ClusWorkerCreate(lpWorker?.getPointer(this), lpStartAddress?.getPointer(this), lpParameter?.getPointer(this)) }

fun ClusWorkerCheckTerminate(lpWorker: CPointer<*>?): Int = proc(procs, 349, "RESUTILS.dll", "ClusWorkerCheckTerminate").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpWorker))

fun ClusWorkerCheckTerminate(lpWorker: CValuesRef<*>?): Int = memScoped { ClusWorkerCheckTerminate(lpWorker?.getPointer(this)) }

fun ClusWorkerTerminate(lpWorker: CPointer<*>?): Unit = proc(procs, 350, "RESUTILS.dll", "ClusWorkerTerminate").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpWorker))

fun ClusWorkerTerminate(lpWorker: CValuesRef<*>?): Unit = memScoped { ClusWorkerTerminate(lpWorker?.getPointer(this)) }

fun ClusWorkerTerminateEx(ClusWorker: CPointer<*>?, TimeoutInMilliseconds: UInt, WaitOnly: Int): UInt = proc(procs, 351, "RESUTILS.dll", "ClusWorkerTerminateEx").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(ClusWorker), TimeoutInMilliseconds.toInt(), WaitOnly).toUInt()

fun ClusWorkerTerminateEx(ClusWorker: CValuesRef<*>?, TimeoutInMilliseconds: UInt, WaitOnly: Int): UInt = memScoped { ClusWorkerTerminateEx(ClusWorker?.getPointer(this), TimeoutInMilliseconds, WaitOnly) }

fun ClusWorkersTerminate(ClusWorkers: CPointer<*>?, ClusWorkersCount: ULong, TimeoutInMilliseconds: UInt, WaitOnly: Int): UInt = proc(procs, 352, "RESUTILS.dll", "ClusWorkersTerminate").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(ClusWorkers), ClusWorkersCount.toLong(), TimeoutInMilliseconds.toInt(), WaitOnly).toUInt()

fun ClusWorkersTerminate(ClusWorkers: CValuesRef<*>?, ClusWorkersCount: ULong, TimeoutInMilliseconds: UInt, WaitOnly: Int): UInt = memScoped { ClusWorkersTerminate(ClusWorkers?.getPointer(this), ClusWorkersCount, TimeoutInMilliseconds, WaitOnly) }

fun ResUtilResourcesEqual(hSelf: Long, hResource: Long): Int = proc(procs, 353, "RESUTILS.dll", "ResUtilResourcesEqual").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hSelf, hResource)

fun ResUtilResourceTypesEqual(lpszResourceTypeName: CPointer<*>?, hResource: Long): Int = proc(procs, 354, "RESUTILS.dll", "ResUtilResourceTypesEqual").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszResourceTypeName), hResource)

fun ResUtilResourceTypesEqual(lpszResourceTypeName: CValuesRef<*>?, hResource: Long): Int = memScoped { ResUtilResourceTypesEqual(lpszResourceTypeName?.getPointer(this), hResource) }

fun ResUtilIsResourceClassEqual(prci: CPointer<*>?, hResource: Long): Int = proc(procs, 355, "RESUTILS.dll", "ResUtilIsResourceClassEqual").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(prci), hResource)

fun ResUtilIsResourceClassEqual(prci: CValuesRef<*>?, hResource: Long): Int = memScoped { ResUtilIsResourceClassEqual(prci?.getPointer(this), hResource) }

fun ResUtilEnumResources(hSelf: Long, lpszResTypeName: CPointer<*>?, pResCallBack: CPointer<*>?, pParameter: CPointer<*>?): UInt = proc(procs, 356, "RESUTILS.dll", "ResUtilEnumResources").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hSelf, address(lpszResTypeName), address(pResCallBack), address(pParameter)).toUInt()

fun ResUtilEnumResources(hSelf: Long, lpszResTypeName: CValuesRef<*>?, pResCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?): UInt = memScoped { ResUtilEnumResources(hSelf, lpszResTypeName?.getPointer(this), pResCallBack?.getPointer(this), pParameter?.getPointer(this)) }

fun ResUtilEnumResourcesEx(hCluster: Long, hSelf: Long, lpszResTypeName: CPointer<*>?, pResCallBack: CPointer<*>?, pParameter: CPointer<*>?): UInt = proc(procs, 357, "RESUTILS.dll", "ResUtilEnumResourcesEx").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(hCluster, hSelf, address(lpszResTypeName), address(pResCallBack), address(pParameter)).toUInt()

fun ResUtilEnumResourcesEx(hCluster: Long, hSelf: Long, lpszResTypeName: CValuesRef<*>?, pResCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?): UInt = memScoped { ResUtilEnumResourcesEx(hCluster, hSelf, lpszResTypeName?.getPointer(this), pResCallBack?.getPointer(this), pParameter?.getPointer(this)) }

fun ResUtilGetResourceDependency(hSelf: CPointer<*>?, lpszResourceType: CPointer<*>?): Long = proc(procs, 358, "RESUTILS.dll", "ResUtilGetResourceDependency").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hSelf), address(lpszResourceType))

fun ResUtilGetResourceDependency(hSelf: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?): Long = memScoped { ResUtilGetResourceDependency(hSelf?.getPointer(this), lpszResourceType?.getPointer(this)) }

fun ResUtilGetResourceDependencyByName(hCluster: Long, hSelf: CPointer<*>?, lpszResourceType: CPointer<*>?, bRecurse: Int): Long = proc(procs, 359, "RESUTILS.dll", "ResUtilGetResourceDependencyByName").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(hCluster, address(hSelf), address(lpszResourceType), bRecurse)

fun ResUtilGetResourceDependencyByName(hCluster: Long, hSelf: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?, bRecurse: Int): Long = memScoped { ResUtilGetResourceDependencyByName(hCluster, hSelf?.getPointer(this), lpszResourceType?.getPointer(this), bRecurse) }

fun ResUtilGetResourceDependencyByClass(hCluster: Long, hSelf: CPointer<*>?, prci: CPointer<*>?, bRecurse: Int): Long = proc(procs, 360, "RESUTILS.dll", "ResUtilGetResourceDependencyByClass").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(hCluster, address(hSelf), address(prci), bRecurse)

fun ResUtilGetResourceDependencyByClass(hCluster: Long, hSelf: CValuesRef<*>?, prci: CValuesRef<*>?, bRecurse: Int): Long = memScoped { ResUtilGetResourceDependencyByClass(hCluster, hSelf?.getPointer(this), prci?.getPointer(this), bRecurse) }

fun ResUtilGetResourceNameDependency(lpszResourceName: CPointer<*>?, lpszResourceType: CPointer<*>?): Long = proc(procs, 361, "RESUTILS.dll", "ResUtilGetResourceNameDependency").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpszResourceName), address(lpszResourceType))

fun ResUtilGetResourceNameDependency(lpszResourceName: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?): Long = memScoped { ResUtilGetResourceNameDependency(lpszResourceName?.getPointer(this), lpszResourceType?.getPointer(this)) }

fun ResUtilGetResourceDependentIPAddressProps(hResource: Long, pszAddress: CPointer<*>?, pcchAddress: CPointer<*>?, pszSubnetMask: CPointer<*>?, pcchSubnetMask: CPointer<*>?, pszNetwork: CPointer<*>?, pcchNetwork: CPointer<*>?): UInt = proc(procs, 362, "RESUTILS.dll", "ResUtilGetResourceDependentIPAddressProps").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(hResource, address(pszAddress), address(pcchAddress), address(pszSubnetMask), address(pcchSubnetMask), address(pszNetwork), address(pcchNetwork)).toUInt()

fun ResUtilGetResourceDependentIPAddressProps(hResource: Long, pszAddress: CValuesRef<*>?, pcchAddress: CValuesRef<*>?, pszSubnetMask: CValuesRef<*>?, pcchSubnetMask: CValuesRef<*>?, pszNetwork: CValuesRef<*>?, pcchNetwork: CValuesRef<*>?): UInt = memScoped { ResUtilGetResourceDependentIPAddressProps(hResource, pszAddress?.getPointer(this), pcchAddress?.getPointer(this), pszSubnetMask?.getPointer(this), pcchSubnetMask?.getPointer(this), pszNetwork?.getPointer(this), pcchNetwork?.getPointer(this)) }

fun ResUtilFindDependentDiskResourceDriveLetter(hCluster: Long, hResource: Long, pszDriveLetter: CPointer<*>?, pcchDriveLetter: CPointer<*>?): UInt = proc(procs, 363, "RESUTILS.dll", "ResUtilFindDependentDiskResourceDriveLetter").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hCluster, hResource, address(pszDriveLetter), address(pcchDriveLetter)).toUInt()

fun ResUtilFindDependentDiskResourceDriveLetter(hCluster: Long, hResource: Long, pszDriveLetter: CValuesRef<*>?, pcchDriveLetter: CValuesRef<*>?): UInt = memScoped { ResUtilFindDependentDiskResourceDriveLetter(hCluster, hResource, pszDriveLetter?.getPointer(this), pcchDriveLetter?.getPointer(this)) }

fun ResUtilTerminateServiceProcessFromResDll(dwServicePid: UInt, bOffline: Int, pdwResourceState: CPointer<*>?, pfnLogEvent: CPointer<*>?, hResourceHandle: Long): UInt = proc(procs, 364, "RESUTILS.dll", "ResUtilTerminateServiceProcessFromResDll").toCPointer<CFunction<(Int, Int, Long, Long, Long) -> Int>>()!!(dwServicePid.toInt(), bOffline, address(pdwResourceState), address(pfnLogEvent), hResourceHandle).toUInt()

fun ResUtilTerminateServiceProcessFromResDll(dwServicePid: UInt, bOffline: Int, pdwResourceState: CValuesRef<*>?, pfnLogEvent: CValuesRef<*>?, hResourceHandle: Long): UInt = memScoped { ResUtilTerminateServiceProcessFromResDll(dwServicePid, bOffline, pdwResourceState?.getPointer(this), pfnLogEvent?.getPointer(this), hResourceHandle) }

fun ResUtilGetPropertyFormats(pPropertyTable: CPointer<*>?, pOutPropertyFormatList: CPointer<*>?, cbPropertyFormatListSize: UInt, pcbBytesReturned: CPointer<*>?, pcbRequired: CPointer<*>?): UInt = proc(procs, 365, "RESUTILS.dll", "ResUtilGetPropertyFormats").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pPropertyTable), address(pOutPropertyFormatList), cbPropertyFormatListSize.toInt(), address(pcbBytesReturned), address(pcbRequired)).toUInt()

fun ResUtilGetPropertyFormats(pPropertyTable: CValuesRef<*>?, pOutPropertyFormatList: CValuesRef<*>?, cbPropertyFormatListSize: UInt, pcbBytesReturned: CValuesRef<*>?, pcbRequired: CValuesRef<*>?): UInt = memScoped { ResUtilGetPropertyFormats(pPropertyTable?.getPointer(this), pOutPropertyFormatList?.getPointer(this), cbPropertyFormatListSize, pcbBytesReturned?.getPointer(this), pcbRequired?.getPointer(this)) }

fun ResUtilGetCoreClusterResources(hCluster: Long, phClusterNameResource: CPointer<*>?, phClusterIPAddressResource: CPointer<*>?, phClusterQuorumResource: CPointer<*>?): UInt = proc(procs, 366, "RESUTILS.dll", "ResUtilGetCoreClusterResources").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hCluster, address(phClusterNameResource), address(phClusterIPAddressResource), address(phClusterQuorumResource)).toUInt()

fun ResUtilGetCoreClusterResources(hCluster: Long, phClusterNameResource: CValuesRef<*>?, phClusterIPAddressResource: CValuesRef<*>?, phClusterQuorumResource: CValuesRef<*>?): UInt = memScoped { ResUtilGetCoreClusterResources(hCluster, phClusterNameResource?.getPointer(this), phClusterIPAddressResource?.getPointer(this), phClusterQuorumResource?.getPointer(this)) }

fun ResUtilGetResourceName(hResource: Long, pszResourceName: CPointer<*>?, pcchResourceNameInOut: CPointer<*>?): UInt = proc(procs, 367, "RESUTILS.dll", "ResUtilGetResourceName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hResource, address(pszResourceName), address(pcchResourceNameInOut)).toUInt()

fun ResUtilGetResourceName(hResource: Long, pszResourceName: CValuesRef<*>?, pcchResourceNameInOut: CValuesRef<*>?): UInt = memScoped { ResUtilGetResourceName(hResource, pszResourceName?.getPointer(this), pcchResourceNameInOut?.getPointer(this)) }

fun ResUtilGetClusterRoleState(hCluster: Long, eClusterRole: Int): Int = proc(procs, 368, "RESUTILS.dll", "ResUtilGetClusterRoleState").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hCluster, eClusterRole)

fun ClusterIsPathOnSharedVolume(lpszPathName: CPointer<*>?): Int = proc(procs, 369, "RESUTILS.dll", "ClusterIsPathOnSharedVolume").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszPathName))

fun ClusterIsPathOnSharedVolume(lpszPathName: CValuesRef<*>?): Int = memScoped { ClusterIsPathOnSharedVolume(lpszPathName?.getPointer(this)) }

fun ClusterGetVolumePathName(lpszFileName: CPointer<*>?, lpszVolumePathName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 370, "RESUTILS.dll", "ClusterGetVolumePathName").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszFileName), address(lpszVolumePathName), cchBufferLength.toInt())

fun ClusterGetVolumePathName(lpszFileName: CValuesRef<*>?, lpszVolumePathName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { ClusterGetVolumePathName(lpszFileName?.getPointer(this), lpszVolumePathName?.getPointer(this), cchBufferLength) }

fun ClusterGetVolumeNameForVolumeMountPoint(lpszVolumeMountPoint: CPointer<*>?, lpszVolumeName: CPointer<*>?, cchBufferLength: UInt): Int = proc(procs, 371, "RESUTILS.dll", "ClusterGetVolumeNameForVolumeMountPoint").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpszVolumeMountPoint), address(lpszVolumeName), cchBufferLength.toInt())

fun ClusterGetVolumeNameForVolumeMountPoint(lpszVolumeMountPoint: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?, cchBufferLength: UInt): Int = memScoped { ClusterGetVolumeNameForVolumeMountPoint(lpszVolumeMountPoint?.getPointer(this), lpszVolumeName?.getPointer(this), cchBufferLength) }

fun ClusterPrepareSharedVolumeForBackup(lpszFileName: CPointer<*>?, lpszVolumePathName: CPointer<*>?, lpcchVolumePathName: CPointer<*>?, lpszVolumeName: CPointer<*>?, lpcchVolumeName: CPointer<*>?): UInt = proc(procs, 372, "RESUTILS.dll", "ClusterPrepareSharedVolumeForBackup").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(lpszFileName), address(lpszVolumePathName), address(lpcchVolumePathName), address(lpszVolumeName), address(lpcchVolumeName)).toUInt()

fun ClusterPrepareSharedVolumeForBackup(lpszFileName: CValuesRef<*>?, lpszVolumePathName: CValuesRef<*>?, lpcchVolumePathName: CValuesRef<*>?, lpszVolumeName: CValuesRef<*>?, lpcchVolumeName: CValuesRef<*>?): UInt = memScoped { ClusterPrepareSharedVolumeForBackup(lpszFileName?.getPointer(this), lpszVolumePathName?.getPointer(this), lpcchVolumePathName?.getPointer(this), lpszVolumeName?.getPointer(this), lpcchVolumeName?.getPointer(this)) }

fun ClusterClearBackupStateForSharedVolume(lpszVolumePathName: CPointer<*>?): UInt = proc(procs, 373, "RESUTILS.dll", "ClusterClearBackupStateForSharedVolume").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpszVolumePathName)).toUInt()

fun ClusterClearBackupStateForSharedVolume(lpszVolumePathName: CValuesRef<*>?): UInt = memScoped { ClusterClearBackupStateForSharedVolume(lpszVolumePathName?.getPointer(this)) }

fun ResUtilSetResourceServiceStartParametersEx(pszServiceName: CPointer<*>?, schSCMHandle: CPointer<*>?, phService: CPointer<*>?, dwDesiredAccess: UInt, pfnLogEvent: CPointer<*>?, hResourceHandle: Long): UInt = proc(procs, 374, "RESUTILS.dll", "ResUtilSetResourceServiceStartParametersEx").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(pszServiceName), address(schSCMHandle), address(phService), dwDesiredAccess.toInt(), address(pfnLogEvent), hResourceHandle).toUInt()

fun ResUtilSetResourceServiceStartParametersEx(pszServiceName: CValuesRef<*>?, schSCMHandle: CValuesRef<*>?, phService: CValuesRef<*>?, dwDesiredAccess: UInt, pfnLogEvent: CValuesRef<*>?, hResourceHandle: Long): UInt = memScoped { ResUtilSetResourceServiceStartParametersEx(pszServiceName?.getPointer(this), schSCMHandle?.getPointer(this), phService?.getPointer(this), dwDesiredAccess, pfnLogEvent?.getPointer(this), hResourceHandle) }

fun ResUtilEnumResourcesEx2(hCluster: Long, hSelf: Long, lpszResTypeName: CPointer<*>?, pResCallBack: CPointer<*>?, pParameter: CPointer<*>?, dwDesiredAccess: UInt): UInt = proc(procs, 375, "RESUTILS.dll", "ResUtilEnumResourcesEx2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(hCluster, hSelf, address(lpszResTypeName), address(pResCallBack), address(pParameter), dwDesiredAccess.toInt()).toUInt()

fun ResUtilEnumResourcesEx2(hCluster: Long, hSelf: Long, lpszResTypeName: CValuesRef<*>?, pResCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?, dwDesiredAccess: UInt): UInt = memScoped { ResUtilEnumResourcesEx2(hCluster, hSelf, lpszResTypeName?.getPointer(this), pResCallBack?.getPointer(this), pParameter?.getPointer(this), dwDesiredAccess) }

fun ResUtilGetResourceDependencyEx(hSelf: CPointer<*>?, lpszResourceType: CPointer<*>?, dwDesiredAccess: UInt): Long = proc(procs, 376, "RESUTILS.dll", "ResUtilGetResourceDependencyEx").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hSelf), address(lpszResourceType), dwDesiredAccess.toInt())

fun ResUtilGetResourceDependencyEx(hSelf: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?, dwDesiredAccess: UInt): Long = memScoped { ResUtilGetResourceDependencyEx(hSelf?.getPointer(this), lpszResourceType?.getPointer(this), dwDesiredAccess) }

fun ResUtilGetResourceDependencyByNameEx(hCluster: Long, hSelf: CPointer<*>?, lpszResourceType: CPointer<*>?, bRecurse: Int, dwDesiredAccess: UInt): Long = proc(procs, 377, "RESUTILS.dll", "ResUtilGetResourceDependencyByNameEx").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Long>>()!!(hCluster, address(hSelf), address(lpszResourceType), bRecurse, dwDesiredAccess.toInt())

fun ResUtilGetResourceDependencyByNameEx(hCluster: Long, hSelf: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?, bRecurse: Int, dwDesiredAccess: UInt): Long = memScoped { ResUtilGetResourceDependencyByNameEx(hCluster, hSelf?.getPointer(this), lpszResourceType?.getPointer(this), bRecurse, dwDesiredAccess) }

fun ResUtilGetResourceDependencyByClassEx(hCluster: Long, hSelf: CPointer<*>?, prci: CPointer<*>?, bRecurse: Int, dwDesiredAccess: UInt): Long = proc(procs, 378, "RESUTILS.dll", "ResUtilGetResourceDependencyByClassEx").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Long>>()!!(hCluster, address(hSelf), address(prci), bRecurse, dwDesiredAccess.toInt())

fun ResUtilGetResourceDependencyByClassEx(hCluster: Long, hSelf: CValuesRef<*>?, prci: CValuesRef<*>?, bRecurse: Int, dwDesiredAccess: UInt): Long = memScoped { ResUtilGetResourceDependencyByClassEx(hCluster, hSelf?.getPointer(this), prci?.getPointer(this), bRecurse, dwDesiredAccess) }

fun ResUtilGetResourceNameDependencyEx(lpszResourceName: CPointer<*>?, lpszResourceType: CPointer<*>?, dwDesiredAccess: UInt): Long = proc(procs, 379, "RESUTILS.dll", "ResUtilGetResourceNameDependencyEx").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpszResourceName), address(lpszResourceType), dwDesiredAccess.toInt())

fun ResUtilGetResourceNameDependencyEx(lpszResourceName: CValuesRef<*>?, lpszResourceType: CValuesRef<*>?, dwDesiredAccess: UInt): Long = memScoped { ResUtilGetResourceNameDependencyEx(lpszResourceName?.getPointer(this), lpszResourceType?.getPointer(this), dwDesiredAccess) }

fun ResUtilGetCoreClusterResourcesEx(hClusterIn: Long, phClusterNameResourceOut: CPointer<*>?, phClusterQuorumResourceOut: CPointer<*>?, dwDesiredAccess: UInt): UInt = proc(procs, 380, "RESUTILS.dll", "ResUtilGetCoreClusterResourcesEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hClusterIn, address(phClusterNameResourceOut), address(phClusterQuorumResourceOut), dwDesiredAccess.toInt()).toUInt()

fun ResUtilGetCoreClusterResourcesEx(hClusterIn: Long, phClusterNameResourceOut: CValuesRef<*>?, phClusterQuorumResourceOut: CValuesRef<*>?, dwDesiredAccess: UInt): UInt = memScoped { ResUtilGetCoreClusterResourcesEx(hClusterIn, phClusterNameResourceOut?.getPointer(this), phClusterQuorumResourceOut?.getPointer(this), dwDesiredAccess) }

fun OpenClusterCryptProvider(lpszResource: CPointer<*>?, lpszProvider: CPointer<*>?, dwType: UInt, dwFlags: UInt): Long = proc(procs, 381, "RESUTILS.dll", "OpenClusterCryptProvider").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpszResource), address(lpszProvider), dwType.toInt(), dwFlags.toInt())

fun OpenClusterCryptProvider(lpszResource: CValuesRef<*>?, lpszProvider: CValuesRef<*>?, dwType: UInt, dwFlags: UInt): Long = memScoped { OpenClusterCryptProvider(lpszResource?.getPointer(this), lpszProvider?.getPointer(this), dwType, dwFlags) }

fun OpenClusterCryptProviderEx(lpszResource: CPointer<*>?, lpszKeyname: CPointer<*>?, lpszProvider: CPointer<*>?, dwType: UInt, dwFlags: UInt): Long = proc(procs, 382, "RESUTILS.dll", "OpenClusterCryptProviderEx").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Long>>()!!(address(lpszResource), address(lpszKeyname), address(lpszProvider), dwType.toInt(), dwFlags.toInt())

fun OpenClusterCryptProviderEx(lpszResource: CValuesRef<*>?, lpszKeyname: CValuesRef<*>?, lpszProvider: CValuesRef<*>?, dwType: UInt, dwFlags: UInt): Long = memScoped { OpenClusterCryptProviderEx(lpszResource?.getPointer(this), lpszKeyname?.getPointer(this), lpszProvider?.getPointer(this), dwType, dwFlags) }

fun CloseClusterCryptProvider(hClusCryptProvider: Long): UInt = proc(procs, 383, "RESUTILS.dll", "CloseClusterCryptProvider").toCPointer<CFunction<(Long) -> Int>>()!!(hClusCryptProvider).toUInt()

fun ClusterEncrypt(hClusCryptProvider: Long, pData: CPointer<*>?, cbData: UInt, ppData: CPointer<*>?, pcbData: CPointer<*>?): UInt = proc(procs, 384, "RESUTILS.dll", "ClusterEncrypt").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hClusCryptProvider, address(pData), cbData.toInt(), address(ppData), address(pcbData)).toUInt()

fun ClusterEncrypt(hClusCryptProvider: Long, pData: CValuesRef<*>?, cbData: UInt, ppData: CValuesRef<*>?, pcbData: CValuesRef<*>?): UInt = memScoped { ClusterEncrypt(hClusCryptProvider, pData?.getPointer(this), cbData, ppData?.getPointer(this), pcbData?.getPointer(this)) }

fun ClusterDecrypt(hClusCryptProvider: Long, pCryptInput: CPointer<*>?, cbCryptInput: UInt, ppCryptOutput: CPointer<*>?, pcbCryptOutput: CPointer<*>?): UInt = proc(procs, 385, "RESUTILS.dll", "ClusterDecrypt").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hClusCryptProvider, address(pCryptInput), cbCryptInput.toInt(), address(ppCryptOutput), address(pcbCryptOutput)).toUInt()

fun ClusterDecrypt(hClusCryptProvider: Long, pCryptInput: CValuesRef<*>?, cbCryptInput: UInt, ppCryptOutput: CValuesRef<*>?, pcbCryptOutput: CValuesRef<*>?): UInt = memScoped { ClusterDecrypt(hClusCryptProvider, pCryptInput?.getPointer(this), cbCryptInput, ppCryptOutput?.getPointer(this), pcbCryptOutput?.getPointer(this)) }

fun FreeClusterCrypt(pCryptInfo: CPointer<*>?): UInt = proc(procs, 386, "RESUTILS.dll", "FreeClusterCrypt").toCPointer<CFunction<(Long) -> Int>>()!!(address(pCryptInfo)).toUInt()

fun FreeClusterCrypt(pCryptInfo: CValuesRef<*>?): UInt = memScoped { FreeClusterCrypt(pCryptInfo?.getPointer(this)) }

fun ResUtilVerifyShutdownSafe(flags: UInt, reason: UInt, pResult: CPointer<*>?): UInt = proc(procs, 387, "RESUTILS.dll", "ResUtilVerifyShutdownSafe").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(flags.toInt(), reason.toInt(), address(pResult)).toUInt()

fun ResUtilVerifyShutdownSafe(flags: UInt, reason: UInt, pResult: CValuesRef<*>?): UInt = memScoped { ResUtilVerifyShutdownSafe(flags, reason, pResult?.getPointer(this)) }

fun ResUtilPaxosComparer(left: CPointer<*>?, right: CPointer<*>?): Int = proc(procs, 388, "RESUTILS.dll", "ResUtilPaxosComparer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(left), address(right))

fun ResUtilPaxosComparer(left: CValuesRef<*>?, right: CValuesRef<*>?): Int = memScoped { ResUtilPaxosComparer(left?.getPointer(this), right?.getPointer(this)) }

fun ResUtilLeftPaxosIsLessThanRight(left: CPointer<*>?, right: CPointer<*>?): Int = proc(procs, 389, "RESUTILS.dll", "ResUtilLeftPaxosIsLessThanRight").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(left), address(right))

fun ResUtilLeftPaxosIsLessThanRight(left: CValuesRef<*>?, right: CValuesRef<*>?): Int = memScoped { ResUtilLeftPaxosIsLessThanRight(left?.getPointer(this), right?.getPointer(this)) }

fun ResUtilsDeleteKeyTree(key: CPointer<*>?, keyName: CPointer<*>?, treatNoKeyAsError: Int): UInt = proc(procs, 390, "RESUTILS.dll", "ResUtilsDeleteKeyTree").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(key), address(keyName), treatNoKeyAsError).toUInt()

fun ResUtilsDeleteKeyTree(key: CValuesRef<*>?, keyName: CValuesRef<*>?, treatNoKeyAsError: Int): UInt = memScoped { ResUtilsDeleteKeyTree(key?.getPointer(this), keyName?.getPointer(this), treatNoKeyAsError) }

fun ResUtilGroupsEqual(hSelf: Long, hGroup: Long, pEqual: CPointer<*>?): UInt = proc(procs, 391, "RESUTILS.dll", "ResUtilGroupsEqual").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hSelf, hGroup, address(pEqual)).toUInt()

fun ResUtilGroupsEqual(hSelf: Long, hGroup: Long, pEqual: CValuesRef<*>?): UInt = memScoped { ResUtilGroupsEqual(hSelf, hGroup, pEqual?.getPointer(this)) }

fun ResUtilEnumGroups(hCluster: Long, hSelf: Long, pResCallBack: CPointer<*>?, pParameter: CPointer<*>?): UInt = proc(procs, 392, "RESUTILS.dll", "ResUtilEnumGroups").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hCluster, hSelf, address(pResCallBack), address(pParameter)).toUInt()

fun ResUtilEnumGroups(hCluster: Long, hSelf: Long, pResCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?): UInt = memScoped { ResUtilEnumGroups(hCluster, hSelf, pResCallBack?.getPointer(this), pParameter?.getPointer(this)) }

fun ResUtilEnumGroupsEx(hCluster: Long, hSelf: Long, groupType: Int, pResCallBack: CPointer<*>?, pParameter: CPointer<*>?): UInt = proc(procs, 393, "RESUTILS.dll", "ResUtilEnumGroupsEx").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(hCluster, hSelf, groupType, address(pResCallBack), address(pParameter)).toUInt()

fun ResUtilEnumGroupsEx(hCluster: Long, hSelf: Long, groupType: Int, pResCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?): UInt = memScoped { ResUtilEnumGroupsEx(hCluster, hSelf, groupType, pResCallBack?.getPointer(this), pParameter?.getPointer(this)) }

fun ResUtilDupGroup(group: Long, copy: CPointer<*>?): UInt = proc(procs, 394, "RESUTILS.dll", "ResUtilDupGroup").toCPointer<CFunction<(Long, Long) -> Int>>()!!(group, address(copy)).toUInt()

fun ResUtilDupGroup(group: Long, copy: CValuesRef<*>?): UInt = memScoped { ResUtilDupGroup(group, copy?.getPointer(this)) }

fun ResUtilGetClusterGroupType(hGroup: Long, groupType: CPointer<*>?): UInt = proc(procs, 395, "RESUTILS.dll", "ResUtilGetClusterGroupType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hGroup, address(groupType)).toUInt()

fun ResUtilGetClusterGroupType(hGroup: Long, groupType: CValuesRef<*>?): UInt = memScoped { ResUtilGetClusterGroupType(hGroup, groupType?.getPointer(this)) }

fun ResUtilGetCoreGroup(hCluster: Long): Long = proc(procs, 396, "RESUTILS.dll", "ResUtilGetCoreGroup").toCPointer<CFunction<(Long) -> Long>>()!!(hCluster)

fun ResUtilResourceDepEnum(hSelf: Long, enumType: UInt, pResCallBack: CPointer<*>?, pParameter: CPointer<*>?): UInt = proc(procs, 397, "RESUTILS.dll", "ResUtilResourceDepEnum").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hSelf, enumType.toInt(), address(pResCallBack), address(pParameter)).toUInt()

fun ResUtilResourceDepEnum(hSelf: Long, enumType: UInt, pResCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?): UInt = memScoped { ResUtilResourceDepEnum(hSelf, enumType, pResCallBack?.getPointer(this), pParameter?.getPointer(this)) }

fun ResUtilDupResource(group: Long, copy: CPointer<*>?): UInt = proc(procs, 398, "RESUTILS.dll", "ResUtilDupResource").toCPointer<CFunction<(Long, Long) -> Int>>()!!(group, address(copy)).toUInt()

fun ResUtilDupResource(group: Long, copy: CValuesRef<*>?): UInt = memScoped { ResUtilDupResource(group, copy?.getPointer(this)) }

fun ResUtilGetClusterId(hCluster: Long, guid: CPointer<*>?): UInt = proc(procs, 399, "RESUTILS.dll", "ResUtilGetClusterId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hCluster, address(guid)).toUInt()

fun ResUtilGetClusterId(hCluster: Long, guid: CValuesRef<*>?): UInt = memScoped { ResUtilGetClusterId(hCluster, guid?.getPointer(this)) }

fun ResUtilNodeEnum(hCluster: Long, pNodeCallBack: CPointer<*>?, pParameter: CPointer<*>?): UInt = proc(procs, 400, "RESUTILS.dll", "ResUtilNodeEnum").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hCluster, address(pNodeCallBack), address(pParameter)).toUInt()

fun ResUtilNodeEnum(hCluster: Long, pNodeCallBack: CValuesRef<*>?, pParameter: CValuesRef<*>?): UInt = memScoped { ResUtilNodeEnum(hCluster, pNodeCallBack?.getPointer(this), pParameter?.getPointer(this)) }

fun RegisterAppInstance(ProcessHandle: CPointer<*>?, AppInstanceId: CPointer<*>?, ChildrenInheritAppInstance: Int): UInt = proc(procs, 401, "NTLANMAN.dll", "RegisterAppInstance").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ProcessHandle), address(AppInstanceId), ChildrenInheritAppInstance).toUInt()

fun RegisterAppInstance(ProcessHandle: CValuesRef<*>?, AppInstanceId: CValuesRef<*>?, ChildrenInheritAppInstance: Int): UInt = memScoped { RegisterAppInstance(ProcessHandle?.getPointer(this), AppInstanceId?.getPointer(this), ChildrenInheritAppInstance) }

fun RegisterAppInstanceVersion(AppInstanceId: CPointer<*>?, InstanceVersionHigh: ULong, InstanceVersionLow: ULong): UInt = proc(procs, 402, "NTLANMAN.dll", "RegisterAppInstanceVersion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(AppInstanceId), InstanceVersionHigh.toLong(), InstanceVersionLow.toLong()).toUInt()

fun RegisterAppInstanceVersion(AppInstanceId: CValuesRef<*>?, InstanceVersionHigh: ULong, InstanceVersionLow: ULong): UInt = memScoped { RegisterAppInstanceVersion(AppInstanceId?.getPointer(this), InstanceVersionHigh, InstanceVersionLow) }

fun QueryAppInstanceVersion(AppInstanceId: CPointer<*>?, InstanceVersionHigh: CPointer<*>?, InstanceVersionLow: CPointer<*>?, VersionStatus: CPointer<*>?): UInt = proc(procs, 403, "NTLANMAN.dll", "QueryAppInstanceVersion").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(AppInstanceId), address(InstanceVersionHigh), address(InstanceVersionLow), address(VersionStatus)).toUInt()

fun QueryAppInstanceVersion(AppInstanceId: CValuesRef<*>?, InstanceVersionHigh: CValuesRef<*>?, InstanceVersionLow: CValuesRef<*>?, VersionStatus: CValuesRef<*>?): UInt = memScoped { QueryAppInstanceVersion(AppInstanceId?.getPointer(this), InstanceVersionHigh?.getPointer(this), InstanceVersionLow?.getPointer(this), VersionStatus?.getPointer(this)) }

fun ResetAllAppInstanceVersions(): UInt = proc(procs, 404, "NTLANMAN.dll", "ResetAllAppInstanceVersions").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetAppInstanceCsvFlags(ProcessHandle: CPointer<*>?, Mask: UInt, Flags: UInt): UInt = proc(procs, 405, "NTLANMAN.dll", "SetAppInstanceCsvFlags").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(ProcessHandle), Mask.toInt(), Flags.toInt()).toUInt()

fun SetAppInstanceCsvFlags(ProcessHandle: CValuesRef<*>?, Mask: UInt, Flags: UInt): UInt = memScoped { SetAppInstanceCsvFlags(ProcessHandle?.getPointer(this), Mask, Flags) }

typealias CLCTL_CODES = Int

const val CLCTL_UNKNOWN: Int = 0

const val CLCTL_GET_CHARACTERISTICS: Int = 5

const val CLCTL_GET_FLAGS: Int = 9

const val CLCTL_GET_CLASS_INFO: Int = 13

const val CLCTL_GET_REQUIRED_DEPENDENCIES: Int = 17

const val CLCTL_GET_ARB_TIMEOUT: Int = 21

const val CLCTL_GET_FAILURE_INFO: Int = 25

const val CLCTL_GET_NAME: Int = 41

const val CLCTL_GET_RESOURCE_TYPE: Int = 45

const val CLCTL_GET_NODE: Int = 49

const val CLCTL_GET_NETWORK: Int = 53

const val CLCTL_GET_ID: Int = 57

const val CLCTL_GET_FQDN: Int = 61

const val CLCTL_GET_CLUSTER_SERVICE_ACCOUNT_NAME: Int = 65

const val CLCTL_CHECK_VOTER_EVICT: Int = 69

const val CLCTL_CHECK_VOTER_DOWN: Int = 73

const val CLCTL_SHUTDOWN: Int = 77

const val CLCTL_ENUM_COMMON_PROPERTIES: Int = 81

const val CLCTL_GET_RO_COMMON_PROPERTIES: Int = 85

const val CLCTL_GET_COMMON_PROPERTIES: Int = 89

const val CLCTL_SET_COMMON_PROPERTIES: Int = 4194398

const val CLCTL_VALIDATE_COMMON_PROPERTIES: Int = 97

const val CLCTL_GET_COMMON_PROPERTY_FMTS: Int = 101

const val CLCTL_GET_COMMON_RESOURCE_PROPERTY_FMTS: Int = 105

const val CLCTL_CHECK_VOTER_EVICT_WITNESS: Int = 109

const val CLCTL_CHECK_VOTER_DOWN_WITNESS: Int = 113

const val CLCTL_ENUM_PRIVATE_PROPERTIES: Int = 121

const val CLCTL_GET_RO_PRIVATE_PROPERTIES: Int = 125

const val CLCTL_GET_PRIVATE_PROPERTIES: Int = 129

const val CLCTL_SET_PRIVATE_PROPERTIES: Int = 4194438

const val CLCTL_VALIDATE_PRIVATE_PROPERTIES: Int = 137

const val CLCTL_GET_PRIVATE_PROPERTY_FMTS: Int = 141

const val CLCTL_GET_PRIVATE_RESOURCE_PROPERTY_FMTS: Int = 145

const val CLCTL_ADD_REGISTRY_CHECKPOINT: Int = 4194466

const val CLCTL_DELETE_REGISTRY_CHECKPOINT: Int = 4194470

const val CLCTL_GET_REGISTRY_CHECKPOINTS: Int = 169

const val CLCTL_ADD_CRYPTO_CHECKPOINT: Int = 4194478

const val CLCTL_DELETE_CRYPTO_CHECKPOINT: Int = 4194482

const val CLCTL_GET_CRYPTO_CHECKPOINTS: Int = 181

const val CLCTL_RESOURCE_UPGRADE_DLL: Int = 4194490

const val CLCTL_ADD_REGISTRY_CHECKPOINT_64BIT: Int = 4194494

const val CLCTL_ADD_REGISTRY_CHECKPOINT_32BIT: Int = 4194498

const val CLCTL_GET_LOADBAL_PROCESS_LIST: Int = 201

const val CLCTL_SET_ACCOUNT_ACCESS: Int = 4194546

const val CLCTL_GET_NETWORK_NAME: Int = 361

const val CLCTL_NETNAME_GET_VIRTUAL_SERVER_TOKEN: Int = 365

const val CLCTL_NETNAME_REGISTER_DNS_RECORDS: Int = 370

const val CLCTL_GET_DNS_NAME: Int = 373

const val CLCTL_NETNAME_SET_PWD_INFO: Int = 378

const val CLCTL_NETNAME_DELETE_CO: Int = 382

const val CLCTL_NETNAME_VALIDATE_VCO: Int = 385

const val CLCTL_NETNAME_RESET_VCO: Int = 389

const val CLCTL_NETNAME_REPAIR_VCO: Int = 397

const val CLCTL_STORAGE_GET_DISK_INFO: Int = 401

const val CLCTL_STORAGE_GET_AVAILABLE_DISKS: Int = 405

const val CLCTL_STORAGE_IS_PATH_VALID: Int = 409

const val CLCTL_STORAGE_SYNC_CLUSDISK_DB: Int = 4194718

const val CLCTL_STORAGE_GET_DISK_NUMBER_INFO: Int = 417

const val CLCTL_QUERY_DELETE: Int = 441

const val CLCTL_IPADDRESS_RENEW_LEASE: Int = 4194750

const val CLCTL_IPADDRESS_RELEASE_LEASE: Int = 4194754

const val CLCTL_QUERY_MAINTENANCE_MODE: Int = 481

const val CLCTL_SET_MAINTENANCE_MODE: Int = 4194790

const val CLCTL_STORAGE_SET_DRIVELETTER: Int = 4194794

const val CLCTL_STORAGE_GET_DRIVELETTERS: Int = 493

const val CLCTL_STORAGE_GET_DISK_INFO_EX: Int = 497

const val CLCTL_STORAGE_GET_AVAILABLE_DISKS_EX: Int = 501

const val CLCTL_STORAGE_GET_DISK_INFO_EX2: Int = 505

const val CLCTL_STORAGE_GET_CLUSPORT_DISK_COUNT: Int = 509

const val CLCTL_STORAGE_REMAP_DRIVELETTER: Int = 513

const val CLCTL_STORAGE_GET_DISKID: Int = 517

const val CLCTL_STORAGE_IS_CLUSTERABLE: Int = 521

const val CLCTL_STORAGE_REMOVE_VM_OWNERSHIP: Int = 4194830

const val CLCTL_STORAGE_GET_MOUNTPOINTS: Int = 529

const val CLCTL_STORAGE_GET_DIRTY: Int = 537

const val CLCTL_STORAGE_GET_SHARED_VOLUME_INFO: Int = 549

const val CLCTL_STORAGE_IS_CSV_FILE: Int = 553

const val CLCTL_STORAGE_GET_RESOURCEID: Int = 557

const val CLCTL_VALIDATE_PATH: Int = 561

const val CLCTL_VALIDATE_NETNAME: Int = 565

const val CLCTL_VALIDATE_DIRECTORY: Int = 569

const val CLCTL_BATCH_BLOCK_KEY: Int = 574

const val CLCTL_BATCH_UNBLOCK_KEY: Int = 577

const val CLCTL_FILESERVER_SHARE_ADD: Int = 4194886

const val CLCTL_FILESERVER_SHARE_DEL: Int = 4194890

const val CLCTL_FILESERVER_SHARE_MODIFY: Int = 4194894

const val CLCTL_FILESERVER_SHARE_REPORT: Int = 593

const val CLCTL_NETNAME_GET_OU_FOR_VCO: Int = 4194926

const val CLCTL_ENABLE_SHARED_VOLUME_DIRECTIO: Int = 4194954

const val CLCTL_DISABLE_SHARED_VOLUME_DIRECTIO: Int = 4194958

const val CLCTL_GET_SHARED_VOLUME_ID: Int = 657

const val CLCTL_SET_CSV_MAINTENANCE_MODE: Int = 4194966

const val CLCTL_SET_SHARED_VOLUME_BACKUP_MODE: Int = 4194970

const val CLCTL_STORAGE_GET_SHARED_VOLUME_PARTITION_NAMES: Int = 669

const val CLCTL_STORAGE_GET_SHARED_VOLUME_STATES: Int = 4194978

const val CLCTL_STORAGE_IS_SHARED_VOLUME: Int = 677

const val CLCTL_GET_CLUSDB_TIMESTAMP: Int = 681

const val CLCTL_RW_MODIFY_NOOP: Int = 4194990

const val CLCTL_IS_QUORUM_BLOCKED: Int = 689

const val CLCTL_POOL_GET_DRIVE_INFO: Int = 693

const val CLCTL_GET_GUM_LOCK_OWNER: Int = 697

const val CLCTL_GET_STUCK_NODES: Int = 701

const val CLCTL_INJECT_GEM_FAULT: Int = 705

const val CLCTL_INTRODUCE_GEM_REPAIR_DELAY: Int = 709

const val CLCTL_SEND_DUMMY_GEM_MESSAGES: Int = 713

const val CLCTL_BLOCK_GEM_SEND_RECV: Int = 717

const val CLCTL_GET_GEMID_VECTOR: Int = 721

const val CLCTL_ADD_CRYPTO_CHECKPOINT_EX: Int = 4195030

const val CLCTL_GROUP_GET_LAST_MOVE_TIME: Int = 729

const val CLCTL_SET_STORAGE_CONFIGURATION: Int = 4195042

const val CLCTL_GET_STORAGE_CONFIGURATION: Int = 741

const val CLCTL_GET_STORAGE_CONFIG_ATTRIBUTES: Int = 745

const val CLCTL_REMOVE_NODE: Int = 4195054

const val CLCTL_IS_FEATURE_INSTALLED: Int = 753

const val CLCTL_IS_S2D_FEATURE_SUPPORTED: Int = 757

const val CLCTL_STORAGE_GET_PHYSICAL_DISK_INFO: Int = 761

const val CLCTL_STORAGE_GET_CLUSBFLT_PATHS: Int = 765

const val CLCTL_STORAGE_GET_CLUSBFLT_PATHINFO: Int = 769

const val CLCTL_CLEAR_NODE_CONNECTION_INFO: Int = 4195078

const val CLCTL_SET_DNS_DOMAIN: Int = 4195082

const val CTCTL_GET_ROUTESTATUS_BASIC: Int = 781

const val CTCTL_GET_ROUTESTATUS_EXTENDED: Int = 785

const val CTCTL_GET_FAULT_DOMAIN_STATE: Int = 789

const val CLCTL_NETNAME_SET_PWD_INFOEX: Int = 794

const val CLCTL_GET_NODE_NETWORK_CONNECTIVITY: Int = 797

const val CLCTL_RLUA_GET_PWD: Int = 802

const val CLCTL_STORAGE_GET_AVAILABLE_DISKS_EX2_INT: Int = 8161

const val CLCTL_CLOUD_WITNESS_RESOURCE_TYPE_VALIDATE_CREDENTIALS: Int = 8417

const val CLCTL_CLOUD_WITNESS_RESOURCE_UPDATE_TOKEN: Int = 4202726

const val CLCTL_RESOURCE_PREPARE_UPGRADE: Int = 4202730

const val CLCTL_RESOURCE_UPGRADE_COMPLETED: Int = 4202734

const val CLCTL_CLOUD_WITNESS_RESOURCE_TYPE_VALIDATE_CREDENTIALS_WITH_KEY: Int = 8433

const val CLCTL_CLOUD_WITNESS_RESOURCE_UPDATE_KEY: Int = 4202742

const val CLCTL_REPLICATION_ADD_REPLICATION_GROUP: Int = 8514

const val CLCTL_REPLICATION_GET_LOG_INFO: Int = 8517

const val CLCTL_REPLICATION_GET_ELIGIBLE_LOGDISKS: Int = 8521

const val CLCTL_REPLICATION_GET_ELIGIBLE_TARGET_DATADISKS: Int = 8525

const val CLCTL_REPLICATION_GET_ELIGIBLE_SOURCE_DATADISKS: Int = 8529

const val CLCTL_REPLICATION_GET_REPLICATED_DISKS: Int = 8533

const val CLCTL_REPLICATION_GET_REPLICA_VOLUMES: Int = 8537

const val CLCTL_REPLICATION_GET_LOG_VOLUME: Int = 8541

const val CLCTL_REPLICATION_GET_RESOURCE_GROUP: Int = 8545

const val CLCTL_REPLICATION_GET_REPLICATED_PARTITION_INFO: Int = 8549

const val CLCTL_GET_STATE_CHANGE_TIME: Int = 11613

const val CLCTL_SET_CLUSTER_S2D_ENABLED: Int = 4205922

const val CLCTL_SET_CLUSTER_S2D_CACHE_METADATA_RESERVE_BYTES: Int = 4205934

const val CLCTL_GROUPSET_GET_GROUPS: Int = 11633

const val CLCTL_GROUPSET_GET_PROVIDER_GROUPS: Int = 11637

const val CLCTL_GROUPSET_GET_PROVIDER_GROUPSETS: Int = 11641

const val CLCTL_GROUP_GET_PROVIDER_GROUPS: Int = 11645

const val CLCTL_GROUP_GET_PROVIDER_GROUPSETS: Int = 11649

const val CLCTL_GROUP_SET_CCF_FROM_MASTER: Int = 4205958

const val CLCTL_GET_INFRASTRUCTURE_SOFS_BUFFER: Int = 11657

const val CLCTL_SET_INFRASTRUCTURE_SOFS_BUFFER: Int = 4205966

const val CLCTL_NOTIFY_INFRASTRUCTURE_SOFS_CHANGED: Int = 4205970

const val CLCTL_SCALEOUT_COMMAND: Int = 4205974

const val CLCTL_SCALEOUT_CONTROL: Int = 4205978

const val CLCTL_SCALEOUT_GET_CLUSTERS: Int = 4205981

const val CLCTL_RELOAD_AUTOLOGGER_CONFIG: Int = 11730

const val CLCTL_STORAGE_RENAME_SHARED_VOLUME: Int = 11734

const val CLCTL_STORAGE_RENAME_SHARED_VOLUME_GUID: Int = 11738

const val CLCTL_ENUM_AFFINITY_RULE_NAMES: Int = 11741

const val CLCTL_GET_NODES_IN_FD: Int = 11745

const val CLCTL_FORCE_DB_FLUSH: Int = 4206054

const val CLCTL_DELETE: Int = 5242886

const val CLCTL_INSTALL_NODE: Int = 5242890

const val CLCTL_EVICT_NODE: Int = 5242894

const val CLCTL_ADD_DEPENDENCY: Int = 5242898

const val CLCTL_REMOVE_DEPENDENCY: Int = 5242902

const val CLCTL_ADD_OWNER: Int = 5242906

const val CLCTL_REMOVE_OWNER: Int = 5242910

const val CLCTL_SET_NAME: Int = 5242918

const val CLCTL_CLUSTER_NAME_CHANGED: Int = 5242922

const val CLCTL_CLUSTER_VERSION_CHANGED: Int = 5242926

const val CLCTL_FIXUP_ON_UPGRADE: Int = 5242930

const val CLCTL_STARTING_PHASE1: Int = 5242934

const val CLCTL_STARTING_PHASE2: Int = 5242938

const val CLCTL_HOLD_IO: Int = 5242942

const val CLCTL_RESUME_IO: Int = 5242946

const val CLCTL_FORCE_QUORUM: Int = 5242950

const val CLCTL_INITIALIZE: Int = 5242954

const val CLCTL_STATE_CHANGE_REASON: Int = 5242958

const val CLCTL_PROVIDER_STATE_CHANGE: Int = 5242962

const val CLCTL_LEAVING_GROUP: Int = 5242966

const val CLCTL_JOINING_GROUP: Int = 5242970

const val CLCTL_FSWITNESS_GET_EPOCH_INFO: Int = 1048669

const val CLCTL_FSWITNESS_SET_EPOCH_INFO: Int = 5242978

const val CLCTL_FSWITNESS_RELEASE_LOCK: Int = 5242982

const val CLCTL_NETNAME_CREDS_NOTIFYCAM: Int = 5242986

const val CLCTL_NOTIFY_QUORUM_STATUS: Int = 5243006

const val CLCTL_NOTIFY_MONITOR_SHUTTING_DOWN: Int = 1048705

const val CLCTL_UNDELETE: Int = 5243014

const val CLCTL_GET_OPERATION_CONTEXT: Int = 1057001

const val CLCTL_NOTIFY_OWNER_CHANGE: Int = 5251362

const val CLCTL_VALIDATE_CHANGE_GROUP: Int = 1057061

const val CLCTL_CHECK_DRAIN_VETO: Int = 1057069

const val CLCTL_NOTIFY_DRAIN_COMPLETE: Int = 1057073

class CLRES_CALLBACK_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var LogEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SetResourceStatusEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SetResourceLockedMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SignalFailure: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SetResourceInMemoryNodeLocalProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var EndControlCall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var EndTypeControlCall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ExtendControlCall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ExtendTypeControlCall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var RaiseResTypeNotification: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ChangeResourceProcessForDumps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ChangeResTypeProcessForDumps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var SetInternalState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var SetResourceLockedModeEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var RequestDump: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var SetResourceWprPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var ArmWprWatchdogForCurrentResourceCall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class CLRES_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(112, 8)

        val V1Functions: CLRES_V1_FUNCTIONS get() = memberAt(0L)
        val V2Functions: CLRES_V2_FUNCTIONS get() = memberAt(0L)
        val V3Functions: CLRES_V3_FUNCTIONS get() = memberAt(0L)
        val V4Functions: CLRES_V4_FUNCTIONS get() = memberAt(0L)
    }

    var TableSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CLRES_V1_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Open: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Close: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Online: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Offline: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Terminate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var LooksAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var IsAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Arbitrate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Release: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ResourceControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ResourceTypeControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CLRES_V2_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var Open: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Close: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Online: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Offline: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Terminate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var LooksAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var IsAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Arbitrate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Release: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ResourceControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ResourceTypeControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Cancel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class CLRES_V3_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var Open: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Close: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Online: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Offline: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Terminate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var LooksAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var IsAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Arbitrate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Release: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var BeginResourceControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var BeginResourceTypeControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Cancel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class CLRES_V4_FUNCTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var Open: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Close: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Online: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Offline: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Terminate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var LooksAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var IsAlive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Arbitrate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Release: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var BeginResourceControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var BeginResourceTypeControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var Cancel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var BeginResourceControlAsUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var BeginResourceTypeControlAsUser: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias CLUADMEX_OBJECT_TYPE = Int

const val CLUADMEX_OT_NONE: Int = 0

const val CLUADMEX_OT_CLUSTER: Int = 1

const val CLUADMEX_OT_NODE: Int = 2

const val CLUADMEX_OT_GROUP: Int = 3

const val CLUADMEX_OT_RESOURCE: Int = 4

const val CLUADMEX_OT_RESOURCETYPE: Int = 5

const val CLUADMEX_OT_NETWORK: Int = 6

const val CLUADMEX_OT_NETINTERFACE: Int = 7

class CLUSAPI_REASON_HANDLER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpParameter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CLUSCTL_AFFINITYRULE_CODES = Int

const val CLUSCTL_AFFINITYRULE_GET_COMMON_PROPERTIES: Int = 150995033

const val CLUSCTL_AFFINITYRULE_GET_RO_COMMON_PROPERTIES: Int = 150995029

const val CLUSCTL_AFFINITYRULE_SET_COMMON_PROPERTIES: Int = 155189342

const val CLUSCTL_AFFINITYRULE_GET_ID: Int = 150995001

const val CLUSCTL_AFFINITYRULE_GET_GROUPNAMES: Int = 151006577

typealias CLUSCTL_CLUSTER_CODES = Int

const val CLUSCTL_CLUSTER_UNKNOWN: Int = 117440512

const val CLUSCTL_CLUSTER_GET_FQDN: Int = 117440573

const val CLUSCTL_CLUSTER_SET_STORAGE_CONFIGURATION: Int = 121635554

const val CLUSCTL_CLUSTER_GET_STORAGE_CONFIGURATION: Int = 117441253

const val CLUSCTL_CLUSTER_GET_STORAGE_CONFIG_ATTRIBUTES: Int = 117441257

const val CLUSCTL_CLUSTER_ENUM_COMMON_PROPERTIES: Int = 117440593

const val CLUSCTL_CLUSTER_GET_RO_COMMON_PROPERTIES: Int = 117440597

const val CLUSCTL_CLUSTER_GET_COMMON_PROPERTIES: Int = 117440601

const val CLUSCTL_CLUSTER_SET_COMMON_PROPERTIES: Int = 121634910

const val CLUSCTL_CLUSTER_VALIDATE_COMMON_PROPERTIES: Int = 117440609

const val CLUSCTL_CLUSTER_ENUM_PRIVATE_PROPERTIES: Int = 117440633

const val CLUSCTL_CLUSTER_GET_RO_PRIVATE_PROPERTIES: Int = 117440637

const val CLUSCTL_CLUSTER_GET_PRIVATE_PROPERTIES: Int = 117440641

const val CLUSCTL_CLUSTER_SET_PRIVATE_PROPERTIES: Int = 121634950

const val CLUSCTL_CLUSTER_VALIDATE_PRIVATE_PROPERTIES: Int = 117440649

const val CLUSCTL_CLUSTER_GET_COMMON_PROPERTY_FMTS: Int = 117440613

const val CLUSCTL_CLUSTER_GET_PRIVATE_PROPERTY_FMTS: Int = 117440653

const val CLUSCTL_CLUSTER_CHECK_VOTER_EVICT: Int = 117440581

const val CLUSCTL_CLUSTER_CHECK_VOTER_DOWN: Int = 117440585

const val CLUSCTL_CLUSTER_SHUTDOWN: Int = 117440589

const val CLUSCTL_CLUSTER_BATCH_BLOCK_KEY: Int = 117441086

const val CLUSCTL_CLUSTER_BATCH_UNBLOCK_KEY: Int = 117441089

const val CLUSCTL_CLUSTER_GET_SHARED_VOLUME_ID: Int = 117441169

const val CLUSCTL_CLUSTER_GET_CLUSDB_TIMESTAMP: Int = 117441193

const val CLUSCTL_CLUSTER_GET_GUM_LOCK_OWNER: Int = 117441209

const val CLUSCTL_CLUSTER_REMOVE_NODE: Int = 121635566

const val CLUSCTL_CLUSTER_SET_ACCOUNT_ACCESS: Int = 121635058

const val CLUSCTL_CLUSTER_CLEAR_NODE_CONNECTION_INFO: Int = 121635590

const val CLUSCTL_CLUSTER_SET_DNS_DOMAIN: Int = 121635594

const val CLUSCTL_CLUSTER_SET_CLUSTER_S2D_ENABLED: Int = 121646434

const val CLUSCTL_CLUSTER_SET_CLUSTER_S2D_CACHE_METADATA_RESERVE_BYTES: Int = 121646446

const val CLUSCTL_CLUSTER_STORAGE_RENAME_SHARED_VOLUME: Int = 117452246

const val CLUSCTL_CLUSTER_STORAGE_RENAME_SHARED_VOLUME_GUID: Int = 117452250

const val CLUSCTL_CLUSTER_RELOAD_AUTOLOGGER_CONFIG: Int = 117452242

const val CLUSCTL_CLUSTER_ENUM_AFFINITY_RULE_NAMES: Int = 117452253

const val CLUSCTL_CLUSTER_GET_NODES_IN_FD: Int = 117452257

const val CLUSCTL_CLUSTER_FORCE_FLUSH_DB: Int = 121646566

const val CLUSCTL_CLUSTER_GET_CLMUSR_TOKEN: Int = 117440877

const val CLUSCTL_CLUSTER_CHECK_VOTER_EVICT_WITNESS: Int = 117440621

const val CLUSCTL_CLUSTER_CHECK_VOTER_DOWN_WITNESS: Int = 117440625

typealias CLUSCTL_GROUPSET_CODES = Int

const val CLUSCTL_GROUPSET_GET_COMMON_PROPERTIES: Int = 134217817

const val CLUSCTL_GROUPSET_GET_RO_COMMON_PROPERTIES: Int = 134217813

const val CLUSCTL_GROUPSET_SET_COMMON_PROPERTIES: Int = 138412126

const val CLUSCTL_GROUPSET_GET_GROUPS: Int = 134229361

const val CLUSCTL_GROUPSET_GET_PROVIDER_GROUPS: Int = 134229365

const val CLUSCTL_GROUPSET_GET_PROVIDER_GROUPSETS: Int = 134229369

const val CLUSCTL_GROUP_GET_PROVIDER_GROUPS: Int = 134229373

const val CLUSCTL_GROUP_GET_PROVIDER_GROUPSETS: Int = 134229377

const val CLUSCTL_GROUPSET_GET_ID: Int = 134217785

typealias CLUSCTL_GROUP_CODES = Int

const val CLUSCTL_GROUP_UNKNOWN: Int = 50331648

const val CLUSCTL_GROUP_GET_CHARACTERISTICS: Int = 50331653

const val CLUSCTL_GROUP_GET_FLAGS: Int = 50331657

const val CLUSCTL_GROUP_GET_NAME: Int = 50331689

const val CLUSCTL_GROUP_GET_ID: Int = 50331705

const val CLUSCTL_GROUP_ENUM_COMMON_PROPERTIES: Int = 50331729

const val CLUSCTL_GROUP_GET_RO_COMMON_PROPERTIES: Int = 50331733

const val CLUSCTL_GROUP_GET_COMMON_PROPERTIES: Int = 50331737

const val CLUSCTL_GROUP_SET_COMMON_PROPERTIES: Int = 54526046

const val CLUSCTL_GROUP_VALIDATE_COMMON_PROPERTIES: Int = 50331745

const val CLUSCTL_GROUP_ENUM_PRIVATE_PROPERTIES: Int = 50331769

const val CLUSCTL_GROUP_GET_RO_PRIVATE_PROPERTIES: Int = 50331773

const val CLUSCTL_GROUP_GET_PRIVATE_PROPERTIES: Int = 50331777

const val CLUSCTL_GROUP_SET_PRIVATE_PROPERTIES: Int = 54526086

const val CLUSCTL_GROUP_VALIDATE_PRIVATE_PROPERTIES: Int = 50331785

const val CLUSCTL_GROUP_QUERY_DELETE: Int = 50332089

const val CLUSCTL_GROUP_GET_COMMON_PROPERTY_FMTS: Int = 50331749

const val CLUSCTL_GROUP_GET_PRIVATE_PROPERTY_FMTS: Int = 50331789

const val CLUSCTL_GROUP_GET_FAILURE_INFO: Int = 50331673

const val CLUSCTL_GROUP_GET_LAST_MOVE_TIME: Int = 50332377

const val CLUSCTL_GROUP_SET_CCF_FROM_MASTER: Int = 54537606

class CLUSCTL_GROUP_GET_LAST_MOVE_TIME_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var GetTickCount64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val GetSystemTime: platform.windows.SYSTEMTIME get() = memberAt(8L)
    var NodeId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias CLUSCTL_NETINTERFACE_CODES = Int

const val CLUSCTL_NETINTERFACE_UNKNOWN: Int = 100663296

const val CLUSCTL_NETINTERFACE_GET_CHARACTERISTICS: Int = 100663301

const val CLUSCTL_NETINTERFACE_GET_FLAGS: Int = 100663305

const val CLUSCTL_NETINTERFACE_GET_NAME: Int = 100663337

const val CLUSCTL_NETINTERFACE_GET_ID: Int = 100663353

const val CLUSCTL_NETINTERFACE_GET_NODE: Int = 100663345

const val CLUSCTL_NETINTERFACE_GET_NETWORK: Int = 100663349

const val CLUSCTL_NETINTERFACE_ENUM_COMMON_PROPERTIES: Int = 100663377

const val CLUSCTL_NETINTERFACE_GET_RO_COMMON_PROPERTIES: Int = 100663381

const val CLUSCTL_NETINTERFACE_GET_COMMON_PROPERTIES: Int = 100663385

const val CLUSCTL_NETINTERFACE_SET_COMMON_PROPERTIES: Int = 104857694

const val CLUSCTL_NETINTERFACE_VALIDATE_COMMON_PROPERTIES: Int = 100663393

const val CLUSCTL_NETINTERFACE_ENUM_PRIVATE_PROPERTIES: Int = 100663417

const val CLUSCTL_NETINTERFACE_GET_RO_PRIVATE_PROPERTIES: Int = 100663421

const val CLUSCTL_NETINTERFACE_GET_PRIVATE_PROPERTIES: Int = 100663425

const val CLUSCTL_NETINTERFACE_SET_PRIVATE_PROPERTIES: Int = 104857734

const val CLUSCTL_NETINTERFACE_VALIDATE_PRIVATE_PROPERTIES: Int = 100663433

const val CLUSCTL_NETINTERFACE_GET_COMMON_PROPERTY_FMTS: Int = 100663397

const val CLUSCTL_NETINTERFACE_GET_PRIVATE_PROPERTY_FMTS: Int = 100663437

typealias CLUSCTL_NETWORK_CODES = Int

const val CLUSCTL_NETWORK_UNKNOWN: Int = 83886080

const val CLUSCTL_NETWORK_GET_CHARACTERISTICS: Int = 83886085

const val CLUSCTL_NETWORK_GET_FLAGS: Int = 83886089

const val CLUSCTL_NETWORK_GET_NAME: Int = 83886121

const val CLUSCTL_NETWORK_GET_ID: Int = 83886137

const val CLUSCTL_NETWORK_ENUM_COMMON_PROPERTIES: Int = 83886161

const val CLUSCTL_NETWORK_GET_RO_COMMON_PROPERTIES: Int = 83886165

const val CLUSCTL_NETWORK_GET_COMMON_PROPERTIES: Int = 83886169

const val CLUSCTL_NETWORK_SET_COMMON_PROPERTIES: Int = 88080478

const val CLUSCTL_NETWORK_VALIDATE_COMMON_PROPERTIES: Int = 83886177

const val CLUSCTL_NETWORK_ENUM_PRIVATE_PROPERTIES: Int = 83886201

const val CLUSCTL_NETWORK_GET_RO_PRIVATE_PROPERTIES: Int = 83886205

const val CLUSCTL_NETWORK_GET_PRIVATE_PROPERTIES: Int = 83886209

const val CLUSCTL_NETWORK_SET_PRIVATE_PROPERTIES: Int = 88080518

const val CLUSCTL_NETWORK_VALIDATE_PRIVATE_PROPERTIES: Int = 83886217

const val CLUSCTL_NETWORK_GET_COMMON_PROPERTY_FMTS: Int = 83886181

const val CLUSCTL_NETWORK_GET_PRIVATE_PROPERTY_FMTS: Int = 83886221

typealias CLUSCTL_NODE_CODES = Int

const val CLUSCTL_NODE_UNKNOWN: Int = 67108864

const val CLUSCTL_NODE_GET_CHARACTERISTICS: Int = 67108869

const val CLUSCTL_NODE_GET_FLAGS: Int = 67108873

const val CLUSCTL_NODE_GET_NAME: Int = 67108905

const val CLUSCTL_NODE_GET_ID: Int = 67108921

const val CLUSCTL_NODE_ENUM_COMMON_PROPERTIES: Int = 67108945

const val CLUSCTL_NODE_GET_RO_COMMON_PROPERTIES: Int = 67108949

const val CLUSCTL_NODE_GET_COMMON_PROPERTIES: Int = 67108953

const val CLUSCTL_NODE_SET_COMMON_PROPERTIES: Int = 71303262

const val CLUSCTL_NODE_VALIDATE_COMMON_PROPERTIES: Int = 67108961

const val CLUSCTL_NODE_ENUM_PRIVATE_PROPERTIES: Int = 67108985

const val CLUSCTL_NODE_GET_RO_PRIVATE_PROPERTIES: Int = 67108989

const val CLUSCTL_NODE_GET_PRIVATE_PROPERTIES: Int = 67108993

const val CLUSCTL_NODE_SET_PRIVATE_PROPERTIES: Int = 71303302

const val CLUSCTL_NODE_VALIDATE_PRIVATE_PROPERTIES: Int = 67109001

const val CLUSCTL_NODE_GET_COMMON_PROPERTY_FMTS: Int = 67108965

const val CLUSCTL_NODE_GET_PRIVATE_PROPERTY_FMTS: Int = 67109005

const val CLUSCTL_NODE_GET_CLUSTER_SERVICE_ACCOUNT_NAME: Int = 67108929

const val CLUSCTL_NODE_GET_STUCK_NODES: Int = 67109565

const val CLUSCTL_NODE_INJECT_GEM_FAULT: Int = 67109569

const val CLUSCTL_NODE_INTRODUCE_GEM_REPAIR_DELAY: Int = 67109573

const val CLUSCTL_NODE_SEND_DUMMY_GEM_MESSAGES: Int = 67109577

const val CLUSCTL_NODE_BLOCK_GEM_SEND_RECV: Int = 67109581

const val CLUSCTL_NODE_GET_GEMID_VECTOR: Int = 67109585

typealias CLUSCTL_RESOURCE_CODES = Int

const val CLUSCTL_RESOURCE_UNKNOWN: Int = 16777216

const val CLUSCTL_RESOURCE_GET_CHARACTERISTICS: Int = 16777221

const val CLUSCTL_RESOURCE_GET_FLAGS: Int = 16777225

const val CLUSCTL_RESOURCE_GET_CLASS_INFO: Int = 16777229

const val CLUSCTL_RESOURCE_GET_REQUIRED_DEPENDENCIES: Int = 16777233

const val CLUSCTL_RESOURCE_GET_NAME: Int = 16777257

const val CLUSCTL_RESOURCE_GET_ID: Int = 16777273

const val CLUSCTL_RESOURCE_GET_RESOURCE_TYPE: Int = 16777261

const val CLUSCTL_RESOURCE_ENUM_COMMON_PROPERTIES: Int = 16777297

const val CLUSCTL_RESOURCE_GET_RO_COMMON_PROPERTIES: Int = 16777301

const val CLUSCTL_RESOURCE_GET_COMMON_PROPERTIES: Int = 16777305

const val CLUSCTL_RESOURCE_SET_COMMON_PROPERTIES: Int = 20971614

const val CLUSCTL_RESOURCE_VALIDATE_COMMON_PROPERTIES: Int = 16777313

const val CLUSCTL_RESOURCE_GET_COMMON_PROPERTY_FMTS: Int = 16777317

const val CLUSCTL_RESOURCE_ENUM_PRIVATE_PROPERTIES: Int = 16777337

const val CLUSCTL_RESOURCE_GET_RO_PRIVATE_PROPERTIES: Int = 16777341

const val CLUSCTL_RESOURCE_GET_PRIVATE_PROPERTIES: Int = 16777345

const val CLUSCTL_RESOURCE_SET_PRIVATE_PROPERTIES: Int = 20971654

const val CLUSCTL_RESOURCE_VALIDATE_PRIVATE_PROPERTIES: Int = 16777353

const val CLUSCTL_RESOURCE_GET_PRIVATE_PROPERTY_FMTS: Int = 16777357

const val CLUSCTL_RESOURCE_ADD_REGISTRY_CHECKPOINT: Int = 20971682

const val CLUSCTL_RESOURCE_DELETE_REGISTRY_CHECKPOINT: Int = 20971686

const val CLUSCTL_RESOURCE_GET_REGISTRY_CHECKPOINTS: Int = 16777385

const val CLUSCTL_RESOURCE_ADD_CRYPTO_CHECKPOINT: Int = 20971694

const val CLUSCTL_RESOURCE_DELETE_CRYPTO_CHECKPOINT: Int = 20971698

const val CLUSCTL_RESOURCE_ADD_CRYPTO_CHECKPOINT_EX: Int = 20972246

const val CLUSCTL_RESOURCE_GET_CRYPTO_CHECKPOINTS: Int = 16777397

const val CLUSCTL_RESOURCE_GET_LOADBAL_PROCESS_LIST: Int = 16777417

const val CLUSCTL_RESOURCE_GET_NETWORK_NAME: Int = 16777577

const val CLUSCTL_RESOURCE_NETNAME_GET_VIRTUAL_SERVER_TOKEN: Int = 16777581

const val CLUSCTL_RESOURCE_NETNAME_SET_PWD_INFO: Int = 16777594

const val CLUSCTL_RESOURCE_NETNAME_SET_PWD_INFOEX: Int = 16778010

const val CLUSCTL_RESOURCE_NETNAME_DELETE_CO: Int = 16777598

const val CLUSCTL_RESOURCE_NETNAME_VALIDATE_VCO: Int = 16777601

const val CLUSCTL_RESOURCE_NETNAME_RESET_VCO: Int = 16777605

const val CLUSCTL_RESOURCE_NETNAME_REPAIR_VCO: Int = 16777613

const val CLUSCTL_RESOURCE_NETNAME_REGISTER_DNS_RECORDS: Int = 16777586

const val CLUSCTL_RESOURCE_GET_DNS_NAME: Int = 16777589

const val CLUSCTL_RESOURCE_STORAGE_GET_DISK_INFO: Int = 16777617

const val CLUSCTL_RESOURCE_STORAGE_GET_DISK_NUMBER_INFO: Int = 16777633

const val CLUSCTL_RESOURCE_STORAGE_IS_PATH_VALID: Int = 16777625

const val CLUSCTL_RESOURCE_QUERY_DELETE: Int = 16777657

const val CLUSCTL_RESOURCE_UPGRADE_DLL: Int = 20971706

const val CLUSCTL_RESOURCE_IPADDRESS_RENEW_LEASE: Int = 20971966

const val CLUSCTL_RESOURCE_IPADDRESS_RELEASE_LEASE: Int = 20971970

const val CLUSCTL_RESOURCE_ADD_REGISTRY_CHECKPOINT_64BIT: Int = 20971710

const val CLUSCTL_RESOURCE_ADD_REGISTRY_CHECKPOINT_32BIT: Int = 20971714

const val CLUSCTL_RESOURCE_QUERY_MAINTENANCE_MODE: Int = 16777697

const val CLUSCTL_RESOURCE_SET_MAINTENANCE_MODE: Int = 20972006

const val CLUSCTL_RESOURCE_STORAGE_SET_DRIVELETTER: Int = 20972010

const val CLUSCTL_RESOURCE_STORAGE_GET_DISK_INFO_EX: Int = 16777713

const val CLUSCTL_RESOURCE_STORAGE_GET_DISK_INFO_EX2: Int = 16777721

const val CLUSCTL_RESOURCE_STORAGE_GET_MOUNTPOINTS: Int = 16777745

const val CLUSCTL_RESOURCE_STORAGE_GET_DIRTY: Int = 16777753

const val CLUSCTL_RESOURCE_STORAGE_GET_SHARED_VOLUME_INFO: Int = 16777765

const val CLUSCTL_RESOURCE_SET_CSV_MAINTENANCE_MODE: Int = 20972182

const val CLUSCTL_RESOURCE_ENABLE_SHARED_VOLUME_DIRECTIO: Int = 20972170

const val CLUSCTL_RESOURCE_DISABLE_SHARED_VOLUME_DIRECTIO: Int = 20972174

const val CLUSCTL_RESOURCE_SET_SHARED_VOLUME_BACKUP_MODE: Int = 20972186

const val CLUSCTL_RESOURCE_STORAGE_GET_SHARED_VOLUME_PARTITION_NAMES: Int = 16777885

const val CLUSCTL_RESOURCE_GET_FAILURE_INFO: Int = 16777241

const val CLUSCTL_RESOURCE_STORAGE_GET_DISKID: Int = 16777733

const val CLUSCTL_RESOURCE_STORAGE_GET_SHARED_VOLUME_STATES: Int = 20972194

const val CLUSCTL_RESOURCE_STORAGE_IS_SHARED_VOLUME: Int = 16777893

const val CLUSCTL_RESOURCE_IS_QUORUM_BLOCKED: Int = 16777905

const val CLUSCTL_RESOURCE_POOL_GET_DRIVE_INFO: Int = 16777909

const val CLUSCTL_RESOURCE_RLUA_GET_VIRTUAL_SERVER_TOKEN: Int = 16777581

const val CLUSCTL_RESOURCE_RLUA_SET_PWD_INFO: Int = 16777594

const val CLUSCTL_RESOURCE_RLUA_SET_PWD_INFOEX: Int = 16778010

const val CLUSCTL_RESOURCE_RLUA_GET_PWD: Int = 16778018

const val CLUSCTL_RESOURCE_DELETE: Int = 22020102

const val CLUSCTL_RESOURCE_UNDELETE: Int = 22020230

const val CLUSCTL_RESOURCE_INSTALL_NODE: Int = 22020106

const val CLUSCTL_RESOURCE_EVICT_NODE: Int = 22020110

const val CLUSCTL_RESOURCE_ADD_DEPENDENCY: Int = 22020114

const val CLUSCTL_RESOURCE_REMOVE_DEPENDENCY: Int = 22020118

const val CLUSCTL_RESOURCE_ADD_OWNER: Int = 22020122

const val CLUSCTL_RESOURCE_REMOVE_OWNER: Int = 22020126

const val CLUSCTL_RESOURCE_SET_NAME: Int = 22020134

const val CLUSCTL_RESOURCE_CLUSTER_NAME_CHANGED: Int = 22020138

const val CLUSCTL_RESOURCE_CLUSTER_VERSION_CHANGED: Int = 22020142

const val CLUSCTL_RESOURCE_FORCE_QUORUM: Int = 22020166

const val CLUSCTL_RESOURCE_INITIALIZE: Int = 22020170

const val CLUSCTL_RESOURCE_STATE_CHANGE_REASON: Int = 22020174

const val CLUSCTL_RESOURCE_PROVIDER_STATE_CHANGE: Int = 22020178

const val CLUSCTL_RESOURCE_LEAVING_GROUP: Int = 22020182

const val CLUSCTL_RESOURCE_JOINING_GROUP: Int = 22020186

const val CLUSCTL_RESOURCE_FSWITNESS_GET_EPOCH_INFO: Int = 17825885

const val CLUSCTL_RESOURCE_FSWITNESS_SET_EPOCH_INFO: Int = 22020194

const val CLUSCTL_RESOURCE_FSWITNESS_RELEASE_LOCK: Int = 22020198

const val CLUSCTL_RESOURCE_NETNAME_CREDS_NOTIFYCAM: Int = 22020202

const val CLUSCTL_RESOURCE_GET_OPERATION_CONTEXT: Int = 17834217

const val CLUSCTL_RESOURCE_RW_MODIFY_NOOP: Int = 20972206

const val CLUSCTL_RESOURCE_NOTIFY_QUORUM_STATUS: Int = 22020222

const val CLUSCTL_RESOURCE_NOTIFY_OWNER_CHANGE: Int = 22028578

const val CLUSCTL_RESOURCE_VALIDATE_CHANGE_GROUP: Int = 17834277

const val CLUSCTL_RESOURCE_STORAGE_RENAME_SHARED_VOLUME: Int = 16788950

const val CLUSCTL_RESOURCE_STORAGE_RENAME_SHARED_VOLUME_GUID: Int = 16788954

const val CLUSCTL_CLOUD_WITNESS_RESOURCE_UPDATE_TOKEN: Int = 20979942

const val CLUSCTL_CLOUD_WITNESS_RESOURCE_UPDATE_KEY: Int = 20979958

const val CLUSCTL_RESOURCE_PREPARE_UPGRADE: Int = 20979946

const val CLUSCTL_RESOURCE_UPGRADE_COMPLETED: Int = 20979950

const val CLUSCTL_RESOURCE_GET_STATE_CHANGE_TIME: Int = 16788829

const val CLUSCTL_RESOURCE_GET_INFRASTRUCTURE_SOFS_BUFFER: Int = 16788873

const val CLUSCTL_RESOURCE_SET_INFRASTRUCTURE_SOFS_BUFFER: Int = 20983182

const val CLUSCTL_RESOURCE_SCALEOUT_COMMAND: Int = 20983190

const val CLUSCTL_RESOURCE_SCALEOUT_CONTROL: Int = 20983194

const val CLUSCTL_RESOURCE_SCALEOUT_GET_CLUSTERS: Int = 20983197

const val CLUSCTL_RESOURCE_CHECK_DRAIN_VETO: Int = 17834285

const val CLUSCTL_RESOURCE_NOTIFY_DRAIN_COMPLETE: Int = 17834289

const val CLUSCTL_RESOURCE_GET_NODES_IN_FD: Int = 16788961

class CLUSCTL_RESOURCE_STATE_CHANGE_REASON_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var eReason: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias CLUSCTL_RESOURCE_TYPE_CODES = Int

const val CLUSCTL_RESOURCE_TYPE_UNKNOWN: Int = 33554432

const val CLUSCTL_RESOURCE_TYPE_GET_CHARACTERISTICS: Int = 33554437

const val CLUSCTL_RESOURCE_TYPE_GET_FLAGS: Int = 33554441

const val CLUSCTL_RESOURCE_TYPE_GET_CLASS_INFO: Int = 33554445

const val CLUSCTL_RESOURCE_TYPE_GET_REQUIRED_DEPENDENCIES: Int = 33554449

const val CLUSCTL_RESOURCE_TYPE_GET_ARB_TIMEOUT: Int = 33554453

const val CLUSCTL_RESOURCE_TYPE_ENUM_COMMON_PROPERTIES: Int = 33554513

const val CLUSCTL_RESOURCE_TYPE_GET_RO_COMMON_PROPERTIES: Int = 33554517

const val CLUSCTL_RESOURCE_TYPE_GET_COMMON_PROPERTIES: Int = 33554521

const val CLUSCTL_RESOURCE_TYPE_VALIDATE_COMMON_PROPERTIES: Int = 33554529

const val CLUSCTL_RESOURCE_TYPE_SET_COMMON_PROPERTIES: Int = 37748830

const val CLUSCTL_RESOURCE_TYPE_GET_COMMON_PROPERTY_FMTS: Int = 33554533

const val CLUSCTL_RESOURCE_TYPE_GET_COMMON_RESOURCE_PROPERTY_FMTS: Int = 33554537

const val CLUSCTL_RESOURCE_TYPE_ENUM_PRIVATE_PROPERTIES: Int = 33554553

const val CLUSCTL_RESOURCE_TYPE_GET_RO_PRIVATE_PROPERTIES: Int = 33554557

const val CLUSCTL_RESOURCE_TYPE_GET_PRIVATE_PROPERTIES: Int = 33554561

const val CLUSCTL_RESOURCE_TYPE_SET_PRIVATE_PROPERTIES: Int = 37748870

const val CLUSCTL_RESOURCE_TYPE_VALIDATE_PRIVATE_PROPERTIES: Int = 33554569

const val CLUSCTL_RESOURCE_TYPE_GET_PRIVATE_PROPERTY_FMTS: Int = 33554573

const val CLUSCTL_RESOURCE_TYPE_GET_PRIVATE_RESOURCE_PROPERTY_FMTS: Int = 33554577

const val CLUSCTL_RESOURCE_TYPE_GET_REGISTRY_CHECKPOINTS: Int = 33554601

const val CLUSCTL_RESOURCE_TYPE_GET_CRYPTO_CHECKPOINTS: Int = 33554613

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS: Int = 33554837

const val CLUSCTL_RESOURCE_TYPE_STORAGE_SYNC_CLUSDISK_DB: Int = 37749150

const val CLUSCTL_RESOURCE_TYPE_NETNAME_VALIDATE_NETNAME: Int = 33554997

const val CLUSCTL_RESOURCE_TYPE_NETNAME_GET_OU_FOR_VCO: Int = 37749358

const val CLUSCTL_RESOURCE_TYPE_GEN_APP_VALIDATE_PATH: Int = 33554993

const val CLUSCTL_RESOURCE_TYPE_GEN_APP_VALIDATE_DIRECTORY: Int = 33555001

const val CLUSCTL_RESOURCE_TYPE_GEN_SCRIPT_VALIDATE_PATH: Int = 33554993

const val CLUSCTL_RESOURCE_TYPE_QUERY_DELETE: Int = 33554873

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_DRIVELETTERS: Int = 33554925

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS_EX: Int = 33554933

const val CLUSCTL_RESOURCE_TYPE_STORAGE_REMAP_DRIVELETTER: Int = 33554945

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_DISKID: Int = 33554949

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_RESOURCEID: Int = 33554989

const val CLUSCTL_RESOURCE_TYPE_STORAGE_IS_CLUSTERABLE: Int = 33554953

const val CLUSCTL_RESOURCE_TYPE_STORAGE_REMOVE_VM_OWNERSHIP: Int = 37749262

const val CLUSCTL_RESOURCE_TYPE_STORAGE_IS_CSV_FILE: Int = 16777769

const val CLUSCTL_RESOURCE_TYPE_WITNESS_VALIDATE_PATH: Int = 33554993

const val CLUSCTL_RESOURCE_TYPE_INSTALL_NODE: Int = 38797322

const val CLUSCTL_RESOURCE_TYPE_EVICT_NODE: Int = 38797326

const val CLUSCTL_RESOURCE_TYPE_CLUSTER_VERSION_CHANGED: Int = 38797358

const val CLUSCTL_RESOURCE_TYPE_FIXUP_ON_UPGRADE: Int = 38797362

const val CLUSCTL_RESOURCE_TYPE_STARTING_PHASE1: Int = 38797366

const val CLUSCTL_RESOURCE_TYPE_STARTING_PHASE2: Int = 38797370

const val CLUSCTL_RESOURCE_TYPE_HOLD_IO: Int = 38797374

const val CLUSCTL_RESOURCE_TYPE_RESUME_IO: Int = 38797378

const val CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS_EX2_INT: Int = 33562593

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_ELIGIBLE_LOGDISKS: Int = 33562953

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_ELIGIBLE_TARGET_DATADISKS: Int = 33562957

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_ELIGIBLE_SOURCE_DATADISKS: Int = 33562961

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_REPLICATED_DISKS: Int = 33562965

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_REPLICA_VOLUMES: Int = 33562969

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_LOG_VOLUME: Int = 33562973

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_RESOURCE_GROUP: Int = 33562977

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_REPLICATED_PARTITION_INFO: Int = 33562981

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_GET_LOG_INFO: Int = 33562949

const val CLUSCTL_RESOURCE_TYPE_REPLICATION_ADD_REPLICATION_GROUP: Int = 33562946

const val CLUSCTL_CLOUD_WITNESS_RESOURCE_TYPE_VALIDATE_CREDENTIALS: Int = 33562849

const val CLUSCTL_CLOUD_WITNESS_RESOURCE_TYPE_VALIDATE_CREDENTIALS_WITH_KEY: Int = 33562865

const val CLUSCTL_RESOURCE_TYPE_PREPARE_UPGRADE: Int = 37757162

const val CLUSCTL_RESOURCE_TYPE_UPGRADE_COMPLETED: Int = 37757166

const val CLUSCTL_RESOURCE_TYPE_NOTIFY_MONITOR_SHUTTING_DOWN: Int = 34603137

const val CLUSCTL_RESOURCE_TYPE_CHECK_DRAIN_VETO: Int = 34611501

const val CLUSCTL_RESOURCE_TYPE_NOTIFY_DRAIN_COMPLETE: Int = 34611505

class CLUSCTL_RESOURCE_TYPE_STORAGE_GET_AVAILABLE_DISKS_EX2_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidPoolFilter: GUID get() = memberAt(4L)
}

typealias CLUSGROUP_TYPE = Int

const val ClusGroupTypeCoreCluster: Int = 1

const val ClusGroupTypeAvailableStorage: Int = 2

const val ClusGroupTypeTemporary: Int = 3

const val ClusGroupTypeSharedVolume: Int = 4

const val ClusGroupTypeStoragePool: Int = 5

const val ClusGroupTypeFileServer: Int = 100

const val ClusGroupTypePrintServer: Int = 101

const val ClusGroupTypeDhcpServer: Int = 102

const val ClusGroupTypeDtc: Int = 103

const val ClusGroupTypeMsmq: Int = 104

const val ClusGroupTypeWins: Int = 105

const val ClusGroupTypeStandAloneDfs: Int = 106

const val ClusGroupTypeGenericApplication: Int = 107

const val ClusGroupTypeGenericService: Int = 108

const val ClusGroupTypeGenericScript: Int = 109

const val ClusGroupTypeIScsiNameService: Int = 110

const val ClusGroupTypeVirtualMachine: Int = 111

const val ClusGroupTypeTsSessionBroker: Int = 112

const val ClusGroupTypeIScsiTarget: Int = 113

const val ClusGroupTypeScaleoutFileServer: Int = 114

const val ClusGroupTypeVMReplicaBroker: Int = 115

const val ClusGroupTypeTaskScheduler: Int = 116

const val ClusGroupTypeClusterUpdateAgent: Int = 117

const val ClusGroupTypeScaleoutCluster: Int = 118

const val ClusGroupTypeStorageReplica: Int = 119

const val ClusGroupTypeVMReplicaCoordinator: Int = 120

const val ClusGroupTypeCrossClusterOrchestrator: Int = 121

const val ClusGroupTypeInfrastructureFileServer: Int = 122

const val ClusGroupTypeCoreSddc: Int = 123

const val ClusGroupTypeUserManager: Int = 124

const val ClusGroupTypeKeyValueStoreManager: Int = 125

const val ClusGroupTypeHcsVirtualMachine: Int = 126

const val ClusGroupTypeMetaVirtualMachine: Int = 127

const val ClusGroupTypeUnknown: Int = 9999

class CLUSPROP_BINARY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val rgb: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CLUSPROP_BUFFER_HELPER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pw: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pdw: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var psz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pSyntax: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pBinaryValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pWordValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pDwordValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pLongValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pULargeIntegerValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pLargeIntegerValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pStringValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pMultiSzValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pResourceClassValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pResourceClassInfoValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pDiskSignatureValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pScsiAddressValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pDiskNumberValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPartitionInfoValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pRequiredDependencyValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPartitionInfoValueEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPartitionInfoValueEx2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pFileTimeValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class CLUSPROP_DWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    var dw: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CLUSPROP_FILETIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val ft: platform.windows.FILETIME get() = memberAt(8L)
}

class CLUSPROP_FTSET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val Base2: CLUS_FTSET_INFO get() = memberAt(8L)
}

typealias CLUSPROP_IPADDR_ENABLENETBIOS = Int

const val CLUSPROP_IPADDR_ENABLENETBIOS_DISABLED: Int = 0

const val CLUSPROP_IPADDR_ENABLENETBIOS_ENABLED: Int = 1

const val CLUSPROP_IPADDR_ENABLENETBIOS_TRACK_NIC: Int = 2

class CLUSPROP_LARGE_INTEGER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    var li: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class CLUSPROP_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var nPropertyCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PropertyName: CLUSPROP_SZ get() = memberAt(4L)
}

class CLUSPROP_LONG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    var l: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CLUSPROP_PARTITION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1128, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val Base2: CLUS_PARTITION_INFO get() = memberAt(8L)
}

class CLUSPROP_PARTITION_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1168, 8)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val Base2: CLUS_PARTITION_INFO_EX get() = memberAt(8L)
}

class CLUSPROP_PARTITION_INFO_EX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1712, 8)

    val Base: CLUSPROP_PARTITION_INFO_EX get() = memberAt(0L)
    val Base2: CLUS_PARTITION_INFO_EX2 get() = memberAt(1168L)
}

typealias CLUSPROP_PIFLAGS = Int

const val CLUSPROP_PIFLAG_STICKY: Int = 1

const val CLUSPROP_PIFLAG_REMOVABLE: Int = 2

const val CLUSPROP_PIFLAG_USABLE: Int = 4

const val CLUSPROP_PIFLAG_DEFAULT_QUORUM: Int = 8

const val CLUSPROP_PIFLAG_USABLE_FOR_CSV: Int = 16

const val CLUSPROP_PIFLAG_ENCRYPTION_ENABLED: Int = 32

const val CLUSPROP_PIFLAG_RAW: Int = 64

const val CLUSPROP_PIFLAG_UNKNOWN: Int = -2147483648

class CLUSPROP_REQUIRED_DEPENDENCY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Value: CLUSPROP_VALUE get() = memberAt(0L)
    val ResClass: CLUSPROP_RESOURCE_CLASS get() = memberAt(0L)
    val ResTypeName: CLUSPROP_SZ get() = memberAt(0L)
}

class CLUSPROP_RESOURCE_CLASS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    var rc: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CLUSPROP_RESOURCE_CLASS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val Base2: CLUS_RESOURCE_CLASS_INFO get() = memberAt(8L)
}

class CLUSPROP_SCSI_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val Base2: CLUS_SCSI_ADDRESS get() = memberAt(8L)
}

class CLUSPROP_SECURITY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(20, 4)

        val sd: windows.win32.security.SECURITY_DESCRIPTOR_RELATIVE get() = memberAt(0L)
        val rgbSecurityDescriptor: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CLUSPROP_SYNTAX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        var wFormat: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var wType: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
    }

    var dw: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class CLUSPROP_SZ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    val sz: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class CLUSPROP_ULARGE_INTEGER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    var li: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class CLUSPROP_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Syntax: CLUSPROP_SYNTAX get() = memberAt(0L)
    var cbLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CLUSPROP_WORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Base: CLUSPROP_VALUE get() = memberAt(0L)
    var w: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

typealias CLUSTERSET_OBJECT_TYPE = Int

const val CLUSTERSET_OBJECT_TYPE_NONE: Int = 0

const val CLUSTERSET_OBJECT_TYPE_MEMBER: Int = 1

const val CLUSTERSET_OBJECT_TYPE_WORKLOAD: Int = 2

const val CLUSTERSET_OBJECT_TYPE_DATABASE: Int = 3

class CLUSTERVERSIONINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    var dwVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var BuildNumber: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val szVendorId: CPointer<UShortVar> get() = arrayMemberAt(10L)
    val szCSDVersion: CPointer<UShortVar> get() = arrayMemberAt(138L)
    var dwClusterHighestVersion: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var dwClusterLowestVersion: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
}

class CLUSTERVERSIONINFO_NT4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    var dwVersionInfoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MajorVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var MinorVersion: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var BuildNumber: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val szVendorId: CPointer<UShortVar> get() = arrayMemberAt(10L)
    val szCSDVersion: CPointer<UShortVar> get() = arrayMemberAt(138L)
}

class CLUSTER_AVAILABILITY_SET_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwUpdateDomains: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFaultDomains: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bReserveSpareNode: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class CLUSTER_BATCH_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Command: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wzName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias CLUSTER_CHANGE = Int

const val CLUSTER_CHANGE_NODE_STATE: Int = 1

const val CLUSTER_CHANGE_NODE_DELETED: Int = 2

const val CLUSTER_CHANGE_NODE_ADDED: Int = 4

const val CLUSTER_CHANGE_NODE_PROPERTY: Int = 8

const val CLUSTER_CHANGE_REGISTRY_NAME: Int = 16

const val CLUSTER_CHANGE_REGISTRY_ATTRIBUTES: Int = 32

const val CLUSTER_CHANGE_REGISTRY_VALUE: Int = 64

const val CLUSTER_CHANGE_REGISTRY_SUBTREE: Int = 128

const val CLUSTER_CHANGE_RESOURCE_STATE: Int = 256

const val CLUSTER_CHANGE_RESOURCE_DELETED: Int = 512

const val CLUSTER_CHANGE_RESOURCE_ADDED: Int = 1024

const val CLUSTER_CHANGE_RESOURCE_PROPERTY: Int = 2048

const val CLUSTER_CHANGE_GROUP_STATE: Int = 4096

const val CLUSTER_CHANGE_GROUP_DELETED: Int = 8192

const val CLUSTER_CHANGE_GROUP_ADDED: Int = 16384

const val CLUSTER_CHANGE_GROUP_PROPERTY: Int = 32768

const val CLUSTER_CHANGE_RESOURCE_TYPE_DELETED: Int = 65536

const val CLUSTER_CHANGE_RESOURCE_TYPE_ADDED: Int = 131072

const val CLUSTER_CHANGE_RESOURCE_TYPE_PROPERTY: Int = 262144

const val CLUSTER_CHANGE_CLUSTER_RECONNECT: Int = 524288

const val CLUSTER_CHANGE_NETWORK_STATE: Int = 1048576

const val CLUSTER_CHANGE_NETWORK_DELETED: Int = 2097152

const val CLUSTER_CHANGE_NETWORK_ADDED: Int = 4194304

const val CLUSTER_CHANGE_NETWORK_PROPERTY: Int = 8388608

const val CLUSTER_CHANGE_NETINTERFACE_STATE: Int = 16777216

const val CLUSTER_CHANGE_NETINTERFACE_DELETED: Int = 33554432

const val CLUSTER_CHANGE_NETINTERFACE_ADDED: Int = 67108864

const val CLUSTER_CHANGE_NETINTERFACE_PROPERTY: Int = 134217728

const val CLUSTER_CHANGE_QUORUM_STATE: Int = 268435456

const val CLUSTER_CHANGE_CLUSTER_STATE: Int = 536870912

const val CLUSTER_CHANGE_CLUSTER_PROPERTY: Int = 1073741824

const val CLUSTER_CHANGE_HANDLE_CLOSE: Int = -2147483648

const val CLUSTER_CHANGE_ALL: Int = -1

typealias CLUSTER_CHANGE_CLUSTER_V2 = Int

const val CLUSTER_CHANGE_CLUSTER_RECONNECT_V2: Int = 1

const val CLUSTER_CHANGE_CLUSTER_STATE_V2: Int = 2

const val CLUSTER_CHANGE_CLUSTER_GROUP_ADDED_V2: Int = 4

const val CLUSTER_CHANGE_CLUSTER_HANDLE_CLOSE_V2: Int = 8

const val CLUSTER_CHANGE_CLUSTER_NETWORK_ADDED_V2: Int = 16

const val CLUSTER_CHANGE_CLUSTER_NODE_ADDED_V2: Int = 32

const val CLUSTER_CHANGE_CLUSTER_RESOURCE_TYPE_ADDED_V2: Int = 64

const val CLUSTER_CHANGE_CLUSTER_COMMON_PROPERTY_V2: Int = 128

const val CLUSTER_CHANGE_CLUSTER_PRIVATE_PROPERTY_V2: Int = 256

const val CLUSTER_CHANGE_CLUSTER_LOST_NOTIFICATIONS_V2: Int = 512

const val CLUSTER_CHANGE_CLUSTER_RENAME_V2: Int = 1024

const val CLUSTER_CHANGE_CLUSTER_MEMBERSHIP_V2: Int = 2048

const val CLUSTER_CHANGE_CLUSTER_UPGRADED_V2: Int = 4096

const val CLUSTER_CHANGE_CLUSTER_ALL_V2: Int = 8191

typealias CLUSTER_CHANGE_GROUPSET_V2 = Int

const val CLUSTER_CHANGE_GROUPSET_DELETED_v2: Int = 1

const val CLUSTER_CHANGE_GROUPSET_COMMON_PROPERTY_V2: Int = 2

const val CLUSTER_CHANGE_GROUPSET_PRIVATE_PROPERTY_V2: Int = 4

const val CLUSTER_CHANGE_GROUPSET_STATE_V2: Int = 8

const val CLUSTER_CHANGE_GROUPSET_GROUP_ADDED: Int = 16

const val CLUSTER_CHANGE_GROUPSET_GROUP_REMOVED: Int = 32

const val CLUSTER_CHANGE_GROUPSET_DEPENDENCIES_V2: Int = 64

const val CLUSTER_CHANGE_GROUPSET_DEPENDENTS_V2: Int = 128

const val CLUSTER_CHANGE_GROUPSET_HANDLE_CLOSE_v2: Int = 256

const val CLUSTER_CHANGE_GROUPSET_ALL_V2: Int = 511

typealias CLUSTER_CHANGE_GROUP_V2 = Int

const val CLUSTER_CHANGE_GROUP_DELETED_V2: Int = 1

const val CLUSTER_CHANGE_GROUP_COMMON_PROPERTY_V2: Int = 2

const val CLUSTER_CHANGE_GROUP_PRIVATE_PROPERTY_V2: Int = 4

const val CLUSTER_CHANGE_GROUP_STATE_V2: Int = 8

const val CLUSTER_CHANGE_GROUP_OWNER_NODE_V2: Int = 16

const val CLUSTER_CHANGE_GROUP_PREFERRED_OWNERS_V2: Int = 32

const val CLUSTER_CHANGE_GROUP_RESOURCE_ADDED_V2: Int = 64

const val CLUSTER_CHANGE_GROUP_RESOURCE_GAINED_V2: Int = 128

const val CLUSTER_CHANGE_GROUP_RESOURCE_LOST_V2: Int = 256

const val CLUSTER_CHANGE_GROUP_HANDLE_CLOSE_V2: Int = 512

const val CLUSTER_CHANGE_GROUP_ALL_V2: Int = 1023

typealias CLUSTER_CHANGE_NETINTERFACE_V2 = Int

const val CLUSTER_CHANGE_NETINTERFACE_DELETED_V2: Int = 1

const val CLUSTER_CHANGE_NETINTERFACE_COMMON_PROPERTY_V2: Int = 2

const val CLUSTER_CHANGE_NETINTERFACE_PRIVATE_PROPERTY_V2: Int = 4

const val CLUSTER_CHANGE_NETINTERFACE_STATE_V2: Int = 8

const val CLUSTER_CHANGE_NETINTERFACE_HANDLE_CLOSE_V2: Int = 16

const val CLUSTER_CHANGE_NETINTERFACE_ALL_V2: Int = 31

typealias CLUSTER_CHANGE_NETWORK_V2 = Int

const val CLUSTER_CHANGE_NETWORK_DELETED_V2: Int = 1

const val CLUSTER_CHANGE_NETWORK_COMMON_PROPERTY_V2: Int = 2

const val CLUSTER_CHANGE_NETWORK_PRIVATE_PROPERTY_V2: Int = 4

const val CLUSTER_CHANGE_NETWORK_STATE_V2: Int = 8

const val CLUSTER_CHANGE_NETWORK_HANDLE_CLOSE_V2: Int = 16

const val CLUSTER_CHANGE_NETWORK_ALL_V2: Int = 31

typealias CLUSTER_CHANGE_NODE_UPGRADE_PHASE_V2 = Int

const val CLUSTER_CHANGE_UPGRADE_NODE_PREPARE: Int = 1

const val CLUSTER_CHANGE_UPGRADE_NODE_COMMIT: Int = 2

const val CLUSTER_CHANGE_UPGRADE_NODE_POSTCOMMIT: Int = 4

const val CLUSTER_CHANGE_UPGRADE_ALL: Int = 7

typealias CLUSTER_CHANGE_NODE_V2 = Int

const val CLUSTER_CHANGE_NODE_NETINTERFACE_ADDED_V2: Int = 1

const val CLUSTER_CHANGE_NODE_DELETED_V2: Int = 2

const val CLUSTER_CHANGE_NODE_COMMON_PROPERTY_V2: Int = 4

const val CLUSTER_CHANGE_NODE_PRIVATE_PROPERTY_V2: Int = 8

const val CLUSTER_CHANGE_NODE_STATE_V2: Int = 16

const val CLUSTER_CHANGE_NODE_GROUP_GAINED_V2: Int = 32

const val CLUSTER_CHANGE_NODE_GROUP_LOST_V2: Int = 64

const val CLUSTER_CHANGE_NODE_HANDLE_CLOSE_V2: Int = 128

const val CLUSTER_CHANGE_NODE_ALL_V2: Int = 255

typealias CLUSTER_CHANGE_QUORUM_V2 = Int

const val CLUSTER_CHANGE_QUORUM_STATE_V2: Int = 1

const val CLUSTER_CHANGE_QUORUM_ALL_V2: Int = 1

typealias CLUSTER_CHANGE_REGISTRY_V2 = Int

const val CLUSTER_CHANGE_REGISTRY_ATTRIBUTES_V2: Int = 1

const val CLUSTER_CHANGE_REGISTRY_NAME_V2: Int = 2

const val CLUSTER_CHANGE_REGISTRY_SUBTREE_V2: Int = 4

const val CLUSTER_CHANGE_REGISTRY_VALUE_V2: Int = 8

const val CLUSTER_CHANGE_REGISTRY_HANDLE_CLOSE_V2: Int = 16

const val CLUSTER_CHANGE_REGISTRY_ALL_V2: Int = 31

typealias CLUSTER_CHANGE_RESOURCE_TYPE_V2 = Int

const val CLUSTER_CHANGE_RESOURCE_TYPE_DELETED_V2: Int = 1

const val CLUSTER_CHANGE_RESOURCE_TYPE_COMMON_PROPERTY_V2: Int = 2

const val CLUSTER_CHANGE_RESOURCE_TYPE_PRIVATE_PROPERTY_V2: Int = 4

const val CLUSTER_CHANGE_RESOURCE_TYPE_POSSIBLE_OWNERS_V2: Int = 8

const val CLUSTER_CHANGE_RESOURCE_TYPE_DLL_UPGRADED_V2: Int = 16

const val CLUSTER_RESOURCE_TYPE_SPECIFIC_V2: Int = 32

const val CLUSTER_CHANGE_RESOURCE_TYPE_ALL_V2: Int = 63

typealias CLUSTER_CHANGE_RESOURCE_V2 = Int

const val CLUSTER_CHANGE_RESOURCE_COMMON_PROPERTY_V2: Int = 1

const val CLUSTER_CHANGE_RESOURCE_PRIVATE_PROPERTY_V2: Int = 2

const val CLUSTER_CHANGE_RESOURCE_STATE_V2: Int = 4

const val CLUSTER_CHANGE_RESOURCE_OWNER_GROUP_V2: Int = 8

const val CLUSTER_CHANGE_RESOURCE_DEPENDENCIES_V2: Int = 16

const val CLUSTER_CHANGE_RESOURCE_DEPENDENTS_V2: Int = 32

const val CLUSTER_CHANGE_RESOURCE_POSSIBLE_OWNERS_V2: Int = 64

const val CLUSTER_CHANGE_RESOURCE_DELETED_V2: Int = 128

const val CLUSTER_CHANGE_RESOURCE_DLL_UPGRADED_V2: Int = 256

const val CLUSTER_CHANGE_RESOURCE_HANDLE_CLOSE_V2: Int = 512

const val CLUSTER_CHANGE_RESOURCE_TERMINAL_STATE_V2: Int = 1024

const val CLUSTER_CHANGE_RESOURCE_ALL_V2: Int = 2047

typealias CLUSTER_CHANGE_SHARED_VOLUME_V2 = Int

const val CLUSTER_CHANGE_SHARED_VOLUME_STATE_V2: Int = 1

const val CLUSTER_CHANGE_SHARED_VOLUME_ADDED_V2: Int = 2

const val CLUSTER_CHANGE_SHARED_VOLUME_REMOVED_V2: Int = 4

const val CLUSTER_CHANGE_SHARED_VOLUME_ALL_V2: Int = 7

typealias CLUSTER_CHANGE_SPACEPORT_V2 = Int

const val CLUSTER_CHANGE_SPACEPORT_CUSTOM_PNP_V2: Int = 1

typealias CLUSTER_CLOUD_TYPE = Int

const val CLUSTER_CLOUD_TYPE_NONE: Int = 0

const val CLUSTER_CLOUD_TYPE_AZURE: Int = 1

const val CLUSTER_CLOUD_TYPE_MIXED: Int = 128

const val CLUSTER_CLOUD_TYPE_UNKNOWN: Int = -1

typealias CLUSTER_CONTROL_OBJECT = Int

const val CLUS_OBJECT_INVALID: Int = 0

const val CLUS_OBJECT_RESOURCE: Int = 1

const val CLUS_OBJECT_RESOURCE_TYPE: Int = 2

const val CLUS_OBJECT_GROUP: Int = 3

const val CLUS_OBJECT_NODE: Int = 4

const val CLUS_OBJECT_NETWORK: Int = 5

const val CLUS_OBJECT_NETINTERFACE: Int = 6

const val CLUS_OBJECT_CLUSTER: Int = 7

const val CLUS_OBJECT_GROUPSET: Int = 8

const val CLUS_OBJECT_AFFINITYRULE: Int = 9

const val CLUS_OBJECT_USER: Int = 128

class CLUSTER_CREATE_GROUP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var groupType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias CLUSTER_CSV_VOLUME_FAULT_STATE = Int

const val VolumeStateNoFaults: Int = 0

const val VolumeStateNoDirectIO: Int = 1

const val VolumeStateNoAccess: Int = 2

const val VolumeStateInMaintenance: Int = 4

const val VolumeStateDismounted: Int = 8

typealias CLUSTER_ENUM = Int

const val CLUSTER_ENUM_NODE: Int = 1

const val CLUSTER_ENUM_RESTYPE: Int = 2

const val CLUSTER_ENUM_RESOURCE: Int = 4

const val CLUSTER_ENUM_GROUP: Int = 8

const val CLUSTER_ENUM_NETWORK: Int = 16

const val CLUSTER_ENUM_NETINTERFACE: Int = 32

const val CLUSTER_ENUM_CAPACITY_NODE: Int = 268435456

const val CLUSTER_ENUM_SHARED_VOLUME_GROUP: Int = 536870912

const val CLUSTER_ENUM_SHARED_VOLUME_RESOURCE: Int = 1073741824

const val CLUSTER_ENUM_INTERNAL_NETWORK: Int = -2147483648

const val CLUSTER_ENUM_ALL: Int = 63

class CLUSTER_ENUM_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbName: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias CLUSTER_GROUP_AUTOFAILBACK_TYPE = Int

const val ClusterGroupPreventFailback: Int = 0

const val ClusterGroupAllowFailback: Int = 1

const val ClusterGroupFailbackTypeCount: Int = 2

typealias CLUSTER_GROUP_ENUM = Int

const val CLUSTER_GROUP_ENUM_CONTAINS: Int = 1

const val CLUSTER_GROUP_ENUM_NODES: Int = 2

const val CLUSTER_GROUP_ENUM_ALL: Int = 3

class CLUSTER_GROUP_ENUM_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var state: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cbOwnerNode: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lpszOwnerNode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbProperties: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cbRoProperties: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pRoProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias CLUSTER_GROUP_PRIORITY = Int

const val PriorityDisabled: Int = 0

const val PriorityLow: Int = 1000

const val PriorityMedium: Int = 2000

const val PriorityHigh: Int = 3000

typealias CLUSTER_GROUP_STATE = Int

const val ClusterGroupStateUnknown: Int = -1

const val ClusterGroupOnline: Int = 0

const val ClusterGroupOffline: Int = 1

const val ClusterGroupFailed: Int = 2

const val ClusterGroupPartialOnline: Int = 3

const val ClusterGroupPending: Int = 4

class CLUSTER_HEALTH_FAULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Id: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ErrorType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrorCode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class CLUSTER_HEALTH_FAULT_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var numFaults: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var faults: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CLUSTER_IP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpszIpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwPrefixLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CLUSTER_MEMBERSHIP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var HasQuorum: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var UpnodesSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Upnodes: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias CLUSTER_MGMT_POINT_RESTYPE = Int

const val CLUSTER_MGMT_POINT_RESTYPE_AUTO: Int = 0

const val CLUSTER_MGMT_POINT_RESTYPE_SNN: Int = 1

const val CLUSTER_MGMT_POINT_RESTYPE_DNN: Int = 2

typealias CLUSTER_MGMT_POINT_TYPE = Int

const val CLUSTER_MGMT_POINT_TYPE_NONE: Int = 0

const val CLUSTER_MGMT_POINT_TYPE_CNO: Int = 1

const val CLUSTER_MGMT_POINT_TYPE_DNS_ONLY: Int = 2

const val CLUSTER_MGMT_POINT_TYPE_CNO_ONLY: Int = 3

typealias CLUSTER_NETINTERFACE_STATE = Int

const val ClusterNetInterfaceStateUnknown: Int = -1

const val ClusterNetInterfaceUnavailable: Int = 0

const val ClusterNetInterfaceFailed: Int = 1

const val ClusterNetInterfaceUnreachable: Int = 2

const val ClusterNetInterfaceUp: Int = 3

typealias CLUSTER_NETWORK_ENUM = Int

const val CLUSTER_NETWORK_ENUM_NETINTERFACES: Int = 1

const val CLUSTER_NETWORK_ENUM_ALL: Int = 1

typealias CLUSTER_NETWORK_ROLE = Int

const val ClusterNetworkRoleNone: Int = 0

const val ClusterNetworkRoleInternalUse: Int = 1

const val ClusterNetworkRoleClientAccess: Int = 2

const val ClusterNetworkRoleInternalAndClient: Int = 3

typealias CLUSTER_NETWORK_STATE = Int

const val ClusterNetworkStateUnknown: Int = -1

const val ClusterNetworkUnavailable: Int = 0

const val ClusterNetworkDown: Int = 1

const val ClusterNetworkPartitioned: Int = 2

const val ClusterNetworkUp: Int = 3

typealias CLUSTER_NODE_DRAIN_STATUS = Int

const val NodeDrainStatusNotInitiated: Int = 0

const val NodeDrainStatusInProgress: Int = 1

const val NodeDrainStatusCompleted: Int = 2

const val NodeDrainStatusFailed: Int = 3

const val ClusterNodeDrainStatusCount: Int = 4

typealias CLUSTER_NODE_ENUM = Int

const val CLUSTER_NODE_ENUM_NETINTERFACES: Int = 1

const val CLUSTER_NODE_ENUM_GROUPS: Int = 2

const val CLUSTER_NODE_ENUM_PREFERRED_GROUPS: Int = 4

const val CLUSTER_NODE_ENUM_ALL: Int = 3

typealias CLUSTER_NODE_FAILBACK_STATUS = Int

const val NodeFailbackStatusNotInitiated: Int = 0

const val NodeFailbackStatusInProgress: Int = 1

const val NodeFailbackStatusCompleted: Int = 2

const val NodeFailbackStatusFailed: Int = 3

const val ClusterNodeFailbackStatusCount: Int = 4

typealias CLUSTER_NODE_RESUME_FAILBACK_TYPE = Int

const val DoNotFailbackGroups: Int = 0

const val FailbackGroupsImmediately: Int = 1

const val FailbackGroupsPerPolicy: Int = 2

const val ClusterNodeResumeFailbackTypeCount: Int = 3

typealias CLUSTER_NODE_STATE = Int

const val ClusterNodeStateUnknown: Int = -1

const val ClusterNodeUp: Int = 0

const val ClusterNodeDown: Int = 1

const val ClusterNodePaused: Int = 2

const val ClusterNodeJoining: Int = 3

typealias CLUSTER_NODE_STATUS = Int

const val NodeStatusNormal: Int = 0

const val NodeStatusIsolated: Int = 1

const val NodeStatusQuarantined: Int = 2

const val NodeStatusDrainInProgress: Int = 4

const val NodeStatusDrainCompleted: Int = 8

const val NodeStatusDrainFailed: Int = 16

const val NodeStatusAvoidPlacement: Int = 32

const val NodeStatusMax: Int = 51

typealias CLUSTER_NOTIFICATIONS_VERSION = Int

const val CLUSTER_NOTIFICATIONS_V1: Int = 1

const val CLUSTER_NOTIFICATIONS_V2: Int = 2

typealias CLUSTER_OBJECT_TYPE = Int

const val CLUSTER_OBJECT_TYPE_NONE: Int = 0

const val CLUSTER_OBJECT_TYPE_CLUSTER: Int = 1

const val CLUSTER_OBJECT_TYPE_GROUP: Int = 2

const val CLUSTER_OBJECT_TYPE_RESOURCE: Int = 3

const val CLUSTER_OBJECT_TYPE_RESOURCE_TYPE: Int = 4

const val CLUSTER_OBJECT_TYPE_NETWORK_INTERFACE: Int = 5

const val CLUSTER_OBJECT_TYPE_NETWORK: Int = 6

const val CLUSTER_OBJECT_TYPE_NODE: Int = 7

const val CLUSTER_OBJECT_TYPE_REGISTRY: Int = 8

const val CLUSTER_OBJECT_TYPE_QUORUM: Int = 9

const val CLUSTER_OBJECT_TYPE_SHARED_VOLUME: Int = 10

const val CLUSTER_OBJECT_TYPE_GROUPSET: Int = 13

const val CLUSTER_OBJECT_TYPE_AFFINITYRULE: Int = 16

const val CLUSTER_OBJECT_TYPE_FAULTDOMAIN: Int = 17

typealias CLUSTER_PROPERTY_FORMAT = Int

const val CLUSPROP_FORMAT_UNKNOWN: Int = 0

const val CLUSPROP_FORMAT_BINARY: Int = 1

const val CLUSPROP_FORMAT_DWORD: Int = 2

const val CLUSPROP_FORMAT_SZ: Int = 3

const val CLUSPROP_FORMAT_EXPAND_SZ: Int = 4

const val CLUSPROP_FORMAT_MULTI_SZ: Int = 5

const val CLUSPROP_FORMAT_ULARGE_INTEGER: Int = 6

const val CLUSPROP_FORMAT_LONG: Int = 7

const val CLUSPROP_FORMAT_EXPANDED_SZ: Int = 8

const val CLUSPROP_FORMAT_SECURITY_DESCRIPTOR: Int = 9

const val CLUSPROP_FORMAT_LARGE_INTEGER: Int = 10

const val CLUSPROP_FORMAT_WORD: Int = 11

const val CLUSPROP_FORMAT_FILETIME: Int = 12

const val CLUSPROP_FORMAT_VALUE_LIST: Int = 13

const val CLUSPROP_FORMAT_PROPERTY_LIST: Int = 14

const val CLUSPROP_FORMAT_USER: Int = 32768

typealias CLUSTER_PROPERTY_SYNTAX = UInt

const val CLUSPROP_SYNTAX_ENDMARK: UInt = 0x0u

const val CLUSPROP_SYNTAX_NAME: UInt = 0x40003u

const val CLUSPROP_SYNTAX_RESCLASS: UInt = 0x20002u

const val CLUSPROP_SYNTAX_LIST_VALUE_SZ: UInt = 0x10003u

const val CLUSPROP_SYNTAX_LIST_VALUE_EXPAND_SZ: UInt = 0x10004u

const val CLUSPROP_SYNTAX_LIST_VALUE_DWORD: UInt = 0x10002u

const val CLUSPROP_SYNTAX_LIST_VALUE_BINARY: UInt = 0x10001u

const val CLUSPROP_SYNTAX_LIST_VALUE_MULTI_SZ: UInt = 0x10005u

const val CLUSPROP_SYNTAX_LIST_VALUE_LONG: UInt = 0x10007u

const val CLUSPROP_SYNTAX_LIST_VALUE_EXPANDED_SZ: UInt = 0x10008u

const val CLUSPROP_SYNTAX_LIST_VALUE_SECURITY_DESCRIPTOR: UInt = 0x10009u

const val CLUSPROP_SYNTAX_LIST_VALUE_LARGE_INTEGER: UInt = 0x1000au

const val CLUSPROP_SYNTAX_LIST_VALUE_ULARGE_INTEGER: UInt = 0x10006u

const val CLUSPROP_SYNTAX_LIST_VALUE_WORD: UInt = 0x1000bu

const val CLUSPROP_SYNTAX_LIST_VALUE_PROPERTY_LIST: UInt = 0x1000eu

const val CLUSPROP_SYNTAX_LIST_VALUE_FILETIME: UInt = 0x1000cu

const val CLUSPROP_SYNTAX_DISK_SIGNATURE: UInt = 0x50002u

const val CLUSPROP_SYNTAX_SCSI_ADDRESS: UInt = 0x60002u

const val CLUSPROP_SYNTAX_DISK_NUMBER: UInt = 0x70002u

const val CLUSPROP_SYNTAX_PARTITION_INFO: UInt = 0x80001u

const val CLUSPROP_SYNTAX_FTSET_INFO: UInt = 0x90001u

const val CLUSPROP_SYNTAX_DISK_SERIALNUMBER: UInt = 0xa0003u

const val CLUSPROP_SYNTAX_DISK_GUID: UInt = 0xb0003u

const val CLUSPROP_SYNTAX_DISK_SIZE: UInt = 0xc0006u

const val CLUSPROP_SYNTAX_PARTITION_INFO_EX: UInt = 0xd0001u

const val CLUSPROP_SYNTAX_PARTITION_INFO_EX2: UInt = 0xe0001u

const val CLUSPROP_SYNTAX_STORAGE_DEVICE_ID_DESCRIPTOR: UInt = 0xf0001u

typealias CLUSTER_PROPERTY_TYPE = Int

const val CLUSPROP_TYPE_UNKNOWN: Int = -1

const val CLUSPROP_TYPE_ENDMARK: Int = 0

const val CLUSPROP_TYPE_LIST_VALUE: Int = 1

const val CLUSPROP_TYPE_RESCLASS: Int = 2

const val CLUSPROP_TYPE_RESERVED1: Int = 3

const val CLUSPROP_TYPE_NAME: Int = 4

const val CLUSPROP_TYPE_SIGNATURE: Int = 5

const val CLUSPROP_TYPE_SCSI_ADDRESS: Int = 6

const val CLUSPROP_TYPE_DISK_NUMBER: Int = 7

const val CLUSPROP_TYPE_PARTITION_INFO: Int = 8

const val CLUSPROP_TYPE_FTSET_INFO: Int = 9

const val CLUSPROP_TYPE_DISK_SERIALNUMBER: Int = 10

const val CLUSPROP_TYPE_DISK_GUID: Int = 11

const val CLUSPROP_TYPE_DISK_SIZE: Int = 12

const val CLUSPROP_TYPE_PARTITION_INFO_EX: Int = 13

const val CLUSPROP_TYPE_PARTITION_INFO_EX2: Int = 14

const val CLUSPROP_TYPE_STORAGE_DEVICE_ID_DESCRIPTOR: Int = 15

const val CLUSPROP_TYPE_USER: Int = 32768

typealias CLUSTER_QUORUM_TYPE = Int

const val OperationalQuorum: Int = 0

const val ModifyQuorum: Int = 1

typealias CLUSTER_QUORUM_VALUE = Int

const val CLUSTER_QUORUM_MAINTAINED: Int = 0

const val CLUSTER_QUORUM_LOST: Int = 1

class CLUSTER_READ_BATCH_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Command: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wzSubkeyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var wzValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias CLUSTER_REG_COMMAND = Int

const val CLUSREG_COMMAND_NONE: Int = 0

const val CLUSREG_SET_VALUE: Int = 1

const val CLUSREG_CREATE_KEY: Int = 2

const val CLUSREG_DELETE_KEY: Int = 3

const val CLUSREG_DELETE_VALUE: Int = 4

const val CLUSREG_SET_KEY_SECURITY: Int = 5

const val CLUSREG_VALUE_DELETED: Int = 6

const val CLUSREG_READ_KEY: Int = 7

const val CLUSREG_READ_VALUE: Int = 8

const val CLUSREG_READ_ERROR: Int = 9

const val CLUSREG_CONTROL_COMMAND: Int = 10

const val CLUSREG_CONDITION_EXISTS: Int = 11

const val CLUSREG_CONDITION_NOT_EXISTS: Int = 12

const val CLUSREG_CONDITION_IS_EQUAL: Int = 13

const val CLUSREG_CONDITION_IS_NOT_EQUAL: Int = 14

const val CLUSREG_CONDITION_IS_GREATER_THAN: Int = 15

const val CLUSREG_CONDITION_IS_LESS_THAN: Int = 16

const val CLUSREG_CONDITION_KEY_EXISTS: Int = 17

const val CLUSREG_CONDITION_KEY_NOT_EXISTS: Int = 18

const val CLUSREG_LAST_COMMAND: Int = 19

typealias CLUSTER_RESOURCE_APPLICATION_STATE = Int

const val ClusterResourceApplicationStateUnknown: Int = 1

const val ClusterResourceApplicationOSHeartBeat: Int = 2

const val ClusterResourceApplicationReady: Int = 3

typealias CLUSTER_RESOURCE_CLASS = Int

const val CLUS_RESCLASS_UNKNOWN: Int = 0

const val CLUS_RESCLASS_STORAGE: Int = 1

const val CLUS_RESCLASS_NETWORK: Int = 2

const val CLUS_RESCLASS_USER: Int = 32768

typealias CLUSTER_RESOURCE_CREATE_FLAGS = Int

const val CLUSTER_RESOURCE_DEFAULT_MONITOR: Int = 0

const val CLUSTER_RESOURCE_SEPARATE_MONITOR: Int = 1

const val CLUSTER_RESOURCE_VALID_FLAGS: Int = 1

typealias CLUSTER_RESOURCE_EMBEDDED_FAILURE_ACTION = Int

const val ClusterResourceEmbeddedFailureActionNone: Int = 0

const val ClusterResourceEmbeddedFailureActionLogOnly: Int = 1

const val ClusterResourceEmbeddedFailureActionRecover: Int = 2

typealias CLUSTER_RESOURCE_ENUM = Int

const val CLUSTER_RESOURCE_ENUM_DEPENDS: Int = 1

const val CLUSTER_RESOURCE_ENUM_PROVIDES: Int = 2

const val CLUSTER_RESOURCE_ENUM_NODES: Int = 4

const val CLUSTER_RESOURCE_ENUM_ALL: Int = 7

class CLUSTER_RESOURCE_ENUM_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpszId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cbOwnerGroupName: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpszOwnerGroupName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbOwnerGroupId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpszOwnerGroupId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cbProperties: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cbRoProperties: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pRoProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

typealias CLUSTER_RESOURCE_RESTART_ACTION = Int

const val ClusterResourceDontRestart: Int = 0

const val ClusterResourceRestartNoNotify: Int = 1

const val ClusterResourceRestartNotify: Int = 2

const val ClusterResourceRestartActionCount: Int = 3

typealias CLUSTER_RESOURCE_STATE = Int

const val ClusterResourceStateUnknown: Int = -1

const val ClusterResourceInherited: Int = 0

const val ClusterResourceInitializing: Int = 1

const val ClusterResourceOnline: Int = 2

const val ClusterResourceOffline: Int = 3

const val ClusterResourceFailed: Int = 4

const val ClusterResourcePending: Int = 128

const val ClusterResourceOnlinePending: Int = 129

const val ClusterResourceOfflinePending: Int = 130

typealias CLUSTER_RESOURCE_STATE_CHANGE_REASON = Int

const val eResourceStateChangeReasonUnknown: Int = 0

const val eResourceStateChangeReasonMove: Int = 1

const val eResourceStateChangeReasonFailover: Int = 2

const val eResourceStateChangeReasonFailedMove: Int = 3

const val eResourceStateChangeReasonShutdown: Int = 4

const val eResourceStateChangeReasonRundown: Int = 5

typealias CLUSTER_RESOURCE_TYPE_ENUM = Int

const val CLUSTER_RESOURCE_TYPE_ENUM_NODES: Int = 1

const val CLUSTER_RESOURCE_TYPE_ENUM_RESOURCES: Int = 2

const val CLUSTER_RESOURCE_TYPE_ENUM_ALL: Int = 3

typealias CLUSTER_ROLE = Int

const val ClusterRoleDHCP: Int = 0

const val ClusterRoleDTC: Int = 1

const val ClusterRoleFileServer: Int = 2

const val ClusterRoleGenericApplication: Int = 3

const val ClusterRoleGenericScript: Int = 4

const val ClusterRoleGenericService: Int = 5

const val ClusterRoleISCSINameServer: Int = 6

const val ClusterRoleMSMQ: Int = 7

const val ClusterRoleNFS: Int = 8

const val ClusterRolePrintServer: Int = 9

const val ClusterRoleStandAloneNamespaceServer: Int = 10

const val ClusterRoleVolumeShadowCopyServiceTask: Int = 11

const val ClusterRoleWINS: Int = 12

const val ClusterRoleTaskScheduler: Int = 13

const val ClusterRoleNetworkFileSystem: Int = 14

const val ClusterRoleDFSReplicatedFolder: Int = 15

const val ClusterRoleDistributedFileSystem: Int = 16

const val ClusterRoleDistributedNetworkName: Int = 17

const val ClusterRoleFileShare: Int = 18

const val ClusterRoleFileShareWitness: Int = 19

const val ClusterRoleHardDisk: Int = 20

const val ClusterRoleIPAddress: Int = 21

const val ClusterRoleIPV6Address: Int = 22

const val ClusterRoleIPV6TunnelAddress: Int = 23

const val ClusterRoleISCSITargetServer: Int = 24

const val ClusterRoleNetworkName: Int = 25

const val ClusterRolePhysicalDisk: Int = 26

const val ClusterRoleSODAFileServer: Int = 27

const val ClusterRoleStoragePool: Int = 28

const val ClusterRoleVirtualMachine: Int = 29

const val ClusterRoleVirtualMachineConfiguration: Int = 30

const val ClusterRoleVirtualMachineReplicaBroker: Int = 31

const val ClusterRoleKeyValueStore: Int = 32

typealias CLUSTER_ROLE_STATE = Int

const val ClusterRoleUnknown: Int = -1

const val ClusterRoleClustered: Int = 0

const val ClusterRoleUnclustered: Int = 1

typealias CLUSTER_SETUP_PHASE = Int

const val ClusterSetupPhaseInitialize: Int = 1

const val ClusterSetupPhaseValidateNodeState: Int = 100

const val ClusterSetupPhaseValidateNetft: Int = 102

const val ClusterSetupPhaseValidateClusDisk: Int = 103

const val ClusterSetupPhaseConfigureClusSvc: Int = 104

const val ClusterSetupPhaseStartingClusSvc: Int = 105

const val ClusterSetupPhaseQueryClusterNameAccount: Int = 106

const val ClusterSetupPhaseValidateClusterNameAccount: Int = 107

const val ClusterSetupPhaseCreateClusterAccount: Int = 108

const val ClusterSetupPhaseConfigureClusterAccount: Int = 109

const val ClusterSetupPhaseFormingCluster: Int = 200

const val ClusterSetupPhaseAddClusterProperties: Int = 201

const val ClusterSetupPhaseCreateResourceTypes: Int = 202

const val ClusterSetupPhaseCreateGroups: Int = 203

const val ClusterSetupPhaseCreateIPAddressResources: Int = 204

const val ClusterSetupPhaseCreateNetworkName: Int = 205

const val ClusterSetupPhaseClusterGroupOnline: Int = 206

const val ClusterSetupPhaseGettingCurrentMembership: Int = 300

const val ClusterSetupPhaseAddNodeToCluster: Int = 301

const val ClusterSetupPhaseNodeUp: Int = 302

const val ClusterSetupPhaseApplyNetworkATCIntents: Int = 303

const val ClusterSetupPhaseMoveGroup: Int = 400

const val ClusterSetupPhaseDeleteGroup: Int = 401

const val ClusterSetupPhaseCleanupCOs: Int = 402

const val ClusterSetupPhaseOfflineGroup: Int = 403

const val ClusterSetupPhaseEvictNode: Int = 404

const val ClusterSetupPhaseCleanupNode: Int = 405

const val ClusterSetupPhaseCoreGroupCleanup: Int = 406

const val ClusterSetupPhaseRepairCNOAccount: Int = 500

const val ClusterSetupPhaseRepairDNSPermissions: Int = 501

const val ClusterSetupPhaseFailureCleanup: Int = 999

typealias CLUSTER_SETUP_PHASE_SEVERITY = Int

const val ClusterSetupPhaseInformational: Int = 1

const val ClusterSetupPhaseWarning: Int = 2

const val ClusterSetupPhaseFatal: Int = 3

typealias CLUSTER_SETUP_PHASE_TYPE = Int

const val ClusterSetupPhaseStart: Int = 1

const val ClusterSetupPhaseContinue: Int = 2

const val ClusterSetupPhaseEnd: Int = 3

const val ClusterSetupPhaseReport: Int = 4

class CLUSTER_SET_PASSWORD_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NodeId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SetAttempted: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var ReturnStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias CLUSTER_SHARED_VOLUME_BACKUP_STATE = Int

const val VolumeBackupNone: Int = 0

const val VolumeBackupInProgress: Int = 1

class CLUSTER_SHARED_VOLUME_RENAME_GUID_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1152, 8)

    val Base: CLUSTER_SHARED_VOLUME_RENAME_INPUT_VOLUME get() = memberAt(0L)
    val Base2: CLUSTER_SHARED_VOLUME_RENAME_INPUT_GUID_NAME get() = memberAt(528L)
}

class CLUSTER_SHARED_VOLUME_RENAME_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 8)

    val Base: CLUSTER_SHARED_VOLUME_RENAME_INPUT_VOLUME get() = memberAt(0L)
    val Base2: CLUSTER_SHARED_VOLUME_RENAME_INPUT_NAME get() = memberAt(528L)
}

class CLUSTER_SHARED_VOLUME_RENAME_INPUT_GUID_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(620, 2)

    val NewVolumeName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val NewVolumeGuid: CPointer<UShortVar> get() = arrayMemberAt(520L)
}

class CLUSTER_SHARED_VOLUME_RENAME_INPUT_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 2)

    val NewVolumeName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

typealias CLUSTER_SHARED_VOLUME_RENAME_INPUT_TYPE = Int

const val ClusterSharedVolumeRenameInputTypeNone: Int = 0

const val ClusterSharedVolumeRenameInputTypeVolumeOffset: Int = 1

const val ClusterSharedVolumeRenameInputTypeVolumeId: Int = 2

const val ClusterSharedVolumeRenameInputTypeVolumeName: Int = 3

const val ClusterSharedVolumeRenameInputTypeVolumeGuid: Int = 4

class CLUSTER_SHARED_VOLUME_RENAME_INPUT_VOLUME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(520, 8)

        var VolumeOffset: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val VolumeId: CPointer<UShortVar> get() = arrayMemberAt(0L)
        val VolumeName: CPointer<UShortVar> get() = arrayMemberAt(0L)
        val VolumeGuid: CPointer<UShortVar> get() = arrayMemberAt(0L)
    }

    var InputType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CLUSTER_SHARED_VOLUME_SNAPSHOT_STATE = Int

const val ClusterSharedVolumeSnapshotStateUnknown: Int = 0

const val ClusterSharedVolumePrepareForHWSnapshot: Int = 1

const val ClusterSharedVolumeHWSnapshotCompleted: Int = 2

const val ClusterSharedVolumePrepareForFreeze: Int = 3

typealias CLUSTER_SHARED_VOLUME_STATE = Int

const val SharedVolumeStateUnavailable: Int = 0

const val SharedVolumeStatePaused: Int = 1

const val SharedVolumeStateActive: Int = 2

const val SharedVolumeStateActiveRedirected: Int = 3

const val SharedVolumeStateActiveVolumeRedirected: Int = 4

class CLUSTER_SHARED_VOLUME_STATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1044, 4)

    val szVolumeName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szNodeName: CPointer<UShortVar> get() = arrayMemberAt(520L)
    var VolumeState: Int
        get() = memberAt<IntVar>(1040L).value
        set(value) {
            memberAt<IntVar>(1040L).value = value
        }
}

class CLUSTER_SHARED_VOLUME_STATE_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1584, 8)

    val szVolumeName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val szNodeName: CPointer<UShortVar> get() = arrayMemberAt(520L)
    var VolumeState: Int
        get() = memberAt<IntVar>(1040L).value
        set(value) {
            memberAt<IntVar>(1040L).value = value
        }
    val szVolumeFriendlyName: CPointer<UShortVar> get() = arrayMemberAt(1044L)
    var RedirectedIOReason: ULong
        get() = memberAt<ULongVar>(1568L).value
        set(value) {
            memberAt<ULongVar>(1568L).value = value
        }
    var VolumeRedirectedIOReason: ULong
        get() = memberAt<ULongVar>(1576L).value
        set(value) {
            memberAt<ULongVar>(1576L).value = value
        }
}

typealias CLUSTER_STORAGENODE_STATE = Int

const val ClusterStorageNodeStateUnknown: Int = 0

const val ClusterStorageNodeUp: Int = 1

const val ClusterStorageNodeDown: Int = 2

const val ClusterStorageNodePaused: Int = 3

const val ClusterStorageNodeStarting: Int = 4

const val ClusterStorageNodeStopping: Int = 5

typealias CLUSTER_UPGRADE_PHASE = Int

const val ClusterUpgradePhaseInitialize: Int = 1

const val ClusterUpgradePhaseValidatingUpgrade: Int = 2

const val ClusterUpgradePhaseUpgradingComponents: Int = 3

const val ClusterUpgradePhaseInstallingNewComponents: Int = 4

const val ClusterUpgradePhaseUpgradeComplete: Int = 5

class CLUSTER_VALIDATE_CSV_FILENAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    val szFileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

class CLUSTER_VALIDATE_DIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    val szPath: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

class CLUSTER_VALIDATE_NETNAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    val szNetworkName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

class CLUSTER_VALIDATE_PATH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    val szPath: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

typealias CLUS_ADAPTER_EXCLUSION_TYPE = Int

const val CLUS_ADAPTER_EXCLUSION_TYPE_IPPREFIX: Int = 0

const val CLUS_ADAPTER_EXCLUSION_TYPE_DESCRIPTION: Int = 1

const val CLUS_ADAPTER_EXCLUSION_TYPE_FRIENDLYNAME: Int = 2

typealias CLUS_AFFINITY_RULE_TYPE = Int

const val CLUS_AFFINITY_RULE_NONE: Int = 0

const val CLUS_AFFINITY_RULE_SAME_FAULT_DOMAIN: Int = 1

const val CLUS_AFFINITY_RULE_SAME_NODE: Int = 2

const val CLUS_AFFINITY_RULE_DIFFERENT_FAULT_DOMAIN: Int = 3

const val CLUS_AFFINITY_RULE_DIFFERENT_NODE: Int = 4

const val CLUS_AFFINITY_RULE_MIN: Int = 0

const val CLUS_AFFINITY_RULE_MAX: Int = 4

typealias CLUS_CHARACTERISTICS = Int

const val CLUS_CHAR_UNKNOWN: Int = 0

const val CLUS_CHAR_QUORUM: Int = 1

const val CLUS_CHAR_DELETE_REQUIRES_ALL_NODES: Int = 2

const val CLUS_CHAR_LOCAL_QUORUM: Int = 4

const val CLUS_CHAR_LOCAL_QUORUM_DEBUG: Int = 8

const val CLUS_CHAR_REQUIRES_STATE_CHANGE_REASON: Int = 16

const val CLUS_CHAR_BROADCAST_DELETE: Int = 32

const val CLUS_CHAR_SINGLE_CLUSTER_INSTANCE: Int = 64

const val CLUS_CHAR_SINGLE_GROUP_INSTANCE: Int = 128

const val CLUS_CHAR_COEXIST_IN_SHARED_VOLUME_GROUP: Int = 256

const val CLUS_CHAR_PLACEMENT_DATA: Int = 512

const val CLUS_CHAR_MONITOR_DETACH: Int = 1024

const val CLUS_CHAR_MONITOR_REATTACH: Int = 2048

const val CLUS_CHAR_OPERATION_CONTEXT: Int = 4096

const val CLUS_CHAR_CLONES: Int = 8192

const val CLUS_CHAR_NOT_PREEMPTABLE: Int = 16384

const val CLUS_CHAR_NOTIFY_NEW_OWNER: Int = 32768

const val CLUS_CHAR_SUPPORTS_UNMONITORED_STATE: Int = 65536

const val CLUS_CHAR_INFRASTRUCTURE: Int = 131072

const val CLUS_CHAR_VETO_DRAIN: Int = 262144

const val CLUS_CHAR_DRAIN_LOCAL_OFFLINE: Int = 524288

class CLUS_CHKDSK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PartitionNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ChkdskState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FileIdCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val FileIdList: CPointer<ULongVar> get() = arrayMemberAt(16L)
}

class CLUS_CREATE_INFRASTRUCTURE_FILESERVER_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 2)

    val FileServerName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

class CLUS_CREATE_INFRASTRUCTURE_FILESERVER_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 2)

    val FileServerName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

class CLUS_CSV_MAINTENANCE_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var InMaintenance: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val VolumeName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class CLUS_CSV_VOLUME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(640, 8)

    var VolumeOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PartitionNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FaultState: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var BackupState: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val szVolumeFriendlyName: CPointer<UShortVar> get() = arrayMemberAt(20L)
    val szVolumeName: CPointer<UShortVar> get() = arrayMemberAt(540L)
}

class CLUS_CSV_VOLUME_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1056, 8)

    var VolumeOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val szVolumeName: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val szRootPath: CPointer<UShortVar> get() = arrayMemberAt(528L)
}

class CLUS_DISK_NUMBER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DiskNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BytesPerSector: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CLUS_DNN_LEADER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var IsOnline: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var IsFileServerPresent: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class CLUS_DNN_SODAFS_CLONE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NodeId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias CLUS_FLAGS = Int

const val CLUS_FLAG_CORE: Int = 1

class CLUS_FORCE_QUORUM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNodeBitMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMaxNumberofNodes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val multiszNodeList: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class CLUS_FTSET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwRootSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFtType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias CLUS_GROUP_START_SETTING = Int

const val CLUS_GROUP_START_ALWAYS: Int = 0

const val CLUS_GROUP_DO_NOT_START: Int = 1

const val CLUS_GROUP_START_ALLOWED: Int = 2

class CLUS_MAINTENANCE_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var InMaintenance: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class CLUS_MAINTENANCE_MODE_INFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var InMaintenance: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaintainenceModeType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var InternalState: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Signature: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class CLUS_NETNAME_IP_INFO_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var NodeId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AddressSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Address: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CLUS_NETNAME_IP_INFO_FOR_MULTICHANNEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 4)

    val szName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var NumEntries: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val IpInfo: CPointer<CLUS_NETNAME_IP_INFO_ENTRY> get() = arrayMemberAt(132L)
}

class CLUS_NETNAME_PWD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(680, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Password: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val CreatingDC: CPointer<UShortVar> get() = arrayMemberAt(36L)
    val ObjectGuid: CPointer<UShortVar> get() = arrayMemberAt(552L)
}

class CLUS_NETNAME_PWD_INFOEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(904, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Password: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val CreatingDC: CPointer<UShortVar> get() = arrayMemberAt(260L)
    val ObjectGuid: CPointer<UShortVar> get() = arrayMemberAt(776L)
}

class CLUS_NETNAME_VS_TOKEN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ProcessID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DesiredAccess: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var InheritHandle: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CLUS_PARTITION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1120, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val szVolumeLabel: CPointer<UShortVar> get() = arrayMemberAt(524L)
    var dwSerialNumber: UInt
        get() = memberAt<UIntVar>(1044L).value
        set(value) {
            memberAt<UIntVar>(1044L).value = value
        }
    var rgdwMaximumComponentLength: UInt
        get() = memberAt<UIntVar>(1048L).value
        set(value) {
            memberAt<UIntVar>(1048L).value = value
        }
    var dwFileSystemFlags: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    val szFileSystem: CPointer<UShortVar> get() = arrayMemberAt(1056L)
}

class CLUS_PARTITION_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1160, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDeviceName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val szVolumeLabel: CPointer<UShortVar> get() = arrayMemberAt(524L)
    var dwSerialNumber: UInt
        get() = memberAt<UIntVar>(1044L).value
        set(value) {
            memberAt<UIntVar>(1044L).value = value
        }
    var rgdwMaximumComponentLength: UInt
        get() = memberAt<UIntVar>(1048L).value
        set(value) {
            memberAt<UIntVar>(1048L).value = value
        }
    var dwFileSystemFlags: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    val szFileSystem: CPointer<UShortVar> get() = arrayMemberAt(1056L)
    var TotalSizeInBytes: ULong
        get() = memberAt<ULongVar>(1120L).value
        set(value) {
            memberAt<ULongVar>(1120L).value = value
        }
    var FreeSizeInBytes: ULong
        get() = memberAt<ULongVar>(1128L).value
        set(value) {
            memberAt<ULongVar>(1128L).value = value
        }
    var DeviceNumber: UInt
        get() = memberAt<UIntVar>(1136L).value
        set(value) {
            memberAt<UIntVar>(1136L).value = value
        }
    var PartitionNumber: UInt
        get() = memberAt<UIntVar>(1140L).value
        set(value) {
            memberAt<UIntVar>(1140L).value = value
        }
    val VolumeGuid: GUID get() = memberAt(1144L)
}

class CLUS_PARTITION_INFO_EX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(540, 4)

    val GptPartitionId: GUID get() = memberAt(0L)
    val szPartitionName: CPointer<UShortVar> get() = arrayMemberAt(16L)
    var EncryptionFlags: UInt
        get() = memberAt<UIntVar>(536L).value
        set(value) {
            memberAt<UIntVar>(536L).value = value
        }
}

class CLUS_PROVIDER_STATE_CHANGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var resourceState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val szProviderId: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class CLUS_RESOURCE_CLASS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var dw: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var rc: Int
                    get() = memberAt<IntVar>(0L).value
                    set(value) {
                        memberAt<IntVar>(0L).value = value
                    }
            }

            val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
            var SubClass: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var li: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias CLUS_RESSUBCLASS = Int

const val CLUS_RESSUBCLASS_SHARED: Int = -2147483648

typealias CLUS_RESSUBCLASS_NETWORK = Int

const val CLUS_RESSUBCLASS_NETWORK_INTERNET_PROTOCOL: Int = -2147483648

typealias CLUS_RESSUBCLASS_STORAGE = Int

const val CLUS_RESSUBCLASS_STORAGE_SHARED_BUS: Int = -2147483648

const val CLUS_RESSUBCLASS_STORAGE_DISK: Int = 1073741824

const val CLUS_RESSUBCLASS_STORAGE_REPLICATION: Int = 268435456

class CLUS_SCSI_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var PortNumber: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var PathId: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var TargetId: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var Lun: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var dw: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class CLUS_SET_MAINTENANCE_MODE_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var InMaintenance: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ExtraParameterSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ExtraParameter: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class CLUS_SHARED_VOLUME_BACKUP_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var BackupState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DelayTimerInSecs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val VolumeName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class CLUS_STARTING_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bForm: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bFirst: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CLUS_STORAGE_GET_AVAILABLE_DRIVELETTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var AvailDrivelettersMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class CLUS_STORAGE_REMAP_DRIVELETTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CurrentDriveLetterMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetDriveLetterMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CLUS_STORAGE_SET_DRIVELETTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PartitionNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DriveLetterMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CLUS_WORKER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Terminate: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CREATE_CLUSTER_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszClusterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cNodes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ppszNodeNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cIpEntries: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pIpEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var fEmptyCluster: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var managementPointType: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var managementPointResType: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class CREATE_CLUSTER_NAME_ACCOUNT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszClusterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var managementPointType: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var managementPointResType: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var bUpgradeVCOs: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
}

val ClusApplication: CValue<GUID> get() = guidOf(0xf2e606e5u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusCryptoKeys: CValue<GUID> get() = guidOf(0xf2e6072bu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusDisk: CValue<GUID> get() = guidOf(0xf2e60723u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusDisks: CValue<GUID> get() = guidOf(0xf2e60725u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNetInterface: CValue<GUID> get() = guidOf(0xf2e606edu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNetInterfaces: CValue<GUID> get() = guidOf(0xf2e606efu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNetwork: CValue<GUID> get() = guidOf(0xf2e606f1u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNetworkNetInterfaces: CValue<GUID> get() = guidOf(0xf2e606f5u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNetworks: CValue<GUID> get() = guidOf(0xf2e606f3u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNode: CValue<GUID> get() = guidOf(0xf2e606f7u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNodeNetInterfaces: CValue<GUID> get() = guidOf(0xf2e606fbu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusNodes: CValue<GUID> get() = guidOf(0xf2e606f9u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusPartition: CValue<GUID> get() = guidOf(0xf2e6071fu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusPartitionEx: CValue<GUID> get() = guidOf(0x53d51d26u, 0xb51bu, 0x4a79u, 0xb2c35048d93a98fcuL)

val ClusPartitions: CValue<GUID> get() = guidOf(0xf2e60721u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusProperties: CValue<GUID> get() = guidOf(0xf2e606ffu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusProperty: CValue<GUID> get() = guidOf(0xf2e606fdu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusPropertyValue: CValue<GUID> get() = guidOf(0xf2e60719u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusPropertyValueData: CValue<GUID> get() = guidOf(0xf2e6071du, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusPropertyValues: CValue<GUID> get() = guidOf(0xf2e6071bu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusRefObject: CValue<GUID> get() = guidOf(0xf2e60701u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusRegistryKeys: CValue<GUID> get() = guidOf(0xf2e60729u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResDependencies: CValue<GUID> get() = guidOf(0xf2e60703u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResDependents: CValue<GUID> get() = guidOf(0xf2e6072du, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResGroup: CValue<GUID> get() = guidOf(0xf2e60705u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResGroupPreferredOwnerNodes: CValue<GUID> get() = guidOf(0xf2e606e7u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResGroupResources: CValue<GUID> get() = guidOf(0xf2e606e9u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResGroups: CValue<GUID> get() = guidOf(0xf2e60707u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResPossibleOwnerNodes: CValue<GUID> get() = guidOf(0xf2e6070du, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResType: CValue<GUID> get() = guidOf(0xf2e6070fu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResTypePossibleOwnerNodes: CValue<GUID> get() = guidOf(0xf2e60717u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResTypeResources: CValue<GUID> get() = guidOf(0xf2e60713u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResTypes: CValue<GUID> get() = guidOf(0xf2e60711u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResource: CValue<GUID> get() = guidOf(0xf2e60709u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusResources: CValue<GUID> get() = guidOf(0xf2e6070bu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusScsiAddress: CValue<GUID> get() = guidOf(0xf2e60727u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusVersion: CValue<GUID> get() = guidOf(0xf2e60715u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val Cluster: CValue<GUID> get() = guidOf(0xf2e606e3u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val ClusterNames: CValue<GUID> get() = guidOf(0xf2e606ebu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

val DomainNames: CValue<GUID> get() = guidOf(0xf2e606e1u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

typealias FAILURE_TYPE = Int

const val FAILURE_TYPE_GENERAL: Int = 0

const val FAILURE_TYPE_EMBEDDED: Int = 1

const val FAILURE_TYPE_NETWORK_LOSS: Int = 2

class FILESHARE_CHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(172, 4)

    var Change: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ShareName: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

typealias FILESHARE_CHANGE_ENUM = Int

const val FILESHARE_CHANGE_NONE: Int = 0

const val FILESHARE_CHANGE_ADD: Int = 1

const val FILESHARE_CHANGE_DEL: Int = 2

const val FILESHARE_CHANGE_MODIFY: Int = 3

class FILESHARE_CHANGE_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 4)

    var NumEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ChangeEntry: CPointer<FILESHARE_CHANGE> get() = arrayMemberAt(4L)
}

class GET_OPERATION_CONTEXT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class GROUP_FAILURE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwFailoverAttemptsRemaining: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFailoverPeriodRemaining: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class GROUP_FAILURE_INFO_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Info: GROUP_FAILURE_INFO get() = memberAt(4L)
}

typealias GRP_PLACEMENT_OPTIONS = Int

const val GRP_PLACEMENT_OPTIONS_MIN_VALUE: Int = 0

const val GRP_PLACEMENT_OPTIONS_DEFAULT: Int = 0

const val GRP_PLACEMENT_OPTIONS_DISABLE_AUTOBALANCING: Int = 1

const val GRP_PLACEMENT_OPTIONS_ALL: Int = 1

typealias HCHANGE = Long

typealias HCLUSCRYPTPROVIDER = Long

typealias HCLUSENUM = Long

typealias HCLUSENUMEX = Long

typealias HCLUSTER = Long

typealias HGROUP = Long

typealias HGROUPENUM = Long

typealias HGROUPENUMEX = Long

typealias HGROUPSET = Long

typealias HGROUPSETENUM = Long

typealias HNETINTERFACE = Long

typealias HNETINTERFACEENUM = Long

typealias HNETWORK = Long

typealias HNETWORKENUM = Long

typealias HNODE = Long

typealias HNODEENUM = Long

typealias HNODEENUMEX = Long

typealias HREGBATCH = Long

typealias HREGBATCHNOTIFICATION = Long

typealias HREGBATCHPORT = Long

typealias HREGREADBATCH = Long

typealias HREGREADBATCHREPLY = Long

typealias HRESENUM = Long

typealias HRESENUMEX = Long

typealias HRESOURCE = Long

typealias HRESTYPEENUM = Long

private fun abiIGetClusterDataInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGetClusterDataInfo_4(self: COpaquePointer?): Long = method(self, 4).toCPointer<CFunction<(Long) -> Long>>()!!(address(self))

private fun abiIGetClusterDataInfo_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IGetClusterDataInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClusterName(lpszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIGetClusterDataInfo_3(ptr, lpszName, pcchName))
    fun GetClusterName(lpszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetClusterName(lpszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun GetClusterHandle(): Long = abiIGetClusterDataInfo_4(ptr)
    fun GetObjectCount(): Int = abiIGetClusterDataInfo_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede51u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterDataInfoImpl {
    fun GetClusterName(lpszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun GetObjectCount(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede51u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede51u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGetClusterDataInfoImpl).GetClusterName(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGetClusterDataInfoImpl).GetObjectCount() } },
            ))
        }
    }
}

private fun abiIGetClusterGroupInfo_3(self: COpaquePointer?, a0: Int): Long = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0)

open class IGetClusterGroupInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGroupHandle(lObjIndex: Int): Long = abiIGetClusterGroupInfo_3(ptr, lObjIndex)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede54u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterGroupInfoImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede54u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede54u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIGetClusterNetInterfaceInfo_3(self: COpaquePointer?, a0: Int): Long = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0)

open class IGetClusterNetInterfaceInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNetInterfaceHandle(lObjIndex: Int): Long = abiIGetClusterNetInterfaceInfo_3(ptr, lObjIndex)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede57u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterNetInterfaceInfoImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede57u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede57u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIGetClusterNetworkInfo_3(self: COpaquePointer?, a0: Int): Long = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0)

open class IGetClusterNetworkInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNetworkHandle(lObjIndex: Int): Long = abiIGetClusterNetworkInfo_3(ptr, lObjIndex)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede56u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterNetworkInfoImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede56u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede56u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIGetClusterNodeInfo_3(self: COpaquePointer?, a0: Int): Long = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0)

open class IGetClusterNodeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNodeHandle(lObjIndex: Int): Long = abiIGetClusterNodeInfo_3(ptr, lObjIndex)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede53u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterNodeInfoImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede53u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede53u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIGetClusterObjectInfo_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIGetClusterObjectInfo_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IGetClusterObjectInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectName(lObjIndex: Int, lpszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIGetClusterObjectInfo_3(ptr, lObjIndex, lpszName, pcchName))
    fun GetObjectName(lObjIndex: Int, lpszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetObjectName(lObjIndex, lpszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun GetObjectType(lObjIndex: Int): Int = abiIGetClusterObjectInfo_4(ptr, lObjIndex)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede52u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterObjectInfoImpl {
    fun GetObjectName(lObjIndex: Int, lpszName: COpaquePointer?, pcchName: COpaquePointer?): Int
    fun GetObjectType(lObjIndex: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede52u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede52u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGetClusterObjectInfoImpl).GetObjectName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IGetClusterObjectInfoImpl).GetObjectType(a0) } },
            ))
        }
    }
}

private fun abiIGetClusterResourceInfo_3(self: COpaquePointer?, a0: Int): Long = method(self, 3).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0)

private fun abiIGetClusterResourceInfo_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIGetClusterResourceInfo_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IGetClusterResourceInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetResourceHandle(lObjIndex: Int): Long = abiIGetClusterResourceInfo_3(ptr, lObjIndex)
    fun GetResourceTypeName(lObjIndex: Int, lpszResTypeName: CPointer<*>?, pcchResTypeName: CPointer<*>?): Int = checkHresult(abiIGetClusterResourceInfo_4(ptr, lObjIndex, lpszResTypeName, pcchResTypeName))
    fun GetResourceTypeName(lObjIndex: Int, lpszResTypeName: CValuesRef<*>?, pcchResTypeName: CValuesRef<*>?): Int = memScoped { GetResourceTypeName(lObjIndex, lpszResTypeName?.getPointer(this), pcchResTypeName?.getPointer(this)) }
    fun GetResourceNetworkName(lObjIndex: Int, lpszNetName: CPointer<*>?, pcchNetName: CPointer<*>?): Int = abiIGetClusterResourceInfo_5(ptr, lObjIndex, lpszNetName, pcchNetName)
    fun GetResourceNetworkName(lObjIndex: Int, lpszNetName: CValuesRef<*>?, pcchNetName: CValuesRef<*>?): Int = memScoped { GetResourceNetworkName(lObjIndex, lpszNetName?.getPointer(this), pcchNetName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede55u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterResourceInfoImpl {
    fun GetResourceTypeName(lObjIndex: Int, lpszResTypeName: COpaquePointer?, pcchResTypeName: COpaquePointer?): Int
    fun GetResourceNetworkName(lObjIndex: Int, lpszNetName: COpaquePointer?, pcchNetName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede55u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede55u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGetClusterResourceInfoImpl).GetResourceTypeName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGetClusterResourceInfoImpl).GetResourceNetworkName(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIGetClusterUIInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGetClusterUIInfo_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGetClusterUIInfo_5(self: COpaquePointer?): COpaquePointer? = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIGetClusterUIInfo_6(self: COpaquePointer?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class IGetClusterUIInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClusterName(lpszName: CPointer<*>?, pcchName: CPointer<*>?): Int = checkHresult(abiIGetClusterUIInfo_3(ptr, lpszName, pcchName))
    fun GetClusterName(lpszName: CValuesRef<*>?, pcchName: CValuesRef<*>?): Int = memScoped { GetClusterName(lpszName?.getPointer(this), pcchName?.getPointer(this)) }
    fun GetLocale(): UInt = abiIGetClusterUIInfo_4(ptr)
    fun GetFont(): COpaquePointer? = abiIGetClusterUIInfo_5(ptr)
    fun GetIcon(): COpaquePointer? = abiIGetClusterUIInfo_6(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede50u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IGetClusterUIInfoImpl {
    fun GetClusterName(lpszName: COpaquePointer?, pcchName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede50u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede50u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGetClusterUIInfoImpl).GetClusterName(a0, a1) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiISClusApplication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusApplication_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISClusApplication_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISClusApplication(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DomainNames(ppDomains: CPointer<*>?): Int = checkHresult(abiISClusApplication_7(ptr, ppDomains))
    fun get_DomainNames(ppDomains: CValuesRef<*>?): Int = memScoped { get_DomainNames(ppDomains?.getPointer(this)) }
    fun get_ClusterNames(bstrDomainName: CPointer<*>?, ppClusters: CPointer<*>?): Int = checkHresult(abiISClusApplication_8(ptr, bstrDomainName, ppClusters))
    fun get_ClusterNames(bstrDomainName: CValuesRef<*>?, ppClusters: CValuesRef<*>?): Int = memScoped { get_ClusterNames(bstrDomainName?.getPointer(this), ppClusters?.getPointer(this)) }
    fun OpenCluster(bstrClusterName: CPointer<*>?, pCluster: CPointer<*>?): Int = checkHresult(abiISClusApplication_9(ptr, bstrClusterName, pCluster))
    fun OpenCluster(bstrClusterName: CValuesRef<*>?, pCluster: CValuesRef<*>?): Int = memScoped { OpenCluster(bstrClusterName?.getPointer(this), pCluster?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e6u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DomainNames(ppDomains: COpaquePointer?): Int
    fun get_ClusterNames(bstrDomainName: COpaquePointer?, ppClusters: COpaquePointer?): Int
    fun OpenCluster(bstrClusterName: COpaquePointer?, pCluster: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e6u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606e6u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).get_DomainNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).get_ClusterNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISClusApplicationImpl).OpenCluster(a0, a1) } },
            ))
        }
    }
}

private fun abiISClusCryptoKeys_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusCryptoKeys_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusCryptoKeys_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusCryptoKeys_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusCryptoKeys_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusCryptoKeys_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusCryptoKeys(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusCryptoKeys_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusCryptoKeys_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusCryptoKeys_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrCyrptoKey: CPointer<*>?): Int = checkHresult(abiISClusCryptoKeys_10(ptr, varIndex, pbstrCyrptoKey))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrCyrptoKey: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, pbstrCyrptoKey?.getPointer(this)) }
    fun AddItem(bstrCryptoKey: CPointer<*>?): Int = checkHresult(abiISClusCryptoKeys_11(ptr, bstrCryptoKey))
    fun AddItem(bstrCryptoKey: CValuesRef<*>?): Int = memScoped { AddItem(bstrCryptoKey?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusCryptoKeys_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6072cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusCryptoKeysImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun AddItem(bstrCryptoKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6072cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6072cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusCryptoKeysImpl).AddItem(a0) } },
                null,
            ))
        }
    }
}

private fun abiISClusDisk_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusDisk_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusDisk_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusDisk_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusDisk(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Signature(plSignature: CPointer<*>?): Int = checkHresult(abiISClusDisk_7(ptr, plSignature))
    fun get_Signature(plSignature: CValuesRef<*>?): Int = memScoped { get_Signature(plSignature?.getPointer(this)) }
    fun get_ScsiAddress(ppScsiAddress: CPointer<*>?): Int = checkHresult(abiISClusDisk_8(ptr, ppScsiAddress))
    fun get_ScsiAddress(ppScsiAddress: CValuesRef<*>?): Int = memScoped { get_ScsiAddress(ppScsiAddress?.getPointer(this)) }
    fun get_DiskNumber(plDiskNumber: CPointer<*>?): Int = checkHresult(abiISClusDisk_9(ptr, plDiskNumber))
    fun get_DiskNumber(plDiskNumber: CValuesRef<*>?): Int = memScoped { get_DiskNumber(plDiskNumber?.getPointer(this)) }
    fun get_Partitions(ppPartitions: CPointer<*>?): Int = checkHresult(abiISClusDisk_10(ptr, ppPartitions))
    fun get_Partitions(ppPartitions: CValuesRef<*>?): Int = memScoped { get_Partitions(ppPartitions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60724u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusDiskImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Signature(plSignature: COpaquePointer?): Int
    fun get_ScsiAddress(ppScsiAddress: COpaquePointer?): Int
    fun get_DiskNumber(plDiskNumber: COpaquePointer?): Int
    fun get_Partitions(ppPartitions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60724u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60724u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).get_Signature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).get_ScsiAddress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).get_DiskNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDiskImpl).get_Partitions(a0) } },
            ))
        }
    }
}

private fun abiISClusDisks_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusDisks_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusDisks_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusDisks(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusDisks_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusDisks_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppDisk: CPointer<*>?): Int = checkHresult(abiISClusDisks_9(ptr, varIndex, ppDisk))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppDisk: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppDisk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60726u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusDisksImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60726u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60726u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDisksImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusDisksImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusDisksImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusDisksImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDisksImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusDisksImpl).get__NewEnum(a0) } },
                null,
            ))
        }
    }
}

private fun abiISClusNetInterface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterface_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusNetInterface(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_11(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_12(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }
    fun get_State(dwState: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_13(ptr, dwState))
    fun get_State(dwState: CValuesRef<*>?): Int = memScoped { get_State(dwState?.getPointer(this)) }
    fun get_Cluster(ppCluster: CPointer<*>?): Int = checkHresult(abiISClusNetInterface_14(ptr, ppCluster))
    fun get_Cluster(ppCluster: CValuesRef<*>?): Int = memScoped { get_Cluster(ppCluster?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606eeu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNetInterfaceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Handle(phandle: COpaquePointer?): Int
    fun get_State(dwState: COpaquePointer?): Int
    fun get_Cluster(ppCluster: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606eeu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606eeu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfaceImpl).get_Cluster(a0) } },
            ))
        }
    }
}

private fun abiISClusNetInterfaces_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterfaces_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetInterfaces_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNetInterfaces_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusNetInterfaces(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusNetInterfaces_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusNetInterfaces_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusNetInterfaces_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetInterface: CPointer<*>?): Int = checkHresult(abiISClusNetInterfaces_10(ptr, varIndex, ppClusNetInterface))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetInterface: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusNetInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f0u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNetInterfacesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f0u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606f0u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNetInterfacesImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiISClusNetwork_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetwork_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusNetwork(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetwork_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetwork_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetwork_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNetwork_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISClusNetwork_11(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusNetwork_12(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrNetworkName: CPointer<*>?): Int = checkHresult(abiISClusNetwork_13(ptr, bstrNetworkName))
    fun put_Name(bstrNetworkName: CValuesRef<*>?): Int = memScoped { put_Name(bstrNetworkName?.getPointer(this)) }
    fun get_NetworkID(pbstrNetworkID: CPointer<*>?): Int = checkHresult(abiISClusNetwork_14(ptr, pbstrNetworkID))
    fun get_NetworkID(pbstrNetworkID: CValuesRef<*>?): Int = memScoped { get_NetworkID(pbstrNetworkID?.getPointer(this)) }
    fun get_State(dwState: CPointer<*>?): Int = checkHresult(abiISClusNetwork_15(ptr, dwState))
    fun get_State(dwState: CValuesRef<*>?): Int = memScoped { get_State(dwState?.getPointer(this)) }
    fun get_NetInterfaces(ppClusNetInterfaces: CPointer<*>?): Int = checkHresult(abiISClusNetwork_16(ptr, ppClusNetInterfaces))
    fun get_NetInterfaces(ppClusNetInterfaces: CValuesRef<*>?): Int = memScoped { get_NetInterfaces(ppClusNetInterfaces?.getPointer(this)) }
    fun get_Cluster(ppCluster: CPointer<*>?): Int = checkHresult(abiISClusNetwork_17(ptr, ppCluster))
    fun get_Cluster(ppCluster: CValuesRef<*>?): Int = memScoped { get_Cluster(ppCluster?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f2u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNetworkImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Handle(phandle: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrNetworkName: COpaquePointer?): Int
    fun get_NetworkID(pbstrNetworkID: COpaquePointer?): Int
    fun get_State(dwState: COpaquePointer?): Int
    fun get_NetInterfaces(ppClusNetInterfaces: COpaquePointer?): Int
    fun get_Cluster(ppCluster: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f2u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606f2u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_NetworkID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_NetInterfaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkImpl).get_Cluster(a0) } },
            ))
        }
    }
}

private fun abiISClusNetworkNetInterfaces_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetworkNetInterfaces_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetworkNetInterfaces_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNetworkNetInterfaces_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusNetworkNetInterfaces(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusNetworkNetInterfaces_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusNetworkNetInterfaces_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusNetworkNetInterfaces_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetInterface: CPointer<*>?): Int = checkHresult(abiISClusNetworkNetInterfaces_10(ptr, varIndex, ppClusNetInterface))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetInterface: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusNetInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f6u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNetworkNetInterfacesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f6u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606f6u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNetworkNetInterfacesImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiISClusNetworks_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetworks_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNetworks_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNetworks_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusNetworks(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusNetworks_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusNetworks_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusNetworks_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetwork: CPointer<*>?): Int = checkHresult(abiISClusNetworks_10(ptr, varIndex, ppClusNetwork))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetwork: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusNetwork?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f4u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNetworksImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f4u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606f4u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNetworksImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiISClusNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNode_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNode_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNode_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNode_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusNode(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNode_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNode_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNode_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusNode_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusNode_11(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISClusNode_12(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }
    fun get_NodeID(pbstrNodeID: CPointer<*>?): Int = checkHresult(abiISClusNode_13(ptr, pbstrNodeID))
    fun get_NodeID(pbstrNodeID: CValuesRef<*>?): Int = memScoped { get_NodeID(pbstrNodeID?.getPointer(this)) }
    fun get_State(dwState: CPointer<*>?): Int = checkHresult(abiISClusNode_14(ptr, dwState))
    fun get_State(dwState: CValuesRef<*>?): Int = memScoped { get_State(dwState?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiISClusNode_15(ptr))
    fun Resume(): Int = checkHresult(abiISClusNode_16(ptr))
    fun Evict(): Int = checkHresult(abiISClusNode_17(ptr))
    fun get_ResourceGroups(ppResourceGroups: CPointer<*>?): Int = checkHresult(abiISClusNode_18(ptr, ppResourceGroups))
    fun get_ResourceGroups(ppResourceGroups: CValuesRef<*>?): Int = memScoped { get_ResourceGroups(ppResourceGroups?.getPointer(this)) }
    fun get_Cluster(ppCluster: CPointer<*>?): Int = checkHresult(abiISClusNode_19(ptr, ppCluster))
    fun get_Cluster(ppCluster: CValuesRef<*>?): Int = memScoped { get_Cluster(ppCluster?.getPointer(this)) }
    fun get_NetInterfaces(ppClusNetInterfaces: CPointer<*>?): Int = checkHresult(abiISClusNode_20(ptr, ppClusNetInterfaces))
    fun get_NetInterfaces(ppClusNetInterfaces: CValuesRef<*>?): Int = memScoped { get_NetInterfaces(ppClusNetInterfaces?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f8u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNodeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Handle(phandle: COpaquePointer?): Int
    fun get_NodeID(pbstrNodeID: COpaquePointer?): Int
    fun get_State(dwState: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun Evict(): Int
    fun get_ResourceGroups(ppResourceGroups: COpaquePointer?): Int
    fun get_Cluster(ppCluster: COpaquePointer?): Int
    fun get_NetInterfaces(ppClusNetInterfaces: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606f8u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606f8u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_NodeID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).Resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).Evict() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_ResourceGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_Cluster(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeImpl).get_NetInterfaces(a0) } },
            ))
        }
    }
}

private fun abiISClusNodeNetInterfaces_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNodeNetInterfaces_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNodeNetInterfaces_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNodeNetInterfaces_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusNodeNetInterfaces(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusNodeNetInterfaces_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusNodeNetInterfaces_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusNodeNetInterfaces_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetInterface: CPointer<*>?): Int = checkHresult(abiISClusNodeNetInterfaces_10(ptr, varIndex, ppClusNetInterface))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusNetInterface: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusNetInterface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606fcu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNodeNetInterfacesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606fcu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606fcu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNodeNetInterfacesImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiISClusNodes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNodes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusNodes_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusNodes_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusNodes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusNodes_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusNodes_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusNodes_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CPointer<*>?): Int = checkHresult(abiISClusNodes_10(ptr, varIndex, ppNode))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppNode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606fau, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusNodesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606fau, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606fau, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusNodesImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiISClusPartition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusPartition(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Flags(plFlags: CPointer<*>?): Int = checkHresult(abiISClusPartition_7(ptr, plFlags))
    fun get_Flags(plFlags: CValuesRef<*>?): Int = memScoped { get_Flags(plFlags?.getPointer(this)) }
    fun get_DeviceName(pbstrDeviceName: CPointer<*>?): Int = checkHresult(abiISClusPartition_8(ptr, pbstrDeviceName))
    fun get_DeviceName(pbstrDeviceName: CValuesRef<*>?): Int = memScoped { get_DeviceName(pbstrDeviceName?.getPointer(this)) }
    fun get_VolumeLabel(pbstrVolumeLabel: CPointer<*>?): Int = checkHresult(abiISClusPartition_9(ptr, pbstrVolumeLabel))
    fun get_VolumeLabel(pbstrVolumeLabel: CValuesRef<*>?): Int = memScoped { get_VolumeLabel(pbstrVolumeLabel?.getPointer(this)) }
    fun get_SerialNumber(plSerialNumber: CPointer<*>?): Int = checkHresult(abiISClusPartition_10(ptr, plSerialNumber))
    fun get_SerialNumber(plSerialNumber: CValuesRef<*>?): Int = memScoped { get_SerialNumber(plSerialNumber?.getPointer(this)) }
    fun get_MaximumComponentLength(plMaximumComponentLength: CPointer<*>?): Int = checkHresult(abiISClusPartition_11(ptr, plMaximumComponentLength))
    fun get_MaximumComponentLength(plMaximumComponentLength: CValuesRef<*>?): Int = memScoped { get_MaximumComponentLength(plMaximumComponentLength?.getPointer(this)) }
    fun get_FileSystemFlags(plFileSystemFlags: CPointer<*>?): Int = checkHresult(abiISClusPartition_12(ptr, plFileSystemFlags))
    fun get_FileSystemFlags(plFileSystemFlags: CValuesRef<*>?): Int = memScoped { get_FileSystemFlags(plFileSystemFlags?.getPointer(this)) }
    fun get_FileSystem(pbstrFileSystem: CPointer<*>?): Int = checkHresult(abiISClusPartition_13(ptr, pbstrFileSystem))
    fun get_FileSystem(pbstrFileSystem: CValuesRef<*>?): Int = memScoped { get_FileSystem(pbstrFileSystem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60720u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPartitionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Flags(plFlags: COpaquePointer?): Int
    fun get_DeviceName(pbstrDeviceName: COpaquePointer?): Int
    fun get_VolumeLabel(pbstrVolumeLabel: COpaquePointer?): Int
    fun get_SerialNumber(plSerialNumber: COpaquePointer?): Int
    fun get_MaximumComponentLength(plMaximumComponentLength: COpaquePointer?): Int
    fun get_FileSystemFlags(plFileSystemFlags: COpaquePointer?): Int
    fun get_FileSystem(pbstrFileSystem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60720u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60720u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_VolumeLabel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_SerialNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_MaximumComponentLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_FileSystemFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionImpl).get_FileSystem(a0) } },
            ))
        }
    }
}

private fun abiISClusPartitionEx_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartitionEx_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartitionEx_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartitionEx_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartitionEx_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusPartitionEx(ptr: COpaquePointer) : ISClusPartition(ptr) {
    fun get_TotalSize(plTotalSize: CPointer<*>?): Int = checkHresult(abiISClusPartitionEx_14(ptr, plTotalSize))
    fun get_TotalSize(plTotalSize: CValuesRef<*>?): Int = memScoped { get_TotalSize(plTotalSize?.getPointer(this)) }
    fun get_FreeSpace(plFreeSpace: CPointer<*>?): Int = checkHresult(abiISClusPartitionEx_15(ptr, plFreeSpace))
    fun get_FreeSpace(plFreeSpace: CValuesRef<*>?): Int = memScoped { get_FreeSpace(plFreeSpace?.getPointer(this)) }
    fun get_DeviceNumber(plDeviceNumber: CPointer<*>?): Int = checkHresult(abiISClusPartitionEx_16(ptr, plDeviceNumber))
    fun get_DeviceNumber(plDeviceNumber: CValuesRef<*>?): Int = memScoped { get_DeviceNumber(plDeviceNumber?.getPointer(this)) }
    fun get_PartitionNumber(plPartitionNumber: CPointer<*>?): Int = checkHresult(abiISClusPartitionEx_17(ptr, plPartitionNumber))
    fun get_PartitionNumber(plPartitionNumber: CValuesRef<*>?): Int = memScoped { get_PartitionNumber(plPartitionNumber?.getPointer(this)) }
    fun get_VolumeGuid(pbstrVolumeGuid: CPointer<*>?): Int = checkHresult(abiISClusPartitionEx_18(ptr, pbstrVolumeGuid))
    fun get_VolumeGuid(pbstrVolumeGuid: CValuesRef<*>?): Int = memScoped { get_VolumeGuid(pbstrVolumeGuid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8802d4feu, 0xb32eu, 0x4ad1u, 0x9dbd64f18e1166ceuL)
    }
}

interface ISClusPartitionExImpl : ISClusPartitionImpl {
    fun get_TotalSize(plTotalSize: COpaquePointer?): Int
    fun get_FreeSpace(plFreeSpace: COpaquePointer?): Int
    fun get_DeviceNumber(plDeviceNumber: COpaquePointer?): Int
    fun get_PartitionNumber(plPartitionNumber: COpaquePointer?): Int
    fun get_VolumeGuid(pbstrVolumeGuid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8802d4feu, 0xb32eu, 0x4ad1u, 0x9dbd64f18e1166ceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8802d4feu, 0xb32eu, 0x4ad1u, 0x9dbd64f18e1166ceuL), guidOf(0xf2e60720u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_DeviceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_VolumeLabel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_SerialNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_MaximumComponentLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_FileSystemFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_FileSystem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_TotalSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_FreeSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_DeviceNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_PartitionNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionExImpl).get_VolumeGuid(a0) } },
            ))
        }
    }
}

private fun abiISClusPartitions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartitions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPartitions_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusPartitions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusPartitions_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusPartitions_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppPartition: CPointer<*>?): Int = checkHresult(abiISClusPartitions_9(ptr, varIndex, ppPartition))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppPartition: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppPartition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60722u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPartitionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60722u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60722u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPartitionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPartitionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPartitionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPartitionsImpl).get__NewEnum(a0) } },
                null,
            ))
        }
    }
}

private fun abiISClusProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperties_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusProperties_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusProperties_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiISClusProperties_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusProperties(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusProperties_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusProperties_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusProperties_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusProperty: CPointer<*>?): Int = checkHresult(abiISClusProperties_10(ptr, varIndex, ppClusProperty))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusProperty: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusProperty?.getPointer(this)) }
    fun CreateItem(bstrName: CPointer<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>, pProperty: CPointer<*>?): Int = checkHresult(abiISClusProperties_11(ptr, bstrName, varValue, pProperty))
    fun CreateItem(bstrName: CValuesRef<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>, pProperty: CValuesRef<*>?): Int = memScoped { CreateItem(bstrName?.getPointer(this), varValue, pProperty?.getPointer(this)) }
    fun UseDefaultValue(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusProperties_12(ptr, varIndex))
    fun SaveChanges(pvarStatusCode: CPointer<*>?): Int = checkHresult(abiISClusProperties_13(ptr, pvarStatusCode))
    fun SaveChanges(pvarStatusCode: CValuesRef<*>?): Int = memScoped { SaveChanges(pvarStatusCode?.getPointer(this)) }
    fun get_ReadOnly(pvarReadOnly: CPointer<*>?): Int = checkHresult(abiISClusProperties_14(ptr, pvarReadOnly))
    fun get_ReadOnly(pvarReadOnly: CValuesRef<*>?): Int = memScoped { get_ReadOnly(pvarReadOnly?.getPointer(this)) }
    fun get_Private(pvarPrivate: CPointer<*>?): Int = checkHresult(abiISClusProperties_15(ptr, pvarPrivate))
    fun get_Private(pvarPrivate: CValuesRef<*>?): Int = memScoped { get_Private(pvarPrivate?.getPointer(this)) }
    fun get_Common(pvarCommon: CPointer<*>?): Int = checkHresult(abiISClusProperties_16(ptr, pvarCommon))
    fun get_Common(pvarCommon: CValuesRef<*>?): Int = memScoped { get_Common(pvarCommon?.getPointer(this)) }
    fun get_Modified(pvarModified: CPointer<*>?): Int = checkHresult(abiISClusProperties_17(ptr, pvarModified))
    fun get_Modified(pvarModified: CValuesRef<*>?): Int = memScoped { get_Modified(pvarModified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60700u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPropertiesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun SaveChanges(pvarStatusCode: COpaquePointer?): Int
    fun get_ReadOnly(pvarReadOnly: COpaquePointer?): Int
    fun get_Private(pvarPrivate: COpaquePointer?): Int
    fun get_Common(pvarCommon: COpaquePointer?): Int
    fun get_Modified(pvarModified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60700u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60700u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).Refresh() } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).SaveChanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).get_Private(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).get_Common(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertiesImpl).get_Modified(a0) } },
            ))
        }
    }
}

private fun abiISClusProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusProperty_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISClusProperty_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISClusProperty_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusProperty_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISClusProperty(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusProperty_7(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Length(pLength: CPointer<*>?): Int = checkHresult(abiISClusProperty_8(ptr, pLength))
    fun get_Length(pLength: CValuesRef<*>?): Int = memScoped { get_Length(pLength?.getPointer(this)) }
    fun get_ValueCount(pCount: CPointer<*>?): Int = checkHresult(abiISClusProperty_9(ptr, pCount))
    fun get_ValueCount(pCount: CValuesRef<*>?): Int = memScoped { get_ValueCount(pCount?.getPointer(this)) }
    fun get_Values(ppClusterPropertyValues: CPointer<*>?): Int = checkHresult(abiISClusProperty_10(ptr, ppClusterPropertyValues))
    fun get_Values(ppClusterPropertyValues: CValuesRef<*>?): Int = memScoped { get_Values(ppClusterPropertyValues?.getPointer(this)) }
    fun get_Value(pvarValue: CPointer<*>?): Int = checkHresult(abiISClusProperty_11(ptr, pvarValue))
    fun get_Value(pvarValue: CValuesRef<*>?): Int = memScoped { get_Value(pvarValue?.getPointer(this)) }
    fun put_Value(varValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusProperty_12(ptr, varValue))
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiISClusProperty_13(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun put_Type(Type: Int): Int = checkHresult(abiISClusProperty_14(ptr, Type))
    fun get_Format(pFormat: CPointer<*>?): Int = checkHresult(abiISClusProperty_15(ptr, pFormat))
    fun get_Format(pFormat: CValuesRef<*>?): Int = memScoped { get_Format(pFormat?.getPointer(this)) }
    fun put_Format(Format: Int): Int = checkHresult(abiISClusProperty_16(ptr, Format))
    fun get_ReadOnly(pvarReadOnly: CPointer<*>?): Int = checkHresult(abiISClusProperty_17(ptr, pvarReadOnly))
    fun get_ReadOnly(pvarReadOnly: CValuesRef<*>?): Int = memScoped { get_ReadOnly(pvarReadOnly?.getPointer(this)) }
    fun get_Private(pvarPrivate: CPointer<*>?): Int = checkHresult(abiISClusProperty_18(ptr, pvarPrivate))
    fun get_Private(pvarPrivate: CValuesRef<*>?): Int = memScoped { get_Private(pvarPrivate?.getPointer(this)) }
    fun get_Common(pvarCommon: CPointer<*>?): Int = checkHresult(abiISClusProperty_19(ptr, pvarCommon))
    fun get_Common(pvarCommon: CValuesRef<*>?): Int = memScoped { get_Common(pvarCommon?.getPointer(this)) }
    fun get_Modified(pvarModified: CPointer<*>?): Int = checkHresult(abiISClusProperty_20(ptr, pvarModified))
    fun get_Modified(pvarModified: CValuesRef<*>?): Int = memScoped { get_Modified(pvarModified?.getPointer(this)) }
    fun UseDefaultValue(): Int = checkHresult(abiISClusProperty_21(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606feu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Length(pLength: COpaquePointer?): Int
    fun get_ValueCount(pCount: COpaquePointer?): Int
    fun get_Values(ppClusterPropertyValues: COpaquePointer?): Int
    fun get_Value(pvarValue: COpaquePointer?): Int
    fun get_Type(pType: COpaquePointer?): Int
    fun put_Type(Type: Int): Int
    fun get_Format(pFormat: COpaquePointer?): Int
    fun put_Format(Format: Int): Int
    fun get_ReadOnly(pvarReadOnly: COpaquePointer?): Int
    fun get_Private(pvarPrivate: COpaquePointer?): Int
    fun get_Common(pvarCommon: COpaquePointer?): Int
    fun get_Modified(pvarModified: COpaquePointer?): Int
    fun UseDefaultValue(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606feu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606feu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_ValueCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Values(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Value(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISClusPropertyImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISClusPropertyImpl).put_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Private(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Common(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).get_Modified(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusPropertyImpl).UseDefaultValue() } },
            ))
        }
    }
}

private fun abiISClusPropertyValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValue_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusPropertyValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValue_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISClusPropertyValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValue_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISClusPropertyValue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValue_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusPropertyValue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(pvarValue: CPointer<*>?): Int = checkHresult(abiISClusPropertyValue_7(ptr, pvarValue))
    fun get_Value(pvarValue: CValuesRef<*>?): Int = memScoped { get_Value(pvarValue?.getPointer(this)) }
    fun put_Value(varValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusPropertyValue_8(ptr, varValue))
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiISClusPropertyValue_9(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun put_Type(Type: Int): Int = checkHresult(abiISClusPropertyValue_10(ptr, Type))
    fun get_Format(pFormat: CPointer<*>?): Int = checkHresult(abiISClusPropertyValue_11(ptr, pFormat))
    fun get_Format(pFormat: CValuesRef<*>?): Int = memScoped { get_Format(pFormat?.getPointer(this)) }
    fun put_Format(Format: Int): Int = checkHresult(abiISClusPropertyValue_12(ptr, Format))
    fun get_Length(pLength: CPointer<*>?): Int = checkHresult(abiISClusPropertyValue_13(ptr, pLength))
    fun get_Length(pLength: CValuesRef<*>?): Int = memScoped { get_Length(pLength?.getPointer(this)) }
    fun get_DataCount(pCount: CPointer<*>?): Int = checkHresult(abiISClusPropertyValue_14(ptr, pCount))
    fun get_DataCount(pCount: CValuesRef<*>?): Int = memScoped { get_DataCount(pCount?.getPointer(this)) }
    fun get_Data(ppClusterPropertyValueData: CPointer<*>?): Int = checkHresult(abiISClusPropertyValue_15(ptr, ppClusterPropertyValueData))
    fun get_Data(ppClusterPropertyValueData: CValuesRef<*>?): Int = memScoped { get_Data(ppClusterPropertyValueData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6071au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPropertyValueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(pvarValue: COpaquePointer?): Int
    fun get_Type(pType: COpaquePointer?): Int
    fun put_Type(Type: Int): Int
    fun get_Format(pFormat: COpaquePointer?): Int
    fun put_Format(Format: Int): Int
    fun get_Length(pLength: COpaquePointer?): Int
    fun get_DataCount(pCount: COpaquePointer?): Int
    fun get_Data(ppClusterPropertyValueData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6071au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6071au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).get_Value(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISClusPropertyValueImpl).put_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).get_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISClusPropertyValueImpl).put_Format(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).get_DataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueImpl).get_Data(a0) } },
            ))
        }
    }
}

private fun abiISClusPropertyValueData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValueData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValueData_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusPropertyValueData_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusPropertyValueData_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusPropertyValueData(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusPropertyValueData_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusPropertyValueData_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pvarValue: CPointer<*>?): Int = checkHresult(abiISClusPropertyValueData_9(ptr, varIndex, pvarValue))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pvarValue: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, pvarValue?.getPointer(this)) }
    fun CreateItem(varValue: CValue<windows.win32.system.variant.VARIANT>, pvarData: CPointer<*>?): Int = checkHresult(abiISClusPropertyValueData_10(ptr, varValue, pvarData))
    fun CreateItem(varValue: CValue<windows.win32.system.variant.VARIANT>, pvarData: CValuesRef<*>?): Int = memScoped { CreateItem(varValue, pvarData?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusPropertyValueData_11(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6071eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPropertyValueDataImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6071eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6071eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueDataImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueDataImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueDataImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueDataImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueDataImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValueDataImpl).get__NewEnum(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiISClusPropertyValues_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValues_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusPropertyValues_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusPropertyValues_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiISClusPropertyValues_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusPropertyValues(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusPropertyValues_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusPropertyValues_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppPropertyValue: CPointer<*>?): Int = checkHresult(abiISClusPropertyValues_9(ptr, varIndex, ppPropertyValue))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppPropertyValue: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppPropertyValue?.getPointer(this)) }
    fun CreateItem(bstrName: CPointer<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>, ppPropertyValue: CPointer<*>?): Int = checkHresult(abiISClusPropertyValues_10(ptr, bstrName, varValue, ppPropertyValue))
    fun CreateItem(bstrName: CValuesRef<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>, ppPropertyValue: CValuesRef<*>?): Int = memScoped { CreateItem(bstrName?.getPointer(this), varValue, ppPropertyValue?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusPropertyValues_11(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6071cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusPropertyValuesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6071cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6071cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValuesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValuesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValuesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValuesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValuesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusPropertyValuesImpl).get__NewEnum(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiISClusRefObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusRefObject(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISClusRefObject_7(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60702u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusRefObjectImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Handle(phandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60702u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60702u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusRefObjectImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusRefObjectImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusRefObjectImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusRefObjectImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusRefObjectImpl).get_Handle(a0) } },
            ))
        }
    }
}

private fun abiISClusRegistryKeys_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusRegistryKeys_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusRegistryKeys_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusRegistryKeys_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusRegistryKeys_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusRegistryKeys_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusRegistryKeys(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusRegistryKeys_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusRegistryKeys_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusRegistryKeys_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrRegistryKey: CPointer<*>?): Int = checkHresult(abiISClusRegistryKeys_10(ptr, varIndex, pbstrRegistryKey))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrRegistryKey: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, pbstrRegistryKey?.getPointer(this)) }
    fun AddItem(bstrRegistryKey: CPointer<*>?): Int = checkHresult(abiISClusRegistryKeys_11(ptr, bstrRegistryKey))
    fun AddItem(bstrRegistryKey: CValuesRef<*>?): Int = memScoped { AddItem(bstrRegistryKey?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusRegistryKeys_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6072au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusRegistryKeysImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun AddItem(bstrRegistryKey: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6072au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6072au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusRegistryKeysImpl).AddItem(a0) } },
                null,
            ))
        }
    }
}

private fun abiISClusResDependencies_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResDependencies_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResDependencies_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResDependencies_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResDependencies_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISClusResDependencies_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusResDependencies_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResDependencies_14(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResDependencies(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResDependencies_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResDependencies_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResDependencies_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CPointer<*>?): Int = checkHresult(abiISClusResDependencies_10(ptr, varIndex, ppClusResource))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResource?.getPointer(this)) }
    fun CreateItem(bstrResourceName: CPointer<*>?, bstrResourceType: CPointer<*>?, dwFlags: Int, ppClusterResource: CPointer<*>?): Int = checkHresult(abiISClusResDependencies_11(ptr, bstrResourceName, bstrResourceType, dwFlags, ppClusterResource))
    fun CreateItem(bstrResourceName: CValuesRef<*>?, bstrResourceType: CValuesRef<*>?, dwFlags: Int, ppClusterResource: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceName?.getPointer(this), bstrResourceType?.getPointer(this), dwFlags, ppClusterResource?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResDependencies_12(ptr, varIndex))
    fun AddItem(pResource: CPointer<*>?): Int = checkHresult(abiISClusResDependencies_13(ptr, pResource))
    fun AddItem(pResource: CValuesRef<*>?): Int = memScoped { AddItem(pResource?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResDependencies_14(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60704u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResDependenciesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceName: COpaquePointer?, bstrResourceType: COpaquePointer?, dwFlags: Int, ppClusterResource: COpaquePointer?): Int
    fun AddItem(pResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60704u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60704u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).CreateItem(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependenciesImpl).AddItem(a0) } },
                null,
            ))
        }
    }
}

private fun abiISClusResDependents_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResDependents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResDependents_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResDependents_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResDependents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISClusResDependents_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusResDependents_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResDependents_14(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResDependents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResDependents_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResDependents_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResDependents_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CPointer<*>?): Int = checkHresult(abiISClusResDependents_10(ptr, varIndex, ppClusResource))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResource?.getPointer(this)) }
    fun CreateItem(bstrResourceName: CPointer<*>?, bstrResourceType: CPointer<*>?, dwFlags: Int, ppClusterResource: CPointer<*>?): Int = checkHresult(abiISClusResDependents_11(ptr, bstrResourceName, bstrResourceType, dwFlags, ppClusterResource))
    fun CreateItem(bstrResourceName: CValuesRef<*>?, bstrResourceType: CValuesRef<*>?, dwFlags: Int, ppClusterResource: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceName?.getPointer(this), bstrResourceType?.getPointer(this), dwFlags, ppClusterResource?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResDependents_12(ptr, varIndex))
    fun AddItem(pResource: CPointer<*>?): Int = checkHresult(abiISClusResDependents_13(ptr, pResource))
    fun AddItem(pResource: CValuesRef<*>?): Int = memScoped { AddItem(pResource?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResDependents_14(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6072eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResDependentsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceName: COpaquePointer?, bstrResourceType: COpaquePointer?, dwFlags: Int, ppClusterResource: COpaquePointer?): Int
    fun AddItem(pResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6072eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6072eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).CreateItem(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResDependentsImpl).AddItem(a0) } },
                null,
            ))
        }
    }
}

private fun abiISClusResGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroup_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResGroup_19(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiISClusResGroup_20(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiISClusResGroup_21(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResGroup_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusResGroup(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResGroup_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResGroup_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResGroup_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResGroup_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISClusResGroup_11(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusResGroup_12(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrGroupName: CPointer<*>?): Int = checkHresult(abiISClusResGroup_13(ptr, bstrGroupName))
    fun put_Name(bstrGroupName: CValuesRef<*>?): Int = memScoped { put_Name(bstrGroupName?.getPointer(this)) }
    fun get_State(dwState: CPointer<*>?): Int = checkHresult(abiISClusResGroup_14(ptr, dwState))
    fun get_State(dwState: CValuesRef<*>?): Int = memScoped { get_State(dwState?.getPointer(this)) }
    fun get_OwnerNode(ppOwnerNode: CPointer<*>?): Int = checkHresult(abiISClusResGroup_15(ptr, ppOwnerNode))
    fun get_OwnerNode(ppOwnerNode: CValuesRef<*>?): Int = memScoped { get_OwnerNode(ppOwnerNode?.getPointer(this)) }
    fun get_Resources(ppClusterGroupResources: CPointer<*>?): Int = checkHresult(abiISClusResGroup_16(ptr, ppClusterGroupResources))
    fun get_Resources(ppClusterGroupResources: CValuesRef<*>?): Int = memScoped { get_Resources(ppClusterGroupResources?.getPointer(this)) }
    fun get_PreferredOwnerNodes(ppOwnerNodes: CPointer<*>?): Int = checkHresult(abiISClusResGroup_17(ptr, ppOwnerNodes))
    fun get_PreferredOwnerNodes(ppOwnerNodes: CValuesRef<*>?): Int = memScoped { get_PreferredOwnerNodes(ppOwnerNodes?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiISClusResGroup_18(ptr))
    fun Online(varTimeout: CValue<windows.win32.system.variant.VARIANT>, varNode: CValue<windows.win32.system.variant.VARIANT>, pvarPending: CPointer<*>?): Int = checkHresult(abiISClusResGroup_19(ptr, varTimeout, varNode, pvarPending))
    fun Online(varTimeout: CValue<windows.win32.system.variant.VARIANT>, varNode: CValue<windows.win32.system.variant.VARIANT>, pvarPending: CValuesRef<*>?): Int = memScoped { Online(varTimeout, varNode, pvarPending?.getPointer(this)) }
    fun Move(varTimeout: CValue<windows.win32.system.variant.VARIANT>, varNode: CValue<windows.win32.system.variant.VARIANT>, pvarPending: CPointer<*>?): Int = checkHresult(abiISClusResGroup_20(ptr, varTimeout, varNode, pvarPending))
    fun Move(varTimeout: CValue<windows.win32.system.variant.VARIANT>, varNode: CValue<windows.win32.system.variant.VARIANT>, pvarPending: CValuesRef<*>?): Int = memScoped { Move(varTimeout, varNode, pvarPending?.getPointer(this)) }
    fun Offline(varTimeout: CValue<windows.win32.system.variant.VARIANT>, pvarPending: CPointer<*>?): Int = checkHresult(abiISClusResGroup_21(ptr, varTimeout, pvarPending))
    fun Offline(varTimeout: CValue<windows.win32.system.variant.VARIANT>, pvarPending: CValuesRef<*>?): Int = memScoped { Offline(varTimeout, pvarPending?.getPointer(this)) }
    fun get_Cluster(ppCluster: CPointer<*>?): Int = checkHresult(abiISClusResGroup_22(ptr, ppCluster))
    fun get_Cluster(ppCluster: CValuesRef<*>?): Int = memScoped { get_Cluster(ppCluster?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60706u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResGroupImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Handle(phandle: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrGroupName: COpaquePointer?): Int
    fun get_State(dwState: COpaquePointer?): Int
    fun get_OwnerNode(ppOwnerNode: COpaquePointer?): Int
    fun get_Resources(ppClusterGroupResources: COpaquePointer?): Int
    fun get_PreferredOwnerNodes(ppOwnerNodes: COpaquePointer?): Int
    fun Delete(): Int
    fun get_Cluster(ppCluster: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60706u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60706u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_OwnerNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_Resources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_PreferredOwnerNodes(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).Delete() } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupImpl).get_Cluster(a0) } },
            ))
        }
    }
}

private fun abiISClusResGroupPreferredOwnerNodes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroupPreferredOwnerNodes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroupPreferredOwnerNodes_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResGroupPreferredOwnerNodes_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResGroupPreferredOwnerNodes_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISClusResGroupPreferredOwnerNodes_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusResGroupPreferredOwnerNodes_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroupPreferredOwnerNodes_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResGroupPreferredOwnerNodes_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusResGroupPreferredOwnerNodes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CPointer<*>?): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_10(ptr, varIndex, ppNode))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppNode?.getPointer(this)) }
    fun InsertItem(pNode: CPointer<*>?, nPosition: Int): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_11(ptr, pNode, nPosition))
    fun InsertItem(pNode: CValuesRef<*>?, nPosition: Int): Int = memScoped { InsertItem(pNode?.getPointer(this), nPosition) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_12(ptr, varIndex))
    fun get_Modified(pvarModified: CPointer<*>?): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_13(ptr, pvarModified))
    fun get_Modified(pvarModified: CValuesRef<*>?): Int = memScoped { get_Modified(pvarModified?.getPointer(this)) }
    fun SaveChanges(): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_14(ptr))
    fun AddItem(pNode: CPointer<*>?): Int = checkHresult(abiISClusResGroupPreferredOwnerNodes_15(ptr, pNode))
    fun AddItem(pNode: CValuesRef<*>?): Int = memScoped { AddItem(pNode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e8u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResGroupPreferredOwnerNodesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun InsertItem(pNode: COpaquePointer?, nPosition: Int): Int
    fun get_Modified(pvarModified: COpaquePointer?): Int
    fun SaveChanges(): Int
    fun AddItem(pNode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e8u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606e8u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).InsertItem(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).get_Modified(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).SaveChanges() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupPreferredOwnerNodesImpl).AddItem(a0) } },
            ))
        }
    }
}

private fun abiISClusResGroupResources_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroupResources_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroupResources_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResGroupResources_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResGroupResources_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISClusResGroupResources_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResGroupResources(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResGroupResources_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResGroupResources_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResGroupResources_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CPointer<*>?): Int = checkHresult(abiISClusResGroupResources_10(ptr, varIndex, ppClusResource))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResource?.getPointer(this)) }
    fun CreateItem(bstrResourceName: CPointer<*>?, bstrResourceType: CPointer<*>?, dwFlags: Int, ppClusterResource: CPointer<*>?): Int = checkHresult(abiISClusResGroupResources_11(ptr, bstrResourceName, bstrResourceType, dwFlags, ppClusterResource))
    fun CreateItem(bstrResourceName: CValuesRef<*>?, bstrResourceType: CValuesRef<*>?, dwFlags: Int, ppClusterResource: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceName?.getPointer(this), bstrResourceType?.getPointer(this), dwFlags, ppClusterResource?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResGroupResources_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606eau, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResGroupResourcesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceName: COpaquePointer?, bstrResourceType: COpaquePointer?, dwFlags: Int, ppClusterResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606eau, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606eau, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISClusResGroupResourcesImpl).CreateItem(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiISClusResGroups_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroups_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResGroups_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResGroups_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResGroups_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISClusResGroups_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResGroups(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResGroups_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResGroups_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResGroups_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResGroup: CPointer<*>?): Int = checkHresult(abiISClusResGroups_10(ptr, varIndex, ppClusResGroup))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResGroup: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResGroup?.getPointer(this)) }
    fun CreateItem(bstrResourceGroupName: CPointer<*>?, ppResourceGroup: CPointer<*>?): Int = checkHresult(abiISClusResGroups_11(ptr, bstrResourceGroupName, ppResourceGroup))
    fun CreateItem(bstrResourceGroupName: CValuesRef<*>?, ppResourceGroup: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceGroupName?.getPointer(this), ppResourceGroup?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResGroups_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60708u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResGroupsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceGroupName: COpaquePointer?, ppResourceGroup: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60708u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60708u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISClusResGroupsImpl).CreateItem(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiISClusResPossibleOwnerNodes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResPossibleOwnerNodes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResPossibleOwnerNodes_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResPossibleOwnerNodes_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResPossibleOwnerNodes_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResPossibleOwnerNodes_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISClusResPossibleOwnerNodes_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusResPossibleOwnerNodes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResPossibleOwnerNodes_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResPossibleOwnerNodes_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResPossibleOwnerNodes_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CPointer<*>?): Int = checkHresult(abiISClusResPossibleOwnerNodes_10(ptr, varIndex, ppNode))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppNode?.getPointer(this)) }
    fun AddItem(pNode: CPointer<*>?): Int = checkHresult(abiISClusResPossibleOwnerNodes_11(ptr, pNode))
    fun AddItem(pNode: CValuesRef<*>?): Int = memScoped { AddItem(pNode?.getPointer(this)) }
    fun RemoveItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResPossibleOwnerNodes_12(ptr, varIndex))
    fun get_Modified(pvarModified: CPointer<*>?): Int = checkHresult(abiISClusResPossibleOwnerNodes_13(ptr, pvarModified))
    fun get_Modified(pvarModified: CValuesRef<*>?): Int = memScoped { get_Modified(pvarModified?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6070eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResPossibleOwnerNodesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun AddItem(pNode: COpaquePointer?): Int
    fun get_Modified(pvarModified: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6070eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6070eu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).AddItem(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResPossibleOwnerNodesImpl).get_Modified(a0) } },
            ))
        }
    }
}

private fun abiISClusResType_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResType_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResType_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusResType(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResType_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResType_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResType_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResType_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusResType_11(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiISClusResType_12(ptr))
    fun get_Cluster(ppCluster: CPointer<*>?): Int = checkHresult(abiISClusResType_13(ptr, ppCluster))
    fun get_Cluster(ppCluster: CValuesRef<*>?): Int = memScoped { get_Cluster(ppCluster?.getPointer(this)) }
    fun get_Resources(ppClusterResTypeResources: CPointer<*>?): Int = checkHresult(abiISClusResType_14(ptr, ppClusterResTypeResources))
    fun get_Resources(ppClusterResTypeResources: CValuesRef<*>?): Int = memScoped { get_Resources(ppClusterResTypeResources?.getPointer(this)) }
    fun get_PossibleOwnerNodes(ppOwnerNodes: CPointer<*>?): Int = checkHresult(abiISClusResType_15(ptr, ppOwnerNodes))
    fun get_PossibleOwnerNodes(ppOwnerNodes: CValuesRef<*>?): Int = memScoped { get_PossibleOwnerNodes(ppOwnerNodes?.getPointer(this)) }
    fun get_AvailableDisks(ppAvailableDisks: CPointer<*>?): Int = checkHresult(abiISClusResType_16(ptr, ppAvailableDisks))
    fun get_AvailableDisks(ppAvailableDisks: CValuesRef<*>?): Int = memScoped { get_AvailableDisks(ppAvailableDisks?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60710u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResTypeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun Delete(): Int
    fun get_Cluster(ppCluster: COpaquePointer?): Int
    fun get_Resources(ppClusterResTypeResources: COpaquePointer?): Int
    fun get_PossibleOwnerNodes(ppOwnerNodes: COpaquePointer?): Int
    fun get_AvailableDisks(ppAvailableDisks: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60710u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60710u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_Cluster(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_Resources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_PossibleOwnerNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeImpl).get_AvailableDisks(a0) } },
            ))
        }
    }
}

private fun abiISClusResTypePossibleOwnerNodes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResTypePossibleOwnerNodes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResTypePossibleOwnerNodes_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResTypePossibleOwnerNodes_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISClusResTypePossibleOwnerNodes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResTypePossibleOwnerNodes_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResTypePossibleOwnerNodes_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResTypePossibleOwnerNodes_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CPointer<*>?): Int = checkHresult(abiISClusResTypePossibleOwnerNodes_10(ptr, varIndex, ppNode))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppNode: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppNode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60718u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResTypePossibleOwnerNodesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60718u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60718u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResTypePossibleOwnerNodesImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiISClusResTypeResources_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResTypeResources_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResTypeResources_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResTypeResources_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResTypeResources_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiISClusResTypeResources_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResTypeResources(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResTypeResources_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResTypeResources_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResTypeResources_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CPointer<*>?): Int = checkHresult(abiISClusResTypeResources_10(ptr, varIndex, ppClusResource))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResource?.getPointer(this)) }
    fun CreateItem(bstrResourceName: CPointer<*>?, bstrGroupName: CPointer<*>?, dwFlags: Int, ppClusterResource: CPointer<*>?): Int = checkHresult(abiISClusResTypeResources_11(ptr, bstrResourceName, bstrGroupName, dwFlags, ppClusterResource))
    fun CreateItem(bstrResourceName: CValuesRef<*>?, bstrGroupName: CValuesRef<*>?, dwFlags: Int, ppClusterResource: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceName?.getPointer(this), bstrGroupName?.getPointer(this), dwFlags, ppClusterResource?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResTypeResources_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60714u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResTypeResourcesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceName: COpaquePointer?, bstrGroupName: COpaquePointer?, dwFlags: Int, ppClusterResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60714u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60714u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ISClusResTypeResourcesImpl).CreateItem(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiISClusResTypes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResTypes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResTypes_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResTypes_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResTypes_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4, address(a5))

private fun abiISClusResTypes_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResTypes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResTypes_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResTypes_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResTypes_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResType: CPointer<*>?): Int = checkHresult(abiISClusResTypes_10(ptr, varIndex, ppClusResType))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResType: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResType?.getPointer(this)) }
    fun CreateItem(bstrResourceTypeName: CPointer<*>?, bstrDisplayName: CPointer<*>?, bstrResourceTypeDll: CPointer<*>?, dwLooksAlivePollInterval: Int, dwIsAlivePollInterval: Int, ppResourceType: CPointer<*>?): Int = checkHresult(abiISClusResTypes_11(ptr, bstrResourceTypeName, bstrDisplayName, bstrResourceTypeDll, dwLooksAlivePollInterval, dwIsAlivePollInterval, ppResourceType))
    fun CreateItem(bstrResourceTypeName: CValuesRef<*>?, bstrDisplayName: CValuesRef<*>?, bstrResourceTypeDll: CValuesRef<*>?, dwLooksAlivePollInterval: Int, dwIsAlivePollInterval: Int, ppResourceType: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceTypeName?.getPointer(this), bstrDisplayName?.getPointer(this), bstrResourceTypeDll?.getPointer(this), dwLooksAlivePollInterval, dwIsAlivePollInterval, ppResourceType?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResTypes_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60712u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResTypesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceTypeName: COpaquePointer?, bstrDisplayName: COpaquePointer?, bstrResourceTypeDll: COpaquePointer?, dwLooksAlivePollInterval: Int, dwIsAlivePollInterval: Int, ppResourceType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60712u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60712u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as ISClusResTypesImpl).CreateItem(a0, a1, a2, a3, a4, a5) } },
                null,
            ))
        }
    }
}

private fun abiISClusResource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISClusResource_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResource_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResource_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISClusResource_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISClusResource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISClusResource_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResource_38(self: COpaquePointer?, a0: Int): Int = method(self, 38).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISClusResource(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResource_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResource_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResource_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISClusResource_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISClusResource_11(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISClusResource_12(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrResourceName: CPointer<*>?): Int = checkHresult(abiISClusResource_13(ptr, bstrResourceName))
    fun put_Name(bstrResourceName: CValuesRef<*>?): Int = memScoped { put_Name(bstrResourceName?.getPointer(this)) }
    fun get_State(dwState: CPointer<*>?): Int = checkHresult(abiISClusResource_14(ptr, dwState))
    fun get_State(dwState: CValuesRef<*>?): Int = memScoped { get_State(dwState?.getPointer(this)) }
    fun get_CoreFlag(dwCoreFlag: CPointer<*>?): Int = checkHresult(abiISClusResource_15(ptr, dwCoreFlag))
    fun get_CoreFlag(dwCoreFlag: CValuesRef<*>?): Int = memScoped { get_CoreFlag(dwCoreFlag?.getPointer(this)) }
    fun BecomeQuorumResource(bstrDevicePath: CPointer<*>?, lMaxLogSize: Int): Int = checkHresult(abiISClusResource_16(ptr, bstrDevicePath, lMaxLogSize))
    fun BecomeQuorumResource(bstrDevicePath: CValuesRef<*>?, lMaxLogSize: Int): Int = memScoped { BecomeQuorumResource(bstrDevicePath?.getPointer(this), lMaxLogSize) }
    fun Delete(): Int = checkHresult(abiISClusResource_17(ptr))
    fun Fail(): Int = checkHresult(abiISClusResource_18(ptr))
    fun Online(nTimeout: Int, pvarPending: CPointer<*>?): Int = checkHresult(abiISClusResource_19(ptr, nTimeout, pvarPending))
    fun Online(nTimeout: Int, pvarPending: CValuesRef<*>?): Int = memScoped { Online(nTimeout, pvarPending?.getPointer(this)) }
    fun Offline(nTimeout: Int, pvarPending: CPointer<*>?): Int = checkHresult(abiISClusResource_20(ptr, nTimeout, pvarPending))
    fun Offline(nTimeout: Int, pvarPending: CValuesRef<*>?): Int = memScoped { Offline(nTimeout, pvarPending?.getPointer(this)) }
    fun ChangeResourceGroup(pResourceGroup: CPointer<*>?): Int = checkHresult(abiISClusResource_21(ptr, pResourceGroup))
    fun ChangeResourceGroup(pResourceGroup: CValuesRef<*>?): Int = memScoped { ChangeResourceGroup(pResourceGroup?.getPointer(this)) }
    fun AddResourceNode(pNode: CPointer<*>?): Int = checkHresult(abiISClusResource_22(ptr, pNode))
    fun AddResourceNode(pNode: CValuesRef<*>?): Int = memScoped { AddResourceNode(pNode?.getPointer(this)) }
    fun RemoveResourceNode(pNode: CPointer<*>?): Int = checkHresult(abiISClusResource_23(ptr, pNode))
    fun RemoveResourceNode(pNode: CValuesRef<*>?): Int = memScoped { RemoveResourceNode(pNode?.getPointer(this)) }
    fun CanResourceBeDependent(pResource: CPointer<*>?, pvarDependent: CPointer<*>?): Int = checkHresult(abiISClusResource_24(ptr, pResource, pvarDependent))
    fun CanResourceBeDependent(pResource: CValuesRef<*>?, pvarDependent: CValuesRef<*>?): Int = memScoped { CanResourceBeDependent(pResource?.getPointer(this), pvarDependent?.getPointer(this)) }
    fun get_PossibleOwnerNodes(ppOwnerNodes: CPointer<*>?): Int = checkHresult(abiISClusResource_25(ptr, ppOwnerNodes))
    fun get_PossibleOwnerNodes(ppOwnerNodes: CValuesRef<*>?): Int = memScoped { get_PossibleOwnerNodes(ppOwnerNodes?.getPointer(this)) }
    fun get_Dependencies(ppResDependencies: CPointer<*>?): Int = checkHresult(abiISClusResource_26(ptr, ppResDependencies))
    fun get_Dependencies(ppResDependencies: CValuesRef<*>?): Int = memScoped { get_Dependencies(ppResDependencies?.getPointer(this)) }
    fun get_Dependents(ppResDependents: CPointer<*>?): Int = checkHresult(abiISClusResource_27(ptr, ppResDependents))
    fun get_Dependents(ppResDependents: CValuesRef<*>?): Int = memScoped { get_Dependents(ppResDependents?.getPointer(this)) }
    fun get_Group(ppResGroup: CPointer<*>?): Int = checkHresult(abiISClusResource_28(ptr, ppResGroup))
    fun get_Group(ppResGroup: CValuesRef<*>?): Int = memScoped { get_Group(ppResGroup?.getPointer(this)) }
    fun get_OwnerNode(ppOwnerNode: CPointer<*>?): Int = checkHresult(abiISClusResource_29(ptr, ppOwnerNode))
    fun get_OwnerNode(ppOwnerNode: CValuesRef<*>?): Int = memScoped { get_OwnerNode(ppOwnerNode?.getPointer(this)) }
    fun get_Cluster(ppCluster: CPointer<*>?): Int = checkHresult(abiISClusResource_30(ptr, ppCluster))
    fun get_Cluster(ppCluster: CValuesRef<*>?): Int = memScoped { get_Cluster(ppCluster?.getPointer(this)) }
    fun get_ClassInfo(prcClassInfo: CPointer<*>?): Int = checkHresult(abiISClusResource_31(ptr, prcClassInfo))
    fun get_ClassInfo(prcClassInfo: CValuesRef<*>?): Int = memScoped { get_ClassInfo(prcClassInfo?.getPointer(this)) }
    fun get_Disk(ppDisk: CPointer<*>?): Int = checkHresult(abiISClusResource_32(ptr, ppDisk))
    fun get_Disk(ppDisk: CValuesRef<*>?): Int = memScoped { get_Disk(ppDisk?.getPointer(this)) }
    fun get_RegistryKeys(ppRegistryKeys: CPointer<*>?): Int = checkHresult(abiISClusResource_33(ptr, ppRegistryKeys))
    fun get_RegistryKeys(ppRegistryKeys: CValuesRef<*>?): Int = memScoped { get_RegistryKeys(ppRegistryKeys?.getPointer(this)) }
    fun get_CryptoKeys(ppCryptoKeys: CPointer<*>?): Int = checkHresult(abiISClusResource_34(ptr, ppCryptoKeys))
    fun get_CryptoKeys(ppCryptoKeys: CValuesRef<*>?): Int = memScoped { get_CryptoKeys(ppCryptoKeys?.getPointer(this)) }
    fun get_TypeName(pbstrTypeName: CPointer<*>?): Int = checkHresult(abiISClusResource_35(ptr, pbstrTypeName))
    fun get_TypeName(pbstrTypeName: CValuesRef<*>?): Int = memScoped { get_TypeName(pbstrTypeName?.getPointer(this)) }
    fun get_Type(ppResourceType: CPointer<*>?): Int = checkHresult(abiISClusResource_36(ptr, ppResourceType))
    fun get_Type(ppResourceType: CValuesRef<*>?): Int = memScoped { get_Type(ppResourceType?.getPointer(this)) }
    fun get_MaintenanceMode(pbMaintenanceMode: CPointer<*>?): Int = checkHresult(abiISClusResource_37(ptr, pbMaintenanceMode))
    fun get_MaintenanceMode(pbMaintenanceMode: CValuesRef<*>?): Int = memScoped { get_MaintenanceMode(pbMaintenanceMode?.getPointer(this)) }
    fun put_MaintenanceMode(bMaintenanceMode: Int): Int = checkHresult(abiISClusResource_38(ptr, bMaintenanceMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6070au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResourceImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Handle(phandle: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrResourceName: COpaquePointer?): Int
    fun get_State(dwState: COpaquePointer?): Int
    fun get_CoreFlag(dwCoreFlag: COpaquePointer?): Int
    fun BecomeQuorumResource(bstrDevicePath: COpaquePointer?, lMaxLogSize: Int): Int
    fun Delete(): Int
    fun Fail(): Int
    fun Online(nTimeout: Int, pvarPending: COpaquePointer?): Int
    fun Offline(nTimeout: Int, pvarPending: COpaquePointer?): Int
    fun ChangeResourceGroup(pResourceGroup: COpaquePointer?): Int
    fun AddResourceNode(pNode: COpaquePointer?): Int
    fun RemoveResourceNode(pNode: COpaquePointer?): Int
    fun CanResourceBeDependent(pResource: COpaquePointer?, pvarDependent: COpaquePointer?): Int
    fun get_PossibleOwnerNodes(ppOwnerNodes: COpaquePointer?): Int
    fun get_Dependencies(ppResDependencies: COpaquePointer?): Int
    fun get_Dependents(ppResDependents: COpaquePointer?): Int
    fun get_Group(ppResGroup: COpaquePointer?): Int
    fun get_OwnerNode(ppOwnerNode: COpaquePointer?): Int
    fun get_Cluster(ppCluster: COpaquePointer?): Int
    fun get_ClassInfo(prcClassInfo: COpaquePointer?): Int
    fun get_Disk(ppDisk: COpaquePointer?): Int
    fun get_RegistryKeys(ppRegistryKeys: COpaquePointer?): Int
    fun get_CryptoKeys(ppCryptoKeys: COpaquePointer?): Int
    fun get_TypeName(pbstrTypeName: COpaquePointer?): Int
    fun get_Type(ppResourceType: COpaquePointer?): Int
    fun get_MaintenanceMode(pbMaintenanceMode: COpaquePointer?): Int
    fun put_MaintenanceMode(bMaintenanceMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6070au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6070au, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_CoreFlag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISClusResourceImpl).BecomeQuorumResource(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).Fail() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).Online(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).Offline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).ChangeResourceGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).AddResourceNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).RemoveResourceNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).CanResourceBeDependent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_PossibleOwnerNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Dependencies(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Dependents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Group(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_OwnerNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Cluster(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_ClassInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Disk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_RegistryKeys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_CryptoKeys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_TypeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourceImpl).get_MaintenanceMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISClusResourceImpl).put_MaintenanceMode(a0) } },
            ))
        }
    }
}

private fun abiISClusResources_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResources_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusResources_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusResources_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusResources_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiISClusResources_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ISClusResources(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusResources_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusResources_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusResources_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CPointer<*>?): Int = checkHresult(abiISClusResources_10(ptr, varIndex, ppClusResource))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, ppClusResource: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, ppClusResource?.getPointer(this)) }
    fun CreateItem(bstrResourceName: CPointer<*>?, bstrResourceType: CPointer<*>?, bstrGroupName: CPointer<*>?, dwFlags: Int, ppClusterResource: CPointer<*>?): Int = checkHresult(abiISClusResources_11(ptr, bstrResourceName, bstrResourceType, bstrGroupName, dwFlags, ppClusterResource))
    fun CreateItem(bstrResourceName: CValuesRef<*>?, bstrResourceType: CValuesRef<*>?, bstrGroupName: CValuesRef<*>?, dwFlags: Int, ppClusterResource: CValuesRef<*>?): Int = memScoped { CreateItem(bstrResourceName?.getPointer(this), bstrResourceType?.getPointer(this), bstrGroupName?.getPointer(this), dwFlags, ppClusterResource?.getPointer(this)) }
    fun DeleteItem(varIndex: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISClusResources_12(ptr, varIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6070cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusResourcesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun CreateItem(bstrResourceName: COpaquePointer?, bstrResourceType: COpaquePointer?, bstrGroupName: COpaquePointer?, dwFlags: Int, ppClusterResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e6070cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e6070cu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISClusResourcesImpl).CreateItem(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiISClusScsiAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusScsiAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusScsiAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusScsiAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusScsiAddress(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PortNumber(pvarPortNumber: CPointer<*>?): Int = checkHresult(abiISClusScsiAddress_7(ptr, pvarPortNumber))
    fun get_PortNumber(pvarPortNumber: CValuesRef<*>?): Int = memScoped { get_PortNumber(pvarPortNumber?.getPointer(this)) }
    fun get_PathId(pvarPathId: CPointer<*>?): Int = checkHresult(abiISClusScsiAddress_8(ptr, pvarPathId))
    fun get_PathId(pvarPathId: CValuesRef<*>?): Int = memScoped { get_PathId(pvarPathId?.getPointer(this)) }
    fun get_TargetId(pvarTargetId: CPointer<*>?): Int = checkHresult(abiISClusScsiAddress_9(ptr, pvarTargetId))
    fun get_TargetId(pvarTargetId: CValuesRef<*>?): Int = memScoped { get_TargetId(pvarTargetId?.getPointer(this)) }
    fun get_Lun(pvarLun: CPointer<*>?): Int = checkHresult(abiISClusScsiAddress_10(ptr, pvarLun))
    fun get_Lun(pvarLun: CValuesRef<*>?): Int = memScoped { get_Lun(pvarLun?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60728u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusScsiAddressImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PortNumber(pvarPortNumber: COpaquePointer?): Int
    fun get_PathId(pvarPathId: COpaquePointer?): Int
    fun get_TargetId(pvarTargetId: COpaquePointer?): Int
    fun get_Lun(pvarLun: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60728u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60728u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).get_PortNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).get_PathId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).get_TargetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusScsiAddressImpl).get_Lun(a0) } },
            ))
        }
    }
}

private fun abiISClusVersion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusVersion_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusVersion(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(pbstrClusterName: CPointer<*>?): Int = checkHresult(abiISClusVersion_7(ptr, pbstrClusterName))
    fun get_Name(pbstrClusterName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrClusterName?.getPointer(this)) }
    fun get_MajorVersion(pnMajorVersion: CPointer<*>?): Int = checkHresult(abiISClusVersion_8(ptr, pnMajorVersion))
    fun get_MajorVersion(pnMajorVersion: CValuesRef<*>?): Int = memScoped { get_MajorVersion(pnMajorVersion?.getPointer(this)) }
    fun get_MinorVersion(pnMinorVersion: CPointer<*>?): Int = checkHresult(abiISClusVersion_9(ptr, pnMinorVersion))
    fun get_MinorVersion(pnMinorVersion: CValuesRef<*>?): Int = memScoped { get_MinorVersion(pnMinorVersion?.getPointer(this)) }
    fun get_BuildNumber(pnBuildNumber: CPointer<*>?): Int = checkHresult(abiISClusVersion_10(ptr, pnBuildNumber))
    fun get_BuildNumber(pnBuildNumber: CValuesRef<*>?): Int = memScoped { get_BuildNumber(pnBuildNumber?.getPointer(this)) }
    fun get_VendorId(pbstrVendorId: CPointer<*>?): Int = checkHresult(abiISClusVersion_11(ptr, pbstrVendorId))
    fun get_VendorId(pbstrVendorId: CValuesRef<*>?): Int = memScoped { get_VendorId(pbstrVendorId?.getPointer(this)) }
    fun get_CSDVersion(pbstrCSDVersion: CPointer<*>?): Int = checkHresult(abiISClusVersion_12(ptr, pbstrCSDVersion))
    fun get_CSDVersion(pbstrCSDVersion: CValuesRef<*>?): Int = memScoped { get_CSDVersion(pbstrCSDVersion?.getPointer(this)) }
    fun get_ClusterHighestVersion(pnClusterHighestVersion: CPointer<*>?): Int = checkHresult(abiISClusVersion_13(ptr, pnClusterHighestVersion))
    fun get_ClusterHighestVersion(pnClusterHighestVersion: CValuesRef<*>?): Int = memScoped { get_ClusterHighestVersion(pnClusterHighestVersion?.getPointer(this)) }
    fun get_ClusterLowestVersion(pnClusterLowestVersion: CPointer<*>?): Int = checkHresult(abiISClusVersion_14(ptr, pnClusterLowestVersion))
    fun get_ClusterLowestVersion(pnClusterLowestVersion: CValuesRef<*>?): Int = memScoped { get_ClusterLowestVersion(pnClusterLowestVersion?.getPointer(this)) }
    fun get_Flags(pnFlags: CPointer<*>?): Int = checkHresult(abiISClusVersion_15(ptr, pnFlags))
    fun get_Flags(pnFlags: CValuesRef<*>?): Int = memScoped { get_Flags(pnFlags?.getPointer(this)) }
    fun get_MixedVersion(pvarMixedVersion: CPointer<*>?): Int = checkHresult(abiISClusVersion_16(ptr, pvarMixedVersion))
    fun get_MixedVersion(pvarMixedVersion: CValuesRef<*>?): Int = memScoped { get_MixedVersion(pvarMixedVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60716u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusVersionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(pbstrClusterName: COpaquePointer?): Int
    fun get_MajorVersion(pnMajorVersion: COpaquePointer?): Int
    fun get_MinorVersion(pnMinorVersion: COpaquePointer?): Int
    fun get_BuildNumber(pnBuildNumber: COpaquePointer?): Int
    fun get_VendorId(pbstrVendorId: COpaquePointer?): Int
    fun get_CSDVersion(pbstrCSDVersion: COpaquePointer?): Int
    fun get_ClusterHighestVersion(pnClusterHighestVersion: COpaquePointer?): Int
    fun get_ClusterLowestVersion(pnClusterLowestVersion: COpaquePointer?): Int
    fun get_Flags(pnFlags: COpaquePointer?): Int
    fun get_MixedVersion(pvarMixedVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e60716u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e60716u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_MajorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_MinorVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_BuildNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_VendorId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_CSDVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_ClusterHighestVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_ClusterLowestVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusVersionImpl).get_MixedVersion(a0) } },
            ))
        }
    }
}

private fun abiISCluster_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISCluster_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISCluster_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISCluster(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_CommonProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISCluster_7(ptr, ppProperties))
    fun get_CommonProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISCluster_8(ptr, ppProperties))
    fun get_PrivateProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateProperties(ppProperties?.getPointer(this)) }
    fun get_CommonROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISCluster_9(ptr, ppProperties))
    fun get_CommonROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_CommonROProperties(ppProperties?.getPointer(this)) }
    fun get_PrivateROProperties(ppProperties: CPointer<*>?): Int = checkHresult(abiISCluster_10(ptr, ppProperties))
    fun get_PrivateROProperties(ppProperties: CValuesRef<*>?): Int = memScoped { get_PrivateROProperties(ppProperties?.getPointer(this)) }
    fun get_Handle(phandle: CPointer<*>?): Int = checkHresult(abiISCluster_11(ptr, phandle))
    fun get_Handle(phandle: CValuesRef<*>?): Int = memScoped { get_Handle(phandle?.getPointer(this)) }
    fun Open(bstrClusterName: CPointer<*>?): Int = checkHresult(abiISCluster_12(ptr, bstrClusterName))
    fun Open(bstrClusterName: CValuesRef<*>?): Int = memScoped { Open(bstrClusterName?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiISCluster_13(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun put_Name(bstrClusterName: CPointer<*>?): Int = checkHresult(abiISCluster_14(ptr, bstrClusterName))
    fun put_Name(bstrClusterName: CValuesRef<*>?): Int = memScoped { put_Name(bstrClusterName?.getPointer(this)) }
    fun get_Version(ppClusVersion: CPointer<*>?): Int = checkHresult(abiISCluster_15(ptr, ppClusVersion))
    fun get_Version(ppClusVersion: CValuesRef<*>?): Int = memScoped { get_Version(ppClusVersion?.getPointer(this)) }
    fun put_QuorumResource(pClusterResource: CPointer<*>?): Int = checkHresult(abiISCluster_16(ptr, pClusterResource))
    fun put_QuorumResource(pClusterResource: CValuesRef<*>?): Int = memScoped { put_QuorumResource(pClusterResource?.getPointer(this)) }
    fun get_QuorumResource(pClusterResource: CPointer<*>?): Int = checkHresult(abiISCluster_17(ptr, pClusterResource))
    fun get_QuorumResource(pClusterResource: CValuesRef<*>?): Int = memScoped { get_QuorumResource(pClusterResource?.getPointer(this)) }
    fun get_QuorumLogSize(pnLogSize: CPointer<*>?): Int = checkHresult(abiISCluster_18(ptr, pnLogSize))
    fun get_QuorumLogSize(pnLogSize: CValuesRef<*>?): Int = memScoped { get_QuorumLogSize(pnLogSize?.getPointer(this)) }
    fun put_QuorumLogSize(nLogSize: Int): Int = checkHresult(abiISCluster_19(ptr, nLogSize))
    fun get_QuorumPath(ppPath: CPointer<*>?): Int = checkHresult(abiISCluster_20(ptr, ppPath))
    fun get_QuorumPath(ppPath: CValuesRef<*>?): Int = memScoped { get_QuorumPath(ppPath?.getPointer(this)) }
    fun put_QuorumPath(pPath: CPointer<*>?): Int = checkHresult(abiISCluster_21(ptr, pPath))
    fun put_QuorumPath(pPath: CValuesRef<*>?): Int = memScoped { put_QuorumPath(pPath?.getPointer(this)) }
    fun get_Nodes(ppNodes: CPointer<*>?): Int = checkHresult(abiISCluster_22(ptr, ppNodes))
    fun get_Nodes(ppNodes: CValuesRef<*>?): Int = memScoped { get_Nodes(ppNodes?.getPointer(this)) }
    fun get_ResourceGroups(ppClusterResourceGroups: CPointer<*>?): Int = checkHresult(abiISCluster_23(ptr, ppClusterResourceGroups))
    fun get_ResourceGroups(ppClusterResourceGroups: CValuesRef<*>?): Int = memScoped { get_ResourceGroups(ppClusterResourceGroups?.getPointer(this)) }
    fun get_Resources(ppClusterResources: CPointer<*>?): Int = checkHresult(abiISCluster_24(ptr, ppClusterResources))
    fun get_Resources(ppClusterResources: CValuesRef<*>?): Int = memScoped { get_Resources(ppClusterResources?.getPointer(this)) }
    fun get_ResourceTypes(ppResourceTypes: CPointer<*>?): Int = checkHresult(abiISCluster_25(ptr, ppResourceTypes))
    fun get_ResourceTypes(ppResourceTypes: CValuesRef<*>?): Int = memScoped { get_ResourceTypes(ppResourceTypes?.getPointer(this)) }
    fun get_Networks(ppNetworks: CPointer<*>?): Int = checkHresult(abiISCluster_26(ptr, ppNetworks))
    fun get_Networks(ppNetworks: CValuesRef<*>?): Int = memScoped { get_Networks(ppNetworks?.getPointer(this)) }
    fun get_NetInterfaces(ppNetInterfaces: CPointer<*>?): Int = checkHresult(abiISCluster_27(ptr, ppNetInterfaces))
    fun get_NetInterfaces(ppNetInterfaces: CValuesRef<*>?): Int = memScoped { get_NetInterfaces(ppNetInterfaces?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e4u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_CommonProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateProperties(ppProperties: COpaquePointer?): Int
    fun get_CommonROProperties(ppProperties: COpaquePointer?): Int
    fun get_PrivateROProperties(ppProperties: COpaquePointer?): Int
    fun get_Handle(phandle: COpaquePointer?): Int
    fun Open(bstrClusterName: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun put_Name(bstrClusterName: COpaquePointer?): Int
    fun get_Version(ppClusVersion: COpaquePointer?): Int
    fun put_QuorumResource(pClusterResource: COpaquePointer?): Int
    fun get_QuorumResource(pClusterResource: COpaquePointer?): Int
    fun get_QuorumLogSize(pnLogSize: COpaquePointer?): Int
    fun put_QuorumLogSize(nLogSize: Int): Int
    fun get_QuorumPath(ppPath: COpaquePointer?): Int
    fun put_QuorumPath(pPath: COpaquePointer?): Int
    fun get_Nodes(ppNodes: COpaquePointer?): Int
    fun get_ResourceGroups(ppClusterResourceGroups: COpaquePointer?): Int
    fun get_Resources(ppClusterResources: COpaquePointer?): Int
    fun get_ResourceTypes(ppResourceTypes: COpaquePointer?): Int
    fun get_Networks(ppNetworks: COpaquePointer?): Int
    fun get_NetInterfaces(ppNetInterfaces: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e4u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606e4u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_CommonProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_PrivateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_CommonROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_PrivateROProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).put_QuorumResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_QuorumResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_QuorumLogSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISClusterImpl).put_QuorumLogSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_QuorumPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).put_QuorumPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_Nodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_ResourceGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_Resources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_ResourceTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_Networks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterImpl).get_NetInterfaces(a0) } },
            ))
        }
    }
}

private fun abiISClusterNames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusterNames_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISClusterNames_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISClusterNames_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiISClusterNames_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISClusterNames(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISClusterNames_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISClusterNames_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISClusterNames_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrClusterName: CPointer<*>?): Int = checkHresult(abiISClusterNames_10(ptr, varIndex, pbstrClusterName))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrClusterName: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, pbstrClusterName?.getPointer(this)) }
    fun get_DomainName(pbstrDomainName: CPointer<*>?): Int = checkHresult(abiISClusterNames_11(ptr, pbstrDomainName))
    fun get_DomainName(pbstrDomainName: CValuesRef<*>?): Int = memScoped { get_DomainName(pbstrDomainName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606ecu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISClusterNamesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int
    fun get_DomainName(pbstrDomainName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606ecu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606ecu, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).Refresh() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISClusterNamesImpl).get_DomainName(a0) } },
            ))
        }
    }
}

private fun abiISDomainNames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISDomainNames_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISDomainNames_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISDomainNames_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class ISDomainNames(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(plCount: CPointer<*>?): Int = checkHresult(abiISDomainNames_7(ptr, plCount))
    fun get_Count(plCount: CValuesRef<*>?): Int = memScoped { get_Count(plCount?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiISDomainNames_8(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Refresh(): Int = checkHresult(abiISDomainNames_9(ptr))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrDomainName: CPointer<*>?): Int = checkHresult(abiISDomainNames_10(ptr, varIndex, pbstrDomainName))
    fun get_Item(varIndex: CValue<windows.win32.system.variant.VARIANT>, pbstrDomainName: CValuesRef<*>?): Int = memScoped { get_Item(varIndex, pbstrDomainName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e2u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)
    }
}

interface ISDomainNamesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(plCount: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Refresh(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2e606e2u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2e606e2u, 0x2631u, 0x11d1u, 0x89f100a0c90d061euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISDomainNamesImpl).Refresh() } },
                null,
            ))
        }
    }
}

private fun abiIWCContextMenuCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4.toInt())

open class IWCContextMenuCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddExtensionMenuItem(lpszName: CPointer<*>?, lpszStatusBarText: CPointer<*>?, nCommandID: UInt, nSubmenuCommandID: UInt, uFlags: UInt): Int = checkHresult(abiIWCContextMenuCallback_3(ptr, lpszName, lpszStatusBarText, nCommandID, nSubmenuCommandID, uFlags))
    fun AddExtensionMenuItem(lpszName: CValuesRef<*>?, lpszStatusBarText: CValuesRef<*>?, nCommandID: UInt, nSubmenuCommandID: UInt, uFlags: UInt): Int = memScoped { AddExtensionMenuItem(lpszName?.getPointer(this), lpszStatusBarText?.getPointer(this), nCommandID, nSubmenuCommandID, uFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede64u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWCContextMenuCallbackImpl {
    fun AddExtensionMenuItem(lpszName: COpaquePointer?, lpszStatusBarText: COpaquePointer?, nCommandID: UInt, nSubmenuCommandID: UInt, uFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede64u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede64u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt -> implemented(self) { (it as IWCContextMenuCallbackImpl).AddExtensionMenuItem(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWCPropertySheetCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWCPropertySheetCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPropertySheetPage(hpage: CPointer<*>?): Int = checkHresult(abiIWCPropertySheetCallback_3(ptr, hpage))
    fun AddPropertySheetPage(hpage: CValuesRef<*>?): Int = memScoped { AddPropertySheetPage(hpage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede60u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWCPropertySheetCallbackImpl {
    fun AddPropertySheetPage(hpage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede60u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede60u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWCPropertySheetCallbackImpl).AddPropertySheetPage(a0) } },
            ))
        }
    }
}

private fun abiIWCWizard97Callback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWCWizard97Callback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWCWizard97Callback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddWizard97Page(hpage: CPointer<*>?): Int = checkHresult(abiIWCWizard97Callback_3(ptr, hpage))
    fun AddWizard97Page(hpage: CValuesRef<*>?): Int = memScoped { AddWizard97Page(hpage?.getPointer(this)) }
    fun EnableNext(hpage: CPointer<*>?, bEnable: Int): Int = checkHresult(abiIWCWizard97Callback_4(ptr, hpage, bEnable))
    fun EnableNext(hpage: CValuesRef<*>?, bEnable: Int): Int = memScoped { EnableNext(hpage?.getPointer(this), bEnable) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede67u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWCWizard97CallbackImpl {
    fun AddWizard97Page(hpage: COpaquePointer?): Int
    fun EnableNext(hpage: COpaquePointer?, bEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede67u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede67u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWCWizard97CallbackImpl).AddWizard97Page(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWCWizard97CallbackImpl).EnableNext(a0, a1) } },
            ))
        }
    }
}

private fun abiIWCWizardCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWCWizardCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWCWizardCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddWizardPage(hpage: CPointer<*>?): Int = checkHresult(abiIWCWizardCallback_3(ptr, hpage))
    fun AddWizardPage(hpage: CValuesRef<*>?): Int = memScoped { AddWizardPage(hpage?.getPointer(this)) }
    fun EnableNext(hpage: CPointer<*>?, bEnable: Int): Int = checkHresult(abiIWCWizardCallback_4(ptr, hpage, bEnable))
    fun EnableNext(hpage: CValuesRef<*>?, bEnable: Int): Int = memScoped { EnableNext(hpage?.getPointer(this), bEnable) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede62u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWCWizardCallbackImpl {
    fun AddWizardPage(hpage: COpaquePointer?): Int
    fun EnableNext(hpage: COpaquePointer?, bEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede62u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede62u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWCWizardCallbackImpl).AddWizardPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWCWizardCallbackImpl).EnableNext(a0, a1) } },
            ))
        }
    }
}

private fun abiIWEExtendContextMenu_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWEExtendContextMenu(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddContextMenuItems(piData: CPointer<*>?, piCallback: CPointer<*>?): Int = checkHresult(abiIWEExtendContextMenu_3(ptr, piData, piCallback))
    fun AddContextMenuItems(piData: CValuesRef<*>?, piCallback: CValuesRef<*>?): Int = memScoped { AddContextMenuItems(piData?.getPointer(this), piCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede65u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWEExtendContextMenuImpl {
    fun AddContextMenuItems(piData: COpaquePointer?, piCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede65u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede65u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWEExtendContextMenuImpl).AddContextMenuItems(a0, a1) } },
            ))
        }
    }
}

private fun abiIWEExtendPropertySheet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWEExtendPropertySheet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePropertySheetPages(piData: CPointer<*>?, piCallback: CPointer<*>?): Int = checkHresult(abiIWEExtendPropertySheet_3(ptr, piData, piCallback))
    fun CreatePropertySheetPages(piData: CValuesRef<*>?, piCallback: CValuesRef<*>?): Int = memScoped { CreatePropertySheetPages(piData?.getPointer(this), piCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede61u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWEExtendPropertySheetImpl {
    fun CreatePropertySheetPages(piData: COpaquePointer?, piCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede61u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede61u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWEExtendPropertySheetImpl).CreatePropertySheetPages(a0, a1) } },
            ))
        }
    }
}

private fun abiIWEExtendWizard_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWEExtendWizard(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateWizardPages(piData: CPointer<*>?, piCallback: CPointer<*>?): Int = checkHresult(abiIWEExtendWizard_3(ptr, piData, piCallback))
    fun CreateWizardPages(piData: CValuesRef<*>?, piCallback: CValuesRef<*>?): Int = memScoped { CreateWizardPages(piData?.getPointer(this), piCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede63u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWEExtendWizardImpl {
    fun CreateWizardPages(piData: COpaquePointer?, piCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede63u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede63u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWEExtendWizardImpl).CreateWizardPages(a0, a1) } },
            ))
        }
    }
}

private fun abiIWEExtendWizard97_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWEExtendWizard97(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateWizard97Pages(piData: CPointer<*>?, piCallback: CPointer<*>?): Int = checkHresult(abiIWEExtendWizard97_3(ptr, piData, piCallback))
    fun CreateWizard97Pages(piData: CValuesRef<*>?, piCallback: CValuesRef<*>?): Int = memScoped { CreateWizard97Pages(piData?.getPointer(this), piCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede68u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWEExtendWizard97Impl {
    fun CreateWizard97Pages(piData: COpaquePointer?, piCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede68u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede68u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWEExtendWizard97Impl).CreateWizard97Pages(a0, a1) } },
            ))
        }
    }
}

private fun abiIWEInvokeCommand_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWEInvokeCommand(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InvokeCommand(nCommandID: UInt, piData: CPointer<*>?): Int = checkHresult(abiIWEInvokeCommand_3(ptr, nCommandID, piData))
    fun InvokeCommand(nCommandID: UInt, piData: CValuesRef<*>?): Int = memScoped { InvokeCommand(nCommandID, piData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede66u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)
    }
}

interface IWEInvokeCommandImpl {
    fun InvokeCommand(nCommandID: UInt, piData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97dede66u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97dede66u, 0xfc6bu, 0x11cfu, 0xb5f500a0c90ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWEInvokeCommandImpl).InvokeCommand(a0, a1) } },
            ))
        }
    }
}

typealias LOG_LEVEL = Int

const val LOG_INFORMATION: Int = 0

const val LOG_WARNING: Int = 1

const val LOG_ERROR: Int = 2

const val LOG_SEVERE: Int = 3

typealias MAINTENANCE_MODE_TYPE_ENUM = Int

const val MaintenanceModeTypeDisableIsAliveCheck: Int = 1

const val MaintenanceModeTypeOfflineResource: Int = 2

const val MaintenanceModeTypeUnclusterResource: Int = 3

class MONITOR_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var LastUpdate: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var State: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ActiveResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ResmonStop: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias NODE_CLUSTER_STATE = Int

const val ClusterStateNotInstalled: Int = 0

const val ClusterStateNotConfigured: Int = 1

const val ClusterStateNotRunning: Int = 3

const val ClusterStateRunning: Int = 19

class NOTIFY_FILTER_AND_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwObjectType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FilterFlags: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class NodeSriovInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var VFTotal: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VFUsed: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var QPTotal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var QPUsed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NodeUtilizationInfoElement(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Id: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var AvailableMemory: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var AvailableMemoryAfterReclamation: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias PLACEMENT_OPTIONS = Int

const val PLACEMENT_OPTIONS_MIN_VALUE: Int = 0

const val PLACEMENT_OPTIONS_DEFAULT_PLACEMENT_OPTIONS: Int = 0

const val PLACEMENT_OPTIONS_DISABLE_CSV_VM_DEPENDENCY: Int = 1

const val PLACEMENT_OPTIONS_CONSIDER_OFFLINE_VMS: Int = 2

const val PLACEMENT_OPTIONS_DONT_USE_MEMORY: Int = 4

const val PLACEMENT_OPTIONS_DONT_USE_CPU: Int = 8

const val PLACEMENT_OPTIONS_DONT_USE_LOCAL_TEMP_DISK: Int = 16

const val PLACEMENT_OPTIONS_DONT_RESUME_VMS_WITH_EXISTING_TEMP_DISK: Int = 32

const val PLACEMENT_OPTIONS_SAVE_VMS_WITH_LOCAL_DISK_ON_DRAIN_OVERWRITE: Int = 64

const val PLACEMENT_OPTIONS_DONT_RESUME_AVAILABILTY_SET_VMS_WITH_EXISTING_TEMP_DISK: Int = 128

const val PLACEMENT_OPTIONS_SAVE_AVAILABILTY_SET_VMS_WITH_LOCAL_DISK_ON_DRAIN_OVERWRITE: Int = 256

const val PLACEMENT_OPTIONS_AVAILABILITY_SET_DOMAIN_AFFINITY: Int = 512

const val PLACEMENT_OPTIONS_ALL: Int = 1023

class POST_UPGRADE_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var newMajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var newUpgradeVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var oldMajorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var oldUpgradeVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var reserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PaxosTagCStruct(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var __padding__PaxosTagVtable: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var __padding__NextEpochVtable: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var __padding__NextEpoch_DateTimeVtable: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NextEpoch_DateTime_ticks: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var NextEpoch_Value: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var __padding__BoundryNextEpoch: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var __padding__EpochVtable: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var __padding__Epoch_DateTimeVtable: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Epoch_DateTime_ticks: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Epoch_Value: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var __padding__BoundryEpoch: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Sequence: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var __padding__BoundrySequence: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class REPAIR_CLUSTER_NAME_ACCOUNT_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszPassword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszDomain: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias RESDLL_CONTEXT_OPERATION_TYPE = Int

const val ResdllContextOperationTypeFailback: Int = 0

const val ResdllContextOperationTypeDrain: Int = 1

const val ResdllContextOperationTypeDrainFailure: Int = 2

const val ResdllContextOperationTypeEmbeddedFailure: Int = 3

const val ResdllContextOperationTypePreemption: Int = 4

const val ResdllContextOperationTypeNetworkDisconnect: Int = 5

const val ResdllContextOperationTypeNetworkDisconnectMoveRetry: Int = 6

typealias RESOURCE_EXIT_STATE = Int

const val ResourceExitStateContinue: Int = 0

const val ResourceExitStateTerminate: Int = 1

const val ResourceExitStateMax: Int = 2

class RESOURCE_FAILURE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwRestartAttemptsRemaining: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRestartPeriodRemaining: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RESOURCE_FAILURE_INFO_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Info: RESOURCE_FAILURE_INFO get() = memberAt(4L)
}

typealias RESOURCE_MONITOR_STATE = Int

const val RmonInitializing: Int = 0

const val RmonIdle: Int = 1

const val RmonStartingResource: Int = 2

const val RmonInitializingResource: Int = 3

const val RmonOnlineResource: Int = 4

const val RmonOfflineResource: Int = 5

const val RmonShutdownResource: Int = 6

const val RmonDeletingResource: Int = 7

const val RmonIsAlivePoll: Int = 8

const val RmonLooksAlivePoll: Int = 9

const val RmonArbitrateResource: Int = 10

const val RmonReleaseResource: Int = 11

const val RmonResourceControl: Int = 12

const val RmonResourceTypeControl: Int = 13

const val RmonTerminateResource: Int = 14

const val RmonDeadlocked: Int = 15

class RESOURCE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ResourceState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CheckPoint: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WaitHint: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class RESOURCE_STATUS_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ResourceState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var CheckPoint: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EventHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ApplicationSpecificErrorCode: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var WaitHint: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class RESOURCE_TERMINAL_FAILURE_INFO_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var isTerminalFailure: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var restartPeriodRemaining: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class RESUTIL_FILETIME_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Default: platform.windows.FILETIME get() = memberAt(0L)
    val Minimum: platform.windows.FILETIME get() = memberAt(8L)
    val Maximum: platform.windows.FILETIME get() = memberAt(16L)
}

class RESUTIL_LARGEINT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Default: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Minimum: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Maximum: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class RESUTIL_PROPERTY_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var DefaultPtr: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Default: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var lpDefault: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var LargeIntData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ULargeIntData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var FileTimeData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var KeyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Format: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    var Minimum: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Maximum: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class RESUTIL_ULARGEINT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Default: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Minimum: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Maximum: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class ResourceUtilizationInfoElement(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PhysicalNumaId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var CurrentMemory: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias SR_DISK_REPLICATION_ELIGIBLE = Int

const val SrDiskReplicationEligibleNone: Int = 0

const val SrDiskReplicationEligibleYes: Int = 1

const val SrDiskReplicationEligibleOffline: Int = 2

const val SrDiskReplicationEligibleNotGpt: Int = 3

const val SrDiskReplicationEligiblePartitionLayoutMismatch: Int = 4

const val SrDiskReplicationEligibleInsufficientFreeSpace: Int = 5

const val SrDiskReplicationEligibleNotInSameSite: Int = 6

const val SrDiskReplicationEligibleInSameSite: Int = 7

const val SrDiskReplicationEligibleFileSystemNotSupported: Int = 8

const val SrDiskReplicationEligibleAlreadyInReplication: Int = 9

const val SrDiskReplicationEligibleSameAsSpecifiedDisk: Int = 10

const val SrDiskReplicationEligibleOther: Int = 9999

typealias SR_REPLICATED_DISK_TYPE = Int

const val SrReplicatedDiskTypeNone: Int = 0

const val SrReplicatedDiskTypeSource: Int = 1

const val SrReplicatedDiskTypeLogSource: Int = 2

const val SrReplicatedDiskTypeDestination: Int = 3

const val SrReplicatedDiskTypeLogDestination: Int = 4

const val SrReplicatedDiskTypeNotInParthership: Int = 5

const val SrReplicatedDiskTypeLogNotInParthership: Int = 6

const val SrReplicatedDiskTypeOther: Int = 7

class SR_RESOURCE_TYPE_ADD_REPLICATION_GROUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2632, 8)

    val ReplicationGroupName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Description: CPointer<UShortVar> get() = arrayMemberAt(520L)
    val LogPath: CPointer<UShortVar> get() = arrayMemberAt(1040L)
    var MaxLogSizeInBytes: ULong
        get() = memberAt<ULongVar>(1560L).value
        set(value) {
            memberAt<ULongVar>(1560L).value = value
        }
    var LogType: UShort
        get() = memberAt<UShortVar>(1568L).value
        set(value) {
            memberAt<UShortVar>(1568L).value = value
        }
    var ReplicationMode: UInt
        get() = memberAt<UIntVar>(1572L).value
        set(value) {
            memberAt<UIntVar>(1572L).value = value
        }
    var MinimumPartnersInSync: UInt
        get() = memberAt<UIntVar>(1576L).value
        set(value) {
            memberAt<UIntVar>(1576L).value = value
        }
    var EnableWriteConsistency: UByte
        get() = memberAt<UByteVar>(1580L).value
        set(value) {
            memberAt<UByteVar>(1580L).value = value
        }
    var EnableEncryption: UByte
        get() = memberAt<UByteVar>(1581L).value
        set(value) {
            memberAt<UByteVar>(1581L).value = value
        }
    var EnableCompression: UByte
        get() = memberAt<UByteVar>(1582L).value
        set(value) {
            memberAt<UByteVar>(1582L).value = value
        }
    val CertificateThumbprint: CPointer<UShortVar> get() = arrayMemberAt(1584L)
    var VolumeNameCount: UInt
        get() = memberAt<UIntVar>(2104L).value
        set(value) {
            memberAt<UIntVar>(2104L).value = value
        }
    val VolumeNames: CPointer<UShortVar> get() = arrayMemberAt(2108L)
}

class SR_RESOURCE_TYPE_ADD_REPLICATION_GROUP_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var Result: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ErrorString: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class SR_RESOURCE_TYPE_DISK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Reason: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val DiskGuid: GUID get() = memberAt(4L)
}

class SR_RESOURCE_TYPE_ELIGIBLE_DISKS_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Count: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val DiskInfo: CPointer<SR_RESOURCE_TYPE_DISK_INFO> get() = arrayMemberAt(4L)
}

class SR_RESOURCE_TYPE_QUERY_ELIGIBLE_LOGDISKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val DataDiskGuid: GUID get() = memberAt(0L)
    var IncludeOfflineDisks: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class SR_RESOURCE_TYPE_QUERY_ELIGIBLE_SOURCE_DATADISKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val DataDiskGuid: GUID get() = memberAt(0L)
    var IncludeAvailableStoargeDisks: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class SR_RESOURCE_TYPE_QUERY_ELIGIBLE_TARGET_DATADISKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val SourceDataDiskGuid: GUID get() = memberAt(0L)
    val TargetReplicationGroupGuid: GUID get() = memberAt(16L)
    var SkipConnectivityCheck: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var IncludeOfflineDisks: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
}

class SR_RESOURCE_TYPE_REPLICATED_DISK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(556, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ClusterDiskResourceGuid: GUID get() = memberAt(4L)
    val ReplicationGroupId: GUID get() = memberAt(20L)
    val ReplicationGroupName: CPointer<UShortVar> get() = arrayMemberAt(36L)
}

class SR_RESOURCE_TYPE_REPLICATED_DISKS_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 4)

    var Count: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val ReplicatedDisks: CPointer<SR_RESOURCE_TYPE_REPLICATED_DISK> get() = arrayMemberAt(4L)
}

class SR_RESOURCE_TYPE_REPLICATED_PARTITION_ARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PartitionArray: CPointer<SR_RESOURCE_TYPE_REPLICATED_PARTITION_INFO> get() = arrayMemberAt(8L)
}

class SR_RESOURCE_TYPE_REPLICATED_PARTITION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PartitionOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Capabilities: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias VM_RESDLL_CONTEXT = Int

const val VmResdllContextTurnOff: Int = 0

const val VmResdllContextSave: Int = 1

const val VmResdllContextShutdown: Int = 2

const val VmResdllContextShutdownForce: Int = 3

const val VmResdllContextLiveMigration: Int = 4

class WitnessTagHelper(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val paxosToValidate: PaxosTagCStruct get() = memberAt(8L)
}

class WitnessTagUpdateHelper(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val paxosToSet: PaxosTagCStruct get() = memberAt(8L)
    val paxosToValidate: PaxosTagCStruct get() = memberAt(88L)
}

