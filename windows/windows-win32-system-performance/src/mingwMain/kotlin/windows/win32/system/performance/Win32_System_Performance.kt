@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.performance

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(135)

const val MAX_COUNTER_PATH: UInt = 0x100u

const val PDH_MAX_COUNTER_NAME: UInt = 0x400u

const val PDH_MAX_INSTANCE_NAME: UInt = 0x400u

const val PDH_MAX_COUNTER_PATH: UInt = 0x800u

const val PDH_MAX_DATASOURCE_PATH: UInt = 0x400u

const val H_WBEM_DATASOURCE: Int = -1

const val PDH_MAX_SCALE: Int = 7

const val PDH_MIN_SCALE: Int = -7

const val PDH_NOEXPANDCOUNTERS: UInt = 0x1u

const val PDH_NOEXPANDINSTANCES: UInt = 0x2u

const val PDH_REFRESHCOUNTERS: UInt = 0x4u

const val PDH_LOG_TYPE_RETIRED_BIN: UInt = 0x3u

const val PDH_LOG_TYPE_TRACE_KERNEL: UInt = 0x4u

const val PDH_LOG_TYPE_TRACE_GENERIC: UInt = 0x5u

const val PERF_PROVIDER_USER_MODE: UInt = 0x0u

const val PERF_PROVIDER_KERNEL_MODE: UInt = 0x1u

const val PERF_PROVIDER_DRIVER: UInt = 0x2u

const val PERF_COUNTERSET_FLAG_MULTIPLE: UInt = 0x2u

const val PERF_COUNTERSET_FLAG_AGGREGATE: UInt = 0x4u

const val PERF_COUNTERSET_FLAG_HISTORY: UInt = 0x8u

const val PERF_COUNTERSET_FLAG_INSTANCE: UInt = 0x10u

const val PERF_COUNTERSET_SINGLE_INSTANCE: UInt = 0x0u

const val PERF_COUNTERSET_MULTI_INSTANCES: UInt = 0x2u

const val PERF_COUNTERSET_SINGLE_AGGREGATE: UInt = 0x4u

const val PERF_ATTRIB_BY_REFERENCE: ULong = 0x1uL

const val PERF_ATTRIB_NO_DISPLAYABLE: ULong = 0x2uL

const val PERF_ATTRIB_NO_GROUP_SEPARATOR: ULong = 0x4uL

const val PERF_ATTRIB_DISPLAY_AS_REAL: ULong = 0x8uL

const val PERF_ATTRIB_DISPLAY_AS_HEX: ULong = 0x10uL

const val PERF_WILDCARD_COUNTER: UInt = 0xffffffffu

const val PERF_WILDCARD_INSTANCE: String = "*"

const val PERF_AGGREGATE_INSTANCE: String = "_Total"

const val PERF_MAX_INSTANCE_NAME: UInt = 0x400u

const val PERF_ADD_COUNTER: UInt = 0x1u

const val PERF_REMOVE_COUNTER: UInt = 0x2u

const val PERF_ENUM_INSTANCES: UInt = 0x3u

const val PERF_COLLECT_START: UInt = 0x5u

const val PERF_COLLECT_END: UInt = 0x6u

const val PERF_FILTER: UInt = 0x9u

const val PERF_DATA_VERSION: UInt = 0x1u

const val PERF_DATA_REVISION: UInt = 0x1u

const val PERF_NO_INSTANCES: Int = -1

const val PERF_METADATA_MULTIPLE_INSTANCES: Int = -2

const val PERF_METADATA_NO_INSTANCES: Int = -3

const val PERF_SIZE_DWORD: UInt = 0x0u

const val PERF_SIZE_LARGE: UInt = 0x100u

const val PERF_SIZE_ZERO: UInt = 0x200u

const val PERF_SIZE_VARIABLE_LEN: UInt = 0x300u

const val PERF_TYPE_NUMBER: UInt = 0x0u

const val PERF_TYPE_COUNTER: UInt = 0x400u

const val PERF_TYPE_TEXT: UInt = 0x800u

const val PERF_TYPE_ZERO: UInt = 0xc00u

const val PERF_NUMBER_HEX: UInt = 0x0u

const val PERF_NUMBER_DECIMAL: UInt = 0x10000u

const val PERF_NUMBER_DEC_1000: UInt = 0x20000u

const val PERF_COUNTER_VALUE: UInt = 0x0u

const val PERF_COUNTER_RATE: UInt = 0x10000u

const val PERF_COUNTER_FRACTION: UInt = 0x20000u

const val PERF_COUNTER_BASE: UInt = 0x30000u

const val PERF_COUNTER_ELAPSED: UInt = 0x40000u

const val PERF_COUNTER_QUEUELEN: UInt = 0x50000u

const val PERF_COUNTER_HISTOGRAM: UInt = 0x60000u

const val PERF_COUNTER_PRECISION: UInt = 0x70000u

const val PERF_TEXT_UNICODE: UInt = 0x0u

const val PERF_TEXT_ASCII: UInt = 0x10000u

const val PERF_TIMER_TICK: UInt = 0x0u

const val PERF_TIMER_100NS: UInt = 0x100000u

const val PERF_OBJECT_TIMER: UInt = 0x200000u

const val PERF_DELTA_COUNTER: UInt = 0x400000u

const val PERF_DELTA_BASE: UInt = 0x800000u

const val PERF_INVERSE_COUNTER: UInt = 0x1000000u

const val PERF_MULTI_COUNTER: UInt = 0x2000000u

const val PERF_DISPLAY_NO_SUFFIX: UInt = 0x0u

const val PERF_DISPLAY_PER_SEC: UInt = 0x10000000u

const val PERF_DISPLAY_PERCENT: UInt = 0x20000000u

const val PERF_DISPLAY_SECONDS: UInt = 0x30000000u

const val PERF_DISPLAY_NOSHOW: UInt = 0x40000000u

const val PERF_COUNTER_HISTOGRAM_TYPE: UInt = 0x80000000u

const val PERF_NO_UNIQUE_ID: Int = -1

const val MAX_PERF_OBJECTS_IN_QUERY_FUNCTION: Int = 64

const val WINPERF_LOG_NONE: UInt = 0x0u

const val WINPERF_LOG_USER: UInt = 0x1u

const val WINPERF_LOG_DEBUG: UInt = 0x2u

const val WINPERF_LOG_VERBOSE: UInt = 0x3u

val DIID_DICounterItem: CValue<GUID> get() = guidOf(0xc08c4ff2u, 0xe2eu, 0x11cfu, 0x942c008029004347uL)

val DIID_DILogFileItem: CValue<GUID> get() = guidOf(0x8d093ffcu, 0xf777u, 0x4917u, 0x82d1833fbc54c58fuL)

val DIID_DISystemMonitor: CValue<GUID> get() = guidOf(0x13d73d81u, 0xc32eu, 0x11cfu, 0x939800aa00a3ddeauL)

val DIID_DISystemMonitorInternal: CValue<GUID> get() = guidOf(0x194eb242u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)

val DIID_DISystemMonitorEvents: CValue<GUID> get() = guidOf(0x84979930u, 0x4ab3u, 0x11cfu, 0x943a008029004347uL)

const val PDH_CSTATUS_VALID_DATA: UInt = 0x0u

const val PDH_CSTATUS_NEW_DATA: UInt = 0x1u

const val PDH_CSTATUS_NO_MACHINE: UInt = 0x800007d0u

const val PDH_CSTATUS_NO_INSTANCE: UInt = 0x800007d1u

const val PDH_MORE_DATA: UInt = 0x800007d2u

const val PDH_CSTATUS_ITEM_NOT_VALIDATED: UInt = 0x800007d3u

const val PDH_RETRY: UInt = 0x800007d4u

const val PDH_NO_DATA: UInt = 0x800007d5u

const val PDH_CALC_NEGATIVE_DENOMINATOR: UInt = 0x800007d6u

const val PDH_CALC_NEGATIVE_TIMEBASE: UInt = 0x800007d7u

const val PDH_CALC_NEGATIVE_VALUE: UInt = 0x800007d8u

const val PDH_DIALOG_CANCELLED: UInt = 0x800007d9u

const val PDH_END_OF_LOG_FILE: UInt = 0x800007dau

const val PDH_ASYNC_QUERY_TIMEOUT: UInt = 0x800007dbu

const val PDH_CANNOT_SET_DEFAULT_REALTIME_DATASOURCE: UInt = 0x800007dcu

const val PDH_UNABLE_MAP_NAME_FILES: UInt = 0x80000bd5u

const val PDH_PLA_VALIDATION_WARNING: UInt = 0x80000bf3u

const val PDH_CSTATUS_NO_OBJECT: UInt = 0xc0000bb8u

const val PDH_CSTATUS_NO_COUNTER: UInt = 0xc0000bb9u

const val PDH_CSTATUS_INVALID_DATA: UInt = 0xc0000bbau

const val PDH_MEMORY_ALLOCATION_FAILURE: UInt = 0xc0000bbbu

const val PDH_INVALID_HANDLE: UInt = 0xc0000bbcu

const val PDH_INVALID_ARGUMENT: UInt = 0xc0000bbdu

const val PDH_FUNCTION_NOT_FOUND: UInt = 0xc0000bbeu

const val PDH_CSTATUS_NO_COUNTERNAME: UInt = 0xc0000bbfu

const val PDH_CSTATUS_BAD_COUNTERNAME: UInt = 0xc0000bc0u

const val PDH_INVALID_BUFFER: UInt = 0xc0000bc1u

const val PDH_INSUFFICIENT_BUFFER: UInt = 0xc0000bc2u

const val PDH_CANNOT_CONNECT_MACHINE: UInt = 0xc0000bc3u

const val PDH_INVALID_PATH: UInt = 0xc0000bc4u

const val PDH_INVALID_INSTANCE: UInt = 0xc0000bc5u

const val PDH_INVALID_DATA: UInt = 0xc0000bc6u

const val PDH_NO_DIALOG_DATA: UInt = 0xc0000bc7u

const val PDH_CANNOT_READ_NAME_STRINGS: UInt = 0xc0000bc8u

const val PDH_LOG_FILE_CREATE_ERROR: UInt = 0xc0000bc9u

const val PDH_LOG_FILE_OPEN_ERROR: UInt = 0xc0000bcau

const val PDH_LOG_TYPE_NOT_FOUND: UInt = 0xc0000bcbu

const val PDH_NO_MORE_DATA: UInt = 0xc0000bccu

const val PDH_ENTRY_NOT_IN_LOG_FILE: UInt = 0xc0000bcdu

const val PDH_DATA_SOURCE_IS_LOG_FILE: UInt = 0xc0000bceu

const val PDH_DATA_SOURCE_IS_REAL_TIME: UInt = 0xc0000bcfu

const val PDH_UNABLE_READ_LOG_HEADER: UInt = 0xc0000bd0u

const val PDH_FILE_NOT_FOUND: UInt = 0xc0000bd1u

const val PDH_FILE_ALREADY_EXISTS: UInt = 0xc0000bd2u

const val PDH_NOT_IMPLEMENTED: UInt = 0xc0000bd3u

const val PDH_STRING_NOT_FOUND: UInt = 0xc0000bd4u

const val PDH_UNKNOWN_LOG_FORMAT: UInt = 0xc0000bd6u

const val PDH_UNKNOWN_LOGSVC_COMMAND: UInt = 0xc0000bd7u

const val PDH_LOGSVC_QUERY_NOT_FOUND: UInt = 0xc0000bd8u

const val PDH_LOGSVC_NOT_OPENED: UInt = 0xc0000bd9u

const val PDH_WBEM_ERROR: UInt = 0xc0000bdau

const val PDH_ACCESS_DENIED: UInt = 0xc0000bdbu

const val PDH_LOG_FILE_TOO_SMALL: UInt = 0xc0000bdcu

const val PDH_INVALID_DATASOURCE: UInt = 0xc0000bddu

const val PDH_INVALID_SQLDB: UInt = 0xc0000bdeu

const val PDH_NO_COUNTERS: UInt = 0xc0000bdfu

const val PDH_SQL_ALLOC_FAILED: UInt = 0xc0000be0u

const val PDH_SQL_ALLOCCON_FAILED: UInt = 0xc0000be1u

const val PDH_SQL_EXEC_DIRECT_FAILED: UInt = 0xc0000be2u

const val PDH_SQL_FETCH_FAILED: UInt = 0xc0000be3u

const val PDH_SQL_ROWCOUNT_FAILED: UInt = 0xc0000be4u

const val PDH_SQL_MORE_RESULTS_FAILED: UInt = 0xc0000be5u

const val PDH_SQL_CONNECT_FAILED: UInt = 0xc0000be6u

const val PDH_SQL_BIND_FAILED: UInt = 0xc0000be7u

const val PDH_CANNOT_CONNECT_WMI_SERVER: UInt = 0xc0000be8u

const val PDH_PLA_COLLECTION_ALREADY_RUNNING: UInt = 0xc0000be9u

const val PDH_PLA_ERROR_SCHEDULE_OVERLAP: UInt = 0xc0000beau

const val PDH_PLA_COLLECTION_NOT_FOUND: UInt = 0xc0000bebu

const val PDH_PLA_ERROR_SCHEDULE_ELAPSED: UInt = 0xc0000becu

const val PDH_PLA_ERROR_NOSTART: UInt = 0xc0000bedu

const val PDH_PLA_ERROR_ALREADY_EXISTS: UInt = 0xc0000beeu

const val PDH_PLA_ERROR_TYPE_MISMATCH: UInt = 0xc0000befu

const val PDH_PLA_ERROR_FILEPATH: UInt = 0xc0000bf0u

const val PDH_PLA_SERVICE_ERROR: UInt = 0xc0000bf1u

const val PDH_PLA_VALIDATION_ERROR: UInt = 0xc0000bf2u

const val PDH_PLA_ERROR_NAME_TOO_LONG: UInt = 0xc0000bf4u

const val PDH_INVALID_SQL_LOG_FORMAT: UInt = 0xc0000bf5u

const val PDH_COUNTER_ALREADY_IN_QUERY: UInt = 0xc0000bf6u

const val PDH_BINARY_LOG_CORRUPT: UInt = 0xc0000bf7u

const val PDH_LOG_SAMPLE_TOO_SMALL: UInt = 0xc0000bf8u

const val PDH_OS_LATER_VERSION: UInt = 0xc0000bf9u

const val PDH_OS_EARLIER_VERSION: UInt = 0xc0000bfau

const val PDH_INCORRECT_APPEND_TIME: UInt = 0xc0000bfbu

const val PDH_UNMATCHED_APPEND_COUNTER: UInt = 0xc0000bfcu

const val PDH_SQL_ALTER_DETAIL_FAILED: UInt = 0xc0000bfdu

const val PDH_QUERY_PERF_DATA_TIMEOUT: UInt = 0xc0000bfeu

const val PLA_CAPABILITY_LOCAL: UInt = 0x10000000u

const val PLA_CAPABILITY_V1_SVC: UInt = 0x1u

const val PLA_CAPABILITY_V1_SESSION: UInt = 0x2u

const val PLA_CAPABILITY_V1_SYSTEM: UInt = 0x4u

const val PLA_CAPABILITY_LEGACY_SESSION: UInt = 0x8u

const val PLA_CAPABILITY_LEGACY_SVC: UInt = 0x10u

const val PLA_CAPABILITY_AUTOLOGGER: UInt = 0x20u

const val PLAL_ALERT_CMD_LINE_SINGLE: UInt = 0x100u

const val PLAL_ALERT_CMD_LINE_A_NAME: UInt = 0x200u

const val PLAL_ALERT_CMD_LINE_C_NAME: UInt = 0x400u

const val PLAL_ALERT_CMD_LINE_D_TIME: UInt = 0x800u

const val PLAL_ALERT_CMD_LINE_L_VAL: UInt = 0x1000u

const val PLAL_ALERT_CMD_LINE_M_VAL: UInt = 0x2000u

const val PLAL_ALERT_CMD_LINE_U_TEXT: UInt = 0x4000u

const val PLAL_ALERT_CMD_LINE_MASK: UInt = 0x7f00u

val S_PDH: CValue<GUID> get() = guidOf(0x4d66358u, 0xc4a1u, 0x419bu, 0x802323b73902de2cuL)

val LIBID_SystemMonitor: CValue<GUID> get() = guidOf(0x1b773e42u, 0x2509u, 0x11cfu, 0x942f008029004347uL)

fun QueryPerformanceCounter(lpPerformanceCount: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "QueryPerformanceCounter").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPerformanceCount))

fun QueryPerformanceCounter(lpPerformanceCount: CValuesRef<*>?): Int = memScoped { QueryPerformanceCounter(lpPerformanceCount?.getPointer(this)) }

fun QueryPerformanceFrequency(lpFrequency: CPointer<*>?): Int = proc(procs, 1, "KERNEL32.dll", "QueryPerformanceFrequency").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFrequency))

fun QueryPerformanceFrequency(lpFrequency: CValuesRef<*>?): Int = memScoped { QueryPerformanceFrequency(lpFrequency?.getPointer(this)) }

fun InstallPerfDllW(szComputerName: CPointer<*>?, lpIniFile: CPointer<*>?, dwFlags: ULong): UInt = proc(procs, 2, "loadperf.dll", "InstallPerfDllW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szComputerName), address(lpIniFile), dwFlags.toLong()).toUInt()

fun InstallPerfDllW(szComputerName: CValuesRef<*>?, lpIniFile: CValuesRef<*>?, dwFlags: ULong): UInt = memScoped { InstallPerfDllW(szComputerName?.getPointer(this), lpIniFile?.getPointer(this), dwFlags) }

fun InstallPerfDllA(szComputerName: CPointer<*>?, lpIniFile: CPointer<*>?, dwFlags: ULong): UInt = proc(procs, 3, "loadperf.dll", "InstallPerfDllA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szComputerName), address(lpIniFile), dwFlags.toLong()).toUInt()

fun InstallPerfDllA(szComputerName: CValuesRef<*>?, lpIniFile: CValuesRef<*>?, dwFlags: ULong): UInt = memScoped { InstallPerfDllA(szComputerName?.getPointer(this), lpIniFile?.getPointer(this), dwFlags) }

fun LoadPerfCounterTextStringsA(lpCommandLine: CPointer<*>?, bQuietModeArg: Int): UInt = proc(procs, 4, "loadperf.dll", "LoadPerfCounterTextStringsA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCommandLine), bQuietModeArg).toUInt()

fun LoadPerfCounterTextStringsA(lpCommandLine: CValuesRef<*>?, bQuietModeArg: Int): UInt = memScoped { LoadPerfCounterTextStringsA(lpCommandLine?.getPointer(this), bQuietModeArg) }

fun LoadPerfCounterTextStringsW(lpCommandLine: CPointer<*>?, bQuietModeArg: Int): UInt = proc(procs, 5, "loadperf.dll", "LoadPerfCounterTextStringsW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCommandLine), bQuietModeArg).toUInt()

fun LoadPerfCounterTextStringsW(lpCommandLine: CValuesRef<*>?, bQuietModeArg: Int): UInt = memScoped { LoadPerfCounterTextStringsW(lpCommandLine?.getPointer(this), bQuietModeArg) }

fun UnloadPerfCounterTextStringsW(lpCommandLine: CPointer<*>?, bQuietModeArg: Int): UInt = proc(procs, 6, "loadperf.dll", "UnloadPerfCounterTextStringsW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCommandLine), bQuietModeArg).toUInt()

fun UnloadPerfCounterTextStringsW(lpCommandLine: CValuesRef<*>?, bQuietModeArg: Int): UInt = memScoped { UnloadPerfCounterTextStringsW(lpCommandLine?.getPointer(this), bQuietModeArg) }

fun UnloadPerfCounterTextStringsA(lpCommandLine: CPointer<*>?, bQuietModeArg: Int): UInt = proc(procs, 7, "loadperf.dll", "UnloadPerfCounterTextStringsA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCommandLine), bQuietModeArg).toUInt()

fun UnloadPerfCounterTextStringsA(lpCommandLine: CValuesRef<*>?, bQuietModeArg: Int): UInt = memScoped { UnloadPerfCounterTextStringsA(lpCommandLine?.getPointer(this), bQuietModeArg) }

fun UpdatePerfNameFilesA(szNewCtrFilePath: CPointer<*>?, szNewHlpFilePath: CPointer<*>?, szLanguageID: CPointer<*>?, dwModes: ULong): UInt = proc(procs, 8, "loadperf.dll", "UpdatePerfNameFilesA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szNewCtrFilePath), address(szNewHlpFilePath), address(szLanguageID), dwModes.toLong()).toUInt()

fun UpdatePerfNameFilesA(szNewCtrFilePath: CValuesRef<*>?, szNewHlpFilePath: CValuesRef<*>?, szLanguageID: CValuesRef<*>?, dwModes: ULong): UInt = memScoped { UpdatePerfNameFilesA(szNewCtrFilePath?.getPointer(this), szNewHlpFilePath?.getPointer(this), szLanguageID?.getPointer(this), dwModes) }

fun UpdatePerfNameFilesW(szNewCtrFilePath: CPointer<*>?, szNewHlpFilePath: CPointer<*>?, szLanguageID: CPointer<*>?, dwModes: ULong): UInt = proc(procs, 9, "loadperf.dll", "UpdatePerfNameFilesW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szNewCtrFilePath), address(szNewHlpFilePath), address(szLanguageID), dwModes.toLong()).toUInt()

fun UpdatePerfNameFilesW(szNewCtrFilePath: CValuesRef<*>?, szNewHlpFilePath: CValuesRef<*>?, szLanguageID: CValuesRef<*>?, dwModes: ULong): UInt = memScoped { UpdatePerfNameFilesW(szNewCtrFilePath?.getPointer(this), szNewHlpFilePath?.getPointer(this), szLanguageID?.getPointer(this), dwModes) }

fun SetServiceAsTrustedA(szReserved: CPointer<*>?, szServiceName: CPointer<*>?): UInt = proc(procs, 10, "loadperf.dll", "SetServiceAsTrustedA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szReserved), address(szServiceName)).toUInt()

fun SetServiceAsTrustedA(szReserved: CValuesRef<*>?, szServiceName: CValuesRef<*>?): UInt = memScoped { SetServiceAsTrustedA(szReserved?.getPointer(this), szServiceName?.getPointer(this)) }

fun SetServiceAsTrustedW(szReserved: CPointer<*>?, szServiceName: CPointer<*>?): UInt = proc(procs, 11, "loadperf.dll", "SetServiceAsTrustedW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szReserved), address(szServiceName)).toUInt()

fun SetServiceAsTrustedW(szReserved: CValuesRef<*>?, szServiceName: CValuesRef<*>?): UInt = memScoped { SetServiceAsTrustedW(szReserved?.getPointer(this), szServiceName?.getPointer(this)) }

fun BackupPerfRegistryToFileW(szFileName: CPointer<*>?, szCommentString: CPointer<*>?): UInt = proc(procs, 12, "loadperf.dll", "BackupPerfRegistryToFileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szFileName), address(szCommentString)).toUInt()

fun BackupPerfRegistryToFileW(szFileName: CValuesRef<*>?, szCommentString: CValuesRef<*>?): UInt = memScoped { BackupPerfRegistryToFileW(szFileName?.getPointer(this), szCommentString?.getPointer(this)) }

fun RestorePerfRegistryFromFileW(szFileName: CPointer<*>?, szLangId: CPointer<*>?): UInt = proc(procs, 13, "loadperf.dll", "RestorePerfRegistryFromFileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szFileName), address(szLangId)).toUInt()

fun RestorePerfRegistryFromFileW(szFileName: CValuesRef<*>?, szLangId: CValuesRef<*>?): UInt = memScoped { RestorePerfRegistryFromFileW(szFileName?.getPointer(this), szLangId?.getPointer(this)) }

fun PerfStartProvider(ProviderGuid: CPointer<*>?, ControlCallback: CPointer<*>?, phProvider: CPointer<*>?): UInt = proc(procs, 14, "ADVAPI32.dll", "PerfStartProvider").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ProviderGuid), address(ControlCallback), address(phProvider)).toUInt()

fun PerfStartProvider(ProviderGuid: CValuesRef<*>?, ControlCallback: CValuesRef<*>?, phProvider: CValuesRef<*>?): UInt = memScoped { PerfStartProvider(ProviderGuid?.getPointer(this), ControlCallback?.getPointer(this), phProvider?.getPointer(this)) }

fun PerfStartProviderEx(ProviderGuid: CPointer<*>?, ProviderContext: CPointer<*>?, Provider: CPointer<*>?): UInt = proc(procs, 15, "ADVAPI32.dll", "PerfStartProviderEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ProviderGuid), address(ProviderContext), address(Provider)).toUInt()

fun PerfStartProviderEx(ProviderGuid: CValuesRef<*>?, ProviderContext: CValuesRef<*>?, Provider: CValuesRef<*>?): UInt = memScoped { PerfStartProviderEx(ProviderGuid?.getPointer(this), ProviderContext?.getPointer(this), Provider?.getPointer(this)) }

fun PerfStopProvider(ProviderHandle: CPointer<*>?): UInt = proc(procs, 16, "ADVAPI32.dll", "PerfStopProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(ProviderHandle)).toUInt()

fun PerfStopProvider(ProviderHandle: CValuesRef<*>?): UInt = memScoped { PerfStopProvider(ProviderHandle?.getPointer(this)) }

fun PerfSetCounterSetInfo(ProviderHandle: CPointer<*>?, Template: CPointer<*>?, TemplateSize: UInt): UInt = proc(procs, 17, "ADVAPI32.dll", "PerfSetCounterSetInfo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ProviderHandle), address(Template), TemplateSize.toInt()).toUInt()

fun PerfSetCounterSetInfo(ProviderHandle: CValuesRef<*>?, Template: CValuesRef<*>?, TemplateSize: UInt): UInt = memScoped { PerfSetCounterSetInfo(ProviderHandle?.getPointer(this), Template?.getPointer(this), TemplateSize) }

fun PerfCreateInstance(ProviderHandle: CPointer<*>?, CounterSetGuid: CPointer<*>?, Name: CPointer<*>?, Id: UInt): COpaquePointer? = proc(procs, 18, "ADVAPI32.dll", "PerfCreateInstance").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(ProviderHandle), address(CounterSetGuid), address(Name), Id.toInt()).toCPointer<COpaque>()

fun PerfCreateInstance(ProviderHandle: CValuesRef<*>?, CounterSetGuid: CValuesRef<*>?, Name: CValuesRef<*>?, Id: UInt): COpaquePointer? = memScoped { PerfCreateInstance(ProviderHandle?.getPointer(this), CounterSetGuid?.getPointer(this), Name?.getPointer(this), Id) }

fun PerfDeleteInstance(Provider: CPointer<*>?, InstanceBlock: CPointer<*>?): UInt = proc(procs, 19, "ADVAPI32.dll", "PerfDeleteInstance").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Provider), address(InstanceBlock)).toUInt()

fun PerfDeleteInstance(Provider: CValuesRef<*>?, InstanceBlock: CValuesRef<*>?): UInt = memScoped { PerfDeleteInstance(Provider?.getPointer(this), InstanceBlock?.getPointer(this)) }

fun PerfQueryInstance(ProviderHandle: CPointer<*>?, CounterSetGuid: CPointer<*>?, Name: CPointer<*>?, Id: UInt): COpaquePointer? = proc(procs, 20, "ADVAPI32.dll", "PerfQueryInstance").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(ProviderHandle), address(CounterSetGuid), address(Name), Id.toInt()).toCPointer<COpaque>()

fun PerfQueryInstance(ProviderHandle: CValuesRef<*>?, CounterSetGuid: CValuesRef<*>?, Name: CValuesRef<*>?, Id: UInt): COpaquePointer? = memScoped { PerfQueryInstance(ProviderHandle?.getPointer(this), CounterSetGuid?.getPointer(this), Name?.getPointer(this), Id) }

fun PerfSetCounterRefValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Address: CPointer<*>?): UInt = proc(procs, 21, "ADVAPI32.dll", "PerfSetCounterRefValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), address(Address)).toUInt()

fun PerfSetCounterRefValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Address: CValuesRef<*>?): UInt = memScoped { PerfSetCounterRefValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Address?.getPointer(this)) }

fun PerfSetULongCounterValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Value: UInt): UInt = proc(procs, 22, "ADVAPI32.dll", "PerfSetULongCounterValue").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), Value.toInt()).toUInt()

fun PerfSetULongCounterValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Value: UInt): UInt = memScoped { PerfSetULongCounterValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Value) }

fun PerfSetULongLongCounterValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Value: ULong): UInt = proc(procs, 23, "ADVAPI32.dll", "PerfSetULongLongCounterValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), Value.toLong()).toUInt()

fun PerfSetULongLongCounterValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Value: ULong): UInt = memScoped { PerfSetULongLongCounterValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Value) }

fun PerfIncrementULongCounterValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Value: UInt): UInt = proc(procs, 24, "ADVAPI32.dll", "PerfIncrementULongCounterValue").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), Value.toInt()).toUInt()

fun PerfIncrementULongCounterValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Value: UInt): UInt = memScoped { PerfIncrementULongCounterValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Value) }

fun PerfIncrementULongLongCounterValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Value: ULong): UInt = proc(procs, 25, "ADVAPI32.dll", "PerfIncrementULongLongCounterValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), Value.toLong()).toUInt()

fun PerfIncrementULongLongCounterValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Value: ULong): UInt = memScoped { PerfIncrementULongLongCounterValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Value) }

fun PerfDecrementULongCounterValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Value: UInt): UInt = proc(procs, 26, "ADVAPI32.dll", "PerfDecrementULongCounterValue").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), Value.toInt()).toUInt()

fun PerfDecrementULongCounterValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Value: UInt): UInt = memScoped { PerfDecrementULongCounterValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Value) }

fun PerfDecrementULongLongCounterValue(Provider: CPointer<*>?, Instance: CPointer<*>?, CounterId: UInt, Value: ULong): UInt = proc(procs, 27, "ADVAPI32.dll", "PerfDecrementULongLongCounterValue").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Provider), address(Instance), CounterId.toInt(), Value.toLong()).toUInt()

fun PerfDecrementULongLongCounterValue(Provider: CValuesRef<*>?, Instance: CValuesRef<*>?, CounterId: UInt, Value: ULong): UInt = memScoped { PerfDecrementULongLongCounterValue(Provider?.getPointer(this), Instance?.getPointer(this), CounterId, Value) }

fun PerfEnumerateCounterSet(szMachine: CPointer<*>?, pCounterSetIds: CPointer<*>?, cCounterSetIds: UInt, pcCounterSetIdsActual: CPointer<*>?): UInt = proc(procs, 28, "ADVAPI32.dll", "PerfEnumerateCounterSet").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(szMachine), address(pCounterSetIds), cCounterSetIds.toInt(), address(pcCounterSetIdsActual)).toUInt()

fun PerfEnumerateCounterSet(szMachine: CValuesRef<*>?, pCounterSetIds: CValuesRef<*>?, cCounterSetIds: UInt, pcCounterSetIdsActual: CValuesRef<*>?): UInt = memScoped { PerfEnumerateCounterSet(szMachine?.getPointer(this), pCounterSetIds?.getPointer(this), cCounterSetIds, pcCounterSetIdsActual?.getPointer(this)) }

fun PerfEnumerateCounterSetInstances(szMachine: CPointer<*>?, pCounterSetId: CPointer<*>?, pInstances: CPointer<*>?, cbInstances: UInt, pcbInstancesActual: CPointer<*>?): UInt = proc(procs, 29, "ADVAPI32.dll", "PerfEnumerateCounterSetInstances").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(szMachine), address(pCounterSetId), address(pInstances), cbInstances.toInt(), address(pcbInstancesActual)).toUInt()

fun PerfEnumerateCounterSetInstances(szMachine: CValuesRef<*>?, pCounterSetId: CValuesRef<*>?, pInstances: CValuesRef<*>?, cbInstances: UInt, pcbInstancesActual: CValuesRef<*>?): UInt = memScoped { PerfEnumerateCounterSetInstances(szMachine?.getPointer(this), pCounterSetId?.getPointer(this), pInstances?.getPointer(this), cbInstances, pcbInstancesActual?.getPointer(this)) }

fun PerfQueryCounterSetRegistrationInfo(szMachine: CPointer<*>?, pCounterSetId: CPointer<*>?, requestCode: Int, requestLangId: UInt, pbRegInfo: CPointer<*>?, cbRegInfo: UInt, pcbRegInfoActual: CPointer<*>?): UInt = proc(procs, 30, "ADVAPI32.dll", "PerfQueryCounterSetRegistrationInfo").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(szMachine), address(pCounterSetId), requestCode, requestLangId.toInt(), address(pbRegInfo), cbRegInfo.toInt(), address(pcbRegInfoActual)).toUInt()

fun PerfQueryCounterSetRegistrationInfo(szMachine: CValuesRef<*>?, pCounterSetId: CValuesRef<*>?, requestCode: Int, requestLangId: UInt, pbRegInfo: CValuesRef<*>?, cbRegInfo: UInt, pcbRegInfoActual: CValuesRef<*>?): UInt = memScoped { PerfQueryCounterSetRegistrationInfo(szMachine?.getPointer(this), pCounterSetId?.getPointer(this), requestCode, requestLangId, pbRegInfo?.getPointer(this), cbRegInfo, pcbRegInfoActual?.getPointer(this)) }

fun PerfOpenQueryHandle(szMachine: CPointer<*>?, phQuery: CPointer<*>?): UInt = proc(procs, 31, "ADVAPI32.dll", "PerfOpenQueryHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szMachine), address(phQuery)).toUInt()

fun PerfOpenQueryHandle(szMachine: CValuesRef<*>?, phQuery: CValuesRef<*>?): UInt = memScoped { PerfOpenQueryHandle(szMachine?.getPointer(this), phQuery?.getPointer(this)) }

fun PerfCloseQueryHandle(hQuery: CPointer<*>?): UInt = proc(procs, 32, "ADVAPI32.dll", "PerfCloseQueryHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hQuery)).toUInt()

fun PerfCloseQueryHandle(hQuery: CValuesRef<*>?): UInt = memScoped { PerfCloseQueryHandle(hQuery?.getPointer(this)) }

fun PerfQueryCounterInfo(hQuery: CPointer<*>?, pCounters: CPointer<*>?, cbCounters: UInt, pcbCountersActual: CPointer<*>?): UInt = proc(procs, 33, "ADVAPI32.dll", "PerfQueryCounterInfo").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hQuery), address(pCounters), cbCounters.toInt(), address(pcbCountersActual)).toUInt()

fun PerfQueryCounterInfo(hQuery: CValuesRef<*>?, pCounters: CValuesRef<*>?, cbCounters: UInt, pcbCountersActual: CValuesRef<*>?): UInt = memScoped { PerfQueryCounterInfo(hQuery?.getPointer(this), pCounters?.getPointer(this), cbCounters, pcbCountersActual?.getPointer(this)) }

fun PerfQueryCounterData(hQuery: CPointer<*>?, pCounterBlock: CPointer<*>?, cbCounterBlock: UInt, pcbCounterBlockActual: CPointer<*>?): UInt = proc(procs, 34, "ADVAPI32.dll", "PerfQueryCounterData").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hQuery), address(pCounterBlock), cbCounterBlock.toInt(), address(pcbCounterBlockActual)).toUInt()

fun PerfQueryCounterData(hQuery: CValuesRef<*>?, pCounterBlock: CValuesRef<*>?, cbCounterBlock: UInt, pcbCounterBlockActual: CValuesRef<*>?): UInt = memScoped { PerfQueryCounterData(hQuery?.getPointer(this), pCounterBlock?.getPointer(this), cbCounterBlock, pcbCounterBlockActual?.getPointer(this)) }

fun PerfAddCounters(hQuery: CPointer<*>?, pCounters: CPointer<*>?, cbCounters: UInt): UInt = proc(procs, 35, "ADVAPI32.dll", "PerfAddCounters").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hQuery), address(pCounters), cbCounters.toInt()).toUInt()

fun PerfAddCounters(hQuery: CValuesRef<*>?, pCounters: CValuesRef<*>?, cbCounters: UInt): UInt = memScoped { PerfAddCounters(hQuery?.getPointer(this), pCounters?.getPointer(this), cbCounters) }

fun PerfDeleteCounters(hQuery: CPointer<*>?, pCounters: CPointer<*>?, cbCounters: UInt): UInt = proc(procs, 36, "ADVAPI32.dll", "PerfDeleteCounters").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hQuery), address(pCounters), cbCounters.toInt()).toUInt()

