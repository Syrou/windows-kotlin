@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.diagnostics.etw

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(82)

val ALPCGuid: CValue<GUID> get() = guidOf(0x45d8cccdu, 0x539fu, 0x4b72u, 0xa8b75c683142609auL)

val DiskIoGuid: CValue<GUID> get() = guidOf(0x3d6fa8d4u, 0xfe05u, 0x11d0u, 0x9dda00c04fd7ba7cuL)

val EventTraceConfigGuid: CValue<GUID> get() = guidOf(0x1853a65u, 0x418fu, 0x4f36u, 0xaefcdc0f1d2fd235uL)

val FileIoGuid: CValue<GUID> get() = guidOf(0x90cbdc39u, 0x4a3eu, 0x11d1u, 0x84f40000f80464e3uL)

val ImageLoadGuid: CValue<GUID> get() = guidOf(0x2cb15d1du, 0x5fc1u, 0x11d2u, 0xabe100a0c911f518uL)

val PageFaultGuid: CValue<GUID> get() = guidOf(0x3d6fa8d3u, 0xfe05u, 0x11d0u, 0x9dda00c04fd7ba7cuL)

val PerfInfoGuid: CValue<GUID> get() = guidOf(0xce1dbfb4u, 0x137eu, 0x4da6u, 0x87b03f59aa102cbcuL)

val ProcessGuid: CValue<GUID> get() = guidOf(0x3d6fa8d0u, 0xfe05u, 0x11d0u, 0x9dda00c04fd7ba7cuL)

val RegistryGuid: CValue<GUID> get() = guidOf(0xae53722eu, 0xc863u, 0x11d2u, 0x865900c04fa321a1uL)

val SplitIoGuid: CValue<GUID> get() = guidOf(0xd837ca92u, 0x12b9u, 0x44a5u, 0xad6a3a65b3578aa8uL)

val TcpIpGuid: CValue<GUID> get() = guidOf(0x9a280ac0u, 0xc8e0u, 0x11d1u, 0x84e200c04fb998a2uL)

val ThreadGuid: CValue<GUID> get() = guidOf(0x3d6fa8d1u, 0xfe05u, 0x11d0u, 0x9dda00c04fd7ba7cuL)

val UdpIpGuid: CValue<GUID> get() = guidOf(0xbf3a50c5u, 0xa9c9u, 0x4988u, 0xa0052df0b7c80f80uL)

const val WNODE_FLAG_ALL_DATA: UInt = 0x1u

const val WNODE_FLAG_SINGLE_INSTANCE: UInt = 0x2u

const val WNODE_FLAG_SINGLE_ITEM: UInt = 0x4u

const val WNODE_FLAG_EVENT_ITEM: UInt = 0x8u

const val WNODE_FLAG_FIXED_INSTANCE_SIZE: UInt = 0x10u

const val WNODE_FLAG_TOO_SMALL: UInt = 0x20u

const val WNODE_FLAG_INSTANCES_SAME: UInt = 0x40u

const val WNODE_FLAG_STATIC_INSTANCE_NAMES: UInt = 0x80u

const val WNODE_FLAG_INTERNAL: UInt = 0x100u

const val WNODE_FLAG_USE_TIMESTAMP: UInt = 0x200u

const val WNODE_FLAG_PERSIST_EVENT: UInt = 0x400u

const val WNODE_FLAG_EVENT_REFERENCE: UInt = 0x2000u

const val WNODE_FLAG_ANSI_INSTANCENAMES: UInt = 0x4000u

const val WNODE_FLAG_METHOD_ITEM: UInt = 0x8000u

const val WNODE_FLAG_PDO_INSTANCE_NAMES: UInt = 0x10000u

const val WNODE_FLAG_TRACED_GUID: UInt = 0x20000u

const val WNODE_FLAG_LOG_WNODE: UInt = 0x40000u

const val WNODE_FLAG_USE_GUID_PTR: UInt = 0x80000u

const val WNODE_FLAG_USE_MOF_PTR: UInt = 0x100000u

const val WNODE_FLAG_NO_HEADER: UInt = 0x200000u

const val WNODE_FLAG_SEND_DATA_BLOCK: UInt = 0x400000u

const val WNODE_FLAG_VERSIONED_PROPERTIES: UInt = 0x800000u

const val WNODE_FLAG_SEVERITY_MASK: UInt = 0xff000000u

const val WMIREG_FLAG_EXPENSIVE: UInt = 0x1u

const val WMIREG_FLAG_INSTANCE_LIST: UInt = 0x4u

const val WMIREG_FLAG_INSTANCE_BASENAME: UInt = 0x8u

const val WMIREG_FLAG_INSTANCE_PDO: UInt = 0x20u

const val WMIREG_FLAG_REMOVE_GUID: UInt = 0x10000u

const val WMIREG_FLAG_RESERVED1: UInt = 0x20000u

const val WMIREG_FLAG_RESERVED2: UInt = 0x40000u

const val WMIREG_FLAG_TRACED_GUID: UInt = 0x80000u

const val WMIREG_FLAG_TRACE_CONTROL_GUID: UInt = 0x1000u

const val WMIREG_FLAG_EVENT_ONLY_GUID: UInt = 0x40u

const val WMI_GUIDTYPE_TRACECONTROL: UInt = 0x0u

const val WMI_GUIDTYPE_TRACE: UInt = 0x1u

const val WMI_GUIDTYPE_DATA: UInt = 0x2u

const val WMI_GUIDTYPE_EVENT: UInt = 0x3u

const val WMIGUID_QUERY: UInt = 0x1u

const val WMIGUID_SET: UInt = 0x2u

const val WMIGUID_NOTIFICATION: UInt = 0x4u

const val WMIGUID_READ_DESCRIPTION: UInt = 0x8u

const val WMIGUID_EXECUTE: UInt = 0x10u

const val TRACELOG_CREATE_REALTIME: UInt = 0x20u

const val TRACELOG_CREATE_ONDISK: UInt = 0x40u

const val TRACELOG_GUID_ENABLE: UInt = 0x80u

const val TRACELOG_ACCESS_KERNEL_LOGGER: UInt = 0x100u

const val TRACELOG_LOG_EVENT: UInt = 0x200u

const val TRACELOG_CREATE_INPROC: UInt = 0x200u

const val TRACELOG_ACCESS_REALTIME: UInt = 0x400u

const val TRACELOG_REGISTER_GUIDS: UInt = 0x800u

const val TRACELOG_JOIN_GROUP: UInt = 0x1000u

const val WMI_GLOBAL_LOGGER_ID: UInt = 0x1u

const val MAX_PAYLOAD_PREDICATES: UInt = 0x8u

val EventTraceGuid: CValue<GUID> get() = guidOf(0x68fdd900u, 0x4a3eu, 0x11d1u, 0x84f40000f80464e3uL)

val SystemTraceControlGuid: CValue<GUID> get() = guidOf(0x9e814aadu, 0x3204u, 0x11d2u, 0x9a82006008a86939uL)

val DefaultTraceSecurityGuid: CValue<GUID> get() = guidOf(0x811c1afu, 0x7a07u, 0x4a06u, 0x82ed869455cdf713uL)

val PrivateLoggerNotificationGuid: CValue<GUID> get() = guidOf(0x3595ab5cu, 0x42au, 0x4c8eu, 0xb9422d059bfeb1b1uL)

val SystemIoFilterProviderGuid: CValue<GUID> get() = guidOf(0xfbd09363u, 0x9e22u, 0x4661u, 0xb8bfe7a34b535b8cuL)

val SystemObjectProviderGuid: CValue<GUID> get() = guidOf(0xfebd7460u, 0x3d1du, 0x47ebu, 0xaf49c9eeb1e146f2uL)

val SystemPowerProviderGuid: CValue<GUID> get() = guidOf(0xc134884au, 0x32d5u, 0x4488u, 0x80e514ed7abb8269uL)

val SystemHypervisorProviderGuid: CValue<GUID> get() = guidOf(0xbafa072au, 0x918au, 0x4bedu, 0xb622bc152097098fuL)

val SystemLockProviderGuid: CValue<GUID> get() = guidOf(0x721ddfd3u, 0xdaccu, 0x4e1eu, 0xb26aa2cb31d4705auL)

val SystemConfigProviderGuid: CValue<GUID> get() = guidOf(0xfef3a8b6u, 0x318du, 0x4b67u, 0xa96a3b0f6b8f18feuL)

val SystemCpuProviderGuid: CValue<GUID> get() = guidOf(0xc6c5265fu, 0xeae8u, 0x4650u, 0xaae49d48603d8510uL)

val SystemSchedulerProviderGuid: CValue<GUID> get() = guidOf(0x599a2a76u, 0x4d91u, 0x4910u, 0x9ac77d33f2e97a6cuL)

val SystemProfileProviderGuid: CValue<GUID> get() = guidOf(0xbfeb0324u, 0x1ceeu, 0x496fu, 0xa4092ac2b48a6322uL)

val SystemIoProviderGuid: CValue<GUID> get() = guidOf(0x3d5c43e3u, 0xf1cu, 0x4202u, 0xb817174c0070dc79uL)

val SystemMemoryProviderGuid: CValue<GUID> get() = guidOf(0x82958ca9u, 0xb6cdu, 0x47f8u, 0xa3a803ae85a4bc24uL)

val SystemRegistryProviderGuid: CValue<GUID> get() = guidOf(0x16156bd9u, 0xfab4u, 0x4cfau, 0xa23289d1099058e3uL)

val SystemProcessProviderGuid: CValue<GUID> get() = guidOf(0x151f55dcu, 0x467du, 0x471fu, 0x83b55f889d46ff66uL)

val SystemAlpcProviderGuid: CValue<GUID> get() = guidOf(0xfcb9baafu, 0xe529u, 0x4980u, 0x92e9ced1a6aadfdfuL)

val SystemSyscallProviderGuid: CValue<GUID> get() = guidOf(0x434286f7u, 0x6f1bu, 0x45bbu, 0xb37e95f623046c7cuL)

val SystemInterruptProviderGuid: CValue<GUID> get() = guidOf(0xd4bbee17u, 0xb545u, 0x4888u, 0x858b744169015b25uL)

val SystemTimerProviderGuid: CValue<GUID> get() = guidOf(0x4f061568u, 0xe215u, 0x499fu, 0xab2eeda0ae890a5buL)

val LastBranchRecordProviderGuid: CValue<GUID> get() = guidOf(0x99134383u, 0x5248u, 0x43fcu, 0x834b529454e75df3uL)

const val KERNEL_LOGGER_NAMEW: String = "NT Kernel Logger"

const val GLOBAL_LOGGER_NAMEW: String = "GlobalLogger"

const val EVENT_LOGGER_NAMEW: String = "EventLog"

const val DIAG_LOGGER_NAMEW: String = "DiagLog"

const val KERNEL_LOGGER_NAMEA: String = "NT Kernel Logger"

const val GLOBAL_LOGGER_NAMEA: String = "GlobalLogger"

const val EVENT_LOGGER_NAMEA: String = "EventLog"

const val DIAG_LOGGER_NAMEA: String = "DiagLog"

const val MAX_MOF_FIELDS: UInt = 0x10u

const val SYSTEM_EVENT_TYPE: UInt = 0x1u

const val EVENT_TRACE_TYPE_INFO: UInt = 0x0u

const val EVENT_TRACE_TYPE_START: UInt = 0x1u

const val EVENT_TRACE_TYPE_END: UInt = 0x2u

const val EVENT_TRACE_TYPE_STOP: UInt = 0x2u

const val EVENT_TRACE_TYPE_DC_START: UInt = 0x3u

const val EVENT_TRACE_TYPE_DC_END: UInt = 0x4u

const val EVENT_TRACE_TYPE_EXTENSION: UInt = 0x5u

const val EVENT_TRACE_TYPE_REPLY: UInt = 0x6u

const val EVENT_TRACE_TYPE_DEQUEUE: UInt = 0x7u

const val EVENT_TRACE_TYPE_RESUME: UInt = 0x7u

const val EVENT_TRACE_TYPE_CHECKPOINT: UInt = 0x8u

const val EVENT_TRACE_TYPE_SUSPEND: UInt = 0x8u

const val EVENT_TRACE_TYPE_WINEVT_SEND: UInt = 0x9u

const val EVENT_TRACE_TYPE_WINEVT_RECEIVE: UInt = 0xf0u

const val TRACE_LEVEL_NONE: UInt = 0x0u

const val TRACE_LEVEL_CRITICAL: UInt = 0x1u

const val TRACE_LEVEL_FATAL: UInt = 0x1u

const val TRACE_LEVEL_ERROR: UInt = 0x2u

const val TRACE_LEVEL_WARNING: UInt = 0x3u

const val TRACE_LEVEL_INFORMATION: UInt = 0x4u

const val TRACE_LEVEL_VERBOSE: UInt = 0x5u

const val TRACE_LEVEL_RESERVED6: UInt = 0x6u

const val TRACE_LEVEL_RESERVED7: UInt = 0x7u

const val TRACE_LEVEL_RESERVED8: UInt = 0x8u

const val TRACE_LEVEL_RESERVED9: UInt = 0x9u

const val EVENT_TRACE_TYPE_LOAD: UInt = 0xau

const val EVENT_TRACE_TYPE_TERMINATE: UInt = 0xbu

const val EVENT_TRACE_TYPE_IO_READ: UInt = 0xau

const val EVENT_TRACE_TYPE_IO_WRITE: UInt = 0xbu

const val EVENT_TRACE_TYPE_IO_READ_INIT: UInt = 0xcu

const val EVENT_TRACE_TYPE_IO_WRITE_INIT: UInt = 0xdu

const val EVENT_TRACE_TYPE_IO_FLUSH: UInt = 0xeu

const val EVENT_TRACE_TYPE_IO_FLUSH_INIT: UInt = 0xfu

const val EVENT_TRACE_TYPE_IO_REDIRECTED_INIT: UInt = 0x10u

const val EVENT_TRACE_TYPE_MM_TF: UInt = 0xau

const val EVENT_TRACE_TYPE_MM_DZF: UInt = 0xbu

const val EVENT_TRACE_TYPE_MM_COW: UInt = 0xcu

const val EVENT_TRACE_TYPE_MM_GPF: UInt = 0xdu

const val EVENT_TRACE_TYPE_MM_HPF: UInt = 0xeu

const val EVENT_TRACE_TYPE_MM_AV: UInt = 0xfu

const val EVENT_TRACE_TYPE_SEND: UInt = 0xau

const val EVENT_TRACE_TYPE_RECEIVE: UInt = 0xbu

const val EVENT_TRACE_TYPE_CONNECT: UInt = 0xcu

const val EVENT_TRACE_TYPE_DISCONNECT: UInt = 0xdu

const val EVENT_TRACE_TYPE_RETRANSMIT: UInt = 0xeu

const val EVENT_TRACE_TYPE_ACCEPT: UInt = 0xfu

const val EVENT_TRACE_TYPE_RECONNECT: UInt = 0x10u

const val EVENT_TRACE_TYPE_CONNFAIL: UInt = 0x11u

const val EVENT_TRACE_TYPE_COPY_TCP: UInt = 0x12u

const val EVENT_TRACE_TYPE_COPY_ARP: UInt = 0x13u

const val EVENT_TRACE_TYPE_ACKFULL: UInt = 0x14u

const val EVENT_TRACE_TYPE_ACKPART: UInt = 0x15u

const val EVENT_TRACE_TYPE_ACKDUP: UInt = 0x16u

const val EVENT_TRACE_TYPE_GUIDMAP: UInt = 0xau

const val EVENT_TRACE_TYPE_CONFIG: UInt = 0xbu

const val EVENT_TRACE_TYPE_SIDINFO: UInt = 0xcu

const val EVENT_TRACE_TYPE_SECURITY: UInt = 0xdu

const val EVENT_TRACE_TYPE_DBGID_RSDS: UInt = 0x40u

const val EVENT_TRACE_TYPE_REGCREATE: UInt = 0xau

const val EVENT_TRACE_TYPE_REGOPEN: UInt = 0xbu

const val EVENT_TRACE_TYPE_REGDELETE: UInt = 0xcu

const val EVENT_TRACE_TYPE_REGQUERY: UInt = 0xdu

const val EVENT_TRACE_TYPE_REGSETVALUE: UInt = 0xeu

const val EVENT_TRACE_TYPE_REGDELETEVALUE: UInt = 0xfu

const val EVENT_TRACE_TYPE_REGQUERYVALUE: UInt = 0x10u

const val EVENT_TRACE_TYPE_REGENUMERATEKEY: UInt = 0x11u

const val EVENT_TRACE_TYPE_REGENUMERATEVALUEKEY: UInt = 0x12u

const val EVENT_TRACE_TYPE_REGQUERYMULTIPLEVALUE: UInt = 0x13u

const val EVENT_TRACE_TYPE_REGSETINFORMATION: UInt = 0x14u

const val EVENT_TRACE_TYPE_REGFLUSH: UInt = 0x15u

const val EVENT_TRACE_TYPE_REGKCBCREATE: UInt = 0x16u

const val EVENT_TRACE_TYPE_REGKCBDELETE: UInt = 0x17u

const val EVENT_TRACE_TYPE_REGKCBRUNDOWNBEGIN: UInt = 0x18u

const val EVENT_TRACE_TYPE_REGKCBRUNDOWNEND: UInt = 0x19u

const val EVENT_TRACE_TYPE_REGVIRTUALIZE: UInt = 0x1au

const val EVENT_TRACE_TYPE_REGCLOSE: UInt = 0x1bu

const val EVENT_TRACE_TYPE_REGSETSECURITY: UInt = 0x1cu

const val EVENT_TRACE_TYPE_REGQUERYSECURITY: UInt = 0x1du

const val EVENT_TRACE_TYPE_REGCOMMIT: UInt = 0x1eu