fun PerfDeleteCounters(hQuery: CValuesRef<*>?, pCounters: CValuesRef<*>?, cbCounters: UInt): UInt = memScoped { PerfDeleteCounters(hQuery?.getPointer(this), pCounters?.getPointer(this), cbCounters) }

fun PdhGetDllVersion(lpdwVersion: CPointer<*>?): UInt = proc(procs, 37, "pdh.dll", "PdhGetDllVersion").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpdwVersion)).toUInt()

fun PdhGetDllVersion(lpdwVersion: CValuesRef<*>?): UInt = memScoped { PdhGetDllVersion(lpdwVersion?.getPointer(this)) }

fun PdhOpenQueryW(szDataSource: CPointer<*>?, dwUserData: ULong, phQuery: CPointer<*>?): UInt = proc(procs, 38, "pdh.dll", "PdhOpenQueryW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDataSource), dwUserData.toLong(), address(phQuery)).toUInt()

fun PdhOpenQueryW(szDataSource: CValuesRef<*>?, dwUserData: ULong, phQuery: CValuesRef<*>?): UInt = memScoped { PdhOpenQueryW(szDataSource?.getPointer(this), dwUserData, phQuery?.getPointer(this)) }

fun PdhOpenQueryA(szDataSource: CPointer<*>?, dwUserData: ULong, phQuery: CPointer<*>?): UInt = proc(procs, 39, "pdh.dll", "PdhOpenQueryA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDataSource), dwUserData.toLong(), address(phQuery)).toUInt()

fun PdhOpenQueryA(szDataSource: CValuesRef<*>?, dwUserData: ULong, phQuery: CValuesRef<*>?): UInt = memScoped { PdhOpenQueryA(szDataSource?.getPointer(this), dwUserData, phQuery?.getPointer(this)) }

fun PdhAddCounterW(hQuery: CPointer<*>?, szFullCounterPath: CPointer<*>?, dwUserData: ULong, phCounter: CPointer<*>?): UInt = proc(procs, 40, "pdh.dll", "PdhAddCounterW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hQuery), address(szFullCounterPath), dwUserData.toLong(), address(phCounter)).toUInt()

fun PdhAddCounterW(hQuery: CValuesRef<*>?, szFullCounterPath: CValuesRef<*>?, dwUserData: ULong, phCounter: CValuesRef<*>?): UInt = memScoped { PdhAddCounterW(hQuery?.getPointer(this), szFullCounterPath?.getPointer(this), dwUserData, phCounter?.getPointer(this)) }

fun PdhAddCounterA(hQuery: CPointer<*>?, szFullCounterPath: CPointer<*>?, dwUserData: ULong, phCounter: CPointer<*>?): UInt = proc(procs, 41, "pdh.dll", "PdhAddCounterA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hQuery), address(szFullCounterPath), dwUserData.toLong(), address(phCounter)).toUInt()

fun PdhAddCounterA(hQuery: CValuesRef<*>?, szFullCounterPath: CValuesRef<*>?, dwUserData: ULong, phCounter: CValuesRef<*>?): UInt = memScoped { PdhAddCounterA(hQuery?.getPointer(this), szFullCounterPath?.getPointer(this), dwUserData, phCounter?.getPointer(this)) }

fun PdhAddEnglishCounterW(hQuery: CPointer<*>?, szFullCounterPath: CPointer<*>?, dwUserData: ULong, phCounter: CPointer<*>?): UInt = proc(procs, 42, "pdh.dll", "PdhAddEnglishCounterW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hQuery), address(szFullCounterPath), dwUserData.toLong(), address(phCounter)).toUInt()

fun PdhAddEnglishCounterW(hQuery: CValuesRef<*>?, szFullCounterPath: CValuesRef<*>?, dwUserData: ULong, phCounter: CValuesRef<*>?): UInt = memScoped { PdhAddEnglishCounterW(hQuery?.getPointer(this), szFullCounterPath?.getPointer(this), dwUserData, phCounter?.getPointer(this)) }

fun PdhAddEnglishCounterA(hQuery: CPointer<*>?, szFullCounterPath: CPointer<*>?, dwUserData: ULong, phCounter: CPointer<*>?): UInt = proc(procs, 43, "pdh.dll", "PdhAddEnglishCounterA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hQuery), address(szFullCounterPath), dwUserData.toLong(), address(phCounter)).toUInt()

fun PdhAddEnglishCounterA(hQuery: CValuesRef<*>?, szFullCounterPath: CValuesRef<*>?, dwUserData: ULong, phCounter: CValuesRef<*>?): UInt = memScoped { PdhAddEnglishCounterA(hQuery?.getPointer(this), szFullCounterPath?.getPointer(this), dwUserData, phCounter?.getPointer(this)) }

fun PdhCollectQueryDataWithTime(hQuery: CPointer<*>?, pllTimeStamp: CPointer<*>?): UInt = proc(procs, 44, "pdh.dll", "PdhCollectQueryDataWithTime").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hQuery), address(pllTimeStamp)).toUInt()

fun PdhCollectQueryDataWithTime(hQuery: CValuesRef<*>?, pllTimeStamp: CValuesRef<*>?): UInt = memScoped { PdhCollectQueryDataWithTime(hQuery?.getPointer(this), pllTimeStamp?.getPointer(this)) }

fun PdhValidatePathExW(hDataSource: CPointer<*>?, szFullPathBuffer: CPointer<*>?): UInt = proc(procs, 45, "pdh.dll", "PdhValidatePathExW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDataSource), address(szFullPathBuffer)).toUInt()

fun PdhValidatePathExW(hDataSource: CValuesRef<*>?, szFullPathBuffer: CValuesRef<*>?): UInt = memScoped { PdhValidatePathExW(hDataSource?.getPointer(this), szFullPathBuffer?.getPointer(this)) }

fun PdhValidatePathExA(hDataSource: CPointer<*>?, szFullPathBuffer: CPointer<*>?): UInt = proc(procs, 46, "pdh.dll", "PdhValidatePathExA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDataSource), address(szFullPathBuffer)).toUInt()

fun PdhValidatePathExA(hDataSource: CValuesRef<*>?, szFullPathBuffer: CValuesRef<*>?): UInt = memScoped { PdhValidatePathExA(hDataSource?.getPointer(this), szFullPathBuffer?.getPointer(this)) }

fun PdhRemoveCounter(hCounter: CPointer<*>?): UInt = proc(procs, 47, "pdh.dll", "PdhRemoveCounter").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCounter)).toUInt()

fun PdhRemoveCounter(hCounter: CValuesRef<*>?): UInt = memScoped { PdhRemoveCounter(hCounter?.getPointer(this)) }

fun PdhCollectQueryData(hQuery: CPointer<*>?): UInt = proc(procs, 48, "pdh.dll", "PdhCollectQueryData").toCPointer<CFunction<(Long) -> Int>>()!!(address(hQuery)).toUInt()

fun PdhCollectQueryData(hQuery: CValuesRef<*>?): UInt = memScoped { PdhCollectQueryData(hQuery?.getPointer(this)) }

fun PdhCloseQuery(hQuery: CPointer<*>?): UInt = proc(procs, 49, "pdh.dll", "PdhCloseQuery").toCPointer<CFunction<(Long) -> Int>>()!!(address(hQuery)).toUInt()

fun PdhCloseQuery(hQuery: CValuesRef<*>?): UInt = memScoped { PdhCloseQuery(hQuery?.getPointer(this)) }

fun PdhGetFormattedCounterValue(hCounter: CPointer<*>?, dwFormat: UInt, lpdwType: CPointer<*>?, pValue: CPointer<*>?): UInt = proc(procs, 50, "pdh.dll", "PdhGetFormattedCounterValue").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hCounter), dwFormat.toInt(), address(lpdwType), address(pValue)).toUInt()

fun PdhGetFormattedCounterValue(hCounter: CValuesRef<*>?, dwFormat: UInt, lpdwType: CValuesRef<*>?, pValue: CValuesRef<*>?): UInt = memScoped { PdhGetFormattedCounterValue(hCounter?.getPointer(this), dwFormat, lpdwType?.getPointer(this), pValue?.getPointer(this)) }

fun PdhGetFormattedCounterArrayA(hCounter: CPointer<*>?, dwFormat: UInt, lpdwBufferSize: CPointer<*>?, lpdwItemCount: CPointer<*>?, ItemBuffer: CPointer<*>?): UInt = proc(procs, 51, "pdh.dll", "PdhGetFormattedCounterArrayA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hCounter), dwFormat.toInt(), address(lpdwBufferSize), address(lpdwItemCount), address(ItemBuffer)).toUInt()

fun PdhGetFormattedCounterArrayA(hCounter: CValuesRef<*>?, dwFormat: UInt, lpdwBufferSize: CValuesRef<*>?, lpdwItemCount: CValuesRef<*>?, ItemBuffer: CValuesRef<*>?): UInt = memScoped { PdhGetFormattedCounterArrayA(hCounter?.getPointer(this), dwFormat, lpdwBufferSize?.getPointer(this), lpdwItemCount?.getPointer(this), ItemBuffer?.getPointer(this)) }

fun PdhGetFormattedCounterArrayW(hCounter: CPointer<*>?, dwFormat: UInt, lpdwBufferSize: CPointer<*>?, lpdwItemCount: CPointer<*>?, ItemBuffer: CPointer<*>?): UInt = proc(procs, 52, "pdh.dll", "PdhGetFormattedCounterArrayW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hCounter), dwFormat.toInt(), address(lpdwBufferSize), address(lpdwItemCount), address(ItemBuffer)).toUInt()

fun PdhGetFormattedCounterArrayW(hCounter: CValuesRef<*>?, dwFormat: UInt, lpdwBufferSize: CValuesRef<*>?, lpdwItemCount: CValuesRef<*>?, ItemBuffer: CValuesRef<*>?): UInt = memScoped { PdhGetFormattedCounterArrayW(hCounter?.getPointer(this), dwFormat, lpdwBufferSize?.getPointer(this), lpdwItemCount?.getPointer(this), ItemBuffer?.getPointer(this)) }

fun PdhGetRawCounterValue(hCounter: CPointer<*>?, lpdwType: CPointer<*>?, pValue: CPointer<*>?): UInt = proc(procs, 53, "pdh.dll", "PdhGetRawCounterValue").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hCounter), address(lpdwType), address(pValue)).toUInt()

fun PdhGetRawCounterValue(hCounter: CValuesRef<*>?, lpdwType: CValuesRef<*>?, pValue: CValuesRef<*>?): UInt = memScoped { PdhGetRawCounterValue(hCounter?.getPointer(this), lpdwType?.getPointer(this), pValue?.getPointer(this)) }

fun PdhGetRawCounterArrayA(hCounter: CPointer<*>?, lpdwBufferSize: CPointer<*>?, lpdwItemCount: CPointer<*>?, ItemBuffer: CPointer<*>?): UInt = proc(procs, 54, "pdh.dll", "PdhGetRawCounterArrayA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hCounter), address(lpdwBufferSize), address(lpdwItemCount), address(ItemBuffer)).toUInt()

fun PdhGetRawCounterArrayA(hCounter: CValuesRef<*>?, lpdwBufferSize: CValuesRef<*>?, lpdwItemCount: CValuesRef<*>?, ItemBuffer: CValuesRef<*>?): UInt = memScoped { PdhGetRawCounterArrayA(hCounter?.getPointer(this), lpdwBufferSize?.getPointer(this), lpdwItemCount?.getPointer(this), ItemBuffer?.getPointer(this)) }

fun PdhGetRawCounterArrayW(hCounter: CPointer<*>?, lpdwBufferSize: CPointer<*>?, lpdwItemCount: CPointer<*>?, ItemBuffer: CPointer<*>?): UInt = proc(procs, 55, "pdh.dll", "PdhGetRawCounterArrayW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hCounter), address(lpdwBufferSize), address(lpdwItemCount), address(ItemBuffer)).toUInt()

fun PdhGetRawCounterArrayW(hCounter: CValuesRef<*>?, lpdwBufferSize: CValuesRef<*>?, lpdwItemCount: CValuesRef<*>?, ItemBuffer: CValuesRef<*>?): UInt = memScoped { PdhGetRawCounterArrayW(hCounter?.getPointer(this), lpdwBufferSize?.getPointer(this), lpdwItemCount?.getPointer(this), ItemBuffer?.getPointer(this)) }

fun PdhCalculateCounterFromRawValue(hCounter: CPointer<*>?, dwFormat: UInt, rawValue1: CPointer<*>?, rawValue2: CPointer<*>?, fmtValue: CPointer<*>?): UInt = proc(procs, 56, "pdh.dll", "PdhCalculateCounterFromRawValue").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hCounter), dwFormat.toInt(), address(rawValue1), address(rawValue2), address(fmtValue)).toUInt()

fun PdhCalculateCounterFromRawValue(hCounter: CValuesRef<*>?, dwFormat: UInt, rawValue1: CValuesRef<*>?, rawValue2: CValuesRef<*>?, fmtValue: CValuesRef<*>?): UInt = memScoped { PdhCalculateCounterFromRawValue(hCounter?.getPointer(this), dwFormat, rawValue1?.getPointer(this), rawValue2?.getPointer(this), fmtValue?.getPointer(this)) }

fun PdhComputeCounterStatistics(hCounter: CPointer<*>?, dwFormat: UInt, dwFirstEntry: UInt, dwNumEntries: UInt, lpRawValueArray: CPointer<*>?, data: CPointer<*>?): UInt = proc(procs, 57, "pdh.dll", "PdhComputeCounterStatistics").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(hCounter), dwFormat.toInt(), dwFirstEntry.toInt(), dwNumEntries.toInt(), address(lpRawValueArray), address(data)).toUInt()

fun PdhComputeCounterStatistics(hCounter: CValuesRef<*>?, dwFormat: UInt, dwFirstEntry: UInt, dwNumEntries: UInt, lpRawValueArray: CValuesRef<*>?, data: CValuesRef<*>?): UInt = memScoped { PdhComputeCounterStatistics(hCounter?.getPointer(this), dwFormat, dwFirstEntry, dwNumEntries, lpRawValueArray?.getPointer(this), data?.getPointer(this)) }

fun PdhGetCounterInfoW(hCounter: CPointer<*>?, bRetrieveExplainText: UByte, pdwBufferSize: CPointer<*>?, lpBuffer: CPointer<*>?): UInt = proc(procs, 58, "pdh.dll", "PdhGetCounterInfoW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hCounter), bRetrieveExplainText.toInt(), address(pdwBufferSize), address(lpBuffer)).toUInt()

fun PdhGetCounterInfoW(hCounter: CValuesRef<*>?, bRetrieveExplainText: UByte, pdwBufferSize: CValuesRef<*>?, lpBuffer: CValuesRef<*>?): UInt = memScoped { PdhGetCounterInfoW(hCounter?.getPointer(this), bRetrieveExplainText, pdwBufferSize?.getPointer(this), lpBuffer?.getPointer(this)) }

fun PdhGetCounterInfoA(hCounter: CPointer<*>?, bRetrieveExplainText: UByte, pdwBufferSize: CPointer<*>?, lpBuffer: CPointer<*>?): UInt = proc(procs, 59, "pdh.dll", "PdhGetCounterInfoA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hCounter), bRetrieveExplainText.toInt(), address(pdwBufferSize), address(lpBuffer)).toUInt()

fun PdhGetCounterInfoA(hCounter: CValuesRef<*>?, bRetrieveExplainText: UByte, pdwBufferSize: CValuesRef<*>?, lpBuffer: CValuesRef<*>?): UInt = memScoped { PdhGetCounterInfoA(hCounter?.getPointer(this), bRetrieveExplainText, pdwBufferSize?.getPointer(this), lpBuffer?.getPointer(this)) }

fun PdhSetCounterScaleFactor(hCounter: CPointer<*>?, lFactor: Int): UInt = proc(procs, 60, "pdh.dll", "PdhSetCounterScaleFactor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hCounter), lFactor).toUInt()

fun PdhSetCounterScaleFactor(hCounter: CValuesRef<*>?, lFactor: Int): UInt = memScoped { PdhSetCounterScaleFactor(hCounter?.getPointer(this), lFactor) }

fun PdhConnectMachineW(szMachineName: CPointer<*>?): UInt = proc(procs, 61, "pdh.dll", "PdhConnectMachineW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szMachineName)).toUInt()

fun PdhConnectMachineW(szMachineName: CValuesRef<*>?): UInt = memScoped { PdhConnectMachineW(szMachineName?.getPointer(this)) }

fun PdhConnectMachineA(szMachineName: CPointer<*>?): UInt = proc(procs, 62, "pdh.dll", "PdhConnectMachineA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szMachineName)).toUInt()

fun PdhConnectMachineA(szMachineName: CValuesRef<*>?): UInt = memScoped { PdhConnectMachineA(szMachineName?.getPointer(this)) }

fun PdhEnumMachinesW(szDataSource: CPointer<*>?, mszMachineList: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 63, "pdh.dll", "PdhEnumMachinesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDataSource), address(mszMachineList), address(pcchBufferSize)).toUInt()

fun PdhEnumMachinesW(szDataSource: CValuesRef<*>?, mszMachineList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhEnumMachinesW(szDataSource?.getPointer(this), mszMachineList?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhEnumMachinesA(szDataSource: CPointer<*>?, mszMachineList: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 64, "pdh.dll", "PdhEnumMachinesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDataSource), address(mszMachineList), address(pcchBufferSize)).toUInt()

fun PdhEnumMachinesA(szDataSource: CValuesRef<*>?, mszMachineList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhEnumMachinesA(szDataSource?.getPointer(this), mszMachineList?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhEnumObjectsW(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, mszObjectList: CPointer<*>?, pcchBufferSize: CPointer<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = proc(procs, 65, "pdh.dll", "PdhEnumObjectsW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(szDataSource), address(szMachineName), address(mszObjectList), address(pcchBufferSize), dwDetailLevel.toInt(), bRefresh).toUInt()

fun PdhEnumObjectsW(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, mszObjectList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = memScoped { PdhEnumObjectsW(szDataSource?.getPointer(this), szMachineName?.getPointer(this), mszObjectList?.getPointer(this), pcchBufferSize?.getPointer(this), dwDetailLevel, bRefresh) }

fun PdhEnumObjectsA(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, mszObjectList: CPointer<*>?, pcchBufferSize: CPointer<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = proc(procs, 66, "pdh.dll", "PdhEnumObjectsA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(szDataSource), address(szMachineName), address(mszObjectList), address(pcchBufferSize), dwDetailLevel.toInt(), bRefresh).toUInt()

fun PdhEnumObjectsA(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, mszObjectList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = memScoped { PdhEnumObjectsA(szDataSource?.getPointer(this), szMachineName?.getPointer(this), mszObjectList?.getPointer(this), pcchBufferSize?.getPointer(this), dwDetailLevel, bRefresh) }

fun PdhEnumObjectItemsW(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, mszCounterList: CPointer<*>?, pcchCounterListLength: CPointer<*>?, mszInstanceList: CPointer<*>?, pcchInstanceListLength: CPointer<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = proc(procs, 67, "pdh.dll", "PdhEnumObjectItemsW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(szDataSource), address(szMachineName), address(szObjectName), address(mszCounterList), address(pcchCounterListLength), address(mszInstanceList), address(pcchInstanceListLength), dwDetailLevel.toInt(), dwFlags.toInt()).toUInt()

fun PdhEnumObjectItemsW(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, mszCounterList: CValuesRef<*>?, pcchCounterListLength: CValuesRef<*>?, mszInstanceList: CValuesRef<*>?, pcchInstanceListLength: CValuesRef<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = memScoped { PdhEnumObjectItemsW(szDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), mszCounterList?.getPointer(this), pcchCounterListLength?.getPointer(this), mszInstanceList?.getPointer(this), pcchInstanceListLength?.getPointer(this), dwDetailLevel, dwFlags) }

fun PdhEnumObjectItemsA(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, mszCounterList: CPointer<*>?, pcchCounterListLength: CPointer<*>?, mszInstanceList: CPointer<*>?, pcchInstanceListLength: CPointer<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = proc(procs, 68, "pdh.dll", "PdhEnumObjectItemsA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(szDataSource), address(szMachineName), address(szObjectName), address(mszCounterList), address(pcchCounterListLength), address(mszInstanceList), address(pcchInstanceListLength), dwDetailLevel.toInt(), dwFlags.toInt()).toUInt()

fun PdhEnumObjectItemsA(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, mszCounterList: CValuesRef<*>?, pcchCounterListLength: CValuesRef<*>?, mszInstanceList: CValuesRef<*>?, pcchInstanceListLength: CValuesRef<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = memScoped { PdhEnumObjectItemsA(szDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), mszCounterList?.getPointer(this), pcchCounterListLength?.getPointer(this), mszInstanceList?.getPointer(this), pcchInstanceListLength?.getPointer(this), dwDetailLevel, dwFlags) }

fun PdhMakeCounterPathW(pCounterPathElements: CPointer<*>?, szFullPathBuffer: CPointer<*>?, pcchBufferSize: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 69, "pdh.dll", "PdhMakeCounterPathW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pCounterPathElements), address(szFullPathBuffer), address(pcchBufferSize), dwFlags.toInt()).toUInt()

fun PdhMakeCounterPathW(pCounterPathElements: CValuesRef<*>?, szFullPathBuffer: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhMakeCounterPathW(pCounterPathElements?.getPointer(this), szFullPathBuffer?.getPointer(this), pcchBufferSize?.getPointer(this), dwFlags) }

fun PdhMakeCounterPathA(pCounterPathElements: CPointer<*>?, szFullPathBuffer: CPointer<*>?, pcchBufferSize: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 70, "pdh.dll", "PdhMakeCounterPathA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pCounterPathElements), address(szFullPathBuffer), address(pcchBufferSize), dwFlags.toInt()).toUInt()

fun PdhMakeCounterPathA(pCounterPathElements: CValuesRef<*>?, szFullPathBuffer: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhMakeCounterPathA(pCounterPathElements?.getPointer(this), szFullPathBuffer?.getPointer(this), pcchBufferSize?.getPointer(this), dwFlags) }

fun PdhParseCounterPathW(szFullPathBuffer: CPointer<*>?, pCounterPathElements: CPointer<*>?, pdwBufferSize: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 71, "pdh.dll", "PdhParseCounterPathW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(szFullPathBuffer), address(pCounterPathElements), address(pdwBufferSize), dwFlags.toInt()).toUInt()

fun PdhParseCounterPathW(szFullPathBuffer: CValuesRef<*>?, pCounterPathElements: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhParseCounterPathW(szFullPathBuffer?.getPointer(this), pCounterPathElements?.getPointer(this), pdwBufferSize?.getPointer(this), dwFlags) }

fun PdhParseCounterPathA(szFullPathBuffer: CPointer<*>?, pCounterPathElements: CPointer<*>?, pdwBufferSize: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 72, "pdh.dll", "PdhParseCounterPathA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(szFullPathBuffer), address(pCounterPathElements), address(pdwBufferSize), dwFlags.toInt()).toUInt()

fun PdhParseCounterPathA(szFullPathBuffer: CValuesRef<*>?, pCounterPathElements: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhParseCounterPathA(szFullPathBuffer?.getPointer(this), pCounterPathElements?.getPointer(this), pdwBufferSize?.getPointer(this), dwFlags) }

fun PdhParseInstanceNameW(szInstanceString: CPointer<*>?, szInstanceName: CPointer<*>?, pcchInstanceNameLength: CPointer<*>?, szParentName: CPointer<*>?, pcchParentNameLength: CPointer<*>?, lpIndex: CPointer<*>?): UInt = proc(procs, 73, "pdh.dll", "PdhParseInstanceNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szInstanceString), address(szInstanceName), address(pcchInstanceNameLength), address(szParentName), address(pcchParentNameLength), address(lpIndex)).toUInt()

fun PdhParseInstanceNameW(szInstanceString: CValuesRef<*>?, szInstanceName: CValuesRef<*>?, pcchInstanceNameLength: CValuesRef<*>?, szParentName: CValuesRef<*>?, pcchParentNameLength: CValuesRef<*>?, lpIndex: CValuesRef<*>?): UInt = memScoped { PdhParseInstanceNameW(szInstanceString?.getPointer(this), szInstanceName?.getPointer(this), pcchInstanceNameLength?.getPointer(this), szParentName?.getPointer(this), pcchParentNameLength?.getPointer(this), lpIndex?.getPointer(this)) }

fun PdhParseInstanceNameA(szInstanceString: CPointer<*>?, szInstanceName: CPointer<*>?, pcchInstanceNameLength: CPointer<*>?, szParentName: CPointer<*>?, pcchParentNameLength: CPointer<*>?, lpIndex: CPointer<*>?): UInt = proc(procs, 74, "pdh.dll", "PdhParseInstanceNameA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szInstanceString), address(szInstanceName), address(pcchInstanceNameLength), address(szParentName), address(pcchParentNameLength), address(lpIndex)).toUInt()

fun PdhParseInstanceNameA(szInstanceString: CValuesRef<*>?, szInstanceName: CValuesRef<*>?, pcchInstanceNameLength: CValuesRef<*>?, szParentName: CValuesRef<*>?, pcchParentNameLength: CValuesRef<*>?, lpIndex: CValuesRef<*>?): UInt = memScoped { PdhParseInstanceNameA(szInstanceString?.getPointer(this), szInstanceName?.getPointer(this), pcchInstanceNameLength?.getPointer(this), szParentName?.getPointer(this), pcchParentNameLength?.getPointer(this), lpIndex?.getPointer(this)) }

fun PdhValidatePathW(szFullPathBuffer: CPointer<*>?): UInt = proc(procs, 75, "pdh.dll", "PdhValidatePathW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szFullPathBuffer)).toUInt()

fun PdhValidatePathW(szFullPathBuffer: CValuesRef<*>?): UInt = memScoped { PdhValidatePathW(szFullPathBuffer?.getPointer(this)) }

fun PdhValidatePathA(szFullPathBuffer: CPointer<*>?): UInt = proc(procs, 76, "pdh.dll", "PdhValidatePathA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szFullPathBuffer)).toUInt()

fun PdhValidatePathA(szFullPathBuffer: CValuesRef<*>?): UInt = memScoped { PdhValidatePathA(szFullPathBuffer?.getPointer(this)) }

fun PdhGetDefaultPerfObjectW(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szDefaultObjectName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 77, "pdh.dll", "PdhGetDefaultPerfObjectW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szDataSource), address(szMachineName), address(szDefaultObjectName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfObjectW(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szDefaultObjectName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfObjectW(szDataSource?.getPointer(this), szMachineName?.getPointer(this), szDefaultObjectName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfObjectA(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szDefaultObjectName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 78, "pdh.dll", "PdhGetDefaultPerfObjectA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szDataSource), address(szMachineName), address(szDefaultObjectName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfObjectA(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szDefaultObjectName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfObjectA(szDataSource?.getPointer(this), szMachineName?.getPointer(this), szDefaultObjectName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfCounterW(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, szDefaultCounterName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 79, "pdh.dll", "PdhGetDefaultPerfCounterW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(szDataSource), address(szMachineName), address(szObjectName), address(szDefaultCounterName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfCounterW(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, szDefaultCounterName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfCounterW(szDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), szDefaultCounterName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfCounterA(szDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, szDefaultCounterName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 80, "pdh.dll", "PdhGetDefaultPerfCounterA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(szDataSource), address(szMachineName), address(szObjectName), address(szDefaultCounterName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfCounterA(szDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, szDefaultCounterName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfCounterA(szDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), szDefaultCounterName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhBrowseCountersW(pBrowseDlgData: CPointer<*>?): UInt = proc(procs, 81, "pdh.dll", "PdhBrowseCountersW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBrowseDlgData)).toUInt()

fun PdhBrowseCountersW(pBrowseDlgData: CValuesRef<*>?): UInt = memScoped { PdhBrowseCountersW(pBrowseDlgData?.getPointer(this)) }

fun PdhBrowseCountersA(pBrowseDlgData: CPointer<*>?): UInt = proc(procs, 82, "pdh.dll", "PdhBrowseCountersA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBrowseDlgData)).toUInt()

fun PdhBrowseCountersA(pBrowseDlgData: CValuesRef<*>?): UInt = memScoped { PdhBrowseCountersA(pBrowseDlgData?.getPointer(this)) }

fun PdhExpandCounterPathW(szWildCardPath: CPointer<*>?, mszExpandedPathList: CPointer<*>?, pcchPathListLength: CPointer<*>?): UInt = proc(procs, 83, "pdh.dll", "PdhExpandCounterPathW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szWildCardPath), address(mszExpandedPathList), address(pcchPathListLength)).toUInt()

fun PdhExpandCounterPathW(szWildCardPath: CValuesRef<*>?, mszExpandedPathList: CValuesRef<*>?, pcchPathListLength: CValuesRef<*>?): UInt = memScoped { PdhExpandCounterPathW(szWildCardPath?.getPointer(this), mszExpandedPathList?.getPointer(this), pcchPathListLength?.getPointer(this)) }

fun PdhExpandCounterPathA(szWildCardPath: CPointer<*>?, mszExpandedPathList: CPointer<*>?, pcchPathListLength: CPointer<*>?): UInt = proc(procs, 84, "pdh.dll", "PdhExpandCounterPathA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szWildCardPath), address(mszExpandedPathList), address(pcchPathListLength)).toUInt()

fun PdhExpandCounterPathA(szWildCardPath: CValuesRef<*>?, mszExpandedPathList: CValuesRef<*>?, pcchPathListLength: CValuesRef<*>?): UInt = memScoped { PdhExpandCounterPathA(szWildCardPath?.getPointer(this), mszExpandedPathList?.getPointer(this), pcchPathListLength?.getPointer(this)) }

fun PdhLookupPerfNameByIndexW(szMachineName: CPointer<*>?, dwNameIndex: UInt, szNameBuffer: CPointer<*>?, pcchNameBufferSize: CPointer<*>?): UInt = proc(procs, 85, "pdh.dll", "PdhLookupPerfNameByIndexW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szMachineName), dwNameIndex.toInt(), address(szNameBuffer), address(pcchNameBufferSize)).toUInt()

fun PdhLookupPerfNameByIndexW(szMachineName: CValuesRef<*>?, dwNameIndex: UInt, szNameBuffer: CValuesRef<*>?, pcchNameBufferSize: CValuesRef<*>?): UInt = memScoped { PdhLookupPerfNameByIndexW(szMachineName?.getPointer(this), dwNameIndex, szNameBuffer?.getPointer(this), pcchNameBufferSize?.getPointer(this)) }

fun PdhLookupPerfNameByIndexA(szMachineName: CPointer<*>?, dwNameIndex: UInt, szNameBuffer: CPointer<*>?, pcchNameBufferSize: CPointer<*>?): UInt = proc(procs, 86, "pdh.dll", "PdhLookupPerfNameByIndexA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(szMachineName), dwNameIndex.toInt(), address(szNameBuffer), address(pcchNameBufferSize)).toUInt()

fun PdhLookupPerfNameByIndexA(szMachineName: CValuesRef<*>?, dwNameIndex: UInt, szNameBuffer: CValuesRef<*>?, pcchNameBufferSize: CValuesRef<*>?): UInt = memScoped { PdhLookupPerfNameByIndexA(szMachineName?.getPointer(this), dwNameIndex, szNameBuffer?.getPointer(this), pcchNameBufferSize?.getPointer(this)) }

fun PdhLookupPerfIndexByNameW(szMachineName: CPointer<*>?, szNameBuffer: CPointer<*>?, pdwIndex: CPointer<*>?): UInt = proc(procs, 87, "pdh.dll", "PdhLookupPerfIndexByNameW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szMachineName), address(szNameBuffer), address(pdwIndex)).toUInt()

fun PdhLookupPerfIndexByNameW(szMachineName: CValuesRef<*>?, szNameBuffer: CValuesRef<*>?, pdwIndex: CValuesRef<*>?): UInt = memScoped { PdhLookupPerfIndexByNameW(szMachineName?.getPointer(this), szNameBuffer?.getPointer(this), pdwIndex?.getPointer(this)) }

fun PdhLookupPerfIndexByNameA(szMachineName: CPointer<*>?, szNameBuffer: CPointer<*>?, pdwIndex: CPointer<*>?): UInt = proc(procs, 88, "pdh.dll", "PdhLookupPerfIndexByNameA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szMachineName), address(szNameBuffer), address(pdwIndex)).toUInt()

fun PdhLookupPerfIndexByNameA(szMachineName: CValuesRef<*>?, szNameBuffer: CValuesRef<*>?, pdwIndex: CValuesRef<*>?): UInt = memScoped { PdhLookupPerfIndexByNameA(szMachineName?.getPointer(this), szNameBuffer?.getPointer(this), pdwIndex?.getPointer(this)) }

fun PdhExpandWildCardPathA(szDataSource: CPointer<*>?, szWildCardPath: CPointer<*>?, mszExpandedPathList: CPointer<*>?, pcchPathListLength: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 89, "pdh.dll", "PdhExpandWildCardPathA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(szDataSource), address(szWildCardPath), address(mszExpandedPathList), address(pcchPathListLength), dwFlags.toInt()).toUInt()

fun PdhExpandWildCardPathA(szDataSource: CValuesRef<*>?, szWildCardPath: CValuesRef<*>?, mszExpandedPathList: CValuesRef<*>?, pcchPathListLength: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhExpandWildCardPathA(szDataSource?.getPointer(this), szWildCardPath?.getPointer(this), mszExpandedPathList?.getPointer(this), pcchPathListLength?.getPointer(this), dwFlags) }

fun PdhExpandWildCardPathW(szDataSource: CPointer<*>?, szWildCardPath: CPointer<*>?, mszExpandedPathList: CPointer<*>?, pcchPathListLength: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 90, "pdh.dll", "PdhExpandWildCardPathW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(szDataSource), address(szWildCardPath), address(mszExpandedPathList), address(pcchPathListLength), dwFlags.toInt()).toUInt()

fun PdhExpandWildCardPathW(szDataSource: CValuesRef<*>?, szWildCardPath: CValuesRef<*>?, mszExpandedPathList: CValuesRef<*>?, pcchPathListLength: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhExpandWildCardPathW(szDataSource?.getPointer(this), szWildCardPath?.getPointer(this), mszExpandedPathList?.getPointer(this), pcchPathListLength?.getPointer(this), dwFlags) }

fun PdhOpenLogW(szLogFileName: CPointer<*>?, dwAccessFlags: UInt, lpdwLogType: CPointer<*>?, hQuery: CPointer<*>?, dwMaxSize: UInt, szUserCaption: CPointer<*>?, phLog: CPointer<*>?): UInt = proc(procs, 91, "pdh.dll", "PdhOpenLogW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(szLogFileName), dwAccessFlags.toInt(), address(lpdwLogType), address(hQuery), dwMaxSize.toInt(), address(szUserCaption), address(phLog)).toUInt()

fun PdhOpenLogW(szLogFileName: CValuesRef<*>?, dwAccessFlags: UInt, lpdwLogType: CValuesRef<*>?, hQuery: CValuesRef<*>?, dwMaxSize: UInt, szUserCaption: CValuesRef<*>?, phLog: CValuesRef<*>?): UInt = memScoped { PdhOpenLogW(szLogFileName?.getPointer(this), dwAccessFlags, lpdwLogType?.getPointer(this), hQuery?.getPointer(this), dwMaxSize, szUserCaption?.getPointer(this), phLog?.getPointer(this)) }

fun PdhOpenLogA(szLogFileName: CPointer<*>?, dwAccessFlags: UInt, lpdwLogType: CPointer<*>?, hQuery: CPointer<*>?, dwMaxSize: UInt, szUserCaption: CPointer<*>?, phLog: CPointer<*>?): UInt = proc(procs, 92, "pdh.dll", "PdhOpenLogA").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(szLogFileName), dwAccessFlags.toInt(), address(lpdwLogType), address(hQuery), dwMaxSize.toInt(), address(szUserCaption), address(phLog)).toUInt()

fun PdhOpenLogA(szLogFileName: CValuesRef<*>?, dwAccessFlags: UInt, lpdwLogType: CValuesRef<*>?, hQuery: CValuesRef<*>?, dwMaxSize: UInt, szUserCaption: CValuesRef<*>?, phLog: CValuesRef<*>?): UInt = memScoped { PdhOpenLogA(szLogFileName?.getPointer(this), dwAccessFlags, lpdwLogType?.getPointer(this), hQuery?.getPointer(this), dwMaxSize, szUserCaption?.getPointer(this), phLog?.getPointer(this)) }

fun PdhUpdateLogW(hLog: CPointer<*>?, szUserString: CPointer<*>?): UInt = proc(procs, 93, "pdh.dll", "PdhUpdateLogW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hLog), address(szUserString)).toUInt()

fun PdhUpdateLogW(hLog: CValuesRef<*>?, szUserString: CValuesRef<*>?): UInt = memScoped { PdhUpdateLogW(hLog?.getPointer(this), szUserString?.getPointer(this)) }

fun PdhUpdateLogA(hLog: CPointer<*>?, szUserString: CPointer<*>?): UInt = proc(procs, 94, "pdh.dll", "PdhUpdateLogA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hLog), address(szUserString)).toUInt()

fun PdhUpdateLogA(hLog: CValuesRef<*>?, szUserString: CValuesRef<*>?): UInt = memScoped { PdhUpdateLogA(hLog?.getPointer(this), szUserString?.getPointer(this)) }

fun PdhUpdateLogFileCatalog(hLog: CPointer<*>?): UInt = proc(procs, 95, "pdh.dll", "PdhUpdateLogFileCatalog").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLog)).toUInt()

fun PdhUpdateLogFileCatalog(hLog: CValuesRef<*>?): UInt = memScoped { PdhUpdateLogFileCatalog(hLog?.getPointer(this)) }

fun PdhGetLogFileSize(hLog: CPointer<*>?, llSize: CPointer<*>?): UInt = proc(procs, 96, "pdh.dll", "PdhGetLogFileSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hLog), address(llSize)).toUInt()

fun PdhGetLogFileSize(hLog: CValuesRef<*>?, llSize: CValuesRef<*>?): UInt = memScoped { PdhGetLogFileSize(hLog?.getPointer(this), llSize?.getPointer(this)) }

fun PdhCloseLog(hLog: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 97, "pdh.dll", "PdhCloseLog").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hLog), dwFlags.toInt()).toUInt()

fun PdhCloseLog(hLog: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhCloseLog(hLog?.getPointer(this), dwFlags) }

fun PdhSelectDataSourceW(hWndOwner: CPointer<*>?, dwFlags: UInt, szDataSource: CPointer<*>?, pcchBufferLength: CPointer<*>?): UInt = proc(procs, 98, "pdh.dll", "PdhSelectDataSourceW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWndOwner), dwFlags.toInt(), address(szDataSource), address(pcchBufferLength)).toUInt()

fun PdhSelectDataSourceW(hWndOwner: CValuesRef<*>?, dwFlags: UInt, szDataSource: CValuesRef<*>?, pcchBufferLength: CValuesRef<*>?): UInt = memScoped { PdhSelectDataSourceW(hWndOwner?.getPointer(this), dwFlags, szDataSource?.getPointer(this), pcchBufferLength?.getPointer(this)) }

fun PdhSelectDataSourceA(hWndOwner: CPointer<*>?, dwFlags: UInt, szDataSource: CPointer<*>?, pcchBufferLength: CPointer<*>?): UInt = proc(procs, 99, "pdh.dll", "PdhSelectDataSourceA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWndOwner), dwFlags.toInt(), address(szDataSource), address(pcchBufferLength)).toUInt()

fun PdhSelectDataSourceA(hWndOwner: CValuesRef<*>?, dwFlags: UInt, szDataSource: CValuesRef<*>?, pcchBufferLength: CValuesRef<*>?): UInt = memScoped { PdhSelectDataSourceA(hWndOwner?.getPointer(this), dwFlags, szDataSource?.getPointer(this), pcchBufferLength?.getPointer(this)) }

fun PdhIsRealTimeQuery(hQuery: CPointer<*>?): Int = proc(procs, 100, "pdh.dll", "PdhIsRealTimeQuery").toCPointer<CFunction<(Long) -> Int>>()!!(address(hQuery))

fun PdhIsRealTimeQuery(hQuery: CValuesRef<*>?): Int = memScoped { PdhIsRealTimeQuery(hQuery?.getPointer(this)) }

fun PdhSetQueryTimeRange(hQuery: CPointer<*>?, pInfo: CPointer<*>?): UInt = proc(procs, 101, "pdh.dll", "PdhSetQueryTimeRange").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hQuery), address(pInfo)).toUInt()

fun PdhSetQueryTimeRange(hQuery: CValuesRef<*>?, pInfo: CValuesRef<*>?): UInt = memScoped { PdhSetQueryTimeRange(hQuery?.getPointer(this), pInfo?.getPointer(this)) }

fun PdhGetDataSourceTimeRangeW(szDataSource: CPointer<*>?, pdwNumEntries: CPointer<*>?, pInfo: CPointer<*>?, pdwBufferSize: CPointer<*>?): UInt = proc(procs, 102, "pdh.dll", "PdhGetDataSourceTimeRangeW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szDataSource), address(pdwNumEntries), address(pInfo), address(pdwBufferSize)).toUInt()

fun PdhGetDataSourceTimeRangeW(szDataSource: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?, pInfo: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDataSourceTimeRangeW(szDataSource?.getPointer(this), pdwNumEntries?.getPointer(this), pInfo?.getPointer(this), pdwBufferSize?.getPointer(this)) }

fun PdhGetDataSourceTimeRangeA(szDataSource: CPointer<*>?, pdwNumEntries: CPointer<*>?, pInfo: CPointer<*>?, pdwBufferSize: CPointer<*>?): UInt = proc(procs, 103, "pdh.dll", "PdhGetDataSourceTimeRangeA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szDataSource), address(pdwNumEntries), address(pInfo), address(pdwBufferSize)).toUInt()

fun PdhGetDataSourceTimeRangeA(szDataSource: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?, pInfo: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDataSourceTimeRangeA(szDataSource?.getPointer(this), pdwNumEntries?.getPointer(this), pInfo?.getPointer(this), pdwBufferSize?.getPointer(this)) }

fun PdhCollectQueryDataEx(hQuery: CPointer<*>?, dwIntervalTime: UInt, hNewDataEvent: CPointer<*>?): UInt = proc(procs, 104, "pdh.dll", "PdhCollectQueryDataEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hQuery), dwIntervalTime.toInt(), address(hNewDataEvent)).toUInt()

fun PdhCollectQueryDataEx(hQuery: CValuesRef<*>?, dwIntervalTime: UInt, hNewDataEvent: CValuesRef<*>?): UInt = memScoped { PdhCollectQueryDataEx(hQuery?.getPointer(this), dwIntervalTime, hNewDataEvent?.getPointer(this)) }

fun PdhFormatFromRawValue(dwCounterType: UInt, dwFormat: UInt, pTimeBase: CPointer<*>?, pRawValue1: CPointer<*>?, pRawValue2: CPointer<*>?, pFmtValue: CPointer<*>?): UInt = proc(procs, 105, "pdh.dll", "PdhFormatFromRawValue").toCPointer<CFunction<(Int, Int, Long, Long, Long, Long) -> Int>>()!!(dwCounterType.toInt(), dwFormat.toInt(), address(pTimeBase), address(pRawValue1), address(pRawValue2), address(pFmtValue)).toUInt()

fun PdhFormatFromRawValue(dwCounterType: UInt, dwFormat: UInt, pTimeBase: CValuesRef<*>?, pRawValue1: CValuesRef<*>?, pRawValue2: CValuesRef<*>?, pFmtValue: CValuesRef<*>?): UInt = memScoped { PdhFormatFromRawValue(dwCounterType, dwFormat, pTimeBase?.getPointer(this), pRawValue1?.getPointer(this), pRawValue2?.getPointer(this), pFmtValue?.getPointer(this)) }

fun PdhGetCounterTimeBase(hCounter: CPointer<*>?, pTimeBase: CPointer<*>?): UInt = proc(procs, 106, "pdh.dll", "PdhGetCounterTimeBase").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hCounter), address(pTimeBase)).toUInt()

fun PdhGetCounterTimeBase(hCounter: CValuesRef<*>?, pTimeBase: CValuesRef<*>?): UInt = memScoped { PdhGetCounterTimeBase(hCounter?.getPointer(this), pTimeBase?.getPointer(this)) }

fun PdhReadRawLogRecord(hLog: CPointer<*>?, ftRecord: CValue<platform.windows.FILETIME>, pRawLogRecord: CPointer<*>?, pdwBufferLength: CPointer<*>?): UInt = memScoped { proc(procs, 107, "pdh.dll", "PdhReadRawLogRecord").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hLog), byValue(ftRecord.getPointer(this), sizeOf<platform.windows.FILETIME>()), address(pRawLogRecord), address(pdwBufferLength)).toUInt() }

fun PdhReadRawLogRecord(hLog: CValuesRef<*>?, ftRecord: CValue<platform.windows.FILETIME>, pRawLogRecord: CValuesRef<*>?, pdwBufferLength: CValuesRef<*>?): UInt = memScoped { PdhReadRawLogRecord(hLog?.getPointer(this), ftRecord, pRawLogRecord?.getPointer(this), pdwBufferLength?.getPointer(this)) }

fun PdhSetDefaultRealTimeDataSource(dwDataSourceId: UInt): UInt = proc(procs, 108, "pdh.dll", "PdhSetDefaultRealTimeDataSource").toCPointer<CFunction<(Int) -> Int>>()!!(dwDataSourceId.toInt()).toUInt()

fun PdhBindInputDataSourceW(phDataSource: CPointer<*>?, LogFileNameList: CPointer<*>?): UInt = proc(procs, 109, "pdh.dll", "PdhBindInputDataSourceW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(phDataSource), address(LogFileNameList)).toUInt()

fun PdhBindInputDataSourceW(phDataSource: CValuesRef<*>?, LogFileNameList: CValuesRef<*>?): UInt = memScoped { PdhBindInputDataSourceW(phDataSource?.getPointer(this), LogFileNameList?.getPointer(this)) }

fun PdhBindInputDataSourceA(phDataSource: CPointer<*>?, LogFileNameList: CPointer<*>?): UInt = proc(procs, 110, "pdh.dll", "PdhBindInputDataSourceA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(phDataSource), address(LogFileNameList)).toUInt()

fun PdhBindInputDataSourceA(phDataSource: CValuesRef<*>?, LogFileNameList: CValuesRef<*>?): UInt = memScoped { PdhBindInputDataSourceA(phDataSource?.getPointer(this), LogFileNameList?.getPointer(this)) }

fun PdhOpenQueryH(hDataSource: CPointer<*>?, dwUserData: ULong, phQuery: CPointer<*>?): UInt = proc(procs, 111, "pdh.dll", "PdhOpenQueryH").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDataSource), dwUserData.toLong(), address(phQuery)).toUInt()

fun PdhOpenQueryH(hDataSource: CValuesRef<*>?, dwUserData: ULong, phQuery: CValuesRef<*>?): UInt = memScoped { PdhOpenQueryH(hDataSource?.getPointer(this), dwUserData, phQuery?.getPointer(this)) }

fun PdhEnumMachinesHW(hDataSource: CPointer<*>?, mszMachineList: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 112, "pdh.dll", "PdhEnumMachinesHW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDataSource), address(mszMachineList), address(pcchBufferSize)).toUInt()

fun PdhEnumMachinesHW(hDataSource: CValuesRef<*>?, mszMachineList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhEnumMachinesHW(hDataSource?.getPointer(this), mszMachineList?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhEnumMachinesHA(hDataSource: CPointer<*>?, mszMachineList: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 113, "pdh.dll", "PdhEnumMachinesHA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDataSource), address(mszMachineList), address(pcchBufferSize)).toUInt()

fun PdhEnumMachinesHA(hDataSource: CValuesRef<*>?, mszMachineList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhEnumMachinesHA(hDataSource?.getPointer(this), mszMachineList?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhEnumObjectsHW(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, mszObjectList: CPointer<*>?, pcchBufferSize: CPointer<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = proc(procs, 114, "pdh.dll", "PdhEnumObjectsHW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hDataSource), address(szMachineName), address(mszObjectList), address(pcchBufferSize), dwDetailLevel.toInt(), bRefresh).toUInt()

fun PdhEnumObjectsHW(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, mszObjectList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = memScoped { PdhEnumObjectsHW(hDataSource?.getPointer(this), szMachineName?.getPointer(this), mszObjectList?.getPointer(this), pcchBufferSize?.getPointer(this), dwDetailLevel, bRefresh) }

fun PdhEnumObjectsHA(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, mszObjectList: CPointer<*>?, pcchBufferSize: CPointer<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = proc(procs, 115, "pdh.dll", "PdhEnumObjectsHA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hDataSource), address(szMachineName), address(mszObjectList), address(pcchBufferSize), dwDetailLevel.toInt(), bRefresh).toUInt()

fun PdhEnumObjectsHA(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, mszObjectList: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?, dwDetailLevel: UInt, bRefresh: Int): UInt = memScoped { PdhEnumObjectsHA(hDataSource?.getPointer(this), szMachineName?.getPointer(this), mszObjectList?.getPointer(this), pcchBufferSize?.getPointer(this), dwDetailLevel, bRefresh) }

fun PdhEnumObjectItemsHW(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, mszCounterList: CPointer<*>?, pcchCounterListLength: CPointer<*>?, mszInstanceList: CPointer<*>?, pcchInstanceListLength: CPointer<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = proc(procs, 116, "pdh.dll", "PdhEnumObjectItemsHW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hDataSource), address(szMachineName), address(szObjectName), address(mszCounterList), address(pcchCounterListLength), address(mszInstanceList), address(pcchInstanceListLength), dwDetailLevel.toInt(), dwFlags.toInt()).toUInt()

fun PdhEnumObjectItemsHW(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, mszCounterList: CValuesRef<*>?, pcchCounterListLength: CValuesRef<*>?, mszInstanceList: CValuesRef<*>?, pcchInstanceListLength: CValuesRef<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = memScoped { PdhEnumObjectItemsHW(hDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), mszCounterList?.getPointer(this), pcchCounterListLength?.getPointer(this), mszInstanceList?.getPointer(this), pcchInstanceListLength?.getPointer(this), dwDetailLevel, dwFlags) }

fun PdhEnumObjectItemsHA(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, mszCounterList: CPointer<*>?, pcchCounterListLength: CPointer<*>?, mszInstanceList: CPointer<*>?, pcchInstanceListLength: CPointer<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = proc(procs, 117, "pdh.dll", "PdhEnumObjectItemsHA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hDataSource), address(szMachineName), address(szObjectName), address(mszCounterList), address(pcchCounterListLength), address(mszInstanceList), address(pcchInstanceListLength), dwDetailLevel.toInt(), dwFlags.toInt()).toUInt()

fun PdhEnumObjectItemsHA(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, mszCounterList: CValuesRef<*>?, pcchCounterListLength: CValuesRef<*>?, mszInstanceList: CValuesRef<*>?, pcchInstanceListLength: CValuesRef<*>?, dwDetailLevel: UInt, dwFlags: UInt): UInt = memScoped { PdhEnumObjectItemsHA(hDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), mszCounterList?.getPointer(this), pcchCounterListLength?.getPointer(this), mszInstanceList?.getPointer(this), pcchInstanceListLength?.getPointer(this), dwDetailLevel, dwFlags) }

fun PdhExpandWildCardPathHW(hDataSource: CPointer<*>?, szWildCardPath: CPointer<*>?, mszExpandedPathList: CPointer<*>?, pcchPathListLength: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 118, "pdh.dll", "PdhExpandWildCardPathHW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDataSource), address(szWildCardPath), address(mszExpandedPathList), address(pcchPathListLength), dwFlags.toInt()).toUInt()

fun PdhExpandWildCardPathHW(hDataSource: CValuesRef<*>?, szWildCardPath: CValuesRef<*>?, mszExpandedPathList: CValuesRef<*>?, pcchPathListLength: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhExpandWildCardPathHW(hDataSource?.getPointer(this), szWildCardPath?.getPointer(this), mszExpandedPathList?.getPointer(this), pcchPathListLength?.getPointer(this), dwFlags) }

fun PdhExpandWildCardPathHA(hDataSource: CPointer<*>?, szWildCardPath: CPointer<*>?, mszExpandedPathList: CPointer<*>?, pcchPathListLength: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 119, "pdh.dll", "PdhExpandWildCardPathHA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hDataSource), address(szWildCardPath), address(mszExpandedPathList), address(pcchPathListLength), dwFlags.toInt()).toUInt()

fun PdhExpandWildCardPathHA(hDataSource: CValuesRef<*>?, szWildCardPath: CValuesRef<*>?, mszExpandedPathList: CValuesRef<*>?, pcchPathListLength: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { PdhExpandWildCardPathHA(hDataSource?.getPointer(this), szWildCardPath?.getPointer(this), mszExpandedPathList?.getPointer(this), pcchPathListLength?.getPointer(this), dwFlags) }

fun PdhGetDataSourceTimeRangeH(hDataSource: CPointer<*>?, pdwNumEntries: CPointer<*>?, pInfo: CPointer<*>?, pdwBufferSize: CPointer<*>?): UInt = proc(procs, 120, "pdh.dll", "PdhGetDataSourceTimeRangeH").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDataSource), address(pdwNumEntries), address(pInfo), address(pdwBufferSize)).toUInt()

fun PdhGetDataSourceTimeRangeH(hDataSource: CValuesRef<*>?, pdwNumEntries: CValuesRef<*>?, pInfo: CValuesRef<*>?, pdwBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDataSourceTimeRangeH(hDataSource?.getPointer(this), pdwNumEntries?.getPointer(this), pInfo?.getPointer(this), pdwBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfObjectHW(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szDefaultObjectName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 121, "pdh.dll", "PdhGetDefaultPerfObjectHW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDataSource), address(szMachineName), address(szDefaultObjectName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfObjectHW(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szDefaultObjectName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfObjectHW(hDataSource?.getPointer(this), szMachineName?.getPointer(this), szDefaultObjectName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfObjectHA(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szDefaultObjectName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 122, "pdh.dll", "PdhGetDefaultPerfObjectHA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hDataSource), address(szMachineName), address(szDefaultObjectName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfObjectHA(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szDefaultObjectName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfObjectHA(hDataSource?.getPointer(this), szMachineName?.getPointer(this), szDefaultObjectName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfCounterHW(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, szDefaultCounterName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 123, "pdh.dll", "PdhGetDefaultPerfCounterHW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hDataSource), address(szMachineName), address(szObjectName), address(szDefaultCounterName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfCounterHW(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, szDefaultCounterName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfCounterHW(hDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), szDefaultCounterName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhGetDefaultPerfCounterHA(hDataSource: CPointer<*>?, szMachineName: CPointer<*>?, szObjectName: CPointer<*>?, szDefaultCounterName: CPointer<*>?, pcchBufferSize: CPointer<*>?): UInt = proc(procs, 124, "pdh.dll", "PdhGetDefaultPerfCounterHA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hDataSource), address(szMachineName), address(szObjectName), address(szDefaultCounterName), address(pcchBufferSize)).toUInt()

fun PdhGetDefaultPerfCounterHA(hDataSource: CValuesRef<*>?, szMachineName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, szDefaultCounterName: CValuesRef<*>?, pcchBufferSize: CValuesRef<*>?): UInt = memScoped { PdhGetDefaultPerfCounterHA(hDataSource?.getPointer(this), szMachineName?.getPointer(this), szObjectName?.getPointer(this), szDefaultCounterName?.getPointer(this), pcchBufferSize?.getPointer(this)) }

fun PdhBrowseCountersHW(pBrowseDlgData: CPointer<*>?): UInt = proc(procs, 125, "pdh.dll", "PdhBrowseCountersHW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBrowseDlgData)).toUInt()

fun PdhBrowseCountersHW(pBrowseDlgData: CValuesRef<*>?): UInt = memScoped { PdhBrowseCountersHW(pBrowseDlgData?.getPointer(this)) }

fun PdhBrowseCountersHA(pBrowseDlgData: CPointer<*>?): UInt = proc(procs, 126, "pdh.dll", "PdhBrowseCountersHA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pBrowseDlgData)).toUInt()

fun PdhBrowseCountersHA(pBrowseDlgData: CValuesRef<*>?): UInt = memScoped { PdhBrowseCountersHA(pBrowseDlgData?.getPointer(this)) }

fun PdhVerifySQLDBW(szDataSource: CPointer<*>?): UInt = proc(procs, 127, "pdh.dll", "PdhVerifySQLDBW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szDataSource)).toUInt()

fun PdhVerifySQLDBW(szDataSource: CValuesRef<*>?): UInt = memScoped { PdhVerifySQLDBW(szDataSource?.getPointer(this)) }

fun PdhVerifySQLDBA(szDataSource: CPointer<*>?): UInt = proc(procs, 128, "pdh.dll", "PdhVerifySQLDBA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szDataSource)).toUInt()

fun PdhVerifySQLDBA(szDataSource: CValuesRef<*>?): UInt = memScoped { PdhVerifySQLDBA(szDataSource?.getPointer(this)) }

fun PdhCreateSQLTablesW(szDataSource: CPointer<*>?): UInt = proc(procs, 129, "pdh.dll", "PdhCreateSQLTablesW").toCPointer<CFunction<(Long) -> Int>>()!!(address(szDataSource)).toUInt()

fun PdhCreateSQLTablesW(szDataSource: CValuesRef<*>?): UInt = memScoped { PdhCreateSQLTablesW(szDataSource?.getPointer(this)) }

fun PdhCreateSQLTablesA(szDataSource: CPointer<*>?): UInt = proc(procs, 130, "pdh.dll", "PdhCreateSQLTablesA").toCPointer<CFunction<(Long) -> Int>>()!!(address(szDataSource)).toUInt()

fun PdhCreateSQLTablesA(szDataSource: CValuesRef<*>?): UInt = memScoped { PdhCreateSQLTablesA(szDataSource?.getPointer(this)) }

fun PdhEnumLogSetNamesW(szDataSource: CPointer<*>?, mszDataSetNameList: CPointer<*>?, pcchBufferLength: CPointer<*>?): UInt = proc(procs, 131, "pdh.dll", "PdhEnumLogSetNamesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDataSource), address(mszDataSetNameList), address(pcchBufferLength)).toUInt()

fun PdhEnumLogSetNamesW(szDataSource: CValuesRef<*>?, mszDataSetNameList: CValuesRef<*>?, pcchBufferLength: CValuesRef<*>?): UInt = memScoped { PdhEnumLogSetNamesW(szDataSource?.getPointer(this), mszDataSetNameList?.getPointer(this), pcchBufferLength?.getPointer(this)) }

fun PdhEnumLogSetNamesA(szDataSource: CPointer<*>?, mszDataSetNameList: CPointer<*>?, pcchBufferLength: CPointer<*>?): UInt = proc(procs, 132, "pdh.dll", "PdhEnumLogSetNamesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(szDataSource), address(mszDataSetNameList), address(pcchBufferLength)).toUInt()

fun PdhEnumLogSetNamesA(szDataSource: CValuesRef<*>?, mszDataSetNameList: CValuesRef<*>?, pcchBufferLength: CValuesRef<*>?): UInt = memScoped { PdhEnumLogSetNamesA(szDataSource?.getPointer(this), mszDataSetNameList?.getPointer(this), pcchBufferLength?.getPointer(this)) }

fun PdhGetLogSetGUID(hLog: CPointer<*>?, pGuid: CPointer<*>?, pRunId: CPointer<*>?): UInt = proc(procs, 133, "pdh.dll", "PdhGetLogSetGUID").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hLog), address(pGuid), address(pRunId)).toUInt()

fun PdhGetLogSetGUID(hLog: CValuesRef<*>?, pGuid: CValuesRef<*>?, pRunId: CValuesRef<*>?): UInt = memScoped { PdhGetLogSetGUID(hLog?.getPointer(this), pGuid?.getPointer(this), pRunId?.getPointer(this)) }

fun PdhSetLogSetRunID(hLog: CPointer<*>?, RunId: Int): UInt = proc(procs, 134, "pdh.dll", "PdhSetLogSetRunID").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hLog), RunId).toUInt()

fun PdhSetLogSetRunID(hLog: CValuesRef<*>?, RunId: Int): UInt = memScoped { PdhSetLogSetRunID(hLog?.getPointer(this), RunId) }

val AppearPropPage: CValue<GUID> get() = guidOf(0xe49741e9u, 0x93a8u, 0x4ab1u, 0x8e96bf4482282e9cuL)

typealias AutoPathFormat = Int

const val plaNone: Int = 0

const val plaPattern: Int = 1

const val plaComputer: Int = 2

const val plaMonthDayHour: Int = 256

const val plaSerialNumber: Int = 512

const val plaYearDayOfYear: Int = 1024

const val plaYearMonth: Int = 2048

const val plaYearMonthDay: Int = 4096

const val plaYearMonthDayHour: Int = 8192

const val plaMonthDayHourMinute: Int = 16384

val BootTraceSession: CValue<GUID> get() = guidOf(0x3837538u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val BootTraceSessionCollection: CValue<GUID> get() = guidOf(0x3837539u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

typealias ClockType = Int

const val plaTimeStamp: Int = 0

const val plaPerformance: Int = 1

const val plaSystem: Int = 2

const val plaCycle: Int = 3

typealias CommitMode = Int

const val plaCreateNew: Int = 1

const val plaModify: Int = 2

const val plaCreateOrModify: Int = 3

const val plaUpdateRunningInstance: Int = 16

const val plaFlushTrace: Int = 32

const val plaValidateOnly: Int = 4096

val CounterItem: CValue<GUID> get() = guidOf(0xc4d2d8e0u, 0xd1ddu, 0x11ceu, 0x940f008029004348uL)

val CounterItem2: CValue<GUID> get() = guidOf(0x43196c62u, 0xc31fu, 0x4ce3u, 0xa02e79efe0f6a525uL)

val CounterPropPage: CValue<GUID> get() = guidOf(0xcf948561u, 0xede8u, 0x11ceu, 0x941e008029004347uL)

val Counters: CValue<GUID> get() = guidOf(0xb2b066d2u, 0x2aacu, 0x11cfu, 0x942f008029004347uL)

open class DICounterItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08c4ff2u, 0xe2eu, 0x11cfu, 0x942c008029004347uL)
    }
}

interface DICounterItemImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc08c4ff2u, 0xe2eu, 0x11cfu, 0x942c008029004347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc08c4ff2u, 0xe2eu, 0x11cfu, 0x942c008029004347uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DICounterItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DICounterItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DICounterItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DICounterItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class DILogFileItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d093ffcu, 0xf777u, 0x4917u, 0x82d1833fbc54c58fuL)
    }
}

interface DILogFileItemImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d093ffcu, 0xf777u, 0x4917u, 0x82d1833fbc54c58fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d093ffcu, 0xf777u, 0x4917u, 0x82d1833fbc54c58fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DILogFileItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DILogFileItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DILogFileItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DILogFileItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class DISystemMonitor(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d73d81u, 0xc32eu, 0x11cfu, 0x939800aa00a3ddeauL)
    }
}

interface DISystemMonitorImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d73d81u, 0xc32eu, 0x11cfu, 0x939800aa00a3ddeauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13d73d81u, 0xc32eu, 0x11cfu, 0x939800aa00a3ddeauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DISystemMonitorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DISystemMonitorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DISystemMonitorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DISystemMonitorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class DISystemMonitorEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84979930u, 0x4ab3u, 0x11cfu, 0x943a008029004347uL)
    }
}

interface DISystemMonitorEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84979930u, 0x4ab3u, 0x11cfu, 0x943a008029004347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84979930u, 0x4ab3u, 0x11cfu, 0x943a008029004347uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DISystemMonitorEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DISystemMonitorEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DISystemMonitorEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DISystemMonitorEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class DISystemMonitorInternal(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x194eb242u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)
    }
}

interface DISystemMonitorInternalImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x194eb242u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x194eb242u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DISystemMonitorInternalImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DISystemMonitorInternalImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DISystemMonitorInternalImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DISystemMonitorInternalImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

val DataCollectorSet: CValue<GUID> get() = guidOf(0x3837521u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val DataCollectorSetCollection: CValue<GUID> get() = guidOf(0x3837525u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

typealias DataCollectorSetStatus = Int

const val plaStopped: Int = 0

const val plaRunning: Int = 1

const val plaCompiling: Int = 2

const val plaPending: Int = 3

const val plaUndefined: Int = 4

typealias DataCollectorType = Int

const val plaPerformanceCounter: Int = 0

const val plaTrace: Int = 1

const val plaConfiguration: Int = 2

const val plaAlert: Int = 3

const val plaApiTrace: Int = 4

typealias DataManagerSteps = Int

const val plaCreateReport: Int = 1

const val plaRunRules: Int = 2

const val plaCreateHtml: Int = 4

const val plaFolderActions: Int = 8

const val plaResourceFreeing: Int = 16

typealias DataSourceTypeConstants = Int

const val sysmonNullDataSource: Int = -1

const val sysmonCurrentActivity: Int = 1

const val sysmonLogFiles: Int = 2

const val sysmonSqlLog: Int = 3

typealias DisplayTypeConstants = Int

const val sysmonLineGraph: Int = 1

const val sysmonHistogram: Int = 2

const val sysmonReport: Int = 3

const val sysmonChartArea: Int = 4

const val sysmonChartStackedArea: Int = 5

typealias FileFormat = Int

const val plaCommaSeparated: Int = 0

const val plaTabSeparated: Int = 1

const val plaSql: Int = 2

const val plaBinary: Int = 3

typealias FolderActionSteps = Int

const val plaCreateCab: Int = 1

const val plaDeleteData: Int = 2

const val plaSendCab: Int = 4

const val plaDeleteCab: Int = 8

const val plaDeleteReport: Int = 16

val GeneralPropPage: CValue<GUID> get() = guidOf(0xc3e5d3d2u, 0x1a03u, 0x11cfu, 0x942d008029004347uL)

val GraphPropPage: CValue<GUID> get() = guidOf(0xc3e5d3d3u, 0x1a03u, 0x11cfu, 0x942d008029004347uL)

private fun abiIAlertDataCollector_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_35(self: COpaquePointer?, a0: Short): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAlertDataCollector_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_37(self: COpaquePointer?, a0: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAlertDataCollector_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_41(self: COpaquePointer?, a0: Short): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAlertDataCollector_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAlertDataCollector_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAlertDataCollector(ptr: COpaquePointer) : IDataCollector(ptr) {
    fun get_AlertThresholds(alerts: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_32(ptr, alerts))
    fun get_AlertThresholds(alerts: CValuesRef<*>?): Int = memScoped { get_AlertThresholds(alerts?.getPointer(this)) }
    fun put_AlertThresholds(alerts: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_33(ptr, alerts))
    fun put_AlertThresholds(alerts: CValuesRef<*>?): Int = memScoped { put_AlertThresholds(alerts?.getPointer(this)) }
    fun get_EventLog(log: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_34(ptr, log))
    fun get_EventLog(log: CValuesRef<*>?): Int = memScoped { get_EventLog(log?.getPointer(this)) }
    fun put_EventLog(log: Short): Int = checkHresult(abiIAlertDataCollector_35(ptr, log))
    fun get_SampleInterval(interval: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_36(ptr, interval))
    fun get_SampleInterval(interval: CValuesRef<*>?): Int = memScoped { get_SampleInterval(interval?.getPointer(this)) }
    fun put_SampleInterval(interval: UInt): Int = checkHresult(abiIAlertDataCollector_37(ptr, interval))
    fun get_Task(task: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_38(ptr, task))
    fun get_Task(task: CValuesRef<*>?): Int = memScoped { get_Task(task?.getPointer(this)) }
    fun put_Task(task: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_39(ptr, task))
    fun put_Task(task: CValuesRef<*>?): Int = memScoped { put_Task(task?.getPointer(this)) }
    fun get_TaskRunAsSelf(RunAsSelf: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_40(ptr, RunAsSelf))
    fun get_TaskRunAsSelf(RunAsSelf: CValuesRef<*>?): Int = memScoped { get_TaskRunAsSelf(RunAsSelf?.getPointer(this)) }
    fun put_TaskRunAsSelf(RunAsSelf: Short): Int = checkHresult(abiIAlertDataCollector_41(ptr, RunAsSelf))
    fun get_TaskArguments(task: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_42(ptr, task))
    fun get_TaskArguments(task: CValuesRef<*>?): Int = memScoped { get_TaskArguments(task?.getPointer(this)) }
    fun put_TaskArguments(task: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_43(ptr, task))
    fun put_TaskArguments(task: CValuesRef<*>?): Int = memScoped { put_TaskArguments(task?.getPointer(this)) }
    fun get_TaskUserTextArguments(task: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_44(ptr, task))
    fun get_TaskUserTextArguments(task: CValuesRef<*>?): Int = memScoped { get_TaskUserTextArguments(task?.getPointer(this)) }
    fun put_TaskUserTextArguments(task: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_45(ptr, task))
    fun put_TaskUserTextArguments(task: CValuesRef<*>?): Int = memScoped { put_TaskUserTextArguments(task?.getPointer(this)) }
    fun get_TriggerDataCollectorSet(name: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_46(ptr, name))
    fun get_TriggerDataCollectorSet(name: CValuesRef<*>?): Int = memScoped { get_TriggerDataCollectorSet(name?.getPointer(this)) }
    fun put_TriggerDataCollectorSet(name: CPointer<*>?): Int = checkHresult(abiIAlertDataCollector_47(ptr, name))
    fun put_TriggerDataCollectorSet(name: CValuesRef<*>?): Int = memScoped { put_TriggerDataCollectorSet(name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837516u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IAlertDataCollectorImpl : IDataCollectorImpl {
    fun get_AlertThresholds(alerts: COpaquePointer?): Int
    fun put_AlertThresholds(alerts: COpaquePointer?): Int
    fun get_EventLog(log: COpaquePointer?): Int
    fun put_EventLog(log: Short): Int
    fun get_SampleInterval(interval: COpaquePointer?): Int
    fun put_SampleInterval(interval: UInt): Int
    fun get_Task(task: COpaquePointer?): Int
    fun put_Task(task: COpaquePointer?): Int
    fun get_TaskRunAsSelf(RunAsSelf: COpaquePointer?): Int
    fun put_TaskRunAsSelf(RunAsSelf: Short): Int
    fun get_TaskArguments(task: COpaquePointer?): Int
    fun put_TaskArguments(task: COpaquePointer?): Int
    fun get_TaskUserTextArguments(task: COpaquePointer?): Int
    fun put_TaskUserTextArguments(task: COpaquePointer?): Int
    fun get_TriggerDataCollectorSet(name: COpaquePointer?): Int
    fun put_TriggerDataCollectorSet(name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837516u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837516u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_DataCollectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAlertDataCollectorImpl).put_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAlertDataCollectorImpl).put_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAlertDataCollectorImpl).put_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAlertDataCollectorImpl).put_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAlertDataCollectorImpl).put_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).CreateOutputLocation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_AlertThresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_AlertThresholds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_EventLog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAlertDataCollectorImpl).put_EventLog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_SampleInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IAlertDataCollectorImpl).put_SampleInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_TaskRunAsSelf(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IAlertDataCollectorImpl).put_TaskRunAsSelf(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_TaskArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_TaskArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_TaskUserTextArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_TaskUserTextArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).get_TriggerDataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAlertDataCollectorImpl).put_TriggerDataCollectorSet(a0) } },
            ))
        }
    }
}

private fun abiIApiTracingDataCollector_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_33(self: COpaquePointer?, a0: Short): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApiTracingDataCollector_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_35(self: COpaquePointer?, a0: Short): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIApiTracingDataCollector_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIApiTracingDataCollector_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IApiTracingDataCollector(ptr: COpaquePointer) : IDataCollector(ptr) {
    fun get_LogApiNamesOnly(logapinames: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_32(ptr, logapinames))
    fun get_LogApiNamesOnly(logapinames: CValuesRef<*>?): Int = memScoped { get_LogApiNamesOnly(logapinames?.getPointer(this)) }
    fun put_LogApiNamesOnly(logapinames: Short): Int = checkHresult(abiIApiTracingDataCollector_33(ptr, logapinames))
    fun get_LogApisRecursively(logrecursively: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_34(ptr, logrecursively))
    fun get_LogApisRecursively(logrecursively: CValuesRef<*>?): Int = memScoped { get_LogApisRecursively(logrecursively?.getPointer(this)) }
    fun put_LogApisRecursively(logrecursively: Short): Int = checkHresult(abiIApiTracingDataCollector_35(ptr, logrecursively))
    fun get_ExePath(exepath: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_36(ptr, exepath))
    fun get_ExePath(exepath: CValuesRef<*>?): Int = memScoped { get_ExePath(exepath?.getPointer(this)) }
    fun put_ExePath(exepath: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_37(ptr, exepath))
    fun put_ExePath(exepath: CValuesRef<*>?): Int = memScoped { put_ExePath(exepath?.getPointer(this)) }
    fun get_LogFilePath(logfilepath: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_38(ptr, logfilepath))
    fun get_LogFilePath(logfilepath: CValuesRef<*>?): Int = memScoped { get_LogFilePath(logfilepath?.getPointer(this)) }
    fun put_LogFilePath(logfilepath: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_39(ptr, logfilepath))
    fun put_LogFilePath(logfilepath: CValuesRef<*>?): Int = memScoped { put_LogFilePath(logfilepath?.getPointer(this)) }
    fun get_IncludeModules(includemodules: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_40(ptr, includemodules))
    fun get_IncludeModules(includemodules: CValuesRef<*>?): Int = memScoped { get_IncludeModules(includemodules?.getPointer(this)) }
    fun put_IncludeModules(includemodules: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_41(ptr, includemodules))
    fun put_IncludeModules(includemodules: CValuesRef<*>?): Int = memScoped { put_IncludeModules(includemodules?.getPointer(this)) }
    fun get_IncludeApis(includeapis: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_42(ptr, includeapis))
    fun get_IncludeApis(includeapis: CValuesRef<*>?): Int = memScoped { get_IncludeApis(includeapis?.getPointer(this)) }
    fun put_IncludeApis(includeapis: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_43(ptr, includeapis))
    fun put_IncludeApis(includeapis: CValuesRef<*>?): Int = memScoped { put_IncludeApis(includeapis?.getPointer(this)) }
    fun get_ExcludeApis(excludeapis: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_44(ptr, excludeapis))
    fun get_ExcludeApis(excludeapis: CValuesRef<*>?): Int = memScoped { get_ExcludeApis(excludeapis?.getPointer(this)) }
    fun put_ExcludeApis(excludeapis: CPointer<*>?): Int = checkHresult(abiIApiTracingDataCollector_45(ptr, excludeapis))
    fun put_ExcludeApis(excludeapis: CValuesRef<*>?): Int = memScoped { put_ExcludeApis(excludeapis?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383751au, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IApiTracingDataCollectorImpl : IDataCollectorImpl {
    fun get_LogApiNamesOnly(logapinames: COpaquePointer?): Int
    fun put_LogApiNamesOnly(logapinames: Short): Int
    fun get_LogApisRecursively(logrecursively: COpaquePointer?): Int
    fun put_LogApisRecursively(logrecursively: Short): Int
    fun get_ExePath(exepath: COpaquePointer?): Int
    fun put_ExePath(exepath: COpaquePointer?): Int
    fun get_LogFilePath(logfilepath: COpaquePointer?): Int
    fun put_LogFilePath(logfilepath: COpaquePointer?): Int
    fun get_IncludeModules(includemodules: COpaquePointer?): Int
    fun put_IncludeModules(includemodules: COpaquePointer?): Int
    fun get_IncludeApis(includeapis: COpaquePointer?): Int
    fun put_IncludeApis(includeapis: COpaquePointer?): Int
    fun get_ExcludeApis(excludeapis: COpaquePointer?): Int
    fun put_ExcludeApis(excludeapis: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383751au, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x383751au, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_DataCollectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).CreateOutputLocation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LogApiNamesOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LogApiNamesOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LogApisRecursively(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LogApisRecursively(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_ExePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_ExePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_LogFilePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_LogFilePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_IncludeModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_IncludeModules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_IncludeApis(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_IncludeApis(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).get_ExcludeApis(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IApiTracingDataCollectorImpl).put_ExcludeApis(a0) } },
            ))
        }
    }
}

private fun abiIConfigurationDataCollector_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_33(self: COpaquePointer?, a0: UInt): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConfigurationDataCollector_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_35(self: COpaquePointer?, a0: UInt): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConfigurationDataCollector_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_37(self: COpaquePointer?, a0: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConfigurationDataCollector_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_43(self: COpaquePointer?, a0: Short): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConfigurationDataCollector_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_47(self: COpaquePointer?, a0: UInt): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIConfigurationDataCollector_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConfigurationDataCollector_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IConfigurationDataCollector(ptr: COpaquePointer) : IDataCollector(ptr) {
    fun get_FileMaxCount(count: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_32(ptr, count))
    fun get_FileMaxCount(count: CValuesRef<*>?): Int = memScoped { get_FileMaxCount(count?.getPointer(this)) }
    fun put_FileMaxCount(count: UInt): Int = checkHresult(abiIConfigurationDataCollector_33(ptr, count))
    fun get_FileMaxRecursiveDepth(depth: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_34(ptr, depth))
    fun get_FileMaxRecursiveDepth(depth: CValuesRef<*>?): Int = memScoped { get_FileMaxRecursiveDepth(depth?.getPointer(this)) }
    fun put_FileMaxRecursiveDepth(depth: UInt): Int = checkHresult(abiIConfigurationDataCollector_35(ptr, depth))
    fun get_FileMaxTotalSize(size: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_36(ptr, size))
    fun get_FileMaxTotalSize(size: CValuesRef<*>?): Int = memScoped { get_FileMaxTotalSize(size?.getPointer(this)) }
    fun put_FileMaxTotalSize(size: UInt): Int = checkHresult(abiIConfigurationDataCollector_37(ptr, size))
    fun get_Files(Files: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_38(ptr, Files))
    fun get_Files(Files: CValuesRef<*>?): Int = memScoped { get_Files(Files?.getPointer(this)) }
    fun put_Files(Files: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_39(ptr, Files))
    fun put_Files(Files: CValuesRef<*>?): Int = memScoped { put_Files(Files?.getPointer(this)) }
    fun get_ManagementQueries(Queries: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_40(ptr, Queries))
    fun get_ManagementQueries(Queries: CValuesRef<*>?): Int = memScoped { get_ManagementQueries(Queries?.getPointer(this)) }
    fun put_ManagementQueries(Queries: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_41(ptr, Queries))
    fun put_ManagementQueries(Queries: CValuesRef<*>?): Int = memScoped { put_ManagementQueries(Queries?.getPointer(this)) }
    fun get_QueryNetworkAdapters(network: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_42(ptr, network))
    fun get_QueryNetworkAdapters(network: CValuesRef<*>?): Int = memScoped { get_QueryNetworkAdapters(network?.getPointer(this)) }
    fun put_QueryNetworkAdapters(network: Short): Int = checkHresult(abiIConfigurationDataCollector_43(ptr, network))
    fun get_RegistryKeys(query: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_44(ptr, query))
    fun get_RegistryKeys(query: CValuesRef<*>?): Int = memScoped { get_RegistryKeys(query?.getPointer(this)) }
    fun put_RegistryKeys(query: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_45(ptr, query))
    fun put_RegistryKeys(query: CValuesRef<*>?): Int = memScoped { put_RegistryKeys(query?.getPointer(this)) }
    fun get_RegistryMaxRecursiveDepth(depth: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_46(ptr, depth))
    fun get_RegistryMaxRecursiveDepth(depth: CValuesRef<*>?): Int = memScoped { get_RegistryMaxRecursiveDepth(depth?.getPointer(this)) }
    fun put_RegistryMaxRecursiveDepth(depth: UInt): Int = checkHresult(abiIConfigurationDataCollector_47(ptr, depth))
    fun get_SystemStateFile(FileName: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_48(ptr, FileName))
    fun get_SystemStateFile(FileName: CValuesRef<*>?): Int = memScoped { get_SystemStateFile(FileName?.getPointer(this)) }
    fun put_SystemStateFile(FileName: CPointer<*>?): Int = checkHresult(abiIConfigurationDataCollector_49(ptr, FileName))
    fun put_SystemStateFile(FileName: CValuesRef<*>?): Int = memScoped { put_SystemStateFile(FileName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837514u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IConfigurationDataCollectorImpl : IDataCollectorImpl {
    fun get_FileMaxCount(count: COpaquePointer?): Int
    fun put_FileMaxCount(count: UInt): Int
    fun get_FileMaxRecursiveDepth(depth: COpaquePointer?): Int
    fun put_FileMaxRecursiveDepth(depth: UInt): Int
    fun get_FileMaxTotalSize(size: COpaquePointer?): Int
    fun put_FileMaxTotalSize(size: UInt): Int
    fun get_Files(Files: COpaquePointer?): Int
    fun put_Files(Files: COpaquePointer?): Int
    fun get_ManagementQueries(Queries: COpaquePointer?): Int
    fun put_ManagementQueries(Queries: COpaquePointer?): Int
    fun get_QueryNetworkAdapters(network: COpaquePointer?): Int
    fun put_QueryNetworkAdapters(network: Short): Int
    fun get_RegistryKeys(query: COpaquePointer?): Int
    fun put_RegistryKeys(query: COpaquePointer?): Int
    fun get_RegistryMaxRecursiveDepth(depth: COpaquePointer?): Int
    fun put_RegistryMaxRecursiveDepth(depth: UInt): Int
    fun get_SystemStateFile(FileName: COpaquePointer?): Int
    fun put_SystemStateFile(FileName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837514u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837514u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_DataCollectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).CreateOutputLocation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_FileMaxCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_FileMaxCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_FileMaxRecursiveDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_FileMaxRecursiveDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_FileMaxTotalSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_FileMaxTotalSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_Files(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_Files(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_ManagementQueries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_ManagementQueries(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_QueryNetworkAdapters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_QueryNetworkAdapters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_RegistryKeys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_RegistryKeys(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_RegistryMaxRecursiveDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_RegistryMaxRecursiveDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).get_SystemStateFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConfigurationDataCollectorImpl).put_SystemStateFile(a0) } },
            ))
        }
    }
}

private fun abiICounterItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICounterItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICounterItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICounterItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICounterItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICounterItem_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ICounterItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Value(pdblValue: CPointer<*>?): Int = checkHresult(abiICounterItem_3(ptr, pdblValue))
    fun get_Value(pdblValue: CValuesRef<*>?): Int = memScoped { get_Value(pdblValue?.getPointer(this)) }
    fun put_Color(Color: UInt): Int = checkHresult(abiICounterItem_4(ptr, Color))
    fun get_Color(pColor: CPointer<*>?): Int = checkHresult(abiICounterItem_5(ptr, pColor))
    fun get_Color(pColor: CValuesRef<*>?): Int = memScoped { get_Color(pColor?.getPointer(this)) }
    fun put_Width(iWidth: Int): Int = checkHresult(abiICounterItem_6(ptr, iWidth))
    fun get_Width(piValue: CPointer<*>?): Int = checkHresult(abiICounterItem_7(ptr, piValue))
    fun get_Width(piValue: CValuesRef<*>?): Int = memScoped { get_Width(piValue?.getPointer(this)) }
    fun put_LineStyle(iLineStyle: Int): Int = checkHresult(abiICounterItem_8(ptr, iLineStyle))
    fun get_LineStyle(piValue: CPointer<*>?): Int = checkHresult(abiICounterItem_9(ptr, piValue))
    fun get_LineStyle(piValue: CValuesRef<*>?): Int = memScoped { get_LineStyle(piValue?.getPointer(this)) }
    fun put_ScaleFactor(iScale: Int): Int = checkHresult(abiICounterItem_10(ptr, iScale))
    fun get_ScaleFactor(piValue: CPointer<*>?): Int = checkHresult(abiICounterItem_11(ptr, piValue))
    fun get_ScaleFactor(piValue: CValuesRef<*>?): Int = memScoped { get_ScaleFactor(piValue?.getPointer(this)) }
    fun get_Path(pstrValue: CPointer<*>?): Int = checkHresult(abiICounterItem_12(ptr, pstrValue))
    fun get_Path(pstrValue: CValuesRef<*>?): Int = memScoped { get_Path(pstrValue?.getPointer(this)) }
    fun GetValue(Value: CPointer<*>?, Status: CPointer<*>?): Int = checkHresult(abiICounterItem_13(ptr, Value, Status))
    fun GetValue(Value: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { GetValue(Value?.getPointer(this), Status?.getPointer(this)) }
    fun GetStatistics(Max: CPointer<*>?, Min: CPointer<*>?, Avg: CPointer<*>?, Status: CPointer<*>?): Int = checkHresult(abiICounterItem_14(ptr, Max, Min, Avg, Status))
    fun GetStatistics(Max: CValuesRef<*>?, Min: CValuesRef<*>?, Avg: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { GetStatistics(Max?.getPointer(this), Min?.getPointer(this), Avg?.getPointer(this), Status?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x771a9520u, 0xee28u, 0x11ceu, 0x941e008029004347uL)
    }
}

interface ICounterItemImpl {
    fun get_Value(pdblValue: COpaquePointer?): Int
    fun put_Color(Color: UInt): Int
    fun get_Color(pColor: COpaquePointer?): Int
    fun put_Width(iWidth: Int): Int
    fun get_Width(piValue: COpaquePointer?): Int
    fun put_LineStyle(iLineStyle: Int): Int
    fun get_LineStyle(piValue: COpaquePointer?): Int
    fun put_ScaleFactor(iScale: Int): Int
    fun get_ScaleFactor(piValue: COpaquePointer?): Int
    fun get_Path(pstrValue: COpaquePointer?): Int
    fun GetValue(Value: COpaquePointer?, Status: COpaquePointer?): Int
    fun GetStatistics(Max: COpaquePointer?, Min: COpaquePointer?, Avg: COpaquePointer?, Status: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x771a9520u, 0xee28u, 0x11ceu, 0x941e008029004347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x771a9520u, 0xee28u, 0x11ceu, 0x941e008029004347uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICounterItemImpl).put_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).get_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICounterItemImpl).put_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICounterItemImpl).put_LineStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).get_LineStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICounterItemImpl).put_ScaleFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).get_ScaleFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICounterItemImpl).GetStatistics(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiICounterItem2_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICounterItem2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem2_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICounterItem2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounterItem2_19(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class ICounterItem2(ptr: COpaquePointer) : ICounterItem(ptr) {
    fun put_Selected(bState: Short): Int = checkHresult(abiICounterItem2_15(ptr, bState))
    fun get_Selected(pbState: CPointer<*>?): Int = checkHresult(abiICounterItem2_16(ptr, pbState))
    fun get_Selected(pbState: CValuesRef<*>?): Int = memScoped { get_Selected(pbState?.getPointer(this)) }
    fun put_Visible(bState: Short): Int = checkHresult(abiICounterItem2_17(ptr, bState))
    fun get_Visible(pbState: CPointer<*>?): Int = checkHresult(abiICounterItem2_18(ptr, pbState))
    fun get_Visible(pbState: CValuesRef<*>?): Int = memScoped { get_Visible(pbState?.getPointer(this)) }
    fun GetDataAt(iIndex: Int, iWhich: Int, pVariant: CPointer<*>?): Int = checkHresult(abiICounterItem2_19(ptr, iIndex, iWhich, pVariant))
    fun GetDataAt(iIndex: Int, iWhich: Int, pVariant: CValuesRef<*>?): Int = memScoped { GetDataAt(iIndex, iWhich, pVariant?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeefcd4e1u, 0xea1cu, 0x4435u, 0xb7f4e341ba03b4f9uL)
    }
}

interface ICounterItem2Impl : ICounterItemImpl {
    fun put_Selected(bState: Short): Int
    fun get_Selected(pbState: COpaquePointer?): Int
    fun put_Visible(bState: Short): Int
    fun get_Visible(pbState: COpaquePointer?): Int
    fun GetDataAt(iIndex: Int, iWhich: Int, pVariant: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeefcd4e1u, 0xea1cu, 0x4435u, 0xb7f4e341ba03b4f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeefcd4e1u, 0xea1cu, 0x4435u, 0xb7f4e341ba03b4f9uL), guidOf(0x771a9520u, 0xee28u, 0x11ceu, 0x941e008029004347uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICounterItem2Impl).put_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICounterItem2Impl).put_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICounterItem2Impl).put_LineStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_LineStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICounterItem2Impl).put_ScaleFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_ScaleFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).GetStatistics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ICounterItem2Impl).put_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ICounterItem2Impl).put_Visible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).get_Visible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICounterItem2Impl).GetDataAt(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICounters_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounters_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICounters_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiICounters_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICounters_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ICounters(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pLong: CPointer<*>?): Int = checkHresult(abiICounters_7(ptr, pLong))
    fun get_Count(pLong: CValuesRef<*>?): Int = memScoped { get_Count(pLong?.getPointer(this)) }
    fun get__NewEnum(ppIunk: CPointer<*>?): Int = checkHresult(abiICounters_8(ptr, ppIunk))
    fun get__NewEnum(ppIunk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIunk?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppI: CPointer<*>?): Int = checkHresult(abiICounters_9(ptr, index, ppI))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppI: CValuesRef<*>?): Int = memScoped { get_Item(index, ppI?.getPointer(this)) }
    fun Add(pathname: CPointer<*>?, ppI: CPointer<*>?): Int = checkHresult(abiICounters_10(ptr, pathname, ppI))
    fun Add(pathname: CValuesRef<*>?, ppI: CValuesRef<*>?): Int = memScoped { Add(pathname?.getPointer(this), ppI?.getPointer(this)) }
    fun Remove(index: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiICounters_11(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79167962u, 0x28fcu, 0x11cfu, 0x942f008029004347uL)
    }
}

interface ICountersImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pLong: COpaquePointer?): Int
    fun get__NewEnum(ppIunk: COpaquePointer?): Int
    fun Add(pathname: COpaquePointer?, ppI: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79167962u, 0x28fcu, 0x11cfu, 0x942f008029004347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79167962u, 0x28fcu, 0x11cfu, 0x942f008029004347uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICountersImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICountersImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICountersImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICountersImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICountersImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICountersImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICountersImpl).Add(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIDataCollector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataCollector_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_19(self: COpaquePointer?, a0: Short): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollector_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollector_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_23(self: COpaquePointer?, a0: Short): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollector_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataCollector_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollector_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataCollector_31(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDataCollector(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DataCollectorSet(group: CPointer<*>?): Int = checkHresult(abiIDataCollector_7(ptr, group))
    fun get_DataCollectorSet(group: CValuesRef<*>?): Int = memScoped { get_DataCollectorSet(group?.getPointer(this)) }
    fun put_DataCollectorSet(group: CPointer<*>?): Int = checkHresult(abiIDataCollector_8(ptr, group))
    fun put_DataCollectorSet(group: CValuesRef<*>?): Int = memScoped { put_DataCollectorSet(group?.getPointer(this)) }
    fun get_DataCollectorType(type: CPointer<*>?): Int = checkHresult(abiIDataCollector_9(ptr, type))
    fun get_DataCollectorType(type: CValuesRef<*>?): Int = memScoped { get_DataCollectorType(type?.getPointer(this)) }
    fun get_FileName(name: CPointer<*>?): Int = checkHresult(abiIDataCollector_10(ptr, name))
    fun get_FileName(name: CValuesRef<*>?): Int = memScoped { get_FileName(name?.getPointer(this)) }
    fun put_FileName(name: CPointer<*>?): Int = checkHresult(abiIDataCollector_11(ptr, name))
    fun put_FileName(name: CValuesRef<*>?): Int = memScoped { put_FileName(name?.getPointer(this)) }
    fun get_FileNameFormat(format: CPointer<*>?): Int = checkHresult(abiIDataCollector_12(ptr, format))
    fun get_FileNameFormat(format: CValuesRef<*>?): Int = memScoped { get_FileNameFormat(format?.getPointer(this)) }
    fun put_FileNameFormat(format: Int): Int = checkHresult(abiIDataCollector_13(ptr, format))
    fun get_FileNameFormatPattern(pattern: CPointer<*>?): Int = checkHresult(abiIDataCollector_14(ptr, pattern))
    fun get_FileNameFormatPattern(pattern: CValuesRef<*>?): Int = memScoped { get_FileNameFormatPattern(pattern?.getPointer(this)) }
    fun put_FileNameFormatPattern(pattern: CPointer<*>?): Int = checkHresult(abiIDataCollector_15(ptr, pattern))
    fun put_FileNameFormatPattern(pattern: CValuesRef<*>?): Int = memScoped { put_FileNameFormatPattern(pattern?.getPointer(this)) }
    fun get_LatestOutputLocation(path: CPointer<*>?): Int = checkHresult(abiIDataCollector_16(ptr, path))
    fun get_LatestOutputLocation(path: CValuesRef<*>?): Int = memScoped { get_LatestOutputLocation(path?.getPointer(this)) }
    fun put_LatestOutputLocation(path: CPointer<*>?): Int = checkHresult(abiIDataCollector_17(ptr, path))
    fun put_LatestOutputLocation(path: CValuesRef<*>?): Int = memScoped { put_LatestOutputLocation(path?.getPointer(this)) }
    fun get_LogAppend(append: CPointer<*>?): Int = checkHresult(abiIDataCollector_18(ptr, append))
    fun get_LogAppend(append: CValuesRef<*>?): Int = memScoped { get_LogAppend(append?.getPointer(this)) }
    fun put_LogAppend(append: Short): Int = checkHresult(abiIDataCollector_19(ptr, append))
    fun get_LogCircular(circular: CPointer<*>?): Int = checkHresult(abiIDataCollector_20(ptr, circular))
    fun get_LogCircular(circular: CValuesRef<*>?): Int = memScoped { get_LogCircular(circular?.getPointer(this)) }
    fun put_LogCircular(circular: Short): Int = checkHresult(abiIDataCollector_21(ptr, circular))
    fun get_LogOverwrite(overwrite: CPointer<*>?): Int = checkHresult(abiIDataCollector_22(ptr, overwrite))
    fun get_LogOverwrite(overwrite: CValuesRef<*>?): Int = memScoped { get_LogOverwrite(overwrite?.getPointer(this)) }
    fun put_LogOverwrite(overwrite: Short): Int = checkHresult(abiIDataCollector_23(ptr, overwrite))
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIDataCollector_24(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIDataCollector_25(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_OutputLocation(path: CPointer<*>?): Int = checkHresult(abiIDataCollector_26(ptr, path))
    fun get_OutputLocation(path: CValuesRef<*>?): Int = memScoped { get_OutputLocation(path?.getPointer(this)) }
    fun get_Index(index: CPointer<*>?): Int = checkHresult(abiIDataCollector_27(ptr, index))
    fun get_Index(index: CValuesRef<*>?): Int = memScoped { get_Index(index?.getPointer(this)) }
    fun put_Index(index: Int): Int = checkHresult(abiIDataCollector_28(ptr, index))
    fun get_Xml(Xml: CPointer<*>?): Int = checkHresult(abiIDataCollector_29(ptr, Xml))
    fun get_Xml(Xml: CValuesRef<*>?): Int = memScoped { get_Xml(Xml?.getPointer(this)) }
    fun SetXml(Xml: CPointer<*>?, Validation: CPointer<*>?): Int = checkHresult(abiIDataCollector_30(ptr, Xml, Validation))
    fun SetXml(Xml: CValuesRef<*>?, Validation: CValuesRef<*>?): Int = memScoped { SetXml(Xml?.getPointer(this), Validation?.getPointer(this)) }
    fun CreateOutputLocation(Latest: Short, Location: CPointer<*>?): Int = checkHresult(abiIDataCollector_31(ptr, Latest, Location))
    fun CreateOutputLocation(Latest: Short, Location: CValuesRef<*>?): Int = memScoped { CreateOutputLocation(Latest, Location?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IDataCollectorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DataCollectorSet(group: COpaquePointer?): Int
    fun put_DataCollectorSet(group: COpaquePointer?): Int
    fun get_DataCollectorType(type: COpaquePointer?): Int
    fun get_FileName(name: COpaquePointer?): Int
    fun put_FileName(name: COpaquePointer?): Int
    fun get_FileNameFormat(format: COpaquePointer?): Int
    fun put_FileNameFormat(format: Int): Int
    fun get_FileNameFormatPattern(pattern: COpaquePointer?): Int
    fun put_FileNameFormatPattern(pattern: COpaquePointer?): Int
    fun get_LatestOutputLocation(path: COpaquePointer?): Int
    fun put_LatestOutputLocation(path: COpaquePointer?): Int
    fun get_LogAppend(append: COpaquePointer?): Int
    fun put_LogAppend(append: Short): Int
    fun get_LogCircular(circular: COpaquePointer?): Int
    fun put_LogCircular(circular: Short): Int
    fun get_LogOverwrite(overwrite: COpaquePointer?): Int
    fun put_LogOverwrite(overwrite: Short): Int
    fun get_Name(name: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_OutputLocation(path: COpaquePointer?): Int
    fun get_Index(index: COpaquePointer?): Int
    fun put_Index(index: Int): Int
    fun get_Xml(Xml: COpaquePointer?): Int
    fun SetXml(Xml: COpaquePointer?, Validation: COpaquePointer?): Int
    fun CreateOutputLocation(Latest: Short, Location: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).put_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_DataCollectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).put_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDataCollectorImpl).put_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).put_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorImpl).put_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorImpl).put_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorImpl).put_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDataCollectorImpl).put_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorImpl).CreateOutputLocation(a0, a1) } },
            ))
        }
    }
}

private fun abiIDataCollectorCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIDataCollectorCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorCollection_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIDataCollectorCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDataCollectorCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorCollection_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDataCollectorCollection_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IDataCollectorCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(retVal: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_7(ptr, retVal))
    fun get_Count(retVal: CValuesRef<*>?): Int = memScoped { get_Count(retVal?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, collector: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_8(ptr, index, collector))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, collector: CValuesRef<*>?): Int = memScoped { get_Item(index, collector?.getPointer(this)) }
    fun get__NewEnum(retVal: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_9(ptr, retVal))
    fun get__NewEnum(retVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(retVal?.getPointer(this)) }
    fun Add(collector: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_10(ptr, collector))
    fun Add(collector: CValuesRef<*>?): Int = memScoped { Add(collector?.getPointer(this)) }
    fun Remove(collector: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIDataCollectorCollection_11(ptr, collector))
    fun Clear(): Int = checkHresult(abiIDataCollectorCollection_12(ptr))
    fun AddRange(collectors: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_13(ptr, collectors))
    fun AddRange(collectors: CValuesRef<*>?): Int = memScoped { AddRange(collectors?.getPointer(this)) }
    fun CreateDataCollectorFromXml(bstrXml: CPointer<*>?, pValidation: CPointer<*>?, pCollector: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_14(ptr, bstrXml, pValidation, pCollector))
    fun CreateDataCollectorFromXml(bstrXml: CValuesRef<*>?, pValidation: CValuesRef<*>?, pCollector: CValuesRef<*>?): Int = memScoped { CreateDataCollectorFromXml(bstrXml?.getPointer(this), pValidation?.getPointer(this), pCollector?.getPointer(this)) }
    fun CreateDataCollector(Type: Int, Collector: CPointer<*>?): Int = checkHresult(abiIDataCollectorCollection_15(ptr, Type, Collector))
    fun CreateDataCollector(Type: Int, Collector: CValuesRef<*>?): Int = memScoped { CreateDataCollector(Type, Collector?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837502u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IDataCollectorCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(retVal: COpaquePointer?): Int
    fun get__NewEnum(retVal: COpaquePointer?): Int
    fun Add(collector: COpaquePointer?): Int
    fun Clear(): Int
    fun AddRange(collectors: COpaquePointer?): Int
    fun CreateDataCollectorFromXml(bstrXml: COpaquePointer?, pValidation: COpaquePointer?, pCollector: COpaquePointer?): Int
    fun CreateDataCollector(Type: Int, Collector: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837502u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837502u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).Add(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).AddRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).CreateDataCollectorFromXml(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorCollectionImpl).CreateDataCollector(a0, a1) } },
            ))
        }
    }
}

private fun abiIDataCollectorSet_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_25(self: COpaquePointer?, a0: Short): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_27(self: COpaquePointer?, a0: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_29(self: COpaquePointer?, a0: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_31(self: COpaquePointer?, a0: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataCollectorSet_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_43(self: COpaquePointer?, a0: Short): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_50(self: COpaquePointer?, a0: Short): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_56(self: COpaquePointer?, a0: Short): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSet_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataCollectorSet_59(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataCollectorSet_60(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIDataCollectorSet_61(self: COpaquePointer?): Int = method(self, 61).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDataCollectorSet_62(self: COpaquePointer?, a0: Short): Int = method(self, 62).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_63(self: COpaquePointer?, a0: Short): Int = method(self, 63).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataCollectorSet_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataCollectorSet_65(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataCollectorSet_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDataCollectorSet(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DataCollectors(collectors: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_7(ptr, collectors))
    fun get_DataCollectors(collectors: CValuesRef<*>?): Int = memScoped { get_DataCollectors(collectors?.getPointer(this)) }
    fun get_Duration(seconds: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_8(ptr, seconds))
    fun get_Duration(seconds: CValuesRef<*>?): Int = memScoped { get_Duration(seconds?.getPointer(this)) }
    fun put_Duration(seconds: UInt): Int = checkHresult(abiIDataCollectorSet_9(ptr, seconds))
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_10(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun put_Description(description: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_11(ptr, description))
    fun put_Description(description: CValuesRef<*>?): Int = memScoped { put_Description(description?.getPointer(this)) }
    fun get_DescriptionUnresolved(Descr: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_12(ptr, Descr))
    fun get_DescriptionUnresolved(Descr: CValuesRef<*>?): Int = memScoped { get_DescriptionUnresolved(Descr?.getPointer(this)) }
    fun get_DisplayName(DisplayName: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_13(ptr, DisplayName))
    fun get_DisplayName(DisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(DisplayName?.getPointer(this)) }
    fun put_DisplayName(DisplayName: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_14(ptr, DisplayName))
    fun put_DisplayName(DisplayName: CValuesRef<*>?): Int = memScoped { put_DisplayName(DisplayName?.getPointer(this)) }
    fun get_DisplayNameUnresolved(name: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_15(ptr, name))
    fun get_DisplayNameUnresolved(name: CValuesRef<*>?): Int = memScoped { get_DisplayNameUnresolved(name?.getPointer(this)) }
    fun get_Keywords(keywords: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_16(ptr, keywords))
    fun get_Keywords(keywords: CValuesRef<*>?): Int = memScoped { get_Keywords(keywords?.getPointer(this)) }
    fun put_Keywords(keywords: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_17(ptr, keywords))
    fun put_Keywords(keywords: CValuesRef<*>?): Int = memScoped { put_Keywords(keywords?.getPointer(this)) }
    fun get_LatestOutputLocation(path: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_18(ptr, path))
    fun get_LatestOutputLocation(path: CValuesRef<*>?): Int = memScoped { get_LatestOutputLocation(path?.getPointer(this)) }
    fun put_LatestOutputLocation(path: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_19(ptr, path))
    fun put_LatestOutputLocation(path: CValuesRef<*>?): Int = memScoped { put_LatestOutputLocation(path?.getPointer(this)) }
    fun get_Name(name: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_20(ptr, name))
    fun get_Name(name: CValuesRef<*>?): Int = memScoped { get_Name(name?.getPointer(this)) }
    fun get_OutputLocation(path: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_21(ptr, path))
    fun get_OutputLocation(path: CValuesRef<*>?): Int = memScoped { get_OutputLocation(path?.getPointer(this)) }
    fun get_RootPath(folder: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_22(ptr, folder))
    fun get_RootPath(folder: CValuesRef<*>?): Int = memScoped { get_RootPath(folder?.getPointer(this)) }
    fun put_RootPath(folder: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_23(ptr, folder))
    fun put_RootPath(folder: CValuesRef<*>?): Int = memScoped { put_RootPath(folder?.getPointer(this)) }
    fun get_Segment(segment: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_24(ptr, segment))
    fun get_Segment(segment: CValuesRef<*>?): Int = memScoped { get_Segment(segment?.getPointer(this)) }
    fun put_Segment(segment: Short): Int = checkHresult(abiIDataCollectorSet_25(ptr, segment))
    fun get_SegmentMaxDuration(seconds: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_26(ptr, seconds))
    fun get_SegmentMaxDuration(seconds: CValuesRef<*>?): Int = memScoped { get_SegmentMaxDuration(seconds?.getPointer(this)) }
    fun put_SegmentMaxDuration(seconds: UInt): Int = checkHresult(abiIDataCollectorSet_27(ptr, seconds))
    fun get_SegmentMaxSize(size: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_28(ptr, size))
    fun get_SegmentMaxSize(size: CValuesRef<*>?): Int = memScoped { get_SegmentMaxSize(size?.getPointer(this)) }
    fun put_SegmentMaxSize(size: UInt): Int = checkHresult(abiIDataCollectorSet_29(ptr, size))
    fun get_SerialNumber(index: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_30(ptr, index))
    fun get_SerialNumber(index: CValuesRef<*>?): Int = memScoped { get_SerialNumber(index?.getPointer(this)) }
    fun put_SerialNumber(index: UInt): Int = checkHresult(abiIDataCollectorSet_31(ptr, index))
    fun get_Server(server: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_32(ptr, server))
    fun get_Server(server: CValuesRef<*>?): Int = memScoped { get_Server(server?.getPointer(this)) }
    fun get_Status(status: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_33(ptr, status))
    fun get_Status(status: CValuesRef<*>?): Int = memScoped { get_Status(status?.getPointer(this)) }
    fun get_Subdirectory(folder: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_34(ptr, folder))
    fun get_Subdirectory(folder: CValuesRef<*>?): Int = memScoped { get_Subdirectory(folder?.getPointer(this)) }
    fun put_Subdirectory(folder: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_35(ptr, folder))
    fun put_Subdirectory(folder: CValuesRef<*>?): Int = memScoped { put_Subdirectory(folder?.getPointer(this)) }
    fun get_SubdirectoryFormat(format: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_36(ptr, format))
    fun get_SubdirectoryFormat(format: CValuesRef<*>?): Int = memScoped { get_SubdirectoryFormat(format?.getPointer(this)) }
    fun put_SubdirectoryFormat(format: Int): Int = checkHresult(abiIDataCollectorSet_37(ptr, format))
    fun get_SubdirectoryFormatPattern(pattern: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_38(ptr, pattern))
    fun get_SubdirectoryFormatPattern(pattern: CValuesRef<*>?): Int = memScoped { get_SubdirectoryFormatPattern(pattern?.getPointer(this)) }
    fun put_SubdirectoryFormatPattern(pattern: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_39(ptr, pattern))
    fun put_SubdirectoryFormatPattern(pattern: CValuesRef<*>?): Int = memScoped { put_SubdirectoryFormatPattern(pattern?.getPointer(this)) }
    fun get_Task(task: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_40(ptr, task))
    fun get_Task(task: CValuesRef<*>?): Int = memScoped { get_Task(task?.getPointer(this)) }
    fun put_Task(task: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_41(ptr, task))
    fun put_Task(task: CValuesRef<*>?): Int = memScoped { put_Task(task?.getPointer(this)) }
    fun get_TaskRunAsSelf(RunAsSelf: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_42(ptr, RunAsSelf))
    fun get_TaskRunAsSelf(RunAsSelf: CValuesRef<*>?): Int = memScoped { get_TaskRunAsSelf(RunAsSelf?.getPointer(this)) }
    fun put_TaskRunAsSelf(RunAsSelf: Short): Int = checkHresult(abiIDataCollectorSet_43(ptr, RunAsSelf))
    fun get_TaskArguments(task: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_44(ptr, task))
    fun get_TaskArguments(task: CValuesRef<*>?): Int = memScoped { get_TaskArguments(task?.getPointer(this)) }
    fun put_TaskArguments(task: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_45(ptr, task))
    fun put_TaskArguments(task: CValuesRef<*>?): Int = memScoped { put_TaskArguments(task?.getPointer(this)) }
    fun get_TaskUserTextArguments(UserText: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_46(ptr, UserText))
    fun get_TaskUserTextArguments(UserText: CValuesRef<*>?): Int = memScoped { get_TaskUserTextArguments(UserText?.getPointer(this)) }
    fun put_TaskUserTextArguments(UserText: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_47(ptr, UserText))
    fun put_TaskUserTextArguments(UserText: CValuesRef<*>?): Int = memScoped { put_TaskUserTextArguments(UserText?.getPointer(this)) }
    fun get_Schedules(ppSchedules: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_48(ptr, ppSchedules))
    fun get_Schedules(ppSchedules: CValuesRef<*>?): Int = memScoped { get_Schedules(ppSchedules?.getPointer(this)) }
    fun get_SchedulesEnabled(enabled: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_49(ptr, enabled))
    fun get_SchedulesEnabled(enabled: CValuesRef<*>?): Int = memScoped { get_SchedulesEnabled(enabled?.getPointer(this)) }
    fun put_SchedulesEnabled(enabled: Short): Int = checkHresult(abiIDataCollectorSet_50(ptr, enabled))
    fun get_UserAccount(user: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_51(ptr, user))
    fun get_UserAccount(user: CValuesRef<*>?): Int = memScoped { get_UserAccount(user?.getPointer(this)) }
    fun get_Xml(xml: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_52(ptr, xml))
    fun get_Xml(xml: CValuesRef<*>?): Int = memScoped { get_Xml(xml?.getPointer(this)) }
    fun get_Security(pbstrSecurity: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_53(ptr, pbstrSecurity))
    fun get_Security(pbstrSecurity: CValuesRef<*>?): Int = memScoped { get_Security(pbstrSecurity?.getPointer(this)) }
    fun put_Security(bstrSecurity: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_54(ptr, bstrSecurity))
    fun put_Security(bstrSecurity: CValuesRef<*>?): Int = memScoped { put_Security(bstrSecurity?.getPointer(this)) }
    fun get_StopOnCompletion(Stop: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_55(ptr, Stop))
    fun get_StopOnCompletion(Stop: CValuesRef<*>?): Int = memScoped { get_StopOnCompletion(Stop?.getPointer(this)) }
    fun put_StopOnCompletion(Stop: Short): Int = checkHresult(abiIDataCollectorSet_56(ptr, Stop))
    fun get_DataManager(DataManager: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_57(ptr, DataManager))
    fun get_DataManager(DataManager: CValuesRef<*>?): Int = memScoped { get_DataManager(DataManager?.getPointer(this)) }
    fun SetCredentials(user: CPointer<*>?, password: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_58(ptr, user, password))
    fun SetCredentials(user: CValuesRef<*>?, password: CValuesRef<*>?): Int = memScoped { SetCredentials(user?.getPointer(this), password?.getPointer(this)) }
    fun Query(name: CPointer<*>?, server: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_59(ptr, name, server))
    fun Query(name: CValuesRef<*>?, server: CValuesRef<*>?): Int = memScoped { Query(name?.getPointer(this), server?.getPointer(this)) }
    fun Commit(name: CPointer<*>?, server: CPointer<*>?, mode: Int, validation: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_60(ptr, name, server, mode, validation))
    fun Commit(name: CValuesRef<*>?, server: CValuesRef<*>?, mode: Int, validation: CValuesRef<*>?): Int = memScoped { Commit(name?.getPointer(this), server?.getPointer(this), mode, validation?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIDataCollectorSet_61(ptr))
    fun Start(Synchronous: Short): Int = checkHresult(abiIDataCollectorSet_62(ptr, Synchronous))
    fun Stop(Synchronous: Short): Int = checkHresult(abiIDataCollectorSet_63(ptr, Synchronous))
    fun SetXml(xml: CPointer<*>?, validation: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_64(ptr, xml, validation))
    fun SetXml(xml: CValuesRef<*>?, validation: CValuesRef<*>?): Int = memScoped { SetXml(xml?.getPointer(this), validation?.getPointer(this)) }
    fun SetValue(key: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_65(ptr, key, value0))
    fun SetValue(key: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetValue(key?.getPointer(this), value0?.getPointer(this)) }
    fun GetValue(key: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIDataCollectorSet_66(ptr, key, value0))
    fun GetValue(key: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetValue(key?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837520u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IDataCollectorSetImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DataCollectors(collectors: COpaquePointer?): Int
    fun get_Duration(seconds: COpaquePointer?): Int
    fun put_Duration(seconds: UInt): Int
    fun get_Description(description: COpaquePointer?): Int
    fun put_Description(description: COpaquePointer?): Int
    fun get_DescriptionUnresolved(Descr: COpaquePointer?): Int
    fun get_DisplayName(DisplayName: COpaquePointer?): Int
    fun put_DisplayName(DisplayName: COpaquePointer?): Int
    fun get_DisplayNameUnresolved(name: COpaquePointer?): Int
    fun get_Keywords(keywords: COpaquePointer?): Int
    fun put_Keywords(keywords: COpaquePointer?): Int
    fun get_LatestOutputLocation(path: COpaquePointer?): Int
    fun put_LatestOutputLocation(path: COpaquePointer?): Int
    fun get_Name(name: COpaquePointer?): Int
    fun get_OutputLocation(path: COpaquePointer?): Int
    fun get_RootPath(folder: COpaquePointer?): Int
    fun put_RootPath(folder: COpaquePointer?): Int
    fun get_Segment(segment: COpaquePointer?): Int
    fun put_Segment(segment: Short): Int
    fun get_SegmentMaxDuration(seconds: COpaquePointer?): Int
    fun put_SegmentMaxDuration(seconds: UInt): Int
    fun get_SegmentMaxSize(size: COpaquePointer?): Int
    fun put_SegmentMaxSize(size: UInt): Int
    fun get_SerialNumber(index: COpaquePointer?): Int
    fun put_SerialNumber(index: UInt): Int
    fun get_Server(server: COpaquePointer?): Int
    fun get_Status(status: COpaquePointer?): Int
    fun get_Subdirectory(folder: COpaquePointer?): Int
    fun put_Subdirectory(folder: COpaquePointer?): Int
    fun get_SubdirectoryFormat(format: COpaquePointer?): Int
    fun put_SubdirectoryFormat(format: Int): Int
    fun get_SubdirectoryFormatPattern(pattern: COpaquePointer?): Int
    fun put_SubdirectoryFormatPattern(pattern: COpaquePointer?): Int
    fun get_Task(task: COpaquePointer?): Int
    fun put_Task(task: COpaquePointer?): Int
    fun get_TaskRunAsSelf(RunAsSelf: COpaquePointer?): Int
    fun put_TaskRunAsSelf(RunAsSelf: Short): Int
    fun get_TaskArguments(task: COpaquePointer?): Int
    fun put_TaskArguments(task: COpaquePointer?): Int
    fun get_TaskUserTextArguments(UserText: COpaquePointer?): Int
    fun put_TaskUserTextArguments(UserText: COpaquePointer?): Int
    fun get_Schedules(ppSchedules: COpaquePointer?): Int
    fun get_SchedulesEnabled(enabled: COpaquePointer?): Int
    fun put_SchedulesEnabled(enabled: Short): Int
    fun get_UserAccount(user: COpaquePointer?): Int
    fun get_Xml(xml: COpaquePointer?): Int
    fun get_Security(pbstrSecurity: COpaquePointer?): Int
    fun put_Security(bstrSecurity: COpaquePointer?): Int
    fun get_StopOnCompletion(Stop: COpaquePointer?): Int
    fun put_StopOnCompletion(Stop: Short): Int
    fun get_DataManager(DataManager: COpaquePointer?): Int
    fun SetCredentials(user: COpaquePointer?, password: COpaquePointer?): Int
    fun Query(name: COpaquePointer?, server: COpaquePointer?): Int
    fun Commit(name: COpaquePointer?, server: COpaquePointer?, mode: Int, validation: COpaquePointer?): Int
    fun Delete(): Int
    fun Start(Synchronous: Short): Int
    fun Stop(Synchronous: Short): Int
    fun SetXml(xml: COpaquePointer?, validation: COpaquePointer?): Int
    fun SetValue(key: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetValue(key: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837520u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837520u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_DataCollectors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataCollectorSetImpl).put_Duration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_DescriptionUnresolved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_DisplayNameUnresolved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Keywords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_Keywords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_RootPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_RootPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Segment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorSetImpl).put_Segment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_SegmentMaxDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataCollectorSetImpl).put_SegmentMaxDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_SegmentMaxSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataCollectorSetImpl).put_SegmentMaxSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_SerialNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataCollectorSetImpl).put_SerialNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Server(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Subdirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_Subdirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_SubdirectoryFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDataCollectorSetImpl).put_SubdirectoryFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_SubdirectoryFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_SubdirectoryFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_Task(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_TaskRunAsSelf(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorSetImpl).put_TaskRunAsSelf(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_TaskArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_TaskArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_TaskUserTextArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_TaskUserTextArguments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Schedules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_SchedulesEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorSetImpl).put_SchedulesEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_UserAccount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_Security(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).put_Security(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_StopOnCompletion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorSetImpl).put_StopOnCompletion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).get_DataManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).SetCredentials(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).Query(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).Commit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorSetImpl).Start(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataCollectorSetImpl).Stop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).SetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetImpl).GetValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIDataCollectorSetCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSetCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIDataCollectorSetCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSetCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSetCollection_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIDataCollectorSetCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDataCollectorSetCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataCollectorSetCollection_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDataCollectorSetCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(retVal: CPointer<*>?): Int = checkHresult(abiIDataCollectorSetCollection_7(ptr, retVal))
    fun get_Count(retVal: CValuesRef<*>?): Int = memScoped { get_Count(retVal?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, set: CPointer<*>?): Int = checkHresult(abiIDataCollectorSetCollection_8(ptr, index, set))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, set: CValuesRef<*>?): Int = memScoped { get_Item(index, set?.getPointer(this)) }
    fun get__NewEnum(retVal: CPointer<*>?): Int = checkHresult(abiIDataCollectorSetCollection_9(ptr, retVal))
    fun get__NewEnum(retVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(retVal?.getPointer(this)) }
    fun Add(set: CPointer<*>?): Int = checkHresult(abiIDataCollectorSetCollection_10(ptr, set))
    fun Add(set: CValuesRef<*>?): Int = memScoped { Add(set?.getPointer(this)) }
    fun Remove(set: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIDataCollectorSetCollection_11(ptr, set))
    fun Clear(): Int = checkHresult(abiIDataCollectorSetCollection_12(ptr))
    fun AddRange(sets: CPointer<*>?): Int = checkHresult(abiIDataCollectorSetCollection_13(ptr, sets))
    fun AddRange(sets: CValuesRef<*>?): Int = memScoped { AddRange(sets?.getPointer(this)) }
    fun GetDataCollectorSets(server: CPointer<*>?, filter: CPointer<*>?): Int = checkHresult(abiIDataCollectorSetCollection_14(ptr, server, filter))
    fun GetDataCollectorSets(server: CValuesRef<*>?, filter: CValuesRef<*>?): Int = memScoped { GetDataCollectorSets(server?.getPointer(this), filter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837524u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IDataCollectorSetCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(retVal: COpaquePointer?): Int
    fun get__NewEnum(retVal: COpaquePointer?): Int
    fun Add(set: COpaquePointer?): Int
    fun Clear(): Int
    fun AddRange(sets: COpaquePointer?): Int
    fun GetDataCollectorSets(server: COpaquePointer?, filter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837524u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837524u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).Add(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).AddRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataCollectorSetCollectionImpl).GetDataCollectorSets(a0, a1) } },
            ))
        }
    }
}

private fun abiIDataManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_8(self: COpaquePointer?, a0: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDataManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDataManager_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataManager_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDataManager_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDataManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Enabled(pfEnabled: CPointer<*>?): Int = checkHresult(abiIDataManager_7(ptr, pfEnabled))
    fun get_Enabled(pfEnabled: CValuesRef<*>?): Int = memScoped { get_Enabled(pfEnabled?.getPointer(this)) }
    fun put_Enabled(fEnabled: Short): Int = checkHresult(abiIDataManager_8(ptr, fEnabled))
    fun get_CheckBeforeRunning(pfCheck: CPointer<*>?): Int = checkHresult(abiIDataManager_9(ptr, pfCheck))
    fun get_CheckBeforeRunning(pfCheck: CValuesRef<*>?): Int = memScoped { get_CheckBeforeRunning(pfCheck?.getPointer(this)) }
    fun put_CheckBeforeRunning(fCheck: Short): Int = checkHresult(abiIDataManager_10(ptr, fCheck))
    fun get_MinFreeDisk(MinFreeDisk: CPointer<*>?): Int = checkHresult(abiIDataManager_11(ptr, MinFreeDisk))
    fun get_MinFreeDisk(MinFreeDisk: CValuesRef<*>?): Int = memScoped { get_MinFreeDisk(MinFreeDisk?.getPointer(this)) }
    fun put_MinFreeDisk(MinFreeDisk: UInt): Int = checkHresult(abiIDataManager_12(ptr, MinFreeDisk))
    fun get_MaxSize(pulMaxSize: CPointer<*>?): Int = checkHresult(abiIDataManager_13(ptr, pulMaxSize))
    fun get_MaxSize(pulMaxSize: CValuesRef<*>?): Int = memScoped { get_MaxSize(pulMaxSize?.getPointer(this)) }
    fun put_MaxSize(ulMaxSize: UInt): Int = checkHresult(abiIDataManager_14(ptr, ulMaxSize))
    fun get_MaxFolderCount(pulMaxFolderCount: CPointer<*>?): Int = checkHresult(abiIDataManager_15(ptr, pulMaxFolderCount))
    fun get_MaxFolderCount(pulMaxFolderCount: CValuesRef<*>?): Int = memScoped { get_MaxFolderCount(pulMaxFolderCount?.getPointer(this)) }
    fun put_MaxFolderCount(ulMaxFolderCount: UInt): Int = checkHresult(abiIDataManager_16(ptr, ulMaxFolderCount))
    fun get_ResourcePolicy(pPolicy: CPointer<*>?): Int = checkHresult(abiIDataManager_17(ptr, pPolicy))
    fun get_ResourcePolicy(pPolicy: CValuesRef<*>?): Int = memScoped { get_ResourcePolicy(pPolicy?.getPointer(this)) }
    fun put_ResourcePolicy(Policy: Int): Int = checkHresult(abiIDataManager_18(ptr, Policy))
    fun get_FolderActions(Actions: CPointer<*>?): Int = checkHresult(abiIDataManager_19(ptr, Actions))
    fun get_FolderActions(Actions: CValuesRef<*>?): Int = memScoped { get_FolderActions(Actions?.getPointer(this)) }
    fun get_ReportSchema(ReportSchema: CPointer<*>?): Int = checkHresult(abiIDataManager_20(ptr, ReportSchema))
    fun get_ReportSchema(ReportSchema: CValuesRef<*>?): Int = memScoped { get_ReportSchema(ReportSchema?.getPointer(this)) }
    fun put_ReportSchema(ReportSchema: CPointer<*>?): Int = checkHresult(abiIDataManager_21(ptr, ReportSchema))
    fun put_ReportSchema(ReportSchema: CValuesRef<*>?): Int = memScoped { put_ReportSchema(ReportSchema?.getPointer(this)) }
    fun get_ReportFileName(pbstrFilename: CPointer<*>?): Int = checkHresult(abiIDataManager_22(ptr, pbstrFilename))
    fun get_ReportFileName(pbstrFilename: CValuesRef<*>?): Int = memScoped { get_ReportFileName(pbstrFilename?.getPointer(this)) }
    fun put_ReportFileName(pbstrFilename: CPointer<*>?): Int = checkHresult(abiIDataManager_23(ptr, pbstrFilename))
    fun put_ReportFileName(pbstrFilename: CValuesRef<*>?): Int = memScoped { put_ReportFileName(pbstrFilename?.getPointer(this)) }
    fun get_RuleTargetFileName(Filename: CPointer<*>?): Int = checkHresult(abiIDataManager_24(ptr, Filename))
    fun get_RuleTargetFileName(Filename: CValuesRef<*>?): Int = memScoped { get_RuleTargetFileName(Filename?.getPointer(this)) }
    fun put_RuleTargetFileName(Filename: CPointer<*>?): Int = checkHresult(abiIDataManager_25(ptr, Filename))
    fun put_RuleTargetFileName(Filename: CValuesRef<*>?): Int = memScoped { put_RuleTargetFileName(Filename?.getPointer(this)) }
    fun get_EventsFileName(pbstrFilename: CPointer<*>?): Int = checkHresult(abiIDataManager_26(ptr, pbstrFilename))
    fun get_EventsFileName(pbstrFilename: CValuesRef<*>?): Int = memScoped { get_EventsFileName(pbstrFilename?.getPointer(this)) }
    fun put_EventsFileName(pbstrFilename: CPointer<*>?): Int = checkHresult(abiIDataManager_27(ptr, pbstrFilename))
    fun put_EventsFileName(pbstrFilename: CValuesRef<*>?): Int = memScoped { put_EventsFileName(pbstrFilename?.getPointer(this)) }
    fun get_Rules(pbstrXml: CPointer<*>?): Int = checkHresult(abiIDataManager_28(ptr, pbstrXml))
    fun get_Rules(pbstrXml: CValuesRef<*>?): Int = memScoped { get_Rules(pbstrXml?.getPointer(this)) }
    fun put_Rules(bstrXml: CPointer<*>?): Int = checkHresult(abiIDataManager_29(ptr, bstrXml))
    fun put_Rules(bstrXml: CValuesRef<*>?): Int = memScoped { put_Rules(bstrXml?.getPointer(this)) }
    fun Run(Steps: Int, bstrFolder: CPointer<*>?, Errors: CPointer<*>?): Int = checkHresult(abiIDataManager_30(ptr, Steps, bstrFolder, Errors))
    fun Run(Steps: Int, bstrFolder: CValuesRef<*>?, Errors: CValuesRef<*>?): Int = memScoped { Run(Steps, bstrFolder?.getPointer(this), Errors?.getPointer(this)) }
    fun Extract(CabFilename: CPointer<*>?, DestinationPath: CPointer<*>?): Int = checkHresult(abiIDataManager_31(ptr, CabFilename, DestinationPath))
    fun Extract(CabFilename: CValuesRef<*>?, DestinationPath: CValuesRef<*>?): Int = memScoped { Extract(CabFilename?.getPointer(this), DestinationPath?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837541u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IDataManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Enabled(pfEnabled: COpaquePointer?): Int
    fun put_Enabled(fEnabled: Short): Int
    fun get_CheckBeforeRunning(pfCheck: COpaquePointer?): Int
    fun put_CheckBeforeRunning(fCheck: Short): Int
    fun get_MinFreeDisk(MinFreeDisk: COpaquePointer?): Int
    fun put_MinFreeDisk(MinFreeDisk: UInt): Int
    fun get_MaxSize(pulMaxSize: COpaquePointer?): Int
    fun put_MaxSize(ulMaxSize: UInt): Int
    fun get_MaxFolderCount(pulMaxFolderCount: COpaquePointer?): Int
    fun put_MaxFolderCount(ulMaxFolderCount: UInt): Int
    fun get_ResourcePolicy(pPolicy: COpaquePointer?): Int
    fun put_ResourcePolicy(Policy: Int): Int
    fun get_FolderActions(Actions: COpaquePointer?): Int
    fun get_ReportSchema(ReportSchema: COpaquePointer?): Int
    fun put_ReportSchema(ReportSchema: COpaquePointer?): Int
    fun get_ReportFileName(pbstrFilename: COpaquePointer?): Int
    fun put_ReportFileName(pbstrFilename: COpaquePointer?): Int
    fun get_RuleTargetFileName(Filename: COpaquePointer?): Int
    fun put_RuleTargetFileName(Filename: COpaquePointer?): Int
    fun get_EventsFileName(pbstrFilename: COpaquePointer?): Int
    fun put_EventsFileName(pbstrFilename: COpaquePointer?): Int
    fun get_Rules(pbstrXml: COpaquePointer?): Int
    fun put_Rules(bstrXml: COpaquePointer?): Int
    fun Run(Steps: Int, bstrFolder: COpaquePointer?, Errors: COpaquePointer?): Int
    fun Extract(CabFilename: COpaquePointer?, DestinationPath: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837541u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837541u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataManagerImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_CheckBeforeRunning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IDataManagerImpl).put_CheckBeforeRunning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_MinFreeDisk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataManagerImpl).put_MinFreeDisk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_MaxSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataManagerImpl).put_MaxSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_MaxFolderCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDataManagerImpl).put_MaxFolderCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_ResourcePolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDataManagerImpl).put_ResourcePolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_FolderActions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_ReportSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).put_ReportSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_ReportFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).put_ReportFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_RuleTargetFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).put_RuleTargetFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_EventsFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).put_EventsFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).get_Rules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).put_Rules(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).Run(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDataManagerImpl).Extract(a0, a1) } },
            ))
        }
    }
}

private fun abiIFolderAction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderAction_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFolderAction_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderAction_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFolderAction_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderAction_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFolderAction_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderAction_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFolderAction(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Age(pulAge: CPointer<*>?): Int = checkHresult(abiIFolderAction_7(ptr, pulAge))
    fun get_Age(pulAge: CValuesRef<*>?): Int = memScoped { get_Age(pulAge?.getPointer(this)) }
    fun put_Age(ulAge: UInt): Int = checkHresult(abiIFolderAction_8(ptr, ulAge))
    fun get_Size(pulAge: CPointer<*>?): Int = checkHresult(abiIFolderAction_9(ptr, pulAge))
    fun get_Size(pulAge: CValuesRef<*>?): Int = memScoped { get_Size(pulAge?.getPointer(this)) }
    fun put_Size(ulAge: UInt): Int = checkHresult(abiIFolderAction_10(ptr, ulAge))
    fun get_Actions(Steps: CPointer<*>?): Int = checkHresult(abiIFolderAction_11(ptr, Steps))
    fun get_Actions(Steps: CValuesRef<*>?): Int = memScoped { get_Actions(Steps?.getPointer(this)) }
    fun put_Actions(Steps: Int): Int = checkHresult(abiIFolderAction_12(ptr, Steps))
    fun get_SendCabTo(pbstrDestination: CPointer<*>?): Int = checkHresult(abiIFolderAction_13(ptr, pbstrDestination))
    fun get_SendCabTo(pbstrDestination: CValuesRef<*>?): Int = memScoped { get_SendCabTo(pbstrDestination?.getPointer(this)) }
    fun put_SendCabTo(bstrDestination: CPointer<*>?): Int = checkHresult(abiIFolderAction_14(ptr, bstrDestination))
    fun put_SendCabTo(bstrDestination: CValuesRef<*>?): Int = memScoped { put_SendCabTo(bstrDestination?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837543u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IFolderActionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Age(pulAge: COpaquePointer?): Int
    fun put_Age(ulAge: UInt): Int
    fun get_Size(pulAge: COpaquePointer?): Int
    fun put_Size(ulAge: UInt): Int
    fun get_Actions(Steps: COpaquePointer?): Int
    fun put_Actions(Steps: Int): Int
    fun get_SendCabTo(pbstrDestination: COpaquePointer?): Int
    fun put_SendCabTo(bstrDestination: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837543u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837543u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).get_Age(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IFolderActionImpl).put_Age(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).get_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IFolderActionImpl).put_Size(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).get_Actions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFolderActionImpl).put_Actions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).get_SendCabTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionImpl).put_SendCabTo(a0) } },
            ))
        }
    }
}

private fun abiIFolderActionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderActionCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIFolderActionCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderActionCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderActionCollection_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIFolderActionCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFolderActionCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFolderActionCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFolderActionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiIFolderActionCollection_7(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get_Item(Index: CValue<windows.win32.system.variant.VARIANT>, Action: CPointer<*>?): Int = checkHresult(abiIFolderActionCollection_8(ptr, Index, Action))
    fun get_Item(Index: CValue<windows.win32.system.variant.VARIANT>, Action: CValuesRef<*>?): Int = memScoped { get_Item(Index, Action?.getPointer(this)) }
    fun get__NewEnum(Enum: CPointer<*>?): Int = checkHresult(abiIFolderActionCollection_9(ptr, Enum))
    fun get__NewEnum(Enum: CValuesRef<*>?): Int = memScoped { get__NewEnum(Enum?.getPointer(this)) }
    fun Add(Action: CPointer<*>?): Int = checkHresult(abiIFolderActionCollection_10(ptr, Action))
    fun Add(Action: CValuesRef<*>?): Int = memScoped { Add(Action?.getPointer(this)) }
    fun Remove(Index: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIFolderActionCollection_11(ptr, Index))
    fun Clear(): Int = checkHresult(abiIFolderActionCollection_12(ptr))
    fun AddRange(Actions: CPointer<*>?): Int = checkHresult(abiIFolderActionCollection_13(ptr, Actions))
    fun AddRange(Actions: CValuesRef<*>?): Int = memScoped { AddRange(Actions?.getPointer(this)) }
    fun CreateFolderAction(FolderAction: CPointer<*>?): Int = checkHresult(abiIFolderActionCollection_14(ptr, FolderAction))
    fun CreateFolderAction(FolderAction: CValuesRef<*>?): Int = memScoped { CreateFolderAction(FolderAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837544u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IFolderActionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(Enum: COpaquePointer?): Int
    fun Add(Action: COpaquePointer?): Int
    fun Clear(): Int
    fun AddRange(Actions: COpaquePointer?): Int
    fun CreateFolderAction(FolderAction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837544u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837544u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).Add(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).AddRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFolderActionCollectionImpl).CreateFolderAction(a0) } },
            ))
        }
    }
}