const val EVENT_TRACE_TYPE_REGPREPARE: UInt = 0x1fu

const val EVENT_TRACE_TYPE_REGROLLBACK: UInt = 0x20u

const val EVENT_TRACE_TYPE_REGMOUNTHIVE: UInt = 0x21u

const val EVENT_TRACE_TYPE_CONFIG_CPU: UInt = 0xau

const val EVENT_TRACE_TYPE_CONFIG_PHYSICALDISK: UInt = 0xbu

const val EVENT_TRACE_TYPE_CONFIG_LOGICALDISK: UInt = 0xcu

const val EVENT_TRACE_TYPE_CONFIG_NIC: UInt = 0xdu

const val EVENT_TRACE_TYPE_CONFIG_VIDEO: UInt = 0xeu

const val EVENT_TRACE_TYPE_CONFIG_SERVICES: UInt = 0xfu

const val EVENT_TRACE_TYPE_CONFIG_POWER: UInt = 0x10u

const val EVENT_TRACE_TYPE_CONFIG_NETINFO: UInt = 0x11u

const val EVENT_TRACE_TYPE_CONFIG_OPTICALMEDIA: UInt = 0x12u

const val EVENT_TRACE_TYPE_CONFIG_PHYSICALDISK_EX: UInt = 0x13u

const val EVENT_TRACE_TYPE_CONFIG_IRQ: UInt = 0x15u

const val EVENT_TRACE_TYPE_CONFIG_PNP: UInt = 0x16u

const val EVENT_TRACE_TYPE_CONFIG_IDECHANNEL: UInt = 0x17u

const val EVENT_TRACE_TYPE_CONFIG_NUMANODE: UInt = 0x18u

const val EVENT_TRACE_TYPE_CONFIG_PLATFORM: UInt = 0x19u

const val EVENT_TRACE_TYPE_CONFIG_PROCESSORGROUP: UInt = 0x1au

const val EVENT_TRACE_TYPE_CONFIG_PROCESSORNUMBER: UInt = 0x1bu

const val EVENT_TRACE_TYPE_CONFIG_DPI: UInt = 0x1cu

const val EVENT_TRACE_TYPE_CONFIG_CI_INFO: UInt = 0x1du

const val EVENT_TRACE_TYPE_CONFIG_MACHINEID: UInt = 0x1eu

const val EVENT_TRACE_TYPE_CONFIG_DEFRAG: UInt = 0x1fu

const val EVENT_TRACE_TYPE_CONFIG_MOBILEPLATFORM: UInt = 0x20u

const val EVENT_TRACE_TYPE_CONFIG_DEVICEFAMILY: UInt = 0x21u

const val EVENT_TRACE_TYPE_CONFIG_FLIGHTID: UInt = 0x22u

const val EVENT_TRACE_TYPE_CONFIG_PROCESSOR: UInt = 0x23u

const val EVENT_TRACE_TYPE_CONFIG_VIRTUALIZATION: UInt = 0x24u

const val EVENT_TRACE_TYPE_CONFIG_BOOT: UInt = 0x25u

const val EVENT_TRACE_TYPE_OPTICAL_IO_READ: UInt = 0x37u

const val EVENT_TRACE_TYPE_OPTICAL_IO_WRITE: UInt = 0x38u

const val EVENT_TRACE_TYPE_OPTICAL_IO_FLUSH: UInt = 0x39u

const val EVENT_TRACE_TYPE_OPTICAL_IO_READ_INIT: UInt = 0x3au

const val EVENT_TRACE_TYPE_OPTICAL_IO_WRITE_INIT: UInt = 0x3bu

const val EVENT_TRACE_TYPE_OPTICAL_IO_FLUSH_INIT: UInt = 0x3cu

const val EVENT_TRACE_TYPE_FLT_PREOP_INIT: UInt = 0x60u

const val EVENT_TRACE_TYPE_FLT_POSTOP_INIT: UInt = 0x61u

const val EVENT_TRACE_TYPE_FLT_PREOP_COMPLETION: UInt = 0x62u

const val EVENT_TRACE_TYPE_FLT_POSTOP_COMPLETION: UInt = 0x63u

const val EVENT_TRACE_TYPE_FLT_PREOP_FAILURE: UInt = 0x64u

const val EVENT_TRACE_TYPE_FLT_POSTOP_FAILURE: UInt = 0x65u

const val EVENT_TRACE_FLAG_DEBUG_EVENTS: UInt = 0x400000u

const val EVENT_TRACE_FLAG_EXTENSION: UInt = 0x80000000u

const val EVENT_TRACE_FLAG_FORWARD_WMI: UInt = 0x40000000u

const val EVENT_TRACE_FLAG_ENABLE_RESERVE: UInt = 0x20000000u

const val EVENT_TRACE_FILE_MODE_NONE: UInt = 0x0u

const val EVENT_TRACE_FILE_MODE_SEQUENTIAL: UInt = 0x1u

const val EVENT_TRACE_FILE_MODE_CIRCULAR: UInt = 0x2u

const val EVENT_TRACE_FILE_MODE_APPEND: UInt = 0x4u

const val EVENT_TRACE_REAL_TIME_MODE: UInt = 0x100u

const val EVENT_TRACE_DELAY_OPEN_FILE_MODE: UInt = 0x200u

const val EVENT_TRACE_BUFFERING_MODE: UInt = 0x400u

const val EVENT_TRACE_PRIVATE_LOGGER_MODE: UInt = 0x800u

const val EVENT_TRACE_ADD_HEADER_MODE: UInt = 0x1000u

const val EVENT_TRACE_USE_GLOBAL_SEQUENCE: UInt = 0x4000u

const val EVENT_TRACE_USE_LOCAL_SEQUENCE: UInt = 0x8000u

const val EVENT_TRACE_RELOG_MODE: UInt = 0x10000u

const val EVENT_TRACE_USE_PAGED_MEMORY: UInt = 0x1000000u

const val EVENT_TRACE_FILE_MODE_NEWFILE: UInt = 0x8u

const val EVENT_TRACE_FILE_MODE_PREALLOCATE: UInt = 0x20u

const val EVENT_TRACE_NONSTOPPABLE_MODE: UInt = 0x40u

const val EVENT_TRACE_SECURE_MODE: UInt = 0x80u

const val EVENT_TRACE_USE_KBYTES_FOR_SIZE: UInt = 0x2000u

const val EVENT_TRACE_PRIVATE_IN_PROC: UInt = 0x20000u

const val EVENT_TRACE_MODE_RESERVED: UInt = 0x100000u

const val EVENT_TRACE_NO_PER_PROCESSOR_BUFFERING: UInt = 0x10000000u

const val EVENT_TRACE_SYSTEM_LOGGER_MODE: UInt = 0x2000000u

const val EVENT_TRACE_ADDTO_TRIAGE_DUMP: UInt = 0x80000000u

const val EVENT_TRACE_STOP_ON_HYBRID_SHUTDOWN: UInt = 0x400000u

const val EVENT_TRACE_PERSIST_ON_HYBRID_SHUTDOWN: UInt = 0x800000u

const val EVENT_TRACE_INDEPENDENT_SESSION_MODE: UInt = 0x8000000u

const val EVENT_TRACE_COMPRESSED_MODE: UInt = 0x4000000u

const val EVENT_TRACE_CONTROL_INCREMENT_FILE: UInt = 0x4u

const val EVENT_TRACE_CONTROL_CONVERT_TO_REALTIME: UInt = 0x5u

const val TRACE_MESSAGE_PERFORMANCE_TIMESTAMP: UInt = 0x10u

const val TRACE_MESSAGE_POINTER32: UInt = 0x40u

const val TRACE_MESSAGE_POINTER64: UInt = 0x80u

const val TRACE_MESSAGE_FLAG_MASK: UInt = 0xffffu

const val EVENT_TRACE_USE_PROCTIME: UInt = 0x1u

const val EVENT_TRACE_USE_NOCPUTIME: UInt = 0x2u

const val TRACE_HEADER_FLAG_USE_TIMESTAMP: UInt = 0x200u

const val TRACE_HEADER_FLAG_TRACED_GUID: UInt = 0x20000u

const val TRACE_HEADER_FLAG_LOG_WNODE: UInt = 0x40000u

const val TRACE_HEADER_FLAG_USE_GUID_PTR: UInt = 0x80000u

const val TRACE_HEADER_FLAG_USE_MOF_PTR: UInt = 0x100000u

const val SYSTEM_ALPC_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_CONFIG_KW_SYSTEM: ULong = 0x1uL

const val SYSTEM_CONFIG_KW_GRAPHICS: ULong = 0x2uL

const val SYSTEM_CONFIG_KW_STORAGE: ULong = 0x4uL

const val SYSTEM_CONFIG_KW_NETWORK: ULong = 0x8uL

const val SYSTEM_CONFIG_KW_SERVICES: ULong = 0x10uL

const val SYSTEM_CONFIG_KW_PNP: ULong = 0x20uL

const val SYSTEM_CONFIG_KW_OPTICAL: ULong = 0x40uL

const val SYSTEM_CPU_KW_CONFIG: ULong = 0x1uL

const val SYSTEM_CPU_KW_CACHE_FLUSH: ULong = 0x2uL

const val SYSTEM_CPU_KW_SPEC_CONTROL: ULong = 0x4uL

const val SYSTEM_CPU_KW_DOMAIN_CHANGE: ULong = 0x8uL

const val SYSTEM_HYPERVISOR_KW_PROFILE: ULong = 0x1uL

const val SYSTEM_HYPERVISOR_KW_CALLOUTS: ULong = 0x2uL

const val SYSTEM_HYPERVISOR_KW_VTL_CHANGE: ULong = 0x4uL

const val SYSTEM_INTERRUPT_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_INTERRUPT_KW_CLOCK_INTERRUPT: ULong = 0x2uL

const val SYSTEM_INTERRUPT_KW_DPC: ULong = 0x4uL

const val SYSTEM_INTERRUPT_KW_DPC_QUEUE: ULong = 0x8uL

const val SYSTEM_INTERRUPT_KW_WDF_DPC: ULong = 0x10uL

const val SYSTEM_INTERRUPT_KW_WDF_INTERRUPT: ULong = 0x20uL

const val SYSTEM_INTERRUPT_KW_IPI: ULong = 0x40uL

const val SYSTEM_IO_KW_DISK: ULong = 0x1uL

const val SYSTEM_IO_KW_DISK_INIT: ULong = 0x2uL

const val SYSTEM_IO_KW_FILENAME: ULong = 0x4uL

const val SYSTEM_IO_KW_SPLIT: ULong = 0x8uL

const val SYSTEM_IO_KW_FILE: ULong = 0x10uL

const val SYSTEM_IO_KW_OPTICAL: ULong = 0x20uL

const val SYSTEM_IO_KW_OPTICAL_INIT: ULong = 0x40uL

const val SYSTEM_IO_KW_DRIVERS: ULong = 0x80uL

const val SYSTEM_IO_KW_CC: ULong = 0x100uL

const val SYSTEM_IO_KW_NETWORK: ULong = 0x200uL

const val SYSTEM_IO_KW_FILE_INIT: ULong = 0x400uL

const val SYSTEM_IO_KW_TIMER: ULong = 0x800uL

const val SYSTEM_IOFILTER_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_IOFILTER_KW_INIT: ULong = 0x2uL

const val SYSTEM_IOFILTER_KW_FASTIO: ULong = 0x4uL

const val SYSTEM_IOFILTER_KW_FAILURE: ULong = 0x8uL

const val SYSTEM_LOCK_KW_SPINLOCK: ULong = 0x1uL

const val SYSTEM_LOCK_KW_SPINLOCK_COUNTERS: ULong = 0x2uL

const val SYSTEM_LOCK_KW_SYNC_OBJECTS: ULong = 0x4uL

const val SYSTEM_MEMORY_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_MEMORY_KW_HARD_FAULTS: ULong = 0x2uL

const val SYSTEM_MEMORY_KW_ALL_FAULTS: ULong = 0x4uL

const val SYSTEM_MEMORY_KW_POOL: ULong = 0x8uL

const val SYSTEM_MEMORY_KW_MEMINFO: ULong = 0x10uL

const val SYSTEM_MEMORY_KW_PFSECTION: ULong = 0x20uL

const val SYSTEM_MEMORY_KW_MEMINFO_WS: ULong = 0x40uL

const val SYSTEM_MEMORY_KW_HEAP: ULong = 0x80uL

const val SYSTEM_MEMORY_KW_WS: ULong = 0x100uL

const val SYSTEM_MEMORY_KW_CONTMEM_GEN: ULong = 0x200uL

const val SYSTEM_MEMORY_KW_VIRTUAL_ALLOC: ULong = 0x400uL

const val SYSTEM_MEMORY_KW_FOOTPRINT: ULong = 0x800uL

const val SYSTEM_MEMORY_KW_SESSION: ULong = 0x1000uL

const val SYSTEM_MEMORY_KW_REFSET: ULong = 0x2000uL

const val SYSTEM_MEMORY_KW_VAMAP: ULong = 0x4000uL

const val SYSTEM_MEMORY_KW_NONTRADEABLE: ULong = 0x8000uL

const val SYSTEM_OBJECT_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_OBJECT_KW_HANDLE: ULong = 0x2uL

const val SYSTEM_POWER_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_POWER_KW_HIBER_RUNDOWN: ULong = 0x2uL

const val SYSTEM_POWER_KW_PROCESSOR_IDLE: ULong = 0x4uL

const val SYSTEM_POWER_KW_IDLE_SELECTION: ULong = 0x8uL

const val SYSTEM_POWER_KW_PPM_EXIT_LATENCY: ULong = 0x10uL

const val SYSTEM_PROCESS_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_PROCESS_KW_INSWAP: ULong = 0x2uL

const val SYSTEM_PROCESS_KW_FREEZE: ULong = 0x4uL

const val SYSTEM_PROCESS_KW_PERF_COUNTER: ULong = 0x8uL

const val SYSTEM_PROCESS_KW_WAKE_COUNTER: ULong = 0x10uL

const val SYSTEM_PROCESS_KW_WAKE_DROP: ULong = 0x20uL

const val SYSTEM_PROCESS_KW_WAKE_EVENT: ULong = 0x40uL

const val SYSTEM_PROCESS_KW_DEBUG_EVENTS: ULong = 0x80uL

const val SYSTEM_PROCESS_KW_DBGPRINT: ULong = 0x100uL

const val SYSTEM_PROCESS_KW_JOB: ULong = 0x200uL

const val SYSTEM_PROCESS_KW_WORKER_THREAD: ULong = 0x400uL

const val SYSTEM_PROCESS_KW_THREAD: ULong = 0x800uL

const val SYSTEM_PROCESS_KW_LOADER: ULong = 0x1000uL

const val SYSTEM_PROFILE_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_PROFILE_KW_PMC_PROFILE: ULong = 0x2uL

const val SYSTEM_REGISTRY_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_REGISTRY_KW_HIVE: ULong = 0x2uL

const val SYSTEM_REGISTRY_KW_NOTIFICATION: ULong = 0x4uL

const val SYSTEM_SCHEDULER_KW_XSCHEDULER: ULong = 0x1uL

const val SYSTEM_SCHEDULER_KW_DISPATCHER: ULong = 0x2uL

const val SYSTEM_SCHEDULER_KW_KERNEL_QUEUE: ULong = 0x4uL

const val SYSTEM_SCHEDULER_KW_SHOULD_YIELD: ULong = 0x8uL

const val SYSTEM_SCHEDULER_KW_ANTI_STARVATION: ULong = 0x10uL

const val SYSTEM_SCHEDULER_KW_LOAD_BALANCER: ULong = 0x20uL

const val SYSTEM_SCHEDULER_KW_AFFINITY: ULong = 0x40uL

const val SYSTEM_SCHEDULER_KW_PRIORITY: ULong = 0x80uL

const val SYSTEM_SCHEDULER_KW_IDEAL_PROCESSOR: ULong = 0x100uL

const val SYSTEM_SCHEDULER_KW_CONTEXT_SWITCH: ULong = 0x200uL

const val SYSTEM_SCHEDULER_KW_COMPACT_CSWITCH: ULong = 0x400uL

const val SYSTEM_SCHEDULER_KW_SCHEDULE_THREAD: ULong = 0x800uL

const val SYSTEM_SCHEDULER_KW_READY_QUEUE: ULong = 0x1000uL

const val SYSTEM_SCHEDULER_KW_CPU_PARTITION: ULong = 0x2000uL

const val SYSTEM_SCHEDULER_KW_THREAD_FEEDBACK_READ: ULong = 0x4000uL

const val SYSTEM_SCHEDULER_KW_WORKLOAD_CLASS_UPDATE: ULong = 0x8000uL

const val SYSTEM_SCHEDULER_KW_AUTOBOOST: ULong = 0x10000uL

const val SYSTEM_SYSCALL_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_TIMER_KW_GENERAL: ULong = 0x1uL

const val SYSTEM_TIMER_KW_CLOCK_TIMER: ULong = 0x2uL

const val SYSTEM_MEMORY_POOL_FILTER_ID: UInt = 0x1u

const val _typedef_TRACELOGGER_HANDLE: UInt = 0x1u

const val ETW_NULL_TYPE_VALUE: UInt = 0x0u

const val ETW_OBJECT_TYPE_VALUE: UInt = 0x1u

const val ETW_STRING_TYPE_VALUE: UInt = 0x2u

const val ETW_SBYTE_TYPE_VALUE: UInt = 0x3u

const val ETW_BYTE_TYPE_VALUE: UInt = 0x4u

const val ETW_INT16_TYPE_VALUE: UInt = 0x5u

const val ETW_UINT16_TYPE_VALUE: UInt = 0x6u

const val ETW_INT32_TYPE_VALUE: UInt = 0x7u