private fun abiILogFileItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILogFileItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Path(pstrValue: CPointer<*>?): Int = checkHresult(abiILogFileItem_3(ptr, pstrValue))
    fun get_Path(pstrValue: CValuesRef<*>?): Int = memScoped { get_Path(pstrValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b518ddu, 0x5c7u, 0x418au, 0x89e64f9ce8c6841euL)
    }
}

interface ILogFileItemImpl {
    fun get_Path(pstrValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b518ddu, 0x5c7u, 0x418au, 0x89e64f9ce8c6841euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6b518ddu, 0x5c7u, 0x418au, 0x89e64f9ce8c6841euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogFileItemImpl).get_Path(a0) } },
            ))
        }
    }
}

private fun abiILogFiles_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILogFiles_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILogFiles_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiILogFiles_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILogFiles_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class ILogFiles(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pLong: CPointer<*>?): Int = checkHresult(abiILogFiles_7(ptr, pLong))
    fun get_Count(pLong: CValuesRef<*>?): Int = memScoped { get_Count(pLong?.getPointer(this)) }
    fun get__NewEnum(ppIunk: CPointer<*>?): Int = checkHresult(abiILogFiles_8(ptr, ppIunk))
    fun get__NewEnum(ppIunk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppIunk?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppI: CPointer<*>?): Int = checkHresult(abiILogFiles_9(ptr, index, ppI))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppI: CValuesRef<*>?): Int = memScoped { get_Item(index, ppI?.getPointer(this)) }
    fun Add(pathname: CPointer<*>?, ppI: CPointer<*>?): Int = checkHresult(abiILogFiles_10(ptr, pathname, ppI))
    fun Add(pathname: CValuesRef<*>?, ppI: CValuesRef<*>?): Int = memScoped { Add(pathname?.getPointer(this), ppI?.getPointer(this)) }
    fun Remove(index: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiILogFiles_11(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a2a97e6u, 0x6851u, 0x41eau, 0x87ad2a8225335865uL)
    }
}

interface ILogFilesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pLong: COpaquePointer?): Int
    fun get__NewEnum(ppIunk: COpaquePointer?): Int
    fun Add(pathname: COpaquePointer?, ppI: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a2a97e6u, 0x6851u, 0x41eau, 0x87ad2a8225335865uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a2a97e6u, 0x6851u, 0x41eau, 0x87ad2a8225335865uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILogFilesImpl).Add(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIPerformanceCounterDataCollector_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPerformanceCounterDataCollector_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_39(self: COpaquePointer?, a0: UInt): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPerformanceCounterDataCollector_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerformanceCounterDataCollector_41(self: COpaquePointer?, a0: UInt): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPerformanceCounterDataCollector(ptr: COpaquePointer) : IDataCollector(ptr) {
    fun get_DataSourceName(dsn: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_32(ptr, dsn))
    fun get_DataSourceName(dsn: CValuesRef<*>?): Int = memScoped { get_DataSourceName(dsn?.getPointer(this)) }
    fun put_DataSourceName(dsn: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_33(ptr, dsn))
    fun put_DataSourceName(dsn: CValuesRef<*>?): Int = memScoped { put_DataSourceName(dsn?.getPointer(this)) }
    fun get_PerformanceCounters(counters: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_34(ptr, counters))
    fun get_PerformanceCounters(counters: CValuesRef<*>?): Int = memScoped { get_PerformanceCounters(counters?.getPointer(this)) }
    fun put_PerformanceCounters(counters: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_35(ptr, counters))
    fun put_PerformanceCounters(counters: CValuesRef<*>?): Int = memScoped { put_PerformanceCounters(counters?.getPointer(this)) }
    fun get_LogFileFormat(format: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_36(ptr, format))
    fun get_LogFileFormat(format: CValuesRef<*>?): Int = memScoped { get_LogFileFormat(format?.getPointer(this)) }
    fun put_LogFileFormat(format: Int): Int = checkHresult(abiIPerformanceCounterDataCollector_37(ptr, format))
    fun get_SampleInterval(interval: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_38(ptr, interval))
    fun get_SampleInterval(interval: CValuesRef<*>?): Int = memScoped { get_SampleInterval(interval?.getPointer(this)) }
    fun put_SampleInterval(interval: UInt): Int = checkHresult(abiIPerformanceCounterDataCollector_39(ptr, interval))
    fun get_SegmentMaxRecords(records: CPointer<*>?): Int = checkHresult(abiIPerformanceCounterDataCollector_40(ptr, records))
    fun get_SegmentMaxRecords(records: CValuesRef<*>?): Int = memScoped { get_SegmentMaxRecords(records?.getPointer(this)) }
    fun put_SegmentMaxRecords(records: UInt): Int = checkHresult(abiIPerformanceCounterDataCollector_41(ptr, records))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837506u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IPerformanceCounterDataCollectorImpl : IDataCollectorImpl {
    fun get_DataSourceName(dsn: COpaquePointer?): Int
    fun put_DataSourceName(dsn: COpaquePointer?): Int
    fun get_PerformanceCounters(counters: COpaquePointer?): Int
    fun put_PerformanceCounters(counters: COpaquePointer?): Int
    fun get_LogFileFormat(format: COpaquePointer?): Int
    fun put_LogFileFormat(format: Int): Int
    fun get_SampleInterval(interval: COpaquePointer?): Int
    fun put_SampleInterval(interval: UInt): Int
    fun get_SegmentMaxRecords(records: COpaquePointer?): Int
    fun put_SegmentMaxRecords(records: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837506u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837506u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_DataCollectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).CreateOutputLocation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_DataSourceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_DataSourceName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_PerformanceCounters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_PerformanceCounters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_LogFileFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_LogFileFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_SampleInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_SampleInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).get_SegmentMaxRecords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPerformanceCounterDataCollectorImpl).put_SegmentMaxRecords(a0) } },
            ))
        }
    }
}

private fun abiISchedule_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchedule_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISchedule_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchedule_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISchedule_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchedule_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISchedule_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchedule_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ISchedule(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_StartDate(start: CPointer<*>?): Int = checkHresult(abiISchedule_7(ptr, start))
    fun get_StartDate(start: CValuesRef<*>?): Int = memScoped { get_StartDate(start?.getPointer(this)) }
    fun put_StartDate(start: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISchedule_8(ptr, start))
    fun get_EndDate(end: CPointer<*>?): Int = checkHresult(abiISchedule_9(ptr, end))
    fun get_EndDate(end: CValuesRef<*>?): Int = memScoped { get_EndDate(end?.getPointer(this)) }
    fun put_EndDate(end: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISchedule_10(ptr, end))
    fun get_StartTime(start: CPointer<*>?): Int = checkHresult(abiISchedule_11(ptr, start))
    fun get_StartTime(start: CValuesRef<*>?): Int = memScoped { get_StartTime(start?.getPointer(this)) }
    fun put_StartTime(start: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISchedule_12(ptr, start))
    fun get_Days(days: CPointer<*>?): Int = checkHresult(abiISchedule_13(ptr, days))
    fun get_Days(days: CValuesRef<*>?): Int = memScoped { get_Days(days?.getPointer(this)) }
    fun put_Days(days: Int): Int = checkHresult(abiISchedule_14(ptr, days))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383753au, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IScheduleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_StartDate(start: COpaquePointer?): Int
    fun get_EndDate(end: COpaquePointer?): Int
    fun get_StartTime(start: COpaquePointer?): Int
    fun get_Days(days: COpaquePointer?): Int
    fun put_Days(days: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383753au, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x383753au, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).get_StartDate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).get_EndDate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).get_StartTime(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleImpl).get_Days(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IScheduleImpl).put_Days(a0) } },
            ))
        }
    }
}

private fun abiIScheduleCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduleCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIScheduleCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduleCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduleCollection_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIScheduleCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIScheduleCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduleCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IScheduleCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(retVal: CPointer<*>?): Int = checkHresult(abiIScheduleCollection_7(ptr, retVal))
    fun get_Count(retVal: CValuesRef<*>?): Int = memScoped { get_Count(retVal?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppSchedule: CPointer<*>?): Int = checkHresult(abiIScheduleCollection_8(ptr, index, ppSchedule))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppSchedule: CValuesRef<*>?): Int = memScoped { get_Item(index, ppSchedule?.getPointer(this)) }
    fun get__NewEnum(ienum: CPointer<*>?): Int = checkHresult(abiIScheduleCollection_9(ptr, ienum))
    fun get__NewEnum(ienum: CValuesRef<*>?): Int = memScoped { get__NewEnum(ienum?.getPointer(this)) }
    fun Add(pSchedule: CPointer<*>?): Int = checkHresult(abiIScheduleCollection_10(ptr, pSchedule))
    fun Add(pSchedule: CValuesRef<*>?): Int = memScoped { Add(pSchedule?.getPointer(this)) }
    fun Remove(vSchedule: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIScheduleCollection_11(ptr, vSchedule))
    fun Clear(): Int = checkHresult(abiIScheduleCollection_12(ptr))
    fun AddRange(pSchedules: CPointer<*>?): Int = checkHresult(abiIScheduleCollection_13(ptr, pSchedules))
    fun AddRange(pSchedules: CValuesRef<*>?): Int = memScoped { AddRange(pSchedules?.getPointer(this)) }
    fun CreateSchedule(Schedule: CPointer<*>?): Int = checkHresult(abiIScheduleCollection_14(ptr, Schedule))
    fun CreateSchedule(Schedule: CValuesRef<*>?): Int = memScoped { CreateSchedule(Schedule?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383753du, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IScheduleCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(retVal: COpaquePointer?): Int
    fun get__NewEnum(ienum: COpaquePointer?): Int
    fun Add(pSchedule: COpaquePointer?): Int
    fun Clear(): Int
    fun AddRange(pSchedules: COpaquePointer?): Int
    fun CreateSchedule(Schedule: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383753du, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x383753du, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).Add(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).AddRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScheduleCollectionImpl).CreateSchedule(a0) } },
            ))
        }
    }
}