const val ETW_UINT32_TYPE_VALUE: UInt = 0x8u

const val ETW_INT64_TYPE_VALUE: UInt = 0x9u

const val ETW_UINT64_TYPE_VALUE: UInt = 0xau

const val ETW_CHAR_TYPE_VALUE: UInt = 0xbu

const val ETW_SINGLE_TYPE_VALUE: UInt = 0xcu

const val ETW_DOUBLE_TYPE_VALUE: UInt = 0xdu

const val ETW_BOOLEAN_TYPE_VALUE: UInt = 0xeu

const val ETW_DECIMAL_TYPE_VALUE: UInt = 0xfu

const val ETW_GUID_TYPE_VALUE: UInt = 0x65u

const val ETW_ASCIICHAR_TYPE_VALUE: UInt = 0x66u

const val ETW_ASCIISTRING_TYPE_VALUE: UInt = 0x67u

const val ETW_COUNTED_STRING_TYPE_VALUE: UInt = 0x68u

const val ETW_POINTER_TYPE_VALUE: UInt = 0x69u

const val ETW_SIZET_TYPE_VALUE: UInt = 0x6au

const val ETW_HIDDEN_TYPE_VALUE: UInt = 0x6bu

const val ETW_BOOL_TYPE_VALUE: UInt = 0x6cu

const val ETW_COUNTED_ANSISTRING_TYPE_VALUE: UInt = 0x6du

const val ETW_REVERSED_COUNTED_STRING_TYPE_VALUE: UInt = 0x6eu

const val ETW_REVERSED_COUNTED_ANSISTRING_TYPE_VALUE: UInt = 0x6fu

const val ETW_NON_NULL_TERMINATED_STRING_TYPE_VALUE: UInt = 0x70u

const val ETW_REDUCED_ANSISTRING_TYPE_VALUE: UInt = 0x71u

const val ETW_REDUCED_STRING_TYPE_VALUE: UInt = 0x72u

const val ETW_SID_TYPE_VALUE: UInt = 0x73u

const val ETW_VARIANT_TYPE_VALUE: UInt = 0x74u

const val ETW_PTVECTOR_TYPE_VALUE: UInt = 0x75u

const val ETW_WMITIME_TYPE_VALUE: UInt = 0x76u

const val ETW_DATETIME_TYPE_VALUE: UInt = 0x77u

const val ETW_REFRENCE_TYPE_VALUE: UInt = 0x78u

const val TRACE_PROVIDER_FLAG_LEGACY: UInt = 0x1u

const val TRACE_PROVIDER_FLAG_PRE_ENABLE: UInt = 0x2u

const val TRACE_LBR_EVENT_OPCODE: UInt = 0x20u

const val TRACE_LBR_MAXIMUM_EVENTS: UInt = 0x4u

const val KERNEL_LOGGER_NAME: String = "NT Kernel Logger"

const val GLOBAL_LOGGER_NAME: String = "GlobalLogger"

const val EVENT_LOGGER_NAME: String = "EventLog"

const val ENABLE_TRACE_PARAMETERS_VERSION: UInt = 0x1u

const val ENABLE_TRACE_PARAMETERS_VERSION_2: UInt = 0x2u

const val EVENT_MIN_LEVEL: UInt = 0x0u

const val EVENT_MAX_LEVEL: UInt = 0xffu

const val EVENT_ACTIVITY_CTRL_GET_ID: UInt = 0x1u

const val EVENT_ACTIVITY_CTRL_SET_ID: UInt = 0x2u

const val EVENT_ACTIVITY_CTRL_CREATE_ID: UInt = 0x3u

const val EVENT_ACTIVITY_CTRL_GET_SET_ID: UInt = 0x4u

const val EVENT_ACTIVITY_CTRL_CREATE_SET_ID: UInt = 0x5u

const val MAX_EVENT_DATA_DESCRIPTORS: UInt = 0x80u

const val MAX_EVENT_FILTER_DATA_SIZE: UInt = 0x400u

const val MAX_EVENT_FILTER_PAYLOAD_SIZE: UInt = 0x1000u

const val MAX_EVENT_FILTER_EVENT_NAME_SIZE: UInt = 0x1000u

const val MAX_EVENT_FILTERS_COUNT: UInt = 0xdu

const val MAX_EVENT_FILTER_PID_COUNT: UInt = 0x8u

const val MAX_EVENT_FILTER_EVENT_ID_COUNT: UInt = 0x40u

const val EVENT_FILTER_TYPE_NONE: UInt = 0x0u

const val EVENT_FILTER_TYPE_SCHEMATIZED: UInt = 0x80000000u

const val EVENT_FILTER_TYPE_SYSTEM_FLAGS: UInt = 0x80000001u

const val EVENT_FILTER_TYPE_TRACEHANDLE: UInt = 0x80000002u

const val EVENT_FILTER_TYPE_PID: UInt = 0x80000004u

const val EVENT_FILTER_TYPE_EXECUTABLE_NAME: UInt = 0x80000008u

const val EVENT_FILTER_TYPE_PACKAGE_ID: UInt = 0x80000010u

const val EVENT_FILTER_TYPE_PACKAGE_APP_ID: UInt = 0x80000020u

const val EVENT_FILTER_TYPE_PAYLOAD: UInt = 0x80000100u

const val EVENT_FILTER_TYPE_EVENT_ID: UInt = 0x80000200u

const val EVENT_FILTER_TYPE_EVENT_NAME: UInt = 0x80000400u

const val EVENT_FILTER_TYPE_STACKWALK: UInt = 0x80001000u

const val EVENT_FILTER_TYPE_STACKWALK_NAME: UInt = 0x80002000u

const val EVENT_FILTER_TYPE_STACKWALK_LEVEL_KW: UInt = 0x80004000u

const val EVENT_FILTER_TYPE_CONTAINER: UInt = 0x80008000u

const val EVENT_DATA_DESCRIPTOR_TYPE_NONE: UInt = 0x0u

const val EVENT_DATA_DESCRIPTOR_TYPE_EVENT_METADATA: UInt = 0x1u

const val EVENT_DATA_DESCRIPTOR_TYPE_PROVIDER_METADATA: UInt = 0x2u

const val EVENT_DATA_DESCRIPTOR_TYPE_TIMESTAMP_OVERRIDE: UInt = 0x3u

const val EVENT_DATA_DESCRIPTOR_TYPE_RESERVED1: UInt = 0x4u

const val EVENT_WRITE_FLAG_NO_FAULTING: UInt = 0x1u

const val EVENT_WRITE_FLAG_INPRIVATE: UInt = 0x2u

const val EVENT_HEADER_EXT_TYPE_RELATED_ACTIVITYID: UInt = 0x1u

const val EVENT_HEADER_EXT_TYPE_SID: UInt = 0x2u

const val EVENT_HEADER_EXT_TYPE_TS_ID: UInt = 0x3u

const val EVENT_HEADER_EXT_TYPE_INSTANCE_INFO: UInt = 0x4u

const val EVENT_HEADER_EXT_TYPE_STACK_TRACE32: UInt = 0x5u

const val EVENT_HEADER_EXT_TYPE_STACK_TRACE64: UInt = 0x6u

const val EVENT_HEADER_EXT_TYPE_PEBS_INDEX: UInt = 0x7u

const val EVENT_HEADER_EXT_TYPE_PMC_COUNTERS: UInt = 0x8u

const val EVENT_HEADER_EXT_TYPE_PSM_KEY: UInt = 0x9u

const val EVENT_HEADER_EXT_TYPE_EVENT_KEY: UInt = 0xau

const val EVENT_HEADER_EXT_TYPE_EVENT_SCHEMA_TL: UInt = 0xbu

const val EVENT_HEADER_EXT_TYPE_PROV_TRAITS: UInt = 0xcu

const val EVENT_HEADER_EXT_TYPE_PROCESS_START_KEY: UInt = 0xdu

const val EVENT_HEADER_EXT_TYPE_CONTROL_GUID: UInt = 0xeu

const val EVENT_HEADER_EXT_TYPE_QPC_DELTA: UInt = 0xfu

const val EVENT_HEADER_EXT_TYPE_CONTAINER_ID: UInt = 0x10u

const val EVENT_HEADER_EXT_TYPE_STACK_KEY32: UInt = 0x11u

const val EVENT_HEADER_EXT_TYPE_STACK_KEY64: UInt = 0x12u

const val EVENT_HEADER_EXT_TYPE_MAX: UInt = 0x13u

const val EVENT_HEADER_PROPERTY_XML: UInt = 0x1u

const val EVENT_HEADER_PROPERTY_FORWARDED_XML: UInt = 0x2u

const val EVENT_HEADER_PROPERTY_LEGACY_EVENTLOG: UInt = 0x4u

const val EVENT_HEADER_PROPERTY_RELOGGABLE: UInt = 0x8u

const val EVENT_HEADER_FLAG_EXTENDED_INFO: UInt = 0x1u

const val EVENT_HEADER_FLAG_PRIVATE_SESSION: UInt = 0x2u

const val EVENT_HEADER_FLAG_STRING_ONLY: UInt = 0x4u

const val EVENT_HEADER_FLAG_TRACE_MESSAGE: UInt = 0x8u

const val EVENT_HEADER_FLAG_NO_CPUTIME: UInt = 0x10u

const val EVENT_HEADER_FLAG_32_BIT_HEADER: UInt = 0x20u

const val EVENT_HEADER_FLAG_64_BIT_HEADER: UInt = 0x40u

const val EVENT_HEADER_FLAG_DECODE_GUID: UInt = 0x80u

const val EVENT_HEADER_FLAG_CLASSIC_HEADER: UInt = 0x100u

const val EVENT_HEADER_FLAG_PROCESSOR_INDEX: UInt = 0x200u

const val EVENT_HEADER_FLAG_RESERVED1: UInt = 0x400u

const val EVENT_ENABLE_PROPERTY_SID: UInt = 0x1u

const val EVENT_ENABLE_PROPERTY_TS_ID: UInt = 0x2u

const val EVENT_ENABLE_PROPERTY_STACK_TRACE: UInt = 0x4u

const val EVENT_ENABLE_PROPERTY_PSM_KEY: UInt = 0x8u

const val EVENT_ENABLE_PROPERTY_IGNORE_KEYWORD_0: UInt = 0x10u

const val EVENT_ENABLE_PROPERTY_PROVIDER_GROUP: UInt = 0x20u

const val EVENT_ENABLE_PROPERTY_ENABLE_KEYWORD_0: UInt = 0x40u

const val EVENT_ENABLE_PROPERTY_PROCESS_START_KEY: UInt = 0x80u

const val EVENT_ENABLE_PROPERTY_EVENT_KEY: UInt = 0x100u

const val EVENT_ENABLE_PROPERTY_EXCLUDE_INPRIVATE: UInt = 0x200u

const val EVENT_ENABLE_PROPERTY_ENABLE_SILOS: UInt = 0x400u

const val EVENT_ENABLE_PROPERTY_SOURCE_CONTAINER_TRACKING: UInt = 0x800u

const val PROCESS_TRACE_MODE_REAL_TIME: UInt = 0x100u

const val PROCESS_TRACE_MODE_RAW_TIMESTAMP: UInt = 0x1000u

const val PROCESS_TRACE_MODE_EVENT_RECORD: UInt = 0x10000000u

val CLSID_TraceRelogger: CValue<GUID> get() = guidOf(0x7b40792du, 0x5ffu, 0x44c4u, 0x9058f440c71f17d4uL)

fun StartTraceW(TraceId: CPointer<*>?, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 0, "ADVAPI32.dll", "StartTraceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(TraceId), address(InstanceName), address(Properties)).toUInt()

fun StartTraceW(TraceId: CValuesRef<*>?, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { StartTraceW(TraceId?.getPointer(this), InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun StartTraceA(TraceId: CPointer<*>?, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 1, "ADVAPI32.dll", "StartTraceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(TraceId), address(InstanceName), address(Properties)).toUInt()

fun StartTraceA(TraceId: CValuesRef<*>?, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { StartTraceA(TraceId?.getPointer(this), InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun StopTraceW(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 2, "ADVAPI32.dll", "StopTraceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun StopTraceW(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { StopTraceW(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun StopTraceA(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 3, "ADVAPI32.dll", "StopTraceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun StopTraceA(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { StopTraceA(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun QueryTraceW(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 4, "ADVAPI32.dll", "QueryTraceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun QueryTraceW(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { QueryTraceW(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun QueryTraceA(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 5, "ADVAPI32.dll", "QueryTraceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun QueryTraceA(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { QueryTraceA(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun UpdateTraceW(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 6, "ADVAPI32.dll", "UpdateTraceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun UpdateTraceW(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { UpdateTraceW(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun UpdateTraceA(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 7, "ADVAPI32.dll", "UpdateTraceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun UpdateTraceA(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { UpdateTraceA(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun FlushTraceW(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 8, "ADVAPI32.dll", "FlushTraceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun FlushTraceW(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { FlushTraceW(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun FlushTraceA(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?): UInt = proc(procs, 9, "ADVAPI32.dll", "FlushTraceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties)).toUInt()

fun FlushTraceA(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?): UInt = memScoped { FlushTraceA(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this)) }

fun ControlTraceW(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?, ControlCode: UInt): UInt = proc(procs, 10, "ADVAPI32.dll", "ControlTraceW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties), ControlCode.toInt()).toUInt()

fun ControlTraceW(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?, ControlCode: UInt): UInt = memScoped { ControlTraceW(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this), ControlCode) }

fun ControlTraceA(TraceId: ULong, InstanceName: CPointer<*>?, Properties: CPointer<*>?, ControlCode: UInt): UInt = proc(procs, 11, "ADVAPI32.dll", "ControlTraceA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(TraceId.toLong(), address(InstanceName), address(Properties), ControlCode.toInt()).toUInt()

fun ControlTraceA(TraceId: ULong, InstanceName: CValuesRef<*>?, Properties: CValuesRef<*>?, ControlCode: UInt): UInt = memScoped { ControlTraceA(TraceId, InstanceName?.getPointer(this), Properties?.getPointer(this), ControlCode) }

fun QueryAllTracesW(PropertyArray: CPointer<*>?, PropertyArrayCount: UInt, LoggerCount: CPointer<*>?): UInt = proc(procs, 12, "ADVAPI32.dll", "QueryAllTracesW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(PropertyArray), PropertyArrayCount.toInt(), address(LoggerCount)).toUInt()

fun QueryAllTracesW(PropertyArray: CValuesRef<*>?, PropertyArrayCount: UInt, LoggerCount: CValuesRef<*>?): UInt = memScoped { QueryAllTracesW(PropertyArray?.getPointer(this), PropertyArrayCount, LoggerCount?.getPointer(this)) }

fun QueryAllTracesA(PropertyArray: CPointer<*>?, PropertyArrayCount: UInt, LoggerCount: CPointer<*>?): UInt = proc(procs, 13, "ADVAPI32.dll", "QueryAllTracesA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(PropertyArray), PropertyArrayCount.toInt(), address(LoggerCount)).toUInt()

fun QueryAllTracesA(PropertyArray: CValuesRef<*>?, PropertyArrayCount: UInt, LoggerCount: CValuesRef<*>?): UInt = memScoped { QueryAllTracesA(PropertyArray?.getPointer(this), PropertyArrayCount, LoggerCount?.getPointer(this)) }

fun EnableTrace(Enable: UInt, EnableFlag: UInt, EnableLevel: UInt, ControlGuid: CPointer<*>?, TraceId: ULong): UInt = proc(procs, 14, "ADVAPI32.dll", "EnableTrace").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(Enable.toInt(), EnableFlag.toInt(), EnableLevel.toInt(), address(ControlGuid), TraceId.toLong()).toUInt()

fun EnableTrace(Enable: UInt, EnableFlag: UInt, EnableLevel: UInt, ControlGuid: CValuesRef<*>?, TraceId: ULong): UInt = memScoped { EnableTrace(Enable, EnableFlag, EnableLevel, ControlGuid?.getPointer(this), TraceId) }

fun EnableTraceEx(ProviderId: CPointer<*>?, SourceId: CPointer<*>?, TraceId: ULong, IsEnabled: UInt, Level: UByte, MatchAnyKeyword: ULong, MatchAllKeyword: ULong, EnableProperty: UInt, EnableFilterDesc: CPointer<*>?): UInt = proc(procs, 15, "ADVAPI32.dll", "EnableTraceEx").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(ProviderId), address(SourceId), TraceId.toLong(), IsEnabled.toInt(), Level.toInt(), MatchAnyKeyword.toLong(), MatchAllKeyword.toLong(), EnableProperty.toInt(), address(EnableFilterDesc)).toUInt()

fun EnableTraceEx(ProviderId: CValuesRef<*>?, SourceId: CValuesRef<*>?, TraceId: ULong, IsEnabled: UInt, Level: UByte, MatchAnyKeyword: ULong, MatchAllKeyword: ULong, EnableProperty: UInt, EnableFilterDesc: CValuesRef<*>?): UInt = memScoped { EnableTraceEx(ProviderId?.getPointer(this), SourceId?.getPointer(this), TraceId, IsEnabled, Level, MatchAnyKeyword, MatchAllKeyword, EnableProperty, EnableFilterDesc?.getPointer(this)) }

fun EnableTraceEx2(TraceId: ULong, ProviderId: CPointer<*>?, ControlCode: UInt, Level: UByte, MatchAnyKeyword: ULong, MatchAllKeyword: ULong, Timeout: UInt, EnableParameters: CPointer<*>?): UInt = proc(procs, 16, "ADVAPI32.dll", "EnableTraceEx2").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(TraceId.toLong(), address(ProviderId), ControlCode.toInt(), Level.toInt(), MatchAnyKeyword.toLong(), MatchAllKeyword.toLong(), Timeout.toInt(), address(EnableParameters)).toUInt()

fun EnableTraceEx2(TraceId: ULong, ProviderId: CValuesRef<*>?, ControlCode: UInt, Level: UByte, MatchAnyKeyword: ULong, MatchAllKeyword: ULong, Timeout: UInt, EnableParameters: CValuesRef<*>?): UInt = memScoped { EnableTraceEx2(TraceId, ProviderId?.getPointer(this), ControlCode, Level, MatchAnyKeyword, MatchAllKeyword, Timeout, EnableParameters?.getPointer(this)) }

fun EnumerateTraceGuidsEx(TraceQueryInfoClass: Int, InBuffer: CPointer<*>?, InBufferSize: UInt, OutBuffer: CPointer<*>?, OutBufferSize: UInt, ReturnLength: CPointer<*>?): UInt = proc(procs, 17, "ADVAPI32.dll", "EnumerateTraceGuidsEx").toCPointer<CFunction<(Int, Long, Int, Long, Int, Long) -> Int>>()!!(TraceQueryInfoClass, address(InBuffer), InBufferSize.toInt(), address(OutBuffer), OutBufferSize.toInt(), address(ReturnLength)).toUInt()

fun EnumerateTraceGuidsEx(TraceQueryInfoClass: Int, InBuffer: CValuesRef<*>?, InBufferSize: UInt, OutBuffer: CValuesRef<*>?, OutBufferSize: UInt, ReturnLength: CValuesRef<*>?): UInt = memScoped { EnumerateTraceGuidsEx(TraceQueryInfoClass, InBuffer?.getPointer(this), InBufferSize, OutBuffer?.getPointer(this), OutBufferSize, ReturnLength?.getPointer(this)) }

fun TraceSetInformation(TraceId: ULong, InformationClass: Int, TraceInformation: CPointer<*>?, InformationLength: UInt): UInt = proc(procs, 18, "ADVAPI32.dll", "TraceSetInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(TraceId.toLong(), InformationClass, address(TraceInformation), InformationLength.toInt()).toUInt()

fun TraceSetInformation(TraceId: ULong, InformationClass: Int, TraceInformation: CValuesRef<*>?, InformationLength: UInt): UInt = memScoped { TraceSetInformation(TraceId, InformationClass, TraceInformation?.getPointer(this), InformationLength) }

fun TraceQueryInformation(TraceId: ULong, InformationClass: Int, TraceInformation: CPointer<*>?, InformationLength: UInt, ReturnLength: CPointer<*>?): UInt = proc(procs, 19, "ADVAPI32.dll", "TraceQueryInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(TraceId.toLong(), InformationClass, address(TraceInformation), InformationLength.toInt(), address(ReturnLength)).toUInt()

fun TraceQueryInformation(TraceId: ULong, InformationClass: Int, TraceInformation: CValuesRef<*>?, InformationLength: UInt, ReturnLength: CValuesRef<*>?): UInt = memScoped { TraceQueryInformation(TraceId, InformationClass, TraceInformation?.getPointer(this), InformationLength, ReturnLength?.getPointer(this)) }

fun TraceConfigureLastBranchRecord(TraceId: ULong, LbrConfiguration: Int, Events: CPointer<*>?, EventCount: UInt): UInt = proc(procs, 20, "ADVAPI32.dll", "TraceConfigureLastBranchRecord").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(TraceId.toLong(), LbrConfiguration, address(Events), EventCount.toInt()).toUInt()

fun TraceConfigureLastBranchRecord(TraceId: ULong, LbrConfiguration: Int, Events: CValuesRef<*>?, EventCount: UInt): UInt = memScoped { TraceConfigureLastBranchRecord(TraceId, LbrConfiguration, Events?.getPointer(this), EventCount) }

fun CreateTraceInstanceId(RegHandle: CPointer<*>?, InstInfo: CPointer<*>?): UInt = proc(procs, 21, "ADVAPI32.dll", "CreateTraceInstanceId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RegHandle), address(InstInfo)).toUInt()

fun CreateTraceInstanceId(RegHandle: CValuesRef<*>?, InstInfo: CValuesRef<*>?): UInt = memScoped { CreateTraceInstanceId(RegHandle?.getPointer(this), InstInfo?.getPointer(this)) }

fun TraceEvent(TraceHandle: ULong, EventTrace: CPointer<*>?): UInt = proc(procs, 22, "ADVAPI32.dll", "TraceEvent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(TraceHandle.toLong(), address(EventTrace)).toUInt()

fun TraceEvent(TraceHandle: ULong, EventTrace: CValuesRef<*>?): UInt = memScoped { TraceEvent(TraceHandle, EventTrace?.getPointer(this)) }

fun TraceEventInstance(TraceHandle: ULong, EventTrace: CPointer<*>?, InstInfo: CPointer<*>?, ParentInstInfo: CPointer<*>?): UInt = proc(procs, 23, "ADVAPI32.dll", "TraceEventInstance").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(TraceHandle.toLong(), address(EventTrace), address(InstInfo), address(ParentInstInfo)).toUInt()

fun TraceEventInstance(TraceHandle: ULong, EventTrace: CValuesRef<*>?, InstInfo: CValuesRef<*>?, ParentInstInfo: CValuesRef<*>?): UInt = memScoped { TraceEventInstance(TraceHandle, EventTrace?.getPointer(this), InstInfo?.getPointer(this), ParentInstInfo?.getPointer(this)) }

fun RegisterTraceGuidsW(RequestAddress: CPointer<*>?, RequestContext: CPointer<*>?, ControlGuid: CPointer<*>?, GuidCount: UInt, TraceGuidReg: CPointer<*>?, MofImagePath: CPointer<*>?, MofResourceName: CPointer<*>?, RegistrationHandle: CPointer<*>?): UInt = proc(procs, 24, "ADVAPI32.dll", "RegisterTraceGuidsW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(RequestAddress), address(RequestContext), address(ControlGuid), GuidCount.toInt(), address(TraceGuidReg), address(MofImagePath), address(MofResourceName), address(RegistrationHandle)).toUInt()

fun RegisterTraceGuidsW(RequestAddress: CValuesRef<*>?, RequestContext: CValuesRef<*>?, ControlGuid: CValuesRef<*>?, GuidCount: UInt, TraceGuidReg: CValuesRef<*>?, MofImagePath: CValuesRef<*>?, MofResourceName: CValuesRef<*>?, RegistrationHandle: CValuesRef<*>?): UInt = memScoped { RegisterTraceGuidsW(RequestAddress?.getPointer(this), RequestContext?.getPointer(this), ControlGuid?.getPointer(this), GuidCount, TraceGuidReg?.getPointer(this), MofImagePath?.getPointer(this), MofResourceName?.getPointer(this), RegistrationHandle?.getPointer(this)) }

fun RegisterTraceGuidsA(RequestAddress: CPointer<*>?, RequestContext: CPointer<*>?, ControlGuid: CPointer<*>?, GuidCount: UInt, TraceGuidReg: CPointer<*>?, MofImagePath: CPointer<*>?, MofResourceName: CPointer<*>?, RegistrationHandle: CPointer<*>?): UInt = proc(procs, 25, "ADVAPI32.dll", "RegisterTraceGuidsA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(RequestAddress), address(RequestContext), address(ControlGuid), GuidCount.toInt(), address(TraceGuidReg), address(MofImagePath), address(MofResourceName), address(RegistrationHandle)).toUInt()

fun RegisterTraceGuidsA(RequestAddress: CValuesRef<*>?, RequestContext: CValuesRef<*>?, ControlGuid: CValuesRef<*>?, GuidCount: UInt, TraceGuidReg: CValuesRef<*>?, MofImagePath: CValuesRef<*>?, MofResourceName: CValuesRef<*>?, RegistrationHandle: CValuesRef<*>?): UInt = memScoped { RegisterTraceGuidsA(RequestAddress?.getPointer(this), RequestContext?.getPointer(this), ControlGuid?.getPointer(this), GuidCount, TraceGuidReg?.getPointer(this), MofImagePath?.getPointer(this), MofResourceName?.getPointer(this), RegistrationHandle?.getPointer(this)) }

fun EnumerateTraceGuids(GuidPropertiesArray: CPointer<*>?, PropertyArrayCount: UInt, GuidCount: CPointer<*>?): UInt = proc(procs, 26, "ADVAPI32.dll", "EnumerateTraceGuids").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(GuidPropertiesArray), PropertyArrayCount.toInt(), address(GuidCount)).toUInt()

fun EnumerateTraceGuids(GuidPropertiesArray: CValuesRef<*>?, PropertyArrayCount: UInt, GuidCount: CValuesRef<*>?): UInt = memScoped { EnumerateTraceGuids(GuidPropertiesArray?.getPointer(this), PropertyArrayCount, GuidCount?.getPointer(this)) }

fun UnregisterTraceGuids(RegistrationHandle: ULong): UInt = proc(procs, 27, "ADVAPI32.dll", "UnregisterTraceGuids").toCPointer<CFunction<(Long) -> Int>>()!!(RegistrationHandle.toLong()).toUInt()

fun GetTraceLoggerHandle(Buffer: CPointer<*>?): ULong = proc(procs, 28, "ADVAPI32.dll", "GetTraceLoggerHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(Buffer)).toULong()

fun GetTraceLoggerHandle(Buffer: CValuesRef<*>?): ULong = memScoped { GetTraceLoggerHandle(Buffer?.getPointer(this)) }

fun GetTraceEnableLevel(TraceHandle: ULong): UByte = proc(procs, 29, "ADVAPI32.dll", "GetTraceEnableLevel").toCPointer<CFunction<(Long) -> Int>>()!!(TraceHandle.toLong()).toUByte()

fun GetTraceEnableFlags(TraceHandle: ULong): UInt = proc(procs, 30, "ADVAPI32.dll", "GetTraceEnableFlags").toCPointer<CFunction<(Long) -> Int>>()!!(TraceHandle.toLong()).toUInt()

fun ProcessTrace(HandleArray: CPointer<*>?, HandleCount: UInt, StartTime: CPointer<*>?, EndTime: CPointer<*>?): UInt = proc(procs, 31, "ADVAPI32.dll", "ProcessTrace").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(HandleArray), HandleCount.toInt(), address(StartTime), address(EndTime)).toUInt()

fun ProcessTrace(HandleArray: CValuesRef<*>?, HandleCount: UInt, StartTime: CValuesRef<*>?, EndTime: CValuesRef<*>?): UInt = memScoped { ProcessTrace(HandleArray?.getPointer(this), HandleCount, StartTime?.getPointer(this), EndTime?.getPointer(this)) }

fun CloseTrace(TraceHandle: CValue<PROCESSTRACE_HANDLE>): UInt = memScoped { proc(procs, 32, "ADVAPI32.dll", "CloseTrace").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(TraceHandle.getPointer(this), sizeOf<PROCESSTRACE_HANDLE>())).toUInt() }

fun ProcessTraceBufferIncrementReference(TraceHandle: CValue<PROCESSTRACE_HANDLE>, Buffer: CPointer<*>?): UInt = memScoped { proc(procs, 33, "ADVAPI32.dll", "ProcessTraceBufferIncrementReference").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(TraceHandle.getPointer(this), sizeOf<PROCESSTRACE_HANDLE>()), address(Buffer)).toUInt() }

fun ProcessTraceBufferIncrementReference(TraceHandle: CValue<PROCESSTRACE_HANDLE>, Buffer: CValuesRef<*>?): UInt = memScoped { ProcessTraceBufferIncrementReference(TraceHandle, Buffer?.getPointer(this)) }

fun ProcessTraceBufferDecrementReference(Buffer: CPointer<*>?): UInt = proc(procs, 34, "ADVAPI32.dll", "ProcessTraceBufferDecrementReference").toCPointer<CFunction<(Long) -> Int>>()!!(address(Buffer)).toUInt()

fun ProcessTraceBufferDecrementReference(Buffer: CValuesRef<*>?): UInt = memScoped { ProcessTraceBufferDecrementReference(Buffer?.getPointer(this)) }

fun ProcessTraceAddBufferToBufferStream(TraceHandle: CValue<PROCESSTRACE_HANDLE>, Buffer: CPointer<*>?, BufferSize: UInt): UInt = memScoped { proc(procs, 35, "ADVAPI32.dll", "ProcessTraceAddBufferToBufferStream").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(byValue(TraceHandle.getPointer(this), sizeOf<PROCESSTRACE_HANDLE>()), address(Buffer), BufferSize.toInt()).toUInt() }

fun ProcessTraceAddBufferToBufferStream(TraceHandle: CValue<PROCESSTRACE_HANDLE>, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { ProcessTraceAddBufferToBufferStream(TraceHandle, Buffer?.getPointer(this), BufferSize) }

fun QueryTraceProcessingHandle(ProcessingHandle: CValue<PROCESSTRACE_HANDLE>, InformationClass: Int, InBuffer: CPointer<*>?, InBufferSize: UInt, OutBuffer: CPointer<*>?, OutBufferSize: UInt, ReturnLength: CPointer<*>?): UInt = memScoped { proc(procs, 36, "ADVAPI32.dll", "QueryTraceProcessingHandle").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(byValue(ProcessingHandle.getPointer(this), sizeOf<PROCESSTRACE_HANDLE>()), InformationClass, address(InBuffer), InBufferSize.toInt(), address(OutBuffer), OutBufferSize.toInt(), address(ReturnLength)).toUInt() }

fun QueryTraceProcessingHandle(ProcessingHandle: CValue<PROCESSTRACE_HANDLE>, InformationClass: Int, InBuffer: CValuesRef<*>?, InBufferSize: UInt, OutBuffer: CValuesRef<*>?, OutBufferSize: UInt, ReturnLength: CValuesRef<*>?): UInt = memScoped { QueryTraceProcessingHandle(ProcessingHandle, InformationClass, InBuffer?.getPointer(this), InBufferSize, OutBuffer?.getPointer(this), OutBufferSize, ReturnLength?.getPointer(this)) }

fun SetTraceCallback(pGuid: CPointer<*>?, EventCallback: CPointer<*>?): UInt = proc(procs, 37, "ADVAPI32.dll", "SetTraceCallback").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pGuid), address(EventCallback)).toUInt()

fun SetTraceCallback(pGuid: CValuesRef<*>?, EventCallback: CValuesRef<*>?): UInt = memScoped { SetTraceCallback(pGuid?.getPointer(this), EventCallback?.getPointer(this)) }

fun RemoveTraceCallback(pGuid: CPointer<*>?): UInt = proc(procs, 38, "ADVAPI32.dll", "RemoveTraceCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(pGuid)).toUInt()

fun RemoveTraceCallback(pGuid: CValuesRef<*>?): UInt = memScoped { RemoveTraceCallback(pGuid?.getPointer(this)) }

fun TraceMessage(LoggerHandle: ULong, MessageFlags: UInt, MessageGuid: CPointer<*>?, MessageNumber: UShort): UInt = proc(procs, 39, "ADVAPI32.dll", "TraceMessage").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(LoggerHandle.toLong(), MessageFlags.toInt(), address(MessageGuid), MessageNumber.toInt()).toUInt()

fun TraceMessage(LoggerHandle: ULong, MessageFlags: UInt, MessageGuid: CValuesRef<*>?, MessageNumber: UShort): UInt = memScoped { TraceMessage(LoggerHandle, MessageFlags, MessageGuid?.getPointer(this), MessageNumber) }

fun TraceMessageVa(LoggerHandle: ULong, MessageFlags: UInt, MessageGuid: CPointer<*>?, MessageNumber: UShort, MessageArgList: CPointer<*>?): UInt = proc(procs, 40, "ADVAPI32.dll", "TraceMessageVa").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(LoggerHandle.toLong(), MessageFlags.toInt(), address(MessageGuid), MessageNumber.toInt(), address(MessageArgList)).toUInt()

fun TraceMessageVa(LoggerHandle: ULong, MessageFlags: UInt, MessageGuid: CValuesRef<*>?, MessageNumber: UShort, MessageArgList: CValuesRef<*>?): UInt = memScoped { TraceMessageVa(LoggerHandle, MessageFlags, MessageGuid?.getPointer(this), MessageNumber, MessageArgList?.getPointer(this)) }

fun EventRegister(ProviderId: CPointer<*>?, EnableCallback: CPointer<*>?, CallbackContext: CPointer<*>?, RegHandle: CPointer<*>?): UInt = proc(procs, 41, "ADVAPI32.dll", "EventRegister").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ProviderId), address(EnableCallback), address(CallbackContext), address(RegHandle)).toUInt()

fun EventRegister(ProviderId: CValuesRef<*>?, EnableCallback: CValuesRef<*>?, CallbackContext: CValuesRef<*>?, RegHandle: CValuesRef<*>?): UInt = memScoped { EventRegister(ProviderId?.getPointer(this), EnableCallback?.getPointer(this), CallbackContext?.getPointer(this), RegHandle?.getPointer(this)) }

fun EventUnregister(RegHandle: Long): UInt = proc(procs, 42, "ADVAPI32.dll", "EventUnregister").toCPointer<CFunction<(Long) -> Int>>()!!(RegHandle).toUInt()

fun EventSetInformation(RegHandle: Long, InformationClass: Int, EventInformation: CPointer<*>?, InformationLength: UInt): UInt = proc(procs, 43, "ADVAPI32.dll", "EventSetInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(RegHandle, InformationClass, address(EventInformation), InformationLength.toInt()).toUInt()

fun EventSetInformation(RegHandle: Long, InformationClass: Int, EventInformation: CValuesRef<*>?, InformationLength: UInt): UInt = memScoped { EventSetInformation(RegHandle, InformationClass, EventInformation?.getPointer(this), InformationLength) }

fun EventEnabled(RegHandle: Long, EventDescriptor: CPointer<*>?): UByte = proc(procs, 44, "ADVAPI32.dll", "EventEnabled").toCPointer<CFunction<(Long, Long) -> Int>>()!!(RegHandle, address(EventDescriptor)).toUByte()

fun EventEnabled(RegHandle: Long, EventDescriptor: CValuesRef<*>?): UByte = memScoped { EventEnabled(RegHandle, EventDescriptor?.getPointer(this)) }

fun EventProviderEnabled(RegHandle: Long, Level: UByte, Keyword: ULong): UByte = proc(procs, 45, "ADVAPI32.dll", "EventProviderEnabled").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(RegHandle, Level.toInt(), Keyword.toLong()).toUByte()

fun EventWrite(RegHandle: Long, EventDescriptor: CPointer<*>?, UserDataCount: UInt, UserData: CPointer<*>?): UInt = proc(procs, 46, "ADVAPI32.dll", "EventWrite").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(RegHandle, address(EventDescriptor), UserDataCount.toInt(), address(UserData)).toUInt()

fun EventWrite(RegHandle: Long, EventDescriptor: CValuesRef<*>?, UserDataCount: UInt, UserData: CValuesRef<*>?): UInt = memScoped { EventWrite(RegHandle, EventDescriptor?.getPointer(this), UserDataCount, UserData?.getPointer(this)) }

fun EventWriteTransfer(RegHandle: Long, EventDescriptor: CPointer<*>?, ActivityId: CPointer<*>?, RelatedActivityId: CPointer<*>?, UserDataCount: UInt, UserData: CPointer<*>?): UInt = proc(procs, 47, "ADVAPI32.dll", "EventWriteTransfer").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(RegHandle, address(EventDescriptor), address(ActivityId), address(RelatedActivityId), UserDataCount.toInt(), address(UserData)).toUInt()

fun EventWriteTransfer(RegHandle: Long, EventDescriptor: CValuesRef<*>?, ActivityId: CValuesRef<*>?, RelatedActivityId: CValuesRef<*>?, UserDataCount: UInt, UserData: CValuesRef<*>?): UInt = memScoped { EventWriteTransfer(RegHandle, EventDescriptor?.getPointer(this), ActivityId?.getPointer(this), RelatedActivityId?.getPointer(this), UserDataCount, UserData?.getPointer(this)) }

fun EventWriteEx(RegHandle: Long, EventDescriptor: CPointer<*>?, Filter: ULong, Flags: UInt, ActivityId: CPointer<*>?, RelatedActivityId: CPointer<*>?, UserDataCount: UInt, UserData: CPointer<*>?): UInt = proc(procs, 48, "ADVAPI32.dll", "EventWriteEx").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(RegHandle, address(EventDescriptor), Filter.toLong(), Flags.toInt(), address(ActivityId), address(RelatedActivityId), UserDataCount.toInt(), address(UserData)).toUInt()

fun EventWriteEx(RegHandle: Long, EventDescriptor: CValuesRef<*>?, Filter: ULong, Flags: UInt, ActivityId: CValuesRef<*>?, RelatedActivityId: CValuesRef<*>?, UserDataCount: UInt, UserData: CValuesRef<*>?): UInt = memScoped { EventWriteEx(RegHandle, EventDescriptor?.getPointer(this), Filter, Flags, ActivityId?.getPointer(this), RelatedActivityId?.getPointer(this), UserDataCount, UserData?.getPointer(this)) }

fun EventWriteString(RegHandle: Long, Level: UByte, Keyword: ULong, String: CPointer<*>?): UInt = proc(procs, 49, "ADVAPI32.dll", "EventWriteString").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(RegHandle, Level.toInt(), Keyword.toLong(), address(String)).toUInt()

fun EventWriteString(RegHandle: Long, Level: UByte, Keyword: ULong, String: CValuesRef<*>?): UInt = memScoped { EventWriteString(RegHandle, Level, Keyword, String?.getPointer(this)) }

fun EventActivityIdControl(ControlCode: UInt, ActivityId: CPointer<*>?): UInt = proc(procs, 50, "ADVAPI32.dll", "EventActivityIdControl").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ControlCode.toInt(), address(ActivityId)).toUInt()

fun EventActivityIdControl(ControlCode: UInt, ActivityId: CValuesRef<*>?): UInt = memScoped { EventActivityIdControl(ControlCode, ActivityId?.getPointer(this)) }

fun EventAccessControl(Guid: CPointer<*>?, Operation: UInt, Sid: CPointer<*>?, Rights: UInt, AllowOrDeny: UByte): UInt = proc(procs, 51, "ADVAPI32.dll", "EventAccessControl").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(Guid), Operation.toInt(), address(Sid), Rights.toInt(), AllowOrDeny.toInt()).toUInt()

fun EventAccessControl(Guid: CValuesRef<*>?, Operation: UInt, Sid: CValuesRef<*>?, Rights: UInt, AllowOrDeny: UByte): UInt = memScoped { EventAccessControl(Guid?.getPointer(this), Operation, Sid?.getPointer(this), Rights, AllowOrDeny) }

fun EventAccessQuery(Guid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 52, "ADVAPI32.dll", "EventAccessQuery").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Guid), address(Buffer), address(BufferSize)).toUInt()

fun EventAccessQuery(Guid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { EventAccessQuery(Guid?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun EventAccessRemove(Guid: CPointer<*>?): UInt = proc(procs, 53, "ADVAPI32.dll", "EventAccessRemove").toCPointer<CFunction<(Long) -> Int>>()!!(address(Guid)).toUInt()

fun EventAccessRemove(Guid: CValuesRef<*>?): UInt = memScoped { EventAccessRemove(Guid?.getPointer(this)) }

fun TdhCreatePayloadFilter(ProviderGuid: CPointer<*>?, EventDescriptor: CPointer<*>?, EventMatchANY: UByte, PayloadPredicateCount: UInt, PayloadPredicates: CPointer<*>?, PayloadFilter: CPointer<*>?): UInt = proc(procs, 54, "tdh.dll", "TdhCreatePayloadFilter").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(ProviderGuid), address(EventDescriptor), EventMatchANY.toInt(), PayloadPredicateCount.toInt(), address(PayloadPredicates), address(PayloadFilter)).toUInt()

fun TdhCreatePayloadFilter(ProviderGuid: CValuesRef<*>?, EventDescriptor: CValuesRef<*>?, EventMatchANY: UByte, PayloadPredicateCount: UInt, PayloadPredicates: CValuesRef<*>?, PayloadFilter: CValuesRef<*>?): UInt = memScoped { TdhCreatePayloadFilter(ProviderGuid?.getPointer(this), EventDescriptor?.getPointer(this), EventMatchANY, PayloadPredicateCount, PayloadPredicates?.getPointer(this), PayloadFilter?.getPointer(this)) }

fun TdhDeletePayloadFilter(PayloadFilter: CPointer<*>?): UInt = proc(procs, 55, "tdh.dll", "TdhDeletePayloadFilter").toCPointer<CFunction<(Long) -> Int>>()!!(address(PayloadFilter)).toUInt()

fun TdhDeletePayloadFilter(PayloadFilter: CValuesRef<*>?): UInt = memScoped { TdhDeletePayloadFilter(PayloadFilter?.getPointer(this)) }

fun TdhAggregatePayloadFilters(PayloadFilterCount: UInt, PayloadFilterPtrs: CPointer<*>?, EventMatchALLFlags: CPointer<*>?, EventFilterDescriptor: CPointer<*>?): UInt = proc(procs, 56, "tdh.dll", "TdhAggregatePayloadFilters").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(PayloadFilterCount.toInt(), address(PayloadFilterPtrs), address(EventMatchALLFlags), address(EventFilterDescriptor)).toUInt()

fun TdhAggregatePayloadFilters(PayloadFilterCount: UInt, PayloadFilterPtrs: CValuesRef<*>?, EventMatchALLFlags: CValuesRef<*>?, EventFilterDescriptor: CValuesRef<*>?): UInt = memScoped { TdhAggregatePayloadFilters(PayloadFilterCount, PayloadFilterPtrs?.getPointer(this), EventMatchALLFlags?.getPointer(this), EventFilterDescriptor?.getPointer(this)) }

fun TdhCleanupPayloadEventFilterDescriptor(EventFilterDescriptor: CPointer<*>?): UInt = proc(procs, 57, "tdh.dll", "TdhCleanupPayloadEventFilterDescriptor").toCPointer<CFunction<(Long) -> Int>>()!!(address(EventFilterDescriptor)).toUInt()

fun TdhCleanupPayloadEventFilterDescriptor(EventFilterDescriptor: CValuesRef<*>?): UInt = memScoped { TdhCleanupPayloadEventFilterDescriptor(EventFilterDescriptor?.getPointer(this)) }

fun TdhGetEventInformation(Event: CPointer<*>?, TdhContextCount: UInt, TdhContext: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 58, "TDH.dll", "TdhGetEventInformation").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(Event), TdhContextCount.toInt(), address(TdhContext), address(Buffer), address(BufferSize)).toUInt()

fun TdhGetEventInformation(Event: CValuesRef<*>?, TdhContextCount: UInt, TdhContext: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { TdhGetEventInformation(Event?.getPointer(this), TdhContextCount, TdhContext?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun TdhGetEventMapInformation(pEvent: CPointer<*>?, pMapName: CPointer<*>?, pBuffer: CPointer<*>?, pBufferSize: CPointer<*>?): UInt = proc(procs, 59, "TDH.dll", "TdhGetEventMapInformation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pEvent), address(pMapName), address(pBuffer), address(pBufferSize)).toUInt()

fun TdhGetEventMapInformation(pEvent: CValuesRef<*>?, pMapName: CValuesRef<*>?, pBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?): UInt = memScoped { TdhGetEventMapInformation(pEvent?.getPointer(this), pMapName?.getPointer(this), pBuffer?.getPointer(this), pBufferSize?.getPointer(this)) }

fun TdhGetPropertySize(pEvent: CPointer<*>?, TdhContextCount: UInt, pTdhContext: CPointer<*>?, PropertyDataCount: UInt, pPropertyData: CPointer<*>?, pPropertySize: CPointer<*>?): UInt = proc(procs, 60, "TDH.dll", "TdhGetPropertySize").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pEvent), TdhContextCount.toInt(), address(pTdhContext), PropertyDataCount.toInt(), address(pPropertyData), address(pPropertySize)).toUInt()

fun TdhGetPropertySize(pEvent: CValuesRef<*>?, TdhContextCount: UInt, pTdhContext: CValuesRef<*>?, PropertyDataCount: UInt, pPropertyData: CValuesRef<*>?, pPropertySize: CValuesRef<*>?): UInt = memScoped { TdhGetPropertySize(pEvent?.getPointer(this), TdhContextCount, pTdhContext?.getPointer(this), PropertyDataCount, pPropertyData?.getPointer(this), pPropertySize?.getPointer(this)) }

fun TdhGetProperty(pEvent: CPointer<*>?, TdhContextCount: UInt, pTdhContext: CPointer<*>?, PropertyDataCount: UInt, pPropertyData: CPointer<*>?, BufferSize: UInt, pBuffer: CPointer<*>?): UInt = proc(procs, 61, "TDH.dll", "TdhGetProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(pEvent), TdhContextCount.toInt(), address(pTdhContext), PropertyDataCount.toInt(), address(pPropertyData), BufferSize.toInt(), address(pBuffer)).toUInt()

fun TdhGetProperty(pEvent: CValuesRef<*>?, TdhContextCount: UInt, pTdhContext: CValuesRef<*>?, PropertyDataCount: UInt, pPropertyData: CValuesRef<*>?, BufferSize: UInt, pBuffer: CValuesRef<*>?): UInt = memScoped { TdhGetProperty(pEvent?.getPointer(this), TdhContextCount, pTdhContext?.getPointer(this), PropertyDataCount, pPropertyData?.getPointer(this), BufferSize, pBuffer?.getPointer(this)) }

fun TdhEnumerateProviders(pBuffer: CPointer<*>?, pBufferSize: CPointer<*>?): UInt = proc(procs, 62, "TDH.dll", "TdhEnumerateProviders").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pBuffer), address(pBufferSize)).toUInt()

fun TdhEnumerateProviders(pBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?): UInt = memScoped { TdhEnumerateProviders(pBuffer?.getPointer(this), pBufferSize?.getPointer(this)) }

fun TdhEnumerateProvidersForDecodingSource(filter: Int, buffer: CPointer<*>?, bufferSize: UInt, bufferRequired: CPointer<*>?): UInt = proc(procs, 63, "tdh.dll", "TdhEnumerateProvidersForDecodingSource").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(filter, address(buffer), bufferSize.toInt(), address(bufferRequired)).toUInt()

fun TdhEnumerateProvidersForDecodingSource(filter: Int, buffer: CValuesRef<*>?, bufferSize: UInt, bufferRequired: CValuesRef<*>?): UInt = memScoped { TdhEnumerateProvidersForDecodingSource(filter, buffer?.getPointer(this), bufferSize, bufferRequired?.getPointer(this)) }

fun TdhQueryProviderFieldInformation(pGuid: CPointer<*>?, EventFieldValue: ULong, EventFieldType: Int, pBuffer: CPointer<*>?, pBufferSize: CPointer<*>?): UInt = proc(procs, 64, "TDH.dll", "TdhQueryProviderFieldInformation").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pGuid), EventFieldValue.toLong(), EventFieldType, address(pBuffer), address(pBufferSize)).toUInt()

fun TdhQueryProviderFieldInformation(pGuid: CValuesRef<*>?, EventFieldValue: ULong, EventFieldType: Int, pBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?): UInt = memScoped { TdhQueryProviderFieldInformation(pGuid?.getPointer(this), EventFieldValue, EventFieldType, pBuffer?.getPointer(this), pBufferSize?.getPointer(this)) }

fun TdhEnumerateProviderFieldInformation(pGuid: CPointer<*>?, EventFieldType: Int, pBuffer: CPointer<*>?, pBufferSize: CPointer<*>?): UInt = proc(procs, 65, "TDH.dll", "TdhEnumerateProviderFieldInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pGuid), EventFieldType, address(pBuffer), address(pBufferSize)).toUInt()

fun TdhEnumerateProviderFieldInformation(pGuid: CValuesRef<*>?, EventFieldType: Int, pBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?): UInt = memScoped { TdhEnumerateProviderFieldInformation(pGuid?.getPointer(this), EventFieldType, pBuffer?.getPointer(this), pBufferSize?.getPointer(this)) }

fun TdhEnumerateProviderFilters(Guid: CPointer<*>?, TdhContextCount: UInt, TdhContext: CPointer<*>?, FilterCount: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 66, "tdh.dll", "TdhEnumerateProviderFilters").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(Guid), TdhContextCount.toInt(), address(TdhContext), address(FilterCount), address(Buffer), address(BufferSize)).toUInt()

fun TdhEnumerateProviderFilters(Guid: CValuesRef<*>?, TdhContextCount: UInt, TdhContext: CValuesRef<*>?, FilterCount: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { TdhEnumerateProviderFilters(Guid?.getPointer(this), TdhContextCount, TdhContext?.getPointer(this), FilterCount?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun TdhLoadManifest(Manifest: CPointer<*>?): UInt = proc(procs, 67, "TDH.dll", "TdhLoadManifest").toCPointer<CFunction<(Long) -> Int>>()!!(address(Manifest)).toUInt()

fun TdhLoadManifest(Manifest: CValuesRef<*>?): UInt = memScoped { TdhLoadManifest(Manifest?.getPointer(this)) }

fun TdhLoadManifestFromMemory(pData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 68, "TDH.dll", "TdhLoadManifestFromMemory").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pData), cbData.toInt()).toUInt()

fun TdhLoadManifestFromMemory(pData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { TdhLoadManifestFromMemory(pData?.getPointer(this), cbData) }

fun TdhUnloadManifest(Manifest: CPointer<*>?): UInt = proc(procs, 69, "TDH.dll", "TdhUnloadManifest").toCPointer<CFunction<(Long) -> Int>>()!!(address(Manifest)).toUInt()

fun TdhUnloadManifest(Manifest: CValuesRef<*>?): UInt = memScoped { TdhUnloadManifest(Manifest?.getPointer(this)) }

fun TdhUnloadManifestFromMemory(pData: CPointer<*>?, cbData: UInt): UInt = proc(procs, 70, "TDH.dll", "TdhUnloadManifestFromMemory").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pData), cbData.toInt()).toUInt()

fun TdhUnloadManifestFromMemory(pData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { TdhUnloadManifestFromMemory(pData?.getPointer(this), cbData) }

fun TdhFormatProperty(EventInfo: CPointer<*>?, MapInfo: CPointer<*>?, PointerSize: UInt, PropertyInType: UShort, PropertyOutType: UShort, PropertyLength: UShort, UserDataLength: UShort, UserData: CPointer<*>?, BufferSize: CPointer<*>?, Buffer: CPointer<*>?, UserDataConsumed: CPointer<*>?): UInt = proc(procs, 71, "TDH.dll", "TdhFormatProperty").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(EventInfo), address(MapInfo), PointerSize.toInt(), PropertyInType.toInt(), PropertyOutType.toInt(), PropertyLength.toInt(), UserDataLength.toInt(), address(UserData), address(BufferSize), address(Buffer), address(UserDataConsumed)).toUInt()

fun TdhFormatProperty(EventInfo: CValuesRef<*>?, MapInfo: CValuesRef<*>?, PointerSize: UInt, PropertyInType: UShort, PropertyOutType: UShort, PropertyLength: UShort, UserDataLength: UShort, UserData: CValuesRef<*>?, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?, UserDataConsumed: CValuesRef<*>?): UInt = memScoped { TdhFormatProperty(EventInfo?.getPointer(this), MapInfo?.getPointer(this), PointerSize, PropertyInType, PropertyOutType, PropertyLength, UserDataLength, UserData?.getPointer(this), BufferSize?.getPointer(this), Buffer?.getPointer(this), UserDataConsumed?.getPointer(this)) }

fun TdhOpenDecodingHandle(Handle: CPointer<*>?): UInt = proc(procs, 72, "tdh.dll", "TdhOpenDecodingHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(Handle)).toUInt()

fun TdhOpenDecodingHandle(Handle: CValuesRef<*>?): UInt = memScoped { TdhOpenDecodingHandle(Handle?.getPointer(this)) }

fun TdhSetDecodingParameter(Handle: Long, TdhContext: CPointer<*>?): UInt = proc(procs, 73, "tdh.dll", "TdhSetDecodingParameter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Handle, address(TdhContext)).toUInt()

fun TdhSetDecodingParameter(Handle: Long, TdhContext: CValuesRef<*>?): UInt = memScoped { TdhSetDecodingParameter(Handle, TdhContext?.getPointer(this)) }

fun TdhGetDecodingParameter(Handle: Long, TdhContext: CPointer<*>?): UInt = proc(procs, 74, "tdh.dll", "TdhGetDecodingParameter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Handle, address(TdhContext)).toUInt()

fun TdhGetDecodingParameter(Handle: Long, TdhContext: CValuesRef<*>?): UInt = memScoped { TdhGetDecodingParameter(Handle, TdhContext?.getPointer(this)) }

fun TdhGetWppProperty(Handle: Long, EventRecord: CPointer<*>?, PropertyName: CPointer<*>?, BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 75, "tdh.dll", "TdhGetWppProperty").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(Handle, address(EventRecord), address(PropertyName), address(BufferSize), address(Buffer)).toUInt()

fun TdhGetWppProperty(Handle: Long, EventRecord: CValuesRef<*>?, PropertyName: CValuesRef<*>?, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { TdhGetWppProperty(Handle, EventRecord?.getPointer(this), PropertyName?.getPointer(this), BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun TdhGetWppMessage(Handle: Long, EventRecord: CPointer<*>?, BufferSize: CPointer<*>?, Buffer: CPointer<*>?): UInt = proc(procs, 76, "tdh.dll", "TdhGetWppMessage").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(Handle, address(EventRecord), address(BufferSize), address(Buffer)).toUInt()

fun TdhGetWppMessage(Handle: Long, EventRecord: CValuesRef<*>?, BufferSize: CValuesRef<*>?, Buffer: CValuesRef<*>?): UInt = memScoped { TdhGetWppMessage(Handle, EventRecord?.getPointer(this), BufferSize?.getPointer(this), Buffer?.getPointer(this)) }

fun TdhCloseDecodingHandle(Handle: Long): UInt = proc(procs, 77, "tdh.dll", "TdhCloseDecodingHandle").toCPointer<CFunction<(Long) -> Int>>()!!(Handle).toUInt()

fun TdhLoadManifestFromBinary(BinaryPath: CPointer<*>?): UInt = proc(procs, 78, "tdh.dll", "TdhLoadManifestFromBinary").toCPointer<CFunction<(Long) -> Int>>()!!(address(BinaryPath)).toUInt()

fun TdhLoadManifestFromBinary(BinaryPath: CValuesRef<*>?): UInt = memScoped { TdhLoadManifestFromBinary(BinaryPath?.getPointer(this)) }

fun TdhEnumerateManifestProviderEvents(ProviderGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 79, "TDH.dll", "TdhEnumerateManifestProviderEvents").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ProviderGuid), address(Buffer), address(BufferSize)).toUInt()

fun TdhEnumerateManifestProviderEvents(ProviderGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { TdhEnumerateManifestProviderEvents(ProviderGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun TdhGetManifestEventInformation(ProviderGuid: CPointer<*>?, EventDescriptor: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 80, "TDH.dll", "TdhGetManifestEventInformation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(ProviderGuid), address(EventDescriptor), address(Buffer), address(BufferSize)).toUInt()

fun TdhGetManifestEventInformation(ProviderGuid: CValuesRef<*>?, EventDescriptor: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { TdhGetManifestEventInformation(ProviderGuid?.getPointer(this), EventDescriptor?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun CveEventWrite(CveId: CPointer<*>?, AdditionalDetails: CPointer<*>?): Int = proc(procs, 81, "ADVAPI32.dll", "CveEventWrite").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(CveId), address(AdditionalDetails))

fun CveEventWrite(CveId: CValuesRef<*>?, AdditionalDetails: CValuesRef<*>?): Int = memScoped { CveEventWrite(CveId?.getPointer(this), AdditionalDetails?.getPointer(this)) }

class CLASSIC_EVENT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val EventGuid: GUID get() = memberAt(0L)
    var Type: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(17L)
}

class CONTROLTRACE_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

val CTraceRelogger: CValue<GUID> get() = guidOf(0x7b40792du, 0x5ffu, 0x44c4u, 0x9058f440c71f17d4uL)

typealias DECODING_SOURCE = Int

const val DecodingSourceXMLFile: Int = 0

const val DecodingSourceWbem: Int = 1

const val DecodingSourceWPP: Int = 2

const val DecodingSourceTlg: Int = 3

const val DecodingSourceMax: Int = 4

typealias ENABLECALLBACK_ENABLED_STATE = UInt

const val EVENT_CONTROL_CODE_DISABLE_PROVIDER: UInt = 0x0u

const val EVENT_CONTROL_CODE_ENABLE_PROVIDER: UInt = 0x1u

const val EVENT_CONTROL_CODE_CAPTURE_STATE: UInt = 0x2u

class ENABLE_TRACE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EnableProperty: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ControlFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val SourceId: GUID get() = memberAt(12L)
    var EnableFilterDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FilterDescCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class ENABLE_TRACE_PARAMETERS_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EnableProperty: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ControlFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val SourceId: GUID get() = memberAt(12L)
    var EnableFilterDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class ETW_BUFFER_CALLBACK_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val TraceHandle: PROCESSTRACE_HANDLE get() = memberAt(0L)
    var LogfileHeader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BuffersRead: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class ETW_BUFFER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var ProcessorNumber: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Alignment: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var ProcessorIndex: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var LoggerId: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class ETW_BUFFER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val Reserved1: CPointer<UIntVar> get() = arrayMemberAt(0L)
    var TimeStamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Reserved2: CPointer<UIntVar> get() = arrayMemberAt(24L)
    val ClientContext: ETW_BUFFER_CONTEXT get() = memberAt(40L)
    var Reserved3: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var FilledBytes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Reserved4: CPointer<UIntVar> get() = arrayMemberAt(52L)
}

typealias ETW_COMPRESSION_RESUMPTION_MODE = Int

const val EtwCompressionModeRestart: Int = 0

const val EtwCompressionModeNoDisable: Int = 1

const val EtwCompressionModeNoRestart: Int = 2

typealias ETW_CONTEXT_REGISTER_TYPES = Int

const val EtwContextRegisterTypeNone: Int = 0

const val EtwContextRegisterTypeControl: Int = 1

const val EtwContextRegisterTypeInteger: Int = 2

class ETW_OPEN_TRACE_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ProcessTraceModes: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var EventCallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BufferCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BufferCallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class ETW_PMC_COUNTER_OWNER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var OwnerType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ProfileSource: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OwnerTag: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ETW_PMC_COUNTER_OWNERSHIP_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ProcessorNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfCounters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val CounterOwners: CPointer<ETW_PMC_COUNTER_OWNER> get() = arrayMemberAt(8L)
}

typealias ETW_PMC_COUNTER_OWNER_TYPE = Int

const val EtwPmcOwnerFree: Int = 0

const val EtwPmcOwnerUntagged: Int = 1

const val EtwPmcOwnerTagged: Int = 2

const val EtwPmcOwnerTaggedWithSource: Int = 3

class ETW_PMC_SESSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LoggerId: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ProfileSourceCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HookIdCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias ETW_PROCESS_HANDLE_INFO_TYPE = Int

const val EtwQueryPartitionInformation: Int = 1

const val EtwQueryPartitionInformationV2: Int = 2

const val EtwQueryLastDroppedTimes: Int = 3

const val EtwQueryLogFileHeader: Int = 4

const val EtwQueryProcessHandleInfoMax: Int = 5

typealias ETW_PROCESS_TRACE_MODES = Int

const val ETW_PROCESS_TRACE_MODE_NONE: Int = 0

const val ETW_PROCESS_TRACE_MODE_RAW_TIMESTAMP: Int = 1

typealias ETW_PROVIDER_TRAIT_TYPE = Int

const val EtwProviderTraitTypeGroup: Int = 1

const val EtwProviderTraitDecodeGuid: Int = 2

const val EtwProviderTraitTypeMax: Int = 3

class ETW_TRACE_PARTITION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val PartitionId: GUID get() = memberAt(0L)
    val ParentId: GUID get() = memberAt(16L)
    var QpcOffsetFromRoot: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var PartitionType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class ETW_TRACE_PARTITION_INFORMATION_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var QpcOffsetFromRoot: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var PartitionType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PartitionId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ParentId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias EVENTSECURITYOPERATION = Int

const val EventSecuritySetDACL: Int = 0

const val EventSecuritySetSACL: Int = 1

const val EventSecurityAddDACL: Int = 2

const val EventSecurityAddSACL: Int = 3

const val EventSecurityMax: Int = 4

class EVENT_DATA_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var Type: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Reserved1: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var Reserved2: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var Reserved: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Ptr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
}

class EVENT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Id: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Version: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Channel: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Level: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Opcode: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Task: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Keyword: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class EVENT_EXTENDED_ITEM_EVENT_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Key: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class EVENT_EXTENDED_ITEM_INSTANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var InstanceId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ParentInstanceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ParentGuid: GUID get() = memberAt(8L)
}

class EVENT_EXTENDED_ITEM_PEBS_INDEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var PebsIndex: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class EVENT_EXTENDED_ITEM_PMC_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    val Counter: CPointer<ULongVar> get() = arrayMemberAt(0L)
}

class EVENT_EXTENDED_ITEM_PROCESS_START_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ProcessStartKey: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class EVENT_EXTENDED_ITEM_RELATED_ACTIVITYID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val RelatedActivityId: GUID get() = memberAt(0L)
}

class EVENT_EXTENDED_ITEM_STACK_KEY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MatchId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var StackKey: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Padding: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class EVENT_EXTENDED_ITEM_STACK_KEY64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MatchId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var StackKey: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class EVENT_EXTENDED_ITEM_STACK_TRACE32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MatchId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Address: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class EVENT_EXTENDED_ITEM_STACK_TRACE64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var MatchId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Address: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

class EVENT_EXTENDED_ITEM_TS_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias EVENT_FIELD_TYPE = Int

const val EventKeywordInformation: Int = 0

const val EventLevelInformation: Int = 1

const val EventChannelInformation: Int = 2

const val EventTaskInformation: Int = 3

const val EventOpcodeInformation: Int = 4

const val EventInformationMax: Int = 5

class EVENT_FILTER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Ptr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class EVENT_FILTER_EVENT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var FilterIn: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Count: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Events: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class EVENT_FILTER_EVENT_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MatchAnyKeyword: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MatchAllKeyword: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Level: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var FilterIn: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var NameCount: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    val Names: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class EVENT_FILTER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Id: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Version: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(3L)
    var InstanceId: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NextOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class EVENT_FILTER_LEVEL_KW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MatchAnyKeyword: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MatchAllKeyword: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Level: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var FilterIn: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
}

class EVENT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var KernelTime: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var UserTime: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var ProcessorTime: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var Size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HeaderType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var EventProperty: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ThreadId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeStamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val ProviderId: GUID get() = memberAt(24L)
    val EventDescriptor: EVENT_DESCRIPTOR get() = memberAt(40L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
    val ActivityId: GUID get() = memberAt(64L)
}

class EVENT_HEADER_EXTENDED_DATA_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var Reserved1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ExtType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(4L)
    var DataSize: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var DataPtr: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias EVENT_INFO_CLASS = Int

const val EventProviderBinaryTrackInfo: Int = 0

const val EventProviderSetReserved1: Int = 1

const val EventProviderSetTraits: Int = 2

const val EventProviderUseDescriptorType: Int = 3

const val EventProviderSetReserved2: Int = 4

const val MaxEventInfo: Int = 5

class EVENT_INSTANCE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var HeaderType: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var MarkerFlags: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        var FieldTypeFlags: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Class_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var Type: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Level: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var Version: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Class: _Class_e__Struct get() = memberAt(0L)
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var KernelTime: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var UserTime: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var EventId: UInt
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

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        var ProcessorTime: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var Size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(2L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(4L)
    var ThreadId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeStamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var RegHandle: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var InstanceId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ParentInstanceId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(40L)
    var ParentRegHandle: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
}

class EVENT_INSTANCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RegHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InstanceId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EVENT_MAP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var InputOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var OutputOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class EVENT_MAP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var MapEntryValueType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var FormatStringOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var NameOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flag: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var EntryCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    val MapEntryArray: CPointer<EVENT_MAP_ENTRY> get() = arrayMemberAt(16L)
}

class EVENT_PROPERTY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        class _nonStructType(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var InType: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var OutType: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var MapNameOffset: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _structType(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var StructStartIndex: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var NumOfStructMembers: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var padding: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _customSchemaType(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var InType: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var OutType: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var CustomSchemaOffset: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val nonStructType: _nonStructType get() = memberAt(0L)
        val structType: _structType get() = memberAt(0L)
        val customSchemaType: _customSchemaType get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var count: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var countPropertyIndex: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var length: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var lengthPropertyIndex: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _Anonymous4_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Reserved: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NameOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(8L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(16L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(18L)
    val Anonymous4: _Anonymous4_e__Union get() = memberAt(20L)
}

class EVENT_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val EventHeader: EVENT_HEADER get() = memberAt(0L)
    val BufferContext: ETW_BUFFER_CONTEXT get() = memberAt(80L)
    var ExtendedDataCount: UShort
        get() = memberAt<UShortVar>(84L).value
        set(value) {
            memberAt<UShortVar>(84L).value = value
        }
    var UserDataLength: UShort
        get() = memberAt<UShortVar>(86L).value
        set(value) {
            memberAt<UShortVar>(86L).value = value
        }
    var ExtendedData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var UserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var UserContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class EVENT_TRACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ClientContext: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val BufferContext: ETW_BUFFER_CONTEXT get() = memberAt(0L)
    }

    val Header: EVENT_TRACE_HEADER get() = memberAt(0L)
    var InstanceId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ParentInstanceId: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val ParentGuid: GUID get() = memberAt(56L)
    var MofData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var MofLength: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(84L)
}

typealias EVENT_TRACE_CONTROL = UInt

const val EVENT_TRACE_CONTROL_FLUSH: UInt = 0x3u

const val EVENT_TRACE_CONTROL_QUERY: UInt = 0x0u

const val EVENT_TRACE_CONTROL_STOP: UInt = 0x1u

const val EVENT_TRACE_CONTROL_UPDATE: UInt = 0x2u

typealias EVENT_TRACE_FLAG = UInt

const val EVENT_TRACE_FLAG_ALPC: UInt = 0x100000u

const val EVENT_TRACE_FLAG_CSWITCH: UInt = 0x10u

const val EVENT_TRACE_FLAG_DBGPRINT: UInt = 0x40000u

const val EVENT_TRACE_FLAG_DISK_FILE_IO: UInt = 0x200u

const val EVENT_TRACE_FLAG_DISK_IO: UInt = 0x100u

const val EVENT_TRACE_FLAG_DISK_IO_INIT: UInt = 0x400u

const val EVENT_TRACE_FLAG_DISPATCHER: UInt = 0x800u

const val EVENT_TRACE_FLAG_DPC: UInt = 0x20u

const val EVENT_TRACE_FLAG_DRIVER: UInt = 0x800000u

const val EVENT_TRACE_FLAG_FILE_IO: UInt = 0x2000000u

const val EVENT_TRACE_FLAG_FILE_IO_INIT: UInt = 0x4000000u

const val EVENT_TRACE_FLAG_IMAGE_LOAD: UInt = 0x4u

const val EVENT_TRACE_FLAG_INTERRUPT: UInt = 0x40u

const val EVENT_TRACE_FLAG_JOB: UInt = 0x80000u

const val EVENT_TRACE_FLAG_MEMORY_HARD_FAULTS: UInt = 0x2000u

const val EVENT_TRACE_FLAG_MEMORY_PAGE_FAULTS: UInt = 0x1000u

const val EVENT_TRACE_FLAG_NETWORK_TCPIP: UInt = 0x10000u

const val EVENT_TRACE_FLAG_NO_SYSCONFIG: UInt = 0x10000000u

const val EVENT_TRACE_FLAG_PROCESS: UInt = 0x1u

const val EVENT_TRACE_FLAG_PROCESS_COUNTERS: UInt = 0x8u

const val EVENT_TRACE_FLAG_PROFILE: UInt = 0x1000000u

const val EVENT_TRACE_FLAG_REGISTRY: UInt = 0x20000u

const val EVENT_TRACE_FLAG_SPLIT_IO: UInt = 0x200000u

const val EVENT_TRACE_FLAG_SYSTEMCALL: UInt = 0x80u

const val EVENT_TRACE_FLAG_THREAD: UInt = 0x2u

const val EVENT_TRACE_FLAG_VAMAP: UInt = 0x8000u

const val EVENT_TRACE_FLAG_VIRTUAL_ALLOC: UInt = 0x4000u

class EVENT_TRACE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var HeaderType: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var MarkerFlags: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        var FieldTypeFlags: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Class_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var Type: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Level: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var Version: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Class: _Class_e__Struct get() = memberAt(0L)
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val Guid: GUID get() = memberAt(0L)
        var GuidPtr: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    class _Anonymous4_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var KernelTime: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var UserTime: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var ClientContext: UInt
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

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        var ProcessorTime: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var Size: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(2L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(4L)
    var ThreadId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TimeStamp: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(24L)
    val Anonymous4: _Anonymous4_e__Union get() = memberAt(40L)
}

class EVENT_TRACE_LOGFILEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(448, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var LogFileMode: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ProcessTraceMode: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var EventCallback: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var EventRecordCallback: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var LogFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LoggerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CurrentTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var BuffersRead: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(28L)
    val CurrentEvent: EVENT_TRACE get() = memberAt(32L)
    val LogfileHeader: TRACE_LOGFILE_HEADER get() = memberAt(120L)
    var BufferCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(400L).value
        set(value) {
            memberAt<COpaquePointerVar>(400L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(408L).value
        set(value) {
            memberAt<UIntVar>(408L).value = value
        }
    var Filled: UInt
        get() = memberAt<UIntVar>(412L).value
        set(value) {
            memberAt<UIntVar>(412L).value = value
        }
    var EventsLost: UInt
        get() = memberAt<UIntVar>(416L).value
        set(value) {
            memberAt<UIntVar>(416L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(424L)
    var IsKernelTrace: UInt
        get() = memberAt<UIntVar>(432L).value
        set(value) {
            memberAt<UIntVar>(432L).value = value
        }
    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(440L).value
        set(value) {
            memberAt<COpaquePointerVar>(440L).value = value
        }
}

class EVENT_TRACE_LOGFILEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(448, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var LogFileMode: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ProcessTraceMode: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var EventCallback: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var EventRecordCallback: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var LogFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LoggerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CurrentTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var BuffersRead: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(28L)
    val CurrentEvent: EVENT_TRACE get() = memberAt(32L)
    val LogfileHeader: TRACE_LOGFILE_HEADER get() = memberAt(120L)
    var BufferCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(400L).value
        set(value) {
            memberAt<COpaquePointerVar>(400L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(408L).value
        set(value) {
            memberAt<UIntVar>(408L).value = value
        }
    var Filled: UInt
        get() = memberAt<UIntVar>(412L).value
        set(value) {
            memberAt<UIntVar>(412L).value = value
        }
    var EventsLost: UInt
        get() = memberAt<UIntVar>(416L).value
        set(value) {
            memberAt<UIntVar>(416L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(424L)
    var IsKernelTrace: UInt
        get() = memberAt<UIntVar>(432L).value
        set(value) {
            memberAt<UIntVar>(432L).value = value
        }
    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(440L).value
        set(value) {
            memberAt<COpaquePointerVar>(440L).value = value
        }
}

class EVENT_TRACE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var AgeLimit: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var FlushThreshold: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    val Wnode: WNODE_HEADER get() = memberAt(0L)
    var BufferSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MinimumBuffers: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MaximumBuffers: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var MaximumFileSize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var LogFileMode: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var FlushTimer: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var EnableFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(76L)
    var NumberOfBuffers: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var FreeBuffers: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var EventsLost: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var BuffersWritten: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var LogBuffersLost: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var RealTimeBuffersLost: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var LoggerThreadId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var LogFileNameOffset: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var LoggerNameOffset: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
}

class EVENT_TRACE_PROPERTIES_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var AgeLimit: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var FlushThreshold: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var V2Control: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var V2Options: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Wnode: WNODE_HEADER get() = memberAt(0L)
    var BufferSize: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var MinimumBuffers: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MaximumBuffers: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var MaximumFileSize: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var LogFileMode: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var FlushTimer: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var EnableFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(76L)
    var NumberOfBuffers: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var FreeBuffers: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var EventsLost: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var BuffersWritten: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var LogBuffersLost: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var RealTimeBuffersLost: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var LoggerThreadId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var LogFileNameOffset: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var LoggerNameOffset: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(120L)
    var FilterDescCount: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var FilterDesc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(136L)
}

private fun abiITraceEvent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEvent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEvent_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEvent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiITraceEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEvent_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceEvent_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceEvent_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceEvent_11(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiITraceEvent_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEvent_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEvent_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITraceEvent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(NewEvent: CPointer<*>?): Int = checkHresult(abiITraceEvent_3(ptr, NewEvent))
    fun Clone(NewEvent: CValuesRef<*>?): Int = memScoped { Clone(NewEvent?.getPointer(this)) }
    fun GetUserContext(UserContext: CPointer<*>?): Int = checkHresult(abiITraceEvent_4(ptr, UserContext))
    fun GetUserContext(UserContext: CValuesRef<*>?): Int = memScoped { GetUserContext(UserContext?.getPointer(this)) }
    fun GetEventRecord(EventRecord: CPointer<*>?): Int = checkHresult(abiITraceEvent_5(ptr, EventRecord))
    fun GetEventRecord(EventRecord: CValuesRef<*>?): Int = memScoped { GetEventRecord(EventRecord?.getPointer(this)) }
    fun SetPayload(Payload: CPointer<*>?, PayloadSize: UInt): Int = checkHresult(abiITraceEvent_6(ptr, Payload, PayloadSize))
    fun SetPayload(Payload: CValuesRef<*>?, PayloadSize: UInt): Int = memScoped { SetPayload(Payload?.getPointer(this), PayloadSize) }
    fun SetEventDescriptor(EventDescriptor: CPointer<*>?): Int = checkHresult(abiITraceEvent_7(ptr, EventDescriptor))
    fun SetEventDescriptor(EventDescriptor: CValuesRef<*>?): Int = memScoped { SetEventDescriptor(EventDescriptor?.getPointer(this)) }
    fun SetProcessId(ProcessId: UInt): Int = checkHresult(abiITraceEvent_8(ptr, ProcessId))
    fun SetProcessorIndex(ProcessorIndex: UInt): Int = checkHresult(abiITraceEvent_9(ptr, ProcessorIndex))
    fun SetThreadId(ThreadId: UInt): Int = checkHresult(abiITraceEvent_10(ptr, ThreadId))
    fun SetThreadTimes(KernelTime: UInt, UserTime: UInt): Int = checkHresult(abiITraceEvent_11(ptr, KernelTime, UserTime))
    fun SetActivityId(ActivityId: CPointer<*>?): Int = checkHresult(abiITraceEvent_12(ptr, ActivityId))
    fun SetActivityId(ActivityId: CValuesRef<*>?): Int = memScoped { SetActivityId(ActivityId?.getPointer(this)) }
    fun SetTimeStamp(TimeStamp: CPointer<*>?): Int = checkHresult(abiITraceEvent_13(ptr, TimeStamp))
    fun SetTimeStamp(TimeStamp: CValuesRef<*>?): Int = memScoped { SetTimeStamp(TimeStamp?.getPointer(this)) }
    fun SetProviderId(ProviderId: CPointer<*>?): Int = checkHresult(abiITraceEvent_14(ptr, ProviderId))
    fun SetProviderId(ProviderId: CValuesRef<*>?): Int = memScoped { SetProviderId(ProviderId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc97f40u, 0x9028u, 0x4ff3u, 0x9b627d1f79ca7bcbuL)
    }
}

interface ITraceEventImpl {
    fun Clone(NewEvent: COpaquePointer?): Int
    fun GetUserContext(UserContext: COpaquePointer?): Int
    fun GetEventRecord(EventRecord: COpaquePointer?): Int
    fun SetPayload(Payload: COpaquePointer?, PayloadSize: UInt): Int
    fun SetEventDescriptor(EventDescriptor: COpaquePointer?): Int
    fun SetProcessId(ProcessId: UInt): Int
    fun SetProcessorIndex(ProcessorIndex: UInt): Int
    fun SetThreadId(ThreadId: UInt): Int
    fun SetThreadTimes(KernelTime: UInt, UserTime: UInt): Int
    fun SetActivityId(ActivityId: COpaquePointer?): Int
    fun SetTimeStamp(TimeStamp: COpaquePointer?): Int
    fun SetProviderId(ProviderId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc97f40u, 0x9028u, 0x4ff3u, 0x9b627d1f79ca7bcbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc97f40u, 0x9028u, 0x4ff3u, 0x9b627d1f79ca7bcbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).GetUserContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).GetEventRecord(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITraceEventImpl).SetPayload(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).SetEventDescriptor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceEventImpl).SetProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceEventImpl).SetProcessorIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceEventImpl).SetThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ITraceEventImpl).SetThreadTimes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).SetActivityId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).SetTimeStamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventImpl).SetProviderId(a0) } },
            ))
        }
    }
}

private fun abiITraceEventCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITraceEventCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceEventCallback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITraceEventCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnBeginProcessTrace(HeaderEvent: CPointer<*>?, Relogger: CPointer<*>?): Int = checkHresult(abiITraceEventCallback_3(ptr, HeaderEvent, Relogger))
    fun OnBeginProcessTrace(HeaderEvent: CValuesRef<*>?, Relogger: CValuesRef<*>?): Int = memScoped { OnBeginProcessTrace(HeaderEvent?.getPointer(this), Relogger?.getPointer(this)) }
    fun OnFinalizeProcessTrace(Relogger: CPointer<*>?): Int = checkHresult(abiITraceEventCallback_4(ptr, Relogger))
    fun OnFinalizeProcessTrace(Relogger: CValuesRef<*>?): Int = memScoped { OnFinalizeProcessTrace(Relogger?.getPointer(this)) }
    fun OnEvent(Event: CPointer<*>?, Relogger: CPointer<*>?): Int = checkHresult(abiITraceEventCallback_5(ptr, Event, Relogger))
    fun OnEvent(Event: CValuesRef<*>?, Relogger: CValuesRef<*>?): Int = memScoped { OnEvent(Event?.getPointer(this), Relogger?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ed25501u, 0x593fu, 0x43e9u, 0x8f383ab46f5a4a52uL)
    }
}

interface ITraceEventCallbackImpl {
    fun OnBeginProcessTrace(HeaderEvent: COpaquePointer?, Relogger: COpaquePointer?): Int
    fun OnFinalizeProcessTrace(Relogger: COpaquePointer?): Int
    fun OnEvent(Event: COpaquePointer?, Relogger: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ed25501u, 0x593fu, 0x43e9u, 0x8f383ab46f5a4a52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ed25501u, 0x593fu, 0x43e9u, 0x8f383ab46f5a4a52uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITraceEventCallbackImpl).OnBeginProcessTrace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceEventCallbackImpl).OnFinalizeProcessTrace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITraceEventCallbackImpl).OnEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiITraceRelogger_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITraceRelogger_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiITraceRelogger_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceRelogger_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceRelogger_7(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiITraceRelogger_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITraceRelogger_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceRelogger_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceRelogger_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITraceRelogger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddLogfileTraceStream(LogfileName: CPointer<*>?, UserContext: CPointer<*>?, TraceStreamId: CPointer<*>?): Int = checkHresult(abiITraceRelogger_3(ptr, LogfileName, UserContext, TraceStreamId))
    fun AddLogfileTraceStream(LogfileName: CValuesRef<*>?, UserContext: CValuesRef<*>?, TraceStreamId: CValuesRef<*>?): Int = memScoped { AddLogfileTraceStream(LogfileName?.getPointer(this), UserContext?.getPointer(this), TraceStreamId?.getPointer(this)) }
    fun AddRealtimeTraceStream(LoggerName: CPointer<*>?, UserContext: CPointer<*>?, TraceStreamId: CPointer<*>?): Int = checkHresult(abiITraceRelogger_4(ptr, LoggerName, UserContext, TraceStreamId))
    fun AddRealtimeTraceStream(LoggerName: CValuesRef<*>?, UserContext: CValuesRef<*>?, TraceStreamId: CValuesRef<*>?): Int = memScoped { AddRealtimeTraceStream(LoggerName?.getPointer(this), UserContext?.getPointer(this), TraceStreamId?.getPointer(this)) }
    fun RegisterCallback(Callback: CPointer<*>?): Int = checkHresult(abiITraceRelogger_5(ptr, Callback))
    fun RegisterCallback(Callback: CValuesRef<*>?): Int = memScoped { RegisterCallback(Callback?.getPointer(this)) }
    fun Inject(Event: CPointer<*>?): Int = checkHresult(abiITraceRelogger_6(ptr, Event))
    fun Inject(Event: CValuesRef<*>?): Int = memScoped { Inject(Event?.getPointer(this)) }
    fun CreateEventInstance(TraceStreamId: ULong, Flags: UInt, Event: CPointer<*>?): Int = checkHresult(abiITraceRelogger_7(ptr, TraceStreamId, Flags, Event))
    fun CreateEventInstance(TraceStreamId: ULong, Flags: UInt, Event: CValuesRef<*>?): Int = memScoped { CreateEventInstance(TraceStreamId, Flags, Event?.getPointer(this)) }
    fun ProcessTrace(): Int = checkHresult(abiITraceRelogger_8(ptr))
    fun SetOutputFilename(LogfileName: CPointer<*>?): Int = checkHresult(abiITraceRelogger_9(ptr, LogfileName))
    fun SetOutputFilename(LogfileName: CValuesRef<*>?): Int = memScoped { SetOutputFilename(LogfileName?.getPointer(this)) }
    fun SetCompressionMode(CompressionMode: UByte): Int = checkHresult(abiITraceRelogger_10(ptr, CompressionMode))
    fun Cancel(): Int = checkHresult(abiITraceRelogger_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf754ad43u, 0x3bccu, 0x4286u, 0x80099c5da214e84euL)
    }
}

interface ITraceReloggerImpl {
    fun AddLogfileTraceStream(LogfileName: COpaquePointer?, UserContext: COpaquePointer?, TraceStreamId: COpaquePointer?): Int
    fun AddRealtimeTraceStream(LoggerName: COpaquePointer?, UserContext: COpaquePointer?, TraceStreamId: COpaquePointer?): Int
    fun RegisterCallback(Callback: COpaquePointer?): Int
    fun Inject(Event: COpaquePointer?): Int
    fun CreateEventInstance(TraceStreamId: ULong, Flags: UInt, Event: COpaquePointer?): Int
    fun ProcessTrace(): Int
    fun SetOutputFilename(LogfileName: COpaquePointer?): Int
    fun SetCompressionMode(CompressionMode: UByte): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf754ad43u, 0x3bccu, 0x4286u, 0x80099c5da214e84euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf754ad43u, 0x3bccu, 0x4286u, 0x80099c5da214e84euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).AddLogfileTraceStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).AddRealtimeTraceStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).RegisterCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).Inject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).CreateEventInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).ProcessTrace() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).SetOutputFilename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as ITraceReloggerImpl).SetCompressionMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITraceReloggerImpl).Cancel() } },
            ))
        }
    }
}