private fun abiISystemMonitor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_40(self: COpaquePointer?): Int = method(self, 40).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_41(self: COpaquePointer?): Int = method(self, 41).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_42(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISystemMonitor_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISystemMonitor_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_46(self: COpaquePointer?, a0: UInt): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_49(self: COpaquePointer?, a0: Double): Int = method(self, 49).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_51(self: COpaquePointer?, a0: Double): Int = method(self, 51).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_54(self: COpaquePointer?, a0: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_56(self: COpaquePointer?, a0: UInt): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_58(self: COpaquePointer?, a0: Short): Int = method(self, 58).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_60(self: COpaquePointer?, a0: Short): Int = method(self, 60).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_61(self: COpaquePointer?): Int = method(self, 61).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_62(self: COpaquePointer?): Int = method(self, 62).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_63(self: COpaquePointer?): Int = method(self, 63).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor_64(self: COpaquePointer?, a0: Short): Int = method(self, 64).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_66(self: COpaquePointer?, a0: Int): Int = method(self, 66).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_68(self: COpaquePointer?, a0: Short): Int = method(self, 68).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_70(self: COpaquePointer?, a0: Int): Int = method(self, 70).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_73(self: COpaquePointer?, a0: Int): Int = method(self, 73).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISystemMonitor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Appearance(iAppearance: CPointer<*>?): Int = checkHresult(abiISystemMonitor_3(ptr, iAppearance))
    fun get_Appearance(iAppearance: CValuesRef<*>?): Int = memScoped { get_Appearance(iAppearance?.getPointer(this)) }
    fun put_Appearance(iAppearance: Int): Int = checkHresult(abiISystemMonitor_4(ptr, iAppearance))
    fun get_BackColor(pColor: CPointer<*>?): Int = checkHresult(abiISystemMonitor_5(ptr, pColor))
    fun get_BackColor(pColor: CValuesRef<*>?): Int = memScoped { get_BackColor(pColor?.getPointer(this)) }
    fun put_BackColor(Color: UInt): Int = checkHresult(abiISystemMonitor_6(ptr, Color))
    fun get_BorderStyle(iBorderStyle: CPointer<*>?): Int = checkHresult(abiISystemMonitor_7(ptr, iBorderStyle))
    fun get_BorderStyle(iBorderStyle: CValuesRef<*>?): Int = memScoped { get_BorderStyle(iBorderStyle?.getPointer(this)) }
    fun put_BorderStyle(iBorderStyle: Int): Int = checkHresult(abiISystemMonitor_8(ptr, iBorderStyle))
    fun get_ForeColor(pColor: CPointer<*>?): Int = checkHresult(abiISystemMonitor_9(ptr, pColor))
    fun get_ForeColor(pColor: CValuesRef<*>?): Int = memScoped { get_ForeColor(pColor?.getPointer(this)) }
    fun put_ForeColor(Color: UInt): Int = checkHresult(abiISystemMonitor_10(ptr, Color))
    fun get_Font(ppFont: CPointer<*>?): Int = checkHresult(abiISystemMonitor_11(ptr, ppFont))
    fun get_Font(ppFont: CValuesRef<*>?): Int = memScoped { get_Font(ppFont?.getPointer(this)) }
    fun putref_Font(pFont: CPointer<*>?): Int = checkHresult(abiISystemMonitor_12(ptr, pFont))
    fun putref_Font(pFont: CValuesRef<*>?): Int = memScoped { putref_Font(pFont?.getPointer(this)) }
    fun get_Counters(ppICounters: CPointer<*>?): Int = checkHresult(abiISystemMonitor_13(ptr, ppICounters))
    fun get_Counters(ppICounters: CValuesRef<*>?): Int = memScoped { get_Counters(ppICounters?.getPointer(this)) }
    fun put_ShowVerticalGrid(bState: Short): Int = checkHresult(abiISystemMonitor_14(ptr, bState))
    fun get_ShowVerticalGrid(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_15(ptr, pbState))
    fun get_ShowVerticalGrid(pbState: CValuesRef<*>?): Int = memScoped { get_ShowVerticalGrid(pbState?.getPointer(this)) }
    fun put_ShowHorizontalGrid(bState: Short): Int = checkHresult(abiISystemMonitor_16(ptr, bState))
    fun get_ShowHorizontalGrid(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_17(ptr, pbState))
    fun get_ShowHorizontalGrid(pbState: CValuesRef<*>?): Int = memScoped { get_ShowHorizontalGrid(pbState?.getPointer(this)) }
    fun put_ShowLegend(bState: Short): Int = checkHresult(abiISystemMonitor_18(ptr, bState))
    fun get_ShowLegend(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_19(ptr, pbState))
    fun get_ShowLegend(pbState: CValuesRef<*>?): Int = memScoped { get_ShowLegend(pbState?.getPointer(this)) }
    fun put_ShowScaleLabels(bState: Short): Int = checkHresult(abiISystemMonitor_20(ptr, bState))
    fun get_ShowScaleLabels(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_21(ptr, pbState))
    fun get_ShowScaleLabels(pbState: CValuesRef<*>?): Int = memScoped { get_ShowScaleLabels(pbState?.getPointer(this)) }
    fun put_ShowValueBar(bState: Short): Int = checkHresult(abiISystemMonitor_22(ptr, bState))
    fun get_ShowValueBar(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_23(ptr, pbState))
    fun get_ShowValueBar(pbState: CValuesRef<*>?): Int = memScoped { get_ShowValueBar(pbState?.getPointer(this)) }
    fun put_MaximumScale(iValue: Int): Int = checkHresult(abiISystemMonitor_24(ptr, iValue))
    fun get_MaximumScale(piValue: CPointer<*>?): Int = checkHresult(abiISystemMonitor_25(ptr, piValue))
    fun get_MaximumScale(piValue: CValuesRef<*>?): Int = memScoped { get_MaximumScale(piValue?.getPointer(this)) }
    fun put_MinimumScale(iValue: Int): Int = checkHresult(abiISystemMonitor_26(ptr, iValue))
    fun get_MinimumScale(piValue: CPointer<*>?): Int = checkHresult(abiISystemMonitor_27(ptr, piValue))
    fun get_MinimumScale(piValue: CValuesRef<*>?): Int = memScoped { get_MinimumScale(piValue?.getPointer(this)) }
    fun put_UpdateInterval(fValue: Float): Int = checkHresult(abiISystemMonitor_28(ptr, fValue))
    fun get_UpdateInterval(pfValue: CPointer<*>?): Int = checkHresult(abiISystemMonitor_29(ptr, pfValue))
    fun get_UpdateInterval(pfValue: CValuesRef<*>?): Int = memScoped { get_UpdateInterval(pfValue?.getPointer(this)) }
    fun put_DisplayType(eDisplayType: Int): Int = checkHresult(abiISystemMonitor_30(ptr, eDisplayType))
    fun get_DisplayType(peDisplayType: CPointer<*>?): Int = checkHresult(abiISystemMonitor_31(ptr, peDisplayType))
    fun get_DisplayType(peDisplayType: CValuesRef<*>?): Int = memScoped { get_DisplayType(peDisplayType?.getPointer(this)) }
    fun put_ManualUpdate(bState: Short): Int = checkHresult(abiISystemMonitor_32(ptr, bState))
    fun get_ManualUpdate(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_33(ptr, pbState))
    fun get_ManualUpdate(pbState: CValuesRef<*>?): Int = memScoped { get_ManualUpdate(pbState?.getPointer(this)) }
    fun put_GraphTitle(bsTitle: CPointer<*>?): Int = checkHresult(abiISystemMonitor_34(ptr, bsTitle))
    fun put_GraphTitle(bsTitle: CValuesRef<*>?): Int = memScoped { put_GraphTitle(bsTitle?.getPointer(this)) }
    fun get_GraphTitle(pbsTitle: CPointer<*>?): Int = checkHresult(abiISystemMonitor_35(ptr, pbsTitle))
    fun get_GraphTitle(pbsTitle: CValuesRef<*>?): Int = memScoped { get_GraphTitle(pbsTitle?.getPointer(this)) }
    fun put_YAxisLabel(bsTitle: CPointer<*>?): Int = checkHresult(abiISystemMonitor_36(ptr, bsTitle))
    fun put_YAxisLabel(bsTitle: CValuesRef<*>?): Int = memScoped { put_YAxisLabel(bsTitle?.getPointer(this)) }
    fun get_YAxisLabel(pbsTitle: CPointer<*>?): Int = checkHresult(abiISystemMonitor_37(ptr, pbsTitle))
    fun get_YAxisLabel(pbsTitle: CValuesRef<*>?): Int = memScoped { get_YAxisLabel(pbsTitle?.getPointer(this)) }
    fun CollectSample(): Int = checkHresult(abiISystemMonitor_38(ptr))
    fun UpdateGraph(): Int = checkHresult(abiISystemMonitor_39(ptr))
    fun BrowseCounters(): Int = checkHresult(abiISystemMonitor_40(ptr))
    fun DisplayProperties(): Int = checkHresult(abiISystemMonitor_41(ptr))
    fun Counter(iIndex: Int, ppICounter: CPointer<*>?): Int = checkHresult(abiISystemMonitor_42(ptr, iIndex, ppICounter))
    fun Counter(iIndex: Int, ppICounter: CValuesRef<*>?): Int = memScoped { Counter(iIndex, ppICounter?.getPointer(this)) }
    fun AddCounter(bsPath: CPointer<*>?, ppICounter: CPointer<*>?): Int = checkHresult(abiISystemMonitor_43(ptr, bsPath, ppICounter))
    fun AddCounter(bsPath: CValuesRef<*>?, ppICounter: CValuesRef<*>?): Int = memScoped { AddCounter(bsPath?.getPointer(this), ppICounter?.getPointer(this)) }
    fun DeleteCounter(pCtr: CPointer<*>?): Int = checkHresult(abiISystemMonitor_44(ptr, pCtr))
    fun DeleteCounter(pCtr: CValuesRef<*>?): Int = memScoped { DeleteCounter(pCtr?.getPointer(this)) }
    fun get_BackColorCtl(pColor: CPointer<*>?): Int = checkHresult(abiISystemMonitor_45(ptr, pColor))
    fun get_BackColorCtl(pColor: CValuesRef<*>?): Int = memScoped { get_BackColorCtl(pColor?.getPointer(this)) }
    fun put_BackColorCtl(Color: UInt): Int = checkHresult(abiISystemMonitor_46(ptr, Color))
    fun put_LogFileName(bsFileName: CPointer<*>?): Int = checkHresult(abiISystemMonitor_47(ptr, bsFileName))
    fun put_LogFileName(bsFileName: CValuesRef<*>?): Int = memScoped { put_LogFileName(bsFileName?.getPointer(this)) }
    fun get_LogFileName(bsFileName: CPointer<*>?): Int = checkHresult(abiISystemMonitor_48(ptr, bsFileName))
    fun get_LogFileName(bsFileName: CValuesRef<*>?): Int = memScoped { get_LogFileName(bsFileName?.getPointer(this)) }
    fun put_LogViewStart(StartTime: Double): Int = checkHresult(abiISystemMonitor_49(ptr, StartTime))
    fun get_LogViewStart(StartTime: CPointer<*>?): Int = checkHresult(abiISystemMonitor_50(ptr, StartTime))
    fun get_LogViewStart(StartTime: CValuesRef<*>?): Int = memScoped { get_LogViewStart(StartTime?.getPointer(this)) }
    fun put_LogViewStop(StopTime: Double): Int = checkHresult(abiISystemMonitor_51(ptr, StopTime))
    fun get_LogViewStop(StopTime: CPointer<*>?): Int = checkHresult(abiISystemMonitor_52(ptr, StopTime))
    fun get_LogViewStop(StopTime: CValuesRef<*>?): Int = memScoped { get_LogViewStop(StopTime?.getPointer(this)) }
    fun get_GridColor(pColor: CPointer<*>?): Int = checkHresult(abiISystemMonitor_53(ptr, pColor))
    fun get_GridColor(pColor: CValuesRef<*>?): Int = memScoped { get_GridColor(pColor?.getPointer(this)) }
    fun put_GridColor(Color: UInt): Int = checkHresult(abiISystemMonitor_54(ptr, Color))
    fun get_TimeBarColor(pColor: CPointer<*>?): Int = checkHresult(abiISystemMonitor_55(ptr, pColor))
    fun get_TimeBarColor(pColor: CValuesRef<*>?): Int = memScoped { get_TimeBarColor(pColor?.getPointer(this)) }
    fun put_TimeBarColor(Color: UInt): Int = checkHresult(abiISystemMonitor_56(ptr, Color))
    fun get_Highlight(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_57(ptr, pbState))
    fun get_Highlight(pbState: CValuesRef<*>?): Int = memScoped { get_Highlight(pbState?.getPointer(this)) }
    fun put_Highlight(bState: Short): Int = checkHresult(abiISystemMonitor_58(ptr, bState))
    fun get_ShowToolbar(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_59(ptr, pbState))
    fun get_ShowToolbar(pbState: CValuesRef<*>?): Int = memScoped { get_ShowToolbar(pbState?.getPointer(this)) }
    fun put_ShowToolbar(bState: Short): Int = checkHresult(abiISystemMonitor_60(ptr, bState))
    fun Paste(): Int = checkHresult(abiISystemMonitor_61(ptr))
    fun Copy(): Int = checkHresult(abiISystemMonitor_62(ptr))
    fun Reset(): Int = checkHresult(abiISystemMonitor_63(ptr))
    fun put_ReadOnly(bState: Short): Int = checkHresult(abiISystemMonitor_64(ptr, bState))
    fun get_ReadOnly(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_65(ptr, pbState))
    fun get_ReadOnly(pbState: CValuesRef<*>?): Int = memScoped { get_ReadOnly(pbState?.getPointer(this)) }
    fun put_ReportValueType(eReportValueType: Int): Int = checkHresult(abiISystemMonitor_66(ptr, eReportValueType))
    fun get_ReportValueType(peReportValueType: CPointer<*>?): Int = checkHresult(abiISystemMonitor_67(ptr, peReportValueType))
    fun get_ReportValueType(peReportValueType: CValuesRef<*>?): Int = memScoped { get_ReportValueType(peReportValueType?.getPointer(this)) }
    fun put_MonitorDuplicateInstances(bState: Short): Int = checkHresult(abiISystemMonitor_68(ptr, bState))
    fun get_MonitorDuplicateInstances(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor_69(ptr, pbState))
    fun get_MonitorDuplicateInstances(pbState: CValuesRef<*>?): Int = memScoped { get_MonitorDuplicateInstances(pbState?.getPointer(this)) }
    fun put_DisplayFilter(iValue: Int): Int = checkHresult(abiISystemMonitor_70(ptr, iValue))
    fun get_DisplayFilter(piValue: CPointer<*>?): Int = checkHresult(abiISystemMonitor_71(ptr, piValue))
    fun get_DisplayFilter(piValue: CValuesRef<*>?): Int = memScoped { get_DisplayFilter(piValue?.getPointer(this)) }
    fun get_LogFiles(ppILogFiles: CPointer<*>?): Int = checkHresult(abiISystemMonitor_72(ptr, ppILogFiles))
    fun get_LogFiles(ppILogFiles: CValuesRef<*>?): Int = memScoped { get_LogFiles(ppILogFiles?.getPointer(this)) }
    fun put_DataSourceType(eDataSourceType: Int): Int = checkHresult(abiISystemMonitor_73(ptr, eDataSourceType))
    fun get_DataSourceType(peDataSourceType: CPointer<*>?): Int = checkHresult(abiISystemMonitor_74(ptr, peDataSourceType))
    fun get_DataSourceType(peDataSourceType: CValuesRef<*>?): Int = memScoped { get_DataSourceType(peDataSourceType?.getPointer(this)) }
    fun put_SqlDsnName(bsSqlDsnName: CPointer<*>?): Int = checkHresult(abiISystemMonitor_75(ptr, bsSqlDsnName))
    fun put_SqlDsnName(bsSqlDsnName: CValuesRef<*>?): Int = memScoped { put_SqlDsnName(bsSqlDsnName?.getPointer(this)) }
    fun get_SqlDsnName(bsSqlDsnName: CPointer<*>?): Int = checkHresult(abiISystemMonitor_76(ptr, bsSqlDsnName))
    fun get_SqlDsnName(bsSqlDsnName: CValuesRef<*>?): Int = memScoped { get_SqlDsnName(bsSqlDsnName?.getPointer(this)) }
    fun put_SqlLogSetName(bsSqlLogSetName: CPointer<*>?): Int = checkHresult(abiISystemMonitor_77(ptr, bsSqlLogSetName))
    fun put_SqlLogSetName(bsSqlLogSetName: CValuesRef<*>?): Int = memScoped { put_SqlLogSetName(bsSqlLogSetName?.getPointer(this)) }
    fun get_SqlLogSetName(bsSqlLogSetName: CPointer<*>?): Int = checkHresult(abiISystemMonitor_78(ptr, bsSqlLogSetName))
    fun get_SqlLogSetName(bsSqlLogSetName: CValuesRef<*>?): Int = memScoped { get_SqlLogSetName(bsSqlLogSetName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x194eb241u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)
    }
}

interface ISystemMonitorImpl {
    fun get_Appearance(iAppearance: COpaquePointer?): Int
    fun put_Appearance(iAppearance: Int): Int
    fun get_BackColor(pColor: COpaquePointer?): Int
    fun put_BackColor(Color: UInt): Int
    fun get_BorderStyle(iBorderStyle: COpaquePointer?): Int
    fun put_BorderStyle(iBorderStyle: Int): Int
    fun get_ForeColor(pColor: COpaquePointer?): Int
    fun put_ForeColor(Color: UInt): Int
    fun get_Font(ppFont: COpaquePointer?): Int
    fun putref_Font(pFont: COpaquePointer?): Int
    fun get_Counters(ppICounters: COpaquePointer?): Int
    fun put_ShowVerticalGrid(bState: Short): Int
    fun get_ShowVerticalGrid(pbState: COpaquePointer?): Int
    fun put_ShowHorizontalGrid(bState: Short): Int
    fun get_ShowHorizontalGrid(pbState: COpaquePointer?): Int
    fun put_ShowLegend(bState: Short): Int
    fun get_ShowLegend(pbState: COpaquePointer?): Int
    fun put_ShowScaleLabels(bState: Short): Int
    fun get_ShowScaleLabels(pbState: COpaquePointer?): Int
    fun put_ShowValueBar(bState: Short): Int
    fun get_ShowValueBar(pbState: COpaquePointer?): Int
    fun put_MaximumScale(iValue: Int): Int
    fun get_MaximumScale(piValue: COpaquePointer?): Int
    fun put_MinimumScale(iValue: Int): Int
    fun get_MinimumScale(piValue: COpaquePointer?): Int
    fun put_UpdateInterval(fValue: Float): Int
    fun get_UpdateInterval(pfValue: COpaquePointer?): Int
    fun put_DisplayType(eDisplayType: Int): Int
    fun get_DisplayType(peDisplayType: COpaquePointer?): Int
    fun put_ManualUpdate(bState: Short): Int
    fun get_ManualUpdate(pbState: COpaquePointer?): Int
    fun put_GraphTitle(bsTitle: COpaquePointer?): Int
    fun get_GraphTitle(pbsTitle: COpaquePointer?): Int
    fun put_YAxisLabel(bsTitle: COpaquePointer?): Int
    fun get_YAxisLabel(pbsTitle: COpaquePointer?): Int
    fun CollectSample(): Int
    fun UpdateGraph(): Int
    fun BrowseCounters(): Int
    fun DisplayProperties(): Int
    fun Counter(iIndex: Int, ppICounter: COpaquePointer?): Int
    fun AddCounter(bsPath: COpaquePointer?, ppICounter: COpaquePointer?): Int
    fun DeleteCounter(pCtr: COpaquePointer?): Int
    fun get_BackColorCtl(pColor: COpaquePointer?): Int
    fun put_BackColorCtl(Color: UInt): Int
    fun put_LogFileName(bsFileName: COpaquePointer?): Int
    fun get_LogFileName(bsFileName: COpaquePointer?): Int
    fun put_LogViewStart(StartTime: Double): Int
    fun get_LogViewStart(StartTime: COpaquePointer?): Int
    fun put_LogViewStop(StopTime: Double): Int
    fun get_LogViewStop(StopTime: COpaquePointer?): Int
    fun get_GridColor(pColor: COpaquePointer?): Int
    fun put_GridColor(Color: UInt): Int
    fun get_TimeBarColor(pColor: COpaquePointer?): Int
    fun put_TimeBarColor(Color: UInt): Int
    fun get_Highlight(pbState: COpaquePointer?): Int
    fun put_Highlight(bState: Short): Int
    fun get_ShowToolbar(pbState: COpaquePointer?): Int
    fun put_ShowToolbar(bState: Short): Int
    fun Paste(): Int
    fun Copy(): Int
    fun Reset(): Int
    fun put_ReadOnly(bState: Short): Int
    fun get_ReadOnly(pbState: COpaquePointer?): Int
    fun put_ReportValueType(eReportValueType: Int): Int
    fun get_ReportValueType(peReportValueType: COpaquePointer?): Int
    fun put_MonitorDuplicateInstances(bState: Short): Int
    fun get_MonitorDuplicateInstances(pbState: COpaquePointer?): Int
    fun put_DisplayFilter(iValue: Int): Int
    fun get_DisplayFilter(piValue: COpaquePointer?): Int
    fun get_LogFiles(ppILogFiles: COpaquePointer?): Int
    fun put_DataSourceType(eDataSourceType: Int): Int
    fun get_DataSourceType(peDataSourceType: COpaquePointer?): Int
    fun put_SqlDsnName(bsSqlDsnName: COpaquePointer?): Int
    fun get_SqlDsnName(bsSqlDsnName: COpaquePointer?): Int
    fun put_SqlLogSetName(bsSqlLogSetName: COpaquePointer?): Int
    fun get_SqlLogSetName(bsSqlLogSetName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x194eb241u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x194eb241u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitorImpl).put_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitorImpl).put_ForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).putref_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_Counters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ShowVerticalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ShowVerticalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ShowHorizontalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ShowHorizontalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ShowLegend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ShowLegend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ShowScaleLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ShowScaleLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ShowValueBar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ShowValueBar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_MaximumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_MaximumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_MinimumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_MinimumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ISystemMonitorImpl).put_UpdateInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_UpdateInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_DisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_DisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ManualUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ManualUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).put_GraphTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_GraphTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).put_YAxisLabel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_YAxisLabel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).CollectSample() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).UpdateGraph() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).BrowseCounters() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).DisplayProperties() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).Counter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).AddCounter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).DeleteCounter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_BackColorCtl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitorImpl).put_BackColorCtl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).put_LogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_LogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ISystemMonitorImpl).put_LogViewStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_LogViewStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ISystemMonitorImpl).put_LogViewStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_LogViewStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_GridColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitorImpl).put_GridColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_TimeBarColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitorImpl).put_TimeBarColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_Highlight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_Highlight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ShowToolbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ShowToolbar(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).Paste() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).Copy() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_ReportValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_ReportValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitorImpl).put_MonitorDuplicateInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_MonitorDuplicateInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_DisplayFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_DisplayFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_LogFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitorImpl).put_DataSourceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_DataSourceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).put_SqlDsnName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_SqlDsnName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).put_SqlLogSetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitorImpl).get_SqlLogSetName(a0) } },
            ))
        }
    }
}

private fun abiISystemMonitor2_79(self: COpaquePointer?, a0: Short): Int = method(self, 79).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor2_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_81(self: COpaquePointer?, a0: Short): Int = method(self, 81).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor2_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_83(self: COpaquePointer?, a0: Short): Int = method(self, 83).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor2_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_85(self: COpaquePointer?, a0: Short): Int = method(self, 85).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor2_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_87(self: COpaquePointer?, a0: Int): Int = method(self, 87).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemMonitor2_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_89(self: COpaquePointer?, a0: Short): Int = method(self, 89).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISystemMonitor2_90(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 90).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISystemMonitor2_91(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 91).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiISystemMonitor2_92(self: COpaquePointer?): Int = method(self, 92).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemMonitor2_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemMonitor2_95(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 95).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiISystemMonitor2_96(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISystemMonitor2_97(self: COpaquePointer?, a0: Short, a1: Int): Int = method(self, 97).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiISystemMonitor2_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISystemMonitor2(ptr: COpaquePointer) : ISystemMonitor(ptr) {
    fun put_EnableDigitGrouping(bState: Short): Int = checkHresult(abiISystemMonitor2_79(ptr, bState))
    fun get_EnableDigitGrouping(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_80(ptr, pbState))
    fun get_EnableDigitGrouping(pbState: CValuesRef<*>?): Int = memScoped { get_EnableDigitGrouping(pbState?.getPointer(this)) }
    fun put_EnableToolTips(bState: Short): Int = checkHresult(abiISystemMonitor2_81(ptr, bState))
    fun get_EnableToolTips(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_82(ptr, pbState))
    fun get_EnableToolTips(pbState: CValuesRef<*>?): Int = memScoped { get_EnableToolTips(pbState?.getPointer(this)) }
    fun put_ShowTimeAxisLabels(bState: Short): Int = checkHresult(abiISystemMonitor2_83(ptr, bState))
    fun get_ShowTimeAxisLabels(pbState: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_84(ptr, pbState))
    fun get_ShowTimeAxisLabels(pbState: CValuesRef<*>?): Int = memScoped { get_ShowTimeAxisLabels(pbState?.getPointer(this)) }
    fun put_ChartScroll(bScroll: Short): Int = checkHresult(abiISystemMonitor2_85(ptr, bScroll))
    fun get_ChartScroll(pbScroll: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_86(ptr, pbScroll))
    fun get_ChartScroll(pbScroll: CValuesRef<*>?): Int = memScoped { get_ChartScroll(pbScroll?.getPointer(this)) }
    fun put_DataPointCount(iNewCount: Int): Int = checkHresult(abiISystemMonitor2_87(ptr, iNewCount))
    fun get_DataPointCount(piDataPointCount: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_88(ptr, piDataPointCount))
    fun get_DataPointCount(piDataPointCount: CValuesRef<*>?): Int = memScoped { get_DataPointCount(piDataPointCount?.getPointer(this)) }
    fun ScaleToFit(bSelectedCountersOnly: Short): Int = checkHresult(abiISystemMonitor2_89(ptr, bSelectedCountersOnly))
    fun SaveAs(bstrFileName: CPointer<*>?, eSysmonFileType: Int): Int = checkHresult(abiISystemMonitor2_90(ptr, bstrFileName, eSysmonFileType))
    fun SaveAs(bstrFileName: CValuesRef<*>?, eSysmonFileType: Int): Int = memScoped { SaveAs(bstrFileName?.getPointer(this), eSysmonFileType) }
    fun Relog(bstrFileName: CPointer<*>?, eSysmonFileType: Int, iFilter: Int): Int = checkHresult(abiISystemMonitor2_91(ptr, bstrFileName, eSysmonFileType, iFilter))
    fun Relog(bstrFileName: CValuesRef<*>?, eSysmonFileType: Int, iFilter: Int): Int = memScoped { Relog(bstrFileName?.getPointer(this), eSysmonFileType, iFilter) }
    fun ClearData(): Int = checkHresult(abiISystemMonitor2_92(ptr))
    fun get_LogSourceStartTime(pDate: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_93(ptr, pDate))
    fun get_LogSourceStartTime(pDate: CValuesRef<*>?): Int = memScoped { get_LogSourceStartTime(pDate?.getPointer(this)) }
    fun get_LogSourceStopTime(pDate: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_94(ptr, pDate))
    fun get_LogSourceStopTime(pDate: CValuesRef<*>?): Int = memScoped { get_LogSourceStopTime(pDate?.getPointer(this)) }
    fun SetLogViewRange(StartTime: Double, StopTime: Double): Int = checkHresult(abiISystemMonitor2_95(ptr, StartTime, StopTime))
    fun GetLogViewRange(StartTime: CPointer<*>?, StopTime: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_96(ptr, StartTime, StopTime))
    fun GetLogViewRange(StartTime: CValuesRef<*>?, StopTime: CValuesRef<*>?): Int = memScoped { GetLogViewRange(StartTime?.getPointer(this), StopTime?.getPointer(this)) }
    fun BatchingLock(fLock: Short, eBatchReason: Int): Int = checkHresult(abiISystemMonitor2_97(ptr, fLock, eBatchReason))
    fun LoadSettings(bstrSettingFileName: CPointer<*>?): Int = checkHresult(abiISystemMonitor2_98(ptr, bstrSettingFileName))
    fun LoadSettings(bstrSettingFileName: CValuesRef<*>?): Int = memScoped { LoadSettings(bstrSettingFileName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e3206au, 0x5fd2u, 0x4fdeu, 0xa8a58cb3b63d2677uL)
    }
}

interface ISystemMonitor2Impl : ISystemMonitorImpl {
    fun put_EnableDigitGrouping(bState: Short): Int
    fun get_EnableDigitGrouping(pbState: COpaquePointer?): Int
    fun put_EnableToolTips(bState: Short): Int
    fun get_EnableToolTips(pbState: COpaquePointer?): Int
    fun put_ShowTimeAxisLabels(bState: Short): Int
    fun get_ShowTimeAxisLabels(pbState: COpaquePointer?): Int
    fun put_ChartScroll(bScroll: Short): Int
    fun get_ChartScroll(pbScroll: COpaquePointer?): Int
    fun put_DataPointCount(iNewCount: Int): Int
    fun get_DataPointCount(piDataPointCount: COpaquePointer?): Int
    fun ScaleToFit(bSelectedCountersOnly: Short): Int
    fun SaveAs(bstrFileName: COpaquePointer?, eSysmonFileType: Int): Int
    fun Relog(bstrFileName: COpaquePointer?, eSysmonFileType: Int, iFilter: Int): Int
    fun ClearData(): Int
    fun get_LogSourceStartTime(pDate: COpaquePointer?): Int
    fun get_LogSourceStopTime(pDate: COpaquePointer?): Int
    fun SetLogViewRange(StartTime: Double, StopTime: Double): Int
    fun GetLogViewRange(StartTime: COpaquePointer?, StopTime: COpaquePointer?): Int
    fun BatchingLock(fLock: Short, eBatchReason: Int): Int
    fun LoadSettings(bstrSettingFileName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e3206au, 0x5fd2u, 0x4fdeu, 0xa8a58cb3b63d2677uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8e3206au, 0x5fd2u, 0x4fdeu, 0xa8a58cb3b63d2677uL), guidOf(0x194eb241u, 0xc32cu, 0x11cfu, 0x939800aa00a3ddeauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitor2Impl).put_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitor2Impl).put_ForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).putref_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_Counters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowVerticalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowVerticalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowHorizontalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowHorizontalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowLegend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowLegend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowScaleLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowScaleLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowValueBar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowValueBar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_MaximumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_MaximumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_MinimumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_MinimumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ISystemMonitor2Impl).put_UpdateInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_UpdateInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_DisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_DisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ManualUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ManualUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).put_GraphTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_GraphTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).put_YAxisLabel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_YAxisLabel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).CollectSample() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).UpdateGraph() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).BrowseCounters() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).DisplayProperties() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).Counter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).AddCounter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).DeleteCounter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_BackColorCtl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitor2Impl).put_BackColorCtl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).put_LogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_LogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ISystemMonitor2Impl).put_LogViewStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_LogViewStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ISystemMonitor2Impl).put_LogViewStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_LogViewStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_GridColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitor2Impl).put_GridColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_TimeBarColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISystemMonitor2Impl).put_TimeBarColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_Highlight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_Highlight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowToolbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowToolbar(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).Paste() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).Copy() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_ReportValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ReportValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_MonitorDuplicateInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_MonitorDuplicateInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_DisplayFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_DisplayFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_LogFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_DataSourceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_DataSourceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).put_SqlDsnName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_SqlDsnName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).put_SqlLogSetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_SqlLogSetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_EnableDigitGrouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_EnableDigitGrouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_EnableToolTips(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_EnableToolTips(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ShowTimeAxisLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ShowTimeAxisLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).put_ChartScroll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_ChartScroll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISystemMonitor2Impl).put_DataPointCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_DataPointCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ISystemMonitor2Impl).ScaleToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISystemMonitor2Impl).SaveAs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ISystemMonitor2Impl).Relog(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).ClearData() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_LogSourceStartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).get_LogSourceStopTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as ISystemMonitor2Impl).SetLogViewRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).GetLogViewRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Int -> implemented(self) { (it as ISystemMonitor2Impl).BatchingLock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISystemMonitor2Impl).LoadSettings(a0) } },
            ))
        }
    }
}

private fun abiISystemMonitorEvents_3(self: COpaquePointer?, a0: Int): Unit = method(self, 3).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiISystemMonitorEvents_4(self: COpaquePointer?, a0: Int): Unit = method(self, 4).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiISystemMonitorEvents_5(self: COpaquePointer?, a0: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiISystemMonitorEvents_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiISystemMonitorEvents_7(self: COpaquePointer?, a0: Int): Unit = method(self, 7).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class ISystemMonitorEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCounterSelected(Index: Int): Unit = abiISystemMonitorEvents_3(ptr, Index)
    fun OnCounterAdded(Index: Int): Unit = abiISystemMonitorEvents_4(ptr, Index)
    fun OnCounterDeleted(Index: Int): Unit = abiISystemMonitorEvents_5(ptr, Index)
    fun OnSampleCollected(): Unit = abiISystemMonitorEvents_6(ptr)
    fun OnDblClick(Index: Int): Unit = abiISystemMonitorEvents_7(ptr, Index)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee660ea0u, 0x4abdu, 0x11cfu, 0x943a008029004347uL)
    }
}

interface ISystemMonitorEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee660ea0u, 0x4abdu, 0x11cfu, 0x943a008029004347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee660ea0u, 0x4abdu, 0x11cfu, 0x943a008029004347uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiITraceDataCollector_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_33(self: COpaquePointer?, a0: UInt): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_35(self: COpaquePointer?, a0: UInt): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_37(self: COpaquePointer?, a0: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITraceDataCollector_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_41(self: COpaquePointer?, a0: UInt): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_43(self: COpaquePointer?, a0: UInt): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_45(self: COpaquePointer?, a0: UInt): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_47(self: COpaquePointer?, a0: UInt): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_49(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiITraceDataCollector_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_52(self: COpaquePointer?, a0: UInt): Int = method(self, 52).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_54(self: COpaquePointer?, a0: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_56(self: COpaquePointer?, a0: UInt): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_58(self: COpaquePointer?, a0: Short): Int = method(self, 58).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_60(self: COpaquePointer?, a0: Short): Int = method(self, 60).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_62(self: COpaquePointer?, a0: UInt): Int = method(self, 62).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_64(self: COpaquePointer?, a0: ULong): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiITraceDataCollector_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_68(self: COpaquePointer?, a0: UInt): Int = method(self, 68).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataCollector_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataCollector_70(self: COpaquePointer?, a0: Int): Int = method(self, 70).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITraceDataCollector_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITraceDataCollector(ptr: COpaquePointer) : IDataCollector(ptr) {
    fun get_BufferSize(size: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_32(ptr, size))
    fun get_BufferSize(size: CValuesRef<*>?): Int = memScoped { get_BufferSize(size?.getPointer(this)) }
    fun put_BufferSize(size: UInt): Int = checkHresult(abiITraceDataCollector_33(ptr, size))
    fun get_BuffersLost(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_34(ptr, buffers))
    fun get_BuffersLost(buffers: CValuesRef<*>?): Int = memScoped { get_BuffersLost(buffers?.getPointer(this)) }
    fun put_BuffersLost(buffers: UInt): Int = checkHresult(abiITraceDataCollector_35(ptr, buffers))
    fun get_BuffersWritten(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_36(ptr, buffers))
    fun get_BuffersWritten(buffers: CValuesRef<*>?): Int = memScoped { get_BuffersWritten(buffers?.getPointer(this)) }
    fun put_BuffersWritten(buffers: UInt): Int = checkHresult(abiITraceDataCollector_37(ptr, buffers))
    fun get_ClockType(clock: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_38(ptr, clock))
    fun get_ClockType(clock: CValuesRef<*>?): Int = memScoped { get_ClockType(clock?.getPointer(this)) }
    fun put_ClockType(clock: Int): Int = checkHresult(abiITraceDataCollector_39(ptr, clock))
    fun get_EventsLost(events: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_40(ptr, events))
    fun get_EventsLost(events: CValuesRef<*>?): Int = memScoped { get_EventsLost(events?.getPointer(this)) }
    fun put_EventsLost(events: UInt): Int = checkHresult(abiITraceDataCollector_41(ptr, events))
    fun get_ExtendedModes(mode: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_42(ptr, mode))
    fun get_ExtendedModes(mode: CValuesRef<*>?): Int = memScoped { get_ExtendedModes(mode?.getPointer(this)) }
    fun put_ExtendedModes(mode: UInt): Int = checkHresult(abiITraceDataCollector_43(ptr, mode))
    fun get_FlushTimer(seconds: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_44(ptr, seconds))
    fun get_FlushTimer(seconds: CValuesRef<*>?): Int = memScoped { get_FlushTimer(seconds?.getPointer(this)) }
    fun put_FlushTimer(seconds: UInt): Int = checkHresult(abiITraceDataCollector_45(ptr, seconds))
    fun get_FreeBuffers(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_46(ptr, buffers))
    fun get_FreeBuffers(buffers: CValuesRef<*>?): Int = memScoped { get_FreeBuffers(buffers?.getPointer(this)) }
    fun put_FreeBuffers(buffers: UInt): Int = checkHresult(abiITraceDataCollector_47(ptr, buffers))
    fun get_Guid(guid: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_48(ptr, guid))
    fun get_Guid(guid: CValuesRef<*>?): Int = memScoped { get_Guid(guid?.getPointer(this)) }
    fun put_Guid(guid: CValue<GUID>): Int = checkHresult(abiITraceDataCollector_49(ptr, guid))
    fun get_IsKernelTrace(kernel: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_50(ptr, kernel))
    fun get_IsKernelTrace(kernel: CValuesRef<*>?): Int = memScoped { get_IsKernelTrace(kernel?.getPointer(this)) }
    fun get_MaximumBuffers(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_51(ptr, buffers))
    fun get_MaximumBuffers(buffers: CValuesRef<*>?): Int = memScoped { get_MaximumBuffers(buffers?.getPointer(this)) }
    fun put_MaximumBuffers(buffers: UInt): Int = checkHresult(abiITraceDataCollector_52(ptr, buffers))
    fun get_MinimumBuffers(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_53(ptr, buffers))
    fun get_MinimumBuffers(buffers: CValuesRef<*>?): Int = memScoped { get_MinimumBuffers(buffers?.getPointer(this)) }
    fun put_MinimumBuffers(buffers: UInt): Int = checkHresult(abiITraceDataCollector_54(ptr, buffers))
    fun get_NumberOfBuffers(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_55(ptr, buffers))
    fun get_NumberOfBuffers(buffers: CValuesRef<*>?): Int = memScoped { get_NumberOfBuffers(buffers?.getPointer(this)) }
    fun put_NumberOfBuffers(buffers: UInt): Int = checkHresult(abiITraceDataCollector_56(ptr, buffers))
    fun get_PreallocateFile(allocate: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_57(ptr, allocate))
    fun get_PreallocateFile(allocate: CValuesRef<*>?): Int = memScoped { get_PreallocateFile(allocate?.getPointer(this)) }
    fun put_PreallocateFile(allocate: Short): Int = checkHresult(abiITraceDataCollector_58(ptr, allocate))
    fun get_ProcessMode(process: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_59(ptr, process))
    fun get_ProcessMode(process: CValuesRef<*>?): Int = memScoped { get_ProcessMode(process?.getPointer(this)) }
    fun put_ProcessMode(process: Short): Int = checkHresult(abiITraceDataCollector_60(ptr, process))
    fun get_RealTimeBuffersLost(buffers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_61(ptr, buffers))
    fun get_RealTimeBuffersLost(buffers: CValuesRef<*>?): Int = memScoped { get_RealTimeBuffersLost(buffers?.getPointer(this)) }
    fun put_RealTimeBuffersLost(buffers: UInt): Int = checkHresult(abiITraceDataCollector_62(ptr, buffers))
    fun get_SessionId(id: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_63(ptr, id))
    fun get_SessionId(id: CValuesRef<*>?): Int = memScoped { get_SessionId(id?.getPointer(this)) }
    fun put_SessionId(id: ULong): Int = checkHresult(abiITraceDataCollector_64(ptr, id))
    fun get_SessionName(name: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_65(ptr, name))
    fun get_SessionName(name: CValuesRef<*>?): Int = memScoped { get_SessionName(name?.getPointer(this)) }
    fun put_SessionName(name: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_66(ptr, name))
    fun put_SessionName(name: CValuesRef<*>?): Int = memScoped { put_SessionName(name?.getPointer(this)) }
    fun get_SessionThreadId(tid: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_67(ptr, tid))
    fun get_SessionThreadId(tid: CValuesRef<*>?): Int = memScoped { get_SessionThreadId(tid?.getPointer(this)) }
    fun put_SessionThreadId(tid: UInt): Int = checkHresult(abiITraceDataCollector_68(ptr, tid))
    fun get_StreamMode(mode: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_69(ptr, mode))
    fun get_StreamMode(mode: CValuesRef<*>?): Int = memScoped { get_StreamMode(mode?.getPointer(this)) }
    fun put_StreamMode(mode: Int): Int = checkHresult(abiITraceDataCollector_70(ptr, mode))
    fun get_TraceDataProviders(providers: CPointer<*>?): Int = checkHresult(abiITraceDataCollector_71(ptr, providers))
    fun get_TraceDataProviders(providers: CValuesRef<*>?): Int = memScoped { get_TraceDataProviders(providers?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383750bu, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface ITraceDataCollectorImpl : IDataCollectorImpl {
    fun get_BufferSize(size: COpaquePointer?): Int
    fun put_BufferSize(size: UInt): Int
    fun get_BuffersLost(buffers: COpaquePointer?): Int
    fun put_BuffersLost(buffers: UInt): Int
    fun get_BuffersWritten(buffers: COpaquePointer?): Int
    fun put_BuffersWritten(buffers: UInt): Int
    fun get_ClockType(clock: COpaquePointer?): Int
    fun put_ClockType(clock: Int): Int
    fun get_EventsLost(events: COpaquePointer?): Int
    fun put_EventsLost(events: UInt): Int
    fun get_ExtendedModes(mode: COpaquePointer?): Int
    fun put_ExtendedModes(mode: UInt): Int
    fun get_FlushTimer(seconds: COpaquePointer?): Int
    fun put_FlushTimer(seconds: UInt): Int
    fun get_FreeBuffers(buffers: COpaquePointer?): Int
    fun put_FreeBuffers(buffers: UInt): Int
    fun get_Guid(guid: COpaquePointer?): Int
    fun get_IsKernelTrace(kernel: COpaquePointer?): Int
    fun get_MaximumBuffers(buffers: COpaquePointer?): Int
    fun put_MaximumBuffers(buffers: UInt): Int
    fun get_MinimumBuffers(buffers: COpaquePointer?): Int
    fun put_MinimumBuffers(buffers: UInt): Int
    fun get_NumberOfBuffers(buffers: COpaquePointer?): Int
    fun put_NumberOfBuffers(buffers: UInt): Int
    fun get_PreallocateFile(allocate: COpaquePointer?): Int
    fun put_PreallocateFile(allocate: Short): Int
    fun get_ProcessMode(process: COpaquePointer?): Int
    fun put_ProcessMode(process: Short): Int
    fun get_RealTimeBuffersLost(buffers: COpaquePointer?): Int
    fun put_RealTimeBuffersLost(buffers: UInt): Int
    fun get_SessionId(id: COpaquePointer?): Int
    fun put_SessionId(id: ULong): Int
    fun get_SessionName(name: COpaquePointer?): Int
    fun put_SessionName(name: COpaquePointer?): Int
    fun get_SessionThreadId(tid: COpaquePointer?): Int
    fun put_SessionThreadId(tid: UInt): Int
    fun get_StreamMode(mode: COpaquePointer?): Int
    fun put_StreamMode(mode: Int): Int
    fun get_TraceDataProviders(providers: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383750bu, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x383750bu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x38374ffu, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).put_DataCollectorSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_DataCollectorType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).put_FileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITraceDataCollectorImpl).put_FileNameFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).put_FileNameFormatPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).put_LatestOutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITraceDataCollectorImpl).put_LogAppend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITraceDataCollectorImpl).put_LogCircular(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITraceDataCollectorImpl).put_LogOverwrite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_OutputLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITraceDataCollectorImpl).put_Index(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_Xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).SetXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).CreateOutputLocation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_BufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_BufferSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_BuffersLost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_BuffersLost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_BuffersWritten(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_BuffersWritten(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_ClockType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITraceDataCollectorImpl).put_ClockType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_EventsLost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_EventsLost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_ExtendedModes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_ExtendedModes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_FlushTimer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_FlushTimer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_FreeBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_FreeBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_Guid(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_IsKernelTrace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_MaximumBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_MaximumBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_MinimumBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_MinimumBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_NumberOfBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_NumberOfBuffers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_PreallocateFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITraceDataCollectorImpl).put_PreallocateFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_ProcessMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITraceDataCollectorImpl).put_ProcessMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_RealTimeBuffersLost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_RealTimeBuffersLost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_SessionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ITraceDataCollectorImpl).put_SessionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_SessionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).put_SessionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_SessionThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataCollectorImpl).put_SessionThreadId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_StreamMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITraceDataCollectorImpl).put_StreamMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataCollectorImpl).get_TraceDataProviders(a0) } },
            ))
        }
    }
}

private fun abiITraceDataProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_10(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiITraceDataProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataProvider_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITraceDataProvider_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITraceDataProvider_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProvider_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITraceDataProvider_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITraceDataProvider(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DisplayName(name: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_7(ptr, name))
    fun get_DisplayName(name: CValuesRef<*>?): Int = memScoped { get_DisplayName(name?.getPointer(this)) }
    fun put_DisplayName(name: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_8(ptr, name))
    fun put_DisplayName(name: CValuesRef<*>?): Int = memScoped { put_DisplayName(name?.getPointer(this)) }
    fun get_Guid(guid: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_9(ptr, guid))
    fun get_Guid(guid: CValuesRef<*>?): Int = memScoped { get_Guid(guid?.getPointer(this)) }
    fun put_Guid(guid: CValue<GUID>): Int = checkHresult(abiITraceDataProvider_10(ptr, guid))
    fun get_Level(ppLevel: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_11(ptr, ppLevel))
    fun get_Level(ppLevel: CValuesRef<*>?): Int = memScoped { get_Level(ppLevel?.getPointer(this)) }
    fun get_KeywordsAny(ppKeywords: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_12(ptr, ppKeywords))
    fun get_KeywordsAny(ppKeywords: CValuesRef<*>?): Int = memScoped { get_KeywordsAny(ppKeywords?.getPointer(this)) }
    fun get_KeywordsAll(ppKeywords: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_13(ptr, ppKeywords))
    fun get_KeywordsAll(ppKeywords: CValuesRef<*>?): Int = memScoped { get_KeywordsAll(ppKeywords?.getPointer(this)) }
    fun get_Properties(ppProperties: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_14(ptr, ppProperties))
    fun get_Properties(ppProperties: CValuesRef<*>?): Int = memScoped { get_Properties(ppProperties?.getPointer(this)) }
    fun get_FilterEnabled(FilterEnabled: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_15(ptr, FilterEnabled))
    fun get_FilterEnabled(FilterEnabled: CValuesRef<*>?): Int = memScoped { get_FilterEnabled(FilterEnabled?.getPointer(this)) }
    fun put_FilterEnabled(FilterEnabled: Short): Int = checkHresult(abiITraceDataProvider_16(ptr, FilterEnabled))
    fun get_FilterType(pulType: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_17(ptr, pulType))
    fun get_FilterType(pulType: CValuesRef<*>?): Int = memScoped { get_FilterType(pulType?.getPointer(this)) }
    fun put_FilterType(ulType: UInt): Int = checkHresult(abiITraceDataProvider_18(ptr, ulType))
    fun get_FilterData(ppData: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_19(ptr, ppData))
    fun get_FilterData(ppData: CValuesRef<*>?): Int = memScoped { get_FilterData(ppData?.getPointer(this)) }
    fun put_FilterData(pData: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_20(ptr, pData))
    fun put_FilterData(pData: CValuesRef<*>?): Int = memScoped { put_FilterData(pData?.getPointer(this)) }
    fun Query(bstrName: CPointer<*>?, bstrServer: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_21(ptr, bstrName, bstrServer))
    fun Query(bstrName: CValuesRef<*>?, bstrServer: CValuesRef<*>?): Int = memScoped { Query(bstrName?.getPointer(this), bstrServer?.getPointer(this)) }
    fun Resolve(pFrom: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_22(ptr, pFrom))
    fun Resolve(pFrom: CValuesRef<*>?): Int = memScoped { Resolve(pFrom?.getPointer(this)) }
    fun SetSecurity(Sddl: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_23(ptr, Sddl))
    fun SetSecurity(Sddl: CValuesRef<*>?): Int = memScoped { SetSecurity(Sddl?.getPointer(this)) }
    fun GetSecurity(SecurityInfo: UInt, Sddl: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_24(ptr, SecurityInfo, Sddl))
    fun GetSecurity(SecurityInfo: UInt, Sddl: CValuesRef<*>?): Int = memScoped { GetSecurity(SecurityInfo, Sddl?.getPointer(this)) }
    fun GetRegisteredProcesses(Processes: CPointer<*>?): Int = checkHresult(abiITraceDataProvider_25(ptr, Processes))
    fun GetRegisteredProcesses(Processes: CValuesRef<*>?): Int = memScoped { GetRegisteredProcesses(Processes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837512u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface ITraceDataProviderImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DisplayName(name: COpaquePointer?): Int
    fun put_DisplayName(name: COpaquePointer?): Int
    fun get_Guid(guid: COpaquePointer?): Int
    fun get_Level(ppLevel: COpaquePointer?): Int
    fun get_KeywordsAny(ppKeywords: COpaquePointer?): Int
    fun get_KeywordsAll(ppKeywords: COpaquePointer?): Int
    fun get_Properties(ppProperties: COpaquePointer?): Int
    fun get_FilterEnabled(FilterEnabled: COpaquePointer?): Int
    fun put_FilterEnabled(FilterEnabled: Short): Int
    fun get_FilterType(pulType: COpaquePointer?): Int
    fun put_FilterType(ulType: UInt): Int
    fun get_FilterData(ppData: COpaquePointer?): Int
    fun put_FilterData(pData: COpaquePointer?): Int
    fun Query(bstrName: COpaquePointer?, bstrServer: COpaquePointer?): Int
    fun Resolve(pFrom: COpaquePointer?): Int
    fun SetSecurity(Sddl: COpaquePointer?): Int
    fun GetSecurity(SecurityInfo: UInt, Sddl: COpaquePointer?): Int
    fun GetRegisteredProcesses(Processes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837512u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837512u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).put_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_Guid(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_Level(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_KeywordsAny(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_KeywordsAll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_FilterEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as ITraceDataProviderImpl).put_FilterEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_FilterType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ITraceDataProviderImpl).put_FilterType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).get_FilterData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).put_FilterData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).Query(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).Resolve(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).SetSecurity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).GetSecurity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderImpl).GetRegisteredProcesses(a0) } },
            ))
        }
    }
}

private fun abiITraceDataProviderCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProviderCollection_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiITraceDataProviderCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProviderCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProviderCollection_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiITraceDataProviderCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITraceDataProviderCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProviderCollection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProviderCollection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITraceDataProviderCollection_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ITraceDataProviderCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(retVal: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_7(ptr, retVal))
    fun get_Count(retVal: CValuesRef<*>?): Int = memScoped { get_Count(retVal?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppProvider: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_8(ptr, index, ppProvider))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, ppProvider: CValuesRef<*>?): Int = memScoped { get_Item(index, ppProvider?.getPointer(this)) }
    fun get__NewEnum(retVal: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_9(ptr, retVal))
    fun get__NewEnum(retVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(retVal?.getPointer(this)) }
    fun Add(pProvider: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_10(ptr, pProvider))
    fun Add(pProvider: CValuesRef<*>?): Int = memScoped { Add(pProvider?.getPointer(this)) }
    fun Remove(vProvider: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiITraceDataProviderCollection_11(ptr, vProvider))
    fun Clear(): Int = checkHresult(abiITraceDataProviderCollection_12(ptr))
    fun AddRange(providers: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_13(ptr, providers))
    fun AddRange(providers: CValuesRef<*>?): Int = memScoped { AddRange(providers?.getPointer(this)) }
    fun CreateTraceDataProvider(Provider: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_14(ptr, Provider))
    fun CreateTraceDataProvider(Provider: CValuesRef<*>?): Int = memScoped { CreateTraceDataProvider(Provider?.getPointer(this)) }
    fun GetTraceDataProviders(server: CPointer<*>?): Int = checkHresult(abiITraceDataProviderCollection_15(ptr, server))
    fun GetTraceDataProviders(server: CValuesRef<*>?): Int = memScoped { GetTraceDataProviders(server?.getPointer(this)) }
    fun GetTraceDataProvidersByProcess(Server: CPointer<*>?, Pid: UInt): Int = checkHresult(abiITraceDataProviderCollection_16(ptr, Server, Pid))
    fun GetTraceDataProvidersByProcess(Server: CValuesRef<*>?, Pid: UInt): Int = memScoped { GetTraceDataProvidersByProcess(Server?.getPointer(this), Pid) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837510u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface ITraceDataProviderCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(retVal: COpaquePointer?): Int
    fun get__NewEnum(retVal: COpaquePointer?): Int
    fun Add(pProvider: COpaquePointer?): Int
    fun Clear(): Int
    fun AddRange(providers: COpaquePointer?): Int
    fun CreateTraceDataProvider(Provider: COpaquePointer?): Int
    fun GetTraceDataProviders(server: COpaquePointer?): Int
    fun GetTraceDataProvidersByProcess(Server: COpaquePointer?, Pid: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837510u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837510u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).Add(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).AddRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).CreateTraceDataProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITraceDataProviderCollectionImpl).GetTraceDataProviders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ITraceDataProviderCollectionImpl).GetTraceDataProvidersByProcess(a0, a1) } },
            ))
        }
    }
}

private fun abiIValueMap_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIValueMap_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIValueMap_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIValueMap_16(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIValueMap_17(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIValueMap_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIValueMap_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMap_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IValueMap(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(retVal: CPointer<*>?): Int = checkHresult(abiIValueMap_7(ptr, retVal))
    fun get_Count(retVal: CValuesRef<*>?): Int = memScoped { get_Count(retVal?.getPointer(this)) }
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, value0: CPointer<*>?): Int = checkHresult(abiIValueMap_8(ptr, index, value0))
    fun get_Item(index: CValue<windows.win32.system.variant.VARIANT>, value0: CValuesRef<*>?): Int = memScoped { get_Item(index, value0?.getPointer(this)) }
    fun get__NewEnum(retVal: CPointer<*>?): Int = checkHresult(abiIValueMap_9(ptr, retVal))
    fun get__NewEnum(retVal: CValuesRef<*>?): Int = memScoped { get__NewEnum(retVal?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIValueMap_10(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun put_Description(description: CPointer<*>?): Int = checkHresult(abiIValueMap_11(ptr, description))
    fun put_Description(description: CValuesRef<*>?): Int = memScoped { put_Description(description?.getPointer(this)) }
    fun get_Value(Value: CPointer<*>?): Int = checkHresult(abiIValueMap_12(ptr, Value))
    fun get_Value(Value: CValuesRef<*>?): Int = memScoped { get_Value(Value?.getPointer(this)) }
    fun put_Value(Value: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIValueMap_13(ptr, Value))
    fun get_ValueMapType(type: CPointer<*>?): Int = checkHresult(abiIValueMap_14(ptr, type))
    fun get_ValueMapType(type: CValuesRef<*>?): Int = memScoped { get_ValueMapType(type?.getPointer(this)) }
    fun put_ValueMapType(type: Int): Int = checkHresult(abiIValueMap_15(ptr, type))
    fun Add(value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIValueMap_16(ptr, value0))
    fun Remove(value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIValueMap_17(ptr, value0))
    fun Clear(): Int = checkHresult(abiIValueMap_18(ptr))
    fun AddRange(map: CPointer<*>?): Int = checkHresult(abiIValueMap_19(ptr, map))
    fun AddRange(map: CValuesRef<*>?): Int = memScoped { AddRange(map?.getPointer(this)) }
    fun CreateValueMapItem(Item: CPointer<*>?): Int = checkHresult(abiIValueMap_20(ptr, Item))
    fun CreateValueMapItem(Item: CValuesRef<*>?): Int = memScoped { CreateValueMapItem(Item?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837534u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IValueMapImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(retVal: COpaquePointer?): Int
    fun get__NewEnum(retVal: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int
    fun put_Description(description: COpaquePointer?): Int
    fun get_Value(Value: COpaquePointer?): Int
    fun get_ValueMapType(type: COpaquePointer?): Int
    fun put_ValueMapType(type: Int): Int
    fun Clear(): Int
    fun AddRange(map: COpaquePointer?): Int
    fun CreateValueMapItem(Item: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837534u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837534u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).get_Value(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).get_ValueMapType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IValueMapImpl).put_ValueMapType(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).AddRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapImpl).CreateValueMapItem(a0) } },
            ))
        }
    }
}

private fun abiIValueMapItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIValueMapItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_14(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIValueMapItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueMapItem_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IValueMapItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIValueMapItem_7(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }
    fun put_Description(description: CPointer<*>?): Int = checkHresult(abiIValueMapItem_8(ptr, description))
    fun put_Description(description: CValuesRef<*>?): Int = memScoped { put_Description(description?.getPointer(this)) }
    fun get_Enabled(enabled: CPointer<*>?): Int = checkHresult(abiIValueMapItem_9(ptr, enabled))
    fun get_Enabled(enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(enabled?.getPointer(this)) }
    fun put_Enabled(enabled: Short): Int = checkHresult(abiIValueMapItem_10(ptr, enabled))
    fun get_Key(key: CPointer<*>?): Int = checkHresult(abiIValueMapItem_11(ptr, key))
    fun get_Key(key: CValuesRef<*>?): Int = memScoped { get_Key(key?.getPointer(this)) }
    fun put_Key(key: CPointer<*>?): Int = checkHresult(abiIValueMapItem_12(ptr, key))
    fun put_Key(key: CValuesRef<*>?): Int = memScoped { put_Key(key?.getPointer(this)) }
    fun get_Value(Value: CPointer<*>?): Int = checkHresult(abiIValueMapItem_13(ptr, Value))
    fun get_Value(Value: CValuesRef<*>?): Int = memScoped { get_Value(Value?.getPointer(this)) }
    fun put_Value(Value: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIValueMapItem_14(ptr, Value))
    fun get_ValueMapType(type: CPointer<*>?): Int = checkHresult(abiIValueMapItem_15(ptr, type))
    fun get_ValueMapType(type: CValuesRef<*>?): Int = memScoped { get_ValueMapType(type?.getPointer(this)) }
    fun put_ValueMapType(type: Int): Int = checkHresult(abiIValueMapItem_16(ptr, type))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837533u, 0x98bu, 0x11d8u, 0x9414505054503030uL)
    }
}

interface IValueMapItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Description(description: COpaquePointer?): Int
    fun put_Description(description: COpaquePointer?): Int
    fun get_Enabled(enabled: COpaquePointer?): Int
    fun put_Enabled(enabled: Short): Int
    fun get_Key(key: COpaquePointer?): Int
    fun put_Key(key: COpaquePointer?): Int
    fun get_Value(Value: COpaquePointer?): Int
    fun get_ValueMapType(type: COpaquePointer?): Int
    fun put_ValueMapType(type: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3837533u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3837533u, 0x98bu, 0x11d8u, 0x9414505054503030uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).put_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IValueMapItemImpl).put_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).get_Key(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).put_Key(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).get_Value(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueMapItemImpl).get_ValueMapType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IValueMapItemImpl).put_ValueMapType(a0) } },
            ))
        }
    }
}

val LegacyDataCollectorSet: CValue<GUID> get() = guidOf(0x3837526u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val LegacyDataCollectorSetCollection: CValue<GUID> get() = guidOf(0x3837527u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val LegacyTraceSession: CValue<GUID> get() = guidOf(0x3837528u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val LegacyTraceSessionCollection: CValue<GUID> get() = guidOf(0x3837529u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val LogFileItem: CValue<GUID> get() = guidOf(0x16ec5be8u, 0xdf93u, 0x4237u, 0x94e49ee918111d71uL)

val LogFiles: CValue<GUID> get() = guidOf(0x2735d9fdu, 0xf6b9u, 0x4f19u, 0xa5d9e2d068584bc5uL)

class PDH_BROWSE_DLG_CONFIG_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szDataSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szReturnPathBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchReturnPathLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pCallBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwCallBackArg: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var CallBackStatus: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwDefaultDetailLevel: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var szDialogBoxCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PDH_BROWSE_DLG_CONFIG_HA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDataSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szReturnPathBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchReturnPathLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pCallBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwCallBackArg: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var CallBackStatus: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwDefaultDetailLevel: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var szDialogBoxCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PDH_BROWSE_DLG_CONFIG_HW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDataSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szReturnPathBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchReturnPathLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pCallBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwCallBackArg: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var CallBackStatus: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwDefaultDetailLevel: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var szDialogBoxCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PDH_BROWSE_DLG_CONFIG_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szDataSource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szReturnPathBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchReturnPathLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pCallBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwCallBackArg: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var CallBackStatus: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var dwDefaultDetailLevel: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var szDialogBoxCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PDH_COUNTER_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var szMachineName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var szObjectName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var szInstanceName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var szParentInstance: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
            var dwInstanceIndex: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var szCounterName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
        }

        val DataItemPath: PDH_DATA_ITEM_PATH_ELEMENTS_A get() = memberAt(0L)
        val CounterPath: PDH_COUNTER_PATH_ELEMENTS_A get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lScale: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lDefaultScale: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwUserData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwQueryUserData: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var szFullPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
    var szExplainText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    val DataBuffer: CPointer<UIntVar> get() = arrayMemberAt(104L)
}

class PDH_COUNTER_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var szMachineName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var szObjectName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var szInstanceName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var szParentInstance: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
            var dwInstanceIndex: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var szCounterName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
        }

        val DataItemPath: PDH_DATA_ITEM_PATH_ELEMENTS_W get() = memberAt(0L)
        val CounterPath: PDH_COUNTER_PATH_ELEMENTS_W get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var dwLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CStatus: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lScale: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lDefaultScale: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwUserData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwQueryUserData: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var szFullPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
    var szExplainText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    val DataBuffer: CPointer<UIntVar> get() = arrayMemberAt(104L)
}

class PDH_COUNTER_PATH_ELEMENTS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var szMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szParentInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwInstanceIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var szCounterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PDH_COUNTER_PATH_ELEMENTS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var szMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szObjectName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szParentInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwInstanceIndex: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var szCounterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class PDH_DATA_ITEM_PATH_ELEMENTS_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var szMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val ObjectGUID: GUID get() = memberAt(8L)
    var dwItemId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var szInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PDH_DATA_ITEM_PATH_ELEMENTS_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var szMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val ObjectGUID: GUID get() = memberAt(8L)
    var dwItemId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var szInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias PDH_DLL_VERSION = UInt

const val PDH_CVERSION_WIN50: UInt = 0x500u

const val PDH_VERSION: UInt = 0x503u

typealias PDH_FMT = UInt

const val PDH_FMT_DOUBLE: UInt = 0x200u

const val PDH_FMT_LARGE: UInt = 0x400u

const val PDH_FMT_LONG: UInt = 0x100u

class PDH_FMT_COUNTERVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var longValue: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var doubleValue: Double
            get() = memberAt<DoubleVar>(0L).value
            set(value) {
                memberAt<DoubleVar>(0L).value = value
            }
        var largeValue: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var AnsiStringValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var WideStringValue: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var CStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class PDH_FMT_COUNTERVALUE_ITEM_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val FmtValue: PDH_FMT_COUNTERVALUE get() = memberAt(8L)
}

class PDH_FMT_COUNTERVALUE_ITEM_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val FmtValue: PDH_FMT_COUNTERVALUE get() = memberAt(8L)
}

typealias PDH_HCOUNTER = COpaquePointer?

typealias PDH_HLOG = COpaquePointer?

typealias PDH_HQUERY = COpaquePointer?

typealias PDH_LOG = UInt

const val PDH_LOG_READ_ACCESS: UInt = 0x10000u

const val PDH_LOG_WRITE_ACCESS: UInt = 0x20000u

const val PDH_LOG_UPDATE_ACCESS: UInt = 0x40000u

class PDH_LOG_SERVICE_QUERY_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var PdlAutoNameInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PdlAutoNameUnits: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var PdlCommandFilename: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var PdlCounterList: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var PdlAutoNameFormat: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
            var PdlSampleInterval: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
            val PdlLogStartTime: platform.windows.FILETIME get() = memberAt(32L)
            val PdlLogEndTime: platform.windows.FILETIME get() = memberAt(40L)
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var TlNumberOfBuffers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var TlMinimumBuffers: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var TlMaximumBuffers: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var TlFreeBuffers: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var TlBufferSize: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var TlEventsLost: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
            var TlLoggerThreadId: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
            var TlBuffersWritten: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
            var TlLogHandle: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var TlLogFileName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLogQuota: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var szLogFileCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szDefaultDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szBaseFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwFileType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
}

class PDH_LOG_SERVICE_QUERY_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var PdlAutoNameInterval: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PdlAutoNameUnits: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var PdlCommandFilename: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var PdlCounterList: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var PdlAutoNameFormat: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
            var PdlSampleInterval: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
            val PdlLogStartTime: platform.windows.FILETIME get() = memberAt(32L)
            val PdlLogEndTime: platform.windows.FILETIME get() = memberAt(40L)
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 8)

            var TlNumberOfBuffers: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var TlMinimumBuffers: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var TlMaximumBuffers: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var TlFreeBuffers: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var TlBufferSize: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var TlEventsLost: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
            var TlLoggerThreadId: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
            var TlBuffersWritten: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
            var TlLogHandle: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var TlLogFileName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwLogQuota: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var szLogFileCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var szDefaultDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szBaseFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwFileType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
}

typealias PDH_LOG_TYPE = UInt

const val PDH_LOG_TYPE_UNDEFINED: UInt = 0x0u

const val PDH_LOG_TYPE_CSV: UInt = 0x1u

const val PDH_LOG_TYPE_SQL: UInt = 0x7u

const val PDH_LOG_TYPE_TSV: UInt = 0x2u

const val PDH_LOG_TYPE_BINARY: UInt = 0x8u

const val PDH_LOG_TYPE_PERFMON: UInt = 0x6u

typealias PDH_PATH_FLAGS = UInt

const val PDH_PATH_WBEM_RESULT: UInt = 0x1u

const val PDH_PATH_WBEM_INPUT: UInt = 0x2u

const val PDH_PATH_WBEM_NONE: UInt = 0x0u

class PDH_RAW_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var CStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TimeStamp: platform.windows.FILETIME get() = memberAt(4L)
    var FirstValue: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var SecondValue: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var MultiCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class PDH_RAW_COUNTER_ITEM_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val RawValue: PDH_RAW_COUNTER get() = memberAt(8L)
}

class PDH_RAW_COUNTER_ITEM_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val RawValue: PDH_RAW_COUNTER get() = memberAt(8L)
}

class PDH_RAW_LOG_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwStructureSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRecordType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwItems: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val RawBytes: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

typealias PDH_SELECT_DATA_SOURCE_FLAGS = UInt

const val PDH_FLAGS_FILE_BROWSER_ONLY: UInt = 0x1u

const val PDH_FLAGS_NONE: UInt = 0x0u

class PDH_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwFormat: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val min: PDH_FMT_COUNTERVALUE get() = memberAt(8L)
    val max: PDH_FMT_COUNTERVALUE get() = memberAt(24L)
    val mean: PDH_FMT_COUNTERVALUE get() = memberAt(40L)
}

class PDH_TIME_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var StartTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var EndTime: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SampleCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PERF_COUNTERSET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val CounterSetGuid: GUID get() = memberAt(0L)
    val ProviderGuid: GUID get() = memberAt(16L)
    var NumCounters: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var InstanceType: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class PERF_COUNTERSET_INSTANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val CounterSetGuid: GUID get() = memberAt(0L)
    var dwSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var InstanceId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var InstanceNameOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var InstanceNameSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class PERF_COUNTERSET_REG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val CounterSetGuid: GUID get() = memberAt(0L)
    var CounterSetType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DetailLevel: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var NumCounters: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var InstanceType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias PERF_COUNTER_AGGREGATE_FUNC = UInt

const val PERF_AGGREGATE_UNDEFINED: UInt = 0x0u

const val PERF_AGGREGATE_TOTAL: UInt = 0x1u

const val PERF_AGGREGATE_AVG: UInt = 0x2u

const val PERF_AGGREGATE_MIN: UInt = 0x3u

const val PERF_AGGREGATE_MAX: UInt = 0x4u

class PERF_COUNTER_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ByteLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class PERF_COUNTER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwDataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PERF_COUNTER_DEFINITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var ByteLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CounterNameTitleIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CounterNameTitle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CounterHelpTitleIndex: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CounterHelpTitle: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DefaultScale: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var DetailLevel: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CounterType: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var CounterSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CounterOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class PERF_COUNTER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dwSize: UInt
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

class PERF_COUNTER_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val CounterSetGuid: GUID get() = memberAt(0L)
    var Status: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var CounterId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var InstanceId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Index: UInt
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

class PERF_COUNTER_IDENTITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val CounterSetGuid: GUID get() = memberAt(0L)
    var BufferSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CounterId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var InstanceId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MachineOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var NameOffset: UInt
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

class PERF_COUNTER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CounterId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Attrib: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DetailLevel: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Scale: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class PERF_COUNTER_REG_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var CounterId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Attrib: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var DetailLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DefaultScale: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var BaseCounterId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PerfTimeId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PerfFreqId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MultiId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var AggregateFunc: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class PERF_DATA_BLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val Signature: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var LittleEndian: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Revision: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var TotalByteLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var HeaderLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var NumObjectTypes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DefaultObject: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val SystemTime: platform.windows.SYSTEMTIME get() = memberAt(36L)
    var PerfTime: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var PerfFreq: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var PerfTime100nSec: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var SystemNameLength: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SystemNameOffset: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
}

class PERF_DATA_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var dwTotalSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNumCounters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PerfTimeStamp: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var PerfTime100NSec: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var PerfFreq: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val SystemTime: platform.windows.SYSTEMTIME get() = memberAt(32L)
}

typealias PERF_DETAIL = UInt

const val PERF_DETAIL_NOVICE: UInt = 0x64u

const val PERF_DETAIL_ADVANCED: UInt = 0xc8u

const val PERF_DETAIL_EXPERT: UInt = 0x12cu

const val PERF_DETAIL_WIZARD: UInt = 0x190u

class PERF_INSTANCE_DEFINITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ByteLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ParentObjectTitleIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ParentObjectInstance: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var UniqueID: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var NameOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NameLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class PERF_INSTANCE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InstanceId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PERF_MULTI_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCounters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PERF_MULTI_INSTANCES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwTotalSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwInstances: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PERF_OBJECT_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var TotalByteLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DefinitionLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HeaderLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ObjectNameTitleIndex: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ObjectNameTitle: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ObjectHelpTitleIndex: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ObjectHelpTitle: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DetailLevel: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var NumCounters: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var DefaultCounter: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var NumInstances: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var CodePage: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PerfTime: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var PerfFreq: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class PERF_PROVIDER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ContextSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ControlCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MemAllocRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MemFreeRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pMemContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PERF_STRING_BUFFER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCounters: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PERF_STRING_COUNTER_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwCounterId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias PerfCounterDataType = Int

const val PERF_ERROR_RETURN: Int = 0

const val PERF_SINGLE_COUNTER: Int = 1

const val PERF_MULTIPLE_COUNTERS: Int = 2

const val PERF_MULTIPLE_INSTANCES: Int = 4

const val PERF_COUNTERSET: Int = 6

typealias PerfRegInfoType = Int

const val PERF_REG_COUNTERSET_STRUCT: Int = 1

const val PERF_REG_COUNTER_STRUCT: Int = 2

const val PERF_REG_COUNTERSET_NAME_STRING: Int = 3

const val PERF_REG_COUNTERSET_HELP_STRING: Int = 4

const val PERF_REG_COUNTER_NAME_STRINGS: Int = 5

const val PERF_REG_COUNTER_HELP_STRINGS: Int = 6

const val PERF_REG_PROVIDER_NAME: Int = 7

const val PERF_REG_PROVIDER_GUID: Int = 8

const val PERF_REG_COUNTERSET_ENGLISH_NAME: Int = 9

const val PERF_REG_COUNTER_ENGLISH_NAMES: Int = 10

typealias REAL_TIME_DATA_SOURCE_ID_FLAGS = UInt

const val DATA_SOURCE_REGISTRY: UInt = 0x1u

const val DATA_SOURCE_WBEM: UInt = 0x4u

typealias ReportValueTypeConstants = Int

const val sysmonDefaultValue: Int = 0

const val sysmonCurrentValue: Int = 1

const val sysmonAverage: Int = 2

const val sysmonMinimum: Int = 3

const val sysmonMaximum: Int = 4

typealias ResourcePolicy = Int

const val plaDeleteLargest: Int = 0

const val plaDeleteOldest: Int = 1