typealias MAP_FLAGS = Int

const val EVENTMAP_INFO_FLAG_MANIFEST_VALUEMAP: Int = 1

const val EVENTMAP_INFO_FLAG_MANIFEST_BITMAP: Int = 2

const val EVENTMAP_INFO_FLAG_MANIFEST_PATTERNMAP: Int = 4

const val EVENTMAP_INFO_FLAG_WBEM_VALUEMAP: Int = 8

const val EVENTMAP_INFO_FLAG_WBEM_BITMAP: Int = 16

const val EVENTMAP_INFO_FLAG_WBEM_FLAG: Int = 32

const val EVENTMAP_INFO_FLAG_WBEM_NO_MAP: Int = 64

typealias MAP_VALUETYPE = Int

const val EVENTMAP_ENTRY_VALUETYPE_ULONG: Int = 0

const val EVENTMAP_ENTRY_VALUETYPE_STRING: Int = 1

class MOF_FIELD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DataPtr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DataType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class OFFSETINSTANCEDATAANDLENGTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var OffsetInstanceData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LengthInstanceData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PAYLOAD_FILTER_PREDICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FieldName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var CompareOp: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias PAYLOAD_OPERATOR = Int

const val PAYLOADFIELD_EQ: Int = 0

const val PAYLOADFIELD_NE: Int = 1

const val PAYLOADFIELD_LE: Int = 2

const val PAYLOADFIELD_GT: Int = 3

const val PAYLOADFIELD_LT: Int = 4

const val PAYLOADFIELD_GE: Int = 5

const val PAYLOADFIELD_BETWEEN: Int = 6

const val PAYLOADFIELD_NOTBETWEEN: Int = 7

const val PAYLOADFIELD_MODULO: Int = 8

const val PAYLOADFIELD_CONTAINS: Int = 20

const val PAYLOADFIELD_DOESNTCONTAIN: Int = 21

const val PAYLOADFIELD_IS: Int = 30

const val PAYLOADFIELD_ISNOT: Int = 31

const val PAYLOADFIELD_INVALID: Int = 32

class PROCESSTRACE_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class PROFILE_SOURCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var NextEntryOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Source: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MinInterval: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxInterval: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Description: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

class PROPERTY_DATA_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PropertyName: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ArrayIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias PROPERTY_FLAGS = Int

const val PropertyStruct: Int = 1

const val PropertyParamLength: Int = 2

const val PropertyParamCount: Int = 4

const val PropertyWBEMXmlFragment: Int = 8

const val PropertyParamFixedLength: Int = 16

const val PropertyParamFixedCount: Int = 32

const val PropertyHasTags: Int = 64