val ServerDataCollectorSet: CValue<GUID> get() = guidOf(0x3837531u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val ServerDataCollectorSetCollection: CValue<GUID> get() = guidOf(0x3837532u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val SourcePropPage: CValue<GUID> get() = guidOf(0xcf32aa1u, 0x7571u, 0x11d0u, 0x93c400aa00a3ddeauL)

typealias StreamMode = Int

const val plaFile: Int = 1

const val plaRealTime: Int = 2

const val plaBoth: Int = 3

const val plaBuffering: Int = 4

typealias SysmonBatchReason = Int

const val sysmonBatchNone: Int = 0

const val sysmonBatchAddFiles: Int = 1

const val sysmonBatchAddCounters: Int = 2

const val sysmonBatchAddFilesAutoCounters: Int = 3

typealias SysmonDataType = Int

const val sysmonDataAvg: Int = 1

const val sysmonDataMin: Int = 2

const val sysmonDataMax: Int = 3

const val sysmonDataTime: Int = 4

const val sysmonDataCount: Int = 5

typealias SysmonFileType = Int

const val sysmonFileHtml: Int = 1

const val sysmonFileReport: Int = 2

const val sysmonFileCsv: Int = 3

const val sysmonFileTsv: Int = 4

const val sysmonFileBlg: Int = 5

const val sysmonFileRetiredBlg: Int = 6

const val sysmonFileGif: Int = 7

val SystemDataCollectorSet: CValue<GUID> get() = guidOf(0x3837546u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val SystemDataCollectorSetCollection: CValue<GUID> get() = guidOf(0x3837547u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val SystemMonitor: CValue<GUID> get() = guidOf(0xc4d2d8e0u, 0xd1ddu, 0x11ceu, 0x940f008029004347uL)

val SystemMonitor2: CValue<GUID> get() = guidOf(0x7f30578cu, 0x5f38u, 0x4612u, 0xacfe6ed04c7b7af8uL)

val TraceDataProvider: CValue<GUID> get() = guidOf(0x3837513u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val TraceDataProviderCollection: CValue<GUID> get() = guidOf(0x3837511u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val TraceSession: CValue<GUID> get() = guidOf(0x383751cu, 0x98bu, 0x11d8u, 0x9414505054503030uL)

val TraceSessionCollection: CValue<GUID> get() = guidOf(0x3837530u, 0x98bu, 0x11d8u, 0x9414505054503030uL)

typealias ValueMapType = Int

const val plaIndex: Int = 1

const val plaFlag: Int = 2

const val plaFlagArray: Int = 3

const val plaValidation: Int = 4

typealias WeekDays = Int

const val plaRunOnce: Int = 0

const val plaSunday: Int = 1

const val plaMonday: Int = 2

const val plaTuesday: Int = 4

const val plaWednesday: Int = 8

const val plaThursday: Int = 16

const val plaFriday: Int = 32

const val plaSaturday: Int = 64

const val plaEveryday: Int = 127

private fun abi_ICounterItemUnion_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ICounterItemUnion_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ICounterItemUnion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ICounterItemUnion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ICounterItemUnion_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_ICounterItemUnion_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abi_ICounterItemUnion_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ICounterItemUnion_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ICounterItemUnion_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ICounterItemUnion_19(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class _ICounterItemUnion(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Value(pdblValue: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_3(ptr, pdblValue))
    fun get_Value(pdblValue: CValuesRef<*>?): Int = memScoped { get_Value(pdblValue?.getPointer(this)) }
    fun put_Color(Color: UInt): Int = checkHresult(abi_ICounterItemUnion_4(ptr, Color))
    fun get_Color(pColor: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_5(ptr, pColor))
    fun get_Color(pColor: CValuesRef<*>?): Int = memScoped { get_Color(pColor?.getPointer(this)) }
    fun put_Width(iWidth: Int): Int = checkHresult(abi_ICounterItemUnion_6(ptr, iWidth))
    fun get_Width(piValue: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_7(ptr, piValue))
    fun get_Width(piValue: CValuesRef<*>?): Int = memScoped { get_Width(piValue?.getPointer(this)) }
    fun put_LineStyle(iLineStyle: Int): Int = checkHresult(abi_ICounterItemUnion_8(ptr, iLineStyle))
    fun get_LineStyle(piValue: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_9(ptr, piValue))
    fun get_LineStyle(piValue: CValuesRef<*>?): Int = memScoped { get_LineStyle(piValue?.getPointer(this)) }
    fun put_ScaleFactor(iScale: Int): Int = checkHresult(abi_ICounterItemUnion_10(ptr, iScale))
    fun get_ScaleFactor(piValue: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_11(ptr, piValue))
    fun get_ScaleFactor(piValue: CValuesRef<*>?): Int = memScoped { get_ScaleFactor(piValue?.getPointer(this)) }
    fun get_Path(pstrValue: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_12(ptr, pstrValue))
    fun get_Path(pstrValue: CValuesRef<*>?): Int = memScoped { get_Path(pstrValue?.getPointer(this)) }
    fun GetValue(Value: CPointer<*>?, Status: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_13(ptr, Value, Status))
    fun GetValue(Value: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { GetValue(Value?.getPointer(this), Status?.getPointer(this)) }
    fun GetStatistics(Max: CPointer<*>?, Min: CPointer<*>?, Avg: CPointer<*>?, Status: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_14(ptr, Max, Min, Avg, Status))
    fun GetStatistics(Max: CValuesRef<*>?, Min: CValuesRef<*>?, Avg: CValuesRef<*>?, Status: CValuesRef<*>?): Int = memScoped { GetStatistics(Max?.getPointer(this), Min?.getPointer(this), Avg?.getPointer(this), Status?.getPointer(this)) }
    fun put_Selected(bState: Short): Int = checkHresult(abi_ICounterItemUnion_15(ptr, bState))
    fun get_Selected(pbState: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_16(ptr, pbState))
    fun get_Selected(pbState: CValuesRef<*>?): Int = memScoped { get_Selected(pbState?.getPointer(this)) }
    fun put_Visible(bState: Short): Int = checkHresult(abi_ICounterItemUnion_17(ptr, bState))
    fun get_Visible(pbState: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_18(ptr, pbState))
    fun get_Visible(pbState: CValuesRef<*>?): Int = memScoped { get_Visible(pbState?.getPointer(this)) }
    fun GetDataAt(iIndex: Int, iWhich: Int, pVariant: CPointer<*>?): Int = checkHresult(abi_ICounterItemUnion_19(ptr, iIndex, iWhich, pVariant))
    fun GetDataAt(iIndex: Int, iWhich: Int, pVariant: CValuesRef<*>?): Int = memScoped { GetDataAt(iIndex, iWhich, pVariant?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde1a6b74u, 0x9182u, 0x4c41u, 0x8e2c24c2cd30ee83uL)
    }
}

interface _ICounterItemUnionImpl {
    fun get_Value(pdblValue: COpaquePointer?): Int
    fun put_Color(Color: UInt): Int
    fun get_Color(pColor: COpaquePointer?): Int
    fun put_Width(iWidth: Int): Int
    fun get_Width(piValue: COpaquePointer?): Int
    fun put_LineStyle(iLineStyle: Int): Int
    fun get_LineStyle(piValue: COpaquePointer?): Int
    fun put_ScaleFactor(iScale: Int): Int
    fun get_ScaleFactor(piValue: COpaquePointer?): Int
    fun get_Path(pstrValue: COpaquePointer?): Int
    fun GetValue(Value: COpaquePointer?, Status: COpaquePointer?): Int
    fun GetStatistics(Max: COpaquePointer?, Min: COpaquePointer?, Avg: COpaquePointer?, Status: COpaquePointer?): Int
    fun put_Selected(bState: Short): Int
    fun get_Selected(pbState: COpaquePointer?): Int
    fun put_Visible(bState: Short): Int
    fun get_Visible(pbState: COpaquePointer?): Int
    fun GetDataAt(iIndex: Int, iWhich: Int, pVariant: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde1a6b74u, 0x9182u, 0x4c41u, 0x8e2c24c2cd30ee83uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde1a6b74u, 0x9182u, 0x4c41u, 0x8e2c24c2cd30ee83uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as _ICounterItemUnionImpl).put_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_Color(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ICounterItemUnionImpl).put_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ICounterItemUnionImpl).put_LineStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_LineStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ICounterItemUnionImpl).put_ScaleFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_ScaleFactor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).GetStatistics(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ICounterItemUnionImpl).put_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ICounterItemUnionImpl).put_Visible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).get_Visible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as _ICounterItemUnionImpl).GetDataAt(a0, a1, a2) } },
            ))
        }
    }
}

private fun abi_ISystemMonitorUnion_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_14(self: COpaquePointer?, a0: Short): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_20(self: COpaquePointer?, a0: Short): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_32(self: COpaquePointer?, a0: Short): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_40(self: COpaquePointer?): Int = method(self, 40).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_41(self: COpaquePointer?): Int = method(self, 41).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_42(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abi_ISystemMonitorUnion_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_ISystemMonitorUnion_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_46(self: COpaquePointer?, a0: UInt): Int = method(self, 46).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_49(self: COpaquePointer?, a0: Double): Int = method(self, 49).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_51(self: COpaquePointer?, a0: Double): Int = method(self, 51).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_54(self: COpaquePointer?, a0: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_56(self: COpaquePointer?, a0: UInt): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_58(self: COpaquePointer?, a0: Short): Int = method(self, 58).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_60(self: COpaquePointer?, a0: Short): Int = method(self, 60).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_61(self: COpaquePointer?): Int = method(self, 61).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_62(self: COpaquePointer?): Int = method(self, 62).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_63(self: COpaquePointer?): Int = method(self, 63).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_64(self: COpaquePointer?, a0: Short): Int = method(self, 64).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_66(self: COpaquePointer?, a0: Int): Int = method(self, 66).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_68(self: COpaquePointer?, a0: Short): Int = method(self, 68).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_70(self: COpaquePointer?, a0: Int): Int = method(self, 70).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_73(self: COpaquePointer?, a0: Int): Int = method(self, 73).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_79(self: COpaquePointer?, a0: Short): Int = method(self, 79).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_81(self: COpaquePointer?, a0: Short): Int = method(self, 81).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_83(self: COpaquePointer?, a0: Short): Int = method(self, 83).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_85(self: COpaquePointer?, a0: Short): Int = method(self, 85).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_87(self: COpaquePointer?, a0: Int): Int = method(self, 87).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_ISystemMonitorUnion_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_89(self: COpaquePointer?, a0: Short): Int = method(self, 89).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abi_ISystemMonitorUnion_90(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 90).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abi_ISystemMonitorUnion_91(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 91).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abi_ISystemMonitorUnion_92(self: COpaquePointer?): Int = method(self, 92).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_ISystemMonitorUnion_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_ISystemMonitorUnion_95(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 95).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abi_ISystemMonitorUnion_96(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_ISystemMonitorUnion_97(self: COpaquePointer?, a0: Short, a1: Int): Int = method(self, 97).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abi_ISystemMonitorUnion_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class _ISystemMonitorUnion(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Appearance(iAppearance: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_3(ptr, iAppearance))
    fun get_Appearance(iAppearance: CValuesRef<*>?): Int = memScoped { get_Appearance(iAppearance?.getPointer(this)) }
    fun put_Appearance(iAppearance: Int): Int = checkHresult(abi_ISystemMonitorUnion_4(ptr, iAppearance))
    fun get_BackColor(pColor: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_5(ptr, pColor))
    fun get_BackColor(pColor: CValuesRef<*>?): Int = memScoped { get_BackColor(pColor?.getPointer(this)) }
    fun put_BackColor(Color: UInt): Int = checkHresult(abi_ISystemMonitorUnion_6(ptr, Color))
    fun get_BorderStyle(iBorderStyle: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_7(ptr, iBorderStyle))
    fun get_BorderStyle(iBorderStyle: CValuesRef<*>?): Int = memScoped { get_BorderStyle(iBorderStyle?.getPointer(this)) }
    fun put_BorderStyle(iBorderStyle: Int): Int = checkHresult(abi_ISystemMonitorUnion_8(ptr, iBorderStyle))
    fun get_ForeColor(pColor: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_9(ptr, pColor))
    fun get_ForeColor(pColor: CValuesRef<*>?): Int = memScoped { get_ForeColor(pColor?.getPointer(this)) }
    fun put_ForeColor(Color: UInt): Int = checkHresult(abi_ISystemMonitorUnion_10(ptr, Color))
    fun get_Font(ppFont: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_11(ptr, ppFont))
    fun get_Font(ppFont: CValuesRef<*>?): Int = memScoped { get_Font(ppFont?.getPointer(this)) }
    fun putref_Font(pFont: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_12(ptr, pFont))
    fun putref_Font(pFont: CValuesRef<*>?): Int = memScoped { putref_Font(pFont?.getPointer(this)) }
    fun get_Counters(ppICounters: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_13(ptr, ppICounters))
    fun get_Counters(ppICounters: CValuesRef<*>?): Int = memScoped { get_Counters(ppICounters?.getPointer(this)) }
    fun put_ShowVerticalGrid(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_14(ptr, bState))
    fun get_ShowVerticalGrid(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_15(ptr, pbState))
    fun get_ShowVerticalGrid(pbState: CValuesRef<*>?): Int = memScoped { get_ShowVerticalGrid(pbState?.getPointer(this)) }
    fun put_ShowHorizontalGrid(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_16(ptr, bState))
    fun get_ShowHorizontalGrid(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_17(ptr, pbState))
    fun get_ShowHorizontalGrid(pbState: CValuesRef<*>?): Int = memScoped { get_ShowHorizontalGrid(pbState?.getPointer(this)) }
    fun put_ShowLegend(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_18(ptr, bState))
    fun get_ShowLegend(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_19(ptr, pbState))
    fun get_ShowLegend(pbState: CValuesRef<*>?): Int = memScoped { get_ShowLegend(pbState?.getPointer(this)) }
    fun put_ShowScaleLabels(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_20(ptr, bState))
    fun get_ShowScaleLabels(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_21(ptr, pbState))
    fun get_ShowScaleLabels(pbState: CValuesRef<*>?): Int = memScoped { get_ShowScaleLabels(pbState?.getPointer(this)) }
    fun put_ShowValueBar(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_22(ptr, bState))
    fun get_ShowValueBar(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_23(ptr, pbState))
    fun get_ShowValueBar(pbState: CValuesRef<*>?): Int = memScoped { get_ShowValueBar(pbState?.getPointer(this)) }
    fun put_MaximumScale(iValue: Int): Int = checkHresult(abi_ISystemMonitorUnion_24(ptr, iValue))
    fun get_MaximumScale(piValue: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_25(ptr, piValue))
    fun get_MaximumScale(piValue: CValuesRef<*>?): Int = memScoped { get_MaximumScale(piValue?.getPointer(this)) }
    fun put_MinimumScale(iValue: Int): Int = checkHresult(abi_ISystemMonitorUnion_26(ptr, iValue))
    fun get_MinimumScale(piValue: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_27(ptr, piValue))
    fun get_MinimumScale(piValue: CValuesRef<*>?): Int = memScoped { get_MinimumScale(piValue?.getPointer(this)) }
    fun put_UpdateInterval(fValue: Float): Int = checkHresult(abi_ISystemMonitorUnion_28(ptr, fValue))
    fun get_UpdateInterval(pfValue: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_29(ptr, pfValue))
    fun get_UpdateInterval(pfValue: CValuesRef<*>?): Int = memScoped { get_UpdateInterval(pfValue?.getPointer(this)) }
    fun put_DisplayType(eDisplayType: Int): Int = checkHresult(abi_ISystemMonitorUnion_30(ptr, eDisplayType))
    fun get_DisplayType(peDisplayType: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_31(ptr, peDisplayType))
    fun get_DisplayType(peDisplayType: CValuesRef<*>?): Int = memScoped { get_DisplayType(peDisplayType?.getPointer(this)) }
    fun put_ManualUpdate(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_32(ptr, bState))
    fun get_ManualUpdate(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_33(ptr, pbState))
    fun get_ManualUpdate(pbState: CValuesRef<*>?): Int = memScoped { get_ManualUpdate(pbState?.getPointer(this)) }
    fun put_GraphTitle(bsTitle: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_34(ptr, bsTitle))
    fun put_GraphTitle(bsTitle: CValuesRef<*>?): Int = memScoped { put_GraphTitle(bsTitle?.getPointer(this)) }
    fun get_GraphTitle(pbsTitle: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_35(ptr, pbsTitle))
    fun get_GraphTitle(pbsTitle: CValuesRef<*>?): Int = memScoped { get_GraphTitle(pbsTitle?.getPointer(this)) }
    fun put_YAxisLabel(bsTitle: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_36(ptr, bsTitle))
    fun put_YAxisLabel(bsTitle: CValuesRef<*>?): Int = memScoped { put_YAxisLabel(bsTitle?.getPointer(this)) }
    fun get_YAxisLabel(pbsTitle: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_37(ptr, pbsTitle))
    fun get_YAxisLabel(pbsTitle: CValuesRef<*>?): Int = memScoped { get_YAxisLabel(pbsTitle?.getPointer(this)) }
    fun CollectSample(): Int = checkHresult(abi_ISystemMonitorUnion_38(ptr))
    fun UpdateGraph(): Int = checkHresult(abi_ISystemMonitorUnion_39(ptr))
    fun BrowseCounters(): Int = checkHresult(abi_ISystemMonitorUnion_40(ptr))
    fun DisplayProperties(): Int = checkHresult(abi_ISystemMonitorUnion_41(ptr))
    fun Counter(iIndex: Int, ppICounter: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_42(ptr, iIndex, ppICounter))
    fun Counter(iIndex: Int, ppICounter: CValuesRef<*>?): Int = memScoped { Counter(iIndex, ppICounter?.getPointer(this)) }
    fun AddCounter(bsPath: CPointer<*>?, ppICounter: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_43(ptr, bsPath, ppICounter))
    fun AddCounter(bsPath: CValuesRef<*>?, ppICounter: CValuesRef<*>?): Int = memScoped { AddCounter(bsPath?.getPointer(this), ppICounter?.getPointer(this)) }
    fun DeleteCounter(pCtr: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_44(ptr, pCtr))
    fun DeleteCounter(pCtr: CValuesRef<*>?): Int = memScoped { DeleteCounter(pCtr?.getPointer(this)) }
    fun get_BackColorCtl(pColor: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_45(ptr, pColor))
    fun get_BackColorCtl(pColor: CValuesRef<*>?): Int = memScoped { get_BackColorCtl(pColor?.getPointer(this)) }
    fun put_BackColorCtl(Color: UInt): Int = checkHresult(abi_ISystemMonitorUnion_46(ptr, Color))
    fun put_LogFileName(bsFileName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_47(ptr, bsFileName))
    fun put_LogFileName(bsFileName: CValuesRef<*>?): Int = memScoped { put_LogFileName(bsFileName?.getPointer(this)) }
    fun get_LogFileName(bsFileName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_48(ptr, bsFileName))
    fun get_LogFileName(bsFileName: CValuesRef<*>?): Int = memScoped { get_LogFileName(bsFileName?.getPointer(this)) }
    fun put_LogViewStart(StartTime: Double): Int = checkHresult(abi_ISystemMonitorUnion_49(ptr, StartTime))
    fun get_LogViewStart(StartTime: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_50(ptr, StartTime))
    fun get_LogViewStart(StartTime: CValuesRef<*>?): Int = memScoped { get_LogViewStart(StartTime?.getPointer(this)) }
    fun put_LogViewStop(StopTime: Double): Int = checkHresult(abi_ISystemMonitorUnion_51(ptr, StopTime))
    fun get_LogViewStop(StopTime: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_52(ptr, StopTime))
    fun get_LogViewStop(StopTime: CValuesRef<*>?): Int = memScoped { get_LogViewStop(StopTime?.getPointer(this)) }
    fun get_GridColor(pColor: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_53(ptr, pColor))
    fun get_GridColor(pColor: CValuesRef<*>?): Int = memScoped { get_GridColor(pColor?.getPointer(this)) }
    fun put_GridColor(Color: UInt): Int = checkHresult(abi_ISystemMonitorUnion_54(ptr, Color))
    fun get_TimeBarColor(pColor: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_55(ptr, pColor))
    fun get_TimeBarColor(pColor: CValuesRef<*>?): Int = memScoped { get_TimeBarColor(pColor?.getPointer(this)) }
    fun put_TimeBarColor(Color: UInt): Int = checkHresult(abi_ISystemMonitorUnion_56(ptr, Color))
    fun get_Highlight(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_57(ptr, pbState))
    fun get_Highlight(pbState: CValuesRef<*>?): Int = memScoped { get_Highlight(pbState?.getPointer(this)) }
    fun put_Highlight(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_58(ptr, bState))
    fun get_ShowToolbar(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_59(ptr, pbState))
    fun get_ShowToolbar(pbState: CValuesRef<*>?): Int = memScoped { get_ShowToolbar(pbState?.getPointer(this)) }
    fun put_ShowToolbar(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_60(ptr, bState))
    fun Paste(): Int = checkHresult(abi_ISystemMonitorUnion_61(ptr))
    fun Copy(): Int = checkHresult(abi_ISystemMonitorUnion_62(ptr))
    fun Reset(): Int = checkHresult(abi_ISystemMonitorUnion_63(ptr))
    fun put_ReadOnly(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_64(ptr, bState))
    fun get_ReadOnly(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_65(ptr, pbState))
    fun get_ReadOnly(pbState: CValuesRef<*>?): Int = memScoped { get_ReadOnly(pbState?.getPointer(this)) }
    fun put_ReportValueType(eReportValueType: Int): Int = checkHresult(abi_ISystemMonitorUnion_66(ptr, eReportValueType))
    fun get_ReportValueType(peReportValueType: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_67(ptr, peReportValueType))
    fun get_ReportValueType(peReportValueType: CValuesRef<*>?): Int = memScoped { get_ReportValueType(peReportValueType?.getPointer(this)) }
    fun put_MonitorDuplicateInstances(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_68(ptr, bState))
    fun get_MonitorDuplicateInstances(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_69(ptr, pbState))
    fun get_MonitorDuplicateInstances(pbState: CValuesRef<*>?): Int = memScoped { get_MonitorDuplicateInstances(pbState?.getPointer(this)) }
    fun put_DisplayFilter(iValue: Int): Int = checkHresult(abi_ISystemMonitorUnion_70(ptr, iValue))
    fun get_DisplayFilter(piValue: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_71(ptr, piValue))
    fun get_DisplayFilter(piValue: CValuesRef<*>?): Int = memScoped { get_DisplayFilter(piValue?.getPointer(this)) }
    fun get_LogFiles(ppILogFiles: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_72(ptr, ppILogFiles))
    fun get_LogFiles(ppILogFiles: CValuesRef<*>?): Int = memScoped { get_LogFiles(ppILogFiles?.getPointer(this)) }
    fun put_DataSourceType(eDataSourceType: Int): Int = checkHresult(abi_ISystemMonitorUnion_73(ptr, eDataSourceType))
    fun get_DataSourceType(peDataSourceType: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_74(ptr, peDataSourceType))
    fun get_DataSourceType(peDataSourceType: CValuesRef<*>?): Int = memScoped { get_DataSourceType(peDataSourceType?.getPointer(this)) }
    fun put_SqlDsnName(bsSqlDsnName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_75(ptr, bsSqlDsnName))
    fun put_SqlDsnName(bsSqlDsnName: CValuesRef<*>?): Int = memScoped { put_SqlDsnName(bsSqlDsnName?.getPointer(this)) }
    fun get_SqlDsnName(bsSqlDsnName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_76(ptr, bsSqlDsnName))
    fun get_SqlDsnName(bsSqlDsnName: CValuesRef<*>?): Int = memScoped { get_SqlDsnName(bsSqlDsnName?.getPointer(this)) }
    fun put_SqlLogSetName(bsSqlLogSetName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_77(ptr, bsSqlLogSetName))
    fun put_SqlLogSetName(bsSqlLogSetName: CValuesRef<*>?): Int = memScoped { put_SqlLogSetName(bsSqlLogSetName?.getPointer(this)) }
    fun get_SqlLogSetName(bsSqlLogSetName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_78(ptr, bsSqlLogSetName))
    fun get_SqlLogSetName(bsSqlLogSetName: CValuesRef<*>?): Int = memScoped { get_SqlLogSetName(bsSqlLogSetName?.getPointer(this)) }
    fun put_EnableDigitGrouping(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_79(ptr, bState))
    fun get_EnableDigitGrouping(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_80(ptr, pbState))
    fun get_EnableDigitGrouping(pbState: CValuesRef<*>?): Int = memScoped { get_EnableDigitGrouping(pbState?.getPointer(this)) }
    fun put_EnableToolTips(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_81(ptr, bState))
    fun get_EnableToolTips(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_82(ptr, pbState))
    fun get_EnableToolTips(pbState: CValuesRef<*>?): Int = memScoped { get_EnableToolTips(pbState?.getPointer(this)) }
    fun put_ShowTimeAxisLabels(bState: Short): Int = checkHresult(abi_ISystemMonitorUnion_83(ptr, bState))
    fun get_ShowTimeAxisLabels(pbState: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_84(ptr, pbState))
    fun get_ShowTimeAxisLabels(pbState: CValuesRef<*>?): Int = memScoped { get_ShowTimeAxisLabels(pbState?.getPointer(this)) }
    fun put_ChartScroll(bScroll: Short): Int = checkHresult(abi_ISystemMonitorUnion_85(ptr, bScroll))
    fun get_ChartScroll(pbScroll: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_86(ptr, pbScroll))
    fun get_ChartScroll(pbScroll: CValuesRef<*>?): Int = memScoped { get_ChartScroll(pbScroll?.getPointer(this)) }
    fun put_DataPointCount(iNewCount: Int): Int = checkHresult(abi_ISystemMonitorUnion_87(ptr, iNewCount))
    fun get_DataPointCount(piDataPointCount: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_88(ptr, piDataPointCount))
    fun get_DataPointCount(piDataPointCount: CValuesRef<*>?): Int = memScoped { get_DataPointCount(piDataPointCount?.getPointer(this)) }
    fun ScaleToFit(bSelectedCountersOnly: Short): Int = checkHresult(abi_ISystemMonitorUnion_89(ptr, bSelectedCountersOnly))
    fun SaveAs(bstrFileName: CPointer<*>?, eSysmonFileType: Int): Int = checkHresult(abi_ISystemMonitorUnion_90(ptr, bstrFileName, eSysmonFileType))
    fun SaveAs(bstrFileName: CValuesRef<*>?, eSysmonFileType: Int): Int = memScoped { SaveAs(bstrFileName?.getPointer(this), eSysmonFileType) }
    fun Relog(bstrFileName: CPointer<*>?, eSysmonFileType: Int, iFilter: Int): Int = checkHresult(abi_ISystemMonitorUnion_91(ptr, bstrFileName, eSysmonFileType, iFilter))
    fun Relog(bstrFileName: CValuesRef<*>?, eSysmonFileType: Int, iFilter: Int): Int = memScoped { Relog(bstrFileName?.getPointer(this), eSysmonFileType, iFilter) }
    fun ClearData(): Int = checkHresult(abi_ISystemMonitorUnion_92(ptr))
    fun get_LogSourceStartTime(pDate: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_93(ptr, pDate))
    fun get_LogSourceStartTime(pDate: CValuesRef<*>?): Int = memScoped { get_LogSourceStartTime(pDate?.getPointer(this)) }
    fun get_LogSourceStopTime(pDate: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_94(ptr, pDate))
    fun get_LogSourceStopTime(pDate: CValuesRef<*>?): Int = memScoped { get_LogSourceStopTime(pDate?.getPointer(this)) }
    fun SetLogViewRange(StartTime: Double, StopTime: Double): Int = checkHresult(abi_ISystemMonitorUnion_95(ptr, StartTime, StopTime))
    fun GetLogViewRange(StartTime: CPointer<*>?, StopTime: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_96(ptr, StartTime, StopTime))
    fun GetLogViewRange(StartTime: CValuesRef<*>?, StopTime: CValuesRef<*>?): Int = memScoped { GetLogViewRange(StartTime?.getPointer(this), StopTime?.getPointer(this)) }
    fun BatchingLock(fLock: Short, eBatchReason: Int): Int = checkHresult(abi_ISystemMonitorUnion_97(ptr, fLock, eBatchReason))
    fun LoadSettings(bstrSettingFileName: CPointer<*>?): Int = checkHresult(abi_ISystemMonitorUnion_98(ptr, bstrSettingFileName))
    fun LoadSettings(bstrSettingFileName: CValuesRef<*>?): Int = memScoped { LoadSettings(bstrSettingFileName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8a77338u, 0x265fu, 0x4de5u, 0xaa25c7da1ce5a8f4uL)
    }
}

interface _ISystemMonitorUnionImpl {
    fun get_Appearance(iAppearance: COpaquePointer?): Int
    fun put_Appearance(iAppearance: Int): Int
    fun get_BackColor(pColor: COpaquePointer?): Int
    fun put_BackColor(Color: UInt): Int
    fun get_BorderStyle(iBorderStyle: COpaquePointer?): Int
    fun put_BorderStyle(iBorderStyle: Int): Int
    fun get_ForeColor(pColor: COpaquePointer?): Int
    fun put_ForeColor(Color: UInt): Int
    fun get_Font(ppFont: COpaquePointer?): Int
    fun putref_Font(pFont: COpaquePointer?): Int
    fun get_Counters(ppICounters: COpaquePointer?): Int
    fun put_ShowVerticalGrid(bState: Short): Int
    fun get_ShowVerticalGrid(pbState: COpaquePointer?): Int
    fun put_ShowHorizontalGrid(bState: Short): Int
    fun get_ShowHorizontalGrid(pbState: COpaquePointer?): Int
    fun put_ShowLegend(bState: Short): Int
    fun get_ShowLegend(pbState: COpaquePointer?): Int
    fun put_ShowScaleLabels(bState: Short): Int
    fun get_ShowScaleLabels(pbState: COpaquePointer?): Int
    fun put_ShowValueBar(bState: Short): Int
    fun get_ShowValueBar(pbState: COpaquePointer?): Int
    fun put_MaximumScale(iValue: Int): Int
    fun get_MaximumScale(piValue: COpaquePointer?): Int
    fun put_MinimumScale(iValue: Int): Int
    fun get_MinimumScale(piValue: COpaquePointer?): Int
    fun put_UpdateInterval(fValue: Float): Int
    fun get_UpdateInterval(pfValue: COpaquePointer?): Int
    fun put_DisplayType(eDisplayType: Int): Int
    fun get_DisplayType(peDisplayType: COpaquePointer?): Int
    fun put_ManualUpdate(bState: Short): Int
    fun get_ManualUpdate(pbState: COpaquePointer?): Int
    fun put_GraphTitle(bsTitle: COpaquePointer?): Int
    fun get_GraphTitle(pbsTitle: COpaquePointer?): Int
    fun put_YAxisLabel(bsTitle: COpaquePointer?): Int
    fun get_YAxisLabel(pbsTitle: COpaquePointer?): Int
    fun CollectSample(): Int
    fun UpdateGraph(): Int
    fun BrowseCounters(): Int
    fun DisplayProperties(): Int
    fun Counter(iIndex: Int, ppICounter: COpaquePointer?): Int
    fun AddCounter(bsPath: COpaquePointer?, ppICounter: COpaquePointer?): Int
    fun DeleteCounter(pCtr: COpaquePointer?): Int
    fun get_BackColorCtl(pColor: COpaquePointer?): Int
    fun put_BackColorCtl(Color: UInt): Int
    fun put_LogFileName(bsFileName: COpaquePointer?): Int
    fun get_LogFileName(bsFileName: COpaquePointer?): Int
    fun put_LogViewStart(StartTime: Double): Int
    fun get_LogViewStart(StartTime: COpaquePointer?): Int
    fun put_LogViewStop(StopTime: Double): Int
    fun get_LogViewStop(StopTime: COpaquePointer?): Int
    fun get_GridColor(pColor: COpaquePointer?): Int
    fun put_GridColor(Color: UInt): Int
    fun get_TimeBarColor(pColor: COpaquePointer?): Int
    fun put_TimeBarColor(Color: UInt): Int
    fun get_Highlight(pbState: COpaquePointer?): Int
    fun put_Highlight(bState: Short): Int
    fun get_ShowToolbar(pbState: COpaquePointer?): Int
    fun put_ShowToolbar(bState: Short): Int
    fun Paste(): Int
    fun Copy(): Int
    fun Reset(): Int
    fun put_ReadOnly(bState: Short): Int
    fun get_ReadOnly(pbState: COpaquePointer?): Int
    fun put_ReportValueType(eReportValueType: Int): Int
    fun get_ReportValueType(peReportValueType: COpaquePointer?): Int
    fun put_MonitorDuplicateInstances(bState: Short): Int
    fun get_MonitorDuplicateInstances(pbState: COpaquePointer?): Int
    fun put_DisplayFilter(iValue: Int): Int
    fun get_DisplayFilter(piValue: COpaquePointer?): Int
    fun get_LogFiles(ppILogFiles: COpaquePointer?): Int
    fun put_DataSourceType(eDataSourceType: Int): Int
    fun get_DataSourceType(peDataSourceType: COpaquePointer?): Int
    fun put_SqlDsnName(bsSqlDsnName: COpaquePointer?): Int
    fun get_SqlDsnName(bsSqlDsnName: COpaquePointer?): Int
    fun put_SqlLogSetName(bsSqlLogSetName: COpaquePointer?): Int
    fun get_SqlLogSetName(bsSqlLogSetName: COpaquePointer?): Int
    fun put_EnableDigitGrouping(bState: Short): Int
    fun get_EnableDigitGrouping(pbState: COpaquePointer?): Int
    fun put_EnableToolTips(bState: Short): Int
    fun get_EnableToolTips(pbState: COpaquePointer?): Int
    fun put_ShowTimeAxisLabels(bState: Short): Int
    fun get_ShowTimeAxisLabels(pbState: COpaquePointer?): Int
    fun put_ChartScroll(bScroll: Short): Int
    fun get_ChartScroll(pbScroll: COpaquePointer?): Int
    fun put_DataPointCount(iNewCount: Int): Int
    fun get_DataPointCount(piDataPointCount: COpaquePointer?): Int
    fun ScaleToFit(bSelectedCountersOnly: Short): Int
    fun SaveAs(bstrFileName: COpaquePointer?, eSysmonFileType: Int): Int
    fun Relog(bstrFileName: COpaquePointer?, eSysmonFileType: Int, iFilter: Int): Int
    fun ClearData(): Int
    fun get_LogSourceStartTime(pDate: COpaquePointer?): Int
    fun get_LogSourceStopTime(pDate: COpaquePointer?): Int
    fun SetLogViewRange(StartTime: Double, StopTime: Double): Int
    fun GetLogViewRange(StartTime: COpaquePointer?, StopTime: COpaquePointer?): Int
    fun BatchingLock(fLock: Short, eBatchReason: Int): Int
    fun LoadSettings(bstrSettingFileName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8a77338u, 0x265fu, 0x4de5u, 0xaa25c7da1ce5a8f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8a77338u, 0x265fu, 0x4de5u, 0xaa25c7da1ce5a8f4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_Appearance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_BackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_BorderStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).putref_Font(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_Counters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowVerticalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowVerticalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowHorizontalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowHorizontalGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowLegend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowLegend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowScaleLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowScaleLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowValueBar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowValueBar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_MaximumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_MaximumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_MinimumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_MinimumScale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_UpdateInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_UpdateInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_DisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_DisplayType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ManualUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ManualUpdate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_GraphTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_GraphTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_YAxisLabel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_YAxisLabel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).CollectSample() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).UpdateGraph() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).BrowseCounters() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).DisplayProperties() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).Counter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).AddCounter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).DeleteCounter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_BackColorCtl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_BackColorCtl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_LogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_LogFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_LogViewStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_LogViewStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_LogViewStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_LogViewStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_GridColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_GridColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_TimeBarColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_TimeBarColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_Highlight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_Highlight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowToolbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowToolbar(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).Paste() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).Copy() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ReportValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ReportValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_MonitorDuplicateInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_MonitorDuplicateInstances(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_DisplayFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_DisplayFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_LogFiles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_DataSourceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_DataSourceType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_SqlDsnName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_SqlDsnName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_SqlLogSetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_SqlLogSetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_EnableDigitGrouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_EnableDigitGrouping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_EnableToolTips(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_EnableToolTips(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ShowTimeAxisLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ShowTimeAxisLabels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_ChartScroll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_ChartScroll(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).put_DataPointCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_DataPointCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as _ISystemMonitorUnionImpl).ScaleToFit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).SaveAs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).Relog(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).ClearData() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_LogSourceStartTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).get_LogSourceStopTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as _ISystemMonitorUnionImpl).SetLogViewRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).GetLogViewRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: Int -> implemented(self) { (it as _ISystemMonitorUnionImpl).BatchingLock(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ISystemMonitorUnionImpl).LoadSettings(a0) } },
            ))
        }
    }
}