const val PropertyHasCustomSchema: Int = 128

class PROVIDER_ENUMERATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var NumberOfProviders: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val TraceProviderInfoArray: CPointer<TRACE_PROVIDER_INFO> get() = arrayMemberAt(8L)
}

class PROVIDER_EVENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var NumberOfEvents: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val EventDescriptorsArray: CPointer<EVENT_DESCRIPTOR> get() = arrayMemberAt(8L)
}

class PROVIDER_FIELD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NameOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DescriptionOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class PROVIDER_FIELD_INFOARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var NumberOfElements: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FieldType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val FieldInfoArray: CPointer<PROVIDER_FIELD_INFO> get() = arrayMemberAt(8L)
}

class PROVIDER_FILTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var Id: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Version: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var MessageOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PropertyCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val EventPropertyInfoArray: CPointer<EVENT_PROPERTY_INFO> get() = arrayMemberAt(16L)
}

typealias REGHANDLE = Long

class RELOGSTREAM_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class TDH_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ParameterValue: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ParameterType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ParameterSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias TDH_CONTEXT_TYPE = Int

const val TDH_CONTEXT_WPP_TMFFILE: Int = 0

const val TDH_CONTEXT_WPP_TMFSEARCHPATH: Int = 1

const val TDH_CONTEXT_WPP_GMT: Int = 2

const val TDH_CONTEXT_POINTERSIZE: Int = 3

const val TDH_CONTEXT_PDB_PATH: Int = 4

const val TDH_CONTEXT_MAXIMUM: Int = 5

typealias TDH_HANDLE = Long

typealias TEMPLATE_FLAGS = Int

const val TEMPLATE_EVENT_DATA: Int = 1

const val TEMPLATE_USER_DATA: Int = 2

const val TEMPLATE_CONTROL_GUID: Int = 4

class TRACE_CONTEXT_REGISTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var RegisterTypes: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TRACE_ENABLE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var IsEnabled: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Level: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var LoggerId: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var EnableProperty: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MatchAnyKeyword: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MatchAllKeyword: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class TRACE_EVENT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var EventNameOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ActivityIDNameOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var EventAttributesOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var RelatedActivityIDNameOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val ProviderGuid: GUID get() = memberAt(0L)
    val EventGuid: GUID get() = memberAt(16L)
    val EventDescriptor: EVENT_DESCRIPTOR get() = memberAt(32L)
    var DecodingSource: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var ProviderNameOffset: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var LevelNameOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ChannelNameOffset: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var KeywordsNameOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var TaskNameOffset: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var OpcodeNameOffset: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var EventMessageOffset: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var ProviderMessageOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var BinaryXMLOffset: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var BinaryXMLSize: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(92L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(96L)
    var PropertyCount: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var TopLevelPropertyCount: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(108L)
    val EventPropertyInfoArray: CPointer<EVENT_PROPERTY_INFO> get() = arrayMemberAt(112L)
}

class TRACE_GUID_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var InstanceCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TRACE_GUID_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val Guid: GUID get() = memberAt(0L)
    var GuidType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var LoggerId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var EnableLevel: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var EnableFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var IsEnable: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
}

class TRACE_GUID_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Guid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var RegHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias TRACE_LBR_CONFIGURATION = Int

const val TRACE_LBR_CONFIGURATION_NONE: Int = 0

const val TRACE_LBR_CONFIGURATION_EXCLUDE_KERNEL: Int = 1

const val TRACE_LBR_CONFIGURATION_EXCLUDE_USER: Int = 2

const val TRACE_LBR_CONFIGURATION_EXCLUDE_JCC: Int = 4

const val TRACE_LBR_CONFIGURATION_EXCLUDE_NEAR_REL_CALL: Int = 8

const val TRACE_LBR_CONFIGURATION_EXCLUDE_NEAR_IND_CALL: Int = 16

const val TRACE_LBR_CONFIGURATION_EXCLUDE_NEAR_RET: Int = 32

const val TRACE_LBR_CONFIGURATION_EXCLUDE_NEAR_IND_JMP: Int = 64

const val TRACE_LBR_CONFIGURATION_EXCLUDE_NEAR_REL_JMP: Int = 128

const val TRACE_LBR_CONFIGURATION_EXCLUDE_FAR_BRANCH: Int = 256

const val TRACE_LBR_CONFIGURATION_CALLSTACK_ENABLE: Int = 512

const val TRACE_LBR_CONFIGURATION_SAMPLED: Int = 1024

class TRACE_LOGFILE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _VersionDetail_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var MajorVersion: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var MinorVersion: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var SubVersion: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var SubMinorVersion: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VersionDetail: _VersionDetail_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var StartBuffers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PointerSize: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var EventsLost: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CpuSpeedInMHz: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val LogInstanceGuid: GUID get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(4L)
    var ProviderVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfProcessors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var TimerResolution: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MaximumFileSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var LogFileMode: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var BuffersWritten: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(40L)
    var LoggerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var LogFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val TimeZone: windows.win32.system.time.TIME_ZONE_INFORMATION get() = memberAt(72L)
    var BootTime: Long
        get() = memberAt<LongVar>(248L).value
        set(value) {
            memberAt<LongVar>(248L).value = value
        }
    var PerfFreq: Long
        get() = memberAt<LongVar>(256L).value
        set(value) {
            memberAt<LongVar>(256L).value = value
        }
    var StartTime: Long
        get() = memberAt<LongVar>(264L).value
        set(value) {
            memberAt<LongVar>(264L).value = value
        }
    var ReservedFlags: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var BuffersLost: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
}

class TRACE_LOGFILE_HEADER32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _VersionDetail_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var MajorVersion: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var MinorVersion: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var SubVersion: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var SubMinorVersion: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VersionDetail: _VersionDetail_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var StartBuffers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PointerSize: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var EventsLost: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CpuSpeedInMHz: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val LogInstanceGuid: GUID get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(4L)
    var ProviderVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfProcessors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var TimerResolution: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MaximumFileSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var LogFileMode: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var BuffersWritten: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(40L)
    var LoggerName: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var LogFileName: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val TimeZone: windows.win32.system.time.TIME_ZONE_INFORMATION get() = memberAt(64L)
    var BootTime: Long
        get() = memberAt<LongVar>(240L).value
        set(value) {
            memberAt<LongVar>(240L).value = value
        }
    var PerfFreq: Long
        get() = memberAt<LongVar>(248L).value
        set(value) {
            memberAt<LongVar>(248L).value = value
        }
    var StartTime: Long
        get() = memberAt<LongVar>(256L).value
        set(value) {
            memberAt<LongVar>(256L).value = value
        }
    var ReservedFlags: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var BuffersLost: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
}

class TRACE_LOGFILE_HEADER64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _VersionDetail_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var MajorVersion: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var MinorVersion: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var SubVersion: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var SubMinorVersion: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VersionDetail: _VersionDetail_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var StartBuffers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PointerSize: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var EventsLost: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CpuSpeedInMHz: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val LogInstanceGuid: GUID get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(4L)
    var ProviderVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumberOfProcessors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var TimerResolution: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MaximumFileSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var LogFileMode: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var BuffersWritten: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(40L)
    var LoggerName: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var LogFileName: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    val TimeZone: windows.win32.system.time.TIME_ZONE_INFORMATION get() = memberAt(72L)
    var BootTime: Long
        get() = memberAt<LongVar>(248L).value
        set(value) {
            memberAt<LongVar>(248L).value = value
        }
    var PerfFreq: Long
        get() = memberAt<LongVar>(256L).value
        set(value) {
            memberAt<LongVar>(256L).value = value
        }
    var StartTime: Long
        get() = memberAt<LongVar>(264L).value
        set(value) {
            memberAt<LongVar>(264L).value = value
        }
    var ReservedFlags: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var BuffersLost: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
}

typealias TRACE_MESSAGE_FLAGS = UInt

const val TRACE_MESSAGE_COMPONENTID: UInt = 0x4u

const val TRACE_MESSAGE_GUID: UInt = 0x2u

const val TRACE_MESSAGE_SEQUENCE: UInt = 0x1u

const val TRACE_MESSAGE_SYSTEMINFO: UInt = 0x20u

const val TRACE_MESSAGE_TIMESTAMP: UInt = 0x8u

class TRACE_PERIODIC_CAPTURE_STATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CaptureStateFrequencyInSeconds: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProviderCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class TRACE_PROFILE_INTERVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Source: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Interval: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TRACE_PROVIDER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val ProviderGuid: GUID get() = memberAt(0L)
    var SchemaSource: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ProviderNameOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class TRACE_PROVIDER_INSTANCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var NextOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var EnableCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Pid: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias TRACE_QUERY_INFO_CLASS = Int

const val TraceGuidQueryList: Int = 0

const val TraceGuidQueryInfo: Int = 1

const val TraceGuidQueryProcess: Int = 2

const val TraceStackTracingInfo: Int = 3

const val TraceSystemTraceEnableFlagsInfo: Int = 4

const val TraceSampledProfileIntervalInfo: Int = 5

const val TraceProfileSourceConfigInfo: Int = 6

const val TraceProfileSourceListInfo: Int = 7

const val TracePmcEventListInfo: Int = 8

const val TracePmcCounterListInfo: Int = 9

const val TraceSetDisallowList: Int = 10

const val TraceVersionInfo: Int = 11

const val TraceGroupQueryList: Int = 12

const val TraceGroupQueryInfo: Int = 13

const val TraceDisallowListQuery: Int = 14

const val TraceInfoReserved15: Int = 15

const val TracePeriodicCaptureStateListInfo: Int = 16

const val TracePeriodicCaptureStateInfo: Int = 17

const val TraceProviderBinaryTracking: Int = 18

const val TraceMaxLoggersQuery: Int = 19

const val TraceLbrConfigurationInfo: Int = 20

const val TraceLbrEventListInfo: Int = 21

const val TraceMaxPmcCounterQuery: Int = 22

const val TraceStreamCount: Int = 23

const val TraceStackCachingInfo: Int = 24

const val TracePmcCounterOwners: Int = 25

const val TraceUnifiedStackCachingInfo: Int = 26

const val TracePmcSessionInformation: Int = 27

const val TraceContextRegisterInfo: Int = 28

const val MaxTraceSetInfoClass: Int = 29

class TRACE_STACK_CACHING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Enabled: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var CacheSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BucketCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class TRACE_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var EtwTraceProcessingVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WMIDPREQUESTCODE = Int

const val WMI_GET_ALL_DATA: Int = 0

const val WMI_GET_SINGLE_INSTANCE: Int = 1

const val WMI_SET_SINGLE_INSTANCE: Int = 2

const val WMI_SET_SINGLE_ITEM: Int = 3

const val WMI_ENABLE_EVENTS: Int = 4

const val WMI_DISABLE_EVENTS: Int = 5

const val WMI_ENABLE_COLLECTION: Int = 6

const val WMI_DISABLE_COLLECTION: Int = 7

const val WMI_REGINFO: Int = 8

const val WMI_EXECUTE_METHOD: Int = 9

const val WMI_CAPTURE_STATE: Int = 10

class WMIREGGUIDW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var InstanceNameList: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var BaseNameOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Pdo: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var InstanceInfo: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Guid: GUID get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var InstanceCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

class WMIREGINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NextWmiRegInfo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RegistryPath: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MofResourceName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var GuidCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val WmiRegGuid: CPointer<WMIREGGUIDW> get() = arrayMemberAt(24L)
}

class WNODE_ALL_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var FixedInstanceSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val OffsetInstanceDataAndLength: CPointer<OFFSETINSTANCEDATAANDLENGTH> get() = arrayMemberAt(0L)
    }

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
    var DataBlockOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var InstanceCount: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var OffsetInstanceNameOffsets: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(60L)
}

class WNODE_EVENT_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
}

class WNODE_EVENT_REFERENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var TargetInstanceIndex: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val TargetInstanceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    }

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
    val TargetGuid: GUID get() = memberAt(48L)
    var TargetDataBlockSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(68L)
}

class WNODE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Version: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var Linkage: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var HistoricalContext: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var CountLost: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var KernelHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var TimeStamp: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProviderId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(8L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(16L)
    val Guid: GUID get() = memberAt(24L)
    var ClientContext: UInt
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

class WNODE_METHOD_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
    var OffsetInstanceName: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var InstanceIndex: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MethodId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var DataBlockOffset: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var SizeDataBlock: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val VariableData: CPointer<UByteVar> get() = arrayMemberAt(68L)
}

class WNODE_SINGLE_INSTANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
    var OffsetInstanceName: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var InstanceIndex: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var DataBlockOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var SizeDataBlock: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val VariableData: CPointer<UByteVar> get() = arrayMemberAt(64L)
}

class WNODE_SINGLE_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
    var OffsetInstanceName: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var InstanceIndex: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ItemId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var DataBlockOffset: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var SizeDataItem: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val VariableData: CPointer<UByteVar> get() = arrayMemberAt(68L)
}

class WNODE_TOO_SMALL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val WnodeHeader: WNODE_HEADER get() = memberAt(0L)
    var SizeNeeded: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias _TDH_IN_TYPE = Int

const val TDH_INTYPE_NULL: Int = 0

const val TDH_INTYPE_UNICODESTRING: Int = 1

const val TDH_INTYPE_ANSISTRING: Int = 2

const val TDH_INTYPE_INT8: Int = 3

const val TDH_INTYPE_UINT8: Int = 4

const val TDH_INTYPE_INT16: Int = 5

const val TDH_INTYPE_UINT16: Int = 6

const val TDH_INTYPE_INT32: Int = 7

const val TDH_INTYPE_UINT32: Int = 8

const val TDH_INTYPE_INT64: Int = 9

const val TDH_INTYPE_UINT64: Int = 10

const val TDH_INTYPE_FLOAT: Int = 11

const val TDH_INTYPE_DOUBLE: Int = 12

const val TDH_INTYPE_BOOLEAN: Int = 13

const val TDH_INTYPE_BINARY: Int = 14

const val TDH_INTYPE_GUID: Int = 15

const val TDH_INTYPE_POINTER: Int = 16

const val TDH_INTYPE_FILETIME: Int = 17

const val TDH_INTYPE_SYSTEMTIME: Int = 18

const val TDH_INTYPE_SID: Int = 19

const val TDH_INTYPE_HEXINT32: Int = 20

const val TDH_INTYPE_HEXINT64: Int = 21

const val TDH_INTYPE_MANIFEST_COUNTEDSTRING: Int = 22

const val TDH_INTYPE_MANIFEST_COUNTEDANSISTRING: Int = 23

const val TDH_INTYPE_RESERVED24: Int = 24

const val TDH_INTYPE_MANIFEST_COUNTEDBINARY: Int = 25

const val TDH_INTYPE_COUNTEDSTRING: Int = 300

const val TDH_INTYPE_COUNTEDANSISTRING: Int = 301

const val TDH_INTYPE_REVERSEDCOUNTEDSTRING: Int = 302

const val TDH_INTYPE_REVERSEDCOUNTEDANSISTRING: Int = 303

const val TDH_INTYPE_NONNULLTERMINATEDSTRING: Int = 304

const val TDH_INTYPE_NONNULLTERMINATEDANSISTRING: Int = 305

const val TDH_INTYPE_UNICODECHAR: Int = 306

const val TDH_INTYPE_ANSICHAR: Int = 307

const val TDH_INTYPE_SIZET: Int = 308

const val TDH_INTYPE_HEXDUMP: Int = 309

const val TDH_INTYPE_WBEMSID: Int = 310

typealias _TDH_OUT_TYPE = Int

const val TDH_OUTTYPE_NULL: Int = 0

const val TDH_OUTTYPE_STRING: Int = 1

const val TDH_OUTTYPE_DATETIME: Int = 2

const val TDH_OUTTYPE_BYTE: Int = 3

const val TDH_OUTTYPE_UNSIGNEDBYTE: Int = 4

const val TDH_OUTTYPE_SHORT: Int = 5

const val TDH_OUTTYPE_UNSIGNEDSHORT: Int = 6

const val TDH_OUTTYPE_INT: Int = 7

const val TDH_OUTTYPE_UNSIGNEDINT: Int = 8

const val TDH_OUTTYPE_LONG: Int = 9

const val TDH_OUTTYPE_UNSIGNEDLONG: Int = 10

const val TDH_OUTTYPE_FLOAT: Int = 11

const val TDH_OUTTYPE_DOUBLE: Int = 12

const val TDH_OUTTYPE_BOOLEAN: Int = 13

const val TDH_OUTTYPE_GUID: Int = 14

const val TDH_OUTTYPE_HEXBINARY: Int = 15

const val TDH_OUTTYPE_HEXINT8: Int = 16

const val TDH_OUTTYPE_HEXINT16: Int = 17

const val TDH_OUTTYPE_HEXINT32: Int = 18

const val TDH_OUTTYPE_HEXINT64: Int = 19

const val TDH_OUTTYPE_PID: Int = 20

const val TDH_OUTTYPE_TID: Int = 21

const val TDH_OUTTYPE_PORT: Int = 22

const val TDH_OUTTYPE_IPV4: Int = 23

const val TDH_OUTTYPE_IPV6: Int = 24

const val TDH_OUTTYPE_SOCKETADDRESS: Int = 25

const val TDH_OUTTYPE_CIMDATETIME: Int = 26

const val TDH_OUTTYPE_ETWTIME: Int = 27

const val TDH_OUTTYPE_XML: Int = 28

const val TDH_OUTTYPE_ERRORCODE: Int = 29

const val TDH_OUTTYPE_WIN32ERROR: Int = 30

const val TDH_OUTTYPE_NTSTATUS: Int = 31

const val TDH_OUTTYPE_HRESULT: Int = 32

const val TDH_OUTTYPE_CULTURE_INSENSITIVE_DATETIME: Int = 33

const val TDH_OUTTYPE_JSON: Int = 34

const val TDH_OUTTYPE_UTF8: Int = 35

const val TDH_OUTTYPE_PKCS7_WITH_TYPE_INFO: Int = 36

const val TDH_OUTTYPE_CODE_POINTER: Int = 37

const val TDH_OUTTYPE_DATETIME_UTC: Int = 38

const val TDH_OUTTYPE_REDUCEDSTRING: Int = 300

const val TDH_OUTTYPE_NOPRINT: Int = 301

